package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class nX {
   private static String[] s;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native boolean L(i9 var0, i9 var1);

   public static boolean g(i9 var0, i9 var1) {
      long var2 = a ^ 59993048937511L;
      long var4 = var2 ^ 87659493862742L;
      Object[] var10005 = new Object[]{null, null, null, var4};
      var10005[2] = true;
      var10005[1] = var1;
      var10005[0] = var0;
      return q(var10005);
   }

   private static native boolean q(Object[] var0);

   public static void u(String[] var0) {
      s = var0;
   }

   public static String[] w() {
      return s;
   }

   static {
      Loader.initClass(nX.class);
      _a0d66f01cdce5fc03ffe05ac0393e386();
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

   private static native void _a0d66f01cdce5fc03ffe05ac0393e386();
}
