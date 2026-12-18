package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public record C3(m properties, yR fS, pL ho, Eb ow, double J5, pL hO, CP2 BN, CP2 B7) implements pD {
   private static final long a = odd.HR(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] e = new String[12];

   public C3(m properties, yR fS, pL ho, Eb ow, double J5, pL hO, CP2 BN, CP2 B7) {
      long var10 = a ^ 67544851385424L;
      super();
      Objects.requireNonNull(properties, null);
      Objects.requireNonNull(fS, null);
      if (b<"k">(fS, 4001270370737123368L, var10) != b<"s">(4001337263461659141L, var10)) {
         String.valueOf(b<"k">(fS, 4001270370737123368L, var10));
         throw new IllegalArgumentException((String)null);
      }

      Objects.requireNonNull(ho, null);
      if (!(b<"k">(ho, 4000492496958911973L, var10) <= 0.0) && !(b<"k">(ho, 4001173585443632643L, var10) <= 0.0)) {
         Objects.requireNonNull(ow, null);
         b<"Ò">(null, J5, 4001427051227377920L, var10);
         if (J5 <= 0.0) {
            throw new IllegalArgumentException((String)null);
         }

         Objects.requireNonNull(hO, null);
         Objects.requireNonNull(BN, null);
         Objects.requireNonNull(B7, null);
         this.properties = properties;
         this.fS = fS;
         this.ho = ho;
         this.ow = ow;
         this.J5 = J5;
         this.hO = hO;
         this.BN = BN;
         this.B7 = B7;
      } else {
         String.valueOf(ho);
         throw new IllegalArgumentException((String)null);
      }
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 62;
         case 1 -> 1;
         case 2 -> 19;
         case 3 -> 12;
         case 4 -> 16;
         case 5 -> 31;
         case 6 -> 52;
         case 7 -> 33;
         case 8 -> 26;
         case 9 -> 63;
         case 10 -> 48;
         case 11 -> 60;
         case 12 -> 35;
         case 13 -> 4;
         case 14 -> 50;
         case 15 -> 9;
         case 16 -> 21;
         case 17 -> 32;
         case 18 -> 51;
         case 19 -> 15;
         case 20 -> 39;
         case 21 -> 10;
         case 22 -> 49;
         case 23 -> 57;
         case 24 -> 44;
         case 25 -> 34;
         case 26 -> 17;
         case 27 -> 2;
         case 28 -> 54;
         case 29 -> 29;
         case 30 -> 14;
         case 31 -> 43;
         case 32 -> 30;
         case 33 -> 37;
         case 34 -> 42;
         case 35 -> 23;
         case 36 -> 7;
         case 37 -> 61;
         case 38 -> 25;
         case 39 -> 41;
         case 40 -> 38;
         case 41 -> 59;
         case 42 -> 24;
         case 43 -> 40;
         case 44 -> 47;
         case 45 -> 36;
         case 46 -> 3;
         case 47 -> 53;
         case 48 -> 22;
         case 49 -> 5;
         case 50 -> 20;
         case 51 -> 27;
         case 52 -> 13;
         case 53 -> 55;
         case 54 -> 58;
         case 55 -> 56;
         case 56 -> 6;
         case 57 -> 45;
         case 58 -> 0;
         case 59 -> 46;
         case 60 -> 11;
         case 61 -> 28;
         case 62 -> 18;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\u0002h\".";
      b[1] = "!_VdG";
      b[2] = "qF@E";
      b[3] = "ds?-f8o|.b\u001b |{'+";
      b[4] = double.class;
      e[4] = "java/lang/Double";
      b[5] = "\u0004\u001dHs";
      b[6] = "o#}w6nd,l8W`o'hb";
      b[7] = "%\u001cGkF(g\u0016D=x:$'\reB\u007fe@P7G$\u0019";
      b[8] = "M\"A\u007f`UC#\u0005OHm =\u001e f\u0010_)\u0001>\u000b";
      b[9] = "\u0019\u001d\u0003\u001aO\u0018[\u0017\u0000Lq\ni&I\u0014KOYA\u0014FN\u0014%";
      b[10] = "\u001ehf\n(fB$h\u000fP3'.s\u000f?3]\u007f~B.X\u001c*-I,?Ax(\u0012Pc\u0019.,\u000e7>K+wr";
      b[11] = "\u0007^fpF\u001b\u0013Ax\u001d\u001bd\u0007^fpF\u001b\u0013Ax";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, C3.class.getClassLoader());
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

      String var6 = e[var4];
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
            var12 = b(480823298924070L, 0L);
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

      String var6 = e[var4];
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
            var23 = b(480823298924070L, 0L);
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
            var23 = b(480823298924070L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 250 && var8 != 's' && var8 != 'f') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 210) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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
         throw new RuntimeException("a/C3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
