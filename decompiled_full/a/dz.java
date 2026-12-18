package a;

import java.lang.invoke.MethodHandles;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum dz {
   t,
   T,
   a,
   l;

   private final List<Gb> A;
   private final int K;
   private static final long b = odd.Vr(MethodHandles.lookup().lookupClass());

   dz(long var3, Gb... var5) {
      var3 = b ^ var3;
      super(var1, var2);
      this.A = List.of(var5);
      int var6 = 0;
      Gb[] var7 = var5;
      int var8 = var7.length;
      int var9 = 0;

      while (true) {
         if (var9 < var8) {
            Gb var10 = var7[var9];
            var6 += var10.Oq().X();
            if (var3 < 1L) {
               break;
            }

            var9++;
            if (var3 < 8738105370902775513L) {
               continue;
            }
         }

         this.K = var6;
         break;
      }
   }

   public int F() {
      return this.K;
   }

   public List<Gb> v() {
      return this.A;
   }

   private static Gb b(Object[] var0) {
      return new Gb((String)var0[0], et.L);
   }

   private static Gb O(Object[] var0) {
      return new Gb((String)var0[0], et.T);
   }

   private static Gb q(Object[] var0) {
      return new Gb((String)var0[0], et.F);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = b ^ 89094948944910L;
      long var22 = var20 ^ 130805092533913L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[31];
      int var17 = 0;
      String var16 = "\u0002\u0092\t?ä\u0085jèêc5\u008fõ®5Õ\u0018\u0002\u0092\t?ä\u0085jè¢¹µäÂ±ã«Ýý\"b \u008fMû\u0010\u0002\u0092\t?ä\u0085jè\u009f¦\u000b\u0097\u009cF*·\u0010\u0002\u0092\t?ä\u0085jèZ\u009c/\t*ã\u0088v\u0018\u0002\u0092\t?ä\u0085jè\u001c\u001a~\u0090yøç]\rzYr\u0092Ñp{\u0018\u0002\u0092\t?ä\u0085jèÿôwð´B¬tEßÕI_XÈâ\u0018\u0002\u0092\t?ä\u0085jè5Ã«íêd\u00adqö=~0µ\u0099\u0016Á\u0010\u0002\u0092\t?ä\u0085jèb'Ý\u008d\u008eÛº\u0097\u0010\u0002\u0092\t?ä\u0085jèô\u00adÌ9\u001dþÜº \u0002\u0092\t?ä\u0085jè¢¹µäÂ±ã«KÌ\u008c\u0080PNxWÅ\t,½\u0080J°z\u0010\u0002\u0092\t?ä\u0085jè¥©f\u009e5M(¢\u0010\u0019\u000eCk}Ìîtï©¾<Dà\u0088\u0093\u0010\u0002\u0092\t?ä\u0085jèpýþä§`ë'\u0010\u0002\u0092\t?ä\u0085jè\u001eþ\u0014\u0088^³\u0098\u0084\u0010ç\u0002ãaâãU`\u0013\u007f\u008b±¡f\u0099\u008b\u0010\u0002\u0092\t?ä\u0085jè\u001f}Xå(\u0089ÂE\u0010õ\u008f©\u000b\u0003\u0019:\u009fÏ¯\u001c\u0007:\u00adV4\u0010\u0002\u0092\t?ä\u0085jè»Ëqà#\u009fTo\u0010¯\u009eá¢[ù\u008dfÅ³ED.óDN\u0010\u0002\u0092\t?ä\u0085jèäÜ\u0082íÞÊ\u0011Ï\u0010\u0002\u0092\t?ä\u0085jè9Ä\u0097\u0088°\u0088\u0083u\u0018\u0002\u0092\t?ä\u0085jèß3\u001dq×qÁ0ä@u#²¿é\u0084\u0018\u0002\u0092\t?ä\u0085jèAÂá·J¥£\\\u0096ÝQ5\u008c\u008b4O\u0018\u0002\u0092\t?ä\u0085jè\u001b/\u009bC\u009dVê&Ç'¯\"FXÜ7\u0018\u0002\u0092\t?ä\u0085jèÿôwð´B¬t£d\t\u009c}Íë\u000b\u0010\u0002\u0092\t?ä\u0085jè_2·H\\¼\u001d\u009e \u0002\u0092\t?ä\u0085jè¢¹µäÂ±ã«-ÃÍC\u0007lV\u0017FÅ\u001dUÍLj3\u0010\u0002\u0092\t?ä\u0085jèø±\u0019\u0082ësl¬\u0010\u0002\u0092\t?ä\u0085jè:é\u0016Ê\u0094ô±\u000f";
      int var18 = "\u0002\u0092\t?ä\u0085jèêc5\u008fõ®5Õ\u0018\u0002\u0092\t?ä\u0085jè¢¹µäÂ±ã«Ýý\"b \u008fMû\u0010\u0002\u0092\t?ä\u0085jè\u009f¦\u000b\u0097\u009cF*·\u0010\u0002\u0092\t?ä\u0085jèZ\u009c/\t*ã\u0088v\u0018\u0002\u0092\t?ä\u0085jè\u001c\u001a~\u0090yøç]\rzYr\u0092Ñp{\u0018\u0002\u0092\t?ä\u0085jèÿôwð´B¬tEßÕI_XÈâ\u0018\u0002\u0092\t?ä\u0085jè5Ã«íêd\u00adqö=~0µ\u0099\u0016Á\u0010\u0002\u0092\t?ä\u0085jèb'Ý\u008d\u008eÛº\u0097\u0010\u0002\u0092\t?ä\u0085jèô\u00adÌ9\u001dþÜº \u0002\u0092\t?ä\u0085jè¢¹µäÂ±ã«KÌ\u008c\u0080PNxWÅ\t,½\u0080J°z\u0010\u0002\u0092\t?ä\u0085jè¥©f\u009e5M(¢\u0010\u0019\u000eCk}Ìîtï©¾<Dà\u0088\u0093\u0010\u0002\u0092\t?ä\u0085jèpýþä§`ë'\u0010\u0002\u0092\t?ä\u0085jè\u001eþ\u0014\u0088^³\u0098\u0084\u0010ç\u0002ãaâãU`\u0013\u007f\u008b±¡f\u0099\u008b\u0010\u0002\u0092\t?ä\u0085jè\u001f}Xå(\u0089ÂE\u0010õ\u008f©\u000b\u0003\u0019:\u009fÏ¯\u001c\u0007:\u00adV4\u0010\u0002\u0092\t?ä\u0085jè»Ëqà#\u009fTo\u0010¯\u009eá¢[ù\u008dfÅ³ED.óDN\u0010\u0002\u0092\t?ä\u0085jèäÜ\u0082íÞÊ\u0011Ï\u0010\u0002\u0092\t?ä\u0085jè9Ä\u0097\u0088°\u0088\u0083u\u0018\u0002\u0092\t?ä\u0085jèß3\u001dq×qÁ0ä@u#²¿é\u0084\u0018\u0002\u0092\t?ä\u0085jèAÂá·J¥£\\\u0096ÝQ5\u008c\u008b4O\u0018\u0002\u0092\t?ä\u0085jè\u001b/\u009bC\u009dVê&Ç'¯\"FXÜ7\u0018\u0002\u0092\t?ä\u0085jèÿôwð´B¬t£d\t\u009c}Íë\u000b\u0010\u0002\u0092\t?ä\u0085jè_2·H\\¼\u001d\u009e \u0002\u0092\t?ä\u0085jè¢¹µäÂ±ã«-ÃÍC\u0007lV\u0017FÅ\u001dUÍLj3\u0010\u0002\u0092\t?ä\u0085jèø±\u0019\u0082ësl¬\u0010\u0002\u0092\t?ä\u0085jè:é\u0016Ê\u0094ô±\u000f"
         .length();
      char var15 = 16;
      int var26 = -1;

      label55:
      while (true) {
         String var27 = var16.substring(++var26, var26 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var38;
                  if ((var26 += var15) >= var18) {
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[10];
                     int var4 = 0;
                     String var5 = "\u0085\u0098?î3ø+.lÔ\u008fß\u0092\u008b4\u001a?µx!R0\u0086Àÿàg6\u009eÏjB\u008eªì \u0019ýÞï/¯6\u0005¾7Vv\u0017\u0080²\u000f-â$\f\u0003* Å\u009bÂ\u0002\u0016";
                     int var6 = "\u0085\u0098?î3ø+.lÔ\u008fß\u0092\u008b4\u001a?µx!R0\u0086Àÿàg6\u009eÏjB\u008eªì \u0019ýÞï/¯6\u0005¾7Vv\u0017\u0080²\u000f-â$\f\u0003* Å\u009bÂ\u0002\u0016"
                        .length();
                     byte var3 = 0;

                     label37:
                     while (true) {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        long[] var30 = var0;
                        var10001 = var4++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var47 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var49 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var47) {
                              case 0:
                                 var30[var10001] = var49;
                                 if (var3 >= var6) {
                                    String var44 = var11[16];
                                    Gb[] var50 = new Gb[(int)var0[2]];
                                    var50[0] = b(new Object[]{var11[25]});
                                    var50[1] = b(new Object[]{var11[10]});
                                    var50[2] = b(new Object[]{var11[19]});
                                    var50[3] = b(new Object[]{var11[17]});
                                    var50[4] = b(new Object[]{var11[7]});
                                    var50[5] = b(new Object[]{var11[2]});
                                    var50[(int)var0[9]] = b(new Object[]{var11[3]});
                                    var50[(int)var0[0]] = b(new Object[]{var11[28]});
                                    var50[(int)var0[6]] = b(new Object[]{var11[12]});
                                    t = new dz(var22, var50);
                                    String var45 = var11[14];
                                    Gb[] var51 = new Gb[(int)var0[1]];
                                    var51[0] = b(new Object[]{var11[24]});
                                    var51[1] = b(new Object[]{var11[5]});
                                    var51[2] = b(new Object[]{var11[23]});
                                    var51[3] = b(new Object[]{var11[8]});
                                    var51[4] = b(new Object[]{var11[12]});
                                    var51[5] = b(new Object[]{var11[0]});
                                    var51[(int)var0[9]] = b(new Object[]{var11[22]});
                                    var51[(int)var0[0]] = b(new Object[]{var11[6]});
                                    var51[(int)var0[6]] = b(new Object[]{var11[29]});
                                    var51[(int)var0[2]] = O(new Object[]{var11[1]});
                                    var51[(int)var0[3]] = O(new Object[]{var11[26]});
                                    var51[(int)var0[7]] = O(new Object[]{var11[9]});
                                    var51[(int)var0[4]] = O(new Object[]{var11[30]});
                                    var51[(int)var0[8]] = b(new Object[]{var11[21]});
                                    var51[(int)var0[5]] = q(new Object[]{var11[4]});
                                    T = new dz(var22, var51);
                                    a = new dz(
                                       var22, b(new Object[]{var11[20]}), b(new Object[]{var11[13]}), b(new Object[]{var11[15]}), O(new Object[]{var11[12]})
                                    );
                                    l = new dz(
                                       var22,
                                       b(new Object[]{var11[20]}),
                                       b(new Object[]{var11[13]}),
                                       b(new Object[]{var11[15]}),
                                       O(new Object[]{var11[12]}),
                                       b(new Object[]{var11[27]})
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var49;
                                 if (var3 < var6) {
                                    continue label37;
                                 }

                                 var5 = "ô¸\u009d:î¯8?u\u0014G\u0016\u009d9S\u0019";
                                 var6 = "ô¸\u009d:î¯8?u\u0014G\u0016\u009d9S\u0019".length();
                                 var3 = 0;
                           }

                           byte var36 = var3;
                           var3 += 8;
                           var7 = var5.substring(var36, var3).getBytes("ISO-8859-1");
                           var30 = var0;
                           var10001 = var4++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var47 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var26);
                  break;
               default:
                  var11[var17++] = var38;
                  if ((var26 += var15) < var18) {
                     var15 = var16.charAt(var26);
                     continue label55;
                  }

                  var16 = "\u0002\u0092\t?ä\u0085jèY\u008c¹_òh¾c\u0092a,\u0001ÿ\u008azJ \u0002\u0092\t?ä\u0085jè¢¹µäÂ±ã«3\u007f¹E\u0002zp\u001a:\u001e\u008bQ_½ÃE";
                  var18 = "\u0002\u0092\t?ä\u0085jèY\u008c¹_òh¾c\u0092a,\u0001ÿ\u008azJ \u0002\u0092\t?ä\u0085jè¢¹µäÂ±ã«3\u007f¹E\u0002zp\u001a:\u001e\u008bQ_½ÃE"
                     .length();
                  var15 = 24;
                  var26 = -1;
            }

            var27 = var16.substring(++var26, var26 + var15);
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
