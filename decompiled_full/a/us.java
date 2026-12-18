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

public class us extends xC implements F5 {
   private static final vQ p;
   private static final vQ s;
   private final AB G;
   private final bN h;
   private final bN z;
   private final AG g;
   private final AG A;
   private final List<b3> O;
   private float J;
   private final ZE c;
   private final Le F;
   private static final long a = odd.CB(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final Object[] j = new Object[7];
   private static final String[] k = new String[7];

   public us() {
      long var1 = a ^ 24565207128517L;
      super(eu.B(a<"b">(26961, 3487530951947794646L ^ var1), false, zO.Z));
      this.G = new AB(this).U(true);
      this.h = new bN(
            this,
            N9.N(
               new int[]{
                  a<"b">(16895, 4395668756897960043L ^ var1),
                  a<"b">(12476, 5846713837494624573L ^ var1),
                  a<"b">(25881, 2388470355316192411L ^ var1),
                  a<"b">(18962, 8874272680962825099L ^ var1)
               }
            )
         )
         .N(0.1)
         .j(1.0)
         .B(10.0)
         .F(3.0);
      int[] var10004 = new int[a<"b">(835, 7943314498620838612L ^ var1)];
      var10004[0] = a<"b">(19969, 3599350688434757523L ^ var1);
      var10004[1] = a<"b">(724, 6145850005212844887L ^ var1);
      var10004[2] = a<"b">(4526, 1563587297342537791L ^ var1);
      var10004[3] = a<"b">(12476, 5846713837494624573L ^ var1);
      var10004[4] = a<"b">(5053, 8430431736808981049L ^ var1);
      var10004[5] = a<"b">(31650, 7620089400430832164L ^ var1);
      this.z = new bN(this, N9.N(var10004)).N(1.0).j(40.0).B(200.0).F(100.0);
      this.g = new AG(
            this,
            N9.N(
               new int[]{
                  a<"b">(26986, 5114630958314273007L ^ var1),
                  a<"b">(8662, 2238533971515863128L ^ var1),
                  a<"b">(20658, 3205529392224633138L ^ var1),
                  a<"b">(8662, 2238533971515863128L ^ var1),
                  a<"b">(28531, 2896294218050879226L ^ var1)
               }
            )
         )
         .Y(_P.y().e().z());
      var10004 = new int[a<"b">(2525, 4849511594887206992L ^ var1)];
      var10004[0] = a<"b">(14162, 2108162612548888286L ^ var1);
      var10004[1] = a<"b">(28531, 2896294218050879226L ^ var1);
      var10004[2] = a<"b">(12476, 5846713837494624573L ^ var1);
      var10004[3] = a<"b">(18962, 8874272680962825099L ^ var1);
      var10004[4] = a<"b">(714, 3579381167674250053L ^ var1);
      var10004[5] = a<"b">(4526, 1563587297342537791L ^ var1);
      var10004[a<"b">(835, 7943314498620838612L ^ var1)] = a<"b">(5121, 2366266542699333015L ^ var1);
      var10004[a<"b">(28767, 8730615388651758039L ^ var1)] = a<"b">(26986, 5114630958314273007L ^ var1);
      var10004[a<"b">(27998, 212891114837982411L ^ var1)] = a<"b">(8662, 2238533971515863128L ^ var1);
      var10004[a<"b">(27943, 7868519647818661036L ^ var1)] = a<"b">(20658, 3205529392224633138L ^ var1);
      var10004[a<"b">(6554, 5782487177289287690L ^ var1)] = a<"b">(8662, 2238533971515863128L ^ var1);
      var10004[a<"b">(19602, 2503410780402752769L ^ var1)] = a<"b">(28531, 2896294218050879226L ^ var1);
      this.A = new AG(this, N9.N(var10004)).w(Kf.I);
      this.O = new ArrayList<>();
      this.c = new ZE();
      this.F = this.c.e(0.0F);
      this.G.J().O();
   }

   @Override
   public void W() {
      super.W();
      this.O.clear();
   }

   @EventHandler
   public void b(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/us.a J
      // 003: ldc2_w 2186105310053
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 101132157687522
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 16
      // 018: lshl
      // 019: bipush 48
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 5
      // 01f: dup2
      // 020: bipush 32
      // 022: lshl
      // 023: bipush 32
      // 025: lushr
      // 026: l2i
      // 027: istore 6
      // 029: pop2
      // 02a: pop2
      // 02b: ldc2_w 1996201950143802549
      // 02e: lload 2
      // 02f: invokedynamic è (JJ)[Ljava/lang/String; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 7
      // 036: aload 0
      // 037: invokevirtual a/us.k ()Z
      // 03a: ifne 048
      // 03d: return
      // 03e: ldc2_w 1995956515086859775
      // 041: lload 2
      // 042: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: new java/util/HashSet
      // 04b: dup
      // 04c: invokespecial java/util/HashSet.<init> ()V
      // 04f: astore 8
      // 051: invokestatic a/cB.u ()La/J;
      // 054: invokevirtual a/J.X ()Ljava/util/List;
      // 057: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 05c: astore 9
      // 05e: aload 9
      // 060: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 065: ifeq 0bb
      // 068: aload 9
      // 06a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 06f: aload 7
      // 071: ifnonnull 16c
      // 074: checkcast a/O3
      // 077: astore 10
      // 079: aload 7
      // 07b: ifnonnull 0b6
      // 07e: aload 0
      // 07f: getfield a/us.G La/AB;
      // 082: aload 10
      // 084: invokevirtual a/AB.f (La/O3;)Z
      // 087: ifne 0a9
      // 08a: goto 097
      // 08d: ldc2_w 1995956515086859775
      // 090: lload 2
      // 091: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 7
      // 099: ifnull 05e
      // 09c: goto 0a9
      // 09f: ldc2_w 1995956515086859775
      // 0a2: lload 2
      // 0a3: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 8
      // 0ab: aload 10
      // 0ad: invokevirtual a/O3.S ()La/SI;
      // 0b0: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 0b5: pop
      // 0b6: aload 7
      // 0b8: ifnull 05e
      // 0bb: aload 8
      // 0bd: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0c2: astore 9
      // 0c4: aload 9
      // 0c6: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0cb: ifeq 143
      // 0ce: aload 9
      // 0d0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d5: checkcast a/SI
      // 0d8: astore 10
      // 0da: aload 7
      // 0dc: ifnonnull 14e
      // 0df: aload 0
      // 0e0: aload 7
      // 0e2: ifnonnull 12c
      // 0e5: goto 0f2
      // 0e8: ldc2_w 1995956515086859775
      // 0eb: lload 2
      // 0ec: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: getfield a/us.O Ljava/util/List;
      // 0f5: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 0fa: iload 4
      // 0fc: i2c
      // 0fd: iload 5
      // 0ff: i2c
      // 100: iload 6
      // 102: aload 10
      // 104: invokedynamic test (CCILa/SI;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/us.lambda$onTick$0 (CCILa/SI;La/b3;)Z, (La/b3;)Z ]
      // 109: invokeinterface java/util/stream/Stream.noneMatch (Ljava/util/function/Predicate;)Z 2
      // 10e: ifeq 13e
      // 111: goto 11e
      // 114: ldc2_w 1995956515086859775
      // 117: lload 2
      // 118: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: aload 0
      // 11f: goto 12c
      // 122: ldc2_w 1995956515086859775
      // 125: lload 2
      // 126: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: getfield a/us.O Ljava/util/List;
      // 12f: new a/b3
      // 132: dup
      // 133: aload 10
      // 135: invokespecial a/b3.<init> (La/SI;)V
      // 138: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 13d: pop
      // 13e: aload 7
      // 140: ifnull 0c4
      // 143: aload 0
      // 144: getfield a/us.O Ljava/util/List;
      // 147: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 14c: astore 9
      // 14e: aload 9
      // 150: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 155: ifeq 1a4
      // 158: aload 9
      // 15a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 15f: goto 16c
      // 162: ldc2_w 1995956515086859775
      // 165: lload 2
      // 166: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: checkcast a/b3
      // 16f: astore 10
      // 171: aload 8
      // 173: aload 10
      // 175: getfield a/b3.F La/SI;
      // 178: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 17d: ifne 19f
      // 180: aload 10
      // 182: sipush 27790
      // 185: ldc2_w 1892412039863742372
      // 188: lload 2
      // 189: lxor
      // 18a: invokedynamic b (IJ)I bsm=a/us.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: putfield a/b3.O Z
      // 192: goto 19f
      // 195: ldc2_w 1995956515086859775
      // 198: lload 2
      // 199: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: aload 7
      // 1a1: ifnull 14e
      // 1a4: return
      // try (33 -> 37): 37 a/Pl
      // try (58 -> 65): 66 a/Pl
      // try (60 -> 72): 73 a/Pl
      // try (94 -> 99): 100 a/Pl
      // try (96 -> 115): 116 a/Pl
      // try (104 -> 121): 122 a/Pl
      // try (139 -> 144): 145 a/Pl
      // try (151 -> 163): 164 a/Pl
   }

   @EventHandler
   public void H(YY param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/us.a J
      // 03: ldc2_w 98539017928199
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3373679334575069655
      // 0b: lload 2
      // 0c: invokedynamic è (JJ)[Ljava/lang/String; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 4
      // 15: aload 1
      // 16: invokevirtual a/YY.A ()La/CT;
      // 19: invokevirtual a/CT.m ()Z
      // 1c: istore 5
      // 1e: ifnonnull 64
      // 21: iload 5
      // 23: ifeq 69
      // 26: goto 33
      // 29: ldc2_w 3373573811832080541
      // 2c: lload 2
      // 2d: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: ldc_w 120.0
      // 37: invokestatic a/ia.N ()La/ia;
      // 3a: invokeinterface a/ia.L ()La/QK; 1
      // 3f: invokeinterface a/QK.H ()I 1
      // 44: sipush 4526
      // 47: ldc2_w 1563511675262560253
      // 4a: lload 2
      // 4b: lxor
      // 4c: invokedynamic b (IJ)I bsm=a/us.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: imul
      // 52: i2f
      // 53: fadd
      // 54: putfield a/us.J F
      // 57: goto 64
      // 5a: ldc2_w 3373573811832080541
      // 5d: lload 2
      // 5e: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 4
      // 66: ifnull 7b
      // 69: aload 0
      // 6a: fconst_0
      // 6b: putfield a/us.J F
      // 6e: goto 7b
      // 71: ldc2_w 3373573811832080541
      // 74: lload 2
      // 75: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: return
      // try (13 -> 16): 17 a/Pl
      // try (14 -> 35): 36 a/Pl
      // try (40 -> 45): 46 a/Pl
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.W) {
            return oD.r;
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
      // 000: getstatic a/us.a J
      // 003: ldc2_w 103068437473587
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -5051434210416472349
      // 00c: lload 4
      // 00e: invokedynamic è (JJ)[Ljava/lang/String; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 0
      // 016: invokevirtual a/us.k ()Z
      // 019: ifne 028
      // 01c: return
      // 01d: ldc2_w -5051539453395509335
      // 020: lload 4
      // 022: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: athrow
      // 028: aload 3
      // 029: invokevirtual a/Dw.k ()La/_F;
      // 02c: astore 7
      // 02e: invokestatic a/G6.y ()La/nW;
      // 031: astore 8
      // 033: aload 8
      // 035: invokevirtual a/nW.sY ()F
      // 038: fconst_2
      // 039: fdiv
      // 03a: fstore 9
      // 03c: aload 8
      // 03e: invokevirtual a/nW.s8 ()F
      // 041: fconst_2
      // 042: fdiv
      // 043: fstore 10
      // 045: aload 7
      // 047: invokevirtual a/_F.i ()F
      // 04a: fstore 11
      // 04c: aload 0
      // 04d: getfield a/us.h La/bN;
      // 050: invokevirtual a/bN.O ()F
      // 053: fstore 12
      // 055: aload 0
      // 056: getfield a/us.z La/bN;
      // 059: invokevirtual a/bN.O ()F
      // 05c: fstore 13
      // 05e: aload 0
      // 05f: getfield a/us.F La/Le;
      // 062: aload 0
      // 063: getfield a/us.J F
      // 066: aload 0
      // 067: getfield a/us.J F
      // 06a: fconst_0
      // 06b: fcmpl
      // 06c: ifle 080
      // 06f: getstatic a/us.p La/vQ;
      // 072: goto 083
      // 075: ldc2_w -5051539453395509335
      // 078: lload 4
      // 07a: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: getstatic a/us.s La/vQ;
      // 083: invokevirtual a/Le.s (FLa/t;)V
      // 086: aload 0
      // 087: getfield a/us.F La/Le;
      // 08a: invokevirtual a/Le.D ()F
      // 08d: fstore 14
      // 08f: aload 0
      // 090: getfield a/us.O Ljava/util/List;
      // 093: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 098: astore 15
      // 09a: aload 15
      // 09c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a1: ifeq 1a8
      // 0a4: aload 15
      // 0a6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ab: checkcast a/b3
      // 0ae: astore 16
      // 0b0: aload 6
      // 0b2: aload 0
      // 0b3: getfield a/us.g La/AG;
      // 0b6: invokevirtual a/AG.C ()La/pD;
      // 0b9: astore 17
      // 0bb: aload 16
      // 0bd: getfield a/b3.F La/SI;
      // 0c0: astore 19
      // 0c2: ifnonnull 10e
      // 0c5: aload 19
      // 0c7: instanceof a/CEs
      // 0ca: ifeq 109
      // 0cd: goto 0db
      // 0d0: ldc2_w -5051539453395509335
      // 0d3: lload 4
      // 0d5: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 19
      // 0dd: checkcast a/CEs
      // 0e0: astore 18
      // 0e2: aload 6
      // 0e4: ifnonnull 10e
      // 0e7: invokestatic a/_P.l ()La/Gr;
      // 0ea: aload 18
      // 0ec: invokevirtual a/Gr.V (La/CEs;)Z
      // 0ef: ifeq 109
      // 0f2: goto 100
      // 0f5: ldc2_w -5051539453395509335
      // 0f8: lload 4
      // 0fa: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 0
      // 101: getfield a/us.A La/AG;
      // 104: invokevirtual a/AG.C ()La/pD;
      // 107: astore 17
      // 109: aload 7
      // 10b: invokevirtual a/_F.l ()V
      // 10e: aload 0
      // 10f: aload 16
      // 111: getfield a/b3.F La/SI;
      // 114: fload 11
      // 116: bipush 2
      // 117: anewarray 354
      // 11a: dup_x1
      // 11b: swap
      // 11c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 11f: bipush 1
      // 120: swap
      // 121: aastore
      // 122: dup_x1
      // 123: swap
      // 124: bipush 0
      // 125: swap
      // 126: aastore
      // 127: invokevirtual a/us.f ([Ljava/lang/Object;)F
      // 12a: getstatic a/an.L La/mx;
      // 12d: invokeinterface a/mx.B ()La/z1; 1
      // 132: invokeinterface a/z1.a ()F 1
      // 137: fsub
      // 138: fstore 18
      // 13a: aload 6
      // 13c: aload 7
      // 13e: fload 9
      // 140: fload 10
      // 142: fload 18
      // 144: invokevirtual a/_F.w (FFF)V
      // 147: fload 12
      // 149: ldc_w 10.0
      // 14c: fmul
      // 14d: fstore 19
      // 14f: fload 10
      // 151: fload 13
      // 153: fsub
      // 154: fload 14
      // 156: fsub
      // 157: fstore 20
      // 159: ifnonnull 19b
      // 15c: aload 16
      // 15e: aload 7
      // 160: fload 9
      // 162: fload 20
      // 164: fload 19
      // 166: aload 17
      // 168: invokevirtual a/b3.O (La/_F;FFFLa/pD;)V
      // 16b: aload 7
      // 16d: invokevirtual a/_F.k ()V
      // 170: aload 16
      // 172: invokevirtual a/b3.l ()Z
      // 175: ifeq 1a3
      // 178: goto 186
      // 17b: ldc2_w -5051539453395509335
      // 17e: lload 4
      // 180: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: aload 15
      // 188: invokeinterface java/util/Iterator.remove ()V 1
      // 18d: goto 19b
      // 190: ldc2_w -5051539453395509335
      // 193: lload 4
      // 195: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/us.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: aload 16
      // 19d: getfield a/b3.f La/ZE;
      // 1a0: invokevirtual a/ZE.n ()V
      // 1a3: aload 6
      // 1a5: ifnull 09a
      // 1a8: return
      // try (8 -> 12): 12 a/Pl
      // try (42 -> 53): 53 a/Pl
      // try (82 -> 86): 87 a/Pl
      // try (94 -> 100): 101 a/Pl
      // try (150 -> 163): 164 a/Pl
      // try (151 -> 170): 171 a/Pl
   }

   private float f(Object[] var1) {
      float var3 = (Float)var1[1];
      mz var4 = an.L.B().h(var3);
      mz var5 = ((SI)var1[0]).h(var3);
      double var6 = var5.l - var4.l;
      double var8 = var5.T - var4.T;
      return (float)(-(Math.atan2(var6, var8) * (180.0 / Math.PI)));
   }

   static {
      long var18 = a ^ 43926704569702L;
      a();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var18 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[25];
      int var10 = 0;
      String var11 = "Â{\u009e\u0080h\u0093\u0088h\u0084\u0087\u0007\u0015'ÉbÖæªêì^½Û\u0017w\u0094%ðÉÐyï±\u000f¹©Å*K\u0095\u008dg\"\u008b\u0004a`ýX+²\u0094á5æ\u001f°\u0097³q\u0091ÌµYßqOìo\u0002\u00934\u0089]wÊ×ÀúËYÿ{A\u0095s\u00117 waÔ¶\u0015\u0012gbð&¨\u0085ª¬2p?\u0007 N\u0010\u0017Ô\u0091¡O\u0013ÿÒ\u009a-gmOÒ8\u008etIå\u0098î+z}£¥º\u000fâ{òg)\f\u0014ñ\rÌ[]\u0018\u0010\u0018B~ú\u0090D¢§\u008fh\u0098\u0081·º ©wi\u00075ö½\u008f\u0018EF2\u0098©ø3\u0015";
      int var12 = "Â{\u009e\u0080h\u0093\u0088h\u0084\u0087\u0007\u0015'ÉbÖæªêì^½Û\u0017w\u0094%ðÉÐyï±\u000f¹©Å*K\u0095\u008dg\"\u008b\u0004a`ýX+²\u0094á5æ\u001f°\u0097³q\u0091ÌµYßqOìo\u0002\u00934\u0089]wÊ×ÀúËYÿ{A\u0095s\u00117 waÔ¶\u0015\u0012gbð&¨\u0085ª¬2p?\u0007 N\u0010\u0017Ô\u0091¡O\u0013ÿÒ\u009a-gmOÒ8\u008etIå\u0098î+z}£¥º\u000fâ{òg)\f\u0014ñ\rÌ[]\u0018\u0010\u0018B~ú\u0090D¢§\u008fh\u0098\u0081·º ©wi\u00075ö½\u008f\u0018EF2\u0098©ø3\u0015"
         .length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var21 = var13;
         var10001 = var10++;
         long var26 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var15 = var26;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var33 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var30) {
               case 0:
                  var21[var10001] = var33;
                  if (var9 >= var12) {
                     b = var13;
                     d = new ConcurrentHashMap();
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var18 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = -9035183034742955359L;
                     byte[] var6 = var2.doFinal(
                        new byte[]{
                           (byte)(var4 >>> 56),
                           (byte)(var4 >>> 48),
                           (byte)(var4 >>> 40),
                           (byte)(var4 >>> 32),
                           (byte)(var4 >>> 24),
                           (byte)(var4 >>> 16),
                           (byte)(var4 >>> 8),
                           (byte)var4
                        }
                     );
                     long var29 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     byte var25 = -1;
                     long var0 = var29;
                     p = vQ.Q(var0, Lx.S);
                     s = vQ.Q(var0, Lx.r);
                     return;
                  }
                  break;
               default:
                  var21[var10001] = var33;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "\u0090ð´1\"p\u0017\\|(ê\u000fÖ¸\u009eÔ";
                  var12 = "\u0090ð´1\"p\u0017\\|(ê\u000fÖ¸\u009eÔ".length();
                  var9 = 0;
            }

            byte var24 = var9;
            var9 += 8;
            var14 = var11.substring(var24, var9).getBytes("ISO-8859-1");
            var21 = var13;
            var10001 = var10++;
            var26 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var30 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22675;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/us", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/us" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 62;
         case 1 -> 33;
         case 2 -> 21;
         case 3 -> 0;
         case 4 -> 55;
         case 5 -> 42;
         case 6 -> 28;
         case 7 -> 47;
         case 8 -> 34;
         case 9 -> 7;
         case 10 -> 41;
         case 11 -> 46;
         case 12 -> 49;
         case 13 -> 39;
         case 14 -> 3;
         case 15 -> 48;
         case 16 -> 18;
         case 17 -> 63;
         case 18 -> 54;
         case 19 -> 44;
         case 20 -> 23;
         case 21 -> 45;
         case 22 -> 37;
         case 23 -> 43;
         case 24 -> 59;
         case 25 -> 32;
         case 26 -> 11;
         case 27 -> 9;
         case 28 -> 13;
         case 29 -> 30;
         case 30 -> 56;
         case 31 -> 25;
         case 32 -> 20;
         case 33 -> 36;
         case 34 -> 58;
         case 35 -> 10;
         case 36 -> 51;
         case 37 -> 53;
         case 38 -> 61;
         case 39 -> 52;
         case 40 -> 24;
         case 41 -> 4;
         case 42 -> 6;
         case 43 -> 14;
         case 44 -> 27;
         case 45 -> 5;
         case 46 -> 31;
         case 47 -> 12;
         case 48 -> 15;
         case 49 -> 16;
         case 50 -> 1;
         case 51 -> 38;
         case 52 -> 35;
         case 53 -> 40;
         case 54 -> 22;
         case 55 -> 17;
         case 56 -> 26;
         case 57 -> 29;
         case 58 -> 50;
         case 59 -> 60;
         case 60 -> 8;
         case 61 -> 57;
         case 62 -> 19;
         default -> 2;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "j\u0013C\u0016";
      j[1] = "Ft\u000fF";
      j[2] = "\r\u00111n";
      j[3] = "i\f\u0003e;z\u001c,\bj*5a4\u001bm#|\t";
      j[4] = "<g<\rv\u00017h-B\u0017\u000f<c)\u0018";
      j[5] = "\u0012fKcFSEm\u0012\u0012R<Ai]\u007fG[F~\u0011.;\u0005\u0012s@n\\\u0002\u0005?\u0011\u0012";
      j[6] = "PE&gC6\u0018@ox28jE'`\f4SO8x\f[";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, us.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(346108223811056L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(346108223811056L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(346108223811056L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 's' && var8 != 231 && var8 != 210 && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 232) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("a/us" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
