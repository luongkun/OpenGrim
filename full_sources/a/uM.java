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

public class uM extends xC {
   private final bZ o;
   private final ri s;
   private final ri b;
   private final ri U;
   private final ri q;
   private final ri N;
   private final ri R;
   private final AQ z;
   private final bu w;
   private final rR X;
   private final rR n;
   private final rR d;
   private final bu f;
   private final rR D;
   private final rR r;
   private final rR M;
   private final rR l;
   private final rR k;
   private final bu E;
   private final rR u;
   private final rR G;
   private static long a;
   private static long[] c;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] j;
   private static String[] p;

   public uM() {
      long var1 = a ^ 73624492267165L;
      super(eu.B(39, false, zO.P));
      this.o = new bZ(
         this,
         b<"â">(
            new int[]{
               77,
               111,
               100,
               101
            },
            3530177165472477360L,
            var1
         )
      );
      this.s = new ri(
         this.o,
         b<"â">(
            new int[]{
               71,
               114,
               105,
               109
            },
            3530177165472477360L,
            var1
         )
      );
      bZ var10003 = this.o;
      this.b = new ri(var10003, "Matrix");
      var10003 = this.o;
      this.U = new ri(var10003, "Matrix 2");
      var10003 = this.o;
      this.q = new ri(var10003, "Matrix 3");
      this.N = new ri(
         this.o,
         b<"â">(
            new int[]{78, 67, 80},
            3530177165472477360L,
            var1
         )
      );
      var10003 = this.o;
      this.R = b<"Ð">(new ri(var10003, "Grim V3"), 3522510389944395429L, var1);
      this.z = (AQ)b<"Ð">(new AQ(this, "Main Hand"), true, 3523235912061139987L, var1);
      this.w = new bu(this, "Item Options");
      this.X = b<"Ð">(
         new rR(
            this.w,
            b<"â">(
               new int[]{
                  70,
                  111,
                  111,
                  100
               },
               3530177165472477360L,
               var1
            )
         ),
         3521927769815644285L,
         var1
      );
      bu var6 = this.w;
      this.n = b<"Ð">(new rR(var6, "Shield"), 3521927769815644285L, var1);
      bu var7 = this.w;
      this.d = b<"Ð">(new rR(var7, "Chargeables"), 3521927769815644285L, var1);
      this.f = new bu(this, "Block Options");
      this.D = new rR(
         this.f,
         b<"â">(
            new int[]{
               72,
               111,
               110,
               101,
               121
            },
            3530177165472477360L,
            var1
         )
      );
      this.r = new rR(
         this.f,
         b<"â">(
            new int[]{73, 99, 101},
            3530177165472477360L,
            var1
         )
      );
      this.M = new rR(
         this.f,
         b<"â">(
            new int[]{
               83,
               108,
               105,
               109,
               101
            },
            3530177165472477360L,
            var1
         )
      );
      bu var8 = this.f;
      this.l = new rR(var8, "Soul Sand");
      bu var9 = this.f;
      this.k = new rR(var9, "Berry Bush");
      this.E = new bu(this, "Movement Options");
      this.u = new rR(
         this.E,
         b<"â">(
            new int[]{
               83,
               110,
               101,
               97,
               107
            },
            3530177165472477360L,
            var1
         )
      );
      this.G = new rR(
         this.E,
         b<"â">(
            new int[]{
               67,
               114,
               97,
               119,
               108
            },
            3530177165472477360L,
            var1
         )
      );
   }

   @EventHandler
   public native void E(YE var1);

   @EventHandler
   public native void T(Yh var1);

   public native boolean S();

   @Generated
   public native bZ e();

   @Generated
   public native ri Y();

   @Generated
   public native ri f();

   @Generated
   public native ri o();

   @Generated
   public native ri u();

   @Generated
   public native ri P();

   @Generated
   public native ri q();

   @Generated
   public native AQ N();

   @Generated
   public native bu y();

   @Generated
   public native rR U();

   @Generated
   public native rR q();

   @Generated
   public native rR d();

   @Generated
   public native bu X();

   @Generated
   public native rR R();

   @Generated
   public native rR G();

   @Generated
   public native rR r();

   @Generated
   public native rR w();

   @Generated
   public native rR s();

   @Generated
   public native bu v();

   @Generated
   public native rR D();

   @Generated
   public native rR L();

   static {
      Loader.initClass(uM.class);
      _c7f276b80253c8aac1c57f6dba3c09bd();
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

   private static native void _c7f276b80253c8aac1c57f6dba3c09bd();
}
