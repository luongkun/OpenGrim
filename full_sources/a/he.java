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

public class he extends h5 {
   private final bA Mf;
   private final AQ MR;
   private final bZ MU;
   private final ri Mj;
   private final ri MK;
   private static long db;
   private static long[] pb;
   private static ConcurrentMap qb;
   private static Map rb;
   private static Object[] Ab;
   private static String[] Bb;

   public he() {
      long var1 = db ^ 68025756623107L;
      super(eu.B(31, false, zO.c), false);
      this.Mf = i<"¥">(
         i<"¥">(
            i<"¥">(new bA(this, "Totem Item"), CFi.Z, -4318207874993477822L, var1),
            new jW[]{i<"d">(i<"ó">(-4317016270030231274L, var1), -4318846820343730303L, var1)},
            -4317845803893088756L,
            var1
         ),
         -4317581063824629409L,
         var1
      );
      this.MR = new AQ(this, "Return Original Slot");
      this.MU = new bZ(this, "Totem To Pick");
      bZ var10003 = this.MU;
      this.Mj = new ri(var10003, "Closest To Mouse");
      var10003 = this.MU;
      this.MK = new ri(var10003, "Random");
      i<"¥">(this.MR, this::C, -4316925402277694876L, var1);
   }

   @EventHandler
   public native void A(Y5 var1);

   private native void U(Object[] var1);

   private native boolean T(long var1);

   private native boolean i(Object[] var1);

   private native void O(Object[] var1);

   private native yW z(long var1);

   private native C0c t(Object[] var1);

   private native C0c C(Object[] var1);

   private native CNH Z(Object[] var1);

   static {
      Loader.initClass(he.class);
      _91c921e441d4f6f86e6f0a60a11f4b56();
   }

   private static native Pl c(Pl var0);

   private static native int d(int var0, long var1);

   private static native int c(int var0, long var1, int var3, int var4, long var5);

   private static native int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native int q(long var0, long var2);

   private static native void e();

   private static native Class r(long var0, long var2);

   private static native Field i(Class var0, String var1, Class var2);

   private static native Field j(Class var0, String var1, Class var2);

   private static native Field s(long var0, long var2);

   private static native Method i(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method j(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method t(long var0, long var2);

   private static native MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite i(Lookup var0, String var1, MethodType var2);

   private static native void _91c921e441d4f6f86e6f0a60a11f4b56();
}
