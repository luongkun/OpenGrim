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

public class h4 extends xC {
   private final AQ b;
   private final AQ r;
   private final bJ k;
   private final bN S;
   private final bE X;
   private final bE I;
   private final bE s;
   private final bN n;
   private final bE U;
   private final bE G;
   private final AQ E;
   private final AC l;
   private final AV w;
   private final BX p;
   private final Bg z;
   private final BA h;
   private final Bv L;
   private final BD v;
   private B2 R;
   private static int Z;
   private static long a;
   private static String c;
   private static long[] d;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] j;
   private static String[] o;

   public h4() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 0000: getstatic a/h4.a J
      // 0003: ldc2_w 11380080097707
      // 0006: lxor
      // 0007: lstore 1
      // 0008: lload 1
      // 0009: dup2
      // 000a: ldc2_w 47951869782409
      // 000d: lxor
      // 000e: lstore 3
      // 000f: dup2
      // 0010: ldc2_w 120456101632561
      // 0013: lxor
      // 0014: lstore 5
      // 0016: dup2
      // 0017: ldc2_w 78935240490146
      // 001a: lxor
      // 001b: lstore 7
      // 001d: pop2
      // 001e: aload 0
      // 001f: sipush 30517
      // 0022: ldc2_w 8824024165960761044
      // 0025: lload 1
      // 0026: lxor
      // 0027: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 002c: bipush 0
      // 002d: getstatic a/zO.c La/zO;
      // 0030: invokestatic a/eu.B (IZLa/zO;)La/eu;
      // 0033: invokespecial a/xC.<init> (La/eu;)V
      // 0036: ldc2_w 336067996254822503
      // 0039: lload 1
      // 003a: invokedynamic C (JJ)I bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 003f: aload 0
      // 0040: new a/AQ
      // 0043: dup
      // 0044: aload 0
      // 0045: sipush 27878
      // 0048: ldc2_w 646809732314146071
      // 004b: lload 1
      // 004c: lxor
      // 004d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0052: newarray 10
      // 0054: dup
      // 0055: bipush 0
      // 0056: sipush 27651
      // 0059: ldc2_w 251432293547746784
      // 005c: lload 1
      // 005d: lxor
      // 005e: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0063: iastore
      // 0064: dup
      // 0065: bipush 1
      // 0066: sipush 7575
      // 0069: ldc2_w 3669800208529609797
      // 006c: lload 1
      // 006d: lxor
      // 006e: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0073: iastore
      // 0074: dup
      // 0075: bipush 2
      // 0076: sipush 6063
      // 0079: ldc2_w 2236647925990055540
      // 007c: lload 1
      // 007d: lxor
      // 007e: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0083: iastore
      // 0084: dup
      // 0085: bipush 3
      // 0086: sipush 32253
      // 0089: ldc2_w 2561837210349286419
      // 008c: lload 1
      // 008d: lxor
      // 008e: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0093: iastore
      // 0094: dup
      // 0095: bipush 4
      // 0096: sipush 22854
      // 0099: ldc2_w 5197993963572138115
      // 009c: lload 1
      // 009d: lxor
      // 009e: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00a3: iastore
      // 00a4: dup
      // 00a5: bipush 5
      // 00a6: sipush 27651
      // 00a9: ldc2_w 251432293547746784
      // 00ac: lload 1
      // 00ad: lxor
      // 00ae: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00b3: iastore
      // 00b4: dup
      // 00b5: sipush 9969
      // 00b8: ldc2_w 1603258913989521169
      // 00bb: lload 1
      // 00bc: lxor
      // 00bd: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c2: sipush 11492
      // 00c5: ldc2_w 5807271107304318267
      // 00c8: lload 1
      // 00c9: lxor
      // 00ca: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00cf: iastore
      // 00d0: dup
      // 00d1: sipush 30722
      // 00d4: ldc2_w 8986526621169136086
      // 00d7: lload 1
      // 00d8: lxor
      // 00d9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00de: sipush 28251
      // 00e1: ldc2_w 516150599611918234
      // 00e4: lload 1
      // 00e5: lxor
      // 00e6: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00eb: iastore
      // 00ec: ldc2_w 339384290371776760
      // 00ef: lload 1
      // 00f0: invokedynamic C (Ljava/lang/Object;JJ)La/N9; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f5: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 00f8: bipush 1
      // 00f9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 00fc: ldc2_w 338443199453157434
      // 00ff: lload 1
      // 0100: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0105: checkcast a/AQ
      // 0108: putfield a/h4.b La/AQ;
      // 010b: aload 0
      // 010c: new a/AQ
      // 010f: dup
      // 0110: aload 0
      // 0111: sipush 10126
      // 0114: ldc2_w 222298791113125465
      // 0117: lload 1
      // 0118: lxor
      // 0119: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011e: newarray 10
      // 0120: dup
      // 0121: bipush 0
      // 0122: sipush 27651
      // 0125: ldc2_w 251432293547746784
      // 0128: lload 1
      // 0129: lxor
      // 012a: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 012f: iastore
      // 0130: dup
      // 0131: bipush 1
      // 0132: sipush 7575
      // 0135: ldc2_w 3669800208529609797
      // 0138: lload 1
      // 0139: lxor
      // 013a: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013f: iastore
      // 0140: dup
      // 0141: bipush 2
      // 0142: sipush 6063
      // 0145: ldc2_w 2236647925990055540
      // 0148: lload 1
      // 0149: lxor
      // 014a: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014f: iastore
      // 0150: dup
      // 0151: bipush 3
      // 0152: sipush 32253
      // 0155: ldc2_w 2561837210349286419
      // 0158: lload 1
      // 0159: lxor
      // 015a: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015f: iastore
      // 0160: dup
      // 0161: bipush 4
      // 0162: sipush 22854
      // 0165: ldc2_w 5197993963572138115
      // 0168: lload 1
      // 0169: lxor
      // 016a: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016f: iastore
      // 0170: dup
      // 0171: bipush 5
      // 0172: sipush 1728
      // 0175: ldc2_w 8613021721122819879
      // 0178: lload 1
      // 0179: lxor
      // 017a: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017f: iastore
      // 0180: dup
      // 0181: sipush 9969
      // 0184: ldc2_w 1603258913989521169
      // 0187: lload 1
      // 0188: lxor
      // 0189: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 018e: sipush 7575
      // 0191: ldc2_w 3669800208529609797
      // 0194: lload 1
      // 0195: lxor
      // 0196: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019b: iastore
      // 019c: dup
      // 019d: sipush 30722
      // 01a0: ldc2_w 8986526621169136086
      // 01a3: lload 1
      // 01a4: lxor
      // 01a5: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01aa: sipush 28251
      // 01ad: ldc2_w 516150599611918234
      // 01b0: lload 1
      // 01b1: lxor
      // 01b2: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b7: iastore
      // 01b8: dup
      // 01b9: sipush 27878
      // 01bc: ldc2_w 646809732314146071
      // 01bf: lload 1
      // 01c0: lxor
      // 01c1: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c6: sipush 20596
      // 01c9: ldc2_w 6794390063829424528
      // 01cc: lload 1
      // 01cd: lxor
      // 01ce: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d3: iastore
      // 01d4: ldc2_w 339384290371776760
      // 01d7: lload 1
      // 01d8: invokedynamic C (Ljava/lang/Object;JJ)La/N9; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01dd: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 01e0: bipush 1
      // 01e1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 01e4: ldc2_w 338443199453157434
      // 01e7: lload 1
      // 01e8: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ed: checkcast a/AQ
      // 01f0: putfield a/h4.r La/AQ;
      // 01f3: istore 9
      // 01f5: aload 0
      // 01f6: new a/bJ
      // 01f9: dup
      // 01fa: aload 0
      // 01fb: sipush 3307
      // 01fe: ldc2_w 160157143387424041
      // 0201: lload 1
      // 0202: lxor
      // 0203: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0208: newarray 10
      // 020a: dup
      // 020b: bipush 0
      // 020c: sipush 23528
      // 020f: ldc2_w 3824260758613070339
      // 0212: lload 1
      // 0213: lxor
      // 0214: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0219: iastore
      // 021a: dup
      // 021b: bipush 1
      // 021c: sipush 27466
      // 021f: ldc2_w 6241764891096064660
      // 0222: lload 1
      // 0223: lxor
      // 0224: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0229: iastore
      // 022a: dup
      // 022b: bipush 2
      // 022c: sipush 6063
      // 022f: ldc2_w 2236647925990055540
      // 0232: lload 1
      // 0233: lxor
      // 0234: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0239: iastore
      // 023a: dup
      // 023b: bipush 3
      // 023c: sipush 12902
      // 023f: ldc2_w 9126746672395975589
      // 0242: lload 1
      // 0243: lxor
      // 0244: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0249: iastore
      // 024a: dup
      // 024b: bipush 4
      // 024c: sipush 25436
      // 024f: ldc2_w 8910207176714332805
      // 0252: lload 1
      // 0253: lxor
      // 0254: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0259: iastore
      // 025a: dup
      // 025b: bipush 5
      // 025c: sipush 22854
      // 025f: ldc2_w 5197993963572138115
      // 0262: lload 1
      // 0263: lxor
      // 0264: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0269: iastore
      // 026a: dup
      // 026b: sipush 9969
      // 026e: ldc2_w 1603258913989521169
      // 0271: lload 1
      // 0272: lxor
      // 0273: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0278: sipush 1559
      // 027b: ldc2_w 1664454548269780965
      // 027e: lload 1
      // 027f: lxor
      // 0280: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0285: iastore
      // 0286: dup
      // 0287: sipush 30722
      // 028a: ldc2_w 8986526621169136086
      // 028d: lload 1
      // 028e: lxor
      // 028f: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0294: sipush 20809
      // 0297: ldc2_w 6228115756439443601
      // 029a: lload 1
      // 029b: lxor
      // 029c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a1: iastore
      // 02a2: dup
      // 02a3: sipush 27878
      // 02a6: ldc2_w 646809732314146071
      // 02a9: lload 1
      // 02aa: lxor
      // 02ab: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b0: sipush 3686
      // 02b3: ldc2_w 1931963711678597033
      // 02b6: lload 1
      // 02b7: lxor
      // 02b8: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02bd: iastore
      // 02be: dup
      // 02bf: sipush 10126
      // 02c2: ldc2_w 222298791113125465
      // 02c5: lload 1
      // 02c6: lxor
      // 02c7: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02cc: sipush 27466
      // 02cf: ldc2_w 6241764891096064660
      // 02d2: lload 1
      // 02d3: lxor
      // 02d4: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d9: iastore
      // 02da: dup
      // 02db: sipush 12317
      // 02de: ldc2_w 2596174341319260619
      // 02e1: lload 1
      // 02e2: lxor
      // 02e3: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e8: sipush 9110
      // 02eb: ldc2_w 2920205245531417212
      // 02ee: lload 1
      // 02ef: lxor
      // 02f0: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f5: iastore
      // 02f6: ldc2_w 339384290371776760
      // 02f9: lload 1
      // 02fa: invokedynamic C (Ljava/lang/Object;JJ)La/N9; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ff: invokespecial a/bJ.<init> (La/xr;La/N9;)V
      // 0302: dconst_1
      // 0303: ldc2_w 338108032303168730
      // 0306: lload 1
      // 0307: invokedynamic ò (Ljava/lang/Object;DJJ)La/bJ; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030c: dconst_0
      // 030d: ldc2_w 339995313466756410
      // 0310: lload 1
      // 0311: invokedynamic ò (Ljava/lang/Object;DJJ)La/bJ; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0316: ldc2_w 10.0
      // 0319: ldc2_w 339675716106836878
      // 031c: lload 1
      // 031d: invokedynamic ò (Ljava/lang/Object;DJJ)La/bJ; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0322: ldc2_w 2.0
      // 0325: ldc2_w 2.0
      // 0328: ldc2_w 338638129446866102
      // 032b: lload 1
      // 032c: invokedynamic ò (Ljava/lang/Object;DDJJ)La/bJ; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0331: getstatic a/h4.c Ljava/lang/String;
      // 0334: ldc2_w 339436320996598982
      // 0337: lload 1
      // 0338: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bJ; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033d: putfield a/h4.k La/bJ;
      // 0340: aload 0
      // 0341: new a/bN
      // 0344: dup
      // 0345: aload 0
      // 0346: sipush 1673
      // 0349: ldc2_w 4805802291862523714
      // 034c: lload 1
      // 034d: lxor
      // 034e: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0353: newarray 10
      // 0355: dup
      // 0356: bipush 0
      // 0357: sipush 30746
      // 035a: ldc2_w 8619368215710118347
      // 035d: lload 1
      // 035e: lxor
      // 035f: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0364: iastore
      // 0365: dup
      // 0366: bipush 1
      // 0367: sipush 19161
      // 036a: ldc2_w 3697663173198316317
      // 036d: lload 1
      // 036e: lxor
      // 036f: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0374: iastore
      // 0375: dup
      // 0376: bipush 2
      // 0377: sipush 20809
      // 037a: ldc2_w 6228115756439443601
      // 037d: lload 1
      // 037e: lxor
      // 037f: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0384: iastore
      // 0385: dup
      // 0386: bipush 3
      // 0387: sipush 14972
      // 038a: ldc2_w 134824154024801201
      // 038d: lload 1
      // 038e: lxor
      // 038f: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0394: iastore
      // 0395: dup
      // 0396: bipush 4
      // 0397: sipush 11492
      // 039a: ldc2_w 5807271107304318267
      // 039d: lload 1
      // 039e: lxor
      // 039f: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a4: iastore
      // 03a5: dup
      // 03a6: bipush 5
      // 03a7: sipush 12902
      // 03aa: ldc2_w 9126746672395975589
      // 03ad: lload 1
      // 03ae: lxor
      // 03af: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b4: iastore
      // 03b5: dup
      // 03b6: sipush 9969
      // 03b9: ldc2_w 1603258913989521169
      // 03bc: lload 1
      // 03bd: lxor
      // 03be: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c3: sipush 6063
      // 03c6: ldc2_w 2236647925990055540
      // 03c9: lload 1
      // 03ca: lxor
      // 03cb: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d0: iastore
      // 03d1: dup
      // 03d2: sipush 30722
      // 03d5: ldc2_w 8986526621169136086
      // 03d8: lload 1
      // 03d9: lxor
      // 03da: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03df: sipush 11492
      // 03e2: ldc2_w 5807271107304318267
      // 03e5: lload 1
      // 03e6: lxor
      // 03e7: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03ec: iastore
      // 03ed: dup
      // 03ee: sipush 27878
      // 03f1: ldc2_w 646809732314146071
      // 03f4: lload 1
      // 03f5: lxor
      // 03f6: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03fb: sipush 32253
      // 03fe: ldc2_w 2561837210349286419
      // 0401: lload 1
      // 0402: lxor
      // 0403: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0408: iastore
      // 0409: dup
      // 040a: sipush 10126
      // 040d: ldc2_w 222298791113125465
      // 0410: lload 1
      // 0411: lxor
      // 0412: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0417: sipush 13782
      // 041a: ldc2_w 2589289568506543109
      // 041d: lload 1
      // 041e: lxor
      // 041f: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0424: iastore
      // 0425: dup
      // 0426: sipush 12317
      // 0429: ldc2_w 2596174341319260619
      // 042c: lload 1
      // 042d: lxor
      // 042e: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0433: sipush 22854
      // 0436: ldc2_w 5197993963572138115
      // 0439: lload 1
      // 043a: lxor
      // 043b: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0440: iastore
      // 0441: dup
      // 0442: sipush 3307
      // 0445: ldc2_w 160157143387424041
      // 0448: lload 1
      // 0449: lxor
      // 044a: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044f: sipush 1752
      // 0452: ldc2_w 9198253599851138820
      // 0455: lload 1
      // 0456: lxor
      // 0457: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045c: iastore
      // 045d: dup
      // 045e: sipush 11087
      // 0461: ldc2_w 1265277056745366145
      // 0464: lload 1
      // 0465: lxor
      // 0466: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046b: sipush 27466
      // 046e: ldc2_w 6241764891096064660
      // 0471: lload 1
      // 0472: lxor
      // 0473: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0478: iastore
      // 0479: dup
      // 047a: sipush 27066
      // 047d: ldc2_w 3318745269998690418
      // 0480: lload 1
      // 0481: lxor
      // 0482: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0487: sipush 13782
      // 048a: ldc2_w 2589289568506543109
      // 048d: lload 1
      // 048e: lxor
      // 048f: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0494: iastore
      // 0495: dup
      // 0496: sipush 143
      // 0499: ldc2_w 5705255038797498696
      // 049c: lload 1
      // 049d: lxor
      // 049e: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a3: sipush 28982
      // 04a6: ldc2_w 2860879304963569881
      // 04a9: lload 1
      // 04aa: lxor
      // 04ab: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b0: iastore
      // 04b1: dup
      // 04b2: sipush 11349
      // 04b5: ldc2_w 8695088317415613855
      // 04b8: lload 1
      // 04b9: lxor
      // 04ba: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04bf: sipush 20809
      // 04c2: ldc2_w 6228115756439443601
      // 04c5: lload 1
      // 04c6: lxor
      // 04c7: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04cc: iastore
      // 04cd: ldc2_w 339384290371776760
      // 04d0: lload 1
      // 04d1: invokedynamic C (Ljava/lang/Object;JJ)La/N9; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d6: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 04d9: dconst_1
      // 04da: ldc2_w 335809411621828915
      // 04dd: lload 1
      // 04de: invokedynamic ò (Ljava/lang/Object;DJJ)La/bN; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e3: ldc2_w 20.0
      // 04e6: ldc2_w 335718740357389108
      // 04e9: lload 1
      // 04ea: invokedynamic ò (Ljava/lang/Object;DJJ)La/bN; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04ef: ldc2_w 100.0
      // 04f2: ldc2_w 339594985026630669
      // 04f5: lload 1
      // 04f6: invokedynamic ò (Ljava/lang/Object;DJJ)La/bN; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04fb: ldc2_w 60.0
      // 04fe: ldc2_w 339146350451493314
      // 0501: lload 1
      // 0502: invokedynamic ò (Ljava/lang/Object;DJJ)La/bN; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0507: getstatic a/h4.c Ljava/lang/String;
      // 050a: ldc2_w 338586349348157723
      // 050d: lload 1
      // 050e: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0513: putfield a/h4.S La/bN;
      // 0516: aload 0
      // 0517: new a/bE
      // 051a: dup
      // 051b: aload 0
      // 051c: sipush 27066
      // 051f: ldc2_w 3318745269998690418
      // 0522: lload 1
      // 0523: lxor
      // 0524: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0529: newarray 10
      // 052b: dup
      // 052c: bipush 0
      // 052d: sipush 1559
      // 0530: ldc2_w 1664454548269780965
      // 0533: lload 1
      // 0534: lxor
      // 0535: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053a: iastore
      // 053b: dup
      // 053c: bipush 1
      // 053d: sipush 20809
      // 0540: ldc2_w 6228115756439443601
      // 0543: lload 1
      // 0544: lxor
      // 0545: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054a: iastore
      // 054b: dup
      // 054c: bipush 2
      // 054d: sipush 3686
      // 0550: ldc2_w 1931963711678597033
      // 0553: lload 1
      // 0554: lxor
      // 0555: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055a: iastore
      // 055b: dup
      // 055c: bipush 3
      // 055d: sipush 27466
      // 0560: ldc2_w 6241764891096064660
      // 0563: lload 1
      // 0564: lxor
      // 0565: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056a: iastore
      // 056b: dup
      // 056c: bipush 4
      // 056d: sipush 9110
      // 0570: ldc2_w 2920205245531417212
      // 0573: lload 1
      // 0574: lxor
      // 0575: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057a: iastore
      // 057b: dup
      // 057c: bipush 5
      // 057d: sipush 20809
      // 0580: ldc2_w 6228115756439443601
      // 0583: lload 1
      // 0584: lxor
      // 0585: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058a: iastore
      // 058b: dup
      // 058c: sipush 9969
      // 058f: ldc2_w 1603258913989521169
      // 0592: lload 1
      // 0593: lxor
      // 0594: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0599: sipush 14972
      // 059c: ldc2_w 134824154024801201
      // 059f: lload 1
      // 05a0: lxor
      // 05a1: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a6: iastore
      // 05a7: dup
      // 05a8: sipush 30722
      // 05ab: ldc2_w 8986526621169136086
      // 05ae: lload 1
      // 05af: lxor
      // 05b0: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b5: sipush 22854
      // 05b8: ldc2_w 5197993963572138115
      // 05bb: lload 1
      // 05bc: lxor
      // 05bd: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c2: iastore
      // 05c3: dup
      // 05c4: sipush 27878
      // 05c7: ldc2_w 646809732314146071
      // 05ca: lload 1
      // 05cb: lxor
      // 05cc: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d1: sipush 23528
      // 05d4: ldc2_w 3824260758613070339
      // 05d7: lload 1
      // 05d8: lxor
      // 05d9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05de: iastore
      // 05df: dup
      // 05e0: sipush 10126
      // 05e3: ldc2_w 222298791113125465
      // 05e6: lload 1
      // 05e7: lxor
      // 05e8: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05ed: sipush 27466
      // 05f0: ldc2_w 6241764891096064660
      // 05f3: lload 1
      // 05f4: lxor
      // 05f5: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05fa: iastore
      // 05fb: dup
      // 05fc: sipush 12317
      // 05ff: ldc2_w 2596174341319260619
      // 0602: lload 1
      // 0603: lxor
      // 0604: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0609: sipush 6063
      // 060c: ldc2_w 2236647925990055540
      // 060f: lload 1
      // 0610: lxor
      // 0611: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0616: iastore
      // 0617: dup
      // 0618: sipush 3307
      // 061b: ldc2_w 160157143387424041
      // 061e: lload 1
      // 061f: lxor
      // 0620: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0625: sipush 12902
      // 0628: ldc2_w 9126746672395975589
      // 062b: lload 1
      // 062c: lxor
      // 062d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0632: iastore
      // 0633: dup
      // 0634: sipush 11087
      // 0637: ldc2_w 1265277056745366145
      // 063a: lload 1
      // 063b: lxor
      // 063c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0641: sipush 25436
      // 0644: ldc2_w 8910207176714332805
      // 0647: lload 1
      // 0648: lxor
      // 0649: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064e: iastore
      // 064f: ldc2_w 339384290371776760
      // 0652: lload 1
      // 0653: invokedynamic C (Ljava/lang/Object;JJ)La/N9; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0658: invokespecial a/bE.<init> (La/xr;La/N9;)V
      // 065b: putfield a/h4.X La/bE;
      // 065e: aload 0
      // 065f: new a/bE
      // 0662: dup
      // 0663: aload 0
      // 0664: sipush 3307
      // 0667: ldc2_w 160157143387424041
      // 066a: lload 1
      // 066b: lxor
      // 066c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0671: newarray 10
      // 0673: dup
      // 0674: bipush 0
      // 0675: sipush 13202
      // 0678: ldc2_w 7532642225604459131
      // 067b: lload 1
      // 067c: lxor
      // 067d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0682: iastore
      // 0683: dup
      // 0684: bipush 1
      // 0685: sipush 7575
      // 0688: ldc2_w 3669800208529609797
      // 068b: lload 1
      // 068c: lxor
      // 068d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0692: iastore
      // 0693: dup
      // 0694: bipush 2
      // 0695: sipush 11492
      // 0698: ldc2_w 5807271107304318267
      // 069b: lload 1
      // 069c: lxor
      // 069d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a2: iastore
      // 06a3: dup
      // 06a4: bipush 3
      // 06a5: sipush 12902
      // 06a8: ldc2_w 9126746672395975589
      // 06ab: lload 1
      // 06ac: lxor
      // 06ad: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b2: iastore
      // 06b3: dup
      // 06b4: bipush 4
      // 06b5: sipush 18547
      // 06b8: ldc2_w 2434136575234441617
      // 06bb: lload 1
      // 06bc: lxor
      // 06bd: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c2: iastore
      // 06c3: dup
      // 06c4: bipush 5
      // 06c5: sipush 22854
      // 06c8: ldc2_w 5197993963572138115
      // 06cb: lload 1
      // 06cc: lxor
      // 06cd: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d2: iastore
      // 06d3: dup
      // 06d4: sipush 9969
      // 06d7: ldc2_w 1603258913989521169
      // 06da: lload 1
      // 06db: lxor
      // 06dc: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e1: sipush 23528
      // 06e4: ldc2_w 3824260758613070339
      // 06e7: lload 1
      // 06e8: lxor
      // 06e9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06ee: iastore
      // 06ef: dup
      // 06f0: sipush 30722
      // 06f3: ldc2_w 8986526621169136086
      // 06f6: lload 1
      // 06f7: lxor
      // 06f8: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06fd: sipush 27466
      // 0700: ldc2_w 6241764891096064660
      // 0703: lload 1
      // 0704: lxor
      // 0705: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070a: iastore
      // 070b: dup
      // 070c: sipush 27878
      // 070f: ldc2_w 646809732314146071
      // 0712: lload 1
      // 0713: lxor
      // 0714: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0719: sipush 6063
      // 071c: ldc2_w 2236647925990055540
      // 071f: lload 1
      // 0720: lxor
      // 0721: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0726: iastore
      // 0727: dup
      // 0728: sipush 10126
      // 072b: ldc2_w 222298791113125465
      // 072e: lload 1
      // 072f: lxor
      // 0730: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0735: sipush 12902
      // 0738: ldc2_w 9126746672395975589
      // 073b: lload 1
      // 073c: lxor
      // 073d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0742: iastore
      // 0743: dup
      // 0744: sipush 12317
      // 0747: ldc2_w 2596174341319260619
      // 074a: lload 1
      // 074b: lxor
      // 074c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0751: sipush 25436
      // 0754: ldc2_w 8910207176714332805
      // 0757: lload 1
      // 0758: lxor
      // 0759: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075e: iastore
      // 075f: ldc2_w 339384290371776760
      // 0762: lload 1
      // 0763: invokedynamic C (Ljava/lang/Object;JJ)La/N9; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0768: invokespecial a/bE.<init> (La/xr;La/N9;)V
      // 076b: putfield a/h4.I La/bE;
      // 076e: aload 0
      // 076f: new a/bE
      // 0772: dup
      // 0773: aload 0
      // 0774: sipush 28818
      // 0777: ldc2_w 6952424175859120511
      // 077a: lload 1
      // 077b: lxor
      // 077c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0781: newarray 10
      // 0783: dup
      // 0784: bipush 0
      // 0785: sipush 14189
      // 0788: ldc2_w 1392655580615671485
      // 078b: lload 1
      // 078c: lxor
      // 078d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0792: iastore
      // 0793: dup
      // 0794: bipush 1
      // 0795: sipush 11492
      // 0798: ldc2_w 5807271107304318267
      // 079b: lload 1
      // 079c: lxor
      // 079d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a2: iastore
      // 07a3: dup
      // 07a4: bipush 2
      // 07a5: sipush 28251
      // 07a8: ldc2_w 516150599611918234
      // 07ab: lload 1
      // 07ac: lxor
      // 07ad: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b2: iastore
      // 07b3: dup
      // 07b4: bipush 3
      // 07b5: sipush 7575
      // 07b8: ldc2_w 3669800208529609797
      // 07bb: lload 1
      // 07bc: lxor
      // 07bd: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c2: iastore
      // 07c3: dup
      // 07c4: bipush 4
      // 07c5: sipush 3686
      // 07c8: ldc2_w 1931963711678597033
      // 07cb: lload 1
      // 07cc: lxor
      // 07cd: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d2: iastore
      // 07d3: dup
      // 07d4: bipush 5
      // 07d5: sipush 6063
      // 07d8: ldc2_w 2236647925990055540
      // 07db: lload 1
      // 07dc: lxor
      // 07dd: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e2: iastore
      // 07e3: dup
      // 07e4: sipush 9969
      // 07e7: ldc2_w 1603258913989521169
      // 07ea: lload 1
      // 07eb: lxor
      // 07ec: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f1: sipush 27466
      // 07f4: ldc2_w 6241764891096064660
      // 07f7: lload 1
      // 07f8: lxor
      // 07f9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07fe: iastore
      // 07ff: dup
      // 0800: sipush 30722
      // 0803: ldc2_w 8986526621169136086
      // 0806: lload 1
      // 0807: lxor
      // 0808: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080d: sipush 13782
      // 0810: ldc2_w 2589289568506543109
      // 0813: lload 1
      // 0814: lxor
      // 0815: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081a: iastore
      // 081b: dup
      // 081c: sipush 27878
      // 081f: ldc2_w 646809732314146071
      // 0822: lload 1
      // 0823: lxor
      // 0824: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0829: sipush 20809
      // 082c: ldc2_w 6228115756439443601
      // 082f: lload 1
      // 0830: lxor
      // 0831: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0836: iastore
      // 0837: dup
      // 0838: sipush 10126
      // 083b: ldc2_w 222298791113125465
      // 083e: lload 1
      // 083f: lxor
      // 0840: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0845: sipush 32253
      // 0848: ldc2_w 2561837210349286419
      // 084b: lload 1
      // 084c: lxor
      // 084d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0852: iastore
      // 0853: dup
      // 0854: sipush 12317
      // 0857: ldc2_w 2596174341319260619
      // 085a: lload 1
      // 085b: lxor
      // 085c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0861: sipush 7575
      // 0864: ldc2_w 3669800208529609797
      // 0867: lload 1
      // 0868: lxor
      // 0869: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086e: iastore
      // 086f: dup
      // 0870: sipush 3307
      // 0873: ldc2_w 160157143387424041
      // 0876: lload 1
      // 0877: lxor
      // 0878: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087d: sipush 22839
      // 0880: ldc2_w 936376602428084433
      // 0883: lload 1
      // 0884: lxor
      // 0885: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088a: iastore
      // 088b: dup
      // 088c: sipush 11087
      // 088f: ldc2_w 1265277056745366145
      // 0892: lload 1
      // 0893: lxor
      // 0894: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0899: sipush 22854
      // 089c: ldc2_w 5197993963572138115
      // 089f: lload 1
      // 08a0: lxor
      // 08a1: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a6: iastore
      // 08a7: dup
      // 08a8: sipush 27066
      // 08ab: ldc2_w 3318745269998690418
      // 08ae: lload 1
      // 08af: lxor
      // 08b0: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b5: sipush 23528
      // 08b8: ldc2_w 3824260758613070339
      // 08bb: lload 1
      // 08bc: lxor
      // 08bd: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c2: iastore
      // 08c3: dup
      // 08c4: sipush 143
      // 08c7: ldc2_w 5705255038797498696
      // 08ca: lload 1
      // 08cb: lxor
      // 08cc: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d1: sipush 27466
      // 08d4: ldc2_w 6241764891096064660
      // 08d7: lload 1
      // 08d8: lxor
      // 08d9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08de: iastore
      // 08df: dup
      // 08e0: sipush 11349
      // 08e3: ldc2_w 8695088317415613855
      // 08e6: lload 1
      // 08e7: lxor
      // 08e8: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ed: sipush 6063
      // 08f0: ldc2_w 2236647925990055540
      // 08f3: lload 1
      // 08f4: lxor
      // 08f5: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08fa: iastore
      // 08fb: dup
      // 08fc: sipush 1673
      // 08ff: ldc2_w 4805802291862523714
      // 0902: lload 1
      // 0903: lxor
      // 0904: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0909: sipush 12902
      // 090c: ldc2_w 9126746672395975589
      // 090f: lload 1
      // 0910: lxor
      // 0911: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0916: iastore
      // 0917: dup
      // 0918: sipush 23533
      // 091b: ldc2_w 4342923789743952420
      // 091e: lload 1
      // 091f: lxor
      // 0920: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0925: sipush 25436
      // 0928: ldc2_w 8910207176714332805
      // 092b: lload 1
      // 092c: lxor
      // 092d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0932: iastore
      // 0933: ldc2_w 339384290371776760
      // 0936: lload 1
      // 0937: invokedynamic C (Ljava/lang/Object;JJ)La/N9; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093c: invokespecial a/bE.<init> (La/xr;La/N9;)V
      // 093f: putfield a/h4.s La/bE;
      // 0942: aload 0
      // 0943: new a/bN
      // 0946: dup
      // 0947: aload 0
      // 0948: sipush 28818
      // 094b: ldc2_w 6952424175859120511
      // 094e: lload 1
      // 094f: lxor
      // 0950: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0955: newarray 10
      // 0957: dup
      // 0958: bipush 0
      // 0959: sipush 16937
      // 095c: ldc2_w 1456043438896745413
      // 095f: lload 1
      // 0960: lxor
      // 0961: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0966: iastore
      // 0967: dup
      // 0968: bipush 1
      // 0969: sipush 20596
      // 096c: ldc2_w 6794390063829424528
      // 096f: lload 1
      // 0970: lxor
      // 0971: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0976: iastore
      // 0977: dup
      // 0978: bipush 2
      // 0979: sipush 17519
      // 097c: ldc2_w 8634968512320146863
      // 097f: lload 1
      // 0980: lxor
      // 0981: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0986: iastore
      // 0987: dup
      // 0988: bipush 3
      // 0989: sipush 27466
      // 098c: ldc2_w 6241764891096064660
      // 098f: lload 1
      // 0990: lxor
      // 0991: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0996: iastore
      // 0997: dup
      // 0998: bipush 4
      // 0999: sipush 19161
      // 099c: ldc2_w 3697663173198316317
      // 099f: lload 1
      // 09a0: lxor
      // 09a1: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a6: iastore
      // 09a7: dup
      // 09a8: bipush 5
      // 09a9: sipush 14972
      // 09ac: ldc2_w 134824154024801201
      // 09af: lload 1
      // 09b0: lxor
      // 09b1: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b6: iastore
      // 09b7: dup
      // 09b8: sipush 9969
      // 09bb: ldc2_w 1603258913989521169
      // 09be: lload 1
      // 09bf: lxor
      // 09c0: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c5: sipush 22854
      // 09c8: ldc2_w 5197993963572138115
      // 09cb: lload 1
      // 09cc: lxor
      // 09cd: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d2: iastore
      // 09d3: dup
      // 09d4: sipush 30722
      // 09d7: ldc2_w 8986526621169136086
      // 09da: lload 1
      // 09db: lxor
      // 09dc: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e1: sipush 23528
      // 09e4: ldc2_w 3824260758613070339
      // 09e7: lload 1
      // 09e8: lxor
      // 09e9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09ee: iastore
      // 09ef: dup
      // 09f0: sipush 27878
      // 09f3: ldc2_w 646809732314146071
      // 09f6: lload 1
      // 09f7: lxor
      // 09f8: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09fd: sipush 27466
      // 0a00: ldc2_w 6241764891096064660
      // 0a03: lload 1
      // 0a04: lxor
      // 0a05: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0a: iastore
      // 0a0b: dup
      // 0a0c: sipush 10126
      // 0a0f: ldc2_w 222298791113125465
      // 0a12: lload 1
      // 0a13: lxor
      // 0a14: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a19: sipush 6063
      // 0a1c: ldc2_w 2236647925990055540
      // 0a1f: lload 1
      // 0a20: lxor
      // 0a21: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a26: iastore
      // 0a27: dup
      // 0a28: sipush 12317
      // 0a2b: ldc2_w 2596174341319260619
      // 0a2e: lload 1
      // 0a2f: lxor
      // 0a30: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a35: sipush 12902
      // 0a38: ldc2_w 9126746672395975589
      // 0a3b: lload 1
      // 0a3c: lxor
      // 0a3d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a42: iastore
      // 0a43: dup
      // 0a44: sipush 3307
      // 0a47: ldc2_w 160157143387424041
      // 0a4a: lload 1
      // 0a4b: lxor
      // 0a4c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a51: sipush 25436
      // 0a54: ldc2_w 8910207176714332805
      // 0a57: lload 1
      // 0a58: lxor
      // 0a59: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5e: iastore
      // 0a5f: dup
      // 0a60: sipush 11087
      // 0a63: ldc2_w 1265277056745366145
      // 0a66: lload 1
      // 0a67: lxor
      // 0a68: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6d: sipush 22854
      // 0a70: ldc2_w 5197993963572138115
      // 0a73: lload 1
      // 0a74: lxor
      // 0a75: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7a: iastore
      // 0a7b: dup
      // 0a7c: sipush 27066
      // 0a7f: ldc2_w 3318745269998690418
      // 0a82: lload 1
      // 0a83: lxor
      // 0a84: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a89: sipush 1559
      // 0a8c: ldc2_w 1664454548269780965
      // 0a8f: lload 1
      // 0a90: lxor
      // 0a91: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a96: iastore
      // 0a97: dup
      // 0a98: sipush 143
      // 0a9b: ldc2_w 5705255038797498696
      // 0a9e: lload 1
      // 0a9f: lxor
      // 0aa0: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa5: sipush 20809
      // 0aa8: ldc2_w 6228115756439443601
      // 0aab: lload 1
      // 0aac: lxor
      // 0aad: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab2: iastore
      // 0ab3: dup
      // 0ab4: sipush 11349
      // 0ab7: ldc2_w 8695088317415613855
      // 0aba: lload 1
      // 0abb: lxor
      // 0abc: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac1: sipush 3686
      // 0ac4: ldc2_w 1931963711678597033
      // 0ac7: lload 1
      // 0ac8: lxor
      // 0ac9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ace: iastore
      // 0acf: dup
      // 0ad0: sipush 1673
      // 0ad3: ldc2_w 4805802291862523714
      // 0ad6: lload 1
      // 0ad7: lxor
      // 0ad8: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0add: sipush 27466
      // 0ae0: ldc2_w 6241764891096064660
      // 0ae3: lload 1
      // 0ae4: lxor
      // 0ae5: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aea: iastore
      // 0aeb: dup
      // 0aec: sipush 23533
      // 0aef: ldc2_w 4342923789743952420
      // 0af2: lload 1
      // 0af3: lxor
      // 0af4: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af9: sipush 9110
      // 0afc: ldc2_w 2920205245531417212
      // 0aff: lload 1
      // 0b00: lxor
      // 0b01: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b06: iastore
      // 0b07: ldc2_w 339384290371776760
      // 0b0a: lload 1
      // 0b0b: invokedynamic C (Ljava/lang/Object;JJ)La/N9; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b10: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 0b13: dconst_1
      // 0b14: ldc2_w 335809411621828915
      // 0b17: lload 1
      // 0b18: invokedynamic ò (Ljava/lang/Object;DJJ)La/bN; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1d: dconst_0
      // 0b1e: ldc2_w 335718740357389108
      // 0b21: lload 1
      // 0b22: invokedynamic ò (Ljava/lang/Object;DJJ)La/bN; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b27: ldc2_w 6.0
      // 0b2a: ldc2_w 339594985026630669
      // 0b2d: lload 1
      // 0b2e: invokedynamic ò (Ljava/lang/Object;DJJ)La/bN; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b33: ldc2_w 2.0
      // 0b36: ldc2_w 339146350451493314
      // 0b39: lload 1
      // 0b3a: invokedynamic ò (Ljava/lang/Object;DJJ)La/bN; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3f: getstatic a/h4.c Ljava/lang/String;
      // 0b42: ldc2_w 338586349348157723
      // 0b45: lload 1
      // 0b46: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4b: putfield a/h4.n La/bN;
      // 0b4e: aload 0
      // 0b4f: new a/bE
      // 0b52: dup
      // 0b53: aload 0
      // 0b54: sipush 11087
      // 0b57: ldc2_w 1265277056745366145
      // 0b5a: lload 1
      // 0b5b: lxor
      // 0b5c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b61: newarray 10
      // 0b63: dup
      // 0b64: bipush 0
      // 0b65: sipush 16937
      // 0b68: ldc2_w 1456043438896745413
      // 0b6b: lload 1
      // 0b6c: lxor
      // 0b6d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b72: iastore
      // 0b73: dup
      // 0b74: bipush 1
      // 0b75: sipush 20596
      // 0b78: ldc2_w 6794390063829424528
      // 0b7b: lload 1
      // 0b7c: lxor
      // 0b7d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b82: iastore
      // 0b83: dup
      // 0b84: bipush 2
      // 0b85: sipush 17519
      // 0b88: ldc2_w 8634968512320146863
      // 0b8b: lload 1
      // 0b8c: lxor
      // 0b8d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b92: iastore
      // 0b93: dup
      // 0b94: bipush 3
      // 0b95: sipush 27466
      // 0b98: ldc2_w 6241764891096064660
      // 0b9b: lload 1
      // 0b9c: lxor
      // 0b9d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba2: iastore
      // 0ba3: dup
      // 0ba4: bipush 4
      // 0ba5: sipush 19161
      // 0ba8: ldc2_w 3697663173198316317
      // 0bab: lload 1
      // 0bac: lxor
      // 0bad: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb2: iastore
      // 0bb3: dup
      // 0bb4: bipush 5
      // 0bb5: sipush 14972
      // 0bb8: ldc2_w 134824154024801201
      // 0bbb: lload 1
      // 0bbc: lxor
      // 0bbd: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc2: iastore
      // 0bc3: dup
      // 0bc4: sipush 9969
      // 0bc7: ldc2_w 1603258913989521169
      // 0bca: lload 1
      // 0bcb: lxor
      // 0bcc: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd1: sipush 22854
      // 0bd4: ldc2_w 5197993963572138115
      // 0bd7: lload 1
      // 0bd8: lxor
      // 0bd9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bde: iastore
      // 0bdf: dup
      // 0be0: sipush 30722
      // 0be3: ldc2_w 8986526621169136086
      // 0be6: lload 1
      // 0be7: lxor
      // 0be8: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bed: sipush 23528
      // 0bf0: ldc2_w 3824260758613070339
      // 0bf3: lload 1
      // 0bf4: lxor
      // 0bf5: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bfa: iastore
      // 0bfb: dup
      // 0bfc: sipush 27878
      // 0bff: ldc2_w 646809732314146071
      // 0c02: lload 1
      // 0c03: lxor
      // 0c04: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c09: sipush 27466
      // 0c0c: ldc2_w 6241764891096064660
      // 0c0f: lload 1
      // 0c10: lxor
      // 0c11: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c16: iastore
      // 0c17: dup
      // 0c18: sipush 10126
      // 0c1b: ldc2_w 222298791113125465
      // 0c1e: lload 1
      // 0c1f: lxor
      // 0c20: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c25: sipush 6063
      // 0c28: ldc2_w 2236647925990055540
      // 0c2b: lload 1
      // 0c2c: lxor
      // 0c2d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c32: iastore
      // 0c33: dup
      // 0c34: sipush 12317
      // 0c37: ldc2_w 2596174341319260619
      // 0c3a: lload 1
      // 0c3b: lxor
      // 0c3c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c41: sipush 12902
      // 0c44: ldc2_w 9126746672395975589
      // 0c47: lload 1
      // 0c48: lxor
      // 0c49: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4e: iastore
      // 0c4f: dup
      // 0c50: sipush 3307
      // 0c53: ldc2_w 160157143387424041
      // 0c56: lload 1
      // 0c57: lxor
      // 0c58: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5d: sipush 25436
      // 0c60: ldc2_w 8910207176714332805
      // 0c63: lload 1
      // 0c64: lxor
      // 0c65: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6a: iastore
      // 0c6b: ldc2_w 339384290371776760
      // 0c6e: lload 1
      // 0c6f: invokedynamic C (Ljava/lang/Object;JJ)La/N9; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c74: invokespecial a/bE.<init> (La/xr;La/N9;)V
      // 0c77: putfield a/h4.U La/bE;
      // 0c7a: aload 0
      // 0c7b: new a/bE
      // 0c7e: dup
      // 0c7f: aload 0
      // 0c80: sipush 22110
      // 0c83: ldc2_w 7541305636711571374
      // 0c86: lload 1
      // 0c87: lxor
      // 0c88: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8d: newarray 10
      // 0c8f: dup
      // 0c90: bipush 0
      // 0c91: sipush 14189
      // 0c94: ldc2_w 1392655580615671485
      // 0c97: lload 1
      // 0c98: lxor
      // 0c99: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9e: iastore
      // 0c9f: dup
      // 0ca0: bipush 1
      // 0ca1: sipush 11492
      // 0ca4: ldc2_w 5807271107304318267
      // 0ca7: lload 1
      // 0ca8: lxor
      // 0ca9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cae: iastore
      // 0caf: dup
      // 0cb0: bipush 2
      // 0cb1: sipush 28251
      // 0cb4: ldc2_w 516150599611918234
      // 0cb7: lload 1
      // 0cb8: lxor
      // 0cb9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cbe: iastore
      // 0cbf: dup
      // 0cc0: bipush 3
      // 0cc1: sipush 7575
      // 0cc4: ldc2_w 3669800208529609797
      // 0cc7: lload 1
      // 0cc8: lxor
      // 0cc9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cce: iastore
      // 0ccf: dup
      // 0cd0: bipush 4
      // 0cd1: sipush 3686
      // 0cd4: ldc2_w 1931963711678597033
      // 0cd7: lload 1
      // 0cd8: lxor
      // 0cd9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cde: iastore
      // 0cdf: dup
      // 0ce0: bipush 5
      // 0ce1: sipush 6063
      // 0ce4: ldc2_w 2236647925990055540
      // 0ce7: lload 1
      // 0ce8: lxor
      // 0ce9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cee: iastore
      // 0cef: dup
      // 0cf0: sipush 9969
      // 0cf3: ldc2_w 1603258913989521169
      // 0cf6: lload 1
      // 0cf7: lxor
      // 0cf8: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cfd: sipush 27466
      // 0d00: ldc2_w 6241764891096064660
      // 0d03: lload 1
      // 0d04: lxor
      // 0d05: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0a: iastore
      // 0d0b: dup
      // 0d0c: sipush 30722
      // 0d0f: ldc2_w 8986526621169136086
      // 0d12: lload 1
      // 0d13: lxor
      // 0d14: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d19: sipush 13782
      // 0d1c: ldc2_w 2589289568506543109
      // 0d1f: lload 1
      // 0d20: lxor
      // 0d21: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d26: iastore
      // 0d27: dup
      // 0d28: sipush 27878
      // 0d2b: ldc2_w 646809732314146071
      // 0d2e: lload 1
      // 0d2f: lxor
      // 0d30: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d35: sipush 20809
      // 0d38: ldc2_w 6228115756439443601
      // 0d3b: lload 1
      // 0d3c: lxor
      // 0d3d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d42: iastore
      // 0d43: dup
      // 0d44: sipush 10126
      // 0d47: ldc2_w 222298791113125465
      // 0d4a: lload 1
      // 0d4b: lxor
      // 0d4c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d51: sipush 32253
      // 0d54: ldc2_w 2561837210349286419
      // 0d57: lload 1
      // 0d58: lxor
      // 0d59: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5e: iastore
      // 0d5f: dup
      // 0d60: sipush 12317
      // 0d63: ldc2_w 2596174341319260619
      // 0d66: lload 1
      // 0d67: lxor
      // 0d68: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6d: sipush 7575
      // 0d70: ldc2_w 3669800208529609797
      // 0d73: lload 1
      // 0d74: lxor
      // 0d75: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7a: iastore
      // 0d7b: dup
      // 0d7c: sipush 3307
      // 0d7f: ldc2_w 160157143387424041
      // 0d82: lload 1
      // 0d83: lxor
      // 0d84: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d89: sipush 22839
      // 0d8c: ldc2_w 936376602428084433
      // 0d8f: lload 1
      // 0d90: lxor
      // 0d91: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d96: iastore
      // 0d97: dup
      // 0d98: sipush 11087
      // 0d9b: ldc2_w 1265277056745366145
      // 0d9e: lload 1
      // 0d9f: lxor
      // 0da0: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da5: sipush 22854
      // 0da8: ldc2_w 5197993963572138115
      // 0dab: lload 1
      // 0dac: lxor
      // 0dad: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db2: iastore
      // 0db3: dup
      // 0db4: sipush 27066
      // 0db7: ldc2_w 3318745269998690418
      // 0dba: lload 1
      // 0dbb: lxor
      // 0dbc: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc1: sipush 16937
      // 0dc4: ldc2_w 1456043438896745413
      // 0dc7: lload 1
      // 0dc8: lxor
      // 0dc9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dce: iastore
      // 0dcf: dup
      // 0dd0: sipush 143
      // 0dd3: ldc2_w 5705255038797498696
      // 0dd6: lload 1
      // 0dd7: lxor
      // 0dd8: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ddd: sipush 20596
      // 0de0: ldc2_w 6794390063829424528
      // 0de3: lload 1
      // 0de4: lxor
      // 0de5: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dea: iastore
      // 0deb: dup
      // 0dec: sipush 11349
      // 0def: ldc2_w 8695088317415613855
      // 0df2: lload 1
      // 0df3: lxor
      // 0df4: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df9: sipush 17519
      // 0dfc: ldc2_w 8634968512320146863
      // 0dff: lload 1
      // 0e00: lxor
      // 0e01: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e06: iastore
      // 0e07: dup
      // 0e08: sipush 1673
      // 0e0b: ldc2_w 4805802291862523714
      // 0e0e: lload 1
      // 0e0f: lxor
      // 0e10: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e15: sipush 27466
      // 0e18: ldc2_w 6241764891096064660
      // 0e1b: lload 1
      // 0e1c: lxor
      // 0e1d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e22: iastore
      // 0e23: dup
      // 0e24: sipush 23533
      // 0e27: ldc2_w 4342923789743952420
      // 0e2a: lload 1
      // 0e2b: lxor
      // 0e2c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e31: sipush 19161
      // 0e34: ldc2_w 3697663173198316317
      // 0e37: lload 1
      // 0e38: lxor
      // 0e39: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3e: iastore
      // 0e3f: dup
      // 0e40: sipush 28818
      // 0e43: ldc2_w 6952424175859120511
      // 0e46: lload 1
      // 0e47: lxor
      // 0e48: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4d: sipush 14972
      // 0e50: ldc2_w 134824154024801201
      // 0e53: lload 1
      // 0e54: lxor
      // 0e55: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5a: iastore
      // 0e5b: dup
      // 0e5c: sipush 21792
      // 0e5f: ldc2_w 1335460101707865324
      // 0e62: lload 1
      // 0e63: lxor
      // 0e64: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e69: sipush 22854
      // 0e6c: ldc2_w 5197993963572138115
      // 0e6f: lload 1
      // 0e70: lxor
      // 0e71: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e76: iastore
      // 0e77: dup
      // 0e78: sipush 20821
      // 0e7b: ldc2_w 6369315276118104240
      // 0e7e: lload 1
      // 0e7f: lxor
      // 0e80: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e85: sipush 23528
      // 0e88: ldc2_w 3824260758613070339
      // 0e8b: lload 1
      // 0e8c: lxor
      // 0e8d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e92: iastore
      // 0e93: dup
      // 0e94: sipush 16253
      // 0e97: ldc2_w 8940976091531245216
      // 0e9a: lload 1
      // 0e9b: lxor
      // 0e9c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea1: sipush 27466
      // 0ea4: ldc2_w 6241764891096064660
      // 0ea7: lload 1
      // 0ea8: lxor
      // 0ea9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eae: iastore
      // 0eaf: dup
      // 0eb0: sipush 23156
      // 0eb3: ldc2_w 4311733305973478279
      // 0eb6: lload 1
      // 0eb7: lxor
      // 0eb8: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ebd: sipush 6063
      // 0ec0: ldc2_w 2236647925990055540
      // 0ec3: lload 1
      // 0ec4: lxor
      // 0ec5: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eca: iastore
      // 0ecb: dup
      // 0ecc: sipush 2353
      // 0ecf: ldc2_w 6946487752990966007
      // 0ed2: lload 1
      // 0ed3: lxor
      // 0ed4: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed9: sipush 12902
      // 0edc: ldc2_w 9126746672395975589
      // 0edf: lload 1
      // 0ee0: lxor
      // 0ee1: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee6: iastore
      // 0ee7: dup
      // 0ee8: sipush 13636
      // 0eeb: ldc2_w 1047138144619035793
      // 0eee: lload 1
      // 0eef: lxor
      // 0ef0: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef5: sipush 25436
      // 0ef8: ldc2_w 8910207176714332805
      // 0efb: lload 1
      // 0efc: lxor
      // 0efd: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f02: iastore
      // 0f03: ldc2_w 339384290371776760
      // 0f06: lload 1
      // 0f07: invokedynamic C (Ljava/lang/Object;JJ)La/N9; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0c: invokespecial a/bE.<init> (La/xr;La/N9;)V
      // 0f0f: putfield a/h4.G La/bE;
      // 0f12: aload 0
      // 0f13: new a/AQ
      // 0f16: dup
      // 0f17: aload 0
      // 0f18: sipush 11349
      // 0f1b: ldc2_w 8695088317415613855
      // 0f1e: lload 1
      // 0f1f: lxor
      // 0f20: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f25: newarray 10
      // 0f27: dup
      // 0f28: bipush 0
      // 0f29: sipush 1752
      // 0f2c: ldc2_w 9198253599851138820
      // 0f2f: lload 1
      // 0f30: lxor
      // 0f31: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f36: iastore
      // 0f37: dup
      // 0f38: bipush 1
      // 0f39: sipush 20809
      // 0f3c: ldc2_w 6228115756439443601
      // 0f3f: lload 1
      // 0f40: lxor
      // 0f41: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f46: iastore
      // 0f47: dup
      // 0f48: bipush 2
      // 0f49: sipush 22839
      // 0f4c: ldc2_w 936376602428084433
      // 0f4f: lload 1
      // 0f50: lxor
      // 0f51: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f56: iastore
      // 0f57: dup
      // 0f58: bipush 3
      // 0f59: sipush 6063
      // 0f5c: ldc2_w 2236647925990055540
      // 0f5f: lload 1
      // 0f60: lxor
      // 0f61: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f66: iastore
      // 0f67: dup
      // 0f68: bipush 4
      // 0f69: sipush 32253
      // 0f6c: ldc2_w 2561837210349286419
      // 0f6f: lload 1
      // 0f70: lxor
      // 0f71: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f76: iastore
      // 0f77: dup
      // 0f78: bipush 5
      // 0f79: sipush 19161
      // 0f7c: ldc2_w 3697663173198316317
      // 0f7f: lload 1
      // 0f80: lxor
      // 0f81: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f86: iastore
      // 0f87: dup
      // 0f88: sipush 9969
      // 0f8b: ldc2_w 1603258913989521169
      // 0f8e: lload 1
      // 0f8f: lxor
      // 0f90: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f95: sipush 20809
      // 0f98: ldc2_w 6228115756439443601
      // 0f9b: lload 1
      // 0f9c: lxor
      // 0f9d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa2: iastore
      // 0fa3: dup
      // 0fa4: sipush 30722
      // 0fa7: ldc2_w 8986526621169136086
      // 0faa: lload 1
      // 0fab: lxor
      // 0fac: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb1: sipush 22854
      // 0fb4: ldc2_w 5197993963572138115
      // 0fb7: lload 1
      // 0fb8: lxor
      // 0fb9: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fbe: iastore
      // 0fbf: dup
      // 0fc0: sipush 27878
      // 0fc3: ldc2_w 646809732314146071
      // 0fc6: lload 1
      // 0fc7: lxor
      // 0fc8: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fcd: sipush 31351
      // 0fd0: ldc2_w 3616086871959745453
      // 0fd3: lload 1
      // 0fd4: lxor
      // 0fd5: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fda: iastore
      // 0fdb: dup
      // 0fdc: sipush 10126
      // 0fdf: ldc2_w 222298791113125465
      // 0fe2: lload 1
      // 0fe3: lxor
      // 0fe4: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe9: sipush 23175
      // 0fec: ldc2_w 1320986049613009775
      // 0fef: lload 1
      // 0ff0: lxor
      // 0ff1: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff6: iastore
      // 0ff7: dup
      // 0ff8: sipush 12317
      // 0ffb: ldc2_w 2596174341319260619
      // 0ffe: lload 1
      // 0fff: lxor
      // 1000: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1005: sipush 23175
      // 1008: ldc2_w 1320986049613009775
      // 100b: lload 1
      // 100c: lxor
      // 100d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1012: iastore
      // 1013: dup
      // 1014: sipush 3307
      // 1017: ldc2_w 160157143387424041
      // 101a: lload 1
      // 101b: lxor
      // 101c: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1021: sipush 25436
      // 1024: ldc2_w 8910207176714332805
      // 1027: lload 1
      // 1028: lxor
      // 1029: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102e: iastore
      // 102f: dup
      // 1030: sipush 11087
      // 1033: ldc2_w 1265277056745366145
      // 1036: lload 1
      // 1037: lxor
      // 1038: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103d: sipush 27466
      // 1040: ldc2_w 6241764891096064660
      // 1043: lload 1
      // 1044: lxor
      // 1045: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104a: iastore
      // 104b: dup
      // 104c: sipush 27066
      // 104f: ldc2_w 3318745269998690418
      // 1052: lload 1
      // 1053: lxor
      // 1054: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1059: sipush 13782
      // 105c: ldc2_w 2589289568506543109
      // 105f: lload 1
      // 1060: lxor
      // 1061: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1066: iastore
      // 1067: dup
      // 1068: sipush 143
      // 106b: ldc2_w 5705255038797498696
      // 106e: lload 1
      // 106f: lxor
      // 1070: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1075: sipush 14972
      // 1078: ldc2_w 134824154024801201
      // 107b: lload 1
      // 107c: lxor
      // 107d: invokedynamic w (IJ)I bsm=a/h4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1082: iastore
      // 1083: ldc2_w 339384290371776760
      // 1086: lload 1
      // 1087: invokedynamic C (Ljava/lang/Object;JJ)La/N9; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108c: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 108f: bipush 1
      // 1090: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1093: ldc2_w 338443199453157434
      // 1096: lload 1
      // 1097: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109c: checkcast a/AQ
      // 109f: putfield a/h4.E La/AQ;
      // 10a2: aload 0
      // 10a3: new a/AC
      // 10a6: dup
      // 10a7: aload 0
      // 10a8: bipush 0
      // 10a9: bipush 1
      // 10aa: invokespecial a/AC.<init> (La/xr;ZZ)V
      // 10ad: putfield a/h4.l La/AC;
      // 10b0: aload 0
      // 10b1: new a/AV
      // 10b4: dup
      // 10b5: aload 0
      // 10b6: invokespecial a/AV.<init> (La/xr;)V
      // 10b9: putfield a/h4.w La/AV;
      // 10bc: aload 0
      // 10bd: new a/BX
      // 10c0: dup
      // 10c1: aload 0
      // 10c2: aload 0
      // 10c3: getfield a/h4.l La/AC;
      // 10c6: aload 0
      // 10c7: getfield a/h4.b La/AQ;
      // 10ca: dup
      // 10cb: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 10ce: pop
      // 10cf: invokedynamic getAsBoolean (La/AQ;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/A7.f ()Ljava/lang/Object;, ()Z ]
      // 10d4: aload 0
      // 10d5: getfield a/h4.S La/bN;
      // 10d8: dup
      // 10d9: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 10dc: pop
      // 10dd: invokedynamic getAsInt (La/bN;)Ljava/util/function/IntSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()I, a/bN.c ()I, ()I ]
      // 10e2: aload 0
      // 10e3: lload 7
      // 10e5: invokedynamic getAsInt (La/h4;J)Ljava/util/function/IntSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()I, a/h4.lambda$new$0 (J)I, ()I ]
      // 10ea: invokespecial a/BX.<init> (La/xC;La/AC;Ljava/util/function/BooleanSupplier;Ljava/util/function/IntSupplier;Ljava/util/function/IntSupplier;)V
      // 10ed: putfield a/h4.p La/BX;
      // 10f0: aload 0
      // 10f1: new a/Bg
      // 10f4: dup
      // 10f5: aload 0
      // 10f6: aload 0
      // 10f7: getfield a/h4.l La/AC;
      // 10fa: aload 0
      // 10fb: getfield a/h4.b La/AQ;
      // 10fe: dup
      // 10ff: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1102: pop
      // 1103: invokedynamic getAsBoolean (La/AQ;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/A7.f ()Ljava/lang/Object;, ()Z ]
      // 1108: aload 0
      // 1109: getfield a/h4.S La/bN;
      // 110c: dup
      // 110d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1110: pop
      // 1111: invokedynamic getAsInt (La/bN;)Ljava/util/function/IntSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()I, a/bN.c ()I, ()I ]
      // 1116: invokespecial a/Bg.<init> (La/xC;La/AC;Ljava/util/function/BooleanSupplier;Ljava/util/function/IntSupplier;)V
      // 1119: putfield a/h4.z La/Bg;
      // 111c: aload 0
      // 111d: new a/BA
      // 1120: dup
      // 1121: aload 0
      // 1122: aload 0
      // 1123: getfield a/h4.l La/AC;
      // 1126: aload 0
      // 1127: getfield a/h4.E La/AQ;
      // 112a: dup
      // 112b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 112e: pop
      // 112f: invokedynamic getAsBoolean (La/AQ;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/A7.f ()Ljava/lang/Object;, ()Z ]
      // 1134: invokespecial a/BA.<init> (La/xC;La/AC;Ljava/util/function/BooleanSupplier;)V
      // 1137: putfield a/h4.h La/BA;
      // 113a: aload 0
      // 113b: new a/Bv
      // 113e: dup
      // 113f: aload 0
      // 1140: aload 0
      // 1141: getfield a/h4.l La/AC;
      // 1144: aload 0
      // 1145: getfield a/h4.w La/AV;
      // 1148: aload 0
      // 1149: getfield a/h4.n La/bN;
      // 114c: dup
      // 114d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1150: pop
      // 1151: invokedynamic getAsInt (La/bN;)Ljava/util/function/IntSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()I, a/bN.c ()I, ()I ]
      // 1156: invokespecial a/Bv.<init> (La/xC;La/AC;La/AV;Ljava/util/function/IntSupplier;)V
      // 1159: putfield a/h4.L La/Bv;
      // 115c: aload 0
      // 115d: new a/BD
      // 1160: dup
      // 1161: aload 0
      // 1162: aload 0
      // 1163: getfield a/h4.l La/AC;
      // 1166: aload 0
      // 1167: getfield a/h4.E La/AQ;
      // 116a: dup
      // 116b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 116e: pop
      // 116f: invokedynamic getAsBoolean (La/AQ;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/A7.f ()Ljava/lang/Object;, ()Z ]
      // 1174: invokespecial a/BD.<init> (La/xC;La/AC;Ljava/util/function/BooleanSupplier;)V
      // 1177: putfield a/h4.v La/BD;
      // 117a: aload 0
      // 117b: getfield a/h4.n La/bN;
      // 117e: aload 0
      // 117f: lload 3
      // 1180: invokedynamic get (La/h4;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/h4.lambda$new$1 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 1185: ldc2_w 337938617111386779
      // 1188: lload 1
      // 1189: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118e: pop
      // 118f: aload 0
      // 1190: getfield a/h4.E La/AQ;
      // 1193: aload 0
      // 1194: lload 5
      // 1196: invokedynamic get (La/h4;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/h4.lambda$new$2 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 119b: ldc2_w 339468157194716819
      // 119e: lload 1
      // 119f: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a4: pop
      // 11a5: iload 9
      // 11a7: ifeq 11db
      // 11aa: ldc2_w 338341951235456333
      // 11ad: lload 1
      // 11ae: invokedynamic C (JJ)Z bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b3: ifeq 11d1
      // 11b6: goto 11c3
      // 11b9: ldc2_w 338843759476198472
      // 11bc: lload 1
      // 11bd: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c2: athrow
      // 11c3: bipush 0
      // 11c4: goto 11d2
      // 11c7: ldc2_w 338843759476198472
      // 11ca: lload 1
      // 11cb: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d0: athrow
      // 11d1: bipush 1
      // 11d2: ldc2_w 337816825209589098
      // 11d5: lload 1
      // 11d6: invokedynamic C (ZJJ)V bsm=a/h4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11db: return
      // try (230 -> 2009): 2010 a/Pl
      // try (2005 -> 2016): 2016 a/Pl
   }

   @Override
   public native void W();

   @EventHandler
   public native void S(Yr var1);

   @EventHandler
   public native void r(Ya var1);

   @EventHandler
   public native void G(Yh var1);

   @EventHandler
   public native void x(Y4 var1);

   @EventHandler
   public native void W(Y5 var1);

   private native void d(Object[] var1);

   private native boolean U(Object[] var1);

   private native void c(Object[] var1);

   private native void y(Object[] var1);

   public static void j(int var0) {
      Z = var0;
   }

   public static int B() {
      return Z;
   }

   public static int z() {
      int var0 = B();
      return var0 == 0 ? 19 : 0;
   }

   static {
      Loader.initClass(h4.class);
      _4c9d224c746ac4ecdc5462ac0495d0c9();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _4c9d224c746ac4ecdc5462ac0495d0c9();
}
