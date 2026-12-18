package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class U6 extends xr {
   private final bN f;
   private final bN V;
   private final bN N;
   private final AI R;
   private final bN P;
   private final bN z;
   private final bN Q;
   private final AI F;
   private final bN H;
   private final bN M;
   private final bN k;
   private final AI I;
   private static String h;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] g;

   public U6() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/U6.a J
      // 003: ldc2_w 46369412326244
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: invokespecial a/xr.<init> ()V
      // 00c: aload 0
      // 00d: new a/bN
      // 010: dup
      // 011: sipush 17436
      // 014: ldc2_w 51898440862233495
      // 017: lload 1
      // 018: lxor
      // 019: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: newarray 10
      // 020: dup
      // 021: bipush 0
      // 022: sipush 1622
      // 025: ldc2_w 2396468359139373534
      // 028: lload 1
      // 029: lxor
      // 02a: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: iastore
      // 030: dup
      // 031: bipush 1
      // 032: sipush 13233
      // 035: ldc2_w 6366608246019621929
      // 038: lload 1
      // 039: lxor
      // 03a: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: iastore
      // 040: dup
      // 041: bipush 2
      // 042: sipush 1541
      // 045: ldc2_w 6710918433773171088
      // 048: lload 1
      // 049: lxor
      // 04a: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: iastore
      // 050: dup
      // 051: bipush 3
      // 052: sipush 30348
      // 055: ldc2_w 1006349706497638684
      // 058: lload 1
      // 059: lxor
      // 05a: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: iastore
      // 060: dup
      // 061: bipush 4
      // 062: sipush 22446
      // 065: ldc2_w 1019946842668687421
      // 068: lload 1
      // 069: lxor
      // 06a: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: iastore
      // 070: dup
      // 071: bipush 5
      // 072: sipush 20850
      // 075: ldc2_w 2789692858061252323
      // 078: lload 1
      // 079: lxor
      // 07a: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: iastore
      // 080: dup
      // 081: sipush 23638
      // 084: ldc2_w 7783073353795136460
      // 087: lload 1
      // 088: lxor
      // 089: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: sipush 8874
      // 091: ldc2_w 9126953260600595749
      // 094: lload 1
      // 095: lxor
      // 096: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: iastore
      // 09c: dup
      // 09d: sipush 14119
      // 0a0: ldc2_w 3290035043409821857
      // 0a3: lload 1
      // 0a4: lxor
      // 0a5: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: sipush 30348
      // 0ad: ldc2_w 1006349706497638684
      // 0b0: lload 1
      // 0b1: lxor
      // 0b2: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: iastore
      // 0b8: dup
      // 0b9: sipush 9026
      // 0bc: ldc2_w 678099687658132702
      // 0bf: lload 1
      // 0c0: lxor
      // 0c1: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: sipush 12198
      // 0c9: ldc2_w 1747388339401037887
      // 0cc: lload 1
      // 0cd: lxor
      // 0ce: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: iastore
      // 0d4: dup
      // 0d5: sipush 6307
      // 0d8: ldc2_w 8158931160293977912
      // 0db: lload 1
      // 0dc: lxor
      // 0dd: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: sipush 30336
      // 0e5: ldc2_w 5722346953049948420
      // 0e8: lload 1
      // 0e9: lxor
      // 0ea: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: iastore
      // 0f0: dup
      // 0f1: sipush 23418
      // 0f4: ldc2_w 352408433948880125
      // 0f7: lload 1
      // 0f8: lxor
      // 0f9: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: sipush 13178
      // 101: ldc2_w 6556778725633000697
      // 104: lload 1
      // 105: lxor
      // 106: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: iastore
      // 10c: dup
      // 10d: sipush 11467
      // 110: ldc2_w 5231411518622505817
      // 113: lload 1
      // 114: lxor
      // 115: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: sipush 2139
      // 11d: ldc2_w 1010242607817277399
      // 120: lload 1
      // 121: lxor
      // 122: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: iastore
      // 128: dup
      // 129: sipush 2867
      // 12c: ldc2_w 1692568260093590706
      // 12f: lload 1
      // 130: lxor
      // 131: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: sipush 20850
      // 139: ldc2_w 2789692858061252323
      // 13c: lload 1
      // 13d: lxor
      // 13e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: iastore
      // 144: dup
      // 145: sipush 21044
      // 148: ldc2_w 5866461668182123958
      // 14b: lload 1
      // 14c: lxor
      // 14d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: sipush 25734
      // 155: ldc2_w 165428923712787224
      // 158: lload 1
      // 159: lxor
      // 15a: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: iastore
      // 160: ldc2_w -5537339516443932649
      // 163: lload 1
      // 164: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: invokespecial a/bN.<init> (La/N9;)V
      // 16c: ldc2_w 0.009999999776482582
      // 16f: ldc2_w -5537610597716956566
      // 172: lload 1
      // 173: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ldc2_w -5.0
      // 17b: ldc2_w -5537241005868873998
      // 17e: lload 1
      // 17f: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ldc2_w 5.0
      // 187: ldc2_w -5538239568155693542
      // 18a: lload 1
      // 18b: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: dconst_0
      // 191: ldc2_w -5538986210696122762
      // 194: lload 1
      // 195: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: putfield a/U6.f La/bN;
      // 19d: ldc2_w -5537470078904265045
      // 1a0: lload 1
      // 1a1: invokedynamic a (JJ)Ljava/lang/String; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: aload 0
      // 1a7: new a/bN
      // 1aa: dup
      // 1ab: sipush 17436
      // 1ae: ldc2_w 51898440862233495
      // 1b1: lload 1
      // 1b2: lxor
      // 1b3: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: newarray 10
      // 1ba: dup
      // 1bb: bipush 0
      // 1bc: sipush 1622
      // 1bf: ldc2_w 2396468359139373534
      // 1c2: lload 1
      // 1c3: lxor
      // 1c4: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: iastore
      // 1ca: dup
      // 1cb: bipush 1
      // 1cc: sipush 13233
      // 1cf: ldc2_w 6366608246019621929
      // 1d2: lload 1
      // 1d3: lxor
      // 1d4: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: iastore
      // 1da: dup
      // 1db: bipush 2
      // 1dc: sipush 1541
      // 1df: ldc2_w 6710918433773171088
      // 1e2: lload 1
      // 1e3: lxor
      // 1e4: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: iastore
      // 1ea: dup
      // 1eb: bipush 3
      // 1ec: sipush 30348
      // 1ef: ldc2_w 1006349706497638684
      // 1f2: lload 1
      // 1f3: lxor
      // 1f4: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: iastore
      // 1fa: dup
      // 1fb: bipush 4
      // 1fc: sipush 22446
      // 1ff: ldc2_w 1019946842668687421
      // 202: lload 1
      // 203: lxor
      // 204: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: iastore
      // 20a: dup
      // 20b: bipush 5
      // 20c: sipush 20850
      // 20f: ldc2_w 2789692858061252323
      // 212: lload 1
      // 213: lxor
      // 214: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: iastore
      // 21a: dup
      // 21b: sipush 23638
      // 21e: ldc2_w 7783073353795136460
      // 221: lload 1
      // 222: lxor
      // 223: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: sipush 8874
      // 22b: ldc2_w 9126953260600595749
      // 22e: lload 1
      // 22f: lxor
      // 230: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: iastore
      // 236: dup
      // 237: sipush 14119
      // 23a: ldc2_w 3290035043409821857
      // 23d: lload 1
      // 23e: lxor
      // 23f: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: sipush 30348
      // 247: ldc2_w 1006349706497638684
      // 24a: lload 1
      // 24b: lxor
      // 24c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: iastore
      // 252: dup
      // 253: sipush 9026
      // 256: ldc2_w 678099687658132702
      // 259: lload 1
      // 25a: lxor
      // 25b: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: sipush 12198
      // 263: ldc2_w 1747388339401037887
      // 266: lload 1
      // 267: lxor
      // 268: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: iastore
      // 26e: dup
      // 26f: sipush 6307
      // 272: ldc2_w 8158931160293977912
      // 275: lload 1
      // 276: lxor
      // 277: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: sipush 30336
      // 27f: ldc2_w 5722346953049948420
      // 282: lload 1
      // 283: lxor
      // 284: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: iastore
      // 28a: dup
      // 28b: sipush 23418
      // 28e: ldc2_w 352408433948880125
      // 291: lload 1
      // 292: lxor
      // 293: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: sipush 13178
      // 29b: ldc2_w 6556778725633000697
      // 29e: lload 1
      // 29f: lxor
      // 2a0: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: iastore
      // 2a6: dup
      // 2a7: sipush 11467
      // 2aa: ldc2_w 5231411518622505817
      // 2ad: lload 1
      // 2ae: lxor
      // 2af: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: sipush 2139
      // 2b7: ldc2_w 1010242607817277399
      // 2ba: lload 1
      // 2bb: lxor
      // 2bc: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: iastore
      // 2c2: dup
      // 2c3: sipush 2867
      // 2c6: ldc2_w 1692568260093590706
      // 2c9: lload 1
      // 2ca: lxor
      // 2cb: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: sipush 20850
      // 2d3: ldc2_w 2789692858061252323
      // 2d6: lload 1
      // 2d7: lxor
      // 2d8: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: iastore
      // 2de: dup
      // 2df: sipush 21044
      // 2e2: ldc2_w 5866461668182123958
      // 2e5: lload 1
      // 2e6: lxor
      // 2e7: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: sipush 32153
      // 2ef: ldc2_w 5274727957775043078
      // 2f2: lload 1
      // 2f3: lxor
      // 2f4: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: iastore
      // 2fa: ldc2_w -5537339516443932649
      // 2fd: lload 1
      // 2fe: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: invokespecial a/bN.<init> (La/N9;)V
      // 306: ldc2_w 0.009999999776482582
      // 309: ldc2_w -5537610597716956566
      // 30c: lload 1
      // 30d: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: ldc2_w -5.0
      // 315: ldc2_w -5537241005868873998
      // 318: lload 1
      // 319: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: ldc2_w 5.0
      // 321: ldc2_w -5538239568155693542
      // 324: lload 1
      // 325: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: dconst_0
      // 32b: ldc2_w -5538986210696122762
      // 32e: lload 1
      // 32f: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: putfield a/U6.V La/bN;
      // 337: aload 0
      // 338: new a/bN
      // 33b: dup
      // 33c: sipush 17436
      // 33f: ldc2_w 51898440862233495
      // 342: lload 1
      // 343: lxor
      // 344: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: newarray 10
      // 34b: dup
      // 34c: bipush 0
      // 34d: sipush 1622
      // 350: ldc2_w 2396468359139373534
      // 353: lload 1
      // 354: lxor
      // 355: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: iastore
      // 35b: dup
      // 35c: bipush 1
      // 35d: sipush 13233
      // 360: ldc2_w 6366608246019621929
      // 363: lload 1
      // 364: lxor
      // 365: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: iastore
      // 36b: dup
      // 36c: bipush 2
      // 36d: sipush 1541
      // 370: ldc2_w 6710918433773171088
      // 373: lload 1
      // 374: lxor
      // 375: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: iastore
      // 37b: dup
      // 37c: bipush 3
      // 37d: sipush 30348
      // 380: ldc2_w 1006349706497638684
      // 383: lload 1
      // 384: lxor
      // 385: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: iastore
      // 38b: dup
      // 38c: bipush 4
      // 38d: sipush 22446
      // 390: ldc2_w 1019946842668687421
      // 393: lload 1
      // 394: lxor
      // 395: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: iastore
      // 39b: dup
      // 39c: bipush 5
      // 39d: sipush 20850
      // 3a0: ldc2_w 2789692858061252323
      // 3a3: lload 1
      // 3a4: lxor
      // 3a5: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: iastore
      // 3ab: dup
      // 3ac: sipush 23638
      // 3af: ldc2_w 7783073353795136460
      // 3b2: lload 1
      // 3b3: lxor
      // 3b4: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: sipush 8874
      // 3bc: ldc2_w 9126953260600595749
      // 3bf: lload 1
      // 3c0: lxor
      // 3c1: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: iastore
      // 3c7: dup
      // 3c8: sipush 14119
      // 3cb: ldc2_w 3290035043409821857
      // 3ce: lload 1
      // 3cf: lxor
      // 3d0: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: sipush 30348
      // 3d8: ldc2_w 1006349706497638684
      // 3db: lload 1
      // 3dc: lxor
      // 3dd: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e2: iastore
      // 3e3: dup
      // 3e4: sipush 9026
      // 3e7: ldc2_w 678099687658132702
      // 3ea: lload 1
      // 3eb: lxor
      // 3ec: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: sipush 12198
      // 3f4: ldc2_w 1747388339401037887
      // 3f7: lload 1
      // 3f8: lxor
      // 3f9: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: iastore
      // 3ff: dup
      // 400: sipush 6307
      // 403: ldc2_w 8158931160293977912
      // 406: lload 1
      // 407: lxor
      // 408: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: sipush 30336
      // 410: ldc2_w 5722346953049948420
      // 413: lload 1
      // 414: lxor
      // 415: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41a: iastore
      // 41b: dup
      // 41c: sipush 23418
      // 41f: ldc2_w 352408433948880125
      // 422: lload 1
      // 423: lxor
      // 424: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 429: sipush 13178
      // 42c: ldc2_w 6556778725633000697
      // 42f: lload 1
      // 430: lxor
      // 431: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: iastore
      // 437: dup
      // 438: sipush 11467
      // 43b: ldc2_w 5231411518622505817
      // 43e: lload 1
      // 43f: lxor
      // 440: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 445: sipush 2139
      // 448: ldc2_w 1010242607817277399
      // 44b: lload 1
      // 44c: lxor
      // 44d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: iastore
      // 453: dup
      // 454: sipush 2867
      // 457: ldc2_w 1692568260093590706
      // 45a: lload 1
      // 45b: lxor
      // 45c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: sipush 20850
      // 464: ldc2_w 2789692858061252323
      // 467: lload 1
      // 468: lxor
      // 469: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: iastore
      // 46f: dup
      // 470: sipush 21044
      // 473: ldc2_w 5866461668182123958
      // 476: lload 1
      // 477: lxor
      // 478: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: sipush 23725
      // 480: ldc2_w 1777103323659234088
      // 483: lload 1
      // 484: lxor
      // 485: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: iastore
      // 48b: ldc2_w -5537339516443932649
      // 48e: lload 1
      // 48f: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 494: invokespecial a/bN.<init> (La/N9;)V
      // 497: ldc2_w 0.009999999776482582
      // 49a: ldc2_w -5537610597716956566
      // 49d: lload 1
      // 49e: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a3: ldc2_w -5.0
      // 4a6: ldc2_w -5537241005868873998
      // 4a9: lload 1
      // 4aa: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: ldc2_w 5.0
      // 4b2: ldc2_w -5538239568155693542
      // 4b5: lload 1
      // 4b6: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bb: dconst_0
      // 4bc: ldc2_w -5538986210696122762
      // 4bf: lload 1
      // 4c0: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c5: putfield a/U6.N La/bN;
      // 4c8: astore 3
      // 4c9: aload 0
      // 4ca: new a/AI
      // 4cd: dup
      // 4ce: aload 0
      // 4cf: sipush 23638
      // 4d2: ldc2_w 7783073353795136460
      // 4d5: lload 1
      // 4d6: lxor
      // 4d7: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dc: newarray 10
      // 4de: dup
      // 4df: bipush 0
      // 4e0: sipush 8874
      // 4e3: ldc2_w 9126953260600595749
      // 4e6: lload 1
      // 4e7: lxor
      // 4e8: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: iastore
      // 4ee: dup
      // 4ef: bipush 1
      // 4f0: sipush 30348
      // 4f3: ldc2_w 1006349706497638684
      // 4f6: lload 1
      // 4f7: lxor
      // 4f8: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fd: iastore
      // 4fe: dup
      // 4ff: bipush 2
      // 500: sipush 12198
      // 503: ldc2_w 1747388339401037887
      // 506: lload 1
      // 507: lxor
      // 508: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50d: iastore
      // 50e: dup
      // 50f: bipush 3
      // 510: sipush 30336
      // 513: ldc2_w 5722346953049948420
      // 516: lload 1
      // 517: lxor
      // 518: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51d: iastore
      // 51e: dup
      // 51f: bipush 4
      // 520: sipush 13178
      // 523: ldc2_w 6556778725633000697
      // 526: lload 1
      // 527: lxor
      // 528: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52d: iastore
      // 52e: dup
      // 52f: bipush 5
      // 530: sipush 2139
      // 533: ldc2_w 1010242607817277399
      // 536: lload 1
      // 537: lxor
      // 538: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53d: iastore
      // 53e: ldc2_w -5537339516443932649
      // 541: lload 1
      // 542: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: invokespecial a/AI.<init> (La/xr;La/N9;)V
      // 54a: bipush 3
      // 54b: anewarray 145
      // 54e: dup
      // 54f: bipush 0
      // 550: aload 0
      // 551: getfield a/U6.f La/bN;
      // 554: aastore
      // 555: dup
      // 556: bipush 1
      // 557: aload 0
      // 558: getfield a/U6.V La/bN;
      // 55b: aastore
      // 55c: dup
      // 55d: bipush 2
      // 55e: aload 0
      // 55f: getfield a/U6.N La/bN;
      // 562: aastore
      // 563: ldc2_w -5538185639612298532
      // 566: lload 1
      // 567: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AI; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56c: putfield a/U6.R La/AI;
      // 56f: aload 0
      // 570: new a/bN
      // 573: dup
      // 574: sipush 2867
      // 577: ldc2_w 1692568260093590706
      // 57a: lload 1
      // 57b: lxor
      // 57c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: newarray 10
      // 583: dup
      // 584: bipush 0
      // 585: sipush 1622
      // 588: ldc2_w 2396468359139373534
      // 58b: lload 1
      // 58c: lxor
      // 58d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 592: iastore
      // 593: dup
      // 594: bipush 1
      // 595: sipush 13233
      // 598: ldc2_w 6366608246019621929
      // 59b: lload 1
      // 59c: lxor
      // 59d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: iastore
      // 5a3: dup
      // 5a4: bipush 2
      // 5a5: sipush 1541
      // 5a8: ldc2_w 6710918433773171088
      // 5ab: lload 1
      // 5ac: lxor
      // 5ad: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b2: iastore
      // 5b3: dup
      // 5b4: bipush 3
      // 5b5: sipush 30348
      // 5b8: ldc2_w 1006349706497638684
      // 5bb: lload 1
      // 5bc: lxor
      // 5bd: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c2: iastore
      // 5c3: dup
      // 5c4: bipush 4
      // 5c5: sipush 22446
      // 5c8: ldc2_w 1019946842668687421
      // 5cb: lload 1
      // 5cc: lxor
      // 5cd: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d2: iastore
      // 5d3: dup
      // 5d4: bipush 5
      // 5d5: sipush 20850
      // 5d8: ldc2_w 2789692858061252323
      // 5db: lload 1
      // 5dc: lxor
      // 5dd: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e2: iastore
      // 5e3: dup
      // 5e4: sipush 23638
      // 5e7: ldc2_w 7783073353795136460
      // 5ea: lload 1
      // 5eb: lxor
      // 5ec: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f1: sipush 6935
      // 5f4: ldc2_w 8886844113501662337
      // 5f7: lload 1
      // 5f8: lxor
      // 5f9: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fe: iastore
      // 5ff: dup
      // 600: sipush 14119
      // 603: ldc2_w 3290035043409821857
      // 606: lload 1
      // 607: lxor
      // 608: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60d: sipush 13178
      // 610: ldc2_w 6556778725633000697
      // 613: lload 1
      // 614: lxor
      // 615: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61a: iastore
      // 61b: dup
      // 61c: sipush 9026
      // 61f: ldc2_w 678099687658132702
      // 622: lload 1
      // 623: lxor
      // 624: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 629: sipush 24787
      // 62c: ldc2_w 7371638421330253657
      // 62f: lload 1
      // 630: lxor
      // 631: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 636: iastore
      // 637: dup
      // 638: sipush 6307
      // 63b: ldc2_w 8158931160293977912
      // 63e: lload 1
      // 63f: lxor
      // 640: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 645: sipush 22764
      // 648: ldc2_w 2129350594802577275
      // 64b: lload 1
      // 64c: lxor
      // 64d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 652: iastore
      // 653: dup
      // 654: sipush 23418
      // 657: ldc2_w 352408433948880125
      // 65a: lload 1
      // 65b: lxor
      // 65c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 661: sipush 20850
      // 664: ldc2_w 2789692858061252323
      // 667: lload 1
      // 668: lxor
      // 669: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66e: iastore
      // 66f: dup
      // 670: sipush 11467
      // 673: ldc2_w 5231411518622505817
      // 676: lload 1
      // 677: lxor
      // 678: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67d: sipush 25734
      // 680: ldc2_w 165428923712787224
      // 683: lload 1
      // 684: lxor
      // 685: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68a: iastore
      // 68b: ldc2_w -5537339516443932649
      // 68e: lload 1
      // 68f: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 694: invokespecial a/bN.<init> (La/N9;)V
      // 697: ldc2_w 0.009999999776482582
      // 69a: ldc2_w -5537610597716956566
      // 69d: lload 1
      // 69e: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a3: ldc2_w -5.0
      // 6a6: ldc2_w -5537241005868873998
      // 6a9: lload 1
      // 6aa: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6af: ldc2_w 5.0
      // 6b2: ldc2_w -5538239568155693542
      // 6b5: lload 1
      // 6b6: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bb: dconst_0
      // 6bc: ldc2_w -5538986210696122762
      // 6bf: lload 1
      // 6c0: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c5: putfield a/U6.P La/bN;
      // 6c8: aload 0
      // 6c9: new a/bN
      // 6cc: dup
      // 6cd: sipush 2867
      // 6d0: ldc2_w 1692568260093590706
      // 6d3: lload 1
      // 6d4: lxor
      // 6d5: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6da: newarray 10
      // 6dc: dup
      // 6dd: bipush 0
      // 6de: sipush 1622
      // 6e1: ldc2_w 2396468359139373534
      // 6e4: lload 1
      // 6e5: lxor
      // 6e6: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6eb: iastore
      // 6ec: dup
      // 6ed: bipush 1
      // 6ee: sipush 13233
      // 6f1: ldc2_w 6366608246019621929
      // 6f4: lload 1
      // 6f5: lxor
      // 6f6: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fb: iastore
      // 6fc: dup
      // 6fd: bipush 2
      // 6fe: sipush 1541
      // 701: ldc2_w 6710918433773171088
      // 704: lload 1
      // 705: lxor
      // 706: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70b: iastore
      // 70c: dup
      // 70d: bipush 3
      // 70e: sipush 30348
      // 711: ldc2_w 1006349706497638684
      // 714: lload 1
      // 715: lxor
      // 716: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71b: iastore
      // 71c: dup
      // 71d: bipush 4
      // 71e: sipush 22446
      // 721: ldc2_w 1019946842668687421
      // 724: lload 1
      // 725: lxor
      // 726: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72b: iastore
      // 72c: dup
      // 72d: bipush 5
      // 72e: sipush 20850
      // 731: ldc2_w 2789692858061252323
      // 734: lload 1
      // 735: lxor
      // 736: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73b: iastore
      // 73c: dup
      // 73d: sipush 23638
      // 740: ldc2_w 7783073353795136460
      // 743: lload 1
      // 744: lxor
      // 745: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74a: sipush 6935
      // 74d: ldc2_w 8886844113501662337
      // 750: lload 1
      // 751: lxor
      // 752: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 757: iastore
      // 758: dup
      // 759: sipush 14119
      // 75c: ldc2_w 3290035043409821857
      // 75f: lload 1
      // 760: lxor
      // 761: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 766: sipush 13178
      // 769: ldc2_w 6556778725633000697
      // 76c: lload 1
      // 76d: lxor
      // 76e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 773: iastore
      // 774: dup
      // 775: sipush 9026
      // 778: ldc2_w 678099687658132702
      // 77b: lload 1
      // 77c: lxor
      // 77d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 782: sipush 24787
      // 785: ldc2_w 7371638421330253657
      // 788: lload 1
      // 789: lxor
      // 78a: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78f: iastore
      // 790: dup
      // 791: sipush 6307
      // 794: ldc2_w 8158931160293977912
      // 797: lload 1
      // 798: lxor
      // 799: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79e: sipush 22764
      // 7a1: ldc2_w 2129350594802577275
      // 7a4: lload 1
      // 7a5: lxor
      // 7a6: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ab: iastore
      // 7ac: dup
      // 7ad: sipush 23418
      // 7b0: ldc2_w 352408433948880125
      // 7b3: lload 1
      // 7b4: lxor
      // 7b5: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ba: sipush 20850
      // 7bd: ldc2_w 2789692858061252323
      // 7c0: lload 1
      // 7c1: lxor
      // 7c2: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c7: iastore
      // 7c8: dup
      // 7c9: sipush 11467
      // 7cc: ldc2_w 5231411518622505817
      // 7cf: lload 1
      // 7d0: lxor
      // 7d1: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d6: sipush 32153
      // 7d9: ldc2_w 5274727957775043078
      // 7dc: lload 1
      // 7dd: lxor
      // 7de: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e3: iastore
      // 7e4: ldc2_w -5537339516443932649
      // 7e7: lload 1
      // 7e8: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ed: invokespecial a/bN.<init> (La/N9;)V
      // 7f0: ldc2_w 0.009999999776482582
      // 7f3: ldc2_w -5537610597716956566
      // 7f6: lload 1
      // 7f7: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fc: ldc2_w -5.0
      // 7ff: ldc2_w -5537241005868873998
      // 802: lload 1
      // 803: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 808: ldc2_w 5.0
      // 80b: ldc2_w -5538239568155693542
      // 80e: lload 1
      // 80f: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 814: dconst_0
      // 815: ldc2_w -5538986210696122762
      // 818: lload 1
      // 819: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81e: putfield a/U6.z La/bN;
      // 821: aload 0
      // 822: new a/bN
      // 825: dup
      // 826: sipush 2867
      // 829: ldc2_w 1692568260093590706
      // 82c: lload 1
      // 82d: lxor
      // 82e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 833: newarray 10
      // 835: dup
      // 836: bipush 0
      // 837: sipush 1622
      // 83a: ldc2_w 2396468359139373534
      // 83d: lload 1
      // 83e: lxor
      // 83f: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 844: iastore
      // 845: dup
      // 846: bipush 1
      // 847: sipush 13233
      // 84a: ldc2_w 6366608246019621929
      // 84d: lload 1
      // 84e: lxor
      // 84f: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 854: iastore
      // 855: dup
      // 856: bipush 2
      // 857: sipush 1541
      // 85a: ldc2_w 6710918433773171088
      // 85d: lload 1
      // 85e: lxor
      // 85f: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 864: iastore
      // 865: dup
      // 866: bipush 3
      // 867: sipush 30348
      // 86a: ldc2_w 1006349706497638684
      // 86d: lload 1
      // 86e: lxor
      // 86f: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 874: iastore
      // 875: dup
      // 876: bipush 4
      // 877: sipush 22446
      // 87a: ldc2_w 1019946842668687421
      // 87d: lload 1
      // 87e: lxor
      // 87f: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 884: iastore
      // 885: dup
      // 886: bipush 5
      // 887: sipush 20850
      // 88a: ldc2_w 2789692858061252323
      // 88d: lload 1
      // 88e: lxor
      // 88f: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 894: iastore
      // 895: dup
      // 896: sipush 23638
      // 899: ldc2_w 7783073353795136460
      // 89c: lload 1
      // 89d: lxor
      // 89e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a3: sipush 6935
      // 8a6: ldc2_w 8886844113501662337
      // 8a9: lload 1
      // 8aa: lxor
      // 8ab: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b0: iastore
      // 8b1: dup
      // 8b2: sipush 14119
      // 8b5: ldc2_w 3290035043409821857
      // 8b8: lload 1
      // 8b9: lxor
      // 8ba: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8bf: sipush 13178
      // 8c2: ldc2_w 6556778725633000697
      // 8c5: lload 1
      // 8c6: lxor
      // 8c7: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8cc: iastore
      // 8cd: dup
      // 8ce: sipush 9026
      // 8d1: ldc2_w 678099687658132702
      // 8d4: lload 1
      // 8d5: lxor
      // 8d6: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8db: sipush 24787
      // 8de: ldc2_w 7371638421330253657
      // 8e1: lload 1
      // 8e2: lxor
      // 8e3: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e8: iastore
      // 8e9: dup
      // 8ea: sipush 6307
      // 8ed: ldc2_w 8158931160293977912
      // 8f0: lload 1
      // 8f1: lxor
      // 8f2: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f7: sipush 22764
      // 8fa: ldc2_w 2129350594802577275
      // 8fd: lload 1
      // 8fe: lxor
      // 8ff: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 904: iastore
      // 905: dup
      // 906: sipush 23418
      // 909: ldc2_w 352408433948880125
      // 90c: lload 1
      // 90d: lxor
      // 90e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 913: sipush 20850
      // 916: ldc2_w 2789692858061252323
      // 919: lload 1
      // 91a: lxor
      // 91b: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 920: iastore
      // 921: dup
      // 922: sipush 11467
      // 925: ldc2_w 5231411518622505817
      // 928: lload 1
      // 929: lxor
      // 92a: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92f: sipush 23725
      // 932: ldc2_w 1777103323659234088
      // 935: lload 1
      // 936: lxor
      // 937: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93c: iastore
      // 93d: ldc2_w -5537339516443932649
      // 940: lload 1
      // 941: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 946: invokespecial a/bN.<init> (La/N9;)V
      // 949: ldc2_w 0.009999999776482582
      // 94c: ldc2_w -5537610597716956566
      // 94f: lload 1
      // 950: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 955: ldc2_w -3.0
      // 958: ldc2_w -5537241005868873998
      // 95b: lload 1
      // 95c: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 961: ldc2_w 3.0
      // 964: ldc2_w -5538239568155693542
      // 967: lload 1
      // 968: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96d: dconst_0
      // 96e: ldc2_w -5538986210696122762
      // 971: lload 1
      // 972: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 977: putfield a/U6.Q La/bN;
      // 97a: aload 0
      // 97b: new a/AI
      // 97e: dup
      // 97f: aload 0
      // 980: sipush 23638
      // 983: ldc2_w 7783073353795136460
      // 986: lload 1
      // 987: lxor
      // 988: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98d: newarray 10
      // 98f: dup
      // 990: bipush 0
      // 991: sipush 4721
      // 994: ldc2_w 6456487908967654885
      // 997: lload 1
      // 998: lxor
      // 999: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99e: iastore
      // 99f: dup
      // 9a0: bipush 1
      // 9a1: sipush 13874
      // 9a4: ldc2_w 8340072678894076348
      // 9a7: lload 1
      // 9a8: lxor
      // 9a9: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ae: iastore
      // 9af: dup
      // 9b0: bipush 2
      // 9b1: sipush 13874
      // 9b4: ldc2_w 8340072678894076348
      // 9b7: lload 1
      // 9b8: lxor
      // 9b9: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9be: iastore
      // 9bf: dup
      // 9c0: bipush 3
      // 9c1: sipush 17102
      // 9c4: ldc2_w 1274910766200812867
      // 9c7: lload 1
      // 9c8: lxor
      // 9c9: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ce: iastore
      // 9cf: dup
      // 9d0: bipush 4
      // 9d1: sipush 22764
      // 9d4: ldc2_w 2129350594802577275
      // 9d7: lload 1
      // 9d8: lxor
      // 9d9: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9de: iastore
      // 9df: dup
      // 9e0: bipush 5
      // 9e1: sipush 24570
      // 9e4: ldc2_w 5638262240159590522
      // 9e7: lload 1
      // 9e8: lxor
      // 9e9: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ee: iastore
      // 9ef: ldc2_w -5537339516443932649
      // 9f2: lload 1
      // 9f3: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f8: invokespecial a/AI.<init> (La/xr;La/N9;)V
      // 9fb: bipush 3
      // 9fc: anewarray 145
      // 9ff: dup
      // a00: bipush 0
      // a01: aload 0
      // a02: getfield a/U6.P La/bN;
      // a05: aastore
      // a06: dup
      // a07: bipush 1
      // a08: aload 0
      // a09: getfield a/U6.z La/bN;
      // a0c: aastore
      // a0d: dup
      // a0e: bipush 2
      // a0f: aload 0
      // a10: getfield a/U6.Q La/bN;
      // a13: aastore
      // a14: ldc2_w -5538185639612298532
      // a17: lload 1
      // a18: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AI; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1d: putfield a/U6.F La/AI;
      // a20: aload 0
      // a21: new a/bN
      // a24: dup
      // a25: sipush 17436
      // a28: ldc2_w 51898440862233495
      // a2b: lload 1
      // a2c: lxor
      // a2d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a32: newarray 10
      // a34: dup
      // a35: bipush 0
      // a36: sipush 1622
      // a39: ldc2_w 2396468359139373534
      // a3c: lload 1
      // a3d: lxor
      // a3e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a43: iastore
      // a44: dup
      // a45: bipush 1
      // a46: sipush 13233
      // a49: ldc2_w 6366608246019621929
      // a4c: lload 1
      // a4d: lxor
      // a4e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a53: iastore
      // a54: dup
      // a55: bipush 2
      // a56: sipush 1541
      // a59: ldc2_w 6710918433773171088
      // a5c: lload 1
      // a5d: lxor
      // a5e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a63: iastore
      // a64: dup
      // a65: bipush 3
      // a66: sipush 30348
      // a69: ldc2_w 1006349706497638684
      // a6c: lload 1
      // a6d: lxor
      // a6e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a73: iastore
      // a74: dup
      // a75: bipush 4
      // a76: sipush 22446
      // a79: ldc2_w 1019946842668687421
      // a7c: lload 1
      // a7d: lxor
      // a7e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a83: iastore
      // a84: dup
      // a85: bipush 5
      // a86: sipush 20850
      // a89: ldc2_w 2789692858061252323
      // a8c: lload 1
      // a8d: lxor
      // a8e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a93: iastore
      // a94: dup
      // a95: sipush 23638
      // a98: ldc2_w 7783073353795136460
      // a9b: lload 1
      // a9c: lxor
      // a9d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa2: sipush 6228
      // aa5: ldc2_w 7191666681517354953
      // aa8: lload 1
      // aa9: lxor
      // aaa: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aaf: iastore
      // ab0: dup
      // ab1: sipush 14119
      // ab4: ldc2_w 3290035043409821857
      // ab7: lload 1
      // ab8: lxor
      // ab9: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // abe: sipush 13178
      // ac1: ldc2_w 6556778725633000697
      // ac4: lload 1
      // ac5: lxor
      // ac6: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // acb: iastore
      // acc: dup
      // acd: sipush 9026
      // ad0: ldc2_w 678099687658132702
      // ad3: lload 1
      // ad4: lxor
      // ad5: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ada: sipush 24570
      // add: ldc2_w 5638262240159590522
      // ae0: lload 1
      // ae1: lxor
      // ae2: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae7: iastore
      // ae8: dup
      // ae9: sipush 6307
      // aec: ldc2_w 8158931160293977912
      // aef: lload 1
      // af0: lxor
      // af1: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af6: sipush 20115
      // af9: ldc2_w 7931636696017336602
      // afc: lload 1
      // afd: lxor
      // afe: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b03: iastore
      // b04: dup
      // b05: sipush 23418
      // b08: ldc2_w 352408433948880125
      // b0b: lload 1
      // b0c: lxor
      // b0d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b12: sipush 24570
      // b15: ldc2_w 5638262240159590522
      // b18: lload 1
      // b19: lxor
      // b1a: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1f: iastore
      // b20: dup
      // b21: sipush 11467
      // b24: ldc2_w 5231411518622505817
      // b27: lload 1
      // b28: lxor
      // b29: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2e: sipush 22764
      // b31: ldc2_w 2129350594802577275
      // b34: lload 1
      // b35: lxor
      // b36: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3b: iastore
      // b3c: dup
      // b3d: sipush 2867
      // b40: ldc2_w 1692568260093590706
      // b43: lload 1
      // b44: lxor
      // b45: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4a: sipush 20850
      // b4d: ldc2_w 2789692858061252323
      // b50: lload 1
      // b51: lxor
      // b52: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b57: iastore
      // b58: dup
      // b59: sipush 21044
      // b5c: ldc2_w 5866461668182123958
      // b5f: lload 1
      // b60: lxor
      // b61: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b66: sipush 25734
      // b69: ldc2_w 165428923712787224
      // b6c: lload 1
      // b6d: lxor
      // b6e: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b73: iastore
      // b74: ldc2_w -5537339516443932649
      // b77: lload 1
      // b78: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7d: invokespecial a/bN.<init> (La/N9;)V
      // b80: dconst_1
      // b81: ldc2_w -5537610597716956566
      // b84: lload 1
      // b85: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8a: ldc2_w -360.0
      // b8d: ldc2_w -5537241005868873998
      // b90: lload 1
      // b91: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b96: ldc2_w 360.0
      // b99: ldc2_w -5538239568155693542
      // b9c: lload 1
      // b9d: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba2: dconst_0
      // ba3: ldc2_w -5538986210696122762
      // ba6: lload 1
      // ba7: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bac: putfield a/U6.H La/bN;
      // baf: aload 0
      // bb0: new a/bN
      // bb3: dup
      // bb4: sipush 17436
      // bb7: ldc2_w 51898440862233495
      // bba: lload 1
      // bbb: lxor
      // bbc: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc1: newarray 10
      // bc3: dup
      // bc4: bipush 0
      // bc5: sipush 1622
      // bc8: ldc2_w 2396468359139373534
      // bcb: lload 1
      // bcc: lxor
      // bcd: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd2: iastore
      // bd3: dup
      // bd4: bipush 1
      // bd5: sipush 13233
      // bd8: ldc2_w 6366608246019621929
      // bdb: lload 1
      // bdc: lxor
      // bdd: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be2: iastore
      // be3: dup
      // be4: bipush 2
      // be5: sipush 1541
      // be8: ldc2_w 6710918433773171088
      // beb: lload 1
      // bec: lxor
      // bed: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf2: iastore
      // bf3: dup
      // bf4: bipush 3
      // bf5: sipush 30348
      // bf8: ldc2_w 1006349706497638684
      // bfb: lload 1
      // bfc: lxor
      // bfd: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c02: iastore
      // c03: dup
      // c04: bipush 4
      // c05: sipush 22446
      // c08: ldc2_w 1019946842668687421
      // c0b: lload 1
      // c0c: lxor
      // c0d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c12: iastore
      // c13: dup
      // c14: bipush 5
      // c15: sipush 20850
      // c18: ldc2_w 2789692858061252323
      // c1b: lload 1
      // c1c: lxor
      // c1d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c22: iastore
      // c23: dup
      // c24: sipush 23638
      // c27: ldc2_w 7783073353795136460
      // c2a: lload 1
      // c2b: lxor
      // c2c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c31: sipush 6228
      // c34: ldc2_w 7191666681517354953
      // c37: lload 1
      // c38: lxor
      // c39: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3e: iastore
      // c3f: dup
      // c40: sipush 14119
      // c43: ldc2_w 3290035043409821857
      // c46: lload 1
      // c47: lxor
      // c48: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4d: sipush 13178
      // c50: ldc2_w 6556778725633000697
      // c53: lload 1
      // c54: lxor
      // c55: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5a: iastore
      // c5b: dup
      // c5c: sipush 9026
      // c5f: ldc2_w 678099687658132702
      // c62: lload 1
      // c63: lxor
      // c64: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c69: sipush 24570
      // c6c: ldc2_w 5638262240159590522
      // c6f: lload 1
      // c70: lxor
      // c71: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c76: iastore
      // c77: dup
      // c78: sipush 6307
      // c7b: ldc2_w 8158931160293977912
      // c7e: lload 1
      // c7f: lxor
      // c80: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c85: sipush 20115
      // c88: ldc2_w 7931636696017336602
      // c8b: lload 1
      // c8c: lxor
      // c8d: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c92: iastore
      // c93: dup
      // c94: sipush 23418
      // c97: ldc2_w 352408433948880125
      // c9a: lload 1
      // c9b: lxor
      // c9c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca1: sipush 24570
      // ca4: ldc2_w 5638262240159590522
      // ca7: lload 1
      // ca8: lxor
      // ca9: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cae: iastore
      // caf: dup
      // cb0: sipush 11467
      // cb3: ldc2_w 5231411518622505817
      // cb6: lload 1
      // cb7: lxor
      // cb8: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cbd: sipush 22764
      // cc0: ldc2_w 2129350594802577275
      // cc3: lload 1
      // cc4: lxor
      // cc5: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cca: iastore
      // ccb: dup
      // ccc: sipush 2867
      // ccf: ldc2_w 1692568260093590706
      // cd2: lload 1
      // cd3: lxor
      // cd4: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd9: sipush 20850
      // cdc: ldc2_w 2789692858061252323
      // cdf: lload 1
      // ce0: lxor
      // ce1: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce6: iastore
      // ce7: dup
      // ce8: sipush 21044
      // ceb: ldc2_w 5866461668182123958
      // cee: lload 1
      // cef: lxor
      // cf0: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf5: sipush 32153
      // cf8: ldc2_w 5274727957775043078
      // cfb: lload 1
      // cfc: lxor
      // cfd: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d02: iastore
      // d03: ldc2_w -5537339516443932649
      // d06: lload 1
      // d07: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0c: invokespecial a/bN.<init> (La/N9;)V
      // d0f: dconst_1
      // d10: ldc2_w -5537610597716956566
      // d13: lload 1
      // d14: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d19: ldc2_w -360.0
      // d1c: ldc2_w -5537241005868873998
      // d1f: lload 1
      // d20: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d25: ldc2_w 360.0
      // d28: ldc2_w -5538239568155693542
      // d2b: lload 1
      // d2c: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d31: dconst_0
      // d32: ldc2_w -5538986210696122762
      // d35: lload 1
      // d36: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3b: putfield a/U6.M La/bN;
      // d3e: aload 0
      // d3f: new a/bN
      // d42: dup
      // d43: sipush 17436
      // d46: ldc2_w 51898440862233495
      // d49: lload 1
      // d4a: lxor
      // d4b: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d50: newarray 10
      // d52: dup
      // d53: bipush 0
      // d54: sipush 1622
      // d57: ldc2_w 2396468359139373534
      // d5a: lload 1
      // d5b: lxor
      // d5c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d61: iastore
      // d62: dup
      // d63: bipush 1
      // d64: sipush 13233
      // d67: ldc2_w 6366608246019621929
      // d6a: lload 1
      // d6b: lxor
      // d6c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d71: iastore
      // d72: dup
      // d73: bipush 2
      // d74: sipush 1541
      // d77: ldc2_w 6710918433773171088
      // d7a: lload 1
      // d7b: lxor
      // d7c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d81: iastore
      // d82: dup
      // d83: bipush 3
      // d84: sipush 30348
      // d87: ldc2_w 1006349706497638684
      // d8a: lload 1
      // d8b: lxor
      // d8c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d91: iastore
      // d92: dup
      // d93: bipush 4
      // d94: sipush 22446
      // d97: ldc2_w 1019946842668687421
      // d9a: lload 1
      // d9b: lxor
      // d9c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da1: iastore
      // da2: dup
      // da3: bipush 5
      // da4: sipush 20850
      // da7: ldc2_w 2789692858061252323
      // daa: lload 1
      // dab: lxor
      // dac: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db1: iastore
      // db2: dup
      // db3: sipush 23638
      // db6: ldc2_w 7783073353795136460
      // db9: lload 1
      // dba: lxor
      // dbb: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc0: sipush 6228
      // dc3: ldc2_w 7191666681517354953
      // dc6: lload 1
      // dc7: lxor
      // dc8: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dcd: iastore
      // dce: dup
      // dcf: sipush 14119
      // dd2: ldc2_w 3290035043409821857
      // dd5: lload 1
      // dd6: lxor
      // dd7: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ddc: sipush 13178
      // ddf: ldc2_w 6556778725633000697
      // de2: lload 1
      // de3: lxor
      // de4: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de9: iastore
      // dea: dup
      // deb: sipush 9026
      // dee: ldc2_w 678099687658132702
      // df1: lload 1
      // df2: lxor
      // df3: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df8: sipush 24570
      // dfb: ldc2_w 5638262240159590522
      // dfe: lload 1
      // dff: lxor
      // e00: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e05: iastore
      // e06: dup
      // e07: sipush 6307
      // e0a: ldc2_w 8158931160293977912
      // e0d: lload 1
      // e0e: lxor
      // e0f: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e14: sipush 20115
      // e17: ldc2_w 7931636696017336602
      // e1a: lload 1
      // e1b: lxor
      // e1c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e21: iastore
      // e22: dup
      // e23: sipush 23418
      // e26: ldc2_w 352408433948880125
      // e29: lload 1
      // e2a: lxor
      // e2b: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e30: sipush 24570
      // e33: ldc2_w 5638262240159590522
      // e36: lload 1
      // e37: lxor
      // e38: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3d: iastore
      // e3e: dup
      // e3f: sipush 11467
      // e42: ldc2_w 5231411518622505817
      // e45: lload 1
      // e46: lxor
      // e47: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4c: sipush 22764
      // e4f: ldc2_w 2129350594802577275
      // e52: lload 1
      // e53: lxor
      // e54: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e59: iastore
      // e5a: dup
      // e5b: sipush 2867
      // e5e: ldc2_w 1692568260093590706
      // e61: lload 1
      // e62: lxor
      // e63: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e68: sipush 20850
      // e6b: ldc2_w 2789692858061252323
      // e6e: lload 1
      // e6f: lxor
      // e70: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e75: iastore
      // e76: dup
      // e77: sipush 21044
      // e7a: ldc2_w 5866461668182123958
      // e7d: lload 1
      // e7e: lxor
      // e7f: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e84: sipush 23725
      // e87: ldc2_w 1777103323659234088
      // e8a: lload 1
      // e8b: lxor
      // e8c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e91: iastore
      // e92: ldc2_w -5537339516443932649
      // e95: lload 1
      // e96: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9b: invokespecial a/bN.<init> (La/N9;)V
      // e9e: dconst_1
      // e9f: ldc2_w -5537610597716956566
      // ea2: lload 1
      // ea3: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ea8: ldc2_w -360.0
      // eab: ldc2_w -5537241005868873998
      // eae: lload 1
      // eaf: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb4: ldc2_w 360.0
      // eb7: ldc2_w -5538239568155693542
      // eba: lload 1
      // ebb: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ec0: dconst_0
      // ec1: ldc2_w -5538986210696122762
      // ec4: lload 1
      // ec5: invokedynamic $ (Ljava/lang/Object;DJJ)La/bN; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eca: putfield a/U6.k La/bN;
      // ecd: aload 0
      // ece: new a/AI
      // ed1: dup
      // ed2: aload 0
      // ed3: sipush 9026
      // ed6: ldc2_w 678099687658132702
      // ed9: lload 1
      // eda: lxor
      // edb: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee0: newarray 10
      // ee2: dup
      // ee3: bipush 0
      // ee4: sipush 6228
      // ee7: ldc2_w 7191666681517354953
      // eea: lload 1
      // eeb: lxor
      // eec: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef1: iastore
      // ef2: dup
      // ef3: bipush 1
      // ef4: sipush 13178
      // ef7: ldc2_w 6556778725633000697
      // efa: lload 1
      // efb: lxor
      // efc: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f01: iastore
      // f02: dup
      // f03: bipush 2
      // f04: sipush 24570
      // f07: ldc2_w 5638262240159590522
      // f0a: lload 1
      // f0b: lxor
      // f0c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f11: iastore
      // f12: dup
      // f13: bipush 3
      // f14: sipush 20115
      // f17: ldc2_w 7931636696017336602
      // f1a: lload 1
      // f1b: lxor
      // f1c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f21: iastore
      // f22: dup
      // f23: bipush 4
      // f24: sipush 24570
      // f27: ldc2_w 5638262240159590522
      // f2a: lload 1
      // f2b: lxor
      // f2c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f31: iastore
      // f32: dup
      // f33: bipush 5
      // f34: sipush 1541
      // f37: ldc2_w 6710918433773171088
      // f3a: lload 1
      // f3b: lxor
      // f3c: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f41: iastore
      // f42: dup
      // f43: sipush 23638
      // f46: ldc2_w 7783073353795136460
      // f49: lload 1
      // f4a: lxor
      // f4b: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f50: sipush 13178
      // f53: ldc2_w 6556778725633000697
      // f56: lload 1
      // f57: lxor
      // f58: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f5d: iastore
      // f5e: dup
      // f5f: sipush 14119
      // f62: ldc2_w 3290035043409821857
      // f65: lload 1
      // f66: lxor
      // f67: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f6c: sipush 30348
      // f6f: ldc2_w 1006349706497638684
      // f72: lload 1
      // f73: lxor
      // f74: invokedynamic w (IJ)I bsm=a/U6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f79: iastore
      // f7a: ldc2_w -5537339516443932649
      // f7d: lload 1
      // f7e: invokedynamic a (Ljava/lang/Object;JJ)La/N9; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f83: invokespecial a/AI.<init> (La/xr;La/N9;)V
      // f86: bipush 3
      // f87: anewarray 145
      // f8a: dup
      // f8b: bipush 0
      // f8c: aload 0
      // f8d: getfield a/U6.H La/bN;
      // f90: aastore
      // f91: dup
      // f92: bipush 1
      // f93: aload 0
      // f94: getfield a/U6.M La/bN;
      // f97: aastore
      // f98: dup
      // f99: bipush 2
      // f9a: aload 0
      // f9b: getfield a/U6.k La/bN;
      // f9e: aastore
      // f9f: ldc2_w -5538185639612298532
      // fa2: lload 1
      // fa3: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AI; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fa8: putfield a/U6.I La/AI;
      // fab: aload 3
      // fac: ifnonnull fe0
      // faf: ldc2_w -5538865947650162641
      // fb2: lload 1
      // fb3: invokedynamic a (JJ)Z bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fb8: ifeq fd6
      // fbb: goto fc8
      // fbe: ldc2_w -5537570113036155814
      // fc1: lload 1
      // fc2: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fc7: athrow
      // fc8: bipush 0
      // fc9: goto fd7
      // fcc: ldc2_w -5537570113036155814
      // fcf: lload 1
      // fd0: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fd5: athrow
      // fd6: bipush 1
      // fd7: ldc2_w -5537722061521262889
      // fda: lload 1
      // fdb: invokedynamic a (ZJJ)V bsm=a/U6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fe0: return
      // try (532 -> 1783): 1784 a/Pl
      // try (1779 -> 1790): 1790 a/Pl
   }

   public native void N(tu var1);

   public tu j() {
      long var1 = a ^ 24428541189139L;
      return new tu(
         b<"$">(this.f, 887228193390303217L, var1),
         b<"$">(this.V, 887228193390303217L, var1),
         b<"$">(this.N, 887228193390303217L, var1),
         b<"$">(this.P, 887228193390303217L, var1),
         b<"$">(this.z, 887228193390303217L, var1),
         b<"$">(this.Q, 887228193390303217L, var1),
         b<"$">(this.H, 887228193390303217L, var1),
         b<"$">(this.M, 887228193390303217L, var1),
         b<"$">(this.k, 887228193390303217L, var1)
      );
   }

   @Generated
   public native bN E();

   @Generated
   public native bN Y();

   @Generated
   public native bN y();

   @Generated
   public AI j() {
      return this.R;
   }

   @Generated
   public native bN t();

   @Generated
   public native bN m();

   @Generated
   public native bN q();

   @Generated
   public native AI C();

   @Generated
   public native bN J();

   @Generated
   public native bN M();

   @Generated
   public native bN c();

   @Generated
   public native AI P();

   public static void O(String var0) {
      h = var0;
   }

   public static String H() {
      return h;
   }

   static {
      Loader.initClass(U6.class);
      _31685d8bebf87326a2c0a3aa8c410ecd();
   }

   private static native Pl a(Pl var0);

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

   private static native void _31685d8bebf87326a2c0a3aa8c410ecd();
}
