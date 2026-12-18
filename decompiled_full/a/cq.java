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
import org.jspecify.annotations.Nullable;

public class cq {
   private static String i;
   private static final long a = odd.Sf(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[30];
   private static final String[] c = new String[30];

   public static double i(double var0, @Nullable SI var2) {
      long var3 = a ^ 136260945766962L;
      long var5 = var3 ^ 137800852073539L;
      Object[] var10004 = new Object[]{null, var5, a<"Í">(a<"Í">(a<"Ø">(4931760842636635210L, var3), 4931523161921078749L, var3), 4931643672153482555L, var3)};
      var10004[0] = var0;
      double var7 = a<"Ô">(var10004, 4932010739357439277L, var3);
      Pg var9 = c4.C(var2);

      try {
         if (var9 == null) {
            return var7;
         }
      } catch (Pl var10) {
         throw a<"Ô">(var10, 4932565325777152828L, var3);
      }

      Object[] var10005 = new Object[]{null, var5, var9};
      var10005[0] = var0;
      return Math.max(var7, a<"Ô">(var10005, 4932010739357439277L, var3));
   }

   public static float I(float var0, @Nullable SI var1) {
      long var2 = a ^ 59879556045061L;
      return (float)a<"Ô">(var0, var1, 8594047709910903309L, var2);
   }

   static double r(Object[] var0) {
      long var2 = (Long)var0[1];
      Pg var1 = (Pg)var0[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 13432840035899L;
      Object[] var10004 = new Object[]{null, var4, var1};
      var10004[0] = 0.0;
      return a<"Ô">(var10004, -5329318836180015275L, var2);
   }

   private static double z(Object[] var0) {
      double var2 = (Double)var0[0];
      Pg var1 = (Pg)var0[2];
      long var4 = (Long)var0[1];
      var4 = a ^ var4;
      double var6 = Math.max(
         var2,
         a<"Í">(
            a<"Í">(a<"Ô">(-8757911376778538066L, var4), -8757454993015528688L, var4),
            var1,
            a<"Í">(a<"Ø">(-8757992981514129842L, var4), -8758318491404138535L, var4),
            -8757277528378611394L,
            var4
         )
      );
      YP var8 = new YP(var6, var1);
      a<"Í">(var8, -8758194167285844014L, var4);
      return Math.max(var6, a<"Í">(var8, -8757812495842485549L, var4));
   }

   public static void R(String var0) {
      i = var0;
   }

   public static String o() {
      return i;
   }

   static {
      long var0 = a ^ 137385764817906L;
      a();
      if (a<"Ô">(2716367605622760384L, var0) != null) {
         a<"Ô">("RxGJmc", 2715738049688599274L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 1 -> 39;
         case 2 -> 48;
         case 3 -> 59;
         case 4 -> 57;
         case 5 -> 14;
         case 6 -> 4;
         case 7 -> 51;
         case 8 -> 7;
         case 9 -> 30;
         case 10 -> 2;
         case 11 -> 44;
         case 12 -> 32;
         case 13 -> 13;
         case 14 -> 15;
         case 15 -> 52;
         case 16 -> 63;
         case 17 -> 24;
         case 18 -> 37;
         case 19 -> 5;
         case 20 -> 36;
         case 21 -> 62;
         case 22 -> 23;
         case 23 -> 26;
         case 24 -> 61;
         case 25 -> 38;
         case 26 -> 28;
         case 27 -> 29;
         case 28 -> 20;
         case 29 -> 21;
         case 30 -> 40;
         case 31 -> 0;
         case 32 -> 41;
         case 33 -> 16;
         case 34 -> 43;
         case 35 -> 45;
         case 36 -> 11;
         case 37 -> 54;
         case 38 -> 55;
         case 39 -> 3;
         case 40 -> 46;
         case 41 -> 60;
         case 42 -> 35;
         case 43 -> 19;
         case 44 -> 10;
         case 45 -> 42;
         case 46 -> 47;
         case 47 -> 50;
         case 48 -> 34;
         case 49 -> 9;
         case 50 -> 27;
         case 51 -> 22;
         case 52 -> 12;
         case 53 -> 25;
         case 54 -> 56;
         case 55 -> 8;
         case 56 -> 6;
         case 57 -> 31;
         case 58 -> 18;
         case 59 -> 1;
         case 60 -> 53;
         case 61 -> 49;
         case 62 -> 58;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "A`R<";
      b[1] = "\u000bmIP";
      b[2] = "\u001eE!\n";
      b[3] = "vP,2";
      b[4] = "\u0011OKP";
      b[5] = "i\"\u000eM";
      b[6] = "\u0003A%@\u001aWva.O\u000b\u0018\u0017o%D\u000fBc";
      b[7] = double.class;
      c[7] = "java/lang/Double";
      b[8] = "\u0006\u001aWO[\\\r\u0015F\u0000&D\u001e\u0012OI";
      b[9] = void.class;
      c[9] = "java/lang/Void";
      b[10] = "\u0017Mc4";
      b[11] = "H?L,";
      b[12] = "\"]Ty";
      b[13] = ".\u0000\u001cY";
      b[14] = float.class;
      c[14] = "java/lang/Float";
      b[15] = "p/]\u0011";
      b[16] = "=M#\bv<6B2G\u00172=I6\u001d";
      b[17] = "&\u0010cODWs\u0014l)z-%E;FPR'\u0012|\u0018";
      b[18] = "^\u0007yrE\u0005\u000e\u0004|tu\u007faW+,\u0016\t]\u0007()\u00109";
      b[19] = "GT_kL\u0019\u0005\u001aO:w!x\u0019\u0018l\n\u0011EI\u001e.\u001b`";
      b[20] = "\"~\tN\u0010l )N\u0010~Y\u001b|Q^\u001e(x7^\u0018E\u0013";
      b[21] = "&=}HP)p\u007fp\f.\u0015\u001d;&\r@&|`{\nDO#}xMG*%g<N.";
      b[22] = "\u0017=\u0011\u001d\u0006\u0004Us\u0001L='(s\u0015\u0018\u0005\u0014Mu\u000f\\\u0006}";
      b[23] = "0\tS\u0013\u0014X{\u0006\u0015H/@\tUI\u001cP\u0002r\u0011H\u0018V;";
      b[24] = "\u001fHN\u000fo@I\nCK\u0011G$NJ\tlW\u0019\u001eLK}&M\u0016\u001dUi\u001eZ\u0002KU\u0011\u001b\u001cH\u000fC,K\u001a\n\u001e2";
      b[25] = "\u0001j\u000e:3\u0016Qi\u000b<\u0003c>5L:i[\u0002aQ`n*";
      b[26] = "O\u0005,}CN\u0019G!9=At\u0005p$\rR\u0019Y}2\u0007(O^tpGE\u0013Sbz=";
      b[27] = "*$zC!}~9 DP?\u001aa|F/xa%}B)A+8'P3*b<aMPpg2&To&})#)";
      b[28] = "$u[\u001b\u001d:r7V_c;\u001fs\u0000^\r5~(]Y\t\\";
      b[29] = "\u001aQQO\f^L\u0013\\\u000brJ!V\u0004\u001f\u0016\b\u0011WTNI8\u001cRV\u000f\u0003\u0005LT\u0014\u001er";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, cq.class.getClassLoader());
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
            var12 = b(1134649820856311L, 0L);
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
            var23 = b(1134649820856311L, 0L);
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
            var23 = b(1134649820856311L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 241 && var8 != 216 && var8 != 's') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 216) {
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
         throw new RuntimeException("a/cq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
