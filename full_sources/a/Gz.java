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

public record Gz(double p, double P, double A, double q, double D, double L) implements CNk {
   public static final Gz G = new Gz(1.0, 0.0, 0.0, 0.0, 1.0, 0.0);
   private static final long b = odd.rR(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[21];
   private static final String[] f = new String[21];

   public Gz(double p, double P, double A, double q, double D, double L) {
      long var13 = b ^ 7657128001593L;
      super();
      b<"F">(null, p, -8266600195627257466L, var13);
      b<"F">(null, P, -8266600195627257466L, var13);
      b<"F">(null, A, -8266600195627257466L, var13);
      b<"F">(null, q, -8266600195627257466L, var13);
      b<"F">(null, D, -8266600195627257466L, var13);
      b<"F">(null, L, -8266600195627257466L, var13);
      this.p = p;
      this.P = P;
      this.A = A;
      this.q = q;
      this.D = D;
      this.L = L;
   }

   public static Gz X(CNk var0) {
      long var1 = b ^ 29316660706301L;

      return switch (var0) {
         case Gz var5 -> var5;
         case by var6 -> new Gz(
            b<"â">(var6, 3928373272872359754L, var1),
            b<"â">(var6, 3927810024101129833L, var1),
            b<"â">(var6, 3927746945727064494L, var1),
            b<"â">(var6, 3928651012673945389L, var1),
            b<"â">(var6, 3928089411974953540L, var1),
            b<"â">(var6, 3928237767019628586L, var1)
         );
         default -> throw new MatchException(null, null);
      };
   }

   public static Gz Z(double var0, double var2) {
      return new Gz(1.0, 0.0, var0, 0.0, 1.0, var2);
   }

   public static Gz J(double var0, double var2) {
      return new Gz(var0, 0.0, 0.0, 0.0, var2, 0.0);
   }

   public static Gz m(double var0) {
      double var2 = Math.cos(var0);
      double var4 = Math.sin(var0);
      return new Gz(var2, -var4, 0.0, var4, var2, 0.0);
   }

   public pL S(pL var1) {
      long var2 = b ^ 81525911007157L;
      return new pL(
         b<"â">(this, b<"â">(var1, -6715905428610307944L, var2), b<"â">(var1, -6715757612418368224L, var2), -6716040770914589229L, var2),
         b<"â">(this, b<"â">(var1, -6715905428610307944L, var2), b<"â">(var1, -6715757612418368224L, var2), -6716398551641827285L, var2)
      );
   }

   public Gz H(Gz var1) {
      return new Gz(
         this.p * var1.p + this.P * var1.q,
         this.p * var1.P + this.P * var1.D,
         this.p * var1.A + this.P * var1.L + this.A,
         this.q * var1.p + this.D * var1.q,
         this.q * var1.P + this.D * var1.D,
         this.q * var1.A + this.D * var1.L + this.L
      );
   }

   public double V() {
      return Math.max(Math.hypot(this.p, this.q), Math.hypot(this.P, this.D));
   }

   public Gz m() {
      long var1 = b ^ 24250135356605L;
      return b<"F">(b<"â">(new by(), this, -6213561256373514914L, var1), -6214211925237299829L, var1);
   }

   static {
      c();
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 0;
         case 1 -> 3;
         case 2 -> 26;
         case 3 -> 48;
         case 4 -> 23;
         case 5 -> 22;
         case 6 -> 45;
         case 7 -> 63;
         case 8 -> 51;
         case 9 -> 15;
         case 10 -> 62;
         case 11 -> 28;
         case 12 -> 18;
         case 13 -> 32;
         case 14 -> 13;
         case 15 -> 58;
         case 16 -> 2;
         case 17 -> 41;
         case 18 -> 42;
         case 19 -> 12;
         case 20 -> 19;
         case 21 -> 20;
         case 22 -> 61;
         case 23 -> 33;
         case 24 -> 55;
         case 25 -> 57;
         case 26 -> 27;
         case 27 -> 5;
         case 28 -> 36;
         case 29 -> 38;
         case 30 -> 52;
         case 31 -> 7;
         case 32 -> 1;
         case 33 -> 49;
         case 34 -> 24;
         case 35 -> 43;
         case 36 -> 21;
         case 37 -> 59;
         case 38 -> 47;
         case 39 -> 6;
         case 40 -> 37;
         case 41 -> 9;
         case 42 -> 25;
         case 43 -> 56;
         case 44 -> 44;
         case 45 -> 30;
         case 46 -> 34;
         case 47 -> 50;
         case 48 -> 29;
         case 49 -> 16;
         case 50 -> 31;
         case 51 -> 53;
         case 52 -> 8;
         case 53 -> 39;
         case 54 -> 17;
         case 55 -> 60;
         case 56 -> 4;
         case 57 -> 54;
         case 58 -> 46;
         case 59 -> 14;
         case 60 -> 35;
         case 61 -> 11;
         case 62 -> 10;
         default -> 40;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      c[0] = "L\u0015\u001a%";
      c[1] = "U\"\r?\u001e";
      c[2] = "9WIp";
      c[3] = double.class;
      f[3] = "java/lang/Double";
      c[4] = "6C\n\u0004";
      c[5] = "\u001f\u0019.\u0007";
      c[6] = "\t\u0007A\\\fw\u0002\bP\u0013qo\u0011\u000fYZ";
      c[7] = "\u001bAc \u0013\u0010\u0010Nror\u001e\u001bEv5";
      c[8] = "9[\u001e\u0006\u0002Qq\u0005\u0017L99\u0000\u0000\u001b\u0001\u0000\\aY\b\u0002Ca";
      c[9] = "\u000b\u0012KC'<CLB\t\u001cE2IND%1S\u0010]Gf\f";
      c[10] = "o\\\u0018Z:UtS\u007fbK\u0003lQF\u000e*Z\u007fR\u00053qXp\u0015BR(KsV\u007f\t*D4\u0011\u001eP9Gw,";
      c[11] = "}\u0002CTBJf\r$m3\u001ftKE__\u0018\u007fJT=QVx\u001bUQJY\u001f";
      c[12] = "dz\u0015c*|,$\u001c)\u0011\u0000]!\u0010d(q<x\u0003gkL";
      c[13] = "A)lskK\bo3gPBznjihXD03p/)@3)/mH\u0019 *lP\u0013\u001b/m+1J\b,.\u0016";
      c[14] = "Fqr/\u007fA\u000e/{eD5\u007f*w(}L\u001esd+>q";
      c[15] = "d>Ox!\u0001\u007f1(JPWg3\u0011,1\u000et0R\u0011j\f{w\u0015p3\u001fx4(+1\u0010?sIr\"\u0013|N";
      c[16] = "!\u0001u^pri_|\u0014K:\u0018ZpYr\u007fy\u0003cZ1B";
      c[17] = "\u0012\u001f9\u0010~0P[f\t\u0005?\u0015bm\fxx\u0015\u00034\u001f{;(";
      c[18] = "KmDG\u00071\u00033M\r<br5K\u0004]c\u001e2@\u0005L\u0001KmDG\u00071\u00033M\r<";
      c[19] = "mH+\u0010zK/\ft\t\u0001D\u001b5\u007f\f|\u0003jT&\u001f\u007f@W";
      c[20] = "Bz}~jK\n$t4Q\u0002{!xyhF\u001axkz+{";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Gz.class.getClassLoader());
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(524938591042744L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(524938591042744L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(524938591042744L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 202 && var8 != 193 && var8 != 241) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'F') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Gz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
