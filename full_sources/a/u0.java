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

public class u0 extends xC {
   private final bZ j;
   private final ri Z;
   private final ri S;
   private final ri v;
   private nI b;
   private boolean s;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public u0() {
      long var1 = a ^ 54759763570117L;
      super(eu.B(47, false, zO.P));
      this.j = new bZ(this, "Behavior");
      bZ var10003 = this.j;
      this.Z = new ri(var10003, "Normal");
      this.S = new ri(
         this.j,
         b<"ú">(
            new int[]{
               83,
               97,
               102,
               101
            },
            4517209606639479457L,
            var1
         )
      );
      var10003 = this.j;
      this.v = new ri(var10003, "Stop On Action");
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public native void y(Y5 var1);

   @EventHandler(priority = Priority.LOWEST)
   public native void Z(YV var1);

   @EventHandler(priority = Priority.LOWEST)
   public native void Z(JO var1);

   @EventHandler(priority = Priority.CRITICAL)
   public native void p(YW var1);

   @EventHandler
   public native void r(Yz var1);

   private native void P(Object[] var1);

   private native boolean k(Object[] var1);

   private native boolean j(Object[] var1);

   private native void U(Object[] var1);

   private native boolean k(long var1, YW var3);

   private native void q(Object[] var1);

   private native ok Q(Object[] var1);

   private static native boolean U(Object[] var0);

   static {
      Loader.initClass(u0.class);
      _ec24fdcef94d776fac64d40839a36e4a();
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

   private static native void _ec24fdcef94d776fac64d40839a36e4a();
}
