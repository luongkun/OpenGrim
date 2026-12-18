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

public non-sealed class CFK extends CF9 {
   private final oB u;
   private n8 V;
   private fS T;
   private static boolean t;
   private static final long c = odd.AW(MethodHandles.lookup().lookupClass());
   private static final Object[] n = new Object[15];
   private static final String[] p = new String[15];

   CFK(int var1, byte var2, oB var3, int var4) {
      long var5 = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var4 << 40 >>> 40) ^ c;
      super();
      this.V = d<"À">(-4948066406088451710L, var5);
      this.T = d<"À">(-4948018077374653673L, var5);
      this.u = var3;
   }

   public n8 U() {
      return this.V;
   }

   public fS S() {
      return this.T;
   }

   public void t() {
      long var1 = c ^ 45062584670200L;
      long var3 = var1 ^ 124612707769386L;
      d<"U">(this.u, new Object[]{d<"U">(this, -1479399829878772446L, var1), var3}, -1478898618431136160L, var1);
   }

   void w(Object[] var1) {
      this.V = (n8)var1[0];
      this.T = (fS)var1[1];
   }

   public static void r(boolean var0) {
      t = var0;
   }

   public static boolean g() {
      return t;
   }

   public static boolean k() {
      boolean var0 = g();
      return !var0;
   }

   static {
      long var0 = c ^ 126984998045649L;
      e();
      if (!d<"È">(-4949355385876907898L, var0)) {
         d<"È">(true, -4948974453008133617L, var0);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      }

      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 2;
         case 1 -> 59;
         case 2 -> 41;
         case 3 -> 31;
         case 4 -> 52;
         case 5 -> 17;
         case 6 -> 53;
         case 7 -> 56;
         case 8 -> 47;
         case 9 -> 1;
         case 10 -> 28;
         case 11 -> 11;
         case 12 -> 36;
         case 13 -> 46;
         case 14 -> 32;
         case 15 -> 22;
         case 16 -> 23;
         case 17 -> 55;
         case 18 -> 24;
         case 19 -> 21;
         case 20 -> 37;
         case 21 -> 43;
         case 22 -> 27;
         case 23 -> 0;
         case 24 -> 60;
         case 25 -> 12;
         case 26 -> 45;
         case 27 -> 30;
         case 28 -> 38;
         case 29 -> 20;
         case 30 -> 48;
         case 31 -> 33;
         case 32 -> 10;
         case 33 -> 19;
         case 34 -> 58;
         case 35 -> 18;
         case 36 -> 29;
         case 37 -> 35;
         case 38 -> 6;
         case 39 -> 5;
         case 40 -> 49;
         case 41 -> 7;
         case 42 -> 14;
         case 43 -> 40;
         case 44 -> 39;
         case 45 -> 9;
         case 46 -> 50;
         case 47 -> 54;
         case 48 -> 42;
         case 49 -> 16;
         case 50 -> 13;
         case 51 -> 44;
         case 52 -> 26;
         case 53 -> 25;
         case 54 -> 8;
         case 55 -> 15;
         case 56 -> 57;
         case 57 -> 34;
         case 58 -> 3;
         case 59 -> 63;
         case 60 -> 62;
         case 61 -> 51;
         case 62 -> 61;
         default -> 4;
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

      p[var4] = new String(var13);
      return var4;
   }

   private static void e() {
      n[0] = "\f|`6(";
      n[1] = "KS\u0010\u0003";
      n[2] = "\u0003g6\u0013";
      n[3] = " jpWioUJ{Xx 4DpS|z@";
      n[4] = void.class;
      p[4] = "java/lang/Void";
      n[5] = boolean.class;
      p[5] = "java/lang/Boolean";
      n[6] = "\u0002[LM";
      n[7] = "y0z\u001b";
      n[8] = "{3>p\u001eop</?\u007fa{7+e";
      n[9] = "`.uS\u001e\u0007z:`,\u0015:~'\"\u0014\u0013_~ v,";
      n[10] = "T&G\r0gN2Rr:Z\f C\u0014\"=^-\u0017B@a[=E\b-(O#Ur";
      n[11] = "\t&3+*J\bsr+\u001aj5+>fk\u0019V*k'k";
      n[12] = "E\u001f8:F\r\u0005@)'6q?d\u0007E\u000b\n\n]:\u007fKU\u001b@";
      n[13] = "\u0011)-@\u0011\u0002\u000b=8?\u0002?I/)Y\u0003X\u001b\"}\u000fa";
      n[14] = "Mlb\u0007\u0006Q\u000f/;\u00078*t*a\t\u0001\r\u0013n$\u0005IhO|\"\u0007B\u0005\u0006h<\u00178";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4], false, CFK.class.getClassLoader());
            n[var4] = var5;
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            n[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  n[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(603173280848004L, 0L);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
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
            n[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(603173280848004L, 0L);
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
                  n[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(603173280848004L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'L' && var8 != 246 && var8 != 192 && var8 != 'N') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)n[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 200) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)n[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CFK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
