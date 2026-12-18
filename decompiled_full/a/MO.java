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
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;
import native.Loader;

public class MO {
   private final Ak u;
   private volatile fr s;
   private final bE a;
   private final bE B;
   private final bZ V;
   private final bZ N;
   private final bZ t;
   private final bZ K;
   private final bZ Z;
   private final bZ R;
   private final bZ S;
   private final CopyOnWriteArrayList<Runnable> O;
   private volatile boolean U;
   private volatile boolean j;
   private static String[] W;
   private static long b;
   private static String[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] k;

   public MO(Ak param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/MO.b J
      // 003: ldc2_w 90590936418812
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 14888537588189
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 131839703858504
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 115915855643642
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 35133177617293
      // 022: lxor
      // 023: dup2
      // 024: bipush 8
      // 026: lushr
      // 027: lstore 10
      // 029: dup2
      // 02a: bipush 56
      // 02c: lshl
      // 02d: bipush 56
      // 02f: lushr
      // 030: l2i
      // 031: istore 12
      // 033: pop2
      // 034: dup2
      // 035: ldc2_w 79093209558232
      // 038: lxor
      // 039: lstore 13
      // 03b: dup2
      // 03c: ldc2_w 14562961264116
      // 03f: lxor
      // 040: lstore 15
      // 042: dup2
      // 043: ldc2_w 122849070681351
      // 046: lxor
      // 047: lstore 17
      // 049: pop2
      // 04a: aload 0
      // 04b: invokespecial java/lang/Object.<init> ()V
      // 04e: aload 0
      // 04f: new a/bE
      // 052: dup
      // 053: sipush 21114
      // 056: ldc2_w 556547115315125406
      // 059: lload 2
      // 05a: lxor
      // 05b: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: newarray 10
      // 062: dup
      // 063: bipush 0
      // 064: sipush 1840
      // 067: ldc2_w 3895449872636873179
      // 06a: lload 2
      // 06b: lxor
      // 06c: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: iastore
      // 072: dup
      // 073: bipush 1
      // 074: sipush 9018
      // 077: ldc2_w 3239966061625912809
      // 07a: lload 2
      // 07b: lxor
      // 07c: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: iastore
      // 082: dup
      // 083: bipush 2
      // 084: sipush 27455
      // 087: ldc2_w 4188759025235092900
      // 08a: lload 2
      // 08b: lxor
      // 08c: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: iastore
      // 092: dup
      // 093: bipush 3
      // 094: sipush 10926
      // 097: ldc2_w 8750223636432364667
      // 09a: lload 2
      // 09b: lxor
      // 09c: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: iastore
      // 0a2: dup
      // 0a3: bipush 4
      // 0a4: sipush 30165
      // 0a7: ldc2_w 3497859773812931344
      // 0aa: lload 2
      // 0ab: lxor
      // 0ac: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: iastore
      // 0b2: dup
      // 0b3: bipush 5
      // 0b4: sipush 30306
      // 0b7: ldc2_w 6726470948555192495
      // 0ba: lload 2
      // 0bb: lxor
      // 0bc: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: iastore
      // 0c2: dup
      // 0c3: sipush 9695
      // 0c6: ldc2_w 2288555855679892298
      // 0c9: lload 2
      // 0ca: lxor
      // 0cb: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: sipush 7278
      // 0d3: ldc2_w 5159539358965600942
      // 0d6: lload 2
      // 0d7: lxor
      // 0d8: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: iastore
      // 0de: dup
      // 0df: sipush 13612
      // 0e2: ldc2_w 808266539675663290
      // 0e5: lload 2
      // 0e6: lxor
      // 0e7: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: sipush 30165
      // 0ef: ldc2_w 3497859773812931344
      // 0f2: lload 2
      // 0f3: lxor
      // 0f4: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: iastore
      // 0fa: dup
      // 0fb: sipush 13572
      // 0fe: ldc2_w 2946492367299165123
      // 101: lload 2
      // 102: lxor
      // 103: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: sipush 7714
      // 10b: ldc2_w 1636441931857858783
      // 10e: lload 2
      // 10f: lxor
      // 110: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: iastore
      // 116: ldc2_w 90417775488239441
      // 119: lload 2
      // 11a: invokedynamic u (Ljava/lang/Object;JJ)La/N9; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: invokespecial a/bE.<init> (La/N9;)V
      // 122: ldc2_w 90263396382518615
      // 125: lload 2
      // 126: invokedynamic o (JJ)La/fS; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ldc2_w 90618955418564150
      // 12e: lload 2
      // 12f: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bE; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: putfield a/MO.a La/bE;
      // 137: aload 0
      // 138: new a/bE
      // 13b: dup
      // 13c: sipush 13572
      // 13f: ldc2_w 2946492367299165123
      // 142: lload 2
      // 143: lxor
      // 144: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: newarray 10
      // 14b: dup
      // 14c: bipush 0
      // 14d: sipush 15240
      // 150: ldc2_w 3879290097694717309
      // 153: lload 2
      // 154: lxor
      // 155: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: iastore
      // 15b: dup
      // 15c: bipush 1
      // 15d: sipush 25946
      // 160: ldc2_w 3949149900779580293
      // 163: lload 2
      // 164: lxor
      // 165: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: iastore
      // 16b: dup
      // 16c: bipush 2
      // 16d: sipush 3811
      // 170: ldc2_w 8722428111750430836
      // 173: lload 2
      // 174: lxor
      // 175: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: iastore
      // 17b: dup
      // 17c: bipush 3
      // 17d: sipush 28119
      // 180: ldc2_w 3275237173510660944
      // 183: lload 2
      // 184: lxor
      // 185: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: iastore
      // 18b: dup
      // 18c: bipush 4
      // 18d: sipush 30306
      // 190: ldc2_w 6726470948555192495
      // 193: lload 2
      // 194: lxor
      // 195: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: iastore
      // 19b: dup
      // 19c: bipush 5
      // 19d: sipush 7278
      // 1a0: ldc2_w 5159539358965600942
      // 1a3: lload 2
      // 1a4: lxor
      // 1a5: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: iastore
      // 1ab: dup
      // 1ac: sipush 9695
      // 1af: ldc2_w 2288555855679892298
      // 1b2: lload 2
      // 1b3: lxor
      // 1b4: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: sipush 30165
      // 1bc: ldc2_w 3497859773812931344
      // 1bf: lload 2
      // 1c0: lxor
      // 1c1: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: iastore
      // 1c7: dup
      // 1c8: sipush 13612
      // 1cb: ldc2_w 808266539675663290
      // 1ce: lload 2
      // 1cf: lxor
      // 1d0: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: sipush 7714
      // 1d8: ldc2_w 1636441931857858783
      // 1db: lload 2
      // 1dc: lxor
      // 1dd: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: iastore
      // 1e3: ldc2_w 90417775488239441
      // 1e6: lload 2
      // 1e7: invokedynamic u (Ljava/lang/Object;JJ)La/N9; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: invokespecial a/bE.<init> (La/N9;)V
      // 1ef: ldc2_w 91118168694249736
      // 1f2: lload 2
      // 1f3: invokedynamic o (JJ)La/fS; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc2_w 90618955418564150
      // 1fb: lload 2
      // 1fc: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bE; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: putfield a/MO.B La/bE;
      // 204: aload 0
      // 205: sipush 3540
      // 208: ldc2_w 5109675088436850078
      // 20b: lload 2
      // 20c: lxor
      // 20d: invokedynamic t (IJ)Ljava/lang/String; bsm=a/MO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: lload 17
      // 214: bipush 1
      // 215: bipush 3
      // 216: anewarray 4
      // 219: dup_x1
      // 21a: swap
      // 21b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 21e: bipush 2
      // 21f: swap
      // 220: aastore
      // 221: dup_x2
      // 222: dup_x2
      // 223: pop
      // 224: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 227: bipush 1
      // 228: swap
      // 229: aastore
      // 22a: dup_x1
      // 22b: swap
      // 22c: bipush 0
      // 22d: swap
      // 22e: aastore
      // 22f: invokestatic a/MO.Q ([Ljava/lang/Object;)La/bZ;
      // 232: putfield a/MO.V La/bZ;
      // 235: aload 0
      // 236: sipush 24925
      // 239: ldc2_w 4915397559638458643
      // 23c: lload 2
      // 23d: lxor
      // 23e: invokedynamic t (IJ)Ljava/lang/String; bsm=a/MO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: lload 17
      // 245: bipush 1
      // 246: bipush 3
      // 247: anewarray 4
      // 24a: dup_x1
      // 24b: swap
      // 24c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 24f: bipush 2
      // 250: swap
      // 251: aastore
      // 252: dup_x2
      // 253: dup_x2
      // 254: pop
      // 255: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 258: bipush 1
      // 259: swap
      // 25a: aastore
      // 25b: dup_x1
      // 25c: swap
      // 25d: bipush 0
      // 25e: swap
      // 25f: aastore
      // 260: invokestatic a/MO.Q ([Ljava/lang/Object;)La/bZ;
      // 263: putfield a/MO.N La/bZ;
      // 266: ldc2_w 90823430716721585
      // 269: lload 2
      // 26a: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: aload 0
      // 270: sipush 9477
      // 273: ldc2_w 723398481693001026
      // 276: lload 2
      // 277: lxor
      // 278: invokedynamic t (IJ)Ljava/lang/String; bsm=a/MO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: lload 17
      // 27f: bipush 0
      // 280: bipush 3
      // 281: anewarray 4
      // 284: dup_x1
      // 285: swap
      // 286: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 289: bipush 2
      // 28a: swap
      // 28b: aastore
      // 28c: dup_x2
      // 28d: dup_x2
      // 28e: pop
      // 28f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 292: bipush 1
      // 293: swap
      // 294: aastore
      // 295: dup_x1
      // 296: swap
      // 297: bipush 0
      // 298: swap
      // 299: aastore
      // 29a: invokestatic a/MO.Q ([Ljava/lang/Object;)La/bZ;
      // 29d: putfield a/MO.t La/bZ;
      // 2a0: astore 19
      // 2a2: aload 0
      // 2a3: sipush 28424
      // 2a6: ldc2_w 8995256095190355789
      // 2a9: lload 2
      // 2aa: lxor
      // 2ab: invokedynamic t (IJ)Ljava/lang/String; bsm=a/MO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: lload 17
      // 2b2: bipush 0
      // 2b3: bipush 3
      // 2b4: anewarray 4
      // 2b7: dup_x1
      // 2b8: swap
      // 2b9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2bc: bipush 2
      // 2bd: swap
      // 2be: aastore
      // 2bf: dup_x2
      // 2c0: dup_x2
      // 2c1: pop
      // 2c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c5: bipush 1
      // 2c6: swap
      // 2c7: aastore
      // 2c8: dup_x1
      // 2c9: swap
      // 2ca: bipush 0
      // 2cb: swap
      // 2cc: aastore
      // 2cd: invokestatic a/MO.Q ([Ljava/lang/Object;)La/bZ;
      // 2d0: putfield a/MO.K La/bZ;
      // 2d3: aload 0
      // 2d4: sipush 6676
      // 2d7: ldc2_w 5932248913476647517
      // 2da: lload 2
      // 2db: lxor
      // 2dc: invokedynamic t (IJ)Ljava/lang/String; bsm=a/MO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: lload 17
      // 2e3: bipush 0
      // 2e4: bipush 3
      // 2e5: anewarray 4
      // 2e8: dup_x1
      // 2e9: swap
      // 2ea: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2ed: bipush 2
      // 2ee: swap
      // 2ef: aastore
      // 2f0: dup_x2
      // 2f1: dup_x2
      // 2f2: pop
      // 2f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f6: bipush 1
      // 2f7: swap
      // 2f8: aastore
      // 2f9: dup_x1
      // 2fa: swap
      // 2fb: bipush 0
      // 2fc: swap
      // 2fd: aastore
      // 2fe: invokestatic a/MO.Q ([Ljava/lang/Object;)La/bZ;
      // 301: putfield a/MO.Z La/bZ;
      // 304: aload 0
      // 305: lload 6
      // 307: bipush 1
      // 308: anewarray 4
      // 30b: dup_x2
      // 30c: dup_x2
      // 30d: pop
      // 30e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 311: bipush 0
      // 312: swap
      // 313: aastore
      // 314: invokestatic a/MO.c ([Ljava/lang/Object;)La/bZ;
      // 317: putfield a/MO.R La/bZ;
      // 31a: aload 0
      // 31b: lload 8
      // 31d: bipush 1
      // 31e: anewarray 4
      // 321: dup_x2
      // 322: dup_x2
      // 323: pop
      // 324: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 327: bipush 0
      // 328: swap
      // 329: aastore
      // 32a: invokestatic a/MO.Z ([Ljava/lang/Object;)La/bZ;
      // 32d: putfield a/MO.S La/bZ;
      // 330: aload 0
      // 331: new java/util/concurrent/CopyOnWriteArrayList
      // 334: dup
      // 335: invokespecial java/util/concurrent/CopyOnWriteArrayList.<init> ()V
      // 338: putfield a/MO.O Ljava/util/concurrent/CopyOnWriteArrayList;
      // 33b: aload 0
      // 33c: aload 1
      // 33d: putfield a/MO.u La/Ak;
      // 340: aload 0
      // 341: getfield a/MO.a La/bE;
      // 344: aload 0
      // 345: lload 10
      // 347: iload 12
      // 349: i2b
      // 34a: invokedynamic run (La/MO;JB)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/MO.B (JB)V, ()V ]
      // 34f: ldc2_w 90538707525243734
      // 352: lload 2
      // 353: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: pop
      // 359: aload 0
      // 35a: getfield a/MO.B La/bE;
      // 35d: aload 0
      // 35e: lload 10
      // 360: iload 12
      // 362: i2b
      // 363: invokedynamic run (La/MO;JB)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/MO.B (JB)V, ()V ]
      // 368: ldc2_w 90538707525243734
      // 36b: lload 2
      // 36c: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 371: pop
      // 372: aload 0
      // 373: getfield a/MO.V La/bZ;
      // 376: aload 0
      // 377: lload 13
      // 379: invokedynamic run (La/MO;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/MO.R (J)V, ()V ]
      // 37e: ldc2_w 90078030740748776
      // 381: lload 2
      // 382: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 387: pop
      // 388: aload 0
      // 389: getfield a/MO.N La/bZ;
      // 38c: aload 0
      // 38d: lload 13
      // 38f: invokedynamic run (La/MO;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/MO.R (J)V, ()V ]
      // 394: ldc2_w 90078030740748776
      // 397: lload 2
      // 398: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: pop
      // 39e: aload 0
      // 39f: getfield a/MO.t La/bZ;
      // 3a2: aload 0
      // 3a3: lload 13
      // 3a5: invokedynamic run (La/MO;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/MO.R (J)V, ()V ]
      // 3aa: ldc2_w 90078030740748776
      // 3ad: lload 2
      // 3ae: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: pop
      // 3b4: aload 0
      // 3b5: getfield a/MO.K La/bZ;
      // 3b8: aload 0
      // 3b9: lload 13
      // 3bb: invokedynamic run (La/MO;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/MO.R (J)V, ()V ]
      // 3c0: ldc2_w 90078030740748776
      // 3c3: lload 2
      // 3c4: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: pop
      // 3ca: aload 0
      // 3cb: getfield a/MO.Z La/bZ;
      // 3ce: aload 0
      // 3cf: lload 13
      // 3d1: invokedynamic run (La/MO;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/MO.R (J)V, ()V ]
      // 3d6: ldc2_w 90078030740748776
      // 3d9: lload 2
      // 3da: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: pop
      // 3e0: aload 0
      // 3e1: getfield a/MO.R La/bZ;
      // 3e4: aload 0
      // 3e5: lload 13
      // 3e7: invokedynamic run (La/MO;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/MO.R (J)V, ()V ]
      // 3ec: ldc2_w 90078030740748776
      // 3ef: lload 2
      // 3f0: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: pop
      // 3f6: aload 0
      // 3f7: getfield a/MO.S La/bZ;
      // 3fa: aload 0
      // 3fb: lload 4
      // 3fd: invokedynamic run (La/MO;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/MO.F (J)V, ()V ]
      // 402: ldc2_w 90078030740748776
      // 405: lload 2
      // 406: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: pop
      // 40c: aload 0
      // 40d: getfield a/MO.u La/Ak;
      // 410: aload 0
      // 411: lload 15
      // 413: invokedynamic accept (La/MO;J)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/MO.I (JLa/CEr;)V, (La/CEr;)V ]
      // 418: invokeinterface a/Ak.P (Ljava/util/function/Consumer;)V 2
      // 41d: aload 19
      // 41f: ifnonnull 453
      // 422: ldc2_w 90735143315905312
      // 425: lload 2
      // 426: invokedynamic u (JJ)Z bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42b: ifeq 449
      // 42e: goto 43b
      // 431: ldc2_w 92202478508174593
      // 434: lload 2
      // 435: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: athrow
      // 43b: bipush 0
      // 43c: goto 44a
      // 43f: ldc2_w 92202478508174593
      // 442: lload 2
      // 443: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: athrow
      // 449: bipush 1
      // 44a: ldc2_w 93594142353540643
      // 44d: lload 2
      // 44e: invokedynamic u (ZJJ)V bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 453: return
      // try (337 -> 528): 529 java/lang/MatchException
      // try (524 -> 535): 535 java/lang/MatchException
   }

   public native void B(Runnable var1);

   public native boolean j();

   public int J() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MO.b J
      // 03: ldc2_w 108048098999886
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 8599804776518
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -652851189255373309
      // 13: lload 1
      // 14: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: lload 3
      // 1b: bipush 1
      // 1c: anewarray 4
      // 1f: dup_x2
      // 20: dup_x2
      // 21: pop
      // 22: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25: bipush 0
      // 26: swap
      // 27: aastore
      // 28: invokevirtual a/MO.e ([Ljava/lang/Object;)La/CJm;
      // 2b: astore 6
      // 2d: astore 5
      // 2f: aload 6
      // 31: aload 5
      // 33: ifnull 62
      // 36: ifnonnull 60
      // 39: goto 46
      // 3c: ldc2_w -651436953333851469
      // 3f: lload 1
      // 40: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: sipush 9170
      // 49: ldc2_w 9146067495391779474
      // 4c: lload 1
      // 4d: lxor
      // 4e: invokedynamic n (IJ)I bsm=a/MO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: goto 65
      // 56: ldc2_w -651436953333851469
      // 59: lload 1
      // 5a: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/MO.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 6
      // 62: invokevirtual a/CJm.G ()I
      // 65: ireturn
      // try (27 -> 31): 32 java/lang/MatchException
      // try (30 -> 42): 42 java/lang/MatchException
   }

   private native iZ l(Object[] var1);

   private native void k(Object[] var1);

   private native CJm e(Object[] var1);

   private native void n(Object[] var1);

   private native void I(long var1, CEr var3);

   public native void P(fr var1);

   private native void r(Object[] var1);

   private native void N(Object[] var1);

   public native CompletableFuture<fr> C();

   public native CompletableFuture<Boolean> R(String var1);

   public native CompletableFuture<Boolean> L(String var1);

   public native CompletableFuture<Boolean> Z(String var1);

   public native CompletableFuture<Boolean> z(String var1);

   public native CompletableFuture<Boolean> w(String var1);

   public native CompletableFuture<Boolean> h(String var1);

   public native CompletableFuture<Boolean> W(String var1);

   public native CompletableFuture<bl> o(OK var1);

   public native CompletableFuture<bl> S(List<Q9> var1);

   private native void x(Object[] var1);

   private native CompletableFuture B(Object[] var1);

   private native void B(long var1, byte var3);

   private native void R(long var1);

   private native void F(long var1);

   private native void B(Object[] var1);

   private void J(Object[] var1) {
      long var2 = (Long)var1[1];
      fr var4 = (fr)var1[0];
      var2 = b ^ var2;
      long var5 = var2 ^ 133047525910608L;
      long var7 = var2 ^ 44396405704553L;
      long var9 = var2 ^ 47845058070240L;
      String[] var10000 = c<"u">(2222785939102570027L, var2);
      Qz var12 = var4.R().v();
      String[] var11 = var10000;

      try {
         byte var10001;
         label42: {
            label41: {
               try {
                  this.j = (boolean)b<"n">(24478, 426735015870058198L ^ var2);
                  bZ var10002 = this.V;
                  this.z(new Object[]{var5, var10002, var12.o()});
                  var10002 = this.N;
                  this.z(new Object[]{var5, var10002, var12.q()});
                  this.G(new Object[]{this.t, var12.P(), var7});
                  this.G(new Object[]{this.K, var12.v(), var7});
                  this.G(new Object[]{this.Z, var12.C(), var7});
                  this.Q(new Object[]{this.R, var9, var12.K()});
                  var19 = this.S;
                  var10001 = var4.M().N();
                  if (var11 == null) {
                     break label42;
                  }

                  if (var10001 != 0) {
                     break label41;
                  }
               } catch (MatchException var16) {
                  throw c<"u">(var16, 2224169977017397915L, var2);
               }

               var10001 = 1;
               break label42;
            }

            var10001 = 0;
         }

         c<"U">(var19, var10001, 2223403228768875483L, var2);
      } finally {
         this.j = (boolean)b<"n">(3498, 6351864240768457896L ^ var2);
      }
   }

   private native Qz s(Object[] var1);

   private native void z(Object[] var1);

   private native void G(Object[] var1);

   private native void Q(Object[] var1);

   private native dt t(Object[] var1);

   private native dt A(Object[] var1);

   private CEm J(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = b ^ var3;

      try {
         if (c<"U">((bZ)var1[1], -5975822052925620055L, var3) == 1) {
            return CEm.d;
         }
      } catch (MatchException var5) {
         throw c<"u">(var5, -5976065895670857386L, var3);
      }

      return CEm.y;
   }

   private static native bZ Q(Object[] var0);

   private static native bZ c(Object[] var0);

   private static native bZ Z(Object[] var0);

   private native void C(Object[] var1);

   @Generated
   public native Ak j();

   @Generated
   public native fr B();

   @Generated
   public native bE L();

   @Generated
   public native bE F();

   @Generated
   public native bZ z();

   @Generated
   public native bZ u();

   @Generated
   public native bZ D();

   @Generated
   public native bZ O();

   @Generated
   public native bZ Q();

   @Generated
   public native bZ o();

   @Generated
   public native bZ v();

   @Generated
   public native CopyOnWriteArrayList<Runnable> Q();

   @Generated
   public native boolean t();

   @Generated
   public native boolean r();

   public static void X(String[] var0) {
      W = var0;
   }

   public static String[] V() {
      return W;
   }

   static {
      Loader.initClass(MO.class);
      _37e78d3af43aebe55a4c3cabd8dedf42();
   }

   private static native MatchException a(MatchException var0);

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

   private static native void _37e78d3af43aebe55a4c3cabd8dedf42();
}
