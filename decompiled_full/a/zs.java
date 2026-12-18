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

public class zs extends zB {
   private final aZ D;
   private final aZ y;
   private final aZ m;
   private final aZ Y;
   private boolean n;
   private static long a;
   private static String b;
   private static long[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static long g;
   private static Object[] h;
   private static String[] i;

   public zs() {
      long var1 = a ^ 98570687007814L;
      super();
      this.D = b<"Ñ">(1411436743922344886L, var1);
      this.y = b<"Ñ">(1411436743922344886L, var1);
      this.m = b<"Ñ">(1411436743922344886L, var1);
      this.Y = b<"Ñ">(1411436743922344886L, var1);
      this.n = (boolean)a<"d">(17346, 6139933197820219431L ^ var1);
   }

   @Override
   public native Se U(Tc var1, Yc var2);

   @Override
   public native Se Q(Tc var1, Ym var2);

   @Override
   public native void F();

   private native Se d(Object[] var1);

   private native Se X(Object[] var1);

   private native void L(Object[] var1);

   private native void P(Object[] var1);

   private native boolean r(Object[] var1);

   private native boolean K(Object[] var1);

   private native boolean l(Object[] var1);

   private native boolean h(Object[] var1);

   private native void A(Object[] var1);

   static {
      Loader.initClass(zs.class);
      _1231949df270c91340e96c528034201d();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _1231949df270c91340e96c528034201d();
}
