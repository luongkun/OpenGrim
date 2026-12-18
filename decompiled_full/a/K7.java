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
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class K7 {
   private static final double E = 20.0;
   private static final double Z = 256.0;
   private static final int P;
   private static final double T = 256.0;
   private final List<Rv> Y;
   private double l;
   private double j;
   private mz B;
   private static final long a = odd.Ds(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[13];
   private static final String[] f = new String[13];

   public K7() {
      long var1 = a ^ 38520338387793L;
      super();
      this.Y = new ArrayList<>(a<"d">(26445, 9133830163696559548L ^ var1));
   }

   public void y(mz param1, mz param2, float param3, float param4, int param5, KA param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/K7.a J
      // 003: ldc2_w 105380489554849
      // 006: lxor
      // 007: lstore 7
      // 009: ldc2_w -4375844121270924676
      // 00c: lload 7
      // 00e: invokedynamic ¥ (JJ)Z bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: aload 0
      // 015: getfield a/K7.l D
      // 018: aload 1
      // 019: aload 2
      // 01a: invokevirtual a/mz.F (La/mz;)D
      // 01d: iload 5
      // 01f: i2d
      // 020: dmul
      // 021: ldc2_w 20.0
      // 024: ddiv
      // 025: dadd
      // 026: ldc2_w 256.0
      // 029: invokestatic java/lang/Math.min (DD)D
      // 02c: putfield a/K7.l D
      // 02f: istore 9
      // 031: aload 0
      // 032: getfield a/K7.l D
      // 035: d2i
      // 036: istore 10
      // 038: iload 9
      // 03a: ifne 068
      // 03d: iload 10
      // 03f: ifgt 05c
      // 042: goto 050
      // 045: ldc2_w -4375926642045859696
      // 048: lload 7
      // 04a: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: return
      // 051: ldc2_w -4375926642045859696
      // 054: lload 7
      // 056: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 0
      // 05d: dup
      // 05e: getfield a/K7.l D
      // 061: iload 10
      // 063: i2d
      // 064: dsub
      // 065: putfield a/K7.l D
      // 068: fload 3
      // 069: f2d
      // 06a: ldc2_w 0.5
      // 06d: dmul
      // 06e: dstore 11
      // 070: fload 3
      // 071: fload 3
      // 072: fmul
      // 073: fload 4
      // 075: fload 4
      // 077: fmul
      // 078: fadd
      // 079: f2d
      // 07a: invokestatic java/lang/Math.sqrt (D)D
      // 07d: d2f
      // 07e: fstore 13
      // 080: bipush 0
      // 081: istore 14
      // 083: iload 14
      // 085: iload 10
      // 087: if_icmpge 152
      // 08a: aload 1
      // 08b: aload 2
      // 08c: dconst_0
      // 08d: dconst_1
      // 08e: invokestatic a/J1.P (DD)D
      // 091: invokevirtual a/mz.o (La/mz;D)La/mz;
      // 094: astore 15
      // 096: iload 9
      // 098: dload 11
      // 09a: dneg
      // 09b: dload 11
      // 09d: invokestatic a/J1.P (DD)D
      // 0a0: dstore 16
      // 0a2: dconst_0
      // 0a3: fload 4
      // 0a5: f2d
      // 0a6: invokestatic a/J1.P (DD)D
      // 0a9: dstore 18
      // 0ab: dload 11
      // 0ad: dneg
      // 0ae: dload 11
      // 0b0: invokestatic a/J1.P (DD)D
      // 0b3: dstore 20
      // 0b5: dload 16
      // 0b7: dload 11
      // 0b9: dadd
      // 0ba: fload 3
      // 0bb: f2d
      // 0bc: invokestatic a/Rv.a (DD)F
      // 0bf: fstore 22
      // 0c1: dload 18
      // 0c3: fload 4
      // 0c5: f2d
      // 0c6: invokestatic a/Rv.a (DD)F
      // 0c9: fstore 23
      // 0cb: aload 0
      // 0cc: getfield a/K7.Y Ljava/util/List;
      // 0cf: aload 15
      // 0d1: dload 16
      // 0d3: dload 18
      // 0d5: dload 20
      // 0d7: invokevirtual a/mz.x (DDD)La/mz;
      // 0da: aload 15
      // 0dc: dconst_0
      // 0dd: fload 4
      // 0df: f2d
      // 0e0: ldc2_w 0.5
      // 0e3: dmul
      // 0e4: dconst_0
      // 0e5: invokevirtual a/mz.x (DDD)La/mz;
      // 0e8: fload 13
      // 0ea: fload 22
      // 0ec: fload 23
      // 0ee: aload 6
      // 0f0: bipush 6
      // 0f2: anewarray 4
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 5
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ff: bipush 4
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 107: bipush 3
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 10f: bipush 2
      // 110: swap
      // 111: aastore
      // 112: dup_x1
      // 113: swap
      // 114: bipush 1
      // 115: swap
      // 116: aastore
      // 117: dup_x1
      // 118: swap
      // 119: bipush 0
      // 11a: swap
      // 11b: aastore
      // 11c: invokestatic a/K7.w ([Ljava/lang/Object;)La/Rv;
      // 11f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 124: pop
      // 125: iinc 14 1
      // 128: ifeq 083
      // 12b: ldc2_w -4376341940104292135
      // 12e: lload 7
      // 130: invokedynamic ¥ (JJ)Z bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ifeq 147
      // 138: bipush 0
      // 139: goto 148
      // 13c: ldc2_w -4375926642045859696
      // 13f: lload 7
      // 141: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: bipush 1
      // 148: ldc2_w -4375989892173599809
      // 14b: lload 7
      // 14d: invokedynamic ¥ (ZJJ)V bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: return
      // try (27 -> 31): 32 a/Pl
      // try (29 -> 37): 37 a/Pl
      // try (163 -> 169): 169 a/Pl
   }

   public void D(mz param1, float param2, int param3, Supplier<T> param4, KA param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/K7.a J
      // 003: ldc2_w 126772980016053
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w 5427343806762566248
      // 00c: lload 6
      // 00e: invokedynamic ¥ (JJ)Z bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: getfield a/K7.B La/mz;
      // 017: astore 9
      // 019: istore 8
      // 01b: aload 0
      // 01c: iload 8
      // 01e: ifne 075
      // 021: aload 1
      // 022: putfield a/K7.B La/mz;
      // 025: aload 9
      // 027: ifnull 066
      // 02a: goto 038
      // 02d: ldc2_w 5427322969081102468
      // 030: lload 6
      // 032: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: athrow
      // 038: aload 9
      // 03a: aload 1
      // 03b: invokevirtual a/mz.Q (La/mz;)D
      // 03e: iload 8
      // 040: ifne 098
      // 043: goto 051
      // 046: ldc2_w 5427322969081102468
      // 049: lload 6
      // 04b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: ldc2_w 256.0
      // 054: dcmpl
      // 055: ifle 07a
      // 058: goto 066
      // 05b: ldc2_w 5427322969081102468
      // 05e: lload 6
      // 060: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 0
      // 067: goto 075
      // 06a: ldc2_w 5427322969081102468
      // 06d: lload 6
      // 06f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: dconst_0
      // 076: putfield a/K7.j D
      // 079: return
      // 07a: aload 0
      // 07b: aload 0
      // 07c: getfield a/K7.j D
      // 07f: aload 9
      // 081: aload 1
      // 082: invokevirtual a/mz.F (La/mz;)D
      // 085: dadd
      // 086: fload 2
      // 087: ldc 4.0
      // 089: fmul
      // 08a: f2d
      // 08b: invokestatic java/lang/Math.min (DD)D
      // 08e: putfield a/K7.j D
      // 091: aload 0
      // 092: getfield a/K7.j D
      // 095: fload 2
      // 096: f2d
      // 097: ddiv
      // 098: d2i
      // 099: istore 10
      // 09b: iload 8
      // 09d: ifne 0ce
      // 0a0: iload 10
      // 0a2: ifgt 0bf
      // 0a5: goto 0b3
      // 0a8: ldc2_w 5427322969081102468
      // 0ab: lload 6
      // 0ad: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: return
      // 0b4: ldc2_w 5427322969081102468
      // 0b7: lload 6
      // 0b9: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 0
      // 0c0: dup
      // 0c1: getfield a/K7.j D
      // 0c4: iload 10
      // 0c6: i2d
      // 0c7: fload 2
      // 0c8: f2d
      // 0c9: dmul
      // 0ca: dsub
      // 0cb: putfield a/K7.j D
      // 0ce: aload 4
      // 0d0: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 0d5: checkcast a/T
      // 0d8: astore 11
      // 0da: aload 11
      // 0dc: iload 8
      // 0de: ifne 0f5
      // 0e1: ifnonnull 0f3
      // 0e4: goto 0f2
      // 0e7: ldc2_w 5427322969081102468
      // 0ea: lload 6
      // 0ec: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: return
      // 0f3: aload 11
      // 0f5: invokeinterface a/T.N ()F 1
      // 0fa: fstore 12
      // 0fc: bipush 0
      // 0fd: istore 13
      // 0ff: iload 13
      // 101: iload 10
      // 103: if_icmpge 1b1
      // 106: aload 9
      // 108: aload 1
      // 109: iload 13
      // 10b: i2d
      // 10c: dconst_1
      // 10d: dadd
      // 10e: iload 10
      // 110: i2d
      // 111: ddiv
      // 112: invokevirtual a/mz.o (La/mz;D)La/mz;
      // 115: astore 14
      // 117: aload 14
      // 119: dconst_0
      // 11a: aload 11
      // 11c: invokeinterface a/T.g ()F 1
      // 121: f2d
      // 122: ldc2_w 0.5
      // 125: dmul
      // 126: dconst_0
      // 127: invokevirtual a/mz.x (DDD)La/mz;
      // 12a: astore 15
      // 12c: bipush 0
      // 12d: istore 16
      // 12f: iload 16
      // 131: iload 3
      // 132: if_icmpge 1a9
      // 135: aload 11
      // 137: aload 14
      // 139: invokeinterface a/T.C (La/mz;)La/DY; 2
      // 13e: astore 17
      // 140: iload 8
      // 142: aload 0
      // 143: getfield a/K7.Y Ljava/util/List;
      // 146: aload 17
      // 148: invokevirtual a/DY.Bg ()La/mz;
      // 14b: aload 15
      // 14d: fload 12
      // 14f: aload 17
      // 151: invokevirtual a/DY.ug ()F
      // 154: aload 17
      // 156: invokevirtual a/DY.uB ()F
      // 159: aload 5
      // 15b: bipush 6
      // 15d: anewarray 4
      // 160: dup_x1
      // 161: swap
      // 162: bipush 5
      // 163: swap
      // 164: aastore
      // 165: dup_x1
      // 166: swap
      // 167: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 16a: bipush 4
      // 16b: swap
      // 16c: aastore
      // 16d: dup_x1
      // 16e: swap
      // 16f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 172: bipush 3
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17a: bipush 2
      // 17b: swap
      // 17c: aastore
      // 17d: dup_x1
      // 17e: swap
      // 17f: bipush 1
      // 180: swap
      // 181: aastore
      // 182: dup_x1
      // 183: swap
      // 184: bipush 0
      // 185: swap
      // 186: aastore
      // 187: invokestatic a/K7.w ([Ljava/lang/Object;)La/Rv;
      // 18a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 18f: pop
      // 190: ifne 1ac
      // 193: iinc 16 1
      // 196: iload 8
      // 198: ifeq 12f
      // 19b: goto 1a9
      // 19e: ldc2_w 5427322969081102468
      // 1a1: lload 6
      // 1a3: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: iinc 13 1
      // 1ac: iload 8
      // 1ae: ifeq 0ff
      // 1b1: ldc2_w 5427129299372687638
      // 1b4: lload 6
      // 1b6: invokedynamic ¥ (JJ)Z bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: ifne 1eb
      // 1be: iload 8
      // 1c0: ifeq 1e0
      // 1c3: goto 1d1
      // 1c6: ldc2_w 5427322969081102468
      // 1c9: lload 6
      // 1cb: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: bipush 0
      // 1d2: goto 1e1
      // 1d5: ldc2_w 5427322969081102468
      // 1d8: lload 6
      // 1da: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: bipush 1
      // 1e1: ldc2_w 5427655005732546084
      // 1e4: lload 6
      // 1e6: invokedynamic ¥ (ZJJ)V bsm=a/K7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: return
      // try (11 -> 18): 19 a/Pl
      // try (14 -> 28): 29 a/Pl
      // try (23 -> 36): 37 a/Pl
      // try (33 -> 42): 43 a/Pl
      // try (70 -> 74): 75 a/Pl
      // try (72 -> 80): 80 a/Pl
      // try (98 -> 102): 103 a/Pl
      // try (146 -> 200): 201 a/Pl
      // try (208 -> 214): 215 a/Pl
      // try (212 -> 221): 221 a/Pl
   }

   public void R(long var1) {
      Rv.n(this.Y, var1);
   }

   public List<Rv> H() {
      return this.Y;
   }

   public boolean q() {
      return this.Y.isEmpty();
   }

   private static Rv w(Object[] var0) {
      mz var4 = (mz)var0[0];
      KA var5 = (KA)var0[5];
      mz var7 = CNs.G(var4, (mz)var0[1], var5.kh());
      float var8 = CNs.a((Float)var0[2], var5.kh());
      float var9 = var5.kg() * J1.P(0.85F, 1.15F);
      long var10 = var5.ZO();
      long var12 = var10 - var5.ZD();
      return new Rv(var4, var7, var8, var9, var10, var5.Zs(), var12, var10, (Float)var0[3], (Float)var0[4], var5.b3());
   }

   static {
      a();
      long var0 = a ^ 43691380796292L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "®p\u0005´Ðo\u008d'%$8 ä\trô";
      int var7 = "®p\u0005´Ðo\u008d'%$8 ä\trô".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new ConcurrentHashMap();
      P = a<"d">(6847, var0 ^ 888725734194127002L);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31046;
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
         throw new RuntimeException("a/K7", var15);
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
         throw new RuntimeException("a/K7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 51;
         case 1 -> 56;
         case 2 -> 4;
         case 3 -> 47;
         case 4 -> 38;
         case 5 -> 32;
         case 6 -> 63;
         case 7 -> 7;
         case 8 -> 50;
         case 9 -> 2;
         case 10 -> 57;
         case 11 -> 31;
         case 12 -> 5;
         case 13 -> 29;
         case 14 -> 43;
         case 15 -> 1;
         case 16 -> 44;
         case 17 -> 37;
         case 18 -> 9;
         case 19 -> 48;
         case 20 -> 12;
         case 21 -> 16;
         case 22 -> 15;
         case 23 -> 6;
         case 24 -> 30;
         case 25 -> 55;
         case 26 -> 0;
         case 27 -> 14;
         case 28 -> 39;
         case 29 -> 59;
         case 30 -> 58;
         case 31 -> 18;
         case 32 -> 24;
         case 33 -> 53;
         case 34 -> 41;
         case 35 -> 36;
         case 36 -> 54;
         case 37 -> 11;
         case 38 -> 23;
         case 39 -> 20;
         case 40 -> 49;
         case 41 -> 40;
         case 42 -> 13;
         case 43 -> 33;
         case 44 -> 62;
         case 45 -> 45;
         case 46 -> 60;
         case 47 -> 22;
         case 48 -> 28;
         case 49 -> 26;
         case 50 -> 3;
         case 51 -> 42;
         case 52 -> 46;
         case 53 -> 61;
         case 54 -> 25;
         case 55 -> 10;
         case 56 -> 17;
         case 57 -> 21;
         case 58 -> 8;
         case 59 -> 52;
         case 60 -> 34;
         case 61 -> 19;
         case 62 -> 27;
         default -> 35;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "I6\rA";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "\u000e\"\u0002-";
      e[4] = "+5~\u001a";
      e[5] = "f\u001bN\r";
      e[6] = "M\f\u0001Q\u000b*F\u0003\u0010\u001ej$M\b\u0014D";
      e[7] = "\u001f\u000b\u0001.`XP\u0001\rI7g\u0016PU(<\u001d\u0016\u0005\r0Z^_\u0003\u0010.5_E\u001e\u000eI";
      e[8] = "\u0000TH>6\u007fT\u0017\r)TL:R\bh5c@R]0-\u0005";
      e[9] = "\u007f{#\u0010U\u0014+8f\u00077\u0016E}cFV\b?}6\u001eNn|40\u0003P\u0001}.-\u001d7";
      e[10] = "qOK\\\\X3\rS\rbKJIQV\u0000^-H\b\u0004\b\"q\u0012Z_\u001eEpK\bWb";
      e[11] = "\t\u0012\u0012\u0001D(F\u0018\u001ef#\u0017\u0000IF\u0007\u0018m\u0000\u001c\u001e\u001f~";
      e[12] = "fw3\u0006\\o24v\u0011>u\\qsP_s&q&\bG\u0015";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, K7.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(464515006605038L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(464515006605038L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(464515006605038L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 255 && var8 != 162 && var8 != 170 && var8 != 194) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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
         throw new RuntimeException("a/K7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
