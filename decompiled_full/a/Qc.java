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

public class Qc {
   public final LM<C0O> P;
   public final P5 B;
   public final LA k;
   public final HO v;
   public final HO a;
   public final HO t;
   private @Nullable Af h;
   private @Nullable String R;
   private @Nullable String y;
   private static long b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public Qc(Uj var1) {
      long var2 = b ^ 133801109136773L;
      super();
      this.P = b<"Î">(var1, a<"n">(28448, 13391373066968065L ^ var2), -6507345287969224442L, var2);
      this.B = new P5(var1);
      this.k = b<"Î">(var1, 3, -6507156988802657282L, var2);
      this.v = b<"Î">(var1, false, -6507093448107647700L, var2);
      this.a = b<"Î">(var1, false, -6507093448107647700L, var2);
      this.t = b<"Î">(var1, true, -6507093448107647700L, var2);
   }

   native void h(Object[] var1);

   native void p(Object[] var1);

   native void z(Object[] var1);

   native void Y(Object[] var1);

   native void i(Object[] var1);

   native void o(Object[] var1);

   native void k(Object[] var1);

   native void s(Object[] var1);

   native void w(Object[] var1);

   native void q(Object[] var1);

   static {
      Loader.initClass(Qc.class);
      _83db3803227a0faec422835df32d2f31();
   }

   private static native NumberFormatException a(NumberFormatException var0);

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

   private static native void _83db3803227a0faec422835df32d2f31();
}
