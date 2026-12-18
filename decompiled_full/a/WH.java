package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class WH {
   private static double[] A;
   private static double B;
   private static int n;
   private static int H;
   private static double O;
   private static double[] b;
   private static int l;
   private static int R;
   private static int m;
   private final o_ T;
   private final C0U g;
   private final Gd r;
   private final Nd F;
   private int P;
   private int u;
   private volatile boolean p;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] h;

   private static native int i(Object[] var0);

   public WH(o_ var1, C0U var2) {
      long var3 = a ^ 132994574965454L;
      super();
      this.r = new Gd();
      this.F = new Nd();
      this.u = a<"p">(32400, 6729204634306356657L ^ var3);
      this.T = Objects.requireNonNull(var1, null);
      this.g = Objects.requireNonNull(var2, null);
   }

   public native void o();

   public native Hj a(wX var1, TI var2);

   private native Dn N(Object[] var1);

   private native JZ N(Object @Nullable [] var1);

   private native Tq u(Object[] var1);

   private native void g(Object[] var1);

   private native boolean m(Object[] var1);

   private static native int[] A(Object[] var0);

   private native boolean U(Object[] var1);

   private native boolean n(Object[] var1);

   private static native int y(Object[] var0);

   private static native boolean M(Object[] var0);

   private native kj h(Object[] var1);

   static {
      Loader.initClass(WH.class);
      _627b90d6f1adc0e8646f884b1a23c238();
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

   private static native void _627b90d6f1adc0e8646f884b1a23c238();
}
