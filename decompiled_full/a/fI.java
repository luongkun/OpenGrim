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
import org.jspecify.annotations.Nullable;

public record fI(double Be, double B4, G4 m1, double BV, double Bo, @Nullable RA hU) implements FO {
   public static final double a = 1.5;
   private static final long c = odd.DQ(MethodHandles.lookup().lookupClass());
   private static final Object[] f = new Object[18];
   private static final String[] g = new String[18];

   public fI(double var1, double var3, G4 var5, double var6) {
      this(var1, var3, var5, var6, 1.5, null);
   }

   public fI(double var1, double var3, G4 var5, double var6, double var8) {
      this(var1, var3, var5, var6, var8, null);
   }

   public fI(double Be, double B4, G4 m1, double BV, double Bo, @Nullable RA hU) {
      long var11 = c ^ 85876889593151L;
      super();
      b<"Ð">(null, Be, 7491346726769682200L, var11);
      b<"Ð">(null, B4, 7491346726769682200L, var11);
      m1 = b<"Û">(Objects.requireNonNull(m1, null), Be, B4, 7491592727745838230L, var11);
      BV = b<"Ð">(null, BV, 7491346726769682200L, var11);
      Bo = b<"Ð">(null, Bo, 7491346726769682200L, var11);
      this.Be = Be;
      this.B4 = B4;
      this.m1 = m1;
      this.BV = BV;
      this.Bo = Bo;
      this.hU = hU;
   }

   @Override
   public ls l() {
      long var1 = c ^ 83097378925917L;
      ls var3 = b<"Ð">(this.Be, this.B4, 8039782076367222306L, var1);
      if (this.hU == null) {
         return var3;
      }

      double var4 = b<"Û">(this.hU, this.Be, 8039894178562058103L, var1);
      double var6 = b<"Û">(this.hU, this.B4, 8040306065535338556L, var1);
      return b<"Û">(var3, var4, var6, var4, var6, 8040603889757064067L, var1);
   }

   public double BZ() {
      long var1 = c ^ 73022485499877L;
      return b<"Ð">(!b<"Û">(this.m1, b<"Ó">(-3662440229495930782L, var1), -3662507743824720951L, var1), this.Bo, -3662124629213947025L, var1);
   }

   public double e(double var1) {
      long var3 = c ^ 90048648343813L;
      return b<"Ð">(!b<"Û">(this.m1, b<"Ó">(-5490884602334085502L, var3), -5490948891458620119L, var3) || var1 > 0.0, this.Bo, -5490566882475694705L, var3);
   }

   public static double q(G4 var0, double var1) {
      long var3 = c ^ 100528585612895L;
      return b<"Ð">(!b<"Û">(var0, b<"Ó">(6671659553020842456L, var3), 6671574441460783731L, var3), var1, 6671972942111558357L, var3);
   }

   public static double K(double var0, double var2, double var4, double var6, double var8) {
      long var10 = c ^ 66119743985408L;
      return b<"Ð">(
         Double.compare(var0, 0.0) != 0 || Double.compare(var2, 0.0) != 0 || Double.compare(var4, 0.0) != 0 || Double.compare(var6, 0.0) != 0,
         var8,
         -7653591288164711542L,
         var10
      );
   }

   private static double G(boolean var0, double var1) {
      return var0 ? var1 * 0.75 : 0.0;
   }

   static {
      b();
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 62;
         case 1 -> 8;
         case 2 -> 16;
         case 3 -> 27;
         case 4 -> 30;
         case 5 -> 4;
         case 6 -> 48;
         case 7 -> 57;
         case 8 -> 56;
         case 9 -> 24;
         case 10 -> 34;
         case 11 -> 32;
         case 12 -> 21;
         case 13 -> 58;
         case 14 -> 43;
         case 15 -> 26;
         case 16 -> 47;
         case 17 -> 36;
         case 18 -> 12;
         case 19 -> 23;
         case 20 -> 5;
         case 21 -> 29;
         case 22 -> 55;
         case 23 -> 45;
         case 24 -> 25;
         case 25 -> 44;
         case 26 -> 49;
         case 27 -> 63;
         case 28 -> 0;
         case 29 -> 42;
         case 30 -> 53;
         case 31 -> 18;
         case 32 -> 10;
         case 33 -> 52;
         case 34 -> 46;
         case 35 -> 50;
         case 36 -> 3;
         case 37 -> 17;
         case 38 -> 40;
         case 39 -> 13;
         case 40 -> 37;
         case 41 -> 60;
         case 42 -> 1;
         case 43 -> 28;
         case 44 -> 7;
         case 45 -> 59;
         case 46 -> 54;
         case 47 -> 15;
         case 48 -> 11;
         case 49 -> 33;
         case 50 -> 14;
         case 51 -> 31;
         case 52 -> 35;
         case 53 -> 38;
         case 54 -> 2;
         case 55 -> 20;
         case 56 -> 51;
         case 57 -> 39;
         case 58 -> 61;
         case 59 -> 19;
         case 60 -> 41;
         case 61 -> 6;
         case 62 -> 9;
         default -> 22;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      f[0] = " 0I_";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = double.class;
      g[2] = "java/lang/Double";
      f[3] = "\u0005\u0016bi";
      f[4] = "dA_&;\u0007oNNiZ\tdEJ3";
      f[5] = "\u0004\t[\"";
      f[6] = "@\u0013\u000fK";
      f[7] = "IH9\u001d";
      f[8] = "\u0014g\u001d+b&\u001fh\fd\u001f>\fo\u0005-";
      f[9] = "T5f>\u007f\u0003\u0017wk<\u0001{n05+;S\u000fq\u007f<e>T2thl_\u0015xc6\u0001\u0004Qaa,<G\u0013lcR";
      f[10] = "M\n.\u000f$\u0010\u0010\u001dijW,\u0015\u000br\u001ah]E\u0003+\u000b\u0018\u0016\u0014\u0018/\u0007yW^\u000fqj\"\u0014U[x\u000bc^B\u0005\u0015";
      f[11] = "WW\b\u0002A\\\u0005IWJ*(l\u0012TB\u0010\u000b\rS\u001eUNfV\u0010\u0015\u0001G\u0007\u0017Z\u0002_*\\TQVVK\u001d\u001eF\b;\u0010^\u0015\u0012\u0001ZQ\u0014\u0002Ll\u0000U\u0002UCVRK]\u001d(";
      f[12] = "\u0006jnv9\u001dE(ctGME(l~< \u0007jtw~@\u0006?jfG\u0019V2uj6I^kd\u001a";
      f[13] = "8L\u001evu\u0003{\u000e\u0013t\u000b~\u0002IJqg@?\n\b|e";
      f[14] = "\u0001\u0013nr}FVRl.CS<\u001fi\u007f)\u0002\u0000O5{<?\u0006\u001as,.^GPdrC\u0005\u0004[0{\"DNLn\u0016";
      f[15] = "1i5|\u001c{qe&r&M\r=ru\u001col|8bB\u00027?36Kcvu$h&";
      f[16] = "%]ODr!wC\u0010\f\u0019T\u001e\u0018\u0013\u0004#v\u007fYY\u0013}\u001b$\u001aRGtzePE\u0019\u0019 aF\u0012\u0016#r\u007f\u0019Z}";
      f[17] = "B\u001fS|>*\u0002\u0013@r\u0004\n~K\u0014u>>\u001f\n^b`SDIU6i2\u0005\u0003Bh\u0004";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, fI.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(327122585017229L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(327122585017229L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(327122585017229L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'c' && var8 != 197 && var8 != 211 && var8 != 250) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("a/fI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
