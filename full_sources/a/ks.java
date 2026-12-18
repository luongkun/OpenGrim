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

class ks {
   private final int H;
   private final aZ U;
   private HS w;
   private @Nullable Boolean c;
   private boolean g;
   private int S;
   private boolean G;
   private long r;
   private static long a;
   private static Object[] b;
   private static String[] d;

   private ks(int var1, int var2, int var3, HS var4, int var5) {
      long var6 = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      super();
      this.U = a<"À">(-8536636221768937797L, var6);
      this.H = var1;
      this.w = var4;
   }

   static {
      Loader.initClass(ks.class);
      _f61d79776ce39d322683f3a92aa4535f();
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

   private static native void _f61d79776ce39d322683f3a92aa4535f();
}
