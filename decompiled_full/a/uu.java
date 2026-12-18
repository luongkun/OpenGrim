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

public class uu extends xC {
   private final bu O;
   private final rR G;
   private final rR M;
   private final bN U;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public uu() {
      long var1 = a ^ 78053293176371L;
      super(eu.B(a<"s">(6857, 2578511336014605929L ^ var1), false, zO.P));
      int[] var10004 = new int[a<"s">(7383, 2566367972586612861L ^ var1)];
      var10004[0] = a<"s">(8005, 4932264164247727099L ^ var1);
      var10004[1] = a<"s">(22676, 1627561823126400047L ^ var1);
      var10004[2] = a<"s">(10447, 4992329964660874359L ^ var1);
      var10004[3] = a<"s">(25495, 1606937119676602145L ^ var1);
      var10004[4] = a<"s">(3662, 5905898085311478504L ^ var1);
      var10004[5] = a<"s">(30630, 950723420680291099L ^ var1);
      var10004[a<"s">(4690, 4637173140291643123L ^ var1)] = a<"s">(12757, 8771756832801113462L ^ var1);
      var10004[a<"s">(23273, 8431605737377574489L ^ var1)] = a<"s">(7256, 361356247303186663L ^ var1);
      var10004[a<"s">(6888, 6998488750272278083L ^ var1)] = a<"s">(7924, 6903190078647134800L ^ var1);
      var10004[a<"s">(2983, 2591447770735345430L ^ var1)] = a<"s">(30030, 2960933894588465644L ^ var1);
      var10004[a<"s">(20194, 3083009605525322326L ^ var1)] = a<"s">(23817, 8430933086840662458L ^ var1);
      this.O = new bu(this, b<"ð">(var10004, 1000651539144771117L, var1));
      bu var10003 = this.O;
      var10004 = new int[a<"s">(20194, 3083009605525322326L ^ var1)];
      var10004[0] = a<"s">(19831, 213453974528702925L ^ var1);
      var10004[1] = a<"s">(30630, 950723420680291099L ^ var1);
      var10004[2] = a<"s">(3750, 8440562797455505921L ^ var1);
      var10004[3] = a<"s">(25495, 1606937119676602145L ^ var1);
      var10004[4] = a<"s">(31879, 7397796220272216098L ^ var1);
      var10004[5] = a<"s">(12757, 8771756832801113462L ^ var1);
      var10004[a<"s">(4690, 4637173140291643123L ^ var1)] = a<"s">(7256, 361356247303186663L ^ var1);
      var10004[a<"s">(23273, 8431605737377574489L ^ var1)] = a<"s">(7924, 6903190078647134800L ^ var1);
      var10004[a<"s">(6888, 6998488750272278083L ^ var1)] = a<"s">(30030, 2960933894588465644L ^ var1);
      var10004[a<"s">(2983, 2591447770735345430L ^ var1)] = a<"s">(23817, 8430933086840662458L ^ var1);
      this.G = b<"H">(new rR(var10003, b<"ð">(var10004, 1000651539144771117L, var1)), 999857344301151019L, var1);
      var10003 = this.O;
      var10004 = new int[a<"s">(7383, 2566367972586612861L ^ var1)];
      var10004[0] = a<"s">(199, 505691505396380784L ^ var1);
      var10004[1] = a<"s">(10447, 4992329964660874359L ^ var1);
      var10004[2] = a<"s">(22419, 2048987063849427745L ^ var1);
      var10004[3] = a<"s">(3228, 5381923865454540841L ^ var1);
      var10004[4] = a<"s">(22419, 2048987063849427745L ^ var1);
      var10004[5] = a<"s">(2563, 278227723566513835L ^ var1);
      var10004[a<"s">(4690, 4637173140291643123L ^ var1)] = a<"s">(12757, 8771756832801113462L ^ var1);
      var10004[a<"s">(23273, 8431605737377574489L ^ var1)] = a<"s">(7256, 361356247303186663L ^ var1);
      var10004[a<"s">(6888, 6998488750272278083L ^ var1)] = a<"s">(7924, 6903190078647134800L ^ var1);
      var10004[a<"s">(2983, 2591447770735345430L ^ var1)] = a<"s">(30030, 2960933894588465644L ^ var1);
      var10004[a<"s">(20194, 3083009605525322326L ^ var1)] = a<"s">(23817, 8430933086840662458L ^ var1);
      this.M = new rR(var10003, b<"ð">(var10004, 1000651539144771117L, var1));
      var10004 = new int[a<"s">(2983, 2591447770735345430L ^ var1)];
      var10004[0] = a<"s">(22732, 4703566916946078837L ^ var1);
      var10004[1] = a<"s">(3662, 5905898085311478504L ^ var1);
      var10004[2] = a<"s">(9705, 7400314617011720533L ^ var1);
      var10004[3] = a<"s">(7924, 6903190078647134800L ^ var1);
      var10004[4] = a<"s">(25495, 1606937119676602145L ^ var1);
      var10004[5] = a<"s">(22419, 2048987063849427745L ^ var1);
      var10004[a<"s">(4690, 4637173140291643123L ^ var1)] = a<"s">(3228, 5381923865454540841L ^ var1);
      var10004[a<"s">(23273, 8431605737377574489L ^ var1)] = a<"s">(3750, 8440562797455505921L ^ var1);
      var10004[a<"s">(6888, 6998488750272278083L ^ var1)] = a<"s">(10447, 4992329964660874359L ^ var1);
      this.U = b<"H">(
         b<"H">(
            b<"H">(
               b<"H">(b<"H">(new bN(this, b<"ð">(var10004, 1000651539144771117L, var1)), 1.0, 1000594218585984335L, var1), 0.0, 1000786786326121277L, var1),
               100.0,
               1000409022622046528L,
               var1
            ),
            100.0,
            1001427665678839809L,
            var1
         ),
         b,
         1000758102039398236L,
         var1
      );
   }

   @EventHandler
   public native void O(Jp var1);

   @EventHandler
   public native void L(J7 var1);

   private native void H(Object[] var1);

   static {
      Loader.initClass(uu.class);
      _c29c9352de0f55b59de61f00e43c77d4();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _c29c9352de0f55b59de61f00e43c77d4();
}
