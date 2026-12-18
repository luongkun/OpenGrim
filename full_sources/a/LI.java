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

public record LI(
   double lB,
   double lU,
   double l8,
   double lX,
   double lC,
   double lF,
   double lH,
   double lo,
   double l9,
   double l7,
   double lP,
   double l5,
   double lu,
   double lj,
   double lO,
   double la
) {
   private static final long a = odd.jP(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   public static LI d(CJ5 var0) {
      long var1 = a ^ 19135564228601L;
      return new LI(
         a<"ú">(var0, -6121563124134081071L, var1),
         a<"ú">(var0, -6121637740357282866L, var1),
         a<"ú">(var0, -6122487550807279396L, var1),
         a<"ú">(var0, -6121838389107712071L, var1),
         a<"ú">(var0, -6121691367478484088L, var1),
         a<"ú">(var0, -6122072598071413310L, var1),
         a<"ú">(var0, -6122424567200515996L, var1),
         a<"ú">(var0, -6121207843513693939L, var1),
         a<"ú">(var0, -6122525748313692416L, var1),
         a<"ú">(var0, -6121924044622682700L, var1),
         a<"ú">(var0, -6121779023659953548L, var1),
         a<"ú">(var0, -6121103962786783711L, var1),
         0.0,
         0.0,
         0.0,
         1.0
      );
   }

   public static LI s(double var0, double var2, double var4, double var6) {
      double var8 = 1.0 / Math.tan(var0 * 0.5);
      return new LI(
         var8 / var2, 0.0, 0.0, 0.0, 0.0, var8, 0.0, 0.0, 0.0, 0.0, (var6 + var4) / (var4 - var6), 2.0 * var6 * var4 / (var4 - var6), 0.0, 0.0, -1.0, 0.0
      );
   }

   public static LI k(double var0, double var2, double var4, double var6, double var8, double var10) {
      return new LI(
         2.0 / (var2 - var0),
         0.0,
         0.0,
         -(var2 + var0) / (var2 - var0),
         0.0,
         2.0 / (var6 - var4),
         0.0,
         -(var6 + var4) / (var6 - var4),
         0.0,
         0.0,
         -2.0 / (var10 - var8),
         -(var10 + var8) / (var10 - var8),
         0.0,
         0.0,
         0.0,
         1.0
      );
   }

   public CFo G(double var1, double var3, double var5, double var7) {
      return new CFo(
         this.lB * var1 + this.lU * var3 + this.l8 * var5 + this.lX * var7,
         this.lC * var1 + this.lF * var3 + this.lH * var5 + this.lo * var7,
         this.l9 * var1 + this.l7 * var3 + this.lP * var5 + this.l5 * var7,
         this.lu * var1 + this.lj * var3 + this.lO * var5 + this.la * var7
      );
   }

   public LI M(LI var1) {
      return new LI(
         this.lB * var1.lB + this.lU * var1.lC + this.l8 * var1.l9 + this.lX * var1.lu,
         this.lB * var1.lU + this.lU * var1.lF + this.l8 * var1.l7 + this.lX * var1.lj,
         this.lB * var1.l8 + this.lU * var1.lH + this.l8 * var1.lP + this.lX * var1.lO,
         this.lB * var1.lX + this.lU * var1.lo + this.l8 * var1.l5 + this.lX * var1.la,
         this.lC * var1.lB + this.lF * var1.lC + this.lH * var1.l9 + this.lo * var1.lu,
         this.lC * var1.lU + this.lF * var1.lF + this.lH * var1.l7 + this.lo * var1.lj,
         this.lC * var1.l8 + this.lF * var1.lH + this.lH * var1.lP + this.lo * var1.lO,
         this.lC * var1.lX + this.lF * var1.lo + this.lH * var1.l5 + this.lo * var1.la,
         this.l9 * var1.lB + this.l7 * var1.lC + this.lP * var1.l9 + this.l5 * var1.lu,
         this.l9 * var1.lU + this.l7 * var1.lF + this.lP * var1.l7 + this.l5 * var1.lj,
         this.l9 * var1.l8 + this.l7 * var1.lH + this.lP * var1.lP + this.l5 * var1.lO,
         this.l9 * var1.lX + this.l7 * var1.lo + this.lP * var1.l5 + this.l5 * var1.la,
         this.lu * var1.lB + this.lj * var1.lC + this.lO * var1.l9 + this.la * var1.lu,
         this.lu * var1.lU + this.lj * var1.lF + this.lO * var1.l7 + this.la * var1.lj,
         this.lu * var1.l8 + this.lj * var1.lH + this.lO * var1.lP + this.la * var1.lO,
         this.lu * var1.lX + this.lj * var1.lo + this.lO * var1.l5 + this.la * var1.la
      );
   }

   public LI o(CJ5 var1) {
      long var2 = a ^ 101226944912884L;
      return a<"ú">(this, a<"X">(var1, 5838170447970238720L, var2), 5838636996890564389L, var2);
   }

   static {
      a();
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
         case 0 -> 37;
         case 1 -> 20;
         case 2 -> 24;
         case 3 -> 48;
         case 4 -> 15;
         case 5 -> 27;
         case 6 -> 42;
         case 7 -> 58;
         case 8 -> 13;
         case 9 -> 19;
         case 10 -> 39;
         case 11 -> 23;
         case 12 -> 16;
         case 13 -> 49;
         case 14 -> 6;
         case 15 -> 62;
         case 16 -> 26;
         case 17 -> 45;
         case 18 -> 25;
         case 19 -> 51;
         case 20 -> 28;
         case 21 -> 7;
         case 22 -> 2;
         case 23 -> 52;
         case 24 -> 56;
         case 25 -> 33;
         case 26 -> 10;
         case 27 -> 47;
         case 28 -> 35;
         case 29 -> 54;
         case 30 -> 14;
         case 31 -> 53;
         case 32 -> 32;
         case 33 -> 18;
         case 34 -> 34;
         case 35 -> 55;
         case 36 -> 8;
         case 37 -> 12;
         case 38 -> 0;
         case 39 -> 46;
         case 40 -> 59;
         case 41 -> 57;
         case 42 -> 36;
         case 43 -> 5;
         case 44 -> 17;
         case 45 -> 11;
         case 46 -> 9;
         case 47 -> 30;
         case 48 -> 44;
         case 49 -> 1;
         case 50 -> 41;
         case 51 -> 60;
         case 52 -> 21;
         case 53 -> 40;
         case 54 -> 63;
         case 55 -> 4;
         case 56 -> 38;
         case 57 -> 31;
         case 58 -> 29;
         case 59 -> 22;
         case 60 -> 3;
         case 61 -> 61;
         case 62 -> 50;
         default -> 43;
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
      b[0] = ";\u001ff-*";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "\u001b-\u0005\u0007";
      b[3] = "kx/3*U`w>|K[k|:&";
      b[4] = ".\u0012\u001f\u0002d\u000b(TL\u0012\u0001\t\u0017TF\u000em\u001dr\u0014F\r\u0001\\mPK\u000boZ+\u0003[n";
      b[5] = "\u0002e1\u007f\f\u0000Be2\u001304>=8+\n_\u0002`<*\u000fe";
      b[6] = "[%7<l'\u001b%4PP2g}>hjx[ :ioB";
      b[7] = "\u001cM#$\u000b/\\M H7+ \u0015*p\rp\u001cH.q\bJ";
      b[8] = "dRtU;;$Rw9\u0007gX\n}\u0001=ddWy\u00008^";
      b[9] = "H&\u0005~\u007f\u0012\b&\u0006\u0012COt~\f*yMH#\b+|w";
      b[10] = "w%~Z=N7%}6\u0001\u0011K}w\u000e;\u0011w s\u000f>+";
      b[11] = "xbI\u0016G/8bJz{\u0003D:@BApxgDCDJ";
      b[12] = "-WIs\u000f`mWJ\u001f3Y\u0011\u000f@'\t?-RD&\f\u0005";
      b[13] = "2\u001d\u0007u;\r4[Te^&\u000b^E!2\u0006eX\u0003r\"c2\u001d\u0007u;\r4[Te^";
      b[14] = "k]\u0018Ib_+]\u001b%^gW\u0005\u0011\u001dd\u0000kX\u0015\u001ca:";
      b[15] = ",M\u0007):|lM\u0004E\u0006A\u0010\u0015\u000e}<#,H\n|9\u0019";
      b[16] = "Mp\f]G\u001a\rp\u000f1{\u0011q(\u0005\tAEMu\u0001\bD\u007f";
      b[17] = "(\u000b=\n ch\u000b>f\u001c{\u0014S4^&<(\u000e0_#\u0006";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, LI.class.getClassLoader());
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
            var12 = b(260287869095247L, 0L);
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
            var23 = b(260287869095247L, 0L);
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
            var23 = b(260287869095247L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'p' && var8 != 'Y' && var8 != 217 && var8 != 246) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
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
         throw new RuntimeException("a/LI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
