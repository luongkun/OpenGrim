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

public class IZ extends IF {
   private static vQ eU;
   private final Vs eN = new Vs(this);
   private @Nullable Le e0;
   private @Nullable f e7;
   private boolean ex;
   private float eE;
   private static long ab;
   private static Object[] db;
   private static String[] eb;

   @Override
   protected native void v(boolean var1);

   @Override
   protected native void I(float var1, float var2, float var3, float var4);

   private native void J(Object[] var1);

   private native void L(Object[] var1);

   static {
      Loader.initClass(IZ.class);
      _45e660f86b768c070f4d0e453df6fa59();
   }

   private static native Pl a(Pl var0);

   private static native int i(long var0, long var2);

   private static native void f();

   private static native Class j(long var0, long var2);

   private static native Field e(Class var0, String var1, Class var2);

   private static native Field f(Class var0, String var1, Class var2);

   private static native Field k(long var0, long var2);

   private static native Method e(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method f(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method l(long var0, long var2);

   private static native MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _45e660f86b768c070f4d0e453df6fa59();
}
