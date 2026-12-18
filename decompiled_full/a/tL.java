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
import java.util.function.Predicate;
import native.Loader;

public class tL {
   private boolean j;
   private boolean p;
   private boolean U;
   private boolean c;
   private boolean i;
   private boolean E;
   private boolean F;
   private boolean y;
   private boolean w;
   private boolean k;
   private int z;
   private int q;
   private double Z;
   private Ow s;
   private double o;
   private double G;
   private int Q;
   private double O;
   private int V;
   private dG D;
   private B3 v;
   private iX C;
   private nF a;
   private Predicate<Pg> W;
   private static long b;
   private static long[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   private tL(long var1) {
      var1 = b ^ var1;
      super();
      this.j = (boolean)a<"e">(5256, 2244111721263038308L ^ var1);
      this.p = (boolean)a<"e">(5256, 2244111721263038308L ^ var1);
      this.U = (boolean)a<"e">(12153, 2393311437024609430L ^ var1);
      this.c = (boolean)a<"e">(5256, 2244111721263038308L ^ var1);
      this.i = (boolean)a<"e">(5256, 2244111721263038308L ^ var1);
      this.E = (boolean)a<"e">(5256, 2244111721263038308L ^ var1);
      this.F = (boolean)a<"e">(5256, 2244111721263038308L ^ var1);
      this.y = (boolean)a<"e">(12153, 2393311437024609430L ^ var1);
      this.w = (boolean)a<"e">(12153, 2393311437024609430L ^ var1);
      this.k = (boolean)a<"e">(12153, 2393311437024609430L ^ var1);
      this.z = a<"e">(2428, 5709642010665345682L ^ var1);
      this.q = a<"e">(12153, 2393311437024609430L ^ var1);
      this.Z = 20.0;
      this.s = Ow.B;
      this.o = 200.0;
      this.G = 0.0;
      this.Q = a<"e">(8070, 4967576846466544747L ^ var1);
      this.O = 60.0;
      this.V = a<"e">(12153, 2393311437024609430L ^ var1);
      this.D = tL::lambda$new$0;
      this.v = tL::lambda$new$1;
      this.C = tL::lambda$new$2;
      this.a = tL::lambda$new$3;
      this.W = tL::lambda$new$4;
   }

   private tL(jn var1, long var2) {
      var2 = b ^ var2;
      super();
      this.j = (boolean)a<"e">(5256, 2244199321206128202L ^ var2);
      this.p = (boolean)a<"e">(5256, 2244199321206128202L ^ var2);
      this.U = (boolean)a<"e">(12153, 2393259467895391672L ^ var2);
      this.c = (boolean)a<"e">(5256, 2244199321206128202L ^ var2);
      this.i = (boolean)a<"e">(5256, 2244199321206128202L ^ var2);
      this.E = (boolean)a<"e">(5256, 2244199321206128202L ^ var2);
      this.F = (boolean)a<"e">(5256, 2244199321206128202L ^ var2);
      this.y = (boolean)a<"e">(12153, 2393259467895391672L ^ var2);
      this.w = (boolean)a<"e">(12153, 2393259467895391672L ^ var2);
      this.k = (boolean)a<"e">(12153, 2393259467895391672L ^ var2);
      this.z = a<"e">(2428, 5709695663657149372L ^ var2);
      this.q = a<"e">(12153, 2393259467895391672L ^ var2);
      this.Z = 20.0;
      this.s = Ow.B;
      this.o = 200.0;
      this.G = 0.0;
      this.Q = a<"e">(8070, 4967523228354508101L ^ var2);
      this.O = 60.0;
      this.V = a<"e">(12153, 2393259467895391672L ^ var2);
      this.D = tL::lambda$new$0;
      this.v = tL::lambda$new$1;
      this.C = tL::lambda$new$2;
      this.a = tL::lambda$new$3;
      this.W = tL::lambda$new$4;
      this.j = var1.O;
      this.p = var1.f;
      this.U = var1.s;
      this.c = var1.U;
      this.i = var1.V;
      this.E = var1.F;
      this.F = var1.D;
      this.y = var1.K;
      this.w = var1.B;
      this.k = var1.x;
      this.z = var1.I;
      this.q = var1.h;
      this.Z = var1.G;
      this.s = var1.X;
      this.o = var1.p;
      this.G = var1.v;
      this.Q = var1.e;
      this.O = var1.w;
      this.V = var1.N;
      this.D = var1.q;
      this.v = var1.A;
      this.C = var1.m;
      this.a = var1.n;
      this.W = var1.Q;
   }

   public native tL o(boolean var1);

   public native tL d(boolean var1);

   public native tL U(boolean var1);

   public native tL f(boolean var1);

   public native tL g(boolean var1);

   public native tL i(boolean var1);

   public native tL x(boolean var1);

   public native tL C(boolean var1);

   public native tL q(boolean var1);

   public native tL c(boolean var1);

   public native tL H(int var1);

   public native tL f(int var1);

   public native tL E(double var1);

   public native tL I(Ow var1);

   public native tL B(double var1);

   public native tL L(double var1);

   public native tL q(int var1);

   public native tL o(int var1);

   public native tL w(double var1);

   public native tL n(dG var1);

   public native tL a(B3 var1);

   public native tL B(iX var1);

   public native tL S(nF var1);

   public native jn G();

   public native tL A(Predicate<Pg> var1);

   private static native boolean lambda$new$4(Pg var0);

   private static native boolean lambda$new$3(int var0, int var1, int var2);

   private static native boolean lambda$new$2(int var0, int var1, int var2);

   private static native boolean lambda$new$1(int var0, int var1, int var2, i9 var3);

   private static native boolean lambda$new$0(int var0, int var1, int var2, i9 var3);

   static {
      Loader.initClass(tL.class);
      _66c6f1d0e3f126b1f9963b2d17d074bb();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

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

   private static native void _66c6f1d0e3f126b1f9963b2d17d074bb();
}
