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
import org.jspecify.annotations.Nullable;

public enum c1 {
   n,
   V,
   o,
   h,
   j,
   p,
   Z,
   r,
   E,
   m,
   f,
   x,
   W,
   K,
   G,
   H,
   O,
   z,
   v,
   L,
   b,
   X,
   C,
   q,
   M,
   R,
   T;

   private final String c;
   private static final long a = odd.YY(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map g;
   private static final Object[] i = new Object[9];
   private static final String[] k = new String[9];

   c1(String var3) {
      this.c = var3;
   }

   public static @Nullable c1 S(String var0) {
      long var1 = a ^ 5140557133087L;

      for (c1 var6 : b<"E">(-5223522106057201741L, var1)) {
         try {
            if (var6.c.equals(var0)) {
               return var6;
            }
         } catch (Pl var7) {
            throw b<"E">(var7, -5223705728049112755L, var1);
         }
      }

      return null;
   }

   public String t() {
      return this.c;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 45856205149776L;
      long var22 = var20 ^ 9480249740063L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[54];
      int var17 = 0;
      String var16 = "²\u0017\u001d2\u0098Ò\u001eÒ«\u0003\u0083\u0098¨y\u0095Ù\u0010*GQD¨Ù¶X½\u009c]Ó¢¤Íe\u0010zª\u0012]\u0018)±J\u009cÃï%g¿¦á\bj¢*±Räó^\u0010u¯'\u0004².ÂO\u00adLÆÝÀhòþ\bç@*\u0002JP¢]\u00184\u0084i\u008bºé_HøiQmµ·^aZ\u0011+o\u0013\u009alU\b\u008f\u0083¸e¦['+\u0018`O\u0010I\u0089ù\bgàkÔ\u0011nÊÚ&Ê÷56;\u009eø«\b½\u000b)Zr\u0004ë\\\bP\"\u009dá¡\u0004=V\b\u0012\u0086S\u0004\fÑ\u0019Ç\u0010#sO\u009e\u0000n.iµ¶æ\u0017|6[X\bÓ;ä£àÐZ\u007f\u0010ÓºãµHßñ)À²\u0000èmw(\u0016\b\u0094É¦ÝÒÀw|\b¦¥û:¹Íuâ\u0010\u0088¹\u0089\u009d\nò\u0003â\u0088Ð.ÿ\u0007[/U\u0010\u0004K\ráÄê\u009egûÍù&\u008b\u009c\\ã\b\u008bÒÕ\u0013f3\u0097O\bÞ[½\u0019óUQÇ\bs¾\u0003ÂmèÊc\u0010u¯'\u0004².ÂOú\u0007¡ÄCm\u009bq\b8òê\u0003¤\tJè\u0010Q\u0097xHq\u00972Wé\u0084U\u001abiv$\bCe8g\u00822ù¼\b\u0017 \u0015«ä{}\u0018\b\u0093§*e«ÀYÞ\b\u0003Ã\u008d4`æ\u0097Õ\b¾@{jßê\u0000÷\u00104\u0084i\u008bºé_H`4\u009e-$x\u0012\u008e\bÒ\u008eWÄ4§uý\b\u00adÿáy{e\u0099(\bô¼\fPK«\u0002\r\u0010óbÛw¨G\u0001\u0017\u0004í}\u0080\u00ad\u0092MI\b2ãR%ÒÊ¾b\b\u0080A¿1\u001b!\u0010Ô\bóL\t*\u0084\u009aGt\u0010\u008dKîÂQâµ<\u0011Ab\\}tí\t\bd\u0087ëÑ êL\u0017\u0010\u0080z\u0010÷\u008d\u0091:\u0091\u009f¶\u0097\u0015¯ñºÈ\b:\u001bÜ%\\7)¼\u0010\u008eXÍ\"\u0018ï\u0080 O£-N^\f´6\u0010\u007f\u0081¸\u0001LsÞ0´\u008bwí,È\u0089\u0087\u0010ì\u0012\u0099\u0081\u007fÿ6ÕOsý ÙZ\u0094Û\u0010©\u008a¸M\u0089+aÔûI\u0094%T¼\u009dÅ\b1ÔÃÐþ4´Í\u0010ì\u0007*\u0018H\u001eÒ½h$3kM \u0089Ã\b\b=°W#´4g\u0010eá\u009c{\u008a(\u0000\u0089\u0006tM\u009aÃÔ£\t\u0010Q\u0097xHq\u00972W¨GÞÌX\u009b_¿\u0010É\u0010xw\u0093%¯ûEÃªÃÏSá\u008a";
      int var18 = "²\u0017\u001d2\u0098Ò\u001eÒ«\u0003\u0083\u0098¨y\u0095Ù\u0010*GQD¨Ù¶X½\u009c]Ó¢¤Íe\u0010zª\u0012]\u0018)±J\u009cÃï%g¿¦á\bj¢*±Räó^\u0010u¯'\u0004².ÂO\u00adLÆÝÀhòþ\bç@*\u0002JP¢]\u00184\u0084i\u008bºé_HøiQmµ·^aZ\u0011+o\u0013\u009alU\b\u008f\u0083¸e¦['+\u0018`O\u0010I\u0089ù\bgàkÔ\u0011nÊÚ&Ê÷56;\u009eø«\b½\u000b)Zr\u0004ë\\\bP\"\u009dá¡\u0004=V\b\u0012\u0086S\u0004\fÑ\u0019Ç\u0010#sO\u009e\u0000n.iµ¶æ\u0017|6[X\bÓ;ä£àÐZ\u007f\u0010ÓºãµHßñ)À²\u0000èmw(\u0016\b\u0094É¦ÝÒÀw|\b¦¥û:¹Íuâ\u0010\u0088¹\u0089\u009d\nò\u0003â\u0088Ð.ÿ\u0007[/U\u0010\u0004K\ráÄê\u009egûÍù&\u008b\u009c\\ã\b\u008bÒÕ\u0013f3\u0097O\bÞ[½\u0019óUQÇ\bs¾\u0003ÂmèÊc\u0010u¯'\u0004².ÂOú\u0007¡ÄCm\u009bq\b8òê\u0003¤\tJè\u0010Q\u0097xHq\u00972Wé\u0084U\u001abiv$\bCe8g\u00822ù¼\b\u0017 \u0015«ä{}\u0018\b\u0093§*e«ÀYÞ\b\u0003Ã\u008d4`æ\u0097Õ\b¾@{jßê\u0000÷\u00104\u0084i\u008bºé_H`4\u009e-$x\u0012\u008e\bÒ\u008eWÄ4§uý\b\u00adÿáy{e\u0099(\bô¼\fPK«\u0002\r\u0010óbÛw¨G\u0001\u0017\u0004í}\u0080\u00ad\u0092MI\b2ãR%ÒÊ¾b\b\u0080A¿1\u001b!\u0010Ô\bóL\t*\u0084\u009aGt\u0010\u008dKîÂQâµ<\u0011Ab\\}tí\t\bd\u0087ëÑ êL\u0017\u0010\u0080z\u0010÷\u008d\u0091:\u0091\u009f¶\u0097\u0015¯ñºÈ\b:\u001bÜ%\\7)¼\u0010\u008eXÍ\"\u0018ï\u0080 O£-N^\f´6\u0010\u007f\u0081¸\u0001LsÞ0´\u008bwí,È\u0089\u0087\u0010ì\u0012\u0099\u0081\u007fÿ6ÕOsý ÙZ\u0094Û\u0010©\u008a¸M\u0089+aÔûI\u0094%T¼\u009dÅ\b1ÔÃÐþ4´Í\u0010ì\u0007*\u0018H\u001eÒ½h$3kM \u0089Ã\b\b=°W#´4g\u0010eá\u009c{\u008a(\u0000\u0089\u0006tM\u009aÃÔ£\t\u0010Q\u0097xHq\u00972W¨GÞÌX\u009b_¿\u0010É\u0010xw\u0093%¯ûEÃªÃÏSá\u008a"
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
                     String var4 = "\tZh@À£\u001bâé\u0015òÓU½Ã\u009c'\u001eð\u0083I¤zqÉ*«çß«\u009c\u0099\u0084\"]ozt8\u0093\u001d®C^È\u0000T:4ÕÜ\u000eßåP·Ñ\u0083\u000f?¢\u0081º\u0097YÇ\u0094\u0017:\u0017ôÐècì/¤\u0096Fqdg\r¬»\u0000q¯\u008aø¢{¸ôv¡'½ã\u0015\u008cÿù\\u§1¯·ÂeTÅLâïhW\rQ\u008eÉ`ÁeÃG8Ýã\t^ÒP´c*\u007fjK¹7\u0080\né#ÀMGr\b¹á\u0098lN\u0001Tmü";
                     int var5 = "\tZh@À£\u001bâé\u0015òÓU½Ã\u009c'\u001eð\u0083I¤zqÉ*«çß«\u009c\u0099\u0084\"]ozt8\u0093\u001d®C^È\u0000T:4ÕÜ\u000eßåP·Ñ\u0083\u000f?¢\u0081º\u0097YÇ\u0094\u0017:\u0017ôÐècì/¤\u0096Fqdg\r¬»\u0000q¯\u008aø¢{¸ôv¡'½ã\u0015\u008cÿù\\u§1¯·ÂeTÅLâïhW\rQ\u008eÉ`ÁeÃG8Ýã\t^ÒP´c*\u007fjK¹7\u0080\né#ÀMGr\b¹á\u0098lN\u0001Tmü"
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
                                    n = new c1(var11[9]);
                                    V = new c1(var11[27]);
                                    o = new c1(var11[10]);
                                    h = new c1(var11[48]);
                                    j = new c1(var11[14]);
                                    p = new c1(var11[29]);
                                    Z = new c1(var11[44]);
                                    r = new c1(var11[0]);
                                    E = new c1(var11[49]);
                                    m = new c1(var11[30]);
                                    f = new c1(var11[6]);
                                    x = new c1(var11[13]);
                                    W = new c1(var11[53]);
                                    K = new c1(var11[41]);
                                    G = new c1(var11[22]);
                                    H = new c1(var11[4]);
                                    O = new c1(var11[45]);
                                    z = new c1(var11[2]);
                                    v = new c1(var11[25]);
                                    L = new c1(var11[32]);
                                    b = new c1(var11[15]);
                                    X = new c1(var11[46]);
                                    C = new c1(var11[20]);
                                    q = new c1(var11[40]);
                                    M = new c1(var11[19]);
                                    R = new c1(var11[11]);
                                    T = new c1(var11[38]);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0011v¿C2nª\u0000Ð\u007f\u0098\u009d %\u0098¥";
                                 var5 = "\u0011v¿C2nª\u0000Ð\u007f\u0098\u009d %\u0098¥".length();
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

                  var16 = "`O\u0010I\u0089ù\bg\u0097\b\u008f\u008d|U\u0013Z\u0010²¦Räì\u0096°ÒÌ-\u009eJpoÏ¶";
                  var18 = "`O\u0010I\u0089ù\bg\u0097\b\u008f\u008d|U\u0013Z\u0010²¦Räì\u0096°ÒÌ-\u009eJpoÏ¶".length();
                  var15 = 16;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 871;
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
         throw new RuntimeException("a/c1", var15);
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
         throw new RuntimeException("a/c1" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 47;
         case 1 -> 61;
         case 2 -> 21;
         case 3 -> 35;
         case 4 -> 29;
         case 5 -> 0;
         case 6 -> 34;
         case 7 -> 19;
         case 8 -> 55;
         case 9 -> 14;
         case 10 -> 26;
         case 11 -> 13;
         case 12 -> 8;
         case 13 -> 45;
         case 14 -> 48;
         case 15 -> 31;
         case 16 -> 4;
         case 17 -> 16;
         case 18 -> 37;
         case 19 -> 25;
         case 20 -> 32;
         case 21 -> 18;
         case 22 -> 54;
         case 23 -> 10;
         case 24 -> 12;
         case 25 -> 56;
         case 26 -> 9;
         case 27 -> 6;
         case 28 -> 58;
         case 29 -> 43;
         case 30 -> 28;
         case 31 -> 44;
         case 32 -> 62;
         case 33 -> 2;
         case 34 -> 15;
         case 35 -> 63;
         case 36 -> 46;
         case 37 -> 50;
         case 38 -> 36;
         case 39 -> 30;
         case 40 -> 60;
         case 41 -> 22;
         case 42 -> 59;
         case 43 -> 7;
         case 44 -> 5;
         case 45 -> 51;
         case 46 -> 3;
         case 47 -> 57;
         case 48 -> 38;
         case 49 -> 39;
         case 50 -> 52;
         case 51 -> 23;
         case 52 -> 49;
         case 53 -> 40;
         case 54 -> 33;
         case 55 -> 42;
         case 56 -> 17;
         case 57 -> 1;
         case 58 -> 53;
         case 59 -> 11;
         case 60 -> 20;
         case 61 -> 27;
         case 62 -> 24;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "\u000b78*";
      i[1] = "=0~|";
      i[2] = "'11&\u0016\u001cG";
      i[3] = "#4,o0(V\u0014'`!g7\u001a,k%=C";
      i[4] = "OG|!d(/";
      i[5] = "\u0010\u0000[\u0015P\u0015\u001b\u000fJZ1\u001b\u0010\u0004N\u0000";
      i[6] = "W\u0001\u0004jG!U\u0001\u0014\u0018iG\u0003ZF&\u0011'\t\b\b'.}I]\u001b N,\t\\I\u0018";
      i[7] = "\u001aAS\u0015Iv\u0018ACgI\u0010M\u0018\u0015\u001f\u0018v\u0012@__ )M\u001aV_Fv\u0015P\u0016g";
      i[8] = "\u0012\\nHbx\u0010\\~:uw\u0018A~A\u000b$\f\u0000q\u0002kuL\u0001#:";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, c1.class.getClassLoader());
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
            var12 = b(382796325422083L, 0L);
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
            var23 = b(382796325422083L, 0L);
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
            var23 = b(382796325422083L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'm' && var8 != 251 && var8 != 'R' && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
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
         throw new RuntimeException("a/c1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
