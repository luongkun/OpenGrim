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

public class hM extends xC {
   private final bZ w;
   private final ri r;
   private final ri d;
   private final bZ j;
   private final ri F;
   private final ri c;
   private final bZ N;
   private final ri q;
   private final bE f;
   private final bN R;
   private final ri D;
   private final bN I;
   private final AQ l;
   private float E;
   private float V;
   private SI z;
   private int U;
   private boolean M;
   private boolean k;
   private double a;
   private boolean G;
   private nI O;
   private static long b;
   private static String g;
   private static long[] h;
   private static ConcurrentMap n;
   private static Map o;
   private static Object[] p;
   private static String[] s;

   public hM() {
      long var1 = b ^ 5125283687292L;
      super(eu.B(151, false, zO.c));
      this.w = new bZ(
         this,
         b<"P">(
            new int[]{
               77,
               111,
               100,
               101
            },
            -3645715827377448459L,
            var1
         )
      );
      bZ var10003 = this.w;
      this.r = new ri(var10003, "Rotation");
      var10003 = this.w;
      this.d = new ri(var10003, "Instant");
      this.j = new bZ(this, "Displace");
      var10003 = this.j;
      this.F = new ri(var10003, "Always");
      var10003 = this.j;
      this.c = new ri(var10003, "With Knockback Only");
      this.N = new bZ(this, "Knockback Direction");
      var10003 = this.N;
      this.q = b<"ü">(new ri(var10003, "Dynamic"), -3642930073034145043L, var1);
      this.f = b<"ü">(new bE(this, "Change Angle Key"), b<"r">(-3645950209714637850L, var1), -3643074078984534750L, var1);
      this.R = b<"ü">(
         b<"ü">(
            b<"ü">(b<"ü">(new bN(this, "Angle Step"), 1.0, -3639944579373211014L, var1), 90.0, -3642671747908359528L, var1),
            1.0,
            -3639676859542140256L,
            var1
         ),
         180.0,
         -3640099496298562350L,
         var1
      );
      var10003 = this.N;
      this.D = new ri(var10003, "Direction");
      this.I = b<"ü">(
         b<"ü">(
            b<"ü">(
               b<"ü">(
                  b<"ü">(new bN(this, "Given Direction"), 1.0, -3639944579373211014L, var1), -180.0, -3639676859542140256L, var1
               ),
               180.0,
               -3640099496298562350L,
               var1
            ),
            180.0,
            -3642671747908359528L,
            var1
         ),
         g,
         -3643205972408092598L,
         var1
      );
      this.l = new AQ(this, "Hide Rotation");
      this.E = 180.0F;
      b<"ü">(this.f, this.q::P, -3639723633302902778L, var1);
      b<"ü">(this.R, this.q::P, -3646130486381115884L, var1);
      b<"ü">(this.I, this.D::P, -3646130486381115884L, var1);
      b<"ü">(this.l, this.r::P, -3640397372078861242L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void O(JL var1);

   @EventHandler
   public native void B(Yr var1);

   @EventHandler
   public native void G(YF var1);

   @EventHandler
   public native void w(Y4 var1);

   @EventHandler
   public native void M(Y5 var1);

   @EventHandler(priority = Priority.CRUCIAL)
   public native void X(YW var1);

   @EventHandler
   public native void R(Yh var1);

   private native float J(Object[] var1);

   private native void i(Object[] var1);

   private native void w(Object[] var1);

   private native boolean c(Object[] var1);

   private native boolean t(Object[] var1);

   private native void K(Object[] var1);

   private native void O(Object[] var1);

   private native void E(Object[] var1);

   private native void s(Object[] var1);

   private native void u(Object[] var1);

   private native void V(Object[] var1);

   @Generated
   public native bZ T();

   @Generated
   public native ri i();

   @Generated
   public native ri m();

   @Generated
   public native bZ w();

   @Generated
   public native ri J();

   @Generated
   public native ri O();

   @Generated
   public native bZ z();

   @Generated
   public native ri z();

   @Generated
   public native bE H();

   @Generated
   public native bN P();

   @Generated
   public native ri q();

   @Generated
   public native bN V();

   @Generated
   public native AQ c();

   @Generated
   public native float Z();

   @Generated
   public native float o();

   @Generated
   public native SI p();

   @Generated
   public native int I();

   @Generated
   public native boolean M();

   @Generated
   public native boolean f();

   @Generated
   public native double Q();

   @Generated
   public native boolean Z();

   @Generated
   public native nI P();

   static {
      Loader.initClass(hM.class);
      _8028ccf13a11de99d716d06de036508b();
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

   private static native void _8028ccf13a11de99d716d06de036508b();
}
