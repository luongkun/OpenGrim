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

public record NU(pL Xm, double rY, double rk, double rA, double rG, double rp, double rl, boolean rt) implements FO {
   public static final double R = 1.5;
   private static final long a = odd.oQ(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[15];
   private static final String[] f = new String[15];

   public NU(pL Xm, double rY, double rk, double rA, double rG, double rp, double rl, boolean rt) {
      long var15 = a ^ 11515098611303L;
      super();
      Objects.requireNonNull(Xm, null);
      b<"ö">(null, rY, -7671654812240740746L, var15);
      b<"ö">(null, rk, -7671654812240740746L, var15);
      b<"ö">(null, rA, -7671523043447189934L, var15);
      b<"ö">(null, rG, -7671523043447189934L, var15);
      rp = b<"ö">(null, rp, -7671694921625561122L, var15);
      rl = b<"ö">(null, rl, -7671654812240740746L, var15);
      this.Xm = Xm;
      this.rY = rY;
      this.rk = rk;
      this.rA = rA;
      this.rG = rG;
      this.rp = rp;
      this.rl = rl;
      this.rt = rt;
   }

   @Override
   public ls l() {
      long var1 = a ^ 44489276671098L;
      return new ls(
         b<"y">(this, 8040259891644030813L, var1),
         b<"y">(this, 8040399899016321700L, var1),
         b<"y">(this, 8040403234452357224L, var1),
         b<"y">(this, 8040850981936030180L, var1)
      );
   }

   public double rd() {
      long var1 = a ^ 4638493371595L;
      return b<"y">(this.Xm, -4096105924780350092L, var1) - this.rY;
   }

   public double rm() {
      long var1 = a ^ 102714803832432L;
      return b<"y">(this.Xm, 7898858810772505089L, var1) - this.rk;
   }

   public double rb() {
      long var1 = a ^ 90427059306084L;
      return b<"y">(this.Xm, 6163426043263236059L, var1) + this.rY;
   }

   public double rc() {
      long var1 = a ^ 12518878038274L;
      return b<"y">(this.Xm, 7128129712109210995L, var1) + this.rk;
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
         case 0 -> 63;
         case 1 -> 18;
         case 2 -> 52;
         case 3 -> 10;
         case 4 -> 7;
         case 5 -> 6;
         case 6 -> 36;
         case 7 -> 55;
         case 8 -> 23;
         case 9 -> 1;
         case 10 -> 49;
         case 11 -> 54;
         case 12 -> 46;
         case 13 -> 44;
         case 14 -> 17;
         case 15 -> 59;
         case 16 -> 22;
         case 17 -> 41;
         case 18 -> 20;
         case 19 -> 57;
         case 20 -> 27;
         case 21 -> 29;
         case 22 -> 4;
         case 23 -> 11;
         case 24 -> 42;
         case 25 -> 2;
         case 26 -> 28;
         case 27 -> 33;
         case 28 -> 32;
         case 29 -> 53;
         case 30 -> 19;
         case 31 -> 34;
         case 32 -> 26;
         case 33 -> 31;
         case 34 -> 12;
         case 35 -> 48;
         case 36 -> 14;
         case 37 -> 35;
         case 38 -> 21;
         case 39 -> 58;
         case 40 -> 43;
         case 41 -> 8;
         case 42 -> 3;
         case 43 -> 37;
         case 44 -> 40;
         case 45 -> 62;
         case 46 -> 38;
         case 47 -> 50;
         case 48 -> 61;
         case 49 -> 24;
         case 50 -> 0;
         case 51 -> 47;
         case 52 -> 39;
         case 53 -> 56;
         case 54 -> 45;
         case 55 -> 60;
         case 56 -> 5;
         case 57 -> 25;
         case 58 -> 13;
         case 59 -> 51;
         case 60 -> 16;
         case 61 -> 9;
         case 62 -> 15;
         default -> 30;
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
      c[0] = "@9V\u0003";
      c[1] = double.class;
      f[1] = "java/lang/Double";
      c[2] = "I1?\u0014";
      c[3] = "-A\u007ft";
      c[4] = "\u001be\u0013\u0019]p\u0010j\u0002V h\u0003m\u000b\u001f";
      c[5] = "W\u0012\"c\u0006|\\\u001d3,grW\u00167v";
      c[6] = "f.tP/\u00146ibih\u0019_h`\u0016)A/+}\u000b\u0016";
      c[7] = "\u001dNzJ S\u0019GrP\u001b\u0018O+fTd]A[%Iyb";
      c[8] = "w{^^\u0000EsrVD;\u000e+\u001eB@DK+n\u0001]Yt";
      c[9] = "\u0001do5\u0006l\u0005mg/='R\u0001s+Bb]q06_]";
      c[10] = "k9P\u0006x+6.PV\t!Qg\\Ved*`\u000bZ1Y)%H\u0004l)j8U;q .cRK2=3\\";
      c[11] = "/>?UQ7r)?\u0005 )\u0015`3\u0005Lxngd\t\u0018Em\"'WE5.?:hX<jd=\u0018\u001b!w[";
      c[12] = "?q 5\u0002Ho66\fE4\u000674s\u0004\u001dvt)n;";
      c[13] = "\u001b;(kwUF,(;\u0006L!e$;j\u001aZbs7>'Y'0icW\u001a:-V~^^a*&=CC^";
      c[14] = "\u001d\u001e6\u0015\u0014)\u0019\u0017>\u000f/bH{*\u000bP'A\u000bi\u0016M\u0018";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, NU.class.getClassLoader());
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
            var12 = f(380497511421460L, 0L);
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
            var23 = f(380497511421460L, 0L);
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
            var23 = f(380497511421460L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 'Y' && var8 != 't' && var8 != 'q') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 246) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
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
         throw new RuntimeException("a/NU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
