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

public class hC extends xC {
   private final AQ w;
   private final AQ G;
   private final bE A;
   private final AC I;
   private final AV R;
   private final aZ p;
   private boolean z;
   private int s;
   private boolean F;
   private zD J;
   private xF D;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public hC() {
      long var1 = a ^ 28321451815355L;
      super(eu.B(119, false, zO.c));
      this.w = (AQ)b<"Ö">(new AQ(this, "Auto Jump"), true, 4452481074178037524L, var1);
      this.G = (AQ)b<"Ö">(new AQ(this, "Auto Aim"), true, 4452481074178037524L, var1);
      this.A = b<"Ö">(new bE(this, "Activation Key"), b<"w">(4455641795873119378L, var1), 4452760419448488092L, var1);
      this.I = new AC(this, false, true);
      this.R = new AV(this);
      this.p = b<"µ">(4455394016908231832L, var1);
      b<"Ö">(this.R, this.G::f, 4453772066964961787L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void Y(Yh var1);

   @EventHandler
   public native void G(Y4 var1);

   @EventHandler
   public native void H(YV var1);

   @EventHandler
   public native void a(Yr var1);

   @EventHandler
   public native void e(Ya var1);

   private native boolean B(Object[] var1);

   private native int a(Object[] var1);

   private static native TU l(Object[] var0);

   private native boolean U(Object[] var1);

   private native boolean y(Object[] var1);

   private native void L(Object[] var1);

   private native void a(Object[] var1);

   static {
      Loader.initClass(hC.class);
      _3a04b6b607fd6ba3e1e3d514b62c0731();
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

   private static native void _3a04b6b607fd6ba3e1e3d514b62c0731();
}
