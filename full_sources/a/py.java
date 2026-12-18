package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import native.Loader;

public class py implements T8 {
   private final p_ b;
   private static int[] n;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public py(p_ var1) {
      this.b = Objects.requireNonNull(var1, null);
   }

   @Override
   public native CompletableFuture<Void> p();

   @Override
   public native CompletableFuture<bj> e(w3 var1);

   @Override
   public native CompletableFuture<L6<HB>> B(wf var1);

   @Override
   public native CompletableFuture<L6<HB>> g(int[] var1, wf var2);

   @Override
   public native CompletableFuture<Boolean> p(int[] var1);

   @Override
   public native CompletableFuture<L6<HB>> A(int[] var1);

   @Override
   public native CompletableFuture<HB> o(int[] var1);

   @Override
   public native CompletableFuture<L6<HB>> N(int[] var1);

   @Override
   public native CompletableFuture<L6<HB>> w(int[] var1);

   @Override
   public native CompletableFuture<L6<HB>> n(int[] var1);

   @Override
   public native CompletableFuture<Boolean> v(int[] var1);

   @Override
   public native CompletableFuture<Boolean> P();

   @Override
   public native void C(Consumer<Dy<HS>> var1);

   private native CompletableFuture g(Object[] var1);

   public static void Z(int[] var0) {
      n = var0;
   }

   public static native int[] c();

   static {
      Loader.initClass(py.class);
      _17619252490f5305305e887d59ffa19e();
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

   private static native void _17619252490f5305305e887d59ffa19e();
}
