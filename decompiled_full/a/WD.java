package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class WD {
   private final Map<xC, NG> m;
   private static AY[] M;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public WD() {
      long var1 = a ^ 70063943677816L;
      super();
      b<"J">(-8456641987314542451L, var1);
      this.m = new IdentityHashMap<>();

      try {
         b<"J">(this, -8455780894702209042L, var1);
         if (!b<"J">(-8457450519401588474L, var1)) {
            b<"J">(new AY[5], -8457623859210863097L, var1);
         }
      } catch (Pl var4) {
         throw b<"J">(var4, -8457407295823760530L, var1);
      }
   }

   public native IR z(xC var1);

   public native IR y(xC var1);

   public native void Q(xC var1);

   @EventHandler
   public native void q(Yr var1);

   private native IR f(Object[] var1);

   public static void v(AY[] var0) {
      M = var0;
   }

   public static AY[] g() {
      return M;
   }

   static {
      Loader.initClass(WD.class);
      _14bd288a52ccdc9f5dcaa410f82b5d5f();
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

   private static native void _14bd288a52ccdc9f5dcaa410f82b5d5f();
}
