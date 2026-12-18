package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import lombok.Generated;
import native.Loader;

public class Tc {
   private final Nx v;
   private final DE q;
   private final En h;
   private final KK Y;
   private final Ch w;
   private final ey s;
   private final p H;
   private static AY[] I;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native Tc E(Nx var0, DE var1, En var2, KK var3, Ch var4, ey var5, p var6);

   @Generated
   public native Nx D();

   @Generated
   public native DE Q();

   @Generated
   public native En y();

   @Generated
   public native KK t();

   @Generated
   public native Ch e();

   @Generated
   public native ey N();

   @Generated
   public native p u();

   @Generated
   private Tc(Nx var1, DE var2, En var3, KK var4, Ch var5, ey var6, p var7) {
      this.v = var1;
      this.q = var2;
      this.h = var3;
      this.Y = var4;
      this.w = var5;
      this.s = var6;
      this.H = var7;
   }

   public static void B(AY[] var0) {
      I = var0;
   }

   public static AY[] m() {
      return I;
   }

   static {
      Loader.initClass(Tc.class);
      _38fb0a5bca2cf669c523b6a943ef3359();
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

   private static native void _38fb0a5bca2cf669c523b6a943ef3359();
}
