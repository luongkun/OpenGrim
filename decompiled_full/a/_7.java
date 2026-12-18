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

public class _7 extends _A<FV> {
   public static final _7 j;
   public static final long i;
   public static final long P;
   public static final long E;
   public static final long c;
   private static final long a = odd.ZJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[26];
   private static final String[] g = new String[26];

   private _7(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"l">(11097, 8984650473142773790L ^ var1),
            List.of(
               new FC(a<"l">(17034, 2311779271202439631L ^ var1), new lR(b<"Ñ">(-430574028306773226L, var1), null, false)),
               new FC(a<"l">(5413, 4241819457984583271L ^ var1), new lR(b<"Ñ">(-430825253046684272L, var1), a<"l">(10955, 6949245525149575565L ^ var1), false)),
               new FC(a<"l">(14956, 1671171875995416879L ^ var1), new lR(b<"Ñ">(-432314358938121117L, var1), null, false)),
               new FC(a<"l">(23947, 9008152637007601359L ^ var1), new lR(b<"Ñ">(-432085626344329194L, var1), null, false))
            ),
            List.of()
         ),
         FV.class
      );
   }

   @Override
   public List<_A<?>> y() {
      long var1 = a ^ 79796515773502L;
      return List.of(b<"Ñ">(-3014592423239795292L, var1));
   }

   public boolean F(FV param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_7.a J
      // 03: ldc2_w 50016280324890
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -2231070433484129724
      // 0b: lload 3
      // 0c: invokedynamic ö (JJ)I bsm=a/_7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifne 47
      // 19: lookupswitch 49 1 3 29
      // 2c: ldc2_w -2229402165280874270
      // 2f: lload 3
      // 30: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/_7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/FV.ai ()Z
      // 3a: goto 47
      // 3d: ldc2_w -2229402165280874270
      // 40: lload 3
      // 41: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/_7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -2231010164574147809
      // 4f: lload 3
      // 50: invokedynamic Ñ (JJ)La/f9; bsm=a/_7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -2231151458791296001
      // 58: lload 3
      // 59: invokedynamic y (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int m(FV param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_7.a J
      // 03: ldc2_w 44721602151586
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1058803941483468284
      // 0b: lload 3
      // 0c: invokedynamic ö (JJ)I bsm=a/_7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifne 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w 1060482655328964442
      // 2f: lload 3
      // 30: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/_7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/FV.ak ()I
      // 3a: goto 47
      // 3d: ldc2_w 1060482655328964442
      // 40: lload 3
      // 41: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/_7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w 1060455432454864807
      // 4f: lload 3
      // 50: invokedynamic Ñ (JJ)La/f9; bsm=a/_7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 1058731016900615239
      // 58: lload 3
      // 59: invokedynamic y (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float o(FV var1, int var2) {
      long var3 = a ^ 114490478278348L;
      throw b<"y">(this, var2, b<"Ñ">(8996299166176851769L, var3), 8997944443985260073L, var3);
   }

   public CharSequence B(FV var1, int var2) {
      long var3 = a ^ 40105253786224L;

      try {
         switch (var2) {
            case 2:
               return var1.vK();
         }
      } catch (Pl var5) {
         throw b<"ö">(var5, 1757982263964506504L, var3);
      }

      throw b<"y">(this, var2, b<"Ñ">(1757289096939417088L, var3), 1757339080235846293L, var3);
   }

   public Object i(FV var1, int var2) {
      long var3 = a ^ 39783737449632L;

      try {
         switch (var2) {
            case 1:
               return var1.r2();
         }
      } catch (Pl var5) {
         throw b<"ö">(var5, 1636385397705840472L, var3);
      }

      throw b<"y">(this, var2, b<"Ñ">(1636600648575260963L, var3), 1635742084179723333L, var3);
   }

   static {
      long var20 = a ^ 96698025186913L;
      long var22 = var20 ^ 64339380137058L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[6];
      int var16 = 0;
      String var15 = "¡ÿ°\u001fibíµ\u0088®äÚ;îYà\u009fð0áúXÀø ÛÅÌ%m\u0087+°\n9\\%½Ä¤ªÏÂ\u0084BW(\u009dÞê\u0015ú?wrg>\u0010\u008aLbG\"®S@ÊÐl\tÇ[\u0097Ø\u0018ÅJ\u0001ß\u0006Q\u008cÈÀ\u008füÁg7ÍÐS£n^TÒæ\u0086";
      int var17 = "¡ÿ°\u001fibíµ\u0088®äÚ;îYà\u009fð0áúXÀø ÛÅÌ%m\u0087+°\n9\\%½Ä¤ªÏÂ\u0084BW(\u009dÞê\u0015ú?wrg>\u0010\u008aLbG\"®S@ÊÐl\tÇ[\u0097Ø\u0018ÅJ\u0001ß\u0006Q\u008cÈÀ\u008füÁg7ÍÐS£n^TÒæ\u0086"
         .length();
      char var14 = 24;
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var26 += var14) >= var17) {
                     b = var18;
                     d = new ConcurrentHashMap();
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[4];
                     int var4 = 0;
                     String var5 = "y\u001c\u009avQQ©\u009e¨8Pïy\u0000Ë²";
                     int var6 = "y\u001c\u009avQQ©\u009e¨8Pïy\u0000Ë²".length();
                     byte var3 = 0;

                     label36:
                     while (true) {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        long[] var30 = var0;
                        var10001 = var4++;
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
                                 var30[var10001] = var47;
                                 if (var3 >= var6) {
                                    c = var0[0];
                                    E = var0[3];
                                    i = var0[1];
                                    P = var0[2];
                                    j = new _7(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "Ès\u008dÝº@ïqâÀN\u00adÛóQ\u000e";
                                 var6 = "Ès\u008dÝº@ïqâÀN\u00adÛóQ\u000e".length();
                                 var3 = 0;
                           }

                           byte var36 = var3;
                           var3 += 8;
                           var7 = var5.substring(var36, var3).getBytes("ISO-8859-1");
                           var30 = var0;
                           var10001 = var4++;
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

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label54;
                  }

                  var15 = "J&É\u0017¸\u0006dÙ\u007fb<\tÜNö\u0085\u0010Gì+Í¼®cÁ[\u00ad\u000e\u0093\u0092Y`Q";
                  var17 = "J&É\u0017¸\u0006dÙ\u007fb<\tÜNö\u0085\u0010Gì+Í¼®cÁ[\u00ad\u000e\u0093\u0092Y`Q".length();
                  var14 = 16;
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
            var10001 = 0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14660;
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
         throw new RuntimeException("a/_7", var11);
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
         throw new RuntimeException("a/_7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 24;
         case 1 -> 13;
         case 2 -> 16;
         case 3 -> 32;
         case 4 -> 5;
         case 5 -> 31;
         case 6 -> 33;
         case 7 -> 20;
         case 8 -> 15;
         case 9 -> 50;
         case 10 -> 44;
         case 11 -> 30;
         case 12 -> 2;
         case 13 -> 35;
         case 14 -> 59;
         case 15 -> 11;
         case 16 -> 51;
         case 17 -> 37;
         case 18 -> 25;
         case 19 -> 23;
         case 20 -> 45;
         case 21 -> 36;
         case 22 -> 10;
         case 23 -> 21;
         case 24 -> 3;
         case 25 -> 29;
         case 26 -> 22;
         case 27 -> 34;
         case 28 -> 58;
         case 29 -> 8;
         case 30 -> 48;
         case 31 -> 42;
         case 32 -> 27;
         case 33 -> 47;
         case 34 -> 0;
         case 35 -> 12;
         case 36 -> 38;
         case 37 -> 41;
         case 38 -> 52;
         case 39 -> 39;
         case 40 -> 62;
         case 41 -> 55;
         case 42 -> 53;
         case 43 -> 6;
         case 44 -> 7;
         case 45 -> 57;
         case 46 -> 17;
         case 47 -> 4;
         case 48 -> 46;
         case 49 -> 1;
         case 50 -> 40;
         case 51 -> 9;
         case 52 -> 56;
         case 53 -> 18;
         case 54 -> 49;
         case 55 -> 61;
         case 56 -> 19;
         case 57 -> 43;
         case 58 -> 26;
         case 59 -> 63;
         case 60 -> 54;
         case 61 -> 28;
         case 62 -> 60;
         default -> 14;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      f[0] = "Q_\"d";
      f[1] = "*]v!";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "w`\u000f\u001c";
      f[4] = "!X\u0017tx'*W\u0006;\u0004>%M\bx3\u000e3Z\u0004e\"\"$W";
      f[5] = "Qa6A";
      f[6] = "-Y?\u000f";
      f[7] = float.class;
      g[7] = "java/lang/Float";
      f[8] = "\u0018uB$[{\u0013zSk:u\u0018qW1";
      f[9] = boolean.class;
      g[9] = "java/lang/Boolean";
      f[10] = "kM\u0014.\u0014s`B\u0005ayw`^1*KjdB\u0001*";
      f[11] = "\u001e!l6";
      f[12] = ")sX9+\u001a4,\u001f\u0005s`w3T}a\u001cp/U}\u0010Zp7\u001ct/\u0000!tY\u0005*\u001b<,\u0001\u007fk]v-e";
      f[13] = "Zr+-K\u0011\u0000#hh:s`vm,C__,<o\u0006";
      f[14] = ":U\u0012\u000b\u0000M`\u0004QNq\u000b\u0000QT\n\b\u0003?\u000b\u0005IM";
      f[15] = "yY4\u0018\t+5\u001d6\u001ar~E\u001b-B\nk9\u001c1C\n\u001a";
      f[16] = "9YvNy\nz\u0019fUD\u000f\u0006\u001bg\\:J{X'L!";
      f[17] = "h}\twj;u\"NK6A6|L15q3qZ&QxspL:-\u007foqLKl `=O4*?o#4";
      f[18] = "_hd\\p\fB7#`*v\u0001i!\u001a/F\u0004d7\rKODe!\u00117HXd!`v\f[l8\u00192\tA9Y";
      f[19] = "\r>P\u0016\u001e\u0013\u0010a\u0017*oiS?\u0015PAYV2\u0003G%P\u00163\u0015[YW\n2\u0015*\u001a\u000b\n`\u0000\u0010CT\u000bem";
      f[20] = "$\u001f|`IT~N?%8(\u001e\u001b:aA\u001a!Ak\"\u0004";
      f[21] = "\u0000\u0007li{gZV/,\n7:\u0003*hs)\u0005Y{+6";
      f[22] = "O%\u00192SeRz^\u000e&\u001f\u0011$\\t\f/\u0014)Jch&T(\\\u007f\u0014!H)\\\u000eVzHg\u001d1\u0019\u007fDy$";
      f[23] = "\bi\nuI-\u00156MI\u001bWSh\b*\u000f3^nP)rkRjT4\u0016fT2WI";
      f[24] = "Z0K;v4\u0000a\b~\u0007A`4\r:~z_n\\y;";
      f[25] = "]~}\u000e\u001bB@!:2E8\u0003\u007f8HD\b\u0006r._ \u0001Fs8C\\\u0006Zr82\u0019D\u000b:1N\u001eX\n:@";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, _7.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(585538167441974L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(585538167441974L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(585538167441974L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != '$' && var8 != 239 && var8 != 209 && var8 != 'k') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 246) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/_7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
