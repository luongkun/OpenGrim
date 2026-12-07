# Grim Client 5.0 recovered build

Reproducible Gradle package for the working recovered Grim client jar plus a
readable source-surface reference archive:

- Payload: `payload/grim-client-5.0.jar` (128,893,391 bytes)
- Runnable output: `build/libs/grim-client-recovered.jar`
- Source reference output: `build/libs/grim-client-5.0-source-surface.jar`
- Runtime: Minecraft **26.2**, Fabric Loader **0.20.1**, Java **25**
- Mod id: `memory_recovered`
- Entrypoints: `BundledRecovery` (preLaunch), `RecoveryEntry` (client)
- Classes: **3,920** (verification requires more than 3,900)
- Native DLLs: `native-core.dll` (240,109,056 bytes), `native-agent.dll`, `jni-bridge.dll`
- Payload SHA-256: `3d0073ac5b85a0d788398140f3c5574eff11606222acbba040fe84bf9e0acb4e`

The build does not compile the recovered reference sources. It copies the
working recovered jar byte-for-byte, then verifies the packaged mod metadata,
entrypoints, bootstrap classes, native DLLs, access widener and class count.
Repeated clean builds therefore produce the same bytes and the same SHA-256.

A second artifact, `sourceSurfaceJar`, packages the whole cleaned `source/`
tree as a readable, non-compiled reference jar. `validateSourceSurface` checks
the documented source counts before that archive is produced.

## Requirements

- Windows x64.
- JDK 21 or newer to run Gradle (the wrapper is pinned to Gradle **9.2.0**).
- Java **25** or newer to run the client.
- A Minecraft **26.2** installation with the Fabric Loader **0.20.1** profile
  (`fabric-loader-0.20.1-26.2`) already installed.
- Python 3.10+ for `run_client.py` (the `launch.ps1` wrapper uses the same script).

On this machine the Java 25 runtime is:

```text
%APPDATA%\.minecraft\jre\zulu25.32.21-ca-jre25.0.2-win_x64\bin\java.exe
```

## Build

From this directory:

```powershell
cd C:\Users\dogst\AppData\Local\Temp\opencode\grim_clean\build
.\gradlew.bat clean build
```

`build` runs the `recoveredJar` copy task, `verifyRecoveredJar`,
`validateSourceSurface` and `sourceSurfaceJar`. Expected output:

```text
build\libs\grim-client-recovered.jar
build\libs\grim-client-5.0-source-surface.jar
build\reports\recovery-verification.txt
build\reports\source-surface-validation.txt
```

Both verification reports should end with `result        : PASS`. The source
validation report must show exactly:

```text
modules           : 165 .java files (expected 165)
HUD widgets       : 21 .java files (expected 21)
GUI classes       : 46 .java files (expected 46)
hooks             : 97 .java files (expected 97)
native classes    : 911 CSV rows (expected 911)
native methods    : 20749 CSV rows (expected 20749)
decompiled C files: 912 (expected 912: 911 registrars + initClass)
```

To run only the checks, or to rebuild only the source reference archive:

```powershell
.\gradlew.bat verifyRecoveredJar
.\gradlew.bat validateSourceSurface
.\gradlew.bat sourceSurfaceJar
Get-Content .\build\reports\recovery-verification.txt
Get-Content .\build\reports\source-surface-validation.txt
```

`sourceSurfaceJar` is deterministic: file order is stable and timestamps are
not preserved. It contains the `source/` tree at the archive root plus a
manifest that marks it as `reference-only; not compiled`.

Direct `gradle build` also works if Gradle 9.x is on `PATH`; the wrapper is the
recommended and reproducible option.

## Run

First resolve the environment without starting Minecraft:

```powershell
python .\run_client.py --dry-run
```

Then launch:

```powershell
python .\run_client.py
```

The PowerShell wrapper is equivalent:

```powershell
.\launch.ps1 -DryRun
.\launch.ps1
```

The PowerShell wrapper accepts `-Heap`, `-MinecraftDir`, `-JavaHome`, `-RunDir`,
`-Jar` and `-Trace`. (`-Debug` is reserved by PowerShell; use `-Trace` for the
recovery/mixin trace flags.)

If PowerShell blocks local scripts:

```powershell
powershell -ExecutionPolicy Bypass -File .\launch.ps1
```

The launcher:

1. Finds `.minecraft` (`--minecraft-dir`, then `MINECRAFT_DIR`, then
   `%APPDATA%\.minecraft`).
2. Requires the Fabric profile `fabric-loader-0.20.1-26.2`, inheriting from
   Minecraft 26.2.
3. Finds Java 25 (`--java-home`, then `JAVA25_HOME`, then `JAVA_HOME`, then
   `.minecraft\jre`, then `java` on `PATH`) and refuses Java below 25.
4. Builds the classpath from the Minecraft/Fabric metadata and extracts the
   Windows x64 native jars.
5. Copies the recovered jar into the isolated `run\mods` directory and starts
   `net.fabricmc.loader.impl.launch.knot.KnotClient`.

It does **not** modify `.minecraft\mods`. The Fabric API 0.161.0+26.2 and
Sodium 0.9.2+mc26.2 jars bundled inside the recovered jar are loaded from its
`META-INF/jars` entries, so no separate mod downloads are needed.

Useful options:

| Option | Meaning |
|---|---|
| `--dry-run` | Print the complete launch plan; do not start Minecraft |
| `--minecraft-dir PATH` | Override the `.minecraft` directory |
| `--java-home PATH` | Java 25 home directory or `java.exe` |
| `--run-dir PATH` | Isolated game directory (default `run\`) |
| `--jar PATH` | Override the recovered jar |
| `--heap 4G` | Set `-Xmx` (default `3G`) |
| `--debug` | Add recovery/native/mixin trace flags |

Environment variables: `MINECRAFT_DIR`, `JAVA25_HOME`.

### JVM flags

The launcher uses this proven set:

```text
-Xmx3G
-XX:+UseG1GC
-Xverify:none
-Djava.library.path=<run>\natives
-Dfabric.gameDir=<run>
-Dminecraft.launcher.brand=grim-recovered
-Dminecraft.launcher.version=1.0
```

`--debug` additionally adds:

```text
-Drecovery.debugTrace=true
-Drecovery.traceNative=true
-Drecovery.traceCalls=true
-Dmixin.debug.export=true
```

A normal launch does not need the old `DumpAgent` javaagent; that agent was only
used during recovery to dump runtime classes.

After launch, the exact generated arguments are in `run\launch.args`, and the
log is `run\client.log`. For a manual launch with an already generated argfile:

```powershell
& "$env:APPDATA\.minecraft\jre\zulu25.32.21-ca-jre25.0.2-win_x64\bin\java.exe" "@run\launch.args"
```

Run that from `build\`, because the argfile contains paths for this project.

## Source and reference material

`source/` contains recovered mapping and decompiled material. It is excluded
from compilation because this project applies only Gradle's `base` plugin and
never declares a Java source set:

```text
source\mapping\     3 CSV mappings (165 modules, 21 HUD widgets)
source\modules\     165 readable module skeletons
source\hud\         21 HUD widget skeletons (classes currently in package a)
source\gui\         46 GUI / ClientMenu reference classes
source\hooks\       97 hook / Mixin reference classes
source\native_map\  911 native classes, 20,749 native methods, 912 C decompilations
```

The `sourceSurfaceJar` task packages this tree as a reference archive; it does
not compile it. See `source\README.md` for details. Native method bodies remain
in `recovery-bundle/native/native-core.dll`; the Java layer alone cannot
reproduce them.

## Verification details

`verifyRecoveredJar` fails the build unless all of the following are true:

- `fabric.mod.json` exists and parses as JSON.
- `preLaunch` contains `BundledRecovery`; `client` contains `RecoveryEntry`.
- `depends` declares `fabricloader >=0.20.1`, `minecraft 26.2`, `java >=25`.
- `BundledRecovery.class`, `RecoveryEntry.class`, `NativeBootstrap.class` exist.
- All three native DLLs exist, are non-empty, and start with the PE `MZ` magic.
- `recovered.accesswidener` exists.
- The jar contains more than 3,900 `.class` entries (currently 3,920).
- The output jar is byte-identical to `payload/grim-client-5.0.jar`.

`validateSourceSurface` fails the build unless:

- `source/modules/` contains exactly **165** `.java` files.
- `source/hud/` contains exactly **21** `.java` files.
- `source/gui/` contains exactly **46** `.java` files.
- `source/hooks/` contains exactly **97** `.java` files.
- `source/native_map/classes.csv` has exactly **911** data rows.
- `source/native_map/methods.csv` has exactly **20,749** data rows.
- `source/native_map/decomp/` has exactly **912** `.c` files
  (911 registrar decompilations plus `initClass`).
- The matching index CSVs (`mapping/modules.csv`, `mapping/hud_widgets.csv`,
  `modules/index.csv`, `gui/index.csv`, `hooks/index.csv`) and
  `native_map/summary.json` agree with those totals.

## Limitations

- The source tree is **reference material, not a compilable Java project**.
  The 165 module skeletons import or use obfuscated package-`a` classes that are
  not present as sources. A generated-stub compile was evaluated and rejected
  as misleading: stubs would have to invent member signatures for 99 imported
  package-`a` types plus additional unqualified obfuscated types, and the
  payload classes are Java 25 classfile version 69 while the available Gradle
  JDK is 21/22.
- Three module files still contain decompiler control-flow pseudo-syntax that
  is not valid Java: `source/modules/CLIENT/Protect.java` (`** continue`,
  `** case`), `source/modules/VISUALS/BlockESP.java` (`import native.Loader;`)
  and `source/modules/VISUALS/Nametags.java` (`** GOTO`). They are preserved
  as recovered evidence rather than edited.
- Native method bodies are in `native-core.dll`, not in the source tree. The
  readable Java surface cannot reproduce native behaviour by itself.
- `sourceSurfaceJar` proves packaging and count integrity only. It does not
  prove that the reference sources compile, match byte-for-byte, or can replace
  the recovered payload jar. The runnable artifact remains the byte-identical
  payload copy verified by `verifyRecoveredJar`.

## Troubleshooting

- **Java 25 required**: install a Java 25 runtime or set `JAVA25_HOME`. Gradle
  itself may run on Java 21+, but the game will not.
- **Fabric profile missing**: install Fabric Loader 0.20.1 for Minecraft 26.2
  with the official Fabric installer so the version directory
  `fabric-loader-0.20.1-26.2` appears under `.minecraft\versions`.
- **Missing libraries/assets**: start Minecraft 26.2 once with the official
  launcher so its libraries and asset index are present.
- **Out of memory**: raise `--heap` (for example `--heap 4G`).
- **Verification fails**: read `build\reports\recovery-verification.txt`; the
  failing checks are listed at the end.
