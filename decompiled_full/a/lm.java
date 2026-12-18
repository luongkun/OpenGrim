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

public class lm {
   private final bE R;
   private final bZ l;
   private final bZ q;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public lm(xr var1) {
      long var2 = a ^ 22243470750320L;
      long var4 = var2 ^ 39254525119474L;
      super();
      Object[] var10004 = new int[a<"g">(19952, 995189384139770600L ^ var2)];
      var10004[0] = a<"g">(18400, 3524476962293088511L ^ var2);
      var10004[1] = a<"g">(4020, 1256079322259835041L ^ var2);
      var10004[2] = a<"g">(4078, 6184440856482662636L ^ var2);
      var10004[3] = a<"g">(8560, 8036931425185064570L ^ var2);
      var10004[4] = a<"g">(27000, 635279818013847159L ^ var2);
      var10004[5] = a<"g">(17922, 7899420662267216145L ^ var2);
      var10004[a<"g">(23079, 844408703722429740L ^ var2)] = a<"g">(4020, 1256079322259835041L ^ var2);
      var10004[a<"g">(21713, 4723849473644041172L ^ var2)] = a<"g">(17598, 4132236209966777251L ^ var2);
      var10004[a<"g">(25480, 4658597312089498795L ^ var2)] = a<"g">(2631, 5333489812856524118L ^ var2);
      var10004[a<"g">(13563, 6974960007940666367L ^ var2)] = a<"g">(24937, 6756952096169371253L ^ var2);
      var10004[a<"g">(24920, 8134058541154018936L ^ var2)] = a<"g">(4078, 6184440856482662636L ^ var2);
      var10004[a<"g">(4111, 4012956102811014937L ^ var2)] = a<"g">(17043, 7451494257789928840L ^ var2);
      this.R = (bE)b<"T">(
         b<"T">(new bE(var1, b<"e">(var10004, -1196132938333848606L, var2)), CJm.l, -1196061848265649947L, var2),
         b<"Í">(-1195962567967957103L, var2),
         -1194661758820709595L,
         var2
      );
      var10004 = new int[a<"g">(25548, 3898720685741155544L ^ var2)];
      var10004[0] = a<"g">(28820, 8056499973543835533L ^ var2);
      var10004[1] = a<"g">(4078, 6184440856482662636L ^ var2);
      var10004[2] = a<"g">(28180, 4651342283788691726L ^ var2);
      var10004[3] = a<"g">(4020, 1256079322259835041L ^ var2);
      var10004[4] = a<"g">(22412, 5117975725750030464L ^ var2);
      var10004[5] = a<"g">(2815, 2856673247520738802L ^ var2);
      var10004[a<"g">(23079, 844408703722429740L ^ var2)] = a<"g">(28520, 6411755236968507499L ^ var2);
      var10004[a<"g">(21713, 4723849473644041172L ^ var2)] = a<"g">(5275, 2665448122602386L ^ var2);
      var10004[a<"g">(25480, 4658597312089498795L ^ var2)] = a<"g">(4020, 1256079322259835041L ^ var2);
      var10004[a<"g">(13563, 6974960007940666367L ^ var2)] = a<"g">(27000, 635279818013847159L ^ var2);
      var10004[a<"g">(24920, 8134058541154018936L ^ var2)] = a<"g">(31931, 8755518025448438699L ^ var2);
      var10004[a<"g">(4111, 4012956102811014937L ^ var2)] = a<"g">(28180, 4651342283788691726L ^ var2);
      var10004[a<"g">(19952, 995189384139770600L ^ var2)] = a<"g">(17598, 4132236209966777251L ^ var2);
      var10004[a<"g">(7051, 5932890764094299269L ^ var2)] = a<"g">(12297, 2717476198422116119L ^ var2);
      var10004[a<"g">(7009, 3309089068864887923L ^ var2)] = a<"g">(4020, 1256079322259835041L ^ var2);
      this.l = (bZ)b<"T">(new bZ(var1, b<"e">(var10004, -1196132938333848606L, var2)), b<"Í">(-1196004464673408334L, var2), -1195453364476969873L, var2);
      bZ var10002 = this.l;
      int[] var10003 = new int[a<"g">(19952, 995189384139770600L ^ var2)];
      var10003[0] = a<"g">(18625, 7687098766023069632L ^ var2);
      var10003[1] = a<"g">(24937, 6756952096169371253L ^ var2);
      var10003[2] = a<"g">(11095, 7773158517012491345L ^ var2);
      var10003[3] = a<"g">(8560, 8036931425185064570L ^ var2);
      var10003[4] = a<"g">(24937, 6756952096169371253L ^ var2);
      var10003[5] = a<"g">(17043, 7451494257789928840L ^ var2);
      var10003[a<"g">(23079, 844408703722429740L ^ var2)] = a<"g">(27000, 635279818013847159L ^ var2);
      var10003[a<"g">(21713, 4723849473644041172L ^ var2)] = a<"g">(30467, 3507424172772732962L ^ var2);
      var10003[a<"g">(25480, 4658597312089498795L ^ var2)] = a<"g">(12297, 2717476198422116119L ^ var2);
      var10003[a<"g">(13563, 6974960007940666367L ^ var2)] = a<"g">(28520, 6411755236968507499L ^ var2);
      var10003[a<"g">(24920, 8134058541154018936L ^ var2)] = a<"g">(4533, 134066592657430178L ^ var2);
      var10003[a<"g">(4111, 4012956102811014937L ^ var2)] = a<"g">(4533, 134066592657430178L ^ var2);
      new ri(var10002, b<"e">(var10003, -1196132938333848606L, var2));
      b<"T">(
         new ri(
            this.l,
            b<"e">(
               new int[]{
                  a<"g">(18453, 4623558110212099869L ^ var2),
                  a<"g">(12297, 2717476198422116119L ^ var2),
                  a<"g">(8560, 8036931425185064570L ^ var2),
                  a<"g">(22412, 5117975725750030464L ^ var2)
               },
               -1196132938333848606L,
               var2
            )
         ),
         -1195833315266366881L,
         var2
      );
      new ri(
         this.l,
         b<"e">(
            new int[]{
               a<"g">(31931, 8755518025448438699L ^ var2),
               a<"g">(2684, 557033121069911419L ^ var2),
               a<"g">(12297, 2717476198422116119L ^ var2),
               a<"g">(24937, 6756952096169371253L ^ var2),
               a<"g">(17043, 7451494257789928840L ^ var2)
            },
            -1196132938333848606L,
            var2
         )
      );
      var10004 = new int[a<"g">(24920, 8134058541154018936L ^ var2)];
      var10004[0] = a<"g">(18400, 3524476962293088511L ^ var2);
      var10004[1] = a<"g">(4020, 1256079322259835041L ^ var2);
      var10004[2] = a<"g">(4078, 6184440856482662636L ^ var2);
      var10004[3] = a<"g">(8560, 8036931425185064570L ^ var2);
      var10004[4] = a<"g">(27000, 635279818013847159L ^ var2);
      var10004[5] = a<"g">(31931, 8755518025448438699L ^ var2);
      var10004[a<"g">(23079, 844408703722429740L ^ var2)] = a<"g">(5275, 2665448122602386L ^ var2);
      var10004[a<"g">(21713, 4723849473644041172L ^ var2)] = a<"g">(28520, 6411755236968507499L ^ var2);
      var10004[a<"g">(25480, 4658597312089498795L ^ var2)] = a<"g">(12297, 2717476198422116119L ^ var2);
      var10004[a<"g">(13563, 6974960007940666367L ^ var2)] = a<"g">(4020, 1256079322259835041L ^ var2);
      this.q = (bZ)b<"T">(new bZ(var1, b<"e">(var10004, -1196132938333848606L, var2)), b<"Í">(-1195195089577556533L, var2), -1195453364476969873L, var2);

      for (int var7 : CJm.v) {
         int var8 = var7;
         new ri(
            this.q,
            b<"e">(
               b<"T">(
                  b<"T">(
                     b<"T">(b<"e">(-1194623926612653041L, var2), var8, -1195279314378524512L, var2),
                     new int[]{a<"g">(18515, 5286419126445576019L ^ var2)},
                     -1195555017064576400L,
                     var2
                  ),
                  -1194771076960911171L,
                  var2
               ),
               -1196132938333848606L,
               var2
            )
         );
      }

      var10004 = new Object[]{null, a<"g">(17043, 7451494257789928840L ^ var2)};
      var10004[0] = var4;
      this.q(var10004);
   }

   native void M(Object[] var1);

   native fS x(Object[] var1);

   native void S(Object[] var1);

   native iZ i(Object[] var1);

   native void a(Object[] var1);

   native int n(Object[] var1);

   native void q(Object[] var1);

   native fS w(Object[] var1);

   native boolean B(Object[] var1);

   static {
      Loader.initClass(lm.class);
      _6b3c48fd57f8f5b2805917705cc617f7();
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

   private static native void _6b3c48fd57f8f5b2805917705cc617f7();
}
