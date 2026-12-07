# Final QA — Grim Client 5.0 clean source

- Inspected: 2026-11-08 13:00 local
- Scope: `final_source` (1,261 files) and `build`; no source edits, no Minecraft launch.
- Checks: file/class inventory, package and identifier legality, brace balance, `javac` parse/attribution pass, native-map cross-check, `gradlew.bat clean build`, `run_client.py --dry-run`.

## Strict verdict

**FAIL** for the clean-source package. The runnable artifact and launch path are **PASS**.

The build is a byte-identical copy of the working recovered jar and is launch-ready. The source tree is a reference tree, not a compilable project, and it still contains real parse failures, illegal identifiers, duplicate classes, and decoder/invokedynamic residue in modules.

## Results by area

| Area | Result | Summary |
|---|---|---|
| Modules inventory | PASS | 165 Java files, 165 unique classes/files, no duplicate module filenames |
| Module category split | **FAIL** | Actual `9 / 63 / 39 / 29 / 25`; requested `9 / 63 / 39 / 28+P1 / 26` |
| Module source validity | **FAIL** | 10 files fail `javac` parsing; 2 illegal keyword fields; 18 `LambdaMetafactory` pseudo-calls; 137 throwing stubs |
| HUD | PASS* | 21 widgets present; 12 recovered, 9 skeleton; 2 explicit empty bodies |
| GUI | **FAIL** | 46 files present; 11 sealed-subclass violations; 3 duplicate methods; cross-tree duplicate `a.Li` |
| Hooks | PASS* (inventory) / **FAIL** (compile) | 97 files, 231 named handlers, 6 natives; reference-only, 14 files structurally broken |
| Decoder/noise | **FAIL** (modules) / PASS (hooks, documented) | Real pseudo-call residue in modules; Cipher/reflection in hooks is legitimate or documented |
| Native map | PASS | 911 classes / 20,749 methods; 912 decompiled registrars + index |
| Build | PASS | `clean build` successful, SHA-256 verified, 3,920 classes, 3 PE32 DLLs |
| Launch readiness | PASS | `--dry-run` resolved Java 25 / Fabric 26.2 / 62 classpath jars / 12 native jars |
| Duplicates/identifiers | **FAIL** | `a.Li` duplicate; case-only `a.LA`/`a.La` and `a.L0`/`a.l0`; `switch` and `double` used as field names |

## 1. Modules

- **Count**: 165 `.java` files; 165 unique `class` values and 165 unique files in `modules/index.csv`.
- **Category split**:
  - CLIENT 9
  - COMBAT 63
  - VISUALS 39
  - PLAYER 29 = 28 normal + 1 `PLAYER/WORLD` (`No Sign Screen`)
  - MOVEMENT 25
- The requested split says PLAYER 28/P1 and MOVEMENT 26. `final_source/README.md` also claims MOVEMENT 26, but its stated counts sum to 166, not 165. The directory, `modules/index.csv`, and `mapping/modules.csv` all agree on 165 with MOVEMENT 25. This is an unresolved classification/documentation mismatch, not a missing file.
- **Duplicates**: none within modules. All file/class names are legal and match (`public class X` in `X.java`).
- **Braces**: all 165 module files have balanced braces (no negative or leftover depth).
- **Invalid Java**: 10 files fail `javac` parsing (337 syntax errors total):
  - `modules/CLIENT/Protect.java` (79 errors)
  - `modules/COMBAT/AutoHitCrystal.java` (5)
  - `modules/COMBAT/AutoTrap.java` (3)
  - `modules/COMBAT/KillAura.java` (31)
  - `modules/COMBAT/WindChargeDeflect.java` (4)
  - `modules/VISUALS/BlockESP.java` (32)
  - `modules/VISUALS/Nametags.java` (106)
  - `modules/VISUALS/Outlines.java` (50)
  - `modules/VISUALS/Particles.java` (11)
  - `modules/VISUALS/SoulEffects.java` (16)
- **Illegal identifiers**:
  - `modules/COMBAT/KillAura.java:47` — `private final b2 switch;`
  - `modules/COMBAT/AutoHitCrystal.java:22` — `private final ri double;`
- **Pseudo-call / decompiler residue**:
  - 18 `LambdaMetafactory.metafactory(...)` expressions in 6 modules: Protect 4, Nametags 9, Outlines 2, BlockESP 1, Particles 1, SoulEffects 1.
  - 4 stray `throw new IllegalStateException("Decompilation failed")` statements in 3 modules (AutoTrap twice, BlockESP, Particles).
  - 28 `new Object[]{varN}` placeholder calls in 10 modules (e.g. `Predictions.java`).
  - 328 `/* encrypted option labels */` placeholders; these are documented, but many constructors/settings are only structurally reconstructed.
- **Missing bodies**:
  - 137 `UnsupportedOperationException` stubs in 37 modules.
  - 67 modules contain `Body not recovered` / `not recovered` markers.
  - Examples: `Scaffold.java` has an unrecovered constructor and empty event handlers; `Speed.java` has six empty native-adjacent event handlers; `Predictions.java` has 14 throwing stubs.
- **Compilability**: all modules use `package recovered.modules.*` but reference package-`a` support types without importing them (158 extend `xC`/`hS` with no import). They are reference-only and cannot compile as a project. This is consistent with the build README, but it means the tree is not valid, buildable Java as delivered.

## 2. HUD

- **PASS on inventory**: 21 `.java` files; `hud/index.csv` has 21 data rows; class/file names match.
- **Syntax**: no parser failures. `javac` reports only semantic errors caused by the deliberately partial support tree (missing `a.*` classes / base signatures).
- **Completeness caveat**: 12 `recovered`, 9 `recovered-skeleton`. Explicit unrecovered bodies remain in `RadarPanel.B(...)` and `TargetCard.z(...)`; other skeleton widgets contain simplified/unrecovered sections documented in comments.

## 3. GUI

- **PASS on inventory**: 46 `.java` files; `gui/index.csv` has 46 data rows; class/file names match; braces balanced.
- **Sealed-hierarchy errors (11)**: `HG`/`HQ`/`LF`/`LN`/`LZ` are sealed, but these permitted subclasses are not `final`, `sealed`, or `non-sealed`: `HO`, `LE`, `LP`, `Lu`, `widgets/L0`, `LJ`, `L2`, `Lt`, `Lv`, `LA`, `LM`.
- **Duplicate methods (3)**:
  - `gui/OB.java` — `a()` returns `boolean` (line 195) and `float` (line 345).
  - `gui/Li.java` — `m(Object)` returns `Object` (line 173) and `boolean` (line 214).
  - `gui/ru.java` — `N(Object[])` is declared private native (line 244) and package native `Lu` (line 255).
- **Completeness caveat**: 34 `recovered`, 10 `reference`, 1 `recovered-skeleton`, 1 `recovered-partial`.

## 4. Hooks

- **PASS on inventory**: 97 `.java` files; `hooks/index.csv` has 97 rows (94 `ok`, 3 `ok-warning`); 231 named handler methods; 6 native declarations, all in `a/fR`.
- **FAIL on valid Java**: 14 hook files have a `}` that closes before its matching `{` (depth goes negative, then returns to zero). `javac` reports 2,319 structural errors (965 “class/interface/enum/record expected”, 421 “identifier expected”, etc.) and 40 `UnsupportedOperationException` stubs.
- The hook README explicitly labels the tree reference-only and not compilable. This is a documented limitation, not a hook-logic rewrite.
- **Legitimate patterns**:
  - `hooks/net/minecraft/network/Connection.java` contains vanilla `javax.crypto.Cipher` / `setEncryptionKey` code — legitimate Minecraft code, not decoder residue.
  - `hooks/a/QO.java` reflection and method-handle dispatch is the functional event bus, not decoder scaffolding.
  - `hooks/a/La.java`, `a/Li.java`, `a/QO.java` intentionally retain opaque decoder call sites after removing decoder initializers; this is documented, but it is still non-compilable reference material.

## 5. Native map

- **PASS**: `classes.csv` = 911 data rows; `methods.csv` = 20,749 data rows and 20,749 unique `(class, name, descriptor)` tuples.
- 911 registrars; `decomp/` contains 912 `.c` files (911 registrars + `initClass`) plus `_index.tsv`.
- `native_classes.txt` = 1,639 class names: 911 registered + 728 referenced-only.
- `unresolved.csv` contains exactly the 4 out-of-scope `jni-bridge.dll` methods (`NativeBootstrap` ×3, `native/Loader.initClass`).
- **Module native coverage**: `module_methods.csv` = 3,618 native methods across 114 module classes. 113 module sources declare native methods; the one map-only class (`a.xB`) has its reflection/MethodHandle decoder helpers omitted from source, consistent with decoder cleanup but not explicitly documented in the module header.

## 6. Decoder / crypto / reflection / pseudo-call noise

- **Modules: FAIL.** The `LambdaMetafactory` expressions, `new Object[]{varN}` calls, and stray “Decompilation failed” statements are real pseudo-call/decompiler residue, not legitimate Java.
- **Hooks: PASS with documented exceptions.** The `Cipher` code in `Connection.java` is legitimate; the `QO` reflection is the event bus; the `a/*` support classes’ decoder call sites are documented reference-only residue.
- Javadoc `**` occurrences (584 in modules, 14 in GUI) are comment openers/bold markup, not decoder markers.
- No `javax.crypto`, `Base64`, `MessageDigest`, or `Class.forName` code was found in modules/HUD; the only GUI `Class.forName` reference is in a comment.

## 7. Build

`gradlew.bat clean build` — **PASS**.

- Jar: `build/build/libs/grim-client-recovered.jar`
- Size: 128,893,391 bytes
- SHA-256: `3d0073ac5b85a0d788398140f3c5574eff11606222acbba040fe84bf9e0acb4e` (matches payload)
- Classes: 3,920
- Nested jars: 2
- Access widener: present
- Entrypoints: `BundledRecovery` (preLaunch), `RecoveryEntry` (client)
- Native DLLs: `native-core.dll` 240,109,056 bytes, `native-agent.dll` 154,624 bytes, `jni-bridge.dll` 143,872 bytes — all PE32
- Verification report: `result: PASS`

## 8. Launch readiness

`python run_client.py --dry-run` — **PASS**.

- Java 25 at the documented Zulu path
- Fabric profile `fabric-loader-0.20.1-26.2` resolved
- 62 classpath jars, 12 Windows x64 native jars
- Main class `net.fabricmc.loader.impl.launch.knot.KnotClient`
- Result: `ready to launch`
- Minecraft was not started.

## Blocking issues

1. **10 module files are not parseable Java** (list above).
2. **Illegal member identifiers**: `switch` in `KillAura`, `double` in `AutoHitCrystal`.
3. **GUI is structurally invalid**: 11 sealed-subclass violations and 3 duplicate method signatures.
4. **Cross-tree duplicate class** `a.Li` in `gui/Li.java` and `hooks/a/Li.java`; case-only pairs `a.LA`/`a.La` and `a.L0`/`a.l0` would collide if the trees are merged on Windows.
5. **Real pseudo-call residue in modules**: 18 `LambdaMetafactory` expressions and 4 stray “Decompilation failed” statements.
6. **Missing module logic**: 137 throwing stubs in 37 modules; 67 modules carry unrecovered-body markers.
7. **Category split mismatch**: MOVEMENT is 25, not the requested 26; the README’s 26/28+1 figures sum to 166 while the tree contains 165.

## Non-blocking / documented limitations

- The source tree is explicitly reference-only; the build does not compile it.
- Hook support classes retain documented opaque decoder call sites.
- 9/21 HUD widgets are recovered skeletons; 2 have explicit empty bodies.
- `Cipher` and Javadoc `**` matches are legitimate and were not counted as decoder defects.

## Final verdict

**FAIL** — the clean-source package does not meet the requested validity/completeness bar. The recovered runtime artifact, build, and dry-run launch path all **PASS**.
