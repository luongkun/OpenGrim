package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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

class Ty {
   private final List<Rv> e;
   private final UUID D;
   private boolean O;
   private static final long a = odd.ZB(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[7];
   private static final String[] j = new String[7];

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private Ty(zr var1, int var2, float var3, long var4, od var6, float var7, long var8) {
      var8 = a ^ var8;
      long var10001 = var8 ^ 31413832977647L;
      int var10 = (int)((var8 ^ 31413832977647L) >>> 48);
      int var11 = (int)((var8 ^ 31413832977647L) << 16 >>> 32);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = var8 ^ 90461787267726L;
      String[] var10000 = c<"B">(1308195837937530674L, var8);
      super();
      this.e = new ArrayList<>();
      String[] var15 = var10000;
      this.O = (boolean)a<"g">(20059, 7257085980630169887L ^ var8);
      this.D = var1.i();
      mz var16 = var1.f();
      float var17 = var1.m();
      float var18 = var1.T();
      mz var19 = new mz(var16.l, var16.W + var18 * 0.5, var16.T);
      float var20 = (float)Math.sqrt(var17 * var17 + var18 * var18);
      T var21 = ia.N().i().o(var1, ia.N().M().x(false));
      if (var21 == null) {
         double var22 = Math.toRadians(var1.q());
         if (0L >= var8) {
            return;
         }

         try {
            double var10010 = Math.sin(var22);
            double var10011 = Math.cos(var22);
            Object[] var10016 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, var4, var6};
            var10016[10] = var3;
            var10016[9] = var10011;
            var10016[8] = var10010;
            var10016[7] = var7;
            var10016[6] = var20;
            var10016[5] = var18;
            var10016[4] = var17;
            var10016[3] = var19;
            var10016[2] = var16;
            var10016[1] = var13;
            var10016[0] = var2;
            this.y(var10016);
            if (var15 == null) {
               return;
            }
         } catch (Pl var25) {
            throw c<"B">(var25, 1308128640289024749L, var8);
         }
      }

      try {
         char var10003 = (char)var10;
         Object[] var10014 = new Object[]{null, null, null, null, null, null, null, null, null, null, var6, Integer.valueOf((short)var12)};
         var10014[9] = var4;
         var10014[8] = var11;
         var10014[7] = var3;
         var10014[6] = var7;
         var10014[5] = var20;
         var10014[4] = var19;
         var10014[3] = var16;
         var10014[2] = Integer.valueOf(var10003);
         var10014[1] = var21;
         var10014[0] = var2;
         this.n(var10014);
      } catch (Pl var24) {
         throw c<"B">(var24, 1308128640289024749L, var8);
      }
   }

   private void F(Object[] param1) {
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
      // 0a: lstore 4
      // 0c: pop
      // 0d: getstatic a/Ty.a J
      // 10: lload 4
      // 12: lxor
      // 13: lstore 4
      // 15: ldc2_w 6995406160161227777
      // 18: lload 4
      // 1a: invokedynamic B (JJ)[Ljava/lang/String; bsm=a/Ty.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: astore 6
      // 21: aload 0
      // 22: aload 6
      // 24: ifnonnull 5f
      // 27: getfield a/Ty.e Ljava/util/List;
      // 2a: aload 1
      // 2b: bipush 0
      // 2c: aaload
      // 2d: checkcast java/lang/Long
      // 30: invokevirtual java/lang/Long.longValue ()J
      // 33: invokestatic a/Rv.n (Ljava/util/List;J)V
      // 36: aload 0
      // 37: getfield a/Ty.e Ljava/util/List;
      // 3a: invokeinterface java/util/List.isEmpty ()Z 1
      // 3f: ifeq 70
      // 42: goto 50
      // 45: ldc2_w 6995323776043145694
      // 48: lload 4
      // 4a: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ty.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: goto 5f
      // 54: ldc2_w 6995323776043145694
      // 57: lload 4
      // 59: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ty.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: sipush 2227
      // 62: ldc2_w 3743492804347137221
      // 65: lload 4
      // 67: lxor
      // 68: invokedynamic g (IJ)I bsm=a/Ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: putfield a/Ty.O Z
      // 70: return
      // try (16 -> 30): 31 a/Pl
      // try (19 -> 36): 37 a/Pl
   }

   private void n(Object[] var1) {
      int var9 = (Integer)var1[11];
      int var3 = (Integer)var1[2];
      float var8 = (Float)var1[5];
      float var11 = (Float)var1[6];
      float var5 = (Float)var1[7];
      long var13 = (Long)var1[9];
      int var4 = (Integer)var1[8];
      od var12 = (od)var1[10];
      int var10 = (Integer)var1[0];
      mz var6 = (mz)var1[4];
      long var15 = ((long)var3 << 48 | (long)var4 << 32 >>> 16 | (long)var9 << 48 >>> 48) ^ a;
      long var17 = var15 ^ 108196550637558L;
      String[] var10000 = c<"B">(-7357840242494882570L, var15);
      int var20 = 0;
      String[] var19 = var10000;

      while (var20 < var10) {
         DY var21 = ((T)var1[1]).C((mz)var1[3]);
         mz var10002 = var21.Bg();
         Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, var21.uB(), var12};
         var10013[7] = var21.ug();
         var10013[6] = var13;
         var10013[5] = var5;
         var10013[4] = var11;
         var10013[3] = var17;
         var10013[2] = var8;
         var10013[1] = var6;
         var10013[0] = var10002;
         this.e(var10013);
         var20++;
         if (var19 != null) {
            break;
         }
      }
   }

   private void y(Object[] var1) {
      float var5 = (Float)var1[7];
      int var3 = (Integer)var1[0];
      float var15 = (Float)var1[6];
      float var16 = (Float)var1[10];
      mz var17 = (mz)var1[3];
      od var2 = (od)var1[12];
      long var8 = (Long)var1[1];
      double var13 = (Double)var1[9];
      long var6 = (Long)var1[11];
      float var10 = (Float)var1[4];
      float var4 = (Float)var1[5];
      mz var18 = (mz)var1[2];
      double var11 = (Double)var1[8];
      var8 = a ^ var8;
      long var19 = var8 ^ 49147916736919L;
      String[] var10000 = c<"B">(-5223333770585861481L, var8);
      int var22 = 0;
      String[] var21 = var10000;

      while (var22 < var3) {
         double var23 = J1.P(0.0F, (float) (Math.PI * 2));
         double var25 = Math.acos(J1.P(-1.0F, 1.0F));
         double var27 = Math.cbrt(J1.P(0.0F, 1.0F));
         double var29 = var10 * 0.45 * var27 * Math.sin(var25) * Math.cos(var23);
         double var31 = var4 * 0.45 * var27 * Math.cos(var25) + var4 * 0.5;
         double var33 = var10 * 0.45 * var27 * Math.sin(var25) * Math.sin(var23);
         double var35 = var29 * var13 - var33 * var11;
         double var37 = var29 * var11 + var33 * var13;
         float var39 = Rv.a(var29 + var10 * 0.5, var10);
         float var40 = Rv.a(var31, var4);
         mz var10002 = new mz(var18.l + var35, var18.W + var31, var18.T + var37);
         Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, var40, var2};
         var10013[7] = var39;
         var10013[6] = var6;
         var10013[5] = var16;
         var10013[4] = var5;
         var10013[3] = var19;
         var10013[2] = var15;
         var10013[1] = var17;
         var10013[0] = var10002;
         this.e(var10013);
         var22++;
         if (var21 != null) {
            break;
         }
      }
   }

   private void e(Object[] var1) {
      long var3 = (Long)var1[6];
      long var6 = (Long)var1[3];
      float var10 = (Float)var1[2];
      mz var5 = (mz)var1[1];
      mz var9 = (mz)var1[0];
      float var11 = (Float)var1[5];
      float var12 = (Float)var1[4];
      var6 = a ^ var6;
      long var14 = var6 ^ 94455177563602L;
      mz var16 = CNs.G(var9, var5, var12);
      float var17 = CNs.a(var10, var12);
      float var18 = var11 * J1.P(0.85F, 1.15F);
      float var10001 = (float)var9.F(var5);
      Object[] var10005 = new Object[]{null, null, null, var14};
      var10005[2] = var10;
      var10005[1] = var10001;
      var10005[0] = var3;
      long[] var19 = Z(var10005);
      this.e
         .add(
            new Rv(
               var9,
               var16,
               var17,
               var18,
               var19[0],
               Math.max(b<"s">(22241, 7043542434597287285L ^ var6), var19[0] / b<"s">(12850, 5688547265689178535L ^ var6)),
               var19[1],
               var19[2],
               (Float)var1[7],
               (Float)var1[8],
               (od)var1[9]
            )
         );
   }

   private static long[] Z(Object[] param0) {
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
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Float
      // 12: invokevirtual java/lang/Float.floatValue ()F
      // 15: fstore 3
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast java/lang/Long
      // 1c: invokevirtual java/lang/Long.longValue ()J
      // 1f: lstore 5
      // 21: dup
      // 22: bipush 3
      // 23: aaload
      // 24: checkcast java/lang/Long
      // 27: invokevirtual java/lang/Long.longValue ()J
      // 2a: lstore 1
      // 2b: pop
      // 2c: getstatic a/Ty.a J
      // 2f: lload 1
      // 30: lxor
      // 31: lstore 1
      // 32: ldc2_w -6645196734798657838
      // 35: lload 1
      // 36: invokedynamic B (JJ)[Ljava/lang/String; bsm=a/Ty.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: astore 7
      // 3d: fload 3
      // 3e: aload 7
      // 40: ifnonnull 70
      // 43: ldc_w 0.001
      // 46: fcmpl
      // 47: ifle 73
      // 4a: goto 57
      // 4d: ldc2_w -6645261392647185651
      // 50: lload 1
      // 51: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ty.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: fconst_1
      // 58: fload 4
      // 5a: fload 3
      // 5b: ldc_w 0.5
      // 5e: fmul
      // 5f: fdiv
      // 60: invokestatic java/lang/Math.min (FF)F
      // 63: goto 70
      // 66: ldc2_w -6645261392647185651
      // 69: lload 1
      // 6a: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ty.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: goto 74
      // 73: fconst_0
      // 74: fstore 8
      // 76: sipush 19326
      // 79: fconst_1
      // 7a: fload 8
      // 7c: ldc_w 0.7
      // 7f: fmul
      // 80: fsub
      // 81: ldc_w 0.4
      // 84: fconst_1
      // 85: invokestatic a/J1.P (FF)F
      // 88: fmul
      // 89: fstore 9
      // 8b: ldc2_w 1965251496270946832
      // 8e: lload 1
      // 8f: lxor
      // 90: lconst_0
      // 91: lload 5
      // 93: l2f
      // 94: fload 9
      // 96: fmul
      // 97: invokestatic java/lang/Math.round (F)I
      // 9a: i2l
      // 9b: invokestatic java/lang/Math.max (JJ)J
      // 9e: lstore 10
      // a0: invokedynamic s (IJ)J bsm=a/Ty.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: lload 5
      // a7: sipush 6779
      // aa: ldc2_w 8833804168360047380
      // ad: lload 1
      // ae: lxor
      // af: invokedynamic s (IJ)J bsm=a/Ty.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: ldiv
      // b5: invokestatic java/lang/Math.max (JJ)J
      // b8: lstore 12
      // ba: lload 5
      // bc: lload 10
      // be: ladd
      // bf: lstore 14
      // c1: lload 14
      // c3: lload 12
      // c5: ladd
      // c6: lstore 16
      // c8: bipush 3
      // c9: newarray 11
      // cb: dup
      // cc: bipush 0
      // cd: lload 5
      // cf: lastore
      // d0: dup
      // d1: bipush 1
      // d2: lload 14
      // d4: lastore
      // d5: dup
      // d6: bipush 2
      // d7: lload 16
      // d9: lastore
      // da: areturn
      // try (34 -> 40): 41 a/Pl
      // try (37 -> 52): 53 a/Pl
   }

   static {
      a();
      long var11 = a ^ 41759439158892L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[2];
      int var16 = 0;
      String var17 = "\u000fr °6\u00018\u0004P\u0017Æº\u0015çÏ8";
      int var18 = "\u000fr °6\u00018\u0004P\u0017Æº\u0015çÏ8".length();
      byte var15 = 0;

      do {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         var10001 = var16++;
         long var21 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte[] var23 = var13.doFinal(
            new byte[]{
               (byte)(var21 >>> 56),
               (byte)(var21 >>> 48),
               (byte)(var21 >>> 40),
               (byte)(var21 >>> 32),
               (byte)(var21 >>> 24),
               (byte)(var21 >>> 16),
               (byte)(var21 >>> 8),
               (byte)var21
            }
         );
         long var10004 = (var23[0] & 255L) << 56
            | (var23[1] & 255L) << 48
            | (var23[2] & 255L) << 40
            | (var23[3] & 255L) << 32
            | (var23[4] & 255L) << 24
            | (var23[5] & 255L) << 16
            | (var23[6] & 255L) << 8
            | var23[7] & 255L;
         byte var34 = -1;
         var19[var10001] = var10004;
      } while (var15 < var18);

      b = var19;
      c = new ConcurrentHashMap();
      h = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "\u008f\u0003}\u0087\u008c9Á\u0001\u008dúJÅ\u008dÿþc";
      int var5 = "\u008f\u0003}\u0087\u008c9Á\u0001\u008dúJÅ\u008dÿþc".length();
      byte var2 = 0;

      label31:
      while (true) {
         int var28 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var28, var2).getBytes("ISO-8859-1");
         long[] var26 = var6;
         var28 = var3++;
         long var32 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var36 = -1;

         while (true) {
            long var8 = var32;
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
            long var39 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var36) {
               case 0:
                  var26[var28] = var39;
                  if (var2 >= var5) {
                     f = var6;
                     g = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var26[var28] = var39;
                  if (var2 < var5) {
                     continue label31;
                  }

                  var4 = "\u000efß\u008c$b\u009a!£'è~G\u008b[\u0003";
                  var5 = "\u000efß\u008c$b\u009a!£'è~G\u008b[\u0003".length();
                  var2 = 0;
            }

            byte var30 = var2;
            var2 += 8;
            var7 = var4.substring(var30, var2).getBytes("ISO-8859-1");
            var26 = var6;
            var28 = var3++;
            var32 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var36 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25954;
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
         throw new RuntimeException("a/Ty", var15);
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
         throw new RuntimeException("a/Ty" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2730;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Ty", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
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
         throw new RuntimeException("a/Ty" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 49;
         case 1 -> 5;
         case 2 -> 57;
         case 3 -> 35;
         case 4 -> 24;
         case 5 -> 34;
         case 6 -> 6;
         case 7 -> 50;
         case 8 -> 20;
         case 9 -> 0;
         case 10 -> 2;
         case 11 -> 40;
         case 12 -> 55;
         case 13 -> 13;
         case 14 -> 43;
         case 15 -> 30;
         case 16 -> 56;
         case 17 -> 52;
         case 18 -> 21;
         case 19 -> 3;
         case 20 -> 38;
         case 21 -> 54;
         case 22 -> 19;
         case 23 -> 4;
         case 24 -> 25;
         case 25 -> 62;
         case 26 -> 18;
         case 27 -> 44;
         case 28 -> 42;
         case 29 -> 45;
         case 30 -> 63;
         case 31 -> 59;
         case 32 -> 33;
         case 33 -> 58;
         case 34 -> 61;
         case 35 -> 12;
         case 36 -> 14;
         case 37 -> 9;
         case 38 -> 10;
         case 39 -> 32;
         case 40 -> 47;
         case 41 -> 29;
         case 42 -> 51;
         case 43 -> 22;
         case 44 -> 46;
         case 45 -> 39;
         case 46 -> 53;
         case 47 -> 7;
         case 48 -> 31;
         case 49 -> 41;
         case 50 -> 23;
         case 51 -> 8;
         case 52 -> 26;
         case 53 -> 48;
         case 54 -> 60;
         case 55 -> 36;
         case 56 -> 17;
         case 57 -> 11;
         case 58 -> 28;
         case 59 -> 15;
         case 60 -> 1;
         case 61 -> 16;
         case 62 -> 27;
         default -> 37;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "\u0011DL!";
      i[1] = "E!\u0002]S\u00030\u0001\tRBLM\u0019\u001aUK\u0005%";
      i[2] = "\u0003SQ+";
      i[3] = "Rg\u001f\u0019";
      i[4] = "4K\u0017;\u0018%?D\u0006ty+4O\u0002.";
      i[5] = "ah:MhO:p!\u0016TWX5g\n$G6uiN->b1$\u0007-P\"?`\u000eT";
      i[6] = "d^x\\zi?_t2{R9\u001bvOg3iX=[\u0018";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, Ty.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(328765996997707L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(328765996997707L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(328765996997707L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 214 && var8 != 'P' && var8 != 'I') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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
         throw new RuntimeException("a/Ty" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
