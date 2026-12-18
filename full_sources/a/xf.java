package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class xf extends xC {
   private static HK[] N;
   private final bu g;
   private final rR R;
   private final rR X;
   private final bZ Z;
   private final bN l;
   private final bN z;
   private final AQ k;
   private final AQ O;
   private final AQ w;
   private final AQ S;
   private final AQ D;
   private final bu G;
   private final rR o;
   private final rR U;
   private final Sz V;
   private final Sz h;
   private final Random s;
   private int J;
   private double M;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] j;
   private static String[] n;

   public xf() {
      long var1 = a ^ 113168219745698L;
      super(eu.B(161, false, zO.c));
      this.g = b<"t">(new bu(this, "Mouse Buttons"), 1, 5229441868154839168L, var1);
      bu var10003 = this.g;
      this.R = b<"t">(new rR(var10003, "Left Click"), 5230208210551436666L, var1);
      var10003 = this.g;
      this.X = b<"t">(new rR(var10003, "Right Click"), 5230208210551436666L, var1);
      this.Z = new bZ(this, "Click Pattern");
      this.l = b<"t">(
         b<"t">(
            b<"t">(
               b<"t">(b<"t">(new bN(this, "Left CPS"), 1.0, 5229624415177702837L, var1), 1.0, 5230049541277232011L, var1),
               20.0,
               5229457339101999666L,
               var1
            ),
            12.0,
            5228931390748091908L,
            var1
         ),
         b,
         5228031035703541940L,
         var1
      );
      this.z = b<"t">(
         b<"t">(
            b<"t">(
               b<"t">(b<"t">(new bN(this, "Right CPS"), 1.0, 5229624415177702837L, var1), 1.0, 5230049541277232011L, var1),
               20.0,
               5229457339101999666L,
               var1
            ),
            12.0,
            5228931390748091908L,
            var1
         ),
         b,
         5228031035703541940L,
         var1
      );
      int var10000 = b<"æ">(5229199587857138532L, var1);
      this.k = (AQ)b<"t">(new AQ(this, "Randomize"), true, 5228104062205677206L, var1);
      this.O = (AQ)b<"t">(new AQ(this, "Simulate Exhaust"), false, 5228104062205677206L, var1);
      this.w = (AQ)b<"t">(new AQ(this, "Allow Breaking Blocks"), true, 5228104062205677206L, var1);
      this.S = (AQ)b<"t">(new AQ(this, "Inventory"), false, 5228104062205677206L, var1);
      this.D = (AQ)b<"t">(new AQ(this, "Randomize Speed"), true, 5228104062205677206L, var1);
      int var3 = var10000;
      this.G = new bu(this, "Conditions");
      var10003 = this.G;
      this.o = new rR(var10003, "Holding Weapon");
      var10003 = this.G;
      this.U = new rR(var10003, "Not Using Item");
      this.V = new Sz(this, HK.Q, 12.0, 12.0, false);
      this.h = new Sz(this, HK.Q, 12.0, 12.0, false);
      this.s = new Random();
      this.M = 1.0;
      HK[] var4 = N;
      int var5 = var4.length;
      int var6 = 0;

      while (true) {
         if (var6 < var5) {
            HK var7 = var4[var6];

            try {
               new ri(this.Z, b<"æ">(var7.V(), 5229139042271709267L, var1));
               if (var3 != 0) {
                  break;
               }

               var6++;
               if (var3 == 0) {
                  continue;
               }
            } catch (Pl var8) {
               throw b<"æ">(var8, 5228267335124636274L, var1);
            }
         }

         b<"t">(this.D, this.S::f, 5229350356138654814L, var1);
         b<"t">(this.l, this.R::P, 5227591379434708526L, var1);
         b<"t">(this.z, this.X::P, 5227591379434708526L, var1);
         break;
      }
   }

   @Override
   public native void W();

   @EventHandler
   public native void i(Y5 var1);

   private native void Z(Object[] var1);

   private native void G(Object[] var1);

   private native void r(Object[] var1);

   private native void g(Object[] var1);

   private native void L(Object[] var1);

   private native int J(Object[] var1);

   private native HK m(Object[] var1);

   private native boolean o(Object[] var1);

   private native boolean Q(Object[] var1);

   private native void W(Object[] var1);

   private native boolean T(Object[] var1);

   static {
      Loader.initClass(xf.class);
      _11264cb86f35dba7b200a03e9297d036();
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

   private static native void _11264cb86f35dba7b200a03e9297d036();
}
