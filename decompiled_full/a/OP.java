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
import java.util.function.Supplier;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class OP {
   private final ta d;
   private final Supplier<List<k7>> g;
   public final HO m;
   public final HO N;
   public final LM<pq> E;
   public final LM<Vg> w;
   public final LM<Gs> J;
   final LM<Ds> W;
   public final Lu o;
   final Lu i;
   public final Lu F;
   private int v;
   private int r;
   private int D;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static long[] f;
   private static ConcurrentMap h;
   private static Map j;
   private static long k;
   private static Object[] l;
   private static String[] n;

   public OP(Uj var1, ta var2, Supplier<List<k7>> var3) {
      long var4 = a ^ 97174494990966L;
      super();
      int var10000 = c<"Ñ">(5595511708884836823L, var4);
      this.d = var2;
      this.g = var3;
      int var6 = var10000;

      try {
         this.m = c<"L">(var1, false, 5595125161380045749L, var4);
         this.N = c<"L">(var1, true, 5595125161380045749L, var4);
         this.E = c<"L">(var1, 4, 5594859263124908710L, var4);
         this.w = c<"L">(var1, b<"q">(22143, 411315893627625474L ^ var4), 5594859263124908710L, var4);
         this.J = c<"L">(var1, b<"q">(22143, 411315893627625474L ^ var4), 5594859263124908710L, var4);
         this.W = c<"L">(var1, b<"q">(25622, 5254700712111641194L ^ var4), 5594859263124908710L, var4);
         this.o = c<"L">(var1, 0, 5595317583720602332L, var4);
         this.i = c<"L">(var1, 0, 5595317583720602332L, var4);
         this.F = c<"L">(var1, 0, 5595317583720602332L, var4);
         if (!c<"Ñ">(5595250890191538883L, var4)) {
            c<"Ñ">(++var6, 5595590693110702917L, var4);
         }
      } catch (Pl var7) {
         throw c<"Ñ">(var7, 5594988948798090537L, var4);
      }
   }

   native void W(Object[] var1);

   native void e(Object[] var1);

   public native void Z(int var1);

   native void X(Object[] var1);

   public native void N(int var1);

   native void G(Object[] var1);

   public native void u(int var1, boolean var2);

   public native void Z(int var1, boolean var2);

   public native void I(int var1, int var2);

   public native void K(int var1);

   native void f(Object[] var1);

   public native void k(int var1, int var2);

   native void A(Object[] var1);

   native void T(Object[] var1);

   native void s(Object[] var1);

   public native void L(int var1);

   native void S(Object[] var1);

   native void P(Object[] var1);

   native @Nullable Gs T(Object[] var1);

   native void K(Object[] var1);

   native void a(Object[] var1);

   private native int Y(Object[] var1);

   private native List T(Object[] var1);

   private native void z(Object[] var1);

   private native void Z(Object[] var1);

   private static native boolean s(Object[] var0);

   private static native boolean Q(Object[] var0);

   private native void t(Object[] var1);

   static {
      Loader.initClass(OP.class);
      _bfff6926c50113f4b01bd2301f8abfe8();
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

   private static native void _bfff6926c50113f4b01bd2301f8abfe8();
}
