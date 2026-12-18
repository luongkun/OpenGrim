package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class ct {
   public static final CNu T;
   public static final CNu Y;
   public static final CNu a;
   public static final CNu k;
   public static final CNu M;
   public static final CNu Z;
   public static final CNu c;
   public static final CNu L;
   public static final CNu h;
   public static final CNu u;
   public static final CNu F;
   public static final CNu q;

   static {
      long var9 = odd.b(MethodHandles.lookup().lookupClass()) ^ 104413323697308L;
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
      String var5 = "L\u008aÍúÚ:·ç¤\u0003\u0018fÂvV\u0003 >C\u0083Y\u0084Ã-ØØ! *÷è\u009fvVXYÞ¿ê.þUøh\u0011Ú¤~K\u0010\u0094g¦\u0081q\u0098¹ZvyÕ\u0007\u001e)Å\u0083\u0010\u0096\u0013\u0016w±\fG9²\u00965\u000b{Ò\u0092~ ß´\u009fá\u0096\u009b\u0096\u0094ø\u009b\u009aôñp¹G¿ïÔ¼_&:×\u007fÎ ¢¨ô\fÞ\u0010<\u0013±ÙâE4Î@ífC³Ì?\u001d\u0010^1ýSFeê¥\u0091¬n\u008eÆÊ8°\u0010\u009ap$eºÒU$~\u0004°Êu¹z\u0002\bÈ©\u0019\u0098\\î`ã\u0010ó\u0095è\u008a4 z\u0092&RS \u009bðyw";
      int var7 = "L\u008aÍúÚ:·ç¤\u0003\u0018fÂvV\u0003 >C\u0083Y\u0084Ã-ØØ! *÷è\u009fvVXYÞ¿ê.þUøh\u0011Ú¤~K\u0010\u0094g¦\u0081q\u0098¹ZvyÕ\u0007\u001e)Å\u0083\u0010\u0096\u0013\u0016w±\fG9²\u00965\u000b{Ò\u0092~ ß´\u009fá\u0096\u009b\u0096\u0094ø\u009b\u009aôñp¹G¿ïÔ¼_&:×\u007fÎ ¢¨ô\fÞ\u0010<\u0013±ÙâE4Î@ífC³Ì?\u001d\u0010^1ýSFeê¥\u0091¬n\u008eÆÊ8°\u0010\u009ap$eºÒU$~\u0004°Êu¹z\u0002\bÈ©\u0019\u0098\\î`ã\u0010ó\u0095è\u008a4 z\u0092&RS \u009bðyw"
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
                     T = CNu.L(var0[8]);
                     Y = CNu.L(var0[10]);
                     a = CNu.L(var0[7]);
                     k = CNu.L(var0[6]);
                     M = CNu.L(var0[5]);
                     Z = CNu.L(var0[3]);
                     c = CNu.L(var0[9]);
                     L = CNu.L(var0[0]);
                     h = CNu.L(var0[11]);
                     u = CNu.L(var0[2]);
                     F = CNu.L(var0[4]);
                     q = CNu.L(var0[1]);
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

                  var5 = "´$\u0080\u0090\u0092\n%B\u0010Æ}\u000fZbÒî\u0082î\u008d\u0014ËíÅ\u0012P";
                  var7 = "´$\u0080\u0090\u0092\n%B\u0010Æ}\u000fZbÒî\u0082î\u008d\u0014ËíÅ\u0012P".length();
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
