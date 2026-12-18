package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class X {
   public static int o;
   public static int H;
   public static int B;
   public static int k;
   public static int K;
   public static int d;
   public static int W;
   private final int i;
   private long D;
   private long N;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native boolean B();

   public X(int var1) {
      this.i = var1;
   }

   native long f(Object[] var1);

   public native TU h(TU var1, TU var2);

   public native int j(TU var1, TU var2, double var3, double var5, double var7);

   public native void M();

   public static native double i();

   private static native double d(Object[] var0);

   static {
      Loader.initClass(X.class);
      _dda6d37ad1c27cf39920fc573690cfcb();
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

   private static native void _dda6d37ad1c27cf39920fc573690cfcb();
}
