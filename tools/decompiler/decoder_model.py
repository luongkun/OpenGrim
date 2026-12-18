#!/usr/bin/env python3
"""Offline Python model of the pure-Java decoder machinery.

Verified against JVM oracle results (decoded.tsv + runtime pool dumps):
  * String subsystem  a.X6 (33/33 vectors)
  * Int subsystem     a.Qa (74/74 vectors)
  * Member subsystem  a.Qa c(JJ) descriptors (102/102 exact vs runtime k-cache)

Per clone (116 classes carry a copy): constants, S-box permutation and pool
field names differ; the formulas are identical. See DECODER_MACHINE_ANALYSIS.md.

String subsystem  a(int idx, long salt) -> String
    seed = idx ^ (salt & 32767) ^ C_str
    key  = salt as 8 big-endian bytes; IV = 8 zero bytes
    pt   = DES/CBC/PKCS5Padding decrypt(pool_str[seed] as ISO-8859-1 bytes)
    text = modified-UTF8 decode (1/2/3-byte forms, see a(byte[]) in the clone)

Int subsystem     b(int idx, long salt) -> int
    seed = idx ^ (salt & 32767) ^ C_int
    ct   = pool_long[seed] as 8 big-endian bytes
    pt   = DES/CBC/NoPadding decrypt(ct, key=salt BE bytes, IV=0)
    val  = big-endian signed int32 of pt[4:8]

Member subsystem  a(long v0, long v2) -> index into j[]
    x    = v0 ^ ((v2 << 48) | v2)           (64-bit)
    idx  = x >>> 46
    sw   = SBOX[(x >>> 42) & 63]            (per-clone permutation of 0..63, default 41)
    key[i] = ((x >>> 7*(5-i)) & 127) - sw   (mod 128), i = 0..5
    pt   = XOR-decrypt j[idx] chars with repeating key, stop at first 0 key byte
    Descriptor formats in k[idx] (separator is \\x08):
      class : internal name                       -> Class.forName
      field : base36(ownerScrambled) \\x08 name \\x08 base36(typeScrambled)
      method: base36(owner) \\x08 name \\x08 param1..paramN \\x08 returnType
      (base36 values are themselves scrambled longs for the class resolver,
       called recursively with v2 = 0)
"""
from __future__ import annotations

import struct

from Crypto.Cipher import DES

M64 = (1 << 64) - 1


def _be8(v: int) -> bytes:
    u = v & M64
    return struct.pack(">q", u - 2**64 if u >= 2**63 else u)


def mutf8_decode(bs: bytes) -> str:
    """Replica of the clones' private static String a(byte[]) helper."""
    out = []
    i = 0
    while i < len(bs):
        b = bs[i]
        if b < 192:
            out.append(chr(b))
            i += 1
        elif b < 224:
            if i + 1 >= len(bs):
                break
            out.append(chr(((b & 31) << 6) | (bs[i + 1] & 63)))
            i += 2
        elif i < len(bs) - 2:
            out.append(chr(((b & 15) << 12) | ((bs[i + 1] & 63) << 6) | (bs[i + 2] & 63)))
            i += 3
        else:
            break
    return "".join(out)


def decrypt_string(pool: dict[int, bytes], idx: int, salt: int, const_str: int) -> str:
    seed = idx ^ (salt & 32767) ^ const_str
    ct = pool[seed]
    pt = DES.new(_be8(salt), DES.MODE_CBC, iv=b"\x00" * 8).decrypt(ct)
    pad = pt[-1]
    if 1 <= pad <= 8 and pt.endswith(bytes([pad]) * pad):
        pt = pt[:-pad]
    return mutf8_decode(pt)


def decrypt_int(pool: dict[int, int], idx: int, salt: int, const_int: int) -> int:
    seed = idx ^ (salt & 32767) ^ const_int
    ct = _be8(pool[seed])
    pt = DES.new(_be8(salt), DES.MODE_CBC, iv=b"\x00" * 8).decrypt(ct)
    return struct.unpack(">i", pt[4:8])[0]


def decrypt_long(pool: dict[int, int], idx: int, salt: int, const_long: int) -> int:
    """Third subsystem variant (e.g. a.iI c(int,long)->long): full 64-bit block."""
    seed = idx ^ (salt & 32767) ^ const_long
    ct = _be8(pool[seed])
    pt = DES.new(_be8(salt), DES.MODE_CBC, iv=b"\x00" * 8).decrypt(ct)
    return struct.unpack(">q", pt)[0]


def member_scramble(v0: int, v2: int) -> int:
    return (v0 & M64) ^ ((((v2 & M64) << 48) & M64) | (v2 & M64))


def decrypt_member(pool_j: dict[int, str], sbox: dict[int, int], v0: int, v2: int) -> tuple[int, str]:
    x = member_scramble(v0, v2)
    idx = (x >> 46) & 0x3FFFF
    sw = sbox[(x >> 42) & 63]
    key = []
    for i in range(6):
        kb = ((x >> (7 * (5 - i))) & 127) - sw
        key.append(kb + 128 if kb < 0 else kb)
    chars = list(pool_j[idx])
    for i in range(len(chars)):
        kb = key[i % 6]
        if kb == 0:
            break
        chars[i] = chr(ord(chars[i]) ^ kb)
    return idx, "".join(chars)


def parse_sbox(switch_body: str) -> dict[int, int]:
    """Extract the per-clone permutation from a decompiled a(long,long) switch."""
    import re
    sbox = {int(a): int(b) for a, b in re.findall(r"case (\d+) -> (\d+)", switch_body)}
    sbox[63] = 41  # the switch's default arm
    return sbox
