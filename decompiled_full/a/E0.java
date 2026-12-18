package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public abstract class E0 {
   private boolean b;
   private boolean C;
   private long W;
   private static int[] K;
   private static long a;
   private static long d;
   private static Object[] f;
   private static String[] h;

   public E0() {
      long var1 = a ^ 32165196505131L;
      super();
      this.b = (boolean)((int)d);
   }

   public native String a();

   protected native String I(mz var1);

   native long B(Object[] var1);

   native void n(Object[] var1);

   public native boolean H();

   public native E0 Q(boolean var1);

   public native E0 x(boolean var1);

   public native boolean x();

   public native boolean q();

   public native boolean W();

   public abstract String J();

   public abstract String i();

   public abstract mz O();

   public static void j(int[] var0) {
      K = var0;
   }

   public static int[] T() {
      return K;
   }

   static {
      Loader.initClass(E0.class);
      _bc480f9faea2bf1e81faea64c7185260();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void b();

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

   private static native void _bc480f9faea2bf1e81faea64c7185260();
}
