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

public class tF implements CJf {
   private String w;
   private int T;
   private boolean n;
   private boolean r;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] h;
   private static String[] i;

   @Override
   public native void f(C0E var1);

   @Override
   public native C0E Z();

   public tF(String var1, int var2, boolean var3) {
      this(var1, var2, var3, false);
   }

   public tF(String var1, int var2, boolean var3, boolean var4) {
      this.w = var1;
      this.T = var2;
      this.n = var3;
      this.r = var4;
   }

   public tF(CNg var1, int var2, boolean var3) {
      this(var1.O().toString(), var2, var3);
   }

   public tF(CNg var1, int var2, boolean var3, boolean var4) {
      this(var1.O().toString(), var2, var3, var4);
   }

   @Override
   public native boolean H(Pg var1);

   @Generated
   public native String d();

   @Generated
   public native int w();

   @Generated
   public native boolean E();

   @Generated
   public native boolean M();

   @Generated
   public native void c(String var1);

   @Generated
   public native void Z(int var1);

   @Generated
   public native void R(boolean var1);

   @Generated
   public native void A(boolean var1);

   @Generated
   @Override
   public native boolean equals(Object var1);

   @Generated
   protected native boolean B(Object var1);

   @Generated
   @Override
   public native int hashCode();

   @Generated
   @Override
   public native String toString();

   @Generated
   public tF() {
   }

   static {
      Loader.initClass(tF.class);
      _d8ae9cf14a2051446c70f4b6cc79855b();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void a();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _d8ae9cf14a2051446c70f4b6cc79855b();
}
