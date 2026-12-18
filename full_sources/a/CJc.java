package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// $VF: synthetic class
class CJc {
   static final int[] B;

   static {
      long var11 = odd.Do(MethodHandles.lookup().lookupClass()) ^ 98778242010638L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[15];
      int var4 = 0;
      String var5 = "§X\u0011/\u0012ï¬\u008bØHóO\u0010~\bpìÕEG¿ Y·õºív4\u0097\u008ecÿc\u001eHr\u009f\u0007\u0097£ú\u0085\u000e\u0080\u0007LP¢ùk|þÂù8Ä\u009c\u008a¨cå~¾@ù!â\u0011\f=ôlÑPSÚ²©\u0018eäù\b-\u0087BE\u0016\u0015 O\u0098ÖLL1à7ñÿâkK";
      int var6 = "§X\u0011/\u0012ï¬\u008bØHóO\u0010~\bpìÕEG¿ Y·õºív4\u0097\u008ecÿc\u001eHr\u009f\u0007\u0097£ú\u0085\u000e\u0080\u0007LP¢ùk|þÂù8Ä\u009c\u008a¨cå~¾@ù!â\u0011\f=ôlÑPSÚ²©\u0018eäù\b-\u0087BE\u0016\u0015 O\u0098ÖLL1à7ñÿâkK"
         .length();
      byte var3 = 0;

      label147:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var35 = var0;
         var10001 = var4++;
         long var38 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var40 = -1;

         while (true) {
            long var8 = var38;
            byte[] var10 = var1.doFinal(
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
            long var42 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var40) {
               case 0:
                  var35[var10001] = var42;
                  if (var3 >= var6) {
                     B = new int[CP.values().length];

                     try {
                        B[CP.FORWARD.ordinal()] = 1;
                     } catch (NoSuchFieldError var33) {
                     }

                     try {
                        B[CP.BACK.ordinal()] = 2;
                     } catch (NoSuchFieldError var32) {
                     }

                     try {
                        B[CP.LEFT.ordinal()] = 3;
                     } catch (NoSuchFieldError var31) {
                     }

                     try {
                        B[CP.RIGHT.ordinal()] = 4;
                     } catch (NoSuchFieldError var30) {
                     }

                     try {
                        B[CP.JUMP.ordinal()] = 5;
                     } catch (NoSuchFieldError var29) {
                     }

                     try {
                        B[CP.SNEAK.ordinal()] = (int)var0[6];
                     } catch (NoSuchFieldError var28) {
                     }

                     try {
                        B[CP.SPRINT.ordinal()] = (int)var0[4];
                     } catch (NoSuchFieldError var27) {
                     }

                     try {
                        B[CP.ATTACK.ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        B[CP.USE.ordinal()] = (int)var0[11];
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        B[CP.PICK_ITEM.ordinal()] = (int)var0[12];
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        B[CP.DROP.ordinal()] = (int)var0[5];
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        B[CP.HOTBAR_1.ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        B[CP.HOTBAR_2.ordinal()] = (int)var0[13];
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        B[CP.HOTBAR_3.ordinal()] = (int)var0[9];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        B[CP.HOTBAR_4.ordinal()] = (int)var0[8];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        B[CP.HOTBAR_5.ordinal()] = (int)var0[10];
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        B[CP.HOTBAR_6.ordinal()] = (int)var0[14];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        B[CP.HOTBAR_7.ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        B[CP.HOTBAR_8.ordinal()] = (int)var0[7];
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        B[CP.HOTBAR_9.ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var14) {
                     }

                     return;
                  }
                  break;
               default:
                  var35[var10001] = var42;
                  if (var3 < var6) {
                     continue label147;
                  }

                  var5 = "\n\u0015\u0084ößçµ\u0012:Zð¥Bà¤è";
                  var6 = "\n\u0015\u0084ößçµ\u0012:Zð¥Bà¤è".length();
                  var3 = 0;
            }

            byte var37 = var3;
            var3 += 8;
            var7 = var5.substring(var37, var3).getBytes("ISO-8859-1");
            var35 = var0;
            var10001 = var4++;
            var38 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var40 = 0;
         }
      }
   }
}
