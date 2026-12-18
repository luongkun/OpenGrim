#!/usr/bin/env python3
"""Step 3+4 of RECOVERY_NOTES section 5: rebuild plaintext + rewrite sources.

Decoder pattern in the decompiled bodies (verified on a.x6 constructor):

    int[] buf = new int[b<"c">(LENIDX, KL ^ var1)];
    buf[0] = b<"c">(IDX0, K0 ^ var1);
    buf[b<"c">(IDX6, K6 ^ var1)] = b<"c">(IDX6V, K6V ^ var1);   // index can itself be a decoder call
    ...
    this.x = new Thing(this, c<"Ú">(buf, KJ, var1));            // int[] -> String join

Reconstruction therefore follows the BUFFER SEQUENCE, not (class, K) groups:
resolve length, resolve each fill's index and value, order by index.

Tier A: a whole valid sequence + following join call collapses to one
        Java string literal; the fill statements are deleted.
Tier B: every remaining decoder call is inlined as its decoded int code.

Inputs : decompiled_full/ (case-sensitive Vineflower tree)
         tools/decompiler/out/decoded.tsv   class idx K^acc code|ERR:...
Outputs: full_sources/ (case-sensitive NTFS dir, rewritten tree)
         tools/decompiler/out/strings.tsv   class <TAB> plaintext
         tools/decompiler/out/rewrite_report.txt

decoded.tsv is keyed by (class, idx, K^acc): the same idx with a different
salt is a different code, so (class, idx) alone is not a safe key.
"""
from __future__ import annotations

import json
import re
import shutil
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
SRC = ROOT / "decompiled_full"
OUT = ROOT / "tools" / "decompiler" / "out"
DEST = ROOT / "full_sources"

CONST_RE = re.compile(r"long\s+(var[\w$]*)\s*=\s*([A-Za-z_$][\w$]*)\s*\^\s*(-?\d+)L\s*;")
INPLACE_RE = re.compile(r"(var[\w$]*)\s*=\s*([A-Za-z_$][\w$]*)\s*\^\s*\1\s*;")
DEC = r'[A-Za-z_$][\w$]*<"[^"]*">\(\s*\d+\s*,\s*-?\d+L\s*\^\s*[A-Za-z_$][\w$]*\)'
CALL_RE = re.compile(
    r'([A-Za-z_$][\w$]*)<"([^"]*)">\(\s*(\d+)\s*,\s*(-?\d+)L\s*\^\s*([A-Za-z_$][\w$]*)\)'
)
SEQ_RE = re.compile(
    r"(?m)^[ \t]*(?:int\[\]\s+)?(?P<buf>[A-Za-z_$][\w$]*)\s*=\s*new\s+int\[\s*"
    r"(?P<len>" + DEC + r")\s*\]\s*;\n"
    r"(?P<fills>(?:[ \t]*(?P=buf)\[(?:\d+|" + DEC + r")\]\s*=\s*" + DEC + r"\s*;\n(?:[ \t]*\n)?)+)"
)
# var-len variant: int len = decoder(...); int[] buf = new int[len]; ...
SEQ2_RE = re.compile(
    r"(?m)^[ \t]*(?:int\[\]\s+)?(?P<buf>[A-Za-z_$][\w$]*)\s*=\s*new\s+int\[\s*"
    r"(?P<lenvar>[A-Za-z_$][\w$]*)\s*\]\s*;\n"
    r"(?P<fills>(?:[ \t]*(?P=buf)\[(?:\d+|" + DEC + r")\]\s*=\s*" + DEC + r"\s*;\n(?:[ \t]*\n)?)+)"
)
FILL_RE = re.compile(
    r"[ \t]*[A-Za-z_$][\w$]*\[(?P<idx>\d+|" + DEC + r")\]\s*=\s*(?P<val>" + DEC + r")\s*;\n"
)
JOIN_RE = re.compile(
    r'[A-Za-z_$][\w$]*<"[^"]*">\(\s*(?P<buf>[A-Za-z_$][\w$]*)\s*,\s*-?\d+L\s*,\s*[A-Za-z_$][\w$]*\s*\)'
)
PKG_RE = re.compile(r"(?m)^\s*package\s+([\w.]+)\s*;")
DECL_RE = re.compile(
    r"(?m)^\s*(?:public\s+|final\s+|abstract\s+|static\s+|sealed\s+|non-sealed\s+)*"
    r"(?:class|interface|enum|record|@interface)\s+([A-Za-z_$][\w$]*)"
)


def declared_class(text: str, fallback: str) -> str:
    pkg = PKG_RE.search(text)
    decl = DECL_RE.search(text)
    if pkg and decl:
        return f"{pkg.group(1)}.{decl.group(1)}"
    return fallback


class Decoder:
    """Maps a decoder call occurrence in one file to its decoded code."""

    def __init__(self, text: str, cls: str, table: dict, str_table: dict | None = None):
        self.cls = cls
        self.table = table
        self.str_table = str_table or {}
        self.chain = []
        for m in CONST_RE.finditer(text):
            self.chain.append((m.start(), m.group(1), m.group(2), int(m.group(3))))
        for m in INPLACE_RE.finditer(text):
            self.chain.append((m.start(), m.group(1), m.group(2), 0))
        self.chain.sort()

    def _lookup(self, var: str, pos: int):
        base, acc = var, 0
        for _ in range(8):
            best = None
            for off, name, field, c in self.chain:
                if name == base and off < pos:
                    best = (off, field, c)
            if best is None:
                break
            _, base, acc2 = best
            acc ^= acc2
            if base == var:
                break
        return base, acc

    def code_at(self, pos: int, idx: int, k_orig: int, var: str):
        _field, acc = self._lookup(var, pos)
        return self.table.get((self.cls, idx, k_orig ^ acc))

    def string_at(self, pos: int, idx: int, k_orig: int, var: str):
        _field, acc = self._lookup(var, pos)
        return self.str_table.get((self.cls, idx, k_orig ^ acc))

    def code_for(self, call_text: str, base_pos: int):
        m = CALL_RE.match(call_text)
        if not m:
            return None
        return self.code_at(base_pos, int(m.group(3)), int(m.group(4)), m.group(5))


def decode_match_at(dec: Decoder, text: str, m: re.Match, group: str):
    return dec.code_for(m.group(group), m.start(group))


def resolve_sequence(text: str, m: re.Match, dec: Decoder, length_override=None):
    """Return plaintext if the buffer sequence is complete and consistent."""
    if length_override is not None:
        length = length_override
    else:
        length = decode_match_at(dec, text, m, "len")
    if length is None or length < 0 or length > 100000:
        return None
    fills_text = m.group("fills")
    fills_base = m.start("fills")
    chars: dict[int, int] = {}
    for fm in FILL_RE.finditer(fills_text):
        idx_txt = fm.group("idx")
        if idx_txt.isdigit():
            pos_idx = int(idx_txt)
        else:
            pos_idx = dec.code_for(idx_txt, fills_base + fm.start("idx"))
            if pos_idx is None:
                return None
        val = dec.code_for(fm.group("val"), fills_base + fm.start("val"))
        if val is None or not (0 <= val <= 0x10FFFF) or 0xD800 <= val <= 0xDFFF:
            return None
        if pos_idx in chars and chars[pos_idx] != val:
            return None
        chars[pos_idx] = val
    if set(chars) != set(range(length)):
        return None
    return "".join(chr(chars[i]) for i in range(length))


def java_string_literal(s: str) -> str:
    out = []
    for ch in s:
        o = ord(ch)
        if ch == '"':
            out.append('\\"')
        elif ch == "\\":
            out.append("\\\\")
        elif ch == "\n":
            out.append("\\n")
        elif ch == "\r":
            out.append("\\r")
        elif ch == "\t":
            out.append("\\t")
        elif o < 0x20 or o == 0x7F:
            out.append(f"\\u{o:04x}")
        else:
            out.append(ch)
    return '"' + "".join(out) + '"'


def rewrite_file(text: str, cls: str, table: dict, strings_out: list, str_table: dict | None = None):
    dec = Decoder(text, cls, table, str_table)
    tier_a = 0
    # Tier A: collapse buffer sequences, rescanning after each splice.
    while True:
        applied = False
        candidates = []
        for m in SEQ_RE.finditer(text):
            candidates.append((m.start(), m, None))
        for m in SEQ2_RE.finditer(text):
            # length from the nearest preceding `lenvar = decoder(...)`
            lenvar = m.group("lenvar")
            assign = None
            for am in re.finditer(
                    r"(?m)^[ \t]*(?:int\s+)?" + re.escape(lenvar) + r"\s*=\s*(" + DEC + r")\s*;",
                    text[:m.start()]):
                assign = am
            if assign is None:
                continue
            lm = CALL_RE.match(assign.group(1))
            lcode = dec.code_at(assign.start(1), int(lm.group(3)), int(lm.group(4)), lm.group(5)) if lm else None
            if lcode is None:
                continue
            candidates.append((m.start(), m, lcode))
        candidates.sort(key=lambda c: c[0])
        for _start, m, lcode in candidates:
            plain = resolve_sequence(text, m, dec, lcode)
            if plain is None:
                continue
            # join call ahead; guard: no other use/reassignment of buf in between
            buf = m.group("buf")
            tail = text[m.end():m.end() + 6000]
            jm = None
            for cand in JOIN_RE.finditer(tail):
                if cand.group("buf") == buf:
                    jm = cand
                    break
            if jm is None:
                continue
            between = tail[:jm.start()]
            if re.search(r"\b" + re.escape(buf) + r"\s*(\[|=)", between):
                continue
            join_start = m.end() + jm.start()
            join_end = m.end() + jm.end()
            new_text = text[:m.start()] + text[m.end():join_start] \
                + java_string_literal(plain) + text[join_end:]
            strings_out.append((cls, plain))
            tier_a += 1
            text = new_text
            dec = Decoder(text, cls, table, str_table)
            applied = True
            break
        if not applied:
            break

    # Tier B: inline every remaining decoder call as its int code.
    tier_b = 0
    unresolved = 0

    def repl(m: re.Match) -> str:
        nonlocal tier_b, unresolved
        s = dec.string_at(m.start(), int(m.group(3)), int(m.group(4)), m.group(5))
        if s is not None:
            tier_b += 1
            strings_out.append((cls, s))
            return java_string_literal(s)
        code = dec.code_at(m.start(), int(m.group(3)), int(m.group(4)), m.group(5))
        if code is None:
            unresolved += 1
            return m.group(0)
        tier_b += 1
        return str(code)

    text = CALL_RE.sub(repl, text)
    return text, tier_a, tier_b, unresolved


def load_decoded():
    import base64
    path = OUT / "decoded.tsv"
    if not path.is_file():
        raise SystemExit(f"missing {path}; run the probe client first")
    table, str_table = {}, {}
    ok = err = nstr = 0
    with path.open(encoding="utf-8") as fh:
        for line in fh:
            p = line.rstrip("\n").split("\t")
            if len(p) < 4:
                continue
            if p[3].startswith("ERR"):
                err += 1
                continue
            if p[3].startswith("S:"):
                str_table[(p[0], int(p[1]), int(p[2]))] = base64.b64decode(p[3][2:]).decode("utf-8", "replace")
                nstr += 1
            else:
                table[(p[0], int(p[1]), int(p[2]))] = int(p[3])
            ok += 1
    print(f"decoded ok={ok} (strings={nstr}) err={err}")
    return table, str_table


def enable_case_sensitive(path: Path):
    path.mkdir(parents=True, exist_ok=True)
    r = subprocess.run(["fsutil", "file", "setCaseSensitiveInfo", str(path), "enable"],
                       capture_output=True, text=True)
    print("fsutil:", (r.stdout + r.stderr).strip())


def main() -> int:
    if not SRC.is_dir():
        raise SystemExit(f"missing {SRC}; run run-full-cs.ps1 first")
    table, str_table = load_decoded()
    OUT.mkdir(parents=True, exist_ok=True)

    if DEST.exists():
        shutil.rmtree(DEST)
    enable_case_sensitive(DEST)

    strings: list[tuple[str, str]] = []
    stats = {"files": 0, "tier_a": 0, "tier_b": 0, "unresolved": 0, "other_files": 0}
    for path in sorted(SRC.rglob("*")):
        if not path.is_file():
            continue
        rel = path.relative_to(SRC)
        out_path = DEST / rel
        out_path.parent.mkdir(parents=True, exist_ok=True)
        if path.suffix == ".java":
            text = path.read_text(encoding="utf-8", errors="replace")
            fallback = "a." + rel.stem if rel.parent.name == "a" else ".".join(rel.with_suffix("").parts)
            cls = declared_class(text, fallback)
            new_text, a, b, u = rewrite_file(text, cls, table, strings, str_table)
            out_path.write_text(new_text, encoding="utf-8")
            stats["files"] += 1
            stats["tier_a"] += a
            stats["tier_b"] += b
            stats["unresolved"] += u
        else:
            shutil.copy2(path, out_path)
            stats["other_files"] += 1

    def tsv_escape(s: str) -> str:
        return (s.replace("\\", "\\\\").replace("\t", "\\t")
                 .replace("\n", "\\n").replace("\r", "\\r"))

    with (OUT / "strings.tsv").open("w", encoding="utf-8") as fh:
        for cls, plain in strings:
            fh.write(f"{cls}\t{tsv_escape(plain)}\n")

    remaining = 0
    for path in DEST.rglob("*.java"):
        remaining += len(CALL_RE.findall(path.read_text(encoding="utf-8", errors="replace")))

    report = [
        f"source dir        : {SRC}",
        f"dest dir          : {DEST}",
        f"java files        : {stats['files']}",
        f"non-java copied   : {stats['other_files']}",
        f"tierA sequences   : {stats['tier_a']} strings collapsed",
        f"tierB inlined     : {stats['tier_b']} decoder calls -> int codes",
        f"unresolved calls  : {stats['unresolved']}",
        f"strings.tsv rows  : {len(strings)}",
        f"decoder calls left: {remaining} (unresolved ones only)",
    ]
    (OUT / "rewrite_report.txt").write_text("\n".join(report) + "\n", encoding="utf-8")
    print("\n".join(report))
    return 0


if __name__ == "__main__":
    sys.exit(main())
