package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class PA {
   static int e;
   static int L;
   static int r;
   private static yR l;
   private static List<String> C;
   private static int I;
   private final Uj y;
   private final Du j;
   private final MO u;
   public final HO N;
   final HO M;
   final HO z;
   final Lu R;
   final Lu U;
   final HO x;
   final LM<Cw> D;
   final LM<HC> d;
   private final CN8<Cw> n;
   private final CN8<DE> X;
   private final CN8<Void> i;
   final HO P;
   final L2<od> G;
   final L2<od> v;
   final iG Z;
   private final bF a;
   final MM A;
   final bp q;
   private final Map<CF0, Cw> o;
   private final Map<yR, Bt> Q;
   private final List<Cw> K;
   private final List<HC> S;
   private final List<DE> E;
   private final List<yR> B;
   private @Nullable DE s;
   private @Nullable List<CF0> w;
   private int h;
   private int Y;
   private static long b;
   private static String[] c;
   private static ConcurrentMap f;
   private static Map g;
   private static long[] k;
   private static ConcurrentMap m;
   private static Map p;
   private static long t;
   private static Object[] F;
   private static String[] H;

   public PA(Uj var1, Du var2, MO var3) {
      long var4 = b ^ 140441713025770L;
      long var6 = var4 ^ 75648832141309L;
      long var8 = (var4 ^ 113994820872928L) >>> 32;
      int var10 = (int)((var4 ^ 113994820872928L) << 32 >>> 32);
      super();
      this.a = (bF)c<"Ã">(
         c<"Ã">(
            new bF(
               c<"ó">(
                  new int[]{
                     b<"g">(25610, 8109434374647106830L ^ var4),
                     b<"g">(22220, 5020846160312008670L ^ var4),
                     b<"g">(28274, 2915554654787553125L ^ var4),
                     b<"g">(10074, 606057801750056569L ^ var4)
                  },
                  -5708201386010147314L,
                  var4
               )
            ),
            b<"g">(31385, 2228621866660844447L ^ var4),
            -5707391050252976549L,
            var4
         ),
         "",
         -5706180096360370510L,
         var4
      );
      this.o = new IdentityHashMap<>();
      this.Q = new HashMap<>();
      this.K = new ArrayList<>();
      this.S = new ArrayList<>();
      this.E = new ArrayList<>();
      this.B = new ArrayList<>();
      this.y = var1;
      this.j = var2;
      this.u = var3;
      c<"Ã">(this.a, a<"m">(17244, 1578700249221866802L ^ var4), -5707695249828336688L, var4);
      this.N = c<"Ã">(var1, false, -5707241187954580903L, var4);
      this.M = c<"Ã">(var1, false, -5707241187954580903L, var4);
      this.z = c<"Ã">(var1, false, -5707241187954580903L, var4);
      this.R = c<"Ã">(var1, 0, -5707847898282569003L, var4);
      this.U = c<"Ã">(var1, 0, -5707847898282569003L, var4);
      this.x = c<"Ã">(var1, false, -5707241187954580903L, var4);
      this.D = c<"Ã">(var1, b<"g">(13289, 1059304522348108534L ^ var4), -5706504720234903266L, var4);
      this.d = c<"Ã">(var1, b<"g">(2693, 211045243440243636L ^ var4), -5706504720234903266L, var4);
      this.n = new CN8<>(var1);
      this.X = new CN8<>(var1);
      this.i = new CN8<>(var1);
      this.P = c<"Ã">(var1, false, -5707241187954580903L, var4);
      this.G = c<"Ã">(var1, c<"ó">(45.0F, 212.0F, 168.0F, -5707531967286241684L, var4), -5706950959748071010L, var4);
      this.v = c<"Ã">(var1, c<"ó">(232.0F, 148.0F, 58.0F, -5707531967286241684L, var4), -5706950959748071010L, var4);
      this.Z = new iG(var1);
      c<"Ã">(this.Z.C, true, -5707046173610094270L, var4);
      c<"Ã">(this.Z.Y, true, -5707046173610094270L, var4);
      this.A = new MM(var1, var2, this::g);
      this.q = new bp(var1, var2, this::S, this::g);
   }

   public void n() {
      long var1 = b ^ 80175812970805L;
      long var3 = var1 ^ 60157638835274L;
      long var5 = var1 ^ 110793601491375L;
      this.R(new Object[]{var3});
      this.X(new Object[]{var5});
      c<"Ã">(this.A, new Object[0], 1948601086905351928L, var1);
      c<"Ã">(this.q, new Object[0], 1947839088346602350L, var1);
      this.Z.Y();
   }

   public native void B(@Nullable CF0 var1);

   public native void N();

   native LM H(Object[] var1);

   native LM u(Object[] var1);

   native LM x(Object[] var1);

   native void q(Object[] var1);

   native void z(Object[] var1);

   native void v(Object[] var1);

   native void b(Object[] var1);

   native void S(Object[] var1);

   native void G(Object[] var1);

   native void y(Object[] var1);

   native void E(Object[] var1);

   native void U(Object[] var1);

   native void K(Object[] var1);

   native void t(Object[] var1);

   native void W(Object[] var1);

   native void L(Object[] var1);

   native void Y(Object[] var1);

   native void r(Object[] var1);

   native void O(Object[] var1);

   native void I(Object[] var1);

   native void s(Object[] var1);

   native void m(Object[] var1);

   private native void Z(Object[] var1);

   private native void g(long var1);

   private native @Nullable DE S(long var1, int var3);

   private native void R(Object[] var1);

   private native boolean C(Object[] var1);

   private static native yR J(Object[] var0);

   private native void X(Object[] var1);

   private native void D(Object[] var1);

   private native void p(Object[] var1);

   private static native boolean k(Object[] var0);

   private static native void c(Object[] var0);

   static {
      Loader.initClass(PA.class);
      _8b859a87495502e1d3e7e771bf549f6a();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _8b859a87495502e1d3e7e771bf549f6a();
}
