package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import native.Loader;

public class gO {
   private static boolean d;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native CJG b(List<AY> var0);

   public static native void V(xr var0, CJG var1);

   public static void B(boolean var0) {
      d = var0;
   }

   public static boolean H() {
      return d;
   }

   public static boolean n() {
      boolean var0 = H();
      return !var0;
   }

   static {
      Loader.initClass(gO.class);
      _2ce775cf2b8848a669a26814d58b0cb5();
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

   private static native void _2ce775cf2b8848a669a26814d58b0cb5();
}
