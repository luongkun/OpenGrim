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
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import java.util.function.Predicate;
import native.Loader;

public abstract class Bq extends B2 {
   private static int K;
   private final BooleanSupplier z;
   private final IntSupplier a;
   private final IntSupplier O;
   private final List<mz> Z;
   private final List<mz> h;
   private final dO P;
   private final List<ff> W;
   private final Predicate<SI> u;
   private final Predicate<SI> e;
   private oe U;
   private int Y;
   private int q;
   private int M;
   private int x;
   private int b;
   private ff G;
   private DB X;
   private ne Q;
   private boolean y;
   private static long d;
   private static long[] i;
   private static ConcurrentMap j;
   private static Map k;
   private static Object[] n;
   private static String[] p;

   protected Bq(xC param1, AC param2, BooleanSupplier param3, IntSupplier param4, IntSupplier param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Bq.d J
      // 003: ldc2_w 68201844778594
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 28684465924599
      // 00f: lxor
      // 010: dup2
      // 011: bipush 48
      // 013: lushr
      // 014: l2i
      // 015: istore 8
      // 017: dup2
      // 018: bipush 16
      // 01a: lshl
      // 01b: bipush 48
      // 01d: lushr
      // 01e: l2i
      // 01f: istore 9
      // 021: dup2
      // 022: bipush 32
      // 024: lshl
      // 025: bipush 32
      // 027: lushr
      // 028: l2i
      // 029: istore 10
      // 02b: pop2
      // 02c: dup2
      // 02d: ldc2_w 55121937193785
      // 030: lxor
      // 031: lstore 11
      // 033: pop2
      // 034: ldc2_w -5254677832339651857
      // 037: lload 6
      // 039: invokedynamic è (JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: aload 0
      // 03f: aload 1
      // 040: aload 2
      // 041: invokespecial a/B2.<init> (La/xC;La/AC;)V
      // 044: aload 0
      // 045: new java/util/ArrayList
      // 048: dup
      // 049: invokespecial java/util/ArrayList.<init> ()V
      // 04c: putfield a/Bq.Z Ljava/util/List;
      // 04f: aload 0
      // 050: new java/util/ArrayList
      // 053: dup
      // 054: invokespecial java/util/ArrayList.<init> ()V
      // 057: putfield a/Bq.h Ljava/util/List;
      // 05a: aload 0
      // 05b: new a/dO
      // 05e: dup
      // 05f: invokespecial a/dO.<init> ()V
      // 062: putfield a/Bq.P La/dO;
      // 065: istore 13
      // 067: aload 0
      // 068: new java/util/ArrayList
      // 06b: dup
      // 06c: invokespecial java/util/ArrayList.<init> ()V
      // 06f: putfield a/Bq.W Ljava/util/List;
      // 072: aload 0
      // 073: aload 0
      // 074: iload 8
      // 076: i2c
      // 077: iload 9
      // 079: i2s
      // 07a: iload 10
      // 07c: invokedynamic test (La/Bq;CSI)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/Bq.Y (CSILa/SI;)Z, (La/SI;)Z ]
      // 081: putfield a/Bq.u Ljava/util/function/Predicate;
      // 084: aload 0
      // 085: aload 0
      // 086: lload 11
      // 088: invokedynamic test (La/Bq;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/Bq.T (JLa/SI;)Z, (La/SI;)Z ]
      // 08d: putfield a/Bq.e Ljava/util/function/Predicate;
      // 090: aload 0
      // 091: getstatic a/oe.p La/oe;
      // 094: putfield a/Bq.U La/oe;
      // 097: aload 0
      // 098: sipush 30344
      // 09b: ldc2_w 1738117711643133158
      // 09e: lload 6
      // 0a0: lxor
      // 0a1: invokedynamic v (IJ)I bsm=a/Bq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: putfield a/Bq.q I
      // 0a9: aload 0
      // 0aa: sipush 30344
      // 0ad: ldc2_w 1738117711643133158
      // 0b0: lload 6
      // 0b2: lxor
      // 0b3: invokedynamic v (IJ)I bsm=a/Bq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: putfield a/Bq.x I
      // 0bb: aload 0
      // 0bc: aload 3
      // 0bd: putfield a/Bq.z Ljava/util/function/BooleanSupplier;
      // 0c0: aload 0
      // 0c1: aload 4
      // 0c3: putfield a/Bq.a Ljava/util/function/IntSupplier;
      // 0c6: aload 0
      // 0c7: aload 5
      // 0c9: putfield a/Bq.O Ljava/util/function/IntSupplier;
      // 0cc: iload 13
      // 0ce: ifeq 106
      // 0d1: ldc2_w -5252161211958269818
      // 0d4: lload 6
      // 0d6: invokedynamic è (JJ)Z bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: ifeq 0fb
      // 0de: goto 0ec
      // 0e1: ldc2_w -5254025891545650222
      // 0e4: lload 6
      // 0e6: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: bipush 0
      // 0ed: goto 0fc
      // 0f0: ldc2_w -5254025891545650222
      // 0f3: lload 6
      // 0f5: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: bipush 1
      // 0fc: ldc2_w -5257728528771092122
      // 0ff: lload 6
      // 101: invokedynamic è (ZJJ)V bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: return
      // try (56 -> 107): 108 a/Pl
      // try (103 -> 114): 114 a/Pl
   }

   @Override
   public native boolean g();

   @Override
   public native boolean F();

   @Override
   public void h() {
      long var1 = d ^ 37049091270346L;
      long var3 = var1 ^ 27226293052606L;
      this.b(false);
      this.R(new Object[]{var3});
   }

   @Override
   public native mz A();

   private native void n(Object[] var1);

   private native void k(Object[] var1);

   private native void O(Object[] var1);

   private native void Q(Object[] var1);

   private native void K(Object[] var1);

   private native void L(Object[] var1);

   private native mz c(Object[] var1);

   private DB h(Object[] var1) {
      long var3 = (Long)var1[0];
      TU var5 = (TU)var1[2];
      eT var6 = (eT)var1[1];
      var3 = d ^ var3;
      long var7 = var3 ^ 12992374054249L;
      DB var9 = c<"è">(
         c<"b">(c<"r">(-901875154073004634L, var3), -901214018885185163L, var3),
         var6,
         var5,
         (mz)var1[3],
         c<"b">(
            this,
            new Object[]{c<"b">(c<"b">(c<"r">(-901875154073004634L, var3), -901214018885185163L, var3), -901498443255352397L, var3), var7},
            -908967782625373189L,
            var3
         ),
         -902288909724035664L,
         var3
      );
      return new DB(
         var6,
         c<"b">(var9, -903581262575542217L, var3),
         c<"b">(
            c<"b">(c<"b">(var5, -903229693499284140L, var3), c<"b">(var6, -904732473729592345L, var3), -903149486122097543L, var3),
            c<"b">(
               this,
               new Object[]{c<"b">(c<"b">(c<"r">(-901875154073004634L, var3), -901214018885185163L, var3), -901498443255352397L, var3), var7},
               -908967782625373189L,
               var3
            ),
            -908867509931940517L,
            var3
         )
      );
   }

   private boolean C(Object[] param1) {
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
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: pop
      // 016: getstatic a/Bq.d J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 6130759485719
      // 021: lxor
      // 022: lstore 5
      // 024: dup2
      // 025: ldc2_w 87936896228095
      // 028: lxor
      // 029: lstore 7
      // 02b: pop2
      // 02c: ldc2_w 2811563148011967224
      // 02f: lload 3
      // 030: invokedynamic è (JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: aload 0
      // 036: lload 7
      // 038: bipush 1
      // 039: anewarray 187
      // 03c: dup_x2
      // 03d: dup_x2
      // 03e: pop
      // 03f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 042: bipush 0
      // 043: swap
      // 044: aastore
      // 045: invokevirtual a/Bq.x ([Ljava/lang/Object;)V
      // 048: istore 9
      // 04a: aload 0
      // 04b: iload 9
      // 04d: ifne 071
      // 050: getfield a/Bq.G La/ff;
      // 053: ifnull 0f0
      // 056: goto 063
      // 059: ldc2_w 2811087133134355397
      // 05c: lload 3
      // 05d: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 0
      // 064: goto 071
      // 067: ldc2_w 2811087133134355397
      // 06a: lload 3
      // 06b: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: getfield a/Bq.G La/ff;
      // 074: ldc2_w 2819142994346510860
      // 077: lload 3
      // 078: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: iload 9
      // 07f: ifne 0fe
      // 082: ifne 0f0
      // 085: goto 092
      // 088: ldc2_w 2811087133134355397
      // 08b: lload 3
      // 08c: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 0
      // 093: getfield a/Bq.G La/ff;
      // 096: ldc2_w 2812729365540946854
      // 099: lload 3
      // 09a: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: iload 9
      // 0a1: ifne 0fe
      // 0a4: goto 0b1
      // 0a7: ldc2_w 2811087133134355397
      // 0aa: lload 3
      // 0ab: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: ifne 0f0
      // 0b4: goto 0c1
      // 0b7: ldc2_w 2811087133134355397
      // 0ba: lload 3
      // 0bb: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 0
      // 0c2: iload 9
      // 0c4: ifne 100
      // 0c7: goto 0d4
      // 0ca: ldc2_w 2811087133134355397
      // 0cd: lload 3
      // 0ce: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: getfield a/Bq.G La/ff;
      // 0d7: ldc2_w 2810611938614186543
      // 0da: lload 3
      // 0db: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ifeq 0ff
      // 0e3: goto 0f0
      // 0e6: ldc2_w 2811087133134355397
      // 0e9: lload 3
      // 0ea: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: bipush 1
      // 0f1: goto 0fe
      // 0f4: ldc2_w 2811087133134355397
      // 0f7: lload 3
      // 0f8: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: ireturn
      // 0ff: aload 0
      // 100: getfield a/Bq.X La/DB;
      // 103: aload 0
      // 104: getfield a/Bq.G La/ff;
      // 107: ldc2_w 2811227383391957913
      // 10a: lload 3
      // 10b: invokedynamic b (Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 0
      // 111: getfield a/Bq.G La/ff;
      // 114: ldc2_w 2813639266991582064
      // 117: lload 3
      // 118: invokedynamic b (Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: iload 2
      // 11e: bipush 0
      // 11f: ldc2_w 2813773999083830438
      // 122: lload 3
      // 123: invokedynamic è (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IZJJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: istore 10
      // 12a: iload 10
      // 12c: iload 9
      // 12e: ifne 151
      // 131: ifge 14d
      // 134: goto 141
      // 137: ldc2_w 2811087133134355397
      // 13a: lload 3
      // 13b: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: bipush 1
      // 142: ireturn
      // 143: ldc2_w 2811087133134355397
      // 146: lload 3
      // 147: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: iload 2
      // 14e: iload 10
      // 150: isub
      // 151: istore 11
      // 153: aload 0
      // 154: getfield a/Bq.G La/ff;
      // 157: ldc2_w 2818962466345857753
      // 15a: lload 3
      // 15b: invokedynamic è (Ljava/lang/Object;JJ)La/_0; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: ldc2_w 2814062313596453431
      // 163: lload 3
      // 164: invokedynamic r (JJ)La/eT; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: ldc2_w 2813127026550796950
      // 16c: lload 3
      // 16d: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)La/_0; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: sipush 32671
      // 175: ldc2_w 8546037883994234338
      // 178: lload 3
      // 179: lxor
      // 17a: invokedynamic v (IJ)I bsm=a/Bq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: aload 0
      // 180: getfield a/Bq.a Ljava/util/function/IntSupplier;
      // 183: invokeinterface java/util/function/IntSupplier.getAsInt ()I 1
      // 188: invokestatic java/lang/Math.max (II)I
      // 18b: iload 11
      // 18d: iadd
      // 18e: ldc2_w 2818720795905393071
      // 191: lload 3
      // 192: invokedynamic b (Ljava/lang/Object;IJJ)La/_0; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ldc2_w 2814516538722988096
      // 19a: lload 3
      // 19b: invokedynamic è (Ljava/lang/Object;JJ)La/K4; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: astore 12
      // 1a2: aload 12
      // 1a4: ldc2_w 2813286410730694978
      // 1a7: lload 3
      // 1a8: invokedynamic b (Ljava/lang/Object;JJ)La/c5; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ldc2_w 2811600998675159692
      // 1b0: lload 3
      // 1b1: invokedynamic r (JJ)La/c5; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: if_acmpne 1c5
      // 1b9: bipush 1
      // 1ba: ireturn
      // 1bb: ldc2_w 2811087133134355397
      // 1be: lload 3
      // 1bf: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: ldc2_w 2811912000774373848
      // 1c8: lload 3
      // 1c9: invokedynamic r (JJ)La/mx; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: ldc2_w 2810299895403365643
      // 1d1: lload 3
      // 1d2: invokedynamic b (Ljava/lang/Object;JJ)La/z1; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: ldc2_w 2810803246985059265
      // 1da: lload 3
      // 1db: invokedynamic r (JJ)La/eT; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: ldc2_w 2811265894024834762
      // 1e3: lload 3
      // 1e4: invokedynamic è (JJ)La/ER; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: invokevirtual a/ER.y ()La/TU;
      // 1ec: ldc2_w 2811912000774373848
      // 1ef: lload 3
      // 1f0: invokedynamic r (JJ)La/mx; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: ldc2_w 2810299895403365643
      // 1f8: lload 3
      // 1f9: invokedynamic b (Ljava/lang/Object;JJ)La/z1; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: ldc2_w 2813860678941231966
      // 201: lload 3
      // 202: invokedynamic b (Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: aload 0
      // 208: ldc2_w 2811912000774373848
      // 20b: lload 3
      // 20c: invokedynamic r (JJ)La/mx; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: ldc2_w 2810299895403365643
      // 214: lload 3
      // 215: invokedynamic b (Ljava/lang/Object;JJ)La/z1; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ldc2_w 2811149636874053581
      // 21d: lload 3
      // 21e: invokedynamic b (Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: lload 5
      // 225: bipush 2
      // 226: anewarray 187
      // 229: dup_x2
      // 22a: dup_x2
      // 22b: pop
      // 22c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22f: bipush 1
      // 230: swap
      // 231: aastore
      // 232: dup_x1
      // 233: swap
      // 234: bipush 0
      // 235: swap
      // 236: aastore
      // 237: ldc2_w 2818335121856120709
      // 23a: lload 3
      // 23b: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: ldc2_w 2811481219877110222
      // 243: lload 3
      // 244: invokedynamic è (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/DB; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: astore 13
      // 24b: aload 12
      // 24d: ldc2_w 2818883373829441372
      // 250: lload 3
      // 251: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: iload 11
      // 258: iload 2
      // 259: aload 13
      // 25b: ldc2_w 2813584161872720969
      // 25e: lload 3
      // 25f: invokedynamic b (Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: aload 13
      // 266: ldc2_w 2818684371013978453
      // 269: lload 3
      // 26a: invokedynamic b (Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: aload 0
      // 270: ldc2_w 2811912000774373848
      // 273: lload 3
      // 274: invokedynamic r (JJ)La/mx; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: ldc2_w 2810299895403365643
      // 27c: lload 3
      // 27d: invokedynamic b (Ljava/lang/Object;JJ)La/z1; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: ldc2_w 2811149636874053581
      // 285: lload 3
      // 286: invokedynamic b (Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: lload 5
      // 28d: bipush 2
      // 28e: anewarray 187
      // 291: dup_x2
      // 292: dup_x2
      // 293: pop
      // 294: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 297: bipush 1
      // 298: swap
      // 299: aastore
      // 29a: dup_x1
      // 29b: swap
      // 29c: bipush 0
      // 29d: swap
      // 29e: aastore
      // 29f: ldc2_w 2818335121856120709
      // 2a2: lload 3
      // 2a3: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: ldc2_w 2811912000774373848
      // 2ab: lload 3
      // 2ac: invokedynamic r (JJ)La/mx; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: ldc2_w 2811828535233239555
      // 2b4: lload 3
      // 2b5: invokedynamic b (Ljava/lang/Object;JJ)La/CE2; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: ldc2_w 2818528911423079404
      // 2bd: lload 3
      // 2be: invokedynamic è (Ljava/lang/Object;IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: ireturn
      // try (44 -> 49): 50 a/Pl
      // try (47 -> 55): 56 a/Pl
      // try (60 -> 67): 68 a/Pl
      // try (66 -> 79): 80 a/Pl
      // try (72 -> 85): 86 a/Pl
      // try (84 -> 93): 94 a/Pl
      // try (90 -> 103): 104 a/Pl
      // try (98 -> 109): 110 a/Pl
      // try (133 -> 137): 138 a/Pl
      // try (136 -> 144): 144 a/Pl
      // try (181 -> 191): 191 a/Pl
   }

   private native void i(Object[] var1);

   private native void x(Object[] var1);

   private native void M(Object[] var1);

   private boolean Y(char param1, short param2, int param3, SI param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: iload 1
      // 01: i2l
      // 02: bipush 48
      // 04: lshl
      // 05: iload 2
      // 06: i2l
      // 07: bipush 48
      // 09: lshl
      // 0a: bipush 16
      // 0c: lushr
      // 0d: lor
      // 0e: iload 3
      // 0f: i2l
      // 10: bipush 32
      // 12: lshl
      // 13: bipush 32
      // 15: lushr
      // 16: lor
      // 17: getstatic a/Bq.d J
      // 1a: lxor
      // 1b: lstore 5
      // 1d: ldc2_w -3492840500677742544
      // 20: lload 5
      // 22: invokedynamic è (JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: istore 7
      // 29: aload 4
      // 2b: iload 7
      // 2d: ifeq 65
      // 30: ldc2_w -3494047917702747809
      // 33: lload 5
      // 35: invokedynamic r (JJ)La/mx; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: ldc2_w -3492684297932427892
      // 3d: lload 5
      // 3f: invokedynamic b (Ljava/lang/Object;JJ)La/z1; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: if_acmpeq b3
      // 47: goto 55
      // 4a: ldc2_w -3493190060619721918
      // 4d: lload 5
      // 4f: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 4
      // 57: goto 65
      // 5a: ldc2_w -3493190060619721918
      // 5d: lload 5
      // 5f: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: iload 7
      // 67: ifeq 8f
      // 6a: aload 0
      // 6b: getfield a/Bq.G La/ff;
      // 6e: if_acmpeq b3
      // 71: goto 7f
      // 74: ldc2_w -3493190060619721918
      // 77: lload 5
      // 79: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 4
      // 81: goto 8f
      // 84: ldc2_w -3493190060619721918
      // 87: lload 5
      // 89: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: ldc2_w -3493490399963133257
      // 92: lload 5
      // 94: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: iload 7
      // 9b: ifeq b0
      // 9e: ifeq b3
      // a1: goto af
      // a4: ldc2_w -3493190060619721918
      // a7: lload 5
      // a9: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: bipush 1
      // b0: goto b4
      // b3: bipush 0
      // b4: ireturn
      // try (25 -> 35): 36 a/Pl
      // try (28 -> 41): 42 a/Pl
      // try (46 -> 51): 52 a/Pl
      // try (48 -> 57): 58 a/Pl
      // try (62 -> 68): 69 a/Pl
   }

   private boolean T(long param1, SI param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Bq.d J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: ldc2_w 9029096040422000817
      // 09: lload 1
      // 0a: invokedynamic è (JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: istore 4
      // 11: aload 3
      // 12: iload 4
      // 14: ifne 3e
      // 17: ldc2_w 9028178800423172217
      // 1a: lload 1
      // 1b: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifeq e2
      // 23: goto 30
      // 26: ldc2_w 9028479277071114636
      // 29: lload 1
      // 2a: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 3
      // 31: goto 3e
      // 34: ldc2_w 9028479277071114636
      // 37: lload 1
      // 38: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: iload 4
      // 40: ifne 70
      // 43: aload 0
      // 44: getfield a/Bq.G La/ff;
      // 47: if_acmpeq e2
      // 4a: goto 57
      // 4d: ldc2_w 9028479277071114636
      // 50: lload 1
      // 51: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 3
      // 58: lload 1
      // 59: lconst_1
      // 5a: lcmp
      // 5b: ifle 8a
      // 5e: iload 4
      // 60: ifne 8a
      // 63: goto 70
      // 66: ldc2_w 9028479277071114636
      // 69: lload 1
      // 6a: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: ldc2_w 9027377347825005057
      // 73: lload 1
      // 74: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ifne e2
      // 7c: aload 3
      // 7d: goto 8a
      // 80: ldc2_w 9028479277071114636
      // 83: lload 1
      // 84: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: iload 4
      // 8c: ifne bf
      // 8f: ldc2_w 9026370028840479527
      // 92: lload 1
      // 93: invokedynamic r (JJ)La/Hn; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: ldc2_w 9028369328489058304
      // 9b: lload 1
      // 9c: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: ifne e2
      // a4: goto b1
      // a7: ldc2_w 9028479277071114636
      // aa: lload 1
      // ab: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: aload 3
      // b2: goto bf
      // b5: ldc2_w 9028479277071114636
      // b8: lload 1
      // b9: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: ldc2_w 9029633554434773432
      // c2: lload 1
      // c3: invokedynamic b (Ljava/lang/Object;JJ)La/CND; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: ldc2_w 9026119270692972030
      // cb: lload 1
      // cc: invokedynamic r (JJ)La/CND; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: if_acmpeq e2
      // d4: bipush 1
      // d5: goto e3
      // d8: ldc2_w 9028479277071114636
      // db: lload 1
      // dc: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: athrow
      // e2: bipush 0
      // e3: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 22 a/Pl
      // try (26 -> 31): 32 a/Pl
      // try (28 -> 43): 44 a/Pl
      // try (48 -> 53): 54 a/Pl
      // try (58 -> 67): 68 a/Pl
      // try (60 -> 73): 74 a/Pl
      // try (78 -> 87): 87 a/Pl
   }

   private mz r(Object[] var1) {
      mz var4 = (mz)var1[0];
      long var2 = (Long)var1[1];
      var2 = d ^ var2;

      try {
         if (c<"b">(c<"b">(c<"r">(9184447095496169896L, var2), 9182960811192065403L, var2), 9186657890668317683L, var2)) {
            return new mz(c<"R">(var4, 9184350506527632391L, var2), 0.0, c<"R">(var4, 9181914700323944639L, var2));
         }
      } catch (Pl var5) {
         throw c<"è">(var5, 9183580931223364533L, var2);
      }

      return var4;
   }

   private native iK W(Object[] var1);

   private native iK V(Object[] var1);

   private boolean T(Object[] param1) {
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
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/Bq.d J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 7136451196724
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 38331227698617
      // 01e: lxor
      // 01f: lstore 6
      // 021: pop2
      // 022: ldc2_w 1994982083603964953
      // 025: lload 2
      // 026: invokedynamic è (JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ldc2_w 1994452658983621220
      // 02e: lload 2
      // 02f: invokedynamic è (JJ)La/ER; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: invokevirtual a/ER.y ()La/TU;
      // 037: astore 9
      // 039: istore 8
      // 03b: aload 9
      // 03d: aload 0
      // 03e: getfield a/Bq.Q La/ne;
      // 041: ldc2_w 1991097576940048726
      // 044: lload 2
      // 045: invokedynamic b (Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w 1993274589975075940
      // 04d: lload 2
      // 04e: invokedynamic è (Ljava/lang/Object;JJ)La/TU; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ldc2_w 1993799005588448192
      // 056: lload 2
      // 057: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: f2d
      // 05d: ldc2_w 2.0
      // 060: dcmpl
      // 061: iload 8
      // 063: ifeq 077
      // 066: ifle 078
      // 069: goto 076
      // 06c: ldc2_w 1994210169385174891
      // 06f: lload 2
      // 070: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: bipush 0
      // 077: ireturn
      // 078: aload 0
      // 079: lload 4
      // 07b: bipush 1
      // 07c: anewarray 187
      // 07f: dup_x2
      // 080: dup_x2
      // 081: pop
      // 082: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 085: bipush 0
      // 086: swap
      // 087: aastore
      // 088: invokevirtual a/Bq.W ([Ljava/lang/Object;)La/iK;
      // 08b: astore 10
      // 08d: aload 10
      // 08f: aload 9
      // 091: aload 0
      // 092: getfield a/Bq.Q La/ne;
      // 095: ldc2_w 1994680955001925835
      // 098: lload 2
      // 099: invokedynamic b (Ljava/lang/Object;JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: bipush 1
      // 09f: isub
      // 0a0: bipush 0
      // 0a1: ldc2_w 1994844098832322124
      // 0a4: lload 2
      // 0a5: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;IIJJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: astore 11
      // 0ac: aload 10
      // 0ae: aload 9
      // 0b0: aload 0
      // 0b1: getfield a/Bq.Q La/ne;
      // 0b4: ldc2_w 1994680955001925835
      // 0b7: lload 2
      // 0b8: invokedynamic b (Ljava/lang/Object;JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: bipush 0
      // 0be: ldc2_w 1994844098832322124
      // 0c1: lload 2
      // 0c2: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;IIJJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: astore 12
      // 0c9: aload 11
      // 0cb: lconst_1
      // 0cc: lload 2
      // 0cd: lcmp
      // 0ce: ifge 0f4
      // 0d1: iload 8
      // 0d3: ifeq 0f4
      // 0d6: ifnonnull 0f2
      // 0d9: goto 0e6
      // 0dc: ldc2_w 1994210169385174891
      // 0df: lload 2
      // 0e0: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: bipush 0
      // 0e7: ireturn
      // 0e8: ldc2_w 1994210169385174891
      // 0eb: lload 2
      // 0ec: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: aload 11
      // 0f4: aload 12
      // 0f6: aload 0
      // 0f7: getfield a/Bq.Z Ljava/util/List;
      // 0fa: aload 0
      // 0fb: getfield a/Bq.Q La/ne;
      // 0fe: ldc2_w 1992294524835995957
      // 101: lload 2
      // 102: invokedynamic b (Ljava/lang/Object;JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: bipush 1
      // 108: isub
      // 109: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 10e: checkcast a/mz
      // 111: aload 0
      // 112: getfield a/Bq.Z Ljava/util/List;
      // 115: aload 0
      // 116: getfield a/Bq.Q La/ne;
      // 119: ldc2_w 1992294524835995957
      // 11c: lload 2
      // 11d: invokedynamic b (Ljava/lang/Object;JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 127: checkcast a/mz
      // 12a: bipush 0
      // 12b: ldc2_w 1993911967552159094
      // 12e: lload 2
      // 12f: invokedynamic r (JJ)La/mx; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc2_w 1994557601934604709
      // 137: lload 2
      // 138: invokedynamic b (Ljava/lang/Object;JJ)La/z1; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ldc2_w 1995740579306205551
      // 140: lload 2
      // 141: invokedynamic b (Ljava/lang/Object;JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 0
      // 147: getfield a/Bq.q I
      // 14a: isub
      // 14b: invokestatic java/lang/Math.max (II)I
      // 14e: aload 0
      // 14f: getfield a/Bq.Q La/ne;
      // 152: ldc2_w 1994680955001925835
      // 155: lload 2
      // 156: invokedynamic b (Ljava/lang/Object;JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: iadd
      // 15c: ldc2_w 1990652530251946597
      // 15f: lload 2
      // 160: invokedynamic è (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)D bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: dconst_0
      // 166: dcmpl
      // 167: lconst_1
      // 168: lload 2
      // 169: lcmp
      // 16a: ifge 233
      // 16d: iload 8
      // 16f: ifeq 233
      // 172: iflt 24c
      // 175: goto 182
      // 178: ldc2_w 1994210169385174891
      // 17b: lload 2
      // 17c: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: aload 0
      // 183: getfield a/Bq.Z Ljava/util/List;
      // 186: aload 0
      // 187: getfield a/Bq.b I
      // 18a: bipush 0
      // 18b: ldc2_w 1993911967552159094
      // 18e: lload 2
      // 18f: invokedynamic r (JJ)La/mx; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ldc2_w 1994557601934604709
      // 197: lload 2
      // 198: invokedynamic b (Ljava/lang/Object;JJ)La/z1; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ldc2_w 1995740579306205551
      // 1a0: lload 2
      // 1a1: invokedynamic b (Ljava/lang/Object;JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: aload 0
      // 1a7: getfield a/Bq.q I
      // 1aa: isub
      // 1ab: invokestatic java/lang/Math.max (II)I
      // 1ae: aload 0
      // 1af: ldc2_w 1993911967552159094
      // 1b2: lload 2
      // 1b3: invokedynamic r (JJ)La/mx; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: ldc2_w 1994557601934604709
      // 1bb: lload 2
      // 1bc: invokedynamic b (Ljava/lang/Object;JJ)La/z1; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: ldc2_w 1994271086200527715
      // 1c4: lload 2
      // 1c5: invokedynamic b (Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: lload 6
      // 1cc: bipush 2
      // 1cd: anewarray 187
      // 1d0: dup_x2
      // 1d1: dup_x2
      // 1d2: pop
      // 1d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d6: bipush 1
      // 1d7: swap
      // 1d8: aastore
      // 1d9: dup_x1
      // 1da: swap
      // 1db: bipush 0
      // 1dc: swap
      // 1dd: aastore
      // 1de: ldc2_w 1995828643606428459
      // 1e1: lload 2
      // 1e2: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: aload 0
      // 1e8: getfield a/Bq.Q La/ne;
      // 1eb: aload 9
      // 1ed: sipush 25748
      // 1f0: ldc2_w 3841154475472747083
      // 1f3: lload 2
      // 1f4: lxor
      // 1f5: invokedynamic v (IJ)I bsm=a/Bq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: ldc2_w 1993911967552159094
      // 1fd: lload 2
      // 1fe: invokedynamic r (JJ)La/mx; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: ldc2_w 1994557601934604709
      // 206: lload 2
      // 207: invokedynamic b (Ljava/lang/Object;JJ)La/z1; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ldc2_w 1995740579306205551
      // 20f: lload 2
      // 210: invokedynamic b (Ljava/lang/Object;JJ)I bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: aload 0
      // 216: getfield a/Bq.q I
      // 219: isub
      // 21a: isub
      // 21b: aload 10
      // 21d: ldc2_w 1993136065262465876
      // 220: lload 2
      // 221: invokedynamic è (Ljava/lang/Object;IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;JJ)Z bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: goto 233
      // 229: ldc2_w 1994210169385174891
      // 22c: lload 2
      // 22d: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: iload 8
      // 235: ifeq 249
      // 238: ifne 24c
      // 23b: goto 248
      // 23e: ldc2_w 1994210169385174891
      // 241: lload 2
      // 242: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: athrow
      // 248: bipush 1
      // 249: goto 24d
      // 24c: bipush 0
      // 24d: ireturn
      // try (31 -> 49): 50 a/Pl
      // try (95 -> 103): 104 a/Pl
      // try (102 -> 110): 110 a/Pl
      // try (115 -> 168): 169 a/Pl
      // try (167 -> 244): 245 a/Pl
      // try (249 -> 252): 253 a/Pl
   }

   private native void t(Object[] var1);

   private native void R(Object[] var1);

   static {
      Loader.initClass(Bq.class);
      _d516ec7d8c5772f789ec8910b963f7f0();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            n[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(767149782743346L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  n[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(767149782743346L, 0L);
         }
      }
   }

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _d516ec7d8c5772f789ec8910b963f7f0();
}
