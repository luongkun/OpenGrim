package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

class C0A {
   private float T;
   private float d;
   private float B;
   private float q;
   private IL P;
   private static long a;
   private static Object[] b;
   private static String[] c;

   private C0A(long var1) {
      var1 = a ^ var1;
      super();
      this.T = Float.NaN;
      this.d = Float.NaN;
      this.B = Float.NaN;
      this.q = Float.NaN;
      this.P = a<"o">(1132441932897612815L, var1);
   }

   private native IL Y(Object[] var1);

   private static native IL r(Object[] var0);

   static {
      Loader.initClass(C0A.class);
      _6a38d86fa3d71d4703c13be36b2f4806();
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

   private static native void _6a38d86fa3d71d4703c13be36b2f4806();
}
