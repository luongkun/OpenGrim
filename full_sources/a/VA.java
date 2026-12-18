package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class VA {
   public static final CNg M;
   public static final CNg e;
   public static final CNg j;
   public static final CNg r;
   public static final CNg p;
   public static final CNg T;
   public static final CNg N;
   public static final CNg i;
   public static final CNg d;
   public static final CNg a;
   public static final CNg c;
   public static final CNg H;

   static {
      long var9 = odd.kb(MethodHandles.lookup().lookupClass()) ^ 69388485466688L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[12];
      int var6 = 0;
      String var5 = "ö3e\u0092Xa\u0010DkLÊêNÙp\b\b£\u0081k#\u0017á\u0089÷\bÓ@\u009d.\u0080l\u0000\u0095\bó~;^³\u001dV\r\b\u008a¹*\u0096½Ë8G\u0010z`cª2èË .¾Ø\u001d\u009f¬e\u000f\u0010¯YþLnÁ\\ì\u00912{M!!\u0002G\u0010bx\tÃm¤\u0091[\u0010æ#ú5¬ñ\u008d\u0010DG\u001c\u0005ãÿóËÌ·G]ÉQ~\u0096\u0010\u009d\u0014m°;\u001ef4ÆY\u0085h\u0015OP\u0099";
      int var7 = "ö3e\u0092Xa\u0010DkLÊêNÙp\b\b£\u0081k#\u0017á\u0089÷\bÓ@\u009d.\u0080l\u0000\u0095\bó~;^³\u001dV\r\b\u008a¹*\u0096½Ë8G\u0010z`cª2èË .¾Ø\u001d\u009f¬e\u000f\u0010¯YþLnÁ\\ì\u00912{M!!\u0002G\u0010bx\tÃm¤\u0091[\u0010æ#ú5¬ñ\u008d\u0010DG\u001c\u0005ãÿóËÌ·G]ÉQ~\u0096\u0010\u009d\u0014m°;\u001ef4ÆY\u0085h\u0015OP\u0099"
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
                     M = CNg.q(var0[1]);
                     e = CNg.q(var0[4]);
                     j = CNg.q(var0[5]);
                     r = CNg.q(var0[2]);
                     p = CNg.q(var0[7]);
                     T = CNg.q(var0[10]);
                     N = CNg.q(var0[0]);
                     i = CNg.q(var0[6]);
                     d = CNg.q(var0[8]);
                     a = CNg.q(var0[3]);
                     c = CNg.q(var0[9]);
                     H = CNg.q(var0[11]);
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

                  var5 = "w¡>7%g;\u000e\u0010\u001el«\u0093\u0086\u0016¾\u009b*\u00ad£DÁ\u0005£|";
                  var7 = "w¡>7%g;\u000e\u0010\u001el«\u0093\u0086\u0016¾\u009b*\u00ad£DÁ\u0005£|".length();
                  var4 = '\b';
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
