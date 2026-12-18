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
import native.Loader;

public class PY {
   private final AQ c;
   private static AY[] W;
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public PY(xr var1) {
      long var2 = a ^ 137473362750197L;
      long var4 = var2 ^ 115485354344400L;
      super();
      int[] var10004 = new int[a<"q">(27174, 3385158464483114035L ^ var2)];
      var10004[0] = a<"q">(27, 31542178775586422L ^ var2);
      var10004[1] = a<"q">(16111, 4654246434933565668L ^ var2);
      var10004[2] = a<"q">(15923, 3483373519537989690L ^ var2);
      var10004[3] = a<"q">(10314, 2809703819766005357L ^ var2);
      var10004[4] = a<"q">(8557, 3267761753608353633L ^ var2);
      var10004[5] = a<"q">(29710, 9190920333365551675L ^ var2);
      var10004[a<"q">(31061, 5050445538331504459L ^ var2)] = a<"q">(3492, 4261144326155623356L ^ var2);
      var10004[a<"q">(12495, 7426245757219956383L ^ var2)] = a<"q">(581, 2976699695526237255L ^ var2);
      var10004[a<"q">(31085, 5873319909131267850L ^ var2)] = a<"q">(15923, 3483373519537989690L ^ var2);
      var10004[a<"q">(3538, 3159823675050482645L ^ var2)] = a<"q">(27039, 2920521564241149936L ^ var2);
      var10004[a<"q">(20003, 6504891720617433184L ^ var2)] = a<"q">(27039, 2920521564241149936L ^ var2);
      var10004[a<"q">(9227, 2571139276973601329L ^ var2)] = a<"q">(248, 3661532597688489701L ^ var2);
      this.c = (AQ)b<"Ý">(new AQ(var1, b<"h">(var10004, -8153785076762151931L, var2)), b<"ç">(-8154456092288811560L, var2), -8153900776242236101L, var2);
      b<"Ý">(this.c, this::L, -8154583221547852192L, var2);
      b<"h">(this, -8153548806907660175L, var2);
   }

   @EventHandler
   public void I(Yw param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 0000: getstatic a/PY.a J
      // 0003: ldc2_w 9875654680364
      // 0006: lxor
      // 0007: lstore 2
      // 0008: ldc2_w -356556241454034131
      // 000b: lload 2
      // 000c: invokedynamic h (JJ)[La/AY; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0011: astore 4
      // 0013: aload 0
      // 0014: getfield a/PY.c La/AQ;
      // 0017: ldc2_w -356046183388786093
      // 001a: lload 2
      // 001b: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0020: checkcast java/lang/Boolean
      // 0023: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0026: dup
      // 0027: istore 5
      // 0029: aload 4
      // 002b: ifnonnull 0096
      // 002e: ifeq 0086
      // 0031: goto 003e
      // 0034: ldc2_w -359913430112834076
      // 0037: lload 2
      // 0038: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 003d: athrow
      // 003e: iload 5
      // 0040: sipush 27632
      // 0043: ldc2_w 5280231208448018531
      // 0046: lload 2
      // 0047: lxor
      // 0048: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 004d: ixor
      // 004e: istore 6
      // 0050: aload 4
      // 0052: ifnull 113d
      // 0055: ldc2_w -355869655288166698
      // 0058: lload 2
      // 0059: invokedynamic h (JJ)Z bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 005e: ifeq 007c
      // 0061: goto 006e
      // 0064: ldc2_w -359913430112834076
      // 0067: lload 2
      // 0068: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 006d: athrow
      // 006e: bipush 0
      // 006f: goto 007d
      // 0072: ldc2_w -359913430112834076
      // 0075: lload 2
      // 0076: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 007b: athrow
      // 007c: bipush 1
      // 007d: ldc2_w -356415066701979425
      // 0080: lload 2
      // 0081: invokedynamic h (ZJJ)V bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0086: iload 5
      // 0088: sipush 29098
      // 008b: ldc2_w 6164011508196364863
      // 008e: lload 2
      // 008f: lxor
      // 0090: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0095: ixor
      // 0096: istore 6
      // 0098: aload 4
      // 009a: ifnull 113d
      // 009d: ldc2_w -356437842315914330
      // 00a0: lload 2
      // 00a1: invokedynamic h (JJ)La/ia; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00a6: ldc2_w -355979427300435566
      // 00a9: lload 2
      // 00aa: invokedynamic Ý (Ljava/lang/Object;JJ)La/DN; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00af: ldc2_w -355810725542468561
      // 00b2: lload 2
      // 00b3: invokedynamic Ý (Ljava/lang/Object;JJ)Z bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00b8: aload 4
      // 00ba: ifnonnull 0104
      // 00bd: goto 00ca
      // 00c0: ldc2_w -359913430112834076
      // 00c3: lload 2
      // 00c4: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c9: athrow
      // 00ca: dup
      // 00cb: istore 5
      // 00cd: ifeq 00e7
      // 00d0: iload 5
      // 00d2: sipush 28804
      // 00d5: ldc2_w 8467963863894414084
      // 00d8: lload 2
      // 00d9: lxor
      // 00da: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00df: ixor
      // 00e0: istore 6
      // 00e2: aload 4
      // 00e4: ifnull 113d
      // 00e7: iload 5
      // 00e9: sipush 18522
      // 00ec: ldc2_w 3008676674334911462
      // 00ef: lload 2
      // 00f0: lxor
      // 00f1: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f6: ixor
      // 00f7: goto 0104
      // 00fa: ldc2_w -359913430112834076
      // 00fd: lload 2
      // 00fe: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0103: athrow
      // 0104: istore 6
      // 0106: aload 4
      // 0108: ifnull 113d
      // 010b: sipush 20055
      // 010e: ldc2_w 4618734221656518122
      // 0111: lload 2
      // 0112: lxor
      // 0113: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0118: newarray 10
      // 011a: dup
      // 011b: bipush 0
      // 011c: bipush 27
      // 011e: ldc2_w 31659898593616815
      // 0121: lload 2
      // 0122: lxor
      // 0123: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0128: iastore
      // 0129: dup
      // 012a: bipush 1
      // 012b: sipush 16111
      // 012e: ldc2_w 4654260802806062397
      // 0131: lload 2
      // 0132: lxor
      // 0133: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0138: iastore
      // 0139: dup
      // 013a: bipush 2
      // 013b: sipush 15923
      // 013e: ldc2_w 3483279439754698211
      // 0141: lload 2
      // 0142: lxor
      // 0143: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0148: iastore
      // 0149: dup
      // 014a: bipush 3
      // 014b: sipush 10314
      // 014e: ldc2_w 2809796808893893556
      // 0151: lload 2
      // 0152: lxor
      // 0153: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0158: iastore
      // 0159: dup
      // 015a: bipush 4
      // 015b: sipush 8557
      // 015e: ldc2_w 3267671537150231224
      // 0161: lload 2
      // 0162: lxor
      // 0163: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0168: iastore
      // 0169: dup
      // 016a: bipush 5
      // 016b: sipush 29710
      // 016e: ldc2_w 9190932783000410082
      // 0171: lload 2
      // 0172: lxor
      // 0173: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0178: iastore
      // 0179: dup
      // 017a: sipush 31061
      // 017d: ldc2_w 5050431316754225810
      // 0180: lload 2
      // 0181: lxor
      // 0182: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0187: sipush 3492
      // 018a: ldc2_w 4261203232841084517
      // 018d: lload 2
      // 018e: lxor
      // 018f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0194: iastore
      // 0195: dup
      // 0196: sipush 12495
      // 0199: ldc2_w 7426197023164502854
      // 019c: lload 2
      // 019d: lxor
      // 019e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a3: sipush 22036
      // 01a6: ldc2_w 9171032644548490736
      // 01a9: lload 2
      // 01aa: lxor
      // 01ab: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b0: iastore
      // 01b1: dup
      // 01b2: sipush 31085
      // 01b5: ldc2_w 5873341137945615059
      // 01b8: lload 2
      // 01b9: lxor
      // 01ba: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01bf: sipush 15923
      // 01c2: ldc2_w 3483279439754698211
      // 01c5: lload 2
      // 01c6: lxor
      // 01c7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01cc: iastore
      // 01cd: dup
      // 01ce: sipush 3538
      // 01d1: ldc2_w 3159705147510140428
      // 01d4: lload 2
      // 01d5: lxor
      // 01d6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01db: sipush 27039
      // 01de: ldc2_w 2920499767952165417
      // 01e1: lload 2
      // 01e2: lxor
      // 01e3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e8: iastore
      // 01e9: dup
      // 01ea: sipush 20003
      // 01ed: ldc2_w 6505011495311011257
      // 01f0: lload 2
      // 01f1: lxor
      // 01f2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f7: sipush 27039
      // 01fa: ldc2_w 2920499767952165417
      // 01fd: lload 2
      // 01fe: lxor
      // 01ff: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0204: iastore
      // 0205: dup
      // 0206: sipush 9227
      // 0209: ldc2_w 2571256867942598632
      // 020c: lload 2
      // 020d: lxor
      // 020e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0213: sipush 248
      // 0216: ldc2_w 3661450188673524540
      // 0219: lload 2
      // 021a: lxor
      // 021b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0220: iastore
      // 0221: dup
      // 0222: sipush 27174
      // 0225: ldc2_w 3385029354948676074
      // 0228: lload 2
      // 0229: lxor
      // 022a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022f: sipush 3492
      // 0232: ldc2_w 4261203232841084517
      // 0235: lload 2
      // 0236: lxor
      // 0237: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023c: iastore
      // 023d: dup
      // 023e: sipush 26972
      // 0241: ldc2_w 4494788488995228308
      // 0244: lload 2
      // 0245: lxor
      // 0246: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024b: sipush 16111
      // 024e: ldc2_w 4654260802806062397
      // 0251: lload 2
      // 0252: lxor
      // 0253: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0258: iastore
      // 0259: dup
      // 025a: sipush 15484
      // 025d: ldc2_w 3502618464335208391
      // 0260: lload 2
      // 0261: lxor
      // 0262: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0267: sipush 15684
      // 026a: ldc2_w 5631579645189791416
      // 026d: lload 2
      // 026e: lxor
      // 026f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0274: iastore
      // 0275: dup
      // 0276: sipush 3518
      // 0279: ldc2_w 6842506543095819827
      // 027c: lload 2
      // 027d: lxor
      // 027e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0283: sipush 15923
      // 0286: ldc2_w 3483279439754698211
      // 0289: lload 2
      // 028a: lxor
      // 028b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0290: iastore
      // 0291: dup
      // 0292: sipush 23639
      // 0295: ldc2_w 6988415852161204168
      // 0298: lload 2
      // 0299: lxor
      // 029a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029f: sipush 9658
      // 02a2: ldc2_w 4487781695936005759
      // 02a5: lload 2
      // 02a6: lxor
      // 02a7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ac: iastore
      // 02ad: dup
      // 02ae: sipush 22324
      // 02b1: ldc2_w 8777226018407412913
      // 02b4: lload 2
      // 02b5: lxor
      // 02b6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02bb: sipush 10314
      // 02be: ldc2_w 2809796808893893556
      // 02c1: lload 2
      // 02c2: lxor
      // 02c3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c8: iastore
      // 02c9: dup
      // 02ca: sipush 19365
      // 02cd: ldc2_w 9027597651551250548
      // 02d0: lload 2
      // 02d1: lxor
      // 02d2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d7: sipush 29474
      // 02da: ldc2_w 194993252616196317
      // 02dd: lload 2
      // 02de: lxor
      // 02df: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e4: iastore
      // 02e5: dup
      // 02e6: sipush 18830
      // 02e9: ldc2_w 2036528502041602648
      // 02ec: lload 2
      // 02ed: lxor
      // 02ee: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f3: sipush 3492
      // 02f6: ldc2_w 4261203232841084517
      // 02f9: lload 2
      // 02fa: lxor
      // 02fb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0300: iastore
      // 0301: dup
      // 0302: sipush 11002
      // 0305: ldc2_w 7096704184851859769
      // 0308: lload 2
      // 0309: lxor
      // 030a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030f: sipush 27039
      // 0312: ldc2_w 2920499767952165417
      // 0315: lload 2
      // 0316: lxor
      // 0317: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031c: iastore
      // 031d: dup
      // 031e: sipush 358
      // 0321: ldc2_w 6878065504290644657
      // 0324: lload 2
      // 0325: lxor
      // 0326: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032b: sipush 248
      // 032e: ldc2_w 3661450188673524540
      // 0331: lload 2
      // 0332: lxor
      // 0333: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0338: iastore
      // 0339: dup
      // 033a: sipush 28101
      // 033d: ldc2_w 5982460366739951148
      // 0340: lload 2
      // 0341: lxor
      // 0342: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0347: sipush 248
      // 034a: ldc2_w 3661450188673524540
      // 034d: lload 2
      // 034e: lxor
      // 034f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0354: iastore
      // 0355: dup
      // 0356: sipush 21841
      // 0359: ldc2_w 3183415833427277507
      // 035c: lload 2
      // 035d: lxor
      // 035e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0363: sipush 11635
      // 0366: ldc2_w 6378192160497340038
      // 0369: lload 2
      // 036a: lxor
      // 036b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0370: iastore
      // 0371: dup
      // 0372: sipush 28049
      // 0375: ldc2_w 5758397069876350554
      // 0378: lload 2
      // 0379: lxor
      // 037a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037f: sipush 3492
      // 0382: ldc2_w 4261203232841084517
      // 0385: lload 2
      // 0386: lxor
      // 0387: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038c: iastore
      // 038d: dup
      // 038e: sipush 12514
      // 0391: ldc2_w 3962962228496307052
      // 0394: lload 2
      // 0395: lxor
      // 0396: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039b: sipush 21335
      // 039e: ldc2_w 7284221448473211029
      // 03a1: lload 2
      // 03a2: lxor
      // 03a3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a8: iastore
      // 03a9: dup
      // 03aa: sipush 19707
      // 03ad: ldc2_w 8708010063373332224
      // 03b0: lload 2
      // 03b1: lxor
      // 03b2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b7: sipush 16111
      // 03ba: ldc2_w 4654260802806062397
      // 03bd: lload 2
      // 03be: lxor
      // 03bf: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c4: iastore
      // 03c5: dup
      // 03c6: sipush 18290
      // 03c9: ldc2_w 497076755322430597
      // 03cc: lload 2
      // 03cd: lxor
      // 03ce: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d3: sipush 3492
      // 03d6: ldc2_w 4261203232841084517
      // 03d9: lload 2
      // 03da: lxor
      // 03db: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e0: iastore
      // 03e1: dup
      // 03e2: sipush 13009
      // 03e5: ldc2_w 4702743283130962215
      // 03e8: lload 2
      // 03e9: lxor
      // 03ea: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03ef: sipush 29474
      // 03f2: ldc2_w 194993252616196317
      // 03f5: lload 2
      // 03f6: lxor
      // 03f7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03fc: iastore
      // 03fd: dup
      // 03fe: sipush 5049
      // 0401: ldc2_w 4207591077269647416
      // 0404: lload 2
      // 0405: lxor
      // 0406: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040b: sipush 27039
      // 040e: ldc2_w 2920499767952165417
      // 0411: lload 2
      // 0412: lxor
      // 0413: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0418: iastore
      // 0419: dup
      // 041a: sipush 3641
      // 041d: ldc2_w 2028188201952423379
      // 0420: lload 2
      // 0421: lxor
      // 0422: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0427: sipush 10314
      // 042a: ldc2_w 2809796808893893556
      // 042d: lload 2
      // 042e: lxor
      // 042f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0434: iastore
      // 0435: dup
      // 0436: sipush 27053
      // 0439: ldc2_w 259369224643693115
      // 043c: lload 2
      // 043d: lxor
      // 043e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0443: sipush 3502
      // 0446: ldc2_w 3710427835611000434
      // 0449: lload 2
      // 044a: lxor
      // 044b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0450: iastore
      // 0451: dup
      // 0452: sipush 3492
      // 0455: ldc2_w 4261203232841084517
      // 0458: lload 2
      // 0459: lxor
      // 045a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045f: sipush 3492
      // 0462: ldc2_w 4261203232841084517
      // 0465: lload 2
      // 0466: lxor
      // 0467: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046c: iastore
      // 046d: dup
      // 046e: sipush 3752
      // 0471: ldc2_w 3749605255070461263
      // 0474: lload 2
      // 0475: lxor
      // 0476: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047b: sipush 9658
      // 047e: ldc2_w 4487781695936005759
      // 0481: lload 2
      // 0482: lxor
      // 0483: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0488: iastore
      // 0489: dup
      // 048a: sipush 10844
      // 048d: ldc2_w 6313266632439040461
      // 0490: lload 2
      // 0491: lxor
      // 0492: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0497: sipush 27039
      // 049a: ldc2_w 2920499767952165417
      // 049d: lload 2
      // 049e: lxor
      // 049f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a4: iastore
      // 04a5: dup
      // 04a6: sipush 26343
      // 04a9: ldc2_w 3591263642669073773
      // 04ac: lload 2
      // 04ad: lxor
      // 04ae: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b3: sipush 16111
      // 04b6: ldc2_w 4654260802806062397
      // 04b9: lload 2
      // 04ba: lxor
      // 04bb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c0: iastore
      // 04c1: dup
      // 04c2: sipush 23980
      // 04c5: ldc2_w 2412115733162950220
      // 04c8: lload 2
      // 04c9: lxor
      // 04ca: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04cf: sipush 3492
      // 04d2: ldc2_w 4261203232841084517
      // 04d5: lload 2
      // 04d6: lxor
      // 04d7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04dc: iastore
      // 04dd: dup
      // 04de: sipush 24745
      // 04e1: ldc2_w 7251391184256615264
      // 04e4: lload 2
      // 04e5: lxor
      // 04e6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04eb: sipush 18824
      // 04ee: ldc2_w 6843193729791486475
      // 04f1: lload 2
      // 04f2: lxor
      // 04f3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f8: iastore
      // 04f9: dup
      // 04fa: sipush 31634
      // 04fd: ldc2_w 2910265255847024652
      // 0500: lload 2
      // 0501: lxor
      // 0502: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0507: sipush 27039
      // 050a: ldc2_w 2920499767952165417
      // 050d: lload 2
      // 050e: lxor
      // 050f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0514: iastore
      // 0515: dup
      // 0516: sipush 26497
      // 0519: ldc2_w 4196992819299402837
      // 051c: lload 2
      // 051d: lxor
      // 051e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0523: sipush 15923
      // 0526: ldc2_w 3483279439754698211
      // 0529: lload 2
      // 052a: lxor
      // 052b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0530: iastore
      // 0531: dup
      // 0532: sipush 1692
      // 0535: ldc2_w 6096406468149716225
      // 0538: lload 2
      // 0539: lxor
      // 053a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053f: sipush 397
      // 0542: ldc2_w 8407102108174557822
      // 0545: lload 2
      // 0546: lxor
      // 0547: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054c: iastore
      // 054d: dup
      // 054e: sipush 24291
      // 0551: ldc2_w 9150538195485261164
      // 0554: lload 2
      // 0555: lxor
      // 0556: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055b: sipush 3492
      // 055e: ldc2_w 4261203232841084517
      // 0561: lload 2
      // 0562: lxor
      // 0563: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0568: iastore
      // 0569: dup
      // 056a: sipush 4612
      // 056d: ldc2_w 5916745096413458917
      // 0570: lload 2
      // 0571: lxor
      // 0572: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0577: sipush 18824
      // 057a: ldc2_w 6843193729791486475
      // 057d: lload 2
      // 057e: lxor
      // 057f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0584: iastore
      // 0585: dup
      // 0586: sipush 9843
      // 0589: ldc2_w 6441128996555687372
      // 058c: lload 2
      // 058d: lxor
      // 058e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0593: sipush 30049
      // 0596: ldc2_w 7294377645444093614
      // 0599: lload 2
      // 059a: lxor
      // 059b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a0: iastore
      // 05a1: dup
      // 05a2: sipush 5900
      // 05a5: ldc2_w 5108037414431732949
      // 05a8: lload 2
      // 05a9: lxor
      // 05aa: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05af: sipush 21335
      // 05b2: ldc2_w 7284221448473211029
      // 05b5: lload 2
      // 05b6: lxor
      // 05b7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05bc: iastore
      // 05bd: dup
      // 05be: sipush 29380
      // 05c1: ldc2_w 8501552634966364450
      // 05c4: lload 2
      // 05c5: lxor
      // 05c6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05cb: sipush 30647
      // 05ce: ldc2_w 8086689044342395983
      // 05d1: lload 2
      // 05d2: lxor
      // 05d3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d8: iastore
      // 05d9: dup
      // 05da: sipush 2427
      // 05dd: ldc2_w 2743383138788158199
      // 05e0: lload 2
      // 05e1: lxor
      // 05e2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e7: sipush 10314
      // 05ea: ldc2_w 2809796808893893556
      // 05ed: lload 2
      // 05ee: lxor
      // 05ef: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f4: iastore
      // 05f5: dup
      // 05f6: sipush 21658
      // 05f9: ldc2_w 187313761582053223
      // 05fc: lload 2
      // 05fd: lxor
      // 05fe: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0603: sipush 3492
      // 0606: ldc2_w 4261203232841084517
      // 0609: lload 2
      // 060a: lxor
      // 060b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0610: iastore
      // 0611: dup
      // 0612: sipush 27079
      // 0615: ldc2_w 144603852079974974
      // 0618: lload 2
      // 0619: lxor
      // 061a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061f: sipush 8557
      // 0622: ldc2_w 3267671537150231224
      // 0625: lload 2
      // 0626: lxor
      // 0627: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062c: iastore
      // 062d: dup
      // 062e: sipush 18889
      // 0631: ldc2_w 9103308102674115131
      // 0634: lload 2
      // 0635: lxor
      // 0636: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063b: sipush 3492
      // 063e: ldc2_w 4261203232841084517
      // 0641: lload 2
      // 0642: lxor
      // 0643: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0648: iastore
      // 0649: dup
      // 064a: sipush 6966
      // 064d: ldc2_w 6238761139826014385
      // 0650: lload 2
      // 0651: lxor
      // 0652: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0657: sipush 3502
      // 065a: ldc2_w 3710427835611000434
      // 065d: lload 2
      // 065e: lxor
      // 065f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0664: iastore
      // 0665: dup
      // 0666: sipush 12132
      // 0669: ldc2_w 1718324793376443521
      // 066c: lload 2
      // 066d: lxor
      // 066e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0673: sipush 30049
      // 0676: ldc2_w 7294377645444093614
      // 0679: lload 2
      // 067a: lxor
      // 067b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0680: iastore
      // 0681: dup
      // 0682: sipush 19624
      // 0685: ldc2_w 1265233274676178789
      // 0688: lload 2
      // 0689: lxor
      // 068a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068f: sipush 8557
      // 0692: ldc2_w 3267671537150231224
      // 0695: lload 2
      // 0696: lxor
      // 0697: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069c: iastore
      // 069d: dup
      // 069e: sipush 16235
      // 06a1: ldc2_w 6561085995493956832
      // 06a4: lload 2
      // 06a5: lxor
      // 06a6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06ab: sipush 29474
      // 06ae: ldc2_w 194993252616196317
      // 06b1: lload 2
      // 06b2: lxor
      // 06b3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b8: iastore
      // 06b9: dup
      // 06ba: sipush 18642
      // 06bd: ldc2_w 614709924668074818
      // 06c0: lload 2
      // 06c1: lxor
      // 06c2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c7: sipush 10314
      // 06ca: ldc2_w 2809796808893893556
      // 06cd: lload 2
      // 06ce: lxor
      // 06cf: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d4: iastore
      // 06d5: dup
      // 06d6: sipush 15040
      // 06d9: ldc2_w 2715888263189535000
      // 06dc: lload 2
      // 06dd: lxor
      // 06de: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e3: sipush 15923
      // 06e6: ldc2_w 3483279439754698211
      // 06e9: lload 2
      // 06ea: lxor
      // 06eb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f0: iastore
      // 06f1: dup
      // 06f2: sipush 7891
      // 06f5: ldc2_w 2598778616389287168
      // 06f8: lload 2
      // 06f9: lxor
      // 06fa: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06ff: sipush 3492
      // 0702: ldc2_w 4261203232841084517
      // 0705: lload 2
      // 0706: lxor
      // 0707: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070c: iastore
      // 070d: dup
      // 070e: sipush 15778
      // 0711: ldc2_w 3410628930857410130
      // 0714: lload 2
      // 0715: lxor
      // 0716: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071b: sipush 22036
      // 071e: ldc2_w 9171032644548490736
      // 0721: lload 2
      // 0722: lxor
      // 0723: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0728: iastore
      // 0729: dup
      // 072a: sipush 11635
      // 072d: ldc2_w 6378192160497340038
      // 0730: lload 2
      // 0731: lxor
      // 0732: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0737: sipush 8557
      // 073a: ldc2_w 3267671537150231224
      // 073d: lload 2
      // 073e: lxor
      // 073f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0744: iastore
      // 0745: dup
      // 0746: sipush 21915
      // 0749: ldc2_w 3492954402981213703
      // 074c: lload 2
      // 074d: lxor
      // 074e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0753: sipush 27426
      // 0756: ldc2_w 833488684305893612
      // 0759: lload 2
      // 075a: lxor
      // 075b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0760: iastore
      // 0761: dup
      // 0762: sipush 26737
      // 0765: ldc2_w 4193695585106873320
      // 0768: lload 2
      // 0769: lxor
      // 076a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076f: sipush 397
      // 0772: ldc2_w 8407102108174557822
      // 0775: lload 2
      // 0776: lxor
      // 0777: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077c: iastore
      // 077d: dup
      // 077e: sipush 8452
      // 0781: ldc2_w 1228761728119833318
      // 0784: lload 2
      // 0785: lxor
      // 0786: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078b: sipush 3492
      // 078e: ldc2_w 4261203232841084517
      // 0791: lload 2
      // 0792: lxor
      // 0793: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0798: iastore
      // 0799: dup
      // 079a: sipush 279
      // 079d: ldc2_w 1181618429809107584
      // 07a0: lload 2
      // 07a1: lxor
      // 07a2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a7: sipush 21335
      // 07aa: ldc2_w 7284221448473211029
      // 07ad: lload 2
      // 07ae: lxor
      // 07af: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b4: iastore
      // 07b5: dup
      // 07b6: sipush 31732
      // 07b9: ldc2_w 3880522800854194219
      // 07bc: lload 2
      // 07bd: lxor
      // 07be: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c3: sipush 3502
      // 07c6: ldc2_w 3710427835611000434
      // 07c9: lload 2
      // 07ca: lxor
      // 07cb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d0: iastore
      // 07d1: dup
      // 07d2: sipush 25378
      // 07d5: ldc2_w 6084624674600894613
      // 07d8: lload 2
      // 07d9: lxor
      // 07da: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07df: sipush 3492
      // 07e2: ldc2_w 4261203232841084517
      // 07e5: lload 2
      // 07e6: lxor
      // 07e7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07ec: iastore
      // 07ed: dup
      // 07ee: sipush 19074
      // 07f1: ldc2_w 276251170205329730
      // 07f4: lload 2
      // 07f5: lxor
      // 07f6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07fb: sipush 21335
      // 07fe: ldc2_w 7284221448473211029
      // 0801: lload 2
      // 0802: lxor
      // 0803: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0808: iastore
      // 0809: dup
      // 080a: sipush 28339
      // 080d: ldc2_w 7194909565109652824
      // 0810: lload 2
      // 0811: lxor
      // 0812: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0817: sipush 9658
      // 081a: ldc2_w 4487781695936005759
      // 081d: lload 2
      // 081e: lxor
      // 081f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0824: iastore
      // 0825: dup
      // 0826: sipush 16831
      // 0829: ldc2_w 5842344497364656738
      // 082c: lload 2
      // 082d: lxor
      // 082e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0833: sipush 3492
      // 0836: ldc2_w 4261203232841084517
      // 0839: lload 2
      // 083a: lxor
      // 083b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0840: iastore
      // 0841: dup
      // 0842: sipush 4270
      // 0845: ldc2_w 8584426402907763526
      // 0848: lload 2
      // 0849: lxor
      // 084a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084f: sipush 15684
      // 0852: ldc2_w 5631579645189791416
      // 0855: lload 2
      // 0856: lxor
      // 0857: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085c: iastore
      // 085d: dup
      // 085e: sipush 11336
      // 0861: ldc2_w 1290863626982854566
      // 0864: lload 2
      // 0865: lxor
      // 0866: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086b: sipush 3502
      // 086e: ldc2_w 3710427835611000434
      // 0871: lload 2
      // 0872: lxor
      // 0873: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0878: iastore
      // 0879: dup
      // 087a: sipush 8633
      // 087d: ldc2_w 5367980247180771873
      // 0880: lload 2
      // 0881: lxor
      // 0882: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0887: sipush 10314
      // 088a: ldc2_w 2809796808893893556
      // 088d: lload 2
      // 088e: lxor
      // 088f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0894: iastore
      // 0895: dup
      // 0896: sipush 11674
      // 0899: ldc2_w 6121122259714739792
      // 089c: lload 2
      // 089d: lxor
      // 089e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a3: sipush 3752
      // 08a6: ldc2_w 3749605255070461263
      // 08a9: lload 2
      // 08aa: lxor
      // 08ab: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b0: iastore
      // 08b1: ldc2_w -356177587625164324
      // 08b4: lload 2
      // 08b5: invokedynamic h (Ljava/lang/Object;JJ)La/N9; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ba: invokestatic a/sm.o (La/N9;)V
      // 08bd: aload 0
      // 08be: getfield a/PY.c La/AQ;
      // 08c1: bipush 0
      // 08c2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 08c5: ldc2_w -356299500943315810
      // 08c8: lload 2
      // 08c9: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ce: pop
      // 08cf: goto 08dc
      // 08d2: ldc2_w -359913430112834076
      // 08d5: lload 2
      // 08d6: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08db: athrow
      // 08dc: aload 0
      // 08dd: getfield a/PY.c La/AQ;
      // 08e0: ldc2_w -356046183388786093
      // 08e3: lload 2
      // 08e4: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e9: checkcast java/lang/Boolean
      // 08ec: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 08ef: aload 4
      // 08f1: ifnonnull 092e
      // 08f4: dup
      // 08f5: istore 5
      // 08f7: ifeq 0911
      // 08fa: iload 5
      // 08fc: sipush 11043
      // 08ff: ldc2_w 3766412749192890578
      // 0902: lload 2
      // 0903: lxor
      // 0904: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0909: ixor
      // 090a: istore 6
      // 090c: aload 4
      // 090e: ifnull 113d
      // 0911: iload 5
      // 0913: sipush 3546
      // 0916: ldc2_w 4420804601975746103
      // 0919: lload 2
      // 091a: lxor
      // 091b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0920: ixor
      // 0921: goto 092e
      // 0924: ldc2_w -359913430112834076
      // 0927: lload 2
      // 0928: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092d: athrow
      // 092e: istore 6
      // 0930: aload 4
      // 0932: ifnull 113d
      // 0935: ldc2_w -356437842315914330
      // 0938: lload 2
      // 0939: invokedynamic h (JJ)La/ia; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093e: ldc2_w -355979427300435566
      // 0941: lload 2
      // 0942: invokedynamic Ý (Ljava/lang/Object;JJ)La/DN; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0947: ldc2_w -359967805763644918
      // 094a: lload 2
      // 094b: invokedynamic Ý (Ljava/lang/Object;JJ)Z bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0950: aload 4
      // 0952: ifnonnull 099c
      // 0955: goto 0962
      // 0958: ldc2_w -359913430112834076
      // 095b: lload 2
      // 095c: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0961: athrow
      // 0962: dup
      // 0963: istore 5
      // 0965: ifeq 097f
      // 0968: iload 5
      // 096a: sipush 9883
      // 096d: ldc2_w 6189054145496417569
      // 0970: lload 2
      // 0971: lxor
      // 0972: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0977: ixor
      // 0978: istore 6
      // 097a: aload 4
      // 097c: ifnull 113d
      // 097f: iload 5
      // 0981: sipush 22117
      // 0984: ldc2_w 876004533816587679
      // 0987: lload 2
      // 0988: lxor
      // 0989: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098e: ixor
      // 098f: goto 099c
      // 0992: ldc2_w -359913430112834076
      // 0995: lload 2
      // 0996: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099b: athrow
      // 099c: istore 6
      // 099e: aload 4
      // 09a0: ifnull 113d
      // 09a3: sipush 8633
      // 09a6: ldc2_w 5367980247180771873
      // 09a9: lload 2
      // 09aa: lxor
      // 09ab: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b0: newarray 10
      // 09b2: dup
      // 09b3: bipush 0
      // 09b4: bipush 27
      // 09b6: ldc2_w 31659898593616815
      // 09b9: lload 2
      // 09ba: lxor
      // 09bb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c0: iastore
      // 09c1: dup
      // 09c2: bipush 1
      // 09c3: sipush 16111
      // 09c6: ldc2_w 4654260802806062397
      // 09c9: lload 2
      // 09ca: lxor
      // 09cb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d0: iastore
      // 09d1: dup
      // 09d2: bipush 2
      // 09d3: sipush 15923
      // 09d6: ldc2_w 3483279439754698211
      // 09d9: lload 2
      // 09da: lxor
      // 09db: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e0: iastore
      // 09e1: dup
      // 09e2: bipush 3
      // 09e3: sipush 10314
      // 09e6: ldc2_w 2809796808893893556
      // 09e9: lload 2
      // 09ea: lxor
      // 09eb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f0: iastore
      // 09f1: dup
      // 09f2: bipush 4
      // 09f3: sipush 8557
      // 09f6: ldc2_w 3267671537150231224
      // 09f9: lload 2
      // 09fa: lxor
      // 09fb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a00: iastore
      // 0a01: dup
      // 0a02: bipush 5
      // 0a03: sipush 29710
      // 0a06: ldc2_w 9190932783000410082
      // 0a09: lload 2
      // 0a0a: lxor
      // 0a0b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a10: iastore
      // 0a11: dup
      // 0a12: sipush 31061
      // 0a15: ldc2_w 5050431316754225810
      // 0a18: lload 2
      // 0a19: lxor
      // 0a1a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1f: sipush 3492
      // 0a22: ldc2_w 4261203232841084517
      // 0a25: lload 2
      // 0a26: lxor
      // 0a27: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2c: iastore
      // 0a2d: dup
      // 0a2e: sipush 12495
      // 0a31: ldc2_w 7426197023164502854
      // 0a34: lload 2
      // 0a35: lxor
      // 0a36: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3b: sipush 22036
      // 0a3e: ldc2_w 9171032644548490736
      // 0a41: lload 2
      // 0a42: lxor
      // 0a43: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a48: iastore
      // 0a49: dup
      // 0a4a: sipush 31085
      // 0a4d: ldc2_w 5873341137945615059
      // 0a50: lload 2
      // 0a51: lxor
      // 0a52: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a57: sipush 15923
      // 0a5a: ldc2_w 3483279439754698211
      // 0a5d: lload 2
      // 0a5e: lxor
      // 0a5f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a64: iastore
      // 0a65: dup
      // 0a66: sipush 3538
      // 0a69: ldc2_w 3159705147510140428
      // 0a6c: lload 2
      // 0a6d: lxor
      // 0a6e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a73: sipush 27039
      // 0a76: ldc2_w 2920499767952165417
      // 0a79: lload 2
      // 0a7a: lxor
      // 0a7b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a80: iastore
      // 0a81: dup
      // 0a82: sipush 20003
      // 0a85: ldc2_w 6505011495311011257
      // 0a88: lload 2
      // 0a89: lxor
      // 0a8a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8f: sipush 27039
      // 0a92: ldc2_w 2920499767952165417
      // 0a95: lload 2
      // 0a96: lxor
      // 0a97: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9c: iastore
      // 0a9d: dup
      // 0a9e: sipush 9227
      // 0aa1: ldc2_w 2571256867942598632
      // 0aa4: lload 2
      // 0aa5: lxor
      // 0aa6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aab: sipush 248
      // 0aae: ldc2_w 3661450188673524540
      // 0ab1: lload 2
      // 0ab2: lxor
      // 0ab3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab8: iastore
      // 0ab9: dup
      // 0aba: sipush 27174
      // 0abd: ldc2_w 3385029354948676074
      // 0ac0: lload 2
      // 0ac1: lxor
      // 0ac2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac7: sipush 3492
      // 0aca: ldc2_w 4261203232841084517
      // 0acd: lload 2
      // 0ace: lxor
      // 0acf: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad4: iastore
      // 0ad5: dup
      // 0ad6: sipush 26972
      // 0ad9: ldc2_w 4494788488995228308
      // 0adc: lload 2
      // 0add: lxor
      // 0ade: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae3: sipush 16111
      // 0ae6: ldc2_w 4654260802806062397
      // 0ae9: lload 2
      // 0aea: lxor
      // 0aeb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af0: iastore
      // 0af1: dup
      // 0af2: sipush 15484
      // 0af5: ldc2_w 3502618464335208391
      // 0af8: lload 2
      // 0af9: lxor
      // 0afa: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aff: sipush 15684
      // 0b02: ldc2_w 5631579645189791416
      // 0b05: lload 2
      // 0b06: lxor
      // 0b07: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0c: iastore
      // 0b0d: dup
      // 0b0e: sipush 3518
      // 0b11: ldc2_w 6842506543095819827
      // 0b14: lload 2
      // 0b15: lxor
      // 0b16: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1b: sipush 15923
      // 0b1e: ldc2_w 3483279439754698211
      // 0b21: lload 2
      // 0b22: lxor
      // 0b23: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b28: iastore
      // 0b29: dup
      // 0b2a: sipush 23639
      // 0b2d: ldc2_w 6988415852161204168
      // 0b30: lload 2
      // 0b31: lxor
      // 0b32: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b37: sipush 9658
      // 0b3a: ldc2_w 4487781695936005759
      // 0b3d: lload 2
      // 0b3e: lxor
      // 0b3f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b44: iastore
      // 0b45: dup
      // 0b46: sipush 22324
      // 0b49: ldc2_w 8777226018407412913
      // 0b4c: lload 2
      // 0b4d: lxor
      // 0b4e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b53: sipush 10314
      // 0b56: ldc2_w 2809796808893893556
      // 0b59: lload 2
      // 0b5a: lxor
      // 0b5b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b60: iastore
      // 0b61: dup
      // 0b62: sipush 19365
      // 0b65: ldc2_w 9027597651551250548
      // 0b68: lload 2
      // 0b69: lxor
      // 0b6a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6f: sipush 29474
      // 0b72: ldc2_w 194993252616196317
      // 0b75: lload 2
      // 0b76: lxor
      // 0b77: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7c: iastore
      // 0b7d: dup
      // 0b7e: sipush 18830
      // 0b81: ldc2_w 2036528502041602648
      // 0b84: lload 2
      // 0b85: lxor
      // 0b86: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8b: sipush 3492
      // 0b8e: ldc2_w 4261203232841084517
      // 0b91: lload 2
      // 0b92: lxor
      // 0b93: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b98: iastore
      // 0b99: dup
      // 0b9a: sipush 11002
      // 0b9d: ldc2_w 7096704184851859769
      // 0ba0: lload 2
      // 0ba1: lxor
      // 0ba2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba7: sipush 27039
      // 0baa: ldc2_w 2920499767952165417
      // 0bad: lload 2
      // 0bae: lxor
      // 0baf: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb4: iastore
      // 0bb5: dup
      // 0bb6: sipush 358
      // 0bb9: ldc2_w 6878065504290644657
      // 0bbc: lload 2
      // 0bbd: lxor
      // 0bbe: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc3: sipush 248
      // 0bc6: ldc2_w 3661450188673524540
      // 0bc9: lload 2
      // 0bca: lxor
      // 0bcb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd0: iastore
      // 0bd1: dup
      // 0bd2: sipush 28101
      // 0bd5: ldc2_w 5982460366739951148
      // 0bd8: lload 2
      // 0bd9: lxor
      // 0bda: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bdf: sipush 248
      // 0be2: ldc2_w 3661450188673524540
      // 0be5: lload 2
      // 0be6: lxor
      // 0be7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bec: iastore
      // 0bed: dup
      // 0bee: sipush 21841
      // 0bf1: ldc2_w 3183415833427277507
      // 0bf4: lload 2
      // 0bf5: lxor
      // 0bf6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bfb: sipush 3492
      // 0bfe: ldc2_w 4261203232841084517
      // 0c01: lload 2
      // 0c02: lxor
      // 0c03: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c08: iastore
      // 0c09: dup
      // 0c0a: sipush 28049
      // 0c0d: ldc2_w 5758397069876350554
      // 0c10: lload 2
      // 0c11: lxor
      // 0c12: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c17: sipush 8557
      // 0c1a: ldc2_w 3267671537150231224
      // 0c1d: lload 2
      // 0c1e: lxor
      // 0c1f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c24: iastore
      // 0c25: dup
      // 0c26: sipush 12514
      // 0c29: ldc2_w 3962962228496307052
      // 0c2c: lload 2
      // 0c2d: lxor
      // 0c2e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c33: sipush 248
      // 0c36: ldc2_w 3661450188673524540
      // 0c39: lload 2
      // 0c3a: lxor
      // 0c3b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c40: iastore
      // 0c41: dup
      // 0c42: sipush 19707
      // 0c45: ldc2_w 8708010063373332224
      // 0c48: lload 2
      // 0c49: lxor
      // 0c4a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4f: sipush 16111
      // 0c52: ldc2_w 4654260802806062397
      // 0c55: lload 2
      // 0c56: lxor
      // 0c57: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5c: iastore
      // 0c5d: dup
      // 0c5e: sipush 18290
      // 0c61: ldc2_w 497076755322430597
      // 0c64: lload 2
      // 0c65: lxor
      // 0c66: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6b: sipush 10314
      // 0c6e: ldc2_w 2809796808893893556
      // 0c71: lload 2
      // 0c72: lxor
      // 0c73: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c78: iastore
      // 0c79: dup
      // 0c7a: sipush 13009
      // 0c7d: ldc2_w 4702743283130962215
      // 0c80: lload 2
      // 0c81: lxor
      // 0c82: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c87: sipush 15923
      // 0c8a: ldc2_w 3483279439754698211
      // 0c8d: lload 2
      // 0c8e: lxor
      // 0c8f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c94: iastore
      // 0c95: dup
      // 0c96: sipush 5049
      // 0c99: ldc2_w 4207591077269647416
      // 0c9c: lload 2
      // 0c9d: lxor
      // 0c9e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca3: sipush 3492
      // 0ca6: ldc2_w 4261203232841084517
      // 0ca9: lload 2
      // 0caa: lxor
      // 0cab: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb0: iastore
      // 0cb1: dup
      // 0cb2: sipush 3641
      // 0cb5: ldc2_w 2028188201952423379
      // 0cb8: lload 2
      // 0cb9: lxor
      // 0cba: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cbf: sipush 8557
      // 0cc2: ldc2_w 3267671537150231224
      // 0cc5: lload 2
      // 0cc6: lxor
      // 0cc7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ccc: iastore
      // 0ccd: dup
      // 0cce: sipush 27053
      // 0cd1: ldc2_w 259369224643693115
      // 0cd4: lload 2
      // 0cd5: lxor
      // 0cd6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cdb: sipush 9658
      // 0cde: ldc2_w 4487781695936005759
      // 0ce1: lload 2
      // 0ce2: lxor
      // 0ce3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce8: iastore
      // 0ce9: dup
      // 0cea: sipush 3492
      // 0ced: ldc2_w 4261203232841084517
      // 0cf0: lload 2
      // 0cf1: lxor
      // 0cf2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf7: sipush 3492
      // 0cfa: ldc2_w 4261203232841084517
      // 0cfd: lload 2
      // 0cfe: lxor
      // 0cff: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d04: iastore
      // 0d05: dup
      // 0d06: sipush 3752
      // 0d09: ldc2_w 3749605255070461263
      // 0d0c: lload 2
      // 0d0d: lxor
      // 0d0e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d13: sipush 10314
      // 0d16: ldc2_w 2809796808893893556
      // 0d19: lload 2
      // 0d1a: lxor
      // 0d1b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d20: iastore
      // 0d21: dup
      // 0d22: sipush 10844
      // 0d25: ldc2_w 6313266632439040461
      // 0d28: lload 2
      // 0d29: lxor
      // 0d2a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2f: sipush 15923
      // 0d32: ldc2_w 3483279439754698211
      // 0d35: lload 2
      // 0d36: lxor
      // 0d37: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3c: iastore
      // 0d3d: dup
      // 0d3e: sipush 26343
      // 0d41: ldc2_w 3591263642669073773
      // 0d44: lload 2
      // 0d45: lxor
      // 0d46: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4b: sipush 15923
      // 0d4e: ldc2_w 3483279439754698211
      // 0d51: lload 2
      // 0d52: lxor
      // 0d53: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d58: iastore
      // 0d59: dup
      // 0d5a: sipush 23980
      // 0d5d: ldc2_w 2412115733162950220
      // 0d60: lload 2
      // 0d61: lxor
      // 0d62: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d67: sipush 27039
      // 0d6a: ldc2_w 2920499767952165417
      // 0d6d: lload 2
      // 0d6e: lxor
      // 0d6f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d74: iastore
      // 0d75: dup
      // 0d76: sipush 24745
      // 0d79: ldc2_w 7251391184256615264
      // 0d7c: lload 2
      // 0d7d: lxor
      // 0d7e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d83: sipush 15923
      // 0d86: ldc2_w 3483279439754698211
      // 0d89: lload 2
      // 0d8a: lxor
      // 0d8b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d90: iastore
      // 0d91: dup
      // 0d92: sipush 31634
      // 0d95: ldc2_w 2910265255847024652
      // 0d98: lload 2
      // 0d99: lxor
      // 0d9a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9f: sipush 11635
      // 0da2: ldc2_w 6378192160497340038
      // 0da5: lload 2
      // 0da6: lxor
      // 0da7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dac: iastore
      // 0dad: dup
      // 0dae: sipush 26497
      // 0db1: ldc2_w 4196992819299402837
      // 0db4: lload 2
      // 0db5: lxor
      // 0db6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dbb: sipush 3492
      // 0dbe: ldc2_w 4261203232841084517
      // 0dc1: lload 2
      // 0dc2: lxor
      // 0dc3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc8: iastore
      // 0dc9: dup
      // 0dca: sipush 1692
      // 0dcd: ldc2_w 6096406468149716225
      // 0dd0: lload 2
      // 0dd1: lxor
      // 0dd2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd7: sipush 15923
      // 0dda: ldc2_w 3483279439754698211
      // 0ddd: lload 2
      // 0dde: lxor
      // 0ddf: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de4: iastore
      // 0de5: dup
      // 0de6: sipush 24291
      // 0de9: ldc2_w 9150538195485261164
      // 0dec: lload 2
      // 0ded: lxor
      // 0dee: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df3: sipush 10314
      // 0df6: ldc2_w 2809796808893893556
      // 0df9: lload 2
      // 0dfa: lxor
      // 0dfb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e00: iastore
      // 0e01: dup
      // 0e02: sipush 4612
      // 0e05: ldc2_w 5916745096413458917
      // 0e08: lload 2
      // 0e09: lxor
      // 0e0a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0f: sipush 27426
      // 0e12: ldc2_w 833488684305893612
      // 0e15: lload 2
      // 0e16: lxor
      // 0e17: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1c: iastore
      // 0e1d: dup
      // 0e1e: sipush 9843
      // 0e21: ldc2_w 6441128996555687372
      // 0e24: lload 2
      // 0e25: lxor
      // 0e26: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2b: sipush 27039
      // 0e2e: ldc2_w 2920499767952165417
      // 0e31: lload 2
      // 0e32: lxor
      // 0e33: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e38: iastore
      // 0e39: dup
      // 0e3a: sipush 5900
      // 0e3d: ldc2_w 5108037414431732949
      // 0e40: lload 2
      // 0e41: lxor
      // 0e42: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e47: sipush 15923
      // 0e4a: ldc2_w 3483279439754698211
      // 0e4d: lload 2
      // 0e4e: lxor
      // 0e4f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e54: iastore
      // 0e55: dup
      // 0e56: sipush 29380
      // 0e59: ldc2_w 8501552634966364450
      // 0e5c: lload 2
      // 0e5d: lxor
      // 0e5e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e63: sipush 29474
      // 0e66: ldc2_w 194993252616196317
      // 0e69: lload 2
      // 0e6a: lxor
      // 0e6b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e70: iastore
      // 0e71: dup
      // 0e72: sipush 2427
      // 0e75: ldc2_w 2743383138788158199
      // 0e78: lload 2
      // 0e79: lxor
      // 0e7a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7f: sipush 21335
      // 0e82: ldc2_w 7284221448473211029
      // 0e85: lload 2
      // 0e86: lxor
      // 0e87: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8c: iastore
      // 0e8d: dup
      // 0e8e: sipush 21658
      // 0e91: ldc2_w 187313761582053223
      // 0e94: lload 2
      // 0e95: lxor
      // 0e96: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9b: sipush 9658
      // 0e9e: ldc2_w 4487781695936005759
      // 0ea1: lload 2
      // 0ea2: lxor
      // 0ea3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea8: iastore
      // 0ea9: dup
      // 0eaa: sipush 27079
      // 0ead: ldc2_w 144603852079974974
      // 0eb0: lload 2
      // 0eb1: lxor
      // 0eb2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb7: sipush 28076
      // 0eba: ldc2_w 3998426407774342744
      // 0ebd: lload 2
      // 0ebe: lxor
      // 0ebf: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec4: iastore
      // 0ec5: dup
      // 0ec6: sipush 18889
      // 0ec9: ldc2_w 9103308102674115131
      // 0ecc: lload 2
      // 0ecd: lxor
      // 0ece: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed3: sipush 3502
      // 0ed6: ldc2_w 3710427835611000434
      // 0ed9: lload 2
      // 0eda: lxor
      // 0edb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee0: iastore
      // 0ee1: dup
      // 0ee2: sipush 6966
      // 0ee5: ldc2_w 6238761139826014385
      // 0ee8: lload 2
      // 0ee9: lxor
      // 0eea: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eef: sipush 3492
      // 0ef2: ldc2_w 4261203232841084517
      // 0ef5: lload 2
      // 0ef6: lxor
      // 0ef7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0efc: iastore
      // 0efd: dup
      // 0efe: sipush 12132
      // 0f01: ldc2_w 1718324793376443521
      // 0f04: lload 2
      // 0f05: lxor
      // 0f06: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0b: sipush 27426
      // 0f0e: ldc2_w 833488684305893612
      // 0f11: lload 2
      // 0f12: lxor
      // 0f13: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f18: iastore
      // 0f19: dup
      // 0f1a: sipush 19624
      // 0f1d: ldc2_w 1265233274676178789
      // 0f20: lload 2
      // 0f21: lxor
      // 0f22: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f27: sipush 8557
      // 0f2a: ldc2_w 3267671537150231224
      // 0f2d: lload 2
      // 0f2e: lxor
      // 0f2f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f34: iastore
      // 0f35: dup
      // 0f36: sipush 16235
      // 0f39: ldc2_w 6561085995493956832
      // 0f3c: lload 2
      // 0f3d: lxor
      // 0f3e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f43: sipush 9658
      // 0f46: ldc2_w 4487781695936005759
      // 0f49: lload 2
      // 0f4a: lxor
      // 0f4b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f50: iastore
      // 0f51: dup
      // 0f52: sipush 18642
      // 0f55: ldc2_w 614709924668074818
      // 0f58: lload 2
      // 0f59: lxor
      // 0f5a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5f: sipush 3492
      // 0f62: ldc2_w 4261203232841084517
      // 0f65: lload 2
      // 0f66: lxor
      // 0f67: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6c: iastore
      // 0f6d: dup
      // 0f6e: sipush 15040
      // 0f71: ldc2_w 2715888263189535000
      // 0f74: lload 2
      // 0f75: lxor
      // 0f76: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7b: sipush 3502
      // 0f7e: ldc2_w 3710427835611000434
      // 0f81: lload 2
      // 0f82: lxor
      // 0f83: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f88: iastore
      // 0f89: dup
      // 0f8a: sipush 7891
      // 0f8d: ldc2_w 2598778616389287168
      // 0f90: lload 2
      // 0f91: lxor
      // 0f92: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f97: sipush 10314
      // 0f9a: ldc2_w 2809796808893893556
      // 0f9d: lload 2
      // 0f9e: lxor
      // 0f9f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa4: iastore
      // 0fa5: dup
      // 0fa6: sipush 15778
      // 0fa9: ldc2_w 3410628930857410130
      // 0fac: lload 2
      // 0fad: lxor
      // 0fae: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb3: sipush 10314
      // 0fb6: ldc2_w 2809796808893893556
      // 0fb9: lload 2
      // 0fba: lxor
      // 0fbb: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc0: iastore
      // 0fc1: dup
      // 0fc2: sipush 11635
      // 0fc5: ldc2_w 6378192160497340038
      // 0fc8: lload 2
      // 0fc9: lxor
      // 0fca: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fcf: sipush 3492
      // 0fd2: ldc2_w 4261203232841084517
      // 0fd5: lload 2
      // 0fd6: lxor
      // 0fd7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fdc: iastore
      // 0fdd: dup
      // 0fde: sipush 21915
      // 0fe1: ldc2_w 3492954402981213703
      // 0fe4: lload 2
      // 0fe5: lxor
      // 0fe6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0feb: sipush 16111
      // 0fee: ldc2_w 4654260802806062397
      // 0ff1: lload 2
      // 0ff2: lxor
      // 0ff3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff8: iastore
      // 0ff9: dup
      // 0ffa: sipush 26737
      // 0ffd: ldc2_w 4193695585106873320
      // 1000: lload 2
      // 1001: lxor
      // 1002: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1007: sipush 30049
      // 100a: ldc2_w 7294377645444093614
      // 100d: lload 2
      // 100e: lxor
      // 100f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1014: iastore
      // 1015: dup
      // 1016: sipush 8452
      // 1019: ldc2_w 1228761728119833318
      // 101c: lload 2
      // 101d: lxor
      // 101e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1023: sipush 10314
      // 1026: ldc2_w 2809796808893893556
      // 1029: lload 2
      // 102a: lxor
      // 102b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1030: iastore
      // 1031: dup
      // 1032: sipush 279
      // 1035: ldc2_w 1181618429809107584
      // 1038: lload 2
      // 1039: lxor
      // 103a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103f: sipush 3492
      // 1042: ldc2_w 4261203232841084517
      // 1045: lload 2
      // 1046: lxor
      // 1047: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104c: iastore
      // 104d: dup
      // 104e: sipush 31732
      // 1051: ldc2_w 3880522800854194219
      // 1054: lload 2
      // 1055: lxor
      // 1056: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105b: sipush 27426
      // 105e: ldc2_w 833488684305893612
      // 1061: lload 2
      // 1062: lxor
      // 1063: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1068: iastore
      // 1069: dup
      // 106a: sipush 25378
      // 106d: ldc2_w 6084624674600894613
      // 1070: lload 2
      // 1071: lxor
      // 1072: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1077: sipush 30647
      // 107a: ldc2_w 8086689044342395983
      // 107d: lload 2
      // 107e: lxor
      // 107f: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1084: iastore
      // 1085: dup
      // 1086: sipush 19074
      // 1089: ldc2_w 276251170205329730
      // 108c: lload 2
      // 108d: lxor
      // 108e: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1093: sipush 21335
      // 1096: ldc2_w 7284221448473211029
      // 1099: lload 2
      // 109a: lxor
      // 109b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a0: iastore
      // 10a1: dup
      // 10a2: sipush 28339
      // 10a5: ldc2_w 7194909565109652824
      // 10a8: lload 2
      // 10a9: lxor
      // 10aa: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10af: sipush 10314
      // 10b2: ldc2_w 2809796808893893556
      // 10b5: lload 2
      // 10b6: lxor
      // 10b7: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10bc: iastore
      // 10bd: dup
      // 10be: sipush 16831
      // 10c1: ldc2_w 5842344497364656738
      // 10c4: lload 2
      // 10c5: lxor
      // 10c6: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10cb: sipush 9658
      // 10ce: ldc2_w 4487781695936005759
      // 10d1: lload 2
      // 10d2: lxor
      // 10d3: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d8: iastore
      // 10d9: dup
      // 10da: sipush 4270
      // 10dd: ldc2_w 8584426402907763526
      // 10e0: lload 2
      // 10e1: lxor
      // 10e2: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e7: sipush 16111
      // 10ea: ldc2_w 4654260802806062397
      // 10ed: lload 2
      // 10ee: lxor
      // 10ef: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f4: iastore
      // 10f5: dup
      // 10f6: sipush 11336
      // 10f9: ldc2_w 1290863626982854566
      // 10fc: lload 2
      // 10fd: lxor
      // 10fe: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1103: sipush 3752
      // 1106: ldc2_w 3749605255070461263
      // 1109: lload 2
      // 110a: lxor
      // 110b: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1110: iastore
      // 1111: ldc2_w -356177587625164324
      // 1114: lload 2
      // 1115: invokedynamic h (Ljava/lang/Object;JJ)La/N9; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111a: invokestatic a/sm.o (La/N9;)V
      // 111d: aload 0
      // 111e: getfield a/PY.c La/AQ;
      // 1121: bipush 0
      // 1122: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1125: ldc2_w -356299500943315810
      // 1128: lload 2
      // 1129: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112e: pop
      // 112f: goto 113c
      // 1132: ldc2_w -359913430112834076
      // 1135: lload 2
      // 1136: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/PY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113b: athrow
      // 113c: return
      // 113d: iload 6
      // 113f: iload 5
      // 1141: ixor
      // 1142: sipush 28804
      // 1145: ldc2_w 8467963863894414084
      // 1148: lload 2
      // 1149: lxor
      // 114a: invokedynamic q (IJ)I bsm=a/PY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114f: ixor
      // 1150: tableswitch 48 0 7 -4165 -20 -20 -2164 -4275 -1965 -2075 -2164
      // 1180: aconst_null
      // 1181: athrow
      // try (17 -> 20): 21 a/Pl
      // try (33 -> 39): 40 a/Pl
      // try (35 -> 46): 46 a/Pl
      // try (62 -> 75): 76 a/Pl
      // try (91 -> 100): 101 a/Pl
      // try (106 -> 966): 967 a/Pl
      // try (991 -> 1000): 1001 a/Pl
      // try (1006 -> 1019): 1020 a/Pl
      // try (1035 -> 1044): 1045 a/Pl
      // try (1050 -> 1886): 1887 a/Pl
   }

   native void j(Object[] var1);

   native boolean a(Object[] var1);

   native void U(Object[] var1);

   private native void L(long var1);

   public static native void b(AY[] var0);

   public static AY[] v() {
      return W;
   }

   static {
      Loader.initClass(PY.class);
      _4df6c142ad6fd362bee8e749691ea97a();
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

   private static native void _4df6c142ad6fd362bee8e749691ea97a();
}
