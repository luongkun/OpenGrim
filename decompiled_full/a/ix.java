package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public class ix {
   private static final float X = 4.0F;
   private static final float Q = 3.0F;
   private static final float I = 1.5F;
   private static final float q = 0.82F;
   private static final float C = 14.0F;
   private static final float T = 11.0F;
   private static final float H = 8.0F;
   private static final float F = 2.0F;
   private static final float j = 14.0F;
   private static final float P = 26.0F;
   private static final float c = 14.0F;
   private static final float N = 12.0F;
   private static final float g = 5.0F;
   private static final float U = 4.0F;
   private static final double n = 0.5;
   private static final float k = 10.0F;
   private static final float D = 7.0F;
   private static final float e = 18.0F;
   private static final float M = 8.0F;
   private static final double K = 0.75;
   private static final double p = 0.45;
   private static final double V = 1.0;
   private static final double u = 0.35;
   private static final double z = 0.004;
   private static final long a = odd.vm(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[113];
   private static final String[] d = new String[113];

   public static void h(vH param0, f8 param1, pR param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ix.a J
      // 003: ldc2_w 98571801023696
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 111119782277875
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 48087623274615
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w 377660864756836971
      // 01d: lload 4
      // 01f: invokedynamic ¤ (JJ)[La/AY; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 10
      // 026: aload 2
      // 027: ldc2_w 378001556881587796
      // 02a: lload 4
      // 02c: invokedynamic N (Ljava/lang/Object;JJ)F bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: f2d
      // 032: ldc2_w 0.004
      // 035: dcmpg
      // 036: ifgt 045
      // 039: return
      // 03a: ldc2_w 374564006389632678
      // 03d: lload 4
      // 03f: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: ldc2_w 373311773605543396
      // 048: lload 4
      // 04a: invokedynamic ¤ (JJ)[La/x; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: astore 11
      // 051: aload 11
      // 053: arraylength
      // 054: istore 12
      // 056: bipush 0
      // 057: istore 13
      // 059: iload 13
      // 05b: iload 12
      // 05d: if_icmpge 0f9
      // 060: aload 11
      // 062: iload 13
      // 064: aaload
      // 065: astore 14
      // 067: aload 10
      // 069: ifnull 0f4
      // 06c: aload 1
      // 06d: aload 10
      // 06f: ifnull 12f
      // 072: goto 080
      // 075: ldc2_w 374564006389632678
      // 078: lload 4
      // 07a: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: ldc2_w 378194133783984620
      // 083: lload 4
      // 085: invokedynamic y (JJ)La/G2; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 14
      // 08c: ldc2_w 372524948500449747
      // 08f: lload 4
      // 091: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ifeq 0f1
      // 099: goto 0a7
      // 09c: ldc2_w 374564006389632678
      // 09f: lload 4
      // 0a1: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 0
      // 0a8: aload 1
      // 0a9: aload 14
      // 0ab: lload 6
      // 0ad: aload 2
      // 0ae: fload 3
      // 0af: bipush 6
      // 0b1: anewarray 4
      // 0b4: dup_x1
      // 0b5: swap
      // 0b6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b9: bipush 5
      // 0ba: swap
      // 0bb: aastore
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: bipush 4
      // 0bf: swap
      // 0c0: aastore
      // 0c1: dup_x2
      // 0c2: dup_x2
      // 0c3: pop
      // 0c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c7: bipush 3
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x1
      // 0cb: swap
      // 0cc: bipush 2
      // 0cd: swap
      // 0ce: aastore
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: bipush 1
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: bipush 0
      // 0d7: swap
      // 0d8: aastore
      // 0d9: ldc2_w 375309712758946876
      // 0dc: lload 4
      // 0de: invokedynamic ¤ (Ljava/lang/Object;JJ)V bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: goto 0f1
      // 0e6: ldc2_w 374564006389632678
      // 0e9: lload 4
      // 0eb: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: iinc 13 1
      // 0f4: aload 10
      // 0f6: ifnonnull 059
      // 0f9: ldc2_w 373311773605543396
      // 0fc: lload 4
      // 0fe: invokedynamic ¤ (JJ)[La/x; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: astore 11
      // 105: aload 11
      // 107: arraylength
      // 108: istore 12
      // 10a: bipush 0
      // 10b: istore 13
      // 10d: iload 13
      // 10f: iload 12
      // 111: if_icmpge 19a
      // 114: aload 11
      // 116: iload 13
      // 118: aaload
      // 119: astore 14
      // 11b: aload 10
      // 11d: ifnull 195
      // 120: aload 1
      // 121: goto 12f
      // 124: ldc2_w 374564006389632678
      // 127: lload 4
      // 129: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: ldc2_w 373944782217933563
      // 132: lload 4
      // 134: invokedynamic y (JJ)La/G2; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: aload 14
      // 13b: ldc2_w 372524948500449747
      // 13e: lload 4
      // 140: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ifeq 192
      // 148: aload 0
      // 149: lload 8
      // 14b: aload 1
      // 14c: aload 14
      // 14e: aload 2
      // 14f: fload 3
      // 150: bipush 6
      // 152: anewarray 4
      // 155: dup_x1
      // 156: swap
      // 157: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 15a: bipush 5
      // 15b: swap
      // 15c: aastore
      // 15d: dup_x1
      // 15e: swap
      // 15f: bipush 4
      // 160: swap
      // 161: aastore
      // 162: dup_x1
      // 163: swap
      // 164: bipush 3
      // 165: swap
      // 166: aastore
      // 167: dup_x1
      // 168: swap
      // 169: bipush 2
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x2
      // 16d: dup_x2
      // 16e: pop
      // 16f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 172: bipush 1
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: bipush 0
      // 178: swap
      // 179: aastore
      // 17a: ldc2_w 375718798021129723
      // 17d: lload 4
      // 17f: invokedynamic ¤ (Ljava/lang/Object;JJ)V bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: goto 192
      // 187: ldc2_w 374564006389632678
      // 18a: lload 4
      // 18c: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: iinc 13 1
      // 195: aload 10
      // 197: ifnonnull 10d
      // 19a: return
      // try (18 -> 27): 27 a/Pl
      // try (47 -> 52): 53 a/Pl
      // try (49 -> 65): 66 a/Pl
      // try (57 -> 114): 115 a/Pl
      // try (138 -> 141): 142 a/Pl
      // try (146 -> 198): 199 a/Pl
   }

   public static void U(_F var0, f8 var1, m_ var2, pR var3, n0 var4, float var5) {
      long var6 = a ^ 23337077539943L;
      long var8 = var6 ^ 32000318859819L;
      long var10 = var6 ^ 64307171069035L;

      try {
         if (a<"N">(var1, a<"y">(-3060257161714261428L, var6), null, -3054507174193538716L, var6)) {
            Object[] var10006 = new Object[]{null, null, null, null, var8};
            var10006[3] = var5;
            var10006[2] = var3;
            var10006[1] = var1;
            var10006[0] = var0;
            a<"¤">(var10006, -3054397988305484433L, var6);
         }
      } catch (Pl var12) {
         throw a<"¤">(var12, -3060763957605655023L, var6);
      }

      Object[] var10008 = new Object[]{null, null, null, null, null, var4, var5};
      var10008[4] = var10;
      var10008[3] = var3;
      var10008[2] = var2;
      var10008[1] = var1;
      var10008[0] = var0;
      a<"¤">(var10008, -3060680461946593050L, var6);
   }

   private static void n(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 6
      // 00c: dup
      // 00d: bipush 6
      // 00f: aaload
      // 010: checkcast java/lang/Float
      // 013: invokevirtual java/lang/Float.floatValue ()F
      // 016: fstore 5
      // 018: dup
      // 019: bipush 0
      // 01a: aaload
      // 01b: checkcast a/_F
      // 01e: astore 1
      // 01f: dup
      // 020: bipush 3
      // 021: aaload
      // 022: checkcast a/pR
      // 025: astore 8
      // 027: dup
      // 028: bipush 5
      // 029: aaload
      // 02a: checkcast a/n0
      // 02d: astore 4
      // 02f: dup
      // 030: bipush 1
      // 031: aaload
      // 032: checkcast a/f8
      // 035: astore 3
      // 036: pop
      // 037: getstatic a/ix.a J
      // 03a: lload 6
      // 03c: lxor
      // 03d: lstore 6
      // 03f: lload 6
      // 041: dup2
      // 042: ldc2_w 87178318815989
      // 045: lxor
      // 046: lstore 9
      // 048: pop2
      // 049: ldc2_w 582276226245453634
      // 04c: lload 6
      // 04e: invokedynamic ¤ (JJ)[La/AY; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: astore 11
      // 055: aload 11
      // 057: aload 8
      // 059: ldc2_w 577324606892079283
      // 05c: lload 6
      // 05e: invokedynamic N (Ljava/lang/Object;JJ)F bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: fstore 12
      // 065: ifnull 0b6
      // 068: fload 12
      // 06a: f2d
      // 06b: ldc2_w 0.004
      // 06e: dcmpg
      // 06f: ifgt 08c
      // 072: goto 080
      // 075: ldc2_w 584243439225684879
      // 078: lload 6
      // 07a: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: return
      // 081: ldc2_w 584243439225684879
      // 084: lload 6
      // 086: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 4
      // 08e: ldc2_w 583723632623206469
      // 091: lload 6
      // 093: invokedynamic N (Ljava/lang/Object;JJ)V bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: aload 0
      // 099: bipush 2
      // 09a: aaload
      // 09b: checkcast a/m_
      // 09e: aload 8
      // 0a0: ldc2_w 577526011255554483
      // 0a3: lload 6
      // 0a5: invokedynamic N (Ljava/lang/Object;JJ)La/G2; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: aload 4
      // 0ac: ldc2_w 576977744396499990
      // 0af: lload 6
      // 0b1: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 4
      // 0b8: fload 5
      // 0ba: fload 12
      // 0bc: lload 9
      // 0be: bipush 4
      // 0bf: anewarray 4
      // 0c2: dup_x2
      // 0c3: dup_x2
      // 0c4: pop
      // 0c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c8: bipush 3
      // 0c9: swap
      // 0ca: aastore
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d0: bipush 2
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d8: bipush 1
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x1
      // 0dc: swap
      // 0dd: bipush 0
      // 0de: swap
      // 0df: aastore
      // 0e0: ldc2_w 583019358818757739
      // 0e3: lload 6
      // 0e5: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: astore 13
      // 0ec: ldc 14.0
      // 0ee: fload 5
      // 0f0: fmul
      // 0f1: fstore 14
      // 0f3: ldc 26.0
      // 0f5: fload 5
      // 0f7: fmul
      // 0f8: fstore 15
      // 0fa: fload 14
      // 0fc: fconst_2
      // 0fd: fmul
      // 0fe: fstore 16
      // 100: aload 13
      // 102: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 107: astore 17
      // 109: aload 17
      // 10b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 110: ifeq 14e
      // 113: aload 17
      // 115: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 11a: checkcast a/LW
      // 11d: astore 18
      // 11f: lload 6
      // 121: lconst_0
      // 122: lcmp
      // 123: iflt 149
      // 126: fload 16
      // 128: aload 11
      // 12a: ifnull 172
      // 12d: aload 18
      // 12f: ldc2_w 583838298322445186
      // 132: lload 6
      // 134: invokedynamic N (Ljava/lang/Object;JJ)F bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: aload 18
      // 13b: ldc2_w 584776871645469361
      // 13e: lload 6
      // 140: invokedynamic N (Ljava/lang/Object;JJ)F bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: fadd
      // 146: fadd
      // 147: fstore 16
      // 149: aload 11
      // 14b: ifnonnull 109
      // 14e: aload 3
      // 14f: ldc2_w 585338186594887341
      // 152: lload 6
      // 154: invokedynamic N (Ljava/lang/Object;JJ)La/pL; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: lload 6
      // 15b: ldc2_w 6810527727310520391
      // 15e: lcmp
      // 15f: ifgt 11a
      // 162: ldc2_w 582661290240432122
      // 165: lload 6
      // 167: invokedynamic N (Ljava/lang/Object;JJ)D bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: d2f
      // 16d: fload 16
      // 16f: fconst_2
      // 170: fdiv
      // 171: fsub
      // 172: fstore 17
      // 174: aload 3
      // 175: ldc2_w 585338186594887341
      // 178: lload 6
      // 17a: invokedynamic N (Ljava/lang/Object;JJ)La/pL; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ldc2_w 585182329911936693
      // 182: lload 6
      // 184: invokedynamic N (Ljava/lang/Object;JJ)D bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: d2f
      // 18a: ldc 18.0
      // 18c: fload 5
      // 18e: fmul
      // 18f: fsub
      // 190: fload 15
      // 192: fsub
      // 193: fconst_1
      // 194: fload 12
      // 196: fsub
      // 197: ldc 8.0
      // 199: fmul
      // 19a: fload 5
      // 19c: fmul
      // 19d: fadd
      // 19e: fstore 18
      // 1a0: aload 1
      // 1a1: fload 17
      // 1a3: fload 18
      // 1a5: fload 16
      // 1a7: fload 15
      // 1a9: fload 12
      // 1ab: fconst_0
      // 1ac: ldc 10.0
      // 1ae: fload 5
      // 1b0: fmul
      // 1b1: ldc2_w 576744790507232825
      // 1b4: lload 6
      // 1b6: invokedynamic ¤ (FJJ)La/N8; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: ldc 7.0
      // 1bd: ldc2_w 584585106047390693
      // 1c0: lload 6
      // 1c2: invokedynamic N (Ljava/lang/Object;FFFFFFLjava/lang/Object;FJJ)V bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: fload 17
      // 1c9: fload 14
      // 1cb: fadd
      // 1cc: fstore 19
      // 1ce: aload 13
      // 1d0: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1d5: astore 20
      // 1d7: aload 20
      // 1d9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1de: ifeq 227
      // 1e1: aload 20
      // 1e3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1e8: checkcast a/LW
      // 1eb: astore 21
      // 1ed: aload 11
      // 1ef: fload 19
      // 1f1: aload 21
      // 1f3: ldc2_w 583838298322445186
      // 1f6: lload 6
      // 1f8: invokedynamic N (Ljava/lang/Object;JJ)F bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: fadd
      // 1fe: fstore 19
      // 200: aload 21
      // 202: aload 1
      // 203: fload 19
      // 205: fload 18
      // 207: fload 15
      // 209: ldc2_w 582378132769534206
      // 20c: lload 6
      // 20e: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;FFFJJ)V bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: fload 19
      // 215: aload 21
      // 217: ldc2_w 584776871645469361
      // 21a: lload 6
      // 21c: invokedynamic N (Ljava/lang/Object;JJ)F bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: fadd
      // 222: fstore 19
      // 224: ifnonnull 1d7
      // 227: return
      // try (54 -> 60): 61 a/Pl
      // try (55 -> 66): 66 a/Pl
   }

   private static void Y(Object[] var0) {
      float var5 = (Float)var0[5];
      x var4 = (x)var0[3];
      f8 var3 = (f8)var0[2];
      long var6 = (Long)var0[1];
      pR var2 = (pR)var0[4];
      var6 = a ^ var6;
      long var8 = var6 ^ 104479376416356L;
      long var10 = var6 ^ 131972020186688L;
      int var12 = (int)((var6 ^ 9071529528751L) >>> 32);
      int var13 = (int)((var6 ^ 9071529528751L) << 32 >>> 32);
      long var14 = var6 ^ 18642619604113L;
      pL var16 = a<"N">(var3, var4, 4951223765382795705L, var6);

      try {
         if (var16 == null) {
            return;
         }
      } catch (Pl var22) {
         throw a<"¤">(var22, 4949732036448096036L, var6);
      }

      float var17 = a<"N">(var2, a<"y">(4950239087889593209L, var6), var4, 4948118528079458405L, var6);
      Object[] var10007 = new Object[]{null, null, null, var2, a<"y">(4950239087889593209L, var6), var13};
      var10007[2] = var17;
      var10007[1] = var12;
      var10007[0] = 0.75;
      double var18 = a<"¤">(var10007, 4949980957321704391L, var6);

      try {
         if (var18 <= 0.004) {
            return;
         }
      } catch (Pl var21) {
         throw a<"¤">(var21, 4949732036448096036L, var6);
      }

      Object[] var10003 = new Object[]{null, var8};
      var10003[0] = var17;
      float var20 = a<"¤">(var10003, 4950060903983454044L, var6) * a<"¤">(new Object[]{var14, var2}, 4950597488559740850L, var6);
      vH var10000 = (vH)var0[0];
      pL var10001 = a<"N">(var3, 4950815696760072710L, var6);
      pL var10002 = a<"N">(var3, 4950815696760072710L, var6);
      var10007 = new Object[]{null, null, var16, a<"¤">(new Object[]{var14, var2}, 4950597488559740850L, var6)};
      var10007[1] = var10;
      var10007[0] = var10002;
      a<"N">(
         var10000,
         var10001,
         a<"¤">(var10007, 4947427579767468485L, var6),
         4.0F * var5 * var20,
         14.0F * var5 * var20,
         11.0F * var5 * var20,
         a<"N">(a<"N">(var4, 4949637182265549168L, var6), var18, 4951136938175276014L, var6),
         4949942348339400558L,
         var6
      );
   }

   private static void T(Object[] var0) {
      x var2 = (x)var0[2];
      float var7 = (Float)var0[5];
      pR var1 = (pR)var0[4];
      f8 var3 = (f8)var0[1];
      long var4 = (Long)var0[3];
      vH var6 = (vH)var0[0];
      var4 = a ^ var4;
      long var8 = var4 ^ 19423227051232L;
      int var10 = (int)((var4 ^ 77981369888555L) >>> 32);
      int var11 = (int)((var4 ^ 77981369888555L) << 32 >>> 32);
      long var12 = var4 ^ 103735274143253L;
      long var14 = var4 ^ 108980590598169L;
      long var16 = var4 ^ 72814433784204L;
      AY[] var10000 = a<"¤">(2755001030397380973L, var4);
      float var19 = a<"N">(var1, a<"y">(2754408390961306346L, var4), var2, 2751542389492814561L, var4);
      Object[] var10008 = new Object[]{null, null, null, var1, a<"y">(2754408390961306346L, var4), var11};
      var10008[2] = var19;
      var10008[1] = var10;
      var10008[0] = 0.45;
      double var20 = a<"¤">(var10008, 2753269303339503939L, var4);
      AY[] var18 = var10000;

      try {
         if (var20 <= 0.004) {
            return;
         }
      } catch (Pl var28) {
         throw a<"¤">(var28, 2753024986721447328L, var4);
      }

      float var22 = a<"¤">(new Object[]{var12, var1}, 2751770307619009846L, var4);
      float var30 = 3.0F * var7;
      Object[] var10004 = new Object[]{null, var8};
      var10004[0] = var19;
      float var23 = var30 * a<"¤">(var10004, 2753503147806291416L, var4) * var22;
      Object[] var10006 = new Object[]{null, null, null, null, var23};
      var10006[3] = var22;
      var10006[2] = var2;
      var10006[1] = var3;
      var10006[0] = var14;
      ls var24 = a<"¤">(var10006, 2754927158318568150L, var4);

      label27: {
         try {
            var31 = var24;
            if (var18 == null) {
               break label27;
            }

            if (var24 == null) {
               return;
            }
         } catch (Pl var27) {
            throw a<"¤">(var27, 2753024986721447328L, var4);
         }

         var31 = var24;
      }

      float var25 = (float)a<"N">(var31, 2754814805461292567L, var4);
      float var26 = (float)a<"N">(var24, 2751985050950301897L, var4);
      Cx var10002 = a<"N">(var3, var2, 2752729323595817714L, var4);
      pL var10003 = a<"N">(var3, 2751868736227870850L, var4);
      var10008 = new Object[]{null, null, null, null, null, var26};
      var10008[4] = var25;
      var10008[3] = var22;
      var10008[2] = var10003;
      var10008[1] = var10002;
      var10008[0] = var16;
      a<"N">(
         var6,
         a<"¤">(var10008, 2753886366429169361L, var4),
         var25,
         var26,
         (float)a<"N">(var24, 2753834636700527196L, var4),
         (float)a<"N">(var24, 2753791254631782263L, var4),
         var23,
         a<"N">(a<"N">(var2, 2753083001718080500L, var4), var20, 2752181492885143914L, var4),
         2749692829006727383L,
         var4
      );
   }

   private static void y(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/pR
      // 007: astore 5
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 3
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Float
      // 019: invokevirtual java/lang/Float.floatValue ()F
      // 01c: fstore 2
      // 01d: pop
      // 01e: getstatic a/ix.a J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: lload 3
      // 025: dup2
      // 026: ldc2_w 40956758963343
      // 029: lxor
      // 02a: lstore 7
      // 02c: dup2
      // 02d: ldc2_w 125867712063300
      // 030: lxor
      // 031: dup2
      // 032: bipush 32
      // 034: lushr
      // 035: l2i
      // 036: istore 9
      // 038: dup2
      // 039: bipush 32
      // 03b: lshl
      // 03c: bipush 32
      // 03e: lushr
      // 03f: l2i
      // 040: istore 10
      // 042: pop2
      // 043: dup2
      // 044: ldc2_w 117430575150714
      // 047: lxor
      // 048: lstore 11
      // 04a: pop2
      // 04b: ldc2_w -1273236378318667518
      // 04e: lload 3
      // 04f: invokedynamic ¤ (JJ)[La/AY; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: aload 5
      // 056: ldc2_w -1271789702660875886
      // 059: lload 3
      // 05a: invokedynamic y (JJ)La/G2; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: aconst_null
      // 060: ldc2_w -1278945688167916914
      // 063: lload 3
      // 064: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: fstore 14
      // 06b: dconst_1
      // 06c: iload 9
      // 06e: fload 14
      // 070: aload 5
      // 072: ldc2_w -1271789702660875886
      // 075: lload 3
      // 076: invokedynamic y (JJ)La/G2; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: iload 10
      // 07d: bipush 6
      // 07f: anewarray 4
      // 082: dup_x1
      // 083: swap
      // 084: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 087: bipush 5
      // 088: swap
      // 089: aastore
      // 08a: dup_x1
      // 08b: swap
      // 08c: bipush 4
      // 08d: swap
      // 08e: aastore
      // 08f: dup_x1
      // 090: swap
      // 091: bipush 3
      // 092: swap
      // 093: aastore
      // 094: dup_x1
      // 095: swap
      // 096: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 099: bipush 2
      // 09a: swap
      // 09b: aastore
      // 09c: dup_x1
      // 09d: swap
      // 09e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a1: bipush 1
      // 0a2: swap
      // 0a3: aastore
      // 0a4: dup_x2
      // 0a5: dup_x2
      // 0a6: pop
      // 0a7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0aa: bipush 0
      // 0ab: swap
      // 0ac: aastore
      // 0ad: ldc2_w -1271519992888420052
      // 0b0: lload 3
      // 0b1: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: dstore 15
      // 0b8: astore 13
      // 0ba: dload 15
      // 0bc: aload 13
      // 0be: ifnull 128
      // 0c1: ldc2_w 0.004
      // 0c4: dcmpg
      // 0c5: ifgt 0e0
      // 0c8: goto 0d5
      // 0cb: ldc2_w -1271280400725727793
      // 0ce: lload 3
      // 0cf: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: return
      // 0d6: ldc2_w -1271280400725727793
      // 0d9: lload 3
      // 0da: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: ldc 8.0
      // 0e2: fload 2
      // 0e3: fmul
      // 0e4: fload 14
      // 0e6: lload 7
      // 0e8: bipush 2
      // 0e9: anewarray 4
      // 0ec: dup_x2
      // 0ed: dup_x2
      // 0ee: pop
      // 0ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f2: bipush 1
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: ldc2_w -1271884180473233993
      // 100: lload 3
      // 101: invokedynamic ¤ (Ljava/lang/Object;JJ)F bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: fmul
      // 107: lload 11
      // 109: aload 5
      // 10b: bipush 2
      // 10c: anewarray 4
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 1
      // 112: swap
      // 113: aastore
      // 114: dup_x2
      // 115: dup_x2
      // 116: pop
      // 117: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11a: bipush 0
      // 11b: swap
      // 11c: aastore
      // 11d: ldc2_w -1270168930873967271
      // 120: lload 3
      // 121: invokedynamic ¤ (Ljava/lang/Object;JJ)F bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: fmul
      // 127: f2d
      // 128: dstore 17
      // 12a: aload 0
      // 12b: bipush 1
      // 12c: aaload
      // 12d: checkcast a/f8
      // 130: ldc2_w -1270104581824560915
      // 133: lload 3
      // 134: invokedynamic N (Ljava/lang/Object;JJ)La/pL; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: astore 19
      // 13b: aload 0
      // 13c: bipush 0
      // 13d: aaload
      // 13e: checkcast a/_F
      // 141: aload 19
      // 143: ldc2_w -1272794397438430790
      // 146: lload 3
      // 147: invokedynamic N (Ljava/lang/Object;JJ)D bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: dload 17
      // 14e: ldc2_w 2.0
      // 151: ddiv
      // 152: dsub
      // 153: d2f
      // 154: aload 19
      // 156: ldc2_w -1270336854297059083
      // 159: lload 3
      // 15a: invokedynamic N (Ljava/lang/Object;JJ)D bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: dload 17
      // 161: ldc2_w 2.0
      // 164: ddiv
      // 165: dsub
      // 166: d2f
      // 167: dload 17
      // 169: d2f
      // 16a: ldc2_w -1278105971193689289
      // 16d: lload 3
      // 16e: invokedynamic y (JJ)La/od; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: dload 15
      // 175: ldc2_w -1270434103886411515
      // 178: lload 3
      // 179: invokedynamic N (Ljava/lang/Object;DJJ)La/od; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: ldc2_w -1271932992472616638
      // 181: lload 3
      // 182: invokedynamic N (Ljava/lang/Object;FFFLjava/lang/Object;JJ)V bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: return
      // try (111 -> 117): 118 a/Pl
      // try (114 -> 123): 123 a/Pl
   }

   private static @Nullable ls P(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 6
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast a/f8
      // 01d: astore 1
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast java/lang/Float
      // 024: invokevirtual java/lang/Float.floatValue ()F
      // 027: fstore 2
      // 028: pop
      // 029: getstatic a/ix.a J
      // 02c: lload 4
      // 02e: lxor
      // 02f: lstore 4
      // 031: lload 4
      // 033: dup2
      // 034: ldc2_w 56059867415848
      // 037: lxor
      // 038: lstore 7
      // 03a: pop2
      // 03b: aload 1
      // 03c: ldc2_w -5774566495147916946
      // 03f: lload 4
      // 041: invokedynamic N (Ljava/lang/Object;JJ)La/pL; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: astore 10
      // 048: ldc2_w -5775938539390746495
      // 04b: lload 4
      // 04d: invokedynamic ¤ (JJ)[La/AY; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc2_w 1.7976931348623157E308
      // 055: dstore 11
      // 057: astore 9
      // 059: ldc2_w 1.7976931348623157E308
      // 05c: dstore 13
      // 05e: ldc2_w -1.7976931348623157E308
      // 061: dstore 15
      // 063: ldc2_w -1.7976931348623157E308
      // 066: dstore 17
      // 068: aload 1
      // 069: aload 0
      // 06a: bipush 2
      // 06b: aaload
      // 06c: checkcast a/x
      // 06f: ldc2_w -5776276600452408806
      // 072: lload 4
      // 074: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;JJ)[La/pL; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: astore 19
      // 07b: aload 19
      // 07d: arraylength
      // 07e: istore 20
      // 080: bipush 0
      // 081: istore 21
      // 083: iload 21
      // 085: iload 20
      // 087: if_icmpge 173
      // 08a: aload 19
      // 08c: iload 21
      // 08e: aaload
      // 08f: astore 22
      // 091: lload 4
      // 093: ldc2_w 8316267926673567417
      // 096: lcmp
      // 097: ifge 09f
      // 09a: aload 9
      // 09c: ifnull 1a2
      // 09f: aload 22
      // 0a1: aload 9
      // 0a3: ifnull 11d
      // 0a6: goto 0b4
      // 0a9: ldc2_w -5775670857875200948
      // 0ac: lload 4
      // 0ae: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: ifnonnull 0df
      // 0b7: goto 0c5
      // 0ba: ldc2_w -5775670857875200948
      // 0bd: lload 4
      // 0bf: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 9
      // 0c7: lconst_0
      // 0c8: lload 4
      // 0ca: lcmp
      // 0cb: ifge 170
      // 0ce: ifnonnull 16b
      // 0d1: goto 0df
      // 0d4: ldc2_w -5775670857875200948
      // 0d7: lload 4
      // 0d9: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: aload 10
      // 0e1: lload 7
      // 0e3: aload 22
      // 0e5: fload 2
      // 0e6: bipush 4
      // 0e7: anewarray 4
      // 0ea: dup_x1
      // 0eb: swap
      // 0ec: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ef: bipush 3
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: bipush 2
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x2
      // 0f8: dup_x2
      // 0f9: pop
      // 0fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fd: bipush 1
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x1
      // 101: swap
      // 102: bipush 0
      // 103: swap
      // 104: aastore
      // 105: ldc2_w -5782479189024482643
      // 108: lload 4
      // 10a: invokedynamic ¤ (Ljava/lang/Object;JJ)La/pL; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: goto 11d
      // 112: ldc2_w -5775670857875200948
      // 115: lload 4
      // 117: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: astore 23
      // 11f: dload 11
      // 121: aload 23
      // 123: ldc2_w -5776692257004097479
      // 126: lload 4
      // 128: invokedynamic N (Ljava/lang/Object;JJ)D bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: invokestatic java/lang/Math.min (DD)D
      // 130: dstore 11
      // 132: dload 13
      // 134: aload 23
      // 136: ldc2_w -5774200082733784714
      // 139: lload 4
      // 13b: invokedynamic N (Ljava/lang/Object;JJ)D bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: invokestatic java/lang/Math.min (DD)D
      // 143: dstore 13
      // 145: dload 15
      // 147: aload 23
      // 149: ldc2_w -5776692257004097479
      // 14c: lload 4
      // 14e: invokedynamic N (Ljava/lang/Object;JJ)D bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: invokestatic java/lang/Math.max (DD)D
      // 156: dstore 15
      // 158: dload 17
      // 15a: aload 23
      // 15c: ldc2_w -5774200082733784714
      // 15f: lload 4
      // 161: invokedynamic N (Ljava/lang/Object;JJ)D bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: invokestatic java/lang/Math.max (DD)D
      // 169: dstore 17
      // 16b: iinc 21 1
      // 16e: aload 9
      // 170: ifnonnull 083
      // 173: lload 4
      // 175: lconst_0
      // 176: lcmp
      // 177: ifle 1a2
      // 17a: dload 11
      // 17c: aload 9
      // 17e: ifnull 1ad
      // 181: dload 15
      // 183: dcmpl
      // 184: ifle 1a2
      // 187: goto 195
      // 18a: ldc2_w -5775670857875200948
      // 18d: lload 4
      // 18f: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: aconst_null
      // 196: areturn
      // 197: ldc2_w -5775670857875200948
      // 19a: lload 4
      // 19c: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: fload 6
      // 1a4: f2d
      // 1a5: ldc2_w 0.5
      // 1a8: dmul
      // 1a9: ldc2_w 2.0
      // 1ac: dadd
      // 1ad: dstore 19
      // 1af: new a/ls
      // 1b2: dup
      // 1b3: dload 11
      // 1b5: dload 19
      // 1b7: dsub
      // 1b8: dload 13
      // 1ba: dload 19
      // 1bc: dsub
      // 1bd: dload 15
      // 1bf: dload 19
      // 1c1: dadd
      // 1c2: dload 17
      // 1c4: dload 19
      // 1c6: dadd
      // 1c7: invokespecial a/ls.<init> (DDDD)V
      // 1ca: areturn
      // try (77 -> 82): 83 a/Pl
      // try (79 -> 88): 89 a/Pl
      // try (87 -> 99): 100 a/Pl
      // try (93 -> 136): 137 a/Pl
      // try (173 -> 183): 184 a/Pl
      // try (180 -> 190): 190 a/Pl
   }

   private static Cx E(Object[] var0) {
      float var4 = (Float)var0[5];
      float var7 = (Float)var0[4];
      float var5 = (Float)var0[3];
      pL var3 = (pL)var0[2];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      double var8 = 1.0 / var5;
      Cx var10 = new Cx(
         var8,
         0.0,
         (var7 - a<"N">(var3, -6467114256967698004L, var1)) * var8,
         0.0,
         var8,
         (var4 - a<"N">(var3, -6464694367871751965L, var1)) * var8,
         0.0,
         0.0,
         1.0
      );
      return a<"N">(a<"N">(a<"N">(var10, -6465456012273954309L, var1), (Cx)var0[1], -6460824567158593388L, var1), var10, -6460824567158593388L, var1);
   }

   private static pL c(Object[] var0) {
      long var2 = (Long)var0[1];
      pL var4 = (pL)var0[0];
      float var1 = (Float)var0[3];
      var2 = a ^ var2;
      return a<"N">(var4, a<"N">(a<"N">((pL)var0[2], var4, 4254534982665873018L, var2), var1, 4260375545212140283L, var2), 4254671547374021222L, var2);
   }

   private static double Z(Object[] var0) {
      double var3 = (Double)var0[0];
      float var5 = (Float)var0[2];
      int var7 = (Integer)var0[1];
      int var2 = (Integer)var0[5];
      pR var6 = (pR)var0[3];
      long var8 = ((long)var7 << 32 | (long)var2 << 32 >>> 32) ^ a;
      double var10 = var3 * a<"¤">(a<"N">(var6, -7426960539179964541L, var8), 1.0, 0.35, -7426111216925691251L, var8);
      return a<"¤">(var5, var10, 1.0, -7426111216925691251L, var8)
         * a<"N">(var6, (G2)var0[4], -7428699547649443572L, var8)
         * a<"¤">(a<"N">(var6, -7429024492539141236L, var8), 0.0F, 1.0F, -7427287098949635217L, var8);
   }

   private static float J(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      return a<"¤">(a<"N">((pR)var0[1], 709551279515677362L, var2), 0.82F, 1.0F, 708254208251122145L, var2);
   }

   private static float q(Object[] var0) {
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      return a<"¤">((Float)var0[0], 1.0F, 1.5F, 802052508290503444L, var2);
   }

   private static List D(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 3
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 1
      // 020: dup
      // 021: bipush 0
      // 022: aaload
      // 023: checkcast a/n0
      // 026: astore 5
      // 028: pop
      // 029: getstatic a/ix.a J
      // 02c: lload 1
      // 02d: lxor
      // 02e: lstore 1
      // 02f: ldc2_w -353672466055127151
      // 032: lload 1
      // 033: invokedynamic ¤ (JJ)La/Wf; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: astore 7
      // 03a: aload 7
      // 03c: ldc2_w -352616365782061329
      // 03f: lload 1
      // 040: invokedynamic N (Ljava/lang/Object;JJ)La/pD; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ldc_w 255.0
      // 048: fload 4
      // 04a: fmul
      // 04b: f2d
      // 04c: ldc2_w -359875088589503744
      // 04f: lload 1
      // 050: invokedynamic N (Ljava/lang/Object;DJJ)La/pD; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 8
      // 057: ldc2_w -354516477949111230
      // 05a: lload 1
      // 05b: invokedynamic ¤ (JJ)[La/AY; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: aload 7
      // 062: ldc2_w -354437381088373502
      // 065: lload 1
      // 066: invokedynamic N (Ljava/lang/Object;JJ)La/pD; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc_w 255.0
      // 06e: fload 4
      // 070: fmul
      // 071: f2d
      // 072: ldc2_w -359875088589503744
      // 075: lload 1
      // 076: invokedynamic N (Ljava/lang/Object;DJJ)La/pD; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: astore 9
      // 07d: ldc2_w -360027792177821847
      // 080: lload 1
      // 081: invokedynamic y (JJ)La/FZ; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ldc 14.0
      // 088: fload 3
      // 089: fmul
      // 08a: ldc2_w -352012966329223796
      // 08d: lload 1
      // 08e: invokedynamic N (Ljava/lang/Object;FJJ)La/wi; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: astore 10
      // 095: astore 6
      // 097: ldc2_w -352351339521672594
      // 09a: lload 1
      // 09b: invokedynamic y (JJ)La/FZ; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc 14.0
      // 0a2: fload 3
      // 0a3: fmul
      // 0a4: ldc2_w -352012966329223796
      // 0a7: lload 1
      // 0a8: invokedynamic N (Ljava/lang/Object;FJJ)La/wi; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: astore 11
      // 0af: new java/util/ArrayList
      // 0b2: dup
      // 0b3: invokespecial java/util/ArrayList.<init> ()V
      // 0b6: astore 12
      // 0b8: aload 12
      // 0ba: new a/CFC
      // 0bd: dup
      // 0be: fconst_0
      // 0bf: aload 10
      // 0c1: aload 5
      // 0c3: ldc2_w -351736144578376245
      // 0c6: lload 1
      // 0c7: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 9
      // 0ce: invokespecial a/CFC.<init> (FLa/wi;Ljava/lang/String;La/pD;)V
      // 0d1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0d6: pop
      // 0d7: aload 5
      // 0d9: ldc2_w -352864396965974422
      // 0dc: lload 1
      // 0dd: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0e7: astore 13
      // 0e9: aload 13
      // 0eb: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0f0: ifeq 1f2
      // 0f3: aload 13
      // 0f5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0fa: checkcast a/Mj
      // 0fd: astore 14
      // 0ff: aload 14
      // 101: aload 6
      // 103: ifnull 158
      // 106: instanceof a/T9
      // 109: ifeq 156
      // 10c: goto 119
      // 10f: ldc2_w -352531668160499569
      // 112: lload 1
      // 113: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 12
      // 11b: new a/SS
      // 11e: dup
      // 11f: ldc 12.0
      // 121: fload 3
      // 122: fmul
      // 123: ldc 4.0
      // 125: fload 3
      // 126: fmul
      // 127: aload 8
      // 129: ldc2_w 0.5
      // 12c: ldc2_w -359692002456195164
      // 12f: lload 1
      // 130: invokedynamic N (Ljava/lang/Object;DJJ)La/pD; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: invokespecial a/SS.<init> (FFLa/pD;)V
      // 138: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 13d: lload 1
      // 13e: lconst_0
      // 13f: lcmp
      // 140: iflt 0f0
      // 143: pop
      // 144: aload 6
      // 146: ifnonnull 0e9
      // 149: goto 156
      // 14c: ldc2_w -352531668160499569
      // 14f: lload 1
      // 150: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aload 14
      // 158: checkcast a/H8
      // 15b: astore 15
      // 15d: aload 15
      // 15f: aload 6
      // 161: ifnull 18e
      // 164: ldc2_w -353807460405537174
      // 167: lload 1
      // 168: invokedynamic N (Ljava/lang/Object;JJ)La/od; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ifnonnull 18c
      // 170: goto 17d
      // 173: ldc2_w -352531668160499569
      // 176: lload 1
      // 177: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: aload 9
      // 17f: goto 1a7
      // 182: ldc2_w -352531668160499569
      // 185: lload 1
      // 186: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: aload 15
      // 18e: ldc2_w -353807460405537174
      // 191: lload 1
      // 192: invokedynamic N (Ljava/lang/Object;JJ)La/od; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ldc_w 255.0
      // 19a: fload 4
      // 19c: fmul
      // 19d: f2d
      // 19e: ldc2_w -353971596442613456
      // 1a1: lload 1
      // 1a2: invokedynamic N (Ljava/lang/Object;DJJ)La/od; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: astore 16
      // 1a9: aload 6
      // 1ab: aload 12
      // 1ad: new a/CFC
      // 1b0: dup
      // 1b1: ldc 12.0
      // 1b3: fload 3
      // 1b4: fmul
      // 1b5: aload 10
      // 1b7: aload 15
      // 1b9: ldc2_w -358162614651565764
      // 1bc: lload 1
      // 1bd: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: aload 16
      // 1c4: invokespecial a/CFC.<init> (FLa/wi;Ljava/lang/String;La/pD;)V
      // 1c7: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1cc: pop
      // 1cd: aload 12
      // 1cf: new a/CFC
      // 1d2: dup
      // 1d3: ldc 5.0
      // 1d5: fload 3
      // 1d6: fmul
      // 1d7: aload 11
      // 1d9: aload 15
      // 1db: ldc2_w -359566897040294256
      // 1de: lload 1
      // 1df: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ix.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: aload 8
      // 1e6: invokespecial a/CFC.<init> (FLa/wi;Ljava/lang/String;La/pD;)V
      // 1e9: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1ee: pop
      // 1ef: ifnonnull 0e9
      // 1f2: lload 1
      // 1f3: ldc2_w -8916244266741833237
      // 1f6: lcmp
      // 1f7: ifle 0e9
      // 1fa: aload 12
      // 1fc: areturn
      // try (111 -> 116): 117 a/Pl
      // try (114 -> 144): 145 a/Pl
      // try (152 -> 159): 160 a/Pl
      // try (155 -> 166): 166 a/Pl
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 51;
         case 1 -> 12;
         case 2 -> 25;
         case 3 -> 7;
         case 4 -> 50;
         case 5 -> 59;
         case 6 -> 46;
         case 7 -> 3;
         case 8 -> 17;
         case 9 -> 42;
         case 10 -> 35;
         case 11 -> 6;
         case 12 -> 18;
         case 13 -> 37;
         case 14 -> 52;
         case 15 -> 1;
         case 16 -> 28;
         case 17 -> 29;
         case 18 -> 57;
         case 19 -> 24;
         case 20 -> 47;
         case 21 -> 26;
         case 22 -> 56;
         case 23 -> 2;
         case 24 -> 8;
         case 25 -> 9;
         case 26 -> 62;
         case 27 -> 23;
         case 28 -> 30;
         case 29 -> 55;
         case 30 -> 14;
         case 31 -> 40;
         case 32 -> 58;
         case 33 -> 19;
         case 34 -> 39;
         case 35 -> 10;
         case 36 -> 13;
         case 37 -> 31;
         case 38 -> 45;
         case 39 -> 15;
         case 40 -> 63;
         case 41 -> 34;
         case 42 -> 61;
         case 43 -> 32;
         case 44 -> 0;
         case 45 -> 38;
         case 46 -> 27;
         case 47 -> 22;
         case 48 -> 4;
         case 49 -> 53;
         case 50 -> 33;
         case 51 -> 54;
         case 52 -> 43;
         case 53 -> 36;
         case 54 -> 49;
         case 55 -> 20;
         case 56 -> 60;
         case 57 -> 16;
         case 58 -> 21;
         case 59 -> 11;
         case 60 -> 44;
         case 61 -> 41;
         case 62 -> 48;
         default -> 5;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "H@fA";
      b[1] = ".e$\u000e";
      b[2] = "\fZ2wqlyz9x`#\u0018t2sdyl";
      b[3] = "@4_\u0011";
      b[4] = "Bln.";
      b[5] = "\u0005GVY";
      b[6] = ">\u0013~x|P^";
      b[7] = "\u0002-\u000f";
      b[8] = "Ak[^\u0004b!";
      b[9] = double.class;
      d[9] = "java/lang/Double";
      b[10] = "Q|9\u0007";
      b[11] = float.class;
      d[11] = "java/lang/Float";
      b[12] = "\u007f\u0005D\b&d";
      b[13] = "\u001ccD\r\u0001niCO\u0002\u0010!\bMD\t\u0014{|";
      b[14] = void.class;
      d[14] = "java/lang/Void";
      b[15] = "\u0013\u0014dkqNf4od`\u0001\u0007:dod[s";
      b[16] = "cS^#";
      b[17] = boolean.class;
      d[17] = "java/lang/Boolean";
      b[18] = ":fK/";
      b[19] = "\u0002QX\u000b.twqS\u0004?;\u0016\u007fX\u000f;ab";
      b[20] = "2\u0001L2?\u001fG!G=.P&/L6*\nR";
      b[21] = "\u001ef\u0005<";
      b[22] = "AKS9gA4kX6v\u000eUeS=rT!";
      b[23] = "\tT\bn";
      b[24] = "5m2=";
      b[25] = "L\u001e %w\t9>+*fFX0 !b\u001c,";
      b[26] = ";oy.\u00177NOr!\u0006x/Ay*\u0002\"[";
      b[27] = "\u000b\u0002S3";
      b[28] = "\tcG\"";
      b[29] = "p\u0017M\u000e";
      b[30] = "Ww\u0001()\"\"W\n'8mCY\u0001,<77";
      b[31] = "\u0013\u0012p$u7\r\u001ajk\u0017+\n\u0007";
      b[32] = "4?aG";
      b[33] = "oZZu";
      b[34] = "\u001d\u0011:_";
      b[35] = "'SiI";
      b[36] = "\u000fb$raG\u0004m5=\u001c_\u0017j<t";
      b[37] = "k!\u001c6";
      b[38] = "\u000e#QA";
      b[39] = "H&)w";
      b[40] = "O0\u0010\u001a";
      b[41] = "\u0000!\u0010M";
      b[42] = "2=n#k?G\u001de,zp&\u0013n'~*R";
      b[43] = ",\u0006C1(xY&H>978(C5=mL";
      b[44] = "9dU{]G2kD4<I9`@n";
      b[45] = "DD!\u001cTTICx\rkE\u0010Nd\r\u0010;IFy\\P\u0002\t\u001as\u001ek";
      b[46] = "?\u000e\"\u007f\ny4\rl%5k\trfr\bo%Cu!QxX";
      b[47] = "Vf\u001f\u0006QQH1\u0010\u0002)|30UFDPMfP\u0015W0\f.W\b\u0011]K4TG)\u000fKn\u001dBDHQmRz\u0016H\u000b$W\u0017QR\bkoEQ\bAn\u0002\u0002K\u000b\u000eVP\u0002\u0011B\u000b;\u0017\u0018\u0012\r38R\u0006\u0015\n\b7\u0006KE0Zm\u001e\u0005KKC=R\u0007)";
      b[48] = "'K\u001d:\u0012LdCGi(J\u0018DC5RRs\bG'\u00184&\u0018L\"N_j\u001c^h(\nz\u0017[>CF~\u0005\u0011X\u0016Vu\u0000G3ZRgJ!";
      b[49] = "z)N\u0010=FnjL\u0011Yl\u0011:M\u00156R*?\u001fI6\",>\u0019PfM!9@AY\u001dihS\u00144Zsk\u001c,";
      b[50] = "\nYn\\x7\\\\=O\u0018,l\u0005h\ru)\u0012Sm^fI\nYn\\x7\\\\=O\u0018";
      b[51] = "\u0016\rv+\u001bg\u0000P%wk\u0015oE3$\u00196\u0017\u00021v\u0004";
      b[52] = "vttZ@\u0017*{`\u0018.b\u0014.j\\\\\u001fyip_\u0013'vttZ@\u0017*{`\u0018.";
      b[53] = "\u001d:9g:\u001cJ$l~Z,r|7q \u0000\u001903cjf\u001d:9g:\u001cJ$l~Z";
      b[54] = "<RC\"2zzQ\u0017\"T6\u0006WH\u007f.,m\u001bLmdJ<RC\"2zzQ\u0017\"T";
      b[55] = "\u0015W\u000fbS\u0007\u001f_\u0003g0\u0012vX\u00059_\u0012M]We_bMW\u0016dS\u0005\u0015\u000b\u0012f0\u000bMC\u0016bK\u0012\u001d\u000f\u0014\u0000";
      b[56] = "\u001d\t)0\u0013\bJ\u0017|)s\u0019rO'&\t\u0014\u0019\u0003#4Cr\u001d\t)0\u0013\bJ\u0017|)s";
      b[57] = "e\u0001CTLn`\b\u001dSt\r^\u0001\u0013\u0012\u001b!e\u0004AN\u001bQc\u0005GWK>n\u0002\u001eFt; \u0005\u001f[\t*?\u0013\u0013+";
      b[58] = "\u0005\u000ey'S\u0005\u000e\r7}l\u0017\u0004r=*Q\u0013\u001fC.y\b\u0004b";
      b[59] = ">#=\u0003h\\;k7iu`&?&\u001bz\u000e$j%\t\u0004\t`#'\u000b\u007f\u00100o%i";
      b[60] = "?\u001c*\"\fR+_(#hTTZ=&\u001a\u000e9\u001d'%U6";
      b[61] = "\t\f<o#q\u0006Xq?\u0019\u0016g_}/%p\\P)bu";
      b[62] = "f\u000fD.+scGND,O~\u0013_69!|F\\$Gu8\u0017\u0011\"w3;C\u0011D";
      b[63] = "\u0000<}\u001eoC\u0014\u007f\u007f\u001f\u000b^k/~\u001bdWP*,Gd'";
      b[64] = "\ftXh%\n\u001a)\u000b4U|u<\u001dg'[\r{\u001f5:";
      b[65] = "~&Ev\u000e%{nO\u001c>\u0019f:^n\u001cwdo]|bp &_~\u0019ipj]\u001c";
      b[66] = "Qi\u001aGZ\u0005T`D@bUj>H\u0000\u001e\u0005\u00053OY\u000f:\f9\u001aU\u0002DZ<IFb";
      b[67] = "zbL|y\u0004$hXo\u0003l\u00158Z)q\rx\u007f@*>5*\u007f\u001ac;Xme\u0019,\u0003\nm?P)nMw<\u001f\u0011<M-u\u001a|{W.:\".{\rg?Oia\u000e(\u0007\u001di;G-jZs8\b\u0015eGw=[%9Hc\u007f5*\u007f\u001ac;Xme\u0019,\u0003\\.v]sxE~:_\u0011";
      b[68] = "&k#\u00035N#b}\u0004\r2\u001d<qDqNr1v\u001d`q':vLkAa9\"L\r";
      b[69] = "S\u0004aTs\b\u0014\u00063I\u001d5*G'\u001eoHG\u0000=\u001d pP\u001b=]~\u0012R\u001e/E\u001d";
      b[70] = "\rr\r`2w\u0001z\u0018=\u000bZl4\t=y+\u0001s\u0013>6\u0013";
      b[71] = "2U\u000f7urq]UdOt\r[Km=2`\u001cQnr\n2\u001c\u000b'wgu\u0006\bhO5u\\Am\"ro_\u000eUpr5\u0016\u000b87h6Y3";
      b[72] = "\u001fpa\u000bK\u001e\u001f3#\u00044<\u0002I!\u0000Y\u001b\u0005\"m\u0004KQc";
      b[73] = "zK\u0012@\u000fQ\"\u0017\u0016BlkAV\u0004\u0019\u0002KpEW@\u00156";
      b[74] = "T2;|\u0015\u0011[fv,/I:1%-ULQ}!?\u001f*T2;|\u0015\u0011[fv,/";
      b[75] = "vc,s\u001c60`xszx\u0000X{!\u0017|*37%\u00056L";
      b[76] = "\u0017\u00185\u0007\u0011\u0011\u0003[7\u0006u6|^\"\u0003\u0007M\u0011\u00198\u0000Hu";
      b[77] = "3V}z\u001aY6\u001ew\u00104e+Jfb\b\u000b)\u001fepvZ.\u001fj(\u001b\u001d4\u001c%\u0010";
      b[78] = "\u00064<G\u000bH\u0003=b@3\f=d;Q\u0003\u0011\r\"8\u0005\u0003w";
      b[79] = "g/W\u00002gbg]j\u000f[\u007f3L\u0018 5}fO\n^29/M\b%+icOj";
      b[80] = "\u0012=\u0003q!{\u0017u\t\u001b+G\n!\u0018i3)\bt\u001b{M.L=\u0019y67\u001cq\u001b\u001b";
      b[81] = "lo\u0006jDRl,De;p\u0010h\u001anAK{$\u001e|\u000b-";
      b[82] = "m8\u001eL,5m{\\CS\u001b\u0011?\u0002H),zs\u0006ZcJ";
      b[83] = "j\u0013;\u0003uvo[1iTJr\u000f \u001bg$pZ#\t\u0019,5^3\tgz0\r i";
      b[84] = " BP\u000ff]~HD\u001c\u001c7O\u0018FZnT\"_\\Y!lp_\u0006\u0010$\u00017E\u0005_\u001cS7\u001fLZq\u0014-\u001c\u0003bs\u0014#\\^\u0018$\nvE>\u000b'\u001d0EE\u0012wQ2'";
      b[85] = "\u0001\tP\u000biU\u0004AZa|i\u0019\u0015K\u0013{\u0007\u001b@H\u0001\u0005V\u001c@GYh\u0011\u0006C\ba";
      b[86] = "KFiW,pN\u00145W\\\u0005!@<\u00013;\u001aEn]3";
      b[87] = ".+&+?bvw\")\\d\u0015'b>#gn>2r!\u0005";
      b[88] = "M`\u0015\u0007\u0018\fAh\u0000Z!\u0007Eai]YP^!\u0004\u001aCS\u0011\u0019";
      b[89] = "U_\u000b0\u0019A\r\u0003\u000f2zYn^\u00115EY^H\u0017j\u0005&";
      b[90] = " 0\u0019\u0001*t%x\u0013k\u0014H8,\u0002\u00198&:y\u0001\u000bFv',\u0006\r-:#>Lk";
      b[91] = "\u0005\u0003&A\u0006A\u001bT)E~X`\tmTNFPOn\u0000N Z\b?\r\u0018\u0010\u001c\u000bk\r~\u001f\u0018\u000b$\u0005\u0013X\u0002\bk=AXXAnP\u0006B[\u000eV\u0002\u0006\u0018\u0012\u000b;E\u001c\u001b]38\u0000\u0002\u001cZ\b7TOL`ZmL\u0001B\u001bC=\u0000\u0003 ";
      b[92] = ".\u007f8(\u001dQmwb{'o\u0011q|rU\u0011|6fq\u001a).6<8\u001fDi,?w'\u0016ivvrJQsu9J\u0018Q)<<'_K*s\u0004";
      b[93] = "K\r`\u00187-I]e\u0004\u0006\u0016,^b\n}.V\t|_dN";
      b[94] = "\u0016UN\u0014\u0014h\u0013\u001dD~\u0011TJ\u001eK\u0013A*\u001eJ[\u0013xmIDFG\u00069\u001dTF~";
      b[95] = "\u0003\u001ep>\u0010T\u000e\u0019)//R>\u001eu>\u0013\u0001\u0005\u0011!sC;";
      b[96] = "GV`|-YG\u0015\"sR{|o w?\\]\u0004ls-\u0016;";
      b[97] = "D\u001c\tcT\bAT\u0003\t`4\\\u0000\u0012{FZ^U\u0011i8H\u0018\u0013\u0005vGH[Q\n\t";
      b[98] = "\neu\u0014 TR9q\u0016CB1<sJrK\t1x\r|3";
      b[99] = "{W7\u0001\u001f3y\u00072\u001d.;\u001c\u00045\u0013U0fS+FLP";
      b[100] = "F9Uq\u007f#J1@,F%'/Lz+=\u0016qFn8G\u00188\u0011f~*_\"\u0012)Fx_x[,+?E{\u0014\u0014y?\u001f2\u0011y>%\u001c})}}6X\"Rd-zZ@";
      b[101] = "cCp!o\u0017%@$!\tdYB\"x9Ai\u0004!,9'cCp!o\u0017%@$!\t";
      b[102] = "Nhuu[bKa+rc8u?'2\u001fb\u001a2 k\u000e]Hp62Y4\u0010y(;c";
      b[103] = "e\u0019\u001ah\u0002\u0006#\u001aNhdR_\u0018H1TPo^KeT6e\u0019\u001ah\u0002\u0006#\u001aNhd";
      b[104] = "R\u000edDrk\u0014\r0D\u0014%U53\u0016y!\u000e^\u007f\u0012kkh";
      b[105] = "!f5i\u001f6.2x9%hOe+8_k$)/*\u0015\r!f5i\u001f6.2x9%";
      b[106] = "O&lhB9Jt0h2\u007f% 9>]r\u001e%kb]";
      b[107] = "\u000fL\f<B0\u001b\u000f\u000e=&2d_\u000f9I$_Z]eIT[M[r\u001e9\u001cWX=&";
      b[108] = "K,oH\u0010C@/!\u0012/AkP=\u0011S\u0007\u0016k2E\u001eW,";
      b[109] = "-k8[$k(#21\u0004W5w#C697\" QH3-{bNx%+$\"1";
      b[110] = "/\u007fX\u0013XajmX\u001e>sUd\u001d\u0004@36fM\u0001\\\u0002";
      b[111] = "\u0006H\u0005g'*\u0012\u000b\u0007fC\u000bm\u000e\u0012c1v\u0000I\b`~N";
      b[112] = "\u001fd\fM\u0000lIa_^`Uy8\n\u001c\rr\u0007n\u000fO\u001e\u0012";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, ix.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(3144270543276878L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(3144270543276878L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(3144270543276878L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 230 && var8 != 240 && var8 != 'y' && var8 != 'E') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'y') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/ix" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
