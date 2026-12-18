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
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import native.Loader;

public class C0L implements Ak {
   private final p_ E;
   private static boolean b;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public C0L(p_ var1) {
      this.E = Objects.requireNonNull(var1, null);
   }

   @Override
   public native CompletableFuture<Void> Q();

   @Override
   public native CompletableFuture<bl> H(OK var1);

   @Override
   public native CompletableFuture<bl> i(List<Q9> var1);

   @Override
   public native CompletableFuture<Boolean> A(String var1);

   @Override
   public native CompletableFuture<Boolean> R(String var1);

   @Override
   public native CompletableFuture<Boolean> O(String var1);

   @Override
   public native CompletableFuture<Boolean> X(String var1);

   @Override
   public native CompletableFuture<Boolean> F(String var1);

   @Override
   public native CompletableFuture<Boolean> B(String var1);

   @Override
   public native CompletableFuture<Boolean> Q(String var1);

   @Override
   public native CompletableFuture<Boolean> C(boolean var1);

   @Override
   public native void P(Consumer<CEr> var1);

   private native CompletableFuture n(Object[] var1);

   private native CompletableFuture z(Object[] var1);

   public static void W(boolean var0) {
      b = var0;
   }

   public static boolean S() {
      return b;
   }

   public static boolean j() {
      boolean var0 = S();
      return !var0;
   }

   static {
      Loader.initClass(C0L.class);
      _80891522df4c2439668307964237c0a2();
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

   private static native void _80891522df4c2439668307964237c0a2();
}
