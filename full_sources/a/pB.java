package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class pB {
   private final xC v;
   private final zr G;
   private final TU L;
   private float R;
   private RM r;
   private HU Y;
   private RL E;
   private float A;
   private int U;
   private boolean i;
   private boolean a;
   private boolean y;
   private boolean D;
   private boolean t;
   private boolean z;
   private static long b;
   private static long c;
   private static Object[] d;
   private static String[] e;

   private pB(xC var1, zr var2, TU var3, long var4) {
      var4 = b ^ var4;
      super();
      this.R = 3.0F;
      this.r = RM.u;
      this.Y = HU.T;
      this.E = RL.c;
      this.A = 0.9F;
      this.U = (int)c;
      this.v = var1;
      this.G = var2;
      this.L = var3;
   }

   public native pB q(float var1);

   public native pB U(RM var1);

   public native pB o(HU var1);

   public native pB t(RL var1);

   public native pB K(float var1);

   public native pB C(int var1);

   public native pB r(boolean var1);

   public native pB P(boolean var1);

   public native pB J(boolean var1);

   public native pB C(boolean var1);

   public native pB n(boolean var1);

   public native pB G(boolean var1);

   public native CJA J();

   static {
      Loader.initClass(pB.class);
      _41466fec91f488213d651e29eb0e9035();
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

   private static native void _41466fec91f488213d651e29eb0e9035();
}
