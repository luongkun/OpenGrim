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

public class uN extends xC {
   private final bZ j;
   private final ri O;
   private final ri n;
   private final bN v;
   private final bN q;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public uN() {
      long var1 = a ^ 112252450873721L;
      super(eu.B(167, false, zO.P).A(false));
      this.j = new bZ(
         this,
         b<"Õ">(
            new int[]{
               77,
               111,
               100,
               101
            },
            -3942944844336291737L,
            var1
         )
      );
      bZ var10003 = this.j;
      this.O = new ri(var10003, "Vanilla");
      var10003 = this.j;
      this.n = b<"à">(new ri(var10003, "Grim Shulker"), -3943205230468120987L, var1);
      this.v = (bN)b<"à">(
         b<"à">(
            b<"à">(
               b<"à">(b<"à">(new bN(this, "Jump Height"), 0.01, -3944514439422896987L, var1), 1.0, -3944448422884645373L, var1),
               3.0,
               -3944267568387229845L,
               var1
            ),
            1.6,
            -3943320920100406148L,
            var1
         ),
         this.O::P,
         -3943917675162840781L,
         var1
      );
      this.q = (bN)b<"à">(
         b<"à">(
            b<"à">(
               b<"à">(b<"à">(new bN(this, "Vertical Boost"), 0.01, -3944514439422896987L, var1), 0.1, -3944448422884645373L, var1),
               3.0,
               -3944267568387229845L,
               var1
            ),
            1.0,
            -3943320920100406148L,
            var1
         ),
         this.n::P,
         -3943917675162840781L,
         var1
      );
   }

   @EventHandler
   public native void E(JS var1);

   @EventHandler
   public native void t(Y5 var1);

   private native boolean f(Object[] var1);

   static {
      Loader.initClass(uN.class);
      _cada772e55b9bb5ee0a648c842117312();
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

   private static native void _cada772e55b9bb5ee0a648c842117312();
}
