package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class DC {
   public static DC d;
   private final Wm w;
   private final RT t;
   private final int S;
   private final float J;
   private final boolean c;
   private final boolean V;
   private final boolean H;
   private static long a;
   private static Object[] b;
   private static String[] e;

   private DC(de var1) {
      this.w = var1.V;
      this.t = var1.Q;
      this.S = var1.s;
      this.J = var1.g;
      this.c = var1.Y;
      this.V = var1.J;
      this.H = var1.d;
   }

   public static native de E(Wm var0);

   public native xF O(TU var1);

   public native xF M(TU var1, @Nullable SI var2);

   public native xF Q(mz var1);

   public xF t(mz var1, @Nullable SI var2) {
      long var3 = a ^ 122625970232621L;

      try {
         if (var2 == null) {
            return new xF(
               this, 1, a<"À">(var1, 2217779724042516286L, var3), a<"À">(var1, 2216226358190805937L, var3), a<"À">(var1, 2217477859823463981L, var3), null
            );
         }
      } catch (Pl var7) {
         throw a<"ý">(var7, 2217654080299823009L, var3);
      }

      float var5 = a<"Ú">(a<"Ú">(a<"ý">(2216103676077085227L, var3), 2217711030486230384L, var3), false, 2216284460597279046L, var3);
      mz var6 = a<"Ú">(var1, a<"Ú">(var2, var5, 2216047789392927147L, var3), 2217547183454529572L, var3);
      return new xF(this, 2, a<"À">(var6, 2217779724042516286L, var3), a<"À">(var6, 2216226358190805937L, var3), a<"À">(var6, 2217477859823463981L, var3), var2);
   }

   native Wm I(Object[] var1);

   RT s(Object[] var1) {
      return this.t;
   }

   native int F(Object[] var1);

   native float M(Object[] var1);

   native boolean M(Object[] var1);

   boolean x(Object[] var1) {
      return this.V;
   }

   native boolean E(Object[] var1);

   static {
      Loader.initClass(DC.class);
      _be4c85609ce7a564f401a6c8c7590719();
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

   private static native void _be4c85609ce7a564f401a6c8c7590719();
}
