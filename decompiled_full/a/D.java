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

public record D(boolean bz, double j9, double ja, double jV, double jk, double j7, double jA, double jR, double jF, pD OP, od eZ, KO jr) implements KT {
   private static final long a = odd.XP(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public D(boolean bz, double j9, double ja, double jV, double jk, double j7, double jA, double jR, double jF, pD OP, od eZ, KO jr) {
      if (Double.isFinite(j9)
         && Double.isFinite(ja)
         && Double.isFinite(jV)
         && Double.isFinite(jk)
         && Double.isFinite(j7)
         && Double.isFinite(jA)
         && Double.isFinite(jR)
         && Double.isFinite(jF)) {
         jk = Math.clamp(jk, 0.0, 1.0);
         Objects.requireNonNull(OP, null);
         Objects.requireNonNull(eZ, null);
         Objects.requireNonNull(jr, null);
         this.bz = bz;
         this.j9 = j9;
         this.ja = ja;
         this.jV = jV;
         this.jk = jk;
         this.j7 = j7;
         this.jA = jA;
         this.jR = jR;
         this.jF = jF;
         this.OP = OP;
         this.eZ = eZ;
         this.jr = jr;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }

   public static D A() {
      long var0 = a ^ 79242683003205L;
      return new D(
         true,
         1.0,
         100.0,
         0.0,
         1.0,
         1.5,
         0.8,
         -45.0,
         0.0,
         a<"à">(-7825557841142661441L, var0),
         a<"à">(-7825919042751920099L, var0),
         a<"à">(-7825217878837773409L, var0)
      );
   }

   public static D q() {
      long var0 = a ^ 32052202933256L;
      return a<"W">(a<"Ñ">(-5896885164493084009L, var0), -5896748807543411117L, var0);
   }

   public D L(boolean var1) {
      return new D(var1, this.j9, this.ja, this.jV, this.jk, this.j7, this.jA, this.jR, this.jF, this.OP, this.eZ, this.jr);
   }

   public D p(double var1) {
      return new D(this.bz, var1, this.ja, this.jV, this.jk, this.j7, this.jA, this.jR, this.jF, this.OP, this.eZ, this.jr);
   }

   public D j(double var1) {
      return new D(this.bz, this.j9, var1, this.jV, this.jk, this.j7, this.jA, this.jR, this.jF, this.OP, this.eZ, this.jr);
   }

   public D N(double var1) {
      return new D(this.bz, this.j9, this.ja, var1, this.jk, this.j7, this.jA, this.jR, this.jF, this.OP, this.eZ, this.jr);
   }

   public D m(double var1) {
      return new D(this.bz, this.j9, this.ja, this.jV, var1, this.j7, this.jA, this.jR, this.jF, this.OP, this.eZ, this.jr);
   }

   public D O(double var1) {
      return new D(this.bz, this.j9, this.ja, this.jV, this.jk, var1, this.jA, this.jR, this.jF, this.OP, this.eZ, this.jr);
   }

   public D b(double var1) {
      return new D(this.bz, this.j9, this.ja, this.jV, this.jk, this.j7, var1, this.jR, this.jF, this.OP, this.eZ, this.jr);
   }

   public D F(double var1) {
      return new D(this.bz, this.j9, this.ja, this.jV, this.jk, this.j7, this.jA, var1, this.jF, this.OP, this.eZ, this.jr);
   }

   public D A(double var1) {
      return new D(this.bz, this.j9, this.ja, this.jV, this.jk, this.j7, this.jA, this.jR, var1, this.OP, this.eZ, this.jr);
   }

   public D j(pD var1) {
      return new D(this.bz, this.j9, this.ja, this.jV, this.jk, this.j7, this.jA, this.jR, this.jF, var1, this.eZ, this.jr);
   }

   public D b(od var1) {
      return new D(this.bz, this.j9, this.ja, this.jV, this.jk, this.j7, this.jA, this.jR, this.jF, this.OP, var1, this.jr);
   }

   public D v(KO var1) {
      return new D(this.bz, this.j9, this.ja, this.jV, this.jk, this.j7, this.jA, this.jR, this.jF, this.OP, this.eZ, var1);
   }

   public gD M() {
      return new gD(
         this.bz,
         Math.max(this.j9, 0.0),
         Math.max(this.ja, 0.0),
         Math.max(this.jV, 0.0),
         Math.clamp(this.jk, 0.0, 1.0),
         Math.max(this.j7, 0.0),
         Math.max(this.jA, 0.0),
         Math.toRadians(this.jR),
         Math.max(this.jF, 0.0),
         this.OP,
         this.eZ,
         this.jr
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
         case 0 -> 20;
         case 1 -> 34;
         case 2 -> 45;
         case 3 -> 21;
         case 4 -> 14;
         case 5 -> 17;
         case 6 -> 30;
         case 7 -> 39;
         case 8 -> 18;
         case 9 -> 4;
         case 10 -> 36;
         case 11 -> 49;
         case 12 -> 0;
         case 13 -> 25;
         case 14 -> 9;
         case 15 -> 42;
         case 16 -> 15;
         case 17 -> 41;
         case 18 -> 44;
         case 19 -> 29;
         case 20 -> 28;
         case 21 -> 6;
         case 22 -> 63;
         case 23 -> 52;
         case 24 -> 40;
         case 25 -> 13;
         case 26 -> 59;
         case 27 -> 8;
         case 28 -> 16;
         case 29 -> 50;
         case 30 -> 24;
         case 31 -> 55;
         case 32 -> 35;
         case 33 -> 61;
         case 34 -> 43;
         case 35 -> 22;
         case 36 -> 37;
         case 37 -> 10;
         case 38 -> 27;
         case 39 -> 23;
         case 40 -> 60;
         case 41 -> 26;
         case 42 -> 32;
         case 43 -> 58;
         case 44 -> 31;
         case 45 -> 38;
         case 46 -> 54;
         case 47 -> 7;
         case 48 -> 3;
         case 49 -> 56;
         case 50 -> 33;
         case 51 -> 5;
         case 52 -> 1;
         case 53 -> 11;
         case 54 -> 2;
         case 55 -> 46;
         case 56 -> 57;
         case 57 -> 53;
         case 58 -> 48;
         case 59 -> 62;
         case 60 -> 47;
         case 61 -> 51;
         case 62 -> 12;
         default -> 19;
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
      b[0] = "\u007f\u000e\b\"";
      b[1] = "\u001bE\u000fV";
      b[2] = "qp\u0017";
      b[3] = "+3EF";
      b[4] = "\u0006v=\u000e";
      b[5] = "(<\u0006}";
      b[6] = "\u0002~\u0019}G\u0018\tq\b2&\u0016\u0002z\fh";
      b[7] = "96\\j{d2/\u0017\u0017A_96\\j{d2/\u0017";
      b[8] = "\u0007({3\tR\u000e-ot0.>)-a\fP\u0005 (uK";
      b[9] = "KVkI\u001b\u0016\rTvCeZq\u001db[[Z\t\u001faEY+";
      b[10] = "obGm\bYj}A0k|V%\u0007`\u0013S,b\u001c:\u00129";
      b[11] = "8\u000e\u0010'\f\u0000:\r\u000e%}(\u0003O\r#\u001b\u001bcJ\u0012%Fx";
      b[12] = "<\"F7)u7;\rJ\u000bN<\"F7)u7;\r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, D.class.getClassLoader());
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
            var12 = b(461878923723150L, 0L);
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
            var23 = b(461878923723150L, 0L);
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
            var23 = b(461878923723150L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'm' && var8 != 197 && var8 != 224 && var8 != 217) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 224) {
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
         throw new RuntimeException("a/D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
