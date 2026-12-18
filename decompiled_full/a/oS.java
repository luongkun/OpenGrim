package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class oS {
   final Ra e = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
   final Ra T = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
   final Ra P = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
   final Ra y = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
   final Ra Z = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
   final Ra w = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
   final Ra K = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
   float J;
   private static long a;
   private static Object[] b;
   private static String[] c;

   native void i(Object[] var1);

   static {
      Loader.initClass(oS.class);
      _e39475ee52bd43f89d231334c3111a7d();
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

   private static native void _e39475ee52bd43f89d231334c3111a7d();
}
