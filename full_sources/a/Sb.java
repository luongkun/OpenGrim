package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// $VF: synthetic class
class Sb {
   static final int[] T;

   static {
      long var11 = odd.Ao(MethodHandles.lookup().lookupClass()) ^ 21729318101658L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[7];
      int var4 = 0;
      String var5 = "2\u0094oV\u0094üµÑF&£|nè\u009fv\u0096è'\u0005\u0088¹³Ý\u0090\u0099\t=ô\u0080r8\u0002.\u0090\fº½8S";
      int var6 = "2\u0094oV\u0094üµÑF&£|nè\u009fv\u0096è'\u0005\u0088¹³Ý\u0090\u0099\t=ô\u0080r8\u0002.\u0090\fº½8S".length();
      byte var3 = 0;

      label99:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var27 = var0;
         var10001 = var4++;
         long var30 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var32 = -1;

         while (true) {
            long var8 = var30;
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
            long var34 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var32) {
               case 0:
                  var27[var10001] = var34;
                  if (var3 >= var6) {
                     T = new int[E5.values().length];

                     try {
                        T[E5.x.ordinal()] = 1;
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        T[E5.G.ordinal()] = 2;
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        T[E5.z.ordinal()] = 3;
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        T[E5.W.ordinal()] = 4;
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        T[E5.J.ordinal()] = 5;
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        T[E5.h.ordinal()] = (int)var0[5];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        T[E5.E.ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        T[E5.p.ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        T[E5.U.ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        T[E5.y.ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        T[E5.w.ordinal()] = (int)var0[6];
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        T[E5.q.ordinal()] = (int)var0[4];
                     } catch (NoSuchFieldError var14) {
                     }

                     return;
                  }
                  break;
               default:
                  var27[var10001] = var34;
                  if (var3 < var6) {
                     continue label99;
                  }

                  var5 = "2û\u0010¤\u0006~©M\f\u009dÛ\u0089t\u0099\u009ao";
                  var6 = "2û\u0010¤\u0006~©M\f\u009dÛ\u0089t\u0099\u009ao".length();
                  var3 = 0;
            }

            byte var29 = var3;
            var3 += 8;
            var7 = var5.substring(var29, var3).getBytes("ISO-8859-1");
            var27 = var0;
            var10001 = var4++;
            var30 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var32 = 0;
         }
      }
   }
}
