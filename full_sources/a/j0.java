package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import native.Loader;

public class j0<T> {
   private final Map<String, CompletableFuture<T>> B = new ConcurrentHashMap<>();
   private final Map<String, T> e = new ConcurrentHashMap<>();
   private final AtomicInteger J = new AtomicInteger();
   private static String D;
   private static long a;
   private static String b;
   private static Object[] c;
   private static String[] d;

   public native CompletableFuture<T> c(String var1, Supplier<CompletableFuture<T>> var2);

   public native CompletableFuture<Void> x(Collection<String> var1, Function<String, CompletableFuture<T>> var2);

   public native T G(String var1);

   public native int k();

   public native void J(String var1, T var2);

   public native void O(Consumer<T> var1);

   private native CompletableFuture o(Object[] var1);

   public static void n(String var0) {
      D = var0;
   }

   public static String U() {
      return D;
   }

   static {
      Loader.initClass(j0.class);
      _3149cce60ab9b26ab17841070a5fae8d();
   }

   private static native Throwable a(Throwable var0);

   private static native String a(byte[] var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _3149cce60ab9b26ab17841070a5fae8d();
}
