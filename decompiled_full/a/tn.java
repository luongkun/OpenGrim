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
import native.Loader;
import org.jspecify.annotations.Nullable;

public class tn {
   private static int k;
   private static List<String> R;
   private final Uj b;
   final HO N;
   final iG I;
   final iG A;
   final iG Z;
   final LM<lw> V;
   final Lu L;
   final Lu T;
   final HO q;
   final Lu f;
   final HO z;
   final HO W;
   final HO Q;
   final iG o;
   final iG x;
   private final List<LM<P0>> m;
   private final Map<pd, Integer> U;
   private final List<pd> Y;
   private final List<pD> S;
   private final List<P0> G;
   private final List<lw> l;
   private final AG H;
   private final AG d;
   private final AG M;
   private final AG h;
   private final AG a;
   private final bN e;
   private final bN i;
   private final bN t;
   private final bN p;
   private final bN B;
   private final bN P;
   private final AG j;
   private final bN y;
   private final AG C;
   private final bF O;
   private final bF s;
   private @Nullable pd v;
   private boolean g;
   private int E;
   private boolean n;
   private volatile boolean r;
   private volatile boolean D;
   private static long c;
   private static String[] u;
   private static ConcurrentMap w;
   private static Map F;
   private static long[] J;
   private static ConcurrentMap K;
   private static Map X;
   private static Object[] ab;
   private static String[] bb;

   public tn(Uj param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/tn.c J
      // 003: ldc2_w 80187768670972
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 96038000245005
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 16
      // 018: lshl
      // 019: bipush 16
      // 01b: lushr
      // 01c: lstore 5
      // 01e: pop2
      // 01f: dup2
      // 020: ldc2_w 38006643510898
      // 023: lxor
      // 024: lstore 7
      // 026: dup2
      // 027: ldc2_w 79197725432540
      // 02a: lxor
      // 02b: lstore 9
      // 02d: pop2
      // 02e: aload 0
      // 02f: invokespecial java/lang/Object.<init> ()V
      // 032: aload 0
      // 033: new java/util/ArrayList
      // 036: dup
      // 037: invokespecial java/util/ArrayList.<init> ()V
      // 03a: putfield a/tn.m Ljava/util/List;
      // 03d: aload 0
      // 03e: new java/util/IdentityHashMap
      // 041: dup
      // 042: invokespecial java/util/IdentityHashMap.<init> ()V
      // 045: putfield a/tn.U Ljava/util/Map;
      // 048: aload 0
      // 049: new java/util/ArrayList
      // 04c: dup
      // 04d: invokespecial java/util/ArrayList.<init> ()V
      // 050: putfield a/tn.Y Ljava/util/List;
      // 053: aload 0
      // 054: new java/util/ArrayList
      // 057: dup
      // 058: invokespecial java/util/ArrayList.<init> ()V
      // 05b: putfield a/tn.S Ljava/util/List;
      // 05e: ldc2_w -925296121744039595
      // 061: lload 2
      // 062: invokedynamic á (JJ)[Ljava/lang/String; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: aload 0
      // 068: new java/util/ArrayList
      // 06b: dup
      // 06c: invokespecial java/util/ArrayList.<init> ()V
      // 06f: putfield a/tn.G Ljava/util/List;
      // 072: aload 0
      // 073: new java/util/ArrayList
      // 076: dup
      // 077: invokespecial java/util/ArrayList.<init> ()V
      // 07a: putfield a/tn.l Ljava/util/List;
      // 07d: aload 0
      // 07e: aload 0
      // 07f: iload 4
      // 081: i2s
      // 082: sipush 21268
      // 085: ldc2_w 7448914580497252770
      // 088: lload 2
      // 089: lxor
      // 08a: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: lload 5
      // 091: bipush 3
      // 092: anewarray 4
      // 095: dup_x2
      // 096: dup_x2
      // 097: pop
      // 098: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09b: bipush 2
      // 09c: swap
      // 09d: aastore
      // 09e: dup_x1
      // 09f: swap
      // 0a0: bipush 1
      // 0a1: swap
      // 0a2: aastore
      // 0a3: dup_x1
      // 0a4: swap
      // 0a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a8: bipush 0
      // 0a9: swap
      // 0aa: aastore
      // 0ab: invokevirtual a/tn.r ([Ljava/lang/Object;)La/AG;
      // 0ae: putfield a/tn.H La/AG;
      // 0b1: aload 0
      // 0b2: aload 0
      // 0b3: iload 4
      // 0b5: i2s
      // 0b6: sipush 3087
      // 0b9: ldc2_w 9188052158769012406
      // 0bc: lload 2
      // 0bd: lxor
      // 0be: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: lload 5
      // 0c5: bipush 3
      // 0c6: anewarray 4
      // 0c9: dup_x2
      // 0ca: dup_x2
      // 0cb: pop
      // 0cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cf: bipush 2
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: bipush 1
      // 0d5: swap
      // 0d6: aastore
      // 0d7: dup_x1
      // 0d8: swap
      // 0d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dc: bipush 0
      // 0dd: swap
      // 0de: aastore
      // 0df: invokevirtual a/tn.r ([Ljava/lang/Object;)La/AG;
      // 0e2: putfield a/tn.d La/AG;
      // 0e5: aload 0
      // 0e6: aload 0
      // 0e7: iload 4
      // 0e9: i2s
      // 0ea: sipush 3176
      // 0ed: ldc2_w 7030387153745649365
      // 0f0: lload 2
      // 0f1: lxor
      // 0f2: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: lload 5
      // 0f9: bipush 3
      // 0fa: anewarray 4
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 103: bipush 2
      // 104: swap
      // 105: aastore
      // 106: dup_x1
      // 107: swap
      // 108: bipush 1
      // 109: swap
      // 10a: aastore
      // 10b: dup_x1
      // 10c: swap
      // 10d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: invokevirtual a/tn.r ([Ljava/lang/Object;)La/AG;
      // 116: putfield a/tn.M La/AG;
      // 119: aload 0
      // 11a: aload 0
      // 11b: iload 4
      // 11d: i2s
      // 11e: sipush 5101
      // 121: ldc2_w 7844612940393349459
      // 124: lload 2
      // 125: lxor
      // 126: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: lload 5
      // 12d: bipush 3
      // 12e: anewarray 4
      // 131: dup_x2
      // 132: dup_x2
      // 133: pop
      // 134: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 137: bipush 2
      // 138: swap
      // 139: aastore
      // 13a: dup_x1
      // 13b: swap
      // 13c: bipush 1
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x1
      // 140: swap
      // 141: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 144: bipush 0
      // 145: swap
      // 146: aastore
      // 147: invokevirtual a/tn.r ([Ljava/lang/Object;)La/AG;
      // 14a: putfield a/tn.h La/AG;
      // 14d: aload 0
      // 14e: aload 0
      // 14f: iload 4
      // 151: i2s
      // 152: sipush 23462
      // 155: ldc2_w 381643923503794450
      // 158: lload 2
      // 159: lxor
      // 15a: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: lload 5
      // 161: bipush 3
      // 162: anewarray 4
      // 165: dup_x2
      // 166: dup_x2
      // 167: pop
      // 168: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16b: bipush 2
      // 16c: swap
      // 16d: aastore
      // 16e: dup_x1
      // 16f: swap
      // 170: bipush 1
      // 171: swap
      // 172: aastore
      // 173: dup_x1
      // 174: swap
      // 175: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 178: bipush 0
      // 179: swap
      // 17a: aastore
      // 17b: invokevirtual a/tn.r ([Ljava/lang/Object;)La/AG;
      // 17e: putfield a/tn.a La/AG;
      // 181: aload 0
      // 182: aload 0
      // 183: sipush 30589
      // 186: ldc2_w 5277292010016630210
      // 189: lload 2
      // 18a: lxor
      // 18b: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: lload 9
      // 192: ldc2_w 5.0
      // 195: ldc2_w 40.0
      // 198: dconst_1
      // 199: bipush 5
      // 19a: anewarray 4
      // 19d: dup_x2
      // 19e: dup_x2
      // 19f: pop
      // 1a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a3: bipush 4
      // 1a4: swap
      // 1a5: aastore
      // 1a6: dup_x2
      // 1a7: dup_x2
      // 1a8: pop
      // 1a9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ac: bipush 3
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x2
      // 1b0: dup_x2
      // 1b1: pop
      // 1b2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b5: bipush 2
      // 1b6: swap
      // 1b7: aastore
      // 1b8: dup_x2
      // 1b9: dup_x2
      // 1ba: pop
      // 1bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1be: bipush 1
      // 1bf: swap
      // 1c0: aastore
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: invokevirtual a/tn.F ([Ljava/lang/Object;)La/bN;
      // 1c9: putfield a/tn.e La/bN;
      // 1cc: astore 11
      // 1ce: aload 0
      // 1cf: aload 0
      // 1d0: sipush 3584
      // 1d3: ldc2_w 6271408221740407985
      // 1d6: lload 2
      // 1d7: lxor
      // 1d8: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: lload 9
      // 1df: dconst_0
      // 1e0: ldc2_w 100.0
      // 1e3: dconst_1
      // 1e4: bipush 5
      // 1e5: anewarray 4
      // 1e8: dup_x2
      // 1e9: dup_x2
      // 1ea: pop
      // 1eb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ee: bipush 4
      // 1ef: swap
      // 1f0: aastore
      // 1f1: dup_x2
      // 1f2: dup_x2
      // 1f3: pop
      // 1f4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f7: bipush 3
      // 1f8: swap
      // 1f9: aastore
      // 1fa: dup_x2
      // 1fb: dup_x2
      // 1fc: pop
      // 1fd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 200: bipush 2
      // 201: swap
      // 202: aastore
      // 203: dup_x2
      // 204: dup_x2
      // 205: pop
      // 206: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 209: bipush 1
      // 20a: swap
      // 20b: aastore
      // 20c: dup_x1
      // 20d: swap
      // 20e: bipush 0
      // 20f: swap
      // 210: aastore
      // 211: invokevirtual a/tn.F ([Ljava/lang/Object;)La/bN;
      // 214: putfield a/tn.i La/bN;
      // 217: aload 0
      // 218: aload 0
      // 219: sipush 23940
      // 21c: ldc2_w 67800645570055991
      // 21f: lload 2
      // 220: lxor
      // 221: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: lload 9
      // 228: dconst_0
      // 229: ldc2_w 100.0
      // 22c: dconst_1
      // 22d: bipush 5
      // 22e: anewarray 4
      // 231: dup_x2
      // 232: dup_x2
      // 233: pop
      // 234: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 237: bipush 4
      // 238: swap
      // 239: aastore
      // 23a: dup_x2
      // 23b: dup_x2
      // 23c: pop
      // 23d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 240: bipush 3
      // 241: swap
      // 242: aastore
      // 243: dup_x2
      // 244: dup_x2
      // 245: pop
      // 246: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 249: bipush 2
      // 24a: swap
      // 24b: aastore
      // 24c: dup_x2
      // 24d: dup_x2
      // 24e: pop
      // 24f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 252: bipush 1
      // 253: swap
      // 254: aastore
      // 255: dup_x1
      // 256: swap
      // 257: bipush 0
      // 258: swap
      // 259: aastore
      // 25a: invokevirtual a/tn.F ([Ljava/lang/Object;)La/bN;
      // 25d: putfield a/tn.t La/bN;
      // 260: aload 0
      // 261: aload 0
      // 262: sipush 21233
      // 265: ldc2_w 2085822817068695647
      // 268: lload 2
      // 269: lxor
      // 26a: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: lload 9
      // 271: dconst_0
      // 272: ldc2_w 200.0
      // 275: dconst_1
      // 276: bipush 5
      // 277: anewarray 4
      // 27a: dup_x2
      // 27b: dup_x2
      // 27c: pop
      // 27d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 280: bipush 4
      // 281: swap
      // 282: aastore
      // 283: dup_x2
      // 284: dup_x2
      // 285: pop
      // 286: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 289: bipush 3
      // 28a: swap
      // 28b: aastore
      // 28c: dup_x2
      // 28d: dup_x2
      // 28e: pop
      // 28f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 292: bipush 2
      // 293: swap
      // 294: aastore
      // 295: dup_x2
      // 296: dup_x2
      // 297: pop
      // 298: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29b: bipush 1
      // 29c: swap
      // 29d: aastore
      // 29e: dup_x1
      // 29f: swap
      // 2a0: bipush 0
      // 2a1: swap
      // 2a2: aastore
      // 2a3: invokevirtual a/tn.F ([Ljava/lang/Object;)La/bN;
      // 2a6: putfield a/tn.p La/bN;
      // 2a9: aload 0
      // 2aa: aload 0
      // 2ab: sipush 32629
      // 2ae: ldc2_w 1705308920449002958
      // 2b1: lload 2
      // 2b2: lxor
      // 2b3: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: lload 9
      // 2ba: dconst_0
      // 2bb: ldc2_w 100.0
      // 2be: dconst_1
      // 2bf: bipush 5
      // 2c0: anewarray 4
      // 2c3: dup_x2
      // 2c4: dup_x2
      // 2c5: pop
      // 2c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2c9: bipush 4
      // 2ca: swap
      // 2cb: aastore
      // 2cc: dup_x2
      // 2cd: dup_x2
      // 2ce: pop
      // 2cf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2d2: bipush 3
      // 2d3: swap
      // 2d4: aastore
      // 2d5: dup_x2
      // 2d6: dup_x2
      // 2d7: pop
      // 2d8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2db: bipush 2
      // 2dc: swap
      // 2dd: aastore
      // 2de: dup_x2
      // 2df: dup_x2
      // 2e0: pop
      // 2e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e4: bipush 1
      // 2e5: swap
      // 2e6: aastore
      // 2e7: dup_x1
      // 2e8: swap
      // 2e9: bipush 0
      // 2ea: swap
      // 2eb: aastore
      // 2ec: invokevirtual a/tn.F ([Ljava/lang/Object;)La/bN;
      // 2ef: putfield a/tn.B La/bN;
      // 2f2: aload 0
      // 2f3: aload 0
      // 2f4: sipush 10274
      // 2f7: ldc2_w 1568330270867241626
      // 2fa: lload 2
      // 2fb: lxor
      // 2fc: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: lload 9
      // 303: dconst_0
      // 304: ldc2_w 100.0
      // 307: dconst_1
      // 308: bipush 5
      // 309: anewarray 4
      // 30c: dup_x2
      // 30d: dup_x2
      // 30e: pop
      // 30f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 312: bipush 4
      // 313: swap
      // 314: aastore
      // 315: dup_x2
      // 316: dup_x2
      // 317: pop
      // 318: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 31b: bipush 3
      // 31c: swap
      // 31d: aastore
      // 31e: dup_x2
      // 31f: dup_x2
      // 320: pop
      // 321: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 324: bipush 2
      // 325: swap
      // 326: aastore
      // 327: dup_x2
      // 328: dup_x2
      // 329: pop
      // 32a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32d: bipush 1
      // 32e: swap
      // 32f: aastore
      // 330: dup_x1
      // 331: swap
      // 332: bipush 0
      // 333: swap
      // 334: aastore
      // 335: invokevirtual a/tn.F ([Ljava/lang/Object;)La/bN;
      // 338: putfield a/tn.P La/bN;
      // 33b: aload 0
      // 33c: aload 0
      // 33d: iload 4
      // 33f: i2s
      // 340: sipush 16158
      // 343: ldc2_w 2517141002058968484
      // 346: lload 2
      // 347: lxor
      // 348: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: lload 5
      // 34f: bipush 3
      // 350: anewarray 4
      // 353: dup_x2
      // 354: dup_x2
      // 355: pop
      // 356: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 359: bipush 2
      // 35a: swap
      // 35b: aastore
      // 35c: dup_x1
      // 35d: swap
      // 35e: bipush 1
      // 35f: swap
      // 360: aastore
      // 361: dup_x1
      // 362: swap
      // 363: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 366: bipush 0
      // 367: swap
      // 368: aastore
      // 369: invokevirtual a/tn.r ([Ljava/lang/Object;)La/AG;
      // 36c: putfield a/tn.j La/AG;
      // 36f: aload 0
      // 370: aload 0
      // 371: sipush 5815
      // 374: ldc2_w 1369211416634426392
      // 377: lload 2
      // 378: lxor
      // 379: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: lload 9
      // 380: dconst_0
      // 381: ldc2_w 6.0
      // 384: ldc2_w 0.1
      // 387: bipush 5
      // 388: anewarray 4
      // 38b: dup_x2
      // 38c: dup_x2
      // 38d: pop
      // 38e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 391: bipush 4
      // 392: swap
      // 393: aastore
      // 394: dup_x2
      // 395: dup_x2
      // 396: pop
      // 397: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 39a: bipush 3
      // 39b: swap
      // 39c: aastore
      // 39d: dup_x2
      // 39e: dup_x2
      // 39f: pop
      // 3a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a3: bipush 2
      // 3a4: swap
      // 3a5: aastore
      // 3a6: dup_x2
      // 3a7: dup_x2
      // 3a8: pop
      // 3a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ac: bipush 1
      // 3ad: swap
      // 3ae: aastore
      // 3af: dup_x1
      // 3b0: swap
      // 3b1: bipush 0
      // 3b2: swap
      // 3b3: aastore
      // 3b4: invokevirtual a/tn.F ([Ljava/lang/Object;)La/bN;
      // 3b7: putfield a/tn.y La/bN;
      // 3ba: aload 0
      // 3bb: aload 0
      // 3bc: iload 4
      // 3be: i2s
      // 3bf: sipush 20478
      // 3c2: ldc2_w 201636271272680770
      // 3c5: lload 2
      // 3c6: lxor
      // 3c7: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: lload 5
      // 3ce: bipush 3
      // 3cf: anewarray 4
      // 3d2: dup_x2
      // 3d3: dup_x2
      // 3d4: pop
      // 3d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d8: bipush 2
      // 3d9: swap
      // 3da: aastore
      // 3db: dup_x1
      // 3dc: swap
      // 3dd: bipush 1
      // 3de: swap
      // 3df: aastore
      // 3e0: dup_x1
      // 3e1: swap
      // 3e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e5: bipush 0
      // 3e6: swap
      // 3e7: aastore
      // 3e8: invokevirtual a/tn.r ([Ljava/lang/Object;)La/AG;
      // 3eb: bipush 0
      // 3ec: ldc2_w -923492875504073002
      // 3ef: lload 2
      // 3f0: invokedynamic x (Ljava/lang/Object;ZJJ)La/AG; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: putfield a/tn.C La/AG;
      // 3f8: aload 0
      // 3f9: new a/bF
      // 3fc: dup
      // 3fd: bipush 4
      // 3fe: newarray 10
      // 400: dup
      // 401: bipush 0
      // 402: sipush 9033
      // 405: ldc2_w 4035455371805151205
      // 408: lload 2
      // 409: lxor
      // 40a: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40f: iastore
      // 410: dup
      // 411: bipush 1
      // 412: sipush 4009
      // 415: ldc2_w 5782870363231019831
      // 418: lload 2
      // 419: lxor
      // 41a: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: iastore
      // 420: dup
      // 421: bipush 2
      // 422: sipush 25509
      // 425: ldc2_w 1231520553898118960
      // 428: lload 2
      // 429: lxor
      // 42a: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: iastore
      // 430: dup
      // 431: bipush 3
      // 432: sipush 14220
      // 435: ldc2_w 3478319894141164295
      // 438: lload 2
      // 439: lxor
      // 43a: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: iastore
      // 440: ldc2_w -925953267538997460
      // 443: lload 2
      // 444: invokedynamic á (Ljava/lang/Object;JJ)La/N9; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 449: invokespecial a/bF.<init> (La/N9;)V
      // 44c: sipush 16695
      // 44f: ldc2_w 7388431689407475128
      // 452: lload 2
      // 453: lxor
      // 454: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: ldc2_w -925747066040943259
      // 45c: lload 2
      // 45d: invokedynamic x (Ljava/lang/Object;IJJ)La/bF; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: sipush 5571
      // 465: ldc2_w 1843748670466131830
      // 468: lload 2
      // 469: lxor
      // 46a: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46f: ldc2_w -924657051192128675
      // 472: lload 2
      // 473: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bF; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: invokestatic a/Pb.a ()La/T_;
      // 47b: ldc2_w -926733581708511981
      // 47e: lload 2
      // 47f: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bF; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: putfield a/tn.O La/bF;
      // 487: aload 0
      // 488: new a/bF
      // 48b: dup
      // 48c: bipush 4
      // 48d: newarray 10
      // 48f: dup
      // 490: bipush 0
      // 491: sipush 12215
      // 494: ldc2_w 7572309945019843376
      // 497: lload 2
      // 498: lxor
      // 499: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49e: iastore
      // 49f: dup
      // 4a0: bipush 1
      // 4a1: sipush 3423
      // 4a4: ldc2_w 2713502654847607193
      // 4a7: lload 2
      // 4a8: lxor
      // 4a9: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ae: iastore
      // 4af: dup
      // 4b0: bipush 2
      // 4b1: sipush 12079
      // 4b4: ldc2_w 1780037802127410089
      // 4b7: lload 2
      // 4b8: lxor
      // 4b9: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4be: iastore
      // 4bf: dup
      // 4c0: bipush 3
      // 4c1: sipush 14220
      // 4c4: ldc2_w 3478319894141164295
      // 4c7: lload 2
      // 4c8: lxor
      // 4c9: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ce: iastore
      // 4cf: ldc2_w -925953267538997460
      // 4d2: lload 2
      // 4d3: invokedynamic á (Ljava/lang/Object;JJ)La/N9; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d8: invokespecial a/bF.<init> (La/N9;)V
      // 4db: sipush 3085
      // 4de: ldc2_w 2759854976177168552
      // 4e1: lload 2
      // 4e2: lxor
      // 4e3: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e8: ldc2_w -925747066040943259
      // 4eb: lload 2
      // 4ec: invokedynamic x (Ljava/lang/Object;IJJ)La/bF; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: sipush 16279
      // 4f4: ldc2_w 5525782687304494375
      // 4f7: lload 2
      // 4f8: lxor
      // 4f9: invokedynamic j (IJ)Ljava/lang/String; bsm=a/tn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fe: ldc2_w -924657051192128675
      // 501: lload 2
      // 502: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bF; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 507: putfield a/tn.s La/bF;
      // 50a: aload 0
      // 50b: aload 1
      // 50c: putfield a/tn.b La/Uj;
      // 50f: aload 0
      // 510: aload 1
      // 511: bipush 0
      // 512: ldc2_w -924882956576762847
      // 515: lload 2
      // 516: invokedynamic x (Ljava/lang/Object;ZJJ)La/HO; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51b: putfield a/tn.N La/HO;
      // 51e: aload 0
      // 51f: lload 7
      // 521: aload 1
      // 522: bipush 2
      // 523: anewarray 4
      // 526: dup_x1
      // 527: swap
      // 528: bipush 1
      // 529: swap
      // 52a: aastore
      // 52b: dup_x2
      // 52c: dup_x2
      // 52d: pop
      // 52e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 531: bipush 0
      // 532: swap
      // 533: aastore
      // 534: invokestatic a/tn.e ([Ljava/lang/Object;)La/iG;
      // 537: putfield a/tn.I La/iG;
      // 53a: aload 0
      // 53b: lload 7
      // 53d: aload 1
      // 53e: bipush 2
      // 53f: anewarray 4
      // 542: dup_x1
      // 543: swap
      // 544: bipush 1
      // 545: swap
      // 546: aastore
      // 547: dup_x2
      // 548: dup_x2
      // 549: pop
      // 54a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54d: bipush 0
      // 54e: swap
      // 54f: aastore
      // 550: invokestatic a/tn.e ([Ljava/lang/Object;)La/iG;
      // 553: putfield a/tn.A La/iG;
      // 556: aload 0
      // 557: lload 7
      // 559: aload 1
      // 55a: bipush 2
      // 55b: anewarray 4
      // 55e: dup_x1
      // 55f: swap
      // 560: bipush 1
      // 561: swap
      // 562: aastore
      // 563: dup_x2
      // 564: dup_x2
      // 565: pop
      // 566: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 569: bipush 0
      // 56a: swap
      // 56b: aastore
      // 56c: invokestatic a/tn.e ([Ljava/lang/Object;)La/iG;
      // 56f: putfield a/tn.Z La/iG;
      // 572: aload 0
      // 573: aload 1
      // 574: bipush 4
      // 575: ldc2_w -920936755096894744
      // 578: lload 2
      // 579: invokedynamic x (Ljava/lang/Object;IJJ)La/LM; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57e: putfield a/tn.V La/LM;
      // 581: aload 0
      // 582: aload 1
      // 583: bipush 0
      // 584: ldc2_w -924269706276238437
      // 587: lload 2
      // 588: invokedynamic x (Ljava/lang/Object;IJJ)La/Lu; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58d: putfield a/tn.L La/Lu;
      // 590: aload 0
      // 591: aload 1
      // 592: bipush 0
      // 593: ldc2_w -924269706276238437
      // 596: lload 2
      // 597: invokedynamic x (Ljava/lang/Object;IJJ)La/Lu; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59c: putfield a/tn.T La/Lu;
      // 59f: aload 0
      // 5a0: aload 1
      // 5a1: bipush 1
      // 5a2: ldc2_w -924882956576762847
      // 5a5: lload 2
      // 5a6: invokedynamic x (Ljava/lang/Object;ZJJ)La/HO; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ab: putfield a/tn.q La/HO;
      // 5ae: aload 0
      // 5af: aload 1
      // 5b0: bipush 0
      // 5b1: ldc2_w -924269706276238437
      // 5b4: lload 2
      // 5b5: invokedynamic x (Ljava/lang/Object;IJJ)La/Lu; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ba: putfield a/tn.f La/Lu;
      // 5bd: aload 0
      // 5be: aload 1
      // 5bf: bipush 0
      // 5c0: ldc2_w -924882956576762847
      // 5c3: lload 2
      // 5c4: invokedynamic x (Ljava/lang/Object;ZJJ)La/HO; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c9: putfield a/tn.z La/HO;
      // 5cc: aload 0
      // 5cd: aload 1
      // 5ce: bipush 0
      // 5cf: ldc2_w -924882956576762847
      // 5d2: lload 2
      // 5d3: invokedynamic x (Ljava/lang/Object;ZJJ)La/HO; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d8: putfield a/tn.W La/HO;
      // 5db: aload 0
      // 5dc: aload 1
      // 5dd: bipush 0
      // 5de: ldc2_w -924882956576762847
      // 5e1: lload 2
      // 5e2: invokedynamic x (Ljava/lang/Object;ZJJ)La/HO; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e7: putfield a/tn.Q La/HO;
      // 5ea: aload 0
      // 5eb: new a/iG
      // 5ee: dup
      // 5ef: aload 1
      // 5f0: invokespecial a/iG.<init> (La/Uj;)V
      // 5f3: putfield a/tn.o La/iG;
      // 5f6: aload 0
      // 5f7: getfield a/tn.o La/iG;
      // 5fa: getfield a/iG.C La/HO;
      // 5fd: bipush 1
      // 5fe: ldc2_w -920036382968850923
      // 601: lload 2
      // 602: invokedynamic x (Ljava/lang/Object;ZJJ)V bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 607: aload 0
      // 608: new a/iG
      // 60b: dup
      // 60c: aload 1
      // 60d: invokespecial a/iG.<init> (La/Uj;)V
      // 610: putfield a/tn.x La/iG;
      // 613: aload 0
      // 614: getfield a/tn.x La/iG;
      // 617: getfield a/iG.C La/HO;
      // 61a: bipush 1
      // 61b: ldc2_w -920036382968850923
      // 61e: lload 2
      // 61f: invokedynamic x (Ljava/lang/Object;ZJJ)V bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 624: aload 11
      // 626: ifnonnull 65a
      // 629: ldc2_w -923274223435462101
      // 62c: lload 2
      // 62d: invokedynamic á (JJ)Z bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 632: ifeq 650
      // 635: goto 642
      // 638: ldc2_w -924106256676976358
      // 63b: lload 2
      // 63c: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 641: athrow
      // 642: bipush 0
      // 643: goto 651
      // 646: ldc2_w -924106256676976358
      // 649: lload 2
      // 64a: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64f: athrow
      // 650: bipush 1
      // 651: ldc2_w -919948322853090780
      // 654: lload 2
      // 655: invokedynamic á (ZJJ)V bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65a: return
      // try (273 -> 904): 905 java/lang/IndexOutOfBoundsException
      // try (900 -> 911): 911 java/lang/IndexOutOfBoundsException
   }

   public native void A();

   public native void G();

   public void o() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/tn.c J
      // 003: ldc2_w 15224234713922
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 122849494980636
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 85751928516128
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 110236596988700
      // 01a: lxor
      // 01b: lstore 7
      // 01d: pop2
      // 01e: ldc2_w 6527674240174115051
      // 021: lload 1
      // 022: invokedynamic á (JJ)[Ljava/lang/String; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: astore 9
      // 029: aload 0
      // 02a: getfield a/tn.r Z
      // 02d: dup
      // 02e: istore 15
      // 030: aload 9
      // 032: ifnull 079
      // 035: ifeq 05c
      // 038: goto 045
      // 03b: ldc2_w 6526471739749179556
      // 03e: lload 1
      // 03f: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: iload 15
      // 047: sipush 11626
      // 04a: ldc2_w 7830704970680920169
      // 04d: lload 1
      // 04e: lxor
      // 04f: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ixor
      // 055: istore 16
      // 057: aload 9
      // 059: ifnonnull 2d1
      // 05c: iload 15
      // 05e: sipush 28374
      // 061: ldc2_w 7196351704393493467
      // 064: lload 1
      // 065: lxor
      // 066: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ixor
      // 06c: goto 079
      // 06f: ldc2_w 6526471739749179556
      // 072: lload 1
      // 073: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: istore 16
      // 07b: aload 9
      // 07d: ifnonnull 2d1
      // 080: aload 0
      // 081: sipush 13561
      // 084: ldc2_w 5587518748622778835
      // 087: lload 1
      // 088: lxor
      // 089: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: putfield a/tn.r Z
      // 091: aload 0
      // 092: lload 7
      // 094: bipush 1
      // 095: anewarray 4
      // 098: dup_x2
      // 099: dup_x2
      // 09a: pop
      // 09b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: invokevirtual a/tn.u ([Ljava/lang/Object;)V
      // 0a4: goto 0b1
      // 0a7: ldc2_w 6526471739749179556
      // 0aa: lload 1
      // 0ab: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: getfield a/tn.D Z
      // 0b5: aload 9
      // 0b7: ifnull 0f4
      // 0ba: dup
      // 0bb: istore 15
      // 0bd: ifeq 0d7
      // 0c0: iload 15
      // 0c2: sipush 2033
      // 0c5: ldc2_w 6563290379114726102
      // 0c8: lload 1
      // 0c9: lxor
      // 0ca: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ixor
      // 0d0: istore 16
      // 0d2: aload 9
      // 0d4: ifnonnull 2d1
      // 0d7: iload 15
      // 0d9: sipush 6749
      // 0dc: ldc2_w 3841032049159724867
      // 0df: lload 1
      // 0e0: lxor
      // 0e1: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ixor
      // 0e7: goto 0f4
      // 0ea: ldc2_w 6526471739749179556
      // 0ed: lload 1
      // 0ee: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: istore 16
      // 0f6: aload 9
      // 0f8: ifnonnull 2d1
      // 0fb: aload 0
      // 0fc: sipush 13561
      // 0ff: ldc2_w 5587518748622778835
      // 102: lload 1
      // 103: lxor
      // 104: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: putfield a/tn.D Z
      // 10c: aload 0
      // 10d: getfield a/tn.f La/Lu;
      // 110: bipush 0
      // 111: ldc2_w 6526703494374273704
      // 114: lload 1
      // 115: invokedynamic x (Ljava/lang/Object;IJJ)V bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: goto 127
      // 11d: ldc2_w 6526471739749179556
      // 120: lload 1
      // 121: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: aload 0
      // 128: getfield a/tn.N La/HO;
      // 12b: ldc2_w 6523330355267035085
      // 12e: lload 1
      // 12f: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: dup
      // 135: aload 9
      // 137: ifnull 172
      // 13a: istore 15
      // 13c: ifne 156
      // 13f: iload 15
      // 141: sipush 27384
      // 144: ldc2_w 6281467563770326999
      // 147: lload 1
      // 148: lxor
      // 149: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ixor
      // 14f: istore 16
      // 151: aload 9
      // 153: ifnonnull 2d1
      // 156: iload 15
      // 158: sipush 19851
      // 15b: ldc2_w 2274930876468234369
      // 15e: lload 1
      // 15f: lxor
      // 160: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: goto 172
      // 168: ldc2_w 6526471739749179556
      // 16b: lload 1
      // 16c: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: ixor
      // 173: istore 16
      // 175: aload 9
      // 177: ifnonnull 2d1
      // 17a: return
      // 17b: ldc2_w 6526471739749179556
      // 17e: lload 1
      // 17f: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: ldc2_w 6526363700443016835
      // 188: lload 1
      // 189: invokedynamic á (JJ)La/Q7; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: astore 10
      // 190: aload 10
      // 192: aload 9
      // 194: ifnull 1aa
      // 197: ifnonnull 1a8
      // 19a: goto 1a7
      // 19d: ldc2_w 6526471739749179556
      // 1a0: lload 1
      // 1a1: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: return
      // 1a8: aload 10
      // 1aa: invokevirtual a/Q7.T ()La/yp;
      // 1ad: astore 11
      // 1af: ldc2_w 6527416645573372464
      // 1b2: lload 1
      // 1b3: invokedynamic á (JJ)La/Wf; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: ldc2_w 6528131484733242456
      // 1bb: lload 1
      // 1bc: invokedynamic x (Ljava/lang/Object;JJ)La/pd; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: astore 12
      // 1c3: aload 0
      // 1c4: aload 9
      // 1c6: ifnull 271
      // 1c9: getfield a/tn.g Z
      // 1cc: ifeq 238
      // 1cf: goto 1dc
      // 1d2: ldc2_w 6526471739749179556
      // 1d5: lload 1
      // 1d6: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: aload 12
      // 1de: aload 0
      // 1df: getfield a/tn.v La/pd;
      // 1e2: if_acmpne 238
      // 1e5: goto 1f2
      // 1e8: ldc2_w 6526471739749179556
      // 1eb: lload 1
      // 1ec: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: aload 0
      // 1f3: aload 9
      // 1f5: ifnull 271
      // 1f8: goto 205
      // 1fb: ldc2_w 6526471739749179556
      // 1fe: lload 1
      // 1ff: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: athrow
      // 205: aload 11
      // 207: lload 3
      // 208: bipush 2
      // 209: anewarray 4
      // 20c: dup_x2
      // 20d: dup_x2
      // 20e: pop
      // 20f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 212: bipush 1
      // 213: swap
      // 214: aastore
      // 215: dup_x1
      // 216: swap
      // 217: bipush 0
      // 218: swap
      // 219: aastore
      // 21a: invokevirtual a/tn.E ([Ljava/lang/Object;)Z
      // 21d: ifeq 238
      // 220: goto 22d
      // 223: ldc2_w 6526471739749179556
      // 226: lload 1
      // 227: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: athrow
      // 22d: return
      // 22e: ldc2_w 6526471739749179556
      // 231: lload 1
      // 232: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: athrow
      // 238: aload 0
      // 239: sipush 14897
      // 23c: ldc2_w 1968092841148874499
      // 23f: lload 1
      // 240: lxor
      // 241: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: putfield a/tn.g Z
      // 249: aload 0
      // 24a: aload 12
      // 24c: putfield a/tn.v La/pd;
      // 24f: aload 0
      // 250: getfield a/tn.Y Ljava/util/List;
      // 253: invokeinterface java/util/List.clear ()V 1
      // 258: aload 0
      // 259: getfield a/tn.Y Ljava/util/List;
      // 25c: aload 11
      // 25e: invokevirtual a/yp.u ()Ljava/util/List;
      // 261: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 266: pop
      // 267: aload 0
      // 268: getfield a/tn.S Ljava/util/List;
      // 26b: invokeinterface java/util/List.clear ()V 1
      // 270: aload 0
      // 271: getfield a/tn.Y Ljava/util/List;
      // 274: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 279: astore 13
      // 27b: aload 13
      // 27d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 282: ifeq 2bd
      // 285: aload 13
      // 287: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 28c: checkcast a/pd
      // 28f: astore 14
      // 291: aload 9
      // 293: aload 0
      // 294: getfield a/tn.S Ljava/util/List;
      // 297: aload 14
      // 299: ldc2_w 6525720560860996123
      // 29c: lload 1
      // 29d: invokedynamic x (Ljava/lang/Object;JJ)La/pD; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2a7: pop
      // 2a8: ifnull 2d0
      // 2ab: aload 9
      // 2ad: ifnonnull 27b
      // 2b0: goto 2bd
      // 2b3: ldc2_w 6526471739749179556
      // 2b6: lload 1
      // 2b7: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/tn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: athrow
      // 2bd: aload 0
      // 2be: lload 5
      // 2c0: bipush 1
      // 2c1: anewarray 4
      // 2c4: dup_x2
      // 2c5: dup_x2
      // 2c6: pop
      // 2c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ca: bipush 0
      // 2cb: swap
      // 2cc: aastore
      // 2cd: invokevirtual a/tn.w ([Ljava/lang/Object;)V
      // 2d0: return
      // 2d1: iload 16
      // 2d3: iload 15
      // 2d5: ixor
      // 2d6: sipush 6749
      // 2d9: ldc2_w 3841032049159724867
      // 2dc: lload 1
      // 2dd: lxor
      // 2de: invokedynamic v (IJ)I bsm=a/tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: ixor
      // 2e4: tableswitch 40 0 5 -445 -351 -612 -362 -489 -563
      // 30c: aconst_null
      // 30d: athrow
      // try (26 -> 29): 30 java/lang/IndexOutOfBoundsException
      // try (42 -> 51): 52 java/lang/IndexOutOfBoundsException
      // try (57 -> 78): 79 java/lang/IndexOutOfBoundsException
      // try (98 -> 107): 108 java/lang/IndexOutOfBoundsException
      // try (113 -> 128): 129 java/lang/IndexOutOfBoundsException
      // try (151 -> 159): 160 java/lang/IndexOutOfBoundsException
      // try (166 -> 169): 169 java/lang/IndexOutOfBoundsException
      // try (177 -> 181): 182 java/lang/IndexOutOfBoundsException
      // try (197 -> 202): 203 java/lang/IndexOutOfBoundsException
      // try (200 -> 211): 212 java/lang/IndexOutOfBoundsException
      // try (207 -> 219): 220 java/lang/IndexOutOfBoundsException
      // try (216 -> 242): 243 java/lang/IndexOutOfBoundsException
      // try (224 -> 248): 248 java/lang/IndexOutOfBoundsException
      // try (285 -> 297): 298 java/lang/IndexOutOfBoundsException
   }

   private native boolean E(Object[] var1);

   private native void w(Object[] var1);

   private native int K(Object[] var1);

   private native void u(Object[] var1);

   private native void s(long var1);

   private native HR d(Object[] var1);

   private native TW u(Object[] var1);

   private native CFM d(Object[] var1);

   native void G(Object[] var1);

   native void E(Object[] var1);

   native void U(Object[] var1);

   native void v(Object[] var1);

   native void M(Object[] var1);

   native void L(Object[] var1);

   native void F(Object[] var1);

   native void k(Object[] var1);

   native void l(Object[] var1);

   native void a(Object[] var1);

   native void T(Object[] var1);

   native void x(Object[] var1);

   native void P(Object[] var1);

   native void X(Object[] var1);

   native void O(Object[] var1);

   native void K(Object[] var1);

   private static native iG e(Object[] var0);

   private native AG r(Object[] var1);

   private native bN F(Object[] var1);

   private static native pD P(Object[] var0);

   static {
      Loader.initClass(tn.class);
      _a5cd98ae06847bb20c1853e9e63c656d();
   }

   private static native IndexOutOfBoundsException a(IndexOutOfBoundsException var0);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _a5cd98ae06847bb20c1853e9e63c656d();
}
