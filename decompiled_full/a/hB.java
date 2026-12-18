package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Predicate;
import native.Loader;
import org.jspecify.annotations.Nullable;

public abstract class hB extends hS {
   private final Predicate<i9> n = this::F;
   private static long cb;
   private static Object[] wb;
   private static String[] xb;

   protected hB(int var1) {
      super(var1);
   }

   @Override
   protected native Priority Q();

   @Override
   protected native boolean v();

   @Override
   protected native boolean E();

   @Override
   protected native boolean W(Pg var1);

   @Override
   protected native C01 D();

   @Override
   protected native boolean i(F_ var1);

   @Override
   protected native boolean o(F_ var1);

   protected native boolean F(i9 var1);

   protected final native boolean F(wX var1);

   private native boolean Z(Object[] var1);

   protected final native @Nullable mK U(wX var1, F_ var2);

   static {
      Loader.initClass(hB.class);
      _965288ee8a219bd177605fe9a2edc9a6();
   }

   private static native Pl a(Pl var0);

   private static native int m(long var0, long var2);

   private static native void F();

   private static native Class n(long var0, long var2);

   private static native Field g(Class var0, String var1, Class var2);

   private static native Field h(Class var0, String var1, Class var2);

   private static native Field o(long var0, long var2);

   private static native Method g(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method p(long var0, long var2);

   private static native MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite f(Lookup var0, String var1, MethodType var2);

   private static native void _965288ee8a219bd177605fe9a2edc9a6();
}
