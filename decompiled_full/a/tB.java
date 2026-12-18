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

public class tB {
   private static final int[] s;
   private static final int T;
   private static final float M = 4.0F;
   private static final float o = 5.4F;
   private static final float r = 6.0F;
   private static final float y = 2.0F;
   private static final long a = odd.Hr(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   public static float B(float var0) {
      return 20.2F * var0;
   }

   public static float x(float var0) {
      return 12.0F * var0;
   }

   public static void t(_F param0, float param1, float param2, float param3, int param4, pD param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/tB.a J
      // 003: ldc2_w 15114869264619
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -116309312397020059
      // 00c: lload 6
      // 00e: invokedynamic Ë (JJ)Ljava/lang/String; bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 8
      // 015: aload 5
      // 017: invokeinterface a/pD.properties ()La/m; 1
      // 01c: invokevirtual a/m.fJ ()Z
      // 01f: dup
      // 020: istore 11
      // 022: aload 8
      // 024: ifnonnull 096
      // 027: ifeq 085
      // 02a: goto 038
      // 02d: ldc2_w -116334754680941269
      // 030: lload 6
      // 032: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: athrow
      // 038: iload 11
      // 03a: sipush 7162
      // 03d: ldc2_w 4097284966490213388
      // 040: lload 6
      // 042: lxor
      // 043: invokedynamic x (IJ)I bsm=a/tB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ixor
      // 049: istore 12
      // 04b: aload 8
      // 04d: ifnull 1f1
      // 050: ldc2_w -116526387135018696
      // 053: lload 6
      // 055: invokedynamic Ë (JJ)Z bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ifeq 07a
      // 05d: goto 06b
      // 060: ldc2_w -116334754680941269
      // 063: lload 6
      // 065: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: bipush 0
      // 06c: goto 07b
      // 06f: ldc2_w -116334754680941269
      // 072: lload 6
      // 074: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: bipush 1
      // 07b: ldc2_w -116456687122505822
      // 07e: lload 6
      // 080: invokedynamic Ë (ZJJ)V bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: iload 11
      // 087: sipush 9303
      // 08a: ldc2_w 7271410626256810925
      // 08d: lload 6
      // 08f: lxor
      // 090: invokedynamic x (IJ)I bsm=a/tB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ixor
      // 096: istore 12
      // 098: aload 8
      // 09a: ifnull 1f1
      // 09d: aload 5
      // 09f: invokeinterface a/pD.properties ()La/m; 1
      // 0a4: invokevirtual a/m.Hs ()D
      // 0a7: dconst_0
      // 0a8: dcmpg
      // 0a9: dup
      // 0aa: aload 8
      // 0ac: ifnonnull 0f8
      // 0af: goto 0bd
      // 0b2: ldc2_w -116334754680941269
      // 0b5: lload 6
      // 0b7: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: istore 11
      // 0bf: ifgt 0da
      // 0c2: iload 11
      // 0c4: sipush 9503
      // 0c7: ldc2_w 6591535463970288352
      // 0ca: lload 6
      // 0cc: lxor
      // 0cd: invokedynamic x (IJ)I bsm=a/tB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ixor
      // 0d3: istore 12
      // 0d5: aload 8
      // 0d7: ifnull 1f1
      // 0da: iload 11
      // 0dc: sipush 22951
      // 0df: ldc2_w 7463287986618584666
      // 0e2: lload 6
      // 0e4: lxor
      // 0e5: invokedynamic x (IJ)I bsm=a/tB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: goto 0f8
      // 0ed: ldc2_w -116334754680941269
      // 0f0: lload 6
      // 0f2: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: ixor
      // 0f9: istore 12
      // 0fb: aload 8
      // 0fd: ifnull 1f1
      // 100: return
      // 101: aload 5
      // 103: ldc2_w 0.2
      // 106: invokeinterface a/pD.c (D)La/pD; 3
      // 10b: astore 9
      // 10d: bipush 0
      // 10e: istore 10
      // 110: iload 10
      // 112: bipush 4
      // 113: if_icmpge 16b
      // 116: aload 8
      // 118: ifnonnull 16e
      // 11b: aload 0
      // 11c: fload 1
      // 11d: fload 2
      // 11e: fload 3
      // 11f: iload 10
      // 121: aload 9
      // 123: bipush 6
      // 125: anewarray 4
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 5
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: bipush 4
      // 133: swap
      // 134: aastore
      // 135: dup_x1
      // 136: swap
      // 137: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 13a: bipush 3
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x1
      // 13e: swap
      // 13f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 142: bipush 2
      // 143: swap
      // 144: aastore
      // 145: dup_x1
      // 146: swap
      // 147: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 14a: bipush 1
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x1
      // 14e: swap
      // 14f: bipush 0
      // 150: swap
      // 151: aastore
      // 152: invokestatic a/tB.i ([Ljava/lang/Object;)V
      // 155: aload 8
      // 157: iinc 10 1
      // 15a: ifnull 110
      // 15d: goto 16b
      // 160: ldc2_w -116334754680941269
      // 163: lload 6
      // 165: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: bipush 0
      // 16c: istore 10
      // 16e: iload 10
      // 170: bipush 4
      // 171: if_icmpge 1f0
      // 174: iload 4
      // 176: getstatic a/tB.s [I
      // 179: iload 10
      // 17b: iaload
      // 17c: if_icmplt 1a0
      // 17f: goto 18d
      // 182: ldc2_w -116334754680941269
      // 185: lload 6
      // 187: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: aload 8
      // 18f: ifnull 1e8
      // 192: goto 1a0
      // 195: ldc2_w -116334754680941269
      // 198: lload 6
      // 19a: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: aload 0
      // 1a1: fload 1
      // 1a2: fload 2
      // 1a3: fload 3
      // 1a4: iload 10
      // 1a6: aload 5
      // 1a8: bipush 6
      // 1aa: anewarray 4
      // 1ad: dup_x1
      // 1ae: swap
      // 1af: bipush 5
      // 1b0: swap
      // 1b1: aastore
      // 1b2: dup_x1
      // 1b3: swap
      // 1b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b7: bipush 4
      // 1b8: swap
      // 1b9: aastore
      // 1ba: dup_x1
      // 1bb: swap
      // 1bc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1bf: bipush 3
      // 1c0: swap
      // 1c1: aastore
      // 1c2: dup_x1
      // 1c3: swap
      // 1c4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c7: bipush 2
      // 1c8: swap
      // 1c9: aastore
      // 1ca: dup_x1
      // 1cb: swap
      // 1cc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1cf: bipush 1
      // 1d0: swap
      // 1d1: aastore
      // 1d2: dup_x1
      // 1d3: swap
      // 1d4: bipush 0
      // 1d5: swap
      // 1d6: aastore
      // 1d7: invokestatic a/tB.i ([Ljava/lang/Object;)V
      // 1da: goto 1e8
      // 1dd: ldc2_w -116334754680941269
      // 1e0: lload 6
      // 1e2: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/tB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: athrow
      // 1e8: iinc 10 1
      // 1eb: aload 8
      // 1ed: ifnull 16e
      // 1f0: return
      // 1f1: iload 12
      // 1f3: iload 11
      // 1f5: ixor
      // 1f6: sipush 9503
      // 1f9: ldc2_w 6591535463970288352
      // 1fc: lload 6
      // 1fe: lxor
      // 1ff: invokedynamic x (IJ)I bsm=a/tB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: ixor
      // 205: tableswitch 31 0 3 -261 -261 -260 -360
      // 224: aconst_null
      // 225: athrow
      // try (13 -> 16): 17 a/Pl
      // try (29 -> 35): 36 a/Pl
      // try (31 -> 42): 42 a/Pl
      // try (58 -> 68): 69 a/Pl
      // try (83 -> 91): 92 a/Pl
      // try (110 -> 158): 159 a/Pl
      // try (165 -> 173): 174 a/Pl
      // try (168 -> 180): 181 a/Pl
      // try (178 -> 228): 229 a/Pl
   }

   private static void i(Object[] var0) {
      float var2 = (Float)var0[2];
      float var3 = (Float)var0[3];
      int var4 = (Integer)var0[4];
      float var1 = (Float)var0[1];
      float var7 = x(var3);
      float var8 = (6.0F + 2.0F * var4) * var3;
      float var9 = var1 + var4 * 5.4F * var3;
      float var10 = var2 + var7 - var8;
      ((_F)var0[0]).W(var9, var10, 4.0F * var3, var8, N8.M(0.2F * var3 + 1.0F), (pD)var0[5]);
   }

   static {
      long var11 = a ^ 137876746665909L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[9];
      int var3 = 0;
      String var4 = "\u009bÀ??å\u000f,p/f\u008aº\u008dE\u009f·ì\u0090V¢ m\u00036ºV\u0085N`Q:xÇÐ~é(§\u009e«Õ\u0000ILÂ+\u0099ú\u009b\u0012é->c¯Ù";
      int var5 = "\u009bÀ??å\u000f,p/f\u008aº\u008dE\u009f·ì\u0090V¢ m\u00036ºV\u0085N`Q:xÇÐ~é(§\u009e«Õ\u0000ILÂ+\u0099ú\u009b\u0012é->c¯Ù".length();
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
                     b = var6;
                     c = new ConcurrentHashMap();
                     T = a<"x">(18956, var11 ^ 732541117158945452L);
                     s = new int[]{
                        a<"x">(29761, 4191872457462697190L ^ var11),
                        a<"x">(2291, 1946184713972166742L ^ var11),
                        a<"x">(15715, 38157599723292097L ^ var11),
                        a<"x">(3349, 5701992796598449587L ^ var11)
                     };
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = " 3Ì\u0004\u0012~\u0087\u008eGN\u007føüÕ\u0098Ç";
                  var5 = " 3Ì\u0004\u0012~\u0087\u008eGN\u007føüÕ\u0098Ç".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27038;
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
         throw new RuntimeException("a/tB", var15);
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
         throw new RuntimeException("a/tB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 14;
         case 1 -> 16;
         case 2 -> 39;
         case 3 -> 12;
         case 4 -> 18;
         case 5 -> 3;
         case 6 -> 25;
         case 7 -> 19;
         case 8 -> 54;
         case 9 -> 22;
         case 10 -> 1;
         case 11 -> 11;
         case 12 -> 53;
         case 13 -> 50;
         case 14 -> 23;
         case 15 -> 46;
         case 16 -> 49;
         case 17 -> 30;
         case 18 -> 43;
         case 19 -> 56;
         case 20 -> 21;
         case 21 -> 0;
         case 22 -> 57;
         case 23 -> 26;
         case 24 -> 40;
         case 25 -> 9;
         case 26 -> 60;
         case 27 -> 44;
         case 28 -> 35;
         case 29 -> 24;
         case 30 -> 27;
         case 31 -> 6;
         case 32 -> 29;
         case 33 -> 8;
         case 34 -> 51;
         case 35 -> 41;
         case 36 -> 63;
         case 37 -> 20;
         case 38 -> 28;
         case 39 -> 31;
         case 40 -> 37;
         case 41 -> 34;
         case 42 -> 36;
         case 43 -> 45;
         case 44 -> 33;
         case 45 -> 59;
         case 46 -> 7;
         case 47 -> 42;
         case 48 -> 2;
         case 49 -> 17;
         case 50 -> 47;
         case 51 -> 5;
         case 52 -> 13;
         case 53 -> 48;
         case 54 -> 62;
         case 55 -> 61;
         case 56 -> 55;
         case 57 -> 10;
         case 58 -> 52;
         case 59 -> 38;
         case 60 -> 58;
         case 61 -> 4;
         case 62 -> 32;
         default -> 15;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "\u0006'\u0004\u0001";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "\u0002]|p";
      e[4] = ")\u0003dv";
      e[5] = "cT`v";
      e[6] = "\u000fepu\u001c\u0001\u0004ja:a\u0019\u0017mhs";
      e[7] = "\u0019C0f?<\u0012L!)^2\u0019G%s";
      e[8] = "L2J}52\u0006=\u0013\u0003\u0019JN7F9j4\u0012*JiP";
      e[9] = "NzKPWI\u0004u\u0012.J1L\u007fG\u0014\bO\u0010bKD2\b\u0010x\u0016\u0015J[LvU.";
      e[10] = "%NGh(A\"B\u00172JV\u001fI\u0012h1\u000fd\n\u001bp ?$\u001d\u0019wzDg\u0014\u0001fJ";
      e[11] = "\u0012udC\u0007.D4&Sf*)98\u0015V.\u0015ug\u0016\\W";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, tB.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(497130567766369L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(497130567766369L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(497130567766369L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'O' && var8 != 225 && var8 != 251 && var8 != 216) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 203) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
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
         throw new RuntimeException("a/tB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
