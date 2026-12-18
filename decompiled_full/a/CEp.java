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

public class CEp {
   private final CNI G;
   private final lQ r;
   private zr C;
   private boolean W;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public CEp() {
      long var1 = a ^ 55037725629977L;
      super();
      this.G = new CNI();
      this.r = new lQ();
      b<"p">(this, 4411622033235479837L, var1);
   }

   @EventHandler
   public native void I(Yr var1);

   @EventHandler
   public native void I(Yw var1);

   @EventHandler
   public native void D(Ye var1);

   public native boolean R(CJA var1);

   public native boolean Z(Object var1, zr var2);

   public native boolean D(CJA var1);

   public native boolean y(Object var1, SI var2);

   private native boolean W(Object[] var1);

   public native boolean b();

   public native boolean z(CJA var1);

   public native boolean e(CJA var1);

   public native int E(CJA var1);

   public native CNI v();

   public native lQ M();

   private native boolean U(Object[] var1);

   private native lz t(Object[] var1);

   private native boolean E(Object[] var1);

   private native boolean f(Object[] var1);

   private native boolean I(Object[] var1);

   private native boolean m(Object[] var1);

   private native int D(Object[] var1);

   private native boolean V(Object[] var1);

   static {
      Loader.initClass(CEp.class);
      _766f7203409d9410bb6fe77bbe48ef13();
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

   private static native void _766f7203409d9410bb6fe77bbe48ef13();
}
