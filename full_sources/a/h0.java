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
import native.Loader;

public class h0 extends xC implements CEW {
   private final bZ X;
   private final ri A;
   private final ri D;
   private final ri h;
   private final ri E;
   private final ri V;
   private final bJ R;
   private final AQ c;
   private final AQ n;
   private final AQ j;
   private final bN F;
   private final AI G;
   private final AQ b;
   private final AQ k;
   private final AQ Z;
   private final bN O;
   private final AI f;
   private final AQ r;
   private final AQ J;
   private final AQ M;
   private final bN u;
   private final AI L;
   private final AQ q;
   private final AQ z;
   private final AQ N;
   private final bN o;
   private final AI I;
   private final AQ S;
   private final AQ l;
   private final AQ U;
   private final bN d;
   private final AI v;
   private final vY[] a;
   private final aZ p;
   private final X s;
   private nI w;
   private int g;
   private static long ab;
   private static String[] cb;
   private static ConcurrentMap db;
   private static Map fb;
   private static long[] gb;
   private static ConcurrentMap hb;
   private static Map ib;
   private static Object[] kb;
   private static String[] lb;

   public h0() {
      long var1 = ab ^ 73699936221100L;
      super(eu.B(135, false, zO.c));
      this.X = new bZ(
         this,
         c<"P">(
            new int[]{
               77,
               111,
               100,
               101
            },
            3559485904980161846L,
            var1
         )
      );
      int var10000 = c<"P">(3558939434300685516L, var1);
      bZ var10004 = this.X;
      this.A = new ri(var10004, "Vanilla");
      var10004 = this.X;
      this.D = new ri(var10004, "Custom");
      int var3 = var10000;

      try {
         bZ var10003 = this.X;
         this.h = new ri(var10003, "Packet");
         var10003 = this.X;
         this.E = c<"s">(new ri(var10003, "Web Lag"), 3564659291460199634L, var1);
         this.V = new ri(
            this.X,
            c<"P">(
               new int[]{
                  76,
                  101,
                  103,
                  105,
                  116
               },
               3559485904980161846L,
               var1
            )
         );
         this.R = c<"s">(
            c<"s">(
               c<"s">(
                  c<"s">(c<"s">(new bJ(this, "Lag Delay"), 5.0, 3565822823037678001L, var1), 0.0, 3564952433559172777L, var1),
                  2000.0,
                  3566439486597217183L,
                  var1
               ),
               100.0,
               150.0,
               3566060935153415934L,
               var1
            ),
            " ms",
            3565711690663066748L,
            var1
         );
         this.c = (AQ)c<"s">(new AQ("Send Packet 1"), true, 3565340002694423393L, var1);
         this.n = (AQ)c<"s">(new AQ("Ground 1"), true, 3565340002694423393L, var1);
         this.j = (AQ)c<"s">(new AQ("Full 1"), true, 3565340002694423393L, var1);
         this.F = c<"s">(
            c<"s">(
               c<"s">(
                  c<"s">(c<"s">(new bN("Offset 1"), 0.01, 3566591812757283984L, var1), -1.0, 3566742674470123884L, var1),
                  1.0,
                  3566324726464071754L,
                  var1
               ),
               0.0,
               3564766558167809542L,
               var1
            ),
            " blocks",
            3565397658646693404L,
            var1
         );
         this.G = c<"s">(new AI(this, "Packet 1"), new AY[]{this.c, this.n, this.j, this.F}, 3558373476209594139L, var1);
         this.b = (AQ)c<"s">(new AQ("Send Packet 2"), true, 3565340002694423393L, var1);
         this.k = (AQ)c<"s">(new AQ("Ground 2"), false, 3565340002694423393L, var1);
         this.Z = (AQ)c<"s">(new AQ("Full 2"), true, 3565340002694423393L, var1);
         this.O = c<"s">(
            c<"s">(
               c<"s">(
                  c<"s">(c<"s">(new bN("Offset 2"), 0.01, 3566591812757283984L, var1), -1.0, 3566742674470123884L, var1),
                  1.0,
                  3566324726464071754L,
                  var1
               ),
               0.0625,
               3564766558167809542L,
               var1
            ),
            " blocks",
            3565397658646693404L,
            var1
         );
         this.f = c<"s">(new AI(this, "Packet 2"), new AY[]{this.b, this.k, this.Z, this.O}, 3558373476209594139L, var1);
         this.r = (AQ)c<"s">(new AQ("Send Packet 3"), true, 3565340002694423393L, var1);
         this.J = (AQ)c<"s">(new AQ("Ground 3"), false, 3565340002694423393L, var1);
         this.M = (AQ)c<"s">(new AQ("Full 3"), false, 3565340002694423393L, var1);
         this.u = c<"s">(
            c<"s">(
               c<"s">(
                  c<"s">(c<"s">(new bN("Offset 3"), 0.01, 3566591812757283984L, var1), -1.0, 3566742674470123884L, var1),
                  1.0,
                  3566324726464071754L,
                  var1
               ),
               0.04535,
               3564766558167809542L,
               var1
            ),
            " blocks",
            3565397658646693404L,
            var1
         );
         this.L = c<"s">(new AI(this, "Packet 3"), new AY[]{this.r, this.J, this.M, this.u}, 3558373476209594139L, var1);
         this.q = (AQ)c<"s">(new AQ("Send Packet 4"), false, 3565340002694423393L, var1);
         this.z = (AQ)c<"s">(new AQ("Ground 4"), false, 3565340002694423393L, var1);
         this.N = (AQ)c<"s">(new AQ("Full 4"), false, 3565340002694423393L, var1);
         this.o = c<"s">(
            c<"s">(
               c<"s">(
                  c<"s">(c<"s">(new bN("Offset 4"), 0.01, 3566591812757283984L, var1), -1.0, 3566742674470123884L, var1),
                  1.0,
                  3566324726464071754L,
                  var1
               ),
               0.0,
               3564766558167809542L,
               var1
            ),
            " blocks",
            3565397658646693404L,
            var1
         );
         this.I = c<"s">(new AI(this, "Packet 4"), new AY[]{this.q, this.z, this.N, this.o}, 3558373476209594139L, var1);
         this.S = (AQ)c<"s">(new AQ("Send Packet 5"), false, 3565340002694423393L, var1);
         this.l = (AQ)c<"s">(new AQ("Ground 5"), false, 3565340002694423393L, var1);
         this.U = (AQ)c<"s">(new AQ("Full 5"), false, 3565340002694423393L, var1);
         this.d = c<"s">(
            c<"s">(
               c<"s">(
                  c<"s">(c<"s">(new bN("Offset 5"), 0.01, 3566591812757283984L, var1), -1.0, 3566742674470123884L, var1),
                  1.0,
                  3566324726464071754L,
                  var1
               ),
               0.0,
               3564766558167809542L,
               var1
            ),
            " blocks",
            3565397658646693404L,
            var1
         );
         this.v = c<"s">(new AI(this, "Packet 5"), new AY[]{this.S, this.l, this.U, this.d}, 3558373476209594139L, var1);
         this.a = new vY[]{
            new vY(this.c, this.n, this.j, this.F),
            new vY(this.b, this.k, this.Z, this.O),
            new vY(this.r, this.J, this.M, this.u),
            new vY(this.q, this.z, this.N, this.o),
            new vY(this.S, this.l, this.U, this.d)
         };
         this.p = c<"P">(3566106934780964921L, var1);
         this.s = new X(0);
         c<"s">(this.R, this.E::P, 3564490255318012521L, var1);
         c<"s">(this.G, this.D::P, 3559206943862024095L, var1);
         c<"s">(this.f, this.D::P, 3559206943862024095L, var1);
         c<"s">(this.L, this.D::P, 3559206943862024095L, var1);
         c<"s">(this.I, this.D::P, 3559206943862024095L, var1);
         c<"s">(this.v, this.D::P, 3559206943862024095L, var1);
         if (c<"P">(3565177026362840998L, var1)) {
            c<"P">(++var3, 3558467123940639628L, var1);
         }
      } catch (Pl var4) {
         throw c<"P">(var4, 3566202208207788694L, var1);
      }
   }

   @Override
   public native void W();

   @EventHandler
   public native void B(Yr var1);

   @EventHandler
   public native void o(JL var1);

   @Override
   public native boolean t();

   @EventHandler(priority = Priority.LOWEST)
   public native void j(JO var1);

   @EventHandler
   public native void I(Y5 var1);

   @EventHandler
   public native void Q(YW var1);

   private native boolean z(byte var1, int var2, int var3, YW var4);

   private native boolean A(Object[] var1);

   private native boolean M(Object[] var1);

   private native boolean b(Object[] var1);

   private native void D(Object[] var1);

   private native void Y(Object[] var1);

   private native void C(Object[] var1);

   static {
      Loader.initClass(h0.class);
      _0027eaad91e43ae19c16563b0f5045b5();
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

   private static native void _0027eaad91e43ae19c16563b0f5045b5();
}
