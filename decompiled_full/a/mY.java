package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import native.Loader;

public class mY {
   private volatile Map<String, CPa> Q = Map.of();
   private static String[] v;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public native void W(Map<String, CPa> var1);

   public native boolean h(String var1);

   public native String k(String var1);

   public native CEm e(String var1);

   public native long F(String var1);

   public native void y();

   private static native String Q(Object[] var0);

   public static void i(String[] var0) {
      v = var0;
   }

   public static String[] U() {
      return v;
   }

   static {
      Loader.initClass(mY.class);
      _b0f9c5aa459f1359367c6e84b8af8ac2();
   }

   private static native Pl a(Pl var0);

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

   private static native void _b0f9c5aa459f1359367c6e84b8af8ac2();
}
