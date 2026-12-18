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
class NE {
   static final int[] w;
   private static final Object[] a = new Object[13];
   private static final String[] b = new String[13];

   static {
      long var11 = odd.pU(MethodHandles.lookup().lookupClass()) ^ 47716917587065L;
      a();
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
      String var5 = "\u0018c¿{sño7Ó®ô\u00020áÍï";
      int var6 = "\u0018c¿{sño7Ó®ô\u00020áÍï".length();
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
                     w = new int[a<"M">(-881780287198971427L, var11).length];

                     try {
                        w[a<"Ä">(-882480653618176531L, var11).ordinal()] = 1;
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        w[a<"Ä">(-882656180364027741L, var11).ordinal()] = 2;
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        w[a<"Ä">(-881670276985999421L, var11).ordinal()] = 3;
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        w[a<"Ä">(-882119053087520402L, var11).ordinal()] = 4;
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        w[a<"Ä">(-882584242933981915L, var11).ordinal()] = 5;
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        w[a<"Ä">(-882517651146083630L, var11).ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        w[a<"Ä">(-881818187329356272L, var11).ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        w[a<"Ä">(-881627426281457934L, var11).ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        w[a<"Ä">(-882163396175247052L, var11).ordinal()] = (int)var0[0];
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

                  var5 = "?xB\u0083óäÂN\rn\u0099\u0013\b~2W";
                  var6 = "?xB\u0083óäÂN\rn\u0099\u0013\b~2W".length();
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (b[var4] != null) {
         return var4;
      }

      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 4;
         case 1 -> 32;
         case 2 -> 56;
         case 3 -> 41;
         case 4 -> 17;
         case 5 -> 44;
         case 6 -> 18;
         case 7 -> 33;
         case 8 -> 34;
         case 9 -> 2;
         case 10 -> 42;
         case 11 -> 11;
         case 12 -> 55;
         case 13 -> 37;
         case 14 -> 27;
         case 15 -> 54;
         case 16 -> 12;
         case 17 -> 28;
         case 18 -> 63;
         case 19 -> 61;
         case 20 -> 59;
         case 21 -> 57;
         case 22 -> 36;
         case 23 -> 0;
         case 24 -> 58;
         case 25 -> 39;
         case 26 -> 16;
         case 27 -> 13;
         case 28 -> 60;
         case 29 -> 10;
         case 30 -> 29;
         case 31 -> 62;
         case 32 -> 5;
         case 33 -> 35;
         case 34 -> 43;
         case 35 -> 48;
         case 36 -> 21;
         case 37 -> 51;
         case 38 -> 53;
         case 39 -> 8;
         case 40 -> 3;
         case 41 -> 14;
         case 42 -> 24;
         case 43 -> 15;
         case 44 -> 9;
         case 45 -> 23;
         case 46 -> 30;
         case 47 -> 38;
         case 48 -> 49;
         case 49 -> 20;
         case 50 -> 19;
         case 51 -> 46;
         case 52 -> 45;
         case 53 -> 50;
         case 54 -> 31;
         case 55 -> 22;
         case 56 -> 25;
         case 57 -> 52;
         case 58 -> 7;
         case 59 -> 26;
         case 60 -> 6;
         case 61 -> 47;
         case 62 -> 40;
         default -> 1;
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

      b[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      a[0] = "Oz\f'";
      a[1] = "-\u0011\u001a3\u0001#M";
      a[2] = "72\u0011 t\n<=\u0000o\u0015\u000476\u00045";
      a[3] = "vY+h%1\u007f[j\u0018\u000fWvY+h%1\u007f[j";
      a[4] = "\u0001r\u0002eO/\bpC\u0015QI\u0001r\u0002eO/\bpC";
      a[5] = "3/Ic'\n:-\b\u0013-l3/Ic'\n:-\b";
      a[6] = "|a[K70uc\u001a;\u001aV|a[K70uc\u001a";
      a[7] = "\u0015\u0012k\u001e!E\u001c\u0010*n\n#\u0015\u0012k\u001e!E\u001c\u0010*";
      a[8] = ".l?K\u0015K'n~;\b-.l?K\u0015K'n~";
      a[9] = "iZ.\u0006\r\u0011`Xov\u0001\u001eoW8\r\u007f\u0010y\u00155G\u0011O7\u001aU";
      a[10] = "s#\u0004QJ\u0014z!E!_\u0017\u00111\u000fZH\u0000w8\r\u001b";
      a[11] = "&g\u0003^,\u0011/eB..w&g\u0003^,\u0011/eB";
      a[12] = "P\u0012oT\tCY\u0010.$:%P\u0012oT\tCY\u0010.";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4], false, NE.class.getClassLoader());
            a[var4] = var5;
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = b[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            a[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  a[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(206566732594180L, 0L);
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = b[var4];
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
            a[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(206566732594180L, 0L);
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
                  a[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(206566732594180L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 'R' && var8 != 196 && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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
         throw new RuntimeException("a/NE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
