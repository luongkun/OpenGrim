package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import native.Loader;

public class Bo {
   private final Map<SI, Boolean> F;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public Bo() {
      long var1 = a ^ 119120071061880L;
      super();
      this.F = new HashMap<>();
      a<"ù">(this, -6153355918531084144L, var1);
   }

   @EventHandler
   public native void S(Jb var1);

   @EventHandler
   public native void n(Jm var1);

   public native boolean p(SI var1);

   static {
      Loader.initClass(Bo.class);
      _1cd9585c9befa13843f67e2bcf8d8d1f();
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

   private static native void _1cd9585c9befa13843f67e2bcf8d8d1f();
}
