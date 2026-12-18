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
import java.util.function.LongSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class C05 {
   private static final long N;
   private static final long F;
   private final LongSupplier Z;
   private boolean v;
   private float H;
   private long Q;
   private long o;
   private static final long a = odd.kn(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[23];
   private static final String[] i = new String[23];

   public C05() {
      long var1 = a ^ 90002207070157L;
      long var3 = var1 ^ 120033697729172L;
      this(var3, System::nanoTime);
   }

   C05(long var1, LongSupplier var3) {
      var1 = a ^ var1;
      super();
      this.Q = b<"z">(5580, 6532935912082020769L ^ var1);
      this.Z = var3;
   }

   public boolean r(Ra param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C05.a J
      // 003: ldc2_w 57004858314952
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 68882438815762
      // 00f: lxor
      // 010: lstore 8
      // 012: pop2
      // 013: ldc2_w 1513607370460574829
      // 016: lload 6
      // 018: invokedynamic Ð (JJ)I bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 1
      // 01e: ldc2_w 1513758126925213734
      // 021: lload 6
      // 023: invokedynamic È (Ljava/lang/Object;JJ)F bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: ldc 16.0
      // 02a: invokestatic java/lang/Math.max (FF)F
      // 02d: f2d
      // 02e: ldc2_w 2.0
      // 031: ddiv
      // 032: dstore 11
      // 034: istore 10
      // 036: aload 1
      // 037: ldc2_w 1515174903950783754
      // 03a: lload 6
      // 03c: invokedynamic È (Ljava/lang/Object;JJ)F bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: f2d
      // 042: aload 1
      // 043: ldc2_w 1513758126925213734
      // 046: lload 6
      // 048: invokedynamic È (Ljava/lang/Object;JJ)F bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: f2d
      // 04e: ldc2_w 2.0
      // 051: ddiv
      // 052: dadd
      // 053: dstore 13
      // 055: dload 2
      // 056: aload 1
      // 057: ldc2_w 1514932524528775326
      // 05a: lload 6
      // 05c: invokedynamic È (Ljava/lang/Object;JJ)F bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: f2d
      // 062: dcmpg
      // 063: iload 10
      // 065: ifeq 0db
      // 068: iflt 0da
      // 06b: goto 079
      // 06e: ldc2_w 1513648574815675575
      // 071: lload 6
      // 073: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: dload 2
      // 07a: aload 1
      // 07b: ldc2_w 1515011149113272606
      // 07e: lload 6
      // 080: invokedynamic È (Ljava/lang/Object;JJ)F bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: f2d
      // 086: dcmpl
      // 087: iload 10
      // 089: ifeq 0db
      // 08c: goto 09a
      // 08f: ldc2_w 1513648574815675575
      // 092: lload 6
      // 094: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: ifgt 0da
      // 09d: goto 0ab
      // 0a0: ldc2_w 1513648574815675575
      // 0a3: lload 6
      // 0a5: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: dload 4
      // 0ad: dload 13
      // 0af: dsub
      // 0b0: invokestatic java/lang/Math.abs (D)D
      // 0b3: dload 11
      // 0b5: dcmpl
      // 0b6: iload 10
      // 0b8: ifeq 11c
      // 0bb: goto 0c9
      // 0be: ldc2_w 1513648574815675575
      // 0c1: lload 6
      // 0c3: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: ifle 0dc
      // 0cc: goto 0da
      // 0cf: ldc2_w 1513648574815675575
      // 0d2: lload 6
      // 0d4: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: bipush 0
      // 0db: ireturn
      // 0dc: aload 0
      // 0dd: sipush 21129
      // 0e0: ldc2_w 4802750988029120364
      // 0e3: lload 6
      // 0e5: lxor
      // 0e6: invokedynamic r (IJ)I bsm=a/C05.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: putfield a/C05.v Z
      // 0ee: aload 0
      // 0ef: aload 1
      // 0f0: dload 2
      // 0f1: lload 8
      // 0f3: bipush 3
      // 0f4: anewarray 4
      // 0f7: dup_x2
      // 0f8: dup_x2
      // 0f9: pop
      // 0fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fd: bipush 2
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x2
      // 101: dup_x2
      // 102: pop
      // 103: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x1
      // 10a: swap
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: ldc2_w 1515337379696086106
      // 111: lload 6
      // 113: invokedynamic Ð (Ljava/lang/Object;JJ)F bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: putfield a/C05.H F
      // 11b: bipush 1
      // 11c: ireturn
      // try (38 -> 48): 49 a/Pl
      // try (47 -> 62): 63 a/Pl
      // try (53 -> 68): 69 a/Pl
      // try (67 -> 81): 82 a/Pl
      // try (73 -> 87): 88 a/Pl
   }

   public void d(VU param1, Ra param2, double param3, boolean param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C05.a J
      // 003: ldc2_w 42617622481426
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 48100331182792
      // 00f: lxor
      // 010: lstore 8
      // 012: pop2
      // 013: ldc2_w 5753945162651292120
      // 016: lload 6
      // 018: invokedynamic Ð (JJ)I bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: istore 10
      // 01f: aload 0
      // 020: iload 10
      // 022: ifne 046
      // 025: getfield a/C05.v Z
      // 028: ifne 045
      // 02b: goto 039
      // 02e: ldc2_w 5754362553845251693
      // 031: lload 6
      // 033: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: return
      // 03a: ldc2_w 5754362553845251693
      // 03d: lload 6
      // 03f: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: aload 0
      // 046: iload 10
      // 048: ifne 097
      // 04b: aload 2
      // 04c: dload 3
      // 04d: lload 8
      // 04f: bipush 3
      // 050: anewarray 4
      // 053: dup_x2
      // 054: dup_x2
      // 055: pop
      // 056: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 059: bipush 2
      // 05a: swap
      // 05b: aastore
      // 05c: dup_x2
      // 05d: dup_x2
      // 05e: pop
      // 05f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 062: bipush 1
      // 063: swap
      // 064: aastore
      // 065: dup_x1
      // 066: swap
      // 067: bipush 0
      // 068: swap
      // 069: aastore
      // 06a: ldc2_w 5754925548946282112
      // 06d: lload 6
      // 06f: invokedynamic Ð (Ljava/lang/Object;JJ)F bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: putfield a/C05.H F
      // 077: iload 5
      // 079: ifeq 096
      // 07c: goto 08a
      // 07f: ldc2_w 5754362553845251693
      // 082: lload 6
      // 084: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: return
      // 08b: ldc2_w 5754362553845251693
      // 08e: lload 6
      // 090: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: sipush 12138
      // 09a: ldc2_w 7340656798549370964
      // 09d: lload 6
      // 09f: lxor
      // 0a0: invokedynamic r (IJ)I bsm=a/C05.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: putfield a/C05.v Z
      // 0a8: aload 1
      // 0a9: ldc2_w 5754151954146109194
      // 0ac: lload 6
      // 0ae: invokedynamic È (Ljava/lang/Object;JJ)J bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: lstore 11
      // 0b5: lload 11
      // 0b7: iload 10
      // 0b9: ifne 0e4
      // 0bc: lconst_0
      // 0bd: lcmp
      // 0be: ifgt 0db
      // 0c1: goto 0cf
      // 0c4: ldc2_w 5754362553845251693
      // 0c7: lload 6
      // 0c9: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: return
      // 0d0: ldc2_w 5754362553845251693
      // 0d3: lload 6
      // 0d5: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: lload 11
      // 0dd: l2f
      // 0de: aload 0
      // 0df: getfield a/C05.H F
      // 0e2: fmul
      // 0e3: f2l
      // 0e4: lstore 13
      // 0e6: iload 10
      // 0e8: ifne 11d
      // 0eb: aload 1
      // 0ec: lload 13
      // 0ee: ldc2_w 5754668899789818935
      // 0f1: lload 6
      // 0f3: invokedynamic È (Ljava/lang/Object;JJJ)Z bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ifeq 139
      // 0fb: goto 109
      // 0fe: ldc2_w 5754362553845251693
      // 101: lload 6
      // 103: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: aload 0
      // 10a: lload 13
      // 10c: putfield a/C05.Q J
      // 10f: goto 11d
      // 112: ldc2_w 5754362553845251693
      // 115: lload 6
      // 117: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: aload 0
      // 11e: aload 0
      // 11f: getfield a/C05.Z Ljava/util/function/LongSupplier;
      // 122: invokeinterface java/util/function/LongSupplier.getAsLong ()J 1
      // 127: sipush 25429
      // 12a: ldc2_w 9186946999696391613
      // 12d: lload 6
      // 12f: lxor
      // 130: invokedynamic z (IJ)J bsm=a/C05.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ladd
      // 136: putfield a/C05.o J
      // 139: return
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 25): 25 a/Pl
      // try (30 -> 62): 63 a/Pl
      // try (32 -> 68): 68 a/Pl
      // try (84 -> 90): 91 a/Pl
      // try (87 -> 96): 96 a/Pl
      // try (107 -> 115): 116 a/Pl
      // try (109 -> 123): 124 a/Pl
   }

   public void C() {
      long var1 = a ^ 2369287406869L;
      this.v = (boolean)a<"r">(12138, 7340696496588744531L ^ var1);
      this.Q = b<"z">(5580, 6533031502793409568L ^ var1);
   }

   public boolean f() {
      return this.v;
   }

   public long n(VU param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C05.a J
      // 003: ldc2_w 97050588844270
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1524011236697049892
      // 00b: lload 2
      // 00c: invokedynamic Ð (JJ)I bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: iload 4
      // 016: ifne 049
      // 019: getfield a/C05.v Z
      // 01c: ifeq 048
      // 01f: goto 02c
      // 022: ldc2_w 1524438545779991697
      // 025: lload 2
      // 026: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: athrow
      // 02c: aload 1
      // 02d: ldc2_w 1524086057553886710
      // 030: lload 2
      // 031: invokedynamic È (Ljava/lang/Object;JJ)J bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: l2f
      // 037: aload 0
      // 038: getfield a/C05.H F
      // 03b: fmul
      // 03c: f2l
      // 03d: lreturn
      // 03e: ldc2_w 1524438545779991697
      // 041: lload 2
      // 042: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: aload 0
      // 049: getfield a/C05.Q J
      // 04c: iload 4
      // 04e: ifne 11f
      // 051: lconst_0
      // 052: lcmp
      // 053: iflt 115
      // 056: goto 063
      // 059: ldc2_w 1524438545779991697
      // 05c: lload 2
      // 05d: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 1
      // 064: ldc2_w 1523930191095972380
      // 067: lload 2
      // 068: invokedynamic È (Ljava/lang/Object;JJ)J bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: aload 0
      // 06e: getfield a/C05.Q J
      // 071: lsub
      // 072: invokestatic java/lang/Math.abs (J)J
      // 075: sipush 29417
      // 078: ldc2_w 2907322995090044668
      // 07b: lload 2
      // 07c: lxor
      // 07d: invokedynamic z (IJ)J bsm=a/C05.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: lcmp
      // 083: iload 4
      // 085: ifne 0a6
      // 088: goto 095
      // 08b: ldc2_w 1524438545779991697
      // 08e: lload 2
      // 08f: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: ifgt 0a9
      // 098: goto 0a5
      // 09b: ldc2_w 1524438545779991697
      // 09e: lload 2
      // 09f: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: bipush 1
      // 0a6: goto 0aa
      // 0a9: bipush 0
      // 0aa: istore 5
      // 0ac: iload 5
      // 0ae: iload 4
      // 0b0: ifne 0f2
      // 0b3: ifne 104
      // 0b6: goto 0c3
      // 0b9: ldc2_w 1524438545779991697
      // 0bc: lload 2
      // 0bd: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 0
      // 0c4: iload 4
      // 0c6: ifne 105
      // 0c9: goto 0d6
      // 0cc: ldc2_w 1524438545779991697
      // 0cf: lload 2
      // 0d0: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: getfield a/C05.Z Ljava/util/function/LongSupplier;
      // 0d9: invokeinterface java/util/function/LongSupplier.getAsLong ()J 1
      // 0de: aload 0
      // 0df: getfield a/C05.o J
      // 0e2: lsub
      // 0e3: lconst_0
      // 0e4: lcmp
      // 0e5: goto 0f2
      // 0e8: ldc2_w 1524438545779991697
      // 0eb: lload 2
      // 0ec: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: ifgt 104
      // 0f5: aload 0
      // 0f6: getfield a/C05.Q J
      // 0f9: lreturn
      // 0fa: ldc2_w 1524438545779991697
      // 0fd: lload 2
      // 0fe: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 0
      // 105: sipush 5580
      // 108: ldc2_w 6532937358800015835
      // 10b: lload 2
      // 10c: lxor
      // 10d: invokedynamic z (IJ)J bsm=a/C05.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: putfield a/C05.Q J
      // 115: aload 1
      // 116: ldc2_w 1523930191095972380
      // 119: lload 2
      // 11a: invokedynamic È (Ljava/lang/Object;JJ)J bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: lreturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 28): 28 a/Pl
      // try (33 -> 39): 40 a/Pl
      // try (36 -> 60): 61 a/Pl
      // try (44 -> 66): 67 a/Pl
      // try (75 -> 79): 80 a/Pl
      // try (78 -> 87): 88 a/Pl
      // try (84 -> 99): 100 a/Pl
      // try (104 -> 108): 108 a/Pl
   }

   private static float o(Object[] param0) {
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
      // 04: checkcast a/Ra
      // 07: astore 1
      // 08: dup
      // 09: bipush 2
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 4
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast java/lang/Double
      // 19: invokevirtual java/lang/Double.doubleValue ()D
      // 1c: dstore 2
      // 1d: pop
      // 1e: getstatic a/C05.a J
      // 21: lload 4
      // 23: lxor
      // 24: lstore 4
      // 26: ldc2_w -8007592710757970211
      // 29: lload 4
      // 2b: invokedynamic Ð (JJ)I bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: istore 6
      // 32: aload 1
      // 33: ldc2_w -8007863435048717206
      // 36: lload 4
      // 38: invokedynamic È (Ljava/lang/Object;JJ)F bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: iload 6
      // 3f: ifne 83
      // 42: fconst_0
      // 43: fcmpg
      // 44: ifgt 62
      // 47: goto 55
      // 4a: ldc2_w -8007729741988978328
      // 4d: lload 4
      // 4f: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: fconst_0
      // 56: freturn
      // 57: ldc2_w -8007729741988978328
      // 5a: lload 4
      // 5c: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: dload 2
      // 63: aload 1
      // 64: ldc2_w -8009295176877361855
      // 67: lload 4
      // 69: invokedynamic È (Ljava/lang/Object;JJ)F bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: f2d
      // 6f: dsub
      // 70: aload 1
      // 71: ldc2_w -8007863435048717206
      // 74: lload 4
      // 76: invokedynamic È (Ljava/lang/Object;JJ)F bsm=a/C05.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: f2d
      // 7c: ddiv
      // 7d: dconst_0
      // 7e: dconst_1
      // 7f: invokestatic java/lang/Math.clamp (DDD)D
      // 82: d2f
      // 83: freturn
      // try (27 -> 36): 37 a/Pl
      // try (33 -> 43): 43 a/Pl
   }

   static {
      a();
      long var11 = a ^ 57411866752725L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[2];
      int var16 = 0;
      String var17 = "Î÷IC\rE]°\u001fÞ£¯\u008dò=-";
      int var18 = "Î÷IC\rE]°\u001fÞ£¯\u008dò=-".length();
      byte var15 = 0;

      do {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         var10001 = var16++;
         long var21 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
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
         long var10004 = (var23[0] & 255L) << 56
            | (var23[1] & 255L) << 48
            | (var23[2] & 255L) << 40
            | (var23[3] & 255L) << 32
            | (var23[4] & 255L) << 24
            | (var23[5] & 255L) << 16
            | (var23[6] & 255L) << 8
            | var23[7] & 255L;
         byte var34 = -1;
         var19[var10001] = var10004;
      } while (var15 < var18);

      b = var19;
      c = new ConcurrentHashMap();
      g = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "x¬áÒ\t\u0019ÂïµJeñPCá)\u0082gÁßa§fÍ";
      int var5 = "x¬áÒ\t\u0019ÂïµJeñPCá)\u0082gÁßa§fÍ".length();
      byte var2 = 0;

      label31:
      while (true) {
         int var28 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var28, var2).getBytes("ISO-8859-1");
         long[] var26 = var6;
         var28 = var3++;
         long var32 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var36 = -1;

         while (true) {
            long var8 = var32;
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
            switch (var36) {
               case 0:
                  var26[var28] = var39;
                  if (var2 >= var5) {
                     e = var6;
                     f = new ConcurrentHashMap();
                     F = b<"z">(10064, var11 ^ 3848031404586960253L);
                     N = b<"z">(13819, var11 ^ 8634317500904249299L);
                     return;
                  }
                  break;
               default:
                  var26[var28] = var39;
                  if (var2 < var5) {
                     continue label31;
                  }

                  var4 = "\u0000í\u001ax¤uKtUðÖÑ\u008fÞ4Î";
                  var5 = "\u0000í\u001ax¤uKtUðÖÑ\u008fÞ4Î".length();
                  var2 = 0;
            }

            byte var30 = var2;
            var2 += 8;
            var7 = var4.substring(var30, var2).getBytes("ISO-8859-1");
            var26 = var6;
            var28 = var3++;
            var32 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var36 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2272;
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
         throw new RuntimeException("a/C05", var15);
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
         throw new RuntimeException("a/C05" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20788;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
         throw new RuntimeException("a/C05", var15);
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
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/C05" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 18;
         case 1 -> 46;
         case 2 -> 13;
         case 3 -> 63;
         case 4 -> 17;
         case 5 -> 23;
         case 6 -> 34;
         case 7 -> 29;
         case 8 -> 36;
         case 9 -> 44;
         case 10 -> 33;
         case 11 -> 45;
         case 12 -> 0;
         case 13 -> 43;
         case 14 -> 49;
         case 15 -> 10;
         case 16 -> 8;
         case 17 -> 57;
         case 18 -> 20;
         case 19 -> 28;
         case 20 -> 21;
         case 21 -> 41;
         case 22 -> 15;
         case 23 -> 12;
         case 24 -> 27;
         case 25 -> 22;
         case 26 -> 6;
         case 27 -> 11;
         case 28 -> 56;
         case 29 -> 61;
         case 30 -> 7;
         case 31 -> 14;
         case 32 -> 30;
         case 33 -> 47;
         case 34 -> 16;
         case 35 -> 55;
         case 36 -> 48;
         case 37 -> 51;
         case 38 -> 62;
         case 39 -> 37;
         case 40 -> 38;
         case 41 -> 58;
         case 42 -> 25;
         case 43 -> 3;
         case 44 -> 35;
         case 45 -> 31;
         case 46 -> 54;
         case 47 -> 52;
         case 48 -> 40;
         case 49 -> 24;
         case 50 -> 39;
         case 51 -> 4;
         case 52 -> 5;
         case 53 -> 2;
         case 54 -> 9;
         case 55 -> 32;
         case 56 -> 50;
         case 57 -> 26;
         case 58 -> 1;
         case 59 -> 59;
         case 60 -> 53;
         case 61 -> 60;
         case 62 -> 19;
         default -> 42;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "}s+@V";
      h[1] = "\r<dy";
      h[2] = "rEbq";
      h[3] = long.class;
      i[3] = "java/lang/Long";
      h[4] = "I/%\u000f";
      h[5] = int.class;
      i[5] = "java/lang/Integer";
      h[6] = "f1x!";
      h[7] = float.class;
      i[7] = "java/lang/Float";
      h[8] = "W\u0014<\u0014,\u0015\"47\u001b=ZC:<\u00109\u00007";
      h[9] = boolean.class;
      i[9] = "java/lang/Boolean";
      h[10] = "g-Jj7 l\"[%V.g)_\u007f";
      h[11] = "M\u00148\u000e\u001cbUT#?F^\u0015\n&TK$\u0016\b?F!c\u0015\u0003'^Ce\u0012^4?";
      h[12] = "$Q}IIk \u000eh\u000fpc\u0018\u0002>\u0019\rrz\u00049D\u001e\u0013";
      h[13] = "8&=E\u0006w<y(\u0003?q\u0004u~\u0015BnfsyHQ\u000f";
      h[14] = "\u001bQ\u0019\u0012\f|\u001f\u000e\fT5`'\u0002ZBHeE\u0004]\u001f[\u0004";
      h[15] = "w\u0019M\u0006j]4CM\u000eZaNDBSgUt\u001f\u000f\\:;p\u001a\u001aU9C~\u0012\u0000\rZ";
      h[16] = "F`0\u0004L3C'bW0\u0018}ao\u0006L3\u001a<`\nJV";
      h[17] = "f7Y=\u0011wbhL{(dZd\u001amUn8b\u001d0F\u000f";
      h[18] = "V(Sl!\u0019RwF*\u0018\u0007j{\u0010<e\u0000\b}\u0017ava";
      h[19] = "rL0\u0006o\u001dj\f+7;!l\f9T,CzRi7)\u001b|U,U?E,6";
      h[20] = "mB\u0013]5p.\u0018\u0013U\u0005RT\u001f\u001c\b8xnDQ\u0007e\u0016";
      h[21] = "\u001bn7VD\u0016\u001e)e\u000587 ohTD\u0016G2gXBs";
      h[22] = "I\u0007\u0010\u0016+y\n]\u0010\u001e\u001bfpZ\u001fC&qJ\u0001RL{\u001f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, C05.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(705193554107370L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(705193554107370L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(705193554107370L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 238 && var8 != 'O' && var8 != 245 && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/C05" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
