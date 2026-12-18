package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class MB {
   private static final double k = 1.0;
   private static final double P = 4.0;
   private static final double f = 0.499;
   private final DG p = new DG();
   private static final long a = odd.JQ(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[61];
   private static final String[] g = new String[61];

   public List<yc> W(List<Es> param1, Gz param2, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/MB.a J
      // 003: ldc2_w 124717673020020
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 15015201287923
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 18330975039858
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 110446382446976
      // 01d: lxor
      // 01e: lstore 11
      // 020: dup2
      // 021: ldc2_w 38264623556166
      // 024: lxor
      // 025: lstore 13
      // 027: pop2
      // 028: ldc2_w 2773519741287838573
      // 02b: lload 5
      // 02d: invokedynamic º (JJ)[I bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aload 2
      // 033: ldc2_w 2773029473171860605
      // 036: lload 5
      // 038: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: dstore 16
      // 03f: astore 15
      // 041: dload 16
      // 043: invokestatic java/lang/Double.isFinite (D)Z
      // 046: dup
      // 047: istore 33
      // 049: aload 15
      // 04b: ifnonnull 096
      // 04e: ifeq 077
      // 051: goto 05f
      // 054: ldc2_w 2772740813617499332
      // 057: lload 5
      // 059: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: iload 33
      // 061: sipush 10147
      // 064: ldc2_w 266043274532458070
      // 067: lload 5
      // 069: lxor
      // 06a: invokedynamic w (IJ)I bsm=a/MB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ixor
      // 070: istore 34
      // 072: aload 15
      // 074: ifnull 3b5
      // 077: iload 33
      // 079: sipush 11460
      // 07c: ldc2_w 6109687774952654131
      // 07f: lload 5
      // 081: lxor
      // 082: invokedynamic w (IJ)I bsm=a/MB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ixor
      // 088: goto 096
      // 08b: ldc2_w 2772740813617499332
      // 08e: lload 5
      // 090: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: istore 34
      // 098: aload 15
      // 09a: ifnull 3b5
      // 09d: dload 16
      // 09f: invokestatic java/lang/Math.abs (D)D
      // 0a2: ldc2_w 1.0E-12
      // 0a5: dcmpg
      // 0a6: aload 15
      // 0a8: ifnonnull 0f6
      // 0ab: goto 0b9
      // 0ae: ldc2_w 2772740813617499332
      // 0b1: lload 5
      // 0b3: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: dup
      // 0ba: istore 33
      // 0bc: ifgt 0d7
      // 0bf: iload 33
      // 0c1: sipush 15155
      // 0c4: ldc2_w 5273114121071334087
      // 0c7: lload 5
      // 0c9: lxor
      // 0ca: invokedynamic w (IJ)I bsm=a/MB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ixor
      // 0d0: istore 34
      // 0d2: aload 15
      // 0d4: ifnull 3b5
      // 0d7: iload 33
      // 0d9: sipush 12807
      // 0dc: ldc2_w 243206168142552049
      // 0df: lload 5
      // 0e1: lxor
      // 0e2: invokedynamic w (IJ)I bsm=a/MB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ixor
      // 0e8: goto 0f6
      // 0eb: ldc2_w 2772740813617499332
      // 0ee: lload 5
      // 0f0: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: istore 34
      // 0f8: aload 15
      // 0fa: ifnull 3b5
      // 0fd: aload 0
      // 0fe: aload 0
      // 0ff: getfield a/MB.p La/DG;
      // 102: aload 1
      // 103: ldc2_w 2773180325967576630
      // 106: lload 5
      // 108: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: lload 11
      // 10f: dconst_1
      // 110: bipush 3
      // 111: anewarray 4
      // 114: dup_x2
      // 115: dup_x2
      // 116: pop
      // 117: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11a: bipush 2
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 1
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: bipush 0
      // 129: swap
      // 12a: aastore
      // 12b: ldc2_w 2772358371384157721
      // 12e: lload 5
      // 130: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: areturn
      // 136: aload 2
      // 137: ldc2_w 2772678118812814359
      // 13a: lload 5
      // 13c: invokedynamic Â (Ljava/lang/Object;JJ)La/Gz; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: astore 18
      // 143: aload 0
      // 144: aload 1
      // 145: lload 9
      // 147: bipush 2
      // 148: anewarray 4
      // 14b: dup_x2
      // 14c: dup_x2
      // 14d: pop
      // 14e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 151: bipush 1
      // 152: swap
      // 153: aastore
      // 154: dup_x1
      // 155: swap
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: ldc2_w 2772564636978195006
      // 15c: lload 5
      // 15e: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)[Z bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: astore 19
      // 165: dload 3
      // 166: dconst_0
      // 167: invokestatic java/lang/Math.max (DD)D
      // 16a: dstore 20
      // 16c: dconst_1
      // 16d: dload 20
      // 16f: dconst_1
      // 170: ddiv
      // 171: invokestatic java/lang/Math.min (DD)D
      // 174: dstore 22
      // 176: ldc2_w 0.5
      // 179: dload 20
      // 17b: ldc2_w 0.5
      // 17e: dsub
      // 17f: dload 20
      // 181: ldc2_w 0.499
      // 184: dmul
      // 185: invokestatic java/lang/Math.min (DD)D
      // 188: invokestatic java/lang/Math.min (DD)D
      // 18b: dstore 24
      // 18d: new java/util/ArrayList
      // 190: dup
      // 191: aload 1
      // 192: invokeinterface java/util/List.size ()I 1
      // 197: invokespecial java/util/ArrayList.<init> (I)V
      // 19a: astore 26
      // 19c: new java/util/ArrayList
      // 19f: dup
      // 1a0: aload 1
      // 1a1: invokeinterface java/util/List.size ()I 1
      // 1a6: invokespecial java/util/ArrayList.<init> (I)V
      // 1a9: astore 27
      // 1ab: new java/util/ArrayList
      // 1ae: dup
      // 1af: invokespecial java/util/ArrayList.<init> ()V
      // 1b2: astore 28
      // 1b4: bipush 0
      // 1b5: istore 29
      // 1b7: iload 29
      // 1b9: aload 1
      // 1ba: invokeinterface java/util/List.size ()I 1
      // 1bf: if_icmpge 324
      // 1c2: aload 1
      // 1c3: iload 29
      // 1c5: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1ca: checkcast a/Es
      // 1cd: astore 30
      // 1cf: aload 15
      // 1d1: ifnonnull 366
      // 1d4: aload 0
      // 1d5: lload 7
      // 1d7: aload 30
      // 1d9: aload 2
      // 1da: aload 18
      // 1dc: aload 19
      // 1de: iload 29
      // 1e0: baload
      // 1e1: dload 24
      // 1e3: dload 22
      // 1e5: bipush 7
      // 1e7: anewarray 4
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f0: bipush 6
      // 1f2: swap
      // 1f3: aastore
      // 1f4: dup_x2
      // 1f5: dup_x2
      // 1f6: pop
      // 1f7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1fa: bipush 5
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 202: bipush 4
      // 203: swap
      // 204: aastore
      // 205: dup_x1
      // 206: swap
      // 207: bipush 3
      // 208: swap
      // 209: aastore
      // 20a: dup_x1
      // 20b: swap
      // 20c: bipush 2
      // 20d: swap
      // 20e: aastore
      // 20f: dup_x1
      // 210: swap
      // 211: bipush 1
      // 212: swap
      // 213: aastore
      // 214: dup_x2
      // 215: dup_x2
      // 216: pop
      // 217: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21a: bipush 0
      // 21b: swap
      // 21c: aastore
      // 21d: ldc2_w 2773738100882323496
      // 220: lload 5
      // 222: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/yQ; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: astore 31
      // 229: aload 15
      // 22b: ifnonnull 259
      // 22e: aload 31
      // 230: ifnonnull 25e
      // 233: goto 241
      // 236: ldc2_w 2772740813617499332
      // 239: lload 5
      // 23b: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: athrow
      // 241: aload 26
      // 243: aload 30
      // 245: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 24a: pop
      // 24b: goto 259
      // 24e: ldc2_w 2772740813617499332
      // 251: lload 5
      // 253: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: athrow
      // 259: aload 15
      // 25b: ifnull 31c
      // 25e: new a/Es
      // 261: dup
      // 262: aload 31
      // 264: ldc2_w 2773916803466639749
      // 267: lload 5
      // 269: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: bipush 1
      // 26f: invokespecial a/Es.<init> (Ljava/util/List;Z)V
      // 272: astore 32
      // 274: aload 31
      // 276: ldc2_w 2773626015786662252
      // 279: lload 5
      // 27b: invokedynamic Â (Ljava/lang/Object;JJ)Z bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: aload 15
      // 282: ifnonnull 311
      // 285: ifeq 2fa
      // 288: goto 296
      // 28b: ldc2_w 2772740813617499332
      // 28e: lload 5
      // 290: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: athrow
      // 296: aload 28
      // 298: aload 0
      // 299: aload 0
      // 29a: getfield a/MB.p La/DG;
      // 29d: aload 32
      // 29f: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 2a2: ldc2_w 2773180325967576630
      // 2a5: lload 5
      // 2a7: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: aload 31
      // 2ae: ldc2_w 2772441572481431001
      // 2b1: lload 5
      // 2b3: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: lload 11
      // 2ba: dup2_x2
      // 2bb: pop2
      // 2bc: bipush 3
      // 2bd: anewarray 4
      // 2c0: dup_x2
      // 2c1: dup_x2
      // 2c2: pop
      // 2c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2c6: bipush 2
      // 2c7: swap
      // 2c8: aastore
      // 2c9: dup_x2
      // 2ca: dup_x2
      // 2cb: pop
      // 2cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2cf: bipush 1
      // 2d0: swap
      // 2d1: aastore
      // 2d2: dup_x1
      // 2d3: swap
      // 2d4: bipush 0
      // 2d5: swap
      // 2d6: aastore
      // 2d7: ldc2_w 2772358371384157721
      // 2da: lload 5
      // 2dc: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 2e6: pop
      // 2e7: aload 15
      // 2e9: ifnull 312
      // 2ec: goto 2fa
      // 2ef: ldc2_w 2772740813617499332
      // 2f2: lload 5
      // 2f4: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: athrow
      // 2fa: aload 26
      // 2fc: aload 32
      // 2fe: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 303: goto 311
      // 306: ldc2_w 2772740813617499332
      // 309: lload 5
      // 30b: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: athrow
      // 311: pop
      // 312: aload 27
      // 314: aload 31
      // 316: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 31b: pop
      // 31c: iinc 29 1
      // 31f: aload 15
      // 321: ifnull 1b7
      // 324: aload 28
      // 326: aload 0
      // 327: aload 0
      // 328: getfield a/MB.p La/DG;
      // 32b: aload 26
      // 32d: ldc2_w 2773180325967576630
      // 330: lload 5
      // 332: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: lload 11
      // 339: dload 22
      // 33b: bipush 3
      // 33c: anewarray 4
      // 33f: dup_x2
      // 340: dup_x2
      // 341: pop
      // 342: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 345: bipush 2
      // 346: swap
      // 347: aastore
      // 348: dup_x2
      // 349: dup_x2
      // 34a: pop
      // 34b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34e: bipush 1
      // 34f: swap
      // 350: aastore
      // 351: dup_x1
      // 352: swap
      // 353: bipush 0
      // 354: swap
      // 355: aastore
      // 356: ldc2_w 2772358371384157721
      // 359: lload 5
      // 35b: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 360: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 365: pop
      // 366: aload 27
      // 368: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 36d: astore 29
      // 36f: aload 29
      // 371: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 376: ifeq 3b2
      // 379: aload 29
      // 37b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 380: checkcast a/yQ
      // 383: astore 30
      // 385: aload 15
      // 387: aload 0
      // 388: aload 28
      // 38a: aload 30
      // 38c: lload 13
      // 38e: bipush 3
      // 38f: anewarray 4
      // 392: dup_x2
      // 393: dup_x2
      // 394: pop
      // 395: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 398: bipush 2
      // 399: swap
      // 39a: aastore
      // 39b: dup_x1
      // 39c: swap
      // 39d: bipush 1
      // 39e: swap
      // 39f: aastore
      // 3a0: dup_x1
      // 3a1: swap
      // 3a2: bipush 0
      // 3a3: swap
      // 3a4: aastore
      // 3a5: ldc2_w 2772858436360854747
      // 3a8: lload 5
      // 3aa: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3af: ifnull 36f
      // 3b2: aload 28
      // 3b4: areturn
      // 3b5: iload 34
      // 3b7: iload 33
      // 3b9: ixor
      // 3ba: sipush 10147
      // 3bd: ldc2_w 266043274532458070
      // 3c0: lload 5
      // 3c2: lxor
      // 3c3: invokedynamic w (IJ)I bsm=a/MB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: ixor
      // 3c9: tableswitch 31 0 3 -812 -659 -716 -716
      // 3e8: aconst_null
      // 3e9: athrow
      // try (35 -> 38): 39 a/Pl
      // try (51 -> 60): 61 a/Pl
      // try (66 -> 74): 75 a/Pl
      // try (90 -> 99): 100 a/Pl
      // try (274 -> 278): 279 a/Pl
      // try (276 -> 287): 288 a/Pl
      // try (303 -> 310): 311 a/Pl
      // try (309 -> 359): 360 a/Pl
      // try (315 -> 367): 368 a/Pl
   }

   private boolean[] v(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/util/List
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/MB.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 108709478387466
      // 01e: lxor
      // 01f: lstore 5
      // 021: dup2
      // 022: ldc2_w 14212089686180
      // 025: lxor
      // 026: lstore 7
      // 028: dup2
      // 029: ldc2_w 83881519596749
      // 02c: lxor
      // 02d: lstore 9
      // 02f: pop2
      // 030: ldc2_w -8427383341860053477
      // 033: lload 3
      // 034: invokedynamic º (JJ)[I bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 2
      // 03a: invokeinterface java/util/List.size ()I 1
      // 03f: anewarray 242
      // 042: astore 12
      // 044: astore 11
      // 046: bipush 0
      // 047: istore 13
      // 049: iload 13
      // 04b: aload 2
      // 04c: invokeinterface java/util/List.size ()I 1
      // 051: if_icmpge 0f7
      // 054: aload 2
      // 055: lload 3
      // 056: lconst_1
      // 057: lcmp
      // 058: ifle 067
      // 05b: aload 11
      // 05d: ifnonnull 0f8
      // 060: iload 13
      // 062: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 067: checkcast a/Es
      // 06a: astore 14
      // 06c: aload 11
      // 06e: lload 3
      // 06f: lconst_1
      // 070: lcmp
      // 071: iflt 0f4
      // 074: ifnonnull 0f2
      // 077: aload 14
      // 079: ldc2_w -8427611845117683483
      // 07c: lload 3
      // 07d: invokedynamic Â (Ljava/lang/Object;JJ)Z bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ifeq 0ef
      // 085: goto 092
      // 088: ldc2_w -8427168289675042382
      // 08b: lload 3
      // 08c: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 14
      // 094: ldc2_w -8428241981625673256
      // 097: lload 3
      // 098: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: invokeinterface java/util/List.size ()I 1
      // 0a2: bipush 3
      // 0a3: if_icmplt 0ef
      // 0a6: goto 0b3
      // 0a9: ldc2_w -8427168289675042382
      // 0ac: lload 3
      // 0ad: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 12
      // 0b5: iload 13
      // 0b7: aload 14
      // 0b9: ldc2_w -8428241981625673256
      // 0bc: lload 3
      // 0bd: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: lload 7
      // 0c4: dup2_x1
      // 0c5: pop2
      // 0c6: bipush 2
      // 0c7: anewarray 4
      // 0ca: dup_x1
      // 0cb: swap
      // 0cc: bipush 1
      // 0cd: swap
      // 0ce: aastore
      // 0cf: dup_x2
      // 0d0: dup_x2
      // 0d1: pop
      // 0d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d5: bipush 0
      // 0d6: swap
      // 0d7: aastore
      // 0d8: ldc2_w -8430449890098425385
      // 0db: lload 3
      // 0dc: invokedynamic º (Ljava/lang/Object;JJ)[D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aastore
      // 0e2: goto 0ef
      // 0e5: ldc2_w -8427168289675042382
      // 0e8: lload 3
      // 0e9: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: iinc 13 1
      // 0f2: aload 11
      // 0f4: ifnull 049
      // 0f7: aload 2
      // 0f8: invokeinterface java/util/List.size ()I 1
      // 0fd: newarray 4
      // 0ff: astore 13
      // 101: bipush 0
      // 102: istore 14
      // 104: iload 14
      // 106: aload 2
      // 107: invokeinterface java/util/List.size ()I 1
      // 10c: if_icmpge 31c
      // 10f: aload 2
      // 110: iload 14
      // 112: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 117: checkcast a/Es
      // 11a: astore 15
      // 11c: aload 11
      // 11e: lload 3
      // 11f: lconst_1
      // 120: lcmp
      // 121: ifle 319
      // 124: ifnonnull 317
      // 127: aload 15
      // 129: ldc2_w -8427611845117683483
      // 12c: lload 3
      // 12d: invokedynamic Â (Ljava/lang/Object;JJ)Z bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ifeq 314
      // 135: goto 142
      // 138: ldc2_w -8427168289675042382
      // 13b: lload 3
      // 13c: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: aload 15
      // 144: aload 11
      // 146: ifnonnull 1ab
      // 149: goto 156
      // 14c: ldc2_w -8427168289675042382
      // 14f: lload 3
      // 150: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: ldc2_w -8428241981625673256
      // 159: ldc2_w -239745731050154581
      // 15c: lload 3
      // 15d: lcmp
      // 15e: ifgt 193
      // 161: lload 3
      // 162: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: invokeinterface java/util/List.isEmpty ()Z 1
      // 16c: ifeq 18e
      // 16f: goto 17c
      // 172: ldc2_w -8427168289675042382
      // 175: lload 3
      // 176: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: aload 11
      // 17e: ifnull 314
      // 181: goto 18e
      // 184: ldc2_w -8427168289675042382
      // 187: lload 3
      // 188: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: aload 15
      // 190: ldc2_w -8428241981625673256
      // 193: lload 3
      // 194: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 19e: goto 1ab
      // 1a1: ldc2_w -8427168289675042382
      // 1a4: lload 3
      // 1a5: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: checkcast a/pL
      // 1ae: astore 16
      // 1b0: bipush 0
      // 1b1: istore 17
      // 1b3: bipush 0
      // 1b4: istore 18
      // 1b6: iload 18
      // 1b8: aload 2
      // 1b9: invokeinterface java/util/List.size ()I 1
      // 1be: if_icmpge 2d6
      // 1c1: aload 11
      // 1c3: ifnonnull 317
      // 1c6: iload 18
      // 1c8: iload 14
      // 1ca: if_icmpeq 2ce
      // 1cd: goto 1da
      // 1d0: ldc2_w -8427168289675042382
      // 1d3: lload 3
      // 1d4: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: athrow
      // 1da: aload 12
      // 1dc: ldc2_w -8590531093752261188
      // 1df: lload 3
      // 1e0: lcmp
      // 1e1: ifgt 232
      // 1e4: aload 11
      // 1e6: ifnonnull 232
      // 1e9: goto 1f6
      // 1ec: ldc2_w -8427168289675042382
      // 1ef: lload 3
      // 1f0: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: athrow
      // 1f6: iload 18
      // 1f8: aaload
      // 1f9: ifnonnull 223
      // 1fc: goto 209
      // 1ff: ldc2_w -8427168289675042382
      // 202: lload 3
      // 203: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: aload 11
      // 20b: lload 3
      // 20c: ldc2_w 5762109378260666014
      // 20f: lcmp
      // 210: ifgt 2d3
      // 213: ifnull 2ce
      // 216: goto 223
      // 219: ldc2_w -8427168289675042382
      // 21c: lload 3
      // 21d: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: athrow
      // 223: aload 12
      // 225: goto 232
      // 228: ldc2_w -8427168289675042382
      // 22b: lload 3
      // 22c: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: iload 18
      // 234: aaload
      // 235: lconst_0
      // 236: lload 3
      // 237: lcmp
      // 238: ifge 289
      // 23b: aload 11
      // 23d: ifnonnull 289
      // 240: lload 9
      // 242: aload 16
      // 244: bipush 3
      // 245: anewarray 4
      // 248: dup_x1
      // 249: swap
      // 24a: bipush 2
      // 24b: swap
      // 24c: aastore
      // 24d: dup_x2
      // 24e: dup_x2
      // 24f: pop
      // 250: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 253: bipush 1
      // 254: swap
      // 255: aastore
      // 256: dup_x1
      // 257: swap
      // 258: bipush 0
      // 259: swap
      // 25a: aastore
      // 25b: ldc2_w -8426593686722034501
      // 25e: lload 3
      // 25f: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: ifeq 2ce
      // 267: goto 274
      // 26a: ldc2_w -8427168289675042382
      // 26d: lload 3
      // 26e: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: athrow
      // 274: aload 2
      // 275: iload 18
      // 277: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 27c: goto 289
      // 27f: ldc2_w -8427168289675042382
      // 282: lload 3
      // 283: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: athrow
      // 289: checkcast a/Es
      // 28c: ldc2_w -8428241981625673256
      // 28f: lload 3
      // 290: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: lload 5
      // 297: dup2_x1
      // 298: pop2
      // 299: aload 16
      // 29b: bipush 3
      // 29c: anewarray 4
      // 29f: dup_x1
      // 2a0: swap
      // 2a1: bipush 2
      // 2a2: swap
      // 2a3: aastore
      // 2a4: dup_x1
      // 2a5: swap
      // 2a6: bipush 1
      // 2a7: swap
      // 2a8: aastore
      // 2a9: dup_x2
      // 2aa: dup_x2
      // 2ab: pop
      // 2ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2af: bipush 0
      // 2b0: swap
      // 2b1: aastore
      // 2b2: ldc2_w -8428102197697143200
      // 2b5: lload 3
      // 2b6: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: ifeq 2ce
      // 2be: iinc 17 1
      // 2c1: goto 2ce
      // 2c4: ldc2_w -8427168289675042382
      // 2c7: lload 3
      // 2c8: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: athrow
      // 2ce: iinc 18 1
      // 2d1: aload 11
      // 2d3: ifnull 1b6
      // 2d6: lload 3
      // 2d7: lconst_1
      // 2d8: lcmp
      // 2d9: iflt 1c1
      // 2dc: aload 13
      // 2de: iload 14
      // 2e0: iload 17
      // 2e2: ldc2_w 3850998197985246354
      // 2e5: lload 3
      // 2e6: lcmp
      // 2e7: iflt 2f1
      // 2ea: aload 11
      // 2ec: ifnonnull 30f
      // 2ef: bipush 2
      // 2f0: irem
      // 2f1: ifeq 312
      // 2f4: goto 301
      // 2f7: ldc2_w -8427168289675042382
      // 2fa: lload 3
      // 2fb: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: athrow
      // 301: bipush 1
      // 302: goto 30f
      // 305: ldc2_w -8427168289675042382
      // 308: lload 3
      // 309: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: athrow
      // 30f: goto 313
      // 312: bipush 0
      // 313: bastore
      // 314: iinc 14 1
      // 317: aload 11
      // 319: ifnull 104
      // 31c: aload 13
      // 31e: lconst_0
      // 31f: lload 3
      // 320: lcmp
      // 321: ifgt 117
      // 324: areturn
      // try (56 -> 67): 68 a/Pl
      // try (62 -> 79): 80 a/Pl
      // try (72 -> 111): 112 a/Pl
      // try (134 -> 145): 146 a/Pl
      // try (140 -> 153): 154 a/Pl
      // try (150 -> 167): 168 a/Pl
      // try (158 -> 174): 175 a/Pl
      // try (172 -> 184): 185 a/Pl
      // try (199 -> 204): 205 a/Pl
      // try (201 -> 216): 217 a/Pl
      // try (209 -> 224): 225 a/Pl
      // try (221 -> 235): 236 a/Pl
      // try (229 -> 241): 242 a/Pl
      // try (246 -> 279): 280 a/Pl
      // try (254 -> 287): 288 a/Pl
      // try (292 -> 324): 325 a/Pl
      // try (332 -> 348): 349 a/Pl
      // try (345 -> 354): 355 a/Pl
   }

   private @Nullable yQ U(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 10
      // 00c: dup
      // 00d: bipush 5
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 4
      // 017: dup
      // 018: bipush 0
      // 019: aaload
      // 01a: checkcast java/lang/Long
      // 01d: invokevirtual java/lang/Long.longValue ()J
      // 020: lstore 8
      // 022: dup
      // 023: bipush 2
      // 024: aaload
      // 025: checkcast a/Gz
      // 028: astore 3
      // 029: dup
      // 02a: bipush 1
      // 02b: aaload
      // 02c: checkcast a/Es
      // 02f: astore 11
      // 031: dup
      // 032: bipush 3
      // 033: aaload
      // 034: checkcast a/Gz
      // 037: astore 2
      // 038: dup
      // 039: bipush 6
      // 03b: aaload
      // 03c: checkcast java/lang/Double
      // 03f: invokevirtual java/lang/Double.doubleValue ()D
      // 042: dstore 6
      // 044: pop
      // 045: getstatic a/MB.a J
      // 048: lload 8
      // 04a: lxor
      // 04b: lstore 8
      // 04d: lload 8
      // 04f: dup2
      // 050: ldc2_w 4124508228800
      // 053: lxor
      // 054: lstore 12
      // 056: dup2
      // 057: ldc2_w 30627192200377
      // 05a: lxor
      // 05b: lstore 14
      // 05d: dup2
      // 05e: ldc2_w 51291141473634
      // 061: lxor
      // 062: lstore 16
      // 064: dup2
      // 065: ldc2_w 68912072212235
      // 068: lxor
      // 069: lstore 18
      // 06b: pop2
      // 06c: ldc2_w -3131419510555328102
      // 06f: lload 8
      // 071: invokedynamic º (JJ)[I bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: astore 20
      // 078: aload 11
      // 07a: aload 20
      // 07c: ifnonnull 0a9
      // 07f: ldc2_w -3131683279269361820
      // 082: lload 8
      // 084: invokedynamic Â (Ljava/lang/Object;JJ)Z bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ifne 0a7
      // 08c: goto 09a
      // 08f: ldc2_w -3130650328001151437
      // 092: lload 8
      // 094: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aconst_null
      // 09b: areturn
      // 09c: ldc2_w -3130650328001151437
      // 09f: lload 8
      // 0a1: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 11
      // 0a9: ldc2_w -3131757002068949415
      // 0ac: lload 8
      // 0ae: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: lload 12
      // 0b5: dup2_x1
      // 0b6: pop2
      // 0b7: ldc2_w -3130178550467436819
      // 0ba: lload 8
      // 0bc: invokedynamic º (JLjava/lang/Object;JJ)Ljava/util/List; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: astore 21
      // 0c3: aload 21
      // 0c5: aload 20
      // 0c7: ifnonnull 10a
      // 0ca: invokeinterface java/util/List.size ()I 1
      // 0cf: bipush 3
      // 0d0: if_icmpge 0ee
      // 0d3: goto 0e1
      // 0d6: ldc2_w -3130650328001151437
      // 0d9: lload 8
      // 0db: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aconst_null
      // 0e2: areturn
      // 0e3: ldc2_w -3130650328001151437
      // 0e6: lload 8
      // 0e8: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 21
      // 0f0: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 0f5: aload 3
      // 0f6: dup
      // 0f7: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0fa: pop
      // 0fb: invokedynamic apply (La/Gz;)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Gz.S (La/pL;)La/pL;, (La/pL;)La/pL; ]
      // 100: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 105: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 10a: astore 22
      // 10c: lload 18
      // 10e: aload 22
      // 110: bipush 2
      // 111: anewarray 4
      // 114: dup_x1
      // 115: swap
      // 116: bipush 1
      // 117: swap
      // 118: aastore
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11f: bipush 0
      // 120: swap
      // 121: aastore
      // 122: ldc2_w -3130821784977931398
      // 125: lload 8
      // 127: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: dstore 23
      // 12e: dload 23
      // 130: invokestatic java/lang/Math.abs (D)D
      // 133: ldc2_w 1.0E-12
      // 136: dcmpg
      // 137: aload 20
      // 139: ifnonnull 161
      // 13c: ifgt 15a
      // 13f: goto 14d
      // 142: ldc2_w -3130650328001151437
      // 145: lload 8
      // 147: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aconst_null
      // 14e: areturn
      // 14f: ldc2_w -3130650328001151437
      // 152: lload 8
      // 154: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: aload 22
      // 15c: invokeinterface java/util/List.size ()I 1
      // 161: istore 25
      // 163: new java/util/ArrayList
      // 166: dup
      // 167: iload 25
      // 169: invokespecial java/util/ArrayList.<init> (I)V
      // 16c: astore 26
      // 16e: bipush 0
      // 16f: istore 27
      // 171: iload 27
      // 173: iload 25
      // 175: if_icmpge 227
      // 178: aload 22
      // 17a: iload 27
      // 17c: bipush 1
      // 17d: isub
      // 17e: iload 25
      // 180: iadd
      // 181: iload 25
      // 183: irem
      // 184: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 189: checkcast a/pL
      // 18c: astore 28
      // 18e: lconst_1
      // 18f: lload 8
      // 191: aload 22
      // 193: iload 27
      // 195: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 19a: checkcast a/pL
      // 19d: astore 29
      // 19f: aload 22
      // 1a1: iload 27
      // 1a3: bipush 1
      // 1a4: iadd
      // 1a5: iload 25
      // 1a7: irem
      // 1a8: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1ad: checkcast a/pL
      // 1b0: astore 30
      // 1b2: lcmp
      // 1b3: ifgt 208
      // 1b6: aload 26
      // 1b8: aload 20
      // 1ba: ifnonnull 230
      // 1bd: aload 0
      // 1be: aload 28
      // 1c0: lload 16
      // 1c2: aload 29
      // 1c4: aload 30
      // 1c6: dload 23
      // 1c8: iload 10
      // 1ca: bipush 6
      // 1cc: anewarray 4
      // 1cf: dup_x1
      // 1d0: swap
      // 1d1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1d4: bipush 5
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x2
      // 1d8: dup_x2
      // 1d9: pop
      // 1da: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1dd: bipush 4
      // 1de: swap
      // 1df: aastore
      // 1e0: dup_x1
      // 1e1: swap
      // 1e2: bipush 3
      // 1e3: swap
      // 1e4: aastore
      // 1e5: dup_x1
      // 1e6: swap
      // 1e7: bipush 2
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f0: bipush 1
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x1
      // 1f4: swap
      // 1f5: bipush 0
      // 1f6: swap
      // 1f7: aastore
      // 1f8: ldc2_w -3131073691960035900
      // 1fb: lload 8
      // 1fd: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 207: pop
      // 208: aload 20
      // 20a: iinc 27 1
      // 20d: ifnull 171
      // 210: ldc2_w 3929079507289875053
      // 213: lload 8
      // 215: lcmp
      // 216: ifle 1b6
      // 219: goto 227
      // 21c: ldc2_w -3130650328001151437
      // 21f: lload 8
      // 221: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: new java/util/ArrayList
      // 22a: dup
      // 22b: iload 25
      // 22d: invokespecial java/util/ArrayList.<init> (I)V
      // 230: astore 27
      // 232: new java/util/ArrayList
      // 235: dup
      // 236: iload 25
      // 238: invokespecial java/util/ArrayList.<init> (I)V
      // 23b: astore 28
      // 23d: bipush 0
      // 23e: istore 29
      // 240: iload 29
      // 242: iload 25
      // 244: if_icmpge 2df
      // 247: aload 27
      // 249: aload 22
      // 24b: iload 29
      // 24d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 252: checkcast a/pL
      // 255: aload 26
      // 257: iload 29
      // 259: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 25e: checkcast a/pL
      // 261: dload 4
      // 263: dconst_1
      // 264: ddiv
      // 265: ldc2_w -3130040197906666455
      // 268: lload 8
      // 26a: invokedynamic Â (Ljava/lang/Object;DJJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: ldc2_w -3130868081164216899
      // 272: lload 8
      // 274: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 27e: lload 8
      // 280: lconst_1
      // 281: lcmp
      // 282: ifle 304
      // 285: aload 20
      // 287: ifnonnull 304
      // 28a: pop
      // 28b: aload 20
      // 28d: aload 28
      // 28f: aload 22
      // 291: iload 29
      // 293: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 298: checkcast a/pL
      // 29b: aload 26
      // 29d: iload 29
      // 29f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 2a4: checkcast a/pL
      // 2a7: ldc2_w 0.5
      // 2aa: ldc2_w -3130040197906666455
      // 2ad: lload 8
      // 2af: invokedynamic Â (Ljava/lang/Object;DJJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: ldc2_w -3131331343584074338
      // 2b7: lload 8
      // 2b9: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2c3: pop
      // 2c4: iinc 29 1
      // 2c7: ifnull 240
      // 2ca: lload 8
      // 2cc: lconst_0
      // 2cd: lcmp
      // 2ce: ifle 247
      // 2d1: goto 2df
      // 2d4: ldc2_w -3130650328001151437
      // 2d7: lload 8
      // 2d9: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: athrow
      // 2df: lload 18
      // 2e1: aload 27
      // 2e3: bipush 2
      // 2e4: anewarray 4
      // 2e7: dup_x1
      // 2e8: swap
      // 2e9: bipush 1
      // 2ea: swap
      // 2eb: aastore
      // 2ec: dup_x2
      // 2ed: dup_x2
      // 2ee: pop
      // 2ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f2: bipush 0
      // 2f3: swap
      // 2f4: aastore
      // 2f5: ldc2_w -3130821784977931398
      // 2f8: lload 8
      // 2fa: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: dload 23
      // 301: dmul
      // 302: dconst_0
      // 303: dcmpg
      // 304: aload 20
      // 306: ifnonnull 31b
      // 309: ifgt 31e
      // 30c: goto 31a
      // 30f: ldc2_w -3130650328001151437
      // 312: lload 8
      // 314: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: athrow
      // 31a: bipush 1
      // 31b: goto 31f
      // 31e: bipush 0
      // 31f: istore 29
      // 321: aload 20
      // 323: ifnonnull 33d
      // 326: iload 29
      // 328: ifeq 366
      // 32b: goto 339
      // 32e: ldc2_w -3130650328001151437
      // 331: lload 8
      // 333: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: athrow
      // 339: aload 22
      // 33b: astore 27
      // 33d: lload 14
      // 33f: aload 22
      // 341: aload 28
      // 343: bipush 3
      // 344: anewarray 4
      // 347: dup_x1
      // 348: swap
      // 349: bipush 2
      // 34a: swap
      // 34b: aastore
      // 34c: dup_x1
      // 34d: swap
      // 34e: bipush 1
      // 34f: swap
      // 350: aastore
      // 351: dup_x2
      // 352: dup_x2
      // 353: pop
      // 354: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 357: bipush 0
      // 358: swap
      // 359: aastore
      // 35a: ldc2_w -3130278328621407005
      // 35d: lload 8
      // 35f: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 364: dstore 6
      // 366: new java/util/ArrayList
      // 369: dup
      // 36a: iload 25
      // 36c: invokespecial java/util/ArrayList.<init> (I)V
      // 36f: astore 30
      // 371: new java/util/ArrayList
      // 374: dup
      // 375: iload 25
      // 377: invokespecial java/util/ArrayList.<init> (I)V
      // 37a: astore 31
      // 37c: bipush 0
      // 37d: istore 32
      // 37f: iload 32
      // 381: iload 25
      // 383: if_icmpge 3cc
      // 386: aload 30
      // 388: aload 2
      // 389: aload 27
      // 38b: iload 32
      // 38d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 392: checkcast a/pL
      // 395: ldc2_w -3134270344025607300
      // 398: lload 8
      // 39a: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 3a4: pop
      // 3a5: aload 20
      // 3a7: aload 31
      // 3a9: aload 2
      // 3aa: aload 28
      // 3ac: iload 32
      // 3ae: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 3b3: checkcast a/pL
      // 3b6: ldc2_w -3134270344025607300
      // 3b9: lload 8
      // 3bb: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 3c5: pop
      // 3c6: iinc 32 1
      // 3c9: ifnull 37f
      // 3cc: lload 8
      // 3ce: ldc2_w 2347438681957837321
      // 3d1: lcmp
      // 3d2: ifge 3a5
      // 3d5: new a/yQ
      // 3d8: dup
      // 3d9: aload 30
      // 3db: aload 31
      // 3dd: dload 6
      // 3df: iload 29
      // 3e1: invokespecial a/yQ.<init> (Ljava/util/List;Ljava/util/List;DZ)V
      // 3e4: areturn
      // try (67 -> 74): 75 a/Pl
      // try (70 -> 81): 81 a/Pl
      // try (96 -> 102): 103 a/Pl
      // try (99 -> 109): 109 a/Pl
      // try (143 -> 150): 151 a/Pl
      // try (149 -> 157): 157 a/Pl
      // try (203 -> 258): 263 a/Pl
      // try (282 -> 329): 334 a/Pl
      // try (361 -> 364): 365 a/Pl
      // try (373 -> 377): 378 a/Pl
   }

   private static double O(Object[] var0) {
      List var2 = (List)var0[2];
      long var3 = (Long)var0[0];
      List var1 = (List)var0[1];
      var3 = a ^ var3;
      long var5 = var3 ^ 100985831702454L;
      double var7 = Math.abs(b<"º">(new Object[]{var5, var1}, 6066475523828319175L, var3));
      double var9 = Math.abs(b<"º">(new Object[]{var5, var2}, 6066475523828319175L, var3));
      return Math.clamp(2.0 * var7 / (var7 + var9), 0.0, 1.0);
   }

   private pL V(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast a/pL
      // 012: astore 8
      // 014: dup
      // 015: bipush 5
      // 016: aaload
      // 017: checkcast java/lang/Boolean
      // 01a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01d: istore 7
      // 01f: dup
      // 020: bipush 4
      // 021: aaload
      // 022: checkcast java/lang/Double
      // 025: invokevirtual java/lang/Double.doubleValue ()D
      // 028: dstore 2
      // 029: pop
      // 02a: getstatic a/MB.a J
      // 02d: lload 5
      // 02f: lxor
      // 030: lstore 5
      // 032: ldc2_w -8220012136860542724
      // 035: lload 5
      // 037: invokedynamic º (JJ)[I bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: aload 8
      // 03e: aload 1
      // 03f: bipush 0
      // 040: aaload
      // 041: checkcast a/pL
      // 044: ldc2_w -8220551350291706661
      // 047: lload 5
      // 049: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w -8221628280346323234
      // 051: lload 5
      // 053: invokedynamic Â (Ljava/lang/Object;JJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 11
      // 05a: astore 10
      // 05c: aload 1
      // 05d: bipush 3
      // 05e: aaload
      // 05f: checkcast a/pL
      // 062: aload 8
      // 064: ldc2_w -8220551350291706661
      // 067: lload 5
      // 069: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w -8221628280346323234
      // 071: lload 5
      // 073: invokedynamic Â (Ljava/lang/Object;JJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: astore 12
      // 07a: dload 2
      // 07b: aload 10
      // 07d: ifnonnull 0a4
      // 080: dconst_0
      // 081: dcmpl
      // 082: ifle 0a7
      // 085: goto 093
      // 088: ldc2_w -8220228112728742059
      // 08b: lload 5
      // 08d: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: ldc2_w -1.0
      // 096: goto 0a4
      // 099: ldc2_w -8220228112728742059
      // 09c: lload 5
      // 09e: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: goto 0a8
      // 0a7: dconst_1
      // 0a8: dstore 13
      // 0aa: iload 7
      // 0ac: ifeq 0b4
      // 0af: dload 13
      // 0b1: dneg
      // 0b2: dstore 13
      // 0b4: new a/pL
      // 0b7: dup
      // 0b8: aload 11
      // 0ba: ldc2_w -8219304522943015351
      // 0bd: lload 5
      // 0bf: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: dneg
      // 0c5: aload 11
      // 0c7: ldc2_w -8219657791453019467
      // 0ca: lload 5
      // 0cc: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: invokespecial a/pL.<init> (DD)V
      // 0d4: dload 13
      // 0d6: ldc2_w -8220884551026854577
      // 0d9: lload 5
      // 0db: invokedynamic Â (Ljava/lang/Object;DJJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: astore 15
      // 0e2: aload 10
      // 0e4: new a/pL
      // 0e7: dup
      // 0e8: aload 12
      // 0ea: ldc2_w -8219304522943015351
      // 0ed: lload 5
      // 0ef: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: dneg
      // 0f5: aload 12
      // 0f7: ldc2_w -8219657791453019467
      // 0fa: lload 5
      // 0fc: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: invokespecial a/pL.<init> (DD)V
      // 104: dload 13
      // 106: ldc2_w -8220884551026854577
      // 109: lload 5
      // 10b: invokedynamic Â (Ljava/lang/Object;DJJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: astore 16
      // 112: aload 15
      // 114: aload 16
      // 116: ldc2_w -8219888785282319112
      // 119: lload 5
      // 11b: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: astore 17
      // 122: ifnonnull 1b4
      // 125: aload 17
      // 127: ldc2_w -8221106379993713361
      // 12a: lload 5
      // 12c: lconst_0
      // 12d: lcmp
      // 12e: iflt 1ab
      // 131: lload 5
      // 133: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w 1.0E-9
      // 13b: dcmpg
      // 13c: ifgt 1a6
      // 13f: goto 14d
      // 142: ldc2_w -8220228112728742059
      // 145: lload 5
      // 147: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 16
      // 14f: aload 10
      // 151: ifnonnull 191
      // 154: goto 162
      // 157: ldc2_w -8220228112728742059
      // 15a: lload 5
      // 15c: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: ldc2_w -8221106379993713361
      // 165: lload 5
      // 167: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w 1.0E-9
      // 16f: dcmpl
      // 170: ifle 194
      // 173: goto 181
      // 176: ldc2_w -8220228112728742059
      // 179: lload 5
      // 17b: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: aload 16
      // 183: goto 191
      // 186: ldc2_w -8220228112728742059
      // 189: lload 5
      // 18b: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: athrow
      // 191: goto 196
      // 194: aload 15
      // 196: astore 18
      // 198: aload 18
      // 19a: dconst_1
      // 19b: ldc2_w -8220884551026854577
      // 19e: lload 5
      // 1a0: invokedynamic Â (Ljava/lang/Object;DJJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: areturn
      // 1a6: aload 17
      // 1a8: ldc2_w -8221628280346323234
      // 1ab: lload 5
      // 1ad: invokedynamic Â (Ljava/lang/Object;JJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: astore 17
      // 1b4: aload 17
      // 1b6: aload 16
      // 1b8: aload 10
      // 1ba: ifnonnull 1ec
      // 1bd: ldc2_w -8221106379993713361
      // 1c0: lload 5
      // 1c2: invokedynamic Â (Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: ldc2_w 1.0E-9
      // 1ca: dcmpl
      // 1cb: ifle 1ef
      // 1ce: goto 1dc
      // 1d1: ldc2_w -8220228112728742059
      // 1d4: lload 5
      // 1d6: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: aload 16
      // 1de: goto 1ec
      // 1e1: ldc2_w -8220228112728742059
      // 1e4: lload 5
      // 1e6: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: athrow
      // 1ec: goto 1f1
      // 1ef: aload 15
      // 1f1: ldc2_w -8219755362611104529
      // 1f4: lload 5
      // 1f6: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: invokestatic java/lang/Math.abs (D)D
      // 1fe: dstore 18
      // 200: dload 18
      // 202: aload 10
      // 204: ifnonnull 236
      // 207: ldc2_w 1.0E-6
      // 20a: lload 5
      // 20c: lconst_1
      // 20d: lcmp
      // 20e: iflt 235
      // 211: dcmpg
      // 212: ifgt 232
      // 215: goto 223
      // 218: ldc2_w -8220228112728742059
      // 21b: lload 5
      // 21d: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: athrow
      // 223: dconst_1
      // 224: goto 23c
      // 227: ldc2_w -8220228112728742059
      // 22a: lload 5
      // 22c: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: dconst_1
      // 233: dload 18
      // 235: ddiv
      // 236: ldc2_w 4.0
      // 239: invokestatic java/lang/Math.min (DD)D
      // 23c: dstore 20
      // 23e: aload 17
      // 240: dload 20
      // 242: ldc2_w -8220884551026854577
      // 245: lload 5
      // 247: invokedynamic Â (Ljava/lang/Object;DJJ)La/pL; bsm=a/MB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: areturn
      // try (57 -> 63): 64 a/Pl
      // try (60 -> 69): 70 a/Pl
      // try (123 -> 135): 136 a/Pl
      // try (124 -> 143): 144 a/Pl
      // try (140 -> 154): 155 a/Pl
      // try (148 -> 160): 161 a/Pl
      // try (179 -> 189): 190 a/Pl
      // try (183 -> 195): 196 a/Pl
      // try (207 -> 217): 218 a/Pl
      // try (210 -> 224): 224 a/Pl
   }

   private void t(Object[] var1) {
      yQ var5 = (yQ)var1[1];
      List var4 = (List)var1[0];
      long var2 = (Long)var1[2];
      var2 = a ^ var2;
      int[] var10000 = b<"º">(-7187786919392507601L, var2);
      int var7 = b<"Â">(var5, -7188674361655950393L, var2).size();
      int var8 = 0;
      int[] var6 = var10000;

      while (var8 < var7) {
         int var9 = (var8 + 1) % var7;
         yc var10 = new yc((pL)b<"Â">(var5, -7188674361655950393L, var2).get(var8), b<"Â">(var5, -7188892310219763813L, var2));
         yc var11 = new yc((pL)b<"Â">(var5, -7188674361655950393L, var2).get(var9), b<"Â">(var5, -7188892310219763813L, var2));
         yc var12 = new yc((pL)b<"Â">(var5, -7189036267085597485L, var2).get(var8), 0.0);
         yc var13 = new yc((pL)b<"Â">(var5, -7189036267085597485L, var2).get(var9), 0.0);
         b<"Â">(this, new Object[]{var4, var10, var11, var13}, -7187952531001296371L, var2);
         b<"Â">(this, new Object[]{var4, var10, var13, var12}, -7187952531001296371L, var2);
         var8++;
         if (var6 != null) {
            break;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private List f(Object[] var1) {
      List var6 = (List)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      ArrayList var8 = new ArrayList(var6.size() * 2);
      int[] var10000 = b<"º">(-8936936753084360983L, var2);
      Iterator var9 = var6.iterator();
      int[] var7 = var10000;

      label40:
      while (var9.hasNext()) {
         pL var10 = (pL)var9.next();
         if (0L > var2) {
            try {
               if (var7 == null) {
                  continue;
               }
            } catch (Pl var13) {
               throw b<"º">(var13, -8935462951614240448L, var2);
            }

            if (var2 < 854548889341569277L) {
               break;
            }
         }

         do {
            try {
               if (var7 != null) {
                  return var8;
               }

               var8.add(new yc(var10, (Double)var1[2]));
            } catch (Pl var12) {
               throw b<"º">(var12, -8935462951614240448L, var2);
            }

            try {
               if (var7 == null) {
                  continue label40;
               }
            } catch (Pl var11) {
               throw b<"º">(var11, -8935462951614240448L, var2);
            }
         } while (var2 >= 854548889341569277L);
         break;
      }

      return var8;
   }

   private void W(Object[] var1) {
      List var3 = (List)var1[0];
      var3.add(var1[1]);
      var3.add(var1[2]);
      var3.add(var1[3]);
   }

   static {
      a();
      long var0 = a ^ 73207945646569L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "Úú7\nX\u0099àyc\u009eÆ('\u0017\u0084v";
      int var7 = "Úú7\nX\u0099àyc\u009eÆ('\u0017\u0084v".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "-!\u0098ºoäOIu\u000e\u0082¡ÍÕ«\u0010";
                  var7 = "-!\u0098ºoäOIu\u000e\u0082¡ÍÕ«\u0010".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3972;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/MB", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/MB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 42;
         case 2 -> 10;
         case 3 -> 44;
         case 4 -> 61;
         case 5 -> 57;
         case 6 -> 46;
         case 7 -> 14;
         case 8 -> 56;
         case 9 -> 11;
         case 10 -> 6;
         case 11 -> 45;
         case 12 -> 62;
         case 13 -> 54;
         case 14 -> 30;
         case 15 -> 31;
         case 16 -> 59;
         case 17 -> 26;
         case 18 -> 40;
         case 19 -> 52;
         case 20 -> 1;
         case 21 -> 25;
         case 22 -> 39;
         case 23 -> 53;
         case 24 -> 8;
         case 25 -> 18;
         case 26 -> 55;
         case 27 -> 16;
         case 28 -> 5;
         case 29 -> 15;
         case 30 -> 20;
         case 31 -> 43;
         case 32 -> 36;
         case 33 -> 17;
         case 34 -> 23;
         case 35 -> 58;
         case 36 -> 35;
         case 37 -> 24;
         case 38 -> 22;
         case 39 -> 47;
         case 40 -> 3;
         case 41 -> 2;
         case 42 -> 50;
         case 43 -> 28;
         case 44 -> 34;
         case 45 -> 0;
         case 46 -> 13;
         case 47 -> 48;
         case 48 -> 27;
         case 49 -> 60;
         case 50 -> 63;
         case 51 -> 38;
         case 52 -> 9;
         case 53 -> 21;
         case 54 -> 4;
         case 55 -> 32;
         case 56 -> 49;
         case 57 -> 19;
         case 58 -> 29;
         case 59 -> 7;
         case 60 -> 12;
         case 61 -> 41;
         case 62 -> 51;
         default -> 37;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "/S]c";
      e[1] = "jTh ";
      e[2] = "\u007fd80";
      e[3] = ")\u007f;Qff\\_0^w)=Q;UssI";
      e[4] = void.class;
      g[4] = "java/lang/Void";
      e[5] = double.class;
      g[5] = "java/lang/Double";
      e[6] = "~\u0019|\"";
      e[7] = "\to\u0017W|\u0010\u0017g\r\u0018\u001e\f\u0010z";
      e[8] = "\u001dB\u0001k";
      e[9] = "\u000f\u0010";
      e[10] = "\u0018*'q\u00163m\n,~\u0007|\f\u0004'u\u0003&x";
      e[11] = "(bkE";
      e[12] = boolean.class;
      g[12] = "java/lang/Boolean";
      e[13] = "(,/^~\u0017]\f$QoX<\u0002/Zk\u0002H";
      e[14] = "p4cek!\u0005\u0014hjznd\u001aca~4\u0010";
      e[15] = "\u0000r";
      e[16] = "\u0003O\u007f$";
      e[17] = "%\u001a}@\u000eJP:vO\u001f\u000514}D\u001b_E";
      e[18] = "+^tE";
      e[19] = "!\n\u001fhMcT*\u0014g\\,5$\u001flXvA";
      e[20] = long.class;
      g[20] = "java/lang/Long";
      e[21] = "g\u0002o\u00144/\u0012\"d\u001b%`s,o\u0010!:\u0007";
      e[22] = ".3lj";
      e[23] = "!\u001bz\t+\u001cT;q\u0006:S55z\r>\tA";
      e[24] = "K\u001d";
      e[25] = "\u0002\u0007\r@.`w'\u0006O?/\u0016)\rD;ub";
      e[26] = "]o\f\u0011\u001cs(O\u0007\u001e\r<IA\f\u0015\tf=";
      e[27] = "H\u001e%v\n$=>.y\u001bk\\0%r\u001f1(";
      e[28] = "tE\u0017lT:\u007fJ\u0006#54tA\u0002y";
      e[29] = "\u0007\u0004\u0017g\u0011^\u001f\u001f[n+vm\u0001\u000e\u007fIL\u000f\u0012\u001d}J7\u0002\u0018]'\u0013\u0007]_\u001ca+";
      e[30] = "MeK\u0003r<DjQ~NA\u00187\t\u0012x/\u0014k\u0000\u0012\u0015-M6]\u0013{!\u0011?]~";
      e[31] = "4CDU\u001fe8\u001fMUrQX\u0016E\u0001\u001ef6\u001a\u0019\b\u001e\u000b";
      e[32] = "%<7bnS='{kTpO6(c9G!\"9~9:rfx`:Wq!\"jT\u0007rd=t9\u00045>7\u001a";
      e[33] = "2[C_*5e\u000e\u000fMD\u001f\u000b\u0006W@&#i\u0015DB%X0\u001dO\u001f)5d\u0007_ND";
      e[34] = "RJ\u000e'\u000bM^\u0016\u0007'f_>HO:YNS\u001cU*\b#RJ\u000e'\u000bM^\u0016\u0007'f";
      e[35] = "hsA\u001b)Xph\r\u0012\u0013h\u0002vX\u0003qJ`eK\u0001r12mM\u001c/\u000b3kV_\u0013";
      e[36] = "\u0011KX\u0015\u00053S\rBI;0Hs\u000eL\u00041O\u001e\r\u000b^;!";
      e[37] = "(dg\u0003/W\u007f1+\u0011AT\u00119s\u001c#As*`\u001e :,f%\u0006/W/!\u007f\fA";
      e[38] = "\r7\u001b3A\tOq\u0001o\u007f<X\u000fK.\u000eNPb\u001f4\u001e\u001f=";
      e[39] = "\u000ep$\u0002\u000f!\u0002,-\u0002b1bre\u001f]\"\u000f&\u007f\u000f\fO";
      e[40] = "\u0007o] \rDP:\u00112cW>2I?\u0001R\\!Z=\u0002)W>D=RNN9[-c";
      e[41] = "Gr\u0014hJ'_iXap(-w\rp\u00125Od\u001er\u0011N\u0016l\u0015/\u001d#Bv\u0005~p";
      e[42] = "Y\nEB,#P\u0005_?.^Y\nEB,#P\u0005_?";
      e[43] = "\u0005\u001e\n\u0015IkRKF\u0007'o<\u0018\u0017\f]i\u0003N\u0017\u0012\u001f\u0006\u0005A\u0011\u0010H9SA\u000fR'";
      e[44] = "p\u0002j0[\u0016'W&\"5\u0007I_~/W\u0000+Lm-T{rQv#J\u0011'\u0007e(5";
      e[45] = "6jI.hja?\u0005<\u0006Y\u000f7]1d|m$N3g\u0007cl\f=kio0\u0005=\u0006";
      e[46] = "\u001cWR4:q\u0010\u000b[4W\\p\u0002S`;r\u001e\u000e\u000fi;\u001f\u001cWR4:q\u0010\u000b[4W";
      e[47] = "}\u007fyA:;tpc<7F\u007fmr\u00030++wbR]";
      e[48] = "T5W.!\u001dXi^.L\u00178`Vz \u001eVl\ns sT5W.!\u001dXi^.L";
      e[49] = "\u0019?\u0013a\u0013bW>LgsU%lId\twHo\u000e>\u0003\u0019\u0018lK!\u001dt\u001b+\u0011+s";
      e[50] = "\r\u0015Rm'8\u0001I[mJ2a@S9&;\u000fL\u000f0&VZU\u001b>';\u000eO\u000boJ";
      e[51] = "!~`y\u0007~-\"iyjnpGcl\u001b/ *7v\u000b~M";
      e[52] = "n[\"6ig9\u000en$\u0007UW\u00066)eq5\u0015%+f\nl\b>%x`9^-.\u0007";
      e[53] = "_\u0000Pk&=\f\u001eEi\u001b;Io\r(g8\rU\f.|{1";
      e[54] = "\u0004\u007fPcy4R3S\"\u001b~9=@?uu\u0006zAb}\u000e";
      e[55] = "\u00185A\"\u0017\u000fZs[~)=L\r\u001a?U\b\u00147\u001b9NK(";
      e[56] = "T\u00142\th\u0018XH;\t\u0005\bt-1\u001ctIU@e\u0006d\u00188";
      e[57] = "q3B\u0018gx&f\u000e\n\tHHnV\u0007kn*}E\u0005h\u0015x4T\u00037m:rN_\t";
      e[58] = "\\>j/@\\\u000f \u007f-}WnQ:(B\\\\<9o\u0018V2";
      e[59] = "CE\"Y84\u0001\u00038\u0005\u00067$}t\u000096\u001d\u0010wGc<s";
      e[60] = "\r%;}9&\u0015>wt\u0003\tg \"ea4\u000531gbOW;7z?uV=,9\u0003";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, MB.class.getClassLoader());
            e[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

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

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(1986083100185346L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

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

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1986083100185346L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1986083100185346L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 237 && var8 != 'x' && var8 != 193 && var8 != 'F') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 186) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/MB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
