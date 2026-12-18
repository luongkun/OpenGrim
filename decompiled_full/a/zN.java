package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class zN {
   public static final CNZ k;
   public static final CNZ w;
   public static final CNZ I;
   public static final CNZ U;
   public static final CNZ y;
   public static final CNZ M;
   public static final CNZ E;
   public static final CNZ T;
   public static final CNZ m;
   public static final CNZ v;
   public static final CNZ a;
   public static final CNZ R;
   public static final CNZ L;
   public static final CNZ D;
   public static final CNZ G;
   public static final CNZ X;
   public static final CNZ d;
   public static final CNZ p;
   public static final CNZ n;
   public static final CNZ h;
   public static final CNZ o;

   static {
      long var9 = odd.g(MethodHandles.lookup().lookupClass()) ^ 120343597583803L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[21];
      int var6 = 0;
      String var5 = "EH\u001f¿÷\u009ff^X©Ró\u001c.¬\u0018\b\n\u0087\u0011%\u001cTÚ\u008d\bâäÓg~¾Ãí\u0010äº¾»\u00931^\u0098½\u008azøþeáS\b\u0087Ø¼c\u0016¡\u0083\u0080\b}`\u009a¡þ\u008cºä\b\u007fGP)fA\u0089Q\u0010\u0099©±@Ojcúi<b\u001fõiR¥\u0010²\u009c}\u0016Xr\u0089ýxû³+m9¡#\u0018A\u001b\u0002n°\u008dò_K\u0006g\râ\u0007\u0002lvÖy«V\u0017ä´\u0010¥\u0083°²1CÉ\u0013\u000föO\u0014\u0089«ÞR\b\\Z¬ZO.\u001c%\u0010'3\u00adç:\u0093>\u0007k\u0086\u000fLy\u0007¾Ø\b\u0080Ì]É\u0085³çà\b» \u0016\u0000%aoH\bpó;¨©q´o\b¦Iýir\u008c¿¤\b\u008dâU\u0018\u0085¶ý)\bðz\u0090ç XÕh";
      int var7 = "EH\u001f¿÷\u009ff^X©Ró\u001c.¬\u0018\b\n\u0087\u0011%\u001cTÚ\u008d\bâäÓg~¾Ãí\u0010äº¾»\u00931^\u0098½\u008azøþeáS\b\u0087Ø¼c\u0016¡\u0083\u0080\b}`\u009a¡þ\u008cºä\b\u007fGP)fA\u0089Q\u0010\u0099©±@Ojcúi<b\u001fõiR¥\u0010²\u009c}\u0016Xr\u0089ýxû³+m9¡#\u0018A\u001b\u0002n°\u008dò_K\u0006g\râ\u0007\u0002lvÖy«V\u0017ä´\u0010¥\u0083°²1CÉ\u0013\u000föO\u0014\u0089«ÞR\b\\Z¬ZO.\u001c%\u0010'3\u00adç:\u0093>\u0007k\u0086\u000fLy\u0007¾Ø\b\u0080Ì]É\u0085³çà\b» \u0016\u0000%aoH\bpó;¨©q´o\b¦Iýir\u008c¿¤\b\u008dâU\u0018\u0085¶ý)\bðz\u0090ç XÕh"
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
                     k = CNZ.f(var0[1]);
                     w = CNZ.f(var0[2]);
                     I = CNZ.f(var0[5]);
                     U = CNZ.f(var0[20]);
                     y = CNZ.f(var0[12]);
                     M = CNZ.f(var0[16]);
                     E = CNZ.f(var0[13]);
                     T = CNZ.f(var0[3]);
                     m = CNZ.f(var0[14]);
                     v = CNZ.f(var0[9]);
                     a = CNZ.f(var0[10]);
                     R = CNZ.f(var0[18]);
                     L = CNZ.f(var0[7]);
                     D = CNZ.f(var0[15]);
                     G = CNZ.f(var0[11]);
                     X = CNZ.f(var0[6]);
                     d = CNZ.f(var0[0]);
                     p = CNZ.f(var0[8]);
                     n = CNZ.f(var0[4]);
                     h = CNZ.f(var0[17]);
                     o = CNZ.f(var0[19]);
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

                  var5 = "k\u0018¾\u009d\\C\u00adh\u0001(\t[y÷\u000fé\u0010þó\u0088±\n¢\u008e(©¢\u000f!r2Ùx";
                  var7 = "k\u0018¾\u009d\\C\u00adh\u0001(\t[y÷\u000fé\u0010þó\u0088±\n¢\u008e(©¢\u000f!r2Ùx".length();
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
