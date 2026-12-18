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

public class e0 {
   private static int U;
   private static int P;
   private static String O;
   private final String o;
   private int d;
   private int c;
   private static long a;
   private static String[] b;
   private static ConcurrentMap e;
   private static Map f;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map i;
   private static Object[] j;
   private static String[] k;

   private e0(String var1) {
      this.o = var1;
   }

   public static native CJQ i(String var0);

   private native CJQ c(Object[] var1);

   private native void n(Object[] var1);

   private native CJQ I(Object[] var1);

   private native C0E z(Object[] var1);

   private native CJG d(Object[] var1);

   private native void m(Object[] var1);

   private native String P(Object[] var1);

   private native CJQ B(Object[] var1);

   private native @Nullable CJQ i(Object[] var1);

   private native int P(Object[] var1);

   private native String q(Object[] var1);

   private native String d(Object[] var1);

   private native char C(Object[] var1);

   private native char W(Object[] var1);

   private native int K(Object[] var1);

   private native void d(Object[] var1);

   private static native boolean M(Object[] var0);

   private native V2 h(Object[] var1);

   static {
      Loader.initClass(e0.class);
      _72b3e067b4e097fce6b9e97c60fe3409();
   }

   private static native V2 a(V2 var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _72b3e067b4e097fce6b9e97c60fe3409();
}
