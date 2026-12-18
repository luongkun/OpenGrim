package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class ER {
   private final Map<Object, xF> Z;
   private final Mq q;
   private final double[] N;
   private final double[] e;
   private final CJX A;
   private final av a;
   private @Nullable xF x;
   private @Nullable xF T;
   private @Nullable TU F;
   private @Nullable TU B;
   private volatile TU o;
   private static AY[] d;
   private static long b;
   private static long[] c;
   private static ConcurrentMap f;
   private static Map g;
   private static long h;
   private static Object[] i;
   private static String[] j;

   public ER() {
      long var1 = b ^ 2268061733631L;
      super();
      this.Z = new IdentityHashMap<>();
      b<"z">(-3255870316809799657L, var1);
      this.q = new Mq();
      this.N = new double[a<"o">(16229, 6274534695576537168L ^ var1)];

      try {
         this.e = new double[3];
         this.A = new CJX();
         this.a = new av();
         this.o = b<"z">(0.0F, 0.0F, -3257666872625834681L, var1);
         b<"z">(this, -3255080064555186446L, var1);
         if (!b<"z">(-3251907823808734433L, var1)) {
            b<"z">(new AY[3], -3254277909477757132L, var1);
         }
      } catch (Pl var4) {
         throw b<"z">(var4, -3251685289114169753L, var1);
      }
   }

   public native TU y();

   public native @Nullable xF m();

   public native @Nullable TU I();

   public native void b(Object var1, TU var2, zr var3, DC var4, Priority var5);

   public native void s(Object var1, TU var2, DC var3, Priority var4);

   public native void S(Object var1, mz var2, DC var3, Priority var4);

   public native void K(Object var1, mz var2, zr var3, DC var4, Priority var5);

   public native void O(Object var1, xF var2, Priority var3);

   public native void P(Object var1, xF var2, Priority var3);

   public native void c(xC var1);

   public native void V(xC var1, int var2);

   public native void z();

   private native void D(Object[] var1);

   public native int B(xF var1);

   private native void j(Object[] var1);

   public native void H(float var1);

   public native void z(double var1, double var3);

   @EventHandler
   public native void r(YN var1);

   public native void V(mZ var1);

   public native void b(mZ var1);

   @EventHandler
   public native void i(Yr var1);

   @EventHandler
   public native void v(Ya var1);

   public native boolean s();

   public native long l(float var1, float var2);

   public native void t();

   private native void A(Object[] var1);

   private native @Nullable xF C(Object[] var1);

   private native @Nullable xF Z(Object[] var1);

   private native void q(Object[] var1);

   private static native TU j(Object[] var0);

   private static native boolean m(Object @Nullable [] var0);

   private static native TU L(Object[] var0);

   private static native boolean h(Object[] var0);

   @Generated
   public native @Nullable TU Y();

   @Generated
   public native @Nullable TU p();

   @Generated
   public native TU R();

   public static void T(AY[] var0) {
      d = var0;
   }

   public static AY[] X() {
      return d;
   }

   static {
      Loader.initClass(ER.class);
      _a26c4f6e616dda6a6a38fba71a4bda15();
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

   private static native void _a26c4f6e616dda6a6a38fba71a4bda15();
}
