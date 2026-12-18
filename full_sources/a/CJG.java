package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import native.Loader;
import org.jspecify.annotations.Nullable;

public non-sealed class CJG extends CJQ implements Iterable<CJQ> {
   private final List<CJQ> l = new ArrayList<>();
   private static boolean w;
   private static long a;
   private static Object[] e;
   private static String[] f;

   public native CJG E();

   public native void e(@Nullable CJQ var1);

   public native void R(@Nullable String var1);

   public native void L(@Nullable Number var1);

   public native void m(@Nullable Boolean var1);

   public native CJQ F(int var1);

   public native int G();

   public native boolean t();

   public native List<CJQ> T();

   @Override
   public native Iterator<CJQ> iterator();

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

   private native CJQ M(Object[] var1);

   public static void r(boolean var0) {
      w = var0;
   }

   public static boolean H() {
      return w;
   }

   public static boolean w() {
      boolean var0 = H();
      return !var0;
   }

   static {
      Loader.initClass(CJG.class);
      _5cb3e5b6219bbc427aeb55e1191cf3ef();
   }

   private static native IllegalStateException a(IllegalStateException var0);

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

   private static native void _5cb3e5b6219bbc427aeb55e1191cf3ef();
}
