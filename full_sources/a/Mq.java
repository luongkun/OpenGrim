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
import org.jspecify.annotations.Nullable;

public class Mq {
   private final Map<Object, iJ> c = new IdentityHashMap<>();
   private int T;
   private static long a;
   private static Object[] b;
   private static String[] d;

   public native boolean w(Object var1, xF var2, Priority var3);

   public native void U();

   public native void s(Object var1);

   public native void F();

   private static native boolean v(Object[] var0);

   private static native @Nullable zD a(Object[] var0);

   static {
      Loader.initClass(Mq.class);
      _40b0589d429164891579afe514590983();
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

   private static native void _40b0589d429164891579afe514590983();
}
