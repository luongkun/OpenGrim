package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import native.Loader;

public class CFE {
   private static long e;
   private final Map<CEs, Integer> D;
   private final Map<CEs, AE> d;
   private final m6 j;
   private final Map<String, Consumer<CEs>> z;
   private int s;
   private int C;
   private Fy k;
   private static AY[] x;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap f;
   private static Map g;
   private static long[] h;
   private static ConcurrentMap i;
   private static Map l;
   private static Object[] m;
   private static String[] n;

   public CFE() {
      long var1 = a ^ 15732957595187L;
      super();
      this.D = new HashMap<>();
      this.d = new HashMap<>();
      this.j = new m6();
      this.z = new HashMap<>();
      c<"Â">(this, -8110518482680213865L, var1);
   }

   @EventHandler
   public native void m(Yw var1);

   @EventHandler
   public native void C(JL var1);

   @EventHandler
   public native void X(Yo var1);

   @EventHandler
   public native void t(Yr var1);

   public native void w(CEs var1);

   public native void P(String var1, Consumer<CEs> var2);

   public native void D(String var1);

   public native void x(double var1, double var3, double var5);

   private native CEs E(Object[] var1);

   public native void U(CEs var1, Do var2);

   public native void x(CEs var1);

   public native boolean N(CEs var1);

   public native float a(CEs var1);

   public native boolean v(CEs var1);

   public native boolean Y(CEs var1);

   private native boolean Q(Object[] var1);

   public native boolean O(CEs var1);

   public native void K();

   public static void z(AY[] var0) {
      x = var0;
   }

   public static AY[] T() {
      return x;
   }

   static {
      Loader.initClass(CFE.class);
      _8e47fecbf2e1db1b45938fc6cb63ce23();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native long b(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _8e47fecbf2e1db1b45938fc6cb63ce23();
}
