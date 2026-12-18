package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class xI extends xk {
   static long U;
   private final bA W;
   private final AC S;
   private static long a;
   private static long[] b;
   private static ConcurrentMap g;
   private static Map h;

   public xI() {
      long var1 = a ^ 112001225833679L;
      int[] var10001 = new int[9];
      var10001[0] = 83;
      var10001[1] = 119;
      var10001[2] = 97;
      var10001[3] = 112;
      var10001[4] = 32;
      var10001[5] = 115;
      var10001[6] = 108;
      var10001[7] = 111;
      var10001[8] = 116;
      super(N9.N(var10001));
      this.W = this.I();
      this.S = new AC(this, false, true);
   }

   @Override
   public native C_ t(xC var1);

   @Generated
   public native bA h();

   @Generated
   public native AC u();

   static {
      Loader.initClass(xI.class);
      _7512d5a1a25eb5e298867c8fc0aa5f2f();
   }

   private static native int b(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _7512d5a1a25eb5e298867c8fc0aa5f2f();
}
