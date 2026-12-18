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
import org.jspecify.annotations.Nullable;

public class h3 extends xC implements zC, F5 {
   private final bN N;
   private final bJ D;
   private final AQ V;
   private final AQ F;
   private final AQ L;
   private final AQ h;
   private final AQ o;
   private final Aw X;
   private final bv O;
   private final bu q;
   private final rR a;
   private final rR s;
   private final rR g;
   private final AV b;
   private final bt w;
   private final b2 u;
   private final bN l;
   private final A5 z;
   private final bN E;
   private final AQ U;
   private final d3 R;
   private final Fc d;
   private final Sz p;
   private zr k;
   private static long c;
   private static String[] f;
   private static ConcurrentMap j;
   private static Map n;
   private static long[] r;
   private static ConcurrentMap v;
   private static Map A;
   private static Object[] G;
   private static String[] I;

   public h3() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 0000: getstatic a/h3.c J
      // 0003: ldc2_w 122852665281366
      // 0006: lxor
      // 0007: lstore 1
      // 0008: lload 1
      // 0009: dup2
      // 000a: ldc2_w 119049119321595
      // 000d: lxor
      // 000e: lstore 3
      // 000f: pop2
      // 0010: aload 0
      // 0011: sipush 27185
      // 0014: ldc2_w 5374207279637434795
      // 0017: lload 1
      // 0018: lxor
      // 0019: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 001e: bipush 0
      // 001f: getstatic a/zO.c La/zO;
      // 0022: invokestatic a/eu.B (IZLa/zO;)La/eu;
      // 0025: invokespecial a/xC.<init> (La/eu;)V
      // 0028: aload 0
      // 0029: new a/bN
      // 002c: dup
      // 002d: aload 0
      // 002e: sipush 16060
      // 0031: ldc2_w 5405985332516406571
      // 0034: lload 1
      // 0035: lxor
      // 0036: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 003b: newarray 10
      // 003d: dup
      // 003e: bipush 0
      // 003f: sipush 32709
      // 0042: ldc2_w 725323332629464166
      // 0045: lload 1
      // 0046: lxor
      // 0047: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 004c: iastore
      // 004d: dup
      // 004e: bipush 1
      // 004f: sipush 5544
      // 0052: ldc2_w 2282612836743015958
      // 0055: lload 1
      // 0056: lxor
      // 0057: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 005c: iastore
      // 005d: dup
      // 005e: bipush 2
      // 005f: sipush 31804
      // 0062: ldc2_w 8211332425867495303
      // 0065: lload 1
      // 0066: lxor
      // 0067: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 006c: iastore
      // 006d: dup
      // 006e: bipush 3
      // 006f: sipush 31804
      // 0072: ldc2_w 8211332425867495303
      // 0075: lload 1
      // 0076: lxor
      // 0077: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 007c: iastore
      // 007d: dup
      // 007e: bipush 4
      // 007f: sipush 8065
      // 0082: ldc2_w 8085332544091120660
      // 0085: lload 1
      // 0086: lxor
      // 0087: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 008c: iastore
      // 008d: dup
      // 008e: bipush 5
      // 008f: sipush 28819
      // 0092: ldc2_w 4494226417877879565
      // 0095: lload 1
      // 0096: lxor
      // 0097: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009c: iastore
      // 009d: dup
      // 009e: sipush 16676
      // 00a1: ldc2_w 8043800962780379803
      // 00a4: lload 1
      // 00a5: lxor
      // 00a6: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00ab: sipush 20975
      // 00ae: ldc2_w 4396810654711163490
      // 00b1: lload 1
      // 00b2: lxor
      // 00b3: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00b8: iastore
      // 00b9: dup
      // 00ba: sipush 7204
      // 00bd: ldc2_w 7206881890309400496
      // 00c0: lload 1
      // 00c1: lxor
      // 00c2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c7: sipush 18053
      // 00ca: ldc2_w 3810611077903269127
      // 00cd: lload 1
      // 00ce: lxor
      // 00cf: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00d4: iastore
      // 00d5: dup
      // 00d6: sipush 5797
      // 00d9: ldc2_w 4776848488890395925
      // 00dc: lload 1
      // 00dd: lxor
      // 00de: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e3: sipush 4729
      // 00e6: ldc2_w 8712702399557888498
      // 00e9: lload 1
      // 00ea: lxor
      // 00eb: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f0: iastore
      // 00f1: dup
      // 00f2: sipush 10467
      // 00f5: ldc2_w 6650934688399020901
      // 00f8: lload 1
      // 00f9: lxor
      // 00fa: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00ff: sipush 5544
      // 0102: ldc2_w 2282612836743015958
      // 0105: lload 1
      // 0106: lxor
      // 0107: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 010c: iastore
      // 010d: dup
      // 010e: sipush 32534
      // 0111: ldc2_w 1737064895797068943
      // 0114: lload 1
      // 0115: lxor
      // 0116: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011b: sipush 11438
      // 011e: ldc2_w 10742209747998514
      // 0121: lload 1
      // 0122: lxor
      // 0123: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0128: iastore
      // 0129: dup
      // 012a: sipush 21983
      // 012d: ldc2_w 5854296378152726121
      // 0130: lload 1
      // 0131: lxor
      // 0132: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0137: sipush 15933
      // 013a: ldc2_w 1063984180283164090
      // 013d: lload 1
      // 013e: lxor
      // 013f: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0144: iastore
      // 0145: dup
      // 0146: sipush 10202
      // 0149: ldc2_w 4441300372121377861
      // 014c: lload 1
      // 014d: lxor
      // 014e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0153: sipush 2789
      // 0156: ldc2_w 4345072771244355935
      // 0159: lload 1
      // 015a: lxor
      // 015b: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0160: iastore
      // 0161: ldc2_w -3844937706991097798
      // 0164: lload 1
      // 0165: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016a: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 016d: ldc2_w 1.5
      // 0170: ldc2_w -3843285538276925039
      // 0173: lload 1
      // 0174: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0179: ldc2_w 1.5
      // 017c: ldc2_w -3845445963728869503
      // 017f: lload 1
      // 0180: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0185: ldc2_w 9.0
      // 0188: ldc2_w -3845944859644021937
      // 018b: lload 1
      // 018c: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0191: ldc2_w 0.1
      // 0194: ldc2_w -3845916873072473584
      // 0197: lload 1
      // 0198: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019d: sipush 25810
      // 01a0: ldc2_w 5352687839782139791
      // 01a3: lload 1
      // 01a4: lxor
      // 01a5: invokedynamic g (IJ)Ljava/lang/String; bsm=a/h3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01aa: ldc2_w -3841622106814451412
      // 01ad: lload 1
      // 01ae: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b3: putfield a/h3.N La/bN;
      // 01b6: aload 0
      // 01b7: new a/bJ
      // 01ba: dup
      // 01bb: aload 0
      // 01bc: bipush 3
      // 01bd: newarray 10
      // 01bf: dup
      // 01c0: bipush 0
      // 01c1: sipush 11384
      // 01c4: ldc2_w 216162293583632374
      // 01c7: lload 1
      // 01c8: lxor
      // 01c9: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ce: iastore
      // 01cf: dup
      // 01d0: bipush 1
      // 01d1: sipush 27903
      // 01d4: ldc2_w 3791608953792272247
      // 01d7: lload 1
      // 01d8: lxor
      // 01d9: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01de: iastore
      // 01df: dup
      // 01e0: bipush 2
      // 01e1: sipush 4157
      // 01e4: ldc2_w 5085028423839443896
      // 01e7: lload 1
      // 01e8: lxor
      // 01e9: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ee: iastore
      // 01ef: ldc2_w -3844937706991097798
      // 01f2: lload 1
      // 01f3: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f8: invokespecial a/bJ.<init> (La/xr;La/N9;)V
      // 01fb: ldc2_w 6.0
      // 01fe: ldc2_w 12.0
      // 0201: ldc2_w -3842695750663075472
      // 0204: lload 1
      // 0205: invokedynamic Ô (Ljava/lang/Object;DDJJ)La/bJ; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020a: dconst_1
      // 020b: ldc2_w -3843690459985632149
      // 020e: lload 1
      // 020f: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bJ; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0214: ldc2_w 20.0
      // 0217: ldc2_w -3845836964613321606
      // 021a: lload 1
      // 021b: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bJ; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0220: ldc2_w 0.5
      // 0223: ldc2_w -3845312038883773260
      // 0226: lload 1
      // 0227: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bJ; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022c: putfield a/h3.D La/bJ;
      // 022f: aload 0
      // 0230: new a/AQ
      // 0233: dup
      // 0234: aload 0
      // 0235: sipush 22661
      // 0238: ldc2_w 7452793271073710854
      // 023b: lload 1
      // 023c: lxor
      // 023d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0242: newarray 10
      // 0244: dup
      // 0245: bipush 0
      // 0246: sipush 4157
      // 0249: ldc2_w 5085028423839443896
      // 024c: lload 1
      // 024d: lxor
      // 024e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0253: iastore
      // 0254: dup
      // 0255: bipush 1
      // 0256: sipush 20975
      // 0259: ldc2_w 4396810654711163490
      // 025c: lload 1
      // 025d: lxor
      // 025e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0263: iastore
      // 0264: dup
      // 0265: bipush 2
      // 0266: sipush 18431
      // 0269: ldc2_w 7318278337693564013
      // 026c: lload 1
      // 026d: lxor
      // 026e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0273: iastore
      // 0274: dup
      // 0275: bipush 3
      // 0276: sipush 19613
      // 0279: ldc2_w 5654174225805096732
      // 027c: lload 1
      // 027d: lxor
      // 027e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0283: iastore
      // 0284: dup
      // 0285: bipush 4
      // 0286: sipush 31804
      // 0289: ldc2_w 8211332425867495303
      // 028c: lload 1
      // 028d: lxor
      // 028e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0293: iastore
      // 0294: dup
      // 0295: bipush 5
      // 0296: sipush 5544
      // 0299: ldc2_w 2282612836743015958
      // 029c: lload 1
      // 029d: lxor
      // 029e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a3: iastore
      // 02a4: dup
      // 02a5: sipush 16676
      // 02a8: ldc2_w 8043800962780379803
      // 02ab: lload 1
      // 02ac: lxor
      // 02ad: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b2: sipush 4729
      // 02b5: ldc2_w 8712702399557888498
      // 02b8: lload 1
      // 02b9: lxor
      // 02ba: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02bf: iastore
      // 02c0: dup
      // 02c1: sipush 7204
      // 02c4: ldc2_w 7206881890309400496
      // 02c7: lload 1
      // 02c8: lxor
      // 02c9: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ce: sipush 2789
      // 02d1: ldc2_w 4345072771244355935
      // 02d4: lload 1
      // 02d5: lxor
      // 02d6: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02db: iastore
      // 02dc: dup
      // 02dd: sipush 5797
      // 02e0: ldc2_w 4776848488890395925
      // 02e3: lload 1
      // 02e4: lxor
      // 02e5: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ea: sipush 8065
      // 02ed: ldc2_w 8085332544091120660
      // 02f0: lload 1
      // 02f1: lxor
      // 02f2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f7: iastore
      // 02f8: dup
      // 02f9: sipush 10467
      // 02fc: ldc2_w 6650934688399020901
      // 02ff: lload 1
      // 0300: lxor
      // 0301: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0306: sipush 2094
      // 0309: ldc2_w 7944102804166308758
      // 030c: lload 1
      // 030d: lxor
      // 030e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0313: iastore
      // 0314: dup
      // 0315: sipush 32534
      // 0318: ldc2_w 1737064895797068943
      // 031b: lload 1
      // 031c: lxor
      // 031d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0322: sipush 31535
      // 0325: ldc2_w 3336317237329002656
      // 0328: lload 1
      // 0329: lxor
      // 032a: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032f: iastore
      // 0330: dup
      // 0331: sipush 21983
      // 0334: ldc2_w 5854296378152726121
      // 0337: lload 1
      // 0338: lxor
      // 0339: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033e: sipush 19613
      // 0341: ldc2_w 5654174225805096732
      // 0344: lload 1
      // 0345: lxor
      // 0346: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034b: iastore
      // 034c: dup
      // 034d: sipush 10202
      // 0350: ldc2_w 4441300372121377861
      // 0353: lload 1
      // 0354: lxor
      // 0355: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035a: sipush 18053
      // 035d: ldc2_w 3810611077903269127
      // 0360: lload 1
      // 0361: lxor
      // 0362: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0367: iastore
      // 0368: dup
      // 0369: sipush 16060
      // 036c: ldc2_w 5405985332516406571
      // 036f: lload 1
      // 0370: lxor
      // 0371: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0376: sipush 2789
      // 0379: ldc2_w 4345072771244355935
      // 037c: lload 1
      // 037d: lxor
      // 037e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0383: iastore
      // 0384: ldc2_w -3844937706991097798
      // 0387: lload 1
      // 0388: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038d: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 0390: bipush 0
      // 0391: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0394: ldc2_w -3842503198680850778
      // 0397: lload 1
      // 0398: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039d: checkcast a/AQ
      // 03a0: putfield a/h3.V La/AQ;
      // 03a3: aload 0
      // 03a4: new a/AQ
      // 03a7: dup
      // 03a8: aload 0
      // 03a9: sipush 865
      // 03ac: ldc2_w 8116852914881558753
      // 03af: lload 1
      // 03b0: lxor
      // 03b1: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b6: newarray 10
      // 03b8: dup
      // 03b9: bipush 0
      // 03ba: sipush 5500
      // 03bd: ldc2_w 1443968901628653257
      // 03c0: lload 1
      // 03c1: lxor
      // 03c2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c7: iastore
      // 03c8: dup
      // 03c9: bipush 1
      // 03ca: sipush 31535
      // 03cd: ldc2_w 3336317237329002656
      // 03d0: lload 1
      // 03d1: lxor
      // 03d2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d7: iastore
      // 03d8: dup
      // 03d9: bipush 2
      // 03da: sipush 6896
      // 03dd: ldc2_w 6980981146940170592
      // 03e0: lload 1
      // 03e1: lxor
      // 03e2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e7: iastore
      // 03e8: dup
      // 03e9: bipush 3
      // 03ea: sipush 16102
      // 03ed: ldc2_w 6116027052831753562
      // 03f0: lload 1
      // 03f1: lxor
      // 03f2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f7: iastore
      // 03f8: dup
      // 03f9: bipush 4
      // 03fa: sipush 8065
      // 03fd: ldc2_w 8085332544091120660
      // 0400: lload 1
      // 0401: lxor
      // 0402: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0407: iastore
      // 0408: dup
      // 0409: bipush 5
      // 040a: sipush 5500
      // 040d: ldc2_w 1443968901628653257
      // 0410: lload 1
      // 0411: lxor
      // 0412: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0417: iastore
      // 0418: dup
      // 0419: sipush 16676
      // 041c: ldc2_w 8043800962780379803
      // 041f: lload 1
      // 0420: lxor
      // 0421: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0426: sipush 20975
      // 0429: ldc2_w 4396810654711163490
      // 042c: lload 1
      // 042d: lxor
      // 042e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0433: iastore
      // 0434: dup
      // 0435: sipush 7204
      // 0438: ldc2_w 7206881890309400496
      // 043b: lload 1
      // 043c: lxor
      // 043d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0442: sipush 4729
      // 0445: ldc2_w 8712702399557888498
      // 0448: lload 1
      // 0449: lxor
      // 044a: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044f: iastore
      // 0450: dup
      // 0451: sipush 5797
      // 0454: ldc2_w 4776848488890395925
      // 0457: lload 1
      // 0458: lxor
      // 0459: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045e: sipush 10992
      // 0461: ldc2_w 456350153409843560
      // 0464: lload 1
      // 0465: lxor
      // 0466: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046b: iastore
      // 046c: dup
      // 046d: sipush 10467
      // 0470: ldc2_w 6650934688399020901
      // 0473: lload 1
      // 0474: lxor
      // 0475: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047a: sipush 8065
      // 047d: ldc2_w 8085332544091120660
      // 0480: lload 1
      // 0481: lxor
      // 0482: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0487: iastore
      // 0488: dup
      // 0489: sipush 32534
      // 048c: ldc2_w 1737064895797068943
      // 048f: lload 1
      // 0490: lxor
      // 0491: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0496: sipush 2094
      // 0499: ldc2_w 7944102804166308758
      // 049c: lload 1
      // 049d: lxor
      // 049e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a3: iastore
      // 04a4: dup
      // 04a5: sipush 21983
      // 04a8: ldc2_w 5854296378152726121
      // 04ab: lload 1
      // 04ac: lxor
      // 04ad: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b2: sipush 5544
      // 04b5: ldc2_w 2282612836743015958
      // 04b8: lload 1
      // 04b9: lxor
      // 04ba: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04bf: iastore
      // 04c0: dup
      // 04c1: sipush 10202
      // 04c4: ldc2_w 4441300372121377861
      // 04c7: lload 1
      // 04c8: lxor
      // 04c9: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04ce: sipush 15933
      // 04d1: ldc2_w 1063984180283164090
      // 04d4: lload 1
      // 04d5: lxor
      // 04d6: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04db: iastore
      // 04dc: dup
      // 04dd: sipush 16060
      // 04e0: ldc2_w 5405985332516406571
      // 04e3: lload 1
      // 04e4: lxor
      // 04e5: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04ea: sipush 2789
      // 04ed: ldc2_w 4345072771244355935
      // 04f0: lload 1
      // 04f1: lxor
      // 04f2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f7: iastore
      // 04f8: dup
      // 04f9: sipush 22661
      // 04fc: ldc2_w 7452793271073710854
      // 04ff: lload 1
      // 0500: lxor
      // 0501: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0506: sipush 8065
      // 0509: ldc2_w 8085332544091120660
      // 050c: lload 1
      // 050d: lxor
      // 050e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0513: iastore
      // 0514: dup
      // 0515: sipush 1099
      // 0518: ldc2_w 7423575384703336425
      // 051b: lload 1
      // 051c: lxor
      // 051d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0522: sipush 4157
      // 0525: ldc2_w 5085028423839443896
      // 0528: lload 1
      // 0529: lxor
      // 052a: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052f: iastore
      // 0530: dup
      // 0531: sipush 10902
      // 0534: ldc2_w 564794569200750882
      // 0537: lload 1
      // 0538: lxor
      // 0539: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053e: sipush 31062
      // 0541: ldc2_w 3788426644418331354
      // 0544: lload 1
      // 0545: lxor
      // 0546: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054b: iastore
      // 054c: dup
      // 054d: sipush 30581
      // 0550: ldc2_w 916162293396540671
      // 0553: lload 1
      // 0554: lxor
      // 0555: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055a: sipush 5544
      // 055d: ldc2_w 2282612836743015958
      // 0560: lload 1
      // 0561: lxor
      // 0562: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0567: iastore
      // 0568: dup
      // 0569: sipush 22304
      // 056c: ldc2_w 5917901524725476541
      // 056f: lload 1
      // 0570: lxor
      // 0571: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0576: sipush 12590
      // 0579: ldc2_w 6371050962602674835
      // 057c: lload 1
      // 057d: lxor
      // 057e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0583: iastore
      // 0584: ldc2_w -3844937706991097798
      // 0587: lload 1
      // 0588: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058d: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 0590: bipush 1
      // 0591: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0594: ldc2_w -3842503198680850778
      // 0597: lload 1
      // 0598: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059d: checkcast a/AQ
      // 05a0: putfield a/h3.F La/AQ;
      // 05a3: aload 0
      // 05a4: new a/AQ
      // 05a7: dup
      // 05a8: aload 0
      // 05a9: sipush 5797
      // 05ac: ldc2_w 4776848488890395925
      // 05af: lload 1
      // 05b0: lxor
      // 05b1: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b6: newarray 10
      // 05b8: dup
      // 05b9: bipush 0
      // 05ba: sipush 5845
      // 05bd: ldc2_w 6531246407263350083
      // 05c0: lload 1
      // 05c1: lxor
      // 05c2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c7: iastore
      // 05c8: dup
      // 05c9: bipush 1
      // 05ca: sipush 19613
      // 05cd: ldc2_w 5654174225805096732
      // 05d0: lload 1
      // 05d1: lxor
      // 05d2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d7: iastore
      // 05d8: dup
      // 05d9: bipush 2
      // 05da: sipush 4729
      // 05dd: ldc2_w 8712702399557888498
      // 05e0: lload 1
      // 05e1: lxor
      // 05e2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e7: iastore
      // 05e8: dup
      // 05e9: bipush 3
      // 05ea: sipush 31535
      // 05ed: ldc2_w 3336317237329002656
      // 05f0: lload 1
      // 05f1: lxor
      // 05f2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f7: iastore
      // 05f8: dup
      // 05f9: bipush 4
      // 05fa: sipush 8065
      // 05fd: ldc2_w 8085332544091120660
      // 0600: lload 1
      // 0601: lxor
      // 0602: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0607: iastore
      // 0608: dup
      // 0609: bipush 5
      // 060a: sipush 5845
      // 060d: ldc2_w 6531246407263350083
      // 0610: lload 1
      // 0611: lxor
      // 0612: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0617: iastore
      // 0618: dup
      // 0619: sipush 16676
      // 061c: ldc2_w 8043800962780379803
      // 061f: lload 1
      // 0620: lxor
      // 0621: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0626: sipush 20975
      // 0629: ldc2_w 4396810654711163490
      // 062c: lload 1
      // 062d: lxor
      // 062e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0633: iastore
      // 0634: dup
      // 0635: sipush 7204
      // 0638: ldc2_w 7206881890309400496
      // 063b: lload 1
      // 063c: lxor
      // 063d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0642: sipush 18431
      // 0645: ldc2_w 7318278337693564013
      // 0648: lload 1
      // 0649: lxor
      // 064a: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064f: iastore
      // 0650: ldc2_w -3844937706991097798
      // 0653: lload 1
      // 0654: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0659: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 065c: bipush 0
      // 065d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0660: ldc2_w -3842503198680850778
      // 0663: lload 1
      // 0664: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0669: checkcast a/AQ
      // 066c: putfield a/h3.L La/AQ;
      // 066f: aload 0
      // 0670: new a/AQ
      // 0673: dup
      // 0674: aload 0
      // 0675: sipush 30320
      // 0678: ldc2_w 3032160385353911751
      // 067b: lload 1
      // 067c: lxor
      // 067d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0682: newarray 10
      // 0684: dup
      // 0685: bipush 0
      // 0686: sipush 11384
      // 0689: ldc2_w 216162293583632374
      // 068c: lload 1
      // 068d: lxor
      // 068e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0693: iastore
      // 0694: dup
      // 0695: bipush 1
      // 0696: sipush 5544
      // 0699: ldc2_w 2282612836743015958
      // 069c: lload 1
      // 069d: lxor
      // 069e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a3: iastore
      // 06a4: dup
      // 06a5: bipush 2
      // 06a6: sipush 11438
      // 06a9: ldc2_w 10742209747998514
      // 06ac: lload 1
      // 06ad: lxor
      // 06ae: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b3: iastore
      // 06b4: dup
      // 06b5: bipush 3
      // 06b6: sipush 15933
      // 06b9: ldc2_w 1063984180283164090
      // 06bc: lload 1
      // 06bd: lxor
      // 06be: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c3: iastore
      // 06c4: dup
      // 06c5: bipush 4
      // 06c6: sipush 2789
      // 06c9: ldc2_w 4345072771244355935
      // 06cc: lload 1
      // 06cd: lxor
      // 06ce: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d3: iastore
      // 06d4: dup
      // 06d5: bipush 5
      // 06d6: sipush 31804
      // 06d9: ldc2_w 8211332425867495303
      // 06dc: lload 1
      // 06dd: lxor
      // 06de: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e3: iastore
      // 06e4: dup
      // 06e5: sipush 16676
      // 06e8: ldc2_w 8043800962780379803
      // 06eb: lload 1
      // 06ec: lxor
      // 06ed: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f2: sipush 8065
      // 06f5: ldc2_w 8085332544091120660
      // 06f8: lload 1
      // 06f9: lxor
      // 06fa: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06ff: iastore
      // 0700: dup
      // 0701: sipush 7204
      // 0704: ldc2_w 7206881890309400496
      // 0707: lload 1
      // 0708: lxor
      // 0709: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070e: sipush 5500
      // 0711: ldc2_w 1443968901628653257
      // 0714: lload 1
      // 0715: lxor
      // 0716: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071b: iastore
      // 071c: dup
      // 071d: sipush 5797
      // 0720: ldc2_w 4776848488890395925
      // 0723: lload 1
      // 0724: lxor
      // 0725: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072a: sipush 10992
      // 072d: ldc2_w 456350153409843560
      // 0730: lload 1
      // 0731: lxor
      // 0732: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0737: iastore
      // 0738: dup
      // 0739: sipush 10467
      // 073c: ldc2_w 6650934688399020901
      // 073f: lload 1
      // 0740: lxor
      // 0741: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0746: sipush 20975
      // 0749: ldc2_w 4396810654711163490
      // 074c: lload 1
      // 074d: lxor
      // 074e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0753: iastore
      // 0754: dup
      // 0755: sipush 32534
      // 0758: ldc2_w 1737064895797068943
      // 075b: lload 1
      // 075c: lxor
      // 075d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0762: sipush 31804
      // 0765: ldc2_w 8211332425867495303
      // 0768: lload 1
      // 0769: lxor
      // 076a: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076f: iastore
      // 0770: dup
      // 0771: sipush 21983
      // 0774: ldc2_w 5854296378152726121
      // 0777: lload 1
      // 0778: lxor
      // 0779: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077e: sipush 2789
      // 0781: ldc2_w 4345072771244355935
      // 0784: lload 1
      // 0785: lxor
      // 0786: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078b: iastore
      // 078c: dup
      // 078d: sipush 10202
      // 0790: ldc2_w 4441300372121377861
      // 0793: lload 1
      // 0794: lxor
      // 0795: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079a: sipush 8065
      // 079d: ldc2_w 8085332544091120660
      // 07a0: lload 1
      // 07a1: lxor
      // 07a2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a7: iastore
      // 07a8: dup
      // 07a9: sipush 16060
      // 07ac: ldc2_w 5405985332516406571
      // 07af: lload 1
      // 07b0: lxor
      // 07b1: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b6: sipush 26804
      // 07b9: ldc2_w 5001444459484910349
      // 07bc: lload 1
      // 07bd: lxor
      // 07be: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c3: iastore
      // 07c4: dup
      // 07c5: sipush 22661
      // 07c8: ldc2_w 7452793271073710854
      // 07cb: lload 1
      // 07cc: lxor
      // 07cd: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d2: sipush 31804
      // 07d5: ldc2_w 8211332425867495303
      // 07d8: lload 1
      // 07d9: lxor
      // 07da: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07df: iastore
      // 07e0: dup
      // 07e1: sipush 1099
      // 07e4: ldc2_w 7423575384703336425
      // 07e7: lload 1
      // 07e8: lxor
      // 07e9: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07ee: sipush 20975
      // 07f1: ldc2_w 4396810654711163490
      // 07f4: lload 1
      // 07f5: lxor
      // 07f6: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07fb: iastore
      // 07fc: dup
      // 07fd: sipush 10902
      // 0800: ldc2_w 564794569200750882
      // 0803: lload 1
      // 0804: lxor
      // 0805: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080a: sipush 19456
      // 080d: ldc2_w 7342136068377130907
      // 0810: lload 1
      // 0811: lxor
      // 0812: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0817: iastore
      // 0818: dup
      // 0819: sipush 30581
      // 081c: ldc2_w 916162293396540671
      // 081f: lload 1
      // 0820: lxor
      // 0821: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0826: sipush 20975
      // 0829: ldc2_w 4396810654711163490
      // 082c: lload 1
      // 082d: lxor
      // 082e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0833: iastore
      // 0834: dup
      // 0835: sipush 22304
      // 0838: ldc2_w 5917901524725476541
      // 083b: lload 1
      // 083c: lxor
      // 083d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0842: sipush 11438
      // 0845: ldc2_w 10742209747998514
      // 0848: lload 1
      // 0849: lxor
      // 084a: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084f: iastore
      // 0850: dup
      // 0851: sipush 865
      // 0854: ldc2_w 8116852914881558753
      // 0857: lload 1
      // 0858: lxor
      // 0859: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085e: sipush 13664
      // 0861: ldc2_w 5373529056219746035
      // 0864: lload 1
      // 0865: lxor
      // 0866: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086b: iastore
      // 086c: ldc2_w -3844937706991097798
      // 086f: lload 1
      // 0870: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0875: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 0878: bipush 1
      // 0879: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 087c: ldc2_w -3842503198680850778
      // 087f: lload 1
      // 0880: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0885: checkcast a/AQ
      // 0888: putfield a/h3.h La/AQ;
      // 088b: aload 0
      // 088c: new a/AQ
      // 088f: dup
      // 0890: aload 0
      // 0891: sipush 30581
      // 0894: ldc2_w 916162293396540671
      // 0897: lload 1
      // 0898: lxor
      // 0899: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089e: newarray 10
      // 08a0: dup
      // 08a1: bipush 0
      // 08a2: sipush 11384
      // 08a5: ldc2_w 216162293583632374
      // 08a8: lload 1
      // 08a9: lxor
      // 08aa: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08af: iastore
      // 08b0: dup
      // 08b1: bipush 1
      // 08b2: sipush 5544
      // 08b5: ldc2_w 2282612836743015958
      // 08b8: lload 1
      // 08b9: lxor
      // 08ba: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08bf: iastore
      // 08c0: dup
      // 08c1: bipush 2
      // 08c2: sipush 11438
      // 08c5: ldc2_w 10742209747998514
      // 08c8: lload 1
      // 08c9: lxor
      // 08ca: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08cf: iastore
      // 08d0: dup
      // 08d1: bipush 3
      // 08d2: sipush 15933
      // 08d5: ldc2_w 1063984180283164090
      // 08d8: lload 1
      // 08d9: lxor
      // 08da: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08df: iastore
      // 08e0: dup
      // 08e1: bipush 4
      // 08e2: sipush 2789
      // 08e5: ldc2_w 4345072771244355935
      // 08e8: lload 1
      // 08e9: lxor
      // 08ea: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ef: iastore
      // 08f0: dup
      // 08f1: bipush 5
      // 08f2: sipush 31804
      // 08f5: ldc2_w 8211332425867495303
      // 08f8: lload 1
      // 08f9: lxor
      // 08fa: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ff: iastore
      // 0900: dup
      // 0901: sipush 16676
      // 0904: ldc2_w 8043800962780379803
      // 0907: lload 1
      // 0908: lxor
      // 0909: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090e: sipush 8065
      // 0911: ldc2_w 8085332544091120660
      // 0914: lload 1
      // 0915: lxor
      // 0916: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091b: iastore
      // 091c: dup
      // 091d: sipush 7204
      // 0920: ldc2_w 7206881890309400496
      // 0923: lload 1
      // 0924: lxor
      // 0925: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092a: sipush 22491
      // 092d: ldc2_w 1535980457375706218
      // 0930: lload 1
      // 0931: lxor
      // 0932: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0937: iastore
      // 0938: dup
      // 0939: sipush 5797
      // 093c: ldc2_w 4776848488890395925
      // 093f: lload 1
      // 0940: lxor
      // 0941: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0946: sipush 11438
      // 0949: ldc2_w 10742209747998514
      // 094c: lload 1
      // 094d: lxor
      // 094e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0953: iastore
      // 0954: dup
      // 0955: sipush 10467
      // 0958: ldc2_w 6650934688399020901
      // 095b: lload 1
      // 095c: lxor
      // 095d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0962: sipush 8065
      // 0965: ldc2_w 8085332544091120660
      // 0968: lload 1
      // 0969: lxor
      // 096a: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096f: iastore
      // 0970: dup
      // 0971: sipush 32534
      // 0974: ldc2_w 1737064895797068943
      // 0977: lload 1
      // 0978: lxor
      // 0979: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097e: sipush 4157
      // 0981: ldc2_w 5085028423839443896
      // 0984: lload 1
      // 0985: lxor
      // 0986: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098b: iastore
      // 098c: dup
      // 098d: sipush 21983
      // 0990: ldc2_w 5854296378152726121
      // 0993: lload 1
      // 0994: lxor
      // 0995: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099a: sipush 15933
      // 099d: ldc2_w 1063984180283164090
      // 09a0: lload 1
      // 09a1: lxor
      // 09a2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a7: iastore
      // 09a8: dup
      // 09a9: sipush 10202
      // 09ac: ldc2_w 4441300372121377861
      // 09af: lload 1
      // 09b0: lxor
      // 09b1: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b6: sipush 6896
      // 09b9: ldc2_w 6980981146940170592
      // 09bc: lload 1
      // 09bd: lxor
      // 09be: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c3: iastore
      // 09c4: dup
      // 09c5: sipush 16060
      // 09c8: ldc2_w 5405985332516406571
      // 09cb: lload 1
      // 09cc: lxor
      // 09cd: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d2: sipush 2789
      // 09d5: ldc2_w 4345072771244355935
      // 09d8: lload 1
      // 09d9: lxor
      // 09da: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09df: iastore
      // 09e0: dup
      // 09e1: sipush 22661
      // 09e4: ldc2_w 7452793271073710854
      // 09e7: lload 1
      // 09e8: lxor
      // 09e9: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09ee: sipush 2789
      // 09f1: ldc2_w 4345072771244355935
      // 09f4: lload 1
      // 09f5: lxor
      // 09f6: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09fb: iastore
      // 09fc: dup
      // 09fd: sipush 1099
      // 0a00: ldc2_w 7423575384703336425
      // 0a03: lload 1
      // 0a04: lxor
      // 0a05: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0a: sipush 11438
      // 0a0d: ldc2_w 10742209747998514
      // 0a10: lload 1
      // 0a11: lxor
      // 0a12: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a17: iastore
      // 0a18: dup
      // 0a19: sipush 10902
      // 0a1c: ldc2_w 564794569200750882
      // 0a1f: lload 1
      // 0a20: lxor
      // 0a21: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a26: sipush 18053
      // 0a29: ldc2_w 3810611077903269127
      // 0a2c: lload 1
      // 0a2d: lxor
      // 0a2e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a33: iastore
      // 0a34: ldc2_w -3844937706991097798
      // 0a37: lload 1
      // 0a38: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3d: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 0a40: bipush 1
      // 0a41: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a44: ldc2_w -3842503198680850778
      // 0a47: lload 1
      // 0a48: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4d: checkcast a/AQ
      // 0a50: putfield a/h3.o La/AQ;
      // 0a53: aload 0
      // 0a54: new a/Aw
      // 0a57: dup
      // 0a58: aload 0
      // 0a59: invokespecial a/Aw.<init> (La/xr;)V
      // 0a5c: putfield a/h3.X La/Aw;
      // 0a5f: aload 0
      // 0a60: new a/bv
      // 0a63: dup
      // 0a64: aload 0
      // 0a65: sipush 16676
      // 0a68: ldc2_w 8043800962780379803
      // 0a6b: lload 1
      // 0a6c: lxor
      // 0a6d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a72: newarray 10
      // 0a74: dup
      // 0a75: bipush 0
      // 0a76: sipush 10099
      // 0a79: ldc2_w 7125809990135143616
      // 0a7c: lload 1
      // 0a7d: lxor
      // 0a7e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a83: iastore
      // 0a84: dup
      // 0a85: bipush 1
      // 0a86: sipush 5544
      // 0a89: ldc2_w 2282612836743015958
      // 0a8c: lload 1
      // 0a8d: lxor
      // 0a8e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a93: iastore
      // 0a94: dup
      // 0a95: bipush 2
      // 0a96: sipush 6896
      // 0a99: ldc2_w 6980981146940170592
      // 0a9c: lload 1
      // 0a9d: lxor
      // 0a9e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa3: iastore
      // 0aa4: dup
      // 0aa5: bipush 3
      // 0aa6: sipush 13664
      // 0aa9: ldc2_w 5373529056219746035
      // 0aac: lload 1
      // 0aad: lxor
      // 0aae: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab3: iastore
      // 0ab4: dup
      // 0ab5: bipush 4
      // 0ab6: sipush 2789
      // 0ab9: ldc2_w 4345072771244355935
      // 0abc: lload 1
      // 0abd: lxor
      // 0abe: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac3: iastore
      // 0ac4: dup
      // 0ac5: bipush 5
      // 0ac6: sipush 4729
      // 0ac9: ldc2_w 8712702399557888498
      // 0acc: lload 1
      // 0acd: lxor
      // 0ace: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad3: iastore
      // 0ad4: ldc2_w -3844937706991097798
      // 0ad7: lload 1
      // 0ad8: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0add: invokespecial a/bv.<init> (La/xr;La/N9;)V
      // 0ae0: ldc2_w -3844359723004822843
      // 0ae3: lload 1
      // 0ae4: invokedynamic Ï (JJ)La/ED; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae9: ldc2_w -3844421691829091822
      // 0aec: lload 1
      // 0aed: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bv; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af2: putfield a/h3.O La/bv;
      // 0af5: aload 0
      // 0af6: new a/bu
      // 0af9: dup
      // 0afa: aload 0
      // 0afb: sipush 22661
      // 0afe: ldc2_w 7452793271073710854
      // 0b01: lload 1
      // 0b02: lxor
      // 0b03: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b08: newarray 10
      // 0b0a: dup
      // 0b0b: bipush 0
      // 0b0c: sipush 10099
      // 0b0f: ldc2_w 7125809990135143616
      // 0b12: lload 1
      // 0b13: lxor
      // 0b14: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b19: iastore
      // 0b1a: dup
      // 0b1b: bipush 1
      // 0b1c: sipush 5544
      // 0b1f: ldc2_w 2282612836743015958
      // 0b22: lload 1
      // 0b23: lxor
      // 0b24: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b29: iastore
      // 0b2a: dup
      // 0b2b: bipush 2
      // 0b2c: sipush 6896
      // 0b2f: ldc2_w 6980981146940170592
      // 0b32: lload 1
      // 0b33: lxor
      // 0b34: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b39: iastore
      // 0b3a: dup
      // 0b3b: bipush 3
      // 0b3c: sipush 13664
      // 0b3f: ldc2_w 5373529056219746035
      // 0b42: lload 1
      // 0b43: lxor
      // 0b44: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b49: iastore
      // 0b4a: dup
      // 0b4b: bipush 4
      // 0b4c: sipush 2789
      // 0b4f: ldc2_w 4345072771244355935
      // 0b52: lload 1
      // 0b53: lxor
      // 0b54: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b59: iastore
      // 0b5a: dup
      // 0b5b: bipush 5
      // 0b5c: sipush 4729
      // 0b5f: ldc2_w 8712702399557888498
      // 0b62: lload 1
      // 0b63: lxor
      // 0b64: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b69: iastore
      // 0b6a: dup
      // 0b6b: sipush 16676
      // 0b6e: ldc2_w 8043800962780379803
      // 0b71: lload 1
      // 0b72: lxor
      // 0b73: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b78: sipush 8065
      // 0b7b: ldc2_w 8085332544091120660
      // 0b7e: lload 1
      // 0b7f: lxor
      // 0b80: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b85: iastore
      // 0b86: dup
      // 0b87: sipush 7204
      // 0b8a: ldc2_w 7206881890309400496
      // 0b8d: lload 1
      // 0b8e: lxor
      // 0b8f: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b94: sipush 26820
      // 0b97: ldc2_w 1000201074436707190
      // 0b9a: lload 1
      // 0b9b: lxor
      // 0b9c: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba1: iastore
      // 0ba2: dup
      // 0ba3: sipush 5797
      // 0ba6: ldc2_w 4776848488890395925
      // 0ba9: lload 1
      // 0baa: lxor
      // 0bab: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb0: sipush 12590
      // 0bb3: ldc2_w 6371050962602674835
      // 0bb6: lload 1
      // 0bb7: lxor
      // 0bb8: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bbd: iastore
      // 0bbe: dup
      // 0bbf: sipush 10467
      // 0bc2: ldc2_w 6650934688399020901
      // 0bc5: lload 1
      // 0bc6: lxor
      // 0bc7: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bcc: sipush 4729
      // 0bcf: ldc2_w 8712702399557888498
      // 0bd2: lload 1
      // 0bd3: lxor
      // 0bd4: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd9: iastore
      // 0bda: dup
      // 0bdb: sipush 32534
      // 0bde: ldc2_w 1737064895797068943
      // 0be1: lload 1
      // 0be2: lxor
      // 0be3: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be8: sipush 20975
      // 0beb: ldc2_w 4396810654711163490
      // 0bee: lload 1
      // 0bef: lxor
      // 0bf0: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf5: iastore
      // 0bf6: dup
      // 0bf7: sipush 21983
      // 0bfa: ldc2_w 5854296378152726121
      // 0bfd: lload 1
      // 0bfe: lxor
      // 0bff: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c04: sipush 31535
      // 0c07: ldc2_w 3336317237329002656
      // 0c0a: lload 1
      // 0c0b: lxor
      // 0c0c: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c11: iastore
      // 0c12: dup
      // 0c13: sipush 10202
      // 0c16: ldc2_w 4441300372121377861
      // 0c19: lload 1
      // 0c1a: lxor
      // 0c1b: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c20: sipush 11438
      // 0c23: ldc2_w 10742209747998514
      // 0c26: lload 1
      // 0c27: lxor
      // 0c28: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2d: iastore
      // 0c2e: dup
      // 0c2f: sipush 16060
      // 0c32: ldc2_w 5405985332516406571
      // 0c35: lload 1
      // 0c36: lxor
      // 0c37: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3c: sipush 18053
      // 0c3f: ldc2_w 3810611077903269127
      // 0c42: lload 1
      // 0c43: lxor
      // 0c44: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c49: iastore
      // 0c4a: ldc2_w -3844937706991097798
      // 0c4d: lload 1
      // 0c4e: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c53: invokespecial a/bu.<init> (La/xr;La/N9;)V
      // 0c56: putfield a/h3.q La/bu;
      // 0c59: aload 0
      // 0c5a: new a/rR
      // 0c5d: dup
      // 0c5e: aload 0
      // 0c5f: getfield a/h3.q La/bu;
      // 0c62: sipush 22661
      // 0c65: ldc2_w 7452793271073710854
      // 0c68: lload 1
      // 0c69: lxor
      // 0c6a: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6f: newarray 10
      // 0c71: dup
      // 0c72: bipush 0
      // 0c73: sipush 22491
      // 0c76: ldc2_w 1535980457375706218
      // 0c79: lload 1
      // 0c7a: lxor
      // 0c7b: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c80: iastore
      // 0c81: dup
      // 0c82: bipush 1
      // 0c83: sipush 13664
      // 0c86: ldc2_w 5373529056219746035
      // 0c89: lload 1
      // 0c8a: lxor
      // 0c8b: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c90: iastore
      // 0c91: dup
      // 0c92: bipush 2
      // 0c93: sipush 11438
      // 0c96: ldc2_w 10742209747998514
      // 0c99: lload 1
      // 0c9a: lxor
      // 0c9b: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca0: iastore
      // 0ca1: dup
      // 0ca2: bipush 3
      // 0ca3: sipush 31535
      // 0ca6: ldc2_w 3336317237329002656
      // 0ca9: lload 1
      // 0caa: lxor
      // 0cab: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb0: iastore
      // 0cb1: dup
      // 0cb2: bipush 4
      // 0cb3: sipush 6896
      // 0cb6: ldc2_w 6980981146940170592
      // 0cb9: lload 1
      // 0cba: lxor
      // 0cbb: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc0: iastore
      // 0cc1: dup
      // 0cc2: bipush 5
      // 0cc3: sipush 2789
      // 0cc6: ldc2_w 4345072771244355935
      // 0cc9: lload 1
      // 0cca: lxor
      // 0ccb: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd0: iastore
      // 0cd1: dup
      // 0cd2: sipush 16676
      // 0cd5: ldc2_w 8043800962780379803
      // 0cd8: lload 1
      // 0cd9: lxor
      // 0cda: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cdf: sipush 8065
      // 0ce2: ldc2_w 8085332544091120660
      // 0ce5: lload 1
      // 0ce6: lxor
      // 0ce7: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cec: iastore
      // 0ced: dup
      // 0cee: sipush 7204
      // 0cf1: ldc2_w 7206881890309400496
      // 0cf4: lload 1
      // 0cf5: lxor
      // 0cf6: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cfb: sipush 32709
      // 0cfe: ldc2_w 725323332629464166
      // 0d01: lload 1
      // 0d02: lxor
      // 0d03: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d08: iastore
      // 0d09: dup
      // 0d0a: sipush 5797
      // 0d0d: ldc2_w 4776848488890395925
      // 0d10: lload 1
      // 0d11: lxor
      // 0d12: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d17: sipush 6896
      // 0d1a: ldc2_w 6980981146940170592
      // 0d1d: lload 1
      // 0d1e: lxor
      // 0d1f: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d24: iastore
      // 0d25: dup
      // 0d26: sipush 10467
      // 0d29: ldc2_w 6650934688399020901
      // 0d2c: lload 1
      // 0d2d: lxor
      // 0d2e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d33: sipush 20975
      // 0d36: ldc2_w 4396810654711163490
      // 0d39: lload 1
      // 0d3a: lxor
      // 0d3b: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d40: iastore
      // 0d41: dup
      // 0d42: sipush 32534
      // 0d45: ldc2_w 1737064895797068943
      // 0d48: lload 1
      // 0d49: lxor
      // 0d4a: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4f: sipush 2789
      // 0d52: ldc2_w 4345072771244355935
      // 0d55: lload 1
      // 0d56: lxor
      // 0d57: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5c: iastore
      // 0d5d: dup
      // 0d5e: sipush 21983
      // 0d61: ldc2_w 5854296378152726121
      // 0d64: lload 1
      // 0d65: lxor
      // 0d66: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6b: sipush 11438
      // 0d6e: ldc2_w 10742209747998514
      // 0d71: lload 1
      // 0d72: lxor
      // 0d73: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d78: iastore
      // 0d79: dup
      // 0d7a: sipush 10202
      // 0d7d: ldc2_w 4441300372121377861
      // 0d80: lload 1
      // 0d81: lxor
      // 0d82: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d87: sipush 19456
      // 0d8a: ldc2_w 7342136068377130907
      // 0d8d: lload 1
      // 0d8e: lxor
      // 0d8f: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d94: iastore
      // 0d95: dup
      // 0d96: sipush 16060
      // 0d99: ldc2_w 5405985332516406571
      // 0d9c: lload 1
      // 0d9d: lxor
      // 0d9e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da3: sipush 18053
      // 0da6: ldc2_w 3810611077903269127
      // 0da9: lload 1
      // 0daa: lxor
      // 0dab: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db0: iastore
      // 0db1: ldc2_w -3844937706991097798
      // 0db4: lload 1
      // 0db5: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dba: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 0dbd: putfield a/h3.a La/rR;
      // 0dc0: aload 0
      // 0dc1: new a/rR
      // 0dc4: dup
      // 0dc5: aload 0
      // 0dc6: getfield a/h3.q La/bu;
      // 0dc9: sipush 10202
      // 0dcc: ldc2_w 4441300372121377861
      // 0dcf: lload 1
      // 0dd0: lxor
      // 0dd1: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd6: newarray 10
      // 0dd8: dup
      // 0dd9: bipush 0
      // 0dda: sipush 22491
      // 0ddd: ldc2_w 1535980457375706218
      // 0de0: lload 1
      // 0de1: lxor
      // 0de2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de7: iastore
      // 0de8: dup
      // 0de9: bipush 1
      // 0dea: sipush 13664
      // 0ded: ldc2_w 5373529056219746035
      // 0df0: lload 1
      // 0df1: lxor
      // 0df2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df7: iastore
      // 0df8: dup
      // 0df9: bipush 2
      // 0dfa: sipush 11438
      // 0dfd: ldc2_w 10742209747998514
      // 0e00: lload 1
      // 0e01: lxor
      // 0e02: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e07: iastore
      // 0e08: dup
      // 0e09: bipush 3
      // 0e0a: sipush 31535
      // 0e0d: ldc2_w 3336317237329002656
      // 0e10: lload 1
      // 0e11: lxor
      // 0e12: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e17: iastore
      // 0e18: dup
      // 0e19: bipush 4
      // 0e1a: sipush 6896
      // 0e1d: ldc2_w 6980981146940170592
      // 0e20: lload 1
      // 0e21: lxor
      // 0e22: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e27: iastore
      // 0e28: dup
      // 0e29: bipush 5
      // 0e2a: sipush 2789
      // 0e2d: ldc2_w 4345072771244355935
      // 0e30: lload 1
      // 0e31: lxor
      // 0e32: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e37: iastore
      // 0e38: dup
      // 0e39: sipush 16676
      // 0e3c: ldc2_w 8043800962780379803
      // 0e3f: lload 1
      // 0e40: lxor
      // 0e41: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e46: sipush 8065
      // 0e49: ldc2_w 8085332544091120660
      // 0e4c: lload 1
      // 0e4d: lxor
      // 0e4e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e53: iastore
      // 0e54: dup
      // 0e55: sipush 7204
      // 0e58: ldc2_w 7206881890309400496
      // 0e5b: lload 1
      // 0e5c: lxor
      // 0e5d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e62: sipush 575
      // 0e65: ldc2_w 3381344422473464238
      // 0e68: lload 1
      // 0e69: lxor
      // 0e6a: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6f: iastore
      // 0e70: dup
      // 0e71: sipush 5797
      // 0e74: ldc2_w 4776848488890395925
      // 0e77: lload 1
      // 0e78: lxor
      // 0e79: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7e: sipush 5544
      // 0e81: ldc2_w 2282612836743015958
      // 0e84: lload 1
      // 0e85: lxor
      // 0e86: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8b: iastore
      // 0e8c: dup
      // 0e8d: sipush 10467
      // 0e90: ldc2_w 6650934688399020901
      // 0e93: lload 1
      // 0e94: lxor
      // 0e95: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9a: sipush 16102
      // 0e9d: ldc2_w 6116027052831753562
      // 0ea0: lload 1
      // 0ea1: lxor
      // 0ea2: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea7: iastore
      // 0ea8: dup
      // 0ea9: sipush 32534
      // 0eac: ldc2_w 1737064895797068943
      // 0eaf: lload 1
      // 0eb0: lxor
      // 0eb1: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb6: sipush 2789
      // 0eb9: ldc2_w 4345072771244355935
      // 0ebc: lload 1
      // 0ebd: lxor
      // 0ebe: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec3: iastore
      // 0ec4: dup
      // 0ec5: sipush 21983
      // 0ec8: ldc2_w 5854296378152726121
      // 0ecb: lload 1
      // 0ecc: lxor
      // 0ecd: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed2: sipush 19456
      // 0ed5: ldc2_w 7342136068377130907
      // 0ed8: lload 1
      // 0ed9: lxor
      // 0eda: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0edf: iastore
      // 0ee0: ldc2_w -3844937706991097798
      // 0ee3: lload 1
      // 0ee4: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee9: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 0eec: putfield a/h3.s La/rR;
      // 0eef: aload 0
      // 0ef0: new a/rR
      // 0ef3: dup
      // 0ef4: aload 0
      // 0ef5: getfield a/h3.q La/bu;
      // 0ef8: sipush 10202
      // 0efb: ldc2_w 4441300372121377861
      // 0efe: lload 1
      // 0eff: lxor
      // 0f00: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f05: newarray 10
      // 0f07: dup
      // 0f08: bipush 0
      // 0f09: sipush 22491
      // 0f0c: ldc2_w 1535980457375706218
      // 0f0f: lload 1
      // 0f10: lxor
      // 0f11: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f16: iastore
      // 0f17: dup
      // 0f18: bipush 1
      // 0f19: sipush 13664
      // 0f1c: ldc2_w 5373529056219746035
      // 0f1f: lload 1
      // 0f20: lxor
      // 0f21: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f26: iastore
      // 0f27: dup
      // 0f28: bipush 2
      // 0f29: sipush 11438
      // 0f2c: ldc2_w 10742209747998514
      // 0f2f: lload 1
      // 0f30: lxor
      // 0f31: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f36: iastore
      // 0f37: dup
      // 0f38: bipush 3
      // 0f39: sipush 31535
      // 0f3c: ldc2_w 3336317237329002656
      // 0f3f: lload 1
      // 0f40: lxor
      // 0f41: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f46: iastore
      // 0f47: dup
      // 0f48: bipush 4
      // 0f49: sipush 6896
      // 0f4c: ldc2_w 6980981146940170592
      // 0f4f: lload 1
      // 0f50: lxor
      // 0f51: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f56: iastore
      // 0f57: dup
      // 0f58: bipush 5
      // 0f59: sipush 2789
      // 0f5c: ldc2_w 4345072771244355935
      // 0f5f: lload 1
      // 0f60: lxor
      // 0f61: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f66: iastore
      // 0f67: dup
      // 0f68: sipush 16676
      // 0f6b: ldc2_w 8043800962780379803
      // 0f6e: lload 1
      // 0f6f: lxor
      // 0f70: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f75: sipush 8065
      // 0f78: ldc2_w 8085332544091120660
      // 0f7b: lload 1
      // 0f7c: lxor
      // 0f7d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f82: iastore
      // 0f83: dup
      // 0f84: sipush 7204
      // 0f87: ldc2_w 7206881890309400496
      // 0f8a: lload 1
      // 0f8b: lxor
      // 0f8c: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f91: sipush 5500
      // 0f94: ldc2_w 1443968901628653257
      // 0f97: lload 1
      // 0f98: lxor
      // 0f99: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9e: iastore
      // 0f9f: dup
      // 0fa0: sipush 5797
      // 0fa3: ldc2_w 4776848488890395925
      // 0fa6: lload 1
      // 0fa7: lxor
      // 0fa8: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fad: sipush 5544
      // 0fb0: ldc2_w 2282612836743015958
      // 0fb3: lload 1
      // 0fb4: lxor
      // 0fb5: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fba: iastore
      // 0fbb: dup
      // 0fbc: sipush 10467
      // 0fbf: ldc2_w 6650934688399020901
      // 0fc2: lload 1
      // 0fc3: lxor
      // 0fc4: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc9: sipush 31804
      // 0fcc: ldc2_w 8211332425867495303
      // 0fcf: lload 1
      // 0fd0: lxor
      // 0fd1: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd6: iastore
      // 0fd7: dup
      // 0fd8: sipush 32534
      // 0fdb: ldc2_w 1737064895797068943
      // 0fde: lload 1
      // 0fdf: lxor
      // 0fe0: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe5: sipush 31804
      // 0fe8: ldc2_w 8211332425867495303
      // 0feb: lload 1
      // 0fec: lxor
      // 0fed: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff2: iastore
      // 0ff3: dup
      // 0ff4: sipush 21983
      // 0ff7: ldc2_w 5854296378152726121
      // 0ffa: lload 1
      // 0ffb: lxor
      // 0ffc: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1001: sipush 18053
      // 1004: ldc2_w 3810611077903269127
      // 1007: lload 1
      // 1008: lxor
      // 1009: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100e: iastore
      // 100f: ldc2_w -3844937706991097798
      // 1012: lload 1
      // 1013: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1018: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 101b: putfield a/h3.g La/rR;
      // 101e: ldc2_w -3844462449254279530
      // 1021: lload 1
      // 1022: invokedynamic Æ (JJ)Z bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1027: aload 0
      // 1028: new a/AV
      // 102b: dup
      // 102c: aload 0
      // 102d: invokespecial a/AV.<init> (La/xr;)V
      // 1030: putfield a/h3.b La/AV;
      // 1033: aload 0
      // 1034: new a/bt
      // 1037: dup
      // 1038: aload 0
      // 1039: invokespecial a/bt.<init> (La/xr;)V
      // 103c: putfield a/h3.w La/bt;
      // 103f: aload 0
      // 1040: new a/b2
      // 1043: dup
      // 1044: aload 0
      // 1045: invokespecial a/b2.<init> (La/xr;)V
      // 1048: putfield a/h3.u La/b2;
      // 104b: aload 0
      // 104c: new a/bN
      // 104f: dup
      // 1050: aload 0
      // 1051: bipush 5
      // 1052: newarray 10
      // 1054: dup
      // 1055: bipush 0
      // 1056: sipush 417
      // 1059: ldc2_w 3298876477707647489
      // 105c: lload 1
      // 105d: lxor
      // 105e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1063: iastore
      // 1064: dup
      // 1065: bipush 1
      // 1066: sipush 5544
      // 1069: ldc2_w 2282612836743015958
      // 106c: lload 1
      // 106d: lxor
      // 106e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1073: iastore
      // 1074: dup
      // 1075: bipush 2
      // 1076: sipush 11438
      // 1079: ldc2_w 10742209747998514
      // 107c: lload 1
      // 107d: lxor
      // 107e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1083: iastore
      // 1084: dup
      // 1085: bipush 3
      // 1086: sipush 13664
      // 1089: ldc2_w 5373529056219746035
      // 108c: lload 1
      // 108d: lxor
      // 108e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1093: iastore
      // 1094: dup
      // 1095: bipush 4
      // 1096: sipush 2789
      // 1099: ldc2_w 4345072771244355935
      // 109c: lload 1
      // 109d: lxor
      // 109e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a3: iastore
      // 10a4: ldc2_w -3844937706991097798
      // 10a7: lload 1
      // 10a8: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10ad: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 10b0: ldc2_w 6.0
      // 10b3: ldc2_w -3843285538276925039
      // 10b6: lload 1
      // 10b7: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10bc: dconst_1
      // 10bd: ldc2_w -3845445963728869503
      // 10c0: lload 1
      // 10c1: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c6: ldc2_w 50.0
      // 10c9: ldc2_w -3845944859644021937
      // 10cc: lload 1
      // 10cd: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d2: ldc2_w 0.1
      // 10d5: ldc2_w -3845916873072473584
      // 10d8: lload 1
      // 10d9: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10de: sipush 25810
      // 10e1: ldc2_w 5352687839782139791
      // 10e4: lload 1
      // 10e5: lxor
      // 10e6: invokedynamic g (IJ)Ljava/lang/String; bsm=a/h3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10eb: ldc2_w -3841622106814451412
      // 10ee: lload 1
      // 10ef: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f4: putfield a/h3.l La/bN;
      // 10f7: aload 0
      // 10f8: new a/A5
      // 10fb: dup
      // 10fc: aload 0
      // 10fd: sipush 10467
      // 1100: ldc2_w 6650934688399020901
      // 1103: lload 1
      // 1104: lxor
      // 1105: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110a: newarray 10
      // 110c: dup
      // 110d: bipush 0
      // 110e: sipush 19823
      // 1111: ldc2_w 2046631110242055886
      // 1114: lload 1
      // 1115: lxor
      // 1116: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111b: iastore
      // 111c: dup
      // 111d: bipush 1
      // 111e: sipush 20975
      // 1121: ldc2_w 4396810654711163490
      // 1124: lload 1
      // 1125: lxor
      // 1126: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112b: iastore
      // 112c: dup
      // 112d: bipush 2
      // 112e: sipush 18431
      // 1131: ldc2_w 7318278337693564013
      // 1134: lload 1
      // 1135: lxor
      // 1136: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113b: iastore
      // 113c: dup
      // 113d: bipush 3
      // 113e: sipush 20975
      // 1141: ldc2_w 4396810654711163490
      // 1144: lload 1
      // 1145: lxor
      // 1146: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114b: iastore
      // 114c: dup
      // 114d: bipush 4
      // 114e: sipush 4729
      // 1151: ldc2_w 8712702399557888498
      // 1154: lload 1
      // 1155: lxor
      // 1156: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115b: iastore
      // 115c: dup
      // 115d: bipush 5
      // 115e: sipush 8065
      // 1161: ldc2_w 8085332544091120660
      // 1164: lload 1
      // 1165: lxor
      // 1166: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116b: iastore
      // 116c: dup
      // 116d: sipush 16676
      // 1170: ldc2_w 8043800962780379803
      // 1173: lload 1
      // 1174: lxor
      // 1175: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117a: sipush 32709
      // 117d: ldc2_w 725323332629464166
      // 1180: lload 1
      // 1181: lxor
      // 1182: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1187: iastore
      // 1188: dup
      // 1189: sipush 7204
      // 118c: ldc2_w 7206881890309400496
      // 118f: lload 1
      // 1190: lxor
      // 1191: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1196: sipush 26820
      // 1199: ldc2_w 1000201074436707190
      // 119c: lload 1
      // 119d: lxor
      // 119e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a3: iastore
      // 11a4: dup
      // 11a5: sipush 5797
      // 11a8: ldc2_w 4776848488890395925
      // 11ab: lload 1
      // 11ac: lxor
      // 11ad: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b2: sipush 24235
      // 11b5: ldc2_w 179769175010387234
      // 11b8: lload 1
      // 11b9: lxor
      // 11ba: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11bf: iastore
      // 11c0: ldc2_w -3844937706991097798
      // 11c3: lload 1
      // 11c4: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c9: invokespecial a/A5.<init> (La/xr;La/N9;)V
      // 11cc: putfield a/h3.z La/A5;
      // 11cf: aload 0
      // 11d0: new a/bN
      // 11d3: dup
      // 11d4: aload 0
      // 11d5: sipush 32534
      // 11d8: ldc2_w 1737064895797068943
      // 11db: lload 1
      // 11dc: lxor
      // 11dd: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e2: newarray 10
      // 11e4: dup
      // 11e5: bipush 0
      // 11e6: sipush 2094
      // 11e9: ldc2_w 7944102804166308758
      // 11ec: lload 1
      // 11ed: lxor
      // 11ee: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f3: iastore
      // 11f4: dup
      // 11f5: bipush 1
      // 11f6: sipush 19613
      // 11f9: ldc2_w 5654174225805096732
      // 11fc: lload 1
      // 11fd: lxor
      // 11fe: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1203: iastore
      // 1204: dup
      // 1205: bipush 2
      // 1206: sipush 31804
      // 1209: ldc2_w 8211332425867495303
      // 120c: lload 1
      // 120d: lxor
      // 120e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1213: iastore
      // 1214: dup
      // 1215: bipush 3
      // 1216: sipush 4729
      // 1219: ldc2_w 8712702399557888498
      // 121c: lload 1
      // 121d: lxor
      // 121e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1223: iastore
      // 1224: dup
      // 1225: bipush 4
      // 1226: sipush 20975
      // 1229: ldc2_w 4396810654711163490
      // 122c: lload 1
      // 122d: lxor
      // 122e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1233: iastore
      // 1234: dup
      // 1235: bipush 5
      // 1236: sipush 12590
      // 1239: ldc2_w 6371050962602674835
      // 123c: lload 1
      // 123d: lxor
      // 123e: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1243: iastore
      // 1244: dup
      // 1245: sipush 16676
      // 1248: ldc2_w 8043800962780379803
      // 124b: lload 1
      // 124c: lxor
      // 124d: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1252: sipush 31535
      // 1255: ldc2_w 3336317237329002656
      // 1258: lload 1
      // 1259: lxor
      // 125a: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125f: iastore
      // 1260: dup
      // 1261: sipush 7204
      // 1264: ldc2_w 7206881890309400496
      // 1267: lload 1
      // 1268: lxor
      // 1269: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126e: sipush 20975
      // 1271: ldc2_w 4396810654711163490
      // 1274: lload 1
      // 1275: lxor
      // 1276: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127b: iastore
      // 127c: dup
      // 127d: sipush 5797
      // 1280: ldc2_w 4776848488890395925
      // 1283: lload 1
      // 1284: lxor
      // 1285: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128a: sipush 11438
      // 128d: ldc2_w 10742209747998514
      // 1290: lload 1
      // 1291: lxor
      // 1292: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1297: iastore
      // 1298: dup
      // 1299: sipush 10467
      // 129c: ldc2_w 6650934688399020901
      // 129f: lload 1
      // 12a0: lxor
      // 12a1: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a6: sipush 4729
      // 12a9: ldc2_w 8712702399557888498
      // 12ac: lload 1
      // 12ad: lxor
      // 12ae: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b3: iastore
      // 12b4: ldc2_w -3844937706991097798
      // 12b7: lload 1
      // 12b8: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12bd: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 12c0: ldc2_w 50.0
      // 12c3: ldc2_w -3843285538276925039
      // 12c6: lload 1
      // 12c7: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12cc: dconst_0
      // 12cd: ldc2_w -3845445963728869503
      // 12d0: lload 1
      // 12d1: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d6: ldc2_w 100.0
      // 12d9: ldc2_w -3845944859644021937
      // 12dc: lload 1
      // 12dd: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e2: dconst_1
      // 12e3: ldc2_w -3845916873072473584
      // 12e6: lload 1
      // 12e7: invokedynamic Ô (Ljava/lang/Object;DJJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12ec: sipush 133
      // 12ef: ldc2_w 3332499909523313625
      // 12f2: lload 1
      // 12f3: lxor
      // 12f4: invokedynamic g (IJ)Ljava/lang/String; bsm=a/h3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f9: ldc2_w -3841622106814451412
      // 12fc: lload 1
      // 12fd: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1302: putfield a/h3.E La/bN;
      // 1305: aload 0
      // 1306: new a/AQ
      // 1309: dup
      // 130a: aload 0
      // 130b: sipush 10467
      // 130e: ldc2_w 6650934688399020901
      // 1311: lload 1
      // 1312: lxor
      // 1313: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1318: newarray 10
      // 131a: dup
      // 131b: bipush 0
      // 131c: sipush 417
      // 131f: ldc2_w 3298876477707647489
      // 1322: lload 1
      // 1323: lxor
      // 1324: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1329: iastore
      // 132a: dup
      // 132b: bipush 1
      // 132c: sipush 5544
      // 132f: ldc2_w 2282612836743015958
      // 1332: lload 1
      // 1333: lxor
      // 1334: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1339: iastore
      // 133a: dup
      // 133b: bipush 2
      // 133c: sipush 11438
      // 133f: ldc2_w 10742209747998514
      // 1342: lload 1
      // 1343: lxor
      // 1344: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1349: iastore
      // 134a: dup
      // 134b: bipush 3
      // 134c: sipush 19456
      // 134f: ldc2_w 7342136068377130907
      // 1352: lload 1
      // 1353: lxor
      // 1354: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1359: iastore
      // 135a: dup
      // 135b: bipush 4
      // 135c: sipush 31535
      // 135f: ldc2_w 3336317237329002656
      // 1362: lload 1
      // 1363: lxor
      // 1364: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1369: iastore
      // 136a: dup
      // 136b: bipush 5
      // 136c: sipush 18431
      // 136f: ldc2_w 7318278337693564013
      // 1372: lload 1
      // 1373: lxor
      // 1374: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1379: iastore
      // 137a: dup
      // 137b: sipush 16676
      // 137e: ldc2_w 8043800962780379803
      // 1381: lload 1
      // 1382: lxor
      // 1383: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1388: sipush 20975
      // 138b: ldc2_w 4396810654711163490
      // 138e: lload 1
      // 138f: lxor
      // 1390: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1395: iastore
      // 1396: dup
      // 1397: sipush 7204
      // 139a: ldc2_w 7206881890309400496
      // 139d: lload 1
      // 139e: lxor
      // 139f: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a4: sipush 28371
      // 13a7: ldc2_w 7899439687866979671
      // 13aa: lload 1
      // 13ab: lxor
      // 13ac: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b1: iastore
      // 13b2: dup
      // 13b3: sipush 5797
      // 13b6: ldc2_w 4776848488890395925
      // 13b9: lload 1
      // 13ba: lxor
      // 13bb: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c0: sipush 2789
      // 13c3: ldc2_w 4345072771244355935
      // 13c6: lload 1
      // 13c7: lxor
      // 13c8: invokedynamic r (IJ)I bsm=a/h3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13cd: iastore
      // 13ce: ldc2_w -3844937706991097798
      // 13d1: lload 1
      // 13d2: invokedynamic Æ (Ljava/lang/Object;JJ)La/N9; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d7: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 13da: bipush 0
      // 13db: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 13de: ldc2_w -3842503198680850778
      // 13e1: lload 1
      // 13e2: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e7: checkcast a/AQ
      // 13ea: putfield a/h3.U La/AQ;
      // 13ed: aload 0
      // 13ee: new a/d3
      // 13f1: dup
      // 13f2: invokespecial a/d3.<init> ()V
      // 13f5: putfield a/h3.R La/d3;
      // 13f8: aload 0
      // 13f9: new a/Fc
      // 13fc: dup
      // 13fd: invokespecial a/Fc.<init> ()V
      // 1400: putfield a/h3.d La/Fc;
      // 1403: aload 0
      // 1404: new a/Sz
      // 1407: dup
      // 1408: aload 0
      // 1409: getstatic a/HK.G La/HK;
      // 140c: aload 0
      // 140d: getfield a/h3.D La/bJ;
      // 1410: bipush 0
      // 1411: ldc2_w -3844700499832418522
      // 1414: lload 1
      // 1415: invokedynamic Ô (Ljava/lang/Object;IJJ)F bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141a: f2d
      // 141b: aload 0
      // 141c: getfield a/h3.D La/bJ;
      // 141f: bipush 1
      // 1420: ldc2_w -3844700499832418522
      // 1423: lload 1
      // 1424: invokedynamic Ô (Ljava/lang/Object;IJJ)F bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1429: f2d
      // 142a: bipush 1
      // 142b: invokespecial a/Sz.<init> (Ljava/lang/Object;La/HK;DDZ)V
      // 142e: putfield a/h3.p La/Sz;
      // 1431: istore 5
      // 1433: aload 0
      // 1434: getfield a/h3.b La/AV;
      // 1437: ldc2_w -3845011129226111112
      // 143a: lload 1
      // 143b: invokedynamic Ô (Ljava/lang/Object;JJ)La/ri; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1440: ldc2_w -3843431791846263930
      // 1443: lload 1
      // 1444: invokedynamic Ô (Ljava/lang/Object;JJ)La/ri; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1449: pop
      // 144a: aload 0
      // 144b: getfield a/h3.b La/AV;
      // 144e: ldc2_w -3845113726628850733
      // 1451: lload 1
      // 1452: invokedynamic Ô (Ljava/lang/Object;JJ)La/bJ; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1457: ldc2_w 30.0
      // 145a: ldc2_w 50.0
      // 145d: ldc2_w -3842695750663075472
      // 1460: lload 1
      // 1461: invokedynamic Ô (Ljava/lang/Object;DDJJ)La/bJ; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1466: pop
      // 1467: aload 0
      // 1468: getfield a/h3.b La/AV;
      // 146b: ldc2_w -3845753255641936155
      // 146e: lload 1
      // 146f: invokedynamic Ô (Ljava/lang/Object;JJ)La/bJ; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1474: ldc2_w 30.0
      // 1477: ldc2_w 50.0
      // 147a: ldc2_w -3842695750663075472
      // 147d: lload 1
      // 147e: invokedynamic Ô (Ljava/lang/Object;DDJJ)La/bJ; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1483: pop
      // 1484: aload 0
      // 1485: getfield a/h3.b La/AV;
      // 1488: aload 0
      // 1489: getfield a/h3.L La/AQ;
      // 148c: dup
      // 148d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1490: pop
      // 1491: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 1496: ldc2_w -3843595623240654144
      // 1499: lload 1
      // 149a: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149f: pop
      // 14a0: aload 0
      // 14a1: getfield a/h3.w La/bt;
      // 14a4: aload 0
      // 14a5: getfield a/h3.L La/AQ;
      // 14a8: dup
      // 14a9: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 14ac: pop
      // 14ad: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 14b2: ldc2_w -3841712407606727789
      // 14b5: lload 1
      // 14b6: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14bb: pop
      // 14bc: aload 0
      // 14bd: getfield a/h3.u La/b2;
      // 14c0: aload 0
      // 14c1: getfield a/h3.L La/AQ;
      // 14c4: dup
      // 14c5: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 14c8: pop
      // 14c9: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 14ce: ldc2_w -3842580550291372995
      // 14d1: lload 1
      // 14d2: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d7: pop
      // 14d8: aload 0
      // 14d9: getfield a/h3.U La/AQ;
      // 14dc: aload 0
      // 14dd: getfield a/h3.L La/AQ;
      // 14e0: dup
      // 14e1: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 14e4: pop
      // 14e5: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 14ea: ldc2_w -3845658590154331733
      // 14ed: lload 1
      // 14ee: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f3: pop
      // 14f4: aload 0
      // 14f5: getfield a/h3.l La/bN;
      // 14f8: aload 0
      // 14f9: getfield a/h3.L La/AQ;
      // 14fc: dup
      // 14fd: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1500: pop
      // 1501: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 1506: ldc2_w -3838548903228980775
      // 1509: lload 1
      // 150a: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150f: pop
      // 1510: aload 0
      // 1511: getfield a/h3.z La/A5;
      // 1514: aload 0
      // 1515: getfield a/h3.L La/AQ;
      // 1518: dup
      // 1519: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 151c: pop
      // 151d: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 1522: ldc2_w -3844307453956622673
      // 1525: lload 1
      // 1526: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152b: pop
      // 152c: aload 0
      // 152d: getfield a/h3.E La/bN;
      // 1530: aload 0
      // 1531: getfield a/h3.L La/AQ;
      // 1534: dup
      // 1535: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1538: pop
      // 1539: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 153e: ldc2_w -3838548903228980775
      // 1541: lload 1
      // 1542: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1547: pop
      // 1548: aload 0
      // 1549: getfield a/h3.D La/bJ;
      // 154c: aload 0
      // 154d: lload 3
      // 154e: invokedynamic run (La/h3;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/h3.lambda$new$0 (J)V, ()V ]
      // 1553: ldc2_w -3841992790924934090
      // 1556: lload 1
      // 1557: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155c: pop
      // 155d: iload 5
      // 155f: ifne 1593
      // 1562: ldc2_w -3842483910822163985
      // 1565: lload 1
      // 1566: invokedynamic Æ (JJ)Z bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156b: ifeq 1589
      // 156e: goto 157b
      // 1571: ldc2_w -3841951400533217012
      // 1574: lload 1
      // 1575: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157a: athrow
      // 157b: bipush 0
      // 157c: goto 158a
      // 157f: ldc2_w -3841951400533217012
      // 1582: lload 1
      // 1583: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1588: athrow
      // 1589: bipush 1
      // 158a: ldc2_w -3838729969250620049
      // 158d: lload 1
      // 158e: invokedynamic Æ (ZJJ)V bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1593: return
      // try (2298 -> 2428): 2429 a/Pl
      // try (2424 -> 2435): 2435 a/Pl
   }

   @Override
   public native void W();

   @Override
   public @Nullable oD f(cC var1) {
      long var2 = c ^ 68891395551839L;

      try {
         if (var1 == d<"Ï">(8335104881869071278L, var2)) {
            return d<"Ï">(8332219469549719822L, var2);
         }
      } catch (Pl var4) {
         throw d<"Æ">(var4, 8333898592174901253L, var2);
      }

      return null;
   }

   @Override
   public void x(cC var1, J var2, Dw var3) {
      long var4 = c ^ 17135198746631L;
      d<"Ô">(this.z, d<"Ô">(var3, -5045613656301589336L, var4), -5044954277499313995L, var4);
   }

   @EventHandler(priority = Priority.HIGH)
   public native void y(Y4 var1);

   @EventHandler
   public native void C(Y5 var1);

   @EventHandler
   public native void v(Yr var1);

   @Override
   public native zr N();

   @Override
   public native dy l();

   @Override
   public native @Nullable dy V(double var1);

   @Override
   public native boolean O();

   @Override
   public native float J();

   @Override
   public native boolean n();

   @Override
   public native boolean S();

   @EventHandler
   public void x(Ya var1) {
      long var2 = c ^ 53187564565718L;
      long var4 = var2 ^ 134712195513938L;
      this.I(new Object[]{var4});
   }

   private native zr G(Object[] var1);

   private native zr p(Object[] var1);

   private native NY M(Object[] var1);

   private native @Nullable dy k(Object[] var1);

   private native boolean l(Object[] var1);

   private native boolean A(Object[] var1);

   private boolean x(Object[] param1) {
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
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/h3.c J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -8102299485986188355
      // 15: lload 2
      // 16: invokedynamic Æ (JJ)Z bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: ldc2_w -8103784862285411330
      // 20: lload 2
      // 21: invokedynamic Ï (JJ)La/mx; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ldc2_w -8103019154013451952
      // 29: lload 2
      // 2a: invokedynamic Ô (Ljava/lang/Object;JJ)La/z1; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: ldc2_w -8105818123720472589
      // 32: lload 2
      // 33: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: iload 4
      // 3a: ifeq 8b
      // 3d: ifeq a4
      // 40: goto 4d
      // 43: ldc2_w -8104854524066302937
      // 46: lload 2
      // 47: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: getfield a/h3.X La/Aw;
      // 51: ldc2_w -8103784862285411330
      // 54: lload 2
      // 55: invokedynamic Ï (JJ)La/mx; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ldc2_w -8103019154013451952
      // 5d: lload 2
      // 5e: invokedynamic Ô (Ljava/lang/Object;JJ)La/z1; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: ldc2_w -8104913540660918240
      // 66: lload 2
      // 67: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pg; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: ldc2_w -8105282918132425479
      // 6f: lload 2
      // 70: invokedynamic Ô (Ljava/lang/Object;JJ)La/CNH; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: ldc2_w -8102244866907785978
      // 78: lload 2
      // 79: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: goto 8b
      // 81: ldc2_w -8104854524066302937
      // 84: lload 2
      // 85: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: iload 4
      // 8d: ifeq a1
      // 90: ifeq a4
      // 93: goto a0
      // 96: ldc2_w -8104854524066302937
      // 99: lload 2
      // 9a: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/h3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: bipush 1
      // a1: goto a5
      // a4: bipush 0
      // a5: ireturn
      // try (16 -> 28): 29 a/Pl
      // try (27 -> 50): 51 a/Pl
      // try (55 -> 58): 59 a/Pl
   }

   private native boolean i(Object[] var1);

   private native void I(Object[] var1);

   private native void e(Object[] var1);

   private native void k(Object[] var1);

   @Generated
   public native bN N();

   @Generated
   public native bJ j();

   @Generated
   public native AQ h();

   @Generated
   public native AQ v();

   @Generated
   public native AQ E();

   @Generated
   public native AQ r();

   @Generated
   public native AQ L();

   @Generated
   public native Aw I();

   @Generated
   public native bv j();

   @Generated
   public native bu L();

   @Generated
   public native rR A();

   @Generated
   public native rR W();

   @Generated
   public native rR T();

   @Generated
   public native AV N();

   @Generated
   public native bt Z();

   @Generated
   public native b2 I();

   @Generated
   public native bN C();

   @Generated
   public native A5 O();

   @Generated
   public native bN Y();

   @Generated
   public native AQ C();

   @Generated
   public native d3 h();

   @Generated
   public native Fc s();

   @Generated
   public native Sz u();

   static {
      Loader.initClass(h3.class);
      _74fc4f7a7ffb258660c8fe3df57d583e();
   }

   private static native Pl c(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int m(long var0, long var2);

   private static native void d();

   private static native Class n(long var0, long var2);

   private static native Field g(Class var0, String var1, Class var2);

   private static native Field h(Class var0, String var1, Class var2);

   private static native Field o(long var0, long var2);

   private static native Method g(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method p(long var0, long var2);

   private static native MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _74fc4f7a7ffb258660c8fe3df57d583e();
}
