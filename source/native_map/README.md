# native-core.dll — J2CC native method map

Recovered statically from `native-core.dll` (the module loaded by
`NativeBootstrap.initialize` through `jni-bridge.dll bindLoader(MODULE + 0x1A80)`).
No Minecraft process was launched.

## Result

| Item | Count |
|---|---:|
| Registered native classes (`initClass` map) | **911** |
| `JNINativeMethod` entries / native methods | **20,749** |
| Registrar functions | **911** (all contain `RegisterNatives`) |
| Registrars decompiled | **911 / 911** |
| Unresolved native-core methods | **0** |
| `a/*` classes referenced anywhere in native-core | **1,639** (911 registered + 728 referenced-only) |
| Out-of-scope methods implemented by `jni-bridge.dll` | **4** |

The 20,749 `(class, name, descriptor)` tuples are an exact 1:1 match with the
unique native methods in `grim-client-5.0.jar` for the 911 `a/*` classes.
There are no missing or extra tuples. `NativeBootstrap` and `native/Loader`
are implemented by `jni-bridge.dll`, not by native-core (see
`unresolved.csv`).

## Files

| File | Meaning |
|---|---|
| `classes.csv` | class → registrar EA/RVA, lambda vtable, map-construction block |
| `methods.csv` | class, method name, descriptor, native EA/RVA, native name |
| `strings.txt` | relevant strings with native-core addresses and categories |
| `native_classes.txt` | all `a/*` class names found in native-core; registered/referenced status |
| `unresolved.csv` | methods outside native-core scope |
| `decomp/` | 912 Hex-Rays files: 911 registrars + `initClass` (`_index.tsv` lists them) |
| `summary.json` | machine-readable counts |

Concrete sizes: `classes.csv` 911 data rows, `methods.csv` 20,749 data rows,
`strings.txt` 8,601 string rows, `native_classes.txt` 1,639 class rows,
`decomp/` 912 `.c` files (4.4 MB of pseudocode).

### `methods.csv` columns

```
class,method_name,descriptor,native_ea,native_name,registrar_ea,
registration_order,native_rva,native_name_basis,confidence,
native_name_index,ida_function
```

* `native_ea` — exact function pointer from the `JNINativeMethod` entry.
  EAs use the DLL's preferred image base `0x46EF35AF0000`; subtract it to get
  the RVA (also present in `native_rva`).
* `native_name` — `j2cc_<class>_<method>_<methodIndex>` generated using the
  J2CC naming rule (`Util.turnIntoIdentifier`, `CompilerJob` line 45).
  The real symbol names were stripped from the DLL; the PDB name
  `j2cc_natives.pdb` is present, but the PDB itself is unavailable. The
  `native_name_basis=derived_j2cc_convention` column makes this explicit.
* `native_name_index` — index of the method in the class's full method list
  (not the registration ordinal), taken from the class file.
* `ida_function` — `no` for 741 leaf/native wrappers that are not in IDA's
  `.pdata`-derived function list (for example `mov rax,r8; ret`). Their native
  EA is still exact; only IDA function metadata is absent.
* `confidence=high` for every row: names/descriptors were matched 1:1 against
  the jar and the function pointer came directly from the native table.

## Exact recovery method

### 1. Constant pool and initialized strings

`native-core.dll` has a J2CC `StringCpInfo` at RVA `0xE2D8B70`:

```
ptr = 0x46EF43DC8B90   (RVA 0xE2D8B90)
n   = 0x13C0D          (80,909 bytes)
```

`0xE2D8B80` is the `stringConstantPool` pointer used by the string helper.
The compiler also copied class names, method names and descriptors into a
writable BSS buffer starting at RVA `0xE33CFD0`. The giant static initializer
at RVA `0x43EA0` (`sub_46EF35B33EA0`, 697,375 bytes) writes those bytes with
immediate and `movups` stores. `scripts/emulate_init.py` emulates those stores;
the class-name region `0xE33CFD0..0xE33E1FF` is fully covered (4,655/4,655
bytes), and all method/descriptor strings resolve with zero gaps.

### 2. `initClass` and its unordered_map

`initClass` is at RVA `0x1A80`. It:

1. calls the JNI `Class.getName` helper (`cache::clazzName`) to obtain the
   binary class name, which is dotted (`a.A0`);
2. hashes that dotted name with **FNV-1a 64**:
   offset basis `0xCBF29CE484222325`, prime `0x100000001B3`;
3. masks the hash with the map mask at RVA `0xE33CFB0`;
4. walks the bucket array at RVA `0xE33CF98`, comparing the full key;
5. follows the `std::function` at node `+0x68` and invokes its vtable slot
   `+0x10` with `(JNIEnv*, jclass)`.

Relevant globals:

| RVA | Role |
|---|---|
| `0xE33CF80` | unordered_map object base |
| `0xE33CF88` | end node |
| `0xE33CF98` | bucket array |
| `0xE33CFB0` | bucket mask |

### 3. `initClassRegistrars`

The map builder is at RVA `0x24C0` (`sub_46EF35AF24C0`, 225,038 bytes).
It contains **911** repeated blocks. Each block:

```
lea rsi, [class-name string in BSS]
...
lea rcx, [0xE33CF80]          ; map object
call unordered_map::emplace
...
lea rax, [lambda vtable]      ; _Func_impl_no_alloc<lambda_N>
mov [node+0x30], rax
...
```

`classes.csv` records the block RVA (`map_block_rva`), the class-name address
(`class_string_ea`) and the lambda vtable (`lambda_vtable_rva`). The registrar
is the vtable's third pointer, i.e. **`vtable[+0x10]`**, which is the
`_Do_call`/lambda call operator. All 911 registrar EAs are recognized
functions and all contain the JNI `RegisterNatives` call.

The map keys are JNI binary names with dots (`a.A0`), because they come from
`Class.getName()`. `classes.csv`/`methods.csv` use the equivalent internal
form with slashes (`a/A0`) so they join directly to class files; the original
dotted key is retained in `classes.csv:class_dotted`.

### 4. `JNINativeMethod[]` extraction

Every registrar builds a stack array of 24-byte `JNINativeMethod` entries:

```
struct JNINativeMethod { char* name; char* signature; void* fnPtr; };
```

and calls:

```asm
lea r8, [rsp+array_base]
mov r9d, <count>
call qword ptr [rax+0x6B8]    ; JNIEnv::RegisterNatives, vtable slot 0x6B8
```

`scripts/parse_registrars.py` disassembles each registrar, tracks `lea`/`mov`
register values and stack stores, then reads the array. Result: **911
registrars, 20,749 entries, 0 unresolved**.

### 5. Validation

* all 911 classes produce a registry entry;
* all 911 registrars contain a `call [rax+0x6B8]`;
* table count per class equals the class's native-method count in the jar;
* the full `(class, method, descriptor)` multiset equals the 911 `a/*` classes
  in `grim-client-5.0.jar` exactly (20,749 unique tuples);
* `recovery-bundle/hooks/a/fR.class` duplicates `a/fR.class` in the jar; using
  the primary copy removes the double count and still gives 20,749.

## Confidence and unresolved items

* **Class → registrar: exact/high.** Derived from 911/911 map-construction
  blocks and independently checked with the JNI call site.
* **Method name/descriptor → native EA: exact/high.** Read directly from the
  native table and matched 1:1 to the jar.
* **`native_name`: derived.** The DLL has no symbol table; names follow the
  documented J2CC convention. They are not claimed to be recovered literal
  symbols.
* **741 leaf functions:** `native_ea` is exact, but IDA did not create a
  function object for them because they lack `.pdata` unwind entries. They are
  marked `ida_function=no`; all 741 decode to valid code ending in `ret`
  (646 are 2-instruction identity wrappers `mov rax,r8; ret`).
* **Unresolved / out of scope:** `NativeBootstrap.installHooks`,
  `NativeBootstrap.bindLoader`, `NativeBootstrap.traceNativeFailure` and
  `native/Loader.initClass` are `jni-bridge.dll` exports, not native-core
  methods. They are listed in `unresolved.csv` with status `UNRESOLVED`
  (not present in native-core's `initClass` map).

## Reproduce

Scripts are in `scripts/`:

```
pe.py                    PE parser
strings_pool.py          extract data strings
scan_text_refs.py        linear capstone scan of RIP-relative .data refs
parse_mapbuild.py        recover 911 (class string, vtable, registrar) triples
emulate_init.py          emulate static initializer into bss_init.bin
parse_registrars.py      recover JNINativeMethod arrays
build_outputs.py         emit classes/methods/strings/native_classes
validate.py              cross-check against jar and IDA function list
repair_all.py            IDA: re-create the 911 registrar functions
decomp_pass2.py          IDA: Hex-Rays decompile all registrars
```

IDA 9.5 was invoked headless as
`idat.exe -A -S<script> native-core.dll`. The database next to
`grim_native/native-core.dll` reopened correctly; the copy under
`grim_re/ida/` did not, so the working database was used.

## Caveats

* `initClass`'s decompilation carries Hex-Rays' `// bad sp value at call`
  warning because the function object had to be recreated from bytes; the
  disassembly and the algorithm above were verified directly against the
  binary.
* `strings.txt` is deduplicated by address; many methods intentionally share
  the same J2CC constant-pool string.
* `native_classes.txt` lists `a/Bg` and `a/lb` as registered even though those
  two names were not found by the plain NUL-string scan; they are present in
  the initialized BSS class-name buffer.
