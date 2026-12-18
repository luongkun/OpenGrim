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

public class D4 {
   static double j;
   static double c;
   private static double d;
   private static iq[] s;
   private static long a;
   private static Object[] b;
   private static String[] e;

   public static native @Nullable F9 Y(mL var0, mz var1, wX var2);

   public static native boolean o(mz var0, wX var1);

   private static native boolean h(Object[] var0);

   private static native double G(Object[] var0);

   static {
      Loader.initClass(D4.class);
      _185870efe480de7e9c984a4a1b7edea3();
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

   private static native void _185870efe480de7e9c984a4a1b7edea3();
}
