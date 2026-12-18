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

public class uk extends xC {
   private final bv J;
   private final bA h;
   private la z;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public uk() {
      long var1 = a ^ 39260866664934L;
      super(eu.B(a<"f">(6461, 3238855432530664582L ^ var1), false, zO.z));
      int[] var10004 = new int[a<"f">(10548, 8965580942532521119L ^ var1)];
      var10004[0] = a<"f">(16465, 3672409618279548401L ^ var1);
      var10004[1] = a<"f">(2194, 3454303704379657512L ^ var1);
      var10004[2] = a<"f">(2722, 7648879096419389196L ^ var1);
      var10004[3] = a<"f">(32232, 6421121426514311254L ^ var1);
      var10004[4] = a<"f">(2722, 7648879096419389196L ^ var1);
      var10004[5] = a<"f">(32232, 6421121426514311254L ^ var1);
      var10004[a<"f">(6297, 652680560725597489L ^ var1)] = a<"f">(7588, 3116387681445025795L ^ var1);
      var10004[a<"f">(14260, 8443773038338159116L ^ var1)] = a<"f">(6793, 6173654740292083488L ^ var1);
      this.J = b<"þ">(new bv(this, b<"Ó">(var10004, -4050741489706457000L, var1)), b<"J">(-4050514792646123111L, var1), -4050862119344474088L, var1);
      var10004 = new int[a<"f">(12372, 8751651345530598903L ^ var1)];
      var10004[0] = a<"f">(9404, 2174473314363580691L ^ var1);
      var10004[1] = a<"f">(10501, 8037505092513868986L ^ var1);
      var10004[2] = a<"f">(10501, 8037505092513868986L ^ var1);
      var10004[3] = a<"f">(12584, 5665425249489630349L ^ var1);
      var10004[4] = a<"f">(7062, 5149058744063958578L ^ var1);
      var10004[5] = a<"f">(7588, 3116387681445025795L ^ var1);
      var10004[a<"f">(6297, 652680560725597489L ^ var1)] = a<"f">(13745, 3577251823779491853L ^ var1);
      var10004[a<"f">(14260, 8443773038338159116L ^ var1)] = a<"f">(10612, 4049304549743111385L ^ var1);
      var10004[a<"f">(10548, 8965580942532521119L ^ var1)] = a<"f">(8418, 2717629977852192072L ^ var1);
      var10004[a<"f">(5772, 1878641920460329760L ^ var1)] = a<"f">(10501, 8037505092513868986L ^ var1);
      var10004[a<"f">(24817, 5962977076370629964L ^ var1)] = a<"f">(12584, 5665425249489630349L ^ var1);
      var10004[a<"f">(11175, 1559749059341757975L ^ var1)] = a<"f">(30073, 4358585309331452120L ^ var1);
      var10004[a<"f">(25131, 8333998518220908425L ^ var1)] = a<"f">(20103, 1121621283075279649L ^ var1);
      var10004[a<"f">(28519, 1630933270571608798L ^ var1)] = a<"f">(6793, 6173654740292083488L ^ var1);
      this.h = b<"þ">(
         b<"þ">(
            new bA(this, b<"Ó">(var10004, -4050741489706457000L, var1)),
            CFi.X,
            new jW[]{b<"Ó">(b<"J">(-4049683893961305199L, var1), -4049342834606493407L, var1)},
            -4048862061478591111L,
            var1
         ),
         new jW[]{b<"Ó">(b<"J">(-4049496124569455155L, var1), -4049342834606493407L, var1)},
         -4049080957700067301L,
         var1
      );
   }

   @Override
   public native void W();

   @EventHandler
   public native void q(Yy var1);

   @EventHandler
   public native void W(Y1 var1);

   private native void c(Object[] var1);

   private native M3 D(Object[] var1);

   static {
      Loader.initClass(uk.class);
      _eb6f94efe1ce6ba6e775d948939ebc76();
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

   private static native void _eb6f94efe1ce6ba6e775d948939ebc76();
}
