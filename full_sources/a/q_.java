package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class q_ extends q6 {
   public final Mk VD;
   private static long ab;
   private static Object[] gb;
   private static String[] tb;

   public q_() {
      long var1 = ab ^ 63226648562159L;
      super();
      this.VD = new Mk(this, 250.0F, e<"ì">(6693776448332712405L, var1));
   }

   static native float J(Object[] var0);

   @Override
   protected native void I(float var1, float var2, float var3, float var4);

   static {
      Loader.initClass(q_.class);
      _005c483c431589a20885cb1d996decb4();
   }

   private static native Pl a(Pl var0);

   private static native int q(long var0, long var2);

   private static native void n();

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

   private static native void _005c483c431589a20885cb1d996decb4();
}
