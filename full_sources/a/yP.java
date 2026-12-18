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

public class yP extends yN {
   public static String N;
   private static o<yP> k;
   private final Au r;
   private static long a;
   private static String[] e;
   private static ConcurrentMap f;
   private static Map h;
   private static Object[] j;
   private static String[] m;

   public yP(yg<Au> var1) {
      long var2 = a ^ 73934455312679L;
      super(var1.EU(), var1.sL(), var1.v(), 960.0F, 540.0F);
      this.r = (Au)c<"y">(var1, 3832298839588032514L, var2);
      this.r.d(this::P);
      c<"y">(this, this.r.A, c<"y">(var1, 3832457393295957079L, var2), 3828410604401903546L, var2);
   }

   public static void k() {
      long var0 = a ^ 99866544089828L;
      c<"y">(k, -8150878875662595198L, var0);
   }

   @Override
   public void k(_F var1) {
      long var2 = a ^ 133553626415688L;
      c<"y">(this.r, 2760538531880065832L, var2);
      super.k(var1);
   }

   @Override
   public native double L();

   @Override
   protected native eX r();

   private static native yP x(long var0);

   static {
      Loader.initClass(yP.class);
      _57b3779bc3b86c7e9f5aae63f22df86f();
   }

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

   private static native void _57b3779bc3b86c7e9f5aae63f22df86f();
}
