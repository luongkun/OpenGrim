package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class hI extends xC {
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   public hI() {
      long var1 = a ^ 40219984720197L;
      super(eu.B((int)b, false, zO.c));
   }

   @EventHandler
   public native void M(YW var1);

   private native boolean p(Object[] var1);

   private native double L(Object[] var1);

   private native double N(Object[] var1);

   private native void W(Object[] var1);

   static {
      Loader.initClass(hI.class);
      _9c511db0ee0a715e5116755b9fe4d742();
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

   private static native void _9c511db0ee0a715e5116755b9fe4d742();
}
