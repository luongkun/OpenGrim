package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.function.BiConsumer;
import native.Loader;

public class OR implements tb<DH> {
   private final Hd L;
   private final BiConsumer<M, DH> S;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public OR(Hd var1, BiConsumer<M, DH> var2) {
      this.L = Objects.requireNonNull(var1, null);
      this.S = Objects.requireNonNull(var2, null);
   }

   public native DH B(y8 var1);

   public native void V(M var1, DH var2);

   @Override
   public native void X();

   static {
      Loader.initClass(OR.class);
      _89884c107d11c11de355f8d987d03f4a();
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

   private static native void _89884c107d11c11de355f8d987d03f4a();
}
