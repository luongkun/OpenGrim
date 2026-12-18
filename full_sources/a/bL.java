package a;

import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class bL {
   public static int X;
   public static int L;
   public static int U;
   public static int t;
   public static int b;
   public static int c;
   public static int V;
   public static int C;
   public static int z;
   public static int P;
   public static int v;
   public static int y;
   public static int n;
   public static int W;
   public static int F;
   public static int H;
   public static long R;
   public static long h;
   public static long O;
   public static int I;
   private static long a;
   private static long[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static Object[] g;
   private static String[] i;

   public static native boolean Q(long[] var0);

   public static native @Nullable sh d(long var0);

   public static native @Nullable vw M(long var0);

   public static native void F(long var0, int var2) throws IOException;

   public static native void j(long var0, long var2, long var4, long var6, int var8, long var9) throws IOException;

   public static native @Nullable List<Q_> k(long var0);

   public static native void j();

   public static native boolean o(int var0);

   public static native boolean W(long var0);

   public static native void W(float[] var0);

   private static native String x(Object[] var0);

   private static native od d(Object[] var0);

   static {
      Loader.initClass(bL.class);
      _847ff0f52df28f83e2b438f1298b474f();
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

   private static native void _847ff0f52df28f83e2b438f1298b474f();
}
