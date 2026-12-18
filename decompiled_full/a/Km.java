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
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum Km {
   private static final Gz y;
   private static final long a = odd.FR(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[61];
   private static final String[] d = new String[61];

   public static Wi s(od var0) {
      return new Wi(Objects.requireNonNull(var0, null));
   }

   public static ny D(pD var0) {
      long var1 = a ^ 51732648196889L;
      return new ny(a<"ö">(var0, -2075707336640588817L, var1));
   }

   public static Bc N(od var0, od var1) {
      long var2 = a ^ 79237842301165L;
      return a<"ö">(var0, var1, var0, var1, -1674626883902754553L, var2);
   }

   public static Bc j(od var0, od var1) {
      long var2 = a ^ 55597648568780L;
      return a<"ö">(var0, var0, var1, var1, 8783142117759164454L, var2);
   }

   public static Bc P(od var0, od var1) {
      long var2 = a ^ 162944422186L;
      return a<"ö">(var0, var1, var1, var0, 650153928723779776L, var2);
   }

   public static Bc C(od var0, od var1, od var2, od var3) {
      long var4 = a ^ 135271714786381L;
      return new Bc(a<"e">(-7754797291076580430L, var4), var0, var1, var3, var2);
   }

   public static MU G(od var0, od var1) {
      long var2 = a ^ 28700843252466L;
      return a<"ö">(new od[]{var0, var1}, null, -9018097637513759604L, var2);
   }

   public static MU P(od[] var0, float[] var1) {
      long var2 = a ^ 121796791430327L;
      return a<"ö">(0.0, var0, var1, 8402863390540463608L, var2);
   }

   public static MU g(double var0, od[] var2, float[] var3) {
      long var4 = a ^ 42677627310567L;
      return a<"ö">(
         a<"e">(5318261691061519889L, var4),
         var2,
         var3,
         a<"é">(a<"ö">(new Object[]{var0}, 5316614785434149997L, var4), 5317024153152665896L, var4),
         5316707032308786836L,
         var4
      );
   }

   public static MU H(double var0, od... var2) {
      long var3 = a ^ 105505497234202L;
      return a<"ö">(Math.toRadians(var0), var2, null, -6687345679173440939L, var3);
   }

   public static MU Q(od[] var0, float[] var1) {
      long var2 = a ^ 83416229042141L;
      long var4 = var2 ^ 91867343373909L;
      return a<"ö">(new Object[]{var4, a<"e">(-3462284667519593977L, var2), var0, var1}, -3462190727021014967L, var2);
   }

   public static MU d(od[] var0, float[] var1) {
      long var2 = a ^ 12486453289209L;
      long var4 = var2 ^ 20939717865841L;
      return a<"ö">(new Object[]{var4, a<"e">(8707026241971046415L, var2), var0, var1}, 8707590472776640365L, var2);
   }

   public static MU p(od[] var0, float[] var1) {
      long var2 = a ^ 135128978771387L;
      long var4 = var2 ^ 108535839611955L;
      return a<"ö">(new Object[]{var4, a<"e">(-3057434450368261776L, var2), var0, var1}, -3056287340210763217L, var2);
   }

   public static MU b(dK var0, od[] var1, float[] var2, Gz var3) {
      long var4 = a ^ 61677702533498L;
      long var6 = var4 ^ 68028580100190L;
      return new MU(
         a<"e">(5284463904552310405L, var4),
         Objects.requireNonNull(var0, null),
         a<"ö">(new Object[]{var6, var1, var2}, 5283551761237622104L, var4),
         Objects.requireNonNull(var3, null)
      );
   }

   public static MU X(od var0, double var1, double var3, double var5) {
      long var7 = a ^ 114600549312443L;
      a<"ö">(-30091799566133646L, var7);
      od var10 = a<"é">(var0, 0.0, -29393319979975702L, var7);
      double[] var11 = new double[4];
      a<"ö">(var1, var3, var5, var11, -30767139232241817L, var7);
      Gz var12 = new Gz(0.5, 0.5, 0.0, -0.5, 0.5, 0.5);

      try {
         MU var10000 = new MU(
            a<"e">(-29414346799816636L, var7),
            a<"e">(-30948784669003699L, var7),
            List.of(new b5(var11[0], var10), new b5(var11[1], var0), new b5(var11[2], var0), new b5(var11[3], var10)),
            a<"é">(var12, -29955499402293388L, var7)
         );
         if (a<"ö">(-30609815858128493L, var7)) {
            a<"ö">(new String[2], -31402359552250528L, var7);
         }

         return var10000;
      } catch (Pl var13) {
         throw a<"ö">(var13, -29802802541733021L, var7);
      }
   }

   public static void r(double param0, double param2, double param4, double[] param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Km.a J
      // 03: ldc2_w 92802372366329
      // 06: lxor
      // 07: lstore 7
      // 09: bipush 0
      // 0a: bipush 4
      // 0b: aload 6
      // 0d: arraylength
      // 0e: invokestatic java/util/Objects.checkFromIndexSize (III)I
      // 11: pop
      // 12: dload 2
      // 13: dconst_0
      // 14: invokestatic java/lang/Math.max (DD)D
      // 17: ldc2_w 0.5
      // 1a: dmul
      // 1b: dstore 10
      // 1d: dload 4
      // 1f: ldc2_w 1.0E-5
      // 22: invokestatic java/lang/Math.max (DD)D
      // 25: dstore 12
      // 27: aload 6
      // 29: bipush 0
      // 2a: dload 0
      // 2b: dload 10
      // 2d: dsub
      // 2e: dload 12
      // 30: dsub
      // 31: dconst_0
      // 32: dconst_1
      // 33: invokestatic java/lang/Math.clamp (DDD)D
      // 36: dastore
      // 37: ldc2_w -587952885261836752
      // 3a: lload 7
      // 3c: invokedynamic ö (JJ)[Ljava/lang/String; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: aload 6
      // 43: bipush 1
      // 44: dload 0
      // 45: dload 10
      // 47: dsub
      // 48: aload 6
      // 4a: bipush 0
      // 4b: daload
      // 4c: dconst_1
      // 4d: invokestatic java/lang/Math.clamp (DDD)D
      // 50: dastore
      // 51: aload 6
      // 53: bipush 2
      // 54: dload 0
      // 55: dload 10
      // 57: dadd
      // 58: aload 6
      // 5a: bipush 1
      // 5b: daload
      // 5c: dconst_1
      // 5d: invokestatic java/lang/Math.clamp (DDD)D
      // 60: dastore
      // 61: aload 6
      // 63: bipush 3
      // 64: dload 0
      // 65: dload 10
      // 67: dadd
      // 68: dload 12
      // 6a: dadd
      // 6b: aload 6
      // 6d: bipush 2
      // 6e: daload
      // 6f: dconst_1
      // 70: invokestatic java/lang/Math.clamp (DDD)D
      // 73: dastore
      // 74: astore 9
      // 76: aload 9
      // 78: ifnull b0
      // 7b: ldc2_w -589552820221718063
      // 7e: lload 7
      // 80: invokedynamic ö (JJ)Z bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: ifeq a5
      // 88: goto 96
      // 8b: ldc2_w -588807306007260383
      // 8e: lload 7
      // 90: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: bipush 0
      // 97: goto a6
      // 9a: ldc2_w -588807306007260383
      // 9d: lload 7
      // 9f: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: bipush 1
      // a6: ldc2_w -589250697501598473
      // a9: lload 7
      // ab: invokedynamic ö (ZJJ)V bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: return
      // try (70 -> 76): 77 a/Pl
      // try (72 -> 83): 83 a/Pl
   }

   public static MU h(od var0, double var1, double var3, double var5) {
      long var7 = a ^ 134387333058043L;
      od var9 = a<"é">(var0, 0.0, 6185554371227767210L, var7);
      return new MU(
         a<"e">(6185533341719448068L, var7),
         a<"e">(6184038487615166989L, var7),
         List.of(new b5(0.0, var0), new b5(var1, var0), new b5(var3, var9), new b5(1.0, var9)),
         a<"ö">(var5, 1.0, 6185465492703638813L, var7)
      );
   }

   private static MU L(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      return a<"ö">((dK)var0[1], (od[])var0[2], (float[])var0[3], a<"é">(y, 1262343663421907301L, var2), 1262660960929873625L, var2);
   }

   private static List E(Object[] var0) {
      float[] var4 = (float[])var0[2];
      long var1 = (Long)var0[0];
      od[] var3 = (od[])var0[1];
      var1 = a ^ var1;
      long var5 = var1 ^ 104767336846725L;
      long var7 = var1 ^ 33123048148516L;
      String[] var10000 = a<"ö">(2965663525851726031L, var1);
      od[] var10 = a<"ö">(new Object[]{var3, var5}, 2965973339812000587L, var1);
      int var10002 = var10.length;
      Object[] var10005 = new Object[]{null, null, var7};
      var10005[1] = var10002;
      var10005[0] = var4;
      float[] var11 = a<"ö">(var10005, 2967365600391580812L, var1);
      ArrayList var12 = new ArrayList(var10.length);
      String[] var9 = var10000;
      int var13 = 0;

      while (var13 < var10.length) {
         do {
            try {
               if (var9 != null) {
                  return var12;
               }

               var12.add(new b5(var11[var13], var10[var13]));
               var13++;
               if (var9 == null) {
                  break;
               }
            } catch (Pl var14) {
               throw a<"ö">(var14, 2966515817333427678L, var1);
            }
         } while (var1 <= -8240021737092409130L);
         break;
      }

      var12.sort(Comparator.comparingDouble(b5::VP));
      return List.copyOf(var12);
   }

   private static od[] n(Object[] param0) {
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
      // 04: checkcast [La/od;
      // 07: astore 3
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic a/Km.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w 2634365118486252904
      // 1c: lload 1
      // 1d: invokedynamic ö (JJ)[Ljava/lang/String; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 3
      // 25: aload 4
      // 27: ifnonnull 87
      // 2a: ifnull 5e
      // 2d: goto 3a
      // 30: ldc2_w 2633528495045116025
      // 33: lload 1
      // 34: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 3
      // 3b: aload 4
      // 3d: ifnonnull 89
      // 40: goto 4d
      // 43: ldc2_w 2633528495045116025
      // 46: lload 1
      // 47: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: arraylength
      // 4e: ifne 88
      // 51: goto 5e
      // 54: ldc2_w 2633528495045116025
      // 57: lload 1
      // 58: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: bipush 2
      // 5f: anewarray 52
      // 62: dup
      // 63: bipush 0
      // 64: ldc2_w 2632611950904062346
      // 67: lload 1
      // 68: invokedynamic e (JJ)La/od; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: aastore
      // 6e: dup
      // 6f: bipush 1
      // 70: ldc2_w 2632611950904062346
      // 73: lload 1
      // 74: invokedynamic e (JJ)La/od; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: aastore
      // 7a: goto 87
      // 7d: ldc2_w 2633528495045116025
      // 80: lload 1
      // 81: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: areturn
      // 88: aload 3
      // 89: arraylength
      // 8a: getstatic a/Km.b J
      // 8d: l2i
      // 8e: invokestatic java/lang/Math.min (II)I
      // 91: istore 5
      // 93: iload 5
      // 95: bipush 2
      // 96: invokestatic java/lang/Math.max (II)I
      // 99: anewarray 52
      // 9c: astore 6
      // 9e: bipush 0
      // 9f: istore 7
      // a1: iload 7
      // a3: iload 5
      // a5: if_icmpge de
      // a8: aload 6
      // aa: lconst_1
      // ab: lload 1
      // ac: lcmp
      // ad: ifge fb
      // b0: iload 7
      // b2: aload 3
      // b3: iload 7
      // b5: aaload
      // b6: aconst_null
      // b7: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // ba: checkcast a/od
      // bd: aastore
      // be: aload 4
      // c0: ifnonnull f9
      // c3: iinc 7 1
      // c6: aload 4
      // c8: ifnull a1
      // cb: lconst_1
      // cc: lload 1
      // cd: lcmp
      // ce: ifgt be
      // d1: goto de
      // d4: ldc2_w 2633528495045116025
      // d7: lload 1
      // d8: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: athrow
      // de: iload 5
      // e0: bipush 1
      // e1: if_icmpne f9
      // e4: aload 6
      // e6: bipush 1
      // e7: aload 6
      // e9: bipush 0
      // ea: aaload
      // eb: aastore
      // ec: goto f9
      // ef: ldc2_w 2633528495045116025
      // f2: lload 1
      // f3: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Km.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f8: athrow
      // f9: aload 6
      // fb: areturn
      // try (21 -> 25): 26 a/Pl
      // try (24 -> 33): 34 a/Pl
      // try (30 -> 40): 41 a/Pl
      // try (38 -> 59): 60 a/Pl
      // try (81 -> 99): 104 a/Pl
      // try (108 -> 117): 118 a/Pl
   }

   private static float[] c(Object[] var0) {
      int var2 = (Integer)var0[1];
      long var3 = (Long)var0[2];
      float[] var1 = (float[])var0[0];
      var3 = a ^ var3;
      String[] var10000 = a<"ö">(9164372754754754249L, var3);
      float[] var6 = new float[var2];
      String[] var5 = var10000;

      label97: {
         label80: {
            try {
               var14 = var1;
               if (var5 != null) {
                  break label80;
               }

               if (var1 == null) {
                  break label97;
               }
            } catch (Pl var11) {
               throw a<"ö">(var11, 9164101073997781976L, var3);
            }

            var14 = var1;
         }

         label74: {
            try {
               var15 = var14.length;
               if (var5 != null) {
                  break label74;
               }

               if (var15 < var2) {
                  break label97;
               }
            } catch (Pl var10) {
               throw a<"ö">(var10, 9164101073997781976L, var3);
            }

            var15 = 0;
         }

         int var13 = var15;

         while (var13 < var2) {
            do {
               try {
                  if (var5 != null) {
                     return var6;
                  }

                  var6[var13] = Math.clamp(var1[var13], 0.0F, 1.0F);
                  var13++;
                  if (var5 == null) {
                     break;
                  }
               } catch (Pl var9) {
                  throw a<"ö">(var9, 9164101073997781976L, var3);
               }
            } while (0L >= var3);
            break;
         }

         return var6;
      }

      int var7 = 0;

      while (var7 < var2) {
         do {
            try {
               if (var5 != null) {
                  return var6;
               }

               var6[var7] = (float)var7 / (var2 - 1);
               var7++;
               if (var5 == null) {
                  break;
               }
            } catch (Pl var8) {
               throw a<"ö">(var8, 9164101073997781976L, var3);
            }
         } while (1809571361312224770L < var3);
         break;
      }

      return var6;
   }

   private static Gz Q(Object[] var0) {
      double var1 = (Double)var0[0];
      double var3 = Math.cos(var1);
      double var5 = Math.sin(var1);
      double var7 = Math.max(Math.abs(var3) + Math.abs(var5), 1.0E-9);
      return new Gz(var3 / var7, var5 / var7, 0.5 - (var3 + var5) * 0.5 / var7, -var5, var3, 0.5 + var5 * 0.5 - var3 * 0.5);
   }

   static {
      long var5 = a ^ 6687372850359L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -5546341193387641559L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      b = var7;
      y = new Gz(2.0, 0.0, -1.0, 0.0, 2.0, -1.0);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 24;
         case 1 -> 62;
         case 2 -> 8;
         case 3 -> 61;
         case 4 -> 39;
         case 5 -> 50;
         case 6 -> 13;
         case 7 -> 16;
         case 8 -> 48;
         case 9 -> 35;
         case 10 -> 37;
         case 11 -> 44;
         case 12 -> 60;
         case 13 -> 45;
         case 14 -> 42;
         case 15 -> 49;
         case 16 -> 3;
         case 17 -> 31;
         case 18 -> 53;
         case 19 -> 5;
         case 20 -> 9;
         case 21 -> 54;
         case 22 -> 55;
         case 23 -> 14;
         case 24 -> 6;
         case 25 -> 58;
         case 26 -> 47;
         case 27 -> 2;
         case 28 -> 22;
         case 29 -> 43;
         case 30 -> 20;
         case 31 -> 63;
         case 32 -> 7;
         case 33 -> 56;
         case 34 -> 40;
         case 35 -> 0;
         case 36 -> 41;
         case 37 -> 4;
         case 38 -> 12;
         case 39 -> 17;
         case 40 -> 57;
         case 41 -> 25;
         case 42 -> 26;
         case 43 -> 27;
         case 44 -> 29;
         case 45 -> 11;
         case 46 -> 52;
         case 47 -> 1;
         case 48 -> 34;
         case 49 -> 21;
         case 50 -> 32;
         case 51 -> 51;
         case 52 -> 18;
         case 53 -> 46;
         case 54 -> 19;
         case 55 -> 33;
         case 56 -> 28;
         case 57 -> 38;
         case 58 -> 15;
         case 59 -> 30;
         case 60 -> 23;
         case 61 -> 59;
         case 62 -> 36;
         default -> 10;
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
      c[0] = "{~p/";
      c[1] = "s\u0015O-";
      c[2] = "avXnou\u0014VSa~:uXXjz`\u0001";
      c[3] = "^dHS";
      c[4] = "\u001d\u001eX\u001dk";
      c[5] = "\fa}\u000e\u0003\u0000yAv\u0001\u0012O\u0004Ye\u0006\u001b\u0006l";
      c[6] = "\\\u0011\u0001U";
      c[7] = "&Xw";
      c[8] = "TzYfw\u0013!ZRif\\@TYbb\u00064";
      c[9] = "l2('1Dr:2hSXu'";
      c[10] = "oI\u0013l";
      c[11] = boolean.class;
      d[11] = "java/lang/Boolean";
      c[12] = void.class;
      d[12] = "java/lang/Void";
      c[13] = "9\u0006\u0019/";
      c[14] = "9\u0014\u0005Z";
      c[15] = " \bY:";
      c[16] = "AB\u007f\u000f$.4bt\u00005aUl\u007f\u000b1;!";
      c[17] = "S\u001f\u001feD~3";
      c[18] = " \n";
      c[19] = "6\\3B\u0002\u0007V";
      c[20] = "WJ";
      c[21] = double.class;
      d[21] = "java/lang/Double";
      c[22] = "\u0019'NvH\u000by";
      c[23] = "m\\";
      c[24] = "ht\u0018";
      c[25] = "/\u0019>m";
      c[26] = "+\r`}_\t^-krNF?#`yJ\u001cK";
      c[27] = "}\u0017l]?Z\u001d";
      c[28] = "\u0010l\u000bz3+eL\u0000u\"d\u0004B\u000b~&>p";
      c[29] = "@\u0002+AbY ";
      c[30] = "?P&SV\u0010Jp-\\G_+~&WC\u0005_";
      c[31] = "gC";
      c[32] = "a]@H^Y\u0014}KGO\u0016ieX@F_\u0001";
      c[33] = "=7";
      c[34] = "K\u0010 z$\f@\u001f15E\u0002K\u00145o";
      c[35] = "\u0010y\u0002.\u00140\fuNL.R\u0010y\u0002.\u00140\fuN";
      c[36] = "7\u0014\u001eZg 5Z\u001eR\\\u0014\u000eF\u0000\r#,pI\u0010Z.Lj_\f^cqlY\bF\\v>Z\u0017\u0006`3rE\u0010=";
      c[37] = "(L+\"\n.s\u0016)1f\u000f\u0013Ci{\u001b%w\u0019hv\u000bJ#Z**\u001c{nDe;f";
      c[38] = "\u0012\u0005f4j@\u0016Ho)\u0016\u0004-\nb%l\u0001\u001c\u000f{<&|\u001dI 6lMPWo'\u0016";
      c[39] = "I;\u000f\u0000N<Ku\u000f\bu?pdGV\u0011l@`D\n\tP\u0013eN\u0018\u0015.\u001cu\u0019\u0015u4\ni\u001dXH2\fm\u0005gO`\u000frE[\n,\u0010u~";
      c[40] = "\u0015\b\u0000Y-\u001f\u0017F\u0000Q\u0016\u0018,]MXyOJI\r\u0005(sHC\u0012])NNE\u0016E\u0016";
      c[41] = ">{I*Uk:6@7)7\u0001tM;S*0qT\"\u0019W";
      c[42] = "V,,rW\u0018Tb,zl9oyas\u0003H\tm!.RtQe$j\\I\u0010dewl";
      c[43] = "\u007f\u000b\t\u000ff2y[\b\fZ\r\u001fQ\tJ%/%\u0001\u000e[jM\u007f\u000b\t\u000ff2y[\b\fZ";
      c[44] = "\u0015\u000feh\u001b@\t\u0003)\n\u001a\"\u0015\u000feh\u001b@\t\u0003)";
      c[45] = "i'6._\nki6&d\fPr{/\u000bZ6f;rZf1l=-\u000f\u001ej(y*d";
      c[46] = "b qJJ\"`nqBq4[\u007f9\u001c\u0015rk{:@\rN5(1IM~1+mQq b d\u0011A$a||-\u0017q4k{\u0012\u001425,\u0000\u001d\rq:k1P\u0013>+\u0011";
      c[47] = ";$#Nj\u001f68-\u0007\u0004?\ny1Bv\rvt-L?";
      c[48] = "\u0013~]cGWH$_p+T(q\u001f:V\\L+\u001e7F3";
      c[49] = "\u0005\n\u0006Hb#\u0019\u0006J*IA\u0005\n\u0006Hb#\u0019\u0006J";
      c[50] = "Y\u0012Nw ;Y\u000fA%@90\u0007]#{<W\u0007@,)\\";
      c[51] = "!3\u0011\u0004\u0019E#}\u0011\f\"m\u0018f\\\u0005M\u0015~r\u001cX\u001c)\"2\u001f\u001b\u0019\u0015g~\u0000\u001c\"";
      c[52] = "q{\u0001\u0002\u0007es5\u0001\n<PH.L\u0003S5.:\f^\u0002\t!6\u001f^\\n!+\u0010\f<";
      c[53] = "Ks\bK&4I=\bC\u001d>r&EJrd\u00142\u0005\u0017#X\u0011-IS}&\u001e=\u001e^\u001d";
      c[54] = "\u001f\u001f\u0002\u00159{\u001dQ\u0002\u001d\u0002\\&\u001f\u001f\fpyZ\u0012\u0003\u00029\u0017\u0017B\r\u0000lk\u001a^\u0003I\u0002&JP\u0001\u001c~+V^Hr3{X\\\u001d\u000e>gV\u0015s\u001b<(\u001dKM\nceT.";
      c[55] = "~\b*'zX|F*/A^G\\=1#R%@1}AW(\t$ ?X8^)@%N$Zd}#H B[)=[|Y<) T.9ap>L|\u0005$<!KG";
      c[56] = "T\u0005VYg}T\u0018Y\u000b\u0007X=\u0017\u0000Sc&\r\u0013\u0003\u000f{\u001aS@\b\u0006;*WCT\u001e\u0007sA\u0016\u0002\u0002`s\\\u0019Pb";
      c[57] = "\u0012f`H8I\u001360\t\u0002y/fgK;\u001aFg7\u001bz";
      c[58] = "f\b\u001di\t.k\u0014\u0013 g7W\nZ*\u0003ng\u000eYv\u001bRf\b\u001di\t.k\u0014\u0013 g";
      c[59] = "\u0014Hg5\"U\bD+W\u00157\u0014Hg5\"U\bD+";
      c[60] = "a\u001b7n\u00171cU7f,4X\u0016,2\u0011$\"V~8\u0017]d@}4U'$\u0012w2,";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Km.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(2400004401848600L, 0L);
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
      Object var5 = c[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2400004401848600L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(2400004401848600L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'W' && var8 != 221 && var8 != 'e' && var8 != 253) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 246) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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
         throw new RuntimeException("a/Km" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
