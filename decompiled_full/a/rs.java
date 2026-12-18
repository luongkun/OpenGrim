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

public class rs extends r6 {
   private static final long a = odd.GC(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[7];
   private static final String[] j = new String[7];

   public rs(Uk var1) {
      long var2 = a ^ 47541884837850L;
      int[] var10002 = new int[a<"k">(20192, 252007303159168807L ^ var2)];
      var10002[0] = a<"k">(17422, 4917382998016964045L ^ var2);
      var10002[1] = a<"k">(3044, 488894430352013856L ^ var2);
      var10002[2] = a<"k">(18345, 2599434723800561260L ^ var2);
      var10002[3] = a<"k">(24958, 5780563626526675135L ^ var2);
      var10002[4] = a<"k">(9315, 6987804573414774179L ^ var2);
      var10002[5] = a<"k">(7235, 1092206336413298049L ^ var2);
      super(var1, N9.N(var10002));
   }

   @Override
   public void B(AZ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/rs.a J
      // 003: ldc2_w 135580483396017
      // 006: lxor
      // 007: lstore 2
      // 008: ldc 0.3
      // 00a: fstore 5
      // 00c: invokestatic a/ia.N ()La/ia;
      // 00f: invokeinterface a/ia.R ()La/nf; 1
      // 014: invokeinterface a/nf.S ()La/s1; 1
      // 019: astore 6
      // 01b: aload 1
      // 01c: invokevirtual a/AZ.w ()La/mz;
      // 01f: astore 7
      // 021: aload 1
      // 022: invokevirtual a/AZ.V ()La/zr;
      // 025: invokeinterface a/zr.m ()F 1
      // 02a: ldc 1.5
      // 02c: fmul
      // 02d: fstore 8
      // 02f: aload 1
      // 030: invokevirtual a/AZ.V ()La/zr;
      // 033: invokeinterface a/zr.T ()F 1
      // 038: fstore 9
      // 03a: aload 1
      // 03b: invokevirtual a/AZ.M ()F
      // 03e: fstore 10
      // 040: ldc 0.5
      // 042: ldc 0.7
      // 044: ldc 0.2
      // 046: aload 1
      // 047: invokevirtual a/AZ.G ()F
      // 04a: fmul
      // 04b: fsub
      // 04c: ldc 0.2
      // 04e: fadd
      // 04f: ldc 0.2
      // 051: aload 1
      // 052: invokevirtual a/AZ.e ()F
      // 055: fmul
      // 056: fsub
      // 057: invokestatic java/lang/Math.max (FF)F
      // 05a: fstore 11
      // 05c: fload 9
      // 05e: fconst_2
      // 05f: fdiv
      // 060: f2d
      // 061: fload 9
      // 063: fconst_2
      // 064: fdiv
      // 065: f2d
      // 066: fload 10
      // 068: f2d
      // 069: invokestatic java/lang/Math.toRadians (D)D
      // 06c: invokestatic java/lang/Math.sin (D)D
      // 06f: dmul
      // 070: dadd
      // 071: d2f
      // 072: fstore 12
      // 074: ldc2_w -9095698147720729481
      // 077: lload 2
      // 078: invokedynamic ù (JJ)Ljava/lang/String; bsm=a/rs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: aload 0
      // 07e: getfield a/rs.t La/Uk;
      // 081: invokevirtual a/Uk.V ()La/AR;
      // 084: astore 13
      // 086: astore 4
      // 088: aload 13
      // 08a: invokevirtual a/AR.D ()Z
      // 08d: istore 14
      // 08f: aload 13
      // 091: fload 5
      // 093: invokevirtual a/AR.l (F)F
      // 096: fstore 15
      // 098: aload 13
      // 09a: invokevirtual a/AR.w ()F
      // 09d: fstore 16
      // 09f: aload 6
      // 0a1: fload 5
      // 0a3: fneg
      // 0a4: fconst_2
      // 0a5: fdiv
      // 0a6: f2d
      // 0a7: fload 5
      // 0a9: fneg
      // 0aa: fconst_2
      // 0ab: fdiv
      // 0ac: f2d
      // 0ad: fload 5
      // 0af: fneg
      // 0b0: fconst_2
      // 0b1: fdiv
      // 0b2: f2d
      // 0b3: fload 5
      // 0b5: f2d
      // 0b6: fload 5
      // 0b8: f2d
      // 0b9: invokestatic a/a2.r (La/s1;DDDDD)La/CP9;
      // 0bc: astore 17
      // 0be: aload 6
      // 0c0: fload 15
      // 0c2: fneg
      // 0c3: fconst_2
      // 0c4: fdiv
      // 0c5: f2d
      // 0c6: fload 15
      // 0c8: fneg
      // 0c9: fconst_2
      // 0ca: fdiv
      // 0cb: f2d
      // 0cc: fload 5
      // 0ce: fneg
      // 0cf: fconst_2
      // 0d0: fdiv
      // 0d1: f2d
      // 0d2: fload 15
      // 0d4: f2d
      // 0d5: fload 15
      // 0d7: f2d
      // 0d8: invokestatic a/a2.r (La/s1;DDDDD)La/CP9;
      // 0db: astore 18
      // 0dd: getstatic a/od.T La/od;
      // 0e0: fload 16
      // 0e2: f2d
      // 0e3: invokevirtual a/od.k (D)La/od;
      // 0e6: astore 19
      // 0e8: aload 7
      // 0ea: getfield a/mz.W D
      // 0ed: fload 12
      // 0ef: f2d
      // 0f0: dadd
      // 0f1: dstore 20
      // 0f3: aload 1
      // 0f4: invokevirtual a/AZ.j ()La/pD;
      // 0f7: astore 22
      // 0f9: aload 1
      // 0fa: getstatic a/rs.c Ljava/lang/String;
      // 0fd: invokestatic a/Fh.h (Ljava/lang/String;)La/yR;
      // 100: aload 22
      // 102: invokevirtual a/AZ.g (La/yR;La/pD;)La/bT;
      // 105: astore 23
      // 107: bipush 0
      // 108: istore 24
      // 10a: iload 24
      // 10c: sipush 30281
      // 10f: ldc2_w 1005678872020941284
      // 112: lload 2
      // 113: lxor
      // 114: invokedynamic k (IJ)I bsm=a/rs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: if_icmpge 1ee
      // 11c: aload 4
      // 11e: ifnonnull 1f4
      // 121: iload 24
      // 123: aload 4
      // 125: ifnonnull 16d
      // 128: goto 135
      // 12b: ldc2_w -9095750550478296492
      // 12e: lload 2
      // 12f: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/rs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: i2f
      // 136: ldc 45.0
      // 138: fdiv
      // 139: f2i
      // 13a: bipush 2
      // 13b: irem
      // 13c: ifne 15e
      // 13f: goto 14c
      // 142: ldc2_w -9095750550478296492
      // 145: lload 2
      // 146: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/rs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: aload 4
      // 14e: ifnull 1e6
      // 151: goto 15e
      // 154: ldc2_w -9095750550478296492
      // 157: lload 2
      // 158: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/rs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: iload 24
      // 160: goto 16d
      // 163: ldc2_w -9095750550478296492
      // 166: lload 2
      // 167: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/rs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: i2f
      // 16e: fload 10
      // 170: fconst_1
      // 171: fmul
      // 172: fadd
      // 173: f2d
      // 174: invokestatic java/lang/Math.toRadians (D)D
      // 177: invokestatic java/lang/Math.sin (D)D
      // 17a: fload 8
      // 17c: f2d
      // 17d: dmul
      // 17e: fload 11
      // 180: f2d
      // 181: dmul
      // 182: d2f
      // 183: fstore 25
      // 185: iload 24
      // 187: i2f
      // 188: fload 10
      // 18a: fconst_1
      // 18b: fmul
      // 18c: fadd
      // 18d: f2d
      // 18e: invokestatic java/lang/Math.toRadians (D)D
      // 191: invokestatic java/lang/Math.cos (D)D
      // 194: fload 8
      // 196: f2d
      // 197: dmul
      // 198: fload 11
      // 19a: f2d
      // 19b: dmul
      // 19c: d2f
      // 19d: fstore 26
      // 19f: aload 7
      // 1a1: getfield a/mz.l D
      // 1a4: fload 25
      // 1a6: f2d
      // 1a7: dadd
      // 1a8: dstore 27
      // 1aa: aload 7
      // 1ac: getfield a/mz.T D
      // 1af: fload 26
      // 1b1: f2d
      // 1b2: dadd
      // 1b3: dstore 29
      // 1b5: iload 14
      // 1b7: ifeq 1d6
      // 1ba: aload 18
      // 1bc: aload 23
      // 1be: dload 27
      // 1c0: dload 20
      // 1c2: dload 29
      // 1c4: aload 19
      // 1c6: invokevirtual a/CP9.a (La/bT;DDDLa/od;)V
      // 1c9: goto 1d6
      // 1cc: ldc2_w -9095750550478296492
      // 1cf: lload 2
      // 1d0: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/rs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: athrow
      // 1d6: aload 17
      // 1d8: aload 23
      // 1da: dload 27
      // 1dc: dload 20
      // 1de: dload 29
      // 1e0: getstatic a/od.T La/od;
      // 1e3: invokevirtual a/CP9.a (La/bT;DDDLa/od;)V
      // 1e6: iinc 24 1
      // 1e9: aload 4
      // 1eb: ifnull 10a
      // 1ee: aload 1
      // 1ef: aload 22
      // 1f1: invokevirtual a/AZ.i (La/pD;)V
      // 1f4: return
      // try (149 -> 154): 155 a/Pl
      // try (151 -> 166): 167 a/Pl
      // try (159 -> 173): 174 a/Pl
      // try (171 -> 179): 180 a/Pl
      // try (229 -> 238): 239 a/Pl
   }

   static {
      d();
      long var11 = a ^ 9769376224121L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("®BLÞÚÃÝr".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      c = var22;
      g = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[8];
      int var3 = 0;
      String var4 = "-ØQ¾käey+Øì§çþ\u0085\u0019ëS±\u0090Ç$\u0085\u0014²&ñ$\u0000!Íò\u0095²¿4H[ïã>Õmü£\u001cY¼";
      int var5 = "-ØQ¾käey+Øì§çþ\u0085\u0019ëS±\u0090Ç$\u0085\u0014²&ñ$\u0000!Íò\u0095²¿4H[ïã>Õmü£\u001cY¼".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     e = var6;
                     f = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "Ié\u001cK¬\u0006÷Ç\u0019&\u009e5]1\u009e\u0082";
                  var5 = "Ié\u001cK¬\u0006÷Ç\u0019&\u009e5]1\u009e\u0082".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3688;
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
         throw new RuntimeException("a/rs", var15);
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
         throw new RuntimeException("a/rs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 6;
         case 2 -> 20;
         case 3 -> 42;
         case 4 -> 0;
         case 5 -> 47;
         case 6 -> 38;
         case 7 -> 2;
         case 8 -> 30;
         case 9 -> 51;
         case 10 -> 25;
         case 11 -> 31;
         case 12 -> 55;
         case 13 -> 63;
         case 14 -> 1;
         case 15 -> 60;
         case 16 -> 50;
         case 17 -> 23;
         case 18 -> 58;
         case 19 -> 44;
         case 20 -> 46;
         case 21 -> 9;
         case 22 -> 33;
         case 23 -> 18;
         case 24 -> 34;
         case 25 -> 41;
         case 26 -> 27;
         case 27 -> 5;
         case 28 -> 13;
         case 29 -> 52;
         case 30 -> 3;
         case 31 -> 29;
         case 32 -> 35;
         case 33 -> 56;
         case 34 -> 53;
         case 35 -> 32;
         case 36 -> 40;
         case 37 -> 17;
         case 38 -> 54;
         case 39 -> 61;
         case 40 -> 43;
         case 41 -> 62;
         case 42 -> 16;
         case 43 -> 11;
         case 44 -> 48;
         case 45 -> 7;
         case 46 -> 28;
         case 47 -> 57;
         case 48 -> 14;
         case 49 -> 22;
         case 50 -> 10;
         case 51 -> 4;
         case 52 -> 24;
         case 53 -> 19;
         case 54 -> 49;
         case 55 -> 15;
         case 56 -> 12;
         case 57 -> 59;
         case 58 -> 21;
         case 59 -> 39;
         case 60 -> 36;
         case 61 -> 26;
         case 62 -> 45;
         default -> 8;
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

   private static void d() {
      h[0] = "Jm\u00005";
      h[1] = "vf$T";
      h[2] = "\u00103BC";
      h[3] = "a\u001f\u001dO-$j\u0010\f\u0000P<y\u0017\u0005I";
      h[4] = "%\u0006\t\u0001\u0019\u0007.\t\u0018Nx\t%\u0002\u001c\u0014";
      h[5] = "QER\u001dO\t\u000bC\u001br[{\u0014A\u0007\u0018^\u001d\u001c\u0002\nrJ\u0006\u0001V\u0006\u0014BE\f<";
      h[6] = "%La\u001b_fy\u0016~\u001e3{\u001c\u0012p\rJ`yV\"\u0001]\u001b";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, rs.class.getClassLoader());
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(320405965351561L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(320405965351561L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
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
            var23 = j(320405965351561L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'M' && var8 != 'b' && var8 != 'J' && var8 != 165) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'M') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/rs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
