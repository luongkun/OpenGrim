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

public class xd extends xC {
   private final bN v;
   private final AQ j;
   private final AQ f;
   private final AQ D;
   private boolean q;
   private final dp g;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map h;
   private static Object[] k;
   private static String[] l;

   public xd() {
      long var1 = a ^ 123121547423839L;
      super(eu.B(23, false, zO.c));
      this.v = b<"Î">(
         b<"Î">(
            b<"Î">(
               b<"Î">(b<"Î">(new bN(this, "Chance"), 1.0, 5249547331424124475L, var1), 1.0, 5243704088333577449L, var1),
               100.0,
               5250034299125011646L,
               var1
            ),
            100.0,
            5249464319688923919L,
            var1
         ),
         b,
         5250923915830681500L,
         var1
      );
      this.j = (AQ)b<"Î">(new AQ(this, "Cancel In Fire"), false, 5250304410119528221L, var1);
      this.f = (AQ)b<"Î">(new AQ(this, "Only From Players"), true, 5250304410119528221L, var1);
      this.D = (AQ)b<"Î">(new AQ(this, "Only While Looking At Target"), false, 5250304410119528221L, var1);
      this.g = new dp();
   }

   @Override
   public native void W();

   @EventHandler
   public native void t(Jx var1);

   @EventHandler
   public native void j(YE var1);

   private static native boolean i(Object[] var0);

   private static native boolean o(Object[] var0);

   private static native boolean S(Object[] var0);

   static {
      Loader.initClass(xd.class);
      _427ccf3372e6d3f21f8388526555baa6();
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

   private static native void _427ccf3372e6d3f21f8388526555baa6();
}
