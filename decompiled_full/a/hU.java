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

public class hU extends xC {
   bA F;
   bN R;
   NJ l;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public hU() {
      long var1 = a ^ 25272079360336L;
      super(eu.B(a<"q">(4613, 2917634159692497511L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"q">(32489, 5090781251972738718L ^ var1)];
      var10004[0] = a<"q">(19314, 2217546609159740177L ^ var1);
      var10004[1] = a<"q">(27889, 47224914321357975L ^ var1);
      var10004[2] = a<"q">(27450, 1928830828680821580L ^ var1);
      var10004[3] = a<"q">(21265, 6086333552647832440L ^ var1);
      var10004[4] = a<"q">(32596, 6307283093222928188L ^ var1);
      var10004[5] = a<"q">(17599, 7945994653131871445L ^ var1);
      var10004[a<"q">(14883, 1796294967035062861L ^ var1)] = a<"q">(14519, 3414117429102438614L ^ var1);
      var10004[a<"q">(15188, 7622535233479109424L ^ var1)] = a<"q">(27450, 1928830828680821580L ^ var1);
      var10004[a<"q">(31440, 8446749591327910583L ^ var1)] = a<"q">(21265, 6086333552647832440L ^ var1);
      var10004[a<"q">(32058, 3151530247737912657L ^ var1)] = a<"q">(32596, 6307283093222928188L ^ var1);
      this.F = b<"è">(
         b<"è">(
            b<"è">(new bA(this, b<"Ì">(var10004, 6703853212264285803L, var1)), CFi.Z, 6705599950616586794L, var1),
            new jW[]{b<"Ì">(b<"ÿ">(6703708175406773231L, var1), 6704486437728041154L, var1)},
            6704432533974947608L,
            var1
         ),
         6704235637640008687L,
         var1
      );
      var10004 = new int[a<"q">(22220, 4189653094068520620L ^ var1)];
      var10004[0] = a<"q">(19314, 2217546609159740177L ^ var1);
      var10004[1] = a<"q">(21633, 13639595719722212L ^ var1);
      var10004[2] = a<"q">(241, 7904957526563016836L ^ var1);
      var10004[3] = a<"q">(29000, 4711221734960144676L ^ var1);
      var10004[4] = a<"q">(21265, 6086333552647832440L ^ var1);
      var10004[5] = a<"q">(27450, 1928830828680821580L ^ var1);
      var10004[a<"q">(14883, 1796294967035062861L ^ var1)] = a<"q">(17599, 7945994653131871445L ^ var1);
      var10004[a<"q">(15188, 7622535233479109424L ^ var1)] = a<"q">(14978, 1008203268679985903L ^ var1);
      var10004[a<"q">(31440, 8446749591327910583L ^ var1)] = a<"q">(27833, 7995519470595521750L ^ var1);
      var10004[a<"q">(32058, 3151530247737912657L ^ var1)] = a<"q">(27889, 47224914321357975L ^ var1);
      var10004[a<"q">(32489, 5090781251972738718L ^ var1)] = a<"q">(27450, 1928830828680821580L ^ var1);
      this.R = b<"è">(
         b<"è">(
            b<"è">(b<"è">(new bN(this, b<"Ì">(var10004, 6703853212264285803L, var1)), 1.0, 6703676449946068617L, var1), 1.0, 6705804970204583602L, var1),
            9.0,
            6704099875881305758L,
            var1
         ),
         1.0,
         6704556330364182567L,
         var1
      );
      this.l = new NJ(this);
   }

   @Override
   public native void W();

   @EventHandler
   public native void o(Y4 var1);

   @EventHandler
   public native void R(JT var1);

   static {
      Loader.initClass(hU.class);
      _5888f0ea1f0ffbca1cdbd1edfe19cf44();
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

   private static native void _5888f0ea1f0ffbca1cdbd1edfe19cf44();
}
