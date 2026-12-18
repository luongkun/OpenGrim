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
      int[] var10002 = new int[14];
      var10002[0] = 82;
      var10002[1] = 101;
      var10002[2] = 115;
      var10002[3] = 101;
      var10002[4] = 116;
      var10002[5] = 32;
      var10002[6] = 114;
      var10002[7] = 111;
      var10002[8] = 116;
      var10002[9] = 97;
      var10002[10] = 116;
      var10002[11] = 105;
      var10002[12] = 111;
      var10002[13] = 110;
      super(N9.N(var10002));

      try {
         this.C = d<"ë">(
            d<"ë">(
               d<"ë">(
                  d<"ë">(
                     d<"ë">(new bN(this, "Duration"), 1.0, -7377422357459099635L, var1), 30.0, -7377139401546641197L, var1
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
