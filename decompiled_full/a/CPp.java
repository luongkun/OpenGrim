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

public class CPp {
   public static final int v;
   private static final double Z = 1.0E-8;
   private static final long a = odd.bO(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[21];
   private static final String[] i = new String[21];

   public static void f(int var0, double[] var1, int var2) {
      long var3 = a ^ 100719765644491L;
      c<"V">(
         c<"V">(var0, -7260865090772298521L, var3),
         c<"V">(var0, -7261142400030297214L, var3),
         c<"V">(var0, -7260577102948852696L, var3),
         c<"V">(var0, -7261065213640934656L, var3),
         var1,
         var2,
         -7260674045568014044L,
         var3
      );
   }

   public static double s(int var0) {
      long var1 = a ^ 34694312068113L;
      return (var0 >>> b<"t">(6755, 2743097982726314802L ^ var1) & b<"t">(26794, 2645641092481378808L ^ var1)) / 255.0;
   }

   public static double e(int var0) {
      long var1 = a ^ 19532503587186L;
      return (var0 >>> b<"t">(1245, 7492449608765151470L ^ var1) & b<"t">(26794, 2645647903843087515L ^ var1)) / 255.0;
   }

   public static double a(int var0) {
      long var1 = a ^ 36748941294360L;
      return (var0 & b<"t">(26794, 2645594781471053553L ^ var1)) / 255.0;
   }

   public static double P(int var0) {
      long var1 = a ^ 123767886522003L;
      return (var0 >>> b<"t">(26572, 5384504159304172573L ^ var1)) / 255.0;
   }

   public static void E(double var0, double var2, double var4, double var6, double[] var8, int var9) {
      long var10 = a ^ 80781990388938L;
      long var12 = var10 ^ 68967921532262L;
      long var14 = var10 ^ 81339725151307L;
      Object[] var10004 = new Object[]{null, var0, a<"q">(20810, 3904458253717018289L ^ var10)};
      var10004[0] = var12;
      double var16 = c<"V">(var10004, -7261411378661060526L, var10);
      var10004 = new Object[]{null, var2, a<"q">(32242, 3229009490130876939L ^ var10)};
      var10004[0] = var12;
      double var18 = c<"V">(var10004, -7261411378661060526L, var10);
      var10004 = new Object[]{null, var4, a<"q">(29362, 7387043090735576392L ^ var10)};
      var10004[0] = var12;
      double var20 = c<"V">(var10004, -7261411378661060526L, var10);
      var10004 = new Object[]{null, var6, a<"q">(2637, 3853280710701141429L ^ var10)};
      var10004[0] = var14;
      double var22 = c<"V">(var10004, -7260998485045958078L, var10);
      double var24 = Math.cbrt(0.4122214708 * var16 + 0.5363325363 * var18 + 0.0514459929 * var20);
      double var26 = Math.cbrt(0.2119034982 * var16 + 0.6806995451 * var18 + 0.1073969566 * var20);
      double var28 = Math.cbrt(0.0883024619 * var16 + 0.2817188376 * var18 + 0.6299787005 * var20);
      var8[var9] = var22 * (0.2104542553 * var24 + 0.793617785 * var26 - 0.0040720468 * var28);
      var8[var9 + 1] = var22 * (1.9779984951 * var24 - 2.428592205 * var26 + 0.4505937099 * var28);
      var8[var9 + 2] = var22 * (0.0259040371 * var24 + 0.7827717662 * var26 - 0.808675766 * var28);
      var8[var9 + 3] = var22;
   }

   public static int T(double[] var0, int var1) {
      long var2 = a ^ 41066654598243L;
      long var4 = var2 ^ 11593474990761L;
      double var6 = var0[var1 + 3];

      try {
         if (!(var6 > 1.0E-8)) {
            return 0;
         }
      } catch (IllegalArgumentException var21) {
         throw c<"V">(var21, -318361542990204552L, var2);
      }

      double var8 = var0[var1] / var6;
      double var10 = var0[var1 + 1] / var6;
      double var12 = var0[var1 + 2] / var6;
      double var14 = c<"V">(new Object[]{var8 + 0.3963377774 * var10 + 0.2158037573 * var12}, -318598227702594343L, var2);
      double var16 = c<"V">(new Object[]{var8 - 0.1055613458 * var10 - 0.0638541728 * var12}, -318598227702594343L, var2);
      double var18 = c<"V">(new Object[]{var8 - 0.0894841775 * var10 - 1.291485548 * var12}, -318598227702594343L, var2);
      int var20 = (int)Math.round(Math.min(var6, 1.0) * 255.0);
      int var10000 = var20 << b<"t">(26572, 5384563288694941421L ^ var2);
      Object[] var10004 = new Object[]{null, 4.0767416621 * var14 - 3.3077115913 * var16 + 0.2309699292 * var18};
      var10004[0] = var4;
      var10000 |= c<"V">(var10004, -318718800156382379L, var2) << b<"t">(6755, 2743056938618559296L ^ var2);
      var10004 = new Object[]{null, -1.2684380046 * var14 + 2.6097574011 * var16 - 0.3413193965 * var18};
      var10004[0] = var4;
      var10000 |= c<"V">(var10004, -318718800156382379L, var2) << b<"t">(1245, 7492498441190901247L ^ var2);
      var10004 = new Object[]{null, -0.0041960863 * var14 - 0.7034186147 * var16 + 1.707614701 * var18};
      var10004[0] = var4;
      return var10000 | c<"V">(var10004, -318718800156382379L, var2);
   }

   private static double z(Object[] var0) {
      double var4 = (Double)var0[1];
      String var1 = (String)var0[2];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      long var6 = var2 ^ 31589237669598L;
      Object[] var10004 = new Object[]{null, var4, var1};
      var10004[0] = var6;
      double var8 = c<"V">(var10004, -2761105583837157161L, var2);

      try {
         if (var8 <= 0.04045) {
            return var8 / 12.92;
         }
      } catch (IllegalArgumentException var10) {
         throw c<"V">(var10, -2762735460420594876L, var2);
      }

      return Math.pow((var8 + 0.055) / 1.055, 2.4);
   }

   private static double N(Object[] param0) {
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
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 1
      // 15: pop
      // 16: getstatic a/CPp.a J
      // 19: lload 1
      // 1a: lxor
      // 1b: lstore 1
      // 1c: dload 3
      // 1d: dconst_0
      // 1e: dcmpl
      // 1f: iflt 3d
      // 22: dload 3
      // 23: lload 1
      // 24: ldc2_w 1108828837489217858
      // 27: lcmp
      // 28: ifge 55
      // 2b: dconst_1
      // 2c: dcmpg
      // 2d: ifle 54
      // 30: goto 3d
      // 33: ldc2_w 1767027332672623209
      // 36: lload 1
      // 37: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPp.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: new java/lang/IllegalArgumentException
      // 40: dup
      // 41: aconst_null
      // 42: dload 3
      // 43: pop2
      // 44: pop
      // 45: aconst_null
      // 46: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 49: athrow
      // 4a: ldc2_w 1767027332672623209
      // 4d: lload 1
      // 4e: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPp.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: dload 3
      // 55: dreturn
      // try (18 -> 30): 31 java/lang/IllegalArgumentException
      // try (22 -> 44): 44 java/lang/IllegalArgumentException
   }

   private static int W(Object[] var0) {
      long var1 = (Long)var0[0];
      double var3 = (Double)var0[1];
      var1 = a ^ var1;
      double var5 = Math.clamp(var3, 0.0, 1.0);

      double var10000;
      label17: {
         try {
            if (var5 <= 0.0031308) {
               var10000 = 12.92 * var5;
               break label17;
            }
         } catch (IllegalArgumentException var9) {
            throw c<"V">(var9, 7408019717912914978L, var1);
         }

         var10000 = 1.055 * Math.pow(var5, 0.4166666666666667) - 0.055;
      }

      double var7 = var10000;
      return (int)Math.round(var7 * 255.0);
   }

   private static double x(Object[] var0) {
      double var1 = (Double)var0[0];
      return var1 * var1 * var1;
   }

   static {
      a();
      long var11 = a ^ 116154166115738L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[4];
      int var18 = 0;
      String var17 = "®®Ôò]S\u00adtFåg\u0084\u0016\u0005e7\u0010³ËªaQ\u0011×ÆV\u0017ouÁÄ\u0000\u00ad";
      int var19 = "®®Ôò]S\u00adtFåg\u0084\u0016\u0005e7\u0010³ËªaQ\u0011×ÆV\u0017ouÁÄ\u0000\u00ad".length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new ConcurrentHashMap();
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "ô\u0084UÕ\u009cn\u008b\u0089ì\u0004\u008c»C\u001e8Zk \u001d>l®¬\r";
                     int var5 = "ô\u0084UÕ\u009cn\u008b\u0089ì\u0004\u008c»C\u001e8Zk \u001d>l®¬\r".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new ConcurrentHashMap();
                                    v = b<"t">(9198, var11 ^ 6117597504852155184L);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Òc`\u0090kO\f\u009b\u009bøø\u009e\u0088Ï\u00972";
                                 var5 = "Òc`\u0090kO\f\u009b\u009bøø\u009e\u0088Ï\u00972".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "©S\u0080\u009cj\u0086\u0099¸Äê\u0098\u0003\b\rÕ\u009c\u0010¯Së\u001c¥h¶UÞ,q]RÛ\u0000o";
                  var19 = "©S\u0080\u009cj\u0086\u0099¸Äê\u0098\u0003\b\rÕ\u009c\u0010¯Së\u001c¥h¶UÞ,q]RÛ\u0000o".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23746;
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
         throw new RuntimeException("a/CPp", var11);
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
         throw new RuntimeException("a/CPp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31411;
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
         throw new RuntimeException("a/CPp", var15);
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
         throw new RuntimeException("a/CPp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 41;
         case 1 -> 2;
         case 2 -> 14;
         case 3 -> 39;
         case 4 -> 15;
         case 5 -> 31;
         case 6 -> 13;
         case 7 -> 62;
         case 8 -> 54;
         case 9 -> 34;
         case 10 -> 50;
         case 11 -> 61;
         case 12 -> 63;
         case 13 -> 16;
         case 14 -> 58;
         case 15 -> 56;
         case 16 -> 43;
         case 17 -> 22;
         case 18 -> 1;
         case 19 -> 0;
         case 20 -> 18;
         case 21 -> 23;
         case 22 -> 49;
         case 23 -> 12;
         case 24 -> 30;
         case 25 -> 38;
         case 26 -> 9;
         case 27 -> 29;
         case 28 -> 11;
         case 29 -> 45;
         case 30 -> 48;
         case 31 -> 7;
         case 32 -> 6;
         case 33 -> 44;
         case 34 -> 8;
         case 35 -> 47;
         case 36 -> 19;
         case 37 -> 53;
         case 38 -> 40;
         case 39 -> 36;
         case 40 -> 35;
         case 41 -> 3;
         case 42 -> 20;
         case 43 -> 59;
         case 44 -> 5;
         case 45 -> 25;
         case 46 -> 26;
         case 47 -> 33;
         case 48 -> 21;
         case 49 -> 10;
         case 50 -> 57;
         case 51 -> 28;
         case 52 -> 51;
         case 53 -> 60;
         case 54 -> 46;
         case 55 -> 27;
         case 56 -> 52;
         case 57 -> 55;
         case 58 -> 17;
         case 59 -> 4;
         case 60 -> 42;
         case 61 -> 37;
         case 62 -> 24;
         default -> 32;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "|Wn;\f";
      h[1] = "\u0014*I&I|a\nB)X3\u0000\u0004I\"\\it";
      h[2] = int.class;
      i[2] = "java/lang/Integer";
      h[3] = "'%\u0005P\u0019\u0007R\u0005\u000e_\bH3\u000b\u0005T\f\u0012G";
      h[4] = double.class;
      i[4] = "java/lang/Double";
      h[5] = "P}.[#%[r?\u0014D%Vy?[a\bH{-Wh'NY Yh9Nu7T";
      h[6] = "/\u0007\u0010cwKZ'\u001blf\u0004;)\u0010gb^O";
      h[7] = "\u001cz\u001d\u001d\u007f\u000biZ\u0016\u0012nD\bT\u001d\u0019j\u001e|";
      h[8] = "\b+";
      h[9] = void.class;
      i[9] = "java/lang/Void";
      h[10] = "aE\u000e\u000f\u000e2jJ\u001f@o<aA\u001b\u001a";
      h[11] = "\u001e,O\u000fW#T+Ld`O\u0012=N^L7O.\u0003\u0006&uR)N\u0000IuR1\td";
      h[12] = "B2\u0004:Sw\b5\u0007QO\u001bJ5U;\u001e+\t2Ci\"!\u000e7\u00055M!\u000e/BQ";
      h[13] = "x^$|t\u00062Y'\u0017wjtO%-o\u0012)\\hu\u0005P4[%sjP4Cb\u0017";
      h[14] = "MFh5BW\u0007Ak^k;EA94\u000f\u000b\u0006F/f3\u0001\u0001Ci:\\\u0001\u0001[.^";
      h[15] = "o&I^\u0014u%!J5:\u0019c7H\u000f\u000fa>$\u0005We '7\u001d\tUc !O5";
      h[16] = "\u0012\f'Uh5X\u000b$>bY\u001a\u000bvT%iY\f`\u0006\u0019c^\t&Zvc^\u0011a>";
      h[17] = "\ft\u00059\u0015SFs\u0006R\u0014?\u0000e\u0004h\u000eG]vI0d\u0005@q\u00046\u000b\u0005@iCR";
      h[18] = "7Jp\u0002\r#}Msi\u0015O=Qu\u0013@.\u007fFq\u0015|tc\u000f4U\u001d6t\u000b2i";
      h[19] = "\u001cMfaQ\u0004VJe\nmh\u0017N#5D\u0007\u0017N;r RPHgnORPP \n\u001a\u0015V\f<e\u001a\u0015NKX0]\u0013\u0012W70]\u000bU3en\u001aW_M&h\u0011\f-\n!eJT\u001dI&s\u0018h\u0013XcdZ\u0004\u0015Q`w ";
      h[20] = "njnh\u001e\r$mm\u0003\u0006afm?iSQ%j);o[\"oog\u0000[\"w(\u0003";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, CPp.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(740471477657985L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(740471477657985L, 0L);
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
            var23 = b(740471477657985L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 193 && var8 != 'o' && var8 != 'c') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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
         throw new RuntimeException("a/CPp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
