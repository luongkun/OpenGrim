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

public record Cg(long ax, boolean Fg, bm xo) {
   static final Cg Y;
   private static final long a = odd.lO(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[10];
   private static final String[] c = new String[10];

   public Cg(long ax, boolean Fg, bm xo) {
      assert ax >= 1L && (!Fg || ax == 1L) && xo != null : ax + ", " + Fg + ", " + xo;
      this.ax = ax;
      this.Fg = Fg;
      this.xo = xo;
   }

   static Cg B(int var0, bm var1, long var2) {
      long var4 = a ^ 7370544864954L;
      Objects.requireNonNull(var1, null);
      if (var0 < 1) {
         throw new IllegalArgumentException((String)null);
      }

      if (var0 > 1) {
         a<"M">(var2, -2655686051063754280L, var4);
         if (var2 > Long.MAX_VALUE / var0) {
            throw new IllegalArgumentException((String)null);
         }
      }

      return new Cg(var0, false, var1);
   }

   static Cg V(bm var0, long var1) {
      long var3 = a ^ 134576709364562L;
      Objects.requireNonNull(var0, null);
      a<"M">(var1, 7984151285700174896L, var3);
      return new Cg(1L, true, var0);
   }

   boolean F() {
      return this.Fg || this.ax > 1L;
   }

   public boolean L(long var1, long var3) {
      return !this.Fg && var1 >= var3 * this.ax;
   }

   public boolean M() {
      long var1 = a ^ 140718012715756L;
      return !this.Fg && this.xo == a<"ü">(-2921986308970074371L, var1) && this.ax % 2L == 0L;
   }

   public boolean W(long var1) {
      long var3 = a ^ 5697762138548L;
      return this.xo == a<"ü">(2029854849020421541L, var3) && (var1 & 1L) == 1L;
   }

   public long d(long var1, long var3) {
      long var5 = a ^ 137974592973659L;
      long var7 = a<"È">(this, -5852564752498858684L, var5) ? var1 % var3 : var1;
      return Math.max(0L, var3 - var7);
   }

   private static void O(long var0) {
      if (var0 == 0L) {
         throw new IllegalArgumentException((String)null);
      }
   }

   static {
      long var0 = a ^ 23484945930312L;
      a();
      Y = new Cg(1L, false, a<"ü">(-7073874048165830489L, var0));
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
         case 0 -> 11;
         case 1 -> 62;
         case 2 -> 43;
         case 3 -> 38;
         case 4 -> 20;
         case 5 -> 46;
         case 6 -> 22;
         case 7 -> 47;
         case 8 -> 37;
         case 9 -> 18;
         case 10 -> 35;
         case 11 -> 28;
         case 12 -> 8;
         case 13 -> 48;
         case 14 -> 15;
         case 15 -> 61;
         case 16 -> 16;
         case 17 -> 53;
         case 18 -> 19;
         case 19 -> 60;
         case 20 -> 17;
         case 21 -> 56;
         case 22 -> 58;
         case 23 -> 54;
         case 24 -> 13;
         case 25 -> 6;
         case 26 -> 34;
         case 27 -> 29;
         case 28 -> 45;
         case 29 -> 14;
         case 30 -> 26;
         case 31 -> 41;
         case 32 -> 7;
         case 33 -> 49;
         case 34 -> 55;
         case 35 -> 5;
         case 36 -> 27;
         case 37 -> 59;
         case 38 -> 39;
         case 39 -> 4;
         case 40 -> 23;
         case 41 -> 44;
         case 42 -> 32;
         case 43 -> 21;
         case 44 -> 10;
         case 45 -> 12;
         case 46 -> 2;
         case 47 -> 63;
         case 48 -> 3;
         case 49 -> 51;
         case 50 -> 30;
         case 51 -> 9;
         case 52 -> 31;
         case 53 -> 33;
         case 54 -> 50;
         case 55 -> 24;
         case 56 -> 1;
         case 57 -> 36;
         case 58 -> 52;
         case 59 -> 57;
         case 60 -> 42;
         case 61 -> 0;
         case 62 -> 40;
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
      b[0] = "g\b$W";
      b[1] = long.class;
      c[1] = "java/lang/Long";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = ";OlV";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "IJ@#E<BEQl$2INU6";
      b[6] = "\u0014\u0012cF\u001c:\u0003\u0016a<6SC\u0003{N\u001b7\u0004\u0015.Yx";
      b[7] = "\u000f\u0018\\/PhEOB9i\u00175\u001e\u00021\u0015h\fTU/\u0003";
      b[8] = "=\u0004&FulwS8PL\u0007\u0007\u0002xX0l>H/F&";
      b[9] = ":5\bm\u0017\u0004-1\n\u00174mndJg\n\\<nHfsT%:J+H\u0001m8\u0018\u0017";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Cg.class.getClassLoader());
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
            var12 = b(392848169122006L, 0L);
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

   private static Method e(long var0, long var2) {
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
            var23 = b(392848169122006L, 0L);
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
            var23 = b(392848169122006L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 211 && var8 != 252 && var8 != 'U') {
            var11 = e(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 252) {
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
         throw new RuntimeException("a/Cg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
