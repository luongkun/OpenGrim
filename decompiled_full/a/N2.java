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

public class N2 extends Nt<C0H> {
   private static long a;
   private static Object[] c;
   private static String[] f;

   public N2() {
      long var1 = a ^ 92389272216295L;
      long var3 = var1 ^ 95248481194495L;
      super(m(new Object[]{null, var3}));
   }

   public N2(zr var1) {
      long var2 = a ^ 39733604715750L;
      long var4 = var2 ^ 42352626794494L;
      super(m(new Object[]{var1, var4}));
   }

   private static native List m(Object[] var0);

   static {
      Loader.initClass(N2.class);
      _3c7ff37c9da41b45dbe472d951f04ef1();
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

   private static native void _3c7ff37c9da41b45dbe472d951f04ef1();
}
