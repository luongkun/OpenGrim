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
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class jl {
   private final Consumer<EP> i;
   private final Consumer<E0> E;
   private final Consumer<E0> V;
   final LA Y;
   final HO B;
   final HO H;
   private final CN8<E0> u;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public jl(Uj var1, Consumer<EP> var2, Consumer<E0> var3, Consumer<E0> var4) {
      long var5 = a ^ 108799667406659L;
      super();
      this.i = var2;
      this.E = var3;
      this.V = var4;
      this.Y = b<"æ">(var1, a<"t">(27769, 7218486100509767405L ^ var5), -3479233998133788885L, var5);
      this.B = b<"æ">(var1, false, -3478710517708271392L, var5);
      this.H = b<"æ">(var1, false, -3478710517708271392L, var5);
      b<"Y">(-3479408343267239336L, var5);
      this.u = new CN8<>(var1);

      try {
         if (!b<"Y">(-3480028575541962157L, var5)) {
            b<"Y">(new int[1], -3478528126070439737L, var5);
         }
      } catch (Pl var8) {
         throw b<"Y">(var8, -3479847145441674379L, var5);
      }
   }

   public native void Z(E0 var1);

   public native @Nullable E0 Y();

   public native boolean r();

   public native void d();

   native LM K(Object[] var1);

   native void g(Object[] var1);

   native void G(Object[] var1);

   native void E(Object[] var1);

   native void A(Object[] var1);

   private native @Nullable String I(Object[] var1);

   static {
      Loader.initClass(jl.class);
      _928e2334f3ccb3876c3d183744636da9();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _928e2334f3ccb3876c3d183744636da9();
}
