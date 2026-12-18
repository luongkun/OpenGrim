package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public record CP3(int x0, int xc, tW Vo, C0f Ul) {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public CP3(int x0, int xc, tW Vo, C0f Ul) {
      long var5 = a ^ 43913938009471L;
      super();
      Vo = Vo == null ? a<"T">(9163175954398670042L, var5) : Vo;
      Ul = Ul == null ? C0f.C : Ul;
      this.x0 = x0;
      this.xc = xc;
      this.Vo = Vo;
      this.Ul = Ul;
   }

   public static native CP3 N(int var0, int var1, tW var2);

   public static native CP3 g(int var0);

   public static native CP3 o(int var0, int var1);

   public static native CP3 f(int var0);

   public static native CP3 R(int var0, int var1);

   public static native CP3 a(int var0, int var1);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int x0();

   public native int xc();

   public native tW Vo();

   public native C0f Ul();

   static {
      Loader.initClass(CP3.class);
      _f0c933ce5b7fd9fe86f78fd2cb39a657();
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

   private static native void _f0c933ce5b7fd9fe86f78fd2cb39a657();
}
