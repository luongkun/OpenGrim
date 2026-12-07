# Bulk cleanup


## Bulk noise cleanup

- 113 Java files processed.
- 4,471 decompiler temporaries renamed (`varN_M` -> `localN_M`).
- 3 empty catch blocks removed.
- 4,471 of 6,934 scanned findings removed.
- Remaining findings are mostly `blockN` labels, callsites and decoder callsites; those were not removed because doing so would change control flow or invent member targets.
