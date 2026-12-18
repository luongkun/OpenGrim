package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class KX {
   private static long Z;
   private static long U;
   private final Set<Object> z;
   private boolean k;
   private boolean T;
   private boolean I;
   private boolean E;
   private boolean B;
   private long C;
   private long u;
   private long x;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] h;
   private static String[] i;

   public KX() {
      long var1 = a ^ 104163806995583L;
      super();
      this.z = Collections.newSetFromMap(new IdentityHashMap<>());
      this.C = b<"t">(29249, 487624146914651086L ^ var1);
      this.u = b<"t">(14379, 365935134581121447L ^ var1);
      this.x = b<"t">(29249, 487624146914651086L ^ var1);
   }

   native boolean c(Object[] var1);

   native CPL Y(Object[] var1);

   native void a(Object[] var1);

   native void r(Object[] var1);

   native void V(Object[] var1);

   native void W(Object[] var1);

   private native void N(Object[] var1);

   private native void R(Object[] var1);

   static {
      Loader.initClass(KX.class);
      _51e8f892c8f2550b5fc73ac2b89d230c();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native long b(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _51e8f892c8f2550b5fc73ac2b89d230c();
}
