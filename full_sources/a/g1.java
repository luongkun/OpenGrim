package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// $VF: synthetic class
class g1 {
   static final int[] Y;

   static {
      long var11 = odd.Lq(MethodHandles.lookup().lookupClass()) ^ 137175266709003L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[4];
      int var4 = 0;
      String var5 = "j\u0016W\u0081}\n}Zæ\u0091ÙÙ'E\u007f&";
      int var6 = "j\u0016W\u0081}\n}Zæ\u0091ÙÙ'E\u007f&".length();
      byte var3 = 0;

      label81:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var24 = var0;
         var10001 = var4++;
         long var27 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var29 = -1;

         while (true) {
            long var8 = var27;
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
            long var31 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var29) {
               case 0:
                  var24[var10001] = var31;
                  if (var3 >= var6) {
                     Y = new int[r5.values().length];

                     try {
                        Y[r5.A.ordinal()] = 1;
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        Y[r5.S.ordinal()] = 2;
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        Y[r5.s.ordinal()] = 3;
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        Y[r5.T.ordinal()] = 4;
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        Y[r5.E.ordinal()] = 5;
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        Y[r5.Z.ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        Y[r5.o.ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        Y[r5.c.ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        Y[r5.w.ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var14) {
                     }

                     return;
                  }
                  break;
               default:
                  var24[var10001] = var31;
                  if (var3 < var6) {
                     continue label81;
                  }

                  var5 = "¬gg\u0097ì\u00adg\u001bs\u001d~\u0001\u000b¯\u0083s";
                  var6 = "¬gg\u0097ì\u00adg\u001bs\u001d~\u0001\u000b¯\u0083s".length();
                  var3 = 0;
            }

            byte var26 = var3;
            var3 += 8;
            var7 = var5.substring(var26, var3).getBytes("ISO-8859-1");
            var24 = var0;
            var10001 = var4++;
            var27 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var29 = 0;
         }
      }
   }
}
