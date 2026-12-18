package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Kq {
   public static float s;
   public static float y;
   public static float K;
   private static float e;
   private static float t;
   private static double L;
   private static double j;
   private static double q;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native float n(il var0, zr var1, mz var2);

   public static native float B(il var0, zr var1, mz var2, boolean var3, wX var4);

   public static native float t(il var0, zr var1, mz var2);

   public static native float w(il var0, zr var1, mz var2);

   public static native float b(FA var0);

   public static native float s(float var0);

   static native float k(Object[] var0);

   private static native boolean A(Object[] var0);

   static {
      Loader.initClass(Kq.class);
      _864b35ab9a30044c895bb3f0e773ef69();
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

   private static native void _864b35ab9a30044c895bb3f0e773ef69();
}
