package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class ce implements DR {
   private static long a;
   private static Object[] b;
   private static String[] c;

   @Override
   public native VM c();

   @Override
   public native VM a();

   @Override
   public native LG W();

   @Override
   public native aN g();

   @Override
   public native FD f();

   @Override
   public native QF m();

   @Override
   public native D X();

   private native Wf o(Object[] var1);

   static {
      Loader.initClass(ce.class);
      _41c5edf36abb92c41b914f0db7a63fac();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void b();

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

   private static native void _41c5edf36abb92c41b914f0db7a63fac();
}
