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
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public enum ZN {
   private static final long a = odd.Cp(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public static LI D(Matrix4fc var0) {
      return new LI(
         var0.m00(),
         var0.m10(),
         var0.m20(),
         var0.m30(),
         var0.m01(),
         var0.m11(),
         var0.m21(),
         var0.m31(),
         var0.m02(),
         var0.m12(),
         var0.m22(),
         var0.m32(),
         var0.m03(),
         var0.m13(),
         var0.m23(),
         var0.m33()
      );
   }

   public static g8 x(Matrix4fc var0) {
      return new g8()
         .o(
            var0.m00(),
            var0.m01(),
            var0.m02(),
            var0.m03(),
            var0.m10(),
            var0.m11(),
            var0.m12(),
            var0.m13(),
            var0.m20(),
            var0.m21(),
            var0.m22(),
            var0.m23(),
            var0.m30(),
            var0.m31(),
            var0.m32(),
            var0.m33()
         );
   }

   public static Matrix4f h(g8 var0) {
      return new Matrix4f(
         var0.X(),
         var0.c(),
         var0.V(),
         var0.I(),
         var0.a(),
         var0.k(),
         var0.b(),
         var0.i(),
         var0.C(),
         var0.O(),
         var0.A(),
         var0.T(),
         var0.J(),
         var0.w(),
         var0.Q(),
         var0.L()
      );
   }

   public static Matrix4f D(LI var0) {
      long var1 = a ^ 120574079556180L;
      AY[] var3 = a<"V">(-2582100827475847245L, var1);

      try {
         Matrix4f var10000 = new Matrix4f(
            (float)var0.lB(),
            (float)var0.lC(),
            (float)var0.l9(),
            (float)var0.lu(),
            (float)var0.lU(),
            (float)var0.lF(),
            (float)var0.l7(),
            (float)var0.lj(),
            (float)var0.l8(),
            (float)var0.lH(),
            (float)var0.lP(),
            (float)var0.lO(),
            (float)var0.lX(),
            (float)var0.lo(),
            (float)var0.l5(),
            (float)var0.la()
         );
         if (a<"V">(-2581849190323092211L, var1)) {
            a<"V">(new AY[3], -2582238407461006838L, var1);
         }

         return var10000;
      } catch (Pl var4) {
         throw a<"V">(var4, -2581982102154530595L, var1);
      }
   }

   static {
      a();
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
         case 0 -> 41;
         case 1 -> 20;
         case 2 -> 25;
         case 3 -> 23;
         case 4 -> 47;
         case 5 -> 31;
         case 6 -> 18;
         case 7 -> 34;
         case 8 -> 44;
         case 9 -> 13;
         case 10 -> 4;
         case 11 -> 56;
         case 12 -> 29;
         case 13 -> 32;
         case 14 -> 58;
         case 15 -> 51;
         case 16 -> 12;
         case 17 -> 53;
         case 18 -> 55;
         case 19 -> 62;
         case 20 -> 2;
         case 21 -> 42;
         case 22 -> 37;
         case 23 -> 40;
         case 24 -> 33;
         case 25 -> 8;
         case 26 -> 0;
         case 27 -> 59;
         case 28 -> 38;
         case 29 -> 46;
         case 30 -> 26;
         case 31 -> 61;
         case 32 -> 48;
         case 33 -> 30;
         case 34 -> 57;
         case 35 -> 35;
         case 36 -> 54;
         case 37 -> 36;
         case 38 -> 10;
         case 39 -> 9;
         case 40 -> 21;
         case 41 -> 6;
         case 42 -> 43;
         case 43 -> 19;
         case 44 -> 24;
         case 45 -> 27;
         case 46 -> 5;
         case 47 -> 45;
         case 48 -> 15;
         case 49 -> 60;
         case 50 -> 14;
         case 51 -> 3;
         case 52 -> 28;
         case 53 -> 39;
         case 54 -> 1;
         case 55 -> 17;
         case 56 -> 63;
         case 57 -> 22;
         case 58 -> 11;
         case 59 -> 16;
         case 60 -> 50;
         case 61 -> 7;
         case 62 -> 49;
         default -> 52;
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
      b[0] = "f9\u007f#";
      b[1] = "e=}q\u00060\u0005";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "\u0005\u001f\u00101{=e";
      b[4] = "S(\u0000M";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = "\u0011}$^";
      b[7] = "]R\u0016Y";
      b[8] = "\"\u0005\u001f\u0005#\u0019)\n\u000eJB\u0017\"\u0001\n\u0010";
      b[9] = "jK\u0001du@m\t\u001d\u0019[*<OSdw\u0017|L\u0002t\u0014\u0013e\u001c\u000eydPb\u0015\u0005\u0019";
      b[10] = "s)}JT'$rl\b=0O%~K\u0003>-beJAYrr.OZ;5i/\r=";
      b[11] = ";\tq\u000eer<Kms_\u0018m\r#\u000eg%-\u000er\u001e\u0004";
      b[12] = "\n\n12|=\rD6i\u0013f0Hpk-<\u000fK6os\u0006";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ZN.class.getClassLoader());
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
            var12 = b(579441287680524L, 0L);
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
            var23 = b(579441287680524L, 0L);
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
            var23 = b(579441287680524L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 239 && var8 != 237 && var8 != 207 && var8 != 240) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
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
         throw new RuntimeException("a/ZN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
