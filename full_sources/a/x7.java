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

public class x7 extends xC {
   private final bN V;
   private final bZ s;
   private final ri L;
   private final ri d;
   private final bN q;
   private final ri F;
   private final AQ J;
   private final AQ D;
   private final bN u;
   private boolean w;
   private boolean g;
   private int v;
   private CNH Z;
   private boolean I;
   private int X;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map f;
   private static Object[] h;
   private static String[] j;

   public x7() {
      long var1 = a ^ 44558755506158L;
      super(eu.B(144, false, zO.c));
      this.V = b<"Ë">(
         b<"Ë">(
            b<"Ë">(
               b<"Ë">(b<"Ë">(new bN(this, "Eat Below"), 0.1, -265484361051567523L, var1), 1.0, -264019337511377740L, var1),
               100.0,
               -265705196418073129L,
               var1
            ),
            40.0,
            -265128654516825615L,
            var1
         ),
         "%",
         -266007509450144014L,
         var1
      );
      this.s = new bZ(this, "Eat Until");
      bZ var10003 = this.s;
      this.L = new ri(var10003, "Eat One");
      var10003 = this.s;
      this.d = b<"Ë">(new ri(var10003, "Reaches Threshold"), -264792004770180667L, var1);
      this.q = b<"Ë">(
         b<"Ë">(
            b<"Ë">(
               b<"Ë">(b<"Ë">(new bN(this, "Eat Threshold"), 0.1, -265484361051567523L, var1), 1.0, -264019337511377740L, var1),
               100.0,
               -265705196418073129L,
               var1
            ),
            60.0,
            -265128654516825615L,
            var1
         ),
         "%",
         -266007509450144014L,
         var1
      );
      var10003 = this.s;
      this.F = new ri(var10003, "Full Health");
      this.J = (AQ)b<"Ë">(new AQ(this, "Eat Enchanted"), true, -266159257135665985L, var1);
      this.D = (AQ)b<"Ë">(new AQ(this, "When Player Away"), false, -266159257135665985L, var1);
      this.u = b<"Ë">(
         b<"Ë">(
            b<"Ë">(b<"Ë">(new bN(this, "Distance Threshold"), 0.1, -265484361051567523L, var1), 1.0, -264019337511377740L, var1),
            30.0,
            -265705196418073129L,
            var1
         ),
         6.0,
         -265128654516825615L,
         var1
      );
      this.v = -1;
      this.X = -1;
      b<"Ë">(this.q, this.d::P, -267772264244986098L, var1);
      b<"Ë">(this.u, this.D::f, -267772264244986098L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void M(Y5 var1);

   private native void u(Object[] var1);

   private native void F(Object[] var1);

   private native void j(Object[] var1);

   private native boolean b(Object[] var1);

   private native boolean W(Object[] var1);

   private native C01 J(Object[] var1);

   private native boolean J(long var1, Pg var3);

   private native void J(Object[] var1);

   private native boolean j(long var1);

   private native void y(Object[] var1);

   private native void t(Object[] var1);

   private native Pg P(Object[] var1);

   static {
      Loader.initClass(x7.class);
      _bb0b5b8815f1c68b5b87cdb233dfd2fe();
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

   private static native void _bb0b5b8815f1c68b5b87cdb233dfd2fe();
}
