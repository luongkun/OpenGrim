package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;

public class Qf {
   private static final List<Qf> u = List.of(
      W()
         .K(1.02)
         .h(1.7, 7.9, 5.8, 4.5)
         .J(0.62, 1.0)
         .g(od.Z(179.0F, 179.0F, 179.0F, 255.0F), od.Z(32.0F, 32.0F, 32.0F, 255.0F), od.Z(37.0F, 37.0F, 37.0F, 255.0F), od.Z(49.0F, 49.0F, 49.0F, 255.0F))
         .k(1.0)
         .j(0.0)
         .l(0.0, 0.0)
         .m(0.0)
         .D(1.0)
         .b(),
      W()
         .K(1.4)
         .h(3.2, 9.1, 7.5, 5.8)
         .J(0.85, -0.72)
         .g(od.Z(0.0F, 255.0F, 255.0F, 255.0F), od.Z(255.0F, 0.0F, 255.0F, 255.0F), od.Z(0.0F, 255.0F, 0.0F, 255.0F), od.Z(0.0F, 0.0F, 255.0F, 255.0F))
         .k(1.2)
         .j(1.2)
         .l(1.0, -1.0)
         .m(0.5)
         .D(0.8)
         .b(),
      W()
         .K(1.15)
         .h(3.8, 10.2, 8.4, 6.7)
         .J(0.55, 0.72)
         .g(
            od.Z(255.0F, 255.0F, 255.0F, 255.0F),
            od.Z(255.0F, 255.0F, 255.0F, 255.0F),
            od.Z(255.0F, 255.0F, 255.0F, 255.0F),
            od.Z(255.0F, 255.0F, 255.0F, 255.0F)
         )
         .k(2.5)
         .j(0.5)
         .l(0.5, 0.5)
         .m(1.0)
         .D(0.5)
         .b(),
      W()
         .K(1.3)
         .h(4.1, 8.7, 9.2, 6.5)
         .J(0.42, 0.95)
         .g(od.Z(0.0F, 212.0F, 255.0F, 255.0F), od.Z(0.0F, 102.0F, 204.0F, 255.0F), od.Z(26.0F, 140.0F, 255.0F, 255.0F), od.Z(0.0F, 61.0F, 122.0F, 255.0F))
         .k(1.0)
         .j(0.9)
         .l(-0.5, 1.0)
         .m(0.3)
         .D(0.7)
         .b(),
      W()
         .K(1.7)
         .h(5.3, 7.2, 10.8, 8.1)
         .J(0.78, -0.55)
         .g(od.Z(57.0F, 255.0F, 20.0F, 255.0F), od.Z(0.0F, 255.0F, 65.0F, 255.0F), od.Z(127.0F, 255.0F, 0.0F, 255.0F), od.Z(13.0F, 255.0F, 146.0F, 255.0F))
         .k(1.3)
         .j(1.5)
         .l(0.8, -0.5)
         .m(0.7)
         .D(0.6)
         .b(),
      W()
         .K(1.1)
         .h(2.9, 12.3, 5.6, 7.4)
         .J(-0.82, 0.68)
         .g(od.Z(255.0F, 0.0F, 0.0F, 255.0F), od.Z(255.0F, 69.0F, 0.0F, 255.0F), od.Z(255.0F, 140.0F, 0.0F, 255.0F), od.Z(255.0F, 215.0F, 0.0F, 255.0F))
         .k(1.4)
         .j(1.8)
         .l(1.5, -0.8)
         .m(0.4)
         .D(0.9)
         .b()
   );
   private final double x;
   private final double o;
   private final double k;
   private final double G;
   private final double j;
   private final double y;
   private final double m;
   private final od p;
   private final od F;
   private final od K;
   private final od f;
   private final double S;
   private final double c;
   private final double Q;
   private final double h;
   private final double r;
   private final double A;
   private static final long a = odd.lE(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] d = new String[7];

   private Qf(Pt var1) {
      this.x = var1.o;
      this.o = var1.O;
      this.k = var1.H;
      this.G = var1.v;
      this.j = var1.Z;
      this.y = var1.F;
      this.m = var1.K;
      this.p = var1.n;
      this.F = var1.g;
      this.K = var1.T;
      this.f = var1.y;
      this.S = var1.q;
      this.c = var1.V;
      this.Q = var1.x;
      this.h = var1.M;
      this.r = var1.X;
      this.A = var1.t;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static Qf a(int var0) {
      long var1 = a ^ 33162456755786L;
      int[] var3 = a<"ó">(-6235591607231684714L, var1);

      label30: {
         int var10000;
         label29: {
            try {
               var10000 = var0;
               if (var3 == null) {
                  break label29;
               }

               if (var0 < 0) {
                  break label30;
               }
            } catch (IllegalArgumentException var6) {
               throw a<"ó">(var6, -6235667056369747343L, var1);
            }

            var10000 = var0;
         }

         try {
            if (var10000 < u.size()) {
               return u.get(var0);
            }
         } catch (IllegalArgumentException var5) {
            throw a<"ó">(var5, -6235667056369747343L, var1);
         }
      }

      try {
         u.size();
         throw new IllegalArgumentException((String)null);
      } catch (IllegalArgumentException var4) {
         throw a<"ó">(var4, -6235667056369747343L, var1);
      }
   }

   public static Pt W() {
      return new Pt();
   }

   public double X() {
      return this.x;
   }

   public double N() {
      return this.o;
   }

   public double m() {
      return this.k;
   }

   public double u() {
      return this.G;
   }

   public double b() {
      return this.j;
   }

   public double o() {
      return this.y;
   }

   public double g() {
      return this.m;
   }

   public od E() {
      return this.p;
   }

   public od O() {
      return this.F;
   }

   public od X() {
      return this.K;
   }

   public od F() {
      return this.f;
   }

   public double U() {
      return this.S;
   }

   public double e() {
      return this.c;
   }

   public double w() {
      return this.Q;
   }

   public double Y() {
      return this.h;
   }

   public double z() {
      return this.r;
   }

   public double x() {
      return this.A;
   }

   static {
      a();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 47;
         case 1 -> 27;
         case 2 -> 10;
         case 3 -> 29;
         case 4 -> 1;
         case 5 -> 0;
         case 6 -> 34;
         case 7 -> 54;
         case 8 -> 4;
         case 9 -> 32;
         case 10 -> 12;
         case 11 -> 57;
         case 12 -> 11;
         case 13 -> 37;
         case 14 -> 44;
         case 15 -> 28;
         case 16 -> 52;
         case 17 -> 63;
         case 18 -> 8;
         case 19 -> 33;
         case 20 -> 56;
         case 21 -> 39;
         case 22 -> 22;
         case 23 -> 20;
         case 24 -> 50;
         case 25 -> 9;
         case 26 -> 3;
         case 27 -> 30;
         case 28 -> 59;
         case 29 -> 26;
         case 30 -> 15;
         case 31 -> 24;
         case 32 -> 18;
         case 33 -> 7;
         case 34 -> 13;
         case 35 -> 25;
         case 36 -> 21;
         case 37 -> 45;
         case 38 -> 6;
         case 39 -> 38;
         case 40 -> 31;
         case 41 -> 48;
         case 42 -> 53;
         case 43 -> 61;
         case 44 -> 40;
         case 45 -> 16;
         case 46 -> 55;
         case 47 -> 46;
         case 48 -> 41;
         case 49 -> 51;
         case 50 -> 5;
         case 51 -> 35;
         case 52 -> 14;
         case 53 -> 2;
         case 54 -> 19;
         case 55 -> 23;
         case 56 -> 60;
         case 57 -> 49;
         case 58 -> 17;
         case 59 -> 58;
         case 60 -> 62;
         case 61 -> 43;
         case 62 -> 42;
         default -> 36;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "IV\u0006u";
      b[1] = "P~kcH}[qz,/}Vzzc\nPHxho\u0003\u007fNZea\u0003aNvrl";
      b[2] = "`\u001d:\\";
      b[3] = "2m";
      b[4] = "\u001e\u000eIL53\u0015\u0001X\u0003T=\u001e\n\\Y";
      b[5] = "+\bE\u000bUt{PTeB\u000b\"P\u001d_\u0016s'\u0011_\u0006+2*Z\u001cXS7k\u0018Ee";
      b[6] = "\u00036=\u0007WS_*y\u000e5i:|a\u0000\u0005YH8tC^9";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Qf.class.getClassLoader());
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

      String var6 = d[var4];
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
            var12 = b(307480868113887L, 0L);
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

      String var6 = d[var4];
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
            var23 = b(307480868113887L, 0L);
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
            var23 = b(307480868113887L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 'N' && var8 != 199 && var8 != 230) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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
         throw new RuntimeException("a/Qf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
