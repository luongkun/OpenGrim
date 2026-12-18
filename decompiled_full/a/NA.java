package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import native.Loader;

public class NA extends Nt<C0y> {
   private static long a;
   private static long c;
   private static Object[] f;
   private static String[] g;

   public NA() {
      long var1 = a ^ 131858809929320L;
      long var3 = var1 ^ 60630386314205L;
      super(e(new Object[]{null, var3}));
   }

   public NA(CEs var1) {
      long var2 = a ^ 28953354765429L;
      long var4 = var2 ^ 99632022041024L;
      super(e(new Object[]{var1, var4}));
   }

   private static native List e(Object[] var0);

   static {
      Loader.initClass(NA.class);
      _dc06a51b05f5941852a02215021d6e31();
   }

   private static native Pl b(Pl var0);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _dc06a51b05f5941852a02215021d6e31();
}
