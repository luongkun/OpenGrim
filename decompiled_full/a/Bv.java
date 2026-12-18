package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.IntSupplier;
import native.Loader;

public class Bv extends B2 {
   private final AV S;
   private final IntSupplier T;
   private CF1 U = CF1.R;
   private int G;
   private static long a;
   private static long b;
   private static Object[] d;
   private static String[] e;

   public Bv(xC var1, AC var2, AV var3, IntSupplier var4) {
      super(var1, var2);
      this.S = var3;
      this.T = var4;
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

   @Override
   public native boolean s();

   private native void K(Object[] var1);

   private native void L(Object[] var1);

   private native void v(Object[] var1);

   private native boolean E(Object[] var1);

   private native int X(Object[] var1);

   private native int Q(Object[] var1);

   private native int E(Object[] var1);

   private native int T(Object[] var1);

   private native void B(Object[] var1);

   private native void Z(Object[] var1);

   static {
      Loader.initClass(Bv.class);
      _9d977d1c7afa14717471358cb17a5867();
   }

   private static native Pl a(Pl var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _9d977d1c7afa14717471358cb17a5867();
}
