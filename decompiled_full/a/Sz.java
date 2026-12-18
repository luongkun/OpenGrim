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
import java.util.function.BooleanSupplier;
import native.Loader;

public class Sz implements AutoCloseable {
   private static int H;
   private final Object F;
   private final boolean m;
   private HK R;
   private double O;
   private double q;
   private long E;
   private long i;
   private int I;
   private int Q;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] h;
   private static String[] j;

   public Sz(Object var1, HK var2, double var3, double var5, boolean var7) {
      long var8 = a ^ 11068093190468L;
      long var10 = var8 ^ 79538055037673L;
      super();
      this.Q = a<"a">(1222, 3240025884871730792L ^ var8);
      this.F = var1;
      this.m = var7;
      this.R = var2;
      Object[] var10005 = new Object[]{null, null, var10};
      var10005[1] = var5;
      var10005[0] = var3;
      this.O = Y(var10005);
      this.q = var5;
   }

   public native void v(HK var1, double var2, double var4);

   public native void K();

   public native int t(BooleanSupplier var1);

   public native boolean e();

   public native int l();

   @Override
   public native void close();

   private native long i(Object[] var1);

   private native void q(Object[] var1);

   private static native double Y(Object[] var0);

   static {
      Loader.initClass(Sz.class);
      _bea7fddcf366e18ddd0f7351ad3a019f();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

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

   private static native void _bea7fddcf366e18ddd0f7351ad3a019f();
}
