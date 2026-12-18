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
      int[] var10001 = new int[b<"o">(18834, 4773713944233311858L ^ var1)];
      var10001[0] = b<"o">(16349, 8723944558892288060L ^ var1);
      var10001[1] = b<"o">(5925, 1112208262846587084L ^ var1);
      var10001[2] = b<"o">(23186, 4376934227036106111L ^ var1);
      var10001[3] = b<"o">(15569, 2869226497565821755L ^ var1);
      var10001[4] = b<"o">(12475, 1977890263460218711L ^ var1);
      var10001[5] = b<"o">(7565, 1416394675058158182L ^ var1);
      var10001[b<"o">(30947, 2114478333803450119L ^ var1)] = b<"o">(12058, 6085698527054469369L ^ var1);
      var10001[b<"o">(24697, 8186810627582318491L ^ var1)] = b<"o">(26150, 5161413402609996233L ^ var1);
      var10001[b<"o">(31492, 9003400692654722284L ^ var1)] = b<"o">(31592, 7625559424105794694L ^ var1);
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
