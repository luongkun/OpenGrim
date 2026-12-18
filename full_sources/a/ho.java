package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class ho extends xC {
   private final AQ F;
   private final bE s;
   private final AQ A;
   private final bJ w;
   private final bJ U;
   private final AQ u;
   private final AQ Z;
   private final AQ r;
   private final bN b;
   private final AQ O;
   private final AQ h;
   private final aZ D;
   private final aZ c;
   private int j;
   private final Set<Integer> G;
   private zD I;
   private static long a;
   private static String[] d;
   private static ConcurrentMap f;
   private static Map g;
   private static long[] k;
   private static ConcurrentMap l;
   private static Map n;
   private static Object[] o;
   private static String[] p;

   public ho() {
      long var1 = a ^ 67356999102851L;
      super(eu.B(28, false, zO.c));
      this.F = (AQ)c<"â">(new AQ(this, "Activate On Key"), false, -3390756669634107379L, var1);
      this.s = c<"â">(new bE(this, "Activation Key"), c<"Æ">(-3387246784561417451L, var1), -3390370100514808949L, var1);
      this.A = (AQ)c<"â">(new AQ(this, "Simulate Mouse"), false, -3390756669634107379L, var1);
      this.w = c<"â">(
         c<"â">(
            c<"â">(
               c<"â">(c<"â">(new bJ(this, "Place Delay"), 1.0, -3389521196322711579L, var1), 0.0, -3400820730969746992L, var1),
               10.0,
               -3387957756755982167L,
               var1
            ),
            0.0,
            0.0,
            -3390975362674675512L,
            var1
         ),
         " ticks",
         -3390166660158404754L,
         var1
      );
      this.U = c<"â">(
         c<"â">(
            c<"â">(
               c<"â">(c<"â">(new bJ(this, "Break Delay"), 1.0, -3389521196322711579L, var1), 0.0, -3400820730969746992L, var1),
               10.0,
               -3387957756755982167L,
               var1
            ),
            0.0,
            0.0,
            -3390975362674675512L,
            var1
         ),
         " ticks",
         -3390166660158404754L,
         var1
      );
      c<"Ê">(-3386783351144044430L, var1);
      this.u = (AQ)c<"â">(new AQ(this, "No Count Glitch"), false, -3390756669634107379L, var1);
      this.Z = (AQ)c<"â">(new AQ(this, "No Bounce"), false, -3390756669634107379L, var1);
      this.r = (AQ)c<"â">(new AQ(this, "Stop on Kill"), false, -3390756669634107379L, var1);
      this.b = c<"â">(
         c<"â">(
            c<"â">(
               c<"â">(c<"â">(new bN(this, "Stop Time"), 25.0, -3390004807988998981L, var1), 0.0, -3389728520767741639L, var1),
               8000.0,
               -3388207411707333563L,
               var1
            ),
            1000.0,
            -3400976693533584854L,
            var1
         ),
         " ms",
         -3390611707065093408L,
         var1
      );

      try {
         this.O = (AQ)c<"â">(new AQ(this, "Damage Tick"), false, -3390756669634107379L, var1);
         this.h = (AQ)c<"â">(new AQ(this, "Predict Id"), false, -3390756669634107379L, var1);
         this.D = c<"Ê">(-3391099766477929251L, var1);
         this.c = c<"Ê">(-3391051224108060799L, var1);
         this.G = new HashSet<>();
         c<"â">(this.s, this.F::f, -3389762916859245906L, var1);
         c<"â">(this.b, this.r::f, -3387395016561237195L, var1);
         if (c<"Ê">(-3390867740351721125L, var1)) {
            c<"Ê">(new int[3], -3401032731617707555L, var1);
         }
      } catch (Pl var4) {
         throw c<"Ê">(var4, -3387012429135547174L, var1);
      }
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public native void C(Y5 var1);

   private native void J(Object[] var1);

   private native void G(Object[] var1);

   private native boolean R(Object[] var1);

   private native void P(Object[] var1);

   private native void Y(Object[] var1);

   private native boolean t(Object[] var1);

   private static boolean E(int var0, char var1, char var2, CEs var3) {
      long var4 = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a;
      int[] var10000 = c<"Ê">(-6159869016699088370L, var4);
      CEK var7 = c<"â">(var3, -6160227789337550389L, var4);
      int[] var6 = var10000;

      label33: {
         try {
            var10 = var7;
            if (var6 != null) {
               break label33;
            }

            if (var7 == null) {
               return false;
            }
         } catch (Pl var9) {
            throw c<"Ê">(var9, -6160097885302583642L, var4);
         }

         var10 = var7;
      }

      try {
         boolean var11 = c<"â">(var10, c<"Æ">(-6159647678734175531L, var4), -6157012882781657155L, var4);
         if (var6 != null) {
            return var11;
         }

         if (var11) {
            return true;
         }
      } catch (Pl var8) {
         throw c<"Ê">(var8, -6160097885302583642L, var4);
      }

      return false;
   }

   private native boolean N(Object[] var1);

   private native void g(Object[] var1);

   @Generated
   public native AQ n();

   @Generated
   public native bE R();

   @Generated
   public native AQ h();

   @Generated
   public native bJ g();

   @Generated
   public native bJ f();

   @Generated
   public native AQ T();

   @Generated
   public native AQ Z();

   @Generated
   public native AQ G();

   @Generated
   public native bN N();

   @Generated
   public native AQ c();

   @Generated
   public native aZ N();

   @Generated
   public native aZ G();

   static {
      Loader.initClass(ho.class);
      _4580870576901b8375a2cf841b780518();
   }

   private static native Pl a(Pl var0);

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

   private static native void _4580870576901b8375a2cf841b780518();
}
