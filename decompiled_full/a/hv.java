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

public class hv extends xC {
   private final bN k;
   private final bN r;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public hv() {
      long var1 = a ^ 93268292046673L;
      super(eu.B(a<"f">(6037, 4311803700670164204L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"f">(12857, 1018405251136932171L ^ var1)];
      var10004[0] = a<"f">(12114, 2895569582997689382L ^ var1);
      var10004[1] = a<"f">(4193, 770008502291229450L ^ var1);
      var10004[2] = a<"f">(844, 400866119386855460L ^ var1);
      var10004[3] = a<"f">(19299, 6572338862533750802L ^ var1);
      var10004[4] = a<"f">(844, 400866119386855460L ^ var1);
      var10004[5] = a<"f">(15951, 5136268730593658145L ^ var1);
      var10004[a<"f">(27307, 267684530810196432L ^ var1)] = a<"f">(32696, 6953915842759754961L ^ var1);
      var10004[a<"f">(10424, 8923629877843809222L ^ var1)] = a<"f">(21592, 3448255589864451879L ^ var1);
      var10004[a<"f">(26383, 5147921921425579135L ^ var1)] = a<"f">(9877, 3749882720454991331L ^ var1);
      var10004[a<"f">(14365, 4191685782821094258L ^ var1)] = a<"f">(18315, 8970141394625215736L ^ var1);
      var10004[a<"f">(10066, 6402365639893539882L ^ var1)] = a<"f">(20191, 5526473191654012341L ^ var1);
      var10004[a<"f">(14663, 8941127900739748413L ^ var1)] = a<"f">(18168, 386150425729318277L ^ var1);
      this.k = b<"Ð">(
         b<"Ð">(
            b<"Ð">(
               b<"Ð">(b<"Ð">(new bN(this, b<"ó">(var10004, 726886677440936505L, var1)), 0.01, 726725050242537019L, var1), 3.0, 726976897895270001L, var1),
               6.0,
               727093988869399025L,
               var1
            ),
            3.0,
            726651609613994721L,
            var1
         ),
         b,
         726799088878311703L,
         var1
      );
      var10004 = new int[a<"f">(12857, 1018405251136932171L ^ var1)];
      var10004[0] = a<"f">(6779, 3323155679220818188L ^ var1);
      var10004[1] = a<"f">(18315, 8970141394625215736L ^ var1);
      var10004[2] = a<"f">(27273, 2434747250299081189L ^ var1);
      var10004[3] = a<"f">(15380, 1288601202542457L ^ var1);
      var10004[4] = a<"f">(20963, 3624781625019312790L ^ var1);
      var10004[5] = a<"f">(4617, 3470582239755528565L ^ var1);
      var10004[a<"f">(27307, 267684530810196432L ^ var1)] = a<"f">(32696, 6953915842759754961L ^ var1);
      var10004[a<"f">(10424, 8923629877843809222L ^ var1)] = a<"f">(21592, 3448255589864451879L ^ var1);
      var10004[a<"f">(26383, 5147921921425579135L ^ var1)] = a<"f">(9877, 3749882720454991331L ^ var1);
      var10004[a<"f">(14365, 4191685782821094258L ^ var1)] = a<"f">(18315, 8970141394625215736L ^ var1);
      var10004[a<"f">(10066, 6402365639893539882L ^ var1)] = a<"f">(20191, 5526473191654012341L ^ var1);
      var10004[a<"f">(14663, 8941127900739748413L ^ var1)] = a<"f">(18168, 386150425729318277L ^ var1);
      this.r = b<"Ð">(
         b<"Ð">(
            b<"Ð">(
               b<"Ð">(b<"Ð">(new bN(this, b<"ó">(var10004, 726886677440936505L, var1)), 0.01, 726725050242537019L, var1), 4.5, 726976897895270001L, var1),
               6.0,
               727093988869399025L,
               var1
            ),
            4.5,
            726651609613994721L,
            var1
         ),
         b,
         726799088878311703L,
         var1
      );
   }

   public native double C();

   public native double c();

   static {
      Loader.initClass(hv.class);
      _52ef050f762c94cc2f71124906e214d1();
   }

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

   private static native void _52ef050f762c94cc2f71124906e214d1();
}
