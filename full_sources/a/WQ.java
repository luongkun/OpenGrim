package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class WQ {
   private double X;
   private double l;
   private boolean x;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   public WQ() {
      long var1 = a ^ 32034423835468L;
      super();
      this.X = Double.NaN;
      this.x = (boolean)((int)b);
   }

   public native void K(double var1, boolean var3, boolean var4);

   public native void u();

   public native boolean r();

   public native boolean l(double var1, boolean var3);

   public native void v();

   static {
      Loader.initClass(WQ.class);
      _9d5ec3fcc5b61da4ad9efdae5a51ef1b();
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

   private static native void _9d5ec3fcc5b61da4ad9efdae5a51ef1b();
}
