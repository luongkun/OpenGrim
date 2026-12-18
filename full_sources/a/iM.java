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

public class iM {
   private static Hj T;
   private final HA<Hj> b;
   private @Nullable WH Q;
   private static long a;
   private static Object[] c;
   private static String[] d;

   public iM() {
      this.b = new HA<>(HA.r(), T);
   }

   public native boolean J();

   public native void s(WH var1, wX var2, TI var3);

   public native @Nullable Hj G();

   public native void x();

   static {
      Loader.initClass(iM.class);
      _f9e724fce2bbbab62a1acbf053db3487();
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

   private static native void _f9e724fce2bbbab62a1acbf053db3487();
}
