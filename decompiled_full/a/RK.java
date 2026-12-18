package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class RK {
   private M3 i;
   private CNb H;
   private lz n;
   private mK x;
   private boolean S;
   private boolean E;
   private static boolean k;
   private static long a;
   private static Object[] b;
   private static String[] c;

   private RK(long var1) {
      var1 = a ^ var1;
      super();
      this.i = a<"º">(8062155737692302682L, var1);
      this.H = CNb.b;
   }

   public native RK f(M3 var1);

   public native RK R(CNb var1);

   public native RK O(lz var1);

   public native RK w(mK var1);

   public native RK w(boolean var1);

   public native RK K(boolean var1);

   public native Lf f();

   public static void p(boolean var0) {
      k = var0;
   }

   public static boolean j() {
      return k;
   }

   public static boolean t() {
      boolean var0 = j();
      return !var0;
   }

   static {
      Loader.initClass(RK.class);
      _57f495e49b629073523ba0d187c2d943();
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

   private static native void _57f495e49b629073523ba0d187c2d943();
}
