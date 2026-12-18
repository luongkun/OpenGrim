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

public class uk extends xC {
   private final bv J;
   private final bA h;
   private la z;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public uk() {
      long var1 = a ^ 39260866664934L;
      super(eu.B(143, false, zO.z));
      this.J = b<"þ">(new bv(this, "Entities"), b<"J">(-4050514792646123111L, var1), -4050862119344474088L, var1);
      this.h = b<"þ">(
         b<"þ">(
            new bA(this, "Allowed Blocks"),
            CFi.X,
            new jW[]{b<"Ó">(b<"J">(-4049683893961305199L, var1), -4049342834606493407L, var1)},
            -4048862061478591111L,
            var1
         ),
         new jW[]{b<"Ó">(b<"J">(-4049496124569455155L, var1), -4049342834606493407L, var1)},
         -4049080957700067301L,
         var1
      );
   }

   @Override
   public native void W();

   @EventHandler
   public native void q(Yy var1);

   @EventHandler
   public native void W(Y1 var1);

   private native void c(Object[] var1);

   private native M3 D(Object[] var1);

   static {
      Loader.initClass(uk.class);
      _eb6f94efe1ce6ba6e775d948939ebc76();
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

   private static native void _eb6f94efe1ce6ba6e775d948939ebc76();
}
