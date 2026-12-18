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

public record s1(double np, double nN, double ng, double n3) {
   public static final s1 B = new s1(0.0, 0.0, 0.0, 1.0);
   private static final long a = odd.lP(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   public static s1 V(cI var0, double var1) {
      long var3 = a ^ 86982130252891L;
      cI var5 = a<"ä">(var0, -6051293537745357413L, var3);
      double var6 = var1 * 0.5;
      double var8 = Math.sin(var6);
      return new s1(
         a<"ä">(var5, -6051374389905577216L, var3) * var8,
         a<"ä">(var5, -6050965410534114771L, var3) * var8,
         a<"ä">(var5, -6050826005693025702L, var3) * var8,
         Math.cos(var6)
      );
   }

   public static s1 Y(cI var0, cI var1) {
      long var2 = a ^ 87922270446733L;
      cI var4 = a<"ä">(var0, -5416849053464318643L, var2);
      cI var5 = a<"ä">(var1, -5416849053464318643L, var2);
      double var6 = a<"ä">(var4, var5, -5417599622118305390L, var2);
      if (var6 <= -0.999999999) {
         cI var9 = Math.abs(a<"ä">(var4, -5416928858836093994L, var2)) > Math.abs(a<"ä">(var4, -5417508037756474740L, var2))
            ? new cI(-a<"ä">(var4, -5417645709577215237L, var2), a<"ä">(var4, -5416928858836093994L, var2), 0.0)
            : new cI(0.0, -a<"ä">(var4, -5417508037756474740L, var2), a<"ä">(var4, -5417645709577215237L, var2));
         return a<"Ê">(var9, Math.PI, -5416806756862568776L, var2);
      } else {
         cI var8 = a<"ä">(var4, var5, -5417827157743181282L, var2);
         return a<"ä">(
            new s1(a<"ä">(var8, -5416928858836093994L, var2), a<"ä">(var8, -5417645709577215237L, var2), a<"ä">(var8, -5417508037756474740L, var2), 1.0 + var6),
            -5416742675969585395L,
            var2
         );
      }
   }

   public s1 I(s1 var1) {
      return new s1(
         this.n3 * var1.np + this.np * var1.n3 + this.nN * var1.ng - this.ng * var1.nN,
         this.n3 * var1.nN - this.np * var1.ng + this.nN * var1.n3 + this.ng * var1.np,
         this.n3 * var1.ng + this.np * var1.nN - this.nN * var1.np + this.ng * var1.n3,
         this.n3 * var1.n3 - this.np * var1.np - this.nN * var1.nN - this.ng * var1.ng
      );
   }

   public s1 x() {
      return new s1(-this.np, -this.nN, -this.ng, this.n3);
   }

   public double L(s1 var1) {
      return this.np * var1.np + this.nN * var1.nN + this.ng * var1.ng + this.n3 * var1.n3;
   }

   public double n4() {
      long var1 = a ^ 112684507313750L;
      return Math.sqrt(a<"ä">(this, this, -6482244568586636003L, var1));
   }

   public s1 a() {
      long var1 = a ^ 120222921961057L;
      double var3 = a<"ä">(this, -4738834039184324279L, var1);
      if (var3 <= 0.0) {
         return B;
      }

      double var5 = 1.0 / var3;
      return new s1(this.np * var5, this.nN * var5, this.ng * var5, this.n3 * var5);
   }

   public cI D(cI var1) {
      long var2 = a ^ 34982933985219L;
      double var4 = 2.0 * (this.nN * a<"ä">(var1, 7466815364951407042L, var2) - this.ng * a<"ä">(var1, 7466677678097297845L, var2));
      double var6 = 2.0 * (this.ng * a<"ä">(var1, 7466233436981420184L, var2) - this.np * a<"ä">(var1, 7466815364951407042L, var2));
      double var8 = 2.0 * (this.np * a<"ä">(var1, 7466677678097297845L, var2) - this.nN * a<"ä">(var1, 7466233436981420184L, var2));
      return new cI(
         a<"ä">(var1, 7466233436981420184L, var2) + this.n3 * var4 + this.nN * var8 - this.ng * var6,
         a<"ä">(var1, 7466677678097297845L, var2) + this.n3 * var6 + this.ng * var4 - this.np * var8,
         a<"ä">(var1, 7466815364951407042L, var2) + this.n3 * var8 + this.np * var6 - this.nN * var4
      );
   }

   public s1 f(s1 var1, double var2) {
      long var4 = a ^ 79438142467283L;
      double var6 = a<"ä">(this, var1, 8975496671114096536L, var4);
      s1 var8 = var1;
      if (var6 < 0.0) {
         var6 = -var6;
         var8 = new s1(-var1.np, -var1.nN, -var1.ng, -var1.n3);
      }

      double var9;
      double var11;
      if (var6 > 0.9995) {
         var9 = 1.0 - var2;
         var11 = var2;
      } else {
         double var13 = Math.acos(Math.min(var6, 1.0));
         double var15 = Math.sin(var13);
         var9 = Math.sin((1.0 - var2) * var13) / var15;
         var11 = Math.sin(var2 * var13) / var15;
      }

      return a<"ä">(
         new s1(this.np * var9 + var8.np * var11, this.nN * var9 + var8.nN * var11, this.ng * var9 + var8.ng * var11, this.n3 * var9 + var8.n3 * var11),
         8975070379879139155L,
         var4
      );
   }

   static {
      b();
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
         case 0 -> 10;
         case 1 -> 45;
         case 2 -> 56;
         case 3 -> 25;
         case 4 -> 55;
         case 5 -> 63;
         case 6 -> 6;
         case 7 -> 31;
         case 8 -> 22;
         case 9 -> 26;
         case 10 -> 2;
         case 11 -> 14;
         case 12 -> 27;
         case 13 -> 29;
         case 14 -> 41;
         case 15 -> 17;
         case 16 -> 39;
         case 17 -> 15;
         case 18 -> 3;
         case 19 -> 16;
         case 20 -> 51;
         case 21 -> 50;
         case 22 -> 33;
         case 23 -> 8;
         case 24 -> 57;
         case 25 -> 28;
         case 26 -> 53;
         case 27 -> 40;
         case 28 -> 34;
         case 29 -> 30;
         case 30 -> 59;
         case 31 -> 9;
         case 32 -> 61;
         case 33 -> 58;
         case 34 -> 1;
         case 35 -> 35;
         case 36 -> 47;
         case 37 -> 44;
         case 38 -> 36;
         case 39 -> 60;
         case 40 -> 62;
         case 41 -> 0;
         case 42 -> 42;
         case 43 -> 43;
         case 44 -> 46;
         case 45 -> 38;
         case 46 -> 5;
         case 47 -> 20;
         case 48 -> 18;
         case 49 -> 32;
         case 50 -> 23;
         case 51 -> 12;
         case 52 -> 4;
         case 53 -> 52;
         case 54 -> 54;
         case 55 -> 49;
         case 56 -> 19;
         case 57 -> 21;
         case 58 -> 24;
         case 59 -> 13;
         case 60 -> 11;
         case 61 -> 48;
         case 62 -> 7;
         default -> 37;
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

   private static void b() {
      b[0] = "m=nq";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = " Ue ";
      b[3] = "wC{@X\u001a|Lj\u000f9\u0014wGnU";
      b[4] = "\u00075g\u000fpk\u0000-eK\u0010K>~x\u001ellYy`\u001c(\f";
      b[5] = "()O\u0001m\u0014/1ME\r8\u007f[X\u000ff\u0002ccRFds";
      b[6] = "\"Y\u0011-#^-IRD)8\"Y\u0011-#^-IRD";
      b[7] = "\u001b:\u0016;\\3\u0014*URaUB'\u0005._2E?\u0007j?/\t>\u0019 \u0007%@<h2P+\u00126\u000e=@h{";
      b[8] = "\u0011\u001a9k\u0007\u001b\u001e\nz\u0002\u0002Aq\u000f5i\u0015\u000fI\u0005|kd";
      b[9] = "C>x\u0015uSD&zQ\u0015Fzug\u0004iT\u001dr\u007f\u0006-4C>x\u0015uSD&zQ\u0015";
      b[10] = "\u0018\u001e4.fk\u001f\u00066j\u0006P!U+?zlFR3=>\f[\u001e2#t4QW0R";
      b[11] = ":Ior|~=Qm6\u001cRM;x|whq\u0003r5u\u0019";
      b[12] = "[+RF\f;T;\u0011/+][+RF\f;T;\u0011/\u0015/P5^\u0017\u001ffRD";
      b[13] = "tHHsoFsPJ7\u000fj\u0013:_}dP?\u0002U4f!";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, s1.class.getClassLoader());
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
            var12 = b(235902827058474L, 0L);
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
            var23 = b(235902827058474L, 0L);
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
            var23 = b(235902827058474L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 's' && var8 != 231 && var8 != 'c' && var8 != 'u') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 202) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("a/s1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
