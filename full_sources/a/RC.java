package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

class RC extends RV {
   private final b0 k;
   private final AQ U;
   private static long a;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] l;
   private static String[] m;

   private RC(long var1, jW var3) {
      var1 = a ^ var1;
      super(var3);
      b0 var10001 = new b0("Slots To Refill");
      int[] var10002 = new int[9];
      var10002[0] = 0;
      var10002[1] = 1;
      var10002[2] = 2;
      var10002[3] = 3;
      var10002[4] = 4;
      var10002[5] = 5;
      var10002[6] = 6;
      var10002[7] = 7;
      var10002[8] = 8;
      this.k = d<"Ú">(var10001, var10002, 8407670485867856779L, var1);
      this.U = new AQ("Replace Current Item");
   }

   @Override
   public native List<AY> U();

   @Generated
   public native b0 s();

   @Generated
   public native AQ Q();

   static {
      Loader.initClass(RC.class);
      _4cd689c7839166be6668e5b9079b644f();
   }

   private static native int b(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _4cd689c7839166be6668e5b9079b644f();
}
