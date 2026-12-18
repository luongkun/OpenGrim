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
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class e8 {
   private final String O;
   private final String[] p;
   private int A;
   private static final long a = odd.fY(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[55];
   private static final String[] i = new String[55];

   e8(String var1) {
      this.O = var1;
      this.p = var1.split("\n", -1);
   }

   ww D(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/e8.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 27939932373484
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 115994701010989
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 34679926651834
      // 025: lxor
      // 026: lstore 8
      // 028: dup2
      // 029: ldc2_w 79311217778105
      // 02c: lxor
      // 02d: dup2
      // 02e: bipush 32
      // 030: lushr
      // 031: l2i
      // 032: istore 10
      // 034: dup2
      // 035: bipush 32
      // 037: lshl
      // 038: bipush 48
      // 03a: lushr
      // 03b: l2i
      // 03c: istore 11
      // 03e: dup2
      // 03f: bipush 48
      // 041: lshl
      // 042: bipush 48
      // 044: lushr
      // 045: l2i
      // 046: istore 12
      // 048: pop2
      // 049: dup2
      // 04a: ldc2_w 60814884430491
      // 04d: lxor
      // 04e: lstore 13
      // 050: dup2
      // 051: ldc2_w 32604265647795
      // 054: lxor
      // 055: lstore 15
      // 057: dup2
      // 058: ldc2_w 119687170880872
      // 05b: lxor
      // 05c: lstore 17
      // 05e: dup2
      // 05f: ldc2_w 101324564536003
      // 062: lxor
      // 063: lstore 19
      // 065: dup2
      // 066: ldc2_w 124126679376944
      // 069: lxor
      // 06a: lstore 21
      // 06c: dup2
      // 06d: ldc2_w 114820672647890
      // 070: lxor
      // 071: lstore 23
      // 073: dup2
      // 074: ldc2_w 95073478157190
      // 077: lxor
      // 078: lstore 25
      // 07a: dup2
      // 07b: ldc2_w 120830908408772
      // 07e: lxor
      // 07f: lstore 27
      // 081: pop2
      // 082: ldc2_w -5107970334337186142
      // 085: lload 2
      // 086: invokedynamic ð (JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: istore 29
      // 08d: sipush 24451
      // 090: ldc2_w 4010027809454891863
      // 093: lload 2
      // 094: lxor
      // 095: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: aload 0
      // 09b: lload 8
      // 09d: bipush 1
      // 09e: anewarray 4
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: ldc2_w -5109088540200045534
      // 0ad: lload 2
      // 0ae: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0b6: ifne 0e4
      // 0b9: aload 0
      // 0ba: sipush 6864
      // 0bd: ldc2_w 6730299171802146331
      // 0c0: lload 2
      // 0c1: lxor
      // 0c2: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: bipush 1
      // 0c8: anewarray 4
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: bipush 0
      // 0ce: swap
      // 0cf: aastore
      // 0d0: ldc2_w -5107898693199156279
      // 0d3: lload 2
      // 0d4: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: ldc2_w -5108441196963929236
      // 0dd: lload 2
      // 0de: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 0
      // 0e5: lload 21
      // 0e7: sipush 7970
      // 0ea: ldc2_w 594024137606521798
      // 0ed: lload 2
      // 0ee: lxor
      // 0ef: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: bipush 2
      // 0f5: anewarray 4
      // 0f8: dup_x1
      // 0f9: swap
      // 0fa: bipush 1
      // 0fb: swap
      // 0fc: aastore
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 103: bipush 0
      // 104: swap
      // 105: aastore
      // 106: ldc2_w -5109136030529799944
      // 109: lload 2
      // 10a: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ab; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: astore 30
      // 111: aload 30
      // 113: sipush 21343
      // 116: ldc2_w 1696988324836585362
      // 119: lload 2
      // 11a: lxor
      // 11b: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: lload 27
      // 122: bipush 2
      // 123: anewarray 4
      // 126: dup_x2
      // 127: dup_x2
      // 128: pop
      // 129: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12c: bipush 1
      // 12d: swap
      // 12e: aastore
      // 12f: dup_x1
      // 130: swap
      // 131: bipush 0
      // 132: swap
      // 133: aastore
      // 134: ldc2_w -5108510040626483373
      // 137: lload 2
      // 138: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: astore 31
      // 13f: aload 30
      // 141: lload 13
      // 143: bipush 1
      // 144: anewarray 4
      // 147: dup_x2
      // 148: dup_x2
      // 149: pop
      // 14a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14d: bipush 0
      // 14e: swap
      // 14f: aastore
      // 150: ldc2_w -5107756688165646620
      // 153: lload 2
      // 154: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: new java/util/ArrayList
      // 15c: dup
      // 15d: invokespecial java/util/ArrayList.<init> ()V
      // 160: astore 32
      // 162: aload 0
      // 163: sipush 9725
      // 166: ldc2_w 2308129569475451173
      // 169: lload 2
      // 16a: lxor
      // 16b: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: lload 4
      // 172: bipush 2
      // 173: anewarray 4
      // 176: dup_x2
      // 177: dup_x2
      // 178: pop
      // 179: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17c: bipush 1
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x1
      // 180: swap
      // 181: bipush 0
      // 182: swap
      // 183: aastore
      // 184: ldc2_w -5107851333170618879
      // 187: lload 2
      // 188: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: ifeq 1fa
      // 190: aload 32
      // 192: iload 29
      // 194: ifeq 201
      // 197: aload 0
      // 198: lload 15
      // 19a: bipush 1
      // 19b: anewarray 4
      // 19e: dup_x2
      // 19f: dup_x2
      // 1a0: pop
      // 1a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a4: bipush 0
      // 1a5: swap
      // 1a6: aastore
      // 1a7: ldc2_w -5108093014853525550
      // 1aa: lload 2
      // 1ab: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/QR; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1b5: pop
      // 1b6: iload 29
      // 1b8: ifne 162
      // 1bb: lload 2
      // 1bc: ldc2_w -9212485605596906402
      // 1bf: lcmp
      // 1c0: ifle 190
      // 1c3: goto 1d0
      // 1c6: ldc2_w -5108441196963929236
      // 1c9: lload 2
      // 1ca: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: athrow
      // 1d0: ldc2_w -5108228798947055299
      // 1d3: lload 2
      // 1d4: invokedynamic ð (JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: lload 2
      // 1da: lconst_1
      // 1db: lcmp
      // 1dc: ifle 1e3
      // 1df: ifeq 1f0
      // 1e2: bipush 0
      // 1e3: goto 1f1
      // 1e6: ldc2_w -5108441196963929236
      // 1e9: lload 2
      // 1ea: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: athrow
      // 1f0: bipush 1
      // 1f1: ldc2_w -5108694962275560858
      // 1f4: lload 2
      // 1f5: invokedynamic ð (ZJJ)V bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: new java/util/ArrayList
      // 1fd: dup
      // 1fe: invokespecial java/util/ArrayList.<init> ()V
      // 201: astore 33
      // 203: aload 0
      // 204: sipush 21294
      // 207: ldc2_w 4406038685500944358
      // 20a: lload 2
      // 20b: lxor
      // 20c: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: lload 4
      // 213: bipush 2
      // 214: anewarray 4
      // 217: dup_x2
      // 218: dup_x2
      // 219: pop
      // 21a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21d: bipush 1
      // 21e: swap
      // 21f: aastore
      // 220: dup_x1
      // 221: swap
      // 222: bipush 0
      // 223: swap
      // 224: aastore
      // 225: ldc2_w -5107851333170618879
      // 228: lload 2
      // 229: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ifeq 271
      // 231: aload 33
      // 233: iload 29
      // 235: ifeq 278
      // 238: aload 0
      // 239: lload 17
      // 23b: bipush 1
      // 23c: anewarray 4
      // 23f: dup_x2
      // 240: dup_x2
      // 241: pop
      // 242: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 245: bipush 0
      // 246: swap
      // 247: aastore
      // 248: ldc2_w -5109201320764720115
      // 24b: lload 2
      // 24c: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ma; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 256: pop
      // 257: iload 29
      // 259: ifne 203
      // 25c: lload 2
      // 25d: ldc2_w 5762481114341798154
      // 260: lcmp
      // 261: ifge 231
      // 264: goto 271
      // 267: ldc2_w -5108441196963929236
      // 26a: lload 2
      // 26b: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: athrow
      // 271: new java/util/ArrayList
      // 274: dup
      // 275: invokespecial java/util/ArrayList.<init> ()V
      // 278: astore 34
      // 27a: aload 0
      // 27b: sipush 12714
      // 27e: ldc2_w 7275243461867556212
      // 281: lload 2
      // 282: lxor
      // 283: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: lload 4
      // 28a: bipush 2
      // 28b: anewarray 4
      // 28e: dup_x2
      // 28f: dup_x2
      // 290: pop
      // 291: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 294: bipush 1
      // 295: swap
      // 296: aastore
      // 297: dup_x1
      // 298: swap
      // 299: bipush 0
      // 29a: swap
      // 29b: aastore
      // 29c: ldc2_w -5107851333170618879
      // 29f: lload 2
      // 2a0: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: ifeq 2e6
      // 2a8: aload 34
      // 2aa: iload 29
      // 2ac: ifeq 2ed
      // 2af: aload 0
      // 2b0: lload 23
      // 2b2: bipush 1
      // 2b3: anewarray 4
      // 2b6: dup_x2
      // 2b7: dup_x2
      // 2b8: pop
      // 2b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bc: bipush 0
      // 2bd: swap
      // 2be: aastore
      // 2bf: ldc2_w -5108741194548238252
      // 2c2: lload 2
      // 2c3: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/C7; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2cd: pop
      // 2ce: iload 29
      // 2d0: ifne 27a
      // 2d3: lload 2
      // 2d4: lconst_1
      // 2d5: lcmp
      // 2d6: ifle 2a8
      // 2d9: goto 2e6
      // 2dc: ldc2_w -5108441196963929236
      // 2df: lload 2
      // 2e0: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e5: athrow
      // 2e6: new java/util/ArrayList
      // 2e9: dup
      // 2ea: invokespecial java/util/ArrayList.<init> ()V
      // 2ed: astore 35
      // 2ef: aload 0
      // 2f0: sipush 29881
      // 2f3: ldc2_w 2934208321428359292
      // 2f6: lload 2
      // 2f7: lxor
      // 2f8: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: lload 4
      // 2ff: bipush 2
      // 300: anewarray 4
      // 303: dup_x2
      // 304: dup_x2
      // 305: pop
      // 306: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 309: bipush 1
      // 30a: swap
      // 30b: aastore
      // 30c: dup_x1
      // 30d: swap
      // 30e: bipush 0
      // 30f: swap
      // 310: aastore
      // 311: ldc2_w -5107851333170618879
      // 314: lload 2
      // 315: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: ifeq 376
      // 31d: aload 35
      // 31f: aload 0
      // 320: iload 10
      // 322: iload 11
      // 324: i2c
      // 325: iload 12
      // 327: i2s
      // 328: bipush 3
      // 329: anewarray 4
      // 32c: dup_x1
      // 32d: swap
      // 32e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 331: bipush 2
      // 332: swap
      // 333: aastore
      // 334: dup_x1
      // 335: swap
      // 336: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 339: bipush 1
      // 33a: swap
      // 33b: aastore
      // 33c: dup_x1
      // 33d: swap
      // 33e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 341: bipush 0
      // 342: swap
      // 343: aastore
      // 344: ldc2_w -5109006920902488931
      // 347: lload 2
      // 348: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ti; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 352: lconst_0
      // 353: lload 2
      // 354: lcmp
      // 355: ifge 360
      // 358: iload 29
      // 35a: ifeq 37a
      // 35d: pop
      // 35e: iload 29
      // 360: ifne 2ef
      // 363: lload 2
      // 364: lconst_1
      // 365: lcmp
      // 366: ifle 31d
      // 369: goto 376
      // 36c: ldc2_w -5108441196963929236
      // 36f: lload 2
      // 370: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: athrow
      // 376: aload 0
      // 377: getfield a/e8.A I
      // 37a: istore 36
      // 37c: aload 0
      // 37d: lload 21
      // 37f: sipush 31398
      // 382: ldc2_w 4130852034285864575
      // 385: lload 2
      // 386: lxor
      // 387: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: bipush 2
      // 38d: anewarray 4
      // 390: dup_x1
      // 391: swap
      // 392: bipush 1
      // 393: swap
      // 394: aastore
      // 395: dup_x2
      // 396: dup_x2
      // 397: pop
      // 398: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39b: bipush 0
      // 39c: swap
      // 39d: aastore
      // 39e: ldc2_w -5109136030529799944
      // 3a1: lload 2
      // 3a2: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ab; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: astore 37
      // 3a9: aload 37
      // 3ab: sipush 31398
      // 3ae: ldc2_w 4130852034285864575
      // 3b1: lload 2
      // 3b2: lxor
      // 3b3: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: lload 27
      // 3ba: bipush 2
      // 3bb: anewarray 4
      // 3be: dup_x2
      // 3bf: dup_x2
      // 3c0: pop
      // 3c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c4: bipush 1
      // 3c5: swap
      // 3c6: aastore
      // 3c7: dup_x1
      // 3c8: swap
      // 3c9: bipush 0
      // 3ca: swap
      // 3cb: aastore
      // 3cc: ldc2_w -5108510040626483373
      // 3cf: lload 2
      // 3d0: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: astore 38
      // 3d7: aload 37
      // 3d9: lload 13
      // 3db: bipush 1
      // 3dc: anewarray 4
      // 3df: dup_x2
      // 3e0: dup_x2
      // 3e1: pop
      // 3e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e5: bipush 0
      // 3e6: swap
      // 3e7: aastore
      // 3e8: ldc2_w -5107756688165646620
      // 3eb: lload 2
      // 3ec: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: aload 0
      // 3f2: getfield a/e8.A I
      // 3f5: aload 0
      // 3f6: getfield a/e8.p [Ljava/lang/String;
      // 3f9: arraylength
      // 3fa: swap
      // 3fb: dup_x1
      // 3fc: istore 41
      // 3fe: iload 29
      // 400: ifeq 44c
      // 403: if_icmpne 430
      // 406: goto 413
      // 409: ldc2_w -5108441196963929236
      // 40c: lload 2
      // 40d: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: athrow
      // 413: iload 41
      // 415: sipush 8484
      // 418: ldc2_w 5735546684280439885
      // 41b: lload 2
      // 41c: lxor
      // 41d: invokedynamic i (IJ)I bsm=a/e8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: ixor
      // 423: istore 42
      // 425: iload 29
      // 427: lload 2
      // 428: lconst_1
      // 429: lcmp
      // 42a: ifle 670
      // 42d: ifne 65d
      // 430: iload 41
      // 432: sipush 9598
      // 435: ldc2_w 1175306263401168917
      // 438: lload 2
      // 439: lxor
      // 43a: invokedynamic i (IJ)I bsm=a/e8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: goto 44c
      // 442: ldc2_w -5108441196963929236
      // 445: lload 2
      // 446: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: athrow
      // 44c: ixor
      // 44d: istore 42
      // 44f: iload 29
      // 451: lload 2
      // 452: lconst_1
      // 453: lcmp
      // 454: ifle 670
      // 457: ifne 65d
      // 45a: aload 0
      // 45b: sipush 19236
      // 45e: ldc2_w 3844020140995622910
      // 461: lload 2
      // 462: lxor
      // 463: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: bipush 1
      // 469: anewarray 4
      // 46c: dup_x1
      // 46d: swap
      // 46e: bipush 0
      // 46f: swap
      // 470: aastore
      // 471: ldc2_w -5107898693199156279
      // 474: lload 2
      // 475: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47a: athrow
      // 47b: ldc2_w -5108441196963929236
      // 47e: lload 2
      // 47f: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: athrow
      // 485: aload 0
      // 486: getfield a/e8.A I
      // 489: lload 2
      // 48a: lconst_1
      // 48b: lcmp
      // 48c: iflt 4e8
      // 48f: iload 29
      // 491: ifeq 4e4
      // 494: aload 0
      // 495: getfield a/e8.p [Ljava/lang/String;
      // 498: arraylength
      // 499: lload 2
      // 49a: lconst_1
      // 49b: lcmp
      // 49c: iflt 4d6
      // 49f: bipush 1
      // 4a0: isub
      // 4a1: swap
      // 4a2: dup_x1
      // 4a3: istore 41
      // 4a5: if_icmplt 4c7
      // 4a8: iload 41
      // 4aa: sipush 11051
      // 4ad: ldc2_w 4208847374639042115
      // 4b0: lload 2
      // 4b1: lxor
      // 4b2: ldc2_w -8454976796473070831
      // 4b5: lload 2
      // 4b6: lcmp
      // 4b7: ifgt 66a
      // 4ba: invokedynamic i (IJ)I bsm=a/e8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bf: ixor
      // 4c0: istore 42
      // 4c2: iload 29
      // 4c4: ifne 65d
      // 4c7: iload 41
      // 4c9: sipush 6666
      // 4cc: ldc2_w 1160703755367956320
      // 4cf: lload 2
      // 4d0: lxor
      // 4d1: invokedynamic i (IJ)I bsm=a/e8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d6: ixor
      // 4d7: goto 4e4
      // 4da: ldc2_w -5108441196963929236
      // 4dd: lload 2
      // 4de: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e3: athrow
      // 4e4: istore 42
      // 4e6: iload 29
      // 4e8: lconst_1
      // 4e9: lload 2
      // 4ea: lcmp
      // 4eb: ifge 670
      // 4ee: ifne 65d
      // 4f1: aload 0
      // 4f2: getfield a/e8.p [Ljava/lang/String;
      // 4f5: aload 0
      // 4f6: getfield a/e8.A I
      // 4f9: aaload
      // 4fa: invokevirtual java/lang/String.isEmpty ()Z
      // 4fd: lload 2
      // 4fe: lconst_1
      // 4ff: lcmp
      // 500: ifle 55f
      // 503: dup
      // 504: iload 29
      // 506: ifeq 55a
      // 509: goto 516
      // 50c: ldc2_w -5108441196963929236
      // 50f: lload 2
      // 510: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 515: athrow
      // 516: istore 41
      // 518: lconst_1
      // 519: lload 2
      // 51a: lcmp
      // 51b: ifge 540
      // 51e: ifne 53e
      // 521: iload 41
      // 523: sipush 19966
      // 526: ldc2_w 1091013516887582867
      // 529: lload 2
      // 52a: lxor
      // 52b: lload 2
      // 52c: lconst_0
      // 52d: lcmp
      // 52e: iflt 66a
      // 531: invokedynamic i (IJ)I bsm=a/e8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 536: ixor
      // 537: istore 42
      // 539: iload 29
      // 53b: ifne 65d
      // 53e: iload 41
      // 540: sipush 2195
      // 543: ldc2_w 1037900931543477759
      // 546: lload 2
      // 547: lxor
      // 548: invokedynamic i (IJ)I bsm=a/e8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54d: goto 55a
      // 550: ldc2_w -5108441196963929236
      // 553: lload 2
      // 554: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 559: athrow
      // 55a: ixor
      // 55b: istore 42
      // 55d: iload 29
      // 55f: ifne 65d
      // 562: aload 0
      // 563: sipush 27811
      // 566: ldc2_w 5521183020535844978
      // 569: lload 2
      // 56a: lxor
      // 56b: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 570: bipush 1
      // 571: anewarray 4
      // 574: dup_x1
      // 575: swap
      // 576: bipush 0
      // 577: swap
      // 578: aastore
      // 579: ldc2_w -5107898693199156279
      // 57c: lload 2
      // 57d: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 582: athrow
      // 583: aload 0
      // 584: aload 31
      // 586: aload 32
      // 588: aload 33
      // 58a: aload 34
      // 58c: aload 35
      // 58e: invokedynamic get (Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/e8.lambda$manifest$0 (Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)La/ww;, ()La/ww; ]
      // 593: lload 25
      // 595: dup2_x1
      // 596: pop2
      // 597: bipush 2
      // 598: anewarray 4
      // 59b: dup_x1
      // 59c: swap
      // 59d: bipush 1
      // 59e: swap
      // 59f: aastore
      // 5a0: dup_x2
      // 5a1: dup_x2
      // 5a2: pop
      // 5a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a6: bipush 0
      // 5a7: swap
      // 5a8: aastore
      // 5a9: ldc2_w -5108810538469271815
      // 5ac: lload 2
      // 5ad: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b2: checkcast a/ww
      // 5b5: astore 39
      // 5b7: aload 0
      // 5b8: getfield a/e8.O Ljava/lang/String;
      // 5bb: bipush 0
      // 5bc: aload 0
      // 5bd: lload 6
      // 5bf: iload 36
      // 5c1: bipush 2
      // 5c2: anewarray 4
      // 5c5: dup_x1
      // 5c6: swap
      // 5c7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5ca: bipush 1
      // 5cb: swap
      // 5cc: aastore
      // 5cd: dup_x2
      // 5ce: dup_x2
      // 5cf: pop
      // 5d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d3: bipush 0
      // 5d4: swap
      // 5d5: aastore
      // 5d6: ldc2_w -5108410882405199763
      // 5d9: lload 2
      // 5da: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5df: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 5e2: astore 40
      // 5e4: aload 40
      // 5e6: aload 39
      // 5e8: ldc2_w -5108956606052892165
      // 5eb: lload 2
      // 5ec: invokedynamic Î (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f1: ldc2_w -3341202893238884536
      // 5f4: lload 2
      // 5f5: lcmp
      // 5f6: ifge 63f
      // 5f9: iload 29
      // 5fb: ifeq 63f
      // 5fe: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 601: ifeq 645
      // 604: goto 611
      // 607: ldc2_w -5108441196963929236
      // 60a: lload 2
      // 60b: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 610: athrow
      // 611: aload 38
      // 613: lload 19
      // 615: aload 40
      // 617: bipush 2
      // 618: anewarray 4
      // 61b: dup_x1
      // 61c: swap
      // 61d: bipush 1
      // 61e: swap
      // 61f: aastore
      // 620: dup_x2
      // 621: dup_x2
      // 622: pop
      // 623: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 626: bipush 0
      // 627: swap
      // 628: aastore
      // 629: ldc2_w -5108624242249683761
      // 62c: lload 2
      // 62d: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 632: goto 63f
      // 635: ldc2_w -5108441196963929236
      // 638: lload 2
      // 639: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63e: athrow
      // 63f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 642: ifne 65a
      // 645: new java/lang/IllegalArgumentException
      // 648: dup
      // 649: aconst_null
      // 64a: pop
      // 64b: aconst_null
      // 64c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 64f: athrow
      // 650: ldc2_w -5108441196963929236
      // 653: lload 2
      // 654: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 659: athrow
      // 65a: aload 39
      // 65c: areturn
      // 65d: iload 42
      // 65f: iload 41
      // 661: ixor
      // 662: sipush 19966
      // 665: ldc2_w 1091013516887582867
      // 668: lload 2
      // 669: lxor
      // 66a: invokedynamic i (IJ)I bsm=a/e8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66f: ixor
      // 670: tableswitch 40 0 5 -270 -237 -534 -491 -383 -270
      // 698: aconst_null
      // 699: athrow
      // try (85 -> 123): 123 java/lang/IllegalArgumentException
      // try (220 -> 241): 246 java/lang/IllegalArgumentException
      // try (250 -> 260): 260 java/lang/IllegalArgumentException
      // try (297 -> 318): 323 java/lang/IllegalArgumentException
      // try (356 -> 377): 382 java/lang/IllegalArgumentException
      // try (415 -> 455): 460 java/lang/IllegalArgumentException
      // try (539 -> 542): 543 java/lang/IllegalArgumentException
      // try (555 -> 567): 568 java/lang/IllegalArgumentException
      // try (574 -> 597): 597 java/lang/IllegalArgumentException
      // try (634 -> 643): 644 java/lang/IllegalArgumentException
      // try (649 -> 668): 669 java/lang/IllegalArgumentException
      // try (691 -> 699): 700 java/lang/IllegalArgumentException
      // try (780 -> 793): 794 java/lang/IllegalArgumentException
      // try (791 -> 818): 819 java/lang/IllegalArgumentException
      // try (823 -> 832): 832 java/lang/IllegalArgumentException
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private QR y(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 50554575070953L;
      long var6 = var2 ^ 129152516993342L;
      long var8 = var2 ^ 100401266184777L;
      long var10 = var2 ^ 31866828264674L;
      long var12 = var2 ^ 64217960911700L;
      long var14 = var2 ^ 2176726635286L;
      ab var17 = c<"Î">(this, new Object[]{var10, a<"m">(9725, 2308221813902273015L ^ var2)}, -8517749701250643926L, var2);
      boolean var10000 = c<"ð">(-8516612288091514058L, var2);
      String var18 = c<"Î">(var17, new Object[]{a<"m">(15491, 1448361004458930358L ^ var2), var14}, -8518416648579178623L, var2);
      c<"Î">(var17, new Object[]{var8}, -8516317592936645066L, var2);
      boolean var16 = var10000;
      ArrayList var19 = new ArrayList();

      label65:
      while (true) {
         label63:
         if (c<"Î">(this, new Object[]{a<"m">(18529, 7459474178054292593L ^ var2), var6}, -8516544005393666349L, var2)) {
            ab var20 = c<"Î">(this, new Object[]{var10, a<"m">(18529, 7459474178054292593L ^ var2)}, -8517749701250643926L, var2);
            String var21 = c<"Î">(var20, new Object[]{a<"m">(22929, 8581651383658026399L ^ var2), var14}, -8518416648579178623L, var2);
            lR var22 = c<"Î">(var20, new Object[]{var4}, -8517437046474367376L, var2);
            if (var2 >= 0L) {
               try {
                  c<"Î">(var20, new Object[]{var8}, -8516317592936645066L, var2);
               } catch (IllegalArgumentException var23) {
                  throw c<"ð">(var23, -8518198244761316418L, var2);
               }
            } else {
               try {
                  if (!var16) {
                     continue;
                  }
               } catch (IllegalArgumentException var26) {
                  throw c<"ð">(var26, -8518198244761316418L, var2);
               }

               if (var2 >= 1L) {
                  break label63;
               }
            }

            do {
               try {
                  var30 = var19;
                  if (var16) {
                     break label65;
                  }

                  var19.add((FC)c<"Î">(this, new Object[]{var12, e8::lambda$type$0}, -8517511969067014613L, var2));
               } catch (IllegalArgumentException var25) {
                  throw c<"ð">(var25, -8518198244761316418L, var2);
               }

               try {
                  if (!var16) {
                     continue label65;
                  }
               } catch (IllegalArgumentException var24) {
                  throw c<"ð">(var24, -8518198244761316418L, var2);
               }
            } while (var2 < 1L);
         }

         var30 = new ArrayList();
         break;
      }

      ArrayList var28 = var30;

      label40:
      while (true) {
         e8 var31;
         Object[] var33;
         long var10001;
         if (c<"Î">(this, new Object[]{a<"m">(2517, 3487481369775031762L ^ var2), var6}, -8516544005393666349L, var2)) {
            var31 = this;
            var10001 = var10;
            String var10002 = a<"m">(2517, 3487481369775031762L ^ var2);
            Object[] var10004 = new Object[2];
            var33 = var10004;
            var10004[1] = var10002;
         } else {
            var31 = this;
            Supplier var34 = e8::lambda$type$1;
            var10001 = var12;
            Object[] var38 = new Object[2];
            var33 = var38;
            var38[1] = var34;
            if (0L <= var2) {
               var38[0] = var12;
               var40 = c<"Î">(this, var38, -8517511969067014613L, var2);
               break;
            }
         }

         Object[] var39;
         do {
            var33[0] = var10001;
            ab var32 = c<"Î">(var31, var33, -8517749701250643926L, var2);
            if (var16) {
               return (QR)var32;
            }

            ab var29 = var32;
            var28.add(c<"Î">(var29, new Object[]{a<"m">(12472, 1257999819691293861L ^ var2), var14}, -8518416648579178623L, var2));
            c<"Î">(var29, new Object[]{var8}, -8516317592936645066L, var2);
            if (!var16) {
               continue label40;
            }

            var31 = this;
            Supplier var35 = e8::lambda$type$1;
            var10001 = var12;
            var39 = new Object[2];
            var33 = var39;
            var39[1] = var35;
         } while (0L > var2);

         var39[0] = var12;
         var40 = c<"Î">(this, var39, -8517511969067014613L, var2);
         break;
      }

      return (QR)var40;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private ma k(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 101735789813042L;
      long var6 = var2 ^ 4446281288421L;
      long var8 = var2 ^ 26368252285897L;
      long var10 = var2 ^ 46376774773138L;
      long var12 = var2 ^ 72678062309942L;
      long var14 = var2 ^ 120422294843193L;
      long var16 = var2 ^ 82577094240399L;
      long var18 = var2 ^ 123726698211533L;
      ab var21 = c<"Î">(this, new Object[]{var14, a<"m">(21294, 4406061630447903983L ^ var2)}, 8219542913137636337L, var2);
      int var10000 = c<"ð">(8220693750471691691L, var2);
      String var22 = c<"Î">(var21, new Object[]{a<"m">(19534, 6879556549694847873L ^ var2), var18}, 8220177959966467162L, var2);
      boolean var20 = (boolean)var10000;
      c<"Î">(var21, new Object[]{var10}, 8220343898010551789L, var2);
      ArrayList var23 = new ArrayList();

      label103:
      while (true) {
         label101:
         if (c<"Î">(this, new Object[]{a<"m">(18586, 5778407979171544899L ^ var2), var6}, 8220293231387530504L, var2)) {
            ab var24 = c<"Î">(this, new Object[]{var14, a<"m">(18586, 5778407979171544899L ^ var2)}, 8219542913137636337L, var2);
            String var25 = c<"Î">(var24, new Object[]{a<"m">(20118, 535776855976147292L ^ var2), var18}, 8220177959966467162L, var2);
            lR var26 = c<"Î">(var24, new Object[]{var4}, 8219224761843410347L, var2);
            long var55;
            var10000 = (var55 = 0L - var2) == 0L ? 0 : (var55 < 0L ? -1 : 1);
            boolean var27 = c<"Î">(var24, new Object[]{var8, a<"m">(9079, 2581659468707042467L ^ var2)}, 8220535286037566619L, var2);
            if (var10000 <= 0) {
               try {
                  c<"Î">(var24, new Object[]{var10}, 8220343898010551789L, var2);
               } catch (IllegalArgumentException var29) {
                  throw c<"ð">(var29, 8219692392807442533L, var2);
               }
            } else {
               try {
                  if (var20) {
                     continue;
                  }
               } catch (IllegalArgumentException var33) {
                  throw c<"ð">(var33, 8219692392807442533L, var2);
               }

               if (0L <= var2) {
                  break label101;
               }
            }

            do {
               try {
                  var43 = var23;
                  if (!var20) {
                     break label103;
                  }

                  var23.add((CNr)c<"Î">(this, new Object[]{var16, e8::lambda$model$0}, 8219287575081164272L, var2));
               } catch (IllegalArgumentException var32) {
                  throw c<"ð">(var32, 8219692392807442533L, var2);
               }

               try {
                  if (var20) {
                     continue label103;
                  }
               } catch (IllegalArgumentException var31) {
                  throw c<"ð">(var31, 8219692392807442533L, var2);
               }
            } while (0L > var2);
         }

         var43 = new ArrayList();
         break;
      }

      ArrayList var35 = var43;

      while (true) {
         if (c<"Î">(this, new Object[]{a<"m">(8248, 6703003299365754875L ^ var2), var6}, 8220293231387530504L, var2)) {
            ab var36 = c<"Î">(this, new Object[]{var14, a<"m">(8248, 6703003299365754875L ^ var2)}, 8219542913137636337L, var2);
            String var38 = c<"Î">(var36, new Object[]{a<"m">(9023, 717673439980328182L ^ var2), var18}, 8220177959966467162L, var2);
            var44 = new ArrayList();
            if (!var20) {
               break;
            }

            ArrayList var40 = var44;

            label73: {
               label72:
               while (!c<"Î">(var36, new Object[]{var12}, 8219783272259751018L, var2)) {
                  while (true) {
                     try {
                        var45 = var40;
                        if (!var20) {
                           break label73;
                        }

                        var40.add(c<"Î">(var36, new Object[]{var4}, 8219224761843410347L, var2));
                        if (var20) {
                           break;
                        }
                     } catch (IllegalArgumentException var30) {
                        throw c<"ð">(var30, 8219692392807442533L, var2);
                     }

                     if (0L < var2) {
                        break label72;
                     }
                  }
               }

               var45 = var35;
            }

            var45.add((Fn)c<"Î">(this, new Object[]{var16, e8::lambda$model$1}, 8219287575081164272L, var2));
            if (var20) {
               continue;
            }
         }

         var44 = new ArrayList();
         break;
      }

      ArrayList var37 = var44;

      label54:
      while (true) {
         Object[] var47;
         Long var50;
         Object[] var10001;
         if (c<"Î">(this, new Object[]{a<"m">(7725, 2035745665157212648L ^ var2), var6}, 8220293231387530504L, var2)) {
            var46 = this;
            if (!var20) {
               break;
            }

            String var10002 = a<"m">(7725, 2035745665157212648L ^ var2);
            Object[] var10004 = new Object[2];
            var47 = var10004;
            var10004[1] = var10002;
            var10001 = var10004;
            var50 = var14;
         } else {
            var46 = this;
            Supplier var48 = e8::lambda$model$3;
            Object[] var53 = new Object[2];
            var47 = var53;
            var53[1] = var48;
            var10001 = var53;
            var50 = var16;
            if (0L <= var2) {
               var53[0] = var50;
               var46 = c<"Î">(this, var53, 8219287575081164272L, var2);
               break;
            }
         }

         Object[] var54;
         do {
            var47[0] = var50;
            ab var39 = c<"Î">(var46, var10001, 8219542913137636337L, var2);
            String var41 = c<"Î">(var39, new Object[]{a<"m">(24733, 878368462997968720L ^ var2), var18}, 8220177959966467162L, var2);
            String var28 = c<"Î">(var39, new Object[]{a<"m">(19534, 6879556549694847873L ^ var2), var18}, 8220177959966467162L, var2);
            c<"Î">(var39, new Object[]{var10}, 8220343898010551789L, var2);
            var37.add((eg)c<"Î">(this, new Object[]{var16, e8::lambda$model$2}, 8219287575081164272L, var2));
            if (var20) {
               continue label54;
            }

            var46 = this;
            Supplier var49 = e8::lambda$model$3;
            var54 = new Object[2];
            var47 = var54;
            var54[1] = var49;
            var10001 = var54;
            var50 = var16;
         } while (0L > var2);

         var54[0] = var50;
         var46 = c<"Î">(this, var54, 8219287575081164272L, var2);
         break;
      }

      return (ma)var46;
   }

   private C7 A(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/e8.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 96963847969416
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 808144751967
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 21218285950067
      // 025: lxor
      // 026: lstore 8
      // 028: dup2
      // 029: ldc2_w 51243204849192
      // 02c: lxor
      // 02d: lstore 10
      // 02f: dup2
      // 030: ldc2_w 77716296320396
      // 033: lxor
      // 034: lstore 12
      // 036: dup2
      // 037: ldc2_w 115659479541891
      // 03a: lxor
      // 03b: lstore 14
      // 03d: dup2
      // 03e: ldc2_w 87606200397621
      // 041: lxor
      // 042: lstore 16
      // 044: dup2
      // 045: ldc2_w 127750846246775
      // 048: lxor
      // 049: lstore 18
      // 04b: pop2
      // 04c: aload 0
      // 04d: lload 14
      // 04f: sipush 12714
      // 052: ldc2_w 7275216329022996935
      // 055: lload 2
      // 056: lxor
      // 057: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: bipush 2
      // 05d: anewarray 4
      // 060: dup_x1
      // 061: swap
      // 062: bipush 1
      // 063: swap
      // 064: aastore
      // 065: dup_x2
      // 066: dup_x2
      // 067: pop
      // 068: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06b: bipush 0
      // 06c: swap
      // 06d: aastore
      // 06e: ldc2_w 8479057692299621451
      // 071: lload 2
      // 072: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ab; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: astore 21
      // 079: ldc2_w 8480172501037475671
      // 07c: lload 2
      // 07d: invokedynamic ð (JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: aload 21
      // 084: sipush 6111
      // 087: ldc2_w 8945832498316650427
      // 08a: lload 2
      // 08b: lxor
      // 08c: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: lload 18
      // 093: bipush 2
      // 094: anewarray 4
      // 097: dup_x2
      // 098: dup_x2
      // 099: pop
      // 09a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09d: bipush 1
      // 09e: swap
      // 09f: aastore
      // 0a0: dup_x1
      // 0a1: swap
      // 0a2: bipush 0
      // 0a3: swap
      // 0a4: aastore
      // 0a5: ldc2_w 8478577129362154464
      // 0a8: lload 2
      // 0a9: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: astore 22
      // 0b0: aload 21
      // 0b2: lload 10
      // 0b4: bipush 1
      // 0b5: anewarray 4
      // 0b8: dup_x2
      // 0b9: dup_x2
      // 0ba: pop
      // 0bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: ldc2_w 8479859801916047959
      // 0c4: lload 2
      // 0c5: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: istore 20
      // 0cc: new java/util/ArrayList
      // 0cf: dup
      // 0d0: invokespecial java/util/ArrayList.<init> ()V
      // 0d3: astore 23
      // 0d5: aload 0
      // 0d6: sipush 23847
      // 0d9: ldc2_w 7713524146155711819
      // 0dc: lload 2
      // 0dd: lxor
      // 0de: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: lload 6
      // 0e5: bipush 2
      // 0e6: anewarray 4
      // 0e9: dup_x2
      // 0ea: dup_x2
      // 0eb: pop
      // 0ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ef: bipush 1
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: bipush 0
      // 0f5: swap
      // 0f6: aastore
      // 0f7: ldc2_w 8479818034398941874
      // 0fa: lload 2
      // 0fb: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: ifeq 21b
      // 103: aload 0
      // 104: lload 14
      // 106: sipush 23847
      // 109: ldc2_w 7713524146155711819
      // 10c: lload 2
      // 10d: lxor
      // 10e: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: bipush 2
      // 114: anewarray 4
      // 117: dup_x1
      // 118: swap
      // 119: bipush 1
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x2
      // 11d: dup_x2
      // 11e: pop
      // 11f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 122: bipush 0
      // 123: swap
      // 124: aastore
      // 125: ldc2_w 8479057692299621451
      // 128: lload 2
      // 129: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ab; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: astore 24
      // 130: lload 2
      // 131: aload 24
      // 133: sipush 24294
      // 136: ldc2_w 6680947289924365955
      // 139: lload 2
      // 13a: lxor
      // 13b: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: lload 18
      // 142: bipush 2
      // 143: anewarray 4
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14c: bipush 1
      // 14d: swap
      // 14e: aastore
      // 14f: dup_x1
      // 150: swap
      // 151: bipush 0
      // 152: swap
      // 153: aastore
      // 154: ldc2_w 8478577129362154464
      // 157: lload 2
      // 158: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: astore 25
      // 15f: lconst_0
      // 160: aload 24
      // 162: lload 4
      // 164: bipush 1
      // 165: anewarray 4
      // 168: dup_x2
      // 169: dup_x2
      // 16a: pop
      // 16b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16e: bipush 0
      // 16f: swap
      // 170: aastore
      // 171: ldc2_w 8478740880972276241
      // 174: lload 2
      // 175: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/lR; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: astore 26
      // 17c: lcmp
      // 17d: aload 24
      // 17f: lload 8
      // 181: sipush 3875
      // 184: ldc2_w 3295788926180343646
      // 187: lload 2
      // 188: lxor
      // 189: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: bipush 2
      // 18f: anewarray 4
      // 192: dup_x1
      // 193: swap
      // 194: bipush 1
      // 195: swap
      // 196: aastore
      // 197: dup_x2
      // 198: dup_x2
      // 199: pop
      // 19a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19d: bipush 0
      // 19e: swap
      // 19f: aastore
      // 1a0: ldc2_w 8480051593608123169
      // 1a3: lload 2
      // 1a4: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: istore 27
      // 1ab: iflt 203
      // 1ae: aload 24
      // 1b0: lload 10
      // 1b2: bipush 1
      // 1b3: anewarray 4
      // 1b6: dup_x2
      // 1b7: dup_x2
      // 1b8: pop
      // 1b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bc: bipush 0
      // 1bd: swap
      // 1be: aastore
      // 1bf: ldc2_w 8479859801916047959
      // 1c2: lload 2
      // 1c3: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: aload 23
      // 1ca: iload 20
      // 1cc: ifne 222
      // 1cf: aload 0
      // 1d0: aload 25
      // 1d2: aload 26
      // 1d4: iload 27
      // 1d6: invokedynamic get (Ljava/lang/String;La/lR;Z)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/e8.lambda$element$0 (Ljava/lang/String;La/lR;Z)La/rr;, ()La/rr; ]
      // 1db: lload 16
      // 1dd: dup2_x1
      // 1de: pop2
      // 1df: bipush 2
      // 1e0: anewarray 4
      // 1e3: dup_x1
      // 1e4: swap
      // 1e5: bipush 1
      // 1e6: swap
      // 1e7: aastore
      // 1e8: dup_x2
      // 1e9: dup_x2
      // 1ea: pop
      // 1eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ee: bipush 0
      // 1ef: swap
      // 1f0: aastore
      // 1f1: ldc2_w 8478802791724522058
      // 1f4: lload 2
      // 1f5: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: checkcast a/rr
      // 1fd: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 202: pop
      // 203: iload 20
      // 205: ifeq 0d5
      // 208: lconst_1
      // 209: lload 2
      // 20a: lcmp
      // 20b: ifge 1c8
      // 20e: goto 21b
      // 211: ldc2_w 8478081383199059935
      // 214: lload 2
      // 215: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: athrow
      // 21b: new java/util/ArrayList
      // 21e: dup
      // 21f: invokespecial java/util/ArrayList.<init> ()V
      // 222: astore 24
      // 224: aload 0
      // 225: sipush 12233
      // 228: ldc2_w 8744166340280164265
      // 22b: lload 2
      // 22c: lxor
      // 22d: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: lload 6
      // 234: bipush 2
      // 235: anewarray 4
      // 238: dup_x2
      // 239: dup_x2
      // 23a: pop
      // 23b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23e: bipush 1
      // 23f: swap
      // 240: aastore
      // 241: dup_x1
      // 242: swap
      // 243: bipush 0
      // 244: swap
      // 245: aastore
      // 246: ldc2_w 8479818034398941874
      // 249: lload 2
      // 24a: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: ifeq 364
      // 252: aload 0
      // 253: lload 14
      // 255: sipush 12233
      // 258: ldc2_w 8744166340280164265
      // 25b: lload 2
      // 25c: lxor
      // 25d: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: bipush 2
      // 263: anewarray 4
      // 266: dup_x1
      // 267: swap
      // 268: bipush 1
      // 269: swap
      // 26a: aastore
      // 26b: dup_x2
      // 26c: dup_x2
      // 26d: pop
      // 26e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 271: bipush 0
      // 272: swap
      // 273: aastore
      // 274: ldc2_w 8479057692299621451
      // 277: lload 2
      // 278: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ab; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: astore 25
      // 27f: aload 25
      // 281: iload 20
      // 283: lconst_1
      // 284: lload 2
      // 285: lcmp
      // 286: ifge 28f
      // 289: ifne 395
      // 28c: sipush 23627
      // 28f: ldc2_w 6900638818906139697
      // 292: lload 2
      // 293: lxor
      // 294: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: lload 18
      // 29b: bipush 2
      // 29c: anewarray 4
      // 29f: dup_x2
      // 2a0: dup_x2
      // 2a1: pop
      // 2a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a5: bipush 1
      // 2a6: swap
      // 2a7: aastore
      // 2a8: dup_x1
      // 2a9: swap
      // 2aa: bipush 0
      // 2ab: swap
      // 2ac: aastore
      // 2ad: ldc2_w 8478577129362154464
      // 2b0: lload 2
      // 2b1: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: astore 26
      // 2b8: aload 25
      // 2ba: iload 20
      // 2bc: ifne 2f7
      // 2bf: lload 12
      // 2c1: bipush 1
      // 2c2: anewarray 4
      // 2c5: dup_x2
      // 2c6: dup_x2
      // 2c7: pop
      // 2c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2cb: bipush 0
      // 2cc: swap
      // 2cd: aastore
      // 2ce: ldc2_w 8478182304279661520
      // 2d1: lload 2
      // 2d2: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: ifeq 2f5
      // 2da: goto 2e7
      // 2dd: ldc2_w 8478081383199059935
      // 2e0: lload 2
      // 2e1: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: athrow
      // 2e7: aconst_null
      // 2e8: goto 30f
      // 2eb: ldc2_w 8478081383199059935
      // 2ee: lload 2
      // 2ef: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: athrow
      // 2f5: aload 25
      // 2f7: lload 4
      // 2f9: bipush 1
      // 2fa: anewarray 4
      // 2fd: dup_x2
      // 2fe: dup_x2
      // 2ff: pop
      // 300: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 303: bipush 0
      // 304: swap
      // 305: aastore
      // 306: ldc2_w 8478740880972276241
      // 309: lload 2
      // 30a: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/lR; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: astore 27
      // 311: iload 20
      // 313: aload 25
      // 315: lload 10
      // 317: bipush 1
      // 318: anewarray 4
      // 31b: dup_x2
      // 31c: dup_x2
      // 31d: pop
      // 31e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 321: bipush 0
      // 322: swap
      // 323: aastore
      // 324: ldc2_w 8479859801916047959
      // 327: lload 2
      // 328: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: aload 24
      // 32f: aload 0
      // 330: aload 26
      // 332: aload 27
      // 334: invokedynamic get (Ljava/lang/String;La/lR;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/e8.lambda$element$1 (Ljava/lang/String;La/lR;)La/Bn;, ()La/Bn; ]
      // 339: lload 16
      // 33b: dup2_x1
      // 33c: pop2
      // 33d: bipush 2
      // 33e: anewarray 4
      // 341: dup_x1
      // 342: swap
      // 343: bipush 1
      // 344: swap
      // 345: aastore
      // 346: dup_x2
      // 347: dup_x2
      // 348: pop
      // 349: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34c: bipush 0
      // 34d: swap
      // 34e: aastore
      // 34f: ldc2_w 8478802791724522058
      // 352: lload 2
      // 353: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: checkcast a/Bn
      // 35b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 360: pop
      // 361: ifeq 224
      // 364: aload 0
      // 365: aload 22
      // 367: aload 23
      // 369: aload 24
      // 36b: invokedynamic get (Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/e8.lambda$element$2 (Ljava/lang/String;Ljava/util/List;Ljava/util/List;)La/C7;, ()La/C7; ]
      // 370: lload 16
      // 372: dup2_x1
      // 373: pop2
      // 374: bipush 2
      // 375: anewarray 4
      // 378: dup_x1
      // 379: swap
      // 37a: bipush 1
      // 37b: swap
      // 37c: aastore
      // 37d: dup_x2
      // 37e: dup_x2
      // 37f: pop
      // 380: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 383: bipush 0
      // 384: swap
      // 385: aastore
      // 386: lconst_0
      // 387: lload 2
      // 388: lcmp
      // 389: ifge 274
      // 38c: ldc2_w 8478802791724522058
      // 38f: lload 2
      // 390: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 395: checkcast a/C7
      // 398: areturn
      // try (237 -> 284): 289 java/lang/IllegalArgumentException
      // try (378 -> 395): 396 java/lang/IllegalArgumentException
      // try (381 -> 402): 402 java/lang/IllegalArgumentException
   }

   private ti S(Object[] var1) {
      int var2 = (Integer)var1[2];
      int var3 = (Integer)var1[0];
      int var4 = (Integer)var1[1];
      long var5 = ((long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a;
      long var7 = var5 ^ 132490985960931L;
      long var9 = var5 ^ 113118393789159L;
      long var11 = var5 ^ 80808796801000L;
      long var13 = var5 ^ 123019572133982L;
      long var15 = var5 ^ 92907094589468L;
      ab var18 = c<"Î">(this, new Object[]{var11, a<"m">(29881, 2934200120507034532L ^ var5)}, -2683993354288604384L, var5);
      boolean var10000 = c<"ð">(-2682771460965522054L, var5);
      String var19 = c<"Î">(var18, new Object[]{a<"m">(6217, 5043887288615700304L ^ var5), var15}, -2683348551455454069L, var5);
      lR var20 = c<"Î">(var18, new Object[]{var7}, -2683677366575772294L, var5);
      ArrayList var21 = new ArrayList();
      boolean var17 = var10000;

      while (!c<"Î">(var18, new Object[]{var9}, -2683109993468255045L, var5)) {
         do {
            try {
               if (!var17) {
                  return (ti)var21;
               }

               var21.add(c<"Î">(var18, new Object[]{var7}, -2683677366575772294L, var5));
               if (var17) {
                  break;
               }
            } catch (IllegalArgumentException var22) {
               throw c<"ð">(var22, -2683280789319253836L, var5);
            }
         } while (var4 < 0);
         break;
      }

      return (ti)c<"Î">(this, new Object[]{var13, e8::lambda$helper$0}, -2683614894812220127L, var5);
   }

   private Object K(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         return ((Supplier)var1[1]).get();
      } catch (IllegalArgumentException var6) {
         throw c<"Î">(this, new Object[]{a<"m">(31207, 4513319050419706085L ^ var2) + var6.getMessage()}, 2664511343582590510L, var2);
      }
   }

   private boolean F(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/e8.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 473422155619931241
      // 1c: lload 3
      // 1d: invokedynamic ð (JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 5
      // 24: aload 0
      // 25: iload 5
      // 27: ifne 50
      // 2a: getfield a/e8.A I
      // 2d: aload 0
      // 2e: getfield a/e8.p [Ljava/lang/String;
      // 31: arraylength
      // 32: if_icmpge 7a
      // 35: goto 42
      // 38: ldc2_w 474640606438087905
      // 3b: lload 3
      // 3c: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: goto 50
      // 46: ldc2_w 474640606438087905
      // 49: lload 3
      // 4a: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: getfield a/e8.p [Ljava/lang/String;
      // 53: aload 0
      // 54: getfield a/e8.A I
      // 57: aaload
      // 58: aload 2
      // 59: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 " ]
      // 5e: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 61: iload 5
      // 63: ifne 77
      // 66: ifeq 7a
      // 69: goto 76
      // 6c: ldc2_w 474640606438087905
      // 6f: lload 3
      // 70: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: bipush 1
      // 77: goto 7b
      // 7a: bipush 0
      // 7b: ireturn
      // try (21 -> 29): 30 java/lang/IllegalArgumentException
      // try (24 -> 35): 36 java/lang/IllegalArgumentException
      // try (40 -> 50): 51 java/lang/IllegalArgumentException
   }

   private ab O(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/String
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/e8.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 33906013495787
      // 1e: lxor
      // 1f: lstore 5
      // 21: dup2
      // 22: ldc2_w 119545918994837
      // 25: lxor
      // 26: lstore 7
      // 28: pop2
      // 29: ldc2_w 2543838331408069045
      // 2c: lload 3
      // 2d: invokedynamic ð (JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: new a/ab
      // 35: dup
      // 36: aload 0
      // 37: aload 0
      // 38: lload 5
      // 3a: bipush 1
      // 3b: anewarray 4
      // 3e: dup_x2
      // 3f: dup_x2
      // 40: pop
      // 41: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 44: bipush 0
      // 45: swap
      // 46: aastore
      // 47: ldc2_w 2542807927254543987
      // 4a: lload 3
      // 4b: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc_w " "
      // 53: bipush -1
      // 54: invokevirtual java/lang/String.split (Ljava/lang/String;I)[Ljava/lang/String;
      // 57: invokespecial a/ab.<init> (La/e8;[Ljava/lang/String;)V
      // 5a: astore 10
      // 5c: istore 9
      // 5e: aload 10
      // 60: iload 9
      // 62: ifne d8
      // 65: aload 2
      // 66: lload 7
      // 68: bipush 2
      // 69: anewarray 4
      // 6c: dup_x2
      // 6d: dup_x2
      // 6e: pop
      // 6f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 72: bipush 1
      // 73: swap
      // 74: aastore
      // 75: dup_x1
      // 76: swap
      // 77: bipush 0
      // 78: swap
      // 79: aastore
      // 7a: ldc2_w 2543386397401134338
      // 7d: lload 3
      // 7e: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: aload 2
      // 84: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 87: ifne d6
      // 8a: goto 97
      // 8d: ldc2_w 2542891741286562109
      // 90: lload 3
      // 91: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: aload 0
      // 98: aload 2
      // 99: sipush 4490
      // 9c: ldc2_w 7114526946438903561
      // 9f: lload 3
      // a0: lxor
      // a1: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: swap
      // a7: sipush 30777
      // aa: ldc2_w 1003599187202940595
      // ad: lload 3
      // ae: lxor
      // af: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // b9: bipush 1
      // ba: anewarray 4
      // bd: dup_x1
      // be: swap
      // bf: bipush 0
      // c0: swap
      // c1: aastore
      // c2: ldc2_w 2543434756129304984
      // c5: lload 3
      // c6: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: ldc2_w 2542891741286562109
      // cf: lload 3
      // d0: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: aload 10
      // d8: areturn
      // try (53 -> 78): 79 java/lang/IllegalArgumentException
      // try (56 -> 108): 108 java/lang/IllegalArgumentException
   }

   private String a(Object[] param1) {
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
      // 0c: getstatic a/e8.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -232016497980275847
      // 15: lload 2
      // 16: invokedynamic ð (JJ)Z bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifeq 67
      // 23: getfield a/e8.A I
      // 26: aload 0
      // 27: getfield a/e8.p [Ljava/lang/String;
      // 2a: arraylength
      // 2b: if_icmplt 66
      // 2e: goto 3b
      // 31: ldc2_w -234110222598396233
      // 34: lload 2
      // 35: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: sipush 31460
      // 3f: ldc2_w 4204587614996087800
      // 42: lload 2
      // 43: lxor
      // 44: invokedynamic m (IJ)Ljava/lang/String; bsm=a/e8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: bipush 1
      // 4a: anewarray 4
      // 4d: dup_x1
      // 4e: swap
      // 4f: bipush 0
      // 50: swap
      // 51: aastore
      // 52: ldc2_w -232367481657954798
      // 55: lload 2
      // 56: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: ldc2_w -234110222598396233
      // 5f: lload 2
      // 60: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/e8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 0
      // 67: getfield a/e8.p [Ljava/lang/String;
      // 6a: aload 0
      // 6b: dup
      // 6c: getfield a/e8.A I
      // 6f: dup_x1
      // 70: bipush 1
      // 71: iadd
      // 72: putfield a/e8.A I
      // 75: aaload
      // 76: areturn
      // try (16 -> 24): 25 java/lang/IllegalArgumentException
      // try (19 -> 46): 46 java/lang/IllegalArgumentException
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int q(Object[] var1) {
      int var2 = (Integer)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      int var10000 = c<"ð">(-6966893906725499480L, var3);
      int var6 = 0;
      boolean var5 = (boolean)var10000;
      int var7 = 0;

      label32:
      while (true) {
         if (var7 < var2) {
            var10000 = var6;
            if (var3 > 1L) {
               if (var5) {
                  break;
               }

               var6 += this.p[var7].length() + 1;
               var7++;
               if (!var5) {
                  continue;
               }
            } else if (var6 == 0) {
               continue;
            }
         }

         while (var3 >= 989178979874502196L) {
            var7++;
            if (!var5) {
               continue label32;
            }
         }

         var10000 = var6;
         break;
      }

      return var10000;
   }

   private IllegalArgumentException C(Object[] var1) {
      Object var10003 = null;
      return new IllegalArgumentException((String)null);
   }

   private static ti lambda$helper$0(String var0, lR var1, List var2) {
      return new ti(var0, var1, var2);
   }

   private static C7 lambda$element$2(String var0, List var1, List var2) {
      return new C7(var0, var1, var2);
   }

   private static Bn lambda$element$1(String var0, lR var1) {
      return new Bn(var0, var1);
   }

   private static rr lambda$element$0(String var0, lR var1, boolean var2) {
      return new rr(var0, var1, var2);
   }

   private static ma lambda$model$3(String var0, List var1, List var2, List var3) {
      return new ma(var0, var1, var2, var3);
   }

   private static eg lambda$model$2(String var0, String var1) {
      return new eg(var0, var1);
   }

   private static Fn lambda$model$1(String var0, List var1) {
      return new Fn(var0, var1);
   }

   private static CNr lambda$model$0(String var0, lR var1, boolean var2) {
      return new CNr(var0, var1, var2);
   }

   private static QR lambda$type$1(String var0, List var1, List var2) {
      return new QR(var0, var1, var2);
   }

   private static FC lambda$type$0(String var0, lR var1) {
      return new FC(var0, var1);
   }

   private static ww lambda$manifest$0(String var0, List var1, List var2, List var3, List var4) {
      return new ww(var0, var1, var2, var3, var4);
   }

   static {
      a();
      long var11 = a ^ 40238321255674L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[35];
      int var18 = 0;
      String var17 = "EFÆ=\u009bÞ²w\u0087u\u00050\u009d¶Ï%\u0018À\u0092F\u0006ô¼\u0087\u0014Ä\u0080^ü\u0093\u009cvÇá\fFÒ´x C\u0018\u001a6IlØ\u0010ôå³\u0094\u0019 õçBµùÃ¿M÷f&\u009f\u0018]ø\u000fÇï{DØÕÝï?(LØâ{4zb\u0085Ô\u001cn Â #æ{æ'!\u0091¤Ö\féVËSÍ\u001dÒ\u008c\u000b£\u001f£è[um°\u0086Ìt ÔI¢È\u008e\u0001{¯l)má\u00198.(C\u0098ÉãÎ¾}\u0007\u0091 ¸h+6~® ï\u0000\u0099\u0005±õ:|Qh-Ì£l67õ±ki\u0097Ô¼Çã^F\u0096\u008eP\u001a\u009f\u0010Ý\u009b\u0094ð8\u008f\u0003¨õ0\u0018\u0080T)\u0082} ¾´\bù-¥N\u00ad`ÄþòS\u00adfÑzà¬`GÝvæ\u001dyQí(\u0011É°\u0018qF \u007f\u0080JKÛ^\"\u0015²m\u0095ë\u009c°\u0018â+$O\u00ad> 3l}õ\u008a\u0011\u00ad\u009f:\u009bé$@Æ_ö\u0003x³ÞW\u0014ó\u0016Ù_r\\?¾·Ò\u0018§Ø3û|X#$Â\u0095\u001dÑ\u009f«t\u009e\u008cú÷>\u0090½\u0006\n ñ'ÓÝÚù0LÂÝ\u001fÄ\u0083f\u0087m\u0015\u0004'T5oëÌ\u000fì0C\u0017õ)/\u0010\u008f {Å«û¨\u001c\u0095$º/ü¯þ\u00148ñ]{X\nSP¹}À\u0083çõ¥yA\u007fêÝ_à\u009f\u0083\u009d4¨\u0086!\u007fÇ\u0015Tà!¼ÌH\u0096J÷7\u000e}Pÿ`\u0087\u009a,®CË¬Ü\u0006»\u0010\u0010\u0092Û90\u0097Mt\u001dKðÖy\u00ad]º\u0010ùï\u001e½<3ß5\u001fQs²E2«¬(:¦±J\u0007sØïw#çIÈÿ+Ë\u000e\u0084pÇIìº//Ûzâ¥À\u001df\u0095\u0090¶·S\u0080\u008dÌ ûìÍjÀ¸MK(Bõ7¯\u0089æýD\u0083=R\bà°\u0091OÌÑ§¦»a\u0091\u0018Æ\u009b¤ÌGjÎ\u000b\u007fxØó]ðO÷d;íìÛ\u0010 û8n´kQ.\u0002\u0012i\u0092M\u009d\u0000=MÄDÔ\u0090UYÌ\u009aÐ\u0007Ú\u0090\u0012J6kú>\u001a\u008cJÝÝ\u0083r\\Ö2\u000e]ZøQ5\rl|å®¢Q\b \u0011ã¹6vT±GnÄ·Áz.ª¤»\u0006o\ni X\r\"L4{«\u0006&~\u0010i1¥õT\u009a6ªó|\u0091Á©É+_\u00189.º\n$ õ¥\u0013À#d¨¸¿ºllj\u0001IFß° ¤×®I\u007f\u00adY\u0091¦V&aÃ=û4x\u001dÓ¤É\u009bm¶\u0083\u0014YÞ<æ\u0080Ý ÓPy\u0015ë!®\u009anÓkðQ\u0001*Ñl\b1qªÕ\"äÒ\u0014\u009bê¦¸\u000er\u0010Øãvü\u008fcc³\u001bF¢\u009e\u0091\u00adjM\u0010e\u0096L\u001bN\u0081\u000e\u0084¥8lïDá\u001a\u007f \u0082Òû\u000bLßæ\u009b\u0099\u0006ñ?J»ËRË\u0011\u008båÐZÆñR°#@½\u0000\u0013¹\u0010i^Á¡¦áï3c\u000eVF¥v\u001fÄ\u0010ShÌ`3\u0015}\f>p\u0080qÉ¤¶qX|4õ}ô\u009a?\u0089:A^\u0001~n×£·ô æKÌ\u0092\u009f\u000f\u0085õÌ|_)\u0083>V\u0015$æz\u0017p\u0086\u008cñ+É\u0087ÜçZ\u000fÖâ\u0010-DB_Sýêa47j$ó¿&\b±\u0094âÅÃË\u0018ò\u0003Êzu¾B\u0019^¿º«H\t8øö\u0084°¢*C\u008e\u0099\u007fÁ8·ÆS\u009faì²Y\u009bÛ\u0098·é!DÙ\n\nûg)ÞÛÛÆûR\u0002F«ðid\u008c~\u0018¡|\u0013´MwÎ±Öè?C°4*/âX\u001fl\nê";
      int var19 = "EFÆ=\u009bÞ²w\u0087u\u00050\u009d¶Ï%\u0018À\u0092F\u0006ô¼\u0087\u0014Ä\u0080^ü\u0093\u009cvÇá\fFÒ´x C\u0018\u001a6IlØ\u0010ôå³\u0094\u0019 õçBµùÃ¿M÷f&\u009f\u0018]ø\u000fÇï{DØÕÝï?(LØâ{4zb\u0085Ô\u001cn Â #æ{æ'!\u0091¤Ö\féVËSÍ\u001dÒ\u008c\u000b£\u001f£è[um°\u0086Ìt ÔI¢È\u008e\u0001{¯l)má\u00198.(C\u0098ÉãÎ¾}\u0007\u0091 ¸h+6~® ï\u0000\u0099\u0005±õ:|Qh-Ì£l67õ±ki\u0097Ô¼Çã^F\u0096\u008eP\u001a\u009f\u0010Ý\u009b\u0094ð8\u008f\u0003¨õ0\u0018\u0080T)\u0082} ¾´\bù-¥N\u00ad`ÄþòS\u00adfÑzà¬`GÝvæ\u001dyQí(\u0011É°\u0018qF \u007f\u0080JKÛ^\"\u0015²m\u0095ë\u009c°\u0018â+$O\u00ad> 3l}õ\u008a\u0011\u00ad\u009f:\u009bé$@Æ_ö\u0003x³ÞW\u0014ó\u0016Ù_r\\?¾·Ò\u0018§Ø3û|X#$Â\u0095\u001dÑ\u009f«t\u009e\u008cú÷>\u0090½\u0006\n ñ'ÓÝÚù0LÂÝ\u001fÄ\u0083f\u0087m\u0015\u0004'T5oëÌ\u000fì0C\u0017õ)/\u0010\u008f {Å«û¨\u001c\u0095$º/ü¯þ\u00148ñ]{X\nSP¹}À\u0083çõ¥yA\u007fêÝ_à\u009f\u0083\u009d4¨\u0086!\u007fÇ\u0015Tà!¼ÌH\u0096J÷7\u000e}Pÿ`\u0087\u009a,®CË¬Ü\u0006»\u0010\u0010\u0092Û90\u0097Mt\u001dKðÖy\u00ad]º\u0010ùï\u001e½<3ß5\u001fQs²E2«¬(:¦±J\u0007sØïw#çIÈÿ+Ë\u000e\u0084pÇIìº//Ûzâ¥À\u001df\u0095\u0090¶·S\u0080\u008dÌ ûìÍjÀ¸MK(Bõ7¯\u0089æýD\u0083=R\bà°\u0091OÌÑ§¦»a\u0091\u0018Æ\u009b¤ÌGjÎ\u000b\u007fxØó]ðO÷d;íìÛ\u0010 û8n´kQ.\u0002\u0012i\u0092M\u009d\u0000=MÄDÔ\u0090UYÌ\u009aÐ\u0007Ú\u0090\u0012J6kú>\u001a\u008cJÝÝ\u0083r\\Ö2\u000e]ZøQ5\rl|å®¢Q\b \u0011ã¹6vT±GnÄ·Áz.ª¤»\u0006o\ni X\r\"L4{«\u0006&~\u0010i1¥õT\u009a6ªó|\u0091Á©É+_\u00189.º\n$ õ¥\u0013À#d¨¸¿ºllj\u0001IFß° ¤×®I\u007f\u00adY\u0091¦V&aÃ=û4x\u001dÓ¤É\u009bm¶\u0083\u0014YÞ<æ\u0080Ý ÓPy\u0015ë!®\u009anÓkðQ\u0001*Ñl\b1qªÕ\"äÒ\u0014\u009bê¦¸\u000er\u0010Øãvü\u008fcc³\u001bF¢\u009e\u0091\u00adjM\u0010e\u0096L\u001bN\u0081\u000e\u0084¥8lïDá\u001a\u007f \u0082Òû\u000bLßæ\u009b\u0099\u0006ñ?J»ËRË\u0011\u008båÐZÆñR°#@½\u0000\u0013¹\u0010i^Á¡¦áï3c\u000eVF¥v\u001fÄ\u0010ShÌ`3\u0015}\f>p\u0080qÉ¤¶qX|4õ}ô\u009a?\u0089:A^\u0001~n×£·ô æKÌ\u0092\u009f\u000f\u0085õÌ|_)\u0083>V\u0015$æz\u0017p\u0086\u008cñ+É\u0087ÜçZ\u000fÖâ\u0010-DB_Sýêa47j$ó¿&\b±\u0094âÅÃË\u0018ò\u0003Êzu¾B\u0019^¿º«H\t8øö\u0084°¢*C\u008e\u0099\u007fÁ8·ÆS\u009faì²Y\u009bÛ\u0098·é!DÙ\n\nûg)ÞÛÛÆûR\u0002F«ðid\u008c~\u0018¡|\u0013´MwÎ±Öè?C°4*/âX\u001fl\nê"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new ConcurrentHashMap();
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "\u0010È9oz1+r\u001aK\u001b\u009a±ÎêBêª\u0019\u0084æ\u001f\bB¹¹DXëô\n\u0001";
                     int var5 = "\u0010È9oz1+r\u001aK\u001b\u009a±ÎêBêª\u0019\u0084æ\u001f\bB¹¹DXëô\n\u0001".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
                           byte[] var10 = var0.doFinal(
                              new byte[]{
                                 (byte)(var8 >>> 56),
                                 (byte)(var8 >>> 48),
                                 (byte)(var8 >>> 40),
                                 (byte)(var8 >>> 32),
                                 (byte)(var8 >>> 24),
                                 (byte)(var8 >>> 16),
                                 (byte)(var8 >>> 8),
                                 (byte)var8
                              }
                           );
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new ConcurrentHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0092qónJ²§;¶FôØ¢<·T";
                                 var5 = "\u0092qónJ²§;¶FôØ¢<·T".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "YÍ]¯¥ýªÎüdÕwâQdP *\u0080¥2OÝü;£ë\f\u0082\r\u0080/ÇQ§ÈuB'?«û\f@ºÇ\u008c\u007f\"";
                  var19 = "YÍ]¯¥ýªÎüdÕwâQdP *\u0080¥2OÝü;£ë\f\u0082\r\u0080/ÇQ§ÈuB'?«û\f@ºÇ\u008c\u007f\"".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17877;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/e8", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/e8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7289;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/e8", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/e8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 5;
         case 1 -> 52;
         case 2 -> 3;
         case 3 -> 61;
         case 4 -> 36;
         case 5 -> 34;
         case 6 -> 9;
         case 7 -> 10;
         case 8 -> 17;
         case 9 -> 23;
         case 10 -> 38;
         case 11 -> 28;
         case 12 -> 27;
         case 13 -> 0;
         case 14 -> 44;
         case 15 -> 11;
         case 16 -> 18;
         case 17 -> 2;
         case 18 -> 41;
         case 19 -> 6;
         case 20 -> 40;
         case 21 -> 35;
         case 22 -> 32;
         case 23 -> 45;
         case 24 -> 22;
         case 25 -> 56;
         case 26 -> 49;
         case 27 -> 55;
         case 28 -> 29;
         case 29 -> 12;
         case 30 -> 63;
         case 31 -> 21;
         case 32 -> 16;
         case 33 -> 1;
         case 34 -> 50;
         case 35 -> 37;
         case 36 -> 47;
         case 37 -> 4;
         case 38 -> 42;
         case 39 -> 13;
         case 40 -> 60;
         case 41 -> 7;
         case 42 -> 8;
         case 43 -> 51;
         case 44 -> 20;
         case 45 -> 53;
         case 46 -> 46;
         case 47 -> 54;
         case 48 -> 14;
         case 49 -> 39;
         case 50 -> 19;
         case 51 -> 48;
         case 52 -> 15;
         case 53 -> 25;
         case 54 -> 30;
         case 55 -> 59;
         case 56 -> 43;
         case 57 -> 57;
         case 58 -> 31;
         case 59 -> 26;
         case 60 -> 58;
         case 61 -> 33;
         case 62 -> 24;
         default -> 62;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "\u001e\u001c.0";
      h[1] = "=iS6lIHIX9}\u0006)GS2y\\]";
      h[2] = "m\u007fru";
      h[3] = "SQ\u007ftER&qt{T\u001dG\u007f\u007fpPG3";
      h[4] = "\u007fc\u0004\"";
      h[5] = "\u001buex\u001cznUnw\r5\u000f[e|\to{";
      h[6] = "H8iX\u0011VC7x\u0017pXH<|M";
      h[7] = "h5\u00022\u001a_\u001d\u0015\t=\u000b\u0010|\u001b\u00026\u000fJ\b";
      h[8] = "29l\\I)96}\u001341*1tZ";
      h[9] = "Xd^\u001csnSkOS\u0014n^`O\u001c1C@b]\u00108lF@P\u001e8rFlG\u0013";
      h[10] = "~\u0016\u0007&O\u0002\u000b6\f)^Mj8\u0007\"Z\u0017\u001e";
      h[11] = boolean.class;
      i[11] = "java/lang/Boolean";
      h[12] = "g\u001b\"\u0002`<\u0012;)\rqss5\"\u0006u)\u0007";
      h[13] = "-M\u00020";
      h[14] = "0gz4</EGq;-`$Iz0):P";
      h[15] = "Wji\u0003n&\"Jb\f\u007fiCDi\u0007{37";
      h[16] = void.class;
      i[16] = "java/lang/Void";
      h[17] = "\u001e\u0015]3\b_k5V<\u0019\u0010\n;]7\u001dJ~";
      h[18] = "\u0017@0J\r5b`;E\u001cz\u0003n0N\u0018 w";
      h[19] = "8&-R\nxM\u0006&]\u001b7,\b-V\u001fmX";
      h[20] = "'b#\u000b";
      h[21] = "I\u00136\u000e\u0001w<3=\u0001\u00108]=6\n\u0014b)";
      h[22] = "G\u0014la";
      h[23] = "\u001e|.\u001e";
      h[24] = "8\u001b!>ROM;*1C\u0000,5!:GZX";
      h[25] = "T\u001aoc";
      h[26] = ",d\u001dN";
      h[27] = "^-\u00073";
      h[28] = "Ox\u00077\u0018::X\f8\tu[V\u00073\r//";
      h[29] = "i\u001bk\u001e\\\u0006\u001c;`\u0011MI}5k\u001aI\u0013\t";
      h[30] = int.class;
      i[30] = "java/lang/Integer";
      h[31] = "4{Gc3\u0003A[Ll\"L UGg&\u0016T";
      h[32] = "\u0018\u001aT{";
      h[33] = "^3\"\u007f\f\rFo0\u0018\t}Z26%Z\u0001A!4\u007fj\u0010\u0004>7h\u0004\u0012\\44\u0018";
      h[34] = "i(6c7Fqt$\u0004\u00166m)\"9aJv: cQ\u000fqtb:.\fqxf\u0004";
      h[35] = "x]\u001fi\u0017i`\u0001\r\u000e\u0018\u0019|\\\u000b3AegO\tiq$|\fO7\u0015e&\f\u0014\u000e";
      h[36] = "\u001br\u0005I\bp\u0003.\u0017.5\u0000\u001fs\u0011\u0013^|\u0004`\u0013Inn\u0000,\bCReJo[.";
      h[37] = "{2p`e#,5~<T\u000e\u0014mh0kgp,200^";
      h[38] = "\u0018\u0002\u000657s\u001b\u0002\n1\tl!\u001e[u4<]\u0005Hwn\f\u001b\u0007P\u007fpq\u0018B\u00075\t";
      h[39] = "\u001aK\u0014NKW\u0002\u0017\u0006)n'\u001eJ\u0000\u0014\u001d[\u0005Y\u0002N-\u001bEM\u001fS\u0012A\u001dP\u0011)";
      h[40] = "\u001bXS0iQ\u0003\u0004AWF!\u001fYGj?]\u0004JE0\u000fA\u0017DDjp\\E@RW";
      h[41] = "q'\u00173.^~:Us\u0017O\u0010wUrgZb?\u001ffx7z\"\u00117mJ/#V4\u0017";
      h[42] = "-T^9\u001f]0VTvpvO[S|M\u00143@@~\u0017$r[\u00038I@3\u0001\u0003cp";
      h[43] = "\u007f\u0018iT3k|\u0018eP\rMF\u00044\u00140$:\u001f'\u0016j\u0014{\u0004dP4p:^d\u000b\r";
      h[44] = "LP(AA\u000fT\f:&N\u007f\u0012L&B\u001e\u0013]N)\u001c'APQ#\u001fK\u000eR^}&";
      h[45] = "l\u000f\u0006\u0012u>tS\u0014ujNh\u000e\u0012H#2s\u001d\u0010\u0012\u0013*bT\u0016\u001ba6vU\tu";
      h[46] = "\u0011?1\u0012pJ\u0012?=\u0016N\\(#lRs\u0005T8\u007fP)5\u0018}uY#GP7aFN";
      h[47] = "A\"\"^HgN?`\u001eqn r`\u001f\u0001cR:*\u000b\u001e\u000e";
      h[48] = "a2W\\~\nb2[X@\u0019X.\n\u001c}E$5\u0019\u001e'uhp\u0013\u0017-\u0007 :\u0007\b@";
      h[49] = "$\u001bfVUH<Gt1B8 \u001ar\f\u0003D;\tpV3]/\u0000jAHF)\u001881";
      h[50] = "XYZ9\u0002.Q^H6z*i\u0005\u00103\n$\u001bMZ'\u0015I";
      h[51] = ".ke\u000f5\u0017'lw\u0000M/\u001f7/\u0005=\u001dm\u007fe\u0011\"p";
      h[52] = "3BX:dF+\u001eJ]I67CL`2J,PN:\u0002\b/CSdnG-L\r]";
      h[53] = "I\fily\"QP{\u000bQRM\r}6/.V\u001e\u007fl\u001fb\u0013\u0014vfm*Y\u0000i\u000b";
      h[54] = "63u\u001em\u001753y\u001aS\u001a\u000f/(^nXs4;\\4he.7\u0018)\u00150/p\u001bS";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, e8.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(427837329678395L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(427837329678395L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(427837329678395L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 248 && var8 != 212 && var8 != 'j') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 240) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/e8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
