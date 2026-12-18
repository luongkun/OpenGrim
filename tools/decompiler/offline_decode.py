#!/usr/bin/env python3
"""Offline sweep: fill ERR rows of decoded.tsv using the verified Python
decoder model (decoder_model.py) + runtime pool dumps (pools.tsv).

For each (class, indy, hint) group, search for a combination
  (pool copy, pool field, constant, xor-mask X with salt = k ^ X)
that reproduces every agent-decoded row of the group; then apply it to the
group's ERR rows. Groups with no agent successes use the class constants
(parsed from pure-Java clone sources, or brute-forced for native clones)
and accept only if every sampled ERR row decodes plausibly
(seed in pool, int in range / string PKCS5-valid and printable).

Inputs (defaults under run/probe-out):
  calls.tsv  pools.tsv  decoded.tsv  probe.log (capture masks)  params.tsv
Source consts from decompiled_full/.
Output:
  tools/decompiler/out/decoded_merged.tsv   (agent rows, ERR filled offline)
  tools/decompiler/out/offline_report.txt
"""
from __future__ import annotations

import base64
import collections
import re
import struct
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(Path(__file__).resolve().parent))
import decoder_model as dm  # noqa: E402

PROBE = ROOT / "run" / "probe-out"
SRC = ROOT / "decompiled_full"
OUT = ROOT / "tools" / "decompiler" / "out"


def load_pools():
    pools = collections.defaultdict(lambda: collections.defaultdict(dict))
    longs = collections.defaultdict(dict)
    path = PROBE / "pools.tsv"
    if not path.is_file():
        raise SystemExit(f"missing {path}; run the probe first")
    for line in path.read_text(errors="ignore").splitlines():
        p = line.split("\t")
        if len(p) < 4:
            continue
        cls, fld, idx, val = p[0], p[1], p[2], p[3]
        if idx == "-1":
            try:
                longs[cls][fld] = int(val)
            except ValueError:
                pass
        elif idx == "-2":
            try:
                pools[cls][fld][-2] = int(val)  # array length marker
            except ValueError:
                pass
        else:
            pools[cls][fld][int(idx)] = val
    return pools, longs


def load_params():
    by_cls = collections.defaultdict(set)
    path = PROBE / "params.tsv"
    if path.is_file():
        for line in path.read_text(errors="ignore").splitlines():
            p = line.split("\t")
            if len(p) >= 5:
                by_cls[p[0].replace("/", ".")].add(int(p[4]))
    return by_cls


def load_literals():
    """cls -> distinct C constants from literals.tsv (for XOR-pair masks)."""
    by_cls = collections.defaultdict(list)
    seen = collections.defaultdict(set)
    path = OUT / "literals.tsv"
    if path.is_file():
        for line in path.read_text(errors="ignore").splitlines():
            p = line.split("\t")
            if len(p) >= 4:
                c = int(p[3])
                if c not in seen[p[0]]:
                    seen[p[0]].add(c)
                    by_cls[p[0]].append(c)
    return by_cls


def load_masks():
    masks = collections.defaultdict(dict)  # cls -> indy -> mask
    log = PROBE / "probe.log"
    if log.is_file():
        for m in re.finditer(r"capture-mask for (\S+) (\S+) score .* mask=(-?\d+)",
                             log.read_text(errors="ignore")):
            indy = m.group(2).split("\x01")[0]
            masks[m.group(1)][indy] = int(m.group(3))
    return masks


def source_consts(cls: str):
    """(C_str, C_int) parsed from pure-Java clone bodies, or (None, None)."""
    rel = cls.replace(".", "/") + ".java"
    p = SRC / rel
    if not p.is_file():
        return None, None
    t = p.read_text(errors="ignore")

    def body_const(sig_rx):
        m = re.search(sig_rx, t)
        if not m:
            return None
        i = t.find("{", m.start())
        depth, j = 0, i
        while j < len(t):
            if t[j] == "{":
                depth += 1
            elif t[j] == "}":
                depth -= 1
                if depth == 0:
                    break
            j += 1
        cm = re.search(r"32767L\)\s*\^\s*(\d+)", t[i:j])
        return int(cm.group(1)) if cm else None

    c_str = body_const(r"static\s+String\s+a\(int\s+\w+,\s*long\s+\w+\)")
    c_int = body_const(r"static\s+int\s+b\(int\s+\w+,\s*long\s+\w+\)")
    c_long = body_const(r"static\s+long\s+c\(int\s+\w+,\s*long\s+\w+\)")
    return c_str, c_int, c_long


def is_decimal(s: str) -> bool:
    return re.fullmatch(r"-?\d+", s) is not None


def printable_ratio(s: str) -> float:
    if not s:
        return 0.0
    ok = sum(1 for ch in s if ch >= " " and ch != "\x7f")
    return ok / len(s)




# ---------------- SSA expression evaluation for unresolved var hints ----------------
# Some call sites use a long local whose definition the extractor's simple
# chain lookup cannot fold (bit-slicing expressions, lambda captures such as
# var2xx, in-place updates). For those groups we evaluate the local's value
# at the call site directly: walk assignments in the enclosing method in
# order, with fields seeded from the runtime longs dump and long parameters
# seeded from captured runtime values (only when a parameter was captured
# with exactly one distinct value).

M64 = (1 << 64) - 1
SSA_ASSIGN_RE = re.compile(r"(?<![\w$.])(?:long\s+)?([A-Za-z_$][\w$]*)\s*=(?!=)\s*([^;]+);")
SSA_TOKEN_RE = re.compile(r"\s*(?:(0[xX][0-9a-fA-F]+|\d+)L?|([A-Za-z_$][\w$]*)|(>>>|<<|>>|\(long\)|\(int\)|\(byte\)|\(short\)|\(char\)|[-+*%^|&~()]))")


def _ssa_wrap(v):
    return v & M64


def _ssa_eval(expr, env):
    """Evaluate a Java long expression; raise ValueError on anything exotic."""
    toks = []
    pos = 0
    while pos < len(expr):
        if expr[pos].isspace():
            pos += 1
            continue
        m = SSA_TOKEN_RE.match(expr, pos)
        if not m or m.start() != pos:
            raise ValueError(f"bad token at {expr[pos:]!r}")
        pos = m.end()
        if m.group(1) is not None:
            toks.append(("num", int(m.group(1), 0)))
        elif m.group(2) is not None:
            toks.append(("id", m.group(2)))
        else:
            toks.append(("op", m.group(3)))
    state = [0]

    def peek():
        return toks[state[0]] if state[0] < len(toks) else (None, None)

    def parse_expr():
        v = parse_or()
        return v

    def parse_or():
        v = parse_xor()
        while peek() == ("op", "|"):
            state[0] += 1
            v = _ssa_wrap(v | parse_xor())
        return v

    def parse_xor():
        v = parse_and()
        while peek() == ("op", "^"):
            state[0] += 1
            v = _ssa_wrap(v ^ parse_and())
        return v

    def parse_and():
        v = parse_shift()
        while peek() == ("op", "&"):
            state[0] += 1
            v = _ssa_wrap(v & parse_shift())
        return v

    def parse_shift():
        v = parse_add()
        while peek()[0] == "op" and peek()[1] in ("<<", ">>", ">>>"):
            op = peek()[1]
            state[0] += 1
            n = parse_add() & 63
            if op == "<<":
                v = _ssa_wrap(v << n)
            elif op == ">>":
                sv = v - 2**64 if v >= 2**63 else v
                v = _ssa_wrap(sv >> n)
            else:
                v = (v & M64) >> n
        return v

    def parse_add():
        v = parse_mul()
        while peek()[0] == "op" and peek()[1] in ("+", "-"):
            op = peek()[1]
            state[0] += 1
            rhs = parse_mul()
            v = _ssa_wrap(v + rhs if op == "+" else v - rhs)
        return v

    def parse_mul():
        v = parse_unary()
        while peek() == ("op", "*"):
            state[0] += 1
            v = _ssa_wrap(v * parse_unary())
        return v

    def parse_unary():
        kind, val = peek()
        if (kind, val) == ("op", "~"):
            state[0] += 1
            return _ssa_wrap(~parse_unary())
        if (kind, val) == ("op", "-"):
            state[0] += 1
            return _ssa_wrap(-parse_unary())
        if kind == "op" and val.startswith("(") and val.endswith(")"):
            state[0] += 1
            v = parse_unary()
            cast = val[1:-1]
            if cast == "int":
                v &= 0xFFFFFFFF
                return v - 2**32 if v >= 2**31 else v
            if cast in ("byte", "short", "char"):
                bits = {"byte": 8, "short": 16, "char": 16}[cast]
                return v & ((1 << bits) - 1)
            return v
        return parse_primary()

    def parse_primary():
        kind, val = peek()
        if kind == "num":
            state[0] += 1
            return _ssa_wrap(val)
        if kind == "id":
            state[0] += 1
            # identifier followed by '(' is a call -> unsupported
            if peek() == ("op", "("):
                raise ValueError("call in expr")
            if val in env:
                return env[val] & M64
            stripped = val
            while stripped.endswith("x") and len(stripped) > 1:
                stripped = stripped[:-1]
                if stripped in env:
                    return env[stripped] & M64
            raise ValueError(f"unknown id {val}")
        if (kind, val) == ("op", "("):
            state[0] += 1
            v = parse_expr()
            if peek() != ("op", ")"):
                raise ValueError("paren")
            state[0] += 1
            return v
        raise ValueError(f"primary {kind} {val}")

    result = parse_expr()
    if state[0] != len(toks):
        raise ValueError("trailing tokens")
    return result & M64


def load_params_structured():
    """(cls, methodName) -> {ordinalAmongLongParams: set(values)}"""
    out = collections.defaultdict(lambda: collections.defaultdict(set))
    path = PROBE / "params.tsv"
    if path.is_file():
        for line in path.read_text(errors="ignore").splitlines():
            p = line.split("	")
            if len(p) >= 5:
                out[(p[0].replace("/", "."), p[1])][int(p[3])].add(int(p[4]) & M64)
    return out


def method_span_for(text, method_key):
    """Find (braceStart, braceEnd) whose extractor key equals method_key."""
    offset = 0
    SIG = re.compile(r"(\w+)\s*\(([^)]*)\)\s*(?:throws[\w,\s]*)?\{\s*$")
    for line in text.splitlines(True):
        stripped = line.strip()
        indent = len(line) - len(line.lstrip())
        if indent == 3 and "(" in stripped and stripped.endswith("{"):
            m = SIG.search(stripped)
            if m:
                types = []
                params = m.group(2).strip()
                if params:
                    for pp in params.split(","):
                        toks = [t for t in re.split(r"\s+", pp.strip()) if t]
                        types.append(" ".join(toks[:-1]) if len(toks) > 1 else toks[0])
                key = f"{m.group(1)}({','.join(types)})"
                if key == method_key:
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
                    # param names in declaration order
                    pnames = []
                    if params:
                        for pp in params.split(","):
                            toks = [t for t in re.split(r"\s+", pp.strip()) if t]
                            pnames.append((toks[-1], " ".join(toks[:-1])))
                    return brace, j, m.group(1), pnames
        offset += len(line)
    return None


def ssa_var_values(cls, method_key, hint, rows, longs_for_copy, params_struct):
    """Yield (row, varValueUnsigned64) by evaluating assignments in order."""
    rel = cls.replace(".", "/") + ".java"
    spath = SRC / rel
    if not spath.is_file():
        return
    text = spath.read_text(errors="ignore")
    span = method_span_for(text, method_key)
    if span is None:
        return
    brace, bend, mname, pnames = span
    body = text[brace:bend]
    env = dict(longs_for_copy)
    # seed long params from capture (single distinct value only)
    long_params = [nm for nm, ty in pnames if ty == "long"]
    cap = params_struct.get((cls, mname), {})
    for ordinal, pname in enumerate(long_params):
        vals = cap.get(ordinal, set())
        if len(vals) == 1:
            env[pname] = next(iter(vals))
    # locate call sites in order: idx from row, K and var from source text
    call_rx = re.compile(r"\(\s*(\d+)\s*,\s*(-?\d+)L\s*\^\s*([A-Za-z_$][\w$]*)")
    calls = []
    for cm in call_rx.finditer(body):
        if cm.group(3) == hint:
            calls.append((cm.start(), int(cm.group(1)), int(cm.group(2))))
    # rows of this group in file order correspond to calls in order
    assigns = [(am.start(), am.group(1), am.group(2)) for am in SSA_ASSIGN_RE.finditer(body)]
    ai = 0
    # align: rows are the group's err+ok rows in order; caller passes err rows
    # only, but calls include ok rows too - match by (idx, K) instead.
    # Rows arrive in file order; calls appear in the same order. Walk both
    # sequentially, advancing assignments up to each call offset.
    queues = collections.defaultdict(list)
    for r in rows:
        queues[int(r[1])].append(r)
    for off, idx, kval in calls:
        while ai < len(assigns) and assigns[ai][0] < off:
            _, lhs, rhs = assigns[ai]
            ai += 1
            try:
                env[lhs] = _ssa_eval(rhs, env)
            except Exception:
                env.pop(lhs, None)
        if not queues.get(idx):
            continue
        r = queues[idx].pop(0)
        val = env.get(hint)
        if val is None:
            s = hint
            while s.endswith("x") and len(s) > 1:
                s = s[:-1]
                if s in env:
                    val = env[s]
                    break
        if val is not None:
            yield r, val & M64, kval


def main() -> int:
    pools_raw, longs = load_pools()
    params = load_params()
    masks = load_masks()
    literals = load_literals()
    params_struct = load_params_structured()

    calls = []
    with (OUT / "calls.tsv").open(encoding="utf-8") as fh:
        for line in fh:
            p = line.rstrip("\n").split("\t")
            if len(p) >= 4:
                calls.append(p)

    agent = {}
    with (PROBE / "decoded.tsv").open(encoding="utf-8") as fh:
        for line in fh:
            p = line.rstrip("\n").split("\t")
            if len(p) >= 4:
                agent[(p[0], int(p[1]), int(p[2]))] = p[3]

    # group call rows by (class, indy, hint, method): the effective xor mask
    # is per-method (different enclosing methods fold the salt field
    # differently), so coarser grouping rejects valid combos.
    groups = collections.defaultdict(list)
    for r in calls:
        indy = r[4] if len(r) > 4 and r[4] else "c"
        method = r[6] if len(r) > 6 else ""
        groups[(r[0], indy, r[3], method)].append(r)

    # prepared pools per (copytag, field): (type, {i:value}, array_length|None)
    # Dumped entries may be sparse (null slots skipped); length comes from the
    # -2 marker rows so seed-range prefilter can use the true array bounds.
    prepared = {}
    for copytag, fields in pools_raw.items():
        for fname, entries0 in fields.items():
            entries = dict(entries0)
            length = entries.pop(-2, None)
            if not entries:
                continue
            if all(is_decimal(v) for v in entries.values()):
                prepared[(copytag, fname)] = ("long", {i: int(v) for i, v in entries.items()}, length)
            else:
                d = {}
                for i, v in entries.items():
                    try:
                        d[i] = base64.b64decode(v, validate=True)
                    except Exception:
                        continue
                if d:
                    prepared[(copytag, fname)] = ("str", d, length)

    def seed_ok(seed, pool, length):
        return seed in pool or (length is not None and 0 <= seed < length)

    merged = dict(agent)
    stats = collections.Counter()
    per_class = collections.Counter()

    for (cls, indy, hint, _method), rows in sorted(groups.items()):
        if cls not in [c.split("@")[0] for c in longs] and not any(
                k[0].split("@")[0] == cls for k in prepared):
            stats["no-pools"] += len(rows)
            continue
        ok_int = []
        ok_str = []
        err = []
        for r in rows:
            key = (r[0], int(r[1]), int(r[2]))
            v = agent.get(key)
            if v is None or v.startswith("ERR"):
                err.append(r)
            elif v.startswith("S:"):
                ok_str.append((r, base64.b64decode(v[2:]).decode("utf-8", "replace")))
            else:
                ok_int.append((r, int(v)))
        if not err:
            continue
        # subsystem target: ERR rows in this group share the group's output type.
        # Infer from OK rows; if none, try int then string.
        # Verification against agent OK rows distinguishes the subsystems;
        # order only matters for ERR-only groups (int range filter is strong,
        # long subsystem requires full seed coverage, see below).
        subsystems = ["int", "str", "long"]

        c_str_src, c_int_src, c_long_src = source_consts(cls)
        const_by_sub = {"int": c_int_src, "str": c_str_src, "long": c_long_src}

        # A group can mix subsystems under one indy (same name, different
        # MethodType -> different bootstrap): keep filling `pending` rows
        # subsystem by subsystem instead of stopping at the first combo.
        pending = list(err)

        # SSA direct evaluation for unresolved-var hints (var6xx, var12xx, ...):
        # evaluate the local's value at each call site from assignments +
        # runtime field/param values, then decode with salt = K_orig ^ value.
        if hint.startswith("var") and pending:
            pending_keys = {(r[0], int(r[1]), int(r[2])) for r in pending}
            for copytag in sorted({ct for (ct, _f) in prepared if ct.split("@")[0] == cls}):
                if not pending:
                    break
                filled_keys = set()
                try:
                    ssa_rows = list(ssa_var_values(cls, _method, hint, rows,
                                                   longs.get(copytag, {}), params_struct))
                except Exception:
                    ssa_rows = []
                for r, var_value, k_orig in ssa_rows:
                    key = (r[0], int(r[1]), int(r[2]))
                    if key not in pending_keys or key in filled_keys:
                        continue
                    salt = (k_orig ^ var_value) & M64
                    idx = int(r[1])
                    done = False
                    for sub_try, ptype in (("str", "str"), ("int", "long"), ("long", "long")):
                        if done:
                            break
                        const = const_by_sub[sub_try]
                        if const is None:
                            continue
                        for (ct, fname), (pt, pool, plen) in prepared.items():
                            if ct != copytag or pt != ptype:
                                continue
                            seed = idx ^ (salt & 32767) ^ const
                            if seed not in pool:
                                continue
                            try:
                                if sub_try == "str":
                                    val = dm.decrypt_string(pool, idx, salt, const)
                                    if any(0xD800 <= ord(c) <= 0xDFFF for c in val):
                                        val = val.encode("utf-16-le", "surrogatepass").decode("utf-16-le", "ignore")
                                    if not (val and printable_ratio(val) >= 0.9):
                                        continue
                                    merged[key] = "S:" + base64.b64encode(val.encode("utf-8")).decode()
                                elif sub_try == "int":
                                    val = dm.decrypt_int(pool, idx, salt, const)
                                    if not (0 <= val <= 0x2FFFF):
                                        continue
                                    merged[key] = str(val)
                                else:
                                    merged[key] = str(dm.decrypt_long(pool, idx, salt, const))
                            except Exception:
                                continue
                            filled_keys.add(key)
                            done = True
                            break
                if filled_keys:
                    stats["filled-ssa"] += len(filled_keys)
                    per_class[cls] += len(filled_keys)
                    pending = [r for r in pending
                               if (r[0], int(r[1]), int(r[2])) not in filled_keys]
        for sub in subsystems:
            if not pending:
                break
            ok_rows = ok_str if sub == "str" else ok_int
            accepted = False
            # candidate copies for this class
            copies = sorted({ct for (ct, _f) in prepared if ct.split("@")[0] == cls})
            # xor candidate values X (salt = k ^ X)
            def xset(copytag):
                xs = {0}
                xs.update(longs.get(copytag, {}).values())
                if indy in masks.get(cls, {}):
                    xs.add(masks[cls][indy])
                known_const = const_by_sub[sub] is not None
                if known_const:
                    for pv in list(params.get(cls, ()))[:600]:
                        xs.add(pv)
                        for lv in longs.get(copytag, {}).values():
                            xs.add(pv ^ lv)
                # XOR singles/pairs of the class's own constants: covers the
                # in-place `var = a ^ var` pattern where the salt field cancels
                # and the effective mask is a pure XOR of caller constants
                # (e.g. a.BY W(): var = a ^ (a ^ C1 ^ C2) -> mask C1^C2).
                # Pairs only when the constant is known from source or the group
                # has agent-OK rows to verify against; ERR-only native groups
                # would explode combinatorially (x900 x derived consts x DES).
                if known_const or ok_rows:
                    carr = literals.get(cls, [])
                    xs.update(carr)
                    lim = min(len(carr), 48)
                    for i in range(lim):
                        for j in range(i + 1, lim):
                            xs.add(carr[i] ^ carr[j])
                return xs

            def try_decode(pool, const, x, r):
                idx, k = int(r[1]), int(r[2])
                salt = k ^ x
                try:
                    if sub == "int":
                        return dm.decrypt_int(pool, idx, salt, const)
                    if sub == "long":
                        return dm.decrypt_long(pool, idx, salt, const)
                    v = dm.decrypt_string(pool, idx, salt, const)
                    # Java strings are UTF-16: astral chars arrive as surrogate
                    # pairs. Collapse them to real codepoints for UTF-8 storage.
                    if any(0xD800 <= ord(c) <= 0xDFFF for c in v):
                        v = v.encode("utf-16-le", "surrogatepass").decode("utf-16-le", "ignore")
                    return v
                except Exception:
                    return None

            def plausible(sub, val, verified=False):
                if val is None:
                    return False
                if sub == "int":
                    # Verified combos (reproduce every agent row) may emit any
                    # int32 (hashes/ids exceed char range); unverified ERR-only
                    # groups keep the codepoint-range filter.
                    return verified or (0 <= val <= 0x2FFFF)
                if sub == "long":
                    return True  # gated by full seed-coverage check below
                return verified or (bool(val) and printable_ratio(val) >= 0.9)

            for copytag in copies:
                if accepted:
                    break
                for (ct, fname), (ptype, pool, pool_len) in prepared.items():
                    if accepted:
                        break
                    if ct != copytag or ptype != ("str" if sub == "str" else "long"):
                        continue
                    sample_ok = ok_rows[:4]
                    sample_err = pending[:8]
                    for x in xset(copytag):
                        if accepted:
                            break
                        # Constants to try: known source const, or derived from
                        # the reference row (its seed must be a dumped pool key,
                        # so C = base ^ seed for seed in pool — at most pool-size
                        # candidates instead of a 65536 brute force).
                        if const_by_sub[sub] is not None:
                            consts = [const_by_sub[sub]]
                        else:
                            ref = sample_ok[0][0] if ok_rows else pending[0]
                            b0 = int(ref[1]) ^ ((int(ref[2]) ^ x) & 32767)
                            consts = [b0 ^ s for s in pool.keys()]
                        for const in consts:
                            # seed prefilter on sample rows
                            good = True
                            for r, _exp in sample_ok:
                                seed = int(r[1]) ^ ((int(r[2]) ^ x) & 32767) ^ const
                                if seed not in pool:
                                    good = False
                                    break
                            if not good and ok_rows:
                                continue
                            if not ok_rows:
                                # all sample err seeds must be in pool range
                                if any(not seed_ok(int(r[1]) ^ ((int(r[2]) ^ x) & 32767) ^ const, pool, pool_len)
                                       for r in sample_err):
                                    continue
                            # verify / plausibility
                            if ok_rows:
                                if any(try_decode(pool, const, x, r) != exp
                                       for r, exp in sample_ok):
                                    continue
                                # full verification over all OK rows (cheap-ish)
                                if any(try_decode(pool, const, x, r) != exp
                                       for r, exp in ok_rows):
                                    continue
                            else:
                                if not all(plausible(sub, try_decode(pool, const, x, r))
                                           for r in sample_err):
                                    continue
                            # long subsystem, ERR-only group: no value filter
                            # exists, so require every row's seed in pool.
                            if sub == "long" and not ok_rows:
                                if any(not seed_ok(int(r[1]) ^ ((int(r[2]) ^ x) & 32767) ^ const, pool, pool_len)
                                       for r in pending):
                                    continue
                            # accept: apply to pending rows of this group
                            applied = 0
                            still = []
                            for r in pending:
                                val = try_decode(pool, const, x, r)
                                if not plausible(sub, val, verified=bool(ok_rows)):
                                    still.append(r)
                                    continue
                                key = (r[0], int(r[1]), int(r[2]))
                                if sub in ("int", "long"):
                                    merged[key] = str(val)
                                else:
                                    merged[key] = "S:" + base64.b64encode(
                                        val.encode("utf-8")).decode()
                                applied += 1
                            stats[f"filled-{sub}"] += applied
                            per_class[cls] += applied
                            pending = still
                            accepted = True
                            break
        if pending:
            stats["unsolved"] += len(pending)

    # write merged in calls order
    out_path = OUT / "decoded_merged.tsv"
    n_ok = n_err = 0
    with out_path.open("w", encoding="utf-8") as fh:
        for r in calls:
            key = (r[0], int(r[1]), int(r[2]))
            v = merged.get(key, "ERR:missing")
            if v.startswith("ERR"):
                n_err += 1
            else:
                n_ok += 1
            fh.write(f"{r[0]}\t{r[1]}\t{r[2]}\t{v}\n")

    report = [
        f"agent ok (input)   : {sum(1 for v in agent.values() if not v.startswith('ERR'))}",
        f"merged ok          : {n_ok}",
        f"merged err         : {n_err}",
        f"coverage           : {n_ok / max(1, n_ok + n_err) * 100:.1f}%",
        f"stats              : {dict(stats)}",
        f"classes improved   : {len(per_class)}",
        "top improved       : " + ", ".join(f"{c}+{n}" for c, n in per_class.most_common(15)),
        f"-> {out_path}",
    ]
    (OUT / "offline_report.txt").write_text("\n".join(report) + "\n", encoding="utf-8")
    print("\n".join(report))
    return 0


if __name__ == "__main__":
    sys.exit(main())
