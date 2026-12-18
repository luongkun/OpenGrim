package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class TU {
   private final float f;
   private final float m;
   private static String[] G;
   private static long a;
   private static Object[] b;
   private static String[] c;

   private TU(float var1, float var2) {
      this.f = var1;
      this.m = var2;
   }

   public static TU L(float var0, float var1) {
      return new TU(var0, var1);
   }

   public static TU p(eX var0) {
      long var1 = a ^ 20567378443924L;
      return new TU(a<"Á">(var0, 6491391491928218808L, var1), a<"Á">(var0, 6491950083860566259L, var1));
   }

   public static TU V(mz var0) {
      long var1 = a ^ 5038279519261L;
      return new TU(
         (float)a<"X">(
            Math.toDegrees(Math.atan2(a<"Á">(var0, 617589814403633160L, var1), a<"Á">(var0, 619480040350257949L, var1))) - 90.0, 619283592477235241L, var1
         ),
         (float)a<"X">(
            Math.toDegrees(
               -Math.atan2(
                  a<"Á">(var0, 620399908631371389L, var1), Math.hypot(a<"Á">(var0, 619480040350257949L, var1), a<"Á">(var0, 617589814403633160L, var1))
               )
            ),
            619283592477235241L,
            var1
         )
      );
   }

   public static TU S(mz var0) {
      long var1 = a ^ 135830767144840L;
      return a<"X">(
         a<"Ú">(var0, a<"Ú">(a<"Ú">(a<"i">(7711335149807704939L, var1), 7713459298820412213L, var1), 7711568256340664190L, var1), 7712174911689311600L, var1),
         7714054499972521662L,
         var1
      );
   }

   public static TU S(SI var0) {
      long var1 = a ^ 73122066175537L;
      return new TU(a<"Ú">(var0, -958778952236046869L, var1), a<"Ú">(var0, -954870590433531146L, var1));
   }

   public static TU p(TU var0, TU var1, float var2) {
      long var3 = a ^ 70225101851439L;
      return a<"X">(
         a<"X">(var2, a<"Ú">(var0, 8043868354627597654L, var3), a<"Ú">(var1, 8043868354627597654L, var3), 8043743286133951720L, var3),
         a<"X">(var2, a<"Ú">(var0, 8047748127346719676L, var3), a<"Ú">(var1, 8047748127346719676L, var3), 8047646922834271913L, var3),
         8043649488930018793L,
         var3
      );
   }

   public static native TU x();

   public float b() {
      return this.f;
   }

   public float i() {
      return this.m;
   }

   public native TU n(TU var1);

   public native TU e(TU var1);

   public float Y(TU var1) {
      long var2 = a ^ 73517963444543L;
      float var4 = a<"X">(var1.f - this.f, -1892634146482518643L, var2);
      float var5 = var1.m - this.m;
      return (float)Math.sqrt(var4 * var4 + var5 * var5);
   }

   public native void O(SI var1);

   public mz s() {
      long var1 = a ^ 51150409637440L;
      float var3 = this.m * (float) (Math.PI / 180.0);
      float var4 = -this.f * (float) (Math.PI / 180.0);
      float var5 = a<"X">(var4, 8848717338746115996L, var1);
      float var6 = a<"X">(var4, 8845777518908751909L, var1);
      float var7 = a<"X">(var3, 8848717338746115996L, var1);
      float var8 = a<"X">(var3, 8845777518908751909L, var1);
      return new mz(var6 * var7, -var8, var5 * var7);
   }

   @Override
   public native boolean equals(Object var1);

   public static void K(String[] var0) {
      G = var0;
   }

   public static String[] E() {
      return G;
   }

   static {
      Loader.initClass(TU.class);
      _9b77394865b8060b43de194adefc17a3();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, TU.class.getClassLoader());
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static native Field a(Class var0, String var1, Class var2);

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

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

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

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _9b77394865b8060b43de194adefc17a3();
}
