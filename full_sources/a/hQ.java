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

public class hQ extends xC {
   private final bJ c;
   private final bJ o;
   private final A4 n;
   private final AQ a;
   private final AQ k;
   private final bu h;
   private final rR p;
   private final rR d;
   private final rR N;
   private final rR S;
   private final aZ E;
   private boolean j;
   private boolean X;
   private static long b;
   private static String[] f;
   private static ConcurrentMap g;
   private static Map l;
   private static long[] q;
   private static ConcurrentMap r;
   private static Map s;
   private static Object[] u;
   private static String[] v;

   public hQ() {
      long var1 = b ^ 13634922832929L;
      super(eu.B(50, false, zO.P));
      this.c = c<"Y">(
         c<"Y">(
            c<"Y">(
               c<"Y">(c<"Y">(new bJ(this, "Edge Distance"), 0.2, 0.2, 1874350837983459723L, var1), 0.0, 1881987704658368981L, var1),
               0.3,
               1881916359730964799L,
               var1
            ),
            0.01,
            1875310848047472439L,
            var1
         ),
         " blocks",
         1873973207516867144L,
         var1
      );
      this.o = c<"Y">(
         c<"Y">(
            c<"Y">(
               c<"Y">(
                  c<"Y">(new bJ(this, "Unsneak Delay"), 50.0, 50.0, 1874350837983459723L, var1), 0.0, 1881987704658368981L, var1
               ),
               250.0,
               1881916359730964799L,
               var1
            ),
            5.0,
            1875310848047472439L,
            var1
         ),
         " ms",
         1873973207516867144L,
         var1
      );
      this.n = new A4(this);
      this.a = new AQ(this, "Sneak On Jump");
      this.k = new AQ(this, "Avoid Double Sneaking");
      this.h = new bu(this, "Activate When");
      bu var10003 = this.h;
      this.p = new rR(var10003, "Sneak Key Pressed");
      var10003 = this.h;
      this.d = new rR(var10003, "Holding Blocks");
      var10003 = this.h;
      this.N = new rR(var10003, "Looking Down");
      var10003 = this.h;
      this.S = new rR(var10003, "Not Moving Forward");
      this.E = c<"Â">(1874839369965548460L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void r(Y5 var1);

   @EventHandler
   public native void k(YZ var1);

   @EventHandler
   public native void t(YM var1);

   @EventHandler(priority = Priority.CRITICAL)
   public native void Z(YW var1);

   @EventHandler(priority = Priority.LOWEST)
   public native void O(YV var1);

   private native boolean K(Object[] var1);

   private native boolean S(Object[] var1);

   private native boolean H(Object[] var1);

   private native double u(Object[] var1);

   private native boolean l(Object[] var1);

   private native void M(Object[] var1);

   static {
      Loader.initClass(hQ.class);
      _4e769e2f1203907a2a96247622ef7198();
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

   private static native void _4e769e2f1203907a2a96247622ef7198();
}
