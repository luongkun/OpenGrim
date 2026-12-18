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
import lombok.Generated;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class hh extends xC implements zC, F5 {
   static float j;
   private final bN S;
   private final Aw f;
   private final bv A;
   private final bu N;
   private final rR s;
   private final rR l;
   private final rR c;
   private final b2 h;
   private final bt M;
   private final bN R;
   private final AV G;
   private final AQ F;
   private final A5 a;
   private final Fc g;
   private final d3 r;
   static float U;
   private zr E;
   private static long b;
   private static String d;
   private static long[] k;
   private static ConcurrentMap n;
   private static Map o;
   private static Object[] p;
   private static String[] q;

   public hh() {
      long var1 = b ^ 113311332695579L;
      super(eu.B(120, false, zO.c));
      this.S = b<"o">(
         b<"o">(
            b<"o">(
               b<"o">(b<"o">(new bN(this, "Min Fall Distance"), 0.1, -8170298116459179509L, var1), 1.5, -8169853083012709991L, var1),
               12.0,
               -8170547068367141134L,
               var1
            ),
            4.0,
            -8171072144928220770L,
            var1
         ),
         d,
         -8171731363184724615L,
         var1
      );
      this.f = new Aw(this);
      this.A = b<"o">(new bv(this, "Targets"), b<"G">(-8170884546349947979L, var1), -8176322757325874691L, var1);
      this.N = new bu(this, "Target Options");
      bu var10003 = this.N;
      this.s = new rR(var10003, "Ignore Friends");
      var10003 = this.N;
      this.l = new rR(var10003, "Ignore Naked");
      var10003 = this.N;
      this.c = new rR(var10003, "Ignore In Damage Tick");
      this.h = new b2(this);
      this.M = new bt(this);
      this.R = b<"o">(
         b<"o">(
            b<"o">(
               b<"o">(b<"o">(new bN(this, "Hit Distance"), 0.01, -8170298116459179509L, var1), 2.5, -8169853083012709991L, var1),
               5.0,
               -8170547068367141134L,
               var1
            ),
            3.0,
            -8171072144928220770L,
            var1
         ),
         d,
         -8171731363184724615L,
         var1
      );
      this.G = new AV(this);
      this.F = (AQ)b<"o">(new AQ(this, "Change Armor"), false, -8176366340228987525L, var1);
      this.a = new A5(this, "Limit FOV");
      this.g = new Fc();
      this.r = new d3();
   }

   @Override
   public native void W();

   @Override
   public @Nullable oD f(cC var1) {
      long var2 = b ^ 118658983133999L;

      try {
         if (var1 == b<"G">(8336907111658803517L, var2)) {
            return b<"G">(8334180714206656721L, var2);
         }
      } catch (Pl var4) {
         throw b<"À">(var4, 8334117187898197633L, var2);
      }

      return null;
   }

   @Override
   public void x(cC var1, J var2, Dw var3) {
      long var4 = b ^ 99879142410615L;
      b<"o">(this.a, b<"o">(var3, -5047584210623546337L, var4), -5050163344354609037L, var4);
   }

   @EventHandler
   public native void u(Yr var1);

   @EventHandler
   public native void e(Y4 var1);

   @EventHandler
   public native void a(Y5 var1);

   @Override
   public native boolean S();

   @Override
   public native dy l();

   @Override
   public native boolean O();

   @Override
   public native float J();

   private native void e(Object[] var1);

   private native mz r(Object[] var1);

   private native void k(Object[] var1);

   private native CJA R(Object[] var1);

   private native void i(Object[] var1);

   private native boolean W(Object[] var1);

   private native void s(Object[] var1);

   private native void T(Object[] var1);

   private boolean f(Object[] var1) {
      int var4 = (Integer)var1[0];
      int var2 = (Integer)var1[2];
      int var3 = (Integer)var1[1];
      long var5 = ((long)var4 << 32 | (long)var3 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ b;
      boolean var7 = b<"À">(-8708382062749016673L, var5);

      try {
         double var9;
         int var10000 = (
                  var9 = b<"o">(b<"o">(b<"G">(-8702730666774557638L, var5), -8707765421357099831L, var5), -8709917349700315582L, var5)
                     - b<"o">(this.S, -8708112358239512490L, var5)
               )
               == 0.0
            ? 0
            : (var9 < 0.0 ? -1 : 1);
         if (!var7) {
            return (boolean)var10000;
         }

         if (var10000 >= 0) {
            return true;
         }
      } catch (Pl var8) {
         throw b<"À">(var8, -8709491769920278008L, var5);
      }

      return false;
   }

   private native boolean v(Object[] var1);

   private native boolean X(Object[] var1);

   private native zr u(Object[] var1);

   private native float S(Object[] var1);

   private native void E(Object[] var1);

   @Generated
   @Override
   public native zr N();

   static {
      Loader.initClass(hh.class);
      _45c10f3191644806f831108afa406333();
   }

   private static native Pl c(Pl var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int m(long var0, long var2);

   private static native void d();

   private static native Class n(long var0, long var2);

   private static native Field g(Class var0, String var1, Class var2);

   private static native Field h(Class var0, String var1, Class var2);

   private static native Field o(long var0, long var2);

   private static native Method g(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method p(long var0, long var2);

   private static native MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _45c10f3191644806f831108afa406333();
}
