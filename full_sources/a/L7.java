package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum L7 {
   R,
   W,
   z,
   k,
   L;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = odd.Lb(MethodHandles.lookup().lookupClass()) ^ 40208540812536L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[5];
      int var6 = 0;
      String var5 = "z¶¥\u0090\u009b\b½Àv^A\f\u008e©=Á\u0013a\u009e\u0082÷'¡\u0007\b\t\u0090\u0093³üÏ5\u0094\u0010·\u001dH©\u0000\u0082Ø\u0083®\"\u0000»\tLÓÔ";
      int var7 = "z¶¥\u0090\u009b\b½Àv^A\f\u008e©=Á\u0013a\u009e\u0082÷'¡\u0007\b\t\u0090\u0093³üÏ5\u0094\u0010·\u001dH©\u0000\u0082Ø\u0083®\"\u0000»\tLÓÔ"
         .length();
      char var4 = 24;
      int var12 = -1;

      label28:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var19;
                  if ((var12 += var4) >= var7) {
                     R = new L7();
                     W = new L7();
                     z = new L7();
                     k = new L7();
                     L = new L7();
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var19;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "#£/X»áãò.I\u0087\u0011\bnrp×\u0007\u008b²÷\u0005Çè\u0010;\u0085S_¼\u0012|\u0003¶NZ\u000f\u0098\u009f\u0012\u0090";
                  var7 = "#£/X»áãò.I\u0087\u0011\bnrp×\u0007\u008b²÷\u0005Çè\u0010;\u0085S_¼\u0012|\u0003¶NZ\u000f\u0098\u009f\u0012\u0090".length();
                  var4 = 24;
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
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
