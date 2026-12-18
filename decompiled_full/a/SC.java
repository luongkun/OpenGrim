package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.function.Predicate;
import native.Loader;
import org.jspecify.annotations.Nullable;

class SC implements Rx {
   final uS this$0;
   private static long a;
   private static Object[] b;
   private static String[] c;

   private SC(uS var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   public native boolean F();

   @Override
   public native boolean I(CNH var1, Predicate<CNH> var2);

   private native @Nullable o9 u(Object[] var1);

   @Override
   public native boolean O(C0K var1);

   @Override
   public native boolean Y(wX var1);

   @Override
   public native boolean P(wX var1, CNH var2);

   @Override
   public native boolean R(wX var1);

   @Override
   public native boolean r(wX var1);

   @Override
   public native boolean t(wX var1);

   private native o9 lambda$fetch$0(long var1, CNH var3, Predicate var4);

   static {
      Loader.initClass(SC.class);
      _2472bb6f367c2d3f7b1da568880d1cf5();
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

   private static native void _2472bb6f367c2d3f7b1da568880d1cf5();
}
