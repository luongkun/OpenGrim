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

public class un extends xC {
   private final bN z;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public un() {
      long var1 = a ^ 84619915282647L;
      super(eu.B(a<"v">(30814, 2768334412395439240L ^ var1), false, zO.z));
      int[] var10004 = new int[a<"v">(19688, 6309807083765289012L ^ var1)];
      var10004[0] = a<"v">(4081, 5391906966373339938L ^ var1);
      var10004[1] = a<"v">(26668, 7548275017533945074L ^ var1);
      var10004[2] = a<"v">(5615, 7333502197083932971L ^ var1);
      var10004[3] = a<"v">(24325, 4911526362455524308L ^ var1);
      var10004[4] = a<"v">(26902, 7076525680199628236L ^ var1);
      var10004[5] = a<"v">(17678, 5261450731749005787L ^ var1);
      var10004[a<"v">(22914, 8879226774460220763L ^ var1)] = a<"v">(13807, 4188517982402390312L ^ var1);
      var10004[a<"v">(22148, 5678850597334075969L ^ var1)] = a<"v">(19840, 2111715286740455775L ^ var1);
      var10004[a<"v">(9782, 8158428108919585508L ^ var1)] = a<"v">(4081, 5391906966373339938L ^ var1);
      var10004[a<"v">(16214, 8068436333686268813L ^ var1)] = a<"v">(26668, 7548275017533945074L ^ var1);
      var10004[a<"v">(12413, 8181140141346434218L ^ var1)] = a<"v">(15505, 3777502630519251013L ^ var1);
      var10004[a<"v">(1354, 7117888907163507098L ^ var1)] = a<"v">(18827, 1080091222389478742L ^ var1);
      var10004[a<"v">(26926, 8679726762120639990L ^ var1)] = a<"v">(13807, 4188517982402390312L ^ var1);
      this.z = b<"¥">(
         b<"¥">(
            b<"¥">(
               b<"¥">(b<"¥">(new bN(this, b<"£">(var10004, -2219450220757073704L, var1)), 1.0, -2219831354407929003L, var1), 0.0, -2219565223361641474L, var1),
               10.0,
               -2219967759740806830L,
               var1
            ),
            0.0,
            -2220254623768554585L,
            var1
         ),
         b,
         -2219625339149055444L,
         var1
      );
   }

   @EventHandler
   public native void o(Y5 var1);

   static {
      Loader.initClass(un.class);
      _6f9c5f283c81062597e1cb2f33646627();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _6f9c5f283c81062597e1cb2f33646627();
}
