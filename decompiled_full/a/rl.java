package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class rl {
   private List<j9> U = new ArrayList<>();
   private List<sI> e = new ArrayList<>();
   private boolean Q;
   private List<int[]> z = new ArrayList<>();
   private List<int[]> c = new ArrayList<>();
   private static long a;
   private static String[] b;
   private static ConcurrentMap d;
   private static Map f;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map i;
   private static Object[] j;
   private static String[] k;

   @Generated
   public native List<j9> q();

   @Generated
   public native List<sI> l();

   @Generated
   public native boolean N();

   @Generated
   public native List<int[]> C();

   @Generated
   public native List<int[]> m();

   @Generated
   public native rl A(List<j9> var1);

   @Generated
   public native rl G(List<sI> var1);

   @Generated
   public native rl A(boolean var1);

   @Generated
   public native rl O(List<int[]> var1);

   @Generated
   public native rl Y(List<int[]> var1);

   @Generated
   @Override
   public native boolean equals(Object var1);

   @Generated
   protected native boolean W(Object var1);

   @Generated
   @Override
   public native int hashCode();

   @Generated
   @Override
   public native String toString();

   static {
      Loader.initClass(rl.class);
      _6f0a0ce0d0604088b653f5c1f5664a1f();
   }

   private static native Pl a(Pl var0);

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

   private static native void _6f0a0ce0d0604088b653f5c1f5664a1f();
}
