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

public class pk {
   private static int E;
   private static int j;
   private static int L;
   private static int k;
   private static int b;
   private static int T;
   private static int Q;
   private static int x;
   private static int y;
   private static AY[] F;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public static native Ta p(Tc var0, Pg var1);

   private static native int b(Object[] var0);

   private static native @Nullable String[] d(Object[] var0);

   private static native String y(Object[] var0);

   private static native boolean[] v(Object[] var0);

   private static native int R(Object[] var0);

   private static native String i(Object[] var0);

   public static void z(AY[] var0) {
      F = var0;
   }

   public static AY[] h() {
      return F;
   }

   static {
      Loader.initClass(pk.class);
      _cfbefa30d7273787877744ea2153da67();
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

   private static native void _cfbefa30d7273787877744ea2153da67();
}
