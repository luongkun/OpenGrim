package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class Tp extends Tf {
   private @Nullable a_ R;
   private float O;
   private boolean H;
   private static long a;
   private static String b;
   private static Object[] e;
   private static String[] f;

   native void S(Object @Nullable [] var1);

   @Override
   public void F(_F var1, float var2, float var3) {
      long var4 = a ^ 126571743617287L;
      b<"D">(b<"D">(b<"j">(6018034008920356193L, var4), 6017958441188251299L, var4), var1, this.R, 0.0F, 0.0F, var2, this.O, this.H, 6018147951768209293L, var4);
   }

   @Override
   public native String toString();

   static {
      Loader.initClass(Tp.class);
      _72d9efde3a556e888fcc3d24eee290c5();
   }

   private static native String a(byte[] var0);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _72d9efde3a556e888fcc3d24eee290c5();
}
