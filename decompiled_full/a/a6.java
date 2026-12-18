package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class a6 {
   private static int V;
   private final W9<wX> s;
   private final Set<wX> y;
   private final ch<wX> X;
   private int h;
   private boolean B;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public a6() {
      long var1 = a ^ 32634285122818L;
      long var10001 = var1 ^ 12745746936485L;
      int var3 = (int)((var1 ^ 12745746936485L) >>> 48);
      int var4 = (int)((var1 ^ 12745746936485L) << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      super();
      this.s = new W9<>();
      this.y = new HashSet<>();
      this.X = this::O;
   }

   native boolean X(Object[] var1);

   void t(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      b<"£">(this.s, b<"£">((wX)var1[0], 4012829845107997223L, var3), this.h, 4013138977150583438L, var3);
   }

   native boolean f(Object[] var1);

   boolean q(Object[] var1) {
      return this.y.contains(var1[0]);
   }

   native void k(Object[] var1);

   private native void O(char var1, char var2, int var3, wX var4, int var5);

   static {
      Loader.initClass(a6.class);
      _1a3b1c54afa46bef8bb555dc5a5162d5();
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

   private static native void _1a3b1c54afa46bef8bb555dc5a5162d5();
}
