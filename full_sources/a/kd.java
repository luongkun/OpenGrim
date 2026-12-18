package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class kd {
   private static AY[] H;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native @Nullable CJQ v(C0E var0, String var1);

   public static native String X(C0E var0, String var1);

   public static native String q(C0E var0, String var1, String var2);

   public static native C0E X(C0E var0, String var1);

   public static native int[] O(C0E var0, String var1);

   public static native int[] C(C0E var0, String var1);

   public static native int q(C0E var0, String var1, int var2);

   public static native int X(C0E var0, String var1, int var2);

   public static native Integer v(C0E var0, String var1);

   public static native Long p(C0E var0, String var1);

   public static native long u(C0E var0, String var1, long var2);

   public static native float L(C0E var0, String var1);

   public static native float N(C0E var0, String var1, float var2);

   public static native double R(C0E var0, String var1);

   public static native double U(C0E var0, String var1, double var2);

   public static native boolean y(C0E var0, String var1, boolean var2);

   public static native <T> List<T> l(List<T> var0);

   public static native UUID f(C0E var0, String var1);

   public static native UUID e(String var0);

   public static native <E extends Enum<E>> E S(C0E var0, String var1, E var2);

   public static native <E extends Enum<E>> E x(C0E var0, String var1, Class<E> var2, E var3);

   public static native CJG l(Collection<Integer> var0);

   public static native CJG E(int[] var0);

   public static native CJG Q(Collection<String> var0);

   public static void V(AY[] var0) {
      H = var0;
   }

   public static AY[] J() {
      return H;
   }

   static {
      Loader.initClass(kd.class);
      _324502759ebdbe81c050074a7f4d6870();
   }

   private static native RuntimeException a(RuntimeException var0);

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

   private static native void _324502759ebdbe81c050074a7f4d6870();
}
