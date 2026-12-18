package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public record MU(m properties, dK bV, List<b5> m_, Gz pg) implements N {
   public static final int z = 64;
   private static final long a = odd.vR(MethodHandles.lookup().lookupClass());
   private static final Object[] e = new Object[11];
   private static final String[] i = new String[11];

   public MU(m properties, dK bV, List<b5> m_, Gz pg) {
      long var5 = a ^ 3858102968132L;
      super();
      Objects.requireNonNull(properties, null);
      Objects.requireNonNull(bV, null);
      m_ = d<"L">(null, m_, 5023458979557296330L, var5);
      if (m_.size() < 2) {
         m_.size();
         throw new IllegalArgumentException((String)null);
      }

      if (m_.size() > 64) {
         m_.size();
         throw new IllegalArgumentException((String)null);
      }

      double var7 = -1.0;

      for (b5 var10 : m_) {
         if (d<"y">(var10, 5023005999452092735L, var5) < var7) {
            d<"y">(var10, 5023005999452092735L, var5);
            throw new IllegalArgumentException((String)null);
         }

         var7 = d<"y">(var10, 5023005999452092735L, var5);
      }

      Objects.requireNonNull(pg, null);
      double var12 = d<"y">(pg, 5023097426095554299L, var5);
      if (Double.isFinite(var12) && !(Math.abs(var12) <= 1.0E-12)) {
         d<"y">(pg, 5022928193977438473L, var5);
         this.properties = properties;
         this.bV = bV;
         this.m_ = m_;
         this.pg = pg;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }

   static {
      c();
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 20;
         case 1 -> 63;
         case 2 -> 5;
         case 3 -> 56;
         case 4 -> 46;
         case 5 -> 28;
         case 6 -> 17;
         case 7 -> 62;
         case 8 -> 16;
         case 9 -> 58;
         case 10 -> 57;
         case 11 -> 8;
         case 12 -> 1;
         case 13 -> 51;
         case 14 -> 31;
         case 15 -> 48;
         case 16 -> 10;
         case 17 -> 11;
         case 18 -> 19;
         case 19 -> 54;
         case 20 -> 36;
         case 21 -> 24;
         case 22 -> 26;
         case 23 -> 4;
         case 24 -> 2;
         case 25 -> 18;
         case 26 -> 13;
         case 27 -> 37;
         case 28 -> 60;
         case 29 -> 23;
         case 30 -> 0;
         case 31 -> 42;
         case 32 -> 50;
         case 33 -> 22;
         case 34 -> 53;
         case 35 -> 44;
         case 36 -> 15;
         case 37 -> 59;
         case 38 -> 27;
         case 39 -> 32;
         case 40 -> 35;
         case 41 -> 52;
         case 42 -> 38;
         case 43 -> 45;
         case 44 -> 30;
         case 45 -> 7;
         case 46 -> 21;
         case 47 -> 12;
         case 48 -> 14;
         case 49 -> 33;
         case 50 -> 6;
         case 51 -> 43;
         case 52 -> 29;
         case 53 -> 49;
         case 54 -> 41;
         case 55 -> 40;
         case 56 -> 9;
         case 57 -> 25;
         case 58 -> 34;
         case 59 -> 39;
         case 60 -> 55;
         case 61 -> 61;
         case 62 -> 3;
         default -> 47;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      e[0] = "\u0002YIL";
      e[1] = "S5*=p\u0012X:;r\r\nK=2;";
      e[2] = "8\u0000<b\u001d^&\b&-\u007fB!\u0015";
      e[3] = "Fl\u0007,";
      e[4] = double.class;
      i[4] = "java/lang/Double";
      e[5] = "|X\f~";
      e[6] = "\u001fI\\K+N\u0014FM\u0004J@\u001fMI^";
      e[7] = "-\u0007v%j\n![p\u001bLl>\u001c{'4\bv\u0006%\u001b0\b3\u000ebc0\r<\u001c\u001b\"m\u0011%\u001cc\"h\u001e7e";
      e[8] = "\u0010\u001e\u00155\\\tU\u0013\u0006(,T*F\u001d?LA\u0012\u0003\u0010,Q1";
      e[9] = "a\u0003.6\u0015L2O5wg(\u0005?dw\u000b\u000b'_3!\u001fJ]";
      e[10] = "\u007fOOJ1/:B\\WA}E\u0016\u0014F<m%ABR}\u0017";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, MU.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(471782208690511L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(471782208690511L, 0L);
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
            var23 = j(471782208690511L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'D' && var8 != 251 && var8 != 'C' && var8 != 186) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'D') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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
         throw new RuntimeException("a/MU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
