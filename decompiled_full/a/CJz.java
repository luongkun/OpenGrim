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

class CJz implements v8 {
   private static long a;
   private static Object[] b;
   private static String[] c;

   CJz(S6 var1) {
      Objects.requireNonNull(var1);
      super();
   }

   @Override
   public native Oo Y(String var1);

   @Override
   public native List<String> a(String var1);

   private static native boolean lambda$suggestions$2(String var0, String var1);

   private static native boolean lambda$suggestions$1(long var0, String var2);

   private static native String lambda$suggestions$0(short var0, short var1, int var2, CEs var3);

   static {
      Loader.initClass(CJz.class);
      _2c5101b111f2f6e0adf94c10bcc5833f();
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

   private static native void _2c5101b111f2f6e0adf94c10bcc5833f();
}
