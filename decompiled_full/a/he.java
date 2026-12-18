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

public class he extends h5 {
   private final bA Mf;
   private final AQ MR;
   private final bZ MU;
   private final ri Mj;
   private final ri MK;
   private static long db;
   private static long[] pb;
   private static ConcurrentMap qb;
   private static Map rb;
   private static Object[] Ab;
   private static String[] Bb;

   public he() {
      long var1 = db ^ 68025756623107L;
      super(eu.B(d<"e">(26595, 1358688793177770651L ^ var1), false, zO.c), false);
      int[] var10004 = new int[d<"e">(21396, 7724192410520813308L ^ var1)];
      var10004[0] = d<"e">(16892, 7777330944634285211L ^ var1);
      var10004[1] = d<"e">(9821, 2454826446435158836L ^ var1);
      var10004[2] = d<"e">(22898, 5061443227310486551L ^ var1);
      var10004[3] = d<"e">(6860, 4035765912193480599L ^ var1);
      var10004[4] = d<"e">(15520, 4892792101914513910L ^ var1);
      var10004[5] = d<"e">(25132, 8397083963420921723L ^ var1);
      var10004[d<"e">(9377, 7654433378432944576L ^ var1)] = d<"e">(691, 1127804019685109726L ^ var1);
      var10004[d<"e">(9494, 2231842873951291489L ^ var1)] = d<"e">(22898, 5061443227310486551L ^ var1);
      var10004[d<"e">(23072, 5897739028581971802L ^ var1)] = d<"e">(6860, 4035765912193480599L ^ var1);
      var10004[d<"e">(15527, 288661657779671545L ^ var1)] = d<"e">(15520, 4892792101914513910L ^ var1);
      this.Mf = i<"¥">(
         i<"¥">(
            i<"¥">(new bA(this, i<"d">(var10004, -4318142342005869647L, var1)), CFi.Z, -4318207874993477822L, var1),
            new jW[]{i<"d">(i<"ó">(-4317016270030231274L, var1), -4318846820343730303L, var1)},
            -4317845803893088756L,
            var1
         ),
         -4317581063824629409L,
         var1
      );
      var10004 = new int[d<"e">(2873, 6407627251345598047L ^ var1)];
      var10004[0] = d<"e">(12676, 5552090716396133596L ^ var1);
      var10004[1] = d<"e">(6860, 4035765912193480599L ^ var1);
      var10004[2] = d<"e">(22898, 5061443227310486551L ^ var1);
      var10004[3] = d<"e">(11711, 6732582013897998562L ^ var1);
      var10004[4] = d<"e">(22710, 2740830108978017750L ^ var1);
      var10004[5] = d<"e">(26378, 3972790412049894001L ^ var1);
      var10004[d<"e">(9377, 7654433378432944576L ^ var1)] = d<"e">(25132, 8397083963420921723L ^ var1);
      var10004[d<"e">(9494, 2231842873951291489L ^ var1)] = d<"e">(19010, 1610641286653077286L ^ var1);
      var10004[d<"e">(23072, 5897739028581971802L ^ var1)] = d<"e">(22710, 2740830108978017750L ^ var1);
      var10004[d<"e">(15527, 288661657779671545L ^ var1)] = d<"e">(21903, 6490514071866636528L ^ var1);
      var10004[d<"e">(21396, 7724192410520813308L ^ var1)] = d<"e">(31404, 3949709966730483672L ^ var1);
      var10004[d<"e">(2669, 8583482674395948860L ^ var1)] = d<"e">(21903, 6490514071866636528L ^ var1);
      var10004[d<"e">(21345, 8243151549494754818L ^ var1)] = d<"e">(26378, 3972790412049894001L ^ var1);
      var10004[d<"e">(10350, 8863973956927685918L ^ var1)] = d<"e">(6651, 1358285232330388633L ^ var1);
      var10004[d<"e">(24745, 534076701699591636L ^ var1)] = d<"e">(18472, 4606391391380104564L ^ var1);
      var10004[d<"e">(29687, 2781590614036405899L ^ var1)] = d<"e">(25132, 8397083963420921723L ^ var1);
      var10004[d<"e">(19125, 2919118885946517446L ^ var1)] = d<"e">(155, 1702805785011793346L ^ var1);
      var10004[d<"e">(5589, 7342603502871459973L ^ var1)] = d<"e">(18472, 4606391391380104564L ^ var1);
      var10004[d<"e">(8017, 4961832467262812730L ^ var1)] = d<"e">(9821, 2454826446435158836L ^ var1);
      var10004[d<"e">(17705, 781090547644065861L ^ var1)] = d<"e">(22898, 5061443227310486551L ^ var1);
      this.MR = new AQ(this, i<"d">(var10004, -4318142342005869647L, var1));
      var10004 = new int[d<"e">(10350, 8863973956927685918L ^ var1)];
      var10004[0] = d<"e">(16892, 7777330944634285211L ^ var1);
      var10004[1] = d<"e">(9821, 2454826446435158836L ^ var1);
      var10004[2] = d<"e">(22898, 5061443227310486551L ^ var1);
      var10004[3] = d<"e">(6860, 4035765912193480599L ^ var1);
      var10004[4] = d<"e">(15520, 4892792101914513910L ^ var1);
      var10004[5] = d<"e">(25132, 8397083963420921723L ^ var1);
      var10004[d<"e">(9377, 7654433378432944576L ^ var1)] = d<"e">(16892, 7777330944634285211L ^ var1);
      var10004[d<"e">(9494, 2231842873951291489L ^ var1)] = d<"e">(9821, 2454826446435158836L ^ var1);
      var10004[d<"e">(23072, 5897739028581971802L ^ var1)] = d<"e">(25132, 8397083963420921723L ^ var1);
      var10004[d<"e">(15527, 288661657779671545L ^ var1)] = d<"e">(13465, 673459912221727174L ^ var1);
      var10004[d<"e">(21396, 7724192410520813308L ^ var1)] = d<"e">(21903, 6490514071866636528L ^ var1);
      var10004[d<"e">(2669, 8583482674395948860L ^ var1)] = d<"e">(20903, 1692355853392903385L ^ var1);
      var10004[d<"e">(21345, 8243151549494754818L ^ var1)] = d<"e">(3995, 1752448634813227757L ^ var1);
      this.MU = new bZ(this, i<"d">(var10004, -4318142342005869647L, var1));
      bZ var10003 = this.MU;
      var10004 = new int[d<"e">(19125, 2919118885946517446L ^ var1)];
      var10004[0] = d<"e">(29444, 4366356450292391504L ^ var1);
      var10004[1] = d<"e">(18472, 4606391391380104564L ^ var1);
      var10004[2] = d<"e">(9821, 2454826446435158836L ^ var1);
      var10004[3] = d<"e">(24618, 7520894445396151664L ^ var1);
      var10004[4] = d<"e">(6860, 4035765912193480599L ^ var1);
      var10004[5] = d<"e">(24618, 7520894445396151664L ^ var1);
      var10004[d<"e">(9377, 7654433378432944576L ^ var1)] = d<"e">(22898, 5061443227310486551L ^ var1);
      var10004[d<"e">(9494, 2231842873951291489L ^ var1)] = d<"e">(25132, 8397083963420921723L ^ var1);
      var10004[d<"e">(23072, 5897739028581971802L ^ var1)] = d<"e">(16892, 7777330944634285211L ^ var1);
      var10004[d<"e">(15527, 288661657779671545L ^ var1)] = d<"e">(9821, 2454826446435158836L ^ var1);
      var10004[d<"e">(21396, 7724192410520813308L ^ var1)] = d<"e">(25132, 8397083963420921723L ^ var1);
      var10004[d<"e">(2669, 8583482674395948860L ^ var1)] = d<"e">(15067, 1431374852860549033L ^ var1);
      var10004[d<"e">(21345, 8243151549494754818L ^ var1)] = d<"e">(9821, 2454826446435158836L ^ var1);
      var10004[d<"e">(10350, 8863973956927685918L ^ var1)] = d<"e">(11711, 6732582013897998562L ^ var1);
      var10004[d<"e">(24745, 534076701699591636L ^ var1)] = d<"e">(24618, 7520894445396151664L ^ var1);
      var10004[d<"e">(29687, 2781590614036405899L ^ var1)] = d<"e">(6860, 4035765912193480599L ^ var1);
      this.Mj = new ri(var10003, i<"d">(var10004, -4318142342005869647L, var1));
      var10003 = this.MU;
      var10004 = new int[d<"e">(9377, 7654433378432944576L ^ var1)];
      var10004[0] = d<"e">(12676, 5552090716396133596L ^ var1);
      var10004[1] = d<"e">(6651, 1358285232330388633L ^ var1);
      var10004[2] = d<"e">(26378, 3972790412049894001L ^ var1);
      var10004[3] = d<"e">(18577, 6929442677225252350L ^ var1);
      var10004[4] = d<"e">(9821, 2454826446435158836L ^ var1);
      var10004[5] = d<"e">(15520, 4892792101914513910L ^ var1);
      this.MK = new ri(var10003, i<"d">(var10004, -4318142342005869647L, var1));
      i<"¥">(this.MR, this::C, -4316925402277694876L, var1);
   }

   @EventHandler
   public native void A(Y5 var1);

   private native void U(Object[] var1);

   private native boolean T(long var1);

   private native boolean i(Object[] var1);

   private native void O(Object[] var1);

   private native yW z(long var1);

   private native C0c t(Object[] var1);

   private native C0c C(Object[] var1);

   private native CNH Z(Object[] var1);

   static {
      Loader.initClass(he.class);
      _91c921e441d4f6f86e6f0a60a11f4b56();
   }

   private static native Pl c(Pl var0);

   private static native int d(int var0, long var1);

   private static native int c(int var0, long var1, int var3, int var4, long var5);

   private static native int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native int q(long var0, long var2);

   private static native void e();

   private static native Class r(long var0, long var2);

   private static native Field i(Class var0, String var1, Class var2);

   private static native Field j(Class var0, String var1, Class var2);

   private static native Field s(long var0, long var2);

   private static native Method i(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method j(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method t(long var0, long var2);

   private static native MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite i(Lookup var0, String var1, MethodType var2);

   private static native void _91c921e441d4f6f86e6f0a60a11f4b56();
}
