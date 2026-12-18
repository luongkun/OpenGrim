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
      Object[] var10004 = new int[12];
      var10004[0] = 77;
      var10004[1] = 101;
      var10004[2] = 110;
      var10004[3] = 117;
      var10004[4] = 32;
      var10004[5] = 75;
      var10004[6] = 101;
      var10004[7] = 121;
      var10004[8] = 98;
      var10004[9] = 105;
      var10004[10] = 110;
      var10004[11] = 100;
      this.R = (bE)b<"T">(
         b<"T">(new bE(var1, b<"e">(var10004, -1196132938333848606L, var2)), CJm.l, -1196061848265649947L, var2),
         b<"Í">(-1195962567967957103L, var2),
         -1194661758820709595L,
         var2
      );
      this.l = (bZ)b<"T">(new bZ(var1, "Interface Style"), b<"Í">(-1196004464673408334L, var2), -1195453364476969873L, var2);
      bZ var10002 = this.l;
      new ri(var10002, "Liquid Glass");
      b<"T">(
         new ri(
            this.l,
            b<"e">(
               new int[]{
                  66,
                  108,
                  117,
                  114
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
               83,
               111,
               108,
               105,
               100
            },
            -1196132938333848606L,
            var2
         )
      );
      this.q = (bZ)b<"T">(new bZ(var1, "Menu Scale"), b<"Í">(-1195195089577556533L, var2), -1195453364476969873L, var2);

      for (int var7 : CJm.v) {
         int var8 = var7;
         new ri(
            this.q,
            b<"e">(
               b<"T">(
                  b<"T">(
                     b<"T">(b<"e">(-1194623926612653041L, var2), var8, -1195279314378524512L, var2),
                     new int[]{37},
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

      var10004 = new Object[]{null, 100};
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
