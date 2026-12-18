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

public non-sealed class CFO implements t {
   public static final CFO R;
   public static final CFO l;
   public static final CFO t;
   public static final CFO G;
   public static final int E;
   public static final double j = 1.0;
   private static final int Z;
   private static final int L;
   private static final int Y;
   private static final int n;
   private static final int w;
   private static final int z;
   private static final int D;
   private static final int h;
   private static final int A;
   private static final double P = 1.0E-4;
   private static final double H = 1.0E-9;
   private static final int c;
   private final double[] S;
   private final long y;
   private static final long a = odd.nO(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap i;
   private static final Map k;
   private static final Object[] m = new Object[42];
   private static final String[] o = new String[42];

   private CFO(double[] var1, long var2) {
      this.S = var1;
      this.y = var2;
   }

   public static CFO g(double param0, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFO.a J
      // 03: ldc2_w 74115298871058
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 49854982892335
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: dload 0
      // 14: dload 2
      // 15: dstore 11
      // 17: dstore 13
      // 19: sipush 4883
      // 1c: ldc2_w 181250076396125104
      // 1f: lload 4
      // 21: lxor
      // 22: invokedynamic v (IJ)Ljava/lang/String; bsm=a/CFO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: dload 13
      // 29: sipush 27427
      // 2c: ldc2_w 3341592761845515142
      // 2f: lload 4
      // 31: lxor
      // 32: invokedynamic v (IJ)Ljava/lang/String; bsm=a/CFO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: dload 11
      // 39: ldc ")"
      // 3b: invokedynamic makeConcatWithConstants (Ljava/lang/String;DLjava/lang/String;DLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // 40: astore 8
      // 42: dload 0
      // 43: ldc2_w -8454801340209004370
      // 46: lload 4
      // 48: invokedynamic ý (DJJ)Z bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: ifeq 7a
      // 50: dload 2
      // 51: ldc2_w -1.0
      // 54: dcmpl
      // 55: ifle 7a
      // 58: goto 66
      // 5b: ldc2_w -8456549815140939563
      // 5e: lload 4
      // 60: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: dload 2
      // 67: dconst_1
      // 68: dcmpg
      // 69: iflt 90
      // 6c: goto 7a
      // 6f: ldc2_w -8456549815140939563
      // 72: lload 4
      // 74: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: new java/lang/IllegalArgumentException
      // 7d: dup
      // 7e: aconst_null
      // 7f: pop
      // 80: aconst_null
      // 81: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 84: athrow
      // 85: ldc2_w -8456549815140939563
      // 88: lload 4
      // 8a: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: dload 2
      // 91: dconst_0
      // 92: dcmpl
      // 93: iflt a7
      // 96: dconst_1
      // 97: dload 2
      // 98: dsub
      // 99: goto ac
      // 9c: ldc2_w -8456549815140939563
      // 9f: lload 4
      // a1: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: athrow
      // a7: dconst_1
      // a8: dconst_1
      // a9: dload 2
      // aa: dadd
      // ab: ddiv
      // ac: dstore 9
      // ae: ldc2_w 6.283185307179586
      // b1: dload 0
      // b2: ddiv
      // b3: lload 6
      // b5: dload 9
      // b7: aload 8
      // b9: bipush 4
      // ba: anewarray 4
      // bd: dup_x1
      // be: swap
      // bf: bipush 3
      // c0: swap
      // c1: aastore
      // c2: dup_x2
      // c3: dup_x2
      // c4: pop
      // c5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c8: bipush 2
      // c9: swap
      // ca: aastore
      // cb: dup_x2
      // cc: dup_x2
      // cd: pop
      // ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d1: bipush 1
      // d2: swap
      // d3: aastore
      // d4: dup_x2
      // d5: dup_x2
      // d6: pop
      // d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // da: bipush 0
      // db: swap
      // dc: aastore
      // dd: ldc2_w -8454945330424352224
      // e0: lload 4
      // e2: invokedynamic ý (Ljava/lang/Object;JJ)La/CFO; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7: areturn
      // try (29 -> 38): 39 java/lang/IllegalArgumentException
      // try (34 -> 47): 48 java/lang/IllegalArgumentException
      // try (43 -> 59): 59 java/lang/IllegalArgumentException
      // try (63 -> 71): 71 java/lang/IllegalArgumentException
   }

   public static CFO H(double var0, double var2) {
      long var4 = a ^ 33947887727448L;
      long var6 = var4 ^ 124105484246885L;
      double var9 = var2;
      double var11 = var0;
      String var8 = a<"v">(2225, 5248024995578500176L ^ var4) + var11 + a<"v">(27427, 3341641656965773260L ^ var4) + var9 + ")";

      try {
         if (!c<"ý">(var0, -4692505132248681244L, var4)) {
            Object var10002 = null;
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var13) {
         throw c<"ý">(var13, -4688791233170555745L, var4);
      }

      double var10000 = (Math.PI * 2) / var0;
      Object[] var10005 = new Object[]{null, null, var2, var8};
      var10005[1] = var6;
      var10005[0] = var10000;
      return c<"ý">(var10005, -4692647952027269526L, var4);
   }

   public static CFO u(double param0, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CFO.a J
      // 003: ldc2_w 89281616685690
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 69324723734087
      // 00f: lxor
      // 010: lstore 8
      // 012: pop2
      // 013: ldc2_w 7476801390227886245
      // 016: lload 6
      // 018: invokedynamic ý (JJ)[I bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: dload 0
      // 01e: dload 2
      // 01f: dload 4
      // 021: dstore 12
      // 023: dstore 14
      // 025: dstore 16
      // 027: sipush 26150
      // 02a: ldc2_w 69076150726058984
      // 02d: lload 6
      // 02f: lxor
      // 030: invokedynamic v (IJ)Ljava/lang/String; bsm=a/CFO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: dload 16
      // 037: sipush 27427
      // 03a: ldc2_w 3341577133214559982
      // 03d: lload 6
      // 03f: lxor
      // 040: invokedynamic v (IJ)Ljava/lang/String; bsm=a/CFO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: dload 14
      // 047: sipush 27427
      // 04a: ldc2_w 3341577133214559982
      // 04d: lload 6
      // 04f: lxor
      // 050: invokedynamic v (IJ)Ljava/lang/String; bsm=a/CFO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: dload 12
      // 057: ldc ")"
      // 059: invokedynamic makeConcatWithConstants (Ljava/lang/String;DLjava/lang/String;DLjava/lang/String;DLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // 05e: astore 11
      // 060: astore 10
      // 062: dload 0
      // 063: aload 10
      // 065: ifnull 092
      // 068: ldc2_w 7476697360359976390
      // 06b: lload 6
      // 06d: invokedynamic ý (DJJ)Z bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ifeq 102
      // 075: goto 083
      // 078: ldc2_w 7479457416046896573
      // 07b: lload 6
      // 07d: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: dload 2
      // 084: goto 092
      // 087: ldc2_w 7479457416046896573
      // 08a: lload 6
      // 08c: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 10
      // 094: ifnull 0b9
      // 097: dconst_0
      // 098: dcmpl
      // 099: iflt 102
      // 09c: goto 0aa
      // 09f: ldc2_w 7479457416046896573
      // 0a2: lload 6
      // 0a4: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: dload 2
      // 0ab: goto 0b9
      // 0ae: ldc2_w 7479457416046896573
      // 0b1: lload 6
      // 0b3: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 10
      // 0bb: ifnull 0e2
      // 0be: invokestatic java/lang/Double.isFinite (D)Z
      // 0c1: ifeq 102
      // 0c4: goto 0d2
      // 0c7: ldc2_w 7479457416046896573
      // 0ca: lload 6
      // 0cc: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: dload 4
      // 0d4: goto 0e2
      // 0d7: ldc2_w 7479457416046896573
      // 0da: lload 6
      // 0dc: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 10
      // 0e4: ifnull 11f
      // 0e7: ldc2_w 7476697360359976390
      // 0ea: lload 6
      // 0ec: invokedynamic ý (DJJ)Z bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifne 118
      // 0f4: goto 102
      // 0f7: ldc2_w 7479457416046896573
      // 0fa: lload 6
      // 0fc: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: new java/lang/IllegalArgumentException
      // 105: dup
      // 106: aconst_null
      // 107: pop
      // 108: aconst_null
      // 109: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 10c: athrow
      // 10d: ldc2_w 7479457416046896573
      // 110: lload 6
      // 112: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: dload 0
      // 119: dload 4
      // 11b: ddiv
      // 11c: invokestatic java/lang/Math.sqrt (D)D
      // 11f: dload 2
      // 120: ldc2_w 2.0
      // 123: dload 0
      // 124: invokestatic java/lang/Math.sqrt (D)D
      // 127: dmul
      // 128: dload 4
      // 12a: invokestatic java/lang/Math.sqrt (D)D
      // 12d: dmul
      // 12e: ddiv
      // 12f: lload 8
      // 131: dup2_x2
      // 132: pop2
      // 133: aload 11
      // 135: bipush 4
      // 136: anewarray 4
      // 139: dup_x1
      // 13a: swap
      // 13b: bipush 3
      // 13c: swap
      // 13d: aastore
      // 13e: dup_x2
      // 13f: dup_x2
      // 140: pop
      // 141: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 144: bipush 2
      // 145: swap
      // 146: aastore
      // 147: dup_x2
      // 148: dup_x2
      // 149: pop
      // 14a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14d: bipush 1
      // 14e: swap
      // 14f: aastore
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: ldc2_w 7476558532896530248
      // 15c: lload 6
      // 15e: invokedynamic ý (Ljava/lang/Object;JJ)La/CFO; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: areturn
      // try (41 -> 48): 49 java/lang/IllegalArgumentException
      // try (44 -> 54): 55 java/lang/IllegalArgumentException
      // try (59 -> 64): 65 java/lang/IllegalArgumentException
      // try (61 -> 70): 71 java/lang/IllegalArgumentException
      // try (75 -> 79): 80 java/lang/IllegalArgumentException
      // try (77 -> 85): 86 java/lang/IllegalArgumentException
      // try (90 -> 96): 97 java/lang/IllegalArgumentException
      // try (92 -> 108): 108 java/lang/IllegalArgumentException
   }

   public static CFO B(double param0, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFO.a J
      // 03: ldc2_w 66640289998063
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 90866246240466
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w 7590679632877329968
      // 16: lload 4
      // 18: invokedynamic ý (JJ)[I bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: dload 0
      // 1e: dload 2
      // 1f: dstore 10
      // 21: dstore 12
      // 23: sipush 18908
      // 26: ldc2_w 5262942171623768712
      // 29: lload 4
      // 2b: lxor
      // 2c: invokedynamic v (IJ)Ljava/lang/String; bsm=a/CFO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: dload 12
      // 33: sipush 27427
      // 36: ldc2_w 3341608363670528123
      // 39: lload 4
      // 3b: lxor
      // 3c: invokedynamic v (IJ)Ljava/lang/String; bsm=a/CFO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: dload 10
      // 43: ldc ")"
      // 45: invokedynamic makeConcatWithConstants (Ljava/lang/String;DLjava/lang/String;DLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // 4a: astore 9
      // 4c: astore 8
      // 4e: dload 2
      // 4f: aload 8
      // 51: ifnull 89
      // 54: ldc2_w 7590813917564592979
      // 57: lload 4
      // 59: invokedynamic ý (DJJ)Z bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ifne 85
      // 61: goto 6f
      // 64: ldc2_w 7591155051742030632
      // 67: lload 4
      // 69: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: new java/lang/IllegalArgumentException
      // 72: dup
      // 73: aconst_null
      // 74: pop
      // 75: aconst_null
      // 76: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 79: athrow
      // 7a: ldc2_w 7591155051742030632
      // 7d: lload 4
      // 7f: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: dload 2
      // 86: invokestatic java/lang/Math.sqrt (D)D
      // 89: lload 6
      // 8b: dload 0
      // 8c: aload 9
      // 8e: bipush 4
      // 8f: anewarray 4
      // 92: dup_x1
      // 93: swap
      // 94: bipush 3
      // 95: swap
      // 96: aastore
      // 97: dup_x2
      // 98: dup_x2
      // 99: pop
      // 9a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9d: bipush 2
      // 9e: swap
      // 9f: aastore
      // a0: dup_x2
      // a1: dup_x2
      // a2: pop
      // a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a6: bipush 1
      // a7: swap
      // a8: aastore
      // a9: dup_x2
      // aa: dup_x2
      // ab: pop
      // ac: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // af: bipush 0
      // b0: swap
      // b1: aastore
      // b2: ldc2_w 7590676396300210653
      // b5: lload 4
      // b7: invokedynamic ý (Ljava/lang/Object;JJ)La/CFO; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: areturn
      // try (33 -> 40): 41 java/lang/IllegalArgumentException
      // try (36 -> 52): 52 java/lang/IllegalArgumentException
   }

   public double O() {
      return this.S[0] * this.S[0];
   }

   public double d() {
      return 2.0 * this.S[1] * this.S[0];
   }

   public double S() {
      return this.S[1];
   }

   public double W() {
      return (Math.PI * 2) / this.S[0];
   }

   public double I() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFO.a J
      // 03: ldc2_w 8713337661964
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2861115759810531539
      // 0b: lload 1
      // 0c: invokedynamic ý (JJ)[I bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/CFO.S [D
      // 15: bipush 1
      // 16: daload
      // 17: dstore 4
      // 19: astore 3
      // 1a: dload 4
      // 1c: aload 3
      // 1d: ifnull 47
      // 20: dconst_1
      // 21: dcmpg
      // 22: ifgt 43
      // 25: goto 32
      // 28: ldc2_w 2862609565198558667
      // 2b: lload 1
      // 2c: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: dconst_1
      // 33: dload 4
      // 35: dsub
      // 36: goto 49
      // 39: ldc2_w 2862609565198558667
      // 3c: lload 1
      // 3d: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: dconst_1
      // 44: dload 4
      // 46: ddiv
      // 47: dconst_1
      // 48: dsub
      // 49: dreturn
      // try (13 -> 19): 20 java/lang/IllegalArgumentException
      // try (16 -> 28): 28 java/lang/IllegalArgumentException
   }

   @Override
   public boolean Y() {
      long var1 = a ^ 66360437893968L;
      int[] var3 = c<"ý">(-6419738152286432881L, var1);

      try {
         double var5;
         int var10000 = (var5 = this.S[1] - 0.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
         if (var3 == null) {
            return (boolean)var10000;
         }

         if (var10000 > 0) {
            return true;
         }
      } catch (IllegalArgumentException var4) {
         throw c<"ý">(var4, -6420387535444433769L, var1);
      }

      return false;
   }

   @Override
   public long I() {
      return this.y;
   }

   public CFO W(long var1) {
      long var3 = a ^ 28492680350147L;
      return new CFO(this.S, c<"ý">(var1, a<"v">(19958, 6456369295037475725L ^ var3), 321308744505675747L, var3));
   }

   public double D(double param1, double param3, MH param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CFO.a J
      // 003: ldc2_w 49067339932799
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 16174634659456
      // 00f: lxor
      // 010: lstore 8
      // 012: pop2
      // 013: ldc2_w -6212835725075816800
      // 016: lload 6
      // 018: invokedynamic ý (JJ)[I bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 5
      // 01f: aconst_null
      // 020: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 023: pop
      // 024: astore 10
      // 026: aload 0
      // 027: getfield a/CFO.S [D
      // 02a: dload 1
      // 02b: dload 3
      // 02c: ldc2_w -6213136290221166489
      // 02f: lload 6
      // 031: invokedynamic ý (Ljava/lang/Object;DDJJ)Z bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: dup
      // 037: istore 31
      // 039: aload 10
      // 03b: ifnull 086
      // 03e: ifne 067
      // 041: goto 04f
      // 044: ldc2_w -6212395215857964104
      // 047: lload 6
      // 049: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: iload 31
      // 051: sipush 7118
      // 054: ldc2_w 4240213154770556222
      // 057: lload 6
      // 059: lxor
      // 05a: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ixor
      // 060: istore 32
      // 062: aload 10
      // 064: ifnonnull 350
      // 067: iload 31
      // 069: sipush 21982
      // 06c: ldc2_w 7138963230170536740
      // 06f: lload 6
      // 071: lxor
      // 072: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ixor
      // 078: goto 086
      // 07b: ldc2_w -6212395215857964104
      // 07e: lload 6
      // 080: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: istore 32
      // 088: aload 10
      // 08a: ifnonnull 350
      // 08d: new java/lang/IllegalArgumentException
      // 090: dup
      // 091: dload 1
      // 092: dload 3
      // 093: pop2
      // 094: pop2
      // 095: aconst_null
      // 096: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 099: athrow
      // 09a: ldc2_w -6212395215857964104
      // 09d: lload 6
      // 09f: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: aload 5
      // 0a7: dload 1
      // 0a8: dload 3
      // 0a9: ldc2_w -6212954915596373858
      // 0ac: lload 6
      // 0ae: invokedynamic r (Ljava/lang/Object;DDJJ)Z bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: aload 10
      // 0b5: ifnull 0f5
      // 0b8: dup
      // 0b9: istore 31
      // 0bb: ifeq 0d6
      // 0be: iload 31
      // 0c0: sipush 15891
      // 0c3: ldc2_w 6730767071356662006
      // 0c6: lload 6
      // 0c8: lxor
      // 0c9: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ixor
      // 0cf: istore 32
      // 0d1: aload 10
      // 0d3: ifnonnull 350
      // 0d6: iload 31
      // 0d8: sipush 9984
      // 0db: ldc2_w 1322837129105189374
      // 0de: lload 6
      // 0e0: lxor
      // 0e1: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ixor
      // 0e7: goto 0f5
      // 0ea: ldc2_w -6212395215857964104
      // 0ed: lload 6
      // 0ef: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: istore 32
      // 0f7: aload 10
      // 0f9: ifnonnull 350
      // 0fc: dconst_0
      // 0fd: dreturn
      // 0fe: aload 5
      // 100: ldc2_w -6213262834397606632
      // 103: lload 6
      // 105: invokedynamic r (Ljava/lang/Object;JJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: dstore 11
      // 10c: aload 5
      // 10e: ldc2_w -6213010524365921918
      // 111: lload 6
      // 113: invokedynamic r (Ljava/lang/Object;JJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: dstore 13
      // 11a: aload 0
      // 11b: getfield a/CFO.S [D
      // 11e: sipush 26361
      // 121: ldc2_w 4984714109567100944
      // 124: lload 6
      // 126: lxor
      // 127: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: daload
      // 12d: dstore 15
      // 12f: dload 15
      // 131: aload 10
      // 133: ifnull 168
      // 136: dconst_0
      // 137: dcmpl
      // 138: ifne 158
      // 13b: goto 149
      // 13e: ldc2_w -6212395215857964104
      // 141: lload 6
      // 143: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: ldc2_w Infinity
      // 14c: dreturn
      // 14d: ldc2_w -6212395215857964104
      // 150: lload 6
      // 152: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: aload 0
      // 159: getfield a/CFO.S [D
      // 15c: dload 1
      // 15d: dload 3
      // 15e: ldc2_w -6212534236281958791
      // 161: lload 6
      // 163: invokedynamic ý (Ljava/lang/Object;DDJJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: dstore 17
      // 16a: aload 0
      // 16b: getfield a/CFO.S [D
      // 16e: dload 1
      // 16f: dload 3
      // 170: ldc2_w -6212171668596251597
      // 173: lload 6
      // 175: invokedynamic ý (Ljava/lang/Object;DDJJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: dstore 19
      // 17c: aload 0
      // 17d: dload 1
      // 17e: invokestatic java/lang/Math.abs (D)D
      // 181: lload 8
      // 183: dup2_x2
      // 184: pop2
      // 185: dload 17
      // 187: invokestatic java/lang/Math.abs (D)D
      // 18a: dload 11
      // 18c: bipush 4
      // 18d: anewarray 4
      // 190: dup_x2
      // 191: dup_x2
      // 192: pop
      // 193: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 196: bipush 3
      // 197: swap
      // 198: aastore
      // 199: dup_x2
      // 19a: dup_x2
      // 19b: pop
      // 19c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 19f: bipush 2
      // 1a0: swap
      // 1a1: aastore
      // 1a2: dup_x2
      // 1a3: dup_x2
      // 1a4: pop
      // 1a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a8: bipush 1
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b1: bipush 0
      // 1b2: swap
      // 1b3: aastore
      // 1b4: ldc2_w -6211994965286805061
      // 1b7: lload 6
      // 1b9: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: aload 0
      // 1bf: dload 3
      // 1c0: invokestatic java/lang/Math.abs (D)D
      // 1c3: lload 8
      // 1c5: dup2_x2
      // 1c6: pop2
      // 1c7: dload 19
      // 1c9: invokestatic java/lang/Math.abs (D)D
      // 1cc: dload 13
      // 1ce: bipush 4
      // 1cf: anewarray 4
      // 1d2: dup_x2
      // 1d3: dup_x2
      // 1d4: pop
      // 1d5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d8: bipush 3
      // 1d9: swap
      // 1da: aastore
      // 1db: dup_x2
      // 1dc: dup_x2
      // 1dd: pop
      // 1de: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e1: bipush 2
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x2
      // 1e5: dup_x2
      // 1e6: pop
      // 1e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ea: bipush 1
      // 1eb: swap
      // 1ec: aastore
      // 1ed: dup_x2
      // 1ee: dup_x2
      // 1ef: pop
      // 1f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f3: bipush 0
      // 1f4: swap
      // 1f5: aastore
      // 1f6: ldc2_w -6211994965286805061
      // 1f9: lload 6
      // 1fb: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: invokestatic java/lang/Math.max (DD)D
      // 203: dstore 21
      // 205: aload 0
      // 206: getfield a/CFO.S [D
      // 209: bipush 4
      // 20a: daload
      // 20b: dstore 23
      // 20d: dload 23
      // 20f: aload 10
      // 211: ifnull 2bf
      // 214: dconst_0
      // 215: dcmpl
      // 216: ifle 2b9
      // 219: goto 227
      // 21c: ldc2_w -6212395215857964104
      // 21f: lload 6
      // 221: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: aload 0
      // 228: aload 10
      // 22a: ifnull 2ba
      // 22d: goto 23b
      // 230: ldc2_w -6212395215857964104
      // 233: lload 6
      // 235: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: athrow
      // 23b: getfield a/CFO.S [D
      // 23e: bipush 2
      // 23f: daload
      // 240: dconst_0
      // 241: dcmpl
      // 242: ifle 2b9
      // 245: goto 253
      // 248: ldc2_w -6212395215857964104
      // 24b: lload 6
      // 24d: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: athrow
      // 253: dload 1
      // 254: dload 17
      // 256: dload 23
      // 258: ddiv
      // 259: invokestatic java/lang/Math.hypot (DD)D
      // 25c: dstore 25
      // 25e: dload 3
      // 25f: dload 19
      // 261: dload 23
      // 263: ddiv
      // 264: invokestatic java/lang/Math.hypot (DD)D
      // 267: dstore 27
      // 269: dload 21
      // 26b: dload 25
      // 26d: dload 27
      // 26f: dload 11
      // 271: dload 13
      // 273: aload 0
      // 274: getfield a/CFO.S [D
      // 277: bipush 2
      // 278: daload
      // 279: bipush 5
      // 27a: anewarray 4
      // 27d: dup_x2
      // 27e: dup_x2
      // 27f: pop
      // 280: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 283: bipush 4
      // 284: swap
      // 285: aastore
      // 286: dup_x2
      // 287: dup_x2
      // 288: pop
      // 289: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 28c: bipush 3
      // 28d: swap
      // 28e: aastore
      // 28f: dup_x2
      // 290: dup_x2
      // 291: pop
      // 292: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 295: bipush 2
      // 296: swap
      // 297: aastore
      // 298: dup_x2
      // 299: dup_x2
      // 29a: pop
      // 29b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 29e: bipush 1
      // 29f: swap
      // 2a0: aastore
      // 2a1: dup_x2
      // 2a2: dup_x2
      // 2a3: pop
      // 2a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a7: bipush 0
      // 2a8: swap
      // 2a9: aastore
      // 2aa: ldc2_w -6211898453350161947
      // 2ad: lload 6
      // 2af: invokedynamic ý (Ljava/lang/Object;JJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: invokestatic java/lang/Math.min (DD)D
      // 2b7: dstore 21
      // 2b9: aload 0
      // 2ba: getfield a/CFO.S [D
      // 2bd: bipush 5
      // 2be: daload
      // 2bf: dstore 25
      // 2c1: dload 25
      // 2c3: aload 10
      // 2c5: ifnull 34f
      // 2c8: dconst_0
      // 2c9: dcmpl
      // 2ca: ifle 34d
      // 2cd: goto 2db
      // 2d0: ldc2_w -6212395215857964104
      // 2d3: lload 6
      // 2d5: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: athrow
      // 2db: dload 1
      // 2dc: invokestatic java/lang/Math.abs (D)D
      // 2df: dload 17
      // 2e1: invokestatic java/lang/Math.abs (D)D
      // 2e4: ldc2_w 2.0
      // 2e7: dload 25
      // 2e9: dmul
      // 2ea: ddiv
      // 2eb: dadd
      // 2ec: dstore 27
      // 2ee: dload 3
      // 2ef: invokestatic java/lang/Math.abs (D)D
      // 2f2: dload 19
      // 2f4: invokestatic java/lang/Math.abs (D)D
      // 2f7: ldc2_w 2.0
      // 2fa: dload 25
      // 2fc: dmul
      // 2fd: ddiv
      // 2fe: dadd
      // 2ff: dstore 29
      // 301: dload 21
      // 303: dload 27
      // 305: dload 29
      // 307: dload 11
      // 309: dload 13
      // 30b: dload 15
      // 30d: bipush 5
      // 30e: anewarray 4
      // 311: dup_x2
      // 312: dup_x2
      // 313: pop
      // 314: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 317: bipush 4
      // 318: swap
      // 319: aastore
      // 31a: dup_x2
      // 31b: dup_x2
      // 31c: pop
      // 31d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 320: bipush 3
      // 321: swap
      // 322: aastore
      // 323: dup_x2
      // 324: dup_x2
      // 325: pop
      // 326: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 329: bipush 2
      // 32a: swap
      // 32b: aastore
      // 32c: dup_x2
      // 32d: dup_x2
      // 32e: pop
      // 32f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 332: bipush 1
      // 333: swap
      // 334: aastore
      // 335: dup_x2
      // 336: dup_x2
      // 337: pop
      // 338: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 33b: bipush 0
      // 33c: swap
      // 33d: aastore
      // 33e: ldc2_w -6211898453350161947
      // 341: lload 6
      // 343: invokedynamic ý (Ljava/lang/Object;JJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: invokestatic java/lang/Math.min (DD)D
      // 34b: dstore 21
      // 34d: dload 21
      // 34f: dreturn
      // 350: iload 32
      // 352: iload 31
      // 354: ixor
      // 355: sipush 7118
      // 358: ldc2_w 4240213154770556222
      // 35b: lload 6
      // 35d: lxor
      // 35e: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: ixor
      // 364: tableswitch 32 0 3 -727 -614 -616 -703
      // 384: aconst_null
      // 385: athrow
      // try (27 -> 30): 31 java/lang/IllegalArgumentException
      // try (43 -> 52): 53 java/lang/IllegalArgumentException
      // try (58 -> 69): 69 java/lang/IllegalArgumentException
      // try (92 -> 101): 102 java/lang/IllegalArgumentException
      // try (130 -> 136): 137 java/lang/IllegalArgumentException
      // try (133 -> 143): 143 java/lang/IllegalArgumentException
      // try (254 -> 260): 261 java/lang/IllegalArgumentException
      // try (257 -> 268): 269 java/lang/IllegalArgumentException
      // try (265 -> 279): 280 java/lang/IllegalArgumentException
      // try (352 -> 358): 359 java/lang/IllegalArgumentException
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFO.a J
      // 03: ldc2_w 2975047194475
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2678589786293031500
      // 0b: lload 2
      // 0c: invokedynamic ý (JJ)[I bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 3a
      // 19: instanceof a/CFO
      // 1c: ifeq c2
      // 1f: goto 2c
      // 22: ldc2_w -2675967882360301396
      // 25: lload 2
      // 26: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 1
      // 2d: goto 3a
      // 30: ldc2_w -2675967882360301396
      // 33: lload 2
      // 34: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: checkcast a/CFO
      // 3d: astore 5
      // 3f: aload 5
      // 41: getfield a/CFO.S [D
      // 44: bipush 0
      // 45: daload
      // 46: aload 0
      // 47: getfield a/CFO.S [D
      // 4a: bipush 0
      // 4b: daload
      // 4c: aload 4
      // 4e: ifnull 8e
      // 51: dcmpl
      // 52: ifne c2
      // 55: goto 62
      // 58: ldc2_w -2675967882360301396
      // 5b: lload 2
      // 5c: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 5
      // 64: aload 4
      // 66: ifnull a1
      // 69: goto 76
      // 6c: ldc2_w -2675967882360301396
      // 6f: lload 2
      // 70: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: getfield a/CFO.S [D
      // 79: bipush 1
      // 7a: daload
      // 7b: aload 0
      // 7c: getfield a/CFO.S [D
      // 7f: bipush 1
      // 80: daload
      // 81: goto 8e
      // 84: ldc2_w -2675967882360301396
      // 87: lload 2
      // 88: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: dcmpl
      // 8f: ifne c2
      // 92: aload 5
      // 94: goto a1
      // 97: ldc2_w -2675967882360301396
      // 9a: lload 2
      // 9b: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: getfield a/CFO.y J
      // a4: aload 0
      // a5: getfield a/CFO.y J
      // a8: lcmp
      // a9: aload 4
      // ab: ifnull bf
      // ae: ifne c2
      // b1: goto be
      // b4: ldc2_w -2675967882360301396
      // b7: lload 2
      // b8: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: bipush 1
      // bf: goto c3
      // c2: bipush 0
      // c3: ireturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (26 -> 38): 39 java/lang/IllegalArgumentException
      // try (36 -> 46): 47 java/lang/IllegalArgumentException
      // try (43 -> 58): 59 java/lang/IllegalArgumentException
      // try (63 -> 66): 67 java/lang/IllegalArgumentException
      // try (71 -> 78): 79 java/lang/IllegalArgumentException
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 75198220521763L;
      return b<"h">(26079, 6822213515498217079L ^ var1)
            * (b<"h">(26079, 6822213515498217079L ^ var1) * Double.hashCode(this.S[0]) + Double.hashCode(this.S[1]))
         + Long.hashCode(this.y);
   }

   @Override
   public String toString() {
      long var1 = a ^ 73190780939956L;
      double var10000 = this.S[0];
      double var10001 = this.S[1];
      long var3 = this.y;
      double var5 = var10001;
      double var7 = var10000;
      return a<"v">(16315, 5304332179747684028L ^ var1)
         + var7
         + a<"v">(17338, 1552824092723692219L ^ var1)
         + var5
         + a<"v">(8940, 3603565257888146408L ^ var1)
         + var3
         + a<"v">(524, 6384354339004547854L ^ var1);
   }

   public void R(double[] var1) {
      long var2 = a ^ 54913821930418L;
      System.arraycopy(this.S, 0, var1, 0, b<"h">(25735, 7276610773995257273L ^ var2));
   }

   public static boolean U(double param0, double param2, double[] param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CFO.a J
      // 003: ldc2_w 95185230306520
      // 006: lxor
      // 007: lstore 5
      // 009: getstatic a/CFO.g Z
      // 00c: ifne 087
      // 00f: dload 0
      // 010: ldc2_w 5863852756787288932
      // 013: lload 5
      // 015: invokedynamic ý (DJJ)Z bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: ifeq 054
      // 01d: goto 02b
      // 020: ldc2_w 5867725518118966047
      // 023: lload 5
      // 025: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: athrow
      // 02b: dload 2
      // 02c: dconst_0
      // 02d: dcmpl
      // 02e: iflt 054
      // 031: goto 03f
      // 034: ldc2_w 5867725518118966047
      // 037: lload 5
      // 039: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: dload 2
      // 040: invokestatic java/lang/Double.isFinite (D)Z
      // 043: ifne 087
      // 046: goto 054
      // 049: ldc2_w 5867725518118966047
      // 04c: lload 5
      // 04e: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: new java/lang/AssertionError
      // 057: dup
      // 058: dload 0
      // 059: dload 2
      // 05a: dstore 15
      // 05c: dstore 17
      // 05e: sipush 24936
      // 061: ldc2_w 7190221602164068866
      // 064: lload 5
      // 066: lxor
      // 067: invokedynamic v (IJ)Ljava/lang/String; bsm=a/CFO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: dload 17
      // 06e: sipush 17338
      // 071: ldc2_w 1552802115332501719
      // 074: lload 5
      // 076: lxor
      // 077: invokedynamic v (IJ)Ljava/lang/String; bsm=a/CFO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: dload 15
      // 07e: invokedynamic makeConcatWithConstants (Ljava/lang/String;DLjava/lang/String;D)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 083: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 086: athrow
      // 087: dload 2
      // 088: dload 0
      // 089: dmul
      // 08a: dstore 7
      // 08c: aload 4
      // 08e: bipush 0
      // 08f: dload 0
      // 090: dastore
      // 091: aload 4
      // 093: bipush 1
      // 094: dload 2
      // 095: dastore
      // 096: aload 4
      // 098: bipush 2
      // 099: dload 7
      // 09b: dastore
      // 09c: aload 4
      // 09e: bipush 3
      // 09f: dload 0
      // 0a0: dload 0
      // 0a1: dmul
      // 0a2: dload 2
      // 0a3: dconst_1
      // 0a4: dsub
      // 0a5: dload 2
      // 0a6: dconst_1
      // 0a7: dadd
      // 0a8: dmul
      // 0a9: dmul
      // 0aa: dastore
      // 0ab: dload 2
      // 0ac: dconst_1
      // 0ad: dcmpg
      // 0ae: ifge 12d
      // 0b1: dload 0
      // 0b2: dconst_1
      // 0b3: dload 2
      // 0b4: dsub
      // 0b5: dconst_1
      // 0b6: dload 2
      // 0b7: dadd
      // 0b8: dmul
      // 0b9: invokestatic java/lang/Math.sqrt (D)D
      // 0bc: dmul
      // 0bd: dstore 9
      // 0bf: aload 4
      // 0c1: bipush 4
      // 0c2: dload 9
      // 0c4: dastore
      // 0c5: aload 4
      // 0c7: bipush 5
      // 0c8: dconst_0
      // 0c9: dastore
      // 0ca: aload 4
      // 0cc: sipush 13306
      // 0cf: ldc2_w 5825216954247136691
      // 0d2: lload 5
      // 0d4: lxor
      // 0d5: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: dload 7
      // 0dc: dneg
      // 0dd: dastore
      // 0de: aload 4
      // 0e0: sipush 26361
      // 0e3: ldc2_w 4984703176047661239
      // 0e6: lload 5
      // 0e8: lxor
      // 0e9: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: dload 7
      // 0f0: dastore
      // 0f1: aload 4
      // 0f3: sipush 28875
      // 0f6: ldc2_w 8276496408517707395
      // 0f9: lload 5
      // 0fb: lxor
      // 0fc: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: dload 7
      // 103: dconst_0
      // 104: dcmpl
      // 105: ifle 125
      // 108: dconst_1
      // 109: dload 9
      // 10b: ddiv
      // 10c: dconst_1
      // 10d: ldc2_w 2.718281828459045
      // 110: dload 7
      // 112: dmul
      // 113: ddiv
      // 114: invokestatic java/lang/Math.min (DD)D
      // 117: goto 129
      // 11a: ldc2_w 5867725518118966047
      // 11d: lload 5
      // 11f: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: dconst_1
      // 126: dload 9
      // 128: ddiv
      // 129: dastore
      // 12a: goto 1ef
      // 12d: dload 2
      // 12e: dconst_1
      // 12f: dcmpl
      // 130: ifle 1a8
      // 133: dload 2
      // 134: dconst_1
      // 135: dsub
      // 136: dload 2
      // 137: dconst_1
      // 138: dadd
      // 139: dmul
      // 13a: invokestatic java/lang/Math.sqrt (D)D
      // 13d: dstore 9
      // 13f: dload 0
      // 140: dload 9
      // 142: dmul
      // 143: dstore 11
      // 145: dload 0
      // 146: dneg
      // 147: dload 2
      // 148: dload 9
      // 14a: dadd
      // 14b: ddiv
      // 14c: dstore 13
      // 14e: aload 4
      // 150: bipush 4
      // 151: dconst_0
      // 152: dastore
      // 153: aload 4
      // 155: bipush 5
      // 156: dload 11
      // 158: dastore
      // 159: aload 4
      // 15b: sipush 13306
      // 15e: ldc2_w 5825216954247136691
      // 161: lload 5
      // 163: lxor
      // 164: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: dload 13
      // 16b: dastore
      // 16c: aload 4
      // 16e: sipush 26361
      // 171: ldc2_w 4984703176047661239
      // 174: lload 5
      // 176: lxor
      // 177: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: dload 13
      // 17e: dneg
      // 17f: dastore
      // 180: aload 4
      // 182: sipush 28875
      // 185: ldc2_w 8276496408517707395
      // 188: lload 5
      // 18a: lxor
      // 18b: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: dconst_1
      // 191: ldc2_w 2.0
      // 194: dload 11
      // 196: dmul
      // 197: ddiv
      // 198: dconst_1
      // 199: ldc2_w 2.718281828459045
      // 19c: dload 13
      // 19e: dneg
      // 19f: dmul
      // 1a0: ddiv
      // 1a1: invokestatic java/lang/Math.min (DD)D
      // 1a4: dastore
      // 1a5: goto 1ef
      // 1a8: aload 4
      // 1aa: bipush 4
      // 1ab: dconst_0
      // 1ac: dastore
      // 1ad: aload 4
      // 1af: bipush 5
      // 1b0: dconst_0
      // 1b1: dastore
      // 1b2: aload 4
      // 1b4: sipush 13306
      // 1b7: ldc2_w 5825216954247136691
      // 1ba: lload 5
      // 1bc: lxor
      // 1bd: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: dload 0
      // 1c3: dneg
      // 1c4: dastore
      // 1c5: aload 4
      // 1c7: sipush 26361
      // 1ca: ldc2_w 4984703176047661239
      // 1cd: lload 5
      // 1cf: lxor
      // 1d0: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: dload 0
      // 1d6: dastore
      // 1d7: aload 4
      // 1d9: sipush 28875
      // 1dc: ldc2_w 8276496408517707395
      // 1df: lload 5
      // 1e1: lxor
      // 1e2: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: dconst_1
      // 1e8: ldc2_w 2.718281828459045
      // 1eb: dload 0
      // 1ec: dmul
      // 1ed: ddiv
      // 1ee: dastore
      // 1ef: aload 4
      // 1f1: bipush 3
      // 1f2: daload
      // 1f3: invokestatic java/lang/Double.isFinite (D)Z
      // 1f6: ifeq 27f
      // 1f9: dload 7
      // 1fb: invokestatic java/lang/Double.isFinite (D)Z
      // 1fe: ifeq 27f
      // 201: goto 20f
      // 204: ldc2_w 5867725518118966047
      // 207: lload 5
      // 209: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: athrow
      // 20f: aload 4
      // 211: sipush 13306
      // 214: ldc2_w 5825216954247136691
      // 217: lload 5
      // 219: lxor
      // 21a: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: daload
      // 220: invokestatic java/lang/Double.isFinite (D)Z
      // 223: ifeq 27f
      // 226: goto 234
      // 229: ldc2_w 5867725518118966047
      // 22c: lload 5
      // 22e: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: athrow
      // 234: aload 4
      // 236: sipush 28875
      // 239: ldc2_w 8276496408517707395
      // 23c: lload 5
      // 23e: lxor
      // 23f: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: daload
      // 245: invokestatic java/lang/Double.isFinite (D)Z
      // 248: ifeq 27f
      // 24b: goto 259
      // 24e: ldc2_w 5867725518118966047
      // 251: lload 5
      // 253: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: athrow
      // 259: dload 0
      // 25a: dload 0
      // 25b: dmul
      // 25c: invokestatic java/lang/Double.isFinite (D)Z
      // 25f: ifeq 27f
      // 262: goto 270
      // 265: ldc2_w 5867725518118966047
      // 268: lload 5
      // 26a: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: athrow
      // 270: bipush 1
      // 271: goto 280
      // 274: ldc2_w 5867725518118966047
      // 277: lload 5
      // 279: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: athrow
      // 27f: bipush 0
      // 280: ireturn
      // try (4 -> 11): 12 java/lang/IllegalArgumentException
      // try (6 -> 20): 21 java/lang/IllegalArgumentException
      // try (16 -> 28): 29 java/lang/IllegalArgumentException
      // try (99 -> 144): 144 java/lang/IllegalArgumentException
      // try (259 -> 267): 268 java/lang/IllegalArgumentException
      // try (264 -> 281): 282 java/lang/IllegalArgumentException
      // try (272 -> 295): 296 java/lang/IllegalArgumentException
      // try (286 -> 305): 306 java/lang/IllegalArgumentException
      // try (300 -> 312): 312 java/lang/IllegalArgumentException
   }

   public static boolean r(double[] param0, double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFO.a J
      // 03: ldc2_w 80264130242075
      // 06: lxor
      // 07: lstore 5
      // 09: dload 1
      // 0a: invokestatic java/lang/Double.isFinite (D)Z
      // 0d: ifeq 25
      // 10: dload 3
      // 11: invokestatic java/lang/Double.isFinite (D)Z
      // 14: ifne 32
      // 17: goto 25
      // 1a: ldc2_w -1464436063180789284
      // 1d: lload 5
      // 1f: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: athrow
      // 25: bipush 0
      // 26: ireturn
      // 27: ldc2_w -1464436063180789284
      // 2a: lload 5
      // 2c: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 0
      // 33: sipush 28875
      // 36: ldc2_w 8276520778276617280
      // 39: lload 5
      // 3b: lxor
      // 3c: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: daload
      // 42: dstore 7
      // 44: dload 1
      // 45: invokestatic java/lang/Math.abs (D)D
      // 48: aload 0
      // 49: dload 1
      // 4a: dload 3
      // 4b: ldc2_w -1464583192536986595
      // 4e: lload 5
      // 50: invokedynamic ý (Ljava/lang/Object;DDJJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: invokestatic java/lang/Math.abs (D)D
      // 58: dload 7
      // 5a: dmul
      // 5b: dadd
      // 5c: invokestatic java/lang/Double.isFinite (D)Z
      // 5f: ifeq 9d
      // 62: dload 3
      // 63: invokestatic java/lang/Math.abs (D)D
      // 66: aload 0
      // 67: dload 1
      // 68: dload 3
      // 69: ldc2_w -1464361916335495593
      // 6c: lload 5
      // 6e: invokedynamic ý (Ljava/lang/Object;DDJJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: invokestatic java/lang/Math.abs (D)D
      // 76: dload 7
      // 78: dmul
      // 79: dadd
      // 7a: invokestatic java/lang/Double.isFinite (D)Z
      // 7d: ifeq 9d
      // 80: goto 8e
      // 83: ldc2_w -1464436063180789284
      // 86: lload 5
      // 88: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: bipush 1
      // 8f: goto 9e
      // 92: ldc2_w -1464436063180789284
      // 95: lload 5
      // 97: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: bipush 0
      // 9e: ireturn
      // try (4 -> 10): 11 java/lang/IllegalArgumentException
      // try (7 -> 17): 17 java/lang/IllegalArgumentException
      // try (29 -> 57): 58 java/lang/IllegalArgumentException
      // try (43 -> 64): 64 java/lang/IllegalArgumentException
   }

   public static double l(double[] var0, double var1, double var3) {
      return var3 + var0[2] * var1;
   }

   public static double u(double[] var0, double var1, double var3) {
      return var0[2] * var3 + var0[0] * var0[0] * var1;
   }

   public static void I(double[] param0, double param1, double[] param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CFO.a J
      // 003: ldc2_w 54744184170355
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: bipush 3
      // 00b: daload
      // 00c: dstore 7
      // 00e: ldc2_w -1527969622622167636
      // 011: lload 4
      // 013: invokedynamic ý (JJ)[I bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 018: dload 7
      // 01a: dload 1
      // 01b: dmul
      // 01c: dload 1
      // 01d: dmul
      // 01e: dstore 9
      // 020: astore 6
      // 022: dload 9
      // 024: invokestatic java/lang/Math.abs (D)D
      // 027: ldc2_w 1.0E-4
      // 02a: aload 6
      // 02c: ifnull 0d6
      // 02f: dcmpg
      // 030: ifgt 0c0
      // 033: goto 041
      // 036: ldc2_w -1529748203131869004
      // 039: lload 4
      // 03b: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: aload 0
      // 042: bipush 2
      // 043: daload
      // 044: dneg
      // 045: dload 1
      // 046: dmul
      // 047: invokestatic java/lang/Math.exp (D)D
      // 04a: dstore 11
      // 04c: aload 6
      // 04e: aload 3
      // 04f: bipush 0
      // 050: dload 11
      // 052: dconst_1
      // 053: dload 9
      // 055: ldc2_w 0.5
      // 058: dload 9
      // 05a: ldc2_w 0.041666666666666664
      // 05d: dload 9
      // 05f: ldc2_w 720.0
      // 062: ddiv
      // 063: dadd
      // 064: dmul
      // 065: dadd
      // 066: dmul
      // 067: dadd
      // 068: dmul
      // 069: dastore
      // 06a: aload 3
      // 06b: bipush 1
      // 06c: dload 11
      // 06e: dload 1
      // 06f: dmul
      // 070: dconst_1
      // 071: dload 9
      // 073: ldc2_w 0.16666666666666666
      // 076: dload 9
      // 078: ldc2_w 0.008333333333333333
      // 07b: dload 9
      // 07d: ldc2_w 5040.0
      // 080: ddiv
      // 081: dadd
      // 082: dmul
      // 083: dadd
      // 084: dmul
      // 085: dadd
      // 086: dmul
      // 087: dastore
      // 088: ifnonnull 194
      // 08b: ldc2_w -1529871796511679235
      // 08e: lload 4
      // 090: invokedynamic ý (JJ)Z bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ifeq 0b5
      // 098: goto 0a6
      // 09b: ldc2_w -1529748203131869004
      // 09e: lload 4
      // 0a0: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: bipush 0
      // 0a7: goto 0b6
      // 0aa: ldc2_w -1529748203131869004
      // 0ad: lload 4
      // 0af: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: bipush 1
      // 0b6: ldc2_w -1529737859681546637
      // 0b9: lload 4
      // 0bb: invokedynamic ý (ZJJ)V bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: dload 7
      // 0c2: aload 6
      // 0c4: ifnull 14d
      // 0c7: dconst_0
      // 0c8: goto 0d6
      // 0cb: ldc2_w -1529748203131869004
      // 0ce: lload 4
      // 0d0: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: dcmpg
      // 0d7: ifge 13c
      // 0da: aload 0
      // 0db: bipush 2
      // 0dc: daload
      // 0dd: dneg
      // 0de: dload 1
      // 0df: dmul
      // 0e0: invokestatic java/lang/Math.exp (D)D
      // 0e3: dstore 11
      // 0e5: dload 11
      // 0e7: aload 6
      // 0e9: ifnull 116
      // 0ec: dconst_0
      // 0ed: dcmpl
      // 0ee: ifne 113
      // 0f1: goto 0ff
      // 0f4: ldc2_w -1529748203131869004
      // 0f7: lload 4
      // 0f9: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 3
      // 100: bipush 0
      // 101: dconst_0
      // 102: dastore
      // 103: aload 3
      // 104: bipush 1
      // 105: dconst_0
      // 106: dastore
      // 107: return
      // 108: ldc2_w -1529748203131869004
      // 10b: lload 4
      // 10d: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 0
      // 114: bipush 4
      // 115: daload
      // 116: dstore 13
      // 118: aload 6
      // 11a: dload 13
      // 11c: dload 1
      // 11d: dmul
      // 11e: dstore 15
      // 120: aload 3
      // 121: bipush 0
      // 122: dload 11
      // 124: dload 15
      // 126: invokestatic java/lang/Math.cos (D)D
      // 129: dmul
      // 12a: dastore
      // 12b: aload 3
      // 12c: bipush 1
      // 12d: dload 11
      // 12f: dload 15
      // 131: invokestatic java/lang/Math.sin (D)D
      // 134: dmul
      // 135: dload 13
      // 137: ddiv
      // 138: dastore
      // 139: ifnonnull 194
      // 13c: aload 0
      // 13d: bipush 5
      // 13e: daload
      // 13f: goto 14d
      // 142: ldc2_w -1529748203131869004
      // 145: lload 4
      // 147: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: dstore 11
      // 14f: aload 0
      // 150: sipush 13306
      // 153: ldc2_w 5825182560510705176
      // 156: lload 4
      // 158: lxor
      // 159: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: daload
      // 15f: dload 1
      // 160: dmul
      // 161: invokestatic java/lang/Math.exp (D)D
      // 164: dstore 13
      // 166: ldc2_w -2.0
      // 169: dload 11
      // 16b: dmul
      // 16c: dload 1
      // 16d: dmul
      // 16e: dstore 15
      // 170: aload 3
      // 171: bipush 0
      // 172: dload 13
      // 174: dconst_1
      // 175: dload 15
      // 177: invokestatic java/lang/Math.exp (D)D
      // 17a: dadd
      // 17b: dmul
      // 17c: ldc2_w 2.0
      // 17f: ddiv
      // 180: dastore
      // 181: aload 3
      // 182: bipush 1
      // 183: dload 13
      // 185: dneg
      // 186: dload 15
      // 188: invokestatic java/lang/Math.expm1 (D)D
      // 18b: dmul
      // 18c: ldc2_w 2.0
      // 18f: dload 11
      // 191: dmul
      // 192: ddiv
      // 193: dastore
      // 194: return
      // try (18 -> 25): 26 java/lang/IllegalArgumentException
      // try (38 -> 82): 83 java/lang/IllegalArgumentException
      // try (78 -> 89): 89 java/lang/IllegalArgumentException
      // try (97 -> 101): 102 java/lang/IllegalArgumentException
      // try (116 -> 122): 123 java/lang/IllegalArgumentException
      // try (119 -> 136): 136 java/lang/IllegalArgumentException
      // try (149 -> 169): 170 java/lang/IllegalArgumentException
   }

   private static CFO x(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Double
      // 11: invokevirtual java/lang/Double.doubleValue ()D
      // 14: dstore 1
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast java/lang/Double
      // 1b: invokevirtual java/lang/Double.doubleValue ()D
      // 1e: dstore 5
      // 20: pop
      // 21: getstatic a/CFO.a J
      // 24: lload 3
      // 25: lxor
      // 26: lstore 3
      // 27: sipush 25735
      // 2a: ldc2_w 7276660616780853126
      // 2d: lload 3
      // 2e: lxor
      // 2f: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: newarray 7
      // 36: astore 7
      // 38: dload 1
      // 39: ldc2_w 7797317366077351473
      // 3c: lload 3
      // 3d: invokedynamic ý (DJJ)Z bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ifeq 74
      // 45: dload 5
      // 47: dconst_0
      // 48: dcmpl
      // 49: iflt 74
      // 4c: goto 59
      // 4f: ldc2_w 7798946560812772938
      // 52: lload 3
      // 53: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: dload 5
      // 5b: lconst_0
      // 5c: lload 3
      // 5d: lcmp
      // 5e: ifge 8a
      // 61: invokestatic java/lang/Double.isFinite (D)Z
      // 64: ifne 89
      // 67: goto 74
      // 6a: ldc2_w 7798946560812772938
      // 6d: lload 3
      // 6e: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: new java/lang/IllegalArgumentException
      // 77: dup
      // 78: aconst_null
      // 79: pop
      // 7a: aconst_null
      // 7b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 7e: athrow
      // 7f: ldc2_w 7798946560812772938
      // 82: lload 3
      // 83: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: dload 1
      // 8a: dload 5
      // 8c: dconst_0
      // 8d: dadd
      // 8e: aload 7
      // 90: ldc2_w 7797833707083928379
      // 93: lload 3
      // 94: invokedynamic ý (DDLjava/lang/Object;JJ)Z bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: ifne b1
      // 9c: new java/lang/IllegalArgumentException
      // 9f: dup
      // a0: aconst_null
      // a1: pop
      // a2: aconst_null
      // a3: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // a6: athrow
      // a7: ldc2_w 7798946560812772938
      // aa: lload 3
      // ab: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: new a/CFO
      // b4: dup
      // b5: aload 7
      // b7: lconst_0
      // b8: invokespecial a/CFO.<init> ([DJ)V
      // bb: areturn
      // try (31 -> 40): 41 java/lang/IllegalArgumentException
      // try (36 -> 52): 53 java/lang/IllegalArgumentException
      // try (45 -> 64): 64 java/lang/IllegalArgumentException
      // try (68 -> 84): 84 java/lang/IllegalArgumentException
   }

   private static double r(Object[] var0) {
      double var1 = (Double)var0[0];
      double var5 = (Double)var0[2];
      double var3 = (Double)var0[1];
      double var9 = (Double)var0[4];
      double var7 = (Double)var0[3];
      return Math.max(0.0, Math.max(Math.log(var1 / var5), Math.log(var3 / var7)) + 1.0E-9) / var9;
   }

   private double N(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Double
      // 01c: invokevirtual java/lang/Double.doubleValue ()D
      // 01f: dstore 4
      // 021: dup
      // 022: bipush 3
      // 023: aaload
      // 024: checkcast java/lang/Double
      // 027: invokevirtual java/lang/Double.doubleValue ()D
      // 02a: dstore 8
      // 02c: pop
      // 02d: getstatic a/CFO.a J
      // 030: lload 2
      // 031: lxor
      // 032: lstore 2
      // 033: lload 2
      // 034: dup2
      // 035: ldc2_w 114034352557734
      // 038: lxor
      // 039: lstore 10
      // 03b: pop2
      // 03c: ldc2_w -8433112219705606768
      // 03f: lload 2
      // 040: invokedynamic ý (JJ)[I bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 12
      // 047: dload 4
      // 049: dconst_0
      // 04a: dcmpl
      // 04b: dup
      // 04c: istore 28
      // 04e: aload 12
      // 050: ifnull 09d
      // 053: ifne 080
      // 056: goto 063
      // 059: ldc2_w -8432672845817182072
      // 05c: lload 2
      // 05d: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: iload 28
      // 065: sipush 28304
      // 068: lload 2
      // 069: lconst_1
      // 06a: lcmp
      // 06b: iflt 08f
      // 06e: ldc2_w 3936158139848868690
      // 071: lload 2
      // 072: lxor
      // 073: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ixor
      // 079: istore 29
      // 07b: aload 12
      // 07d: ifnonnull 434
      // 080: iload 28
      // 082: sipush 10573
      // 085: ldc2_w 4212309285201183877
      // 088: lload 2
      // 089: lxor
      // 08a: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ixor
      // 090: goto 09d
      // 093: ldc2_w -8432672845817182072
      // 096: lload 2
      // 097: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: istore 29
      // 09f: aload 12
      // 0a1: ifnonnull 434
      // 0a4: dload 6
      // 0a6: dconst_0
      // 0a7: dcmpl
      // 0a8: dup
      // 0a9: aload 12
      // 0ab: ifnull 105
      // 0ae: lconst_0
      // 0af: lload 2
      // 0b0: lcmp
      // 0b1: ifgt 446
      // 0b4: goto 0c1
      // 0b7: ldc2_w -8432672845817182072
      // 0ba: lload 2
      // 0bb: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: istore 28
      // 0c3: lconst_0
      // 0c4: lload 2
      // 0c5: lcmp
      // 0c6: ifge 0eb
      // 0c9: ifne 0e9
      // 0cc: iload 28
      // 0ce: sipush 16428
      // 0d1: lconst_1
      // 0d2: lload 2
      // 0d3: lcmp
      // 0d4: ifge 446
      // 0d7: ldc2_w 8003639777095137
      // 0da: lload 2
      // 0db: lxor
      // 0dc: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ixor
      // 0e2: istore 29
      // 0e4: aload 12
      // 0e6: ifnonnull 434
      // 0e9: iload 28
      // 0eb: sipush 31204
      // 0ee: ldc2_w 1654784433106670637
      // 0f1: lload 2
      // 0f2: lxor
      // 0f3: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: goto 105
      // 0fb: ldc2_w -8432672845817182072
      // 0fe: lload 2
      // 0ff: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: ixor
      // 106: ldc2_w -5010615526918030048
      // 109: lload 2
      // 10a: lcmp
      // 10b: ifgt 447
      // 10e: istore 29
      // 110: aload 12
      // 112: ifnonnull 434
      // 115: dconst_0
      // 116: dreturn
      // 117: ldc2_w -8432672845817182072
      // 11a: lload 2
      // 11b: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: aload 0
      // 122: getfield a/CFO.S [D
      // 125: sipush 26361
      // 128: ldc2_w 4984711677683485472
      // 12b: lload 2
      // 12c: lxor
      // 12d: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: daload
      // 133: dstore 13
      // 135: dload 8
      // 137: invokestatic java/lang/Math.log (D)D
      // 13a: ldc2_w 1.0E-9
      // 13d: dsub
      // 13e: dstore 15
      // 140: dload 6
      // 142: aload 12
      // 144: ifnull 174
      // 147: dconst_0
      // 148: dcmpl
      // 149: ifle 177
      // 14c: goto 159
      // 14f: ldc2_w -8432672845817182072
      // 152: lload 2
      // 153: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: dconst_0
      // 15a: dconst_1
      // 15b: dload 13
      // 15d: ddiv
      // 15e: dload 4
      // 160: dload 6
      // 162: ddiv
      // 163: dsub
      // 164: invokestatic java/lang/Math.max (DD)D
      // 167: goto 174
      // 16a: ldc2_w -8432672845817182072
      // 16d: lload 2
      // 16e: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: goto 178
      // 177: dconst_0
      // 178: dstore 17
      // 17a: aload 0
      // 17b: dload 4
      // 17d: dload 6
      // 17f: dload 17
      // 181: lload 10
      // 183: bipush 4
      // 184: anewarray 4
      // 187: dup_x2
      // 188: dup_x2
      // 189: pop
      // 18a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18d: bipush 3
      // 18e: swap
      // 18f: aastore
      // 190: dup_x2
      // 191: dup_x2
      // 192: pop
      // 193: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 196: bipush 2
      // 197: swap
      // 198: aastore
      // 199: dup_x2
      // 19a: dup_x2
      // 19b: pop
      // 19c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 19f: bipush 1
      // 1a0: swap
      // 1a1: aastore
      // 1a2: dup_x2
      // 1a3: dup_x2
      // 1a4: pop
      // 1a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a8: bipush 0
      // 1a9: swap
      // 1aa: aastore
      // 1ab: ldc2_w -8433753404880953883
      // 1ae: lload 2
      // 1af: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: aload 12
      // 1b6: ifnull 1e2
      // 1b9: dload 15
      // 1bb: lload 2
      // 1bc: lconst_1
      // 1bd: lcmp
      // 1be: iflt 1e1
      // 1c1: dcmpg
      // 1c2: ifgt 1de
      // 1c5: goto 1d2
      // 1c8: ldc2_w -8432672845817182072
      // 1cb: lload 2
      // 1cc: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: dconst_0
      // 1d3: dreturn
      // 1d4: ldc2_w -8432672845817182072
      // 1d7: lload 2
      // 1d8: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: dconst_1
      // 1df: dload 13
      // 1e1: ddiv
      // 1e2: dstore 19
      // 1e4: dload 17
      // 1e6: dstore 21
      // 1e8: dload 17
      // 1ea: dload 19
      // 1ec: dadd
      // 1ed: dstore 23
      // 1ef: bipush 0
      // 1f0: istore 25
      // 1f2: iload 25
      // 1f4: sipush 3524
      // 1f7: ldc2_w 4594693352567513118
      // 1fa: lload 2
      // 1fb: lxor
      // 1fc: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: if_icmpge 2b0
      // 204: aload 0
      // 205: dload 4
      // 207: dload 6
      // 209: aload 12
      // 20b: ifnull 2bd
      // 20e: dload 23
      // 210: lload 2
      // 211: lconst_1
      // 212: lcmp
      // 213: ifle 2bf
      // 216: aload 12
      // 218: ifnull 2bf
      // 21b: goto 228
      // 21e: ldc2_w -8432672845817182072
      // 221: lload 2
      // 222: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: athrow
      // 228: lload 10
      // 22a: bipush 4
      // 22b: anewarray 4
      // 22e: dup_x2
      // 22f: dup_x2
      // 230: pop
      // 231: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 234: bipush 3
      // 235: swap
      // 236: aastore
      // 237: dup_x2
      // 238: dup_x2
      // 239: pop
      // 23a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 23d: bipush 2
      // 23e: swap
      // 23f: aastore
      // 240: dup_x2
      // 241: dup_x2
      // 242: pop
      // 243: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 246: bipush 1
      // 247: swap
      // 248: aastore
      // 249: dup_x2
      // 24a: dup_x2
      // 24b: pop
      // 24c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 24f: bipush 0
      // 250: swap
      // 251: aastore
      // 252: ldc2_w -8433753404880953883
      // 255: lload 2
      // 256: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: dload 15
      // 25d: dcmpl
      // 25e: ifle 2b0
      // 261: goto 26e
      // 264: ldc2_w -8432672845817182072
      // 267: lload 2
      // 268: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: athrow
      // 26e: dload 23
      // 270: dstore 21
      // 272: aload 12
      // 274: lload 2
      // 275: lconst_0
      // 276: lcmp
      // 277: ifle 2ad
      // 27a: ifnull 2ab
      // 27d: dload 19
      // 27f: ldc2_w 2.0
      // 282: dmul
      // 283: dstore 19
      // 285: dload 17
      // 287: lconst_0
      // 288: lload 2
      // 289: lcmp
      // 28a: ifgt 29d
      // 28d: dload 19
      // 28f: dadd
      // 290: dstore 23
      // 292: dload 23
      // 294: invokestatic java/lang/Double.isFinite (D)Z
      // 297: ifne 2a8
      // 29a: ldc2_w Infinity
      // 29d: dreturn
      // 29e: ldc2_w -8432672845817182072
      // 2a1: lload 2
      // 2a2: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: athrow
      // 2a8: iinc 25 1
      // 2ab: aload 12
      // 2ad: ifnonnull 1f2
      // 2b0: ldc2_w 8842694310611370645
      // 2b3: lload 2
      // 2b4: lcmp
      // 2b5: ifle 31b
      // 2b8: aload 0
      // 2b9: dload 4
      // 2bb: dload 6
      // 2bd: dload 23
      // 2bf: lload 10
      // 2c1: bipush 4
      // 2c2: anewarray 4
      // 2c5: dup_x2
      // 2c6: dup_x2
      // 2c7: pop
      // 2c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2cb: bipush 3
      // 2cc: swap
      // 2cd: aastore
      // 2ce: dup_x2
      // 2cf: dup_x2
      // 2d0: pop
      // 2d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2d4: bipush 2
      // 2d5: swap
      // 2d6: aastore
      // 2d7: dup_x2
      // 2d8: dup_x2
      // 2d9: pop
      // 2da: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2dd: bipush 1
      // 2de: swap
      // 2df: aastore
      // 2e0: dup_x2
      // 2e1: dup_x2
      // 2e2: pop
      // 2e3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2e6: bipush 0
      // 2e7: swap
      // 2e8: aastore
      // 2e9: ldc2_w -8433753404880953883
      // 2ec: lload 2
      // 2ed: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: dload 15
      // 2f4: dcmpl
      // 2f5: aload 12
      // 2f7: ifnull 319
      // 2fa: ifle 318
      // 2fd: goto 30a
      // 300: ldc2_w -8432672845817182072
      // 303: lload 2
      // 304: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: athrow
      // 30a: ldc2_w Infinity
      // 30d: dreturn
      // 30e: ldc2_w -8432672845817182072
      // 311: lload 2
      // 312: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: athrow
      // 318: bipush 0
      // 319: istore 25
      // 31b: iload 25
      // 31d: sipush 3524
      // 320: ldc2_w 4594693352567513118
      // 323: lload 2
      // 324: lxor
      // 325: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: if_icmpge 429
      // 32d: ldc2_w 0.5
      // 330: aload 12
      // 332: lload 2
      // 333: lconst_0
      // 334: lcmp
      // 335: iflt 33d
      // 338: ifnull 433
      // 33b: aload 12
      // 33d: ifnull 433
      // 340: goto 34d
      // 343: ldc2_w -8432672845817182072
      // 346: lload 2
      // 347: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: athrow
      // 34d: dload 21
      // 34f: dload 23
      // 351: dadd
      // 352: dmul
      // 353: dstore 26
      // 355: dload 26
      // 357: lload 2
      // 358: lconst_0
      // 359: lcmp
      // 35a: iflt 365
      // 35d: dload 21
      // 35f: dcmpg
      // 360: ifle 429
      // 363: dload 26
      // 365: lload 2
      // 366: lconst_0
      // 367: lcmp
      // 368: ifle 3e9
      // 36b: aload 12
      // 36d: ifnull 3e9
      // 370: goto 37d
      // 373: ldc2_w -8432672845817182072
      // 376: lload 2
      // 377: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: athrow
      // 37d: dload 23
      // 37f: dcmpl
      // 380: iflt 3a2
      // 383: goto 390
      // 386: ldc2_w -8432672845817182072
      // 389: lload 2
      // 38a: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: athrow
      // 390: aload 12
      // 392: ifnonnull 429
      // 395: goto 3a2
      // 398: ldc2_w -8432672845817182072
      // 39b: lload 2
      // 39c: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: athrow
      // 3a2: aload 0
      // 3a3: dload 4
      // 3a5: dload 6
      // 3a7: dload 26
      // 3a9: lload 10
      // 3ab: bipush 4
      // 3ac: anewarray 4
      // 3af: dup_x2
      // 3b0: dup_x2
      // 3b1: pop
      // 3b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b5: bipush 3
      // 3b6: swap
      // 3b7: aastore
      // 3b8: dup_x2
      // 3b9: dup_x2
      // 3ba: pop
      // 3bb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3be: bipush 2
      // 3bf: swap
      // 3c0: aastore
      // 3c1: dup_x2
      // 3c2: dup_x2
      // 3c3: pop
      // 3c4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c7: bipush 1
      // 3c8: swap
      // 3c9: aastore
      // 3ca: dup_x2
      // 3cb: dup_x2
      // 3cc: pop
      // 3cd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3d0: bipush 0
      // 3d1: swap
      // 3d2: aastore
      // 3d3: ldc2_w -8433753404880953883
      // 3d6: lload 2
      // 3d7: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: goto 3e9
      // 3df: ldc2_w -8432672845817182072
      // 3e2: lload 2
      // 3e3: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: athrow
      // 3e9: aload 12
      // 3eb: ifnull 41f
      // 3ee: dload 15
      // 3f0: dcmpl
      // 3f1: ifle 410
      // 3f4: goto 401
      // 3f7: ldc2_w -8432672845817182072
      // 3fa: lload 2
      // 3fb: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: athrow
      // 401: dload 26
      // 403: dstore 21
      // 405: lconst_0
      // 406: lload 2
      // 407: lcmp
      // 408: ifge 424
      // 40b: aload 12
      // 40d: ifnonnull 421
      // 410: dload 26
      // 412: goto 41f
      // 415: ldc2_w -8432672845817182072
      // 418: lload 2
      // 419: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41e: athrow
      // 41f: dstore 23
      // 421: iinc 25 1
      // 424: aload 12
      // 426: ifnonnull 31b
      // 429: lload 2
      // 42a: ldc2_w 3406785924542228474
      // 42d: lcmp
      // 42e: ifgt 32d
      // 431: dload 23
      // 433: dreturn
      // 434: iload 29
      // 436: iload 28
      // 438: ixor
      // 439: sipush 10573
      // 43c: ldc2_w 4212309285201183877
      // 43f: lload 2
      // 440: lxor
      // 441: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 446: ixor
      // 447: tableswitch 29 0 3 -806 -806 -931 -818
      // 464: aconst_null
      // 465: athrow
      // try (45 -> 48): 49 java/lang/IllegalArgumentException
      // try (65 -> 74): 75 java/lang/IllegalArgumentException
      // try (80 -> 88): 93 java/lang/IllegalArgumentException
      // try (115 -> 123): 124 java/lang/IllegalArgumentException
      // try (134 -> 138): 138 java/lang/IllegalArgumentException
      // try (156 -> 162): 163 java/lang/IllegalArgumentException
      // try (159 -> 176): 177 java/lang/IllegalArgumentException
      // try (184 -> 231): 232 java/lang/IllegalArgumentException
      // try (224 -> 238): 238 java/lang/IllegalArgumentException
      // try (261 -> 273): 274 java/lang/IllegalArgumentException
      // try (266 -> 315): 316 java/lang/IllegalArgumentException
      // try (340 -> 345): 345 java/lang/IllegalArgumentException
      // try (360 -> 399): 400 java/lang/IllegalArgumentException
      // try (398 -> 406): 406 java/lang/IllegalArgumentException
      // try (419 -> 428): 429 java/lang/IllegalArgumentException
      // try (438 -> 453): 454 java/lang/IllegalArgumentException
      // try (446 -> 461): 462 java/lang/IllegalArgumentException
      // try (458 -> 468): 469 java/lang/IllegalArgumentException
      // try (466 -> 511): 512 java/lang/IllegalArgumentException
      // try (516 -> 521): 522 java/lang/IllegalArgumentException
      // try (532 -> 535): 536 java/lang/IllegalArgumentException
   }

   private double p(Object[] param1) {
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
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Double
      // 11: invokevirtual java/lang/Double.doubleValue ()D
      // 14: dstore 4
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast java/lang/Double
      // 1c: invokevirtual java/lang/Double.doubleValue ()D
      // 1f: dstore 6
      // 21: dup
      // 22: bipush 3
      // 23: aaload
      // 24: checkcast java/lang/Long
      // 27: invokevirtual java/lang/Long.longValue ()J
      // 2a: lstore 8
      // 2c: pop
      // 2d: getstatic a/CFO.a J
      // 30: lload 8
      // 32: lxor
      // 33: lstore 8
      // 35: ldc2_w 5323813107258506886
      // 38: lload 8
      // 3a: invokedynamic ý (JJ)[I bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: astore 10
      // 41: dload 4
      // 43: aload 10
      // 45: ifnull a5
      // 48: dconst_0
      // 49: dcmpl
      // 4a: ifle a4
      // 4d: goto 5b
      // 50: ldc2_w 5327558746283101086
      // 53: lload 8
      // 55: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: dload 2
      // 5c: aload 10
      // 5e: ifnull a5
      // 61: goto 6f
      // 64: ldc2_w 5327558746283101086
      // 67: lload 8
      // 69: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: dload 4
      // 71: ddiv
      // 72: invokestatic java/lang/Double.isFinite (D)Z
      // 75: ifeq a4
      // 78: goto 86
      // 7b: ldc2_w 5327558746283101086
      // 7e: lload 8
      // 80: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: dload 4
      // 88: invokestatic java/lang/Math.log (D)D
      // 8b: dload 6
      // 8d: dload 2
      // 8e: dload 4
      // 90: ddiv
      // 91: dadd
      // 92: invokestatic java/lang/Math.log (D)D
      // 95: dadd
      // 96: goto a8
      // 99: ldc2_w 5327558746283101086
      // 9c: lload 8
      // 9e: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: dload 2
      // a5: invokestatic java/lang/Math.log (D)D
      // a8: dstore 11
      // aa: dload 11
      // ac: aload 0
      // ad: getfield a/CFO.S [D
      // b0: sipush 26361
      // b3: ldc2_w 4984686618525173814
      // b6: lload 8
      // b8: lxor
      // b9: invokedynamic h (IJ)I bsm=a/CFO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: daload
      // bf: dload 6
      // c1: dmul
      // c2: dsub
      // c3: dreturn
      // try (34 -> 40): 41 java/lang/IllegalArgumentException
      // try (37 -> 48): 49 java/lang/IllegalArgumentException
      // try (45 -> 57): 58 java/lang/IllegalArgumentException
      // try (53 -> 72): 72 java/lang/IllegalArgumentException
   }

   static {
      long var20 = a ^ 132696093023571L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[11];
      int var16 = 0;
      String var15 = "\u0099koô\u0015\bá\u0004\u009b©L\u0001%\u0000Ç½´^3\u0010ü#î<\u0018¤DQÚYÓÀk\u000fm\u0012Fwÿô\u008b\u000fføËÜ±\u0095×(\u001d\u009e\u0000Ýhï\u0017¢n)K;âoK\u0087\u008c\u0084Ad\u001bàl\u0099q\u001f^ \u0001þôéÿ?Æ½¡\u0017ÝL \u009c\u008f@\u0095pªÁ<añ\u0012³} (\u0082\u001b,\u0093l%ÿÕ\u0089È\rÁ±\u0090C\u0019Ì\u0018lDN|bWº³\u009aY\u008dÚj\u009cH\r²ÌUyC\u0002>E(\u0080×ûÇèØ\u009a\u009d4ð+@ýkÎ`°#\u0002\u009f0>s\u0091¨cbvÄ\u008aò×Â\u0001\u0082_\f\"\u0085K\u0010Ù5ýÖn:\u008a?ôéTµ\u008fWÖÚ\u0010gæ\n\u0097j#£ýv\u001ds^ðS\u0094A(Iå\u008c~®\u0018´Ùâ|\u000f@\b\r\u009c÷ð¼,4±\u0092<\u0081èS\\æ5rZÊL õªÓ)\u007f¯";
      int var17 = "\u0099koô\u0015\bá\u0004\u009b©L\u0001%\u0000Ç½´^3\u0010ü#î<\u0018¤DQÚYÓÀk\u000fm\u0012Fwÿô\u008b\u000fføËÜ±\u0095×(\u001d\u009e\u0000Ýhï\u0017¢n)K;âoK\u0087\u008c\u0084Ad\u001bàl\u0099q\u001f^ \u0001þôéÿ?Æ½¡\u0017ÝL \u009c\u008f@\u0095pªÁ<añ\u0012³} (\u0082\u001b,\u0093l%ÿÕ\u0089È\rÁ±\u0090C\u0019Ì\u0018lDN|bWº³\u009aY\u008dÚj\u009cH\r²ÌUyC\u0002>E(\u0080×ûÇèØ\u009a\u009d4ð+@ýkÎ`°#\u0002\u009f0>s\u0091¨cbvÄ\u008aò×Â\u0001\u0082_\f\"\u0085K\u0010Ù5ýÖn:\u008a?ôéTµ\u008fWÖÚ\u0010gæ\n\u0097j#£ýv\u001ds^ðS\u0094A(Iå\u008c~®\u0018´Ùâ|\u000f@\b\r\u009c÷ð¼,4±\u0092<\u0081èS\\æ5rZÊL õªÓ)\u007f¯"
         .length();
      char var14 = 24;
      int var25 = -1;

      label69:
      while (true) {
         String var26 = var15.substring(++var25, var25 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var26.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var25 += var14) >= var17) {
                     b = var18;
                     d = new ConcurrentHashMap();
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[25];
                     int var3 = 0;
                     String var4 = "9|\u001a×æÆ\n\u009d;:\u00ad\u008c\u007fQÈ£-ìk\u0016'`z\r_ÿ\u001f¤W\u000e\u0086ö7F ê\bÏq\u0085\u009cÂsø\n\t\u0000Íá:¢ÄÉõZyC\u009b\u0089\\\u001b\u0089éyÞOË\b\u008bK\u0081A\u0006\u0017ÿ¬_W¦\u008f\tc\u008f\u00adø±{\u0015\u0084ñ~îX(å=n\u008cÀz`\u0012nÜÜ\u0016{d\u0011y\bÒB\u001fþÓÑ§\u001c\u007f\u000b3>\u008f\u001e\u0012.\u009f\u0086\u0016}T\u007f\u0010Õ\u0010AqgçSþÚ~\u008a\u0019\u0006£Î\u0012#¼Oz6ò;2%ðJ\u0004äè\u0099\u0010¼\nÝ\u008e®JG<iT\u0090Ø\u001cµÚ\u0017$2";
                     int var5 = "9|\u001a×æÆ\n\u009d;:\u00ad\u008c\u007fQÈ£-ìk\u0016'`z\r_ÿ\u001f¤W\u000e\u0086ö7F ê\bÏq\u0085\u009cÂsø\n\t\u0000Íá:¢ÄÉõZyC\u009b\u0089\\\u001b\u0089éyÞOË\b\u008bK\u0081A\u0006\u0017ÿ¬_W¦\u008f\tc\u008f\u00adø±{\u0015\u0084ñ~îX(å=n\u008cÀz`\u0012nÜÜ\u0016{d\u0011y\bÒB\u001fþÓÑ§\u001c\u007f\u000b3>\u008f\u001e\u0012.\u009f\u0086\u0016}T\u007f\u0010Õ\u0010AqgçSþÚ~\u008a\u0019\u0006£Î\u0012#¼Oz6ò;2%ðJ\u0004äè\u0099\u0010¼\nÝ\u008e®JG<iT\u0090Ø\u001cµÚ\u0017$2"
                        .length();
                     byte var2 = 0;

                     label51:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var29 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var29[var10001] = var47;
                                 if (var2 >= var5) {
                                    f = var6;
                                    i = new ConcurrentHashMap();
                                    h = b<"h">(14655, var20 ^ 8039772059521486565L);
                                    w = b<"h">(2440, var20 ^ 1321228156864446040L);
                                    c = b<"h">(7975, var20 ^ 737340230225504508L);
                                    D = b<"h">(1288, var20 ^ 1689714899599536844L);
                                    E = b<"h">(5978, var20 ^ 1213420644991082627L);
                                    z = b<"h">(28143, var20 ^ 1908543630358862392L);
                                    Z = b<"h">(3400, var20 ^ 3381891945004743317L);
                                    n = b<"h">(22342, var20 ^ 4154860038456172679L);
                                    A = b<"h">(812, var20 ^ 7390125424526603519L);
                                    L = b<"h">(3660, var20 ^ 2976019642677836172L);
                                    Y = b<"h">(15559, var20 ^ 2546027278218201856L);

                                    label40: {
                                       try {
                                          if (!CFO.class.desiredAssertionStatus()) {
                                             var30 = true;
                                             break label40;
                                          }
                                       } catch (IllegalArgumentException var22) {
                                          throw c<"ý">(var22, -8005861402813001068L, var20);
                                       }

                                       var30 = false;
                                    }

                                    g = var30;
                                    R = c<"ý">(0.5, 0.0, -8006192536514427152L, var20);
                                    l = c<"ý">(0.5, 0.15, -8006192536514427152L, var20);
                                    t = c<"ý">(0.5, 0.3, -8006192536514427152L, var20);
                                    G = c<"ý">(0.15, 0.86, -8006208153727998419L, var20);
                                    return;
                                 }
                                 break;
                              default:
                                 var29[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label51;
                                 }

                                 var4 = "H<\u0002úïÐR\u001cxõÚýwt\u0014f";
                                 var5 = "H<\u0002úïÐR\u001cxõÚýwt\u0014f".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var29 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var25);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var25 += var14) < var17) {
                     var14 = var15.charAt(var25);
                     continue label69;
                  }

                  var15 = "\u0019#F{îÆ¦\t\u0019\u0098#@9ò/«0D;ËÊöØ'\u0018¦3\u0095è\u0019R{¿\u0094\u001eÁÿô\u0004\u008dÑ£ufæ\u0086\u009bÓ±";
                  var17 = "\u0019#F{îÆ¦\t\u0019\u0098#@9ò/«0D;ËÊöØ'\u0018¦3\u0095è\u0019R{¿\u0094\u001eÁÿô\u0004\u008dÑ£ufæ\u0086\u009bÓ±".length();
                  var14 = 24;
                  var25 = -1;
            }

            var26 = var15.substring(++var25, var25 + var14);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25089;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/CFO", var11);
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
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/CFO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10034;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])k.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            k.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CFO", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/CFO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      }

      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 53;
         case 1 -> 16;
         case 2 -> 18;
         case 3 -> 22;
         case 4 -> 1;
         case 5 -> 56;
         case 6 -> 42;
         case 7 -> 19;
         case 8 -> 13;
         case 9 -> 10;
         case 10 -> 49;
         case 11 -> 29;
         case 12 -> 57;
         case 13 -> 40;
         case 14 -> 15;
         case 15 -> 46;
         case 16 -> 5;
         case 17 -> 30;
         case 18 -> 52;
         case 19 -> 21;
         case 20 -> 51;
         case 21 -> 38;
         case 22 -> 2;
         case 23 -> 62;
         case 24 -> 8;
         case 25 -> 50;
         case 26 -> 17;
         case 27 -> 6;
         case 28 -> 44;
         case 29 -> 32;
         case 30 -> 54;
         case 31 -> 12;
         case 32 -> 20;
         case 33 -> 34;
         case 34 -> 24;
         case 35 -> 27;
         case 36 -> 36;
         case 37 -> 61;
         case 38 -> 59;
         case 39 -> 58;
         case 40 -> 26;
         case 41 -> 3;
         case 42 -> 37;
         case 43 -> 39;
         case 44 -> 23;
         case 45 -> 47;
         case 46 -> 63;
         case 47 -> 14;
         case 48 -> 9;
         case 49 -> 48;
         case 50 -> 11;
         case 51 -> 45;
         case 52 -> 43;
         case 53 -> 25;
         case 54 -> 33;
         case 55 -> 41;
         case 56 -> 55;
         case 57 -> 60;
         case 58 -> 7;
         case 59 -> 28;
         case 60 -> 31;
         case 61 -> 0;
         case 62 -> 35;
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

      o[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      m[0] = "_^O\u0011\\";
      m[1] = long.class;
      o[1] = "java/lang/Long";
      m[2] = "\tt\\[\u0013g\u0002{M\u0014tg\u000fpM[QJ\u0011r_WXe\u0017PRYX{\u0017|ET";
      m[3] = ")qU?";
      m[4] = "40";
      m[5] = "\u001e\u001c>k \u000bk<5d1D\n2>o5\u001e~";
      m[6] = double.class;
      o[6] = "java/lang/Double";
      m[7] = "N:gy";
      m[8] = "\fH\u000f\u0016;\u001f\u0007G\u001eYF\u0007\u0014@\u0017\u0010";
      m[9] = "K\f$G";
      m[10] = boolean.class;
      o[10] = "java/lang/Boolean";
      m[11] = "w|\u000f)";
      m[12] = void.class;
      o[12] = "java/lang/Void";
      m[13] = "/\u001f";
      m[14] = "Lw\u000bIe\u00059W\u0000FtJXY\u000bMp\u0010,";
      m[15] = "\u001aQ";
      m[16] = "\u00036";
      m[17] = "yC\u0006}\u0005,\fc\rr\u0014cmm\u0006y\u00109\u0019";
      m[18] = "U?&U1B \u001f-Z \rA\u0011&Q$W5";
      m[19] = "Nc\u001c_";
      m[20] = "/O";
      m[21] = "\u00160\u001b?\u0005N\u001d?\npd@\u00164\u000e*";
      m[22] = "L//^\u001e%Crz1'EIv9U\u001f5Cw>AayB38C\u0018|@5~1";
      m[23] = "B% \u001a\u0017\u0012Mxuu\u0012rG|6\u0011\u0016\u0002M}1\u0005hNL97\u0007\u0011KN?qu";
      m[24] = "Afl^8*N;91.J\u0011\u007f?L::\u0018\u007fl@GsT>\u007fL7zTms1";
      m[25] = "\bt'e \u0002\u0003 m:\u001b\n8\"#e\u007f\u001eV&q.%r\byno}O\u0005g\u007f)\u001b";
      m[26] = "h5{%\u001a\u001c;5v5{$U<)-G\u0004(f):\u0006dh`s#\u0003Zmcj-{]mw-?\u0006\u0007m`l_";
      m[27] = "WpU&\u0019'X-\u0000I\u001bGS/Yx[}S+B5f{YlB;\u001f~[j\u0004IZ GlI0_\"A*;u\u0001>GgBp\u00038\u0001\u0015";
      m[28] = "$\u001e\u0004\u0001\t\r+CQn\u0019mq\u001c\u0013\u0017\u0004\u0014t\u001e\u0015QvQ*\u0002\u0013\u001c\u000fT(\u0004Un\u001f\b#\u0014\u0015\u000e\u0010Uv{";
      m[29] = "dU\u0016&Nrk\bCIq\u00121W\u00010Ck4U\u0007v1.jI\u0001;H+hOGIXwc_\u0007)W*60";
      m[30] = "\u0018O3?Z|\u0017\u0012fPA\u001c\u001c\u0010?a\u0018&\u001c\u0014$,% \u0016S$\"\\%\u0014UbP\u0019{\bS/)\u001cy\u000e\u0015]lBe\bX$i@cN*";
      m[31] = "9_Gw~g2\u000b\r(E^\t\tCw!{g\r\u0011<{\u0017";
      m[32] = "\u0002\u0015\\;\u001a2R\u0010\u00195**nPA2S;\u0017UC4\u0015IR\u000b_2X0W\tYt*vQ\\B'Dr\u0003\u0017\u0018K";
      m[33] = "L\u0005(M+\u0005CX}\"$eI\\>F*\u0015C]9RT\f@\u000e)]4\u0003\u001d[F";
      m[34] = "xF}1-m}\u001cit_\u0014BBwq#+x\u0012w/3P";
      m[35] = "F\u0014Sk\u000b%@\t]mo\u001bxOH*\u0016%\u0001JJ,PWGL\u001f7\u00039C\u001eTmo";
      m[36] = "7Ya]\u0014Ig\\$S$x[\u001c|T]@\"\u0019~R\u001b2";
      m[37] = "\u000edAw~)\u00019\u0014\u0018^I^9]$a4\u00049Je\u0001 \u0002o@ga/_:/";
      m[38] = "\u001aTrBnf\u0015\t'-k\u0006\u001e\u000b~\u001c,<\u001e\u000feQ\u0011:\u0014He_h?\u0016N#--a\nHnT(c\f\u000e\u001c\u0012.6\u0017]r\u0016|}M1";
      m[39] = "qc.j]Q!fkdmt\u001d&3c\u0014Xd#1eR*";
      m[40] = "p^\b\u00161&\u007f\u0003]y\u0013F%\\\u001f\u0000<? ^\u0019FNz~B\u001f\u000b7\u007f|DYy#|{\n[C#x`GfFqv}W\bB#=';";
      m[41] = "\nF\u0013Yja\u0005\u001bF6m\u0001\u000f\u001f\u0005Rkq\u0005\u001e\u0002F\u0015=\u0004Z\u0004Dl8\u0006\\B6";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4], false, CFO.class.getClassLoader());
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

      String var6 = o[var4];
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
            var12 = b(1526214455531688L, 0L);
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

      String var6 = o[var4];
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
            var23 = b(1526214455531688L, 0L);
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
            var23 = b(1526214455531688L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 246 && var8 != 's' && var8 != 249 && var8 != 254) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)m[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 253) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)m[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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
         throw new RuntimeException("a/CFO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
