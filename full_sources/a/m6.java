package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import native.Loader;

class m6 {
   private final Map<UUID, jH> U = new ConcurrentHashMap<>();
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   private m6() {
   }

   public native void c(CEs var1);

   public native void x(UUID var1, int var2);

   public native boolean s(CEs var1);

   public native int y(CEs var1);

   public native void N();

   public native void I();

   static {
      Loader.initClass(m6.class);
      _a3c8b943438fb3a93dfbc76a4e23fceb();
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

   private static native void _a3c8b943438fb3a93dfbc76a4e23fceb();
}
