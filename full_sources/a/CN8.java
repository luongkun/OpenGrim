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

public class CN8<T> {
   private final LM<BQ> O;
   private @Nullable T c;
   private static final long a = odd.RY(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[17];
   private static final String[] d = new String[17];

   public CN8(Uj var1) {
      long var2 = a ^ 64777849776334L;
      super();
      this.O = a<"j">(var1, 1, 8309185568056259086L, var2);
   }

   public LM<BQ> H() {
      return this.O;
   }

   public void o(T var1) {
      long var2 = a ^ 94095371662381L;
      this.c = Objects.requireNonNull((T)var1, (String)null);
      a<"j">(this.O, 3437354098604715844L, var2);
      a<"j">(this.O, a<"Z">(3436985044681591711L, var2), 3437037845034348398L, var2);
   }

   public void F() {
      long var1 = a ^ 90321496399604L;
      this.c = null;
      a<"j">(this.O, -8832991640649497187L, var1);
      a<"j">(this.O, a<"Z">(-8832799109882240698L, var1), -8832746322816793161L, var1);
   }

   public void q() {
      long var1 = a ^ 62569498162762L;
      this.c = null;
      a<"j">(this.O, -1309278468599124701L, var1);
   }

   public boolean Q() {
      long var1 = a ^ 131343489678000L;
      boolean var3 = a<"W">(7002897846001235453L, var1);

      try {
         boolean var10000 = a<"j">(this.O, 7002735624047330918L, var1);
         if (var3) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (Pl var4) {
         throw a<"W">(var4, 7002550393904313938L, var1);
      }

      return false;
   }

   public @Nullable T X() {
      return this.c;
   }

   public @Nullable T J() {
      long var1 = a ^ 91733384204766L;
      Object var3 = this.c;
      a<"j">(this, 5352303210664927718L, var1);
      return (T)var3;
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 22;
         case 1 -> 63;
         case 2 -> 59;
         case 3 -> 34;
         case 4 -> 40;
         case 5 -> 52;
         case 6 -> 15;
         case 7 -> 31;
         case 8 -> 29;
         case 9 -> 10;
         case 10 -> 47;
         case 11 -> 14;
         case 12 -> 20;
         case 13 -> 60;
         case 14 -> 58;
         case 15 -> 7;
         case 16 -> 54;
         case 17 -> 21;
         case 18 -> 49;
         case 19 -> 48;
         case 20 -> 27;
         case 21 -> 46;
         case 22 -> 12;
         case 23 -> 32;
         case 24 -> 11;
         case 25 -> 18;
         case 26 -> 3;
         case 27 -> 8;
         case 28 -> 37;
         case 29 -> 42;
         case 30 -> 50;
         case 31 -> 24;
         case 32 -> 4;
         case 33 -> 25;
         case 34 -> 30;
         case 35 -> 28;
         case 36 -> 51;
         case 37 -> 19;
         case 38 -> 45;
         case 39 -> 61;
         case 40 -> 23;
         case 41 -> 1;
         case 42 -> 55;
         case 43 -> 26;
         case 44 -> 13;
         case 45 -> 44;
         case 46 -> 16;
         case 47 -> 17;
         case 48 -> 38;
         case 49 -> 35;
         case 50 -> 43;
         case 51 -> 39;
         case 52 -> 57;
         case 53 -> 62;
         case 54 -> 41;
         case 55 -> 2;
         case 56 -> 9;
         case 57 -> 56;
         case 58 -> 36;
         case 59 -> 33;
         case 60 -> 5;
         case 61 -> 53;
         case 62 -> 0;
         default -> 6;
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
      b[0] = "h!\u0003\b";
      b[1] = ">\u001d__s\u00065\u0012N\u0010\u0012\b>\u0019JJ";
      b[2] = void.class;
      d[2] = "java/lang/Void";
      b[3] = "\fy`\u0002";
      b[4] = "N\u007fN<";
      b[5] = boolean.class;
      d[5] = "java/lang/Boolean";
      b[6] = "T\\0\u00177";
      b[7] = "yUW[";
      b[8] = int.class;
      d[8] = "java/lang/Integer";
      b[9] = "h7G9@l76Mc{tSa\u0014?\tco$\u00108\u001c\u0012";
      b[10] = "zA\u0005%{i0QTq\u0014q@\u0011Rw{d\"[B&/";
      b[11] = "\u000e8Oa~I\r?^\u0002(.\rj\u0001\u007f&H])\u0005mA\u0017H;F|qJ\u00050\u0002\u0002";
      b[12] = "fQ`s_0\"[dqg!Z\u0001g,\u0015.([`7\u0017HgPm8\u0001:=Wv:g";
      b[13] = "nGx,I#1Frvr6U\u0013*fO$3Ksf\u001c]oCctM:lDr\u0017";
      b[14] = "]8C\u0019\nU^?RzL2[o\u000f\bD\u000e\u001ek\b\u001d5";
      b[15] = "w}@*i>tzQI(Yto\\1(i)\"WuV";
      b[16] = "%3QY\bva9U[0w\u0019gF\rHp):\u000b\u0006\f\u000e";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, CN8.class.getClassLoader());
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
            var12 = b(113459739244540L, 0L);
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
            var23 = b(113459739244540L, 0L);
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
            var23 = b(113459739244540L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 203 && var8 != 'R' && var8 != 'Z' && var8 != 217) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 203) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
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
         throw new RuntimeException("a/CN8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
