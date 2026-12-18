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
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public abstract class xk extends xr {
   private int[] V;
   private static int[] v;
   private static long c;
   private static long[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static Object[] j;
   private static String[] k;

   protected xk(N9 var1) {
      this.V = var1.k();
   }

   public abstract C_ t(xC var1);

   public static native List<xk> o();

   protected final native bA I();

   protected final native jW g(bA var1);

   @Generated
   public native int[] B();

   public static void R(int[] var0) {
      v = var0;
   }

   public static int[] V() {
      return v;
   }

   static {
      Loader.initClass(xk.class);
      _32047554bcad52b6f41cce7ed67650b5();
   }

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _32047554bcad52b6f41cce7ed67650b5();
}
