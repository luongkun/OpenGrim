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

public class hT extends xC {
   private final bN U;
   private final bZ a;
   private final ri r;
   private final ri R;
   private final bN h;
   private zD j;
   private static long b;
   private static String c;
   private static long[] d;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] k;
   private static String[] l;

   public hT() {
      long var1 = b ^ 48130648952151L;
      super(eu.B(a<"y">(18148, 4939073913059131542L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"y">(5952, 7377399329462849849L ^ var1)];
      var10004[0] = a<"y">(10960, 6024586936785644716L ^ var1);
      var10004[1] = a<"y">(11541, 8889776537908816751L ^ var1);
      var10004[2] = a<"y">(210, 1375289506835859128L ^ var1);
      var10004[3] = a<"y">(15422, 7306148067755407983L ^ var1);
      var10004[4] = a<"y">(23506, 6896178675877076407L ^ var1);
      var10004[5] = a<"y">(14513, 9205224514004205248L ^ var1);
      var10004[a<"y">(5436, 9140054952405078865L ^ var1)] = a<"y">(27434, 4171834872419970380L ^ var1);
      var10004[a<"y">(1374, 3466831036236890920L ^ var1)] = a<"y">(27434, 4171834872419970380L ^ var1);
      var10004[a<"y">(22097, 1682542537268285494L ^ var1)] = a<"y">(15422, 7306148067755407983L ^ var1);
      var10004[a<"y">(5662, 1814675276458659915L ^ var1)] = a<"y">(24132, 3623267516777289777L ^ var1);
      var10004[a<"y">(22632, 7316869626447093276L ^ var1)] = a<"y">(11541, 8889776537908816751L ^ var1);
      var10004[a<"y">(13390, 8776248441032782380L ^ var1)] = a<"y">(27536, 521702492071325169L ^ var1);
      var10004[a<"y">(14506, 5308038910062673601L ^ var1)] = a<"y">(20612, 1632635543849719528L ^ var1);
      var10004[a<"y">(3147, 4309796966519310900L ^ var1)] = a<"y">(14513, 9205224514004205248L ^ var1);
      var10004[a<"y">(25402, 7931122290236548456L ^ var1)] = a<"y">(210, 1375289506835859128L ^ var1);
      var10004[a<"y">(30088, 8854112387938874334L ^ var1)] = a<"y">(2329, 2440155674323554148L ^ var1);
      var10004[a<"y">(16735, 608565310796318527L ^ var1)] = a<"y">(21912, 3693548854388773872L ^ var1);
      this.U = b<"ñ">(
         b<"ñ">(
            b<"ñ">(
               b<"ñ">(b<"ñ">(new bN(this, b<"T">(var10004, 635893298415213488L, var1)), 0.1, 635457697435300748L, var1), 0.0, 636125166107128827L, var1),
               12.0,
               635394587957277771L,
               var1
            ),
            1.5,
            639136008890256286L,
            var1
         ),
         c,
         635717765687522762L,
         var1
      );
      var10004 = new int[a<"y">(22632, 7316869626447093276L ^ var1)];
      var10004[0] = a<"y">(22022, 8380715800602366072L ^ var1);
      var10004[1] = a<"y">(27434, 4171834872419970380L ^ var1);
      var10004[2] = a<"y">(11541, 8889776537908816751L ^ var1);
      var10004[3] = a<"y">(2329, 2440155674323554148L ^ var1);
      var10004[4] = a<"y">(991, 416382249379726735L ^ var1);
      var10004[5] = a<"y">(15422, 7306148067755407983L ^ var1);
      var10004[a<"y">(5436, 9140054952405078865L ^ var1)] = a<"y">(10960, 6024586936785644716L ^ var1);
      var10004[a<"y">(1374, 3466831036236890920L ^ var1)] = a<"y">(25304, 2742340140981413032L ^ var1);
      var10004[a<"y">(22097, 1682542537268285494L ^ var1)] = a<"y">(21903, 4443991207829951484L ^ var1);
      var10004[a<"y">(5662, 1814675276458659915L ^ var1)] = a<"y">(21912, 3693548854388773872L ^ var1);
      this.a = new bZ(this, b<"T">(var10004, 635893298415213488L, var1));
      bZ var10003 = this.a;
      var10004 = new int[a<"y">(1374, 3466831036236890920L ^ var1)];
      var10004[0] = a<"y">(2865, 736486141210266978L ^ var1);
      var10004[1] = a<"y">(14513, 9205224514004205248L ^ var1);
      var10004[2] = a<"y">(210, 1375289506835859128L ^ var1);
      var10004[3] = a<"y">(11541, 8889776537908816751L ^ var1);
      var10004[4] = a<"y">(27434, 4171834872419970380L ^ var1);
      var10004[5] = a<"y">(27434, 4171834872419970380L ^ var1);
      var10004[a<"y">(5436, 9140054952405078865L ^ var1)] = a<"y">(14513, 9205224514004205248L ^ var1);
      this.r = new ri(var10003, b<"T">(var10004, 635893298415213488L, var1));
      var10003 = this.a;
      var10004 = new int[a<"y">(1374, 3466831036236890920L ^ var1)];
      var10004[0] = a<"y">(29866, 4188614443624067793L ^ var1);
      var10004[1] = a<"y">(27434, 4171834872419970380L ^ var1);
      var10004[2] = a<"y">(14513, 9205224514004205248L ^ var1);
      var10004[3] = a<"y">(20612, 1632635543849719528L ^ var1);
      var10004[4] = a<"y">(14513, 9205224514004205248L ^ var1);
      var10004[5] = a<"y">(210, 1375289506835859128L ^ var1);
      var10004[a<"y">(5436, 9140054952405078865L ^ var1)] = a<"y">(20612, 1632635543849719528L ^ var1);
      this.R = new ri(var10003, b<"T">(var10004, 635893298415213488L, var1));
      var10004 = new int[a<"y">(14506, 5308038910062673601L ^ var1)];
      var10004[0] = a<"y">(26366, 1163650745392423066L ^ var1);
      var10004[1] = a<"y">(11541, 8889776537908816751L ^ var1);
      var10004[2] = a<"y">(20612, 1632635543849719528L ^ var1);
      var10004[3] = a<"y">(15422, 7306148067755407983L ^ var1);
      var10004[4] = a<"y">(13046, 1944299634620445848L ^ var1);
      var10004[5] = a<"y">(21912, 3693548854388773872L ^ var1);
      var10004[a<"y">(5436, 9140054952405078865L ^ var1)] = a<"y">(20009, 8389097477684185158L ^ var1);
      var10004[a<"y">(1374, 3466831036236890920L ^ var1)] = a<"y">(15422, 7306148067755407983L ^ var1);
      var10004[a<"y">(22097, 1682542537268285494L ^ var1)] = a<"y">(883, 3940449809769530650L ^ var1);
      var10004[a<"y">(5662, 1814675276458659915L ^ var1)] = a<"y">(11541, 8889776537908816751L ^ var1);
      var10004[a<"y">(22632, 7316869626447093276L ^ var1)] = a<"y">(2329, 2440155674323554148L ^ var1);
      var10004[a<"y">(13390, 8776248441032782380L ^ var1)] = a<"y">(991, 416382249379726735L ^ var1);
      this.h = b<"ñ">(
         b<"ñ">(
            b<"ñ">(b<"ñ">(new bN(this, b<"T">(var10004, 635893298415213488L, var1)), 10.0, 639136008890256286L, var1), 1.0, 636125166107128827L, var1),
            50.0,
            635394587957277771L,
            var1
         ),
         1.0,
         635457697435300748L,
         var1
      );
      b<"ñ">(this.h, this.R::P, 635274415465639123L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void l(Y4 var1);

   @EventHandler
   public native void i(Y5 var1);

   private native CEs Y(Object[] var1);

   private native boolean y(Object[] var1);

   private native void s(Object[] var1);

   static {
      Loader.initClass(hT.class);
      _6e0c1a67e4248b65a6515707c33466e1();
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

   private static native void _6e0c1a67e4248b65a6515707c33466e1();
}
