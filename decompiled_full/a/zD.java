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
import native.Loader;

public class zD {
   private static long K;
   private final long J;
   private long d;
   private static String q;
   private static long a;
   private static long b;
   private static long[] c;
   private static ConcurrentMap e;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   private zD(long var1, long var3) {
      var3 = a ^ var3;
      super();
      this.d = a<"z">(3515, 4077685054125536139L ^ var3);
      this.J = var1;
   }

   public static native zD h(long var0);

   public native boolean k();

   public boolean X() {
      long var1 = a ^ 97058392511399L;
      long var3 = var1 ^ 95051181427328L;
      long var5 = var1 ^ 21318295953278L;
      this.s(new Object[]{var3});
      long var10000 = this.d;
      Object[] var10003 = new Object[]{null, var5};
      var10003[0] = var10000;
      return b<"I">(var10003, -1977602034968812667L, var1);
   }

   public native int c();

   public native void G();

   private native long s(Object[] var1);

   private static boolean O(Object[] var0) {
      long var3 = (Long)var0[1];
      long var1 = (Long)var0[0];
      var3 = a ^ var3;
      String var5 = b<"I">(925657238390231869L, var3);

      try {
         long var8;
         int var10000 = (var8 = (var1 >>> (int)b & 1L) - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
         if (var5 == null) {
            return (boolean)var10000;
         }

         if (var10000) {
            return true;
         }
      } catch (Pl var6) {
         throw b<"I">(var6, 926580072174296627L, var3);
      }

      return false;
   }

   public static void n(String var0) {
      q = var0;
   }

   public static String N() {
      return q;
   }

   static {
      Loader.initClass(zD.class);
      _1fc6325cdc62f9a1fcf4ae34d29351f8();
   }

   private static native Pl a(Pl var0);

   private static native long a(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _1fc6325cdc62f9a1fcf4ae34d29351f8();
}
