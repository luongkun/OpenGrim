package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class AT extends AI {
   private final bN a;
   private final bJ J;
   private final bN R;
   private final AQ t;
   private final bN U;
   private final AQ O;
   private final bu q;
   private final rR z;
   private final rR M;
   private final rR w;
   private final rR i;
   private final rR A;
   private final AG I;
   private final AQ o;
   private final AQ p;
   private static final long c = odd.TD(MethodHandles.lookup().lookupClass());
   private static final String d;
   private static final long[] e;
   private static final ConcurrentMap j;
   private static final Map k;
   private static final Object[] n = new Object[7];
   private static final String[] s = new String[7];

   public AT(xr var1) {
      long var2 = c ^ 92764971884505L;
      long var10001 = var2 ^ 128605759358476L;
      int var4 = (int)((var2 ^ 128605759358476L) >>> 48);
      int var5 = (int)((var2 ^ 128605759358476L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      super(
         var1,
         N9.N(
            new int[]{
               b<"f">(32715, 8986318494172553473L ^ var2),
               b<"f">(9439, 6365559819076598282L ^ var2),
               b<"f">(28404, 2896858647220498467L ^ var2),
               b<"f">(20483, 2780317082098044654L ^ var2),
               b<"f">(16716, 2334121205655379883L ^ var2)
            }
         )
      );
      int[] var10003 = new int[b<"f">(25079, 7643174258307710737L ^ var2)];
      var10003[0] = b<"f">(183, 3377276234859273837L ^ var2);
      var10003[1] = b<"f">(20483, 2780317082098044654L ^ var2);
      var10003[2] = b<"f">(31922, 6503769627799102057L ^ var2);
      var10003[3] = b<"f">(28420, 2084540131776737746L ^ var2);
      var10003[4] = b<"f">(29478, 4816663890014121448L ^ var2);
      var10003[5] = b<"f">(4965, 3970062256121269641L ^ var2);
      var10003[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(21233, 2412086166135868442L ^ var2);
      var10003[b<"f">(26140, 1747351809944598722L ^ var2)] = b<"f">(5064, 9033185401729764622L ^ var2);
      var10003[b<"f">(21063, 7462918987231530119L ^ var2)] = b<"f">(3651, 556615598270566536L ^ var2);
      var10003[b<"f">(3554, 4018744124111868705L ^ var2)] = b<"f">(9439, 6365559819076598282L ^ var2);
      var10003[b<"f">(23681, 7527646848348160619L ^ var2)] = b<"f">(31922, 6503769627799102057L ^ var2);
      var10003[b<"f">(24170, 1656245627573797026L ^ var2)] = b<"f">(13705, 4444132132525861728L ^ var2);
      this.a = new bN(N9.N(var10003)).N(1.0).j(1.0).B(16.0).F(4.0);
      var10003 = new int[b<"f">(24540, 659951717254824193L ^ var2)];
      var10003[0] = b<"f">(26674, 4970725076091025143L ^ var2);
      var10003[1] = b<"f">(24563, 1698000453395087676L ^ var2);
      var10003[2] = b<"f">(9439, 6365559819076598282L ^ var2);
      var10003[3] = b<"f">(28404, 2896858647220498467L ^ var2);
      var10003[4] = b<"f">(20483, 2780317082098044654L ^ var2);
      var10003[5] = b<"f">(16716, 2334121205655379883L ^ var2);
      this.J = new bJ(N9.N(var10003)).O(1.0).E(-64.0).S(319.0).h(-64.0, 100.0);
      var10003 = new int[b<"f">(3554, 4018744124111868705L ^ var2)];
      var10003[0] = b<"f">(10357, 3379542905803699879L ^ var2);
      var10003[1] = b<"f">(9439, 6365559819076598282L ^ var2);
      var10003[2] = b<"f">(28420, 2084540131776737746L ^ var2);
      var10003[3] = b<"f">(4965, 3970062256121269641L ^ var2);
      var10003[4] = b<"f">(32715, 8986318494172553473L ^ var2);
      var10003[5] = b<"f">(9439, 6365559819076598282L ^ var2);
      var10003[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(28404, 2896858647220498467L ^ var2);
      var10003[b<"f">(26140, 1747351809944598722L ^ var2)] = b<"f">(20483, 2780317082098044654L ^ var2);
      var10003[b<"f">(21063, 7462918987231530119L ^ var2)] = b<"f">(16716, 2334121205655379883L ^ var2);
      this.R = new bN(N9.N(var10003)).N(1.0).j(0.0).B(15.0).F(8.0);
      var10003 = new int[b<"f">(26332, 1963456358568310811L ^ var2)];
      var10003[0] = b<"f">(32461, 7170485215847981077L ^ var2);
      var10003[1] = b<"f">(9439, 6365559819076598282L ^ var2);
      var10003[2] = b<"f">(13705, 4444132132525861728L ^ var2);
      var10003[3] = b<"f">(16716, 2334121205655379883L ^ var2);
      var10003[4] = b<"f">(5064, 9033185401729764622L ^ var2);
      var10003[5] = b<"f">(28420, 2084540131776737746L ^ var2);
      var10003[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(481, 4067509523978280736L ^ var2);
      var10003[b<"f">(26140, 1747351809944598722L ^ var2)] = b<"f">(24563, 1698000453395087676L ^ var2);
      var10003[b<"f">(21063, 7462918987231530119L ^ var2)] = b<"f">(4965, 3970062256121269641L ^ var2);
      var10003[b<"f">(3554, 4018744124111868705L ^ var2)] = b<"f">(32715, 8986318494172553473L ^ var2);
      var10003[b<"f">(23681, 7527646848348160619L ^ var2)] = b<"f">(9439, 6365559819076598282L ^ var2);
      var10003[b<"f">(24170, 1656245627573797026L ^ var2)] = b<"f">(21095, 7289079663882276027L ^ var2);
      var10003[b<"f">(25079, 7643174258307710737L ^ var2)] = b<"f">(9439, 6365559819076598282L ^ var2);
      var10003[b<"f">(30667, 350724844864809236L ^ var2)] = b<"f">(16716, 2334121205655379883L ^ var2);
      this.t = new AQ(N9.N(var10003)).A(true);
      var10003 = new int[b<"f">(25079, 7643174258307710737L ^ var2)];
      var10003[0] = b<"f">(10357, 3379542905803699879L ^ var2);
      var10003[1] = b<"f">(5064, 9033185401729764622L ^ var2);
      var10003[2] = b<"f">(26577, 4108498472148285753L ^ var2);
      var10003[3] = b<"f">(4965, 3970062256121269641L ^ var2);
      var10003[4] = b<"f">(32461, 7170485215847981077L ^ var2);
      var10003[5] = b<"f">(9439, 6365559819076598282L ^ var2);
      var10003[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(13705, 4444132132525861728L ^ var2);
      var10003[b<"f">(26140, 1747351809944598722L ^ var2)] = b<"f">(16716, 2334121205655379883L ^ var2);
      var10003[b<"f">(21063, 7462918987231530119L ^ var2)] = b<"f">(5064, 9033185401729764622L ^ var2);
      var10003[b<"f">(3554, 4018744124111868705L ^ var2)] = b<"f">(28420, 2084540131776737746L ^ var2);
      var10003[b<"f">(23681, 7527646848348160619L ^ var2)] = b<"f">(481, 4067509523978280736L ^ var2);
      var10003[b<"f">(24170, 1656245627573797026L ^ var2)] = b<"f">(24563, 1698000453395087676L ^ var2);
      this.U = new bN(N9.N(var10003)).N(8.0).j(16.0).B(512.0).F(128.0).P(d).P(this.t::f);
      var10003 = new int[b<"f">(25079, 7643174258307710737L ^ var2)];
      var10003[0] = b<"f">(1920, 4926635568084080972L ^ var2);
      var10003[1] = b<"f">(28420, 2084540131776737746L ^ var2);
      var10003[2] = b<"f">(30263, 1832091753801132275L ^ var2);
      var10003[3] = b<"f">(8437, 2350290097321082405L ^ var2);
      var10003[4] = b<"f">(4965, 3970062256121269641L ^ var2);
      var10003[5] = b<"f">(8317, 4685007466945838766L ^ var2);
      var10003[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(21284, 6038008631041396170L ^ var2);
      var10003[b<"f">(26140, 1747351809944598722L ^ var2)] = b<"f">(31922, 6503769627799102057L ^ var2);
      var10003[b<"f">(21063, 7462918987231530119L ^ var2)] = b<"f">(23327, 2028609618983585264L ^ var2);
      var10003[b<"f">(3554, 4018744124111868705L ^ var2)] = b<"f">(481, 4067509523978280736L ^ var2);
      var10003[b<"f">(23681, 7527646848348160619L ^ var2)] = b<"f">(24563, 1698000453395087676L ^ var2);
      var10003[b<"f">(24170, 1656245627573797026L ^ var2)] = b<"f">(13705, 4444132132525861728L ^ var2);
      this.O = new AQ(N9.N(var10003)).A(true);
      var10003 = new int[b<"f">(26140, 1747351809944598722L ^ var2)];
      var10003[0] = b<"f">(8317, 4685007466945838766L ^ var2);
      var10003[1] = b<"f">(21284, 6038008631041396170L ^ var2);
      var10003[2] = b<"f">(31922, 6503769627799102057L ^ var2);
      var10003[3] = b<"f">(23327, 2028609618983585264L ^ var2);
      var10003[4] = b<"f">(481, 4067509523978280736L ^ var2);
      var10003[5] = b<"f">(24563, 1698000453395087676L ^ var2);
      var10003[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(13705, 4444132132525861728L ^ var2);
      this.q = new bu(N9.N(var10003));
      bu var14 = this.q;
      int[] var10004 = new int[b<"f">(26140, 1747351809944598722L ^ var2)];
      var10004[0] = b<"f">(8303, 6173021931972099766L ^ var2);
      var10004[1] = b<"f">(5064, 9033185401729764622L ^ var2);
      var10004[2] = b<"f">(16716, 2334121205655379883L ^ var2);
      var10004[3] = b<"f">(31922, 6503769627799102057L ^ var2);
      var10004[4] = b<"f">(23327, 2028609618983585264L ^ var2);
      var10004[5] = b<"f">(5064, 9033185401729764622L ^ var2);
      var10004[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(30263, 1832091753801132275L ^ var2);
      this.z = new rR(var14, N9.N(var10004)).O();
      bu var15 = this.q;
      var10004 = new int[b<"f">(26140, 1747351809944598722L ^ var2)];
      var10004[0] = b<"f">(27411, 8293157712515151298L ^ var2);
      var10004[1] = b<"f">(21284, 6038008631041396170L ^ var2);
      var10004[2] = b<"f">(23327, 2028609618983585264L ^ var2);
      var10004[3] = b<"f">(481, 4067509523978280736L ^ var2);
      var10004[4] = b<"f">(20483, 2780317082098044654L ^ var2);
      var10004[5] = b<"f">(24563, 1698000453395087676L ^ var2);
      var10004[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(13705, 4444132132525861728L ^ var2);
      this.M = new rR(var15, N9.N(var10004)).O();
      bu var16 = this.q;
      var10004 = new int[b<"f">(3554, 4018744124111868705L ^ var2)];
      var10004[0] = b<"f">(12839, 7374115619047402734L ^ var2);
      var10004[1] = b<"f">(30263, 1832091753801132275L ^ var2);
      var10004[2] = b<"f">(21284, 6038008631041396170L ^ var2);
      var10004[3] = b<"f">(3752, 6296913031401820266L ^ var2);
      var10004[4] = b<"f">(13705, 4444132132525861728L ^ var2);
      var10004[5] = b<"f">(16716, 2334121205655379883L ^ var2);
      var10004[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(21284, 6038008631041396170L ^ var2);
      var10004[b<"f">(26140, 1747351809944598722L ^ var2)] = b<"f">(28420, 2084540131776737746L ^ var2);
      var10004[b<"f">(21063, 7462918987231530119L ^ var2)] = b<"f">(24563, 1698000453395087676L ^ var2);
      this.w = new rR(var16, N9.N(var10004)).O();
      bu var17 = this.q;
      var10004 = new int[b<"f">(21063, 7462918987231530119L ^ var2)];
      var10004[0] = b<"f">(21233, 2412086166135868442L ^ var2);
      var10004[1] = b<"f">(24563, 1698000453395087676L ^ var2);
      var10004[2] = b<"f">(3651, 556615598270566536L ^ var2);
      var10004[3] = b<"f">(13705, 4444132132525861728L ^ var2);
      var10004[4] = b<"f">(16716, 2334121205655379883L ^ var2);
      var10004[5] = b<"f">(21284, 6038008631041396170L ^ var2);
      var10004[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(28420, 2084540131776737746L ^ var2);
      var10004[b<"f">(26140, 1747351809944598722L ^ var2)] = b<"f">(24563, 1698000453395087676L ^ var2);
      this.i = new rR(var17, N9.N(var10004)).O();
      bu var18 = this.q;
      var10004 = new int[b<"f">(26140, 1747351809944598722L ^ var2)];
      var10004[0] = b<"f">(23935, 8100914301695755186L ^ var2);
      var10004[1] = b<"f">(24563, 1698000453395087676L ^ var2);
      var10004[2] = b<"f">(5064, 9033185401729764622L ^ var2);
      var10004[3] = b<"f">(481, 4067509523978280736L ^ var2);
      var10004[4] = b<"f">(21284, 6038008631041396170L ^ var2);
      var10004[5] = b<"f">(28420, 2084540131776737746L ^ var2);
      var10004[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(13705, 4444132132525861728L ^ var2);
      this.A = new rR(var18, N9.N(var10004)).O();
      var10003 = new int[b<"f">(26332, 1963456358568310811L ^ var2)];
      var10003[0] = b<"f">(27411, 8293157712515151298L ^ var2);
      var10003[1] = b<"f">(20483, 2780317082098044654L ^ var2);
      var10003[2] = b<"f">(24563, 1698000453395087676L ^ var2);
      var10003[3] = b<"f">(23327, 2028609618983585264L ^ var2);
      var10003[4] = b<"f">(21095, 7289079663882276027L ^ var2);
      var10003[5] = b<"f">(5064, 9033185401729764622L ^ var2);
      var10003[b<"f">(24540, 659951717254824193L ^ var2)] = b<"f">(30263, 1832091753801132275L ^ var2);
      var10003[b<"f">(26140, 1747351809944598722L ^ var2)] = b<"f">(4965, 3970062256121269641L ^ var2);
      var10003[b<"f">(21063, 7462918987231530119L ^ var2)] = b<"f">(183, 3377276234859273837L ^ var2);
      var10003[b<"f">(3554, 4018744124111868705L ^ var2)] = b<"f">(21284, 6038008631041396170L ^ var2);
      var10003[b<"f">(23681, 7527646848348160619L ^ var2)] = b<"f">(30263, 1832091753801132275L ^ var2);
      var10003[b<"f">(24170, 1656245627573797026L ^ var2)] = b<"f">(21284, 6038008631041396170L ^ var2);
      var10003[b<"f">(25079, 7643174258307710737L ^ var2)] = b<"f">(23327, 2028609618983585264L ^ var2);
      var10003[b<"f">(30667, 350724844864809236L ^ var2)] = b<"f">(13705, 4444132132525861728L ^ var2);
      this.o = new AQ(N9.N(var10003)).A(false);
      this.I = new AG(
            N9.N(
               new int[]{
                  b<"f">(183, 3377276234859273837L ^ var2),
                  b<"f">(21284, 6038008631041396170L ^ var2),
                  b<"f">(30263, 1832091753801132275L ^ var2),
                  b<"f">(21284, 6038008631041396170L ^ var2),
                  b<"f">(23327, 2028609618983585264L ^ var2)
               }
            )
         )
         .<AG>w(od.g(255.0F, 200.0F, 64.0F))
         .<AG>F(false)
         .P(() -> {
            long var4x = ((long)var1x << 48 | (long)var5 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ c;
            AY[] var6x = c<"ò">(1861224772742803779L, var4x);

            try {
               boolean var10000 = this.o.f();
               if (var6x != null) {
                  return var10000;
               }

               if (!var10000) {
                  return true;
               }
            } catch (Pl var7x) {
               throw c<"ò">(var7x, 1861305511752443886L, var4x);
            }

            return false;
         });
      this.p = new AQ(
            N9.N(
               new int[]{
                  b<"f">(19886, 291430122484306810L ^ var2),
                  b<"f">(9439, 6365559819076598282L ^ var2),
                  b<"f">(30263, 1832091753801132275L ^ var2),
                  b<"f">(30263, 1832091753801132275L ^ var2)
               }
            )
         )
         .A(true);
      AY[] var7 = new AY[b<"f">(23681, 7527646848348160619L ^ var2)];
      var7[0] = this.a;
      var7[1] = this.J;
      var7[2] = this.R;
      var7[3] = this.t;
      var7[4] = this.U;
      var7[5] = this.O;
      var7[b<"f">(24540, 659951717254824193L ^ var2)] = this.q;
      var7[b<"f">(26140, 1747351809944598722L ^ var2)] = this.o;
      var7[b<"f">(21063, 7462918987231530119L ^ var2)] = this.I;
      var7[b<"f">(3554, 4018744124111868705L ^ var2)] = this.p;
      this.u(var7);
   }

   public Ac i(mz var1) {
      Ac var10000;
      Ac var10001;
      mz var10002;
      int var10003;
      int var10004;
      int var10005;
      double var10006;
      label16: {
         try {
            var10000 = new Ac;
            var10001 = var10000;
            var10002 = var1;
            var10003 = this.a.c();
            var10004 = (int)this.J.n();
            var10005 = (int)this.J.O();
            if (this.t.f()) {
               var10006 = this.U.f();
               break label16;
            }
         } catch (Pl var2) {
            throw a(var2);
         }

         var10006 = Double.POSITIVE_INFINITY;
      }

      var10001./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004, var10005, var10006);
      return var10000;
   }

   public fM h() {
      long var1 = c ^ 139924786119191L;
      long var3 = var1 ^ 36907871883885L;
      EnumSet var5 = EnumSet.noneOf(xl.class);
      E(new Object[]{var5, this.z, xl.Y, var3});
      E(new Object[]{var5, this.M, xl.S, var3});
      E(new Object[]{var5, this.w, xl.V, var3});
      E(new Object[]{var5, this.i, xl.G, var3});
      E(new Object[]{var5, this.A, xl.w, var3});
      return new fM(this.R.c(), this.O.f(), var5);
   }

   public boolean U() {
      return this.o.f();
   }

   public pD R(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AT.c J
      // 03: ldc2_w 124931922309804
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 73539986882487
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -1355223464371419738
      // 14: lload 2
      // 15: invokedynamic ò (JJ)[La/AY; bsm=a/AT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnonnull 67
      // 22: getfield a/AT.o La/AQ;
      // 25: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 28: checkcast java/lang/Boolean
      // 2b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2e: ifeq 66
      // 31: goto 3e
      // 34: ldc2_w -1355144911634509045
      // 37: lload 2
      // 38: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/AT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: iload 1
      // 3f: lload 4
      // 41: bipush 2
      // 42: anewarray 377
      // 45: dup_x2
      // 46: dup_x2
      // 47: pop
      // 48: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b: bipush 1
      // 4c: swap
      // 4d: aastore
      // 4e: dup_x1
      // 4f: swap
      // 50: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 53: bipush 0
      // 54: swap
      // 55: aastore
      // 56: invokestatic a/AT.C ([Ljava/lang/Object;)La/od;
      // 59: goto 6d
      // 5c: ldc2_w -1355144911634509045
      // 5f: lload 2
      // 60: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/AT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 0
      // 67: getfield a/AT.I La/AG;
      // 6a: invokevirtual a/AG.C ()La/pD;
      // 6d: areturn
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 46): 46 a/Pl
   }

   public boolean i() {
      return this.p.f();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   static od C(Object[] var0) {
      int var3 = (Integer)var0[0];
      long var1 = (Long)var0[1];
      var1 = c ^ var1;
      AY[] var4 = c<"ò">(-3667489454621776499L, var1);

      int var10000;
      label92: {
         label91: {
            try {
               var10000 = var3;
               if (var4 != null) {
                  break label92;
               }

               if (var3 > 5) {
                  break label91;
               }
            } catch (Pl var20) {
               throw c<"ò">(var20, -3667411876842441952L, var1);
            }

            double var11 = var3 / 5.0;
            double var5 = 0.2 * var11;
            double var7 = 0.4 * var11;
            double var9 = 0.4 + 0.6 * var11;
            if (var4 == null) {
               return new od(var5, var7, var9, 1.0);
            }
         }

         var10000 = var3;
      }

      AY[] var10001;
      label81: {
         label80: {
            label79: {
               try {
                  var10001 = var4;
                  if (3669153580038105859L <= var1) {
                     break label81;
                  }

                  if (var4 != null) {
                     break label80;
                  }

                  if (var10000 > b<"f">(3554, 4018729334848265855L ^ var1)) {
                     break label79;
                  }
               } catch (Pl var19) {
                  throw c<"ò">(var19, -3667411876842441952L, var1);
               }

               double var22 = (var3 - 5) / 4.0;
               double var28 = 0.2 + 0.8 * var22;
               double var31 = 0.4 + 0.6 * var22;
               double var34 = 1.0 - 0.8 * var22;
               if (var4 == null) {
                  return new od(var28, var31, var34, 1.0);
               }
            }

            var10000 = var3;
         }

         try {
            var10001 = var4;
         } catch (Pl var16) {
            throw c<"ò">(var16, -3667411876842441952L, var1);
         }
      }

      label66: {
         long var10002;
         label65: {
            long var10003;
            label64: {
               label99: {
                  try {
                     if (var10001 != null) {
                        break label66;
                     }

                     var26 = 25079;
                     var10002 = 7643194653283840591L;
                     if (var1 >= 8654697918613100761L) {
                        break label65;
                     }

                     if (var10000 > b<"f">(25079, 7643194653283840591L ^ var1)) {
                        break label99;
                     }
                  } catch (Pl var18) {
                     throw c<"ò">(var18, -3667411876842441952L, var1);
                  }

                  var10000 = var3;
                  var26 = 3554;
                  var10002 = 4018729334848265855L;
                  var10003 = var1;
                  if (4588534652776407409L <= var1) {
                     break label64;
                  }

                  double var23 = (var3 - b<"f">(3554, 4018729334848265855L ^ var1)) / 3.0;
                  AY[] var25 = var4;
                  double var29 = 1.0;
                  double var32 = 1.0 - 0.5 * var23;
                  double var35 = 0.2 - 0.2 * var23;

                  try {
                     if (var25 == null) {
                        return new od(var29, var32, var35, 1.0);
                     }
                  } catch (Pl var17) {
                     throw c<"ò">(var17, -3667411876842441952L, var1);
                  }
               }

               try {
                  var10000 = var3;
                  var26 = 25079;
                  var10002 = 7643194653283840591L;
                  var10003 = var1;
               } catch (Pl var15) {
                  throw c<"ò">(var15, -3667411876842441952L, var1);
               }
            }

            try {
               var10002 ^= var10003;
            } catch (Pl var14) {
               throw c<"ò">(var14, -3667411876842441952L, var1);
            }
         }

         try {
            var10000 -= b<"f">(var26, var10002);
         } catch (Pl var13) {
            throw c<"ò">(var13, -3667411876842441952L, var1);
         }
      }

      double var24 = var10000 / 3.0;
      double var30 = 1.0;
      double var33 = 0.5 + 0.5 * var24;
      double var36 = var24;
      return new od(var30, var33, var36, 1.0);
   }

   private static void E(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/AT.c J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -3424116241589192468
      // 15: lload 2
      // 16: invokedynamic ò (JJ)[La/AY; bsm=a/AT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 6
      // 1d: aload 0
      // 1e: bipush 1
      // 1f: aaload
      // 20: checkcast a/rR
      // 23: invokevirtual a/rR.P ()Z
      // 26: aload 6
      // 28: ifnonnull 54
      // 2b: ifne 55
      // 2e: goto 3b
      // 31: ldc2_w -3423912219972669887
      // 34: lload 2
      // 35: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/AT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: bipush 0
      // 3d: aaload
      // 3e: checkcast java/util/EnumSet
      // 41: aload 0
      // 42: bipush 2
      // 43: aaload
      // 44: invokevirtual java/util/EnumSet.add (Ljava/lang/Object;)Z
      // 47: goto 54
      // 4a: ldc2_w -3423912219972669887
      // 4d: lload 2
      // 4e: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/AT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: pop
      // 55: return
      // try (16 -> 24): 25 a/Pl
      // try (23 -> 37): 38 a/Pl
   }

   static {
      a();
      long var11 = c ^ 111936378579208L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("¹\\0Ì±ê\u0005\n".getBytes("ISO-8859-1"));
      String var22 = b(var15).intern();
      int var10001 = -1;
      d = var22;
      k = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[42];
      int var3 = 0;
      String var4 = "\u0098\u0092\u0017ÌTiÿ?~¤\u0082\u0092\u0083µ3ê=§!«\u0000I`&\u0014Á\u0094\u0004\u009eÔ\u0097Ñh\u0086eZ\u009cuñiÍ\u0087-g\u009d'PÏ6ÔA\u0006[íeñ\\v\u0004Y\u009f°nµô¶ÅDQÐkàZã\"½?Úçvé¼d\u001a\u0081ã ql\u0093ÈYá\u0083iç@_DKåR\u001dÿÂÞd2:\u0097`&\u0018%\u0019PóV\u001e2Ê\u000f\u0014\u0086³ñ (,\u0019,³\u0089T\u008dÙ\bîÚ:p\u0085-ò·Û+#\u0007ÖÝ\\ ¦\u0099\u009cÅ4o^Ö\u001e/u_+CL\u001c9frÇÞ&x\n\u009e\u0005Ç7¿á\u0088\u0089+.so¶N\u001f¡\u009bâfµvÖm5±¶7&ï\bqúJð\u000eX\u0005\u0085óº\r*Åô´+\u008b\u0097?Ø5\u0018-Vº\u00adª+;\u0082º\u0019Vt\b¶¾«OúÑ£\u008d\u0086øúÛôä¤Ú\u0018¤'çhQ\u007f]f\u0014\u009c]\u0015èH|\u000e\u0085AôEM\u0011`¤ S\tµ²ü¾\u001d¿ãìKèã\u0007ùJbÞ\u007f9Æ#_§\t±þj5%0:mzN\u000e";
      int var5 = "\u0098\u0092\u0017ÌTiÿ?~¤\u0082\u0092\u0083µ3ê=§!«\u0000I`&\u0014Á\u0094\u0004\u009eÔ\u0097Ñh\u0086eZ\u009cuñiÍ\u0087-g\u009d'PÏ6ÔA\u0006[íeñ\\v\u0004Y\u009f°nµô¶ÅDQÐkàZã\"½?Úçvé¼d\u001a\u0081ã ql\u0093ÈYá\u0083iç@_DKåR\u001dÿÂÞd2:\u0097`&\u0018%\u0019PóV\u001e2Ê\u000f\u0014\u0086³ñ (,\u0019,³\u0089T\u008dÙ\bîÚ:p\u0085-ò·Û+#\u0007ÖÝ\\ ¦\u0099\u009cÅ4o^Ö\u001e/u_+CL\u001c9frÇÞ&x\n\u009e\u0005Ç7¿á\u0088\u0089+.so¶N\u001f¡\u009bâfµvÖm5±¶7&ï\bqúJð\u000eX\u0005\u0085óº\r*Åô´+\u008b\u0097?Ø5\u0018-Vº\u00adª+;\u0082º\u0019Vt\b¶¾«OúÑ£\u008d\u0086øúÛôä¤Ú\u0018¤'çhQ\u007f]f\u0014\u009c]\u0015èH|\u000e\u0085AôEM\u0011`¤ S\tµ²ü¾\u001d¿ãìKèã\u0007ùJbÞ\u007f9Æ#_§\t±þj5%0:mzN\u000e"
         .length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
            byte[] var10 = var0.doFinal(
               new byte[]{
                  (byte)(var8 >>> 56),
                  (byte)(var8 >>> 48),
                  (byte)(var8 >>> 40),
                  (byte)(var8 >>> 32),
                  (byte)(var8 >>> 24),
                  (byte)(var8 >>> 16),
                  (byte)(var8 >>> 8),
                  (byte)var8
               }
            );
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     e = var6;
                     j = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "\u000f#\u009d\u0004\u0012¡h\u009fxùÈv\t\u0088ÿz";
                  var5 = "\u000f#\u009d\u0004\u0012¡h\u009fxùÈv\t\u0088ÿz".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24203;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = j.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = e[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])k.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            k.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/AT", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = j.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (s[var4] != null) {
         return var4;
      }

      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 16;
         case 1 -> 41;
         case 2 -> 5;
         case 3 -> 18;
         case 4 -> 13;
         case 5 -> 7;
         case 6 -> 51;
         case 7 -> 40;
         case 8 -> 31;
         case 9 -> 46;
         case 10 -> 10;
         case 11 -> 36;
         case 12 -> 30;
         case 13 -> 22;
         case 14 -> 35;
         case 15 -> 60;
         case 16 -> 6;
         case 17 -> 48;
         case 18 -> 61;
         case 19 -> 21;
         case 20 -> 44;
         case 21 -> 19;
         case 22 -> 37;
         case 23 -> 14;
         case 24 -> 3;
         case 25 -> 0;
         case 26 -> 1;
         case 27 -> 27;
         case 28 -> 55;
         case 29 -> 62;
         case 30 -> 17;
         case 31 -> 52;
         case 32 -> 45;
         case 33 -> 26;
         case 34 -> 50;
         case 35 -> 32;
         case 36 -> 38;
         case 37 -> 63;
         case 38 -> 8;
         case 39 -> 59;
         case 40 -> 29;
         case 41 -> 43;
         case 42 -> 9;
         case 43 -> 24;
         case 44 -> 23;
         case 45 -> 53;
         case 46 -> 33;
         case 47 -> 2;
         case 48 -> 57;
         case 49 -> 56;
         case 50 -> 42;
         case 51 -> 11;
         case 52 -> 47;
         case 53 -> 49;
         case 54 -> 20;
         case 55 -> 58;
         case 56 -> 28;
         case 57 -> 4;
         case 58 -> 54;
         case 59 -> 34;
         case 60 -> 25;
         case 61 -> 39;
         case 62 -> 12;
         default -> 15;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      s[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      n[0] = "pP~0";
      n[1] = "1+0\b0\u0010Q";
      n[2] = "\\HLx";
      n[3] = "=rW^";
      n[4] = "*v\u00118~^!y\u0000w\u001fP*r\u0004-";
      n[5] = "H2j\u0010KW\u00123+/bnQfyFS\u0000\u001e*g/";
      n[6] = "t\r-\u0014+(|K?\u0018TzMJw\u001beup\u000f$Th\u0013wAy\u00152.2\u00126\u0018T";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(s[var4], false, AT.class.getClassLoader());
            n[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            n[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  n[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = j(328007159442748L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            n[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(328007159442748L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  n[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(328007159442748L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'b' && var8 != 219 && var8 != 216 && var8 != 198) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)n[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 242) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)n[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
