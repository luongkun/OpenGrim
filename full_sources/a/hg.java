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

public class hg extends xC {
   private final AL v;
   private final bJ f;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] g;
   private static String[] h;

   public hg() {
      long var1 = a ^ 139437418565162L;
      super(eu.B(19, false, zO.c));
      this.v = new AL(this);
      this.f = b<"k">(
         b<"k">(
            b<"k">(b<"k">(new bJ(this, "Threshold"), 0.01, 1571019470097981060L, var1), 0.25, 1571456253323344619L, var1),
            1.0,
            1567372343101641407L,
            var1
         ),
         0.9,
         0.9,
         1571694454636326630L,
         var1
      );
   }

   @EventHandler
   public native void I(Yb var1);

   static {
      Loader.initClass(hg.class);
      _a8e484301bc63f7e0426128aaea4d6cf();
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

   private static native void _a8e484301bc63f7e0426128aaea4d6cf();
}
