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

public class hU extends xC {
   bA F;
   bN R;
   NJ l;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public hU() {
      long var1 = a ^ 25272079360336L;
      super(eu.B(171, false, zO.c));
      this.F = b<"è">(
         b<"è">(
            b<"è">(new bA(this, "Totem Item"), CFi.Z, 6705599950616586794L, var1),
            new jW[]{b<"Ì">(b<"ÿ">(6703708175406773231L, var1), 6704486437728041154L, var1)},
            6704432533974947608L,
            var1
         ),
         6704235637640008687L,
         var1
      );
      this.R = b<"è">(
         b<"è">(
            b<"è">(b<"è">(new bN(this, "Target Slot"), 1.0, 6703676449946068617L, var1), 1.0, 6705804970204583602L, var1),
            9.0,
            6704099875881305758L,
            var1
         ),
         1.0,
         6704556330364182567L,
         var1
      );
      this.l = new NJ(this);
   }

   @Override
   public native void W();

   @EventHandler
   public native void o(Y4 var1);

   @EventHandler
   public native void R(JT var1);

   static {
      Loader.initClass(hU.class);
      _5888f0ea1f0ffbca1cdbd1edfe19cf44();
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

   private static native void _5888f0ea1f0ffbca1cdbd1edfe19cf44();
}
