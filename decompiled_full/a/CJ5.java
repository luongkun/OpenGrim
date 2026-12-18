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

public record CJ5(double LA, double L2, double Lx, double LP, double L0, double LT, double Li, double Lf, double LY, double LU, double L1, double Lu) {
   public static final int c = 12;
   public static final CJ5 M = new CJ5(1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0);
   private static final long a = odd.fP(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[18];
   private static final String[] d = new String[18];

   public static CJ5 M(cI var0) {
      long var1 = a ^ 30196816091427L;
      return new CJ5(
         1.0,
         0.0,
         0.0,
         a<"ô">(var0, -5060840575041567526L, var1),
         0.0,
         1.0,
         0.0,
         a<"ô">(var0, -5060082389441032178L, var1),
         0.0,
         0.0,
         1.0,
         a<"ô">(var0, -5059880367268362062L, var1)
      );
   }

   public static CJ5 M(s1 var0) {
      long var1 = a ^ 40856050053106L;
      s1 var3 = a<"ô">(var0, 1087540321069954270L, var1);
      double var4 = a<"ô">(var3, 1085424002451387162L, var1);
      double var6 = a<"ô">(var3, 1087410268506615959L, var1);
      double var8 = a<"ô">(var3, 1087269266562171178L, var1);
      double var10 = a<"ô">(var3, 1087015253502139607L, var1);
      return new CJ5(
         1.0 - 2.0 * (var6 * var6 + var8 * var8),
         2.0 * (var4 * var6 - var10 * var8),
         2.0 * (var4 * var8 + var10 * var6),
         0.0,
         2.0 * (var4 * var6 + var10 * var8),
         1.0 - 2.0 * (var4 * var4 + var8 * var8),
         2.0 * (var6 * var8 - var10 * var4),
         0.0,
         2.0 * (var4 * var8 - var10 * var6),
         2.0 * (var6 * var8 + var10 * var4),
         1.0 - 2.0 * (var4 * var4 + var6 * var6),
         0.0
      );
   }

   public static CJ5 k(cI var0) {
      long var1 = a ^ 103903976309611L;
      return new CJ5(
         a<"ô">(var0, -2050248638883045742L, var1),
         0.0,
         0.0,
         0.0,
         0.0,
         a<"ô">(var0, -2049493973792323002L, var1),
         0.0,
         0.0,
         0.0,
         0.0,
         a<"ô">(var0, -2049150560751758598L, var1),
         0.0
      );
   }

   public CJ5 k(CJ5 var1) {
      Objects.requireNonNull(var1, null);
      if (this == M) {
         return var1;
      } else {
         return var1 == M
            ? this
            : new CJ5(
               this.LA * var1.LA + this.L2 * var1.L0 + this.Lx * var1.LY,
               this.LA * var1.L2 + this.L2 * var1.LT + this.Lx * var1.LU,
               this.LA * var1.Lx + this.L2 * var1.Li + this.Lx * var1.L1,
               this.LA * var1.LP + this.L2 * var1.Lf + this.Lx * var1.Lu + this.LP,
               this.L0 * var1.LA + this.LT * var1.L0 + this.Li * var1.LY,
               this.L0 * var1.L2 + this.LT * var1.LT + this.Li * var1.LU,
               this.L0 * var1.Lx + this.LT * var1.Li + this.Li * var1.L1,
               this.L0 * var1.LP + this.LT * var1.Lf + this.Li * var1.Lu + this.Lf,
               this.LY * var1.LA + this.LU * var1.L0 + this.L1 * var1.LY,
               this.LY * var1.L2 + this.LU * var1.LT + this.L1 * var1.LU,
               this.LY * var1.Lx + this.LU * var1.Li + this.L1 * var1.L1,
               this.LY * var1.LP + this.LU * var1.Lf + this.L1 * var1.Lu + this.Lu
            );
      }
   }

   public void o(double[] var1, int var2) {
      assert var2 >= 0 && var2 + 12 <= var1.length : "offset " + var2 + " leaves no room for 12 in " + var1.length;
      double var3 = var1[var2];
      double var5 = var1[var2 + 1];
      double var7 = var1[var2 + 2];
      double var9 = var1[var2 + 3];
      double var11 = var1[var2 + 4];
      double var13 = var1[var2 + 5];
      double var15 = var1[var2 + 6];
      double var17 = var1[var2 + 7];
      double var19 = var1[var2 + 8];
      double var21 = var1[var2 + 9];
      double var23 = var1[var2 + 10];
      double var25 = var1[var2 + 11];
      var1[var2] = this.LA * var3 + this.L2 * var11 + this.Lx * var19;
      var1[var2 + 1] = this.LA * var5 + this.L2 * var13 + this.Lx * var21;
      var1[var2 + 2] = this.LA * var7 + this.L2 * var15 + this.Lx * var23;
      var1[var2 + 3] = this.LA * var9 + this.L2 * var17 + this.Lx * var25 + this.LP;
      var1[var2 + 4] = this.L0 * var3 + this.LT * var11 + this.Li * var19;
      var1[var2 + 5] = this.L0 * var5 + this.LT * var13 + this.Li * var21;
      var1[var2 + 6] = this.L0 * var7 + this.LT * var15 + this.Li * var23;
      var1[var2 + 7] = this.L0 * var9 + this.LT * var17 + this.Li * var25 + this.Lf;
      var1[var2 + 8] = this.LY * var3 + this.LU * var11 + this.L1 * var19;
      var1[var2 + 9] = this.LY * var5 + this.LU * var13 + this.L1 * var21;
      var1[var2 + 10] = this.LY * var7 + this.LU * var15 + this.L1 * var23;
      var1[var2 + 11] = this.LY * var9 + this.LU * var17 + this.L1 * var25 + this.Lu;
   }

   public cI j(cI var1) {
      long var2 = a ^ 44439516981328L;
      return new cI(
         this.LA * a<"ô">(var1, 628106270060262825L, var2)
            + this.L2 * a<"ô">(var1, 627630906983113085L, var2)
            + this.Lx * a<"ô">(var1, 627269739095243201L, var2)
            + this.LP,
         this.L0 * a<"ô">(var1, 628106270060262825L, var2)
            + this.LT * a<"ô">(var1, 627630906983113085L, var2)
            + this.Li * a<"ô">(var1, 627269739095243201L, var2)
            + this.Lf,
         this.LY * a<"ô">(var1, 628106270060262825L, var2)
            + this.LU * a<"ô">(var1, 627630906983113085L, var2)
            + this.L1 * a<"ô">(var1, 627269739095243201L, var2)
            + this.Lu
      );
   }

   public cI d(cI var1) {
      long var2 = a ^ 26358863267239L;
      return new cI(
         this.LA * a<"ô">(var1, 2684220973146839134L, var2)
            + this.L2 * a<"ô">(var1, 2684978188378557578L, var2)
            + this.Lx * a<"ô">(var1, 2685197691577603126L, var2),
         this.L0 * a<"ô">(var1, 2684220973146839134L, var2)
            + this.LT * a<"ô">(var1, 2684978188378557578L, var2)
            + this.Li * a<"ô">(var1, 2685197691577603126L, var2),
         this.LY * a<"ô">(var1, 2684220973146839134L, var2)
            + this.LU * a<"ô">(var1, 2684978188378557578L, var2)
            + this.L1 * a<"ô">(var1, 2685197691577603126L, var2)
      );
   }

   public double LB() {
      return this.LA * (this.LT * this.L1 - this.Li * this.LU)
         - this.L2 * (this.L0 * this.L1 - this.Li * this.LY)
         + this.Lx * (this.L0 * this.LU - this.LT * this.LY);
   }

   public CJ5 X() {
      long var1 = a ^ 71584334768662L;
      double var3 = a<"ô">(this, -3822378843605839871L, var1);
      if (var3 == 0.0) {
         throw new ArithmeticException("affine transform is not invertible: " + this);
      }

      double var5 = 1.0 / var3;
      double var7 = (this.LT * this.L1 - this.Li * this.LU) * var5;
      double var9 = (this.Lx * this.LU - this.L2 * this.L1) * var5;
      double var11 = (this.L2 * this.Li - this.Lx * this.LT) * var5;
      double var13 = (this.Li * this.LY - this.L0 * this.L1) * var5;
      double var15 = (this.LA * this.L1 - this.Lx * this.LY) * var5;
      double var17 = (this.Lx * this.L0 - this.LA * this.Li) * var5;
      double var19 = (this.L0 * this.LU - this.LT * this.LY) * var5;
      double var21 = (this.L2 * this.LY - this.LA * this.LU) * var5;
      double var23 = (this.LA * this.LT - this.L2 * this.L0) * var5;
      return new CJ5(
         var7,
         var9,
         var11,
         -(var7 * this.LP + var9 * this.Lf + var11 * this.Lu),
         var13,
         var15,
         var17,
         -(var13 * this.LP + var15 * this.Lf + var17 * this.Lu),
         var19,
         var21,
         var23,
         -(var19 * this.LP + var21 * this.Lf + var23 * this.Lu)
      );
   }

   public CJ5 p() {
      long var1 = a ^ 55978979274301L;
      if (a<"ô">(this, 1071677779018454058L, var1) == 0.0) {
         return new CJ5(this.LA, this.L2, this.Lx, 0.0, this.L0, this.LT, this.Li, 0.0, this.LY, this.LU, this.L1, 0.0);
      }

      CJ5 var3 = a<"ô">(this, 1069985883138877150L, var1);
      return new CJ5(var3.LA, var3.L0, var3.LY, 0.0, var3.L2, var3.LT, var3.LU, 0.0, var3.Lx, var3.Li, var3.L1, 0.0);
   }

   public cI Z(cI var1) {
      long var2 = a ^ 117937349973568L;
      return a<"ô">(a<"ô">(a<"ô">(this, 8549031042314653161L, var2), var1, 8549360929945296505L, var2), 8550018920439600198L, var2);
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 13;
         case 1 -> 54;
         case 2 -> 23;
         case 3 -> 26;
         case 4 -> 33;
         case 5 -> 4;
         case 6 -> 35;
         case 7 -> 58;
         case 8 -> 30;
         case 9 -> 46;
         case 10 -> 27;
         case 11 -> 39;
         case 12 -> 38;
         case 13 -> 52;
         case 14 -> 37;
         case 15 -> 3;
         case 16 -> 29;
         case 17 -> 6;
         case 18 -> 48;
         case 19 -> 51;
         case 20 -> 53;
         case 21 -> 49;
         case 22 -> 50;
         case 23 -> 24;
         case 24 -> 40;
         case 25 -> 41;
         case 26 -> 11;
         case 27 -> 56;
         case 28 -> 34;
         case 29 -> 10;
         case 30 -> 45;
         case 31 -> 8;
         case 32 -> 18;
         case 33 -> 63;
         case 34 -> 20;
         case 35 -> 19;
         case 36 -> 61;
         case 37 -> 21;
         case 38 -> 44;
         case 39 -> 62;
         case 40 -> 14;
         case 41 -> 1;
         case 42 -> 9;
         case 43 -> 31;
         case 44 -> 59;
         case 45 -> 47;
         case 46 -> 2;
         case 47 -> 60;
         case 48 -> 36;
         case 49 -> 7;
         case 50 -> 22;
         case 51 -> 15;
         case 52 -> 5;
         case 53 -> 32;
         case 54 -> 57;
         case 55 -> 28;
         case 56 -> 16;
         case 57 -> 0;
         case 58 -> 12;
         case 59 -> 17;
         case 60 -> 42;
         case 61 -> 55;
         case 62 -> 25;
         default -> 43;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "{\u0017E)";
      b[1] = double.class;
      d[1] = "java/lang/Double";
      b[2] = "9b^\u0010";
      b[3] = "-%I><";
      b[4] = "T\u007f\u0015' 6_p\u0004hA8T{\u00002";
      b[5] = "D\u0012#\u0011+\u0004C\u0016;\u001aB,\u0010*#\u0007\u007f\u000b\u0007E#\u0019.g";
      b[6] = "7`~\nwZ0df\u0001\u001e~\rb:\u001bsPne>\u0003x9";
      b[7] = "\u000f!\u0011eO&E|Y\fIp?`\u00181C2P`\u0006`/";
      b[8] = "s`H0>]*eJ:XYIg\u0018=8G5>\u001d?2!";
      b[9] = "\u0003]m]@\u0017ZXoW&;9Z=PF\rE\u00038RLk";
      b[10] = "S\u0006G~FWT\u0002_u/\u007f7>Gh\u0012X\u0010QGvC4";
      b[11] = "\u001d|hs\u0019vW! \u001a\u001ft-=a'\u0015bB=\u007fvy";
      b[12] = "\u001euTgyQGpVm\u001fA$r\u0001{rDGu\u0005cy-\u001epEjvN\u0019t]a\u001f";
      b[13] = "hpa\u0012\u001f\u001e\"-){\u00195X1hF\u0013\n71v\u0017\u007f";
      b[14] = "\u001a?a9PnPb)PY\u0003\u001a?a9PnPb)P";
      b[15] = "H7S\u0017[YO3K\u001c2q<\u000fS\u0001\u000fV\u000b`S\u001f^:";
      b[16] = "V\u000f\u001e\u00076\u0011\u001cRVn0\u0004fN\u0017S:\u0005\tN\t\u0002V";
      b[17] = "\u0018i\fvE\u0013Al\u000e|#+hT\u001dm\u001e\u0003[;\u001dsOo";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, CJ5.class.getClassLoader());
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

      String var6 = d[var4];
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
            var12 = b(305742296025438L, 0L);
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

      String var6 = d[var4];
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
            var23 = b(305742296025438L, 0L);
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
            var23 = b(305742296025438L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'F' && var8 != 200 && var8 != 230 && var8 != 220) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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
         throw new RuntimeException("a/CJ5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
