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
import java.util.function.ToIntFunction;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class hV extends xC {
   private final AQ b;
   private final AQ S;
   private final AV u;
   private QQ p;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public hV() {
      long var1 = a ^ 59833179438939L;
      super(eu.B(a<"f">(15013, 3846287491245500526L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"f">(25810, 3607522816512505373L ^ var1)];
      var10004[0] = a<"f">(26330, 4427259245163230208L ^ var1);
      var10004[1] = a<"f">(25273, 8924328976370380916L ^ var1);
      var10004[2] = a<"f">(1301, 2531018424372778975L ^ var1);
      var10004[3] = a<"f">(22956, 5319868094530325370L ^ var1);
      var10004[4] = a<"f">(23364, 6029671419905640849L ^ var1);
      var10004[5] = a<"f">(16888, 514504825149690678L ^ var1);
      var10004[a<"f">(28504, 1806705296513777030L ^ var1)] = a<"f">(8752, 2358954252266303740L ^ var1);
      var10004[a<"f">(7019, 3822866346122791343L ^ var1)] = a<"f">(6378, 2859415804873001516L ^ var1);
      var10004[a<"f">(6271, 2984731159334439607L ^ var1)] = a<"f">(12554, 3205137841514800093L ^ var1);
      var10004[a<"f">(7432, 8057723178130100180L ^ var1)] = a<"f">(10034, 6666260571019146733L ^ var1);
      var10004[a<"f">(30799, 1762359751284828827L ^ var1)] = a<"f">(23364, 6029671419905640849L ^ var1);
      var10004[a<"f">(19878, 3682604445679165301L ^ var1)] = a<"f">(29929, 3069735416809432633L ^ var1);
      var10004[a<"f">(13737, 3732393650779809646L ^ var1)] = a<"f">(12554, 3205137841514800093L ^ var1);
      var10004[a<"f">(4919, 7526543969682014706L ^ var1)] = a<"f">(29169, 1569726924219654961L ^ var1);
      var10004[a<"f">(5685, 4381353890273150199L ^ var1)] = a<"f">(10034, 6666260571019146733L ^ var1);
      var10004[a<"f">(333, 177529496824763292L ^ var1)] = a<"f">(1301, 2531018424372778975L ^ var1);
      this.b = (AQ)b<"ó">(new AQ(this, b<"ð">(var10004, 7096373378098155344L, var1)), false, 7090014561016766706L, var1);
      var10004 = new int[a<"f">(5685, 4381353890273150199L ^ var1)];
      var10004[0] = a<"f">(4334, 485467095012459061L ^ var1);
      var10004[1] = a<"f">(1512, 7521664856270722864L ^ var1);
      var10004[2] = a<"f">(25273, 8924328976370380916L ^ var1);
      var10004[3] = a<"f">(23322, 3237707137663404507L ^ var1);
      var10004[4] = a<"f">(10034, 6666260571019146733L ^ var1);
      var10004[5] = a<"f">(12554, 3205137841514800093L ^ var1);
      var10004[a<"f">(28504, 1806705296513777030L ^ var1)] = a<"f">(23364, 6029671419905640849L ^ var1);
      var10004[a<"f">(7019, 3822866346122791343L ^ var1)] = a<"f">(22838, 4512558184711621611L ^ var1);
      var10004[a<"f">(6271, 2984731159334439607L ^ var1)] = a<"f">(10034, 6666260571019146733L ^ var1);
      var10004[a<"f">(7432, 8057723178130100180L ^ var1)] = a<"f">(29404, 6697101010553774094L ^ var1);
      var10004[a<"f">(30799, 1762359751284828827L ^ var1)] = a<"f">(12554, 3205137841514800093L ^ var1);
      var10004[a<"f">(19878, 3682604445679165301L ^ var1)] = a<"f">(25273, 8924328976370380916L ^ var1);
      var10004[a<"f">(13737, 3732393650779809646L ^ var1)] = a<"f">(26514, 480399580093494609L ^ var1);
      var10004[a<"f">(4919, 7526543969682014706L ^ var1)] = a<"f">(6572, 3178404491892575093L ^ var1);
      this.S = (AQ)b<"ó">(new AQ(this, b<"ð">(var10004, 7096373378098155344L, var1)), true, 7090014561016766706L, var1);
      this.u = new AV(this);
   }

   @EventHandler
   public native void u(Y4 var1);

   @EventHandler(priority = Priority.LOWEST)
   public native void i(Y5 var1);

   private boolean e(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (b<"ð">(8680387254110415396L, var2).N() != null) {
            return true;
         }
      } catch (Pl var4) {
         throw b<"ð">(var4, 8676697262312744771L, var2);
      }

      return false;
   }

   private native @Nullable QQ C(Object[] var1);

   private @Nullable QQ e(int var1, int var2, char var3, ff var4) {
      long var5 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long var7 = var5 ^ 85213170639762L;
      long var10001 = var5 ^ 98305373575662L;
      int var9 = (int)((var5 ^ 98305373575662L) >>> 48);
      int var10 = (int)((var5 ^ 98305373575662L) << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      TU var12 = b<"ð">(-774498123624281377L, var5).y();
      _0 var13 = b<"ó">(
         b<"ó">(
            b<"ó">(b<"ð">(var4, -767119341486837279L, var5), b<"æ">(-773658872964566828L, var5), -765827213428703149L, var5),
            a<"f">(20627, 3721051453636121933L ^ var5),
            -767245807713565142L,
            var5
         ),
         b<"ó">(b<"ó">(b<"æ">(-767204451977392782L, var5), -766513414363032008L, var5), -773785051728116541L, var5)
            - a<"f">(10345, 2188901367495683482L ^ var5),
         -766220732679017236L,
         var5
      );
      K4 var14 = b<"ð">(var13, -774399048769216011L, var5);
      W5 var17 = b<"ó">(var4, -773871531783429604L, var5);
      mz var10002 = b<"ó">(b<"ó">(b<"æ">(-767204451977392782L, var5), -774603912744060156L, var5), -766674694514305514L, var5);
      double var10003 = b<"ó">(b<"ó">(b<"æ">(-767204451977392782L, var5), -774603912744060156L, var5), -772958895085958000L, var5);
      Object[] var10007 = new Object[]{null, null, null, null, (ToIntFunction<TU>)var5x -> {
         long var6 = ((long)var1x << 48 | (long)var10 << 32 >>> 16 | (long)var11 << 48 >>> 48) ^ a;
         return b<"ó">(this.u, 8178626709538550643L, var6).B(var12, var5x);
      }, var7};
      var10007[3] = var10003;
      var10007[2] = var10002;
      var10007[1] = var17;
      var10007[0] = var14;
      TU var15 = JI.f(var10007);

      try {
         if (var15 == null) {
            return null;
         }
      } catch (Pl var16) {
         throw b<"ð">(var16, -765684115336402315L, var5);
      }

      return new QQ(var4, var15);
   }

   private native boolean i(Object[] var1);

   private native boolean r(Object[] var1);

   static {
      Loader.initClass(hV.class);
      _df50c9847848bd8ad543fcd83ccdc507();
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

   private static native void _df50c9847848bd8ad543fcd83ccdc507();
}
