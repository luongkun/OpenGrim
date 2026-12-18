package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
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

public class gP {
   private static final float i = 0.33333334F;
   private static final int x;
   private static final int T;
   private static final int z;
   private static final int A;
   private static final int E;
   private static final int d;
   private @Nullable kp U;
   private @Nullable a1 h;
   private long n;
   private long V;
   private float N;
   private int[] H;
   private L4[] Z;
   private k_[] F;
   private float[] P;
   private float[] S;
   private int[] D;
   private int[] g;
   private int[] J;
   private int t;
   private int[] Q;
   private float[] L;
   private int K;
   private int[] B;
   private int[] k;
   private float[] I;
   private float[] a;
   private int[] p;
   private int W;
   private int q;
   private float X;
   private float M;
   private float G;
   private float O;
   private boolean w;
   private float C;
   private float v;
   private int j;
   private @Nullable L4 c;
   private int s;
   private int y;
   private int u;
   private boolean e;
   private @Nullable L4 m;
   private long Y;
   private double f;
   private static final long l = odd.rS(MethodHandles.lookup().lookupClass());
   private static final String[] o;
   private static final ConcurrentMap r;
   private static final Map R = new HashMap(13);
   private static final long[] ab;
   private static final ConcurrentMap bb;
   private static final Map cb;
   private static final Object[] db = new Object[102];
   private static final String[] eb = new String[102];

   public gP() {
      long var1 = l ^ 5262239665304L;
      super();
      this.N = Float.NaN;
      this.H = new int[b<"i">(25466, 9034630995766052172L ^ var1)];
      this.Z = new L4[b<"i">(25466, 9034630995766052172L ^ var1)];
      this.F = new k_[b<"i">(25466, 9034630995766052172L ^ var1)];
      this.P = new float[b<"i">(25466, 9034630995766052172L ^ var1)];
      this.S = new float[b<"i">(25466, 9034630995766052172L ^ var1)];
      this.D = new int[b<"i">(25466, 9034630995766052172L ^ var1)];
      this.g = new int[b<"i">(25466, 9034630995766052172L ^ var1)];
      this.J = new int[b<"i">(25466, 9034630995766052172L ^ var1)];
      this.Q = new int[b<"i">(25466, 9034630995766052172L ^ var1)];
      this.L = new float[b<"i">(25466, 9034630995766052172L ^ var1)];
      this.B = new int[4];
      this.k = new int[4];
      this.I = new float[4];
      this.a = new float[4];
      this.p = new int[4];
   }

   public boolean b(kp param1, a1 param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/gP.l J
      // 003: ldc2_w 79402862431163
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 53266148382934
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w 8147570610278698019
      // 016: lload 4
      // 018: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 1
      // 01e: aconst_null
      // 01f: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 022: pop
      // 023: astore 8
      // 025: aload 2
      // 026: aload 8
      // 028: ifnull 05b
      // 02b: aconst_null
      // 02c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 02f: pop
      // 030: fload 3
      // 031: fconst_0
      // 032: fcmpl
      // 033: ifge 05a
      // 036: goto 044
      // 039: ldc2_w 8148531704780797405
      // 03c: lload 4
      // 03e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: new java/lang/IllegalArgumentException
      // 047: dup
      // 048: fload 3
      // 049: pop
      // 04a: aconst_null
      // 04b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 04e: athrow
      // 04f: ldc2_w 8148531704780797405
      // 052: lload 4
      // 054: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 2
      // 05b: ldc2_w 8147724107463348773
      // 05e: lload 4
      // 060: invokedynamic þ (Ljava/lang/Object;JJ)J bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: lstore 9
      // 067: aload 8
      // 069: ifnull 1c1
      // 06c: aload 1
      // 06d: aload 0
      // 06e: getfield a/gP.U La/kp;
      // 071: if_acmpne 14d
      // 074: goto 082
      // 077: ldc2_w 8148531704780797405
      // 07a: lload 4
      // 07c: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 2
      // 083: aload 0
      // 084: getfield a/gP.h La/a1;
      // 087: ldc2_w 8146646463088944687
      // 08a: lload 4
      // 08c: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: aload 8
      // 093: ifnull 1c2
      // 096: goto 0a4
      // 099: ldc2_w 8148531704780797405
      // 09c: lload 4
      // 09e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: ifeq 14d
      // 0a7: goto 0b5
      // 0aa: ldc2_w 8148531704780797405
      // 0ad: lload 4
      // 0af: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aload 1
      // 0b6: ldc2_w 8148629729107172768
      // 0b9: lload 4
      // 0bb: invokedynamic þ (Ljava/lang/Object;JJ)J bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: aload 0
      // 0c1: getfield a/gP.n J
      // 0c4: lcmp
      // 0c5: aload 8
      // 0c7: ifnull 1c2
      // 0ca: goto 0d8
      // 0cd: ldc2_w 8148531704780797405
      // 0d0: lload 4
      // 0d2: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: ifne 14d
      // 0db: goto 0e9
      // 0de: ldc2_w 8148531704780797405
      // 0e1: lload 4
      // 0e3: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: lload 9
      // 0eb: aload 0
      // 0ec: getfield a/gP.V J
      // 0ef: lcmp
      // 0f0: aload 8
      // 0f2: ifnull 1c2
      // 0f5: goto 103
      // 0f8: ldc2_w 8148531704780797405
      // 0fb: lload 4
      // 0fd: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: ifne 14d
      // 106: goto 114
      // 109: ldc2_w 8148531704780797405
      // 10c: lload 4
      // 10e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: fload 3
      // 115: aload 0
      // 116: getfield a/gP.N F
      // 119: invokestatic java/lang/Float.compare (FF)I
      // 11c: aload 8
      // 11e: ifnull 1c2
      // 121: goto 12f
      // 124: ldc2_w 8148531704780797405
      // 127: lload 4
      // 129: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: ifne 14d
      // 132: goto 140
      // 135: ldc2_w 8148531704780797405
      // 138: lload 4
      // 13a: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: bipush 0
      // 141: ireturn
      // 142: ldc2_w 8148531704780797405
      // 145: lload 4
      // 147: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 0
      // 14e: aload 1
      // 14f: putfield a/gP.U La/kp;
      // 152: aload 0
      // 153: aload 2
      // 154: putfield a/gP.h La/a1;
      // 157: aload 0
      // 158: aload 1
      // 159: ldc2_w 8148629729107172768
      // 15c: lload 4
      // 15e: invokedynamic þ (Ljava/lang/Object;JJ)J bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: putfield a/gP.n J
      // 166: aload 0
      // 167: lload 9
      // 169: putfield a/gP.V J
      // 16c: aload 0
      // 16d: fload 3
      // 16e: putfield a/gP.N F
      // 171: aload 0
      // 172: aload 1
      // 173: bipush 0
      // 174: anewarray 4
      // 177: ldc2_w 8149173191617729644
      // 17a: lload 4
      // 17c: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)[I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aload 1
      // 182: ldc2_w 8146779966329699090
      // 185: lload 4
      // 187: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: aload 2
      // 18d: fload 3
      // 18e: lload 6
      // 190: bipush 5
      // 191: anewarray 4
      // 194: dup_x2
      // 195: dup_x2
      // 196: pop
      // 197: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19a: bipush 4
      // 19b: swap
      // 19c: aastore
      // 19d: dup_x1
      // 19e: swap
      // 19f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a2: bipush 3
      // 1a3: swap
      // 1a4: aastore
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: bipush 2
      // 1a8: swap
      // 1a9: aastore
      // 1aa: dup_x1
      // 1ab: swap
      // 1ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1af: bipush 1
      // 1b0: swap
      // 1b1: aastore
      // 1b2: dup_x1
      // 1b3: swap
      // 1b4: bipush 0
      // 1b5: swap
      // 1b6: aastore
      // 1b7: ldc2_w 8149232553129656479
      // 1ba: lload 4
      // 1bc: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: bipush 1
      // 1c2: ldc2_w 8148373721465706233
      // 1c5: lload 4
      // 1c7: invokedynamic b (JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: ifne 1eb
      // 1cf: bipush 3
      // 1d0: anewarray 226
      // 1d3: ldc2_w 8146980991123684157
      // 1d6: lload 4
      // 1d8: invokedynamic b (Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: goto 1eb
      // 1e0: ldc2_w 8148531704780797405
      // 1e3: lload 4
      // 1e5: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: athrow
      // 1eb: ireturn
      // try (18 -> 28): 29 java/lang/IllegalArgumentException
      // try (21 -> 40): 40 java/lang/IllegalArgumentException
      // try (49 -> 55): 56 java/lang/IllegalArgumentException
      // try (51 -> 68): 69 java/lang/IllegalArgumentException
      // try (60 -> 74): 75 java/lang/IllegalArgumentException
      // try (73 -> 88): 89 java/lang/IllegalArgumentException
      // try (79 -> 94): 95 java/lang/IllegalArgumentException
      // try (93 -> 105): 106 java/lang/IllegalArgumentException
      // try (99 -> 111): 112 java/lang/IllegalArgumentException
      // try (110 -> 122): 123 java/lang/IllegalArgumentException
      // try (116 -> 128): 129 java/lang/IllegalArgumentException
      // try (127 -> 135): 135 java/lang/IllegalArgumentException
      // try (206 -> 215): 216 java/lang/IllegalArgumentException
   }

   public float M() {
      return this.X;
   }

   public float o() {
      return this.M;
   }

   public float i() {
      return this.W * this.G;
   }

   public float B() {
      return this.O;
   }

   public boolean K() {
      return this.w;
   }

   public int I() {
      return this.W;
   }

   public int C(int var1) {
      return this.B[Objects.checkIndex(var1, this.W)];
   }

   public int L(int var1) {
      return this.k[Objects.checkIndex(var1, this.W)];
   }

   public float u(int var1) {
      return this.I[Objects.checkIndex(var1, this.W)];
   }

   public float F(int var1) {
      return this.a[Objects.checkIndex(var1, this.W)];
   }

   public float K(int var1) {
      return Objects.checkIndex(var1, this.W) * this.G + this.O;
   }

   public int z() {
      return this.t;
   }

   public int P(int var1) {
      return this.H[Objects.checkIndex(var1, this.t)];
   }

   public L4 B(int var1) {
      return this.Z[Objects.checkIndex(var1, this.t)];
   }

   public k_ i(int var1) {
      return this.F[Objects.checkIndex(var1, this.t)];
   }

   public float H(int var1) {
      return this.P[Objects.checkIndex(var1, this.t)];
   }

   public int b(int var1) {
      return this.D[Objects.checkIndex(var1, this.t)];
   }

   public int c(int var1) {
      return this.g[Objects.checkIndex(var1, this.t)];
   }

   public int y(int var1) {
      return this.J[Objects.checkIndex(var1, this.t)];
   }

   public int R(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gP.l J
      // 03: ldc2_w 70176858412720
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3178006046401384744
      // 0b: lload 2
      // 0c: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: iload 1
      // 12: aload 0
      // 13: getfield a/gP.q I
      // 16: bipush 1
      // 17: iadd
      // 18: invokestatic java/util/Objects.checkIndex (II)I
      // 1b: pop
      // 1c: aload 0
      // 1d: getfield a/gP.B [I
      // 20: bipush 0
      // 21: aload 0
      // 22: getfield a/gP.W I
      // 25: iload 1
      // 26: invokestatic java/util/Arrays.binarySearch ([IIII)I
      // 29: istore 5
      // 2b: astore 4
      // 2d: iload 5
      // 2f: aload 4
      // 31: ifnull 56
      // 34: iflt 53
      // 37: goto 44
      // 3a: ldc2_w 3178997686701975766
      // 3d: lload 2
      // 3e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: iload 5
      // 46: goto 58
      // 49: ldc2_w 3178997686701975766
      // 4c: lload 2
      // 4d: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: iload 5
      // 55: ineg
      // 56: bipush 2
      // 57: isub
      // 58: bipush 0
      // 59: invokestatic java/lang/Math.max (II)I
      // 5c: ireturn
      // try (23 -> 27): 28 java/lang/IllegalArgumentException
      // try (26 -> 34): 34 java/lang/IllegalArgumentException
   }

   public float a(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/gP.l J
      // 003: ldc2_w 2575634986769
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 134018200397949
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 16
      // 018: lshl
      // 019: bipush 32
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 5
      // 01f: dup2
      // 020: bipush 48
      // 022: lshl
      // 023: bipush 48
      // 025: lushr
      // 026: l2i
      // 027: istore 6
      // 029: pop2
      // 02a: pop2
      // 02b: ldc2_w 5601270868852682889
      // 02e: lload 2
      // 02f: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: aload 0
      // 035: iload 1
      // 036: ldc2_w 5601408947452560495
      // 039: lload 2
      // 03a: invokedynamic þ (Ljava/lang/Object;IJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: istore 8
      // 041: astore 7
      // 043: aload 0
      // 044: getfield a/gP.W I
      // 047: aload 7
      // 049: ifnull 069
      // 04c: ifne 068
      // 04f: goto 05c
      // 052: ldc2_w 5602244880464185719
      // 055: lload 2
      // 056: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: fconst_0
      // 05d: freturn
      // 05e: ldc2_w 5602244880464185719
      // 061: lload 2
      // 062: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: iload 1
      // 069: aload 7
      // 06b: ifnull 09e
      // 06e: aload 0
      // 06f: getfield a/gP.k [I
      // 072: iload 8
      // 074: iaload
      // 075: if_icmplt 097
      // 078: goto 085
      // 07b: ldc2_w 5602244880464185719
      // 07e: lload 2
      // 07f: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 0
      // 086: getfield a/gP.a [F
      // 089: iload 8
      // 08b: faload
      // 08c: freturn
      // 08d: ldc2_w 5602244880464185719
      // 090: lload 2
      // 091: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 0
      // 098: getfield a/gP.p [I
      // 09b: iload 8
      // 09d: iaload
      // 09e: istore 9
      // 0a0: aload 0
      // 0a1: getfield a/gP.Q [I
      // 0a4: iload 9
      // 0a6: aload 0
      // 0a7: iload 8
      // 0a9: iload 4
      // 0ab: i2s
      // 0ac: iload 5
      // 0ae: iload 6
      // 0b0: bipush 4
      // 0b1: anewarray 4
      // 0b4: dup_x1
      // 0b5: swap
      // 0b6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b9: bipush 3
      // 0ba: swap
      // 0bb: aastore
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c1: bipush 2
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c9: bipush 1
      // 0ca: swap
      // 0cb: aastore
      // 0cc: dup_x1
      // 0cd: swap
      // 0ce: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d1: bipush 0
      // 0d2: swap
      // 0d3: aastore
      // 0d4: ldc2_w 5601498482208518335
      // 0d7: lload 2
      // 0d8: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: iload 1
      // 0de: invokestatic java/util/Arrays.binarySearch ([IIII)I
      // 0e1: istore 10
      // 0e3: iload 10
      // 0e5: aload 7
      // 0e7: ifnull 10c
      // 0ea: iflt 109
      // 0ed: goto 0fa
      // 0f0: ldc2_w 5602244880464185719
      // 0f3: lload 2
      // 0f4: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: iload 10
      // 0fc: goto 10e
      // 0ff: ldc2_w 5602244880464185719
      // 102: lload 2
      // 103: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: iload 10
      // 10b: ineg
      // 10c: bipush 2
      // 10d: isub
      // 10e: istore 11
      // 110: getstatic a/gP.b Z
      // 113: aload 7
      // 115: ifnull 12a
      // 118: ifne 166
      // 11b: goto 128
      // 11e: ldc2_w 5602244880464185719
      // 121: lload 2
      // 122: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: iload 11
      // 12a: iload 9
      // 12c: if_icmpge 166
      // 12f: new java/lang/AssertionError
      // 132: dup
      // 133: iload 1
      // 134: iload 8
      // 136: sipush 20194
      // 139: ldc2_w 694153929480586273
      // 13c: lload 2
      // 13d: lxor
      // 13e: invokedynamic c (IJ)Ljava/lang/String; bsm=a/gP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: dup_x2
      // 144: pop
      // 145: sipush 7957
      // 148: ldc2_w 6904732839658886615
      // 14b: lload 2
      // 14c: lxor
      // 14d: invokedynamic c (IJ)Ljava/lang/String; bsm=a/gP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: swap
      // 153: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 158: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 15b: athrow
      // 15c: ldc2_w 5602244880464185719
      // 15f: lload 2
      // 160: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: athrow
      // 166: aload 0
      // 167: getfield a/gP.L [F
      // 16a: iload 11
      // 16c: faload
      // 16d: freturn
      // try (39 -> 44): 45 java/lang/IllegalArgumentException
      // try (43 -> 51): 51 java/lang/IllegalArgumentException
      // try (56 -> 63): 64 java/lang/IllegalArgumentException
      // try (58 -> 73): 73 java/lang/IllegalArgumentException
      // try (123 -> 127): 128 java/lang/IllegalArgumentException
      // try (126 -> 134): 134 java/lang/IllegalArgumentException
      // try (143 -> 147): 148 java/lang/IllegalArgumentException
      // try (153 -> 175): 175 java/lang/IllegalArgumentException
   }

   public int P(float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/gP.l J
      // 003: ldc2_w 89092540875829
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 46949859646297
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 5
      // 015: dup2
      // 016: bipush 16
      // 018: lshl
      // 019: bipush 32
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 6
      // 01f: dup2
      // 020: bipush 48
      // 022: lshl
      // 023: bipush 48
      // 025: lushr
      // 026: l2i
      // 027: istore 7
      // 029: pop2
      // 02a: pop2
      // 02b: ldc2_w -99108339694468179
      // 02e: lload 3
      // 02f: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 8
      // 036: aload 0
      // 037: getfield a/gP.W I
      // 03a: aload 8
      // 03c: ifnull 070
      // 03f: ifne 05b
      // 042: goto 04f
      // 045: ldc2_w -100346543330084269
      // 048: lload 3
      // 049: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: bipush 0
      // 050: ireturn
      // 051: ldc2_w -100346543330084269
      // 054: lload 3
      // 055: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: fload 2
      // 05c: aload 0
      // 05d: getfield a/gP.G F
      // 060: fdiv
      // 061: f2d
      // 062: invokestatic java/lang/Math.floor (D)D
      // 065: d2l
      // 066: bipush 0
      // 067: aload 0
      // 068: getfield a/gP.W I
      // 06b: bipush 1
      // 06c: isub
      // 06d: invokestatic java/lang/Math.clamp (JII)I
      // 070: istore 9
      // 072: aload 0
      // 073: getfield a/gP.p [I
      // 076: iload 9
      // 078: iaload
      // 079: istore 10
      // 07b: aload 0
      // 07c: iload 9
      // 07e: iload 5
      // 080: i2s
      // 081: iload 6
      // 083: iload 7
      // 085: bipush 4
      // 086: anewarray 4
      // 089: dup_x1
      // 08a: swap
      // 08b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08e: bipush 3
      // 08f: swap
      // 090: aastore
      // 091: dup_x1
      // 092: swap
      // 093: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 096: bipush 2
      // 097: swap
      // 098: aastore
      // 099: dup_x1
      // 09a: swap
      // 09b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09e: bipush 1
      // 09f: swap
      // 0a0: aastore
      // 0a1: dup_x1
      // 0a2: swap
      // 0a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a6: bipush 0
      // 0a7: swap
      // 0a8: aastore
      // 0a9: ldc2_w -101095275767856229
      // 0ac: lload 3
      // 0ad: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: istore 11
      // 0b4: iload 9
      // 0b6: bipush 1
      // 0b7: iadd
      // 0b8: aload 0
      // 0b9: getfield a/gP.W I
      // 0bc: swap
      // 0bd: dup_x1
      // 0be: istore 17
      // 0c0: aload 8
      // 0c2: ifnull 108
      // 0c5: if_icmpeq 0ec
      // 0c8: goto 0d5
      // 0cb: ldc2_w -100346543330084269
      // 0ce: lload 3
      // 0cf: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: iload 17
      // 0d7: sipush 6023
      // 0da: ldc2_w 4861138949261048101
      // 0dd: lload 3
      // 0de: lxor
      // 0df: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ixor
      // 0e5: istore 18
      // 0e7: aload 8
      // 0e9: ifnonnull 292
      // 0ec: iload 17
      // 0ee: sipush 24336
      // 0f1: ldc2_w 5372798927439393209
      // 0f4: lload 3
      // 0f5: lxor
      // 0f6: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: goto 108
      // 0fe: ldc2_w -100346543330084269
      // 101: lload 3
      // 102: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: ixor
      // 109: istore 18
      // 10b: aload 8
      // 10d: ifnonnull 292
      // 110: aload 0
      // 111: getfield a/gP.k [I
      // 114: iload 9
      // 116: iaload
      // 117: aload 8
      // 119: ifnull 16d
      // 11c: goto 129
      // 11f: ldc2_w -100346543330084269
      // 122: lload 3
      // 123: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 0
      // 12a: getfield a/gP.B [I
      // 12d: iload 9
      // 12f: bipush 1
      // 130: iadd
      // 131: iaload
      // 132: swap
      // 133: dup_x1
      // 134: istore 17
      // 136: if_icmplt 150
      // 139: iload 17
      // 13b: sipush 21240
      // 13e: ldc2_w 7082279558910770241
      // 141: lload 3
      // 142: lxor
      // 143: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: ixor
      // 149: istore 18
      // 14b: aload 8
      // 14d: ifnonnull 292
      // 150: iload 17
      // 152: sipush 12728
      // 155: ldc2_w 8173559823410437904
      // 158: lload 3
      // 159: lxor
      // 15a: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: ixor
      // 160: goto 16d
      // 163: ldc2_w -100346543330084269
      // 166: lload 3
      // 167: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: istore 18
      // 16f: aload 8
      // 171: ifnonnull 292
      // 174: iload 11
      // 176: iload 10
      // 178: aload 8
      // 17a: ifnull 1c4
      // 17d: goto 18a
      // 180: ldc2_w -100346543330084269
      // 183: lload 3
      // 184: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: swap
      // 18b: dup_x1
      // 18c: istore 17
      // 18e: if_icmpne 1a8
      // 191: iload 17
      // 193: sipush 10347
      // 196: ldc2_w 977672910605518558
      // 199: lload 3
      // 19a: lxor
      // 19b: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: ixor
      // 1a1: istore 18
      // 1a3: aload 8
      // 1a5: ifnonnull 292
      // 1a8: iload 17
      // 1aa: sipush 2152
      // 1ad: ldc2_w 1012610797344401116
      // 1b0: lload 3
      // 1b1: lxor
      // 1b2: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: goto 1c4
      // 1ba: ldc2_w -100346543330084269
      // 1bd: lload 3
      // 1be: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: ixor
      // 1c5: istore 18
      // 1c7: aload 8
      // 1c9: ifnonnull 292
      // 1cc: bipush 1
      // 1cd: goto 1d1
      // 1d0: bipush 0
      // 1d1: istore 12
      // 1d3: iload 12
      // 1d5: aload 8
      // 1d7: ifnull 1fe
      // 1da: ifeq 201
      // 1dd: goto 1ea
      // 1e0: ldc2_w -100346543330084269
      // 1e3: lload 3
      // 1e4: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: athrow
      // 1ea: aload 0
      // 1eb: getfield a/gP.k [I
      // 1ee: iload 9
      // 1f0: iaload
      // 1f1: goto 1fe
      // 1f4: ldc2_w -100346543330084269
      // 1f7: lload 3
      // 1f8: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: athrow
      // 1fe: goto 20a
      // 201: aload 0
      // 202: getfield a/gP.Q [I
      // 205: iload 11
      // 207: bipush 1
      // 208: isub
      // 209: iaload
      // 20a: istore 13
      // 20c: fload 1
      // 20d: iload 12
      // 20f: ifeq 226
      // 212: aload 0
      // 213: getfield a/gP.a [F
      // 216: iload 9
      // 218: faload
      // 219: goto 22f
      // 21c: ldc2_w -100346543330084269
      // 21f: lload 3
      // 220: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: athrow
      // 226: aload 0
      // 227: getfield a/gP.L [F
      // 22a: iload 11
      // 22c: bipush 1
      // 22d: isub
      // 22e: faload
      // 22f: fsub
      // 230: invokestatic java/lang/Math.abs (F)F
      // 233: fstore 14
      // 235: iload 10
      // 237: istore 15
      // 239: iload 15
      // 23b: iload 11
      // 23d: if_icmpge 28f
      // 240: fload 1
      // 241: aload 0
      // 242: getfield a/gP.L [F
      // 245: iload 15
      // 247: faload
      // 248: fsub
      // 249: invokestatic java/lang/Math.abs (F)F
      // 24c: fstore 16
      // 24e: aload 8
      // 250: ifnull 28a
      // 253: fload 16
      // 255: fload 14
      // 257: fcmpg
      // 258: aload 8
      // 25a: ifnull 291
      // 25d: goto 26a
      // 260: ldc2_w -100346543330084269
      // 263: lload 3
      // 264: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: athrow
      // 26a: ifge 287
      // 26d: goto 27a
      // 270: ldc2_w -100346543330084269
      // 273: lload 3
      // 274: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: athrow
      // 27a: fload 16
      // 27c: fstore 14
      // 27e: aload 0
      // 27f: getfield a/gP.Q [I
      // 282: iload 15
      // 284: iaload
      // 285: istore 13
      // 287: iinc 15 1
      // 28a: aload 8
      // 28c: ifnonnull 239
      // 28f: iload 13
      // 291: ireturn
      // 292: iload 18
      // 294: iload 17
      // 296: ixor
      // 297: sipush 2152
      // 29a: ldc2_w 1012610797344401116
      // 29d: lload 3
      // 29e: lxor
      // 29f: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: ixor
      // 2a5: tableswitch 39 0 5 -213 -217 -217 -217 -405 -305
      // 2cc: aconst_null
      // 2cd: athrow
      // try (33 -> 38): 39 java/lang/IllegalArgumentException
      // try (37 -> 45): 45 java/lang/IllegalArgumentException
      // try (112 -> 115): 116 java/lang/IllegalArgumentException
      // try (128 -> 136): 137 java/lang/IllegalArgumentException
      // try (143 -> 151): 152 java/lang/IllegalArgumentException
      // try (174 -> 183): 184 java/lang/IllegalArgumentException
      // try (189 -> 195): 196 java/lang/IllegalArgumentException
      // try (212 -> 220): 221 java/lang/IllegalArgumentException
      // try (233 -> 237): 238 java/lang/IllegalArgumentException
      // try (236 -> 246): 247 java/lang/IllegalArgumentException
      // try (259 -> 267): 267 java/lang/IllegalArgumentException
      // try (293 -> 300): 301 java/lang/IllegalArgumentException
      // try (295 -> 306): 307 java/lang/IllegalArgumentException
   }

   private void U(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/a1
      // 007: astore 6
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast [I
      // 00f: astore 5
      // 011: dup
      // 012: bipush 4
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 2
      // 01b: dup
      // 01c: bipush 1
      // 01d: aaload
      // 01e: checkcast java/lang/Integer
      // 021: invokevirtual java/lang/Integer.intValue ()I
      // 024: istore 4
      // 026: dup
      // 027: bipush 3
      // 028: aaload
      // 029: checkcast java/lang/Float
      // 02c: invokevirtual java/lang/Float.floatValue ()F
      // 02f: fstore 7
      // 031: pop
      // 032: getstatic a/gP.l J
      // 035: lload 2
      // 036: lxor
      // 037: lstore 2
      // 038: lload 2
      // 039: dup2
      // 03a: ldc2_w 115366983772626
      // 03d: lxor
      // 03e: dup2
      // 03f: bipush 32
      // 041: lushr
      // 042: l2i
      // 043: istore 8
      // 045: dup2
      // 046: bipush 32
      // 048: lshl
      // 049: bipush 40
      // 04b: lushr
      // 04c: l2i
      // 04d: istore 9
      // 04f: dup2
      // 050: bipush 56
      // 052: lshl
      // 053: bipush 56
      // 055: lushr
      // 056: l2i
      // 057: istore 10
      // 059: pop2
      // 05a: dup2
      // 05b: ldc2_w 5892789269788
      // 05e: lxor
      // 05f: lstore 11
      // 061: dup2
      // 062: ldc2_w 88788746896797
      // 065: lxor
      // 066: lstore 13
      // 068: dup2
      // 069: ldc2_w 81624877898269
      // 06c: lxor
      // 06d: lstore 15
      // 06f: dup2
      // 070: ldc2_w 123298969130040
      // 073: lxor
      // 074: lstore 17
      // 076: dup2
      // 077: ldc2_w 132152641144901
      // 07a: lxor
      // 07b: lstore 19
      // 07d: dup2
      // 07e: ldc2_w 96692539094263
      // 081: lxor
      // 082: lstore 21
      // 084: dup2
      // 085: ldc2_w 110475787110128
      // 088: lxor
      // 089: lstore 23
      // 08b: dup2
      // 08c: ldc2_w 52531417973393
      // 08f: lxor
      // 090: lstore 25
      // 092: pop2
      // 093: aload 6
      // 095: ldc2_w -7818520288991540035
      // 098: lload 2
      // 099: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: astore 29
      // 0a0: aload 6
      // 0a2: ldc2_w -7818318542899579574
      // 0a5: lload 2
      // 0a6: invokedynamic þ (Ljava/lang/Object;JJ)F bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: fstore 30
      // 0ad: ldc2_w -7819135048941179314
      // 0b0: lload 2
      // 0b1: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 0
      // 0b7: fload 30
      // 0b9: putfield a/gP.X F
      // 0bc: aload 29
      // 0be: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 0c3: checkcast a/eS
      // 0c6: ldc2_w -7827169659217348885
      // 0c9: lload 2
      // 0ca: invokedynamic þ (Ljava/lang/Object;JJ)La/aO; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w -7821619698385157664
      // 0d2: lload 2
      // 0d3: invokedynamic þ (Ljava/lang/Object;JJ)La/L4; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: astore 31
      // 0da: astore 28
      // 0dc: aload 0
      // 0dd: aload 31
      // 0df: ldc2_w -7820456322516129521
      // 0e2: lload 2
      // 0e3: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: fload 30
      // 0ea: f2d
      // 0eb: dmul
      // 0ec: d2f
      // 0ed: putfield a/gP.G F
      // 0f0: aload 0
      // 0f1: aload 0
      // 0f2: getfield a/gP.G F
      // 0f5: aload 31
      // 0f7: ldc2_w -7820013895914988098
      // 0fa: lload 2
      // 0fb: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: fload 30
      // 102: f2d
      // 103: dmul
      // 104: d2f
      // 105: fadd
      // 106: ldc_w 0.5
      // 109: fmul
      // 10a: putfield a/gP.O F
      // 10d: aload 0
      // 10e: sipush 11540
      // 111: ldc2_w 3906952063482359396
      // 114: lload 2
      // 115: lxor
      // 116: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: putfield a/gP.t I
      // 11e: aload 0
      // 11f: sipush 11540
      // 122: ldc2_w 3906952063482359396
      // 125: lload 2
      // 126: lxor
      // 127: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: putfield a/gP.K I
      // 12f: aload 0
      // 130: sipush 11540
      // 133: ldc2_w 3906952063482359396
      // 136: lload 2
      // 137: lxor
      // 138: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: putfield a/gP.W I
      // 140: aload 0
      // 141: iload 4
      // 143: putfield a/gP.q I
      // 146: aload 0
      // 147: fconst_0
      // 148: putfield a/gP.M F
      // 14b: aload 0
      // 14c: sipush 11540
      // 14f: ldc2_w 3906952063482359396
      // 152: lload 2
      // 153: lxor
      // 154: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: putfield a/gP.w Z
      // 15c: aload 0
      // 15d: aload 6
      // 15f: ldc2_w -7821178674948193691
      // 162: lload 2
      // 163: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: putfield a/gP.e Z
      // 16b: aload 6
      // 16d: ldc2_w -7826552107451747482
      // 170: lload 2
      // 171: invokedynamic þ (Ljava/lang/Object;JJ)La/fQ; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w -7826935530648789388
      // 179: lload 2
      // 17a: invokedynamic ú (JJ)La/fQ; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: if_acmpne 190
      // 182: bipush 1
      // 183: goto 191
      // 186: ldc2_w -7820430120087627856
      // 189: lload 2
      // 18a: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: bipush 0
      // 191: istore 32
      // 193: iload 32
      // 195: dup
      // 196: istore 50
      // 198: aload 28
      // 19a: ifnull 1e7
      // 19d: ifeq 1ca
      // 1a0: goto 1ad
      // 1a3: ldc2_w -7820430120087627856
      // 1a6: lload 2
      // 1a7: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: iload 50
      // 1af: sipush 16005
      // 1b2: ldc2_w 6679814138318486997
      // 1b5: lload 2
      // 1b6: lconst_0
      // 1b7: lload 2
      // 1b8: lcmp
      // 1b9: ifge 1d3
      // 1bc: lxor
      // 1bd: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ixor
      // 1c3: istore 51
      // 1c5: aload 28
      // 1c7: ifnonnull 976
      // 1ca: iload 50
      // 1cc: sipush 32498
      // 1cf: ldc2_w 3464327947750456721
      // 1d2: lload 2
      // 1d3: lxor
      // 1d4: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ixor
      // 1da: goto 1e7
      // 1dd: ldc2_w -7820430120087627856
      // 1e0: lload 2
      // 1e1: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: athrow
      // 1e7: istore 51
      // 1e9: aload 28
      // 1eb: ifnonnull 976
      // 1ee: fload 7
      // 1f0: ldc_w Infinity
      // 1f3: fcmpg
      // 1f4: dup
      // 1f5: aload 28
      // 1f7: ifnull 251
      // 1fa: lload 2
      // 1fb: lconst_1
      // 1fc: lcmp
      // 1fd: ifle 988
      // 200: goto 20d
      // 203: ldc2_w -7820430120087627856
      // 206: lload 2
      // 207: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: istore 50
      // 20f: lload 2
      // 210: lconst_0
      // 211: lcmp
      // 212: iflt 237
      // 215: ifge 235
      // 218: iload 50
      // 21a: lconst_0
      // 21b: lload 2
      // 21c: lcmp
      // 21d: ifge 989
      // 220: sipush 21724
      // 223: ldc2_w 3198355193885890453
      // 226: lload 2
      // 227: lxor
      // 228: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: ixor
      // 22e: istore 51
      // 230: aload 28
      // 232: ifnonnull 976
      // 235: iload 50
      // 237: sipush 6399
      // 23a: ldc2_w 5386150252984556442
      // 23d: lload 2
      // 23e: lxor
      // 23f: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: goto 251
      // 247: ldc2_w -7820430120087627856
      // 24a: lload 2
      // 24b: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: athrow
      // 251: ixor
      // 252: lconst_0
      // 253: lload 2
      // 254: lcmp
      // 255: ifgt 989
      // 258: istore 51
      // 25a: aload 28
      // 25c: ifnonnull 976
      // 25f: bipush 1
      // 260: goto 26e
      // 263: ldc2_w -7820430120087627856
      // 266: lload 2
      // 267: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: athrow
      // 26d: bipush 0
      // 26e: istore 33
      // 270: bipush 0
      // 271: istore 34
      // 273: bipush -1
      // 274: istore 35
      // 276: bipush 0
      // 277: istore 36
      // 279: bipush 0
      // 27a: istore 37
      // 27c: fconst_0
      // 27d: fstore 38
      // 27f: fconst_0
      // 280: fstore 39
      // 282: bipush -1
      // 283: istore 40
      // 285: aload 0
      // 286: lload 21
      // 288: bipush 0
      // 289: aload 29
      // 28b: bipush 3
      // 28c: anewarray 4
      // 28f: dup_x1
      // 290: swap
      // 291: bipush 2
      // 292: swap
      // 293: aastore
      // 294: dup_x1
      // 295: swap
      // 296: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 299: bipush 1
      // 29a: swap
      // 29b: aastore
      // 29c: dup_x2
      // 29d: dup_x2
      // 29e: pop
      // 29f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a2: bipush 0
      // 2a3: swap
      // 2a4: aastore
      // 2a5: ldc2_w -7818611164049155356
      // 2a8: lload 2
      // 2a9: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: aload 0
      // 2af: lload 13
      // 2b1: bipush 1
      // 2b2: anewarray 4
      // 2b5: dup_x2
      // 2b6: dup_x2
      // 2b7: pop
      // 2b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bb: bipush 0
      // 2bc: swap
      // 2bd: aastore
      // 2be: ldc2_w -7821105213854165684
      // 2c1: lload 2
      // 2c2: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: bipush 0
      // 2c8: istore 41
      // 2ca: iload 41
      // 2cc: iload 4
      // 2ce: if_icmpge 837
      // 2d1: iload 41
      // 2d3: aload 28
      // 2d5: lload 2
      // 2d6: lconst_1
      // 2d7: lcmp
      // 2d8: iflt 2e0
      // 2db: ifnull 83f
      // 2de: aload 28
      // 2e0: ifnull 34a
      // 2e3: goto 2f0
      // 2e6: ldc2_w -7820430120087627856
      // 2e9: lload 2
      // 2ea: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: athrow
      // 2f0: aload 0
      // 2f1: getfield a/gP.y I
      // 2f4: if_icmplt 33b
      // 2f7: goto 304
      // 2fa: ldc2_w -7820430120087627856
      // 2fd: lload 2
      // 2fe: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: athrow
      // 304: aload 0
      // 305: lload 21
      // 307: iload 41
      // 309: aload 29
      // 30b: bipush 3
      // 30c: anewarray 4
      // 30f: dup_x1
      // 310: swap
      // 311: bipush 2
      // 312: swap
      // 313: aastore
      // 314: dup_x1
      // 315: swap
      // 316: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 319: bipush 1
      // 31a: swap
      // 31b: aastore
      // 31c: dup_x2
      // 31d: dup_x2
      // 31e: pop
      // 31f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 322: bipush 0
      // 323: swap
      // 324: aastore
      // 325: ldc2_w -7818611164049155356
      // 328: lload 2
      // 329: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: goto 33b
      // 331: ldc2_w -7820430120087627856
      // 334: lload 2
      // 335: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: athrow
      // 33b: aload 5
      // 33d: iload 41
      // 33f: iload 4
      // 341: ldc2_w -7819510223363661789
      // 344: lload 2
      // 345: invokedynamic b (Ljava/lang/Object;IIJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: istore 42
      // 34c: aload 5
      // 34e: iload 41
      // 350: iload 4
      // 352: ldc2_w -7821535925340740957
      // 355: lload 2
      // 356: invokedynamic b (Ljava/lang/Object;IIJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: istore 43
      // 35d: iload 43
      // 35f: lconst_0
      // 360: lload 2
      // 361: lcmp
      // 362: ifgt 38a
      // 365: aload 28
      // 367: ifnull 42a
      // 36a: lload 17
      // 36c: bipush 2
      // 36d: anewarray 4
      // 370: dup_x2
      // 371: dup_x2
      // 372: pop
      // 373: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 376: bipush 1
      // 377: swap
      // 378: aastore
      // 379: dup_x1
      // 37a: swap
      // 37b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 37e: bipush 0
      // 37f: swap
      // 380: aastore
      // 381: ldc2_w -7818941035119145486
      // 384: lload 2
      // 385: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: ifeq 426
      // 38d: goto 39a
      // 390: ldc2_w -7820430120087627856
      // 393: lload 2
      // 394: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: athrow
      // 39a: iload 32
      // 39c: aload 28
      // 39e: ifnull 42a
      // 3a1: goto 3ae
      // 3a4: ldc2_w -7820430120087627856
      // 3a7: lload 2
      // 3a8: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: athrow
      // 3ae: ifeq 426
      // 3b1: goto 3be
      // 3b4: ldc2_w -7820430120087627856
      // 3b7: lload 2
      // 3b8: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: athrow
      // 3be: aload 0
      // 3bf: lload 2
      // 3c0: lconst_1
      // 3c1: lcmp
      // 3c2: iflt 427
      // 3c5: iload 34
      // 3c7: lload 25
      // 3c9: iload 41
      // 3cb: aload 0
      // 3cc: getfield a/gP.C F
      // 3cf: bipush 4
      // 3d0: anewarray 4
      // 3d3: dup_x1
      // 3d4: swap
      // 3d5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3d8: bipush 3
      // 3d9: swap
      // 3da: aastore
      // 3db: dup_x1
      // 3dc: swap
      // 3dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e0: bipush 2
      // 3e1: swap
      // 3e2: aastore
      // 3e3: dup_x2
      // 3e4: dup_x2
      // 3e5: pop
      // 3e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e9: bipush 1
      // 3ea: swap
      // 3eb: aastore
      // 3ec: dup_x1
      // 3ed: swap
      // 3ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f1: bipush 0
      // 3f2: swap
      // 3f3: aastore
      // 3f4: ldc2_w -7818877359119262506
      // 3f7: lload 2
      // 3f8: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: aload 28
      // 3ff: iload 42
      // 401: istore 34
      // 403: bipush -1
      // 404: istore 40
      // 406: aload 0
      // 407: lload 13
      // 409: bipush 1
      // 40a: anewarray 4
      // 40d: dup_x2
      // 40e: dup_x2
      // 40f: pop
      // 410: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 413: bipush 0
      // 414: swap
      // 415: aastore
      // 416: ldc2_w -7821105213854165684
      // 419: lload 2
      // 41a: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: iload 42
      // 421: istore 41
      // 423: ifnonnull 2ca
      // 426: aload 0
      // 427: getfield a/gP.t I
      // 42a: istore 44
      // 42c: aload 0
      // 42d: getfield a/gP.K I
      // 430: istore 45
      // 432: aload 0
      // 433: getfield a/gP.C F
      // 436: fstore 46
      // 438: iload 43
      // 43a: lload 2
      // 43b: lconst_0
      // 43c: lcmp
      // 43d: iflt 465
      // 440: aload 28
      // 442: ifnull 4e0
      // 445: lload 17
      // 447: bipush 2
      // 448: anewarray 4
      // 44b: dup_x2
      // 44c: dup_x2
      // 44d: pop
      // 44e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 451: bipush 1
      // 452: swap
      // 453: aastore
      // 454: dup_x1
      // 455: swap
      // 456: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 459: bipush 0
      // 45a: swap
      // 45b: aastore
      // 45c: ldc2_w -7818941035119145486
      // 45f: lload 2
      // 460: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 465: lconst_0
      // 466: lload 2
      // 467: lcmp
      // 468: ifge 4d3
      // 46b: ifne 4d2
      // 46e: goto 47b
      // 471: ldc2_w -7820430120087627856
      // 474: lload 2
      // 475: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47a: athrow
      // 47b: iload 43
      // 47d: aload 28
      // 47f: ifnull 4e0
      // 482: goto 48f
      // 485: ldc2_w -7820430120087627856
      // 488: lload 2
      // 489: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48e: athrow
      // 48f: istore 27
      // 491: iload 8
      // 493: ldc2_w 2456148807633021104
      // 496: lload 2
      // 497: lcmp
      // 498: iflt 4d3
      // 49b: iload 9
      // 49d: iload 10
      // 49f: i2b
      // 4a0: iload 27
      // 4a2: bipush 4
      // 4a3: anewarray 4
      // 4a6: dup_x1
      // 4a7: swap
      // 4a8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4ab: bipush 3
      // 4ac: swap
      // 4ad: aastore
      // 4ae: dup_x1
      // 4af: swap
      // 4b0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4b3: bipush 2
      // 4b4: swap
      // 4b5: aastore
      // 4b6: dup_x1
      // 4b7: swap
      // 4b8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4bb: bipush 1
      // 4bc: swap
      // 4bd: aastore
      // 4be: dup_x1
      // 4bf: swap
      // 4c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4c3: bipush 0
      // 4c4: swap
      // 4c5: aastore
      // 4c6: ldc2_w -7819186981311797785
      // 4c9: lload 2
      // 4ca: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cf: ifeq 4e3
      // 4d2: bipush 1
      // 4d3: goto 4e0
      // 4d6: ldc2_w -7820430120087627856
      // 4d9: lload 2
      // 4da: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4df: athrow
      // 4e0: goto 4e4
      // 4e3: bipush 0
      // 4e4: istore 47
      // 4e6: aload 0
      // 4e7: iload 41
      // 4e9: lload 19
      // 4eb: bipush 2
      // 4ec: anewarray 4
      // 4ef: dup_x2
      // 4f0: dup_x2
      // 4f1: pop
      // 4f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f5: bipush 1
      // 4f6: swap
      // 4f7: aastore
      // 4f8: dup_x1
      // 4f9: swap
      // 4fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4fd: bipush 0
      // 4fe: swap
      // 4ff: aastore
      // 500: ldc2_w -7819842082708489303
      // 503: lload 2
      // 504: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 509: aload 0
      // 50a: aload 5
      // 50c: iload 41
      // 50e: iload 42
      // 510: aload 29
      // 512: aload 0
      // 513: getfield a/gP.s I
      // 516: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 51b: checkcast a/eS
      // 51e: ldc2_w -7827169659217348885
      // 521: lload 2
      // 522: invokedynamic þ (Ljava/lang/Object;JJ)La/aO; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 527: fload 30
      // 529: lload 23
      // 52b: bipush 6
      // 52d: anewarray 4
      // 530: dup_x2
      // 531: dup_x2
      // 532: pop
      // 533: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 536: bipush 5
      // 537: swap
      // 538: aastore
      // 539: dup_x1
      // 53a: swap
      // 53b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 53e: bipush 4
      // 53f: swap
      // 540: aastore
      // 541: dup_x1
      // 542: swap
      // 543: bipush 3
      // 544: swap
      // 545: aastore
      // 546: dup_x1
      // 547: swap
      // 548: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 54b: bipush 2
      // 54c: swap
      // 54d: aastore
      // 54e: dup_x1
      // 54f: swap
      // 550: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 553: bipush 1
      // 554: swap
      // 555: aastore
      // 556: dup_x1
      // 557: swap
      // 558: bipush 0
      // 559: swap
      // 55a: aastore
      // 55b: ldc2_w -7826367843335111196
      // 55e: lload 2
      // 55f: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 564: iload 33
      // 566: aload 28
      // 568: ifnull 750
      // 56b: ifeq 74e
      // 56e: goto 57b
      // 571: ldc2_w -7820430120087627856
      // 574: lload 2
      // 575: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57a: athrow
      // 57b: iload 47
      // 57d: aload 28
      // 57f: ifnull 750
      // 582: goto 58f
      // 585: ldc2_w -7820430120087627856
      // 588: lload 2
      // 589: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58e: athrow
      // 58f: ifne 74e
      // 592: goto 59f
      // 595: ldc2_w -7820430120087627856
      // 598: lload 2
      // 599: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59e: athrow
      // 59f: aload 0
      // 5a0: getfield a/gP.C F
      // 5a3: fload 7
      // 5a5: fcmpl
      // 5a6: aload 28
      // 5a8: ifnull 750
      // 5ab: goto 5b8
      // 5ae: ldc2_w -7820430120087627856
      // 5b1: lload 2
      // 5b2: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b7: athrow
      // 5b8: ifle 74e
      // 5bb: goto 5c8
      // 5be: ldc2_w -7820430120087627856
      // 5c1: lload 2
      // 5c2: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c7: athrow
      // 5c8: iload 41
      // 5ca: lconst_1
      // 5cb: lload 2
      // 5cc: lcmp
      // 5cd: ifgt 750
      // 5d0: aload 28
      // 5d2: ifnull 750
      // 5d5: goto 5e2
      // 5d8: ldc2_w -7820430120087627856
      // 5db: lload 2
      // 5dc: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e1: athrow
      // 5e2: iload 34
      // 5e4: if_icmple 74e
      // 5e7: goto 5f4
      // 5ea: ldc2_w -7820430120087627856
      // 5ed: lload 2
      // 5ee: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f3: athrow
      // 5f4: iload 35
      // 5f6: aload 28
      // 5f8: ifnull 628
      // 5fb: goto 608
      // 5fe: ldc2_w -7820430120087627856
      // 601: lload 2
      // 602: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 607: athrow
      // 608: iload 34
      // 60a: if_icmple 62b
      // 60d: goto 61a
      // 610: ldc2_w -7820430120087627856
      // 613: lload 2
      // 614: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 619: athrow
      // 61a: bipush 1
      // 61b: goto 628
      // 61e: ldc2_w -7820430120087627856
      // 621: lload 2
      // 622: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 627: athrow
      // 628: goto 62c
      // 62b: bipush 0
      // 62c: istore 48
      // 62e: iload 48
      // 630: aload 28
      // 632: ifnull 647
      // 635: ifeq 64a
      // 638: goto 645
      // 63b: ldc2_w -7820430120087627856
      // 63e: lload 2
      // 63f: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 644: athrow
      // 645: iload 35
      // 647: goto 64c
      // 64a: iload 41
      // 64c: istore 49
      // 64e: aload 0
      // 64f: iload 48
      // 651: aload 28
      // 653: ifnull 668
      // 656: ifeq 66b
      // 659: goto 666
      // 65c: ldc2_w -7820430120087627856
      // 65f: lload 2
      // 660: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 665: athrow
      // 666: iload 36
      // 668: goto 66d
      // 66b: iload 44
      // 66d: putfield a/gP.t I
      // 670: aload 0
      // 671: iload 48
      // 673: aload 28
      // 675: ifnull 68a
      // 678: ifeq 68d
      // 67b: goto 688
      // 67e: ldc2_w -7820430120087627856
      // 681: lload 2
      // 682: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 687: athrow
      // 688: iload 37
      // 68a: goto 68f
      // 68d: iload 45
      // 68f: putfield a/gP.K I
      // 692: aload 0
      // 693: iload 48
      // 695: ifeq 6a7
      // 698: fload 38
      // 69a: goto 6ab
      // 69d: ldc2_w -7820430120087627856
      // 6a0: lload 2
      // 6a1: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a6: athrow
      // 6a7: aload 0
      // 6a8: getfield a/gP.v F
      // 6ab: putfield a/gP.v F
      // 6ae: aload 0
      // 6af: iload 34
      // 6b1: iload 49
      // 6b3: iload 48
      // 6b5: ifeq 6c7
      // 6b8: fload 39
      // 6ba: goto 6c9
      // 6bd: ldc2_w -7820430120087627856
      // 6c0: lload 2
      // 6c1: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c6: athrow
      // 6c7: fload 46
      // 6c9: lload 25
      // 6cb: dup2_x2
      // 6cc: pop2
      // 6cd: bipush 4
      // 6ce: anewarray 4
      // 6d1: dup_x1
      // 6d2: swap
      // 6d3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6d6: bipush 3
      // 6d7: swap
      // 6d8: aastore
      // 6d9: dup_x1
      // 6da: swap
      // 6db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6de: bipush 2
      // 6df: swap
      // 6e0: aastore
      // 6e1: dup_x2
      // 6e2: dup_x2
      // 6e3: pop
      // 6e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6e7: bipush 1
      // 6e8: swap
      // 6e9: aastore
      // 6ea: dup_x1
      // 6eb: swap
      // 6ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6ef: bipush 0
      // 6f0: swap
      // 6f1: aastore
      // 6f2: ldc2_w -7818877359119262506
      // 6f5: lload 2
      // 6f6: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fb: aload 28
      // 6fd: iload 49
      // 6ff: istore 34
      // 701: bipush -1
      // 702: istore 40
      // 704: aload 0
      // 705: lload 21
      // 707: iload 49
      // 709: aload 29
      // 70b: bipush 3
      // 70c: anewarray 4
      // 70f: dup_x1
      // 710: swap
      // 711: bipush 2
      // 712: swap
      // 713: aastore
      // 714: dup_x1
      // 715: swap
      // 716: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 719: bipush 1
      // 71a: swap
      // 71b: aastore
      // 71c: dup_x2
      // 71d: dup_x2
      // 71e: pop
      // 71f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 722: bipush 0
      // 723: swap
      // 724: aastore
      // 725: ldc2_w -7818611164049155356
      // 728: lload 2
      // 729: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72e: aload 0
      // 72f: lload 13
      // 731: bipush 1
      // 732: anewarray 4
      // 735: dup_x2
      // 736: dup_x2
      // 737: pop
      // 738: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 73b: bipush 0
      // 73c: swap
      // 73d: aastore
      // 73e: ldc2_w -7821105213854165684
      // 741: lload 2
      // 742: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 747: iload 49
      // 749: istore 41
      // 74b: ifnonnull 2ca
      // 74e: iload 47
      // 750: aload 28
      // 752: lload 2
      // 753: lconst_1
      // 754: lcmp
      // 755: ifle 784
      // 758: ifnull 782
      // 75b: ifne 780
      // 75e: goto 76b
      // 761: ldc2_w -7820430120087627856
      // 764: lload 2
      // 765: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76a: athrow
      // 76b: aload 0
      // 76c: aload 0
      // 76d: getfield a/gP.C F
      // 770: putfield a/gP.v F
      // 773: goto 780
      // 776: ldc2_w -7820430120087627856
      // 779: lload 2
      // 77a: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77f: athrow
      // 780: iload 47
      // 782: aload 28
      // 784: ifnull 81c
      // 787: ifne 80e
      // 78a: goto 797
      // 78d: ldc2_w -7820430120087627856
      // 790: lload 2
      // 791: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 796: athrow
      // 797: iload 43
      // 799: aload 28
      // 79b: ifnull 830
      // 79e: goto 7ab
      // 7a1: ldc2_w -7820430120087627856
      // 7a4: lload 2
      // 7a5: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7aa: athrow
      // 7ab: lload 15
      // 7ad: bipush 2
      // 7ae: anewarray 4
      // 7b1: dup_x2
      // 7b2: dup_x2
      // 7b3: pop
      // 7b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7b7: bipush 1
      // 7b8: swap
      // 7b9: aastore
      // 7ba: dup_x1
      // 7bb: swap
      // 7bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7bf: bipush 0
      // 7c0: swap
      // 7c1: aastore
      // 7c2: ldc2_w -7821296426142957683
      // 7c5: lload 2
      // 7c6: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7cb: lconst_1
      // 7cc: lload 2
      // 7cd: lcmp
      // 7ce: ifgt 82c
      // 7d1: ifeq 82a
      // 7d4: goto 7e1
      // 7d7: ldc2_w -7820430120087627856
      // 7da: lload 2
      // 7db: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e0: athrow
      // 7e1: iload 40
      // 7e3: aload 28
      // 7e5: ifnull 830
      // 7e8: goto 7f5
      // 7eb: ldc2_w -7820430120087627856
      // 7ee: lload 2
      // 7ef: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f4: athrow
      // 7f5: invokestatic java/lang/Character.isLetterOrDigit (I)Z
      // 7f8: lload 2
      // 7f9: lconst_0
      // 7fa: lcmp
      // 7fb: iflt 82c
      // 7fe: ifeq 82a
      // 801: goto 80e
      // 804: ldc2_w -7820430120087627856
      // 807: lload 2
      // 808: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80d: athrow
      // 80e: iload 42
      // 810: istore 35
      // 812: aload 0
      // 813: getfield a/gP.t I
      // 816: istore 36
      // 818: aload 0
      // 819: getfield a/gP.K I
      // 81c: istore 37
      // 81e: aload 0
      // 81f: getfield a/gP.v F
      // 822: fstore 38
      // 824: aload 0
      // 825: getfield a/gP.C F
      // 828: fstore 39
      // 82a: iload 43
      // 82c: istore 40
      // 82e: iload 42
      // 830: istore 41
      // 832: aload 28
      // 834: ifnonnull 2ca
      // 837: lconst_0
      // 838: lload 2
      // 839: lcmp
      // 83a: ifgt 2d1
      // 83d: iload 4
      // 83f: istore 42
      // 841: lload 2
      // 842: lconst_1
      // 843: lcmp
      // 844: iflt 84c
      // 847: aload 28
      // 849: ifnull 975
      // 84c: aload 6
      // 84e: ldc2_w -7826552107451747482
      // 851: lload 2
      // 852: invokedynamic þ (Ljava/lang/Object;JJ)La/fQ; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 857: ldc2_w -7826784810643524816
      // 85a: lload 2
      // 85b: invokedynamic ú (JJ)La/fQ; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 860: if_acmpne 93c
      // 863: goto 870
      // 866: ldc2_w -7820430120087627856
      // 869: lload 2
      // 86a: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86f: athrow
      // 870: aload 0
      // 871: aload 28
      // 873: ifnull 93d
      // 876: goto 883
      // 879: ldc2_w -7820430120087627856
      // 87c: lload 2
      // 87d: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 882: athrow
      // 883: getfield a/gP.v F
      // 886: fload 7
      // 888: fcmpl
      // 889: ifle 93c
      // 88c: goto 899
      // 88f: ldc2_w -7820430120087627856
      // 892: lload 2
      // 893: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 898: athrow
      // 899: aload 0
      // 89a: aload 29
      // 89c: fload 30
      // 89e: fload 7
      // 8a0: lload 11
      // 8a2: bipush 4
      // 8a3: anewarray 4
      // 8a6: dup_x2
      // 8a7: dup_x2
      // 8a8: pop
      // 8a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8ac: bipush 3
      // 8ad: swap
      // 8ae: aastore
      // 8af: dup_x1
      // 8b0: swap
      // 8b1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 8b4: bipush 2
      // 8b5: swap
      // 8b6: aastore
      // 8b7: dup_x1
      // 8b8: swap
      // 8b9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 8bc: bipush 1
      // 8bd: swap
      // 8be: aastore
      // 8bf: dup_x1
      // 8c0: swap
      // 8c1: bipush 0
      // 8c2: swap
      // 8c3: aastore
      // 8c4: ldc2_w -7827192054034528105
      // 8c7: lload 2
      // 8c8: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8cd: istore 42
      // 8cf: aload 0
      // 8d0: getfield a/gP.K I
      // 8d3: aload 0
      // 8d4: getfield a/gP.u I
      // 8d7: if_icmple 93c
      // 8da: aload 0
      // 8db: aload 28
      // 8dd: lconst_0
      // 8de: lload 2
      // 8df: lcmp
      // 8e0: ifgt 8e8
      // 8e3: ifnull 93d
      // 8e6: aload 28
      // 8e8: lload 2
      // 8e9: lconst_1
      // 8ea: lcmp
      // 8eb: ifle 96c
      // 8ee: ifnull 93d
      // 8f1: goto 8fe
      // 8f4: ldc2_w -7820430120087627856
      // 8f7: lload 2
      // 8f8: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fd: athrow
      // 8fe: getfield a/gP.Q [I
      // 901: aload 0
      // 902: getfield a/gP.K I
      // 905: bipush 1
      // 906: isub
      // 907: iaload
      // 908: iload 42
      // 90a: if_icmplt 93c
      // 90d: goto 91a
      // 910: ldc2_w -7820430120087627856
      // 913: lload 2
      // 914: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 919: athrow
      // 91a: aload 0
      // 91b: dup
      // 91c: getfield a/gP.K I
      // 91f: bipush 1
      // 920: isub
      // 921: putfield a/gP.K I
      // 924: aload 28
      // 926: ifnonnull 8cf
      // 929: lconst_1
      // 92a: lload 2
      // 92b: lcmp
      // 92c: ifgt 975
      // 92f: goto 93c
      // 932: ldc2_w -7820430120087627856
      // 935: lload 2
      // 936: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93b: athrow
      // 93c: aload 0
      // 93d: iload 34
      // 93f: lload 25
      // 941: iload 42
      // 943: aload 0
      // 944: getfield a/gP.C F
      // 947: bipush 4
      // 948: anewarray 4
      // 94b: dup_x1
      // 94c: swap
      // 94d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 950: bipush 3
      // 951: swap
      // 952: aastore
      // 953: dup_x1
      // 954: swap
      // 955: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 958: bipush 2
      // 959: swap
      // 95a: aastore
      // 95b: dup_x2
      // 95c: dup_x2
      // 95d: pop
      // 95e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 961: bipush 1
      // 962: swap
      // 963: aastore
      // 964: dup_x1
      // 965: swap
      // 966: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 969: bipush 0
      // 96a: swap
      // 96b: aastore
      // 96c: ldc2_w -7818877359119262506
      // 96f: lload 2
      // 970: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 975: return
      // 976: iload 51
      // 978: iload 50
      // 97a: ixor
      // 97b: sipush 16005
      // 97e: ldc2_w 6679814138318486997
      // 981: lload 2
      // 982: lxor
      // 983: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 988: ixor
      // 989: tableswitch 31 0 3 -1947 -1820 -1820 -1834
      // 9a8: aconst_null
      // 9a9: athrow
      // try (118 -> 193): 193 java/lang/IllegalArgumentException
      // try (202 -> 205): 206 java/lang/IllegalArgumentException
      // try (222 -> 231): 232 java/lang/IllegalArgumentException
      // try (237 -> 245): 250 java/lang/IllegalArgumentException
      // try (272 -> 280): 281 java/lang/IllegalArgumentException
      // try (291 -> 295): 295 java/lang/IllegalArgumentException
      // try (361 -> 370): 371 java/lang/IllegalArgumentException
      // try (368 -> 378): 379 java/lang/IllegalArgumentException
      // try (375 -> 410): 411 java/lang/IllegalArgumentException
      // try (429 -> 456): 457 java/lang/IllegalArgumentException
      // try (436 -> 464): 465 java/lang/IllegalArgumentException
      // try (461 -> 470): 471 java/lang/IllegalArgumentException
      // try (546 -> 577): 578 java/lang/IllegalArgumentException
      // try (553 -> 585): 586 java/lang/IllegalArgumentException
      // try (591 -> 631): 632 java/lang/IllegalArgumentException
      // try (639 -> 718): 719 java/lang/IllegalArgumentException
      // try (717 -> 726): 727 java/lang/IllegalArgumentException
      // try (723 -> 732): 733 java/lang/IllegalArgumentException
      // try (731 -> 743): 744 java/lang/IllegalArgumentException
      // try (737 -> 749): 750 java/lang/IllegalArgumentException
      // try (748 -> 761): 762 java/lang/IllegalArgumentException
      // try (754 -> 768): 769 java/lang/IllegalArgumentException
      // try (766 -> 776): 777 java/lang/IllegalArgumentException
      // try (773 -> 783): 784 java/lang/IllegalArgumentException
      // try (781 -> 789): 790 java/lang/IllegalArgumentException
      // try (797 -> 801): 802 java/lang/IllegalArgumentException
      // try (810 -> 815): 816 java/lang/IllegalArgumentException
      // try (823 -> 829): 830 java/lang/IllegalArgumentException
      // try (837 -> 843): 843 java/lang/IllegalArgumentException
      // try (849 -> 857): 857 java/lang/IllegalArgumentException
      // try (945 -> 952): 953 java/lang/IllegalArgumentException
      // try (951 -> 961): 962 java/lang/IllegalArgumentException
      // try (967 -> 970): 971 java/lang/IllegalArgumentException
      // try (969 -> 978): 979 java/lang/IllegalArgumentException
      // try (975 -> 1007): 1008 java/lang/IllegalArgumentException
      // try (983 -> 1015): 1016 java/lang/IllegalArgumentException
      // try (1012 -> 1026): 1027 java/lang/IllegalArgumentException
      // try (1061 -> 1071): 1072 java/lang/IllegalArgumentException
      // try (1063 -> 1079): 1080 java/lang/IllegalArgumentException
      // try (1076 -> 1088): 1089 java/lang/IllegalArgumentException
      // try (1133 -> 1146): 1147 java/lang/IllegalArgumentException
      // try (1140 -> 1159): 1160 java/lang/IllegalArgumentException
      // try (1151 -> 1172): 1177 java/lang/IllegalArgumentException
   }

   private void G(Object[] param1) {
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
      // 04: checkcast java/util/List
      // 07: astore 5
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Integer
      // 0f: invokevirtual java/lang/Integer.intValue ()I
      // 12: istore 4
      // 14: dup
      // 15: bipush 0
      // 16: aaload
      // 17: checkcast java/lang/Long
      // 1a: invokevirtual java/lang/Long.longValue ()J
      // 1d: lstore 2
      // 1e: pop
      // 1f: getstatic a/gP.l J
      // 22: lload 2
      // 23: lxor
      // 24: lstore 2
      // 25: ldc2_w -2508333690196025342
      // 28: lload 2
      // 29: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: bipush 0
      // 2f: istore 7
      // 31: astore 6
      // 33: iload 7
      // 35: bipush 1
      // 36: iadd
      // 37: aload 5
      // 39: invokeinterface java/util/List.size ()I 1
      // 3e: if_icmpge 78
      // 41: aload 5
      // 43: iload 7
      // 45: bipush 1
      // 46: iadd
      // 47: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 4c: checkcast a/eS
      // 4f: ldc2_w -2508114965417838643
      // 52: lload 2
      // 53: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: iload 4
      // 5a: if_icmpgt 78
      // 5d: iinc 7 1
      // 60: aload 6
      // 62: ifnonnull 33
      // 65: lconst_0
      // 66: lload 2
      // 67: lcmp
      // 68: ifge 86
      // 6b: goto 78
      // 6e: ldc2_w -2507376993744709124
      // 71: lload 2
      // 72: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 0
      // 79: iload 7
      // 7b: lload 2
      // 7c: ldc2_w -8907296615823438942
      // 7f: lcmp
      // 80: ifle 90
      // 83: putfield a/gP.s I
      // 86: aload 0
      // 87: iload 7
      // 89: aload 6
      // 8b: ifnull d1
      // 8e: bipush 1
      // 8f: iadd
      // 90: lload 2
      // 91: lconst_1
      // 92: lcmp
      // 93: ifle d7
      // 96: aload 5
      // 98: invokeinterface java/util/List.size ()I 1
      // 9d: if_icmpge d4
      // a0: goto ad
      // a3: ldc2_w -2507376993744709124
      // a6: lload 2
      // a7: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: aload 5
      // af: iload 7
      // b1: bipush 1
      // b2: iadd
      // b3: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // b8: checkcast a/eS
      // bb: ldc2_w -2508114965417838643
      // be: lload 2
      // bf: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: goto d1
      // c7: ldc2_w -2507376993744709124
      // ca: lload 2
      // cb: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: athrow
      // d1: goto e1
      // d4: sipush 32240
      // d7: ldc2_w 8495081246475284689
      // da: lload 2
      // db: lxor
      // dc: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: putfield a/gP.y I
      // e4: return
      // try (35 -> 49): 54 java/lang/IllegalArgumentException
      // try (58 -> 78): 79 java/lang/IllegalArgumentException
      // try (69 -> 92): 93 java/lang/IllegalArgumentException
   }

   private void e(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = l ^ var2;
      this.C = 0.0F;
      this.v = 0.0F;
      this.j = b<"i">(16876, 5252658306470296978L ^ var2);
      this.u = this.K;
   }

   private void A(Object[] var1) {
      int var6 = (Integer)var1[2];
      long var3 = (Long)var1[1];
      float var2 = (Float)var1[3];
      int var5 = (Integer)var1[0];
      var3 = l ^ var3;
      AY[] var7 = c<"b">((long)3122934056544327268L, var3);

      gP var10000;
      label21: {
         label20: {
            try {
               var10000 = this;
               if (var7 == null) {
                  break label21;
               }

               if (this.W != this.B.length) {
                  break label20;
               }
            } catch (IllegalArgumentException var9) {
               throw c<"b">(var9, 3121691489217802138L, var3);
            }

            int var8 = Math.multiplyExact(this.W, 2);
            this.B = Arrays.copyOf(this.B, var8);
            this.k = Arrays.copyOf(this.k, var8);
            this.I = Arrays.copyOf(this.I, var8);
            this.a = Arrays.copyOf(this.a, var8);
            this.p = Arrays.copyOf(this.p, var8);
         }

         this.B[this.W] = var5;
         this.k[this.W] = var6;
         this.I[this.W] = this.v;
         this.a[this.W] = var2;
         this.p[this.W] = this.u;
         this.M = Math.max(this.M, this.v);
         var10000 = this;
      }

      var10000.W++;
   }

   private void y(Object[] var1) {
      long var3 = (Long)var1[1];
      int var2 = (Integer)var1[0];
      var3 = l ^ var3;
      AY[] var5 = c<"b">((long)7026376339715398832L, var3);

      gP var10000;
      label21: {
         label20: {
            try {
               var10000 = this;
               if (var5 == null) {
                  break label21;
               }

               if (this.K != this.Q.length) {
                  break label20;
               }
            } catch (IllegalArgumentException var7) {
               throw c<"b">(var7, 7027355024243467598L, var3);
            }

            int var6 = Math.multiplyExact(this.K, 2);
            this.Q = Arrays.copyOf(this.Q, var6);
            this.L = Arrays.copyOf(this.L, var6);
         }

         this.Q[this.K] = var2;
         this.L[this.K] = this.C;
         var10000 = this;
      }

      var10000.K++;
   }

   private int n(Object[] param1) {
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
      // 0a: istore 3
      // 0b: dup
      // 0c: bipush 3
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: dup
      // 16: bipush 0
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 5
      // 20: dup
      // 21: bipush 1
      // 22: aaload
      // 23: checkcast java/lang/Integer
      // 26: invokevirtual java/lang/Integer.intValue ()I
      // 29: istore 4
      // 2b: pop
      // 2c: iload 4
      // 2e: i2l
      // 2f: bipush 48
      // 31: lshl
      // 32: iload 3
      // 33: i2l
      // 34: bipush 32
      // 36: lshl
      // 37: bipush 16
      // 39: lushr
      // 3a: lor
      // 3b: iload 2
      // 3c: i2l
      // 3d: bipush 48
      // 3f: lshl
      // 40: bipush 48
      // 42: lushr
      // 43: lor
      // 44: getstatic a/gP.l J
      // 47: lxor
      // 48: lstore 6
      // 4a: ldc2_w -6954162645993004465
      // 4d: lload 6
      // 4f: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: astore 8
      // 56: iload 5
      // 58: aload 8
      // 5a: ifnull 8b
      // 5d: bipush 1
      // 5e: iadd
      // 5f: aload 0
      // 60: getfield a/gP.W I
      // 63: if_icmpge 8e
      // 66: goto 74
      // 69: ldc2_w -6955453589683741775
      // 6c: lload 6
      // 6e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 0
      // 75: getfield a/gP.p [I
      // 78: iload 5
      // 7a: bipush 1
      // 7b: iadd
      // 7c: iaload
      // 7d: goto 8b
      // 80: ldc2_w -6955453589683741775
      // 83: lload 6
      // 85: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: goto 92
      // 8e: aload 0
      // 8f: getfield a/gP.K I
      // 92: ireturn
      // try (51 -> 59): 60 java/lang/IllegalArgumentException
      // try (54 -> 70): 71 java/lang/IllegalArgumentException
   }

   private void d(Object[] param1) {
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
      // 004: checkcast [I
      // 007: astore 8
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 7
      // 014: dup
      // 015: bipush 5
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 4
      // 01f: dup
      // 020: bipush 4
      // 021: aaload
      // 022: checkcast java/lang/Float
      // 025: invokevirtual java/lang/Float.floatValue ()F
      // 028: fstore 2
      // 029: dup
      // 02a: bipush 3
      // 02b: aaload
      // 02c: checkcast a/aO
      // 02f: astore 6
      // 031: dup
      // 032: bipush 2
      // 033: aaload
      // 034: checkcast java/lang/Integer
      // 037: invokevirtual java/lang/Integer.intValue ()I
      // 03a: istore 3
      // 03b: pop
      // 03c: getstatic a/gP.l J
      // 03f: lload 4
      // 041: lxor
      // 042: lstore 4
      // 044: lload 4
      // 046: dup2
      // 047: ldc2_w 2734980409459
      // 04a: lxor
      // 04b: lstore 9
      // 04d: dup2
      // 04e: ldc2_w 126811080800565
      // 051: lxor
      // 052: lstore 11
      // 054: dup2
      // 055: ldc2_w 6989660606029
      // 058: lxor
      // 059: lstore 13
      // 05b: dup2
      // 05c: ldc2_w 6511353953201
      // 05f: lxor
      // 060: lstore 15
      // 062: dup2
      // 063: ldc2_w 11400923130118
      // 066: lxor
      // 067: lstore 17
      // 069: dup2
      // 06a: ldc2_w 140144024144595
      // 06d: lxor
      // 06e: lstore 19
      // 070: pop2
      // 071: ldc2_w 3402373065118929413
      // 074: lload 4
      // 076: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: aload 8
      // 07d: iload 7
      // 07f: iload 3
      // 080: ldc2_w 3404475969003806440
      // 083: lload 4
      // 085: invokedynamic b (Ljava/lang/Object;IIJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: istore 22
      // 08c: astore 21
      // 08e: iload 22
      // 090: aload 21
      // 092: ifnull 1c0
      // 095: sipush 22204
      // 098: ldc2_w 1100779565451717026
      // 09b: lload 4
      // 09d: lxor
      // 09e: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: if_icmplt 19d
      // 0a6: goto 0b4
      // 0a9: ldc2_w 3401117542023031803
      // 0ac: lload 4
      // 0ae: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: iload 22
      // 0b6: aload 21
      // 0b8: ifnull 1c0
      // 0bb: goto 0c9
      // 0be: ldc2_w 3401117542023031803
      // 0c1: lload 4
      // 0c3: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: sipush 31845
      // 0cc: ldc2_w 3359372438209725256
      // 0cf: lload 4
      // 0d1: lxor
      // 0d2: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: if_icmpge 19d
      // 0da: goto 0e8
      // 0dd: ldc2_w 3401117542023031803
      // 0e0: lload 4
      // 0e2: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: iload 3
      // 0e9: iload 7
      // 0eb: bipush 1
      // 0ec: iadd
      // 0ed: swap
      // 0ee: dup_x1
      // 0ef: istore 27
      // 0f1: aload 21
      // 0f3: ifnull 144
      // 0f6: if_icmpne 126
      // 0f9: goto 107
      // 0fc: ldc2_w 3401117542023031803
      // 0ff: lload 4
      // 101: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: iload 27
      // 109: sipush 26474
      // 10c: ldc2_w 4076101955125680208
      // 10f: lconst_0
      // 110: lload 4
      // 112: lcmp
      // 113: ifgt 131
      // 116: lload 4
      // 118: lxor
      // 119: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ixor
      // 11f: istore 28
      // 121: aload 21
      // 123: ifnonnull 49d
      // 126: iload 27
      // 128: sipush 6005
      // 12b: ldc2_w 2373755862523013185
      // 12e: lload 4
      // 130: lxor
      // 131: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: goto 144
      // 139: ldc2_w 3401117542023031803
      // 13c: lload 4
      // 13e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: ixor
      // 145: istore 28
      // 147: lload 4
      // 149: lconst_0
      // 14a: lcmp
      // 14b: iflt 191
      // 14e: aload 21
      // 150: ifnonnull 49d
      // 153: aload 0
      // 154: lload 17
      // 156: iload 22
      // 158: iload 7
      // 15a: aload 6
      // 15c: fload 2
      // 15d: bipush 5
      // 15e: anewarray 4
      // 161: dup_x1
      // 162: swap
      // 163: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 166: bipush 4
      // 167: swap
      // 168: aastore
      // 169: dup_x1
      // 16a: swap
      // 16b: bipush 3
      // 16c: swap
      // 16d: aastore
      // 16e: dup_x1
      // 16f: swap
      // 170: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 173: bipush 2
      // 174: swap
      // 175: aastore
      // 176: dup_x1
      // 177: swap
      // 178: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17b: bipush 1
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x2
      // 17f: dup_x2
      // 180: pop
      // 181: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 184: bipush 0
      // 185: swap
      // 186: aastore
      // 187: ldc2_w 3404179686142314669
      // 18a: lload 4
      // 18c: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: return
      // 192: ldc2_w 3401117542023031803
      // 195: lload 4
      // 197: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: lload 19
      // 19f: iload 22
      // 1a1: bipush 2
      // 1a2: anewarray 4
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1aa: bipush 1
      // 1ab: swap
      // 1ac: aastore
      // 1ad: dup_x2
      // 1ae: dup_x2
      // 1af: pop
      // 1b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b3: bipush 0
      // 1b4: swap
      // 1b5: aastore
      // 1b6: ldc2_w 3398172111428504365
      // 1b9: lload 4
      // 1bb: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: dup
      // 1c1: istore 27
      // 1c3: aload 21
      // 1c5: ifnull 217
      // 1c8: ifeq 1f8
      // 1cb: goto 1d9
      // 1ce: ldc2_w 3401117542023031803
      // 1d1: lload 4
      // 1d3: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: iload 27
      // 1db: sipush 25385
      // 1de: ldc2_w 4939004409747938341
      // 1e1: lload 4
      // 1e3: lxor
      // 1e4: lload 4
      // 1e6: lconst_1
      // 1e7: lcmp
      // 1e8: ifle 203
      // 1eb: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: ixor
      // 1f1: istore 28
      // 1f3: aload 21
      // 1f5: ifnonnull 49d
      // 1f8: iload 27
      // 1fa: sipush 15011
      // 1fd: ldc2_w 3885559866835158408
      // 200: lload 4
      // 202: lxor
      // 203: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: ixor
      // 209: goto 217
      // 20c: ldc2_w 3401117542023031803
      // 20f: lload 4
      // 211: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: istore 28
      // 219: lload 4
      // 21b: lconst_0
      // 21c: lcmp
      // 21d: iflt 225
      // 220: aload 21
      // 222: ifnonnull 49d
      // 225: return
      // 226: ldc2_w 3401117542023031803
      // 229: lload 4
      // 22b: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: athrow
      // 231: iload 22
      // 233: lconst_0
      // 234: lload 4
      // 236: lcmp
      // 237: ifge 242
      // 23a: aload 21
      // 23c: ifnull 2ec
      // 23f: invokestatic java/lang/Character.getType (I)I
      // 242: sipush 21836
      // 245: ldc2_w 5949728246304156265
      // 248: lload 4
      // 24a: lxor
      // 24b: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: if_icmpeq 2eb
      // 253: goto 261
      // 256: ldc2_w 3401117542023031803
      // 259: lload 4
      // 25b: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: athrow
      // 261: iload 22
      // 263: lload 9
      // 265: bipush 2
      // 266: anewarray 4
      // 269: dup_x2
      // 26a: dup_x2
      // 26b: pop
      // 26c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26f: bipush 1
      // 270: swap
      // 271: aastore
      // 272: dup_x1
      // 273: swap
      // 274: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 277: bipush 0
      // 278: swap
      // 279: aastore
      // 27a: ldc2_w 3402180145446334905
      // 27d: lload 4
      // 27f: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: aload 21
      // 286: ifnull 2e4
      // 289: goto 297
      // 28c: ldc2_w 3401117542023031803
      // 28f: lload 4
      // 291: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: athrow
      // 297: dup
      // 298: lload 4
      // 29a: ldc2_w 8326262231897556893
      // 29d: lcmp
      // 29e: ifge 2d5
      // 2a1: istore 27
      // 2a3: ifeq 2c5
      // 2a6: iload 27
      // 2a8: lload 4
      // 2aa: lconst_1
      // 2ab: lcmp
      // 2ac: iflt 4b1
      // 2af: sipush 16697
      // 2b2: ldc2_w 5731014418899844616
      // 2b5: lload 4
      // 2b7: lxor
      // 2b8: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: ixor
      // 2be: istore 28
      // 2c0: aload 21
      // 2c2: ifnonnull 49d
      // 2c5: iload 27
      // 2c7: sipush 15253
      // 2ca: ldc2_w 7648642669658719400
      // 2cd: lload 4
      // 2cf: lxor
      // 2d0: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: ixor
      // 2d6: goto 2e4
      // 2d9: ldc2_w 3401117542023031803
      // 2dc: lload 4
      // 2de: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: athrow
      // 2e4: istore 28
      // 2e6: aload 21
      // 2e8: ifnonnull 49d
      // 2eb: bipush -1
      // 2ec: goto 2fd
      // 2ef: aload 6
      // 2f1: iload 22
      // 2f3: ldc2_w 3401704163978299116
      // 2f6: lload 4
      // 2f8: invokedynamic þ (Ljava/lang/Object;IJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: istore 23
      // 2ff: lconst_0
      // 300: lload 4
      // 302: lcmp
      // 303: ifgt 30b
      // 306: iload 23
      // 308: ifge 3c5
      // 30b: aload 0
      // 30c: iload 22
      // 30e: aload 21
      // 310: ifnull 378
      // 313: goto 321
      // 316: ldc2_w 3401117542023031803
      // 319: lload 4
      // 31b: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: athrow
      // 321: lload 11
      // 323: lload 4
      // 325: lconst_1
      // 326: lcmp
      // 327: iflt 384
      // 32a: dup2_x1
      // 32b: pop2
      // 32c: bipush 2
      // 32d: anewarray 4
      // 330: dup_x1
      // 331: swap
      // 332: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 335: bipush 1
      // 336: swap
      // 337: aastore
      // 338: dup_x2
      // 339: dup_x2
      // 33a: pop
      // 33b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33e: bipush 0
      // 33f: swap
      // 340: aastore
      // 341: ldc2_w 3400801592669685524
      // 344: lload 4
      // 346: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: ifeq 37b
      // 34e: goto 35c
      // 351: ldc2_w 3401117542023031803
      // 354: lload 4
      // 356: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: athrow
      // 35c: sipush 22204
      // 35f: ldc2_w 1100779565451717026
      // 362: lload 4
      // 364: lxor
      // 365: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: goto 378
      // 36d: ldc2_w 3401117542023031803
      // 370: lload 4
      // 372: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: athrow
      // 378: goto 389
      // 37b: sipush 10393
      // 37e: ldc2_w 3553225674078803884
      // 381: lload 4
      // 383: lxor
      // 384: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: iload 7
      // 38b: lload 13
      // 38d: aload 6
      // 38f: fload 2
      // 390: bipush 5
      // 391: anewarray 4
      // 394: dup_x1
      // 395: swap
      // 396: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 399: bipush 4
      // 39a: swap
      // 39b: aastore
      // 39c: dup_x1
      // 39d: swap
      // 39e: bipush 3
      // 39f: swap
      // 3a0: aastore
      // 3a1: dup_x2
      // 3a2: dup_x2
      // 3a3: pop
      // 3a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a7: bipush 2
      // 3a8: swap
      // 3a9: aastore
      // 3aa: dup_x1
      // 3ab: swap
      // 3ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3af: bipush 1
      // 3b0: swap
      // 3b1: aastore
      // 3b2: dup_x1
      // 3b3: swap
      // 3b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3b7: bipush 0
      // 3b8: swap
      // 3b9: aastore
      // 3ba: ldc2_w 3398001597661778165
      // 3bd: lload 4
      // 3bf: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: return
      // 3c5: aload 6
      // 3c7: ldc2_w 3401222319897522970
      // 3ca: lload 4
      // 3cc: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d1: iload 23
      // 3d3: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 3d8: checkcast a/L4
      // 3db: astore 24
      // 3dd: iload 7
      // 3df: istore 25
      // 3e1: iload 25
      // 3e3: iload 3
      // 3e4: if_icmpge 49c
      // 3e7: aload 8
      // 3e9: iload 25
      // 3eb: iload 3
      // 3ec: ldc2_w 3404475969003806440
      // 3ef: lload 4
      // 3f1: invokedynamic b (Ljava/lang/Object;IIJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f6: istore 26
      // 3f8: aload 21
      // 3fa: lload 4
      // 3fc: lconst_0
      // 3fd: lcmp
      // 3fe: ifle 499
      // 401: ifnull 497
      // 404: lload 19
      // 406: iload 26
      // 408: bipush 2
      // 409: anewarray 4
      // 40c: dup_x1
      // 40d: swap
      // 40e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 411: bipush 1
      // 412: swap
      // 413: aastore
      // 414: dup_x2
      // 415: dup_x2
      // 416: pop
      // 417: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41a: bipush 0
      // 41b: swap
      // 41c: aastore
      // 41d: ldc2_w 3398172111428504365
      // 420: lload 4
      // 422: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: lload 4
      // 429: ldc2_w 3197856207078450691
      // 42c: lcmp
      // 42d: ifgt 495
      // 430: ifne 48d
      // 433: goto 441
      // 436: ldc2_w 3401117542023031803
      // 439: lload 4
      // 43b: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: athrow
      // 441: aload 0
      // 442: iload 26
      // 444: aload 24
      // 446: lload 15
      // 448: iload 7
      // 44a: fload 2
      // 44b: bipush 5
      // 44c: anewarray 4
      // 44f: dup_x1
      // 450: swap
      // 451: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 454: bipush 4
      // 455: swap
      // 456: aastore
      // 457: dup_x1
      // 458: swap
      // 459: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 45c: bipush 3
      // 45d: swap
      // 45e: aastore
      // 45f: dup_x2
      // 460: dup_x2
      // 461: pop
      // 462: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 465: bipush 2
      // 466: swap
      // 467: aastore
      // 468: dup_x1
      // 469: swap
      // 46a: bipush 1
      // 46b: swap
      // 46c: aastore
      // 46d: dup_x1
      // 46e: swap
      // 46f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 472: bipush 0
      // 473: swap
      // 474: aastore
      // 475: ldc2_w 3400616994288507433
      // 478: lload 4
      // 47a: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: goto 48d
      // 482: ldc2_w 3401117542023031803
      // 485: lload 4
      // 487: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48c: athrow
      // 48d: iload 25
      // 48f: iload 26
      // 491: invokestatic java/lang/Character.charCount (I)I
      // 494: iadd
      // 495: istore 25
      // 497: aload 21
      // 499: ifnonnull 3e1
      // 49c: return
      // 49d: iload 28
      // 49f: iload 27
      // 4a1: ixor
      // 4a2: sipush 16697
      // 4a5: ldc2_w 5731014418899844616
      // 4a8: lload 4
      // 4aa: lxor
      // 4ab: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b0: ixor
      // 4b1: tableswitch 39 0 5 -454 -652 -862 -450 -788 -640
      // 4d8: aconst_null
      // 4d9: athrow
      // try (77 -> 86): 87 java/lang/IllegalArgumentException
      // try (80 -> 94): 95 java/lang/IllegalArgumentException
      // try (91 -> 105): 106 java/lang/IllegalArgumentException
      // try (117 -> 120): 121 java/lang/IllegalArgumentException
      // try (137 -> 145): 146 java/lang/IllegalArgumentException
      // try (156 -> 200): 200 java/lang/IllegalArgumentException
      // try (226 -> 229): 230 java/lang/IllegalArgumentException
      // try (246 -> 255): 256 java/lang/IllegalArgumentException
      // try (265 -> 268): 268 java/lang/IllegalArgumentException
      // try (272 -> 286): 287 java/lang/IllegalArgumentException
      // try (279 -> 313): 314 java/lang/IllegalArgumentException
      // try (337 -> 346): 347 java/lang/IllegalArgumentException
      // try (366 -> 372): 373 java/lang/IllegalArgumentException
      // try (368 -> 403): 404 java/lang/IllegalArgumentException
      // try (377 -> 413): 414 java/lang/IllegalArgumentException
      // try (484 -> 515): 516 java/lang/IllegalArgumentException
      // try (490 -> 561): 562 java/lang/IllegalArgumentException
   }

   private void I(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 6
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast a/aO
      // 01c: astore 2
      // 01d: dup
      // 01e: bipush 1
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 5
      // 028: dup
      // 029: bipush 2
      // 02a: aaload
      // 02b: checkcast java/lang/Integer
      // 02e: invokevirtual java/lang/Integer.intValue ()I
      // 031: istore 7
      // 033: pop
      // 034: getstatic a/gP.l J
      // 037: lload 3
      // 038: lxor
      // 039: lstore 3
      // 03a: lload 3
      // 03b: dup2
      // 03c: ldc2_w 28725731220976
      // 03f: lxor
      // 040: lstore 8
      // 042: dup2
      // 043: ldc2_w 104121348582478
      // 046: lxor
      // 047: dup2
      // 048: bipush 48
      // 04a: lushr
      // 04b: l2i
      // 04c: istore 10
      // 04e: dup2
      // 04f: bipush 16
      // 051: lshl
      // 052: bipush 48
      // 054: lushr
      // 055: l2i
      // 056: istore 11
      // 058: dup2
      // 059: bipush 32
      // 05b: lshl
      // 05c: bipush 32
      // 05e: lushr
      // 05f: l2i
      // 060: istore 12
      // 062: pop2
      // 063: pop2
      // 064: ldc2_w -4860874669932625480
      // 067: lload 3
      // 068: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: aload 2
      // 06e: ldc2_w -4859790994928656217
      // 071: lload 3
      // 072: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: astore 14
      // 079: astore 13
      // 07b: bipush 0
      // 07c: istore 15
      // 07e: iload 15
      // 080: aload 14
      // 082: invokeinterface java/util/List.size ()I 1
      // 087: if_icmpge 139
      // 08a: aload 14
      // 08c: iload 15
      // 08e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 093: checkcast a/L4
      // 096: astore 16
      // 098: aload 13
      // 09a: ifnull 1c8
      // 09d: aload 16
      // 09f: iload 5
      // 0a1: ldc2_w -4857432523513505493
      // 0a4: lload 3
      // 0a5: invokedynamic þ (Ljava/lang/Object;IJJ)La/k_; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: astore 17
      // 0ac: aload 13
      // 0ae: lconst_1
      // 0af: lload 3
      // 0b0: lcmp
      // 0b1: ifgt 136
      // 0b4: ifnull 134
      // 0b7: aload 17
      // 0b9: ifnull 131
      // 0bc: goto 0c9
      // 0bf: ldc2_w -4859896262430001082
      // 0c2: lload 3
      // 0c3: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: iload 5
      // 0cc: aload 16
      // 0ce: iload 10
      // 0d0: i2s
      // 0d1: aload 17
      // 0d3: iload 7
      // 0d5: iload 11
      // 0d7: i2s
      // 0d8: iload 12
      // 0da: fload 6
      // 0dc: bipush 8
      // 0de: anewarray 4
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e6: bipush 7
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x1
      // 0eb: swap
      // 0ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ef: bipush 6
      // 0f1: swap
      // 0f2: aastore
      // 0f3: dup_x1
      // 0f4: swap
      // 0f5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f8: bipush 5
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 100: bipush 4
      // 101: swap
      // 102: aastore
      // 103: dup_x1
      // 104: swap
      // 105: bipush 3
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10d: bipush 2
      // 10e: swap
      // 10f: aastore
      // 110: dup_x1
      // 111: swap
      // 112: bipush 1
      // 113: swap
      // 114: aastore
      // 115: dup_x1
      // 116: swap
      // 117: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11a: bipush 0
      // 11b: swap
      // 11c: aastore
      // 11d: ldc2_w -4860768450417241566
      // 120: lload 3
      // 121: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: return
      // 127: ldc2_w -4859896262430001082
      // 12a: lload 3
      // 12b: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: iinc 15 1
      // 134: aload 13
      // 136: ifnonnull 07e
      // 139: lload 3
      // 13a: lconst_1
      // 13b: lcmp
      // 13c: iflt 1c8
      // 13f: aload 0
      // 140: iload 5
      // 142: aload 13
      // 144: ifnull 17e
      // 147: sipush 22204
      // 14a: ldc2_w 1100810520073583135
      // 14d: lload 3
      // 14e: lxor
      // 14f: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: if_icmpne 181
      // 157: goto 164
      // 15a: ldc2_w -4859896262430001082
      // 15d: lload 3
      // 15e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: sipush 22204
      // 167: ldc2_w 1100810520073583135
      // 16a: lload 3
      // 16b: lxor
      // 16c: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: goto 17e
      // 174: ldc2_w -4859896262430001082
      // 177: lload 3
      // 178: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: goto 18e
      // 181: sipush 10393
      // 184: ldc2_w 3553212115659408401
      // 187: lload 3
      // 188: lxor
      // 189: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: iload 7
      // 190: lload 8
      // 192: aload 2
      // 193: fload 6
      // 195: bipush 5
      // 196: anewarray 4
      // 199: dup_x1
      // 19a: swap
      // 19b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 19e: bipush 4
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: bipush 3
      // 1a4: swap
      // 1a5: aastore
      // 1a6: dup_x2
      // 1a7: dup_x2
      // 1a8: pop
      // 1a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ac: bipush 2
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x1
      // 1b0: swap
      // 1b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b4: bipush 1
      // 1b5: swap
      // 1b6: aastore
      // 1b7: dup_x1
      // 1b8: swap
      // 1b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1bc: bipush 0
      // 1bd: swap
      // 1be: aastore
      // 1bf: ldc2_w -4857910616684592312
      // 1c2: lload 3
      // 1c3: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: return
      // try (92 -> 100): 101 java/lang/IllegalArgumentException
      // try (98 -> 168): 168 java/lang/IllegalArgumentException
      // try (179 -> 189): 190 java/lang/IllegalArgumentException
      // try (183 -> 199): 200 java/lang/IllegalArgumentException
   }

   private void p(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 6
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 4
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 5
      // 02c: dup
      // 02d: bipush 3
      // 02e: aaload
      // 02f: checkcast a/aO
      // 032: astore 7
      // 034: pop
      // 035: getstatic a/gP.l J
      // 038: lload 2
      // 039: lxor
      // 03a: lstore 2
      // 03b: lload 2
      // 03c: dup2
      // 03d: ldc2_w 23718051450695
      // 040: lxor
      // 041: lstore 8
      // 043: pop2
      // 044: aload 7
      // 046: iload 5
      // 048: ldc2_w 6612224972219527706
      // 04b: lload 2
      // 04c: invokedynamic þ (Ljava/lang/Object;IJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: istore 11
      // 053: ldc2_w 6611768282695149299
      // 056: lload 2
      // 057: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: iload 5
      // 05e: istore 12
      // 060: astore 10
      // 062: iload 11
      // 064: aload 10
      // 066: ifnull 0db
      // 069: ifge 0d9
      // 06c: goto 079
      // 06f: ldc2_w 6612729132379381517
      // 072: lload 2
      // 073: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: iload 5
      // 07b: lload 2
      // 07c: lconst_1
      // 07d: lcmp
      // 07e: ifle 0db
      // 081: aload 10
      // 083: ifnull 0db
      // 086: goto 093
      // 089: ldc2_w 6612729132379381517
      // 08c: lload 2
      // 08d: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: sipush 10393
      // 096: ldc2_w 3553207696427295578
      // 099: lload 2
      // 09a: lxor
      // 09b: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: if_icmpne 0d9
      // 0a3: goto 0b0
      // 0a6: ldc2_w 6612729132379381517
      // 0a9: lload 2
      // 0aa: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 7
      // 0b2: sipush 16421
      // 0b5: ldc2_w 4301300319156915148
      // 0b8: lload 2
      // 0b9: lxor
      // 0ba: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc2_w 6612224972219527706
      // 0c2: lload 2
      // 0c3: invokedynamic þ (Ljava/lang/Object;IJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: istore 11
      // 0ca: sipush 16421
      // 0cd: ldc2_w 4301300319156915148
      // 0d0: lload 2
      // 0d1: lxor
      // 0d2: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: istore 12
      // 0d9: iload 11
      // 0db: ifge 108
      // 0de: aload 0
      // 0df: dup
      // 0e0: getfield a/gP.C F
      // 0e3: ldc 0.33333334
      // 0e5: fload 6
      // 0e7: fmul
      // 0e8: fadd
      // 0e9: putfield a/gP.C F
      // 0ec: aload 0
      // 0ed: sipush 16876
      // 0f0: ldc2_w 5252626679761127945
      // 0f3: lload 2
      // 0f4: lxor
      // 0f5: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: putfield a/gP.j I
      // 0fd: return
      // 0fe: ldc2_w 6612729132379381517
      // 101: lload 2
      // 102: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 0
      // 109: iload 12
      // 10b: aload 7
      // 10d: ldc2_w 6612834374111414252
      // 110: lload 2
      // 111: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: iload 11
      // 118: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 11d: checkcast a/L4
      // 120: lload 8
      // 122: iload 4
      // 124: fload 6
      // 126: bipush 5
      // 127: anewarray 4
      // 12a: dup_x1
      // 12b: swap
      // 12c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 12f: bipush 4
      // 130: swap
      // 131: aastore
      // 132: dup_x1
      // 133: swap
      // 134: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 137: bipush 3
      // 138: swap
      // 139: aastore
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 140: bipush 2
      // 141: swap
      // 142: aastore
      // 143: dup_x1
      // 144: swap
      // 145: bipush 1
      // 146: swap
      // 147: aastore
      // 148: dup_x1
      // 149: swap
      // 14a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14d: bipush 0
      // 14e: swap
      // 14f: aastore
      // 150: ldc2_w 6613390220823981791
      // 153: lload 2
      // 154: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: return
      // try (53 -> 57): 58 java/lang/IllegalArgumentException
      // try (56 -> 69): 70 java/lang/IllegalArgumentException
      // try (62 -> 80): 81 java/lang/IllegalArgumentException
      // try (102 -> 119): 119 java/lang/IllegalArgumentException
   }

   private void W(Object[] var1) {
      L4 var7 = (L4)var1[1];
      long var5 = (Long)var1[2];
      int var4 = (Integer)var1[3];
      int var2 = (Integer)var1[0];
      float var3 = (Float)var1[4];
      var5 = l ^ var5;
      long var10001 = var5 ^ 89063981301497L;
      int var8 = (int)((var5 ^ 89063981301497L) >>> 48);
      int var9 = (int)((var5 ^ 89063981301497L) << 16 >>> 48);
      int var10 = (int)(var10001 << 32 >>> 32);
      k_ var11 = c<"þ">(var7, var2, -1287500175307895908L, var5);

      try {
         if (var11 != null) {
            short var10003 = (short)var8;
            short var10006 = (short)var9;
            Object[] var10010 = new Object[]{null, null, null, null, null, null, null, var3};
            var10010[6] = var10;
            var10010[5] = Integer.valueOf(var10006);
            var10010[4] = var4;
            var10010[3] = var11;
            var10010[2] = Integer.valueOf(var10003);
            var10010[1] = var7;
            var10010[0] = var2;
            c<"þ">(this, var10010, -1280118045683154795L, var5);
         }
      } catch (IllegalArgumentException var12) {
         throw c<"b">(var12, -1280955599318340879L, var5);
      }
   }

   private void l(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 7
      // 004: aaload
      // 005: checkcast java/lang/Float
      // 008: invokevirtual java/lang/Float.floatValue ()F
      // 00b: fstore 2
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/L4
      // 012: astore 6
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast a/k_
      // 01a: astore 9
      // 01c: dup
      // 01d: bipush 6
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 5
      // 028: dup
      // 029: bipush 2
      // 02a: aaload
      // 02b: checkcast java/lang/Integer
      // 02e: invokevirtual java/lang/Integer.intValue ()I
      // 031: istore 4
      // 033: dup
      // 034: bipush 4
      // 035: aaload
      // 036: checkcast java/lang/Integer
      // 039: invokevirtual java/lang/Integer.intValue ()I
      // 03c: istore 3
      // 03d: dup
      // 03e: bipush 0
      // 03f: aaload
      // 040: checkcast java/lang/Integer
      // 043: invokevirtual java/lang/Integer.intValue ()I
      // 046: istore 8
      // 048: dup
      // 049: bipush 5
      // 04a: aaload
      // 04b: checkcast java/lang/Integer
      // 04e: invokevirtual java/lang/Integer.intValue ()I
      // 051: istore 7
      // 053: pop
      // 054: iload 4
      // 056: i2l
      // 057: bipush 48
      // 059: lshl
      // 05a: iload 7
      // 05c: i2l
      // 05d: bipush 48
      // 05f: lshl
      // 060: bipush 16
      // 062: lushr
      // 063: lor
      // 064: iload 5
      // 066: i2l
      // 067: bipush 32
      // 069: lshl
      // 06a: bipush 32
      // 06c: lushr
      // 06d: lor
      // 06e: getstatic a/gP.l J
      // 071: lxor
      // 072: lstore 10
      // 074: lload 10
      // 076: dup2
      // 077: ldc2_w 19387744877099
      // 07a: lxor
      // 07b: lstore 12
      // 07d: dup2
      // 07e: ldc2_w 130330441719642
      // 081: lxor
      // 082: lstore 14
      // 084: pop2
      // 085: ldc2_w -1549241937909606579
      // 088: lload 10
      // 08a: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 9
      // 091: ldc2_w -1550271427166478206
      // 094: lload 10
      // 096: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: fload 2
      // 09c: f2d
      // 09d: dmul
      // 09e: d2f
      // 09f: fstore 17
      // 0a1: astore 16
      // 0a3: aload 0
      // 0a4: getfield a/gP.e Z
      // 0a7: dup
      // 0a8: istore 20
      // 0aa: aload 16
      // 0ac: ifnull 0fc
      // 0af: ifeq 0dd
      // 0b2: goto 0c0
      // 0b5: ldc2_w -1550532883747819853
      // 0b8: lload 10
      // 0ba: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: iload 20
      // 0c2: sipush 18259
      // 0c5: ldc2_w 7684009095099972916
      // 0c8: iload 4
      // 0ca: iflt 0e8
      // 0cd: lload 10
      // 0cf: lxor
      // 0d0: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ixor
      // 0d6: istore 21
      // 0d8: aload 16
      // 0da: ifnonnull 3bf
      // 0dd: iload 20
      // 0df: sipush 9126
      // 0e2: ldc2_w 6466993759510895064
      // 0e5: lload 10
      // 0e7: lxor
      // 0e8: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ixor
      // 0ee: goto 0fc
      // 0f1: ldc2_w -1550532883747819853
      // 0f4: lload 10
      // 0f6: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: istore 21
      // 0fe: aload 16
      // 100: iload 5
      // 102: iflt 121
      // 105: ifnonnull 3bf
      // 108: iload 8
      // 10a: lload 14
      // 10c: bipush 2
      // 10d: anewarray 4
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 1
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11e: bipush 0
      // 11f: swap
      // 120: aastore
      // 121: ldc2_w -1549866195833476385
      // 124: lload 10
      // 126: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: dup
      // 12c: aload 16
      // 12e: ifnull 189
      // 131: iload 7
      // 133: iflt 3d2
      // 136: goto 144
      // 139: ldc2_w -1550532883747819853
      // 13c: lload 10
      // 13e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: istore 20
      // 146: iload 4
      // 148: iflt 16d
      // 14b: ifeq 16b
      // 14e: iload 20
      // 150: sipush 11234
      // 153: ldc2_w 2954698224303772083
      // 156: lload 10
      // 158: iload 5
      // 15a: ifle 3cc
      // 15d: lxor
      // 15e: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ixor
      // 164: istore 21
      // 166: aload 16
      // 168: ifnonnull 3bf
      // 16b: iload 20
      // 16d: sipush 25074
      // 170: ldc2_w 5406476236603775877
      // 173: lload 10
      // 175: lxor
      // 176: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: goto 189
      // 17e: ldc2_w -1550532883747819853
      // 181: lload 10
      // 183: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: ixor
      // 18a: iload 4
      // 18c: iflt 3d3
      // 18f: istore 21
      // 191: aload 16
      // 193: ifnonnull 3bf
      // 196: aload 0
      // 197: aload 6
      // 199: lload 12
      // 19b: bipush 2
      // 19c: anewarray 4
      // 19f: dup_x2
      // 1a0: dup_x2
      // 1a1: pop
      // 1a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a5: bipush 1
      // 1a6: swap
      // 1a7: aastore
      // 1a8: dup_x1
      // 1a9: swap
      // 1aa: bipush 0
      // 1ab: swap
      // 1ac: aastore
      // 1ad: ldc2_w -1557886678376090320
      // 1b0: lload 10
      // 1b2: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: fload 2
      // 1b8: f2d
      // 1b9: dmul
      // 1ba: d2f
      // 1bb: fstore 19
      // 1bd: aload 16
      // 1bf: fload 19
      // 1c1: fload 17
      // 1c3: fsub
      // 1c4: ldc_w 0.5
      // 1c7: fmul
      // 1c8: fstore 18
      // 1ca: fload 19
      // 1cc: fload 18
      // 1ce: fsub
      // 1cf: fstore 17
      // 1d1: ifnonnull 2df
      // 1d4: aload 6
      // 1d6: aload 0
      // 1d7: getfield a/gP.c La/L4;
      // 1da: if_acmpne 2dc
      // 1dd: goto 1eb
      // 1e0: ldc2_w -1550532883747819853
      // 1e3: lload 10
      // 1e5: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: athrow
      // 1eb: aload 0
      // 1ec: aload 16
      // 1ee: ifnull 222
      // 1f1: goto 1ff
      // 1f4: ldc2_w -1550532883747819853
      // 1f7: lload 10
      // 1f9: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: athrow
      // 1ff: getfield a/gP.j I
      // 202: iflt 2dc
      // 205: goto 213
      // 208: ldc2_w -1550532883747819853
      // 20b: lload 10
      // 20d: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: athrow
      // 213: aload 0
      // 214: goto 222
      // 217: ldc2_w -1550532883747819853
      // 21a: lload 10
      // 21c: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: getfield a/gP.e Z
      // 225: iload 7
      // 227: ifle 237
      // 22a: aload 16
      // 22c: ifnull 276
      // 22f: dup
      // 230: iload 4
      // 232: iflt 267
      // 235: istore 20
      // 237: ifeq 257
      // 23a: iload 20
      // 23c: sipush 8122
      // 23f: ldc2_w 626915671072548293
      // 242: lload 10
      // 244: lxor
      // 245: iload 7
      // 247: ifle 3cd
      // 24a: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: ixor
      // 250: istore 21
      // 252: aload 16
      // 254: ifnonnull 3bf
      // 257: iload 20
      // 259: sipush 15244
      // 25c: ldc2_w 536147533961724389
      // 25f: lload 10
      // 261: lxor
      // 262: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: ixor
      // 268: goto 276
      // 26b: ldc2_w -1550532883747819853
      // 26e: lload 10
      // 270: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: athrow
      // 276: istore 21
      // 278: iload 5
      // 27a: ifle 282
      // 27d: aload 16
      // 27f: ifnonnull 3bf
      // 282: aload 0
      // 283: getfield a/gP.j I
      // 286: lload 14
      // 288: bipush 2
      // 289: anewarray 4
      // 28c: dup_x2
      // 28d: dup_x2
      // 28e: pop
      // 28f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 292: bipush 1
      // 293: swap
      // 294: aastore
      // 295: dup_x1
      // 296: swap
      // 297: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29a: bipush 0
      // 29b: swap
      // 29c: aastore
      // 29d: ldc2_w -1549866195833476385
      // 2a0: lload 10
      // 2a2: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: ifne 2dc
      // 2aa: goto 2b8
      // 2ad: ldc2_w -1550532883747819853
      // 2b0: lload 10
      // 2b2: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: athrow
      // 2b8: aload 6
      // 2ba: aload 0
      // 2bb: getfield a/gP.j I
      // 2be: iload 8
      // 2c0: ldc2_w -1557179984169221355
      // 2c3: lload 10
      // 2c5: invokedynamic þ (Ljava/lang/Object;IIJJ)D bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: fload 2
      // 2cb: f2d
      // 2cc: dmul
      // 2cd: d2f
      // 2ce: goto 2dd
      // 2d1: ldc2_w -1550532883747819853
      // 2d4: lload 10
      // 2d6: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: athrow
      // 2dc: fconst_0
      // 2dd: fstore 18
      // 2df: aload 0
      // 2e0: iload 5
      // 2e2: ifle 2f5
      // 2e5: dup
      // 2e6: getfield a/gP.C F
      // 2e9: fload 18
      // 2eb: fadd
      // 2ec: putfield a/gP.C F
      // 2ef: aload 16
      // 2f1: ifnull 3be
      // 2f4: aload 0
      // 2f5: iload 7
      // 2f7: ifle 3b9
      // 2fa: getfield a/gP.t I
      // 2fd: aload 0
      // 2fe: getfield a/gP.H [I
      // 301: arraylength
      // 302: if_icmpne 340
      // 305: goto 313
      // 308: ldc2_w -1550532883747819853
      // 30b: lload 10
      // 30d: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: athrow
      // 313: aload 0
      // 314: aload 0
      // 315: getfield a/gP.t I
      // 318: bipush 2
      // 319: invokestatic java/lang/Math.multiplyExact (II)I
      // 31c: bipush 1
      // 31d: anewarray 4
      // 320: dup_x1
      // 321: swap
      // 322: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 325: bipush 0
      // 326: swap
      // 327: aastore
      // 328: ldc2_w -1550890152348913938
      // 32b: lload 10
      // 32d: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: goto 340
      // 335: ldc2_w -1550532883747819853
      // 338: lload 10
      // 33a: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: athrow
      // 340: aload 0
      // 341: getfield a/gP.H [I
      // 344: aload 0
      // 345: getfield a/gP.t I
      // 348: iload 8
      // 34a: iastore
      // 34b: aload 0
      // 34c: getfield a/gP.Z [La/L4;
      // 34f: aload 0
      // 350: getfield a/gP.t I
      // 353: aload 6
      // 355: aastore
      // 356: aload 0
      // 357: getfield a/gP.F [La/k_;
      // 35a: aload 0
      // 35b: getfield a/gP.t I
      // 35e: aload 9
      // 360: aastore
      // 361: aload 0
      // 362: getfield a/gP.P [F
      // 365: aload 0
      // 366: getfield a/gP.t I
      // 369: aload 0
      // 36a: getfield a/gP.C F
      // 36d: fastore
      // 36e: aload 0
      // 36f: getfield a/gP.S [F
      // 372: aload 0
      // 373: getfield a/gP.t I
      // 376: fload 18
      // 378: fastore
      // 379: aload 0
      // 37a: getfield a/gP.D [I
      // 37d: aload 0
      // 37e: getfield a/gP.t I
      // 381: aload 0
      // 382: getfield a/gP.W I
      // 385: iastore
      // 386: aload 0
      // 387: getfield a/gP.g [I
      // 38a: aload 0
      // 38b: getfield a/gP.t I
      // 38e: iload 3
      // 38f: iastore
      // 390: aload 0
      // 391: getfield a/gP.J [I
      // 394: aload 0
      // 395: getfield a/gP.t I
      // 398: aload 0
      // 399: getfield a/gP.s I
      // 39c: iastore
      // 39d: aload 0
      // 39e: dup
      // 39f: getfield a/gP.t I
      // 3a2: bipush 1
      // 3a3: iadd
      // 3a4: putfield a/gP.t I
      // 3a7: aload 0
      // 3a8: dup
      // 3a9: getfield a/gP.C F
      // 3ac: fload 17
      // 3ae: fadd
      // 3af: putfield a/gP.C F
      // 3b2: aload 0
      // 3b3: iload 8
      // 3b5: putfield a/gP.j I
      // 3b8: aload 0
      // 3b9: aload 6
      // 3bb: putfield a/gP.c La/L4;
      // 3be: return
      // 3bf: iload 21
      // 3c1: iload 20
      // 3c3: ixor
      // 3c4: sipush 9126
      // 3c7: ldc2_w 6466993759510895064
      // 3ca: lload 10
      // 3cc: lxor
      // 3cd: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: ixor
      // 3d3: tableswitch 37 0 5 -511 -283 -715 -573 -337 -511
      // 3f8: aconst_null
      // 3f9: athrow
      // try (96 -> 99): 100 java/lang/IllegalArgumentException
      // try (114 -> 123): 124 java/lang/IllegalArgumentException
      // try (129 -> 156): 159 java/lang/IllegalArgumentException
      // try (177 -> 185): 186 java/lang/IllegalArgumentException
      // try (232 -> 237): 238 java/lang/IllegalArgumentException
      // try (233 -> 245): 246 java/lang/IllegalArgumentException
      // try (242 -> 252): 253 java/lang/IllegalArgumentException
      // try (250 -> 258): 259 java/lang/IllegalArgumentException
      // try (283 -> 292): 293 java/lang/IllegalArgumentException
      // try (300 -> 324): 325 java/lang/IllegalArgumentException
      // try (302 -> 341): 341 java/lang/IllegalArgumentException
      // try (347 -> 365): 366 java/lang/IllegalArgumentException
      // try (357 -> 386): 387 java/lang/IllegalArgumentException
   }

   private double T(Object[] var1) {
      long var2 = (Long)var1[1];
      L4 var4 = (L4)var1[0];
      var2 = l ^ var2;
      AY[] var10000 = c<"b">((long)3093967641004693469L, var2);
      long var6 = c<"þ">(var4, 3091771825576588706L, var2);
      AY[] var5 = var10000;

      try {
         if (var4 == this.m && var6 == this.Y) {
            return this.f;
         }
      } catch (IllegalArgumentException var13) {
         throw c<"b">(var13, 3092672262764490275L, var2);
      }

      double var8 = 0.0;
      int var10 = b<"i">(18540, 4311647466966889110L ^ var2);

      label54: {
         while (true) {
            if (var10 <= b<"i">(28915, 6327972358543444529L ^ var2)) {
               if (var5 == null) {
                  break;
               }

               k_ var11 = c<"þ">(var4, var10, 3094995265000034126L, var2);

               label48: {
                  label47: {
                     label46: {
                        try {
                           var10000 = var5;
                           if (1L >= var2) {
                              break label48;
                           }

                           if (var5 == null) {
                              break label47;
                           }

                           if (var11 == null) {
                              break label46;
                           }
                        } catch (IllegalArgumentException var12) {
                           throw c<"b">(var12, 3092672262764490275L, var2);
                        }

                        var8 = Math.max(var8, c<"þ">(var11, 3092939260822298642L, var2));
                     }

                     var10++;
                  }

                  var10000 = var5;
               }

               if (var10000 != null) {
                  continue;
               }
            }

            this.m = var4;
            var16 = this;
            if (var2 < 1L) {
               break label54;
            }

            this.Y = var6;
            break;
         }

         var16 = this;
      }

      var16.f = var8;
      return this.f;
   }

   private void X(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.H = Arrays.copyOf(this.H, var2);
      this.Z = Arrays.copyOf(this.Z, var2);
      this.F = Arrays.copyOf(this.F, var2);
      this.P = Arrays.copyOf(this.P, var2);
      this.S = Arrays.copyOf(this.S, var2);
      this.D = Arrays.copyOf(this.D, var2);
      this.g = Arrays.copyOf(this.g, var2);
      this.J = Arrays.copyOf(this.J, var2);
   }

   private int b(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 2
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/util/List
      // 01c: astore 3
      // 01d: dup
      // 01e: bipush 1
      // 01f: aaload
      // 020: checkcast java/lang/Float
      // 023: invokevirtual java/lang/Float.floatValue ()F
      // 026: fstore 4
      // 028: pop
      // 029: getstatic a/gP.l J
      // 02c: lload 5
      // 02e: lxor
      // 02f: lstore 5
      // 031: lload 5
      // 033: dup2
      // 034: ldc2_w 110819440330845
      // 037: lxor
      // 038: lstore 7
      // 03a: dup2
      // 03b: ldc2_w 50130134203290
      // 03e: lxor
      // 03f: lstore 9
      // 041: pop2
      // 042: ldc2_w 6691163087964545513
      // 045: lload 5
      // 047: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: aload 0
      // 04d: getfield a/gP.t I
      // 050: bipush 1
      // 051: isub
      // 052: bipush 0
      // 053: invokestatic java/lang/Math.max (II)I
      // 056: istore 12
      // 058: astore 11
      // 05a: iload 12
      // 05c: ifle 0f0
      // 05f: aload 0
      // 060: aload 11
      // 062: lconst_1
      // 063: lload 5
      // 065: lcmp
      // 066: ifgt 09e
      // 069: ifnull 109
      // 06c: iload 12
      // 06e: aload 3
      // 06f: lload 9
      // 071: fload 4
      // 073: fload 2
      // 074: bipush 5
      // 075: anewarray 4
      // 078: dup_x1
      // 079: swap
      // 07a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 07d: bipush 4
      // 07e: swap
      // 07f: aastore
      // 080: dup_x1
      // 081: swap
      // 082: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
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
      // 093: bipush 1
      // 094: swap
      // 095: aastore
      // 096: dup_x1
      // 097: swap
      // 098: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09b: bipush 0
      // 09c: swap
      // 09d: aastore
      // 09e: ldc2_w 6685251080627376090
      // 0a1: lload 5
      // 0a3: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: lconst_0
      // 0a9: lload 5
      // 0ab: lcmp
      // 0ac: ifge 0f2
      // 0af: aload 11
      // 0b1: ifnull 0f2
      // 0b4: goto 0c2
      // 0b7: ldc2_w 6692159124164155415
      // 0ba: lload 5
      // 0bc: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: ifne 0f0
      // 0c5: goto 0d3
      // 0c8: ldc2_w 6692159124164155415
      // 0cb: lload 5
      // 0cd: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: iinc 12 -1
      // 0d6: aload 11
      // 0d8: ifnonnull 05a
      // 0db: lconst_1
      // 0dc: lload 5
      // 0de: lcmp
      // 0df: ifgt 112
      // 0e2: goto 0f0
      // 0e5: ldc2_w 6692159124164155415
      // 0e8: lload 5
      // 0ea: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: iload 12
      // 0f2: aload 11
      // 0f4: ifnull 10f
      // 0f7: ifle 112
      // 0fa: goto 108
      // 0fd: ldc2_w 6692159124164155415
      // 100: lload 5
      // 102: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 0
      // 109: getfield a/gP.g [I
      // 10c: iload 12
      // 10e: iaload
      // 10f: goto 113
      // 112: bipush 0
      // 113: istore 13
      // 115: aload 0
      // 116: iload 12
      // 118: aload 11
      // 11a: ifnull 145
      // 11d: ifle 148
      // 120: goto 12e
      // 123: ldc2_w 6692159124164155415
      // 126: lload 5
      // 128: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: aload 0
      // 12f: getfield a/gP.J [I
      // 132: iload 12
      // 134: bipush 1
      // 135: isub
      // 136: iaload
      // 137: goto 145
      // 13a: ldc2_w 6692159124164155415
      // 13d: lload 5
      // 13f: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: goto 149
      // 148: bipush 0
      // 149: putfield a/gP.s I
      // 14c: aload 0
      // 14d: iload 12
      // 14f: ifle 179
      // 152: aload 0
      // 153: iload 12
      // 155: bipush 1
      // 156: anewarray 4
      // 159: dup_x1
      // 15a: swap
      // 15b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15e: bipush 0
      // 15f: swap
      // 160: aastore
      // 161: ldc2_w 6691045687040073059
      // 164: lload 5
      // 166: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: goto 17a
      // 16e: ldc2_w 6692159124164155415
      // 171: lload 5
      // 173: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: fconst_0
      // 17a: putfield a/gP.C F
      // 17d: aload 11
      // 17f: aload 0
      // 180: iload 12
      // 182: putfield a/gP.t I
      // 185: aload 0
      // 186: sipush 16876
      // 189: ldc2_w 5252716118741536019
      // 18c: lload 5
      // 18e: lxor
      // 18f: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: putfield a/gP.j I
      // 197: aload 3
      // 198: aload 0
      // 199: getfield a/gP.s I
      // 19c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1a1: checkcast a/eS
      // 1a4: ldc2_w 6685415334502644044
      // 1a7: lload 5
      // 1a9: invokedynamic þ (Ljava/lang/Object;JJ)La/aO; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: astore 14
      // 1b0: aload 14
      // 1b2: sipush 12932
      // 1b5: ldc2_w 7108968533174599278
      // 1b8: lload 5
      // 1ba: lxor
      // 1bb: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ldc2_w 6690421379712726272
      // 1c3: lload 5
      // 1c5: invokedynamic þ (Ljava/lang/Object;IJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: istore 15
      // 1cc: ifnull 282
      // 1cf: iload 15
      // 1d1: lload 5
      // 1d3: ldc2_w 231871650175696836
      // 1d6: lcmp
      // 1d7: ifge 280
      // 1da: iflt 266
      // 1dd: goto 1eb
      // 1e0: ldc2_w 6692159124164155415
      // 1e3: lload 5
      // 1e5: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: athrow
      // 1eb: aload 0
      // 1ec: sipush 12932
      // 1ef: ldc2_w 7108968533174599278
      // 1f2: lload 5
      // 1f4: lxor
      // 1f5: lload 5
      // 1f7: ldc2_w 7286467385591714810
      // 1fa: lcmp
      // 1fb: ifgt 34b
      // 1fe: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: aload 14
      // 205: ldc2_w 6692332054577627382
      // 208: lload 5
      // 20a: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: iload 15
      // 211: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 216: checkcast a/L4
      // 219: lload 7
      // 21b: iload 13
      // 21d: fload 4
      // 21f: bipush 5
      // 220: anewarray 4
      // 223: dup_x1
      // 224: swap
      // 225: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 228: bipush 4
      // 229: swap
      // 22a: aastore
      // 22b: dup_x1
      // 22c: swap
      // 22d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 230: bipush 3
      // 231: swap
      // 232: aastore
      // 233: dup_x2
      // 234: dup_x2
      // 235: pop
      // 236: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 239: bipush 2
      // 23a: swap
      // 23b: aastore
      // 23c: dup_x1
      // 23d: swap
      // 23e: bipush 1
      // 23f: swap
      // 240: aastore
      // 241: dup_x1
      // 242: swap
      // 243: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 246: bipush 0
      // 247: swap
      // 248: aastore
      // 249: ldc2_w 6691515641056815557
      // 24c: lload 5
      // 24e: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: aload 11
      // 255: ifnonnull 339
      // 258: goto 266
      // 25b: ldc2_w 6692159124164155415
      // 25e: lload 5
      // 260: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: aload 14
      // 268: sipush 22985
      // 26b: ldc2_w 1479623618140525847
      // 26e: lload 5
      // 270: lxor
      // 271: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: ldc2_w 6690421379712726272
      // 279: lload 5
      // 27b: invokedynamic þ (Ljava/lang/Object;IJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: istore 15
      // 282: bipush 0
      // 283: istore 16
      // 285: iload 16
      // 287: bipush 3
      // 288: if_icmpge 339
      // 28b: iload 15
      // 28d: aload 11
      // 28f: lconst_1
      // 290: lload 5
      // 292: lcmp
      // 293: ifgt 29b
      // 296: ifnull 355
      // 299: aload 11
      // 29b: ifnull 355
      // 29e: goto 2ac
      // 2a1: ldc2_w 6692159124164155415
      // 2a4: lload 5
      // 2a6: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: athrow
      // 2ac: iflt 339
      // 2af: goto 2bd
      // 2b2: ldc2_w 6692159124164155415
      // 2b5: lload 5
      // 2b7: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: athrow
      // 2bd: aload 0
      // 2be: sipush 22985
      // 2c1: ldc2_w 1479623618140525847
      // 2c4: lload 5
      // 2c6: lxor
      // 2c7: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: aload 14
      // 2ce: ldc2_w 6692332054577627382
      // 2d1: lload 5
      // 2d3: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: iload 15
      // 2da: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 2df: checkcast a/L4
      // 2e2: lload 7
      // 2e4: iload 13
      // 2e6: fload 4
      // 2e8: bipush 5
      // 2e9: anewarray 4
      // 2ec: dup_x1
      // 2ed: swap
      // 2ee: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2f1: bipush 4
      // 2f2: swap
      // 2f3: aastore
      // 2f4: dup_x1
      // 2f5: swap
      // 2f6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2f9: bipush 3
      // 2fa: swap
      // 2fb: aastore
      // 2fc: dup_x2
      // 2fd: dup_x2
      // 2fe: pop
      // 2ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 302: bipush 2
      // 303: swap
      // 304: aastore
      // 305: dup_x1
      // 306: swap
      // 307: bipush 1
      // 308: swap
      // 309: aastore
      // 30a: dup_x1
      // 30b: swap
      // 30c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 30f: bipush 0
      // 310: swap
      // 311: aastore
      // 312: ldc2_w 6691515641056815557
      // 315: lload 5
      // 317: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: aload 11
      // 31e: iinc 16 1
      // 321: ifnonnull 285
      // 324: lload 5
      // 326: lconst_0
      // 327: lcmp
      // 328: iflt 353
      // 32b: goto 339
      // 32e: ldc2_w 6692159124164155415
      // 331: lload 5
      // 333: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: athrow
      // 339: aload 0
      // 33a: aload 0
      // 33b: getfield a/gP.C F
      // 33e: putfield a/gP.v F
      // 341: aload 0
      // 342: sipush 12946
      // 345: ldc2_w 8895345083608776258
      // 348: lload 5
      // 34a: lxor
      // 34b: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 350: putfield a/gP.w Z
      // 353: iload 13
      // 355: ireturn
      // try (52 -> 105): 106 java/lang/IllegalArgumentException
      // try (59 -> 111): 112 java/lang/IllegalArgumentException
      // try (110 -> 119): 124 java/lang/IllegalArgumentException
      // try (129 -> 132): 133 java/lang/IllegalArgumentException
      // try (144 -> 149): 150 java/lang/IllegalArgumentException
      // try (148 -> 160): 161 java/lang/IllegalArgumentException
      // try (167 -> 185): 185 java/lang/IllegalArgumentException
      // try (221 -> 228): 229 java/lang/IllegalArgumentException
      // try (222 -> 290): 291 java/lang/IllegalArgumentException
      // try (310 -> 319): 320 java/lang/IllegalArgumentException
      // try (317 -> 325): 326 java/lang/IllegalArgumentException
      // try (324 -> 384): 389 java/lang/IllegalArgumentException
   }

   private boolean D(Object[] param1) {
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
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 5
      // 021: dup
      // 022: bipush 4
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 4
      // 02c: pop
      // 02d: getstatic a/gP.l J
      // 030: lload 2
      // 031: lxor
      // 032: lstore 2
      // 033: lload 2
      // 034: dup2
      // 035: ldc2_w 45910498151416
      // 038: lxor
      // 039: lstore 8
      // 03b: dup2
      // 03c: ldc2_w 74416635759019
      // 03f: lxor
      // 040: dup2
      // 041: bipush 48
      // 043: lushr
      // 044: l2i
      // 045: istore 10
      // 047: dup2
      // 048: bipush 16
      // 04a: lshl
      // 04b: bipush 32
      // 04d: lushr
      // 04e: l2i
      // 04f: istore 11
      // 051: dup2
      // 052: bipush 48
      // 054: lshl
      // 055: bipush 48
      // 057: lushr
      // 058: l2i
      // 059: istore 12
      // 05b: pop2
      // 05c: dup2
      // 05d: ldc2_w 77895980495230
      // 060: lxor
      // 061: lstore 13
      // 063: pop2
      // 064: ldc2_w -7063066080003563320
      // 067: lload 2
      // 068: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: astore 15
      // 06f: aload 0
      // 070: aload 15
      // 072: ifnull 0c9
      // 075: iload 6
      // 077: iload 10
      // 079: i2c
      // 07a: iload 11
      // 07c: iload 12
      // 07e: bipush 4
      // 07f: anewarray 4
      // 082: dup_x1
      // 083: swap
      // 084: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 087: bipush 3
      // 088: swap
      // 089: aastore
      // 08a: dup_x1
      // 08b: swap
      // 08c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08f: bipush 2
      // 090: swap
      // 091: aastore
      // 092: dup_x1
      // 093: swap
      // 094: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 097: bipush 1
      // 098: swap
      // 099: aastore
      // 09a: dup_x1
      // 09b: swap
      // 09c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09f: bipush 0
      // 0a0: swap
      // 0a1: aastore
      // 0a2: ldc2_w -7063290930333266205
      // 0a5: lload 2
      // 0a6: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ifeq 199
      // 0ae: goto 0bb
      // 0b1: ldc2_w -7062091757011183306
      // 0b4: lload 2
      // 0b5: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 0
      // 0bc: goto 0c9
      // 0bf: ldc2_w -7062091757011183306
      // 0c2: lload 2
      // 0c3: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 15
      // 0cb: lload 2
      // 0cc: lconst_0
      // 0cd: lcmp
      // 0ce: iflt 12a
      // 0d1: ifnull 11c
      // 0d4: getfield a/gP.H [I
      // 0d7: iload 6
      // 0d9: bipush 1
      // 0da: isub
      // 0db: iaload
      // 0dc: lload 8
      // 0de: dup2_x1
      // 0df: pop2
      // 0e0: bipush 2
      // 0e1: anewarray 4
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e9: bipush 1
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x2
      // 0ed: dup_x2
      // 0ee: pop
      // 0ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f2: bipush 0
      // 0f3: swap
      // 0f4: aastore
      // 0f5: ldc2_w -7061844794495240743
      // 0f8: lload 2
      // 0f9: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ifne 199
      // 101: goto 10e
      // 104: ldc2_w -7062091757011183306
      // 107: lload 2
      // 108: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: aload 0
      // 10f: goto 11c
      // 112: ldc2_w -7062091757011183306
      // 115: lload 2
      // 116: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: iload 6
      // 11e: bipush 1
      // 11f: anewarray 4
      // 122: dup_x1
      // 123: swap
      // 124: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 127: bipush 0
      // 128: swap
      // 129: aastore
      // 12a: ldc2_w -7063221838876435390
      // 12d: lload 2
      // 12e: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: aload 1
      // 134: bipush 1
      // 135: aaload
      // 136: checkcast java/util/List
      // 139: aload 0
      // 13a: getfield a/gP.J [I
      // 13d: iload 6
      // 13f: bipush 1
      // 140: isub
      // 141: iaload
      // 142: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 147: checkcast a/eS
      // 14a: ldc2_w -7068849995882334099
      // 14d: lload 2
      // 14e: invokedynamic þ (Ljava/lang/Object;JJ)La/aO; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: lload 13
      // 155: dup2_x1
      // 156: pop2
      // 157: fload 5
      // 159: bipush 3
      // 15a: anewarray 4
      // 15d: dup_x1
      // 15e: swap
      // 15f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 162: bipush 2
      // 163: swap
      // 164: aastore
      // 165: dup_x1
      // 166: swap
      // 167: bipush 1
      // 168: swap
      // 169: aastore
      // 16a: dup_x2
      // 16b: dup_x2
      // 16c: pop
      // 16d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 170: bipush 0
      // 171: swap
      // 172: aastore
      // 173: ldc2_w -7063755819667210983
      // 176: lload 2
      // 177: invokedynamic b (Ljava/lang/Object;JJ)F bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: fadd
      // 17d: fload 4
      // 17f: fcmpg
      // 180: aload 15
      // 182: ifnull 196
      // 185: ifgt 199
      // 188: goto 195
      // 18b: ldc2_w -7062091757011183306
      // 18e: lload 2
      // 18f: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: bipush 1
      // 196: goto 19a
      // 199: bipush 0
      // 19a: ireturn
      // try (67 -> 105): 106 java/lang/IllegalArgumentException
      // try (70 -> 111): 112 java/lang/IllegalArgumentException
      // try (116 -> 149): 150 java/lang/IllegalArgumentException
      // try (122 -> 155): 156 java/lang/IllegalArgumentException
      // try (160 -> 220): 221 java/lang/IllegalArgumentException
   }

   private static float P(Object[] param0) {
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
      // 00f: checkcast a/aO
      // 012: astore 1
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 2
      // 01d: pop
      // 01e: getstatic a/gP.l J
      // 021: lload 2
      // 022: lxor
      // 023: lstore 2
      // 024: aload 1
      // 025: sipush 12932
      // 028: ldc2_w 7109013891289805962
      // 02b: lload 2
      // 02c: lxor
      // 02d: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ldc2_w 1602522269087498212
      // 035: lload 2
      // 036: invokedynamic þ (Ljava/lang/Object;IJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: istore 6
      // 03d: ldc2_w 1603178318717086477
      // 040: lload 2
      // 041: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: sipush 12932
      // 049: ldc2_w 7109013891289805962
      // 04c: lload 2
      // 04d: lxor
      // 04e: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: istore 7
      // 055: astore 5
      // 057: bipush 1
      // 058: istore 8
      // 05a: iload 6
      // 05c: aload 5
      // 05e: ifnull 09e
      // 061: ifge 09c
      // 064: goto 071
      // 067: ldc2_w 1601935712739513075
      // 06a: lload 2
      // 06b: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 1
      // 072: sipush 22985
      // 075: ldc2_w 1479650834372567027
      // 078: lload 2
      // 079: lxor
      // 07a: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w 1602522269087498212
      // 082: lload 2
      // 083: invokedynamic þ (Ljava/lang/Object;IJJ)I bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: istore 6
      // 08a: sipush 22985
      // 08d: ldc2_w 1479650834372567027
      // 090: lload 2
      // 091: lxor
      // 092: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: istore 7
      // 099: bipush 3
      // 09a: istore 8
      // 09c: iload 6
      // 09e: ifge 0af
      // 0a1: aconst_null
      // 0a2: goto 0ce
      // 0a5: ldc2_w 1601935712739513075
      // 0a8: lload 2
      // 0a9: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 1
      // 0b0: ldc2_w 1602045361107962386
      // 0b3: lload 2
      // 0b4: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: iload 6
      // 0bb: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0c0: checkcast a/L4
      // 0c3: iload 7
      // 0c5: ldc2_w 1595392236228047774
      // 0c8: lload 2
      // 0c9: invokedynamic þ (Ljava/lang/Object;IJJ)La/k_; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: astore 9
      // 0d0: aload 9
      // 0d2: aload 5
      // 0d4: ifnull 0f7
      // 0d7: ifnonnull 0f5
      // 0da: goto 0e7
      // 0dd: ldc2_w 1601935712739513075
      // 0e0: lload 2
      // 0e1: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: fconst_0
      // 0e8: goto 109
      // 0eb: ldc2_w 1601935712739513075
      // 0ee: lload 2
      // 0ef: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 9
      // 0f7: ldc2_w 1602167509513018562
      // 0fa: lload 2
      // 0fb: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: fload 4
      // 102: f2d
      // 103: dmul
      // 104: d2f
      // 105: iload 8
      // 107: i2f
      // 108: fmul
      // 109: freturn
      // try (45 -> 49): 50 java/lang/IllegalArgumentException
      // try (73 -> 76): 76 java/lang/IllegalArgumentException
      // try (92 -> 96): 97 java/lang/IllegalArgumentException
      // try (95 -> 103): 103 java/lang/IllegalArgumentException
   }

   private float z(Object[] var1) {
      int var2 = (Integer)var1[0];
      return this.P[var2] - this.S[var2];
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
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 3
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 3
      // 20: dup
      // 21: bipush 0
      // 22: aaload
      // 23: checkcast java/lang/Integer
      // 26: invokevirtual java/lang/Integer.intValue ()I
      // 29: istore 5
      // 2b: pop
      // 2c: iload 2
      // 2d: i2l
      // 2e: bipush 48
      // 30: lshl
      // 31: iload 3
      // 32: i2l
      // 33: bipush 32
      // 35: lshl
      // 36: bipush 16
      // 38: lushr
      // 39: lor
      // 3a: iload 4
      // 3c: i2l
      // 3d: bipush 48
      // 3f: lshl
      // 40: bipush 48
      // 42: lushr
      // 43: lor
      // 44: getstatic a/gP.l J
      // 47: lxor
      // 48: lstore 6
      // 4a: ldc2_w -1230987546404482088
      // 4d: lload 6
      // 4f: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: astore 8
      // 56: iload 5
      // 58: aload 8
      // 5a: ifnull b1
      // 5d: ifeq a2
      // 60: goto 6e
      // 63: ldc2_w -1229978036887803354
      // 66: lload 6
      // 68: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: getfield a/gP.g [I
      // 72: iload 5
      // 74: iaload
      // 75: aload 8
      // 77: ifnull b1
      // 7a: goto 88
      // 7d: ldc2_w -1229978036887803354
      // 80: lload 6
      // 82: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: aload 0
      // 89: getfield a/gP.g [I
      // 8c: iload 5
      // 8e: bipush 1
      // 8f: isub
      // 90: iaload
      // 91: if_icmpeq b4
      // 94: goto a2
      // 97: ldc2_w -1229978036887803354
      // 9a: lload 6
      // 9c: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: bipush 1
      // a3: goto b1
      // a6: ldc2_w -1229978036887803354
      // a9: lload 6
      // ab: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: goto b5
      // b4: bipush 0
      // b5: ireturn
      // try (51 -> 55): 56 java/lang/IllegalArgumentException
      // try (54 -> 66): 67 java/lang/IllegalArgumentException
      // try (60 -> 78): 79 java/lang/IllegalArgumentException
      // try (71 -> 84): 85 java/lang/IllegalArgumentException
   }

   private static boolean u(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 3
      // 15: pop
      // 16: getstatic a/gP.l J
      // 19: lload 1
      // 1a: lxor
      // 1b: lstore 1
      // 1c: ldc2_w 6872423857861894765
      // 1f: lload 1
      // 20: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 4
      // 27: iload 3
      // 28: aload 4
      // 2a: ifnull 5b
      // 2d: invokestatic java/lang/Character.getType (I)I
      // 30: sipush 25466
      // 33: ldc2_w 9034507415207242785
      // 36: lload 1
      // 37: lxor
      // 38: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: if_icmpne 5e
      // 40: goto 4d
      // 43: ldc2_w 6871185929099516819
      // 46: lload 1
      // 47: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: bipush 1
      // 4e: goto 5b
      // 51: ldc2_w 6871185929099516819
      // 54: lload 1
      // 55: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: goto 5f
      // 5e: bipush 0
      // 5f: ireturn
      // try (22 -> 32): 33 java/lang/IllegalArgumentException
      // try (25 -> 38): 39 java/lang/IllegalArgumentException
   }

   private static boolean L(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 3
      // 15: pop
      // 16: getstatic a/gP.l J
      // 19: lload 1
      // 1a: lxor
      // 1b: lstore 1
      // 1c: lload 1
      // 1d: dup2
      // 1e: ldc2_w 113302850055165
      // 21: lxor
      // 22: lstore 4
      // 24: pop2
      // 25: ldc2_w 3222832640615600523
      // 28: lload 1
      // 29: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: astore 6
      // 30: iload 3
      // 31: aload 6
      // 33: ifnull dd
      // 36: lload 4
      // 38: bipush 2
      // 39: anewarray 4
      // 3c: dup_x2
      // 3d: dup_x2
      // 3e: pop
      // 3f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 42: bipush 1
      // 43: swap
      // 44: aastore
      // 45: dup_x1
      // 46: swap
      // 47: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4a: bipush 0
      // 4b: swap
      // 4c: aastore
      // 4d: ldc2_w 3222498851396989495
      // 50: lload 1
      // 51: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: lload 1
      // 57: lconst_1
      // 58: lcmp
      // 59: iflt d0
      // 5c: ifne cf
      // 5f: goto 6c
      // 62: ldc2_w 3223828646746253429
      // 65: lload 1
      // 66: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: iload 3
      // 6d: aload 6
      // 6f: ifnull dd
      // 72: goto 7f
      // 75: ldc2_w 3223828646746253429
      // 78: lload 1
      // 79: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: sipush 8451
      // 82: ldc2_w 8092561621014404486
      // 85: lload 1
      // 86: lxor
      // 87: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: if_icmpeq cf
      // 8f: goto 9c
      // 92: ldc2_w 3223828646746253429
      // 95: lload 1
      // 96: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: iload 3
      // 9d: aload 6
      // 9f: ifnull dd
      // a2: goto af
      // a5: ldc2_w 3223828646746253429
      // a8: lload 1
      // a9: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: invokestatic java/lang/Character.getType (I)I
      // b2: sipush 4280
      // b5: ldc2_w 2064762265071774782
      // b8: lload 1
      // b9: lxor
      // ba: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: if_icmpne e0
      // c2: goto cf
      // c5: ldc2_w 3223828646746253429
      // c8: lload 1
      // c9: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: athrow
      // cf: bipush 1
      // d0: goto dd
      // d3: ldc2_w 3223828646746253429
      // d6: lload 1
      // d7: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: athrow
      // dd: goto e1
      // e0: bipush 0
      // e1: ireturn
      // try (28 -> 55): 56 java/lang/IllegalArgumentException
      // try (31 -> 63): 64 java/lang/IllegalArgumentException
      // try (60 -> 74): 75 java/lang/IllegalArgumentException
      // try (68 -> 82): 83 java/lang/IllegalArgumentException
      // try (79 -> 94): 95 java/lang/IllegalArgumentException
      // try (87 -> 100): 101 java/lang/IllegalArgumentException
   }

   private static boolean e(Object[] param0) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 1
      // 015: pop
      // 016: getstatic a/gP.l J
      // 019: lload 1
      // 01a: lxor
      // 01b: lstore 1
      // 01c: ldc2_w -4755875838765252403
      // 01f: lload 1
      // 020: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: astore 4
      // 027: iload 3
      // 028: aload 4
      // 02a: ifnull 118
      // 02d: sipush 305
      // 030: ldc2_w 4934726554972712154
      // 033: lload 1
      // 034: lxor
      // 035: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: if_icmpeq 10a
      // 03d: goto 04a
      // 040: ldc2_w -4757166544076900045
      // 043: lload 1
      // 044: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: iload 3
      // 04b: aload 4
      // 04d: ifnull 118
      // 050: goto 05d
      // 053: ldc2_w -4757166544076900045
      // 056: lload 1
      // 057: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: sipush 12694
      // 060: ldc2_w 6806303503478250572
      // 063: lload 1
      // 064: lxor
      // 065: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: if_icmpeq 10a
      // 06d: goto 07a
      // 070: ldc2_w -4757166544076900045
      // 073: lload 1
      // 074: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: iload 3
      // 07b: aload 4
      // 07d: ifnull 118
      // 080: goto 08d
      // 083: ldc2_w -4757166544076900045
      // 086: lload 1
      // 087: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: sipush 23128
      // 090: ldc2_w 792975131409561520
      // 093: lload 1
      // 094: lxor
      // 095: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: if_icmpeq 10a
      // 09d: goto 0aa
      // 0a0: ldc2_w -4757166544076900045
      // 0a3: lload 1
      // 0a4: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: iload 3
      // 0ab: aload 4
      // 0ad: ifnull 118
      // 0b0: goto 0bd
      // 0b3: ldc2_w -4757166544076900045
      // 0b6: lload 1
      // 0b7: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: sipush 8460
      // 0c0: ldc2_w 8428624156613102793
      // 0c3: lload 1
      // 0c4: lxor
      // 0c5: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: if_icmpeq 10a
      // 0cd: goto 0da
      // 0d0: ldc2_w -4757166544076900045
      // 0d3: lload 1
      // 0d4: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: iload 3
      // 0db: aload 4
      // 0dd: ifnull 118
      // 0e0: goto 0ed
      // 0e3: ldc2_w -4757166544076900045
      // 0e6: lload 1
      // 0e7: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: sipush 25749
      // 0f0: ldc2_w 8624864112379267416
      // 0f3: lload 1
      // 0f4: lxor
      // 0f5: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: if_icmpne 11b
      // 0fd: goto 10a
      // 100: ldc2_w -4757166544076900045
      // 103: lload 1
      // 104: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: bipush 1
      // 10b: goto 118
      // 10e: ldc2_w -4757166544076900045
      // 111: lload 1
      // 112: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: goto 11c
      // 11b: bipush 0
      // 11c: ireturn
      // try (22 -> 31): 32 java/lang/IllegalArgumentException
      // try (25 -> 39): 40 java/lang/IllegalArgumentException
      // try (36 -> 50): 51 java/lang/IllegalArgumentException
      // try (44 -> 58): 59 java/lang/IllegalArgumentException
      // try (55 -> 69): 70 java/lang/IllegalArgumentException
      // try (63 -> 77): 78 java/lang/IllegalArgumentException
      // try (74 -> 88): 89 java/lang/IllegalArgumentException
      // try (82 -> 96): 97 java/lang/IllegalArgumentException
      // try (93 -> 107): 108 java/lang/IllegalArgumentException
      // try (101 -> 113): 114 java/lang/IllegalArgumentException
   }

   private static boolean i(Object[] param0) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 1
      // 015: dup
      // 016: bipush 2
      // 017: aaload
      // 018: checkcast java/lang/Integer
      // 01b: invokevirtual java/lang/Integer.intValue ()I
      // 01e: istore 3
      // 01f: dup
      // 020: bipush 3
      // 021: aaload
      // 022: checkcast java/lang/Integer
      // 025: invokevirtual java/lang/Integer.intValue ()I
      // 028: istore 4
      // 02a: pop
      // 02b: iload 2
      // 02c: i2l
      // 02d: bipush 32
      // 02f: lshl
      // 030: iload 1
      // 031: i2l
      // 032: bipush 40
      // 034: lshl
      // 035: bipush 32
      // 037: lushr
      // 038: lor
      // 039: iload 3
      // 03a: i2l
      // 03b: bipush 56
      // 03d: lshl
      // 03e: bipush 56
      // 040: lushr
      // 041: lor
      // 042: getstatic a/gP.l J
      // 045: lxor
      // 046: lstore 5
      // 048: ldc2_w 6092189614439719
      // 04b: lload 5
      // 04d: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 7
      // 054: iload 4
      // 056: aload 7
      // 058: ifnull 231
      // 05b: sipush 22204
      // 05e: ldc2_w 1100793350721111680
      // 061: lload 5
      // 063: lxor
      // 064: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: if_icmpeq 222
      // 06c: goto 07a
      // 06f: ldc2_w 4854295211787481
      // 072: lload 5
      // 074: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: iload 4
      // 07c: aload 7
      // 07e: ifnull 231
      // 081: goto 08f
      // 084: ldc2_w 4854295211787481
      // 087: lload 5
      // 089: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: sipush 8451
      // 092: ldc2_w 8092656326799782186
      // 095: lload 5
      // 097: lxor
      // 098: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: if_icmpeq 222
      // 0a0: goto 0ae
      // 0a3: ldc2_w 4854295211787481
      // 0a6: lload 5
      // 0a8: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: iload 4
      // 0b0: aload 7
      // 0b2: ifnull 231
      // 0b5: goto 0c3
      // 0b8: ldc2_w 4854295211787481
      // 0bb: lload 5
      // 0bd: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: sipush 7454
      // 0c6: ldc2_w 2421701719589047588
      // 0c9: lload 5
      // 0cb: lxor
      // 0cc: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: if_icmpeq 222
      // 0d4: goto 0e2
      // 0d7: ldc2_w 4854295211787481
      // 0da: lload 5
      // 0dc: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: iload 4
      // 0e4: iload 2
      // 0e5: iflt 15e
      // 0e8: aload 7
      // 0ea: ifnull 15e
      // 0ed: goto 0fb
      // 0f0: ldc2_w 4854295211787481
      // 0f3: lload 5
      // 0f5: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: sipush 18613
      // 0fe: ldc2_w 7270991981689837742
      // 101: lload 5
      // 103: lxor
      // 104: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: if_icmplt 14e
      // 10c: goto 11a
      // 10f: ldc2_w 4854295211787481
      // 112: lload 5
      // 114: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: iload 4
      // 11c: aload 7
      // 11e: ifnull 231
      // 121: goto 12f
      // 124: ldc2_w 4854295211787481
      // 127: lload 5
      // 129: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: sipush 19595
      // 132: ldc2_w 717598176235527313
      // 135: lload 5
      // 137: lxor
      // 138: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: if_icmple 222
      // 140: goto 14e
      // 143: ldc2_w 4854295211787481
      // 146: lload 5
      // 148: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: iload 4
      // 150: goto 15e
      // 153: ldc2_w 4854295211787481
      // 156: lload 5
      // 158: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: aload 7
      // 160: iload 2
      // 161: iflt 1cc
      // 164: ifnull 1ca
      // 167: sipush 10661
      // 16a: ldc2_w 628173593778223491
      // 16d: lload 5
      // 16f: lxor
      // 170: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: if_icmplt 1ba
      // 178: goto 186
      // 17b: ldc2_w 4854295211787481
      // 17e: lload 5
      // 180: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: iload 4
      // 188: aload 7
      // 18a: ifnull 231
      // 18d: goto 19b
      // 190: ldc2_w 4854295211787481
      // 193: lload 5
      // 195: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: sipush 27658
      // 19e: ldc2_w 8857977734785907745
      // 1a1: lload 5
      // 1a3: lxor
      // 1a4: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: if_icmple 222
      // 1ac: goto 1ba
      // 1af: ldc2_w 4854295211787481
      // 1b2: lload 5
      // 1b4: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: athrow
      // 1ba: iload 4
      // 1bc: goto 1ca
      // 1bf: ldc2_w 4854295211787481
      // 1c2: lload 5
      // 1c4: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: athrow
      // 1ca: aload 7
      // 1cc: ifnull 231
      // 1cf: sipush 11612
      // 1d2: ldc2_w 709102941299768697
      // 1d5: lload 5
      // 1d7: lxor
      // 1d8: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: if_icmpeq 222
      // 1e0: goto 1ee
      // 1e3: ldc2_w 4854295211787481
      // 1e6: lload 5
      // 1e8: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: iload 4
      // 1f0: aload 7
      // 1f2: ifnull 231
      // 1f5: goto 203
      // 1f8: ldc2_w 4854295211787481
      // 1fb: lload 5
      // 1fd: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: sipush 8742
      // 206: ldc2_w 3407695637729833482
      // 209: lload 5
      // 20b: lxor
      // 20c: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: if_icmpne 234
      // 214: goto 222
      // 217: ldc2_w 4854295211787481
      // 21a: lload 5
      // 21c: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: bipush 1
      // 223: goto 231
      // 226: ldc2_w 4854295211787481
      // 229: lload 5
      // 22b: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: athrow
      // 231: goto 235
      // 234: bipush 0
      // 235: ireturn
      // try (51 -> 60): 61 java/lang/IllegalArgumentException
      // try (54 -> 68): 69 java/lang/IllegalArgumentException
      // try (65 -> 79): 80 java/lang/IllegalArgumentException
      // try (73 -> 87): 88 java/lang/IllegalArgumentException
      // try (84 -> 98): 99 java/lang/IllegalArgumentException
      // try (92 -> 108): 109 java/lang/IllegalArgumentException
      // try (103 -> 119): 120 java/lang/IllegalArgumentException
      // try (113 -> 127): 128 java/lang/IllegalArgumentException
      // try (124 -> 138): 139 java/lang/IllegalArgumentException
      // try (132 -> 144): 145 java/lang/IllegalArgumentException
      // try (149 -> 159): 160 java/lang/IllegalArgumentException
      // try (153 -> 167): 168 java/lang/IllegalArgumentException
      // try (164 -> 178): 179 java/lang/IllegalArgumentException
      // try (172 -> 184): 185 java/lang/IllegalArgumentException
      // try (189 -> 197): 198 java/lang/IllegalArgumentException
      // try (191 -> 205): 206 java/lang/IllegalArgumentException
      // try (202 -> 216): 217 java/lang/IllegalArgumentException
      // try (210 -> 222): 223 java/lang/IllegalArgumentException
   }

   private static boolean a(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 1
      // 15: pop
      // 16: getstatic a/gP.l J
      // 19: lload 2
      // 1a: lxor
      // 1b: lstore 2
      // 1c: ldc2_w 3736446176758812392
      // 1f: lload 2
      // 20: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 4
      // 27: iload 1
      // 28: aload 4
      // 2a: ifnull e8
      // 2d: sipush 6753
      // 30: ldc2_w 1583958720443054524
      // 33: lload 2
      // 34: lxor
      // 35: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: if_icmpeq da
      // 3d: goto 4a
      // 40: ldc2_w 3737455684132271894
      // 43: lload 2
      // 44: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: iload 1
      // 4b: aload 4
      // 4d: ifnull e8
      // 50: goto 5d
      // 53: ldc2_w 3737455684132271894
      // 56: lload 2
      // 57: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: sipush 1066
      // 60: ldc2_w 1424388264713152480
      // 63: lload 2
      // 64: lxor
      // 65: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: if_icmpeq da
      // 6d: goto 7a
      // 70: ldc2_w 3737455684132271894
      // 73: lload 2
      // 74: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: iload 1
      // 7b: aload 4
      // 7d: ifnull e8
      // 80: goto 8d
      // 83: ldc2_w 3737455684132271894
      // 86: lload 2
      // 87: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: sipush 21535
      // 90: ldc2_w 7586452614692616140
      // 93: lload 2
      // 94: lxor
      // 95: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: if_icmpeq da
      // 9d: goto aa
      // a0: ldc2_w 3737455684132271894
      // a3: lload 2
      // a4: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: iload 1
      // ab: aload 4
      // ad: ifnull e8
      // b0: goto bd
      // b3: ldc2_w 3737455684132271894
      // b6: lload 2
      // b7: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: sipush 21924
      // c0: ldc2_w 9199143222887265901
      // c3: lload 2
      // c4: lxor
      // c5: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: if_icmpne eb
      // cd: goto da
      // d0: ldc2_w 3737455684132271894
      // d3: lload 2
      // d4: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: athrow
      // da: bipush 1
      // db: goto e8
      // de: ldc2_w 3737455684132271894
      // e1: lload 2
      // e2: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7: athrow
      // e8: goto ec
      // eb: bipush 0
      // ec: ireturn
      // try (22 -> 31): 32 java/lang/IllegalArgumentException
      // try (25 -> 39): 40 java/lang/IllegalArgumentException
      // try (36 -> 50): 51 java/lang/IllegalArgumentException
      // try (44 -> 58): 59 java/lang/IllegalArgumentException
      // try (55 -> 69): 70 java/lang/IllegalArgumentException
      // try (63 -> 77): 78 java/lang/IllegalArgumentException
      // try (74 -> 88): 89 java/lang/IllegalArgumentException
      // try (82 -> 94): 95 java/lang/IllegalArgumentException
   }

   private static boolean t(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 2
      // 15: pop
      // 16: getstatic a/gP.l J
      // 19: lload 2
      // 1a: lxor
      // 1b: lstore 2
      // 1c: ldc2_w -3486177504829853012
      // 1f: lload 2
      // 20: invokedynamic b (JJ)[La/AY; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 4
      // 27: iload 1
      // 28: aload 4
      // 2a: ifnull 58
      // 2d: sipush 18540
      // 30: ldc2_w 4311752080089798631
      // 33: lload 2
      // 34: lxor
      // 35: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: if_icmplt 8b
      // 3d: goto 4a
      // 40: ldc2_w -3487468212293203118
      // 43: lload 2
      // 44: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: iload 1
      // 4b: goto 58
      // 4e: ldc2_w -3487468212293203118
      // 51: lload 2
      // 52: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 4
      // 5a: ifnull 88
      // 5d: sipush 28915
      // 60: ldc2_w 6327872485051264832
      // 63: lload 2
      // 64: lxor
      // 65: invokedynamic i (IJ)I bsm=a/gP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: if_icmpgt 8b
      // 6d: goto 7a
      // 70: ldc2_w -3487468212293203118
      // 73: lload 2
      // 74: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: bipush 1
      // 7b: goto 88
      // 7e: ldc2_w -3487468212293203118
      // 81: lload 2
      // 82: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/gP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: goto 8c
      // 8b: bipush 0
      // 8c: ireturn
      // try (22 -> 31): 32 java/lang/IllegalArgumentException
      // try (25 -> 37): 38 java/lang/IllegalArgumentException
      // try (42 -> 50): 51 java/lang/IllegalArgumentException
      // try (44 -> 56): 57 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var11 = l ^ 7902634383575L;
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
      String var17 = "ùéa×»Äbé\u0081µêúó\u0082\u0098ÁP°]Úz\u0084çg\u00016Ç¯,Q\u0006æ\u0019mÈ\t\u0097yjoÆìk\u0095fO|\u0096Y\u0012UEÙ³ïW±\u0000\u001d¬!Z+û6\u0017m}%Îã\u0081é¬Îj0(ÄÃÐ-¥IOÊ%O\u0000t\u009a\u0093rù\u008c\u0083ß";
      int var19 = "ùéa×»Äbé\u0081µêúó\u0082\u0098ÁP°]Úz\u0084çg\u00016Ç¯,Q\u0006æ\u0019mÈ\t\u0097yjoÆìk\u0095fO|\u0096Y\u0012UEÙ³ïW±\u0000\u001d¬!Z+û6\u0017m}%Îã\u0081é¬Îj0(ÄÃÐ-¥IOÊ%O\u0000t\u009a\u0093rù\u008c\u0083ß"
         .length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var32 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var32;
         if ((var15 += var16) >= var19) {
            o = var20;
            r = new ConcurrentHashMap();
            cb = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[60];
            int var3 = 0;
            String var4 = "¨'U\u0086/\u0089a\u001a\u0096\u0007-É×¦LÙC¼f3Z\u0084Ö»öV\u0007\u008f§¯OÀòwÞÊªò]#\u008bê%\u000e\u008e\u0082\u0090@Ìä¾Nõ±.ÜÕÜY¿²\u008cZ\u009edAd\\\u0087D*ª\u001f\u000eB÷³ìS>$\u00108è\u008døzEu±ýú$¾ê\u0096´ã>Îg$\u009a\u008f³\u009bJOi\u000b\u008fÔ<H=\u009fô\t\u0093\u001e\u0016Å¡×¶\u0018$³\u0085n0\u0091¸$ò¢\u009d| Í¡\u0082\u0097D\u008dÕ\u00adõÝFÒ_\u00adwq\u000bìÞn9Ä\u0089)½\u0019¹Í\u00160¾\u001e2\u009f\u0083h\u001b=ã2x¸\u0002\u0081h¶QwØx\u0017;*¸\u0099~A\rÇ¶w\u0000R\u008d\u001a²''-äX`Ï40$IäÎv(\u009b\u000b/G\u009cü\u009aµ-\u008dªÄPíø¨^èZÆõ?>ì²=P±Å%d]X|àTfîc\u0017¹HÑ(A×g^Úûq!\u0012ã}§Â\u009eì;ß·»)H½)Mé\u000b\u009bß-9áT\u0005u\u0019ÂÝÕ#\b\u0017\"Ê¯¯·¿xý\u00149ú8^\u0099¶5\b \u009f\u0097wP5L\u0002\u001a\u0004\u009bß{%:ÞD\u0088 ÐÐ«\u009fÍA51\u0080ã\u0098]îû\u001cH\u009f³Ó\u0088¾q³Þ<:g\núþ\u0096\u0000\r\u0007¡£#C0ÖS\u00184 #\u0003º½½A0ã\u0006GÝö\u0089êÅ+\u0087\u0015ÝrEÃ\u001f÷ã\u0084Â0t\u0081¢Ö9\u0088!L\u009eÄ\u008a\u008bÔ½õ\u00adYºÛºj\u0017\u008e\u0094é\u008aR\u008d\r:³»ù!öÎÈ\u0090×\u0084ÞêÃ]¸®\bnºÊ\u0019";
            int var5 = "¨'U\u0086/\u0089a\u001a\u0096\u0007-É×¦LÙC¼f3Z\u0084Ö»öV\u0007\u008f§¯OÀòwÞÊªò]#\u008bê%\u000e\u008e\u0082\u0090@Ìä¾Nõ±.ÜÕÜY¿²\u008cZ\u009edAd\\\u0087D*ª\u001f\u000eB÷³ìS>$\u00108è\u008døzEu±ýú$¾ê\u0096´ã>Îg$\u009a\u008f³\u009bJOi\u000b\u008fÔ<H=\u009fô\t\u0093\u001e\u0016Å¡×¶\u0018$³\u0085n0\u0091¸$ò¢\u009d| Í¡\u0082\u0097D\u008dÕ\u00adõÝFÒ_\u00adwq\u000bìÞn9Ä\u0089)½\u0019¹Í\u00160¾\u001e2\u009f\u0083h\u001b=ã2x¸\u0002\u0081h¶QwØx\u0017;*¸\u0099~A\rÇ¶w\u0000R\u008d\u001a²''-äX`Ï40$IäÎv(\u009b\u000b/G\u009cü\u009aµ-\u008dªÄPíø¨^èZÆõ?>ì²=P±Å%d]X|àTfîc\u0017¹HÑ(A×g^Úûq!\u0012ã}§Â\u009eì;ß·»)H½)Mé\u000b\u009bß-9áT\u0005u\u0019ÂÝÕ#\b\u0017\"Ê¯¯·¿xý\u00149ú8^\u0099¶5\b \u009f\u0097wP5L\u0002\u001a\u0004\u009bß{%:ÞD\u0088 ÐÐ«\u009fÍA51\u0080ã\u0098]îû\u001cH\u009f³Ó\u0088¾q³Þ<:g\núþ\u0096\u0000\r\u0007¡£#C0ÖS\u00184 #\u0003º½½A0ã\u0006GÝö\u0089êÅ+\u0087\u0015ÝrEÃ\u001f÷ã\u0084Â0t\u0081¢Ö9\u0088!L\u009eÄ\u008a\u008bÔ½õ\u00adYºÛºj\u0017\u008e\u0094é\u008aR\u008d\r:³»ù!öÎÈ\u0090×\u0084ÞêÃ]¸®\bnºÊ\u0019"
               .length();
            byte var2 = 0;

            label47:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var26 = var6;
               var10001 = var3++;
               long var35 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var38 = -1;

               while (true) {
                  long var8 = var35;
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
                  long var40 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var38) {
                     case 0:
                        var26[var10001] = var40;
                        if (var2 >= var5) {
                           ab = var6;
                           bb = new ConcurrentHashMap();
                           d = b<"i">(23546, var11 ^ 3714902151470885280L);
                           z = b<"i">(27692, var11 ^ 5875175170264309353L);
                           T = b<"i">(19642, var11 ^ 4483046157314866906L);
                           A = b<"i">(15913, var11 ^ 5506920496146467914L);
                           x = b<"i">(16463, var11 ^ 6347289324560986665L);
                           E = b<"i">(9800, var11 ^ 6503576083184145409L);

                           label36: {
                              try {
                                 if (!gP.class.desiredAssertionStatus()) {
                                    var27 = true;
                                    break label36;
                                 }
                              } catch (IllegalArgumentException var22) {
                                 throw a(var22);
                              }

                              var27 = false;
                           }

                           b = var27;
                           return;
                        }
                        break;
                     default:
                        var26[var10001] = var40;
                        if (var2 < var5) {
                           continue label47;
                        }

                        var4 = "\u009e\u00adÌ\u0083éd}Ï\u0083à\u0015_\t@È\u0006";
                        var5 = "\u009e\u00adÌ\u0083éd}Ï\u0083à\u0015_\t@È\u0006".length();
                        var2 = 0;
                  }

                  byte var31 = var2;
                  var2 += 8;
                  var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                  var26 = var6;
                  var10001 = var3++;
                  var35 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18281;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = r.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])R.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            R.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/gP", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = o[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = r.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/gP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20495;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = bb.get(var14);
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
      long var5 = ab[var3];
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
      Object[] var9 = (Object[])cb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            cb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/gP", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = bb.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/gP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (eb[var4] != null) {
         return var4;
      }

      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 35;
         case 1 -> 16;
         case 2 -> 13;
         case 3 -> 51;
         case 4 -> 40;
         case 5 -> 46;
         case 6 -> 0;
         case 7 -> 27;
         case 8 -> 53;
         case 9 -> 10;
         case 10 -> 49;
         case 11 -> 28;
         case 12 -> 17;
         case 13 -> 61;
         case 14 -> 23;
         case 15 -> 32;
         case 16 -> 4;
         case 17 -> 60;
         case 18 -> 19;
         case 19 -> 21;
         case 20 -> 25;
         case 21 -> 33;
         case 22 -> 3;
         case 23 -> 24;
         case 24 -> 52;
         case 25 -> 63;
         case 26 -> 20;
         case 27 -> 56;
         case 28 -> 39;
         case 29 -> 34;
         case 30 -> 29;
         case 31 -> 12;
         case 32 -> 44;
         case 33 -> 11;
         case 34 -> 2;
         case 35 -> 1;
         case 36 -> 14;
         case 37 -> 47;
         case 38 -> 37;
         case 39 -> 55;
         case 40 -> 18;
         case 41 -> 30;
         case 42 -> 7;
         case 43 -> 59;
         case 44 -> 48;
         case 45 -> 42;
         case 46 -> 9;
         case 47 -> 41;
         case 48 -> 45;
         case 49 -> 8;
         case 50 -> 22;
         case 51 -> 5;
         case 52 -> 26;
         case 53 -> 15;
         case 54 -> 62;
         case 55 -> 31;
         case 56 -> 50;
         case 57 -> 58;
         case 58 -> 43;
         case 59 -> 57;
         case 60 -> 36;
         case 61 -> 54;
         case 62 -> 38;
         default -> 6;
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

      eb[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      db[0] = "\u000e\u0010Q;";
      db[1] = "XB\u0004\u0013b'SM\u0015\\\u0005'^F\u0015\u0013 \n@D\u0007\u001f)%Ff\n\u0011);FJ\u001d\u001c";
      db[2] = "\u001dH4V";
      db[3] = "zdWe-]\u001a";
      db[4] = "\u0016G}Y";
      db[5] = int.class;
      eb[5] = "java/lang/Integer";
      db[6] = "xU\u0004Nh \ru\u000fAyol{\u0004J}5\u0018";
      db[7] = void.class;
      eb[7] = "java/lang/Void";
      db[8] = "Y\u00049`\u000b\\G\f#/i@@\u0011";
      db[9] = "0U\u0012T\u0016REu\u0019[\u0007\u001d${\u0012P\u0003GP";
      db[10] = boolean.class;
      eb[10] = "java/lang/Boolean";
      db[11] = "d\u000fc=";
      db[12] = double.class;
      eb[12] = "java/lang/Double";
      db[13] = "P=6em\u0012%\u001d=j|]D\u00136ax\u00070";
      db[14] = "j\u0012)\u000ejJ\u001f2\"\u0001{\u0005~<)\n\u007f_\n";
      db[15] = "_vB;";
      db[16] = "~r-\u0010\f\u0003\u000bR&\u001f\u001dLj\\-\u0014\u0019\u0016\u001e";
      db[17] = "=\u001bS\u001c";
      db[18] = "\u000e\u001cY ";
      db[19] = long.class;
      eb[19] = "java/lang/Long";
      db[20] = "W\tn(9[\")e'(\u0014C'n,,N7";
      db[21] = "9~(z";
      db[22] = "$ut:O0QU\u007f5^\u007f0[t>Z%D";
      db[23] = "\u000e'";
      db[24] = "\t\u001dQx;V\u0002\u0012@7ZX\t\u0019Dm";
      db[25] = "\u0017IA\u0011^Ew";
      db[26] = "\u000bffxg ~Fmwvo\u001fHf|r5k";
      db[27] = ":\u000eY4eHO.R;t\u0007. Y0p]Z";
      db[28] = float.class;
      eb[28] = "java/lang/Float";
      db[29] = "\u001e\u000f;\f!\u0019k/0\u00030V\n!;\b4\f~";
      db[30] = "p8\r\n";
      db[31] = "\u0003G3q\u0018\nvg8~\tE\u0017i3u\r\u001fc";
      db[32] = "\u0016\u0016qq[";
      db[33] = "\u0002=";
      db[34] = "eRU3C3\u0010r^<R|q|U7V&\u0005";
      db[35] = "n\u0019\u0015.\u0012\u001f\u001b9\u001e!\u0003Pz7\u0015*\u0007\n\u000e";
      db[36] = "0\u0015`>\u0001\u0010E5k1\u0010_$;`:\u0014\u0005P";
      db[37] = ".HmAu<[hfNds:fmE`)N";
      db[38] = "%\u001diTefP=b[t)13iPpsE";
      db[39] = "\u000f5<Fh(z\u00157Iyg\u001b\u001b<B}=o";
      db[40] = "pZr/Xf\u0005zy I)dtr+Ms\u0010";
      db[41] = "D\u00009\u000eT}1 2\u0001E2P.9\nAh$";
      db[42] = "gY";
      db[43] = "\u001a#B}\u0005Ao\u0003Ir\u0014\u000e\u000e\rBy\u0010Tz";
      db[44] = "aZ'>x-\u0014z,1ibut':m8\u0001";
      db[45] = "K\u0011SM^k>1XBO$_?SIK~+";
      db[46] = "C5x\u000eEJ6\u0015s\u0001T\u0005W\u001bx\nP_#";
      db[47] = "S<\u0002Of\u0002&\u001c\t@wMG\u0012\u0002Ks\u00173";
      db[48] = "Tf6[ER!F=TT\u001d@H6_PG4";
      db[49] = "\u0014\f*\u0010`a\u0011T#Y\u001fzpRz\u0003fa\u000fW\"\n/";
      db[50] = "oPcWnK5\u0001]&\u001c\u0006n\u001f&\r}\u00131\u001a$j#\u001b#Z0\u0015cI \u0005]";
      db[51] = "bD')F9g\u001c.`9!\u0006\u001aw:@9y\u001f/3\t";
      db[52] = "BiHik-\u0016b\b2\u0006\u0004y\u0018H4y'J%\u0014my>(";
      db[53] = "\u0005\u001d\u000bwIC_L5 ;\u000e\u0004RN-Z\u001b[WLJ\u0000\u000e[A[z\n\u0014GO5";
      db[54] = "h27:\u001a:fdk0+\u0003X6+;G*h<1'IDc}59Etig)7+t7w*(\u0016.55kU";
      db[55] = "IA\u0004n\u001c|G\u0017Xd-CyE\u0018oAlIO\u0002sO\u0002\u0010\f\u0015;Q?\u0018\u0019We-";
      db[56] = "$O264\u0017~\u001e\fsFZ%\u0000wl'Oz\u0005u\u000b{\u0013p\u001dgu~\u0015l\u0013\f";
      db[57] = "e`(&?D?1\u0016wM\td/m|,\u001c;*o\u001bp@12}euF-<\u0016";
      db[58] = ";\u000e\u001f:bna_!z\u0010#:AZ`q6eDX\u0007/>w\u0004Lxolt[!";
      db[59] = "a\u001dBH\u001dBsU\u001eB}\u0013s\u0011MI\u0006~e\u0010\u001cT\u0006\u00033\u0006G\\}Ag\u0010\u001e@\u0002\u00015\u0013A-";
      db[60] = ",rM\u0013Dkv#sr6&-=\bIW3r8\n.\u00069f3\u000e\u0013\\;$rs";
      db[61] = "\f@rC\u0006RN\u001e)He'5\u001a`V\t\r\u0005\u0010zJ\u0007c";
      db[62] = "\u000b{0x`\rI%ks\u0003F2z4z8\u0004[t;2l<\u000f#6ahB\n%*o\u0003";
      db[63] = "?M'NrQ-\u0005{D\u0012.\u0006<%\u0011x\u0014+C Iq]T";
      db[64] = "\f!X\u0019@#Vpf@2n\rn\u001dCS{Rk\u001f$\u000f'Xs\rZ\n!D}f";
      db[65] = "\u0000mSI7\rTf\u0013\u0012Z\u001d-\u001cS^4\r\u0004,YD(\u0003j";
      db[66] = "eS0L\f'?\u0002\u000e8~jd\u001cu\u0016\u001f\u007f;\u0019wqC#1\u0001e\u000fF%-\u000f\u000e";
      db[67] = "\r\\`%cNW\r^u\u0011\u0003\f\u0013%\u007fp\u0016S\u0016'\u0018.\u001eAV3gnLB\t^";
      db[68] = "O&\u0015`<Y\u0015w+/N\u0014NiP:/\u0001\u0011lR],\u0006\u0002gEep\u001b\u001e,+";
      db[69] = "\u0001h*L~S[9\u00144\f\u001e\u0000'o\u0016m\u000b_\"mq3\u0003Mby\u000esQN=\u0014";
      db[70] = "\b\t!\u0018\u0003(JWz\u0013`U1\b%\u001a[!X\u0006*R\u000f\u0019";
      db[71] = "\u0001KqQ)E[\u001aO\r[\b\u0000\u00044\u000b:\u001d_\u00016ld\u0015MA\"\u0013$GN\u001eO";
      db[72] = ")AQ\u0001|j!T\u0013_\u0000\u0019\u000e3\u001cTz&=\u000eFV8g@";
      db[73] = "kByhp\u001dy\n%b\u0010nK3\"nt@?J%uv\u0019\u0000";
      db[74] = "vJ>E+*d\u0002bOKt\\;:B6gs\u0003f_*,\u001d";
      db[75] = "b\u001b8k`SpSda\u0000\u0012\t\u0006269\u001ec\u00008qyo";
      db[76] = "}\u0016H{_c'Gv\u001e-.|Y\r!L;#\\\u000fFO<0W\u0018~\u0013!,\u001cv";
      db[77] = "\u001a\u00168\bT\u0000FO8\u00116]!\u00177\u0000ZS\u0011\u001d-\u001cT=\u001a\\)\u0002X\r\u0010F5\f6";
      db[78] = "&\u0017\u0001I&9|F?\bTt'XD\u00135ax]Ftkij\u001dR\u000b+;iB?";
      db[79] = "m}\u0003Kt17,=9\u0006|l2F\u0011gi37Dv;59/V\b>3%!=";
      db[80] = "\u001b]`~*\u0007A\f^\u0007XJ\u001a\u0012%$9_E\u0017'CgWWW3<'\u0005T\b^";
      db[81] = "Y\u0019\u0005+\u0007A\u0003H;Fu\fXV@q\u0014\u0019\u0007SB\u0016HE\rKPhMC\u0011E;";
      db[82] = "v\u000b\u0012\b(\u0010#\u001b\u0016\u0018E6\u001bI\u0016\u001e\u007f\u0012d\tD\u001d \u007f";
      db[83] = "\u001c\u001a&aIP\u0012Lzkxv,\u0015%t\tS\u0011O'6H.";
      db[84] = "@\u001fqm\bs\u001aNO9zw\u0019\u001f)i\u001e~\u001a_7PC'@Iv4J$\u0000WO";
      db[85] = "T{m\u001bb?Z-1\u0011S\u001edtn\u000e\"<Y.lLcA";
      db[86] = "b\u0013M\u0001y\">JM\u0018\u001bX\u0000)\u000f\u0004\u007f~fP\b\u001f}'Y";
      db[87] = "O\u0014ukLW\rJ.`/>v\u0019{(\u0016\u0017\u001c\u001fqoVf";
      db[88] = "TOT\rs\u000e\u000e\u001ejj\u0001\b\u0014\u0011\u0006^1\u0002\u000e\r\b0:C\n\u0013\u0004\u00000Y\u0016\u001dj";
      db[89] = "s5BC%L}c\u001eI\u0014pCfB\u0014-C)`HSm2";
      db[90] = "\"\u0012_$\u00162xCa\u007fd\u007f#]\u001a~\u0005j|X\u0018\u0019_\u007f|N\u000f)Ue`@a";
      db[91] = "cZhG\u0006q?\u0002k\u0016h:\u0006\u0019{W\u0002\u007f;\u001er@Y@=\u0015{J\u0006p7\u000fgDh{v\u000byHXql\u0017w&S0h\t{\u0016Y*t\u0007\u0015";
      db[92] = "u\\\u0003\u0012O\u001d/\r=^=Pt\u0013FH\\E+\u0016D/\u0000\u0019!\u000eVQ\u0005\u001f=\u0000=";
      db[93] = "KTlmLn\u0011\u0005R\u000f>#J\u001b)7_6\u0015\u001e+P\u0003j\u001f\u00069.\u0006l\u0003\bR";
      db[94] = "7}Xp@Cm,f\u00102\u000e62\u001d*S\u001bi7\u001fM\u000fGc/\r3\nA\u007f!f";
      db[95] = "eF7eMq'\u0018ln.8\\WdaU'=B;dW@ I$t\u0011}'@3/.";
      db[96] = "\u0017\u0016u)5>MGKUGs\u0016Y0s&fI\\2\u0014z:CD j\u007f<_JK";
      db[97] = "Y^YCB\n\u0003\u000fg\u00170GX\u0011\u001c\u0019QR\u0007\u0014\u001e~\u000fZ\u0015T\n\u0001O\b\u0016\u000bg";
      db[98] = "\u0005L[|\u0000:_\u001de,rw\u0004\u0003\u001e&\u0013b[\u0006\u001cAO>Q\u001e\u000e?J8M\u0010e";
      db[99] = "O4D\u0007\u0001{]|\u0018\ra\u001bZE\u001d\u000f\u001d}I:]]\u001e\"$";
      db[100] = "JM\u0011\u001dT$\u0016\u0015\u0012L:^/\u000e\u0002\rP*\u0012\t\u000b\u001a\u000b\u0015\u0014\u0002\u0002\u0010T%\u001e\u0018\u001e\u001e:._\u001c\u0000\u0012\n$E\u0000\u000e|\u0001eA\u001e\u0002L\u000b\u007f]\u0010l";
      db[101] = "\u0005|z\bs4Y%z\u0011\u0011i>v:\u0002~8@xl^t\t";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = db[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(eb[var4], false, gP.class.getClassLoader());
            db[var4] = var5;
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
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = eb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            db[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1706829833854690L, 0L);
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
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = eb[var4];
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
            db[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1706829833854690L, 0L);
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
                  db[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1706829833854690L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 246 && var8 != 250 && var8 != 201) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)db[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)db[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("a/gP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
