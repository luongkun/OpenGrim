#!/usr/bin/env python3
"""Launch build/libs/grim-client-recovered.jar with Fabric Loader / Minecraft 26.2.

The launcher uses an existing Minecraft installation only for its versions,
libraries, assets and Java 25 runtime.  The recovered client and its bundled
Fabric API/Sodium jars are installed into an isolated run/ directory.

Use --dry-run to resolve and print the complete launch plan without starting
Minecraft.
"""
from __future__ import annotations

import argparse
import hashlib
import json
import os
import re
import shutil
import subprocess
import sys
import uuid
import zipfile
from pathlib import Path

PROJECT_ROOT = Path(__file__).resolve().parent
DEFAULT_JAR = PROJECT_ROOT / "build" / "libs" / "grim-client-recovered.jar"
FALLBACK_JAR = PROJECT_ROOT / "payload" / "grim-client-5.0.jar"
DEFAULT_RUN_DIR = PROJECT_ROOT / "run"
PREFERRED_FABRIC_PROFILE = "fabric-loader-0.20.1-26.2"
DEFAULT_USERNAME = "Mix_Dz"


class LaunchError(RuntimeError):
    pass


def find_minecraft_dir(explicit: str | None) -> Path:
    candidates: list[Path] = []
    if explicit:
        candidates.append(Path(explicit).expanduser())
    env_dir = os.environ.get("MINECRAFT_DIR")
    if env_dir:
        candidates.append(Path(env_dir).expanduser())
    appdata = os.environ.get("APPDATA")
    if appdata:
        candidates.append(Path(appdata) / ".minecraft")
    candidates.append(Path.home() / ".minecraft")

    seen: set[str] = set()
    for candidate in candidates:
        key = str(candidate).lower()
        if key in seen:
            continue
        seen.add(key)
        if (candidate / "versions").is_dir():
            return candidate.resolve()

    raise LaunchError(
        "Minecraft installation not found. Set MINECRAFT_DIR or pass "
        "--minecraft-dir pointing at the .minecraft directory."
    )


def find_fabric_profile(minecraft_dir: Path) -> tuple[str, Path]:
    versions_dir = minecraft_dir / "versions"
    candidates = [PREFERRED_FABRIC_PROFILE]
    candidates.extend(
        sorted(
            (entry.name for entry in versions_dir.glob("fabric-loader-*-26.2") if entry.is_dir()),
            reverse=True,
        )
    )
    seen: set[str] = set()
    for version_id in candidates:
        if version_id in seen:
            continue
        seen.add(version_id)
        profile = versions_dir / version_id / f"{version_id}.json"
        if profile.is_file():
            return version_id, profile

    raise LaunchError(
        "Fabric Loader 0.20.1 for Minecraft 26.2 was not found. Expected "
        f"{versions_dir / PREFERRED_FABRIC_PROFILE}. Install that Fabric "
        "profile with the official Fabric installer, then retry."
    )


def load_version(minecraft_dir: Path, version_id: str) -> dict:
    profile = minecraft_dir / "versions" / version_id / f"{version_id}.json"
    if not profile.is_file():
        raise LaunchError(f"Version metadata not found: {profile}")
    try:
        data = json.loads(profile.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError) as exc:
        raise LaunchError(f"Cannot read {profile}: {exc}") from exc

    parent_id = data.get("inheritsFrom")
    if not parent_id:
        return data

    parent = load_version(minecraft_dir, parent_id)
    merged = dict(parent)
    for key, value in data.items():
        if key not in ("libraries", "arguments"):
            merged[key] = value
    merged["libraries"] = list(parent.get("libraries", [])) + list(data.get("libraries", []))
    parent_args = parent.get("arguments", {})
    child_args = data.get("arguments", {})
    merged_args = {}
    for key in set(parent_args) | set(child_args):
        merged_args[key] = list(parent_args.get(key, [])) + list(child_args.get(key, []))
    merged["arguments"] = merged_args
    return merged


def rule_allows_windows(library: dict) -> bool:
    rules = library.get("rules")
    if not rules:
        return True
    allowed = False
    for rule in rules:
        os_info = rule.get("os", {})
        name = os_info.get("name")
        arch = os_info.get("arch")
        if name and name != "windows":
            continue
        if arch and arch not in ("x86_64", "amd64"):
            continue
        if rule.get("features"):
            # Launcher feature rules are not relevant to these library jars.
            continue
        allowed = rule.get("action") == "allow"
    return allowed


def library_classifier(name: str) -> str | None:
    parts = name.split(":")
    return parts[3] if len(parts) > 3 else None


def maven_relative_path(name: str) -> Path:
    parts = name.split(":")
    if len(parts) < 3:
        raise LaunchError(f"Unsupported Maven library name: {name}")
    group, artifact, version = parts[0], parts[1], parts[2]
    classifier = parts[3] if len(parts) > 3 else None
    extension = "jar"
    if "@" in version:
        version, extension = version.split("@", 1)
    filename = f"{artifact}-{version}"
    if classifier:
        filename += f"-{classifier}"
    filename += f".{extension}"
    return Path(*group.split(".")) / artifact / version / filename


def library_path(minecraft_dir: Path, library: dict) -> Path:
    artifact = library.get("downloads", {}).get("artifact")
    if artifact and artifact.get("path"):
        return minecraft_dir / "libraries" / Path(artifact["path"])
    return minecraft_dir / "libraries" / maven_relative_path(library["name"])


def collect_classpath(minecraft_dir: Path, version: dict) -> tuple[list[Path], list[Path], list[str]]:
    client_version = version.get("jar") or version.get("inheritsFrom") or version.get("id")
    if not client_version:
        raise LaunchError("Cannot determine the Minecraft client version from the profile")
    client_jar = minecraft_dir / "versions" / client_version / f"{client_version}.jar"
    classpath: list[Path] = []
    native_jars: list[Path] = []
    missing: list[str] = []

    if client_jar.is_file():
        classpath.append(client_jar)
    else:
        missing.append(str(client_jar))

    for library in version.get("libraries", []):
        if not rule_allows_windows(library):
            continue
        classifier = library_classifier(library["name"])
        path = library_path(minecraft_dir, library)
        if classifier and classifier.startswith("natives-"):
            if classifier == "natives-windows":
                if path.is_file():
                    native_jars.append(path)
                else:
                    missing.append(str(path))
            continue
        if path.is_file():
            classpath.append(path)
        else:
            missing.append(str(path))

    # Keep order but remove duplicate classpath entries.
    seen: set[str] = set()
    deduped: list[Path] = []
    for entry in classpath:
        key = str(entry).lower()
        if key not in seen:
            seen.add(key)
            deduped.append(entry)
    return deduped, native_jars, missing


def offline_uuid(username: str) -> str:
    """Deterministic offline-mode UUID: md5('OfflinePlayer:<name>') with the
    version/variant bits set the way a vanilla offline server computes it."""
    digest = bytearray(hashlib.md5(f"OfflinePlayer:{username}".encode("utf-8")).digest())
    digest[6] = (digest[6] & 0x0F) | 0x30
    digest[8] = (digest[8] & 0x3F) | 0x80
    return str(uuid.UUID(bytes=bytes(digest)))


def java_executable_name() -> str:
    return "java.exe" if os.name == "nt" else "java"


def java_major(java: Path) -> int | None:
    try:
        completed = subprocess.run(
            [str(java), "-version"],
            stdout=subprocess.PIPE,
            stderr=subprocess.STDOUT,
            timeout=20,
            encoding="utf-8",
            errors="replace",
            check=False,
        )
    except (OSError, subprocess.SubprocessError):
        return None
    match = re.search(r'version\s+"(\d+)(?:\.(\d+))?', completed.stdout)
    if not match:
        return None
    major = int(match.group(1))
    if major == 1 and match.group(2):
        major = int(match.group(2))
    return major


def java_candidates(minecraft_dir: Path, explicit: str | None) -> list[Path]:
    candidates: list[Path] = []

    def add_home(value: str | None) -> None:
        if not value:
            return
        path = Path(value).expanduser()
        candidates.append(path if path.is_file() else path / "bin" / java_executable_name())

    add_home(explicit)
    add_home(os.environ.get("JAVA25_HOME"))
    add_home(os.environ.get("JAVA_HOME"))

    jre_root = minecraft_dir / "jre"
    if jre_root.is_dir():
        for child in sorted(jre_root.iterdir()):
            candidate = child / "bin" / java_executable_name()
            if candidate.is_file():
                candidates.append(candidate)

    discovered = shutil.which("java")
    if discovered:
        candidates.append(Path(discovered))

    seen: set[str] = set()
    unique: list[Path] = []
    for candidate in candidates:
        key = str(candidate).lower()
        if key not in seen:
            seen.add(key)
            unique.append(candidate)
    return unique


def find_java(minecraft_dir: Path, explicit: str | None) -> tuple[Path, int]:
    inspected: list[str] = []
    for candidate in java_candidates(minecraft_dir, explicit):
        if not candidate.is_file():
            continue
        major = java_major(candidate)
        inspected.append(f"{candidate} (major {major if major is not None else 'unknown'})")
        if major is not None and major >= 25:
            return candidate, major

    details = "\n".join(f"  - {line}" for line in inspected) or "  - no Java executables found"
    raise LaunchError(
        "Java 25 or newer is required to run Minecraft 26.2. Set JAVA25_HOME "
        "or --java-home, or install the Java 25 runtime under .minecraft\\jre.\n"
        f"Checked:\n{details}"
    )


def inspect_mod_jar(jar: Path) -> tuple[int, set[str]]:
    if not jar.is_file():
        raise LaunchError(
            f"Recovered jar not found: {jar}\n"
            "Run .\\gradlew.bat build first."
        )
    try:
        with zipfile.ZipFile(jar) as archive:
            names = set(archive.namelist())
    except (OSError, zipfile.BadZipFile) as exc:
        raise LaunchError(f"Cannot read recovered jar {jar}: {exc}") from exc

    required = {
        "fabric.mod.json",
        "BundledRecovery.class",
        "RecoveryEntry.class",
        "NativeBootstrap.class",
        "recovery-bundle/native/native-core.dll",
        "recovery-bundle/native/native-agent.dll",
        "recovery-bundle/native/jni-bridge.dll",
    }
    missing = sorted(required - names)
    if missing:
        raise LaunchError(
            f"{jar} is not a complete recovered client; missing: {', '.join(missing)}"
        )
    return sum(1 for name in names if name.endswith(".class")), names


def resolve_jar(explicit: str | None) -> Path:
    if explicit:
        return Path(explicit).expanduser().resolve()
    if DEFAULT_JAR.is_file():
        return DEFAULT_JAR.resolve()
    if FALLBACK_JAR.is_file():
        return FALLBACK_JAR.resolve()
    raise LaunchError(
        "No recovered jar found. Build it with .\\gradlew.bat build or pass --jar."
    )


def prepare_run(run_dir: Path, jar: Path, native_jars: list[Path]) -> tuple[Path, Path, int]:
    run_dir.mkdir(parents=True, exist_ok=True)
    mods_dir = run_dir / "mods"
    mods_dir.mkdir(parents=True, exist_ok=True)
    # run/ is owned by this launcher, so remove stale jars from earlier runs.
    for old_jar in mods_dir.glob("*.jar"):
        old_jar.unlink()

    installed_jar = mods_dir / jar.name
    shutil.copy2(jar, installed_jar)

    natives_dir = run_dir / "natives"
    if natives_dir.exists():
        shutil.rmtree(natives_dir)
    natives_dir.mkdir(parents=True)

    extracted = 0
    for native_jar in native_jars:
        with zipfile.ZipFile(native_jar) as archive:
            for entry in archive.namelist():
                if not entry.lower().endswith(".dll"):
                    continue
                target = natives_dir / Path(entry).name
                with archive.open(entry) as source, open(target, "wb") as destination:
                    shutil.copyfileobj(source, destination)
                extracted += 1
    return installed_jar, natives_dir, extracted


def quote_arg(value: object) -> str:
    text = str(value).replace("\\", "/").replace('"', '\\"')
    return f'"{text}"'


def run(args: argparse.Namespace) -> int:
    jar = resolve_jar(args.jar)
    class_count, _ = inspect_mod_jar(jar)

    minecraft_dir = find_minecraft_dir(args.minecraft_dir)
    profile_id, _profile_path = find_fabric_profile(minecraft_dir)
    version = load_version(minecraft_dir, profile_id)
    main_class = version.get("mainClass")
    if not main_class:
        raise LaunchError(f"Fabric profile {profile_id} has no mainClass")

    classpath, native_jars, missing = collect_classpath(minecraft_dir, version)
    if missing:
        details = "\n".join(f"  - {path}" for path in missing)
        raise LaunchError(
            "The Minecraft/Fabric installation is incomplete; missing libraries:\n" + details
        )

    asset_index = str(version.get("assetIndex", {}).get("id", "32"))
    assets_dir = minecraft_dir / "assets"
    if not assets_dir.is_dir():
        raise LaunchError(f"Minecraft assets directory is missing: {assets_dir}")
    if not (assets_dir / "indexes" / f"{asset_index}.json").is_file():
        raise LaunchError(
            f"Asset index {asset_index}.json is missing from {assets_dir / 'indexes'}. "
            "Start the version once with the official launcher to download assets."
        )

    java, java_version = find_java(minecraft_dir, args.java_home)
    run_dir = Path(args.run_dir).expanduser().resolve() if args.run_dir else DEFAULT_RUN_DIR
    client_version = version.get("jar") or version.get("inheritsFrom") or "26.2"

    jvm_flags = [
        f"-Xmx{args.heap}",
        "-XX:+UseG1GC",
        "-Xverify:none",
        f"-Djava.library.path={run_dir / 'natives'}",
        f"-Dfabric.gameDir={run_dir}",
        "-Dminecraft.launcher.brand=grim-recovered",
        "-Dminecraft.launcher.version=1.0",
    ]
    if args.debug:
        jvm_flags.extend(
            [
                "-Drecovery.debugTrace=true",
                "-Drecovery.traceNative=true",
                "-Drecovery.traceCalls=true",
                "-Dmixin.debug.export=true",
            ]
        )

    username = args.username or os.environ.get("PLAYER_NAME") or DEFAULT_USERNAME
    uuid = args.uuid or offline_uuid(username)

    game_args = [
        "--username", username,
        "--version", str(client_version),
        "--gameDir", str(run_dir),
        "--assetsDir", str(assets_dir),
        "--assetIndex", asset_index,
        "--uuid", uuid,
        "--accessToken", "0",
        "--userType", "legacy",
        "--versionType", "release",
        "--width", str(args.width),
        "--height", str(args.height),
    ]

    if args.dry_run:
        print("Grim recovered client launch plan (dry run; Minecraft was not started)")
        print(f"  project        : {PROJECT_ROOT}")
        print(f"  jar            : {jar}")
        print(f"  class count    : {class_count}")
        print(f"  minecraft dir  : {minecraft_dir}")
        print(f"  fabric profile : {profile_id}")
        print(f"  java           : {java} (major {java_version})")
        print(f"  classpath jars : {len(classpath)}")
        print(f"  native jars    : {len(native_jars)} Windows x64 jars")
        print(f"  run dir        : {run_dir}")
        print(f"  mods dir       : {run_dir / 'mods'}")
        print(f"  natives dir    : {run_dir / 'natives'}")
        print(f"  main class     : {main_class}")
        print(f"  player         : {username} (offline uuid {uuid})")
        print(f"  jvm flags      : {' '.join(jvm_flags)}")
        print(f"  game args      : {' '.join(game_args)}")
        print("  result         : ready to launch")
        return 0

    installed_jar, natives_dir, dll_count = prepare_run(run_dir, jar, native_jars)
    command = [*jvm_flags, "-cp", os.pathsep.join(str(entry) for entry in classpath)]
    command.append(str(main_class))
    command.extend(game_args)

    argfile = run_dir / "launch.args"
    argfile.write_text("\n".join(quote_arg(value) for value in command), encoding="utf-8")

    log_path = run_dir / "client.log"
    creationflags = getattr(subprocess, "CREATE_NEW_PROCESS_GROUP", 0)
    with open(log_path, "w", encoding="utf-8", errors="replace") as log:
        process = subprocess.Popen(
            [str(java), f"@{argfile}"],
            cwd=str(run_dir),
            stdout=log,
            stderr=subprocess.STDOUT,
            creationflags=creationflags,
        )

    (run_dir / "client.pid").write_text(str(process.pid), encoding="utf-8")
    print(f"Launched Grim recovered client (PID {process.pid})")
    print(f"  installed jar : {installed_jar}")
    print(f"  natives       : {natives_dir} ({dll_count} DLLs)")
    print(f"  log           : {log_path}")
    print(f"  argfile       : {argfile}")
    return 0


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(
        description="Launch the recovered Grim client with Fabric Loader 0.20.1 / Minecraft 26.2."
    )
    parser.add_argument("--dry-run", action="store_true", help="resolve and print the launch plan only")
    parser.add_argument("--minecraft-dir", help="Minecraft .minecraft directory (or set MINECRAFT_DIR)")
    parser.add_argument("--java-home", help="Java 25 home or java executable (or set JAVA25_HOME)")
    parser.add_argument("--run-dir", help=f"isolated game directory (default: {DEFAULT_RUN_DIR})")
    parser.add_argument("--jar", help="recovered client jar (default: build/libs/grim-client-recovered.jar)")
    parser.add_argument("--heap", default="3G", help="Java -Xmx value (default: 3G)")
    parser.add_argument(
        "--username",
        help=f"offline player name shown in game (default: PLAYER_NAME env, then '{DEFAULT_USERNAME}')",
    )
    parser.add_argument("--uuid", help="override the offline UUID derived from the player name")
    parser.add_argument("--width", type=int, default=1280, help="window width (default: 1280)")
    parser.add_argument("--height", type=int, default=720, help="window height (default: 720)")
    parser.add_argument("--debug", action="store_true", help="enable recovery and mixin trace flags")
    args = parser.parse_args(argv)

    try:
        return run(args)
    except LaunchError as exc:
        print(f"error: {exc}", file=sys.stderr)
        return 1


if __name__ == "__main__":
    raise SystemExit(main())
