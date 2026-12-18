package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class G9 {
   public static final CNt A;
   public static final CNt I;
   public static final CNt b;
   public static final CNt G;
   public static final CNt E;
   public static final CNt c;

   static {
      long var9 = odd.M(MethodHandles.lookup().lookupClass()) ^ 42489437753592L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[6];
      int var6 = 0;
      String var5 = "LDµHp\u0019È^\u007f4\u0097\u0011d2§ô\u0018\u007fýÜ;GAXÚ|\u0017®\u0087)È\u0014X¥x\u0013IëÂnü\u0018\u007fýÜ;GAXÚ¦±8×\u009e\u001euí³\u0089m\u0095\u0002c_j \u007fýÜ;GAXÚ&\u008a[îXVR\u0098<\u000fr\u008d\u0086\u00ad`ð\bÀáïø\u001e=.";
      int var7 = "LDµHp\u0019È^\u007f4\u0097\u0011d2§ô\u0018\u007fýÜ;GAXÚ|\u0017®\u0087)È\u0014X¥x\u0013IëÂnü\u0018\u007fýÜ;GAXÚ¦±8×\u009e\u001euí³\u0089m\u0095\u0002c_j \u007fýÜ;GAXÚ&\u008a[îXVR\u0098<\u000fr\u008d\u0086\u00ad`ð\bÀáïø\u001e=."
         .length();
      char var4 = 16;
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
                     A = CNt.l(var0[5]);
                     I = CNt.l(var0[4]);
                     b = CNt.l(var0[1]);
                     G = CNt.l(var0[3]);
                     E = CNt.l(var0[2]);
                     c = CNt.l(var0[0]);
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

                  var5 = "\u007fýÜ;GAXÚ\u0083¿UJçþ3Y\u00ad)°8\u008e'\u0006ü\u0010\u007fýÜ;GAXÚ\u0080QÖ\\å|¢ì";
                  var7 = "\u007fýÜ;GAXÚ\u0083¿UJçþ3Y\u00ad)°8\u008e'\u0006ü\u0010\u007fýÜ;GAXÚ\u0080QÖ\\å|¢ì".length();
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
