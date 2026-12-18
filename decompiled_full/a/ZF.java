package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import native.Loader;

public record ZF(List<wX> WV, int i1) implements C0U {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public ZF(List<wX> WV, int i1) {
      Objects.requireNonNull(WV, null);
      if (WV.isEmpty()) {
         throw new IllegalArgumentException((String)null);
      }

      if (i1 <= 0) {
         throw new IllegalArgumentException((String)null);
      }

      WV = List.copyOf(WV);
      this.WV = WV;
      this.i1 = i1;
   }

   @Override
   public native boolean B(int var1, int var2, int var3);

   @Override
   public native double k(int var1, int var2, int var3);

   private native double j(int var1, int var2);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native List<wX> WV();

   public native int i1();

   static {
      Loader.initClass(ZF.class);
      _0cfeb7784e8a4fd5ff9addabe676f354();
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

   private static native void _0cfeb7784e8a4fd5ff9addabe676f354();
}
