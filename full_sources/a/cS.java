package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import native.Loader;

public record cS(CV qH, int VH, List<Integer> e9, String dp, double P1, double PI) {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public cS(CV qH, int VH, List<Integer> e9, String dp, double P1, double PI) {
      e9 = e9 == null ? List.of() : List.copyOf(e9);
      this.qH = qH;
      this.VH = VH;
      this.e9 = e9;
      this.dp = dp;
      this.P1 = P1;
      this.PI = PI;
   }

   public cS(CV var1, int var2, String var3, double var4, double var6) {
      this(var1, var2, List.of(), var3, var4, var6);
   }

   public static native cS B();

   public static native cS K(boolean var0);

   public static native cS D();

   public static native cS Q(boolean var0);

   public static native cS u(int var0);

   public static native cS t(int var0);

   public static native cS Q(List<Integer> var0);

   public static native cS p(double var0);

   public static native cS Q(double var0, double var2);

   public static native cS f(int var0);

   public native boolean v(cS var1);

   public native boolean T(AY var1);

   public native boolean z(AY var1);

   public native C0E F();

   public static native cS W(C0E var0);

   private native boolean o(AY var1);

   private native boolean c(AY var1);

   private native boolean f(AY var1);

   private native boolean G(AY var1);

   private native boolean X(AY var1);

   private native boolean b(AY var1);

   private native boolean s(AY var1);

   private native boolean C();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native CV qH();

   public native int VH();

   public native List<Integer> e9();

   public native String dp();

   public native double P1();

   public native double PI();

   static {
      Loader.initClass(cS.class);
      _fee0702914867feedb38757f470ad82f();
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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _fee0702914867feedb38757f470ad82f();
}
