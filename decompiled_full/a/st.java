package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum st {
   m,
   l,
   X,
   W,
   x,
   y;

   private static final st[] D;
   private static final long a = odd.Vm(MethodHandles.lookup().lookupClass());
   private static final long b;

   private static st[] s(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      st[] var10000 = new st[(int)b];
      var10000[0] = m;
      var10000[1] = l;
      var10000[2] = X;
      var10000[3] = W;
      var10000[4] = x;
      var10000[5] = y;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 13910564281368L;
      long var16 = var14 ^ 55645442289722L;
      Cipher var6;
      Cipher var10000 = var6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var7 = 1; var7 < 8; var7++) {
         var10003[var7] = (byte)(var14 << var7 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var5 = new String[6];
      int var11 = 0;
      String var10 = "õ\u000b\u008fâ\u000bwÝk\u0018µaÁZ\u0017õÉÄ¾e\u0086h\u001b-¼EX.(f?s\u0091\u008f\bâÉ\u00160+Q\u0089\u0010\u0010åÁ\b±m\u001f½\u0011$þ\r³Î¥\u001dÒ";
      int var12 = "õ\u000b\u008fâ\u000bwÝk\u0018µaÁZ\u0017õÉÄ¾e\u0086h\u001b-¼EX.(f?s\u0091\u008f\bâÉ\u00160+Q\u0089\u0010\u0010åÁ\b±m\u001f½\u0011$þ\r³Î¥\u001dÒ"
         .length();
      char var9 = '\b';
      int var19 = -1;

      label37:
      while (true) {
         String var20 = var10.substring(++var19, var19 + var9);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var6.doFinal(var20.getBytes("ISO-8859-1"));
            String var28 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var5[var11++] = var28;
                  if ((var19 += var9) >= var12) {
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 3901673175256116805L;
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
                     long var32 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     b = var32;
                     m = new st();
                     l = new st();
                     X = new st();
                     W = new st();
                     x = new st();
                     y = new st();
                     D = s(new Object[]{var16});
                     return;
                  }

                  var9 = var10.charAt(var19);
                  break;
               default:
                  var5[var11++] = var28;
                  if ((var19 += var9) < var12) {
                     var9 = var10.charAt(var19);
                     continue label37;
                  }

                  var10 = "ªî¯ÃnW\u0000\u000b\u0018µaÁZ\u0017õÉÄa>tBÖ\t\u001bgAÙ\u0086DZÁÞ{";
                  var12 = "ªî¯ÃnW\u0000\u000b\u0018µaÁZ\u0017õÉÄa>tBÖ\t\u001bgAÙ\u0086DZÁÞ{".length();
                  var9 = '\b';
                  var19 = -1;
            }

            var20 = var10.substring(++var19, var19 + var9);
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
}
