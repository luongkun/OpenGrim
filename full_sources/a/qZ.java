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

public class qZ extends OB {
   static int vM;
   static int vI;
   static int vg;
   private static float vO;
   private static _E<nB> vC;
   public final Mk vY;
   public final Mk vi;
   public final Mo vy;
   public final fb<Sn> vS;
   public final fL vQ;
   public final fL vJ;
   private final float[] v8;
   private float va;
   private float vF;
   private float v2;
   private float vX;
   private @Nullable Sn v0;
   private float vH;
   private float v9;
   private int v1;
   private float vN;
   private float v6;
   private static long ab;
   private static long[] bb;
   private static ConcurrentMap db;
   private static Map eb;
   private static Object[] gb;
   private static String[] ib;

   public qZ() {
      long var1 = ab ^ 40633381900296L;
      super();
      this.vY = new Mk(this, 60.0F, d<"f">(-8603836351486224094L, var1));
      this.vi = new Mk(this, 100.0F, d<"f">(-8603836351486224094L, var1));
      this.vy = new Mo(this, 0, d<"f">(-8603836351486224094L, var1));
      this.vS = new fb<>();
      this.vQ = new fL();
      this.vJ = new fL();
      this.v8 = new float[4];
      this.vH = Float.NaN;
      this.v9 = Float.NaN;
   }

   @Override
   protected native void I(float var1, float var2, float var3, float var4);

   @Override
   public native boolean Q(iF var1);

   @Override
   public native void X(iF var1);

   @Override
   public native void g();

   native Sn o(Object[] var1);

   native Sn q(Object[] var1);

   private native boolean L(Object[] var1);

   private native void I(Object[] var1);

   private native int o(Object[] var1);

   private native int g(Object[] var1);

   private static native float H(Object[] var0);

   private native void g(Object[] var1);

   private native void t(Object[] var1);

   private native void D(Object[] var1);

   private native boolean u(Object[] var1);

   private native boolean F(Object[] var1);

   static {
      Loader.initClass(qZ.class);
      _ca6560941e9996d13e8dba21ff685235();
   }

   private static native Pl a(Pl var0);

   private static native String b(byte[] var0);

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

   private static native void _ca6560941e9996d13e8dba21ff685235();
}
