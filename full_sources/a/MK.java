package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class MK {
   private static int S;
   private static int m;
   private static double T;
   private static double W;
   private static int e;
   private static double g;
   private static double G;
   private static double Z;
   private static double v;
   private static double V;
   public static int t;
   private static int K;
   private static int q;
   private static int c;
   private static double s;
   private static int n;
   private static int I;
   private static int w;
   private static int B;
   private static double F;
   private static double i;
   private static double A;
   private static double R;
   private static Kr[] z;
   private static Kr[] Q;
   private static int Y;
   private static double O;
   private static int a;
   private static int d;
   private static double h;
   private static double u;
   private static double U;
   private static int f;
   private static double J;
   private static double N;
   private static double L;
   private static double p;
   private static double H;
   private static int C;
   private static int y;
   private final wH M;
   private final double[] X;
   private kj E;
   private int x;
   private int l;
   private int o;
   private double r;
   private int D;
   private static long b;
   private static long[] j;
   private static ConcurrentMap k;
   private static Map P;
   private static Object[] ab;
   private static String[] bb;

   public MK(kj var1, wH var2) {
      long var3 = b ^ 138921304403153L;
      super();
      b<"Ú">(-3110441367316196185L, var3);
      this.X = new double[5];

      try {
         this.o = a<"e">(25439, 5571293412166722074L ^ var3);
         this.r = Double.NaN;
         this.E = Objects.requireNonNull(var1, null);
         this.M = Objects.requireNonNull(var2, null);
         if (!b<"Ú">(-3100548490273524657L, var3)) {
            b<"Ú">(new int[4], -3106986741528930768L, var3);
         }
      } catch (IllegalStateException var6) {
         throw b<"Ú">(var6, -3105135674137902819L, var3);
      }
   }

   public native int d();

   public native int Q();

   public native boolean Q();

   public native int g();

   public native wX m();

   private native wX L(Object[] var1);

   public cw l() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MK.b J
      // 03: ldc2_w 2698027623672
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7134825358510367602
      // 0b: lload 1
      // 0c: invokedynamic Ú (JJ)[I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 61
      // 17: invokevirtual a/MK.Q ()Z
      // 1a: ifeq 4b
      // 1d: goto 2a
      // 20: ldc2_w -7151386752758560460
      // 23: lload 1
      // 24: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: new java/lang/IllegalStateException
      // 2d: dup
      // 2e: aload 0
      // 2f: getfield a/MK.E La/kj;
      // 32: ldc2_w -7146511236082866544
      // 35: lload 1
      // 36: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: pop
      // 3c: aconst_null
      // 3d: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 40: athrow
      // 41: ldc2_w -7151386752758560460
      // 44: lload 1
      // 45: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: getfield a/MK.E La/kj;
      // 4f: ldc2_w -7151083646972972719
      // 52: lload 1
      // 53: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: aload 0
      // 59: getfield a/MK.x I
      // 5c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 61: checkcast a/cw
      // 64: areturn
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 29): 29 java/lang/IllegalStateException
   }

   public native wX I(int var1);

   public native wX S();

   public native void b(mz var1, List<mz> var2, int var3);

   private static native mz O(Object[] var0);

   public native void w(int var1, kj var2);

   public native OptionalInt F(dw var1, int var2);

   public native g5 g(wd var1);

   private static native boolean O(Object[] var0);

   private static native va P(Object[] var0);

   private static native boolean N(Object[] var0);

   private static native va k(Object[] var0);

   private native void t(Object[] var1);

   private native boolean S(Object[] var1);

   private native boolean Y(Object[] var1);

   private native boolean p(Object[] var1);

   private static native int t(Object[] var0);

   private static native boolean H(Object[] var0);

   private native boolean z(Object[] var1);

   private boolean X(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/VY
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/MK.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w -8081880337082921051
      // 1d: lload 2
      // 1e: invokedynamic Ú (JJ)[I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: aload 0
      // 26: getfield a/MK.E La/kj;
      // 29: invokevirtual a/kj.a ()La/jn;
      // 2c: invokevirtual a/jn.h ()Z
      // 2f: ifeq f0
      // 32: aload 4
      // 34: lload 2
      // 35: lconst_1
      // 36: lcmp
      // 37: iflt 74
      // 3a: aload 5
      // 3c: ifnonnull 74
      // 3f: goto 4c
      // 42: ldc2_w -8076558151515940321
      // 45: lload 2
      // 46: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: ldc2_w -8072538528206547592
      // 4f: lload 2
      // 50: invokedynamic a (JJ)La/VY; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: if_acmpeq e2
      // 58: goto 65
      // 5b: ldc2_w -8076558151515940321
      // 5e: lload 2
      // 5f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 4
      // 67: goto 74
      // 6a: ldc2_w -8076558151515940321
      // 6d: lload 2
      // 6e: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 5
      // 76: lload 2
      // 77: ldc2_w -8406586253343106125
      // 7a: lcmp
      // 7b: ifle ab
      // 7e: ifnonnull a9
      // 81: ldc2_w -8079164419143901663
      // 84: lload 2
      // 85: invokedynamic a (JJ)La/VY; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: if_acmpeq e2
      // 8d: goto 9a
      // 90: ldc2_w -8076558151515940321
      // 93: lload 2
      // 94: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: aload 4
      // 9c: goto a9
      // 9f: ldc2_w -8076558151515940321
      // a2: lload 2
      // a3: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: aload 5
      // ab: ifnonnull d6
      // ae: ldc2_w -8077560307871892918
      // b1: lload 2
      // b2: invokedynamic a (JJ)La/VY; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: if_acmpeq e2
      // ba: goto c7
      // bd: ldc2_w -8076558151515940321
      // c0: lload 2
      // c1: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: aload 4
      // c9: goto d6
      // cc: ldc2_w -8076558151515940321
      // cf: lload 2
      // d0: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: ldc2_w -8075380206353562440
      // d9: lload 2
      // da: invokedynamic a (JJ)La/VY; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: if_acmpne f0
      // e2: bipush 1
      // e3: goto f1
      // e6: ldc2_w -8076558151515940321
      // e9: lload 2
      // ea: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef: athrow
      // f0: bipush 0
      // f1: ireturn
      // try (21 -> 33): 34 java/lang/IllegalStateException
      // try (26 -> 42): 43 java/lang/IllegalStateException
      // try (38 -> 48): 49 java/lang/IllegalStateException
      // try (53 -> 63): 64 java/lang/IllegalStateException
      // try (59 -> 69): 70 java/lang/IllegalStateException
      // try (74 -> 80): 81 java/lang/IllegalStateException
      // try (76 -> 86): 87 java/lang/IllegalStateException
      // try (91 -> 97): 97 java/lang/IllegalStateException
   }

   private static native boolean m(Object[] var0);

   private static native boolean P(Object[] var0);

   private native mL z(Object[] var1);

   private native @Nullable va u(Object[] var1);

   private static native boolean I(Object[] var0);

   private native boolean L(Object[] var1);

   private static native va H(Object[] var0);

   private static boolean T(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/wX
      // 007: astore 4
      // 009: dup
      // 00a: bipush 3
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 1
      // 013: pop
      // 014: getstatic a/MK.b J
      // 017: lload 1
      // 018: lxor
      // 019: lstore 1
      // 01a: ldc2_w 3904378400874755677
      // 01d: lload 1
      // 01e: invokedynamic Ú (JJ)[I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: aload 0
      // 024: bipush 0
      // 025: aaload
      // 026: checkcast a/wd
      // 029: ldc2_w 3903734095798795367
      // 02c: lload 1
      // 02d: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 7
      // 034: aload 4
      // 036: ldc2_w 3899353233781423578
      // 039: lload 1
      // 03a: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: bipush 2
      // 040: iadd
      // 041: istore 8
      // 043: aload 7
      // 045: ldc2_w 3892225715150601663
      // 048: lload 1
      // 049: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w 0.3
      // 051: dsub
      // 052: invokestatic java/lang/Math.floor (D)D
      // 055: d2i
      // 056: istore 9
      // 058: astore 6
      // 05a: iload 9
      // 05c: aload 7
      // 05e: ldc2_w 3892225715150601663
      // 061: lload 1
      // 062: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w 0.3
      // 06a: dadd
      // 06b: invokestatic java/lang/Math.floor (D)D
      // 06e: d2i
      // 06f: if_icmpgt 162
      // 072: aload 7
      // 074: ldc2_w 3893005484388844997
      // 077: lload 1
      // 078: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: ldc2_w 0.3
      // 080: dsub
      // 081: invokestatic java/lang/Math.floor (D)D
      // 084: d2i
      // 085: aload 6
      // 087: ifnonnull 163
      // 08a: istore 10
      // 08c: iload 10
      // 08e: aload 7
      // 090: ldc2_w 3893005484388844997
      // 093: lload 1
      // 094: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ldc2_w 0.3
      // 09c: dadd
      // 09d: invokestatic java/lang/Math.floor (D)D
      // 0a0: d2i
      // 0a1: if_icmpgt 154
      // 0a4: aload 6
      // 0a6: lconst_1
      // 0a7: lload 1
      // 0a8: lcmp
      // 0a9: ifgt 15f
      // 0ac: ifnonnull 15d
      // 0af: iload 9
      // 0b1: aload 6
      // 0b3: ifnonnull 135
      // 0b6: goto 0c3
      // 0b9: ldc2_w 3896188688320095207
      // 0bc: lload 1
      // 0bd: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 4
      // 0c5: ldc2_w 3897982353944809698
      // 0c8: lload 1
      // 0c9: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: if_icmpne 113
      // 0d1: goto 0de
      // 0d4: ldc2_w 3896188688320095207
      // 0d7: lload 1
      // 0d8: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: iload 10
      // 0e0: lconst_0
      // 0e1: lload 1
      // 0e2: lcmp
      // 0e3: ifge 135
      // 0e6: aload 6
      // 0e8: ifnonnull 135
      // 0eb: goto 0f8
      // 0ee: ldc2_w 3896188688320095207
      // 0f1: lload 1
      // 0f2: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 4
      // 0fa: ldc2_w 3892142943361181698
      // 0fd: lload 1
      // 0fe: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: if_icmpeq 14c
      // 106: goto 113
      // 109: ldc2_w 3896188688320095207
      // 10c: lload 1
      // 10d: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 0
      // 114: bipush 2
      // 115: aaload
      // 116: checkcast a/mL
      // 119: iload 9
      // 11b: iload 8
      // 11d: iload 10
      // 11f: ldc2_w 3899862854047896792
      // 122: lload 1
      // 123: invokedynamic ï (Ljava/lang/Object;IIIJJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: goto 135
      // 12b: ldc2_w 3896188688320095207
      // 12e: lload 1
      // 12f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: aload 6
      // 137: ifnonnull 14b
      // 13a: ifne 14c
      // 13d: goto 14a
      // 140: ldc2_w 3896188688320095207
      // 143: lload 1
      // 144: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: bipush 1
      // 14b: ireturn
      // 14c: iinc 10 1
      // 14f: aload 6
      // 151: ifnull 08c
      // 154: lload 1
      // 155: lconst_1
      // 156: lcmp
      // 157: iflt 0a4
      // 15a: iinc 9 1
      // 15d: aload 6
      // 15f: ifnull 05a
      // 162: bipush 0
      // 163: ireturn
      // try (76 -> 85): 86 java/lang/IllegalStateException
      // try (82 -> 95): 96 java/lang/IllegalStateException
      // try (90 -> 107): 108 java/lang/IllegalStateException
      // try (100 -> 117): 118 java/lang/IllegalStateException
      // try (112 -> 132): 133 java/lang/IllegalStateException
      // try (137 -> 140): 141 java/lang/IllegalStateException
   }

   private static native boolean M(Object[] var0);

   private static native boolean q(Object[] var0);

   private static native boolean R(Object[] var0);

   private native va e(Object[] var1);

   private static native @Nullable va f(Object[] var0);

   private static native boolean f(Object[] var0);

   private static native boolean yn(Object[] var0);

   private static native boolean a(Object[] var0);

   private static native mz N(Object[] var0);

   private native va N(Object[] var1);

   private native boolean r(Object[] var1);

   private static int X(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 8
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast a/mL
      // 012: astore 1
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 2
      // 01d: dup
      // 01e: bipush 1
      // 01f: aaload
      // 020: checkcast java/lang/Long
      // 023: invokevirtual java/lang/Long.longValue ()J
      // 026: lstore 4
      // 028: dup
      // 029: bipush 2
      // 02a: aaload
      // 02b: checkcast java/lang/Double
      // 02e: invokevirtual java/lang/Double.doubleValue ()D
      // 031: dstore 6
      // 033: dup
      // 034: bipush 5
      // 035: aaload
      // 036: checkcast java/lang/Boolean
      // 039: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 03c: istore 3
      // 03d: pop
      // 03e: getstatic a/MK.b J
      // 041: lload 4
      // 043: lxor
      // 044: lstore 4
      // 046: ldc2_w -7391242726974596833
      // 049: lload 4
      // 04b: invokedynamic Ú (JJ)[I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: sipush 24411
      // 053: ldc2_w 8837218662773527424
      // 056: lload 4
      // 058: lxor
      // 059: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: istore 11
      // 060: astore 10
      // 062: bipush 0
      // 063: istore 12
      // 065: dload 6
      // 067: ldc2_w 0.3
      // 06a: dsub
      // 06b: invokestatic java/lang/Math.floor (D)D
      // 06e: d2i
      // 06f: istore 13
      // 071: iload 13
      // 073: dload 6
      // 075: ldc2_w 0.3
      // 078: dadd
      // 079: invokestatic java/lang/Math.floor (D)D
      // 07c: d2i
      // 07d: if_icmpgt 12f
      // 080: dload 8
      // 082: ldc2_w 0.3
      // 085: dsub
      // 086: invokestatic java/lang/Math.floor (D)D
      // 089: d2i
      // 08a: aload 10
      // 08c: ifnonnull 131
      // 08f: istore 14
      // 091: iload 14
      // 093: dload 8
      // 095: ldc2_w 0.3
      // 098: dadd
      // 099: invokestatic java/lang/Math.floor (D)D
      // 09c: d2i
      // 09d: if_icmpgt 11e
      // 0a0: aload 10
      // 0a2: lload 4
      // 0a4: lconst_0
      // 0a5: lcmp
      // 0a6: iflt 12c
      // 0a9: ifnonnull 12a
      // 0ac: aload 1
      // 0ad: iload 13
      // 0af: iload 2
      // 0b0: iload 14
      // 0b2: ldc2_w -7398330918879875050
      // 0b5: lload 4
      // 0b7: invokedynamic ï (Ljava/lang/Object;IIIJJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: aload 10
      // 0be: ifnonnull 114
      // 0c1: goto 0cf
      // 0c4: ldc2_w -7399363171006067547
      // 0c7: lload 4
      // 0c9: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: ifeq 0ef
      // 0d2: goto 0e0
      // 0d5: ldc2_w -7399363171006067547
      // 0d8: lload 4
      // 0da: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: bipush 1
      // 0e1: istore 12
      // 0e3: lconst_1
      // 0e4: lload 4
      // 0e6: lcmp
      // 0e7: ifge 119
      // 0ea: aload 10
      // 0ec: ifnull 116
      // 0ef: iload 11
      // 0f1: aload 1
      // 0f2: iload 13
      // 0f4: iload 2
      // 0f5: bipush 1
      // 0f6: isub
      // 0f7: iload 14
      // 0f9: ldc2_w -7390529222553829101
      // 0fc: lload 4
      // 0fe: invokedynamic ï (Ljava/lang/Object;IIIJJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: invokestatic java/lang/Math.max (II)I
      // 106: goto 114
      // 109: ldc2_w -7399363171006067547
      // 10c: lload 4
      // 10e: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: istore 11
      // 116: iinc 14 1
      // 119: aload 10
      // 11b: ifnull 091
      // 11e: ldc2_w 8825420827627511969
      // 121: lload 4
      // 123: lcmp
      // 124: iflt 0a0
      // 127: iinc 13 1
      // 12a: aload 10
      // 12c: ifnull 071
      // 12f: iload 12
      // 131: dup
      // 132: istore 15
      // 134: aload 10
      // 136: ifnonnull 188
      // 139: ifeq 169
      // 13c: goto 14a
      // 13f: ldc2_w -7399363171006067547
      // 142: lload 4
      // 144: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: iload 15
      // 14c: sipush 29316
      // 14f: ldc2_w 4640456538606485118
      // 152: lconst_0
      // 153: lload 4
      // 155: lcmp
      // 156: ifge 174
      // 159: lload 4
      // 15b: lxor
      // 15c: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ixor
      // 162: istore 16
      // 164: aload 10
      // 166: ifnull 294
      // 169: iload 15
      // 16b: sipush 738
      // 16e: ldc2_w 7948809535564860942
      // 171: lload 4
      // 173: lxor
      // 174: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ixor
      // 17a: goto 188
      // 17d: ldc2_w -7399363171006067547
      // 180: lload 4
      // 182: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: istore 16
      // 18a: aload 10
      // 18c: ifnull 294
      // 18f: iload 3
      // 190: aload 10
      // 192: ifnonnull 1f5
      // 195: lconst_0
      // 196: lload 4
      // 198: lcmp
      // 199: ifgt 2a8
      // 19c: goto 1aa
      // 19f: ldc2_w -7399363171006067547
      // 1a2: lload 4
      // 1a4: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: dup
      // 1ab: lconst_1
      // 1ac: lload 4
      // 1ae: lcmp
      // 1af: ifgt 1e6
      // 1b2: istore 15
      // 1b4: ifeq 1d6
      // 1b7: iload 15
      // 1b9: sipush 26521
      // 1bc: ldc2_w 6116652871275522912
      // 1bf: lload 4
      // 1c1: lxor
      // 1c2: lconst_0
      // 1c3: lload 4
      // 1c5: lcmp
      // 1c6: ifgt 2a2
      // 1c9: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: ixor
      // 1cf: istore 16
      // 1d1: aload 10
      // 1d3: ifnull 294
      // 1d6: iload 15
      // 1d8: sipush 10266
      // 1db: ldc2_w 4985946652570838258
      // 1de: lload 4
      // 1e0: lxor
      // 1e1: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ixor
      // 1e7: goto 1f5
      // 1ea: ldc2_w -7399363171006067547
      // 1ed: lload 4
      // 1ef: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: istore 16
      // 1f7: aload 10
      // 1f9: ifnull 294
      // 1fc: iload 11
      // 1fe: sipush 24411
      // 201: ldc2_w 8837218662773527424
      // 204: lload 4
      // 206: lxor
      // 207: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: swap
      // 20d: aload 10
      // 20f: ifnonnull 271
      // 212: lload 4
      // 214: lconst_1
      // 215: lcmp
      // 216: iflt 2a7
      // 219: goto 227
      // 21c: ldc2_w -7399363171006067547
      // 21f: lload 4
      // 221: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: dup_x1
      // 228: istore 15
      // 22a: lload 4
      // 22c: lconst_1
      // 22d: lcmp
      // 22e: ifle 263
      // 231: if_icmpne 253
      // 234: iload 15
      // 236: sipush 22970
      // 239: ldc2_w 4238825307967100235
      // 23c: lconst_1
      // 23d: lload 4
      // 23f: lcmp
      // 240: ifge 2a2
      // 243: lload 4
      // 245: lxor
      // 246: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: ixor
      // 24c: istore 16
      // 24e: aload 10
      // 250: ifnull 294
      // 253: iload 15
      // 255: sipush 14242
      // 258: ldc2_w 3652101189465668401
      // 25b: lload 4
      // 25d: lxor
      // 25e: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: goto 271
      // 266: ldc2_w -7399363171006067547
      // 269: lload 4
      // 26b: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: athrow
      // 271: ixor
      // 272: lload 4
      // 274: lconst_0
      // 275: lcmp
      // 276: ifle 2a8
      // 279: istore 16
      // 27b: aload 10
      // 27d: ifnull 294
      // 280: sipush 27493
      // 283: ldc2_w 3494355594508642247
      // 286: lload 4
      // 288: lxor
      // 289: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: goto 293
      // 291: iload 11
      // 293: ireturn
      // 294: iload 16
      // 296: iload 15
      // 298: ixor
      // 299: sipush 14242
      // 29c: ldc2_w 3652101189465668401
      // 29f: lload 4
      // 2a1: lxor
      // 2a2: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: ixor
      // 2a8: tableswitch 40 0 5 -23 -172 -23 -40 -281 -40
      // 2d0: aconst_null
      // 2d1: athrow
      // try (81 -> 96): 97 java/lang/IllegalStateException
      // try (87 -> 102): 103 java/lang/IllegalStateException
      // try (113 -> 126): 127 java/lang/IllegalStateException
      // try (145 -> 148): 149 java/lang/IllegalStateException
      // try (165 -> 174): 175 java/lang/IllegalStateException
      // try (180 -> 185): 190 java/lang/IllegalStateException
      // try (213 -> 222): 223 java/lang/IllegalStateException
      // try (228 -> 239): 244 java/lang/IllegalStateException
      // try (267 -> 275): 276 java/lang/IllegalStateException
   }

   private native mz G(Object[] var1);

   private mz i(Object[] param1) {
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
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 3
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast a/wd
      // 01c: astore 2
      // 01d: dup
      // 01e: bipush 5
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 4
      // 028: dup
      // 029: bipush 2
      // 02a: aaload
      // 02b: checkcast java/lang/Integer
      // 02e: invokevirtual java/lang/Integer.intValue ()I
      // 031: istore 6
      // 033: dup
      // 034: bipush 3
      // 035: aaload
      // 036: checkcast java/lang/Integer
      // 039: invokevirtual java/lang/Integer.intValue ()I
      // 03c: istore 7
      // 03e: pop
      // 03f: iload 5
      // 041: i2l
      // 042: bipush 32
      // 044: lshl
      // 045: iload 6
      // 047: i2l
      // 048: bipush 40
      // 04a: lshl
      // 04b: bipush 32
      // 04d: lushr
      // 04e: lor
      // 04f: iload 7
      // 051: i2l
      // 052: bipush 56
      // 054: lshl
      // 055: bipush 56
      // 057: lushr
      // 058: lor
      // 059: getstatic a/MK.b J
      // 05c: lxor
      // 05d: lstore 8
      // 05f: ldc2_w -2979921484569504041
      // 062: lload 8
      // 064: invokedynamic Ú (JJ)[I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: aload 2
      // 06a: ldc2_w -2979470693271593747
      // 06d: lload 8
      // 06f: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w -2987605226786661067
      // 077: lload 8
      // 079: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: dstore 11
      // 080: astore 10
      // 082: aload 2
      // 083: ldc2_w -2979470693271593747
      // 086: lload 8
      // 088: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w -2986825990122773169
      // 090: lload 8
      // 092: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: dstore 13
      // 099: ldc2_w 3.5
      // 09c: dstore 15
      // 09e: iload 3
      // 09f: istore 17
      // 0a1: iload 17
      // 0a3: iload 4
      // 0a5: if_icmpgt 164
      // 0a8: aload 0
      // 0a9: getfield a/MK.E La/kj;
      // 0ac: ldc2_w -2982776728302748920
      // 0af: lload 8
      // 0b1: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: iload 17
      // 0b8: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0bd: checkcast a/cw
      // 0c0: astore 18
      // 0c2: iload 7
      // 0c4: aload 18
      // 0c6: ldc2_w -2987031511975243014
      // 0c9: lload 8
      // 0cb: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: i2d
      // 0d1: ldc2_w 0.5
      // 0d4: dadd
      // 0d5: dstore 19
      // 0d7: aload 18
      // 0d9: ldc2_w -2987957872874373120
      // 0dc: lload 8
      // 0de: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: i2d
      // 0e4: ldc2_w 0.5
      // 0e7: dadd
      // 0e8: dstore 21
      // 0ea: dload 19
      // 0ec: dload 11
      // 0ee: dsub
      // 0ef: dload 21
      // 0f1: dload 13
      // 0f3: dsub
      // 0f4: invokestatic java/lang/Math.hypot (DD)D
      // 0f7: dstore 23
      // 0f9: ifgt 15c
      // 0fc: dload 23
      // 0fe: aload 10
      // 100: ifnonnull 15a
      // 103: dload 15
      // 105: iload 6
      // 107: ifle 151
      // 10a: dcmpl
      // 10b: iflt 14d
      // 10e: goto 11c
      // 111: ldc2_w -2983607598063811731
      // 114: lload 8
      // 116: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: dload 15
      // 11e: dload 23
      // 120: iload 5
      // 122: ifle 151
      // 125: ldc2_w 1.0E-6
      // 128: invokestatic java/lang/Math.max (DD)D
      // 12b: ddiv
      // 12c: dstore 25
      // 12e: aload 10
      // 130: dload 11
      // 132: dload 19
      // 134: dload 11
      // 136: dsub
      // 137: dload 25
      // 139: dmul
      // 13a: dadd
      // 13b: dstore 11
      // 13d: dload 13
      // 13f: dload 21
      // 141: dload 13
      // 143: dsub
      // 144: dload 25
      // 146: dmul
      // 147: dadd
      // 148: dstore 13
      // 14a: ifnull 164
      // 14d: dload 15
      // 14f: dload 23
      // 151: dsub
      // 152: dstore 15
      // 154: dload 19
      // 156: dstore 11
      // 158: dload 21
      // 15a: dstore 13
      // 15c: aload 10
      // 15e: iinc 17 1
      // 161: ifnull 0a1
      // 164: new a/mz
      // 167: dup
      // 168: dload 11
      // 16a: aload 2
      // 16b: ldc2_w -2979470693271593747
      // 16e: lload 8
      // 170: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: ldc2_w -2985374276415302513
      // 178: lload 8
      // 17a: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: aload 2
      // 180: ldc2_w -2982985955365918152
      // 183: lload 8
      // 185: invokedynamic ï (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: dadd
      // 18b: dload 13
      // 18d: invokespecial a/mz.<init> (DDD)V
      // 190: iload 5
      // 192: ifle 0bd
      // 195: areturn
      // try (120 -> 128): 129 java/lang/IllegalStateException
   }

   private static native boolean c(Object[] var0);

   private static native boolean Q(Object[] var0);

   private static native boolean d(Object[] var0);

   private static boolean U(Object[] param0) {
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
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast a/cw
      // 012: astore 2
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast a/cw
      // 019: astore 1
      // 01a: dup
      // 01b: bipush 1
      // 01c: aaload
      // 01d: checkcast a/mL
      // 020: astore 3
      // 021: pop
      // 022: getstatic a/MK.b J
      // 025: lload 4
      // 027: lxor
      // 028: lstore 4
      // 02a: ldc2_w -7869160657453886791
      // 02d: lload 4
      // 02f: invokedynamic Ú (JJ)[I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: aload 1
      // 035: ldc2_w -7861596598323374444
      // 038: lload 4
      // 03a: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: aload 2
      // 040: ldc2_w -7861596598323374444
      // 043: lload 4
      // 045: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: invokestatic java/lang/Math.min (II)I
      // 04d: istore 7
      // 04f: astore 6
      // 051: iload 7
      // 053: aload 1
      // 054: ldc2_w -7861596598323374444
      // 057: lload 4
      // 059: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: aload 2
      // 05f: ldc2_w -7861596598323374444
      // 062: lload 4
      // 064: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: invokestatic java/lang/Math.max (II)I
      // 06c: if_icmpgt 157
      // 06f: aload 1
      // 070: ldc2_w -7861397068308773778
      // 073: lload 4
      // 075: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ldc2_w 6353429755814602827
      // 07d: lload 4
      // 07f: lcmp
      // 080: ifle 096
      // 083: aload 6
      // 085: ifnonnull 158
      // 088: aload 2
      // 089: ldc2_w -7861397068308773778
      // 08c: lload 4
      // 08e: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: invokestatic java/lang/Math.min (II)I
      // 096: istore 8
      // 098: iload 8
      // 09a: aload 1
      // 09b: ldc2_w -7861397068308773778
      // 09e: lload 4
      // 0a0: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: aload 2
      // 0a6: ldc2_w -7861397068308773778
      // 0a9: lload 4
      // 0ab: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: invokestatic java/lang/Math.max (II)I
      // 0b3: if_icmpgt 148
      // 0b6: aload 6
      // 0b8: lconst_0
      // 0b9: lload 4
      // 0bb: lcmp
      // 0bc: ifgt 154
      // 0bf: ifnonnull 152
      // 0c2: aload 3
      // 0c3: iload 7
      // 0c5: aload 2
      // 0c6: ldc2_w -7854691368114753392
      // 0c9: lload 4
      // 0cb: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: iload 8
      // 0d2: ldc2_w -7856876560979987723
      // 0d5: lload 4
      // 0d7: invokedynamic ï (Ljava/lang/Object;IIIJJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: aload 6
      // 0de: ifnonnull 13f
      // 0e1: goto 0ef
      // 0e4: ldc2_w -7857081972297480445
      // 0e7: lload 4
      // 0e9: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: ifeq 13e
      // 0f2: goto 100
      // 0f5: ldc2_w -7857081972297480445
      // 0f8: lload 4
      // 0fa: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 3
      // 101: iload 7
      // 103: aload 2
      // 104: ldc2_w -7854691368114753392
      // 107: lload 4
      // 109: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: iload 8
      // 110: ldc2_w -7857093808467067984
      // 113: lload 4
      // 115: invokedynamic ï (Ljava/lang/Object;IIIJJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: aload 6
      // 11c: ifnonnull 13f
      // 11f: goto 12d
      // 122: ldc2_w -7857081972297480445
      // 125: lload 4
      // 127: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: ifne 140
      // 130: goto 13e
      // 133: ldc2_w -7857081972297480445
      // 136: lload 4
      // 138: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: bipush 0
      // 13f: ireturn
      // 140: iinc 8 1
      // 143: aload 6
      // 145: ifnull 098
      // 148: lload 4
      // 14a: lconst_0
      // 14b: lcmp
      // 14c: ifle 0b6
      // 14f: iinc 7 1
      // 152: aload 6
      // 154: ifnull 051
      // 157: bipush 1
      // 158: ireturn
      // try (79 -> 97): 98 java/lang/IllegalStateException
      // try (85 -> 103): 104 java/lang/IllegalStateException
      // try (102 -> 120): 121 java/lang/IllegalStateException
      // try (108 -> 126): 127 java/lang/IllegalStateException
   }

   private native boolean h(Object[] var1);

   private native wX Y(Object[] var1);

   private native boolean b(Object[] var1);

   private static native boolean K(Object[] var0);

   private static native boolean x(Object[] var0);

   private static native boolean A(Object[] var0);

   private native boolean B(Object[] var1);

   private native void N(Object[] var1);

   private static native boolean j(Object[] var0);

   private native boolean u(Object[] var1);

   private boolean l(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast a/wX
      // 01c: astore 3
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 7
      // 028: dup
      // 029: bipush 0
      // 02a: aaload
      // 02b: checkcast a/mL
      // 02e: astore 6
      // 030: pop
      // 031: getstatic a/MK.b J
      // 034: lload 4
      // 036: lxor
      // 037: lstore 4
      // 039: ldc2_w 5361329721016617493
      // 03c: lload 4
      // 03e: invokedynamic Ú (JJ)[I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: aload 3
      // 044: ldc2_w 5356238573696156050
      // 047: lload 4
      // 049: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: bipush 1
      // 04f: isub
      // 050: istore 9
      // 052: astore 8
      // 054: bipush 1
      // 055: istore 10
      // 057: iload 10
      // 059: bipush 5
      // 05a: if_icmpgt 2da
      // 05d: aload 3
      // 05e: ldc2_w 5354795133339921578
      // 061: lload 4
      // 063: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: iload 7
      // 06a: iload 10
      // 06c: imul
      // 06d: iadd
      // 06e: istore 11
      // 070: sipush 24411
      // 073: aload 3
      // 074: ldc2_w 5353597858970752074
      // 077: lload 4
      // 079: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: iload 2
      // 07f: iload 10
      // 081: imul
      // 082: iadd
      // 083: istore 12
      // 085: ldc2_w 8837285756857499786
      // 088: lload 4
      // 08a: lxor
      // 08b: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: aload 8
      // 092: ifnonnull 2db
      // 095: istore 13
      // 097: bipush 0
      // 098: istore 14
      // 09a: iload 14
      // 09c: bipush 3
      // 09d: if_icmpgt 294
      // 0a0: iload 13
      // 0a2: aload 8
      // 0a4: lload 4
      // 0a6: lconst_1
      // 0a7: lcmp
      // 0a8: iflt 0b0
      // 0ab: ifnonnull 29d
      // 0ae: aload 8
      // 0b0: lconst_1
      // 0b1: lload 4
      // 0b3: lcmp
      // 0b4: ifge 29f
      // 0b7: ifnonnull 29d
      // 0ba: goto 0c8
      // 0bd: ldc2_w 5357715077281521583
      // 0c0: lload 4
      // 0c2: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: sipush 24411
      // 0cb: ldc2_w 8837285756857499786
      // 0ce: lload 4
      // 0d0: lxor
      // 0d1: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: if_icmpne 294
      // 0d9: goto 0e7
      // 0dc: ldc2_w 5357715077281521583
      // 0df: lload 4
      // 0e1: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: iload 9
      // 0e9: iload 14
      // 0eb: isub
      // 0ec: istore 15
      // 0ee: aload 6
      // 0f0: iload 11
      // 0f2: iload 15
      // 0f4: bipush 1
      // 0f5: iadd
      // 0f6: iload 12
      // 0f8: ldc2_w 5357105576725964327
      // 0fb: lload 4
      // 0fd: invokedynamic a (JJ)La/dT; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ldc2_w 5360826486803359530
      // 105: lload 4
      // 107: invokedynamic ï (Ljava/lang/Object;IIILjava/lang/Object;JJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: aload 8
      // 10e: ifnonnull 181
      // 111: ifne 172
      // 114: goto 122
      // 117: ldc2_w 5357715077281521583
      // 11a: lload 4
      // 11c: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: aload 6
      // 124: iload 11
      // 126: iload 15
      // 128: bipush 2
      // 129: lload 4
      // 12b: lconst_1
      // 12c: lcmp
      // 12d: iflt 18a
      // 130: aload 8
      // 132: ifnonnull 18a
      // 135: goto 143
      // 138: ldc2_w 5357715077281521583
      // 13b: lload 4
      // 13d: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: iadd
      // 144: lload 4
      // 146: lconst_0
      // 147: lcmp
      // 148: ifle 188
      // 14b: iload 12
      // 14d: ldc2_w 5357105576725964327
      // 150: lload 4
      // 152: invokedynamic a (JJ)La/dT; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ldc2_w 5360826486803359530
      // 15a: lload 4
      // 15c: invokedynamic ï (Ljava/lang/Object;IIILjava/lang/Object;JJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ifeq 182
      // 164: goto 172
      // 167: ldc2_w 5357715077281521583
      // 16a: lload 4
      // 16c: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: bipush 0
      // 173: goto 181
      // 176: ldc2_w 5357715077281521583
      // 179: lload 4
      // 17b: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: ireturn
      // 182: aload 6
      // 184: iload 11
      // 186: iload 15
      // 188: iload 12
      // 18a: aload 8
      // 18c: ifnonnull 209
      // 18f: ldc2_w 5358103799277379246
      // 192: lload 4
      // 194: invokedynamic ï (Ljava/lang/Object;IIIJJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: ifeq 1d7
      // 19c: goto 1aa
      // 19f: ldc2_w 5357715077281521583
      // 1a2: lload 4
      // 1a4: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: iload 15
      // 1ac: istore 13
      // 1ae: aload 8
      // 1b0: lload 4
      // 1b2: ldc2_w -262415622989607212
      // 1b5: lcmp
      // 1b6: ifle 291
      // 1b9: aload 0
      // 1ba: getfield a/MK.X [D
      // 1bd: iload 10
      // 1bf: bipush 1
      // 1c0: isub
      // 1c1: aload 6
      // 1c3: iload 11
      // 1c5: iload 15
      // 1c7: iload 12
      // 1c9: ldc2_w 5360980692264885659
      // 1cc: lload 4
      // 1ce: invokedynamic ï (Ljava/lang/Object;IIIJJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: dastore
      // 1d4: ifnull 28c
      // 1d7: aload 6
      // 1d9: iload 11
      // 1db: iload 15
      // 1dd: lconst_1
      // 1de: lload 4
      // 1e0: lcmp
      // 1e1: ifgt 268
      // 1e4: aload 8
      // 1e6: ifnonnull 268
      // 1e9: goto 1f7
      // 1ec: ldc2_w 5357715077281521583
      // 1ef: lload 4
      // 1f1: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: bipush 1
      // 1f8: iadd
      // 1f9: iload 12
      // 1fb: goto 209
      // 1fe: ldc2_w 5357715077281521583
      // 201: lload 4
      // 203: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: ldc2_w 5358635974005255833
      // 20c: lload 4
      // 20e: invokedynamic a (JJ)La/dT; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: ldc2_w 5360826486803359530
      // 216: lload 4
      // 218: invokedynamic ï (Ljava/lang/Object;IIILjava/lang/Object;JJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: lload 4
      // 21f: lconst_1
      // 220: lcmp
      // 221: ifle 229
      // 224: ifeq 254
      // 227: iload 15
      // 229: istore 13
      // 22b: lload 4
      // 22d: lconst_0
      // 22e: lcmp
      // 22f: ifle 28f
      // 232: aload 8
      // 234: aload 0
      // 235: getfield a/MK.X [D
      // 238: iload 10
      // 23a: bipush 1
      // 23b: isub
      // 23c: aload 6
      // 23e: iload 11
      // 240: iload 15
      // 242: bipush 1
      // 243: iadd
      // 244: iload 12
      // 246: ldc2_w 5360980692264885659
      // 249: lload 4
      // 24b: invokedynamic ï (Ljava/lang/Object;IIIJJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: dastore
      // 251: ifnull 28c
      // 254: aload 6
      // 256: iload 11
      // 258: iload 15
      // 25a: goto 268
      // 25d: ldc2_w 5357715077281521583
      // 260: lload 4
      // 262: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: athrow
      // 268: iload 12
      // 26a: ldc2_w 5356890038211471504
      // 26d: lload 4
      // 26f: invokedynamic ï (Ljava/lang/Object;IIIJJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: aload 8
      // 276: ifnonnull 28b
      // 279: ifne 28c
      // 27c: goto 28a
      // 27f: ldc2_w 5357715077281521583
      // 282: lload 4
      // 284: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: athrow
      // 28a: bipush 0
      // 28b: ireturn
      // 28c: iinc 14 1
      // 28f: aload 8
      // 291: ifnull 09a
      // 294: lload 4
      // 296: lconst_1
      // 297: lcmp
      // 298: ifle 2d2
      // 29b: iload 13
      // 29d: aload 8
      // 29f: ifnonnull 2d0
      // 2a2: sipush 24411
      // 2a5: ldc2_w 8837285756857499786
      // 2a8: lload 4
      // 2aa: lxor
      // 2ab: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: if_icmpne 2ce
      // 2b3: goto 2c1
      // 2b6: ldc2_w 5357715077281521583
      // 2b9: lload 4
      // 2bb: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: athrow
      // 2c1: bipush 0
      // 2c2: ireturn
      // 2c3: ldc2_w 5357715077281521583
      // 2c6: lload 4
      // 2c8: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: athrow
      // 2ce: iload 13
      // 2d0: istore 9
      // 2d2: aload 8
      // 2d4: iinc 10 1
      // 2d7: ifnull 057
      // 2da: bipush 1
      // 2db: ireturn
      // try (81 -> 94): 95 java/lang/IllegalStateException
      // try (88 -> 105): 106 java/lang/IllegalStateException
      // try (114 -> 129): 130 java/lang/IllegalStateException
      // try (128 -> 144): 145 java/lang/IllegalStateException
      // try (134 -> 162): 163 java/lang/IllegalStateException
      // try (149 -> 168): 169 java/lang/IllegalStateException
      // try (178 -> 184): 185 java/lang/IllegalStateException
      // try (191 -> 219): 220 java/lang/IllegalStateException
      // try (210 -> 227): 228 java/lang/IllegalStateException
      // try (249 -> 269): 270 java/lang/IllegalStateException
      // try (274 -> 281): 282 java/lang/IllegalStateException
      // try (296 -> 304): 305 java/lang/IllegalStateException
      // try (298 -> 311): 311 java/lang/IllegalStateException
   }

   private boolean i(Object[] param1) {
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
      // 004: checkcast a/wd
      // 007: astore 3
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast a/wX
      // 00e: astore 8
      // 010: dup
      // 011: bipush 5
      // 012: aaload
      // 013: checkcast java/lang/Integer
      // 016: invokevirtual java/lang/Integer.intValue ()I
      // 019: istore 4
      // 01b: dup
      // 01c: bipush 1
      // 01d: aaload
      // 01e: checkcast a/mL
      // 021: astore 7
      // 023: dup
      // 024: bipush 3
      // 025: aaload
      // 026: checkcast java/lang/Integer
      // 029: invokevirtual java/lang/Integer.intValue ()I
      // 02c: istore 2
      // 02d: dup
      // 02e: bipush 4
      // 02f: aaload
      // 030: checkcast java/lang/Long
      // 033: invokevirtual java/lang/Long.longValue ()J
      // 036: lstore 5
      // 038: pop
      // 039: getstatic a/MK.b J
      // 03c: lload 5
      // 03e: lxor
      // 03f: lstore 5
      // 041: lload 5
      // 043: dup2
      // 044: ldc2_w 1615468861163
      // 047: lxor
      // 048: lstore 9
      // 04a: dup2
      // 04b: ldc2_w 127938687216113
      // 04e: lxor
      // 04f: lstore 11
      // 051: dup2
      // 052: ldc2_w 58410863427281
      // 055: lxor
      // 056: lstore 13
      // 058: pop2
      // 059: iload 2
      // 05a: iload 2
      // 05b: imul
      // 05c: iload 4
      // 05e: iload 4
      // 060: imul
      // 061: iadd
      // 062: i2d
      // 063: dstore 16
      // 065: dload 16
      // 067: invokestatic java/lang/Math.sqrt (D)D
      // 06a: dstore 18
      // 06c: aload 3
      // 06d: ldc2_w -6875941770287551784
      // 070: lload 5
      // 072: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w -6864452632318661888
      // 07a: lload 5
      // 07c: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: aload 8
      // 083: ldc2_w -6870509144575015331
      // 086: lload 5
      // 088: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: i2d
      // 08e: dsub
      // 08f: ldc2_w 0.5
      // 092: dsub
      // 093: dstore 20
      // 095: ldc2_w -6876920344107589406
      // 098: lload 5
      // 09a: invokedynamic Ú (JJ)[I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: aload 3
      // 0a0: ldc2_w -6875941770287551784
      // 0a3: lload 5
      // 0a5: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w -6865212317065112710
      // 0ad: lload 5
      // 0af: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: aload 8
      // 0b6: ldc2_w -6864385801807872323
      // 0b9: lload 5
      // 0bb: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: i2d
      // 0c1: dsub
      // 0c2: ldc2_w 0.5
      // 0c5: dsub
      // 0c6: dstore 22
      // 0c8: astore 15
      // 0ca: ldc2_w 0.3274
      // 0cd: dstore 24
      // 0cf: aload 3
      // 0d0: ldc2_w -6871271803719532709
      // 0d3: lload 5
      // 0d5: invokedynamic ï (Ljava/lang/Object;JJ)F bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: f2d
      // 0db: invokestatic java/lang/Math.toRadians (D)D
      // 0de: dstore 26
      // 0e0: dload 20
      // 0e2: iload 2
      // 0e3: i2d
      // 0e4: dmul
      // 0e5: dload 22
      // 0e7: iload 4
      // 0e9: i2d
      // 0ea: dmul
      // 0eb: dadd
      // 0ec: dload 16
      // 0ee: ddiv
      // 0ef: dstore 28
      // 0f1: dconst_0
      // 0f2: aload 3
      // 0f3: ldc2_w -6864232858647250577
      // 0f6: lload 5
      // 0f8: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w -6864452632318661888
      // 100: lload 5
      // 102: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: iload 2
      // 108: i2d
      // 109: dmul
      // 10a: aload 3
      // 10b: ldc2_w -6864232858647250577
      // 10e: lload 5
      // 110: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w -6865212317065112710
      // 118: lload 5
      // 11a: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: iload 4
      // 121: i2d
      // 122: dmul
      // 123: dadd
      // 124: dload 18
      // 126: ddiv
      // 127: invokestatic java/lang/Math.max (DD)D
      // 12a: dload 24
      // 12c: dadd
      // 12d: dstore 30
      // 12f: dload 22
      // 131: iload 2
      // 132: i2d
      // 133: dmul
      // 134: dload 20
      // 136: iload 4
      // 138: i2d
      // 139: dmul
      // 13a: dsub
      // 13b: dload 18
      // 13d: ddiv
      // 13e: dstore 32
      // 140: aload 3
      // 141: ldc2_w -6864232858647250577
      // 144: lload 5
      // 146: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w -6865212317065112710
      // 14e: lload 5
      // 150: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: dload 26
      // 157: invokestatic java/lang/Math.cos (D)D
      // 15a: dload 24
      // 15c: dmul
      // 15d: dadd
      // 15e: iload 2
      // 15f: i2d
      // 160: dmul
      // 161: aload 3
      // 162: ldc2_w -6864232858647250577
      // 165: lload 5
      // 167: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w -6864452632318661888
      // 16f: lload 5
      // 171: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: dload 26
      // 178: invokestatic java/lang/Math.sin (D)D
      // 17b: dload 24
      // 17d: dmul
      // 17e: dsub
      // 17f: iload 4
      // 181: i2d
      // 182: dmul
      // 183: dsub
      // 184: dload 18
      // 186: ddiv
      // 187: dstore 34
      // 189: aload 3
      // 18a: ldc2_w -6875941770287551784
      // 18d: lload 5
      // 18f: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ldc2_w -6871184909054238022
      // 197: lload 5
      // 199: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: dstore 36
      // 1a0: dload 36
      // 1a2: dstore 38
      // 1a4: ldc2_w 0.42
      // 1a7: dstore 40
      // 1a9: bipush 0
      // 1aa: istore 42
      // 1ac: iload 42
      // 1ae: sipush 4910
      // 1b1: ldc2_w 3391589753512519173
      // 1b4: lload 5
      // 1b6: lxor
      // 1b7: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: if_icmpge 57d
      // 1bf: dload 28
      // 1c1: dload 30
      // 1c3: dload 18
      // 1c5: ddiv
      // 1c6: dadd
      // 1c7: dstore 28
      // 1c9: dload 32
      // 1cb: dload 34
      // 1cd: dadd
      // 1ce: dstore 32
      // 1d0: dload 36
      // 1d2: dload 40
      // 1d4: dadd
      // 1d5: dstore 36
      // 1d7: dload 38
      // 1d9: dload 36
      // 1db: invokestatic java/lang/Math.max (DD)D
      // 1de: dstore 38
      // 1e0: dload 40
      // 1e2: dconst_0
      // 1e3: dcmpg
      // 1e4: aload 15
      // 1e6: lconst_0
      // 1e7: lload 5
      // 1e9: lcmp
      // 1ea: ifge 1f2
      // 1ed: ifnonnull 585
      // 1f0: aload 15
      // 1f2: ifnonnull 215
      // 1f5: goto 203
      // 1f8: ldc2_w -6868714139538066088
      // 1fb: lload 5
      // 1fd: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: ifge 218
      // 206: goto 214
      // 209: ldc2_w -6868714139538066088
      // 20c: lload 5
      // 20e: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: athrow
      // 214: bipush 1
      // 215: goto 219
      // 218: bipush 0
      // 219: istore 43
      // 21b: lconst_1
      // 21c: lload 5
      // 21e: lcmp
      // 21f: ifgt 23a
      // 222: dload 40
      // 224: ldc2_w 0.08
      // 227: aload 15
      // 229: ifnonnull 252
      // 22c: dsub
      // 22d: ldc2_w 0.98
      // 230: lconst_1
      // 231: lload 5
      // 233: lcmp
      // 234: ifge 244
      // 237: dmul
      // 238: dstore 40
      // 23a: dload 30
      // 23c: iload 42
      // 23e: ifne 255
      // 241: ldc2_w 0.546
      // 244: goto 252
      // 247: ldc2_w -6868714139538066088
      // 24a: lload 5
      // 24c: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: athrow
      // 252: goto 258
      // 255: ldc2_w 0.91
      // 258: dmul
      // 259: lconst_0
      // 25a: lload 5
      // 25c: lcmp
      // 25d: ifgt 26d
      // 260: ldc2_w 0.02548
      // 263: aload 15
      // 265: ifnonnull 283
      // 268: dadd
      // 269: dstore 30
      // 26b: dload 34
      // 26d: iload 42
      // 26f: ifne 286
      // 272: ldc2_w 0.546
      // 275: goto 283
      // 278: ldc2_w -6868714139538066088
      // 27b: lload 5
      // 27d: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: athrow
      // 283: goto 289
      // 286: ldc2_w 0.91
      // 289: dmul
      // 28a: dstore 34
      // 28c: dload 28
      // 28e: ldc2_w 0.5
      // 291: dadd
      // 292: ldc2_w 0.3
      // 295: dload 18
      // 297: ddiv
      // 298: dsub
      // 299: invokestatic java/lang/Math.floor (D)D
      // 29c: d2i
      // 29d: istore 44
      // 29f: dload 28
      // 2a1: ldc2_w 0.5
      // 2a4: dadd
      // 2a5: ldc2_w 0.3
      // 2a8: dload 18
      // 2aa: ddiv
      // 2ab: dadd
      // 2ac: invokestatic java/lang/Math.floor (D)D
      // 2af: d2i
      // 2b0: istore 45
      // 2b2: iload 45
      // 2b4: aload 15
      // 2b6: ifnonnull 2da
      // 2b9: bipush 5
      // 2ba: if_icmple 2db
      // 2bd: goto 2cb
      // 2c0: ldc2_w -6868714139538066088
      // 2c3: lload 5
      // 2c5: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: athrow
      // 2cb: bipush 0
      // 2cc: goto 2da
      // 2cf: ldc2_w -6868714139538066088
      // 2d2: lload 5
      // 2d4: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: athrow
      // 2da: ireturn
      // 2db: aload 0
      // 2dc: aload 3
      // 2dd: iload 44
      // 2df: lload 13
      // 2e1: bipush 3
      // 2e2: anewarray 4
      // 2e5: dup_x2
      // 2e6: dup_x2
      // 2e7: pop
      // 2e8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2eb: bipush 2
      // 2ec: swap
      // 2ed: aastore
      // 2ee: dup_x1
      // 2ef: swap
      // 2f0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2f3: bipush 1
      // 2f4: swap
      // 2f5: aastore
      // 2f6: dup_x1
      // 2f7: swap
      // 2f8: bipush 0
      // 2f9: swap
      // 2fa: aastore
      // 2fb: invokevirtual a/MK.Z ([Ljava/lang/Object;)D
      // 2fe: aload 0
      // 2ff: aload 3
      // 300: iload 45
      // 302: lload 13
      // 304: bipush 3
      // 305: anewarray 4
      // 308: dup_x2
      // 309: dup_x2
      // 30a: pop
      // 30b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30e: bipush 2
      // 30f: swap
      // 310: aastore
      // 311: dup_x1
      // 312: swap
      // 313: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 316: bipush 1
      // 317: swap
      // 318: aastore
      // 319: dup_x1
      // 31a: swap
      // 31b: bipush 0
      // 31c: swap
      // 31d: aastore
      // 31e: invokevirtual a/MK.Z ([Ljava/lang/Object;)D
      // 321: invokestatic java/lang/Math.max (DD)D
      // 324: dstore 46
      // 326: aload 15
      // 328: lconst_1
      // 329: lload 5
      // 32b: lcmp
      // 32c: ifge 57a
      // 32f: ifnonnull 578
      // 332: iload 43
      // 334: ifeq 575
      // 337: goto 345
      // 33a: ldc2_w -6868714139538066088
      // 33d: lload 5
      // 33f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: athrow
      // 345: dload 36
      // 347: dload 46
      // 349: aload 15
      // 34b: ifnonnull 384
      // 34e: goto 35c
      // 351: ldc2_w -6868714139538066088
      // 354: lload 5
      // 356: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: athrow
      // 35c: dcmpg
      // 35d: ifgt 575
      // 360: goto 36e
      // 363: ldc2_w -6868714139538066088
      // 366: lload 5
      // 368: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36d: athrow
      // 36e: dload 38
      // 370: dload 46
      // 372: dsub
      // 373: ldc2_w 3.5
      // 376: goto 384
      // 379: ldc2_w -6868714139538066088
      // 37c: lload 5
      // 37e: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: athrow
      // 384: dcmpg
      // 385: dup
      // 386: istore 48
      // 388: aload 15
      // 38a: ifnonnull 3dc
      // 38d: ifge 3bd
      // 390: goto 39e
      // 393: ldc2_w -6868714139538066088
      // 396: lload 5
      // 398: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: athrow
      // 39e: iload 48
      // 3a0: sipush 12287
      // 3a3: ldc2_w 1051476519539825379
      // 3a6: lload 5
      // 3a8: lxor
      // 3a9: lconst_1
      // 3aa: lload 5
      // 3ac: lcmp
      // 3ad: ifge 3c8
      // 3b0: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b5: ixor
      // 3b6: istore 49
      // 3b8: aload 15
      // 3ba: ifnull 586
      // 3bd: iload 48
      // 3bf: sipush 12935
      // 3c2: ldc2_w 5908317017293342714
      // 3c5: lload 5
      // 3c7: lxor
      // 3c8: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: ixor
      // 3ce: goto 3dc
      // 3d1: ldc2_w -6868714139538066088
      // 3d4: lload 5
      // 3d6: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: athrow
      // 3dc: istore 49
      // 3de: aload 15
      // 3e0: ifnull 586
      // 3e3: dload 46
      // 3e5: ldc2_w 0.5
      // 3e8: dadd
      // 3e9: aload 0
      // 3ea: lload 11
      // 3ec: bipush 1
      // 3ed: anewarray 4
      // 3f0: dup_x2
      // 3f1: dup_x2
      // 3f2: pop
      // 3f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f6: bipush 0
      // 3f7: swap
      // 3f8: aastore
      // 3f9: invokevirtual a/MK.h ([Ljava/lang/Object;)I
      // 3fc: i2d
      // 3fd: dcmpl
      // 3fe: aload 15
      // 400: ifnonnull 465
      // 403: lconst_0
      // 404: lload 5
      // 406: lcmp
      // 407: ifgt 59a
      // 40a: goto 418
      // 40d: ldc2_w -6868714139538066088
      // 410: lload 5
      // 412: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: athrow
      // 418: dup
      // 419: lconst_0
      // 41a: lload 5
      // 41c: lcmp
      // 41d: ifge 456
      // 420: istore 48
      // 422: iflt 446
      // 425: iload 48
      // 427: sipush 19550
      // 42a: ldc2_w 5561391794310035740
      // 42d: ldc2_w -2657223587201784620
      // 430: lload 5
      // 432: lcmp
      // 433: ifgt 594
      // 436: lload 5
      // 438: lxor
      // 439: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: ixor
      // 43f: istore 49
      // 441: aload 15
      // 443: ifnull 586
      // 446: iload 48
      // 448: sipush 5060
      // 44b: ldc2_w 1001083132344723189
      // 44e: lload 5
      // 450: lxor
      // 451: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 456: ixor
      // 457: goto 465
      // 45a: ldc2_w -6868714139538066088
      // 45d: lload 5
      // 45f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 464: athrow
      // 465: istore 49
      // 467: aload 15
      // 469: ifnull 586
      // 46c: aload 7
      // 46e: aload 8
      // 470: ldc2_w -6870509144575015331
      // 473: lload 5
      // 475: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47a: i2d
      // 47b: ldc2_w 0.5
      // 47e: dadd
      // 47f: dload 28
      // 481: iload 2
      // 482: i2d
      // 483: dmul
      // 484: dadd
      // 485: dload 32
      // 487: iload 4
      // 489: i2d
      // 48a: dmul
      // 48b: dload 18
      // 48d: ddiv
      // 48e: dsub
      // 48f: aload 8
      // 491: ldc2_w -6864385801807872323
      // 494: lload 5
      // 496: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49b: i2d
      // 49c: ldc2_w 0.5
      // 49f: dadd
      // 4a0: dload 28
      // 4a2: iload 4
      // 4a4: i2d
      // 4a5: dmul
      // 4a6: dadd
      // 4a7: dload 32
      // 4a9: iload 2
      // 4aa: i2d
      // 4ab: dmul
      // 4ac: dload 18
      // 4ae: ddiv
      // 4af: dadd
      // 4b0: lload 9
      // 4b2: dup2_x2
      // 4b3: pop2
      // 4b4: dload 46
      // 4b6: bipush 5
      // 4b7: anewarray 4
      // 4ba: dup_x2
      // 4bb: dup_x2
      // 4bc: pop
      // 4bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c0: bipush 4
      // 4c1: swap
      // 4c2: aastore
      // 4c3: dup_x2
      // 4c4: dup_x2
      // 4c5: pop
      // 4c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c9: bipush 3
      // 4ca: swap
      // 4cb: aastore
      // 4cc: dup_x2
      // 4cd: dup_x2
      // 4ce: pop
      // 4cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d2: bipush 2
      // 4d3: swap
      // 4d4: aastore
      // 4d5: dup_x2
      // 4d6: dup_x2
      // 4d7: pop
      // 4d8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4db: bipush 1
      // 4dc: swap
      // 4dd: aastore
      // 4de: dup_x1
      // 4df: swap
      // 4e0: bipush 0
      // 4e1: swap
      // 4e2: aastore
      // 4e3: ldc2_w -6863763443858659116
      // 4e6: lload 5
      // 4e8: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: dup
      // 4ee: aload 15
      // 4f0: ifnonnull 555
      // 4f3: ldc2_w -8622000423995981655
      // 4f6: lload 5
      // 4f8: lcmp
      // 4f9: ifge 599
      // 4fc: goto 50a
      // 4ff: ldc2_w -6868714139538066088
      // 502: lload 5
      // 504: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 509: athrow
      // 50a: istore 48
      // 50c: lconst_1
      // 50d: lload 5
      // 50f: lcmp
      // 510: ifgt 539
      // 513: ifeq 537
      // 516: iload 48
      // 518: lload 5
      // 51a: ldc2_w -4407457263496732062
      // 51d: lcmp
      // 51e: iflt 59a
      // 521: sipush 3852
      // 524: ldc2_w 2490680001775794743
      // 527: lload 5
      // 529: lxor
      // 52a: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52f: ixor
      // 530: istore 49
      // 532: aload 15
      // 534: ifnull 586
      // 537: iload 48
      // 539: sipush 28960
      // 53c: ldc2_w 371641644029838355
      // 53f: lload 5
      // 541: lxor
      // 542: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: goto 555
      // 54a: ldc2_w -6868714139538066088
      // 54d: lload 5
      // 54f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 554: athrow
      // 555: ixor
      // 556: lload 5
      // 558: lconst_1
      // 559: lcmp
      // 55a: iflt 59a
      // 55d: istore 49
      // 55f: aload 15
      // 561: ifnull 586
      // 564: bipush 1
      // 565: goto 574
      // 568: ldc2_w -6868714139538066088
      // 56b: lload 5
      // 56d: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 572: athrow
      // 573: bipush 0
      // 574: ireturn
      // 575: iinc 42 1
      // 578: aload 15
      // 57a: ifnull 1ac
      // 57d: lload 5
      // 57f: lconst_0
      // 580: lcmp
      // 581: iflt 1e0
      // 584: bipush 0
      // 585: ireturn
      // 586: iload 49
      // 588: iload 48
      // 58a: ixor
      // 58b: sipush 3852
      // 58e: ldc2_w 2490680001775794743
      // 591: lload 5
      // 593: lxor
      // 594: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 599: ixor
      // 59a: tableswitch 38 0 5 -54 -439 -302 -39 -39 -39
      // 5c0: aconst_null
      // 5c1: athrow
      // try (235 -> 246): 247 java/lang/IllegalStateException
      // try (244 -> 252): 253 java/lang/IllegalStateException
      // try (277 -> 281): 282 java/lang/IllegalStateException
      // try (298 -> 302): 303 java/lang/IllegalStateException
      // try (331 -> 336): 337 java/lang/IllegalStateException
      // try (334 -> 342): 343 java/lang/IllegalStateException
      // try (400 -> 408): 409 java/lang/IllegalStateException
      // try (406 -> 417): 418 java/lang/IllegalStateException
      // try (413 -> 424): 425 java/lang/IllegalStateException
      // try (422 -> 433): 434 java/lang/IllegalStateException
      // try (441 -> 444): 445 java/lang/IllegalStateException
      // try (461 -> 470): 471 java/lang/IllegalStateException
      // try (476 -> 497): 502 java/lang/IllegalStateException
      // try (525 -> 534): 535 java/lang/IllegalStateException
      // try (540 -> 626): 631 java/lang/IllegalStateException
      // try (653 -> 661): 662 java/lang/IllegalStateException
      // try (672 -> 676): 676 java/lang/IllegalStateException
   }

   private static boolean C7(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 4
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 7
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Double
      // 12: invokevirtual java/lang/Double.doubleValue ()D
      // 15: dstore 1
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast java/lang/Long
      // 1c: invokevirtual java/lang/Long.longValue ()J
      // 1f: lstore 3
      // 20: dup
      // 21: bipush 3
      // 22: aaload
      // 23: checkcast java/lang/Double
      // 26: invokevirtual java/lang/Double.doubleValue ()D
      // 29: dstore 5
      // 2b: pop
      // 2c: getstatic a/MK.b J
      // 2f: lload 3
      // 30: lxor
      // 31: lstore 3
      // 32: dload 7
      // 34: ldc2_w 0.5
      // 37: dadd
      // 38: invokestatic java/lang/Math.floor (D)D
      // 3b: d2i
      // 3c: istore 11
      // 3e: ldc2_w 0.19999999999999998
      // 41: dstore 12
      // 43: ldc2_w -3576588243796423121
      // 46: lload 3
      // 47: invokedynamic Ú (JJ)[I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: dload 1
      // 4d: dload 12
      // 4f: dsub
      // 50: invokestatic java/lang/Math.floor (D)D
      // 53: d2i
      // 54: istore 14
      // 56: astore 10
      // 58: iload 14
      // 5a: dload 1
      // 5b: dload 12
      // 5d: dadd
      // 5e: invokestatic java/lang/Math.floor (D)D
      // 61: d2i
      // 62: if_icmpgt dd
      // 65: dload 5
      // 67: dload 12
      // 69: dsub
      // 6a: invokestatic java/lang/Math.floor (D)D
      // 6d: d2i
      // 6e: aload 10
      // 70: ifnonnull de
      // 73: istore 15
      // 75: iload 15
      // 77: dload 5
      // 79: dload 12
      // 7b: dadd
      // 7c: invokestatic java/lang/Math.floor (D)D
      // 7f: d2i
      // 80: if_icmpgt cf
      // 83: aload 10
      // 85: lload 3
      // 86: lconst_0
      // 87: lcmp
      // 88: iflt da
      // 8b: ifnonnull d8
      // 8e: aload 0
      // 8f: bipush 0
      // 90: aaload
      // 91: checkcast a/mL
      // 94: iload 14
      // 96: iload 11
      // 98: iload 15
      // 9a: ldc2_w -3574810074864916698
      // 9d: lload 3
      // 9e: invokedynamic ï (Ljava/lang/Object;IIIJJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: aload 10
      // a5: ifnonnull c6
      // a8: goto b5
      // ab: ldc2_w -3575771856335856747
      // ae: lload 3
      // af: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: ifeq c7
      // b8: goto c5
      // bb: ldc2_w -3575771856335856747
      // be: lload 3
      // bf: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: athrow
      // c5: bipush 1
      // c6: ireturn
      // c7: iinc 15 1
      // ca: aload 10
      // cc: ifnull 75
      // cf: lconst_1
      // d0: lload 3
      // d1: lcmp
      // d2: ifge 83
      // d5: iinc 14 1
      // d8: aload 10
      // da: ifnull 58
      // dd: bipush 0
      // de: ireturn
      // try (70 -> 88): 89 java/lang/IllegalStateException
      // try (76 -> 94): 95 java/lang/IllegalStateException
   }

   private native int h(Object[] var1);

   private native double Z(Object[] var1);

   private native boolean n(Object[] var1);

   private native boolean y(Object[] var1);

   private native boolean s(Object[] var1);

   private native boolean V(Object[] var1);

   private native boolean t(Object[] var1);

   private native va q(Object[] var1);

   private native @Nullable mz L(Object[] var1);

   private static native wX e(Object[] var0);

   private native va C(Object[] var1);

   private static native boolean C(Object[] var0);

   private native va n(Object[] var1);

   private static native va v(Object[] var0);

   private static native va j(Object[] var0);

   private static native boolean v(Object[] var0);

   private static native mz s(Object[] var0);

   private static native boolean k(Object[] var0);

   private static native boolean E(Object[] var0);

   private static native mz x(Object[] var0);

   private native va x(Object[] var1);

   private static native boolean D(Object[] var0);

   private static native double K(Object[] var0);

   private va i(Object[] param1) {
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
      // 004: checkcast a/wd
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast a/cw
      // 00f: astore 6
      // 011: dup
      // 012: bipush 0
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 2
      // 01b: dup
      // 01c: bipush 4
      // 01d: aaload
      // 01e: checkcast a/mL
      // 021: astore 5
      // 023: dup
      // 024: bipush 2
      // 025: aaload
      // 026: checkcast a/wX
      // 029: astore 7
      // 02b: pop
      // 02c: getstatic a/MK.b J
      // 02f: lload 2
      // 030: lxor
      // 031: lstore 2
      // 032: lload 2
      // 033: dup2
      // 034: ldc2_w 129329686734024
      // 037: lxor
      // 038: lstore 8
      // 03a: dup2
      // 03b: ldc2_w 47035420397214
      // 03e: lxor
      // 03f: lstore 10
      // 041: dup2
      // 042: ldc2_w 106716980339275
      // 045: lxor
      // 046: lstore 12
      // 048: dup2
      // 049: ldc2_w 74594928876695
      // 04c: lxor
      // 04d: lstore 14
      // 04f: dup2
      // 050: ldc2_w 55884833954466
      // 053: lxor
      // 054: lstore 16
      // 056: dup2
      // 057: ldc2_w 69762639672831
      // 05a: lxor
      // 05b: lstore 18
      // 05d: dup2
      // 05e: ldc2_w 24906512562178
      // 061: lxor
      // 062: lstore 20
      // 064: dup2
      // 065: ldc2_w 69576313527311
      // 068: lxor
      // 069: lstore 22
      // 06b: pop2
      // 06c: aload 6
      // 06e: ldc2_w -2520916771226363534
      // 071: lload 2
      // 072: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: aload 7
      // 079: ldc2_w -2514573055259116576
      // 07c: lload 2
      // 07d: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: isub
      // 083: invokestatic java/lang/Integer.signum (I)I
      // 086: istore 28
      // 088: ldc2_w -2509287753309151905
      // 08b: lload 2
      // 08c: invokedynamic Ú (JJ)[I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: aload 6
      // 093: ldc2_w -2521825563969664120
      // 096: lload 2
      // 097: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: aload 7
      // 09e: ldc2_w -2521540734154456320
      // 0a1: lload 2
      // 0a2: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: isub
      // 0a8: invokestatic java/lang/Integer.signum (I)I
      // 0ab: istore 29
      // 0ad: astore 27
      // 0af: iload 28
      // 0b1: aload 27
      // 0b3: ifnonnull 132
      // 0b6: ifne 127
      // 0b9: goto 0c6
      // 0bc: ldc2_w -2517492858086553371
      // 0bf: lload 2
      // 0c0: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: iload 29
      // 0c8: aload 27
      // 0ca: ifnonnull 132
      // 0cd: goto 0da
      // 0d0: ldc2_w -2517492858086553371
      // 0d3: lload 2
      // 0d4: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: ifne 127
      // 0dd: goto 0ea
      // 0e0: ldc2_w -2517492858086553371
      // 0e3: lload 2
      // 0e4: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: aload 0
      // 0eb: lload 8
      // 0ed: aload 4
      // 0ef: bipush 2
      // 0f0: anewarray 4
      // 0f3: dup_x1
      // 0f4: swap
      // 0f5: bipush 1
      // 0f6: swap
      // 0f7: aastore
      // 0f8: dup_x2
      // 0f9: dup_x2
      // 0fa: pop
      // 0fb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fe: bipush 0
      // 0ff: swap
      // 100: aastore
      // 101: invokevirtual a/MK.L ([Ljava/lang/Object;)La/mz;
      // 104: astore 30
      // 106: aload 30
      // 108: ifnonnull 11b
      // 10b: invokestatic a/va.l ()La/va;
      // 10e: goto 126
      // 111: ldc2_w -2517492858086553371
      // 114: lload 2
      // 115: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: invokestatic a/va.U ()La/EM;
      // 11e: aload 30
      // 120: invokevirtual a/EM.S (La/mz;)La/EM;
      // 123: invokevirtual a/EM.C ()La/va;
      // 126: areturn
      // 127: aload 6
      // 129: ldc2_w -2520916771226363534
      // 12c: lload 2
      // 12d: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: i2d
      // 133: ldc2_w 0.5
      // 136: dadd
      // 137: aload 4
      // 139: ldc2_w -2508854537256233115
      // 13c: lload 2
      // 13d: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ldc2_w -2521472873417353539
      // 145: lload 2
      // 146: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: dsub
      // 14c: iload 28
      // 14e: i2d
      // 14f: dmul
      // 150: aload 6
      // 152: ldc2_w -2521825563969664120
      // 155: lload 2
      // 156: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: i2d
      // 15c: ldc2_w 0.5
      // 15f: dadd
      // 160: aload 4
      // 162: ldc2_w -2508854537256233115
      // 165: lload 2
      // 166: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w -2520713206100857145
      // 16e: lload 2
      // 16f: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: dsub
      // 175: iload 29
      // 177: i2d
      // 178: dmul
      // 179: dadd
      // 17a: dstore 30
      // 17c: aload 4
      // 17e: ldc2_w -2521974138989558574
      // 181: lload 2
      // 182: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc2_w -2521472873417353539
      // 18a: lload 2
      // 18b: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: iload 28
      // 192: i2d
      // 193: dmul
      // 194: aload 4
      // 196: ldc2_w -2521974138989558574
      // 199: lload 2
      // 19a: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ldc2_w -2520713206100857145
      // 1a2: lload 2
      // 1a3: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: iload 29
      // 1aa: i2d
      // 1ab: dmul
      // 1ac: dadd
      // 1ad: dstore 32
      // 1af: aload 4
      // 1b1: ldc2_w -2516055485485699939
      // 1b4: lload 2
      // 1b5: invokedynamic ï (Ljava/lang/Object;JJ)La/wX; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: astore 34
      // 1bc: aload 4
      // 1be: ldc2_w -2521131641679186705
      // 1c1: lload 2
      // 1c2: invokedynamic ï (Ljava/lang/Object;JJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: dup
      // 1c8: istore 39
      // 1ca: aload 27
      // 1cc: ifnonnull 219
      // 1cf: ifeq 1fc
      // 1d2: goto 1df
      // 1d5: ldc2_w -2517492858086553371
      // 1d8: lload 2
      // 1d9: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: athrow
      // 1df: iload 39
      // 1e1: sipush 6410
      // 1e4: ldc2_w 4623976348298187259
      // 1e7: lload 2
      // 1e8: lxor
      // 1e9: lconst_1
      // 1ea: lload 2
      // 1eb: lcmp
      // 1ec: ifgt 206
      // 1ef: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: ixor
      // 1f5: istore 40
      // 1f7: aload 27
      // 1f9: ifnull 686
      // 1fc: iload 39
      // 1fe: sipush 28259
      // 201: ldc2_w 6511592620315862724
      // 204: lload 2
      // 205: lxor
      // 206: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ixor
      // 20c: goto 219
      // 20f: ldc2_w -2517492858086553371
      // 212: lload 2
      // 213: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: athrow
      // 219: istore 40
      // 21b: lload 2
      // 21c: lconst_1
      // 21d: lcmp
      // 21e: ifle 226
      // 221: aload 27
      // 223: ifnull 686
      // 226: aload 34
      // 228: ldc2_w -2513199399529474344
      // 22b: lload 2
      // 22c: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: aload 27
      // 233: ifnonnull 27c
      // 236: lconst_0
      // 237: lload 2
      // 238: lcmp
      // 239: ifgt 2db
      // 23c: goto 249
      // 23f: ldc2_w -2517492858086553371
      // 242: lload 2
      // 243: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: athrow
      // 249: aload 6
      // 24b: ldc2_w -2515084644575133834
      // 24e: lload 2
      // 24f: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: if_icmple 485
      // 257: goto 264
      // 25a: ldc2_w -2517492858086553371
      // 25d: lload 2
      // 25e: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: athrow
      // 264: aload 34
      // 266: ldc2_w -2513199399529474344
      // 269: lload 2
      // 26a: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: goto 27c
      // 272: ldc2_w -2517492858086553371
      // 275: lload 2
      // 276: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: athrow
      // 27c: aload 7
      // 27e: ldc2_w -2513199399529474344
      // 281: lload 2
      // 282: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: lconst_0
      // 288: lload 2
      // 289: lcmp
      // 28a: ifgt 296
      // 28d: swap
      // 28e: aload 27
      // 290: ifnonnull 2da
      // 293: dup_x1
      // 294: istore 39
      // 296: lconst_1
      // 297: lload 2
      // 298: lcmp
      // 299: ifgt 2cd
      // 29c: if_icmplt 2be
      // 29f: iload 39
      // 2a1: sipush 14733
      // 2a4: lload 2
      // 2a5: ldc2_w -3982491662662672806
      // 2a8: lcmp
      // 2a9: iflt 698
      // 2ac: ldc2_w 8193037330838368634
      // 2af: lload 2
      // 2b0: lxor
      // 2b1: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: ixor
      // 2b7: istore 40
      // 2b9: aload 27
      // 2bb: ifnull 686
      // 2be: iload 39
      // 2c0: sipush 9596
      // 2c3: ldc2_w 2833158143662304722
      // 2c6: lload 2
      // 2c7: lxor
      // 2c8: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: goto 2da
      // 2d0: ldc2_w -2517492858086553371
      // 2d3: lload 2
      // 2d4: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: athrow
      // 2da: ixor
      // 2db: lconst_0
      // 2dc: lload 2
      // 2dd: lcmp
      // 2de: ifge 699
      // 2e1: istore 40
      // 2e3: aload 27
      // 2e5: ifnull 686
      // 2e8: dload 30
      // 2ea: dconst_0
      // 2eb: dcmpg
      // 2ec: aload 27
      // 2ee: ifnonnull 32e
      // 2f1: lload 2
      // 2f2: ldc2_w 4585845881262468535
      // 2f5: lcmp
      // 2f6: ifgt 32e
      // 2f9: goto 306
      // 2fc: ldc2_w -2517492858086553371
      // 2ff: lload 2
      // 300: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: athrow
      // 306: iflt 445
      // 309: goto 316
      // 30c: ldc2_w -2517492858086553371
      // 30f: lload 2
      // 310: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: athrow
      // 316: aload 34
      // 318: ldc2_w -2514573055259116576
      // 31b: lload 2
      // 31c: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: goto 32e
      // 324: ldc2_w -2517492858086553371
      // 327: lload 2
      // 328: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: athrow
      // 32e: aload 6
      // 330: aload 27
      // 332: ifnonnull 37a
      // 335: ldc2_w -2520916771226363534
      // 338: lload 2
      // 339: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: if_icmpne 485
      // 341: goto 34e
      // 344: ldc2_w -2517492858086553371
      // 347: lload 2
      // 348: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: athrow
      // 34e: aload 34
      // 350: ldc2_w -2521540734154456320
      // 353: lload 2
      // 354: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: aload 27
      // 35b: ifnonnull 3cc
      // 35e: goto 36b
      // 361: ldc2_w -2517492858086553371
      // 364: lload 2
      // 365: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: athrow
      // 36b: aload 6
      // 36d: goto 37a
      // 370: ldc2_w -2517492858086553371
      // 373: lload 2
      // 374: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: athrow
      // 37a: ldc2_w -2521825563969664120
      // 37d: lload 2
      // 37e: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: swap
      // 384: lload 2
      // 385: ldc2_w 3172514609203081844
      // 388: lcmp
      // 389: ifge 3be
      // 38c: dup_x1
      // 38d: istore 39
      // 38f: if_icmpne 3af
      // 392: iload 39
      // 394: sipush 5218
      // 397: ldc2_w 7786447941153889416
      // 39a: lload 2
      // 39b: lxor
      // 39c: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: lconst_1
      // 3a2: lload 2
      // 3a3: lcmp
      // 3a4: ifge 698
      // 3a7: ixor
      // 3a8: istore 40
      // 3aa: aload 27
      // 3ac: ifnull 686
      // 3af: iload 39
      // 3b1: sipush 8800
      // 3b4: ldc2_w 3993335449452489390
      // 3b7: lload 2
      // 3b8: lxor
      // 3b9: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: ixor
      // 3bf: goto 3cc
      // 3c2: ldc2_w -2517492858086553371
      // 3c5: lload 2
      // 3c6: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cb: athrow
      // 3cc: istore 40
      // 3ce: lload 2
      // 3cf: lconst_0
      // 3d0: lcmp
      // 3d1: ifle 3d9
      // 3d4: aload 27
      // 3d6: ifnull 686
      // 3d9: dload 30
      // 3db: ldc2_w 0.12
      // 3de: dcmpg
      // 3df: lload 2
      // 3e0: ldc2_w -6252485161325734722
      // 3e3: lcmp
      // 3e4: ifle 442
      // 3e7: aload 27
      // 3e9: ifnonnull 442
      // 3ec: goto 3f9
      // 3ef: ldc2_w -2517492858086553371
      // 3f2: lload 2
      // 3f3: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: athrow
      // 3f9: ifge 485
      // 3fc: goto 409
      // 3ff: ldc2_w -2517492858086553371
      // 402: lload 2
      // 403: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 408: athrow
      // 409: aload 5
      // 40b: aload 6
      // 40d: ldc2_w -2520916771226363534
      // 410: lload 2
      // 411: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: aload 6
      // 418: ldc2_w -2515084644575133834
      // 41b: lload 2
      // 41c: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: aload 6
      // 423: ldc2_w -2521825563969664120
      // 426: lload 2
      // 427: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42c: ldc2_w -2515646094910609577
      // 42f: lload 2
      // 430: invokedynamic ï (Ljava/lang/Object;IIIJJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: goto 442
      // 438: ldc2_w -2517492858086553371
      // 43b: lload 2
      // 43c: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 441: athrow
      // 442: ifeq 485
      // 445: invokestatic a/va.U ()La/EM;
      // 448: invokevirtual a/EM.w ()La/EM;
      // 44b: lload 22
      // 44d: aload 4
      // 44f: aload 6
      // 451: ldc2_w -2515696967535764557
      // 454: lload 2
      // 455: invokedynamic ï (Ljava/lang/Object;JJ)La/wX; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45a: bipush 3
      // 45b: anewarray 4
      // 45e: dup_x1
      // 45f: swap
      // 460: bipush 2
      // 461: swap
      // 462: aastore
      // 463: dup_x1
      // 464: swap
      // 465: bipush 1
      // 466: swap
      // 467: aastore
      // 468: dup_x2
      // 469: dup_x2
      // 46a: pop
      // 46b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 46e: bipush 0
      // 46f: swap
      // 470: aastore
      // 471: invokestatic a/MK.f ([Ljava/lang/Object;)La/mz;
      // 474: invokevirtual a/EM.S (La/mz;)La/EM;
      // 477: invokevirtual a/EM.C ()La/va;
      // 47a: areturn
      // 47b: ldc2_w -2517492858086553371
      // 47e: lload 2
      // 47f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: athrow
      // 485: aload 0
      // 486: aload 6
      // 488: aload 7
      // 48a: lload 12
      // 48c: aload 4
      // 48e: aload 5
      // 490: bipush 5
      // 491: anewarray 4
      // 494: dup_x1
      // 495: swap
      // 496: bipush 4
      // 497: swap
      // 498: aastore
      // 499: dup_x1
      // 49a: swap
      // 49b: bipush 3
      // 49c: swap
      // 49d: aastore
      // 49e: dup_x2
      // 49f: dup_x2
      // 4a0: pop
      // 4a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a4: bipush 2
      // 4a5: swap
      // 4a6: aastore
      // 4a7: dup_x1
      // 4a8: swap
      // 4a9: bipush 1
      // 4aa: swap
      // 4ab: aastore
      // 4ac: dup_x1
      // 4ad: swap
      // 4ae: bipush 0
      // 4af: swap
      // 4b0: aastore
      // 4b1: invokevirtual a/MK.O ([Ljava/lang/Object;)La/va;
      // 4b4: astore 35
      // 4b6: aload 35
      // 4b8: aload 27
      // 4ba: ifnonnull 4cf
      // 4bd: ifnull 4d0
      // 4c0: goto 4cd
      // 4c3: ldc2_w -2517492858086553371
      // 4c6: lload 2
      // 4c7: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cc: athrow
      // 4cd: aload 35
      // 4cf: areturn
      // 4d0: invokestatic a/va.U ()La/EM;
      // 4d3: lload 22
      // 4d5: aload 4
      // 4d7: aload 6
      // 4d9: aload 7
      // 4db: lload 16
      // 4dd: bipush 3
      // 4de: anewarray 4
      // 4e1: dup_x2
      // 4e2: dup_x2
      // 4e3: pop
      // 4e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e7: bipush 2
      // 4e8: swap
      // 4e9: aastore
      // 4ea: dup_x1
      // 4eb: swap
      // 4ec: bipush 1
      // 4ed: swap
      // 4ee: aastore
      // 4ef: dup_x1
      // 4f0: swap
      // 4f1: bipush 0
      // 4f2: swap
      // 4f3: aastore
      // 4f4: invokestatic a/MK.e ([Ljava/lang/Object;)La/wX;
      // 4f7: bipush 3
      // 4f8: anewarray 4
      // 4fb: dup_x1
      // 4fc: swap
      // 4fd: bipush 2
      // 4fe: swap
      // 4ff: aastore
      // 500: dup_x1
      // 501: swap
      // 502: bipush 1
      // 503: swap
      // 504: aastore
      // 505: dup_x2
      // 506: dup_x2
      // 507: pop
      // 508: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50b: bipush 0
      // 50c: swap
      // 50d: aastore
      // 50e: invokestatic a/MK.f ([Ljava/lang/Object;)La/mz;
      // 511: invokevirtual a/EM.S (La/mz;)La/EM;
      // 514: astore 36
      // 516: aload 4
      // 518: lload 2
      // 519: ldc2_w 5167471644656060538
      // 51c: lcmp
      // 51d: ifgt 56f
      // 520: aload 27
      // 522: ifnonnull 56f
      // 525: aload 5
      // 527: aload 6
      // 529: astore 24
      // 52b: astore 25
      // 52d: astore 26
      // 52f: lload 10
      // 531: aload 26
      // 533: aload 25
      // 535: aload 24
      // 537: bipush 4
      // 538: anewarray 4
      // 53b: dup_x1
      // 53c: swap
      // 53d: bipush 3
      // 53e: swap
      // 53f: aastore
      // 540: dup_x1
      // 541: swap
      // 542: bipush 2
      // 543: swap
      // 544: aastore
      // 545: dup_x1
      // 546: swap
      // 547: bipush 1
      // 548: swap
      // 549: aastore
      // 54a: dup_x2
      // 54b: dup_x2
      // 54c: pop
      // 54d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 550: bipush 0
      // 551: swap
      // 552: aastore
      // 553: invokestatic a/MK.e ([Ljava/lang/Object;)Z
      // 556: ifeq 56d
      // 559: aload 36
      // 55b: bipush 1
      // 55c: invokevirtual a/EM.s (Z)La/EM;
      // 55f: invokevirtual a/EM.C ()La/va;
      // 562: areturn
      // 563: ldc2_w -2517492858086553371
      // 566: lload 2
      // 567: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56c: athrow
      // 56d: aload 4
      // 56f: aload 27
      // 571: ifnonnull 5c6
      // 574: ldc2_w -2521131641679186705
      // 577: lload 2
      // 578: invokedynamic ï (Ljava/lang/Object;JJ)Z bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57d: ifeq 5c4
      // 580: goto 58d
      // 583: ldc2_w -2517492858086553371
      // 586: lload 2
      // 587: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58c: athrow
      // 58d: ldc2_w 0.12
      // 590: ldc2_w 0.04
      // 593: dload 30
      // 595: ldc2_w 0.15
      // 598: dmul
      // 599: invokestatic java/lang/Math.max (DD)D
      // 59c: invokestatic java/lang/Math.min (DD)D
      // 59f: dstore 37
      // 5a1: dload 32
      // 5a3: dload 37
      // 5a5: dcmpl
      // 5a6: ifle 5bb
      // 5a9: aload 36
      // 5ab: invokevirtual a/EM.C ()La/va;
      // 5ae: goto 5c3
      // 5b1: ldc2_w -2517492858086553371
      // 5b4: lload 2
      // 5b5: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ba: athrow
      // 5bb: aload 36
      // 5bd: invokevirtual a/EM.w ()La/EM;
      // 5c0: invokevirtual a/EM.C ()La/va;
      // 5c3: areturn
      // 5c4: aload 4
      // 5c6: aload 5
      // 5c8: aload 6
      // 5ca: astore 24
      // 5cc: astore 25
      // 5ce: astore 26
      // 5d0: lload 18
      // 5d2: aload 26
      // 5d4: aload 25
      // 5d6: aload 24
      // 5d8: bipush 4
      // 5d9: anewarray 4
      // 5dc: dup_x1
      // 5dd: swap
      // 5de: bipush 3
      // 5df: swap
      // 5e0: aastore
      // 5e1: dup_x1
      // 5e2: swap
      // 5e3: bipush 2
      // 5e4: swap
      // 5e5: aastore
      // 5e6: dup_x1
      // 5e7: swap
      // 5e8: bipush 1
      // 5e9: swap
      // 5ea: aastore
      // 5eb: lload 2
      // 5ec: ldc2_w -4050693048345547268
      // 5ef: lcmp
      // 5f0: iflt 679
      // 5f3: dup_x2
      // 5f4: dup_x2
      // 5f5: pop
      // 5f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f9: bipush 0
      // 5fa: swap
      // 5fb: aastore
      // 5fc: invokestatic a/MK.Z ([Ljava/lang/Object;)Z
      // 5ff: ifeq 612
      // 602: aload 36
      // 604: invokevirtual a/EM.C ()La/va;
      // 607: areturn
      // 608: ldc2_w -2517492858086553371
      // 60b: lload 2
      // 60c: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 611: athrow
      // 612: lload 20
      // 614: aload 36
      // 616: dload 30
      // 618: dload 32
      // 61a: lload 14
      // 61c: aload 4
      // 61e: aload 6
      // 620: ldc2_w -2515084644575133834
      // 623: lload 2
      // 624: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 629: bipush 3
      // 62a: anewarray 4
      // 62d: dup_x1
      // 62e: swap
      // 62f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 632: bipush 2
      // 633: swap
      // 634: aastore
      // 635: dup_x1
      // 636: swap
      // 637: bipush 1
      // 638: swap
      // 639: aastore
      // 63a: dup_x2
      // 63b: dup_x2
      // 63c: pop
      // 63d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 640: bipush 0
      // 641: swap
      // 642: aastore
      // 643: invokestatic a/MK.i ([Ljava/lang/Object;)I
      // 646: bipush 2
      // 647: anewarray 4
      // 64a: dup_x1
      // 64b: swap
      // 64c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 64f: bipush 1
      // 650: swap
      // 651: aastore
      // 652: dup_x2
      // 653: dup_x2
      // 654: pop
      // 655: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 658: bipush 0
      // 659: swap
      // 65a: aastore
      // 65b: invokestatic a/MK.K ([Ljava/lang/Object;)D
      // 65e: bipush 4
      // 65f: anewarray 4
      // 662: dup_x2
      // 663: dup_x2
      // 664: pop
      // 665: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 668: bipush 3
      // 669: swap
      // 66a: aastore
      // 66b: dup_x2
      // 66c: dup_x2
      // 66d: pop
      // 66e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 671: bipush 2
      // 672: swap
      // 673: aastore
      // 674: dup_x1
      // 675: swap
      // 676: bipush 1
      // 677: swap
      // 678: aastore
      // 679: dup_x2
      // 67a: dup_x2
      // 67b: pop
      // 67c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 67f: bipush 0
      // 680: swap
      // 681: aastore
      // 682: invokestatic a/MK.U ([Ljava/lang/Object;)La/va;
      // 685: areturn
      // 686: iload 40
      // 688: iload 39
      // 68a: ixor
      // 68b: sipush 28259
      // 68e: ldc2_w 6511592620315862724
      // 691: lload 2
      // 692: lxor
      // 693: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 698: ixor
      // 699: tableswitch 39 0 5 -532 -1139 -532 -596 -704 -945
      // 6c0: aconst_null
      // 6c1: athrow
      // try (92 -> 96): 97 java/lang/IllegalStateException
      // try (95 -> 104): 105 java/lang/IllegalStateException
      // try (101 -> 110): 111 java/lang/IllegalStateException
      // try (134 -> 138): 138 java/lang/IllegalStateException
      // try (218 -> 221): 222 java/lang/IllegalStateException
      // try (238 -> 247): 248 java/lang/IllegalStateException
      // try (257 -> 265): 270 java/lang/IllegalStateException
      // try (259 -> 279): 280 java/lang/IllegalStateException
      // try (274 -> 288): 289 java/lang/IllegalStateException
      // try (323 -> 331): 332 java/lang/IllegalStateException
      // try (342 -> 349): 354 java/lang/IllegalStateException
      // try (344 -> 359): 360 java/lang/IllegalStateException
      // try (358 -> 368): 369 java/lang/IllegalStateException
      // try (373 -> 380): 381 java/lang/IllegalStateException
      // try (376 -> 391): 392 java/lang/IllegalStateException
      // try (385 -> 397): 398 java/lang/IllegalStateException
      // try (425 -> 434): 435 java/lang/IllegalStateException
      // try (444 -> 455): 456 java/lang/IllegalStateException
      // try (446 -> 461): 462 java/lang/IllegalStateException
      // try (460 -> 482): 483 java/lang/IllegalStateException
      // try (487 -> 519): 519 java/lang/IllegalStateException
      // try (560 -> 564): 565 java/lang/IllegalStateException
      // try (631 -> 666): 666 java/lang/IllegalStateException
      // try (671 -> 677): 678 java/lang/IllegalStateException
      // try (690 -> 697): 697 java/lang/IllegalStateException
      // try (711 -> 748): 748 java/lang/IllegalStateException
   }

   private static native boolean e(Object[] var0);

   private static native boolean F(Object[] var0);

   private static native boolean Z(Object[] var0);

   private native @Nullable va O(Object[] var1);

   private static native boolean o(Object[] var0);

   private static native boolean J(Object[] var0);

   private static native boolean w(Object[] var0);

   private static va U(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 3
      // 0b: dup
      // 0c: bipush 3
      // 0d: aaload
      // 0e: checkcast java/lang/Double
      // 11: invokevirtual java/lang/Double.doubleValue ()D
      // 14: dstore 5
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast a/EM
      // 1c: astore 7
      // 1e: dup
      // 1f: bipush 0
      // 20: aaload
      // 21: checkcast java/lang/Long
      // 24: invokevirtual java/lang/Long.longValue ()J
      // 27: lstore 1
      // 28: pop
      // 29: getstatic a/MK.b J
      // 2c: lload 1
      // 2d: lxor
      // 2e: lstore 1
      // 2f: ldc2_w 6703904206522195323
      // 32: lload 1
      // 33: invokedynamic Ú (JJ)[I bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: dload 3
      // 39: dload 5
      // 3b: dsub
      // 3c: dstore 9
      // 3e: astore 8
      // 40: dload 9
      // 42: ldc2_w -0.12
      // 45: aload 8
      // 47: ifnonnull 73
      // 4a: dcmpg
      // 4b: ifge 6e
      // 4e: goto 5b
      // 51: ldc2_w 6716033468875049153
      // 54: lload 1
      // 55: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 7
      // 5d: invokevirtual a/EM.n ()La/EM;
      // 60: invokevirtual a/EM.C ()La/va;
      // 63: areturn
      // 64: ldc2_w 6716033468875049153
      // 67: lload 1
      // 68: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: dload 9
      // 70: ldc2_w 0.12
      // 73: dcmpl
      // 74: ifle 8c
      // 77: aload 7
      // 79: invokevirtual a/EM.w ()La/EM;
      // 7c: invokevirtual a/EM.C ()La/va;
      // 7f: goto 91
      // 82: ldc2_w 6716033468875049153
      // 85: lload 1
      // 86: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 7
      // 8e: invokevirtual a/EM.C ()La/va;
      // 91: areturn
      // try (37 -> 43): 44 java/lang/IllegalStateException
      // try (41 -> 52): 52 java/lang/IllegalStateException
      // try (58 -> 64): 64 java/lang/IllegalStateException
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static int i(Object[] var0) {
      wd var4 = (wd)var0[1];
      long var2 = (Long)var0[0];
      int var1 = (Integer)var0[2];
      var2 = b ^ var2;
      int[] var10000 = b<"Ú">(-460396122776978962L, var2);
      double var6 = b<"B">(b<"ï">(var4, -459470342463999020L, var2), -456912014855734346L, var2);
      int[] var5 = var10000;
      double var8 = b<"B">(b<"ï">(var4, -454505263880052637L, var2), -456912014855734346L, var2);
      int var10 = 0;

      label22:
      while (true) {
         var6 += var8;
         var8 = (var8 - 0.08) * 0.98;
         if (!(var6 > var1) || ++var10 >= a<"e">(4910, 3391568560111337225L ^ var2)) {
            while (var2 < 1L || var5 != null) {
               if (var10 < a<"e">(4910, 3391568560111337225L ^ var2)) {
                  continue label22;
               }
            }

            return var10;
         }
      }
   }

   private native va Y(Object[] var1);

   private static native boolean g(Object[] var0);

   private native va Z(Object[] var1);

   private static native @Nullable va W(Object[] var0);

   private static native mz f(Object[] var0);

   private static native @Nullable wX b(Object[] var0);

   private static native va g(Object[] var0);

   private static native @Nullable wX h(Object[] var0);

   private static native @Nullable wX t(Object[] var0);

   private static native @Nullable wX k(Object[] var0);

   private static Kr[] i(Object[] param0) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 3
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 1
      // 020: pop
      // 021: getstatic a/MK.b J
      // 024: lload 1
      // 025: lxor
      // 026: lstore 1
      // 027: ldc2_w 0.3
      // 02a: dstore 7
      // 02c: sipush 5484
      // 02f: ldc2_w 340467438947330925
      // 032: lload 1
      // 033: lxor
      // 034: invokedynamic e (IJ)I bsm=a/MK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: anewarray 683
      // 03c: astore 9
      // 03e: bipush -1
      // 03f: istore 10
      // 041: iload 10
      // 043: bipush 1
      // 044: if_icmpgt 105
      // 047: bipush -1
      // 048: istore 11
      // 04a: iload 11
      // 04c: bipush 1
      // 04d: if_icmpgt 0fc
      // 050: lload 1
      // 051: lconst_0
      // 052: lcmp
      // 053: iflt 0ff
      // 056: aload 9
      // 058: iload 10
      // 05a: bipush 1
      // 05b: iadd
      // 05c: bipush 3
      // 05d: imul
      // 05e: iload 11
      // 060: iadd
      // 061: bipush 1
      // 062: iadd
      // 063: ldc2_w 3163354163372656569
      // 066: lload 1
      // 067: invokedynamic Ú (JJ)La/ia; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ldc2_w 3165898241670853928
      // 06f: lload 1
      // 070: invokedynamic ï (Ljava/lang/Object;JJ)La/C0e; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: iload 10
      // 077: ifle 095
      // 07a: goto 087
      // 07d: ldc2_w 3161940255637306900
      // 080: lload 1
      // 081: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: dconst_0
      // 088: goto 09b
      // 08b: ldc2_w 3161940255637306900
      // 08e: lload 1
      // 08f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: ldc2_w 0.5
      // 098: dload 7
      // 09a: dsub
      // 09b: dload 3
      // 09c: iload 11
      // 09e: ifle 0af
      // 0a1: dconst_0
      // 0a2: goto 0b5
      // 0a5: ldc2_w 3161940255637306900
      // 0a8: lload 1
      // 0a9: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: ldc2_w 0.5
      // 0b2: dload 7
      // 0b4: dsub
      // 0b5: iload 10
      // 0b7: ifge 0c8
      // 0ba: dconst_1
      // 0bb: goto 0ce
      // 0be: ldc2_w 3161940255637306900
      // 0c1: lload 1
      // 0c2: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: ldc2_w 0.5
      // 0cb: dload 7
      // 0cd: dadd
      // 0ce: dload 5
      // 0d0: iload 11
      // 0d2: ifge 0e3
      // 0d5: dconst_1
      // 0d6: goto 0e9
      // 0d9: ldc2_w 3161940255637306900
      // 0dc: lload 1
      // 0dd: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: ldc2_w 0.5
      // 0e6: dload 7
      // 0e8: dadd
      // 0e9: ldc2_w 3160434872554894808
      // 0ec: lload 1
      // 0ed: invokedynamic ï (Ljava/lang/Object;DDDDDDJJ)La/Kr; bsm=a/MK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: aastore
      // 0f3: lconst_1
      // 0f4: iinc 11 1
      // 0f7: lload 1
      // 0f8: lcmp
      // 0f9: iflt 04a
      // 0fc: iinc 10 1
      // 0ff: lconst_1
      // 100: lload 1
      // 101: lcmp
      // 102: ifle 041
      // 105: aload 9
      // 107: areturn
      // try (40 -> 65): 66 java/lang/IllegalStateException
      // try (47 -> 72): 72 java/lang/IllegalStateException
      // try (79 -> 84): 84 java/lang/IllegalStateException
      // try (91 -> 95): 95 java/lang/IllegalStateException
      // try (102 -> 107): 107 java/lang/IllegalStateException
   }

   private static native boolean W(Object[] var0);

   private static native boolean G(Object[] var0);

   private static native boolean ei(Object[] var0);

   private static native va z(Object[] var0);

   private static native boolean SH(Object[] var0);

   static {
      Loader.initClass(MK.class);
      _e29d73dd9c761ff8f83cbd5c7aba1027();
   }

   private static native IllegalStateException a(IllegalStateException var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _e29d73dd9c761ff8f83cbd5c7aba1027();
}
