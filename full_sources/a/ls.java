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

public record ls(double UO, double Ui, double UW, double Us) {
   private static final long a = odd.pR(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public ls(double UO, double Ui, double UW, double Us) {
      long var9 = a ^ 51543504141519L;
      super();
      a<"Ø">(null, UO, 5243507227362926772L, var9);
      a<"Ø">(null, Ui, 5243507227362926772L, var9);
      a<"Ø">(null, UW, 5243507227362926772L, var9);
      a<"Ø">(null, Us, 5243507227362926772L, var9);
      if (!(UW < UO) && !(Us < Ui)) {
         this.UO = UO;
         this.Ui = Ui;
         this.UW = UW;
         this.Us = Us;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }

   public static ls G(double var0, double var2) {
      long var4 = a ^ 103172041803086L;
      return new ls(0.0, 0.0, a<"Ø">(null, var0, 8161966204281074076L, var4), a<"Ø">(null, var2, 8161966204281074076L, var4));
   }

   public double Y() {
      return this.UW - this.UO;
   }

   public double U() {
      return this.Us - this.Ui;
   }

   public pL q() {
      return new pL((this.UO + this.UW) * 0.5, (this.Ui + this.Us) * 0.5);
   }

   public ls F(double var1, double var3, double var5, double var7) {
      long var9 = a ^ 92690511182716L;
      a<"Ø">(null, var1, 5726090103834775470L, var9);
      a<"Ø">(null, var3, 5726090103834775470L, var9);
      a<"Ø">(null, var5, 5726090103834775470L, var9);
      a<"Ø">(null, var7, 5726090103834775470L, var9);
      return new ls(this.UO - var1, this.Ui - var3, this.UW + var5, this.Us + var7);
   }

   public ls C(ls var1) {
      return new ls(Math.min(this.UO, var1.UO), Math.min(this.Ui, var1.Ui), Math.max(this.UW, var1.UW), Math.max(this.Us, var1.Us));
   }

   public ls w(ls var1) {
      double var2 = Math.max(this.UO, var1.UO);
      double var4 = Math.max(this.Ui, var1.Ui);
      double var6 = Math.min(this.UW, var1.UW);
      double var8 = Math.min(this.Us, var1.Us);
      return !(var6 < var2) && !(var8 < var4) ? new ls(var2, var4, var6, var8) : new ls(var2, var4, var2, var4);
   }

   public ls h(CNk var1) {
      long var2 = a ^ 111139430969883L;
      double var4 = a<"o">(var1, -4174714652031709687L, var2) * this.UO;
      double var6 = a<"o">(var1, -4174714652031709687L, var2) * this.UW;
      double var8 = a<"o">(var1, -4173847278434553749L, var2) * this.Ui;
      double var10 = a<"o">(var1, -4173847278434553749L, var2) * this.Us;
      double var12 = a<"o">(var1, -4174467353164946338L, var2) * this.UO;
      double var14 = a<"o">(var1, -4174467353164946338L, var2) * this.UW;
      double var16 = a<"o">(var1, -4173743018747925852L, var2) * this.Ui;
      double var18 = a<"o">(var1, -4173743018747925852L, var2) * this.Us;
      return new ls(
         Math.min(var4, var6) + Math.min(var8, var10) + a<"o">(var1, -4174654389479935803L, var2),
         Math.min(var12, var14) + Math.min(var16, var18) + a<"o">(var1, -4173969261900179645L, var2),
         Math.max(var4, var6) + Math.max(var8, var10) + a<"o">(var1, -4174654389479935803L, var2),
         Math.max(var12, var14) + Math.max(var16, var18) + a<"o">(var1, -4173969261900179645L, var2)
      );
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
         case 0 -> 19;
         case 1 -> 53;
         case 2 -> 37;
         case 3 -> 27;
         case 4 -> 8;
         case 5 -> 3;
         case 6 -> 46;
         case 7 -> 20;
         case 8 -> 59;
         case 9 -> 56;
         case 10 -> 32;
         case 11 -> 44;
         case 12 -> 7;
         case 13 -> 4;
         case 14 -> 47;
         case 15 -> 24;
         case 16 -> 33;
         case 17 -> 43;
         case 18 -> 21;
         case 19 -> 31;
         case 20 -> 9;
         case 21 -> 2;
         case 22 -> 23;
         case 23 -> 0;
         case 24 -> 17;
         case 25 -> 51;
         case 26 -> 39;
         case 27 -> 55;
         case 28 -> 52;
         case 29 -> 48;
         case 30 -> 50;
         case 31 -> 28;
         case 32 -> 30;
         case 33 -> 16;
         case 34 -> 36;
         case 35 -> 63;
         case 36 -> 54;
         case 37 -> 1;
         case 38 -> 45;
         case 39 -> 26;
         case 40 -> 49;
         case 41 -> 38;
         case 42 -> 29;
         case 43 -> 14;
         case 44 -> 5;
         case 45 -> 15;
         case 46 -> 22;
         case 47 -> 25;
         case 48 -> 40;
         case 49 -> 58;
         case 50 -> 42;
         case 51 -> 6;
         case 52 -> 61;
         case 53 -> 11;
         case 54 -> 12;
         case 55 -> 10;
         case 56 -> 35;
         case 57 -> 60;
         case 58 -> 34;
         case 59 -> 18;
         case 60 -> 41;
         case 61 -> 57;
         case 62 -> 13;
         default -> 62;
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
      b[0] = "i\u0012\u0002Dr";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "7tOE";
      b[3] = "7^62&R<Q'}[J/V.4";
      b[4] = " +8u\r\u0017+$):l\u0019 /-`";
      b[5] = "'\u0005mtLf&\u00013NnYx\u0017?4E?p\u001bo7*";
      b[6] = "zefwR.{a8Mx\u0011%w47[w-{d44";
      b[7] = "\u000b\u001b*f\bD\n\u001ft\\6{T\tx&\u0001\u001d\\\u0005(%n";
      b[8] = "9(\u0005%6T8,[\u001f(kf:We?\rn6\u0007fP";
      b[9] = "{j\u0011\u0014L -`\u001b\u0010p6B3\u001eW\u0014k0t_\u001f\u000fZ{`L\u0014\u001f<sl\u001c\u0017pc+eZ\u0001\u0016k'5Yn";
      b[10] = "wEM\u0019v\u0016!OG\u001dJ\u0007N\u001cBZ.]<[\u0003\u00125lwO\u0010\u0019%\n\u007fC@\u001aJU'J\u0006\f,]+\u001a\u0005c";
      b[11] = "-\"/T5r,&qn\u001aMr0}\u0014<+z<-\u0017S";
      b[12] = "R\u0001R\u0006x)S\u0005\f<g\u0016\r\u0013\u0000Fqp\u0005\u001fPE\u001e";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ls.class.getClassLoader());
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
            var12 = b(306131748901758L, 0L);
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
            var23 = b(306131748901758L, 0L);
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
            var23 = b(306131748901758L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 252 && var8 != 162 && var8 != 213) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 216) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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
         throw new RuntimeException("a/ls" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
