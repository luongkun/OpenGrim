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

public class dr {
   private static int k;
   private static double d;
   private static int B;
   private static int x;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public static native kj i(kj var0, o_ var1);

   private static native int h(Object[] var0);

   private static native boolean B(Object[] var0);

   private static native int z(Object[] var0);

   private static native boolean V(Object[] var0);

   private static native boolean k(Object[] var0);

   private static native boolean c(Object[] var0);

   static {
      Loader.initClass(dr.class);
      _c0d264dc2054776bec9d7c7909fdf0b5();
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

   private static native void _c0d264dc2054776bec9d7c7909fdf0b5();
}
