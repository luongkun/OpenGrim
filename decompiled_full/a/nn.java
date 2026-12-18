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
import java.util.concurrent.atomic.AtomicBoolean;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class nn {
   public static int E;
   public static int t;
   public static int U;
   public static int l;
   public static int N;
   public static int i;
   public static int k;
   private static float C;
   private static float M;
   private static float Z;
   private static float X;
   private static int q;
   private static String f;
   private static String p;
   final HO m;
   final Lu z;
   final LA h;
   final Lu o;
   final L0 Q;
   final LA I;
   public final L2<@Nullable Bt> u;
   final LA O;
   final HO W;
   final L2<@Nullable Bt> w;
   final LA K;
   final HO c;
   final nz T;
   final Lu s;
   final CEN G;
   private final Lu[] B;
   private final HO[] R;
   private final Lu[] J;
   final Lu Y;
   final LM<Cuu> e;
   final LM<Cuu> V;
   final LM<Cuu> x;
   final LM<Cuu> g;
   final LM<Cuu> P;
   private final Map<int[], CNf> n;
   private final Map<int[], CNf> b;
   private final Map<int[], CNf> D;
   private final Map<String, CNf> y;
   private final Map<Integer, CNf> H;
   private final List<Cuu> L;
   private final StringBuilder A;
   private final AtomicBoolean j;
   private final CNf a;
   private String S;
   private int v;
   private static mY F;
   private static long d;
   private static String[] r;
   private static ConcurrentMap ab;
   private static Map bb;
   private static long[] cb;
   private static ConcurrentMap db;
   private static Map eb;
   private static Object[] fb;
   private static String[] gb;

   public nn(Uj param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/nn.d J
      // 003: ldc2_w 20882982310318
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 62992399356064
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: aload 0
      // 012: invokespecial java/lang/Object.<init> ()V
      // 015: ldc2_w -6829448744566952793
      // 018: lload 2
      // 019: invokedynamic X (JJ)Z bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: aload 0
      // 01f: bipush 3
      // 020: anewarray 128
      // 023: putfield a/nn.B [La/Lu;
      // 026: aload 0
      // 027: bipush 4
      // 028: anewarray 132
      // 02b: putfield a/nn.R [La/HO;
      // 02e: aload 0
      // 02f: bipush 4
      // 030: anewarray 128
      // 033: putfield a/nn.J [La/Lu;
      // 036: aload 0
      // 037: new java/util/IdentityHashMap
      // 03a: dup
      // 03b: invokespecial java/util/IdentityHashMap.<init> ()V
      // 03e: putfield a/nn.n Ljava/util/Map;
      // 041: aload 0
      // 042: new java/util/IdentityHashMap
      // 045: dup
      // 046: invokespecial java/util/IdentityHashMap.<init> ()V
      // 049: putfield a/nn.b Ljava/util/Map;
      // 04c: aload 0
      // 04d: new java/util/IdentityHashMap
      // 050: dup
      // 051: invokespecial java/util/IdentityHashMap.<init> ()V
      // 054: putfield a/nn.D Ljava/util/Map;
      // 057: aload 0
      // 058: new java/util/HashMap
      // 05b: dup
      // 05c: invokespecial java/util/HashMap.<init> ()V
      // 05f: putfield a/nn.y Ljava/util/Map;
      // 062: aload 0
      // 063: new java/util/HashMap
      // 066: dup
      // 067: invokespecial java/util/HashMap.<init> ()V
      // 06a: putfield a/nn.H Ljava/util/Map;
      // 06d: aload 0
      // 06e: new java/util/ArrayList
      // 071: dup
      // 072: invokespecial java/util/ArrayList.<init> ()V
      // 075: putfield a/nn.L Ljava/util/List;
      // 078: aload 0
      // 079: new java/lang/StringBuilder
      // 07c: dup
      // 07d: sipush 7953
      // 080: ldc2_w 5802231823965701937
      // 083: lload 2
      // 084: lxor
      // 085: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: invokespecial java/lang/StringBuilder.<init> (I)V
      // 08d: putfield a/nn.A Ljava/lang/StringBuilder;
      // 090: aload 0
      // 091: new java/util/concurrent/atomic/AtomicBoolean
      // 094: dup
      // 095: invokespecial java/util/concurrent/atomic/AtomicBoolean.<init> ()V
      // 098: putfield a/nn.j Ljava/util/concurrent/atomic/AtomicBoolean;
      // 09b: aload 0
      // 09c: new a/CNf
      // 09f: dup
      // 0a0: bipush 0
      // 0a1: aconst_null
      // 0a2: ldc ""
      // 0a4: lload 4
      // 0a6: aconst_null
      // 0a7: invokespecial a/CNf.<init> (I[ILjava/lang/String;JLa/gJ;)V
      // 0aa: putfield a/nn.a La/CNf;
      // 0ad: aload 0
      // 0ae: ldc ""
      // 0b0: putfield a/nn.S Ljava/lang/String;
      // 0b3: aload 0
      // 0b4: sipush 25446
      // 0b7: ldc2_w 7471395738545437518
      // 0ba: lload 2
      // 0bb: lxor
      // 0bc: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: putfield a/nn.v I
      // 0c4: aload 0
      // 0c5: aload 1
      // 0c6: bipush 0
      // 0c7: ldc2_w -6828752426127289998
      // 0ca: lload 2
      // 0cb: invokedynamic ì (Ljava/lang/Object;ZJJ)La/HO; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: putfield a/nn.m La/HO;
      // 0d3: aload 0
      // 0d4: aload 1
      // 0d5: bipush 0
      // 0d6: ldc2_w -6834950971188252026
      // 0d9: lload 2
      // 0da: invokedynamic ì (Ljava/lang/Object;IJJ)La/Lu; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: putfield a/nn.z La/Lu;
      // 0e2: istore 6
      // 0e4: aload 0
      // 0e5: aload 1
      // 0e6: sipush 7953
      // 0e9: ldc2_w 5802231823965701937
      // 0ec: lload 2
      // 0ed: lxor
      // 0ee: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w -6834457179775216180
      // 0f6: lload 2
      // 0f7: invokedynamic ì (Ljava/lang/Object;IJJ)La/LA; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: putfield a/nn.h La/LA;
      // 0ff: aload 0
      // 100: aload 1
      // 101: sipush 7953
      // 104: ldc2_w 5802231823965701937
      // 107: lload 2
      // 108: lxor
      // 109: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w -6834950971188252026
      // 111: lload 2
      // 112: invokedynamic ì (Ljava/lang/Object;IJJ)La/Lu; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: putfield a/nn.o La/Lu;
      // 11a: aload 0
      // 11b: aload 1
      // 11c: ldc 60.0
      // 11e: ldc2_w -6835203435343765592
      // 121: lload 2
      // 122: invokedynamic ì (Ljava/lang/Object;FJJ)La/L0; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: putfield a/nn.Q La/L0;
      // 12a: aload 0
      // 12b: aload 1
      // 12c: sipush 32545
      // 12f: ldc2_w 342138999836780316
      // 132: lload 2
      // 133: lxor
      // 134: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w -6834457179775216180
      // 13c: lload 2
      // 13d: invokedynamic ì (Ljava/lang/Object;IJJ)La/LA; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: putfield a/nn.I La/LA;
      // 145: aload 0
      // 146: aload 1
      // 147: aconst_null
      // 148: ldc2_w -6836188687947020636
      // 14b: lload 2
      // 14c: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;JJ)La/L2; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: putfield a/nn.u La/L2;
      // 154: aload 0
      // 155: aload 1
      // 156: sipush 30080
      // 159: ldc2_w 3845997799507832235
      // 15c: lload 2
      // 15d: lxor
      // 15e: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ldc2_w -6834457179775216180
      // 166: lload 2
      // 167: invokedynamic ì (Ljava/lang/Object;IJJ)La/LA; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: putfield a/nn.O La/LA;
      // 16f: aload 0
      // 170: aload 1
      // 171: bipush 0
      // 172: ldc2_w -6828752426127289998
      // 175: lload 2
      // 176: invokedynamic ì (Ljava/lang/Object;ZJJ)La/HO; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: putfield a/nn.W La/HO;
      // 17e: aload 0
      // 17f: aload 1
      // 180: aconst_null
      // 181: ldc2_w -6836188687947020636
      // 184: lload 2
      // 185: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;JJ)La/L2; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: putfield a/nn.w La/L2;
      // 18d: aload 0
      // 18e: aload 1
      // 18f: sipush 30080
      // 192: ldc2_w 3845997799507832235
      // 195: lload 2
      // 196: lxor
      // 197: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: ldc2_w -6834457179775216180
      // 19f: lload 2
      // 1a0: invokedynamic ì (Ljava/lang/Object;IJJ)La/LA; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: putfield a/nn.K La/LA;
      // 1a8: aload 0
      // 1a9: aload 1
      // 1aa: bipush 0
      // 1ab: ldc2_w -6828752426127289998
      // 1ae: lload 2
      // 1af: invokedynamic ì (Ljava/lang/Object;ZJJ)La/HO; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: putfield a/nn.c La/HO;
      // 1b7: aload 0
      // 1b8: new a/nz
      // 1bb: dup
      // 1bc: aload 1
      // 1bd: invokespecial a/nz.<init> (La/Uj;)V
      // 1c0: putfield a/nn.T La/nz;
      // 1c3: aload 0
      // 1c4: aload 1
      // 1c5: bipush -1
      // 1c6: ldc2_w -6834950971188252026
      // 1c9: lload 2
      // 1ca: invokedynamic ì (Ljava/lang/Object;IJJ)La/Lu; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: putfield a/nn.s La/Lu;
      // 1d2: aload 0
      // 1d3: new a/CEN
      // 1d6: dup
      // 1d7: aload 1
      // 1d8: invokespecial a/CEN.<init> (La/Uj;)V
      // 1db: putfield a/nn.G La/CEN;
      // 1de: bipush 0
      // 1df: istore 7
      // 1e1: iload 7
      // 1e3: aload 0
      // 1e4: getfield a/nn.B [La/Lu;
      // 1e7: arraylength
      // 1e8: if_icmpge 23b
      // 1eb: aload 0
      // 1ec: getfield a/nn.B [La/Lu;
      // 1ef: iload 7
      // 1f1: iload 6
      // 1f3: ifne 2bf
      // 1f6: aload 1
      // 1f7: bipush 0
      // 1f8: ldc2_w -6834950971188252026
      // 1fb: lload 2
      // 1fc: invokedynamic ì (Ljava/lang/Object;IJJ)La/Lu; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: aastore
      // 202: iload 6
      // 204: iinc 7 1
      // 207: ifeq 1e1
      // 20a: goto 217
      // 20d: ldc2_w -6836330447187377659
      // 210: lload 2
      // 211: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: ldc2_w -6834327330720445186
      // 21a: lload 2
      // 21b: invokedynamic X (JJ)Z bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ifeq 231
      // 223: bipush 0
      // 224: goto 232
      // 227: ldc2_w -6836330447187377659
      // 22a: lload 2
      // 22b: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: athrow
      // 231: bipush 1
      // 232: ldc2_w -6834677935025544777
      // 235: lload 2
      // 236: invokedynamic X (ZJJ)V bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: bipush 0
      // 23c: istore 7
      // 23e: iload 7
      // 240: aload 0
      // 241: getfield a/nn.R [La/HO;
      // 244: arraylength
      // 245: if_icmpge 2d3
      // 248: iload 6
      // 24a: ifne 369
      // 24d: aload 0
      // 24e: getfield a/nn.R [La/HO;
      // 251: iload 7
      // 253: aload 1
      // 254: iload 7
      // 256: iload 6
      // 258: ifne 2ab
      // 25b: goto 268
      // 25e: ldc2_w -6836330447187377659
      // 261: lload 2
      // 262: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: athrow
      // 268: ifeq 29d
      // 26b: goto 278
      // 26e: ldc2_w -6836330447187377659
      // 271: lload 2
      // 272: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: athrow
      // 278: iload 7
      // 27a: iload 6
      // 27c: ifne 2ab
      // 27f: goto 28c
      // 282: ldc2_w -6836330447187377659
      // 285: lload 2
      // 286: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: athrow
      // 28c: bipush 1
      // 28d: if_icmpne 2ae
      // 290: goto 29d
      // 293: ldc2_w -6836330447187377659
      // 296: lload 2
      // 297: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: athrow
      // 29d: bipush 1
      // 29e: goto 2ab
      // 2a1: ldc2_w -6836330447187377659
      // 2a4: lload 2
      // 2a5: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: athrow
      // 2ab: goto 2af
      // 2ae: bipush 0
      // 2af: ldc2_w -6828752426127289998
      // 2b2: lload 2
      // 2b3: invokedynamic ì (Ljava/lang/Object;ZJJ)La/HO; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: aastore
      // 2b9: aload 0
      // 2ba: getfield a/nn.J [La/Lu;
      // 2bd: iload 7
      // 2bf: aload 1
      // 2c0: bipush 0
      // 2c1: ldc2_w -6834950971188252026
      // 2c4: lload 2
      // 2c5: invokedynamic ì (Ljava/lang/Object;IJJ)La/Lu; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: aastore
      // 2cb: iload 6
      // 2cd: iinc 7 1
      // 2d0: ifeq 23e
      // 2d3: aload 0
      // 2d4: aload 1
      // 2d5: sipush 30759
      // 2d8: ldc2_w 4187391024673595401
      // 2db: lload 2
      // 2dc: lxor
      // 2dd: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: ldc2_w -6834580091167024724
      // 2e5: lload 2
      // 2e6: invokedynamic ì (Ljava/lang/Object;IJJ)La/LM; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: putfield a/nn.e La/LM;
      // 2ee: aload 0
      // 2ef: aload 1
      // 2f0: sipush 30759
      // 2f3: ldc2_w 4187391024673595401
      // 2f6: lload 2
      // 2f7: lxor
      // 2f8: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: ldc2_w -6834580091167024724
      // 300: lload 2
      // 301: invokedynamic ì (Ljava/lang/Object;IJJ)La/LM; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: putfield a/nn.V La/LM;
      // 309: aload 0
      // 30a: aload 1
      // 30b: sipush 30129
      // 30e: ldc2_w 4338516373527080341
      // 311: lload 2
      // 312: lxor
      // 313: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: ldc2_w -6834580091167024724
      // 31b: lload 2
      // 31c: invokedynamic ì (Ljava/lang/Object;IJJ)La/LM; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: putfield a/nn.x La/LM;
      // 324: aload 0
      // 325: aload 1
      // 326: sipush 30129
      // 329: ldc2_w 4338516373527080341
      // 32c: lload 2
      // 32d: lxor
      // 32e: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: ldc2_w -6834580091167024724
      // 336: lload 2
      // 337: invokedynamic ì (Ljava/lang/Object;IJJ)La/LM; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: putfield a/nn.g La/LM;
      // 33f: aload 0
      // 340: aload 1
      // 341: sipush 30759
      // 344: ldc2_w 4187391024673595401
      // 347: lload 2
      // 348: lxor
      // 349: invokedynamic o (IJ)I bsm=a/nn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: ldc2_w -6834580091167024724
      // 351: lload 2
      // 352: invokedynamic ì (Ljava/lang/Object;IJJ)La/LM; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: putfield a/nn.P La/LM;
      // 35a: aload 0
      // 35b: aload 1
      // 35c: bipush 0
      // 35d: ldc2_w -6834950971188252026
      // 360: lload 2
      // 361: invokedynamic ì (Ljava/lang/Object;IJJ)La/Lu; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: putfield a/nn.Y La/Lu;
      // 369: return
      // try (223 -> 237): 238 a/Pl
      // try (242 -> 248): 248 a/Pl
      // try (263 -> 272): 273 a/Pl
      // try (265 -> 278): 279 a/Pl
      // try (277 -> 286): 287 a/Pl
      // try (283 -> 293): 294 a/Pl
      // try (291 -> 299): 300 a/Pl
   }

   public native void v();

   public void P() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/nn.d J
      // 003: ldc2_w 114397135178957
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 6977888345754
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 119170427569460
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 20514757813932
      // 01a: lxor
      // 01b: lstore 7
      // 01d: dup2
      // 01e: ldc2_w 124951028999689
      // 021: lxor
      // 022: lstore 9
      // 024: dup2
      // 025: ldc2_w 132125111869926
      // 028: lxor
      // 029: lstore 11
      // 02b: pop2
      // 02c: ldc2_w -4874925907976898504
      // 02f: lload 1
      // 030: invokedynamic X (JJ)Z bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: aload 0
      // 036: getfield a/nn.I La/LA;
      // 039: invokestatic a/Bm.C ()La/z;
      // 03c: invokevirtual a/z.lS ()Ljava/lang/String;
      // 03f: ldc2_w -4879672675925954099
      // 042: lload 1
      // 043: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: istore 13
      // 04a: aload 0
      // 04b: iload 13
      // 04d: ifeq 0dd
      // 050: getfield a/nn.c La/HO;
      // 053: ldc2_w -4880090149892994914
      // 056: lload 1
      // 057: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ifeq 086
      // 05f: goto 06c
      // 062: ldc2_w -4881053890988957850
      // 065: lload 1
      // 066: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 0
      // 06d: getfield a/nn.G La/CEN;
      // 070: ldc2_w -4874737394383649232
      // 073: lload 1
      // 074: invokedynamic ì (Ljava/lang/Object;JJ)V bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: goto 086
      // 07c: ldc2_w -4881053890988957850
      // 07f: lload 1
      // 080: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 0
      // 087: getfield a/nn.T La/nz;
      // 08a: aload 0
      // 08b: getfield a/nn.u La/L2;
      // 08e: ldc2_w -4881151296690694024
      // 091: lload 1
      // 092: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: checkcast a/Bt
      // 09a: aload 0
      // 09b: getfield a/nn.I La/LA;
      // 09e: ldc2_w -4880769687421345199
      // 0a1: lload 1
      // 0a2: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: invokevirtual a/nz.C (La/Bt;Ljava/lang/CharSequence;)V
      // 0aa: aload 0
      // 0ab: getfield a/nn.T La/nz;
      // 0ae: ldc2_w -4875041417766165475
      // 0b1: lload 1
      // 0b2: invokedynamic ì (Ljava/lang/Object;JJ)V bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: aload 0
      // 0b8: iload 13
      // 0ba: ifeq 108
      // 0bd: lload 7
      // 0bf: bipush 1
      // 0c0: anewarray 4
      // 0c3: dup_x2
      // 0c4: dup_x2
      // 0c5: pop
      // 0c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c9: bipush 0
      // 0ca: swap
      // 0cb: aastore
      // 0cc: invokevirtual a/nn.z ([Ljava/lang/Object;)V
      // 0cf: aload 0
      // 0d0: goto 0dd
      // 0d3: ldc2_w -4881053890988957850
      // 0d6: lload 1
      // 0d7: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: getfield a/nn.j Ljava/util/concurrent/atomic/AtomicBoolean;
      // 0e0: bipush 0
      // 0e1: invokevirtual java/util/concurrent/atomic/AtomicBoolean.getAndSet (Z)Z
      // 0e4: ifeq 107
      // 0e7: aload 0
      // 0e8: lload 9
      // 0ea: bipush 1
      // 0eb: anewarray 4
      // 0ee: dup_x2
      // 0ef: dup_x2
      // 0f0: pop
      // 0f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f4: bipush 0
      // 0f5: swap
      // 0f6: aastore
      // 0f7: invokevirtual a/nn.x ([Ljava/lang/Object;)V
      // 0fa: goto 107
      // 0fd: ldc2_w -4881053890988957850
      // 100: lload 1
      // 101: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 0
      // 108: iload 13
      // 10a: ifeq 16a
      // 10d: getfield a/nn.m La/HO;
      // 110: ldc2_w -4880090149892994914
      // 113: lload 1
      // 114: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ifne 143
      // 11c: goto 129
      // 11f: ldc2_w -4881053890988957850
      // 122: lload 1
      // 123: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 0
      // 12a: getfield a/nn.Q La/L0;
      // 12d: ldc 60.0
      // 12f: ldc2_w -4880422810786698587
      // 132: lload 1
      // 133: invokedynamic ì (Ljava/lang/Object;FJJ)V bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: return
      // 139: ldc2_w -4881053890988957850
      // 13c: lload 1
      // 13d: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: aload 0
      // 144: lload 5
      // 146: bipush 1
      // 147: anewarray 4
      // 14a: dup_x2
      // 14b: dup_x2
      // 14c: pop
      // 14d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 150: bipush 0
      // 151: swap
      // 152: aastore
      // 153: invokevirtual a/nn.g ([Ljava/lang/Object;)V
      // 156: aload 0
      // 157: lload 11
      // 159: bipush 1
      // 15a: anewarray 4
      // 15d: dup_x2
      // 15e: dup_x2
      // 15f: pop
      // 160: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 163: bipush 0
      // 164: swap
      // 165: aastore
      // 166: invokevirtual a/nn.W ([Ljava/lang/Object;)V
      // 169: aload 0
      // 16a: getfield a/nn.Q La/L0;
      // 16d: ldc_w 166.0
      // 170: ldc_w 164.0
      // 173: aload 0
      // 174: aload 0
      // 175: getfield a/nn.z La/Lu;
      // 178: ldc2_w -4881263314344263169
      // 17b: lload 1
      // 17c: invokedynamic ì (Ljava/lang/Object;JJ)I bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: lload 3
      // 182: dup2_x1
      // 183: pop2
      // 184: bipush 2
      // 185: anewarray 4
      // 188: dup_x1
      // 189: swap
      // 18a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18d: bipush 1
      // 18e: swap
      // 18f: aastore
      // 190: dup_x2
      // 191: dup_x2
      // 192: pop
      // 193: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: invokevirtual a/nn.Z ([Ljava/lang/Object;)F
      // 19c: invokestatic java/lang/Math.min (FF)F
      // 19f: fadd
      // 1a0: ldc_w 20.0
      // 1a3: fadd
      // 1a4: ldc2_w -4880422810786698587
      // 1a7: lload 1
      // 1a8: invokedynamic ì (Ljava/lang/Object;FJJ)V bsm=a/nn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: return
      // try (37 -> 45): 46 a/Pl
      // try (40 -> 55): 56 a/Pl
      // try (60 -> 94): 95 a/Pl
      // try (99 -> 115): 116 a/Pl
      // try (121 -> 128): 129 a/Pl
      // try (123 -> 140): 140 a/Pl
   }

   native Lu A(Object[] var1);

   native Lu h(Object[] var1);

   native Lu j(Object[] var1);

   native HO v(Object[] var1);

   native HO y(Object[] var1);

   native HO p(Object[] var1);

   native HO L(Object[] var1);

   native Lu a(Object[] var1);

   native Lu J(Object[] var1);

   native Lu b(Object[] var1);

   native Lu s(Object[] var1);

   native void C(Object[] var1);

   native void d(Object[] var1);

   native void u(Object[] var1);

   native void L(Object[] var1);

   native void s(Object[] var1);

   native void Q(Object[] var1);

   native void e(Object[] var1);

   native void T(Object[] var1);

   native void X(Object[] var1);

   native void h(Object[] var1);

   native void Y(Object[] var1);

   native void f(Object[] var1);

   native void m(Object[] var1);

   private native void D(Object[] var1);

   private native void v(Object[] var1);

   private native void x(Object[] var1);

   private native void z(Object[] var1);

   private static native String v(Object[] var0);

   private native void g(Object[] var1);

   private native void W(Object[] var1);

   private native void O(Object[] var1);

   private native void B(Object[] var1);

   private native @Nullable CNf R(Object[] var1);

   private native float Z(Object[] var1);

   private native float k(Object[] var1);

   private static native float n(Object[] var0);

   private static native mY l(Object[] var0);

   static {
      Loader.initClass(nn.class);
      _e1a57de11a013d7a886bdb03eacd27d4();
   }

   private static native Pl a(Pl var0);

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

   private static native void _e1a57de11a013d7a886bdb03eacd27d4();
}
