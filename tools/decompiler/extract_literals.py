#!/usr/bin/env python3
"""Stage 2, step 1: extract every encrypted literal from the decompiled source.

Scheme recovered from the bytecode:

    long varN = d ^ C;                          // C = per-method class constant
    int  len  = b<"c">(IDX, K ^ varN);          // decoder -> length or char code
    int[] buf = new int[len];
    buf[i]   = b<"c">(IDX_i, K_i ^ varN);
    String s = c<"...">(buf, K, varN);          // int[] -> String

`d` is a per-class static long only known at runtime, so we emit the
(class, varN, C) and (class, idx, K, varN) tables and let the agent finish the
arithmetic while the client is live.

Output:
    literals.tsv   class<TAB>const_name<TAB>C
    calls.tsv      class<TAB>idx<TAB>K<TAB>varN
"""
from __future__ import annotations

import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
# decompiled_full is the case-sensitive re-decompile (a/X6.java and a/x6.java
# coexist there); the old decompiled/ tree lost every case-shadowed class.
_full = ROOT / "decompiled_full"
SRC = _full if _full.is_dir() and any(_full.rglob("*.java")) else ROOT / "decompiled"
OUT = ROOT / "tools" / "decompiler" / "out"

# The per-class salt field is not always named `d`; any single identifier works.
CONST_RE = re.compile(r"long\s+(var[\w$]*)\s*=\s*([A-Za-z_$][\w$]*)\s*\^\s*(-?\d+)L\s*;")
INPLACE_RE = re.compile(r"(var[\w$]*)\s*=\s*([A-Za-z_$][\w$]*)\s*\^\s*\1\s*;")
# The decoder call site is any single-letter receiver, e.g.
#     b<"c">(19748, 2033635723154250756L ^ var1)
#     a<"k">(1178,  4368899905168665124L ^ var1)
CALL_RE = re.compile(
    r'([A-Za-z_$][\w$]*)<"([^"]*)">\(\s*(\d+)\s*,\s*(-?\d+)L\s*\^\s*([A-Za-z_$][\w$]*)'
)

PKG_RE = re.compile(r"(?m)^\s*package\s+([\w.]+)\s*;")
# Declared top-level type in the file body. The file NAME is unreliable:
# on a case-insensitive FS Vineflower's a/X6.java was overwritten by a/x6.java,
# so the surviving file's name lies about which class its body declares.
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


SIG_RE = re.compile(r"(\w+)\s*\(([^)]*)\)\s*(?:throws[\w,\s]*)?\{\s*$")
KEYWORDS = {"if", "while", "for", "catch", "switch", "return", "new", "synchronized"}


def method_spans(text: str):
    """[(start, end, key)] for each method/constructor body, key = name(types).

    Line-based: Vineflower emits members at 3-space indent and the signature
    line ends with '{'. (A regex over the whole file backtracks badly on the
    maze-style bodies of the giant machinery classes.)
    """
    spans = []
    offset = 0
    for line in text.splitlines(True):
        stripped = line.strip()
        indent = len(line) - len(line.lstrip())
        if indent == 3 and "(" in stripped and stripped.endswith("{"):
            m = SIG_RE.search(stripped)
            if m and m.group(1) not in KEYWORDS:
                brace = offset + line.find("{")
                depth, j = 0, brace
                while j < len(text):
                    if text[j] == "{":
                        depth += 1
                    elif text[j] == "}":
                        depth -= 1
                        if depth == 0:
                            break
                    j += 1
                types = []
                params = m.group(2).strip()
                if params:
                    for p in params.split(","):
                        toks = [t for t in re.split(r"\s+", p.strip()) if t]
                        types.append(" ".join(toks[:-1]) if len(toks) > 1 else toks[0])
                spans.append((brace, j, f"{m.group(1)}({','.join(types)})"))
        offset += len(line)
    spans.sort()
    return spans


def enclosing_method(spans, pos: int) -> str:
    key = ""
    for start, end, k in spans:
        if start <= pos <= end:
            key = k
    return key


def main() -> int:
    OUT.mkdir(parents=True, exist_ok=True)
    consts_path = OUT / "literals.tsv"
    calls_path = OUT / "calls.tsv"

    files = sorted(SRC.rglob("*.java"))
    n_consts = n_calls = 0
    classes = set()

    with consts_path.open("w", encoding="utf-8") as cf, \
         calls_path.open("w", encoding="utf-8") as kf:
        for path in files:
            rel = path.relative_to(SRC).with_suffix("")
            fallback = "a." + rel.name if rel.parent.name == "a" else ".".join(rel.parts)
            try:
                text = path.read_text(encoding="utf-8", errors="replace")
            except OSError:
                continue
            cls = declared_class(text, fallback)
            if cls in classes:
                # Same runtime class decompiled twice (plain entry plus the
                # recovery-bundle.hooks duplicate): emit it once.
                continue
            classes.add(cls)

            consts = list(CONST_RE.findall(text))
            # Second declaration shape, used by constructors:
            #     private _1(long var1) {  var1 = a ^ var1;  ... }
            # The salt field is folded into the parameter in place, so there is
            # no separate constant to add — just map varN -> field.
            inplace = INPLACE_RE.findall(text)
            if consts or inplace:
                seen = set()
                for name, field, c in consts:
                    key = (name, field, c)
                    if key in seen:
                        continue
                    seen.add(key)
                    cf.write(f"{cls}\t{name}\t{field}\t{c}\n")
                    n_consts += 1

            # `varN` is reused across methods with different bases, so a name
            # alone is ambiguous. Resolve each call site against the most recent
            # declaration *before* it, which matches the source order Vineflower
            # emits (declaration then use).
            chain: list[tuple[int, str, str, int]] = []   # (offset, name, field, k)
            for m in CONST_RE.finditer(text):
                name, field, c = m.group(1), m.group(2), int(m.group(3))
                chain.append((m.start(), name, field, c))
            for m in INPLACE_RE.finditer(text):
                name, field = m.group(1), m.group(2)
                chain.append((m.start(), name, field, 0))

            def lookup(var: str, pos: int):
                """Nearest preceding declaration of `var`, following field chains."""
                base, acc = var, 0
                for _ in range(8):
                    best = None
                    for off, name, field, c in chain:
                        if name == base and off < pos:
                            best = (off, field, c)
                    if best is None:
                        break
                    _, base, acc2 = best
                    acc ^= acc2
                    if base == var:
                        break
                return base, acc

            spans = method_spans(text)
            for m in CALL_RE.finditer(text):
                receiver, indy, idx, k, var = m.group(1), m.group(2), m.group(3), int(m.group(4)), m.group(5)
                field, acc = lookup(var, m.start())
                kf.write(f"{cls}\t{idx}\t{k ^ acc}\t{field}\t{indy}\t{receiver}\t{enclosing_method(spans, m.start())}\n")
                n_calls += 1

    print(f"classes with literals : {len(classes)}")
    print(f"class constants       : {n_consts}  -> {consts_path}")
    print(f"literal call sites    : {n_calls}  -> {calls_path}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
