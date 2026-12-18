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
import java.util.function.Consumer;
import native.Loader;

public class NM extends Nu<DE> implements mM {
   private static long b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] j;
   private static String[] k;

   public NM(p_ var1) {
      super(var1, D, DE::new);
   }

   @Override
   public native CompletableFuture<L6<DE>> D(int[] var1, C0E var2);

   @Override
   public native CompletableFuture<Void> J();

   @Override
   public native CompletableFuture<Boolean> c(String var1);

   @Override
   public native void I(Consumer<dg> var1);

   static {
      Loader.initClass(NM.class);
      _6bf30ea542154bac7878ffb477432a62();
   }

   private static native Pl b(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _6bf30ea542154bac7878ffb477432a62();
}
