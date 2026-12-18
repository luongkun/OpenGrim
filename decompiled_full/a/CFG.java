package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public record CFG(Object eF, int ie, boolean DC, boolean DI, boolean DL, int iu, long _D, Priority Fh) {
   public static int Y;
   public static long K;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public CFG(Object eF, int ie, boolean DC, boolean DI, boolean DL, int iu, long _D, Priority Fh) {
      long var10 = a ^ 106780856028685L;
      super();
      Fh = Fh == null ? a<"n">(1357712767014501379L, var10) : Fh;
      iu = iu < 0 ? -1 : iu;
      _D = _D == -1L ? -1L : Math.max(0L, _D);
      this.eF = eF;
      this.ie = ie;
      this.DC = DC;
      this.DI = DI;
      this.DL = DL;
      this.iu = iu;
      this._D = _D;
      this.Fh = Fh;
   }

   public static native NR Q(Object var0, int var1);

   public native boolean Dy();

   public native int A(int var1);

   public native CFG r();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Object eF();

   public native int ie();

   public native boolean DC();

   public native boolean DI();

   public native boolean DL();

   public native int iu();

   public native long _D();

   public native Priority Fh();

   static {
      Loader.initClass(CFG.class);
      _c3d8883b8ded69100ac6855fb954b825();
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

   private static native void _c3d8883b8ded69100ac6855fb954b825();
}
