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

public non-sealed class aE implements aA {
   private final iO t;
   private vQ M;
   private long R;
   private static String[] L;
   private static final long a = odd.aO(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[33];
   private static final String[] f = new String[33];

   public aE(iO var1) {
      this.t = var1;
   }

   public void w(vQ var1, long var2) {
      long var4 = a ^ 103407579017954L;
      this.M = var1;
      b<"s">(this.t, -1948461234630916683L, var4);
      this.R = var2;
   }

   public double s(long var1) {
      long var3 = a ^ 83665414456394L;
      return b<"s">(b<"s">(this.M, 5935148277490858718L, var3), var1 - this.R, b<"s">(this.M, 5934018507777705859L, var3), 5935431483602694658L, var3) / 1.0E9;
   }

   @Override
   public boolean l(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/aE.a J
      // 003: ldc2_w 36484531858015
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: getfield a/aE.M La/vQ;
      // 00c: ldc2_w -266641061773858410
      // 00f: lload 3
      // 010: invokedynamic s (Ljava/lang/Object;JJ)J bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: lstore 6
      // 017: ldc2_w -267340517548473869
      // 01a: lload 3
      // 01b: invokedynamic e (JJ)[Ljava/lang/String; bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: lload 1
      // 021: aload 0
      // 022: getfield a/aE.R J
      // 025: lsub
      // 026: lstore 8
      // 028: astore 5
      // 02a: aload 0
      // 02b: getfield a/aE.M La/vQ;
      // 02e: ldc2_w -267809349460716341
      // 031: lload 3
      // 032: invokedynamic s (Ljava/lang/Object;JJ)La/Cg; bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: astore 10
      // 039: aload 10
      // 03b: lload 8
      // 03d: lload 6
      // 03f: ldc2_w -266885970736647124
      // 042: lload 3
      // 043: invokedynamic s (Ljava/lang/Object;JJJJ)Z bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: dup
      // 049: istore 26
      // 04b: aload 5
      // 04d: ifnull 094
      // 050: ifeq 077
      // 053: goto 060
      // 056: ldc2_w -267067510485970088
      // 059: lload 3
      // 05a: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: iload 26
      // 062: sipush 28048
      // 065: ldc2_w 5195895157562545900
      // 068: lload 3
      // 069: lxor
      // 06a: invokedynamic k (IJ)I bsm=a/aE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ixor
      // 070: istore 27
      // 072: aload 5
      // 074: ifnonnull 207
      // 077: iload 26
      // 079: sipush 18679
      // 07c: ldc2_w 7842288590809445256
      // 07f: lload 3
      // 080: lxor
      // 081: invokedynamic k (IJ)I bsm=a/aE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ixor
      // 087: goto 094
      // 08a: ldc2_w -267067510485970088
      // 08d: lload 3
      // 08e: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: istore 27
      // 096: aload 5
      // 098: ifnonnull 207
      // 09b: aload 10
      // 09d: ldc2_w -267321798291990532
      // 0a0: lload 3
      // 0a1: invokedynamic s (Ljava/lang/Object;JJ)Z bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: dup
      // 0a7: aload 5
      // 0a9: ifnull 0f1
      // 0ac: goto 0b9
      // 0af: ldc2_w -267067510485970088
      // 0b2: lload 3
      // 0b3: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: istore 26
      // 0bb: ifeq 0d5
      // 0be: iload 26
      // 0c0: sipush 17760
      // 0c3: ldc2_w 8967271819523505694
      // 0c6: lload 3
      // 0c7: lxor
      // 0c8: invokedynamic k (IJ)I bsm=a/aE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ixor
      // 0ce: istore 27
      // 0d0: aload 5
      // 0d2: ifnonnull 207
      // 0d5: iload 26
      // 0d7: sipush 22749
      // 0da: ldc2_w 7688496204297151392
      // 0dd: lload 3
      // 0de: lxor
      // 0df: invokedynamic k (IJ)I bsm=a/aE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: goto 0f1
      // 0e7: ldc2_w -267067510485970088
      // 0ea: lload 3
      // 0eb: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: ixor
      // 0f2: istore 27
      // 0f4: aload 5
      // 0f6: ifnonnull 207
      // 0f9: aload 0
      // 0fa: getfield a/aE.t La/iO;
      // 0fd: ldc2_w -266591284359672529
      // 100: lload 3
      // 101: invokedynamic s (Ljava/lang/Object;JJ)V bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: goto 113
      // 109: ldc2_w -267067510485970088
      // 10c: lload 3
      // 10d: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: bipush 1
      // 114: ireturn
      // 115: lload 8
      // 117: lload 6
      // 119: ldiv
      // 11a: lstore 11
      // 11c: aload 10
      // 11e: lload 11
      // 120: ldc2_w -267180196282940866
      // 123: lload 3
      // 124: invokedynamic s (Ljava/lang/Object;JJJ)Z bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: istore 13
      // 12b: lload 8
      // 12d: lload 11
      // 12f: lload 6
      // 131: lmul
      // 132: lsub
      // 133: l2d
      // 134: lload 6
      // 136: l2d
      // 137: ddiv
      // 138: dstore 14
      // 13a: iload 13
      // 13c: ifeq 145
      // 13f: dconst_1
      // 140: dload 14
      // 142: dsub
      // 143: dstore 14
      // 145: aload 0
      // 146: getfield a/aE.M La/vQ;
      // 149: ldc2_w -267484455803253502
      // 14c: lload 3
      // 14d: invokedynamic s (Ljava/lang/Object;JJ)La/IL; bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: astore 16
      // 154: aload 16
      // 156: dload 14
      // 158: ldc2_w -268186123641394260
      // 15b: lload 3
      // 15c: invokedynamic s (Ljava/lang/Object;DJJ)D bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: dstore 17
      // 163: aload 16
      // 165: dload 14
      // 167: ldc2_w -267641998810099610
      // 16a: lload 3
      // 16b: invokedynamic s (Ljava/lang/Object;DJJ)D bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ldc2_w 1.0E9
      // 173: dmul
      // 174: lload 6
      // 176: l2d
      // 177: ddiv
      // 178: iload 13
      // 17a: aload 5
      // 17c: ifnull 190
      // 17f: ifeq 193
      // 182: goto 18f
      // 185: ldc2_w -267067510485970088
      // 188: lload 3
      // 189: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: bipush -1
      // 190: goto 194
      // 193: bipush 1
      // 194: i2d
      // 195: dmul
      // 196: dstore 19
      // 198: bipush 0
      // 199: istore 21
      // 19b: iload 21
      // 19d: aload 0
      // 19e: getfield a/aE.t La/iO;
      // 1a1: ldc2_w -267234407351057080
      // 1a4: lload 3
      // 1a5: invokedynamic s (Ljava/lang/Object;JJ)I bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: if_icmpge 205
      // 1ad: aload 0
      // 1ae: getfield a/aE.t La/iO;
      // 1b1: iload 21
      // 1b3: ldc2_w -267855160433272300
      // 1b6: lload 3
      // 1b7: invokedynamic s (Ljava/lang/Object;IJJ)D bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: dstore 22
      // 1be: aload 5
      // 1c0: aload 0
      // 1c1: getfield a/aE.t La/iO;
      // 1c4: iload 21
      // 1c6: ldc2_w -267901582878153980
      // 1c9: lload 3
      // 1ca: invokedynamic s (Ljava/lang/Object;IJJ)D bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: dload 22
      // 1d1: dsub
      // 1d2: dstore 24
      // 1d4: aload 0
      // 1d5: getfield a/aE.t La/iO;
      // 1d8: iload 21
      // 1da: dload 22
      // 1dc: dload 24
      // 1de: dload 17
      // 1e0: dmul
      // 1e1: dadd
      // 1e2: aload 0
      // 1e3: getfield a/aE.t La/iO;
      // 1e6: iload 21
      // 1e8: dload 24
      // 1ea: dload 19
      // 1ec: dmul
      // 1ed: ldc2_w -267443431675552089
      // 1f0: lload 3
      // 1f1: invokedynamic s (Ljava/lang/Object;IDJJ)D bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: ldc2_w -267594500427081562
      // 1f9: lload 3
      // 1fa: invokedynamic s (Ljava/lang/Object;IDDJJ)V bsm=a/aE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: iinc 21 1
      // 202: ifnonnull 19b
      // 205: bipush 0
      // 206: ireturn
      // 207: iload 27
      // 209: iload 26
      // 20b: ixor
      // 20c: sipush 28048
      // 20f: ldc2_w 5195895157562545900
      // 212: lload 3
      // 213: lxor
      // 214: invokedynamic k (IJ)I bsm=a/aE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: ixor
      // 21a: tableswitch 30 0 3 -383 -261 -263 -289
      // 238: aconst_null
      // 239: athrow
      // try (33 -> 36): 37 a/Pl
      // try (49 -> 58): 59 a/Pl
      // try (64 -> 73): 74 a/Pl
      // try (88 -> 96): 97 a/Pl
      // try (103 -> 110): 111 a/Pl
      // try (155 -> 169): 170 a/Pl
   }

   public static void j(String[] var0) {
      L = var0;
   }

   public static String[] d() {
      return L;
   }

   static {
      long var11 = a ^ 41477165630825L;
      a();
      String[] var10000 = new String[1];
      b<"e">(var10000, 1404378175265101148L, var11);
      Cipher var0;
      Cipher var14 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var14.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "âÛÆå\u0005\n1\u0003Å÷ölòè\r:";
      int var5 = "âÛÆå\u0005\n1\u0003Å÷ölòè\r:".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var15 = var6;
         var10001 = var3++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var15[var10001] = var22;
                  if (var2 >= var5) {
                     b = var6;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var15[var10001] = var22;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "f\u00129pÞl5sêùÖd½OY\u0099";
                  var5 = "f\u00129pÞl5sêùÖd½OY\u0099".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var15 = var6;
            var10001 = var3++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1842;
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
         throw new RuntimeException("a/aE", var15);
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
         throw new RuntimeException("a/aE" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 49;
         case 1 -> 40;
         case 2 -> 45;
         case 3 -> 56;
         case 4 -> 23;
         case 5 -> 26;
         case 6 -> 62;
         case 7 -> 19;
         case 8 -> 27;
         case 9 -> 21;
         case 10 -> 57;
         case 11 -> 10;
         case 12 -> 38;
         case 13 -> 18;
         case 14 -> 35;
         case 15 -> 59;
         case 16 -> 39;
         case 17 -> 60;
         case 18 -> 9;
         case 19 -> 30;
         case 20 -> 44;
         case 21 -> 7;
         case 22 -> 8;
         case 23 -> 34;
         case 24 -> 37;
         case 25 -> 12;
         case 26 -> 29;
         case 27 -> 28;
         case 28 -> 17;
         case 29 -> 5;
         case 30 -> 1;
         case 31 -> 33;
         case 32 -> 48;
         case 33 -> 11;
         case 34 -> 46;
         case 35 -> 15;
         case 36 -> 6;
         case 37 -> 2;
         case 38 -> 16;
         case 39 -> 31;
         case 40 -> 58;
         case 41 -> 4;
         case 42 -> 52;
         case 43 -> 36;
         case 44 -> 50;
         case 45 -> 55;
         case 46 -> 47;
         case 47 -> 24;
         case 48 -> 51;
         case 49 -> 32;
         case 50 -> 61;
         case 51 -> 13;
         case 52 -> 54;
         case 53 -> 22;
         case 54 -> 20;
         case 55 -> 14;
         case 56 -> 3;
         case 57 -> 53;
         case 58 -> 42;
         case 59 -> 43;
         case 60 -> 63;
         case 61 -> 0;
         case 62 -> 25;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "!\u001b^U";
      e[1] = long.class;
      f[1] = "java/lang/Long";
      e[2] = "c\\H<";
      e[3] = ")Obk";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = "8\u0010)1";
      e[6] = "hr\u0017\u0019";
      e[7] = boolean.class;
      f[7] = "java/lang/Boolean";
      e[8] = "K}tv-\u000e>]\u007fy<ACEl~5\b+";
      e[9] = int.class;
      f[9] = "java/lang/Integer";
      e[10] = "5K\\]";
      e[11] = double.class;
      f[11] = "java/lang/Double";
      e[12] = "%\u0013!\u000e#?P3*\u00012p-+9\u0006;9E";
      e[13] = "l)`\u000fa6g&q@\u00008l-u\u001a";
      e[14] = "|i;B*5%g)!WI2f5D{*?g6!";
      e[15] = "Fr\u0019\u000f\u0005]\u0016zUV?y|+\f\\\u0006W\u0018u\u0018T\u0006=";
      e[16] = "SR]R)\u0005P\u001eIQK\u001dh\u001cZD4\u001f\u0013\u0010JMutTN^Q \u000fX^W\u0010K";
      e[17] = ".\u0001\u0007_\n\u0000-M\u0013\\h\u0013\u0015C\fMW\u0011\u007f\u0014\fA\u0013q.\u001a\u0003\u001a\u0002\u0015p\u000e\u000b\u001ah";
      e[18] = "\"\u0006griA\"Aff\u0018L\u001b\u000e<|}@x\u0003=\u007f\u0018R{\u001e9~{_z\u001d\\lxB~\u001c?ayA\u001b";
      e[19] = "5\u001dn|\u0005&5Zoht\u0003\f\u00155r\u0011'o\u00184qt5l\u00050p\u00178m\u0006U-M.a\u0017:\u007f\t$fg";
      e[20] = "y\u001d\r\u007f2`zQ\u0019|P}B_\u0006moq(\b\u0006a+\u0011";
      e[21] = "a\u0015\u001b\u000eb\u001eaR\u001a\u001a\u0013:XR\u0019\u000b~\u000f7\u0000]\u0001y\u007f";
      e[22] = "^\rP)P\u001f\u000e\u0005\u001cpj\u0013dQUp\f\u0000\u001b\u0017\u0011l\u0017\u007f";
      e[23] = ":\u0005;^%8:B:JT\u0006\u0003\r`P19`\u0000aSTd:\u0016mB;6~\u001cj2";
      e[24] = "EJ\u0002\u000b,A\u0002\u0002\u0005I\u0017\u0004zJ\u0002\u0019p\u0018\u001c\u0013C\u001dyxJBP\u0014w\u001e\u0013\u0003T\u001d\u0017";
      e[25] = "X2\u0007#\u0015/\b:Kz/\u000fbn\u0002zI0\u001d(FfRORh\u0011zO)\u000b)\u0015s/\u007fZ:\u001c}I&\u001b>\u0015\u001d\u0014&\u000fi\u0011yJ2\u0007i{";
      e[26] = "g\u0010\u0010E\nj>\u001e\u0002&Q\u0016dOD^\u0000/#\u0007C\u001c;";
      e[27] = "\u0010g\r=\u001d:@oAd'4*;\bdA%U}LxZZ\u001a=\u001bdG<C|\u001fm'j\u0012o\u0016cA3Sk\u001f\u0003";
      e[28] = "6m,z\u001eQfe`#$u\f1)#BNswm?Y1<7:#DWev>*$";
      e[29] = "a\u001e\u0014_\u0002W1\u0016X\u00068X[B\u0011\u0006^H$\u0004U\u001aE7kD\u0002\u0006XQ2\u0005\u0006\u000f8";
      e[30] = "U\">2\u0018 \f,,QN\\P7i=X=Pph))";
      e[31] = "Ud\u00079\u0006Q\u0005lK`<co=\u0012j\u0005[\u000bc\u0006b\u00051";
      e[32] = "\u001b/~C?q\\gy\u0001\u0004\u0007$/~Qc(Bv?UjH\u0014',\\d.Mf(U\u0004";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, aE.class.getClassLoader());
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
            var12 = b(924126973652067L, 0L);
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
            var23 = b(924126973652067L, 0L);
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
            var23 = b(924126973652067L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 163 && var8 != 254 && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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
         throw new RuntimeException("a/aE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
