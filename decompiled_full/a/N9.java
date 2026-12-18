package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ThreadLocalRandom;
import native.Loader;

public class N9 implements CharSequence {
   int[] Z;
   int[] h;
   private static String L;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public N9(String var1) {
      long var2 = a ^ 89571802391817L;
      long var4 = var2 ^ 15843393133446L;
      super();
      int var6 = var1.length();
      int[] var7 = new int[Math.min(var6, a<"f">(5034, 6768614694572672570L ^ var2))];
      ThreadLocalRandom var8 = ThreadLocalRandom.current();
      int var9 = 0;

      try {
         while (var9 < var7.length) {
            var7[var9] = (char)var8.nextInt(a<"f">(6341, 4741089045126368598L ^ var2));
            var9++;
         }
      } catch (IllegalArgumentException var10) {
         throw b<"ó">(var10, 3106506575803456253L, var2);
      }

      int[] var11 = b<"ó">(var1, 3106622748499856823L, var2);
      int var10003 = var11.length;
      Object[] var10006 = new Object[]{null, null, null, null, var4};
      var10006[3] = var10003;
      var10006[2] = 0;
      var10006[1] = var7;
      var10006[0] = var11;
      P(var10006);
      this.Z = var7;
      this.h = var11;
   }

   public N9(byte[] var1) {
      long var2 = a ^ 3177568914098L;
      long var4 = var2 ^ 103337072178237L;
      super();
      int var7 = var1.length;
      String var10000 = b<"ó">(4946794834671449467L, var2);
      int[] var8 = new int[Math.min(var7, a<"f">(5034, 6768523929672034689L ^ var2))];
      String var6 = var10000;
      ThreadLocalRandom var9 = ThreadLocalRandom.current();
      int var10 = 0;

      while (true) {
         if (var10 < var8.length) {
            try {
               var16 = var8;
               if (var6 == null) {
                  break;
               }

               var8[var10] = var9.nextInt(a<"f">(6341, 4741138983359849197L ^ var2));
               var10++;
               if (var6 != null) {
                  continue;
               }
            } catch (IllegalArgumentException var13) {
               throw b<"ó">(var13, 4947156711237842246L, var2);
            }

            label48: {
               try {
                  if (b<"ó">(4945014843641778754L, var2)) {
                     var17 = false;
                     break label48;
                  }
               } catch (IllegalArgumentException var14) {
                  throw b<"ó">(var14, 4947156711237842246L, var2);
               }

               var17 = true;
            }

            b<"ó">(var17, 4947062474612502169L, var2);
         }

         var16 = new int[var1.length];
         break;
      }

      int[] var15 = var16;
      int var11 = 0;

      while (true) {
         if (var11 < var1.length) {
            try {
               var15[var11] = var1[var11];
               if (var6 == null) {
                  break;
               }

               var11++;
               if (var6 != null) {
                  continue;
               }
            } catch (IllegalArgumentException var12) {
               throw b<"ó">(var12, 4947156711237842246L, var2);
            }
         }

         int var10003 = var15.length;
         Object[] var10006 = new Object[]{null, null, null, null, var4};
         var10006[3] = var10003;
         var10006[2] = 0;
         var10006[1] = var8;
         var10006[0] = var15;
         P(var10006);
         this.Z = var8;
         this.h = var15;
         break;
      }
   }

   public N9(int[] var1) {
      long var2 = a ^ 20251750416947L;
      long var4 = var2 ^ 85164483198140L;
      long var6 = var2 ^ 76658015993058L;
      super();
      int[] var8 = g(new Object[]{var1, var6});
      int[] var9 = new int[Math.min(var8.length, a<"f">(5034, 6768541009357512960L ^ var2))];
      ThreadLocalRandom var10 = ThreadLocalRandom.current();
      int var11 = 0;

      try {
         while (var11 < var9.length) {
            var9[var11] = var10.nextInt(a<"f">(6341, 4741155994188753516L ^ var2));
            var11++;
         }
      } catch (IllegalArgumentException var12) {
         throw b<"ó">(var12, 5487289085653122503L, var2);
      }

      int var10003 = var8.length;
      Object[] var10006 = new Object[]{null, null, null, null, var4};
      var10006[3] = var10003;
      var10006[2] = 0;
      var10006[1] = var9;
      var10006[0] = var8;
      P(var10006);
      this.Z = var9;
      this.h = var8;
   }

   public N9(int[] var1, int[] var2) {
      this.Z = var2;
      this.h = var1;
   }

   public static N9 W(String var0) {
      return new N9(var0);
   }

   public static N9 N(int[] var0) {
      return new N9(var0);
   }

   public static C8 k() {
      return new C8();
   }

   public int[] k() {
      int[] var1 = new int[this.length()];
      int var2 = 0;

      try {
         while (var2 < var1.length) {
            var1[var2] = this.charAt(var2);
            var2++;
         }

         return var1;
      } catch (IllegalArgumentException var3) {
         throw a(var3);
      }
   }

   private static native int[] g(Object[] var0);

   private static native void P(Object[] var0);

   @Override
   public native int length();

   @Override
   public native char charAt(int var1);

   @Override
   public native boolean equals(Object var1);

   @Override
   public native int hashCode();

   @Override
   public native String toString();

   @Override
   public native CharSequence subSequence(int var1, int var2);

   public static void A(String var0) {
      L = var0;
   }

   public static String m() {
      return L;
   }

   static {
      Loader.initClass(N9.class);
      _c5ddc9677c3b06ae72ab66b9734471b8();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _c5ddc9677c3b06ae72ab66b9734471b8();
}
