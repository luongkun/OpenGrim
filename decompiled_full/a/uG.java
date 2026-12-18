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

public class uG extends xC implements F5 {
   private final AB a;
   private final bN A;
   private final bN J;
   private final bN F;
   private final Aa d;
   private final bN z;
   private final bN Z;
   private final AR R;
   private final AG g;
   private final jO E;
   private final CNw S;
   private final List<iL> n;
   private final Map<CEs, mz> w;
   private static final long b = odd.MB(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap f;
   private static final Map h = new HashMap(13);
   private static final long[] j;
   private static final ConcurrentMap k;
   private static final Map l;
   private static final Object[] o = new Object[7];
   private static final String[] p = new String[7];

   public uG() {
      long var1 = b ^ 37946013924558L;
      super(eu.B(b<"p">(4175, 448088745134735965L ^ var1), false, zO.Z));
      this.a = new AB(this).U(true).G(true).I(true).p(true);
      int[] var10004 = new int[b<"p">(30554, 3499221203239445829L ^ var1)];
      var10004[0] = b<"p">(9705, 1879388377188431859L ^ var1);
      var10004[1] = b<"p">(18977, 975937259963652135L ^ var1);
      var10004[2] = b<"p">(11325, 510426532185865789L ^ var1);
      var10004[3] = b<"p">(1922, 583673144007939478L ^ var1);
      var10004[4] = b<"p">(14844, 8817961222965095413L ^ var1);
      var10004[5] = b<"p">(13306, 2331469472043852247L ^ var1);
      this.A = new bN(this, N9.N(var10004)).N(0.1).j(0.5).B(5.0).F(1.5).P(a<"a">(11796, 5771528494781992178L ^ var1));
      var10004 = new int[b<"p">(32488, 5028211493776623L ^ var1)];
      var10004[0] = b<"p">(28146, 8794810951715438563L ^ var1);
      var10004[1] = b<"p">(6832, 1588798298527844504L ^ var1);
      var10004[2] = b<"p">(24890, 2876651711372931897L ^ var1);
      var10004[3] = b<"p">(4888, 4625007476293091597L ^ var1);
      var10004[4] = b<"p">(20815, 2931028810273915740L ^ var1);
      var10004[5] = b<"p">(29225, 6011839599357927426L ^ var1);
      var10004[b<"p">(30554, 3499221203239445829L ^ var1)] = b<"p">(4888, 4625007476293091597L ^ var1);
      var10004[b<"p">(24244, 2291439851654679743L ^ var1)] = b<"p">(1922, 583673144007939478L ^ var1);
      var10004[b<"p">(25447, 8798995018813550960L ^ var1)] = b<"p">(16523, 2130959587243692675L ^ var1);
      var10004[b<"p">(29300, 2199161123948306525L ^ var1)] = b<"p">(20107, 514030429541801109L ^ var1);
      var10004[b<"p">(2578, 2694961652722554895L ^ var1)] = b<"p">(13482, 7129678537296275077L ^ var1);
      this.J = new bN(this, N9.N(var10004)).N(0.05).j(0.05).B(2.0).F(0.35).P(a<"a">(11796, 5771528494781992178L ^ var1));
      var10004 = new int[b<"p">(19341, 2113925003235301789L ^ var1)];
      var10004[0] = b<"p">(9705, 1879388377188431859L ^ var1);
      var10004[1] = b<"p">(1922, 583673144007939478L ^ var1);
      var10004[2] = b<"p">(1438, 6133261402500585350L ^ var1);
      var10004[3] = b<"p">(16523, 2130959587243692675L ^ var1);
      var10004[4] = b<"p">(20815, 2931028810273915740L ^ var1);
      var10004[5] = b<"p">(9344, 81518091919914629L ^ var1);
      var10004[b<"p">(30554, 3499221203239445829L ^ var1)] = b<"p">(20107, 514030429541801109L ^ var1);
      var10004[b<"p">(24244, 2291439851654679743L ^ var1)] = b<"p">(1922, 583673144007939478L ^ var1);
      var10004[b<"p">(25447, 8798995018813550960L ^ var1)] = b<"p">(19949, 8803170398793310145L ^ var1);
      var10004[b<"p">(29300, 2199161123948306525L ^ var1)] = b<"p">(31055, 1120176760056294210L ^ var1);
      var10004[b<"p">(2578, 2694961652722554895L ^ var1)] = b<"p">(1438, 6133261402500585350L ^ var1);
      var10004[b<"p">(32488, 5028211493776623L ^ var1)] = b<"p">(4888, 4625007476293091597L ^ var1);
      var10004[b<"p">(2671, 5614354898501720129L ^ var1)] = b<"p">(13306, 2331469472043852247L ^ var1);
      var10004[b<"p">(7851, 6918506808135371943L ^ var1)] = b<"p">(13306, 2331469472043852247L ^ var1);
      this.F = new bN(this, N9.N(var10004)).N(0.01).j(0.01).B(0.5).F(0.12);
      this.d = new Aa(this);
      var10004 = new int[b<"p">(30554, 3499221203239445829L ^ var1)];
      var10004[0] = b<"p">(4716, 3658409528652709986L ^ var1);
      var10004[1] = b<"p">(32677, 4920314658204954046L ^ var1);
      var10004[2] = b<"p">(4791, 4453920900105355443L ^ var1);
      var10004[3] = b<"p">(18977, 975937259963652135L ^ var1);
      var10004[4] = b<"p">(1438, 6133261402500585350L ^ var1);
      var10004[5] = b<"p">(11325, 510426532185865789L ^ var1);
      this.z = new bN(this, N9.N(var10004)).N(25.0).j(100.0).B(1500.0).F(600.0).P(a<"a">(24047, 1858019725067550472L ^ var1));
      this.Z = new bN(
            this,
            N9.N(
               new int[]{
                  b<"p">(24022, 8000452065890340825L ^ var1),
                  b<"p">(18977, 975937259963652135L ^ var1),
                  b<"p">(11325, 510426532185865789L ^ var1),
                  b<"p">(4888, 4625007476293091597L ^ var1)
               }
            )
         )
         .N(25.0)
         .j(100.0)
         .B(2000.0)
         .F(700.0)
         .P(a<"a">(24047, 1858019725067550472L ^ var1));
      this.R = new AR(this, () -> false);
      var10004 = new int[b<"p">(2671, 5614354898501720129L ^ var1)];
      var10004[0] = b<"p">(10495, 6552486236723182310L ^ var1);
      var10004[1] = b<"p">(1922, 583673144007939478L ^ var1);
      var10004[2] = b<"p">(28266, 3007276923984329846L ^ var1);
      var10004[3] = b<"p">(19949, 8803170398793310145L ^ var1);
      var10004[4] = b<"p">(13111, 3014040686990123317L ^ var1);
      var10004[5] = b<"p">(4888, 4625007476293091597L ^ var1);
      var10004[b<"p">(30554, 3499221203239445829L ^ var1)] = b<"p">(20815, 2931028810273915740L ^ var1);
      var10004[b<"p">(24244, 2291439851654679743L ^ var1)] = b<"p">(10495, 6552486236723182310L ^ var1);
      var10004[b<"p">(25447, 8798995018813550960L ^ var1)] = b<"p">(6832, 1588798298527844504L ^ var1);
      var10004[b<"p">(29300, 2199161123948306525L ^ var1)] = b<"p">(13111, 3014040686990123317L ^ var1);
      var10004[b<"p">(2578, 2694961652722554895L ^ var1)] = b<"p">(6832, 1588798298527844504L ^ var1);
      var10004[b<"p">(32488, 5028211493776623L ^ var1)] = b<"p">(28266, 3007276923984329846L ^ var1);
      this.g = new AG(this, N9.N(var10004)).Y(_P.y().e().z());
      this.E = new jO();
      this.S = new CNw(od.L);
      this.n = new ArrayList<>();
      this.w = new HashMap<>();
      this.a.T().A(true);
   }

   @Override
   public void W() {
      super.W();
      this.w(new Object[0]);
   }

   @EventHandler
   public void T(Yr var1) {
      this.w(new Object[0]);
   }

   @EventHandler
   public void j(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/uG.b J
      // 003: ldc2_w 139618339391875
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 75448116350112
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -3930525941137279545
      // 014: lload 2
      // 015: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: aload 0
      // 01d: invokevirtual a/uG.k ()Z
      // 020: ifne 02e
      // 023: return
      // 024: ldc2_w -3930781964539319381
      // 027: lload 2
      // 028: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: athrow
      // 02e: invokestatic a/cB.u ()La/J;
      // 031: astore 7
      // 033: aload 0
      // 034: getfield a/uG.w Ljava/util/Map;
      // 037: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
      // 03c: aload 7
      // 03e: lload 4
      // 040: invokedynamic test (La/J;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/uG.lambda$onTick$0 (La/J;JLa/CEs;)Z, (La/CEs;)Z ]
      // 045: invokeinterface java/util/Set.removeIf (Ljava/util/function/Predicate;)Z 2
      // 04a: pop
      // 04b: getstatic a/an.L La/mx;
      // 04e: invokeinterface a/mx.j ()La/CE2; 1
      // 053: invokeinterface a/CE2.d ()Ljava/util/List; 1
      // 058: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 05d: astore 8
      // 05f: aload 8
      // 061: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 066: ifeq 169
      // 069: aload 8
      // 06b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 070: checkcast a/CEs
      // 073: astore 9
      // 075: aload 6
      // 077: ifnonnull 179
      // 07a: aload 9
      // 07c: aload 6
      // 07e: ifnonnull 0d3
      // 081: goto 08e
      // 084: ldc2_w -3930781964539319381
      // 087: lload 2
      // 088: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: invokeinterface a/CEs.S ()Z 1
      // 093: ifeq 0c8
      // 096: goto 0a3
      // 099: ldc2_w -3930781964539319381
      // 09c: lload 2
      // 09d: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: getfield a/uG.w Ljava/util/Map;
      // 0a7: aload 9
      // 0a9: aload 9
      // 0ab: invokeinterface a/CEs.f ()La/mz; 1
      // 0b0: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0b5: pop
      // 0b6: aload 6
      // 0b8: ifnull 05f
      // 0bb: goto 0c8
      // 0be: ldc2_w -3930781964539319381
      // 0c1: lload 2
      // 0c2: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: getfield a/uG.w Ljava/util/Map;
      // 0cc: aload 9
      // 0ce: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0d3: checkcast a/mz
      // 0d6: astore 10
      // 0d8: aload 10
      // 0da: ifnull 05f
      // 0dd: aload 9
      // 0df: invokeinterface a/CEs.a ()D 1
      // 0e4: aload 10
      // 0e6: getfield a/mz.W D
      // 0e9: dsub
      // 0ea: ldc2_w 0.10000000149011612
      // 0ed: dcmpg
      // 0ee: ifgt 103
      // 0f1: aload 6
      // 0f3: ifnull 05f
      // 0f6: goto 103
      // 0f9: ldc2_w -3930781964539319381
      // 0fc: lload 2
      // 0fd: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 7
      // 105: aload 9
      // 107: invokevirtual a/J.j (La/SI;)La/O3;
      // 10a: astore 11
      // 10c: aload 11
      // 10e: ifnull 164
      // 111: aload 0
      // 112: aload 6
      // 114: ifnonnull 14a
      // 117: goto 124
      // 11a: ldc2_w -3930781964539319381
      // 11d: lload 2
      // 11e: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: getfield a/uG.a La/AB;
      // 127: aload 11
      // 129: invokevirtual a/AB.f (La/O3;)Z
      // 12c: ifeq 164
      // 12f: goto 13c
      // 132: ldc2_w -3930781964539319381
      // 135: lload 2
      // 136: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: aload 0
      // 13d: goto 14a
      // 140: ldc2_w -3930781964539319381
      // 143: lload 2
      // 144: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: getfield a/uG.n Ljava/util/List;
      // 14d: new a/iL
      // 150: dup
      // 151: aload 10
      // 153: dconst_0
      // 154: ldc2_w 0.01
      // 157: dconst_0
      // 158: invokevirtual a/mz.x (DDD)La/mz;
      // 15b: invokespecial a/iL.<init> (La/mz;)V
      // 15e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 163: pop
      // 164: aload 6
      // 166: ifnull 05f
      // 169: aload 0
      // 16a: getfield a/uG.n Ljava/util/List;
      // 16d: aload 0
      // 16e: invokedynamic test (La/uG;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/uG.lambda$onTick$1 (La/iL;)Z, (La/iL;)Z ]
      // 173: invokeinterface java/util/List.removeIf (Ljava/util/function/Predicate;)Z 2
      // 178: pop
      // 179: return
      // try (14 -> 18): 18 a/Pl
      // try (44 -> 49): 50 a/Pl
      // try (46 -> 56): 57 a/Pl
      // try (54 -> 70): 71 a/Pl
      // try (83 -> 93): 94 a/Pl
      // try (102 -> 107): 108 a/Pl
      // try (104 -> 116): 117 a/Pl
      // try (112 -> 122): 123 a/Pl
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.R;
         }
      } catch (Pl var2) {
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
      // 000: getstatic a/uG.b J
      // 003: ldc2_w 56007587821845
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 76787622499577
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w -5051425316779883183
      // 016: lload 4
      // 018: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: astore 8
      // 01f: aload 0
      // 020: invokevirtual a/uG.k ()Z
      // 023: dup
      // 024: istore 14
      // 026: aload 8
      // 028: ifnonnull 073
      // 02b: ifeq 054
      // 02e: goto 03c
      // 031: ldc2_w -5051558108980487363
      // 034: lload 4
      // 036: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: iload 14
      // 03e: sipush 12034
      // 041: ldc2_w 8376444471292213491
      // 044: lload 4
      // 046: lxor
      // 047: invokedynamic p (IJ)I bsm=a/uG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: ixor
      // 04d: istore 15
      // 04f: aload 8
      // 051: ifnull 24c
      // 054: iload 14
      // 056: sipush 7666
      // 059: ldc2_w 7239494221103106623
      // 05c: lload 4
      // 05e: lxor
      // 05f: invokedynamic p (IJ)I bsm=a/uG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ixor
      // 065: goto 073
      // 068: ldc2_w -5051558108980487363
      // 06b: lload 4
      // 06d: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: istore 15
      // 075: aload 8
      // 077: ifnull 24c
      // 07a: aload 0
      // 07b: getfield a/uG.n Ljava/util/List;
      // 07e: invokeinterface java/util/List.isEmpty ()Z 1
      // 083: dup
      // 084: aload 8
      // 086: ifnonnull 0d2
      // 089: goto 097
      // 08c: ldc2_w -5051558108980487363
      // 08f: lload 4
      // 091: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: istore 14
      // 099: ifeq 0b4
      // 09c: iload 14
      // 09e: sipush 13862
      // 0a1: ldc2_w 7755610291429122556
      // 0a4: lload 4
      // 0a6: lxor
      // 0a7: invokedynamic p (IJ)I bsm=a/uG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ixor
      // 0ad: istore 15
      // 0af: aload 8
      // 0b1: ifnull 24c
      // 0b4: iload 14
      // 0b6: sipush 31425
      // 0b9: ldc2_w 5652542839245991184
      // 0bc: lload 4
      // 0be: lxor
      // 0bf: invokedynamic p (IJ)I bsm=a/uG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: goto 0d2
      // 0c7: ldc2_w -5051558108980487363
      // 0ca: lload 4
      // 0cc: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: ixor
      // 0d3: istore 15
      // 0d5: aload 8
      // 0d7: ifnull 24c
      // 0da: return
      // 0db: aload 0
      // 0dc: getfield a/uG.g La/AG;
      // 0df: invokevirtual a/AG.C ()La/pD;
      // 0e2: invokestatic a/C0b.k (La/pD;)La/od;
      // 0e5: invokevirtual a/od.m ()I
      // 0e8: istore 9
      // 0ea: new java/util/ArrayList
      // 0ed: dup
      // 0ee: aload 0
      // 0ef: getfield a/uG.n Ljava/util/List;
      // 0f2: invokeinterface java/util/List.size ()I 1
      // 0f7: invokespecial java/util/ArrayList.<init> (I)V
      // 0fa: astore 10
      // 0fc: aload 0
      // 0fd: getfield a/uG.n Ljava/util/List;
      // 100: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 105: astore 11
      // 107: aload 11
      // 109: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 10e: ifeq 16a
      // 111: aload 11
      // 113: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 118: checkcast a/iL
      // 11b: astore 12
      // 11d: aload 8
      // 11f: ifnonnull 180
      // 122: aload 0
      // 123: aload 12
      // 125: lload 6
      // 127: iload 9
      // 129: bipush 3
      // 12a: anewarray 346
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: bipush 2
      // 133: swap
      // 134: aastore
      // 135: dup_x2
      // 136: dup_x2
      // 137: pop
      // 138: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13b: bipush 1
      // 13c: swap
      // 13d: aastore
      // 13e: dup_x1
      // 13f: swap
      // 140: bipush 0
      // 141: swap
      // 142: aastore
      // 143: invokevirtual a/uG.J ([Ljava/lang/Object;)La/vK;
      // 146: astore 13
      // 148: aload 13
      // 14a: ifnull 165
      // 14d: aload 10
      // 14f: aload 13
      // 151: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 156: pop
      // 157: goto 165
      // 15a: ldc2_w -5051558108980487363
      // 15d: lload 4
      // 15f: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: aload 8
      // 167: ifnull 107
      // 16a: aload 10
      // 16c: invokeinterface java/util/List.isEmpty ()Z 1
      // 171: ifeq 180
      // 174: return
      // 175: ldc2_w -5051558108980487363
      // 178: lload 4
      // 17a: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: aload 0
      // 181: getfield a/uG.d La/Aa;
      // 184: invokevirtual a/Aa.H ()La/F6;
      // 187: astore 11
      // 189: aload 8
      // 18b: aload 0
      // 18c: getfield a/uG.g La/AG;
      // 18f: invokevirtual a/AG.C ()La/pD;
      // 192: astore 12
      // 194: aload 0
      // 195: getfield a/uG.S La/CNw;
      // 198: aload 12
      // 19a: invokevirtual a/CNw.D (La/pD;)V
      // 19d: ifnonnull 1f5
      // 1a0: aload 0
      // 1a1: getfield a/uG.R La/AR;
      // 1a4: invokevirtual a/AR.F ()Z
      // 1a7: ifne 1d9
      // 1aa: goto 1b8
      // 1ad: ldc2_w -5051558108980487363
      // 1b0: lload 4
      // 1b2: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: aload 10
      // 1ba: aload 11
      // 1bc: aload 0
      // 1bd: getfield a/uG.S La/CNw;
      // 1c0: getstatic a/f_.o La/f_;
      // 1c3: invokestatic a/CFu.m (Ljava/util/List;La/F6;La/CNw;La/f_;)V
      // 1c6: aload 8
      // 1c8: ifnull 24b
      // 1cb: goto 1d9
      // 1ce: ldc2_w -5051558108980487363
      // 1d1: lload 4
      // 1d3: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: aload 10
      // 1db: aload 11
      // 1dd: aload 0
      // 1de: getfield a/uG.S La/CNw;
      // 1e1: getstatic a/f_.P La/f_;
      // 1e4: invokestatic a/CFu.m (Ljava/util/List;La/F6;La/CNw;La/f_;)V
      // 1e7: goto 1f5
      // 1ea: ldc2_w -5051558108980487363
      // 1ed: lload 4
      // 1ef: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: aload 0
      // 1f6: getfield a/uG.R La/AR;
      // 1f9: invokevirtual a/AR.G ()La/BT;
      // 1fc: astore 13
      // 1fe: aload 0
      // 1ff: getfield a/uG.E La/jO;
      // 202: aload 13
      // 204: invokevirtual a/BT.j ()La/bN;
      // 207: invokevirtual a/bN.O ()F
      // 20a: invokevirtual a/jO.r (F)La/jO;
      // 20d: aload 0
      // 20e: getfield a/uG.R La/AR;
      // 211: aload 12
      // 213: invokevirtual a/AR.j (La/pD;)La/pD;
      // 216: invokevirtual a/jO.I (La/pD;)La/jO;
      // 219: aload 13
      // 21b: invokevirtual a/BT.R ()La/bN;
      // 21e: invokevirtual a/bN.O ()F
      // 221: invokevirtual a/jO.x (F)La/jO;
      // 224: aload 13
      // 226: invokevirtual a/BT.F ()La/bN;
      // 229: invokevirtual a/bN.c ()I
      // 22c: invokevirtual a/jO.w (I)La/jO;
      // 22f: pop
      // 230: invokestatic a/ia.N ()La/ia;
      // 233: invokeinterface a/ia.z ()La/CEv; 1
      // 238: aload 0
      // 239: getfield a/uG.E La/jO;
      // 23c: aload 0
      // 23d: aload 10
      // 23f: aload 11
      // 241: invokedynamic run (La/uG;Ljava/util/List;La/F6;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/uG.lambda$submit$0 (Ljava/util/List;La/F6;)V, ()V ]
      // 246: invokeinterface a/CEv.Y (La/jO;Ljava/lang/Runnable;)V 3
      // 24b: return
      // 24c: iload 15
      // 24e: iload 14
      // 250: ixor
      // 251: sipush 31425
      // 254: ldc2_w 5652542839245991184
      // 257: lload 4
      // 259: lxor
      // 25a: invokedynamic p (IJ)I bsm=a/uG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: ixor
      // 260: tableswitch 32 0 3 -389 -390 -486 -390
      // 280: aconst_null
      // 281: athrow
      // try (18 -> 21): 22 a/Pl
      // try (34 -> 43): 44 a/Pl
      // try (49 -> 57): 58 a/Pl
      // try (72 -> 80): 81 a/Pl
      // try (142 -> 148): 149 a/Pl
      // try (155 -> 159): 159 a/Pl
      // try (172 -> 181): 182 a/Pl
      // try (177 -> 194): 195 a/Pl
      // try (186 -> 205): 206 a/Pl
   }

   private vK J(Object[] param1) {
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
      // 004: checkcast a/iL
      // 007: astore 3
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: pop
      // 014: getstatic a/uG.b J
      // 017: lload 4
      // 019: lxor
      // 01a: lstore 4
      // 01c: ldc2_w 3309551702306984281
      // 01f: lload 4
      // 021: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 3
      // 027: getfield a/iL.v La/aZ;
      // 02a: invokevirtual a/aZ.J ()J
      // 02d: lstore 7
      // 02f: aload 0
      // 030: getfield a/uG.z La/bN;
      // 033: invokevirtual a/bN.c ()I
      // 036: i2l
      // 037: lstore 9
      // 039: aload 0
      // 03a: getfield a/uG.Z La/bN;
      // 03d: invokevirtual a/bN.c ()I
      // 040: i2l
      // 041: lstore 11
      // 043: astore 6
      // 045: lload 7
      // 047: aload 6
      // 049: ifnonnull 0a4
      // 04c: lload 9
      // 04e: ldc2_w -853071702616202544
      // 051: lload 4
      // 053: lcmp
      // 054: ifge 095
      // 057: lcmp
      // 058: ifge 091
      // 05b: goto 069
      // 05e: ldc2_w 3309330331238059829
      // 061: lload 4
      // 063: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: lload 7
      // 06b: lconst_0
      // 06c: lload 4
      // 06e: lcmp
      // 06f: ifgt 096
      // 072: l2f
      // 073: lload 9
      // 075: l2f
      // 076: fdiv
      // 077: fstore 15
      // 079: aload 6
      // 07b: fconst_1
      // 07c: fconst_1
      // 07d: fload 15
      // 07f: fsub
      // 080: invokestatic a/wK.B (F)F
      // 083: fsub
      // 084: fstore 16
      // 086: fload 16
      // 088: fstore 13
      // 08a: fload 16
      // 08c: fstore 14
      // 08e: ifnull 0c5
      // 091: lload 7
      // 093: lload 9
      // 095: lsub
      // 096: goto 0a4
      // 099: ldc2_w 3309330331238059829
      // 09c: lload 4
      // 09e: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: l2f
      // 0a5: lload 11
      // 0a7: l2f
      // 0a8: fdiv
      // 0a9: fconst_0
      // 0aa: fconst_1
      // 0ab: invokestatic a/wK.v (FFF)F
      // 0ae: fstore 15
      // 0b0: fconst_1
      // 0b1: fload 15
      // 0b3: ldc_w 0.18
      // 0b6: fmul
      // 0b7: fadd
      // 0b8: fstore 13
      // 0ba: fconst_1
      // 0bb: fload 15
      // 0bd: fsub
      // 0be: fconst_1
      // 0bf: fload 15
      // 0c1: fsub
      // 0c2: fmul
      // 0c3: fstore 14
      // 0c5: fload 13
      // 0c7: lconst_0
      // 0c8: lload 4
      // 0ca: lcmp
      // 0cb: ifgt 0f8
      // 0ce: aload 6
      // 0d0: ifnonnull 0f8
      // 0d3: ldc_w 0.001
      // 0d6: fcmpg
      // 0d7: ifle 119
      // 0da: goto 0e8
      // 0dd: ldc2_w 3309330331238059829
      // 0e0: lload 4
      // 0e2: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: fload 14
      // 0ea: goto 0f8
      // 0ed: ldc2_w 3309330331238059829
      // 0f0: lload 4
      // 0f2: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 6
      // 0fa: ifnonnull 14a
      // 0fd: ldc_w 0.003
      // 100: lload 4
      // 102: lconst_1
      // 103: lcmp
      // 104: ifle 149
      // 107: fcmpg
      // 108: ifgt 126
      // 10b: goto 119
      // 10e: ldc2_w 3309330331238059829
      // 111: lload 4
      // 113: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aconst_null
      // 11a: areturn
      // 11b: ldc2_w 3309330331238059829
      // 11e: lload 4
      // 120: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/uG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: lload 7
      // 128: l2f
      // 129: aload 0
      // 12a: bipush 0
      // 12b: anewarray 346
      // 12e: invokevirtual a/uG.l ([Ljava/lang/Object;)J
      // 131: l2f
      // 132: fdiv
      // 133: fconst_0
      // 134: fconst_1
      // 135: invokestatic a/wK.v (FFF)F
      // 138: fstore 15
      // 13a: aload 0
      // 13b: getfield a/uG.F La/bN;
      // 13e: invokevirtual a/bN.O ()F
      // 141: fconst_1
      // 142: ldc_w 0.5
      // 145: fload 15
      // 147: fmul
      // 148: fsub
      // 149: fmul
      // 14a: fstore 16
      // 14c: new a/vK
      // 14f: dup
      // 150: aload 3
      // 151: getfield a/iL.H La/mz;
      // 154: aload 0
      // 155: getfield a/uG.A La/bN;
      // 158: invokevirtual a/bN.O ()F
      // 15b: fload 13
      // 15d: fmul
      // 15e: aload 0
      // 15f: getfield a/uG.J La/bN;
      // 162: invokevirtual a/bN.O ()F
      // 165: fload 13
      // 167: fmul
      // 168: fconst_1
      // 169: fload 16
      // 16b: fsub
      // 16c: fload 16
      // 16e: aload 1
      // 16f: bipush 2
      // 170: aaload
      // 171: checkcast java/lang/Integer
      // 174: invokevirtual java/lang/Integer.intValue ()I
      // 177: fload 14
      // 179: invokespecial a/vK.<init> (La/mz;FFFFIF)V
      // 17c: areturn
      // try (35 -> 45): 46 a/Pl
      // try (72 -> 76): 77 a/Pl
      // try (103 -> 113): 114 a/Pl
      // try (110 -> 119): 120 a/Pl
      // try (124 -> 133): 134 a/Pl
      // try (126 -> 140): 140 a/Pl
   }

   private long l(Object[] var1) {
      return this.z.c() + this.Z.c();
   }

   private void w(Object[] var1) {
      this.n.clear();
      this.w.clear();
   }

   static {
      a();
      long var11 = b ^ 82070721369190L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "\u0098\u0092³\u008f5K°h?ÍVÐÈ\u0010\rk\u0010Új\u0013}µ\u0014×Ù+· F\u0007¸\u001b$";
      int var19 = "\u0098\u0092³\u008f5K°h?ÍVÐÈ\u0010\rk\u0010Új\u0013}µ\u0014×Ù+· F\u0007¸\u001b$".length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            c = var20;
            f = new ConcurrentHashMap();
            l = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[40];
            int var3 = 0;
            String var4 = "°\"C)\u0014êß\u0015ëjÈè{Ob¬ý¾\u0086WjcÆÈ/\u0015õ¢\u008c\u00980 \u0096%\u001d\u001aB\u008dðª\u008a<¿Î©\u0007«¼\u0007[gj{\u0003¯\u00ad±«¬î\u0089Å¢Â\u00896\u0088B\u001af|µ½Ó\u0097Îc[\u000fßÜ\u001a\tí¿Vfö\u0007ßÜ©0s^\u00195ÏEF ð\u0088\u0019ýÆ9ñ ,[³ûÂK\u009c\u0099Ñ¸²\u00110Pògxµ^à\u0012Ù¥L\fü\u008d9²Õ \u009b¶Æï\u0011ö\\\u009bæ\u0012KÝª)\u0090Ó\u0092F_\r¥!ª\u0011Y\u001fêJI¢ï¥rl\u0012\u001cé6×ÔZnT\f7DRÕ¥¸8\u0087\u001f)\u0092\u0080X\u008b\u00840@ä\u0084?Oc<\u0097BÉ±Þ\u0096\u0002ëú\u007f\u0005\u0019\r\\Ú\fj.ðËüËD2\f=\u0018\u001cáÎ\\kõ)!L\u0094\nú\u000e_+{q3\u001aÿã\u0084{\u0005h [ôx¯D7\\´\faôÕ3\u0081y¨I\u0084ª*JûyüÜ\u0098\u009d~cû÷3\u0013û\u0090¾-àÑ\nøxG{";
            int var5 = "°\"C)\u0014êß\u0015ëjÈè{Ob¬ý¾\u0086WjcÆÈ/\u0015õ¢\u008c\u00980 \u0096%\u001d\u001aB\u008dðª\u008a<¿Î©\u0007«¼\u0007[gj{\u0003¯\u00ad±«¬î\u0089Å¢Â\u00896\u0088B\u001af|µ½Ó\u0097Îc[\u000fßÜ\u001a\tí¿Vfö\u0007ßÜ©0s^\u00195ÏEF ð\u0088\u0019ýÆ9ñ ,[³ûÂK\u009c\u0099Ñ¸²\u00110Pògxµ^à\u0012Ù¥L\fü\u008d9²Õ \u009b¶Æï\u0011ö\\\u009bæ\u0012KÝª)\u0090Ó\u0092F_\r¥!ª\u0011Y\u001fêJI¢ï¥rl\u0012\u001cé6×ÔZnT\f7DRÕ¥¸8\u0087\u001f)\u0092\u0080X\u008b\u00840@ä\u0084?Oc<\u0097BÉ±Þ\u0096\u0002ëú\u007f\u0005\u0019\r\\Ú\fj.ðËüËD2\f=\u0018\u001cáÎ\\kõ)!L\u0094\nú\u000e_+{q3\u001aÿã\u0084{\u0005h [ôx¯D7\\´\faôÕ3\u0081y¨I\u0084ª*JûyüÜ\u0098\u009d~cû÷3\u0013û\u0090¾-àÑ\nøxG{"
               .length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           j = var6;
                           k = new ConcurrentHashMap();
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "\u0006¦¡Ì½\\y~½\u0090\u0093Ép\u00adÀ>";
                        var5 = "\u0006¦¡Ì½\\y~½\u0090\u0093Ép\u00adÀ>".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
      }
   }

   private static Pl a(Pl var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24280;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = f.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])h.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/uG", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = f.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/uG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11828;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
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
      long var5 = j[var3];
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
      Object[] var9 = (Object[])l.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            l.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/uG", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = k.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/uG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      }

      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 24;
         case 1 -> 58;
         case 2 -> 16;
         case 3 -> 32;
         case 4 -> 30;
         case 5 -> 57;
         case 6 -> 33;
         case 7 -> 55;
         case 8 -> 46;
         case 9 -> 45;
         case 10 -> 39;
         case 11 -> 25;
         case 12 -> 40;
         case 13 -> 42;
         case 14 -> 11;
         case 15 -> 6;
         case 16 -> 50;
         case 17 -> 15;
         case 18 -> 60;
         case 19 -> 56;
         case 20 -> 63;
         case 21 -> 2;
         case 22 -> 8;
         case 23 -> 47;
         case 24 -> 26;
         case 25 -> 41;
         case 26 -> 19;
         case 27 -> 53;
         case 28 -> 17;
         case 29 -> 37;
         case 30 -> 27;
         case 31 -> 51;
         case 32 -> 44;
         case 33 -> 34;
         case 34 -> 1;
         case 35 -> 35;
         case 36 -> 59;
         case 37 -> 52;
         case 38 -> 10;
         case 39 -> 29;
         case 40 -> 21;
         case 41 -> 61;
         case 42 -> 20;
         case 43 -> 13;
         case 44 -> 49;
         case 45 -> 9;
         case 46 -> 38;
         case 47 -> 18;
         case 48 -> 5;
         case 49 -> 7;
         case 50 -> 54;
         case 51 -> 31;
         case 52 -> 12;
         case 53 -> 14;
         case 54 -> 48;
         case 55 -> 3;
         case 56 -> 23;
         case 57 -> 43;
         case 58 -> 28;
         case 59 -> 4;
         case 60 -> 36;
         case 61 -> 62;
         case 62 -> 22;
         default -> 0;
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

      p[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      o[0] = "e!\u0007,";
      o[1] = "N=\u001aK";
      o[2] = "tG{_";
      o[3] = "v\u007f;\u0004-q\u0003_0\u000b<>~G#\f5w\u0016";
      o[4] = "\u000fx6u}\t\u0004w':\u001c\u0007\u000f|#`";
      o[5] = "A\n.Z|GCP'fq,\u0002\\4\u001e \u0016\u0017\u00035fa\u0010\u0002\u0018u\\tO\u0003`";
      o[6] = "nd5Y?161gXMjW:m_=x6l6A6\t";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4], false, uG.class.getClassLoader());
            o[var4] = var5;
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            o[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  o[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(334196424537726L, 0L);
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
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
            o[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(334196424537726L, 0L);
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
                  o[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(334196424537726L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 194 && var8 != 'I' && var8 != 226 && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)o[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)o[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/uG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
