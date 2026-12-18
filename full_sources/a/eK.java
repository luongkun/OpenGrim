package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public record eK(wX hR, iq lI, CPK RK, M3 b9, CNb JS, boolean ao) {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public eK(wX hR, iq lI, CPK RK, M3 b9, CNb JS, boolean ao) {
      long var7 = a ^ 77639338436050L;
      super();
      lI = lI == null ? a<"Û">(3303415711425947235L, var7) : lI;
      RK = RK == null ? CPK.Z : RK;
      b9 = b9 == null ? a<"Û">(3303883016809046413L, var7) : b9;
      JS = JS == null ? CNb.b : JS;
      this.hR = hR;
      this.lI = lI;
      this.RK = RK;
      this.b9 = b9;
      this.JS = JS;
      this.ao = ao;
   }

   public static native eK T(wX var0, iq var1);

   public static native eK i(wX var0, iq var1);

   public static native eK W(wX var0, iq var1);

   public native eK R(boolean var1);

   private static native eK K(wX var0, iq var1, CPK var2);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native wX hR();

   public native iq lI();

   public native CPK RK();

   public native M3 b9();

   public native CNb JS();

   public native boolean ao();

   static {
      Loader.initClass(eK.class);
      _a4f152f58b9473ca4f537031f06be269();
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

   private static native void _a4f152f58b9473ca4f537031f06be269();
}
