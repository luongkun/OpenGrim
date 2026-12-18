package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class C9 {
   private final AQ h;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public C9(xr var1) {
      long var2 = a ^ 132426495993215L;
      super();
      this.h = (AQ)b<"w">(
         (AQ)b<"w">(new AQ(var1, "Discord Activity"), true, 5642858213013475018L, var2),
         b<"Ç">(5642492441080651713L, var2),
         5642873885446764223L,
         var2
      );
      b<"w">(this.h, this::A, 5642729803183872534L, var2);
   }

   native void A(Object[] var1);

   native boolean J(Object[] var1);

   native void I(Object[] var1);

   public native void A();

   static {
      Loader.initClass(C9.class);
      _ffbb4fe7a23f1252070b69d9208dcb05();
   }

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _ffbb4fe7a23f1252070b69d9208dcb05();
}
