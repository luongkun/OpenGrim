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

public record a1(List<eS> GC, float jI, fQ KZ, boolean Tv) {
   private static final long a = odd.tS(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public a1(List<eS> GC, float jI, fQ KZ, boolean Tv) {
      long var5 = a ^ 8286687449931L;
      super();
      GC = List.copyOf(GC);
      Objects.requireNonNull(KZ, null);
      if (!GC.isEmpty() && a<"e">((eS)GC.getFirst(), 4284285446377833254L, var5) == 0) {
         for (int var7 = 1; var7 < GC.size(); var7++) {
            if (a<"e">((eS)GC.get(var7), 4284285446377833254L, var5) < a<"e">((eS)GC.get(var7 - 1), 4284285446377833254L, var5)) {
               String.valueOf(GC);
               throw new IllegalArgumentException((String)null);
            }
         }

         if (jI >= 0.0F && jI < Float.POSITIVE_INFINITY) {
            this.GC = GC;
            this.jI = jI;
            this.KZ = KZ;
            this.Tv = Tv;
         } else {
            throw new IllegalArgumentException((String)null);
         }
      } else {
         String.valueOf(GC);
         throw new IllegalArgumentException((String)null);
      }
   }

   public a1(List<eS> var1, float var2, fQ var3) {
      this(var1, var2, var3, false);
   }

   public static a1 H(aO var0, float var1, fQ var2) {
      long var3 = a ^ 17891945403100L;
      return a<"µ">(var0, var1, var2, false, 4243291145525339737L, var3);
   }

   public static a1 j(aO var0, float var1, fQ var2, boolean var3) {
      return new a1(List.of(new eS(0, var0)), var1, var2, var3);
   }

   public long u() {
      long var1 = a ^ 94259028564565L;
      long var3 = 0L;

      for (int var5 = 0; var5 < this.GC.size(); var5++) {
         var3 += a<"e">(a<"e">(this.GC.get(var5), -978744778405738167L, var1), -978661845480239326L, var1);
      }

      return var3;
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
         case 0 -> 13;
         case 1 -> 17;
         case 2 -> 35;
         case 3 -> 51;
         case 4 -> 29;
         case 5 -> 63;
         case 6 -> 52;
         case 7 -> 11;
         case 8 -> 12;
         case 9 -> 22;
         case 10 -> 54;
         case 11 -> 60;
         case 12 -> 23;
         case 13 -> 18;
         case 14 -> 14;
         case 15 -> 47;
         case 16 -> 8;
         case 17 -> 61;
         case 18 -> 21;
         case 19 -> 42;
         case 20 -> 34;
         case 21 -> 26;
         case 22 -> 53;
         case 23 -> 62;
         case 24 -> 43;
         case 25 -> 10;
         case 26 -> 36;
         case 27 -> 2;
         case 28 -> 7;
         case 29 -> 48;
         case 30 -> 16;
         case 31 -> 33;
         case 32 -> 0;
         case 33 -> 19;
         case 34 -> 4;
         case 35 -> 58;
         case 36 -> 3;
         case 37 -> 41;
         case 38 -> 32;
         case 39 -> 37;
         case 40 -> 56;
         case 41 -> 30;
         case 42 -> 28;
         case 43 -> 44;
         case 44 -> 57;
         case 45 -> 6;
         case 46 -> 31;
         case 47 -> 15;
         case 48 -> 49;
         case 49 -> 5;
         case 50 -> 38;
         case 51 -> 39;
         case 52 -> 40;
         case 53 -> 1;
         case 54 -> 45;
         case 55 -> 24;
         case 56 -> 9;
         case 57 -> 25;
         case 58 -> 20;
         case 59 -> 50;
         case 60 -> 46;
         case 61 -> 55;
         case 62 -> 59;
         default -> 27;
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
      b[0] = "6'\u000fx";
      b[1] = ";w\fS";
      b[2] = float.class;
      c[2] = "java/lang/Float";
      b[3] = "cb))";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "\u001e8QZ";
      b[6] = long.class;
      c[6] = "java/lang/Long";
      b[7] = int.class;
      c[7] = "java/lang/Integer";
      b[8] = "G\rPu(\"L\u0002A:I,G\tE`";
      b[9] = "[i&\u0001ae\u0007(\u007fj}\u001eR8}\bv#[: \u0012\u001f'\u001aly\u0003|$\b(%j%sQ2>\u000ee\u007f\u0004iGPoxW/5\nv{\u000eSwP~u\u0015(+\u0011'\u001e";
      b[10] = "p\u0012^|J-q\u000e@=0l\fo\u001c:R|6\u000bE:OuK";
      b[11] = "V\u0013:1\u00108W\u000f$pj@<n}bPg\u0004St`\r}m";
      b[12] = "\t{lv*.\u0000y1lCx0,?$}zMi;d1\u0013";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, a1.class.getClassLoader());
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
            var12 = b(569511974095839L, 0L);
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
            var23 = b(569511974095839L, 0L);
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
            var23 = b(569511974095839L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 236 && var8 != 164 && var8 != 194) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 181) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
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
         throw new RuntimeException("a/a1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
