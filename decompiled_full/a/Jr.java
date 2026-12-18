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

public record Jr(boolean tc, od hC, pL mH, double Hr, KO q3) implements KT {
   private static final long a = odd.aQ(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   public Jr(boolean tc, od hC, pL mH, double Hr, KO q3) {
      long var7 = a ^ 103042528230265L;
      super();
      Hr = a<"C">(null, Hr, -9171218481189049242L, var7);
      Objects.requireNonNull(hC, null);
      Objects.requireNonNull(mH, null);
      Objects.requireNonNull(q3, null);
      this.tc = tc;
      this.hC = hC;
      this.mH = mH;
      this.Hr = Hr;
      this.q3 = q3;
   }

   public static Jr D(double var0) {
      long var2 = a ^ 15479873946633L;
      return new Jr(true, a<"Z">(9207628088226949705L, var2), a<"Z">(9207849506403671029L, var2), var0, a<"Z">(9207772097291419602L, var2));
   }

   public Jr E(boolean var1) {
      return new Jr(var1, this.hC, this.mH, this.Hr, this.q3);
   }

   public Jr Z(od var1) {
      return new Jr(this.tc, var1, this.mH, this.Hr, this.q3);
   }

   public Jr F(pL var1) {
      return new Jr(this.tc, this.hC, var1, this.Hr, this.q3);
   }

   public Jr n(double var1) {
      return new Jr(this.tc, this.hC, this.mH, var1, this.q3);
   }

   public Jr Y(KO var1) {
      return new Jr(this.tc, this.hC, this.mH, this.Hr, var1);
   }

   public Oc s() {
      return new Oc(this.tc, this.hC, this.mH, Math.clamp(this.Hr, 0.0, 1.0), this.q3);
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
         case 0 -> 47;
         case 1 -> 56;
         case 2 -> 11;
         case 3 -> 20;
         case 4 -> 50;
         case 5 -> 6;
         case 6 -> 38;
         case 7 -> 14;
         case 8 -> 13;
         case 9 -> 23;
         case 10 -> 30;
         case 11 -> 59;
         case 12 -> 28;
         case 13 -> 42;
         case 14 -> 60;
         case 15 -> 0;
         case 16 -> 46;
         case 17 -> 9;
         case 18 -> 51;
         case 19 -> 61;
         case 20 -> 2;
         case 21 -> 1;
         case 22 -> 55;
         case 23 -> 22;
         case 24 -> 4;
         case 25 -> 53;
         case 26 -> 37;
         case 27 -> 57;
         case 28 -> 36;
         case 29 -> 10;
         case 30 -> 31;
         case 31 -> 63;
         case 32 -> 29;
         case 33 -> 41;
         case 34 -> 45;
         case 35 -> 8;
         case 36 -> 39;
         case 37 -> 15;
         case 38 -> 58;
         case 39 -> 21;
         case 40 -> 18;
         case 41 -> 54;
         case 42 -> 17;
         case 43 -> 48;
         case 44 -> 33;
         case 45 -> 3;
         case 46 -> 25;
         case 47 -> 32;
         case 48 -> 44;
         case 49 -> 35;
         case 50 -> 52;
         case 51 -> 26;
         case 52 -> 7;
         case 53 -> 43;
         case 54 -> 19;
         case 55 -> 24;
         case 56 -> 62;
         case 57 -> 34;
         case 58 -> 12;
         case 59 -> 40;
         case 60 -> 27;
         case 61 -> 49;
         case 62 -> 5;
         default -> 16;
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
      b[0] = "leab";
      b[1] = "o\u00156F";
      b[2] = "RW\u0004|";
      b[3] = "\u000f\u0017\u0019L";
      b[4] = "h<X4";
      b[5] = "\\\u001a(n";
      b[6] = "2\f7'OC9\u0003&h2[*\u0004/!";
      b[7] = double.class;
      c[7] = "java/lang/Double";
      b[8] = "uz!L9L~u0\u0003XBu~4Y";
      b[9] = "=Nlq@1gJ=J,X=Nlq@1gJ=";
      b[10] = "8p\u0000\u000f\u001eIwa\u0001cH*8p\u0000\u000f\u001eIwa\u0001";
      b[11] = "\u0015Wzv4\u0017\u0013Qt6D+,\u0013m$|\u001cW\u0015k*<";
      b[12] = "\u000fc>8q\u001e\u000fv85\u001a\u00075#;u!\u0018I~9xw|";
      b[13] = "c>M+\u001cJa-\u00069#^Xz\u00167D[&:\u001c6\u0018&d9FoE@f'\u0016:#\u001a'|E0E\u00189,\u0010V";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Jr.class.getClassLoader());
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
            var12 = b(627672736229852L, 0L);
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
            var23 = b(627672736229852L, 0L);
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
            var23 = b(627672736229852L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'B' && var8 != 236 && var8 != 'Z' && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'B') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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
         throw new RuntimeException("a/Jr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
