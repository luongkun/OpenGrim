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
      int[] var10001 = new int[b<"y">(5955, 4304342997430336325L ^ var1)];
      var10001[0] = b<"y">(8856, 2401294710121549453L ^ var1);
      var10001[1] = b<"y">(7422, 3505653567075479803L ^ var1);
      var10001[2] = b<"y">(18909, 3560508415941486029L ^ var1);
      var10001[3] = b<"y">(2871, 8373150281799493409L ^ var1);
      var10001[4] = b<"y">(3189, 1680537845199069292L ^ var1);
      var10001[5] = b<"y">(25357, 7932530433593380624L ^ var1);
      var10001[b<"y">(18717, 6617536871062676745L ^ var1)] = b<"y">(7422, 3505653567075479803L ^ var1);
      var10001[b<"y">(12299, 1068495549565918232L ^ var1)] = b<"y">(3189, 1680537845199069292L ^ var1);
      var10001[b<"y">(2234, 953639517048235181L ^ var1)] = b<"y">(7422, 3505653567075479803L ^ var1);
      var10001[b<"y">(7346, 792671705681522860L ^ var1)] = b<"y">(28387, 6357632949176107761L ^ var1);
      var10001[b<"y">(29008, 1890289110383500620L ^ var1)] = b<"y">(28387, 6357632949176107761L ^ var1);
      var10001[b<"y">(16700, 583280502783126823L ^ var1)] = b<"y">(25791, 729406255132084391L ^ var1);
      var10001[b<"y">(6820, 6436391393399338686L ^ var1)] = b<"y">(17265, 1089796062617055090L ^ var1);
      var10001[b<"y">(16556, 1763014667557678269L ^ var1)] = b<"y">(12729, 2854477357331668414L ^ var1);
      var10001[b<"y">(2660, 997606981369914976L ^ var1)] = b<"y">(31010, 8950568397388191037L ^ var1);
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
