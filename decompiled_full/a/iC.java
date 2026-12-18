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

public class iC {
   private float V;
   private float O;
   private float H;
   private float L;
   private float A;
   private float G;
   private static int[] W;
   private static final Object[] a = new Object[7];
   private static final String[] b = new String[7];

   public iC() {
      this.V = 1.0F;
      this.L = 1.0F;
   }

   public iC(iC var1) {
      this.U(var1);
   }

   public iC(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.t(var1, var2, var3, var4, var5, var6);
   }

   public float S() {
      return this.V;
   }

   public float O() {
      return this.O;
   }

   public float o() {
      return this.H;
   }

   public float J() {
      return this.L;
   }

   public float q() {
      return this.A;
   }

   public float z() {
      return this.G;
   }

   public iC U(iC var1) {
      return this.t(var1.V, var1.O, var1.H, var1.L, var1.A, var1.G);
   }

   public iC t(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.V = var1;
      this.O = var2;
      this.H = var3;
      this.L = var4;
      this.A = var5;
      this.G = var6;
      return this;
   }

   public by U(by var1) {
      return var1.j(this.V, this.H, this.A, this.O, this.L, this.G);
   }

   public iC u(iC var1) {
      float var10001 = var1.V;
      float var10002 = var1.O;
      float var10003 = var1.H;
      float var10004 = var1.L;
      float var10005 = var1.A;
      Object[] var10008 = new Object[]{null, null, null, null, null, var1.G};
      var10008[4] = var10005;
      var10008[3] = var10004;
      var10008[2] = var10003;
      var10008[1] = var10002;
      var10008[0] = var10001;
      return this.G(var10008);
   }

   public iC l(CNk var1) {
      float var10001 = (float)var1.p();
      float var10002 = (float)var1.q();
      float var10003 = (float)var1.P();
      float var10004 = (float)var1.D();
      Object[] var10008 = new Object[]{null, null, null, null, null, (float)var1.L()};
      var10008[4] = (float)var1.A();
      var10008[3] = var10004;
      var10008[2] = var10003;
      var10008[1] = var10002;
      var10008[0] = var10001;
      return this.G(var10008);
   }

   private iC G(Object[] var1) {
      float var5 = (Float)var1[0];
      float var3 = (Float)var1[4];
      float var6 = (Float)var1[5];
      float var7 = (Float)var1[3];
      float var2 = (Float)var1[2];
      float var4 = (Float)var1[1];
      float var8 = this.V * var5 + this.H * var4;
      float var9 = this.O * var5 + this.L * var4;
      float var10 = this.V * var2 + this.H * var7;
      float var11 = this.O * var2 + this.L * var7;
      float var12 = this.V * var3 + this.H * var6 + this.A;
      float var13 = this.O * var3 + this.L * var6 + this.G;
      return this.t(var8, var9, var10, var11, var12, var13);
   }

   public float d() {
      return this.V * this.L - this.O * this.H;
   }

   public float n(float var1, float var2) {
      return this.V * var1 + this.H * var2 + this.A;
   }

   public float g(float var1, float var2) {
      return this.O * var1 + this.L * var2 + this.G;
   }

   public Ra b(float var1, float var2, float var3, float var4, Ra var5) {
      float var6 = this.V * var1 + this.H * var2 + this.A;
      float var7 = this.O * var1 + this.L * var2 + this.G;
      float var8 = this.V * (var1 + var3) + this.H * var2 + this.A;
      float var9 = this.O * (var1 + var3) + this.L * var2 + this.G;
      float var10 = this.V * var1 + this.H * (var2 + var4) + this.A;
      float var11 = this.O * var1 + this.L * (var2 + var4) + this.G;
      float var12 = this.V * (var1 + var3) + this.H * (var2 + var4) + this.A;
      float var13 = this.O * (var1 + var3) + this.L * (var2 + var4) + this.G;
      float var14 = Math.min(Math.min(var6, var8), Math.min(var10, var12));
      float var15 = Math.min(Math.min(var7, var9), Math.min(var11, var13));
      float var16 = Math.max(Math.max(var6, var8), Math.max(var10, var12));
      float var17 = Math.max(Math.max(var7, var9), Math.max(var11, var13));
      var5.w(var14, var15, var16 - var14, var17 - var15);
      return var5;
   }

   public static void M(int[] var0) {
      W = var0;
   }

   public static int[] L() {
      return W;
   }

   static {
      long var0 = odd.Cr(MethodHandles.lookup().lookupClass()) ^ 111798765010306L;
      a();
      if (a<"M">(-2216608540368872361L, var0) != null) {
         a<"M">(new int[3], -2216387891887762037L, var0);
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
         case 0 -> 5;
         case 1 -> 6;
         case 2 -> 34;
         case 3 -> 2;
         case 4 -> 50;
         case 5 -> 20;
         case 6 -> 25;
         case 7 -> 21;
         case 8 -> 8;
         case 9 -> 47;
         case 10 -> 28;
         case 11 -> 26;
         case 12 -> 58;
         case 13 -> 3;
         case 14 -> 52;
         case 15 -> 43;
         case 16 -> 19;
         case 17 -> 9;
         case 18 -> 60;
         case 19 -> 51;
         case 20 -> 18;
         case 21 -> 4;
         case 22 -> 39;
         case 23 -> 40;
         case 24 -> 10;
         case 25 -> 48;
         case 26 -> 0;
         case 27 -> 41;
         case 28 -> 17;
         case 29 -> 29;
         case 30 -> 27;
         case 31 -> 42;
         case 32 -> 31;
         case 33 -> 22;
         case 34 -> 45;
         case 35 -> 24;
         case 36 -> 30;
         case 37 -> 59;
         case 38 -> 54;
         case 39 -> 33;
         case 40 -> 32;
         case 41 -> 11;
         case 42 -> 44;
         case 43 -> 53;
         case 44 -> 57;
         case 45 -> 38;
         case 46 -> 55;
         case 47 -> 62;
         case 48 -> 16;
         case 49 -> 23;
         case 50 -> 14;
         case 51 -> 56;
         case 52 -> 49;
         case 53 -> 12;
         case 54 -> 35;
         case 55 -> 7;
         case 56 -> 1;
         case 57 -> 46;
         case 58 -> 36;
         case 59 -> 63;
         case 60 -> 13;
         case 61 -> 61;
         case 62 -> 37;
         default -> 15;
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
      a[0] = "l>\u0005+";
      a[1] = "7\u0014";
      a[2] = "Iw";
      a[3] = void.class;
      b[3] = "java/lang/Void";
      a[4] = "YN<JJ\u0000RA-\u0005+\u000eYJ)_";
      a[5] = "\u0012\t*\u001e%'K\u0019u#\u0013X\u0012\u001c8\\if\u0016O!HW";
      a[6] = "^\u0004?AJ\t\u0007\u0014`|}v^\u0011-\u0003\u0006HZB4\u00178L\u0000\u0016lG\bN\u000e\r8|";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4], false, iC.class.getClassLoader());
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
            var12 = b(324450137835931L, 0L);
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
            var23 = b(324450137835931L, 0L);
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
            var23 = b(324450137835931L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 'T' && var8 != 'r' && var8 != 220) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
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
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("a/iC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
