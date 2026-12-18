package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;

public class O3 {
   private static final int l;
   private static final int O;
   private static final int x;
   private static final int k;
   private static final int W;
   private static final int X;
   private static final int I;
   private static final int c;
   private final SI L;
   private final W5 a;
   private final double s;
   private final int q;
   private static String[] e;
   private static final long b = odd.AL(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap f;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[15];
   private static final String[] i = new String[15];

   public O3(SI param1, SI param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O3.b J
      // 03: ldc2_w 15471475891276
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 89572010391792
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: aload 0
      // 16: aload 1
      // 17: putfield a/O3.L La/SI;
      // 1a: ldc2_w 5399980824348207431
      // 1d: lload 3
      // 1e: invokedynamic i (JJ)I bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 0
      // 24: aload 1
      // 25: invokestatic a/E.K (La/SI;)La/W5;
      // 28: putfield a/O3.a La/W5;
      // 2b: istore 7
      // 2d: aload 0
      // 2e: getstatic a/an.L La/mx;
      // 31: iload 7
      // 33: ifne 5c
      // 36: invokeinterface a/mx.B ()La/z1; 1
      // 3b: ifnonnull 59
      // 3e: goto 4b
      // 41: ldc2_w 5399870508106299910
      // 44: lload 3
      // 45: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: dconst_0
      // 4c: goto 67
      // 4f: ldc2_w 5399870508106299910
      // 52: lload 3
      // 53: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: getstatic a/an.L La/mx;
      // 5c: invokeinterface a/mx.B ()La/z1; 1
      // 61: aload 1
      // 62: invokeinterface a/z1.i (La/SI;)D 2
      // 67: putfield a/O3.s D
      // 6a: aload 0
      // 6b: aload 1
      // 6c: lload 5
      // 6e: aload 2
      // 6f: bipush 3
      // 70: anewarray 4
      // 73: dup_x1
      // 74: swap
      // 75: bipush 2
      // 76: swap
      // 77: aastore
      // 78: dup_x2
      // 79: dup_x2
      // 7a: pop
      // 7b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e: bipush 1
      // 7f: swap
      // 80: aastore
      // 81: dup_x1
      // 82: swap
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: invokestatic a/O3.U ([Ljava/lang/Object;)I
      // 89: putfield a/O3.q I
      // 8c: ldc2_w 5400342375026670579
      // 8f: lload 3
      // 90: invokedynamic i (JJ)Z bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: ifeq b3
      // 98: iinc 7 1
      // 9b: iload 7
      // 9d: ldc2_w 5400149436887062309
      // a0: lload 3
      // a1: invokedynamic i (IJJ)V bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: goto b3
      // a9: ldc2_w 5399870508106299910
      // ac: lload 3
      // ad: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: return
      // try (23 -> 29): 30 a/Pl
      // try (27 -> 36): 36 a/Pl
      // try (44 -> 79): 80 a/Pl
   }

   private static int U(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/SI
      // 007: astore 1
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast a/SI
      // 00e: astore 4
      // 010: dup
      // 011: bipush 1
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 2
      // 01a: pop
      // 01b: getstatic a/O3.b J
      // 01e: lload 2
      // 01f: lxor
      // 020: lstore 2
      // 021: ldc2_w 7259421836232099593
      // 024: lload 2
      // 025: invokedynamic i (JJ)I bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: bipush 0
      // 02b: istore 6
      // 02d: istore 5
      // 02f: aload 4
      // 031: iload 5
      // 033: ifne 056
      // 036: getstatic a/an.L La/mx;
      // 039: invokeinterface a/mx.B ()La/z1; 1
      // 03e: if_acmpne 054
      // 041: goto 04e
      // 044: ldc2_w 7259241709587829832
      // 047: lload 2
      // 048: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: iload 6
      // 050: bipush 1
      // 051: ior
      // 052: istore 6
      // 054: aload 4
      // 056: iload 5
      // 058: lconst_1
      // 059: lload 2
      // 05a: lcmp
      // 05b: ifge 088
      // 05e: ifne 086
      // 061: aload 1
      // 062: if_acmpne 084
      // 065: goto 072
      // 068: ldc2_w 7259241709587829832
      // 06b: lload 2
      // 06c: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: iload 6
      // 074: sipush 32458
      // 077: ldc2_w 738886836072083150
      // 07a: lload 2
      // 07b: lxor
      // 07c: invokedynamic a (IJ)I bsm=a/O3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ior
      // 082: istore 6
      // 084: aload 4
      // 086: iload 5
      // 088: ldc2_w -1960288916424864611
      // 08b: lload 2
      // 08c: lcmp
      // 08d: ifgt 0f2
      // 090: ifne 0f0
      // 093: getstatic a/an.L La/mx;
      // 096: invokeinterface a/mx.Q ()La/SI; 1
      // 09b: if_acmpne 0ee
      // 09e: goto 0ab
      // 0a1: ldc2_w 7259241709587829832
      // 0a4: lload 2
      // 0a5: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: invokestatic a/ia.N ()La/ia;
      // 0ae: invokeinterface a/ia.L ()La/QK; 1
      // 0b3: invokeinterface a/QK.e ()La/BG; 1
      // 0b8: invokevirtual a/BG.e ()Z
      // 0bb: iload 5
      // 0bd: ifne 105
      // 0c0: goto 0cd
      // 0c3: ldc2_w 7259241709587829832
      // 0c6: lload 2
      // 0c7: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: ifeq 0ee
      // 0d0: goto 0dd
      // 0d3: ldc2_w 7259241709587829832
      // 0d6: lload 2
      // 0d7: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: iload 6
      // 0df: bipush 73
      // 0e1: ldc2_w 8477683529479131206
      // 0e4: lload 2
      // 0e5: lxor
      // 0e6: invokedynamic a (IJ)I bsm=a/O3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ior
      // 0ec: istore 6
      // 0ee: aload 4
      // 0f0: iload 5
      // 0f2: ifne 191
      // 0f5: instanceof a/CEs
      // 0f8: goto 105
      // 0fb: ldc2_w 7259241709587829832
      // 0fe: lload 2
      // 0ff: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: ifeq 18f
      // 108: aload 4
      // 10a: checkcast a/CEs
      // 10d: astore 7
      // 10f: invokestatic a/_P.l ()La/Gr;
      // 112: aload 7
      // 114: invokevirtual a/Gr.V (La/CEs;)Z
      // 117: lload 2
      // 118: ldc2_w -5219903017176753378
      // 11b: lcmp
      // 11c: iflt 142
      // 11f: iload 5
      // 121: ifne 142
      // 124: ifeq 13a
      // 127: goto 134
      // 12a: ldc2_w 7259241709587829832
      // 12d: lload 2
      // 12e: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: iload 6
      // 136: bipush 2
      // 137: ior
      // 138: istore 6
      // 13a: invokestatic a/_P.n ()La/x_;
      // 13d: aload 7
      // 13f: invokevirtual a/x_.c (La/CEs;)Z
      // 142: iload 5
      // 144: ifne 17a
      // 147: ifeq 15d
      // 14a: goto 157
      // 14d: ldc2_w 7259241709587829832
      // 150: lload 2
      // 151: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: iload 6
      // 159: bipush 4
      // 15a: ior
      // 15b: istore 6
      // 15d: aload 7
      // 15f: lconst_1
      // 160: lload 2
      // 161: lcmp
      // 162: ifge 191
      // 165: iload 5
      // 167: ifne 191
      // 16a: invokestatic a/E.R (La/CEs;)Z
      // 16d: goto 17a
      // 170: ldc2_w 7259241709587829832
      // 173: lload 2
      // 174: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: ifeq 18f
      // 17d: iload 6
      // 17f: sipush 24290
      // 182: ldc2_w 3391161998184304367
      // 185: lload 2
      // 186: lxor
      // 187: invokedynamic a (IJ)I bsm=a/O3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ior
      // 18d: istore 6
      // 18f: aload 4
      // 191: iload 5
      // 193: ifne 1bf
      // 196: invokeinterface a/SI.p ()Z 1
      // 19b: ifeq 1bd
      // 19e: goto 1ab
      // 1a1: ldc2_w 7259241709587829832
      // 1a4: lload 2
      // 1a5: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: iload 6
      // 1ad: sipush 7067
      // 1b0: ldc2_w 807440667341163416
      // 1b3: lload 2
      // 1b4: lxor
      // 1b5: invokedynamic a (IJ)I bsm=a/O3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: ior
      // 1bb: istore 6
      // 1bd: aload 4
      // 1bf: invokeinterface a/SI.r ()La/W5; 1
      // 1c4: astore 7
      // 1c6: invokestatic a/ia.N ()La/ia;
      // 1c9: invokeinterface a/ia.R ()La/nf; 1
      // 1ce: invokeinterface a/nf.O ()La/wl; 1
      // 1d3: aload 7
      // 1d5: getfield a/W5.Z D
      // 1d8: aload 7
      // 1da: getfield a/W5.p D
      // 1dd: aload 7
      // 1df: getfield a/W5.c D
      // 1e2: aload 7
      // 1e4: getfield a/W5.U D
      // 1e7: aload 7
      // 1e9: getfield a/W5.I D
      // 1ec: aload 7
      // 1ee: getfield a/W5.D D
      // 1f1: invokeinterface a/wl.y (DDDDDD)Z 13
      // 1f6: iload 5
      // 1f8: ifne 21f
      // 1fb: ifeq 21d
      // 1fe: goto 20b
      // 201: ldc2_w 7259241709587829832
      // 204: lload 2
      // 205: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: athrow
      // 20b: iload 6
      // 20d: sipush 21406
      // 210: ldc2_w 8616789835415536534
      // 213: lload 2
      // 214: lxor
      // 215: invokedynamic a (IJ)I bsm=a/O3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ior
      // 21b: istore 6
      // 21d: iload 6
      // 21f: ireturn
      // try (28 -> 34): 35 a/Pl
      // try (44 -> 52): 53 a/Pl
      // try (66 -> 75): 76 a/Pl
      // try (72 -> 86): 87 a/Pl
      // try (80 -> 92): 93 a/Pl
      // try (106 -> 109): 110 a/Pl
      // try (118 -> 128): 129 a/Pl
      // try (140 -> 143): 144 a/Pl
      // try (152 -> 160): 161 a/Pl
      // try (175 -> 179): 180 a/Pl
      // try (195 -> 214): 215 a/Pl
   }

   public boolean L() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O3.b J
      // 03: ldc2_w 29488526579444
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -9202724021546610949
      // 0b: lload 1
      // 0c: invokedynamic i (JJ)I bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/O3.q I
      // 16: iload 3
      // 17: ifeq 3a
      // 1a: bipush 1
      // 1b: iand
      // 1c: ifeq 3d
      // 1f: goto 2c
      // 22: ldc2_w -9203064753373744962
      // 25: lload 1
      // 26: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: bipush 1
      // 2d: goto 3a
      // 30: ldc2_w -9203064753373744962
      // 33: lload 1
      // 34: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: goto 3e
      // 3d: bipush 0
      // 3e: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (12 -> 21): 22 a/Pl
   }

   public boolean d() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O3.b J
      // 03: ldc2_w 69660982649754
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8441615670336099985
      // 0b: lload 1
      // 0c: invokedynamic i (JJ)I bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/O3.q I
      // 16: iload 3
      // 17: ifne 3a
      // 1a: bipush 2
      // 1b: iand
      // 1c: ifeq 3d
      // 1f: goto 2c
      // 22: ldc2_w 8441435474991220176
      // 25: lload 1
      // 26: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: bipush 1
      // 2d: goto 3a
      // 30: ldc2_w 8441435474991220176
      // 33: lload 1
      // 34: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: goto 3e
      // 3d: bipush 0
      // 3e: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (12 -> 21): 22 a/Pl
   }

   public boolean V() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O3.b J
      // 03: ldc2_w 9680764558884
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 619607094473786923
      // 0b: lload 1
      // 0c: invokedynamic i (JJ)I bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/O3.q I
      // 16: iload 3
      // 17: ifeq 3a
      // 1a: bipush 4
      // 1b: iand
      // 1c: ifeq 3d
      // 1f: goto 2c
      // 22: ldc2_w 619305704524871790
      // 25: lload 1
      // 26: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: bipush 1
      // 2d: goto 3a
      // 30: ldc2_w 619305704524871790
      // 33: lload 1
      // 34: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: goto 3e
      // 3d: bipush 0
      // 3e: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (12 -> 21): 22 a/Pl
   }

   public boolean t() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O3.b J
      // 03: ldc2_w 86260002817386
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3182121260189306783
      // 0b: lload 1
      // 0c: invokedynamic i (JJ)I bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/O3.q I
      // 16: iload 3
      // 17: ifne 46
      // 1a: sipush 24290
      // 1d: ldc2_w 3391109358517680519
      // 20: lload 1
      // 21: lxor
      // 22: invokedynamic a (IJ)I bsm=a/O3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: iand
      // 28: ifeq 49
      // 2b: goto 38
      // 2e: ldc2_w -3182230743174077664
      // 31: lload 1
      // 32: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: bipush 1
      // 39: goto 46
      // 3c: ldc2_w -3182230743174077664
      // 3f: lload 1
      // 40: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: goto 4a
      // 49: bipush 0
      // 4a: ireturn
      // try (8 -> 19): 20 a/Pl
      // try (12 -> 25): 26 a/Pl
   }

   public boolean U() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O3.b J
      // 03: ldc2_w 51612141171998
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7179704704227831057
      // 0b: lload 1
      // 0c: invokedynamic i (JJ)I bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/O3.q I
      // 16: iload 3
      // 17: ifeq 46
      // 1a: sipush 7067
      // 1d: ldc2_w 807423757633260676
      // 20: lload 1
      // 21: lxor
      // 22: invokedynamic a (IJ)I bsm=a/O3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: iand
      // 28: ifeq 49
      // 2b: goto 38
      // 2e: ldc2_w 7179319983817397076
      // 31: lload 1
      // 32: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: bipush 1
      // 39: goto 46
      // 3c: ldc2_w 7179319983817397076
      // 3f: lload 1
      // 40: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: goto 4a
      // 49: bipush 0
      // 4a: ireturn
      // try (8 -> 19): 20 a/Pl
      // try (12 -> 25): 26 a/Pl
   }

   public boolean A() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O3.b J
      // 03: ldc2_w 14603778355725
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2644060108902123270
      // 0b: lload 1
      // 0c: invokedynamic i (JJ)I bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/O3.q I
      // 16: iload 3
      // 17: ifne 46
      // 1a: sipush 21406
      // 1d: ldc2_w 8616740308343030681
      // 20: lload 1
      // 21: lxor
      // 22: invokedynamic a (IJ)I bsm=a/O3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: iand
      // 28: ifeq 49
      // 2b: goto 38
      // 2e: ldc2_w 2643950273673745479
      // 31: lload 1
      // 32: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: bipush 1
      // 39: goto 46
      // 3c: ldc2_w 2643950273673745479
      // 3f: lload 1
      // 40: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: goto 4a
      // 49: bipush 0
      // 4a: ireturn
      // try (8 -> 19): 20 a/Pl
      // try (12 -> 25): 26 a/Pl
   }

   public boolean J() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O3.b J
      // 03: ldc2_w 121754634962612
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1155506659668270779
      // 0b: lload 1
      // 0c: invokedynamic i (JJ)I bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/O3.q I
      // 16: iload 3
      // 17: ifeq 46
      // 1a: sipush 32458
      // 1d: ldc2_w 738974369316379256
      // 20: lload 1
      // 21: lxor
      // 22: invokedynamic a (IJ)I bsm=a/O3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: iand
      // 28: ifeq 49
      // 2b: goto 38
      // 2e: ldc2_w 1155262571069038846
      // 31: lload 1
      // 32: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: bipush 1
      // 39: goto 46
      // 3c: ldc2_w 1155262571069038846
      // 3f: lload 1
      // 40: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: goto 4a
      // 49: bipush 0
      // 4a: ireturn
      // try (8 -> 19): 20 a/Pl
      // try (12 -> 25): 26 a/Pl
   }

   public boolean z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O3.b J
      // 03: ldc2_w 18564261934326
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6752213669719266055
      // 0b: lload 1
      // 0c: invokedynamic i (JJ)I bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/O3.q I
      // 16: iload 3
      // 17: ifeq 45
      // 1a: bipush 73
      // 1c: ldc2_w 8477717271622538930
      // 1f: lload 1
      // 20: lxor
      // 21: invokedynamic a (IJ)I bsm=a/O3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: iand
      // 27: ifeq 48
      // 2a: goto 37
      // 2d: ldc2_w -6752532540132207940
      // 30: lload 1
      // 31: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: bipush 1
      // 38: goto 45
      // 3b: ldc2_w -6752532540132207940
      // 3e: lload 1
      // 3f: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/O3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: goto 49
      // 48: bipush 0
      // 49: ireturn
      // try (8 -> 19): 20 a/Pl
      // try (12 -> 25): 26 a/Pl
   }

   @Generated
   public SI S() {
      return this.L;
   }

   @Generated
   public W5 f() {
      return this.a;
   }

   @Generated
   public double n() {
      return this.s;
   }

   public static void K(String[] var0) {
      e = var0;
   }

   public static String[] G() {
      return e;
   }

   static {
      long var11 = b ^ 18747979934628L;
      a();
      b<"i">(null, 9014226491175155707L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[13];
      int var3 = 0;
      String var4 = "\u0099Ø\u0093\u0019\u0084\u0094\u009d¼â\u0015\u001a3²\u00041å\u0097\u0014W\u0085\f\u0001ù\u009e\u0007\u009bgá\u0098pýP?ÉË\u0010g{Þ\u0007*'¡\u0010ÄDeIºÉ}ã¸idx\u0081\u0005B¬?\u0001×\u0001\u008fò\u001aj\u009c*ë³\u0086b.\rKÙó\rº\u0091ù1Nêo\u0082";
      int var5 = "\u0099Ø\u0093\u0019\u0084\u0094\u009d¼â\u0015\u001a3²\u00041å\u0097\u0014W\u0085\f\u0001ù\u009e\u0007\u009bgá\u0098pýP?ÉË\u0010g{Þ\u0007*'¡\u0010ÄDeIºÉ}ã¸idx\u0081\u0005B¬?\u0001×\u0001\u008fò\u001aj\u009c*ë³\u0086b.\rKÙó\rº\u0091ù1Nêo\u0082"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
            byte[] var10 = var0.doFinal(
               new byte[]{
                  (byte)(var8 >>> 56),
                  (byte)(var8 >>> 48),
                  (byte)(var8 >>> 40),
                  (byte)(var8 >>> 32),
                  (byte)(var8 >>> 24),
                  (byte)(var8 >>> 16),
                  (byte)(var8 >>> 8),
                  (byte)var8
               }
            );
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     d = var6;
                     f = new ConcurrentHashMap();
                     x = a<"a">(14250, var11 ^ 6482532225557642754L);
                     l = a<"a">(32474, var11 ^ 601185250832578429L);
                     k = a<"a">(17659, var11 ^ 3922104806876171601L);
                     c = a<"a">(30332, var11 ^ 8462423207362691034L);
                     I = a<"a">(2764, var11 ^ 6456233485187318639L);
                     O = a<"a">(6552, var11 ^ 4323586480473346104L);
                     W = a<"a">(2235, var11 ^ 4000488753398481183L);
                     X = a<"a">(23660, var11 ^ 4504276840130565581L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "4\u008al0\r*\u0003`\u008f7¾#kÌé\u000b";
                  var5 = "4\u008al0\r*\u0003`\u008f7¾#kÌé\u000b".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29880;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = d[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/O3", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/O3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 50;
         case 1 -> 5;
         case 2 -> 20;
         case 3 -> 28;
         case 4 -> 45;
         case 5 -> 16;
         case 6 -> 23;
         case 7 -> 30;
         case 8 -> 40;
         case 9 -> 54;
         case 10 -> 27;
         case 11 -> 26;
         case 12 -> 57;
         case 13 -> 43;
         case 14 -> 7;
         case 15 -> 18;
         case 16 -> 47;
         case 17 -> 56;
         case 18 -> 44;
         case 19 -> 51;
         case 20 -> 24;
         case 21 -> 25;
         case 22 -> 21;
         case 23 -> 36;
         case 24 -> 1;
         case 25 -> 9;
         case 26 -> 42;
         case 27 -> 63;
         case 28 -> 31;
         case 29 -> 29;
         case 30 -> 39;
         case 31 -> 8;
         case 32 -> 6;
         case 33 -> 46;
         case 34 -> 4;
         case 35 -> 2;
         case 36 -> 58;
         case 37 -> 11;
         case 38 -> 34;
         case 39 -> 22;
         case 40 -> 60;
         case 41 -> 15;
         case 42 -> 10;
         case 43 -> 37;
         case 44 -> 32;
         case 45 -> 14;
         case 46 -> 49;
         case 47 -> 33;
         case 48 -> 38;
         case 49 -> 12;
         case 50 -> 35;
         case 51 -> 13;
         case 52 -> 17;
         case 53 -> 0;
         case 54 -> 41;
         case 55 -> 55;
         case 56 -> 48;
         case 57 -> 59;
         case 58 -> 53;
         case 59 -> 52;
         case 60 -> 62;
         case 61 -> 3;
         case 62 -> 61;
         default -> 19;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "q$9e";
      h[1] = "\u001ctye";
      h[2] = "RkRF";
      h[3] = int.class;
      i[3] = "java/lang/Integer";
      h[4] = void.class;
      i[4] = "java/lang/Void";
      h[5] = "<\u0016+2";
      h[6] = boolean.class;
      i[6] = "java/lang/Boolean";
      h[7] = "n2h\u0019.\u001c\u001b\u0012c\u0016?Sf\np\u00116\u001a\u000e";
      h[8] = "H6\u0003\r\u0015mC9\u0012BtcH2\u0016\u0018";
      h[9] = "QlgP\n Pq#k\\X\u00021a\u0001UePwh\f5a\u000643\u000b\b3@=>k";
      h[10] = "P?#pPCQ\"gK,;\u0007d'q\u001dUS#$zo\u0001D/,)\u0006Q\u0002'sK";
      h[11] = ",\\PJz\u0019sH\u000b]\u0002<\u0015\t\u000bG~\u0010dWLTyp";
      h[12] = "]R/*\u0005h\u0002Ft=}@d\u0007t'\u0001a\u0015Y34\u0006\u0001";
      h[13] = "o\u000b\u0012\u0019|I0\u001fI\u000e\u0004AV^I\u0014x@'\u0000\u000e\u0007\u007f l\u001a\u0007ZfI<\\\u000f\u0005\u0004";
      h[14] = "/u\u0010-t\re{\u000e!J\t\u0014.\u0017:0\u0006*v\u001e16i";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, O3.class.getClassLoader());
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(625956848722184L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(625956848722184L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(625956848722184L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'o' && var8 != 223 && var8 != 'T' && var8 != 226) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'i') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/O3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
