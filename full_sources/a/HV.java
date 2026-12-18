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

public class HV {
   private i5 C = i5.Y;
   private fp K;
   private double G;
   private int u;
   private int j;
   private boolean z;
   private boolean J;
   private boolean b;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   native i5 Y(Object[] var1);

   native boolean W(Object[] var1);

   native void O(Object[] var1);

   native void k(Object[] var1);

   native boolean r(Object[] var1);

   native mz z(Object[] var1);

   native mz U(Object[] var1);

   native boolean M(Object[] var1);

   native void g(Object[] var1);

   private native boolean k(Object[] var1);

   private native void X(Object[] var1);

   private native boolean K(Object[] var1);

   private native mz t(Object[] var1);

   private native void w(Object[] var1);

   static {
      Loader.initClass(HV.class);
      _afa0a231a8538c7a963af57863f3ddee();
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

   private static native void _afa0a231a8538c7a963af57863f3ddee();
}
