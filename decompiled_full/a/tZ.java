package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// $VF: synthetic class
class tZ {
   static final int[] w;

   static {
      long var11 = odd.go(MethodHandles.lookup().lookupClass()) ^ 6822996597005L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[8];
      int var4 = 0;
      String var5 = "®\u0007ôf\u001bgaÏy>=÷Vïòóu<\u0011\u00ad\\ÐjZSE%9Y\u001cõÄs/1·$5èk \u0004¦ï\u0094ÄÑ.";
      int var6 = "®\u0007ôf\u001bgaÏy>=÷Vïòóu<\u0011\u00ad\\ÐjZSE%9Y\u001cõÄs/1·$5èk \u0004¦ï\u0094ÄÑ.".length();
      byte var3 = 0;

      label105:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var28 = var0;
         var10001 = var4++;
         long var31 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var33 = -1;

         while (true) {
            long var8 = var31;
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
            long var35 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var33) {
               case 0:
                  var28[var10001] = var35;
                  if (var3 >= var6) {
                     w = new int[Hn.values().length];

                     try {
                        w[Hn.V.ordinal()] = 1;
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        w[Hn.K.ordinal()] = 2;
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        w[Hn.k.ordinal()] = 3;
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        w[Hn.w.ordinal()] = 4;
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        w[Hn.E.ordinal()] = 5;
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        w[Hn.H.ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        w[Hn.v.ordinal()] = (int)var0[4];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        w[Hn.c.ordinal()] = (int)var0[7];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        w[Hn.n.ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        w[Hn.Z.ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        w[Hn.y.ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        w[Hn.x.ordinal()] = (int)var0[5];
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        w[Hn.t.ordinal()] = (int)var0[6];
                     } catch (NoSuchFieldError var14) {
                     }

                     return;
                  }
                  break;
               default:
                  var28[var10001] = var35;
                  if (var3 < var6) {
                     continue label105;
                  }

                  var5 = "\u008d\u0005RÔ\u009bn×\u001cldc\u008e\u0088\u0007ð&";
                  var6 = "\u008d\u0005RÔ\u009bn×\u001cldc\u008e\u0088\u0007ð&".length();
                  var3 = 0;
            }

            byte var30 = var3;
            var3 += 8;
            var7 = var5.substring(var30, var3).getBytes("ISO-8859-1");
            var28 = var0;
            var10001 = var4++;
            var31 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var33 = 0;
         }
      }
   }
}
