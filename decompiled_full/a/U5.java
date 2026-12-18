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

public class U5 extends UU<dJ> {
   private static final int v;
   private static final int N;
   private static final int A;
   private static final int R;
   private static final int D;
   private static final float t = -1.0F;
   private @Nullable oN Q;
   private static int[] S;
   private static final long b = odd.tH(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final long[] q;
   private static final ConcurrentMap s;
   private static final Map u;
   private static final Object[] B = new Object[13];
   private static final String[] C = new String[13];

   public U5() {
      long var1 = b ^ 97131667673223L;
      super(d<"a">(7851, 162243478031482671L ^ var1), De.I, a<"e">(4097, 1375116566063707390L ^ var1), dJ::new);
   }

   @Override
   protected void J(oN var1) {
      this.Q = var1;
   }

   protected void y(dJ param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/U5.b J
      // 003: ldc2_w 8422452773327
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 52814898898095
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 37661209477196
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w 813984666423944307
      // 01d: lload 4
      // 01f: invokedynamic Ù (JJ)[I bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: invokevirtual a/U5.u ()V
      // 028: astore 10
      // 02a: aload 2
      // 02b: ifnonnull 03d
      // 02e: aconst_null
      // 02f: goto 04a
      // 032: ldc2_w 813881812490265990
      // 035: lload 4
      // 037: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: invokestatic a/ia.N ()La/ia;
      // 040: invokeinterface a/ia.t ()La/vq; 1
      // 045: invokeinterface a/vq.B ()La/Rr; 1
      // 04a: astore 11
      // 04c: aload 11
      // 04e: aload 10
      // 050: ifnull 077
      // 053: ifnonnull 075
      // 056: goto 064
      // 059: ldc2_w 813881812490265990
      // 05c: lload 4
      // 05e: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: getstatic a/S4.i La/S4;
      // 067: goto 090
      // 06a: ldc2_w 813881812490265990
      // 06d: lload 4
      // 06f: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 11
      // 077: lload 6
      // 079: dup2_x1
      // 07a: pop2
      // 07b: bipush 2
      // 07c: anewarray 142
      // 07f: dup_x1
      // 080: swap
      // 081: bipush 1
      // 082: swap
      // 083: aastore
      // 084: dup_x2
      // 085: dup_x2
      // 086: pop
      // 087: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08a: bipush 0
      // 08b: swap
      // 08c: aastore
      // 08d: invokestatic a/U5.H ([Ljava/lang/Object;)La/S4;
      // 090: astore 12
      // 092: aload 10
      // 094: ldc -1.0
      // 096: fstore 13
      // 098: ldc -1.0
      // 09a: fstore 14
      // 09c: aload 0
      // 09d: getfield a/U5.Q La/oN;
      // 0a0: astore 15
      // 0a2: ifnull 13f
      // 0a5: aload 0
      // 0a6: invokevirtual a/U5.q ()Z
      // 0a9: ifeq 12e
      // 0ac: goto 0ba
      // 0af: ldc2_w 813881812490265990
      // 0b2: lload 4
      // 0b4: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 11
      // 0bc: ifnull 12e
      // 0bf: goto 0cd
      // 0c2: ldc2_w 813881812490265990
      // 0c5: lload 4
      // 0c7: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: aload 15
      // 0cf: ifnull 12e
      // 0d2: goto 0e0
      // 0d5: ldc2_w 813881812490265990
      // 0d8: lload 4
      // 0da: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: fconst_1
      // 0e1: fstore 13
      // 0e3: aload 0
      // 0e4: aload 15
      // 0e6: invokevirtual a/oN.J ()La/qk;
      // 0e9: invokevirtual a/qk.s ()F
      // 0ec: lload 8
      // 0ee: dup2_x1
      // 0ef: pop2
      // 0f0: aload 11
      // 0f2: invokevirtual a/Rr.FQ ()Ljava/util/List;
      // 0f5: invokeinterface java/util/List.size ()I 1
      // 0fa: aload 12
      // 0fc: invokevirtual a/S4.tC ()F
      // 0ff: aload 0
      // 100: invokevirtual a/U5.z ()F
      // 103: fmul
      // 104: bipush 4
      // 105: anewarray 142
      // 108: dup_x1
      // 109: swap
      // 10a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 10d: bipush 3
      // 10e: swap
      // 10f: aastore
      // 110: dup_x1
      // 111: swap
      // 112: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 115: bipush 2
      // 116: swap
      // 117: aastore
      // 118: dup_x1
      // 119: swap
      // 11a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 11d: bipush 1
      // 11e: swap
      // 11f: aastore
      // 120: dup_x2
      // 121: dup_x2
      // 122: pop
      // 123: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 126: bipush 0
      // 127: swap
      // 128: aastore
      // 129: invokevirtual a/U5.W ([Ljava/lang/Object;)F
      // 12c: fstore 14
      // 12e: aload 1
      // 12f: getfield a/dJ.X La/L2;
      // 132: aload 12
      // 134: invokevirtual a/L2.y (Ljava/lang/Object;)V
      // 137: aload 1
      // 138: fload 13
      // 13a: fload 14
      // 13c: invokevirtual a/dJ.c (FF)V
      // 13f: aload 1
      // 140: aload 0
      // 141: invokevirtual a/U5.O ()Z
      // 144: aload 10
      // 146: ifnull 172
      // 149: ifeq 18c
      // 14c: goto 15a
      // 14f: ldc2_w 813881812490265990
      // 152: lload 4
      // 154: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: aload 12
      // 15c: invokevirtual a/S4.as ()Ljava/util/List;
      // 15f: invokeinterface java/util/List.isEmpty ()Z 1
      // 164: goto 172
      // 167: ldc2_w 813881812490265990
      // 16a: lload 4
      // 16c: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: aload 10
      // 174: ifnull 189
      // 177: ifne 18c
      // 17a: goto 188
      // 17d: ldc2_w 813881812490265990
      // 180: lload 4
      // 182: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: bipush 1
      // 189: goto 18d
      // 18c: bipush 0
      // 18d: invokevirtual a/dJ.J (Z)V
      // 190: aload 10
      // 192: ifnonnull 1ca
      // 195: ldc2_w 813568549478056402
      // 198: lload 4
      // 19a: invokedynamic Ù (JJ)Z bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ifeq 1bf
      // 1a2: goto 1b0
      // 1a5: ldc2_w 813881812490265990
      // 1a8: lload 4
      // 1aa: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: bipush 0
      // 1b1: goto 1c0
      // 1b4: ldc2_w 813881812490265990
      // 1b7: lload 4
      // 1b9: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: bipush 1
      // 1c0: ldc2_w 813788785584892848
      // 1c3: lload 4
      // 1c5: invokedynamic Ù (ZJJ)V bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: return
      // try (20 -> 24): 24 a/Pl
      // try (32 -> 36): 37 a/Pl
      // try (35 -> 43): 43 a/Pl
      // try (75 -> 79): 80 a/Pl
      // try (76 -> 86): 87 a/Pl
      // try (84 -> 93): 94 a/Pl
      // try (152 -> 158): 159 a/Pl
      // try (157 -> 166): 167 a/Pl
      // try (171 -> 174): 175 a/Pl
      // try (182 -> 189): 190 a/Pl
      // try (185 -> 196): 196 a/Pl
   }

   public boolean E() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/U5.b J
      // 03: ldc2_w 54266898038538
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8470967769698933430
      // 0b: lload 1
      // 0c: invokedynamic Ù (JJ)[I bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 38
      // 17: invokevirtual a/U5.O ()Z
      // 1a: ifeq 4c
      // 1d: goto 2a
      // 20: ldc2_w 8470791244598106947
      // 23: lload 1
      // 24: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 8470791244598106947
      // 31: lload 1
      // 32: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: invokevirtual a/U5.b ()La/cm;
      // 3b: ifnull 4c
      // 3e: bipush 1
      // 3f: goto 4d
      // 42: ldc2_w 8470791244598106947
      // 45: lload 1
      // 46: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: bipush 0
      // 4d: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 28): 28 a/Pl
   }

   private static S4 H(Object[] param0) {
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
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/Rr
      // 011: astore 3
      // 012: pop
      // 013: getstatic a/U5.b J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: invokestatic a/ia.N ()La/ia;
      // 01c: invokeinterface a/ia.K ()La/Lb; 1
      // 021: astore 5
      // 023: aload 3
      // 024: invokevirtual a/Rr.bu ()La/Bd;
      // 027: astore 6
      // 029: aload 5
      // 02b: aload 6
      // 02d: invokeinterface a/Lb.E (La/Bd;)I 2
      // 032: bipush 2
      // 033: imul
      // 034: istore 7
      // 036: aload 5
      // 038: sipush 25974
      // 03b: ldc2_w 7188940279427006185
      // 03e: lload 1
      // 03f: lxor
      // 040: invokedynamic e (IJ)Ljava/lang/String; bsm=a/U5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: invokeinterface a/Lb.Z (Ljava/lang/String;)I 2
      // 04a: bipush 2
      // 04b: imul
      // 04c: istore 8
      // 04e: iload 7
      // 050: istore 9
      // 052: ldc2_w -1917790675058718118
      // 055: lload 1
      // 056: invokedynamic Ù (JJ)[I bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: aload 3
      // 05c: invokevirtual a/Rr.FQ ()Ljava/util/List;
      // 05f: invokeinterface java/util/List.size ()I 1
      // 064: newarray 10
      // 066: astore 10
      // 068: bipush 0
      // 069: istore 11
      // 06b: astore 4
      // 06d: iload 11
      // 06f: aload 10
      // 071: arraylength
      // 072: if_icmpge 0f8
      // 075: aload 4
      // 077: lconst_0
      // 078: lload 1
      // 079: lcmp
      // 07a: ifgt 08b
      // 07d: ifnull 110
      // 080: aload 3
      // 081: invokevirtual a/Rr.FQ ()Ljava/util/List;
      // 084: iload 11
      // 086: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 08b: checkcast a/mi
      // 08e: astore 12
      // 090: aload 10
      // 092: iload 11
      // 094: aload 5
      // 096: aload 12
      // 098: invokevirtual a/mi.hX ()La/Bd;
      // 09b: invokeinterface a/Lb.E (La/Bd;)I 2
      // 0a0: bipush 2
      // 0a1: imul
      // 0a2: iastore
      // 0a3: aload 10
      // 0a5: iload 11
      // 0a7: iaload
      // 0a8: aload 4
      // 0aa: ifnull 0d2
      // 0ad: ifle 0d5
      // 0b0: goto 0bd
      // 0b3: ldc2_w -1917966070847386705
      // 0b6: lload 1
      // 0b7: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: iload 8
      // 0bf: aload 10
      // 0c1: iload 11
      // 0c3: iaload
      // 0c4: iadd
      // 0c5: goto 0d2
      // 0c8: ldc2_w -1917966070847386705
      // 0cb: lload 1
      // 0cc: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: goto 0d6
      // 0d5: bipush 0
      // 0d6: istore 13
      // 0d8: aload 4
      // 0da: iload 9
      // 0dc: aload 5
      // 0de: aload 12
      // 0e0: invokevirtual a/mi.hW ()La/Bd;
      // 0e3: invokeinterface a/Lb.E (La/Bd;)I 2
      // 0e8: bipush 2
      // 0e9: imul
      // 0ea: iload 13
      // 0ec: iadd
      // 0ed: invokestatic java/lang/Math.max (II)I
      // 0f0: istore 9
      // 0f2: iinc 11 1
      // 0f5: ifnonnull 06d
      // 0f8: iload 9
      // 0fa: sipush 17677
      // 0fd: lload 1
      // 0fe: lconst_0
      // 0ff: lcmp
      // 100: iflt 13c
      // 103: ldc2_w 8428107787823258602
      // 106: lload 1
      // 107: lxor
      // 108: invokedynamic a (IJ)I bsm=a/U5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: iadd
      // 10e: istore 11
      // 110: sipush 8717
      // 113: ldc2_w 8572508212971568352
      // 116: lload 1
      // 117: lxor
      // 118: invokedynamic a (IJ)I bsm=a/U5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: aload 10
      // 11f: arraylength
      // 120: sipush 8539
      // 123: ldc2_w 4681875604418265013
      // 126: lload 1
      // 127: lxor
      // 128: invokedynamic a (IJ)I bsm=a/U5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: imul
      // 12e: iadd
      // 12f: sipush 8717
      // 132: ldc2_w 8572508212971568352
      // 135: lload 1
      // 136: lxor
      // 137: invokedynamic a (IJ)I bsm=a/U5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: iadd
      // 13d: istore 12
      // 13f: new java/util/ArrayList
      // 142: dup
      // 143: bipush 1
      // 144: bipush 2
      // 145: aload 10
      // 147: arraylength
      // 148: imul
      // 149: iadd
      // 14a: invokespecial java/util/ArrayList.<init> (I)V
      // 14d: astore 13
      // 14f: aload 13
      // 151: new a/Mz
      // 154: dup
      // 155: aload 6
      // 157: ldc_w 14.0
      // 15a: iload 9
      // 15c: iload 7
      // 15e: isub
      // 15f: i2f
      // 160: fconst_2
      // 161: fdiv
      // 162: fadd
      // 163: invokestatic java/lang/Math.round (F)I
      // 166: i2f
      // 167: ldc_w 10.0
      // 16a: getstatic a/od.T La/od;
      // 16d: bipush 0
      // 16e: invokespecial a/Mz.<init> (La/Bd;FFLa/od;Z)V
      // 171: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 176: pop
      // 177: bipush 0
      // 178: istore 14
      // 17a: iload 14
      // 17c: aload 10
      // 17e: arraylength
      // 17f: if_icmpge 20a
      // 182: aload 3
      // 183: invokevirtual a/Rr.FQ ()Ljava/util/List;
      // 186: iload 14
      // 188: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 18d: checkcast a/mi
      // 190: astore 15
      // 192: aload 4
      // 194: sipush 10714
      // 197: ldc2_w 1265987942704772924
      // 19a: lload 1
      // 19b: lxor
      // 19c: invokedynamic a (IJ)I bsm=a/U5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: iload 14
      // 1a3: sipush 8539
      // 1a6: ldc2_w 4681875604418265013
      // 1a9: lload 1
      // 1aa: lxor
      // 1ab: invokedynamic a (IJ)I bsm=a/U5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: imul
      // 1b1: iadd
      // 1b2: istore 16
      // 1b4: aload 13
      // 1b6: new a/Mz
      // 1b9: dup
      // 1ba: aload 15
      // 1bc: invokevirtual a/mi.hW ()La/Bd;
      // 1bf: ldc_w 14.0
      // 1c2: iload 16
      // 1c4: i2f
      // 1c5: getstatic a/od.T La/od;
      // 1c8: bipush 0
      // 1c9: invokespecial a/Mz.<init> (La/Bd;FFLa/od;Z)V
      // 1cc: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1d1: pop
      // 1d2: aload 13
      // 1d4: new a/Mz
      // 1d7: dup
      // 1d8: aload 15
      // 1da: invokevirtual a/mi.hX ()La/Bd;
      // 1dd: iload 11
      // 1df: sipush 22276
      // 1e2: ldc2_w 8263507920344975845
      // 1e5: lload 1
      // 1e6: lxor
      // 1e7: invokedynamic a (IJ)I bsm=a/U5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: isub
      // 1ed: aload 10
      // 1ef: iload 14
      // 1f1: iaload
      // 1f2: isub
      // 1f3: i2f
      // 1f4: iload 16
      // 1f6: i2f
      // 1f7: getstatic a/od.T La/od;
      // 1fa: bipush 0
      // 1fb: invokespecial a/Mz.<init> (La/Bd;FFLa/od;Z)V
      // 1fe: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 203: pop
      // 204: iinc 14 1
      // 207: ifnonnull 17a
      // 20a: new a/S4
      // 20d: dup
      // 20e: aload 13
      // 210: iload 11
      // 212: i2f
      // 213: iload 12
      // 215: i2f
      // 216: invokespecial a/S4.<init> (Ljava/util/List;FF)V
      // 219: lconst_0
      // 21a: lload 1
      // 21b: lcmp
      // 21c: ifge 18d
      // 21f: areturn
      // try (68 -> 83): 84 a/Pl
      // try (82 -> 93): 94 a/Pl
   }

   private float W(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 6
      // 16: dup
      // 17: bipush 3
      // 18: aaload
      // 19: checkcast java/lang/Float
      // 1c: invokevirtual java/lang/Float.floatValue ()F
      // 1f: fstore 3
      // 20: dup
      // 21: bipush 0
      // 22: aaload
      // 23: checkcast java/lang/Long
      // 26: invokevirtual java/lang/Long.longValue ()J
      // 29: lstore 4
      // 2b: pop
      // 2c: getstatic a/U5.b J
      // 2f: lload 4
      // 31: lxor
      // 32: lstore 4
      // 34: iload 2
      // 35: sipush 8539
      // 38: ldc2_w 4681860450661440342
      // 3b: lload 4
      // 3d: lxor
      // 3e: invokedynamic a (IJ)I bsm=a/U5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: imul
      // 44: i2f
      // 45: aload 0
      // 46: invokevirtual a/U5.z ()F
      // 49: fmul
      // 4a: fstore 8
      // 4c: ldc2_w 108563317007281849
      // 4f: lload 4
      // 51: invokedynamic Ù (JJ)[I bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: fload 6
      // 58: fconst_2
      // 59: fdiv
      // 5a: fload 8
      // 5c: ldc_w 3.0
      // 5f: fdiv
      // 60: fadd
      // 61: fload 8
      // 63: fsub
      // 64: ldc_w 20.0
      // 67: aload 0
      // 68: invokevirtual a/U5.z ()F
      // 6b: fmul
      // 6c: fsub
      // 6d: fstore 9
      // 6f: fload 6
      // 71: fload 3
      // 72: fsub
      // 73: fstore 10
      // 75: astore 7
      // 77: fload 10
      // 79: aload 7
      // 7b: ifnull a9
      // 7e: fconst_0
      // 7f: fcmpl
      // 80: ifle ac
      // 83: goto 91
      // 86: ldc2_w 108392387975917388
      // 89: lload 4
      // 8b: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: fload 9
      // 93: fload 10
      // 95: fdiv
      // 96: fconst_0
      // 97: fconst_1
      // 98: invokestatic java/lang/Math.clamp (FFF)F
      // 9b: goto a9
      // 9e: ldc2_w 108392387975917388
      // a1: lload 4
      // a3: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/U5.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: goto ad
      // ac: fconst_0
      // ad: freturn
      // try (65 -> 71): 72 a/Pl
      // try (68 -> 82): 83 a/Pl
   }

   public static void P(int[] var0) {
      S = var0;
   }

   public static int[] d() {
      return S;
   }

   static {
      long var20 = b ^ 45579907369628L;
      g();
      int[] var10000 = new int[1];
      h<"Ù">(var10000, 4618628240231586438L, var20);
      Cipher var11;
      Cipher var24 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var24.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[2];
      int var16 = 0;
      String var15 = "zX\u0005Z°\u009e\u0099§öÂ\u0099oÎ\u0000&ð\u0013·\u0098\u0087Áæ.Î.X\u0097úðÇ\u008f\u009c\u0010Ö\u0016ÊV\u0096\u008a\u0085Ì::Ê¾xCÞá";
      int var17 = "zX\u0005Z°\u009e\u0099§öÂ\u0099oÎ\u0000&ð\u0013·\u0098\u0087Áæ.Î.X\u0097úðÇ\u008f\u009c\u0010Ö\u0016ÊV\u0096\u008a\u0085Ì::Ê¾xCÞá".length();
      char var14 = ' ';
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var31 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var31;
         if ((var13 += var14) >= var17) {
            d = var18;
            e = new ConcurrentHashMap();
            u = new HashMap(13);
            Cipher var0;
            Cipher var25 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var25.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[11];
            int var3 = 0;
            String var4 = "a8\u0097¦²\u0015\u0000\u0013Nò\u0080§/Ð\u008bc|äº4\u0098kT¡yªuáz\u0093\u000e\u009c\u0090Ø\u008c\u0011àI\u001cÂL¥\u0018ÕAÚ\u008e\u0006i727lÔ[]äÎÒAPXoãã\u009b\u0095Ì\u0090zqÍ";
            int var5 = "a8\u0097¦²\u0015\u0000\u0013Nò\u0080§/Ð\u008bc|äº4\u0098kT¡yªuáz\u0093\u000e\u009c\u0090Ø\u008c\u0011àI\u001cÂL¥\u0018ÕAÚ\u008e\u0006i727lÔ[]äÎÒAPXoãã\u009b\u0095Ì\u0090zqÍ"
               .length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var26 = var6;
               var10001 = var3++;
               long var34 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var37 = -1;

               while (true) {
                  long var8 = var34;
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
                  long var39 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var37) {
                     case 0:
                        var26[var10001] = var39;
                        if (var2 >= var5) {
                           q = var6;
                           s = new ConcurrentHashMap();
                           A = d<"a">(25608, var20 ^ 6297072915014557586L);
                           N = d<"a">(26621, var20 ^ 3982105329649097829L);
                           R = d<"a">(1516, var20 ^ 6827829825753480821L);
                           v = d<"a">(28940, var20 ^ 2969740911323548313L);
                           D = d<"a">(8066, var20 ^ 8967627200709354524L);
                           return;
                        }
                        break;
                     default:
                        var26[var10001] = var39;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "ô}Y\u001bIõ¡ö\u001d\u009eå\u001enÚr¾";
                        var5 = "ô}Y\u001bIõ¡ö\u001d\u009eå\u001enÚr¾".length();
                        var2 = 0;
                  }

                  byte var30 = var2;
                  var2 += 8;
                  var7 = var4.substring(var30, var2).getBytes("ISO-8859-1");
                  var26 = var6;
                  var10001 = var3++;
                  var34 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var37 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32510;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/U5", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/U5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15239;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = s.get(var14);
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
      long var5 = q[var3];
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
      Object[] var9 = (Object[])u.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            u.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/U5", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = s.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int c(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("c", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/U5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (C[var4] != null) {
         return var4;
      }

      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 20;
         case 2 -> 61;
         case 3 -> 16;
         case 4 -> 63;
         case 5 -> 25;
         case 6 -> 6;
         case 7 -> 1;
         case 8 -> 33;
         case 9 -> 2;
         case 10 -> 54;
         case 11 -> 32;
         case 12 -> 44;
         case 13 -> 38;
         case 14 -> 27;
         case 15 -> 59;
         case 16 -> 50;
         case 17 -> 31;
         case 18 -> 15;
         case 19 -> 48;
         case 20 -> 43;
         case 21 -> 52;
         case 22 -> 21;
         case 23 -> 12;
         case 24 -> 35;
         case 25 -> 47;
         case 26 -> 30;
         case 27 -> 49;
         case 28 -> 11;
         case 29 -> 46;
         case 30 -> 29;
         case 31 -> 60;
         case 32 -> 13;
         case 33 -> 41;
         case 34 -> 4;
         case 35 -> 45;
         case 36 -> 34;
         case 37 -> 26;
         case 38 -> 14;
         case 39 -> 28;
         case 40 -> 8;
         case 41 -> 40;
         case 42 -> 37;
         case 43 -> 7;
         case 44 -> 19;
         case 45 -> 0;
         case 46 -> 18;
         case 47 -> 17;
         case 48 -> 23;
         case 49 -> 5;
         case 50 -> 56;
         case 51 -> 36;
         case 52 -> 42;
         case 53 -> 57;
         case 54 -> 10;
         case 55 -> 53;
         case 56 -> 3;
         case 57 -> 9;
         case 58 -> 24;
         case 59 -> 22;
         case 60 -> 55;
         case 61 -> 51;
         case 62 -> 62;
         default -> 39;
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

      C[var4] = new String(var13);
      return var4;
   }

   private static void g() {
      B[0] = "J4+d";
      B[1] = "7$]T";
      B[2] = "iw10";
      B[3] = boolean.class;
      C[3] = "java/lang/Boolean";
      B[4] = void.class;
      C[4] = "java/lang/Void";
      B[5] = "\u0004}";
      B[6] = "H\u0002";
      B[7] = "d&oQu_o)~\u001e\u0014Qd\"zD";
      B[8] = "-JK\u000bP@=HJlP+y\u0018\n\rAD2\u0019ZW9\u0012q\u0018Z\u0014VYpH\u0000l";
      B[9] = " 99#y,hjd'\u001a:\u0019ah*v-ibb$sB#)y\"f<''>>\u001a";
      B[10] = "\u000epZP%C\u001er[7 (_~\u0012V+\u0018]yWQL";
      B[11] = "\u0019\u0003\u0005k\u001c\u0007\t\u0001\u0004\f-lH\rMm\u0012\\J\n\bjuV\u0006\u001f\u0017p\u000bR\bX\u000b\f";
      B[12] = "\n3]T\u001e\u001dB`\u0000P}\u00133k\f]\u0011\u001cCh\u0006S\u0014s";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = B[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(C[var4], false, U5.class.getClassLoader());
            B[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = C[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            B[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  B[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(528369620676406L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = C[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            B[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(528369620676406L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  B[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(528369620676406L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 165 && var8 != 181 && var8 != 186 && var8 != 'U') {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)B[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)B[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 186) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/U5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
