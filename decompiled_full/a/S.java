package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class S {
   static int a;
   private static int z;
   private static int C;
   private static mz[] e;
   private final Rx k;
   private final ST B;
   private final ov H;
   private final NL t;
   private final Tn w;
   private final Da b;
   private final j2 S;
   private final fN q = new fN();
   private final List<mz> r = new ArrayList<>();
   private final Map<wX, Set<wX>> E = new HashMap<>();
   private final Map<wX, kh> J = new LinkedHashMap<>();
   private final Set<wX> A = new HashSet<>();
   private final Set<wX> Y = new HashSet<>();
   private final Map<wX, kV> l = new LinkedHashMap<>();
   private final Map<wX, Integer> d = new HashMap<>();
   private static long c;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   S(Rx var1, ST var2, ov var3, NL var4, Tn var5, Da var6, j2 var7) {
      this.k = Objects.requireNonNull(var1, null);
      this.B = Objects.requireNonNull(var2, null);
      this.H = Objects.requireNonNull(var3, null);
      this.t = Objects.requireNonNull(var4, null);
      this.w = Objects.requireNonNull(var5, null);
      this.b = Objects.requireNonNull(var6, null);
      this.S = Objects.requireNonNull(var7, null);
   }

   native @Nullable wX Z(Object[] var1);

   native boolean F(Object[] var1);

   native boolean H(Object[] var1);

   native boolean y(Object[] var1);

   native void t(Object[] var1);

   native boolean r(Object[] var1);

   private static native @Nullable iq a(Object[] var0);

   native void S(Object[] var1);

   native @Nullable kV h(Object[] var1);

   native void i(Object[] var1);

   private native boolean e(Object[] var1);

   private native boolean m(Object[] var1);

   private native void q(Object[] var1);

   private native boolean a(Object[] var1);

   private static native boolean C(Object[] var0);

   private static native boolean J(Object[] var0);

   private static native boolean I(Object[] var0);

   private static native boolean P(Object[] var0);

   private native boolean x(Object[] var1);

   private native boolean b(Object[] var1);

   private native Set N(Object[] var1);

   private native @Nullable i9 X(Object[] var1);

   static {
      Loader.initClass(S.class);
      _3ed03d087faa94abe2fb2acbd76ba72c();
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

   private static native void _3ed03d087faa94abe2fb2acbd76ba72c();
}
