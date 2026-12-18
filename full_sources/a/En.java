package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import native.Loader;

public class En {
   private KR a;
   private List<oV> A;
   private Map<gX, oT> z;
   private yk u;
   private oV H;
   private boolean S;
   private boolean F;
   private boolean b;
   private boolean R;
   private static boolean l;
   private static long c;
   private static long d;
   private static Object[] e;
   private static String[] f;

   public native void K();

   public native void g();

   @Generated
   public native KR H();

   @Generated
   public native List<oV> q();

   @Generated
   public native Map<gX, oT> B();

   @Generated
   public native yk G();

   @Generated
   public native oV l();

   @Generated
   public native boolean s();

   @Generated
   public native boolean h();

   @Generated
   public native boolean e();

   @Generated
   public native boolean k();

   @Generated
   public native void J(KR var1);

   @Generated
   public native void s(List<oV> var1);

   @Generated
   public native void h(Map<gX, oT> var1);

   @Generated
   public native void u(yk var1);

   @Generated
   public native void E(oV var1);

   @Generated
   public native void M(boolean var1);

   @Generated
   public native void q(boolean var1);

   @Generated
   public native void N(boolean var1);

   @Generated
   public native void P(boolean var1);

   public static void m(boolean var0) {
      l = var0;
   }

   public static native boolean b();

   public static boolean U() {
      boolean var0 = b();
      return !var0;
   }

   static {
      Loader.initClass(En.class);
      _2edb0eb9e3cdd56adae561c77d1f0eb5();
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

   private static native void _2edb0eb9e3cdd56adae561c77d1f0eb5();
}
