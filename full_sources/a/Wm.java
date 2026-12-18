package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Wm {
   private static double b;
   private final X o;
   private final AV a;
   private final double q;
   private static long c;
   private static Object[] d;
   private static String[] e;

   public Wm(int var1, AV var2) {
      this(var1, var2, -1.0);
   }

   public Wm(int var1, double var2) {
      this(var1, null, var2);
   }

   private Wm(int var1, AV var2, double var3) {
      this.o = new X(var1);
      this.a = var2;
      this.q = var3;
   }

   public native int J(CJX var1, double[] var2);

   public native int w(av var1, TU var2);

   public native int B(TU var1, TU var2);

   public native void V();

   private native double q(Object[] var1);

   private native double G(Object[] var1);

   private native double a(Object[] var1);

   private native double n(Object[] var1);

   private native double C(Object[] var1);

   private native double f(Object[] var1);

   static {
      Loader.initClass(Wm.class);
      _8c43e43db53b7228ba539f0d0d9c3020();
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

   private static native void _8c43e43db53b7228ba539f0d0d9c3020();
}
