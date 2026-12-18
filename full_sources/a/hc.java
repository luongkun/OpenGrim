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

public class hc extends xC {
   private final bZ X;
   private final ri J;
   private final ri a;
   private final bJ d;
   private final bJ g;
   private final AQ A;
   private final AC D;
   private final AV Z;
   private long U;
   private int u;
   private static long b;
   private static String c;
   private static long[] f;
   private static ConcurrentMap h;
   private static Map j;
   private static long k;
   private static Object[] l;
   private static String[] n;

   public hc() {
      long var1 = b ^ 88053819388361L;
      super(eu.B(24, false, zO.c));
      this.X = new bZ(
         this,
         b<"ø">(
            new int[]{
               77,
               111,
               100,
               101
            },
            -7237253659746716471L,
            var1
         )
      );
      bZ var10003 = this.X;
      this.J = b<"p">(new ri(var10003, "Normal"), -7239051168122094541L, var1);
      this.a = new ri(
         this.X,
         b<"ø">(
            new int[]{
               80,
               101,
               97,
               114,
               108
            },
            -7237253659746716471L,
            var1
         )
      );
      this.d = b<"p">(
         b<"p">(
            b<"p">(
               b<"p">(b<"p">(new bJ(this, "Horizontal"), 1.0, -7238246724426144171L, var1), 0.0, -7239347619006677519L, var1),
               100.0,
               -7237887060708918413L,
               var1
            ),
            100.0,
            100.0,
            -7237707969210019974L,
            var1
         ),
         c,
         -7239031938491667150L,
         var1
      );
      this.g = b<"p">(
         b<"p">(
            b<"p">(
               b<"p">(b<"p">(new bJ(this, "Vertical"), 1.0, -7238246724426144171L, var1), 0.0, -7239347619006677519L, var1),
               100.0,
               -7237887060708918413L,
               var1
            ),
            100.0,
            100.0,
            -7237707969210019974L,
            var1
         ),
         c,
         -7239031938491667150L,
         var1
      );
      this.A = (AQ)b<"p">(new AQ(this, "Disable In Fluid"), false, -7237604828551518406L, var1);
      this.D = new AC(this, false, false);
      this.Z = new AV(this);
      b<"p">(this.d, this.J::P, -7238821495416867910L, var1);
      b<"p">(this.g, this.J::P, -7238821495416867910L, var1);
      b<"p">(this.D, this.a::P, -7239266224983284585L, var1);
      b<"p">(this.Z, this.a::P, -7238412532713390598L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void i(Yo var1);

   @EventHandler
   public native void T(Y4 var1);

   @EventHandler
   public native void G(Y5 var1);

   private native void p(long var1);

   private native boolean X(Object[] var1);

   private native double a(Object[] var1);

   private native void q(Object[] var1);

   static {
      Loader.initClass(hc.class);
      _2d5a7e515534993d66dd3a99763f35a7();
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

   private static native void _2d5a7e515534993d66dd3a99763f35a7();
}
