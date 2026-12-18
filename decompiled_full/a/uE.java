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
import lombok.Generated;
import native.Loader;

public class uE extends xC {
   private final AQ L;
   private final bZ U;
   private final ri Z;
   private final ri p;
   private final ri u;
   private final AQ q;
   private final bN V;
   private final bN a;
   private final bN l;
   private final bZ b;
   private final ri D;
   private final ri j;
   private boolean N;
   private int O;
   private int z;
   private float S;
   private double f;
   private static long c;
   private static String d;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map k;
   private static Object[] n;
   private static String[] o;

   public uE() {
      long var1 = c ^ 71164542574266L;
      super(eu.B(a<"k">(2891, 1700251988913637952L ^ var1), false, zO.P).A(false));
      int[] var10004 = new int[a<"k">(27043, 3302293692035344561L ^ var1)];
      var10004[0] = a<"k">(21210, 6904447914440463315L ^ var1);
      var10004[1] = a<"k">(11403, 4964401112482934172L ^ var1);
      var10004[2] = a<"k">(11604, 13636834759961721L ^ var1);
      var10004[3] = a<"k">(1536, 8214915497056913160L ^ var1);
      var10004[4] = a<"k">(32359, 5432382002905890661L ^ var1);
      var10004[5] = a<"k">(17730, 1850371912129381459L ^ var1);
      var10004[a<"k">(28870, 5714692179571061230L ^ var1)] = a<"k">(1536, 8214915497056913160L ^ var1);
      var10004[a<"k">(2251, 1966204015948679633L ^ var1)] = a<"k">(27356, 5577011464356932569L ^ var1);
      var10004[a<"k">(11585, 3603653428810116165L ^ var1)] = a<"k">(26770, 4962714784156821942L ^ var1);
      this.L = (AQ)b<"Ò">(new AQ(this, b<"Û">(var10004, 6354503124283787324L, var1)), false, 6354718265345689464L, var1);
      var10004 = new int[a<"k">(4967, 1640564312730358347L ^ var1)];
      var10004[0] = a<"k">(21210, 6904447914440463315L ^ var1);
      var10004[1] = a<"k">(11403, 4964401112482934172L ^ var1);
      var10004[2] = a<"k">(11604, 13636834759961721L ^ var1);
      var10004[3] = a<"k">(1536, 8214915497056913160L ^ var1);
      var10004[4] = a<"k">(32359, 5432382002905890661L ^ var1);
      var10004[5] = a<"k">(17730, 1850371912129381459L ^ var1);
      var10004[a<"k">(28870, 5714692179571061230L ^ var1)] = a<"k">(1536, 8214915497056913160L ^ var1);
      var10004[a<"k">(2251, 1966204015948679633L ^ var1)] = a<"k">(27356, 5577011464356932569L ^ var1);
      var10004[a<"k">(11585, 3603653428810116165L ^ var1)] = a<"k">(26770, 4962714784156821942L ^ var1);
      var10004[a<"k">(27043, 3302293692035344561L ^ var1)] = a<"k">(32359, 5432382002905890661L ^ var1);
      var10004[a<"k">(26096, 3097348972462548208L ^ var1)] = a<"k">(25227, 7995618558848574340L ^ var1);
      var10004[a<"k">(29407, 4623949820331209673L ^ var1)] = a<"k">(12365, 9194617658187870572L ^ var1);
      var10004[a<"k">(4885, 8042231155232657925L ^ var1)] = a<"k">(2070, 7058705078924495158L ^ var1);
      var10004[a<"k">(3730, 635360013920423857L ^ var1)] = a<"k">(12850, 5832371302420083495L ^ var1);
      this.U = new bZ(this, b<"Û">(var10004, 6354503124283787324L, var1));
      bZ var10003 = this.U;
      var10004 = new int[a<"k">(28870, 5714692179571061230L ^ var1)];
      var10004[0] = a<"k">(26343, 1081527363313739753L ^ var1);
      var10004[1] = a<"k">(12365, 9194617658187870572L ^ var1);
      var10004[2] = a<"k">(30364, 5706666564278106000L ^ var1);
      var10004[3] = a<"k">(17970, 4088452636521203485L ^ var1);
      var10004[4] = a<"k">(13344, 5088881019288646919L ^ var1);
      var10004[5] = a<"k">(26524, 8853918379901167263L ^ var1);
      this.Z = new ri(var10003, b<"Û">(var10004, 6354503124283787324L, var1));
      var10003 = this.U;
      var10004 = new int[a<"k">(28870, 5714692179571061230L ^ var1)];
      var10004[0] = a<"k">(29235, 8917093559332877085L ^ var1);
      var10004[1] = a<"k">(13344, 5088881019288646919L ^ var1);
      var10004[2] = a<"k">(27356, 5577011464356932569L ^ var1);
      var10004[3] = a<"k">(26770, 4962714784156821942L ^ var1);
      var10004[4] = a<"k">(12850, 5832371302420083495L ^ var1);
      var10004[5] = a<"k">(11604, 13636834759961721L ^ var1);
      this.p = new ri(var10003, b<"Û">(var10004, 6354503124283787324L, var1));
      this.u = new ri(
         this.U,
         b<"Û">(
            new int[]{
               a<"k">(26343, 1081527363313739753L ^ var1),
               a<"k">(12365, 9194617658187870572L ^ var1),
               a<"k">(11403, 4964401112482934172L ^ var1),
               a<"k">(12850, 5832371302420083495L ^ var1)
            },
            6354503124283787324L,
            var1
         )
      );
      var10004 = new int[a<"k">(619, 8605722758383551349L ^ var1)];
      var10004[0] = a<"k">(10920, 5557642273380887438L ^ var1);
      var10004[1] = a<"k">(12850, 5832371302420083495L ^ var1);
      var10004[2] = a<"k">(30364, 5706666564278106000L ^ var1);
      var10004[3] = a<"k">(11604, 13636834759961721L ^ var1);
      var10004[4] = a<"k">(1536, 8214915497056913160L ^ var1);
      var10004[5] = a<"k">(27356, 5577011464356932569L ^ var1);
      var10004[a<"k">(28870, 5714692179571061230L ^ var1)] = a<"k">(13344, 5088881019288646919L ^ var1);
      var10004[a<"k">(2251, 1966204015948679633L ^ var1)] = a<"k">(26524, 8853918379901167263L ^ var1);
      var10004[a<"k">(11585, 3603653428810116165L ^ var1)] = a<"k">(32359, 5432382002905890661L ^ var1);
      var10004[a<"k">(27043, 3302293692035344561L ^ var1)] = a<"k">(25462, 7440119290546397791L ^ var1);
      var10004[a<"k">(26096, 3097348972462548208L ^ var1)] = a<"k">(27501, 8875486284652325493L ^ var1);
      var10004[a<"k">(29407, 4623949820331209673L ^ var1)] = a<"k">(12850, 5832371302420083495L ^ var1);
      var10004[a<"k">(4885, 8042231155232657925L ^ var1)] = a<"k">(12850, 5832371302420083495L ^ var1);
      var10004[a<"k">(3730, 635360013920423857L ^ var1)] = a<"k">(2070, 7058705078924495158L ^ var1);
      var10004[a<"k">(4967, 1640564312730358347L ^ var1)] = a<"k">(32359, 5432382002905890661L ^ var1);
      var10004[a<"k">(32565, 4830138220949093930L ^ var1)] = a<"k">(25227, 7995618558848574340L ^ var1);
      var10004[a<"k">(26707, 475127847752608104L ^ var1)] = a<"k">(13344, 5088881019288646919L ^ var1);
      var10004[a<"k">(22441, 8438620755590158013L ^ var1)] = a<"k">(11604, 13636834759961721L ^ var1);
      var10004[a<"k">(26666, 7101264007560735008L ^ var1)] = a<"k">(27356, 5577011464356932569L ^ var1);
      var10004[a<"k">(26889, 4721410240293054512L ^ var1)] = a<"k">(29474, 4002834817216197155L ^ var1);
      this.q = (AQ)b<"Ò">(new AQ(this, b<"Û">(var10004, 6354503124283787324L, var1)), false, 6354718265345689464L, var1);
      var10004 = new int[a<"k">(11585, 3603653428810116165L ^ var1)];
      var10004[0] = a<"k">(15090, 2925883349030042585L ^ var1);
      var10004[1] = a<"k">(20685, 185634586651333086L ^ var1);
      var10004[2] = a<"k">(20685, 185634586651333086L ^ var1);
      var10004[3] = a<"k">(32359, 5432382002905890661L ^ var1);
      var10004[4] = a<"k">(5733, 757680731450627919L ^ var1);
      var10004[5] = a<"k">(1536, 8214915497056913160L ^ var1);
      var10004[a<"k">(28870, 5714692179571061230L ^ var1)] = a<"k">(17970, 4088452636521203485L ^ var1);
      var10004[a<"k">(2251, 1966204015948679633L ^ var1)] = a<"k">(12850, 5832371302420083495L ^ var1);
      this.V = b<"Ò">(
         b<"Ò">(
            b<"Ò">(
               b<"Ò">(b<"Ò">(new bN(this, b<"Û">(var10004, 6354503124283787324L, var1)), 1.0, 6355919712632092430L, var1), 1.0, 6356026070715108173L, var1),
               20.0,
               6353342250688152761L,
               var1
            ),
            1.0,
            6355387132744161551L,
            var1
         ),
         d,
         6354808587726397141L,
         var1
      );
      this.a = b<"Ò">(
         b<"Ò">(
            b<"Ò">(
               b<"Ò">(
                  b<"Ò">(
                     new bN(
                        this,
                        b<"Û">(
                           new int[]{
                              a<"k">(29435, 6738655664941511676L ^ var1),
                              a<"k">(12850, 5832371302420083495L ^ var1),
                              a<"k">(26524, 8853918379901167263L ^ var1),
                              a<"k">(13344, 5088881019288646919L ^ var1),
                              a<"k">(1084, 4485303175121913125L ^ var1)
                           },
                           6354503124283787324L,
                           var1
                        )
                     ),
                     1.0,
                     6355919712632092430L,
                     var1
                  ),
                  1.0,
                  6356026070715108173L,
                  var1
               ),
               200.0,
               6353342250688152761L,
               var1
            ),
            20.0,
            6355387132744161551L,
            var1
         ),
         d,
         6354808587726397141L,
         var1
      );
      this.l = b<"Ò">(
         b<"Ò">(
            b<"Ò">(
               b<"Ò">(
                  new bN(
                     this,
                     b<"Û">(
                        new int[]{
                           a<"k">(25462, 7440119290546397791L ^ var1),
                           a<"k">(27501, 8875486284652325493L ^ var1),
                           a<"k">(12850, 5832371302420083495L ^ var1),
                           a<"k">(12850, 5832371302420083495L ^ var1),
                           a<"k">(2070, 7058705078924495158L ^ var1)
                        },
                        6354503124283787324L,
                        var1
                     )
                  ),
                  0.01,
                  6355919712632092430L,
                  var1
               ),
               0.01,
               6356026070715108173L,
               var1
            ),
            3.0,
            6353342250688152761L,
            var1
         ),
         0.05,
         6355387132744161551L,
         var1
      );
      this.b = new bZ(
         this,
         b<"Û">(
            new int[]{
               a<"k">(25227, 7995618558848574340L ^ var1),
               a<"k">(12365, 9194617658187870572L ^ var1),
               a<"k">(2070, 7058705078924495158L ^ var1),
               a<"k">(12850, 5832371302420083495L ^ var1)
            },
            6354503124283787324L,
            var1
         )
      );
      var10003 = this.b;
      var10004 = new int[a<"k">(27043, 3302293692035344561L ^ var1)];
      var10004[0] = a<"k">(21210, 6904447914440463315L ^ var1);
      var10004[1] = a<"k">(7410, 8651521181154106857L ^ var1);
      var10004[2] = a<"k">(1536, 8214915497056913160L ^ var1);
      var10004[3] = a<"k">(26524, 8853918379901167263L ^ var1);
      var10004[4] = a<"k">(1536, 8214915497056913160L ^ var1);
      var10004[5] = a<"k">(11604, 13636834759961721L ^ var1);
      var10004[a<"k">(28870, 5714692179571061230L ^ var1)] = a<"k">(1536, 8214915497056913160L ^ var1);
      var10004[a<"k">(2251, 1966204015948679633L ^ var1)] = a<"k">(12850, 5832371302420083495L ^ var1);
      var10004[a<"k">(11585, 3603653428810116165L ^ var1)] = a<"k">(13195, 7586041124556370573L ^ var1);
      this.D = new ri(var10003, b<"Û">(var10004, 6354503124283787324L, var1));
      var10003 = this.b;
      var10004 = new int[a<"k">(11585, 3603653428810116165L ^ var1)];
      var10004[0] = a<"k">(10920, 5557642273380887438L ^ var1);
      var10004[1] = a<"k">(12850, 5832371302420083495L ^ var1);
      var10004[2] = a<"k">(26524, 8853918379901167263L ^ var1);
      var10004[3] = a<"k">(12365, 9194617658187870572L ^ var1);
      var10004[4] = a<"k">(27356, 5577011464356932569L ^ var1);
      var10004[5] = a<"k">(1536, 8214915497056913160L ^ var1);
      var10004[a<"k">(28870, 5714692179571061230L ^ var1)] = a<"k">(11604, 13636834759961721L ^ var1);
      var10004[a<"k">(2251, 1966204015948679633L ^ var1)] = a<"k">(1084, 4485303175121913125L ^ var1);
      this.j = new ri(var10003, b<"Û">(var10004, 6354503124283787324L, var1));
      this.f = Double.MAX_VALUE;
      b<"Ò">(this.U, this.L::f, 6353778894276511561L, var1);
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public native void j(Y5 var1);

   @EventHandler
   public native void v(Yw var1);

   private native void g(Object[] var1);

   @EventHandler
   public native void f(YW var1);

   private native boolean p(Object[] var1);

   private native void C(Object[] var1);

   private native void i(Object[] var1);

   private native boolean e(Object[] var1);

   public native float A();

   @Generated
   public native AQ r();

   @Generated
   public native bZ t();

   @Generated
   public native ri o();

   @Generated
   public native ri x();

   @Generated
   public native ri X();

   @Generated
   public native AQ h();

   @Generated
   public native bN Q();

   @Generated
   public native bN I();

   @Generated
   public native bN W();

   @Generated
   public native bZ K();

   @Generated
   public native ri B();

   @Generated
   public native ri w();

   @Generated
   public native boolean X();

   @Generated
   public native int k();

   @Generated
   public native int i();

   @Generated
   public native float Z();

   @Generated
   public native double p();

   static {
      Loader.initClass(uE.class);
      _d1aa43c860314df39099a7ab616435f9();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _d1aa43c860314df39099a7ab616435f9();
}
