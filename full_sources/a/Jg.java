package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.Duration;
import native.Loader;

public class Jg {
   private final int Q;
   private final long K;
   private double b;
   private long k;
   private static String q;
   private static long a;
   private static Object[] c;
   private static String[] d;

   private Jg(int var1, Duration var2) {
      this.Q = Math.max(1, var1);
      this.K = Math.max(1L, var2.toNanos());
      this.b = this.Q;
      this.k = System.nanoTime();
   }

   public static native Jg G(int var0, Duration var1);

   public synchronized native boolean x();

   private native void y(Object[] var1);

   public static void q(String var0) {
      q = var0;
   }

   public static native String d();

   static {
      Loader.initClass(Jg.class);
      _868c226ae2a88664c4b91758c1dd970e();
   }

   private static native Pl a(Pl var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _868c226ae2a88664c4b91758c1dd970e();
}
