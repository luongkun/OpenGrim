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
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;
import org.jspecify.annotations.Nullable;

public abstract class hS extends xC implements F5 {
   static int c;
   static int V;
   protected final bN a;
   protected final bN A;
   protected final AV w;
   protected final AC G;
   protected final AQ v;
   protected final AG F;
   protected final AG U;
   protected final AQ J;
   protected final bZ I;
   protected final ri r;
   protected final ri f;
   protected final bZ Z;
   protected final ri g;
   protected final ri j;
   protected final bZ l;
   protected final ri E;
   protected final ri D;
   protected final bZ z;
   protected final ri k;
   protected final ri d;
   protected final bZ u;
   protected final ri R;
   protected final ri b;
   protected final ri X;
   protected final bu N;
   protected final rR O;
   protected final rR L;
   protected final rR h;
   protected final AQ o;
   protected final aZ q;
   protected final DJ S;
   protected CEs p;
   private static int M;
   private static long ab;
   private static String[] fb;
   private static ConcurrentMap gb;
   private static Map hb;
   private static long[] kb;
   private static ConcurrentMap lb;
   private static Map mb;
   private static Object[] qb;
   private static String[] rb;

   protected hS(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 0000: getstatic a/hS.ab J
      // 0003: ldc2_w 67149786735509
      // 0006: lxor
      // 0007: lstore 2
      // 0008: aload 0
      // 0009: iload 1
      // 000a: bipush 0
      // 000b: getstatic a/zO.c La/zO;
      // 000e: invokestatic a/eu.B (IZLa/zO;)La/eu;
      // 0011: invokespecial a/xC.<init> (La/eu;)V
      // 0014: aload 0
      // 0015: new a/bN
      // 0018: dup
      // 0019: aload 0
      // 001a: bipush 5
      // 001b: newarray 10
      // 001d: dup
      // 001e: bipush 0
      // 001f: sipush 31669
      // 0022: ldc2_w 9198043995328427805
      // 0025: lload 2
      // 0026: lxor
      // 0027: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 002c: iastore
      // 002d: dup
      // 002e: bipush 1
      // 002f: sipush 13101
      // 0032: ldc2_w 5471381352901541819
      // 0035: lload 2
      // 0036: lxor
      // 0037: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 003c: iastore
      // 003d: dup
      // 003e: bipush 2
      // 003f: sipush 27603
      // 0042: ldc2_w 422582589127927646
      // 0045: lload 2
      // 0046: lxor
      // 0047: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 004c: iastore
      // 004d: dup
      // 004e: bipush 3
      // 004f: sipush 4153
      // 0052: ldc2_w 4924532541175094444
      // 0055: lload 2
      // 0056: lxor
      // 0057: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 005c: iastore
      // 005d: dup
      // 005e: bipush 4
      // 005f: sipush 21111
      // 0062: ldc2_w 1337632677280554693
      // 0065: lload 2
      // 0066: lxor
      // 0067: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 006c: iastore
      // 006d: ldc2_w 7617759929448605228
      // 0070: lload 2
      // 0071: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0076: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 0079: ldc2_w 0.01
      // 007c: ldc2_w 7618514727876786813
      // 007f: lload 2
      // 0080: invokedynamic Û (Ljava/lang/Object;DJJ)La/bN; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0085: ldc2_w 2.0
      // 0088: ldc2_w 7618362565301175561
      // 008b: lload 2
      // 008c: invokedynamic Û (Ljava/lang/Object;DJJ)La/bN; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0091: ldc2_w 6.0
      // 0094: ldc2_w 7618685373037117341
      // 0097: lload 2
      // 0098: invokedynamic Û (Ljava/lang/Object;DJJ)La/bN; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009d: ldc2_w 4.5
      // 00a0: ldc2_w 7602492505357945762
      // 00a3: lload 2
      // 00a4: invokedynamic Û (Ljava/lang/Object;DJJ)La/bN; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00a9: sipush 20446
      // 00ac: ldc2_w 603468679537640954
      // 00af: lload 2
      // 00b0: lxor
      // 00b1: invokedynamic r (IJ)Ljava/lang/String; bsm=a/hS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00b6: ldc2_w 7602999336085626333
      // 00b9: lload 2
      // 00ba: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00bf: putfield a/hS.a La/bN;
      // 00c2: aload 0
      // 00c3: new a/bN
      // 00c6: dup
      // 00c7: aload 0
      // 00c8: sipush 16048
      // 00cb: ldc2_w 4574463503778411051
      // 00ce: lload 2
      // 00cf: lxor
      // 00d0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00d5: newarray 10
      // 00d7: dup
      // 00d8: bipush 0
      // 00d9: sipush 27601
      // 00dc: ldc2_w 7211128398342367069
      // 00df: lload 2
      // 00e0: lxor
      // 00e1: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e6: iastore
      // 00e7: dup
      // 00e8: bipush 1
      // 00e9: sipush 26634
      // 00ec: ldc2_w 7333289907497641127
      // 00ef: lload 2
      // 00f0: lxor
      // 00f1: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f6: iastore
      // 00f7: dup
      // 00f8: bipush 2
      // 00f9: sipush 13101
      // 00fc: ldc2_w 5471381352901541819
      // 00ff: lload 2
      // 0100: lxor
      // 0101: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0106: iastore
      // 0107: dup
      // 0108: bipush 3
      // 0109: bipush 37
      // 010b: ldc2_w 678039755108699265
      // 010e: lload 2
      // 010f: lxor
      // 0110: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0115: iastore
      // 0116: dup
      // 0117: bipush 4
      // 0118: sipush 21111
      // 011b: ldc2_w 1337632677280554693
      // 011e: lload 2
      // 011f: lxor
      // 0120: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0125: iastore
      // 0126: dup
      // 0127: bipush 5
      // 0128: sipush 1965
      // 012b: ldc2_w 5871621862207834909
      // 012e: lload 2
      // 012f: lxor
      // 0130: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0135: iastore
      // 0136: dup
      // 0137: sipush 30459
      // 013a: ldc2_w 7102457236838759033
      // 013d: lload 2
      // 013e: lxor
      // 013f: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0144: sipush 15827
      // 0147: ldc2_w 5157409595295985985
      // 014a: lload 2
      // 014b: lxor
      // 014c: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0151: iastore
      // 0152: dup
      // 0153: sipush 10954
      // 0156: ldc2_w 2639526756186449498
      // 0159: lload 2
      // 015a: lxor
      // 015b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0160: sipush 21111
      // 0163: ldc2_w 1337632677280554693
      // 0166: lload 2
      // 0167: lxor
      // 0168: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016d: iastore
      // 016e: dup
      // 016f: sipush 19071
      // 0172: ldc2_w 2341387943896614654
      // 0175: lload 2
      // 0176: lxor
      // 0177: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017c: sipush 26634
      // 017f: ldc2_w 7333289907497641127
      // 0182: lload 2
      // 0183: lxor
      // 0184: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0189: iastore
      // 018a: dup
      // 018b: sipush 3272
      // 018e: ldc2_w 2934296810579869821
      // 0191: lload 2
      // 0192: lxor
      // 0193: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0198: sipush 13101
      // 019b: ldc2_w 5471381352901541819
      // 019e: lload 2
      // 019f: lxor
      // 01a0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a5: iastore
      // 01a6: dup
      // 01a7: sipush 29931
      // 01aa: ldc2_w 3299495310994651235
      // 01ad: lload 2
      // 01ae: lxor
      // 01af: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b4: sipush 4079
      // 01b7: ldc2_w 7548410142901453659
      // 01ba: lload 2
      // 01bb: lxor
      // 01bc: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c1: iastore
      // 01c2: ldc2_w 7617759929448605228
      // 01c5: lload 2
      // 01c6: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01cb: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 01ce: dconst_1
      // 01cf: ldc2_w 7618514727876786813
      // 01d2: lload 2
      // 01d3: invokedynamic Û (Ljava/lang/Object;DJJ)La/bN; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d8: dconst_0
      // 01d9: ldc2_w 7618362565301175561
      // 01dc: lload 2
      // 01dd: invokedynamic Û (Ljava/lang/Object;DJJ)La/bN; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e2: ldc2_w 10.0
      // 01e5: ldc2_w 7618685373037117341
      // 01e8: lload 2
      // 01e9: invokedynamic Û (Ljava/lang/Object;DJJ)La/bN; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ee: dconst_0
      // 01ef: ldc2_w 7602492505357945762
      // 01f2: lload 2
      // 01f3: invokedynamic Û (Ljava/lang/Object;DJJ)La/bN; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f8: sipush 18507
      // 01fb: ldc2_w 4689775639198024302
      // 01fe: lload 2
      // 01ff: lxor
      // 0200: invokedynamic r (IJ)Ljava/lang/String; bsm=a/hS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0205: ldc2_w 7602999336085626333
      // 0208: lload 2
      // 0209: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020e: putfield a/hS.A La/bN;
      // 0211: ldc2_w 7619672342951610043
      // 0214: lload 2
      // 0215: invokedynamic M (JJ)I bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021a: aload 0
      // 021b: new a/AV
      // 021e: dup
      // 021f: aload 0
      // 0220: invokespecial a/AV.<init> (La/xr;)V
      // 0223: putfield a/hS.w La/AV;
      // 0226: aload 0
      // 0227: new a/AC
      // 022a: dup
      // 022b: aload 0
      // 022c: bipush 1
      // 022d: bipush 1
      // 022e: invokespecial a/AC.<init> (La/xr;ZZ)V
      // 0231: putfield a/hS.G La/AC;
      // 0234: aload 0
      // 0235: new a/AQ
      // 0238: dup
      // 0239: aload 0
      // 023a: sipush 27958
      // 023d: ldc2_w 4995216016657785258
      // 0240: lload 2
      // 0241: lxor
      // 0242: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0247: newarray 10
      // 0249: dup
      // 024a: bipush 0
      // 024b: sipush 19396
      // 024e: ldc2_w 536508508399732571
      // 0251: lload 2
      // 0252: lxor
      // 0253: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0258: iastore
      // 0259: dup
      // 025a: bipush 1
      // 025b: sipush 13863
      // 025e: ldc2_w 5823374071653890745
      // 0261: lload 2
      // 0262: lxor
      // 0263: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0268: iastore
      // 0269: dup
      // 026a: bipush 2
      // 026b: sipush 27102
      // 026e: ldc2_w 6661839508334159213
      // 0271: lload 2
      // 0272: lxor
      // 0273: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0278: iastore
      // 0279: dup
      // 027a: bipush 3
      // 027b: sipush 29964
      // 027e: ldc2_w 3660693951944800650
      // 0281: lload 2
      // 0282: lxor
      // 0283: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0288: iastore
      // 0289: dup
      // 028a: bipush 4
      // 028b: sipush 1965
      // 028e: ldc2_w 5871621862207834909
      // 0291: lload 2
      // 0292: lxor
      // 0293: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0298: iastore
      // 0299: dup
      // 029a: bipush 5
      // 029b: sipush 27601
      // 029e: ldc2_w 7211128398342367069
      // 02a1: lload 2
      // 02a2: lxor
      // 02a3: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a8: iastore
      // 02a9: dup
      // 02aa: sipush 30459
      // 02ad: ldc2_w 7102457236838759033
      // 02b0: lload 2
      // 02b1: lxor
      // 02b2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b7: sipush 27102
      // 02ba: ldc2_w 6661839508334159213
      // 02bd: lload 2
      // 02be: lxor
      // 02bf: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c4: iastore
      // 02c5: dup
      // 02c6: sipush 10954
      // 02c9: ldc2_w 2639526756186449498
      // 02cc: lload 2
      // 02cd: lxor
      // 02ce: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d3: sipush 13064
      // 02d6: ldc2_w 6433703643012923279
      // 02d9: lload 2
      // 02da: lxor
      // 02db: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e0: iastore
      // 02e1: dup
      // 02e2: sipush 19071
      // 02e5: ldc2_w 2341387943896614654
      // 02e8: lload 2
      // 02e9: lxor
      // 02ea: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ef: sipush 13064
      // 02f2: ldc2_w 6433703643012923279
      // 02f5: lload 2
      // 02f6: lxor
      // 02f7: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02fc: iastore
      // 02fd: dup
      // 02fe: sipush 3272
      // 0301: ldc2_w 2934296810579869821
      // 0304: lload 2
      // 0305: lxor
      // 0306: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030b: sipush 9951
      // 030e: ldc2_w 733728789625989747
      // 0311: lload 2
      // 0312: lxor
      // 0313: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0318: iastore
      // 0319: dup
      // 031a: sipush 29931
      // 031d: ldc2_w 3299495310994651235
      // 0320: lload 2
      // 0321: lxor
      // 0322: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0327: sipush 24006
      // 032a: ldc2_w 1820468256969953641
      // 032d: lload 2
      // 032e: lxor
      // 032f: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0334: iastore
      // 0335: dup
      // 0336: sipush 16048
      // 0339: ldc2_w 4574463503778411051
      // 033c: lload 2
      // 033d: lxor
      // 033e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0343: sipush 26634
      // 0346: ldc2_w 7333289907497641127
      // 0349: lload 2
      // 034a: lxor
      // 034b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0350: iastore
      // 0351: dup
      // 0352: sipush 12731
      // 0355: ldc2_w 5329715920468081970
      // 0358: lload 2
      // 0359: lxor
      // 035a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035f: sipush 21111
      // 0362: ldc2_w 1337632677280554693
      // 0365: lload 2
      // 0366: lxor
      // 0367: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036c: iastore
      // 036d: dup
      // 036e: sipush 11630
      // 0371: ldc2_w 5994882195461071321
      // 0374: lload 2
      // 0375: lxor
      // 0376: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037b: sipush 1965
      // 037e: ldc2_w 5871621862207834909
      // 0381: lload 2
      // 0382: lxor
      // 0383: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0388: iastore
      // 0389: dup
      // 038a: sipush 12516
      // 038d: ldc2_w 7027524531689127005
      // 0390: lload 2
      // 0391: lxor
      // 0392: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0397: sipush 27601
      // 039a: ldc2_w 7211128398342367069
      // 039d: lload 2
      // 039e: lxor
      // 039f: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a4: iastore
      // 03a5: dup
      // 03a6: sipush 9991
      // 03a9: ldc2_w 2888218384174345147
      // 03ac: lload 2
      // 03ad: lxor
      // 03ae: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b3: sipush 26634
      // 03b6: ldc2_w 7333289907497641127
      // 03b9: lload 2
      // 03ba: lxor
      // 03bb: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c0: iastore
      // 03c1: dup
      // 03c2: sipush 6602
      // 03c5: ldc2_w 3677674152847332677
      // 03c8: lload 2
      // 03c9: lxor
      // 03ca: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03cf: sipush 13101
      // 03d2: ldc2_w 5471381352901541819
      // 03d5: lload 2
      // 03d6: lxor
      // 03d7: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03dc: iastore
      // 03dd: dup
      // 03de: sipush 25690
      // 03e1: ldc2_w 2296565627288103143
      // 03e4: lload 2
      // 03e5: lxor
      // 03e6: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03eb: bipush 37
      // 03ed: ldc2_w 678039755108699265
      // 03f0: lload 2
      // 03f1: lxor
      // 03f2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f7: iastore
      // 03f8: dup
      // 03f9: sipush 4038
      // 03fc: ldc2_w 4935243789272204098
      // 03ff: lload 2
      // 0400: lxor
      // 0401: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0406: sipush 21111
      // 0409: ldc2_w 1337632677280554693
      // 040c: lload 2
      // 040d: lxor
      // 040e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0413: iastore
      // 0414: dup
      // 0415: sipush 9120
      // 0418: ldc2_w 5090786094022553393
      // 041b: lload 2
      // 041c: lxor
      // 041d: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0422: sipush 17761
      // 0425: ldc2_w 3697283011490023905
      // 0428: lload 2
      // 0429: lxor
      // 042a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042f: iastore
      // 0430: dup
      // 0431: sipush 6715
      // 0434: ldc2_w 157659770665490053
      // 0437: lload 2
      // 0438: lxor
      // 0439: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043e: sipush 21111
      // 0441: ldc2_w 1337632677280554693
      // 0444: lload 2
      // 0445: lxor
      // 0446: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044b: iastore
      // 044c: dup
      // 044d: sipush 17854
      // 0450: ldc2_w 732356779717560597
      // 0453: lload 2
      // 0454: lxor
      // 0455: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045a: sipush 27603
      // 045d: ldc2_w 422582589127927646
      // 0460: lload 2
      // 0461: lxor
      // 0462: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0467: iastore
      // 0468: dup
      // 0469: sipush 16842
      // 046c: ldc2_w 1151589331427429712
      // 046f: lload 2
      // 0470: lxor
      // 0471: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0476: sipush 20667
      // 0479: ldc2_w 2268673276754697251
      // 047c: lload 2
      // 047d: lxor
      // 047e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0483: iastore
      // 0484: dup
      // 0485: sipush 25958
      // 0488: ldc2_w 2171955278839163373
      // 048b: lload 2
      // 048c: lxor
      // 048d: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0492: sipush 13064
      // 0495: ldc2_w 6433703643012923279
      // 0498: lload 2
      // 0499: lxor
      // 049a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049f: iastore
      // 04a0: ldc2_w 7617759929448605228
      // 04a3: lload 2
      // 04a4: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a9: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 04ac: bipush 0
      // 04ad: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 04b0: ldc2_w 7619244717823283190
      // 04b3: lload 2
      // 04b4: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b9: checkcast a/AQ
      // 04bc: putfield a/hS.v La/AQ;
      // 04bf: aload 0
      // 04c0: new a/AG
      // 04c3: dup
      // 04c4: aload 0
      // 04c5: sipush 11630
      // 04c8: ldc2_w 5994882195461071321
      // 04cb: lload 2
      // 04cc: lxor
      // 04cd: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d2: newarray 10
      // 04d4: dup
      // 04d5: bipush 0
      // 04d6: sipush 7359
      // 04d9: ldc2_w 2483509388914479164
      // 04dc: lload 2
      // 04dd: lxor
      // 04de: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e3: iastore
      // 04e4: dup
      // 04e5: bipush 1
      // 04e6: sipush 12701
      // 04e9: ldc2_w 8744683087788768535
      // 04ec: lload 2
      // 04ed: lxor
      // 04ee: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f3: iastore
      // 04f4: dup
      // 04f5: bipush 2
      // 04f6: sipush 20667
      // 04f9: ldc2_w 2268673276754697251
      // 04fc: lload 2
      // 04fd: lxor
      // 04fe: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0503: iastore
      // 0504: dup
      // 0505: bipush 3
      // 0506: sipush 26634
      // 0509: ldc2_w 7333289907497641127
      // 050c: lload 2
      // 050d: lxor
      // 050e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0513: iastore
      // 0514: dup
      // 0515: bipush 4
      // 0516: sipush 9951
      // 0519: ldc2_w 733728789625989747
      // 051c: lload 2
      // 051d: lxor
      // 051e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0523: iastore
      // 0524: dup
      // 0525: bipush 5
      // 0526: sipush 27603
      // 0529: ldc2_w 422582589127927646
      // 052c: lload 2
      // 052d: lxor
      // 052e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0533: iastore
      // 0534: dup
      // 0535: sipush 30459
      // 0538: ldc2_w 7102457236838759033
      // 053b: lload 2
      // 053c: lxor
      // 053d: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0542: sipush 21111
      // 0545: ldc2_w 1337632677280554693
      // 0548: lload 2
      // 0549: lxor
      // 054a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054f: iastore
      // 0550: dup
      // 0551: sipush 10954
      // 0554: ldc2_w 2639526756186449498
      // 0557: lload 2
      // 0558: lxor
      // 0559: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055e: sipush 1965
      // 0561: ldc2_w 5871621862207834909
      // 0564: lload 2
      // 0565: lxor
      // 0566: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056b: iastore
      // 056c: dup
      // 056d: sipush 19071
      // 0570: ldc2_w 2341387943896614654
      // 0573: lload 2
      // 0574: lxor
      // 0575: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057a: sipush 2065
      // 057d: ldc2_w 1957860002407138488
      // 0580: lload 2
      // 0581: lxor
      // 0582: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0587: iastore
      // 0588: dup
      // 0589: sipush 3272
      // 058c: ldc2_w 2934296810579869821
      // 058f: lload 2
      // 0590: lxor
      // 0591: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0596: sipush 27102
      // 0599: ldc2_w 6661839508334159213
      // 059c: lload 2
      // 059d: lxor
      // 059e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a3: iastore
      // 05a4: dup
      // 05a5: sipush 29931
      // 05a8: ldc2_w 3299495310994651235
      // 05ab: lload 2
      // 05ac: lxor
      // 05ad: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b2: sipush 26634
      // 05b5: ldc2_w 7333289907497641127
      // 05b8: lload 2
      // 05b9: lxor
      // 05ba: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05bf: iastore
      // 05c0: dup
      // 05c1: sipush 16048
      // 05c4: ldc2_w 4574463503778411051
      // 05c7: lload 2
      // 05c8: lxor
      // 05c9: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05ce: sipush 27102
      // 05d1: ldc2_w 6661839508334159213
      // 05d4: lload 2
      // 05d5: lxor
      // 05d6: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05db: iastore
      // 05dc: dup
      // 05dd: sipush 12731
      // 05e0: ldc2_w 5329715920468081970
      // 05e3: lload 2
      // 05e4: lxor
      // 05e5: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05ea: sipush 5747
      // 05ed: ldc2_w 6273252248444459723
      // 05f0: lload 2
      // 05f1: lxor
      // 05f2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f7: iastore
      // 05f8: ldc2_w 7617759929448605228
      // 05fb: lload 2
      // 05fc: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0601: invokespecial a/AG.<init> (La/xr;La/N9;)V
      // 0604: ldc2_w 7603887277783319610
      // 0607: lload 2
      // 0608: invokedynamic M (JJ)La/Wf; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060d: ldc2_w 7617405180153346485
      // 0610: lload 2
      // 0611: invokedynamic Û (Ljava/lang/Object;JJ)La/pd; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0616: ldc2_w 7619649276638034508
      // 0619: lload 2
      // 061a: invokedynamic Û (Ljava/lang/Object;JJ)La/pD; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061f: ldc2_w 7617992058803950671
      // 0622: lload 2
      // 0623: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AG; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0628: bipush 0
      // 0629: ldc2_w 7604070505944279260
      // 062c: lload 2
      // 062d: invokedynamic Û (Ljava/lang/Object;ZJJ)La/AG; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0632: putfield a/hS.F La/AG;
      // 0635: aload 0
      // 0636: new a/AG
      // 0639: dup
      // 063a: aload 0
      // 063b: sipush 29931
      // 063e: ldc2_w 3299495310994651235
      // 0641: lload 2
      // 0642: lxor
      // 0643: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0648: newarray 10
      // 064a: dup
      // 064b: bipush 0
      // 064c: sipush 6234
      // 064f: ldc2_w 92601768796837093
      // 0652: lload 2
      // 0653: lxor
      // 0654: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0659: iastore
      // 065a: dup
      // 065b: bipush 1
      // 065c: sipush 9951
      // 065f: ldc2_w 733728789625989747
      // 0662: lload 2
      // 0663: lxor
      // 0664: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0669: iastore
      // 066a: dup
      // 066b: bipush 2
      // 066c: sipush 26634
      // 066f: ldc2_w 7333289907497641127
      // 0672: lload 2
      // 0673: lxor
      // 0674: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0679: iastore
      // 067a: dup
      // 067b: bipush 3
      // 067c: sipush 26634
      // 067f: ldc2_w 7333289907497641127
      // 0682: lload 2
      // 0683: lxor
      // 0684: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0689: iastore
      // 068a: dup
      // 068b: bipush 4
      // 068c: sipush 1965
      // 068f: ldc2_w 5871621862207834909
      // 0692: lload 2
      // 0693: lxor
      // 0694: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0699: iastore
      // 069a: dup
      // 069b: bipush 5
      // 069c: sipush 2065
      // 069f: ldc2_w 1957860002407138488
      // 06a2: lload 2
      // 06a3: lxor
      // 06a4: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a9: iastore
      // 06aa: dup
      // 06ab: sipush 30459
      // 06ae: ldc2_w 7102457236838759033
      // 06b1: lload 2
      // 06b2: lxor
      // 06b3: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b8: sipush 27102
      // 06bb: ldc2_w 6661839508334159213
      // 06be: lload 2
      // 06bf: lxor
      // 06c0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c5: iastore
      // 06c6: dup
      // 06c7: sipush 10954
      // 06ca: ldc2_w 2639526756186449498
      // 06cd: lload 2
      // 06ce: lxor
      // 06cf: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d4: sipush 26634
      // 06d7: ldc2_w 7333289907497641127
      // 06da: lload 2
      // 06db: lxor
      // 06dc: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e1: iastore
      // 06e2: dup
      // 06e3: sipush 19071
      // 06e6: ldc2_w 2341387943896614654
      // 06e9: lload 2
      // 06ea: lxor
      // 06eb: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f0: sipush 27102
      // 06f3: ldc2_w 6661839508334159213
      // 06f6: lload 2
      // 06f7: lxor
      // 06f8: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06fd: iastore
      // 06fe: dup
      // 06ff: sipush 3272
      // 0702: ldc2_w 2934296810579869821
      // 0705: lload 2
      // 0706: lxor
      // 0707: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070c: sipush 5747
      // 070f: ldc2_w 6273252248444459723
      // 0712: lload 2
      // 0713: lxor
      // 0714: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0719: iastore
      // 071a: ldc2_w 7617759929448605228
      // 071d: lload 2
      // 071e: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0723: invokespecial a/AG.<init> (La/xr;La/N9;)V
      // 0726: ldc2_w 7603887277783319610
      // 0729: lload 2
      // 072a: invokedynamic M (JJ)La/Wf; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072f: ldc2_w 7617405180153346485
      // 0732: lload 2
      // 0733: invokedynamic Û (Ljava/lang/Object;JJ)La/pd; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0738: ldc2_w 7619649276638034508
      // 073b: lload 2
      // 073c: invokedynamic Û (Ljava/lang/Object;JJ)La/pD; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0741: ldc2_w 0.5
      // 0744: ldc2_w 7617562189902758504
      // 0747: lload 2
      // 0748: invokedynamic Û (Ljava/lang/Object;DJJ)La/pD; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074d: ldc2_w 7617992058803950671
      // 0750: lload 2
      // 0751: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AG; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0756: bipush 0
      // 0757: ldc2_w 7604070505944279260
      // 075a: lload 2
      // 075b: invokedynamic Û (Ljava/lang/Object;ZJJ)La/AG; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0760: putfield a/hS.U La/AG;
      // 0763: aload 0
      // 0764: new a/AQ
      // 0767: dup
      // 0768: aload 0
      // 0769: sipush 30459
      // 076c: ldc2_w 7102457236838759033
      // 076f: lload 2
      // 0770: lxor
      // 0771: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0776: newarray 10
      // 0778: dup
      // 0779: bipush 0
      // 077a: sipush 6234
      // 077d: ldc2_w 92601768796837093
      // 0780: lload 2
      // 0781: lxor
      // 0782: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0787: iastore
      // 0788: dup
      // 0789: bipush 1
      // 078a: sipush 9951
      // 078d: ldc2_w 733728789625989747
      // 0790: lload 2
      // 0791: lxor
      // 0792: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0797: iastore
      // 0798: dup
      // 0799: bipush 2
      // 079a: sipush 26634
      // 079d: ldc2_w 7333289907497641127
      // 07a0: lload 2
      // 07a1: lxor
      // 07a2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a7: iastore
      // 07a8: dup
      // 07a9: bipush 3
      // 07aa: sipush 26634
      // 07ad: ldc2_w 7333289907497641127
      // 07b0: lload 2
      // 07b1: lxor
      // 07b2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b7: iastore
      // 07b8: dup
      // 07b9: bipush 4
      // 07ba: sipush 21111
      // 07bd: ldc2_w 1337632677280554693
      // 07c0: lload 2
      // 07c1: lxor
      // 07c2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c7: iastore
      // 07c8: dup
      // 07c9: bipush 5
      // 07ca: sipush 26968
      // 07cd: ldc2_w 7487037005592864242
      // 07d0: lload 2
      // 07d1: lxor
      // 07d2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d7: iastore
      // 07d8: ldc2_w 7617759929448605228
      // 07db: lload 2
      // 07dc: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e1: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 07e4: bipush 0
      // 07e5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 07e8: ldc2_w 7619244717823283190
      // 07eb: lload 2
      // 07ec: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f1: checkcast a/AQ
      // 07f4: putfield a/hS.J La/AQ;
      // 07f7: aload 0
      // 07f8: new a/bZ
      // 07fb: dup
      // 07fc: aload 0
      // 07fd: sipush 16048
      // 0800: ldc2_w 4574463503778411051
      // 0803: lload 2
      // 0804: lxor
      // 0805: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080a: newarray 10
      // 080c: dup
      // 080d: bipush 0
      // 080e: sipush 20984
      // 0811: ldc2_w 7176659366780869966
      // 0814: lload 2
      // 0815: lxor
      // 0816: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081b: iastore
      // 081c: dup
      // 081d: bipush 1
      // 081e: sipush 13101
      // 0821: ldc2_w 5471381352901541819
      // 0824: lload 2
      // 0825: lxor
      // 0826: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082b: iastore
      // 082c: dup
      // 082d: bipush 2
      // 082e: sipush 27603
      // 0831: ldc2_w 422582589127927646
      // 0834: lload 2
      // 0835: lxor
      // 0836: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083b: iastore
      // 083c: dup
      // 083d: bipush 3
      // 083e: sipush 26968
      // 0841: ldc2_w 7487037005592864242
      // 0844: lload 2
      // 0845: lxor
      // 0846: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084b: iastore
      // 084c: dup
      // 084d: bipush 4
      // 084e: sipush 1965
      // 0851: ldc2_w 5871621862207834909
      // 0854: lload 2
      // 0855: lxor
      // 0856: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085b: iastore
      // 085c: dup
      // 085d: bipush 5
      // 085e: sipush 6649
      // 0861: ldc2_w 4520417979265668447
      // 0864: lload 2
      // 0865: lxor
      // 0866: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086b: iastore
      // 086c: dup
      // 086d: sipush 30459
      // 0870: ldc2_w 7102457236838759033
      // 0873: lload 2
      // 0874: lxor
      // 0875: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087a: sipush 27102
      // 087d: ldc2_w 6661839508334159213
      // 0880: lload 2
      // 0881: lxor
      // 0882: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0887: iastore
      // 0888: dup
      // 0889: sipush 10954
      // 088c: ldc2_w 2639526756186449498
      // 088f: lload 2
      // 0890: lxor
      // 0891: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0896: sipush 1965
      // 0899: ldc2_w 5871621862207834909
      // 089c: lload 2
      // 089d: lxor
      // 089e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a3: iastore
      // 08a4: dup
      // 08a5: sipush 19071
      // 08a8: ldc2_w 2341387943896614654
      // 08ab: lload 2
      // 08ac: lxor
      // 08ad: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b2: sipush 7206
      // 08b5: ldc2_w 6122928835030372481
      // 08b8: lload 2
      // 08b9: lxor
      // 08ba: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08bf: iastore
      // 08c0: dup
      // 08c1: sipush 3272
      // 08c4: ldc2_w 2934296810579869821
      // 08c7: lload 2
      // 08c8: lxor
      // 08c9: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ce: sipush 13064
      // 08d1: ldc2_w 6433703643012923279
      // 08d4: lload 2
      // 08d5: lxor
      // 08d6: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08db: iastore
      // 08dc: dup
      // 08dd: sipush 29931
      // 08e0: ldc2_w 3299495310994651235
      // 08e3: lload 2
      // 08e4: lxor
      // 08e5: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ea: sipush 21111
      // 08ed: ldc2_w 1337632677280554693
      // 08f0: lload 2
      // 08f1: lxor
      // 08f2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f7: iastore
      // 08f8: ldc2_w 7617759929448605228
      // 08fb: lload 2
      // 08fc: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0901: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 0904: putfield a/hS.I La/bZ;
      // 0907: aload 0
      // 0908: new a/ri
      // 090b: dup
      // 090c: aload 0
      // 090d: getfield a/hS.I La/bZ;
      // 0910: sipush 3272
      // 0913: ldc2_w 2934296810579869821
      // 0916: lload 2
      // 0917: lxor
      // 0918: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091d: newarray 10
      // 091f: dup
      // 0920: bipush 0
      // 0921: sipush 21186
      // 0924: ldc2_w 217272194594414200
      // 0927: lload 2
      // 0928: lxor
      // 0929: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092e: iastore
      // 092f: dup
      // 0930: bipush 1
      // 0931: sipush 13101
      // 0934: ldc2_w 5471381352901541819
      // 0937: lload 2
      // 0938: lxor
      // 0939: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093e: iastore
      // 093f: dup
      // 0940: bipush 2
      // 0941: sipush 9951
      // 0944: ldc2_w 733728789625989747
      // 0947: lload 2
      // 0948: lxor
      // 0949: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094e: iastore
      // 094f: dup
      // 0950: bipush 3
      // 0951: sipush 27603
      // 0954: ldc2_w 422582589127927646
      // 0957: lload 2
      // 0958: lxor
      // 0959: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095e: iastore
      // 095f: dup
      // 0960: bipush 4
      // 0961: sipush 1965
      // 0964: ldc2_w 5871621862207834909
      // 0967: lload 2
      // 0968: lxor
      // 0969: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096e: iastore
      // 096f: dup
      // 0970: bipush 5
      // 0971: sipush 20984
      // 0974: ldc2_w 7176659366780869966
      // 0977: lload 2
      // 0978: lxor
      // 0979: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097e: iastore
      // 097f: dup
      // 0980: sipush 30459
      // 0983: ldc2_w 7102457236838759033
      // 0986: lload 2
      // 0987: lxor
      // 0988: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098d: sipush 13101
      // 0990: ldc2_w 5471381352901541819
      // 0993: lload 2
      // 0994: lxor
      // 0995: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099a: iastore
      // 099b: dup
      // 099c: sipush 10954
      // 099f: ldc2_w 2639526756186449498
      // 09a2: lload 2
      // 09a3: lxor
      // 09a4: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a9: sipush 27603
      // 09ac: ldc2_w 422582589127927646
      // 09af: lload 2
      // 09b0: lxor
      // 09b1: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b6: iastore
      // 09b7: dup
      // 09b8: sipush 19071
      // 09bb: ldc2_w 2341387943896614654
      // 09be: lload 2
      // 09bf: lxor
      // 09c0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c5: sipush 26968
      // 09c8: ldc2_w 7487037005592864242
      // 09cb: lload 2
      // 09cc: lxor
      // 09cd: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d2: iastore
      // 09d3: ldc2_w 7617759929448605228
      // 09d6: lload 2
      // 09d7: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09dc: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 09df: putfield a/hS.r La/ri;
      // 09e2: aload 0
      // 09e3: new a/ri
      // 09e6: dup
      // 09e7: aload 0
      // 09e8: getfield a/hS.I La/bZ;
      // 09eb: sipush 19071
      // 09ee: ldc2_w 2341387943896614654
      // 09f1: lload 2
      // 09f2: lxor
      // 09f3: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f8: newarray 10
      // 09fa: dup
      // 09fb: bipush 0
      // 09fc: sipush 7359
      // 09ff: ldc2_w 2483509388914479164
      // 0a02: lload 2
      // 0a03: lxor
      // 0a04: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a09: iastore
      // 0a0a: dup
      // 0a0b: bipush 1
      // 0a0c: sipush 10321
      // 0a0f: ldc2_w 8039537527783056596
      // 0a12: lload 2
      // 0a13: lxor
      // 0a14: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a19: iastore
      // 0a1a: dup
      // 0a1b: bipush 2
      // 0a1c: sipush 10321
      // 0a1f: ldc2_w 8039537527783056596
      // 0a22: lload 2
      // 0a23: lxor
      // 0a24: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a29: iastore
      // 0a2a: dup
      // 0a2b: bipush 3
      // 0a2c: sipush 1965
      // 0a2f: ldc2_w 5871621862207834909
      // 0a32: lload 2
      // 0a33: lxor
      // 0a34: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a39: iastore
      // 0a3a: dup
      // 0a3b: bipush 4
      // 0a3c: sipush 20984
      // 0a3f: ldc2_w 7176659366780869966
      // 0a42: lload 2
      // 0a43: lxor
      // 0a44: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a49: iastore
      // 0a4a: dup
      // 0a4b: bipush 5
      // 0a4c: sipush 13101
      // 0a4f: ldc2_w 5471381352901541819
      // 0a52: lload 2
      // 0a53: lxor
      // 0a54: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a59: iastore
      // 0a5a: dup
      // 0a5b: sipush 30459
      // 0a5e: ldc2_w 7102457236838759033
      // 0a61: lload 2
      // 0a62: lxor
      // 0a63: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a68: sipush 27603
      // 0a6b: ldc2_w 422582589127927646
      // 0a6e: lload 2
      // 0a6f: lxor
      // 0a70: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a75: iastore
      // 0a76: dup
      // 0a77: sipush 10954
      // 0a7a: ldc2_w 2639526756186449498
      // 0a7d: lload 2
      // 0a7e: lxor
      // 0a7f: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a84: sipush 26968
      // 0a87: ldc2_w 7487037005592864242
      // 0a8a: lload 2
      // 0a8b: lxor
      // 0a8c: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a91: iastore
      // 0a92: ldc2_w 7617759929448605228
      // 0a95: lload 2
      // 0a96: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9b: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0a9e: putfield a/hS.f La/ri;
      // 0aa1: aload 0
      // 0aa2: new a/bZ
      // 0aa5: dup
      // 0aa6: aload 0
      // 0aa7: bipush 4
      // 0aa8: newarray 10
      // 0aaa: dup
      // 0aab: bipush 0
      // 0aac: sipush 21186
      // 0aaf: ldc2_w 217272194594414200
      // 0ab2: lload 2
      // 0ab3: lxor
      // 0ab4: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab9: iastore
      // 0aba: dup
      // 0abb: bipush 1
      // 0abc: sipush 27102
      // 0abf: ldc2_w 6661839508334159213
      // 0ac2: lload 2
      // 0ac3: lxor
      // 0ac4: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac9: iastore
      // 0aca: dup
      // 0acb: bipush 2
      // 0acc: sipush 26968
      // 0acf: ldc2_w 7487037005592864242
      // 0ad2: lload 2
      // 0ad3: lxor
      // 0ad4: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad9: iastore
      // 0ada: dup
      // 0adb: bipush 3
      // 0adc: sipush 21111
      // 0adf: ldc2_w 1337632677280554693
      // 0ae2: lload 2
      // 0ae3: lxor
      // 0ae4: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae9: iastore
      // 0aea: ldc2_w 7617759929448605228
      // 0aed: lload 2
      // 0aee: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af3: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 0af6: putfield a/hS.Z La/bZ;
      // 0af9: aload 0
      // 0afa: new a/ri
      // 0afd: dup
      // 0afe: aload 0
      // 0aff: getfield a/hS.Z La/bZ;
      // 0b02: sipush 10954
      // 0b05: ldc2_w 2639526756186449498
      // 0b08: lload 2
      // 0b09: lxor
      // 0b0a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0f: newarray 10
      // 0b11: dup
      // 0b12: bipush 0
      // 0b13: sipush 4143
      // 0b16: ldc2_w 3593210966820707486
      // 0b19: lload 2
      // 0b1a: lxor
      // 0b1b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b20: iastore
      // 0b21: dup
      // 0b22: bipush 1
      // 0b23: sipush 26634
      // 0b26: ldc2_w 7333289907497641127
      // 0b29: lload 2
      // 0b2a: lxor
      // 0b2b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b30: iastore
      // 0b31: dup
      // 0b32: bipush 2
      // 0b33: sipush 13101
      // 0b36: ldc2_w 5471381352901541819
      // 0b39: lload 2
      // 0b3a: lxor
      // 0b3b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b40: iastore
      // 0b41: dup
      // 0b42: bipush 3
      // 0b43: sipush 20667
      // 0b46: ldc2_w 2268673276754697251
      // 0b49: lload 2
      // 0b4a: lxor
      // 0b4b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b50: iastore
      // 0b51: dup
      // 0b52: bipush 4
      // 0b53: sipush 13101
      // 0b56: ldc2_w 5471381352901541819
      // 0b59: lload 2
      // 0b5a: lxor
      // 0b5b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b60: iastore
      // 0b61: dup
      // 0b62: bipush 5
      // 0b63: sipush 27603
      // 0b66: ldc2_w 422582589127927646
      // 0b69: lload 2
      // 0b6a: lxor
      // 0b6b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b70: iastore
      // 0b71: dup
      // 0b72: sipush 30459
      // 0b75: ldc2_w 7102457236838759033
      // 0b78: lload 2
      // 0b79: lxor
      // 0b7a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7f: sipush 20667
      // 0b82: ldc2_w 2268673276754697251
      // 0b85: lload 2
      // 0b86: lxor
      // 0b87: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8c: iastore
      // 0b8d: ldc2_w 7617759929448605228
      // 0b90: lload 2
      // 0b91: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b96: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0b99: putfield a/hS.g La/ri;
      // 0b9c: aload 0
      // 0b9d: new a/ri
      // 0ba0: dup
      // 0ba1: aload 0
      // 0ba2: getfield a/hS.Z La/bZ;
      // 0ba5: bipush 5
      // 0ba6: newarray 10
      // 0ba8: dup
      // 0ba9: bipush 0
      // 0baa: sipush 8759
      // 0bad: ldc2_w 95406201274560140
      // 0bb0: lload 2
      // 0bb1: lxor
      // 0bb2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb7: iastore
      // 0bb8: dup
      // 0bb9: bipush 1
      // 0bba: sipush 21111
      // 0bbd: ldc2_w 1337632677280554693
      // 0bc0: lload 2
      // 0bc1: lxor
      // 0bc2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc7: iastore
      // 0bc8: dup
      // 0bc9: bipush 2
      // 0bca: sipush 4153
      // 0bcd: ldc2_w 4924532541175094444
      // 0bd0: lload 2
      // 0bd1: lxor
      // 0bd2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd7: iastore
      // 0bd8: dup
      // 0bd9: bipush 3
      // 0bda: sipush 9951
      // 0bdd: ldc2_w 733728789625989747
      // 0be0: lload 2
      // 0be1: lxor
      // 0be2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be7: iastore
      // 0be8: dup
      // 0be9: bipush 4
      // 0bea: sipush 20667
      // 0bed: ldc2_w 2268673276754697251
      // 0bf0: lload 2
      // 0bf1: lxor
      // 0bf2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf7: iastore
      // 0bf8: ldc2_w 7617759929448605228
      // 0bfb: lload 2
      // 0bfc: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c01: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0c04: putfield a/hS.j La/ri;
      // 0c07: aload 0
      // 0c08: new a/bZ
      // 0c0b: dup
      // 0c0c: aload 0
      // 0c0d: sipush 16048
      // 0c10: ldc2_w 4574463503778411051
      // 0c13: lload 2
      // 0c14: lxor
      // 0c15: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1a: newarray 10
      // 0c1c: dup
      // 0c1d: bipush 0
      // 0c1e: sipush 27601
      // 0c21: ldc2_w 7211128398342367069
      // 0c24: lload 2
      // 0c25: lxor
      // 0c26: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2b: iastore
      // 0c2c: dup
      // 0c2d: bipush 1
      // 0c2e: sipush 26634
      // 0c31: ldc2_w 7333289907497641127
      // 0c34: lload 2
      // 0c35: lxor
      // 0c36: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3b: iastore
      // 0c3c: dup
      // 0c3d: bipush 2
      // 0c3e: sipush 13101
      // 0c41: ldc2_w 5471381352901541819
      // 0c44: lload 2
      // 0c45: lxor
      // 0c46: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4b: iastore
      // 0c4c: dup
      // 0c4d: bipush 3
      // 0c4e: bipush 37
      // 0c50: ldc2_w 678039755108699265
      // 0c53: lload 2
      // 0c54: lxor
      // 0c55: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5a: iastore
      // 0c5b: dup
      // 0c5c: bipush 4
      // 0c5d: sipush 21111
      // 0c60: ldc2_w 1337632677280554693
      // 0c63: lload 2
      // 0c64: lxor
      // 0c65: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6a: iastore
      // 0c6b: dup
      // 0c6c: bipush 5
      // 0c6d: sipush 1965
      // 0c70: ldc2_w 5871621862207834909
      // 0c73: lload 2
      // 0c74: lxor
      // 0c75: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7a: iastore
      // 0c7b: dup
      // 0c7c: sipush 30459
      // 0c7f: ldc2_w 7102457236838759033
      // 0c82: lload 2
      // 0c83: lxor
      // 0c84: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c89: sipush 7359
      // 0c8c: ldc2_w 2483509388914479164
      // 0c8f: lload 2
      // 0c90: lxor
      // 0c91: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c96: iastore
      // 0c97: dup
      // 0c98: sipush 10954
      // 0c9b: ldc2_w 2639526756186449498
      // 0c9e: lload 2
      // 0c9f: lxor
      // 0ca0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca5: sipush 5747
      // 0ca8: ldc2_w 6273252248444459723
      // 0cab: lload 2
      // 0cac: lxor
      // 0cad: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb2: iastore
      // 0cb3: dup
      // 0cb4: sipush 19071
      // 0cb7: ldc2_w 2341387943896614654
      // 0cba: lload 2
      // 0cbb: lxor
      // 0cbc: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc1: sipush 26968
      // 0cc4: ldc2_w 7487037005592864242
      // 0cc7: lload 2
      // 0cc8: lxor
      // 0cc9: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cce: iastore
      // 0ccf: dup
      // 0cd0: sipush 3272
      // 0cd3: ldc2_w 2934296810579869821
      // 0cd6: lload 2
      // 0cd7: lxor
      // 0cd8: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cdd: sipush 21111
      // 0ce0: ldc2_w 1337632677280554693
      // 0ce3: lload 2
      // 0ce4: lxor
      // 0ce5: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cea: iastore
      // 0ceb: dup
      // 0cec: sipush 29931
      // 0cef: ldc2_w 3299495310994651235
      // 0cf2: lload 2
      // 0cf3: lxor
      // 0cf4: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf9: sipush 5747
      // 0cfc: ldc2_w 6273252248444459723
      // 0cff: lload 2
      // 0d00: lxor
      // 0d01: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d06: iastore
      // 0d07: ldc2_w 7617759929448605228
      // 0d0a: lload 2
      // 0d0b: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d10: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 0d13: putfield a/hS.l La/bZ;
      // 0d16: aload 0
      // 0d17: new a/ri
      // 0d1a: dup
      // 0d1b: aload 0
      // 0d1c: getfield a/hS.l La/bZ;
      // 0d1f: sipush 10954
      // 0d22: ldc2_w 2639526756186449498
      // 0d25: lload 2
      // 0d26: lxor
      // 0d27: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2c: newarray 10
      // 0d2e: dup
      // 0d2f: bipush 0
      // 0d30: sipush 2065
      // 0d33: ldc2_w 1957860002407138488
      // 0d36: lload 2
      // 0d37: lxor
      // 0d38: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3d: iastore
      // 0d3e: dup
      // 0d3f: bipush 1
      // 0d40: sipush 26634
      // 0d43: ldc2_w 7333289907497641127
      // 0d46: lload 2
      // 0d47: lxor
      // 0d48: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4d: iastore
      // 0d4e: dup
      // 0d4f: bipush 2
      // 0d50: sipush 27102
      // 0d53: ldc2_w 6661839508334159213
      // 0d56: lload 2
      // 0d57: lxor
      // 0d58: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5d: iastore
      // 0d5e: dup
      // 0d5f: bipush 3
      // 0d60: sipush 13064
      // 0d63: ldc2_w 6433703643012923279
      // 0d66: lload 2
      // 0d67: lxor
      // 0d68: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6d: iastore
      // 0d6e: dup
      // 0d6f: bipush 4
      // 0d70: sipush 21111
      // 0d73: ldc2_w 1337632677280554693
      // 0d76: lload 2
      // 0d77: lxor
      // 0d78: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7d: iastore
      // 0d7e: dup
      // 0d7f: bipush 5
      // 0d80: sipush 13064
      // 0d83: ldc2_w 6433703643012923279
      // 0d86: lload 2
      // 0d87: lxor
      // 0d88: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8d: iastore
      // 0d8e: dup
      // 0d8f: sipush 30459
      // 0d92: ldc2_w 7102457236838759033
      // 0d95: lload 2
      // 0d96: lxor
      // 0d97: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9c: sipush 20667
      // 0d9f: ldc2_w 2268673276754697251
      // 0da2: lload 2
      // 0da3: lxor
      // 0da4: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da9: iastore
      // 0daa: ldc2_w 7617759929448605228
      // 0dad: lload 2
      // 0dae: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db3: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0db6: ldc2_w 7602872247087527419
      // 0db9: lload 2
      // 0dba: invokedynamic Û (Ljava/lang/Object;JJ)La/ri; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dbf: putfield a/hS.E La/ri;
      // 0dc2: aload 0
      // 0dc3: new a/ri
      // 0dc6: dup
      // 0dc7: aload 0
      // 0dc8: getfield a/hS.l La/bZ;
      // 0dcb: sipush 19071
      // 0dce: ldc2_w 2341387943896614654
      // 0dd1: lload 2
      // 0dd2: lxor
      // 0dd3: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd8: newarray 10
      // 0dda: dup
      // 0ddb: bipush 0
      // 0ddc: sipush 6234
      // 0ddf: ldc2_w 92601768796837093
      // 0de2: lload 2
      // 0de3: lxor
      // 0de4: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de9: iastore
      // 0dea: dup
      // 0deb: bipush 1
      // 0dec: sipush 12701
      // 0def: ldc2_w 8744683087788768535
      // 0df2: lload 2
      // 0df3: lxor
      // 0df4: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df9: iastore
      // 0dfa: dup
      // 0dfb: bipush 2
      // 0dfc: sipush 5747
      // 0dff: ldc2_w 6273252248444459723
      // 0e02: lload 2
      // 0e03: lxor
      // 0e04: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e09: iastore
      // 0e0a: dup
      // 0e0b: bipush 3
      // 0e0c: sipush 20667
      // 0e0f: ldc2_w 2268673276754697251
      // 0e12: lload 2
      // 0e13: lxor
      // 0e14: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e19: iastore
      // 0e1a: dup
      // 0e1b: bipush 4
      // 0e1c: sipush 13863
      // 0e1f: ldc2_w 5823374071653890745
      // 0e22: lload 2
      // 0e23: lxor
      // 0e24: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e29: iastore
      // 0e2a: dup
      // 0e2b: bipush 5
      // 0e2c: sipush 21111
      // 0e2f: ldc2_w 1337632677280554693
      // 0e32: lload 2
      // 0e33: lxor
      // 0e34: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e39: iastore
      // 0e3a: dup
      // 0e3b: sipush 30459
      // 0e3e: ldc2_w 7102457236838759033
      // 0e41: lload 2
      // 0e42: lxor
      // 0e43: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e48: sipush 13064
      // 0e4b: ldc2_w 6433703643012923279
      // 0e4e: lload 2
      // 0e4f: lxor
      // 0e50: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e55: iastore
      // 0e56: dup
      // 0e57: sipush 10954
      // 0e5a: ldc2_w 2639526756186449498
      // 0e5d: lload 2
      // 0e5e: lxor
      // 0e5f: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e64: sipush 20667
      // 0e67: ldc2_w 2268673276754697251
      // 0e6a: lload 2
      // 0e6b: lxor
      // 0e6c: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e71: iastore
      // 0e72: ldc2_w 7617759929448605228
      // 0e75: lload 2
      // 0e76: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7b: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0e7e: putfield a/hS.D La/ri;
      // 0e81: aload 0
      // 0e82: new a/bZ
      // 0e85: dup
      // 0e86: aload 0
      // 0e87: sipush 9991
      // 0e8a: ldc2_w 2888218384174345147
      // 0e8d: lload 2
      // 0e8e: lxor
      // 0e8f: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e94: newarray 10
      // 0e96: dup
      // 0e97: bipush 0
      // 0e98: sipush 27601
      // 0e9b: ldc2_w 7211128398342367069
      // 0e9e: lload 2
      // 0e9f: lxor
      // 0ea0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea5: iastore
      // 0ea6: dup
      // 0ea7: bipush 1
      // 0ea8: sipush 26634
      // 0eab: ldc2_w 7333289907497641127
      // 0eae: lload 2
      // 0eaf: lxor
      // 0eb0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb5: iastore
      // 0eb6: dup
      // 0eb7: bipush 2
      // 0eb8: sipush 13101
      // 0ebb: ldc2_w 5471381352901541819
      // 0ebe: lload 2
      // 0ebf: lxor
      // 0ec0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec5: iastore
      // 0ec6: dup
      // 0ec7: bipush 3
      // 0ec8: bipush 37
      // 0eca: ldc2_w 678039755108699265
      // 0ecd: lload 2
      // 0ece: lxor
      // 0ecf: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed4: iastore
      // 0ed5: dup
      // 0ed6: bipush 4
      // 0ed7: sipush 21111
      // 0eda: ldc2_w 1337632677280554693
      // 0edd: lload 2
      // 0ede: lxor
      // 0edf: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee4: iastore
      // 0ee5: dup
      // 0ee6: bipush 5
      // 0ee7: sipush 1965
      // 0eea: ldc2_w 5871621862207834909
      // 0eed: lload 2
      // 0eee: lxor
      // 0eef: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef4: iastore
      // 0ef5: dup
      // 0ef6: sipush 30459
      // 0ef9: ldc2_w 7102457236838759033
      // 0efc: lload 2
      // 0efd: lxor
      // 0efe: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f03: sipush 20984
      // 0f06: ldc2_w 7176659366780869966
      // 0f09: lload 2
      // 0f0a: lxor
      // 0f0b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f10: iastore
      // 0f11: dup
      // 0f12: sipush 10954
      // 0f15: ldc2_w 2639526756186449498
      // 0f18: lload 2
      // 0f19: lxor
      // 0f1a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1f: sipush 9951
      // 0f22: ldc2_w 733728789625989747
      // 0f25: lload 2
      // 0f26: lxor
      // 0f27: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2c: iastore
      // 0f2d: dup
      // 0f2e: sipush 19071
      // 0f31: ldc2_w 2341387943896614654
      // 0f34: lload 2
      // 0f35: lxor
      // 0f36: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3b: sipush 20667
      // 0f3e: ldc2_w 2268673276754697251
      // 0f41: lload 2
      // 0f42: lxor
      // 0f43: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f48: iastore
      // 0f49: dup
      // 0f4a: sipush 3272
      // 0f4d: ldc2_w 2934296810579869821
      // 0f50: lload 2
      // 0f51: lxor
      // 0f52: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f57: sipush 1965
      // 0f5a: ldc2_w 5871621862207834909
      // 0f5d: lload 2
      // 0f5e: lxor
      // 0f5f: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f64: iastore
      // 0f65: dup
      // 0f66: sipush 29931
      // 0f69: ldc2_w 3299495310994651235
      // 0f6c: lload 2
      // 0f6d: lxor
      // 0f6e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f73: sipush 27601
      // 0f76: ldc2_w 7211128398342367069
      // 0f79: lload 2
      // 0f7a: lxor
      // 0f7b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f80: iastore
      // 0f81: dup
      // 0f82: sipush 16048
      // 0f85: ldc2_w 4574463503778411051
      // 0f88: lload 2
      // 0f89: lxor
      // 0f8a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8f: sipush 27102
      // 0f92: ldc2_w 6661839508334159213
      // 0f95: lload 2
      // 0f96: lxor
      // 0f97: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9c: iastore
      // 0f9d: dup
      // 0f9e: sipush 12731
      // 0fa1: ldc2_w 5329715920468081970
      // 0fa4: lload 2
      // 0fa5: lxor
      // 0fa6: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fab: sipush 9951
      // 0fae: ldc2_w 733728789625989747
      // 0fb1: lload 2
      // 0fb2: lxor
      // 0fb3: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb8: iastore
      // 0fb9: dup
      // 0fba: sipush 11630
      // 0fbd: ldc2_w 5994882195461071321
      // 0fc0: lload 2
      // 0fc1: lxor
      // 0fc2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc7: sipush 27603
      // 0fca: ldc2_w 422582589127927646
      // 0fcd: lload 2
      // 0fce: lxor
      // 0fcf: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd4: iastore
      // 0fd5: dup
      // 0fd6: sipush 12516
      // 0fd9: ldc2_w 7027524531689127005
      // 0fdc: lload 2
      // 0fdd: lxor
      // 0fde: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe3: sipush 20667
      // 0fe6: ldc2_w 2268673276754697251
      // 0fe9: lload 2
      // 0fea: lxor
      // 0feb: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff0: iastore
      // 0ff1: ldc2_w 7617759929448605228
      // 0ff4: lload 2
      // 0ff5: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ffa: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 0ffd: putfield a/hS.z La/bZ;
      // 1000: aload 0
      // 1001: new a/ri
      // 1004: dup
      // 1005: aload 0
      // 1006: getfield a/hS.z La/bZ;
      // 1009: sipush 10954
      // 100c: ldc2_w 2639526756186449498
      // 100f: lload 2
      // 1010: lxor
      // 1011: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1016: newarray 10
      // 1018: dup
      // 1019: bipush 0
      // 101a: sipush 2065
      // 101d: ldc2_w 1957860002407138488
      // 1020: lload 2
      // 1021: lxor
      // 1022: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1027: iastore
      // 1028: dup
      // 1029: bipush 1
      // 102a: sipush 26634
      // 102d: ldc2_w 7333289907497641127
      // 1030: lload 2
      // 1031: lxor
      // 1032: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1037: iastore
      // 1038: dup
      // 1039: bipush 2
      // 103a: sipush 27102
      // 103d: ldc2_w 6661839508334159213
      // 1040: lload 2
      // 1041: lxor
      // 1042: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1047: iastore
      // 1048: dup
      // 1049: bipush 3
      // 104a: sipush 13064
      // 104d: ldc2_w 6433703643012923279
      // 1050: lload 2
      // 1051: lxor
      // 1052: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1057: iastore
      // 1058: dup
      // 1059: bipush 4
      // 105a: sipush 21111
      // 105d: ldc2_w 1337632677280554693
      // 1060: lload 2
      // 1061: lxor
      // 1062: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1067: iastore
      // 1068: dup
      // 1069: bipush 5
      // 106a: sipush 13064
      // 106d: ldc2_w 6433703643012923279
      // 1070: lload 2
      // 1071: lxor
      // 1072: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1077: iastore
      // 1078: dup
      // 1079: sipush 30459
      // 107c: ldc2_w 7102457236838759033
      // 107f: lload 2
      // 1080: lxor
      // 1081: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1086: sipush 20667
      // 1089: ldc2_w 2268673276754697251
      // 108c: lload 2
      // 108d: lxor
      // 108e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1093: iastore
      // 1094: ldc2_w 7617759929448605228
      // 1097: lload 2
      // 1098: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109d: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 10a0: ldc2_w 7602872247087527419
      // 10a3: lload 2
      // 10a4: invokedynamic Û (Ljava/lang/Object;JJ)La/ri; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a9: putfield a/hS.k La/ri;
      // 10ac: aload 0
      // 10ad: new a/ri
      // 10b0: dup
      // 10b1: aload 0
      // 10b2: getfield a/hS.z La/bZ;
      // 10b5: sipush 30459
      // 10b8: ldc2_w 7102457236838759033
      // 10bb: lload 2
      // 10bc: lxor
      // 10bd: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c2: newarray 10
      // 10c4: dup
      // 10c5: bipush 0
      // 10c6: sipush 31669
      // 10c9: ldc2_w 9198043995328427805
      // 10cc: lload 2
      // 10cd: lxor
      // 10ce: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d3: iastore
      // 10d4: dup
      // 10d5: bipush 1
      // 10d6: sipush 13101
      // 10d9: ldc2_w 5471381352901541819
      // 10dc: lload 2
      // 10dd: lxor
      // 10de: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e3: iastore
      // 10e4: dup
      // 10e5: bipush 2
      // 10e6: sipush 27603
      // 10e9: ldc2_w 422582589127927646
      // 10ec: lload 2
      // 10ed: lxor
      // 10ee: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f3: iastore
      // 10f4: dup
      // 10f5: bipush 3
      // 10f6: sipush 26968
      // 10f9: ldc2_w 7487037005592864242
      // 10fc: lload 2
      // 10fd: lxor
      // 10fe: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1103: iastore
      // 1104: dup
      // 1105: bipush 4
      // 1106: sipush 27102
      // 1109: ldc2_w 6661839508334159213
      // 110c: lload 2
      // 110d: lxor
      // 110e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1113: iastore
      // 1114: dup
      // 1115: bipush 5
      // 1116: sipush 17761
      // 1119: ldc2_w 3697283011490023905
      // 111c: lload 2
      // 111d: lxor
      // 111e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1123: iastore
      // 1124: ldc2_w 7617759929448605228
      // 1127: lload 2
      // 1128: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112d: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 1130: putfield a/hS.d La/ri;
      // 1133: aload 0
      // 1134: new a/bZ
      // 1137: dup
      // 1138: aload 0
      // 1139: sipush 11630
      // 113c: ldc2_w 5994882195461071321
      // 113f: lload 2
      // 1140: lxor
      // 1141: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1146: newarray 10
      // 1148: dup
      // 1149: bipush 0
      // 114a: sipush 2031
      // 114d: ldc2_w 3047234872284597106
      // 1150: lload 2
      // 1151: lxor
      // 1152: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1157: iastore
      // 1158: dup
      // 1159: bipush 1
      // 115a: sipush 27603
      // 115d: ldc2_w 422582589127927646
      // 1160: lload 2
      // 1161: lxor
      // 1162: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1167: iastore
      // 1168: dup
      // 1169: bipush 2
      // 116a: sipush 20667
      // 116d: ldc2_w 2268673276754697251
      // 1170: lload 2
      // 1171: lxor
      // 1172: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1177: iastore
      // 1178: dup
      // 1179: bipush 3
      // 117a: sipush 21111
      // 117d: ldc2_w 1337632677280554693
      // 1180: lload 2
      // 1181: lxor
      // 1182: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1187: iastore
      // 1188: dup
      // 1189: bipush 4
      // 118a: sipush 5747
      // 118d: ldc2_w 6273252248444459723
      // 1190: lload 2
      // 1191: lxor
      // 1192: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1197: iastore
      // 1198: dup
      // 1199: bipush 5
      // 119a: sipush 13101
      // 119d: ldc2_w 5471381352901541819
      // 11a0: lload 2
      // 11a1: lxor
      // 11a2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a7: iastore
      // 11a8: dup
      // 11a9: sipush 30459
      // 11ac: ldc2_w 7102457236838759033
      // 11af: lload 2
      // 11b0: lxor
      // 11b1: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b6: bipush 37
      // 11b8: ldc2_w 678039755108699265
      // 11bb: lload 2
      // 11bc: lxor
      // 11bd: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c2: iastore
      // 11c3: dup
      // 11c4: sipush 10954
      // 11c7: ldc2_w 2639526756186449498
      // 11ca: lload 2
      // 11cb: lxor
      // 11cc: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d1: sipush 20667
      // 11d4: ldc2_w 2268673276754697251
      // 11d7: lload 2
      // 11d8: lxor
      // 11d9: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11de: iastore
      // 11df: dup
      // 11e0: sipush 19071
      // 11e3: ldc2_w 2341387943896614654
      // 11e6: lload 2
      // 11e7: lxor
      // 11e8: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11ed: sipush 1965
      // 11f0: ldc2_w 5871621862207834909
      // 11f3: lload 2
      // 11f4: lxor
      // 11f5: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11fa: iastore
      // 11fb: dup
      // 11fc: sipush 3272
      // 11ff: ldc2_w 2934296810579869821
      // 1202: lload 2
      // 1203: lxor
      // 1204: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1209: sipush 21186
      // 120c: ldc2_w 217272194594414200
      // 120f: lload 2
      // 1210: lxor
      // 1211: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1216: iastore
      // 1217: dup
      // 1218: sipush 29931
      // 121b: ldc2_w 3299495310994651235
      // 121e: lload 2
      // 121f: lxor
      // 1220: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1225: sipush 27102
      // 1228: ldc2_w 6661839508334159213
      // 122b: lload 2
      // 122c: lxor
      // 122d: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1232: iastore
      // 1233: dup
      // 1234: sipush 16048
      // 1237: ldc2_w 4574463503778411051
      // 123a: lload 2
      // 123b: lxor
      // 123c: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1241: sipush 26968
      // 1244: ldc2_w 7487037005592864242
      // 1247: lload 2
      // 1248: lxor
      // 1249: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124e: iastore
      // 124f: dup
      // 1250: sipush 12731
      // 1253: ldc2_w 5329715920468081970
      // 1256: lload 2
      // 1257: lxor
      // 1258: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125d: sipush 21111
      // 1260: ldc2_w 1337632677280554693
      // 1263: lload 2
      // 1264: lxor
      // 1265: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126a: iastore
      // 126b: ldc2_w 7617759929448605228
      // 126e: lload 2
      // 126f: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1274: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 1277: putfield a/hS.u La/bZ;
      // 127a: aload 0
      // 127b: new a/ri
      // 127e: dup
      // 127f: aload 0
      // 1280: getfield a/hS.u La/bZ;
      // 1283: bipush 5
      // 1284: newarray 10
      // 1286: dup
      // 1287: bipush 0
      // 1288: sipush 20667
      // 128b: ldc2_w 2882178782109637685
      // 128e: lload 2
      // 128f: lxor
      // 1290: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1295: iastore
      // 1296: dup
      // 1297: bipush 1
      // 1298: sipush 13101
      // 129b: ldc2_w 5471381352901541819
      // 129e: lload 2
      // 129f: lxor
      // 12a0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a5: iastore
      // 12a6: dup
      // 12a7: bipush 2
      // 12a8: sipush 26634
      // 12ab: ldc2_w 7333289907497641127
      // 12ae: lload 2
      // 12af: lxor
      // 12b0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b5: iastore
      // 12b6: dup
      // 12b7: bipush 3
      // 12b8: sipush 26634
      // 12bb: ldc2_w 7333289907497641127
      // 12be: lload 2
      // 12bf: lxor
      // 12c0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c5: iastore
      // 12c6: dup
      // 12c7: bipush 4
      // 12c8: sipush 13064
      // 12cb: ldc2_w 6433703643012923279
      // 12ce: lload 2
      // 12cf: lxor
      // 12d0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d5: iastore
      // 12d6: ldc2_w 7617759929448605228
      // 12d9: lload 2
      // 12da: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12df: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 12e2: putfield a/hS.R La/ri;
      // 12e5: aload 0
      // 12e6: new a/ri
      // 12e9: dup
      // 12ea: aload 0
      // 12eb: getfield a/hS.u La/bZ;
      // 12ee: bipush 5
      // 12ef: newarray 10
      // 12f1: dup
      // 12f2: bipush 0
      // 12f3: sipush 8759
      // 12f6: ldc2_w 95406201274560140
      // 12f9: lload 2
      // 12fa: lxor
      // 12fb: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1300: iastore
      // 1301: dup
      // 1302: bipush 1
      // 1303: sipush 21111
      // 1306: ldc2_w 1337632677280554693
      // 1309: lload 2
      // 130a: lxor
      // 130b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1310: iastore
      // 1311: dup
      // 1312: bipush 2
      // 1313: sipush 4153
      // 1316: ldc2_w 4924532541175094444
      // 1319: lload 2
      // 131a: lxor
      // 131b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1320: iastore
      // 1321: dup
      // 1322: bipush 3
      // 1323: sipush 9951
      // 1326: ldc2_w 733728789625989747
      // 1329: lload 2
      // 132a: lxor
      // 132b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1330: iastore
      // 1331: dup
      // 1332: bipush 4
      // 1333: sipush 20667
      // 1336: ldc2_w 2268673276754697251
      // 1339: lload 2
      // 133a: lxor
      // 133b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1340: iastore
      // 1341: ldc2_w 7617759929448605228
      // 1344: lload 2
      // 1345: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134a: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 134d: putfield a/hS.b La/ri;
      // 1350: aload 0
      // 1351: new a/ri
      // 1354: dup
      // 1355: aload 0
      // 1356: getfield a/hS.u La/bZ;
      // 1359: bipush 3
      // 135a: newarray 10
      // 135c: dup
      // 135d: bipush 0
      // 135e: sipush 13939
      // 1361: ldc2_w 8817274142765939428
      // 1364: lload 2
      // 1365: lxor
      // 1366: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136b: iastore
      // 136c: dup
      // 136d: bipush 1
      // 136e: sipush 9951
      // 1371: ldc2_w 733728789625989747
      // 1374: lload 2
      // 1375: lxor
      // 1376: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137b: iastore
      // 137c: dup
      // 137d: bipush 2
      // 137e: sipush 5747
      // 1381: ldc2_w 6273252248444459723
      // 1384: lload 2
      // 1385: lxor
      // 1386: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138b: iastore
      // 138c: ldc2_w 7617759929448605228
      // 138f: lload 2
      // 1390: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1395: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 1398: putfield a/hS.X La/ri;
      // 139b: aload 0
      // 139c: new a/bu
      // 139f: dup
      // 13a0: aload 0
      // 13a1: sipush 12516
      // 13a4: ldc2_w 7027524531689127005
      // 13a7: lload 2
      // 13a8: lxor
      // 13a9: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13ae: newarray 10
      // 13b0: dup
      // 13b1: bipush 0
      // 13b2: sipush 6649
      // 13b5: ldc2_w 4520417979265668447
      // 13b8: lload 2
      // 13b9: lxor
      // 13ba: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13bf: iastore
      // 13c0: dup
      // 13c1: bipush 1
      // 13c2: sipush 13101
      // 13c5: ldc2_w 5471381352901541819
      // 13c8: lload 2
      // 13c9: lxor
      // 13ca: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13cf: iastore
      // 13d0: dup
      // 13d1: bipush 2
      // 13d2: sipush 5747
      // 13d5: ldc2_w 6273252248444459723
      // 13d8: lload 2
      // 13d9: lxor
      // 13da: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13df: iastore
      // 13e0: dup
      // 13e1: bipush 3
      // 13e2: sipush 4153
      // 13e5: ldc2_w 4924532541175094444
      // 13e8: lload 2
      // 13e9: lxor
      // 13ea: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13ef: iastore
      // 13f0: dup
      // 13f1: bipush 4
      // 13f2: sipush 21111
      // 13f5: ldc2_w 1337632677280554693
      // 13f8: lload 2
      // 13f9: lxor
      // 13fa: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13ff: iastore
      // 1400: dup
      // 1401: bipush 5
      // 1402: sipush 20667
      // 1405: ldc2_w 2268673276754697251
      // 1408: lload 2
      // 1409: lxor
      // 140a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140f: iastore
      // 1410: dup
      // 1411: sipush 30459
      // 1414: ldc2_w 7102457236838759033
      // 1417: lload 2
      // 1418: lxor
      // 1419: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141e: sipush 1965
      // 1421: ldc2_w 5871621862207834909
      // 1424: lload 2
      // 1425: lxor
      // 1426: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142b: iastore
      // 142c: dup
      // 142d: sipush 10954
      // 1430: ldc2_w 2639526756186449498
      // 1433: lload 2
      // 1434: lxor
      // 1435: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143a: sipush 7359
      // 143d: ldc2_w 2483509388914479164
      // 1440: lload 2
      // 1441: lxor
      // 1442: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1447: iastore
      // 1448: dup
      // 1449: sipush 19071
      // 144c: ldc2_w 2341387943896614654
      // 144f: lload 2
      // 1450: lxor
      // 1451: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1456: sipush 8025
      // 1459: ldc2_w 4212219075525792759
      // 145c: lload 2
      // 145d: lxor
      // 145e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1463: iastore
      // 1464: dup
      // 1465: sipush 3272
      // 1468: ldc2_w 2934296810579869821
      // 146b: lload 2
      // 146c: lxor
      // 146d: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1472: sipush 20667
      // 1475: ldc2_w 2268673276754697251
      // 1478: lload 2
      // 1479: lxor
      // 147a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147f: iastore
      // 1480: dup
      // 1481: sipush 29931
      // 1484: ldc2_w 3299495310994651235
      // 1487: lload 2
      // 1488: lxor
      // 1489: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148e: sipush 9951
      // 1491: ldc2_w 733728789625989747
      // 1494: lload 2
      // 1495: lxor
      // 1496: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149b: iastore
      // 149c: dup
      // 149d: sipush 16048
      // 14a0: ldc2_w 4574463503778411051
      // 14a3: lload 2
      // 14a4: lxor
      // 14a5: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14aa: sipush 27102
      // 14ad: ldc2_w 6661839508334159213
      // 14b0: lload 2
      // 14b1: lxor
      // 14b2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b7: iastore
      // 14b8: dup
      // 14b9: sipush 12731
      // 14bc: ldc2_w 5329715920468081970
      // 14bf: lload 2
      // 14c0: lxor
      // 14c1: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c6: sipush 27603
      // 14c9: ldc2_w 422582589127927646
      // 14cc: lload 2
      // 14cd: lxor
      // 14ce: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d3: iastore
      // 14d4: dup
      // 14d5: sipush 11630
      // 14d8: ldc2_w 5994882195461071321
      // 14db: lload 2
      // 14dc: lxor
      // 14dd: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e2: sipush 13064
      // 14e5: ldc2_w 6433703643012923279
      // 14e8: lload 2
      // 14e9: lxor
      // 14ea: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14ef: iastore
      // 14f0: ldc2_w 7617759929448605228
      // 14f3: lload 2
      // 14f4: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f9: invokespecial a/bu.<init> (La/xr;La/N9;)V
      // 14fc: putfield a/hS.N La/bu;
      // 14ff: istore 4
      // 1501: aload 0
      // 1502: new a/rR
      // 1505: dup
      // 1506: aload 0
      // 1507: getfield a/hS.N La/bu;
      // 150a: sipush 4038
      // 150d: ldc2_w 4935243789272204098
      // 1510: lload 2
      // 1511: lxor
      // 1512: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1517: newarray 10
      // 1519: dup
      // 151a: bipush 0
      // 151b: sipush 2031
      // 151e: ldc2_w 3047234872284597106
      // 1521: lload 2
      // 1522: lxor
      // 1523: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1528: iastore
      // 1529: dup
      // 152a: bipush 1
      // 152b: sipush 27603
      // 152e: ldc2_w 422582589127927646
      // 1531: lload 2
      // 1532: lxor
      // 1533: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1538: iastore
      // 1539: dup
      // 153a: bipush 2
      // 153b: bipush 37
      // 153d: ldc2_w 678039755108699265
      // 1540: lload 2
      // 1541: lxor
      // 1542: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1547: iastore
      // 1548: dup
      // 1549: bipush 3
      // 154a: sipush 26634
      // 154d: ldc2_w 7333289907497641127
      // 1550: lload 2
      // 1551: lxor
      // 1552: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1557: iastore
      // 1558: dup
      // 1559: bipush 4
      // 155a: sipush 12701
      // 155d: ldc2_w 8744683087788768535
      // 1560: lload 2
      // 1561: lxor
      // 1562: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1567: iastore
      // 1568: dup
      // 1569: bipush 5
      // 156a: sipush 26968
      // 156d: ldc2_w 7487037005592864242
      // 1570: lload 2
      // 1571: lxor
      // 1572: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1577: iastore
      // 1578: dup
      // 1579: sipush 30459
      // 157c: ldc2_w 7102457236838759033
      // 157f: lload 2
      // 1580: lxor
      // 1581: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1586: sipush 21111
      // 1589: ldc2_w 1337632677280554693
      // 158c: lload 2
      // 158d: lxor
      // 158e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1593: iastore
      // 1594: dup
      // 1595: sipush 10954
      // 1598: ldc2_w 2639526756186449498
      // 159b: lload 2
      // 159c: lxor
      // 159d: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a2: sipush 1965
      // 15a5: ldc2_w 5871621862207834909
      // 15a8: lload 2
      // 15a9: lxor
      // 15aa: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15af: iastore
      // 15b0: dup
      // 15b1: sipush 19071
      // 15b4: ldc2_w 2341387943896614654
      // 15b7: lload 2
      // 15b8: lxor
      // 15b9: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15be: sipush 2031
      // 15c1: ldc2_w 3047234872284597106
      // 15c4: lload 2
      // 15c5: lxor
      // 15c6: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15cb: iastore
      // 15cc: dup
      // 15cd: sipush 3272
      // 15d0: ldc2_w 2934296810579869821
      // 15d3: lload 2
      // 15d4: lxor
      // 15d5: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15da: sipush 27603
      // 15dd: ldc2_w 422582589127927646
      // 15e0: lload 2
      // 15e1: lxor
      // 15e2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e7: iastore
      // 15e8: dup
      // 15e9: sipush 29931
      // 15ec: ldc2_w 3299495310994651235
      // 15ef: lload 2
      // 15f0: lxor
      // 15f1: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f6: sipush 20487
      // 15f9: ldc2_w 7538900228777778334
      // 15fc: lload 2
      // 15fd: lxor
      // 15fe: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1603: iastore
      // 1604: dup
      // 1605: sipush 16048
      // 1608: ldc2_w 4574463503778411051
      // 160b: lload 2
      // 160c: lxor
      // 160d: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1612: sipush 9951
      // 1615: ldc2_w 733728789625989747
      // 1618: lload 2
      // 1619: lxor
      // 161a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161f: iastore
      // 1620: dup
      // 1621: sipush 12731
      // 1624: ldc2_w 5329715920468081970
      // 1627: lload 2
      // 1628: lxor
      // 1629: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162e: sipush 13064
      // 1631: ldc2_w 6433703643012923279
      // 1634: lload 2
      // 1635: lxor
      // 1636: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163b: iastore
      // 163c: dup
      // 163d: sipush 11630
      // 1640: ldc2_w 5994882195461071321
      // 1643: lload 2
      // 1644: lxor
      // 1645: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164a: sipush 9951
      // 164d: ldc2_w 733728789625989747
      // 1650: lload 2
      // 1651: lxor
      // 1652: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1657: iastore
      // 1658: dup
      // 1659: sipush 12516
      // 165c: ldc2_w 7027524531689127005
      // 165f: lload 2
      // 1660: lxor
      // 1661: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1666: sipush 24006
      // 1669: ldc2_w 1820468256969953641
      // 166c: lload 2
      // 166d: lxor
      // 166e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1673: iastore
      // 1674: dup
      // 1675: sipush 9991
      // 1678: ldc2_w 2888218384174345147
      // 167b: lload 2
      // 167c: lxor
      // 167d: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1682: sipush 26634
      // 1685: ldc2_w 7333289907497641127
      // 1688: lload 2
      // 1689: lxor
      // 168a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168f: iastore
      // 1690: dup
      // 1691: sipush 6602
      // 1694: ldc2_w 3677674152847332677
      // 1697: lload 2
      // 1698: lxor
      // 1699: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169e: sipush 21111
      // 16a1: ldc2_w 1337632677280554693
      // 16a4: lload 2
      // 16a5: lxor
      // 16a6: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16ab: iastore
      // 16ac: dup
      // 16ad: sipush 25690
      // 16b0: ldc2_w 2296565627288103143
      // 16b3: lload 2
      // 16b4: lxor
      // 16b5: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16ba: sipush 13064
      // 16bd: ldc2_w 6433703643012923279
      // 16c0: lload 2
      // 16c1: lxor
      // 16c2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c7: iastore
      // 16c8: ldc2_w 7617759929448605228
      // 16cb: lload 2
      // 16cc: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d1: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 16d4: putfield a/hS.O La/rR;
      // 16d7: aload 0
      // 16d8: new a/rR
      // 16db: dup
      // 16dc: aload 0
      // 16dd: getfield a/hS.N La/bu;
      // 16e0: sipush 12516
      // 16e3: ldc2_w 7027524531689127005
      // 16e6: lload 2
      // 16e7: lxor
      // 16e8: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16ed: newarray 10
      // 16ef: dup
      // 16f0: bipush 0
      // 16f1: sipush 2031
      // 16f4: ldc2_w 3047234872284597106
      // 16f7: lload 2
      // 16f8: lxor
      // 16f9: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16fe: iastore
      // 16ff: dup
      // 1700: bipush 1
      // 1701: sipush 4153
      // 1704: ldc2_w 4924532541175094444
      // 1707: lload 2
      // 1708: lxor
      // 1709: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170e: iastore
      // 170f: dup
      // 1710: bipush 2
      // 1711: sipush 27603
      // 1714: ldc2_w 422582589127927646
      // 1717: lload 2
      // 1718: lxor
      // 1719: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171e: iastore
      // 171f: dup
      // 1720: bipush 3
      // 1721: sipush 27102
      // 1724: ldc2_w 6661839508334159213
      // 1727: lload 2
      // 1728: lxor
      // 1729: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172e: iastore
      // 172f: dup
      // 1730: bipush 4
      // 1731: sipush 5747
      // 1734: ldc2_w 6273252248444459723
      // 1737: lload 2
      // 1738: lxor
      // 1739: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173e: iastore
      // 173f: dup
      // 1740: bipush 5
      // 1741: sipush 21111
      // 1744: ldc2_w 1337632677280554693
      // 1747: lload 2
      // 1748: lxor
      // 1749: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174e: iastore
      // 174f: dup
      // 1750: sipush 30459
      // 1753: ldc2_w 7102457236838759033
      // 1756: lload 2
      // 1757: lxor
      // 1758: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175d: sipush 1965
      // 1760: ldc2_w 5871621862207834909
      // 1763: lload 2
      // 1764: lxor
      // 1765: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176a: iastore
      // 176b: dup
      // 176c: sipush 10954
      // 176f: ldc2_w 2639526756186449498
      // 1772: lload 2
      // 1773: lxor
      // 1774: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1779: sipush 6234
      // 177c: ldc2_w 92601768796837093
      // 177f: lload 2
      // 1780: lxor
      // 1781: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1786: iastore
      // 1787: dup
      // 1788: sipush 19071
      // 178b: ldc2_w 2341387943896614654
      // 178e: lload 2
      // 178f: lxor
      // 1790: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1795: sipush 5747
      // 1798: ldc2_w 6273252248444459723
      // 179b: lload 2
      // 179c: lxor
      // 179d: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a2: iastore
      // 17a3: dup
      // 17a4: sipush 3272
      // 17a7: ldc2_w 2934296810579869821
      // 17aa: lload 2
      // 17ab: lxor
      // 17ac: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b1: sipush 9951
      // 17b4: ldc2_w 733728789625989747
      // 17b7: lload 2
      // 17b8: lxor
      // 17b9: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17be: iastore
      // 17bf: dup
      // 17c0: sipush 29931
      // 17c3: ldc2_w 3299495310994651235
      // 17c6: lload 2
      // 17c7: lxor
      // 17c8: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17cd: sipush 21111
      // 17d0: ldc2_w 1337632677280554693
      // 17d3: lload 2
      // 17d4: lxor
      // 17d5: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17da: iastore
      // 17db: dup
      // 17dc: sipush 16048
      // 17df: ldc2_w 4574463503778411051
      // 17e2: lload 2
      // 17e3: lxor
      // 17e4: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e9: sipush 27603
      // 17ec: ldc2_w 422582589127927646
      // 17ef: lload 2
      // 17f0: lxor
      // 17f1: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f6: iastore
      // 17f7: dup
      // 17f8: sipush 12731
      // 17fb: ldc2_w 5329715920468081970
      // 17fe: lload 2
      // 17ff: lxor
      // 1800: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1805: sipush 26968
      // 1808: ldc2_w 7487037005592864242
      // 180b: lload 2
      // 180c: lxor
      // 180d: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1812: iastore
      // 1813: dup
      // 1814: sipush 11630
      // 1817: ldc2_w 5994882195461071321
      // 181a: lload 2
      // 181b: lxor
      // 181c: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1821: sipush 13064
      // 1824: ldc2_w 6433703643012923279
      // 1827: lload 2
      // 1828: lxor
      // 1829: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182e: iastore
      // 182f: ldc2_w 7617759929448605228
      // 1832: lload 2
      // 1833: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1838: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 183b: putfield a/hS.L La/rR;
      // 183e: aload 0
      // 183f: new a/rR
      // 1842: dup
      // 1843: aload 0
      // 1844: getfield a/hS.N La/bu;
      // 1847: sipush 11630
      // 184a: ldc2_w 5994882195461071321
      // 184d: lload 2
      // 184e: lxor
      // 184f: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1854: newarray 10
      // 1856: dup
      // 1857: bipush 0
      // 1858: sipush 2031
      // 185b: ldc2_w 3047234872284597106
      // 185e: lload 2
      // 185f: lxor
      // 1860: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1865: iastore
      // 1866: dup
      // 1867: bipush 1
      // 1868: sipush 4153
      // 186b: ldc2_w 4924532541175094444
      // 186e: lload 2
      // 186f: lxor
      // 1870: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1875: iastore
      // 1876: dup
      // 1877: bipush 2
      // 1878: sipush 27603
      // 187b: ldc2_w 422582589127927646
      // 187e: lload 2
      // 187f: lxor
      // 1880: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1885: iastore
      // 1886: dup
      // 1887: bipush 3
      // 1888: sipush 27102
      // 188b: ldc2_w 6661839508334159213
      // 188e: lload 2
      // 188f: lxor
      // 1890: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1895: iastore
      // 1896: dup
      // 1897: bipush 4
      // 1898: sipush 5747
      // 189b: ldc2_w 6273252248444459723
      // 189e: lload 2
      // 189f: lxor
      // 18a0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a5: iastore
      // 18a6: dup
      // 18a7: bipush 5
      // 18a8: sipush 21111
      // 18ab: ldc2_w 1337632677280554693
      // 18ae: lload 2
      // 18af: lxor
      // 18b0: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b5: iastore
      // 18b6: dup
      // 18b7: sipush 30459
      // 18ba: ldc2_w 7102457236838759033
      // 18bd: lload 2
      // 18be: lxor
      // 18bf: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c4: sipush 1965
      // 18c7: ldc2_w 5871621862207834909
      // 18ca: lload 2
      // 18cb: lxor
      // 18cc: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d1: iastore
      // 18d2: dup
      // 18d3: sipush 10954
      // 18d6: ldc2_w 2639526756186449498
      // 18d9: lload 2
      // 18da: lxor
      // 18db: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e0: sipush 21186
      // 18e3: ldc2_w 217272194594414200
      // 18e6: lload 2
      // 18e7: lxor
      // 18e8: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18ed: iastore
      // 18ee: dup
      // 18ef: sipush 19071
      // 18f2: ldc2_w 2341387943896614654
      // 18f5: lload 2
      // 18f6: lxor
      // 18f7: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18fc: sipush 27102
      // 18ff: ldc2_w 6661839508334159213
      // 1902: lload 2
      // 1903: lxor
      // 1904: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1909: iastore
      // 190a: dup
      // 190b: sipush 3272
      // 190e: ldc2_w 2934296810579869821
      // 1911: lload 2
      // 1912: lxor
      // 1913: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1918: sipush 20487
      // 191b: ldc2_w 7538900228777778334
      // 191e: lload 2
      // 191f: lxor
      // 1920: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1925: iastore
      // 1926: dup
      // 1927: sipush 29931
      // 192a: ldc2_w 3299495310994651235
      // 192d: lload 2
      // 192e: lxor
      // 192f: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1934: sipush 9951
      // 1937: ldc2_w 733728789625989747
      // 193a: lload 2
      // 193b: lxor
      // 193c: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1941: iastore
      // 1942: dup
      // 1943: sipush 16048
      // 1946: ldc2_w 4574463503778411051
      // 1949: lload 2
      // 194a: lxor
      // 194b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1950: sipush 27603
      // 1953: ldc2_w 422582589127927646
      // 1956: lload 2
      // 1957: lxor
      // 1958: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195d: iastore
      // 195e: dup
      // 195f: sipush 12731
      // 1962: ldc2_w 5329715920468081970
      // 1965: lload 2
      // 1966: lxor
      // 1967: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196c: sipush 4153
      // 196f: ldc2_w 4924532541175094444
      // 1972: lload 2
      // 1973: lxor
      // 1974: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1979: iastore
      // 197a: ldc2_w 7617759929448605228
      // 197d: lload 2
      // 197e: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1983: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 1986: putfield a/hS.h La/rR;
      // 1989: aload 0
      // 198a: new a/AQ
      // 198d: dup
      // 198e: aload 0
      // 198f: sipush 25690
      // 1992: ldc2_w 2296565627288103143
      // 1995: lload 2
      // 1996: lxor
      // 1997: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199c: newarray 10
      // 199e: dup
      // 199f: bipush 0
      // 19a0: sipush 2065
      // 19a3: ldc2_w 1957860002407138488
      // 19a6: lload 2
      // 19a7: lxor
      // 19a8: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19ad: iastore
      // 19ae: dup
      // 19af: bipush 1
      // 19b0: sipush 13101
      // 19b3: ldc2_w 5471381352901541819
      // 19b6: lload 2
      // 19b7: lxor
      // 19b8: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19bd: iastore
      // 19be: dup
      // 19bf: bipush 2
      // 19c0: sipush 27603
      // 19c3: ldc2_w 422582589127927646
      // 19c6: lload 2
      // 19c7: lxor
      // 19c8: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19cd: iastore
      // 19ce: dup
      // 19cf: bipush 3
      // 19d0: bipush 37
      // 19d2: ldc2_w 678039755108699265
      // 19d5: lload 2
      // 19d6: lxor
      // 19d7: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19dc: iastore
      // 19dd: dup
      // 19de: bipush 4
      // 19df: sipush 21111
      // 19e2: ldc2_w 1337632677280554693
      // 19e5: lload 2
      // 19e6: lxor
      // 19e7: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19ec: iastore
      // 19ed: dup
      // 19ee: bipush 5
      // 19ef: sipush 26634
      // 19f2: ldc2_w 7333289907497641127
      // 19f5: lload 2
      // 19f6: lxor
      // 19f7: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19fc: iastore
      // 19fd: dup
      // 19fe: sipush 30459
      // 1a01: ldc2_w 7102457236838759033
      // 1a04: lload 2
      // 1a05: lxor
      // 1a06: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0b: sipush 1965
      // 1a0e: ldc2_w 5871621862207834909
      // 1a11: lload 2
      // 1a12: lxor
      // 1a13: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a18: iastore
      // 1a19: dup
      // 1a1a: sipush 10954
      // 1a1d: ldc2_w 2639526756186449498
      // 1a20: lload 2
      // 1a21: lxor
      // 1a22: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a27: sipush 2031
      // 1a2a: ldc2_w 3047234872284597106
      // 1a2d: lload 2
      // 1a2e: lxor
      // 1a2f: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a34: iastore
      // 1a35: dup
      // 1a36: sipush 19071
      // 1a39: ldc2_w 2341387943896614654
      // 1a3c: lload 2
      // 1a3d: lxor
      // 1a3e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a43: sipush 27603
      // 1a46: ldc2_w 422582589127927646
      // 1a49: lload 2
      // 1a4a: lxor
      // 1a4b: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a50: iastore
      // 1a51: dup
      // 1a52: sipush 3272
      // 1a55: ldc2_w 2934296810579869821
      // 1a58: lload 2
      // 1a59: lxor
      // 1a5a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5f: sipush 1965
      // 1a62: ldc2_w 5871621862207834909
      // 1a65: lload 2
      // 1a66: lxor
      // 1a67: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6c: iastore
      // 1a6d: dup
      // 1a6e: sipush 29931
      // 1a71: ldc2_w 3299495310994651235
      // 1a74: lload 2
      // 1a75: lxor
      // 1a76: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7b: sipush 19396
      // 1a7e: ldc2_w 536508508399732571
      // 1a81: lload 2
      // 1a82: lxor
      // 1a83: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a88: iastore
      // 1a89: dup
      // 1a8a: sipush 16048
      // 1a8d: ldc2_w 4574463503778411051
      // 1a90: lload 2
      // 1a91: lxor
      // 1a92: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a97: bipush 37
      // 1a99: ldc2_w 678039755108699265
      // 1a9c: lload 2
      // 1a9d: lxor
      // 1a9e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa3: iastore
      // 1aa4: dup
      // 1aa5: sipush 12731
      // 1aa8: ldc2_w 5329715920468081970
      // 1aab: lload 2
      // 1aac: lxor
      // 1aad: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab2: sipush 5747
      // 1ab5: ldc2_w 6273252248444459723
      // 1ab8: lload 2
      // 1ab9: lxor
      // 1aba: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1abf: iastore
      // 1ac0: dup
      // 1ac1: sipush 11630
      // 1ac4: ldc2_w 5994882195461071321
      // 1ac7: lload 2
      // 1ac8: lxor
      // 1ac9: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ace: sipush 21111
      // 1ad1: ldc2_w 1337632677280554693
      // 1ad4: lload 2
      // 1ad5: lxor
      // 1ad6: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1adb: iastore
      // 1adc: dup
      // 1add: sipush 12516
      // 1ae0: ldc2_w 7027524531689127005
      // 1ae3: lload 2
      // 1ae4: lxor
      // 1ae5: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aea: sipush 21111
      // 1aed: ldc2_w 1337632677280554693
      // 1af0: lload 2
      // 1af1: lxor
      // 1af2: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af7: iastore
      // 1af8: dup
      // 1af9: sipush 9991
      // 1afc: ldc2_w 2888218384174345147
      // 1aff: lload 2
      // 1b00: lxor
      // 1b01: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b06: sipush 27603
      // 1b09: ldc2_w 422582589127927646
      // 1b0c: lload 2
      // 1b0d: lxor
      // 1b0e: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b13: iastore
      // 1b14: dup
      // 1b15: sipush 6602
      // 1b18: ldc2_w 3677674152847332677
      // 1b1b: lload 2
      // 1b1c: lxor
      // 1b1d: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b22: sipush 13064
      // 1b25: ldc2_w 6433703643012923279
      // 1b28: lload 2
      // 1b29: lxor
      // 1b2a: invokedynamic l (IJ)I bsm=a/hS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2f: iastore
      // 1b30: ldc2_w 7617759929448605228
      // 1b33: lload 2
      // 1b34: invokedynamic M (Ljava/lang/Object;JJ)La/N9; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b39: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 1b3c: bipush 1
      // 1b3d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1b40: ldc2_w 7619244717823283190
      // 1b43: lload 2
      // 1b44: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b49: checkcast a/AQ
      // 1b4c: putfield a/hS.o La/AQ;
      // 1b4f: aload 0
      // 1b50: ldc2_w 7619402083414007359
      // 1b53: lload 2
      // 1b54: invokedynamic M (JJ)La/aZ; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b59: putfield a/hS.q La/aZ;
      // 1b5c: aload 0
      // 1b5d: new a/DJ
      // 1b60: dup
      // 1b61: invokespecial a/DJ.<init> ()V
      // 1b64: putfield a/hS.S La/DJ;
      // 1b67: aload 0
      // 1b68: getfield a/hS.F La/AG;
      // 1b6b: aload 0
      // 1b6c: getfield a/hS.v La/AQ;
      // 1b6f: dup
      // 1b70: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1b73: pop
      // 1b74: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 1b79: ldc2_w 7618087059800038786
      // 1b7c: lload 2
      // 1b7d: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b82: pop
      // 1b83: aload 0
      // 1b84: getfield a/hS.U La/AG;
      // 1b87: aload 0
      // 1b88: getfield a/hS.v La/AQ;
      // 1b8b: dup
      // 1b8c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1b8f: pop
      // 1b90: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 1b95: ldc2_w 7618087059800038786
      // 1b98: lload 2
      // 1b99: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9e: pop
      // 1b9f: aload 0
      // 1ba0: getfield a/hS.J La/AQ;
      // 1ba3: aload 0
      // 1ba4: getfield a/hS.v La/AQ;
      // 1ba7: dup
      // 1ba8: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1bab: pop
      // 1bac: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 1bb1: ldc2_w 7616856940806073343
      // 1bb4: lload 2
      // 1bb5: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bba: pop
      // 1bbb: iload 4
      // 1bbd: ifne 1bf1
      // 1bc0: ldc2_w 7619084116380653794
      // 1bc3: lload 2
      // 1bc4: invokedynamic M (JJ)Z bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc9: ifeq 1be7
      // 1bcc: goto 1bd9
      // 1bcf: ldc2_w 7618139526384748505
      // 1bd2: lload 2
      // 1bd3: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd8: athrow
      // 1bd9: bipush 0
      // 1bda: goto 1be8
      // 1bdd: ldc2_w 7618139526384748505
      // 1be0: lload 2
      // 1be1: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be6: athrow
      // 1be7: bipush 1
      // 1be8: ldc2_w 7616003819095868017
      // 1beb: lload 2
      // 1bec: invokedynamic M (ZJJ)V bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf1: return
      // try (2430 -> 3199): 3200 a/Pl
      // try (3195 -> 3206): 3206 a/Pl
   }

   @Override
   public native void W();

   @EventHandler(priority = Priority.LOWEST)
   public native void L(Y5 var1);

   private native boolean S(Object[] var1);

   private native void u(Object[] var1);

   private native boolean j(Object @Nullable [] var1);

   @Override
   public native @Nullable oD f(cC var1);

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hS.ab J
      // 003: ldc2_w 120939077153746
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -5045769580364228868
      // 00c: lload 4
      // 00e: invokedynamic M (JJ)I bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 6
      // 015: aload 0
      // 016: iload 6
      // 018: ifeq 063
      // 01b: ldc2_w -5046465857243790362
      // 01e: lload 4
      // 020: invokedynamic Û (Ljava/lang/Object;JJ)Z bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: ifne 042
      // 028: goto 036
      // 02b: ldc2_w -5044522628244416610
      // 02e: lload 4
      // 030: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: return
      // 037: ldc2_w -5044522628244416610
      // 03a: lload 4
      // 03c: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 0
      // 043: iload 6
      // 045: ifeq 07b
      // 048: getfield a/hS.v La/AQ;
      // 04b: ldc2_w -5045600904657344193
      // 04e: lload 4
      // 050: invokedynamic Û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: goto 063
      // 058: ldc2_w -5044522628244416610
      // 05b: lload 4
      // 05d: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: checkcast java/lang/Boolean
      // 066: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 069: ifeq 094
      // 06c: aload 0
      // 06d: goto 07b
      // 070: ldc2_w -5044522628244416610
      // 073: lload 4
      // 075: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: iload 6
      // 07d: ifeq 0a1
      // 080: invokevirtual a/hS.v ()Z
      // 083: ifne 0a0
      // 086: goto 094
      // 089: ldc2_w -5044522628244416610
      // 08c: lload 4
      // 08e: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: return
      // 095: ldc2_w -5044522628244416610
      // 098: lload 4
      // 09a: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: iload 6
      // 0a3: ifeq 0c7
      // 0a6: invokevirtual a/hS.C ()Z
      // 0a9: ifne 0c6
      // 0ac: goto 0ba
      // 0af: ldc2_w -5044522628244416610
      // 0b2: lload 4
      // 0b4: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: return
      // 0bb: ldc2_w -5044522628244416610
      // 0be: lload 4
      // 0c0: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: invokevirtual a/hS.V ()Ljava/util/List;
      // 0ca: astore 7
      // 0cc: aload 7
      // 0ce: iload 6
      // 0d0: ifeq 0e6
      // 0d3: ifnull 101
      // 0d6: goto 0e4
      // 0d9: ldc2_w -5044522628244416610
      // 0dc: lload 4
      // 0de: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 7
      // 0e6: iload 6
      // 0e8: ifeq 123
      // 0eb: invokeinterface java/util/List.isEmpty ()Z 1
      // 0f0: ifeq 10d
      // 0f3: goto 101
      // 0f6: ldc2_w -5044522628244416610
      // 0f9: lload 4
      // 0fb: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: return
      // 102: ldc2_w -5044522628244416610
      // 105: lload 4
      // 107: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 7
      // 10f: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 114: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/W5.<init> (La/wX;)V, (La/wX;)La/W5; ]
      // 119: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 11e: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 123: aload 0
      // 124: getfield a/hS.F La/AG;
      // 127: ldc2_w -5061589713237201669
      // 12a: lload 4
      // 12c: invokedynamic Û (Ljava/lang/Object;JJ)La/pD; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 0
      // 132: getfield a/hS.U La/AG;
      // 135: ldc2_w -5061589713237201669
      // 138: lload 4
      // 13a: invokedynamic Û (Ljava/lang/Object;JJ)La/pD; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 0
      // 140: getfield a/hS.J La/AQ;
      // 143: ldc2_w -5045600904657344193
      // 146: lload 4
      // 148: invokedynamic Û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: checkcast java/lang/Boolean
      // 150: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 153: ldc2_w -5048137857796419216
      // 156: lload 4
      // 158: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/hS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: return
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 21 a/Pl
      // try (25 -> 32): 33 a/Pl
      // try (37 -> 41): 42 a/Pl
      // try (46 -> 50): 51 a/Pl
      // try (48 -> 56): 56 a/Pl
      // try (61 -> 65): 66 a/Pl
      // try (63 -> 71): 71 a/Pl
      // try (78 -> 82): 83 a/Pl
      // try (88 -> 92): 93 a/Pl
      // try (90 -> 98): 98 a/Pl
   }

   protected native boolean V();

   protected native boolean v();

   protected native boolean D();

   protected native boolean o(F_ var1);

   protected native void j(F_ var1);

   protected final native M3 g();

   protected final native F_ S();

   protected final native He Y();

   protected final native M3 X(boolean var1);

   protected final native boolean k(List<wX> var1);

   private native M3 t(Object[] var1);

   private native lz h(Object[] var1);

   private native mK U(Object[] var1);

   protected final native boolean C();

   protected final native double E(mK var1);

   protected final native mK z(List<mK> var1);

   public native boolean M();

   protected final native boolean o(i9 var1);

   private native boolean y(Object[] var1);

   protected native boolean Z();

   protected final native eC<CEs> j();

   protected abstract boolean E();

   protected abstract boolean W(Pg var1);

   protected abstract C01 D();

   protected abstract Priority Q();

   protected abstract boolean i(F_ var1);

   protected abstract mK Z(F_ var1);

   protected abstract List<wX> V();

   @Generated
   public native bN u();

   @Generated
   public native bN f();

   @Generated
   public native AV h();

   @Generated
   public native AC d();

   @Generated
   public native AQ t();

   @Generated
   public native AG V();

   @Generated
   public native AG B();

   @Generated
   public native AQ E();

   @Generated
   public native bZ S();

   @Generated
   public native ri M();

   @Generated
   public native ri U();

   @Generated
   public native bZ w();

   @Generated
   public native ri l();

   @Generated
   public native ri m();

   @Generated
   public native bZ O();

   @Generated
   public native ri f();

   @Generated
   public native ri o();

   @Generated
   public native bZ J();

   @Generated
   public native ri a();

   @Generated
   public native ri k();

   @Generated
   public native bZ b();

   @Generated
   public native ri q();

   @Generated
   public native ri V();

   @Generated
   public native ri p();

   @Generated
   public native bu i();

   @Generated
   public native rR v();

   @Generated
   public native rR i();

   @Generated
   public native rR m();

   @Generated
   public native AQ R();

   @Generated
   public native aZ I();

   @Generated
   public native DJ z();

   @Generated
   public native CEs J();

   public static void N(int var0) {
      M = var0;
   }

   public static int e() {
      return M;
   }

   public static int n() {
      int var0 = e();
      return var0 == 0 ? 73 : 0;
   }

   static {
      Loader.initClass(hS.class);
      _bb0fb200e10858d3099ae0d2ff1754b9();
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

   private static native int a(long var0, long var2);

   private static void x() {
      qb[0] = "~l\u001b6";
      qb[1] = "\u001d\u0003<K";
      qb[2] = "dyA|";
      qb[3] = double.class;
      rb[3] = "java/lang/Double";
      qb[4] = "n\u0016Y?";
      qb[5] = int.class;
      rb[5] = "java/lang/Integer";
      qb[6] = ".\u001d<'";
      qb[7] = boolean.class;
      rb[7] = "java/lang/Boolean";
      qb[8] = void.class;
      rb[8] = "java/lang/Void";
      qb[9] = "S~\u0007\u001c";
      qb[10] = "yOIc*+gGS,b+}MKkk0=}Jrt2zKM";
      qb[11] = "\u00132^D";
      qb[12] = "\u0015UM\u00025\u0019\u001eZ\\MT\u0017\u0015QX\u0017";
      qb[13] = "f$! ";
      qb[14] = "=_ZD\fI6PK\u000bqQ%WBB";
      qb[15] = "v(\r>";
      qb[16] = "\u0010mwN";
      qb[17] = "K4O\u001b";
      qb[18] = "2W";
      qb[19] = "_/a!";
      qb[20] = "\u00021$o";
      qb[21] = "?#u\u0018";
      qb[22] = "S\u000bW\u000b";
      qb[23] = "\u001bqix";
      qb[24] = "@!7~";
      qb[25] = "s[c'";
      qb[26] = "=kI9";
      qb[27] = "vB\n6";
      qb[28] = "%\u000bi";
      qb[29] = "\tHM\u0011";
      qb[30] = "]\u0019t\u001b";
      qb[31] = "E\u0002+x";
      qb[32] = "MMt*";
      qb[33] = "r5}\u000e";
      qb[34] = "&\u0015+}\b";
      qb[35] = "\u0018A\u000b<";
      qb[36] = "$W\u0018\u0001";
      qb[37] = "\u0010\u00189\u0011";
      qb[38] = "c>\u0016}\r";
      qb[39] = "#\u001b$!";
      qb[40] = "l&#=";
      qb[41] = "&\u0000%%\t\u000fF";
      qb[42] = float.class;
      rb[42] = "java/lang/Float";
      qb[43] = "\u0018\u0007\f$";
      qb[44] = "JrS\f";
      qb[45] = "#\u0012\nz";
      qb[46] = "\u0012>\u0012Rz6\f6\b\u001d\u0018*\u000b+";
      qb[47] = "%_Q\u0017";
      qb[48] = "K}\f^";
      qb[49] = "Ul3l";
      qb[50] = "tpz8";
      qb[51] = "f2Bq";
      qb[52] = "+|-o";
      qb[53] = "XL\u0005E";
      qb[54] = "(\u0010\u0006&";
      qb[55] = "!|'l;";
      qb[56] = "\u001e\b\u0006z";
      qb[57] = "\u0005e.m\u001c";
      qb[58] = "\u001f\u0012.Vv";
      qb[59] = "\u0007l24I";
      qb[60] = "\u0019\u0018^5";
      qb[61] = "{(ai";
      qb[62] = "\u0014\u0011\u0001t";
      qb[63] = "o\u0012d\u0005";
      qb[64] = "O\u001d,\u0019";
      qb[65] = "B_<\"pQ_H<t\u0010T!@8`u\u0003YP#t-:DK.\"*KLG.%\u0010\u0007\u0010M!'lGE\u0014n\u0018.\u0004D\u00113gbQ\u0018\u001fS";
      qb[66] = "\u0004\u001d\u001bhE\u0019V@GdU{r'F \\\t@E\u0014}\u0000\u0005P";
      qb[67] = "Q^\u0011)\u001fR\u0006N\u0019pc.j\u000e\u0019u\u0011U\u0016NL,^j";
      qb[68] = "E\u0017}kK\u0017B\u001ewiE*\u0013/5.^\u0015EDfr\u000bM\u001d/";
      qb[69] = "<aMMC\u0001l Q\u0017|\u000e\\aY\u0013\u0005\t%|LW\u001ak";
      qb[70] = "\u0018\fFgSdBE\u0014c\u0017Yh<D*\u0011$X\u0001\u001ecC \u001c";
      qb[71] = "Zy<|\f R+*9\u0018E$Bh8\u0015|Z25|R?\u0012B";
      qb[72] = "N\u0015@\u0006=|M\u0017Q\u0010F9rN\u000e\u00184~\u000e\u000e[A{ALMZD&>\u0000\u0018\u0006JF";
      qb[73] = "\bN\"b\u000b`\u0015\u0017r7`Bi\u0013ro]7\u0000\u001cwjQ\u0007";
      qb[74] = "zH+6\u0012wr\t\"s\"m\u0002\u0004p-P1~D%t\u001f\u000e";
      qb[75] = "\u0017\u0014\b=w0B\u0013\f:K\".K\u00140$5O\u0011\u0010k7I";
      qb[76] = "8\feu-Ed\u0004vv\u0017%_\u001dxue@.\u0000plm|";
      qb[77] = "<\t\u007fO3ek\u0019w\u0016O>\u0007Yw\u0013=b{\u0019\"Jr]";
      qb[78] = "\u001f!ll5>\u0012x7'O9|s>?rh\u0015|;:~X";
      qb[79] = "DE@uyZCLJwwg!}\b4o\u001e\u0011FSpb[\u001b}";
      qb[80] = "0=\u000b\"e`-*\u000bt\u0005iSv[vn27/X 8\u000bn}\u0007j:w.(^%\u0005";
      qb[81] = "[~a\u001b)7\\4&\u0000[$bu&\b0v\u0006,%^fO[~a\u001b)7\\4&\u0000[";
      qb[82] = "Z\u0016H\u00048jQ\r\u0014\u0015\u0006h+\u0017K\u0003='S\u0003V\u001ft\u0017";
      qb[83] = "&\u001dmZ\u001a\nv@mYs%MF4M\u000f\u001d0\u0011i_\u000bc&\u001dmZ\u001a\nv@mYs";
      qb[84] = "O:\\\u0018\u0006]G7\tF\u007f\b#j\u000b\u000eA\u0007@7\nB\u007f";
      qb[85] = "]I-\f^\u0011O\u0004v\u0006.=#J{\u0007\u0013\u0010DIp]Ga\u001a\u0004h\u001b\\\u0019\u001dN/\u0000.X\u0012Mm\u0014V_X\nvf\u0013P@G/\u001aS\u0005\u0019\b\u0010X\u0010\u0004\u001cUo\u0014EX\u00125";
      qb[86] = "&\u000b8\u0011c\u0005=J\"Z_\u0019Z\f\"\u0001<\u001a1\u001f\u007fP9w&\u000b8\u0011c\u0005=J\"Z_";
      qb[87] = "C.^^&m\u0014>V\u0007Z\u0013xx\u0006Q5)\u0019\"\u0002\n&UF}\u0002^:*\n(^PZ";
      qb[88] = "\u0013!\"~#6\u001b-\"y\u0019\u0015v!:9#}\u0007)69$";
      qb[89] = "bunJs\u000fe|dH}2\u001dM&\nrJ+p!\u0003xH%M";
      qb[90] = "0\u0002\u0001j}X`C\u001d0BxP\u001c[4&Y7\u0001\u0002ds2";
      qb[91] = "<!\u0011\u001bB]n|M\u0017R?C\u001bLS[Mxy\u001e\u000e\u0007Ah";
      qb[92] = "R\u0017\u0013&k\u0016\u0007\u0010\u0017!W(k\u000f\bq4\u0002\u0000\u001cU 1o";
      qb[93] = "\\A!\u0015[\u0005AV!C;\u0011?S~\u0016\u0001\u0014Y^'MJn\u0001\u000e+\u0010[\u0011M[w\u001e;";
      qb[94] = "\u001eR\u000b\u0015X*L\u000fW\u0019HHdhV]A:Z\n\u0004\u0000\u001d6J";
      qb[95] = "7\u0006<(fk{J+y\f\f\tE!7a%vG)w1T5\u001c3;wi6\u001e\"-\f";
      qb[96] = "1 w\u0012~\n!|x\u0016C$A={\rxU9)f\u00111e1 w\u0012~\n!|x\u0016C";
      qb[97] = "\u001e\u007f6-H\u007fKx2*tL'!t~\u001f?Cxw(I\u0006\u001e\u007f6-H\u007fKx2*t";
      qb[98] = "O\u0018?<\u007f\u0018\u000f\u001cx*\u0001\u001a]Bz:zdOCa)|\u0018\f\u001f:f\u0001";
      qb[99] = "\rV\u000fMig_\u000bSAy\u0005jlR\u0005pwI\u000e\u0000X,{Y";
      qb[100] = "\u001fn3#)%Ji7$\u0015\u001a&0qp~eBir&(\\\u001fn3#)%Ji7$\u0015";
      qb[101] = "fTs\tO42\u0012:\rv\u000e\u000b\u00123\u0011\u0004iwRfHKV";
      qb[102] = "\u000b\u0017~!|W\u001dDb~\u0015\u000bf\u0001|8+UZ\u0005,=ni";
      qb[103] = "N#=4^)Z#>!5\u001d j9aZ1A0=:IM";
      qb[104] = "/Q\"9'ToUe/YXT\u0014$j2V(T -$";
      qb[105] = "\u0003!EYOiT1M\u00003:8%\u001eXT V4C\u000bUQQ.B\u0001B?@s\u0011\u00003";
      qb[106] = "\u007f@U&\u000f}*GQ!3fF\u001e\u0017uX=\"G\u0014#\u000e\u0004\u007f@U&\u000f}*GQ!3";
      qb[107] = "#kh0#:+gh7\u0019\u0000Fkpw#q7c|w$";
      qb[108] = "\u0015A\u0013061\bV\u0013fV\u0000v^\u0017r3c\u000eN\ffkZ\u0013U\u00010l+\u001bY\u00017VgGS\u000e5*'\u0012\nA\nkk\u0015BCv+>L\r|";
      qb[109] = "l\fR<~}z_Nc\u0017'\u0001\u0019C=)3\u007f\u000fB4yC";
      qb[110] = "F\u0004I8D\u000f\u0016\u0004\u000f%:;,\u0005\u0019$W\u0012S\u0007\u0011d\u0007c\u0010\\\u000b(A^\u0013^\u001a>:";
      qb[111] = "\u000f\u0000\n\u0016-(_\u0000L\u000bS\u0015e\u0007\u0006\u0003.6\u001d\u0000LD5D\u000f\u0000\n\u0016-(_\u0000L\u000bS";
      qb[112] = "\u0019T\u0007I\u001cXI\u0015\u001b\u0013#qy\u0012]\u001cLO\u0016P\\\u0012\\Sy";
      qb[113] = "P\u0012/^\u0010J\u0012\u0013!N\f%\u0012-\"\u0000\u000eWVQbUW\u0018i";
      qb[114] = "`\t\u0003N9'}CI]A\u0004\u0000YFG$\u007fj\t\u0007[~";
      qb[115] = "o*V[\u0007T2|@\n\u0003k3\u0012J\u0007\u0016\fk}Z[\u0019\bV";
      qb[116] = "MC$\u0011\u0018Q\u0010Bh/\b2NK,R\bJI\u0001kIz";
      qb[117] = "evJUshxaJ\u0003\u0013c\u0006:\u0014\fa<zzAU.\u0003";
      qb[118] = "jID5\u0003\"lMH7\u001b@\fw\u0010y\u000e23\u0015\u0016}\u00020+";
      qb[119] = "'\u0015\u000b]*(p\u0005\u0003\u0004V}\u001cCSR9l}\u0019W\t*\u0010";
      qb[120] = "\\.]AhUOz\u0019\n\fq>)\u000b\u00111\u001bW&\u000e\u0014=+\\ \tE<BS%\fI\f\u0011\u0001%\u000bAhH\u0002s]x";
      qb[121] = "uJiA\u001b\u00049\u0006~\u0010qUK\u0006cAO]4R|T\u001f;";
      qb[122] = "H\u0006\u0000\u0002=\\U_PWVC)B\u0005^=EU\u0002\u0001\u0019+;L\u0001^\u0019,\u0007\u0015\\A\u0003V";
      qb[123] = "\u007f\n=o$j\"A\u007fgT@O\ntt6q$W?6>\u0001";
      qb[124] = "\u000bF\u0010W^9\bD\u0001A%d7\u001d^IW;K]\u000b\u0010\u0018\u0004";
      qb[125] = "%\u0002u4I:-\bhr\bAF2 |[9bI(vF\u007f#";
      qb[126] = "!Y\u0005\u0011O\u0001m\u0015\u0012@%w\u001f\u0015\u000f\u0011\u001bX`A\u0010\u0004K>.I\u0019BFEnUK\u001a%";
      qb[127] = "3>Clfx47InhEu\u0006\u000b(k&c6@%{\"g\u0006";
      qb[128] = "Na\u007f\u001c`\u001b\u001bf{\u001b\\:wl?^=\u000fJcdH3bNa\u007f\u001c`\u001b\u001bf{\u001b\\";
      qb[129] = "\u000bn_E2X\u001fn\\PYxe'[\u00106@\u0004}_K%<X-YRf@\u0018x\u0000\u001dY";
      qb[130] = "\u0004\u00151hpv\u0019La=\u001b\\eO2idkY\u0016ov~\u0011";
      qb[131] = "v4\u0007\u00001y+\u007fE\bAMF:@\u0007~r9v\u0015[p\u0012";
      qb[132] = "UN\u0003\u0015{c^U_\u0004Et$N\u000e\u0004\"#K^R\u000b&\u001e";
      qb[133] = "\fo7A`\u000fGb'Ed?eSs\u0019u\u0006\f#.]2EDSs\u0018mMH1!E1AXSw\u0013jM\n/7F3\u00025";
      qb[134] = "8hQ$\u0004?l.\u0018 =4U~[.Fd7*\u001dgB]";
      qb[135] = "\u0018yvF\f+\u0005 &\u0013g3y{|A\u0015s\u0005;)\u0018ZL";
      qb[136] = "\u001a\u0011L\u0011\u000f\tO\u0016H\u00163>#O\u000eBXIG\u0016\r\u0014\u000ep\u001a\u0011L\u0011\u000f\tO\u0016H\u00163";
      qb[137] = "l@6\u001d\u001dYd\u0001?X-K\u0014\ba\u000fIJs\b \u001d\u001c^\u0014\fm\u0006_\u001fhL8_\u0010 ";
      qb[138] = "\u0006)\u0001eo-\u00162\u0015=V\u001ehy\u001809)\t#\u001ck*U\u0006)\u0001eo-\u00162\u0015=V";
      qb[139] = ":tS^\"\u0019$&\u001fMIO\\+\u0017Aw@#\u007f\bT'&; \nW*T'e\u0004PI";
      qb[140] = "s\u001d.g$}n\n.1D\\\u0010\u000e*4y&y\u0001/1u\u0016-]\"/{jm\b{`D";
      qb[141] = "B\u001b\rd*v\u0015\u000b\u0005=V(yMUk92\u0018\u0017Q0*N";
      qb[142] = "\u001f\u0011B^\u0018$\u0017PK\u001b(8g]\u0019EZb\u001b\u001dL\u001c\u0015]";
      qb[143] = "$!6AzK966\u0017\u001aFGng\u001e%@8\"2B+ ";
      qb[144] = "(R\u0007\n@U5E\u0007\\ \\KA\u0003Y\u001d\u000e\"N\u0006\\\u0011>";
      qb[145] = "79\u0017^\u000b\u001eg9QCu\u0017]:\u001bP\u0007M!zN\tHr79\u0017^\u000b\u001eg9QCu";
      qb[146] = "Pe\u0004\u0019c5Fn\u001b\u0019\u000e\u0004\"x\u001a\u0010v Zn\u0011\u000fv";
      qb[147] = "\u0003<X\u0002((P`\rZpCb\u0001\u0004\u0003|1Zc\u0002\u0007p3B\u0001";
      qb[148] = "4I\u0011\bGR\"\u001a\rW.\u001dYI\u0017\u0002H\u0015aA\u001aW\u0016l";
      qb[149] = "aZp\u0003FC|O4\u001c$H\u001eY$\u000b\\WfO/\u0014\\:";
      qb[150] = "B\u001bC{^y\u0012\u001b\u0005f ^(\u001cOn]gP\u001b\u0005)F\u0015";
      qb[151] = "\"_W\u0017|3%\u001c\u0014\u0016D\u0014_\u001b[\u00176s#[\u000eNyL";
   }

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _bb0fb200e10858d3099ae0d2ff1754b9();
}
