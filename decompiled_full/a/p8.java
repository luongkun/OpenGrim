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

public class p8 {
   private static float j;
   private static float y;
   private static float k;
   private static float B;
   private static float c;
   private static float J;
   private static float U;
   private static int I;
   private static int e;
   private static AY[] S;
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public static native float V(zr var0, CEK var1, float var2);

   private static native float W(Object[] var0);

   static native float F(Object[] var0);

   static native float M(Object[] var0);

   static native float s(Object[] var0);

   static native float C(Object[] var0);

   static native float p(Object[] var0);

   public static void N(AY[] var0) {
      S = var0;
   }

   public static AY[] t() {
      return S;
   }

   static {
      Loader.initClass(p8.class);
      _8797d8a5c1d198404f135e2b8d0a9fd1();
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

   private static native void _8797d8a5c1d198404f135e2b8d0a9fd1();
}
