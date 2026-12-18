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

public record CNj(double Lq, double Lh, double L5, iq M_, boolean pJ) {
   private static final long a = odd.rj(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   public CNj(double Lq, double Lh, double L5, iq M_, boolean pJ) {
      Objects.requireNonNull(M_, null);
      this.Lq = Lq;
      this.Lh = Lh;
      this.L5 = L5;
      this.M_ = M_;
      this.pJ = pJ;
   }

   boolean z(int var1, int var2, int var3, double var4) {
      long var6 = a ^ 136927004640692L;
      double var8 = var1 + 0.5 - this.Lq;
      double var10 = var2 + 1.62 - this.Lh;
      double var12 = var3 + 0.5 - this.L5;
      double var14 = var8 * a<"d">(this.M_, -3060352493006599782L, var6)
         + var10 * a<"d">(this.M_, -3061137527564132988L, var6)
         + var12 * a<"d">(this.M_, -3061058821324879235L, var6);
      double var16 = a<"d">(a<"d">(this.M_, -3060315304890879551L, var6), -3060407059112329883L, var6) ? 0.3 : 1.0;
      return !(var14 < var16) && !(var8 * var8 + var10 * var10 + var12 * var12 > var4 * var4)
         ? !this.pJ || !a<"d">(this, var1, var2, var3, -3060244745057304274L, var6)
         : false;
   }

   private boolean E(int var1, int var2, int var3) {
      long var4 = a ^ 33340325974741L;
      int var6 = (int)Math.floor(this.Lq + a<"d">(this.M_, 4820561639662018299L, var4) * 0.5);
      int var7 = (int)Math.floor(this.Lh + a<"d">(this.M_, 4820476100991617765L, var4) * 0.5);
      int var8 = (int)Math.floor(this.L5 + a<"d">(this.M_, 4820414978868337948L, var4) * 0.5);
      boolean var9 = Math.abs(var6 - var1) + Math.abs(var8 - var3) <= 1;
      return var9 && (var7 == var2 || var7 == var2 + 1);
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
         case 0 -> 18;
         case 1 -> 25;
         case 2 -> 4;
         case 3 -> 33;
         case 4 -> 19;
         case 5 -> 47;
         case 6 -> 9;
         case 7 -> 44;
         case 8 -> 62;
         case 9 -> 14;
         case 10 -> 38;
         case 11 -> 0;
         case 12 -> 22;
         case 13 -> 37;
         case 14 -> 51;
         case 15 -> 52;
         case 16 -> 58;
         case 17 -> 13;
         case 18 -> 63;
         case 19 -> 26;
         case 20 -> 21;
         case 21 -> 7;
         case 22 -> 56;
         case 23 -> 61;
         case 24 -> 34;
         case 25 -> 23;
         case 26 -> 20;
         case 27 -> 45;
         case 28 -> 27;
         case 29 -> 42;
         case 30 -> 49;
         case 31 -> 11;
         case 32 -> 12;
         case 33 -> 2;
         case 34 -> 30;
         case 35 -> 24;
         case 36 -> 39;
         case 37 -> 60;
         case 38 -> 43;
         case 39 -> 54;
         case 40 -> 35;
         case 41 -> 50;
         case 42 -> 55;
         case 43 -> 41;
         case 44 -> 1;
         case 45 -> 17;
         case 46 -> 36;
         case 47 -> 53;
         case 48 -> 6;
         case 49 -> 31;
         case 50 -> 29;
         case 51 -> 10;
         case 52 -> 59;
         case 53 -> 5;
         case 54 -> 32;
         case 55 -> 40;
         case 56 -> 3;
         case 57 -> 28;
         case 58 -> 57;
         case 59 -> 15;
         case 60 -> 48;
         case 61 -> 16;
         case 62 -> 8;
         default -> 46;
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
      b[0] = "\u001d?^\u0006";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "M^k|";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = "m\u0014#\u00022";
      b[5] = "*k\u0004V`I!d\u0015\u0019\u0001G*o\u0011C";
      b[6] = "*Pdd1+{Rg]-Gy\u0003cg3?)^leV";
      b[7] = "8$2|_\ri&1Efakw5\u007f]\u0019;*:}8";
      b[8] = "\fx\u0006\u007fpDD>\u00040\u0015y5:\u0010\u007fxUR\u007f\u000ec,$";
      b[9] = "@n\"\u001ar`\u0011l!#V\f\u0013=%\u0019ptC`*\u001b\u0015";
      b[10] = "[G\u0012[Ny\nE\u0011bp\u0015\bR\u0005\u001dLu@\u0014\u0007R)";
      b[11] = "p\u000eIC\u0000\u001dv\u001b\u001eDf5JGOH\\\u001d2\u0017\u0012G^xs@\u0013\u0010\u0003\u0000#\u001d\u001c\u0012fAt\u001cKO\u001e\u0011)\u0013I*\\\u001c5\u0013\u0000M\u0019\u0002)Gq";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CNj.class.getClassLoader());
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
            var12 = b(403982274608594L, 0L);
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
            var23 = b(403982274608594L, 0L);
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
            var23 = b(403982274608594L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 170 && var8 != 't' && var8 != 'C' && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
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
         throw new RuntimeException("a/CNj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
