package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Hl {
   private final w9 w;
   private final double o;
   private static String[] U;
   private static long a;
   private static Object[] b;
   private static String[] c;

   private Hl(w9 var1, double var2) {
      this.w = var1;
      this.o = var2;
   }

   public static native Hl i(long var0);

   public static native Hl Z(double var0);

   public native boolean o();

   public native double F();

   public static void m(String[] var0) {
      U = var0;
   }

   public static String[] G() {
      return U;
   }

   static {
      Loader.initClass(Hl.class);
      _9fa1772f94aca5cc8a48e8b7edf2002d();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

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

   private static native void _9fa1772f94aca5cc8a48e8b7edf2002d();
}
