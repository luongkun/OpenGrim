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

public enum Ie {
   B,
   b,
   Q,
   o,
   u,
   j,
   s,
   V,
   m,
   e,
   l,
   Z,
   I,
   g,
   x,
   J,
   C,
   N,
   K,
   d,
   W,
   z,
   Y,
   L,
   G,
   H,
   y;

   private static final long a = odd.JO(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap f;
   private static final Map h;
   private static final Object[] i = new Object[5];
   private static final String[] k = new String[5];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 70666382457028L;
      long var22 = var20 ^ 138269934835818L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[27];
      int var17 = 0;
      String var16 = "jº\u0003«¿V;\u0093{\u008f\u009c+ÓÈ\\\u0087\u0010ÂXoÚpípö8pa\u009bN\u0084\u0083h\u0018~\u001f\u0007´\u00861\u001b*\nÞî\u000e±ð\u001dvø\u009cºÄð0\u0011Ê\u0010/)\u008dì)H|â+ö\u0093Ì¢Yyx\u0010*ÄHÐ.oò4`\u000bÒêÞæ9}\u0010UÒ\t=Æ\u008cåIÌËRùl7cO\u0010\u009eú*2Co¸3ÜóEã|'S\u008c\u0010\u0015\u0005\u0004þÜÅd\u0004OZûÿ\u0083\u0086;Á\u0018§|Ñ|.{2¶M¿X\u0098kD@\u0083QÜ$ý\u00817\u0019\u0097\u0018\u0003æþ§Ð~®êL)\u008eL{Þ\u0080\u0018W¶Ð\u008d\u0086\u0001\u0080b\bÃÖ\ny\u0016óRÕ\bzvËÆ£´÷\u008a\b_úNÕ\tEÖ\u0083\u0010EÙCÆ\u0097Æ0dáô\u008a\u000b\u0091t÷?\u0010\u009e$<\u009am½(:ØËù\u00ad3Ô\u007fñ\b¾4\u0096\u0018êWE\u0081\b;ò«pµ\"UÔ\u0010Ò1Þ\u0095Å'òùÔ}\u008e¹ßt¼~\u0018ÑÄ¤Ëô~#Ñ\tÓ[\u00ad«\u001eõV½©;úÓþÎR\u0010[WQ&reÉ%ï\\'ML\u0080·Ü\bM\u0010Ë\\n+\u0080ù\u0018(*½\u0010ØPfa\u0084\bI©Ê\n?T\u0090¨¸Q^ès\b\u0018\u0098äî\u0085cZKQló\u0097\u0084i®®Ý\u001dç¤M\u0092¹m!\bÀÕ\u0012x©s\u008dÊ\u0018\u0003\u0099\u0014)ev\u0018ìä3'\u000e¹!2I\u008bf3Lç\u000f\u009cê";
      int var18 = "jº\u0003«¿V;\u0093{\u008f\u009c+ÓÈ\\\u0087\u0010ÂXoÚpípö8pa\u009bN\u0084\u0083h\u0018~\u001f\u0007´\u00861\u001b*\nÞî\u000e±ð\u001dvø\u009cºÄð0\u0011Ê\u0010/)\u008dì)H|â+ö\u0093Ì¢Yyx\u0010*ÄHÐ.oò4`\u000bÒêÞæ9}\u0010UÒ\t=Æ\u008cåIÌËRùl7cO\u0010\u009eú*2Co¸3ÜóEã|'S\u008c\u0010\u0015\u0005\u0004þÜÅd\u0004OZûÿ\u0083\u0086;Á\u0018§|Ñ|.{2¶M¿X\u0098kD@\u0083QÜ$ý\u00817\u0019\u0097\u0018\u0003æþ§Ð~®êL)\u008eL{Þ\u0080\u0018W¶Ð\u008d\u0086\u0001\u0080b\bÃÖ\ny\u0016óRÕ\bzvËÆ£´÷\u008a\b_úNÕ\tEÖ\u0083\u0010EÙCÆ\u0097Æ0dáô\u008a\u000b\u0091t÷?\u0010\u009e$<\u009am½(:ØËù\u00ad3Ô\u007fñ\b¾4\u0096\u0018êWE\u0081\b;ò«pµ\"UÔ\u0010Ò1Þ\u0095Å'òùÔ}\u008e¹ßt¼~\u0018ÑÄ¤Ëô~#Ñ\tÓ[\u00ad«\u001eõV½©;úÓþÎR\u0010[WQ&reÉ%ï\\'ML\u0080·Ü\bM\u0010Ë\\n+\u0080ù\u0018(*½\u0010ØPfa\u0084\bI©Ê\n?T\u0090¨¸Q^ès\b\u0018\u0098äî\u0085cZKQló\u0097\u0084i®®Ý\u001dç¤M\u0092¹m!\bÀÕ\u0012x©s\u008dÊ\u0018\u0003\u0099\u0014)ev\u0018ìä3'\u000e¹!2I\u008bf3Lç\u000f\u009cê"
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
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[22];
                     int var3 = 0;
                     String var4 = " \u0007¤\u0004\b:=«\u0099\r_ÙìÅ\u0018JÎ.x*\tX;\u0014tÓoA\u009dÜø\u009ap]q#\u009b\u0007QÉgø$ÀöèÖÌÌÀ\u0000\u0000¿±õß¸& }ÀùÏ>i5õ\u0082zã®Ó{}E¢£6È!|\u001cázª7\u0096Gx\u001d¹r\u001cýó\u0001°\u0011bzp\u009eì\u008e&§¬öíÛ×É,è\u008b0\u0003¡\u0000_ìXóü\u0093ñ\u009d=åªA\u008dA½\n\f\u000eW 2\nãÏøµ\u00ad\\±dV\u0013Z»¬Á\u00ad\u0081#ì\u0016";
                     int var5 = " \u0007¤\u0004\b:=«\u0099\r_ÙìÅ\u0018JÎ.x*\tX;\u0014tÓoA\u009dÜø\u009ap]q#\u009b\u0007QÉgø$ÀöèÖÌÌÀ\u0000\u0000¿±õß¸& }ÀùÏ>i5õ\u0082zã®Ó{}E¢£6È!|\u001cázª7\u0096Gx\u001d¹r\u001cýó\u0001°\u0011bzp\u009eì\u008e&§¬öíÛ×É,è\u008b0\u0003¡\u0000_ìXóü\u0093ñ\u009d=åªA\u008dA½\n\f\u000eW 2\nãÏøµ\u00ad\\±dV\u0013Z»¬Á\u00ad\u0081#ì\u0016"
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
                                    c = var6;
                                    f = new ConcurrentHashMap();
                                    B = new Ie();
                                    b = new Ie();
                                    Q = new Ie();
                                    o = new Ie();
                                    u = new Ie();
                                    j = new Ie();
                                    s = new Ie();
                                    V = new Ie();
                                    m = new Ie();
                                    e = new Ie();
                                    l = new Ie();
                                    Z = new Ie();
                                    I = new Ie();
                                    g = new Ie();
                                    x = new Ie();
                                    J = new Ie();
                                    C = new Ie();
                                    N = new Ie();
                                    K = new Ie();
                                    d = new Ie();
                                    W = new Ie();
                                    z = new Ie();
                                    Y = new Ie();
                                    L = new Ie();
                                    G = new Ie();
                                    H = new Ie();
                                    y = new Ie();
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "µÄºÞÈ\f.\u008dÕM\u0000?\u0010\u0092ì¡";
                                 var5 = "µÄºÞÈ\f.\u008dÕM\u0000?\u0010\u0092ì¡".length();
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

                  var16 = "ù»\u001dc·oÑ\u007fË{k\u0014Á\u0002RÜ *¾ØÄ\"q%¶Ï\\\u0005!4õæ\u009e©8Gg=fS·?TIÑ=?\":";
                  var18 = "ù»\u001dc·oÑ\u007fË{k\u0014Á\u0002RÜ *¾ØÄ\"q%¶Ï\\\u0005!4õæ\u009e©8Gg=fS·?TIÑ=?\":".length();
                  var15 = 16;
                  var26 = -1;
            }

            var27 = var16.substring(++var26, var26 + var15);
            var10001 = 0;
         }
      }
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28546;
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
      long var5 = c[var3];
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
         throw new RuntimeException("a/Ie", var15);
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
         throw new RuntimeException("a/Ie" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 27;
         case 1 -> 8;
         case 2 -> 34;
         case 3 -> 20;
         case 4 -> 6;
         case 5 -> 26;
         case 6 -> 62;
         case 7 -> 21;
         case 8 -> 42;
         case 9 -> 0;
         case 10 -> 16;
         case 11 -> 31;
         case 12 -> 7;
         case 13 -> 14;
         case 14 -> 58;
         case 15 -> 10;
         case 16 -> 4;
         case 17 -> 52;
         case 18 -> 11;
         case 19 -> 47;
         case 20 -> 38;
         case 21 -> 60;
         case 22 -> 1;
         case 23 -> 39;
         case 24 -> 55;
         case 25 -> 54;
         case 26 -> 59;
         case 27 -> 12;
         case 28 -> 24;
         case 29 -> 29;
         case 30 -> 57;
         case 31 -> 43;
         case 32 -> 44;
         case 33 -> 45;
         case 34 -> 41;
         case 35 -> 50;
         case 36 -> 53;
         case 37 -> 32;
         case 38 -> 5;
         case 39 -> 15;
         case 40 -> 2;
         case 41 -> 17;
         case 42 -> 46;
         case 43 -> 22;
         case 44 -> 19;
         case 45 -> 13;
         case 46 -> 36;
         case 47 -> 35;
         case 48 -> 56;
         case 49 -> 37;
         case 50 -> 3;
         case 51 -> 48;
         case 52 -> 25;
         case 53 -> 63;
         case 54 -> 40;
         case 55 -> 28;
         case 56 -> 49;
         case 57 -> 61;
         case 58 -> 51;
         case 59 -> 18;
         case 60 -> 23;
         case 61 -> 9;
         case 62 -> 30;
         default -> 33;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "N/v\u001e";
      i[1] = "R*vF$\n'\n}I5EF\u0004vB1\u001f2";
      i[2] = "fb\u0015@\bz\u0006";
      i[3] = "\u007fz\u001c,imtu\rc\bc\u007f~\t9";
      i[4] = "\u0000\u0011L`q5T\u001bN\u0012+\u000eTHX.11\u0015\u001eUoM7\b\tPu<bP\tN\u0012";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, Ie.class.getClassLoader());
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

      String var6 = k[var4];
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
            var12 = b(265408044674840L, 0L);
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

      String var6 = k[var4];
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
            var23 = b(265408044674840L, 0L);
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
            var23 = b(265408044674840L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 229 && var8 != 'D' && var8 != 219 && var8 != 200) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("a/Ie" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
