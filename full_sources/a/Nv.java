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

public class Nv extends Nt<C01> {
   private static long a;
   private static long c;
   private static Object[] f;
   private static String[] g;

   public Nv() {
      long var1 = a ^ 97194297054401L;
      long var3 = var1 ^ 134997351171766L;
      super(N(new Object[]{var3, null}));
   }

   public Nv(CEs var1) {
      long var2 = a ^ 89069166841480L;
      long var4 = var2 ^ 127132150373631L;
      super(N(new Object[]{var4, var1}));
   }

   private static native List N(Object[] var0);

   static {
      Loader.initClass(Nv.class);
      _0bab849a8039b8483c27dc234265728e();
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

   private static native void _0bab849a8039b8483c27dc234265728e();
}
