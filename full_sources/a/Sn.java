package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Sn {
   private final int x;
   private final int D;
   private final int K;
   private final int a;
   private final boolean i;
   private static int[] W;
   private static long b;
   private static Object[] c;
   private static String[] d;

   Sn(int var1, int var2, int var3, int var4, boolean var5) {
      this.x = var1;
      this.D = var2;
      this.K = var3;
      this.a = var4;
      this.i = var5;
   }

   native int h(Object[] var1);

   native int G(Object[] var1);

   native int L(Object[] var1);

   native int M(Object[] var1);

   native boolean r(Object[] var1);

   native boolean v(Object[] var1);

   public static void U(int[] var0) {
      W = var0;
   }

   public static int[] F() {
      return W;
   }

   static {
      Loader.initClass(Sn.class);
      _2dd375702304c214fae7029cb44e0564();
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

   private static native void _2dd375702304c214fae7029cb44e0564();
}
