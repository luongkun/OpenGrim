package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// $VF: synthetic class
class nj {
   static final int[] w;
   static final int[] a;
   private static final Object[] b = new Object[27];
   private static final String[] c = new String[27];

   static {
      long var11 = odd.KV(MethodHandles.lookup().lookupClass()) ^ 76011921171663L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[10];
      int var4 = 0;
      String var5 = "Ä]¦\u0000\u0080F5\u007f7éÀ\u0004Ï{h\u0003\u0016KO'e§ð\u0004à\roÏ\"Ü\u0019\u0095?¾\u0095Ê%0$¬¶\u0084³;\u0004\u0094FìåV\u0092}\u008dPõ\u0094\u0093\u0006»\u0001îß}£";
      int var6 = "Ä]¦\u0000\u0080F5\u007f7éÀ\u0004Ï{h\u0003\u0016KO'e§ð\u0004à\roÏ\"Ü\u0019\u0095?¾\u0095Ê%0$¬¶\u0084³;\u0004\u0094FìåV\u0092}\u008dPõ\u0094\u0093\u0006»\u0001îß}£"
         .length();
      byte var3 = 0;

      label149:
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
                     a = new int[a<"P">(5760158078623407703L, var11).length];

                     try {
                        a[a<"ÿ">(5761091917189691562L, var11).ordinal()] = 1;
                     } catch (NoSuchFieldError var33) {
                     }

                     try {
                        a[a<"ÿ">(5760212154048371117L, var11).ordinal()] = 2;
                     } catch (NoSuchFieldError var32) {
                     }

                     try {
                        a[a<"ÿ">(5762161320314025342L, var11).ordinal()] = 3;
                     } catch (NoSuchFieldError var31) {
                     }

                     try {
                        a[a<"ÿ">(5760348265541316876L, var11).ordinal()] = 4;
                     } catch (NoSuchFieldError var30) {
                     }

                     try {
                        a[a<"ÿ">(5762247780297157745L, var11).ordinal()] = 5;
                     } catch (NoSuchFieldError var29) {
                     }

                     try {
                        a[a<"ÿ">(5761918152729607795L, var11).ordinal()] = (int)var0[4];
                     } catch (NoSuchFieldError var28) {
                     }

                     try {
                        a[a<"ÿ">(5760249727477460115L, var11).ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var27) {
                     }

                     try {
                        a[a<"ÿ">(5760490161786690444L, var11).ordinal()] = (int)var0[6];
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        a[a<"ÿ">(5760438690340822448L, var11).ordinal()] = (int)var0[7];
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        a[a<"ÿ">(5761822058810191508L, var11).ordinal()] = (int)var0[8];
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        a[a<"ÿ">(5762099577572897529L, var11).ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        a[a<"ÿ">(5761281664735892662L, var11).ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        a[a<"ÿ">(5761170068481900651L, var11).ordinal()] = (int)var0[5];
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        a[a<"ÿ">(5761415760107699493L, var11).ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        a[a<"ÿ">(5762039157492399682L, var11).ordinal()] = (int)var0[9];
                     } catch (NoSuchFieldError var19) {
                     }

                     w = new int[a<"P">(5760600302189005566L, var11).length];

                     try {
                        w[a<"ÿ">(5761325078107001440L, var11).ordinal()] = 1;
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        w[a<"ÿ">(5761074227635256801L, var11).ordinal()] = 2;
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        w[a<"ÿ">(5762313869841317208L, var11).ordinal()] = 3;
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        w[a<"ÿ">(5762000645274260710L, var11).ordinal()] = 4;
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        w[a<"ÿ">(5760531568100222363L, var11).ordinal()] = 5;
                     } catch (NoSuchFieldError var14) {
                     }

                     return;
                  }
                  break;
               default:
                  var35[var10001] = var42;
                  if (var3 < var6) {
                     continue label149;
                  }

                  var5 = "T\u0085\u0083æ\u0082ôÔ\u0016\u0097ØN\u0006[\u0003¿Å";
                  var6 = "T\u0085\u0083æ\u0082ôÔ\u0016\u0097ØN\u0006[\u0003¿Å".length();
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
         case 0 -> 21;
         case 1 -> 32;
         case 2 -> 5;
         case 3 -> 9;
         case 4 -> 12;
         case 5 -> 0;
         case 6 -> 52;
         case 7 -> 15;
         case 8 -> 20;
         case 9 -> 62;
         case 10 -> 40;
         case 11 -> 46;
         case 12 -> 49;
         case 13 -> 34;
         case 14 -> 47;
         case 15 -> 27;
         case 16 -> 59;
         case 17 -> 7;
         case 18 -> 36;
         case 19 -> 56;
         case 20 -> 44;
         case 21 -> 55;
         case 22 -> 3;
         case 23 -> 53;
         case 24 -> 8;
         case 25 -> 35;
         case 26 -> 31;
         case 27 -> 23;
         case 28 -> 58;
         case 29 -> 51;
         case 30 -> 30;
         case 31 -> 11;
         case 32 -> 16;
         case 33 -> 14;
         case 34 -> 48;
         case 35 -> 37;
         case 36 -> 1;
         case 37 -> 2;
         case 38 -> 13;
         case 39 -> 6;
         case 40 -> 61;
         case 41 -> 4;
         case 42 -> 54;
         case 43 -> 25;
         case 44 -> 50;
         case 45 -> 24;
         case 46 -> 19;
         case 47 -> 17;
         case 48 -> 22;
         case 49 -> 29;
         case 50 -> 26;
         case 51 -> 43;
         case 52 -> 28;
         case 53 -> 60;
         case 54 -> 33;
         case 55 -> 42;
         case 56 -> 45;
         case 57 -> 39;
         case 58 -> 38;
         case 59 -> 18;
         case 60 -> 57;
         case 61 -> 63;
         case 62 -> 10;
         default -> 41;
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

   private static void a() {
      b[0] = "91rG";
      b[1] = "\u00185&l";
      b[2] = "%t\u00191NvE";
      b[3] = "\rK\u000b0kPm";
      b[4] = "f8`\u001c\u0018dm7qSyjf<u\t";
      b[5] = "pvU\u0004]nqj\u00015fTpvU\u0004]nqj\u0001";
      b[6] = "9\\\u0002&Z;:TZI+\u0006\u0018u`\u001e&\u0011\fn?2\fa-\nX1\u00049";
      b[7] = "e\n<8=hf\u0002dWFBO3_W~a#\u000b90}i{";
      b[8] = "Gd.9\u0013JDlvVUDXw~-+\u0014Rnp;@DV5,V";
      b[9] = "9\u0012\u001d4\u00157:\u001aE[d\n\u0018;\u007f\fw\u0011\r<|[V>\u007f\u0013\u0018<U6'";
      b[10] = "!\u001c,u9K\"\u0014t\u001aLj\u0006?K\u001azBg\u001d)}yJ?";
      b[11] = "\"xzvC\u001b!p\"\u00196:\u0015\u0016<wF\u0013aq?\u007f\u001e";
      b[12] = "`k\\G\u0014-cc\u0004(p\u0003Q\u0005\u001aF\u0011%#b\u0019NI";
      b[13] = "$\u0017pv:\u000f'\u001f(\u0019D5\u001a!\u0004UU%\u0019%\u0000C\u0002\u00131D\"!e\u00109\u001c";
      b[14] = ")<I;g\u001e( \u001d\n^$)<I;g\u001e( \u001d";
      b[15] = "'_zv\u0013W&C.G\u0015\u0004'R-<kW\u007f\u0012,y\b\u0010*U!G";
      b[16] = "^oU\t\u0017$]g\rfl\u000etV!fT-\u0018nP\u0001W%@";
      b[17] = "U>V{\u001c%V6\u000e\u0014h\u000fj\u001d7Y$9@m\u0004,C:H5";
      b[18] = "\\-&DY5]1ru{\u000f\\-&DY5]1r";
      b[19] = "rRY\u0005v|qZ\u0001j\rVXk5j5u4S\\\r6}l";
      b[20] = "?\u000f\u0001ky5<\u0007Y\u0004\u0002\u001f\u00156w\u0004:<y\u000e\u0004c94!";
      b[21] = "(\u0018\"]f\u0002+\u0010z2\u001e\"\u0016;\u001fI0X<NxJ8\u0000";
      b[22] = "`G\r\u001d\u0004\u001fcOUrv1Pjk*u3V)K\u001c\u0001\u0017#NH\u0014Y";
      b[23] = "\u0014(r\u0013L3\u00154&\"x\t\u0014(r\u0013L3\u00154&";
      b[24] = "\u0000\u0002\nN\u0001P\u0003\nR!zz*;g!BYF\u0003\u000fFAQ\u001e";
      b[25] = "b\f|\u001eqjc\u0010(/bPb\f|\u001eqjc\u0010(";
      b[26] = "ij2\u001cp]jbjs\u000bwCS]s3T/k7\u00140\\w";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, nj.class.getClassLoader());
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
            var12 = b(295417042542481L, 0L);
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
            var23 = b(295417042542481L, 0L);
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
            var23 = b(295417042542481L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 237 && var8 != 235 && var8 != 255 && var8 != 'o') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'P') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("a/nj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
