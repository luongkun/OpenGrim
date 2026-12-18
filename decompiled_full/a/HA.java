package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class HA<T> {
   private final ExecutorService b;
   private final @Nullable T I;
   private @Nullable Future<T> m;
   private static int M;
   private static long a;
   private static Object[] c;
   private static String[] d;

   public HA(ExecutorService var1, @Nullable T var2) {
      this.b = Objects.requireNonNull(var1, null);
      this.I = (T)var2;
   }

   public static native ExecutorService r();

   public boolean f() {
      try {
         if (this.m != null) {
            return true;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return false;
   }

   public native void v(Callable<T> var1);

   public native @Nullable T s();

   public native void v();

   public static void N(int var0) {
      M = var0;
   }

   public static int Y() {
      return M;
   }

   public static int L() {
      int var0 = Y();
      return var0 == 0 ? 85 : 0;
   }

   static {
      Loader.initClass(HA.class);
      _c9939a8a3995239082323ef1fb0155cb();
   }

   private static native Exception a(Exception var0);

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

   private static native void _c9939a8a3995239082323ef1fb0155cb();
}
