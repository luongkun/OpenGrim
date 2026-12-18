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

public abstract class _A<T> {
   private final QR Y;
   private final Class<T> n;
   private static AY[] I;
   private static final long ab = odd.aU(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[21];
   private static final String[] cb = new String[21];

   protected _A(QR var1, Class<T> var2) {
      this.Y = Objects.requireNonNull(var1, null);
      this.n = Objects.requireNonNull(var2, null);
   }

   public QR B() {
      return this.Y;
   }

   public Class<T> h() {
      return this.n;
   }

   public long v(int var1) {
      long var2 = ab ^ 134782869052053L;
      Objects.checkIndex(var1, c<"Á">(this.Y, -1834482437915960874L, var2).size());
      return 1L << var1;
   }

   public abstract List<_A<?>> y();

   public abstract boolean E(T var1, int var2);

   public abstract int C(T var1, int var2);

   public abstract float i(T var1, int var2);

   public abstract CharSequence H(T var1, int var2);

   public abstract Object v(T var1, int var2);

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   protected RuntimeException k(int var1, f9 var2) {
      long var3 = ab ^ 72110859108449L;
      AY[] var10000 = c<"Î">(-4864332198133998183L, var3);
      List var6 = c<"Á">(this.Y, -4864273589517434078L, var3);
      AY[] var5 = var10000;

      label31: {
         label30: {
            label29: {
               try {
                  var11 = var1;
                  if (var5 == null) {
                     break label29;
                  }

                  if (var1 < 0) {
                     break label30;
                  }
               } catch (IndexOutOfBoundsException var10) {
                  throw c<"Î">(var10, -4866049063371991118L, var3);
               }

               var11 = var1;
            }

            try {
               if (var11 < var6.size()) {
                  break label31;
               }
            } catch (IndexOutOfBoundsException var9) {
               throw c<"Î">(var9, -4866049063371991118L, var3);
            }
         }

         try {
            c<"Á">(this.Y, -4864406842403387943L, var3);
            return new IndexOutOfBoundsException(null);
         } catch (IndexOutOfBoundsException var8) {
            throw c<"Î">(var8, -4866049063371991118L, var3);
         }
      }

      FC var7 = (FC)var6.get(var1);
      c<"Á">(var7, -4865636891522079470L, var3);
      c<"Á">(this.Y, -4864406842403387943L, var3);
      c<"Á">(c<"Á">(c<"Á">(var7, -4865850635605783209L, var3), -4864232473639181136L, var3), -4865694180376437227L, var3);
      c<"Á">(var2, -4865694180376437227L, var3);
      return new IllegalArgumentException((String)null);
   }

   public static void p(AY[] var0) {
      I = var0;
   }

   public static AY[] R() {
      return I;
   }

   static {
      long var0 = ab ^ 99331622157188L;
      a();
      if (c<"Î">(5159841362959640188L, var0) == null) {
         c<"Î">(new AY[1], 5160128211272920293L, var0);
      }
   }

   private static IndexOutOfBoundsException a(IndexOutOfBoundsException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (cb[var4] != null) {
         return var4;
      }

      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 11;
         case 1 -> 27;
         case 2 -> 0;
         case 3 -> 25;
         case 4 -> 40;
         case 5 -> 46;
         case 6 -> 61;
         case 7 -> 6;
         case 8 -> 35;
         case 9 -> 59;
         case 10 -> 5;
         case 11 -> 4;
         case 12 -> 55;
         case 13 -> 10;
         case 14 -> 14;
         case 15 -> 58;
         case 16 -> 30;
         case 17 -> 48;
         case 18 -> 52;
         case 19 -> 44;
         case 20 -> 29;
         case 21 -> 31;
         case 22 -> 33;
         case 23 -> 16;
         case 24 -> 20;
         case 25 -> 63;
         case 26 -> 18;
         case 27 -> 43;
         case 28 -> 32;
         case 29 -> 57;
         case 30 -> 21;
         case 31 -> 39;
         case 32 -> 15;
         case 33 -> 47;
         case 34 -> 17;
         case 35 -> 34;
         case 36 -> 50;
         case 37 -> 28;
         case 38 -> 53;
         case 39 -> 51;
         case 40 -> 26;
         case 41 -> 42;
         case 42 -> 36;
         case 43 -> 13;
         case 44 -> 60;
         case 45 -> 49;
         case 46 -> 37;
         case 47 -> 62;
         case 48 -> 1;
         case 49 -> 22;
         case 50 -> 41;
         case 51 -> 8;
         case 52 -> 3;
         case 53 -> 54;
         case 54 -> 56;
         case 55 -> 19;
         case 56 -> 2;
         case 57 -> 45;
         case 58 -> 12;
         case 59 -> 38;
         case 60 -> 9;
         case 61 -> 23;
         case 62 -> 7;
         default -> 24;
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

      cb[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      bb[0] = "\u0019<q'";
      bb[1] = "\nr?k";
      bb[2] = "\u000e\b\u000fu";
      bb[3] = "\u0013P.\\4\u001d\u0018_?\u0013I\u0005\u000bX6Z";
      bb[4] = "e(rc";
      bb[5] = "| \"x(\u0015\u001c";
      bb[6] = "z@#u";
      bb[7] = "X\"{{0eF*a4RyA7";
      bb[8] = "*-7'\u0014\u0006!\"&hs\u0004$)9\tO\u001e\u000f*\u0003)O\u0004$?\u0004>Y\u000f08()T";
      bb[9] = "\u0007CM;iVg";
      bb[10] = void.class;
      cb[10] = "java/lang/Void";
      bb[11] = "sj{\u00001TxejOPZsnn\u0015";
      bb[12] = ",\u001c8*^SvO5g72\u0017\u001c9;XYgLj)\u000bh";
      bb[13] = "8!|V9|\u007feu[W^VY(S7z~ej_m|\u0004";
      bb[14] = "6I\u0015FFZk\u0003\u00167ht\u0006ADQDYeA\u000e\\H6";
      bb[15] = "(+r$7^oo{)Yz_S 2+Gn7#&5Y\u0014";
      bb[16] = "1B\u0000L0Kk\u0011\r\u0001Y\b\nB\u0001]6Az\u0012ROep4\f\u001eN7\u0017dL\fSY";
      bb[17] = "T\f\\+=j\u0007\u0016\u001euL_+|P~,u\u0001\u0010\r4/\u0004";
      bb[18] = "d-6mi+77t3\u0018#\u0016]0hx''ard\"!]";
      bb[19] = "vo\u001c9&\u000ev%\u00115I\u000bOd\u001b7+\u0017s&\u0017m-m";
      bb[20] = "WS?]H\u0012\r\u00002\u0010!@lP&\u001a\u0010E\u001c\u000blZ\u001f)Q\u0017f\u0011MY\n]&\u001e!";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(cb[var4], false, _A.class.getClassLoader());
            bb[var4] = var5;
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = cb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            bb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  bb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(828006391780417L, 0L);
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = cb[var4];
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
            bb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(828006391780417L, 0L);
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
                  bb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(828006391780417L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'L' && var8 != 186 && var8 != 196 && var8 != 'm') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 206) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/_A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
