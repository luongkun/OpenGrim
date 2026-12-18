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

public class u5 extends xC {
   static int F;
   static double[] o;
   static double p;
   static double h;
   private final bF z;
   private final AQ J;
   static CEs O;
   private as E;
   private M3 g;
   private Pg M;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] f;
   private static ConcurrentMap j;
   private static Map k;
   private static Object[] l;
   private static String[] n;

   public u5() {
      long var1 = a ^ 42492297545960L;
      super(eu.B(72, false, zO.z).A(false));
      this.z = (bF)c<"È">(
         c<"È">(
            new bF(
               this,
               c<"w">(
                  new int[]{
                     78,
                     97,
                     109,
                     101
                  },
                  -4186112649271588422L,
                  var1
               )
            ),
            32,
            -4186446777185558100L,
            var1
         ),
         "",
         -4180369881657252409L,
         var1
      );
      this.J = (AQ)c<"È">(new AQ(this, "Copy Inventory"), false, -4183451985047972030L, var1);
      this.E = as.Q;
      this.g = c<"t">(-4182005913285531537L, var1);
      this.M = c<"t">(-4183596869351637768L, var1);
   }

   @Override
   public native void R();

   public native void z();

   public native void H();

   public native boolean b();

   public native CEs e();

   public native as u();

   public native M3 c();

   public native void P(String var1);

   public native boolean S(String var1, Pg var2);

   public native void r(as var1, M3 var2);

   @EventHandler
   public native void P(Y5 var1);

   @EventHandler
   public native void t(JL var1);

   @Override
   public native void W();

   private native boolean E(Object[] var1);

   private native Integer z(Object[] var1);

   private native boolean P(Object[] var1);

   private native void w(Object[] var1);

   private native void J(Object[] var1);

   private native void h(Object[] var1);

   static {
      Loader.initClass(u5.class);
      _57cd44b6f3341e3ba5ef6a7aa6d67a67();
   }

   private static native NumberFormatException a(NumberFormatException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _57cd44b6f3341e3ba5ef6a7aa6d67a67();
}
