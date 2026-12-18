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

@FunctionalInterface
public interface wl {
   long b = odd.UO(MethodHandles.lookup().lookupClass());
   Object[] g = new Object[15];
   String[] h = new String[15];

   w1 q(double var1, double var3, double var5, double var7, double var9, double var11);

   default w1 d(fV var1) {
      long var2 = b ^ 47516332523740L;
      return b<"i">(
         this,
         b<"i">(var1, -7076462452916853344L, var2),
         b<"i">(var1, -7076971605910651795L, var2),
         b<"i">(var1, -7076583221886311673L, var2),
         b<"i">(var1, -7076792678538972454L, var2),
         b<"i">(var1, -7076870141136334338L, var2),
         b<"i">(var1, -7076421358863224645L, var2),
         -7076739934562132588L,
         var2
      );
   }

   default boolean y(double var1, double var3, double var5, double var7, double var9, double var11) {
      long var13 = b ^ 124387066193571L;
      return b<"i">(b<"i">(this, var1, var3, var5, var7, var9, var11, -4921022000029205525L, var13), -4920771785644749431L, var13);
   }

   default boolean d(fV var1) {
      long var2 = b ^ 70761205005635L;
      return b<"i">(b<"i">(this, var1, 6941244629308199516L, var2), 6941693388235773545L, var2);
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 43;
         case 1 -> 51;
         case 2 -> 47;
         case 3 -> 58;
         case 4 -> 48;
         case 5 -> 3;
         case 6 -> 27;
         case 7 -> 18;
         case 8 -> 25;
         case 9 -> 7;
         case 10 -> 54;
         case 11 -> 56;
         case 12 -> 0;
         case 13 -> 28;
         case 14 -> 2;
         case 15 -> 41;
         case 16 -> 16;
         case 17 -> 44;
         case 18 -> 21;
         case 19 -> 46;
         case 20 -> 37;
         case 21 -> 8;
         case 22 -> 9;
         case 23 -> 11;
         case 24 -> 49;
         case 25 -> 20;
         case 26 -> 31;
         case 27 -> 35;
         case 28 -> 60;
         case 29 -> 52;
         case 30 -> 39;
         case 31 -> 53;
         case 32 -> 62;
         case 33 -> 42;
         case 34 -> 23;
         case 35 -> 61;
         case 36 -> 24;
         case 37 -> 15;
         case 38 -> 13;
         case 39 -> 63;
         case 40 -> 17;
         case 41 -> 32;
         case 42 -> 6;
         case 43 -> 40;
         case 44 -> 55;
         case 45 -> 19;
         case 46 -> 38;
         case 47 -> 45;
         case 48 -> 14;
         case 49 -> 5;
         case 50 -> 57;
         case 51 -> 33;
         case 52 -> 1;
         case 53 -> 29;
         case 54 -> 50;
         case 55 -> 4;
         case 56 -> 30;
         case 57 -> 22;
         case 58 -> 26;
         case 59 -> 12;
         case 60 -> 10;
         case 61 -> 34;
         case 62 -> 36;
         default -> 59;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "}[k\u0015";
      g[1] = boolean.class;
      h[1] = "java/lang/Boolean";
      g[2] = "mln\u001e";
      g[3] = ")8@\"";
      g[4] = double.class;
      h[4] = "java/lang/Double";
      g[5] = "\u000e\u0001\u0003S\u0004P\u0005\u000e\u0012\u001ce^\u000e\u0005\u0016F";
      g[6] = "\u001a \"\u000eB<C0c\u0019$D@Jd\u0010EaP6>\u0012^k ";
      g[7] = "\u001e\\\u0000v\u0010.GLAavVk6Fh\u0017sTJ\u001cj\fy$";
      g[8] = "n\u0007VqHh7\u0017\u0017f.\u0010(m\u0010oO5$\u0011JmT?T";
      g[9] = ";c\u0006s\u0005`{-\u0015|} \u0002(\u0004-\u001a)~r\u00066\u0010Y9\u007f\t+\r%c}\u0012!}bnr\u000f<\u00018li\u0005LF5ct\u00180\u001c7x~hw\u00118ec\u0014-\u0013#o\u0013S \u001c>ro\t\"\u00074\u0002.\u0011|\u001b'hoQ7}";
      g[10] = "yyxzCe893\u001cR\u000f}j3|Oj#jtl=";
      g[11] = "jp\u00118\u001fq3`P/y\t?\u001aW&\u0018, f\r$\u0003&P";
      g[12] = "iK8C^d)\u0005+L&1P\u0001<\u0001T;jX,@C]mBf\u001aX7,\u0002-|";
      g[13] = "\"\u0018_d\tm{\b\u001eso\u0015\"r\u0019z\u000e0h\u000eCx\u0015:\u0018";
      g[14] = "=$'sr\u0007d4fd\u0014\u007f9NamuZw2;onP\u0007";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, wl.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(418679138938865L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(418679138938865L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(418679138938865L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 'q' && var8 != 220 && var8 != 196) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 222) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/wl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
