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

public class NX {
   public static NX z;
   private static int x;
   private final long[] a;
   private final long[] J;
   private final boolean[] X;
   private final int[] U;
   private static long b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   private NX(long[] var1, long[] var2, boolean[] var3, int[] var4) {
      this.a = var1;
      this.J = var2;
      this.X = var3;
      this.U = var4;
   }

   public native boolean o();

   public native boolean i(int var1, int var2, int var3, int var4, int var5, int var6);

   public native NX a(wX var1, wX var2, int var3);

   public native NX Q(wX var1, int var2);

   public native NX J(int var1);

   private native NX e(Object[] var1);

   static {
      Loader.initClass(NX.class);
      _1aa8065ca166bba99993adcf17db1166();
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

   private static native void _1aa8065ca166bba99993adcf17db1166();
}
