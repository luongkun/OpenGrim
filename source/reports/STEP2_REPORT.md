# Step 2 — native-core.dll native logic lift
Date: 2026-11-08  
Scope: every `(class, method, descriptor)` in `native_map/methods.csv` (911 classes, 20,749 methods).  
Method: IDA 9.5 Hex-Rays + J2CC/JNI pattern lifting (`scripts/lift_core.py`) + jar-derived prototypes.
## Headline
| Item | Count |
|---|---:|
| Native classes | **911** |
| Native methods in `methods.csv` | **20,749** |
| Methods emitted with a Java body | **20,749 / 20,749** |
| Java class files | **911** |
| `// native EA:` method markers in Java | **20,749** |
| Hex-Rays pseudocode available (raw or typed) | **19,830** |
| Assembly/Capstone fallback | **919** |
| Silently dropped methods | **0** |
| Methods with no matching source row | **0** |
| Per-method IR records | **20,749** |

## Confidence
| Tier | Count | Meaning |
|---|---:|---|
| high | 3291 | identity/getter/setter/delegate; every JNI/field/method ref resolved, no unresolved marker |
| medium | 1400 | resolved logic with labels/helper calls or a small number of unresolved spots |
| low | 16058 | assembly fallback, large C body with unresolved JNI args, or synthetic default |

## Lift shape
| Pattern in generated Java | Methods |
|---|---:|
| plain getters (`return self.field` / `return X.field`) | 2738 |
| setters (`self.field = arg0`) | 373 |
| identity wrappers (`return argN`) | 611 |
| constant/default returns | 13387 |
| methods containing a JNI/Java method call | 16280 |
| methods containing `super.` calls | 7605 |
| methods with unresolved markers | 2235 |
| methods with `// goto LABEL_x` / label comments | 14341 |
| assembly/Capstone fallback bodies | 999 |
| average body lines | 270.1 |

## Module / HUD / GUI / hook coverage
Of the 20,749 natives, **3794** belong to the **329** classes that have a readable counterpart in `final_source` (modules, HUD, GUI, hooks).
| Tier | Count |
|---|---:|
| high | 586 |
| medium | 117 |
| low | 3091 |

Examples of exact simple lifts:
```java
// a/x6.s()La/AQ;  (AimAssist getter)
return self.k;
// a/x6.I(La/Yw;)V  (AimAssist setter)
self.v = arg0;
// a/En.M(Z)V  (boolean setting)
self.S = arg0;
// a/Pb.j([I[I)Z
return (Arrays.equals(arg0, arg1) != 0);
```

Combat/render handlers with J2CC indy bootstrap and jvalue stack shuffles are
emitted as Java-like IR and marked `low`; their JNI call surface is still
resolved in `ir/methods.jsonl`.

## Unresolved / fallback cases
| Reason | Count |
|---|---:|
| raw_pass_tail_capstone | 649 |
| hexrays_size_limit_ge_128KiB | 141 |
| leaf_wrapper_1_3_bytes | 129 |

The 790 large functions (179 at/above 128 KiB + 649 raw-pass tail) are not
fully decompiled Hex-Rays pseudocode. They are **not dropped**: each has a
Capstone assembly summary (JNI call census + first instructions) in `c_typed/`
and a Java body that records the observed JNI surface and a default/return stub.
The remaining 129 are 1-3 byte leaf wrappers synthesized from assembly. Exact EAs
for the large cases are below.

### Largest fallback methods (top 40)
| idx | class | method | descriptor | native EA | size | reason |
|---:|---|---|---|---|---:|---|
| 15090 | `a/ol` | `v` | `(I)V` | `0x46ef3dd0ada0` | 6482942 | hexrays_size_limit_ge_128KiB |
| 3736 | `a/MO` | `x` | `([Ljava/lang/Object;)V` | `0x46ef3c998250` | 2070410 | hexrays_size_limit_ge_128KiB |
| 14233 | `a/oA` | `q` | `([Ljava/lang/Object;)V` | `0x46ef3d7db680` | 2054355 | hexrays_size_limit_ge_128KiB |
| 4321 | `a/PY` | `L` | `(J)V` | `0x46ef3f1dfc10` | 1407738 | hexrays_size_limit_ge_128KiB |
| 5565 | `a/Qc` | `w` | `([Ljava/lang/Object;)V` | `0x46ef3f684820` | 1140372 | hexrays_size_limit_ge_128KiB |
| 9494 | `a/gE` | `W` | `(La/gt;)[Ljava/lang/Runnable;` | `0x46ef39040a70` | 1112025 | hexrays_size_limit_ge_128KiB |
| 19789 | `a/zs` | `d` | `([Ljava/lang/Object;)La/Se;` | `0x46ef433751f0` | 1027009 | hexrays_size_limit_ge_128KiB |
| 17740 | `a/ur` | `n` | `(La/Yh;)V` | `0x46ef414d43c0` | 1002773 | hexrays_size_limit_ge_128KiB |
| 17743 | `a/ur` | `J` | `([Ljava/lang/Object;)V` | `0x46ef415cdaf0` | 990572 | hexrays_size_limit_ge_128KiB |
| 7913 | `a/bp` | `Q` | `([Ljava/lang/Object;)V` | `0x46ef3635db80` | 973728 | hexrays_size_limit_ge_128KiB |
| 7917 | `a/bp` | `R` | `([Ljava/lang/Object;)Z` | `0x46ef36460160` | 855174 | hexrays_size_limit_ge_128KiB |
| 7918 | `a/bp` | `N` | `([Ljava/lang/Object;)Z` | `0x46ef36530e70` | 849647 | hexrays_size_limit_ge_128KiB |
| 6879 | `a/WX` | `lambda$command$2` | `(JLa/sv;)V` | `0x46ef4245e0f0` | 813572 | hexrays_size_limit_ge_128KiB |
| 5000 | `a/C0v` | `l` | `([Ljava/lang/Object;)V` | `0x46ef36c282a0` | 746829 | hexrays_size_limit_ge_128KiB |
| 7858 | `a/at` | `lambda$command$2` | `(JLa/sv;)V` | `0x46ef35f1a970` | 712901 | hexrays_size_limit_ge_128KiB |
| 5147 | `a/P8` | `lambda$spawnCommand$0` | `(JLa/sv;)V` | `0x46ef3e98ed60` | 712111 | hexrays_size_limit_ge_128KiB |
| 13592 | `a/mG` | `lambda$update$1` | `(JLa/HB;La/HB;)V` | `0x46ef3c0ec400` | 709637 | hexrays_size_limit_ge_128KiB |
| 15347 | `a/pT` | `j` | `([Ljava/lang/Object;)V` | `0x46ef3f0a0e70` | 671747 | hexrays_size_limit_ge_128KiB |
| 20154 | `a/zM` | `lambda$friendRequestCommand$1` | `(IIZBLa/sv;)V` | `0x46ef43220a40` | 616171 | hexrays_size_limit_ge_128KiB |
| 5142 | `a/P8` | `lambda$setSlotCommand$3` | `(JLa/sv;)V` | `0x46ef3e8e0200` | 604473 | hexrays_size_limit_ge_128KiB |
| 12516 | `a/hR` | `P` | `([Ljava/lang/Object;)V` | `0x46ef3a9328e0` | 544015 | hexrays_size_limit_ge_128KiB |
| 12288 | `a/fx` | `lambda$confirmImport$1` | `(ISSLa/HS;)V` | `0x46ef38de56b0` | 525099 | hexrays_size_limit_ge_128KiB |
| 2705 | `a/KC` | `R` | `(La/CE4;)V` | `0x46ef3b970950` | 519855 | hexrays_size_limit_ge_128KiB |
| 18077 | `a/wF` | `F` | `(La/Y5;)V` | `0x46ef41f844c0` | 519192 | hexrays_size_limit_ge_128KiB |
| 12804 | `a/gp` | `Y` | `(FF)V` | `0x46ef39270080` | 517646 | hexrays_size_limit_ge_128KiB |
| 14361 | `a/nz` | `B` | `([Ljava/lang/Object;)V` | `0x46ef3d6186d0` | 502504 | hexrays_size_limit_ge_128KiB |
| 7423 | `a/CE5` | `W` | `([Ljava/lang/Object;)V` | `0x46ef36e339e0` | 501409 | hexrays_size_limit_ge_128KiB |
| 4949 | `a/PA` | `lambda$deleteRule$2` | `(JLa/DE;)V` | `0x46ef3ec03060` | 488293 | hexrays_size_limit_ge_128KiB |
| 14363 | `a/nz` | `lambda$submit$0` | `(ISLjava/lang/String;ILjava/lang/Boolean;)V` | `0x46ef3d6afc90` | 487623 | hexrays_size_limit_ge_128KiB |
| 7859 | `a/at` | `lambda$command$5` | `(Ljava/lang/String;IILjava/lang/Boolean;)V` | `0x46ef35fc8c90` | 471864 | hexrays_size_limit_ge_128KiB |
| 13267 | `a/jl` | `I` | `([Ljava/lang/Object;)Ljava/lang/String;` | `0x46ef3b737a10` | 464680 | hexrays_size_limit_ge_128KiB |
| 7429 | `a/CE5` | `o` | `([Ljava/lang/Object;)V` | `0x46ef36eb6240` | 457604 | hexrays_size_limit_ge_128KiB |
| 2890 | `a/Mi` | `a` | `(La/CNM;)Z` | `0x46ef3c1fbf80` | 450604 | hexrays_size_limit_ge_128KiB |
| 5478 | `a/RD` | `D` | `([Ljava/lang/Object;)Z` | `0x46ef3fb0ecd0` | 447665 | hexrays_size_limit_ge_128KiB |
| 5133 | `a/P8` | `F` | `([Ljava/lang/Object;)La/u5;` | `0x46ef3e7fad60` | 439474 | hexrays_size_limit_ge_128KiB |
| 20155 | `a/zM` | `lambda$friendRequestCommand$2` | `(JLjava/lang/String;La/UR;ZLa/_N;Ljava/lang/Throwable;)V` | `0x46ef432b71e0` | 437001 | hexrays_size_limit_ge_128KiB |
| 13796 | `a/n2` | `lambda$dynamicPositionCommand$3` | `(JLa/sv;)V` | `0x46ef3d042140` | 427065 | hexrays_size_limit_ge_128KiB |
| 17027 | `a/ta` | `u` | `()V` | `0x46ef40552d30` | 426330 | hexrays_size_limit_ge_128KiB |
| 3341 | `a/MK` | `x` | `([Ljava/lang/Object;)La/va;` | `0x46ef3c6b0320` | 412288 | hexrays_size_limit_ge_128KiB |
| 7935 | `a/bp` | `lambda$commit$1` | `(JLa/DE;Ljava/lang/String;)V` | `0x46ef3668aa40` | 408120 | hexrays_size_limit_ge_128KiB |

Full list: `ir/methods.jsonl` (`status=asm_only`) and `cache/status_pending.jsonl` / `cache/status_tgiants.jsonl`.

## What the lifter recovers

| J2CC/JNI pattern | Java rendering |
|---|---|
| `cache::findClass` | `X.class` / class literal |
| `cache::getStaticField` + `GetStatic*Field` | `X.field` |
| `cache::getNonstaticField` + `Get*Field` | `self.field` |
| `cache::getStaticMethod` + `CallStatic*MethodA/V` | `X.method(args)` |
| `cache::getNonstaticMethod` + `Call*MethodA/V` | `self.method(args)` |
| `CallNonvirtual*MethodA/V` | `super.method(args)` |
| 5,924 generated `*MethodV` thunks | `receiver.method(args)` |
| `NewObjectA` / `AllocObject` | `new X(args)` |
| `NewObjectArray` / `GetObjectArrayElement` / `SetObjectArrayElement` | `new X[n]`, `a[i]` |
| `NewStringUTF` + J2CC string pool | `"literal"` |
| `Long.valueOf` / `valueOf` + `*MethodA` stack | boxing / call arguments |
| `ExceptionCheck` / `ThrowNew` | exception checks elided; `throw new X(msg)` |
| arithmetic, branches, switches, `goto` | Java expressions / `if` / `switch` / labelled comments |

## Validation
* Every `methods.csv` row has an `idx` 0..20748, a generated Java method, and an IR record.
* 911 Java files, one per registered `a/*` class, with all jar fields and methods (native lifted; non-native stubbed with a comment).
* Case-only class-name collisions are disambiguated in file names (`BA.java` vs `Ba__0.java`); declared class names are unchanged.
* `scripts/validate_lift.py`: 0 lifter exceptions over all available C files.
* Java syntax is a reference tree, not a compile target: raw Hex-Rays constructs such as unknown JNI helper calls and unresolved stack slots remain marked; `scripts/validate_java.py` reports the parse status.

## Reproduce
See `README_LIFTER.md`. Short form:
```powershell
python scripts/parse_jar.py
python scripts/make_prototypes.py
python scripts/parse_jni.py
python scripts/build_readable.py
python scripts/plan_chunks.py
# IDA: decompile_worker.py per chunk (raw C)
# IDA: typed_worker.py for readable/large non-void methods (typed C)
python scripts/capstone_giants.py
python scripts/capstone_pending.py
python scripts/generate_java.py
python scripts/validate_java.py
```

## Caveats
* Hex-Rays infers some JNI vtable calls with too few arguments (e.g. `GetObjectArrayElement(env, arr)` instead of `(env, arr, idx)`). The lifter fills what it can from preceding `GetArrayLength` comparisons and marks the rest `/*index unresolved*/` / `/*value unresolved*/`.
* The 790 large functions listed above are Capstone summaries, not full logic.
* 14341 methods retain one or more `goto`/label constructs as comments; they are Java-like IR, not fully structured Java. 2235 methods retain `/*...unresolved*/` markers.
* Readable names are attached only for the 329 classes present in `final_source`; the emitted classes keep the original `a/*` identifiers to preserve structure.
* No Minecraft process was launched; all work is static. `final_source/` was read-only; every generated artifact is under `step2_native/`.
