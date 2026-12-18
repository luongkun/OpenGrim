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

public class hc extends xC {
   private final bZ X;
   private final ri J;
   private final ri a;
   private final bJ d;
   private final bJ g;
   private final AQ A;
   private final AC D;
   private final AV Z;
   private long U;
   private int u;
   private static long b;
   private static String c;
   private static long[] f;
   private static ConcurrentMap h;
   private static Map j;
   private static long k;
   private static Object[] l;
   private static String[] n;

   public hc() {
      long var1 = b ^ 88053819388361L;
      super(eu.B(a<"f">(8291, 3860005554313180974L ^ var1), false, zO.c));
      this.X = new bZ(
         this,
         b<"ø">(
            new int[]{
               a<"f">(20133, 948650609596488155L ^ var1),
               a<"f">(21226, 6194464665523930522L ^ var1),
               a<"f">(998, 6692668897183634597L ^ var1),
               a<"f">(29877, 4457564748112290805L ^ var1)
            },
            -7237253659746716471L,
            var1
         )
      );
      bZ var10003 = this.X;
      int[] var10004 = new int[a<"f">(1328, 7094386437313729150L ^ var1)];
      var10004[0] = a<"f">(5734, 1983777079577051411L ^ var1);
      var10004[1] = a<"f">(21226, 6194464665523930522L ^ var1);
      var10004[2] = a<"f">(24961, 4637564709420267245L ^ var1);
      var10004[3] = a<"f">(19927, 8960840634323065523L ^ var1);
      var10004[4] = a<"f">(15587, 42289167391435695L ^ var1);
      var10004[5] = a<"f">(12599, 6868206533192885832L ^ var1);
      this.J = b<"p">(new ri(var10003, b<"ø">(var10004, -7237253659746716471L, var1)), -7239051168122094541L, var1);
      this.a = new ri(
         this.X,
         b<"ø">(
            new int[]{
               a<"f">(24109, 5381257369463834960L ^ var1),
               a<"f">(29877, 4457564748112290805L ^ var1),
               a<"f">(15587, 42289167391435695L ^ var1),
               a<"f">(24961, 4637564709420267245L ^ var1),
               a<"f">(12599, 6868206533192885832L ^ var1)
            },
            -7237253659746716471L,
            var1
         )
      );
      var10004 = new int[a<"f">(25058, 5182391724406568579L ^ var1)];
      var10004[0] = a<"f">(17569, 4446345901787108292L ^ var1);
      var10004[1] = a<"f">(21226, 6194464665523930522L ^ var1);
      var10004[2] = a<"f">(24961, 4637564709420267245L ^ var1);
      var10004[3] = a<"f">(3753, 8399130437295053293L ^ var1);
      var10004[4] = a<"f">(1491, 395521715721507507L ^ var1);
      var10004[5] = a<"f">(21226, 6194464665523930522L ^ var1);
      var10004[a<"f">(1328, 7094386437313729150L ^ var1)] = a<"f">(16654, 8827803451853985359L ^ var1);
      var10004[a<"f">(5721, 2908484154760954142L ^ var1)] = a<"f">(25822, 1288885380012635050L ^ var1);
      var10004[a<"f">(32682, 6001996363745945836L ^ var1)] = a<"f">(15587, 42289167391435695L ^ var1);
      var10004[a<"f">(13988, 6469949227680211406L ^ var1)] = a<"f">(12599, 6868206533192885832L ^ var1);
      this.d = b<"p">(
         b<"p">(
            b<"p">(
               b<"p">(b<"p">(new bJ(this, b<"ø">(var10004, -7237253659746716471L, var1)), 1.0, -7238246724426144171L, var1), 0.0, -7239347619006677519L, var1),
               100.0,
               -7237887060708918413L,
               var1
            ),
            100.0,
            100.0,
            -7237707969210019974L,
            var1
         ),
         c,
         -7239031938491667150L,
         var1
      );
      var10004 = new int[a<"f">(32682, 6001996363745945836L ^ var1)];
      var10004[0] = a<"f">(27354, 1312306981771574687L ^ var1);
      var10004[1] = a<"f">(29877, 4457564748112290805L ^ var1);
      var10004[2] = a<"f">(24961, 4637564709420267245L ^ var1);
      var10004[3] = a<"f">(25822, 1288885380012635050L ^ var1);
      var10004[4] = a<"f">(3753, 8399130437295053293L ^ var1);
      var10004[5] = a<"f">(18185, 6063002439438389318L ^ var1);
      var10004[a<"f">(1328, 7094386437313729150L ^ var1)] = a<"f">(15587, 42289167391435695L ^ var1);
      var10004[a<"f">(5721, 2908484154760954142L ^ var1)] = a<"f">(12599, 6868206533192885832L ^ var1);
      this.g = b<"p">(
         b<"p">(
            b<"p">(
               b<"p">(b<"p">(new bJ(this, b<"ø">(var10004, -7237253659746716471L, var1)), 1.0, -7238246724426144171L, var1), 0.0, -7239347619006677519L, var1),
               100.0,
               -7237887060708918413L,
               var1
            ),
            100.0,
            100.0,
            -7237707969210019974L,
            var1
         ),
         c,
         -7239031938491667150L,
         var1
      );
      var10004 = new int[a<"f">(7181, 4883866260519160699L ^ var1)];
      var10004[0] = a<"f">(30176, 5553123916989325961L ^ var1);
      var10004[1] = a<"f">(3753, 8399130437295053293L ^ var1);
      var10004[2] = a<"f">(10013, 8060330315827589235L ^ var1);
      var10004[3] = a<"f">(15587, 42289167391435695L ^ var1);
      var10004[4] = a<"f">(8458, 4097264069287458422L ^ var1);
      var10004[5] = a<"f">(12599, 6868206533192885832L ^ var1);
      var10004[a<"f">(1328, 7094386437313729150L ^ var1)] = a<"f">(29877, 4457564748112290805L ^ var1);
      var10004[a<"f">(5721, 2908484154760954142L ^ var1)] = a<"f">(13277, 2623923434076906674L ^ var1);
      var10004[a<"f">(32682, 6001996363745945836L ^ var1)] = a<"f">(5554, 4487263348103578320L ^ var1);
      var10004[a<"f">(13988, 6469949227680211406L ^ var1)] = a<"f">(16654, 8827803451853985359L ^ var1);
      var10004[a<"f">(25058, 5182391724406568579L ^ var1)] = a<"f">(13277, 2623923434076906674L ^ var1);
      var10004[a<"f">(31711, 8500486830003580088L ^ var1)] = a<"f">(12854, 318813712308118861L ^ var1);
      var10004[a<"f">(5917, 2766824011086725246L ^ var1)] = a<"f">(12599, 6868206533192885832L ^ var1);
      var10004[a<"f">(21411, 997592611040642273L ^ var1)] = a<"f">(2275, 8746267521382621081L ^ var1);
      var10004[a<"f">(25667, 4101873369709114160L ^ var1)] = a<"f">(3753, 8399130437295053293L ^ var1);
      var10004[a<"f">(14668, 5616197136465767975L ^ var1)] = a<"f">(998, 6692668897183634597L ^ var1);
      this.A = (AQ)b<"p">(new AQ(this, b<"ø">(var10004, -7237253659746716471L, var1)), false, -7237604828551518406L, var1);
      this.D = new AC(this, false, false);
      this.Z = new AV(this);
      b<"p">(this.d, this.J::P, -7238821495416867910L, var1);
      b<"p">(this.g, this.J::P, -7238821495416867910L, var1);
      b<"p">(this.D, this.a::P, -7239266224983284585L, var1);
      b<"p">(this.Z, this.a::P, -7238412532713390598L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void i(Yo var1);

   @EventHandler
   public native void T(Y4 var1);

   @EventHandler
   public native void G(Y5 var1);

   private native void p(long var1);

   private native boolean X(Object[] var1);

   private native double a(Object[] var1);

   private native void q(Object[] var1);

   static {
      Loader.initClass(hc.class);
      _2d5a7e515534993d66dd3a99763f35a7();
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

   private static native void _2d5a7e515534993d66dd3a99763f35a7();
}
