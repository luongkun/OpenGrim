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

public class hN extends xC {
   private final AC w;
   private boolean S;
   private zD r;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public hN() {
      long var1 = a ^ 1598194291982L;
      super(eu.B(a<"h">(6728, 8485975342862044323L ^ var1), false, zO.c));
      this.w = new AC(this, false, true);
      this.S = (boolean)a<"h">(26847, 1679270050395061808L ^ var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void x(Y5 var1);

   private native void K(Object[] var1);

   private native boolean w(Object[] var1);

   private native void X(Object[] var1);

   private native void G(Object[] var1);

   static {
      Loader.initClass(hN.class);
      _ba63dac2a59160316bf7208b93ec8ac7();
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

   private static native void _ba63dac2a59160316bf7208b93ec8ac7();
}
