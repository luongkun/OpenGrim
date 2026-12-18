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
import lombok.Generated;

public class bN extends A7<Double, bN> {
   private kG K = kG.S;
   private String t = "";
   private static int T;
   private static final Object[] a = new Object[6];
   private static final String[] c = new String[6];

   public bN(N9 var1) {
      super(var1, 0.0);
   }

   public bN(xr var1, N9 var2) {
      super(var1, var2, 0.0);
   }

   public double x() {
      return this.K.mv();
   }

   public double s() {
      return this.K.m2();
   }

   public double L() {
      return this.K.mD();
   }

   public bN j(double var1) {
      this.K = this.K.X(var1);
      return this.A(this.f());
   }

   public bN B(double var1) {
      this.K = this.K.y(var1);
      return this.A(this.f());
   }

   public bN N(double var1) {
      this.K = this.K.h(var1);
      return this.A(this.f());
   }

   public bN P(String var1) {
      bN var10000;
      String var10001;
      label16: {
         try {
            var10000 = this;
            if (var1 == null) {
               var10001 = "";
               break label16;
            }
         } catch (Pl var2) {
            throw a(var2);
         }

         var10001 = var1;
      }

      var10000.t = var10001;
      return this;
   }

   public bN F(double var1) {
      return this.A(var1);
   }

   public bN t(double var1) {
      return this.n(this.K.t(var1));
   }

   public float O() {
      return this.f().floatValue();
   }

   public int c() {
      return this.f().intValue();
   }

   public long R() {
      return this.f().longValue();
   }

   protected Double t(Double var1) {
      return this.K.U(var1);
   }

   @Override
   protected CJQ j() {
      return new C0N(this.f());
   }

   @Override
   protected void r(CJQ var1) {
      this.t(var1.b());
   }

   @Generated
   public kG w() {
      return this.K;
   }

   @Generated
   public String R() {
      return this.t;
   }

   public static void C(int var0) {
      T = var0;
   }

   public static int T() {
      return T;
   }

   public static int v() {
      int var0 = T();
      return var0 == 0 ? 36 : 0;
   }

   static {
      long var0 = odd.dD(MethodHandles.lookup().lookupClass()) ^ 111164486683184L;
      a();
      if (b<"å">(8345808069550284743L, var0) == 0) {
         b<"å">(118, 8345742471654891409L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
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
         case 0 -> 7;
         case 1 -> 34;
         case 2 -> 37;
         case 3 -> 21;
         case 4 -> 3;
         case 5 -> 35;
         case 6 -> 12;
         case 7 -> 16;
         case 8 -> 48;
         case 9 -> 28;
         case 10 -> 49;
         case 11 -> 27;
         case 12 -> 59;
         case 13 -> 18;
         case 14 -> 10;
         case 15 -> 54;
         case 16 -> 52;
         case 17 -> 5;
         case 18 -> 25;
         case 19 -> 14;
         case 20 -> 4;
         case 21 -> 51;
         case 22 -> 29;
         case 23 -> 44;
         case 24 -> 20;
         case 25 -> 23;
         case 26 -> 9;
         case 27 -> 26;
         case 28 -> 40;
         case 29 -> 56;
         case 30 -> 62;
         case 31 -> 63;
         case 32 -> 45;
         case 33 -> 6;
         case 34 -> 32;
         case 35 -> 38;
         case 36 -> 47;
         case 37 -> 2;
         case 38 -> 33;
         case 39 -> 46;
         case 40 -> 57;
         case 41 -> 42;
         case 42 -> 0;
         case 43 -> 55;
         case 44 -> 43;
         case 45 -> 53;
         case 46 -> 15;
         case 47 -> 36;
         case 48 -> 41;
         case 49 -> 8;
         case 50 -> 1;
         case 51 -> 60;
         case 52 -> 19;
         case 53 -> 13;
         case 54 -> 58;
         case 55 -> 39;
         case 56 -> 11;
         case 57 -> 61;
         case 58 -> 22;
         case 59 -> 24;
         case 60 -> 17;
         case 61 -> 31;
         case 62 -> 50;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      a[0] = "|r\u000b;";
      a[1] = int.class;
      c[1] = "java/lang/Integer";
      a[2] = void.class;
      c[2] = "java/lang/Void";
      a[3] = ":\u001bu\u0010'b1\u0014d_Fl:\u001f`\u0005";
      a[4] = "\t*\u0001k4QI(\rQ\u00167\u0000$\u00024l]_1^#]\u000eG?\u0001;f[\u0007<\u0004Q";
      a[5] = "NdF\u0017M\u0006\u000efJ-Z`GjEH\u0015\n\u0018\u007f\u0019_$";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, bN.class.getClassLoader());
            a[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            a[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(263063045558438L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            a[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(263063045558438L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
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
            var23 = j(263063045558438L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Y' && var8 != 213 && var8 != 'S' && var8 != 198) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)a[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 229) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)a[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
