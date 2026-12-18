package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class CFx {
   private static int P;
   private final List<Ku> D;
   private final Map<fH, Ku> f;
   private long Z;
   private long L;
   private static int M;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] g;

   public CFx() {
      long var1 = a ^ 45818100065074L;
      super();
      this.D = new ArrayList<>();
      this.f = new HashMap<>();
      b<"f">(this, 6539503887623075247L, var1);
   }

   public native NG b(Wc var1);

   public native void x(Object var1);

   public native boolean H(Object var1);

   public native void j(Object var1, Object var2);

   public native boolean F(Object var1, Object var2);

   @EventHandler(priority = Priority.LOW)
   public native void V(Y5 var1);

   @EventHandler
   public native void j(Yr var1);

   private native void a(Object[] var1);

   private native void v(Object[] var1);

   private native boolean T(Object[] var1);

   private native void k(Object[] var1);

   private native void e(Object[] var1);

   private native void N(Object[] var1);

   private native void J(Object[] var1);

   public static void h(int var0) {
      M = var0;
   }

   public static int i() {
      return M;
   }

   public static int P() {
      int var0 = i();
      return var0 == 0 ? 60 : 0;
   }

   static {
      Loader.initClass(CFx.class);
      _d6cb7c2a83dba918de5b6e22c2ed266f();
   }

   private static native RuntimeException a(RuntimeException var0);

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

   private static native void _d6cb7c2a83dba918de5b6e22c2ed266f();
}
