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
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class SW {
   private static float Z;
   private static String[] i;
   private static int a;
   private static int Y;
   private static int T;
   private static int g;
   private static int y;
   private static int v;
   final L0 f;
   final L0 A;
   final L0 E;
   final L0 R;
   final L2<od> w;
   public final L2<od> P;
   final Lu l;
   public final LA x;
   public final HO I;
   public final LA p;
   public final LA b;
   private final LA[] z;
   public final LM<v5> N;
   public final LM<yK> F;
   final HO K;
   public final HO M;
   final L2<od> B;
   public final LA O;
   private final Oz r;
   private int C;
   private final Consumer<od> j;
   private int q;
   private static long c;
   private static String[] d;
   private static ConcurrentMap e;
   private static Map h;
   private static long[] k;
   private static ConcurrentMap m;
   private static Map n;
   private static long o;
   private static Object[] s;
   private static String[] t;

   public SW(Uj var1, Oz var2, Consumer<od> var3) {
      long var4 = c ^ 12377391176698L;
      long var10001 = var4 ^ 120960596395473L;
      int var6 = (int)((var4 ^ 120960596395473L) >>> 48);
      int var7 = (int)((var4 ^ 120960596395473L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      super();
      this.z = new LA[3];
      this.r = var2;
      this.j = var3;
      this.f = c<"º">(var1, 0.0F, 2664115934451578642L, var4);
      this.A = c<"º">(var1, 0.0F, 2664115934451578642L, var4);
      this.E = c<"º">(var1, 1.0F, 2664115934451578642L, var4);
      this.R = c<"º">(var1, 1.0F, 2664115934451578642L, var4);
      this.w = c<"º">(var1, c<"ª">(2665485675835507976L, var4), 2664857590198472154L, var4);
      this.P = c<"º">(var1, c<"ª">(2665485675835507976L, var4), 2664857590198472154L, var4);
      this.l = c<"º">(var1, 0, 2665689668035833975L, var4);
      this.x = c<"º">(var1, 3, 2663997930213571587L, var4);
      c<"º">(this.x, i[0], 2666091023045390518L, var4);
      this.I = c<"º">(var1, false, 2665017018222676466L, var4);
      this.p = c<"º">(var1, b<"r">(7652, 5596659004298053703L ^ var4), 2663997930213571587L, var4);
      String[] var10000 = c<"G">(2666022447338035166L, var4);
      this.b = c<"º">(var1, 4, 2663997930213571587L, var4);
      String[] var9 = var10000;
      int var10 = 0;

      while (true) {
         if (var10 < this.z.length) {
            try {
               this.z[var10] = c<"º">(var1, b<"r">(13051, 228312615707797327L ^ var4), 2663997930213571587L, var4);
               if (var9 == null) {
                  break;
               }

               var10++;
               if (var9 != null) {
                  continue;
               }
            } catch (NumberFormatException var12) {
               throw c<"G">(var12, 2665147891736761292L, var4);
            }

            label48: {
               try {
                  if (c<"G">(2663890073203263153L, var4)) {
                     var15 = false;
                     break label48;
                  }
               } catch (NumberFormatException var13) {
                  throw c<"G">(var13, 2665147891736761292L, var4);
               }

               var15 = true;
            }

            c<"G">(var15, 2664704056369838745L, var4);
         }

         this.N = c<"º">(var1, i.length, 2664211065920852069L, var4);
         break;
      }

      var10 = 0;

      while (true) {
         if (var10 < i.length) {
            try {
               c<"º">(this.N, new v5(var10, i[var10]), 2664650423395484557L, var4);
               if (var9 == null) {
                  break;
               }

               var10++;
               if (var9 != null) {
                  continue;
               }
            } catch (NumberFormatException var11) {
               throw c<"G">(var11, 2665147891736761292L, var4);
            }
         }

         this.F = c<"º">(var1, b<"r">(30784, 684813803232472528L ^ var4), 2664211065920852069L, var4);
         this.K = c<"º">(var1, true, 2665017018222676466L, var4);
         short var16 = (short)var6;
         Object[] var10005 = new Object[]{null, null, Integer.valueOf((short)var8)};
         var10005[1] = var7;
         var10005[0] = Integer.valueOf(var16);
         this.s(var10005);
         this.M = c<"º">(var1, false, 2665017018222676466L, var4);
         this.B = c<"º">(var1, c<"ª">(2657603215855333635L, var4), 2664857590198472154L, var4);
         this.O = c<"º">(var1, b<"r">(30463, 4313915244562719556L ^ var4), 2663997930213571587L, var4);
         break;
      }
   }

   public native LA y();

   public native LA X();

   public native LA w();

   public native void P(boolean var1);

   public native void t(od var1);

   public native void r();

   public native void I(float var1);

   public native void r(float var1);

   public native void V(float var1);

   public native void v(float var1);

   public native void o(od var1);

   public native void z();

   public native void X(int var1);

   native @Nullable yK E(Object[] var1);

   private native void s(Object[] var1);

   private native @Nullable yK y(Object[] var1);

   public native void g();

   native void u(Object[] var1);

   public native void T(int var1);

   public native void V(int var1);

   public native void r(CharSequence var1);

   public native void h(int var1, CharSequence var2);

   native void z(Object[] var1);

   public native void A();

   public native void B(od var1);

   public native void Q(od var1);

   native void k(Object[] var1);

   native void O(Object[] var1);

   private native void o(Object[] var1);

   private native void G(Object[] var1);

   private native void X(Object[] var1);

   private native String W(Object[] var1);

   private native String z(Object[] var1);

   private native boolean R(Object[] var1);

   static {
      Loader.initClass(SW.class);
      _7805e162dc69f2423c39e932c5823d64();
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

   private static native void _7805e162dc69f2423c39e932c5823d64();
}
