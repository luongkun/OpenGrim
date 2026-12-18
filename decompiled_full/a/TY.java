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

public class TY {
   private static final int x;
   private static final long P;
   private static final long S;
   private static final double r = 0.1;
   private static final double m = 1.0E-6;
   private static final int j;
   private final MH Y;
   private final long[] C;
   private final double[] g;
   private final double[] T;
   private final double[] k;
   private final double[] U;
   private int c;
   private int v;
   private long W;
   private static final long a = odd.GN(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap h;
   private static final Map i;
   private static final Object[] l = new Object[26];
   private static final String[] n = new String[26];

   public TY(MH param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TY.a J
      // 03: ldc2_w 7016089830170
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2203684858321770995
      // 0b: lload 2
      // 0c: invokedynamic $ (JJ)Z bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: aload 0
      // 16: sipush 31426
      // 19: ldc2_w 3183789023605479231
      // 1c: lload 2
      // 1d: lxor
      // 1e: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: newarray 11
      // 25: putfield a/TY.C [J
      // 28: aload 0
      // 29: sipush 31426
      // 2c: ldc2_w 3183789023605479231
      // 2f: lload 2
      // 30: lxor
      // 31: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: newarray 7
      // 38: putfield a/TY.g [D
      // 3b: istore 4
      // 3d: aload 0
      // 3e: sipush 1924
      // 41: ldc2_w 8765130234483288701
      // 44: lload 2
      // 45: lxor
      // 46: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: newarray 7
      // 4d: putfield a/TY.T [D
      // 50: aload 0
      // 51: sipush 15750
      // 54: ldc2_w 3873780744510017661
      // 57: lload 2
      // 58: lxor
      // 59: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: newarray 7
      // 60: putfield a/TY.k [D
      // 63: aload 0
      // 64: bipush 3
      // 65: newarray 7
      // 67: putfield a/TY.U [D
      // 6a: aload 0
      // 6b: sipush 12568
      // 6e: ldc2_w 5790895849372327143
      // 71: lload 2
      // 72: lxor
      // 73: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: putfield a/TY.c I
      // 7b: aload 0
      // 7c: aload 1
      // 7d: aconst_null
      // 7e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 81: checkcast a/MH
      // 84: putfield a/TY.Y La/MH;
      // 87: iload 4
      // 89: ifne bd
      // 8c: ldc2_w 2203026690038028922
      // 8f: lload 2
      // 90: invokedynamic $ (JJ)Z bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: ifeq b3
      // 98: goto a5
      // 9b: ldc2_w 2203058448247758481
      // 9e: lload 2
      // 9f: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: bipush 0
      // a6: goto b4
      // a9: ldc2_w 2203058448247758481
      // ac: lload 2
      // ad: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: bipush 1
      // b4: ldc2_w 2203583788059053485
      // b7: lload 2
      // b8: invokedynamic $ (ZJJ)V bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: return
      // try (26 -> 65): 66 java/lang/IllegalArgumentException
      // try (61 -> 72): 72 java/lang/IllegalArgumentException
   }

   public void u(long param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/TY.a J
      // 003: ldc2_w 96407268874185
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 740383079304269088
      // 00c: lload 5
      // 00e: invokedynamic $ (JJ)Z bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 7
      // 015: dload 3
      // 016: invokestatic java/lang/Double.isFinite (D)Z
      // 019: iload 7
      // 01b: ifeq 05c
      // 01e: ifne 045
      // 021: goto 02f
      // 024: ldc2_w 739017171089361474
      // 027: lload 5
      // 029: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: new java/lang/IllegalArgumentException
      // 032: dup
      // 033: dload 3
      // 034: pop2
      // 035: aconst_null
      // 036: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 039: athrow
      // 03a: ldc2_w 739017171089361474
      // 03d: lload 5
      // 03f: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: aload 0
      // 046: iload 7
      // 048: ifeq 0a8
      // 04b: getfield a/TY.v I
      // 04e: goto 05c
      // 051: ldc2_w 739017171089361474
      // 054: lload 5
      // 056: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: ifle 0a7
      // 05f: lload 1
      // 060: aload 0
      // 061: getfield a/TY.C [J
      // 064: aload 0
      // 065: getfield a/TY.c I
      // 068: laload
      // 069: lcmp
      // 06a: iload 7
      // 06c: ifeq 0ab
      // 06f: goto 07d
      // 072: ldc2_w 739017171089361474
      // 075: lload 5
      // 077: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: ifge 0a7
      // 080: goto 08e
      // 083: ldc2_w 739017171089361474
      // 086: lload 5
      // 088: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: ldc2_w 739761014130637886
      // 092: lload 5
      // 094: invokedynamic w (Ljava/lang/Object;JJ)V bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: goto 0a7
      // 09c: ldc2_w 739017171089361474
      // 09f: lload 5
      // 0a1: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 0
      // 0a8: getfield a/TY.v I
      // 0ab: iload 7
      // 0ad: ifeq 0f2
      // 0b0: ifne 0d9
      // 0b3: goto 0c1
      // 0b6: ldc2_w 739017171089361474
      // 0b9: lload 5
      // 0bb: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 0
      // 0c2: lload 1
      // 0c3: putfield a/TY.W J
      // 0c6: iload 7
      // 0c8: ifne 11b
      // 0cb: goto 0d9
      // 0ce: ldc2_w 739017171089361474
      // 0d1: lload 5
      // 0d3: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: dload 3
      // 0da: aload 0
      // 0db: getfield a/TY.g [D
      // 0de: aload 0
      // 0df: getfield a/TY.c I
      // 0e2: daload
      // 0e3: dcmpl
      // 0e4: goto 0f2
      // 0e7: ldc2_w 739017171089361474
      // 0ea: lload 5
      // 0ec: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: iload 7
      // 0f4: ifeq 132
      // 0f7: ifeq 11b
      // 0fa: goto 108
      // 0fd: ldc2_w 739017171089361474
      // 100: lload 5
      // 102: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 0
      // 109: lload 1
      // 10a: putfield a/TY.W J
      // 10d: goto 11b
      // 110: ldc2_w 739017171089361474
      // 113: lload 5
      // 115: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: aload 0
      // 11c: iload 7
      // 11e: ifeq 195
      // 121: getfield a/TY.v I
      // 124: goto 132
      // 127: ldc2_w 739017171089361474
      // 12a: lload 5
      // 12c: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: ifle 167
      // 135: lload 1
      // 136: aload 0
      // 137: getfield a/TY.C [J
      // 13a: aload 0
      // 13b: getfield a/TY.c I
      // 13e: laload
      // 13f: lcmp
      // 140: ifne 167
      // 143: goto 151
      // 146: ldc2_w 739017171089361474
      // 149: lload 5
      // 14b: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: aload 0
      // 152: getfield a/TY.g [D
      // 155: aload 0
      // 156: getfield a/TY.c I
      // 159: dload 3
      // 15a: dastore
      // 15b: return
      // 15c: ldc2_w 739017171089361474
      // 15f: lload 5
      // 161: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: aload 0
      // 168: aload 0
      // 169: getfield a/TY.c I
      // 16c: bipush 1
      // 16d: iadd
      // 16e: sipush 31426
      // 171: ldc2_w 3183841460349027308
      // 174: lload 5
      // 176: lxor
      // 177: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: irem
      // 17d: putfield a/TY.c I
      // 180: aload 0
      // 181: getfield a/TY.C [J
      // 184: aload 0
      // 185: getfield a/TY.c I
      // 188: lload 1
      // 189: lastore
      // 18a: aload 0
      // 18b: getfield a/TY.g [D
      // 18e: aload 0
      // 18f: getfield a/TY.c I
      // 192: dload 3
      // 193: dastore
      // 194: aload 0
      // 195: aload 0
      // 196: getfield a/TY.v I
      // 199: bipush 1
      // 19a: iadd
      // 19b: sipush 31426
      // 19e: ldc2_w 3183841460349027308
      // 1a1: lload 5
      // 1a3: lxor
      // 1a4: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: invokestatic java/lang/Math.min (II)I
      // 1ac: putfield a/TY.v I
      // 1af: ldc2_w 739127816009993897
      // 1b2: lload 5
      // 1b4: invokedynamic $ (JJ)Z bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ifne 1e9
      // 1bc: iload 7
      // 1be: ifeq 1de
      // 1c1: goto 1cf
      // 1c4: ldc2_w 739017171089361474
      // 1c7: lload 5
      // 1c9: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: athrow
      // 1cf: bipush 0
      // 1d0: goto 1df
      // 1d3: ldc2_w 739017171089361474
      // 1d6: lload 5
      // 1d8: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: bipush 1
      // 1df: ldc2_w 740293911992605742
      // 1e2: lload 5
      // 1e4: invokedynamic $ (ZJJ)V bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: return
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (12 -> 25): 25 java/lang/IllegalArgumentException
      // try (29 -> 33): 34 java/lang/IllegalArgumentException
      // try (38 -> 48): 49 java/lang/IllegalArgumentException
      // try (39 -> 54): 55 java/lang/IllegalArgumentException
      // try (53 -> 63): 64 java/lang/IllegalArgumentException
      // try (70 -> 73): 74 java/lang/IllegalArgumentException
      // try (72 -> 83): 84 java/lang/IllegalArgumentException
      // try (78 -> 95): 96 java/lang/IllegalArgumentException
      // try (100 -> 103): 104 java/lang/IllegalArgumentException
      // try (102 -> 111): 112 java/lang/IllegalArgumentException
      // try (116 -> 120): 121 java/lang/IllegalArgumentException
      // try (125 -> 134): 135 java/lang/IllegalArgumentException
      // try (126 -> 146): 146 java/lang/IllegalArgumentException
      // try (175 -> 192): 193 java/lang/IllegalArgumentException
      // try (190 -> 199): 199 java/lang/IllegalArgumentException
   }

   public double d(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/TY.a J
      // 003: ldc2_w 133219806044819
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 56916687850478
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 24110965262770
      // 014: lxor
      // 015: dup2
      // 016: bipush 16
      // 018: lushr
      // 019: lstore 7
      // 01b: dup2
      // 01c: bipush 48
      // 01e: lshl
      // 01f: bipush 48
      // 021: lushr
      // 022: l2i
      // 023: istore 9
      // 025: pop2
      // 026: pop2
      // 027: ldc2_w -4675594832633605116
      // 02a: lload 3
      // 02b: invokedynamic $ (JJ)Z bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: istore 10
      // 032: aload 0
      // 033: getfield a/TY.v I
      // 036: bipush 2
      // 037: swap
      // 038: dup_x1
      // 039: istore 13
      // 03b: iload 10
      // 03d: ifne 083
      // 040: if_icmplt 067
      // 043: goto 050
      // 046: ldc2_w -4675956095145558248
      // 049: lload 3
      // 04a: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: iload 13
      // 052: sipush 20040
      // 055: ldc2_w 2148314180867703344
      // 058: lload 3
      // 059: lxor
      // 05a: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ixor
      // 060: istore 14
      // 062: iload 10
      // 064: ifeq 1cd
      // 067: iload 13
      // 069: sipush 30008
      // 06c: ldc2_w 3284108895592839501
      // 06f: lload 3
      // 070: lxor
      // 071: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: goto 083
      // 079: ldc2_w -4675956095145558248
      // 07c: lload 3
      // 07d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: ixor
      // 084: istore 14
      // 086: iload 10
      // 088: ifeq 1cd
      // 08b: lload 1
      // 08c: aload 0
      // 08d: getfield a/TY.C [J
      // 090: aload 0
      // 091: getfield a/TY.c I
      // 094: laload
      // 095: invokestatic java/lang/Math.max (JJ)J
      // 098: aload 0
      // 099: getfield a/TY.W J
      // 09c: lsub
      // 09d: sipush 10384
      // 0a0: ldc2_w 7182535450435419331
      // 0a3: lload 3
      // 0a4: lxor
      // 0a5: invokedynamic i (IJ)J bsm=a/TY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: lcmp
      // 0ab: iload 10
      // 0ad: ifne 0f7
      // 0b0: goto 0bd
      // 0b3: ldc2_w -4675956095145558248
      // 0b6: lload 3
      // 0b7: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: dup
      // 0be: istore 13
      // 0c0: iflt 0da
      // 0c3: iload 13
      // 0c5: sipush 3470
      // 0c8: ldc2_w 2936088214468985343
      // 0cb: lload 3
      // 0cc: lxor
      // 0cd: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ixor
      // 0d3: istore 14
      // 0d5: iload 10
      // 0d7: ifeq 1cd
      // 0da: iload 13
      // 0dc: sipush 23203
      // 0df: ldc2_w 9007074775205664468
      // 0e2: lload 3
      // 0e3: lxor
      // 0e4: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ixor
      // 0ea: goto 0f7
      // 0ed: ldc2_w -4675956095145558248
      // 0f0: lload 3
      // 0f1: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: istore 14
      // 0f9: iload 10
      // 0fb: ifeq 1cd
      // 0fe: dconst_0
      // 0ff: dreturn
      // 100: aload 0
      // 101: lload 7
      // 103: iload 9
      // 105: i2s
      // 106: bipush 2
      // 107: anewarray 4
      // 10a: dup_x1
      // 10b: swap
      // 10c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10f: bipush 1
      // 110: swap
      // 111: aastore
      // 112: dup_x2
      // 113: dup_x2
      // 114: pop
      // 115: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 118: bipush 0
      // 119: swap
      // 11a: aastore
      // 11b: ldc2_w -4675428580624035127
      // 11e: lload 3
      // 11f: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: istore 11
      // 126: iload 11
      // 128: iload 10
      // 12a: ifne 152
      // 12d: bipush 2
      // 12e: if_icmpge 14a
      // 131: goto 13e
      // 134: ldc2_w -4675956095145558248
      // 137: lload 3
      // 138: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: dconst_0
      // 13f: dreturn
      // 140: ldc2_w -4675956095145558248
      // 143: lload 3
      // 144: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: iload 11
      // 14c: bipush 1
      // 14d: isub
      // 14e: bipush 2
      // 14f: invokestatic java/lang/Math.min (II)I
      // 152: istore 12
      // 154: iload 12
      // 156: bipush 1
      // 157: if_icmplt 1cb
      // 15a: aload 0
      // 15b: iload 10
      // 15d: ifne 1ac
      // 160: lload 5
      // 162: iload 11
      // 164: iload 12
      // 166: bipush 1
      // 167: iadd
      // 168: bipush 3
      // 169: anewarray 4
      // 16c: dup_x1
      // 16d: swap
      // 16e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 171: bipush 2
      // 172: swap
      // 173: aastore
      // 174: dup_x1
      // 175: swap
      // 176: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 179: bipush 1
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x2
      // 17d: dup_x2
      // 17e: pop
      // 17f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 182: bipush 0
      // 183: swap
      // 184: aastore
      // 185: ldc2_w -4675553532186373018
      // 188: lload 3
      // 189: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: ifeq 1c3
      // 191: goto 19e
      // 194: ldc2_w -4675956095145558248
      // 197: lload 3
      // 198: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: aload 0
      // 19f: goto 1ac
      // 1a2: ldc2_w -4675956095145558248
      // 1a5: lload 3
      // 1a6: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: athrow
      // 1ac: getfield a/TY.Y La/MH;
      // 1af: aload 0
      // 1b0: getfield a/TY.U [D
      // 1b3: bipush 1
      // 1b4: daload
      // 1b5: ldc2_w 0.1
      // 1b8: ddiv
      // 1b9: ldc2_w -4675205383611737082
      // 1bc: lload 3
      // 1bd: invokedynamic w (Ljava/lang/Object;DJJ)D bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: dreturn
      // 1c3: iinc 12 -1
      // 1c6: iload 10
      // 1c8: ifeq 154
      // 1cb: dconst_0
      // 1cc: dreturn
      // 1cd: iload 14
      // 1cf: iload 13
      // 1d1: ixor
      // 1d2: sipush 30008
      // 1d5: ldc2_w 3284108895592839501
      // 1d8: lload 3
      // 1d9: lxor
      // 1da: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ixor
      // 1e0: tableswitch 32 0 3 -226 -224 -226 -341
      // 200: aconst_null
      // 201: athrow
      // try (35 -> 38): 39 java/lang/IllegalArgumentException
      // try (51 -> 59): 60 java/lang/IllegalArgumentException
      // try (66 -> 86): 87 java/lang/IllegalArgumentException
      // try (102 -> 111): 112 java/lang/IllegalArgumentException
      // try (144 -> 149): 150 java/lang/IllegalArgumentException
      // try (147 -> 156): 156 java/lang/IllegalArgumentException
      // try (169 -> 202): 203 java/lang/IllegalArgumentException
      // try (172 -> 208): 209 java/lang/IllegalArgumentException
   }

   public void a() {
      long var1 = a ^ 114778799003983L;
      this.v = a<"n">(2099, 6236510572678266774L ^ var1);
      this.c = a<"n">(12568, 5790796869871273650L ^ var1);
   }

   private int J(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: pop
      // 16: lload 3
      // 17: bipush 16
      // 19: lshl
      // 1a: iload 2
      // 1b: i2l
      // 1c: bipush 48
      // 1e: lshl
      // 1f: bipush 48
      // 21: lushr
      // 22: lor
      // 23: getstatic a/TY.a J
      // 26: lxor
      // 27: lstore 5
      // 29: lload 5
      // 2b: dup2
      // 2c: ldc2_w 20931635133501
      // 2f: lxor
      // 30: lstore 7
      // 32: pop2
      // 33: ldc2_w 7720642440847649859
      // 36: lload 5
      // 38: invokedynamic $ (JJ)Z bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: aload 0
      // 3e: getfield a/TY.C [J
      // 41: aload 0
      // 42: getfield a/TY.c I
      // 45: laload
      // 46: lstore 10
      // 48: istore 9
      // 4a: bipush 0
      // 4b: istore 12
      // 4d: iload 12
      // 4f: aload 0
      // 50: getfield a/TY.v I
      // 53: if_icmpge da
      // 56: lload 10
      // 58: aload 0
      // 59: getfield a/TY.C [J
      // 5c: aload 0
      // 5d: lload 7
      // 5f: iload 12
      // 61: bipush 2
      // 62: anewarray 4
      // 65: dup_x1
      // 66: swap
      // 67: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6a: bipush 1
      // 6b: swap
      // 6c: aastore
      // 6d: dup_x2
      // 6e: dup_x2
      // 6f: pop
      // 70: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 73: bipush 0
      // 74: swap
      // 75: aastore
      // 76: ldc2_w 7720307091676167734
      // 79: lload 5
      // 7b: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: laload
      // 81: lsub
      // 82: sipush 1448
      // 85: ldc2_w 4539622732027430337
      // 88: lload 5
      // 8a: lxor
      // 8b: invokedynamic i (IJ)J bsm=a/TY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: lcmp
      // 91: iload 9
      // 93: iload 2
      // 94: ifge 9c
      // 97: ifeq dc
      // 9a: iload 9
      // 9c: ifeq dc
      // 9f: goto ad
      // a2: ldc2_w 7719980288592407329
      // a5: lload 5
      // a7: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: ifgt da
      // b0: goto be
      // b3: ldc2_w 7719980288592407329
      // b6: lload 5
      // b8: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: iinc 12 1
      // c1: iload 9
      // c3: ifne 4d
      // c6: lload 3
      // c7: lconst_1
      // c8: lcmp
      // c9: ifle da
      // cc: goto da
      // cf: ldc2_w 7719980288592407329
      // d2: lload 5
      // d4: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: athrow
      // da: iload 12
      // dc: ireturn
      // try (49 -> 87): 88 java/lang/IllegalArgumentException
      // try (85 -> 93): 94 java/lang/IllegalArgumentException
      // try (92 -> 101): 106 java/lang/IllegalArgumentException
   }

   private int s(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      var3 = a ^ var3;
      return Math.floorMod(this.c - var2, a<"n">(31426, 3183885043313361721L ^ var3));
   }

   private boolean j(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 4
      // 021: pop
      // 022: getstatic a/TY.a J
      // 025: lload 2
      // 026: lxor
      // 027: lstore 2
      // 028: lload 2
      // 029: dup2
      // 02a: ldc2_w 109732634662022
      // 02d: lxor
      // 02e: dup2
      // 02f: bipush 48
      // 031: lushr
      // 032: l2i
      // 033: istore 6
      // 035: dup2
      // 036: bipush 16
      // 038: lshl
      // 039: bipush 32
      // 03b: lushr
      // 03c: l2i
      // 03d: istore 7
      // 03f: dup2
      // 040: bipush 48
      // 042: lshl
      // 043: bipush 48
      // 045: lushr
      // 046: l2i
      // 047: istore 8
      // 049: pop2
      // 04a: dup2
      // 04b: ldc2_w 58444604128865
      // 04e: lxor
      // 04f: lstore 9
      // 051: pop2
      // 052: aload 0
      // 053: getfield a/TY.C [J
      // 056: aload 0
      // 057: getfield a/TY.c I
      // 05a: laload
      // 05b: lstore 12
      // 05d: ldc2_w 7600280619882119777
      // 060: lload 2
      // 061: invokedynamic $ (JJ)Z bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: bipush 0
      // 067: istore 14
      // 069: istore 11
      // 06b: iload 14
      // 06d: iload 5
      // 06f: if_icmpge 0f8
      // 072: aload 0
      // 073: getfield a/TY.C [J
      // 076: aload 0
      // 077: lload 9
      // 079: iload 14
      // 07b: bipush 2
      // 07c: anewarray 4
      // 07f: dup_x1
      // 080: swap
      // 081: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 084: bipush 1
      // 085: swap
      // 086: aastore
      // 087: dup_x2
      // 088: dup_x2
      // 089: pop
      // 08a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08d: bipush 0
      // 08e: swap
      // 08f: aastore
      // 090: ldc2_w 7599873073620876394
      // 093: lload 2
      // 094: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: laload
      // 09a: lload 12
      // 09c: lsub
      // 09d: l2d
      // 09e: ldc2_w 1.0E8
      // 0a1: ddiv
      // 0a2: dstore 15
      // 0a4: iload 11
      // 0a6: ifne 101
      // 0a9: dconst_1
      // 0aa: dstore 17
      // 0ac: bipush 0
      // 0ad: istore 19
      // 0af: iload 19
      // 0b1: iload 4
      // 0b3: if_icmpge 0ea
      // 0b6: aload 0
      // 0b7: getfield a/TY.T [D
      // 0ba: iload 19
      // 0bc: sipush 31426
      // 0bf: ldc2_w 3183769812708073683
      // 0c2: lload 2
      // 0c3: lxor
      // 0c4: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: imul
      // 0ca: iload 14
      // 0cc: iadd
      // 0cd: dload 17
      // 0cf: dastore
      // 0d0: lload 2
      // 0d1: lconst_1
      // 0d2: lcmp
      // 0d3: iflt 2f5
      // 0d6: dload 17
      // 0d8: iload 11
      // 0da: ifne 2f3
      // 0dd: dload 15
      // 0df: dmul
      // 0e0: dstore 17
      // 0e2: iload 11
      // 0e4: iinc 19 1
      // 0e7: ifeq 0af
      // 0ea: lload 2
      // 0eb: lconst_1
      // 0ec: lcmp
      // 0ed: iflt 0d6
      // 0f0: iinc 14 1
      // 0f3: iload 11
      // 0f5: ifeq 06b
      // 0f8: lconst_0
      // 0f9: lload 2
      // 0fa: lcmp
      // 0fb: ifge 101
      // 0fe: bipush 0
      // 0ff: istore 14
      // 101: iload 14
      // 103: iload 4
      // 105: if_icmpge 2d4
      // 108: iload 11
      // 10a: lconst_0
      // 10b: lload 2
      // 10c: lcmp
      // 10d: ifgt 2e2
      // 110: ifne 2e0
      // 113: iload 14
      // 115: sipush 31426
      // 118: ldc2_w 3183769812708073683
      // 11b: lload 2
      // 11c: lxor
      // 11d: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: imul
      // 123: istore 15
      // 125: bipush 0
      // 126: istore 16
      // 128: iload 16
      // 12a: iload 14
      // 12c: if_icmpge 1fb
      // 12f: aload 0
      // 130: iload 15
      // 132: iload 16
      // 134: sipush 31426
      // 137: ldc2_w 3183769812708073683
      // 13a: lload 2
      // 13b: lxor
      // 13c: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: imul
      // 142: iload 6
      // 144: i2c
      // 145: iload 5
      // 147: iload 7
      // 149: iload 8
      // 14b: bipush 6
      // 14d: anewarray 4
      // 150: dup_x1
      // 151: swap
      // 152: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 155: bipush 5
      // 156: swap
      // 157: aastore
      // 158: dup_x1
      // 159: swap
      // 15a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15d: bipush 4
      // 15e: swap
      // 15f: aastore
      // 160: dup_x1
      // 161: swap
      // 162: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 165: bipush 3
      // 166: swap
      // 167: aastore
      // 168: dup_x1
      // 169: swap
      // 16a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16d: bipush 2
      // 16e: swap
      // 16f: aastore
      // 170: dup_x1
      // 171: swap
      // 172: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 175: bipush 1
      // 176: swap
      // 177: aastore
      // 178: dup_x1
      // 179: swap
      // 17a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17d: bipush 0
      // 17e: swap
      // 17f: aastore
      // 180: ldc2_w 7600361010433749593
      // 183: lload 2
      // 184: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: dstore 17
      // 18b: aload 0
      // 18c: getfield a/TY.k [D
      // 18f: iload 16
      // 191: bipush 3
      // 192: imul
      // 193: iload 14
      // 195: iadd
      // 196: dload 17
      // 198: dastore
      // 199: iload 11
      // 19b: ifne 101
      // 19e: ldc2_w 4534411934085358172
      // 1a1: lload 2
      // 1a2: lcmp
      // 1a3: ifle 2e0
      // 1a6: bipush 0
      // 1a7: istore 19
      // 1a9: iload 19
      // 1ab: iload 5
      // 1ad: if_icmpge 1eb
      // 1b0: aload 0
      // 1b1: getfield a/TY.T [D
      // 1b4: iload 15
      // 1b6: iload 19
      // 1b8: iadd
      // 1b9: dup2
      // 1ba: daload
      // 1bb: dload 17
      // 1bd: aload 0
      // 1be: getfield a/TY.T [D
      // 1c1: iload 16
      // 1c3: sipush 31426
      // 1c6: ldc2_w 3183769812708073683
      // 1c9: lload 2
      // 1ca: lxor
      // 1cb: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: imul
      // 1d1: iload 19
      // 1d3: iadd
      // 1d4: daload
      // 1d5: dmul
      // 1d6: dsub
      // 1d7: iload 11
      // 1d9: ifne 198
      // 1dc: dastore
      // 1dd: lload 2
      // 1de: lconst_1
      // 1df: lcmp
      // 1e0: ifle 1a9
      // 1e3: iload 11
      // 1e5: iinc 19 1
      // 1e8: ifeq 1a9
      // 1eb: lload 2
      // 1ec: ldc2_w 8570024884259828071
      // 1ef: lcmp
      // 1f0: ifge 199
      // 1f3: iinc 16 1
      // 1f6: iload 11
      // 1f8: ifeq 128
      // 1fb: aload 0
      // 1fc: iload 15
      // 1fe: iload 15
      // 200: iload 6
      // 202: i2c
      // 203: iload 5
      // 205: iload 7
      // 207: iload 8
      // 209: bipush 6
      // 20b: anewarray 4
      // 20e: dup_x1
      // 20f: swap
      // 210: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 213: bipush 5
      // 214: swap
      // 215: aastore
      // 216: dup_x1
      // 217: swap
      // 218: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21b: bipush 4
      // 21c: swap
      // 21d: aastore
      // 21e: dup_x1
      // 21f: swap
      // 220: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 223: bipush 3
      // 224: swap
      // 225: aastore
      // 226: dup_x1
      // 227: swap
      // 228: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22b: bipush 2
      // 22c: swap
      // 22d: aastore
      // 22e: dup_x1
      // 22f: swap
      // 230: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 233: bipush 1
      // 234: swap
      // 235: aastore
      // 236: dup_x1
      // 237: swap
      // 238: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 23b: bipush 0
      // 23c: swap
      // 23d: lload 2
      // 23e: lconst_1
      // 23f: lcmp
      // 240: iflt 17f
      // 243: aastore
      // 244: ldc2_w 7600361010433749593
      // 247: lload 2
      // 248: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: invokestatic java/lang/Math.sqrt (D)D
      // 250: dstore 16
      // 252: iload 11
      // 254: lload 2
      // 255: lconst_1
      // 256: lcmp
      // 257: iflt 28e
      // 25a: ifne 28d
      // 25d: dload 16
      // 25f: ldc2_w 1.0E-6
      // 262: dcmpg
      // 263: ifge 27f
      // 266: goto 273
      // 269: ldc2_w 7601732048052709757
      // 26c: lload 2
      // 26d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: athrow
      // 273: bipush 0
      // 274: ireturn
      // 275: ldc2_w 7601732048052709757
      // 278: lload 2
      // 279: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: athrow
      // 27f: aload 0
      // 280: getfield a/TY.k [D
      // 283: iload 14
      // 285: bipush 3
      // 286: imul
      // 287: iload 14
      // 289: iadd
      // 28a: dload 16
      // 28c: dastore
      // 28d: bipush 0
      // 28e: istore 18
      // 290: iload 18
      // 292: iload 5
      // 294: if_icmpge 2cc
      // 297: iload 11
      // 299: lload 2
      // 29a: lconst_0
      // 29b: lcmp
      // 29c: iflt 2d1
      // 29f: ifne 2cf
      // 2a2: aload 0
      // 2a3: getfield a/TY.T [D
      // 2a6: iload 15
      // 2a8: iload 18
      // 2aa: iadd
      // 2ab: dup2
      // 2ac: daload
      // 2ad: dload 16
      // 2af: ddiv
      // 2b0: dastore
      // 2b1: iload 11
      // 2b3: iinc 18 1
      // 2b6: ifeq 290
      // 2b9: lconst_0
      // 2ba: lload 2
      // 2bb: lcmp
      // 2bc: ifgt 297
      // 2bf: goto 2cc
      // 2c2: ldc2_w 7601732048052709757
      // 2c5: lload 2
      // 2c6: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: athrow
      // 2cc: iinc 14 1
      // 2cf: iload 11
      // 2d1: ifeq 101
      // 2d4: iload 4
      // 2d6: bipush 1
      // 2d7: lload 2
      // 2d8: lconst_1
      // 2d9: lcmp
      // 2da: ifle 105
      // 2dd: isub
      // 2de: istore 14
      // 2e0: iload 14
      // 2e2: iflt 3cf
      // 2e5: dconst_0
      // 2e6: goto 2f3
      // 2e9: ldc2_w 7601732048052709757
      // 2ec: lload 2
      // 2ed: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: athrow
      // 2f3: dstore 15
      // 2f5: bipush 0
      // 2f6: iload 11
      // 2f8: ifne 3d6
      // 2fb: istore 17
      // 2fd: iload 17
      // 2ff: iload 5
      // 301: if_icmpge 36a
      // 304: dload 15
      // 306: lconst_0
      // 307: lload 2
      // 308: lcmp
      // 309: ifge 39f
      // 30c: aload 0
      // 30d: getfield a/TY.T [D
      // 310: iload 14
      // 312: sipush 31426
      // 315: ldc2_w 3183769812708073683
      // 318: lload 2
      // 319: lxor
      // 31a: invokedynamic n (IJ)I bsm=a/TY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: imul
      // 320: iload 11
      // 322: ifne 395
      // 325: iload 17
      // 327: iadd
      // 328: goto 335
      // 32b: ldc2_w 7601732048052709757
      // 32e: lload 2
      // 32f: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: athrow
      // 335: daload
      // 336: aload 0
      // 337: getfield a/TY.g [D
      // 33a: aload 0
      // 33b: lload 9
      // 33d: iload 17
      // 33f: bipush 2
      // 340: anewarray 4
      // 343: dup_x1
      // 344: swap
      // 345: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 348: bipush 1
      // 349: swap
      // 34a: aastore
      // 34b: dup_x2
      // 34c: dup_x2
      // 34d: pop
      // 34e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 351: bipush 0
      // 352: swap
      // 353: aastore
      // 354: ldc2_w 7599873073620876394
      // 357: lload 2
      // 358: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/TY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: daload
      // 35e: dmul
      // 35f: dadd
      // 360: dstore 15
      // 362: iload 11
      // 364: iinc 17 1
      // 367: ifeq 2fd
      // 36a: iload 14
      // 36c: bipush 1
      // 36d: lload 2
      // 36e: lconst_0
      // 36f: lcmp
      // 370: ifle 37a
      // 373: iadd
      // 374: istore 17
      // 376: iload 17
      // 378: iload 4
      // 37a: if_icmpge 3a9
      // 37d: dload 15
      // 37f: aload 0
      // 380: getfield a/TY.k [D
      // 383: iload 14
      // 385: bipush 3
      // 386: imul
      // 387: iload 11
      // 389: ifne 335
      // 38c: iload 17
      // 38e: lconst_1
      // 38f: lload 2
      // 390: lcmp
      // 391: ifgt 322
      // 394: iadd
      // 395: daload
      // 396: aload 0
      // 397: getfield a/TY.U [D
      // 39a: iload 17
      // 39c: daload
      // 39d: dmul
      // 39e: dsub
      // 39f: dstore 15
      // 3a1: iload 11
      // 3a3: iinc 17 1
      // 3a6: ifeq 376
      // 3a9: aload 0
      // 3aa: getfield a/TY.U [D
      // 3ad: iload 14
      // 3af: dload 15
      // 3b1: aload 0
      // 3b2: getfield a/TY.k [D
      // 3b5: iload 14
      // 3b7: bipush 3
      // 3b8: imul
      // 3b9: iload 14
      // 3bb: iadd
      // 3bc: daload
      // 3bd: ddiv
      // 3be: dastore
      // 3bf: ldc2_w -5572012048327413687
      // 3c2: lload 2
      // 3c3: lcmp
      // 3c4: ifge 362
      // 3c7: iload 11
      // 3c9: iinc 14 -1
      // 3cc: ifeq 2e0
      // 3cf: lload 2
      // 3d0: lconst_0
      // 3d1: lcmp
      // 3d2: ifle 2e0
      // 3d5: bipush 1
      // 3d6: ireturn
      // try (338 -> 348): 349 java/lang/IllegalArgumentException
      // try (344 -> 355): 355 java/lang/IllegalArgumentException
      // try (373 -> 392): 397 java/lang/IllegalArgumentException
      // try (412 -> 415): 416 java/lang/IllegalArgumentException
      // try (428 -> 446): 447 java/lang/IllegalArgumentException
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private double q(Object[] var1) {
      int var5 = (Integer)var1[1];
      int var3 = (Integer)var1[2];
      int var2 = (Integer)var1[3];
      int var7 = (Integer)var1[0];
      int var4 = (Integer)var1[5];
      int var6 = (Integer)var1[4];
      long var8 = ((long)var3 << 48 | (long)var6 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      double var11 = 0.0;
      boolean var10000 = c<"$">(2338530344188454674L, var8);
      int var13 = 0;
      boolean var10 = var10000;

      label28:
      while (true) {
         if (var13 < var2) {
            var14 = var11;
            if (var6 > 0) {
               if (!var10) {
                  break;
               }

               var14 = var11 + this.T[var7 + var13] * this.T[var5 + var13];
            }

            var11 = var14;
         } else if (var6 >= 0) {
            var14 = var11;
            break;
         }

         do {
            var13++;
            if (var10) {
               continue label28;
            }
         } while (var6 < 0);

         var14 = var11;
         break;
      }

      return var14;
   }

   static {
      b();
      long var11 = a ^ 89475459089203L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[11];
      int var16 = 0;
      String var17 = "Æ\u001f\bÔªK?tùµ!\u008d«%-\u0013ÊçÛ\u0017ä\u0099X°\b>ê±\u0085\u001d\u0007Dgôò\t\u009bÿÎ\u000b^x!Â0¢\u0094\u008cà¢\u0018yg£\u009e|?\u0084¯\u008f\u001fhÚÐÓ6\u0019\u0014¶1E<";
      int var18 = "Æ\u001f\bÔªK?tùµ!\u008d«%-\u0013ÊçÛ\u0017ä\u0099X°\b>ê±\u0085\u001d\u0007Dgôò\t\u009bÿÎ\u000b^x!Â0¢\u0094\u008cà¢\u0018yg£\u009e|?\u0084¯\u008f\u001fhÚÐÓ6\u0019\u0014¶1E<"
         .length();
      byte var15 = 0;

      label50:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var26 = var19;
         var10001 = var16++;
         long var34 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var39 = -1;

         while (true) {
            long var21 = var34;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var44 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var39) {
               case 0:
                  var26[var10001] = var44;
                  if (var15 >= var18) {
                     b = var19;
                     d = new ConcurrentHashMap();
                     x = a<"n">(28734, var11 ^ 5331286577453506021L);
                     j = a<"n">(12240, var11 ^ 6151795624083898883L);
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "j×ß\u0096\u0016Z\u0096?Ú\u0017¥èX\\\\¿";
                     int var5 = "j×ß\u0096\u0016Z\u0096?Ú\u0017¥èX\\\\¿".length();
                     byte var2 = 0;

                     label34:
                     while (true) {
                        int var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var31 = var3++;
                        long var37 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var42 = -1;

                        while (true) {
                           long var8 = var37;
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
                           var44 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var42) {
                              case 0:
                                 var28[var31] = var44;
                                 if (var2 >= var5) {
                                    f = var6;
                                    h = new ConcurrentHashMap();
                                    P = b<"i">(3482, var11 ^ 7214707192497322091L);
                                    S = b<"i">(32395, var11 ^ 436250511784299385L);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var31] = var44;
                                 if (var2 < var5) {
                                    continue label34;
                                 }

                                 var4 = "³~óbØí×%\u008aÑ{\u009fC \u00196";
                                 var5 = "³~óbØí×%\u008aÑ{\u009fC \u00196".length();
                                 var2 = 0;
                           }

                           byte var33 = var2;
                           var2 += 8;
                           var7 = var4.substring(var33, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var31 = var3++;
                           var37 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var42 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var26[var10001] = var44;
                  if (var15 < var18) {
                     continue label50;
                  }

                  var17 = "G¡hdbÈéS\u001fé«i¶ê\u0000k";
                  var18 = "G¡hdbÈéS\u001fé«i¶ê\u0000k".length();
                  var15 = 0;
            }

            byte var30 = var15;
            var15 += 8;
            var20 = var17.substring(var30, var15).getBytes("ISO-8859-1");
            var26 = var19;
            var10001 = var16++;
            var34 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var39 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13161;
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/TY", var15);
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
         throw new RuntimeException("a/TY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27466;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = h.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/TY", var15);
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
      var10000 = h.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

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
         throw new RuntimeException("a/TY" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 30;
         case 1 -> 60;
         case 2 -> 7;
         case 3 -> 37;
         case 4 -> 6;
         case 5 -> 28;
         case 6 -> 8;
         case 7 -> 29;
         case 8 -> 40;
         case 9 -> 39;
         case 10 -> 21;
         case 11 -> 32;
         case 12 -> 0;
         case 13 -> 10;
         case 14 -> 59;
         case 15 -> 50;
         case 16 -> 63;
         case 17 -> 9;
         case 18 -> 31;
         case 19 -> 23;
         case 20 -> 54;
         case 21 -> 55;
         case 22 -> 13;
         case 23 -> 45;
         case 24 -> 27;
         case 25 -> 52;
         case 26 -> 12;
         case 27 -> 26;
         case 28 -> 16;
         case 29 -> 34;
         case 30 -> 18;
         case 31 -> 56;
         case 32 -> 46;
         case 33 -> 19;
         case 34 -> 20;
         case 35 -> 3;
         case 36 -> 51;
         case 37 -> 36;
         case 38 -> 43;
         case 39 -> 53;
         case 40 -> 35;
         case 41 -> 61;
         case 42 -> 41;
         case 43 -> 48;
         case 44 -> 49;
         case 45 -> 1;
         case 46 -> 33;
         case 47 -> 47;
         case 48 -> 14;
         case 49 -> 11;
         case 50 -> 58;
         case 51 -> 62;
         case 52 -> 44;
         case 53 -> 38;
         case 54 -> 25;
         case 55 -> 57;
         case 56 -> 15;
         case 57 -> 17;
         case 58 -> 22;
         case 59 -> 4;
         case 60 -> 2;
         case 61 -> 24;
         case 62 -> 42;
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

      n[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      l[0] = "O<\u0000\f";
      l[1] = "\u0000M\u001c\u001dva\u000bB\rR\u0011a\u0006I\r\u001d4L\u0018K\u001f\u0011=c\u001ei\u0012\u001f=}\u001eE\u0005\u0012";
      l[2] = "{\u007f\u00177";
      l[3] = boolean.class;
      n[3] = "java/lang/Boolean";
      l[4] = void.class;
      n[4] = "java/lang/Void";
      l[5] = "\\YIi";
      l[6] = "\u001fmI\u0011_SjMB\u001eN\u001c\u000bCI\u0015JF\u007f";
      l[7] = double.class;
      n[7] = "java/lang/Double";
      l[8] = "4~`esDA^kjb\u000b P`afQT";
      l[9] = int.class;
      n[9] = "java/lang/Integer";
      l[10] = "p8hF94\u0005\u0018cI({d\u0016hB,!\u0010";
      l[11] = "\u001b\u0006<\u0019\u0015bn&7\u0016\u0004-\u000f(<\u001d\u0000w{";
      l[12] = "5FH2";
      l[13] = "\u0016,_\u000b\u0000|\u001d#NDar\u0016(J\u001e";
      l[14] = "\u0002\f&9\u0012MV\u0012(\u0001\u001cu\u000bMvlIK[\u0016djuL\u000b\u0014{=K\u001cP\u0006}\u0001";
      l[15] = "!}ks\t:+j+2r\u001d\u001a7e.Je%1m0IT";
      l[16] = "j8\u0011j\u001fUj$B4xUSx\u001c6@\tl~\u0014(C8i?B1\nAo:G.x";
      l[17] = "\f#\u000e/8N\f?]q_{5c\u0003sg\u0012\ne\u000bmd#";
      l[18] = "\u0004\u0012\bo|1P\f\u0006Wb\t\u000b\u0015D,*bL\bR(\u001b5EZU+`yZ\rQW";
      l[19] = "l;*}_\u0013l'y#8'U{'!\u0000Oj}/?\u0003~";
      l[20] = "\u0007MF!K|SSH\u0019ND\bJ\nb\u001d/OW\u001cf,~\u0006SN(\u0013x\u000eMM\u0019";
      l[21] = "\u0018/{\b\u0019SL1u0\u0005k\u0017(7KO\u0000P5!O~UK)&\u000f\u001d\u001bS1*0";
      l[22] = "L\u0016,\u001eD\u0011\u0018\b\"&a)C\u0011`]\u0012B\u0004\fvY#\u0017\u001f\u0010q\u0019@Y\u0007\b}&";
      l[23] = "WNU\"c@]Y\u0015c\u0018Vl\u0004[\u007f \u001fS\u0002Sa#.VC\u0005xjWPF\u0000g\u0018";
      l[24] = "<_#m+dhA-U%\\6Z|4>%0_y+L";
      l[25] = "\f{\u000bS\u0007lVr\u0006\u0003>a<$\u001a\u000eSzGh\u0005YW\u0006\u0000i[SB}Lv\fW>";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4], false, TY.class.getClassLoader());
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
            var12 = b(963955889611818L, 0L);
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
            var23 = b(963955889611818L, 0L);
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
            var23 = b(963955889611818L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 't' && var8 != 'K' && var8 != 'F' && var8 != 197) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == '$') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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
         throw new RuntimeException("a/TY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
