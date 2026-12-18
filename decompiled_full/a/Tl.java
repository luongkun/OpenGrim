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
class Tl {
   static final int[] R;
   private static final Object[] a = new Object[19];
   private static final String[] b = new String[19];

   static {
      long var11 = odd.FT(MethodHandles.lookup().lookupClass()) ^ 11347195887471L;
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
      String var5 = "áUîyÎ-Âóy\u001e¨à\u009eòÞt=ÖG:\u0017Ô>\u001f2\u0003È\u0012^ðòUtJ\u009b#\u0017µÙ'þ\u0003\u008cK\u0085\u000eF\bð`\u0088äs*±r\u0004\u008eÊ¦¶me{";
      int var6 = "áUîyÎ-Âóy\u001e¨à\u009eòÞt=ÖG:\u0017Ô>\u001f2\u0003È\u0012^ðòUtJ\u009b#\u0017µÙ'þ\u0003\u008cK\u0085\u000eF\bð`\u0088äs*±r\u0004\u008eÊ¦¶me{"
         .length();
      byte var3 = 0;

      label117:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var30 = var0;
         var10001 = var4++;
         long var33 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var35 = -1;

         while (true) {
            long var8 = var33;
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
            long var37 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var35) {
               case 0:
                  var30[var10001] = var37;
                  if (var3 >= var6) {
                     R = new int[a<"A">(-1014705016243139987L, var11).length];

                     try {
                        R[a<"Õ">(-1014562297798346240L, var11).ordinal()] = 1;
                     } catch (NoSuchFieldError var28) {
                     }

                     try {
                        R[a<"Õ">(-1015154659011784532L, var11).ordinal()] = 2;
                     } catch (NoSuchFieldError var27) {
                     }

                     try {
                        R[a<"Õ">(-1015556922124946084L, var11).ordinal()] = 3;
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        R[a<"Õ">(-1015328311471775235L, var11).ordinal()] = 4;
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        R[a<"Õ">(-1015376179810856655L, var11).ordinal()] = 5;
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        R[a<"Õ">(-1013735500546099952L, var11).ordinal()] = (int)var0[8];
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        R[a<"Õ">(-1013731617456248694L, var11).ordinal()] = (int)var0[4];
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        R[a<"Õ">(-1015253612583249531L, var11).ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        R[a<"Õ">(-1015065152038669354L, var11).ordinal()] = (int)var0[9];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        R[a<"Õ">(-1015444333576440779L, var11).ordinal()] = (int)var0[7];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        R[a<"Õ">(-1014583809176503116L, var11).ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        R[a<"Õ">(-1014745276237655152L, var11).ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        R[a<"Õ">(-1013843017035169346L, var11).ordinal()] = (int)var0[5];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        R[a<"Õ">(-1015113871933550713L, var11).ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        R[a<"Õ">(-1014500434134315988L, var11).ordinal()] = (int)var0[6];
                     } catch (NoSuchFieldError var14) {
                     }

                     return;
                  }
                  break;
               default:
                  var30[var10001] = var37;
                  if (var3 < var6) {
                     continue label117;
                  }

                  var5 = "O¶\u0003Zó¥ô\u0088_ä·0\u009bo\u0095ù";
                  var6 = "O¶\u0003Zó¥ô\u0088_ä·0\u009bo\u0095ù".length();
                  var3 = 0;
            }

            byte var32 = var3;
            var3 += 8;
            var7 = var5.substring(var32, var3).getBytes("ISO-8859-1");
            var30 = var0;
            var10001 = var4++;
            var33 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var35 = 0;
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
         case 0 -> 43;
         case 1 -> 59;
         case 2 -> 7;
         case 3 -> 41;
         case 4 -> 46;
         case 5 -> 35;
         case 6 -> 54;
         case 7 -> 12;
         case 8 -> 2;
         case 9 -> 29;
         case 10 -> 16;
         case 11 -> 57;
         case 12 -> 48;
         case 13 -> 27;
         case 14 -> 44;
         case 15 -> 38;
         case 16 -> 19;
         case 17 -> 18;
         case 18 -> 61;
         case 19 -> 42;
         case 20 -> 9;
         case 21 -> 21;
         case 22 -> 10;
         case 23 -> 24;
         case 24 -> 20;
         case 25 -> 1;
         case 26 -> 25;
         case 27 -> 62;
         case 28 -> 5;
         case 29 -> 45;
         case 30 -> 60;
         case 31 -> 63;
         case 32 -> 40;
         case 33 -> 50;
         case 34 -> 15;
         case 35 -> 26;
         case 36 -> 31;
         case 37 -> 11;
         case 38 -> 32;
         case 39 -> 37;
         case 40 -> 13;
         case 41 -> 17;
         case 42 -> 56;
         case 43 -> 33;
         case 44 -> 28;
         case 45 -> 8;
         case 46 -> 51;
         case 47 -> 58;
         case 48 -> 22;
         case 49 -> 34;
         case 50 -> 47;
         case 51 -> 3;
         case 52 -> 23;
         case 53 -> 49;
         case 54 -> 30;
         case 55 -> 0;
         case 56 -> 36;
         case 57 -> 4;
         case 58 -> 53;
         case 59 -> 39;
         case 60 -> 6;
         case 61 -> 52;
         case 62 -> 14;
         default -> 55;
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
      a[0] = "SBIy";
      a[1] = "8;OyH\u001bX";
      a[2] = "\u0018y\r;{$\u0013v\u001ct\u001a*\u0018}\u0018.";
      a[3] = "\u0004'iY\f\u0016\u000e&c4v|\u0004'iY\f\u0016\u000e&c";
      a[4] = "Ri\u0019CY\u0019Xh\u0013.\u001d\u001aW{\u0019Uc\u0001VgEK\b\bKht";
      a[5] = "9Vn/nB3WdB\u0015(9Vn/nB3Wd";
      a[6] = "u0<DE(\u007f16)'Bu0<DE(\u007f16";
      a[7] = "\u0007s5,VM\rr?A\n'\u0007s5,VM\rr?";
      a[8] = "\u0012~\u001b\u0006ij\u0018\u007f\u0011k\t\u0000\u0012~\u001b\u0006ij\u0018\u007f\u0011";
      a[9] = "R\u0000\u0015E~BX\u0001\u001f()(R\u0000\u0015E~BX\u0001\u001f";
      a[10] = "\u0012T8t5C\u0018U2\u0019p)\u0012T8t5C\u0018U2";
      a[11] = "}\u000fY78cw\u000eSZs\t}\u000fY78cw\u000eS";
      a[12] = "\u00125J\u0007\u0015$\u00184@jcN\u00125J\u0007\u0015$\u00184@";
      a[13] = "\n\b^Ws'\u0000\tT:\"M\n\b^Ws'\u0000\tT";
      a[14] = "J7\u000b+f'@6\u0001F,MJ7\u000b+f'@6\u0001";
      a[15] = "I' |aiC&*\u0011:\u0003I' |aiC&*";
      a[16] = "tWfz\u0005I~Vl\u0017U#tWfz\u0005I~Vl";
      a[17] = "O5!'B\u0003E4+J&iO5!'B\u0003E4+";
      a[18] = "H\ra9\u00157B\fkTp]H\ra9\u00157B\fk";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4], false, Tl.class.getClassLoader());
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
            var12 = b(180434018956121L, 0L);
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
            var23 = b(180434018956121L, 0L);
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
            var23 = b(180434018956121L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'N' && var8 != 'B' && var8 != 213 && var8 != 'Q') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'N') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("a/Tl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
