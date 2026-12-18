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

public class bJ extends A7<D0, bJ> {
   private kG Z = kG.S;
   private String O = "";
   private static int[] K;
   private static final long a = odd.gD(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[12];
   private static final String[] d = new String[12];

   public bJ(N9 var1) {
      super(var1, D0.S);
   }

   public bJ(xr var1, N9 var2) {
      super(var1, var2, D0.S);
   }

   public D0 P() {
      return this.f();
   }

   public double n() {
      return this.f().qv();
   }

   public double O() {
      return this.f().q2();
   }

   public double u() {
      return this.Z.mv();
   }

   public double w() {
      return this.Z.m2();
   }

   public double S() {
      return this.Z.mD();
   }

   public bJ E(double var1) {
      this.Z = this.Z.X(var1);
      return this.A(this.f());
   }

   public bJ S(double var1) {
      this.Z = this.Z.y(var1);
      return this.A(this.f());
   }

   public bJ O(double var1) {
      this.Z = this.Z.h(var1);
      return this.A(this.f());
   }

   public bJ E(String var1) {
      long var2 = a ^ 37035053219971L;
      String[] var4 = b<"Æ">(1696623143109606110L, var2);

      bJ var10000;
      String var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var1;
               if (var4 != null) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var5) {
               throw b<"Æ">(var5, 1696680232232663087L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = "";
      }

      var10000.O = var10001;
      return this;
   }

   public bJ h(double var1, double var3) {
      return this.A(new D0(var1, var3));
   }

   public bJ s(double var1) {
      return this.A(this.f().A(var1));
   }

   public bJ m(double var1) {
      return this.A(this.f().F(var1));
   }

   public bJ b(double var1, double var3) {
      return this.n(new D0(this.Z.t(var1), this.Z.t(var3)));
   }

   public boolean c(double var1) {
      return this.f().q(var1);
   }

   public double l() {
      return J1.P(this.n(), this.O());
   }

   public int E() {
      return J1.l((int)Math.ceil(this.n()), (int)Math.floor(this.O()));
   }

   public long b() {
      return this.E();
   }

   public float T() {
      return (float)this.l();
   }

   public double t() {
      return this.f().qo();
   }

   public float s(int var1) {
      return (float)this.f().n(var1);
   }

   public int L(int var1) {
      return (int)this.f().n(var1);
   }

   public long u(int var1) {
      return (long)this.f().n(var1);
   }

   protected D0 T(D0 var1) {
      return new D0(this.Z.U(var1.qv()), this.Z.U(var1.q2()));
   }

   @Override
   protected CJQ j() {
      return this.f().d();
   }

   @Override
   protected void r(CJQ var1) {
      D0 var2 = this.f().A(var1);
      this.b(var2.qv(), var2.q2());
   }

   @Generated
   public kG a() {
      return this.Z;
   }

   @Generated
   public String T() {
      return this.O;
   }

   public static void I(int[] var0) {
      K = var0;
   }

   public static int[] Q() {
      return K;
   }

   static {
      long var0 = a ^ 55231633023791L;
      d();
      if (b<"Æ">(-853601451848772264L, var0) == null) {
         b<"Æ">(new int[4], -853664582366731921L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 42;
         case 1 -> 54;
         case 2 -> 28;
         case 3 -> 14;
         case 4 -> 4;
         case 5 -> 23;
         case 6 -> 21;
         case 7 -> 51;
         case 8 -> 50;
         case 9 -> 56;
         case 10 -> 11;
         case 11 -> 55;
         case 12 -> 8;
         case 13 -> 52;
         case 14 -> 10;
         case 15 -> 53;
         case 16 -> 5;
         case 17 -> 45;
         case 18 -> 38;
         case 19 -> 34;
         case 20 -> 3;
         case 21 -> 24;
         case 22 -> 35;
         case 23 -> 59;
         case 24 -> 29;
         case 25 -> 41;
         case 26 -> 31;
         case 27 -> 25;
         case 28 -> 49;
         case 29 -> 63;
         case 30 -> 16;
         case 31 -> 12;
         case 32 -> 62;
         case 33 -> 33;
         case 34 -> 30;
         case 35 -> 39;
         case 36 -> 43;
         case 37 -> 1;
         case 38 -> 19;
         case 39 -> 47;
         case 40 -> 7;
         case 41 -> 20;
         case 42 -> 0;
         case 43 -> 17;
         case 44 -> 48;
         case 45 -> 6;
         case 46 -> 46;
         case 47 -> 61;
         case 48 -> 36;
         case 49 -> 27;
         case 50 -> 32;
         case 51 -> 44;
         case 52 -> 15;
         case 53 -> 22;
         case 54 -> 57;
         case 55 -> 2;
         case 56 -> 40;
         case 57 -> 37;
         case 58 -> 9;
         case 59 -> 58;
         case 60 -> 13;
         case 61 -> 18;
         case 62 -> 26;
         default -> 60;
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

   private static void d() {
      c[0] = "C8ak";
      c[1] = "X\f\u0004W";
      c[2] = "tKai";
      c[3] = "\u0003\u000b\u0016\u000b\u000fIv+\u001d\u0004\u001e\u0006\u000b3\u000e\u0003\u0017Oc";
      c[4] = "\u0001\u001f";
      c[5] = "A`";
      c[6] = void.class;
      d[6] = "java/lang/Void";
      c[7] = "+b\u0013F Q m\u0002\tA_+f\u0006S";
      c[8] = "*g\u0005jA\u0016*5fS<\\88\u000boY\u00190>Z\n";
      c[9] = "}Ky/\bd}\u0019\u001a\u000eu.o\u0014w*\u0010kg\u0012&OIlt\u0011`6\u0013vnQ\u001a";
      c[10] = "\u001fF[z*_\u001f\u00148sWR_\u0018T#%G\u0012C8fg\u0012\u0003\u001dJs*Io";
      c[11] = "tN;\f@_(G\"\u0019=AM\fb\u0000[V2L;\t\u0005:";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, bJ.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(500148405834968L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(500148405834968L, 0L);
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
            var23 = j(500148405834968L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 221 && var8 != 204 && var8 != 243) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 198) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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
         throw new RuntimeException("a/bJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
