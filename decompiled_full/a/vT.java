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

public class vT implements m_ {
   private static double R;
   private final bN[] g;
   private final bN[] Z;
   private final bN c;
   private final boolean o;
   private static int O;
   private static long a;
   private static String[] b;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] h;

   public vT(bN var1, bN var2, bN var3, bN var4, bN var5, bN var6, bN var7, boolean var8) {
      this.g = new bN[]{var1, var2, var3};
      this.Z = new bN[]{var4, var5, var6};
      this.c = var7;
      this.o = var8;
   }

   public native bN o(G2 var1, x var2);

   public native bN F();

   @Override
   public native cI l();

   @Override
   public native float G(x var1);

   @Override
   public native float A(x var1);

   @Override
   public native double L(G2 var1, x var2);

   @Override
   public native void k(G2 var1, x var2, double var3);

   @Override
   public native double r(G2 var1, x var2);

   @Override
   public native double D(G2 var1, x var2);

   @Override
   public native boolean p(double var1);

   @Override
   public native void x(G2 var1, n0 var2);

   public native void F();

   public native void d(CNB var1);

   public static void t(int var0) {
      O = var0;
   }

   public static int Z() {
      return O;
   }

   public static int j() {
      int var0 = Z();
      return var0 == 0 ? 71 : 0;
   }

   static {
      Loader.initClass(vT.class);
      _e1015d1723ec035fb1bdf5ed5d953d95();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _e1015d1723ec035fb1bdf5ed5d953d95();
}
