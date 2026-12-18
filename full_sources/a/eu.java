package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class eu {
   private final int I;
   private final boolean S;
   private final zO y;
   private fS r;
   private boolean f;
   private boolean j;
   private String p;
   private static String[] D;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] g;

   public static native eu B(int var0, boolean var1, zO var2);

   private eu(int var1, boolean var2, long var3, zO var5) {
      var3 = a ^ var3;
      super();
      this.r = b<"À">(-2112030552296876874L, var3);
      this.f = (boolean)1;
      this.p = "This feature is not supported with Stream Proof".toString();
      this.I = var1;
      this.S = var2;
      this.y = var5;
   }

   @Generated
   public native int j();

   @Generated
   public native boolean d();

   @Generated
   public native zO v();

   @Generated
   public native fS k();

   @Generated
   public native boolean K();

   @Generated
   public native boolean M();

   @Generated
   public native String S();

   @Generated
   public native eu E(fS var1);

   @Generated
   public native eu A(boolean var1);

   @Generated
   public native eu Y(boolean var1);

   @Generated
   public native eu G(String var1);

   public static void R(String[] var0) {
      D = var0;
   }

   public static String[] m() {
      return D;
   }

   static {
      Loader.initClass(eu.class);
      _73b56713a30cc90887969f6902bcc37b();
   }

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _73b56713a30cc90887969f6902bcc37b();
}
