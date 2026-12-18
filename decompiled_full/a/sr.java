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

public enum sr {
   private static final wR w = new wR();
   private static final l3 n = new l3();
   private static final long a = odd.xq(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static void Z(iC var0, double var1, double var3, double var5, double var7, N8 var9, od var10, double var11) {
      long var13 = a ^ 52653340871405L;
      long var15 = var13 ^ 8683329641621L;
      long var17 = var13 ^ 69669136733639L;
      wR var10000 = w;
      l3 var10001 = n;
      Object[] var10010 = new Object[]{null, null, null, null, null, var9, var11};
      var10010[4] = var7;
      var10010[3] = var5;
      var10010[2] = var3;
      var10010[1] = var17;
      var10010[0] = var1;
      var10000.z(var10001.t(new Object[]{var15, S(var10010)}), var0, new Wi(a(new Object[]{var10})), false, 0.0);
   }

   public static void I(
      iC var0,
      yZ var1,
      double var2,
      double var4,
      double var6,
      double var8,
      N8 var10,
      float var11,
      float var12,
      float var13,
      float var14,
      od var15,
      double var16
   ) {
      long var18 = a ^ 1166594062306L;
      long var20 = var18 ^ 45120494117274L;
      long var22 = var18 ^ 19455361214664L;
      long var24 = var18 ^ 9814710523419L;
      wR var10000 = w;
      l3 var10001 = n;
      Object[] var10010 = new Object[]{null, null, null, null, null, var10, var16};
      var10010[4] = var8;
      var10010[3] = var6;
      var10010[2] = var4;
      var10010[1] = var22;
      var10010[0] = var2;
      var10001 = var10001.t(new Object[]{var20, S(var10010)});
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, new Wi(a(new Object[]{var15})), var24};
      var10011[6] = var14;
      var10011[5] = var13;
      var10011[4] = var12;
      var10011[3] = var11;
      var10011[2] = var1;
      var10011[1] = var0;
      var10011[0] = var10001;
      var10000.j(var10011);
   }

   private static yG S(Object[] var0) {
      N8 var1 = (N8)var0[5];
      double var12 = (Double)var0[4];
      long var6 = (Long)var0[1];
      double var10 = (Double)var0[3];
      var6 = a ^ var6;
      String[] var10000 = a<"À">(6857743898551492607L, var6);
      double var15 = Math.max(var10, 0.0);
      double var17 = Math.max(var12, 0.0);
      String[] var14 = var10000;

      label22: {
         label21: {
            try {
               var23 = var1;
               if (var14 != null) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var21) {
               throw a<"À">(var21, 6857714732994808642L, var6);
            }

            var23 = var1;
            break label22;
         }

         var23 = N8.K;
      }

      N8 var19 = var23;
      G4 var20 = new G4(Math.max(var19.BH(), 0.0F), Math.max(var19.Bp(), 0.0F), Math.max(var19.BP(), 0.0F), Math.max(var19.BR(), 0.0F)).M(var15, var17);
      return new yG((Double)var0[0], (Double)var0[2], var15, var17, lx.T, var20, 0.0, (Double)var0[6]);
   }

   private static od a(Object[] var0) {
      od var1 = (od)var0[0];
      return new od(var1.W() / 255.0, var1.Z() / 255.0, var1.e() / 255.0, var1.S() / 255.0);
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
         case 0 -> 50;
         case 1 -> 36;
         case 2 -> 35;
         case 3 -> 53;
         case 4 -> 61;
         case 5 -> 6;
         case 6 -> 20;
         case 7 -> 3;
         case 8 -> 1;
         case 9 -> 19;
         case 10 -> 55;
         case 11 -> 9;
         case 12 -> 11;
         case 13 -> 52;
         case 14 -> 25;
         case 15 -> 18;
         case 16 -> 54;
         case 17 -> 40;
         case 18 -> 7;
         case 19 -> 10;
         case 20 -> 30;
         case 21 -> 59;
         case 22 -> 49;
         case 23 -> 14;
         case 24 -> 13;
         case 25 -> 48;
         case 26 -> 2;
         case 27 -> 12;
         case 28 -> 29;
         case 29 -> 45;
         case 30 -> 47;
         case 31 -> 38;
         case 32 -> 62;
         case 33 -> 26;
         case 34 -> 37;
         case 35 -> 34;
         case 36 -> 31;
         case 37 -> 42;
         case 38 -> 17;
         case 39 -> 0;
         case 40 -> 43;
         case 41 -> 33;
         case 42 -> 39;
         case 43 -> 63;
         case 44 -> 15;
         case 45 -> 8;
         case 46 -> 23;
         case 47 -> 51;
         case 48 -> 24;
         case 49 -> 60;
         case 50 -> 58;
         case 51 -> 16;
         case 52 -> 21;
         case 53 -> 46;
         case 54 -> 22;
         case 55 -> 4;
         case 56 -> 28;
         case 57 -> 57;
         case 58 -> 27;
         case 59 -> 44;
         case 60 -> 32;
         case 61 -> 41;
         case 62 -> 5;
         default -> 56;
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
      b[0] = "\u000fK\u000e\"";
      b[1] = "x~G;";
      b[2] = "\u0006H\\[";
      b[3] = "Dh'fxi1H,ii&LP?n`o$";
      b[4] = ";c\u0002\u0019y\u00150l\u0013V\u0018\u001b;g\u0017\f";
      b[5] = "\u000b`!{w=\fqoD}TT6n\u007f+,\u001cka.\u0014mVs+{l%\u000b|zD";
      b[6] = "J~\u0018b2\tMbFkTZs$F}:XNf\u0019{?8";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, sr.class.getClassLoader());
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
            var12 = b(281592094950571L, 0L);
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
            var23 = b(281592094950571L, 0L);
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
            var23 = b(281592094950571L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 162 && var8 != 206 && var8 != 'W') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 192) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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
         throw new RuntimeException("a/sr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
