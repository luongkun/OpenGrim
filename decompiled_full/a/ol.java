package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class ol {
   private static String J;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public static native void X(Throwable var0);

   public static native <T> Function<Throwable, T> y(@Nullable T var0);

   public static native <T> Function<Throwable, T> N(@Nullable T var0, String var1);

   public static native Function<Throwable, Void> B(String var0);

   public static native <T> CompletableFuture<T> E(CompletableFuture<? extends L6<? extends T>> var0);

   public static native CompletableFuture<Boolean> G(CompletableFuture<? extends L6<?>> var0);

   public static native void d(L6<?> var0);

   public static native void W();

   public static native String X(Throwable var0);

   public static native void v(int var0);

   private static native Throwable d(Object[] var0);

   public static native void c(String var0);

   public static String t() {
      return J;
   }

   static {
      Loader.initClass(ol.class);
      _71759a5ac11439a1f0a74da3fcb20e53();
   }

   private static native VJ a(VJ var0);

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

   private static native void _71759a5ac11439a1f0a74da3fcb20e53();
}
