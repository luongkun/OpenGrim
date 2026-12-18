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

public class y5 {
   private static String[] w;
   private static int R;
   public final LM<mB> D;
   final LM<v5> l;
   public final LA g;
   final HO N;
   public final HO P;
   public final SW X;
   public final HO t;
   private final Runnable n;
   private @Nullable AG Q;
   private int J;
   private int o;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long e;
   private static Object[] f;
   private static String[] h;

   public y5(Uj var1, Oz var2, Runnable var3) {
      long var4 = a ^ 29774710999910L;
      long var6 = var4 ^ 57048464580149L;
      String[] var10000 = b<"E">(-623064165466513L, var4);
      super();
      String[] var8 = var10000;
      this.n = var3;
      this.D = b<"l">(var1, a<"l">(22198, 8115018157053643195L ^ var4), -3797455691708213L, var4);
      this.l = b<"l">(var1, w.length, -3797455691708213L, var4);
      int var9 = 0;

      while (true) {
         if (var9 < w.length) {
            try {
               b<"l">(this.l, new v5(var9, w[var9]), -3815093310369111L, var4);
               if (var8 == null) {
                  break;
               }

               var9++;
               if (var8 != null) {
                  continue;
               }
            } catch (NumberFormatException var10) {
               throw b<"E">(var10, -1867916032892682L, var4);
            }
         }

         this.g = b<"l">(var1, a<"l">(1854, 8942815800694233141L ^ var4), -3659540113525709L, var4);
         b<"l">(this.g, w[0], -673517059648643L, var4);
         this.N = b<"l">(var1, false, -937789849294697L, var4);
         this.P = b<"l">(var1, false, -937789849294697L, var4);
         this.X = new SW(var1, var2, this::e);
         this.t = b<"l">(var1, false, -937789849294697L, var4);
         break;
      }
   }

   native void B(Object[] var1);

   native void E(Object[] var1);

   native void W(Object[] var1);

   native void Q(Object[] var1);

   native void X(Object[] var1);

   public native void L(int var1);

   public native void q();

   public native void i();

   public native void I();

   public native void w(int var1);

   native void f(Object[] var1);

   public native void d(int var1, float var2);

   public native void f(int var1, CharSequence var2);

   public native void s(int var1, CharSequence var2);

   public native void m(int var1, CharSequence var2);

   public native void D(int var1);

   native void z(Object[] var1);

   native void v(Object[] var1);

   private native void e(long var1, od var3);

   private native void u(Object[] var1);

   private native float y(Object[] var1);

   private native int m(Object[] var1);

   private native void I(Object[] var1);

   private native void T(Object[] var1);

   private native void y(Object[] var1);

   static {
      Loader.initClass(y5.class);
      _d0a651908ae6c8058765e0c954f16b23();
   }

   private static native NumberFormatException a(NumberFormatException var0);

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

   private static native void _d0a651908ae6c8058765e0c954f16b23();
}
