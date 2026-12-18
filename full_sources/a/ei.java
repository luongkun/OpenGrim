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

public class ei {
   private static String[] n;
   private static final long a = odd.Ph(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   public static boolean C(CP var0) {
      long var1 = a ^ 138753646978226L;
      return a<"ó">(a<"ó">(a<"U">(-3707593793398322998L, var1), -3707954863942529366L, var1), var0, -3708123348897409983L, var1);
   }

   public static boolean A(CP var0) {
      long var1 = a ^ 68022470299501L;
      return a<"U">(a<"U">(var0, -1778258243257274018L, var1), -1777328032783598418L, var1);
   }

   public static fS v(CP var0) {
      long var1 = a ^ 58680482281525L;
      return a<"ó">(a<"ó">(a<"U">(1156493243057640525L, var1), 1156855415059632685L, var1), var0, 1156598913573520602L, var1);
   }

   public static void D(String[] var0) {
      n = var0;
   }

   public static String[] e() {
      return n;
   }

   static {
      long var0 = a ^ 88953448000373L;
      a();
      if (a<"U">(4848772864435671691L, var0) == null) {
         a<"U">(new String[2], 4848870800491715496L, var0);
      }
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
         case 0 -> 45;
         case 1 -> 61;
         case 2 -> 41;
         case 3 -> 9;
         case 4 -> 39;
         case 5 -> 63;
         case 6 -> 37;
         case 7 -> 13;
         case 8 -> 6;
         case 9 -> 1;
         case 10 -> 25;
         case 11 -> 33;
         case 12 -> 28;
         case 13 -> 0;
         case 14 -> 43;
         case 15 -> 54;
         case 16 -> 56;
         case 17 -> 47;
         case 18 -> 16;
         case 19 -> 55;
         case 20 -> 23;
         case 21 -> 38;
         case 22 -> 57;
         case 23 -> 52;
         case 24 -> 24;
         case 25 -> 15;
         case 26 -> 5;
         case 27 -> 60;
         case 28 -> 31;
         case 29 -> 14;
         case 30 -> 10;
         case 31 -> 11;
         case 32 -> 4;
         case 33 -> 20;
         case 34 -> 3;
         case 35 -> 40;
         case 36 -> 53;
         case 37 -> 62;
         case 38 -> 44;
         case 39 -> 19;
         case 40 -> 27;
         case 41 -> 21;
         case 42 -> 26;
         case 43 -> 59;
         case 44 -> 42;
         case 45 -> 32;
         case 46 -> 51;
         case 47 -> 17;
         case 48 -> 48;
         case 49 -> 46;
         case 50 -> 12;
         case 51 -> 34;
         case 52 -> 2;
         case 53 -> 18;
         case 54 -> 50;
         case 55 -> 58;
         case 56 -> 49;
         case 57 -> 7;
         case 58 -> 36;
         case 59 -> 22;
         case 60 -> 29;
         case 61 -> 30;
         case 62 -> 35;
         default -> 8;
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
      b[0] = "gf\u001aA";
      b[1] = "\r,\u0003+";
      b[2] = boolean.class;
      c[2] = "java/lang/Boolean";
      b[3] = "5y\u00062";
      b[4] = "{\n:t";
      b[5] = "U\u0005mC";
      b[6] = ">\u001dL?";
      b[7] = "h>h\u0014l\u0010\u001d\u001ec\u001b}_`\u0006p\u001ct\u0016\b";
      b[8] = "-\u0003TwQQX#_x@\u001e%;L\u007fIWM";
      b[9] = void.class;
      c[9] = "java/lang/Void";
      b[10] = "mI7G5\u0019fF&\bT\u0017mM\"R";
      b[11] = "!w\u0002t\u0005sguX%lQ\u001a/\u0006/P~~i\u0004u\u0001\u0017";
      b[12] = "e#\u0012F~s0=\u000e_\u0000eYy\u0018_iu+r\rT:\u0017`<ZX}y5>\u001e@\u0000";
      b[13] = "/Mmco(zSqz\u0011\u0014\u0013\u0017gzx.a\u001crq+Ll\\y#(q#\u0016z\u001c";
      b[14] = "T\u001a%\u0000\bd\u0012\u0018\u007fQaroE\"M\u001e~\u000b\u0010<Q\u0007\u0000";
      b[15] = "\u001azoTed\u000f;65A]\u000f6j\n%`@|i5%\"I&r[p \r>\u000f";
      b[16] = "\u001d\u0010^C62\u001e\b\u0003\\\u000b)'C\u0019Kb5UH\f@1WX\b\u0007\u00122j\u0017B\u0004-";
      b[17] = "8W8Q1K;OeN\fC\u0002\u0003y^=AkEk\u0006t.";
      b[18] = ")`*Y0W*xwF\r~\u00134kV<]zry\u000eu2-t\u007fJtR,sm\u000f\r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ei.class.getClassLoader());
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
            var12 = b(767277630121768L, 0L);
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
            var23 = b(767277630121768L, 0L);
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
            var23 = b(767277630121768L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'E' && var8 != 's' && var8 != 238 && var8 != 165) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 243) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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
         throw new RuntimeException("a/ei" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
