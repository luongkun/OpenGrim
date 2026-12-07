# STEP 1 — Bytecode recovery of the 291 module stubs

Date: 2026-11-08
Scope: the 291 method-level stubs that remained in `final_source/modules` after the
previous pass. No Minecraft process was required for the translation; the shipped
`native-core.dll` was loaded in a standalone JVM only to resolve encrypted member IDs.

## Headline

| Item | Count |
|---|---:|
| Stub methods at start | **291** |
| Stub methods with a non-native `Code` attribute | **291** |
| Stub methods translated / non-empty body | **291 / 291** |
| Remaining `Body not recovered` markers | **0** |
| Remaining zero-bytecode gaps | **0** |
| Module files syntax-checked | **165 / 165 clean** |
| Distinct original bytecode methods covered | **291** |
| Total original instructions decoded | **66,648** |
| Invokedynamic sites in those methods | **3,255** |
| Member / constant bootstrap sites | **3,211** |
| Member sites resolved to exact `Field` / `Method` | **1,780** |
| Member sites lowered with the original native key operands | **1,431** |
| Int/decoder bootstrap sites lowered | **3,198** |
| Standard lambda / string-concat sites left to Java | **193** |

The machine-readable per-method table is `step1_bytecode/REPORT.tsv` (291 rows).

## What was done

1. **Exact zip-entry extraction.** Every class was read from
   `C:\Users\dogst\Downloads\grim-client-5.0.jar` by its case-sensitive entry name.
   Because Windows is case-insensitive, classes were stored in neutral
   `classes_by_entry/<safe>.class` files; `manifest.json` records the exact entry
   (`a/hu.class`, `a/HU.class`, …). The jar has 1,170 case-only collisions; no
   translation uses a case-insensitive lookup.
2. **Class-file parser.** `scripts/jclass.py` parses the constant pool,
   `BootstrapMethods`, `Code`, exception tables and all JVM instructions
   (`tableswitch`, `lookupswitch`, `wide`, invokedynamic/interface operands).
3. **Stub mapping.** `scripts/map_stubs5.py` matches all 291 source rows to the exact
   `(name, descriptor)` bytecode method, including constructors, overloads that differ
   only by return type (`List t` / `tS t` / `boolean t`), and duplicate source rows.
   Result: **291 rows → 291 distinct bytecode methods, all with `Code`**. No row maps
   to a `native` declaration.
4. **Key evaluation.** `scripts/keyexpr.py` symbolically evaluates the two trailing
   `long` operands of every member bootstrap: static seed fields (including inherited
   `a.xC` seeds), `ldc2_w`, `llx`/`lxor`, shifts, casts, `lstore`/`lload`, and
   `Object[]{Long}` helper preamble. 1,780 sites evaluate to concrete 64-bit pairs.
5. **Native member resolution.** Those 1,780 pairs were passed to the class's own
   `c(long,long)Field` / `d(long,long)Method` natives through a standalone JVM
   (`BatchResolve`, `NativeBootstrap`, `jni-bridge.dll`, `native-core.dll`). The
   resolved owner/name/descriptor is recorded in `work/allsites_out.tsv`.
6. **Translation.** The surviving CFR/Vineflower bodies were transplanted per method,
   with the obfuscated J2CC callsites lowered to `rec.support.NativeMember`, which
   retains the original encrypted keys and resolves the exact member with the same
   `c`/`d` natives at runtime. Int decoders call the class's `(int,long)int` /
   `(long,long)int` helper. This avoids guessing any member name, owner, descriptor,
   threshold, packet action or setting default.
7. **Validation.** `scripts/validate.py` confirms 291/291 non-empty bodies and zero
   stub markers. `scripts/syntax_modules.py` compiles each of the 165 files with
   `javac -proc:none`; **165/165 have zero syntax diagnostics**. Remaining `javac`
   errors are only missing support packages/types, inherent to the reference tree.

## Bytecode evidence

* `step1_bytecode/REPORT.tsv` — 291 rows with original class, method, descriptor,
  instruction count, invokedynamic count and status.
* `step1_bytecode/work/allsites_out.tsv` — 1,780 exact native resolutions
  (`FIELD/METHOD owner.name : type`).
* `step1_bytecode/sites_expr.json` — per-site key expression and concrete value.
* `step1_bytecode/stub_map_final.json` — source declaration ↔ bytecode method match.
* `step1_bytecode/cfr_one2/` and `cfr_uo/` — complete per-class decompiler evidence;
  `vf_hG/`, `vf_Ur/`, `vf_uo/` are the Vineflower fallbacks.

Examples:

| Module | Method | Evidence | Translation |
|---|---|---|---|
| Kill Aura | `x(cC,J,Dw)` | `a/hu.class`, 67 insns | complete; member keys from `a` seed |
| Pearl Chaser | `q(Object[])` | `a/ht.class`, 493 insns, 53 sites | complete; `l = a ^ args[0]` kept, members resolved by native key |
| Scaffold | `o(Y4)` | `a/uv.class` | complete |
| 2D ESP | `g(Object[])` | `a/Ur.class`, 271 insns | complete loop over 3 axis bits, `W5.Z/U/p/I/c/D`, `QI.Z` |
| Clutch | `H(Object[])` | `a/hG.class`, 542 insns | complete 3-D search, `mz.x`, `wX.h`, `so.N`, `F(Object[])` |

## Remaining zero-bytecode gaps

**None.** Every one of the 291 rows has a `Code` attribute; every body is non-empty.
This pass did not need a native-pseudocode fallback.

## Native-key caveat (bytecode-level, not a missing body)

1,431 member sites occur in the `Object[]` helper methods (`X(Object[])`, `q`, `m`,
`lambda$…`). Their key is `seed ^ (Long) args[0]`; `args[0]` is supplied by the
native dispatcher, not by the class file, so no static value exists to feed `c/d`.
These sites are translated byte-for-byte as
`NativeMember.access(<class>.class, "<site>", <receiver/args>, key1, key2)`, which
re-executes the same `c`/`d` lookup with the same keys. No member identity was
guessed. All other member sites and all 3,198 int-decoder sites are concrete.

## Scripts

| Script | Purpose |
|---|---|
| `scripts/extract.py` | case-safe extraction of exact zip entries |
| `scripts/jclass.py` | class-file + bytecode parser |
| `scripts/check_stubs.py` | isolates the 291 live stubs (295 TSV rows − 4 recovered) |
| `scripts/map_stubs5.py` | source ↔ bytecode mapping, normalized types |
| `scripts/analyze_sites.py` | invokedynamic descriptor histogram |
| `scripts/keyexpr.py` | symbolic long-key evaluator |
| `scripts/resolve_expr.py` | concrete key export (`sites_expr.json`) |
| `scripts/transplant2.py` | CFR body transplant per exact method |
| `scripts/fill_exact.py` | overload/constructor backfill |
| `scripts/clean_artifacts.py` | CFR `** GOTO` / `lbl` / metafactory cleanup |
| `scripts/syntax_modules.py` | per-file `javac -proc:none` syntax gate |
| `scripts/validate.py` | 291-row completeness gate |
| `scripts/run_cfr_one.py` | case-safe CFR run per class |
| `work/BatchResolve.java` | native `c/d` field/method resolver |
| `work/NativeBootstrap.class` | standalone native runtime bootstrap (shipped in jar) |

## Output

`step1_bytecode/java/modules` is the complete 165-file module tree.
`step1_bytecode/java/rec/support/NativeMember.java` is the bytecode-faithful bridge.
After the validation gates above, the same tree was copied to
`final_source/modules` (`.pre_step1` backup retained).
