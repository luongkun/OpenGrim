package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Set;
import native.Loader;

public record o1(W5 ol, Map<CU, List<W5>> OJ, Map<CU, List<W5>> Oe) {
   private static int[][] p;
   private static int D;
   private static int d;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native List<o1> j(Set<wX> var0);

   private static native o1 O(List<wX> var0, Set<wX> var1);

   private static native W5 g(List<wX> var0);

   private static native List<W5> v(List<wX> var0, Set<wX> var1, Set<wX> var2, CU var3);

   private static native boolean d(wX var0, Set<wX> var1, Set<wX> var2, CU var3, CU var4);

   private static native List<W5> T(List<wX> var0, CU var1, CU var2, CU var3);

   private static native boolean Z(wX var0, wX var1, CU var2, CU var3, CU var4);

   private static native List<W5> v(List<wX> var0, Set<wX> var1, CU var2);

   private static native W5 s(W5 var0, iq var1);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native W5 ol();

   public native Map<CU, List<W5>> OJ();

   public native Map<CU, List<W5>> Oe();

   static {
      Loader.initClass(o1.class);
      _b2b47cbbeb675e192d2a21eab7b321eb();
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

   private static native void _b2b47cbbeb675e192d2a21eab7b321eb();
}
