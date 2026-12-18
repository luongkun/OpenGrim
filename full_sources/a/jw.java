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

public enum jw {
   d,
   v,
   M,
   S,
   H,
   y;

   private static int x;
   private static int B;
   private final double V;
   private final boolean q;
   private final String Y;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   jw(double var3, boolean var5, String var6) {
      this.V = var3;
      this.q = var5;
      this.Y = var6;
   }

   public double H() {
      return this.V;
   }

   public native String z();

   public boolean e() {
      return this.q;
   }

   public static native boolean h(i9 var0);

   public static native @Nullable NK J(dw var0, int var1, int var2, int var3, i9 var4);

   private static native NK M(dw var0, int var1, int var2, int var3, i9 var4);

   private static native @Nullable NK O(dw var0, int var1, int var2, int var3);

   private static native @Nullable NK g(dw var0, int var1, int var2, int var3, i9 var4);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(jw.class);
      _81bc8ec9308e1fdb7b02ac216f19550f();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _81bc8ec9308e1fdb7b02ac216f19550f();
}
