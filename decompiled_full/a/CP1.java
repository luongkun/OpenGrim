package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class CP1 {
   private static AY[] F;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native int Y(Object var0);

   public static native long s(Object var0, int var1, byte[] var2);

   public static native long y(Object var0, int var1, int... var2);

   public static native long o(Object var0, int var1, float... var2);

   public static native long r(Object var0, int var1, CEb var2, int... var3);

   public static native long M(Object var0, int var1, CEb var2, float... var3);

   private static native byte[] Q(Object... var0);

   private static native byte[] h(Object... var0);

   public static void W(AY[] var0) {
      F = var0;
   }

   public static AY[] n() {
      return F;
   }

   static {
      Loader.initClass(CP1.class);
      _b23835546d4c3304637a00aa99284688();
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

   private static native void _b23835546d4c3304637a00aa99284688();
}
