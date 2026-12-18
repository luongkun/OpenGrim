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
      super(eu.B(44, false, zO.P).A(false));
      this.L = (AQ)b<"Ò">(new AQ(this, "Anti Kick"), false, 6354718265345689464L, var1);
      this.U = new bZ(this, "Anti Kick Mode");
      bZ var10003 = this.U;
      this.Z = new ri(var10003, "Normal");
      var10003 = this.U;
      this.p = new ri(var10003, "Packet");
      this.u = new ri(
         this.U,
         b<"Û">(
            new int[]{
               78,
               111,
               110,
               101
            },
            6354503124283787324L,
            var1
         )
      );
      this.q = (AQ)b<"Ò">(new AQ(this, "Vertical Speed Match"), false, 6354718265345689464L, var1);
      this.V = b<"Ò">(
         b<"Ò">(
            b<"Ò">(
               b<"Ò">(b<"Ò">(new bN(this, "Off Time"), 1.0, 6355919712632092430L, var1), 1.0, 6356026070715108173L, var1),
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
                              68,
                              101,
                              108,
                              97,
                              121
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
                           83,
                           112,
                           101,
                           101,
                           100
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
               77,
               111,
               100,
               101
            },
            6354503124283787324L,
            var1
         )
      );
      var10003 = this.b;
      this.D = new ri(var10003, "Abilities");
      var10003 = this.b;
      this.j = new ri(var10003, "Velocity");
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
