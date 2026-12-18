package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import native.Loader;

public class Fc {
   private zr R;
   private List<zr> H = List.of();
   private static long a;
   private static Object[] b;
   private static String[] c;

   public Fc() {
      this.R = null;
   }

   public native zr g();

   public native void K(zr var1);

   public native void A();

   public native void C(Predicate<zr> var1);

   public native void u(NY var1);

   public native void g(float var1, Wg var2);

   private native Optional k(Object[] var1);

   private native boolean T(Object[] var1);

   static {
      Loader.initClass(Fc.class);
      _1181a34f898138134c41ed62b4be264b();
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

   private static native void _1181a34f898138134c41ed62b4be264b();
}
