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
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class O6 extends OB {
   private static final float sc = 30.0F;
   private static final float sU = 8.0F;
   private static final float sG = 0.01F;
   private static final vQ sO;
   private static final vQ si;
   private static final vQ sz;
   private static final vQ sn;
   private static final vQ s0;
   private static final MH s3;
   public final MW<@Nullable Ib> ss = new MW<>(this, null, Kw.e);
   private final VT sC = new VT(this);
   private @Nullable f sF;
   private @Nullable Le sK;
   private @Nullable Le sD;
   private @Nullable Le s7;
   private @Nullable Le sL;
   private @Nullable OB sA;
   private float sV;
   private float se;
   private static final long ab = odd.iF(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[7];
   private static final String[] ib = new String[7];

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/O6.ab J
      // 003: ldc2_w 119914987572202
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 22954819913561
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 89143488279538
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 18691909276381
      // 01d: lxor
      // 01e: lstore 11
      // 020: dup2
      // 021: ldc2_w 63679214458484
      // 024: lxor
      // 025: lstore 13
      // 027: pop2
      // 028: ldc2_w -9073126545614131003
      // 02b: lload 5
      // 02d: invokedynamic î (JJ)[I bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aconst_null
      // 033: astore 16
      // 035: astore 15
      // 037: bipush 0
      // 038: istore 17
      // 03a: iload 17
      // 03c: aload 0
      // 03d: invokevirtual a/O6.x ()I
      // 040: if_icmpge 0a0
      // 043: aload 0
      // 044: iload 17
      // 046: invokevirtual a/O6.K (I)La/OB;
      // 049: astore 18
      // 04b: aload 15
      // 04d: ifnonnull 09b
      // 050: aload 18
      // 052: aload 15
      // 054: ifnonnull 0a7
      // 057: goto 065
      // 05a: ldc2_w -9073286250408162496
      // 05d: lload 5
      // 05f: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: fconst_0
      // 066: ldc Infinity
      // 068: fconst_0
      // 069: ldc Infinity
      // 06b: invokevirtual a/OB.r (FFFF)V
      // 06e: aload 18
      // 070: invokevirtual a/OB.k ()La/Pk;
      // 073: fconst_0
      // 074: invokevirtual a/Pk.j (F)V
      // 077: aload 18
      // 079: invokevirtual a/OB.Q ()I
      // 07c: getstatic a/CD.E La/CD;
      // 07f: invokevirtual a/CD.Y ()I
      // 082: iand
      // 083: ifeq 098
      // 086: goto 094
      // 089: ldc2_w -9073286250408162496
      // 08c: lload 5
      // 08e: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: aload 18
      // 096: astore 16
      // 098: iinc 17 1
      // 09b: aload 15
      // 09d: ifnull 03a
      // 0a0: aload 0
      // 0a1: getfield a/O6.ss La/MW;
      // 0a4: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 0a7: checkcast a/Ib
      // 0aa: astore 17
      // 0ac: fconst_0
      // 0ad: fstore 18
      // 0af: aload 0
      // 0b0: lload 13
      // 0b2: bipush 1
      // 0b3: anewarray 146
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bc: bipush 0
      // 0bd: swap
      // 0be: aastore
      // 0bf: invokevirtual a/O6.b ([Ljava/lang/Object;)Z
      // 0c2: dup
      // 0c3: istore 19
      // 0c5: aload 15
      // 0c7: ifnonnull 112
      // 0ca: ifeq 0f3
      // 0cd: goto 0db
      // 0d0: ldc2_w -9073286250408162496
      // 0d3: lload 5
      // 0d5: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: iload 19
      // 0dd: sipush 4508
      // 0e0: ldc2_w 3184415045403443665
      // 0e3: lload 5
      // 0e5: lxor
      // 0e6: invokedynamic j (IJ)I bsm=a/O6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ixor
      // 0ec: istore 20
      // 0ee: aload 15
      // 0f0: ifnull 1fc
      // 0f3: iload 19
      // 0f5: sipush 28808
      // 0f8: ldc2_w 4033637245251576006
      // 0fb: lload 5
      // 0fd: lxor
      // 0fe: invokedynamic j (IJ)I bsm=a/O6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ixor
      // 104: goto 112
      // 107: ldc2_w -9073286250408162496
      // 10a: lload 5
      // 10c: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: istore 20
      // 114: aload 15
      // 116: ifnull 1fc
      // 119: aload 17
      // 11b: aload 15
      // 11d: ifnonnull 141
      // 120: goto 12e
      // 123: ldc2_w -9073286250408162496
      // 126: lload 5
      // 128: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: ifnull 1e8
      // 131: goto 13f
      // 134: ldc2_w -9073286250408162496
      // 137: lload 5
      // 139: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: aload 17
      // 141: bipush 0
      // 142: anewarray 146
      // 145: invokevirtual a/Ib.t ([Ljava/lang/Object;)Z
      // 148: aload 15
      // 14a: ifnonnull 18a
      // 14d: dup
      // 14e: istore 19
      // 150: ifeq 16b
      // 153: iload 19
      // 155: sipush 5471
      // 158: ldc2_w 6198407309738214676
      // 15b: lload 5
      // 15d: lxor
      // 15e: invokedynamic j (IJ)I bsm=a/O6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ixor
      // 164: istore 20
      // 166: aload 15
      // 168: ifnull 1fc
      // 16b: iload 19
      // 16d: sipush 636
      // 170: ldc2_w 6505878845953544758
      // 173: lload 5
      // 175: lxor
      // 176: invokedynamic j (IJ)I bsm=a/O6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ixor
      // 17c: goto 18a
      // 17f: ldc2_w -9073286250408162496
      // 182: lload 5
      // 184: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: istore 20
      // 18c: aload 15
      // 18e: ifnull 1fc
      // 191: aload 0
      // 192: aload 16
      // 194: lload 7
      // 196: bipush 2
      // 197: anewarray 146
      // 19a: dup_x2
      // 19b: dup_x2
      // 19c: pop
      // 19d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a0: bipush 1
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x1
      // 1a4: swap
      // 1a5: bipush 0
      // 1a6: swap
      // 1a7: aastore
      // 1a8: invokevirtual a/O6.m ([Ljava/lang/Object;)F
      // 1ab: goto 1cc
      // 1ae: ldc2_w -9073286250408162496
      // 1b1: lload 5
      // 1b3: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: athrow
      // 1b9: aload 0
      // 1ba: lload 9
      // 1bc: bipush 1
      // 1bd: anewarray 146
      // 1c0: dup_x2
      // 1c1: dup_x2
      // 1c2: pop
      // 1c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c6: bipush 0
      // 1c7: swap
      // 1c8: aastore
      // 1c9: invokevirtual a/O6.l ([Ljava/lang/Object;)F
      // 1cc: fstore 18
      // 1ce: aload 0
      // 1cf: aload 17
      // 1d1: lload 11
      // 1d3: bipush 2
      // 1d4: anewarray 146
      // 1d7: dup_x2
      // 1d8: dup_x2
      // 1d9: pop
      // 1da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1dd: bipush 1
      // 1de: swap
      // 1df: aastore
      // 1e0: dup_x1
      // 1e1: swap
      // 1e2: bipush 0
      // 1e3: swap
      // 1e4: aastore
      // 1e5: invokevirtual a/O6.o ([Ljava/lang/Object;)V
      // 1e8: aload 0
      // 1e9: fload 18
      // 1eb: fload 1
      // 1ec: fload 2
      // 1ed: invokestatic java/lang/Math.clamp (FFF)F
      // 1f0: ldc 30.0
      // 1f2: fload 3
      // 1f3: fload 4
      // 1f5: invokestatic java/lang/Math.clamp (FFF)F
      // 1f8: invokevirtual a/O6.I (FF)V
      // 1fb: return
      // 1fc: iload 20
      // 1fe: iload 19
      // 200: ixor
      // 201: sipush 4508
      // 204: ldc2_w 3184415045403443665
      // 207: lload 5
      // 209: lxor
      // 20a: invokedynamic j (IJ)I bsm=a/O6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: ixor
      // 210: tableswitch 32 0 3 -247 -40 -87 -127
      // 230: aconst_null
      // 231: athrow
      // try (38 -> 43): 44 a/Pl
      // try (40 -> 63): 64 a/Pl
      // try (94 -> 97): 98 a/Pl
      // try (110 -> 119): 120 a/Pl
      // try (125 -> 130): 131 a/Pl
      // try (127 -> 136): 137 a/Pl
      // try (158 -> 167): 168 a/Pl
      // try (173 -> 194): 194 a/Pl
   }

   private float m(Object @Nullable [] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/OB
      // 011: astore 4
      // 013: pop
      // 014: getstatic a/O6.ab J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w -3696637076583023006
      // 01d: lload 2
      // 01e: invokedynamic î (JJ)[I bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: aload 0
      // 024: getfield a/O6.sK La/Le;
      // 027: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 02a: checkcast a/Le
      // 02d: astore 6
      // 02f: aload 0
      // 030: getfield a/O6.sD La/Le;
      // 033: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 036: checkcast a/Le
      // 039: astore 7
      // 03b: astore 5
      // 03d: aload 0
      // 03e: aload 5
      // 040: ifnonnull 101
      // 043: getfield a/O6.sA La/OB;
      // 046: aload 4
      // 048: if_acmpeq 0e5
      // 04b: goto 058
      // 04e: ldc2_w -3696864400141580825
      // 051: lload 2
      // 052: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: aload 4
      // 05a: lconst_0
      // 05b: lload 2
      // 05c: lcmp
      // 05d: ifgt 101
      // 060: aload 5
      // 062: ifnonnull 101
      // 065: goto 072
      // 068: ldc2_w -3696864400141580825
      // 06b: lload 2
      // 06c: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: ifnull 0e5
      // 075: goto 082
      // 078: ldc2_w -3696864400141580825
      // 07b: lload 2
      // 07c: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 7
      // 084: invokevirtual a/Le.D ()F
      // 087: ldc 0.01
      // 089: fcmpg
      // 08a: ifgt 0e5
      // 08d: goto 09a
      // 090: ldc2_w -3696864400141580825
      // 093: lload 2
      // 094: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aload 0
      // 09b: aload 5
      // 09d: ifnonnull 0e0
      // 0a0: goto 0ad
      // 0a3: ldc2_w -3696864400141580825
      // 0a6: lload 2
      // 0a7: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: getfield a/O6.sA La/OB;
      // 0b0: ifnonnull 0df
      // 0b3: goto 0c0
      // 0b6: ldc2_w -3696864400141580825
      // 0b9: lload 2
      // 0ba: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: getfield a/O6.sL La/Le;
      // 0c4: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0c7: checkcast a/Le
      // 0ca: aload 4
      // 0cc: invokevirtual a/OB.P ()F
      // 0cf: invokevirtual a/Le.I (F)V
      // 0d2: goto 0df
      // 0d5: ldc2_w -3696864400141580825
      // 0d8: lload 2
      // 0d9: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: aload 0
      // 0e0: aload 4
      // 0e2: putfield a/O6.sA La/OB;
      // 0e5: aload 0
      // 0e6: lload 2
      // 0e7: lconst_1
      // 0e8: lcmp
      // 0e9: ifle 115
      // 0ec: aload 5
      // 0ee: ifnonnull 115
      // 0f1: getfield a/O6.sA La/OB;
      // 0f4: goto 101
      // 0f7: ldc2_w -3696864400141580825
      // 0fa: lload 2
      // 0fb: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: ifnull 128
      // 104: aload 0
      // 105: getfield a/O6.sA La/OB;
      // 108: goto 115
      // 10b: ldc2_w -3696864400141580825
      // 10e: lload 2
      // 10f: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 4
      // 117: if_acmpne 128
      // 11a: bipush 1
      // 11b: goto 129
      // 11e: ldc2_w -3696864400141580825
      // 121: lload 2
      // 122: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: bipush 0
      // 129: istore 8
      // 12b: aload 6
      // 12d: iload 8
      // 12f: ifeq 140
      // 132: fconst_1
      // 133: goto 141
      // 136: ldc2_w -3696864400141580825
      // 139: lload 2
      // 13a: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: fconst_0
      // 141: iload 8
      // 143: ifeq 156
      // 146: getstatic a/O6.sO La/vQ;
      // 149: goto 159
      // 14c: ldc2_w -3696864400141580825
      // 14f: lload 2
      // 150: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: getstatic a/O6.si La/vQ;
      // 159: invokevirtual a/Le.s (FLa/t;)V
      // 15c: aload 7
      // 15e: iload 8
      // 160: aload 5
      // 162: ifnonnull 19c
      // 165: ifeq 1a3
      // 168: goto 175
      // 16b: ldc2_w -3696864400141580825
      // 16e: lload 2
      // 16f: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: aload 6
      // 177: invokevirtual a/Le.D ()F
      // 17a: aload 5
      // 17c: ifnonnull 1a0
      // 17f: goto 18c
      // 182: ldc2_w -3696864400141580825
      // 185: lload 2
      // 186: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: ldc 0.85
      // 18e: fcmpl
      // 18f: goto 19c
      // 192: ldc2_w -3696864400141580825
      // 195: lload 2
      // 196: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: athrow
      // 19c: iflt 1a3
      // 19f: fconst_1
      // 1a0: goto 1a4
      // 1a3: fconst_0
      // 1a4: getstatic a/O6.sz La/vQ;
      // 1a7: invokevirtual a/Le.s (FLa/t;)V
      // 1aa: aload 0
      // 1ab: getfield a/O6.sA La/OB;
      // 1ae: astore 9
      // 1b0: aload 9
      // 1b2: ifnonnull 1c1
      // 1b5: fconst_0
      // 1b6: freturn
      // 1b7: ldc2_w -3696864400141580825
      // 1ba: lload 2
      // 1bb: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: iload 8
      // 1c3: dup
      // 1c4: istore 11
      // 1c6: aload 5
      // 1c8: ifnonnull 217
      // 1cb: ifne 1fa
      // 1ce: goto 1db
      // 1d1: ldc2_w -3696864400141580825
      // 1d4: lload 2
      // 1d5: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: iload 11
      // 1dd: sipush 14523
      // 1e0: ldc2_w 2639568132076037715
      // 1e3: ldc2_w 4201275341357070305
      // 1e6: lload 2
      // 1e7: lcmp
      // 1e8: iflt 204
      // 1eb: lload 2
      // 1ec: lxor
      // 1ed: invokedynamic j (IJ)I bsm=a/O6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: ixor
      // 1f3: istore 12
      // 1f5: aload 5
      // 1f7: ifnull 2fb
      // 1fa: iload 11
      // 1fc: sipush 10081
      // 1ff: ldc2_w 6919057432171051407
      // 202: lload 2
      // 203: lxor
      // 204: invokedynamic j (IJ)I bsm=a/O6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: ixor
      // 20a: goto 217
      // 20d: ldc2_w -3696864400141580825
      // 210: lload 2
      // 211: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: istore 12
      // 219: aload 5
      // 21b: ifnull 2fb
      // 21e: aload 6
      // 220: invokevirtual a/Le.D ()F
      // 223: ldc 0.01
      // 225: fcmpg
      // 226: aload 5
      // 228: ifnonnull 288
      // 22b: ldc2_w -3994831075572955820
      // 22e: lload 2
      // 22f: lcmp
      // 230: ifge 30e
      // 233: goto 240
      // 236: ldc2_w -3696864400141580825
      // 239: lload 2
      // 23a: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: athrow
      // 240: dup
      // 241: lload 2
      // 242: ldc2_w 45243242657927464
      // 245: lcmp
      // 246: ifge 27a
      // 249: istore 11
      // 24b: ifgt 26b
      // 24e: iload 11
      // 250: sipush 17513
      // 253: lconst_1
      // 254: lload 2
      // 255: lcmp
      // 256: ifgt 30d
      // 259: ldc2_w 67080214229621378
      // 25c: lload 2
      // 25d: lxor
      // 25e: invokedynamic j (IJ)I bsm=a/O6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: ixor
      // 264: istore 12
      // 266: aload 5
      // 268: ifnull 2fb
      // 26b: iload 11
      // 26d: sipush 31001
      // 270: ldc2_w 3006320519178430454
      // 273: lload 2
      // 274: lxor
      // 275: invokedynamic j (IJ)I bsm=a/O6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ixor
      // 27b: goto 288
      // 27e: ldc2_w -3696864400141580825
      // 281: lload 2
      // 282: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: athrow
      // 288: istore 12
      // 28a: ldc2_w -3649197494756500210
      // 28d: lload 2
      // 28e: lcmp
      // 28f: ifge 29c
      // 292: aload 5
      // 294: ifnull 2fb
      // 297: aload 0
      // 298: aconst_null
      // 299: putfield a/O6.sA La/OB;
      // 29c: fconst_0
      // 29d: freturn
      // 29e: ldc2_w -3696864400141580825
      // 2a1: lload 2
      // 2a2: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: athrow
      // 2a8: aload 0
      // 2a9: getfield a/O6.sL La/Le;
      // 2ac: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 2af: checkcast a/Le
      // 2b2: astore 10
      // 2b4: aload 10
      // 2b6: aload 9
      // 2b8: invokevirtual a/OB.P ()F
      // 2bb: getstatic a/O6.s0 La/vQ;
      // 2be: invokevirtual a/Le.s (FLa/t;)V
      // 2c1: aload 0
      // 2c2: aload 10
      // 2c4: invokevirtual a/Le.D ()F
      // 2c7: putfield a/O6.se F
      // 2ca: aload 0
      // 2cb: aload 0
      // 2cc: getfield a/O6.se F
      // 2cf: fneg
      // 2d0: aload 0
      // 2d1: getfield a/O6.se F
      // 2d4: ldc 8.0
      // 2d6: fadd
      // 2d7: aload 6
      // 2d9: invokevirtual a/Le.D ()F
      // 2dc: fmul
      // 2dd: fadd
      // 2de: putfield a/O6.sV F
      // 2e1: aload 0
      // 2e2: getfield a/O6.s7 La/Le;
      // 2e5: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 2e8: checkcast a/Le
      // 2eb: fconst_1
      // 2ec: getstatic a/O6.sn La/vQ;
      // 2ef: invokevirtual a/Le.s (FLa/t;)V
      // 2f2: aload 0
      // 2f3: bipush 0
      // 2f4: anewarray 146
      // 2f7: invokevirtual a/O6.u ([Ljava/lang/Object;)F
      // 2fa: freturn
      // 2fb: iload 12
      // 2fd: iload 11
      // 2ff: ixor
      // 300: sipush 17513
      // 303: ldc2_w 67080214229621378
      // 306: lload 2
      // 307: lxor
      // 308: invokedynamic j (IJ)I bsm=a/O6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: ixor
      // 30e: tableswitch 30 0 3 -119 -102 -240 -102
      // 32c: aconst_null
      // 32d: athrow
      // try (31 -> 37): 38 a/Pl
      // try (34 -> 49): 50 a/Pl
      // try (42 -> 55): 56 a/Pl
      // try (54 -> 65): 66 a/Pl
      // try (60 -> 73): 74 a/Pl
      // try (70 -> 80): 81 a/Pl
      // try (78 -> 92): 93 a/Pl
      // try (100 -> 108): 109 a/Pl
      // try (113 -> 116): 117 a/Pl
      // try (121 -> 125): 125 a/Pl
      // try (131 -> 136): 136 a/Pl
      // try (141 -> 145): 145 a/Pl
      // try (150 -> 156): 157 a/Pl
      // try (155 -> 165): 166 a/Pl
      // try (161 -> 172): 173 a/Pl
      // try (186 -> 190): 190 a/Pl
      // try (197 -> 200): 201 a/Pl
      // try (217 -> 226): 227 a/Pl
      // try (232 -> 240): 245 a/Pl
      // try (268 -> 277): 278 a/Pl
      // try (287 -> 294): 294 a/Pl
   }

   private float u(Object[] var1) {
      float var2 = this.se * Objects.requireNonNull(this.s7).D();
      return Math.max(0.0F, this.sV + (this.se + var2) / 2.0F);
   }

   private float l(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/O6.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 4042453291729816265
      // 15: lload 2
      // 16: invokedynamic î (JJ)[I bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/O6.s7 La/Le;
      // 1f: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 22: checkcast a/Le
      // 25: astore 5
      // 27: astore 4
      // 29: aload 0
      // 2a: getfield a/O6.sD La/Le;
      // 2d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 30: checkcast a/Le
      // 33: aload 4
      // 35: ifnonnull 6a
      // 38: fconst_0
      // 39: getstatic a/O6.sz La/vQ;
      // 3c: invokevirtual a/Le.s (FLa/t;)V
      // 3f: aload 5
      // 41: fconst_0
      // 42: getstatic a/O6.sn La/vQ;
      // 45: invokevirtual a/Le.s (FLa/t;)V
      // 48: aload 0
      // 49: getfield a/O6.sA La/OB;
      // 4c: ifnonnull 68
      // 4f: goto 5c
      // 52: ldc2_w 4042363956882764108
      // 55: lload 2
      // 56: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: fconst_0
      // 5d: freturn
      // 5e: ldc2_w 4042363956882764108
      // 61: lload 2
      // 62: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 5
      // 6a: invokevirtual a/Le.D ()F
      // 6d: aload 4
      // 6f: ifnonnull ba
      // 72: ldc 0.01
      // 74: fcmpg
      // 75: ifgt b2
      // 78: goto 85
      // 7b: ldc2_w 4042363956882764108
      // 7e: lload 2
      // 7f: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: aload 0
      // 86: aconst_null
      // 87: putfield a/O6.sA La/OB;
      // 8a: aload 0
      // 8b: getfield a/O6.sK La/Le;
      // 8e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 91: checkcast a/Le
      // 94: fconst_0
      // 95: invokevirtual a/Le.I (F)V
      // 98: aload 0
      // 99: getfield a/O6.sD La/Le;
      // 9c: fconst_0
      // 9d: invokevirtual a/Le.I (F)V
      // a0: aload 5
      // a2: fconst_1
      // a3: invokevirtual a/Le.I (F)V
      // a6: fconst_0
      // a7: freturn
      // a8: ldc2_w 4042363956882764108
      // ab: lload 2
      // ac: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: aload 0
      // b3: bipush 0
      // b4: anewarray 146
      // b7: invokevirtual a/O6.u ([Ljava/lang/Object;)F
      // ba: freturn
      // try (21 -> 37): 38 a/Pl
      // try (27 -> 44): 44 a/Pl
      // try (49 -> 55): 56 a/Pl
      // try (52 -> 78): 78 a/Pl
   }

   private void o(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/Ib
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/O6.ab J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 117737216632592
      // 01e: lxor
      // 01f: lstore 5
      // 021: dup2
      // 022: ldc2_w 106124334159710
      // 025: lxor
      // 026: lstore 7
      // 028: pop2
      // 029: aload 0
      // 02a: getfield a/O6.sA La/OB;
      // 02d: astore 10
      // 02f: ldc2_w 1816900953740487654
      // 032: lload 3
      // 033: invokedynamic î (JJ)[I bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: aload 0
      // 039: getfield a/O6.sK La/Le;
      // 03c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 03f: checkcast a/Le
      // 042: invokevirtual a/Le.D ()F
      // 045: fstore 11
      // 047: aload 0
      // 048: getfield a/O6.s7 La/Le;
      // 04b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04e: checkcast a/Le
      // 051: invokevirtual a/Le.D ()F
      // 054: fstore 12
      // 056: astore 9
      // 058: aload 0
      // 059: getfield a/O6.se F
      // 05c: fload 12
      // 05e: fmul
      // 05f: fstore 13
      // 061: aload 9
      // 063: ldc 30.0
      // 065: fload 12
      // 067: fmul
      // 068: fstore 14
      // 06a: aload 0
      // 06b: getfield a/O6.sV F
      // 06e: aload 0
      // 06f: getfield a/O6.se F
      // 072: fload 13
      // 074: fsub
      // 075: fconst_2
      // 076: fdiv
      // 077: fadd
      // 078: fstore 15
      // 07a: ldc 30.0
      // 07c: fload 14
      // 07e: fsub
      // 07f: fconst_2
      // 080: fdiv
      // 081: fstore 16
      // 083: ifnonnull 113
      // 086: aload 10
      // 088: ifnull 0f3
      // 08b: goto 098
      // 08e: ldc2_w 1816670881669828707
      // 091: lload 3
      // 092: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: fload 11
      // 09a: ldc2_w 6630617284115423418
      // 09d: lload 3
      // 09e: lcmp
      // 09f: iflt 0d6
      // 0a2: aload 9
      // 0a4: ifnonnull 0d6
      // 0a7: goto 0b4
      // 0aa: ldc2_w 1816670881669828707
      // 0ad: lload 3
      // 0ae: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: ldc 0.01
      // 0b6: fcmpg
      // 0b7: ifle 0f3
      // 0ba: goto 0c7
      // 0bd: ldc2_w 1816670881669828707
      // 0c0: lload 3
      // 0c1: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: fload 13
      // 0c9: goto 0d6
      // 0cc: ldc2_w 1816670881669828707
      // 0cf: lload 3
      // 0d0: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: aload 9
      // 0d8: ifnonnull 16d
      // 0db: fconst_1
      // 0dc: lconst_1
      // 0dd: lload 3
      // 0de: lcmp
      // 0df: ifgt 16a
      // 0e2: fcmpg
      // 0e3: ifge 114
      // 0e6: goto 0f3
      // 0e9: ldc2_w 1816670881669828707
      // 0ec: lload 3
      // 0ed: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 2
      // 0f4: lload 7
      // 0f6: bipush 1
      // 0f7: anewarray 146
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: invokevirtual a/Ib.y ([Ljava/lang/Object;)V
      // 106: goto 113
      // 109: ldc2_w 1816670881669828707
      // 10c: lload 3
      // 10d: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: return
      // 114: aload 10
      // 116: aload 0
      // 117: getfield a/O6.se F
      // 11a: aload 0
      // 11b: getfield a/O6.se F
      // 11e: ldc 30.0
      // 120: ldc 30.0
      // 122: invokevirtual a/OB.r (FFFF)V
      // 125: aload 0
      // 126: aload 10
      // 128: aload 0
      // 129: getfield a/O6.sV F
      // 12c: fconst_0
      // 12d: invokevirtual a/O6.I (La/OB;FF)V
      // 130: aload 10
      // 132: invokevirtual a/OB.k ()La/Pk;
      // 135: fload 12
      // 137: invokevirtual a/Pk.u (F)V
      // 13a: aload 10
      // 13c: invokevirtual a/OB.k ()La/Pk;
      // 13f: fload 12
      // 141: invokevirtual a/Pk.G (F)V
      // 144: aload 10
      // 146: invokevirtual a/OB.k ()La/Pk;
      // 149: aload 0
      // 14a: getfield a/O6.sD La/Le;
      // 14d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 150: checkcast a/Le
      // 153: invokevirtual a/Le.D ()F
      // 156: fconst_0
      // 157: fconst_1
      // 158: invokestatic java/lang/Math.clamp (FFF)F
      // 15b: invokevirtual a/Pk.j (F)V
      // 15e: ldc_w 15.0
      // 161: fload 13
      // 163: fload 14
      // 165: invokestatic java/lang/Math.min (FF)F
      // 168: fconst_2
      // 169: fdiv
      // 16a: invokestatic java/lang/Math.min (FF)F
      // 16d: fstore 17
      // 16f: aload 2
      // 170: fload 15
      // 172: fload 16
      // 174: fload 13
      // 176: fload 14
      // 178: lload 5
      // 17a: fload 17
      // 17c: ldc_w 7.0
      // 17f: fconst_0
      // 180: fconst_1
      // 181: fload 15
      // 183: invokestatic java/lang/Math.abs (F)F
      // 186: ldc 8.0
      // 188: fdiv
      // 189: fsub
      // 18a: invokestatic java/lang/Math.max (FF)F
      // 18d: fmul
      // 18e: bipush 7
      // 190: anewarray 146
      // 193: dup_x1
      // 194: swap
      // 195: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 198: bipush 6
      // 19a: swap
      // 19b: aastore
      // 19c: dup_x1
      // 19d: swap
      // 19e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a1: bipush 5
      // 1a2: swap
      // 1a3: aastore
      // 1a4: dup_x2
      // 1a5: dup_x2
      // 1a6: pop
      // 1a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1aa: bipush 4
      // 1ab: swap
      // 1ac: aastore
      // 1ad: dup_x1
      // 1ae: swap
      // 1af: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1b2: bipush 3
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x1
      // 1b6: swap
      // 1b7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ba: bipush 2
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x1
      // 1be: swap
      // 1bf: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c2: bipush 1
      // 1c3: swap
      // 1c4: aastore
      // 1c5: dup_x1
      // 1c6: swap
      // 1c7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ca: bipush 0
      // 1cb: swap
      // 1cc: aastore
      // 1cd: invokevirtual a/Ib.z ([Ljava/lang/Object;)V
      // 1d0: return
      // try (72 -> 75): 76 a/Pl
      // try (73 -> 87): 88 a/Pl
      // try (80 -> 95): 96 a/Pl
      // try (92 -> 101): 102 a/Pl
      // try (106 -> 115): 116 a/Pl
      // try (108 -> 132): 133 a/Pl
   }

   private boolean b(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/O6.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -2477044524645552305
      // 15: lload 2
      // 16: invokedynamic î (JJ)[I bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: invokevirtual a/O6.q ()La/f;
      // 1f: astore 5
      // 21: astore 4
      // 23: aload 5
      // 25: aload 4
      // 27: ifnonnull 3c
      // 2a: ifnull 5a
      // 2d: goto 3a
      // 30: ldc2_w -2477203679421131574
      // 33: lload 2
      // 34: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 5
      // 3c: aload 4
      // 3e: lconst_1
      // 3f: lload 2
      // 40: lcmp
      // 41: ifge 6c
      // 44: ifnonnull 6a
      // 47: invokevirtual a/f.E ()Z
      // 4a: ifeq 66
      // 4d: goto 5a
      // 50: ldc2_w -2477203679421131574
      // 53: lload 2
      // 54: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: bipush 0
      // 5b: ireturn
      // 5c: ldc2_w -2477203679421131574
      // 5f: lload 2
      // 60: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 0
      // 67: getfield a/O6.sF La/f;
      // 6a: aload 4
      // 6c: ifnonnull ef
      // 6f: aload 5
      // 71: if_acmpeq ed
      // 74: goto 81
      // 77: ldc2_w -2477203679421131574
      // 7a: lload 2
      // 7b: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 0
      // 82: aload 5
      // 84: invokevirtual a/f.p ()La/A1;
      // 87: fconst_0
      // 88: getstatic a/MH.D La/MH;
      // 8b: aload 5
      // 8d: invokevirtual a/f.L ()La/vZ;
      // 90: invokestatic a/Le.T (La/A1;FLa/MH;La/vZ;)La/Le;
      // 93: putfield a/O6.sK La/Le;
      // 96: aload 0
      // 97: aload 5
      // 99: invokevirtual a/f.p ()La/A1;
      // 9c: fconst_0
      // 9d: getstatic a/MH.D La/MH;
      // a0: aload 5
      // a2: invokevirtual a/f.L ()La/vZ;
      // a5: invokestatic a/Le.T (La/A1;FLa/MH;La/vZ;)La/Le;
      // a8: putfield a/O6.sD La/Le;
      // ab: aload 0
      // ac: aload 5
      // ae: invokevirtual a/f.p ()La/A1;
      // b1: fconst_1
      // b2: getstatic a/MH.D La/MH;
      // b5: aload 5
      // b7: invokevirtual a/f.L ()La/vZ;
      // ba: invokestatic a/Le.T (La/A1;FLa/MH;La/vZ;)La/Le;
      // bd: putfield a/O6.s7 La/Le;
      // c0: aload 0
      // c1: aload 5
      // c3: invokevirtual a/f.p ()La/A1;
      // c6: fconst_0
      // c7: getstatic a/O6.s3 La/MH;
      // ca: aload 5
      // cc: invokevirtual a/f.L ()La/vZ;
      // cf: invokestatic a/Le.T (La/A1;FLa/MH;La/vZ;)La/Le;
      // d2: putfield a/O6.sL La/Le;
      // d5: aload 0
      // d6: aconst_null
      // d7: putfield a/O6.sA La/OB;
      // da: aload 0
      // db: aload 5
      // dd: putfield a/O6.sF La/f;
      // e0: goto ed
      // e3: ldc2_w -2477203679421131574
      // e6: lload 2
      // e7: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/O6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ec: athrow
      // ed: aload 5
      // ef: aload 0
      // f0: getfield a/O6.sC La/VT;
      // f3: invokevirtual a/f.F (La/Vb;)V
      // f6: bipush 1
      // f7: ireturn
      // try (19 -> 23): 24 a/Pl
      // try (29 -> 37): 38 a/Pl
      // try (35 -> 44): 44 a/Pl
      // try (50 -> 54): 55 a/Pl
      // try (52 -> 101): 102 a/Pl
   }

   static {
      long var22 = ab ^ 107045179053674L;
      c();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[8];
      int var14 = 0;
      String var15 = "i&yÐÌl#Q\u00ad\b_ôÆ\u0012Þ\u0014³íô^\u001dph\u0096üPóÆØ\u0017S\u009cYxZÿÍ\u0018ê@\u0089<JØT\u0010|B";
      int var16 = "i&yÐÌl#Q\u00ad\b_ôÆ\u0012Þ\u0014³íô^\u001dph\u0096üPóÆØ\u0017S\u009cYxZÿÍ\u0018ê@\u0089<JØT\u0010|B".length();
      byte var13 = 0;

      label51:
      while (true) {
         int var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var26 = var17;
         var10001 = var14++;
         long var34 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var39 = -1;

         while (true) {
            long var19 = var34;
            byte[] var21 = var11.doFinal(
               new byte[]{
                  (byte)(var19 >>> 56),
                  (byte)(var19 >>> 48),
                  (byte)(var19 >>> 40),
                  (byte)(var19 >>> 32),
                  (byte)(var19 >>> 24),
                  (byte)(var19 >>> 16),
                  (byte)(var19 >>> 8),
                  (byte)var19
               }
            );
            long var44 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var39) {
               case 0:
                  var26[var10001] = var44;
                  if (var13 >= var16) {
                     bb = var17;
                     db = new ConcurrentHashMap();
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var22 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[5];
                     int var4 = 0;
                     String var5 = "\" \nËº7JÉ>F\u007fpª\u0011\u0097iv¡=\u0088Öò\u0005²";
                     int var6 = "\" \nËº7JÉ>F\u007fpª\u0011\u0097iv¡=\u0088Öò\u0005²".length();
                     byte var3 = 0;

                     label35:
                     while (true) {
                        int var31 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var31, var3).getBytes("ISO-8859-1");
                        long[] var28 = var0;
                        var31 = var4++;
                        long var37 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var42 = -1;

                        while (true) {
                           long var8 = var37;
                           byte[] var10 = var1.doFinal(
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
                           var44 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var42) {
                              case 0:
                                 var28[var31] = var44;
                                 if (var3 >= var6) {
                                    sO = vQ.Q(var0[2], Lx.Q);
                                    si = vQ.Q(var0[3], Lx.z);
                                    sz = vQ.Q(var0[1], Lx.w);
                                    sn = vQ.Q(var0[0], Lx.w);
                                    s0 = vQ.Q(var0[4], Lx.F);
                                    s3 = MH.c(0.5, 2.0, 20000.0);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var31] = var44;
                                 if (var3 < var6) {
                                    continue label35;
                                 }

                                 var5 = "\u0004oÑP\u009e´\u00842\u0087ÿô\u00108F¢+";
                                 var6 = "\u0004oÑP\u009e´\u00842\u0087ÿô\u00108F¢+".length();
                                 var3 = 0;
                           }

                           byte var33 = var3;
                           var3 += 8;
                           var7 = var5.substring(var33, var3).getBytes("ISO-8859-1");
                           var28 = var0;
                           var31 = var4++;
                           var37 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var42 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var26[var10001] = var44;
                  if (var13 < var16) {
                     continue label51;
                  }

                  var15 = "\\\u0092,ýÈ\u0098\u009f3\u009dóMj\u0016ð è";
                  var16 = "\\\u0092,ýÈ\u0098\u009f3\u009dóMj\u0016ð è".length();
                  var13 = 0;
            }

            byte var30 = var13;
            var13 += 8;
            var18 = var15.substring(var30, var13).getBytes("ISO-8859-1");
            var26 = var17;
            var10001 = var14++;
            var34 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var39 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4696;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = db.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])eb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/O6", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = db.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/O6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ib[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 47;
         case 1 -> 35;
         case 2 -> 56;
         case 3 -> 41;
         case 4 -> 48;
         case 5 -> 39;
         case 6 -> 5;
         case 7 -> 53;
         case 8 -> 0;
         case 9 -> 10;
         case 10 -> 63;
         case 11 -> 1;
         case 12 -> 22;
         case 13 -> 21;
         case 14 -> 57;
         case 15 -> 52;
         case 16 -> 17;
         case 17 -> 30;
         case 18 -> 28;
         case 19 -> 8;
         case 20 -> 12;
         case 21 -> 13;
         case 22 -> 37;
         case 23 -> 27;
         case 24 -> 6;
         case 25 -> 2;
         case 26 -> 59;
         case 27 -> 54;
         case 28 -> 42;
         case 29 -> 24;
         case 30 -> 60;
         case 31 -> 46;
         case 32 -> 19;
         case 33 -> 49;
         case 34 -> 51;
         case 35 -> 26;
         case 36 -> 44;
         case 37 -> 25;
         case 38 -> 32;
         case 39 -> 15;
         case 40 -> 3;
         case 41 -> 62;
         case 42 -> 9;
         case 43 -> 36;
         case 44 -> 33;
         case 45 -> 20;
         case 46 -> 23;
         case 47 -> 45;
         case 48 -> 43;
         case 49 -> 38;
         case 50 -> 11;
         case 51 -> 16;
         case 52 -> 40;
         case 53 -> 55;
         case 54 -> 4;
         case 55 -> 61;
         case 56 -> 31;
         case 57 -> 14;
         case 58 -> 58;
         case 59 -> 18;
         case 60 -> 34;
         case 61 -> 29;
         case 62 -> 7;
         default -> 50;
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

      ib[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      gb[0] = "A]*/";
      gb[1] = "\u000b\"V1";
      gb[2] = "6AErI";
      gb[3] = "\u0012}";
      gb[4] = "n\u0007,~\u0006Ne\b=1g@n\u00039k";
      gb[5] = "i8g\u00179{9weimFsxw\r|\"?*miux\u007f\"r\r9*eF";
      gb[6] = ">\u001b\u000e\u0010\u000bJaG\n\u00051S\u0004\u0018R\u001dUU8XS\u0010\u0000-";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, O6.class.getClassLoader());
            gb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(339541826018999L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(339541826018999L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(339541826018999L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 's' && var8 != 'Z' && var8 != 'K' && var8 != 'x') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/O6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
