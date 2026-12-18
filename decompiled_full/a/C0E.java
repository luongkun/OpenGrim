package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import native.Loader;
import org.jspecify.annotations.Nullable;

public non-sealed class C0E extends CJQ {
   private final Map<String, CJQ> C = new LinkedHashMap<>();
   private static AY[] O;
   private static long a;
   private static Object[] e;
   private static String[] f;

   public native C0E O();

   public native void w(String var1, @Nullable CJQ var2);

   public native void R(String var1, @Nullable String var2);

   public native void n(String var1, @Nullable Number var2);

   public native void z(String var1, @Nullable Boolean var2);

   public native Set<Entry<String, CJQ>> O();

   public native boolean M(String var1);

   public native @Nullable CJQ k(String var1);

   public native @Nullable CJG R(String var1);

   public native @Nullable C0E Q(String var1);

   public native int r();

   public native boolean J();

   @Override
   public native boolean equals(Object var1);

   @Override
   public native int hashCode();

   public static void t(AY[] var0) {
      O = var0;
   }

   public static AY[] F() {
      return O;
   }

   static {
      Loader.initClass(C0E.class);
      _7e814c0e5ec5804252ad9aa93d56ab97();
   }

   private static native Pl a(Pl var0);

   private static native int e(long var0, long var2);

   private static native void d();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _7e814c0e5ec5804252ad9aa93d56ab97();
}
