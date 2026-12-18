package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class nB {
   static int v;
   static int o;
   static int C;
   static int g;
   private final int L;
   private final x5 w;
   private boolean r;
   private static long a;
   private static Object[] b;
   private static String[] c;

   nB(int var1, x5 var2) {
      this.L = var1;
      this.w = var2;
   }

   native int e(Object[] var1);

   native String i(Object[] var1);

   native String u(Object[] var1);

   native boolean Y(Object[] var1);

   boolean t(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      int[] var4 = a<"Q">(6457554014734492887L, var2);

      try {
         boolean var10000 = this.w instanceof ou;
         if (var4 == null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (Pl var5) {
         throw a<"Q">(var5, 6456604429140052356L, var2);
      }

      return false;
   }

   native int w();

   native int X();

   native boolean n(Object[] var1);

   native float g(Object[] var1);

   native boolean q(Object[] var1);

   native void A(Object[] var1);

   native int d();

   native boolean O(Object[] var1);

   native x5 S(Object[] var1);

   static {
      Loader.initClass(nB.class);
      _50d154d18cf1d0e4cac351b654225596();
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

   private static native void _50d154d18cf1d0e4cac351b654225596();
}
