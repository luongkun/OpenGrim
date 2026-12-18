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
import lombok.Generated;
import native.Loader;

public class hr extends xC {
   private final AQ h;
   private final bN g;
   private wX j;
   private boolean b;
   private final dp n;
   private static long a;
   private static String c;
   private static long[] d;
   private static ConcurrentMap f;
   private static Map k;
   private static Object[] l;
   private static String[] o;

   public hr() {
      long var1 = a ^ 47596124471292L;
      super(eu.B(a<"c">(6833, 2319070950130408060L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"c">(19923, 247777441865469196L ^ var1)];
      var10004[0] = a<"c">(32753, 514707320505483064L ^ var1);
      var10004[1] = a<"c">(19772, 4632332397752356326L ^ var1);
      var10004[2] = a<"c">(14640, 2776863445515598311L ^ var1);
      var10004[3] = a<"c">(13948, 7570828977835931298L ^ var1);
      var10004[4] = a<"c">(3221, 3847892572372061264L ^ var1);
      var10004[5] = a<"c">(20753, 2671568178068591041L ^ var1);
      var10004[a<"c">(4576, 5815453270660010278L ^ var1)] = a<"c">(17140, 4906731220321731104L ^ var1);
      var10004[a<"c">(4828, 5568689897887027739L ^ var1)] = a<"c">(8975, 319182877019399123L ^ var1);
      var10004[a<"c">(13391, 7960709728687289500L ^ var1)] = a<"c">(32508, 6201628856894504487L ^ var1);
      var10004[a<"c">(14306, 4931073724971251501L ^ var1)] = a<"c">(10994, 1041702565017709107L ^ var1);
      var10004[a<"c">(2100, 6951482460682307828L ^ var1)] = a<"c">(28620, 6740038941487542041L ^ var1);
      var10004[a<"c">(12984, 879188443257008746L ^ var1)] = a<"c">(19772, 4632332397752356326L ^ var1);
      var10004[a<"c">(13363, 6169520189942232317L ^ var1)] = a<"c">(6833, 2319070950130408060L ^ var1);
      this.h = (AQ)b<"Ï">(new AQ(this, b<"O">(var10004, -5866427345936856918L, var1)), false, -5865970074925125792L, var1);
      var10004 = new int[a<"c">(4576, 5815453270660010278L ^ var1)];
      var10004[0] = a<"c">(5841, 7403320915042260487L ^ var1);
      var10004[1] = a<"c">(28620, 6740038941487542041L ^ var1);
      var10004[2] = a<"c">(22872, 2683089263582157202L ^ var1);
      var10004[3] = a<"c">(32508, 6201628856894504487L ^ var1);
      var10004[4] = a<"c">(10994, 1041702565017709107L ^ var1);
      var10004[5] = a<"c">(20753, 2671568178068591041L ^ var1);
      this.g = b<"Ï">(
         b<"Ï">(
            b<"Ï">(
               b<"Ï">(b<"Ï">(new bN(this, b<"O">(var10004, -5866427345936856918L, var1)), 1.0, -5869323100249007188L, var1), 1.0, -5869603513419900574L, var1),
               100.0,
               -5869419973546916503L,
               var1
            ),
            100.0,
            -5866632926268317897L,
            var1
         ),
         c,
         -5866447270379700011L,
         var1
      );
      this.n = new dp();
   }

   @Override
   public native void W();

   @EventHandler
   public native void P(Y5 var1);

   @Generated
   public native AQ X();

   @Generated
   public native bN d();

   @Generated
   public native wX F();

   @Generated
   public native boolean C();

   @Generated
   public native dp i();

   static {
      Loader.initClass(hr.class);
      _db58613da41656bf46cb6035b57374f7();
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

   private static native void _db58613da41656bf46cb6035b57374f7();
}
