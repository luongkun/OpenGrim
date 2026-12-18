package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import java.util.function.Function;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class zW {
   public static int x;
   private static long e;
   private final Function<w3, CompletableFuture<@Nullable bj>> X;
   private final Executor Z;
   private final List<HS> n;
   private final List<HS> R;
   private final Set<d9> Q;
   private final aZ F;
   private @Nullable CPE S;
   private boolean L;
   private int Y;
   private int P;
   private boolean J;
   private boolean T;
   private int y;
   private int r;
   private static int[] H;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   public zW(Function<w3, CompletableFuture<@Nullable bj>> var1, Executor var2) {
      long var3 = a ^ 101797592693070L;
      super();
      this.n = new ArrayList<>();
      this.R = Collections.unmodifiableList(this.n);
      this.Q = new HashSet<>();
      this.F = c<"Ñ">(5668101039694365981L, var3);
      this.X = Objects.requireNonNull(var1, null);
      this.Z = Objects.requireNonNull(var2, null);
   }

   public native void I(CPE var1, boolean var2);

   public native void G(CPE var1, boolean var2);

   public native void M();

   public native void S();

   public native List<HS> X();

   public native int z();

   public native boolean N();

   public native int u();

   public native int j();

   private native void C(Object[] var1);

   private native void b(Object[] var1);

   private native void r(Object[] var1);

   public static native void d(int[] var0);

   public static int[] L() {
      return H;
   }

   static {
      Loader.initClass(zW.class);
      _a95f73760ab06e390994480156fc4e4e();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native long b(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _a95f73760ab06e390994480156fc4e4e();
}
