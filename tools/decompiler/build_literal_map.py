#!/usr/bin/env python3
"""Step 1 of RECOVERY_NOTES section 5: build literal_map.tsv.

Parses the constant pool of every .class entry in payload/grim-client-5.0.jar
and emits, per zip entry, the real runtime class name (this_class). The zip
entry name (a/X6.class) does NOT match the declared class (a/x6); all other
artifacts (calls.tsv, literals.tsv) are keyed by entry name while the JVM
knows the class by its this_class. This map joins the three name layers.

Output:
    out/literal_map.tsv   entry<TAB>runtime_class   (entry without .class, dotted)
    out/jar_fields.tsv    entry<TAB>runtime<TAB>field<TAB>descriptor<TAB>access
    out/literal_map_report.txt

Usage: python build_literal_map.py [path-to-jar]
"""
from __future__ import annotations

import struct
import sys
import zipfile
from collections import Counter, defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
OUT = ROOT / "tools" / "decompiler" / "out"
DEFAULT_JAR = ROOT / "payload" / "grim-client-5.0.jar"


def parse_class(data: bytes):
    """Return (this_class_internal_name, [(name, desc, access), ...])."""
    if len(data) < 10 or data[:4] != b"\xca\xfe\xba\xbe":
        raise ValueError("bad magic")
    pos = 8
    (cp_count,) = struct.unpack_from(">H", data, pos)
    pos += 2
    cp: dict[int, tuple[int, object]] = {}
    i = 1
    while i < cp_count:
        tag = data[pos]
        pos += 1
        if tag == 1:  # Utf8
            (ln,) = struct.unpack_from(">H", data, pos)
            pos += 2
            cp[i] = (tag, data[pos:pos + ln].decode("utf-8", "replace"))
            pos += ln
        elif tag == 7:  # Class
            (ni,) = struct.unpack_from(">H", data, pos)
            pos += 2
            cp[i] = (tag, ni)
        elif tag in (8, 16, 19, 20):  # String, MethodType, Module, Package
            (ni,) = struct.unpack_from(">H", data, pos)
            pos += 2
            cp[i] = (tag, ni)
        elif tag in (3, 4):  # Integer, Float
            pos += 4
            cp[i] = (tag, None)
        elif tag in (5, 6):  # Long, Double (two slots)
            pos += 8
            cp[i] = (tag, None)
            i += 1
            cp[i] = (0, None)
        elif tag in (9, 10, 11, 12, 17, 18):  # refs, NameAndType, Dynamic, Indy
            pos += 4
            cp[i] = (tag, None)
        elif tag == 15:  # MethodHandle
            pos += 3
            cp[i] = (tag, None)
        else:
            raise ValueError(f"unknown cp tag {tag} at entry {i}")
        i += 1

    def utf8(idx: int) -> str:
        t, v = cp.get(idx, (0, ""))
        return v if t == 1 else ""

    _access, this_idx, _super_idx, _nif = struct.unpack_from(">HHHH", data, pos)
    pos += 8
    _tag, name_idx = cp.get(this_idx, (0, 0))
    this_name = utf8(name_idx) if isinstance(name_idx, int) else ""
    # interfaces
    (nif,) = struct.unpack_from(">H", data, pos - 2) if False else (0,)
    # re-read properly: we already consumed interfaces count above incorrectly;
    # fields start after interfaces array. Recompute from pos:
    # pos currently points at interfaces_count? No: unpack consumed access,
    # this, super, interfaces_count (4 shorts). So next is interfaces array.
    (if_count,) = struct.unpack_from(">H", data, pos - 2)
    pos += 2 * if_count
    (fields_count,) = struct.unpack_from(">H", data, pos)
    pos += 2
    fields = []
    for _ in range(fields_count):
        acc, ni, di = struct.unpack_from(">HHH", data, pos)
        pos += 6
        fields.append((utf8(ni), utf8(di), acc))
        (attr_count,) = struct.unpack_from(">H", data, pos)
        pos += 2
        for _ in range(attr_count):
            (aln,) = struct.unpack_from(">I", data, pos + 2)
            pos += 6 + aln
    return this_name, fields


def main() -> int:
    jar_path = Path(sys.argv[1]) if len(sys.argv) > 1 else DEFAULT_JAR
    OUT.mkdir(parents=True, exist_ok=True)
    entries = []
    fields_rows = []
    errors = []
    with zipfile.ZipFile(jar_path) as zf:
        for name in zf.namelist():
            if not name.endswith(".class"):
                continue
            try:
                this_name, fields = parse_class(zf.read(name))
            except Exception as e:  # noqa: BLE001
                errors.append((name, str(e)))
                continue
            entry_dotted = name[:-6].replace("/", ".")
            runtime_dotted = this_name.replace("/", ".")
            entries.append((entry_dotted, runtime_dotted))
            for fname, fdesc, acc in fields:
                fields_rows.append((entry_dotted, runtime_dotted, fname, fdesc, acc))

    with (OUT / "literal_map.tsv").open("w", encoding="utf-8") as fh:
        for e, r in entries:
            fh.write(f"{e}\t{r}\n")
    with (OUT / "jar_fields.tsv").open("w", encoding="utf-8") as fh:
        for row in fields_rows:
            fh.write("\t".join(str(x) for x in row) + "\n")

    mismatch = [(e, r) for e, r in entries if e != r]
    by_runtime: dict[str, list[str]] = defaultdict(list)
    for e, r in entries:
        by_runtime[r].append(e)
    dup_runtime = {r: es for r, es in by_runtime.items() if len(es) > 1}
    case_only = [(e, r) for e, r in mismatch if e.lower() == r.lower()]

    report = [
        f"jar                : {jar_path}",
        f"class entries      : {len(entries)}",
        f"parse errors       : {len(errors)}",
        f"entry != runtime   : {len(mismatch)}",
        f"  case-only diff   : {len(case_only)}",
        f"runtime classes    : {len(by_runtime)}",
        f"dup runtime groups : {len(dup_runtime)}",
        f"fields rows        : {len(fields_rows)}",
        "",
        "sample mismatches:",
        *[f"  {e} -> {r}" for e, r in mismatch[:10]],
        "",
        "sample dup runtime groups:",
        *[f"  {r} <- {', '.join(es)}" for r, es in list(dup_runtime.items())[:10]],
    ]
    if errors:
        report += ["", "errors:", *[f"  {n}: {e}" for n, e in errors[:20]]]
    (OUT / "literal_map_report.txt").write_text("\n".join(report) + "\n", encoding="utf-8")
    print("\n".join(report))
    return 0


if __name__ == "__main__":
    sys.exit(main())
