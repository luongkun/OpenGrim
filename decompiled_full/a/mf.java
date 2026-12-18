package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class mf {
   private static c3 b;
   private static c3 U;
   public static int s;
   public static int L;
   public static int r;
   public static int M;
   public static int g;
   public static int m;
   public static int F;
   public static int K;
   public static int E;
   public static int k;
   public static int I;
   private static long a;
   private static Object[] c;
   private static String[] d;

   public static native void t(aH var0);

   private static native void D(Object[] var0);

   public static native byte[] t(int var0);

   public static boolean L() {
      long var0 = a ^ 125302127507194L;
      long var2 = var0 ^ 36728304706419L;
      return a<"Þ">(new Object[]{var2}, 7805917277603811104L, var0);
   }

   public static native long I(int var0);

   public static native boolean s(long var0, int var2, String var3);

   public static native long W(int var0, int var1, byte[] var2, int var3, int var4);

   public static native int[] a(int var0);

   public static native int[] h(int var0);

   public static native void m();

   public static native int[] E(int var0);

   static {
      Loader.initClass(mf.class);
      _4db49427410fea456f84ad966451510a();
   }

   private static native IllegalStateException a(IllegalStateException var0);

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

   private static native void _4db49427410fea456f84ad966451510a();
}
