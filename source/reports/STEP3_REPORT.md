# Step 3 - Runtime constants and settings recovery

- Snapshot: `C:\Users\dogst\AppData\Local\Temp\opencode\grim_clean\step3_runtime\dump\step3_05_final.json`
- Captured: 2026-11-08T22:18:47.180182600Z (JVM pid 1468, Java 25.0.2)
- Agent phases: ready -> settled -> hud -> gui -> final; GUI opened successfully (`a.yJ.Y() == true`)
- Client jar was not modified. One successful controlled launch; the failed pre-main attempt never reached Minecraft.

## Headline counts

| Item | Count |
|---|---:|
| Modules (runtime `a.gt.F`) | **165** |
| HUD widgets (`a.M7.T`) | **21** |
| Unique settings (module + HUD, incl. nested groups) | **1876** |
| Module settings | **1817** |
| HUD settings | **59** |
| Options (mode/keybind/multi-select/action lists) | **5360** |
| Static tables (all dumps) | **6472** |
| - String / String[] / Object[] / long[] / int[] | **245 / 2,061 / 1,572 / 756 / 67 = 4,701** |
| - enum / enum[] / Class / CharSequence extras | **1771** |
| Decrypted static tables | **4404** |
| Encrypted string-cache tables (kept verbatim) | **1037** |
| Numeric/cache-only tables (long[]/int[]/empty) | **1031** |
| Enum classes / constants | **227 / 1512** |
| Unique decrypted strings | **16544** |
| GUI instances captured | **58** |
| GUI strings | **25** |
| Agent errors | **0** |

## Coverage

- modules.csv rows: 165; runtime modules: 165; missing from runtime: **0**; runtime without CSV row: **0**.
- hud_widgets.csv rows: 21; runtime widgets: 21; missing: **0**.
- Module IDs cross-checked against modules.csv: **all 165 match**.
- HUD ids/components/titles cross-checked against hud_widgets.csv: **all 21 match**.
- Setting owners: **169** (148 modules with >=1 setting + 21 HUD widgets).
- Module settings: direct/top-level **882**, nested group children **935**, total **1817**.
- Modules with zero settings: **17** - Crystal Optimizer (`a.hI`), Air Stuck (`a.hj`), Double Tap (`a.hz`), No Fall (`a.uF`), Instant Stop (`a.uJ`), No Jump Delay (`a.uP`), Ghost Hand (`a.uR`), No Miss Delay (`a.uT`), No Sign Screen (`a.uV`), Null Movement (`a.uZ`), Multi Task (`a.ub`), Water Speed (`a.uc`), Teams (`a.um`), Middle Click Friend (`a.x4`), Anti Packet Kick (`a.xB`), No Friend Damage (`a.xS`), Transactions (`a.xi`)
- Settings with empty label after decoding `a.AY.F`: **0**.
- Every one of the **1876** setting labels and **5360** option labels is present in `constants.json -> decrypted_strings` (verified by set membership; missing = 0).
- Mode/keybind settings with zero options: **0**.
- Sliders/ranges without numeric bounds: **0**.
- Text fields without max length: **0**.

### Settings by kind

| Kind | Count |
|---|---:|
| slider_double | 509 |
| boolean | 390 |
| mode | 314 |
| group | 157 |
| range_double | 154 |
| color | 113 |
| multi_keybind | 107 |
| multi_select | 58 |
| keybind | 31 |
| text | 18 |
| multi_select_int | 12 |
| action | 7 |
| filter_group | 4 |
| label | 1 |
| action_list | 1 |

### Settings by implementation class

| Class | Count | Meaning |
|---|---:|---|
| `a.bN` | 509 | double slider (min/max/step/unit) |
| `a.AQ` | 390 | boolean toggle |
| `a.bZ` | 306 | mode/dropdown (ri options) |
| `a.bJ` | 154 | two-handle double range (min/max/step/unit) |
| `a.AG` | 113 | colour/gradient picker |
| `a.bu` | 105 | multi-keybind/checkbox list (rR options) |
| `a.AI` | 37 | group container |
| `a.bA` | 37 | block multi-select (dynamic registry) |
| `a.bE` | 31 | single keybind (fS enum options) |
| `a.bv` | 21 | entity multi-select (dynamic registry) |
| `a.AV` | 20 | group container |
| `a.bF` | 18 | text field (max length/placeholder/validators) |
| `a.AC` | 16 | group container |
| `a.AB` | 15 | group container |
| `a.AU` | 12 | group container |
| `a.b0` | 12 | integer multi-select |
| `a.AR` | 8 | group container |
| `a.Aj` | 7 | action button |
| `a.Aw` | 7 | group container |
| `a.A5` | 6 | group container |
| `a.AL` | 5 | group container |
| `a.bt` | 4 | mode/dropdown variant |
| `a.b2` | 4 | mode/dropdown variant |
| `a.A9` | 4 | group container |
| `a.Az` | 3 | group container |
| `a.A_` | 3 | group container |
| `a.Ax` | 3 | group container |
| `a.Ai` | 3 | group container |
| `a.A6` | 3 | group container |
| `a.A4` | 3 | group container |
| `a.AK` | 2 | group container |
| `a.bD` | 2 | entity branch/filter group |
| `a.bc` | 2 | predicate/filter group |
| `a.bM` | 2 | multi-keybind variant |
| `a.Ah` | 1 | group container |
| `a.An` | 1 | group container |
| `a.Am` | 1 | group container |
| `a.bX` | 1 | static label |
| `a.AT` | 1 | group container |
| `a.A3` | 1 | group container |
| `a.Aa` | 1 | group container |
| `a.bq` | 1 | action/keybind list |
| `a.Ae` | 1 | group container |

## Reproduction

- Agent: `step3_runtime/agent/Step3Agent.jar` (`Premain-Class: Step3Agent`).
- Launch: Java 25 + Fabric 0.20.1 / MC 26.2, `@launch.args.used` (copy of the build run's `launch.args` plus `-javaagent`, `-Dstep3.out`, `-Dstep3.guiClasses`, `-Dstep3.openGui=true`).
- Phases: 18 s readiness snapshot, 12 s settled, 12 s HUD, `a.yJ.Y()` GUI open, 5 s GUI snapshot, 30 s final snapshot; shutdown hook wrote a final safety dump. Client exited cleanly at 16:18:49 after `DONE.txt`.
- Original `grim-client-5.0.jar` was only read, never modified. SHA-256 `3D0073AC5B85A0D788398140F3C5574EFF11606222ACBBA040FE84BF9E0ACB4E` is unchanged and matches the build payload.
## Where labels/options/defaults came from

- **Labels:** `a.AY.F` (`int[]` of Unicode code points). The recovered client's `a.AY.g` string field is populated with `Arrays.toString(F)` text for every setting, so `g` was ignored; `F` decodes to the real UI label for **all 1876** settings.
- **Options:** `a.bP.U` / `a.bP.d` lists of `a.rK` option objects; option labels from `a.rK.P` code points. Single keybind options from the `a.fS` enum (`F` label, `b` key code). 5360 option rows, 0 empty option labels.
- **Values/defaults:** the live value field (`a.A7.Y`) at construction time. The run had no profile/config (`tru3club/configs` empty, no active profile), so the live value equals the module constructor's default. `default_source` records this explicitly.
- **Min/max/step:** `a.bN.K` / `a.bJ.Z` (`a.kG` record: `mv` min, `m2` max, `mD` step).
- **Text:** `a.bF.d` max length, `a.bF.s` placeholder, `a.bF.i` validator list.
- **Colour:** `a.AG` value `a.fv` with `Fs` RGBA, `Wx` gradient stops, `iF` interpolation; converted to `#RRGGBBAA` plus full JSON.
- **HUD:** `a.UI` (`U` id, `K` component, `g` title code points, `n` enabled, `o` description enum) and its `a.xr.y` settings.
- **GUI:** `a.yJ.Y()` opened the original ClientMenu; 58 GUI objects were reachable. Static GUI `String[]` tables plus the `a.yJ` screen's reachable strings are in `constants.json -> gui_strings`.
- **Encrypted static tables:** the 1,037 non-plaintext string tables are the shipped J2CC reflection/string-name caches (`Object[] f` + parallel `String[] h`, decrypted on demand by native code, e.g. `a.U0.f` has exactly the 7 declared method-name slots). They do not hold UI labels/options; every UI string was materialised in the live objects and captured. The 1,031 numeric tables are long[]/int[]/empty caches.
- **Keybind option expansion:** every single-keybind setting (`a.bE`) carries all 130 `a.fS` constants as its option set; this is why 31 keybind settings contribute 4,030 of the 5360 option rows. The selected key is in `selected`.
- **Action list:** `a.uY::a` (`a.bq`, Click Actions) exposes three non-AY action entries (`Pearl`, `Firework`, `Potion`); their labels, keys, enabled state and effect count are in `settings_options.csv` / `settings_full.json`.

## Notable runtime findings

- **Module display-name masking:** every `a.xC.Y` runtime name is `"This feature is not supported with Stream Proof"` (and Ambience is `"Fog settings are not supported with Stream Proof"`). The canonical 165 names in `modules.csv` are joined by exact module id (all 165 ids match), so no names are missing; `runtime_name` preserves the masked value.
- **17 modules have no settings by design:** Crystal Optimizer, Air Stuck, Double Tap, No Fall, Instant Stop, No Jump Delay, Ghost Hand, No Miss Delay, No Sign Screen, Null Movement, Multi Task, Water Speed, Teams, Middle Click Friend, Anti Packet Kick, No Friend Damage, Transactions.
- **HUD `a.UB` (`InfoPill`, id 1001) has a blank static title by design:** its label is composed at runtime from the `Elements` setting (Client Name / UID / Player). `a.UB`'s settings and default selection are fully captured.
- **Dynamic option universes (71 settings):** 58 `a.bA`/`a.bv` block/entity selectors, 12 `a.b0` integer selectors, and 1 empty `a.bD` item-branch container do not store a finite option list; their currently selected registry values are captured in `selected`/`value`, and the report flags `options_dynamic=true`.
- **13 action/label settings** (`a.Aj`, `a.bX`, `a.bD`, `a.bc`, `a.bq`) have no scalar value; their labels and linked child settings are captured.
- **No setting was native-only.** 0 settings required IDA/native EA recovery: every label, option, default, min/max/step and value was readable through Java fields.
- **Native cross-reference:** 114 modules have **3,618** native methods in `native_map/module_methods.csv` (all exact EA matches); `modules_enriched.csv` carries the per-module `native_method_count`. No setting object is implemented by one of those native methods: the setting metadata lives in the Java field chains `a.AY` -> `a.A7` -> `a.bP`/`a.bN`/`a.bZ`/`a.bJ`/`a.bE`/`a.bF`, with `a.kG` holding min/max/step.
- **Setting classes are Java-field backed:** none of the **43** live setting implementation classes (`a.bN`, `a.bJ`, `a.bF`, `a.bE`, `a.bZ`, `a.bu`, `a.bA`, `a.bv`, `a.b0`, `a.AQ`, `a.AG`, the `a.AI` group family, `a.Aj`, `a.bX`, `a.bD`, `a.bc`, `a.bq`, `a.bM`, `a.b2`, `a.bt`) has an entry in `native_map/methods.csv` (20,749 registered natives); their labels/values/options are ordinary Java fields (`a.AY.F`, `a.A7.Y`, `a.kG`, `a.bP.U`, `a.rK.P`). The classes still carry J2CC static-dispatcher helpers, but no setting getter requires a native call. Therefore the `module_methods.csv` + IDA fallback was not needed for any setting; 0/1876 settings are native-backed.

## Files

| File | Purpose |
|---|---|
| `constants.json` | canonical modules, HUD, 227 enums, 6,472 static tables, 10k+ decrypted strings, GUI strings |
| `constants_tables.csv` | index of every static table with decrypted/encrypted flag and sample |
| `settings.csv` | one row per setting with label, value/default, min/max/step/unit, options, selected, parent |
| `settings_full.json` | full setting records including colour/range/gradient detail |
| `settings_options.csv` | one row per option (5360 rows) |
| `modules_enriched.csv` | 165 modules with names, categories, descriptions, enabled, setting/option/native counts |
| `hud_widgets_enriched.csv` | 21 HUD widgets with titles, components, settings |
| `decrypted_strings.csv` | every unique decrypted string with its sources |
| `dump/step3_05_final.json` | raw agent snapshot (32.6 MB) |

## Verdict

- **Modules 165/165, HUD 21/21, settings 1876/1876, option rows 5360, static tables 6472.**
- **Missing/empty labels: 0. Missing option labels: 0. Missing slider bounds: 0.**
- **No setting label, option label, default, min/max/step, or value is missing.**
- **Genuinely absent / not materialised:**
  1. Finite option universes for **58 `a.bA`/`a.bv` registry selectors + 12 `a.b0` integer selectors + 1 empty `a.bD` branch container = 71 settings**. The client builds these from Minecraft registries/runtime integers; the selected values are captured, the full universe is not stored.
  2. Runtime module display names are masked as `This feature is not supported with Stream Proof` (Ambience: `Fog settings ...`). Canonical 165 names and descriptions are present from `mapping/modules.csv`, joined by exact module id (165/165 ids match) and verified against the recovered source headers.
  3. `a.UB` (InfoPill, id 1001) intentionally has no static title; its text is composed from the `Elements` setting (Client Name / UID / Player).
  4. The 1,037 encrypted J2CC string-cache tables are reflection-name caches (`Object[] f` + parallel `String[] h`), not UI constants; their plaintext is not stored in Java. All UI constants that the client materialises are in `decrypted_strings`.
  5. 17 modules have no settings by design (listed above).
  6. Click Actions (`a.uY::a`, `a.bq`) effect lists: the three action options (`Pearl`, `Firework`, `Potion`), their keys and enabled flags are complete, but the individual `a.LX` effect descriptors nested under each action were below the agent's capture depth (effect counts 3/2/3 are recorded). They are not `a.AY` settings.
