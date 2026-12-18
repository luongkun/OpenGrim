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

public enum CT {
   W,
   H,
   n,
   c,
   F,
   P,
   u,
   m,
   q,
   s,
   v,
   T,
   z,
   o,
   i,
   V,
   A,
   j,
   g,
   p,
   L;

   private static final long a = odd.Tb(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final Object[] f = new Object[7];
   private static final String[] h = new String[7];

   public boolean m() {
      long var1 = a ^ 72237283380671L;
      int[] var3 = b<"s">(-6528522809725365300L, var1);

      try {
         int var10000 = this.ordinal();
         if (var3 != null) {
            return (boolean)var10000;
         }

         switch (var10000) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
               return true;
         }
      } catch (Pl var4) {
         throw b<"s">(var4, -6528254687874037780L, var1);
      }

      return false;
   }

   public boolean l() {
      long var1 = a ^ 87426932176914L;
      int[] var3 = b<"s">(5821757013879236193L, var1);

      try {
         int var10000 = this.ordinal();
         if (var3 != null) {
            return (boolean)var10000;
         }

         switch (var10000) {
            case 2:
            case 5:
            case 9:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
               return true;
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            case 10:
         }
      } catch (Pl var4) {
         throw b<"s">(var4, 5822016064671494721L, var1);
      }

      return false;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 16720898115308L;
      long var22 = var20 ^ 132020948212108L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[21];
      int var17 = 0;
      String var16 = "\u0017ëÎ¯1'Ó¬4G58$\u000fýA\b²Ì\u0018a\u0081:PÈ\bcò\u0092$\u0089\u0085[È\u0010T|¥9Äk\u0002Sµ\u009dþ\u001c\u0090\u000e&]\u0010£\u0094\u0095Øâ 5*@ó2+\u0013u\r0\u0010>\u0003êO¯ªh\bnJÖí¹t\u0087 \u0010¨ºûT5p£(½CjßU¶»P\b¥P\u000eÙÎ;\u008ee\u0010B«\u0086{\u0094\fí¥×\\/\u001e\u009bBÂ²\u0010A\u0080D+2\\\u0016û\u001aè2\u0090<±î\u008f\b\u008b#\u0017·î\ru\u0085\u0010c!æÃM¹W¡\u0098ÄÍ\u0096À\bx)\b½´\u009aäà\u00adh\u0018\b\u0097\u0094^oâjÜ\u009b\u0010ÄÒjÐJx\u0090ÒË\u0002vÚ¹ùC\u0085\b½\u0089Á\u0018Ï\u0085|g\u0018c!æÃM¹W¡z\u001aj\f9ÿoH\u009d¬\u007f\u008cý\u001c\u0004I\bJ\u0095lT`÷ù\u001a\u0010=Ñ±\r\u0084§wLcË&Í¤ßóñ";
      int var18 = "\u0017ëÎ¯1'Ó¬4G58$\u000fýA\b²Ì\u0018a\u0081:PÈ\bcò\u0092$\u0089\u0085[È\u0010T|¥9Äk\u0002Sµ\u009dþ\u001c\u0090\u000e&]\u0010£\u0094\u0095Øâ 5*@ó2+\u0013u\r0\u0010>\u0003êO¯ªh\bnJÖí¹t\u0087 \u0010¨ºûT5p£(½CjßU¶»P\b¥P\u000eÙÎ;\u008ee\u0010B«\u0086{\u0094\fí¥×\\/\u001e\u009bBÂ²\u0010A\u0080D+2\\\u0016û\u001aè2\u0090<±î\u008f\b\u008b#\u0017·î\ru\u0085\u0010c!æÃM¹W¡\u0098ÄÍ\u0096À\bx)\b½´\u009aäà\u00adh\u0018\b\u0097\u0094^oâjÜ\u009b\u0010ÄÒjÐJx\u0090ÒË\u0002vÚ¹ùC\u0085\b½\u0089Á\u0018Ï\u0085|g\u0018c!æÃM¹W¡z\u001aj\f9ÿoH\u009d¬\u007f\u008cý\u001c\u0004I\bJ\u0095lT`÷ù\u001a\u0010=Ñ±\r\u0084§wLcË&Í¤ßóñ"
         .length();
      char var15 = 16;
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var16.substring(++var26, var26 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var38;
                  if ((var26 += var15) >= var18) {
                     e = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[16];
                     int var3 = 0;
                     String var4 = "\u001f&l\u0006`\u0080Ñ\u008c\u001e\u0087\u0085p7{f\u0094\u0081ÍÓx6\u000b\u0089§\u0010\u0099gÕ#Ú6\u0016\u001c&¬Ò¡·dî]`\u0004yæh_Ù¨Çx\u0004$*\u009a§³¾D:Þ\u008d\u007fÈçQÀÁ¬5©\u000bº:Á£L±ÐQ\u0082ôÂ^¼!{¤ûêdy<èñP!\u001a¾Q\u0001\u000eD:ksÜÅê\u0086îÝ";
                     int var5 = "\u001f&l\u0006`\u0080Ñ\u008c\u001e\u0087\u0085p7{f\u0094\u0081ÍÓx6\u000b\u0089§\u0010\u0099gÕ#Ú6\u0016\u001c&¬Ò¡·dî]`\u0004yæh_Ù¨Çx\u0004$*\u009a§³¾D:Þ\u008d\u007fÈçQÀÁ¬5©\u000bº:Á£L±ÐQ\u0082ôÂ^¼!{¤ûêdy<èñP!\u001a¾Q\u0001\u000eD:ksÜÅê\u0086îÝ"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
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
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    b = var6;
                                    d = new ConcurrentHashMap();
                                    W = new CT();
                                    H = new CT();
                                    n = new CT();
                                    c = new CT();
                                    F = new CT();
                                    P = new CT();
                                    u = new CT();
                                    m = new CT();
                                    q = new CT();
                                    s = new CT();
                                    v = new CT();
                                    T = new CT();
                                    z = new CT();
                                    o = new CT();
                                    i = new CT();
                                    V = new CT();
                                    A = new CT();
                                    j = new CT();
                                    g = new CT();
                                    p = new CT();
                                    L = new CT();
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Ù'\u008a\u007fî¡ú\u008e\u0084;(Ñ¦CÚ§";
                                 var5 = "Ù'\u008a\u007fî¡ú\u008e\u0084;(Ñ¦CÚ§".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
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

                  var15 = var16.charAt(var26);
                  break;
               default:
                  var11[var17++] = var38;
                  if ((var26 += var15) < var18) {
                     var15 = var16.charAt(var26);
                     continue label54;
                  }

                  var16 = "¤î[i\u00880Dvøb7!ª]w\fï?R\u0095Zr\f\u0092\u0010\u0083®XµöÜ´ÆP¿\n.ðÉ\u0088\u007f";
                  var18 = "¤î[i\u00880Dvøb7!ª]w\fï?R\u0095Zr\f\u0092\u0010\u0083®XµöÜ´ÆP¿\n.ðÉ\u0088\u007f".length();
                  var15 = 24;
                  var26 = -1;
            }

            var27 = var16.substring(++var26, var26 + var15);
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17637;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CT", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/CT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 36;
         case 1 -> 34;
         case 2 -> 56;
         case 3 -> 60;
         case 4 -> 62;
         case 5 -> 42;
         case 6 -> 45;
         case 7 -> 29;
         case 8 -> 22;
         case 9 -> 23;
         case 10 -> 47;
         case 11 -> 55;
         case 12 -> 8;
         case 13 -> 49;
         case 14 -> 31;
         case 15 -> 13;
         case 16 -> 14;
         case 17 -> 10;
         case 18 -> 32;
         case 19 -> 0;
         case 20 -> 59;
         case 21 -> 7;
         case 22 -> 5;
         case 23 -> 1;
         case 24 -> 54;
         case 25 -> 21;
         case 26 -> 27;
         case 27 -> 46;
         case 28 -> 11;
         case 29 -> 43;
         case 30 -> 63;
         case 31 -> 24;
         case 32 -> 4;
         case 33 -> 52;
         case 34 -> 48;
         case 35 -> 18;
         case 36 -> 37;
         case 37 -> 2;
         case 38 -> 41;
         case 39 -> 39;
         case 40 -> 15;
         case 41 -> 57;
         case 42 -> 61;
         case 43 -> 38;
         case 44 -> 58;
         case 45 -> 40;
         case 46 -> 20;
         case 47 -> 19;
         case 48 -> 17;
         case 49 -> 30;
         case 50 -> 53;
         case 51 -> 6;
         case 52 -> 44;
         case 53 -> 33;
         case 54 -> 3;
         case 55 -> 16;
         case 56 -> 28;
         case 57 -> 51;
         case 58 -> 50;
         case 59 -> 12;
         case 60 -> 26;
         case 61 -> 9;
         case 62 -> 35;
         default -> 25;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "%\n'E";
      f[1] = "b^F=";
      f[2] = "I\u001d!j";
      f[3] = "mN";
      f[4] = "H\u000b[1j\u0011C\u0004J~\u000b\u001fH\u000fN$";
      f[5] = "\u0017\u0002U\u0002\u0004F\u0016NP\u001ddH.HD\u001f\u0018K_BB\u0005U\"";
      f[6] = "dX! \u0001\u0010}\f?\u0010WtxT&z\u000fExMz\u0010E\u0014f^r!E\r:4";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, CT.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(328245486549420L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(328245486549420L, 0L);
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
            var23 = b(328245486549420L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 238 && var8 != '$' && var8 != 204) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 's') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("a/CT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
