package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum QA {
   k,
   p,
   J,
   o,
   h,
   L,
   U,
   F,
   T,
   b;

   private static final long a = odd.lb(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 31695399310712L;
      long var22 = (var20 ^ 36934507492945L) >>> 16;
      int var24 = (int)((var20 ^ 36934507492945L) << 48 >>> 48);
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[10];
      int var17 = 0;
      String var16 = "«î\u0003¼\u001e2·i\u0010\u0019 \u0088³É÷\u0006 Ù\u0098$é×\u0018¬Ò\u0010\bw\u0097T|Â\u000eÆ3K@Í;rî.\u0010À\u0085cÞ¨%\u0017ûE\u0006\u009b\u008cÛm\u009d\u0086\u0010Ááú>Mï×k\u0080y\"\u009d\u0004\u0089Õ\u0092\b\u0015²Å~º\u0095\u0093µ\u0010·Á½,ì^\u001aQjº§Ê5n\u0087ó\u0010·d\u0081\u0099&\u001ag\u0081ñèüMñ×ø,";
      int var18 = "«î\u0003¼\u001e2·i\u0010\u0019 \u0088³É÷\u0006 Ù\u0098$é×\u0018¬Ò\u0010\bw\u0097T|Â\u000eÆ3K@Í;rî.\u0010À\u0085cÞ¨%\u0017ûE\u0006\u009b\u008cÛm\u009d\u0086\u0010Ááú>Mï×k\u0080y\"\u009d\u0004\u0089Õ\u0092\b\u0015²Å~º\u0095\u0093µ\u0010·Á½,ì^\u001aQjº§Ê5n\u0087ó\u0010·d\u0081\u0099&\u001ag\u0081ñèüMñ×ø,"
         .length();
      char var15 = '\b';
      int var27 = -1;

      label54:
      while (true) {
         String var28 = var16.substring(++var27, var27 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var28.getBytes("ISO-8859-1"));
            String var39 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var39;
                  if ((var27 += var15) >= var18) {
                     f = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "sº\u0090Ïa\f\u008aÊb\n?\u000bõ#\u0012k\u0093Ì¸nÖÞìy";
                     int var5 = "sº\u0090Ïa\f\u008aÊb\n?\u000bõ#\u0012k\u0093Ì¸nÖÞìy".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var31 = var6;
                        var10001 = var3++;
                        long var43 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var46 = -1;

                        while (true) {
                           long var8 = var43;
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
                           long var49 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var46) {
                              case 0:
                                 var31[var10001] = var49;
                                 if (var2 >= var5) {
                                    c = var6;
                                    d = new ConcurrentHashMap();
                                    k = new QA();
                                    p = new QA();
                                    J = new QA();
                                    o = new QA();
                                    h = new QA();
                                    L = new QA();
                                    U = new QA();
                                    F = new QA();
                                    T = new QA();
                                    b = new QA();
                                    Object[] var48 = new Object[]{null, Integer.valueOf((char)var24)};
                                    var48[0] = var22;
                                    return;
                                 }
                                 break;
                              default:
                                 var31[var10001] = var49;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ú)À±ÒU\u008d/÷\u0083®¸îâV®";
                                 var5 = "ú)À±ÒU\u008d/÷\u0083®¸îâV®".length();
                                 var2 = 0;
                           }

                           byte var37 = var2;
                           var2 += 8;
                           var7 = var4.substring(var37, var2).getBytes("ISO-8859-1");
                           var31 = var6;
                           var10001 = var3++;
                           var43 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var46 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var27);
                  break;
               default:
                  var11[var17++] = var39;
                  if ((var27 += var15) < var18) {
                     var15 = var16.charAt(var27);
                     continue label54;
                  }

                  var16 = "\u0088bXzÞ®»\"\u0010\u00044LO\u0005ûÊæ\u001cpÉ2Ë¦òD";
                  var18 = "\u0088bXzÞ®»\"\u0010\u00044LO\u0005ûÊæ\u001cpÉ2Ë¦òD".length();
                  var15 = '\b';
                  var27 = -1;
            }

            var28 = var16.substring(++var27, var27 + var15);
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4036;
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/QA", var15);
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
         throw new RuntimeException("a/QA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
