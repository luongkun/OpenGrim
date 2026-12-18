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
import lombok.Generated;
import native.Loader;

public class xU extends xk {
   static long w;
   private final AS a;
   private static long b;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map i;
   private static Object[] l;
   private static String[] n;

   public xU() {
      long var1 = b ^ 30260847419654L;
      int[] var10001 = new int[8];
      var10001[0] = 85;
      var10001[1] = 115;
      var10001[2] = 101;
      var10001[3] = 32;
      var10001[4] = 105;
      var10001[5] = 116;
      var10001[6] = 101;
      var10001[7] = 109;
      super(N9.N(var10001));
      this.a = new AS(this);
   }

   @Override
   public native C_ t(xC var1);

   @Generated
   public native AS J();

   static {
      Loader.initClass(xU.class);
      _77e2927129a4d1fe2130a9a63cd5a738();
   }

   private static native int b(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int i(long var0, long var2);

   private static native void b();

   private static native Class j(long var0, long var2);

   private static native Field e(Class var0, String var1, Class var2);

   private static native Field f(Class var0, String var1, Class var2);

   private static native Field k(long var0, long var2);

   private static native Method e(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method f(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method l(long var0, long var2);

   private static native MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _77e2927129a4d1fe2130a9a63cd5a738();
}
