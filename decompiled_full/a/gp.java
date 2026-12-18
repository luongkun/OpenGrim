package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class gp implements e3 {
   private final List<? extends Zt> m;
   private final qk Z;
   private final Consumer<N9> o;
   final LA J;
   final iG U;
   final LM<fl> T;
   private final CN8<Zt> R;
   private final CN8<Void> K;
   private float l;
   private float c;
   private static long a;
   private static String[] b;
   private static ConcurrentMap d;
   private static Map e;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map i;
   private static Object[] j;
   private static String[] k;

   public gp(Uj var1, List<? extends Zt> var2, qk var3, Consumer<N9> var4) {
      long var5 = a ^ 32934152051947L;
      super();
      this.m = List.copyOf(var2);
      this.Z = var3;
      this.o = var4;
      this.J = c<"Á">(var1, b<"w">(13563, 3782722855950101464L ^ var5), -440568009932357862L, var5);
      this.U = new iG(var1);
      c<"Á">(this.U.C, true, -441170588603249507L, var5);
      this.T = c<"Á">(var1, b<"w">(9882, 1741379477029534098L ^ var5), -440867633771812347L, var5);
      this.R = new CN8<>(var1);
      this.K = new CN8<>(var1);
   }

   native LM U(Object[] var1);

   native LM e(Object[] var1);

   public native boolean d();

   @Override
   public native void F(int var1, float var2, float var3);

   @Override
   public native void D(int var1);

   @Override
   public native void M(float var1, float var2);

   public native void Y(float var1, float var2);

   public native void p();

   native void c(Object[] var1);

   native void q(Object[] var1);

   native void h(Object[] var1);

   native void l(Object[] var1);

   private native @Nullable Zt W(Object[] var1);

   private static native String g(Object[] var0);

   static {
      Loader.initClass(gp.class);
      _44e50548b9c7ce6416fab65e76e56b8d();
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

   private static native void _44e50548b9c7ce6416fab65e76e56b8d();
}
