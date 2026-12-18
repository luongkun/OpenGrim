package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// $VF: synthetic class
class wG {
   static final int[] i;
   static final int[] E;

   static {
      long var11 = odd.HM(MethodHandles.lookup().lookupClass()) ^ 47282302627051L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[22];
      int var4 = 0;
      String var5 = "kæ[\b´Üìjïg\b\u001c¨ñ¾a¿(ÿ\u0084Kßã¬Ö/Ä(`\u0084\u0098Ð'0µ\u001aJ\u0080\u0005<\u0083\u0004MËT|\u0011Ï~ì\u0090Á/\u001c\u008f\u0005\u009abÖ¶Ä+b7D~\r\u0002ÂsP\u001eÔZ#Ö¡tøõ\u001a¹4=ü\u0006\u009c}~A\u001a¯\u0012vÆ³A7^F#¾\u000båó³Ø\u0002\u0017Üëæ4ß\u0012Õ~èc;³\u0099J{\u0080\u0099\u0010ó½I\u0018ßû\\çé\u0098Q~´4ÁNtê{\u0006Á]T^\u001e\t9^%+øûa";
      int var6 = "kæ[\b´Üìjïg\b\u001c¨ñ¾a¿(ÿ\u0084Kßã¬Ö/Ä(`\u0084\u0098Ð'0µ\u001aJ\u0080\u0005<\u0083\u0004MËT|\u0011Ï~ì\u0090Á/\u001c\u008f\u0005\u009abÖ¶Ä+b7D~\r\u0002ÂsP\u001eÔZ#Ö¡tøõ\u001a¹4=ü\u0006\u009c}~A\u001a¯\u0012vÆ³A7^F#¾\u000båó³Ø\u0002\u0017Üëæ4ß\u0012Õ~èc;³\u0099J{\u0080\u0099\u0010ó½I\u0018ßû\\çé\u0098Q~´4ÁNtê{\u0006Á]T^\u001e\t9^%+øûa"
         .length();
      byte var3 = 0;

      label209:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var45 = var0;
         var10001 = var4++;
         long var48 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var50 = -1;

         while (true) {
            long var8 = var48;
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
            long var52 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var50) {
               case 0:
                  var45[var10001] = var52;
                  if (var3 >= var6) {
                     E = new int[iZ.values().length];

                     try {
                        E[iZ.A.ordinal()] = 1;
                     } catch (NoSuchFieldError var43) {
                     }

                     try {
                        E[iZ.a.ordinal()] = 2;
                     } catch (NoSuchFieldError var42) {
                     }

                     try {
                        E[iZ.V.ordinal()] = 3;
                     } catch (NoSuchFieldError var41) {
                     }

                     i = new int[c1.values().length];

                     try {
                        i[c1.n.ordinal()] = 1;
                     } catch (NoSuchFieldError var40) {
                     }

                     try {
                        i[c1.V.ordinal()] = 2;
                     } catch (NoSuchFieldError var39) {
                     }

                     try {
                        i[c1.o.ordinal()] = 3;
                     } catch (NoSuchFieldError var38) {
                     }

                     try {
                        i[c1.h.ordinal()] = 4;
                     } catch (NoSuchFieldError var37) {
                     }

                     try {
                        i[c1.j.ordinal()] = 5;
                     } catch (NoSuchFieldError var36) {
                     }

                     try {
                        i[c1.p.ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var35) {
                     }

                     try {
                        i[c1.Z.ordinal()] = (int)var0[13];
                     } catch (NoSuchFieldError var34) {
                     }

                     try {
                        i[c1.r.ordinal()] = (int)var0[19];
                     } catch (NoSuchFieldError var33) {
                     }

                     try {
                        i[c1.E.ordinal()] = (int)var0[5];
                     } catch (NoSuchFieldError var32) {
                     }

                     try {
                        i[c1.m.ordinal()] = (int)var0[14];
                     } catch (NoSuchFieldError var31) {
                     }

                     try {
                        i[c1.f.ordinal()] = (int)var0[21];
                     } catch (NoSuchFieldError var30) {
                     }

                     try {
                        i[c1.x.ordinal()] = (int)var0[9];
                     } catch (NoSuchFieldError var29) {
                     }

                     try {
                        i[c1.W.ordinal()] = (int)var0[10];
                     } catch (NoSuchFieldError var28) {
                     }

                     try {
                        i[c1.K.ordinal()] = (int)var0[18];
                     } catch (NoSuchFieldError var27) {
                     }

                     try {
                        i[c1.G.ordinal()] = (int)var0[20];
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        i[c1.H.ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        i[c1.O.ordinal()] = (int)var0[16];
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        i[c1.z.ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        i[c1.v.ordinal()] = (int)var0[12];
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        i[c1.L.ordinal()] = (int)var0[4];
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        i[c1.b.ordinal()] = (int)var0[11];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        i[c1.X.ordinal()] = (int)var0[8];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        i[c1.C.ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        i[c1.q.ordinal()] = (int)var0[17];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        i[c1.M.ordinal()] = (int)var0[7];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        i[c1.R.ordinal()] = (int)var0[15];
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        i[c1.T.ordinal()] = (int)var0[6];
                     } catch (NoSuchFieldError var14) {
                     }

                     return;
                  }
                  break;
               default:
                  var45[var10001] = var52;
                  if (var3 < var6) {
                     continue label209;
                  }

                  var5 = "Ú\r\u0098\r\u0010yÖ¨«\u0094>\u0082è\u0092å;";
                  var6 = "Ú\r\u0098\r\u0010yÖ¨«\u0094>\u0082è\u0092å;".length();
                  var3 = 0;
            }

            byte var47 = var3;
            var3 += 8;
            var7 = var5.substring(var47, var3).getBytes("ISO-8859-1");
            var45 = var0;
            var10001 = var4++;
            var48 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var50 = 0;
         }
      }
   }
}
