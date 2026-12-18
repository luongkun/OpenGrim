package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import native.Loader;

public class Dk implements Bp {
   private final p_ m;
   private static int j;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public Dk(p_ var1) {
      this.m = Objects.requireNonNull(var1, null);
   }

   @Override
   public native CompletableFuture<Void> p();

   @Override
   public native CompletableFuture<c> T();

   @Override
   public native CompletableFuture<c> W(_v var1, int[] var2, int[] var3);

   @Override
   public native CompletableFuture<c> k(_v var1);

   @Override
   public native CompletableFuture<Mt> g(List<nk> var1);

   @Override
   public native CompletableFuture<Void> a(String var1, UUID var2, String var3);

   @Override
   public native void R();

   @Override
   public native void T(Consumer<fg> var1);

   @Override
   public native void Q(Consumer<W8> var1);

   public static void f(int var0) {
      j = var0;
   }

   public static native int b();

   public static int s() {
      int var0 = b();
      return var0 == 0 ? 56 : 0;
   }

   static {
      Loader.initClass(Dk.class);
      _0957bc84dd11c633b28969ce17541c52();
   }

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

   private static native void _0957bc84dd11c633b28969ce17541c52();
}
