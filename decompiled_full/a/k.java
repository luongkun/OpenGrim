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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class k implements vH {
   private static final jO W;
   private final List<e4> j;
   private final DS h;
   private static final long a = odd.rm(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] i = new Object[70];
   private static final String[] k = new String[70];

   public k() {
      long var1 = a ^ 83301335653762L;
      super();
      this.j = new ArrayList<>();
      this.h = c<"Ò">(3684076612933228015L, var1);
   }

   @Override
   public void p(pL var1, pL var2, float var3, float var4, float var5, od var6) {
      long var7 = a ^ 121993943900589L;
      long var9 = var7 ^ 103577256428586L;
      long var11 = var7 ^ 30811664745181L;
      c<"Ò">(-8138075538595244250L, var7);
      float var14 = Math.max(var3, var5) * 0.5F + 2.0F;
      float var15 = (float)Math.min(c<"Û">(var1, -8138787991688538809L, var7), c<"Û">(var2, -8138787991688538809L, var7)) - var14;
      float var16 = (float)Math.min(c<"Û">(var1, -8137218517011991092L, var7), c<"Û">(var2, -8137218517011991092L, var7)) - var14;
      float var17 = (float)Math.abs(c<"Û">(var2, -8138787991688538809L, var7) - c<"Û">(var1, -8138787991688538809L, var7)) + var14 * 2.0F;
      float var18 = (float)Math.abs(c<"Û">(var2, -8137218517011991092L, var7) - c<"Û">(var1, -8137218517011991092L, var7)) + var14 * 2.0F;

      try {
         n_ var10001 = c<"Ü">(-8139068132816487556L, var7);
         Object[] var10010 = new Object[]{
            null,
            null,
            null,
            null,
            null,
            var18,
            var6,
            (Consumer<RE>)var11x -> {
               var9 = a ^ var9;
               c<"Û">(var11x, a<"f">(25392, 5506988979989483484L ^ var9), var17, var18, 7320060840652033939L, var9);
               c<"Û">(
                  var11x,
                  a<"f">(3738, 3820556602795614839L ^ var9),
                  (float)c<"Û">(var1, 7316159167909167042L, var9) - var15,
                  (float)c<"Û">(var1, 7320537071897354057L, var9) - var16,
                  7320060840652033939L,
                  var9
               );
               c<"Û">(
                  var11x,
                  a<"f">(23413, 2307665208649365405L ^ var9),
                  (float)c<"Û">(var2, 7316159167909167042L, var9) - var15,
                  (float)c<"Û">(var2, 7320537071897354057L, var9) - var16,
                  7320060840652033939L,
                  var9
               );
               c<"Û">(var11x, a<"f">(27371, 5950691926612411908L ^ var9), var3, 7316926646927042032L, var9);
               c<"Û">(var11x, a<"f">(7509, 7280700845572977083L ^ var9), var4, 7316926646927042032L, var9);
               c<"Û">(var11x, a<"f">(15952, 5780089878494204603L ^ var9), var5, 7316926646927042032L, var9);
               c<"Û">(var11x, a<"f">(6398, 4669520932148540439L ^ var9), c<"Ò">(7317704142084819772L, var9), 7316346555818750862L, var9);
            }
         };
         var10010[4] = var11;
         var10010[3] = var17;
         var10010[2] = var16;
         var10010[1] = var15;
         var10010[0] = var10001;
         c<"Û">(this, var10010, -8139997685110242213L, var7);
         if (!c<"Ò">(-8140214325877914162L, var7)) {
            c<"Ò">(new AY[2], -8138721911365150342L, var7);
         }
      } catch (Pl var19) {
         throw c<"Ò">(var19, -8139270507654787822L, var7);
      }
   }

   @Override
   public void D(Cx param1, float param2, float param3, float param4, float param5, float param6, od param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/k.a J
      // 003: ldc2_w 95582933581517
      // 006: lxor
      // 007: lstore 8
      // 009: lload 8
      // 00b: dup2
      // 00c: ldc2_w 39688335826365
      // 00f: lxor
      // 010: lstore 10
      // 012: dup2
      // 013: ldc2_w 110894185177158
      // 016: lxor
      // 017: lstore 12
      // 019: pop2
      // 01a: ldc2_w 1184314174101096518
      // 01d: lload 8
      // 01f: invokedynamic Ò (JJ)[La/AY; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: sipush 4374
      // 027: ldc2_w 2958469513821263809
      // 02a: lload 8
      // 02c: lxor
      // 02d: invokedynamic g (IJ)I bsm=a/k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: newarray 6
      // 034: dup
      // 035: bipush 0
      // 036: aload 1
      // 037: ldc2_w 1182602179346613215
      // 03a: lload 8
      // 03c: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: d2f
      // 042: fastore
      // 043: dup
      // 044: bipush 1
      // 045: aload 1
      // 046: ldc2_w 1182731827317016558
      // 049: lload 8
      // 04b: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: d2f
      // 051: fastore
      // 052: dup
      // 053: bipush 2
      // 054: aload 1
      // 055: ldc2_w 1182293797321147003
      // 058: lload 8
      // 05a: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: d2f
      // 060: fastore
      // 061: dup
      // 062: bipush 3
      // 063: aload 1
      // 064: ldc2_w 1184055688910598991
      // 067: lload 8
      // 069: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: d2f
      // 06f: fastore
      // 070: dup
      // 071: bipush 4
      // 072: aload 1
      // 073: ldc2_w 1185012095414667873
      // 076: lload 8
      // 078: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: d2f
      // 07e: fastore
      // 07f: dup
      // 080: bipush 5
      // 081: aload 1
      // 082: ldc2_w 1184227802846395169
      // 085: lload 8
      // 087: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: d2f
      // 08d: fastore
      // 08e: dup
      // 08f: sipush 16827
      // 092: ldc2_w 396817899551016815
      // 095: lload 8
      // 097: lxor
      // 098: invokedynamic g (IJ)I bsm=a/k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: aload 1
      // 09e: ldc2_w 1183406780721212659
      // 0a1: lload 8
      // 0a3: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: d2f
      // 0a9: fastore
      // 0aa: dup
      // 0ab: sipush 27964
      // 0ae: ldc2_w 7939430786240769001
      // 0b1: lload 8
      // 0b3: lxor
      // 0b4: invokedynamic g (IJ)I bsm=a/k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 1
      // 0ba: ldc2_w 1182674560437749383
      // 0bd: lload 8
      // 0bf: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: d2f
      // 0c5: fastore
      // 0c6: dup
      // 0c7: sipush 5518
      // 0ca: ldc2_w 3665068601577542488
      // 0cd: lload 8
      // 0cf: lxor
      // 0d0: invokedynamic g (IJ)I bsm=a/k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 1
      // 0d6: ldc2_w 1183485307870532445
      // 0d9: lload 8
      // 0db: invokedynamic Û (Ljava/lang/Object;JJ)D bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: d2f
      // 0e1: fastore
      // 0e2: astore 15
      // 0e4: astore 14
      // 0e6: aload 0
      // 0e7: ldc2_w 1182524418382301551
      // 0ea: lload 8
      // 0ec: invokedynamic Ü (JJ)La/n_; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: fload 2
      // 0f2: fload 3
      // 0f3: fload 4
      // 0f5: lload 10
      // 0f7: fload 5
      // 0f9: aload 7
      // 0fb: fload 4
      // 0fd: fload 5
      // 0ff: aload 15
      // 101: fload 6
      // 103: lload 12
      // 105: invokedynamic accept (FF[FFJ)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/k.lambda$ring$0 (FF[FFJLa/RE;)V, (La/RE;)V ]
      // 10a: bipush 8
      // 10c: anewarray 4
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 7
      // 113: swap
      // 114: aastore
      // 115: dup_x1
      // 116: swap
      // 117: bipush 6
      // 119: swap
      // 11a: aastore
      // 11b: dup_x1
      // 11c: swap
      // 11d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 120: bipush 5
      // 121: swap
      // 122: aastore
      // 123: dup_x2
      // 124: dup_x2
      // 125: pop
      // 126: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 129: bipush 4
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x1
      // 12d: swap
      // 12e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 131: bipush 3
      // 132: swap
      // 133: aastore
      // 134: dup_x1
      // 135: swap
      // 136: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 139: bipush 2
      // 13a: swap
      // 13b: aastore
      // 13c: dup_x1
      // 13d: swap
      // 13e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 141: bipush 1
      // 142: swap
      // 143: aastore
      // 144: dup_x1
      // 145: swap
      // 146: bipush 0
      // 147: swap
      // 148: aastore
      // 149: ldc2_w 1182427066339760955
      // 14c: lload 8
      // 14e: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: aload 14
      // 155: ifnonnull 18d
      // 158: ldc2_w 1183297532078431802
      // 15b: lload 8
      // 15d: invokedynamic Ò (JJ)Z bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ifeq 182
      // 165: goto 173
      // 168: ldc2_w 1183242211086684786
      // 16b: lload 8
      // 16d: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: bipush 0
      // 174: goto 183
      // 177: ldc2_w 1183242211086684786
      // 17a: lload 8
      // 17c: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: bipush 1
      // 183: ldc2_w 1183132836262768322
      // 186: lload 8
      // 188: invokedynamic Ò (ZJJ)V bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: return
      // try (109 -> 182): 183 a/Pl
      // try (178 -> 189): 189 a/Pl
   }

   @Override
   public void O(_F param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/k.a J
      // 03: ldc2_w 56657005011295
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1152325701100410836
      // 0b: lload 2
      // 0c: invokedynamic Ò (JJ)[La/AY; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnull 3d
      // 19: getfield a/k.j Ljava/util/List;
      // 1c: invokeinterface java/util/List.isEmpty ()Z 1
      // 21: ifeq 3c
      // 24: goto 31
      // 27: ldc2_w 1151195186617175520
      // 2a: lload 2
      // 2b: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: return
      // 32: ldc2_w 1151195186617175520
      // 35: lload 2
      // 36: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: getfield a/k.j Ljava/util/List;
      // 40: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 43: astore 5
      // 45: aload 0
      // 46: getfield a/k.j Ljava/util/List;
      // 49: invokeinterface java/util/List.clear ()V 1
      // 4e: aload 1
      // 4f: new a/CX
      // 52: dup
      // 53: aload 0
      // 54: getfield a/k.h La/DS;
      // 57: new org/joml/Matrix3x2f
      // 5a: dup
      // 5b: aload 1
      // 5c: ldc2_w 1150869893674326219
      // 5f: lload 2
      // 60: invokedynamic Ò (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: invokespecial org/joml/Matrix3x2f.<init> (Lorg/joml/Matrix3x2fc;)V
      // 68: aload 5
      // 6a: invokespecial a/CX.<init> (La/DS;Lorg/joml/Matrix3x2f;Ljava/util/List;)V
      // 6d: ldc2_w 1152004593799459126
      // 70: lload 2
      // 71: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)La/_F; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: pop
      // 77: return
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 20 a/Pl
   }

   private void M(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 5
      // 0c: dup
      // 0d: bipush 5
      // 0e: aaload
      // 0f: checkcast java/lang/Float
      // 12: invokevirtual java/lang/Float.floatValue ()F
      // 15: fstore 9
      // 17: dup
      // 18: bipush 0
      // 19: aaload
      // 1a: checkcast a/n_
      // 1d: astore 10
      // 1f: dup
      // 20: bipush 4
      // 21: aaload
      // 22: checkcast java/lang/Long
      // 25: invokevirtual java/lang/Long.longValue ()J
      // 28: lstore 2
      // 29: pop
      // 2a: getstatic a/k.a J
      // 2d: lload 2
      // 2e: lxor
      // 2f: lstore 2
      // 30: ldc2_w -2054219578393003180
      // 33: lload 2
      // 34: invokedynamic Ò (JJ)[La/AY; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: aload 10
      // 3b: ldc2_w -2054644575994626612
      // 3e: lload 2
      // 3f: invokedynamic Û (Ljava/lang/Object;JJ)La/RX; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: ldc2_w -2053995024274461640
      // 47: lload 2
      // 48: invokedynamic Ò (Ljava/lang/Object;JJ)La/dv; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: astore 12
      // 4f: astore 11
      // 51: fload 5
      // 53: fconst_0
      // 54: aload 11
      // 56: ifnull 7a
      // 59: fcmpg
      // 5a: ifle 90
      // 5d: goto 6a
      // 60: ldc2_w -2055385394271542944
      // 63: lload 2
      // 64: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: fload 9
      // 6c: fconst_0
      // 6d: goto 7a
      // 70: ldc2_w -2055385394271542944
      // 73: lload 2
      // 74: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: fcmpg
      // 7b: ifle 90
      // 7e: aload 12
      // 80: ifnonnull 9b
      // 83: goto 90
      // 86: ldc2_w -2055385394271542944
      // 89: lload 2
      // 8a: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: return
      // 91: ldc2_w -2055385394271542944
      // 94: lload 2
      // 95: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: aload 0
      // 9c: getfield a/k.j Ljava/util/List;
      // 9f: new a/e4
      // a2: dup
      // a3: aload 10
      // a5: ldc2_w -2062353864581938814
      // a8: lload 2
      // a9: invokedynamic Ò (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: aload 12
      // b0: aload 1
      // b1: bipush 1
      // b2: aaload
      // b3: checkcast java/lang/Float
      // b6: invokevirtual java/lang/Float.floatValue ()F
      // b9: aload 1
      // ba: bipush 2
      // bb: aaload
      // bc: checkcast java/lang/Float
      // bf: invokevirtual java/lang/Float.floatValue ()F
      // c2: fload 5
      // c4: fload 9
      // c6: aload 1
      // c7: bipush 6
      // c9: aaload
      // ca: checkcast a/od
      // cd: ldc2_w -2062616452194726575
      // d0: lload 2
      // d1: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=a/k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: aload 1
      // d7: bipush 7
      // d9: aaload
      // da: checkcast java/util/function/Consumer
      // dd: invokespecial a/e4.<init> (Lcom/mojang/blaze3d/pipeline/RenderPipeline;La/dv;FFFFILjava/util/function/Consumer;)V
      // e0: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // e5: pop
      // e6: return
      // try (41 -> 47): 48 a/Pl
      // try (45 -> 54): 55 a/Pl
      // try (59 -> 63): 64 a/Pl
      // try (61 -> 69): 69 a/Pl
   }

   static {
      long var20 = a ^ 41847334638000L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[8];
      int var16 = 0;
      String var15 = "8µT\fÜVxãíë\u0086ûKn|ú\u009dÜÃ#\u0001ß`\u008c2aõ¾\u0005\u0003ÛS ¼\u0002.}êñ\u0096Ã\u008aù¡1+9´3f¢Ä\u008f\u008b\u0084©6]\u0095øÜ'(oÿ\u0010Øáa\u001bMªúù]\u007fèmæâ\u0003á\u0010Å~É\u0007ê\rQoÛ&\u008dFµÊò\u0012\u0010ç\u00adìôÍnx«\u0097liäâPGÇ\u0018ë\u0014D,kåµ\u0095ÃQá;ÚâÇ` ¾¿Y[=\u00993";
      int var17 = "8µT\fÜVxãíë\u0086ûKn|ú\u009dÜÃ#\u0001ß`\u008c2aõ¾\u0005\u0003ÛS ¼\u0002.}êñ\u0096Ã\u008aù¡1+9´3f¢Ä\u008f\u008b\u0084©6]\u0095øÜ'(oÿ\u0010Øáa\u001bMªúù]\u007fèmæâ\u0003á\u0010Å~É\u0007ê\rQoÛ&\u008dFµÊò\u0012\u0010ç\u00adìôÍnx«\u0097liäâPGÇ\u0018ë\u0014D,kåµ\u0095ÃQá;ÚâÇ` ¾¿Y[=\u00993"
         .length();
      char var14 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "jIxhÉÜ¬)¢ì\u0092{p Ìú";
                     int var5 = "jIxhÉÜ¬)¢ì\u0092{p Ìú".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new ConcurrentHashMap();
                                    W = c<"Û">(
                                       c<"Û">(
                                          c<"Û">(new jO(), 0.03F, 9156042065648597856L, var20),
                                          c<"Ü">(9156673794479197364L, var20),
                                          9155782309943761490L,
                                          var20
                                       ),
                                       1.0F,
                                       9157642463408163899L,
                                       var20
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\núj!ë\u0002\u0015½±¡¶½ôa\u008dS";
                                 var5 = "\núj!ë\u0002\u0015½±¡¶½ôa\u008dS".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "°Ð\u0014\u009bÕ\u0004\u0083&ý\u0084D\u0085\u0087æ?° þWB$\u008fj<\u0005±ÕKt\u000bg¸\u009a\u001d\u00848ßõ¦Wmã\u0087À\u009f\u0004{Âï";
                  var17 = "°Ð\u0014\u009bÕ\u0004\u0083&ý\u0084D\u0085\u0087æ?° þWB$\u008fj<\u0005±ÕKt\u000bg¸\u009a\u001d\u00848ßõ¦Wmã\u0087À\u009f\u0004{Âï"
                     .length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2409;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/k", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/k" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5812;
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
         throw new RuntimeException("a/k", var15);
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
         throw new RuntimeException("a/k" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 15;
         case 2 -> 25;
         case 3 -> 55;
         case 4 -> 30;
         case 5 -> 62;
         case 6 -> 47;
         case 7 -> 4;
         case 8 -> 19;
         case 9 -> 29;
         case 10 -> 37;
         case 11 -> 57;
         case 12 -> 17;
         case 13 -> 11;
         case 14 -> 27;
         case 15 -> 51;
         case 16 -> 28;
         case 17 -> 56;
         case 18 -> 8;
         case 19 -> 18;
         case 20 -> 5;
         case 21 -> 45;
         case 22 -> 14;
         case 23 -> 13;
         case 24 -> 23;
         case 25 -> 63;
         case 26 -> 59;
         case 27 -> 3;
         case 28 -> 10;
         case 29 -> 42;
         case 30 -> 31;
         case 31 -> 0;
         case 32 -> 22;
         case 33 -> 58;
         case 34 -> 6;
         case 35 -> 2;
         case 36 -> 35;
         case 37 -> 7;
         case 38 -> 26;
         case 39 -> 32;
         case 40 -> 41;
         case 41 -> 43;
         case 42 -> 16;
         case 43 -> 44;
         case 44 -> 46;
         case 45 -> 34;
         case 46 -> 48;
         case 47 -> 61;
         case 48 -> 12;
         case 49 -> 20;
         case 50 -> 33;
         case 51 -> 38;
         case 52 -> 40;
         case 53 -> 49;
         case 54 -> 54;
         case 55 -> 53;
         case 56 -> 21;
         case 57 -> 24;
         case 58 -> 9;
         case 59 -> 36;
         case 60 -> 1;
         case 61 -> 50;
         case 62 -> 39;
         default -> 60;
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
      i[0] = "xg\u0011\r";
      i[1] = double.class;
      k[1] = "java/lang/Double";
      i[2] = "\u001ffQE";
      i[3] = boolean.class;
      k[3] = "java/lang/Boolean";
      i[4] = void.class;
      k[4] = "java/lang/Void";
      i[5] = "xu`";
      i[6] = "G*.\u0005";
      i[7] = "\u001f&W@";
      i[8] = "$\f\tMTbD";
      i[9] = "P,\u0005\u000bQG%\f\u000e\u0004@\bD\u0002\u0005\u000fDR0";
      i[10] = "_\u0019<\u0007";
      i[11] = "mf-\u001d";
      i[12] = "\u0017?l[";
      i[13] = "d,C{P)o#R4-1|$[}";
      i[14] = float.class;
      k[14] = "java/lang/Float";
      i[15] = "vG&e";
      i[16] = "f\u000f";
      i[17] = "\u001f&\"\u0011";
      i[18] = "SX";
      i[19] = "4BTm";
      i[20] = "\u001931A";
      i[21] = "\u0004\u0004:eO4\u0006\u001as\u0006D/\u0019\u001f%x]i\r%)*F0";
      i[22] = "Sy;-@";
      i[23] = "\u000eE}\u0018\\\"n";
      i[24] = "UN:+";
      i[25] = "h2dg";
      i[26] = "\u001fH/u";
      i[27] = "6N\u000bu";
      i[28] = int.class;
      k[28] = "java/lang/Integer";
      i[29] = "5\u001d\u0001p";
      i[30] = "\u007f\u0004\u0005$";
      i[31] = "ia|\u0000=\"`o\u007fI~/fokKc)$~x^5!c`t\u0000\u0002(djt\\\u0000$zk}G>(";
      i[32] = "(1\t0";
      i[33] = "\u001d\u0018\u001fd";
      i[34] = "C\u001b/*~\u001aH\u0014>e\u001f\u0014C\u001f:?";
      i[35] = "\r9\u00186\u0007x\\{\u0010)uza(\u00168\u0012:\\#\u00155\u0019\u0002\u000fu\u0018+K9\u001a&\u0001.u";
      i[36] = "$$rLI_=0$\u0003'\u0006Al8\u0011M\u0014$0!\bKe$$rLI_=0$\u0003'";
      i[37] = "~\u0011}e\u0013):A>$pkGK!>@p*N77\u0019\u0013}\r&\"\bv%\u0014#cp";
      i[38] = "\u001b*`\u001fwdC+}\u0004O2 jb\ns?\u0011$v\t7[\u001c/gJ+jR;d\u000eO";
      i[39] = ":\u0016?a\u0013\u0006~F| p\\\u0003Lc:@_nIu3\u0019<";
      i[40] = "0\u001f*k\r/tOi*n\\\tEv0^vd@`9\u0007\u0015";
      i[41] = "Wg\u0014ixjN>\u001a\u0005sB6#Nb~iO1\u0011l\u001f";
      i[42] = "a}<W\u0013qiw'P+e\n\u007f#_V8vn'N\u0011\t";
      i[43] = "S\u000fE6U\u001f\u000b\u000eX-mehMT\"\nJW\u0013\u0004eS R\u000f_'\u0015E\n\u0016Zfm";
      i[44] = "}%\u0017\u0014O%{p\u0004Kq3\u0004\u0014I\u001e\u0010g|mOK\u00038";
      i[45] = "gtPy\u0012u~-^\u0015\u0019Y\u00060\nr\u0014v\u007f\"U|u";
      i[46] = "-7\nT\u0010Q4n\u00048\u001bsLsP_\u0016R5a\u000fQw";
      i[47] = "2R0Zd\u000e+\u000b>6o\fS\u0016jQb\r*\u00045_\u0003";
      i[48] = "\u0011\u0013\u0013\u0000\u000fI\u0017F\u0000_1K.B\u0018R]U@@\u0010\u0007\u000e0";
      i[49] = "J:{\u001e\r@L},^o\u007f(cq^\u001eAKe6\t^";
      i[50] = "6\u0013^]Cu/JP1H{WW\u0004VEv.E[X$";
      i[51] = "\u0000^Fyx$\u000b]Kr@rm_]} t\t\u000fZg0\u0019\u0000^Fyx$\u000b]Kr@";
      i[52] = "\\\u001d1xLvED?\u0014GF=YksJuDK4}+";
      i[53] = "\u0006F(\u0014W\u001a[\u0007e\u001a>o6J(GQJ\u000f\u0017i\n_#";
      i[54] = "0'\u0007\nl|=}\u0006\u001e\u0012w\rxB]}`k/\u001c\u0007i\u0006";
      i[55] = "t-TXG\r\"9\u0019A|$Dx\b@\u0004\f-v\u0018^Lcu;\u000bO\r\u0006)\"\u0012I|S u\u0015\u001e\u0012\u000548\f%";
      i[56] = "d`/#o\u001eb5<|Q\u0000[n\u007fyjY\"h*j5";
      i[57] = "Bh\u007f$\u001eo[1qH\u0015b#,%/\u0018lZ>z!y";
      i[58] = "JO+.\fzS\u0016%B\u0007%+\u000bq%\nyR\u0019.+k";
      i[59] = "\u0005$\u0005\u0002\n\u0011\u0004pK\u0003ppe(\u001eU\u001cO\u000b*\u0016\u0000O*\u0004)K\u0006\u000f\u001b[7\u0010Bp";
      i[60] = "\u001e\u000f-My\u001e\u0015\u00057@\u0013ZJb0\u0017tE\u001a\u001b\"Hz$";
      i[61] = "@\u0011agl\u0014MK`s\u0012\u0017}N$0}\b\u001b\u0019zjinG]\u007fyj\u000b\u001fDz8\u0012";
      i[62] = "\f\u001cQ8-p\u0015\b\u0007wC0iT\u001be);\f\b\u0002|/J\f\u001cQ8-p\u0015\b\u0007wC";
      i[63] = "\u0015YTJ7\u0007CM\u0019S\f\u0010%\f\bRt\u0006L\u0002\u0018L<iN_\u0003J=\u0015_[\u0012\r\fYA\u0001\u0015\fb\u000fUL\f7";
      i[64] = "J\bTgJ\u0012SQZ\u000bAL+L\u000elL\u0011R^Qb-";
      i[65] = "\u0019i}S3u\u001f.*\u0013Qs{0)\u001c`&\u0006nwNh\u0016";
      i[66] = "d:*|\\\u000f}.|32t\u0001%~2^[~~s:\r5d:*|\\\u000f}.|32";
      i[67] = "\u001aW'\u0005!.\u0011]=\bKj?::_,u\u001eC(\u0000\"\u0014";
      i[68] = "T_:`\u0004\u0011\u0002Kwy?\u001bd\nfxG\u0010\r\u0004vf\u000f\u007fUIewN\u001a\tP|q?N\u0016XllZ\u0012\u000fAj\u001d\u000f\u001bXF=sY\u000f\u0015_\u0006";
      i[69] = "7=\u001d=(\u00020m\u0006cM8ThKm/\u0010+b\u0018$,z0qO&7F?0\f M";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, k.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(2452296663005464L, 0L);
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
      Object var5 = i[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2452296663005464L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(2452296663005464L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 196 && var8 != 220 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 210) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("a/k" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
