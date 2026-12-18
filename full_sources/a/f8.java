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
import org.jspecify.annotations.Nullable;

public class f8 {
   private static final double i = 160.0;
   private static final double u = 118.0;
   private static final double p = 0.01;
   private static final int B;
   private static final double l = 0.12;
   private static final double Y = 1.0E-4;
   private static final double W = 1.0E-6;
   private final pL f;
   private final boolean[][] Q;
   private boolean C;
   private final pL[] e;
   private final pL[] K;
   private final pL[][] P;
   private final Cx[] A;
   private final double[] q;
   private static final long a = odd.pm(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] g = new Object[81];
   private static final String[] h = new String[81];

   private f8(byte var1, long var2, pL var4) {
      long var5 = ((long)var1 << 56 | var2 << 8 >>> 8) ^ a;
      super();
      this.Q = new boolean[b<"¥">(1975483389022267956L, var5).length][b<"¥">(1975429863772183191L, var5).length];
      this.e = new pL[b<"¥">(1975429863772183191L, var5).length];
      this.K = new pL[b<"¥">(1975429863772183191L, var5).length];
      this.P = new pL[b<"¥">(1975429863772183191L, var5).length][];
      this.A = new Cx[b<"¥">(1975429863772183191L, var5).length];
      this.q = new double[b<"¥">(1975429863772183191L, var5).length];
      this.f = var4;
   }

   public static @Nullable f8 V(m_ param0, LI param1, double param2, double param4, double param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/f8.a J
      // 003: ldc2_w 26129263001009
      // 006: lxor
      // 007: lstore 8
      // 009: lload 8
      // 00b: dup2
      // 00c: ldc2_w 122359568334626
      // 00f: lxor
      // 010: lstore 10
      // 012: dup2
      // 013: ldc2_w 52146247278693
      // 016: lxor
      // 017: lstore 12
      // 019: dup2
      // 01a: ldc2_w 75139293889588
      // 01d: lxor
      // 01e: lstore 14
      // 020: dup2
      // 021: ldc2_w 24840492438416
      // 024: lxor
      // 025: lstore 16
      // 027: dup2
      // 028: ldc2_w 22804674450299
      // 02b: lxor
      // 02c: lstore 18
      // 02e: dup2
      // 02f: ldc2_w 19734277998444
      // 032: lxor
      // 033: lstore 20
      // 035: dup2
      // 036: ldc2_w 65418332563155
      // 039: lxor
      // 03a: dup2
      // 03b: bipush 56
      // 03d: lushr
      // 03e: l2i
      // 03f: istore 22
      // 041: dup2
      // 042: bipush 8
      // 044: lshl
      // 045: bipush 8
      // 047: lushr
      // 048: lstore 23
      // 04a: pop2
      // 04b: dup2
      // 04c: ldc2_w 70211074829032
      // 04f: lxor
      // 050: lstore 25
      // 052: pop2
      // 053: ldc2_w 2718997027503741468
      // 056: lload 8
      // 058: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: aload 0
      // 05e: ldc2_w 2718237588425465034
      // 061: lload 8
      // 063: invokedynamic ä (Ljava/lang/Object;JJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: astore 28
      // 06a: aload 1
      // 06b: aload 28
      // 06d: ldc2_w 2713380130420478101
      // 070: lload 8
      // 072: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: aload 28
      // 079: ldc2_w 2718045344151822182
      // 07c: lload 8
      // 07e: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: aload 28
      // 085: ldc2_w 2711442119365707920
      // 088: lload 8
      // 08a: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: lload 18
      // 091: dup2_x2
      // 092: pop2
      // 093: dload 2
      // 094: dload 4
      // 096: bipush 7
      // 098: anewarray 4
      // 09b: dup_x2
      // 09c: dup_x2
      // 09d: pop
      // 09e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a1: bipush 6
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x2
      // 0a6: dup_x2
      // 0a7: pop
      // 0a8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ab: bipush 5
      // 0ac: swap
      // 0ad: aastore
      // 0ae: dup_x2
      // 0af: dup_x2
      // 0b0: pop
      // 0b1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b4: bipush 4
      // 0b5: swap
      // 0b6: aastore
      // 0b7: dup_x2
      // 0b8: dup_x2
      // 0b9: pop
      // 0ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bd: bipush 3
      // 0be: swap
      // 0bf: aastore
      // 0c0: dup_x2
      // 0c1: dup_x2
      // 0c2: pop
      // 0c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c6: bipush 2
      // 0c7: swap
      // 0c8: aastore
      // 0c9: dup_x2
      // 0ca: dup_x2
      // 0cb: pop
      // 0cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0cf: bipush 1
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: bipush 0
      // 0d5: swap
      // 0d6: aastore
      // 0d7: ldc2_w 2712211394445363497
      // 0da: lload 8
      // 0dc: invokedynamic ¥ (Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: astore 29
      // 0e3: astore 27
      // 0e5: aload 29
      // 0e7: ifnonnull 0f7
      // 0ea: aconst_null
      // 0eb: areturn
      // 0ec: ldc2_w 2712419357012729238
      // 0ef: lload 8
      // 0f1: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 1
      // 0f8: lload 12
      // 0fa: aload 28
      // 0fc: aload 29
      // 0fe: dload 2
      // 0ff: dload 4
      // 101: bipush 6
      // 103: anewarray 4
      // 106: dup_x2
      // 107: dup_x2
      // 108: pop
      // 109: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10c: bipush 5
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x2
      // 110: dup_x2
      // 111: pop
      // 112: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 115: bipush 4
      // 116: swap
      // 117: aastore
      // 118: dup_x1
      // 119: swap
      // 11a: bipush 3
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x1
      // 11e: swap
      // 11f: bipush 2
      // 120: swap
      // 121: aastore
      // 122: dup_x2
      // 123: dup_x2
      // 124: pop
      // 125: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 128: bipush 1
      // 129: swap
      // 12a: aastore
      // 12b: dup_x1
      // 12c: swap
      // 12d: bipush 0
      // 12e: swap
      // 12f: aastore
      // 130: ldc2_w 2713296765058866708
      // 133: lload 8
      // 135: invokedynamic ¥ (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: dstore 30
      // 13c: dload 30
      // 13e: aload 27
      // 140: ifnull 16c
      // 143: dconst_0
      // 144: dcmpg
      // 145: ifgt 163
      // 148: goto 156
      // 14b: ldc2_w 2712419357012729238
      // 14e: lload 8
      // 150: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aconst_null
      // 157: areturn
      // 158: ldc2_w 2712419357012729238
      // 15b: lload 8
      // 15d: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: ldc2_w 160.0
      // 166: dload 6
      // 168: dmul
      // 169: dload 30
      // 16b: dmul
      // 16c: dstore 32
      // 16e: ldc2_w 118.0
      // 171: dload 6
      // 173: dmul
      // 174: dload 30
      // 176: dmul
      // 177: dstore 34
      // 179: aload 29
      // 17b: lload 10
      // 17d: dload 2
      // 17e: dload 4
      // 180: bipush 4
      // 181: anewarray 4
      // 184: dup_x2
      // 185: dup_x2
      // 186: pop
      // 187: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 18a: bipush 3
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x2
      // 18e: dup_x2
      // 18f: pop
      // 190: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 193: bipush 2
      // 194: swap
      // 195: aastore
      // 196: dup_x2
      // 197: dup_x2
      // 198: pop
      // 199: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19c: bipush 1
      // 19d: swap
      // 19e: aastore
      // 19f: dup_x1
      // 1a0: swap
      // 1a1: bipush 0
      // 1a2: swap
      // 1a3: aastore
      // 1a4: ldc2_w 2711612948184564900
      // 1a7: lload 8
      // 1a9: invokedynamic ¥ (Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: astore 36
      // 1b0: aload 29
      // 1b2: aload 36
      // 1b4: ldc2_w 2718731952213810989
      // 1b7: lload 8
      // 1b9: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: astore 37
      // 1c0: new a/f8
      // 1c3: dup
      // 1c4: iload 22
      // 1c6: i2b
      // 1c7: lload 23
      // 1c9: aload 37
      // 1cb: invokespecial a/f8.<init> (BJLa/pL;)V
      // 1ce: astore 38
      // 1d0: aload 38
      // 1d2: aload 0
      // 1d3: ldc2_w 2712649106985761972
      // 1d6: lload 8
      // 1d8: invokedynamic b (JJ)La/G2; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: aconst_null
      // 1de: ldc2_w 2718171232391756556
      // 1e1: lload 8
      // 1e3: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: putfield a/f8.C Z
      // 1eb: ldc2_w 2712037540071757053
      // 1ee: lload 8
      // 1f0: invokedynamic ¥ (JJ)[La/G2; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: astore 39
      // 1f7: aload 39
      // 1f9: arraylength
      // 1fa: istore 40
      // 1fc: bipush 0
      // 1fd: istore 41
      // 1ff: iload 41
      // 201: iload 40
      // 203: if_icmpge 277
      // 206: aload 39
      // 208: iload 41
      // 20a: aaload
      // 20b: astore 42
      // 20d: ldc2_w 2712124187573347422
      // 210: lload 8
      // 212: invokedynamic ¥ (JJ)[La/x; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: aload 27
      // 219: ifnull 281
      // 21c: astore 43
      // 21e: aload 43
      // 220: arraylength
      // 221: istore 44
      // 223: bipush 0
      // 224: istore 45
      // 226: iload 45
      // 228: iload 44
      // 22a: if_icmpge 26f
      // 22d: aload 43
      // 22f: iload 45
      // 231: aaload
      // 232: astore 46
      // 234: aload 27
      // 236: ifnull 272
      // 239: aload 38
      // 23b: getfield a/f8.Q [[Z
      // 23e: aload 42
      // 240: invokevirtual a/G2.ordinal ()I
      // 243: aaload
      // 244: aload 46
      // 246: invokevirtual a/x.ordinal ()I
      // 249: aload 0
      // 24a: aload 42
      // 24c: aload 46
      // 24e: ldc2_w 2718171232391756556
      // 251: lload 8
      // 253: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: bastore
      // 259: aload 27
      // 25b: iinc 45 1
      // 25e: ifnonnull 226
      // 261: goto 26f
      // 264: ldc2_w 2712419357012729238
      // 267: lload 8
      // 269: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: athrow
      // 26f: iinc 41 1
      // 272: aload 27
      // 274: ifnonnull 1ff
      // 277: ldc2_w 2712124187573347422
      // 27a: lload 8
      // 27c: invokedynamic ¥ (JJ)[La/x; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: astore 39
      // 283: aload 39
      // 285: arraylength
      // 286: istore 40
      // 288: bipush 0
      // 289: istore 41
      // 28b: iload 41
      // 28d: iload 40
      // 28f: if_icmpge 3d1
      // 292: aload 39
      // 294: iload 41
      // 296: aaload
      // 297: astore 42
      // 299: aload 42
      // 29b: ldc2_w 2711984498455210168
      // 29e: lload 8
      // 2a0: invokedynamic ä (Ljava/lang/Object;JJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: dload 32
      // 2a7: aload 0
      // 2a8: aload 42
      // 2aa: ldc2_w 2711283544701299058
      // 2ad: lload 8
      // 2af: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: f2d
      // 2b5: dmul
      // 2b6: ldc2_w 2712305837607532134
      // 2b9: lload 8
      // 2bb: invokedynamic ä (Ljava/lang/Object;DJJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: aload 28
      // 2c2: ldc2_w 2711866149929909148
      // 2c5: lload 8
      // 2c7: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: astore 43
      // 2ce: aload 1
      // 2cf: aload 43
      // 2d1: ldc2_w 2713380130420478101
      // 2d4: lload 8
      // 2d6: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: aload 43
      // 2dd: ldc2_w 2718045344151822182
      // 2e0: lload 8
      // 2e2: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: aload 43
      // 2e9: ldc2_w 2711442119365707920
      // 2ec: lload 8
      // 2ee: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: lload 18
      // 2f5: dup2_x2
      // 2f6: pop2
      // 2f7: dload 2
      // 2f8: dload 4
      // 2fa: bipush 7
      // 2fc: anewarray 4
      // 2ff: dup_x2
      // 300: dup_x2
      // 301: pop
      // 302: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 305: bipush 6
      // 307: swap
      // 308: aastore
      // 309: dup_x2
      // 30a: dup_x2
      // 30b: pop
      // 30c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30f: bipush 5
      // 310: swap
      // 311: aastore
      // 312: dup_x2
      // 313: dup_x2
      // 314: pop
      // 315: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 318: bipush 4
      // 319: swap
      // 31a: aastore
      // 31b: dup_x2
      // 31c: dup_x2
      // 31d: pop
      // 31e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 321: bipush 3
      // 322: swap
      // 323: aastore
      // 324: dup_x2
      // 325: dup_x2
      // 326: pop
      // 327: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 32a: bipush 2
      // 32b: swap
      // 32c: aastore
      // 32d: dup_x2
      // 32e: dup_x2
      // 32f: pop
      // 330: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 333: bipush 1
      // 334: swap
      // 335: aastore
      // 336: dup_x1
      // 337: swap
      // 338: bipush 0
      // 339: swap
      // 33a: aastore
      // 33b: ldc2_w 2712211394445363497
      // 33e: lload 8
      // 340: invokedynamic ¥ (Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: lload 16
      // 347: dup2_x1
      // 348: pop2
      // 349: aload 36
      // 34b: bipush 3
      // 34c: anewarray 4
      // 34f: dup_x1
      // 350: swap
      // 351: bipush 2
      // 352: swap
      // 353: aastore
      // 354: dup_x1
      // 355: swap
      // 356: bipush 1
      // 357: swap
      // 358: aastore
      // 359: dup_x2
      // 35a: dup_x2
      // 35b: pop
      // 35c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35f: bipush 0
      // 360: swap
      // 361: aastore
      // 362: ldc2_w 2717937063455295074
      // 365: lload 8
      // 367: invokedynamic ¥ (Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: astore 44
      // 36e: aload 38
      // 370: getfield a/f8.e [La/pL;
      // 373: aload 42
      // 375: invokevirtual a/x.ordinal ()I
      // 378: aload 44
      // 37a: aload 27
      // 37c: ifnull 3ba
      // 37f: aastore
      // 380: aload 38
      // 382: getfield a/f8.K [La/pL;
      // 385: aload 42
      // 387: invokevirtual a/x.ordinal ()I
      // 38a: aload 44
      // 38c: ifnonnull 3ac
      // 38f: goto 39d
      // 392: ldc2_w 2712419357012729238
      // 395: lload 8
      // 397: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: athrow
      // 39d: aconst_null
      // 39e: goto 3c8
      // 3a1: ldc2_w 2712419357012729238
      // 3a4: lload 8
      // 3a6: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: athrow
      // 3ac: aload 44
      // 3ae: aload 37
      // 3b0: ldc2_w 2718625425608883079
      // 3b3: lload 8
      // 3b5: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: dconst_1
      // 3bb: dload 32
      // 3bd: ddiv
      // 3be: ldc2_w 2711734888851180369
      // 3c1: lload 8
      // 3c3: invokedynamic ä (Ljava/lang/Object;DJJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: aastore
      // 3c9: aload 27
      // 3cb: iinc 41 1
      // 3ce: ifnonnull 28b
      // 3d1: ldc2_w 2712778343601928259
      // 3d4: lload 8
      // 3d6: invokedynamic b (JJ)La/s1; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: astore 39
      // 3dd: ldc2_w 2712124187573347422
      // 3e0: lload 8
      // 3e2: invokedynamic ¥ (JJ)[La/x; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: astore 40
      // 3e9: aload 40
      // 3eb: arraylength
      // 3ec: istore 41
      // 3ee: bipush 0
      // 3ef: istore 42
      // 3f1: iload 42
      // 3f3: iload 41
      // 3f5: if_icmpge 5a9
      // 3f8: aload 40
      // 3fa: iload 42
      // 3fc: aaload
      // 3fd: astore 43
      // 3ff: aload 39
      // 401: aload 43
      // 403: ldc2_w 2712544889786972272
      // 406: lload 8
      // 408: invokedynamic ä (Ljava/lang/Object;JJ)La/x; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: ldc2_w 2711984498455210168
      // 410: lload 8
      // 412: invokedynamic ä (Ljava/lang/Object;JJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: ldc2_w 2718083720575145793
      // 41a: lload 8
      // 41c: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: astore 44
      // 423: aload 39
      // 425: aload 43
      // 427: ldc2_w 2712544889786972272
      // 42a: lload 8
      // 42c: invokedynamic ä (Ljava/lang/Object;JJ)La/x; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: ldc2_w 2712544889786972272
      // 434: lload 8
      // 436: invokedynamic ä (Ljava/lang/Object;JJ)La/x; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43b: ldc2_w 2711984498455210168
      // 43e: lload 8
      // 440: invokedynamic ä (Ljava/lang/Object;JJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 445: ldc2_w 2718083720575145793
      // 448: lload 8
      // 44a: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44f: astore 45
      // 451: aload 1
      // 452: aload 28
      // 454: aload 44
      // 456: aload 45
      // 458: dload 34
      // 45a: dload 2
      // 45b: dload 4
      // 45d: lload 14
      // 45f: aload 36
      // 461: bipush 9
      // 463: anewarray 4
      // 466: dup_x1
      // 467: swap
      // 468: bipush 8
      // 46a: swap
      // 46b: aastore
      // 46c: dup_x2
      // 46d: dup_x2
      // 46e: pop
      // 46f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 472: bipush 7
      // 474: swap
      // 475: aastore
      // 476: dup_x2
      // 477: dup_x2
      // 478: pop
      // 479: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 47c: bipush 6
      // 47e: swap
      // 47f: aastore
      // 480: dup_x2
      // 481: dup_x2
      // 482: pop
      // 483: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 486: bipush 5
      // 487: swap
      // 488: aastore
      // 489: dup_x2
      // 48a: dup_x2
      // 48b: pop
      // 48c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 48f: bipush 4
      // 490: swap
      // 491: aastore
      // 492: dup_x1
      // 493: swap
      // 494: bipush 3
      // 495: swap
      // 496: aastore
      // 497: dup_x1
      // 498: swap
      // 499: bipush 2
      // 49a: swap
      // 49b: aastore
      // 49c: dup_x1
      // 49d: swap
      // 49e: bipush 1
      // 49f: swap
      // 4a0: aastore
      // 4a1: dup_x1
      // 4a2: swap
      // 4a3: bipush 0
      // 4a4: swap
      // 4a5: aastore
      // 4a6: ldc2_w 2712996061630473078
      // 4a9: lload 8
      // 4ab: invokedynamic ¥ (Ljava/lang/Object;JJ)[La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b0: astore 46
      // 4b2: aload 38
      // 4b4: getfield a/f8.P [[La/pL;
      // 4b7: aload 43
      // 4b9: invokevirtual a/x.ordinal ()I
      // 4bc: aload 46
      // 4be: aastore
      // 4bf: aload 38
      // 4c1: aload 27
      // 4c3: ifnull 5ab
      // 4c6: getfield a/f8.q [D
      // 4c9: aload 43
      // 4cb: invokevirtual a/x.ordinal ()I
      // 4ce: aload 37
      // 4d0: lload 20
      // 4d2: aload 46
      // 4d4: bipush 3
      // 4d5: anewarray 4
      // 4d8: dup_x1
      // 4d9: swap
      // 4da: bipush 2
      // 4db: swap
      // 4dc: aastore
      // 4dd: dup_x2
      // 4de: dup_x2
      // 4df: pop
      // 4e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e3: bipush 1
      // 4e4: swap
      // 4e5: aastore
      // 4e6: dup_x1
      // 4e7: swap
      // 4e8: bipush 0
      // 4e9: swap
      // 4ea: aastore
      // 4eb: ldc2_w 2714710919892729669
      // 4ee: lload 8
      // 4f0: invokedynamic ¥ (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f5: dastore
      // 4f6: aload 27
      // 4f8: aload 38
      // 4fa: getfield a/f8.A [La/Cx;
      // 4fd: aload 43
      // 4ff: invokevirtual a/x.ordinal ()I
      // 502: aload 1
      // 503: aload 28
      // 505: aload 44
      // 507: aload 45
      // 509: dload 34
      // 50b: lload 25
      // 50d: dload 2
      // 50e: dload 4
      // 510: aload 36
      // 512: aload 37
      // 514: ldc2_w 2718625425608883079
      // 517: lload 8
      // 519: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: bipush 9
      // 520: anewarray 4
      // 523: dup_x1
      // 524: swap
      // 525: bipush 8
      // 527: swap
      // 528: aastore
      // 529: dup_x2
      // 52a: dup_x2
      // 52b: pop
      // 52c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 52f: bipush 7
      // 531: swap
      // 532: aastore
      // 533: dup_x2
      // 534: dup_x2
      // 535: pop
      // 536: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 539: bipush 6
      // 53b: swap
      // 53c: aastore
      // 53d: dup_x2
      // 53e: dup_x2
      // 53f: pop
      // 540: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 543: bipush 5
      // 544: swap
      // 545: aastore
      // 546: dup_x2
      // 547: dup_x2
      // 548: pop
      // 549: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 54c: bipush 4
      // 54d: swap
      // 54e: aastore
      // 54f: dup_x1
      // 550: swap
      // 551: bipush 3
      // 552: swap
      // 553: aastore
      // 554: dup_x1
      // 555: swap
      // 556: bipush 2
      // 557: swap
      // 558: aastore
      // 559: dup_x1
      // 55a: swap
      // 55b: bipush 1
      // 55c: swap
      // 55d: aastore
      // 55e: dup_x1
      // 55f: swap
      // 560: bipush 0
      // 561: swap
      // 562: aastore
      // 563: ldc2_w 2712473595847089823
      // 566: lload 8
      // 568: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Cx; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56d: aastore
      // 56e: aload 39
      // 570: aload 43
      // 572: ldc2_w 2711984498455210168
      // 575: lload 8
      // 577: invokedynamic ä (Ljava/lang/Object;JJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57c: aload 0
      // 57d: aload 43
      // 57f: ldc2_w 2713035600648335628
      // 582: lload 8
      // 584: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 589: f2d
      // 58a: invokestatic java/lang/Math.toRadians (D)D
      // 58d: ldc2_w 2718906996701184436
      // 590: lload 8
      // 592: invokedynamic ¥ (Ljava/lang/Object;DJJ)La/s1; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 597: ldc2_w 2718907923151138475
      // 59a: lload 8
      // 59c: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/s1; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a1: astore 39
      // 5a3: iinc 42 1
      // 5a6: ifnonnull 3f1
      // 5a9: aload 38
      // 5ab: areturn
      // try (129 -> 133): 133 a/Pl
      // try (185 -> 191): 192 a/Pl
      // try (188 -> 198): 198 a/Pl
      // try (308 -> 327): 328 a/Pl
      // try (468 -> 482): 483 a/Pl
      // try (475 -> 489): 489 a/Pl
   }

   public pL s() {
      return this.f;
   }

   public boolean T(G2 param1, @Nullable x param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/f8.a J
      // 03: ldc2_w 109406351572422
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -1887952558622975381
      // 0b: lload 3
      // 0c: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 2
      // 14: ifnonnull 69
      // 17: aload 1
      // 18: ldc2_w -1886384000404915005
      // 1b: lload 3
      // 1c: invokedynamic b (JJ)La/G2; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: if_acmpne 65
      // 24: goto 31
      // 27: ldc2_w -1886155803062444575
      // 2a: lload 3
      // 2b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 0
      // 32: getfield a/f8.C Z
      // 35: aload 5
      // 37: ifnull 66
      // 3a: goto 47
      // 3d: ldc2_w -1886155803062444575
      // 40: lload 3
      // 41: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: ifeq 65
      // 4a: goto 57
      // 4d: ldc2_w -1886155803062444575
      // 50: lload 3
      // 51: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: bipush 1
      // 58: goto 77
      // 5b: ldc2_w -1886155803062444575
      // 5e: lload 3
      // 5f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: bipush 0
      // 66: goto 77
      // 69: aload 0
      // 6a: getfield a/f8.Q [[Z
      // 6d: aload 1
      // 6e: invokevirtual a/G2.ordinal ()I
      // 71: aaload
      // 72: aload 2
      // 73: invokevirtual a/x.ordinal ()I
      // 76: baload
      // 77: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (10 -> 24): 25 a/Pl
      // try (20 -> 30): 31 a/Pl
      // try (29 -> 37): 37 a/Pl
   }

   public @Nullable pL K(x var1) {
      return this.e[var1.ordinal()];
   }

   public pL[] m(x var1) {
      return this.P[var1.ordinal()];
   }

   public Cx g(x var1) {
      return this.A[var1.ordinal()];
   }

   public @Nullable BL Q(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/f8.a J
      // 003: ldc2_w 110836636404067
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 27526206712064
      // 00f: lxor
      // 010: lstore 9
      // 012: dup2
      // 013: ldc2_w 56211487612780
      // 016: lxor
      // 017: lstore 11
      // 019: pop2
      // 01a: ldc2_w 1254712545647996622
      // 01d: lload 7
      // 01f: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 13
      // 026: dload 1
      // 027: invokestatic java/lang/Double.isFinite (D)Z
      // 02a: dup
      // 02b: istore 26
      // 02d: aload 13
      // 02f: ifnull 07a
      // 032: ifeq 05b
      // 035: goto 043
      // 038: ldc2_w 1258193168906856772
      // 03b: lload 7
      // 03d: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: iload 26
      // 045: sipush 26331
      // 048: ldc2_w 4001668825757968962
      // 04b: lload 7
      // 04d: lxor
      // 04e: invokedynamic i (IJ)I bsm=a/f8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ixor
      // 054: istore 27
      // 056: aload 13
      // 058: ifnonnull 2c5
      // 05b: iload 26
      // 05d: sipush 2303
      // 060: ldc2_w 4560908527759328357
      // 063: lload 7
      // 065: lxor
      // 066: invokedynamic i (IJ)I bsm=a/f8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ixor
      // 06c: goto 07a
      // 06f: ldc2_w 1258193168906856772
      // 072: lload 7
      // 074: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: istore 27
      // 07c: aload 13
      // 07e: ifnonnull 2c5
      // 081: dload 3
      // 082: invokestatic java/lang/Double.isFinite (D)Z
      // 085: aload 13
      // 087: ifnull 0d5
      // 08a: goto 098
      // 08d: ldc2_w 1258193168906856772
      // 090: lload 7
      // 092: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: dup
      // 099: istore 26
      // 09b: ifne 0b6
      // 09e: iload 26
      // 0a0: sipush 29812
      // 0a3: ldc2_w 8877058233409861868
      // 0a6: lload 7
      // 0a8: lxor
      // 0a9: invokedynamic i (IJ)I bsm=a/f8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ixor
      // 0af: istore 27
      // 0b1: aload 13
      // 0b3: ifnonnull 2c5
      // 0b6: iload 26
      // 0b8: sipush 18429
      // 0bb: ldc2_w 5758605362957699937
      // 0be: lload 7
      // 0c0: lxor
      // 0c1: invokedynamic i (IJ)I bsm=a/f8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ixor
      // 0c7: goto 0d5
      // 0ca: ldc2_w 1258193168906856772
      // 0cd: lload 7
      // 0cf: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: istore 27
      // 0d7: aload 13
      // 0d9: ifnonnull 2c5
      // 0dc: aconst_null
      // 0dd: areturn
      // 0de: new a/pL
      // 0e1: dup
      // 0e2: dload 1
      // 0e3: dload 3
      // 0e4: invokespecial a/pL.<init> (DD)V
      // 0e7: astore 14
      // 0e9: aload 0
      // 0ea: aload 13
      // 0ec: ifnull 124
      // 0ef: ldc2_w 1258528428442617958
      // 0f2: lload 7
      // 0f4: invokedynamic b (JJ)La/G2; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: aconst_null
      // 0fa: ldc2_w 1257558319100665217
      // 0fd: lload 7
      // 0ff: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ifeq 161
      // 107: goto 115
      // 10a: ldc2_w 1258193168906856772
      // 10d: lload 7
      // 10f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 0
      // 116: goto 124
      // 119: ldc2_w 1258193168906856772
      // 11c: lload 7
      // 11e: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: getfield a/f8.f La/pL;
      // 127: aload 14
      // 129: ldc2_w 1254266129151692629
      // 12c: lload 7
      // 12e: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: ldc2_w 1258683168649827656
      // 136: lload 7
      // 138: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: dload 5
      // 13f: dcmpg
      // 140: ifgt 161
      // 143: new a/BL
      // 146: dup
      // 147: ldc2_w 1258528428442617958
      // 14a: lload 7
      // 14c: invokedynamic b (JJ)La/G2; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aconst_null
      // 152: invokespecial a/BL.<init> (La/G2;La/x;)V
      // 155: areturn
      // 156: ldc2_w 1258193168906856772
      // 159: lload 7
      // 15b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: aconst_null
      // 162: astore 15
      // 164: dload 5
      // 166: dstore 16
      // 168: ldc2_w 1256809521513943180
      // 16b: lload 7
      // 16d: invokedynamic ¥ (JJ)[La/x; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: astore 18
      // 174: aload 18
      // 176: arraylength
      // 177: istore 19
      // 179: bipush 0
      // 17a: istore 20
      // 17c: iload 20
      // 17e: iload 19
      // 180: if_icmpge 2c2
      // 183: aload 18
      // 185: iload 20
      // 187: aaload
      // 188: astore 21
      // 18a: aload 0
      // 18b: aload 13
      // 18d: ifnull 1c6
      // 190: ldc2_w 1258528428442617958
      // 193: lload 7
      // 195: invokedynamic b (JJ)La/G2; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: aload 21
      // 19c: ldc2_w 1257558319100665217
      // 19f: lload 7
      // 1a1: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ifeq 1f0
      // 1a9: goto 1b7
      // 1ac: ldc2_w 1258193168906856772
      // 1af: lload 7
      // 1b1: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: athrow
      // 1b7: aload 0
      // 1b8: goto 1c6
      // 1bb: ldc2_w 1258193168906856772
      // 1be: lload 7
      // 1c0: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: athrow
      // 1c6: aload 21
      // 1c8: lload 9
      // 1ca: aload 14
      // 1cc: bipush 3
      // 1cd: anewarray 4
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: bipush 2
      // 1d3: swap
      // 1d4: aastore
      // 1d5: dup_x2
      // 1d6: dup_x2
      // 1d7: pop
      // 1d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1db: bipush 1
      // 1dc: swap
      // 1dd: aastore
      // 1de: dup_x1
      // 1df: swap
      // 1e0: bipush 0
      // 1e1: swap
      // 1e2: aastore
      // 1e3: ldc2_w 1257820294289030932
      // 1e6: lload 7
      // 1e8: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: goto 1f3
      // 1f0: ldc2_w 1.7976931348623157E308
      // 1f3: dstore 22
      // 1f5: dload 22
      // 1f7: dload 16
      // 1f9: dcmpg
      // 1fa: aload 13
      // 1fc: ifnull 253
      // 1ff: ifgt 229
      // 202: goto 210
      // 205: ldc2_w 1258193168906856772
      // 208: lload 7
      // 20a: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: athrow
      // 210: new a/BL
      // 213: dup
      // 214: ldc2_w 1258528428442617958
      // 217: lload 7
      // 219: invokedynamic b (JJ)La/G2; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: aload 21
      // 220: invokespecial a/BL.<init> (La/G2;La/x;)V
      // 223: astore 15
      // 225: dload 22
      // 227: dstore 16
      // 229: aload 0
      // 22a: aload 13
      // 22c: ifnull 257
      // 22f: ldc2_w 1255357943869008100
      // 232: lload 7
      // 234: invokedynamic b (JJ)La/G2; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: aload 21
      // 23b: ldc2_w 1257558319100665217
      // 23e: lload 7
      // 240: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: goto 253
      // 248: ldc2_w 1258193168906856772
      // 24b: lload 7
      // 24d: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: athrow
      // 253: ifeq 281
      // 256: aload 0
      // 257: aload 21
      // 259: lload 11
      // 25b: aload 14
      // 25d: bipush 3
      // 25e: anewarray 4
      // 261: dup_x1
      // 262: swap
      // 263: bipush 2
      // 264: swap
      // 265: aastore
      // 266: dup_x2
      // 267: dup_x2
      // 268: pop
      // 269: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26c: bipush 1
      // 26d: swap
      // 26e: aastore
      // 26f: dup_x1
      // 270: swap
      // 271: bipush 0
      // 272: swap
      // 273: aastore
      // 274: ldc2_w 1257363844012859324
      // 277: lload 7
      // 279: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: goto 284
      // 281: ldc2_w 1.7976931348623157E308
      // 284: dstore 24
      // 286: aload 13
      // 288: ifnull 2bd
      // 28b: dload 24
      // 28d: dload 16
      // 28f: dcmpg
      // 290: ifgt 2ba
      // 293: goto 2a1
      // 296: ldc2_w 1258193168906856772
      // 299: lload 7
      // 29b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: athrow
      // 2a1: new a/BL
      // 2a4: dup
      // 2a5: ldc2_w 1255357943869008100
      // 2a8: lload 7
      // 2aa: invokedynamic b (JJ)La/G2; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: aload 21
      // 2b1: invokespecial a/BL.<init> (La/G2;La/x;)V
      // 2b4: astore 15
      // 2b6: dload 24
      // 2b8: dstore 16
      // 2ba: iinc 20 1
      // 2bd: aload 13
      // 2bf: ifnonnull 17c
      // 2c2: aload 15
      // 2c4: areturn
      // 2c5: iload 27
      // 2c7: iload 26
      // 2c9: ixor
      // 2ca: sipush 18429
      // 2cd: ldc2_w 5758605362957699937
      // 2d0: lload 7
      // 2d2: lxor
      // 2d3: invokedynamic i (IJ)I bsm=a/f8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: ixor
      // 2d9: tableswitch 31 0 3 -507 -509 -509 -600
      // 2f8: aconst_null
      // 2f9: athrow
      // try (22 -> 25): 26 a/Pl
      // try (38 -> 47): 48 a/Pl
      // try (53 -> 59): 60 a/Pl
      // try (75 -> 84): 85 a/Pl
      // try (100 -> 111): 112 a/Pl
      // try (103 -> 117): 118 a/Pl
      // try (122 -> 141): 141 a/Pl
      // try (165 -> 176): 177 a/Pl
      // try (168 -> 182): 183 a/Pl
      // try (215 -> 221): 222 a/Pl
      // try (236 -> 246): 247 a/Pl
      // try (281 -> 287): 288 a/Pl
   }

   public double R(x param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/f8.a J
      // 03: ldc2_w 85787915556382
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -3597099974086626893
      // 0c: lload 6
      // 0e: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/f8.K [La/pL;
      // 17: aload 1
      // 18: invokevirtual a/x.ordinal ()I
      // 1b: aaload
      // 1c: astore 9
      // 1e: astore 8
      // 20: aload 9
      // 22: aload 8
      // 24: ifnull 47
      // 27: ifnonnull 45
      // 2a: goto 38
      // 2d: ldc2_w -3599736415049943495
      // 30: lload 6
      // 32: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: dconst_0
      // 39: dreturn
      // 3a: ldc2_w -3599736415049943495
      // 3d: lload 6
      // 3f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 9
      // 47: aload 9
      // 49: ldc2_w -3596686059185858953
      // 4c: lload 6
      // 4e: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: dstore 10
      // 55: dload 10
      // 57: aload 8
      // 59: ifnull 96
      // 5c: ldc2_w 1.0E-6
      // 5f: dcmpg
      // 60: ifge 80
      // 63: goto 71
      // 66: ldc2_w -3599736415049943495
      // 69: lload 6
      // 6b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: dconst_0
      // 72: goto 99
      // 75: ldc2_w -3599736415049943495
      // 78: lload 6
      // 7a: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 9
      // 82: new a/pL
      // 85: dup
      // 86: dload 2
      // 87: dload 4
      // 89: invokespecial a/pL.<init> (DD)V
      // 8c: ldc2_w -3596686059185858953
      // 8f: lload 6
      // 91: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: dload 10
      // 98: ddiv
      // 99: dreturn
      // try (14 -> 18): 19 a/Pl
      // try (17 -> 25): 25 a/Pl
      // try (35 -> 41): 42 a/Pl
      // try (38 -> 48): 48 a/Pl
   }

   public double[] t(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/f8.a J
      // 003: ldc2_w 37689625905841
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: getfield a/f8.K [La/pL;
      // 00d: arraylength
      // 00e: newarray 7
      // 010: astore 8
      // 012: dconst_0
      // 013: dstore 9
      // 015: ldc2_w -3261761850147607268
      // 018: lload 5
      // 01a: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: dconst_0
      // 020: dstore 11
      // 022: astore 7
      // 024: dconst_0
      // 025: dstore 13
      // 027: aload 0
      // 028: getfield a/f8.K [La/pL;
      // 02b: astore 15
      // 02d: aload 15
      // 02f: arraylength
      // 030: istore 16
      // 032: bipush 0
      // 033: istore 17
      // 035: iload 17
      // 037: iload 16
      // 039: if_icmpge 0d0
      // 03c: aload 15
      // 03e: iload 17
      // 040: aaload
      // 041: astore 18
      // 043: aload 7
      // 045: ifnull 0aa
      // 048: aload 18
      // 04a: ifnonnull 06e
      // 04d: goto 05b
      // 050: ldc2_w -3268409861430252906
      // 053: lload 5
      // 055: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 7
      // 05d: ifnonnull 0c8
      // 060: goto 06e
      // 063: ldc2_w -3268409861430252906
      // 066: lload 5
      // 068: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: dload 9
      // 070: aload 18
      // 072: ldc2_w -3262346201138215724
      // 075: lload 5
      // 077: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: aload 18
      // 07e: ldc2_w -3262346201138215724
      // 081: lload 5
      // 083: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: dmul
      // 089: dadd
      // 08a: dstore 9
      // 08c: dload 11
      // 08e: aload 18
      // 090: ldc2_w -3262346201138215724
      // 093: lload 5
      // 095: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: aload 18
      // 09c: ldc2_w -3267620506328735116
      // 09f: lload 5
      // 0a1: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: dmul
      // 0a7: dadd
      // 0a8: dstore 11
      // 0aa: dload 13
      // 0ac: aload 18
      // 0ae: ldc2_w -3267620506328735116
      // 0b1: lload 5
      // 0b3: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: aload 18
      // 0ba: ldc2_w -3267620506328735116
      // 0bd: lload 5
      // 0bf: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: dmul
      // 0c5: dadd
      // 0c6: dstore 13
      // 0c8: iinc 17 1
      // 0cb: aload 7
      // 0cd: ifnonnull 035
      // 0d0: dload 9
      // 0d2: dload 13
      // 0d4: dmul
      // 0d5: dload 11
      // 0d7: dload 11
      // 0d9: dmul
      // 0da: dsub
      // 0db: dstore 15
      // 0dd: dload 15
      // 0df: invokestatic java/lang/Math.abs (D)D
      // 0e2: ldc2_w 1.0E-6
      // 0e5: dcmpg
      // 0e6: ifge 0f7
      // 0e9: aload 8
      // 0eb: areturn
      // 0ec: ldc2_w -3268409861430252906
      // 0ef: lload 5
      // 0f1: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: new a/pL
      // 0fa: dup
      // 0fb: dload 13
      // 0fd: dload 1
      // 0fe: dmul
      // 0ff: dload 11
      // 101: dload 3
      // 102: dmul
      // 103: dsub
      // 104: dload 15
      // 106: ddiv
      // 107: dload 9
      // 109: dload 3
      // 10a: dmul
      // 10b: dload 11
      // 10d: dload 1
      // 10e: dmul
      // 10f: dsub
      // 110: dload 15
      // 112: ddiv
      // 113: invokespecial a/pL.<init> (DD)V
      // 116: astore 17
      // 118: bipush 0
      // 119: istore 18
      // 11b: iload 18
      // 11d: aload 0
      // 11e: getfield a/f8.K [La/pL;
      // 121: arraylength
      // 122: if_icmpge 16f
      // 125: aload 0
      // 126: getfield a/f8.K [La/pL;
      // 129: iload 18
      // 12b: aaload
      // 12c: astore 19
      // 12e: aload 19
      // 130: ifnonnull 146
      // 133: aload 7
      // 135: ifnonnull 167
      // 138: goto 146
      // 13b: ldc2_w -3268409861430252906
      // 13e: lload 5
      // 140: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: aload 8
      // 148: iload 18
      // 14a: aload 19
      // 14c: aload 17
      // 14e: ldc2_w -3262456245036479784
      // 151: lload 5
      // 153: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: dastore
      // 159: goto 167
      // 15c: ldc2_w -3268409861430252906
      // 15f: lload 5
      // 161: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: iinc 18 1
      // 16a: aload 7
      // 16c: ifnonnull 11b
      // 16f: aload 8
      // 171: areturn
      // try (34 -> 38): 39 a/Pl
      // try (36 -> 45): 46 a/Pl
      // try (97 -> 104): 104 a/Pl
      // try (142 -> 146): 147 a/Pl
      // try (144 -> 159): 160 a/Pl
   }

   public double Y(x param1, double param2, double param4, double param6, double param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/f8.a J
      // 03: ldc2_w 51490309665541
      // 06: lxor
      // 07: lstore 10
      // 09: ldc2_w -6120417787059268440
      // 0c: lload 10
      // 0e: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/f8.q [D
      // 17: aload 1
      // 18: invokevirtual a/x.ordinal ()I
      // 1b: daload
      // 1c: dstore 13
      // 1e: astore 12
      // 20: dload 13
      // 22: aload 12
      // 24: ifnull 6b
      // 27: dconst_0
      // 28: dcmpl
      // 29: ifne 47
      // 2c: goto 3a
      // 2f: ldc2_w -6120310392493272286
      // 32: lload 10
      // 34: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: dconst_0
      // 3b: dreturn
      // 3c: ldc2_w -6120310392493272286
      // 3f: lload 10
      // 41: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: dload 4
      // 49: aload 0
      // 4a: getfield a/f8.f La/pL;
      // 4d: ldc2_w -6119520094656652352
      // 50: lload 10
      // 52: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: dsub
      // 58: dload 2
      // 59: aload 0
      // 5a: getfield a/f8.f La/pL;
      // 5d: ldc2_w -6120992253192061600
      // 60: lload 10
      // 62: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: dsub
      // 68: invokestatic java/lang/Math.atan2 (DD)D
      // 6b: dstore 15
      // 6d: dload 8
      // 6f: aload 0
      // 70: getfield a/f8.f La/pL;
      // 73: ldc2_w -6119520094656652352
      // 76: lload 10
      // 78: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: dsub
      // 7e: dload 6
      // 80: aload 0
      // 81: getfield a/f8.f La/pL;
      // 84: ldc2_w -6120992253192061600
      // 87: lload 10
      // 89: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: dsub
      // 8f: invokestatic java/lang/Math.atan2 (DD)D
      // 92: dstore 17
      // 94: dload 17
      // 96: dload 15
      // 98: dsub
      // 99: invokestatic java/lang/Math.toDegrees (D)D
      // 9c: ldc2_w -6120754556947306966
      // 9f: lload 10
      // a1: invokedynamic ¥ (DJJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: dload 13
      // a8: dmul
      // a9: dreturn
      // try (14 -> 20): 21 a/Pl
      // try (17 -> 27): 27 a/Pl
   }

   private double U(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast a/pL
      // 11: astore 5
      // 13: pop
      // 14: getstatic a/f8.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 76136646664549
      // 1f: lxor
      // 20: lstore 6
      // 22: pop2
      // 23: ldc2_w -6884943399049977900
      // 26: lload 2
      // 27: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: aload 0
      // 2d: getfield a/f8.e [La/pL;
      // 30: aload 1
      // 31: bipush 0
      // 32: aaload
      // 33: checkcast a/x
      // 36: invokevirtual a/x.ordinal ()I
      // 39: aaload
      // 3a: astore 9
      // 3c: astore 8
      // 3e: aload 9
      // 40: aload 8
      // 42: ifnull 69
      // 45: ifnonnull 65
      // 48: goto 55
      // 4b: ldc2_w -6887017476322518946
      // 4e: lload 2
      // 4f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: ldc2_w 1.7976931348623157E308
      // 58: goto 94
      // 5b: ldc2_w -6887017476322518946
      // 5e: lload 2
      // 5f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 0
      // 66: getfield a/f8.f La/pL;
      // 69: aload 9
      // 6b: lload 6
      // 6d: aload 5
      // 6f: bipush 4
      // 70: anewarray 4
      // 73: dup_x1
      // 74: swap
      // 75: bipush 3
      // 76: swap
      // 77: aastore
      // 78: dup_x2
      // 79: dup_x2
      // 7a: pop
      // 7b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e: bipush 2
      // 7f: swap
      // 80: aastore
      // 81: dup_x1
      // 82: swap
      // 83: bipush 1
      // 84: swap
      // 85: aastore
      // 86: dup_x1
      // 87: swap
      // 88: bipush 0
      // 89: swap
      // 8a: aastore
      // 8b: ldc2_w -6888223613008981214
      // 8e: lload 2
      // 8f: invokedynamic ¥ (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: dreturn
      // try (36 -> 40): 41 a/Pl
      // try (39 -> 47): 47 a/Pl
   }

   private double v(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast a/pL
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/f8.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 122225135113993
      // 1f: lxor
      // 20: lstore 6
      // 22: pop2
      // 23: ldc2_w 1594254905587083704
      // 26: lload 2
      // 27: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: aload 0
      // 2d: getfield a/f8.P [[La/pL;
      // 30: aload 1
      // 31: bipush 0
      // 32: aaload
      // 33: checkcast a/x
      // 36: invokevirtual a/x.ordinal ()I
      // 39: aaload
      // 3a: astore 9
      // 3c: astore 8
      // 3e: ldc2_w 1.7976931348623157E308
      // 41: dstore 10
      // 43: bipush 0
      // 44: istore 12
      // 46: iload 12
      // 48: aload 9
      // 4a: arraylength
      // 4b: if_icmpge df
      // 4e: aload 9
      // 50: iload 12
      // 52: aaload
      // 53: astore 13
      // 55: aload 8
      // 57: aload 9
      // 59: iload 12
      // 5b: bipush 1
      // 5c: iadd
      // 5d: aload 9
      // 5f: arraylength
      // 60: irem
      // 61: aaload
      // 62: astore 14
      // 64: lconst_1
      // 65: lload 2
      // 66: lcmp
      // 67: ifge dc
      // 6a: ifnull da
      // 6d: aload 13
      // 6f: ifnull d7
      // 72: goto 7f
      // 75: ldc2_w 1585350696442932786
      // 78: lload 2
      // 79: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 14
      // 81: ifnonnull a3
      // 84: goto 91
      // 87: ldc2_w 1585350696442932786
      // 8a: lload 2
      // 8b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: aload 8
      // 93: ifnonnull d7
      // 96: goto a3
      // 99: ldc2_w 1585350696442932786
      // 9c: lload 2
      // 9d: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: dload 10
      // a5: aload 13
      // a7: aload 14
      // a9: lload 6
      // ab: aload 4
      // ad: bipush 4
      // ae: anewarray 4
      // b1: dup_x1
      // b2: swap
      // b3: bipush 3
      // b4: swap
      // b5: aastore
      // b6: dup_x2
      // b7: dup_x2
      // b8: pop
      // b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bc: bipush 2
      // bd: swap
      // be: aastore
      // bf: dup_x1
      // c0: swap
      // c1: bipush 1
      // c2: swap
      // c3: aastore
      // c4: dup_x1
      // c5: swap
      // c6: bipush 0
      // c7: swap
      // c8: aastore
      // c9: ldc2_w 1586453483708605774
      // cc: lload 2
      // cd: invokedynamic ¥ (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: invokestatic java/lang/Math.min (DD)D
      // d5: dstore 10
      // d7: iinc 12 1
      // da: aload 8
      // dc: ifnonnull 46
      // df: dload 10
      // e1: dreturn
      // try (62 -> 65): 66 a/Pl
      // try (63 -> 72): 73 a/Pl
      // try (70 -> 79): 80 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static pL[] N(Object[] var0) {
      cI var2 = (cI)var0[1];
      cI var13 = (cI)var0[3];
      pL var3 = (pL)var0[8];
      LI var4 = (LI)var0[0];
      cI var1 = (cI)var0[2];
      long var11 = (Long)var0[7];
      double var7 = (Double)var0[5];
      double var5 = (Double)var0[4];
      double var9 = (Double)var0[6];
      var11 = a ^ var11;
      long var14 = var11 ^ 50391004991422L;
      long var16 = var11 ^ 52770414301013L;
      AY[] var10000 = b<"¥">(-5073891951116450254L, var11);
      pL[] var19 = new pL[a<"i">(24861, 1175398049747551612L ^ var11)];
      AY[] var18 = var10000;
      int var20 = 0;

      label40:
      while (var20 < a<"i">(24861, 1175398049747551612L ^ var11)) {
         double var21 = var20 * Math.PI * 2.0 / 48.0;
         double var23 = Math.cos(var21) * var5;
         double var25 = Math.sin(var21) * var5;
         if (var11 < 1L) {
            try {
               var20++;
               if (var18 != null) {
                  continue;
               }
            } catch (Pl var29) {
               throw b<"¥">(var29, -5077166138888388168L, var11);
            }

            if (1L <= var11) {
               break;
            }
         }

         do {
            try {
               if (var18 == null) {
                  return var19;
               }

               double var10003 = b<"ä">(var2, -5077272460314194757L, var11)
                  + b<"ä">(var1, -5077272460314194757L, var11) * var23
                  + b<"ä">(var13, -5077272460314194757L, var11) * var25;
               double var10004 = b<"ä">(var2, -5073774927956720824L, var11)
                  + b<"ä">(var1, -5073774927956720824L, var11) * var23
                  + b<"ä">(var13, -5073774927956720824L, var11) * var25;
               double var10006 = b<"ä">(var2, -5075906979590122306L, var11)
                  + b<"ä">(var1, -5075906979590122306L, var11) * var23
                  + b<"ä">(var13, -5075906979590122306L, var11) * var25;
               Object[] var10010 = new Object[]{null, null, null, null, null, null, var9};
               var10010[5] = var7;
               var10010[4] = var10006;
               var10010[3] = var16;
               var10010[2] = var10004;
               var10010[1] = var10003;
               var10010[0] = var4;
               var19[var20] = b<"¥">(new Object[]{var14, b<"¥">(var10010, -5076244354903354105L, var11), var3}, -5073808449916724660L, var11);
            } catch (Pl var28) {
               throw b<"¥">(var28, -5077166138888388168L, var11);
            }

            try {
               var20++;
               if (var18 != null) {
                  continue label40;
               }
            } catch (Pl var27) {
               throw b<"¥">(var27, -5077166138888388168L, var11);
            }
         } while (1L > var11);
         break;
      }

      return var19;
   }

   private static Cx u(Object[] var0) {
      cI var1 = (cI)var0[2];
      double var8 = (Double)var0[6];
      double var4 = (Double)var0[4];
      double var10 = (Double)var0[7];
      pL var13 = (pL)var0[8];
      long var6 = (Long)var0[5];
      cI var2 = (cI)var0[3];
      LI var12 = (LI)var0[0];
      cI var3 = (cI)var0[1];
      var6 = a ^ var6;
      CFo var14 = b<"ä">(
         var12,
         b<"ä">(var3, -2930264368528612761L, var6),
         b<"ä">(var3, -2933480426278474348L, var6),
         b<"ä">(var3, -2931074854081938846L, var6),
         1.0,
         -2931008397491085835L,
         var6
      );
      CFo var15 = b<"ä">(
         var12,
         b<"ä">(var1, -2930264368528612761L, var6) * var4,
         b<"ä">(var1, -2933480426278474348L, var6) * var4,
         b<"ä">(var1, -2931074854081938846L, var6) * var4,
         0.0,
         -2931008397491085835L,
         var6
      );
      CFo var16 = b<"ä">(
         var12,
         b<"ä">(var2, -2930264368528612761L, var6) * var4,
         b<"ä">(var2, -2933480426278474348L, var6) * var4,
         b<"ä">(var2, -2931074854081938846L, var6) * var4,
         0.0,
         -2931008397491085835L,
         var6
      );
      Cx var17 = new Cx(
         b<"ä">(var15, -2933734324991413667L, var6),
         b<"ä">(var16, -2933734324991413667L, var6),
         b<"ä">(var14, -2933734324991413667L, var6),
         b<"ä">(var15, -2930872331059080605L, var6),
         b<"ä">(var16, -2930872331059080605L, var6),
         b<"ä">(var14, -2930872331059080605L, var6),
         b<"ä">(var15, -2934007159668978569L, var6),
         b<"ä">(var16, -2934007159668978569L, var6),
         b<"ä">(var14, -2934007159668978569L, var6)
      );
      Cx var18 = new Cx(
         var8 * 0.5,
         0.0,
         var8 * 0.5 + b<"ä">(var13, -2933070274570829530L, var6),
         0.0,
         -var10 * 0.5,
         var10 * 0.5 + b<"ä">(var13, -2930329070207801466L, var6),
         0.0,
         0.0,
         1.0
      );
      Cx var19 = b<"ä">(b<"ä">(var18, var17, -2931367575019906089L, var6), -2929763781706221087L, var6);
      return b<"ä">(
         b<"ä">(b<"ä">(var19, -2932637422554857607L, var6), b<"¥">(1.0, 1.0, -1.0, -2930643442905671865L, var6), -2931367575019906089L, var6),
         var19,
         -2931367575019906089L,
         var6
      );
   }

   private static double I(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast [La/pL;
      // 011: astore 2
      // 012: dup
      // 013: bipush 0
      // 014: aaload
      // 015: checkcast a/pL
      // 018: astore 1
      // 019: pop
      // 01a: getstatic a/f8.a J
      // 01d: lload 3
      // 01e: lxor
      // 01f: lstore 3
      // 020: ldc2_w 4237253394671535466
      // 023: lload 3
      // 024: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: bipush 0
      // 02a: istore 6
      // 02c: astore 5
      // 02e: iload 6
      // 030: aload 2
      // 031: arraylength
      // 032: if_icmpge 0ff
      // 035: aload 2
      // 036: iload 6
      // 038: aaload
      // 039: astore 7
      // 03b: aload 5
      // 03d: aload 2
      // 03e: iload 6
      // 040: bipush 1
      // 041: iadd
      // 042: aload 2
      // 043: arraylength
      // 044: irem
      // 045: aaload
      // 046: astore 8
      // 048: ifnull 0fa
      // 04b: aload 7
      // 04d: ifnull 0f7
      // 050: goto 05d
      // 053: ldc2_w 4238483115764351712
      // 056: lload 3
      // 057: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: aload 8
      // 05f: aload 5
      // 061: ifnull 0ac
      // 064: goto 071
      // 067: ldc2_w 4238483115764351712
      // 06a: lload 3
      // 06b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: ifnonnull 093
      // 074: goto 081
      // 077: ldc2_w 4238483115764351712
      // 07a: lload 3
      // 07b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 5
      // 083: ifnonnull 0f7
      // 086: goto 093
      // 089: ldc2_w 4238483115764351712
      // 08c: lload 3
      // 08d: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aload 7
      // 095: aload 1
      // 096: ldc2_w 4236780644719404273
      // 099: lload 3
      // 09a: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: goto 0ac
      // 0a2: ldc2_w 4238483115764351712
      // 0a5: lload 3
      // 0a6: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 8
      // 0ae: aload 1
      // 0af: ldc2_w 4236780644719404273
      // 0b2: lload 3
      // 0b3: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w 4239227957325407345
      // 0bb: lload 3
      // 0bc: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: dstore 9
      // 0c3: aload 5
      // 0c5: lconst_0
      // 0c6: lload 3
      // 0c7: lcmp
      // 0c8: ifge 0fc
      // 0cb: ifnull 0fa
      // 0ce: dload 9
      // 0d0: invokestatic java/lang/Math.abs (D)D
      // 0d3: ldc2_w 1.0E-6
      // 0d6: dcmpl
      // 0d7: ifle 0f7
      // 0da: goto 0e7
      // 0dd: ldc2_w 4238483115764351712
      // 0e0: lload 3
      // 0e1: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: dload 9
      // 0e9: invokestatic java/lang/Math.signum (D)D
      // 0ec: dreturn
      // 0ed: ldc2_w 4238483115764351712
      // 0f0: lload 3
      // 0f1: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: iinc 6 1
      // 0fa: aload 5
      // 0fc: ifnonnull 02e
      // 0ff: dconst_0
      // 100: dreturn
      // try (46 -> 49): 50 a/Pl
      // try (47 -> 57): 58 a/Pl
      // try (54 -> 63): 64 a/Pl
      // try (62 -> 70): 71 a/Pl
      // try (68 -> 80): 81 a/Pl
      // try (94 -> 105): 106 a/Pl
      // try (100 -> 113): 113 a/Pl
   }

   private static double c(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 8
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 3
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast a/LI
      // 01c: astore 1
      // 01d: dup
      // 01e: bipush 5
      // 01f: aaload
      // 020: checkcast java/lang/Double
      // 023: invokevirtual java/lang/Double.doubleValue ()D
      // 026: dstore 5
      // 028: pop
      // 029: getstatic a/f8.a J
      // 02c: lload 8
      // 02e: lxor
      // 02f: lstore 8
      // 031: lload 8
      // 033: dup2
      // 034: ldc2_w 75613262899972
      // 037: lxor
      // 038: lstore 10
      // 03a: pop2
      // 03b: dconst_0
      // 03c: dstore 13
      // 03e: dconst_0
      // 03f: dstore 15
      // 041: ldc2_w -2466704735602875805
      // 044: lload 8
      // 046: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: dconst_0
      // 04c: dstore 17
      // 04e: ldc2_w -2460030905081390047
      // 051: lload 8
      // 053: invokedynamic ¥ (JJ)[La/x; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 19
      // 05a: aload 19
      // 05c: arraylength
      // 05d: istore 20
      // 05f: astore 12
      // 061: bipush 0
      // 062: istore 21
      // 064: iload 21
      // 066: iload 20
      // 068: if_icmpge 1be
      // 06b: aload 19
      // 06d: iload 21
      // 06f: aaload
      // 070: astore 22
      // 072: aload 22
      // 074: ldc2_w -2459607576029949753
      // 077: lload 8
      // 079: invokedynamic ä (Ljava/lang/Object;JJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w 0.01
      // 081: ldc2_w -2460271954553647591
      // 084: lload 8
      // 086: invokedynamic ä (Ljava/lang/Object;DJJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 0
      // 08c: bipush 2
      // 08d: aaload
      // 08e: checkcast a/cI
      // 091: ldc2_w -2459761865919331357
      // 094: lload 8
      // 096: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/cI; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: astore 23
      // 09d: aload 1
      // 09e: aload 23
      // 0a0: ldc2_w -2461062566605412118
      // 0a3: lload 8
      // 0a5: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: aload 23
      // 0ac: ldc2_w -2465932253319190759
      // 0af: lload 8
      // 0b1: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 23
      // 0b8: ldc2_w -2459059656765820689
      // 0bb: lload 8
      // 0bd: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: lload 10
      // 0c4: dup2_x2
      // 0c5: pop2
      // 0c6: dload 3
      // 0c7: dload 5
      // 0c9: bipush 7
      // 0cb: anewarray 4
      // 0ce: dup_x2
      // 0cf: dup_x2
      // 0d0: pop
      // 0d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d4: bipush 6
      // 0d6: swap
      // 0d7: aastore
      // 0d8: dup_x2
      // 0d9: dup_x2
      // 0da: pop
      // 0db: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0de: bipush 5
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x2
      // 0e2: dup_x2
      // 0e3: pop
      // 0e4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e7: bipush 4
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x2
      // 0eb: dup_x2
      // 0ec: pop
      // 0ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f0: bipush 3
      // 0f1: swap
      // 0f2: aastore
      // 0f3: dup_x2
      // 0f4: dup_x2
      // 0f5: pop
      // 0f6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f9: bipush 2
      // 0fa: swap
      // 0fb: aastore
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 102: bipush 1
      // 103: swap
      // 104: aastore
      // 105: dup_x1
      // 106: swap
      // 107: bipush 0
      // 108: swap
      // 109: aastore
      // 10a: ldc2_w -2459838838197505706
      // 10d: lload 8
      // 10f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: astore 24
      // 116: aload 24
      // 118: aload 12
      // 11a: ifnull 15a
      // 11d: ifnonnull 13b
      // 120: goto 12e
      // 123: ldc2_w -2460333805512497687
      // 126: lload 8
      // 128: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: dconst_0
      // 12f: dreturn
      // 130: ldc2_w -2460333805512497687
      // 133: lload 8
      // 135: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 24
      // 13d: aload 0
      // 13e: bipush 3
      // 13f: aaload
      // 140: checkcast a/pL
      // 143: ldc2_w -2466513462131768328
      // 146: lload 8
      // 148: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ldc2_w 100.0
      // 150: ldc2_w -2459716383887592658
      // 153: lload 8
      // 155: invokedynamic ä (Ljava/lang/Object;DJJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: astore 25
      // 15c: aload 12
      // 15e: dload 13
      // 160: aload 25
      // 162: ldc2_w -2466085187950883925
      // 165: lload 8
      // 167: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: aload 25
      // 16e: ldc2_w -2466085187950883925
      // 171: lload 8
      // 173: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: dmul
      // 179: dadd
      // 17a: dstore 13
      // 17c: dload 15
      // 17e: aload 25
      // 180: ldc2_w -2466085187950883925
      // 183: lload 8
      // 185: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: aload 25
      // 18c: ldc2_w -2461092358773248757
      // 18f: lload 8
      // 191: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: dmul
      // 197: dadd
      // 198: dstore 15
      // 19a: dload 17
      // 19c: aload 25
      // 19e: ldc2_w -2461092358773248757
      // 1a1: lload 8
      // 1a3: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: aload 25
      // 1aa: ldc2_w -2461092358773248757
      // 1ad: lload 8
      // 1af: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: dmul
      // 1b5: dadd
      // 1b6: dstore 17
      // 1b8: iinc 21 1
      // 1bb: ifnonnull 064
      // 1be: dload 13
      // 1c0: dload 17
      // 1c2: dadd
      // 1c3: dstore 19
      // 1c5: dload 13
      // 1c7: dload 17
      // 1c9: dmul
      // 1ca: dload 15
      // 1cc: dload 15
      // 1ce: dmul
      // 1cf: dsub
      // 1d0: dstore 21
      // 1d2: ldc2_w 0.5
      // 1d5: dload 19
      // 1d7: dload 19
      // 1d9: dload 19
      // 1db: dmul
      // 1dc: ldc2_w 4.0
      // 1df: dload 21
      // 1e1: dmul
      // 1e2: dsub
      // 1e3: dconst_0
      // 1e4: invokestatic java/lang/Math.max (DD)D
      // 1e7: invokestatic java/lang/Math.sqrt (D)D
      // 1ea: dsub
      // 1eb: dmul
      // 1ec: dstore 23
      // 1ee: dload 23
      // 1f0: dconst_0
      // 1f1: invokestatic java/lang/Math.max (DD)D
      // 1f4: invokestatic java/lang/Math.sqrt (D)D
      // 1f7: dstore 25
      // 1f9: dload 25
      // 1fb: aload 12
      // 1fd: ifnull 227
      // 200: ldc2_w 1.0E-6
      // 203: dcmpl
      // 204: ifle 22a
      // 207: goto 215
      // 20a: ldc2_w -2460333805512497687
      // 20d: lload 8
      // 20f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: athrow
      // 215: dconst_1
      // 216: dload 25
      // 218: ddiv
      // 219: goto 227
      // 21c: ldc2_w -2460333805512497687
      // 21f: lload 8
      // 221: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: goto 22b
      // 22a: dconst_0
      // 22b: dreturn
      // try (148 -> 152): 153 a/Pl
      // try (151 -> 159): 159 a/Pl
      // try (247 -> 253): 254 a/Pl
      // try (250 -> 261): 262 a/Pl
   }

   private static pL A(Object[] var0) {
      long var1 = (Long)var0[1];
      pL var7 = (pL)var0[0];
      double var5 = (Double)var0[3];
      double var3 = (Double)var0[2];
      var1 = a ^ var1;
      double var8 = Math.min(var3, var5) * 0.12;
      double var10 = b<"¥">(
         b<"ä">(var7, -9042677530061662996L, var1), Math.min(var8, var3 * 0.5), Math.max(var3 - var8, var3 * 0.5), -9034364853969458371L, var1
      );
      double var12 = b<"¥">(
         b<"ä">(var7, -9034447703216147892L, var1), Math.min(var8, var5 * 0.5), Math.max(var5 - var8, var5 * 0.5), -9034364853969458371L, var1
      );
      return new pL(var10 - b<"ä">(var7, -9042677530061662996L, var1), var12 - b<"ä">(var7, -9034447703216147892L, var1));
   }

   private static @Nullable pL C(Object @Nullable [] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/pL
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/f8.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w 3328644898301415830
      // 1c: lload 1
      // 1d: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 3
      // 25: aload 5
      // 27: ifnull 49
      // 2a: ifnonnull 48
      // 2d: goto 3a
      // 30: ldc2_w 3327626358636090908
      // 33: lload 1
      // 34: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aconst_null
      // 3b: goto 58
      // 3e: ldc2_w 3327626358636090908
      // 41: lload 1
      // 42: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 3
      // 49: aload 0
      // 4a: bipush 2
      // 4b: aaload
      // 4c: checkcast a/pL
      // 4f: ldc2_w 3328311635775149223
      // 52: lload 1
      // 53: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: areturn
      // try (21 -> 25): 26 a/Pl
      // try (24 -> 32): 32 a/Pl
   }

   private static @Nullable pL F(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 10
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 6
      // 017: dup
      // 018: bipush 6
      // 01a: aaload
      // 01b: checkcast java/lang/Double
      // 01e: invokevirtual java/lang/Double.doubleValue ()D
      // 021: dstore 12
      // 023: pop
      // 024: getstatic a/f8.a J
      // 027: lload 6
      // 029: lxor
      // 02a: lstore 6
      // 02c: ldc2_w 7987902275145388413
      // 02f: lload 6
      // 031: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: aload 0
      // 037: bipush 0
      // 038: aaload
      // 039: checkcast a/LI
      // 03c: aload 0
      // 03d: bipush 1
      // 03e: aaload
      // 03f: checkcast java/lang/Double
      // 042: invokevirtual java/lang/Double.doubleValue ()D
      // 045: aload 0
      // 046: bipush 2
      // 047: aaload
      // 048: checkcast java/lang/Double
      // 04b: invokevirtual java/lang/Double.doubleValue ()D
      // 04e: aload 0
      // 04f: bipush 4
      // 050: aaload
      // 051: checkcast java/lang/Double
      // 054: invokevirtual java/lang/Double.doubleValue ()D
      // 057: dconst_1
      // 058: ldc2_w 7980901918701708390
      // 05b: lload 6
      // 05d: invokedynamic ä (Ljava/lang/Object;DDDDJJ)La/CFo; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: astore 15
      // 064: astore 14
      // 066: aload 15
      // 068: ldc2_w 7988114078290933220
      // 06b: lload 6
      // 06d: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: aload 14
      // 074: ifnull 0c2
      // 077: ldc2_w 1.0E-4
      // 07a: lconst_1
      // 07b: lload 6
      // 07d: lcmp
      // 07e: ifge 0c1
      // 081: dcmpg
      // 082: ifgt 0a0
      // 085: goto 093
      // 088: ldc2_w 7981812994009224951
      // 08b: lload 6
      // 08d: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aconst_null
      // 094: areturn
      // 095: ldc2_w 7981812994009224951
      // 098: lload 6
      // 09a: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aload 15
      // 0a2: ldc2_w 7987806059231022030
      // 0a5: lload 6
      // 0a7: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: aload 15
      // 0ae: ldc2_w 7988114078290933220
      // 0b1: lload 6
      // 0b3: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ddiv
      // 0b9: dconst_1
      // 0ba: dadd
      // 0bb: ldc2_w 0.5
      // 0be: dmul
      // 0bf: dload 10
      // 0c1: dmul
      // 0c2: dstore 16
      // 0c4: dconst_1
      // 0c5: aload 15
      // 0c7: ldc2_w 7980475581728451568
      // 0ca: lload 6
      // 0cc: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: aload 15
      // 0d3: ldc2_w 7988114078290933220
      // 0d6: lload 6
      // 0d8: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ddiv
      // 0de: dsub
      // 0df: ldc2_w 0.5
      // 0e2: dmul
      // 0e3: dload 12
      // 0e5: dmul
      // 0e6: dstore 18
      // 0e8: dload 16
      // 0ea: lconst_1
      // 0eb: lload 6
      // 0ed: lcmp
      // 0ee: ifgt 11a
      // 0f1: aload 14
      // 0f3: ifnull 11a
      // 0f6: invokestatic java/lang/Double.isFinite (D)Z
      // 0f9: ifeq 139
      // 0fc: goto 10a
      // 0ff: ldc2_w 7981812994009224951
      // 102: lload 6
      // 104: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: dload 18
      // 10c: goto 11a
      // 10f: ldc2_w 7981812994009224951
      // 112: lload 6
      // 114: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: invokestatic java/lang/Double.isFinite (D)Z
      // 11d: ifeq 139
      // 120: new a/pL
      // 123: dup
      // 124: dload 16
      // 126: dload 18
      // 128: invokespecial a/pL.<init> (DD)V
      // 12b: goto 13a
      // 12e: ldc2_w 7981812994009224951
      // 131: lload 6
      // 133: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: aconst_null
      // 13a: areturn
      // try (52 -> 65): 66 a/Pl
      // try (58 -> 72): 72 a/Pl
      // try (108 -> 117): 118 a/Pl
      // try (115 -> 123): 124 a/Pl
      // try (128 -> 136): 136 a/Pl
   }

   private static double B(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/pL
      // 11: astore 1
      // 12: dup
      // 13: bipush 3
      // 14: aaload
      // 15: checkcast a/pL
      // 18: astore 4
      // 1a: pop
      // 1b: getstatic a/f8.a J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: ldc2_w -7418274799617464661
      // 24: lload 2
      // 25: invokedynamic ¥ (JJ)[La/AY; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: aload 0
      // 2b: bipush 1
      // 2c: aaload
      // 2d: checkcast a/pL
      // 30: aload 1
      // 31: ldc2_w -7418184705978759376
      // 34: lload 2
      // 35: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 7
      // 3c: astore 6
      // 3e: aload 7
      // 40: aload 7
      // 42: ldc2_w -7417859680907640465
      // 45: lload 2
      // 46: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: dstore 8
      // 4d: dload 8
      // 4f: aload 6
      // 51: ifnull 96
      // 54: ldc2_w 1.0E-6
      // 57: lload 2
      // 58: lconst_0
      // 59: lcmp
      // 5a: iflt 95
      // 5d: dcmpg
      // 5e: ifge 7c
      // 61: goto 6e
      // 64: ldc2_w -7416482785700437727
      // 67: lload 2
      // 68: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: dconst_0
      // 6f: goto a1
      // 72: ldc2_w -7416482785700437727
      // 75: lload 2
      // 76: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 4
      // 7e: aload 1
      // 7f: ldc2_w -7418184705978759376
      // 82: lload 2
      // 83: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: aload 7
      // 8a: ldc2_w -7417859680907640465
      // 8d: lload 2
      // 8e: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: dload 8
      // 95: ddiv
      // 96: dconst_0
      // 97: dconst_1
      // 98: ldc2_w -7417355541401472846
      // 9b: lload 2
      // 9c: invokedynamic ¥ (DDDJJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: dstore 10
      // a3: aload 1
      // a4: aload 7
      // a6: dload 10
      // a8: ldc2_w -7415973141917747226
      // ab: lload 2
      // ac: invokedynamic ä (Ljava/lang/Object;DJJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: ldc2_w -7418044906568883302
      // b4: lload 2
      // b5: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: aload 4
      // bc: ldc2_w -7418184705978759376
      // bf: lload 2
      // c0: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: ldc2_w -7416617583440274131
      // c8: lload 2
      // c9: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=a/f8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: dreturn
      // try (41 -> 51): 52 a/Pl
      // try (44 -> 58): 58 a/Pl
   }

   static {
      a();
      long var0 = a ^ 119532935372708L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "Ð9Mv\u0002\u0002:°\u0005\u0087\t\u0088\u0097¸^Í\u0090\u001aMRõd\u000e\u0006\u0091\u001aÀí\u0095\u00885Ö";
      int var7 = "Ð9Mv\u0002\u0002:°\u0005\u0087\t\u0088\u0097¸^Í\u0090\u001aMRõd\u000e\u0006\u0091\u001aÀí\u0095\u00885Ö".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new ConcurrentHashMap();
                     B = a<"i">(26745, var0 ^ 3666692547257430565L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "%ØÀgæ\u0002½ãWè/ü¤VF\u0095";
                  var7 = "%ØÀgæ\u0002½ãWè/ü¤VF\u0095".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7649;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/f8", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/f8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 22;
         case 1 -> 59;
         case 2 -> 1;
         case 3 -> 33;
         case 4 -> 19;
         case 5 -> 50;
         case 6 -> 60;
         case 7 -> 14;
         case 8 -> 62;
         case 9 -> 29;
         case 10 -> 18;
         case 11 -> 5;
         case 12 -> 12;
         case 13 -> 40;
         case 14 -> 27;
         case 15 -> 25;
         case 16 -> 20;
         case 17 -> 37;
         case 18 -> 54;
         case 19 -> 2;
         case 20 -> 11;
         case 21 -> 49;
         case 22 -> 53;
         case 23 -> 55;
         case 24 -> 43;
         case 25 -> 36;
         case 26 -> 48;
         case 27 -> 47;
         case 28 -> 17;
         case 29 -> 15;
         case 30 -> 24;
         case 31 -> 34;
         case 32 -> 16;
         case 33 -> 26;
         case 34 -> 57;
         case 35 -> 13;
         case 36 -> 52;
         case 37 -> 10;
         case 38 -> 3;
         case 39 -> 21;
         case 40 -> 51;
         case 41 -> 45;
         case 42 -> 56;
         case 43 -> 41;
         case 44 -> 0;
         case 45 -> 8;
         case 46 -> 38;
         case 47 -> 58;
         case 48 -> 6;
         case 49 -> 39;
         case 50 -> 31;
         case 51 -> 30;
         case 52 -> 44;
         case 53 -> 7;
         case 54 -> 28;
         case 55 -> 46;
         case 56 -> 9;
         case 57 -> 42;
         case 58 -> 35;
         case 59 -> 23;
         case 60 -> 63;
         case 61 -> 32;
         case 62 -> 61;
         default -> 4;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "\u0003;\td";
      g[1] = "O\f\u001f#\tQ/";
      g[2] = ")hE\u0007";
      g[3] = double.class;
      h[3] = "java/lang/Double";
      g[4] = ":lN{";
      g[5] = "\u007f{Eb";
      g[6] = "&\" S";
      g[7] = "\u001aH\u0013";
      g[8] = "~Q|I\u0010\u0015";
      g[9] = "t;I2\f\u001d\u0001\u001bB=\u001dR`\u0015I6\u0019\b\u0014";
      g[10] = "o\u000e:d'";
      g[11] = "eBy3";
      g[12] = "8Hno";
      g[13] = "CMfS?$6mm\\.kWcfW*1#";
      g[14] = "o[=\u000fM \u001a{6\u0000\\o{u=\u000bX5\u000f";
      g[15] = boolean.class;
      h[15] = "java/lang/Boolean";
      g[16] = "7\u0017\f5";
      g[17] = "a\u007fF6)R\u0014_M98\u001duQF2<G\u0001";
      g[18] = "n^S\u000eS}\u001b~X\u0001B2zpS\nFh\u000e";
      g[19] = "\fK{\u0015otl";
      g[20] = "\u00149p\u000e";
      g[21] = "Hp\u0014F\u0012\u001c=P\u001fI\u0003S\\^\u0014B\u0007\t(";
      g[22] = "s\u000boP\u001b[\u0006+d_\n\u0014g%oT\u000eN\u0013";
      g[23] = "\u007f\u0015st\u00155\n5x{\u0004zk;sp\u0000 \u001f";
      g[24] = "\u0014QDwj t";
      g[25] = "\u0002wQ\u000f";
      g[26] = float.class;
      h[26] = "java/lang/Float";
      g[27] = "\u000b_\u0012gTu~\u007f\u0019hE:\u001fq\u0012cA`k";
      g[28] = "X9<f";
      g[29] = "4)Bc\u000eGA\tIl\u001f\b \u0007Bg\u001bRT";
      g[30] = "~!~A-{u.o\u000eLu~%kT";
      g[31] = "Kr\"\"\u0002\u001c\u001b3< 9#p!\"tU\u001b\n;aePbJ#(g\u0001\u001a\u001d<3v9";
      g[32] = "\u0013|AkQ Fh[hj\"FjX;\u0011\\\u0012wJ$\u0003cJ2\u001akj";
      g[33] = "yP\u000b_u]&\u000fS\u0016HB!\fMB3<$Y\b]vP,\u0010\u000f_H";
      g[34] = "t`sZ$9dwvK\u001ef\u0019dxF`9#toCq\u0003t`sZ$9dwvK\u001e";
      g[35] = "KB]r\u0018\"\u001b\u0003Cp#\u0012p\u0011]$O%\n\u000b\u001e5J\\I\u000eN4\\<K\u001fK3#";
      g[36] = "gxY?\u0011Q#$\u000bz!n[)[i\u0018\u001c&m\u0007;],gxY?\u0011Q#$\u000bz!";
      g[37] = "j_\\`Y#hNYg&?S\u0019Vk\\{+NIpMCj_\\`Y#hNYg&";
      g[38] = "j#\u001fW>r?7\u0005T\u0005tVm\u0016\u0005<>+)JWy\u000e";
      g[39] = "7SFHam5BCO\u001eJ\u000e\u0016QZgrn\u0014@_`\r4N_K&ucQDZ\u001e";
      g[40] = "\"Ao\fXer\u0000q\u000ece\u0019\u0012oZ\u000fbc\b,K\n\u001b#\u0010eI[ct\u000f~Xc";
      g[41] = "\u0005nno75\nb.\u007f]`C\u0007,n/w\u0002\u007f{q4f:";
      g[42] = "12 d_=as>fd\u001f\n3``\u0014~kl?8]C6p<f_?cd&ed*wob%\u0005/ls<[";
      g[43] = "\u0016&=c\r}Fg#a6J-u=5ZzWo~$_\u0003\u0014j.%Ic\u0016{+\"6";
      g[44] = ",p?ks&|,,#\u000b\u0002L,,?6p0y8%5K-\u007f;*fv0a$%\u000b";
      g[45] = "Cbz\u0007\b`\u0013#d\u00053Tx1zQ_g\u0002+9@Z\u001eB3pB\u000bf\u0015,kS3";
      g[46] = "\u001dlC`\u001erY0\u0011%.D\u007f\u0001\u00168\\u\u0019yA'Gd!";
      g[47] = "vrA\u0001T\u0006'l\u0012\u0005o9I/O\n\u0015N1xP\u0011\u0004vst\\\u0002W\u000e$kG\u0013oL(gT@\u0017\u001b7|ExU\u0017;o\u0016\u0000\u0002\b ~.G\u0006\u000e)\u007f\u0016H\nN9\u0015";
      g[48] = "\u0017I]\u0015*\u0006\r\u001d\u000bD\u0010\u001c}B\f\njC\u0005\u0015\u0013\u0011{{G\u0019\u001f\u0002(\u0003\u0010\u0006\u0004\u0013\u0010A\u001c\n\u0017@h\u0016\u0003\u0011\u0006x*\u001a\u000f\u0002U\u0000}\u0005\u0014\u0013m";
      g[49] = "_fI9\\A]wL>#_*\u001a\u0018!Q[^bO>JJf";
      g[50] = "M]{2ZC\t\u0001)wju\u001f0.j\u0018DIHyu\u0003Uq";
      g[51] = "M\u001b=\t\tt\u001dZ#\u000b2avH=_^s\fR~N[\nLJ7L\nr\u001bU,]2";
      g[52] = "\n\u001d`\u001fh]Z\\~\u001dSe1N`I?ZKT#X:#^_qI,YM]iAS";
      g[53] = "\\3\u0012Kb\\L$\u0017ZX\u000b1`\u0011G\"^I7\u000e\\3f\u000b;\u0002O`\u001e\\$\u0019^X\\P(\n\r \u000bO3\u001b55\u000fS$J\u000f%\u0018V5p";
      g[54] = "lQ5\u0014g\u0013<\u0010+\u0016\\0W\u00025B0\u0014-\u0018vS5mm\u0000?Qd\u0015:\u001f$@\\";
      g[55] = "#:%\bzmsf6@\u0002OCf6\\?;?3\"F<\u0000\"5!Io=?+>F\u0002";
      g[56] = "j\u0018f(\u0015d5G>a(K[\u0011ecX8:N:;\u0011";
      g[57] = "Wkz*\u00150G|\u007f;/x:oq6Q0\u0000\u007ff3@\n";
      g[58] = "\u0010&\u0002C,l\u00127\u0007DSr)`\bH)4Q7\u0017S8\f";
      g[59] = "\u0014\u0014 ak\u0005\t\u0016w(\u0007~v\u0018\"\u007fuXG\u0005 (<";
      g[60] = "\f\u000bg?\u0007w\\Jy=<`7\u0000acVf\tUpy\\\t\fE|jS7YTf`<";
      g[61] = "\f4\"nDWHhp+tK0c,%\u000e\u0012H43>\u001f*\f4\"nDWHhp+t";
      g[62] = "\u001bf=D\u001d:Nr'G&)'(+\u001d\u001b}[}?\u0007\u0018F";
      g[63] = "@* Ok`\u0010k>MPc{y \u0019<g\u0001cc\b9\u001e\u0016s:\u000ej$\u0006d?\u001fP";
      g[64] = "Rv}+rTOt*b\u001e;0$|6'UM` dbe\nyc#&\u001d]fx2\u001e\u0007^tc5/\u001a\\#*Y";
      g[65] = "ly{P}icu;@\u0017<\u000e\u00109Qe+khnN~:S";
      g[66] = "{LA\u00021c'\u001a\\z \u0019d\n\u0002\u001c+yg\u001eDz";
      g[67] = "\u0004:\u0016;\u0017d\u00198Ar{\u0014f6\u0014%\t9W+\u0016r@U\u0004:\u0016;\u0017d\u00198Ar{";
      g[68] = "tRmc}\u0012vChd\u00021M\u0017zq{\r-\u0015kt|rtRmc}\u0012vChd\u0002";
      g[69] = "]\u000e9j|&R\u0002yz\u0016s$g{kddZ\u001f,t\u007fub";
      g[70] = "k95\u0015K%i(0\u00124!R|\"\u0007M:2~3\u0002JEk95\u0015K%i(0\u00124";
      g[71] = "1J=DB~+\u001ek\u0015xx[Al[\u0002;#\u0016s@\u0013\u0003a\u001a\u007fS@{6\u0005dBx";
      g[72] = "E-v(S\u000fG<s/,\u000b|ha:U\u0010\u001cjp?RoF0o+\u0014\u0017\u0011/t:,";
      g[73] = "(o9<\u00137x3*tk>H35cRj5wi1\u0017Z";
      g[74] = "Ku\u0003Zh\u001aId\u0006]\u0017\u0004O\tRBe\u0000Jq\u0005]~\u0011r";
      g[75] = "\u000e\u000b.Wf\u0014QTv\u001e[\b?\u0002-\u001c+H^]rDb";
      g[76] = "\u00114Xy\u0002gUh\n<2QcY\r!@`\u0015!Z>[q-";
      g[77] = ">\u0001*'\u0010Sn@4%+f\u0005R*qGT\u007fHi`B-<M9aTM>\\<f+";
      g[78] = "\u007fi\r\u001ct\u000b/5\u001eT\f\u001e\u001f8T\u0017|[~g\u000bO5f#{\b\u00117\u001avo\u0012\u0012\f\u000fbdVRm\nyx\b,";
      g[79] = "z\"\"bL\u0014g u+ i\u0018p#\u007f\u0019\u0015e4\u007f-\\%$!!)\u0010X`}sl ";
      g[80] = "\u001aA\u0011,'W\nV\u0014=\u001d*wE\u001a0cWMU\r5rm";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, f8.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(2125411050539044L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2125411050539044L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(2125411050539044L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 255 && var8 != 'b' && var8 != 'm') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("a/f8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
