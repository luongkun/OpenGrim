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

public class hu extends xC implements zC, F5 {
   private final bN U;
   private final bZ F;
   private final ri n;
   private final ri z;
   private final AV xs;
   private final bZ D;
   private final ri xM;
   private final ri I;
   private final ri N;
   private final bZ u;
   private final ri E;
   private final ri d;
   private final ri S;
   private final bZ l;
   private final ri xq;
   private final ri o;
   private final bJ a;
   private final bJ c;
   private final bu v;
   private final rR L;
   private final rR O;
   private final rR M;
   private final bu q;
   private final rR V;
   private final rR R;
   private final rR xJ;
   private final rR b;
   private final rR j;
   private final bv g;
   private final AL w;
   private final bN Z;
   private final b2 J;
   private final bt G;
   private final AQ p;
   private final Aw k;
   private final bZ xP;
   private final ri A;
   private final ri r;
   private final A5 f;
   private final d3 s;
   private final Fc h;
   private zr xt;
   private TU X;
   private static long cb;
   private static String[] db;
   private static ConcurrentMap fb;
   private static Map gb;
   private static long[] hb;
   private static ConcurrentMap ib;
   private static Map kb;
   private static Object[] nb;
   private static String[] ob;

   public hu() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 0000: getstatic a/hu.cb J
      // 0003: ldc2_w 22450554824720
      // 0006: lxor
      // 0007: lstore 1
      // 0008: lload 1
      // 0009: dup2
      // 000a: ldc2_w 107586025269936
      // 000d: lxor
      // 000e: lstore 3
      // 000f: dup2
      // 0010: ldc2_w 132634097687073
      // 0013: lxor
      // 0014: lstore 5
      // 0016: pop2
      // 0017: ldc2_w 5384491002341100380
      // 001a: lload 1
      // 001b: invokedynamic ð (JJ)I bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0020: aload 0
      // 0021: bipush 5
      // 0022: bipush 0
      // 0023: getstatic a/zO.c La/zO;
      // 0026: invokestatic a/eu.B (IZLa/zO;)La/eu;
      // 0029: invokespecial a/xC.<init> (La/eu;)V
      // 002c: istore 7
      // 002e: aload 0
      // 002f: new a/bN
      // 0032: dup
      // 0033: aload 0
      // 0034: sipush 4116
      // 0037: ldc2_w 1994883011242925944
      // 003a: lload 1
      // 003b: lxor
      // 003c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0041: newarray 10
      // 0043: dup
      // 0044: bipush 0
      // 0045: sipush 161
      // 0048: ldc2_w 3086081313664307183
      // 004b: lload 1
      // 004c: lxor
      // 004d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0052: iastore
      // 0053: dup
      // 0054: bipush 1
      // 0055: sipush 26029
      // 0058: ldc2_w 3553951888386484953
      // 005b: lload 1
      // 005c: lxor
      // 005d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0062: iastore
      // 0063: dup
      // 0064: bipush 2
      // 0065: sipush 31464
      // 0068: ldc2_w 9105571782478230913
      // 006b: lload 1
      // 006c: lxor
      // 006d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0072: iastore
      // 0073: dup
      // 0074: bipush 3
      // 0075: sipush 17586
      // 0078: ldc2_w 1173254359815769035
      // 007b: lload 1
      // 007c: lxor
      // 007d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0082: iastore
      // 0083: dup
      // 0084: bipush 4
      // 0085: sipush 12281
      // 0088: ldc2_w 7003431873548558470
      // 008b: lload 1
      // 008c: lxor
      // 008d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0092: iastore
      // 0093: dup
      // 0094: bipush 5
      // 0095: sipush 28955
      // 0098: ldc2_w 910498964516273782
      // 009b: lload 1
      // 009c: lxor
      // 009d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00a2: iastore
      // 00a3: dup
      // 00a4: sipush 29615
      // 00a7: ldc2_w 9023126699873565906
      // 00aa: lload 1
      // 00ab: lxor
      // 00ac: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00b1: sipush 19340
      // 00b4: ldc2_w 834188388522542290
      // 00b7: lload 1
      // 00b8: lxor
      // 00b9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00be: iastore
      // 00bf: dup
      // 00c0: sipush 23878
      // 00c3: ldc2_w 7253645104277770813
      // 00c6: lload 1
      // 00c7: lxor
      // 00c8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00cd: sipush 26129
      // 00d0: ldc2_w 2224234979891079524
      // 00d3: lload 1
      // 00d4: lxor
      // 00d5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00da: iastore
      // 00db: dup
      // 00dc: sipush 13843
      // 00df: ldc2_w 3385872453960972635
      // 00e2: lload 1
      // 00e3: lxor
      // 00e4: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e9: sipush 11734
      // 00ec: ldc2_w 4344303182420943542
      // 00ef: lload 1
      // 00f0: lxor
      // 00f1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f6: iastore
      // 00f7: dup
      // 00f8: sipush 11449
      // 00fb: ldc2_w 8790631144046339069
      // 00fe: lload 1
      // 00ff: lxor
      // 0100: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0105: sipush 23151
      // 0108: ldc2_w 6651624531675567391
      // 010b: lload 1
      // 010c: lxor
      // 010d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0112: iastore
      // 0113: dup
      // 0114: sipush 1789
      // 0117: ldc2_w 3712823093791197575
      // 011a: lload 1
      // 011b: lxor
      // 011c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0121: sipush 7857
      // 0124: ldc2_w 2215328632736223700
      // 0127: lload 1
      // 0128: lxor
      // 0129: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 012e: iastore
      // 012f: dup
      // 0130: sipush 26023
      // 0133: ldc2_w 5157972095525317345
      // 0136: lload 1
      // 0137: lxor
      // 0138: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013d: sipush 31464
      // 0140: ldc2_w 9105571782478230913
      // 0143: lload 1
      // 0144: lxor
      // 0145: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014a: iastore
      // 014b: dup
      // 014c: sipush 21222
      // 014f: ldc2_w 1097154793405865367
      // 0152: lload 1
      // 0153: lxor
      // 0154: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0159: sipush 15144
      // 015c: ldc2_w 2835929831553053770
      // 015f: lload 1
      // 0160: lxor
      // 0161: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0166: iastore
      // 0167: dup
      // 0168: sipush 3682
      // 016b: ldc2_w 2599603582827888902
      // 016e: lload 1
      // 016f: lxor
      // 0170: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0175: sipush 12281
      // 0178: ldc2_w 7003431873548558470
      // 017b: lload 1
      // 017c: lxor
      // 017d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0182: iastore
      // 0183: dup
      // 0184: sipush 5970
      // 0187: ldc2_w 4257277069556291611
      // 018a: lload 1
      // 018b: lxor
      // 018c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0191: sipush 26029
      // 0194: ldc2_w 3553951888386484953
      // 0197: lload 1
      // 0198: lxor
      // 0199: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019e: iastore
      // 019f: ldc2_w 5386215056665404136
      // 01a2: lload 1
      // 01a3: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a8: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 01ab: ldc2_w 0.1
      // 01ae: ldc2_w 5384927752747590375
      // 01b1: lload 1
      // 01b2: invokedynamic l (Ljava/lang/Object;DJJ)La/bN; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b7: ldc2_w 2.5
      // 01ba: ldc2_w 5384846935617991750
      // 01bd: lload 1
      // 01be: invokedynamic l (Ljava/lang/Object;DJJ)La/bN; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c3: ldc2_w 50.0
      // 01c6: ldc2_w 5384123756097482734
      // 01c9: lload 1
      // 01ca: invokedynamic l (Ljava/lang/Object;DJJ)La/bN; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01cf: ldc2_w 6.0
      // 01d2: ldc2_w 5381967637658464430
      // 01d5: lload 1
      // 01d6: invokedynamic l (Ljava/lang/Object;DJJ)La/bN; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01db: sipush 4351
      // 01de: ldc2_w 8908119385129696500
      // 01e1: lload 1
      // 01e2: lxor
      // 01e3: invokedynamic y (IJ)Ljava/lang/String; bsm=a/hu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e8: ldc2_w 5383730658493113920
      // 01eb: lload 1
      // 01ec: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f1: putfield a/hu.U La/bN;
      // 01f4: aload 0
      // 01f5: new a/bZ
      // 01f8: dup
      // 01f9: aload 0
      // 01fa: sipush 13843
      // 01fd: ldc2_w 3385872453960972635
      // 0200: lload 1
      // 0201: lxor
      // 0202: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0207: newarray 10
      // 0209: dup
      // 020a: bipush 0
      // 020b: sipush 3684
      // 020e: ldc2_w 348870858061480204
      // 0211: lload 1
      // 0212: lxor
      // 0213: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0218: iastore
      // 0219: dup
      // 021a: bipush 1
      // 021b: sipush 11734
      // 021e: ldc2_w 4344303182420943542
      // 0221: lload 1
      // 0222: lxor
      // 0223: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0228: iastore
      // 0229: dup
      // 022a: bipush 2
      // 022b: sipush 11143
      // 022e: ldc2_w 2226850590808712425
      // 0231: lload 1
      // 0232: lxor
      // 0233: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0238: iastore
      // 0239: dup
      // 023a: bipush 3
      // 023b: sipush 19340
      // 023e: ldc2_w 834188388522542290
      // 0241: lload 1
      // 0242: lxor
      // 0243: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0248: iastore
      // 0249: dup
      // 024a: bipush 4
      // 024b: sipush 21336
      // 024e: ldc2_w 3824571297212652549
      // 0251: lload 1
      // 0252: lxor
      // 0253: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0258: iastore
      // 0259: dup
      // 025a: bipush 5
      // 025b: sipush 27054
      // 025e: ldc2_w 6707809605456619254
      // 0261: lload 1
      // 0262: lxor
      // 0263: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0268: iastore
      // 0269: dup
      // 026a: sipush 29615
      // 026d: ldc2_w 9023126699873565906
      // 0270: lload 1
      // 0271: lxor
      // 0272: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0277: sipush 19870
      // 027a: ldc2_w 5342869584964141762
      // 027d: lload 1
      // 027e: lxor
      // 027f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0284: iastore
      // 0285: dup
      // 0286: sipush 23878
      // 0289: ldc2_w 7253645104277770813
      // 028c: lload 1
      // 028d: lxor
      // 028e: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0293: sipush 26029
      // 0296: ldc2_w 3553951888386484953
      // 0299: lload 1
      // 029a: lxor
      // 029b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a0: iastore
      // 02a1: ldc2_w 5386215056665404136
      // 02a4: lload 1
      // 02a5: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02aa: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 02ad: putfield a/hu.F La/bZ;
      // 02b0: aload 0
      // 02b1: new a/ri
      // 02b4: dup
      // 02b5: aload 0
      // 02b6: getfield a/hu.F La/bZ;
      // 02b9: sipush 29615
      // 02bc: ldc2_w 9023126699873565906
      // 02bf: lload 1
      // 02c0: lxor
      // 02c1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c6: newarray 10
      // 02c8: dup
      // 02c9: bipush 0
      // 02ca: sipush 17011
      // 02cd: ldc2_w 4381083147393879347
      // 02d0: lload 1
      // 02d1: lxor
      // 02d2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d7: iastore
      // 02d8: dup
      // 02d9: bipush 1
      // 02da: sipush 27054
      // 02dd: ldc2_w 6707809605456619254
      // 02e0: lload 1
      // 02e1: lxor
      // 02e2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e7: iastore
      // 02e8: dup
      // 02e9: bipush 2
      // 02ea: sipush 17586
      // 02ed: ldc2_w 1173254359815769035
      // 02f0: lload 1
      // 02f1: lxor
      // 02f2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f7: iastore
      // 02f8: dup
      // 02f9: bipush 3
      // 02fa: sipush 11143
      // 02fd: ldc2_w 2226850590808712425
      // 0300: lload 1
      // 0301: lxor
      // 0302: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0307: iastore
      // 0308: dup
      // 0309: bipush 4
      // 030a: sipush 31464
      // 030d: ldc2_w 9105571782478230913
      // 0310: lload 1
      // 0311: lxor
      // 0312: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0317: iastore
      // 0318: dup
      // 0319: bipush 5
      // 031a: sipush 30660
      // 031d: ldc2_w 1551841574958332090
      // 0320: lload 1
      // 0321: lxor
      // 0322: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0327: iastore
      // 0328: ldc2_w 5386215056665404136
      // 032b: lload 1
      // 032c: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0331: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0334: putfield a/hu.n La/ri;
      // 0337: aload 0
      // 0338: new a/ri
      // 033b: dup
      // 033c: aload 0
      // 033d: getfield a/hu.F La/bZ;
      // 0340: bipush 4
      // 0341: newarray 10
      // 0343: dup
      // 0344: bipush 0
      // 0345: sipush 161
      // 0348: ldc2_w 3086081313664307183
      // 034b: lload 1
      // 034c: lxor
      // 034d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0352: iastore
      // 0353: dup
      // 0354: bipush 1
      // 0355: sipush 15144
      // 0358: ldc2_w 2835929831553053770
      // 035b: lload 1
      // 035c: lxor
      // 035d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0362: iastore
      // 0363: dup
      // 0364: bipush 2
      // 0365: sipush 31464
      // 0368: ldc2_w 9105571782478230913
      // 036b: lload 1
      // 036c: lxor
      // 036d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0372: iastore
      // 0373: dup
      // 0374: bipush 3
      // 0375: sipush 29220
      // 0378: ldc2_w 5363373963580341611
      // 037b: lload 1
      // 037c: lxor
      // 037d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0382: iastore
      // 0383: ldc2_w 5386215056665404136
      // 0386: lload 1
      // 0387: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038c: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 038f: putfield a/hu.z La/ri;
      // 0392: aload 0
      // 0393: new a/AV
      // 0396: dup
      // 0397: aload 0
      // 0398: invokespecial a/AV.<init> (La/xr;)V
      // 039b: putfield a/hu.xs La/AV;
      // 039e: aload 0
      // 039f: new a/bZ
      // 03a2: dup
      // 03a3: aload 0
      // 03a4: sipush 26023
      // 03a7: ldc2_w 5157972095525317345
      // 03aa: lload 1
      // 03ab: lxor
      // 03ac: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b1: newarray 10
      // 03b3: dup
      // 03b4: bipush 0
      // 03b5: sipush 161
      // 03b8: ldc2_w 3086081313664307183
      // 03bb: lload 1
      // 03bc: lxor
      // 03bd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c2: iastore
      // 03c3: dup
      // 03c4: bipush 1
      // 03c5: sipush 29220
      // 03c8: ldc2_w 5363373963580341611
      // 03cb: lload 1
      // 03cc: lxor
      // 03cd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d2: iastore
      // 03d3: dup
      // 03d4: bipush 2
      // 03d5: sipush 17586
      // 03d8: ldc2_w 1173254359815769035
      // 03db: lload 1
      // 03dc: lxor
      // 03dd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e2: iastore
      // 03e3: dup
      // 03e4: bipush 3
      // 03e5: sipush 11734
      // 03e8: ldc2_w 4344303182420943542
      // 03eb: lload 1
      // 03ec: lxor
      // 03ed: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f2: iastore
      // 03f3: dup
      // 03f4: bipush 4
      // 03f5: sipush 15144
      // 03f8: ldc2_w 2835929831553053770
      // 03fb: lload 1
      // 03fc: lxor
      // 03fd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0402: iastore
      // 0403: dup
      // 0404: bipush 5
      // 0405: sipush 7857
      // 0408: ldc2_w 2215328632736223700
      // 040b: lload 1
      // 040c: lxor
      // 040d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0412: iastore
      // 0413: dup
      // 0414: sipush 29615
      // 0417: ldc2_w 9023126699873565906
      // 041a: lload 1
      // 041b: lxor
      // 041c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0421: sipush 19340
      // 0424: ldc2_w 834188388522542290
      // 0427: lload 1
      // 0428: lxor
      // 0429: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042e: iastore
      // 042f: dup
      // 0430: sipush 23878
      // 0433: ldc2_w 7253645104277770813
      // 0436: lload 1
      // 0437: lxor
      // 0438: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043d: sipush 21336
      // 0440: ldc2_w 3824571297212652549
      // 0443: lload 1
      // 0444: lxor
      // 0445: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044a: iastore
      // 044b: dup
      // 044c: sipush 13843
      // 044f: ldc2_w 3385872453960972635
      // 0452: lload 1
      // 0453: lxor
      // 0454: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0459: sipush 27054
      // 045c: ldc2_w 6707809605456619254
      // 045f: lload 1
      // 0460: lxor
      // 0461: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0466: iastore
      // 0467: dup
      // 0468: sipush 11449
      // 046b: ldc2_w 8790631144046339069
      // 046e: lload 1
      // 046f: lxor
      // 0470: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0475: sipush 19870
      // 0478: ldc2_w 5342869584964141762
      // 047b: lload 1
      // 047c: lxor
      // 047d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0482: iastore
      // 0483: dup
      // 0484: sipush 1789
      // 0487: ldc2_w 3712823093791197575
      // 048a: lload 1
      // 048b: lxor
      // 048c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0491: sipush 26029
      // 0494: ldc2_w 3553951888386484953
      // 0497: lload 1
      // 0498: lxor
      // 0499: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049e: iastore
      // 049f: ldc2_w 5386215056665404136
      // 04a2: lload 1
      // 04a3: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a8: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 04ab: bipush 1
      // 04ac: ldc2_w 5385086763170359568
      // 04af: lload 1
      // 04b0: invokedynamic l (Ljava/lang/Object;IJJ)La/bZ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b5: putfield a/hu.D La/bZ;
      // 04b8: aload 0
      // 04b9: new a/ri
      // 04bc: dup
      // 04bd: aload 0
      // 04be: getfield a/hu.D La/bZ;
      // 04c1: bipush 4
      // 04c2: newarray 10
      // 04c4: dup
      // 04c5: bipush 0
      // 04c6: sipush 17011
      // 04c9: ldc2_w 4381083147393879347
      // 04cc: lload 1
      // 04cd: lxor
      // 04ce: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d3: iastore
      // 04d4: dup
      // 04d5: bipush 1
      // 04d6: sipush 27054
      // 04d9: ldc2_w 6707809605456619254
      // 04dc: lload 1
      // 04dd: lxor
      // 04de: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e3: iastore
      // 04e4: dup
      // 04e5: bipush 2
      // 04e6: sipush 15144
      // 04e9: ldc2_w 2835929831553053770
      // 04ec: lload 1
      // 04ed: lxor
      // 04ee: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f3: iastore
      // 04f4: dup
      // 04f5: bipush 3
      // 04f6: sipush 26029
      // 04f9: ldc2_w 3553951888386484953
      // 04fc: lload 1
      // 04fd: lxor
      // 04fe: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0503: iastore
      // 0504: ldc2_w 5386215056665404136
      // 0507: lload 1
      // 0508: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050d: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0510: putfield a/hu.xM La/ri;
      // 0513: aload 0
      // 0514: new a/ri
      // 0517: dup
      // 0518: aload 0
      // 0519: getfield a/hu.D La/bZ;
      // 051c: bipush 5
      // 051d: newarray 10
      // 051f: dup
      // 0520: bipush 0
      // 0521: sipush 19512
      // 0524: ldc2_w 7908608221689791323
      // 0527: lload 1
      // 0528: lxor
      // 0529: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052e: iastore
      // 052f: dup
      // 0530: bipush 1
      // 0531: sipush 26029
      // 0534: ldc2_w 3553951888386484953
      // 0537: lload 1
      // 0538: lxor
      // 0539: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053e: iastore
      // 053f: dup
      // 0540: bipush 2
      // 0541: sipush 24088
      // 0544: ldc2_w 3527302483016798548
      // 0547: lload 1
      // 0548: lxor
      // 0549: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054e: iastore
      // 054f: dup
      // 0550: bipush 3
      // 0551: sipush 11734
      // 0554: ldc2_w 4344303182420943542
      // 0557: lload 1
      // 0558: lxor
      // 0559: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055e: iastore
      // 055f: dup
      // 0560: bipush 4
      // 0561: sipush 7857
      // 0564: ldc2_w 2215328632736223700
      // 0567: lload 1
      // 0568: lxor
      // 0569: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056e: iastore
      // 056f: ldc2_w 5386215056665404136
      // 0572: lload 1
      // 0573: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0578: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 057b: putfield a/hu.I La/ri;
      // 057e: aload 0
      // 057f: new a/ri
      // 0582: dup
      // 0583: aload 0
      // 0584: getfield a/hu.D La/bZ;
      // 0587: sipush 3682
      // 058a: ldc2_w 2599603582827888902
      // 058d: lload 1
      // 058e: lxor
      // 058f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0594: newarray 10
      // 0596: dup
      // 0597: bipush 0
      // 0598: sipush 25189
      // 059b: ldc2_w 7845943657138285860
      // 059e: lload 1
      // 059f: lxor
      // 05a0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a5: iastore
      // 05a6: dup
      // 05a7: bipush 1
      // 05a8: sipush 27054
      // 05ab: ldc2_w 6707809605456619254
      // 05ae: lload 1
      // 05af: lxor
      // 05b0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b5: iastore
      // 05b6: dup
      // 05b7: bipush 2
      // 05b8: sipush 17586
      // 05bb: ldc2_w 1173254359815769035
      // 05be: lload 1
      // 05bf: lxor
      // 05c0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c5: iastore
      // 05c6: dup
      // 05c7: bipush 3
      // 05c8: sipush 12281
      // 05cb: ldc2_w 7003431873548558470
      // 05ce: lload 1
      // 05cf: lxor
      // 05d0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d5: iastore
      // 05d6: dup
      // 05d7: bipush 4
      // 05d8: sipush 26029
      // 05db: ldc2_w 3553951888386484953
      // 05de: lload 1
      // 05df: lxor
      // 05e0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e5: iastore
      // 05e6: dup
      // 05e7: bipush 5
      // 05e8: sipush 19340
      // 05eb: ldc2_w 834188388522542290
      // 05ee: lload 1
      // 05ef: lxor
      // 05f0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f5: iastore
      // 05f6: dup
      // 05f7: sipush 29615
      // 05fa: ldc2_w 9023126699873565906
      // 05fd: lload 1
      // 05fe: lxor
      // 05ff: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0604: sipush 26129
      // 0607: ldc2_w 2224234979891079524
      // 060a: lload 1
      // 060b: lxor
      // 060c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0611: iastore
      // 0612: dup
      // 0613: sipush 23878
      // 0616: ldc2_w 7253645104277770813
      // 0619: lload 1
      // 061a: lxor
      // 061b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0620: sipush 11734
      // 0623: ldc2_w 4344303182420943542
      // 0626: lload 1
      // 0627: lxor
      // 0628: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062d: iastore
      // 062e: dup
      // 062f: sipush 13843
      // 0632: ldc2_w 3385872453960972635
      // 0635: lload 1
      // 0636: lxor
      // 0637: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063c: sipush 23151
      // 063f: ldc2_w 6651624531675567391
      // 0642: lload 1
      // 0643: lxor
      // 0644: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0649: iastore
      // 064a: dup
      // 064b: sipush 11449
      // 064e: ldc2_w 8790631144046339069
      // 0651: lload 1
      // 0652: lxor
      // 0653: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0658: sipush 31464
      // 065b: ldc2_w 9105571782478230913
      // 065e: lload 1
      // 065f: lxor
      // 0660: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0665: iastore
      // 0666: dup
      // 0667: sipush 1789
      // 066a: ldc2_w 3712823093791197575
      // 066d: lload 1
      // 066e: lxor
      // 066f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0674: sipush 29873
      // 0677: ldc2_w 1270840571036105691
      // 067a: lload 1
      // 067b: lxor
      // 067c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0681: iastore
      // 0682: dup
      // 0683: sipush 26023
      // 0686: ldc2_w 5157972095525317345
      // 0689: lload 1
      // 068a: lxor
      // 068b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0690: sipush 30660
      // 0693: ldc2_w 1551841574958332090
      // 0696: lload 1
      // 0697: lxor
      // 0698: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069d: iastore
      // 069e: dup
      // 069f: sipush 21222
      // 06a2: ldc2_w 1097154793405865367
      // 06a5: lload 1
      // 06a6: lxor
      // 06a7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06ac: sipush 26029
      // 06af: ldc2_w 3553951888386484953
      // 06b2: lload 1
      // 06b3: lxor
      // 06b4: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b9: iastore
      // 06ba: ldc2_w 5386215056665404136
      // 06bd: lload 1
      // 06be: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c3: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 06c6: putfield a/hu.N La/ri;
      // 06c9: aload 0
      // 06ca: new a/bZ
      // 06cd: dup
      // 06ce: aload 0
      // 06cf: sipush 3682
      // 06d2: ldc2_w 2599603582827888902
      // 06d5: lload 1
      // 06d6: lxor
      // 06d7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06dc: newarray 10
      // 06de: dup
      // 06df: bipush 0
      // 06e0: sipush 10544
      // 06e3: ldc2_w 1438314243835700831
      // 06e6: lload 1
      // 06e7: lxor
      // 06e8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06ed: iastore
      // 06ee: dup
      // 06ef: bipush 1
      // 06f0: sipush 17586
      // 06f3: ldc2_w 1173254359815769035
      // 06f6: lload 1
      // 06f7: lxor
      // 06f8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06fd: iastore
      // 06fe: dup
      // 06ff: bipush 2
      // 0700: sipush 11734
      // 0703: ldc2_w 4344303182420943542
      // 0706: lload 1
      // 0707: lxor
      // 0708: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070d: iastore
      // 070e: dup
      // 070f: bipush 3
      // 0710: sipush 7857
      // 0713: ldc2_w 2215328632736223700
      // 0716: lload 1
      // 0717: lxor
      // 0718: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071d: iastore
      // 071e: dup
      // 071f: bipush 4
      // 0720: sipush 11734
      // 0723: ldc2_w 4344303182420943542
      // 0726: lload 1
      // 0727: lxor
      // 0728: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072d: iastore
      // 072e: dup
      // 072f: bipush 5
      // 0730: sipush 12281
      // 0733: ldc2_w 7003431873548558470
      // 0736: lload 1
      // 0737: lxor
      // 0738: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073d: iastore
      // 073e: dup
      // 073f: sipush 29615
      // 0742: ldc2_w 9023126699873565906
      // 0745: lload 1
      // 0746: lxor
      // 0747: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074c: sipush 31464
      // 074f: ldc2_w 9105571782478230913
      // 0752: lload 1
      // 0753: lxor
      // 0754: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0759: iastore
      // 075a: dup
      // 075b: sipush 23878
      // 075e: ldc2_w 7253645104277770813
      // 0761: lload 1
      // 0762: lxor
      // 0763: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0768: sipush 30660
      // 076b: ldc2_w 1551841574958332090
      // 076e: lload 1
      // 076f: lxor
      // 0770: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0775: iastore
      // 0776: dup
      // 0777: sipush 13843
      // 077a: ldc2_w 3385872453960972635
      // 077d: lload 1
      // 077e: lxor
      // 077f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0784: sipush 19340
      // 0787: ldc2_w 834188388522542290
      // 078a: lload 1
      // 078b: lxor
      // 078c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0791: iastore
      // 0792: dup
      // 0793: sipush 11449
      // 0796: ldc2_w 8790631144046339069
      // 0799: lload 1
      // 079a: lxor
      // 079b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a0: sipush 21336
      // 07a3: ldc2_w 3824571297212652549
      // 07a6: lload 1
      // 07a7: lxor
      // 07a8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07ad: iastore
      // 07ae: dup
      // 07af: sipush 1789
      // 07b2: ldc2_w 3712823093791197575
      // 07b5: lload 1
      // 07b6: lxor
      // 07b7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07bc: sipush 27054
      // 07bf: ldc2_w 6707809605456619254
      // 07c2: lload 1
      // 07c3: lxor
      // 07c4: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c9: iastore
      // 07ca: dup
      // 07cb: sipush 26023
      // 07ce: ldc2_w 5157972095525317345
      // 07d1: lload 1
      // 07d2: lxor
      // 07d3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d8: sipush 19870
      // 07db: ldc2_w 5342869584964141762
      // 07de: lload 1
      // 07df: lxor
      // 07e0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e5: iastore
      // 07e6: dup
      // 07e7: sipush 21222
      // 07ea: ldc2_w 1097154793405865367
      // 07ed: lload 1
      // 07ee: lxor
      // 07ef: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f4: sipush 26029
      // 07f7: ldc2_w 3553951888386484953
      // 07fa: lload 1
      // 07fb: lxor
      // 07fc: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0801: iastore
      // 0802: ldc2_w 5386215056665404136
      // 0805: lload 1
      // 0806: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080b: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 080e: bipush 1
      // 080f: ldc2_w 5385086763170359568
      // 0812: lload 1
      // 0813: invokedynamic l (Ljava/lang/Object;IJJ)La/bZ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0818: putfield a/hu.u La/bZ;
      // 081b: aload 0
      // 081c: new a/ri
      // 081f: dup
      // 0820: aload 0
      // 0821: getfield a/hu.u La/bZ;
      // 0824: bipush 4
      // 0825: newarray 10
      // 0827: dup
      // 0828: bipush 0
      // 0829: sipush 17011
      // 082c: ldc2_w 4381083147393879347
      // 082f: lload 1
      // 0830: lxor
      // 0831: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0836: iastore
      // 0837: dup
      // 0838: bipush 1
      // 0839: sipush 27054
      // 083c: ldc2_w 6707809605456619254
      // 083f: lload 1
      // 0840: lxor
      // 0841: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0846: iastore
      // 0847: dup
      // 0848: bipush 2
      // 0849: sipush 15144
      // 084c: ldc2_w 2835929831553053770
      // 084f: lload 1
      // 0850: lxor
      // 0851: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0856: iastore
      // 0857: dup
      // 0858: bipush 3
      // 0859: sipush 26029
      // 085c: ldc2_w 3553951888386484953
      // 085f: lload 1
      // 0860: lxor
      // 0861: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0866: iastore
      // 0867: ldc2_w 5386215056665404136
      // 086a: lload 1
      // 086b: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0870: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0873: putfield a/hu.E La/ri;
      // 0876: aload 0
      // 0877: new a/ri
      // 087a: dup
      // 087b: aload 0
      // 087c: getfield a/hu.u La/bZ;
      // 087f: sipush 28923
      // 0882: ldc2_w 738288283455291324
      // 0885: lload 1
      // 0886: lxor
      // 0887: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088c: newarray 10
      // 088e: dup
      // 088f: bipush 0
      // 0890: sipush 30327
      // 0893: ldc2_w 5205858516266416445
      // 0896: lload 1
      // 0897: lxor
      // 0898: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089d: iastore
      // 089e: dup
      // 089f: bipush 1
      // 08a0: sipush 17586
      // 08a3: ldc2_w 1173254359815769035
      // 08a6: lload 1
      // 08a7: lxor
      // 08a8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ad: iastore
      // 08ae: dup
      // 08af: bipush 2
      // 08b0: sipush 11734
      // 08b3: ldc2_w 4344303182420943542
      // 08b6: lload 1
      // 08b7: lxor
      // 08b8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08bd: iastore
      // 08be: dup
      // 08bf: bipush 3
      // 08c0: sipush 27054
      // 08c3: ldc2_w 6707809605456619254
      // 08c6: lload 1
      // 08c7: lxor
      // 08c8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08cd: iastore
      // 08ce: dup
      // 08cf: bipush 4
      // 08d0: sipush 17586
      // 08d3: ldc2_w 1173254359815769035
      // 08d6: lload 1
      // 08d7: lxor
      // 08d8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08dd: iastore
      // 08de: dup
      // 08df: bipush 5
      // 08e0: sipush 11734
      // 08e3: ldc2_w 4344303182420943542
      // 08e6: lload 1
      // 08e7: lxor
      // 08e8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ed: iastore
      // 08ee: dup
      // 08ef: sipush 29615
      // 08f2: ldc2_w 9023126699873565906
      // 08f5: lload 1
      // 08f6: lxor
      // 08f7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08fc: sipush 7857
      // 08ff: ldc2_w 2215328632736223700
      // 0902: lload 1
      // 0903: lxor
      // 0904: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0909: iastore
      // 090a: dup
      // 090b: sipush 23878
      // 090e: ldc2_w 7253645104277770813
      // 0911: lload 1
      // 0912: lxor
      // 0913: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0918: sipush 11734
      // 091b: ldc2_w 4344303182420943542
      // 091e: lload 1
      // 091f: lxor
      // 0920: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0925: iastore
      // 0926: dup
      // 0927: sipush 13843
      // 092a: ldc2_w 3385872453960972635
      // 092d: lload 1
      // 092e: lxor
      // 092f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0934: sipush 20256
      // 0937: ldc2_w 4238049156807082106
      // 093a: lload 1
      // 093b: lxor
      // 093c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0941: iastore
      // 0942: dup
      // 0943: sipush 11449
      // 0946: ldc2_w 8790631144046339069
      // 0949: lload 1
      // 094a: lxor
      // 094b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0950: sipush 26029
      // 0953: ldc2_w 3553951888386484953
      // 0956: lload 1
      // 0957: lxor
      // 0958: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095d: iastore
      // 095e: dup
      // 095f: sipush 1789
      // 0962: ldc2_w 3712823093791197575
      // 0965: lload 1
      // 0966: lxor
      // 0967: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096c: sipush 19340
      // 096f: ldc2_w 834188388522542290
      // 0972: lload 1
      // 0973: lxor
      // 0974: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0979: iastore
      // 097a: dup
      // 097b: sipush 26023
      // 097e: ldc2_w 5157972095525317345
      // 0981: lload 1
      // 0982: lxor
      // 0983: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0988: sipush 10544
      // 098b: ldc2_w 1438314243835700831
      // 098e: lload 1
      // 098f: lxor
      // 0990: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0995: iastore
      // 0996: dup
      // 0997: sipush 21222
      // 099a: ldc2_w 1097154793405865367
      // 099d: lload 1
      // 099e: lxor
      // 099f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a4: sipush 17586
      // 09a7: ldc2_w 1173254359815769035
      // 09aa: lload 1
      // 09ab: lxor
      // 09ac: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b1: iastore
      // 09b2: dup
      // 09b3: sipush 3682
      // 09b6: ldc2_w 2599603582827888902
      // 09b9: lload 1
      // 09ba: lxor
      // 09bb: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c0: sipush 11734
      // 09c3: ldc2_w 4344303182420943542
      // 09c6: lload 1
      // 09c7: lxor
      // 09c8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09cd: iastore
      // 09ce: dup
      // 09cf: sipush 5970
      // 09d2: ldc2_w 4257277069556291611
      // 09d5: lload 1
      // 09d6: lxor
      // 09d7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09dc: sipush 7857
      // 09df: ldc2_w 2215328632736223700
      // 09e2: lload 1
      // 09e3: lxor
      // 09e4: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e9: iastore
      // 09ea: dup
      // 09eb: sipush 4116
      // 09ee: ldc2_w 1994883011242925944
      // 09f1: lload 1
      // 09f2: lxor
      // 09f3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f8: sipush 23151
      // 09fb: ldc2_w 6651624531675567391
      // 09fe: lload 1
      // 09ff: lxor
      // 0a00: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a05: iastore
      // 0a06: ldc2_w 5386215056665404136
      // 0a09: lload 1
      // 0a0a: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0f: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0a12: putfield a/hu.d La/ri;
      // 0a15: aload 0
      // 0a16: new a/ri
      // 0a19: dup
      // 0a1a: aload 0
      // 0a1b: getfield a/hu.u La/bZ;
      // 0a1e: sipush 1789
      // 0a21: ldc2_w 3712823093791197575
      // 0a24: lload 1
      // 0a25: lxor
      // 0a26: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2b: newarray 10
      // 0a2d: dup
      // 0a2e: bipush 0
      // 0a2f: sipush 8388
      // 0a32: ldc2_w 1572505221305413513
      // 0a35: lload 1
      // 0a36: lxor
      // 0a37: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3c: iastore
      // 0a3d: dup
      // 0a3e: bipush 1
      // 0a3f: sipush 15144
      // 0a42: ldc2_w 2835929831553053770
      // 0a45: lload 1
      // 0a46: lxor
      // 0a47: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4c: iastore
      // 0a4d: dup
      // 0a4e: bipush 2
      // 0a4f: sipush 30660
      // 0a52: ldc2_w 1551841574958332090
      // 0a55: lload 1
      // 0a56: lxor
      // 0a57: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5c: iastore
      // 0a5d: dup
      // 0a5e: bipush 3
      // 0a5f: sipush 21173
      // 0a62: ldc2_w 164830471376887238
      // 0a65: lload 1
      // 0a66: lxor
      // 0a67: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6c: iastore
      // 0a6d: dup
      // 0a6e: bipush 4
      // 0a6f: sipush 19340
      // 0a72: ldc2_w 834188388522542290
      // 0a75: lload 1
      // 0a76: lxor
      // 0a77: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7c: iastore
      // 0a7d: dup
      // 0a7e: bipush 5
      // 0a7f: sipush 10544
      // 0a82: ldc2_w 1438314243835700831
      // 0a85: lload 1
      // 0a86: lxor
      // 0a87: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8c: iastore
      // 0a8d: dup
      // 0a8e: sipush 29615
      // 0a91: ldc2_w 9023126699873565906
      // 0a94: lload 1
      // 0a95: lxor
      // 0a96: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9b: sipush 17586
      // 0a9e: ldc2_w 1173254359815769035
      // 0aa1: lload 1
      // 0aa2: lxor
      // 0aa3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa8: iastore
      // 0aa9: dup
      // 0aaa: sipush 23878
      // 0aad: ldc2_w 7253645104277770813
      // 0ab0: lload 1
      // 0ab1: lxor
      // 0ab2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab7: sipush 11734
      // 0aba: ldc2_w 4344303182420943542
      // 0abd: lload 1
      // 0abe: lxor
      // 0abf: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac4: iastore
      // 0ac5: dup
      // 0ac6: sipush 13843
      // 0ac9: ldc2_w 3385872453960972635
      // 0acc: lload 1
      // 0acd: lxor
      // 0ace: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad3: sipush 7857
      // 0ad6: ldc2_w 2215328632736223700
      // 0ad9: lload 1
      // 0ada: lxor
      // 0adb: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae0: iastore
      // 0ae1: dup
      // 0ae2: sipush 11449
      // 0ae5: ldc2_w 8790631144046339069
      // 0ae8: lload 1
      // 0ae9: lxor
      // 0aea: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aef: sipush 23151
      // 0af2: ldc2_w 6651624531675567391
      // 0af5: lload 1
      // 0af6: lxor
      // 0af7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0afc: iastore
      // 0afd: ldc2_w 5386215056665404136
      // 0b00: lload 1
      // 0b01: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b06: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0b09: putfield a/hu.S La/ri;
      // 0b0c: aload 0
      // 0b0d: new a/bZ
      // 0b10: dup
      // 0b11: aload 0
      // 0b12: sipush 5970
      // 0b15: ldc2_w 4257277069556291611
      // 0b18: lload 1
      // 0b19: lxor
      // 0b1a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1f: newarray 10
      // 0b21: dup
      // 0b22: bipush 0
      // 0b23: sipush 957
      // 0b26: ldc2_w 7789998899473910981
      // 0b29: lload 1
      // 0b2a: lxor
      // 0b2b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b30: iastore
      // 0b31: dup
      // 0b32: bipush 1
      // 0b33: sipush 11734
      // 0b36: ldc2_w 4344303182420943542
      // 0b39: lload 1
      // 0b3a: lxor
      // 0b3b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b40: iastore
      // 0b41: dup
      // 0b42: bipush 2
      // 0b43: sipush 7857
      // 0b46: ldc2_w 2215328632736223700
      // 0b49: lload 1
      // 0b4a: lxor
      // 0b4b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b50: iastore
      // 0b51: dup
      // 0b52: bipush 3
      // 0b53: sipush 19340
      // 0b56: ldc2_w 834188388522542290
      // 0b59: lload 1
      // 0b5a: lxor
      // 0b5b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b60: iastore
      // 0b61: dup
      // 0b62: bipush 4
      // 0b63: sipush 26129
      // 0b66: ldc2_w 2224234979891079524
      // 0b69: lload 1
      // 0b6a: lxor
      // 0b6b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b70: iastore
      // 0b71: dup
      // 0b72: bipush 5
      // 0b73: sipush 26029
      // 0b76: ldc2_w 3553951888386484953
      // 0b79: lload 1
      // 0b7a: lxor
      // 0b7b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b80: iastore
      // 0b81: dup
      // 0b82: sipush 29615
      // 0b85: ldc2_w 9023126699873565906
      // 0b88: lload 1
      // 0b89: lxor
      // 0b8a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8f: sipush 30660
      // 0b92: ldc2_w 1551841574958332090
      // 0b95: lload 1
      // 0b96: lxor
      // 0b97: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9c: iastore
      // 0b9d: dup
      // 0b9e: sipush 23878
      // 0ba1: ldc2_w 7253645104277770813
      // 0ba4: lload 1
      // 0ba5: lxor
      // 0ba6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bab: sipush 31464
      // 0bae: ldc2_w 9105571782478230913
      // 0bb1: lload 1
      // 0bb2: lxor
      // 0bb3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb8: iastore
      // 0bb9: dup
      // 0bba: sipush 13843
      // 0bbd: ldc2_w 3385872453960972635
      // 0bc0: lload 1
      // 0bc1: lxor
      // 0bc2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc7: sipush 21173
      // 0bca: ldc2_w 164830471376887238
      // 0bcd: lload 1
      // 0bce: lxor
      // 0bcf: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd4: iastore
      // 0bd5: dup
      // 0bd6: sipush 11449
      // 0bd9: ldc2_w 8790631144046339069
      // 0bdc: lload 1
      // 0bdd: lxor
      // 0bde: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be3: sipush 19340
      // 0be6: ldc2_w 834188388522542290
      // 0be9: lload 1
      // 0bea: lxor
      // 0beb: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf0: iastore
      // 0bf1: dup
      // 0bf2: sipush 1789
      // 0bf5: ldc2_w 3712823093791197575
      // 0bf8: lload 1
      // 0bf9: lxor
      // 0bfa: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bff: sipush 21336
      // 0c02: ldc2_w 3824571297212652549
      // 0c05: lload 1
      // 0c06: lxor
      // 0c07: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0c: iastore
      // 0c0d: dup
      // 0c0e: sipush 26023
      // 0c11: ldc2_w 5157972095525317345
      // 0c14: lload 1
      // 0c15: lxor
      // 0c16: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1b: sipush 27054
      // 0c1e: ldc2_w 6707809605456619254
      // 0c21: lload 1
      // 0c22: lxor
      // 0c23: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c28: iastore
      // 0c29: dup
      // 0c2a: sipush 21222
      // 0c2d: ldc2_w 1097154793405865367
      // 0c30: lload 1
      // 0c31: lxor
      // 0c32: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c37: sipush 19870
      // 0c3a: ldc2_w 5342869584964141762
      // 0c3d: lload 1
      // 0c3e: lxor
      // 0c3f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c44: iastore
      // 0c45: dup
      // 0c46: sipush 3682
      // 0c49: ldc2_w 2599603582827888902
      // 0c4c: lload 1
      // 0c4d: lxor
      // 0c4e: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c53: sipush 26029
      // 0c56: ldc2_w 3553951888386484953
      // 0c59: lload 1
      // 0c5a: lxor
      // 0c5b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c60: iastore
      // 0c61: ldc2_w 5386215056665404136
      // 0c64: lload 1
      // 0c65: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6a: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 0c6d: putfield a/hu.l La/bZ;
      // 0c70: aload 0
      // 0c71: new a/ri
      // 0c74: dup
      // 0c75: aload 0
      // 0c76: getfield a/hu.l La/bZ;
      // 0c79: sipush 3682
      // 0c7c: ldc2_w 2599603582827888902
      // 0c7f: lload 1
      // 0c80: lxor
      // 0c81: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c86: newarray 10
      // 0c88: dup
      // 0c89: bipush 0
      // 0c8a: sipush 3762
      // 0c8d: ldc2_w 3293426112240091584
      // 0c90: lload 1
      // 0c91: lxor
      // 0c92: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c97: iastore
      // 0c98: dup
      // 0c99: bipush 1
      // 0c9a: sipush 7857
      // 0c9d: ldc2_w 2215328632736223700
      // 0ca0: lload 1
      // 0ca1: lxor
      // 0ca2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca7: iastore
      // 0ca8: dup
      // 0ca9: bipush 2
      // 0caa: sipush 26029
      // 0cad: ldc2_w 3553951888386484953
      // 0cb0: lload 1
      // 0cb1: lxor
      // 0cb2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb7: iastore
      // 0cb8: dup
      // 0cb9: bipush 3
      // 0cba: sipush 11143
      // 0cbd: ldc2_w 2226850590808712425
      // 0cc0: lload 1
      // 0cc1: lxor
      // 0cc2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc7: iastore
      // 0cc8: dup
      // 0cc9: bipush 4
      // 0cca: sipush 19340
      // 0ccd: ldc2_w 834188388522542290
      // 0cd0: lload 1
      // 0cd1: lxor
      // 0cd2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd7: iastore
      // 0cd8: dup
      // 0cd9: bipush 5
      // 0cda: sipush 10544
      // 0cdd: ldc2_w 1438314243835700831
      // 0ce0: lload 1
      // 0ce1: lxor
      // 0ce2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce7: iastore
      // 0ce8: dup
      // 0ce9: sipush 29615
      // 0cec: ldc2_w 9023126699873565906
      // 0cef: lload 1
      // 0cf0: lxor
      // 0cf1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf6: sipush 27054
      // 0cf9: ldc2_w 6707809605456619254
      // 0cfc: lload 1
      // 0cfd: lxor
      // 0cfe: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d03: iastore
      // 0d04: dup
      // 0d05: sipush 23878
      // 0d08: ldc2_w 7253645104277770813
      // 0d0b: lload 1
      // 0d0c: lxor
      // 0d0d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d12: sipush 27054
      // 0d15: ldc2_w 6707809605456619254
      // 0d18: lload 1
      // 0d19: lxor
      // 0d1a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1f: iastore
      // 0d20: dup
      // 0d21: sipush 13843
      // 0d24: ldc2_w 3385872453960972635
      // 0d27: lload 1
      // 0d28: lxor
      // 0d29: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2e: sipush 30660
      // 0d31: ldc2_w 1551841574958332090
      // 0d34: lload 1
      // 0d35: lxor
      // 0d36: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3b: iastore
      // 0d3c: dup
      // 0d3d: sipush 11449
      // 0d40: ldc2_w 8790631144046339069
      // 0d43: lload 1
      // 0d44: lxor
      // 0d45: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4a: sipush 19870
      // 0d4d: ldc2_w 5342869584964141762
      // 0d50: lload 1
      // 0d51: lxor
      // 0d52: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d57: iastore
      // 0d58: dup
      // 0d59: sipush 1789
      // 0d5c: ldc2_w 3712823093791197575
      // 0d5f: lload 1
      // 0d60: lxor
      // 0d61: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d66: sipush 27054
      // 0d69: ldc2_w 6707809605456619254
      // 0d6c: lload 1
      // 0d6d: lxor
      // 0d6e: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d73: iastore
      // 0d74: dup
      // 0d75: sipush 26023
      // 0d78: ldc2_w 5157972095525317345
      // 0d7b: lload 1
      // 0d7c: lxor
      // 0d7d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d82: sipush 31423
      // 0d85: ldc2_w 3592185779540620797
      // 0d88: lload 1
      // 0d89: lxor
      // 0d8a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8f: iastore
      // 0d90: dup
      // 0d91: sipush 21222
      // 0d94: ldc2_w 1097154793405865367
      // 0d97: lload 1
      // 0d98: lxor
      // 0d99: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9e: sipush 15144
      // 0da1: ldc2_w 2835929831553053770
      // 0da4: lload 1
      // 0da5: lxor
      // 0da6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dab: iastore
      // 0dac: ldc2_w 5386215056665404136
      // 0daf: lload 1
      // 0db0: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db5: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0db8: putfield a/hu.xq La/ri;
      // 0dbb: aload 0
      // 0dbc: new a/ri
      // 0dbf: dup
      // 0dc0: aload 0
      // 0dc1: getfield a/hu.l La/bZ;
      // 0dc4: bipush 5
      // 0dc5: newarray 10
      // 0dc7: dup
      // 0dc8: bipush 0
      // 0dc9: sipush 23282
      // 0dcc: ldc2_w 1719817431234565508
      // 0dcf: lload 1
      // 0dd0: lxor
      // 0dd1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd6: iastore
      // 0dd7: dup
      // 0dd8: bipush 1
      // 0dd9: sipush 11734
      // 0ddc: ldc2_w 4344303182420943542
      // 0ddf: lload 1
      // 0de0: lxor
      // 0de1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de6: iastore
      // 0de7: dup
      // 0de8: bipush 2
      // 0de9: sipush 11143
      // 0dec: ldc2_w 2226850590808712425
      // 0def: lload 1
      // 0df0: lxor
      // 0df1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df6: iastore
      // 0df7: dup
      // 0df8: bipush 3
      // 0df9: sipush 26029
      // 0dfc: ldc2_w 3553951888386484953
      // 0dff: lload 1
      // 0e00: lxor
      // 0e01: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e06: iastore
      // 0e07: dup
      // 0e08: bipush 4
      // 0e09: sipush 17586
      // 0e0c: ldc2_w 1173254359815769035
      // 0e0f: lload 1
      // 0e10: lxor
      // 0e11: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e16: iastore
      // 0e17: ldc2_w 5386215056665404136
      // 0e1a: lload 1
      // 0e1b: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e20: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 0e23: putfield a/hu.o La/ri;
      // 0e26: aload 0
      // 0e27: new a/bJ
      // 0e2a: dup
      // 0e2b: aload 0
      // 0e2c: sipush 13843
      // 0e2f: ldc2_w 3385872453960972635
      // 0e32: lload 1
      // 0e33: lxor
      // 0e34: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e39: newarray 10
      // 0e3b: dup
      // 0e3c: bipush 0
      // 0e3d: sipush 10544
      // 0e40: ldc2_w 1438314243835700831
      // 0e43: lload 1
      // 0e44: lxor
      // 0e45: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4a: iastore
      // 0e4b: dup
      // 0e4c: bipush 1
      // 0e4d: sipush 27054
      // 0e50: ldc2_w 6707809605456619254
      // 0e53: lload 1
      // 0e54: lxor
      // 0e55: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5a: iastore
      // 0e5b: dup
      // 0e5c: bipush 2
      // 0e5d: sipush 27054
      // 0e60: ldc2_w 6707809605456619254
      // 0e63: lload 1
      // 0e64: lxor
      // 0e65: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6a: iastore
      // 0e6b: dup
      // 0e6c: bipush 3
      // 0e6d: sipush 30660
      // 0e70: ldc2_w 1551841574958332090
      // 0e73: lload 1
      // 0e74: lxor
      // 0e75: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7a: iastore
      // 0e7b: dup
      // 0e7c: bipush 4
      // 0e7d: sipush 19870
      // 0e80: ldc2_w 5342869584964141762
      // 0e83: lload 1
      // 0e84: lxor
      // 0e85: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8a: iastore
      // 0e8b: dup
      // 0e8c: bipush 5
      // 0e8d: sipush 27054
      // 0e90: ldc2_w 6707809605456619254
      // 0e93: lload 1
      // 0e94: lxor
      // 0e95: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9a: iastore
      // 0e9b: dup
      // 0e9c: sipush 29615
      // 0e9f: ldc2_w 9023126699873565906
      // 0ea2: lload 1
      // 0ea3: lxor
      // 0ea4: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea9: sipush 31423
      // 0eac: ldc2_w 3592185779540620797
      // 0eaf: lload 1
      // 0eb0: lxor
      // 0eb1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb6: iastore
      // 0eb7: dup
      // 0eb8: sipush 23878
      // 0ebb: ldc2_w 7253645104277770813
      // 0ebe: lload 1
      // 0ebf: lxor
      // 0ec0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec5: sipush 15144
      // 0ec8: ldc2_w 2835929831553053770
      // 0ecb: lload 1
      // 0ecc: lxor
      // 0ecd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed2: iastore
      // 0ed3: ldc2_w 5386215056665404136
      // 0ed6: lload 1
      // 0ed7: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0edc: invokespecial a/bJ.<init> (La/xr;La/N9;)V
      // 0edf: ldc2_w 0.01
      // 0ee2: ldc2_w 5383393182277341679
      // 0ee5: lload 1
      // 0ee6: invokedynamic l (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eeb: dconst_0
      // 0eec: ldc2_w 5382072301652875678
      // 0eef: lload 1
      // 0ef0: invokedynamic l (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef5: dconst_1
      // 0ef6: ldc2_w 5384258157413781030
      // 0ef9: lload 1
      // 0efa: invokedynamic l (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eff: ldc2_w 0.9
      // 0f02: ldc2_w 0.9
      // 0f05: ldc2_w 5383777132538211434
      // 0f08: lload 1
      // 0f09: invokedynamic l (Ljava/lang/Object;DDJJ)La/bJ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0e: putfield a/hu.a La/bJ;
      // 0f11: aload 0
      // 0f12: new a/bJ
      // 0f15: dup
      // 0f16: aload 0
      // 0f17: bipush 5
      // 0f18: newarray 10
      // 0f1a: dup
      // 0f1b: bipush 0
      // 0f1c: sipush 23282
      // 0f1f: ldc2_w 1719817431234565508
      // 0f22: lload 1
      // 0f23: lxor
      // 0f24: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f29: iastore
      // 0f2a: dup
      // 0f2b: bipush 1
      // 0f2c: sipush 11734
      // 0f2f: ldc2_w 4344303182420943542
      // 0f32: lload 1
      // 0f33: lxor
      // 0f34: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f39: iastore
      // 0f3a: dup
      // 0f3b: bipush 2
      // 0f3c: sipush 11143
      // 0f3f: ldc2_w 2226850590808712425
      // 0f42: lload 1
      // 0f43: lxor
      // 0f44: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f49: iastore
      // 0f4a: dup
      // 0f4b: bipush 3
      // 0f4c: sipush 26029
      // 0f4f: ldc2_w 3553951888386484953
      // 0f52: lload 1
      // 0f53: lxor
      // 0f54: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f59: iastore
      // 0f5a: dup
      // 0f5b: bipush 4
      // 0f5c: sipush 17586
      // 0f5f: ldc2_w 1173254359815769035
      // 0f62: lload 1
      // 0f63: lxor
      // 0f64: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f69: iastore
      // 0f6a: ldc2_w 5386215056665404136
      // 0f6d: lload 1
      // 0f6e: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f73: invokespecial a/bJ.<init> (La/xr;La/N9;)V
      // 0f76: dconst_1
      // 0f77: ldc2_w 5383393182277341679
      // 0f7a: lload 1
      // 0f7b: invokedynamic l (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f80: dconst_0
      // 0f81: ldc2_w 5382072301652875678
      // 0f84: lload 1
      // 0f85: invokedynamic l (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8a: ldc2_w 1000.0
      // 0f8d: ldc2_w 5384258157413781030
      // 0f90: lload 1
      // 0f91: invokedynamic l (Ljava/lang/Object;DJJ)La/bJ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f96: ldc2_w 600.0
      // 0f99: ldc2_w 600.0
      // 0f9c: ldc2_w 5383777132538211434
      // 0f9f: lload 1
      // 0fa0: invokedynamic l (Ljava/lang/Object;DDJJ)La/bJ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa5: sipush 4285
      // 0fa8: ldc2_w 6912610081910176951
      // 0fab: lload 1
      // 0fac: lxor
      // 0fad: invokedynamic y (IJ)Ljava/lang/String; bsm=a/hu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb2: ldc2_w 5381869913963538371
      // 0fb5: lload 1
      // 0fb6: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bJ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fbb: putfield a/hu.c La/bJ;
      // 0fbe: aload 0
      // 0fbf: new a/bu
      // 0fc2: dup
      // 0fc3: aload 0
      // 0fc4: sipush 5970
      // 0fc7: ldc2_w 4257277069556291611
      // 0fca: lload 1
      // 0fcb: lxor
      // 0fcc: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd1: newarray 10
      // 0fd3: dup
      // 0fd4: bipush 0
      // 0fd5: sipush 3684
      // 0fd8: ldc2_w 348870858061480204
      // 0fdb: lload 1
      // 0fdc: lxor
      // 0fdd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe2: iastore
      // 0fe3: dup
      // 0fe4: bipush 1
      // 0fe5: sipush 7857
      // 0fe8: ldc2_w 2215328632736223700
      // 0feb: lload 1
      // 0fec: lxor
      // 0fed: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff2: iastore
      // 0ff3: dup
      // 0ff4: bipush 2
      // 0ff5: sipush 7857
      // 0ff8: ldc2_w 2215328632736223700
      // 0ffb: lload 1
      // 0ffc: lxor
      // 0ffd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1002: iastore
      // 1003: dup
      // 1004: bipush 3
      // 1005: sipush 31464
      // 1008: ldc2_w 9105571782478230913
      // 100b: lload 1
      // 100c: lxor
      // 100d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1012: iastore
      // 1013: dup
      // 1014: bipush 4
      // 1015: sipush 12281
      // 1018: ldc2_w 7003431873548558470
      // 101b: lload 1
      // 101c: lxor
      // 101d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1022: iastore
      // 1023: dup
      // 1024: bipush 5
      // 1025: sipush 4072
      // 1028: ldc2_w 3262461344479674541
      // 102b: lload 1
      // 102c: lxor
      // 102d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1032: iastore
      // 1033: dup
      // 1034: sipush 29615
      // 1037: ldc2_w 9023126699873565906
      // 103a: lload 1
      // 103b: lxor
      // 103c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1041: sipush 19340
      // 1044: ldc2_w 834188388522542290
      // 1047: lload 1
      // 1048: lxor
      // 1049: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104e: iastore
      // 104f: dup
      // 1050: sipush 23878
      // 1053: ldc2_w 7253645104277770813
      // 1056: lload 1
      // 1057: lxor
      // 1058: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105d: sipush 8388
      // 1060: ldc2_w 1572505221305413513
      // 1063: lload 1
      // 1064: lxor
      // 1065: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106a: iastore
      // 106b: dup
      // 106c: sipush 13843
      // 106f: ldc2_w 3385872453960972635
      // 1072: lload 1
      // 1073: lxor
      // 1074: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1079: sipush 29220
      // 107c: ldc2_w 5363373963580341611
      // 107f: lload 1
      // 1080: lxor
      // 1081: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1086: iastore
      // 1087: dup
      // 1088: sipush 11449
      // 108b: ldc2_w 8790631144046339069
      // 108e: lload 1
      // 108f: lxor
      // 1090: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1095: sipush 7857
      // 1098: ldc2_w 2215328632736223700
      // 109b: lload 1
      // 109c: lxor
      // 109d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a2: iastore
      // 10a3: dup
      // 10a4: sipush 1789
      // 10a7: ldc2_w 3712823093791197575
      // 10aa: lload 1
      // 10ab: lxor
      // 10ac: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b1: sipush 11734
      // 10b4: ldc2_w 4344303182420943542
      // 10b7: lload 1
      // 10b8: lxor
      // 10b9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10be: iastore
      // 10bf: dup
      // 10c0: sipush 26023
      // 10c3: ldc2_w 5157972095525317345
      // 10c6: lload 1
      // 10c7: lxor
      // 10c8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10cd: sipush 27054
      // 10d0: ldc2_w 6707809605456619254
      // 10d3: lload 1
      // 10d4: lxor
      // 10d5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10da: iastore
      // 10db: dup
      // 10dc: sipush 21222
      // 10df: ldc2_w 1097154793405865367
      // 10e2: lload 1
      // 10e3: lxor
      // 10e4: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e9: sipush 15144
      // 10ec: ldc2_w 2835929831553053770
      // 10ef: lload 1
      // 10f0: lxor
      // 10f1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f6: iastore
      // 10f7: dup
      // 10f8: sipush 3682
      // 10fb: ldc2_w 2599603582827888902
      // 10fe: lload 1
      // 10ff: lxor
      // 1100: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1105: sipush 23151
      // 1108: ldc2_w 6651624531675567391
      // 110b: lload 1
      // 110c: lxor
      // 110d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1112: iastore
      // 1113: ldc2_w 5386215056665404136
      // 1116: lload 1
      // 1117: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111c: invokespecial a/bu.<init> (La/xr;La/N9;)V
      // 111f: putfield a/hu.v La/bu;
      // 1122: aload 0
      // 1123: new a/rR
      // 1126: dup
      // 1127: aload 0
      // 1128: getfield a/hu.v La/bu;
      // 112b: sipush 21222
      // 112e: ldc2_w 1097154793405865367
      // 1131: lload 1
      // 1132: lxor
      // 1133: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1138: newarray 10
      // 113a: dup
      // 113b: bipush 0
      // 113c: sipush 31157
      // 113f: ldc2_w 5449955842000975614
      // 1142: lload 1
      // 1143: lxor
      // 1144: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1149: iastore
      // 114a: dup
      // 114b: bipush 1
      // 114c: sipush 17586
      // 114f: ldc2_w 1173254359815769035
      // 1152: lload 1
      // 1153: lxor
      // 1154: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1159: iastore
      // 115a: dup
      // 115b: bipush 2
      // 115c: sipush 26029
      // 115f: ldc2_w 3553951888386484953
      // 1162: lload 1
      // 1163: lxor
      // 1164: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1169: iastore
      // 116a: dup
      // 116b: bipush 3
      // 116c: sipush 31464
      // 116f: ldc2_w 9105571782478230913
      // 1172: lload 1
      // 1173: lxor
      // 1174: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1179: iastore
      // 117a: dup
      // 117b: bipush 4
      // 117c: sipush 4072
      // 117f: ldc2_w 3262461344479674541
      // 1182: lload 1
      // 1183: lxor
      // 1184: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1189: iastore
      // 118a: dup
      // 118b: bipush 5
      // 118c: sipush 19340
      // 118f: ldc2_w 834188388522542290
      // 1192: lload 1
      // 1193: lxor
      // 1194: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1199: iastore
      // 119a: dup
      // 119b: sipush 29615
      // 119e: ldc2_w 9023126699873565906
      // 11a1: lload 1
      // 11a2: lxor
      // 11a3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a8: sipush 161
      // 11ab: ldc2_w 3086081313664307183
      // 11ae: lload 1
      // 11af: lxor
      // 11b0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b5: iastore
      // 11b6: dup
      // 11b7: sipush 23878
      // 11ba: ldc2_w 7253645104277770813
      // 11bd: lload 1
      // 11be: lxor
      // 11bf: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c4: sipush 28955
      // 11c7: ldc2_w 910498964516273782
      // 11ca: lload 1
      // 11cb: lxor
      // 11cc: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d1: iastore
      // 11d2: dup
      // 11d3: sipush 13843
      // 11d6: ldc2_w 3385872453960972635
      // 11d9: lload 1
      // 11da: lxor
      // 11db: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e0: sipush 11734
      // 11e3: ldc2_w 4344303182420943542
      // 11e6: lload 1
      // 11e7: lxor
      // 11e8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11ed: iastore
      // 11ee: dup
      // 11ef: sipush 11449
      // 11f2: ldc2_w 8790631144046339069
      // 11f5: lload 1
      // 11f6: lxor
      // 11f7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11fc: sipush 26029
      // 11ff: ldc2_w 3553951888386484953
      // 1202: lload 1
      // 1203: lxor
      // 1204: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1209: iastore
      // 120a: dup
      // 120b: sipush 1789
      // 120e: ldc2_w 3712823093791197575
      // 1211: lload 1
      // 1212: lxor
      // 1213: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1218: sipush 30660
      // 121b: ldc2_w 1551841574958332090
      // 121e: lload 1
      // 121f: lxor
      // 1220: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1225: iastore
      // 1226: dup
      // 1227: sipush 26023
      // 122a: ldc2_w 5157972095525317345
      // 122d: lload 1
      // 122e: lxor
      // 122f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1234: sipush 19870
      // 1237: ldc2_w 5342869584964141762
      // 123a: lload 1
      // 123b: lxor
      // 123c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1241: iastore
      // 1242: ldc2_w 5386215056665404136
      // 1245: lload 1
      // 1246: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124b: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 124e: putfield a/hu.L La/rR;
      // 1251: aload 0
      // 1252: new a/rR
      // 1255: dup
      // 1256: aload 0
      // 1257: getfield a/hu.v La/bu;
      // 125a: sipush 4116
      // 125d: ldc2_w 1994883011242925944
      // 1260: lload 1
      // 1261: lxor
      // 1262: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1267: newarray 10
      // 1269: dup
      // 126a: bipush 0
      // 126b: sipush 6962
      // 126e: ldc2_w 941083613904671829
      // 1271: lload 1
      // 1272: lxor
      // 1273: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1278: iastore
      // 1279: dup
      // 127a: bipush 1
      // 127b: sipush 15144
      // 127e: ldc2_w 2835929831553053770
      // 1281: lload 1
      // 1282: lxor
      // 1283: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1288: iastore
      // 1289: dup
      // 128a: bipush 2
      // 128b: sipush 19340
      // 128e: ldc2_w 834188388522542290
      // 1291: lload 1
      // 1292: lxor
      // 1293: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1298: iastore
      // 1299: dup
      // 129a: bipush 3
      // 129b: sipush 30327
      // 129e: ldc2_w 5205858516266416445
      // 12a1: lload 1
      // 12a2: lxor
      // 12a3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a8: iastore
      // 12a9: dup
      // 12aa: bipush 4
      // 12ab: sipush 17586
      // 12ae: ldc2_w 1173254359815769035
      // 12b1: lload 1
      // 12b2: lxor
      // 12b3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b8: iastore
      // 12b9: dup
      // 12ba: bipush 5
      // 12bb: sipush 26029
      // 12be: ldc2_w 3553951888386484953
      // 12c1: lload 1
      // 12c2: lxor
      // 12c3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c8: iastore
      // 12c9: dup
      // 12ca: sipush 29615
      // 12cd: ldc2_w 9023126699873565906
      // 12d0: lload 1
      // 12d1: lxor
      // 12d2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d7: sipush 23151
      // 12da: ldc2_w 6651624531675567391
      // 12dd: lload 1
      // 12de: lxor
      // 12df: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e4: iastore
      // 12e5: dup
      // 12e6: sipush 23878
      // 12e9: ldc2_w 7253645104277770813
      // 12ec: lload 1
      // 12ed: lxor
      // 12ee: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f3: sipush 23151
      // 12f6: ldc2_w 6651624531675567391
      // 12f9: lload 1
      // 12fa: lxor
      // 12fb: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1300: iastore
      // 1301: dup
      // 1302: sipush 13843
      // 1305: ldc2_w 3385872453960972635
      // 1308: lload 1
      // 1309: lxor
      // 130a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130f: sipush 19340
      // 1312: ldc2_w 834188388522542290
      // 1315: lload 1
      // 1316: lxor
      // 1317: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131c: iastore
      // 131d: dup
      // 131e: sipush 11449
      // 1321: ldc2_w 8790631144046339069
      // 1324: lload 1
      // 1325: lxor
      // 1326: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132b: sipush 161
      // 132e: ldc2_w 3086081313664307183
      // 1331: lload 1
      // 1332: lxor
      // 1333: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1338: iastore
      // 1339: dup
      // 133a: sipush 1789
      // 133d: ldc2_w 3712823093791197575
      // 1340: lload 1
      // 1341: lxor
      // 1342: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1347: sipush 28955
      // 134a: ldc2_w 910498964516273782
      // 134d: lload 1
      // 134e: lxor
      // 134f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1354: iastore
      // 1355: dup
      // 1356: sipush 26023
      // 1359: ldc2_w 5157972095525317345
      // 135c: lload 1
      // 135d: lxor
      // 135e: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1363: sipush 11734
      // 1366: ldc2_w 4344303182420943542
      // 1369: lload 1
      // 136a: lxor
      // 136b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1370: iastore
      // 1371: dup
      // 1372: sipush 21222
      // 1375: ldc2_w 1097154793405865367
      // 1378: lload 1
      // 1379: lxor
      // 137a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137f: sipush 26029
      // 1382: ldc2_w 3553951888386484953
      // 1385: lload 1
      // 1386: lxor
      // 1387: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138c: iastore
      // 138d: dup
      // 138e: sipush 3682
      // 1391: ldc2_w 2599603582827888902
      // 1394: lload 1
      // 1395: lxor
      // 1396: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139b: sipush 30660
      // 139e: ldc2_w 1551841574958332090
      // 13a1: lload 1
      // 13a2: lxor
      // 13a3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a8: iastore
      // 13a9: dup
      // 13aa: sipush 5970
      // 13ad: ldc2_w 4257277069556291611
      // 13b0: lload 1
      // 13b1: lxor
      // 13b2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b7: sipush 19870
      // 13ba: ldc2_w 5342869584964141762
      // 13bd: lload 1
      // 13be: lxor
      // 13bf: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c4: iastore
      // 13c5: ldc2_w 5386215056665404136
      // 13c8: lload 1
      // 13c9: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13ce: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 13d1: putfield a/hu.O La/rR;
      // 13d4: aload 0
      // 13d5: new a/rR
      // 13d8: dup
      // 13d9: aload 0
      // 13da: getfield a/hu.v La/bu;
      // 13dd: sipush 5970
      // 13e0: ldc2_w 4257277069556291611
      // 13e3: lload 1
      // 13e4: lxor
      // 13e5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13ea: newarray 10
      // 13ec: dup
      // 13ed: bipush 0
      // 13ee: sipush 161
      // 13f1: ldc2_w 3086081313664307183
      // 13f4: lload 1
      // 13f5: lxor
      // 13f6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13fb: iastore
      // 13fc: dup
      // 13fd: bipush 1
      // 13fe: sipush 11734
      // 1401: ldc2_w 4344303182420943542
      // 1404: lload 1
      // 1405: lxor
      // 1406: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140b: iastore
      // 140c: dup
      // 140d: bipush 2
      // 140e: sipush 11143
      // 1411: ldc2_w 2226850590808712425
      // 1414: lload 1
      // 1415: lxor
      // 1416: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141b: iastore
      // 141c: dup
      // 141d: bipush 3
      // 141e: sipush 21925
      // 1421: ldc2_w 873533922398821118
      // 1424: lload 1
      // 1425: lxor
      // 1426: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142b: iastore
      // 142c: dup
      // 142d: bipush 4
      // 142e: sipush 30660
      // 1431: ldc2_w 1551841574958332090
      // 1434: lload 1
      // 1435: lxor
      // 1436: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143b: iastore
      // 143c: dup
      // 143d: bipush 5
      // 143e: sipush 31464
      // 1441: ldc2_w 9105571782478230913
      // 1444: lload 1
      // 1445: lxor
      // 1446: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144b: iastore
      // 144c: dup
      // 144d: sipush 29615
      // 1450: ldc2_w 9023126699873565906
      // 1453: lload 1
      // 1454: lxor
      // 1455: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145a: sipush 7857
      // 145d: ldc2_w 2215328632736223700
      // 1460: lload 1
      // 1461: lxor
      // 1462: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1467: iastore
      // 1468: dup
      // 1469: sipush 23878
      // 146c: ldc2_w 7253645104277770813
      // 146f: lload 1
      // 1470: lxor
      // 1471: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1476: sipush 26029
      // 1479: ldc2_w 3553951888386484953
      // 147c: lload 1
      // 147d: lxor
      // 147e: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1483: iastore
      // 1484: dup
      // 1485: sipush 13843
      // 1488: ldc2_w 3385872453960972635
      // 148b: lload 1
      // 148c: lxor
      // 148d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1492: sipush 19340
      // 1495: ldc2_w 834188388522542290
      // 1498: lload 1
      // 1499: lxor
      // 149a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149f: iastore
      // 14a0: dup
      // 14a1: sipush 11449
      // 14a4: ldc2_w 8790631144046339069
      // 14a7: lload 1
      // 14a8: lxor
      // 14a9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14ae: sipush 21336
      // 14b1: ldc2_w 3824571297212652549
      // 14b4: lload 1
      // 14b5: lxor
      // 14b6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14bb: iastore
      // 14bc: dup
      // 14bd: sipush 1789
      // 14c0: ldc2_w 3712823093791197575
      // 14c3: lload 1
      // 14c4: lxor
      // 14c5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14ca: sipush 27054
      // 14cd: ldc2_w 6707809605456619254
      // 14d0: lload 1
      // 14d1: lxor
      // 14d2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d7: iastore
      // 14d8: dup
      // 14d9: sipush 26023
      // 14dc: ldc2_w 5157972095525317345
      // 14df: lload 1
      // 14e0: lxor
      // 14e1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e6: sipush 21925
      // 14e9: ldc2_w 873533922398821118
      // 14ec: lload 1
      // 14ed: lxor
      // 14ee: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f3: iastore
      // 14f4: dup
      // 14f5: sipush 21222
      // 14f8: ldc2_w 1097154793405865367
      // 14fb: lload 1
      // 14fc: lxor
      // 14fd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1502: sipush 23151
      // 1505: ldc2_w 6651624531675567391
      // 1508: lload 1
      // 1509: lxor
      // 150a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150f: iastore
      // 1510: dup
      // 1511: sipush 3682
      // 1514: ldc2_w 2599603582827888902
      // 1517: lload 1
      // 1518: lxor
      // 1519: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151e: sipush 26029
      // 1521: ldc2_w 3553951888386484953
      // 1524: lload 1
      // 1525: lxor
      // 1526: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152b: iastore
      // 152c: ldc2_w 5386215056665404136
      // 152f: lload 1
      // 1530: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1535: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 1538: putfield a/hu.M La/rR;
      // 153b: aload 0
      // 153c: new a/bu
      // 153f: dup
      // 1540: aload 0
      // 1541: sipush 5970
      // 1544: ldc2_w 4257277069556291611
      // 1547: lload 1
      // 1548: lxor
      // 1549: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154e: newarray 10
      // 1550: dup
      // 1551: bipush 0
      // 1552: sipush 23282
      // 1555: ldc2_w 1719817431234565508
      // 1558: lload 1
      // 1559: lxor
      // 155a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155f: iastore
      // 1560: dup
      // 1561: bipush 1
      // 1562: sipush 31464
      // 1565: ldc2_w 9105571782478230913
      // 1568: lload 1
      // 1569: lxor
      // 156a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156f: iastore
      // 1570: dup
      // 1571: bipush 2
      // 1572: sipush 17586
      // 1575: ldc2_w 1173254359815769035
      // 1578: lload 1
      // 1579: lxor
      // 157a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157f: iastore
      // 1580: dup
      // 1581: bipush 3
      // 1582: sipush 24088
      // 1585: ldc2_w 3527302483016798548
      // 1588: lload 1
      // 1589: lxor
      // 158a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158f: iastore
      // 1590: dup
      // 1591: bipush 4
      // 1592: sipush 26029
      // 1595: ldc2_w 3553951888386484953
      // 1598: lload 1
      // 1599: lxor
      // 159a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159f: iastore
      // 15a0: dup
      // 15a1: bipush 5
      // 15a2: sipush 7857
      // 15a5: ldc2_w 2215328632736223700
      // 15a8: lload 1
      // 15a9: lxor
      // 15aa: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15af: iastore
      // 15b0: dup
      // 15b1: sipush 29615
      // 15b4: ldc2_w 9023126699873565906
      // 15b7: lload 1
      // 15b8: lxor
      // 15b9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15be: sipush 19340
      // 15c1: ldc2_w 834188388522542290
      // 15c4: lload 1
      // 15c5: lxor
      // 15c6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15cb: iastore
      // 15cc: dup
      // 15cd: sipush 23878
      // 15d0: ldc2_w 7253645104277770813
      // 15d3: lload 1
      // 15d4: lxor
      // 15d5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15da: sipush 8388
      // 15dd: ldc2_w 1572505221305413513
      // 15e0: lload 1
      // 15e1: lxor
      // 15e2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e7: iastore
      // 15e8: dup
      // 15e9: sipush 13843
      // 15ec: ldc2_w 3385872453960972635
      // 15ef: lload 1
      // 15f0: lxor
      // 15f1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f6: sipush 29220
      // 15f9: ldc2_w 5363373963580341611
      // 15fc: lload 1
      // 15fd: lxor
      // 15fe: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1603: iastore
      // 1604: dup
      // 1605: sipush 11449
      // 1608: ldc2_w 8790631144046339069
      // 160b: lload 1
      // 160c: lxor
      // 160d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1612: sipush 7857
      // 1615: ldc2_w 2215328632736223700
      // 1618: lload 1
      // 1619: lxor
      // 161a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161f: iastore
      // 1620: dup
      // 1621: sipush 1789
      // 1624: ldc2_w 3712823093791197575
      // 1627: lload 1
      // 1628: lxor
      // 1629: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162e: sipush 11734
      // 1631: ldc2_w 4344303182420943542
      // 1634: lload 1
      // 1635: lxor
      // 1636: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163b: iastore
      // 163c: dup
      // 163d: sipush 26023
      // 1640: ldc2_w 5157972095525317345
      // 1643: lload 1
      // 1644: lxor
      // 1645: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164a: sipush 27054
      // 164d: ldc2_w 6707809605456619254
      // 1650: lload 1
      // 1651: lxor
      // 1652: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1657: iastore
      // 1658: dup
      // 1659: sipush 21222
      // 165c: ldc2_w 1097154793405865367
      // 165f: lload 1
      // 1660: lxor
      // 1661: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1666: sipush 15144
      // 1669: ldc2_w 2835929831553053770
      // 166c: lload 1
      // 166d: lxor
      // 166e: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1673: iastore
      // 1674: dup
      // 1675: sipush 3682
      // 1678: ldc2_w 2599603582827888902
      // 167b: lload 1
      // 167c: lxor
      // 167d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1682: sipush 23151
      // 1685: ldc2_w 6651624531675567391
      // 1688: lload 1
      // 1689: lxor
      // 168a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168f: iastore
      // 1690: ldc2_w 5386215056665404136
      // 1693: lload 1
      // 1694: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1699: invokespecial a/bu.<init> (La/xr;La/N9;)V
      // 169c: putfield a/hu.q La/bu;
      // 169f: aload 0
      // 16a0: new a/rR
      // 16a3: dup
      // 16a4: aload 0
      // 16a5: getfield a/hu.q La/bu;
      // 16a8: sipush 21222
      // 16ab: ldc2_w 1097154793405865367
      // 16ae: lload 1
      // 16af: lxor
      // 16b0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b5: newarray 10
      // 16b7: dup
      // 16b8: bipush 0
      // 16b9: sipush 3762
      // 16bc: ldc2_w 3293426112240091584
      // 16bf: lload 1
      // 16c0: lxor
      // 16c1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c6: iastore
      // 16c7: dup
      // 16c8: bipush 1
      // 16c9: sipush 24088
      // 16cc: ldc2_w 3527302483016798548
      // 16cf: lload 1
      // 16d0: lxor
      // 16d1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d6: iastore
      // 16d7: dup
      // 16d8: bipush 2
      // 16d9: sipush 15144
      // 16dc: ldc2_w 2835929831553053770
      // 16df: lload 1
      // 16e0: lxor
      // 16e1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e6: iastore
      // 16e7: dup
      // 16e8: bipush 3
      // 16e9: sipush 27054
      // 16ec: ldc2_w 6707809605456619254
      // 16ef: lload 1
      // 16f0: lxor
      // 16f1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f6: iastore
      // 16f7: dup
      // 16f8: bipush 4
      // 16f9: sipush 17586
      // 16fc: ldc2_w 1173254359815769035
      // 16ff: lload 1
      // 1700: lxor
      // 1701: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1706: iastore
      // 1707: dup
      // 1708: bipush 5
      // 1709: sipush 26029
      // 170c: ldc2_w 3553951888386484953
      // 170f: lload 1
      // 1710: lxor
      // 1711: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1716: iastore
      // 1717: dup
      // 1718: sipush 29615
      // 171b: ldc2_w 9023126699873565906
      // 171e: lload 1
      // 171f: lxor
      // 1720: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1725: sipush 19340
      // 1728: ldc2_w 834188388522542290
      // 172b: lload 1
      // 172c: lxor
      // 172d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1732: iastore
      // 1733: dup
      // 1734: sipush 23878
      // 1737: ldc2_w 7253645104277770813
      // 173a: lload 1
      // 173b: lxor
      // 173c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1741: sipush 6155
      // 1744: ldc2_w 1956866006575028087
      // 1747: lload 1
      // 1748: lxor
      // 1749: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174e: iastore
      // 174f: dup
      // 1750: sipush 13843
      // 1753: ldc2_w 3385872453960972635
      // 1756: lload 1
      // 1757: lxor
      // 1758: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175d: sipush 31464
      // 1760: ldc2_w 9105571782478230913
      // 1763: lload 1
      // 1764: lxor
      // 1765: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176a: iastore
      // 176b: dup
      // 176c: sipush 11449
      // 176f: ldc2_w 8790631144046339069
      // 1772: lload 1
      // 1773: lxor
      // 1774: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1779: sipush 30660
      // 177c: ldc2_w 1551841574958332090
      // 177f: lload 1
      // 1780: lxor
      // 1781: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1786: iastore
      // 1787: dup
      // 1788: sipush 1789
      // 178b: ldc2_w 3712823093791197575
      // 178e: lload 1
      // 178f: lxor
      // 1790: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1795: sipush 30660
      // 1798: ldc2_w 1551841574958332090
      // 179b: lload 1
      // 179c: lxor
      // 179d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a2: iastore
      // 17a3: dup
      // 17a4: sipush 26023
      // 17a7: ldc2_w 5157972095525317345
      // 17aa: lload 1
      // 17ab: lxor
      // 17ac: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b1: sipush 23151
      // 17b4: ldc2_w 6651624531675567391
      // 17b7: lload 1
      // 17b8: lxor
      // 17b9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17be: iastore
      // 17bf: ldc2_w 5386215056665404136
      // 17c2: lload 1
      // 17c3: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c8: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 17cb: putfield a/hu.V La/rR;
      // 17ce: aload 0
      // 17cf: new a/rR
      // 17d2: dup
      // 17d3: aload 0
      // 17d4: getfield a/hu.q La/bu;
      // 17d7: sipush 5970
      // 17da: ldc2_w 4257277069556291611
      // 17dd: lload 1
      // 17de: lxor
      // 17df: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e4: newarray 10
      // 17e6: dup
      // 17e7: bipush 0
      // 17e8: sipush 3762
      // 17eb: ldc2_w 3293426112240091584
      // 17ee: lload 1
      // 17ef: lxor
      // 17f0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f5: iastore
      // 17f6: dup
      // 17f7: bipush 1
      // 17f8: sipush 24088
      // 17fb: ldc2_w 3527302483016798548
      // 17fe: lload 1
      // 17ff: lxor
      // 1800: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1805: iastore
      // 1806: dup
      // 1807: bipush 2
      // 1808: sipush 15144
      // 180b: ldc2_w 2835929831553053770
      // 180e: lload 1
      // 180f: lxor
      // 1810: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1815: iastore
      // 1816: dup
      // 1817: bipush 3
      // 1818: sipush 27054
      // 181b: ldc2_w 6707809605456619254
      // 181e: lload 1
      // 181f: lxor
      // 1820: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1825: iastore
      // 1826: dup
      // 1827: bipush 4
      // 1828: sipush 17586
      // 182b: ldc2_w 1173254359815769035
      // 182e: lload 1
      // 182f: lxor
      // 1830: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1835: iastore
      // 1836: dup
      // 1837: bipush 5
      // 1838: sipush 26029
      // 183b: ldc2_w 3553951888386484953
      // 183e: lload 1
      // 183f: lxor
      // 1840: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1845: iastore
      // 1846: dup
      // 1847: sipush 29615
      // 184a: ldc2_w 9023126699873565906
      // 184d: lload 1
      // 184e: lxor
      // 184f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1854: sipush 19340
      // 1857: ldc2_w 834188388522542290
      // 185a: lload 1
      // 185b: lxor
      // 185c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1861: iastore
      // 1862: dup
      // 1863: sipush 23878
      // 1866: ldc2_w 7253645104277770813
      // 1869: lload 1
      // 186a: lxor
      // 186b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1870: sipush 25189
      // 1873: ldc2_w 7845943657138285860
      // 1876: lload 1
      // 1877: lxor
      // 1878: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187d: iastore
      // 187e: dup
      // 187f: sipush 13843
      // 1882: ldc2_w 3385872453960972635
      // 1885: lload 1
      // 1886: lxor
      // 1887: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188c: sipush 17586
      // 188f: ldc2_w 1173254359815769035
      // 1892: lload 1
      // 1893: lxor
      // 1894: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1899: iastore
      // 189a: dup
      // 189b: sipush 11449
      // 189e: ldc2_w 8790631144046339069
      // 18a1: lload 1
      // 18a2: lxor
      // 18a3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a8: sipush 11734
      // 18ab: ldc2_w 4344303182420943542
      // 18ae: lload 1
      // 18af: lxor
      // 18b0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b5: iastore
      // 18b6: dup
      // 18b7: sipush 1789
      // 18ba: ldc2_w 3712823093791197575
      // 18bd: lload 1
      // 18be: lxor
      // 18bf: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c4: sipush 26029
      // 18c7: ldc2_w 3553951888386484953
      // 18ca: lload 1
      // 18cb: lxor
      // 18cc: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d1: iastore
      // 18d2: dup
      // 18d3: sipush 26023
      // 18d6: ldc2_w 5157972095525317345
      // 18d9: lload 1
      // 18da: lxor
      // 18db: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e0: sipush 15144
      // 18e3: ldc2_w 2835929831553053770
      // 18e6: lload 1
      // 18e7: lxor
      // 18e8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18ed: iastore
      // 18ee: dup
      // 18ef: sipush 21222
      // 18f2: ldc2_w 1097154793405865367
      // 18f5: lload 1
      // 18f6: lxor
      // 18f7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18fc: sipush 19870
      // 18ff: ldc2_w 5342869584964141762
      // 1902: lload 1
      // 1903: lxor
      // 1904: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1909: iastore
      // 190a: dup
      // 190b: sipush 3682
      // 190e: ldc2_w 2599603582827888902
      // 1911: lload 1
      // 1912: lxor
      // 1913: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1918: sipush 23151
      // 191b: ldc2_w 6651624531675567391
      // 191e: lload 1
      // 191f: lxor
      // 1920: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1925: iastore
      // 1926: ldc2_w 5386215056665404136
      // 1929: lload 1
      // 192a: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192f: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 1932: putfield a/hu.R La/rR;
      // 1935: aload 0
      // 1936: new a/rR
      // 1939: dup
      // 193a: aload 0
      // 193b: getfield a/hu.q La/bu;
      // 193e: sipush 21222
      // 1941: ldc2_w 1097154793405865367
      // 1944: lload 1
      // 1945: lxor
      // 1946: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194b: newarray 10
      // 194d: dup
      // 194e: bipush 0
      // 194f: sipush 3762
      // 1952: ldc2_w 3293426112240091584
      // 1955: lload 1
      // 1956: lxor
      // 1957: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195c: iastore
      // 195d: dup
      // 195e: bipush 1
      // 195f: sipush 24088
      // 1962: ldc2_w 3527302483016798548
      // 1965: lload 1
      // 1966: lxor
      // 1967: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196c: iastore
      // 196d: dup
      // 196e: bipush 2
      // 196f: sipush 15144
      // 1972: ldc2_w 2835929831553053770
      // 1975: lload 1
      // 1976: lxor
      // 1977: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197c: iastore
      // 197d: dup
      // 197e: bipush 3
      // 197f: sipush 27054
      // 1982: ldc2_w 6707809605456619254
      // 1985: lload 1
      // 1986: lxor
      // 1987: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198c: iastore
      // 198d: dup
      // 198e: bipush 4
      // 198f: sipush 17586
      // 1992: ldc2_w 1173254359815769035
      // 1995: lload 1
      // 1996: lxor
      // 1997: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199c: iastore
      // 199d: dup
      // 199e: bipush 5
      // 199f: sipush 26029
      // 19a2: ldc2_w 3553951888386484953
      // 19a5: lload 1
      // 19a6: lxor
      // 19a7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19ac: iastore
      // 19ad: dup
      // 19ae: sipush 29615
      // 19b1: ldc2_w 9023126699873565906
      // 19b4: lload 1
      // 19b5: lxor
      // 19b6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19bb: sipush 19340
      // 19be: ldc2_w 834188388522542290
      // 19c1: lload 1
      // 19c2: lxor
      // 19c3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c8: iastore
      // 19c9: dup
      // 19ca: sipush 23878
      // 19cd: ldc2_w 7253645104277770813
      // 19d0: lload 1
      // 19d1: lxor
      // 19d2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d7: sipush 17011
      // 19da: ldc2_w 4381083147393879347
      // 19dd: lload 1
      // 19de: lxor
      // 19df: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e4: iastore
      // 19e5: dup
      // 19e6: sipush 13843
      // 19e9: ldc2_w 3385872453960972635
      // 19ec: lload 1
      // 19ed: lxor
      // 19ee: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f3: sipush 31464
      // 19f6: ldc2_w 9105571782478230913
      // 19f9: lload 1
      // 19fa: lxor
      // 19fb: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a00: iastore
      // 1a01: dup
      // 1a02: sipush 11449
      // 1a05: ldc2_w 8790631144046339069
      // 1a08: lload 1
      // 1a09: lxor
      // 1a0a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0f: sipush 4072
      // 1a12: ldc2_w 3262461344479674541
      // 1a15: lload 1
      // 1a16: lxor
      // 1a17: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1c: iastore
      // 1a1d: dup
      // 1a1e: sipush 1789
      // 1a21: ldc2_w 3712823093791197575
      // 1a24: lload 1
      // 1a25: lxor
      // 1a26: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2b: sipush 26029
      // 1a2e: ldc2_w 3553951888386484953
      // 1a31: lload 1
      // 1a32: lxor
      // 1a33: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a38: iastore
      // 1a39: dup
      // 1a3a: sipush 26023
      // 1a3d: ldc2_w 5157972095525317345
      // 1a40: lload 1
      // 1a41: lxor
      // 1a42: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a47: sipush 19870
      // 1a4a: ldc2_w 5342869584964141762
      // 1a4d: lload 1
      // 1a4e: lxor
      // 1a4f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a54: iastore
      // 1a55: ldc2_w 5386215056665404136
      // 1a58: lload 1
      // 1a59: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5e: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 1a61: putfield a/hu.xJ La/rR;
      // 1a64: aload 0
      // 1a65: new a/rR
      // 1a68: dup
      // 1a69: aload 0
      // 1a6a: getfield a/hu.q La/bu;
      // 1a6d: sipush 25105
      // 1a70: ldc2_w 300798851958533458
      // 1a73: lload 1
      // 1a74: lxor
      // 1a75: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7a: newarray 10
      // 1a7c: dup
      // 1a7d: bipush 0
      // 1a7e: sipush 3762
      // 1a81: ldc2_w 3293426112240091584
      // 1a84: lload 1
      // 1a85: lxor
      // 1a86: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8b: iastore
      // 1a8c: dup
      // 1a8d: bipush 1
      // 1a8e: sipush 24088
      // 1a91: ldc2_w 3527302483016798548
      // 1a94: lload 1
      // 1a95: lxor
      // 1a96: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9b: iastore
      // 1a9c: dup
      // 1a9d: bipush 2
      // 1a9e: sipush 15144
      // 1aa1: ldc2_w 2835929831553053770
      // 1aa4: lload 1
      // 1aa5: lxor
      // 1aa6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aab: iastore
      // 1aac: dup
      // 1aad: bipush 3
      // 1aae: sipush 27054
      // 1ab1: ldc2_w 6707809605456619254
      // 1ab4: lload 1
      // 1ab5: lxor
      // 1ab6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1abb: iastore
      // 1abc: dup
      // 1abd: bipush 4
      // 1abe: sipush 17586
      // 1ac1: ldc2_w 1173254359815769035
      // 1ac4: lload 1
      // 1ac5: lxor
      // 1ac6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1acb: iastore
      // 1acc: dup
      // 1acd: bipush 5
      // 1ace: sipush 26029
      // 1ad1: ldc2_w 3553951888386484953
      // 1ad4: lload 1
      // 1ad5: lxor
      // 1ad6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1adb: iastore
      // 1adc: dup
      // 1add: sipush 29615
      // 1ae0: ldc2_w 9023126699873565906
      // 1ae3: lload 1
      // 1ae4: lxor
      // 1ae5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aea: sipush 19340
      // 1aed: ldc2_w 834188388522542290
      // 1af0: lload 1
      // 1af1: lxor
      // 1af2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af7: iastore
      // 1af8: dup
      // 1af9: sipush 23878
      // 1afc: ldc2_w 7253645104277770813
      // 1aff: lload 1
      // 1b00: lxor
      // 1b01: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b06: sipush 3762
      // 1b09: ldc2_w 3293426112240091584
      // 1b0c: lload 1
      // 1b0d: lxor
      // 1b0e: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b13: iastore
      // 1b14: dup
      // 1b15: sipush 13843
      // 1b18: ldc2_w 3385872453960972635
      // 1b1b: lload 1
      // 1b1c: lxor
      // 1b1d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b22: sipush 15144
      // 1b25: ldc2_w 2835929831553053770
      // 1b28: lload 1
      // 1b29: lxor
      // 1b2a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2f: iastore
      // 1b30: dup
      // 1b31: sipush 11449
      // 1b34: ldc2_w 8790631144046339069
      // 1b37: lload 1
      // 1b38: lxor
      // 1b39: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3e: sipush 19340
      // 1b41: ldc2_w 834188388522542290
      // 1b44: lload 1
      // 1b45: lxor
      // 1b46: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4b: iastore
      // 1b4c: dup
      // 1b4d: sipush 1789
      // 1b50: ldc2_w 3712823093791197575
      // 1b53: lload 1
      // 1b54: lxor
      // 1b55: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5a: sipush 26129
      // 1b5d: ldc2_w 2224234979891079524
      // 1b60: lload 1
      // 1b61: lxor
      // 1b62: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b67: iastore
      // 1b68: dup
      // 1b69: sipush 26023
      // 1b6c: ldc2_w 5157972095525317345
      // 1b6f: lload 1
      // 1b70: lxor
      // 1b71: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b76: sipush 31464
      // 1b79: ldc2_w 9105571782478230913
      // 1b7c: lload 1
      // 1b7d: lxor
      // 1b7e: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b83: iastore
      // 1b84: dup
      // 1b85: sipush 21222
      // 1b88: ldc2_w 1097154793405865367
      // 1b8b: lload 1
      // 1b8c: lxor
      // 1b8d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b92: sipush 11143
      // 1b95: ldc2_w 2226850590808712425
      // 1b98: lload 1
      // 1b99: lxor
      // 1b9a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9f: iastore
      // 1ba0: dup
      // 1ba1: sipush 3682
      // 1ba4: ldc2_w 2599603582827888902
      // 1ba7: lload 1
      // 1ba8: lxor
      // 1ba9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bae: sipush 31464
      // 1bb1: ldc2_w 9105571782478230913
      // 1bb4: lload 1
      // 1bb5: lxor
      // 1bb6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bbb: iastore
      // 1bbc: dup
      // 1bbd: sipush 5970
      // 1bc0: ldc2_w 4257277069556291611
      // 1bc3: lload 1
      // 1bc4: lxor
      // 1bc5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bca: sipush 24088
      // 1bcd: ldc2_w 3527302483016798548
      // 1bd0: lload 1
      // 1bd1: lxor
      // 1bd2: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd7: iastore
      // 1bd8: dup
      // 1bd9: sipush 4116
      // 1bdc: ldc2_w 1994883011242925944
      // 1bdf: lload 1
      // 1be0: lxor
      // 1be1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be6: sipush 26029
      // 1be9: ldc2_w 3553951888386484953
      // 1bec: lload 1
      // 1bed: lxor
      // 1bee: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf3: iastore
      // 1bf4: dup
      // 1bf5: sipush 28923
      // 1bf8: ldc2_w 738288283455291324
      // 1bfb: lload 1
      // 1bfc: lxor
      // 1bfd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c02: sipush 19340
      // 1c05: ldc2_w 834188388522542290
      // 1c08: lload 1
      // 1c09: lxor
      // 1c0a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0f: iastore
      // 1c10: dup
      // 1c11: sipush 6126
      // 1c14: ldc2_w 378876107832563855
      // 1c17: lload 1
      // 1c18: lxor
      // 1c19: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1e: sipush 23282
      // 1c21: ldc2_w 1719817431234565508
      // 1c24: lload 1
      // 1c25: lxor
      // 1c26: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2b: iastore
      // 1c2c: dup
      // 1c2d: sipush 3592
      // 1c30: ldc2_w 3659341716303413585
      // 1c33: lload 1
      // 1c34: lxor
      // 1c35: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3a: sipush 11734
      // 1c3d: ldc2_w 4344303182420943542
      // 1c40: lload 1
      // 1c41: lxor
      // 1c42: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c47: iastore
      // 1c48: dup
      // 1c49: sipush 30946
      // 1c4c: ldc2_w 3595548821411297161
      // 1c4f: lload 1
      // 1c50: lxor
      // 1c51: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c56: sipush 12281
      // 1c59: ldc2_w 7003431873548558470
      // 1c5c: lload 1
      // 1c5d: lxor
      // 1c5e: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c63: iastore
      // 1c64: dup
      // 1c65: sipush 28986
      // 1c68: ldc2_w 2407046702778056269
      // 1c6b: lload 1
      // 1c6c: lxor
      // 1c6d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c72: sipush 4072
      // 1c75: ldc2_w 3262461344479674541
      // 1c78: lload 1
      // 1c79: lxor
      // 1c7a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7f: iastore
      // 1c80: ldc2_w 5386215056665404136
      // 1c83: lload 1
      // 1c84: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c89: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 1c8c: putfield a/hu.b La/rR;
      // 1c8f: aload 0
      // 1c90: new a/rR
      // 1c93: dup
      // 1c94: aload 0
      // 1c95: getfield a/hu.q La/bu;
      // 1c98: sipush 25105
      // 1c9b: ldc2_w 300798851958533458
      // 1c9e: lload 1
      // 1c9f: lxor
      // 1ca0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca5: newarray 10
      // 1ca7: dup
      // 1ca8: bipush 0
      // 1ca9: sipush 3762
      // 1cac: ldc2_w 3293426112240091584
      // 1caf: lload 1
      // 1cb0: lxor
      // 1cb1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb6: iastore
      // 1cb7: dup
      // 1cb8: bipush 1
      // 1cb9: sipush 24088
      // 1cbc: ldc2_w 3527302483016798548
      // 1cbf: lload 1
      // 1cc0: lxor
      // 1cc1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc6: iastore
      // 1cc7: dup
      // 1cc8: bipush 2
      // 1cc9: sipush 15144
      // 1ccc: ldc2_w 2835929831553053770
      // 1ccf: lload 1
      // 1cd0: lxor
      // 1cd1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd6: iastore
      // 1cd7: dup
      // 1cd8: bipush 3
      // 1cd9: sipush 27054
      // 1cdc: ldc2_w 6707809605456619254
      // 1cdf: lload 1
      // 1ce0: lxor
      // 1ce1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce6: iastore
      // 1ce7: dup
      // 1ce8: bipush 4
      // 1ce9: sipush 17586
      // 1cec: ldc2_w 1173254359815769035
      // 1cef: lload 1
      // 1cf0: lxor
      // 1cf1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf6: iastore
      // 1cf7: dup
      // 1cf8: bipush 5
      // 1cf9: sipush 26029
      // 1cfc: ldc2_w 3553951888386484953
      // 1cff: lload 1
      // 1d00: lxor
      // 1d01: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d06: iastore
      // 1d07: dup
      // 1d08: sipush 29615
      // 1d0b: ldc2_w 9023126699873565906
      // 1d0e: lload 1
      // 1d0f: lxor
      // 1d10: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d15: sipush 19340
      // 1d18: ldc2_w 834188388522542290
      // 1d1b: lload 1
      // 1d1c: lxor
      // 1d1d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d22: iastore
      // 1d23: dup
      // 1d24: sipush 23878
      // 1d27: ldc2_w 7253645104277770813
      // 1d2a: lload 1
      // 1d2b: lxor
      // 1d2c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d31: sipush 6155
      // 1d34: ldc2_w 1956866006575028087
      // 1d37: lload 1
      // 1d38: lxor
      // 1d39: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3e: iastore
      // 1d3f: dup
      // 1d40: sipush 13843
      // 1d43: ldc2_w 3385872453960972635
      // 1d46: lload 1
      // 1d47: lxor
      // 1d48: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4d: sipush 28955
      // 1d50: ldc2_w 910498964516273782
      // 1d53: lload 1
      // 1d54: lxor
      // 1d55: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5a: iastore
      // 1d5b: dup
      // 1d5c: sipush 11449
      // 1d5f: ldc2_w 8790631144046339069
      // 1d62: lload 1
      // 1d63: lxor
      // 1d64: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d69: sipush 26029
      // 1d6c: ldc2_w 3553951888386484953
      // 1d6f: lload 1
      // 1d70: lxor
      // 1d71: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d76: iastore
      // 1d77: dup
      // 1d78: sipush 1789
      // 1d7b: ldc2_w 3712823093791197575
      // 1d7e: lload 1
      // 1d7f: lxor
      // 1d80: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d85: sipush 15144
      // 1d88: ldc2_w 2835929831553053770
      // 1d8b: lload 1
      // 1d8c: lxor
      // 1d8d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d92: iastore
      // 1d93: dup
      // 1d94: sipush 26023
      // 1d97: ldc2_w 5157972095525317345
      // 1d9a: lload 1
      // 1d9b: lxor
      // 1d9c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da1: sipush 19340
      // 1da4: ldc2_w 834188388522542290
      // 1da7: lload 1
      // 1da8: lxor
      // 1da9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dae: iastore
      // 1daf: dup
      // 1db0: sipush 21222
      // 1db3: ldc2_w 1097154793405865367
      // 1db6: lload 1
      // 1db7: lxor
      // 1db8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dbd: sipush 161
      // 1dc0: ldc2_w 3086081313664307183
      // 1dc3: lload 1
      // 1dc4: lxor
      // 1dc5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dca: iastore
      // 1dcb: dup
      // 1dcc: sipush 3682
      // 1dcf: ldc2_w 2599603582827888902
      // 1dd2: lload 1
      // 1dd3: lxor
      // 1dd4: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd9: sipush 28955
      // 1ddc: ldc2_w 910498964516273782
      // 1ddf: lload 1
      // 1de0: lxor
      // 1de1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de6: iastore
      // 1de7: dup
      // 1de8: sipush 5970
      // 1deb: ldc2_w 4257277069556291611
      // 1dee: lload 1
      // 1def: lxor
      // 1df0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df5: sipush 11734
      // 1df8: ldc2_w 4344303182420943542
      // 1dfb: lload 1
      // 1dfc: lxor
      // 1dfd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e02: iastore
      // 1e03: dup
      // 1e04: sipush 4116
      // 1e07: ldc2_w 1994883011242925944
      // 1e0a: lload 1
      // 1e0b: lxor
      // 1e0c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e11: sipush 26029
      // 1e14: ldc2_w 3553951888386484953
      // 1e17: lload 1
      // 1e18: lxor
      // 1e19: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1e: iastore
      // 1e1f: dup
      // 1e20: sipush 28923
      // 1e23: ldc2_w 738288283455291324
      // 1e26: lload 1
      // 1e27: lxor
      // 1e28: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2d: sipush 30660
      // 1e30: ldc2_w 1551841574958332090
      // 1e33: lload 1
      // 1e34: lxor
      // 1e35: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3a: iastore
      // 1e3b: dup
      // 1e3c: sipush 6126
      // 1e3f: ldc2_w 378876107832563855
      // 1e42: lload 1
      // 1e43: lxor
      // 1e44: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e49: sipush 19870
      // 1e4c: ldc2_w 5342869584964141762
      // 1e4f: lload 1
      // 1e50: lxor
      // 1e51: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e56: iastore
      // 1e57: dup
      // 1e58: sipush 3592
      // 1e5b: ldc2_w 3659341716303413585
      // 1e5e: lload 1
      // 1e5f: lxor
      // 1e60: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e65: sipush 11734
      // 1e68: ldc2_w 4344303182420943542
      // 1e6b: lload 1
      // 1e6c: lxor
      // 1e6d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e72: iastore
      // 1e73: dup
      // 1e74: sipush 30946
      // 1e77: ldc2_w 3595548821411297161
      // 1e7a: lload 1
      // 1e7b: lxor
      // 1e7c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e81: sipush 15144
      // 1e84: ldc2_w 2835929831553053770
      // 1e87: lload 1
      // 1e88: lxor
      // 1e89: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8e: iastore
      // 1e8f: dup
      // 1e90: sipush 28986
      // 1e93: ldc2_w 2407046702778056269
      // 1e96: lload 1
      // 1e97: lxor
      // 1e98: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9d: sipush 24088
      // 1ea0: ldc2_w 3527302483016798548
      // 1ea3: lload 1
      // 1ea4: lxor
      // 1ea5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eaa: iastore
      // 1eab: ldc2_w 5386215056665404136
      // 1eae: lload 1
      // 1eaf: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb4: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 1eb7: putfield a/hu.j La/rR;
      // 1eba: aload 0
      // 1ebb: new a/bv
      // 1ebe: dup
      // 1ebf: aload 0
      // 1ec0: sipush 23878
      // 1ec3: ldc2_w 7253645104277770813
      // 1ec6: lload 1
      // 1ec7: lxor
      // 1ec8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ecd: newarray 10
      // 1ecf: dup
      // 1ed0: bipush 0
      // 1ed1: sipush 23282
      // 1ed4: ldc2_w 1719817431234565508
      // 1ed7: lload 1
      // 1ed8: lxor
      // 1ed9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ede: iastore
      // 1edf: dup
      // 1ee0: bipush 1
      // 1ee1: sipush 31464
      // 1ee4: ldc2_w 9105571782478230913
      // 1ee7: lload 1
      // 1ee8: lxor
      // 1ee9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eee: iastore
      // 1eef: dup
      // 1ef0: bipush 2
      // 1ef1: sipush 17586
      // 1ef4: ldc2_w 1173254359815769035
      // 1ef7: lload 1
      // 1ef8: lxor
      // 1ef9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1efe: iastore
      // 1eff: dup
      // 1f00: bipush 3
      // 1f01: sipush 24088
      // 1f04: ldc2_w 3527302483016798548
      // 1f07: lload 1
      // 1f08: lxor
      // 1f09: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0e: iastore
      // 1f0f: dup
      // 1f10: bipush 4
      // 1f11: sipush 26029
      // 1f14: ldc2_w 3553951888386484953
      // 1f17: lload 1
      // 1f18: lxor
      // 1f19: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1e: iastore
      // 1f1f: dup
      // 1f20: bipush 5
      // 1f21: sipush 7857
      // 1f24: ldc2_w 2215328632736223700
      // 1f27: lload 1
      // 1f28: lxor
      // 1f29: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2e: iastore
      // 1f2f: dup
      // 1f30: sipush 29615
      // 1f33: ldc2_w 9023126699873565906
      // 1f36: lload 1
      // 1f37: lxor
      // 1f38: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3d: sipush 23151
      // 1f40: ldc2_w 6651624531675567391
      // 1f43: lload 1
      // 1f44: lxor
      // 1f45: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4a: iastore
      // 1f4b: ldc2_w 5386215056665404136
      // 1f4e: lload 1
      // 1f4f: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f54: invokespecial a/bv.<init> (La/xr;La/N9;)V
      // 1f57: ldc2_w 5386013628645087998
      // 1f5a: lload 1
      // 1f5b: invokedynamic k (JJ)La/ED; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f60: ldc2_w 5386070664175599638
      // 1f63: lload 1
      // 1f64: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bv; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f69: putfield a/hu.g La/bv;
      // 1f6c: aload 0
      // 1f6d: new a/AL
      // 1f70: dup
      // 1f71: aload 0
      // 1f72: invokespecial a/AL.<init> (La/xr;)V
      // 1f75: putfield a/hu.w La/AL;
      // 1f78: aload 0
      // 1f79: new a/bN
      // 1f7c: dup
      // 1f7d: aload 0
      // 1f7e: sipush 4116
      // 1f81: ldc2_w 1994883011242925944
      // 1f84: lload 1
      // 1f85: lxor
      // 1f86: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8b: newarray 10
      // 1f8d: dup
      // 1f8e: bipush 0
      // 1f8f: sipush 3684
      // 1f92: ldc2_w 348870858061480204
      // 1f95: lload 1
      // 1f96: lxor
      // 1f97: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9c: iastore
      // 1f9d: dup
      // 1f9e: bipush 1
      // 1f9f: sipush 7857
      // 1fa2: ldc2_w 2215328632736223700
      // 1fa5: lload 1
      // 1fa6: lxor
      // 1fa7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fac: iastore
      // 1fad: dup
      // 1fae: bipush 2
      // 1faf: sipush 7857
      // 1fb2: ldc2_w 2215328632736223700
      // 1fb5: lload 1
      // 1fb6: lxor
      // 1fb7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fbc: iastore
      // 1fbd: dup
      // 1fbe: bipush 3
      // 1fbf: sipush 31464
      // 1fc2: ldc2_w 9105571782478230913
      // 1fc5: lload 1
      // 1fc6: lxor
      // 1fc7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fcc: iastore
      // 1fcd: dup
      // 1fce: bipush 4
      // 1fcf: sipush 12281
      // 1fd2: ldc2_w 7003431873548558470
      // 1fd5: lload 1
      // 1fd6: lxor
      // 1fd7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fdc: iastore
      // 1fdd: dup
      // 1fde: bipush 5
      // 1fdf: sipush 4072
      // 1fe2: ldc2_w 3262461344479674541
      // 1fe5: lload 1
      // 1fe6: lxor
      // 1fe7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fec: iastore
      // 1fed: dup
      // 1fee: sipush 29615
      // 1ff1: ldc2_w 9023126699873565906
      // 1ff4: lload 1
      // 1ff5: lxor
      // 1ff6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ffb: sipush 19340
      // 1ffe: ldc2_w 834188388522542290
      // 2001: lload 1
      // 2002: lxor
      // 2003: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2008: iastore
      // 2009: dup
      // 200a: sipush 23878
      // 200d: ldc2_w 7253645104277770813
      // 2010: lload 1
      // 2011: lxor
      // 2012: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2017: sipush 26129
      // 201a: ldc2_w 2224234979891079524
      // 201d: lload 1
      // 201e: lxor
      // 201f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2024: iastore
      // 2025: dup
      // 2026: sipush 13843
      // 2029: ldc2_w 3385872453960972635
      // 202c: lload 1
      // 202d: lxor
      // 202e: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2033: sipush 11734
      // 2036: ldc2_w 4344303182420943542
      // 2039: lload 1
      // 203a: lxor
      // 203b: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2040: iastore
      // 2041: dup
      // 2042: sipush 11449
      // 2045: ldc2_w 8790631144046339069
      // 2048: lload 1
      // 2049: lxor
      // 204a: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204f: sipush 23151
      // 2052: ldc2_w 6651624531675567391
      // 2055: lload 1
      // 2056: lxor
      // 2057: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205c: iastore
      // 205d: dup
      // 205e: sipush 1789
      // 2061: ldc2_w 3712823093791197575
      // 2064: lload 1
      // 2065: lxor
      // 2066: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206b: sipush 7857
      // 206e: ldc2_w 2215328632736223700
      // 2071: lload 1
      // 2072: lxor
      // 2073: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2078: iastore
      // 2079: dup
      // 207a: sipush 26023
      // 207d: ldc2_w 5157972095525317345
      // 2080: lload 1
      // 2081: lxor
      // 2082: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2087: sipush 31464
      // 208a: ldc2_w 9105571782478230913
      // 208d: lload 1
      // 208e: lxor
      // 208f: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2094: iastore
      // 2095: dup
      // 2096: sipush 21222
      // 2099: ldc2_w 1097154793405865367
      // 209c: lload 1
      // 209d: lxor
      // 209e: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a3: sipush 15144
      // 20a6: ldc2_w 2835929831553053770
      // 20a9: lload 1
      // 20aa: lxor
      // 20ab: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b0: iastore
      // 20b1: dup
      // 20b2: sipush 3682
      // 20b5: ldc2_w 2599603582827888902
      // 20b8: lload 1
      // 20b9: lxor
      // 20ba: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20bf: sipush 12281
      // 20c2: ldc2_w 7003431873548558470
      // 20c5: lload 1
      // 20c6: lxor
      // 20c7: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20cc: iastore
      // 20cd: dup
      // 20ce: sipush 5970
      // 20d1: ldc2_w 4257277069556291611
      // 20d4: lload 1
      // 20d5: lxor
      // 20d6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20db: sipush 26029
      // 20de: ldc2_w 3553951888386484953
      // 20e1: lload 1
      // 20e2: lxor
      // 20e3: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e8: iastore
      // 20e9: ldc2_w 5386215056665404136
      // 20ec: lload 1
      // 20ed: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f2: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 20f5: ldc2_w 0.01
      // 20f8: ldc2_w 5384927752747590375
      // 20fb: lload 1
      // 20fc: invokedynamic l (Ljava/lang/Object;DJJ)La/bN; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2101: ldc2_w 2.5
      // 2104: ldc2_w 5384846935617991750
      // 2107: lload 1
      // 2108: invokedynamic l (Ljava/lang/Object;DJJ)La/bN; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210d: ldc2_w 5.0
      // 2110: ldc2_w 5384123756097482734
      // 2113: lload 1
      // 2114: invokedynamic l (Ljava/lang/Object;DJJ)La/bN; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2119: ldc2_w 3.0
      // 211c: ldc2_w 5381967637658464430
      // 211f: lload 1
      // 2120: invokedynamic l (Ljava/lang/Object;DJJ)La/bN; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2125: sipush 4351
      // 2128: ldc2_w 8908119385129696500
      // 212b: lload 1
      // 212c: lxor
      // 212d: invokedynamic y (IJ)Ljava/lang/String; bsm=a/hu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2132: ldc2_w 5383730658493113920
      // 2135: lload 1
      // 2136: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213b: putfield a/hu.Z La/bN;
      // 213e: aload 0
      // 213f: new a/b2
      // 2142: dup
      // 2143: aload 0
      // 2144: invokespecial a/b2.<init> (La/xr;)V
      // 2147: putfield a/hu.J La/b2;
      // 214a: aload 0
      // 214b: new a/bt
      // 214e: dup
      // 214f: aload 0
      // 2150: invokespecial a/bt.<init> (La/xr;)V
      // 2153: putfield a/hu.G La/bt;
      // 2156: aload 0
      // 2157: new a/AQ
      // 215a: dup
      // 215b: aload 0
      // 215c: sipush 6126
      // 215f: ldc2_w 378876107832563855
      // 2162: lload 1
      // 2163: lxor
      // 2164: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2169: newarray 10
      // 216b: dup
      // 216c: bipush 0
      // 216d: sipush 10544
      // 2170: ldc2_w 1438314243835700831
      // 2173: lload 1
      // 2174: lxor
      // 2175: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217a: iastore
      // 217b: dup
      // 217c: bipush 1
      // 217d: sipush 31464
      // 2180: ldc2_w 9105571782478230913
      // 2183: lload 1
      // 2184: lxor
      // 2185: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218a: iastore
      // 218b: dup
      // 218c: bipush 2
      // 218d: sipush 15144
      // 2190: ldc2_w 2835929831553053770
      // 2193: lload 1
      // 2194: lxor
      // 2195: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219a: iastore
      // 219b: dup
      // 219c: bipush 3
      // 219d: sipush 12281
      // 21a0: ldc2_w 7003431873548558470
      // 21a3: lload 1
      // 21a4: lxor
      // 21a5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21aa: iastore
      // 21ab: dup
      // 21ac: bipush 4
      // 21ad: sipush 26029
      // 21b0: ldc2_w 3553951888386484953
      // 21b3: lload 1
      // 21b4: lxor
      // 21b5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21ba: iastore
      // 21bb: dup
      // 21bc: bipush 5
      // 21bd: sipush 30660
      // 21c0: ldc2_w 1551841574958332090
      // 21c3: lload 1
      // 21c4: lxor
      // 21c5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21ca: iastore
      // 21cb: dup
      // 21cc: sipush 29615
      // 21cf: ldc2_w 9023126699873565906
      // 21d2: lload 1
      // 21d3: lxor
      // 21d4: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d9: sipush 19340
      // 21dc: ldc2_w 834188388522542290
      // 21df: lload 1
      // 21e0: lxor
      // 21e1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e6: iastore
      // 21e7: dup
      // 21e8: sipush 23878
      // 21eb: ldc2_w 7253645104277770813
      // 21ee: lload 1
      // 21ef: lxor
      // 21f0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f5: sipush 3762
      // 21f8: ldc2_w 3293426112240091584
      // 21fb: lload 1
      // 21fc: lxor
      // 21fd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2202: iastore
      // 2203: dup
      // 2204: sipush 13843
      // 2207: ldc2_w 3385872453960972635
      // 220a: lload 1
      // 220b: lxor
      // 220c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2211: sipush 15144
      // 2214: ldc2_w 2835929831553053770
      // 2217: lload 1
      // 2218: lxor
      // 2219: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221e: iastore
      // 221f: dup
      // 2220: sipush 11449
      // 2223: ldc2_w 8790631144046339069
      // 2226: lload 1
      // 2227: lxor
      // 2228: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222d: sipush 19340
      // 2230: ldc2_w 834188388522542290
      // 2233: lload 1
      // 2234: lxor
      // 2235: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223a: iastore
      // 223b: dup
      // 223c: sipush 1789
      // 223f: ldc2_w 3712823093791197575
      // 2242: lload 1
      // 2243: lxor
      // 2244: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2249: sipush 161
      // 224c: ldc2_w 3086081313664307183
      // 224f: lload 1
      // 2250: lxor
      // 2251: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2256: iastore
      // 2257: dup
      // 2258: sipush 26023
      // 225b: ldc2_w 5157972095525317345
      // 225e: lload 1
      // 225f: lxor
      // 2260: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2265: sipush 12281
      // 2268: ldc2_w 7003431873548558470
      // 226b: lload 1
      // 226c: lxor
      // 226d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2272: iastore
      // 2273: dup
      // 2274: sipush 21222
      // 2277: ldc2_w 1097154793405865367
      // 227a: lload 1
      // 227b: lxor
      // 227c: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2281: sipush 17586
      // 2284: ldc2_w 1173254359815769035
      // 2287: lload 1
      // 2288: lxor
      // 2289: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228e: iastore
      // 228f: dup
      // 2290: sipush 3682
      // 2293: ldc2_w 2599603582827888902
      // 2296: lload 1
      // 2297: lxor
      // 2298: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229d: sipush 26029
      // 22a0: ldc2_w 3553951888386484953
      // 22a3: lload 1
      // 22a4: lxor
      // 22a5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22aa: iastore
      // 22ab: dup
      // 22ac: sipush 5970
      // 22af: ldc2_w 4257277069556291611
      // 22b2: lload 1
      // 22b3: lxor
      // 22b4: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b9: sipush 26029
      // 22bc: ldc2_w 3553951888386484953
      // 22bf: lload 1
      // 22c0: lxor
      // 22c1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c6: iastore
      // 22c7: dup
      // 22c8: sipush 4116
      // 22cb: ldc2_w 1994883011242925944
      // 22ce: lload 1
      // 22cf: lxor
      // 22d0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d5: sipush 15144
      // 22d8: ldc2_w 2835929831553053770
      // 22db: lload 1
      // 22dc: lxor
      // 22dd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e2: iastore
      // 22e3: dup
      // 22e4: sipush 28923
      // 22e7: ldc2_w 738288283455291324
      // 22ea: lload 1
      // 22eb: lxor
      // 22ec: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f1: sipush 23151
      // 22f4: ldc2_w 6651624531675567391
      // 22f7: lload 1
      // 22f8: lxor
      // 22f9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22fe: iastore
      // 22ff: ldc2_w 5386215056665404136
      // 2302: lload 1
      // 2303: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2308: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 230b: bipush 1
      // 230c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 230f: ldc2_w 5384048519990667757
      // 2312: lload 1
      // 2313: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2318: checkcast a/AQ
      // 231b: putfield a/hu.p La/AQ;
      // 231e: aload 0
      // 231f: new a/Aw
      // 2322: dup
      // 2323: aload 0
      // 2324: invokespecial a/Aw.<init> (La/xr;)V
      // 2327: putfield a/hu.k La/Aw;
      // 232a: aload 0
      // 232b: new a/bZ
      // 232e: dup
      // 232f: aload 0
      // 2330: sipush 26023
      // 2333: ldc2_w 5157972095525317345
      // 2336: lload 1
      // 2337: lxor
      // 2338: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233d: newarray 10
      // 233f: dup
      // 2340: bipush 0
      // 2341: sipush 23282
      // 2344: ldc2_w 1719817431234565508
      // 2347: lload 1
      // 2348: lxor
      // 2349: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234e: iastore
      // 234f: dup
      // 2350: bipush 1
      // 2351: sipush 31464
      // 2354: ldc2_w 9105571782478230913
      // 2357: lload 1
      // 2358: lxor
      // 2359: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235e: iastore
      // 235f: dup
      // 2360: bipush 2
      // 2361: sipush 17586
      // 2364: ldc2_w 1173254359815769035
      // 2367: lload 1
      // 2368: lxor
      // 2369: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236e: iastore
      // 236f: dup
      // 2370: bipush 3
      // 2371: sipush 24088
      // 2374: ldc2_w 3527302483016798548
      // 2377: lload 1
      // 2378: lxor
      // 2379: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237e: iastore
      // 237f: dup
      // 2380: bipush 4
      // 2381: sipush 26029
      // 2384: ldc2_w 3553951888386484953
      // 2387: lload 1
      // 2388: lxor
      // 2389: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238e: iastore
      // 238f: dup
      // 2390: bipush 5
      // 2391: sipush 7857
      // 2394: ldc2_w 2215328632736223700
      // 2397: lload 1
      // 2398: lxor
      // 2399: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239e: iastore
      // 239f: dup
      // 23a0: sipush 29615
      // 23a3: ldc2_w 9023126699873565906
      // 23a6: lload 1
      // 23a7: lxor
      // 23a8: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23ad: sipush 19340
      // 23b0: ldc2_w 834188388522542290
      // 23b3: lload 1
      // 23b4: lxor
      // 23b5: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23ba: iastore
      // 23bb: dup
      // 23bc: sipush 23878
      // 23bf: ldc2_w 7253645104277770813
      // 23c2: lload 1
      // 23c3: lxor
      // 23c4: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c9: sipush 21336
      // 23cc: ldc2_w 3824571297212652549
      // 23cf: lload 1
      // 23d0: lxor
      // 23d1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d6: iastore
      // 23d7: dup
      // 23d8: sipush 13843
      // 23db: ldc2_w 3385872453960972635
      // 23de: lload 1
      // 23df: lxor
      // 23e0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e5: sipush 27054
      // 23e8: ldc2_w 6707809605456619254
      // 23eb: lload 1
      // 23ec: lxor
      // 23ed: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f2: iastore
      // 23f3: dup
      // 23f4: sipush 11449
      // 23f7: ldc2_w 8790631144046339069
      // 23fa: lload 1
      // 23fb: lxor
      // 23fc: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2401: sipush 19870
      // 2404: ldc2_w 5342869584964141762
      // 2407: lload 1
      // 2408: lxor
      // 2409: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240e: iastore
      // 240f: dup
      // 2410: sipush 1789
      // 2413: ldc2_w 3712823093791197575
      // 2416: lload 1
      // 2417: lxor
      // 2418: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241d: sipush 26029
      // 2420: ldc2_w 3553951888386484953
      // 2423: lload 1
      // 2424: lxor
      // 2425: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242a: iastore
      // 242b: ldc2_w 5386215056665404136
      // 242e: lload 1
      // 242f: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2434: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 2437: bipush 1
      // 2438: ldc2_w 5385086763170359568
      // 243b: lload 1
      // 243c: invokedynamic l (Ljava/lang/Object;IJJ)La/bZ; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2441: putfield a/hu.xP La/bZ;
      // 2444: aload 0
      // 2445: new a/ri
      // 2448: dup
      // 2449: aload 0
      // 244a: getfield a/hu.xP La/bZ;
      // 244d: sipush 29615
      // 2450: ldc2_w 9023126699873565906
      // 2453: lload 1
      // 2454: lxor
      // 2455: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245a: newarray 10
      // 245c: dup
      // 245d: bipush 0
      // 245e: sipush 161
      // 2461: ldc2_w 3086081313664307183
      // 2464: lload 1
      // 2465: lxor
      // 2466: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246b: iastore
      // 246c: dup
      // 246d: bipush 1
      // 246e: sipush 31423
      // 2471: ldc2_w 3592185779540620797
      // 2474: lload 1
      // 2475: lxor
      // 2476: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247b: iastore
      // 247c: dup
      // 247d: bipush 2
      // 247e: sipush 11734
      // 2481: ldc2_w 4344303182420943542
      // 2484: lload 1
      // 2485: lxor
      // 2486: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248b: iastore
      // 248c: dup
      // 248d: bipush 3
      // 248e: sipush 7857
      // 2491: ldc2_w 2215328632736223700
      // 2494: lload 1
      // 2495: lxor
      // 2496: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249b: iastore
      // 249c: dup
      // 249d: bipush 4
      // 249e: sipush 12281
      // 24a1: ldc2_w 7003431873548558470
      // 24a4: lload 1
      // 24a5: lxor
      // 24a6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24ab: iastore
      // 24ac: dup
      // 24ad: bipush 5
      // 24ae: sipush 28955
      // 24b1: ldc2_w 910498964516273782
      // 24b4: lload 1
      // 24b5: lxor
      // 24b6: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24bb: iastore
      // 24bc: ldc2_w 5386215056665404136
      // 24bf: lload 1
      // 24c0: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c5: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 24c8: putfield a/hu.A La/ri;
      // 24cb: aload 0
      // 24cc: new a/ri
      // 24cf: dup
      // 24d0: aload 0
      // 24d1: getfield a/hu.xP La/bZ;
      // 24d4: sipush 29615
      // 24d7: ldc2_w 9023126699873565906
      // 24da: lload 1
      // 24db: lxor
      // 24dc: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e1: newarray 10
      // 24e3: dup
      // 24e4: bipush 0
      // 24e5: sipush 19512
      // 24e8: ldc2_w 7908608221689791323
      // 24eb: lload 1
      // 24ec: lxor
      // 24ed: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f2: iastore
      // 24f3: dup
      // 24f4: bipush 1
      // 24f5: sipush 27054
      // 24f8: ldc2_w 6707809605456619254
      // 24fb: lload 1
      // 24fc: lxor
      // 24fd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2502: iastore
      // 2503: dup
      // 2504: bipush 2
      // 2505: sipush 12281
      // 2508: ldc2_w 7003431873548558470
      // 250b: lload 1
      // 250c: lxor
      // 250d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2512: iastore
      // 2513: dup
      // 2514: bipush 3
      // 2515: sipush 4072
      // 2518: ldc2_w 3262461344479674541
      // 251b: lload 1
      // 251c: lxor
      // 251d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2522: iastore
      // 2523: dup
      // 2524: bipush 4
      // 2525: sipush 26029
      // 2528: ldc2_w 3553951888386484953
      // 252b: lload 1
      // 252c: lxor
      // 252d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2532: iastore
      // 2533: dup
      // 2534: bipush 5
      // 2535: sipush 19870
      // 2538: ldc2_w 5342869584964141762
      // 253b: lload 1
      // 253c: lxor
      // 253d: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2542: iastore
      // 2543: ldc2_w 5386215056665404136
      // 2546: lload 1
      // 2547: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254c: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 254f: putfield a/hu.r La/ri;
      // 2552: aload 0
      // 2553: new a/A5
      // 2556: dup
      // 2557: aload 0
      // 2558: sipush 11449
      // 255b: ldc2_w 8790631144046339069
      // 255e: lload 1
      // 255f: lxor
      // 2560: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2565: newarray 10
      // 2567: dup
      // 2568: bipush 0
      // 2569: sipush 19512
      // 256c: ldc2_w 7908608221689791323
      // 256f: lload 1
      // 2570: lxor
      // 2571: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2576: iastore
      // 2577: dup
      // 2578: bipush 1
      // 2579: sipush 11734
      // 257c: ldc2_w 4344303182420943542
      // 257f: lload 1
      // 2580: lxor
      // 2581: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2586: iastore
      // 2587: dup
      // 2588: bipush 2
      // 2589: sipush 11143
      // 258c: ldc2_w 2226850590808712425
      // 258f: lload 1
      // 2590: lxor
      // 2591: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2596: iastore
      // 2597: dup
      // 2598: bipush 3
      // 2599: sipush 11734
      // 259c: ldc2_w 4344303182420943542
      // 259f: lload 1
      // 25a0: lxor
      // 25a1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a6: iastore
      // 25a7: dup
      // 25a8: bipush 4
      // 25a9: sipush 7857
      // 25ac: ldc2_w 2215328632736223700
      // 25af: lload 1
      // 25b0: lxor
      // 25b1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b6: iastore
      // 25b7: dup
      // 25b8: bipush 5
      // 25b9: sipush 19340
      // 25bc: ldc2_w 834188388522542290
      // 25bf: lload 1
      // 25c0: lxor
      // 25c1: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c6: iastore
      // 25c7: dup
      // 25c8: sipush 29615
      // 25cb: ldc2_w 9023126699873565906
      // 25ce: lload 1
      // 25cf: lxor
      // 25d0: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d5: sipush 25189
      // 25d8: ldc2_w 7845943657138285860
      // 25db: lload 1
      // 25dc: lxor
      // 25dd: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e2: iastore
      // 25e3: dup
      // 25e4: sipush 23878
      // 25e7: ldc2_w 7253645104277770813
      // 25ea: lload 1
      // 25eb: lxor
      // 25ec: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f1: sipush 8388
      // 25f4: ldc2_w 1572505221305413513
      // 25f7: lload 1
      // 25f8: lxor
      // 25f9: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25fe: iastore
      // 25ff: dup
      // 2600: sipush 13843
      // 2603: ldc2_w 3385872453960972635
      // 2606: lload 1
      // 2607: lxor
      // 2608: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260d: sipush 18934
      // 2610: ldc2_w 4795425153363494544
      // 2613: lload 1
      // 2614: lxor
      // 2615: invokedynamic x (IJ)I bsm=a/hu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261a: iastore
      // 261b: ldc2_w 5386215056665404136
      // 261e: lload 1
      // 261f: invokedynamic ð (Ljava/lang/Object;JJ)La/N9; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2624: invokespecial a/A5.<init> (La/xr;La/N9;)V
      // 2627: putfield a/hu.f La/A5;
      // 262a: aload 0
      // 262b: new a/Fc
      // 262e: dup
      // 262f: invokespecial a/Fc.<init> ()V
      // 2632: putfield a/hu.h La/Fc;
      // 2635: aload 0
      // 2636: new a/d3
      // 2639: dup
      // 263a: getstatic a/Ek.p La/Ek;
      // 263d: ldc2_w 0.15
      // 2640: invokevirtual a/Ek.U (D)La/Ek;
      // 2643: ldc2_w 0.15
      // 2646: ldc2_w 0.15
      // 2649: ldc2_w 0.15
      // 264c: ldc2_w 0.05
      // 264f: invokevirtual a/Ek.Q (DDDD)La/Ek;
      // 2652: invokespecial a/d3.<init> (La/Ek;)V
      // 2655: putfield a/hu.s La/d3;
      // 2658: aload 0
      // 2659: getfield a/hu.a La/bJ;
      // 265c: aload 0
      // 265d: lload 3
      // 265e: invokedynamic get (La/hu;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/hu.lambda$new$0 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 2663: ldc2_w 5372107251586560149
      // 2666: lload 1
      // 2667: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266c: pop
      // 266d: aload 0
      // 266e: getfield a/hu.c La/bJ;
      // 2671: aload 0
      // 2672: lload 5
      // 2674: invokedynamic get (La/hu;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/hu.lambda$new$1 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 2679: ldc2_w 5372107251586560149
      // 267c: lload 1
      // 267d: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2682: pop
      // 2683: iload 7
      // 2685: ifeq 26b9
      // 2688: ldc2_w 5383904479297734557
      // 268b: lload 1
      // 268c: invokedynamic ð (JJ)Z bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2691: ifeq 26af
      // 2694: goto 26a1
      // 2697: ldc2_w 5385168276995028281
      // 269a: lload 1
      // 269b: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a0: athrow
      // 26a1: bipush 0
      // 26a2: goto 26b0
      // 26a5: ldc2_w 5385168276995028281
      // 26a8: lload 1
      // 26a9: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26ae: athrow
      // 26af: bipush 1
      // 26b0: ldc2_w 5385713473508184734
      // 26b3: lload 1
      // 26b4: invokedynamic ð (ZJJ)V bsm=a/hu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b9: return
      // try (24 -> 4424): 4425 a/Pl
      // try (4420 -> 4431): 4431 a/Pl
   }

   @Override
   public native void W();

   @Override
   public @Nullable oD f(cC var1) {
      long var2 = cb ^ 34896479539457L;

      try {
         if (var1 == d<"k">(8335507529894336489L, var2)) {
            return d<"k">(8332312573727504718L, var2);
         }
      } catch (Pl var4) {
         throw d<"ð">(var4, 8334753146452675624L, var2);
      }

      return null;
   }

   @Override
   public void x(cC var1, J var2, Dw var3) {
      long var4 = cb ^ 51133297171289L;
      d<"l">(this.f, d<"l">(var3, -5060782542136998478L, var4), -5044747197949807417L, var4);
   }

   @EventHandler
   public native void N(Y4 var1);

   @EventHandler(priority = Priority.HIGH)
   public native void p(Y5 var1);

   @EventHandler
   public native void H(JT var1);

   @Override
   public native boolean O();

   @Override
   public native float J();

   @Override
   public native RL j();

   @Override
   public native dy l();

   private native int d(Object[] var1);

   private native CEp d(Object[] var1);

   private native lQ X(Object[] var1);

   private native float N(Object[] var1);

   private native int p(Object[] var1);

   private native boolean E(Object[] var1);

   private native zr P(Object[] var1);

   @Override
   public native boolean n();

   private native void H(Object[] var1);

   private native CJA d(Object[] var1);

   private native void F(Object[] var1);

   private native float v(Object[] var1);

   private native float o(Object[] var1);

   @Generated
   public native bN g();

   @Generated
   public native bZ J();

   @Generated
   public native ri j();

   @Generated
   public native ri T();

   @Generated
   public AV x() {
      return this.xs;
   }

   @Generated
   public native bZ h();

   @Generated
   public native ri U();

   @Generated
   public native ri X();

   @Generated
   public native ri y();

   @Generated
   public native bZ I();

   @Generated
   public native ri Y();

   @Generated
   public native ri D();

   @Generated
   public native ri m();

   @Generated
   public native bZ w();

   @Generated
   public native ri O();

   @Generated
   public native ri z();

   @Generated
   public bJ x() {
      return this.a;
   }

   @Generated
   public native bJ z();

   @Generated
   public native bu w();

   @Generated
   public native rR V();

   @Generated
   public native rR h();

   @Generated
   public native rR t();

   @Generated
   public native bu d();

   @Generated
   public native rR O();

   @Generated
   public native rR s();

   @Generated
   public native rR W();

   @Generated
   public native rR l();

   @Generated
   public native rR p();

   @Generated
   public native bv g();

   @Generated
   public native AL c();

   @Generated
   public native bN B();

   @Generated
   public native b2 j();

   @Generated
   public native bt q();

   @Generated
   public native AQ l();

   @Generated
   public native Aw b();

   @Generated
   public bZ f() {
      return this.xP;
   }

   @Generated
   public native ri t();

   @Generated
   public native ri W();

   @Generated
   public native A5 I();

   @Generated
   public native d3 v();

   @Generated
   public native Fc d();

   @Generated
   public TU x() {
      return this.X;
   }

   @Generated
   @Override
   public native zr N();

   static {
      Loader.initClass(hu.class);
      _f443b2ed261851ae2a73fc9943aa27dc();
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

   private static native void e();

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

   private static native void _f443b2ed261851ae2a73fc9943aa27dc();
}
