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

public class uy extends xC {
   private final bJ k;
   private final aZ O;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public uy() {
      long var1 = a ^ 91146992019999L;
      super(eu.B(25, false, zO.z));
      this.k = b<"ö">(
         b<"ö">(
            b<"ö">(
               b<"ö">(b<"ö">(new bJ(this, "Cooldown"), 1.0, 5229959579206322665L, var1), 0.0, 5231655094605559660L, var1),
               10.0,
               5231064132059454175L,
               var1
            ),
            0.0,
            0.0,
            5231776753146754179L,
            var1
         ),
         b,
         5232740698167755761L,
         var1
      );
      this.O = b<"T">(5232042083024850632L, var1);
   }

   @EventHandler
   public native void H(Y5 var1);

   static {
      Loader.initClass(uy.class);
      _f009be51e57a1f4120fbea7a8f1c671c();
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

   private static native void _f009be51e57a1f4120fbea7a8f1c671c();
}
