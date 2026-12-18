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
      super(eu.B(156, false, zO.c));
      this.U = b<"ñ">(
         b<"ñ">(
            b<"ñ">(
               b<"ñ">(b<"ñ">(new bN(this, "Min Fall Distance"), 0.1, 635457697435300748L, var1), 0.0, 636125166107128827L, var1),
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
      this.a = new bZ(this, "Click Mode");
      bZ var10003 = this.a;
      this.r = new ri(var10003, "Vanilla");
      var10003 = this.a;
      this.R = new ri(var10003, "Blatant");
      this.h = b<"ñ">(
         b<"ñ">(
            b<"ñ">(b<"ñ">(new bN(this, "Hit Per Tick"), 10.0, 639136008890256286L, var1), 1.0, 636125166107128827L, var1),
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
