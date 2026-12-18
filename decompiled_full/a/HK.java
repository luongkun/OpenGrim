package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public enum HK {
   G,
   v,
   x,
   e,
   K,
   H,
   g,
   Q;

   private final String D;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;

   HK(String var3) {
      this.D = var3;
   }

   public native String V();

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(HK.class);
      _f0374636f954fdee4cc9d5690f91e640();
   }

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _f0374636f954fdee4cc9d5690f91e640();
}
