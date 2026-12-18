package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import native.Loader;

public class hR extends hw {
   private final bE S;
   private final bE E;
   private final AQ k;
   private final Pg[] kJ;
   private boolean D;
   private int j;
   private static long ab;
   private static long[] db;
   private static ConcurrentMap mb;
   private static Map nb;
   private static Object[] ob;
   private static String[] pb;

   public hR() {
      long var1 = ab ^ 133505688333160L;
      super(eu.B(c<"u">(19830, 5435242460443510722L ^ var1), false, zO.c), false);
      int[] var10004 = new int[c<"u">(6390, 4200453507792785987L ^ var1)];
      var10004[0] = c<"u">(28322, 1726570854033237052L ^ var1);
      var10004[1] = c<"u">(8865, 3388834217379751936L ^ var1);
      var10004[2] = c<"u">(23346, 1978029828285862326L ^ var1);
      var10004[3] = c<"u">(19693, 3105073723056195185L ^ var1);
      var10004[4] = c<"u">(26861, 1447692825292513890L ^ var1);
      var10004[5] = c<"u">(31654, 5073844126032736518L ^ var1);
      var10004[c<"u">(8103, 651655296474109208L ^ var1)] = c<"u">(19693, 3105073723056195185L ^ var1);
      var10004[c<"u">(5670, 6628995366810573981L ^ var1)] = c<"u">(3085, 2437298962844534448L ^ var1);
      this.S = d<"O">(new bE(this, d<"E">(var10004, 6219346463330078858L, var1)), d<"ª">(6218826540468760964L, var1), 6219039835547645135L, var1);
      var10004 = new int[c<"u">(6390, 4200453507792785987L ^ var1)];
      var10004[0] = c<"u">(27572, 1261512215570981167L ^ var1);
      var10004[1] = c<"u">(29380, 9106694676333606992L ^ var1);
      var10004[2] = c<"u">(8865, 3388834217379751936L ^ var1);
      var10004[3] = c<"u">(32668, 4863856142653273355L ^ var1);
      var10004[4] = c<"u">(26861, 1447692825292513890L ^ var1);
      var10004[5] = c<"u">(31654, 5073844126032736518L ^ var1);
      var10004[c<"u">(8103, 651655296474109208L ^ var1)] = c<"u">(19693, 3105073723056195185L ^ var1);
      var10004[c<"u">(5670, 6628995366810573981L ^ var1)] = c<"u">(3085, 2437298962844534448L ^ var1);
      this.E = d<"O">(new bE(this, d<"E">(var10004, 6219346463330078858L, var1)), d<"ª">(6218826540468760964L, var1), 6219039835547645135L, var1);
      var10004 = new int[c<"u">(31889, 8101582871030937138L ^ var1)];
      var10004[0] = c<"u">(26571, 5972994252639776082L ^ var1);
      var10004[1] = c<"u">(19693, 3105073723056195185L ^ var1);
      var10004[2] = c<"u">(21207, 2933576781037508674L ^ var1);
      var10004[3] = c<"u">(12799, 3006516594466585455L ^ var1);
      var10004[4] = c<"u">(29380, 9106694676333606992L ^ var1);
      var10004[5] = c<"u">(26014, 6412353401719959299L ^ var1);
      var10004[c<"u">(8103, 651655296474109208L ^ var1)] = c<"u">(19693, 3105073723056195185L ^ var1);
      var10004[c<"u">(5670, 6628995366810573981L ^ var1)] = c<"u">(26861, 1447692825292513890L ^ var1);
      var10004[c<"u">(6390, 4200453507792785987L ^ var1)] = c<"u">(26571, 5972994252639776082L ^ var1);
      var10004[c<"u">(23035, 359381209952260930L ^ var1)] = c<"u">(19693, 3105073723056195185L ^ var1);
      var10004[c<"u">(21379, 5935497604019755269L ^ var1)] = c<"u">(5679, 735144933162245283L ^ var1);
      var10004[c<"u">(1901, 4968810766133579253L ^ var1)] = c<"u">(25704, 780039540693774030L ^ var1);
      var10004[c<"u">(29418, 1355627500368509032L ^ var1)] = c<"u">(8865, 3388834217379751936L ^ var1);
      var10004[c<"u">(2638, 4544647451232387277L ^ var1)] = c<"u">(19105, 3212817811745243161L ^ var1);
      var10004[c<"u">(8227, 1532072045659581066L ^ var1)] = c<"u">(19693, 3105073723056195185L ^ var1);
      var10004[c<"u">(23271, 3967405532113408081L ^ var1)] = c<"u">(10434, 7418461841805730428L ^ var1);
      var10004[c<"u">(14528, 9045614008892846657L ^ var1)] = c<"u">(19693, 3105073723056195185L ^ var1);
      var10004[c<"u">(23271, 7571199731517886551L ^ var1)] = c<"u">(5397, 2850939609134325687L ^ var1);
      var10004[c<"u">(1865, 6117657197097897466L ^ var1)] = c<"u">(12799, 3006516594466585455L ^ var1);
      this.k = (AQ)d<"O">(new AQ(this, d<"E">(var10004, 6219346463330078858L, var1)), false, 6218494806587316378L, var1);
      this.kJ = new Pg[c<"u">(23035, 359381209952260930L ^ var1)];
      Arrays.fill(this.kJ, d<"ª">(6219187813949785030L, var1));
      d<"O">(this.S, 0, 6219953960554918111L, var1);
      d<"O">(this.E, 1, 6219953960554918111L, var1);
      d<"O">(this.k, 2, 6220691498795187641L, var1);
      this.h();
   }

   @Override
   public native void W();

   @EventHandler
   public native void p(Yh var1);

   @EventHandler
   public native void v(Y5 var1);

   @EventHandler
   public native void o(Ym var1);

   private native void Z(Object[] var1);

   private native void P(Object[] var1);

   private native void s(Object[] var1);

   private native void L(Object[] var1);

   private native int V(Object[] var1);

   private native yW d(Object[] var1);

   private native boolean v(Object[] var1);

   private native Predicate i(Object[] var1);

   private native List c(Object[] var1);

   private native boolean f(Object[] var1);

   private native boolean b(Object[] var1);

   private native void E(Object[] var1);

   private native void S(Object[] var1);

   private native boolean M(Object[] var1);

   private native boolean E(Object[] var1);

   private native boolean R(Object[] var1);

   private native boolean s(Object[] var1);

   static {
      Loader.initClass(hR.class);
      _bfaaf102fe416fc0e7b0f607d4655f3c();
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

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _bfaaf102fe416fc0e7b0f607d4655f3c();
}
