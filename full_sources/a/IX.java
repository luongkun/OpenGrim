package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class IX extends ID {
   public final M8 T3;
   public final fh T4;
   private final Vj TA;
   private float Td;
   private float TX;
   private static long ab;
   private static Object[] pb;
   private static String[] rb;

   public IX() {
      long var1 = ab ^ 72196598929952L;
      super();
      this.T3 = new M8(this, false, e<"è">(7656750360275217165L, var1));
      this.T4 = new fh();
      this.TA = new Vj(this);
      this.Td = Float.NaN;
      this.TX = Float.NaN;
   }

   @Override
   protected native void I(float var1, float var2, float var3, float var4);

   @Override
   protected native void t(CFe var1);

   private native boolean M(Object[] var1);

   static {
      Loader.initClass(IX.class);
      _c9877973dfbd86016be300f5f20e528b();
   }

   private static native Pl a(Pl var0);

   private static native int q(long var0, long var2);

   private static native void r();

   private static native Class r(long var0, long var2);

   private static native Field i(Class var0, String var1, Class var2);

   private static native Field j(Class var0, String var1, Class var2);

   private static native Field s(long var0, long var2);

   private static native Method i(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method j(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method t(long var0, long var2);

   private static native MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite e(Lookup var0, String var1, MethodType var2);

   private static native void _c9877973dfbd86016be300f5f20e528b();
}
