#!/usr/bin/env python3
"""Rebuild plaintext strings from decoded.tsv.

v2: the old (class, K)-grouping logic was wrong for the actual decoder
pattern. Strings are built by buffer-fill sequences
(`new int[len]`, buf[i] = decoder(...), join(buf, ...)), so reconstruction
follows those sequences. The sequence parser, the plaintext catalogue
(out/strings.tsv) and the rewritten source tree (full_sources/) are all
produced by rewrite_sources.py; this entry point just runs it.
"""
from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))

from rewrite_sources import main  # noqa: E402

if __name__ == "__main__":
    sys.exit(main())
