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
import org.jspecify.annotations.Nullable;

public class qu extends OB {
   private static float KX;
   private static float KM;
   private static float KC;
   private static float K7;
   private static float KJ;
   public final MY Kj;
   private final kp KK;
   private final gP KY;
   private @Nullable Po KG;
   private static long ab;
   private static long[] bb;
   private static ConcurrentMap db;
   private static Map eb;
   private static Object[] gb;
   private static String[] ib;

   public qu() {
      long var1 = ab ^ 100507315070631L;
      super();
      this.Kj = new MY(this, b<"j">(8751, 2664533580173326520L ^ var1), d<"è">(-7662985146164416196L, var1));
      this.KK = new kp(b<"j">(27600, 2208479400220258628L ^ var1));
      this.KY = new gP();
   }

   @Override
   protected native void l(MQ var1, long var2, Po var4);

   @Override
   protected native int W();

   @Override
   protected native void I(float var1, float var2, float var3, float var4);

   private native float O(Object[] var1);

   static {
      Loader.initClass(qu.class);
      _991f12ad815a9bcdc4f63f3dd5b69b71();
   }

   private static native Pl a(Pl var0);

   private static native int b(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void c();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _991f12ad815a9bcdc4f63f3dd5b69b71();
}
