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

public class Ig extends ID {
   private static float dH;
   public final fh dD = new fh();
   private static long ab;
   private static Object[] pb;
   private static String[] rb;

   @Override
   protected native void t(CFe var1);

   @Override
   protected native void f(CFR var1);

   private native boolean M(Object[] var1);

   private static native @Nullable Il W(Object[] var0);

   static {
      Loader.initClass(Ig.class);
      _d6afd02ad37f7932276890c986988f06();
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

   private static native void _d6afd02ad37f7932276890c986988f06();
}
