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
import org.jspecify.annotations.Nullable;

public class yF extends yN {
   public static String Z;
   private static o<yF> T;
   private final PA N;
   private static long a;
   private static String[] e;
   private static ConcurrentMap f;
   private static Map h;
   private static Object[] j;
   private static String[] k;

   public yF(yg<PA> var1) {
      long var2 = a ^ 96096181067440L;
      super(var1.EU(), var1.sL(), var1.v(), 1132.0F, 542.0F);
      this.N = (PA)c<"b">(var1, -4452100731088192430L, var2);
      c<"b">(this, this.N.N, c<"b">(var1, -4452642381088669501L, var2), -4451861541249101442L, var2);
   }

   public static native void O();

   public static native void O(@Nullable CF0 var0);

   @Override
   public native void T();

   @Override
   public void k(_F var1) {
      long var2 = a ^ 84912794204871L;
      c<"b">(this.N, 2756210583387526949L, var2);
      super.k(var1);
   }

   @Override
   public void U() {
      long var1 = a ^ 64549746972033L;
      c<"b">(this, 5262676942949796554L, var1);
      super.U();
   }

   @Override
   public native void Q();

   public static native yF H(gF var0, Fv var1);

   static {
      Loader.initClass(yF.class);
      _a90c6f2d98cd45f9eecd21bebcab525a();
   }

   private static native Pl a(Pl var0);

   private static native String b(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _a90c6f2d98cd45f9eecd21bebcab525a();
}
