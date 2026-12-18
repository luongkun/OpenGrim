package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import native.Loader;

public class FL {
   private static dv[] M;
   private Dh g;
   private Map<gy, s0> U;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static dv R(RX var0) {
      return M[var0.ordinal()];
   }

   public native CompletableFuture<Void> X();

   private native void F(long var1);

   private native dv H(Object[] var1);

   private native s0 h(Object[] var1);

   public native void i();

   private native void C(Object[] var1);

   private native void k(Object[] var1);

   static {
      Loader.initClass(FL.class);
      _d56cebe6ebb3abc9988ccff8aeeb8b6d();
   }

   private static native CompletionException a(CompletionException var0);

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

   private static native void _d56cebe6ebb3abc9988ccff8aeeb8b6d();
}
