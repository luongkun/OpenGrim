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

public class NR {
   private final int i;
   private final Object w;
   private boolean r;
   private boolean F;
   private boolean U;
   private int N;
   private long K;
   private Priority s;
   private static int p;
   private static long a;
   private static long b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   private NR(Object var1, int var2, long var3) {
      var3 = a ^ var3;
      super();
      this.N = (int)b;
      this.K = a<"o">(24379, 7977961455977298860L ^ var3);
      this.s = b<"l">(-8038397742953130638L, var3);
      this.w = var1;
      this.i = var2;
   }

   public native NR j(boolean var1);

   public native NR v(boolean var1);

   public native NR w(boolean var1);

   public native NR H(int var1);

   public native NR R(long var1);

   public native NR M();

   public native NR O(Priority var1);

   public native CFG d();

   public static void Q(int var0) {
      p = var0;
   }

   public static int i() {
      return p;
   }

   public static int G() {
      int var0 = i();
      return var0 == 0 ? 61 : 0;
   }

   static {
      Loader.initClass(NR.class);
      _e66cc8ac8467ae630a8a3e0199371493();
   }

   private static native Pl a(Pl var0);

   private static native long a(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _e66cc8ac8467ae630a8a3e0199371493();
}
