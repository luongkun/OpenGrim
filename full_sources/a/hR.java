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
      super(eu.B(141, false, zO.c), false);
      this.S = d<"O">(new bE(this, "Save Key"), d<"ª">(6218826540468760964L, var1), 6219039835547645135L, var1);
      this.E = d<"O">(new bE(this, "Load Key"), d<"ª">(6218826540468760964L, var1), 6219039835547645135L, var1);
      this.k = (AQ)d<"O">(new AQ(this, "Restore Replacement"), false, 6218494806587316378L, var1);
      this.kJ = new Pg[9];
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
