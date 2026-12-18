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
import native.Loader;

public class jE {
   private final On d = new On();
   private static boolean w;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public native boolean c(Object var1);

   public native boolean D(Object var1, Priority var2);

   public native boolean W(CFG var1);

   public native int d();

   public native int j();

   public native int r();

   public native void W(mZ var1);

   public native void u(mZ var1);

   public native boolean Q(Object var1);

   public native boolean N(Object var1);

   public native boolean D();

   public native boolean d();

   public native boolean q(Object var1);

   public native boolean f(Object var1, long var2);

   public native boolean C(Object var1);

   public native void x();

   public static void o(boolean var0) {
      w = var0;
   }

   public static boolean O() {
      return w;
   }

   public static boolean k() {
      boolean var0 = O();
      return !var0;
   }

   static {
      Loader.initClass(jE.class);
      _4efa6b8251ed29ff5b5dc0e3d493ecc2();
   }

   private static native Pl a(Pl var0);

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

   private static native void _4efa6b8251ed29ff5b5dc0e3d493ecc2();
}
