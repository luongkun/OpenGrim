package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class kQ {
   private static long Z;
   private static int Y;
   private static int B;
   private static int b;
   private static double C;
   private static int h;
   private static int N;
   private static int c;
   private static int T;
   private static int s;
   private static int r;
   private static double W;
   private final wH S;
   private final iM v;
   private final p6 w;
   private C0U A;
   private jn L;
   private MK P;
   private boolean l;
   private boolean f;
   private bx M = bx.U;
   private static double K;
   private Em q;
   private NX y = NX.z;
   private int G;
   private double H = Double.MAX_VALUE;
   private int m;
   private @Nullable wX p;
   private int o;
   private int X;
   private static int u;
   private static long a;
   private static long[] d;
   private static ConcurrentMap e;
   private static Map g;
   private static long[] i;
   private static ConcurrentMap j;
   private static Map k;
   private static Object[] n;
   private static String[] t;

   public kQ(wH var1, iM var2, p6 var3) {
      this.S = Objects.requireNonNull(var1, null);
      this.v = Objects.requireNonNull(var2, null);
      this.w = Objects.requireNonNull(var3, null);
   }

   public native void c(C0U var1, jn var2);

   public native void L();

   public native boolean y();

   public native bx W();

   public native @Nullable C0U Y();

   public native @Nullable MK h();

   public native va d(wd var1);

   private native va A(Object[] var1);

   private native va w(Object[] var1);

   private native boolean M(Object[] var1);

   private native va j(Object[] var1);

   private static native va q(Object[] var0);

   private native wX X(Object[] var1);

   private native void q(Object[] var1);

   private native NX Q(Object[] var1);

   private native void C(Object[] var1);

   private native void r(Object[] var1);

   private native @Nullable kj p(Object[] var1);

   private native void Q(Object[] var1);

   private native void b(Object[] var1);

   private native void s(Object[] var1);

   private native void l(Object[] var1);

   private native void w(Object[] var1);

   private native void o(Object[] var1);

   public static void B(int var0) {
      u = var0;
   }

   public static int U() {
      return u;
   }

   public static int v() {
      int var0 = U();
      return var0 == 0 ? 68 : 0;
   }

   static {
      Loader.initClass(kQ.class);
      _c6814af5eb45c02a3f1531aced047629();
   }

   private static native Pl a(Pl var0);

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

   private static native void _c6814af5eb45c02a3f1531aced047629();
}
