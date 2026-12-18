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
import java.util.AbstractMap.SimpleImmutableEntry;

public record oI(boolean oM, double vF, KO jz, List<pD> oW, List<Ag> o6, List<g0> oi, d1 fK, E8 Ry) {
   public static final oI a;
   private static final long b = odd.PR(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[18];
   private static final String[] d = new String[18];

   public oI(boolean oM, double vF, KO jz, List<pD> oW, List<Ag> o6, List<g0> oi, d1 fK, E8 Ry) {
      long var10 = b ^ 22822818806643L;
      super();
      vF = a<"F">(null, vF, 5065693097742381522L, var10);
      Objects.requireNonNull(jz, null);
      oW = a<"F">(null, oW, 5065864220305123417L, var10);
      o6 = a<"F">(null, o6, 5065864220305123417L, var10);
      oi = a<"F">(null, oi, 5065864220305123417L, var10);
      Objects.requireNonNull(fK, null);
      Objects.requireNonNull(Ry, null);
      this.oM = oM;
      this.vF = vF;
      this.jz = jz;
      this.oW = oW;
      this.o6 = o6;
      this.oi = oi;
      this.fK = fK;
      this.Ry = Ry;
   }

   public boolean oG() {
      long var1 = b ^ 119966338322091L;
      return a<"F">(this.oW, -5506507030880054648L, var1);
   }

   public boolean oY() {
      long var1 = b ^ 137122800441921L;
      return a<"F">(this.o6, 2845760365547372016L, var1);
   }

   static {
      long var0 = b ^ 89144348396911L;
      a();
      a = new oI(
         true,
         1.0,
         a<"Ø">(-1128352360860037837L, var0),
         List.of(),
         List.of(),
         List.of(),
         a<"Ø">(-1130291153375227729L, var0),
         a<"Ø">(-1128372295359064035L, var0)
      );
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 29;
         case 1 -> 19;
         case 2 -> 3;
         case 3 -> 35;
         case 4 -> 10;
         case 5 -> 37;
         case 6 -> 52;
         case 7 -> 1;
         case 8 -> 39;
         case 9 -> 54;
         case 10 -> 43;
         case 11 -> 56;
         case 12 -> 47;
         case 13 -> 48;
         case 14 -> 5;
         case 15 -> 9;
         case 16 -> 26;
         case 17 -> 6;
         case 18 -> 30;
         case 19 -> 44;
         case 20 -> 34;
         case 21 -> 40;
         case 22 -> 31;
         case 23 -> 53;
         case 24 -> 50;
         case 25 -> 62;
         case 26 -> 12;
         case 27 -> 51;
         case 28 -> 14;
         case 29 -> 57;
         case 30 -> 20;
         case 31 -> 38;
         case 32 -> 15;
         case 33 -> 60;
         case 34 -> 2;
         case 35 -> 18;
         case 36 -> 27;
         case 37 -> 58;
         case 38 -> 42;
         case 39 -> 33;
         case 40 -> 25;
         case 41 -> 7;
         case 42 -> 63;
         case 43 -> 59;
         case 44 -> 46;
         case 45 -> 28;
         case 46 -> 45;
         case 47 -> 23;
         case 48 -> 17;
         case 49 -> 13;
         case 50 -> 11;
         case 51 -> 22;
         case 52 -> 16;
         case 53 -> 49;
         case 54 -> 36;
         case 55 -> 4;
         case 56 -> 0;
         case 57 -> 8;
         case 58 -> 24;
         case 59 -> 61;
         case 60 -> 55;
         case 61 -> 21;
         case 62 -> 32;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "ZtTi";
      c[1] = "e&\b%/.{.\u0012jM2|3";
      c[2] = boolean.class;
      d[2] = "java/lang/Boolean";
      c[3] = "SR*8";
      c[4] = "9U:F";
      c[5] = "D$rq/^O+c>RF\\,jw";
      c[6] = double.class;
      d[6] = "java/lang/Double";
      c[7] = "|}U\u007f";
      c[8] = "^\u0016Y\u0018";
      c[9] = "\n D?";
      c[10] = "M \bh\u0012nF/\u0019's`M$\u001d}";
      c[11] = "H\u0013\u000b\u000ey\u007f\u0011\u001aI\u0002DKr]\t^;`\u000f\u0000Y\u0002'\u000eKQ\f\r*2K\u0013\u000f\u000eD7BY[\fx7\u0000ZXb";
      c[12] = "cd0[ G+90g{x`5p\b~D`ws\u000b\u0010Bc:)\u000e,Fdhxg";
      c[13] = "\u001b\u000f}d:<\u001f\u001af{\u0007\"&Yk~`\u007fX]~e\u007f";
      c[14] = "\u0010^\u0002yfxIW@u[q*\u0010\u0000)$gWMPu8\t\u0016LMs8p[U\u0005r[5J\\[v\"xS\u0014Z\u0015";
      c[15] = "\\\u0017\u001b.YgV\u000fNr$QfLApKoZL\u0003sH\u0001\\ON)M=XH\u001cx$";
      c[16] = ",\frLXl/LmZ)F\u0012\t-TUfi\nmKC";
      c[17] = "_#\u0004R|Y]'\u001fEFXa\u007f\u001dW8\u0006\u0004}\u0019L/";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, oI.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(736974040903331L, 0L);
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
      Object var5 = c[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(736974040903331L, 0L);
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
            var23 = b(736974040903331L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'N' && var8 != 164 && var8 != 216 && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'F') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'N') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 216) {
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
         throw new RuntimeException("a/oI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
