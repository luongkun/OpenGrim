package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class a2 {
   private static final m r;
   public static final Ey g;
   public static final CPq j;
   private static final float[] f;
   public static final CPq I;
   public static final CPq L;
   public static final CPq C;
   private static final float[] R;
   public static final CPq s;
   public static final CPq c;
   private static final int[] Z;
   private static final Map<CU, CPq> P;
   private static final Map<CU, CPq> A;
   private static final float[] D;
   public static final CPq h;
   public static final CPq n;
   private static final long a = odd.lu(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] d = new String[12];

   public static Cut e(W5 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/a2.a J
      // 03: ldc2_w 79176285544963
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8200393284886106353
      // 0b: lload 1
      // 0c: invokedynamic ¢ (JJ)[La/AY; bsm=a/a2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: new a/cI
      // 15: dup
      // 16: aload 0
      // 17: getfield a/W5.Z D
      // 1a: aload 0
      // 1b: getfield a/W5.U D
      // 1e: dadd
      // 1f: ldc2_w 0.5
      // 22: dmul
      // 23: aload 0
      // 24: getfield a/W5.p D
      // 27: aload 0
      // 28: getfield a/W5.I D
      // 2b: dadd
      // 2c: ldc2_w 0.5
      // 2f: dmul
      // 30: aload 0
      // 31: getfield a/W5.c D
      // 34: aload 0
      // 35: getfield a/W5.D D
      // 38: dadd
      // 39: ldc2_w 0.5
      // 3c: dmul
      // 3d: invokespecial a/cI.<init> (DDD)V
      // 40: getstatic a/s1.B La/s1;
      // 43: new a/cI
      // 46: dup
      // 47: aload 0
      // 48: getfield a/W5.U D
      // 4b: aload 0
      // 4c: getfield a/W5.Z D
      // 4f: dsub
      // 50: aload 0
      // 51: getfield a/W5.I D
      // 54: aload 0
      // 55: getfield a/W5.p D
      // 58: dsub
      // 59: aload 0
      // 5a: getfield a/W5.D D
      // 5d: aload 0
      // 5e: getfield a/W5.c D
      // 61: dsub
      // 62: invokespecial a/cI.<init> (DDD)V
      // 65: invokestatic a/Cut.g (La/cI;La/s1;La/cI;)La/Cut;
      // 68: aload 3
      // 69: ifnonnull 9d
      // 6c: ldc2_w 8200457843711551505
      // 6f: lload 1
      // 70: invokedynamic ¢ (JJ)Z bsm=a/a2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: ifeq 93
      // 78: goto 85
      // 7b: ldc2_w 8200318810922877347
      // 7e: lload 1
      // 7f: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/a2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: bipush 0
      // 86: goto 94
      // 89: ldc2_w 8200318810922877347
      // 8c: lload 1
      // 8d: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/a2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: bipush 1
      // 94: ldc2_w 8200234846713751923
      // 97: lload 1
      // 98: invokedynamic ¢ (ZJJ)V bsm=a/a2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: areturn
      // try (8 -> 58): 59 java/lang/IllegalArgumentException
      // try (54 -> 65): 65 java/lang/IllegalArgumentException
   }

   public static @Nullable Cut A(mz var0, mz var1) {
      cI var2 = new cI(var1.l - var0.l, var1.W - var0.W, var1.T - var0.T);
      double var3 = var2.H();

      try {
         if (var3 <= 1.0E-6) {
            return null;
         }
      } catch (IllegalArgumentException var5) {
         throw a(var5);
      }

      return Cut.g(new cI(var0.l, var0.W, var0.T), s1.Y(cI.S, var2), new cI(var3, 1.0, 1.0));
   }

   public static void r(bT param0, CPq param1, CJ5 param2, od param3, CFo param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/a2.a J
      // 003: ldc2_w 18058469135298
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -4608028696893316816
      // 00c: lload 5
      // 00e: invokedynamic ¢ (JJ)[La/AY; bsm=a/a2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 7
      // 015: aload 1
      // 016: aload 7
      // 018: ifnull 047
      // 01b: invokevirtual a/CPq.r ()La/CPh;
      // 01e: getstatic a/CPh.a La/CPh;
      // 021: if_acmpeq 046
      // 024: goto 032
      // 027: ldc2_w -4608243529913749406
      // 02a: lload 5
      // 02c: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/a2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: athrow
      // 032: new java/lang/IllegalArgumentException
      // 035: dup
      // 036: aconst_null
      // 037: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 03a: athrow
      // 03b: ldc2_w -4608243529913749406
      // 03e: lload 5
      // 040: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/a2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: aload 1
      // 047: invokevirtual a/CPq.Y ()[F
      // 04a: astore 8
      // 04c: aload 1
      // 04d: invokevirtual a/CPq.D ()I
      // 050: anewarray 110
      // 053: astore 9
      // 055: bipush 0
      // 056: istore 10
      // 058: iload 10
      // 05a: aload 9
      // 05c: arraylength
      // 05d: if_icmpge 0ac
      // 060: iload 10
      // 062: bipush 3
      // 063: imul
      // 064: istore 11
      // 066: aload 7
      // 068: aload 2
      // 069: new a/cI
      // 06c: dup
      // 06d: aload 8
      // 06f: iload 11
      // 071: faload
      // 072: f2d
      // 073: aload 8
      // 075: iload 11
      // 077: bipush 1
      // 078: iadd
      // 079: faload
      // 07a: f2d
      // 07b: aload 8
      // 07d: iload 11
      // 07f: bipush 2
      // 080: iadd
      // 081: faload
      // 082: f2d
      // 083: invokespecial a/cI.<init> (DDD)V
      // 086: invokevirtual a/CJ5.j (La/cI;)La/cI;
      // 089: astore 12
      // 08b: aload 9
      // 08d: iload 10
      // 08f: new a/mz
      // 092: dup
      // 093: aload 12
      // 095: invokevirtual a/cI.Cf ()D
      // 098: aload 12
      // 09a: invokevirtual a/cI.CF ()D
      // 09d: aload 12
      // 09f: invokevirtual a/cI.CV ()D
      // 0a2: invokespecial a/mz.<init> (DDD)V
      // 0a5: aastore
      // 0a6: iinc 10 1
      // 0a9: ifnonnull 058
      // 0ac: aload 1
      // 0ad: invokevirtual a/CPq.e ()[I
      // 0b0: astore 10
      // 0b2: bipush 0
      // 0b3: istore 11
      // 0b5: iload 11
      // 0b7: aload 10
      // 0b9: arraylength
      // 0ba: if_icmpge 10b
      // 0bd: aload 9
      // 0bf: aload 10
      // 0c1: iload 11
      // 0c3: iaload
      // 0c4: aaload
      // 0c5: aload 9
      // 0c7: aload 10
      // 0c9: iload 11
      // 0cb: bipush 1
      // 0cc: iadd
      // 0cd: iaload
      // 0ce: aaload
      // 0cf: invokestatic a/a2.A (La/mz;La/mz;)La/Cut;
      // 0d2: astore 12
      // 0d4: aload 7
      // 0d6: ifnull 106
      // 0d9: aload 12
      // 0db: ifnull 103
      // 0de: goto 0ec
      // 0e1: ldc2_w -4608243529913749406
      // 0e4: lload 5
      // 0e6: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/a2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: aload 12
      // 0ef: aload 3
      // 0f0: aload 4
      // 0f2: invokevirtual a/bT.f (La/Cut;La/od;La/CFo;)V
      // 0f5: goto 103
      // 0f8: ldc2_w -4608243529913749406
      // 0fb: lload 5
      // 0fd: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/a2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: iinc 11 2
      // 106: aload 7
      // 108: ifnonnull 0b5
      // 10b: return
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 24): 24 java/lang/IllegalArgumentException
      // try (105 -> 109): 110 java/lang/IllegalArgumentException
      // try (107 -> 119): 120 java/lang/IllegalArgumentException
   }

   private static Ey d(Object[] var0) {
      return Ey.r(new Wi(r, od.T), JW.s).y(true).g((Boolean)var0[0]);
   }

   public static Ey O(pD var0, boolean var1) {
      return Ey.r(var0.h(KO.Z), JW.s).y(true).g(var1);
   }

   public static Ey r(pD var0) {
      return Ey.r(var0, JW.L).y(true);
   }

   public static Ey T(yR var0, pD var1) {
      return Ey.r(new CPb(var0, new C0s(pM.C, Gz.G, 0.0, 1.0), T3.q, N.H(var1.h(KO.Z))), JW.s).y(true).g(false);
   }

   public static Cut B(mz var0, s1 var1, double var2, double var4, double var6, double var8, double var10) {
      Object[] var10007 = new Object[]{null, null, null, null, null, var10};
      var10007[4] = var8;
      var10007[3] = var6;
      var10007[2] = var4;
      var10007[1] = var2;
      var10007[0] = var1;
      cI var12 = d(var10007);
      return Cut.g(new cI(var0.l + var12.Cf(), var0.W + var12.CF(), var0.T + var12.CV()), var1, new cI(var8, var10, 1.0));
   }

   public static CP9 r(s1 var0, double var1, double var3, double var5, double var7, double var9) {
      Object[] var10007 = new Object[]{null, null, null, null, null, var9};
      var10007[4] = var7;
      var10007[3] = var5;
      var10007[2] = var3;
      var10007[1] = var1;
      var10007[0] = var0;
      cI var11 = d(var10007);
      Cut var12 = Cut.g(cI.z, var0, new cI(var7, var9, 1.0));
      return new CP9(var12.J(), var11);
   }

   private static cI d(Object[] var0) {
      s1 var1 = (s1)var0[0];
      double var4 = (Double)var0[2];
      double var2 = (Double)var0[1];
      double var8 = (Double)var0[4];
      double var10 = (Double)var0[5];
      return var1.D(new cI(var2 + var8 * 0.5, var4 + var10 * 0.5, (Double)var0[3]));
   }

   private static CPq W(Object[] var0) {
      return new CJb().I(i4.L(1.0)).p(f).D(CFc.z).L();
   }

   private static CPq f(Object[] var0) {
      CJb var1 = new CJb();
      cI var2 = cI.n;
      int var3 = var1.G(new cI(-0.5, -0.5, 0.0), var2, 0.0, 1.0);
      int var4 = var1.G(new cI(-0.5, 0.5, 0.0), var2, 0.0, 0.0);
      int var5 = var1.G(new cI(0.5, 0.5, 0.0), var2, 1.0, 0.0);
      int var6 = var1.G(new cI(0.5, -0.5, 0.0), var2, 1.0, 1.0);
      var1.q(var3, var4, var5);
      var1.q(var3, var5, var6);
      return var1.L();
   }

   private static CPq A(Object[] var0) {
      CJb var1 = new CJb();
      cI var2 = cI.n;
      int var3 = var1.G(new cI(0.0, -0.5, 0.0), var2, 0.0, 0.0);
      int var4 = var1.G(new cI(1.0, -0.5, 0.0), var2, 1.0, 0.0);
      int var5 = var1.G(new cI(1.0, 0.5, 0.0), var2, 1.0, 1.0);
      int var6 = var1.G(new cI(0.0, 0.5, 0.0), var2, 0.0, 1.0);
      var1.q(var3, var4, var5);
      var1.q(var3, var5, var6);
      return var1.L();
   }

   public static CPq a(CU var0) {
      return P.get(var0);
   }

   public static CPq k(CU var0) {
      return A.get(var0);
   }

   private static CPq a(Object... var0) {
      return new CJb().i(List.of((cI[])var0[0])).L();
   }

   static {
      long var11 = a ^ 79861705295209L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[19];
      int var4 = 0;
      String var5 = "d\u00adì¥`ÇG\u0015@^æÀñºû¡\u0005ä\u0002 \u0085\u0084\u001c\u0098Ñ#ªW]!{6\u0092\taà\rØq{pbý\u008aNôË\u0087\u00837â\u009bW\u009b°ã\u0017\u009bÀ¾\u00802@øÖÜ\tê\fb\u0097\u0089eÐ¿¿\u0006\u009b H\u0004\u0083aÆ½\u0093]·\u008býþ¶Ö.jÄ!ûOÇêò\u0088ÌH ó\u007f\\Ó|zxã  r+\u009cÇÚéâ@7U\u0085;ìg%Ê\u00854\u001ao";
      int var6 = "d\u00adì¥`ÇG\u0015@^æÀñºû¡\u0005ä\u0002 \u0085\u0084\u001c\u0098Ñ#ªW]!{6\u0092\taà\rØq{pbý\u008aNôË\u0087\u00837â\u009bW\u009b°ã\u0017\u009bÀ¾\u00802@øÖÜ\tê\fb\u0097\u0089eÐ¿¿\u0006\u009b H\u0004\u0083aÆ½\u0093]·\u008býþ¶Ö.jÄ!ûOÇêò\u0088ÌH ó\u007f\\Ó|zxã  r+\u009cÇÚéâ@7U\u0085;ìg%Ê\u00854\u001ao"
         .length();
      byte var3 = 0;

      label24:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var14 = var0;
         var10001 = var4++;
         long var27 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var8 = var27;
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
            long var34 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var30) {
               case 0:
                  var14[var10001] = var34;
                  if (var3 >= var6) {
                     r = new m(true, 1.0, KO.Z);
                     g = d(new Object[]{false});
                     j = i4.g(1.0);
                     float[] var15 = new float[(int)var0[0]];
                     var15[0] = 1.0F;
                     var15[1] = 0.7F;
                     var15[2] = 0.8F;
                     var15[3] = 0.5F;
                     var15[4] = 0.6F;
                     var15[5] = 0.4F;
                     var15[(int)var0[10]] = 0.9F;
                     var15[(int)var0[17]] = 0.6F;
                     f = var15;
                     I = W(new Object[0]);
                     L = A(new Object[0]);
                     C = f(new Object[0]);
                     float[] var16 = new float[(int)var0[4]];
                     var16[0] = -0.5F;
                     var16[1] = -0.5F;
                     var16[2] = -0.5F;
                     var16[3] = 0.5F;
                     var16[4] = -0.5F;
                     var16[5] = -0.5F;
                     var16[(int)var0[10]] = 0.5F;
                     var16[(int)var0[17]] = -0.5F;
                     var16[(int)var0[0]] = 0.5F;
                     var16[(int)var0[12]] = -0.5F;
                     var16[(int)var0[6]] = -0.5F;
                     var16[(int)var0[9]] = 0.5F;
                     var16[(int)var0[5]] = -0.5F;
                     var16[(int)var0[2]] = 0.5F;
                     var16[(int)var0[1]] = -0.5F;
                     var16[(int)var0[16]] = 0.5F;
                     var16[(int)var0[3]] = 0.5F;
                     var16[(int)var0[8]] = -0.5F;
                     var16[(int)var0[15]] = 0.5F;
                     var16[(int)var0[14]] = 0.5F;
                     var16[(int)var0[18]] = 0.5F;
                     var16[(int)var0[13]] = -0.5F;
                     var16[(int)var0[7]] = 0.5F;
                     var16[(int)var0[11]] = 0.5F;
                     R = var16;
                     int[] var21 = new int[(int)var0[4]];
                     var21[0] = 0;
                     var21[1] = 1;
                     var21[2] = 1;
                     var21[3] = 2;
                     var21[4] = 2;
                     var21[5] = 3;
                     var21[(int)var0[10]] = 3;
                     var21[(int)var0[17]] = 0;
                     var21[(int)var0[0]] = 0;
                     var21[(int)var0[12]] = 4;
                     var21[(int)var0[6]] = 1;
                     var21[(int)var0[9]] = 5;
                     var21[(int)var0[5]] = 2;
                     var21[(int)var0[2]] = (int)var0[10];
                     var21[(int)var0[1]] = 3;
                     var21[(int)var0[16]] = (int)var0[17];
                     var21[(int)var0[3]] = 4;
                     var21[(int)var0[8]] = 5;
                     var21[(int)var0[15]] = 5;
                     var21[(int)var0[14]] = (int)var0[10];
                     var21[(int)var0[18]] = (int)var0[10];
                     var21[(int)var0[13]] = (int)var0[17];
                     var21[(int)var0[7]] = (int)var0[17];
                     var21[(int)var0[11]] = 4;
                     s = CPq.V(R, var21);
                     int[] var22 = new int[(int)var0[0]];
                     var22[0] = 0;
                     var22[1] = (int)var0[10];
                     var22[2] = 1;
                     var22[3] = (int)var0[17];
                     var22[4] = 3;
                     var22[5] = 5;
                     var22[(int)var0[10]] = 2;
                     var22[(int)var0[17]] = 4;
                     c = CPq.V(R, var22);
                     Z = new int[]{0, 1};
                     CU var17 = CU.h;
                     float[] var23 = new float[(int)var0[10]];
                     var23[0] = -0.5F;
                     var23[1] = 0.0F;
                     var23[2] = 0.0F;
                     var23[3] = 0.5F;
                     var23[4] = 0.0F;
                     var23[5] = 0.0F;
                     CPq var24 = CPq.V(var23, Z);
                     CU var29 = CU.G;
                     float[] var32 = new float[(int)var0[10]];
                     var32[0] = 0.0F;
                     var32[1] = -0.5F;
                     var32[2] = 0.0F;
                     var32[3] = 0.0F;
                     var32[4] = 0.5F;
                     var32[5] = 0.0F;
                     CPq var33 = CPq.V(var32, Z);
                     float[] var10005 = new float[(int)var0[10]];
                     var10005[0] = 0.0F;
                     var10005[1] = 0.0F;
                     var10005[2] = -0.5F;
                     var10005[3] = 0.0F;
                     var10005[4] = 0.0F;
                     var10005[5] = 0.5F;
                     P = Map.of(var17, var24, var29, var33, CU.V, CPq.V(var10005, Z));
                     A = Map.of(
                        CU.h,
                        a(new cI[]{new cI(0.0, -0.5, -0.5), new cI(0.0, 0.5, -0.5), new cI(0.0, 0.5, 0.5), new cI(0.0, -0.5, 0.5)}),
                        CU.G,
                        a(new cI[]{new cI(-0.5, 0.0, -0.5), new cI(-0.5, 0.0, 0.5), new cI(0.5, 0.0, 0.5), new cI(0.5, 0.0, -0.5)}),
                        CU.V,
                        a(new cI[]{new cI(-0.5, -0.5, 0.0), new cI(0.5, -0.5, 0.0), new cI(0.5, 0.5, 0.0), new cI(-0.5, 0.5, 0.0)})
                     );
                     float[] var18 = new float[(int)var0[15]];
                     var18[0] = -0.5F;
                     var18[1] = -0.5F;
                     var18[2] = -0.5F;
                     var18[3] = 0.5F;
                     var18[4] = -0.5F;
                     var18[5] = -0.5F;
                     var18[(int)var0[10]] = 0.5F;
                     var18[(int)var0[17]] = -0.5F;
                     var18[(int)var0[0]] = 0.5F;
                     var18[(int)var0[12]] = -0.5F;
                     var18[(int)var0[6]] = -0.5F;
                     var18[(int)var0[9]] = 0.5F;
                     var18[(int)var0[5]] = 0.0F;
                     var18[(int)var0[2]] = 0.5F;
                     var18[(int)var0[1]] = 0.0F;
                     var18[(int)var0[16]] = 0.0F;
                     var18[(int)var0[3]] = -0.5F;
                     var18[(int)var0[8]] = 0.0F;
                     D = var18;
                     int[] var25 = new int[(int)var0[3]];
                     var25[0] = 0;
                     var25[1] = 1;
                     var25[2] = 1;
                     var25[3] = 2;
                     var25[4] = 2;
                     var25[5] = 3;
                     var25[(int)var0[10]] = 3;
                     var25[(int)var0[17]] = 0;
                     var25[(int)var0[0]] = 0;
                     var25[(int)var0[12]] = 4;
                     var25[(int)var0[6]] = 1;
                     var25[(int)var0[9]] = 4;
                     var25[(int)var0[5]] = 2;
                     var25[(int)var0[2]] = 4;
                     var25[(int)var0[1]] = 3;
                     var25[(int)var0[16]] = 4;
                     h = CPq.V(D, var25);
                     int[] var26 = new int[(int)var0[10]];
                     var26[0] = 0;
                     var26[1] = 2;
                     var26[2] = 1;
                     var26[3] = 3;
                     var26[4] = 5;
                     var26[5] = 4;
                     n = CPq.V(D, var26);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var34;
                  if (var3 < var6) {
                     continue label24;
                  }

                  var5 = "%\u000f?\u000eß#êÚ\nFþó$YY\u001a";
                  var6 = "%\u000f?\u000eß#êÚ\nFþó$YY\u001a".length();
                  var3 = 0;
            }

            byte var20 = var3;
            var3 += 8;
            var7 = var5.substring(var20, var3).getBytes("ISO-8859-1");
            var14 = var0;
            var10001 = var4++;
            var27 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var30 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 2;
         case 1 -> 11;
         case 2 -> 58;
         case 3 -> 50;
         case 4 -> 0;
         case 5 -> 39;
         case 6 -> 12;
         case 7 -> 9;
         case 8 -> 6;
         case 9 -> 52;
         case 10 -> 33;
         case 11 -> 36;
         case 12 -> 38;
         case 13 -> 7;
         case 14 -> 53;
         case 15 -> 10;
         case 16 -> 56;
         case 17 -> 40;
         case 18 -> 14;
         case 19 -> 25;
         case 20 -> 31;
         case 21 -> 1;
         case 22 -> 4;
         case 23 -> 51;
         case 24 -> 37;
         case 25 -> 23;
         case 26 -> 27;
         case 27 -> 46;
         case 28 -> 20;
         case 29 -> 45;
         case 30 -> 61;
         case 31 -> 55;
         case 32 -> 44;
         case 33 -> 57;
         case 34 -> 8;
         case 35 -> 19;
         case 36 -> 13;
         case 37 -> 22;
         case 38 -> 30;
         case 39 -> 48;
         case 40 -> 49;
         case 41 -> 3;
         case 42 -> 21;
         case 43 -> 42;
         case 44 -> 32;
         case 45 -> 24;
         case 46 -> 17;
         case 47 -> 15;
         case 48 -> 59;
         case 49 -> 35;
         case 50 -> 47;
         case 51 -> 29;
         case 52 -> 62;
         case 53 -> 18;
         case 54 -> 5;
         case 55 -> 28;
         case 56 -> 34;
         case 57 -> 60;
         case 58 -> 43;
         case 59 -> 54;
         case 60 -> 16;
         case 61 -> 26;
         case 62 -> 63;
         default -> 41;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\u000fTn<";
      b[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      b[2] = void.class;
      d[2] = "java/lang/Void";
      b[3] = "jy\u001ef";
      b[4] = "2\u0017\u0013\u001a%\u0007R";
      b[5] = "h\u00002\"";
      b[6] = "rY}=\u0011CyVlrvCt]l=Snj_~1ZAl}s?Z_lQd2";
      b[7] = "kj}Mzw`el\u0002\u001byknhX";
      b[8] = ")n8\u000eW\u0006,8wkW:t2 \u0007BP.uz\u0016/\u0003\"m+RSJph&k";
      b[9] = "~\u000b\\_=k.\nV\tZ?EPX^d6=W\u0006\u0019fVy\u000e\u0003Y:.~PD[Z";
      b[10] = "\u000bH(\u0004\u001d\u001eXL0\u0010'D1\u0017i\u0000WIT\u001c7\u001aE#";
      b[11] = "\nb\u00077t\u001b\u000f4HRl'W>\u001f>aM\ryE/\f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, a2.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(556372904823258L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(556372904823258L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(556372904823258L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'S' && var8 != 222 && var8 != 199 && var8 != 165) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/a2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
