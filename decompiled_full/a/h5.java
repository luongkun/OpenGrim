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

public abstract class h5 extends hw {
   private final bu D;
   private final rR j;
   private final rR k;
   private final rR Yy;
   private final bE S;
   private final bN E;
   private boolean YS;
   private static long ab;
   private static long[] mb;
   private static ConcurrentMap nb;
   private static Map ob;
   private static Object[] yb;
   private static String[] zb;

   protected h5(eu var1, boolean var2) {
      long var3 = ab ^ 131519342556453L;
      super(var1, var2);
      int[] var10004 = new int[c<"h">(29805, 3132528765272339884L ^ var3)];
      var10004[0] = c<"h">(23200, 8783527892636900222L ^ var3);
      var10004[1] = c<"h">(5221, 5658929613391156651L ^ var3);
      var10004[2] = c<"h">(31885, 1219064387323444564L ^ var3);
      var10004[3] = c<"h">(141, 3149591368136966477L ^ var3);
      var10004[4] = c<"h">(30070, 4751790098805765264L ^ var3);
      var10004[5] = c<"h">(2367, 5942275571963578620L ^ var3);
      var10004[c<"h">(19207, 8875315451082083013L ^ var3)] = c<"h">(31885, 1219064387323444564L ^ var3);
      var10004[c<"h">(30300, 1044183585397749657L ^ var3)] = c<"h">(27652, 1555417872368414166L ^ var3);
      var10004[c<"h">(29610, 28881259859096186L ^ var3)] = c<"h">(3477, 399576364913380430L ^ var3);
      var10004[c<"h">(21858, 7428308114039608490L ^ var3)] = c<"h">(30071, 2236553657453687992L ^ var3);
      var10004[c<"h">(1090, 400825738739828127L ^ var3)] = c<"h">(13272, 4266264096680014348L ^ var3);
      this.D = h<"Ù">(new bu(this, h<"t">(var10004, 2399720544705710514L, var3)), 1, 2400295853938009272L, var3);
      bu var10003 = this.D;
      var10004 = new int[c<"h">(19207, 8875315451082083013L ^ var3)];
      var10004[0] = c<"h">(23200, 8783527892636900222L ^ var3);
      var10004[1] = c<"h">(1707, 9702923489232719L ^ var3);
      var10004[2] = c<"h">(17181, 7949019146606510840L ^ var3);
      var10004[3] = c<"h">(2367, 5942275571963578620L ^ var3);
      var10004[4] = c<"h">(15969, 1230718709515452332L ^ var3);
      var10004[5] = c<"h">(195, 8537725478854410527L ^ var3);
      this.j = h<"Ù">(new rR(var10003, h<"t">(var10004, 2399720544705710514L, var3)), 2398842277156699901L, var3);
      this.k = new rR(
         this.D,
         h<"t">(
            new int[]{c<"h">(7477, 2960691004307889395L ^ var3), c<"h">(27652, 1555417872368414166L ^ var3), c<"h">(15969, 1230718709515452332L ^ var3)},
            2399720544705710514L,
            var3
         )
      );
      var10003 = this.D;
      var10004 = new int[c<"h">(30174, 2306138121224696858L ^ var3)];
      var10004[0] = c<"h">(27909, 9010740553261526234L ^ var3);
      var10004[1] = c<"h">(27652, 1555417872368414166L ^ var3);
      var10004[2] = c<"h">(2367, 5942275571963578620L ^ var3);
      var10004[3] = c<"h">(1707, 9702923489232719L ^ var3);
      var10004[4] = c<"h">(31885, 1219064387323444564L ^ var3);
      var10004[5] = c<"h">(11081, 5894931461312146048L ^ var3);
      var10004[c<"h">(19207, 8875315451082083013L ^ var3)] = c<"h">(3477, 399576364913380430L ^ var3);
      var10004[c<"h">(30300, 1044183585397749657L ^ var3)] = c<"h">(3893, 3664754916893511395L ^ var3);
      var10004[c<"h">(29610, 28881259859096186L ^ var3)] = c<"h">(11081, 5894931461312146048L ^ var3);
      var10004[c<"h">(21858, 7428308114039608490L ^ var3)] = c<"h">(20386, 202550926055149157L ^ var3);
      var10004[c<"h">(1090, 400825738739828127L ^ var3)] = c<"h">(27652, 1555417872368414166L ^ var3);
      var10004[c<"h">(29805, 3132528765272339884L ^ var3)] = c<"h">(195, 8537725478854410527L ^ var3);
      var10004[c<"h">(5389, 5060337594889622726L ^ var3)] = c<"h">(11081, 5894931461312146048L ^ var3);
      var10004[c<"h">(25575, 5432542979690963504L ^ var3)] = c<"h">(20088, 2778134056979435437L ^ var3);
      var10004[c<"h">(12878, 7562450549108372354L ^ var3)] = c<"h">(1707, 9702923489232719L ^ var3);
      var10004[c<"h">(6435, 3389108179996956868L ^ var3)] = c<"h">(1895, 3439398140642248365L ^ var3);
      this.Yy = new rR(var10003, h<"t">(var10004, 2399720544705710514L, var3));
      var10004 = new int[c<"h">(12878, 7562450549108372354L ^ var3)];
      var10004[0] = c<"h">(23200, 8783527892636900222L ^ var3);
      var10004[1] = c<"h">(5221, 5658929613391156651L ^ var3);
      var10004[2] = c<"h">(31885, 1219064387323444564L ^ var3);
      var10004[3] = c<"h">(141, 3149591368136966477L ^ var3);
      var10004[4] = c<"h">(30070, 4751790098805765264L ^ var3);
      var10004[5] = c<"h">(2367, 5942275571963578620L ^ var3);
      var10004[c<"h">(19207, 8875315451082083013L ^ var3)] = c<"h">(31885, 1219064387323444564L ^ var3);
      var10004[c<"h">(30300, 1044183585397749657L ^ var3)] = c<"h">(141, 3149591368136966477L ^ var3);
      var10004[c<"h">(29610, 28881259859096186L ^ var3)] = c<"h">(20088, 2778134056979435437L ^ var3);
      var10004[c<"h">(21858, 7428308114039608490L ^ var3)] = c<"h">(13272, 4266264096680014348L ^ var3);
      var10004[c<"h">(1090, 400825738739828127L ^ var3)] = c<"h">(3477, 399576364913380430L ^ var3);
      var10004[c<"h">(29805, 3132528765272339884L ^ var3)] = c<"h">(7477, 2960691004307889395L ^ var3);
      var10004[c<"h">(5389, 5060337594889622726L ^ var3)] = c<"h">(27652, 1555417872368414166L ^ var3);
      var10004[c<"h">(25575, 5432542979690963504L ^ var3)] = c<"h">(15969, 1230718709515452332L ^ var3);
      this.S = new bE(this, h<"t">(var10004, 2399720544705710514L, var3));
      var10004 = new int[c<"h">(30174, 2306138121224696858L ^ var3)];
      var10004[0] = c<"h">(23980, 8839520635750849661L ^ var3);
      var10004[1] = c<"h">(141, 3149591368136966477L ^ var3);
      var10004[2] = c<"h">(13272, 4266264096680014348L ^ var3);
      var10004[3] = c<"h">(141, 3149591368136966477L ^ var3);
      var10004[4] = c<"h">(17107, 9116920780795216651L ^ var3);
      var10004[5] = c<"h">(2367, 5942275571963578620L ^ var3);
      var10004[c<"h">(19207, 8875315451082083013L ^ var3)] = c<"h">(1707, 9702923489232719L ^ var3);
      var10004[c<"h">(30300, 1044183585397749657L ^ var3)] = c<"h">(3477, 399576364913380430L ^ var3);
      var10004[c<"h">(29610, 28881259859096186L ^ var3)] = c<"h">(27909, 9010740553261526234L ^ var3);
      var10004[c<"h">(21858, 7428308114039608490L ^ var3)] = c<"h">(27652, 1555417872368414166L ^ var3);
      var10004[c<"h">(1090, 400825738739828127L ^ var3)] = c<"h">(2367, 5942275571963578620L ^ var3);
      var10004[c<"h">(29805, 3132528765272339884L ^ var3)] = c<"h">(1707, 9702923489232719L ^ var3);
      var10004[c<"h">(5389, 5060337594889622726L ^ var3)] = c<"h">(31885, 1219064387323444564L ^ var3);
      var10004[c<"h">(25575, 5432542979690963504L ^ var3)] = c<"h">(11081, 5894931461312146048L ^ var3);
      var10004[c<"h">(12878, 7562450549108372354L ^ var3)] = c<"h">(3477, 399576364913380430L ^ var3);
      var10004[c<"h">(6435, 3389108179996956868L ^ var3)] = c<"h">(20439, 893750381864160822L ^ var3);
      this.E = h<"Ù">(
         h<"Ù">(
            h<"Ù">(
               h<"Ù">(h<"Ù">(new bN(this, h<"t">(var10004, 2399720544705710514L, var3)), 1.0, 2398239603775924523L, var3), 0.0, 2398465895316052208L, var3),
               100.0,
               2400349177190702073L,
               var3
            ),
            50.0,
            2399912712604978839L,
            var3
         ),
         "%",
         2399642922105475970L,
         var3
      );
      h<"Ù">(this.D, 0, 2399683086157578083L, var3);
      h<"Ù">(this.S, this.k::P, 2398628371901613811L, var3);
      h<"Ù">(this.E, this.Yy::P, 2399296855049928314L, var3);
   }

   @Override
   public native void W();

   @EventHandler
   public final native void y(Yh var1);

   protected final native boolean Q();

   protected final native void i();

   protected final native void j(IR var1);

   protected final native void M();

   protected final native void g();

   private native void y(Object[] var1);

   static {
      Loader.initClass(h5.class);
      _9234cb7fcf4ced0ccbe2a357ad2ec05b();
   }

   private static native Pl a(Pl var0);

   private static native int c(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native int m(long var0, long var2);

   private static native void d();

   private static native Class n(long var0, long var2);

   private static native Field g(Class var0, String var1, Class var2);

   private static native Field h(Class var0, String var1, Class var2);

   private static native Field o(long var0, long var2);

   private static native Method g(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method p(long var0, long var2);

   private static native MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite h(Lookup var0, String var1, MethodType var2);

   private static native void _9234cb7fcf4ced0ccbe2a357ad2ec05b();
}
