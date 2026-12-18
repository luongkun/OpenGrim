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
class Rl {
   static final int[] a;
   private static final Object[] b = new Object[23];
   private static final String[] c = new String[23];

   static {
      long var11 = odd.QO(MethodHandles.lookup().lookupClass()) ^ 122064668923125L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[14];
      int var4 = 0;
      String var5 = "\u0012\u0005h<9ö\u0094\u0019\u0089\u007fîL¢<\u0005Y\u0085ª\u00adª\u0080\u0005\u0099\u0016\u007fòÜ×\\»\u0081\u007f§\u009b¤OhÜÑKË[ß\u001c|¡\u001d\u0006ýî´ú± ,\u001e\t\u00108xHãb\u0091\u0094Lê-¦\u008aØ¼\u008d0H¹\u0083\u0018wNãl\u0010\u0099,?Ì\bo°ø\b;\u0014N³";
      int var6 = "\u0012\u0005h<9ö\u0094\u0019\u0089\u007fîL¢<\u0005Y\u0085ª\u00adª\u0080\u0005\u0099\u0016\u007fòÜ×\\»\u0081\u007f§\u009b¤OhÜÑKË[ß\u001c|¡\u001d\u0006ýî´ú± ,\u001e\t\u00108xHãb\u0091\u0094Lê-¦\u008aØ¼\u008d0H¹\u0083\u0018wNãl\u0010\u0099,?Ì\bo°ø\b;\u0014N³"
         .length();
      byte var3 = 0;

      label141:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var34 = var0;
         var10001 = var4++;
         long var37 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var39 = -1;

         while (true) {
            long var8 = var37;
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
            long var41 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var39) {
               case 0:
                  var34[var10001] = var41;
                  if (var3 >= var6) {
                     a = new int[a<"Ö">(7244982594309250426L, var11).length];

                     try {
                        a[a<"G">(7245154288700246026L, var11).ordinal()] = 1;
                     } catch (NoSuchFieldError var32) {
                     }

                     try {
                        a[a<"G">(7245629829651783670L, var11).ordinal()] = 2;
                     } catch (NoSuchFieldError var31) {
                     }

                     try {
                        a[a<"G">(7245725241431897843L, var11).ordinal()] = 3;
                     } catch (NoSuchFieldError var30) {
                     }

                     try {
                        a[a<"G">(7244083036920872620L, var11).ordinal()] = 4;
                     } catch (NoSuchFieldError var29) {
                     }

                     try {
                        a[a<"G">(7244579019838696496L, var11).ordinal()] = 5;
                     } catch (NoSuchFieldError var28) {
                     }

                     try {
                        a[a<"G">(7245166762077749976L, var11).ordinal()] = (int)var0[13];
                     } catch (NoSuchFieldError var27) {
                     }

                     try {
                        a[a<"G">(7244627039073886398L, var11).ordinal()] = (int)var0[11];
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        a[a<"G">(7245323406303766395L, var11).ordinal()] = (int)var0[7];
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        a[a<"G">(7245077484934301895L, var11).ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        a[a<"G">(7244811604282247600L, var11).ordinal()] = (int)var0[8];
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        a[a<"G">(7244886270142480611L, var11).ordinal()] = (int)var0[4];
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        a[a<"G">(7245284067607597960L, var11).ordinal()] = (int)var0[6];
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        a[a<"G">(7245545426712509766L, var11).ordinal()] = (int)var0[5];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        a[a<"G">(7244273268433015928L, var11).ordinal()] = (int)var0[12];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        a[a<"G">(7244876299038778328L, var11).ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        a[a<"G">(7244126031825803783L, var11).ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        a[a<"G">(7245447387401879367L, var11).ordinal()] = (int)var0[10];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        a[a<"G">(7244242103212183974L, var11).ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        a[a<"G">(7244711931314554522L, var11).ordinal()] = (int)var0[9];
                     } catch (NoSuchFieldError var14) {
                     }

                     return;
                  }
                  break;
               default:
                  var34[var10001] = var41;
                  if (var3 < var6) {
                     continue label141;
                  }

                  var5 = "xõ2¼Ô\u009a\u0018Y\u0001ë'VUöÎ%";
                  var6 = "xõ2¼Ô\u009a\u0018Y\u0001ë'VUöÎ%".length();
                  var3 = 0;
            }

            byte var36 = var3;
            var3 += 8;
            var7 = var5.substring(var36, var3).getBytes("ISO-8859-1");
            var34 = var0;
            var10001 = var4++;
            var37 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var39 = 0;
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
         case 0 -> 48;
         case 1 -> 5;
         case 2 -> 39;
         case 3 -> 59;
         case 4 -> 50;
         case 5 -> 42;
         case 6 -> 27;
         case 7 -> 11;
         case 8 -> 49;
         case 9 -> 34;
         case 10 -> 51;
         case 11 -> 47;
         case 12 -> 18;
         case 13 -> 44;
         case 14 -> 20;
         case 15 -> 54;
         case 16 -> 21;
         case 17 -> 46;
         case 18 -> 33;
         case 19 -> 37;
         case 20 -> 12;
         case 21 -> 52;
         case 22 -> 58;
         case 23 -> 17;
         case 24 -> 13;
         case 25 -> 19;
         case 26 -> 25;
         case 27 -> 29;
         case 28 -> 14;
         case 29 -> 28;
         case 30 -> 6;
         case 31 -> 9;
         case 32 -> 1;
         case 33 -> 26;
         case 34 -> 2;
         case 35 -> 35;
         case 36 -> 23;
         case 37 -> 36;
         case 38 -> 3;
         case 39 -> 4;
         case 40 -> 40;
         case 41 -> 22;
         case 42 -> 8;
         case 43 -> 0;
         case 44 -> 57;
         case 45 -> 61;
         case 46 -> 53;
         case 47 -> 38;
         case 48 -> 55;
         case 49 -> 62;
         case 50 -> 41;
         case 51 -> 7;
         case 52 -> 43;
         case 53 -> 31;
         case 54 -> 10;
         case 55 -> 60;
         case 56 -> 15;
         case 57 -> 32;
         case 58 -> 24;
         case 59 -> 56;
         case 60 -> 30;
         case 61 -> 45;
         case 62 -> 16;
         default -> 63;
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
      b[0] = "*znM";
      b[1] = "n{s*tP\u000e";
      b[2] = "\u001f^T\u000bI{\u0014QED(u\u001fZA\u001e";
      b[3] = "W@LK\\$\u0007]\n&\u0019\u0018W@LK\\$\u0007]\n";
      b[4] = "\u0016#O<\u001b\u0014F>\tQ{(\u0016#O<\u001b\u0014F>\t";
      b[5] = "#\f\u0014}TEs\u0011R\u0010\u000by#\f\u0014}TEs\u0011R";
      b[6] = "\\$)`r?\f9o\r\u0014\u0003\\$)`r?\f9o";
      b[7] = "\u000eWa0\u0000p^J']PL\u000eWa0\u0000p^J'";
      b[8] = "\u001d|\u0002'#\rMaDJD1\u001d|\u0002'#\rMaD";
      b[9] = "J{\u0011\u0011YY\u001afW|\u001b\fGb\u0001\u0007e\\\u0019/P\u0019\u0018ZJt\u0017|";
      b[10] = "&=\"=\u0001\u001fv dPo#&=\"=\u0001\u001fv d";
      b[11] = "v\u001dt|\u000eP&\u00002\u0011ulv\u001dt|\u000eP&\u00002";
      b[12] = "\u0018\u001e\u007f)h?H\u00039D\u0012\u0003\u0018\u001e\u007f)h?H\u00039";
      b[13] = "\u0007\rwl\u001bJW\u00101\u0001Gv\u0007\rwl\u001bJW\u00101";
      b[14] = "}9P$b\u0001-$\u0016I$=}9P$b\u0001-$\u0016";
      b[15] = "`rJ#0s0o\fNqO`rJ#0s0o\f";
      b[16] = "\u0006eet2)Vx#\u0019c\u0015\u0006eet2)Vx#";
      b[17] = "VQ\rD\u0019}\u0006LK)CAVQ\rD\u0019}\u0006LK";
      b[18] = "m\u0012nChQ=\u000f(.0mm\u0012nChQ=\u000f(";
      b[19] = "3]Kd\\\nc@\r\t\u001b63]Kd\\\nc@\r";
      b[20] = "1\u0002\u0003\u007f/\u0014a\u001fE\u0012Y(1\u0002\u0003\u007f/\u0014a\u001fE";
      b[21] = "7\u001bg\u0002yTg\u0006!o5h7\u001bg\u0002yTg\u0006!";
      b[22] = "\u0011xN`3FAe\b\rqz\u0011xN`3FAe\b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Rl.class.getClassLoader());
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
            var12 = b(171266732160282L, 0L);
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
            var23 = b(171266732160282L, 0L);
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
            var23 = b(171266732160282L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 196 && var8 != 231 && var8 != 'G' && var8 != 'r') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 214) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'G') {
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
         throw new RuntimeException("a/Rl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
