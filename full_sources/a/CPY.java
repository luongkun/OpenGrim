package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class CPY {
   public static int E;
   private final Uj m;
   private @Nullable iW K;
   private @Nullable cH R;
   final Lu k;
   final LA t;
   final L0 T;
   final Lu p;
   final LM<Ds> f;
   final LM<CEn> V;
   final LA j;
   final Lu J;
   private final List<CEn> W;
   private final Runnable v;
   private final IntConsumer F;
   private final BiConsumer<CharSequence, List<AY>> r;
   private @Nullable AY P;
   private int o;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap g;
   private static Map h;
   private static long i;
   private static Object[] l;
   private static String[] n;

   CPY(Uj var1, Lu var2, long var3, Runnable var5, IntConsumer var6, BiConsumer var7) {
      var3 = a ^ var3;
      super();
      this.W = new ArrayList<>();
      this.m = var1;
      this.k = var2;
      this.v = var5;
      this.F = var6;
      this.r = var7;
      this.t = c<"Z">(var1, b<"z">(29221, 8354231129870131079L ^ var3), 4970146912584609320L, var3);
      this.T = c<"Z">(var1, 250.0F, 4970267786759658223L, var3);
      this.p = c<"Z">(var1, 0, 4970699045128759107L, var3);
      this.f = c<"Z">(var1, b<"z">(11489, 963209895148552524L ^ var3), 4970006929127595219L, var3);
      this.V = c<"Z">(var1, b<"z">(30559, 2710415179662842615L ^ var3), 4970006929127595219L, var3);
      this.j = c<"Z">(var1, b<"z">(22177, 4671465066816862991L ^ var3), 4970146912584609320L, var3);
      this.J = c<"Z">(var1, 0, 4970699045128759107L, var3);
   }

   native void e(Object[] var1);

   native void c(Object[] var1);

   native void X(Object[] var1);

   native void u(Object[] var1);

   native void m(Object[] var1);

   native void O(Object[] var1);

   native iW I(Object[] var1);

   native cH G(Object[] var1);

   native void t(Object[] var1);

   native void w(Object[] var1);

   native void p(Object[] var1);

   private native void Q(Object[] var1);

   private native void B(Object[] var1);

   private native @Nullable CEn W(Object[] var1);

   static {
      Loader.initClass(CPY.class);
      _568e34ee386e3866a18404575ceb64cc();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _568e34ee386e3866a18404575ceb64cc();
}
