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

public class rp extends r6 {
   private static final int v;
   private static final od[] c;
   private final float[] p;
   private final od[] W;
   private static final long a = odd.JC(MethodHandles.lookup().lookupClass());
   private static final String e;
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] j = new Object[7];
   private static final String[] l = new String[7];

   public rp(Uk var1) {
      long var2 = a ^ 102217568102865L;
      super(
         var1,
         N9.N(
            new int[]{
               a<"i">(6363, 4331806700390853522L ^ var2),
               a<"i">(8913, 8400861491475026335L ^ var2),
               a<"i">(23631, 548969456219451140L ^ var2),
               a<"i">(23631, 548969456219451140L ^ var2),
               a<"i">(25111, 1489209684229345626L ^ var2)
            }
         )
      );
      this.p = new float[a<"i">(26456, 7876799565974819858L ^ var2)];
      this.W = new od[a<"i">(26456, 7876799565974819858L ^ var2)];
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
      // 000: getstatic a/rp.a J
      // 003: ldc2_w 9965995339088
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 108023023297531
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: aload 1
      // 012: invokevirtual a/AZ.e ()F
      // 015: fstore 7
      // 017: aload 1
      // 018: invokevirtual a/AZ.V ()La/zr;
      // 01b: invokeinterface a/zr.m ()F 1
      // 020: ldc 1.45
      // 022: fmul
      // 023: fstore 8
      // 025: ldc2_w -9095712297627452300
      // 028: lload 2
      // 029: invokedynamic q (JJ)Ljava/lang/String; bsm=a/rp.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: aload 1
      // 02f: invokevirtual a/AZ.V ()La/zr;
      // 032: invokeinterface a/zr.T ()F 1
      // 037: fstore 9
      // 039: fload 8
      // 03b: ldc 0.9
      // 03d: ldc 0.2
      // 03f: fload 7
      // 041: fmul
      // 042: fsub
      // 043: fmul
      // 044: fstore 10
      // 046: ldc 0.2
      // 048: fstore 11
      // 04a: aload 1
      // 04b: invokevirtual a/AZ.w ()La/mz;
      // 04e: astore 12
      // 050: invokestatic a/ia.N ()La/ia;
      // 053: invokeinterface a/ia.R ()La/nf; 1
      // 058: invokeinterface a/nf.k ()La/s1; 1
      // 05d: astore 13
      // 05f: aload 1
      // 060: invokevirtual a/AZ.M ()F
      // 063: fstore 14
      // 065: aload 0
      // 066: getfield a/rp.t La/Uk;
      // 069: invokevirtual a/Uk.V ()La/AR;
      // 06c: astore 15
      // 06e: aload 15
      // 070: invokevirtual a/AR.D ()Z
      // 073: istore 16
      // 075: aload 15
      // 077: fload 11
      // 079: invokevirtual a/AR.l (F)F
      // 07c: fstore 17
      // 07e: aload 15
      // 080: invokevirtual a/AR.w ()F
      // 083: fstore 18
      // 085: astore 6
      // 087: bipush 0
      // 088: istore 19
      // 08a: iload 19
      // 08c: sipush 26456
      // 08f: ldc2_w 7876890992973697171
      // 092: lload 2
      // 093: lxor
      // 094: invokedynamic i (IJ)I bsm=a/rp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: if_icmpge 0f8
      // 09c: aload 0
      // 09d: getfield a/rp.p [F
      // 0a0: iload 19
      // 0a2: fload 9
      // 0a4: ldc 1.75
      // 0a6: fdiv
      // 0a7: fload 9
      // 0a9: fconst_2
      // 0aa: fdiv
      // 0ab: fload 14
      // 0ad: ldc 1.5
      // 0af: fdiv
      // 0b0: iload 19
      // 0b2: bipush 1
      // 0b3: iadd
      // 0b4: i2f
      // 0b5: fconst_2
      // 0b6: fmul
      // 0b7: fadd
      // 0b8: f2d
      // 0b9: invokestatic java/lang/Math.toRadians (D)D
      // 0bc: invokestatic java/lang/Math.sin (D)D
      // 0bf: d2f
      // 0c0: fmul
      // 0c1: fadd
      // 0c2: fastore
      // 0c3: aload 6
      // 0c5: aload 0
      // 0c6: getfield a/rp.W [La/od;
      // 0c9: iload 19
      // 0cb: getstatic a/od.T La/od;
      // 0ce: iload 19
      // 0d0: lload 4
      // 0d2: bipush 2
      // 0d3: anewarray 161
      // 0d6: dup_x2
      // 0d7: dup_x2
      // 0d8: pop
      // 0d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dc: bipush 1
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e4: bipush 0
      // 0e5: swap
      // 0e6: aastore
      // 0e7: invokestatic a/rp.g ([Ljava/lang/Object;)F
      // 0ea: fload 18
      // 0ec: fmul
      // 0ed: f2d
      // 0ee: invokevirtual a/od.k (D)La/od;
      // 0f1: aastore
      // 0f2: iinc 19 1
      // 0f5: ifnull 08a
      // 0f8: aload 13
      // 0fa: fload 11
      // 0fc: fneg
      // 0fd: f2d
      // 0fe: ldc2_w 2.0
      // 101: ddiv
      // 102: fload 11
      // 104: fneg
      // 105: f2d
      // 106: ldc2_w 2.0
      // 109: ddiv
      // 10a: fload 11
      // 10c: fneg
      // 10d: f2d
      // 10e: ldc2_w 2.0
      // 111: ddiv
      // 112: fload 11
      // 114: f2d
      // 115: fload 11
      // 117: f2d
      // 118: invokestatic a/a2.r (La/s1;DDDDD)La/CP9;
      // 11b: astore 19
      // 11d: aload 13
      // 11f: fload 17
      // 121: fneg
      // 122: f2d
      // 123: ldc2_w 2.0
      // 126: ddiv
      // 127: fload 17
      // 129: fneg
      // 12a: f2d
      // 12b: ldc2_w 2.0
      // 12e: ddiv
      // 12f: fload 11
      // 131: fneg
      // 132: f2d
      // 133: ldc2_w 2.0
      // 136: ddiv
      // 137: fload 17
      // 139: f2d
      // 13a: fload 17
      // 13c: f2d
      // 13d: invokestatic a/a2.r (La/s1;DDDDD)La/CP9;
      // 140: astore 20
      // 142: aload 1
      // 143: invokevirtual a/AZ.j ()La/pD;
      // 146: astore 21
      // 148: aload 1
      // 149: getstatic a/rp.e Ljava/lang/String;
      // 14c: invokestatic a/Fh.h (Ljava/lang/String;)La/yR;
      // 14f: aload 21
      // 151: invokevirtual a/AZ.g (La/yR;La/pD;)La/bT;
      // 154: astore 22
      // 156: bipush 0
      // 157: istore 23
      // 159: iload 23
      // 15b: sipush 17402
      // 15e: ldc2_w 4373747133653709875
      // 161: lload 2
      // 162: lxor
      // 163: invokedynamic i (IJ)I bsm=a/rp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: if_icmpge 22d
      // 16b: iload 23
      // 16d: i2f
      // 16e: fload 14
      // 170: fadd
      // 171: f2d
      // 172: invokestatic java/lang/Math.toRadians (D)D
      // 175: dstore 24
      // 177: dload 24
      // 179: invokestatic java/lang/Math.sin (D)D
      // 17c: d2f
      // 17d: fload 10
      // 17f: fmul
      // 180: fstore 26
      // 182: dload 24
      // 184: invokestatic java/lang/Math.cos (D)D
      // 187: d2f
      // 188: fload 10
      // 18a: fmul
      // 18b: fstore 27
      // 18d: aload 12
      // 18f: getfield a/mz.l D
      // 192: fload 26
      // 194: f2d
      // 195: dadd
      // 196: dstore 28
      // 198: aload 12
      // 19a: getfield a/mz.T D
      // 19d: fload 27
      // 19f: f2d
      // 1a0: dadd
      // 1a1: dstore 30
      // 1a3: aload 6
      // 1a5: ifnonnull 233
      // 1a8: bipush 0
      // 1a9: istore 32
      // 1ab: iload 32
      // 1ad: sipush 26456
      // 1b0: ldc2_w 7876890992973697171
      // 1b3: lload 2
      // 1b4: lxor
      // 1b5: invokedynamic i (IJ)I bsm=a/rp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: if_icmpge 225
      // 1bd: aload 12
      // 1bf: getfield a/mz.W D
      // 1c2: aload 6
      // 1c4: ifnonnull 1a1
      // 1c7: aload 0
      // 1c8: getfield a/rp.p [F
      // 1cb: iload 32
      // 1cd: faload
      // 1ce: f2d
      // 1cf: dadd
      // 1d0: dstore 33
      // 1d2: aload 6
      // 1d4: ifnonnull 220
      // 1d7: iload 16
      // 1d9: ifeq 20a
      // 1dc: goto 1e9
      // 1df: ldc2_w -9095747905409865923
      // 1e2: lload 2
      // 1e3: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/rp.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: athrow
      // 1e9: aload 20
      // 1eb: aload 22
      // 1ed: dload 28
      // 1ef: dload 33
      // 1f1: dload 30
      // 1f3: aload 0
      // 1f4: getfield a/rp.W [La/od;
      // 1f7: iload 32
      // 1f9: aaload
      // 1fa: invokevirtual a/CP9.a (La/bT;DDDLa/od;)V
      // 1fd: goto 20a
      // 200: ldc2_w -9095747905409865923
      // 203: lload 2
      // 204: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/rp.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: aload 19
      // 20c: aload 22
      // 20e: dload 28
      // 210: dload 33
      // 212: dload 30
      // 214: getstatic a/rp.c [La/od;
      // 217: iload 32
      // 219: aaload
      // 21a: invokevirtual a/CP9.a (La/bT;DDDLa/od;)V
      // 21d: iinc 32 1
      // 220: aload 6
      // 222: ifnull 1ab
      // 225: iinc 23 2
      // 228: aload 6
      // 22a: ifnull 159
      // 22d: aload 1
      // 22e: aload 21
      // 230: invokevirtual a/AZ.i (La/pD;)V
      // 233: return
      // try (241 -> 245): 246 a/Pl
      // try (243 -> 260): 261 a/Pl
   }

   private static float g(Object[] var0) {
      long var2 = (Long)var0[1];
      int var1 = (Integer)var0[0];
      var2 = a ^ var2;
      int var4 = var1 + 1;

      try {
         if (var4 == a<"i">(26456, 7876838274320408572L ^ var2)) {
            return 0.2F;
         }
      } catch (Pl var5) {
         throw c<"q">(var5, -3555001149848229806L, var2);
      }

      return var4 / 15.0F * 0.05F;
   }

   private static od[] D(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = var1 ^ 140273460284581L;
      od[] var5 = new od[a<"i">(26456, 7876878430795481037L ^ var1)];
      int var6 = 0;

      try {
         while (var6 < a<"i">(26456, 7876878430795481037L ^ var1)) {
            if (var1 < 0L) {
               return var5;
            }

            od var10002 = od.T;
            Object[] var10006 = new Object[]{null, var3};
            var10006[0] = var6;
            var5[var6] = var10002.k((double)g(var10006));
            var6++;
         }
      } catch (Pl var7) {
         throw c<"q">(var7, 7970092420780083299L, var1);
      }

      return var5;
   }

   static {
      long var14 = a ^ 88703823134265L;
      long var16 = var14 ^ 94686265823395L;
      d();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("ÏÞP;SÁ\u0000¯".getBytes("ISO-8859-1"));
      String var24 = a(var13).intern();
      int var10001 = -1;
      e = var24;
      h = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = "jÂ-?\u009b\u008cM}\u009d>$\u0092P\"ËsÂ\u0085otHlÀLay\u001e{Þ\u0000©ç$\u007fPãÝ¼Ú\u000b";
      int var5 = "jÂ-?\u009b\u008cM}\u009d>$\u0092P\"ËsÂ\u0085otHlÀLay\u001e{Þ\u0000©ç$\u007fPãÝ¼Ú\u000b".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var20 = var6;
         var10001 = var3++;
         long var26 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var29 = -1;

         while (true) {
            long var8 = var26;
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
            long var31 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var29) {
               case 0:
                  var20[var10001] = var31;
                  if (var2 >= var5) {
                     f = var6;
                     g = new ConcurrentHashMap();
                     v = a<"i">(24109, var14 ^ 1374775179865586314L);
                     c = D(new Object[]{var16});
                     return;
                  }
                  break;
               default:
                  var20[var10001] = var31;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "R´|Éaô>\u008d~\u0010ÍeÞ©tà";
                  var5 = "R´|Éaô>\u008d~\u0010ÍeÞ©tà".length();
                  var2 = 0;
            }

            byte var23 = var2;
            var2 += 8;
            var7 = var4.substring(var23, var2).getBytes("ISO-8859-1");
            var20 = var6;
            var10001 = var3++;
            var26 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var29 = 0;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13838;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
         throw new RuntimeException("a/rp", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/rp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 6;
         case 2 -> 52;
         case 3 -> 9;
         case 4 -> 60;
         case 5 -> 22;
         case 6 -> 40;
         case 7 -> 47;
         case 8 -> 45;
         case 9 -> 16;
         case 10 -> 28;
         case 11 -> 31;
         case 12 -> 50;
         case 13 -> 24;
         case 14 -> 3;
         case 15 -> 23;
         case 16 -> 17;
         case 17 -> 34;
         case 18 -> 37;
         case 19 -> 15;
         case 20 -> 11;
         case 21 -> 30;
         case 22 -> 43;
         case 23 -> 21;
         case 24 -> 59;
         case 25 -> 25;
         case 26 -> 56;
         case 27 -> 0;
         case 28 -> 27;
         case 29 -> 41;
         case 30 -> 61;
         case 31 -> 14;
         case 32 -> 8;
         case 33 -> 46;
         case 34 -> 20;
         case 35 -> 10;
         case 36 -> 53;
         case 37 -> 2;
         case 38 -> 13;
         case 39 -> 29;
         case 40 -> 38;
         case 41 -> 33;
         case 42 -> 18;
         case 43 -> 4;
         case 44 -> 1;
         case 45 -> 35;
         case 46 -> 5;
         case 47 -> 7;
         case 48 -> 26;
         case 49 -> 62;
         case 50 -> 51;
         case 51 -> 48;
         case 52 -> 44;
         case 53 -> 36;
         case 54 -> 42;
         case 55 -> 39;
         case 56 -> 63;
         case 57 -> 49;
         case 58 -> 57;
         case 59 -> 55;
         case 60 -> 19;
         case 61 -> 12;
         case 62 -> 32;
         default -> 58;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      j[0] = "D34\u000e";
      j[1] = "P\\3\u0013";
      j[2] = "\u001a/BD";
      j[3] = "{G@FT\u0010pHQ\t)\bcOX@";
      j[4] = "\n={\u0013Wc\u00012j\\6m\n9n\u0006";
      j[5] = "\u0005\fe\u0019\u0007lCL`eSV\u0000X;^\u00048R\td\u0002:oR\u000f<[T=\u0003P`e";
      j[6] = "\u0012WC\u001b \u001a\u001b\u0006S\bN\u0013+\u0001\r\t'M\u0013\u0007_\b,s";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, rp.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(317108563465020L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(317108563465020L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(317108563465020L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 230 && var8 != 252 && var8 != 244 && var8 != 204) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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
         throw new RuntimeException("a/rp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
