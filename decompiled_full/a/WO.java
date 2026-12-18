package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class WO {
   private static String[] H;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native void T(AutoCloseable var0, boolean var1, boolean var2, Throwable var3);

   public static void N(String[] var0) {
      H = var0;
   }

   public static String[] z() {
      return H;
   }

   static {
      Loader.initClass(WO.class);
      _becdeef2e10bce1a73fa4416dda77b14();
   }

   private static native Throwable a(Throwable var0);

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

   private static native void _becdeef2e10bce1a73fa4416dda77b14();
}
