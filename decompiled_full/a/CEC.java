package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Map.Entry;
import native.Loader;

class CEC extends LinkedHashMap<wX, CPf> {
   final Hd this$0;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   CEC(Hd var1, int var2, float var3, boolean var4) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super(var2, var3, var4);
   }

   @Override
   protected native boolean removeEldestEntry(Entry<wX, CPf> var1);

   static {
      Loader.initClass(CEC.class);
      _80c2e0e5387090753d43ade4272963d6();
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

   private static native void _80c2e0e5387090753d43ade4272963d6();
}
