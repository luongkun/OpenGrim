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
      super(eu.B(20, false, zO.c));
      this.k = b<"Ð">(
         b<"Ð">(
            b<"Ð">(
               b<"Ð">(b<"Ð">(new bN(this, "Entity Value"), 0.01, 726725050242537019L, var1), 3.0, 726976897895270001L, var1),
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
      this.r = b<"Ð">(
         b<"Ð">(
            b<"Ð">(
               b<"Ð">(b<"Ð">(new bN(this, "Blocks Value"), 0.01, 726725050242537019L, var1), 4.5, 726976897895270001L, var1),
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
