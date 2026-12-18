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
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class H9 {
   private static AtomicBoolean e;
   private static volatile @Nullable Consumer<Throwable> y;
   private static Set<d5> J;
   private static int p;
   private static volatile jy B;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   static native void S(Object[] var0);

   public static native void A();

   public static native void Z(Consumer<Throwable> var0);

   public static native void p(long var0, Throwable var2);

   public static native void y(Throwable var0);

   public static native Throwable x(int var0, Throwable var1);

   private static native String w(Object[] var0);

   public static native Throwable z(int var0, Throwable var1);

   public static native boolean S(Throwable var0);

   public static native Throwable p(Throwable var0);

   public static native Throwable V(Throwable var0);

   private static native @Nullable Nw N(Object[] var0);

   private static native List O(Object[] var0);

   private static native String K(Object[] var0);

   private static native String M(Object[] var0);

   private static native String s(Object[] var0);

   static {
      Loader.initClass(H9.class);
      _15779fa24b141fc6f85c7a220f122445();
   }

   private static native Throwable a(Throwable var0);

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

   private static native void _15779fa24b141fc6f85c7a220f122445();
}
