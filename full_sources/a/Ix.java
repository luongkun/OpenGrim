package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import native.Loader;
import org.jspecify.annotations.Nullable;

class Ix implements gg {
   private final Mc D;
   private final be B;
   private final double k;
   private final rk w;
   private @Nullable int[] M;
   private @Nullable double[] t;
   private int b;
   private int T;
   private int r;
   private int O;
   private double g;
   private int E;
   private int j;
   final WH this$0;
   private static long a;
   private static long c;
   private static Object[] d;
   private static String[] e;

   Ix(WH var1, Mc var2, be var3, double var4) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.w = new rk();
      this.D = var2;
      this.B = var3;
      this.k = var4;
   }

   native void N(Object[] var1);

   int V(Object[] var1) {
      long var5 = (Long)var1[2];
      int var7 = (Integer)var1[1];
      int var2 = (Integer)var1[3];
      int var3 = (Integer)var1[4];
      int var4 = (Integer)var1[0];
      var5 = a ^ var5;
      this.b = var4;
      this.T = var7;
      this.r = var2;
      this.O = var3;
      this.g = a<"Ö">(this.D, var4, -3403283171148394083L, var5);
      this.E = a<"Ö">(this.D, var4, -3403502267695797423L, var5);
      this.j = a<"Ö">(this.D, var4, -3403431109311574492L, var5);
      return a<"Ý">(this.this$0.T, var7, var2, var3, this.w, this, -3403383322058216099L, var5);
   }

   @Override
   public native void R(rk var1);

   static {
      Loader.initClass(Ix.class);
      _028b4edadef603a317281f71febb94b0();
   }

   private static native Pl a(Pl var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _028b4edadef603a317281f71febb94b0();
}
