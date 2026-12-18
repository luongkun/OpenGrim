package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import native.Loader;

public class QX {
   private final List<String> x;
   private String G;
   private final List<C0Q<?>> N;
   private final List<le> R;
   private boolean L;
   private CNi p;
   private static int[] Z;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   private QX(long var1, String var3) {
      var1 = a ^ var1;
      super();
      this.x = new ArrayList<>();
      this.G = "";
      this.N = new ArrayList<>();
      this.R = new ArrayList<>();
      this.L = (boolean)a<"y">(4128, 3405362498109164883L ^ var1);
      this.x.add(var3);
   }

   public static native QX E(String var0);

   public static native QX l(String var0, Consumer<QX> var1);

   public native QX o(String... var1);

   public native QX x(String var1);

   public native <T> QX u(String var1, Consumer<CFz<T>> var2);

   public native QX M(le var1);

   public native QX b();

   public native QX Y(CNi var1);

   public native le t();

   public static void m(int[] var0) {
      Z = var0;
   }

   public static int[] L() {
      return Z;
   }

   static {
      Loader.initClass(QX.class);
      _9e22d2b643ef0e0e608527f82e953c94();
   }

   private static native IllegalStateException a(IllegalStateException var0);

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

   private static native void _9e22d2b643ef0e0e608527f82e953c94();
}
