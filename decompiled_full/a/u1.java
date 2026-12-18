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

public class u1 extends xC {
   private final bu U;
   private final rR u;
   private final rR c;
   private final rR n;
   private final rR z;
   private final rR D;
   private final rR a;
   private final rR l;
   private final rR L;
   private final rR w;
   private static long b;
   private static long[] d;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] h;
   private static String[] j;

   public u1() {
      long var1 = b ^ 21089767692662L;
      super(eu.B(a<"i">(4189, 2056314589040951642L ^ var1), false, zO.z));
      this.U = new bu(
         this,
         b<"D">(
            new int[]{
               a<"i">(501, 6824751335330992358L ^ var1),
               a<"i">(6997, 4016849527839738458L ^ var1),
               a<"i">(26880, 4501950686955649042L ^ var1),
               a<"i">(3494, 2835984717796301969L ^ var1)
            },
            8352142633421766759L,
            var1
         )
      );
      bu var10003 = this.U;
      int[] var10004 = new int[a<"i">(11081, 6343121668208294524L ^ var1)];
      var10004[0] = a<"i">(16305, 2172501282044833460L ^ var1);
      var10004[1] = a<"i">(3940, 2767832468218764882L ^ var1);
      var10004[2] = a<"i">(6997, 4016849527839738458L ^ var1);
      var10004[3] = a<"i">(8954, 4452769802238981090L ^ var1);
      var10004[4] = a<"i">(18940, 6270830860712974573L ^ var1);
      var10004[5] = a<"i">(6997, 4016849527839738458L ^ var1);
      var10004[a<"i">(2761, 2559188904697289666L ^ var1)] = a<"i">(8954, 4452769802238981090L ^ var1);
      var10004[a<"i">(15548, 4526646363891887538L ^ var1)] = a<"i">(18966, 2002387762711534358L ^ var1);
      var10004[a<"i">(19344, 7395731992417639046L ^ var1)] = a<"i">(1352, 664237342144681029L ^ var1);
      this.u = b<"à">(new rR(var10003, b<"D">(var10004, 8352142633421766759L, var1)), 8354649808043886363L, var1);
      this.c = b<"à">(
         new rR(
            this.U,
            b<"D">(
               new int[]{
                  a<"i">(24533, 1858194259148803805L ^ var1),
                  a<"i">(6997, 4016849527839738458L ^ var1),
                  a<"i">(18966, 2002387762711534358L ^ var1),
                  a<"i">(8954, 4452769802238981090L ^ var1),
                  a<"i">(1352, 664237342144681029L ^ var1)
               },
               8352142633421766759L,
               var1
            )
         ),
         8354649808043886363L,
         var1
      );
      var10003 = this.U;
      var10004 = new int[a<"i">(15548, 4526646363891887538L ^ var1)];
      var10004[0] = a<"i">(10215, 5797848902498350803L ^ var1);
      var10004[1] = a<"i">(17587, 7337474350870861222L ^ var1);
      var10004[2] = a<"i">(18940, 6270830860712974573L ^ var1);
      var10004[3] = a<"i">(18940, 6270830860712974573L ^ var1);
      var10004[4] = a<"i">(31927, 3023428588277116334L ^ var1);
      var10004[5] = a<"i">(8954, 4452769802238981090L ^ var1);
      var10004[a<"i">(2761, 2559188904697289666L ^ var1)] = a<"i">(1352, 664237342144681029L ^ var1);
      this.n = new rR(var10003, b<"D">(var10004, 8352142633421766759L, var1));
      var10003 = this.U;
      var10004 = new int[a<"i">(2761, 2559188904697289666L ^ var1)];
      var10004[0] = a<"i">(15170, 1355059764457204337L ^ var1);
      var10004[1] = a<"i">(3494, 2835984717796301969L ^ var1);
      var10004[2] = a<"i">(808, 7089023494733419058L ^ var1);
      var10004[3] = a<"i">(3494, 2835984717796301969L ^ var1);
      var10004[4] = a<"i">(10711, 4309946102672259283L ^ var1);
      var10004[5] = a<"i">(1352, 664237342144681029L ^ var1);
      this.z = new rR(var10003, b<"D">(var10004, 8352142633421766759L, var1));
      var10003 = this.U;
      var10004 = new int[a<"i">(15548, 4526646363891887538L ^ var1)];
      var10004[0] = a<"i">(10215, 5797848902498350803L ^ var1);
      var10004[1] = a<"i">(3940, 2767832468218764882L ^ var1);
      var10004[2] = a<"i">(8954, 4452769802238981090L ^ var1);
      var10004[3] = a<"i">(8954, 4452769802238981090L ^ var1);
      var10004[4] = a<"i">(3494, 2835984717796301969L ^ var1);
      var10004[5] = a<"i">(10711, 4309946102672259283L ^ var1);
      var10004[a<"i">(2761, 2559188904697289666L ^ var1)] = a<"i">(1352, 664237342144681029L ^ var1);
      this.D = b<"à">(new rR(var10003, b<"D">(var10004, 8352142633421766759L, var1)), 8354649808043886363L, var1);
      var10003 = this.U;
      var10004 = new int[a<"i">(2919, 4686886036876843643L ^ var1)];
      var10004[0] = a<"i">(3703, 8046987284177313652L ^ var1);
      var10004[1] = a<"i">(10711, 4309946102672259283L ^ var1);
      var10004[2] = a<"i">(17342, 5455548421497852579L ^ var1);
      var10004[3] = a<"i">(31927, 3023428588277116334L ^ var1);
      var10004[4] = a<"i">(10711, 4309946102672259283L ^ var1);
      var10004[5] = a<"i">(9348, 2829304071691335056L ^ var1);
      var10004[a<"i">(2761, 2559188904697289666L ^ var1)] = a<"i">(24533, 1858194259148803805L ^ var1);
      var10004[a<"i">(15548, 4526646363891887538L ^ var1)] = a<"i">(18940, 6270830860712974573L ^ var1);
      var10004[a<"i">(19344, 7395731992417639046L ^ var1)] = a<"i">(3940, 2767832468218764882L ^ var1);
      var10004[a<"i">(11081, 6343121668208294524L ^ var1)] = a<"i">(8954, 4452769802238981090L ^ var1);
      var10004[a<"i">(13988, 5134825761354704813L ^ var1)] = a<"i">(26880, 4501950686955649042L ^ var1);
      var10004[a<"i">(20382, 5533176211049848468L ^ var1)] = a<"i">(1352, 664237342144681029L ^ var1);
      this.a = b<"à">(new rR(var10003, b<"D">(var10004, 8352142633421766759L, var1)), 8354649808043886363L, var1);
      var10003 = this.U;
      var10004 = new int[a<"i">(11081, 6343121668208294524L ^ var1)];
      var10004[0] = a<"i">(28814, 4554741277792215445L ^ var1);
      var10004[1] = a<"i">(6997, 4016849527839738458L ^ var1);
      var10004[2] = a<"i">(8954, 4452769802238981090L ^ var1);
      var10004[3] = a<"i">(3494, 2835984717796301969L ^ var1);
      var10004[4] = a<"i">(25630, 7424641926790034688L ^ var1);
      var10004[5] = a<"i">(3940, 2767832468218764882L ^ var1);
      var10004[a<"i">(2761, 2559188904697289666L ^ var1)] = a<"i">(10711, 4309946102672259283L ^ var1);
      var10004[a<"i">(15548, 4526646363891887538L ^ var1)] = a<"i">(18940, 6270830860712974573L ^ var1);
      var10004[a<"i">(19344, 7395731992417639046L ^ var1)] = a<"i">(1352, 664237342144681029L ^ var1);
      this.l = b<"à">(new rR(var10003, b<"D">(var10004, 8352142633421766759L, var1)), 8354649808043886363L, var1);
      var10003 = this.U;
      var10004 = new int[a<"i">(22996, 6679104700831828181L ^ var1)];
      var10004[0] = a<"i">(11984, 576789937960583111L ^ var1);
      var10004[1] = a<"i">(3940, 2767832468218764882L ^ var1);
      var10004[2] = a<"i">(19513, 1372946435078790459L ^ var1);
      var10004[3] = a<"i">(19513, 1372946435078790459L ^ var1);
      var10004[4] = a<"i">(6997, 4016849527839738458L ^ var1);
      var10004[5] = a<"i">(8954, 4452769802238981090L ^ var1);
      var10004[a<"i">(2761, 2559188904697289666L ^ var1)] = a<"i">(18966, 2002387762711534358L ^ var1);
      var10004[a<"i">(15548, 4526646363891887538L ^ var1)] = a<"i">(9348, 2829304071691335056L ^ var1);
      var10004[a<"i">(19344, 7395731992417639046L ^ var1)] = a<"i">(10215, 5797848902498350803L ^ var1);
      var10004[a<"i">(11081, 6343121668208294524L ^ var1)] = a<"i">(19513, 1372946435078790459L ^ var1);
      var10004[a<"i">(13988, 5134825761354704813L ^ var1)] = a<"i">(31927, 3023428588277116334L ^ var1);
      var10004[a<"i">(20382, 5533176211049848468L ^ var1)] = a<"i">(25630, 7424641926790034688L ^ var1);
      var10004[a<"i">(2919, 4686886036876843643L ^ var1)] = a<"i">(25446, 6579754754056368758L ^ var1);
      var10004[a<"i">(19780, 6331445006281546843L ^ var1)] = a<"i">(1352, 664237342144681029L ^ var1);
      this.L = b<"à">(new rR(var10003, b<"D">(var10004, 8352142633421766759L, var1)), 8354649808043886363L, var1);
      var10003 = this.U;
      var10004 = new int[a<"i">(31700, 8887346008893860568L ^ var1)];
      var10004[0] = a<"i">(12391, 6419932821604262241L ^ var1);
      var10004[1] = a<"i">(3494, 2835984717796301969L ^ var1);
      var10004[2] = a<"i">(25630, 7424641926790034688L ^ var1);
      var10004[3] = a<"i">(31927, 3023428588277116334L ^ var1);
      var10004[4] = a<"i">(10711, 4309946102672259283L ^ var1);
      var10004[5] = a<"i">(3940, 2767832468218764882L ^ var1);
      var10004[a<"i">(2761, 2559188904697289666L ^ var1)] = a<"i">(18940, 6270830860712974573L ^ var1);
      var10004[a<"i">(15548, 4526646363891887538L ^ var1)] = a<"i">(6997, 4016849527839738458L ^ var1);
      var10004[a<"i">(19344, 7395731992417639046L ^ var1)] = a<"i">(31927, 3023428588277116334L ^ var1);
      var10004[a<"i">(11081, 6343121668208294524L ^ var1)] = a<"i">(8954, 4452769802238981090L ^ var1);
      var10004[a<"i">(13988, 5134825761354704813L ^ var1)] = a<"i">(9348, 2829304071691335056L ^ var1);
      var10004[a<"i">(20382, 5533176211049848468L ^ var1)] = a<"i">(16305, 2172501282044833460L ^ var1);
      var10004[a<"i">(2919, 4686886036876843643L ^ var1)] = a<"i">(31927, 3023428588277116334L ^ var1);
      var10004[a<"i">(19780, 6331445006281546843L ^ var1)] = a<"i">(18940, 6270830860712974573L ^ var1);
      var10004[a<"i">(22996, 6679104700831828181L ^ var1)] = a<"i">(1352, 664237342144681029L ^ var1);
      this.w = new rR(var10003, b<"D">(var10004, 8352142633421766759L, var1));
      b<"à">(this.U, TV::F, 8353407313406584450L, var1);
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public void u(JG var1) {
      long var2 = b ^ 120620853534726L;
      long var4 = var2 ^ 5873567084183L;
      SI var6 = b<"à">(var1, 5376159315755548919L, var2);
      b<"à">(var1, b<"à">(this, new Object[]{var6, var4}, 5368670939138634406L, var2), 5369263473584639354L, var2);
   }

   @EventHandler
   public void z(Yx var1) {
      long var2 = b ^ 109099990964201L;

      try {
         if (b<"à">(this, b<"à">(var1, 4428783749778854434L, var2), 4428612615510173311L, var2)) {
            b<"à">(var1, true, 4426135148856500189L, var2);
         }
      } catch (Pl var4) {
         throw b<"D">(var4, 4425977996617214821L, var2);
      }
   }

   @EventHandler
   public void e(JQ var1) {
      long var2 = b ^ 10281599597831L;
      long var4 = var2 ^ 52340813602137L;
      g7 var6 = b<"à">(var1, -7521865078405621754L, var2);
      b<"à">(var1, b<"à">(this, new Object[]{var6, var4}, -7521209792393096913L, var2), -7528950588320881734L, var2);
   }

   @EventHandler
   public void J(J_ var1) {
      long var2 = b ^ 113991199022429L;
      long var4 = var2 ^ 16832315347916L;
      SI var6 = b<"à">(var1, 4018892529422295341L, var2);
      b<"à">(var1, b<"à">(this, new Object[]{var6, var4}, 4024621433389731837L, var2), 4017407370052565858L, var2);
   }

   @EventHandler
   public void H(J6 var1) {
      long var2 = b ^ 133728839881989L;

      try {
         if (b<"à">(this, b<"à">(var1, -4647420881656376977L, var2), -4640522719928540013L, var2)) {
            b<"à">(var1, true, -4639176623596908476L, var2);
            b<"à">(
               var1, b<"à">(b<"à">(b<"D">(-4639028640271672681L, var2), -4638769521629325967L, var2), -4647537037585593658L, var2), -4639897790026887075L, var2
            );
         }
      } catch (Pl var4) {
         throw b<"D">(var4, -4647678461872445047L, var2);
      }
   }

   private boolean C(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/SI
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/u1.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: ldc2_w -8170447038148067649
      // 01c: lload 3
      // 01d: invokedynamic D (JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: istore 5
      // 024: aload 0
      // 025: iload 5
      // 027: ifne 08e
      // 02a: getfield a/u1.u La/rR;
      // 02d: ldc2_w -8177526979689930737
      // 030: lload 3
      // 031: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: ifeq 08d
      // 039: goto 046
      // 03c: ldc2_w -8178220868781483896
      // 03f: lload 3
      // 040: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: aload 2
      // 047: ldc2_w -8170805836560189042
      // 04a: lload 3
      // 04b: invokedynamic Ý (JJ)La/Hn; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w -8171172719657455465
      // 053: lload 3
      // 054: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: lload 3
      // 05a: lconst_1
      // 05b: lcmp
      // 05c: iflt 0b2
      // 05f: iload 5
      // 061: ifne 0b2
      // 064: goto 071
      // 067: ldc2_w -8178220868781483896
      // 06a: lload 3
      // 06b: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: ifeq 08d
      // 074: goto 081
      // 077: ldc2_w -8178220868781483896
      // 07a: lload 3
      // 07b: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: bipush 1
      // 082: ireturn
      // 083: ldc2_w -8178220868781483896
      // 086: lload 3
      // 087: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 0
      // 08e: iload 5
      // 090: lconst_0
      // 091: lload 3
      // 092: lcmp
      // 093: ifge 0e7
      // 096: ifne 0e5
      // 099: getfield a/u1.a La/rR;
      // 09c: ldc2_w -8177526979689930737
      // 09f: lload 3
      // 0a0: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: goto 0b2
      // 0a8: ldc2_w -8178220868781483896
      // 0ab: lload 3
      // 0ac: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: ifeq 0e4
      // 0b5: aload 2
      // 0b6: ldc2_w -8178405424502466805
      // 0b9: lload 3
      // 0ba: invokedynamic à (Ljava/lang/Object;JJ)La/CND; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc2_w -8170287137416779198
      // 0c2: lload 3
      // 0c3: invokedynamic Ý (JJ)La/CND; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: if_acmpne 0e4
      // 0cb: goto 0d8
      // 0ce: ldc2_w -8178220868781483896
      // 0d1: lload 3
      // 0d2: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: bipush 1
      // 0d9: ireturn
      // 0da: ldc2_w -8178220868781483896
      // 0dd: lload 3
      // 0de: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 0
      // 0e5: iload 5
      // 0e7: ifne 150
      // 0ea: getfield a/u1.l La/rR;
      // 0ed: ldc2_w -8177526979689930737
      // 0f0: lload 3
      // 0f1: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ifeq 14f
      // 0f9: goto 106
      // 0fc: ldc2_w -8178220868781483896
      // 0ff: lload 3
      // 100: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 2
      // 107: ldc2_w -8170052368378761532
      // 10a: lload 3
      // 10b: invokedynamic Ý (JJ)La/Hn; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc2_w -8171172719657455465
      // 113: lload 3
      // 114: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w 8031765373932912192
      // 11c: lload 3
      // 11d: lcmp
      // 11e: ifle 15c
      // 121: iload 5
      // 123: ifne 15c
      // 126: goto 133
      // 129: ldc2_w -8178220868781483896
      // 12c: lload 3
      // 12d: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: ifeq 14f
      // 136: goto 143
      // 139: ldc2_w -8178220868781483896
      // 13c: lload 3
      // 13d: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: bipush 1
      // 144: ireturn
      // 145: ldc2_w -8178220868781483896
      // 148: lload 3
      // 149: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: aload 0
      // 150: getfield a/u1.L La/rR;
      // 153: ldc2_w -8177526979689930737
      // 156: lload 3
      // 157: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: iload 5
      // 15e: ifne 1a1
      // 161: ifeq 1a0
      // 164: goto 171
      // 167: ldc2_w -8178220868781483896
      // 16a: lload 3
      // 16b: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aload 2
      // 172: ldc2_w -8178405424502466805
      // 175: lload 3
      // 176: invokedynamic à (Ljava/lang/Object;JJ)La/CND; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ldc2_w -8178272856085923411
      // 17e: lload 3
      // 17f: invokedynamic Ý (JJ)La/CND; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: if_acmpne 1a0
      // 187: goto 194
      // 18a: ldc2_w -8178220868781483896
      // 18d: lload 3
      // 18e: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: bipush 1
      // 195: ireturn
      // 196: ldc2_w -8178220868781483896
      // 199: lload 3
      // 19a: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: bipush 0
      // 1a1: ireturn
      // try (21 -> 29): 30 a/Pl
      // try (24 -> 47): 48 a/Pl
      // try (34 -> 53): 54 a/Pl
      // try (52 -> 60): 60 a/Pl
      // try (65 -> 75): 76 a/Pl
      // try (80 -> 89): 90 a/Pl
      // try (81 -> 96): 96 a/Pl
      // try (101 -> 108): 109 a/Pl
      // try (103 -> 126): 127 a/Pl
      // try (113 -> 132): 133 a/Pl
      // try (131 -> 139): 139 a/Pl
      // try (148 -> 151): 152 a/Pl
      // try (150 -> 164): 165 a/Pl
      // try (156 -> 171): 171 a/Pl
   }

   private boolean N(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/g7
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/u1.b J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w 6941159275461234800
      // 01d: lload 2
      // 01e: invokedynamic D (JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: istore 5
      // 025: aload 0
      // 026: getfield a/u1.c La/rR;
      // 029: iload 5
      // 02b: ifne 0b7
      // 02e: ldc2_w 6939159347140513472
      // 031: lload 2
      // 032: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ifeq 0b3
      // 03a: goto 047
      // 03d: ldc2_w 6939573496135235143
      // 040: lload 2
      // 041: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: aload 4
      // 049: lload 2
      // 04a: lconst_1
      // 04b: lcmp
      // 04c: ifle 092
      // 04f: iload 5
      // 051: ifne 092
      // 054: goto 061
      // 057: ldc2_w 6939573496135235143
      // 05a: lload 2
      // 05b: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: ldc2_w 6940559284404572702
      // 064: lload 2
      // 065: invokedynamic à (Ljava/lang/Object;JJ)La/CNZ; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ldc2_w 6938996872188883844
      // 06d: lload 2
      // 06e: invokedynamic Ý (JJ)La/CNZ; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: if_acmpeq 0a7
      // 076: goto 083
      // 079: ldc2_w 6939573496135235143
      // 07c: lload 2
      // 07d: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 4
      // 085: goto 092
      // 088: ldc2_w 6939573496135235143
      // 08b: lload 2
      // 08c: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: ldc2_w 6940559284404572702
      // 095: lload 2
      // 096: invokedynamic à (Ljava/lang/Object;JJ)La/CNZ; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: ldc2_w 6940386626184219026
      // 09e: lload 2
      // 09f: invokedynamic Ý (JJ)La/CNZ; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: if_acmpne 0b3
      // 0a7: bipush 1
      // 0a8: ireturn
      // 0a9: ldc2_w 6939573496135235143
      // 0ac: lload 2
      // 0ad: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: getfield a/u1.D La/rR;
      // 0b7: ldc2_w 6939159347140513472
      // 0ba: lload 2
      // 0bb: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: iload 5
      // 0c2: ifne 106
      // 0c5: ifeq 105
      // 0c8: goto 0d5
      // 0cb: ldc2_w 6939573496135235143
      // 0ce: lload 2
      // 0cf: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 4
      // 0d7: ldc2_w 6940559284404572702
      // 0da: lload 2
      // 0db: invokedynamic à (Ljava/lang/Object;JJ)La/CNZ; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ldc2_w 6942028006697688985
      // 0e3: lload 2
      // 0e4: invokedynamic Ý (JJ)La/CNZ; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: if_acmpne 105
      // 0ec: goto 0f9
      // 0ef: ldc2_w 6939573496135235143
      // 0f2: lload 2
      // 0f3: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: bipush 1
      // 0fa: ireturn
      // 0fb: ldc2_w 6939573496135235143
      // 0fe: lload 2
      // 0ff: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: bipush 0
      // 106: ireturn
      // try (21 -> 29): 30 a/Pl
      // try (25 -> 41): 42 a/Pl
      // try (34 -> 53): 54 a/Pl
      // try (46 -> 59): 60 a/Pl
      // try (64 -> 73): 73 a/Pl
      // try (79 -> 85): 86 a/Pl
      // try (84 -> 98): 99 a/Pl
      // try (90 -> 105): 105 a/Pl
   }

   public boolean o(i9 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/u1.b J
      // 003: ldc2_w 20382597825860
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3448887599345246207
      // 00b: lload 2
      // 00c: invokedynamic D (JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 1
      // 012: ldc2_w 3447659590382354784
      // 015: lload 2
      // 016: invokedynamic à (Ljava/lang/Object;JJ)La/CNM; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: astore 5
      // 01d: istore 4
      // 01f: aload 0
      // 020: getfield a/u1.c La/rR;
      // 023: iload 4
      // 025: ifne 099
      // 028: ldc2_w 3441809784076697935
      // 02b: lload 2
      // 02c: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ifeq 095
      // 034: goto 041
      // 037: ldc2_w 3441113201706826184
      // 03a: lload 2
      // 03b: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: ldc2_w 3449677249324894934
      // 044: lload 2
      // 045: invokedynamic D (JJ)La/ia; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w 3448098844960302578
      // 04d: lload 2
      // 04e: invokedynamic à (Ljava/lang/Object;JJ)La/CE3; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: aload 5
      // 055: ldc2_w 3448655863100084985
      // 058: lload 2
      // 059: invokedynamic Ý (JJ)La/CPl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ldc2_w 3449163214960563168
      // 061: lload 2
      // 062: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: iload 4
      // 069: ifne 0b4
      // 06c: goto 079
      // 06f: ldc2_w 3441113201706826184
      // 072: lload 2
      // 073: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: ifeq 095
      // 07c: goto 089
      // 07f: ldc2_w 3441113201706826184
      // 082: lload 2
      // 083: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: bipush 1
      // 08a: ireturn
      // 08b: ldc2_w 3441113201706826184
      // 08e: lload 2
      // 08f: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 0
      // 096: getfield a/u1.D La/rR;
      // 099: iload 4
      // 09b: ifne 121
      // 09e: ldc2_w 3441809784076697935
      // 0a1: lload 2
      // 0a2: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: goto 0b4
      // 0aa: ldc2_w 3441113201706826184
      // 0ad: lload 2
      // 0ae: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: ifeq 10b
      // 0b7: ldc2_w 3449677249324894934
      // 0ba: lload 2
      // 0bb: invokedynamic D (JJ)La/ia; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w 3448098844960302578
      // 0c3: lload 2
      // 0c4: invokedynamic à (Ljava/lang/Object;JJ)La/CE3; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: aload 5
      // 0cb: ldc2_w 3448605114777239216
      // 0ce: lload 2
      // 0cf: invokedynamic Ý (JJ)La/CPl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: ldc2_w 3449163214960563168
      // 0d7: lload 2
      // 0d8: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: iload 4
      // 0df: ifne 12a
      // 0e2: goto 0ef
      // 0e5: ldc2_w 3441113201706826184
      // 0e8: lload 2
      // 0e9: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: ifeq 10b
      // 0f2: goto 0ff
      // 0f5: ldc2_w 3441113201706826184
      // 0f8: lload 2
      // 0f9: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: bipush 1
      // 100: ireturn
      // 101: ldc2_w 3441113201706826184
      // 104: lload 2
      // 105: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 0
      // 10c: iload 4
      // 10e: ifne 182
      // 111: getfield a/u1.z La/rR;
      // 114: goto 121
      // 117: ldc2_w 3441113201706826184
      // 11a: lload 2
      // 11b: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: ldc2_w 3441809784076697935
      // 124: lload 2
      // 125: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ifeq 181
      // 12d: ldc2_w 3449677249324894934
      // 130: lload 2
      // 131: invokedynamic D (JJ)La/ia; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w 3448098844960302578
      // 139: lload 2
      // 13a: invokedynamic à (Ljava/lang/Object;JJ)La/CE3; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 5
      // 141: ldc2_w 3449121950265890305
      // 144: lload 2
      // 145: invokedynamic Ý (JJ)La/CPl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ldc2_w 3449163214960563168
      // 14d: lload 2
      // 14e: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: iload 4
      // 155: ifne 1a0
      // 158: goto 165
      // 15b: ldc2_w 3441113201706826184
      // 15e: lload 2
      // 15f: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: ifeq 181
      // 168: goto 175
      // 16b: ldc2_w 3441113201706826184
      // 16e: lload 2
      // 16f: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: bipush 1
      // 176: ireturn
      // 177: ldc2_w 3441113201706826184
      // 17a: lload 2
      // 17b: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: aload 0
      // 182: getfield a/u1.n La/rR;
      // 185: iload 4
      // 187: ifne 1fb
      // 18a: ldc2_w 3441809784076697935
      // 18d: lload 2
      // 18e: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: goto 1a0
      // 196: ldc2_w 3441113201706826184
      // 199: lload 2
      // 19a: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: ifeq 1f7
      // 1a3: ldc2_w 3449677249324894934
      // 1a6: lload 2
      // 1a7: invokedynamic D (JJ)La/ia; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ldc2_w 3448098844960302578
      // 1af: lload 2
      // 1b0: invokedynamic à (Ljava/lang/Object;JJ)La/CE3; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: aload 5
      // 1b7: ldc2_w 3447595928479031011
      // 1ba: lload 2
      // 1bb: invokedynamic Ý (JJ)La/CPl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ldc2_w 3449163214960563168
      // 1c3: lload 2
      // 1c4: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: iload 4
      // 1cb: ifne 204
      // 1ce: goto 1db
      // 1d1: ldc2_w 3441113201706826184
      // 1d4: lload 2
      // 1d5: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: ifeq 1f7
      // 1de: goto 1eb
      // 1e1: ldc2_w 3441113201706826184
      // 1e4: lload 2
      // 1e5: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: athrow
      // 1eb: bipush 1
      // 1ec: ireturn
      // 1ed: ldc2_w 3441113201706826184
      // 1f0: lload 2
      // 1f1: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: aload 0
      // 1f8: getfield a/u1.w La/rR;
      // 1fb: ldc2_w 3441809784076697935
      // 1fe: lload 2
      // 1ff: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: iload 4
      // 206: ifne 26e
      // 209: ifeq 26d
      // 20c: goto 219
      // 20f: ldc2_w 3441113201706826184
      // 212: lload 2
      // 213: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: athrow
      // 219: ldc2_w 3449677249324894934
      // 21c: lload 2
      // 21d: invokedynamic D (JJ)La/ia; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: ldc2_w 3448098844960302578
      // 225: lload 2
      // 226: invokedynamic à (Ljava/lang/Object;JJ)La/CE3; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: aload 5
      // 22d: ldc2_w 3448539779266855885
      // 230: lload 2
      // 231: invokedynamic Ý (JJ)La/CPl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: ldc2_w 3449163214960563168
      // 239: lload 2
      // 23a: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: iload 4
      // 241: ifne 26e
      // 244: goto 251
      // 247: ldc2_w 3441113201706826184
      // 24a: lload 2
      // 24b: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: athrow
      // 251: ifeq 26d
      // 254: goto 261
      // 257: ldc2_w 3441113201706826184
      // 25a: lload 2
      // 25b: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: athrow
      // 261: bipush 1
      // 262: ireturn
      // 263: ldc2_w 3441113201706826184
      // 266: lload 2
      // 267: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/u1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: athrow
      // 26d: bipush 0
      // 26e: ireturn
      // try (13 -> 21): 22 a/Pl
      // try (17 -> 41): 42 a/Pl
      // try (26 -> 47): 48 a/Pl
      // try (46 -> 54): 54 a/Pl
      // try (60 -> 65): 66 a/Pl
      // try (70 -> 86): 87 a/Pl
      // try (71 -> 92): 93 a/Pl
      // try (91 -> 99): 99 a/Pl
      // try (103 -> 107): 108 a/Pl
      // try (115 -> 131): 132 a/Pl
      // try (116 -> 137): 138 a/Pl
      // try (136 -> 144): 144 a/Pl
      // try (149 -> 155): 156 a/Pl
      // try (160 -> 176): 177 a/Pl
      // try (161 -> 182): 183 a/Pl
      // try (181 -> 189): 189 a/Pl
      // try (198 -> 201): 202 a/Pl
      // try (200 -> 221): 222 a/Pl
      // try (206 -> 227): 228 a/Pl
      // try (226 -> 234): 234 a/Pl
   }

   static {
      Loader.initClass(u1.class);
      _08560c4092cb2368d6ae6c789c26a718();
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

   private static native void _08560c4092cb2368d6ae6c789c26a718();
}
