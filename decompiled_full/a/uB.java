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
import native.Loader;

public class uB extends xC {
   private final b0 s;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public uB() {
      long var1 = a ^ 105819946195627L;
      super(eu.B(a<"z">(29841, 1389869883487701804L ^ var1), false, zO.z));
      int[] var10004 = new int[a<"z">(1805, 4015908184056510627L ^ var1)];
      var10004[0] = a<"z">(3217, 6973506061063697205L ^ var1);
      var10004[1] = a<"z">(25227, 2699435100657442088L ^ var1);
      var10004[2] = a<"z">(6871, 2445609950589986170L ^ var1);
      var10004[3] = a<"z">(642, 8959198584399117607L ^ var1);
      var10004[4] = a<"z">(10490, 8480212014412797779L ^ var1);
      var10004[5] = a<"z">(20523, 4666288864042938240L ^ var1);
      var10004[a<"z">(12291, 5679807814864801700L ^ var1)] = a<"z">(2145, 3877085399144314817L ^ var1);
      var10004[a<"z">(16438, 6886021325505494935L ^ var1)] = a<"z">(3214, 3445094994609451810L ^ var1);
      var10004[a<"z">(16328, 1542925043693453415L ^ var1)] = a<"z">(18781, 5700347702871127807L ^ var1);
      var10004[a<"z">(6650, 2401741738861045316L ^ var1)] = a<"z">(25227, 2699435100657442088L ^ var1);
      var10004[a<"z">(8627, 4687133079860551193L ^ var1)] = a<"z">(29279, 1886378139424673273L ^ var1);
      var10004[a<"z">(19849, 1321227286122361377L ^ var1)] = a<"z">(9402, 8450655428334164741L ^ var1);
      this.s = new b0(this, b<"Ç">(var10004, -8967193531065327927L, var1));
   }

   @EventHandler
   public native void C(Yb var1);

   @EventHandler
   public native void f(Ym var1);

   public native boolean E(int var1);

   static {
      Loader.initClass(uB.class);
      _87e15d4eec3813c2663d4724dd3f6522();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _87e15d4eec3813c2663d4724dd3f6522();
}
