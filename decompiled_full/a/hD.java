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

public class hD extends xC {
   private final bE E;
   private final bN U;
   private final AQ O;
   private CEs I;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public hD() {
      long var1 = a ^ 123420737539113L;
      super(eu.B(a<"s">(1871, 5363111796165086567L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"s">(17950, 546791748290432034L ^ var1)];
      var10004[0] = a<"s">(3384, 3496703856181348141L ^ var1);
      var10004[1] = a<"s">(27693, 4399081625789982228L ^ var1);
      var10004[2] = a<"s">(4914, 2638291432974227718L ^ var1);
      var10004[3] = a<"s">(13668, 3222331687599456074L ^ var1);
      var10004[4] = a<"s">(24674, 4641213484939274841L ^ var1);
      var10004[5] = a<"s">(28939, 150241748550187838L ^ var1);
      var10004[a<"s">(2696, 6122894191184609464L ^ var1)] = a<"s">(9409, 5077620585592073971L ^ var1);
      var10004[a<"s">(19832, 8976611076818421609L ^ var1)] = a<"s">(25200, 8715293799787096144L ^ var1);
      var10004[a<"s">(31129, 7311460824668795783L ^ var1)] = a<"s">(32752, 6922631809052374503L ^ var1);
      var10004[a<"s">(14047, 9019023622105545981L ^ var1)] = a<"s">(20166, 2904171481384207591L ^ var1);
      var10004[a<"s">(9911, 1107363431194340509L ^ var1)] = a<"s">(9715, 6587367142834810840L ^ var1);
      var10004[a<"s">(26692, 2527940154832740950L ^ var1)] = a<"s">(19906, 3297231905613793279L ^ var1);
      this.E = b<"o">(new bE(this, b<"k">(var10004, -4707056570069114406L, var1)), b<"d">(-4706747689324308608L, var1), -4706833922047221191L, var1);
      var10004 = new int[a<"s">(17950, 546791748290432034L ^ var1)];
      var10004[0] = a<"s">(18349, 2258174047435214231L ^ var1);
      var10004[1] = a<"s">(9409, 5077620585592073971L ^ var1);
      var10004[2] = a<"s">(10313, 179494644287545967L ^ var1);
      var10004[3] = a<"s">(9409, 5077620585592073971L ^ var1);
      var10004[4] = a<"s">(4914, 2638291432974227718L ^ var1);
      var10004[5] = a<"s">(29468, 8839786053124847925L ^ var1);
      var10004[a<"s">(2696, 6122894191184609464L ^ var1)] = a<"s">(24674, 4641213484939274841L ^ var1);
      var10004[a<"s">(19832, 8976611076818421609L ^ var1)] = a<"s">(28420, 3127197397721900327L ^ var1);
      var10004[a<"s">(31129, 7311460824668795783L ^ var1)] = a<"s">(16981, 7726175668872300643L ^ var1);
      var10004[a<"s">(14047, 9019023622105545981L ^ var1)] = a<"s">(9715, 6587367142834810840L ^ var1);
      var10004[a<"s">(9911, 1107363431194340509L ^ var1)] = a<"s">(25344, 4629190524278171960L ^ var1);
      var10004[a<"s">(26692, 2527940154832740950L ^ var1)] = a<"s">(9409, 5077620585592073971L ^ var1);
      this.U = b<"o">(
         b<"o">(
            b<"o">(
               b<"o">(b<"o">(new bN(this, b<"k">(var10004, -4707056570069114406L, var1)), 0.1, -4707676087639930608L, var1), 3.0, -4708194192456751750L, var1),
               10.0,
               -4707882596890330151L,
               var1
            ),
            5.0,
            -4707221311990481782L,
            var1
         ),
         b,
         -4706998503291272498L,
         var1
      );
      var10004 = new int[a<"s">(19266, 6996733744040526190L ^ var1)];
      var10004[0] = a<"s">(18349, 2258174047435214231L ^ var1);
      var10004[1] = a<"s">(9409, 5077620585592073971L ^ var1);
      var10004[2] = a<"s">(10313, 179494644287545967L ^ var1);
      var10004[3] = a<"s">(9409, 5077620585592073971L ^ var1);
      var10004[4] = a<"s">(4914, 2638291432974227718L ^ var1);
      var10004[5] = a<"s">(29468, 8839786053124847925L ^ var1);
      var10004[a<"s">(2696, 6122894191184609464L ^ var1)] = a<"s">(24674, 4641213484939274841L ^ var1);
      var10004[a<"s">(19832, 8976611076818421609L ^ var1)] = a<"s">(17281, 780061132355389845L ^ var1);
      var10004[a<"s">(31129, 7311460824668795783L ^ var1)] = a<"s">(19906, 2340792569931810769L ^ var1);
      var10004[a<"s">(14047, 9019023622105545981L ^ var1)] = a<"s">(8645, 5420342098593786868L ^ var1);
      var10004[a<"s">(9911, 1107363431194340509L ^ var1)] = a<"s">(27693, 4399081625789982228L ^ var1);
      var10004[a<"s">(26692, 2527940154832740950L ^ var1)] = a<"s">(22446, 6566693937716190608L ^ var1);
      var10004[a<"s">(17950, 546791748290432034L ^ var1)] = a<"s">(25344, 4629190524278171960L ^ var1);
      var10004[a<"s">(15426, 6241809300125857373L ^ var1)] = a<"s">(19906, 2340792569931810769L ^ var1);
      var10004[a<"s">(27598, 6909444089352610283L ^ var1)] = a<"s">(24674, 4641213484939274841L ^ var1);
      var10004[a<"s">(10719, 7296070924780020716L ^ var1)] = a<"s">(9464, 8970328620266893028L ^ var1);
      var10004[a<"s">(20792, 116253238109920015L ^ var1)] = a<"s">(16981, 7726175668872300643L ^ var1);
      var10004[a<"s">(52, 5509891632017869323L ^ var1)] = a<"s">(10313, 179494644287545967L ^ var1);
      var10004[a<"s">(8220, 6589628070925904443L ^ var1)] = a<"s">(10313, 179494644287545967L ^ var1);
      var10004[a<"s">(9479, 5083904661471833896L ^ var1)] = a<"s">(12540, 3805432342885907160L ^ var1);
      this.O = (AQ)b<"o">(new AQ(this, b<"k">(var10004, -4707056570069114406L, var1)), false, -4706636269554976500L, var1);
   }

   @EventHandler
   public native void k(Yh var1);

   public native boolean i(SI var1);

   @Generated
   public native CEs z();

   static {
      Loader.initClass(hD.class);
      _c92e7eccea4e410f277f393d89269caf();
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

   private static native void _c92e7eccea4e410f277f393d89269caf();
}
