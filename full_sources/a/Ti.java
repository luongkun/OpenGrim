package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import native.Loader;

public record Ti(int Eb, int E6, int EX) implements C0U {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public Ti(wX var1) {
      this(Objects.requireNonNull(var1, null).W(), var1.O(), var1.S());
   }

   @Override
   public native boolean B(int var1, int var2, int var3);

   @Override
   public native double k(int var1, int var2, int var3);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int Eb();

   public native int E6();

   public native int EX();

   static {
      Loader.initClass(Ti.class);
      _da7f425ccb61df34342a14bb9f8482e5();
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

   private static native void _da7f425ccb61df34342a14bb9f8482e5();
}
