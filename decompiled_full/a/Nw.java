package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Nw extends RuntimeException {
   private static int[] S;
   private static Object[] a;
   private static String[] b;

   public Nw(Throwable var1) {
      super(var1);
   }

   @Override
   public synchronized native Throwable fillInStackTrace();

   public static void y(int[] var0) {
      S = var0;
   }

   public static int[] m() {
      return S;
   }

   static {
      Loader.initClass(Nw.class);
      _22c7bdaef884af6ce061681fd6bc2e55();
   }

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

   private static native void _22c7bdaef884af6ce061681fd6bc2e55();
}
