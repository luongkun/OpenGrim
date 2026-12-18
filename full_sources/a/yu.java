package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class yu extends yN {
   public static String F;
   private static o<yu> r;
   private final Qx U;
   private final IF f;
   private static long a;
   private static String[] e;
   private static ConcurrentMap h;
   private static Map j;
   private static long[] k;
   private static ConcurrentMap m;
   private static Map n;
   private static Object[] u;
   private static String[] v;

   public yu(yg<Qx> var1) {
      long var2 = a ^ 105602709007518L;
      super(var1.EU(), var1.sL(), var1.v(), 0.0F, 0.0F);
      this.U = (Qx)e<"Û">(var1, -1903199386348142328L, var2);
      this.f = e<"Û">(var1, -1906250710508808898L, var2);
   }

   public static native boolean v();

   static native float Y(Object[] var0);

   static native void P(long var0, String var2);

   static native @Nullable String g(long var0, char var2);

   @Override
   public native double L();

   @Override
   protected native eX r();

   @Override
   public void k(_F var1) {
      long var2 = a ^ 90766030204752L;
      e<"Û">(this.U, 2758083287422063320L, var2);
      super.k(var1);
   }

   @Override
   public void U() {
      long var1 = a ^ 40692544864278L;
      e<"Û">(this, 5261556871861579545L, var1);
      super.U();
   }

   @Override
   public native void Q();

   @Override
   public native boolean c(TT var1);

   private static native @Nullable qv w(Object[] var0);

   private static native Object t(Object[] var0);

   private static native yu c(short var0, int var1, char var2);

   static {
      Loader.initClass(yu.class);
      _1fd55d1ef2aaf1e304fd0307cd99ece8();
   }

   private static native Pl a(Pl var0);

   private static native String b(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int c(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite e(Lookup var0, String var1, MethodType var2);

   private static native void _1fd55d1ef2aaf1e304fd0307cd99ece8();
}
