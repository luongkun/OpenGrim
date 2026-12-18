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

public class Qu {
   private static final int Z;
   private static final int f;
   private static final int j;
   private static final double T = 2.0E-15;
   private static final double v = 0.001;
   private final double z;
   private final double C;
   private final double p;
   private final double F;
   private final double Q;
   private final double i;
   private final double G;
   private final double N;
   private final double t;
   private final double[] M;
   private final double g;
   private final double S;
   private static final long a = odd.QN(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap k;
   private static final Map l;
   private static final Object[] m = new Object[40];
   private static final String[] n = new String[40];

   Qu(long var1, LS var3, LS var4) {
      var1 = a ^ var1;
      long var5 = var1 ^ 98284512161364L;
      super();
      double[] var7 = c<"i">(
         new Object[]{var5, new double[]{3.0, c<"þ">(var3, -2439434642778010126L, var1), -3.0, c<"þ">(var3, -2439110660545819738L, var1)}},
         -2439008360075578371L,
         var1
      );
      double[] var10000 = new double[b<"e">(23533, 5474505062463436084L ^ var1)];
      var10000[0] = 3.0;
      var10000[1] = c<"þ">(var3, -2439561185949615210L, var1);
      var10000[2] = -6.0;
      var10000[3] = c<"þ">(var3, -2439434642778010126L, var1);
      var10000[4] = 3.0;
      var10000[5] = c<"þ">(var3, -2439110660545819738L, var1);
      double[] var8 = c<"i">(new Object[]{var5, var10000}, -2439008360075578371L, var1);
      var10000 = new double[b<"e">(20819, 3584277917134225303L ^ var1)];
      var10000[0] = 1.0;
      var10000[1] = c<"þ">(var3, -2439520230017644912L, var1);
      var10000[2] = -1.0;
      var10000[3] = c<"þ">(var3, -2439110660545819738L, var1);
      var10000[4] = 3.0;
      var10000[5] = c<"þ">(var3, -2439434642778010126L, var1);
      var10000[b<"e">(23533, 5474505062463436084L ^ var1)] = -3.0;
      var10000[b<"e">(10796, 4718365482728457455L ^ var1)] = c<"þ">(var3, -2439561185949615210L, var1);
      double[] var9 = c<"i">(new Object[]{var5, var10000}, -2439008360075578371L, var1);
      this.z = var9[0];
      this.C = var9[1];
      this.p = var8[0];
      this.F = var8[1];
      this.Q = var7[0];
      this.i = var7[1];
      this.t = 3.0 * (c<"þ">(var4, -2439434642778010126L, var1) - c<"þ">(var4, -2439110660545819738L, var1));
      this.N = 3.0 * (c<"þ">(var4, -2439561185949615210L, var1) - 2.0 * c<"þ">(var4, -2439434642778010126L, var1) + c<"þ">(var4, -2439110660545819738L, var1));
      this.G = c<"þ">(var4, -2439520230017644912L, var1)
         - c<"þ">(var4, -2439110660545819738L, var1)
         + 3.0 * (c<"þ">(var4, -2439434642778010126L, var1) - c<"þ">(var4, -2439561185949615210L, var1));
      this.M = new double[b<"e">(716, 5393686674064288786L ^ var1)];
      int var10 = 0;

      try {
         while (var10 <= b<"e">(17274, 4046265015729057185L ^ var1)) {
            var10000 = this.M;
            double var10002 = var10 / 10.0;
            double var10003 = this.z;
            double var10004 = this.p;
            Object[] var10007 = new Object[]{null, null, null, this.Q};
            var10007[2] = var10004;
            var10007[1] = var10003;
            var10007[0] = var10002;
            var10000[var10] = c<"i">(var10007, -2437838456867682853L, var1);
            if (1L > var1) {
               return;
            }

            var10++;
         }
      } catch (Pl var11) {
         throw c<"i">(var11, -2437735192856090182L, var1);
      }

      this.g = 0.001 * Math.abs(c<"þ">(var3, -2439520230017644912L, var1) - c<"þ">(var3, -2439110660545819738L, var1));
      this.S = c<"þ">(var3, -2439110660545819738L, var1);
   }

   boolean c(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/Qu.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: aload 0
      // 013: getfield a/Qu.z D
      // 016: invokestatic java/lang/Double.isFinite (D)Z
      // 019: ifeq 0e2
      // 01c: aload 0
      // 01d: getfield a/Qu.C D
      // 020: invokestatic java/lang/Double.isFinite (D)Z
      // 023: ifeq 0e2
      // 026: goto 033
      // 029: ldc2_w -3281311975888509465
      // 02c: lload 2
      // 02d: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: aload 0
      // 034: getfield a/Qu.p D
      // 037: invokestatic java/lang/Double.isFinite (D)Z
      // 03a: ifeq 0e2
      // 03d: goto 04a
      // 040: ldc2_w -3281311975888509465
      // 043: lload 2
      // 044: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aload 0
      // 04b: getfield a/Qu.F D
      // 04e: invokestatic java/lang/Double.isFinite (D)Z
      // 051: ifeq 0e2
      // 054: goto 061
      // 057: ldc2_w -3281311975888509465
      // 05a: lload 2
      // 05b: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 0
      // 062: getfield a/Qu.Q D
      // 065: invokestatic java/lang/Double.isFinite (D)Z
      // 068: ifeq 0e2
      // 06b: goto 078
      // 06e: ldc2_w -3281311975888509465
      // 071: lload 2
      // 072: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 0
      // 079: getfield a/Qu.i D
      // 07c: invokestatic java/lang/Double.isFinite (D)Z
      // 07f: ifeq 0e2
      // 082: goto 08f
      // 085: ldc2_w -3281311975888509465
      // 088: lload 2
      // 089: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 0
      // 090: getfield a/Qu.G D
      // 093: invokestatic java/lang/Double.isFinite (D)Z
      // 096: ifeq 0e2
      // 099: goto 0a6
      // 09c: ldc2_w -3281311975888509465
      // 09f: lload 2
      // 0a0: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: getfield a/Qu.N D
      // 0aa: invokestatic java/lang/Double.isFinite (D)Z
      // 0ad: ifeq 0e2
      // 0b0: goto 0bd
      // 0b3: ldc2_w -3281311975888509465
      // 0b6: lload 2
      // 0b7: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: aload 0
      // 0be: getfield a/Qu.t D
      // 0c1: invokestatic java/lang/Double.isFinite (D)Z
      // 0c4: ifeq 0e2
      // 0c7: goto 0d4
      // 0ca: ldc2_w -3281311975888509465
      // 0cd: lload 2
      // 0ce: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: bipush 1
      // 0d5: goto 0e3
      // 0d8: ldc2_w -3281311975888509465
      // 0db: lload 2
      // 0dc: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: bipush 0
      // 0e3: istore 4
      // 0e5: iload 4
      // 0e7: lconst_0
      // 0e8: lload 2
      // 0e9: lcmp
      // 0ea: ifge 105
      // 0ed: ifeq 123
      // 0f0: aload 0
      // 0f1: getfield a/Qu.M [D
      // 0f4: sipush 17274
      // 0f7: ldc2_w 4046242911168815612
      // 0fa: lload 2
      // 0fb: lxor
      // 0fc: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: daload
      // 102: invokestatic java/lang/Double.isFinite (D)Z
      // 105: ifeq 123
      // 108: goto 115
      // 10b: ldc2_w -3281311975888509465
      // 10e: lload 2
      // 10f: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: bipush 1
      // 116: goto 124
      // 119: ldc2_w -3281311975888509465
      // 11c: lload 2
      // 11d: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: bipush 0
      // 124: ireturn
      // try (12 -> 20): 21 a/Pl
      // try (16 -> 29): 30 a/Pl
      // try (25 -> 38): 39 a/Pl
      // try (34 -> 47): 48 a/Pl
      // try (43 -> 56): 57 a/Pl
      // try (52 -> 65): 66 a/Pl
      // try (61 -> 74): 75 a/Pl
      // try (70 -> 83): 84 a/Pl
      // try (79 -> 90): 90 a/Pl
      // try (96 -> 112): 113 a/Pl
      // try (102 -> 119): 119 a/Pl
   }

   double X(Object[] var1) {
      double var2 = (Double)var1[0];
      long var4 = (Long)var1[1];
      double var6 = (Double)var1[2];
      var4 = a ^ var4;
      long var8 = var4 ^ 87437855326266L;
      double var10 = var2 - this.S;
      double var10004 = -this.S;
      Object[] var10007 = new Object[]{null, null, var10};
      var10007[1] = var10004;
      var10007[0] = var2;
      double var10003 = c<"i">(var10007, 4710348931471670543L, var4);
      Object[] var10006 = new Object[]{null, null, null, var6};
      var10006[2] = var10003;
      var10006[1] = var10;
      var10006[0] = var8;
      return c<"þ">(this, var10006, 4710499185907869701L, var4);
   }

   private double W(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 4
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 8
      // 017: dup
      // 018: bipush 0
      // 019: aaload
      // 01a: checkcast java/lang/Long
      // 01d: invokevirtual java/lang/Long.longValue ()J
      // 020: lstore 2
      // 021: dup
      // 022: bipush 2
      // 023: aaload
      // 024: checkcast java/lang/Double
      // 027: invokevirtual java/lang/Double.doubleValue ()D
      // 02a: dstore 6
      // 02c: pop
      // 02d: getstatic a/Qu.a J
      // 030: lload 2
      // 031: lxor
      // 032: lstore 2
      // 033: lload 2
      // 034: dup2
      // 035: ldc2_w 114860913303757
      // 038: lxor
      // 039: lstore 10
      // 03b: dup2
      // 03c: ldc2_w 121497519479290
      // 03f: lxor
      // 040: lstore 12
      // 042: dup2
      // 043: ldc2_w 66108834770940
      // 046: lxor
      // 047: lstore 14
      // 049: dup2
      // 04a: ldc2_w 69505427213879
      // 04d: lxor
      // 04e: lstore 16
      // 050: pop2
      // 051: ldc2_w 1042254224227394792
      // 054: lload 2
      // 055: invokedynamic i (JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: aload 0
      // 05b: dload 4
      // 05d: lload 14
      // 05f: bipush 2
      // 060: anewarray 4
      // 063: dup_x2
      // 064: dup_x2
      // 065: pop
      // 066: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 069: bipush 1
      // 06a: swap
      // 06b: aastore
      // 06c: dup_x2
      // 06d: dup_x2
      // 06e: pop
      // 06f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 072: bipush 0
      // 073: swap
      // 074: aastore
      // 075: ldc2_w 1042483138835658601
      // 078: lload 2
      // 079: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: istore 19
      // 080: istore 18
      // 082: iload 19
      // 084: i2d
      // 085: ldc2_w 10.0
      // 088: ddiv
      // 089: dstore 20
      // 08b: iload 19
      // 08d: bipush 1
      // 08e: iadd
      // 08f: i2d
      // 090: ldc2_w 10.0
      // 093: ddiv
      // 094: dstore 22
      // 096: iload 19
      // 098: ifle 117
      // 09b: aload 0
      // 09c: iload 18
      // 09e: ifeq 1bb
      // 0a1: dload 20
      // 0a3: dload 4
      // 0a5: dload 6
      // 0a7: lload 12
      // 0a9: bipush 4
      // 0aa: anewarray 4
      // 0ad: dup_x2
      // 0ae: dup_x2
      // 0af: pop
      // 0b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b3: bipush 3
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0bc: bipush 2
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x2
      // 0c0: dup_x2
      // 0c1: pop
      // 0c2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c5: bipush 1
      // 0c6: swap
      // 0c7: aastore
      // 0c8: dup_x2
      // 0c9: dup_x2
      // 0ca: pop
      // 0cb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ce: bipush 0
      // 0cf: swap
      // 0d0: aastore
      // 0d1: ldc2_w 1042192054491573287
      // 0d4: lload 2
      // 0d5: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: lconst_1
      // 0db: lload 2
      // 0dc: lcmp
      // 0dd: ifgt 11f
      // 0e0: iload 18
      // 0e2: ifeq 11f
      // 0e5: goto 0f2
      // 0e8: ldc2_w 1042127063596530151
      // 0eb: lload 2
      // 0ec: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: ifle 117
      // 0f5: goto 102
      // 0f8: ldc2_w 1042127063596530151
      // 0fb: lload 2
      // 0fc: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: iinc 19 -1
      // 105: iload 18
      // 107: dload 20
      // 109: dstore 22
      // 10b: iload 19
      // 10d: i2d
      // 10e: ldc2_w 10.0
      // 111: ddiv
      // 112: dstore 20
      // 114: ifne 096
      // 117: lconst_0
      // 118: lload 2
      // 119: lcmp
      // 11a: ifgt 1b4
      // 11d: iload 19
      // 11f: sipush 17645
      // 122: ldc2_w 7257309409199798906
      // 125: lload 2
      // 126: lxor
      // 127: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: if_icmpge 1b4
      // 12f: aload 0
      // 130: iload 18
      // 132: ifeq 1bb
      // 135: goto 142
      // 138: ldc2_w 1042127063596530151
      // 13b: lload 2
      // 13c: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: iload 18
      // 144: ifeq 1bb
      // 147: goto 154
      // 14a: ldc2_w 1042127063596530151
      // 14d: lload 2
      // 14e: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: dload 22
      // 156: dload 4
      // 158: dload 6
      // 15a: lload 12
      // 15c: bipush 4
      // 15d: anewarray 4
      // 160: dup_x2
      // 161: dup_x2
      // 162: pop
      // 163: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 166: bipush 3
      // 167: swap
      // 168: aastore
      // 169: dup_x2
      // 16a: dup_x2
      // 16b: pop
      // 16c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16f: bipush 2
      // 170: swap
      // 171: aastore
      // 172: dup_x2
      // 173: dup_x2
      // 174: pop
      // 175: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 178: bipush 1
      // 179: swap
      // 17a: aastore
      // 17b: dup_x2
      // 17c: dup_x2
      // 17d: pop
      // 17e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 181: bipush 0
      // 182: swap
      // 183: aastore
      // 184: ldc2_w 1042192054491573287
      // 187: lload 2
      // 188: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: ifge 1b4
      // 190: goto 19d
      // 193: ldc2_w 1042127063596530151
      // 196: lload 2
      // 197: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: iinc 19 1
      // 1a0: iload 18
      // 1a2: dload 22
      // 1a4: dstore 20
      // 1a6: iload 19
      // 1a8: bipush 1
      // 1a9: iadd
      // 1aa: i2d
      // 1ab: ldc2_w 10.0
      // 1ae: ddiv
      // 1af: dstore 22
      // 1b1: ifne 117
      // 1b4: lload 2
      // 1b5: lconst_0
      // 1b6: lcmp
      // 1b7: iflt 12f
      // 1ba: aload 0
      // 1bb: getfield a/Qu.M [D
      // 1be: iload 19
      // 1c0: bipush 1
      // 1c1: iadd
      // 1c2: daload
      // 1c3: aload 0
      // 1c4: getfield a/Qu.M [D
      // 1c7: iload 19
      // 1c9: daload
      // 1ca: dsub
      // 1cb: dstore 24
      // 1cd: dload 24
      // 1cf: iload 18
      // 1d1: ifeq 211
      // 1d4: dconst_0
      // 1d5: dcmpl
      // 1d6: ifle 20e
      // 1d9: goto 1e6
      // 1dc: ldc2_w 1042127063596530151
      // 1df: lload 2
      // 1e0: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: dload 20
      // 1e8: dload 22
      // 1ea: dload 20
      // 1ec: dsub
      // 1ed: dload 4
      // 1ef: aload 0
      // 1f0: getfield a/Qu.M [D
      // 1f3: iload 19
      // 1f5: daload
      // 1f6: dsub
      // 1f7: dload 24
      // 1f9: ddiv
      // 1fa: dconst_0
      // 1fb: dconst_1
      // 1fc: invokestatic java/lang/Math.clamp (DDD)D
      // 1ff: dmul
      // 200: dadd
      // 201: goto 217
      // 204: ldc2_w 1042127063596530151
      // 207: lload 2
      // 208: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: athrow
      // 20e: ldc2_w 0.5
      // 211: dload 20
      // 213: dload 22
      // 215: dadd
      // 216: dmul
      // 217: dstore 26
      // 219: bipush 0
      // 21a: istore 28
      // 21c: iload 28
      // 21e: bipush 4
      // 21f: if_icmpge 556
      // 222: dload 22
      // 224: dload 20
      // 226: lconst_1
      // 227: lload 2
      // 228: lcmp
      // 229: ifge 234
      // 22c: iload 18
      // 22e: ifeq 563
      // 231: dsub
      // 232: dload 8
      // 234: iload 18
      // 236: ifeq 563
      // 239: goto 246
      // 23c: ldc2_w 1042127063596530151
      // 23f: lload 2
      // 240: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: athrow
      // 246: dcmpl
      // 247: ifle 556
      // 24a: goto 257
      // 24d: ldc2_w 1042127063596530151
      // 250: lload 2
      // 251: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: athrow
      // 257: aload 0
      // 258: dload 26
      // 25a: dload 4
      // 25c: lload 10
      // 25e: dload 6
      // 260: bipush 4
      // 261: anewarray 4
      // 264: dup_x2
      // 265: dup_x2
      // 266: pop
      // 267: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 26a: bipush 3
      // 26b: swap
      // 26c: aastore
      // 26d: dup_x2
      // 26e: dup_x2
      // 26f: pop
      // 270: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 273: bipush 2
      // 274: swap
      // 275: aastore
      // 276: dup_x2
      // 277: dup_x2
      // 278: pop
      // 279: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 27c: bipush 1
      // 27d: swap
      // 27e: aastore
      // 27f: dup_x2
      // 280: dup_x2
      // 281: pop
      // 282: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 285: bipush 0
      // 286: swap
      // 287: aastore
      // 288: ldc2_w 1043003399964416188
      // 28b: lload 2
      // 28c: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: dstore 29
      // 293: aload 0
      // 294: lload 16
      // 296: dload 29
      // 298: dload 26
      // 29a: dload 4
      // 29c: dload 6
      // 29e: bipush 5
      // 29f: anewarray 4
      // 2a2: dup_x2
      // 2a3: dup_x2
      // 2a4: pop
      // 2a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a8: bipush 4
      // 2a9: swap
      // 2aa: aastore
      // 2ab: dup_x2
      // 2ac: dup_x2
      // 2ad: pop
      // 2ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b1: bipush 3
      // 2b2: swap
      // 2b3: aastore
      // 2b4: dup_x2
      // 2b5: dup_x2
      // 2b6: pop
      // 2b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ba: bipush 2
      // 2bb: swap
      // 2bc: aastore
      // 2bd: dup_x2
      // 2be: dup_x2
      // 2bf: pop
      // 2c0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2c3: bipush 1
      // 2c4: swap
      // 2c5: aastore
      // 2c6: dup_x2
      // 2c7: dup_x2
      // 2c8: pop
      // 2c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2cc: bipush 0
      // 2cd: swap
      // 2ce: aastore
      // 2cf: ldc2_w 1042333277464994081
      // 2d2: lload 2
      // 2d3: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: istore 31
      // 2da: iload 31
      // 2dc: iload 18
      // 2de: ifeq 300
      // 2e1: ifne 2fe
      // 2e4: goto 2f1
      // 2e7: ldc2_w 1042127063596530151
      // 2ea: lload 2
      // 2eb: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: athrow
      // 2f1: dload 26
      // 2f3: dreturn
      // 2f4: ldc2_w 1042127063596530151
      // 2f7: lload 2
      // 2f8: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: athrow
      // 2fe: iload 31
      // 300: ifge 312
      // 303: dload 26
      // 305: lconst_1
      // 306: lload 2
      // 307: lcmp
      // 308: ifge 318
      // 30b: dstore 20
      // 30d: iload 18
      // 30f: ifne 316
      // 312: dload 26
      // 314: dstore 22
      // 316: dload 22
      // 318: lload 2
      // 319: lconst_0
      // 31a: lcmp
      // 31b: iflt 326
      // 31e: iload 18
      // 320: ifeq 368
      // 323: dload 20
      // 325: dsub
      // 326: lload 2
      // 327: lconst_1
      // 328: lcmp
      // 329: ifle 363
      // 32c: dload 8
      // 32e: dcmpg
      // 32f: ifgt 34c
      // 332: goto 33f
      // 335: ldc2_w 1042127063596530151
      // 338: lload 2
      // 339: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: athrow
      // 33f: dload 26
      // 341: dreturn
      // 342: ldc2_w 1042127063596530151
      // 345: lload 2
      // 346: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: athrow
      // 34c: ldc2_w 3.0
      // 34f: aload 0
      // 350: getfield a/Qu.z D
      // 353: dmul
      // 354: dload 26
      // 356: dmul
      // 357: ldc2_w 2.0
      // 35a: aload 0
      // 35b: getfield a/Qu.p D
      // 35e: dmul
      // 35f: dadd
      // 360: dload 26
      // 362: dmul
      // 363: aload 0
      // 364: getfield a/Qu.Q D
      // 367: dadd
      // 368: dstore 32
      // 36a: dload 32
      // 36c: iload 18
      // 36e: lload 2
      // 36f: lconst_1
      // 370: lcmp
      // 371: iflt 3bb
      // 374: ifeq 3b9
      // 377: aload 0
      // 378: getfield a/Qu.g D
      // 37b: lconst_0
      // 37c: lload 2
      // 37d: lcmp
      // 37e: ifge 3ab
      // 381: dcmpl
      // 382: ifgt 3a4
      // 385: goto 392
      // 388: ldc2_w 1042127063596530151
      // 38b: lload 2
      // 38c: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: athrow
      // 392: iload 18
      // 394: ifne 556
      // 397: goto 3a4
      // 39a: ldc2_w 1042127063596530151
      // 39d: lload 2
      // 39e: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: athrow
      // 3a4: dload 26
      // 3a6: dload 29
      // 3a8: dload 32
      // 3aa: ddiv
      // 3ab: dsub
      // 3ac: goto 3b9
      // 3af: ldc2_w 1042127063596530151
      // 3b2: lload 2
      // 3b3: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: athrow
      // 3b9: iload 18
      // 3bb: ifeq 561
      // 3be: dstore 34
      // 3c0: dload 34
      // 3c2: lload 2
      // 3c3: lconst_0
      // 3c4: lcmp
      // 3c5: iflt 55e
      // 3c8: dload 20
      // 3ca: dcmpl
      // 3cb: ifle 556
      // 3ce: dload 34
      // 3d0: iload 18
      // 3d2: ifeq 42c
      // 3d5: goto 3e2
      // 3d8: ldc2_w 1042127063596530151
      // 3db: lload 2
      // 3dc: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: athrow
      // 3e2: dload 22
      // 3e4: lconst_1
      // 3e5: lload 2
      // 3e6: lcmp
      // 3e7: ifgt 41c
      // 3ea: dcmpg
      // 3eb: iflt 40d
      // 3ee: goto 3fb
      // 3f1: ldc2_w 1042127063596530151
      // 3f4: lload 2
      // 3f5: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fa: athrow
      // 3fb: iload 18
      // 3fd: ifne 556
      // 400: goto 40d
      // 403: ldc2_w 1042127063596530151
      // 406: lload 2
      // 407: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40c: athrow
      // 40d: ldc2_w 0.25
      // 410: dload 8
      // 412: dmul
      // 413: ldc2_w 2.0
      // 416: dload 34
      // 418: invokestatic java/lang/Math.ulp (D)D
      // 41b: dmul
      // 41c: invokestatic java/lang/Math.max (DD)D
      // 41f: goto 42c
      // 422: ldc2_w 1042127063596530151
      // 425: lload 2
      // 426: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42b: athrow
      // 42c: dstore 36
      // 42e: iload 18
      // 430: lconst_1
      // 431: lload 2
      // 432: lcmp
      // 433: ifgt 553
      // 436: ifeq 551
      // 439: dload 34
      // 43b: dload 26
      // 43d: dsub
      // 43e: invokestatic java/lang/Math.abs (D)D
      // 441: dload 36
      // 443: dcmpg
      // 444: ifgt 54a
      // 447: goto 454
      // 44a: ldc2_w 1042127063596530151
      // 44d: lload 2
      // 44e: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 453: athrow
      // 454: dload 34
      // 456: dload 36
      // 458: dsub
      // 459: dstore 38
      // 45b: dload 34
      // 45d: dload 36
      // 45f: dadd
      // 460: dstore 40
      // 462: dload 38
      // 464: dload 20
      // 466: iload 18
      // 468: ifeq 4f8
      // 46b: dcmpl
      // 46c: ifle 4e2
      // 46f: goto 47c
      // 472: ldc2_w 1042127063596530151
      // 475: lload 2
      // 476: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47b: athrow
      // 47c: aload 0
      // 47d: dload 38
      // 47f: dload 4
      // 481: dload 6
      // 483: lload 12
      // 485: bipush 4
      // 486: anewarray 4
      // 489: dup_x2
      // 48a: dup_x2
      // 48b: pop
      // 48c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48f: bipush 3
      // 490: swap
      // 491: aastore
      // 492: dup_x2
      // 493: dup_x2
      // 494: pop
      // 495: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 498: bipush 2
      // 499: swap
      // 49a: aastore
      // 49b: dup_x2
      // 49c: dup_x2
      // 49d: pop
      // 49e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4a1: bipush 1
      // 4a2: swap
      // 4a3: aastore
      // 4a4: dup_x2
      // 4a5: dup_x2
      // 4a6: pop
      // 4a7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4aa: bipush 0
      // 4ab: swap
      // 4ac: aastore
      // 4ad: ldc2_w 1042192054491573287
      // 4b0: lload 2
      // 4b1: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b6: lconst_0
      // 4b7: lload 2
      // 4b8: lcmp
      // 4b9: ifgt 4f9
      // 4bc: iload 18
      // 4be: ifeq 4f9
      // 4c1: goto 4ce
      // 4c4: ldc2_w 1042127063596530151
      // 4c7: lload 2
      // 4c8: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cd: athrow
      // 4ce: ifgt 4e2
      // 4d1: goto 4de
      // 4d4: ldc2_w 1042127063596530151
      // 4d7: lload 2
      // 4d8: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dd: athrow
      // 4de: dload 38
      // 4e0: dstore 20
      // 4e2: dload 40
      // 4e4: iload 18
      // 4e6: ifeq 54c
      // 4e9: dload 22
      // 4eb: goto 4f8
      // 4ee: ldc2_w 1042127063596530151
      // 4f1: lload 2
      // 4f2: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f7: athrow
      // 4f8: dcmpg
      // 4f9: ifge 54a
      // 4fc: aload 0
      // 4fd: dload 40
      // 4ff: dload 4
      // 501: dload 6
      // 503: lload 12
      // 505: bipush 4
      // 506: anewarray 4
      // 509: dup_x2
      // 50a: dup_x2
      // 50b: pop
      // 50c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50f: bipush 3
      // 510: swap
      // 511: aastore
      // 512: dup_x2
      // 513: dup_x2
      // 514: pop
      // 515: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 518: bipush 2
      // 519: swap
      // 51a: aastore
      // 51b: dup_x2
      // 51c: dup_x2
      // 51d: pop
      // 51e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 521: bipush 1
      // 522: swap
      // 523: aastore
      // 524: dup_x2
      // 525: dup_x2
      // 526: pop
      // 527: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 52a: bipush 0
      // 52b: swap
      // 52c: aastore
      // 52d: ldc2_w 1042192054491573287
      // 530: lload 2
      // 531: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 536: iflt 54a
      // 539: goto 546
      // 53c: ldc2_w 1042127063596530151
      // 53f: lload 2
      // 540: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 545: athrow
      // 546: dload 40
      // 548: dstore 22
      // 54a: dload 34
      // 54c: dstore 26
      // 54e: iinc 28 1
      // 551: iload 18
      // 553: ifne 21c
      // 556: lload 2
      // 557: lconst_1
      // 558: lcmp
      // 559: ifle 24a
      // 55c: dload 22
      // 55e: dload 20
      // 560: dsub
      // 561: dload 8
      // 563: dcmpg
      // 564: dup
      // 565: istore 42
      // 567: iload 18
      // 569: ifeq 5b6
      // 56c: ifgt 599
      // 56f: goto 57c
      // 572: ldc2_w 1042127063596530151
      // 575: lload 2
      // 576: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57b: athrow
      // 57c: iload 42
      // 57e: sipush 3332
      // 581: ldc2_w 6498788673266578324
      // 584: lload 2
      // 585: lxor
      // 586: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: ixor
      // 58c: istore 43
      // 58e: iload 18
      // 590: lload 2
      // 591: lconst_1
      // 592: lcmp
      // 593: ifle 8b6
      // 596: ifne 8a3
      // 599: iload 42
      // 59b: sipush 4963
      // 59e: ldc2_w 3942895887956045307
      // 5a1: lload 2
      // 5a2: lxor
      // 5a3: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a8: ixor
      // 5a9: goto 5b6
      // 5ac: ldc2_w 1042127063596530151
      // 5af: lload 2
      // 5b0: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b5: athrow
      // 5b6: istore 43
      // 5b8: iload 18
      // 5ba: ldc2_w 1674091403520688630
      // 5bd: lload 2
      // 5be: lcmp
      // 5bf: ifle 8b6
      // 5c2: ifne 8a3
      // 5c5: dload 26
      // 5c7: dload 20
      // 5c9: goto 5d6
      // 5cc: ldc2_w 1042127063596530151
      // 5cf: lload 2
      // 5d0: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d5: athrow
      // 5d6: dload 22
      // 5d8: invokestatic java/lang/Math.clamp (DDD)D
      // 5db: dreturn
      // 5dc: bipush 0
      // 5dd: istore 28
      // 5df: iload 28
      // 5e1: sipush 10473
      // 5e4: ldc2_w 3597910761082738298
      // 5e7: lload 2
      // 5e8: lxor
      // 5e9: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ee: if_icmpge 710
      // 5f1: dload 22
      // 5f3: lload 2
      // 5f4: ldc2_w 5509089493387724654
      // 5f7: lcmp
      // 5f8: ifge 603
      // 5fb: dload 20
      // 5fd: iload 18
      // 5ff: ifeq 5d6
      // 602: dsub
      // 603: dload 8
      // 605: dcmpl
      // 606: iload 18
      // 608: ifeq 729
      // 60b: ifle 710
      // 60e: goto 61b
      // 611: ldc2_w 1042127063596530151
      // 614: lload 2
      // 615: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61a: athrow
      // 61b: ldc2_w 0.5
      // 61e: dload 20
      // 620: dload 22
      // 622: dadd
      // 623: dmul
      // 624: dstore 29
      // 626: dload 29
      // 628: dload 20
      // 62a: dcmpg
      // 62b: iload 18
      // 62d: ifeq 729
      // 630: ifle 710
      // 633: goto 640
      // 636: ldc2_w 1042127063596530151
      // 639: lload 2
      // 63a: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63f: athrow
      // 640: dload 29
      // 642: dload 22
      // 644: dcmpl
      // 645: iload 18
      // 647: ifeq 6c8
      // 64a: goto 657
      // 64d: ldc2_w 1042127063596530151
      // 650: lload 2
      // 651: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 656: athrow
      // 657: iflt 681
      // 65a: goto 667
      // 65d: ldc2_w 1042127063596530151
      // 660: lload 2
      // 661: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 666: athrow
      // 667: iload 18
      // 669: lload 2
      // 66a: ldc2_w 4837002297155143858
      // 66d: lcmp
      // 66e: ifgt 713
      // 671: ifne 710
      // 674: goto 681
      // 677: ldc2_w 1042127063596530151
      // 67a: lload 2
      // 67b: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 680: athrow
      // 681: aload 0
      // 682: dload 29
      // 684: dload 4
      // 686: dload 6
      // 688: lload 12
      // 68a: bipush 4
      // 68b: anewarray 4
      // 68e: dup_x2
      // 68f: dup_x2
      // 690: pop
      // 691: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 694: bipush 3
      // 695: swap
      // 696: aastore
      // 697: dup_x2
      // 698: dup_x2
      // 699: pop
      // 69a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 69d: bipush 2
      // 69e: swap
      // 69f: aastore
      // 6a0: dup_x2
      // 6a1: dup_x2
      // 6a2: pop
      // 6a3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6a6: bipush 1
      // 6a7: swap
      // 6a8: aastore
      // 6a9: dup_x2
      // 6aa: dup_x2
      // 6ab: pop
      // 6ac: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6af: bipush 0
      // 6b0: swap
      // 6b1: aastore
      // 6b2: ldc2_w 1042192054491573287
      // 6b5: lload 2
      // 6b6: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bb: goto 6c8
      // 6be: ldc2_w 1042127063596530151
      // 6c1: lload 2
      // 6c2: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c7: athrow
      // 6c8: istore 31
      // 6ca: iload 31
      // 6cc: iload 18
      // 6ce: ifeq 6f0
      // 6d1: ifne 6ee
      // 6d4: goto 6e1
      // 6d7: ldc2_w 1042127063596530151
      // 6da: lload 2
      // 6db: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e0: athrow
      // 6e1: dload 29
      // 6e3: dreturn
      // 6e4: ldc2_w 1042127063596530151
      // 6e7: lload 2
      // 6e8: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ed: athrow
      // 6ee: iload 31
      // 6f0: ifge 704
      // 6f3: dload 29
      // 6f5: dstore 20
      // 6f7: lload 2
      // 6f8: ldc2_w 7838305058229686546
      // 6fb: lcmp
      // 6fc: ifgt 70b
      // 6ff: iload 18
      // 701: ifne 708
      // 704: dload 29
      // 706: dstore 22
      // 708: iinc 28 1
      // 70b: iload 18
      // 70d: ifne 5df
      // 710: getstatic a/Qu.h Z
      // 713: lload 2
      // 714: lconst_0
      // 715: lcmp
      // 716: iflt 770
      // 719: dup
      // 71a: lload 2
      // 71b: ldc2_w -1922804634685548099
      // 71e: lcmp
      // 71f: iflt 608
      // 722: iload 18
      // 724: ifeq 765
      // 727: istore 42
      // 729: ifne 749
      // 72c: iload 42
      // 72e: sipush 4564
      // 731: ldc2_w 8882719246547971921
      // 734: lload 2
      // 735: lconst_0
      // 736: lcmp
      // 737: iflt 8b0
      // 73a: lload 2
      // 73b: lxor
      // 73c: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 741: ixor
      // 742: istore 43
      // 744: iload 18
      // 746: ifne 8a3
      // 749: iload 42
      // 74b: sipush 30500
      // 74e: ldc2_w 6641123484490566075
      // 751: lload 2
      // 752: lxor
      // 753: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 758: goto 765
      // 75b: ldc2_w 1042127063596530151
      // 75e: lload 2
      // 75f: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 764: athrow
      // 765: ixor
      // 766: lconst_1
      // 767: lload 2
      // 768: lcmp
      // 769: ifge 8b6
      // 76c: istore 43
      // 76e: iload 18
      // 770: ifne 8a3
      // 773: dload 8
      // 775: dconst_0
      // 776: dcmpl
      // 777: lconst_0
      // 778: lload 2
      // 779: lcmp
      // 77a: ifgt 7e1
      // 77d: dup
      // 77e: iload 18
      // 780: ifeq 7d6
      // 783: goto 790
      // 786: ldc2_w 1042127063596530151
      // 789: lload 2
      // 78a: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78f: athrow
      // 790: istore 42
      // 792: lconst_0
      // 793: lload 2
      // 794: lcmp
      // 795: ifge 7bc
      // 798: ifeq 7ba
      // 79b: iload 42
      // 79d: sipush 31687
      // 7a0: ldc2_w 7439083852424348992
      // 7a3: lload 2
      // 7a4: ldc2_w -2689413198126331710
      // 7a7: lcmp
      // 7a8: iflt 8b0
      // 7ab: lload 2
      // 7ac: lxor
      // 7ad: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b2: ixor
      // 7b3: istore 43
      // 7b5: iload 18
      // 7b7: ifne 8a3
      // 7ba: iload 42
      // 7bc: sipush 7314
      // 7bf: ldc2_w 2727985931221066259
      // 7c2: lload 2
      // 7c3: lxor
      // 7c4: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c9: goto 7d6
      // 7cc: ldc2_w 1042127063596530151
      // 7cf: lload 2
      // 7d0: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d5: athrow
      // 7d6: ixor
      // 7d7: lconst_0
      // 7d8: lload 2
      // 7d9: lcmp
      // 7da: ifgt 8b6
      // 7dd: istore 43
      // 7df: iload 18
      // 7e1: ifne 8a3
      // 7e4: dload 22
      // 7e6: dload 20
      // 7e8: dsub
      // 7e9: dload 8
      // 7eb: dcmpg
      // 7ec: ldc2_w -2144146505988880232
      // 7ef: lload 2
      // 7f0: lcmp
      // 7f1: ifge 850
      // 7f4: dup
      // 7f5: iload 18
      // 7f7: ifeq 84b
      // 7fa: goto 807
      // 7fd: ldc2_w 1042127063596530151
      // 800: lload 2
      // 801: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 806: athrow
      // 807: istore 42
      // 809: lload 2
      // 80a: lconst_0
      // 80b: lcmp
      // 80c: iflt 831
      // 80f: ifle 82f
      // 812: iload 42
      // 814: sipush 6725
      // 817: ldc2_w 2165002181533754565
      // 81a: lload 2
      // 81b: lxor
      // 81c: lload 2
      // 81d: lconst_0
      // 81e: lcmp
      // 81f: ifle 8b0
      // 822: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 827: ixor
      // 828: istore 43
      // 82a: iload 18
      // 82c: ifne 8a3
      // 82f: iload 42
      // 831: sipush 19313
      // 834: ldc2_w 8876602903007540716
      // 837: lload 2
      // 838: lxor
      // 839: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83e: goto 84b
      // 841: ldc2_w 1042127063596530151
      // 844: lload 2
      // 845: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84a: athrow
      // 84b: ixor
      // 84c: istore 43
      // 84e: iload 18
      // 850: ifne 8a3
      // 853: new java/lang/AssertionError
      // 856: dup
      // 857: dload 20
      // 859: dload 22
      // 85b: dload 8
      // 85d: dstore 44
      // 85f: dstore 46
      // 861: dstore 48
      // 863: sipush 5316
      // 866: ldc2_w 5848583306825953239
      // 869: lload 2
      // 86a: lxor
      // 86b: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Qu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 870: dload 48
      // 872: sipush 25415
      // 875: ldc2_w 8464604329693681749
      // 878: lload 2
      // 879: lxor
      // 87a: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Qu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87f: dload 46
      // 881: sipush 4621
      // 884: ldc2_w 6881533842597407005
      // 887: lload 2
      // 888: lxor
      // 889: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Qu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88e: dload 44
      // 890: invokedynamic makeConcatWithConstants (Ljava/lang/String;DLjava/lang/String;DLjava/lang/String;D)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // 895: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 898: athrow
      // 899: ldc2_w 0.5
      // 89c: dload 20
      // 89e: dload 22
      // 8a0: dadd
      // 8a1: dmul
      // 8a2: dreturn
      // 8a3: iload 43
      // 8a5: iload 42
      // 8a7: ixor
      // 8a8: sipush 4963
      // 8ab: ldc2_w 3942895887956045307
      // 8ae: lload 2
      // 8af: lxor
      // 8b0: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b5: ixor
      // 8b6: tableswitch 46 0 7 -730 -29 -99 -753 -210 -323 -29 -29
      // 8e4: aconst_null
      // 8e5: athrow
      // try (89 -> 135): 136 a/Pl
      // try (92 -> 141): 142 a/Pl
      // try (161 -> 170): 171 a/Pl
      // try (167 -> 177): 178 a/Pl
      // try (175 -> 220): 221 a/Pl
      // try (253 -> 259): 260 a/Pl
      // try (256 -> 282): 282 a/Pl
      // try (297 -> 309): 310 a/Pl
      // try (305 -> 316): 317 a/Pl
      // try (407 -> 411): 412 a/Pl
      // try (410 -> 418): 418 a/Pl
      // try (434 -> 450): 451 a/Pl
      // try (441 -> 457): 457 a/Pl
      // try (478 -> 493): 494 a/Pl
      // try (485 -> 500): 501 a/Pl
      // try (498 -> 510): 511 a/Pl
      // try (518 -> 529): 530 a/Pl
      // try (526 -> 541): 542 a/Pl
      // try (534 -> 548): 549 a/Pl
      // try (546 -> 561): 562 a/Pl
      // try (567 -> 580): 581 a/Pl
      // try (593 -> 599): 600 a/Pl
      // try (597 -> 648): 649 a/Pl
      // try (604 -> 654): 655 a/Pl
      // try (661 -> 665): 666 a/Pl
      // try (671 -> 711): 712 a/Pl
      // try (734 -> 737): 738 a/Pl
      // try (750 -> 763): 764 a/Pl
      // try (769 -> 777): 778 a/Pl
      // try (802 -> 808): 809 a/Pl
      // try (819 -> 825): 826 a/Pl
      // try (824 -> 835): 836 a/Pl
      // try (830 -> 841): 842 a/Pl
      // try (840 -> 852): 853 a/Pl
      // try (846 -> 895): 896 a/Pl
      // try (901 -> 905): 906 a/Pl
      // try (904 -> 912): 912 a/Pl
      // try (957 -> 965): 966 a/Pl
      // try (976 -> 988): 989 a/Pl
      // try (1011 -> 1019): 1020 a/Pl
      // try (1030 -> 1044): 1045 a/Pl
      // try (1067 -> 1075): 1076 a/Pl
   }

   double e(Object[] var1) {
      double var2 = (Double)var1[0];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      double var10001 = this.G;
      double var10002 = this.N;
      Object[] var10005 = new Object[]{null, null, null, this.t};
      var10005[2] = var10002;
      var10005[1] = var10001;
      var10005[0] = var2;
      return c<"i">(var10005, 8019581996330333371L, var4);
   }

   double S(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: pop
      // 017: getstatic a/Qu.a J
      // 01a: lload 4
      // 01c: lxor
      // 01d: lstore 4
      // 01f: lload 4
      // 021: dup2
      // 022: ldc2_w 51999485750155
      // 025: lxor
      // 026: lstore 6
      // 028: pop2
      // 029: ldc2_w 1461583015133049899
      // 02c: lload 4
      // 02e: invokedynamic i (JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ldc2_w 3.0
      // 036: aload 0
      // 037: getfield a/Qu.z D
      // 03a: dmul
      // 03b: dload 2
      // 03c: dmul
      // 03d: ldc2_w 2.0
      // 040: aload 0
      // 041: getfield a/Qu.p D
      // 044: dmul
      // 045: dadd
      // 046: dload 2
      // 047: dmul
      // 048: aload 0
      // 049: getfield a/Qu.Q D
      // 04c: dadd
      // 04d: dstore 12
      // 04f: istore 11
      // 051: dload 12
      // 053: iload 11
      // 055: ifne 096
      // 058: dconst_0
      // 059: dcmpl
      // 05a: ifle 097
      // 05d: goto 06b
      // 060: ldc2_w 1461769848830813144
      // 063: lload 4
      // 065: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: ldc2_w 3.0
      // 06e: aload 0
      // 06f: getfield a/Qu.G D
      // 072: dmul
      // 073: dload 2
      // 074: dmul
      // 075: ldc2_w 2.0
      // 078: aload 0
      // 079: getfield a/Qu.N D
      // 07c: dmul
      // 07d: dadd
      // 07e: dload 2
      // 07f: dmul
      // 080: aload 0
      // 081: getfield a/Qu.t D
      // 084: dadd
      // 085: dload 12
      // 087: ddiv
      // 088: goto 096
      // 08b: ldc2_w 1461769848830813144
      // 08e: lload 4
      // 090: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: dreturn
      // 097: aload 0
      // 098: dload 2
      // 099: dload 2
      // 09a: dconst_0
      // 09b: dcmpl
      // 09c: iload 11
      // 09e: ifne 0b3
      // 0a1: ifle 0b6
      // 0a4: goto 0b2
      // 0a7: ldc2_w 1461769848830813144
      // 0aa: lload 4
      // 0ac: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: bipush 1
      // 0b3: goto 0b7
      // 0b6: bipush 0
      // 0b7: istore 8
      // 0b9: dstore 9
      // 0bb: lload 6
      // 0bd: dload 9
      // 0bf: iload 8
      // 0c1: bipush 3
      // 0c2: anewarray 4
      // 0c5: dup_x1
      // 0c6: swap
      // 0c7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0ca: bipush 2
      // 0cb: swap
      // 0cc: aastore
      // 0cd: dup_x2
      // 0ce: dup_x2
      // 0cf: pop
      // 0d0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d3: bipush 1
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x2
      // 0d7: dup_x2
      // 0d8: pop
      // 0d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dc: bipush 0
      // 0dd: swap
      // 0de: aastore
      // 0df: ldc2_w 1461439152107896410
      // 0e2: lload 4
      // 0e4: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: lconst_0
      // 0ea: lload 4
      // 0ec: lcmp
      // 0ed: ifgt 10c
      // 0f0: ldc2_w 1461329792132207355
      // 0f3: lload 4
      // 0f5: invokedynamic i (JJ)Z bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ifeq 11a
      // 0fd: iinc 11 1
      // 100: iload 11
      // 102: ldc2_w 1460363232916412598
      // 105: lload 4
      // 107: invokedynamic i (IJJ)V bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: goto 11a
      // 10f: ldc2_w 1461769848830813144
      // 112: lload 4
      // 114: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: dreturn
      // try (45 -> 51): 52 a/Pl
      // try (48 -> 74): 75 a/Pl
      // try (80 -> 88): 89 a/Pl
      // try (98 -> 139): 140 a/Pl
   }

   double g(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 84815065371951L;
      Object[] var10005 = new Object[]{null, null, false};
      var10005[1] = 0.0;
      var10005[0] = var4;
      return c<"þ">(this, var10005, -6130400460532973314L, var2);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private int s(Object[] var1) {
      long var4 = (Long)var1[1];
      double var2 = (Double)var1[0];
      var4 = a ^ var4;
      int var10000 = c<"i">(3357345568424054516L, var4);
      int var7 = 0;
      int var8 = b<"e">(17274, 4046288228837432604L ^ var4);
      int var6 = var10000;

      while (true) {
         if (var8 - var7 > 1) {
            var10000 = var7 + var8 >>> 1;
            if (var6 != 0) {
               break;
            }

            int var9 = var10000;

            label48: {
               label47: {
                  label46: {
                     label58: {
                        try {
                           double var17;
                           var10000 = (var17 = this.M[var9] - var2) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                           if (var6 != 0) {
                              break label46;
                           }

                           if (var10000 > 0) {
                              break label58;
                           }
                        } catch (Pl var12) {
                           throw c<"i">(var12, 3356899079131355399L, var4);
                        }

                        var10000 = var9;
                        if (0L > var4) {
                           break label48;
                        }

                        var7 = var9;

                        try {
                           if (var6 == 0) {
                              break label47;
                           }
                        } catch (Pl var11) {
                           throw c<"i">(var11, 3356899079131355399L, var4);
                        }
                     }

                     try {
                        var10000 = var9;
                     } catch (Pl var10) {
                        throw c<"i">(var10, 3356899079131355399L, var4);
                     }
                  }

                  var8 = var10000;
               }

               var10000 = var6;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         var10000 = var7;
         break;
      }

      return var10000;
   }

   private double M(Object[] var1) {
      double var4 = (Double)var1[1];
      long var6 = (Long)var1[2];
      double var2 = (Double)var1[0];
      double var8 = (Double)var1[3];
      var6 = a ^ var6;
      double var10001 = this.z;
      double var10002 = this.p;
      Object[] var10005 = new Object[]{null, null, null, this.Q};
      var10005[2] = var10002;
      var10005[1] = var10001;
      var10005[0] = var2;
      return c<"i">(var10005, 7036645364069513815L, var6) - var4 - var8;
   }

   private int V(Object[] var1) {
      long var8 = (Long)var1[3];
      double var2 = (Double)var1[0];
      double var6 = (Double)var1[2];
      double var4 = (Double)var1[1];
      var8 = a ^ var8;
      long var10 = var8 ^ 72777818584619L;
      long var12 = var8 ^ 23575975499985L;
      Object[] var10007 = new Object[]{null, null, null, var6};
      var10007[2] = var10;
      var10007[1] = var4;
      var10007[0] = var2;
      double var10002 = c<"þ">(this, var10007, -7449142525042962854L, var8);
      var10007 = new Object[]{null, null, null, null, var6};
      var10007[3] = var4;
      var10007[2] = var2;
      var10007[1] = var10002;
      var10007[0] = var12;
      return c<"þ">(this, var10007, -7453115640548214841L, var8);
   }

   private int D(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 6
      // 017: dup
      // 018: bipush 4
      // 019: aaload
      // 01a: checkcast java/lang/Double
      // 01d: invokevirtual java/lang/Double.doubleValue ()D
      // 020: dstore 10
      // 022: dup
      // 023: bipush 3
      // 024: aaload
      // 025: checkcast java/lang/Double
      // 028: invokevirtual java/lang/Double.doubleValue ()D
      // 02b: dstore 8
      // 02d: dup
      // 02e: bipush 0
      // 02f: aaload
      // 030: checkcast java/lang/Long
      // 033: invokevirtual java/lang/Long.longValue ()J
      // 036: lstore 2
      // 037: pop
      // 038: getstatic a/Qu.a J
      // 03b: lload 2
      // 03c: lxor
      // 03d: lstore 2
      // 03e: lload 2
      // 03f: dup2
      // 040: ldc2_w 40037528608790
      // 043: lxor
      // 044: lstore 12
      // 046: pop2
      // 047: ldc2_w 5718642540332560191
      // 04a: lload 2
      // 04b: invokedynamic i (JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: dload 6
      // 052: aload 0
      // 053: getfield a/Qu.z D
      // 056: invokestatic java/lang/Math.abs (D)D
      // 059: aload 0
      // 05a: getfield a/Qu.p D
      // 05d: invokestatic java/lang/Math.abs (D)D
      // 060: aload 0
      // 061: getfield a/Qu.Q D
      // 064: invokestatic java/lang/Math.abs (D)D
      // 067: bipush 4
      // 068: anewarray 4
      // 06b: dup_x2
      // 06c: dup_x2
      // 06d: pop
      // 06e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 071: bipush 3
      // 072: swap
      // 073: aastore
      // 074: dup_x2
      // 075: dup_x2
      // 076: pop
      // 077: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 07a: bipush 2
      // 07b: swap
      // 07c: aastore
      // 07d: dup_x2
      // 07e: dup_x2
      // 07f: pop
      // 080: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 083: bipush 1
      // 084: swap
      // 085: aastore
      // 086: dup_x2
      // 087: dup_x2
      // 088: pop
      // 089: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 08c: bipush 0
      // 08d: swap
      // 08e: aastore
      // 08f: ldc2_w 5718860059428000941
      // 092: lload 2
      // 093: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: dload 8
      // 09a: invokestatic java/lang/Math.abs (D)D
      // 09d: dadd
      // 09e: dstore 15
      // 0a0: istore 14
      // 0a2: ldc2_w 2.0E-15
      // 0a5: dload 15
      // 0a7: dmul
      // 0a8: dstore 17
      // 0aa: dload 4
      // 0ac: iload 14
      // 0ae: ifne 0d2
      // 0b1: dload 17
      // 0b3: dcmpl
      // 0b4: ifle 0d0
      // 0b7: goto 0c4
      // 0ba: ldc2_w 5718756769613068492
      // 0bd: lload 2
      // 0be: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: bipush 1
      // 0c5: ireturn
      // 0c6: ldc2_w 5718756769613068492
      // 0c9: lload 2
      // 0ca: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: dload 4
      // 0d2: dload 17
      // 0d4: dneg
      // 0d5: dcmpg
      // 0d6: iload 14
      // 0d8: ifne 131
      // 0db: ifge 0f7
      // 0de: goto 0eb
      // 0e1: ldc2_w 5718756769613068492
      // 0e4: lload 2
      // 0e5: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: bipush -1
      // 0ec: ireturn
      // 0ed: ldc2_w 5718756769613068492
      // 0f0: lload 2
      // 0f1: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 0
      // 0f8: lload 12
      // 0fa: dload 6
      // 0fc: dload 8
      // 0fe: dload 10
      // 100: bipush 4
      // 101: anewarray 4
      // 104: dup_x2
      // 105: dup_x2
      // 106: pop
      // 107: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10a: bipush 3
      // 10b: swap
      // 10c: aastore
      // 10d: dup_x2
      // 10e: dup_x2
      // 10f: pop
      // 110: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 113: bipush 2
      // 114: swap
      // 115: aastore
      // 116: dup_x2
      // 117: dup_x2
      // 118: pop
      // 119: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11c: bipush 1
      // 11d: swap
      // 11e: aastore
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 125: bipush 0
      // 126: swap
      // 127: aastore
      // 128: ldc2_w 5715887156875469811
      // 12b: lload 2
      // 12c: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ireturn
      // try (97 -> 103): 104 a/Pl
      // try (100 -> 110): 110 a/Pl
      // try (115 -> 121): 122 a/Pl
      // try (120 -> 128): 128 a/Pl
   }

   private int c(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 8
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Double
      // 01c: invokevirtual java/lang/Double.doubleValue ()D
      // 01f: dstore 6
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast java/lang/Double
      // 027: invokevirtual java/lang/Double.doubleValue ()D
      // 02a: dstore 4
      // 02c: pop
      // 02d: getstatic a/Qu.a J
      // 030: lload 2
      // 031: lxor
      // 032: lstore 2
      // 033: ldc2_w 2330282649149161525
      // 036: lload 2
      // 037: invokedynamic i (JJ)I bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: aload 0
      // 03d: getfield a/Qu.z D
      // 040: dstore 11
      // 042: istore 10
      // 044: aload 0
      // 045: getfield a/Qu.C D
      // 048: dstore 13
      // 04a: bipush 0
      // 04b: istore 15
      // 04d: iload 15
      // 04f: bipush 3
      // 050: if_icmpge 170
      // 053: iload 15
      // 055: iload 10
      // 057: lload 2
      // 058: lconst_0
      // 059: lcmp
      // 05a: iflt 17b
      // 05d: ifne 17a
      // 060: iload 10
      // 062: lload 2
      // 063: ldc2_w -7516989780435099673
      // 066: lcmp
      // 067: iflt 09e
      // 06a: ifne 09d
      // 06d: goto 07a
      // 070: ldc2_w 2330465841782118342
      // 073: lload 2
      // 074: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: ifne 09b
      // 07d: goto 08a
      // 080: ldc2_w 2330465841782118342
      // 083: lload 2
      // 084: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 0
      // 08b: getfield a/Qu.p D
      // 08e: goto 0b5
      // 091: ldc2_w 2330465841782118342
      // 094: lload 2
      // 095: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: iload 15
      // 09d: bipush 1
      // 09e: if_icmpne 0b2
      // 0a1: aload 0
      // 0a2: getfield a/Qu.Q D
      // 0a5: goto 0b5
      // 0a8: ldc2_w 2330465841782118342
      // 0ab: lload 2
      // 0ac: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: dload 6
      // 0b4: dneg
      // 0b5: dstore 16
      // 0b7: iload 15
      // 0b9: lconst_0
      // 0ba: lload 2
      // 0bb: lcmp
      // 0bc: ifgt 0e7
      // 0bf: iload 10
      // 0c1: ifne 0e7
      // 0c4: ifne 0e5
      // 0c7: goto 0d4
      // 0ca: ldc2_w 2330465841782118342
      // 0cd: lload 2
      // 0ce: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: getfield a/Qu.F D
      // 0d8: goto 0ff
      // 0db: ldc2_w 2330465841782118342
      // 0de: lload 2
      // 0df: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: iload 15
      // 0e7: bipush 1
      // 0e8: if_icmpne 0fc
      // 0eb: aload 0
      // 0ec: getfield a/Qu.i D
      // 0ef: goto 0ff
      // 0f2: ldc2_w 2330465841782118342
      // 0f5: lload 2
      // 0f6: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: dload 8
      // 0fe: dneg
      // 0ff: dstore 18
      // 101: iload 10
      // 103: dload 11
      // 105: dload 4
      // 107: dmul
      // 108: dstore 20
      // 10a: dload 11
      // 10c: dload 4
      // 10e: dload 20
      // 110: dneg
      // 111: invokestatic java/lang/Math.fma (DDD)D
      // 114: dload 13
      // 116: dload 4
      // 118: dmul
      // 119: dadd
      // 11a: dstore 22
      // 11c: dload 20
      // 11e: dload 16
      // 120: dadd
      // 121: dstore 24
      // 123: dload 20
      // 125: dload 16
      // 127: dload 24
      // 129: bipush 3
      // 12a: anewarray 4
      // 12d: dup_x2
      // 12e: dup_x2
      // 12f: pop
      // 130: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 133: bipush 2
      // 134: swap
      // 135: aastore
      // 136: dup_x2
      // 137: dup_x2
      // 138: pop
      // 139: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13c: bipush 1
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x2
      // 140: dup_x2
      // 141: pop
      // 142: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 145: bipush 0
      // 146: swap
      // 147: aastore
      // 148: ldc2_w 2331058638220631048
      // 14b: lload 2
      // 14c: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: dload 22
      // 153: dadd
      // 154: dload 18
      // 156: dadd
      // 157: dstore 26
      // 159: dload 24
      // 15b: dload 26
      // 15d: dadd
      // 15e: dstore 11
      // 160: dload 26
      // 162: dload 11
      // 164: dload 24
      // 166: dsub
      // 167: dsub
      // 168: dstore 13
      // 16a: iinc 15 1
      // 16d: ifeq 04d
      // 170: lload 2
      // 171: lconst_1
      // 172: lcmp
      // 173: ifle 053
      // 176: dload 11
      // 178: dconst_0
      // 179: dcmpl
      // 17a: dup
      // 17b: istore 28
      // 17d: iload 10
      // 17f: ifne 1cc
      // 182: ifeq 1af
      // 185: goto 192
      // 188: ldc2_w 2330465841782118342
      // 18b: lload 2
      // 18c: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: iload 28
      // 194: sipush 10778
      // 197: ldc2_w 9087050101765143214
      // 19a: lload 2
      // 19b: lxor
      // 19c: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ixor
      // 1a2: istore 29
      // 1a4: iload 10
      // 1a6: lload 2
      // 1a7: lconst_0
      // 1a8: lcmp
      // 1a9: ifle 2f8
      // 1ac: ifeq 2e5
      // 1af: iload 28
      // 1b1: sipush 13747
      // 1b4: ldc2_w 2837444976719488272
      // 1b7: lload 2
      // 1b8: lxor
      // 1b9: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ixor
      // 1bf: goto 1cc
      // 1c2: ldc2_w 2330465841782118342
      // 1c5: lload 2
      // 1c6: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: athrow
      // 1cc: istore 29
      // 1ce: iload 10
      // 1d0: lload 2
      // 1d1: ldc2_w 7731876970477791742
      // 1d4: lcmp
      // 1d5: ifgt 2f8
      // 1d8: ifeq 2e5
      // 1db: dload 11
      // 1dd: dconst_0
      // 1de: dcmpl
      // 1df: iload 10
      // 1e1: ifne 23f
      // 1e4: ldc2_w -9058356551649557969
      // 1e7: lload 2
      // 1e8: lcmp
      // 1e9: ifge 243
      // 1ec: goto 1f9
      // 1ef: ldc2_w 2330465841782118342
      // 1f2: lload 2
      // 1f3: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: athrow
      // 1f9: dup
      // 1fa: lconst_0
      // 1fb: lload 2
      // 1fc: lcmp
      // 1fd: ifgt 231
      // 200: istore 28
      // 202: ifle 222
      // 205: iload 28
      // 207: sipush 25333
      // 20a: ldc2_w 971177853598413378
      // 20d: lload 2
      // 20e: lconst_0
      // 20f: lload 2
      // 210: lcmp
      // 211: ifge 2f1
      // 214: lxor
      // 215: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ixor
      // 21b: istore 29
      // 21d: iload 10
      // 21f: ifeq 2e5
      // 222: iload 28
      // 224: sipush 3715
      // 227: ldc2_w 8323939372075736632
      // 22a: lload 2
      // 22b: lxor
      // 22c: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: ixor
      // 232: goto 23f
      // 235: ldc2_w 2330465841782118342
      // 238: lload 2
      // 239: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: athrow
      // 23f: istore 29
      // 241: iload 10
      // 243: lconst_1
      // 244: lload 2
      // 245: lcmp
      // 246: ifge 2f8
      // 249: ifeq 2e5
      // 24c: bipush 1
      // 24d: goto 25b
      // 250: ldc2_w 2330465841782118342
      // 253: lload 2
      // 254: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: athrow
      // 25a: bipush -1
      // 25b: ireturn
      // 25c: dload 13
      // 25e: dconst_0
      // 25f: iload 10
      // 261: ifne 286
      // 264: dcmpl
      // 265: ifle 283
      // 268: goto 275
      // 26b: ldc2_w 2330465841782118342
      // 26e: lload 2
      // 26f: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: athrow
      // 275: bipush 1
      // 276: goto 2e4
      // 279: ldc2_w 2330465841782118342
      // 27c: lload 2
      // 27d: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: athrow
      // 283: dload 13
      // 285: dconst_0
      // 286: dcmpg
      // 287: lconst_1
      // 288: lload 2
      // 289: lcmp
      // 28a: ifgt 2dc
      // 28d: dup
      // 28e: iload 10
      // 290: ifne 2d7
      // 293: istore 28
      // 295: lload 2
      // 296: lconst_0
      // 297: lcmp
      // 298: iflt 2bd
      // 29b: ifge 2bb
      // 29e: iload 28
      // 2a0: sipush 31246
      // 2a3: ldc2_w 5953829102739303101
      // 2a6: lload 2
      // 2a7: lxor
      // 2a8: lconst_0
      // 2a9: lload 2
      // 2aa: lcmp
      // 2ab: ifge 2f2
      // 2ae: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: ixor
      // 2b4: istore 29
      // 2b6: iload 10
      // 2b8: ifeq 2e5
      // 2bb: iload 28
      // 2bd: sipush 7875
      // 2c0: ldc2_w 4930133887972626046
      // 2c3: lload 2
      // 2c4: lxor
      // 2c5: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: goto 2d7
      // 2cd: ldc2_w 2330465841782118342
      // 2d0: lload 2
      // 2d1: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: athrow
      // 2d7: ixor
      // 2d8: istore 29
      // 2da: iload 10
      // 2dc: ifeq 2e5
      // 2df: bipush -1
      // 2e0: goto 2e4
      // 2e3: bipush 0
      // 2e4: ireturn
      // 2e5: iload 29
      // 2e7: iload 28
      // 2e9: ixor
      // 2ea: sipush 7875
      // 2ed: ldc2_w 4930133887972626046
      // 2f0: lload 2
      // 2f1: lxor
      // 2f2: invokedynamic e (IJ)I bsm=a/Qu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: ixor
      // 2f8: tableswitch 40 0 5 -21 -172 -285 -158 -156 -25
      // 320: aconst_null
      // 321: athrow
      // try (45 -> 58): 59 a/Pl
      // try (52 -> 64): 65 a/Pl
      // try (63 -> 72): 72 a/Pl
      // try (77 -> 82): 82 a/Pl
      // try (89 -> 97): 98 a/Pl
      // try (96 -> 105): 105 a/Pl
      // try (110 -> 115): 115 a/Pl
      // try (196 -> 199): 200 a/Pl
      // try (212 -> 225): 226 a/Pl
      // try (231 -> 242): 247 a/Pl
      // try (270 -> 279): 280 a/Pl
      // try (285 -> 293): 293 a/Pl
      // try (299 -> 305): 306 a/Pl
      // try (303 -> 312): 312 a/Pl
      // try (344 -> 352): 353 a/Pl
   }

   private static double t(Object[] var0) {
      double var5 = (Double)var0[2];
      double var1 = (Double)var0[0];
      double var3 = (Double)var0[1];
      double var7 = var5 - var1;
      return var1 - (var5 - var7) + (var3 - var7);
   }

   private static double J(Object[] var0) {
      double var5 = (Double)var0[2];
      double var1 = (Double)var0[0];
      double var7 = (Double)var0[3];
      double var3 = (Double)var0[1];
      return ((var3 * var1 + var5) * var1 + var7) * var1;
   }

   private double K(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 3
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Boolean
      // 01c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01f: istore 2
      // 020: pop
      // 021: getstatic a/Qu.a J
      // 024: lload 3
      // 025: lxor
      // 026: lstore 3
      // 027: ldc2_w 3.0
      // 02a: aload 0
      // 02b: getfield a/Qu.z D
      // 02e: dmul
      // 02f: dload 5
      // 031: dmul
      // 032: ldc2_w 2.0
      // 035: aload 0
      // 036: getfield a/Qu.p D
      // 039: dmul
      // 03a: dadd
      // 03b: dload 5
      // 03d: dmul
      // 03e: aload 0
      // 03f: getfield a/Qu.Q D
      // 042: dadd
      // 043: dstore 7
      // 045: ldc2_w 6.0
      // 048: aload 0
      // 049: getfield a/Qu.z D
      // 04c: dmul
      // 04d: dload 5
      // 04f: dmul
      // 050: ldc2_w 2.0
      // 053: aload 0
      // 054: getfield a/Qu.p D
      // 057: dmul
      // 058: dadd
      // 059: dstore 9
      // 05b: ldc2_w 6.0
      // 05e: aload 0
      // 05f: getfield a/Qu.z D
      // 062: dmul
      // 063: dstore 11
      // 065: ldc2_w 3.0
      // 068: aload 0
      // 069: getfield a/Qu.G D
      // 06c: dmul
      // 06d: dload 5
      // 06f: dmul
      // 070: ldc2_w 2.0
      // 073: aload 0
      // 074: getfield a/Qu.N D
      // 077: dmul
      // 078: dadd
      // 079: dload 5
      // 07b: dmul
      // 07c: aload 0
      // 07d: getfield a/Qu.t D
      // 080: dadd
      // 081: dstore 13
      // 083: ldc2_w 6.0
      // 086: aload 0
      // 087: getfield a/Qu.G D
      // 08a: dmul
      // 08b: dload 5
      // 08d: dmul
      // 08e: ldc2_w 2.0
      // 091: aload 0
      // 092: getfield a/Qu.N D
      // 095: dmul
      // 096: dadd
      // 097: dstore 15
      // 099: ldc2_w 6.0
      // 09c: aload 0
      // 09d: getfield a/Qu.G D
      // 0a0: dmul
      // 0a1: dstore 17
      // 0a3: dload 7
      // 0a5: dconst_0
      // 0a6: dcmpl
      // 0a7: ifle 0b7
      // 0aa: bipush 1
      // 0ab: istore 19
      // 0ad: lconst_0
      // 0ae: lload 3
      // 0af: dload 7
      // 0b1: dstore 20
      // 0b3: lcmp
      // 0b4: iflt 0f1
      // 0b7: dload 9
      // 0b9: dconst_0
      // 0ba: lload 3
      // 0bb: lconst_1
      // 0bc: lcmp
      // 0bd: ifle 0dc
      // 0c0: dcmpl
      // 0c1: ifeq 0d1
      // 0c4: bipush 2
      // 0c5: istore 19
      // 0c7: lload 3
      // 0c8: dload 9
      // 0ca: dstore 20
      // 0cc: lconst_1
      // 0cd: lcmp
      // 0ce: ifgt 0f1
      // 0d1: dload 11
      // 0d3: lload 3
      // 0d4: ldc2_w -6092359960181965358
      // 0d7: lcmp
      // 0d8: ifle 0f0
      // 0db: dconst_0
      // 0dc: dcmpl
      // 0dd: ifeq 0ed
      // 0e0: bipush 3
      // 0e1: istore 19
      // 0e3: lload 3
      // 0e4: dload 11
      // 0e6: dstore 20
      // 0e8: lconst_0
      // 0e9: lcmp
      // 0ea: ifge 0f1
      // 0ed: ldc2_w NaN
      // 0f0: dreturn
      // 0f1: dload 13
      // 0f3: dconst_0
      // 0f4: lload 3
      // 0f5: lconst_0
      // 0f6: lcmp
      // 0f7: ifle 110
      // 0fa: dcmpl
      // 0fb: ifeq 10d
      // 0fe: bipush 1
      // 0ff: istore 22
      // 101: lload 3
      // 102: dload 13
      // 104: dstore 23
      // 106: ldc2_w -5999305129583244151
      // 109: lcmp
      // 10a: ifge 145
      // 10d: dload 15
      // 10f: dconst_0
      // 110: lload 3
      // 111: lconst_1
      // 112: lcmp
      // 113: iflt 132
      // 116: dcmpl
      // 117: ifeq 127
      // 11a: bipush 2
      // 11b: istore 22
      // 11d: lload 3
      // 11e: dload 15
      // 120: dstore 23
      // 122: lconst_1
      // 123: lcmp
      // 124: ifgt 145
      // 127: dload 17
      // 129: ldc2_w 3832378095625063538
      // 12c: lload 3
      // 12d: lcmp
      // 12e: iflt 144
      // 131: dconst_0
      // 132: dcmpl
      // 133: ifeq 143
      // 136: bipush 3
      // 137: istore 22
      // 139: lload 3
      // 13a: dload 17
      // 13c: dstore 23
      // 13e: lconst_1
      // 13f: lcmp
      // 140: ifgt 145
      // 143: dconst_0
      // 144: dreturn
      // 145: iload 22
      // 147: lconst_0
      // 148: lload 3
      // 149: lcmp
      // 14a: ifgt 160
      // 14d: iload 19
      // 14f: if_icmple 15e
      // 152: dconst_0
      // 153: dreturn
      // 154: ldc2_w -5702027297119582385
      // 157: lload 3
      // 158: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: iload 22
      // 160: lconst_0
      // 161: lload 3
      // 162: lcmp
      // 163: ifge 17c
      // 166: iload 19
      // 168: if_icmpne 17b
      // 16b: dload 23
      // 16d: dload 20
      // 16f: ddiv
      // 170: dreturn
      // 171: ldc2_w -5702027297119582385
      // 174: lload 3
      // 175: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: iload 2
      // 17c: lconst_1
      // 17d: lload 3
      // 17e: lcmp
      // 17f: ifge 18c
      // 182: ifeq 1aa
      // 185: iload 19
      // 187: iload 22
      // 189: iadd
      // 18a: bipush 2
      // 18b: irem
      // 18c: ifeq 1aa
      // 18f: goto 19c
      // 192: ldc2_w -5702027297119582385
      // 195: lload 3
      // 196: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: athrow
      // 19c: ldc2_w NaN
      // 19f: dreturn
      // 1a0: ldc2_w -5702027297119582385
      // 1a3: lload 3
      // 1a4: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qu.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: dload 23
      // 1ac: invokestatic java/lang/Math.signum (D)D
      // 1af: dload 20
      // 1b1: invokestatic java/lang/Math.signum (D)D
      // 1b4: dmul
      // 1b5: ldc2_w Infinity
      // 1b8: dmul
      // 1b9: dreturn
      // try (188 -> 197): 197 a/Pl
      // try (201 -> 212): 212 a/Pl
      // try (216 -> 228): 229 a/Pl
      // try (222 -> 235): 235 a/Pl
   }

   private static double[] K(Object... var0) {
      double[] var3 = (double[])var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      double var4 = 0.0;
      double var6 = 0.0;
      byte var8 = 0;

      double[] var10000;
      while (true) {
         if (var8 < var3.length) {
            var10000 = var3;
            if (var1 <= -7371207355811672961L) {
               break;
            }

            double var9 = var3[var8];
            double var11 = var3[var8 + 1];
            double var13 = var9 * var11;
            long var23;
            int var22 = (var23 = var1 - 1L) == 0L ? 0 : (var23 < 0L ? -1 : 1);
            double var15 = Math.fma(var9, var11, -var13);
            double var17 = var4 + var13;
            Object[] var10005 = new Object[]{null, null, var17};
            var10005[1] = var13;
            var10005[0] = var4;
            double var19 = c<"i">(var10005, 4570483242322756412L, var1) + var6 + var15;
            var4 = var17 + var19;
            var6 = var19 - (var4 - var17);
            var8 += 2;
            if (var22 >= 0) {
               continue;
            }
         }

         var10000 = new double[]{var4, var6};
         break;
      }

      return var10000;
   }

   static {
      a();
      long var11 = a ^ 28740408791228L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[3];
      int var18 = 0;
      String var17 = "\u0097D\u0083\u0005ÍDgpÐ\u0097ÛÍ¤möq\u0018¨×øz\u009atCµ<ÖÔ°ÕÄÂ1\u0082\u0002¶¦}ß}ï(¿\u009fq;%i\u007fÕzµè\\\u008fJ\u0000\u0098\u0000\\TÛÞöõ3\u000e§\u001d\"\u008eß÷\u0080K¬R+¢½\u0096ª";
      int var19 = "\u0097D\u0083\u0005ÍDgpÐ\u0097ÛÍ¤möq\u0018¨×øz\u009atCµ<ÖÔ°ÕÄÂ1\u0082\u0002¶¦}ß}ï(¿\u009fq;%i\u007fÕzµè\\\u008fJ\u0000\u0098\u0000\\TÛÞöõ3\u000e§\u001d\"\u008eß÷\u0080K¬R+¢½\u0096ª"
         .length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var32 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var32;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new ConcurrentHashMap();
            l = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[24];
            int var3 = 0;
            String var4 = "k;\u008c=E@y¸i`!aoT,ÚjSQ\u0090Þä\u0011:3c«9`\u001d(_ù2cB\u0002W\u0011Á\u0094\u0086mâ5^î¹4Á»\u0097Ijª\u00ad±\u001b9õÐ\u0013\"\u008c»\u0018Õ\\\u0093\u0082\noý\u0007\u0082ì\u009f\u0091\u0006\u0010Å+\"!°Jy\u0015qndÞuÍx\u0089\u0002\u0005\u0012\u0094ÅWZËQ*ÏýÉË\u008eS\u0016BÌ1ù\tq\u009e\u0001ÐQ±bíR©\f>(\"ÿî\u0096\u0019ê\u0001E\u001a\u0096\u0084){Ålx\u008f\u00831\u009ch\u0081OgiTæ`y7.É\u009dÚ\u0085\u0007 ÉWêDýûp°";
            int var5 = "k;\u008c=E@y¸i`!aoT,ÚjSQ\u0090Þä\u0011:3c«9`\u001d(_ù2cB\u0002W\u0011Á\u0094\u0086mâ5^î¹4Á»\u0097Ijª\u00ad±\u001b9õÐ\u0013\"\u008c»\u0018Õ\\\u0093\u0082\noý\u0007\u0082ì\u009f\u0091\u0006\u0010Å+\"!°Jy\u0015qndÞuÍx\u0089\u0002\u0005\u0012\u0094ÅWZËQ*ÏýÉË\u008eS\u0016BÌ1ù\tq\u009e\u0001ÐQ±bíR©\f>(\"ÿî\u0096\u0019ê\u0001E\u001a\u0096\u0084){Ålx\u008f\u00831\u009ch\u0081OgiTæ`y7.É\u009dÚ\u0085\u0007 ÉWêDýûp°"
               .length();
            byte var2 = 0;

            label47:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var26 = var6;
               var10001 = var3++;
               long var35 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var38 = -1;

               while (true) {
                  long var8 = var35;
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
                  long var40 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var38) {
                     case 0:
                        var26[var10001] = var40;
                        if (var2 >= var5) {
                           e = var6;
                           k = new ConcurrentHashMap();
                           Z = b<"e">(29830, var11 ^ 7428297240365800387L);
                           j = b<"e">(10038, var11 ^ 9158847758136297596L);
                           f = b<"e">(26180, var11 ^ 6225423997784525067L);

                           label36: {
                              try {
                                 if (!Qu.class.desiredAssertionStatus()) {
                                    var27 = true;
                                    break label36;
                                 }
                              } catch (Pl var22) {
                                 throw a(var22);
                              }

                              var27 = false;
                           }

                           h = var27;
                           return;
                        }
                        break;
                     default:
                        var26[var10001] = var40;
                        if (var2 < var5) {
                           continue label47;
                        }

                        var4 = "A\u008açnç`ªl#R\u00939*F0E";
                        var5 = "A\u008açnç`ªl#R\u00939*F0E".length();
                        var2 = 0;
                  }

                  byte var31 = var2;
                  var2 += 8;
                  var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                  var26 = var6;
                  var10001 = var3++;
                  var35 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30060;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Qu", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/Qu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28904;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])l.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            l.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Qu", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = k.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/Qu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      }

      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 31;
         case 1 -> 19;
         case 2 -> 58;
         case 3 -> 57;
         case 4 -> 17;
         case 5 -> 9;
         case 6 -> 54;
         case 7 -> 24;
         case 8 -> 4;
         case 9 -> 18;
         case 10 -> 10;
         case 11 -> 15;
         case 12 -> 21;
         case 13 -> 51;
         case 14 -> 14;
         case 15 -> 34;
         case 16 -> 49;
         case 17 -> 2;
         case 18 -> 16;
         case 19 -> 32;
         case 20 -> 35;
         case 21 -> 0;
         case 22 -> 63;
         case 23 -> 50;
         case 24 -> 29;
         case 25 -> 43;
         case 26 -> 1;
         case 27 -> 23;
         case 28 -> 45;
         case 29 -> 36;
         case 30 -> 62;
         case 31 -> 22;
         case 32 -> 46;
         case 33 -> 12;
         case 34 -> 8;
         case 35 -> 20;
         case 36 -> 42;
         case 37 -> 28;
         case 38 -> 25;
         case 39 -> 59;
         case 40 -> 61;
         case 41 -> 56;
         case 42 -> 13;
         case 43 -> 48;
         case 44 -> 39;
         case 45 -> 53;
         case 46 -> 40;
         case 47 -> 5;
         case 48 -> 44;
         case 49 -> 26;
         case 50 -> 37;
         case 51 -> 52;
         case 52 -> 55;
         case 53 -> 38;
         case 54 -> 30;
         case 55 -> 41;
         case 56 -> 6;
         case 57 -> 27;
         case 58 -> 3;
         case 59 -> 60;
         case 60 -> 11;
         case 61 -> 47;
         case 62 -> 7;
         default -> 33;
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

      n[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      m[0] = ".;5\u0017";
      m[1] = "NZ\u000fm";
      m[2] = "\u001fh*d";
      m[3] = int.class;
      n[3] = "java/lang/Integer";
      m[4] = "iN([D\n\u001cn#TUE}`(_Q\u001f\t";
      m[5] = "\u001b|";
      m[6] = "S{?r";
      m[7] = double.class;
      n[7] = "java/lang/Double";
      m[8] = "y`-|P\u0004\f@&sAKmN-xE\u0011\u0019";
      m[9] = "|qF{_\b\tQMtNGh_F\u007fJ\u001d\u001c";
      m[10] = "w6:iF:\u0002\u00161fWuc\u0018:mS/\u0017";
      m[11] = void.class;
      n[11] = "java/lang/Void";
      m[12] = "l\u0000>w";
      m[13] = boolean.class;
      n[13] = "java/lang/Boolean";
      m[14] = "nx\u001b\u0010\u001di\u001bX\u0010\u001f\f&zV\u001b\u0014\b|\u000e";
      m[15] = "^\u00157\u0000\u0019:+5<\u000f\buJ;7\u0004\f/>";
      m[16] = "v!\u0016C\u0002w\u0003\u0001\u001dL\u00138b\u000f\u0016G\u0017b\u0016";
      m[17] = "l\\8\u0013:%\u0019|3\u001c+jxr8\u0017/0\f";
      m[18] = "B[D-\u0001x7{O\"\u00107VuD)\u0014m\"";
      m[19] = "\u000fE)\u0017i}ze\"\u0018x2\u001bk)\u0013|ho";
      m[20] = "h\u000btG\bjc\u0004e\bidh\u000faR";
      m[21] = "o;\u0007\u000e\u0016\"0d\u001e\u0013t\u0015V`F\u0012\u0017?3e\u001b\u0017\u0006Rfk\u0006\u001fN=;(\u0004\u001dt";
      m[22] = "V,\u001e}Y,M'C\u001dtJ_ \u0002dN,Cc\u0004a7qRf\u0001rM2I;G\u001d";
      m[23] = "\u001a\u0015x\u0001F\u001aD\u001ew\\,&Tu:\n@\u0010T\u001c?\u0019]M&";
      m[24] = "iK!\u0007t$7@.Z\u001e\u0018\f+c\fr.'Bf\u001fosU";
      m[25] = "N>c)dl\u00105lt\u000eP\u0016^!\"bf\u00007$1\u007f;r";
      m[26] = "25A2\u0015VkpZ qN\u0002|\u0005kK^s4@+\u000e.";
      m[27] = "\bw1A\u000b\"\u0013|l!\u0019D\u0001{-X\u001c\"\u001d8+]ey\u0004j2S\f|\u0017wo!";
      m[28] = ":LrBhM!G/\"C+3@n[\u007fM/\u0003h^\u0006\u00166QqPo\u0013%L,\"";
      m[29] = "2 :/rq)+gOC\u0017;,&6eq'o 3\u001c*>=9=u/- dO";
      m[30] = "k0\u001cN\u007fc5;\u0013\u0013\u0015_*P^Eyi%9[Vd4W";
      m[31] = "A,<\u0007{\u0004Z'ag~bH  \u001el\u0004Tc&\u001b\u0015X\u001e :\np]C%+g";
      m[32] = "\u0010%[c1o\u000b.\u0006\u00036\tLh\u0004e5g\u000b)Ca_0InXi1w\b)\\\u0003";
      m[33] = ",\u0017\u0017wG\f7\u001cJ\u0017kj%\u001b\u000bnP\f9X\rk)W \n\u0014e@R3\u0017I\u0017";
      m[34] = "$QhM\"q{\u000eqP@{\u001d\n)Q#lx\u000ftT2\u0001";
      m[35] = "GI\u0007\u0017X=\\BZwh[NE\u001b\u000eO=R\u0006\u001d\u000b6a\u0018E\u0001\u001aSdE@\u0010w";
      m[36] = "\u0015S>;Yh\u000eXc[t\u000e\u001c_\"\"Nh\u0000\u001c$'73\u0019N=)^6\nS`[";
      m[37] = "dq\u0003y',\u007fz^\u0019\u0005Jm}\u001f`0,q>\u0019eIp;}\u0005t,ufx\u0014\u0019";
      m[38] = "Bl\u0004GaM\u001d3\u001dZ\u0003@{7E[`P\u001e2\u0018^q=";
      m[39] = "g\u0003\u0017V2\u0017|\bJ6'qn\u000f\u000bO%\u0017rL\rJ\\K8\u000f\u0011[9Ne\n\u00006";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4], false, Qu.class.getClassLoader());
            m[var4] = var5;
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = n[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            m[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  m[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1425652962941847L, 0L);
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = n[var4];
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
            m[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1425652962941847L, 0L);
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
                  m[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1425652962941847L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 207 && var8 != 242 && var8 != 'U' && var8 != 's') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)m[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'i') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)m[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Qu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
