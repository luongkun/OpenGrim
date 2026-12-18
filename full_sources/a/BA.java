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

public class BA extends B2 {
   private final BooleanSupplier K;
   private final boolean z;
   private CJJ y = CJJ.s;
   private C01 i;
   private C01 h;
   private C01 R;
   private boolean n;
   private zD s;
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] j;
   private static String[] k;

   public BA(xC var1, AC var2, BooleanSupplier var3) {
      this(var1, var2, var3, false);
   }

   protected BA(xC var1, AC var2, BooleanSupplier var3, boolean var4) {
      super(var1, var2);
      this.K = var3;
      this.z = var4;
   }

   @Override
   public native boolean g();

   @Override
   public native boolean F();

   @Override
   public native void h();

   @Override
   public native boolean M();

   @Override
   public native boolean h();

   private native boolean k(Object[] var1);

   private native void M(Object[] var1);

   private native void e(Object[] var1);

   private native void T(Object[] var1);

   private native void z(Object[] var1);

   private native void V(Object[] var1);

   private native boolean N(Object[] var1);

   static {
      Loader.initClass(BA.class);
      _2e0031d5470b55c93499ace12eee9121();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _2e0031d5470b55c93499ace12eee9121();
}
