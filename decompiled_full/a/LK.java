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

public class LK extends L5 {
   private final double[] m = new double[4];
   private static final long a = odd.CN(MethodHandles.lookup().lookupClass());
   private static final Object[] e = new Object[19];
   private static final String[] f = new String[19];

   private LK(sy var1) {
      super(var1);
   }

   public static LK c(A1 var0, float var1, float var2, float var3, float var4, vZ var5) {
      long var6 = a ^ 106379682653737L;
      return new LK(new sy(var0, var5, b<"R">(b<"¥">(1655249513995445531L, var6), 4, 1657080288988238688L, var6), new double[]{var1, var2, var3, var4}));
   }

   public float N() {
      long var1 = a ^ 86744350366724L;
      return (float)b<"ì">(b<"å">(this, -5992807759749243581L, var1), 0, -5992861054116010496L, var1);
   }

   public float p() {
      long var1 = a ^ 106031299139850L;
      return (float)b<"ì">(b<"å">(this, -6207249378350327731L, var1), 1, -6207303801225911538L, var1);
   }

   public float s() {
      long var1 = a ^ 79547444620430L;
      return (float)Math.max(0.0, b<"ì">(b<"å">(this, -2567258883744830007L, var1), 2, -2567313321678530934L, var1));
   }

   public float o() {
      long var1 = a ^ 105484774153329L;
      return (float)Math.max(0.0, b<"ì">(b<"å">(this, 3215662547290004790L, var1), 3, 3215576232148788853L, var1));
   }

   public void k(float var1, float var2, float var3, float var4, t var5) {
      long var6 = a ^ 83408479437101L;
      this.m[0] = var1;
      this.m[1] = var2;
      this.m[2] = var3;
      this.m[3] = var4;
      b<"ì">(b<"å">(this, -1009861707267817366L, var6), this.m, var5, -1010014310141583974L, var6);
   }

   public void U(float var1, float var2, float var3, float var4) {
      long var5 = a ^ 886533638778L;
      this.m[0] = var1;
      this.m[1] = var2;
      this.m[2] = var3;
      this.m[3] = var4;
      b<"ì">(b<"å">(this, -384201030222197955L, var5), this.m, -384034002259739505L, var5);
   }

   public void T(N0 var1) {
      long var2 = a ^ 85623330729085L;
      b<"ì">(b<"å">(this, 6677789463671205178L, var2), var1, 6677506064551769993L, var2);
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

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 22;
         case 1 -> 62;
         case 2 -> 59;
         case 3 -> 32;
         case 4 -> 25;
         case 5 -> 20;
         case 6 -> 57;
         case 7 -> 12;
         case 8 -> 11;
         case 9 -> 7;
         case 10 -> 36;
         case 11 -> 40;
         case 12 -> 15;
         case 13 -> 14;
         case 14 -> 49;
         case 15 -> 43;
         case 16 -> 27;
         case 17 -> 47;
         case 18 -> 5;
         case 19 -> 51;
         case 20 -> 37;
         case 21 -> 58;
         case 22 -> 13;
         case 23 -> 0;
         case 24 -> 39;
         case 25 -> 61;
         case 26 -> 44;
         case 27 -> 9;
         case 28 -> 29;
         case 29 -> 60;
         case 30 -> 30;
         case 31 -> 19;
         case 32 -> 50;
         case 33 -> 31;
         case 34 -> 23;
         case 35 -> 56;
         case 36 -> 35;
         case 37 -> 8;
         case 38 -> 21;
         case 39 -> 45;
         case 40 -> 46;
         case 41 -> 2;
         case 42 -> 54;
         case 43 -> 28;
         case 44 -> 24;
         case 45 -> 42;
         case 46 -> 10;
         case 47 -> 52;
         case 48 -> 41;
         case 49 -> 38;
         case 50 -> 63;
         case 51 -> 1;
         case 52 -> 16;
         case 53 -> 53;
         case 54 -> 17;
         case 55 -> 26;
         case 56 -> 18;
         case 57 -> 4;
         case 58 -> 6;
         case 59 -> 55;
         case 60 -> 3;
         case 61 -> 33;
         case 62 -> 48;
         default -> 34;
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
      e[0] = "d-J\u0010";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = double.class;
      f[2] = "java/lang/Double";
      e[3] = "=\u0000E,";
      e[4] = "_z";
      e[5] = "D)8";
      e[6] = void.class;
      f[6] = "java/lang/Void";
      e[7] = "N,";
      e[8] = "Z4$_";
      e[9] = "^'\\L";
      e[10] = "\\\u0004C)";
      e[11] = "\u001a\"d\u001e>{\u0011-uQ_u\u001a&q\u000b";
      e[12] = "0\u0016[4\u0003X5\u001eWT=#i_U5SS6\u0001\u00047b\u001a?\u0017\u0002n\u0007\u001a=\u0000\u0000T";
      e[13] = "\u00187\u001a(04I0\u0016xRI\"5\u0007q2eY0\u000f}";
      e[14] = "\tE\u00023QmO\u0007\u0001um\u00117\u0002\u001a+\u0014j\fDX(R";
      e[15] = "x\u0014)J\u000fr}\u001c%*\u0014\t$\u001dc\u0012\u0007ws\u001eb\u0015n5)\u000f}V\u0010{&\u0000w*";
      e[16] = "kq\u000f?5am)\r9\f^TqL$u o7\u000e'3\u001cm~\u000b$=l2 Z&\f#juO|q%2wIE";
      e[17] = "\u001a->\u0001$n\u001f%2a\u001a\u0015Dmg\u001f{r\u0001-v\u0005E)K6j\u001d;gD9`a";
      e[18] = "`\u00072B*#e\u000f>\"\"X<\u000ex\u001a\"&k\ry\u001dKcc\u0014a\u001f.#f\u000ex\"wic\u001b~\\9fl\u0011\u0002";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, LK.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(840672580491577L, 0L);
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
      Object var5 = e[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(840672580491577L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(840672580491577L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 229 && var8 != 164 && var8 != 165 && var8 != 216) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("a/LK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
