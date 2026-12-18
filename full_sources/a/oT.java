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

public class oT {
   private final Pg E;
   private final CuF u;
   private static String[] S;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public native boolean j(Object var1, Priority var2, KR var3);

   @Generated
   public native Pg D();

   @Generated
   public native CuF i();

   @Generated
   public oT(Pg var1, CuF var2) {
      this.E = var1;
      this.u = var2;
   }

   public static void M(String[] var0) {
      S = var0;
   }

   public static String[] g() {
      return S;
   }

   static {
      Loader.initClass(oT.class);
      _ee9a11601eb0941d385ce89b1478234b();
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

   private static native void _ee9a11601eb0941d385ce89b1478234b();
}
