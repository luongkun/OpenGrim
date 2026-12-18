package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class Q0 {
   private final List<R2> J;
   private final Map<Object, R2> G;
   private final KX m;
   private R2 Y;
   private zD I;
   private lo k;
   private Priority h;
   private long A;
   private long E;
   private long U;
   private volatile boolean b;
   private static int[] B;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map i;
   private static Object[] j;
   private static String[] l;

   public Q0() {
      long var1 = a ^ 91390048964136L;
      super();
      this.J = new ArrayList<>();
      this.G = new IdentityHashMap<>();
      this.m = new KX();
      this.A = b<"d">(17207, 3295425508101487332L ^ var1);
      c<"u">(this, -4814210866487785538L, var1);
   }

   public native NG G(CP0 var1);

   public native boolean Y(Object var1);

   public native boolean q(Object var1);

   public native boolean A();

   public native boolean K();

   public native void l(Object var1);

   public native boolean r(Object var1, int var2, int var3, tW var4, Priority var5);

   public native boolean S(Object var1, KR var2, CuF var3, Priority var4);

   public native boolean u(Object var1, Priority var2);

   private native boolean E(Object[] var1);

   @EventHandler(priority = Priority.LOWEST)
   public native void B(Y5 var1);

   @EventHandler
   public native void Q(Yr var1);

   @EventHandler
   public native void q(Ya var1);

   private native void C(Object[] var1);

   public native void m(mZ var1);

   public native void o(mZ var1);

   private native boolean R(Object[] var1);

   private native void b(Object[] var1);

   private native tY K(Object[] var1);

   private native List b(Object[] var1);

   private native void n(Object[] var1);

   private native void F(Object[] var1);

   private native R2 c(Object[] var1);

   private native boolean p(short var1, char var2, int var3, R2 var4);

   private native boolean s(Object[] var1);

   private native void t(Object[] var1);

   private native boolean A(Object[] var1);

   private native QB y(Object[] var1);

   private native void H(Object[] var1);

   private native void V(Object[] var1);

   private native boolean K(Object[] var1);

   private native void W(Object[] var1);

   private native void M(Object[] var1);

   private native void X(Object[] var1);

   private native void p(Object[] var1);

   private native void Z(Object[] var1);

   private native void L(Object[] var1);

   private native boolean C(Object[] var1);

   private native boolean J(Object[] var1);

   private native void s(Object[] var1);

   private native boolean N(Object[] var1);

   public static void D(int[] var0) {
      B = var0;
   }

   public static int[] g() {
      return B;
   }

   static {
      Loader.initClass(Q0.class);
      _c70a2b777bd97b2beb8ffbc5824de84b();
   }

   private static native RuntimeException a(RuntimeException var0);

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

   private static native void _c70a2b777bd97b2beb8ffbc5824de84b();
}
