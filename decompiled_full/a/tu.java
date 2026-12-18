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

public class tu implements K8 {
   private float T;
   private float l;
   private float u;
   private float O;
   private float x;
   private float e;
   private float B;
   private float F;
   private float A;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   @Override
   public native void f(C0E var1);

   @Override
   public native C0E Z();

   @Generated
   public native float t();

   @Generated
   public native float T();

   @Generated
   public native float a();

   @Generated
   public native float R();

   @Generated
   public native float v();

   @Generated
   public native float V();

   @Generated
   public native float u();

   @Generated
   public native float Q();

   @Generated
   public native float c();

   @Generated
   public tu() {
   }

   @Generated
   public tu(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.T = var1;
      this.l = var2;
      this.u = var3;
      this.O = var4;
      this.x = var5;
      this.e = var6;
      this.B = var7;
      this.F = var8;
      this.A = var9;
   }

   static {
      Loader.initClass(tu.class);
      _a09ff167e716f7db8c32d21e833b898d();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _a09ff167e716f7db8c32d21e833b898d();
}
