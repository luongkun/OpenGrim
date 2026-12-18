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

class fX {
   private static long T;
   private static long g;
   private static float o;
   private long i;
   private long K;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map h;
   private static Object[] j;
   private static String[] k;

   fX(long var1, long var3) {
      long var5 = a ^ 14434199229506L;
      boolean var7 = c<"ÿ">(8014082437158053616L, var5);
      super();
      if (var7) {
         if ((var1 | var3) == 0L) {
            var1 = b<"x">(16755, 5648703742175944643L ^ var5);
            var3 = b<"x">(9488, 377955969967520674L ^ var5);
         }

         this.i = var1;
         this.K = var3;
      }
   }

   static native fX x(long var0);

   native long y();

   native float E();

   private static native long S(long var0);

   static {
      Loader.initClass(fX.class);
      _16e479133ced6c0016086654aa8f9eba();
   }

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native long b(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _16e479133ced6c0016086654aa8f9eba();
}
