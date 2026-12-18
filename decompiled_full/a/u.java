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

public class u extends h implements K8 {
   int[] W;
   int[] d;
   private static long c;
   private static String[] h;
   private static ConcurrentMap j;
   private static Map m;
   private static Object[] p;
   private static String[] q;

   public u() {
   }

   public u(int[] var1, int[] var2, int[] var3, cU var4, cU var5, boolean var6, float var7, boolean var8, boolean var9, boolean var10, tu var11, tu var12) {
      super(var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
      this.W = var1;
      this.d = var2;
   }

   @Override
   public native boolean F();

   @Override
   public native void f(C0E var1);

   @Override
   public native C0E Z();

   @Generated
   @Override
   public native int[] K();

   @Generated
   public native int[] x();

   @Generated
   public native u o(int[] var1);

   @Generated
   public native u w(int[] var1);

   static {
      Loader.initClass(u.class);
      _6dac753b366bfe040ebdfbb1d400540b();
   }

   private static native Pl b(Pl var0);

   private static native String b(byte[] var0);

   private static native String b(int var0, long var1);

   private static native String b(int var0, long var1, String var3, int var4, long var5);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int i(long var0, long var2);

   private static native void b();

   private static native Class j(long var0, long var2);

   private static native Field e(Class var0, String var1, Class var2);

   private static native Field f(Class var0, String var1, Class var2);

   private static native Field k(long var0, long var2);

   private static native Method e(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method f(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method l(long var0, long var2);

   private static native MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite e(Lookup var0, String var1, MethodType var2);

   private static native void _6dac753b366bfe040ebdfbb1d400540b();
}
