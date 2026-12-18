package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public abstract sealed class CJQ permits C0E, CJG, C0N, CJO {
   private static String Y;
   private static long b;
   private static Object[] c;
   private static String[] d;

   public abstract CJQ x();

   public native boolean p();

   public native boolean G();

   public native boolean y();

   public native boolean k();

   public native C0E e();

   public native CJG n();

   public native C0N T();

   public native boolean i();

   public native Number S();

   public native String s();

   public native double b();

   public native float C();

   public native long g();

   public native int Q();

   @Override
   public native String toString();

   public static void Z(String var0) {
      Y = var0;
   }

   public static native String c();

   static {
      Loader.initClass(CJQ.class);
      _a5b8cf23a04d3cc0440b6812c3fe6456();
   }

   private static native IllegalStateException b(IllegalStateException var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _a5b8cf23a04d3cc0440b6812c3fe6456();
}
