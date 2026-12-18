package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;

public enum Wg {
   k,
   j,
   F,
   P,
   G;

   private final N9 T;
   private final Comparator<? super zr> m;
   private static final long a = odd.Pl(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[20];
   private static final String[] c = new String[20];

   Wg(N9 var3, Comparator<? super zr> var4) {
      this.T = var3;
      this.m = var4;
   }

   @Generated
   public N9 C() {
      return this.T;
   }

   @Generated
   public Comparator<? super zr> a() {
      return this.m;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 111451248606299L;
      long var22 = var20 ^ 96395895381682L;
      long var24 = var20 ^ 55540289530865L;
      long var26 = var20 ^ 57224068491424L;
      b();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[5];
      int var17 = 0;
      String var16 = "Øru*\u000eµ\u001e¡\u00107T±õÖÿxx\u0018ïÞý\u008bxþI\b.^´R¡©\u0004§";
      int var18 = "Øru*\u000eµ\u001e¡\u00107T±õÖÿxx\u0018ïÞý\u008bxþI\b.^´R¡©\u0004§".length();
      char var15 = '\b';
      int var30 = -1;

      label55:
      while (true) {
         String var31 = var16.substring(++var30, var30 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var31.getBytes("ISO-8859-1"));
            String var42 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var42;
                  if ((var30 += var15) >= var18) {
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[25];
                     int var4 = 0;
                     String var5 = "qòÖ@,ú\u0011\u009ftów\u00136\u0093Ô\u009fÐ\u008dBûÀ\u0017¡y!S×\u0090º`p\u0088`ç\u0080§\u0083¢\"o%EpuËT{ji\u0019æ\u0090Þ¿E¹)\u00967Ú²~2ð¦]ò\u001ex¥¬\tÆb&Ô\u0017\u001dÁ¥3*aú\u001f\u0017(\u0080}ÑòÅ\"\u0006µq?v\u008b¥}\u0083;;Ê\u0002|ÇãÁ\u0002±ÐN\u009b\u001cD\u009f\u0080t%\u008fm\u0085Y\u0013µ\u0093¨û¦ñÁC\u0016/\u0096\u0089\u007fêXºâ\u0011C%ë«i\r%ñ«\rìý\u009cÑDæK\fË\u0082\u0081%¾$\tÆ°¤Zn3ä!xà/þÝ\u008b\u001e";
                     int var6 = "qòÖ@,ú\u0011\u009ftów\u00136\u0093Ô\u009fÐ\u008dBûÀ\u0017¡y!S×\u0090º`p\u0088`ç\u0080§\u0083¢\"o%EpuËT{ji\u0019æ\u0090Þ¿E¹)\u00967Ú²~2ð¦]ò\u001ex¥¬\tÆb&Ô\u0017\u001dÁ¥3*aú\u001f\u0017(\u0080}ÑòÅ\"\u0006µq?v\u008b¥}\u0083;;Ê\u0002|ÇãÁ\u0002±ÐN\u009b\u001cD\u009f\u0080t%\u008fm\u0085Y\u0013µ\u0093¨û¦ñÁC\u0016/\u0096\u0089\u007fêXºâ\u0011C%ë«i\r%ñ«\rìý\u009cÑDæK\fË\u0082\u0081%¾$\tÆ°¤Zn3ä!xà/þÝ\u008b\u001e"
                        .length();
                     byte var3 = 0;

                     label37:
                     while (true) {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        long[] var34 = var0;
                        var10001 = var4++;
                        long var46 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var8 = var46;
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
                           long var54 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var34[var10001] = var54;
                                 if (var3 >= var6) {
                                    String var48 = var11[3];
                                    int[] var55 = new int[(int)var0[11]];
                                    var55[0] = (int)var0[22];
                                    var55[1] = (int)var0[4];
                                    var55[2] = (int)var0[6];
                                    var55[3] = (int)var0[21];
                                    var55[4] = (int)var0[24];
                                    var55[5] = (int)var0[20];
                                    var55[(int)var0[1]] = (int)var0[15];
                                    var55[(int)var0[12]] = (int)var0[18];
                                    k = new Wg(
                                       a<"ò">(var55, -2663778504573320124L, var20),
                                       Comparator.comparingDouble(
                                          var2x -> {
                                             var24 = a ^ var24;
                                             return a<"s">(
                                                var2x, a<"s">(a<"Ê">(6316587390681138554L, var24), 6316733605195958097L, var24), 6318143824157756170L, var24
                                             );
                                          }
                                       )
                                    );
                                    String var49 = var11[2];
                                    int[] var56 = new int[(int)var0[1]];
                                    var56[0] = (int)var0[19];
                                    var56[1] = (int)var0[18];
                                    var56[2] = (int)var0[24];
                                    var56[3] = (int)var0[16];
                                    var56[4] = (int)var0[21];
                                    var56[5] = (int)var0[3];
                                    j = new Wg(a<"ò">(var56, -2663778504573320124L, var20), Comparator.comparingDouble(zr::N));
                                    F = new Wg(
                                       a<"ò">(new int[]{(int)var0[7], (int)var0[9], (int)var0[13]}, -2663778504573320124L, var20),
                                       Comparator.comparingDouble(F7::L)
                                          .thenComparingDouble(
                                             var2x -> {
                                                var26 = a ^ var26;
                                                return a<"s">(
                                                   var2x, a<"s">(a<"Ê">(6122644016090498603L, var26), 6122798964682408960L, var26), 6124633662013058359L, var26
                                                );
                                             }
                                          )
                                    );
                                    String var50 = var11[1];
                                    int[] var57 = new int[(int)var0[2]];
                                    var57[0] = (int)var0[19];
                                    var57[1] = (int)var0[10];
                                    var57[2] = (int)var0[17];
                                    var57[3] = (int)var0[21];
                                    var57[4] = (int)var0[14];
                                    var57[5] = (int)var0[8];
                                    var57[(int)var0[1]] = (int)var0[4];
                                    var57[(int)var0[12]] = (int)var0[15];
                                    var57[(int)var0[11]] = (int)var0[23];
                                    P = new Wg(
                                       a<"ò">(var57, -2663778504573320124L, var20),
                                       Comparator.comparingInt(zr::J)
                                          .thenComparingDouble(
                                             var2x -> {
                                                var22 = a ^ var22;
                                                return a<"s">(
                                                   var2x, a<"s">(a<"Ê">(2515933204123398201L, var22), 2516085676401373714L, var22), 2516862617956596691L, var22
                                                );
                                             }
                                          )
                                          .thenComparingDouble(F7::L)
                                    );
                                    G = new Wg(
                                       a<"ò">(new int[]{(int)var0[5], (int)var0[0], (int)var0[20], (int)var0[18]}, -2663778504573320124L, var20),
                                       (var0x, var1x) -> 0
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var34[var10001] = var54;
                                 if (var3 < var6) {
                                    continue label37;
                                 }

                                 var5 = "lyÏã \t\u0085äaò+\u009f¯#\u009d¾";
                                 var6 = "lyÏã \t\u0085äaò+\u009f¯#\u009d¾".length();
                                 var3 = 0;
                           }

                           byte var40 = var3;
                           var3 += 8;
                           var7 = var5.substring(var40, var3).getBytes("ISO-8859-1");
                           var34 = var0;
                           var10001 = var4++;
                           var46 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var30);
                  break;
               default:
                  var11[var17++] = var42;
                  if ((var30 += var15) < var18) {
                     var15 = var16.charAt(var30);
                     continue label55;
                  }

                  var16 = "\u0011·ZHChÄ\u001b\u0082ð¯êUu\u00ad\u008f\bÂRµ\u000b\u0006Z\u007f«";
                  var18 = "\u0011·ZHChÄ\u001b\u0082ð¯êUu\u00ad\u008f\bÂRµ\u000b\u0006Z\u007f«".length();
                  var15 = 16;
                  var30 = -1;
            }

            var31 = var16.substring(++var30, var30 + var15);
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 30;
         case 1 -> 7;
         case 2 -> 32;
         case 3 -> 1;
         case 4 -> 28;
         case 5 -> 38;
         case 6 -> 35;
         case 7 -> 9;
         case 8 -> 20;
         case 9 -> 42;
         case 10 -> 12;
         case 11 -> 23;
         case 12 -> 37;
         case 13 -> 17;
         case 14 -> 47;
         case 15 -> 11;
         case 16 -> 48;
         case 17 -> 50;
         case 18 -> 60;
         case 19 -> 13;
         case 20 -> 39;
         case 21 -> 10;
         case 22 -> 4;
         case 23 -> 2;
         case 24 -> 59;
         case 25 -> 14;
         case 26 -> 0;
         case 27 -> 62;
         case 28 -> 51;
         case 29 -> 58;
         case 30 -> 15;
         case 31 -> 31;
         case 32 -> 26;
         case 33 -> 6;
         case 34 -> 33;
         case 35 -> 57;
         case 36 -> 8;
         case 37 -> 21;
         case 38 -> 5;
         case 39 -> 19;
         case 40 -> 25;
         case 41 -> 36;
         case 42 -> 41;
         case 43 -> 49;
         case 44 -> 16;
         case 45 -> 52;
         case 46 -> 22;
         case 47 -> 45;
         case 48 -> 3;
         case 49 -> 46;
         case 50 -> 44;
         case 51 -> 40;
         case 52 -> 63;
         case 53 -> 43;
         case 54 -> 29;
         case 55 -> 34;
         case 56 -> 61;
         case 57 -> 55;
         case 58 -> 53;
         case 59 -> 18;
         case 60 -> 24;
         case 61 -> 54;
         case 62 -> 27;
         default -> 56;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      c[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      b[0] = "8YC\u001e";
      b[1] = "v\u0001\u0016p";
      b[2] = "dGJv";
      b[3] = "]\\\u001d%";
      b[4] = "96\u001a\u001c";
      b[5] = double.class;
      c[5] = "java/lang/Double";
      b[6] = "@af\u0000";
      b[7] = "\u0018\u0004bXTJm$iWE\u0005\f*b\\A_x";
      b[8] = "_\u000b[KS\"?";
      b[9] = "]\u000e3W";
      b[10] = "r_";
      b[11] = float.class;
      c[11] = "java/lang/Float";
      b[12] = ";\u00145K=\f0\u001b$\u0004\\\u0002;\u0010 ^";
      b[13] = "\u001bC\u000e?\u001bA\u0004R\u000f\u00072!M\u0007Qv\fP\u0012S\u001c{";
      b[14] = "1>4~o\u00031/39\u0016y\rckf,Bjfkrw83b1|qGn?ik\u0016";
      b[15] = "[@\u001dK\r \u0004\u0014PFw\u001bbAN^F)\u0019H@Z\u001dQ";
      b[16] = "*B~8P\u001cv[9\u007f*b\u0014\u0007{(NH-J=)H$*B~8P\u001cv[9\u007f*";
      b[17] = "R3Zn)i\u0007iGoKui5\u001a(pv\u0014`@5q\u0014Rj\u00178sn\bdU)K";
      b[18] = "lluz+Gj=zr\u0010IV6yc+J+c#~*(mits(R7g6b\u0010";
      b[19] = "&s\u000bs/d \"\u0004{\u0014U\u001c)\u0007j/ia|]w.\u000b#n\u0007w}{zwUg\u0014";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Wg.class.getClassLoader());
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(913556888178539L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(913556888178539L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(913556888178539L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 'L' && var8 != 202 && var8 != 'x') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 242) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Wg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
