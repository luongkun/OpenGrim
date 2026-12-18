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
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;

public record D_(int E0, int Et, int EH, List<CNj> lk, int Ep, SO HZ) {
   public static final int y = 15;
   private static final int C = 1;
   private static final int e = 2;
   private static final int U = 4;
   private static final int V = 8;
   private static final long a = odd.tj(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   public D_(int E0, int Et, int EH, List<CNj> lk, int Ep, SO HZ) {
      Objects.requireNonNull(lk, null);
      if (lk.isEmpty()) {
         throw new IllegalArgumentException((String)null);
      }

      lk = List.copyOf(lk);
      Objects.requireNonNull(HZ, null);
      this.E0 = E0;
      this.Et = Et;
      this.EH = EH;
      this.lk = lk;
      this.Ep = Ep;
      this.HZ = HZ;
   }

   public D_(int var1, int var2, int var3, List<CNj> var4) {
      long var5 = a ^ 1766183183091L;
      this(var1, var2, var3, var4, 0, a<"Ý">(-5154374264041781679L, var5));
   }

   public wX D() {
      return new wX(this.E0, this.Et, this.EH);
   }

   public D_ R(int var1) {
      return new D_(this.E0, this.Et, this.EH, this.lk, this.Ep | var1, this.HZ);
   }

   public D_ O(Set<wX> var1) {
      long var2 = a ^ 132897855024437L;
      return new D_(this.E0, this.Et, this.EH, this.lk, this.Ep, a<"d">(this.HZ, var1, -5210287575835337685L, var2));
   }

   public D_ J(Set<wX> var1) {
      long var2 = a ^ 44121218313908L;
      return new D_(this.E0, this.Et, this.EH, this.lk, this.Ep, a<"Ç">(var1, 8374383446108010181L, var2));
   }

   public int Q(int var1, int var2) {
      int var3 = var1 - this.E0;
      int var4 = var2 - this.EH;
      if (Math.abs(var3) >= Math.abs(var4)) {
         return var3 > 0 ? 2 : 1;
      } else {
         return var4 > 0 ? 8 : 4;
      }
   }

   public static int C(iq var0) {
      long var1 = a ^ 11561216625083L;

      return switch (a<"Ý">(-3226823085009317452L, var1)[var0.ordinal()]) {
         case 1 -> 1;
         case 2 -> 2;
         case 3 -> 4;
         case 4 -> 8;
         default -> {
            String.valueOf(var0);
            throw new IllegalArgumentException((String)null);
         }
      };
   }

   boolean Z(int var1, int var2, int var3, double var4) {
      long var6 = a ^ 50689751927069L;
      if (Math.abs(this.E0 - var1) <= 7
         && Math.abs(this.Et - var2) <= 7
         && Math.abs(this.EH - var3) <= 7
         && var2 >= a<"d">(this.HZ, 6025814282711032046L, var6)) {
         boolean var8 = a<"d">(this.HZ, var1, var2, var3, 6025415669879110724L, var6);
         if (!a<"d">(this.HZ, 6023977227268275944L, var6) && !var8) {
            if ((this.Ep & a<"d">(this, var1, var3, 6025725112377015049L, var6)) != 0) {
               return false;
            }

            for (int var9 = 0; var9 < this.lk.size(); var9++) {
               if (a<"d">(this.lk.get(var9), var1, var2, var3, var4, 6025385427320245942L, var6)) {
                  return true;
               }
            }

            return false;
         } else {
            return var8 && a<"d">(this.HZ, 6023977227268275944L, var6);
         }
      } else {
         return false;
      }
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
         case 0 -> 42;
         case 1 -> 8;
         case 2 -> 5;
         case 3 -> 31;
         case 4 -> 41;
         case 5 -> 30;
         case 6 -> 4;
         case 7 -> 17;
         case 8 -> 26;
         case 9 -> 2;
         case 10 -> 46;
         case 11 -> 52;
         case 12 -> 22;
         case 13 -> 10;
         case 14 -> 61;
         case 15 -> 36;
         case 16 -> 63;
         case 17 -> 60;
         case 18 -> 43;
         case 19 -> 7;
         case 20 -> 6;
         case 21 -> 37;
         case 22 -> 38;
         case 23 -> 44;
         case 24 -> 9;
         case 25 -> 24;
         case 26 -> 13;
         case 27 -> 0;
         case 28 -> 40;
         case 29 -> 58;
         case 30 -> 32;
         case 31 -> 20;
         case 32 -> 50;
         case 33 -> 12;
         case 34 -> 51;
         case 35 -> 39;
         case 36 -> 59;
         case 37 -> 1;
         case 38 -> 54;
         case 39 -> 56;
         case 40 -> 14;
         case 41 -> 53;
         case 42 -> 47;
         case 43 -> 15;
         case 44 -> 45;
         case 45 -> 18;
         case 46 -> 48;
         case 47 -> 28;
         case 48 -> 23;
         case 49 -> 35;
         case 50 -> 62;
         case 51 -> 29;
         case 52 -> 33;
         case 53 -> 16;
         case 54 -> 3;
         case 55 -> 11;
         case 56 -> 49;
         case 57 -> 19;
         case 58 -> 34;
         case 59 -> 25;
         case 60 -> 27;
         case 61 -> 55;
         case 62 -> 21;
         default -> 57;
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
      b[0] = "\u007f)\u0005\u0017";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = boolean.class;
      c[2] = "java/lang/Boolean";
      b[3] = "nNxH";
      b[4] = "\u0000)\f^\u001f";
      b[5] = double.class;
      c[5] = "java/lang/Double";
      b[6] = "\u00012\u0007\"Hz\u001f:\u001dm5j\u001f";
      b[7] = "(=!5";
      b[8] = "\u000b\u0007";
      b[9] = "Zfs\u001c/QQibSN_Zbf\t";
      b[10] = "B{OiI\b\u001b.VWaHxz\bj\u0006\\\u0018}](\\6";
      b[11] = "9\u0000X~\"+s\u001a\u0006&\u0012\f\u0003SZ\"-?cT\u000f`wU:P] x5=\u0005\u001fz\u0012l9W_urkl\u0015\u0005\u001f";
      b[12] = "z5RYUp>8_\u0010(kA`\u0019\u0016\u0017s!gLTM\u0019xc\u001e\u0014By\u007f6\\N( {d\u001cAH'.&F+\u0013b07SSOg+c#\u0012Rdx%MLRh\u007fY";
      b[13] = "\u0016S\r\u0018W\u000eM\f\u001fXm\u001d+V\u0014E\u001f\b\u001a\t\u0017[\u0007";
      b[14] = "9}^G|F`(Gyix?.O@5\bz%F\b\fB;8\u001d\t2\u001bn!#";
      b[15] = "df\u001a`Y-=3\u0003^y\u0013gdZaCs`1\u0018;)*dcX4I-1!\u0002^\u0010)ca\r>\u0017|!;ggSng\"\t9Sb`^";
      b[16] = "e\tgK^w<\\~uB+_\b`\b\u001751V`\u0004\u0010I";
      b[17] = "\u0001!,bINXt5\\Dp\u0007r=e\u0000\u0000By4-9J\u0003do,\u0007\u0013V}Q";
      b[18] = "t2zx-M-gcF\u0017st2zx-M-gc";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, D_.class.getClassLoader());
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
            var12 = b(683348368244925L, 0L);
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
            var23 = b(683348368244925L, 0L);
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
            var23 = b(683348368244925L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 226 && var8 != 253 && var8 != 221 && var8 != '$') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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
         throw new RuntimeException("a/D_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
