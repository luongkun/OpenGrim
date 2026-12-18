package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class l4 {
   private static float c;
   private static float w;
   private static float a;
   public static float N;
   private static float e;
   private static double y;
   private static double T;
   private static double C;
   private static double v;
   private static double i;
   private static double M;
   private static double q;
   private static long b;
   private static Object[] d;
   private static String[] f;

   public static native float c(CEs var0, SI var1);

   private static native float J(Object[] var0);

   public static native boolean d(CEs var0);

   static native boolean U(Object[] var0);

   public static native boolean K(CEs var0, SI var1, boolean var2, boolean var3);

   static native boolean F(Object[] var0);

   public static native boolean H(CEs var0, SI var1, boolean var2);

   static native boolean Y(Object[] var0);

   static native float t(Object[] var0);

   static native float m(Object[] var0);

   static native float V(Object[] var0);

   static native float S(Object[] var0);

   static {
      Loader.initClass(l4.class);
      _70b70eb8f95fc213cf065bbd07c44cce();
   }

   private static native Pl a(Pl var0);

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

   private static native void _70b70eb8f95fc213cf065bbd07c44cce();
}
