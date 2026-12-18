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

class aQ implements v8 {
   final List val$values;
   final String val$opts;
   private static long a;
   private static String b;
   private static Object[] c;
   private static String[] d;

   aQ(CFz var1, List var2, String var3) {
      this.val$values = var2;
      this.val$opts = var3;
      Objects.requireNonNull(var1);
      super();
   }

   @Override
   public native Oo Y(String var1);

   @Override
   public native List<String> a(String var1);

   private static native boolean lambda$suggestions$0(String var0, long var1, String var3);

   static {
      Loader.initClass(aQ.class);
      _47f536b7bd9233e9e2103a08d8e281ab();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _47f536b7bd9233e9e2103a08d8e281ab();
}
