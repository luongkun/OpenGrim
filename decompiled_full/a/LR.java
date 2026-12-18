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

public class LR extends L5 {
   private final double[] f = new double[3];
   private static final long a = odd.FN(MethodHandles.lookup().lookupClass());
   private static final Object[] e = new Object[21];
   private static final String[] g = new String[21];

   private LR(sy var1) {
      super(var1);
   }

   public static LR E(A1 var0, double var1, double var3, double var5, MH var7, vZ var8) {
      long var9 = a ^ 47737792246378L;
      return new LR(new sy(var0, var8, b<"A">(var7, 3, 7083211614334700712L, var9), new double[]{var1, var3, var5}));
   }

   public double H() {
      long var1 = a ^ 81484174960279L;
      return b<"þ">(b<"a">(this, -670727097533383683L, var1), 0, -669080821369983864L, var1);
   }

   public double w() {
      long var1 = a ^ 123710030859717L;
      return b<"þ">(b<"a">(this, -7069767556512919377L, var1), 1, -7069305514843486246L, var1);
   }

   public double A() {
      long var1 = a ^ 99217859581154L;
      return b<"þ">(b<"a">(this, -4268276226633758328L, var1), 2, -4268318805228511491L, var1);
   }

   public void j(double var1, double var3, double var5, t var7) {
      long var8 = a ^ 57135943526828L;
      this.f[0] = var1;
      this.f[1] = var3;
      this.f[2] = var5;
      b<"þ">(b<"a">(this, 8757918703646454982L, var8), this.f, var7, 8758111976337563819L, var8);
   }

   public void B(double var1, double var3, double var5) {
      long var7 = a ^ 81188088165715L;
      this.f[0] = var1;
      this.f[1] = var3;
      this.f[2] = var5;
      b<"þ">(b<"a">(this, -1912593290060814279L, var7), this.f, -1912523802666279456L, var7);
   }

   public void T(N0 var1) {
      long var2 = a ^ 124147246512419L;
      b<"þ">(b<"a">(this, 7567494019387860041L, var2), var1, 7567601712982632225L, var2);
   }

   public void X(double var1, double var3, double var5, zy var7) {
      long var8 = a ^ 23355567560837L;
      this.f[0] = var1;
      this.f[1] = var3;
      this.f[2] = var5;
      b<"þ">(b<"a">(this, -8600953468887742993L, var8), this.f, var7, -8600488257237298783L, var8);
   }

   static {
      b();
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 0;
         case 1 -> 13;
         case 2 -> 10;
         case 3 -> 31;
         case 4 -> 46;
         case 5 -> 30;
         case 6 -> 21;
         case 7 -> 38;
         case 8 -> 9;
         case 9 -> 12;
         case 10 -> 24;
         case 11 -> 7;
         case 12 -> 63;
         case 13 -> 4;
         case 14 -> 27;
         case 15 -> 22;
         case 16 -> 23;
         case 17 -> 39;
         case 18 -> 40;
         case 19 -> 44;
         case 20 -> 2;
         case 21 -> 43;
         case 22 -> 36;
         case 23 -> 25;
         case 24 -> 41;
         case 25 -> 18;
         case 26 -> 28;
         case 27 -> 32;
         case 28 -> 53;
         case 29 -> 52;
         case 30 -> 55;
         case 31 -> 48;
         case 32 -> 57;
         case 33 -> 49;
         case 34 -> 15;
         case 35 -> 35;
         case 36 -> 50;
         case 37 -> 1;
         case 38 -> 33;
         case 39 -> 5;
         case 40 -> 11;
         case 41 -> 26;
         case 42 -> 42;
         case 43 -> 45;
         case 44 -> 37;
         case 45 -> 59;
         case 46 -> 8;
         case 47 -> 60;
         case 48 -> 6;
         case 49 -> 14;
         case 50 -> 29;
         case 51 -> 51;
         case 52 -> 58;
         case 53 -> 47;
         case 54 -> 61;
         case 55 -> 20;
         case 56 -> 62;
         case 57 -> 54;
         case 58 -> 34;
         case 59 -> 19;
         case 60 -> 16;
         case 61 -> 56;
         case 62 -> 3;
         default -> 17;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "OE\u0006\u0017";
      e[1] = "{4";
      e[2] = void.class;
      g[2] = "java/lang/Void";
      e[3] = "uvAZ";
      e[4] = int.class;
      g[4] = "java/lang/Integer";
      e[5] = double.class;
      g[5] = "java/lang/Double";
      e[6] = "\fW\\\u007f";
      e[7] = "ep";
      e[8] = ".\f:";
      e[9] = "NVhx";
      e[10] = "6{bl";
      e[11] = ":k";
      e[12] = "\u0010Cq8";
      e[13] = ";-6\u0017\u0011k0\"'Xpe;)#\u0002";
      e[14] = "\u0004\u0014\u000e%y}S\u0016N\u001eD\u0014S\u0011\u001dl o\u0013\u0000\u001f#\u001b/\u001b\\\u001e%&qU\t\u0019\u001e";
      e[15] = ">H\u001c_\u001f(iJ\\d\u0019Ac\u0000\u0003\nLx0\u0001\r\u0014}q8I\u000e\u0007\u0005 5]\u001cdD0.R\u000e\u000b\u001b1?Hm";
      e[16] = ";\\.RX3l^ni@Zf\u00141\u0007\u000bc5\u0015?\u0019:c'X<\nU<&I&i";
      e[17] = "to\u000e}\u000b&(`P'mVNoGkVy'8E+";
      e[18] = "9l-o?hh`bpT\u0015\u000744b-){q4m%W=w=mo,}f?\"Ti`y/tk8l60\u001f";
      e[19] = "lR\u0010C\u0007\u0010;PPx:y=F\u001dCT\bzYP\u0007e@pV\u0002\u001b\n\u001fqG\u0018x";
      e[20] = "\u0005I\u0003QXDRKCjS-X\u0001\u001c\u0004\u000b\u0014\u000b\u0000\u0012\u001a:\u0013TL\rTZH\rY\u0016j\u0003\\\u0015S\u0011\u0005\\]\u0004Ir";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, LR.class.getClassLoader());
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

      String var6 = g[var4];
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
            var12 = f(935258796990601L, 0L);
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

      String var6 = g[var4];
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
            var23 = f(935258796990601L, 0L);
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
            var23 = f(935258796990601L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'a' && var8 != 239 && var8 != 'L' && var8 != 'j') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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
         throw new RuntimeException("a/LR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
