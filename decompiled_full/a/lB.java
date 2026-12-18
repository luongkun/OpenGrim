package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class lB implements C_ {
   private final long w;
   private long Z;
   private static int[] O;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   public lB(long var1) {
      long var3 = a ^ 44563613529580L;
      super();
      this.Z = b;
      this.w = Math.max(0L, var1);
   }

   @Override
   public native cL w(mN var1);

   @Override
   public native C_ Y();

   public static void u(int[] var0) {
      O = var0;
   }

   public static int[] y() {
      return O;
   }

   static {
      Loader.initClass(lB.class);
      _d46d99374e816f1dff9a5bef1834e5a0();
   }

   private static native Pl a(Pl var0);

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

   private static native void _d46d99374e816f1dff9a5bef1834e5a0();
}
