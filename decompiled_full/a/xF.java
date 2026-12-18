package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class xF {
   public static int m;
   public static int d;
   public static int X;
   private static AtomicInteger N;
   private final int E;
   private final DC j;
   private final int A;
   private final double R;
   private final double l;
   private final double x;
   private final @Nullable SI P;
   private static long a;
   private static Object[] b;
   private static String[] c;

   xF(DC var1, int var2, double var3, double var5, double var7, @Nullable SI var9) {
      this.E = N.incrementAndGet();
      this.j = var1;
      this.A = var2;
      this.R = var3;
      this.l = var5;
      this.x = var7;
      this.P = var9;
   }

   public int q() {
      return this.E;
   }

   public native int B();

   public native double J(int var1);

   public native @Nullable SI D();

   public native Wm b();

   public native void N();

   public int W() {
      return this.j.F(new Object[0]);
   }

   public native float s();

   public native boolean M();

   public native RT c();

   public boolean W() {
      long var1 = a ^ 59303455588438L;
      return a<"à">(a<"à">(this.j, new Object[0], -4436342001557819517L, var1), -4436444886355927691L, var1);
   }

   public native boolean o();

   public boolean P() {
      long var1 = a ^ 9370689181378L;
      return a<"à">(this.j, new Object[0], -3100401998030952851L, var1);
   }

   public native boolean T();

   static {
      Loader.initClass(xF.class);
      _8d57b7eb1f3027fa4093979e0e4d1912();
   }

   private static native IndexOutOfBoundsException a(IndexOutOfBoundsException var0);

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

   private static native void _8d57b7eb1f3027fa4093979e0e4d1912();
}
