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

public class cU implements K8 {
   private float M;
   private float h;
   private static int[] X;
   private static Object[] a;
   private static String[] b;

   public native eX C();

   public native cU x();

   @Override
   public native void f(C0E var1);

   @Override
   public native C0E Z();

   @Generated
   public native float T();

   @Generated
   public native float y();

   @Generated
   public native cU P(float var1);

   @Generated
   public native cU y(float var1);

   @Generated
   public cU() {
   }

   @Generated
   public cU(float var1, float var2) {
      this.M = var1;
      this.h = var2;
   }

   public static void p(int[] var0) {
      X = var0;
   }

   public static int[] r() {
      return X;
   }

   static {
      Loader.initClass(cU.class);
      _0e97003644ced3a742aa60b5503e1263();
   }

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _0e97003644ced3a742aa60b5503e1263();
}
