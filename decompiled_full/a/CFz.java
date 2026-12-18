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
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;
import native.Loader;

public class CFz<T> {
   private final String W;
   private boolean G;
   private boolean m;
   private v8 L;
   private Supplier<? extends Collection<String>> E;
   public static v8 Q;
   public static v8 Y;
   private static v8 C;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] h;
   private static String[] i;

   private CFz(long var1, String var3) {
      var1 = a ^ var1;
      super();
      this.G = (boolean)b<"u">(6646, 8931482421097163609L ^ var1);
      this.m = (boolean)b<"u">(29787, 4106496237377160949L ^ var1);
      this.W = var3;
   }

   public static native <T> CFz<T> a(String var0);

   public native CFz<T> o();

   public native CFz<T> H();

   public native CFz<T> N(v8 var1);

   public native CFz<T> m(String... var1);

   public native CFz<T> O(List<String> var1);

   public native CFz<T> m(Supplier<? extends Collection<String>> var1);

   public native CFz<T> G(String... var1);

   public native C0Q<T> O();

   public static native List<String> P();

   private static native String v(Object[] var0);

   static {
      Loader.initClass(CFz.class);
      _b42fdb6b657088d948c20ba85e3ca975();
   }

   private static native NumberFormatException a(NumberFormatException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _b42fdb6b657088d948c20ba85e3ca975();
}
