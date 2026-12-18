package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

enum sB {
   R,
   p,
   L,
   j,
   Y,
   a,
   q,
   N;

   private static sB[] B;
   private static long b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;

   private static native sB[] U(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(sB.class);
      _8f0e00557a419f96d18f0fef7a89c246();
   }

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _8f0e00557a419f96d18f0fef7a89c246();
}
