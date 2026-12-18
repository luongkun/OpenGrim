package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class rk {
   private VY I;
   private int H;
   private int x;
   private int B;
   private double s = 1000000.0;
   private int b;
   private static int[] w;
   private static long a;
   private static long c;
   private static Object[] d;
   private static String[] e;

   public void v() {
      long var1 = a ^ 129517240176536L;
      this.I = null;
      this.s = 1000000.0;
      this.b = (int)c;
   }

   public void E(VY var1, int var2, int var3, int var4, double var5, int var7) {
      this.I = var1;
      this.H = var2;
      this.x = var3;
      this.B = var4;
      this.s = var5;
      this.b = var7;
   }

   public native boolean Z();

   public native VY q();

   public native int R();

   public native int d();

   public native int c();

   public native double L();

   public native int J();

   public static void x(int[] var0) {
      w = var0;
   }

   public static int[] s() {
      return w;
   }

   static {
      Loader.initClass(rk.class);
      _9ff189a2e7854b1ad1f105588280f9c3();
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

   private static native void _9ff189a2e7854b1ad1f105588280f9c3();
}
