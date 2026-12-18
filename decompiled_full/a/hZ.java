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

public class hZ extends xC {
   private final AL k;
   private final AQ n;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public hZ() {
      long var1 = a ^ 20813923972664L;
      super(eu.B(a<"f">(32154, 1530023892104494235L ^ var1), false, zO.c));
      this.k = new AL(this);
      int[] var10004 = new int[a<"f">(16375, 6202110342339264242L ^ var1)];
      var10004[0] = a<"f">(23416, 7072852434375973483L ^ var1);
      var10004[1] = a<"f">(27102, 3753940249342847194L ^ var1);
      var10004[2] = a<"f">(26455, 5446593944114341456L ^ var1);
      var10004[3] = a<"f">(15916, 6833797899801591611L ^ var1);
      var10004[4] = a<"f">(5139, 7505717163165308161L ^ var1);
      var10004[5] = a<"f">(2428, 1908564826070894696L ^ var1);
      var10004[a<"f">(6865, 9129386417009515465L ^ var1)] = a<"f">(28492, 6708780920220495447L ^ var1);
      var10004[a<"f">(10682, 2310150162134624422L ^ var1)] = a<"f">(14138, 1617597102948087339L ^ var1);
      var10004[a<"f">(12489, 5084849809813860831L ^ var1)] = a<"f">(5139, 7505717163165308161L ^ var1);
      var10004[a<"f">(9880, 7565576563957229470L ^ var1)] = a<"f">(30390, 2421166212458002348L ^ var1);
      var10004[a<"f">(2020, 214538728815085306L ^ var1)] = a<"f">(2428, 1908564826070894696L ^ var1);
      var10004[a<"f">(14053, 476828378489485304L ^ var1)] = a<"f">(26455, 5446593944114341456L ^ var1);
      var10004[a<"f">(15740, 5561055094524640355L ^ var1)] = a<"f">(18193, 7682257301296252424L ^ var1);
      var10004[a<"f">(11584, 9068821391314250837L ^ var1)] = a<"f">(16904, 7001801440705119000L ^ var1);
      this.n = (AQ)b<"í">(new AQ(this, b<"B">(var10004, 2919157365840153812L, var1)), false, 2919055104092593975L, var1);
   }

   @EventHandler
   public native void h(Yb var1);

   static {
      Loader.initClass(hZ.class);
      _3b78c230026e05d1c6bad257e0c9898b();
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

   private static native void _3b78c230026e05d1c6bad257e0c9898b();
}
