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
      super(eu.B(a<"z">(30019, 4147034889718961353L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"z">(21989, 662674804679324787L ^ var1)];
      var10004[0] = a<"z">(3596, 6767862232099385241L ^ var1);
      var10004[1] = a<"z">(29250, 106972102868145104L ^ var1);
      var10004[2] = a<"z">(4674, 3473445149971117020L ^ var1);
      var10004[3] = a<"z">(766, 2746543386153608060L ^ var1);
      var10004[4] = a<"z">(4409, 1670612658949025962L ^ var1);
      var10004[5] = a<"z">(16813, 2084563741120962598L ^ var1);
      var10004[a<"z">(10978, 8687330874477824889L ^ var1)] = a<"z">(13147, 1481860553640628954L ^ var1);
      var10004[a<"z">(24796, 8922495221052834116L ^ var1)] = a<"z">(31462, 8657626190182194025L ^ var1);
      var10004[a<"z">(18854, 1380609351217031206L ^ var1)] = a<"z">(28463, 4505113511662718642L ^ var1);
      this.h = new bZ(this, b<"ý">(var10004, -6944925392322664413L, var1));
      this.v = new ri(
         this.h,
         b<"ý">(
            new int[]{
               a<"z">(3596, 6767862232099385241L ^ var1),
               a<"z">(11455, 540053687430958391L ^ var1),
               a<"z">(13147, 1481860553640628954L ^ var1),
               a<"z">(21627, 429766465370633720L ^ var1)
            },
            -6944925392322664413L,
            var1
         )
      );
      this.w = new ri(
         this.h,
         b<"ý">(
            new int[]{
               a<"z">(27359, 1404065686531410776L ^ var1),
               a<"z">(21627, 429766465370633720L ^ var1),
               a<"z">(28463, 4505113511662718642L ^ var1),
               a<"z">(23617, 1886196577783234008L ^ var1)
            },
            -6944925392322664413L,
            var1
         )
      );
      var10004 = new int[a<"z">(22169, 4341385057575876366L ^ var1)];
      var10004[0] = a<"z">(14572, 4055630199237761381L ^ var1);
      var10004[1] = a<"z">(4674, 3473445149971117020L ^ var1);
      var10004[2] = a<"z">(16720, 5658818203070668992L ^ var1);
      var10004[3] = a<"z">(30095, 4510242713256039435L ^ var1);
      var10004[4] = a<"z">(28463, 4505113511662718642L ^ var1);
      var10004[5] = a<"z">(21627, 429766465370633720L ^ var1);
      var10004[a<"z">(10978, 8687330874477824889L ^ var1)] = a<"z">(4409, 1670612658949025962L ^ var1);
      var10004[a<"z">(24796, 8922495221052834116L ^ var1)] = a<"z">(3596, 6767862232099385241L ^ var1);
      var10004[a<"z">(18854, 1380609351217031206L ^ var1)] = a<"z">(11455, 540053687430958391L ^ var1);
      var10004[a<"z">(21989, 662674804679324787L ^ var1)] = a<"z">(13147, 1481860553640628954L ^ var1);
      var10004[a<"z">(18040, 5070649241195882468L ^ var1)] = a<"z">(21627, 429766465370633720L ^ var1);
      this.A = b<"ª">(
         b<"ª">(
            b<"ª">(b<"ª">(new bN(this, b<"ý">(var10004, -6944925392322664413L, var1)), 1.0, -6945857148688427481L, var1), 1.0, -6952382170913082850L, var1),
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
               a<"z">(27359, 1404065686531410776L ^ var1),
               a<"z">(21627, 429766465370633720L ^ var1),
               a<"z">(28463, 4505113511662718642L ^ var1),
               a<"z">(23617, 1886196577783234008L ^ var1),
               a<"z">(21521, 7393757874821051787L ^ var1)
            },
            -6944925392322664413L,
            var1
         ),
         RV::new
      );
      var10004 = new int[a<"z">(15716, 500548683250949345L ^ var1)];
      var10004[0] = a<"z">(25147, 4886834751820432292L ^ var1);
      var10004[1] = a<"z">(28463, 4505113511662718642L ^ var1);
      var10004[2] = a<"z">(21627, 429766465370633720L ^ var1);
      var10004[3] = a<"z">(20579, 5738458864956355063L ^ var1);
      var10004[4] = a<"z">(16720, 5658818203070668992L ^ var1);
      var10004[5] = a<"z">(15618, 7976385689131342995L ^ var1);
      var10004[a<"z">(10978, 8687330874477824889L ^ var1)] = a<"z">(4409, 1670612658949025962L ^ var1);
      var10004[a<"z">(24796, 8922495221052834116L ^ var1)] = a<"z">(21702, 312540565162472776L ^ var1);
      var10004[a<"z">(18854, 1380609351217031206L ^ var1)] = a<"z">(28463, 4505113511662718642L ^ var1);
      var10004[a<"z">(21989, 662674804679324787L ^ var1)] = a<"z">(11455, 540053687430958391L ^ var1);
      var10004[a<"z">(18040, 5070649241195882468L ^ var1)] = a<"z">(4674, 3473445149971117020L ^ var1);
      var10004[a<"z">(22169, 4341385057575876366L ^ var1)] = a<"z">(17811, 7418412455610459157L ^ var1);
      this.l = b<"ª">(
         b<"ª">(
            b<"ª">(
               b<"ª">(b<"ª">(new bJ(this, b<"ý">(var10004, -6944925392322664413L, var1)), 10.0, -6945485212085938562L, var1), 0.0, -6946608939931307163L, var1),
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
