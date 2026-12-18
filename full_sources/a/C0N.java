package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import native.Loader;

public non-sealed class C0N extends CJQ {
   private final Object P;
   private static int[] T;
   private static long a;
   private static Object[] e;
   private static String[] f;

   public C0N(Boolean var1) {
      this.P = Objects.requireNonNull(var1, null);
   }

   public C0N(Number var1) {
      this.P = Objects.requireNonNull(var1, null);
   }

   public C0N(String var1) {
      this.P = Objects.requireNonNull(var1, null);
   }

   public native C0N F();

   public native boolean W();

   public native boolean r();

   public native boolean h();

   @Override
   public native boolean i();

   @Override
   public native Number S();

   @Override
   public native String s();

   @Override
   public native double b();

   @Override
   public native float C();

   @Override
   public native long g();

   @Override
   public native int Q();

   @Override
   public native boolean equals(Object var1);

   @Override
   public native int hashCode();

   private static native boolean N(Object[] var0);

   public static void P(int[] var0) {
      T = var0;
   }

   public static int[] I() {
      return T;
   }

   static {
      Loader.initClass(C0N.class);
      _1fd429ce85c2b1af28c0867a381e6865();
   }

   private static native UnsupportedOperationException a(UnsupportedOperationException var0);

   private static native int e(long var0, long var2);

   private static native void d();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _1fd429ce85c2b1af28c0867a381e6865();
}
