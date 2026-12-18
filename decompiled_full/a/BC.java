package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class BC {
   private final float[] R;
   private int U;
   private long b;
   private static int M;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static long f;
   private static Object[] g;
   private static String[] h;

   public BC() {
      long var1 = a ^ 118992320450081L;
      super();
      int var10000 = b<"U">(-1131190956955929981L, var1);
      this.R = new float[a<"u">(24753, 5848770531433316573L ^ var1)];
      this.U = a<"u">(1604, 5586352581890893353L ^ var1);
      this.b = f;
      Arrays.fill(this.R, 0.0F);
      int var3 = var10000;

      try {
         b<"U">(this, -1131687764202602287L, var1);
         if (b<"U">(-1131900152690843686L, var1)) {
            b<"U">(++var3, -1131878446899755517L, var1);
         }
      } catch (Pl var4) {
         throw b<"U">(var4, -1132004414533147499L, var1);
      }
   }

   @EventHandler
   public native void g(Yo var1);

   public native float Z();

   public static void V(int var0) {
      M = var0;
   }

   public static int s() {
      return M;
   }

   public static int p() {
      int var0 = s();
      return var0 == 0 ? 52 : 0;
   }

   static {
      Loader.initClass(BC.class);
      _07d71c74ee04334e9a36b3888a31129d();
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

   private static native void _07d71c74ee04334e9a36b3888a31129d();
}
