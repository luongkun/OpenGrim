package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class uh extends xC {
   private final AQ b;
   private final AQ J;
   private final AQ u;
   private final AQ o;
   private final bZ c;
   private final ri A;
   private final ri f;
   private final bZ I;
   private final ri N;
   private final ri O;
   private final ri r;
   private final ri l;
   private final bZ G;
   private final ri h;
   private final ri U;
   private km q;
   private CuF j;
   private double a;
   private boolean d;
   private boolean V;
   private boolean z;
   private static long g;
   private static long[] k;
   private static ConcurrentMap n;
   private static Map p;
   private static Object[] s;
   private static String[] v;

   public uh() {
      long var1 = g ^ 20045913134758L;
      super(eu.B(157, false, zO.z));
      this.b = (AQ)b<"b">(new AQ(this, "RMB Tweak"), true, 2916418767935594631L, var1);
      this.J = (AQ)b<"b">(new AQ(this, "LMB Tweak With Item"), true, 2916418767935594631L, var1);
      this.u = (AQ)b<"b">(new AQ(this, "LMB Tweak Without Item"), true, 2916418767935594631L, var1);
      this.o = (AQ)b<"b">(new AQ(this, "Wheel Tweak"), true, 2916418767935594631L, var1);
      this.c = new bZ(this, "Wheel Search Order");
      bZ var10003 = this.c;
      this.A = new ri(var10003, "First To Last");
      var10003 = this.c;
      this.f = b<"b">(new ri(var10003, "Last To First"), 2916968806584345464L, var1);
      this.I = new bZ(this, "Wheel Scroll Direction");
      var10003 = this.I;
      this.N = b<"b">(new ri(var10003, "Normal"), 2916968806584345464L, var1);
      var10003 = this.I;
      this.O = new ri(var10003, "Inverted");
      var10003 = this.I;
      this.r = new ri(var10003, "Position Aware");
      var10003 = this.I;
      this.l = new ri(var10003, "Position Aware Inverted");
      this.G = new bZ(this, "Scroll Item Scaling");
      var10003 = this.G;
      this.h = b<"b">(new ri(var10003, "Proportional"), 2916968806584345464L, var1);
      var10003 = this.G;
      this.U = new ri(var10003, "Always One");
   }

   @Override
   public native void W();

   public native void D(km var1, double var2, double var4, int var6);

   public native void l(km var1, double var2, double var4, int var6);

   public native void I(km var1, double var2, double var4, int var6);

   public native boolean p(km var1, double var2, double var4, double var6);

   private native void M(Object[] var1);

   private native void r(Object[] var1);

   private native void P(Object[] var1);

   private native void O(Object[] var1);

   private native void c(Object[] var1);

   private native boolean Y(Object[] var1);

   private native boolean O(Object[] var1);

   private native void o(Object[] var1);

   private native void z(Object[] var1);

   private native CuF d(Object[] var1);

   private native void e(Object[] var1);

   private native void U(Object[] var1);

   private native boolean L(Object[] var1);

   private native boolean k(Object[] var1);

   private native boolean i(Object[] var1);

   private native CuF J(Object[] var1);

   private native List G(Object[] var1);

   private native boolean c(Object[] var1);

   private native double X(Object[] var1);

   private native boolean t(Object[] var1);

   private native boolean b(Object[] var1);

   static {
      Loader.initClass(uh.class);
      _55ce0ccb096499feb72a0f82e999bea4();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _55ce0ccb096499feb72a0f82e999bea4();
}
