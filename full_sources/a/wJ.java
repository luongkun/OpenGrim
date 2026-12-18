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
import java.util.function.BooleanSupplier;
import native.Loader;

public class wJ {
   private final ex Z;
   private RL y;
   private boolean j;
   private final wt B;
   private final WQ D;
   private final Map<Object, BooleanSupplier> R;
   private static String[] X;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public wJ(ex var1) {
      long var2 = a ^ 55358181095454L;
      super();
      this.B = new wt();
      this.D = new WQ();
      this.R = new IdentityHashMap<>();
      this.Z = var1;
      b<"m">(this, -8245933927711253468L, var2);
   }

   @EventHandler
   public native void Z(Yr var1);

   @EventHandler(priority = Priority.LOWEST)
   public native void l(YV var1);

   public native void E(dY var1);

   @EventHandler
   public native void L(Yo var1);

   public native boolean w();

   public native boolean S();

   @EventHandler(priority = Priority.LOWEST)
   public native void x(JO var1);

   public native void Z(Object var1, Priority var2, BooleanSupplier var3);

   public native void i(Object var1);

   public native boolean l(Object var1);

   public native boolean y();

   public native boolean b(Object var1);

   public native IR K(Object var1);

   public native boolean D(Object var1);

   public native boolean m(Object var1);

   public native void Q(Object var1);

   public native void g(Object var1);

   public native boolean e(Object var1);

   public native boolean L();

   public static native RL P(bZ var0);

   public native void C(Object var1, RL var2);

   public native boolean c(RL var1);

   public native void B(Object var1);

   private native boolean K(Object[] var1);

   public static void T(String[] var0) {
      X = var0;
   }

   public static String[] G() {
      return X;
   }

   static {
      Loader.initClass(wJ.class);
      _08a3287c0ad51a83a08846edfbfdf65f();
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

   private static native void _08a3287c0ad51a83a08846edfbfdf65f();
}
