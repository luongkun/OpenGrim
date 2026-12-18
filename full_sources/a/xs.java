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

public class xs extends xC {
   bZ h;
   ri v;
   ri w;
   bN A;
   bD<RV> I;
   bJ l;
   NJ c;
   private static long a;
   private static String b;
   private static long[] d;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] j;
   private static String[] k;

   public xs() {
      long var1 = a ^ 18563473810614L;
      super(eu.B(139, false, zO.c));
      this.h = new bZ(this, "Swap Mode");
      this.v = new ri(
         this.h,
         b<"ý">(
            new int[]{
               83,
               108,
               111,
               116
            },
            -6944925392322664413L,
            var1
         )
      );
      this.w = new ri(
         this.h,
         b<"ý">(
            new int[]{
               73,
               116,
               101,
               109
            },
            -6944925392322664413L,
            var1
         )
      );
      this.A = b<"ª">(
         b<"ª">(
            b<"ª">(b<"ª">(new bN(this, "Target Slot"), 1.0, -6945857148688427481L, var1), 1.0, -6952382170913082850L, var1),
            9.0,
            -6946331268870972761L,
            var1
         ),
         1.0,
         -6944689590852107072L,
         var1
      );
      this.I = new bD<>(
         this,
         b<"ý">(
            new int[]{
               73,
               116,
               101,
               109,
               115
            },
            -6944925392322664413L,
            var1
         ),
         RV::new
      );
      this.l = b<"ª">(
         b<"ª">(
            b<"ª">(
               b<"ª">(b<"ª">(new bJ(this, "Return Delay"), 10.0, -6945485212085938562L, var1), 0.0, -6946608939931307163L, var1),
               1000.0,
               -6946234956701330463L,
               var1
            ),
            50.0,
            100.0,
            -6945085230530116540L,
            var1
         ),
         b,
         -6944797050316807040L,
         var1
      );
      this.c = new NJ(this);
      b<"ª">(this.A, this.v::P, -6944991639016563789L, var1);
      b<"ª">(this.I, this.w::P, -6946250205104051136L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void O(Y4 var1);

   @EventHandler
   public native void q(JT var1);

   private native int a(Object[] var1);

   static {
      Loader.initClass(xs.class);
      _a98bcb5634f67e6fef8d1092c3d4d615();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _a98bcb5634f67e6fef8d1092c3d4d615();
}
