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

public class yJ extends yN {
   public static String e;
   private static o<yJ> m;
   private static float n;
   private final ru L;
   private final IF U;
   private boolean v;
   private static long a;
   private static String[] f;
   private static ConcurrentMap h;
   private static Map j;
   private static long[] k;
   private static ConcurrentMap r;
   private static Map u;
   private static Object[] y;
   private static String[] A;

   public yJ(yg<ru> var1) {
      long var2 = a ^ 25322625871885L;
      long var4 = var2 ^ 72389711582538L;
      super(var1.EU(), var1.sL(), var1.v(), 978.0F, 708.0F);
      this.L = (ru)e<"Þ">(var1, 7888641768982022587L, var2);
      this.U = e<"Þ">(var1, 7883275479901115092L, var2);
      this.L.f(this::M);
      e<"Þ">(this, this.L.j, e<"Þ">(var1, 7881667036472764308L, var2), 7882637657897743299L, var2);
   }

   public static native boolean Y();

   public native ru s();

   @Override
   public native void T();

   @Override
   public native void Q();

   @Override
   public void k(_F var1) {
      long var2 = a ^ 11192188205871L;
      e<"Þ">(this.L, 2757897915296643728L, var2);
      super.k(var1);
   }

   @Override
   public void U() {
      long var1 = a ^ 138136989766761L;
      e<"Þ">(this, 5268923399519466666L, var1);
      super.U();
   }

   @Override
   public native boolean c(TT var1);

   private native void M(long var1);

   private static native @Nullable Il u(Object[] var0);

   public static native yJ o(gF var0, Fv var1);

   static {
      Loader.initClass(yJ.class);
      _e63135c882146daef9d46dd4903992d8();
   }

   private static native Pl a(Pl var0);

   private static native String b(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int c(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite e(Lookup var0, String var1, MethodType var2);

   private static native void _e63135c882146daef9d46dd4903992d8();
}
