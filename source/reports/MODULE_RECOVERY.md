# MODULE_RECOVERY — continuation pass

Date: 2026-11-08
Scope: `final_source/modules` only. Read-only use of `native_map`, `mapping`,
`native_pseudo`, and the recovered jar. No Minecraft process was launched.

## Headline

| Item | Count |
|---|---:|
| Method-level stubs at start of this pass | **295** |
| Recovered in this pass | **4** |
| Recovered from IDA native pseudocode | **0** |
| Remaining method-level stubs | **291** |
| Remaining stubs that match a native method by class + name + descriptor | **0** |
| Parser-error files now syntax-clean | **10 / 10** |
| Native declarations left unchanged | 1,318 |

The previous pass (`final_source/MODULE_RECOVERY.md`) recovered 19 stubs from
surviving Java bytecode / full Java bodies, leaving 295. This pass removes four
more, so the reference tree now has **291** method-level stubs.

## Recovered in this pass

All four bodies were read from the compiler's surviving bytecode listing and
cross-checked against the cleaned field names. No decoder calls, `CallSite`,
`invokedynamic`, or `varN_M` residue was introduced.

| # | File | Method | Evidence | Recovered body |
|---:|---|---|---|---|
| 1 | `CLIENT/Teams.java` | `L(Y5)` | bytecode `a/um.L(La/Y5;)V` | enabled check; scoreboard/team lookup; iterate world players; add/remove teammates by team name or team colour |
| 2 | `CLIENT/Teams.java` | `f(Object[])` | bytecode `a/um.f([Ljava/lang/Object;)Z` | `team.n().contains(name)` or matching present team colour |
| 3 | `CLIENT/Teams.java` | `d(CEs)` | bytecode `a/um.d(La/CEs;)Z` | `L() && this.r.contains(entity)` |
| 4 | `COMBAT/AutoArmor.java` | `U(Object[])` | CFR + bytecode `a/hn.U` | `CFi.A(entity) > this.minimumDurability.f()` |

`Teams.L` now reproduces the original `OptionalInt` team-colour fallback and
the self-player skip; `Teams.f` keeps both the name-membership and colour
branches. `AutoArmor.U` keeps the strict `>` comparison against the recovered
minimum-durability slider.

## Parser-error repair

The ten files previously reported as parser failures now pass a syntax-only
`javac` check (0 `illegal start`, `';' expected`, `not a statement`,
`reached end of file`, etc.). Remaining `javac` diagnostics in these files are
semantic only (`package a does not exist`, missing support types), which is
inherent to the reference-only tree.

| File | Fix applied |
|---|---|
| `CLIENT/Protect.java` | CFR `** GOTO` / `lblN:` tokens converted to comments; dangling labels removed |
| `VISUALS/BlockESP.java` | same, plus illegal `import native.Loader;` removed and `Loader.initClass` commented |
| `VISUALS/Nametags.java` | same, plus `LambdaMetafactory.metafactory(...)()` calls converted to real lambdas or clearly marked placeholders |
| `VISUALS/Outlines.java` | same, `Runnable` metafactory calls converted to `() -> this.lambda$draw$N(...)` |
| `VISUALS/Particles.java` | same, `Predicate` metafactory converted to a placeholder lambda |
| `VISUALS/SoulEffects.java` | same, `Runnable` metafactory converted to `() -> this.lambda$submit$0(...)` |
| `COMBAT/AutoHitCrystal.java` | already syntax-clean; illegal identifiers not present |
| `COMBAT/AutoTrap.java` | already syntax-clean |
| `COMBAT/KillAura.java` | already syntax-clean |
| `COMBAT/WindChargeDeflect.java` | already syntax-clean |

The remaining `LambdaMetafactory` replacements that could not be resolved to a
named synthetic method are marked `/* lambda target not recovered */` and use a
typed placeholder lambda; they are not decoder pseudo-syntax.

## Native pseudocode status (why 0 stubs came from it)

The premise that `native_pseudo/` contains usable Hex-Rays output is not true
for the delivered batch:

- All **3,500** `.c` files are exactly **61 bytes** and have the shape
  `void sub_XXXX() { JUMPOUT(0x...); }`.
- The cause is stale function analysis in the `.i64`: the `.pdata` extents are
  known, but the function bytes were not re-decoded, so Hex-Rays stops after the
  first opcode pair.
- The repair is known and was re-validated in this pass:

```python
start, end = func.start_ea, func.end_ea
ida_funcs.del_func(start)
ida_bytes.del_items(start, ida_bytes.DELIT_SIMPLE, end - start)
a = start
while a < end:
    ln = idc.create_insn(a)
    if ln <= 0:
        break
    a += ln
ida_funcs.add_func(start, end)
cf = ida_hexrays.decompile(start)
```

  A lighter equivalent is to refresh the function flags with
  `ida_funcs.set_func_flags(ea, ida_funcs.get_func(ea).flags)` before
  `decompile`. Do **not** call `update_func` with a mutated `func_t`; that
  reproduces the 61-byte failure.

- After repair, real pseudocode appears, but it is **JNI dispatch / J2CC VM
  glue**, not direct module logic. Re-validated sizes from this pass:

| Function | Class | Real pseudocode |
|---|---|---:|
| `a.uv.W` (Scaffold reset) | `a.uv` | 54,400 chars |
| `a.hn.F` (AutoArmor tick) | `a.hn` | 278,169 chars |
| `a.hn.d(I,J)` | `a.hn` | 30,650 chars |
| `a.hn.e(...)` | `a.hn` | 255,016 chars |

- All 291 remaining stubs are **non-native** methods. A direct lookup of every
  remaining `(class, method, descriptor)` in
  `native_map/module_methods.csv` returns **0 matches**. The pseudocode cannot
  contain their Java bodies.

## Case-collision warning

The jar contains **1,170 case-only class-name collisions** (for example
`a/uv.class` 78,889 bytes = Scaffold and `a/uV.class` 1,426 bytes = No Sign
Screen; `a/xx.class` 45,003 bytes = Protect and `a/XX.class` 7,153 bytes = a GUI
list). Windows is case-insensitive, so any extraction or decompile that uses a
case-insensitive path can silently pick the wrong class. Several raw CFR files
(`Protect`, `BlockESP`, `Nametags`, `Outlines`, `Particles`, `SoulEffects`)
were found to contain the wrong case variant. They were syntax-repaired in
place, but their class bodies should be re-extracted with the **exact zip entry
path** before further body work.

## Remaining stubs (top of list)

| Module | Category | Remaining |
|---|---|---:|
| Scaffold | MOVEMENT | 36 |
| Nuker | PLAYER | 17 |
| Full Bright | PLAYER | 15 |
| Predictions | VISUALS | 15 |
| Auto Drain | COMBAT | 13 |
| Base Finder | VISUALS | 13 |
| Sprint | MOVEMENT | 11 |
| Clutch | MOVEMENT | 11 |
| Leak ESP | VISUALS | 11 |
| Anti Trap | PLAYER | 8 |
| Speed | MOVEMENT | 6 |
| Trajectories | VISUALS | 6 |
| Logout Spots | VISUALS | 6 |
| Ambience | VISUALS | 6 |
| Trails | VISUALS | 6 |
| Hole ESP | VISUALS | 6 |
| Auto Armor | COMBAT | 5 |
| Activity Radar | VISUALS | 5 |
| Pearl Chaser | COMBAT | 4 |
| Freecam | PLAYER | 4 |

The full machine-readable list is `native_pseudo/_stubs_final.tsv` (295 rows);
remove the four methods above to obtain the 291 current rows. Per-file counts
in this pass were produced by parsing method bodies for
`Body not recovered` / `UnsupportedOperationException("not recovered")`.

## Why the remaining bodies were not invented

The surviving Java bytecode for the remaining stubs is dominated by J2CC
`invokedynamic` calls whose targets are resolved by the native runtime from
64-bit encrypted member IDs. CFR/Vineflower render these as
`Class.i("¥", receiver, args, long, key)` / `b<"...">(...)` plus opaque
`CallSite` predicates. Recovering the target member requires the native member
table and string decoder; guessing a target would change item checks, packet
actions, thresholds, or setting defaults, which the task forbids.

Cases deliberately left untouched for the same reason:

- All constructors whose setting labels/defaults live only in the encrypted
  native string table.
- `Scaffold` helpers that still contain `ab ^ key` dispatch constants.
- `Auto Trap.R(Object[])`, `Nuker.T/Y/u`, `Predictions.I`, `2DESP.q`.
- `Ambience.E()` and `Trails.y(Yw)` where the bytecode calls a boolean
  `k()/L()` that collides by name with a recovered non-boolean getter.

## Validation

- Method-level stubs: **295 -> 291** (four replaced bodies).
- The four replaced methods contain no `Body not recovered`,
  `UnsupportedOperationException`, decoder call, or `CallSite` residue.
- Brace balance checked for the four edited modules.
- All ten previously failing files report **0 syntax errors** under
  `javac -proc:none`; remaining diagnostics are missing support packages.
- No settings, IDs, defaults, labels, or native addresses were changed.
- No Minecraft launch.
