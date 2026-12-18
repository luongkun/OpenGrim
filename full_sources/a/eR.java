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
import lombok.Generated;

public enum eR {
   A,
   n,
   Q,
   U,
   x,
   B,
   V,
   b;

   private final yR O;
   private static final long a = odd.Rr(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;

   @Generated
   public yR O() {
      return this.O;
   }

   @Generated
   eR(yR var3) {
      this.O = var3;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 81130003594327L;
      long var22 = var20 ^ 27134333185908L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[16];
      int var17 = 0;
      String var16 = "£ð\u0005]+.t\u009e¨g\u008evÂï\u0086e\b¥Ó\u0085\u0014X Ë}\b\u0010\u0016a\u0013CE\u0019Ä\bè\u0094XåóYê\u0013\u0010Ú7à[÷¨@qÛÏ\u0090\u009aéZ@.\bÀ\u007fZ\u0005\f0\u0082\u000f\b\u0001ü\u0012\u0012<0Iå\bfT¡'b`|°\bÀ\u001c\u001etz±ÿø\b×1¯ð\u001b\u0080ª¾\b¦(\u00850\u00194§ \bM`\u008aBÆ·\u0096M\b\u0004\u0080nzN\\ R\bÿë>\u0019ûæ¼6";
      int var18 = "£ð\u0005]+.t\u009e¨g\u008evÂï\u0086e\b¥Ó\u0085\u0014X Ë}\b\u0010\u0016a\u0013CE\u0019Ä\bè\u0094XåóYê\u0013\u0010Ú7à[÷¨@qÛÏ\u0090\u009aéZ@.\bÀ\u007fZ\u0005\f0\u0082\u000f\b\u0001ü\u0012\u0012<0Iå\bfT¡'b`|°\bÀ\u001c\u001etz±ÿø\b×1¯ð\u001b\u0080ª¾\b¦(\u00850\u00194§ \bM`\u008aBÆ·\u0096M\b\u0004\u0080nzN\\ R\bÿë>\u0019ûæ¼6"
         .length();
      char var15 = 16;
      int var25 = -1;

      label45:
      while (true) {
         String var26 = var16.substring(++var25, var25 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var26.getBytes("ISO-8859-1"));
            String var35 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var35;
                  if ((var25 += var15) >= var18) {
                     e = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\ní¦æ\"Ç3½º<È+\u0016àzY¯ª7Ö,\t\u0002ý";
                     int var5 = "\ní¦æ\"Ç3½º<È+\u0016àzY¯ª7Ö,\t\u0002ý".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var40 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     c = var6;
                     d = new ConcurrentHashMap();
                     A = new eR(Fh.h(var11[7]));
                     n = new eR(Fh.h(var11[3]));
                     Q = new eR(Fh.h(var11[4]));
                     U = new eR(Fh.h(var11[12]));
                     x = new eR(Fh.h(var11[13]));
                     B = new eR(Fh.h(var11[8]));
                     V = new eR(Fh.h(var11[5]));
                     b = new eR(Fh.h(var11[9]));
                     return;
                  }

                  var15 = var16.charAt(var25);
                  break;
               default:
                  var11[var17++] = var35;
                  if ((var25 += var15) < var18) {
                     var15 = var16.charAt(var25);
                     continue label45;
                  }

                  var16 = "\u001d\u0086<B¤\u0098-£\bËâfáY\u008b¤b";
                  var18 = "\u001d\u0086<B¤\u0098-£\bËâfáY\u008b¤b".length();
                  var15 = '\b';
                  var25 = -1;
            }

            var26 = var16.substring(++var25, var25 + var15);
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15494;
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
         throw new RuntimeException("a/eR", var15);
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
         throw new RuntimeException("a/eR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
