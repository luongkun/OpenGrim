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

public class hg extends xC {
   private final AL v;
   private final bJ f;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] g;
   private static String[] h;

   public hg() {
      long var1 = a ^ 139437418565162L;
      super(eu.B(a<"a">(20388, 4841793963269026202L ^ var1), false, zO.c));
      this.v = new AL(this);
      int[] var10004 = new int[a<"a">(28649, 816257550640828889L ^ var1)];
      var10004[0] = a<"a">(18176, 370965594082801974L ^ var1);
      var10004[1] = a<"a">(30291, 5279043937800669290L ^ var1);
      var10004[2] = a<"a">(25779, 1223887550475491974L ^ var1);
      var10004[3] = a<"a">(32686, 290100379846394258L ^ var1);
      var10004[4] = a<"a">(5701, 310223457611098226L ^ var1);
      var10004[5] = a<"a">(30291, 5279043937800669290L ^ var1);
      var10004[a<"a">(18569, 1919771960112281267L ^ var1)] = a<"a">(5231, 1464460283272112722L ^ var1);
      var10004[a<"a">(189, 4037188249135332998L ^ var1)] = a<"a">(19925, 3568370946898686945L ^ var1);
      var10004[a<"a">(5485, 6903934952289446738L ^ var1)] = a<"a">(18468, 6139836869264930332L ^ var1);
      this.f = b<"k">(
         b<"k">(
            b<"k">(b<"k">(new bJ(this, b<"î">(var10004, 1567281164376042391L, var1)), 0.01, 1571019470097981060L, var1), 0.25, 1571456253323344619L, var1),
            1.0,
            1567372343101641407L,
            var1
         ),
         0.9,
         0.9,
         1571694454636326630L,
         var1
      );
   }

   @EventHandler
   public native void I(Yb var1);

   static {
      Loader.initClass(hg.class);
      _a8e484301bc63f7e0426128aaea4d6cf();
   }

   private static native Pl a(Pl var0);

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

   private static native void _a8e484301bc63f7e0426128aaea4d6cf();
}
