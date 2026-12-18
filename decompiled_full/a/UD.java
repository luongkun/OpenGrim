package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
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
import org.jspecify.annotations.Nullable;

public class UD extends xC implements F5 {
   private final AB A;
   private final AQ Z;
   private final bZ X;
   private final QU n;
   private static final long a = odd.oC(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   public UD() {
      long var1 = a ^ 90072938656165L;
      super(eu.B(a<"g">(6740, 4083299634505085479L ^ var1), false, zO.Z));
      this.A = new AB(this).G(true);
      int[] var10004 = new int[a<"g">(24986, 3011851044219849204L ^ var1)];
      var10004[0] = a<"g">(32326, 2091396213590922789L ^ var1);
      var10004[1] = a<"g">(28132, 8929754388506314137L ^ var1);
      var10004[2] = a<"g">(28240, 2029231562016917045L ^ var1);
      var10004[3] = a<"g">(6740, 4083299634505085479L ^ var1);
      var10004[4] = a<"g">(32600, 2591845710866749232L ^ var1);
      var10004[5] = a<"g">(6590, 8808205739892797906L ^ var1);
      var10004[a<"g">(12108, 4938537743119599398L ^ var1)] = a<"g">(18710, 5235772041585369446L ^ var1);
      var10004[a<"g">(23793, 5208937031746925710L ^ var1)] = a<"g">(28132, 8929754388506314137L ^ var1);
      var10004[a<"g">(18238, 3434623432893443914L ^ var1)] = a<"g">(9460, 6180311902662839425L ^ var1);
      var10004[a<"g">(11691, 8511064194531116482L ^ var1)] = a<"g">(28132, 8929754388506314137L ^ var1);
      var10004[a<"g">(30800, 8851085372962836530L ^ var1)] = a<"g">(3264, 3981825401259975868L ^ var1);
      var10004[a<"g">(32390, 7296357711921387239L ^ var1)] = a<"g">(16933, 5417507012992313923L ^ var1);
      var10004[a<"g">(5200, 8929864230910753853L ^ var1)] = a<"g">(9709, 4025423972333145474L ^ var1);
      this.Z = new AQ(this, N9.N(var10004)).A(true);
      var10004 = new int[a<"g">(12108, 4938537743119599398L ^ var1)];
      var10004[0] = a<"g">(28542, 6988832621193135884L ^ var1);
      var10004[1] = a<"g">(16973, 1082271502132783675L ^ var1);
      var10004[2] = a<"g">(16973, 1082271502132783675L ^ var1);
      var10004[3] = a<"g">(6740, 4083299634505085479L ^ var1);
      var10004[4] = a<"g">(3480, 7045977957922956783L ^ var1);
      var10004[5] = a<"g">(20729, 6247641858382182546L ^ var1);
      this.X = new bZ(this, N9.N(var10004));
      this.n = new QU(this, this.X).O();
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.u;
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
      // 000: getstatic a/UD.a J
      // 003: ldc2_w 115871064209068
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -5051428813464537917
      // 00c: lload 4
      // 00e: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 0
      // 016: invokevirtual a/UD.k ()Z
      // 019: ifne 028
      // 01c: return
      // 01d: ldc2_w -5051551582456473774
      // 020: lload 4
      // 022: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: athrow
      // 028: aload 2
      // 029: invokevirtual a/J.q ()F
      // 02c: fstore 7
      // 02e: new java/util/ArrayList
      // 031: dup
      // 032: invokespecial java/util/ArrayList.<init> ()V
      // 035: astore 8
      // 037: aload 2
      // 038: invokevirtual a/J.X ()Ljava/util/List;
      // 03b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 040: astore 9
      // 042: aload 9
      // 044: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 049: ifeq 0aa
      // 04c: aload 9
      // 04e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 053: checkcast a/O3
      // 056: astore 10
      // 058: aload 0
      // 059: getfield a/UD.A La/AB;
      // 05c: aload 10
      // 05e: invokevirtual a/AB.f (La/O3;)Z
      // 061: aload 6
      // 063: ifnull 0b1
      // 066: aload 6
      // 068: ifnull 0a4
      // 06b: goto 079
      // 06e: ldc2_w -5051551582456473774
      // 071: lload 4
      // 073: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: ifeq 0a5
      // 07c: goto 08a
      // 07f: ldc2_w -5051551582456473774
      // 082: lload 4
      // 084: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 8
      // 08c: aload 10
      // 08e: invokevirtual a/O3.S ()La/SI;
      // 091: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 096: goto 0a4
      // 099: ldc2_w -5051551582456473774
      // 09c: lload 4
      // 09e: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: pop
      // 0a5: aload 6
      // 0a7: ifnonnull 042
      // 0aa: aload 8
      // 0ac: invokeinterface java/util/List.isEmpty ()Z 1
      // 0b1: dup
      // 0b2: istore 11
      // 0b4: aload 6
      // 0b6: ifnull 101
      // 0b9: ifne 0e2
      // 0bc: goto 0ca
      // 0bf: ldc2_w -5051551582456473774
      // 0c2: lload 4
      // 0c4: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: iload 11
      // 0cc: sipush 28896
      // 0cf: ldc2_w 6353299546085760910
      // 0d2: lload 4
      // 0d4: lxor
      // 0d5: invokedynamic g (IJ)I bsm=a/UD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ixor
      // 0db: istore 12
      // 0dd: aload 6
      // 0df: ifnonnull 17f
      // 0e2: iload 11
      // 0e4: sipush 15942
      // 0e7: ldc2_w 2122801474425082159
      // 0ea: lload 4
      // 0ec: lxor
      // 0ed: invokedynamic g (IJ)I bsm=a/UD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ixor
      // 0f3: goto 101
      // 0f6: ldc2_w -5051551582456473774
      // 0f9: lload 4
      // 0fb: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: istore 12
      // 103: aload 6
      // 105: ifnonnull 17f
      // 108: aload 0
      // 109: getfield a/UD.n La/QU;
      // 10c: invokevirtual a/QU.l ()Z
      // 10f: dup
      // 110: aload 6
      // 112: ifnull 15e
      // 115: goto 123
      // 118: ldc2_w -5051551582456473774
      // 11b: lload 4
      // 11d: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: istore 11
      // 125: ifne 140
      // 128: iload 11
      // 12a: sipush 17578
      // 12d: ldc2_w 4198962547727477703
      // 130: lload 4
      // 132: lxor
      // 133: invokedynamic g (IJ)I bsm=a/UD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ixor
      // 139: istore 12
      // 13b: aload 6
      // 13d: ifnonnull 17f
      // 140: iload 11
      // 142: sipush 31605
      // 145: ldc2_w 7198169886741795853
      // 148: lload 4
      // 14a: lxor
      // 14b: invokedynamic g (IJ)I bsm=a/UD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: goto 15e
      // 153: ldc2_w -5051551582456473774
      // 156: lload 4
      // 158: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: ixor
      // 15f: istore 12
      // 161: aload 6
      // 163: ifnonnull 17f
      // 166: return
      // 167: aload 3
      // 168: aload 8
      // 16a: bipush 0
      // 16b: fload 7
      // 16d: invokevirtual a/Dw.p (Ljava/util/List;ZF)La/a9;
      // 170: astore 9
      // 172: aload 3
      // 173: aload 0
      // 174: aload 9
      // 176: invokedynamic run (La/UD;La/a9;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/UD.lambda$submit$0 (La/a9;)V, ()V ]
      // 17b: invokevirtual a/Dw.J (Ljava/lang/Runnable;)V
      // 17e: return
      // 17f: iload 12
      // 181: iload 11
      // 183: ixor
      // 184: sipush 28896
      // 187: ldc2_w 6353299546085760910
      // 18a: lload 4
      // 18c: lxor
      // 18d: invokedynamic g (IJ)I bsm=a/UD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: ixor
      // 193: tableswitch 29 0 3 -139 -45 -44 -45
      // 1b0: aconst_null
      // 1b1: athrow
      // try (8 -> 12): 12 a/Pl
      // try (34 -> 42): 43 a/Pl
      // try (40 -> 48): 49 a/Pl
      // try (47 -> 57): 58 a/Pl
      // try (69 -> 72): 73 a/Pl
      // try (85 -> 94): 95 a/Pl
      // try (100 -> 108): 109 a/Pl
      // try (123 -> 131): 132 a/Pl
   }

   @EventHandler
   public void J(Yi param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UD.a J
      // 03: ldc2_w 41077075528522
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 35657169569661
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 4901029648636578085
      // 14: lload 2
      // 15: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 1
      // 1b: invokevirtual a/Yi.l ()La/zr;
      // 1e: astore 7
      // 20: astore 6
      // 22: aload 7
      // 24: getstatic a/an.L La/mx;
      // 27: invokeinterface a/mx.B ()La/z1; 1
      // 2c: if_acmpne 56
      // 2f: aload 1
      // 30: invokevirtual a/Yi.E ()Z
      // 33: aload 6
      // 35: ifnull 70
      // 38: goto 45
      // 3b: ldc2_w 4900765938288126644
      // 3e: lload 2
      // 3f: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: ifeq 56
      // 48: goto 55
      // 4b: ldc2_w 4900765938288126644
      // 4e: lload 2
      // 4f: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: return
      // 56: aload 0
      // 57: aload 7
      // 59: lload 4
      // 5b: bipush 2
      // 5c: anewarray 305
      // 5f: dup_x2
      // 60: dup_x2
      // 61: pop
      // 62: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 65: bipush 1
      // 66: swap
      // 67: aastore
      // 68: dup_x1
      // 69: swap
      // 6a: bipush 0
      // 6b: swap
      // 6c: aastore
      // 6d: invokevirtual a/UD.M ([Ljava/lang/Object;)Z
      // 70: ifeq 85
      // 73: aload 1
      // 74: bipush 1
      // 75: invokevirtual a/Yi.e (Z)V
      // 78: goto 85
      // 7b: ldc2_w 4900765938288126644
      // 7e: lload 2
      // 7f: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: return
      // try (17 -> 25): 26 a/Pl
      // try (21 -> 31): 32 a/Pl
      // try (55 -> 59): 60 a/Pl
   }

   @EventHandler
   public void Y(YQ var1) {
      try {
         if (ia.N().z().B()) {
            var1.e(true);
         }
      } catch (Pl var2) {
         throw a(var2);
      }
   }

   public static boolean b(SI param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UD.a J
      // 03: ldc2_w 51013149374806
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 47654678984033
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 3900116481735621433
      // 13: lload 1
      // 14: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: invokestatic a/_P.w ()La/gt;
      // 1c: ldc a/UD
      // 1e: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 21: checkcast a/UD
      // 24: astore 6
      // 26: astore 5
      // 28: aload 6
      // 2a: aload 5
      // 2c: ifnull 41
      // 2f: ifnull 9f
      // 32: goto 3f
      // 35: ldc2_w 3899852976325662888
      // 38: lload 1
      // 39: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 6
      // 41: invokevirtual a/UD.L ()Z
      // 44: ifeq 9f
      // 47: aload 0
      // 48: getstatic a/an.L La/mx;
      // 4b: invokeinterface a/mx.B ()La/z1; 1
      // 50: if_acmpeq 9f
      // 53: goto 60
      // 56: ldc2_w 3899852976325662888
      // 59: lload 1
      // 5a: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 6
      // 62: aload 0
      // 63: lload 3
      // 64: bipush 2
      // 65: anewarray 305
      // 68: dup_x2
      // 69: dup_x2
      // 6a: pop
      // 6b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6e: bipush 1
      // 6f: swap
      // 70: aastore
      // 71: dup_x1
      // 72: swap
      // 73: bipush 0
      // 74: swap
      // 75: aastore
      // 76: invokevirtual a/UD.M ([Ljava/lang/Object;)Z
      // 79: aload 5
      // 7b: ifnull 9c
      // 7e: goto 8b
      // 81: ldc2_w 3899852976325662888
      // 84: lload 1
      // 85: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: ifeq 9f
      // 8e: goto 9b
      // 91: ldc2_w 3899852976325662888
      // 94: lload 1
      // 95: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: bipush 1
      // 9c: goto a0
      // 9f: bipush 0
      // a0: ireturn
      // try (19 -> 23): 24 a/Pl
      // try (29 -> 35): 36 a/Pl
      // try (31 -> 60): 61 a/Pl
      // try (40 -> 66): 67 a/Pl
   }

   private boolean M(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast a/SI
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/UD.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w -3731634058868326128
      // 1c: lload 3
      // 1d: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 2
      // 25: aload 5
      // 27: ifnull 4e
      // 2a: ifnull be
      // 2d: goto 3a
      // 30: ldc2_w -3731687212748840319
      // 33: lload 3
      // 34: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 0
      // 3b: getfield a/UD.Z La/AQ;
      // 3e: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 41: goto 4e
      // 44: ldc2_w -3731687212748840319
      // 47: lload 3
      // 48: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: checkcast java/lang/Boolean
      // 51: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 54: aload 5
      // 56: ifnull bf
      // 59: ifeq be
      // 5c: goto 69
      // 5f: ldc2_w -3731687212748840319
      // 62: lload 3
      // 63: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: invokestatic a/ia.N ()La/ia;
      // 6c: invokeinterface a/ia.z ()La/CEv; 1
      // 71: invokeinterface a/CEv.B ()Z 1
      // 76: aload 5
      // 78: ifnull bf
      // 7b: goto 88
      // 7e: ldc2_w -3731687212748840319
      // 81: lload 3
      // 82: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: ifne be
      // 8b: goto 98
      // 8e: ldc2_w -3731687212748840319
      // 91: lload 3
      // 92: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: aload 0
      // 99: invokevirtual a/UD.k ()Z
      // 9c: aload 5
      // 9e: ifnull bf
      // a1: goto ae
      // a4: ldc2_w -3731687212748840319
      // a7: lload 3
      // a8: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: ifne c0
      // b1: goto be
      // b4: ldc2_w -3731687212748840319
      // b7: lload 3
      // b8: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: bipush 0
      // bf: ireturn
      // c0: invokestatic a/cB.M ()La/J;
      // c3: aload 2
      // c4: invokevirtual a/J.j (La/SI;)La/O3;
      // c7: astore 6
      // c9: aload 6
      // cb: ifnull fd
      // ce: aload 0
      // cf: getfield a/UD.A La/AB;
      // d2: aload 6
      // d4: invokevirtual a/AB.f (La/O3;)Z
      // d7: aload 5
      // d9: ifnull fa
      // dc: goto e9
      // df: ldc2_w -3731687212748840319
      // e2: lload 3
      // e3: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e8: athrow
      // e9: ifeq fd
      // ec: goto f9
      // ef: ldc2_w -3731687212748840319
      // f2: lload 3
      // f3: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/UD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f8: athrow
      // f9: bipush 1
      // fa: goto fe
      // fd: bipush 0
      // fe: ireturn
      // try (21 -> 25): 26 a/Pl
      // try (24 -> 33): 34 a/Pl
      // try (38 -> 43): 44 a/Pl
      // try (42 -> 53): 54 a/Pl
      // try (48 -> 59): 60 a/Pl
      // try (58 -> 68): 69 a/Pl
      // try (64 -> 74): 75 a/Pl
      // try (85 -> 93): 94 a/Pl
      // try (87 -> 99): 100 a/Pl
   }

   static {
      a();
      long var0 = a ^ 94529359087202L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[27];
      int var5 = 0;
      String var6 = "®\u001c\u007f¸¶\u001d\u001dZ\u009bºÔ\u0087dï\u0091\u0017u3Q\få\u0082oæ\u0095&\u008ezvG/>V\u009e»\u0019*®Ý[½cÊi}N\bGoodG\u0080TäMÙÐ\u001a\u0089Û÷\u0085¹\r¿-\u0099\u001d¥h\u0083\u0015\u0002,\u0012ù\u0002-_\u0090â\u008c\u0011´\u0087\u0088:lkÓh\u007fþ×\u007f\u0092ÆKº\"b\u0006\u001b\u0004\u008d\u0083Ú\"<tÄ4\u0088\u001f¹ôyÐltR× ¸¡ró\u0016tI÷cè\u0015\r<rÄ#S\"v\u0002ô4ý\u0006\u000bü@.f\u008a[°fwX74\u0010£\u0003ãMmv<\u0015±«Ëm¿ây\u0096Ü\u0014\u001e\u0014».áf\u008bfº\u0083@²»X\u0092ç\u00812\u0005¼";
      int var7 = "®\u001c\u007f¸¶\u001d\u001dZ\u009bºÔ\u0087dï\u0091\u0017u3Q\få\u0082oæ\u0095&\u008ezvG/>V\u009e»\u0019*®Ý[½cÊi}N\bGoodG\u0080TäMÙÐ\u001a\u0089Û÷\u0085¹\r¿-\u0099\u001d¥h\u0083\u0015\u0002,\u0012ù\u0002-_\u0090â\u008c\u0011´\u0087\u0088:lkÓh\u007fþ×\u007f\u0092ÆKº\"b\u0006\u001b\u0004\u008d\u0083Ú\"<tÄ4\u0088\u001f¹ôyÐltR× ¸¡ró\u0016tI÷cè\u0015\r<rÄ#S\"v\u0002ô4ý\u0006\u000bü@.f\u008a[°fwX74\u0010£\u0003ãMmv<\u0015±«Ëm¿ây\u0096Ü\u0014\u001e\u0014».áf\u008bfº\u0083@²»X\u0092ç\u00812\u0005¼"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "{cÖ?KYµ\u008eëÞQLa\u001eÆ ";
                  var7 = "{cÖ?KYµ\u008eëÞQLa\u001eÆ ".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22152;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UD", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/UD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 37;
         case 2 -> 0;
         case 3 -> 9;
         case 4 -> 59;
         case 5 -> 55;
         case 6 -> 20;
         case 7 -> 48;
         case 8 -> 39;
         case 9 -> 57;
         case 10 -> 6;
         case 11 -> 40;
         case 12 -> 60;
         case 13 -> 61;
         case 14 -> 63;
         case 15 -> 3;
         case 16 -> 52;
         case 17 -> 35;
         case 18 -> 7;
         case 19 -> 26;
         case 20 -> 12;
         case 21 -> 24;
         case 22 -> 43;
         case 23 -> 5;
         case 24 -> 41;
         case 25 -> 21;
         case 26 -> 19;
         case 27 -> 51;
         case 28 -> 27;
         case 29 -> 29;
         case 30 -> 58;
         case 31 -> 44;
         case 32 -> 18;
         case 33 -> 47;
         case 34 -> 28;
         case 35 -> 31;
         case 36 -> 16;
         case 37 -> 14;
         case 38 -> 30;
         case 39 -> 10;
         case 40 -> 32;
         case 41 -> 2;
         case 42 -> 62;
         case 43 -> 34;
         case 44 -> 38;
         case 45 -> 42;
         case 46 -> 53;
         case 47 -> 49;
         case 48 -> 25;
         case 49 -> 23;
         case 50 -> 56;
         case 51 -> 45;
         case 52 -> 50;
         case 53 -> 17;
         case 54 -> 46;
         case 55 -> 1;
         case 56 -> 4;
         case 57 -> 22;
         case 58 -> 36;
         case 59 -> 8;
         case 60 -> 15;
         case 61 -> 13;
         case 62 -> 33;
         default -> 11;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "m\u001e1\u000b";
      f[1] = "ClB\u0014";
      f[2] = "\u001ela\u001a";
      f[3] = ":Y\u001dHL.Oy\u0016G]a2a\u0005@T(Z";
      f[4] = "gI\\(f|lFMg\u0007rgMI=";
      f[5] = "5:rB!To6n/))h6rN;S:?`\u0013@\u0010`uaT:Big</";
      f[6] = "V|B am\b~\u00155\u0004Wo&F)5j\r|\u0012(f\u0011";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, UD.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(348007068542355L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(348007068542355L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(348007068542355L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 219 && var8 != 'C' && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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
         throw new RuntimeException("a/UD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
