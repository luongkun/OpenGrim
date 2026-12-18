package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public enum d7 {
   x,
   B,
   I,
   Z,
   K,
   N,
   r;

   private final double g;
   private final boolean u;
   private final String y;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;

   d7(double var3, boolean var5, String var6) {
      this.g = var3;
      this.u = var5;
      this.y = var6;
   }

   public double t() {
      return this.g;
   }

   public native String c();

   public boolean N() {
      return this.u;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(d7.class);
      _19cfcdb6ebf9996f2d21cbcf905f63f4();
   }

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _19cfcdb6ebf9996f2d21cbcf905f63f4();
}
