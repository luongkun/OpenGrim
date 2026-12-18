package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public record By(pL aL, pL au, pL a0, pL aT, double pP) implements FO {
   public static final double M = 1.5;
   private static final long a = odd.sQ(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[13];
   private static final String[] f = new String[13];

   public By(pL aL, pL au, pL a0, pL aT, double pP) {
      long var7 = a ^ 18083164703750L;
      super();
      Objects.requireNonNull(aL, null);
      Objects.requireNonNull(au, null);
      Objects.requireNonNull(a0, null);
      Objects.requireNonNull(aT, null);
      pP = b<"A">(null, pP, 162764255509672521L, var7);
      this.aL = aL;
      this.au = au;
      this.a0 = a0;
      this.aT = aT;
      this.pP = pP;
   }

   @Override
   public ls l() {
      long var1 = a ^ 18341486502353L;
      return new ls(
         b<"ô">(this, 8040847699749838551L, var1),
         b<"ô">(this, 8040335905249211092L, var1),
         b<"ô">(this, 8040103111152906384L, var1),
         b<"ô">(this, 8040555617895034724L, var1)
      );
   }

   public double p() {
      long var1 = a ^ 94390464887137L;
      return Math.min(
         Math.min(b<"ô">(this.aL, -637573624179010361L, var1), b<"ô">(this.au, -637573624179010361L, var1)),
         Math.min(b<"ô">(this.a0, -637573624179010361L, var1), b<"ô">(this.aT, -637573624179010361L, var1))
      );
   }

   public double p_() {
      long var1 = a ^ 68118359363789L;
      return Math.min(
         Math.min(b<"ô">(this.aL, 2200475100126793001L, var1), b<"ô">(this.au, 2200475100126793001L, var1)),
         Math.min(b<"ô">(this.a0, 2200475100126793001L, var1), b<"ô">(this.aT, 2200475100126793001L, var1))
      );
   }

   public double pF() {
      long var1 = a ^ 95664294003965L;
      return Math.max(
         Math.max(b<"ô">(this.aL, -3838508394360805029L, var1), b<"ô">(this.au, -3838508394360805029L, var1)),
         Math.max(b<"ô">(this.a0, -3838508394360805029L, var1), b<"ô">(this.aT, -3838508394360805029L, var1))
      );
   }

   public double P() {
      long var1 = a ^ 88479104666310L;
      return Math.max(
         Math.max(b<"ô">(this.aL, 4936725833162168098L, var1), b<"ô">(this.au, 4936725833162168098L, var1)),
         Math.max(b<"ô">(this.a0, 4936725833162168098L, var1), b<"ô">(this.aT, 4936725833162168098L, var1))
      );
   }

   static {
      b();
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 47;
         case 1 -> 43;
         case 2 -> 58;
         case 3 -> 0;
         case 4 -> 54;
         case 5 -> 57;
         case 6 -> 1;
         case 7 -> 5;
         case 8 -> 60;
         case 9 -> 37;
         case 10 -> 59;
         case 11 -> 6;
         case 12 -> 9;
         case 13 -> 55;
         case 14 -> 50;
         case 15 -> 32;
         case 16 -> 31;
         case 17 -> 10;
         case 18 -> 51;
         case 19 -> 46;
         case 20 -> 26;
         case 21 -> 13;
         case 22 -> 20;
         case 23 -> 12;
         case 24 -> 14;
         case 25 -> 2;
         case 26 -> 40;
         case 27 -> 8;
         case 28 -> 48;
         case 29 -> 61;
         case 30 -> 19;
         case 31 -> 3;
         case 32 -> 53;
         case 33 -> 36;
         case 34 -> 16;
         case 35 -> 39;
         case 36 -> 22;
         case 37 -> 34;
         case 38 -> 23;
         case 39 -> 17;
         case 40 -> 29;
         case 41 -> 63;
         case 42 -> 30;
         case 43 -> 56;
         case 44 -> 44;
         case 45 -> 15;
         case 46 -> 4;
         case 47 -> 41;
         case 48 -> 38;
         case 49 -> 33;
         case 50 -> 52;
         case 51 -> 35;
         case 52 -> 62;
         case 53 -> 28;
         case 54 -> 18;
         case 55 -> 24;
         case 56 -> 25;
         case 57 -> 7;
         case 58 -> 11;
         case 59 -> 49;
         case 60 -> 27;
         case 61 -> 42;
         case 62 -> 45;
         default -> 21;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      c[0] = "[aI0";
      c[1] = double.class;
      f[1] = "java/lang/Double";
      c[2] = "\u0013LTq";
      c[3] = "{I0+";
      c[4] = "3\"Xt/48-I;R,+*@r";
      c[5] = "VSd\u0018Fr]\\uW'|VWq\r";
      c[6] = "%{\u0005o[L(aATU\t\u0019 \u0002l\u0016FbaH>O4";
      c[7] = "\u0019C\u000f\u001dMlPX\u001a\u001b0f \u0006R\u001b\rl[G\u0018IT\u001e";
      c[8] = "vN\u0014\u0001\u000b}?U\u0001\u0007vw\u00182J\u0005N2=I\u000bO\u001ckO";
      c[9] = "fnZ+b\u000b,z_*Z\u001f\\0\u000f}*Mda\u00051 se1\\p(\b${\u000e)ZJf3Y?!\u000b,a\u0000M";
      c[10] = "\bzc\u0005\u0010\u0013\u0005`'>\u001e'4!d\u0006]\u0019O`.T\u0004k";
      c[11] = "O45*\u0003\u0012\u0006/ ,~8vqh,C\u0012\r0\"~\u001a`";
      c[12] = "\nd\u000f/K}C\u007f\u001a)6w}\u0018Q+\u000e2Ac\u0010a\\k3";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, By.class.getClassLoader());
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(376359190903467L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(376359190903467L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(376359190903467L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 233 && var8 != 246 && var8 != 234 && var8 != 207) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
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
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 234) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/By" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
