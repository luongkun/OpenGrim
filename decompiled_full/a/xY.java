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

public class xY extends xk {
   private final bN C;
   private static long a;
   private static String b;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map i;
   private static Object[] l;
   private static String[] n;

   public xY() {
      long var1 = a ^ 28572712939550L;
      d<"Í">(-7377325003836070547L, var1);
      int[] var10002 = new int[b<"t">(25472, 7545607549997802952L ^ var1)];
      var10002[0] = b<"t">(20790, 5790696329540589432L ^ var1);
      var10002[1] = b<"t">(20429, 1771466132454132104L ^ var1);
      var10002[2] = b<"t">(11298, 1935663033655339627L ^ var1);
      var10002[3] = b<"t">(20429, 1771466132454132104L ^ var1);
      var10002[4] = b<"t">(30807, 8825507269169643027L ^ var1);
      var10002[5] = b<"t">(5687, 8378189962616606837L ^ var1);
      var10002[b<"t">(14773, 4193233083310325750L ^ var1)] = b<"t">(22267, 5990348624659763371L ^ var1);
      var10002[b<"t">(7832, 5017070506318469324L ^ var1)] = b<"t">(12679, 2620977783870896070L ^ var1);
      var10002[b<"t">(10656, 8718052403493253094L ^ var1)] = b<"t">(30807, 8825507269169643027L ^ var1);
      var10002[b<"t">(15548, 5589390421685222140L ^ var1)] = b<"t">(20098, 1772970505404598480L ^ var1);
      var10002[b<"t">(3548, 1365759305123400589L ^ var1)] = b<"t">(30807, 8825507269169643027L ^ var1);
      var10002[b<"t">(26661, 2512882730910117481L ^ var1)] = b<"t">(6928, 7036716549207629147L ^ var1);
      var10002[b<"t">(18245, 8249953278218191112L ^ var1)] = b<"t">(12679, 2620977783870896070L ^ var1);
      var10002[b<"t">(10495, 7537462328381681336L ^ var1)] = b<"t">(22437, 8534207601056207338L ^ var1);
      super(N9.N(var10002));

      try {
         int[] var10004 = new int[b<"t">(10656, 8718052403493253094L ^ var1)];
         var10004[0] = b<"t">(18687, 3608004986831589045L ^ var1);
         var10004[1] = b<"t">(8150, 9154173999396788613L ^ var1);
         var10004[2] = b<"t">(22267, 5990348624659763371L ^ var1);
         var10004[3] = b<"t">(20098, 1772970505404598480L ^ var1);
         var10004[4] = b<"t">(30807, 8825507269169643027L ^ var1);
         var10004[5] = b<"t">(6928, 7036716549207629147L ^ var1);
         var10004[b<"t">(14773, 4193233083310325750L ^ var1)] = b<"t">(12679, 2620977783870896070L ^ var1);
         var10004[b<"t">(7832, 5017070506318469324L ^ var1)] = b<"t">(22437, 8534207601056207338L ^ var1);
         this.C = d<"ë">(
            d<"ë">(
               d<"ë">(
                  d<"ë">(
                     d<"ë">(new bN(this, d<"Í">(var10004, -7377482096497368891L, var1)), 1.0, -7377422357459099635L, var1), 30.0, -7377139401546641197L, var1
                  ),
                  1.0,
                  -7377763397155506455L,
                  var1
               ),
               1.0,
               -7377847983549905610L,
               var1
            ),
            b,
            -7377698375272385567L,
            var1
         );
         if (d<"Í">(-7377191871661262640L, var1)) {
            d<"Í">(new int[1], -7377293343086391463L, var1);
         }
      } catch (Pl var4) {
         throw d<"Í">(var4, -7377668955828566069L, var1);
      }
   }

   @Override
   public native C_ t(xC var1);

   @Generated
   public native bN u();

   static {
      Loader.initClass(xY.class);
      _1a429d94e063011653d59aa971b13751();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _1a429d94e063011653d59aa971b13751();
}
