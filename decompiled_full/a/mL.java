package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class mL {
   private static int f;
   private static int O;
   private static int z;
   private static long Y;
   private static long U;
   private static int y;
   private static double F;
   private final dw i;
   private final wH w;
   private final boolean N;
   private final @Nullable long[] C;
   private final @Nullable int[][] M;
   private final @Nullable int[][] D;
   private long q;
   private int h;
   private int[] g;
   private @Nullable i9 I;
   private int K;
   private final @Nullable nw u;
   private final int L;
   private int[] W;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static long[] j;
   private static ConcurrentMap k;
   private static Map l;
   private static Object[] m;
   private static String[] n;

   public mL(dw var1, wH var2, boolean var3) {
      this(var1, var2, var3, false);
   }

   public mL(dw param1, wH param2, boolean param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/mL.a J
      // 003: ldc2_w 103957874090068
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: invokespecial java/lang/Object.<init> ()V
      // 00d: aload 0
      // 00e: sipush 974
      // 011: ldc2_w 3175297572317817362
      // 014: lload 5
      // 016: lxor
      // 017: invokedynamic v (IJ)J bsm=a/mL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c: putfield a/mL.q J
      // 01f: aload 0
      // 020: sipush 7222
      // 023: ldc2_w 2946857787061400294
      // 026: lload 5
      // 028: lxor
      // 029: invokedynamic n (IJ)I bsm=a/mL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: newarray 10
      // 030: putfield a/mL.W [I
      // 033: aload 0
      // 034: aload 1
      // 035: aconst_null
      // 036: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 039: checkcast a/dw
      // 03c: putfield a/mL.i La/dw;
      // 03f: ldc2_w 3532751657653822665
      // 042: lload 5
      // 044: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 0
      // 04a: aload 2
      // 04b: aconst_null
      // 04c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 04f: checkcast a/wH
      // 052: putfield a/mL.w La/wH;
      // 055: astore 7
      // 057: aload 0
      // 058: iload 3
      // 059: aload 7
      // 05b: ifnull 091
      // 05e: putfield a/mL.N Z
      // 061: aload 0
      // 062: iload 4
      // 064: ifeq 096
      // 067: goto 075
      // 06a: ldc2_w 3539440512899282258
      // 06d: lload 5
      // 06f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: sipush 23382
      // 078: ldc2_w 8451387784136865160
      // 07b: lload 5
      // 07d: lxor
      // 07e: invokedynamic n (IJ)I bsm=a/mL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: goto 091
      // 086: ldc2_w 3539440512899282258
      // 089: lload 5
      // 08b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: newarray 11
      // 093: goto 097
      // 096: aconst_null
      // 097: putfield a/mL.C [J
      // 09a: aload 0
      // 09b: iload 4
      // 09d: aload 7
      // 09f: ifnull 0c1
      // 0a2: ifeq 0c7
      // 0a5: goto 0b3
      // 0a8: ldc2_w 3539440512899282258
      // 0ab: lload 5
      // 0ad: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: sipush 23382
      // 0b6: ldc2_w 8451387784136865160
      // 0b9: lload 5
      // 0bb: lxor
      // 0bc: invokedynamic n (IJ)I bsm=a/mL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: anewarray 129
      // 0c4: goto 0c8
      // 0c7: aconst_null
      // 0c8: putfield a/mL.M [[I
      // 0cb: aload 0
      // 0cc: iload 4
      // 0ce: aload 7
      // 0d0: ifnull 0f2
      // 0d3: ifeq 0f8
      // 0d6: goto 0e4
      // 0d9: ldc2_w 3539440512899282258
      // 0dc: lload 5
      // 0de: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: sipush 23382
      // 0e7: ldc2_w 8451387784136865160
      // 0ea: lload 5
      // 0ec: lxor
      // 0ed: invokedynamic n (IJ)I bsm=a/mL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: anewarray 129
      // 0f5: goto 0f9
      // 0f8: aconst_null
      // 0f9: putfield a/mL.D [[I
      // 0fc: aload 0
      // 0fd: iload 4
      // 0ff: ifeq 117
      // 102: new a/nw
      // 105: dup
      // 106: invokespecial a/nw.<init> ()V
      // 109: goto 118
      // 10c: ldc2_w 3539440512899282258
      // 10f: lload 5
      // 111: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: aconst_null
      // 118: putfield a/mL.u La/nw;
      // 11b: aload 0
      // 11c: iload 4
      // 11e: aload 7
      // 120: ifnull 1a1
      // 123: ifeq 1a4
      // 126: goto 134
      // 129: ldc2_w 3539440512899282258
      // 12c: lload 5
      // 12e: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: aload 2
      // 135: ldc2_w 3531246123066486930
      // 138: lload 5
      // 13a: invokedynamic V (JJ)La/ia; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: ldc2_w 3538551503837932468
      // 142: lload 5
      // 144: invokedynamic º (Ljava/lang/Object;JJ)La/CE3; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w 3531860391302042729
      // 14c: lload 5
      // 14e: invokedynamic g (JJ)La/CNM; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: ldc2_w 3532969974988162425
      // 156: lload 5
      // 158: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w 3532025781522079922
      // 160: lload 5
      // 162: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ldc2_w 3539367131410625487
      // 16a: lload 5
      // 16c: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ldc2_w 3532661529606541286
      // 174: lload 5
      // 176: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ldc2_w 3532146487176863097
      // 17e: lload 5
      // 180: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ldc2_w 3532661529606541286
      // 188: lload 5
      // 18a: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ior
      // 190: bipush -1
      // 191: ixor
      // 192: iand
      // 193: goto 1a1
      // 196: ldc2_w 3539440512899282258
      // 199: lload 5
      // 19b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: goto 1a5
      // 1a4: bipush 0
      // 1a5: putfield a/mL.L I
      // 1a8: aload 0
      // 1a9: aload 7
      // 1ab: ifnull 1d1
      // 1ae: getfield a/mL.C [J
      // 1b1: ifnull 1e5
      // 1b4: goto 1c2
      // 1b7: ldc2_w 3539440512899282258
      // 1ba: lload 5
      // 1bc: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: aload 0
      // 1c3: goto 1d1
      // 1c6: ldc2_w 3539440512899282258
      // 1c9: lload 5
      // 1cb: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: getfield a/mL.C [J
      // 1d4: sipush 974
      // 1d7: ldc2_w 3175297572317817362
      // 1da: lload 5
      // 1dc: lxor
      // 1dd: invokedynamic v (IJ)J bsm=a/mL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: invokestatic java/util/Arrays.fill ([JJ)V
      // 1e5: ldc2_w 3538258894107846039
      // 1e8: lload 5
      // 1ea: invokedynamic V (JJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ifeq 20d
      // 1f2: bipush 1
      // 1f3: newarray 10
      // 1f5: ldc2_w 3538125585405555871
      // 1f8: lload 5
      // 1fa: invokedynamic V (Ljava/lang/Object;JJ)V bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: goto 20d
      // 202: ldc2_w 3539440512899282258
      // 205: lload 5
      // 207: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: return
      // try (37 -> 45): 46 java/lang/IllegalStateException
      // try (41 -> 55): 56 java/lang/IllegalStateException
      // try (63 -> 69): 70 java/lang/IllegalStateException
      // try (82 -> 88): 89 java/lang/IllegalStateException
      // try (101 -> 109): 109 java/lang/IllegalStateException
      // try (114 -> 120): 121 java/lang/IllegalStateException
      // try (119 -> 157): 158 java/lang/IllegalStateException
      // try (164 -> 170): 171 java/lang/IllegalStateException
      // try (168 -> 176): 177 java/lang/IllegalStateException
      // try (188 -> 197): 198 java/lang/IllegalStateException
   }

   public void L(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/mL.a J
      // 003: ldc2_w 18274741863269
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 114821869238174
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 10584817355294
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 86904937042498
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w 5924367628464785400
      // 024: lload 4
      // 026: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 12
      // 02d: aload 0
      // 02e: aload 12
      // 030: ifnull 062
      // 033: getfield a/mL.u La/nw;
      // 036: ifnonnull 061
      // 039: goto 047
      // 03c: ldc2_w 5922181243288131171
      // 03f: lload 4
      // 041: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: new java/lang/IllegalStateException
      // 04a: dup
      // 04b: iload 1
      // 04c: iload 2
      // 04d: iload 3
      // 04e: pop
      // 04f: pop
      // 050: pop
      // 051: aconst_null
      // 052: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 055: athrow
      // 056: ldc2_w 5922181243288131171
      // 059: lload 4
      // 05b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 0
      // 062: iload 1
      // 063: iload 2
      // 064: iload 3
      // 065: ldc2_w 5921700724617698539
      // 068: lload 4
      // 06a: invokedynamic º (Ljava/lang/Object;IIIJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: istore 13
      // 071: aload 0
      // 072: aload 12
      // 074: ifnull 110
      // 077: getfield a/mL.u La/nw;
      // 07a: bipush 0
      // 07b: anewarray 4
      // 07e: ldc2_w 5923538992727598747
      // 081: lload 4
      // 083: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: aload 0
      // 089: getfield a/mL.W [I
      // 08c: arraylength
      // 08d: if_icmpne 0be
      // 090: goto 09e
      // 093: ldc2_w 5922181243288131171
      // 096: lload 4
      // 098: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 0
      // 09f: aload 0
      // 0a0: getfield a/mL.W [I
      // 0a3: aload 0
      // 0a4: getfield a/mL.W [I
      // 0a7: arraylength
      // 0a8: bipush 2
      // 0a9: imul
      // 0aa: invokestatic java/util/Arrays.copyOf ([II)[I
      // 0ad: putfield a/mL.W [I
      // 0b0: goto 0be
      // 0b3: ldc2_w 5922181243288131171
      // 0b6: lload 4
      // 0b8: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: aload 0
      // 0bf: getfield a/mL.W [I
      // 0c2: aload 0
      // 0c3: getfield a/mL.u La/nw;
      // 0c6: bipush 0
      // 0c7: anewarray 4
      // 0ca: ldc2_w 5923538992727598747
      // 0cd: lload 4
      // 0cf: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: iload 13
      // 0d6: iastore
      // 0d7: aload 0
      // 0d8: getfield a/mL.u La/nw;
      // 0db: iload 1
      // 0dc: iload 2
      // 0dd: iload 3
      // 0de: lload 10
      // 0e0: bipush 4
      // 0e1: anewarray 4
      // 0e4: dup_x2
      // 0e5: dup_x2
      // 0e6: pop
      // 0e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ea: bipush 3
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f2: bipush 2
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fa: bipush 1
      // 0fb: swap
      // 0fc: aastore
      // 0fd: dup_x1
      // 0fe: swap
      // 0ff: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 102: bipush 0
      // 103: swap
      // 104: aastore
      // 105: ldc2_w 5920249596179830276
      // 108: lload 4
      // 10a: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 0
      // 110: iload 1
      // 111: iload 2
      // 112: lload 8
      // 114: iload 3
      // 115: bipush 4
      // 116: anewarray 4
      // 119: dup_x1
      // 11a: swap
      // 11b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11e: bipush 3
      // 11f: swap
      // 120: aastore
      // 121: dup_x2
      // 122: dup_x2
      // 123: pop
      // 124: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 127: bipush 2
      // 128: swap
      // 129: aastore
      // 12a: dup_x1
      // 12b: swap
      // 12c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12f: bipush 1
      // 130: swap
      // 131: aastore
      // 132: dup_x1
      // 133: swap
      // 134: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 137: bipush 0
      // 138: swap
      // 139: aastore
      // 13a: invokevirtual a/mL.g ([Ljava/lang/Object;)[I
      // 13d: iload 1
      // 13e: iload 2
      // 13f: lload 6
      // 141: iload 3
      // 142: bipush 4
      // 143: anewarray 4
      // 146: dup_x1
      // 147: swap
      // 148: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14b: bipush 3
      // 14c: swap
      // 14d: aastore
      // 14e: dup_x2
      // 14f: dup_x2
      // 150: pop
      // 151: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 154: bipush 2
      // 155: swap
      // 156: aastore
      // 157: dup_x1
      // 158: swap
      // 159: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15c: bipush 1
      // 15d: swap
      // 15e: aastore
      // 15f: dup_x1
      // 160: swap
      // 161: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 164: bipush 0
      // 165: swap
      // 166: aastore
      // 167: invokestatic a/mL.i ([Ljava/lang/Object;)I
      // 16a: aload 0
      // 16b: getfield a/mL.L I
      // 16e: iastore
      // 16f: return
      // try (22 -> 27): 28 java/lang/IllegalStateException
      // try (25 -> 43): 43 java/lang/IllegalStateException
      // try (55 -> 68): 69 java/lang/IllegalStateException
      // try (58 -> 83): 84 java/lang/IllegalStateException
   }

   public void t() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/mL.a J
      // 003: ldc2_w 66974348230818
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 74875405956185
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 109694561288804
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 41606371887577
      // 01a: lxor
      // 01b: lstore 7
      // 01d: dup2
      // 01e: ldc2_w 71041614723683
      // 021: lxor
      // 022: lstore 9
      // 024: pop2
      // 025: ldc2_w 5904422037550826559
      // 028: lload 1
      // 029: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: astore 11
      // 030: aload 0
      // 031: aload 11
      // 033: ifnull 055
      // 036: getfield a/mL.u La/nw;
      // 039: ifnonnull 054
      // 03c: goto 049
      // 03f: ldc2_w 5902244396935976356
      // 042: lload 1
      // 043: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: return
      // 04a: ldc2_w 5902244396935976356
      // 04d: lload 1
      // 04e: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 0
      // 055: getfield a/mL.u La/nw;
      // 058: bipush 0
      // 059: anewarray 4
      // 05c: ldc2_w 5905220917569987932
      // 05f: lload 1
      // 060: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: bipush 1
      // 066: isub
      // 067: istore 12
      // 069: iload 12
      // 06b: iflt 13f
      // 06e: aload 0
      // 06f: getfield a/mL.u La/nw;
      // 072: lload 9
      // 074: iload 12
      // 076: bipush 2
      // 077: anewarray 4
      // 07a: dup_x1
      // 07b: swap
      // 07c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07f: bipush 1
      // 080: swap
      // 081: aastore
      // 082: dup_x2
      // 083: dup_x2
      // 084: pop
      // 085: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 088: bipush 0
      // 089: swap
      // 08a: aastore
      // 08b: ldc2_w 5904320875284529961
      // 08e: lload 1
      // 08f: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: lstore 13
      // 096: aload 11
      // 098: lload 13
      // 09a: ldc2_w 5906245941742087336
      // 09d: lload 1
      // 09e: invokedynamic V (JJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: istore 15
      // 0a5: lload 13
      // 0a7: ldc2_w 5902431711004464242
      // 0aa: lload 1
      // 0ab: invokedynamic V (JJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: istore 16
      // 0b2: lload 13
      // 0b4: ldc2_w 5904000838084615215
      // 0b7: lload 1
      // 0b8: invokedynamic V (JJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: istore 17
      // 0bf: ifnull 155
      // 0c2: aload 0
      // 0c3: iload 15
      // 0c5: iload 16
      // 0c7: lload 7
      // 0c9: iload 17
      // 0cb: bipush 4
      // 0cc: anewarray 4
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d4: bipush 3
      // 0d5: swap
      // 0d6: aastore
      // 0d7: dup_x2
      // 0d8: dup_x2
      // 0d9: pop
      // 0da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dd: bipush 2
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e5: bipush 1
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x1
      // 0e9: swap
      // 0ea: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ed: bipush 0
      // 0ee: swap
      // 0ef: aastore
      // 0f0: invokevirtual a/mL.g ([Ljava/lang/Object;)[I
      // 0f3: iload 15
      // 0f5: iload 16
      // 0f7: lload 3
      // 0f8: iload 17
      // 0fa: bipush 4
      // 0fb: anewarray 4
      // 0fe: dup_x1
      // 0ff: swap
      // 100: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 103: bipush 3
      // 104: swap
      // 105: aastore
      // 106: dup_x2
      // 107: dup_x2
      // 108: pop
      // 109: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10c: bipush 2
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x1
      // 110: swap
      // 111: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 114: bipush 1
      // 115: swap
      // 116: aastore
      // 117: dup_x1
      // 118: swap
      // 119: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11c: bipush 0
      // 11d: swap
      // 11e: aastore
      // 11f: invokestatic a/mL.i ([Ljava/lang/Object;)I
      // 122: aload 0
      // 123: getfield a/mL.W [I
      // 126: iload 12
      // 128: iaload
      // 129: iastore
      // 12a: aload 11
      // 12c: iinc 12 -1
      // 12f: ifnonnull 069
      // 132: goto 13f
      // 135: ldc2_w 5902244396935976356
      // 138: lload 1
      // 139: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: aload 0
      // 140: getfield a/mL.u La/nw;
      // 143: lload 5
      // 145: bipush 1
      // 146: anewarray 4
      // 149: dup_x2
      // 14a: dup_x2
      // 14b: pop
      // 14c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14f: bipush 0
      // 150: swap
      // 151: aastore
      // 152: invokevirtual a/nw.D ([Ljava/lang/Object;)V
      // 155: return
      // try (26 -> 31): 32 java/lang/IllegalStateException
      // try (29 -> 37): 37 java/lang/IllegalStateException
      // try (92 -> 166): 167 java/lang/IllegalStateException
   }

   public boolean M(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 105724624156775
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 65672745020962
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w -6253841539028321030
      // 16: lload 4
      // 18: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 8
      // 1f: aload 0
      // 20: aload 8
      // 22: ifnull 48
      // 25: getfield a/mL.u La/nw;
      // 28: ifnull 99
      // 2b: goto 39
      // 2e: ldc2_w -6256167493468000927
      // 31: lload 4
      // 33: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: goto 48
      // 3d: ldc2_w -6256167493468000927
      // 40: lload 4
      // 42: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getfield a/mL.u La/nw;
      // 4b: iload 1
      // 4c: iload 2
      // 4d: iload 3
      // 4e: lload 6
      // 50: bipush 4
      // 51: anewarray 4
      // 54: dup_x2
      // 55: dup_x2
      // 56: pop
      // 57: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a: bipush 3
      // 5b: swap
      // 5c: aastore
      // 5d: dup_x1
      // 5e: swap
      // 5f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 62: bipush 2
      // 63: swap
      // 64: aastore
      // 65: dup_x1
      // 66: swap
      // 67: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6a: bipush 1
      // 6b: swap
      // 6c: aastore
      // 6d: dup_x1
      // 6e: swap
      // 6f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 72: bipush 0
      // 73: swap
      // 74: aastore
      // 75: ldc2_w -6254443196044480558
      // 78: lload 4
      // 7a: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: aload 8
      // 81: ifnull 96
      // 84: ifeq 99
      // 87: goto 95
      // 8a: ldc2_w -6256167493468000927
      // 8d: lload 4
      // 8f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: bipush 1
      // 96: goto 9a
      // 99: bipush 0
      // 9a: ireturn
      // try (14 -> 19): 20 java/lang/IllegalStateException
      // try (17 -> 25): 26 java/lang/IllegalStateException
      // try (30 -> 68): 69 java/lang/IllegalStateException
   }

   public boolean y(int param1, int param2, int param3, dT param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 45944699028748
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 1467801498174865809
      // 0c: lload 5
      // 0e: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: iload 1
      // 17: iload 2
      // 18: iload 3
      // 19: ldc2_w 1461174230217038466
      // 1c: lload 5
      // 1e: invokedynamic º (Ljava/lang/Object;IIIJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 7
      // 25: ifnull 55
      // 28: aload 4
      // 2a: ldc2_w 1467891679254932158
      // 2d: lload 5
      // 2f: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: iand
      // 35: ifeq 58
      // 38: goto 46
      // 3b: ldc2_w 1461111457266782218
      // 3e: lload 5
      // 40: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: bipush 1
      // 47: goto 55
      // 4a: ldc2_w 1461111457266782218
      // 4d: lload 5
      // 4f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: goto 59
      // 58: bipush 0
      // 59: ireturn
      // try (8 -> 23): 24 java/lang/IllegalStateException
      // try (17 -> 29): 30 java/lang/IllegalStateException
   }

   public int t(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/mL.a J
      // 003: ldc2_w 46974515042036
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 90477723214351
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 56657202667407
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 124400863117489
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w 5163006299339788905
      // 024: lload 4
      // 026: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 12
      // 02d: aload 0
      // 02e: aload 12
      // 030: ifnull 073
      // 033: getfield a/mL.M [[I
      // 036: ifnonnull 072
      // 039: goto 047
      // 03c: ldc2_w 5169827057049043954
      // 03f: lload 4
      // 041: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: aload 0
      // 048: getfield a/mL.w La/wH;
      // 04b: aload 0
      // 04c: getfield a/mL.i La/dw;
      // 04f: iload 1
      // 050: iload 2
      // 051: iload 3
      // 052: ldc2_w 5169677615969888106
      // 055: lload 4
      // 057: invokedynamic º (Ljava/lang/Object;IIIJJ)La/i9; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w 5162306639319356946
      // 05f: lload 4
      // 061: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ireturn
      // 067: ldc2_w 5169827057049043954
      // 06a: lload 4
      // 06c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 0
      // 073: iload 1
      // 074: iload 2
      // 075: lload 8
      // 077: iload 3
      // 078: bipush 4
      // 079: anewarray 4
      // 07c: dup_x1
      // 07d: swap
      // 07e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 081: bipush 3
      // 082: swap
      // 083: aastore
      // 084: dup_x2
      // 085: dup_x2
      // 086: pop
      // 087: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08a: bipush 2
      // 08b: swap
      // 08c: aastore
      // 08d: dup_x1
      // 08e: swap
      // 08f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 092: bipush 1
      // 093: swap
      // 094: aastore
      // 095: dup_x1
      // 096: swap
      // 097: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09a: bipush 0
      // 09b: swap
      // 09c: aastore
      // 09d: invokevirtual a/mL.g ([Ljava/lang/Object;)[I
      // 0a0: astore 13
      // 0a2: iload 1
      // 0a3: iload 2
      // 0a4: lload 6
      // 0a6: iload 3
      // 0a7: bipush 4
      // 0a8: anewarray 4
      // 0ab: dup_x1
      // 0ac: swap
      // 0ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b0: bipush 3
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x2
      // 0b4: dup_x2
      // 0b5: pop
      // 0b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b9: bipush 2
      // 0ba: swap
      // 0bb: aastore
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c9: bipush 0
      // 0ca: swap
      // 0cb: aastore
      // 0cc: invokestatic a/mL.i ([Ljava/lang/Object;)I
      // 0cf: istore 14
      // 0d1: aload 13
      // 0d3: iload 14
      // 0d5: iaload
      // 0d6: istore 15
      // 0d8: iload 15
      // 0da: aload 12
      // 0dc: ifnull 227
      // 0df: ifne 225
      // 0e2: goto 0f0
      // 0e5: ldc2_w 5169827057049043954
      // 0e8: lload 4
      // 0ea: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 0
      // 0f1: aload 12
      // 0f3: ifnull 18e
      // 0f6: goto 104
      // 0f9: ldc2_w 5169827057049043954
      // 0fc: lload 4
      // 0fe: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: getfield a/mL.u La/nw;
      // 107: ifnull 17f
      // 10a: goto 118
      // 10d: ldc2_w 5169827057049043954
      // 110: lload 4
      // 112: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aload 0
      // 119: aload 12
      // 11b: ifnull 18e
      // 11e: goto 12c
      // 121: ldc2_w 5169827057049043954
      // 124: lload 4
      // 126: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: getfield a/mL.u La/nw;
      // 12f: iload 1
      // 130: iload 2
      // 131: iload 3
      // 132: lload 10
      // 134: bipush 4
      // 135: anewarray 4
      // 138: dup_x2
      // 139: dup_x2
      // 13a: pop
      // 13b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13e: bipush 3
      // 13f: swap
      // 140: aastore
      // 141: dup_x1
      // 142: swap
      // 143: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 146: bipush 2
      // 147: swap
      // 148: aastore
      // 149: dup_x1
      // 14a: swap
      // 14b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14e: bipush 1
      // 14f: swap
      // 150: aastore
      // 151: dup_x1
      // 152: swap
      // 153: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: ldc2_w 5161278632182284609
      // 15c: lload 4
      // 15e: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ifeq 17f
      // 166: goto 174
      // 169: ldc2_w 5169827057049043954
      // 16c: lload 4
      // 16e: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: aload 0
      // 175: getfield a/mL.L I
      // 178: istore 15
      // 17a: aload 12
      // 17c: ifnonnull 1ea
      // 17f: aload 0
      // 180: goto 18e
      // 183: ldc2_w 5169827057049043954
      // 186: lload 4
      // 188: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: getfield a/mL.i La/dw;
      // 191: iload 1
      // 192: iload 2
      // 193: iload 3
      // 194: ldc2_w 5169677615969888106
      // 197: lload 4
      // 199: invokedynamic º (Ljava/lang/Object;IIIJJ)La/i9; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: astore 16
      // 1a0: aload 12
      // 1a2: ifnull 1d0
      // 1a5: aload 16
      // 1a7: aload 0
      // 1a8: getfield a/mL.I La/i9;
      // 1ab: if_acmpeq 1e4
      // 1ae: goto 1bc
      // 1b1: ldc2_w 5169827057049043954
      // 1b4: lload 4
      // 1b6: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: athrow
      // 1bc: aload 0
      // 1bd: aload 16
      // 1bf: putfield a/mL.I La/i9;
      // 1c2: goto 1d0
      // 1c5: ldc2_w 5169827057049043954
      // 1c8: lload 4
      // 1ca: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: athrow
      // 1d0: aload 0
      // 1d1: aload 0
      // 1d2: getfield a/mL.w La/wH;
      // 1d5: aload 16
      // 1d7: ldc2_w 5162306639319356946
      // 1da: lload 4
      // 1dc: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: putfield a/mL.K I
      // 1e4: aload 0
      // 1e5: getfield a/mL.K I
      // 1e8: istore 15
      // 1ea: getstatic a/mL.Q Z
      // 1ed: aload 12
      // 1ef: ifnull 205
      // 1f2: ifne 21e
      // 1f5: goto 203
      // 1f8: ldc2_w 5169827057049043954
      // 1fb: lload 4
      // 1fd: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: iload 15
      // 205: ifne 21e
      // 208: new java/lang/AssertionError
      // 20b: dup
      // 20c: getstatic a/mL.b Ljava/lang/String;
      // 20f: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 212: athrow
      // 213: ldc2_w 5169827057049043954
      // 216: lload 4
      // 218: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: athrow
      // 21e: aload 13
      // 220: iload 14
      // 222: iload 15
      // 224: iastore
      // 225: iload 15
      // 227: ireturn
      // try (22 -> 27): 28 java/lang/IllegalStateException
      // try (25 -> 46): 46 java/lang/IllegalStateException
      // try (121 -> 125): 126 java/lang/IllegalStateException
      // try (124 -> 133): 134 java/lang/IllegalStateException
      // try (130 -> 140): 141 java/lang/IllegalStateException
      // try (138 -> 148): 149 java/lang/IllegalStateException
      // try (145 -> 189): 190 java/lang/IllegalStateException
      // try (197 -> 200): 201 java/lang/IllegalStateException
      // try (213 -> 219): 220 java/lang/IllegalStateException
      // try (215 -> 227): 228 java/lang/IllegalStateException
      // try (243 -> 247): 248 java/lang/IllegalStateException
      // try (253 -> 259): 259 java/lang/IllegalStateException
   }

   private native int[] g(Object[] var1);

   private static native int i(Object[] var0);

   private static long L(Object[] var0) {
      int var2 = (Integer)var0[2];
      int var4 = (Integer)var0[4];
      int var5 = (Integer)var0[3];
      int var3 = (Integer)var0[1];
      int var1 = (Integer)var0[5];
      int var6 = (Integer)var0[0];
      long var7 = ((long)var5 << 56 | (long)var4 << 32 >>> 8 | (long)var1 << 40 >>> 40) ^ a;
      return (long)(var6 & a<"n">(26178, 3247369487944650736L ^ var7)) << a<"n">(16824, 1963463802691889160L ^ var7)
         | (long)(var2 & a<"n">(26178, 3247369487944650736L ^ var7)) << a<"n">(11644, 5452978062673528005L ^ var7)
         | var3 + a<"n">(24541, 342737507677779553L ^ var7) & a<"n">(7500, 6151783103112279293L ^ var7);
   }

   public boolean D(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 140541234191195
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 723385967970344902
      // 0c: lload 4
      // 0e: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: iload 1
      // 17: iload 2
      // 18: iload 3
      // 19: ldc2_w 725207236232250581
      // 1c: lload 4
      // 1e: invokedynamic º (Ljava/lang/Object;IIIJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 6
      // 25: ifnull 72
      // 28: ldc2_w 725496227249211584
      // 2b: lload 4
      // 2d: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ldc2_w 723295785958896873
      // 35: lload 4
      // 37: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ldc2_w 723836932092405366
      // 3f: lload 4
      // 41: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: ldc2_w 723295785958896873
      // 49: lload 4
      // 4b: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ior
      // 51: iand
      // 52: ifeq 75
      // 55: goto 63
      // 58: ldc2_w 725571271089442397
      // 5b: lload 4
      // 5d: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: bipush 1
      // 64: goto 72
      // 67: ldc2_w 725571271089442397
      // 6a: lload 4
      // 6c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: goto 76
      // 75: bipush 0
      // 76: ireturn
      // try (8 -> 32): 33 java/lang/IllegalStateException
      // try (17 -> 38): 39 java/lang/IllegalStateException
   }

   public boolean s(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 61638133450631
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -7577943634645597414
      // 0c: lload 4
      // 0e: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: iload 1
      // 17: iload 2
      // 18: iload 3
      // 19: ldc2_w -7580626902840174583
      // 1c: lload 4
      // 1e: invokedynamic º (Ljava/lang/Object;IIIJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 6
      // 25: ifnull 5d
      // 28: ldc2_w -7581535120949497587
      // 2b: lload 4
      // 2d: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ldc2_w -7577888624238761931
      // 35: lload 4
      // 37: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: iand
      // 3d: ifeq 60
      // 40: goto 4e
      // 43: ldc2_w -7580128925131976063
      // 46: lload 4
      // 48: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: bipush 1
      // 4f: goto 5d
      // 52: ldc2_w -7580128925131976063
      // 55: lload 4
      // 57: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: goto 61
      // 60: bipush 0
      // 61: ireturn
      // try (8 -> 25): 26 java/lang/IllegalStateException
      // try (17 -> 31): 32 java/lang/IllegalStateException
   }

   public native boolean T(int var1, int var2, int var3);

   public boolean N(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 133062938353289
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 5754471554417465876
      // 0c: lload 4
      // 0e: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: iload 1
      // 17: iload 2
      // 18: iload 3
      // 19: ldc2_w 5747282470925091079
      // 1c: lload 4
      // 1e: invokedynamic º (Ljava/lang/Object;IIIJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 6
      // 25: ifnull 5d
      // 28: ldc2_w 5754805984135435988
      // 2b: lload 4
      // 2d: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ldc2_w 5754385879009767739
      // 35: lload 4
      // 37: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: iand
      // 3d: ifeq 60
      // 40: goto 4e
      // 43: ldc2_w 5747641979160267663
      // 46: lload 4
      // 48: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: bipush 1
      // 4f: goto 5d
      // 52: ldc2_w 5747641979160267663
      // 55: lload 4
      // 57: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: goto 61
      // 60: bipush 0
      // 61: ireturn
      // try (8 -> 25): 26 java/lang/IllegalStateException
      // try (17 -> 31): 32 java/lang/IllegalStateException
   }

   public boolean q(int var1, int var2, int var3) {
      long var4 = a ^ 69558444959223L;
      return c<"º">(this, var1, var2, var3, c<"g">(3794147908880203918L, var4), 3799785504608154860L, var4);
   }

   public native boolean Q(int var1, int var2, int var3);

   public boolean P(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 1913208184566
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 1127172985381247595
      // 0c: lload 4
      // 0e: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: ldc2_w 1127847923466511323
      // 16: lload 4
      // 18: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: ldc2_w 1127263027990819140
      // 20: lload 4
      // 22: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: istore 7
      // 29: astore 6
      // 2b: aload 0
      // 2c: aload 6
      // 2e: ifnull 77
      // 31: iload 1
      // 32: iload 2
      // 33: iload 3
      // 34: ldc2_w 1134074005425586552
      // 37: lload 4
      // 39: invokedynamic º (Ljava/lang/Object;IIIJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: iload 7
      // 40: ldc2_w 1133786251524853101
      // 43: lload 4
      // 45: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 1127263027990819140
      // 4d: lload 4
      // 4f: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ior
      // 55: iand
      // 56: iload 7
      // 58: if_icmpeq 76
      // 5b: goto 69
      // 5e: ldc2_w 1133993777724967920
      // 61: lload 4
      // 63: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: bipush 0
      // 6a: ireturn
      // 6b: ldc2_w 1133993777724967920
      // 6e: lload 4
      // 70: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 0
      // 77: getfield a/mL.i La/dw;
      // 7a: iload 1
      // 7b: iload 2
      // 7c: iload 3
      // 7d: ldc2_w 1133861894138638184
      // 80: lload 4
      // 82: invokedynamic º (Ljava/lang/Object;IIIJJ)La/i9; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: astore 8
      // 89: aload 8
      // 8b: aload 6
      // 8d: ifnull c5
      // 90: ldc2_w 1127442878876831586
      // 93: lload 4
      // 95: invokedynamic g (JJ)La/Rd; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: ldc2_w 1126185097135567421
      // 9d: lload 4
      // 9f: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: ifeq f9
      // a7: goto b5
      // aa: ldc2_w 1133993777724967920
      // ad: lload 4
      // af: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: aload 8
      // b7: goto c5
      // ba: ldc2_w 1133993777724967920
      // bd: lload 4
      // bf: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: athrow
      // c5: ldc2_w 1127442878876831586
      // c8: lload 4
      // ca: invokedynamic g (JJ)La/Rd; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: ldc2_w 1126719193973457030
      // d2: lload 4
      // d4: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: checkcast java/lang/Boolean
      // dc: invokevirtual java/lang/Boolean.booleanValue ()Z
      // df: aload 6
      // e1: ifnull f6
      // e4: ifne f9
      // e7: goto f5
      // ea: ldc2_w 1133993777724967920
      // ed: lload 4
      // ef: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f4: athrow
      // f5: bipush 1
      // f6: goto fa
      // f9: bipush 0
      // fa: ireturn
      // try (15 -> 35): 36 java/lang/IllegalStateException
      // try (18 -> 42): 42 java/lang/IllegalStateException
      // try (55 -> 65): 66 java/lang/IllegalStateException
      // try (58 -> 71): 72 java/lang/IllegalStateException
      // try (76 -> 87): 88 java/lang/IllegalStateException
   }

   public boolean W(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 106538262808744
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 6483745867416702005
      // 0c: lload 4
      // 0e: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 6
      // 18: ifnull 40
      // 1b: iload 1
      // 1c: iload 2
      // 1d: iload 3
      // 1e: invokevirtual a/mL.Q (III)Z
      // 21: ifne 3f
      // 24: goto 32
      // 27: ldc2_w 6476915191834189230
      // 2a: lload 4
      // 2c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: bipush 0
      // 33: ireturn
      // 34: ldc2_w 6476915191834189230
      // 37: lload 4
      // 39: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: getfield a/mL.i La/dw;
      // 43: iload 1
      // 44: iload 2
      // 45: iload 3
      // 46: ldc2_w 6476783446020290870
      // 49: lload 4
      // 4b: invokedynamic º (Ljava/lang/Object;IIIJJ)La/i9; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: astore 7
      // 52: aload 7
      // 54: ldc2_w 6483804723087939900
      // 57: lload 4
      // 59: invokedynamic g (JJ)La/Rd; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: aload 6
      // 60: ifnull 98
      // 63: ldc2_w 6485009985948214371
      // 66: lload 4
      // 68: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: ifeq c2
      // 70: goto 7e
      // 73: ldc2_w 6476915191834189230
      // 76: lload 4
      // 78: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 7
      // 80: ldc2_w 6483804723087939900
      // 83: lload 4
      // 85: invokedynamic g (JJ)La/Rd; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: goto 98
      // 8d: ldc2_w 6476915191834189230
      // 90: lload 4
      // 92: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: ldc2_w 6484207625590298328
      // 9b: lload 4
      // 9d: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: checkcast java/lang/Boolean
      // a5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // a8: aload 6
      // aa: ifnull bf
      // ad: ifne c2
      // b0: goto be
      // b3: ldc2_w 6476915191834189230
      // b6: lload 4
      // b8: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: bipush 1
      // bf: goto c3
      // c2: bipush 0
      // c3: ireturn
      // try (8 -> 16): 17 java/lang/IllegalStateException
      // try (11 -> 23): 23 java/lang/IllegalStateException
      // try (36 -> 46): 47 java/lang/IllegalStateException
      // try (42 -> 55): 56 java/lang/IllegalStateException
      // try (60 -> 68): 69 java/lang/IllegalStateException
   }

   public boolean e(int var1, int var2, int var3) {
      long var4 = a ^ 53126522242959L;
      return c<"º">(this, var1, var2, var3, c<"g">(-7583178611785843170L, var4), -7583072371380889964L, var4);
   }

   public double r(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 137607861535115
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -8009096402221382378
      // 0c: lload 4
      // 0e: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: iload 1
      // 17: iload 2
      // 18: iload 3
      // 19: ldc2_w -8008522174668949331
      // 1c: lload 4
      // 1e: invokedynamic º (Ljava/lang/Object;IIIJJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 6
      // 25: ifnull 4c
      // 28: ifeq 4b
      // 2b: goto 39
      // 2e: ldc2_w -8015917164762475379
      // 31: lload 4
      // 33: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: iload 2
      // 3a: i2d
      // 3b: dconst_1
      // 3c: dadd
      // 3d: goto 6e
      // 40: ldc2_w -8015917164762475379
      // 43: lload 4
      // 45: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: iload 2
      // 4c: i2f
      // 4d: aload 0
      // 4e: getfield a/mL.w La/wH;
      // 51: aload 0
      // 52: getfield a/mL.i La/dw;
      // 55: iload 1
      // 56: iload 2
      // 57: iload 3
      // 58: ldc2_w -8016066520196009963
      // 5b: lload 4
      // 5d: invokedynamic º (Ljava/lang/Object;IIIJJ)La/i9; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: ldc2_w -8014287185914142209
      // 65: lload 4
      // 67: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: fadd
      // 6d: f2d
      // 6e: dreturn
      // try (8 -> 18): 19 java/lang/IllegalStateException
      // try (17 -> 28): 28 java/lang/IllegalStateException
   }

   public double m(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 83932519659089
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -1800375313942957364
      // 0c: lload 4
      // 0e: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: iload 1
      // 17: aload 6
      // 19: ifnull 61
      // 1c: iload 2
      // 1d: iload 3
      // 1e: ldc2_w -1800600036987594708
      // 21: lload 4
      // 23: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ldc2_w -1792995749576104118
      // 2b: lload 4
      // 2d: invokedynamic º (Ljava/lang/Object;IIILjava/lang/Object;JJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ifeq 5f
      // 35: goto 43
      // 38: ldc2_w -1793685277583072425
      // 3b: lload 4
      // 3d: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 0
      // 44: iload 1
      // 45: iload 2
      // 46: iload 3
      // 47: ldc2_w -1794069776597433845
      // 4a: lload 4
      // 4c: invokedynamic º (Ljava/lang/Object;IIIJJ)D bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: goto 6f
      // 54: ldc2_w -1793685277583072425
      // 57: lload 4
      // 59: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: iload 1
      // 61: iload 2
      // 62: bipush 1
      // 63: isub
      // 64: iload 3
      // 65: ldc2_w -1794069776597433845
      // 68: lload 4
      // 6a: invokedynamic º (Ljava/lang/Object;IIIJJ)D bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: dreturn
      // try (8 -> 21): 22 java/lang/IllegalStateException
      // try (12 -> 34): 34 java/lang/IllegalStateException
   }

   public @Nullable W5 q(int var1, int var2, int var3, iq var4) {
      long var5 = a ^ 336658807374L;
      return c<"V">(c<"º">(this.i, var1, var2, var3, -6123689802655495216L, var5), var4, -6124462371058838208L, var5);
   }

   public boolean I(int var1, int var2, int var3, iq var4) {
      long var5 = a ^ 51519020752958L;
      return c<"º">(this.w, c<"º">(this.i, var1, var2, var3, 8175271394717356448L, var5), var4, 8172772039349682721L, var5);
   }

   public boolean m(int var1, int var2, int var3, iq var4) {
      long var5 = a ^ 99619753079497L;
      return c<"V">(c<"º">(this.i, var1, var2, var3, -6664462934613523625L, var5), var4, -6663211207826751986L, var5);
   }

   public boolean w(int var1, int var2, int var3) {
      long var4 = a ^ 58438809028674L;
      return c<"º">(this, var1, var2, var3, c<"g">(1807543551026955636L, var4), 1805528581544859993L, var4);
   }

   public boolean u(int var1, int var2, int var3) {
      long var4 = a ^ 102412989971720L;
      return c<"º">(this, var1, var2, var3, c<"g">(3196558849532217904L, var4), 3189936873608637459L, var4);
   }

   public boolean Z(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/mL.a J
      // 003: ldc2_w 33451950939470
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 888386896361
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 119156491410979
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w 872741797249407443
      // 01d: lload 4
      // 01f: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: iload 1
      // 026: iload 2
      // 027: iload 3
      // 028: ldc2_w 866122269369991872
      // 02b: lload 4
      // 02d: invokedynamic º (Ljava/lang/Object;IIIJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: istore 11
      // 034: astore 10
      // 036: iload 11
      // 038: aload 10
      // 03a: ifnull 095
      // 03d: ldc2_w 865847021777669845
      // 040: lload 4
      // 042: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w 872792405431939836
      // 04a: lload 4
      // 04c: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w 873404088650113123
      // 054: lload 4
      // 056: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w 872792405431939836
      // 05e: lload 4
      // 060: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ior
      // 066: iand
      // 067: ifne 085
      // 06a: goto 078
      // 06d: ldc2_w 866061691131250760
      // 070: lload 4
      // 072: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: bipush 0
      // 079: ireturn
      // 07a: ldc2_w 866061691131250760
      // 07d: lload 4
      // 07f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 0
      // 086: iload 1
      // 087: iload 2
      // 088: bipush 1
      // 089: iadd
      // 08a: iload 3
      // 08b: ldc2_w 866122269369991872
      // 08e: lload 4
      // 090: invokedynamic º (Ljava/lang/Object;IIIJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: istore 12
      // 097: iload 12
      // 099: aload 10
      // 09b: ifnull 116
      // 09e: lload 6
      // 0a0: bipush 2
      // 0a1: anewarray 4
      // 0a4: dup_x2
      // 0a5: dup_x2
      // 0a6: pop
      // 0a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0aa: bipush 1
      // 0ab: swap
      // 0ac: aastore
      // 0ad: dup_x1
      // 0ae: swap
      // 0af: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b2: bipush 0
      // 0b3: swap
      // 0b4: aastore
      // 0b5: invokestatic a/mL.U ([Ljava/lang/Object;)Z
      // 0b8: ifeq 104
      // 0bb: goto 0c9
      // 0be: ldc2_w 866061691131250760
      // 0c1: lload 4
      // 0c3: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: iload 12
      // 0cb: ldc2_w 871873149427355768
      // 0ce: lload 4
      // 0d0: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 10
      // 0d7: ifnull 18c
      // 0da: goto 0e8
      // 0dd: ldc2_w 866061691131250760
      // 0e0: lload 4
      // 0e2: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: ldc2_w 872792405431939836
      // 0eb: lload 4
      // 0ed: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: iand
      // 0f3: ifeq 16d
      // 0f6: goto 104
      // 0f9: ldc2_w 866061691131250760
      // 0fc: lload 4
      // 0fe: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 0
      // 105: getfield a/mL.N Z
      // 108: goto 116
      // 10b: ldc2_w 866061691131250760
      // 10e: lload 4
      // 110: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: aload 10
      // 118: ifnull 164
      // 11b: ifeq 16b
      // 11e: goto 12c
      // 121: ldc2_w 866061691131250760
      // 124: lload 4
      // 126: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: iload 11
      // 12e: aload 10
      // 130: ifnull 168
      // 133: goto 141
      // 136: ldc2_w 866061691131250760
      // 139: lload 4
      // 13b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: ldc2_w 871873149427355768
      // 144: lload 4
      // 146: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w 872792405431939836
      // 14e: lload 4
      // 150: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: iand
      // 156: goto 164
      // 159: ldc2_w 866061691131250760
      // 15c: lload 4
      // 15e: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: ifeq 16b
      // 167: bipush 1
      // 168: goto 16c
      // 16b: bipush 0
      // 16c: ireturn
      // 16d: iload 11
      // 16f: aload 10
      // 171: ifnull 1ed
      // 174: ldc2_w 873040771965481779
      // 177: lload 4
      // 179: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: goto 18c
      // 181: ldc2_w 866061691131250760
      // 184: lload 4
      // 186: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: ldc2_w 872792405431939836
      // 18f: lload 4
      // 191: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: iand
      // 197: ifeq 1ec
      // 19a: aload 0
      // 19b: iload 1
      // 19c: lload 8
      // 19e: iload 2
      // 19f: iload 3
      // 1a0: bipush 4
      // 1a1: anewarray 4
      // 1a4: dup_x1
      // 1a5: swap
      // 1a6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a9: bipush 3
      // 1aa: swap
      // 1ab: aastore
      // 1ac: dup_x1
      // 1ad: swap
      // 1ae: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b1: bipush 2
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x2
      // 1b5: dup_x2
      // 1b6: pop
      // 1b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ba: bipush 1
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x1
      // 1be: swap
      // 1bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c2: bipush 0
      // 1c3: swap
      // 1c4: aastore
      // 1c5: invokevirtual a/mL.i ([Ljava/lang/Object;)Z
      // 1c8: aload 10
      // 1ca: ifnull 1ed
      // 1cd: goto 1db
      // 1d0: ldc2_w 866061691131250760
      // 1d3: lload 4
      // 1d5: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: ifeq 1f0
      // 1de: goto 1ec
      // 1e1: ldc2_w 866061691131250760
      // 1e4: lload 4
      // 1e6: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: athrow
      // 1ec: bipush 1
      // 1ed: goto 1f1
      // 1f0: bipush 0
      // 1f1: ireturn
      // try (26 -> 44): 45 java/lang/IllegalStateException
      // try (29 -> 51): 51 java/lang/IllegalStateException
      // try (65 -> 86): 87 java/lang/IllegalStateException
      // try (68 -> 97): 98 java/lang/IllegalStateException
      // try (91 -> 107): 108 java/lang/IllegalStateException
      // try (102 -> 114): 115 java/lang/IllegalStateException
      // try (119 -> 122): 123 java/lang/IllegalStateException
      // try (121 -> 130): 131 java/lang/IllegalStateException
      // try (127 -> 142): 143 java/lang/IllegalStateException
      // try (152 -> 158): 159 java/lang/IllegalStateException
      // try (163 -> 203): 204 java/lang/IllegalStateException
      // try (168 -> 209): 210 java/lang/IllegalStateException
   }

   public boolean h(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 107755278869919
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -5418421448797167358
      // 0c: lload 4
      // 0e: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: iload 1
      // 17: iload 2
      // 18: iload 3
      // 19: aload 6
      // 1b: ifnull 60
      // 1e: ldc2_w -5416587966176609775
      // 21: lload 4
      // 23: invokedynamic º (Ljava/lang/Object;IIIJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ldc2_w -5418721399469061150
      // 2b: lload 4
      // 2d: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ldc2_w -5418476325263095251
      // 35: lload 4
      // 37: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: iand
      // 3d: ifeq 8b
      // 40: goto 4e
      // 43: ldc2_w -5416243855671791463
      // 46: lload 4
      // 48: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: iload 1
      // 50: iload 2
      // 51: iload 3
      // 52: goto 60
      // 55: ldc2_w -5416243855671791463
      // 58: lload 4
      // 5a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: ldc2_w -5416702950514945595
      // 63: lload 4
      // 65: invokedynamic º (Ljava/lang/Object;IIIJJ)D bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: iload 2
      // 6b: i2d
      // 6c: dsub
      // 6d: ldc2_w 0.2
      // 70: dcmpl
      // 71: aload 6
      // 73: ifnull 88
      // 76: ifle 8b
      // 79: goto 87
      // 7c: ldc2_w -5416243855671791463
      // 7f: lload 4
      // 81: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: bipush 1
      // 88: goto 8c
      // 8b: bipush 0
      // 8c: ireturn
      // try (8 -> 25): 26 java/lang/IllegalStateException
      // try (14 -> 34): 35 java/lang/IllegalStateException
      // try (39 -> 50): 51 java/lang/IllegalStateException
   }

   private native boolean i(Object[] var1);

   public boolean I(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 89684139596394
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 5420317412421574391
      // 0c: lload 4
      // 0e: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: iload 1
      // 17: iload 2
      // 18: aload 6
      // 1a: ifnull 4a
      // 1d: iload 3
      // 1e: ldc2_w 5420197652700341751
      // 21: lload 4
      // 23: invokedynamic º (Ljava/lang/Object;IIIJJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6f
      // 2b: goto 39
      // 2e: ldc2_w 5413486702748274540
      // 31: lload 4
      // 33: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: iload 1
      // 3b: iload 2
      // 3c: goto 4a
      // 3f: ldc2_w 5413486702748274540
      // 42: lload 4
      // 44: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: iload 3
      // 4b: ldc2_w 5413583362572630040
      // 4e: lload 4
      // 50: invokedynamic º (Ljava/lang/Object;IIIJJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 6
      // 57: ifnull 6c
      // 5a: ifne 6f
      // 5d: goto 6b
      // 60: ldc2_w 5413486702748274540
      // 63: lload 4
      // 65: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: bipush 1
      // 6c: goto 70
      // 6f: bipush 0
      // 70: ireturn
      // try (8 -> 18): 19 java/lang/IllegalStateException
      // try (13 -> 26): 27 java/lang/IllegalStateException
      // try (31 -> 38): 39 java/lang/IllegalStateException
   }

   public boolean R(int var1, int var2, int var3) {
      long var4 = a ^ 38042778639499L;
      long var6 = var4 ^ 66228162248748L;
      int var10000 = c<"º">(this, var1, var2, var3, -8232534590834408699L, var4);
      Object[] var10003 = new Object[]{null, var6};
      var10003[0] = var10000;
      return U(var10003);
   }

   private static native boolean U(Object[] var0);

   public native boolean o(int var1, int var2, int var3);

   public native boolean K(int var1, int var2, int var3);

   public int m(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/mL.a J
      // 003: ldc2_w 58716027161865
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 127200554229026
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 104489756384485
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 11176447627455
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 8048972753301
      // 024: lxor
      // 025: lstore 12
      // 027: pop2
      // 028: ldc2_w 2043421470137895316
      // 02b: lload 4
      // 02d: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 14
      // 034: aload 0
      // 035: aload 14
      // 037: ifnull 05d
      // 03a: getfield a/mL.u La/nw;
      // 03d: ifnull 0ae
      // 040: goto 04e
      // 043: ldc2_w 2036741449909131279
      // 046: lload 4
      // 048: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 0
      // 04f: goto 05d
      // 052: ldc2_w 2036741449909131279
      // 055: lload 4
      // 057: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: getfield a/mL.u La/nw;
      // 060: iload 1
      // 061: iload 3
      // 062: iload 2
      // 063: lload 10
      // 065: bipush 4
      // 066: anewarray 4
      // 069: dup_x2
      // 06a: dup_x2
      // 06b: pop
      // 06c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06f: bipush 3
      // 070: swap
      // 071: aastore
      // 072: dup_x1
      // 073: swap
      // 074: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 077: bipush 2
      // 078: swap
      // 079: aastore
      // 07a: dup_x1
      // 07b: swap
      // 07c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07f: bipush 1
      // 080: swap
      // 081: aastore
      // 082: dup_x1
      // 083: swap
      // 084: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: ldc2_w 2042441649201478226
      // 08d: lload 4
      // 08f: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aload 14
      // 096: ifnull 0ab
      // 099: ifne 0ae
      // 09c: goto 0aa
      // 09f: ldc2_w 2036741449909131279
      // 0a2: lload 4
      // 0a4: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: bipush 1
      // 0ab: goto 0af
      // 0ae: bipush 0
      // 0af: istore 15
      // 0b1: aload 0
      // 0b2: getfield a/mL.i La/dw;
      // 0b5: ldc2_w 2037148777445842250
      // 0b8: lload 4
      // 0ba: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: istore 16
      // 0c1: iload 16
      // 0c3: istore 17
      // 0c5: iload 2
      // 0c6: istore 18
      // 0c8: iload 18
      // 0ca: iload 16
      // 0cc: if_icmple 1d5
      // 0cf: iload 15
      // 0d1: aload 14
      // 0d3: ifnull 1d6
      // 0d6: aload 14
      // 0d8: ifnull 137
      // 0db: goto 0e9
      // 0de: ldc2_w 2036741449909131279
      // 0e1: lload 4
      // 0e3: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: ifeq 13a
      // 0ec: goto 0fa
      // 0ef: ldc2_w 2036741449909131279
      // 0f2: lload 4
      // 0f4: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: aload 0
      // 0fb: iload 1
      // 0fc: lload 12
      // 0fe: iload 18
      // 100: iload 3
      // 101: bipush 4
      // 102: anewarray 4
      // 105: dup_x1
      // 106: swap
      // 107: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10a: bipush 3
      // 10b: swap
      // 10c: aastore
      // 10d: dup_x1
      // 10e: swap
      // 10f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 112: bipush 2
      // 113: swap
      // 114: aastore
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11b: bipush 1
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x1
      // 11f: swap
      // 120: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 123: bipush 0
      // 124: swap
      // 125: aastore
      // 126: invokevirtual a/mL.D ([Ljava/lang/Object;)I
      // 129: goto 137
      // 12c: ldc2_w 2036741449909131279
      // 12f: lload 4
      // 131: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: goto 13b
      // 13a: bipush 0
      // 13b: istore 19
      // 13d: iload 19
      // 13f: aload 14
      // 141: ifnull 1a0
      // 144: ifeq 163
      // 147: goto 155
      // 14a: ldc2_w 2036741449909131279
      // 14d: lload 4
      // 14f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: iload 16
      // 157: bipush 1
      // 158: isub
      // 159: iload 19
      // 15b: iadd
      // 15c: istore 17
      // 15e: aload 14
      // 160: ifnonnull 1d5
      // 163: aload 0
      // 164: iload 1
      // 165: iload 18
      // 167: lload 8
      // 169: iload 3
      // 16a: bipush 4
      // 16b: anewarray 4
      // 16e: dup_x1
      // 16f: swap
      // 170: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 173: bipush 3
      // 174: swap
      // 175: aastore
      // 176: dup_x2
      // 177: dup_x2
      // 178: pop
      // 179: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17c: bipush 2
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x1
      // 180: swap
      // 181: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 184: bipush 1
      // 185: swap
      // 186: aastore
      // 187: dup_x1
      // 188: swap
      // 189: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18c: bipush 0
      // 18d: swap
      // 18e: aastore
      // 18f: invokevirtual a/mL.C ([Ljava/lang/Object;)Z
      // 192: goto 1a0
      // 195: ldc2_w 2036741449909131279
      // 198: lload 4
      // 19a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: aload 14
      // 1a2: ifnull 1b8
      // 1a5: ifeq 1bf
      // 1a8: goto 1b6
      // 1ab: ldc2_w 2036741449909131279
      // 1ae: lload 4
      // 1b0: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: iload 18
      // 1b8: istore 17
      // 1ba: aload 14
      // 1bc: ifnonnull 1d5
      // 1bf: iinc 18 -1
      // 1c2: aload 14
      // 1c4: ifnonnull 0c8
      // 1c7: goto 1d5
      // 1ca: ldc2_w 2036741449909131279
      // 1cd: lload 4
      // 1cf: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: iload 2
      // 1d6: istore 19
      // 1d8: iload 15
      // 1da: ifeq 286
      // 1dd: iload 19
      // 1df: aload 14
      // 1e1: ifnull 288
      // 1e4: aload 14
      // 1e6: ifnull 288
      // 1e9: goto 1f7
      // 1ec: ldc2_w 2036741449909131279
      // 1ef: lload 4
      // 1f1: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: iload 18
      // 1f9: if_icmplt 286
      // 1fc: goto 20a
      // 1ff: ldc2_w 2036741449909131279
      // 202: lload 4
      // 204: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: iload 19
      // 20c: aload 14
      // 20e: ifnull 288
      // 211: goto 21f
      // 214: ldc2_w 2036741449909131279
      // 217: lload 4
      // 219: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: athrow
      // 21f: iload 16
      // 221: if_icmple 286
      // 224: goto 232
      // 227: ldc2_w 2036741449909131279
      // 22a: lload 4
      // 22c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: aload 0
      // 233: iload 1
      // 234: lload 6
      // 236: iload 19
      // 238: iload 3
      // 239: iload 17
      // 23b: iload 16
      // 23d: isub
      // 23e: bipush 1
      // 23f: iadd
      // 240: bipush 5
      // 241: anewarray 4
      // 244: dup_x1
      // 245: swap
      // 246: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 249: bipush 4
      // 24a: swap
      // 24b: aastore
      // 24c: dup_x1
      // 24d: swap
      // 24e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 251: bipush 3
      // 252: swap
      // 253: aastore
      // 254: dup_x1
      // 255: swap
      // 256: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 259: bipush 2
      // 25a: swap
      // 25b: aastore
      // 25c: dup_x2
      // 25d: dup_x2
      // 25e: pop
      // 25f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 262: bipush 1
      // 263: swap
      // 264: aastore
      // 265: dup_x1
      // 266: swap
      // 267: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26a: bipush 0
      // 26b: swap
      // 26c: aastore
      // 26d: invokevirtual a/mL.a ([Ljava/lang/Object;)V
      // 270: aload 14
      // 272: iinc 19 -1
      // 275: ifnonnull 1d8
      // 278: goto 286
      // 27b: ldc2_w 2036741449909131279
      // 27e: lload 4
      // 280: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: athrow
      // 286: iload 17
      // 288: ireturn
      // try (26 -> 31): 32 java/lang/IllegalStateException
      // try (29 -> 37): 38 java/lang/IllegalStateException
      // try (42 -> 80): 81 java/lang/IllegalStateException
      // try (102 -> 107): 108 java/lang/IllegalStateException
      // try (105 -> 113): 114 java/lang/IllegalStateException
      // try (112 -> 151): 152 java/lang/IllegalStateException
      // try (159 -> 163): 164 java/lang/IllegalStateException
      // try (174 -> 209): 210 java/lang/IllegalStateException
      // try (214 -> 217): 218 java/lang/IllegalStateException
      // try (224 -> 229): 230 java/lang/IllegalStateException
      // try (238 -> 243): 244 java/lang/IllegalStateException
      // try (241 -> 250): 251 java/lang/IllegalStateException
      // try (248 -> 258): 259 java/lang/IllegalStateException
      // try (255 -> 265): 266 java/lang/IllegalStateException
      // try (263 -> 317): 318 java/lang/IllegalStateException
   }

   private native boolean C(Object[] var1);

   private int D(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 6
      // 017: dup
      // 018: bipush 3
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 4
      // 022: dup
      // 023: bipush 1
      // 024: aaload
      // 025: checkcast java/lang/Long
      // 028: invokevirtual java/lang/Long.longValue ()J
      // 02b: lstore 2
      // 02c: pop
      // 02d: getstatic a/mL.a J
      // 030: lload 2
      // 031: lxor
      // 032: lstore 2
      // 033: lload 2
      // 034: dup2
      // 035: ldc2_w 112771220259129
      // 038: lxor
      // 039: lstore 7
      // 03b: dup2
      // 03c: ldc2_w 8104275836089
      // 03f: lxor
      // 040: lstore 9
      // 042: pop2
      // 043: ldc2_w 7246461154108354911
      // 046: lload 2
      // 047: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: astore 11
      // 04e: aload 0
      // 04f: aload 11
      // 051: ifnull 0a6
      // 054: getfield a/mL.D [[I
      // 057: ifnonnull 073
      // 05a: goto 067
      // 05d: ldc2_w 7244284676885946564
      // 060: lload 2
      // 061: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: bipush 0
      // 068: ireturn
      // 069: ldc2_w 7244284676885946564
      // 06c: lload 2
      // 06d: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 0
      // 074: iload 5
      // 076: iload 6
      // 078: lload 9
      // 07a: iload 4
      // 07c: bipush 4
      // 07d: anewarray 4
      // 080: dup_x1
      // 081: swap
      // 082: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 085: bipush 3
      // 086: swap
      // 087: aastore
      // 088: dup_x2
      // 089: dup_x2
      // 08a: pop
      // 08b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08e: bipush 2
      // 08f: swap
      // 090: aastore
      // 091: dup_x1
      // 092: swap
      // 093: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 096: bipush 1
      // 097: swap
      // 098: aastore
      // 099: dup_x1
      // 09a: swap
      // 09b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: invokevirtual a/mL.g ([Ljava/lang/Object;)[I
      // 0a4: pop
      // 0a5: aload 0
      // 0a6: getfield a/mL.D [[I
      // 0a9: aload 0
      // 0aa: getfield a/mL.h I
      // 0ad: aaload
      // 0ae: astore 12
      // 0b0: aload 12
      // 0b2: aload 11
      // 0b4: ifnull 0d7
      // 0b7: ifnonnull 0d5
      // 0ba: goto 0c7
      // 0bd: ldc2_w 7244284676885946564
      // 0c0: lload 2
      // 0c1: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: bipush 0
      // 0c8: goto 108
      // 0cb: ldc2_w 7244284676885946564
      // 0ce: lload 2
      // 0cf: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 12
      // 0d7: iload 5
      // 0d9: iload 6
      // 0db: lload 7
      // 0dd: iload 4
      // 0df: bipush 4
      // 0e0: anewarray 4
      // 0e3: dup_x1
      // 0e4: swap
      // 0e5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e8: bipush 3
      // 0e9: swap
      // 0ea: aastore
      // 0eb: dup_x2
      // 0ec: dup_x2
      // 0ed: pop
      // 0ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f1: bipush 2
      // 0f2: swap
      // 0f3: aastore
      // 0f4: dup_x1
      // 0f5: swap
      // 0f6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f9: bipush 1
      // 0fa: swap
      // 0fb: aastore
      // 0fc: dup_x1
      // 0fd: swap
      // 0fe: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 101: bipush 0
      // 102: swap
      // 103: aastore
      // 104: invokestatic a/mL.i ([Ljava/lang/Object;)I
      // 107: iaload
      // 108: ireturn
      // try (44 -> 49): 50 java/lang/IllegalStateException
      // try (47 -> 56): 56 java/lang/IllegalStateException
      // try (100 -> 104): 105 java/lang/IllegalStateException
      // try (103 -> 111): 111 java/lang/IllegalStateException
   }

   private native void a(Object[] var1);

   public boolean b(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/mL.a J
      // 003: ldc2_w 41360813386345
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 69750240924582
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w -343502856439058700
      // 016: lload 4
      // 018: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: astore 8
      // 01f: aload 0
      // 020: iload 1
      // 021: iload 2
      // 022: bipush 1
      // 023: isub
      // 024: iload 3
      // 025: ldc2_w -349495501958574192
      // 028: lload 4
      // 02a: invokedynamic º (Ljava/lang/Object;IIIJJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 8
      // 031: ifnull 07f
      // 034: ifne 070
      // 037: goto 045
      // 03a: ldc2_w -350184049722900625
      // 03d: lload 4
      // 03f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: aload 0
      // 046: iload 1
      // 047: iload 2
      // 048: aload 8
      // 04a: ifnull 083
      // 04d: goto 05b
      // 050: ldc2_w -350184049722900625
      // 053: lload 4
      // 055: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: iload 3
      // 05c: invokevirtual a/mL.o (III)Z
      // 05f: ifeq 080
      // 062: goto 070
      // 065: ldc2_w -350184049722900625
      // 068: lload 4
      // 06a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: bipush 1
      // 071: goto 07f
      // 074: ldc2_w -350184049722900625
      // 077: lload 4
      // 079: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: ireturn
      // 080: aload 0
      // 081: iload 1
      // 082: iload 2
      // 083: iload 3
      // 084: ldc2_w -350666763367909913
      // 087: lload 4
      // 089: invokedynamic º (Ljava/lang/Object;IIIJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: istore 9
      // 090: iload 9
      // 092: ldc2_w -343801865254829036
      // 095: lload 4
      // 097: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w -343412789284698661
      // 09f: lload 4
      // 0a1: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 8
      // 0a8: ifnull 0f3
      // 0ab: iand
      // 0ac: ifeq 0ca
      // 0af: goto 0bd
      // 0b2: ldc2_w -350184049722900625
      // 0b5: lload 4
      // 0b7: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: bipush 1
      // 0be: ireturn
      // 0bf: ldc2_w -350184049722900625
      // 0c2: lload 4
      // 0c4: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: iload 9
      // 0cc: aload 8
      // 0ce: ifnull 13a
      // 0d1: ldc2_w -343102686787658415
      // 0d4: lload 4
      // 0d6: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: ldc2_w -343412789284698661
      // 0de: lload 4
      // 0e0: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: goto 0f3
      // 0e8: ldc2_w -350184049722900625
      // 0eb: lload 4
      // 0ed: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: iand
      // 0f4: ifeq 154
      // 0f7: aload 0
      // 0f8: iload 1
      // 0f9: iload 2
      // 0fa: iload 3
      // 0fb: lload 6
      // 0fd: bipush 4
      // 0fe: anewarray 4
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 3
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10f: bipush 2
      // 110: swap
      // 111: aastore
      // 112: dup_x1
      // 113: swap
      // 114: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 117: bipush 1
      // 118: swap
      // 119: aastore
      // 11a: dup_x1
      // 11b: swap
      // 11c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11f: bipush 0
      // 120: swap
      // 121: aastore
      // 122: ldc2_w -344439176555285722
      // 125: lload 4
      // 127: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: goto 13a
      // 12f: ldc2_w -350184049722900625
      // 132: lload 4
      // 134: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 8
      // 13c: ifnull 151
      // 13f: ifeq 154
      // 142: goto 150
      // 145: ldc2_w -350184049722900625
      // 148: lload 4
      // 14a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: bipush 1
      // 151: goto 155
      // 154: bipush 0
      // 155: ireturn
      // try (14 -> 26): 27 java/lang/IllegalStateException
      // try (25 -> 36): 37 java/lang/IllegalStateException
      // try (31 -> 44): 45 java/lang/IllegalStateException
      // try (41 -> 50): 51 java/lang/IllegalStateException
      // try (64 -> 75): 76 java/lang/IllegalStateException
      // try (73 -> 82): 82 java/lang/IllegalStateException
      // try (86 -> 95): 96 java/lang/IllegalStateException
      // try (100 -> 137): 138 java/lang/IllegalStateException
      // try (142 -> 145): 146 java/lang/IllegalStateException
   }

   private boolean m(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: dup
      // 016: bipush 3
      // 017: aaload
      // 018: checkcast java/lang/Long
      // 01b: invokevirtual java/lang/Long.longValue ()J
      // 01e: lstore 5
      // 020: dup
      // 021: bipush 1
      // 022: aaload
      // 023: checkcast java/lang/Integer
      // 026: invokevirtual java/lang/Integer.intValue ()I
      // 029: istore 4
      // 02b: pop
      // 02c: getstatic a/mL.a J
      // 02f: lload 5
      // 031: lxor
      // 032: lstore 5
      // 034: ldc2_w -5061005002553660404
      // 037: lload 5
      // 039: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: iload 4
      // 040: istore 8
      // 042: astore 7
      // 044: aload 0
      // 045: iload 3
      // 046: iload 8
      // 048: bipush 1
      // 049: isub
      // 04a: iload 2
      // 04b: ldc2_w -5061652780484007217
      // 04e: lload 5
      // 050: invokedynamic º (Ljava/lang/Object;IIIJJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ifeq 08f
      // 058: lload 5
      // 05a: lconst_0
      // 05b: lcmp
      // 05c: ifle 08f
      // 05f: aload 7
      // 061: ifnull 152
      // 064: goto 072
      // 067: ldc2_w -5054175345674257001
      // 06a: lload 5
      // 06c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: iinc 8 -1
      // 075: lload 5
      // 077: lconst_1
      // 078: lcmp
      // 079: ifle 044
      // 07c: aload 7
      // 07e: ifnonnull 044
      // 081: goto 08f
      // 084: ldc2_w -5054175345674257001
      // 087: lload 5
      // 089: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 0
      // 090: iload 3
      // 091: iload 8
      // 093: bipush 1
      // 094: isub
      // 095: iload 2
      // 096: ldc2_w -5054660197962402017
      // 099: lload 5
      // 09b: invokedynamic º (Ljava/lang/Object;IIIJJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w 7726445982604348567
      // 0a3: lload 5
      // 0a5: lcmp
      // 0a6: iflt 0d8
      // 0a9: aload 7
      // 0ab: ifnull 153
      // 0ae: ldc2_w -5053841636303433472
      // 0b1: lload 5
      // 0b3: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w -5060954336481097949
      // 0bb: lload 5
      // 0bd: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w -5061464455768547499
      // 0c5: lload 5
      // 0c7: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w -5060954336481097949
      // 0cf: lload 5
      // 0d1: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ior
      // 0d7: iand
      // 0d8: ifne 152
      // 0db: goto 0e9
      // 0de: ldc2_w -5054175345674257001
      // 0e1: lload 5
      // 0e3: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: aload 0
      // 0ea: iload 3
      // 0eb: iload 8
      // 0ed: iload 2
      // 0ee: invokevirtual a/mL.o (III)Z
      // 0f1: aload 7
      // 0f3: ifnull 153
      // 0f6: goto 104
      // 0f9: ldc2_w -5054175345674257001
      // 0fc: lload 5
      // 0fe: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: ifne 152
      // 107: goto 115
      // 10a: ldc2_w -5054175345674257001
      // 10d: lload 5
      // 10f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 0
      // 116: iload 3
      // 117: iload 8
      // 119: iload 2
      // 11a: ldc2_w -5061340932174985492
      // 11d: lload 5
      // 11f: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ldc2_w -5053736770451572342
      // 127: lload 5
      // 129: invokedynamic º (Ljava/lang/Object;IIILjava/lang/Object;JJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 7
      // 130: ifnull 158
      // 133: goto 141
      // 136: ldc2_w -5054175345674257001
      // 139: lload 5
      // 13b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: ifeq 154
      // 144: goto 152
      // 147: ldc2_w -5054175345674257001
      // 14a: lload 5
      // 14c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: bipush 1
      // 153: ireturn
      // 154: iload 8
      // 156: bipush 1
      // 157: isub
      // 158: istore 9
      // 15a: aload 0
      // 15b: iload 3
      // 15c: iload 9
      // 15e: iload 2
      // 15f: ldc2_w -5061652780484007217
      // 162: lload 5
      // 164: invokedynamic º (Ljava/lang/Object;IIIJJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: ifne 2c5
      // 16c: aload 7
      // 16e: ifnull 2d0
      // 171: iload 8
      // 173: aload 7
      // 175: ifnull 22a
      // 178: goto 186
      // 17b: ldc2_w -5054175345674257001
      // 17e: lload 5
      // 180: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: iload 9
      // 188: isub
      // 189: ldc2_w -3934461716974238221
      // 18c: lload 5
      // 18e: lcmp
      // 18f: ifgt 21c
      // 192: bipush 3
      // 193: if_icmpgt 21b
      // 196: goto 1a4
      // 199: ldc2_w -5054175345674257001
      // 19c: lload 5
      // 19e: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: aload 0
      // 1a5: iload 3
      // 1a6: iload 9
      // 1a8: iload 2
      // 1a9: ldc2_w -5054075983055831694
      // 1ac: lload 5
      // 1ae: invokedynamic º (Ljava/lang/Object;IIIJJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: aload 7
      // 1b5: ifnull 22a
      // 1b8: goto 1c6
      // 1bb: ldc2_w -5054175345674257001
      // 1be: lload 5
      // 1c0: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: athrow
      // 1c6: ifeq 21b
      // 1c9: goto 1d7
      // 1cc: ldc2_w -5054175345674257001
      // 1cf: lload 5
      // 1d1: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: aload 0
      // 1d8: iload 3
      // 1d9: iload 9
      // 1db: iload 2
      // 1dc: lconst_0
      // 1dd: lload 5
      // 1df: lcmp
      // 1e0: ifgt 232
      // 1e3: aload 7
      // 1e5: ifnull 232
      // 1e8: goto 1f6
      // 1eb: ldc2_w -5054175345674257001
      // 1ee: lload 5
      // 1f0: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: athrow
      // 1f6: ldc2_w -5053177031134197172
      // 1f9: lload 5
      // 1fb: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: ldc2_w -5053736770451572342
      // 203: lload 5
      // 205: invokedynamic º (Ljava/lang/Object;IIILjava/lang/Object;JJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: ifeq 22b
      // 20d: goto 21b
      // 210: ldc2_w -5054175345674257001
      // 213: lload 5
      // 215: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: athrow
      // 21b: bipush 0
      // 21c: goto 22a
      // 21f: ldc2_w -5054175345674257001
      // 222: lload 5
      // 224: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: athrow
      // 22a: ireturn
      // 22b: aload 0
      // 22c: iload 3
      // 22d: iload 9
      // 22f: bipush 1
      // 230: isub
      // 231: iload 2
      // 232: ldc2_w -5053526371328340632
      // 235: lload 5
      // 237: invokedynamic º (Ljava/lang/Object;IIIJJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: aload 7
      // 23e: ifnull 2bc
      // 241: ifne 2bb
      // 244: goto 252
      // 247: ldc2_w -5054175345674257001
      // 24a: lload 5
      // 24c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: athrow
      // 252: aload 0
      // 253: iload 3
      // 254: iload 9
      // 256: iload 2
      // 257: invokevirtual a/mL.o (III)Z
      // 25a: aload 7
      // 25c: ifnull 2bc
      // 25f: goto 26d
      // 262: ldc2_w -5054175345674257001
      // 265: lload 5
      // 267: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: athrow
      // 26d: ifne 2bb
      // 270: goto 27e
      // 273: ldc2_w -5054175345674257001
      // 276: lload 5
      // 278: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: athrow
      // 27e: aload 0
      // 27f: iload 3
      // 280: iload 9
      // 282: iload 2
      // 283: ldc2_w -5061340932174985492
      // 286: lload 5
      // 288: invokedynamic g (JJ)La/dT; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: ldc2_w -5053736770451572342
      // 290: lload 5
      // 292: invokedynamic º (Ljava/lang/Object;IIILjava/lang/Object;JJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: aload 7
      // 299: ifnull 2bc
      // 29c: goto 2aa
      // 29f: ldc2_w -5054175345674257001
      // 2a2: lload 5
      // 2a4: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: athrow
      // 2aa: ifeq 2bd
      // 2ad: goto 2bb
      // 2b0: ldc2_w -5054175345674257001
      // 2b3: lload 5
      // 2b5: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: athrow
      // 2bb: bipush 1
      // 2bc: ireturn
      // 2bd: iinc 9 -1
      // 2c0: aload 7
      // 2c2: ifnonnull 15a
      // 2c5: iload 9
      // 2c7: lconst_0
      // 2c8: lload 5
      // 2ca: lcmp
      // 2cb: ifgt 055
      // 2ce: istore 8
      // 2d0: goto 044
      // try (36 -> 52): 53 java/lang/IllegalStateException
      // try (50 -> 64): 65 java/lang/IllegalStateException
      // try (69 -> 99): 100 java/lang/IllegalStateException
      // try (84 -> 111): 112 java/lang/IllegalStateException
      // try (104 -> 117): 118 java/lang/IllegalStateException
      // try (116 -> 134): 135 java/lang/IllegalStateException
      // try (122 -> 140): 141 java/lang/IllegalStateException
      // try (159 -> 164): 165 java/lang/IllegalStateException
      // try (161 -> 177): 178 java/lang/IllegalStateException
      // try (169 -> 191): 192 java/lang/IllegalStateException
      // try (182 -> 197): 198 java/lang/IllegalStateException
      // try (196 -> 212): 213 java/lang/IllegalStateException
      // try (202 -> 224): 225 java/lang/IllegalStateException
      // try (217 -> 230): 231 java/lang/IllegalStateException
      // try (242 -> 248): 249 java/lang/IllegalStateException
      // try (247 -> 260): 261 java/lang/IllegalStateException
      // try (253 -> 266): 267 java/lang/IllegalStateException
      // try (265 -> 283): 284 java/lang/IllegalStateException
      // try (271 -> 289): 290 java/lang/IllegalStateException
   }

   public int s(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mL.a J
      // 03: ldc2_w 106466716136531
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -6556708127427563314
      // 0c: lload 4
      // 0e: invokedynamic V (JJ)[I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: iload 2
      // 14: istore 7
      // 16: astore 6
      // 18: iload 7
      // 1a: aload 0
      // 1b: getfield a/mL.i La/dw;
      // 1e: ldc2_w -6555517018316535591
      // 21: lload 4
      // 23: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: if_icmpge b0
      // 2b: aload 0
      // 2c: iload 1
      // 2d: iload 7
      // 2f: bipush 1
      // 30: iadd
      // 31: iload 3
      // 32: ldc2_w -6549966519783598559
      // 35: lload 4
      // 37: invokedynamic º (Ljava/lang/Object;IIIJJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: aload 6
      // 3e: ifnull b2
      // 41: aload 6
      // 43: ifnull b2
      // 46: goto 54
      // 49: ldc2_w -6550027999580823211
      // 4c: lload 4
      // 4e: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: ifeq b0
      // 57: goto 65
      // 5a: ldc2_w -6550027999580823211
      // 5d: lload 4
      // 5f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 0
      // 66: iload 1
      // 67: iload 7
      // 69: bipush 1
      // 6a: iadd
      // 6b: iload 3
      // 6c: ldc2_w -6548789274734714448
      // 6f: lload 4
      // 71: invokedynamic º (Ljava/lang/Object;IIIJJ)Z bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: aload 6
      // 78: ifnull b2
      // 7b: goto 89
      // 7e: ldc2_w -6550027999580823211
      // 81: lload 4
      // 83: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: ifeq b0
      // 8c: goto 9a
      // 8f: ldc2_w -6550027999580823211
      // 92: lload 4
      // 94: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: iinc 7 1
      // 9d: aload 6
      // 9f: ifnonnull 18
      // a2: goto b0
      // a5: ldc2_w -6550027999580823211
      // a8: lload 4
      // aa: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/mL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: iload 7
      // b2: ireturn
      // try (17 -> 30): 31 java/lang/IllegalStateException
      // try (28 -> 36): 37 java/lang/IllegalStateException
      // try (35 -> 52): 53 java/lang/IllegalStateException
      // try (41 -> 58): 59 java/lang/IllegalStateException
      // try (57 -> 66): 67 java/lang/IllegalStateException
   }

   static {
      Loader.initClass(mL.class);
      _f65911e93f833f3e74ceca6771ea944e();
   }

   private static native IllegalStateException a(IllegalStateException var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22740;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
         throw new RuntimeException("a/mL", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = k.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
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
         throw new RuntimeException("a/mL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static native int a(long var0, long var2);

   private static native void a();

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4], false, mL.class.getClassLoader());
            m[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static native Field a(Class var0, String var1, Class var2);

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

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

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

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _f65911e93f833f3e74ceca6771ea944e();
}
