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
import org.jspecify.annotations.Nullable;

public class Tb implements m_ {
   private static double h;
   private final tt Q;
   private mz r;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long e;
   private static Object[] f;
   private static String[] g;

   public Tb(tt var1) {
      long var2 = a ^ 96424169839381L;
      super();
      this.r = b<"i">(1196970809884363001L, var2);
      this.Q = var1;
   }

   public native tt X();

   public native void J(mz var1);

   @Override
   public native cI l();

   @Override
   public native float G(x var1);

   @Override
   public native boolean p(G2 var1, @Nullable x var2);

   @Override
   public native double L(G2 var1, x var2);

   @Override
   public native void k(G2 var1, x var2, double var3);

   @Override
   public native void x(G2 var1, n0 var2);

   private static native _J g(Object[] var0);

   private native String z(Object[] var1);

   static {
      Loader.initClass(Tb.class);
      _c3cfb1dca1004a33f385bb170765dfa1();
   }

   private static native MatchException a(MatchException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _c3cfb1dca1004a33f385bb170765dfa1();
}
