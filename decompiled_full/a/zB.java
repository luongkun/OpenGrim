package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import lombok.Generated;
import native.Loader;

public abstract class zB {
   protected boolean L;
   private static boolean F;
   private static long c;
   private static long k;
   private static Object[] w;
   private static String[] x;

   public zB() {
      long var1 = c ^ 108525814768535L;
      super();
      this.L = (boolean)((int)k);
   }

   public native Se u(Tc var1);

   public native Se Q(Tc var1, Ym var2);

   public native Se u(Tc var1, Yo var2);

   public native Se U(Tc var1, Yc var2);

   public native void W(Tc var1);

   public native void k(Tc var1);

   public native void F();

   @Generated
   public native boolean K();

   @Generated
   public native zB f(boolean var1);

   public static void m(boolean var0) {
      F = var0;
   }

   public static boolean n() {
      return F;
   }

   public static boolean X() {
      boolean var0 = n();
      return !var0;
   }

   static {
      Loader.initClass(zB.class);
      _d238ad8ee14b56f828ea040665fede4d();
   }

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

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _d238ad8ee14b56f828ea040665fede4d();
}
