package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class bp {
   static int W;
   static int z;
   static int N;
   static int L;
   static int a;
   private static List<String> Q;
   private static int e;
   private final Du y;
   private final Supplier<@Nullable DE> l;
   private final Runnable g;
   final LA C;
   final LA j;
   final L2<@Nullable mt> d;
   final LA Y;
   final L2<@Nullable od> O;
   final HO i;
   final LA r;
   final LM<FV> M;
   final Lu u;
   final Lu K;
   final iG H;
   final iG w;
   final LM<lU> b;
   final LM<lU> R;
   private final CN8<CPO> T;
   final P5 p;
   private final bF m;
   private final bF G;
   private final bF U;
   private final bF v;
   private final AQ o;
   private final AQ q;
   private final bF k;
   private final AQ h;
   private final bN P;
   private final bF f;
   private final AQ I;
   private final AQ c;
   private final List<Ay> t;
   private @Nullable CF0 B;
   private CF0 E;
   private @Nullable PP Z;
   private @Nullable tF x;
   private @Nullable String D;
   private static long n;
   private static String[] s;
   private static ConcurrentMap A;
   private static Map F;
   private static long[] J;
   private static ConcurrentMap S;
   private static Map V;
   private static long[] X;
   private static ConcurrentMap ab;
   private static Map bb;
   private static Object[] cb;
   private static String[] db;

   public bp(Uj var1, Du var2, Supplier<@Nullable DE> var3, Runnable var4) {
      long var5 = n ^ 40403281694497L;
      long var7 = var5 ^ 139858708014089L;
      int var9 = (int)((var5 ^ 36608021485482L) >>> 32);
      int var10 = (int)((var5 ^ 36608021485482L) << 32 >>> 32);
      super();
      String var10001 = a<"b">(8184, 9156894728854838636L ^ var5);
      int var10002 = b<"f">(4452, 5558862289216546616L ^ var5);
      Object[] var10006 = new Object[]{null, null, a<"b">(22819, 4641570054422289327L ^ var5), var7};
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.m = d<"ü">(
         K(var10006),
         d<"Û">(0L, c<"v">(26740, 3052051063203874129L ^ var5), false, a<"b">(25431, 8498785681624129999L ^ var5), 4477350812469554123L, var5),
         4477697730648160744L,
         var5
      );
      var10001 = a<"b">(13804, 8317149287896168313L ^ var5);
      var10002 = b<"f">(4452, 5558862289216546616L ^ var5);
      var10006 = new Object[]{null, null, a<"b">(23270, 8446287143178033275L ^ var5), var7};
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.G = d<"ü">(
         K(var10006),
         d<"Û">(0L, c<"v">(26740, 3052051063203874129L ^ var5), true, a<"b">(30872, 4136195173961103883L ^ var5), 4477350812469554123L, var5),
         4477697730648160744L,
         var5
      );
      var10001 = a<"b">(10278, 2003398839386516153L ^ var5);
      var10002 = b<"f">(15824, 3529621374010297298L ^ var5);
      var10006 = new Object[]{null, null, a<"b">(708, 2821121834304208970L ^ var5), var7};
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.U = d<"ü">(
         K(var10006),
         d<"Û">(1L, c<"v">(6021, 4608347893660924577L ^ var5), true, a<"b">(5109, 459220061764784506L ^ var5), 4477350812469554123L, var5),
         4477697730648160744L,
         var5
      );
      var10001 = a<"b">(4898, 4493432054453899707L ^ var5);
      var10002 = b<"f">(29968, 1496877474925331268L ^ var5);
      var10006 = new Object[]{null, null, a<"b">(23980, 7011121882397990717L ^ var5), var7};
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.v = K(var10006);
      int[] var10003 = new int[b<"f">(4652, 8118701721270625381L ^ var5)];
      var10003[0] = b<"f">(4203, 8468296975527945780L ^ var5);
      var10003[1] = b<"f">(6240, 7867198358576049684L ^ var5);
      var10003[2] = b<"f">(7425, 2445649432160742234L ^ var5);
      var10003[3] = b<"f">(11029, 660630897309130093L ^ var5);
      var10003[4] = b<"f">(20249, 9143948383591266564L ^ var5);
      var10003[5] = b<"f">(3745, 7243118945069807815L ^ var5);
      var10003[b<"f">(15824, 3529621374010297298L ^ var5)] = b<"f">(7425, 2445649432160742234L ^ var5);
      var10003[b<"f">(2556, 4429251686469910516L ^ var5)] = b<"f">(11907, 3374226620014172415L ^ var5);
      this.o = new AQ(d<"Û">(var10003, 4485531587032592625L, var5));
      var10003 = new int[b<"f">(4878, 6200235972005373186L ^ var5)];
      var10003[0] = b<"f">(3644, 6286127850196678742L ^ var5);
      var10003[1] = b<"f">(22017, 6583267048108023890L ^ var5);
      var10003[2] = b<"f">(7425, 2445649432160742234L ^ var5);
      var10003[3] = b<"f">(6240, 7867198358576049684L ^ var5);
      var10003[4] = b<"f">(19899, 9024129726524193781L ^ var5);
      var10003[5] = b<"f">(15714, 7292656963091336057L ^ var5);
      var10003[b<"f">(15824, 3529621374010297298L ^ var5)] = b<"f">(29989, 3067822373218730824L ^ var5);
      var10003[b<"f">(2556, 4429251686469910516L ^ var5)] = b<"f">(4203, 8468296975527945780L ^ var5);
      var10003[b<"f">(4652, 8118701721270625381L ^ var5)] = b<"f">(20249, 9143948383591266564L ^ var5);
      var10003[b<"f">(9943, 1581835979815555280L ^ var5)] = b<"f">(11907, 3374226620014172415L ^ var5);
      var10003[b<"f">(5349, 2924640386414224023L ^ var5)] = b<"f">(15714, 7292656963091336057L ^ var5);
      this.q = new AQ(d<"Û">(var10003, 4485531587032592625L, var5));
      var10001 = a<"b">(32539, 4086708904878341520L ^ var5);
      var10002 = b<"f">(14992, 3708191984755641484L ^ var5);
      var10006 = new Object[]{null, null, a<"b">(23980, 7011121882397990717L ^ var5), var7};
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.k = K(var10006);
      var10003 = new int[b<"f">(4878, 6200235972005373186L ^ var5)];
      var10003[0] = b<"f">(3644, 6286127850196678742L ^ var5);
      var10003[1] = b<"f">(22017, 6583267048108023890L ^ var5);
      var10003[2] = b<"f">(7425, 2445649432160742234L ^ var5);
      var10003[3] = b<"f">(6240, 7867198358576049684L ^ var5);
      var10003[4] = b<"f">(19899, 9024129726524193781L ^ var5);
      var10003[5] = b<"f">(15714, 7292656963091336057L ^ var5);
      var10003[b<"f">(15824, 3529621374010297298L ^ var5)] = b<"f">(29989, 3067822373218730824L ^ var5);
      var10003[b<"f">(2556, 4429251686469910516L ^ var5)] = b<"f">(4203, 8468296975527945780L ^ var5);
      var10003[b<"f">(4652, 8118701721270625381L ^ var5)] = b<"f">(20249, 9143948383591266564L ^ var5);
      var10003[b<"f">(9943, 1581835979815555280L ^ var5)] = b<"f">(11907, 3374226620014172415L ^ var5);
      var10003[b<"f">(5349, 2924640386414224023L ^ var5)] = b<"f">(15714, 7292656963091336057L ^ var5);
      this.h = new AQ(d<"Û">(var10003, 4485531587032592625L, var5));
      var10003 = new int[b<"f">(9943, 1581835979815555280L ^ var5)];
      var10003[0] = b<"f">(20959, 5105820318939801527L ^ var5);
      var10003[1] = b<"f">(20249, 9143948383591266564L ^ var5);
      var10003[2] = b<"f">(3625, 2761723039894321235L ^ var5);
      var10003[3] = b<"f">(11907, 3374226620014172415L ^ var5);
      var10003[4] = b<"f">(29989, 3067822373218730824L ^ var5);
      var10003[5] = b<"f">(24306, 971348128198584557L ^ var5);
      var10003[b<"f">(15824, 3529621374010297298L ^ var5)] = b<"f">(15714, 7292656963091336057L ^ var5);
      var10003[b<"f">(2556, 4429251686469910516L ^ var5)] = b<"f">(10194, 358347223145910660L ^ var5);
      var10003[b<"f">(4652, 8118701721270625381L ^ var5)] = b<"f">(11029, 660630897309130093L ^ var5);
      this.P = d<"ü">(
         d<"ü">(
            d<"ü">(d<"ü">(new bN(d<"Û">(var10003, 4485531587032592625L, var5)), 1.0, 4477447495700382926L, var5), 0.0, 4477220972088520315L, var5),
            365.0,
            4484646772557927750L,
            var5
         ),
         a<"b">(23632, 6636993527302053579L ^ var5),
         4478616621478538687L,
         var5
      );
      var10001 = a<"b">(10154, 1966766891713701155L ^ var5);
      var10006 = new Object[]{null, null, a<"b">(9257, 8021131377811072676L ^ var5), var7};
      var10006[1] = 3;
      var10006[0] = var10001;
      this.f = K(var10006);
      var10003 = new int[b<"f">(4652, 8118701721270625381L ^ var5)];
      var10003[0] = b<"f">(18991, 7091982650168147071L ^ var5);
      var10003[1] = b<"f">(11029, 660630897309130093L ^ var5);
      var10003[2] = b<"f">(29989, 3067822373218730824L ^ var5);
      var10003[3] = b<"f">(24306, 971348128198584557L ^ var5);
      var10003[4] = b<"f">(15714, 7292656963091336057L ^ var5);
      var10003[5] = b<"f">(20249, 9143948383591266564L ^ var5);
      var10003[b<"f">(15824, 3529621374010297298L ^ var5)] = b<"f">(11907, 3374226620014172415L ^ var5);
      var10003[b<"f">(2556, 4429251686469910516L ^ var5)] = b<"f">(11029, 660630897309130093L ^ var5);
      this.I = new AQ(d<"Û">(var10003, 4485531587032592625L, var5));
      var10003 = new int[b<"f">(9943, 1581835979815555280L ^ var5)];
      var10003[0] = b<"f">(20403, 5116943446294624755L ^ var5);
      var10003[1] = b<"f">(6240, 7867198358576049684L ^ var5);
      var10003[2] = b<"f">(19899, 9024129726524193781L ^ var5);
      var10003[3] = b<"f">(26999, 7594321991883087644L ^ var5);
      var10003[4] = b<"f">(3745, 7243118945069807815L ^ var5);
      var10003[5] = b<"f">(27412, 5426724067912703339L ^ var5);
      var10003[b<"f">(15824, 3529621374010297298L ^ var5)] = b<"f">(27412, 5426724067912703339L ^ var5);
      var10003[b<"f">(2556, 4429251686469910516L ^ var5)] = b<"f">(15714, 7292656963091336057L ^ var5);
      var10003[b<"f">(4652, 8118701721270625381L ^ var5)] = b<"f">(7425, 2445649432160742234L ^ var5);
      this.c = new AQ(d<"Û">(var10003, 4485531587032592625L, var5));
      this.t = new ArrayList<>();
      this.E = new CF0();
      this.y = var2;
      this.l = var3;
      this.g = var4;
      this.C = d<"ü">(var1, b<"f">(11642, 4198539081055869743L ^ var5), 4476711083341877203L, var5);
      this.j = d<"ü">(var1, b<"f">(4652, 8118701721270625381L ^ var5), 4476711083341877203L, var5);
      this.d = d<"ü">(var1, null, 4483634783142409736L, var5);
      this.Y = d<"ü">(var1, b<"f">(19229, 5385742306190196076L ^ var5), 4476711083341877203L, var5);
      int var10000 = d<"Û">(4485007161687396201L, var5);
      this.O = d<"ü">(var1, null, 4483634783142409736L, var5);
      this.i = d<"ü">(var1, false, 4478527475856588345L, var5);
      int var11 = var10000;

      try {
         this.r = d<"ü">(var1, b<"f">(4837, 2381798670006953143L ^ var5), 4476711083341877203L, var5);
         this.M = d<"ü">(var1, b<"f">(14841, 6179636895554932622L ^ var5), 4483344973225746918L, var5);
         this.u = d<"ü">(var1, 0, 4478685793670583236L, var5);
         this.K = d<"ü">(var1, 0, 4478685793670583236L, var5);
         Object[] var10005 = new Object[]{null, var10, var1};
         var10005[0] = var9;
         this.H = b(var10005);
         var10005 = new Object[]{null, var10, var1};
         var10005[0] = var9;
         this.w = b(var10005);
         this.b = d<"ü">(var1, b<"f">(19229, 5385742306190196076L ^ var5), 4483344973225746918L, var5);
         this.R = d<"ü">(var1, b<"f">(19229, 5385742306190196076L ^ var5), 4483344973225746918L, var5);
         this.T = new CN8<>(var1);
         this.p = new P5(var1);
         this.H.l(Q, List.of(this.m, this.G, this.U));
         if (d<"Û">(4476820953431324714L, var5)) {
            d<"Û">(++var11, 4485471662408676181L, var5);
         }
      } catch (NumberFormatException var12) {
         throw d<"Û">(var12, 4477843928288482720L, var5);
      }
   }

   native void R(Object @Nullable [] var1);

   void G(Object[] var1) {
      this.H.Y();
      this.w.Y();
   }

   native LM O(Object[] var1);

   native void L(Object[] var1);

   native void c(Object[] var1);

   native void x(Object[] var1);

   native void Y(Object[] var1);

   native void z(Object[] var1);

   native void n(Object[] var1);

   native void E(Object[] var1);

   native void O(Object[] var1);

   native void H(Object[] var1);

   native void V(Object[] var1);

   native void f(Object[] var1);

   native void j(Object[] var1);

   native void S(Object[] var1);

   native void w(Object[] var1);

   native void Z(Object[] var1);

   native void B(Object[] var1);

   native void T(Object[] var1);

   native void Q(Object[] var1);

   private native void t(Object[] var1);

   private native boolean J(Object[] var1);

   private native boolean Y(Object[] var1);

   private native boolean R(Object[] var1);

   private native boolean N(Object[] var1);

   private native void M(Object @Nullable [] var1);

   private native void J(Object @Nullable [] var1);

   private native void s(Object[] var1);

   private native void a(Object[] var1);

   private native void K(Object[] var1);

   private native void p(Object[] var1);

   private native void g(Object[] var1);

   private native boolean j(Object[] var1);

   private static native int x(Object[] var0);

   private static native Ii R(Object[] var0);

   private static native bF K(Object[] var0);

   private static native iG b(Object[] var0);

   private static native void h(Object[] var0);

   static {
      Loader.initClass(bp.class);
      _95db968cea6c24077fcc6d1eca4f97e2();
   }

   private static native NumberFormatException a(NumberFormatException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native long c(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _95db968cea6c24077fcc6d1eca4f97e2();
}
