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

public enum cF {
   X,
   y,
   U,
   b,
   n,
   Y,
   H,
   s,
   B,
   c,
   K,
   i,
   O,
   m,
   E,
   r,
   M,
   R,
   F,
   q,
   Q,
   h,
   N,
   f,
   w,
   x,
   D;

   private static final long a = odd.v(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map g;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 139698391200764L;
      long var22 = var20 ^ 116298234725332L;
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
      String var16 = "PÁÿgP\u0016\u0007\u001e\bé,£µ¬\u001aL@\bÃ7\u0094\u0014§qÝú\bÝ(¹ìh3v\u0012\b\u0002V\u001e6þ®ä\u008d\b£a¨óÍ\u0096ÕÒ\u0010\u0099\u008d\u0018Ðà\u0015\u009cæÉèOxá\u0010·ñ\b£\u0011}\u0001ïüI\u0096\u0010MÖÉ\u007f\u001dN[\u000f8\u0015ý÷Ã\fó\u009b\b\u0010LÒÃ\u0090µvî\u0010ù6\u001a\u0093¶C]Sµ\n\u001f\\ò\u0002Ï\u001b\u0018MÖÉ\u007f\u001dN[\u000fv\u0081Ê§hgZ]@Ø{-\u0019\u001cÕ¢\b;@4ßÍ0\u0005·\bt\u001aÊr^}\u0095ã\u0010¼\u0015E¢\u0007\u008c\u0084äÂS³|#Ù<\u0086\bi@\u001c;Ùs\u008b\u0096\u0010.eÓ°Ü\u0098f7L)Bé\u001fà\u009cØ\u0018MÖÉ\u007f\u001dN[\u000f\u0085%`º\u0097ð\u008cË\u0092\u0098\u001fªµ\u0018±Y\bPu»úò\\1e\b=\u0096\u0003\u0007\u009cPúµ\b¡\u0018z0Ö\u0018)d\bIç\u0095¹\t²¿®\u0010T¿¹UT¥\u0004\u009eCXT;ûÿaä\u0010ÿP¢ËÄ\u001aª\u0085H_\fÖgöû\u0081\u001076\u0089\f\u009d\u0015J\u008a|\u0083\\)íõ}E";
      int var18 = "PÁÿgP\u0016\u0007\u001e\bé,£µ¬\u001aL@\bÃ7\u0094\u0014§qÝú\bÝ(¹ìh3v\u0012\b\u0002V\u001e6þ®ä\u008d\b£a¨óÍ\u0096ÕÒ\u0010\u0099\u008d\u0018Ðà\u0015\u009cæÉèOxá\u0010·ñ\b£\u0011}\u0001ïüI\u0096\u0010MÖÉ\u007f\u001dN[\u000f8\u0015ý÷Ã\fó\u009b\b\u0010LÒÃ\u0090µvî\u0010ù6\u001a\u0093¶C]Sµ\n\u001f\\ò\u0002Ï\u001b\u0018MÖÉ\u007f\u001dN[\u000fv\u0081Ê§hgZ]@Ø{-\u0019\u001cÕ¢\b;@4ßÍ0\u0005·\bt\u001aÊr^}\u0095ã\u0010¼\u0015E¢\u0007\u008c\u0084äÂS³|#Ù<\u0086\bi@\u001c;Ùs\u008b\u0096\u0010.eÓ°Ü\u0098f7L)Bé\u001fà\u009cØ\u0018MÖÉ\u007f\u001dN[\u000f\u0085%`º\u0097ð\u008cË\u0092\u0098\u001fªµ\u0018±Y\bPu»úò\\1e\b=\u0096\u0003\u0007\u009cPúµ\b¡\u0018z0Ö\u0018)d\bIç\u0095¹\t²¿®\u0010T¿¹UT¥\u0004\u009eCXT;ûÿaä\u0010ÿP¢ËÄ\u001aª\u0085H_\fÖgöû\u0081\u001076\u0089\f\u009d\u0015J\u008a|\u0083\\)íõ}E"
         .length();
      char var15 = '\b';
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
                     g = new HashMap(13);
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
                     String var4 = "ºñ$}2ÉøÖ»!\u0001õu«\u00ad\u0003\u009b.9VLPÛVÑ?\u009bN\u0081/©Eù$ÕÄ¦gª\u008d\u0092Ñý\u001bòÞÅàúx\u008cèÞYå\t6\u0095¾\u00988ën*oK.¢fÑÜù\u0093÷\u0086\u0086«¨=êõ&\bd¸?îÊ\u0019\u001e¸¥Xy\u0014\u0013Ø{Ù\u0080EX\u0087\u000f±úÝ8\u0098\u0007[\u0096\r\u00800\u0086ì\u008e©)Üsa|\u00ad0Tàö¦Wó5ù¾¢±a\u0087ìÞ\u009a/¤÷oÿíØú©)^ÝÆp!¢6æ";
                     int var5 = "ºñ$}2ÉøÖ»!\u0001õu«\u00ad\u0003\u009b.9VLPÛVÑ?\u009bN\u0081/©Eù$ÕÄ¦gª\u008d\u0092Ñý\u001bòÞÅàúx\u008cèÞYå\t6\u0095¾\u00988ën*oK.¢fÑÜù\u0093÷\u0086\u0086«¨=êõ&\bd¸?îÊ\u0019\u001e¸¥Xy\u0014\u0013Ø{Ù\u0080EX\u0087\u000f±úÝ8\u0098\u0007[\u0096\r\u00800\u0086ì\u008e©)Üsa|\u00ad0Tàö¦Wó5ù¾¢±a\u0087ìÞ\u009a/¤÷oÿíØú©)^ÝÆp!¢6æ"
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
                                    d = var6;
                                    e = new ConcurrentHashMap();
                                    X = new cF();
                                    y = new cF();
                                    U = new cF();
                                    b = new cF();
                                    n = new cF();
                                    Y = new cF();
                                    H = new cF();
                                    s = new cF();
                                    B = new cF();
                                    c = new cF();
                                    K = new cF();
                                    i = new cF();
                                    O = new cF();
                                    m = new cF();
                                    E = new cF();
                                    r = new cF();
                                    M = new cF();
                                    R = new cF();
                                    F = new cF();
                                    q = new cF();
                                    Q = new cF();
                                    h = new cF();
                                    N = new cF();
                                    f = new cF();
                                    w = new cF();
                                    x = new cF();
                                    D = new cF();
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "V¯c5ô÷¾\u001b\bÆì¥r ³Ø";
                                 var5 = "V¯c5ô÷¾\u001b\bÆì¥r ³Ø".length();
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

                  var16 = "\u009bç[o®\u0080â\u0017,9\u0000\u009a°÷k¡\bñ`®I¯^x!";
                  var18 = "\u009bç[o®\u0080â\u0017,9\u0000\u009a°÷k¡\bñ`®I¯^x!".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 650;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = d[var3];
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
         throw new RuntimeException("a/cF", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/cF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
