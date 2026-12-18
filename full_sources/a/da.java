package a;

import java.io.IOException;
import java.lang.foreign.MemorySegment;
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

public class da {
   public static int J;
   public static int q;
   public static int M;
   public static int C;
   public static int e;
   private static int p;
   private static int d;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public static native boolean i();

   public static native int[] d();

   public static native boolean t();

   public static native long y(int var0, String var1);

   public static native long W(int var0, String var1);

   public static native int[] y(long var0, int var2);

   public static native long d(String var0, float[] var1, int[] var2);

   public static native long R(long var0, MemorySegment var2, MemorySegment var3);

   public static native void M(String var0, int var1) throws IOException;

   public static native void V(String var0, long var1, long var3, long var5, int var7, long var8) throws IOException;

   public static native long[] T(String var0);

   public static native void i(long var0, int var2, int var3) throws IOException;

   public static native void C(long var0, int var2, long var3, long var5, long var7, int var9, long var10) throws IOException;

   public static native boolean l(long var0);

   public static native void e();

   public static native boolean q(long var0, float var2);

   public static native void L(long var0, int var2) throws IOException;

   public static native void x(long var0, long var2, long var4, long var6, int var8, long var9) throws IOException;

   static {
      Loader.initClass(da.class);
      _cbb0951f244e59c81a98affb4fe8ce02();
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

   private static native void _cbb0951f244e59c81a98affb4fe8ce02();
}
