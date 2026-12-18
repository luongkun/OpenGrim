package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// $VF: synthetic class
class Ud {
   static final int[] C;

   static {
      long var11 = odd.iq(MethodHandles.lookup().lookupClass()) ^ 64750518015953L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[31];
      int var4 = 0;
      String var5 = "\u0098|0p\u009bN~\u008dz¤êVc\u008c\u0088ØÝ*0 ¯D{¶Ê\u008b\u0014\u001bWµ8%\u0095]\u0011cZ+\u0012ÞÀ\u0001û\u0004\u008ea÷j\u0018~_/}\u0003¤\u001eæ g=§F@\u009d\u0018ú\u0011Îkª\u0013\u0094ÏG\u008c6PÇá\u0099»Àz. faÒn\u00ad\b|ø\u001f\u008aùèµ:J\u009dòºHifì{è\u0088è½üÓ!%\f\u009er\u001a\u0080¤Q\u0011\u001amY\u0096£xÇê«é ÎÕ#(v\u0005ÇA>\u0099Ip Ê\u0089\u0001ð²\u0011Ì´nì·ºùx¨D¨-«\u008b?\u0007Û|_?ü\u0091ÞÃ\u009cæà-U\u0082\u0091ùèäp\u000fäék«vm8°oÕ\u0006{{\u0091\u0094ÕÜ¾Í\"&\u0092\u0011uL\u009f\u0019_\u0097\fË\u001e\u0006<\nÅ{\u0003\u0091\u009c¼0";
      int var6 = "\u0098|0p\u009bN~\u008dz¤êVc\u008c\u0088ØÝ*0 ¯D{¶Ê\u008b\u0014\u001bWµ8%\u0095]\u0011cZ+\u0012ÞÀ\u0001û\u0004\u008ea÷j\u0018~_/}\u0003¤\u001eæ g=§F@\u009d\u0018ú\u0011Îkª\u0013\u0094ÏG\u008c6PÇá\u0099»Àz. faÒn\u00ad\b|ø\u001f\u008aùèµ:J\u009dòºHifì{è\u0088è½üÓ!%\f\u009er\u001a\u0080¤Q\u0011\u001amY\u0096£xÇê«é ÎÕ#(v\u0005ÇA>\u0099Ip Ê\u0089\u0001ð²\u0011Ì´nì·ºùx¨D¨-«\u008b?\u0007Û|_?ü\u0091ÞÃ\u009cæà-U\u0082\u0091ùèäp\u000fäék«vm8°oÕ\u0006{{\u0091\u0094ÕÜ¾Í\"&\u0092\u0011uL\u009f\u0019_\u0097\fË\u001e\u0006<\nÅ{\u0003\u0091\u009c¼0"
         .length();
      byte var3 = 0;

      label243:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var51 = var0;
         var10001 = var4++;
         long var54 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var56 = -1;

         while (true) {
            long var8 = var54;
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
            long var58 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var56) {
               case 0:
                  var51[var10001] = var58;
                  if (var3 >= var6) {
                     C = new int[CEM.values().length];

                     try {
                        C[CEM.F.ordinal()] = 1;
                     } catch (NoSuchFieldError var49) {
                     }

                     try {
                        C[CEM.f.ordinal()] = 2;
                     } catch (NoSuchFieldError var48) {
                     }

                     try {
                        C[CEM.G.ordinal()] = 3;
                     } catch (NoSuchFieldError var47) {
                     }

                     try {
                        C[CEM.R.ordinal()] = 4;
                     } catch (NoSuchFieldError var46) {
                     }

                     try {
                        C[CEM.X.ordinal()] = 5;
                     } catch (NoSuchFieldError var45) {
                     }

                     try {
                        C[CEM.K.ordinal()] = (int)var0[14];
                     } catch (NoSuchFieldError var44) {
                     }

                     try {
                        C[CEM.C.ordinal()] = (int)var0[11];
                     } catch (NoSuchFieldError var43) {
                     }

                     try {
                        C[CEM.t.ordinal()] = (int)var0[4];
                     } catch (NoSuchFieldError var42) {
                     }

                     try {
                        C[CEM.r.ordinal()] = (int)var0[19];
                     } catch (NoSuchFieldError var41) {
                     }

                     try {
                        C[CEM.L.ordinal()] = (int)var0[29];
                     } catch (NoSuchFieldError var40) {
                     }

                     try {
                        C[CEM.w.ordinal()] = (int)var0[17];
                     } catch (NoSuchFieldError var39) {
                     }

                     try {
                        C[CEM.b.ordinal()] = (int)var0[21];
                     } catch (NoSuchFieldError var38) {
                     }

                     try {
                        C[CEM.v.ordinal()] = (int)var0[13];
                     } catch (NoSuchFieldError var37) {
                     }

                     try {
                        C[CEM.e.ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var36) {
                     }

                     try {
                        C[CEM.T.ordinal()] = (int)var0[30];
                     } catch (NoSuchFieldError var35) {
                     }

                     try {
                        C[CEM.k.ordinal()] = (int)var0[8];
                     } catch (NoSuchFieldError var34) {
                     }

                     try {
                        C[CEM.i.ordinal()] = (int)var0[27];
                     } catch (NoSuchFieldError var33) {
                     }

                     try {
                        C[CEM.V.ordinal()] = (int)var0[6];
                     } catch (NoSuchFieldError var32) {
                     }

                     try {
                        C[CEM.N.ordinal()] = (int)var0[10];
                     } catch (NoSuchFieldError var31) {
                     }

                     try {
                        C[CEM.S.ordinal()] = (int)var0[25];
                     } catch (NoSuchFieldError var30) {
                     }

                     try {
                        C[CEM.q.ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var29) {
                     }

                     try {
                        C[CEM.m.ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var28) {
                     }

                     try {
                        C[CEM.n.ordinal()] = (int)var0[9];
                     } catch (NoSuchFieldError var27) {
                     }

                     try {
                        C[CEM.d.ordinal()] = (int)var0[24];
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        C[CEM.j.ordinal()] = (int)var0[20];
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        C[CEM.I.ordinal()] = (int)var0[23];
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        C[CEM.z.ordinal()] = (int)var0[18];
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        C[CEM.P.ordinal()] = (int)var0[15];
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        C[CEM.g.ordinal()] = (int)var0[16];
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        C[CEM.x.ordinal()] = (int)var0[22];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        C[CEM.y.ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        C[CEM.Y.ordinal()] = (int)var0[7];
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        C[CEM.s.ordinal()] = (int)var0[12];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        C[CEM.W.ordinal()] = (int)var0[28];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        C[CEM.c.ordinal()] = (int)var0[5];
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        C[CEM.U.ordinal()] = (int)var0[26];
                     } catch (NoSuchFieldError var14) {
                     }

                     return;
                  }
                  break;
               default:
                  var51[var10001] = var58;
                  if (var3 < var6) {
                     continue label243;
                  }

                  var5 = "äh9,ÝfjÇ\u009b'\u0002ÖßÒ\u0001²";
                  var6 = "äh9,ÝfjÇ\u009b'\u0002ÖßÒ\u0001²".length();
                  var3 = 0;
            }

            byte var53 = var3;
            var3 += 8;
            var7 = var5.substring(var53, var3).getBytes("ISO-8859-1");
            var51 = var0;
            var10001 = var4++;
            var54 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var56 = 0;
         }
      }
   }
}
