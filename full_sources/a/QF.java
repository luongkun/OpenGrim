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

public record QF(boolean az, pL SF, double Ll, double LI, boolean ab, pD Mk, KO PD) implements KT {
   private static final long a = odd.WP(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[15];
   private static final String[] c = new String[15];

   public QF(boolean az, pL SF, double Ll, double LI, boolean ab, pD Mk, KO PD) {
      Objects.requireNonNull(SF, null);
      Objects.requireNonNull(Mk, null);
      Objects.requireNonNull(PD, null);
      this.az = az;
      this.SF = SF;
      this.Ll = Ll;
      this.LI = LI;
      this.ab = ab;
      this.Mk = Mk;
      this.PD = PD;
   }

   public static QF Z(double var0, od var2) {
      long var3 = a ^ 17927914475116L;
      return new QF(
         a<"H">(var2, 375437315579342528L, var3) > 0.0, a<"é">(375331516921628492L, var3), var0, 0.0, true, new Wi(var2), a<"é">(374972193782473158L, var3)
      );
   }

   public static QF v() {
      long var0 = a ^ 124061345538282L;
      return a<"H">(a<"¤">(3148757237731888635L, var0), 3148825199704523259L, var0);
   }

   public QF W(boolean var1) {
      return new QF(var1, this.SF, this.Ll, this.LI, this.ab, this.Mk, this.PD);
   }

   public QF E(pL var1) {
      return new QF(this.az, var1, this.Ll, this.LI, this.ab, this.Mk, this.PD);
   }

   public QF f(double var1) {
      return new QF(this.az, this.SF, var1, this.LI, this.ab, this.Mk, this.PD);
   }

   public QF Y(double var1) {
      return new QF(this.az, this.SF, this.Ll, var1, this.ab, this.Mk, this.PD);
   }

   public QF O(boolean var1) {
      return new QF(this.az, this.SF, this.Ll, this.LI, var1, this.Mk, this.PD);
   }

   public QF K(pD var1) {
      return new QF(this.az, this.SF, this.Ll, this.LI, this.ab, var1, this.PD);
   }

   public QF x(KO var1) {
      return new QF(this.az, this.SF, this.Ll, this.LI, this.ab, this.Mk, var1);
   }

   public Vz S() {
      return new Vz(this.az, this.SF, Math.max(this.Ll, 0.0), this.LI, this.ab, this.Mk, this.PD);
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
         case 0 -> 48;
         case 1 -> 25;
         case 2 -> 29;
         case 3 -> 49;
         case 4 -> 56;
         case 5 -> 14;
         case 6 -> 19;
         case 7 -> 43;
         case 8 -> 62;
         case 9 -> 35;
         case 10 -> 17;
         case 11 -> 51;
         case 12 -> 50;
         case 13 -> 13;
         case 14 -> 4;
         case 15 -> 24;
         case 16 -> 27;
         case 17 -> 46;
         case 18 -> 57;
         case 19 -> 60;
         case 20 -> 12;
         case 21 -> 26;
         case 22 -> 53;
         case 23 -> 63;
         case 24 -> 3;
         case 25 -> 11;
         case 26 -> 38;
         case 27 -> 34;
         case 28 -> 32;
         case 29 -> 5;
         case 30 -> 59;
         case 31 -> 10;
         case 32 -> 23;
         case 33 -> 40;
         case 34 -> 37;
         case 35 -> 54;
         case 36 -> 28;
         case 37 -> 44;
         case 38 -> 8;
         case 39 -> 30;
         case 40 -> 20;
         case 41 -> 22;
         case 42 -> 31;
         case 43 -> 58;
         case 44 -> 52;
         case 45 -> 16;
         case 46 -> 47;
         case 47 -> 45;
         case 48 -> 1;
         case 49 -> 9;
         case 50 -> 18;
         case 51 -> 2;
         case 52 -> 0;
         case 53 -> 42;
         case 54 -> 21;
         case 55 -> 33;
         case 56 -> 39;
         case 57 -> 55;
         case 58 -> 6;
         case 59 -> 7;
         case 60 -> 36;
         case 61 -> 15;
         case 62 -> 61;
         default -> 41;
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
      b[0] = ")R\u0000\u0001";
      b[1] = "3p<\u0007";
      b[2] = "#S'\u001a";
      b[3] = ":j\u001fq";
      b[4] = ".rcQ";
      b[5] = "}#[2";
      b[6] = double.class;
      c[6] = "java/lang/Double";
      b[7] = "nGqz";
      b[8] = "GG\u0012[EhLH\u0003\u0014$fGC\u0007N";
      b[9] = "QZlv\u0014(\u001e\u0006kd+\u0005l\u0007goY}\u0006H;hK";
      b[10] = "\u0013b\u001a\u001f\u0001BK3\u0011uL<\u00163\u0010\u0016\u0002\\Ie\u0019\u0014=";
      b[11] = "jF(U\u001cJ5\u0010!W#OSE&\u0007LV?\u00039D\u0013*";
      b[12] = "H]a=c8\r\u0015a&Z\u0018s\\1%(y\u000b\u0019y%3";
      b[13] = "Kdy\r&>\r{:RZ\tr?,\\:,Myv\u00139R";
      b[14] = "=l\u0005<Yidb\u000e>33Y\u0012\t>\u000f1|b\tgLk\u0006";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, QF.class.getClassLoader());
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
            var12 = b(584037766566332L, 0L);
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
            var23 = b(584037766566332L, 0L);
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
            var23 = b(584037766566332L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 254 && var8 != 196 && var8 != 233 && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 233) {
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
         throw new RuntimeException("a/QF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
