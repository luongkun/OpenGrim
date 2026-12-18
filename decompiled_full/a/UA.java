package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
import org.jspecify.annotations.Nullable;

public class UA extends xC implements F5 {
   private final bu h;
   private final rR A;
   private final rR p;
   private final rR r;
   private final rR j;
   private final bN R;
   private final bJ Z;
   private final bN G;
   private final AG s;
   private final AG w;
   private final AQ E;
   private final CQ<List<vh>> I;
   private final CN_ V;
   private final List<W5> k;
   private final List<W5> a;
   private int o;
   private static final long b = odd.nC(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] d;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] l = new Object[7];
   private static final String[] n = new String[7];

   public UA() {
      long var1 = b ^ 87137942120361L;
      super(eu.B(a<"l">(31838, 6872195497275581130L ^ var1), false, zO.Z));
      int[] var10004 = new int[a<"l">(981, 8881418627281362303L ^ var1)];
      var10004[0] = a<"l">(3962, 5294540115419959801L ^ var1);
      var10004[1] = a<"l">(28045, 3533404810154111746L ^ var1);
      var10004[2] = a<"l">(18978, 3308590194655876261L ^ var1);
      var10004[3] = a<"l">(1239, 4628843130190535262L ^ var1);
      var10004[4] = a<"l">(27321, 3354430613619602472L ^ var1);
      var10004[5] = a<"l">(2934, 1394196507108414957L ^ var1);
      this.h = new bu(this, N9.N(var10004));
      bu var10003 = this.h;
      var10004 = new int[a<"l">(981, 8881418627281362303L ^ var1)];
      var10004[0] = a<"l">(3962, 5294540115419959801L ^ var1);
      var10004[1] = a<"l">(28045, 3533404810154111746L ^ var1);
      var10004[2] = a<"l">(18978, 3308590194655876261L ^ var1);
      var10004[3] = a<"l">(9660, 458730078576425766L ^ var1);
      var10004[4] = a<"l">(26013, 5671699982717418245L ^ var1);
      var10004[5] = a<"l">(2934, 1394196507108414957L ^ var1);
      this.A = new rR(var10003, N9.N(var10004)).O();
      var10003 = this.h;
      var10004 = new int[a<"l">(23545, 6262716714732045678L ^ var1)];
      var10004[0] = a<"l">(28599, 8603413133922038070L ^ var1);
      var10004[1] = a<"l">(27361, 625979052959364220L ^ var1);
      var10004[2] = a<"l">(4769, 3995977183015111731L ^ var1);
      var10004[3] = a<"l">(27321, 3354430613619602472L ^ var1);
      var10004[4] = a<"l">(22320, 5665910582798109103L ^ var1);
      var10004[5] = a<"l">(3962, 5294540115419959801L ^ var1);
      var10004[a<"l">(981, 8881418627281362303L ^ var1)] = a<"l">(28045, 3533404810154111746L ^ var1);
      var10004[a<"l">(7821, 3361116389751848961L ^ var1)] = a<"l">(18978, 3308590194655876261L ^ var1);
      var10004[a<"l">(30976, 3020115756957591432L ^ var1)] = a<"l">(9660, 458730078576425766L ^ var1);
      var10004[a<"l">(19036, 8143051694142051542L ^ var1)] = a<"l">(26013, 5671699982717418245L ^ var1);
      var10004[a<"l">(15401, 8211962290514797239L ^ var1)] = a<"l">(2934, 1394196507108414957L ^ var1);
      this.p = new rR(var10003, N9.N(var10004)).O();
      var10003 = this.h;
      var10004 = new int[a<"l">(7821, 3361116389751848961L ^ var1)];
      var10004[0] = a<"l">(23015, 2117640436242302833L ^ var1);
      var10004[1] = a<"l">(26818, 5989892257463924330L ^ var1);
      var10004[2] = a<"l">(9393, 740462279225489965L ^ var1);
      var10004[3] = a<"l">(9393, 740462279225489965L ^ var1);
      var10004[4] = a<"l">(27321, 3354430613619602472L ^ var1);
      var10004[5] = a<"l">(23606, 6547910296501699261L ^ var1);
      var10004[a<"l">(981, 8881418627281362303L ^ var1)] = a<"l">(2934, 1394196507108414957L ^ var1);
      this.r = new rR(var10003, N9.N(var10004)).O();
      var10003 = this.h;
      var10004 = new int[a<"l">(5416, 556557658768640936L ^ var1)];
      var10004[0] = a<"l">(28599, 8603413133922038070L ^ var1);
      var10004[1] = a<"l">(27361, 625979052959364220L ^ var1);
      var10004[2] = a<"l">(4769, 3995977183015111731L ^ var1);
      var10004[3] = a<"l">(27321, 3354430613619602472L ^ var1);
      var10004[4] = a<"l">(22320, 5665910582798109103L ^ var1);
      var10004[5] = a<"l">(23015, 2117640436242302833L ^ var1);
      var10004[a<"l">(981, 8881418627281362303L ^ var1)] = a<"l">(26818, 5989892257463924330L ^ var1);
      var10004[a<"l">(7821, 3361116389751848961L ^ var1)] = a<"l">(9393, 740462279225489965L ^ var1);
      var10004[a<"l">(30976, 3020115756957591432L ^ var1)] = a<"l">(9393, 740462279225489965L ^ var1);
      var10004[a<"l">(19036, 8143051694142051542L ^ var1)] = a<"l">(27321, 3354430613619602472L ^ var1);
      var10004[a<"l">(15401, 8211962290514797239L ^ var1)] = a<"l">(23606, 6547910296501699261L ^ var1);
      var10004[a<"l">(23545, 6262716714732045678L ^ var1)] = a<"l">(2934, 1394196507108414957L ^ var1);
      this.j = new rR(var10003, N9.N(var10004)).O();
      var10004 = new int[a<"l">(15401, 8211962290514797239L ^ var1)];
      var10004[0] = a<"l">(15477, 4975655792080429815L ^ var1);
      var10004[1] = a<"l">(27361, 625979052959364220L ^ var1);
      var10004[2] = a<"l">(9393, 740462279225489965L ^ var1);
      var10004[3] = a<"l">(22320, 5665910582798109103L ^ var1);
      var10004[4] = a<"l">(15704, 4711603350946194396L ^ var1);
      var10004[5] = a<"l">(27321, 3354430613619602472L ^ var1);
      var10004[a<"l">(981, 8881418627281362303L ^ var1)] = a<"l">(9393, 740462279225489965L ^ var1);
      var10004[a<"l">(7821, 3361116389751848961L ^ var1)] = a<"l">(2902, 7323967279766181317L ^ var1);
      var10004[a<"l">(30976, 3020115756957591432L ^ var1)] = a<"l">(26013, 5671699982717418245L ^ var1);
      var10004[a<"l">(19036, 8143051694142051542L ^ var1)] = a<"l">(28045, 3533404810154111746L ^ var1);
      this.R = new bN(this, N9.N(var10004)).N(1.0).j(3.0).B(32.0).F(6.0).P(c);
      var10004 = new int[a<"l">(981, 8881418627281362303L ^ var1)];
      var10004[0] = a<"l">(26663, 1550545881646790322L ^ var1);
      var10004[1] = a<"l">(27321, 3354430613619602472L ^ var1);
      var10004[2] = a<"l">(27361, 625979052959364220L ^ var1);
      var10004[3] = a<"l">(2902, 7323967279766181317L ^ var1);
      var10004[4] = a<"l">(28045, 3533404810154111746L ^ var1);
      var10004[5] = a<"l">(26013, 5671699982717418245L ^ var1);
      this.Z = new bJ(this, N9.N(var10004)).O(1.0).E(-64.0).S(320.0).h(-64.0, 320.0);
      this.G = new bN(
            this,
            N9.N(
               new int[]{
                  a<"l">(303, 1067063829888212870L ^ var1),
                  a<"l">(18978, 3308590194655876261L ^ var1),
                  a<"l">(9393, 740462279225489965L ^ var1),
                  a<"l">(2902, 7323967279766181317L ^ var1),
                  a<"l">(27321, 3354430613619602472L ^ var1)
               }
            )
         )
         .N(8.0)
         .j(16.0)
         .B(512.0)
         .F(128.0)
         .P(c);
      var10004 = new int[a<"l">(23545, 6262716714732045678L ^ var1)];
      var10004[0] = a<"l">(3962, 5294540115419959801L ^ var1);
      var10004[1] = a<"l">(28045, 3533404810154111746L ^ var1);
      var10004[2] = a<"l">(18978, 3308590194655876261L ^ var1);
      var10004[3] = a<"l">(9660, 458730078576425766L ^ var1);
      var10004[4] = a<"l">(26013, 5671699982717418245L ^ var1);
      var10004[5] = a<"l">(22320, 5665910582798109103L ^ var1);
      var10004[a<"l">(981, 8881418627281362303L ^ var1)] = a<"l">(9087, 361966789706563057L ^ var1);
      var10004[a<"l">(7821, 3361116389751848961L ^ var1)] = a<"l">(26375, 1401525282504735106L ^ var1);
      var10004[a<"l">(30976, 3020115756957591432L ^ var1)] = a<"l">(23606, 6547910296501699261L ^ var1);
      var10004[a<"l">(19036, 8143051694142051542L ^ var1)] = a<"l">(26375, 1401525282504735106L ^ var1);
      var10004[a<"l">(15401, 8211962290514797239L ^ var1)] = a<"l">(20584, 8552200801948258033L ^ var1);
      this.s = new AG(this, N9.N(var10004)).<AG>w(od.g(255.0F, 72.0F, 72.0F)).F(false);
      var10004 = new int[a<"l">(5416, 556557658768640936L ^ var1)];
      var10004[0] = a<"l">(23015, 2117640436242302833L ^ var1);
      var10004[1] = a<"l">(26818, 5989892257463924330L ^ var1);
      var10004[2] = a<"l">(9393, 740462279225489965L ^ var1);
      var10004[3] = a<"l">(9393, 740462279225489965L ^ var1);
      var10004[4] = a<"l">(27321, 3354430613619602472L ^ var1);
      var10004[5] = a<"l">(23606, 6547910296501699261L ^ var1);
      var10004[a<"l">(981, 8881418627281362303L ^ var1)] = a<"l">(22320, 5665910582798109103L ^ var1);
      var10004[a<"l">(7821, 3361116389751848961L ^ var1)] = a<"l">(9087, 361966789706563057L ^ var1);
      var10004[a<"l">(30976, 3020115756957591432L ^ var1)] = a<"l">(26375, 1401525282504735106L ^ var1);
      var10004[a<"l">(19036, 8143051694142051542L ^ var1)] = a<"l">(23606, 6547910296501699261L ^ var1);
      var10004[a<"l">(15401, 8211962290514797239L ^ var1)] = a<"l">(26375, 1401525282504735106L ^ var1);
      var10004[a<"l">(23545, 6262716714732045678L ^ var1)] = a<"l">(20584, 8552200801948258033L ^ var1);
      this.w = new AG(this, N9.N(var10004)).<AG>w(od.g(255.0F, 170.0F, 40.0F)).F(false);
      var10004 = new int[a<"l">(981, 8881418627281362303L ^ var1)];
      var10004[0] = a<"l">(30936, 6198871408109282901L ^ var1);
      var10004[1] = a<"l">(27361, 625979052959364220L ^ var1);
      var10004[2] = a<"l">(23606, 6547910296501699261L ^ var1);
      var10004[3] = a<"l">(23606, 6547910296501699261L ^ var1);
      var10004[4] = a<"l">(27321, 3354430613619602472L ^ var1);
      var10004[5] = a<"l">(4769, 3995977183015111731L ^ var1);
      this.E = new AQ(this, N9.N(var10004)).A(true);
      this.I = new CQ<>(a<"l">(20023, 8321726937637900455L ^ var1));
      this.V = new CN_(new CJS(new wH()), this.I);
      this.k = new ArrayList<>();
      this.a = new ArrayList<>();
   }

   @Override
   public void R() {
      long var1 = b ^ 107064632791553L;
      super.R();
      _P.F().S(this.V);
      this.o = a<"l">(32213, 6281175810948863739L ^ var1);
   }

   @Override
   public void W() {
      long var1 = b ^ 137162778745352L;
      long var3 = var1 ^ 9008451601924L;
      super.W();
      _P.F().t(this.V);
      this.l(new Object[]{var3});
   }

   private void l(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      this.k.clear();
      this.a.clear();
      this.o = a<"l">(32213, 6281116842915455043L ^ var2);
   }

   @EventHandler
   public void y(Yr var1) {
      long var2 = b ^ 27602282533074L;
      long var4 = var2 ^ 120484218014942L;
      this.l(new Object[]{var4});
   }

   @EventHandler
   public void H(Ya var1) {
      long var2 = b ^ 135625962697678L;
      long var4 = var2 ^ 17416670080962L;
      this.l(new Object[]{var4});
   }

   @EventHandler
   public void c(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UA.b J
      // 03: ldc2_w 30122853824799
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 123056269468947
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 112069437513929
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w -9102976357949147434
      // 1b: lload 2
      // 1c: invokedynamic ¥ (JJ)Ljava/lang/String; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: aload 0
      // 24: aload 8
      // 26: ifnonnull 5b
      // 29: invokevirtual a/UA.k ()Z
      // 2c: ifne 5a
      // 2f: goto 3c
      // 32: ldc2_w -9103092598438714450
      // 35: lload 2
      // 36: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: lload 4
      // 3f: bipush 1
      // 40: anewarray 327
      // 43: dup_x2
      // 44: dup_x2
      // 45: pop
      // 46: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 49: bipush 0
      // 4a: swap
      // 4b: aastore
      // 4c: invokevirtual a/UA.l ([Ljava/lang/Object;)V
      // 4f: return
      // 50: ldc2_w -9103092598438714450
      // 53: lload 2
      // 54: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 0
      // 5b: aload 8
      // 5d: ifnonnull 97
      // 60: dup
      // 61: getfield a/UA.o I
      // 64: dup_x1
      // 65: bipush 1
      // 66: isub
      // 67: putfield a/UA.o I
      // 6a: ifle 85
      // 6d: goto 7a
      // 70: ldc2_w -9103092598438714450
      // 73: lload 2
      // 74: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: return
      // 7b: ldc2_w -9103092598438714450
      // 7e: lload 2
      // 7f: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: aload 0
      // 86: sipush 15401
      // 89: ldc2_w 8211913784833342465
      // 8c: lload 2
      // 8d: lxor
      // 8e: invokedynamic l (IJ)I bsm=a/UA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: putfield a/UA.o I
      // 96: aload 0
      // 97: lload 6
      // 99: bipush 1
      // 9a: anewarray 327
      // 9d: dup_x2
      // 9e: dup_x2
      // 9f: pop
      // a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a3: bipush 0
      // a4: swap
      // a5: aastore
      // a6: invokevirtual a/UA.Z ([Ljava/lang/Object;)V
      // a9: return
      // try (18 -> 23): 24 java/lang/MatchException
      // try (21 -> 41): 41 java/lang/MatchException
      // try (46 -> 55): 56 java/lang/MatchException
      // try (48 -> 61): 61 java/lang/MatchException
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.R;
         }
      } catch (MatchException var2) {
         throw a(var2);
      }

      return null;
   }

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UA.b J
      // 03: ldc2_w 383984091473
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -5051455452809441640
      // 0c: lload 4
      // 0e: invokedynamic ¥ (JJ)Ljava/lang/String; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 6
      // 18: ifnonnull 5f
      // 1b: invokevirtual a/UA.k ()Z
      // 1e: ifne 3b
      // 21: goto 2f
      // 24: ldc2_w -5051549218772182048
      // 27: lload 4
      // 29: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: return
      // 30: ldc2_w -5051549218772182048
      // 33: lload 4
      // 35: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: getfield a/UA.k Ljava/util/List;
      // 3f: aload 0
      // 40: getfield a/UA.s La/AG;
      // 43: invokevirtual a/AG.C ()La/pD;
      // 46: aload 0
      // 47: getfield a/UA.s La/AG;
      // 4a: invokevirtual a/AG.C ()La/pD;
      // 4d: aload 0
      // 4e: getfield a/UA.E La/AQ;
      // 51: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 54: checkcast java/lang/Boolean
      // 57: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5a: bipush 1
      // 5b: invokestatic a/BW.Y (Ljava/util/List;La/pD;La/pD;ZZ)V
      // 5e: aload 0
      // 5f: getfield a/UA.a Ljava/util/List;
      // 62: aload 0
      // 63: getfield a/UA.w La/AG;
      // 66: invokevirtual a/AG.C ()La/pD;
      // 69: aload 0
      // 6a: getfield a/UA.w La/AG;
      // 6d: invokevirtual a/AG.C ()La/pD;
      // 70: aload 0
      // 71: getfield a/UA.E La/AQ;
      // 74: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 77: checkcast java/lang/Boolean
      // 7a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 7d: bipush 1
      // 7e: invokestatic a/BW.Y (Ljava/util/List;La/pD;La/pD;ZZ)V
      // 81: return
      // try (8 -> 13): 14 java/lang/MatchException
      // try (11 -> 19): 19 java/lang/MatchException
   }

   private void Z(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/UA.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 12872123965776
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 35061435167339
      // 01e: lxor
      // 01f: lstore 6
      // 021: pop2
      // 022: aload 0
      // 023: getfield a/UA.k Ljava/util/List;
      // 026: invokeinterface java/util/List.clear ()V 1
      // 02b: ldc2_w 1862222386584612522
      // 02e: lload 2
      // 02f: invokedynamic ¥ (JJ)Ljava/lang/String; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: aload 0
      // 035: getfield a/UA.a Ljava/util/List;
      // 038: invokeinterface java/util/List.clear ()V 1
      // 03d: getstatic a/an.L La/mx;
      // 040: invokeinterface a/mx.B ()La/z1; 1
      // 045: invokeinterface a/z1.f ()La/mz; 1
      // 04a: astore 9
      // 04c: astore 8
      // 04e: aload 0
      // 04f: getfield a/UA.G La/bN;
      // 052: invokevirtual a/bN.f ()Ljava/lang/Object;
      // 055: checkcast java/lang/Double
      // 058: invokevirtual java/lang/Double.doubleValue ()D
      // 05b: aload 0
      // 05c: getfield a/UA.G La/bN;
      // 05f: invokevirtual a/bN.f ()Ljava/lang/Object;
      // 062: checkcast java/lang/Double
      // 065: invokevirtual java/lang/Double.doubleValue ()D
      // 068: dmul
      // 069: dstore 10
      // 06b: aload 0
      // 06c: getfield a/UA.R La/bN;
      // 06f: invokevirtual a/bN.c ()I
      // 072: istore 12
      // 074: aload 0
      // 075: getfield a/UA.I La/CQ;
      // 078: invokevirtual a/CQ.M ()Ljava/util/Collection;
      // 07b: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 080: astore 13
      // 082: aload 13
      // 084: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 089: ifeq 1d4
      // 08c: aload 13
      // 08e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 093: checkcast java/util/List
      // 096: astore 14
      // 098: aload 14
      // 09a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 09f: astore 15
      // 0a1: aload 15
      // 0a3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a8: ifeq 1c9
      // 0ab: aload 15
      // 0ad: aload 8
      // 0af: ifnonnull 084
      // 0b2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b7: checkcast a/vh
      // 0ba: astore 16
      // 0bc: lload 2
      // 0bd: lconst_1
      // 0be: lcmp
      // 0bf: ifle 098
      // 0c2: aload 0
      // 0c3: aload 16
      // 0c5: lload 4
      // 0c7: bipush 2
      // 0c8: anewarray 327
      // 0cb: dup_x2
      // 0cc: dup_x2
      // 0cd: pop
      // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d1: bipush 1
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: bipush 0
      // 0d7: swap
      // 0d8: aastore
      // 0d9: invokevirtual a/UA.K ([Ljava/lang/Object;)Z
      // 0dc: aload 8
      // 0de: ifnonnull 110
      // 0e1: ifeq 0a1
      // 0e4: goto 0f1
      // 0e7: ldc2_w 1861987605266840530
      // 0ea: lload 2
      // 0eb: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 16
      // 0f3: lload 2
      // 0f4: lconst_0
      // 0f5: lcmp
      // 0f6: ifle 115
      // 0f9: aload 8
      // 0fb: ifnonnull 115
      // 0fe: iload 12
      // 100: invokevirtual a/vh.Q (I)Z
      // 103: goto 110
      // 106: ldc2_w 1861987605266840530
      // 109: lload 2
      // 10a: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: ifeq 0a1
      // 113: aload 16
      // 115: aload 8
      // 117: ifnonnull 14f
      // 11a: aload 0
      // 11b: getfield a/UA.Z La/bJ;
      // 11e: invokevirtual a/bJ.n ()D
      // 121: aload 0
      // 122: getfield a/UA.Z La/bJ;
      // 125: invokevirtual a/bJ.O ()D
      // 128: invokevirtual a/vh.b (DD)Z
      // 12b: ifne 14d
      // 12e: goto 13b
      // 131: ldc2_w 1861987605266840530
      // 134: lload 2
      // 135: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 8
      // 13d: ifnull 0a1
      // 140: goto 14d
      // 143: ldc2_w 1861987605266840530
      // 146: lload 2
      // 147: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 16
      // 14f: invokevirtual a/vh.I ()La/W5;
      // 152: astore 17
      // 154: aload 17
      // 156: aload 9
      // 158: invokevirtual a/W5.h (La/mz;)D
      // 15b: dload 10
      // 15d: dcmpl
      // 15e: lload 2
      // 15f: lconst_0
      // 160: lcmp
      // 161: ifle 1a4
      // 164: aload 8
      // 166: ifnonnull 1a4
      // 169: ifle 18b
      // 16c: goto 179
      // 16f: ldc2_w 1861987605266840530
      // 172: lload 2
      // 173: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: aload 8
      // 17b: ifnull 0a1
      // 17e: goto 18b
      // 181: ldc2_w 1861987605266840530
      // 184: lload 2
      // 185: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: lload 6
      // 18d: aload 16
      // 18f: bipush 2
      // 190: anewarray 327
      // 193: dup_x1
      // 194: swap
      // 195: bipush 1
      // 196: swap
      // 197: aastore
      // 198: dup_x2
      // 199: dup_x2
      // 19a: pop
      // 19b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19e: bipush 0
      // 19f: swap
      // 1a0: aastore
      // 1a1: invokestatic a/UA.N ([Ljava/lang/Object;)Z
      // 1a4: ifeq 1b8
      // 1a7: aload 0
      // 1a8: getfield a/UA.k Ljava/util/List;
      // 1ab: goto 1bc
      // 1ae: ldc2_w 1861987605266840530
      // 1b1: lload 2
      // 1b2: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/UA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: aload 0
      // 1b9: getfield a/UA.a Ljava/util/List;
      // 1bc: aload 17
      // 1be: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1c3: pop
      // 1c4: aload 8
      // 1c6: ifnull 0a1
      // 1c9: lload 2
      // 1ca: lconst_1
      // 1cb: lcmp
      // 1cc: iflt 1d4
      // 1cf: aload 8
      // 1d1: ifnull 082
      // 1d4: return
      // try (77 -> 101): 102 java/lang/MatchException
      // try (106 -> 115): 116 java/lang/MatchException
      // try (122 -> 132): 133 java/lang/MatchException
      // try (124 -> 139): 140 java/lang/MatchException
      // try (147 -> 159): 160 java/lang/MatchException
      // try (158 -> 166): 167 java/lang/MatchException
      // try (188 -> 192): 192 java/lang/MatchException
   }

   private boolean K(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = b ^ var3;

      try {
         switch (aL.c[((vh)var1[0]).Td().ordinal()]) {
            case 1:
               return this.A.P();
            case 2:
               return this.p.P();
            case 3:
               return this.r.P();
            case 4:
               return this.j.P();
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var5) {
         throw b<"¥">(var5, -9209228077552262601L, var3);
      }
   }

   private static boolean N(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = b ^ var2;

      try {
         switch (aL.c[((vh)var0[1]).Td().ordinal()]) {
            case 1:
            case 2:
               return true;
            case 3:
            case 4:
               return false;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var4) {
         throw b<"¥">(var4, -7851696589613387508L, var2);
      }
   }

   static {
      a();
      long var11 = b ^ 55825373714600L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("º7Vþ\u0012+õÁ".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      c = var22;
      g = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[35];
      int var3 = 0;
      String var4 = "\u0011P>dCé¾©\u0091»,F\u001b×øÃc\"J¾±\u001a¸3ï+`4ËAorÔg\u0095\"\u0011\u0011orê\u0096\u001eÓ$@Û¨\u001bÜ\u000f\u008e\u0015.Y`Å`\u009eãe:½¿\u008c\u001c\u0014¾r\u0098\u009a\u0086\u000e9b\u0095ë èËDr£\fHè\u0083Âyußm¸;E\u009dû²Ô|ÄpD\u0081æ|üè3Ú\u0012·Ç\u0099\u008a¹#Asò<oë\u0094\u0092ó #î¼\u0011¿æ\u0005fD\t\u008a\u0091*å¯\\\u0091\u00adÁ\u0092®ù¬ªºÑ\u0001¦¿\\S}Àâ¤Ooö\u0089NÙ\u009f\u0080M\u0099\fC\u007f\u0081e_AíZ\u009bú\u000eU\u009fÃ¹+M\u0018\u0095Â\u001a%:a\u0006Èt\u000eíÐ©\u0005\u0017ÿ\u0095\u0089ÜD\u0082\u001dÜ\u0082«\u0006A\u000f\u0092^\u009f@\u008d\u001aýéÛ>§FÝä×n«\u0096\u0006´¼\nÄ[\u0001]·¹:úÿðR%óÍ\r\r.\u001f\u0010 ü\u0088\u001d";
      int var5 = "\u0011P>dCé¾©\u0091»,F\u001b×øÃc\"J¾±\u001a¸3ï+`4ËAorÔg\u0095\"\u0011\u0011orê\u0096\u001eÓ$@Û¨\u001bÜ\u000f\u008e\u0015.Y`Å`\u009eãe:½¿\u008c\u001c\u0014¾r\u0098\u009a\u0086\u000e9b\u0095ë èËDr£\fHè\u0083Âyußm¸;E\u009dû²Ô|ÄpD\u0081æ|üè3Ú\u0012·Ç\u0099\u008a¹#Asò<oë\u0094\u0092ó #î¼\u0011¿æ\u0005fD\t\u008a\u0091*å¯\\\u0091\u00adÁ\u0092®ù¬ªºÑ\u0001¦¿\\S}Àâ¤Ooö\u0089NÙ\u009f\u0080M\u0099\fC\u007f\u0081e_AíZ\u009bú\u000eU\u009fÃ¹+M\u0018\u0095Â\u001a%:a\u0006Èt\u000eíÐ©\u0005\u0017ÿ\u0095\u0089ÜD\u0082\u001dÜ\u0082«\u0006A\u000f\u0092^\u009f@\u008d\u001aýéÛ>§FÝä×n«\u0096\u0006´¼\nÄ[\u0001]·¹:úÿðR%óÍ\r\r.\u001f\u0010 ü\u0088\u001d"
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
                     d = var6;
                     f = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "Dùæ\u0099¸õ\u0095~a_,Ã>=*¤";
                  var5 = "Dùæ\u0099¸õ\u0095~a_,Ã>=*¤".length();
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

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16788;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UA", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/UA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      }

      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 4;
         case 1 -> 7;
         case 2 -> 37;
         case 3 -> 10;
         case 4 -> 51;
         case 5 -> 40;
         case 6 -> 54;
         case 7 -> 31;
         case 8 -> 25;
         case 9 -> 45;
         case 10 -> 0;
         case 11 -> 29;
         case 12 -> 50;
         case 13 -> 60;
         case 14 -> 26;
         case 15 -> 23;
         case 16 -> 32;
         case 17 -> 55;
         case 18 -> 46;
         case 19 -> 19;
         case 20 -> 1;
         case 21 -> 52;
         case 22 -> 49;
         case 23 -> 21;
         case 24 -> 28;
         case 25 -> 5;
         case 26 -> 22;
         case 27 -> 12;
         case 28 -> 56;
         case 29 -> 35;
         case 30 -> 6;
         case 31 -> 61;
         case 32 -> 39;
         case 33 -> 58;
         case 34 -> 34;
         case 35 -> 44;
         case 36 -> 36;
         case 37 -> 57;
         case 38 -> 41;
         case 39 -> 53;
         case 40 -> 20;
         case 41 -> 48;
         case 42 -> 63;
         case 43 -> 17;
         case 44 -> 18;
         case 45 -> 30;
         case 46 -> 2;
         case 47 -> 9;
         case 48 -> 13;
         case 49 -> 43;
         case 50 -> 15;
         case 51 -> 38;
         case 52 -> 59;
         case 53 -> 24;
         case 54 -> 11;
         case 55 -> 42;
         case 56 -> 3;
         case 57 -> 14;
         case 58 -> 16;
         case 59 -> 62;
         case 60 -> 33;
         case 61 -> 47;
         case 62 -> 27;
         default -> 8;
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

      n[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      l[0] = "m\t\u0010R";
      l[1] = "+V\u00176S\u0002 Y\u0006y0\u000f5T\t\u0012\u0005\r$G\u0015>\u0012\u0000";
      l[2] = "Q \ty";
      l[3] = "\u0010\u001c<\u001eX\\\u001b\u0013-Q%D\b\u0014$\u0018";
      l[4] = "ZS^dr}Q\\O+\u0013sZWKq";
      l[5] = "G[:\u001eZ\n\u0017L/\u007f^w\u0014\r4\u0004F\u0010\\\\'\u00117N\u0015J0\u000eP\u0006DY%\u007f";
      l[6] = "c)7\t#8h`=\nJ9Y+2\u001328'k3\u001d,X";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4], false, UA.class.getClassLoader());
            l[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = n[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            l[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  l[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(302496080594884L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = n[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            l[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(302496080594884L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  l[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(302496080594884L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 237 && var8 != 211 && var8 != 202 && var8 != 244) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/UA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
