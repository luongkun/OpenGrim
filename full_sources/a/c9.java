package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class c9 {
   public static final CN2 k;
   public static final CN2 R;
   public static final CN2 E;
   public static final CN2 U;
   public static final CN2 m;
   public static final CN2 w;
   public static final CN2 Y;
   public static final CN2 N;
   public static final CN2 I;
   public static final CN2 u;
   public static final CN2 z;
   public static final CN2 D;

   static {
      long var9 = odd.O(MethodHandles.lookup().lookupClass()) ^ 100571708415269L;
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
      String var5 = "H²÷\u0092r\u0013x©®°\b\u00961(^ä\b\u0087¡Óù£\u0015\u009a@\u0010Hè\u009eÉ\u000ej\u0007ÑuÆÄËa':ï\u0010Þ\u0013j6(26©òêþ¸N;!\u0095\u0010\u0083W\u000eÇ\u000eÃ(\u0088~\fÕ8-iºÝ\u0010Æì[\u0005AG:AHÁjTZÍÌ´\u0010\u0085\u009eC-\u0083[ã3vL\u008d\u0001\fPF¥\u0010\u0084Ð<á`£?éÒ½Ý\u0013×=\\\u0013\u0010\f¬h-\u0095\u001a\u00ad\u0088ØÈ\u0092îÇy\u0089\u0098\u0010JE4\u0001ß\u009bªÜ&g\u001aÆÀ;úï";
      int var7 = "H²÷\u0092r\u0013x©®°\b\u00961(^ä\b\u0087¡Óù£\u0015\u009a@\u0010Hè\u009eÉ\u000ej\u0007ÑuÆÄËa':ï\u0010Þ\u0013j6(26©òêþ¸N;!\u0095\u0010\u0083W\u000eÇ\u000eÃ(\u0088~\fÕ8-iºÝ\u0010Æì[\u0005AG:AHÁjTZÍÌ´\u0010\u0085\u009eC-\u0083[ã3vL\u008d\u0001\fPF¥\u0010\u0084Ð<á`£?éÒ½Ý\u0013×=\\\u0013\u0010\f¬h-\u0095\u001a\u00ad\u0088ØÈ\u0092îÇy\u0089\u0098\u0010JE4\u0001ß\u009bªÜ&g\u001aÆÀ;úï"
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
                     k = CN2.z(var0[3]);
                     R = CN2.z(var0[9]);
                     E = CN2.z(var0[4]);
                     U = CN2.z(var0[2]);
                     m = CN2.z(var0[0]);
                     w = CN2.z(var0[6]);
                     Y = CN2.z(var0[8]);
                     N = CN2.z(var0[5]);
                     I = CN2.z(var0[11]);
                     u = CN2.z(var0[1]);
                     z = CN2.z(var0[10]);
                     D = CN2.z(var0[7]);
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

                  var5 = "kÄ\u0085\u0005ê²©³mFß§±v\u001eT\u0010ªÞ0òxçþà\u0095ßsVC\u0088×\u0084";
                  var7 = "kÄ\u0085\u0005ê²©³mFß§±v\u001eT\u0010ªÞ0òxçþà\u0095ßsVC\u0088×\u0084".length();
                  var4 = 16;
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
