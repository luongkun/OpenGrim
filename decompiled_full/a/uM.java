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

public class uM extends xC {
   private final bZ o;
   private final ri s;
   private final ri b;
   private final ri U;
   private final ri q;
   private final ri N;
   private final ri R;
   private final AQ z;
   private final bu w;
   private final rR X;
   private final rR n;
   private final rR d;
   private final bu f;
   private final rR D;
   private final rR r;
   private final rR M;
   private final rR l;
   private final rR k;
   private final bu E;
   private final rR u;
   private final rR G;
   private static long a;
   private static long[] c;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] j;
   private static String[] p;

   public uM() {
      long var1 = a ^ 73624492267165L;
      super(eu.B(a<"i">(7918, 7066061311737088814L ^ var1), false, zO.P));
      this.o = new bZ(
         this,
         b<"â">(
            new int[]{
               a<"i">(3682, 2504995366640278430L ^ var1),
               a<"i">(6044, 3932131211441652331L ^ var1),
               a<"i">(23415, 880128662292106883L ^ var1),
               a<"i">(22176, 8788431264939148118L ^ var1)
            },
            3530177165472477360L,
            var1
         )
      );
      this.s = new ri(
         this.o,
         b<"â">(
            new int[]{
               a<"i">(15781, 3044489848043169876L ^ var1),
               a<"i">(30789, 7286829408526773672L ^ var1),
               a<"i">(7323, 8646428821241350487L ^ var1),
               a<"i">(27308, 4953600825495175021L ^ var1)
            },
            3530177165472477360L,
            var1
         )
      );
      bZ var10003 = this.o;
      int[] var10004 = new int[a<"i">(422, 4616515301856531532L ^ var1)];
      var10004[0] = a<"i">(3682, 2504995366640278430L ^ var1);
      var10004[1] = a<"i">(18176, 5511426487341519568L ^ var1);
      var10004[2] = a<"i">(31638, 7221762730941722176L ^ var1);
      var10004[3] = a<"i">(30789, 7286829408526773672L ^ var1);
      var10004[4] = a<"i">(7323, 8646428821241350487L ^ var1);
      var10004[5] = a<"i">(28929, 2687956316970067157L ^ var1);
      this.b = new ri(var10003, b<"â">(var10004, 3530177165472477360L, var1));
      var10003 = this.o;
      var10004 = new int[a<"i">(5033, 2212771427920234068L ^ var1)];
      var10004[0] = a<"i">(3682, 2504995366640278430L ^ var1);
      var10004[1] = a<"i">(18176, 5511426487341519568L ^ var1);
      var10004[2] = a<"i">(31638, 7221762730941722176L ^ var1);
      var10004[3] = a<"i">(30789, 7286829408526773672L ^ var1);
      var10004[4] = a<"i">(7323, 8646428821241350487L ^ var1);
      var10004[5] = a<"i">(28929, 2687956316970067157L ^ var1);
      var10004[a<"i">(422, 4616515301856531532L ^ var1)] = a<"i">(31255, 8747650304202616785L ^ var1);
      var10004[a<"i">(30004, 2884769442750177534L ^ var1)] = a<"i">(20516, 1030582623947163092L ^ var1);
      this.U = new ri(var10003, b<"â">(var10004, 3530177165472477360L, var1));
      var10003 = this.o;
      var10004 = new int[a<"i">(5033, 2212771427920234068L ^ var1)];
      var10004[0] = a<"i">(3682, 2504995366640278430L ^ var1);
      var10004[1] = a<"i">(18176, 5511426487341519568L ^ var1);
      var10004[2] = a<"i">(31638, 7221762730941722176L ^ var1);
      var10004[3] = a<"i">(30789, 7286829408526773672L ^ var1);
      var10004[4] = a<"i">(7323, 8646428821241350487L ^ var1);
      var10004[5] = a<"i">(28929, 2687956316970067157L ^ var1);
      var10004[a<"i">(422, 4616515301856531532L ^ var1)] = a<"i">(31255, 8747650304202616785L ^ var1);
      var10004[a<"i">(30004, 2884769442750177534L ^ var1)] = a<"i">(12895, 8114458486179620739L ^ var1);
      this.q = new ri(var10003, b<"â">(var10004, 3530177165472477360L, var1));
      this.N = new ri(
         this.o,
         b<"â">(
            new int[]{a<"i">(17286, 5153478664742180441L ^ var1), a<"i">(1170, 7607638956185342324L ^ var1), a<"i">(32093, 8680910175196719295L ^ var1)},
            3530177165472477360L,
            var1
         )
      );
      var10003 = this.o;
      var10004 = new int[a<"i">(30004, 2884769442750177534L ^ var1)];
      var10004[0] = a<"i">(15781, 3044489848043169876L ^ var1);
      var10004[1] = a<"i">(30789, 7286829408526773672L ^ var1);
      var10004[2] = a<"i">(7323, 8646428821241350487L ^ var1);
      var10004[3] = a<"i">(27308, 4953600825495175021L ^ var1);
      var10004[4] = a<"i">(31255, 8747650304202616785L ^ var1);
      var10004[5] = a<"i">(14319, 1403567804714017319L ^ var1);
      var10004[a<"i">(422, 4616515301856531532L ^ var1)] = a<"i">(12895, 8114458486179620739L ^ var1);
      this.R = b<"Ð">(new ri(var10003, b<"â">(var10004, 3530177165472477360L, var1)), 3522510389944395429L, var1);
      var10004 = new int[a<"i">(22010, 6257119805412540471L ^ var1)];
      var10004[0] = a<"i">(3682, 2504995366640278430L ^ var1);
      var10004[1] = a<"i">(18176, 5511426487341519568L ^ var1);
      var10004[2] = a<"i">(7323, 8646428821241350487L ^ var1);
      var10004[3] = a<"i">(21453, 6325819357817800247L ^ var1);
      var10004[4] = a<"i">(31255, 8747650304202616785L ^ var1);
      var10004[5] = a<"i">(22260, 6636271602943886111L ^ var1);
      var10004[a<"i">(422, 4616515301856531532L ^ var1)] = a<"i">(18176, 5511426487341519568L ^ var1);
      var10004[a<"i">(30004, 2884769442750177534L ^ var1)] = a<"i">(21453, 6325819357817800247L ^ var1);
      var10004[a<"i">(5033, 2212771427920234068L ^ var1)] = a<"i">(23415, 880128662292106883L ^ var1);
      this.z = (AQ)b<"Ð">(new AQ(this, b<"â">(var10004, 3530177165472477360L, var1)), true, 3523235912061139987L, var1);
      var10004 = new int[a<"i">(4087, 3016020946317466144L ^ var1)];
      var10004[0] = a<"i">(1651, 4020045011562779569L ^ var1);
      var10004[1] = a<"i">(31638, 7221762730941722176L ^ var1);
      var10004[2] = a<"i">(22176, 8788431264939148118L ^ var1);
      var10004[3] = a<"i">(27308, 4953600825495175021L ^ var1);
      var10004[4] = a<"i">(31255, 8747650304202616785L ^ var1);
      var10004[5] = a<"i">(14731, 7575740783897013334L ^ var1);
      var10004[a<"i">(422, 4616515301856531532L ^ var1)] = a<"i">(6911, 607464372701089578L ^ var1);
      var10004[a<"i">(30004, 2884769442750177534L ^ var1)] = a<"i">(31638, 7221762730941722176L ^ var1);
      var10004[a<"i">(5033, 2212771427920234068L ^ var1)] = a<"i">(7323, 8646428821241350487L ^ var1);
      var10004[a<"i">(22010, 6257119805412540471L ^ var1)] = a<"i">(6044, 3932131211441652331L ^ var1);
      var10004[a<"i">(108, 829016597081773451L ^ var1)] = a<"i">(21453, 6325819357817800247L ^ var1);
      var10004[a<"i">(21925, 7825304737851572343L ^ var1)] = a<"i">(32519, 4441140641524099814L ^ var1);
      this.w = new bu(this, b<"â">(var10004, 3530177165472477360L, var1));
      this.X = b<"Ð">(
         new rR(
            this.w,
            b<"â">(
               new int[]{
                  a<"i">(31745, 6201790201502738895L ^ var1),
                  a<"i">(6044, 3932131211441652331L ^ var1),
                  a<"i">(6044, 3932131211441652331L ^ var1),
                  a<"i">(23415, 880128662292106883L ^ var1)
               },
               3530177165472477360L,
               var1
            )
         ),
         3521927769815644285L,
         var1
      );
      bu var6 = this.w;
      var10004 = new int[a<"i">(422, 4616515301856531532L ^ var1)];
      var10004[0] = a<"i">(25958, 8959085661055955128L ^ var1);
      var10004[1] = a<"i">(30831, 3792724837610106272L ^ var1);
      var10004[2] = a<"i">(7323, 8646428821241350487L ^ var1);
      var10004[3] = a<"i">(22176, 8788431264939148118L ^ var1);
      var10004[4] = a<"i">(24951, 1477127415893537970L ^ var1);
      var10004[5] = a<"i">(23415, 880128662292106883L ^ var1);
      this.n = b<"Ð">(new rR(var6, b<"â">(var10004, 3530177165472477360L, var1)), 3521927769815644285L, var1);
      bu var7 = this.w;
      var10004 = new int[a<"i">(21925, 7825304737851572343L ^ var1)];
      var10004[0] = a<"i">(1170, 7607638956185342324L ^ var1);
      var10004[1] = a<"i">(30831, 3792724837610106272L ^ var1);
      var10004[2] = a<"i">(18176, 5511426487341519568L ^ var1);
      var10004[3] = a<"i">(30789, 7286829408526773672L ^ var1);
      var10004[4] = a<"i">(8199, 1959520784872666610L ^ var1);
      var10004[5] = a<"i">(22176, 8788431264939148118L ^ var1);
      var10004[a<"i">(422, 4616515301856531532L ^ var1)] = a<"i">(18176, 5511426487341519568L ^ var1);
      var10004[a<"i">(30004, 2884769442750177534L ^ var1)] = a<"i">(29500, 6864433165564159685L ^ var1);
      var10004[a<"i">(5033, 2212771427920234068L ^ var1)] = a<"i">(24951, 1477127415893537970L ^ var1);
      var10004[a<"i">(22010, 6257119805412540471L ^ var1)] = a<"i">(22176, 8788431264939148118L ^ var1);
      var10004[a<"i">(108, 829016597081773451L ^ var1)] = a<"i">(32519, 4441140641524099814L ^ var1);
      this.d = b<"Ð">(new rR(var7, b<"â">(var10004, 3530177165472477360L, var1)), 3521927769815644285L, var1);
      var10004 = new int[a<"i">(6380, 8081483384126950709L ^ var1)];
      var10004[0] = a<"i">(29201, 2396345306152282097L ^ var1);
      var10004[1] = a<"i">(24951, 1477127415893537970L ^ var1);
      var10004[2] = a<"i">(6044, 3932131211441652331L ^ var1);
      var10004[3] = a<"i">(2322, 6083002106474847486L ^ var1);
      var10004[4] = a<"i">(15224, 6170037560065289866L ^ var1);
      var10004[5] = a<"i">(31255, 8747650304202616785L ^ var1);
      var10004[a<"i">(422, 4616515301856531532L ^ var1)] = a<"i">(14731, 7575740783897013334L ^ var1);
      var10004[a<"i">(30004, 2884769442750177534L ^ var1)] = a<"i">(6911, 607464372701089578L ^ var1);
      var10004[a<"i">(5033, 2212771427920234068L ^ var1)] = a<"i">(31638, 7221762730941722176L ^ var1);
      var10004[a<"i">(22010, 6257119805412540471L ^ var1)] = a<"i">(7323, 8646428821241350487L ^ var1);
      var10004[a<"i">(108, 829016597081773451L ^ var1)] = a<"i">(6044, 3932131211441652331L ^ var1);
      var10004[a<"i">(21925, 7825304737851572343L ^ var1)] = a<"i">(21453, 6325819357817800247L ^ var1);
      var10004[a<"i">(4087, 3016020946317466144L ^ var1)] = a<"i">(32519, 4441140641524099814L ^ var1);
      this.f = new bu(this, b<"â">(var10004, 3530177165472477360L, var1));
      this.D = new rR(
         this.f,
         b<"â">(
            new int[]{
               a<"i">(22260, 6636271602943886111L ^ var1),
               a<"i">(6044, 3932131211441652331L ^ var1),
               a<"i">(21453, 6325819357817800247L ^ var1),
               a<"i">(22176, 8788431264939148118L ^ var1),
               a<"i">(6336, 3661368557619432730L ^ var1)
            },
            3530177165472477360L,
            var1
         )
      );
      this.r = new rR(
         this.f,
         b<"â">(
            new int[]{a<"i">(1651, 4020045011562779569L ^ var1), a<"i">(2322, 6083002106474847486L ^ var1), a<"i">(22176, 8788431264939148118L ^ var1)},
            3530177165472477360L,
            var1
         )
      );
      this.M = new rR(
         this.f,
         b<"â">(
            new int[]{
               a<"i">(25958, 8959085661055955128L ^ var1),
               a<"i">(24951, 1477127415893537970L ^ var1),
               a<"i">(7323, 8646428821241350487L ^ var1),
               a<"i">(27308, 4953600825495175021L ^ var1),
               a<"i">(22176, 8788431264939148118L ^ var1)
            },
            3530177165472477360L,
            var1
         )
      );
      bu var8 = this.f;
      var10004 = new int[a<"i">(22010, 6257119805412540471L ^ var1)];
      var10004[0] = a<"i">(25958, 8959085661055955128L ^ var1);
      var10004[1] = a<"i">(6044, 3932131211441652331L ^ var1);
      var10004[2] = a<"i">(7630, 4895449802874374149L ^ var1);
      var10004[3] = a<"i">(24951, 1477127415893537970L ^ var1);
      var10004[4] = a<"i">(31255, 8747650304202616785L ^ var1);
      var10004[5] = a<"i">(25958, 8959085661055955128L ^ var1);
      var10004[a<"i">(422, 4616515301856531532L ^ var1)] = a<"i">(18176, 5511426487341519568L ^ var1);
      var10004[a<"i">(30004, 2884769442750177534L ^ var1)] = a<"i">(21453, 6325819357817800247L ^ var1);
      var10004[a<"i">(5033, 2212771427920234068L ^ var1)] = a<"i">(23415, 880128662292106883L ^ var1);
      this.l = new rR(var8, b<"â">(var10004, 3530177165472477360L, var1));
      bu var9 = this.f;
      var10004 = new int[a<"i">(108, 829016597081773451L ^ var1)];
      var10004[0] = a<"i">(29201, 2396345306152282097L ^ var1);
      var10004[1] = a<"i">(22176, 8788431264939148118L ^ var1);
      var10004[2] = a<"i">(30789, 7286829408526773672L ^ var1);
      var10004[3] = a<"i">(30789, 7286829408526773672L ^ var1);
      var10004[4] = a<"i">(6336, 3661368557619432730L ^ var1);
      var10004[5] = a<"i">(31255, 8747650304202616785L ^ var1);
      var10004[a<"i">(422, 4616515301856531532L ^ var1)] = a<"i">(29201, 2396345306152282097L ^ var1);
      var10004[a<"i">(30004, 2884769442750177534L ^ var1)] = a<"i">(7630, 4895449802874374149L ^ var1);
      var10004[a<"i">(5033, 2212771427920234068L ^ var1)] = a<"i">(32519, 4441140641524099814L ^ var1);
      var10004[a<"i">(22010, 6257119805412540471L ^ var1)] = a<"i">(30831, 3792724837610106272L ^ var1);
      this.k = new rR(var9, b<"â">(var10004, 3530177165472477360L, var1));
      var10004 = new int[a<"i">(7173, 947978679383935425L ^ var1)];
      var10004[0] = a<"i">(3682, 2504995366640278430L ^ var1);
      var10004[1] = a<"i">(6044, 3932131211441652331L ^ var1);
      var10004[2] = a<"i">(27076, 7670775109367577628L ^ var1);
      var10004[3] = a<"i">(22176, 8788431264939148118L ^ var1);
      var10004[4] = a<"i">(27308, 4953600825495175021L ^ var1);
      var10004[5] = a<"i">(22176, 8788431264939148118L ^ var1);
      var10004[a<"i">(422, 4616515301856531532L ^ var1)] = a<"i">(21453, 6325819357817800247L ^ var1);
      var10004[a<"i">(30004, 2884769442750177534L ^ var1)] = a<"i">(31638, 7221762730941722176L ^ var1);
      var10004[a<"i">(5033, 2212771427920234068L ^ var1)] = a<"i">(31255, 8747650304202616785L ^ var1);
      var10004[a<"i">(22010, 6257119805412540471L ^ var1)] = a<"i">(14731, 7575740783897013334L ^ var1);
      var10004[a<"i">(108, 829016597081773451L ^ var1)] = a<"i">(6911, 607464372701089578L ^ var1);
      var10004[a<"i">(21925, 7825304737851572343L ^ var1)] = a<"i">(31638, 7221762730941722176L ^ var1);
      var10004[a<"i">(4087, 3016020946317466144L ^ var1)] = a<"i">(7323, 8646428821241350487L ^ var1);
      var10004[a<"i">(6380, 8081483384126950709L ^ var1)] = a<"i">(6044, 3932131211441652331L ^ var1);
      var10004[a<"i">(15717, 6411105458342881414L ^ var1)] = a<"i">(21453, 6325819357817800247L ^ var1);
      var10004[a<"i">(19555, 5130689410694846898L ^ var1)] = a<"i">(32519, 4441140641524099814L ^ var1);
      this.E = new bu(this, b<"â">(var10004, 3530177165472477360L, var1));
      this.u = new rR(
         this.E,
         b<"â">(
            new int[]{
               a<"i">(25958, 8959085661055955128L ^ var1),
               a<"i">(21453, 6325819357817800247L ^ var1),
               a<"i">(22176, 8788431264939148118L ^ var1),
               a<"i">(18176, 5511426487341519568L ^ var1),
               a<"i">(15224, 6170037560065289866L ^ var1)
            },
            3530177165472477360L,
            var1
         )
      );
      this.G = new rR(
         this.E,
         b<"â">(
            new int[]{
               a<"i">(1170, 7607638956185342324L ^ var1),
               a<"i">(30789, 7286829408526773672L ^ var1),
               a<"i">(18176, 5511426487341519568L ^ var1),
               a<"i">(15880, 443911809290857446L ^ var1),
               a<"i">(24951, 1477127415893537970L ^ var1)
            },
            3530177165472477360L,
            var1
         )
      );
   }

   @EventHandler
   public native void E(YE var1);

   @EventHandler
   public native void T(Yh var1);

   public native boolean S();

   @Generated
   public native bZ e();

   @Generated
   public native ri Y();

   @Generated
   public native ri f();

   @Generated
   public native ri o();

   @Generated
   public native ri u();

   @Generated
   public native ri P();

   @Generated
   public native ri q();

   @Generated
   public native AQ N();

   @Generated
   public native bu y();

   @Generated
   public native rR U();

   @Generated
   public native rR q();

   @Generated
   public native rR d();

   @Generated
   public native bu X();

   @Generated
   public native rR R();

   @Generated
   public native rR G();

   @Generated
   public native rR r();

   @Generated
   public native rR w();

   @Generated
   public native rR s();

   @Generated
   public native bu v();

   @Generated
   public native rR D();

   @Generated
   public native rR L();

   static {
      Loader.initClass(uM.class);
      _c7f276b80253c8aac1c57f6dba3c09bd();
   }

   private static native Pl a(Pl var0);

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

   private static native void _c7f276b80253c8aac1c57f6dba3c09bd();
}
