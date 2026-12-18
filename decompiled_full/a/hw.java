package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import native.Loader;

public abstract class hw extends xC {
   protected final bZ q;
   protected final ri I;
   protected final ri G;
   protected final AQ b;
   protected final bJ V;
   protected final AQ o;
   protected final bJ R;
   protected final AI r;
   protected final bJ Z;
   protected final bu F;
   protected final rR u;
   protected final rR J;
   protected final rR s;
   protected final AI v;
   protected final AQ L;
   protected final bZ c;
   protected final ri z;
   protected final ri w;
   protected final bZ g;
   protected final ri A;
   protected final ri h;
   protected final bJ d;
   protected final AQ f;
   protected final bN l;
   protected final AI N;
   protected final boolean X;
   protected final bu M;
   protected final rR n;
   protected final rR U;
   protected final aZ a;
   protected boolean p;
   private static boolean O;
   private static long cb;
   private static String[] fb;
   private static ConcurrentMap gb;
   private static Map hb;
   private static long[] ib;
   private static ConcurrentMap kb;
   private static Map lb;
   private static Object[] wb;
   private static String[] xb;

   protected hw(eu param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 0000: getstatic a/hw.cb J
      // 0003: ldc2_w 1470078888667
      // 0006: lxor
      // 0007: lstore 3
      // 0008: lload 3
      // 0009: dup2
      // 000a: ldc2_w 8967323476611
      // 000d: lxor
      // 000e: lstore 5
      // 0010: dup2
      // 0011: ldc2_w 110770152523916
      // 0014: lxor
      // 0015: lstore 7
      // 0017: pop2
      // 0018: aload 0
      // 0019: aload 1
      // 001a: invokespecial a/xC.<init> (La/eu;)V
      // 001d: aload 0
      // 001e: new a/bZ
      // 0021: dup
      // 0022: aload 0
      // 0023: sipush 9628
      // 0026: ldc2_w 8797733283940760156
      // 0029: lload 3
      // 002a: lxor
      // 002b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0030: newarray 10
      // 0032: dup
      // 0033: bipush 0
      // 0034: bipush 120
      // 0036: ldc2_w 6088938154047987632
      // 0039: lload 3
      // 003a: lxor
      // 003b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0040: iastore
      // 0041: dup
      // 0042: bipush 1
      // 0043: sipush 26222
      // 0046: ldc2_w 554947986190449030
      // 0049: lload 3
      // 004a: lxor
      // 004b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0050: iastore
      // 0051: dup
      // 0052: bipush 2
      // 0053: sipush 9783
      // 0056: ldc2_w 4239920532266875373
      // 0059: lload 3
      // 005a: lxor
      // 005b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0060: iastore
      // 0061: dup
      // 0062: bipush 3
      // 0063: sipush 17879
      // 0066: ldc2_w 2037275681556240917
      // 0069: lload 3
      // 006a: lxor
      // 006b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0070: iastore
      // 0071: dup
      // 0072: bipush 4
      // 0073: sipush 26222
      // 0076: ldc2_w 554947986190449030
      // 0079: lload 3
      // 007a: lxor
      // 007b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0080: iastore
      // 0081: dup
      // 0082: bipush 5
      // 0083: sipush 26865
      // 0086: ldc2_w 2585208899892983613
      // 0089: lload 3
      // 008a: lxor
      // 008b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0090: iastore
      // 0091: dup
      // 0092: sipush 23809
      // 0095: ldc2_w 7706275263939576555
      // 0098: lload 3
      // 0099: lxor
      // 009a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009f: sipush 18511
      // 00a2: ldc2_w 6769951541627361172
      // 00a5: lload 3
      // 00a6: lxor
      // 00a7: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00ac: iastore
      // 00ad: dup
      // 00ae: sipush 21515
      // 00b1: ldc2_w 667244800844237813
      // 00b4: lload 3
      // 00b5: lxor
      // 00b6: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00bb: sipush 21027
      // 00be: ldc2_w 2987092830425058755
      // 00c1: lload 3
      // 00c2: lxor
      // 00c3: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c8: iastore
      // 00c9: dup
      // 00ca: sipush 30170
      // 00cd: ldc2_w 8173606252299921928
      // 00d0: lload 3
      // 00d1: lxor
      // 00d2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00d7: sipush 22205
      // 00da: ldc2_w 8033396401205217648
      // 00dd: lload 3
      // 00de: lxor
      // 00df: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e4: iastore
      // 00e5: dup
      // 00e6: sipush 19166
      // 00e9: ldc2_w 8619452952695444767
      // 00ec: lload 3
      // 00ed: lxor
      // 00ee: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f3: sipush 9075
      // 00f6: ldc2_w 3858743780910333078
      // 00f9: lload 3
      // 00fa: lxor
      // 00fb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0100: iastore
      // 0101: dup
      // 0102: sipush 27480
      // 0105: ldc2_w 3046521150647350462
      // 0108: lload 3
      // 0109: lxor
      // 010a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 010f: sipush 2904
      // 0112: ldc2_w 976254592341890233
      // 0115: lload 3
      // 0116: lxor
      // 0117: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011c: iastore
      // 011d: dup
      // 011e: sipush 6069
      // 0121: ldc2_w 5562888685391726707
      // 0124: lload 3
      // 0125: lxor
      // 0126: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 012b: sipush 18511
      // 012e: ldc2_w 6769951541627361172
      // 0131: lload 3
      // 0132: lxor
      // 0133: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0138: iastore
      // 0139: dup
      // 013a: sipush 2893
      // 013d: ldc2_w 2785941029450470589
      // 0140: lload 3
      // 0141: lxor
      // 0142: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0147: sipush 29797
      // 014a: ldc2_w 5887482614323227569
      // 014d: lload 3
      // 014e: lxor
      // 014f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0154: iastore
      // 0155: dup
      // 0156: sipush 27356
      // 0159: ldc2_w 954531416894059818
      // 015c: lload 3
      // 015d: lxor
      // 015e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0163: sipush 17879
      // 0166: ldc2_w 2037275681556240917
      // 0169: lload 3
      // 016a: lxor
      // 016b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0170: iastore
      // 0171: ldc2_w 8155171119123041757
      // 0174: lload 3
      // 0175: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017a: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 017d: bipush 1
      // 017e: ldc2_w 8156200191487644871
      // 0181: lload 3
      // 0182: invokedynamic ö (Ljava/lang/Object;IJJ)La/bZ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0187: putfield a/hw.q La/bZ;
      // 018a: ldc2_w 8157907834607091158
      // 018d: lload 3
      // 018e: invokedynamic S (JJ)Z bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0193: aload 0
      // 0194: new a/ri
      // 0197: dup
      // 0198: aload 0
      // 0199: getfield a/hw.q La/bZ;
      // 019c: sipush 23809
      // 019f: ldc2_w 7706275263939576555
      // 01a2: lload 3
      // 01a3: lxor
      // 01a4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a9: newarray 10
      // 01ab: dup
      // 01ac: bipush 0
      // 01ad: sipush 31112
      // 01b0: ldc2_w 1220598971311990338
      // 01b3: lload 3
      // 01b4: lxor
      // 01b5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ba: iastore
      // 01bb: dup
      // 01bc: bipush 1
      // 01bd: sipush 30683
      // 01c0: ldc2_w 7650454602934790150
      // 01c3: lload 3
      // 01c4: lxor
      // 01c5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ca: iastore
      // 01cb: dup
      // 01cc: bipush 2
      // 01cd: sipush 17158
      // 01d0: ldc2_w 4094876296906841306
      // 01d3: lload 3
      // 01d4: lxor
      // 01d5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01da: iastore
      // 01db: dup
      // 01dc: bipush 3
      // 01dd: sipush 17879
      // 01e0: ldc2_w 2037275681556240917
      // 01e3: lload 3
      // 01e4: lxor
      // 01e5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ea: iastore
      // 01eb: dup
      // 01ec: bipush 4
      // 01ed: sipush 26222
      // 01f0: ldc2_w 554947986190449030
      // 01f3: lload 3
      // 01f4: lxor
      // 01f5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01fa: iastore
      // 01fb: dup
      // 01fc: bipush 5
      // 01fd: sipush 26865
      // 0200: ldc2_w 2585208899892983613
      // 0203: lload 3
      // 0204: lxor
      // 0205: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020a: iastore
      // 020b: ldc2_w 8155171119123041757
      // 020e: lload 3
      // 020f: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0214: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0217: putfield a/hw.I La/ri;
      // 021a: aload 0
      // 021b: new a/ri
      // 021e: dup
      // 021f: aload 0
      // 0220: getfield a/hw.q La/bZ;
      // 0223: sipush 23809
      // 0226: ldc2_w 7706275263939576555
      // 0229: lload 3
      // 022a: lxor
      // 022b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0230: newarray 10
      // 0232: dup
      // 0233: bipush 0
      // 0234: sipush 6374
      // 0237: ldc2_w 7898490385426532159
      // 023a: lload 3
      // 023b: lxor
      // 023c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0241: iastore
      // 0242: dup
      // 0243: bipush 1
      // 0244: sipush 17158
      // 0247: ldc2_w 4094876296906841306
      // 024a: lload 3
      // 024b: lxor
      // 024c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0251: iastore
      // 0252: dup
      // 0253: bipush 2
      // 0254: sipush 30683
      // 0257: ldc2_w 7650454602934790150
      // 025a: lload 3
      // 025b: lxor
      // 025c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0261: iastore
      // 0262: dup
      // 0263: bipush 3
      // 0264: sipush 17879
      // 0267: ldc2_w 2037275681556240917
      // 026a: lload 3
      // 026b: lxor
      // 026c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0271: iastore
      // 0272: dup
      // 0273: bipush 4
      // 0274: sipush 26222
      // 0277: ldc2_w 554947986190449030
      // 027a: lload 3
      // 027b: lxor
      // 027c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0281: iastore
      // 0282: dup
      // 0283: bipush 5
      // 0284: sipush 26865
      // 0287: ldc2_w 2585208899892983613
      // 028a: lload 3
      // 028b: lxor
      // 028c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0291: iastore
      // 0292: ldc2_w 8155171119123041757
      // 0295: lload 3
      // 0296: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029b: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 029e: putfield a/hw.G La/ri;
      // 02a1: aload 0
      // 02a2: new a/AQ
      // 02a5: dup
      // 02a6: sipush 3914
      // 02a9: ldc2_w 4056432353348210869
      // 02ac: lload 3
      // 02ad: lxor
      // 02ae: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b3: newarray 10
      // 02b5: dup
      // 02b6: bipush 0
      // 02b7: sipush 28812
      // 02ba: ldc2_w 1803696781227470683
      // 02bd: lload 3
      // 02be: lxor
      // 02bf: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c4: iastore
      // 02c5: dup
      // 02c6: bipush 1
      // 02c7: sipush 25785
      // 02ca: ldc2_w 8165961725689740123
      // 02cd: lload 3
      // 02ce: lxor
      // 02cf: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d4: iastore
      // 02d5: dup
      // 02d6: bipush 2
      // 02d7: sipush 26865
      // 02da: ldc2_w 2585208899892983613
      // 02dd: lload 3
      // 02de: lxor
      // 02df: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e4: iastore
      // 02e5: dup
      // 02e6: bipush 3
      // 02e7: sipush 18511
      // 02ea: ldc2_w 6769951541627361172
      // 02ed: lload 3
      // 02ee: lxor
      // 02ef: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f4: iastore
      // 02f5: dup
      // 02f6: bipush 4
      // 02f7: sipush 9075
      // 02fa: ldc2_w 3858743780910333078
      // 02fd: lload 3
      // 02fe: lxor
      // 02ff: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0304: iastore
      // 0305: dup
      // 0306: bipush 5
      // 0307: sipush 571
      // 030a: ldc2_w 9134446685326073296
      // 030d: lload 3
      // 030e: lxor
      // 030f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0314: iastore
      // 0315: dup
      // 0316: sipush 23809
      // 0319: ldc2_w 7706275263939576555
      // 031c: lload 3
      // 031d: lxor
      // 031e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0323: sipush 24655
      // 0326: ldc2_w 5871624211977486262
      // 0329: lload 3
      // 032a: lxor
      // 032b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0330: iastore
      // 0331: dup
      // 0332: sipush 21515
      // 0335: ldc2_w 667244800844237813
      // 0338: lload 3
      // 0339: lxor
      // 033a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033f: sipush 17879
      // 0342: ldc2_w 2037275681556240917
      // 0345: lload 3
      // 0346: lxor
      // 0347: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034c: iastore
      // 034d: dup
      // 034e: sipush 30170
      // 0351: ldc2_w 8173606252299921928
      // 0354: lload 3
      // 0355: lxor
      // 0356: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035b: sipush 26222
      // 035e: ldc2_w 554947986190449030
      // 0361: lload 3
      // 0362: lxor
      // 0363: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0368: iastore
      // 0369: dup
      // 036a: sipush 19166
      // 036d: ldc2_w 8619452952695444767
      // 0370: lload 3
      // 0371: lxor
      // 0372: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0377: sipush 9075
      // 037a: ldc2_w 3858743780910333078
      // 037d: lload 3
      // 037e: lxor
      // 037f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0384: iastore
      // 0385: dup
      // 0386: sipush 27480
      // 0389: ldc2_w 3046521150647350462
      // 038c: lload 3
      // 038d: lxor
      // 038e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0393: bipush 120
      // 0395: ldc2_w 6088938154047987632
      // 0398: lload 3
      // 0399: lxor
      // 039a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039f: iastore
      // 03a0: dup
      // 03a1: sipush 6069
      // 03a4: ldc2_w 5562888685391726707
      // 03a7: lload 3
      // 03a8: lxor
      // 03a9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03ae: sipush 26222
      // 03b1: ldc2_w 554947986190449030
      // 03b4: lload 3
      // 03b5: lxor
      // 03b6: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03bb: iastore
      // 03bc: dup
      // 03bd: sipush 2893
      // 03c0: ldc2_w 2785941029450470589
      // 03c3: lload 3
      // 03c4: lxor
      // 03c5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03ca: sipush 9783
      // 03cd: ldc2_w 4239920532266875373
      // 03d0: lload 3
      // 03d1: lxor
      // 03d2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d7: iastore
      // 03d8: dup
      // 03d9: sipush 27356
      // 03dc: ldc2_w 954531416894059818
      // 03df: lload 3
      // 03e0: lxor
      // 03e1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e6: sipush 17879
      // 03e9: ldc2_w 2037275681556240917
      // 03ec: lload 3
      // 03ed: lxor
      // 03ee: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f3: iastore
      // 03f4: dup
      // 03f5: sipush 9628
      // 03f8: ldc2_w 8797733283940760156
      // 03fb: lload 3
      // 03fc: lxor
      // 03fd: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0402: sipush 26222
      // 0405: ldc2_w 554947986190449030
      // 0408: lload 3
      // 0409: lxor
      // 040a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040f: iastore
      // 0410: dup
      // 0411: sipush 23156
      // 0414: ldc2_w 842543923834848655
      // 0417: lload 3
      // 0418: lxor
      // 0419: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041e: sipush 26865
      // 0421: ldc2_w 2585208899892983613
      // 0424: lload 3
      // 0425: lxor
      // 0426: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042b: iastore
      // 042c: dup
      // 042d: sipush 27128
      // 0430: ldc2_w 2763660705214346806
      // 0433: lload 3
      // 0434: lxor
      // 0435: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043a: sipush 18511
      // 043d: ldc2_w 6769951541627361172
      // 0440: lload 3
      // 0441: lxor
      // 0442: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0447: iastore
      // 0448: dup
      // 0449: sipush 11562
      // 044c: ldc2_w 2427579409040995030
      // 044f: lload 3
      // 0450: lxor
      // 0451: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0456: sipush 21027
      // 0459: ldc2_w 2987092830425058755
      // 045c: lload 3
      // 045d: lxor
      // 045e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0463: iastore
      // 0464: dup
      // 0465: sipush 10153
      // 0468: ldc2_w 7711027129312442442
      // 046b: lload 3
      // 046c: lxor
      // 046d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0472: sipush 22205
      // 0475: ldc2_w 8033396401205217648
      // 0478: lload 3
      // 0479: lxor
      // 047a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047f: iastore
      // 0480: ldc2_w 8155171119123041757
      // 0483: lload 3
      // 0484: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0489: invokespecial a/AQ.<init> (La/N9;)V
      // 048c: bipush 1
      // 048d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0490: ldc2_w 8159166152199092999
      // 0493: lload 3
      // 0494: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0499: checkcast a/AQ
      // 049c: putfield a/hw.b La/AQ;
      // 049f: istore 9
      // 04a1: aload 0
      // 04a2: new a/bJ
      // 04a5: dup
      // 04a6: sipush 27480
      // 04a9: ldc2_w 3046521150647350462
      // 04ac: lload 3
      // 04ad: lxor
      // 04ae: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b3: newarray 10
      // 04b5: dup
      // 04b6: bipush 0
      // 04b7: sipush 571
      // 04ba: ldc2_w 9134446685326073296
      // 04bd: lload 3
      // 04be: lxor
      // 04bf: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c4: iastore
      // 04c5: dup
      // 04c6: bipush 1
      // 04c7: sipush 24655
      // 04ca: ldc2_w 5871624211977486262
      // 04cd: lload 3
      // 04ce: lxor
      // 04cf: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d4: iastore
      // 04d5: dup
      // 04d6: bipush 2
      // 04d7: sipush 17879
      // 04da: ldc2_w 2037275681556240917
      // 04dd: lload 3
      // 04de: lxor
      // 04df: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e4: iastore
      // 04e5: dup
      // 04e6: bipush 3
      // 04e7: sipush 26222
      // 04ea: ldc2_w 554947986190449030
      // 04ed: lload 3
      // 04ee: lxor
      // 04ef: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f4: iastore
      // 04f5: dup
      // 04f6: bipush 4
      // 04f7: sipush 9075
      // 04fa: ldc2_w 3858743780910333078
      // 04fd: lload 3
      // 04fe: lxor
      // 04ff: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0504: iastore
      // 0505: dup
      // 0506: bipush 5
      // 0507: sipush 19984
      // 050a: ldc2_w 2259153478913528275
      // 050d: lload 3
      // 050e: lxor
      // 050f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0514: iastore
      // 0515: dup
      // 0516: sipush 23809
      // 0519: ldc2_w 7706275263939576555
      // 051c: lload 3
      // 051d: lxor
      // 051e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0523: sipush 17879
      // 0526: ldc2_w 2037275681556240917
      // 0529: lload 3
      // 052a: lxor
      // 052b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0530: iastore
      // 0531: dup
      // 0532: sipush 21515
      // 0535: ldc2_w 667244800844237813
      // 0538: lload 3
      // 0539: lxor
      // 053a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053f: sipush 30683
      // 0542: ldc2_w 7650454602934790150
      // 0545: lload 3
      // 0546: lxor
      // 0547: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054c: iastore
      // 054d: dup
      // 054e: sipush 30170
      // 0551: ldc2_w 8173606252299921928
      // 0554: lload 3
      // 0555: lxor
      // 0556: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055b: sipush 14665
      // 055e: ldc2_w 6441786853574796973
      // 0561: lload 3
      // 0562: lxor
      // 0563: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0568: iastore
      // 0569: dup
      // 056a: sipush 19166
      // 056d: ldc2_w 8619452952695444767
      // 0570: lload 3
      // 0571: lxor
      // 0572: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0577: sipush 22205
      // 057a: ldc2_w 8033396401205217648
      // 057d: lload 3
      // 057e: lxor
      // 057f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0584: iastore
      // 0585: ldc2_w 8155171119123041757
      // 0588: lload 3
      // 0589: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058e: invokespecial a/bJ.<init> (La/N9;)V
      // 0591: ldc2_w 10.0
      // 0594: ldc2_w 8157828838647231664
      // 0597: lload 3
      // 0598: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059d: dconst_0
      // 059e: ldc2_w 8158355101235164694
      // 05a1: lload 3
      // 05a2: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a7: ldc2_w 2000.0
      // 05aa: ldc2_w 8156119152444238585
      // 05ad: lload 3
      // 05ae: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b3: dconst_0
      // 05b4: dconst_0
      // 05b5: ldc2_w 8157596493324212129
      // 05b8: lload 3
      // 05b9: invokedynamic ö (Ljava/lang/Object;DDJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05be: sipush 14326
      // 05c1: ldc2_w 7070124604838638316
      // 05c4: lload 3
      // 05c5: lxor
      // 05c6: invokedynamic j (IJ)Ljava/lang/String; bsm=a/hw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05cb: ldc2_w 8158847974863575029
      // 05ce: lload 3
      // 05cf: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d4: putfield a/hw.V La/bJ;
      // 05d7: iload 9
      // 05d9: aload 0
      // 05da: new a/AQ
      // 05dd: dup
      // 05de: sipush 31845
      // 05e1: ldc2_w 3949607224127759249
      // 05e4: lload 3
      // 05e5: lxor
      // 05e6: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05eb: newarray 10
      // 05ed: dup
      // 05ee: bipush 0
      // 05ef: sipush 28812
      // 05f2: ldc2_w 1803696781227470683
      // 05f5: lload 3
      // 05f6: lxor
      // 05f7: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05fc: iastore
      // 05fd: dup
      // 05fe: bipush 1
      // 05ff: sipush 25785
      // 0602: ldc2_w 8165961725689740123
      // 0605: lload 3
      // 0606: lxor
      // 0607: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060c: iastore
      // 060d: dup
      // 060e: bipush 2
      // 060f: sipush 26865
      // 0612: ldc2_w 2585208899892983613
      // 0615: lload 3
      // 0616: lxor
      // 0617: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061c: iastore
      // 061d: dup
      // 061e: bipush 3
      // 061f: sipush 18511
      // 0622: ldc2_w 6769951541627361172
      // 0625: lload 3
      // 0626: lxor
      // 0627: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062c: iastore
      // 062d: dup
      // 062e: bipush 4
      // 062f: sipush 9075
      // 0632: ldc2_w 3858743780910333078
      // 0635: lload 3
      // 0636: lxor
      // 0637: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063c: iastore
      // 063d: dup
      // 063e: bipush 5
      // 063f: sipush 31112
      // 0642: ldc2_w 1220598971311990338
      // 0645: lload 3
      // 0646: lxor
      // 0647: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064c: iastore
      // 064d: dup
      // 064e: sipush 23809
      // 0651: ldc2_w 7706275263939576555
      // 0654: lload 3
      // 0655: lxor
      // 0656: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065b: sipush 30683
      // 065e: ldc2_w 7650454602934790150
      // 0661: lload 3
      // 0662: lxor
      // 0663: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0668: iastore
      // 0669: dup
      // 066a: sipush 21515
      // 066d: ldc2_w 667244800844237813
      // 0670: lload 3
      // 0671: lxor
      // 0672: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0677: sipush 18511
      // 067a: ldc2_w 6769951541627361172
      // 067d: lload 3
      // 067e: lxor
      // 067f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0684: iastore
      // 0685: dup
      // 0686: sipush 30170
      // 0689: ldc2_w 8173606252299921928
      // 068c: lload 3
      // 068d: lxor
      // 068e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0693: sipush 5196
      // 0696: ldc2_w 6699296628809649033
      // 0699: lload 3
      // 069a: lxor
      // 069b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a0: iastore
      // 06a1: dup
      // 06a2: sipush 19166
      // 06a5: ldc2_w 8619452952695444767
      // 06a8: lload 3
      // 06a9: lxor
      // 06aa: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06af: sipush 17879
      // 06b2: ldc2_w 2037275681556240917
      // 06b5: lload 3
      // 06b6: lxor
      // 06b7: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06bc: iastore
      // 06bd: dup
      // 06be: sipush 27480
      // 06c1: ldc2_w 3046521150647350462
      // 06c4: lload 3
      // 06c5: lxor
      // 06c6: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06cb: sipush 9075
      // 06ce: ldc2_w 3858743780910333078
      // 06d1: lload 3
      // 06d2: lxor
      // 06d3: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d8: iastore
      // 06d9: dup
      // 06da: sipush 6069
      // 06dd: ldc2_w 5562888685391726707
      // 06e0: lload 3
      // 06e1: lxor
      // 06e2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e7: bipush 120
      // 06e9: ldc2_w 6088938154047987632
      // 06ec: lload 3
      // 06ed: lxor
      // 06ee: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f3: iastore
      // 06f4: dup
      // 06f5: sipush 2893
      // 06f8: ldc2_w 2785941029450470589
      // 06fb: lload 3
      // 06fc: lxor
      // 06fd: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0702: sipush 26222
      // 0705: ldc2_w 554947986190449030
      // 0708: lload 3
      // 0709: lxor
      // 070a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070f: iastore
      // 0710: dup
      // 0711: sipush 27356
      // 0714: ldc2_w 954531416894059818
      // 0717: lload 3
      // 0718: lxor
      // 0719: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071e: sipush 9783
      // 0721: ldc2_w 4239920532266875373
      // 0724: lload 3
      // 0725: lxor
      // 0726: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072b: iastore
      // 072c: dup
      // 072d: sipush 9628
      // 0730: ldc2_w 8797733283940760156
      // 0733: lload 3
      // 0734: lxor
      // 0735: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073a: sipush 17879
      // 073d: ldc2_w 2037275681556240917
      // 0740: lload 3
      // 0741: lxor
      // 0742: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0747: iastore
      // 0748: dup
      // 0749: sipush 23156
      // 074c: ldc2_w 842543923834848655
      // 074f: lload 3
      // 0750: lxor
      // 0751: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0756: sipush 26222
      // 0759: ldc2_w 554947986190449030
      // 075c: lload 3
      // 075d: lxor
      // 075e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0763: iastore
      // 0764: dup
      // 0765: sipush 27128
      // 0768: ldc2_w 2763660705214346806
      // 076b: lload 3
      // 076c: lxor
      // 076d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0772: sipush 26865
      // 0775: ldc2_w 2585208899892983613
      // 0778: lload 3
      // 0779: lxor
      // 077a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077f: iastore
      // 0780: dup
      // 0781: sipush 11562
      // 0784: ldc2_w 2427579409040995030
      // 0787: lload 3
      // 0788: lxor
      // 0789: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078e: sipush 18511
      // 0791: ldc2_w 6769951541627361172
      // 0794: lload 3
      // 0795: lxor
      // 0796: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079b: iastore
      // 079c: dup
      // 079d: sipush 10153
      // 07a0: ldc2_w 7711027129312442442
      // 07a3: lload 3
      // 07a4: lxor
      // 07a5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07aa: sipush 21027
      // 07ad: ldc2_w 2987092830425058755
      // 07b0: lload 3
      // 07b1: lxor
      // 07b2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b7: iastore
      // 07b8: dup
      // 07b9: sipush 3914
      // 07bc: ldc2_w 4056432353348210869
      // 07bf: lload 3
      // 07c0: lxor
      // 07c1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c6: sipush 22205
      // 07c9: ldc2_w 8033396401205217648
      // 07cc: lload 3
      // 07cd: lxor
      // 07ce: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d3: iastore
      // 07d4: ldc2_w 8155171119123041757
      // 07d7: lload 3
      // 07d8: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07dd: invokespecial a/AQ.<init> (La/N9;)V
      // 07e0: bipush 1
      // 07e1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 07e4: ldc2_w 8159166152199092999
      // 07e7: lload 3
      // 07e8: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07ed: checkcast a/AQ
      // 07f0: putfield a/hw.o La/AQ;
      // 07f3: aload 0
      // 07f4: new a/bJ
      // 07f7: dup
      // 07f8: sipush 6069
      // 07fb: ldc2_w 5562888685391726707
      // 07fe: lload 3
      // 07ff: lxor
      // 0800: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0805: newarray 10
      // 0807: dup
      // 0808: bipush 0
      // 0809: sipush 31112
      // 080c: ldc2_w 1220598971311990338
      // 080f: lload 3
      // 0810: lxor
      // 0811: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0816: iastore
      // 0817: dup
      // 0818: bipush 1
      // 0819: sipush 30683
      // 081c: ldc2_w 7650454602934790150
      // 081f: lload 3
      // 0820: lxor
      // 0821: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0826: iastore
      // 0827: dup
      // 0828: bipush 2
      // 0829: sipush 18511
      // 082c: ldc2_w 6769951541627361172
      // 082f: lload 3
      // 0830: lxor
      // 0831: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0836: iastore
      // 0837: dup
      // 0838: bipush 3
      // 0839: sipush 5196
      // 083c: ldc2_w 6699296628809649033
      // 083f: lload 3
      // 0840: lxor
      // 0841: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0846: iastore
      // 0847: dup
      // 0848: bipush 4
      // 0849: sipush 17879
      // 084c: ldc2_w 2037275681556240917
      // 084f: lload 3
      // 0850: lxor
      // 0851: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0856: iastore
      // 0857: dup
      // 0858: bipush 5
      // 0859: sipush 9075
      // 085c: ldc2_w 3858743780910333078
      // 085f: lload 3
      // 0860: lxor
      // 0861: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0866: iastore
      // 0867: dup
      // 0868: sipush 23809
      // 086b: ldc2_w 7706275263939576555
      // 086e: lload 3
      // 086f: lxor
      // 0870: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0875: sipush 19984
      // 0878: ldc2_w 2259153478913528275
      // 087b: lload 3
      // 087c: lxor
      // 087d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0882: iastore
      // 0883: dup
      // 0884: sipush 21515
      // 0887: ldc2_w 667244800844237813
      // 088a: lload 3
      // 088b: lxor
      // 088c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0891: sipush 17879
      // 0894: ldc2_w 2037275681556240917
      // 0897: lload 3
      // 0898: lxor
      // 0899: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089e: iastore
      // 089f: dup
      // 08a0: sipush 30170
      // 08a3: ldc2_w 8173606252299921928
      // 08a6: lload 3
      // 08a7: lxor
      // 08a8: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ad: sipush 30683
      // 08b0: ldc2_w 7650454602934790150
      // 08b3: lload 3
      // 08b4: lxor
      // 08b5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ba: iastore
      // 08bb: dup
      // 08bc: sipush 19166
      // 08bf: ldc2_w 8619452952695444767
      // 08c2: lload 3
      // 08c3: lxor
      // 08c4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c9: sipush 14665
      // 08cc: ldc2_w 6441786853574796973
      // 08cf: lload 3
      // 08d0: lxor
      // 08d1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d6: iastore
      // 08d7: dup
      // 08d8: sipush 27480
      // 08db: ldc2_w 3046521150647350462
      // 08de: lload 3
      // 08df: lxor
      // 08e0: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e5: sipush 22205
      // 08e8: ldc2_w 8033396401205217648
      // 08eb: lload 3
      // 08ec: lxor
      // 08ed: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f2: iastore
      // 08f3: ldc2_w 8155171119123041757
      // 08f6: lload 3
      // 08f7: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08fc: invokespecial a/bJ.<init> (La/N9;)V
      // 08ff: ldc2_w 10.0
      // 0902: ldc2_w 8157828838647231664
      // 0905: lload 3
      // 0906: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090b: dconst_0
      // 090c: ldc2_w 8158355101235164694
      // 090f: lload 3
      // 0910: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0915: ldc2_w 2000.0
      // 0918: ldc2_w 8156119152444238585
      // 091b: lload 3
      // 091c: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0921: dconst_0
      // 0922: dconst_0
      // 0923: ldc2_w 8157596493324212129
      // 0926: lload 3
      // 0927: invokedynamic ö (Ljava/lang/Object;DDJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092c: sipush 14326
      // 092f: ldc2_w 7070124604838638316
      // 0932: lload 3
      // 0933: lxor
      // 0934: invokedynamic j (IJ)Ljava/lang/String; bsm=a/hw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0939: ldc2_w 8158847974863575029
      // 093c: lload 3
      // 093d: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0942: putfield a/hw.R La/bJ;
      // 0945: aload 0
      // 0946: new a/AI
      // 0949: dup
      // 094a: aload 0
      // 094b: sipush 23156
      // 094e: ldc2_w 842543923834848655
      // 0951: lload 3
      // 0952: lxor
      // 0953: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0958: newarray 10
      // 095a: dup
      // 095b: bipush 0
      // 095c: sipush 31112
      // 095f: ldc2_w 1220598971311990338
      // 0962: lload 3
      // 0963: lxor
      // 0964: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0969: iastore
      // 096a: dup
      // 096b: bipush 1
      // 096c: sipush 30683
      // 096f: ldc2_w 7650454602934790150
      // 0972: lload 3
      // 0973: lxor
      // 0974: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0979: iastore
      // 097a: dup
      // 097b: bipush 2
      // 097c: sipush 17158
      // 097f: ldc2_w 4094876296906841306
      // 0982: lload 3
      // 0983: lxor
      // 0984: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0989: iastore
      // 098a: dup
      // 098b: bipush 3
      // 098c: sipush 17879
      // 098f: ldc2_w 2037275681556240917
      // 0992: lload 3
      // 0993: lxor
      // 0994: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0999: iastore
      // 099a: dup
      // 099b: bipush 4
      // 099c: sipush 26222
      // 099f: ldc2_w 554947986190449030
      // 09a2: lload 3
      // 09a3: lxor
      // 09a4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a9: iastore
      // 09aa: dup
      // 09ab: bipush 5
      // 09ac: sipush 26865
      // 09af: ldc2_w 2585208899892983613
      // 09b2: lload 3
      // 09b3: lxor
      // 09b4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b9: iastore
      // 09ba: dup
      // 09bb: sipush 23809
      // 09be: ldc2_w 7706275263939576555
      // 09c1: lload 3
      // 09c2: lxor
      // 09c3: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c8: sipush 9075
      // 09cb: ldc2_w 3858743780910333078
      // 09ce: lload 3
      // 09cf: lxor
      // 09d0: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d5: iastore
      // 09d6: dup
      // 09d7: sipush 21515
      // 09da: ldc2_w 667244800844237813
      // 09dd: lload 3
      // 09de: lxor
      // 09df: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e4: sipush 20864
      // 09e7: ldc2_w 5084708352729681521
      // 09ea: lload 3
      // 09eb: lxor
      // 09ec: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f1: iastore
      // 09f2: dup
      // 09f3: sipush 30170
      // 09f6: ldc2_w 8173606252299921928
      // 09f9: lload 3
      // 09fa: lxor
      // 09fb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a00: sipush 17879
      // 0a03: ldc2_w 2037275681556240917
      // 0a06: lload 3
      // 0a07: lxor
      // 0a08: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0d: iastore
      // 0a0e: dup
      // 0a0f: sipush 19166
      // 0a12: ldc2_w 8619452952695444767
      // 0a15: lload 3
      // 0a16: lxor
      // 0a17: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1c: sipush 24723
      // 0a1f: ldc2_w 7466394760343469900
      // 0a22: lload 3
      // 0a23: lxor
      // 0a24: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a29: iastore
      // 0a2a: dup
      // 0a2b: sipush 27480
      // 0a2e: ldc2_w 3046521150647350462
      // 0a31: lload 3
      // 0a32: lxor
      // 0a33: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a38: sipush 14665
      // 0a3b: ldc2_w 6441786853574796973
      // 0a3e: lload 3
      // 0a3f: lxor
      // 0a40: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a45: iastore
      // 0a46: dup
      // 0a47: sipush 6069
      // 0a4a: ldc2_w 5562888685391726707
      // 0a4d: lload 3
      // 0a4e: lxor
      // 0a4f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a54: sipush 9783
      // 0a57: ldc2_w 4239920532266875373
      // 0a5a: lload 3
      // 0a5b: lxor
      // 0a5c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a61: iastore
      // 0a62: dup
      // 0a63: sipush 2893
      // 0a66: ldc2_w 2785941029450470589
      // 0a69: lload 3
      // 0a6a: lxor
      // 0a6b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a70: sipush 17158
      // 0a73: ldc2_w 4094876296906841306
      // 0a76: lload 3
      // 0a77: lxor
      // 0a78: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7d: iastore
      // 0a7e: dup
      // 0a7f: sipush 27356
      // 0a82: ldc2_w 954531416894059818
      // 0a85: lload 3
      // 0a86: lxor
      // 0a87: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8c: sipush 18511
      // 0a8f: ldc2_w 6769951541627361172
      // 0a92: lload 3
      // 0a93: lxor
      // 0a94: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a99: iastore
      // 0a9a: dup
      // 0a9b: sipush 9628
      // 0a9e: ldc2_w 8797733283940760156
      // 0aa1: lload 3
      // 0aa2: lxor
      // 0aa3: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa8: sipush 21027
      // 0aab: ldc2_w 2987092830425058755
      // 0aae: lload 3
      // 0aaf: lxor
      // 0ab0: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab5: iastore
      // 0ab6: ldc2_w 8155171119123041757
      // 0ab9: lload 3
      // 0aba: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0abf: invokespecial a/AI.<init> (La/xr;La/N9;)V
      // 0ac2: bipush 4
      // 0ac3: anewarray 265
      // 0ac6: dup
      // 0ac7: bipush 0
      // 0ac8: aload 0
      // 0ac9: getfield a/hw.b La/AQ;
      // 0acc: aastore
      // 0acd: dup
      // 0ace: bipush 1
      // 0acf: aload 0
      // 0ad0: getfield a/hw.V La/bJ;
      // 0ad3: aastore
      // 0ad4: dup
      // 0ad5: bipush 2
      // 0ad6: aload 0
      // 0ad7: getfield a/hw.o La/AQ;
      // 0ada: aastore
      // 0adb: dup
      // 0adc: bipush 3
      // 0add: aload 0
      // 0ade: getfield a/hw.R La/bJ;
      // 0ae1: aastore
      // 0ae2: ldc2_w 8156855630798524240
      // 0ae5: lload 3
      // 0ae6: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AI; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aeb: putfield a/hw.r La/AI;
      // 0aee: aload 0
      // 0aef: new a/bJ
      // 0af2: dup
      // 0af3: sipush 9628
      // 0af6: ldc2_w 8797733283940760156
      // 0af9: lload 3
      // 0afa: lxor
      // 0afb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b00: newarray 10
      // 0b02: dup
      // 0b03: bipush 0
      // 0b04: sipush 31711
      // 0b07: ldc2_w 2998942319519474728
      // 0b0a: lload 3
      // 0b0b: lxor
      // 0b0c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b11: iastore
      // 0b12: dup
      // 0b13: bipush 1
      // 0b14: sipush 17879
      // 0b17: ldc2_w 2037275681556240917
      // 0b1a: lload 3
      // 0b1b: lxor
      // 0b1c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b21: iastore
      // 0b22: dup
      // 0b23: bipush 2
      // 0b24: sipush 14665
      // 0b27: ldc2_w 6441786853574796973
      // 0b2a: lload 3
      // 0b2b: lxor
      // 0b2c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b31: iastore
      // 0b32: dup
      // 0b33: bipush 3
      // 0b34: sipush 26717
      // 0b37: ldc2_w 1469052671018776462
      // 0b3a: lload 3
      // 0b3b: lxor
      // 0b3c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b41: iastore
      // 0b42: dup
      // 0b43: bipush 4
      // 0b44: sipush 26865
      // 0b47: ldc2_w 2585208899892983613
      // 0b4a: lload 3
      // 0b4b: lxor
      // 0b4c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b51: iastore
      // 0b52: dup
      // 0b53: bipush 5
      // 0b54: sipush 17158
      // 0b57: ldc2_w 4094876296906841306
      // 0b5a: lload 3
      // 0b5b: lxor
      // 0b5c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b61: iastore
      // 0b62: dup
      // 0b63: sipush 23809
      // 0b66: ldc2_w 7706275263939576555
      // 0b69: lload 3
      // 0b6a: lxor
      // 0b6b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b70: sipush 18511
      // 0b73: ldc2_w 6769951541627361172
      // 0b76: lload 3
      // 0b77: lxor
      // 0b78: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7d: iastore
      // 0b7e: dup
      // 0b7f: sipush 21515
      // 0b82: ldc2_w 667244800844237813
      // 0b85: lload 3
      // 0b86: lxor
      // 0b87: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8c: sipush 26222
      // 0b8f: ldc2_w 554947986190449030
      // 0b92: lload 3
      // 0b93: lxor
      // 0b94: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b99: iastore
      // 0b9a: dup
      // 0b9b: sipush 30170
      // 0b9e: ldc2_w 8173606252299921928
      // 0ba1: lload 3
      // 0ba2: lxor
      // 0ba3: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba8: sipush 9075
      // 0bab: ldc2_w 3858743780910333078
      // 0bae: lload 3
      // 0baf: lxor
      // 0bb0: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb5: iastore
      // 0bb6: dup
      // 0bb7: sipush 19166
      // 0bba: ldc2_w 8619452952695444767
      // 0bbd: lload 3
      // 0bbe: lxor
      // 0bbf: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc4: sipush 19984
      // 0bc7: ldc2_w 2259153478913528275
      // 0bca: lload 3
      // 0bcb: lxor
      // 0bcc: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd1: iastore
      // 0bd2: dup
      // 0bd3: sipush 27480
      // 0bd6: ldc2_w 3046521150647350462
      // 0bd9: lload 3
      // 0bda: lxor
      // 0bdb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be0: sipush 17879
      // 0be3: ldc2_w 2037275681556240917
      // 0be6: lload 3
      // 0be7: lxor
      // 0be8: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bed: iastore
      // 0bee: dup
      // 0bef: sipush 6069
      // 0bf2: ldc2_w 5562888685391726707
      // 0bf5: lload 3
      // 0bf6: lxor
      // 0bf7: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bfc: sipush 30683
      // 0bff: ldc2_w 7650454602934790150
      // 0c02: lload 3
      // 0c03: lxor
      // 0c04: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c09: iastore
      // 0c0a: dup
      // 0c0b: sipush 2893
      // 0c0e: ldc2_w 2785941029450470589
      // 0c11: lload 3
      // 0c12: lxor
      // 0c13: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c18: sipush 14665
      // 0c1b: ldc2_w 6441786853574796973
      // 0c1e: lload 3
      // 0c1f: lxor
      // 0c20: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c25: iastore
      // 0c26: dup
      // 0c27: sipush 27356
      // 0c2a: ldc2_w 954531416894059818
      // 0c2d: lload 3
      // 0c2e: lxor
      // 0c2f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c34: sipush 22205
      // 0c37: ldc2_w 8033396401205217648
      // 0c3a: lload 3
      // 0c3b: lxor
      // 0c3c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c41: iastore
      // 0c42: ldc2_w 8155171119123041757
      // 0c45: lload 3
      // 0c46: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4b: invokespecial a/bJ.<init> (La/N9;)V
      // 0c4e: ldc2_w 10.0
      // 0c51: ldc2_w 8157828838647231664
      // 0c54: lload 3
      // 0c55: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5a: dconst_0
      // 0c5b: ldc2_w 8158355101235164694
      // 0c5e: lload 3
      // 0c5f: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c64: ldc2_w 2000.0
      // 0c67: ldc2_w 8156119152444238585
      // 0c6a: lload 3
      // 0c6b: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c70: dconst_0
      // 0c71: dconst_0
      // 0c72: ldc2_w 8157596493324212129
      // 0c75: lload 3
      // 0c76: invokedynamic ö (Ljava/lang/Object;DDJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7b: sipush 14326
      // 0c7e: ldc2_w 7070124604838638316
      // 0c81: lload 3
      // 0c82: lxor
      // 0c83: invokedynamic j (IJ)Ljava/lang/String; bsm=a/hw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c88: ldc2_w 8158847974863575029
      // 0c8b: lload 3
      // 0c8c: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c91: putfield a/hw.Z La/bJ;
      // 0c94: aload 0
      // 0c95: new a/bu
      // 0c98: dup
      // 0c99: sipush 27480
      // 0c9c: ldc2_w 3046521150647350462
      // 0c9f: lload 3
      // 0ca0: lxor
      // 0ca1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca6: newarray 10
      // 0ca8: dup
      // 0ca9: bipush 0
      // 0caa: sipush 14543
      // 0cad: ldc2_w 304083099819697924
      // 0cb0: lload 3
      // 0cb1: lxor
      // 0cb2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb7: iastore
      // 0cb8: dup
      // 0cb9: bipush 1
      // 0cba: sipush 14665
      // 0cbd: ldc2_w 6441786853574796973
      // 0cc0: lload 3
      // 0cc1: lxor
      // 0cc2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc7: iastore
      // 0cc8: dup
      // 0cc9: bipush 2
      // 0cca: sipush 17158
      // 0ccd: ldc2_w 4094876296906841306
      // 0cd0: lload 3
      // 0cd1: lxor
      // 0cd2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd7: iastore
      // 0cd8: dup
      // 0cd9: bipush 3
      // 0cda: sipush 26865
      // 0cdd: ldc2_w 2585208899892983613
      // 0ce0: lload 3
      // 0ce1: lxor
      // 0ce2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce7: iastore
      // 0ce8: dup
      // 0ce9: bipush 4
      // 0cea: sipush 9075
      // 0ced: ldc2_w 3858743780910333078
      // 0cf0: lload 3
      // 0cf1: lxor
      // 0cf2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf7: iastore
      // 0cf8: dup
      // 0cf9: bipush 5
      // 0cfa: sipush 14543
      // 0cfd: ldc2_w 304083099819697924
      // 0d00: lload 3
      // 0d01: lxor
      // 0d02: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d07: iastore
      // 0d08: dup
      // 0d09: sipush 23809
      // 0d0c: ldc2_w 7706275263939576555
      // 0d0f: lload 3
      // 0d10: lxor
      // 0d11: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d16: sipush 24723
      // 0d19: ldc2_w 7466394760343469900
      // 0d1c: lload 3
      // 0d1d: lxor
      // 0d1e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d23: iastore
      // 0d24: dup
      // 0d25: sipush 21515
      // 0d28: ldc2_w 667244800844237813
      // 0d2b: lload 3
      // 0d2c: lxor
      // 0d2d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d32: sipush 17158
      // 0d35: ldc2_w 4094876296906841306
      // 0d38: lload 3
      // 0d39: lxor
      // 0d3a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3f: iastore
      // 0d40: dup
      // 0d41: sipush 30170
      // 0d44: ldc2_w 8173606252299921928
      // 0d47: lload 3
      // 0d48: lxor
      // 0d49: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4e: sipush 30683
      // 0d51: ldc2_w 7650454602934790150
      // 0d54: lload 3
      // 0d55: lxor
      // 0d56: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5b: iastore
      // 0d5c: dup
      // 0d5d: sipush 19166
      // 0d60: ldc2_w 8619452952695444767
      // 0d63: lload 3
      // 0d64: lxor
      // 0d65: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6a: sipush 17879
      // 0d6d: ldc2_w 2037275681556240917
      // 0d70: lload 3
      // 0d71: lxor
      // 0d72: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d77: iastore
      // 0d78: ldc2_w 8155171119123041757
      // 0d7b: lload 3
      // 0d7c: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d81: invokespecial a/bu.<init> (La/N9;)V
      // 0d84: putfield a/hw.F La/bu;
      // 0d87: aload 0
      // 0d88: new a/rR
      // 0d8b: dup
      // 0d8c: aload 0
      // 0d8d: getfield a/hw.F La/bu;
      // 0d90: sipush 19166
      // 0d93: ldc2_w 8619452952695444767
      // 0d96: lload 3
      // 0d97: lxor
      // 0d98: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9d: newarray 10
      // 0d9f: dup
      // 0da0: bipush 0
      // 0da1: sipush 28812
      // 0da4: ldc2_w 1803696781227470683
      // 0da7: lload 3
      // 0da8: lxor
      // 0da9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dae: iastore
      // 0daf: dup
      // 0db0: bipush 1
      // 0db1: sipush 26865
      // 0db4: ldc2_w 2585208899892983613
      // 0db7: lload 3
      // 0db8: lxor
      // 0db9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dbe: iastore
      // 0dbf: dup
      // 0dc0: bipush 2
      // 0dc1: sipush 26865
      // 0dc4: ldc2_w 2585208899892983613
      // 0dc7: lload 3
      // 0dc8: lxor
      // 0dc9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dce: iastore
      // 0dcf: dup
      // 0dd0: bipush 3
      // 0dd1: sipush 14665
      // 0dd4: ldc2_w 6441786853574796973
      // 0dd7: lload 3
      // 0dd8: lxor
      // 0dd9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dde: iastore
      // 0ddf: dup
      // 0de0: bipush 4
      // 0de1: sipush 26717
      // 0de4: ldc2_w 1469052671018776462
      // 0de7: lload 3
      // 0de8: lxor
      // 0de9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dee: iastore
      // 0def: dup
      // 0df0: bipush 5
      // 0df1: sipush 12071
      // 0df4: ldc2_w 6226825722595700991
      // 0df7: lload 3
      // 0df8: lxor
      // 0df9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dfe: iastore
      // 0dff: dup
      // 0e00: sipush 23809
      // 0e03: ldc2_w 7706275263939576555
      // 0e06: lload 3
      // 0e07: lxor
      // 0e08: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0d: sipush 17158
      // 0e10: ldc2_w 4094876296906841306
      // 0e13: lload 3
      // 0e14: lxor
      // 0e15: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1a: iastore
      // 0e1b: dup
      // 0e1c: sipush 21515
      // 0e1f: ldc2_w 667244800844237813
      // 0e22: lload 3
      // 0e23: lxor
      // 0e24: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e29: sipush 26222
      // 0e2c: ldc2_w 554947986190449030
      // 0e2f: lload 3
      // 0e30: lxor
      // 0e31: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e36: iastore
      // 0e37: dup
      // 0e38: sipush 30170
      // 0e3b: ldc2_w 8173606252299921928
      // 0e3e: lload 3
      // 0e3f: lxor
      // 0e40: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e45: sipush 30667
      // 0e48: ldc2_w 1057203911598975010
      // 0e4b: lload 3
      // 0e4c: lxor
      // 0e4d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e52: iastore
      // 0e53: ldc2_w 8155171119123041757
      // 0e56: lload 3
      // 0e57: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5c: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 0e5f: putfield a/hw.u La/rR;
      // 0e62: aload 0
      // 0e63: new a/rR
      // 0e66: dup
      // 0e67: aload 0
      // 0e68: getfield a/hw.F La/bu;
      // 0e6b: sipush 27480
      // 0e6e: ldc2_w 3046521150647350462
      // 0e71: lload 3
      // 0e72: lxor
      // 0e73: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e78: newarray 10
      // 0e7a: dup
      // 0e7b: bipush 0
      // 0e7c: sipush 30596
      // 0e7f: ldc2_w 8404326264866318417
      // 0e82: lload 3
      // 0e83: lxor
      // 0e84: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e89: iastore
      // 0e8a: dup
      // 0e8b: bipush 1
      // 0e8c: sipush 5196
      // 0e8f: ldc2_w 6699296628809649033
      // 0e92: lload 3
      // 0e93: lxor
      // 0e94: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e99: iastore
      // 0e9a: dup
      // 0e9b: bipush 2
      // 0e9c: sipush 17158
      // 0e9f: ldc2_w 4094876296906841306
      // 0ea2: lload 3
      // 0ea3: lxor
      // 0ea4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea9: iastore
      // 0eaa: dup
      // 0eab: bipush 3
      // 0eac: sipush 26222
      // 0eaf: ldc2_w 554947986190449030
      // 0eb2: lload 3
      // 0eb3: lxor
      // 0eb4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb9: iastore
      // 0eba: dup
      // 0ebb: bipush 4
      // 0ebc: sipush 30667
      // 0ebf: ldc2_w 1057203911598975010
      // 0ec2: lload 3
      // 0ec3: lxor
      // 0ec4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec9: iastore
      // 0eca: dup
      // 0ecb: bipush 5
      // 0ecc: sipush 9075
      // 0ecf: ldc2_w 3858743780910333078
      // 0ed2: lload 3
      // 0ed3: lxor
      // 0ed4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed9: iastore
      // 0eda: dup
      // 0edb: sipush 23809
      // 0ede: ldc2_w 7706275263939576555
      // 0ee1: lload 3
      // 0ee2: lxor
      // 0ee3: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee8: bipush 120
      // 0eea: ldc2_w 6088938154047987632
      // 0eed: lload 3
      // 0eee: lxor
      // 0eef: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef4: iastore
      // 0ef5: dup
      // 0ef6: sipush 21515
      // 0ef9: ldc2_w 667244800844237813
      // 0efc: lload 3
      // 0efd: lxor
      // 0efe: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f03: sipush 26865
      // 0f06: ldc2_w 2585208899892983613
      // 0f09: lload 3
      // 0f0a: lxor
      // 0f0b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f10: iastore
      // 0f11: dup
      // 0f12: sipush 30170
      // 0f15: ldc2_w 8173606252299921928
      // 0f18: lload 3
      // 0f19: lxor
      // 0f1a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1f: sipush 17879
      // 0f22: ldc2_w 2037275681556240917
      // 0f25: lload 3
      // 0f26: lxor
      // 0f27: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2c: iastore
      // 0f2d: dup
      // 0f2e: sipush 19166
      // 0f31: ldc2_w 8619452952695444767
      // 0f34: lload 3
      // 0f35: lxor
      // 0f36: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3b: sipush 26178
      // 0f3e: ldc2_w 8981621312089504186
      // 0f41: lload 3
      // 0f42: lxor
      // 0f43: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f48: iastore
      // 0f49: ldc2_w 8155171119123041757
      // 0f4c: lload 3
      // 0f4d: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f52: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 0f55: putfield a/hw.J La/rR;
      // 0f58: ifeq 23da
      // 0f5b: aload 0
      // 0f5c: new a/rR
      // 0f5f: dup
      // 0f60: aload 0
      // 0f61: getfield a/hw.F La/bu;
      // 0f64: sipush 9628
      // 0f67: ldc2_w 8797733283940760156
      // 0f6a: lload 3
      // 0f6b: lxor
      // 0f6c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f71: newarray 10
      // 0f73: dup
      // 0f74: bipush 0
      // 0f75: sipush 20864
      // 0f78: ldc2_w 5084708352729681521
      // 0f7b: lload 3
      // 0f7c: lxor
      // 0f7d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f82: iastore
      // 0f83: dup
      // 0f84: bipush 1
      // 0f85: sipush 21027
      // 0f88: ldc2_w 2987092830425058755
      // 0f8b: lload 3
      // 0f8c: lxor
      // 0f8d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f92: iastore
      // 0f93: dup
      // 0f94: bipush 2
      // 0f95: sipush 17879
      // 0f98: ldc2_w 2037275681556240917
      // 0f9b: lload 3
      // 0f9c: lxor
      // 0f9d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa2: iastore
      // 0fa3: dup
      // 0fa4: bipush 3
      // 0fa5: sipush 14665
      // 0fa8: ldc2_w 6441786853574796973
      // 0fab: lload 3
      // 0fac: lxor
      // 0fad: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb2: iastore
      // 0fb3: dup
      // 0fb4: bipush 4
      // 0fb5: sipush 12071
      // 0fb8: ldc2_w 6226825722595700991
      // 0fbb: lload 3
      // 0fbc: lxor
      // 0fbd: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc2: iastore
      // 0fc3: dup
      // 0fc4: bipush 5
      // 0fc5: sipush 17158
      // 0fc8: ldc2_w 4094876296906841306
      // 0fcb: lload 3
      // 0fcc: lxor
      // 0fcd: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd2: iastore
      // 0fd3: dup
      // 0fd4: sipush 23809
      // 0fd7: ldc2_w 7706275263939576555
      // 0fda: lload 3
      // 0fdb: lxor
      // 0fdc: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe1: sipush 26222
      // 0fe4: ldc2_w 554947986190449030
      // 0fe7: lload 3
      // 0fe8: lxor
      // 0fe9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fee: iastore
      // 0fef: dup
      // 0ff0: sipush 21515
      // 0ff3: ldc2_w 667244800844237813
      // 0ff6: lload 3
      // 0ff7: lxor
      // 0ff8: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ffd: sipush 30667
      // 1000: ldc2_w 1057203911598975010
      // 1003: lload 3
      // 1004: lxor
      // 1005: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100a: iastore
      // 100b: dup
      // 100c: sipush 30170
      // 100f: ldc2_w 8173606252299921928
      // 1012: lload 3
      // 1013: lxor
      // 1014: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1019: sipush 9075
      // 101c: ldc2_w 3858743780910333078
      // 101f: lload 3
      // 1020: lxor
      // 1021: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1026: iastore
      // 1027: dup
      // 1028: sipush 19166
      // 102b: ldc2_w 8619452952695444767
      // 102e: lload 3
      // 102f: lxor
      // 1030: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1035: sipush 20864
      // 1038: ldc2_w 5084708352729681521
      // 103b: lload 3
      // 103c: lxor
      // 103d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1042: iastore
      // 1043: dup
      // 1044: sipush 27480
      // 1047: ldc2_w 3046521150647350462
      // 104a: lload 3
      // 104b: lxor
      // 104c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1051: sipush 30683
      // 1054: ldc2_w 7650454602934790150
      // 1057: lload 3
      // 1058: lxor
      // 1059: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105e: iastore
      // 105f: dup
      // 1060: sipush 6069
      // 1063: ldc2_w 5562888685391726707
      // 1066: lload 3
      // 1067: lxor
      // 1068: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106d: sipush 18511
      // 1070: ldc2_w 6769951541627361172
      // 1073: lload 3
      // 1074: lxor
      // 1075: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107a: iastore
      // 107b: dup
      // 107c: sipush 2893
      // 107f: ldc2_w 2785941029450470589
      // 1082: lload 3
      // 1083: lxor
      // 1084: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1089: sipush 26717
      // 108c: ldc2_w 1469052671018776462
      // 108f: lload 3
      // 1090: lxor
      // 1091: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1096: iastore
      // 1097: dup
      // 1098: sipush 27356
      // 109b: ldc2_w 954531416894059818
      // 109e: lload 3
      // 109f: lxor
      // 10a0: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a5: sipush 12071
      // 10a8: ldc2_w 6226825722595700991
      // 10ab: lload 3
      // 10ac: lxor
      // 10ad: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b2: iastore
      // 10b3: ldc2_w 8155171119123041757
      // 10b6: lload 3
      // 10b7: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10bc: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 10bf: putfield a/hw.s La/rR;
      // 10c2: aload 0
      // 10c3: new a/AI
      // 10c6: dup
      // 10c7: aload 0
      // 10c8: sipush 23156
      // 10cb: ldc2_w 842543923834848655
      // 10ce: lload 3
      // 10cf: lxor
      // 10d0: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d5: newarray 10
      // 10d7: dup
      // 10d8: bipush 0
      // 10d9: sipush 6374
      // 10dc: ldc2_w 7898490385426532159
      // 10df: lload 3
      // 10e0: lxor
      // 10e1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e6: iastore
      // 10e7: dup
      // 10e8: bipush 1
      // 10e9: sipush 17158
      // 10ec: ldc2_w 4094876296906841306
      // 10ef: lload 3
      // 10f0: lxor
      // 10f1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f6: iastore
      // 10f7: dup
      // 10f8: bipush 2
      // 10f9: sipush 30683
      // 10fc: ldc2_w 7650454602934790150
      // 10ff: lload 3
      // 1100: lxor
      // 1101: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1106: iastore
      // 1107: dup
      // 1108: bipush 3
      // 1109: sipush 17879
      // 110c: ldc2_w 2037275681556240917
      // 110f: lload 3
      // 1110: lxor
      // 1111: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1116: iastore
      // 1117: dup
      // 1118: bipush 4
      // 1119: sipush 26222
      // 111c: ldc2_w 554947986190449030
      // 111f: lload 3
      // 1120: lxor
      // 1121: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1126: iastore
      // 1127: dup
      // 1128: bipush 5
      // 1129: sipush 26865
      // 112c: ldc2_w 2585208899892983613
      // 112f: lload 3
      // 1130: lxor
      // 1131: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1136: iastore
      // 1137: dup
      // 1138: sipush 23809
      // 113b: ldc2_w 7706275263939576555
      // 113e: lload 3
      // 113f: lxor
      // 1140: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1145: sipush 9075
      // 1148: ldc2_w 3858743780910333078
      // 114b: lload 3
      // 114c: lxor
      // 114d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1152: iastore
      // 1153: dup
      // 1154: sipush 21515
      // 1157: ldc2_w 667244800844237813
      // 115a: lload 3
      // 115b: lxor
      // 115c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1161: sipush 20864
      // 1164: ldc2_w 5084708352729681521
      // 1167: lload 3
      // 1168: lxor
      // 1169: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116e: iastore
      // 116f: dup
      // 1170: sipush 30170
      // 1173: ldc2_w 8173606252299921928
      // 1176: lload 3
      // 1177: lxor
      // 1178: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117d: sipush 17879
      // 1180: ldc2_w 2037275681556240917
      // 1183: lload 3
      // 1184: lxor
      // 1185: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118a: iastore
      // 118b: dup
      // 118c: sipush 19166
      // 118f: ldc2_w 8619452952695444767
      // 1192: lload 3
      // 1193: lxor
      // 1194: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1199: sipush 24723
      // 119c: ldc2_w 7466394760343469900
      // 119f: lload 3
      // 11a0: lxor
      // 11a1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a6: iastore
      // 11a7: dup
      // 11a8: sipush 27480
      // 11ab: ldc2_w 3046521150647350462
      // 11ae: lload 3
      // 11af: lxor
      // 11b0: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b5: sipush 14665
      // 11b8: ldc2_w 6441786853574796973
      // 11bb: lload 3
      // 11bc: lxor
      // 11bd: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c2: iastore
      // 11c3: dup
      // 11c4: sipush 6069
      // 11c7: ldc2_w 5562888685391726707
      // 11ca: lload 3
      // 11cb: lxor
      // 11cc: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d1: sipush 9783
      // 11d4: ldc2_w 4239920532266875373
      // 11d7: lload 3
      // 11d8: lxor
      // 11d9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11de: iastore
      // 11df: dup
      // 11e0: sipush 2893
      // 11e3: ldc2_w 2785941029450470589
      // 11e6: lload 3
      // 11e7: lxor
      // 11e8: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11ed: sipush 17158
      // 11f0: ldc2_w 4094876296906841306
      // 11f3: lload 3
      // 11f4: lxor
      // 11f5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11fa: iastore
      // 11fb: dup
      // 11fc: sipush 27356
      // 11ff: ldc2_w 954531416894059818
      // 1202: lload 3
      // 1203: lxor
      // 1204: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1209: sipush 18511
      // 120c: ldc2_w 6769951541627361172
      // 120f: lload 3
      // 1210: lxor
      // 1211: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1216: iastore
      // 1217: dup
      // 1218: sipush 9628
      // 121b: ldc2_w 8797733283940760156
      // 121e: lload 3
      // 121f: lxor
      // 1220: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1225: sipush 21027
      // 1228: ldc2_w 2987092830425058755
      // 122b: lload 3
      // 122c: lxor
      // 122d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1232: iastore
      // 1233: ldc2_w 8155171119123041757
      // 1236: lload 3
      // 1237: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123c: invokespecial a/AI.<init> (La/xr;La/N9;)V
      // 123f: bipush 2
      // 1240: anewarray 265
      // 1243: dup
      // 1244: bipush 0
      // 1245: aload 0
      // 1246: getfield a/hw.Z La/bJ;
      // 1249: aastore
      // 124a: dup
      // 124b: bipush 1
      // 124c: aload 0
      // 124d: getfield a/hw.F La/bu;
      // 1250: aastore
      // 1251: ldc2_w 8156855630798524240
      // 1254: lload 3
      // 1255: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AI; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125a: putfield a/hw.v La/AI;
      // 125d: aload 0
      // 125e: new a/AQ
      // 1261: dup
      // 1262: aload 0
      // 1263: sipush 27356
      // 1266: ldc2_w 954531416894059818
      // 1269: lload 3
      // 126a: lxor
      // 126b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1270: newarray 10
      // 1272: dup
      // 1273: bipush 0
      // 1274: sipush 31711
      // 1277: ldc2_w 2998942319519474728
      // 127a: lload 3
      // 127b: lxor
      // 127c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1281: iastore
      // 1282: dup
      // 1283: bipush 1
      // 1284: sipush 17879
      // 1287: ldc2_w 2037275681556240917
      // 128a: lload 3
      // 128b: lxor
      // 128c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1291: iastore
      // 1292: dup
      // 1293: bipush 2
      // 1294: sipush 5462
      // 1297: ldc2_w 7756704269530876581
      // 129a: lload 3
      // 129b: lxor
      // 129c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a1: iastore
      // 12a2: dup
      // 12a3: bipush 3
      // 12a4: sipush 25785
      // 12a7: ldc2_w 8165961725689740123
      // 12aa: lload 3
      // 12ab: lxor
      // 12ac: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b1: iastore
      // 12b2: dup
      // 12b3: bipush 4
      // 12b4: sipush 17158
      // 12b7: ldc2_w 4094876296906841306
      // 12ba: lload 3
      // 12bb: lxor
      // 12bc: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c1: iastore
      // 12c2: dup
      // 12c3: bipush 5
      // 12c4: sipush 21027
      // 12c7: ldc2_w 2987092830425058755
      // 12ca: lload 3
      // 12cb: lxor
      // 12cc: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d1: iastore
      // 12d2: dup
      // 12d3: sipush 23809
      // 12d6: ldc2_w 7706275263939576555
      // 12d9: lload 3
      // 12da: lxor
      // 12db: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e0: sipush 17879
      // 12e3: ldc2_w 2037275681556240917
      // 12e6: lload 3
      // 12e7: lxor
      // 12e8: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12ed: iastore
      // 12ee: dup
      // 12ef: sipush 21515
      // 12f2: ldc2_w 667244800844237813
      // 12f5: lload 3
      // 12f6: lxor
      // 12f7: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12fc: sipush 9075
      // 12ff: ldc2_w 3858743780910333078
      // 1302: lload 3
      // 1303: lxor
      // 1304: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1309: iastore
      // 130a: dup
      // 130b: sipush 30170
      // 130e: ldc2_w 8173606252299921928
      // 1311: lload 3
      // 1312: lxor
      // 1313: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1318: sipush 6062
      // 131b: ldc2_w 8251846112595855452
      // 131e: lload 3
      // 131f: lxor
      // 1320: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1325: iastore
      // 1326: dup
      // 1327: sipush 19166
      // 132a: ldc2_w 8619452952695444767
      // 132d: lload 3
      // 132e: lxor
      // 132f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1334: sipush 18511
      // 1337: ldc2_w 6769951541627361172
      // 133a: lload 3
      // 133b: lxor
      // 133c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1341: iastore
      // 1342: dup
      // 1343: sipush 27480
      // 1346: ldc2_w 3046521150647350462
      // 1349: lload 3
      // 134a: lxor
      // 134b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1350: sipush 9783
      // 1353: ldc2_w 4239920532266875373
      // 1356: lload 3
      // 1357: lxor
      // 1358: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135d: iastore
      // 135e: dup
      // 135f: sipush 6069
      // 1362: ldc2_w 5562888685391726707
      // 1365: lload 3
      // 1366: lxor
      // 1367: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136c: sipush 17879
      // 136f: ldc2_w 2037275681556240917
      // 1372: lload 3
      // 1373: lxor
      // 1374: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1379: iastore
      // 137a: dup
      // 137b: sipush 2893
      // 137e: ldc2_w 2785941029450470589
      // 1381: lload 3
      // 1382: lxor
      // 1383: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1388: sipush 21027
      // 138b: ldc2_w 2987092830425058755
      // 138e: lload 3
      // 138f: lxor
      // 1390: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1395: iastore
      // 1396: ldc2_w 8155171119123041757
      // 1399: lload 3
      // 139a: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139f: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 13a2: putfield a/hw.L La/AQ;
      // 13a5: aload 0
      // 13a6: new a/bZ
      // 13a9: dup
      // 13aa: aload 0
      // 13ab: sipush 27480
      // 13ae: ldc2_w 3046521150647350462
      // 13b1: lload 3
      // 13b2: lxor
      // 13b3: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b8: newarray 10
      // 13ba: dup
      // 13bb: bipush 0
      // 13bc: sipush 6062
      // 13bf: ldc2_w 8251846112595855452
      // 13c2: lload 3
      // 13c3: lxor
      // 13c4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c9: iastore
      // 13ca: dup
      // 13cb: bipush 1
      // 13cc: sipush 18511
      // 13cf: ldc2_w 6769951541627361172
      // 13d2: lload 3
      // 13d3: lxor
      // 13d4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d9: iastore
      // 13da: dup
      // 13db: bipush 2
      // 13dc: sipush 9783
      // 13df: ldc2_w 4239920532266875373
      // 13e2: lload 3
      // 13e3: lxor
      // 13e4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e9: iastore
      // 13ea: dup
      // 13eb: bipush 3
      // 13ec: sipush 17879
      // 13ef: ldc2_w 2037275681556240917
      // 13f2: lload 3
      // 13f3: lxor
      // 13f4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f9: iastore
      // 13fa: dup
      // 13fb: bipush 4
      // 13fc: sipush 21027
      // 13ff: ldc2_w 2987092830425058755
      // 1402: lload 3
      // 1403: lxor
      // 1404: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1409: iastore
      // 140a: dup
      // 140b: bipush 5
      // 140c: sipush 9075
      // 140f: ldc2_w 3858743780910333078
      // 1412: lload 3
      // 1413: lxor
      // 1414: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1419: iastore
      // 141a: dup
      // 141b: sipush 23809
      // 141e: ldc2_w 7706275263939576555
      // 1421: lload 3
      // 1422: lxor
      // 1423: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1428: sipush 2904
      // 142b: ldc2_w 976254592341890233
      // 142e: lload 3
      // 142f: lxor
      // 1430: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1435: iastore
      // 1436: dup
      // 1437: sipush 21515
      // 143a: ldc2_w 667244800844237813
      // 143d: lload 3
      // 143e: lxor
      // 143f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1444: sipush 18511
      // 1447: ldc2_w 6769951541627361172
      // 144a: lload 3
      // 144b: lxor
      // 144c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1451: iastore
      // 1452: dup
      // 1453: sipush 30170
      // 1456: ldc2_w 8173606252299921928
      // 1459: lload 3
      // 145a: lxor
      // 145b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1460: sipush 29797
      // 1463: ldc2_w 5887482614323227569
      // 1466: lload 3
      // 1467: lxor
      // 1468: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146d: iastore
      // 146e: dup
      // 146f: sipush 19166
      // 1472: ldc2_w 8619452952695444767
      // 1475: lload 3
      // 1476: lxor
      // 1477: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147c: sipush 17879
      // 147f: ldc2_w 2037275681556240917
      // 1482: lload 3
      // 1483: lxor
      // 1484: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1489: iastore
      // 148a: ldc2_w 8155171119123041757
      // 148d: lload 3
      // 148e: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1493: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 1496: putfield a/hw.c La/bZ;
      // 1499: aload 0
      // 149a: new a/ri
      // 149d: dup
      // 149e: aload 0
      // 149f: getfield a/hw.c La/bZ;
      // 14a2: sipush 9628
      // 14a5: ldc2_w 8797733283940760156
      // 14a8: lload 3
      // 14a9: lxor
      // 14aa: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14af: newarray 10
      // 14b1: dup
      // 14b2: bipush 0
      // 14b3: sipush 6062
      // 14b6: ldc2_w 8251846112595855452
      // 14b9: lload 3
      // 14ba: lxor
      // 14bb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c0: iastore
      // 14c1: dup
      // 14c2: bipush 1
      // 14c3: sipush 18511
      // 14c6: ldc2_w 6769951541627361172
      // 14c9: lload 3
      // 14ca: lxor
      // 14cb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d0: iastore
      // 14d1: dup
      // 14d2: bipush 2
      // 14d3: sipush 9783
      // 14d6: ldc2_w 4239920532266875373
      // 14d9: lload 3
      // 14da: lxor
      // 14db: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e0: iastore
      // 14e1: dup
      // 14e2: bipush 3
      // 14e3: sipush 17879
      // 14e6: ldc2_w 2037275681556240917
      // 14e9: lload 3
      // 14ea: lxor
      // 14eb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f0: iastore
      // 14f1: dup
      // 14f2: bipush 4
      // 14f3: sipush 21027
      // 14f6: ldc2_w 2987092830425058755
      // 14f9: lload 3
      // 14fa: lxor
      // 14fb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1500: iastore
      // 1501: dup
      // 1502: bipush 5
      // 1503: sipush 9075
      // 1506: ldc2_w 3858743780910333078
      // 1509: lload 3
      // 150a: lxor
      // 150b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1510: iastore
      // 1511: dup
      // 1512: sipush 23809
      // 1515: ldc2_w 7706275263939576555
      // 1518: lload 3
      // 1519: lxor
      // 151a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151f: sipush 2904
      // 1522: ldc2_w 976254592341890233
      // 1525: lload 3
      // 1526: lxor
      // 1527: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152c: iastore
      // 152d: dup
      // 152e: sipush 21515
      // 1531: ldc2_w 667244800844237813
      // 1534: lload 3
      // 1535: lxor
      // 1536: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153b: sipush 14665
      // 153e: ldc2_w 6441786853574796973
      // 1541: lload 3
      // 1542: lxor
      // 1543: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1548: iastore
      // 1549: dup
      // 154a: sipush 30170
      // 154d: ldc2_w 8173606252299921928
      // 1550: lload 3
      // 1551: lxor
      // 1552: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1557: sipush 26222
      // 155a: ldc2_w 554947986190449030
      // 155d: lload 3
      // 155e: lxor
      // 155f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1564: iastore
      // 1565: dup
      // 1566: sipush 19166
      // 1569: ldc2_w 8619452952695444767
      // 156c: lload 3
      // 156d: lxor
      // 156e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1573: sipush 25785
      // 1576: ldc2_w 8165961725689740123
      // 1579: lload 3
      // 157a: lxor
      // 157b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1580: iastore
      // 1581: dup
      // 1582: sipush 27480
      // 1585: ldc2_w 3046521150647350462
      // 1588: lload 3
      // 1589: lxor
      // 158a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158f: sipush 14665
      // 1592: ldc2_w 6441786853574796973
      // 1595: lload 3
      // 1596: lxor
      // 1597: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159c: iastore
      // 159d: dup
      // 159e: sipush 6069
      // 15a1: ldc2_w 5562888685391726707
      // 15a4: lload 3
      // 15a5: lxor
      // 15a6: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15ab: sipush 30683
      // 15ae: ldc2_w 7650454602934790150
      // 15b1: lload 3
      // 15b2: lxor
      // 15b3: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b8: iastore
      // 15b9: dup
      // 15ba: sipush 2893
      // 15bd: ldc2_w 2785941029450470589
      // 15c0: lload 3
      // 15c1: lxor
      // 15c2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c7: sipush 30683
      // 15ca: ldc2_w 7650454602934790150
      // 15cd: lload 3
      // 15ce: lxor
      // 15cf: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d4: iastore
      // 15d5: dup
      // 15d6: sipush 27356
      // 15d9: ldc2_w 954531416894059818
      // 15dc: lload 3
      // 15dd: lxor
      // 15de: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e3: sipush 22205
      // 15e6: ldc2_w 8033396401205217648
      // 15e9: lload 3
      // 15ea: lxor
      // 15eb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f0: iastore
      // 15f1: ldc2_w 8155171119123041757
      // 15f4: lload 3
      // 15f5: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15fa: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 15fd: putfield a/hw.z La/ri;
      // 1600: aload 0
      // 1601: new a/ri
      // 1604: dup
      // 1605: aload 0
      // 1606: getfield a/hw.c La/bZ;
      // 1609: sipush 9628
      // 160c: ldc2_w 8797733283940760156
      // 160f: lload 3
      // 1610: lxor
      // 1611: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1616: newarray 10
      // 1618: dup
      // 1619: bipush 0
      // 161a: sipush 6374
      // 161d: ldc2_w 7898490385426532159
      // 1620: lload 3
      // 1621: lxor
      // 1622: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1627: iastore
      // 1628: dup
      // 1629: bipush 1
      // 162a: sipush 17158
      // 162d: ldc2_w 4094876296906841306
      // 1630: lload 3
      // 1631: lxor
      // 1632: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1637: iastore
      // 1638: dup
      // 1639: bipush 2
      // 163a: sipush 26178
      // 163d: ldc2_w 8981621312089504186
      // 1640: lload 3
      // 1641: lxor
      // 1642: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1647: iastore
      // 1648: dup
      // 1649: bipush 3
      // 164a: sipush 25785
      // 164d: ldc2_w 8165961725689740123
      // 1650: lload 3
      // 1651: lxor
      // 1652: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1657: iastore
      // 1658: dup
      // 1659: bipush 4
      // 165a: sipush 30683
      // 165d: ldc2_w 7650454602934790150
      // 1660: lload 3
      // 1661: lxor
      // 1662: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1667: iastore
      // 1668: dup
      // 1669: bipush 5
      // 166a: sipush 14665
      // 166d: ldc2_w 6441786853574796973
      // 1670: lload 3
      // 1671: lxor
      // 1672: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1677: iastore
      // 1678: dup
      // 1679: sipush 23809
      // 167c: ldc2_w 7706275263939576555
      // 167f: lload 3
      // 1680: lxor
      // 1681: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1686: sipush 26865
      // 1689: ldc2_w 2585208899892983613
      // 168c: lload 3
      // 168d: lxor
      // 168e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1693: iastore
      // 1694: dup
      // 1695: sipush 21515
      // 1698: ldc2_w 667244800844237813
      // 169b: lload 3
      // 169c: lxor
      // 169d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a2: sipush 17879
      // 16a5: ldc2_w 2037275681556240917
      // 16a8: lload 3
      // 16a9: lxor
      // 16aa: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16af: iastore
      // 16b0: dup
      // 16b1: sipush 30170
      // 16b4: ldc2_w 8173606252299921928
      // 16b7: lload 3
      // 16b8: lxor
      // 16b9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16be: sipush 9075
      // 16c1: ldc2_w 3858743780910333078
      // 16c4: lload 3
      // 16c5: lxor
      // 16c6: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16cb: iastore
      // 16cc: dup
      // 16cd: sipush 19166
      // 16d0: ldc2_w 8619452952695444767
      // 16d3: lload 3
      // 16d4: lxor
      // 16d5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16da: sipush 2904
      // 16dd: ldc2_w 976254592341890233
      // 16e0: lload 3
      // 16e1: lxor
      // 16e2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e7: iastore
      // 16e8: dup
      // 16e9: sipush 27480
      // 16ec: ldc2_w 3046521150647350462
      // 16ef: lload 3
      // 16f0: lxor
      // 16f1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f6: sipush 18511
      // 16f9: ldc2_w 6769951541627361172
      // 16fc: lload 3
      // 16fd: lxor
      // 16fe: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1703: iastore
      // 1704: dup
      // 1705: sipush 6069
      // 1708: ldc2_w 5562888685391726707
      // 170b: lload 3
      // 170c: lxor
      // 170d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1712: sipush 25785
      // 1715: ldc2_w 8165961725689740123
      // 1718: lload 3
      // 1719: lxor
      // 171a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171f: iastore
      // 1720: dup
      // 1721: sipush 2893
      // 1724: ldc2_w 2785941029450470589
      // 1727: lload 3
      // 1728: lxor
      // 1729: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172e: sipush 5196
      // 1731: ldc2_w 6699296628809649033
      // 1734: lload 3
      // 1735: lxor
      // 1736: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173b: iastore
      // 173c: dup
      // 173d: sipush 27356
      // 1740: ldc2_w 954531416894059818
      // 1743: lload 3
      // 1744: lxor
      // 1745: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174a: sipush 17879
      // 174d: ldc2_w 2037275681556240917
      // 1750: lload 3
      // 1751: lxor
      // 1752: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1757: iastore
      // 1758: ldc2_w 8155171119123041757
      // 175b: lload 3
      // 175c: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1761: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 1764: putfield a/hw.w La/ri;
      // 1767: aload 0
      // 1768: new a/bZ
      // 176b: dup
      // 176c: sipush 9628
      // 176f: ldc2_w 8797733283940760156
      // 1772: lload 3
      // 1773: lxor
      // 1774: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1779: newarray 10
      // 177b: dup
      // 177c: bipush 0
      // 177d: sipush 2904
      // 1780: ldc2_w 976254592341890233
      // 1783: lload 3
      // 1784: lxor
      // 1785: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178a: iastore
      // 178b: dup
      // 178c: bipush 1
      // 178d: sipush 18511
      // 1790: ldc2_w 6769951541627361172
      // 1793: lload 3
      // 1794: lxor
      // 1795: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179a: iastore
      // 179b: dup
      // 179c: bipush 2
      // 179d: sipush 25785
      // 17a0: ldc2_w 8165961725689740123
      // 17a3: lload 3
      // 17a4: lxor
      // 17a5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17aa: iastore
      // 17ab: dup
      // 17ac: bipush 3
      // 17ad: sipush 5196
      // 17b0: ldc2_w 6699296628809649033
      // 17b3: lload 3
      // 17b4: lxor
      // 17b5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17ba: iastore
      // 17bb: dup
      // 17bc: bipush 4
      // 17bd: sipush 17879
      // 17c0: ldc2_w 2037275681556240917
      // 17c3: lload 3
      // 17c4: lxor
      // 17c5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17ca: iastore
      // 17cb: dup
      // 17cc: bipush 5
      // 17cd: sipush 9075
      // 17d0: ldc2_w 3858743780910333078
      // 17d3: lload 3
      // 17d4: lxor
      // 17d5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17da: iastore
      // 17db: dup
      // 17dc: sipush 23809
      // 17df: ldc2_w 7706275263939576555
      // 17e2: lload 3
      // 17e3: lxor
      // 17e4: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e9: sipush 2904
      // 17ec: ldc2_w 976254592341890233
      // 17ef: lload 3
      // 17f0: lxor
      // 17f1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f6: iastore
      // 17f7: dup
      // 17f8: sipush 21515
      // 17fb: ldc2_w 667244800844237813
      // 17fe: lload 3
      // 17ff: lxor
      // 1800: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1805: sipush 18511
      // 1808: ldc2_w 6769951541627361172
      // 180b: lload 3
      // 180c: lxor
      // 180d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1812: iastore
      // 1813: dup
      // 1814: sipush 30170
      // 1817: ldc2_w 8173606252299921928
      // 181a: lload 3
      // 181b: lxor
      // 181c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1821: sipush 9783
      // 1824: ldc2_w 4239920532266875373
      // 1827: lload 3
      // 1828: lxor
      // 1829: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182e: iastore
      // 182f: dup
      // 1830: sipush 19166
      // 1833: ldc2_w 8619452952695444767
      // 1836: lload 3
      // 1837: lxor
      // 1838: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183d: sipush 17879
      // 1840: ldc2_w 2037275681556240917
      // 1843: lload 3
      // 1844: lxor
      // 1845: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184a: iastore
      // 184b: dup
      // 184c: sipush 27480
      // 184f: ldc2_w 3046521150647350462
      // 1852: lload 3
      // 1853: lxor
      // 1854: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1859: sipush 26178
      // 185c: ldc2_w 8981621312089504186
      // 185f: lload 3
      // 1860: lxor
      // 1861: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1866: iastore
      // 1867: dup
      // 1868: sipush 6069
      // 186b: ldc2_w 5562888685391726707
      // 186e: lload 3
      // 186f: lxor
      // 1870: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1875: sipush 17879
      // 1878: ldc2_w 2037275681556240917
      // 187b: lload 3
      // 187c: lxor
      // 187d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1882: iastore
      // 1883: dup
      // 1884: sipush 2893
      // 1887: ldc2_w 2785941029450470589
      // 188a: lload 3
      // 188b: lxor
      // 188c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1891: sipush 26222
      // 1894: ldc2_w 554947986190449030
      // 1897: lload 3
      // 1898: lxor
      // 1899: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189e: iastore
      // 189f: dup
      // 18a0: sipush 27356
      // 18a3: ldc2_w 954531416894059818
      // 18a6: lload 3
      // 18a7: lxor
      // 18a8: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18ad: sipush 26865
      // 18b0: ldc2_w 2585208899892983613
      // 18b3: lload 3
      // 18b4: lxor
      // 18b5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18ba: iastore
      // 18bb: ldc2_w 8155171119123041757
      // 18be: lload 3
      // 18bf: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c4: invokespecial a/bZ.<init> (La/N9;)V
      // 18c7: putfield a/hw.g La/bZ;
      // 18ca: aload 0
      // 18cb: new a/ri
      // 18ce: dup
      // 18cf: aload 0
      // 18d0: getfield a/hw.g La/bZ;
      // 18d3: sipush 21515
      // 18d6: ldc2_w 667244800844237813
      // 18d9: lload 3
      // 18da: lxor
      // 18db: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e0: newarray 10
      // 18e2: dup
      // 18e3: bipush 0
      // 18e4: sipush 28620
      // 18e7: ldc2_w 3094919586250403858
      // 18ea: lload 3
      // 18eb: lxor
      // 18ec: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f1: iastore
      // 18f2: dup
      // 18f3: bipush 1
      // 18f4: sipush 14665
      // 18f7: ldc2_w 6441786853574796973
      // 18fa: lload 3
      // 18fb: lxor
      // 18fc: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1901: iastore
      // 1902: dup
      // 1903: bipush 2
      // 1904: sipush 26865
      // 1907: ldc2_w 2585208899892983613
      // 190a: lload 3
      // 190b: lxor
      // 190c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1911: iastore
      // 1912: dup
      // 1913: bipush 3
      // 1914: sipush 25785
      // 1917: ldc2_w 8165961725689740123
      // 191a: lload 3
      // 191b: lxor
      // 191c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1921: iastore
      // 1922: dup
      // 1923: bipush 4
      // 1924: sipush 21027
      // 1927: ldc2_w 2987092830425058755
      // 192a: lload 3
      // 192b: lxor
      // 192c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1931: iastore
      // 1932: dup
      // 1933: bipush 5
      // 1934: sipush 14665
      // 1937: ldc2_w 6441786853574796973
      // 193a: lload 3
      // 193b: lxor
      // 193c: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1941: iastore
      // 1942: dup
      // 1943: sipush 23809
      // 1946: ldc2_w 7706275263939576555
      // 1949: lload 3
      // 194a: lxor
      // 194b: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1950: sipush 30683
      // 1953: ldc2_w 7650454602934790150
      // 1956: lload 3
      // 1957: lxor
      // 1958: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195d: iastore
      // 195e: ldc2_w 8155171119123041757
      // 1961: lload 3
      // 1962: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1967: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 196a: ldc2_w 8159045538373230494
      // 196d: lload 3
      // 196e: invokedynamic ö (Ljava/lang/Object;JJ)La/ri; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1973: putfield a/hw.A La/ri;
      // 1976: aload 0
      // 1977: new a/ri
      // 197a: dup
      // 197b: aload 0
      // 197c: getfield a/hw.g La/bZ;
      // 197f: sipush 30170
      // 1982: ldc2_w 8173606252299921928
      // 1985: lload 3
      // 1986: lxor
      // 1987: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198c: newarray 10
      // 198e: dup
      // 198f: bipush 0
      // 1990: sipush 6374
      // 1993: ldc2_w 7898490385426532159
      // 1996: lload 3
      // 1997: lxor
      // 1998: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199d: iastore
      // 199e: dup
      // 199f: bipush 1
      // 19a0: sipush 26865
      // 19a3: ldc2_w 2585208899892983613
      // 19a6: lload 3
      // 19a7: lxor
      // 19a8: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19ad: iastore
      // 19ae: dup
      // 19af: bipush 2
      // 19b0: sipush 21027
      // 19b3: ldc2_w 2987092830425058755
      // 19b6: lload 3
      // 19b7: lxor
      // 19b8: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19bd: iastore
      // 19be: dup
      // 19bf: bipush 3
      // 19c0: sipush 14665
      // 19c3: ldc2_w 6441786853574796973
      // 19c6: lload 3
      // 19c7: lxor
      // 19c8: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19cd: iastore
      // 19ce: dup
      // 19cf: bipush 4
      // 19d0: sipush 17158
      // 19d3: ldc2_w 4094876296906841306
      // 19d6: lload 3
      // 19d7: lxor
      // 19d8: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19dd: iastore
      // 19de: dup
      // 19df: bipush 5
      // 19e0: sipush 30667
      // 19e3: ldc2_w 1057203911598975010
      // 19e6: lload 3
      // 19e7: lxor
      // 19e8: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19ed: iastore
      // 19ee: dup
      // 19ef: sipush 23809
      // 19f2: ldc2_w 7706275263939576555
      // 19f5: lload 3
      // 19f6: lxor
      // 19f7: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19fc: sipush 24723
      // 19ff: ldc2_w 7466394760343469900
      // 1a02: lload 3
      // 1a03: lxor
      // 1a04: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a09: iastore
      // 1a0a: dup
      // 1a0b: sipush 21515
      // 1a0e: ldc2_w 667244800844237813
      // 1a11: lload 3
      // 1a12: lxor
      // 1a13: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a18: sipush 26865
      // 1a1b: ldc2_w 2585208899892983613
      // 1a1e: lload 3
      // 1a1f: lxor
      // 1a20: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a25: iastore
      // 1a26: ldc2_w 8155171119123041757
      // 1a29: lload 3
      // 1a2a: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2f: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 1a32: putfield a/hw.h La/ri;
      // 1a35: aload 0
      // 1a36: new a/bJ
      // 1a39: dup
      // 1a3a: sipush 6069
      // 1a3d: ldc2_w 5562888685391726707
      // 1a40: lload 3
      // 1a41: lxor
      // 1a42: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a47: newarray 10
      // 1a49: dup
      // 1a4a: bipush 0
      // 1a4b: sipush 2904
      // 1a4e: ldc2_w 976254592341890233
      // 1a51: lload 3
      // 1a52: lxor
      // 1a53: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a58: iastore
      // 1a59: dup
      // 1a5a: bipush 1
      // 1a5b: sipush 18511
      // 1a5e: ldc2_w 6769951541627361172
      // 1a61: lload 3
      // 1a62: lxor
      // 1a63: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a68: iastore
      // 1a69: dup
      // 1a6a: bipush 2
      // 1a6b: sipush 25785
      // 1a6e: ldc2_w 8165961725689740123
      // 1a71: lload 3
      // 1a72: lxor
      // 1a73: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a78: iastore
      // 1a79: dup
      // 1a7a: bipush 3
      // 1a7b: sipush 5196
      // 1a7e: ldc2_w 6699296628809649033
      // 1a81: lload 3
      // 1a82: lxor
      // 1a83: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a88: iastore
      // 1a89: dup
      // 1a8a: bipush 4
      // 1a8b: sipush 17879
      // 1a8e: ldc2_w 2037275681556240917
      // 1a91: lload 3
      // 1a92: lxor
      // 1a93: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a98: iastore
      // 1a99: dup
      // 1a9a: bipush 5
      // 1a9b: sipush 9075
      // 1a9e: ldc2_w 3858743780910333078
      // 1aa1: lload 3
      // 1aa2: lxor
      // 1aa3: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa8: iastore
      // 1aa9: dup
      // 1aaa: sipush 23809
      // 1aad: ldc2_w 7706275263939576555
      // 1ab0: lload 3
      // 1ab1: lxor
      // 1ab2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab7: sipush 6374
      // 1aba: ldc2_w 7898490385426532159
      // 1abd: lload 3
      // 1abe: lxor
      // 1abf: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac4: iastore
      // 1ac5: dup
      // 1ac6: sipush 21515
      // 1ac9: ldc2_w 667244800844237813
      // 1acc: lload 3
      // 1acd: lxor
      // 1ace: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad3: sipush 24655
      // 1ad6: ldc2_w 5871624211977486262
      // 1ad9: lload 3
      // 1ada: lxor
      // 1adb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae0: iastore
      // 1ae1: dup
      // 1ae2: sipush 30170
      // 1ae5: ldc2_w 8173606252299921928
      // 1ae8: lload 3
      // 1ae9: lxor
      // 1aea: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aef: sipush 17879
      // 1af2: ldc2_w 2037275681556240917
      // 1af5: lload 3
      // 1af6: lxor
      // 1af7: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1afc: iastore
      // 1afd: dup
      // 1afe: sipush 19166
      // 1b01: ldc2_w 8619452952695444767
      // 1b04: lload 3
      // 1b05: lxor
      // 1b06: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0b: sipush 17879
      // 1b0e: ldc2_w 2037275681556240917
      // 1b11: lload 3
      // 1b12: lxor
      // 1b13: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b18: iastore
      // 1b19: dup
      // 1b1a: sipush 27480
      // 1b1d: ldc2_w 3046521150647350462
      // 1b20: lload 3
      // 1b21: lxor
      // 1b22: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b27: sipush 29797
      // 1b2a: ldc2_w 5887482614323227569
      // 1b2d: lload 3
      // 1b2e: lxor
      // 1b2f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b34: iastore
      // 1b35: ldc2_w 8155171119123041757
      // 1b38: lload 3
      // 1b39: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3e: invokespecial a/bJ.<init> (La/N9;)V
      // 1b41: ldc2_w 10.0
      // 1b44: ldc2_w 8158355101235164694
      // 1b47: lload 3
      // 1b48: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4d: ldc2_w 3000.0
      // 1b50: ldc2_w 8156119152444238585
      // 1b53: lload 3
      // 1b54: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b59: ldc2_w 400.0
      // 1b5c: ldc2_w 600.0
      // 1b5f: ldc2_w 8157596493324212129
      // 1b62: lload 3
      // 1b63: invokedynamic ö (Ljava/lang/Object;DDJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b68: ldc2_w 10.0
      // 1b6b: ldc2_w 8157828838647231664
      // 1b6e: lload 3
      // 1b6f: invokedynamic ö (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b74: sipush 27195
      // 1b77: ldc2_w 2306411334233272096
      // 1b7a: lload 3
      // 1b7b: lxor
      // 1b7c: invokedynamic j (IJ)Ljava/lang/String; bsm=a/hw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b81: ldc2_w 8158847974863575029
      // 1b84: lload 3
      // 1b85: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bJ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8a: putfield a/hw.d La/bJ;
      // 1b8d: aload 0
      // 1b8e: new a/AQ
      // 1b91: dup
      // 1b92: sipush 19166
      // 1b95: ldc2_w 8619452952695444767
      // 1b98: lload 3
      // 1b99: lxor
      // 1b9a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9f: newarray 10
      // 1ba1: dup
      // 1ba2: bipush 0
      // 1ba3: sipush 571
      // 1ba6: ldc2_w 9134446685326073296
      // 1ba9: lload 3
      // 1baa: lxor
      // 1bab: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb0: iastore
      // 1bb1: dup
      // 1bb2: bipush 1
      // 1bb3: sipush 9783
      // 1bb6: ldc2_w 4239920532266875373
      // 1bb9: lload 3
      // 1bba: lxor
      // 1bbb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc0: iastore
      // 1bc1: dup
      // 1bc2: bipush 2
      // 1bc3: sipush 17879
      // 1bc6: ldc2_w 2037275681556240917
      // 1bc9: lload 3
      // 1bca: lxor
      // 1bcb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd0: iastore
      // 1bd1: dup
      // 1bd2: bipush 3
      // 1bd3: sipush 21027
      // 1bd6: ldc2_w 2987092830425058755
      // 1bd9: lload 3
      // 1bda: lxor
      // 1bdb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be0: iastore
      // 1be1: dup
      // 1be2: bipush 4
      // 1be3: sipush 5196
      // 1be6: ldc2_w 6699296628809649033
      // 1be9: lload 3
      // 1bea: lxor
      // 1beb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf0: iastore
      // 1bf1: dup
      // 1bf2: bipush 5
      // 1bf3: sipush 24723
      // 1bf6: ldc2_w 7466394760343469900
      // 1bf9: lload 3
      // 1bfa: lxor
      // 1bfb: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c00: iastore
      // 1c01: dup
      // 1c02: sipush 23809
      // 1c05: ldc2_w 7706275263939576555
      // 1c08: lload 3
      // 1c09: lxor
      // 1c0a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0f: sipush 18511
      // 1c12: ldc2_w 6769951541627361172
      // 1c15: lload 3
      // 1c16: lxor
      // 1c17: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1c: iastore
      // 1c1d: dup
      // 1c1e: sipush 21515
      // 1c21: ldc2_w 667244800844237813
      // 1c24: lload 3
      // 1c25: lxor
      // 1c26: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2b: sipush 18511
      // 1c2e: ldc2_w 6769951541627361172
      // 1c31: lload 3
      // 1c32: lxor
      // 1c33: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c38: iastore
      // 1c39: dup
      // 1c3a: sipush 30170
      // 1c3d: ldc2_w 8173606252299921928
      // 1c40: lload 3
      // 1c41: lxor
      // 1c42: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c47: sipush 26865
      // 1c4a: ldc2_w 2585208899892983613
      // 1c4d: lload 3
      // 1c4e: lxor
      // 1c4f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c54: iastore
      // 1c55: ldc2_w 8155171119123041757
      // 1c58: lload 3
      // 1c59: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5e: invokespecial a/AQ.<init> (La/N9;)V
      // 1c61: putfield a/hw.f La/AQ;
      // 1c64: aload 0
      // 1c65: new a/bN
      // 1c68: dup
      // 1c69: sipush 27128
      // 1c6c: ldc2_w 2763660705214346806
      // 1c6f: lload 3
      // 1c70: lxor
      // 1c71: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c76: newarray 10
      // 1c78: dup
      // 1c79: bipush 0
      // 1c7a: sipush 571
      // 1c7d: ldc2_w 9134446685326073296
      // 1c80: lload 3
      // 1c81: lxor
      // 1c82: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c87: iastore
      // 1c88: dup
      // 1c89: bipush 1
      // 1c8a: sipush 9783
      // 1c8d: ldc2_w 4239920532266875373
      // 1c90: lload 3
      // 1c91: lxor
      // 1c92: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c97: iastore
      // 1c98: dup
      // 1c99: bipush 2
      // 1c9a: sipush 17879
      // 1c9d: ldc2_w 2037275681556240917
      // 1ca0: lload 3
      // 1ca1: lxor
      // 1ca2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca7: iastore
      // 1ca8: dup
      // 1ca9: bipush 3
      // 1caa: sipush 21027
      // 1cad: ldc2_w 2987092830425058755
      // 1cb0: lload 3
      // 1cb1: lxor
      // 1cb2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb7: iastore
      // 1cb8: dup
      // 1cb9: bipush 4
      // 1cba: sipush 5196
      // 1cbd: ldc2_w 6699296628809649033
      // 1cc0: lload 3
      // 1cc1: lxor
      // 1cc2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc7: iastore
      // 1cc8: dup
      // 1cc9: bipush 5
      // 1cca: sipush 24723
      // 1ccd: ldc2_w 7466394760343469900
      // 1cd0: lload 3
      // 1cd1: lxor
      // 1cd2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd7: iastore
      // 1cd8: dup
      // 1cd9: sipush 23809
      // 1cdc: ldc2_w 7706275263939576555
      // 1cdf: lload 3
      // 1ce0: lxor
      // 1ce1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce6: sipush 18511
      // 1ce9: ldc2_w 6769951541627361172
      // 1cec: lload 3
      // 1ced: lxor
      // 1cee: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf3: iastore
      // 1cf4: dup
      // 1cf5: sipush 21515
      // 1cf8: ldc2_w 667244800844237813
      // 1cfb: lload 3
      // 1cfc: lxor
      // 1cfd: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d02: sipush 18511
      // 1d05: ldc2_w 6769951541627361172
      // 1d08: lload 3
      // 1d09: lxor
      // 1d0a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0f: iastore
      // 1d10: dup
      // 1d11: sipush 30170
      // 1d14: ldc2_w 8173606252299921928
      // 1d17: lload 3
      // 1d18: lxor
      // 1d19: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1e: sipush 26865
      // 1d21: ldc2_w 2585208899892983613
      // 1d24: lload 3
      // 1d25: lxor
      // 1d26: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2b: iastore
      // 1d2c: dup
      // 1d2d: sipush 19166
      // 1d30: ldc2_w 8619452952695444767
      // 1d33: lload 3
      // 1d34: lxor
      // 1d35: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3a: sipush 9075
      // 1d3d: ldc2_w 3858743780910333078
      // 1d40: lload 3
      // 1d41: lxor
      // 1d42: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d47: iastore
      // 1d48: dup
      // 1d49: sipush 27480
      // 1d4c: ldc2_w 3046521150647350462
      // 1d4f: lload 3
      // 1d50: lxor
      // 1d51: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d56: sipush 31112
      // 1d59: ldc2_w 1220598971311990338
      // 1d5c: lload 3
      // 1d5d: lxor
      // 1d5e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d63: iastore
      // 1d64: dup
      // 1d65: sipush 6069
      // 1d68: ldc2_w 5562888685391726707
      // 1d6b: lload 3
      // 1d6c: lxor
      // 1d6d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d72: sipush 24723
      // 1d75: ldc2_w 7466394760343469900
      // 1d78: lload 3
      // 1d79: lxor
      // 1d7a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7f: iastore
      // 1d80: dup
      // 1d81: sipush 2893
      // 1d84: ldc2_w 2785941029450470589
      // 1d87: lload 3
      // 1d88: lxor
      // 1d89: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8e: sipush 14665
      // 1d91: ldc2_w 6441786853574796973
      // 1d94: lload 3
      // 1d95: lxor
      // 1d96: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9b: iastore
      // 1d9c: dup
      // 1d9d: sipush 27356
      // 1da0: ldc2_w 954531416894059818
      // 1da3: lload 3
      // 1da4: lxor
      // 1da5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1daa: sipush 26222
      // 1dad: ldc2_w 554947986190449030
      // 1db0: lload 3
      // 1db1: lxor
      // 1db2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db7: iastore
      // 1db8: dup
      // 1db9: sipush 9628
      // 1dbc: ldc2_w 8797733283940760156
      // 1dbf: lload 3
      // 1dc0: lxor
      // 1dc1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc6: sipush 26717
      // 1dc9: ldc2_w 1469052671018776462
      // 1dcc: lload 3
      // 1dcd: lxor
      // 1dce: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd3: iastore
      // 1dd4: dup
      // 1dd5: sipush 23156
      // 1dd8: ldc2_w 842543923834848655
      // 1ddb: lload 3
      // 1ddc: lxor
      // 1ddd: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de2: sipush 17879
      // 1de5: ldc2_w 2037275681556240917
      // 1de8: lload 3
      // 1de9: lxor
      // 1dea: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1def: iastore
      // 1df0: ldc2_w 8155171119123041757
      // 1df3: lload 3
      // 1df4: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df9: invokespecial a/bN.<init> (La/N9;)V
      // 1dfc: dconst_0
      // 1dfd: ldc2_w 8158010324468446892
      // 1e00: lload 3
      // 1e01: invokedynamic ö (Ljava/lang/Object;DJJ)La/bN; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e06: ldc2_w 100.0
      // 1e09: ldc2_w 8156366131337738912
      // 1e0c: lload 3
      // 1e0d: invokedynamic ö (Ljava/lang/Object;DJJ)La/bN; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e12: dconst_1
      // 1e13: ldc2_w 8156277783842003891
      // 1e16: lload 3
      // 1e17: invokedynamic ö (Ljava/lang/Object;DJJ)La/bN; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1c: ldc2_w 15.0
      // 1e1f: ldc2_w 8158577392576771098
      // 1e22: lload 3
      // 1e23: invokedynamic ö (Ljava/lang/Object;DJJ)La/bN; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e28: ldc_w "%"
      // 1e2b: ldc2_w 8159359054190140912
      // 1e2e: lload 3
      // 1e2f: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e34: putfield a/hw.l La/bN;
      // 1e37: aload 0
      // 1e38: new a/AI
      // 1e3b: dup
      // 1e3c: aload 0
      // 1e3d: sipush 27128
      // 1e40: ldc2_w 2763660705214346806
      // 1e43: lload 3
      // 1e44: lxor
      // 1e45: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4a: newarray 10
      // 1e4c: dup
      // 1e4d: bipush 0
      // 1e4e: sipush 2904
      // 1e51: ldc2_w 976254592341890233
      // 1e54: lload 3
      // 1e55: lxor
      // 1e56: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5b: iastore
      // 1e5c: dup
      // 1e5d: bipush 1
      // 1e5e: sipush 18511
      // 1e61: ldc2_w 6769951541627361172
      // 1e64: lload 3
      // 1e65: lxor
      // 1e66: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6b: iastore
      // 1e6c: dup
      // 1e6d: bipush 2
      // 1e6e: sipush 25785
      // 1e71: ldc2_w 8165961725689740123
      // 1e74: lload 3
      // 1e75: lxor
      // 1e76: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7b: iastore
      // 1e7c: dup
      // 1e7d: bipush 3
      // 1e7e: sipush 5196
      // 1e81: ldc2_w 6699296628809649033
      // 1e84: lload 3
      // 1e85: lxor
      // 1e86: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8b: iastore
      // 1e8c: dup
      // 1e8d: bipush 4
      // 1e8e: sipush 17879
      // 1e91: ldc2_w 2037275681556240917
      // 1e94: lload 3
      // 1e95: lxor
      // 1e96: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9b: iastore
      // 1e9c: dup
      // 1e9d: bipush 5
      // 1e9e: sipush 9075
      // 1ea1: ldc2_w 3858743780910333078
      // 1ea4: lload 3
      // 1ea5: lxor
      // 1ea6: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eab: iastore
      // 1eac: dup
      // 1ead: sipush 23809
      // 1eb0: ldc2_w 7706275263939576555
      // 1eb3: lload 3
      // 1eb4: lxor
      // 1eb5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eba: sipush 6374
      // 1ebd: ldc2_w 7898490385426532159
      // 1ec0: lload 3
      // 1ec1: lxor
      // 1ec2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec7: iastore
      // 1ec8: dup
      // 1ec9: sipush 21515
      // 1ecc: ldc2_w 667244800844237813
      // 1ecf: lload 3
      // 1ed0: lxor
      // 1ed1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed6: sipush 17158
      // 1ed9: ldc2_w 4094876296906841306
      // 1edc: lload 3
      // 1edd: lxor
      // 1ede: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee3: iastore
      // 1ee4: dup
      // 1ee5: sipush 30170
      // 1ee8: ldc2_w 8173606252299921928
      // 1eeb: lload 3
      // 1eec: lxor
      // 1eed: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef2: sipush 26178
      // 1ef5: ldc2_w 8981621312089504186
      // 1ef8: lload 3
      // 1ef9: lxor
      // 1efa: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eff: iastore
      // 1f00: dup
      // 1f01: sipush 19166
      // 1f04: ldc2_w 8619452952695444767
      // 1f07: lload 3
      // 1f08: lxor
      // 1f09: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0e: sipush 25785
      // 1f11: ldc2_w 8165961725689740123
      // 1f14: lload 3
      // 1f15: lxor
      // 1f16: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1b: iastore
      // 1f1c: dup
      // 1f1d: sipush 27480
      // 1f20: ldc2_w 3046521150647350462
      // 1f23: lload 3
      // 1f24: lxor
      // 1f25: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2a: sipush 30683
      // 1f2d: ldc2_w 7650454602934790150
      // 1f30: lload 3
      // 1f31: lxor
      // 1f32: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f37: iastore
      // 1f38: dup
      // 1f39: sipush 6069
      // 1f3c: ldc2_w 5562888685391726707
      // 1f3f: lload 3
      // 1f40: lxor
      // 1f41: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f46: sipush 14665
      // 1f49: ldc2_w 6441786853574796973
      // 1f4c: lload 3
      // 1f4d: lxor
      // 1f4e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f53: iastore
      // 1f54: dup
      // 1f55: sipush 2893
      // 1f58: ldc2_w 2785941029450470589
      // 1f5b: lload 3
      // 1f5c: lxor
      // 1f5d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f62: sipush 26865
      // 1f65: ldc2_w 2585208899892983613
      // 1f68: lload 3
      // 1f69: lxor
      // 1f6a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6f: iastore
      // 1f70: dup
      // 1f71: sipush 27356
      // 1f74: ldc2_w 954531416894059818
      // 1f77: lload 3
      // 1f78: lxor
      // 1f79: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7e: sipush 17158
      // 1f81: ldc2_w 4094876296906841306
      // 1f84: lload 3
      // 1f85: lxor
      // 1f86: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8b: iastore
      // 1f8c: dup
      // 1f8d: sipush 9628
      // 1f90: ldc2_w 8797733283940760156
      // 1f93: lload 3
      // 1f94: lxor
      // 1f95: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9a: sipush 18511
      // 1f9d: ldc2_w 6769951541627361172
      // 1fa0: lload 3
      // 1fa1: lxor
      // 1fa2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa7: iastore
      // 1fa8: dup
      // 1fa9: sipush 23156
      // 1fac: ldc2_w 842543923834848655
      // 1faf: lload 3
      // 1fb0: lxor
      // 1fb1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb6: sipush 26222
      // 1fb9: ldc2_w 554947986190449030
      // 1fbc: lload 3
      // 1fbd: lxor
      // 1fbe: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc3: iastore
      // 1fc4: ldc2_w 8155171119123041757
      // 1fc7: lload 3
      // 1fc8: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fcd: invokespecial a/AI.<init> (La/xr;La/N9;)V
      // 1fd0: bipush 4
      // 1fd1: anewarray 265
      // 1fd4: dup
      // 1fd5: bipush 0
      // 1fd6: aload 0
      // 1fd7: getfield a/hw.g La/bZ;
      // 1fda: aastore
      // 1fdb: dup
      // 1fdc: bipush 1
      // 1fdd: aload 0
      // 1fde: getfield a/hw.d La/bJ;
      // 1fe1: aastore
      // 1fe2: dup
      // 1fe3: bipush 2
      // 1fe4: aload 0
      // 1fe5: getfield a/hw.f La/AQ;
      // 1fe8: aastore
      // 1fe9: dup
      // 1fea: bipush 3
      // 1feb: aload 0
      // 1fec: getfield a/hw.l La/bN;
      // 1fef: aastore
      // 1ff0: ldc2_w 8156855630798524240
      // 1ff3: lload 3
      // 1ff4: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AI; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff9: putfield a/hw.N La/AI;
      // 1ffc: aload 0
      // 1ffd: ldc2_w 8157663577267406746
      // 2000: lload 3
      // 2001: invokedynamic S (JJ)La/aZ; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2006: putfield a/hw.a La/aZ;
      // 2009: aload 0
      // 200a: iload 2
      // 200b: putfield a/hw.X Z
      // 200e: iload 2
      // 200f: ifne 23d0
      // 2012: goto 201f
      // 2015: ldc2_w 8159300279975463521
      // 2018: lload 3
      // 2019: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201e: athrow
      // 201f: aload 0
      // 2020: new a/bu
      // 2023: dup
      // 2024: aload 0
      // 2025: sipush 19166
      // 2028: ldc2_w 8619452952695444767
      // 202b: lload 3
      // 202c: lxor
      // 202d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2032: newarray 10
      // 2034: dup
      // 2035: bipush 0
      // 2036: sipush 26891
      // 2039: ldc2_w 5912579437974435582
      // 203c: lload 3
      // 203d: lxor
      // 203e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2043: iastore
      // 2044: dup
      // 2045: bipush 1
      // 2046: sipush 14665
      // 2049: ldc2_w 6441786853574796973
      // 204c: lload 3
      // 204d: lxor
      // 204e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2053: iastore
      // 2054: dup
      // 2055: bipush 2
      // 2056: sipush 12071
      // 2059: ldc2_w 6226825722595700991
      // 205c: lload 3
      // 205d: lxor
      // 205e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2063: iastore
      // 2064: dup
      // 2065: bipush 3
      // 2066: sipush 17879
      // 2069: ldc2_w 2037275681556240917
      // 206c: lload 3
      // 206d: lxor
      // 206e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2073: iastore
      // 2074: dup
      // 2075: bipush 4
      // 2076: sipush 9075
      // 2079: ldc2_w 3858743780910333078
      // 207c: lload 3
      // 207d: lxor
      // 207e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2083: iastore
      // 2084: dup
      // 2085: bipush 5
      // 2086: sipush 7845
      // 2089: ldc2_w 7529223520178520415
      // 208c: lload 3
      // 208d: lxor
      // 208e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2093: iastore
      // 2094: dup
      // 2095: sipush 23809
      // 2098: ldc2_w 7706275263939576555
      // 209b: lload 3
      // 209c: lxor
      // 209d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a2: sipush 21027
      // 20a5: ldc2_w 2987092830425058755
      // 20a8: lload 3
      // 20a9: lxor
      // 20aa: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20af: iastore
      // 20b0: dup
      // 20b1: sipush 21515
      // 20b4: ldc2_w 667244800844237813
      // 20b7: lload 3
      // 20b8: lxor
      // 20b9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20be: sipush 18511
      // 20c1: ldc2_w 6769951541627361172
      // 20c4: lload 3
      // 20c5: lxor
      // 20c6: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20cb: iastore
      // 20cc: dup
      // 20cd: sipush 30170
      // 20d0: ldc2_w 8173606252299921928
      // 20d3: lload 3
      // 20d4: lxor
      // 20d5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20da: sipush 26178
      // 20dd: ldc2_w 8981621312089504186
      // 20e0: lload 3
      // 20e1: lxor
      // 20e2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e7: iastore
      // 20e8: ldc2_w 8155171119123041757
      // 20eb: lload 3
      // 20ec: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f1: invokespecial a/bu.<init> (La/xr;La/N9;)V
      // 20f4: bipush 1
      // 20f5: ldc2_w 8156459845417843964
      // 20f8: lload 3
      // 20f9: invokedynamic ö (Ljava/lang/Object;IJJ)La/bu; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20fe: bipush 1
      // 20ff: ldc2_w 8155195509005371575
      // 2102: lload 3
      // 2103: invokedynamic ö (Ljava/lang/Object;ZJJ)La/bu; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2108: putfield a/hw.M La/bu;
      // 210b: iload 9
      // 210d: aload 0
      // 210e: new a/rR
      // 2111: dup
      // 2112: aload 0
      // 2113: getfield a/hw.M La/bu;
      // 2116: sipush 9628
      // 2119: ldc2_w 8797733283940760156
      // 211c: lload 3
      // 211d: lxor
      // 211e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2123: newarray 10
      // 2125: dup
      // 2126: bipush 0
      // 2127: sipush 7845
      // 212a: ldc2_w 7529223520178520415
      // 212d: lload 3
      // 212e: lxor
      // 212f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2134: iastore
      // 2135: dup
      // 2136: bipush 1
      // 2137: sipush 21027
      // 213a: ldc2_w 2987092830425058755
      // 213d: lload 3
      // 213e: lxor
      // 213f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2144: iastore
      // 2145: dup
      // 2146: bipush 2
      // 2147: sipush 18511
      // 214a: ldc2_w 6769951541627361172
      // 214d: lload 3
      // 214e: lxor
      // 214f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2154: iastore
      // 2155: dup
      // 2156: bipush 3
      // 2157: sipush 26178
      // 215a: ldc2_w 8981621312089504186
      // 215d: lload 3
      // 215e: lxor
      // 215f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2164: iastore
      // 2165: dup
      // 2166: bipush 4
      // 2167: sipush 9075
      // 216a: ldc2_w 3858743780910333078
      // 216d: lload 3
      // 216e: lxor
      // 216f: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2174: iastore
      // 2175: dup
      // 2176: bipush 5
      // 2177: bipush 120
      // 2179: ldc2_w 6088938154047987632
      // 217c: lload 3
      // 217d: lxor
      // 217e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2183: iastore
      // 2184: dup
      // 2185: sipush 23809
      // 2188: ldc2_w 7706275263939576555
      // 218b: lload 3
      // 218c: lxor
      // 218d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2192: sipush 26222
      // 2195: ldc2_w 554947986190449030
      // 2198: lload 3
      // 2199: lxor
      // 219a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219f: iastore
      // 21a0: dup
      // 21a1: sipush 21515
      // 21a4: ldc2_w 667244800844237813
      // 21a7: lload 3
      // 21a8: lxor
      // 21a9: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21ae: sipush 9783
      // 21b1: ldc2_w 4239920532266875373
      // 21b4: lload 3
      // 21b5: lxor
      // 21b6: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21bb: iastore
      // 21bc: dup
      // 21bd: sipush 30170
      // 21c0: ldc2_w 8173606252299921928
      // 21c3: lload 3
      // 21c4: lxor
      // 21c5: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21ca: sipush 17879
      // 21cd: ldc2_w 2037275681556240917
      // 21d0: lload 3
      // 21d1: lxor
      // 21d2: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d7: iastore
      // 21d8: dup
      // 21d9: sipush 19166
      // 21dc: ldc2_w 8619452952695444767
      // 21df: lload 3
      // 21e0: lxor
      // 21e1: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e6: sipush 26222
      // 21e9: ldc2_w 554947986190449030
      // 21ec: lload 3
      // 21ed: lxor
      // 21ee: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f3: iastore
      // 21f4: dup
      // 21f5: sipush 27480
      // 21f8: ldc2_w 3046521150647350462
      // 21fb: lload 3
      // 21fc: lxor
      // 21fd: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2202: sipush 26865
      // 2205: ldc2_w 2585208899892983613
      // 2208: lload 3
      // 2209: lxor
      // 220a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220f: iastore
      // 2210: dup
      // 2211: sipush 6069
      // 2214: ldc2_w 5562888685391726707
      // 2217: lload 3
      // 2218: lxor
      // 2219: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221e: sipush 18511
      // 2221: ldc2_w 6769951541627361172
      // 2224: lload 3
      // 2225: lxor
      // 2226: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222b: iastore
      // 222c: dup
      // 222d: sipush 2893
      // 2230: ldc2_w 2785941029450470589
      // 2233: lload 3
      // 2234: lxor
      // 2235: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223a: sipush 21027
      // 223d: ldc2_w 2987092830425058755
      // 2240: lload 3
      // 2241: lxor
      // 2242: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2247: iastore
      // 2248: dup
      // 2249: sipush 27356
      // 224c: ldc2_w 954531416894059818
      // 224f: lload 3
      // 2250: lxor
      // 2251: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2256: sipush 22205
      // 2259: ldc2_w 8033396401205217648
      // 225c: lload 3
      // 225d: lxor
      // 225e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2263: iastore
      // 2264: ldc2_w 8155171119123041757
      // 2267: lload 3
      // 2268: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226d: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 2270: ldc2_w 8160507554868246829
      // 2273: lload 3
      // 2274: invokedynamic ö (Ljava/lang/Object;JJ)La/rR; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2279: putfield a/hw.n La/rR;
      // 227c: aload 0
      // 227d: new a/rR
      // 2280: dup
      // 2281: aload 0
      // 2282: getfield a/hw.M La/bu;
      // 2285: sipush 6069
      // 2288: ldc2_w 5562888685391726707
      // 228b: lload 3
      // 228c: lxor
      // 228d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2292: newarray 10
      // 2294: dup
      // 2295: bipush 0
      // 2296: sipush 7845
      // 2299: ldc2_w 7529223520178520415
      // 229c: lload 3
      // 229d: lxor
      // 229e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a3: iastore
      // 22a4: dup
      // 22a5: bipush 1
      // 22a6: sipush 21027
      // 22a9: ldc2_w 2987092830425058755
      // 22ac: lload 3
      // 22ad: lxor
      // 22ae: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b3: iastore
      // 22b4: dup
      // 22b5: bipush 2
      // 22b6: sipush 18511
      // 22b9: ldc2_w 6769951541627361172
      // 22bc: lload 3
      // 22bd: lxor
      // 22be: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c3: iastore
      // 22c4: dup
      // 22c5: bipush 3
      // 22c6: sipush 26178
      // 22c9: ldc2_w 8981621312089504186
      // 22cc: lload 3
      // 22cd: lxor
      // 22ce: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d3: iastore
      // 22d4: dup
      // 22d5: bipush 4
      // 22d6: sipush 9075
      // 22d9: ldc2_w 3858743780910333078
      // 22dc: lload 3
      // 22dd: lxor
      // 22de: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e3: iastore
      // 22e4: dup
      // 22e5: bipush 5
      // 22e6: sipush 6062
      // 22e9: ldc2_w 8251846112595855452
      // 22ec: lload 3
      // 22ed: lxor
      // 22ee: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f3: iastore
      // 22f4: dup
      // 22f5: sipush 23809
      // 22f8: ldc2_w 7706275263939576555
      // 22fb: lload 3
      // 22fc: lxor
      // 22fd: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2302: sipush 18511
      // 2305: ldc2_w 6769951541627361172
      // 2308: lload 3
      // 2309: lxor
      // 230a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230f: iastore
      // 2310: dup
      // 2311: sipush 21515
      // 2314: ldc2_w 667244800844237813
      // 2317: lload 3
      // 2318: lxor
      // 2319: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231e: sipush 26865
      // 2321: ldc2_w 2585208899892983613
      // 2324: lload 3
      // 2325: lxor
      // 2326: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232b: iastore
      // 232c: dup
      // 232d: sipush 30170
      // 2330: ldc2_w 8173606252299921928
      // 2333: lload 3
      // 2334: lxor
      // 2335: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233a: sipush 26807
      // 233d: ldc2_w 905910341503465318
      // 2340: lload 3
      // 2341: lxor
      // 2342: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2347: iastore
      // 2348: dup
      // 2349: sipush 19166
      // 234c: ldc2_w 8619452952695444767
      // 234f: lload 3
      // 2350: lxor
      // 2351: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2356: sipush 14665
      // 2359: ldc2_w 6441786853574796973
      // 235c: lload 3
      // 235d: lxor
      // 235e: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2363: iastore
      // 2364: dup
      // 2365: sipush 27480
      // 2368: ldc2_w 3046521150647350462
      // 236b: lload 3
      // 236c: lxor
      // 236d: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2372: sipush 21027
      // 2375: ldc2_w 2987092830425058755
      // 2378: lload 3
      // 2379: lxor
      // 237a: invokedynamic i (IJ)I bsm=a/hw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237f: iastore
      // 2380: ldc2_w 8155171119123041757
      // 2383: lload 3
      // 2384: invokedynamic S (Ljava/lang/Object;JJ)La/N9; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2389: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 238c: putfield a/hw.U La/rR;
      // 238f: ifne 23df
      // 2392: goto 239f
      // 2395: ldc2_w 8159300279975463521
      // 2398: lload 3
      // 2399: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239e: athrow
      // 239f: ldc2_w 8157377195543222422
      // 23a2: lload 3
      // 23a3: invokedynamic S (JJ)Z bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a8: ifeq 23c6
      // 23ab: goto 23b8
      // 23ae: ldc2_w 8159300279975463521
      // 23b1: lload 3
      // 23b2: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b7: athrow
      // 23b8: bipush 0
      // 23b9: goto 23c7
      // 23bc: ldc2_w 8159300279975463521
      // 23bf: lload 3
      // 23c0: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c5: athrow
      // 23c6: bipush 1
      // 23c7: ldc2_w 8155696852281573949
      // 23ca: lload 3
      // 23cb: invokedynamic S (ZJJ)V bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d0: aload 0
      // 23d1: aconst_null
      // 23d2: putfield a/hw.M La/bu;
      // 23d5: aload 0
      // 23d6: aconst_null
      // 23d7: putfield a/hw.n La/rR;
      // 23da: aload 0
      // 23db: aconst_null
      // 23dc: putfield a/hw.U La/rR;
      // 23df: aload 0
      // 23e0: getfield a/hw.r La/AI;
      // 23e3: aload 0
      // 23e4: getfield a/hw.I La/ri;
      // 23e7: dup
      // 23e8: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 23eb: pop
      // 23ec: invokedynamic get (La/ri;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // 23f1: ldc2_w 8155369184892335096
      // 23f4: lload 3
      // 23f5: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23fa: pop
      // 23fb: aload 0
      // 23fc: getfield a/hw.V La/bJ;
      // 23ff: aload 0
      // 2400: getfield a/hw.b La/AQ;
      // 2403: dup
      // 2404: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 2407: pop
      // 2408: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 240d: ldc2_w 8160430515219266839
      // 2410: lload 3
      // 2411: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2416: pop
      // 2417: aload 0
      // 2418: getfield a/hw.R La/bJ;
      // 241b: aload 0
      // 241c: getfield a/hw.o La/AQ;
      // 241f: dup
      // 2420: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 2423: pop
      // 2424: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 2429: ldc2_w 8160430515219266839
      // 242c: lload 3
      // 242d: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2432: pop
      // 2433: aload 0
      // 2434: getfield a/hw.v La/AI;
      // 2437: aload 0
      // 2438: getfield a/hw.G La/ri;
      // 243b: dup
      // 243c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 243f: pop
      // 2440: invokedynamic get (La/ri;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // 2445: ldc2_w 8155369184892335096
      // 2448: lload 3
      // 2449: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244e: pop
      // 244f: aload 0
      // 2450: getfield a/hw.L La/AQ;
      // 2453: aload 0
      // 2454: getfield a/hw.I La/ri;
      // 2457: dup
      // 2458: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 245b: pop
      // 245c: invokedynamic get (La/ri;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // 2461: ldc2_w 8156582573509889219
      // 2464: lload 3
      // 2465: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246a: pop
      // 246b: aload 0
      // 246c: getfield a/hw.c La/bZ;
      // 246f: aload 0
      // 2470: lload 5
      // 2472: invokedynamic get (La/hw;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/hw.lambda$new$0 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 2477: ldc2_w 8155529490525899127
      // 247a: lload 3
      // 247b: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2480: pop
      // 2481: aload 0
      // 2482: getfield a/hw.N La/AI;
      // 2485: aload 0
      // 2486: lload 7
      // 2488: invokedynamic get (La/hw;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/hw.lambda$new$1 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 248d: ldc2_w 8155369184892335096
      // 2490: lload 3
      // 2491: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2496: pop
      // 2497: aload 0
      // 2498: getfield a/hw.l La/bN;
      // 249b: aload 0
      // 249c: getfield a/hw.f La/AQ;
      // 249f: dup
      // 24a0: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 24a3: pop
      // 24a4: invokedynamic get (La/AQ;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/A7.f ()Ljava/lang/Object;, ()Ljava/lang/Boolean; ]
      // 24a9: ldc2_w 8155408385760077101
      // 24ac: lload 3
      // 24ad: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b2: pop
      // 24b3: return
      // try (536 -> 3671): 3672 a/Pl
      // try (1757 -> 4072): 4073 a/Pl
      // try (3676 -> 4081): 4082 a/Pl
      // try (4077 -> 4088): 4088 a/Pl
   }

   @Override
   public native void W();

   @EventHandler
   public final native void G(YY var1);

   protected final native void e(Supplier<yW> var1, BooleanSupplier var2, Consumer<IR> var3, Priority var4, long var5, boolean var7);

   protected final native boolean y();

   protected native boolean F();

   protected final native void B();

   protected final native void k();

   protected final native void X();

   protected final native void P(IR var1, BooleanSupplier var2);

   protected final List<C0c> b(Predicate<C0c> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hw.cb J
      // 003: ldc2_w 32650926696563
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -893257583949983234
      // 00b: lload 2
      // 00c: invokedynamic S (JJ)Z bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: iload 4
      // 016: ifne 057
      // 019: getfield a/hw.X Z
      // 01c: ifeq 056
      // 01f: goto 02c
      // 022: ldc2_w -895173183134873399
      // 025: lload 2
      // 026: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: athrow
      // 02c: aload 0
      // 02d: invokestatic a/zP.g ()La/Nt;
      // 030: invokevirtual a/Nt.Q ()Ljava/util/List;
      // 033: aload 1
      // 034: bipush 2
      // 035: anewarray 517
      // 038: dup_x1
      // 039: swap
      // 03a: bipush 1
      // 03b: swap
      // 03c: aastore
      // 03d: dup_x1
      // 03e: swap
      // 03f: bipush 0
      // 040: swap
      // 041: aastore
      // 042: ldc2_w -892725164082206216
      // 045: lload 2
      // 046: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: areturn
      // 04c: ldc2_w -895173183134873399
      // 04f: lload 2
      // 050: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 0
      // 057: getfield a/hw.M La/bu;
      // 05a: ldc2_w -894290300595857412
      // 05d: lload 2
      // 05e: invokedynamic ö (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 068: astore 5
      // 06a: aload 5
      // 06c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 071: ifeq 14c
      // 074: aload 5
      // 076: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 07b: checkcast a/rR
      // 07e: astore 6
      // 080: aload 6
      // 082: iload 4
      // 084: ifne 0b4
      // 087: ldc2_w -894404669629176967
      // 08a: lload 2
      // 08b: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ifne 0b2
      // 093: goto 0a0
      // 096: ldc2_w -895173183134873399
      // 099: lload 2
      // 09a: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: iload 4
      // 0a2: ifeq 06a
      // 0a5: goto 0b2
      // 0a8: ldc2_w -895173183134873399
      // 0ab: lload 2
      // 0ac: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aload 6
      // 0b4: aload 0
      // 0b5: iload 4
      // 0b7: ifne 0ea
      // 0ba: getfield a/hw.n La/rR;
      // 0bd: if_acmpne 0da
      // 0c0: goto 0cd
      // 0c3: ldc2_w -895173183134873399
      // 0c6: lload 2
      // 0c7: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: invokestatic a/zP.g ()La/Nt;
      // 0d0: invokevirtual a/Nt.Q ()Ljava/util/List;
      // 0d3: astore 7
      // 0d5: iload 4
      // 0d7: ifeq 0fe
      // 0da: aload 6
      // 0dc: aload 0
      // 0dd: goto 0ea
      // 0e0: ldc2_w -895173183134873399
      // 0e3: lload 2
      // 0e4: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: getfield a/hw.U La/rR;
      // 0ed: if_acmpne 06a
      // 0f0: ldc2_w -899485566762037156
      // 0f3: lload 2
      // 0f4: invokedynamic S (JJ)La/Nt; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: invokevirtual a/Nt.Q ()Ljava/util/List;
      // 0fc: astore 7
      // 0fe: aload 0
      // 0ff: aload 7
      // 101: aload 1
      // 102: bipush 2
      // 103: anewarray 517
      // 106: dup_x1
      // 107: swap
      // 108: bipush 1
      // 109: swap
      // 10a: aastore
      // 10b: dup_x1
      // 10c: swap
      // 10d: bipush 0
      // 10e: swap
      // 10f: aastore
      // 110: ldc2_w -892725164082206216
      // 113: lload 2
      // 114: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: astore 8
      // 11b: aload 8
      // 11d: iload 4
      // 11f: ifne 146
      // 122: invokeinterface java/util/List.isEmpty ()Z 1
      // 127: ifne 147
      // 12a: goto 137
      // 12d: ldc2_w -895173183134873399
      // 130: lload 2
      // 131: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 8
      // 139: goto 146
      // 13c: ldc2_w -895173183134873399
      // 13f: lload 2
      // 140: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: areturn
      // 147: iload 4
      // 149: ifeq 06a
      // 14c: invokestatic java/util/List.of ()Ljava/util/List;
      // 14f: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 38): 38 a/Pl
      // try (56 -> 63): 64 a/Pl
      // try (59 -> 70): 71 a/Pl
      // try (76 -> 81): 82 a/Pl
      // try (89 -> 93): 94 a/Pl
      // try (124 -> 129): 130 a/Pl
      // try (127 -> 135): 136 a/Pl
   }

   protected final boolean H(C0c param1, int param2, Predicate<Pg> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hw.cb J
      // 003: ldc2_w 110623728797905
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 42818157770184
      // 00f: lxor
      // 010: dup2
      // 011: bipush 16
      // 013: lushr
      // 014: lstore 6
      // 016: dup2
      // 017: bipush 48
      // 019: lshl
      // 01a: bipush 48
      // 01c: lushr
      // 01d: l2i
      // 01e: istore 8
      // 020: pop2
      // 021: dup2
      // 022: ldc2_w 15043468317214
      // 025: lxor
      // 026: lstore 9
      // 028: pop2
      // 029: ldc2_w -3226552212892094116
      // 02c: lload 4
      // 02e: invokedynamic S (JJ)Z bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: istore 11
      // 035: aload 1
      // 036: iload 11
      // 038: ifne 0d2
      // 03b: instanceof a/C0y
      // 03e: ifeq 0d1
      // 041: goto 04f
      // 044: ldc2_w -3228573417273399189
      // 047: lload 4
      // 049: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 0
      // 050: getfield a/hw.X Z
      // 053: iload 11
      // 055: ifne 0d0
      // 058: goto 066
      // 05b: ldc2_w -3228573417273399189
      // 05e: lload 4
      // 060: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: ifne 0a9
      // 069: goto 077
      // 06c: ldc2_w -3228573417273399189
      // 06f: lload 4
      // 071: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 0
      // 078: getfield a/hw.n La/rR;
      // 07b: ldc2_w -3227930157815610405
      // 07e: lload 4
      // 080: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: iload 11
      // 087: ifne 0d5
      // 08a: goto 098
      // 08d: ldc2_w -3228573417273399189
      // 090: lload 4
      // 092: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: ifeq 0d1
      // 09b: goto 0a9
      // 09e: ldc2_w -3228573417273399189
      // 0a1: lload 4
      // 0a3: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: invokestatic a/zP.g ()La/Nt;
      // 0ac: aload 3
      // 0ad: invokevirtual a/Nt.Y (Ljava/util/function/Predicate;)Ljava/util/List;
      // 0b0: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 0b5: lload 9
      // 0b7: iload 2
      // 0b8: invokedynamic test (JI)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/hw.lambda$sourceSlotMatches$0 (JILa/C0y;)Z, (La/C0y;)Z ]
      // 0bd: invokeinterface java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z 2
      // 0c2: goto 0d0
      // 0c5: ldc2_w -3228573417273399189
      // 0c8: lload 4
      // 0ca: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: ireturn
      // 0d1: aload 1
      // 0d2: instanceof a/C01
      // 0d5: iload 11
      // 0d7: ifne 175
      // 0da: ifeq 174
      // 0dd: goto 0eb
      // 0e0: ldc2_w -3228573417273399189
      // 0e3: lload 4
      // 0e5: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: getfield a/hw.X Z
      // 0ef: iload 11
      // 0f1: ifne 175
      // 0f4: goto 102
      // 0f7: ldc2_w -3228573417273399189
      // 0fa: lload 4
      // 0fc: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: ifne 174
      // 105: goto 113
      // 108: ldc2_w -3228573417273399189
      // 10b: lload 4
      // 10d: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 0
      // 114: getfield a/hw.U La/rR;
      // 117: ldc2_w -3227930157815610405
      // 11a: lload 4
      // 11c: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: iload 11
      // 123: ifne 175
      // 126: goto 134
      // 129: ldc2_w -3228573417273399189
      // 12c: lload 4
      // 12e: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: ifeq 174
      // 137: goto 145
      // 13a: ldc2_w -3228573417273399189
      // 13d: lload 4
      // 13f: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: ldc2_w -3231865402226970370
      // 148: lload 4
      // 14a: invokedynamic S (JJ)La/Nt; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: aload 3
      // 150: invokevirtual a/Nt.Y (Ljava/util/function/Predicate;)Ljava/util/List;
      // 153: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 158: lload 6
      // 15a: iload 2
      // 15b: iload 8
      // 15d: i2c
      // 15e: invokedynamic test (JIC)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/hw.lambda$sourceSlotMatches$1 (JICLa/C01;)Z, (La/C01;)Z ]
      // 163: invokeinterface java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z 2
      // 168: ireturn
      // 169: ldc2_w -3228573417273399189
      // 16c: lload 4
      // 16e: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/hw.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: bipush 0
      // 175: ireturn
      // try (29 -> 34): 35 a/Pl
      // try (32 -> 43): 44 a/Pl
      // try (39 -> 49): 50 a/Pl
      // try (48 -> 61): 62 a/Pl
      // try (54 -> 67): 68 a/Pl
      // try (66 -> 80): 81 a/Pl
      // try (88 -> 91): 92 a/Pl
      // try (90 -> 100): 101 a/Pl
      // try (96 -> 106): 107 a/Pl
      // try (105 -> 118): 119 a/Pl
      // try (111 -> 124): 125 a/Pl
      // try (123 -> 142): 142 a/Pl
   }

   protected final native boolean C();

   protected final native void h();

   private List m(Object[] var1) {
      return ((List)var1[0]).stream().filter((Predicate)var1[1]).map(C0c.class::cast).toList();
   }

   private native mh n(Object[] var1);

   private native CJZ h(Object[] var1);

   private native boolean A(Object[] var1);

   private native CPu G(Object[] var1);

   private native boolean n(Object[] var1);

   private native CPu F(Object[] var1);

   public static void x(boolean var0) {
      O = var0;
   }

   public static native boolean f();

   public static boolean o() {
      boolean var0 = f();
      return !var0;
   }

   static {
      Loader.initClass(hw.class);
      _300cbb09c0b3e507dfbab37d0dd7e234();
   }

   private static native Pl e(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12019;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = kb.get(var14);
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
      long var5 = ib[var3];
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
      Object[] var9 = (Object[])lb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            lb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/hw", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = kb.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static native int a(int var0, long var1, int var3, int var4, long var5);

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
         throw new RuntimeException("a/hw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static native int a(long var0, long var2);

   private static native void a();

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = wb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(xb[var4], false, hw.class.getClassLoader());
            wb[var4] = var5;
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

   private static native CallSite f(Lookup var0, String var1, MethodType var2);

   private static native void _300cbb09c0b3e507dfbab37d0dd7e234();
}
