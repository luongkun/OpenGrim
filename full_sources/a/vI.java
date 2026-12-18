package a;

import java.lang.foreign.MemorySegment;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.IntBinaryOperator;
import native.Loader;

public class vI {
   public static int x;
   public static int u;
   public static int L;
   public static int s;
   public static int o;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native void c(IntBinaryOperator var0);

   public static native int L(int var0, MemorySegment var1, MemorySegment var2, int var3);

   public static native int P(MemorySegment var0);

   public static native int D(MemorySegment var0);

   public static native int n(MemorySegment var0);

   public static native int t(int var0, MemorySegment var1, MemorySegment var2, int var3);

   public static native int h(MemorySegment var0);

   public static native int y(int var0, MemorySegment var1, MemorySegment var2, int var3);

   public static native int n(int var0, MemorySegment var1, MemorySegment var2, int var3);

   public static native int f(int var0, MemorySegment var1);

   public static native int q(int var0, MemorySegment var1, MemorySegment var2, int var3, MemorySegment var4);

   public static native int L(int var0, MemorySegment var1, MemorySegment var2, int var3, MemorySegment var4);

   static {
      Loader.initClass(vI.class);
      _94af2801c5753ae86dc2dea104fce620();
   }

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

   private static native void _94af2801c5753ae86dc2dea104fce620();
}
