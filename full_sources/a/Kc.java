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
class Kc {
   static final int[] L;
   static final int[] b;
   private static final Object[] a = new Object[22];
   private static final String[] c = new String[22];

   static {
      long var11 = odd.uW(MethodHandles.lookup().lookupClass()) ^ 115227081654426L;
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
      String var5 = "OÎ\u0004@\u0002ÜLØ\u0097Á\u001aú\u0085\u0092W¦";
      int var6 = "OÎ\u0004@\u0002ÜLØ\u0097Á\u001aú\u0085\u0092W¦".length();
      byte var3 = 0;

      label119:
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
                     b = new int[a<"u">(-4319549298149028486L, var11).length];

                     try {
                        b[a<"A">(-4320026317703071683L, var11).ordinal()] = 1;
                     } catch (NoSuchFieldError var28) {
                     }

                     try {
                        b[a<"A">(-4320520417130701428L, var11).ordinal()] = 2;
                     } catch (NoSuchFieldError var27) {
                     }

                     try {
                        b[a<"A">(-4319949096418953510L, var11).ordinal()] = 3;
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        b[a<"A">(-4320101189797301044L, var11).ordinal()] = 4;
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        b[a<"A">(-4319719430325296291L, var11).ordinal()] = 5;
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        b[a<"A">(-4321040709944223504L, var11).ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var23) {
                     }

                     L = new int[a<"u">(-4320967453349810612L, var11).length];

                     try {
                        L[a<"A">(-4320299941131415076L, var11).ordinal()] = 1;
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        L[a<"A">(-4320208069149310797L, var11).ordinal()] = 2;
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        L[a<"A">(-4319759003554581083L, var11).ordinal()] = 3;
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        L[a<"A">(-4320375985310935483L, var11).ordinal()] = 4;
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        L[a<"A">(-4320592238395140122L, var11).ordinal()] = 5;
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        L[a<"A">(-4321172559940465628L, var11).ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        L[a<"A">(-4320257528424637540L, var11).ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        L[a<"A">(-4320471144323955873L, var11).ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        L[a<"A">(-4319598045284987315L, var11).ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var14) {
                     }

                     return;
                  }
                  break;
               default:
                  var30[var10001] = var37;
                  if (var3 < var6) {
                     continue label119;
                  }

                  var5 = "òPÞ\u00936È\u009b·g¼=«x[LÉ";
                  var6 = "òPÞ\u00936È\u009b·g¼=«x[LÉ".length();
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
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 53;
         case 1 -> 49;
         case 2 -> 57;
         case 3 -> 10;
         case 4 -> 45;
         case 5 -> 20;
         case 6 -> 25;
         case 7 -> 15;
         case 8 -> 24;
         case 9 -> 31;
         case 10 -> 8;
         case 11 -> 3;
         case 12 -> 46;
         case 13 -> 44;
         case 14 -> 11;
         case 15 -> 9;
         case 16 -> 54;
         case 17 -> 13;
         case 18 -> 36;
         case 19 -> 43;
         case 20 -> 52;
         case 21 -> 23;
         case 22 -> 0;
         case 23 -> 48;
         case 24 -> 50;
         case 25 -> 41;
         case 26 -> 27;
         case 27 -> 40;
         case 28 -> 59;
         case 29 -> 51;
         case 30 -> 2;
         case 31 -> 42;
         case 32 -> 38;
         case 33 -> 62;
         case 34 -> 16;
         case 35 -> 39;
         case 36 -> 19;
         case 37 -> 60;
         case 38 -> 29;
         case 39 -> 47;
         case 40 -> 33;
         case 41 -> 4;
         case 42 -> 6;
         case 43 -> 5;
         case 44 -> 17;
         case 45 -> 58;
         case 46 -> 56;
         case 47 -> 63;
         case 48 -> 55;
         case 49 -> 7;
         case 50 -> 61;
         case 51 -> 1;
         case 52 -> 18;
         case 53 -> 26;
         case 54 -> 12;
         case 55 -> 30;
         case 56 -> 22;
         case 57 -> 21;
         case 58 -> 35;
         case 59 -> 34;
         case 60 -> 14;
         case 61 -> 32;
         case 62 -> 28;
         default -> 37;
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
      a[0] = "@T*\u007f";
      a[1] = "~+w!\u0011\u0015\u001e";
      a[2] = "N2;_";
      a[3] = "\f\u0007{\u00074Tl";
      a[4] = "?*B>)g4%SqHi?.W+";
      a[5] = "M\u0007q<y\u0017\u0017Q}\rBr.yPZOe:b\u000f42VEL0ndZ";
      a[6] = "\u0000[\u000fjW)Z\r\u0003[[\u007f]\u001f\u001c %/SSL>\u001fv_\u001eM[";
      a[7] = ":a:xW\u0013\u007fr!%0=\u0003&# \u000f\u0017`c0;R";
      a[8] = "P\u0015A\u0002tS\nCM3O63k`d\\-&lc3?U\u0017\u001dM\fe\u0003\u001b";
      a[9] = ",lkDy\u001av:guFcI\u0018Ou2\u001ckdgJhJg";
      a[10] = "zK\u0015\u000f?_?X\u000eRXyC\f\fWg[ I\u001fL:";
      a[11] = "\u00100\u001c=\r\u001fJf\u0010\f9}lQ+@(moU/V\u007f\u0019\u0010wS~@CF{";
      a[12] = "8Ds4h2}Whi\u000f:\u0001\u0003jl06bFywm";
      a[13] = "mwH$\u000e\u000b7!D\u00155n\u000e\tiB0s\u000b\b6,EJe<\tv\u0013F";
      a[14] = "%<[cdq\u007fjWR_\u0014FBz\u0005K\u0016\u001c<\u001c,'<#fJ ";
      a[15] = "%*$<-(\u007f|(\r\u0007^S^\rA\u0018HZ\u0013c4!&n,9b-";
      a[16] = "\u0007\u0014F-P.B\u0007]p7\u0013>S_u\b*]\u0016LnU";
      a[17] = "rdr)\u001b\u001d(2~\u00182z\u0002\u0016A\u0018P\u001b5l~'\nM9";
      a[18] = "W\fO\u00005P\u0012\u001fT]RM\u0007\u0016UR)3T\u0016GGi\u000e\u001c\u0019TOR";
      a[19] = "VD.X\b\u0015\f\u0012\"i\"c 0\u00074\"*VD.X\b\u0015\f\u0012\"";
      a[20] = ".}iY\r;knr\u0004j\b\u0017:p\u0001U?t\u007fc\u001a\b";
      a[21] = "\u0017eSC*jRvH\u001eMi.\"J\u001brnMgY\u0000/";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Kc.class.getClassLoader());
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
            var12 = b(315721577630490L, 0L);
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
            a[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(315721577630490L, 0L);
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
            var23 = b(315721577630490L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 217 && var8 != 201 && var8 != 'A' && var8 != 221) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'A') {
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
         throw new RuntimeException("a/Kc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
