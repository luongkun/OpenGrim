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

public class P5 {
   private static int f;
   public final LA t;
   public final LA H;
   public final LM<C0O> G;
   public final HO T;
   private boolean Y;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] g;

   public P5(Uj var1) {
      long var2 = a ^ 9179168845835L;
      super();
      this.t = b<"ê">(var1, a<"f">(19373, 7725717526699464608L ^ var2), -1226776042079863038L, var2);
      this.H = b<"ê">(var1, a<"f">(19373, 7725717526699464608L ^ var2), -1226776042079863038L, var2);
      this.G = b<"ê">(var1, 3, -1226824962322614744L, var2);
      this.T = b<"ê">(var1, false, -1226539226624258055L, var2);
   }

   public native void c(@Nullable String var1);

   public native @Nullable String k();

   public native void i(CharSequence var1);

   native void e(Object[] var1);

   native void v(Object[] var1);

   native void s(Object[] var1);

   static {
      Loader.initClass(P5.class);
      _aa6bfaa15f9f62e7fb5d32b094dc6871();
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

   private static native void _aa6bfaa15f9f62e7fb5d32b094dc6871();
}
