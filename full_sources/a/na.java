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

public record na(mz hA, mz h2) {
   private static final long a = odd.Yj(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   public na(mz hA, mz h2) {
      long var3 = a ^ 100302239076700L;
      super();
      if (a<"è">(a<"Æ">(h2, 1874220653632913021L, var3), 0.0, 1873960716898338298L, var3)) {
         throw new IllegalArgumentException((String)null);
      }

      this.hA = hA;
      this.h2 = h2;
   }

   public mz e(mz var1) {
      long var2 = a ^ 82801968056740L;
      double var4 = a<"Æ">(a<"Æ">(var1, this.hA, 214081133921448115L, var2), this.h2, 214271805228653386L, var2) / a<"Æ">(this.h2, 214626553501148805L, var2);
      return a<"Æ">(this, var4, 214000465811992167L, var2);
   }

   public mz V(double var1) {
      long var3 = a ^ 48024856288255L;
      return new mz(
         Math.fma(var1, a<"W">(this.h2, 5810634610677027736L, var3), a<"W">(this.hA, 5810634610677027736L, var3)),
         Math.fma(var1, a<"W">(this.h2, 5810228178231890057L, var3), a<"W">(this.hA, 5810228178231890057L, var3)),
         Math.fma(var1, a<"W">(this.h2, 5810581482671424476L, var3), a<"W">(this.hA, 5810581482671424476L, var3))
      );
   }

   public double m(mz var1) {
      long var2 = a ^ 32247431938151L;
      return a<"Æ">(a<"Æ">(this, var1, 5420539336163506784L, var2), var1, 5420835381588465369L, var2);
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 62;
         case 2 -> 32;
         case 3 -> 0;
         case 4 -> 42;
         case 5 -> 37;
         case 6 -> 63;
         case 7 -> 56;
         case 8 -> 18;
         case 9 -> 36;
         case 10 -> 53;
         case 11 -> 54;
         case 12 -> 23;
         case 13 -> 8;
         case 14 -> 5;
         case 15 -> 2;
         case 16 -> 52;
         case 17 -> 40;
         case 18 -> 47;
         case 19 -> 26;
         case 20 -> 31;
         case 21 -> 27;
         case 22 -> 39;
         case 23 -> 46;
         case 24 -> 29;
         case 25 -> 17;
         case 26 -> 61;
         case 27 -> 50;
         case 28 -> 55;
         case 29 -> 21;
         case 30 -> 12;
         case 31 -> 59;
         case 32 -> 34;
         case 33 -> 57;
         case 34 -> 20;
         case 35 -> 7;
         case 36 -> 60;
         case 37 -> 38;
         case 38 -> 30;
         case 39 -> 19;
         case 40 -> 16;
         case 41 -> 22;
         case 42 -> 58;
         case 43 -> 44;
         case 44 -> 13;
         case 45 -> 49;
         case 46 -> 6;
         case 47 -> 3;
         case 48 -> 9;
         case 49 -> 24;
         case 50 -> 15;
         case 51 -> 10;
         case 52 -> 1;
         case 53 -> 35;
         case 54 -> 11;
         case 55 -> 14;
         case 56 -> 4;
         case 57 -> 43;
         case 58 -> 51;
         case 59 -> 41;
         case 60 -> 45;
         case 61 -> 28;
         case 62 -> 48;
         default -> 25;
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
      b[0] = "PY[M";
      b[1] = "\u001f:F\u0001";
      b[2] = double.class;
      c[2] = "java/lang/Double";
      b[3] = "\u0016\u001eP{";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "G{\t95;Lt\u0018vT5G\u007f\u001c,";
      b[6] = "K>C-B\u0018Fc\u0005Iub\u0002|\u00048P\u0001\u000b\u007f\u0006v<";
      b[7] = "!38D $5kp.<G:5zJ/=7h<.!~2h|T,#t\f";
      b[8] = "sViP][~\u000b/4a!sViP][~\u000b/4\u001aZ<\u001e}W\u0013Y>P\u0011";
      b[9] = "v8\u001a5\u0002o{e\\Q#\u0015?z] \u0010v6y_n";
      b[10] = "`%\u000f^[\u001b+*\u001eE4=Z}\u0004\u001eE\u00129t\u0007\u001c\u000b~c?@PX\u001dj<B\u001e4Ek:\u001e[T\u0003:(\u0011!";
      b[11] = "\u001eVC@xF\u0013\u000b\u0005$_<\u001eVC@xF\u0013\u000b\u0005$?GQ\u001eWG6DSP;";
      b[12] = "5cs<R\b8>5Xpr|!4)@\u0011u\"6g";
      b[13] = "'\u0002l\u0001\\\u00033Z$ks`uFi\u001aA\u0003|EkT-\u0010uE2\u0015W\u001d(\u0003V";
      b[14] = "^\u001aw.0XSG1J$\"^\u001aw.0XSG1J>\u001bVGq03F\u0010#";
      b[15] = "` 1\"+}m}wF1\u0007)bv79d aty";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, na.class.getClassLoader());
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

      String var6 = c[var4];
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
            var12 = b(363820602221830L, 0L);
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

      String var6 = c[var4];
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
            var23 = b(363820602221830L, 0L);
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
            var23 = b(363820602221830L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'W' && var8 != 170 && var8 != 245 && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 232) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/na" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
