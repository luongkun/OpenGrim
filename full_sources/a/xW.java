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
import lombok.Generated;
import native.Loader;

public class xW extends xk {
   private final bA Q;
   private final Ab K;
   private static long a;
   private static long[] b;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] l;

   public xW() {
      long var1 = a ^ 121799883956109L;
      int[] var10001 = new int[15];
      var10001[0] = 77;
      var10001[1] = 111;
      var10001[2] = 118;
      var10001[3] = 101;
      var10001[4] = 32;
      var10001[5] = 116;
      var10001[6] = 111;
      var10001[7] = 32;
      var10001[8] = 111;
      var10001[9] = 102;
      var10001[10] = 102;
      var10001[11] = 104;
      var10001[12] = 97;
      var10001[13] = 110;
      var10001[14] = 100;
      super(N9.N(var10001));
      this.Q = this.I();
      this.K = new Ab(this);
   }

   @Override
   public native C_ t(xC var1);

   @Generated
   public native bA j();

   @Generated
   public native Ab I();

   static {
      Loader.initClass(xW.class);
      _c993872910054613a9697bb4ce8bb8ed();
   }

   private static native int b(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int i(long var0, long var2);

   private static native void b();

   private static native Class j(long var0, long var2);

   private static native Field e(Class var0, String var1, Class var2);

   private static native Field f(Class var0, String var1, Class var2);

   private static native Field k(long var0, long var2);

   private static native Method e(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method f(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method l(long var0, long var2);

   private static native MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _c993872910054613a9697bb4ce8bb8ed();
}
