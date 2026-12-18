package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Map;
import native.Loader;

public class t6 {
   private final ex c;
   private final Map<Object, zD> B;
   private static long a;
   private static Object[] b;
   private static String[] d;

   public t6(ex var1) {
      long var2 = a ^ 23862036893722L;
      super();
      this.B = new IdentityHashMap<>();
      this.c = var1;
      a<"Å">(this, -1848220303183304723L, var2);
   }

   public native boolean C(Object var1, Lf var2, Priority var3);

   public native boolean v(Object var1);

   public native void j(Object var1);

   @EventHandler(priority = Priority.LOW)
   public native void y(Y5 var1);

   @EventHandler
   public native void L(Yr var1);

   static {
      Loader.initClass(t6.class);
      _2dfeda2a4f62ab6b8a43c9df742c7dea();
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

   private static native void _2dfeda2a4f62ab6b8a43c9df742c7dea();
}
