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

public class uu extends xC {
   private final bu O;
   private final rR G;
   private final rR M;
   private final bN U;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public uu() {
      long var1 = a ^ 78053293176371L;
      super(eu.B(37, false, zO.P));
      this.O = new bu(this, "Cancel Push");
      bu var10003 = this.O;
      this.G = b<"H">(new rR(var10003, "Block Push"), 999857344301151019L, var1);
      var10003 = this.O;
      this.M = new rR(var10003, "Entity Push");
      this.U = b<"H">(
         b<"H">(
            b<"H">(
               b<"H">(b<"H">(new bN(this, "Reduction"), 1.0, 1000594218585984335L, var1), 0.0, 1000786786326121277L, var1),
               100.0,
               1000409022622046528L,
               var1
            ),
            100.0,
            1001427665678839809L,
            var1
         ),
         b,
         1000758102039398236L,
         var1
      );
   }

   @EventHandler
   public native void O(Jp var1);

   @EventHandler
   public native void L(J7 var1);

   private native void H(Object[] var1);

   static {
      Loader.initClass(uu.class);
      _c29c9352de0f55b59de61f00e43c77d4();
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

   private static native void _c29c9352de0f55b59de61f00e43c77d4();
}
