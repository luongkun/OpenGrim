package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import native.Loader;

public class Wd {
   private static Map<wX, Long> b;
   private static long a;
   private static long c;
   private static Object[] d;
   private static String[] e;

   public Wd() {
      long var1 = a ^ 107986737248561L;
      super();
      a<"M">(this, 3585325821868967176L, var1);
   }

   @EventHandler
   public native void P(Yr var1);

   @EventHandler
   public native void T(Y5 var1);

   @EventHandler
   public native void W(Yt var1);

   public native boolean j(Lf var1);

   private static native boolean p(Object[] var0);

   public static native boolean d(wX var0);

   private static native void r(Object[] var0);

   static {
      Loader.initClass(Wd.class);
      _bcb5bfb92affaae162f0df85aa145862();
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

   private static native void _bcb5bfb92affaae162f0df85aa145862();
}
