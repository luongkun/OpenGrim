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

public class yH {
   private byte[] x;
   private int W;
   private static int Q;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public yH() {
      long var1 = a ^ 120274447379479L;
      super();
      this.x = new byte[a<"w">(9122, 5033686856760637483L ^ var1)];
   }

   public native void C(int var1);

   public native void i(boolean var1);

   public native void u(int var1);

   public native void V(long var1);

   public native void o(double var1);

   public native void V(String var1);

   public native void A(int[] var1);

   public native void M(@Nullable String var1);

   public native void p(int @Nullable [] var1);

   public native void r(int var1);

   public native byte[] Q();

   private native void a(Object[] var1);

   public static void K(int var0) {
      Q = var0;
   }

   public static int Z() {
      return Q;
   }

   public static int H() {
      int var0 = Z();
      return var0 == 0 ? 104 : 0;
   }

   static {
      Loader.initClass(yH.class);
      _b1819f40a10ab9f6aeeef7b6ef2d2d24();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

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

   private static native void _b1819f40a10ab9f6aeeef7b6ef2d2d24();
}
