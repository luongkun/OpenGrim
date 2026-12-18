package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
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

public class CF_ {
   private static final CFp I;
   private static final CFp S;
   private static final CFp j;
   private static final CFp l;
   private static final CFp m;
   private static final CFp U;
   private final gi w = gi.O();
   private final p3 A;
   private static final long a = odd.fr(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[12];
   private static final String[] i = new String[12];

   CF_(p3 var1) {
      this.A = var1;
   }

   void S(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/wi
      // 012: astore 8
      // 014: dup
      // 015: bipush 6
      // 017: aaload
      // 018: checkcast java/lang/Float
      // 01b: invokevirtual java/lang/Float.floatValue ()F
      // 01e: fstore 9
      // 020: dup
      // 021: bipush 7
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 11
      // 02c: dup
      // 02d: bipush 9
      // 02f: aaload
      // 030: checkcast java/lang/Boolean
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: istore 10
      // 038: dup
      // 039: bipush 4
      // 03a: aaload
      // 03b: checkcast java/lang/Float
      // 03e: invokevirtual java/lang/Float.floatValue ()F
      // 041: fstore 6
      // 043: dup
      // 044: bipush 10
      // 046: aaload
      // 047: checkcast java/lang/Float
      // 04a: invokevirtual java/lang/Float.floatValue ()F
      // 04d: fstore 5
      // 04f: dup
      // 050: bipush 5
      // 051: aaload
      // 052: checkcast a/pD
      // 055: astore 12
      // 057: dup
      // 058: bipush 0
      // 059: aaload
      // 05a: checkcast java/lang/Long
      // 05d: invokevirtual java/lang/Long.longValue ()J
      // 060: lstore 2
      // 061: dup
      // 062: bipush 2
      // 063: aaload
      // 064: checkcast [I
      // 067: astore 7
      // 069: dup
      // 06a: bipush 8
      // 06c: aaload
      // 06d: checkcast java/lang/Float
      // 070: invokevirtual java/lang/Float.floatValue ()F
      // 073: fstore 13
      // 075: pop
      // 076: getstatic a/CF_.a J
      // 079: lload 2
      // 07a: lxor
      // 07b: lstore 2
      // 07c: lload 2
      // 07d: dup2
      // 07e: ldc2_w 30597363919232
      // 081: lxor
      // 082: lstore 14
      // 084: dup2
      // 085: ldc2_w 96865294256753
      // 088: lxor
      // 089: lstore 16
      // 08b: dup2
      // 08c: ldc2_w 118190107053579
      // 08f: lxor
      // 090: lstore 18
      // 092: dup2
      // 093: ldc2_w 21268709417434
      // 096: lxor
      // 097: lstore 20
      // 099: dup2
      // 09a: ldc2_w 90147632116511
      // 09d: lxor
      // 09e: lstore 22
      // 0a0: dup2
      // 0a1: ldc2_w 55787522479951
      // 0a4: lxor
      // 0a5: dup2
      // 0a6: bipush 56
      // 0a8: lushr
      // 0a9: l2i
      // 0aa: istore 24
      // 0ac: dup2
      // 0ad: bipush 8
      // 0af: lshl
      // 0b0: bipush 32
      // 0b2: lushr
      // 0b3: l2i
      // 0b4: istore 25
      // 0b6: dup2
      // 0b7: bipush 40
      // 0b9: lshl
      // 0ba: bipush 40
      // 0bc: lushr
      // 0bd: l2i
      // 0be: istore 26
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: ldc2_w 8261152854700537962
      // 0c5: lload 2
      // 0c6: invokedynamic Æ (JJ)[La/AY; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: astore 27
      // 0cd: iload 10
      // 0cf: dup
      // 0d0: istore 36
      // 0d2: aload 27
      // 0d4: ifnull 121
      // 0d7: ifne 104
      // 0da: goto 0e7
      // 0dd: ldc2_w 8261280840553708892
      // 0e0: lload 2
      // 0e1: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: iload 36
      // 0e9: sipush 14567
      // 0ec: ldc2_w 4267058151848111218
      // 0ef: lload 2
      // 0f0: lconst_1
      // 0f1: lcmp
      // 0f2: ifle 10e
      // 0f5: lload 2
      // 0f6: lxor
      // 0f7: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ixor
      // 0fd: istore 37
      // 0ff: aload 27
      // 101: ifnonnull 5a0
      // 104: iload 36
      // 106: sipush 15563
      // 109: ldc2_w 7822438991828019286
      // 10c: lload 2
      // 10d: lxor
      // 10e: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ixor
      // 114: goto 121
      // 117: ldc2_w 8261280840553708892
      // 11a: lload 2
      // 11b: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: istore 37
      // 123: lload 2
      // 124: lconst_0
      // 125: lcmp
      // 126: ifle 12e
      // 129: aload 27
      // 12b: ifnonnull 5a0
      // 12e: aload 8
      // 130: invokevirtual a/wi.B ()La/FZ;
      // 133: aload 7
      // 135: aload 8
      // 137: invokevirtual a/wi.E ()F
      // 13a: invokevirtual a/FZ.O ([IF)F
      // 13d: aload 27
      // 13f: ifnull 1bd
      // 142: lconst_1
      // 143: lload 2
      // 144: lcmp
      // 145: ifge 220
      // 148: goto 155
      // 14b: ldc2_w 8261280840553708892
      // 14e: lload 2
      // 14f: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: fload 13
      // 157: fcmpg
      // 158: ifgt 1bb
      // 15b: goto 168
      // 15e: ldc2_w 8261280840553708892
      // 161: lload 2
      // 162: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: aload 0
      // 169: aload 8
      // 16b: aload 7
      // 16d: fload 4
      // 16f: fload 6
      // 171: aload 12
      // 173: fload 5
      // 175: lload 14
      // 177: bipush 7
      // 179: anewarray 4
      // 17c: dup_x2
      // 17d: dup_x2
      // 17e: pop
      // 17f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 182: bipush 6
      // 184: swap
      // 185: aastore
      // 186: dup_x1
      // 187: swap
      // 188: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18b: bipush 5
      // 18c: swap
      // 18d: aastore
      // 18e: dup_x1
      // 18f: swap
      // 190: bipush 4
      // 191: swap
      // 192: aastore
      // 193: dup_x1
      // 194: swap
      // 195: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 198: bipush 3
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a0: bipush 2
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x1
      // 1a4: swap
      // 1a5: bipush 1
      // 1a6: swap
      // 1a7: aastore
      // 1a8: dup_x1
      // 1a9: swap
      // 1aa: bipush 0
      // 1ab: swap
      // 1ac: aastore
      // 1ad: invokevirtual a/CF_.U ([Ljava/lang/Object;)V
      // 1b0: return
      // 1b1: ldc2_w 8261280840553708892
      // 1b4: lload 2
      // 1b5: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: fload 13
      // 1bd: invokestatic java/lang/Float.isFinite (F)Z
      // 1c0: lload 2
      // 1c1: lconst_1
      // 1c2: lcmp
      // 1c3: iflt 1d4
      // 1c6: aload 27
      // 1c8: ifnull 211
      // 1cb: dup
      // 1cc: lload 2
      // 1cd: lconst_0
      // 1ce: lcmp
      // 1cf: ifle 203
      // 1d2: istore 36
      // 1d4: ifeq 1f4
      // 1d7: iload 36
      // 1d9: sipush 28826
      // 1dc: ldc2_w 3785722451775071236
      // 1df: lload 2
      // 1e0: lconst_0
      // 1e1: lcmp
      // 1e2: ifle 5ad
      // 1e5: lload 2
      // 1e6: lxor
      // 1e7: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: ixor
      // 1ed: istore 37
      // 1ef: aload 27
      // 1f1: ifnonnull 5a0
      // 1f4: iload 36
      // 1f6: sipush 21086
      // 1f9: ldc2_w 8608188496204334794
      // 1fc: lload 2
      // 1fd: lxor
      // 1fe: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: ixor
      // 204: goto 211
      // 207: ldc2_w 8261280840553708892
      // 20a: lload 2
      // 20b: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: athrow
      // 211: istore 37
      // 213: lconst_0
      // 214: lload 2
      // 215: lcmp
      // 216: ifgt 21e
      // 219: aload 27
      // 21b: ifnonnull 5a0
      // 21e: fload 13
      // 220: aload 27
      // 222: ifnull 260
      // 225: lload 2
      // 226: ldc2_w 5686358503810678363
      // 229: lcmp
      // 22a: ifge 260
      // 22d: goto 23a
      // 230: ldc2_w 8261280840553708892
      // 233: lload 2
      // 234: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: athrow
      // 23a: fconst_0
      // 23b: fcmpg
      // 23c: ifle 2d4
      // 23f: goto 24c
      // 242: ldc2_w 8261280840553708892
      // 245: lload 2
      // 246: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: athrow
      // 24c: fload 9
      // 24e: aload 27
      // 250: ifnull 275
      // 253: goto 260
      // 256: ldc2_w 8261280840553708892
      // 259: lload 2
      // 25a: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: athrow
      // 260: invokestatic java/lang/Float.isFinite (F)Z
      // 263: ifeq 2d4
      // 266: fload 11
      // 268: goto 275
      // 26b: ldc2_w 8261280840553708892
      // 26e: lload 2
      // 26f: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: athrow
      // 275: invokestatic java/lang/Float.isFinite (F)Z
      // 278: lconst_1
      // 279: lload 2
      // 27a: lcmp
      // 27b: ifgt 28e
      // 27e: aload 27
      // 280: ifnull 2cd
      // 283: dup
      // 284: ldc2_w 8709232824087047946
      // 287: lload 2
      // 288: lcmp
      // 289: iflt 2bf
      // 28c: istore 36
      // 28e: ifne 2b0
      // 291: iload 36
      // 293: ldc2_w 1882525960976228734
      // 296: lload 2
      // 297: lcmp
      // 298: iflt 5b3
      // 29b: sipush 6581
      // 29e: ldc2_w 3535507512363568431
      // 2a1: lload 2
      // 2a2: lxor
      // 2a3: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: ixor
      // 2a9: istore 37
      // 2ab: aload 27
      // 2ad: ifnonnull 5a0
      // 2b0: iload 36
      // 2b2: sipush 28454
      // 2b5: ldc2_w 6650911117092666294
      // 2b8: lload 2
      // 2b9: lxor
      // 2ba: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: ixor
      // 2c0: goto 2cd
      // 2c3: ldc2_w 8261280840553708892
      // 2c6: lload 2
      // 2c7: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: athrow
      // 2cd: istore 37
      // 2cf: aload 27
      // 2d1: ifnonnull 5a0
      // 2d4: aload 0
      // 2d5: aload 8
      // 2d7: aload 7
      // 2d9: fload 4
      // 2db: fload 6
      // 2dd: aload 12
      // 2df: fload 5
      // 2e1: lload 14
      // 2e3: bipush 7
      // 2e5: anewarray 4
      // 2e8: dup_x2
      // 2e9: dup_x2
      // 2ea: pop
      // 2eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ee: bipush 6
      // 2f0: swap
      // 2f1: aastore
      // 2f2: dup_x1
      // 2f3: swap
      // 2f4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2f7: bipush 5
      // 2f8: swap
      // 2f9: aastore
      // 2fa: dup_x1
      // 2fb: swap
      // 2fc: bipush 4
      // 2fd: swap
      // 2fe: aastore
      // 2ff: dup_x1
      // 300: swap
      // 301: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 304: bipush 3
      // 305: swap
      // 306: aastore
      // 307: dup_x1
      // 308: swap
      // 309: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 30c: bipush 2
      // 30d: swap
      // 30e: aastore
      // 30f: dup_x1
      // 310: swap
      // 311: bipush 1
      // 312: swap
      // 313: aastore
      // 314: dup_x1
      // 315: swap
      // 316: bipush 0
      // 317: swap
      // 318: aastore
      // 319: invokevirtual a/CF_.U ([Ljava/lang/Object;)V
      // 31c: return
      // 31d: fload 9
      // 31f: fconst_0
      // 320: fconst_1
      // 321: invokestatic java/lang/Math.clamp (FFF)F
      // 324: f2d
      // 325: dstore 28
      // 327: fload 11
      // 329: f2d
      // 32a: dload 28
      // 32c: dconst_1
      // 32d: invokestatic java/lang/Math.clamp (DDD)D
      // 330: dstore 30
      // 332: dload 30
      // 334: dload 28
      // 336: dcmpg
      // 337: aload 27
      // 339: ifnull 3b6
      // 33c: ifgt 39f
      // 33f: goto 34c
      // 342: ldc2_w 8261280840553708892
      // 345: lload 2
      // 346: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: athrow
      // 34c: aload 0
      // 34d: aload 8
      // 34f: aload 7
      // 351: fload 4
      // 353: fload 6
      // 355: aload 12
      // 357: fload 5
      // 359: lload 14
      // 35b: bipush 7
      // 35d: anewarray 4
      // 360: dup_x2
      // 361: dup_x2
      // 362: pop
      // 363: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 366: bipush 6
      // 368: swap
      // 369: aastore
      // 36a: dup_x1
      // 36b: swap
      // 36c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 36f: bipush 5
      // 370: swap
      // 371: aastore
      // 372: dup_x1
      // 373: swap
      // 374: bipush 4
      // 375: swap
      // 376: aastore
      // 377: dup_x1
      // 378: swap
      // 379: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 37c: bipush 3
      // 37d: swap
      // 37e: aastore
      // 37f: dup_x1
      // 380: swap
      // 381: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 384: bipush 2
      // 385: swap
      // 386: aastore
      // 387: dup_x1
      // 388: swap
      // 389: bipush 1
      // 38a: swap
      // 38b: aastore
      // 38c: dup_x1
      // 38d: swap
      // 38e: bipush 0
      // 38f: swap
      // 390: aastore
      // 391: invokevirtual a/CF_.U ([Ljava/lang/Object;)V
      // 394: return
      // 395: ldc2_w 8261280840553708892
      // 398: lload 2
      // 399: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39e: athrow
      // 39f: aload 12
      // 3a1: aload 27
      // 3a3: ifnull 3bb
      // 3a6: instanceof a/sz
      // 3a9: goto 3b6
      // 3ac: ldc2_w 8261280840553708892
      // 3af: lload 2
      // 3b0: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b5: athrow
      // 3b6: ifeq 458
      // 3b9: aload 12
      // 3bb: checkcast a/sz
      // 3be: astore 32
      // 3c0: lconst_1
      // 3c1: lload 2
      // 3c2: lcmp
      // 3c3: ifgt 3cb
      // 3c6: aload 27
      // 3c8: ifnull 457
      // 3cb: fload 5
      // 3cd: fconst_0
      // 3ce: fcmpg
      // 3cf: ifgt 458
      // 3d2: goto 3df
      // 3d5: ldc2_w 8261280840553708892
      // 3d8: lload 2
      // 3d9: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: athrow
      // 3df: aload 0
      // 3e0: aload 8
      // 3e2: aload 7
      // 3e4: fload 4
      // 3e6: fload 6
      // 3e8: aload 32
      // 3ea: dload 28
      // 3ec: dload 30
      // 3ee: fload 13
      // 3f0: bipush 4
      // 3f1: anewarray 4
      // 3f4: dup_x1
      // 3f5: swap
      // 3f6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3f9: bipush 3
      // 3fa: swap
      // 3fb: aastore
      // 3fc: dup_x2
      // 3fd: dup_x2
      // 3fe: pop
      // 3ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 402: bipush 2
      // 403: swap
      // 404: aastore
      // 405: dup_x2
      // 406: dup_x2
      // 407: pop
      // 408: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 40b: bipush 1
      // 40c: swap
      // 40d: aastore
      // 40e: dup_x1
      // 40f: swap
      // 410: bipush 0
      // 411: swap
      // 412: aastore
      // 413: invokestatic a/CF_.r ([Ljava/lang/Object;)La/MU;
      // 416: lload 18
      // 418: dup2_x1
      // 419: pop2
      // 41a: bipush 6
      // 41c: anewarray 4
      // 41f: dup_x1
      // 420: swap
      // 421: bipush 5
      // 422: swap
      // 423: aastore
      // 424: dup_x2
      // 425: dup_x2
      // 426: pop
      // 427: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 42a: bipush 4
      // 42b: swap
      // 42c: aastore
      // 42d: dup_x1
      // 42e: swap
      // 42f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 432: bipush 3
      // 433: swap
      // 434: aastore
      // 435: dup_x1
      // 436: swap
      // 437: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 43a: bipush 2
      // 43b: swap
      // 43c: aastore
      // 43d: dup_x1
      // 43e: swap
      // 43f: bipush 1
      // 440: swap
      // 441: aastore
      // 442: dup_x1
      // 443: swap
      // 444: bipush 0
      // 445: swap
      // 446: aastore
      // 447: invokevirtual a/CF_.l ([Ljava/lang/Object;)V
      // 44a: goto 457
      // 44d: ldc2_w 8261280840553708892
      // 450: lload 2
      // 451: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 456: athrow
      // 457: return
      // 458: aload 0
      // 459: iload 24
      // 45b: i2b
      // 45c: iload 25
      // 45e: aload 8
      // 460: iload 26
      // 462: aload 7
      // 464: bipush 5
      // 465: anewarray 4
      // 468: dup_x1
      // 469: swap
      // 46a: bipush 4
      // 46b: swap
      // 46c: aastore
      // 46d: dup_x1
      // 46e: swap
      // 46f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 472: bipush 3
      // 473: swap
      // 474: aastore
      // 475: dup_x1
      // 476: swap
      // 477: bipush 2
      // 478: swap
      // 479: aastore
      // 47a: dup_x1
      // 47b: swap
      // 47c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 47f: bipush 1
      // 480: swap
      // 481: aastore
      // 482: dup_x1
      // 483: swap
      // 484: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 487: bipush 0
      // 488: swap
      // 489: aastore
      // 48a: invokevirtual a/CF_.C ([Ljava/lang/Object;)[I
      // 48d: astore 32
      // 48f: aload 32
      // 491: arraylength
      // 492: ifne 4a0
      // 495: return
      // 496: ldc2_w 8261280840553708892
      // 499: lload 2
      // 49a: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49f: athrow
      // 4a0: aload 8
      // 4a2: invokevirtual a/wi.D ()F
      // 4a5: fstore 33
      // 4a7: aload 8
      // 4a9: invokevirtual a/wi.Q ()F
      // 4ac: fload 33
      // 4ae: invokestatic java/lang/Math.max (FF)F
      // 4b1: fstore 34
      // 4b3: aload 0
      // 4b4: getfield a/CF_.A La/p3;
      // 4b7: aload 0
      // 4b8: aload 8
      // 4ba: aload 32
      // 4bc: bipush 1
      // 4bd: anewarray 4
      // 4c0: dup_x1
      // 4c1: swap
      // 4c2: bipush 0
      // 4c3: swap
      // 4c4: aastore
      // 4c5: invokestatic a/CF_.O ([Ljava/lang/Object;)Ljava/lang/CharSequence;
      // 4c8: lload 20
      // 4ca: bipush 3
      // 4cb: anewarray 4
      // 4ce: dup_x2
      // 4cf: dup_x2
      // 4d0: pop
      // 4d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d4: bipush 2
      // 4d5: swap
      // 4d6: aastore
      // 4d7: dup_x1
      // 4d8: swap
      // 4d9: bipush 1
      // 4da: swap
      // 4db: aastore
      // 4dc: dup_x1
      // 4dd: swap
      // 4de: bipush 0
      // 4df: swap
      // 4e0: aastore
      // 4e1: invokevirtual a/CF_.A ([Ljava/lang/Object;)La/CEP;
      // 4e4: fload 4
      // 4e6: fload 6
      // 4e8: aload 12
      // 4ea: dload 28
      // 4ec: dload 30
      // 4ee: fload 13
      // 4f0: fload 34
      // 4f2: fload 34
      // 4f4: fload 33
      // 4f6: fsub
      // 4f7: lload 16
      // 4f9: dup2_x1
      // 4fa: pop2
      // 4fb: bipush 11
      // 4fd: anewarray 4
      // 500: dup_x1
      // 501: swap
      // 502: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 505: bipush 10
      // 507: swap
      // 508: aastore
      // 509: dup_x2
      // 50a: dup_x2
      // 50b: pop
      // 50c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50f: bipush 9
      // 511: swap
      // 512: aastore
      // 513: dup_x1
      // 514: swap
      // 515: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 518: bipush 8
      // 51a: swap
      // 51b: aastore
      // 51c: dup_x1
      // 51d: swap
      // 51e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 521: bipush 7
      // 523: swap
      // 524: aastore
      // 525: dup_x2
      // 526: dup_x2
      // 527: pop
      // 528: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 52b: bipush 6
      // 52d: swap
      // 52e: aastore
      // 52f: dup_x2
      // 530: dup_x2
      // 531: pop
      // 532: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 535: bipush 5
      // 536: swap
      // 537: aastore
      // 538: dup_x1
      // 539: swap
      // 53a: bipush 4
      // 53b: swap
      // 53c: aastore
      // 53d: dup_x1
      // 53e: swap
      // 53f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 542: bipush 3
      // 543: swap
      // 544: aastore
      // 545: dup_x1
      // 546: swap
      // 547: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 54a: bipush 2
      // 54b: swap
      // 54c: aastore
      // 54d: dup_x1
      // 54e: swap
      // 54f: bipush 1
      // 550: swap
      // 551: aastore
      // 552: dup_x1
      // 553: swap
      // 554: bipush 0
      // 555: swap
      // 556: aastore
      // 557: invokestatic a/CF_.C ([Ljava/lang/Object;)La/cu;
      // 55a: astore 35
      // 55c: aload 0
      // 55d: getfield a/CF_.A La/p3;
      // 560: fload 5
      // 562: fconst_0
      // 563: fcmpl
      // 564: ifle 598
      // 567: aload 0
      // 568: aload 35
      // 56a: fload 5
      // 56c: lload 22
      // 56e: bipush 3
      // 56f: anewarray 4
      // 572: dup_x2
      // 573: dup_x2
      // 574: pop
      // 575: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 578: bipush 2
      // 579: swap
      // 57a: aastore
      // 57b: dup_x1
      // 57c: swap
      // 57d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 580: bipush 1
      // 581: swap
      // 582: aastore
      // 583: dup_x1
      // 584: swap
      // 585: bipush 0
      // 586: swap
      // 587: aastore
      // 588: invokevirtual a/CF_.D ([Ljava/lang/Object;)La/cu;
      // 58b: goto 59a
      // 58e: ldc2_w 8261280840553708892
      // 591: lload 2
      // 592: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 597: athrow
      // 598: aload 35
      // 59a: invokeinterface a/p3.I (La/TD;)V 2
      // 59f: return
      // 5a0: iload 37
      // 5a2: iload 36
      // 5a4: ixor
      // 5a5: sipush 14567
      // 5a8: ldc2_w 4267058151848111218
      // 5ab: lload 2
      // 5ac: lxor
      // 5ad: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b2: ixor
      // 5b3: tableswitch 37 0 5 -1157 -662 -917 -735 -1016 -735
      // 5d8: aconst_null
      // 5d9: athrow
      // try (121 -> 124): 125 a/Pl
      // try (141 -> 150): 151 a/Pl
      // try (160 -> 170): 175 a/Pl
      // try (162 -> 182): 183 a/Pl
      // try (179 -> 239): 239 a/Pl
      // try (270 -> 279): 280 a/Pl
      // try (289 -> 294): 299 a/Pl
      // try (291 -> 306): 307 a/Pl
      // try (303 -> 314): 315 a/Pl
      // try (319 -> 322): 323 a/Pl
      // try (353 -> 362): 363 a/Pl
      // try (434 -> 440): 441 a/Pl
      // try (439 -> 497): 497 a/Pl
      // try (501 -> 505): 506 a/Pl
      // try (518 -> 524): 525 a/Pl
      // try (520 -> 606): 607 a/Pl
      // try (651 -> 655): 655 a/Pl
      // try (784 -> 816): 816 a/Pl
   }

   void O(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 8
      // 00e: aaload
      // 00f: checkcast java/lang/Boolean
      // 012: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 015: istore 6
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast a/wi
      // 01d: astore 10
      // 01f: dup
      // 020: bipush 2
      // 021: aaload
      // 022: checkcast java/util/List
      // 025: astore 9
      // 027: dup
      // 028: bipush 5
      // 029: aaload
      // 02a: checkcast java/lang/Float
      // 02d: invokevirtual java/lang/Float.floatValue ()F
      // 030: fstore 5
      // 032: dup
      // 033: bipush 3
      // 034: aaload
      // 035: checkcast java/lang/Float
      // 038: invokevirtual java/lang/Float.floatValue ()F
      // 03b: fstore 7
      // 03d: dup
      // 03e: bipush 6
      // 040: aaload
      // 041: checkcast java/lang/Float
      // 044: invokevirtual java/lang/Float.floatValue ()F
      // 047: fstore 11
      // 049: dup
      // 04a: bipush 7
      // 04c: aaload
      // 04d: checkcast java/lang/Float
      // 050: invokevirtual java/lang/Float.floatValue ()F
      // 053: fstore 8
      // 055: dup
      // 056: bipush 4
      // 057: aaload
      // 058: checkcast java/lang/Float
      // 05b: invokevirtual java/lang/Float.floatValue ()F
      // 05e: fstore 2
      // 05f: pop
      // 060: getstatic a/CF_.a J
      // 063: lload 3
      // 064: lxor
      // 065: lstore 3
      // 066: lload 3
      // 067: dup2
      // 068: ldc2_w 33519711154261
      // 06b: lxor
      // 06c: lstore 12
      // 06e: dup2
      // 06f: ldc2_w 2791615662475
      // 072: lxor
      // 073: dup2
      // 074: bipush 56
      // 076: lushr
      // 077: l2i
      // 078: istore 14
      // 07a: dup2
      // 07b: bipush 8
      // 07d: lshl
      // 07e: bipush 32
      // 080: lushr
      // 081: l2i
      // 082: istore 15
      // 084: dup2
      // 085: bipush 40
      // 087: lshl
      // 088: bipush 40
      // 08a: lushr
      // 08b: l2i
      // 08c: istore 16
      // 08e: pop2
      // 08f: pop2
      // 090: ldc2_w 3198033973759862446
      // 093: lload 3
      // 094: invokedynamic Æ (JJ)[La/AY; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: astore 17
      // 09b: aload 9
      // 09d: invokeinterface java/util/List.isEmpty ()Z 1
      // 0a2: aload 17
      // 0a4: ifnull 0ba
      // 0a7: ifeq 0b8
      // 0aa: goto 0b7
      // 0ad: ldc2_w 3198056096720151448
      // 0b0: lload 3
      // 0b1: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: return
      // 0b8: iload 6
      // 0ba: aload 17
      // 0bc: lload 3
      // 0bd: ldc2_w 7488621696775612574
      // 0c0: lcmp
      // 0c1: ifgt 0f8
      // 0c4: ifnull 0f6
      // 0c7: ifeq 10f
      // 0ca: goto 0d7
      // 0cd: ldc2_w 3198056096720151448
      // 0d0: lload 3
      // 0d1: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 10
      // 0d9: invokevirtual a/wi.B ()La/FZ;
      // 0dc: aload 9
      // 0de: aload 10
      // 0e0: invokevirtual a/wi.E ()F
      // 0e3: invokevirtual a/FZ.z (Ljava/util/List;F)F
      // 0e6: fload 8
      // 0e8: fcmpl
      // 0e9: goto 0f6
      // 0ec: ldc2_w 3198056096720151448
      // 0ef: lload 3
      // 0f0: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 17
      // 0f8: ifnull 10c
      // 0fb: ifle 10f
      // 0fe: goto 10b
      // 101: ldc2_w 3198056096720151448
      // 104: lload 3
      // 105: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: bipush 1
      // 10c: goto 110
      // 10f: bipush 0
      // 110: istore 18
      // 112: fload 5
      // 114: fconst_0
      // 115: fconst_1
      // 116: invokestatic java/lang/Math.clamp (FFF)F
      // 119: f2d
      // 11a: dstore 19
      // 11c: fload 11
      // 11e: f2d
      // 11f: dload 19
      // 121: dconst_1
      // 122: invokestatic java/lang/Math.clamp (DDD)D
      // 125: dstore 21
      // 127: iload 18
      // 129: lconst_0
      // 12a: lload 3
      // 12b: lcmp
      // 12c: ifge 156
      // 12f: aload 17
      // 131: ifnull 156
      // 134: ifeq 2c6
      // 137: goto 144
      // 13a: ldc2_w 3198056096720151448
      // 13d: lload 3
      // 13e: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: fload 8
      // 146: invokestatic java/lang/Float.isFinite (F)Z
      // 149: goto 156
      // 14c: ldc2_w 3198056096720151448
      // 14f: lload 3
      // 150: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aload 17
      // 158: ifnull 2c4
      // 15b: ifeq 2c3
      // 15e: goto 16b
      // 161: ldc2_w 3198056096720151448
      // 164: lload 3
      // 165: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: fload 8
      // 16d: fconst_0
      // 16e: fcmpg
      // 16f: dup
      // 170: istore 30
      // 172: aload 17
      // 174: ifnull 1c1
      // 177: ifle 1a4
      // 17a: goto 187
      // 17d: ldc2_w 3198056096720151448
      // 180: lload 3
      // 181: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: iload 30
      // 189: sipush 13260
      // 18c: ldc2_w 4146456858133412249
      // 18f: lload 3
      // 190: lxor
      // 191: lload 3
      // 192: lconst_1
      // 193: lcmp
      // 194: iflt 1ae
      // 197: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: ixor
      // 19d: istore 31
      // 19f: aload 17
      // 1a1: ifnonnull 487
      // 1a4: iload 30
      // 1a6: sipush 13214
      // 1a9: ldc2_w 3813516459669043676
      // 1ac: lload 3
      // 1ad: lxor
      // 1ae: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: ixor
      // 1b4: goto 1c1
      // 1b7: ldc2_w 3198056096720151448
      // 1ba: lload 3
      // 1bb: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: istore 31
      // 1c3: aload 17
      // 1c5: ifnonnull 487
      // 1c8: fload 5
      // 1ca: invokestatic java/lang/Float.isFinite (F)Z
      // 1cd: aload 17
      // 1cf: ifnull 22b
      // 1d2: lload 3
      // 1d3: lconst_1
      // 1d4: lcmp
      // 1d5: ifle 49a
      // 1d8: goto 1e5
      // 1db: ldc2_w 3198056096720151448
      // 1de: lload 3
      // 1df: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: dup
      // 1e6: lload 3
      // 1e7: lconst_1
      // 1e8: lcmp
      // 1e9: iflt 21d
      // 1ec: istore 30
      // 1ee: ifeq 20e
      // 1f1: iload 30
      // 1f3: sipush 29472
      // 1f6: lconst_0
      // 1f7: lload 3
      // 1f8: lcmp
      // 1f9: ifge 499
      // 1fc: ldc2_w 7875174900006156671
      // 1ff: lload 3
      // 200: lxor
      // 201: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: ixor
      // 207: istore 31
      // 209: aload 17
      // 20b: ifnonnull 487
      // 20e: iload 30
      // 210: sipush 4265
      // 213: ldc2_w 944219348699323130
      // 216: lload 3
      // 217: lxor
      // 218: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ixor
      // 21e: goto 22b
      // 221: ldc2_w 3198056096720151448
      // 224: lload 3
      // 225: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: athrow
      // 22b: istore 31
      // 22d: lconst_1
      // 22e: lload 3
      // 22f: lcmp
      // 230: ifgt 238
      // 233: aload 17
      // 235: ifnonnull 487
      // 238: fload 11
      // 23a: invokestatic java/lang/Float.isFinite (F)Z
      // 23d: aload 17
      // 23f: ifnull 2c4
      // 242: goto 24f
      // 245: ldc2_w 3198056096720151448
      // 248: lload 3
      // 249: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: athrow
      // 24f: ifeq 2c3
      // 252: goto 25f
      // 255: ldc2_w 3198056096720151448
      // 258: lload 3
      // 259: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: athrow
      // 25f: dload 21
      // 261: dload 19
      // 263: dcmpg
      // 264: aload 17
      // 266: ifnull 2bc
      // 269: goto 276
      // 26c: ldc2_w 3198056096720151448
      // 26f: lload 3
      // 270: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: athrow
      // 276: dup
      // 277: lload 3
      // 278: lconst_1
      // 279: lcmp
      // 27a: iflt 2ae
      // 27d: istore 30
      // 27f: ifgt 29f
      // 282: iload 30
      // 284: sipush 7049
      // 287: ldc2_w 6068842373736698334
      // 28a: lload 3
      // 28b: lconst_1
      // 28c: lload 3
      // 28d: lcmp
      // 28e: ifgt 493
      // 291: lxor
      // 292: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: ixor
      // 298: istore 31
      // 29a: aload 17
      // 29c: ifnonnull 487
      // 29f: iload 30
      // 2a1: sipush 2839
      // 2a4: ldc2_w 3300409725811884353
      // 2a7: lload 3
      // 2a8: lxor
      // 2a9: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: ixor
      // 2af: goto 2bc
      // 2b2: ldc2_w 3198056096720151448
      // 2b5: lload 3
      // 2b6: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: athrow
      // 2bc: istore 31
      // 2be: aload 17
      // 2c0: ifnonnull 487
      // 2c3: bipush 0
      // 2c4: istore 18
      // 2c6: new java/util/ArrayList
      // 2c9: dup
      // 2ca: aload 9
      // 2cc: invokeinterface java/util/List.size ()I 1
      // 2d1: invokespecial java/util/ArrayList.<init> (I)V
      // 2d4: astore 23
      // 2d6: aload 9
      // 2d8: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2dd: astore 24
      // 2df: aload 24
      // 2e1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2e6: ifeq 427
      // 2e9: aload 24
      // 2eb: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2f0: checkcast a/eM
      // 2f3: astore 25
      // 2f5: aload 17
      // 2f7: ifnull 486
      // 2fa: aload 25
      // 2fc: invokevirtual a/eM.CG ()Z
      // 2ff: ifeq 327
      // 302: goto 30f
      // 305: ldc2_w 3198056096720151448
      // 308: lload 3
      // 309: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: athrow
      // 30f: getstatic a/Gp.k La/FZ;
      // 312: aload 10
      // 314: invokevirtual a/wi.E ()F
      // 317: invokevirtual a/FZ.M (F)La/wi;
      // 31a: goto 329
      // 31d: ldc2_w 3198056096720151448
      // 320: lload 3
      // 321: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: athrow
      // 327: aload 10
      // 329: astore 26
      // 32b: aload 0
      // 32c: iload 14
      // 32e: i2b
      // 32f: iload 15
      // 331: aload 26
      // 333: aload 25
      // 335: invokevirtual a/eM.uK ()Ljava/lang/String;
      // 338: invokevirtual java/lang/String.codePoints ()Ljava/util/stream/IntStream;
      // 33b: invokeinterface java/util/stream/IntStream.toArray ()[I 1
      // 340: iload 16
      // 342: swap
      // 343: bipush 5
      // 344: anewarray 4
      // 347: dup_x1
      // 348: swap
      // 349: bipush 4
      // 34a: swap
      // 34b: aastore
      // 34c: dup_x1
      // 34d: swap
      // 34e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 351: bipush 3
      // 352: swap
      // 353: aastore
      // 354: dup_x1
      // 355: swap
      // 356: bipush 2
      // 357: swap
      // 358: aastore
      // 359: dup_x1
      // 35a: swap
      // 35b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 35e: bipush 1
      // 35f: swap
      // 360: aastore
      // 361: dup_x1
      // 362: swap
      // 363: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 366: bipush 0
      // 367: swap
      // 368: aastore
      // 369: invokevirtual a/CF_.C ([Ljava/lang/Object;)[I
      // 36c: astore 27
      // 36e: aload 27
      // 370: arraylength
      // 371: aload 17
      // 373: ifnull 39d
      // 376: ifne 398
      // 379: goto 386
      // 37c: ldc2_w 3198056096720151448
      // 37f: lload 3
      // 380: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 385: athrow
      // 386: aload 17
      // 388: ifnonnull 2df
      // 38b: goto 398
      // 38e: ldc2_w 3198056096720151448
      // 391: lload 3
      // 392: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: athrow
      // 398: aload 25
      // 39a: invokevirtual a/eM.ij ()I
      // 39d: invokestatic a/od.A (I)La/od;
      // 3a0: astore 28
      // 3a2: iload 18
      // 3a4: ifeq 3e2
      // 3a7: aload 28
      // 3a9: dload 19
      // 3ab: dload 21
      // 3ad: fload 8
      // 3af: bipush 4
      // 3b0: anewarray 4
      // 3b3: dup_x1
      // 3b4: swap
      // 3b5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3b8: bipush 3
      // 3b9: swap
      // 3ba: aastore
      // 3bb: dup_x2
      // 3bc: dup_x2
      // 3bd: pop
      // 3be: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c1: bipush 2
      // 3c2: swap
      // 3c3: aastore
      // 3c4: dup_x2
      // 3c5: dup_x2
      // 3c6: pop
      // 3c7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ca: bipush 1
      // 3cb: swap
      // 3cc: aastore
      // 3cd: dup_x1
      // 3ce: swap
      // 3cf: bipush 0
      // 3d0: swap
      // 3d1: aastore
      // 3d2: invokestatic a/CF_.r ([Ljava/lang/Object;)La/MU;
      // 3d5: goto 3e4
      // 3d8: ldc2_w 3198056096720151448
      // 3db: lload 3
      // 3dc: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: athrow
      // 3e2: aload 28
      // 3e4: astore 29
      // 3e6: aload 17
      // 3e8: aload 23
      // 3ea: new a/Cj
      // 3ed: dup
      // 3ee: aload 27
      // 3f0: bipush 1
      // 3f1: anewarray 4
      // 3f4: dup_x1
      // 3f5: swap
      // 3f6: bipush 0
      // 3f7: swap
      // 3f8: aastore
      // 3f9: invokestatic a/CF_.O ([Ljava/lang/Object;)Ljava/lang/CharSequence;
      // 3fc: aload 0
      // 3fd: aload 26
      // 3ff: lload 12
      // 401: bipush 2
      // 402: anewarray 4
      // 405: dup_x2
      // 406: dup_x2
      // 407: pop
      // 408: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40b: bipush 1
      // 40c: swap
      // 40d: aastore
      // 40e: dup_x1
      // 40f: swap
      // 410: bipush 0
      // 411: swap
      // 412: aastore
      // 413: invokevirtual a/CF_.b ([Ljava/lang/Object;)La/CFp;
      // 416: aload 29
      // 418: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 41b: invokespecial a/Cj.<init> (Ljava/lang/CharSequence;La/CFp;Ljava/util/List;)V
      // 41e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 423: pop
      // 424: ifnonnull 2df
      // 427: lload 3
      // 428: lconst_1
      // 429: lcmp
      // 42a: ifle 486
      // 42d: aload 23
      // 42f: invokeinterface java/util/List.isEmpty ()Z 1
      // 434: ifeq 442
      // 437: return
      // 438: ldc2_w 3198056096720151448
      // 43b: lload 3
      // 43c: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 441: athrow
      // 442: aload 0
      // 443: aload 0
      // 444: aload 23
      // 446: aload 10
      // 448: invokevirtual a/wi.E ()F
      // 44b: bipush 2
      // 44c: anewarray 4
      // 44f: dup_x1
      // 450: swap
      // 451: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 454: bipush 1
      // 455: swap
      // 456: aastore
      // 457: dup_x1
      // 458: swap
      // 459: bipush 0
      // 45a: swap
      // 45b: aastore
      // 45c: invokevirtual a/CF_.s ([Ljava/lang/Object;)La/CEP;
      // 45f: fload 7
      // 461: fload 2
      // 462: invokestatic a/VM.R ()La/VM;
      // 465: bipush 4
      // 466: anewarray 4
      // 469: dup_x1
      // 46a: swap
      // 46b: bipush 3
      // 46c: swap
      // 46d: aastore
      // 46e: dup_x1
      // 46f: swap
      // 470: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 473: bipush 2
      // 474: swap
      // 475: aastore
      // 476: dup_x1
      // 477: swap
      // 478: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 47b: bipush 1
      // 47c: swap
      // 47d: aastore
      // 47e: dup_x1
      // 47f: swap
      // 480: bipush 0
      // 481: swap
      // 482: aastore
      // 483: invokevirtual a/CF_.E ([Ljava/lang/Object;)V
      // 486: return
      // 487: iload 31
      // 489: iload 30
      // 48b: ixor
      // 48c: sipush 13214
      // 48f: ldc2_w 3813516459669043676
      // 492: lload 3
      // 493: lxor
      // 494: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: ixor
      // 49a: tableswitch 38 0 5 -471 -610 -471 -722 -471 -468
      // 4c0: aconst_null
      // 4c1: athrow
      // try (91 -> 96): 97 a/Pl
      // try (103 -> 110): 111 a/Pl
      // try (109 -> 123): 124 a/Pl
      // try (128 -> 131): 132 a/Pl
      // try (152 -> 160): 161 a/Pl
      // try (159 -> 167): 168 a/Pl
      // try (172 -> 175): 176 a/Pl
      // try (185 -> 188): 189 a/Pl
      // try (205 -> 214): 215 a/Pl
      // try (220 -> 226): 231 a/Pl
      // try (254 -> 263): 264 a/Pl
      // try (273 -> 279): 280 a/Pl
      // try (275 -> 285): 286 a/Pl
      // try (284 -> 295): 296 a/Pl
      // try (319 -> 328): 329 a/Pl
      // try (354 -> 359): 360 a/Pl
      // try (356 -> 369): 369 a/Pl
      // try (418 -> 423): 424 a/Pl
      // try (422 -> 430): 431 a/Pl
      // try (439 -> 474): 474 a/Pl
      // try (517 -> 525): 525 a/Pl
   }

   void W(Object[] var1) {
      float var2 = (Float)var1[3];
      float var5 = (Float)var1[2];
      Cj var7 = new Cj(Character.toString(((De)var1[1]).G()), I, List.of());
      CEP var10001 = this.s(new Object[]{List.of(var7), ((CH)var1[0]).B()});
      Object[] var10006 = new Object[]{null, null, var2, VM.q((pD)var1[4])};
      var10006[1] = var5;
      var10006[0] = var10001;
      this.E(var10006);
   }

   void l(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 8
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast [I
      // 01d: astore 7
      // 01f: dup
      // 020: bipush 3
      // 021: aaload
      // 022: checkcast java/lang/Float
      // 025: invokevirtual java/lang/Float.floatValue ()F
      // 028: fstore 6
      // 02a: dup
      // 02b: bipush 0
      // 02c: aaload
      // 02d: checkcast a/wi
      // 030: astore 2
      // 031: pop
      // 032: getstatic a/CF_.a J
      // 035: lload 4
      // 037: lxor
      // 038: lstore 4
      // 03a: lload 4
      // 03c: dup2
      // 03d: ldc2_w 40013870167837
      // 040: lxor
      // 041: lstore 9
      // 043: dup2
      // 044: ldc2_w 6053725929864
      // 047: lxor
      // 048: dup2
      // 049: bipush 56
      // 04b: lushr
      // 04c: l2i
      // 04d: istore 11
      // 04f: dup2
      // 050: bipush 8
      // 052: lshl
      // 053: bipush 32
      // 055: lushr
      // 056: l2i
      // 057: istore 12
      // 059: dup2
      // 05a: bipush 40
      // 05c: lshl
      // 05d: bipush 40
      // 05f: lushr
      // 060: l2i
      // 061: istore 13
      // 063: pop2
      // 064: pop2
      // 065: ldc2_w -6601514009583948115
      // 068: lload 4
      // 06a: invokedynamic Æ (JJ)[La/AY; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: astore 14
      // 071: aload 14
      // 073: aload 0
      // 074: iload 11
      // 076: i2b
      // 077: iload 12
      // 079: aload 2
      // 07a: iload 13
      // 07c: aload 7
      // 07e: bipush 5
      // 07f: anewarray 4
      // 082: dup_x1
      // 083: swap
      // 084: bipush 4
      // 085: swap
      // 086: aastore
      // 087: dup_x1
      // 088: swap
      // 089: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08c: bipush 3
      // 08d: swap
      // 08e: aastore
      // 08f: dup_x1
      // 090: swap
      // 091: bipush 2
      // 092: swap
      // 093: aastore
      // 094: dup_x1
      // 095: swap
      // 096: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 099: bipush 1
      // 09a: swap
      // 09b: aastore
      // 09c: dup_x1
      // 09d: swap
      // 09e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a1: bipush 0
      // 0a2: swap
      // 0a3: aastore
      // 0a4: invokevirtual a/CF_.C ([Ljava/lang/Object;)[I
      // 0a7: astore 15
      // 0a9: ifnull 127
      // 0ac: aload 15
      // 0ae: arraylength
      // 0af: ifne 0cc
      // 0b2: goto 0c0
      // 0b5: ldc2_w -6601502877419869285
      // 0b8: lload 4
      // 0ba: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: return
      // 0c1: ldc2_w -6601502877419869285
      // 0c4: lload 4
      // 0c6: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 0
      // 0cd: aload 0
      // 0ce: aload 2
      // 0cf: aload 15
      // 0d1: bipush 1
      // 0d2: anewarray 4
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: bipush 0
      // 0d8: swap
      // 0d9: aastore
      // 0da: invokestatic a/CF_.O ([Ljava/lang/Object;)Ljava/lang/CharSequence;
      // 0dd: lload 9
      // 0df: bipush 3
      // 0e0: anewarray 4
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e9: bipush 2
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x1
      // 0ed: swap
      // 0ee: bipush 1
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: bipush 0
      // 0f4: swap
      // 0f5: aastore
      // 0f6: invokevirtual a/CF_.A ([Ljava/lang/Object;)La/CEP;
      // 0f9: fload 8
      // 0fb: fload 6
      // 0fd: aload 1
      // 0fe: bipush 5
      // 0ff: aaload
      // 100: checkcast a/pD
      // 103: invokestatic a/VM.q (La/pD;)La/VM;
      // 106: bipush 4
      // 107: anewarray 4
      // 10a: dup_x1
      // 10b: swap
      // 10c: bipush 3
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x1
      // 110: swap
      // 111: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 114: bipush 2
      // 115: swap
      // 116: aastore
      // 117: dup_x1
      // 118: swap
      // 119: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 11c: bipush 1
      // 11d: swap
      // 11e: aastore
      // 11f: dup_x1
      // 120: swap
      // 121: bipush 0
      // 122: swap
      // 123: aastore
      // 124: invokevirtual a/CF_.E ([Ljava/lang/Object;)V
      // 127: return
      // try (107 -> 111): 112 a/Pl
      // try (108 -> 117): 117 a/Pl
   }

   void Y(Object[] var1) {
      float var3 = (Float)var1[4];
      long var4 = (Long)var1[1];
      String var6 = (String)var1[2];
      wi var8 = (wi)var1[0];
      float var2 = (Float)var1[3];
      pD var7 = (pD)var1[5];
      var4 = a ^ var4;
      long var9 = var4 ^ 22039451671504L;
      long var11 = var4 ^ 118941388534785L;
      long var13 = var4 ^ 100492883952082L;

      try {
         if (!z(new Object[]{var8, var13, var6})) {
            int[] var10002 = cb.q(var6);
            Object[] var10008 = new Object[]{null, null, null, null, var9, var7};
            var10008[3] = var3;
            var10008[2] = var2;
            var10008[1] = var10002;
            var10008[0] = var8;
            this.l(var10008);
            return;
         }
      } catch (Pl var15) {
         throw c<"Æ">(var15, -6377510133586892665L, var4);
      }

      CEP var10001 = this.A(new Object[]{var8, var6, var11});
      Object[] var10006 = new Object[]{null, null, var3, VM.q(var7)};
      var10006[1] = var2;
      var10006[0] = var10001;
      this.E(var10006);
   }

   void U(Object[] param1) {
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
      // 004: checkcast a/wi
      // 007: astore 4
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast a/pD
      // 00f: astore 6
      // 011: dup
      // 012: bipush 2
      // 013: aaload
      // 014: checkcast java/lang/Float
      // 017: invokevirtual java/lang/Float.floatValue ()F
      // 01a: fstore 5
      // 01c: dup
      // 01d: bipush 6
      // 01f: aaload
      // 020: checkcast java/lang/Long
      // 023: invokevirtual java/lang/Long.longValue ()J
      // 026: lstore 2
      // 027: dup
      // 028: bipush 1
      // 029: aaload
      // 02a: checkcast [I
      // 02d: astore 9
      // 02f: dup
      // 030: bipush 5
      // 031: aaload
      // 032: checkcast java/lang/Float
      // 035: invokevirtual java/lang/Float.floatValue ()F
      // 038: fstore 8
      // 03a: dup
      // 03b: bipush 3
      // 03c: aaload
      // 03d: checkcast java/lang/Float
      // 040: invokevirtual java/lang/Float.floatValue ()F
      // 043: fstore 7
      // 045: pop
      // 046: getstatic a/CF_.a J
      // 049: lload 2
      // 04a: lxor
      // 04b: lstore 2
      // 04c: lload 2
      // 04d: dup2
      // 04e: ldc2_w 22091687197234
      // 051: lxor
      // 052: lstore 10
      // 054: dup2
      // 055: ldc2_w 49376896171847
      // 058: lxor
      // 059: lstore 12
      // 05b: dup2
      // 05c: ldc2_w 128828491310595
      // 05f: lxor
      // 060: dup2
      // 061: bipush 56
      // 063: lushr
      // 064: l2i
      // 065: istore 14
      // 067: dup2
      // 068: bipush 8
      // 06a: lshl
      // 06b: bipush 32
      // 06d: lushr
      // 06e: l2i
      // 06f: istore 15
      // 071: dup2
      // 072: bipush 40
      // 074: lshl
      // 075: bipush 40
      // 077: lushr
      // 078: l2i
      // 079: istore 16
      // 07b: pop2
      // 07c: pop2
      // 07d: ldc2_w -8941398610790921946
      // 080: lload 2
      // 081: invokedynamic Æ (JJ)[La/AY; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: astore 17
      // 088: fload 8
      // 08a: fconst_0
      // 08b: fcmpg
      // 08c: ifgt 0d7
      // 08f: aload 0
      // 090: aload 4
      // 092: aload 9
      // 094: fload 5
      // 096: fload 7
      // 098: lload 12
      // 09a: aload 6
      // 09c: bipush 6
      // 09e: anewarray 4
      // 0a1: dup_x1
      // 0a2: swap
      // 0a3: bipush 5
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 4
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b4: bipush 3
      // 0b5: swap
      // 0b6: aastore
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0bc: bipush 2
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: invokevirtual a/CF_.l ([Ljava/lang/Object;)V
      // 0cc: return
      // 0cd: ldc2_w -8941421307926262768
      // 0d0: lload 2
      // 0d1: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 0
      // 0d8: iload 14
      // 0da: i2b
      // 0db: iload 15
      // 0dd: aload 4
      // 0df: iload 16
      // 0e1: aload 9
      // 0e3: bipush 5
      // 0e4: anewarray 4
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: bipush 4
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x1
      // 0ed: swap
      // 0ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f1: bipush 3
      // 0f2: swap
      // 0f3: aastore
      // 0f4: dup_x1
      // 0f5: swap
      // 0f6: bipush 2
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fe: bipush 1
      // 0ff: swap
      // 100: aastore
      // 101: dup_x1
      // 102: swap
      // 103: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 106: bipush 0
      // 107: swap
      // 108: aastore
      // 109: invokevirtual a/CF_.C ([Ljava/lang/Object;)[I
      // 10c: astore 18
      // 10e: lconst_1
      // 10f: lload 2
      // 110: lcmp
      // 111: ifge 119
      // 114: aload 17
      // 116: ifnull 196
      // 119: aload 18
      // 11b: arraylength
      // 11c: ifne 137
      // 11f: goto 12c
      // 122: ldc2_w -8941421307926262768
      // 125: lload 2
      // 126: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: return
      // 12d: ldc2_w -8941421307926262768
      // 130: lload 2
      // 131: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 0
      // 138: aload 0
      // 139: aload 4
      // 13b: aload 18
      // 13d: lload 10
      // 13f: bipush 3
      // 140: anewarray 4
      // 143: dup_x2
      // 144: dup_x2
      // 145: pop
      // 146: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 149: bipush 2
      // 14a: swap
      // 14b: aastore
      // 14c: dup_x1
      // 14d: swap
      // 14e: bipush 1
      // 14f: swap
      // 150: aastore
      // 151: dup_x1
      // 152: swap
      // 153: bipush 0
      // 154: swap
      // 155: aastore
      // 156: invokevirtual a/CF_.y ([Ljava/lang/Object;)La/CEP;
      // 159: fload 5
      // 15b: fload 7
      // 15d: aload 6
      // 15f: invokestatic a/VM.q (La/pD;)La/VM;
      // 162: bipush 4
      // 163: anewarray 4
      // 166: dup_x1
      // 167: swap
      // 168: bipush 3
      // 169: swap
      // 16a: aastore
      // 16b: dup_x1
      // 16c: swap
      // 16d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 170: bipush 2
      // 171: swap
      // 172: aastore
      // 173: dup_x1
      // 174: swap
      // 175: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 178: bipush 1
      // 179: swap
      // 17a: aastore
      // 17b: dup_x1
      // 17c: swap
      // 17d: bipush 0
      // 17e: swap
      // 17f: aastore
      // 180: invokevirtual a/CF_.Y ([Ljava/lang/Object;)La/gi;
      // 183: fload 8
      // 185: f2d
      // 186: invokestatic a/FD.Y (D)La/FD;
      // 189: invokevirtual a/gi.a (La/KT;)La/gT;
      // 18c: checkcast a/gi
      // 18f: aload 0
      // 190: getfield a/CF_.A La/p3;
      // 193: invokevirtual a/gi.k (La/p3;)V
      // 196: return
      // try (82 -> 131): 131 a/Pl
      // try (178 -> 183): 184 a/Pl
      // try (180 -> 189): 189 a/Pl
   }

   private cu D(Object[] var1) {
      float var5 = (Float)var1[1];
      long var2 = (Long)var1[2];
      var2 = a ^ var2;
      return new cu(
         new Lr(this.A.p(a<"z">(32070, 6187194581870534008L ^ var2)), Gz.G, VM.R().F(List.of(), List.of(FD.Y(var5).v()))), List.of((TD)var1[0]), false
      );
   }

   static cu C(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 9
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/CEP
      // 012: astore 3
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Float
      // 019: invokevirtual java/lang/Float.floatValue ()F
      // 01c: fstore 5
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast java/lang/Float
      // 024: invokevirtual java/lang/Float.floatValue ()F
      // 027: fstore 2
      // 028: dup
      // 029: bipush 6
      // 02b: aaload
      // 02c: checkcast java/lang/Double
      // 02f: invokevirtual java/lang/Double.doubleValue ()D
      // 032: dstore 11
      // 034: dup
      // 035: bipush 9
      // 037: aaload
      // 038: checkcast java/lang/Long
      // 03b: invokevirtual java/lang/Long.longValue ()J
      // 03e: lstore 6
      // 040: dup
      // 041: bipush 0
      // 042: aaload
      // 043: checkcast a/p3
      // 046: astore 14
      // 048: dup
      // 049: bipush 7
      // 04b: aaload
      // 04c: checkcast java/lang/Float
      // 04f: invokevirtual java/lang/Float.floatValue ()F
      // 052: fstore 4
      // 054: pop
      // 055: getstatic a/CF_.a J
      // 058: lload 6
      // 05a: lxor
      // 05b: lstore 6
      // 05d: aload 0
      // 05e: bipush 8
      // 060: aaload
      // 061: checkcast java/lang/Float
      // 064: invokevirtual java/lang/Float.floatValue ()F
      // 067: ldc_w 1.0E-6
      // 06a: invokestatic java/lang/Math.max (FF)F
      // 06d: f2d
      // 06e: dstore 16
      // 070: aload 0
      // 071: bipush 10
      // 073: aaload
      // 074: checkcast java/lang/Float
      // 077: invokevirtual java/lang/Float.floatValue ()F
      // 07a: fconst_0
      // 07b: invokestatic java/lang/Math.max (FF)F
      // 07e: f2d
      // 07f: dstore 18
      // 081: new a/CEP
      // 084: dup
      // 085: aload 3
      // 086: invokevirtual a/CEP.mg ()Ljava/util/List;
      // 089: aload 3
      // 08a: invokevirtual a/CEP.Zp ()D
      // 08d: fload 4
      // 08f: f2d
      // 090: dload 16
      // 092: invokespecial a/CEP.<init> (Ljava/util/List;DDD)V
      // 095: astore 20
      // 097: ldc2_w -2298939607400076585
      // 09a: lload 6
      // 09c: invokedynamic Æ (JJ)[La/AY; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: aload 14
      // 0a3: sipush 25436
      // 0a6: ldc2_w 5731213041357142543
      // 0a9: lload 6
      // 0ab: lxor
      // 0ac: invokedynamic z (IJ)Ljava/lang/String; bsm=a/CF_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: invokeinterface a/p3.p (Ljava/lang/String;)Ljava/lang/String; 2
      // 0b6: astore 21
      // 0b8: astore 15
      // 0ba: new a/e_
      // 0bd: dup
      // 0be: new a/Lr
      // 0c1: dup
      // 0c2: aload 21
      // 0c4: dconst_0
      // 0c5: dload 18
      // 0c7: dneg
      // 0c8: invokestatic a/Gz.Z (DD)La/Gz;
      // 0cb: bipush 4
      // 0cc: anewarray 302
      // 0cf: dup
      // 0d0: bipush 0
      // 0d1: getstatic a/od.T La/od;
      // 0d4: aastore
      // 0d5: dup
      // 0d6: bipush 1
      // 0d7: getstatic a/od.T La/od;
      // 0da: aastore
      // 0db: dup
      // 0dc: bipush 2
      // 0dd: getstatic a/od.L La/od;
      // 0e0: aastore
      // 0e1: dup
      // 0e2: bipush 3
      // 0e3: getstatic a/od.L La/od;
      // 0e6: aastore
      // 0e7: bipush 4
      // 0e8: newarray 6
      // 0ea: dup
      // 0eb: bipush 0
      // 0ec: fconst_0
      // 0ed: fastore
      // 0ee: dup
      // 0ef: bipush 1
      // 0f0: dload 9
      // 0f2: d2f
      // 0f3: fastore
      // 0f4: dup
      // 0f5: bipush 2
      // 0f6: dload 11
      // 0f8: d2f
      // 0f9: fastore
      // 0fa: dup
      // 0fb: bipush 3
      // 0fc: fconst_1
      // 0fd: fastore
      // 0fe: invokestatic a/Ea.I ([La/od;[F)La/pD;
      // 101: invokestatic a/VM.q (La/pD;)La/VM;
      // 104: invokestatic java/util/List.of ()Ljava/util/List;
      // 107: invokestatic java/util/List.of ()Ljava/util/List;
      // 10a: invokevirtual a/VM.F (Ljava/util/List;Ljava/util/List;)La/oI;
      // 10d: invokespecial a/Lr.<init> (Ljava/lang/String;La/Gz;La/oI;)V
      // 110: new a/fI
      // 113: dup
      // 114: fload 4
      // 116: f2d
      // 117: dload 16
      // 119: dload 18
      // 11b: dadd
      // 11c: getstatic a/G4.H La/G4;
      // 11f: dconst_0
      // 120: ldc2_w 1.5
      // 123: invokespecial a/fI.<init> (DDLa/G4;DD)V
      // 126: invokespecial a/e_.<init> (La/Lr;La/FO;)V
      // 129: astore 22
      // 12b: new a/re
      // 12e: dup
      // 12f: new a/Lr
      // 132: dup
      // 133: aload 14
      // 135: sipush 10350
      // 138: ldc2_w 6238095430515028280
      // 13b: lload 6
      // 13d: lxor
      // 13e: invokedynamic z (IJ)Ljava/lang/String; bsm=a/CF_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: invokeinterface a/p3.p (Ljava/lang/String;)Ljava/lang/String; 2
      // 148: getstatic a/Gz.G La/Gz;
      // 14b: aload 0
      // 14c: bipush 4
      // 14d: aaload
      // 14e: checkcast a/pD
      // 151: invokestatic a/VM.q (La/pD;)La/VM;
      // 154: invokestatic java/util/List.of ()Ljava/util/List;
      // 157: invokestatic java/util/List.of ()Ljava/util/List;
      // 15a: invokevirtual a/VM.F (Ljava/util/List;Ljava/util/List;)La/oI;
      // 15d: invokespecial a/Lr.<init> (Ljava/lang/String;La/Gz;La/oI;)V
      // 160: aload 20
      // 162: invokespecial a/re.<init> (La/Lr;La/CEP;)V
      // 165: astore 23
      // 167: new a/cu
      // 16a: dup
      // 16b: new a/Lr
      // 16e: dup
      // 16f: aload 14
      // 171: sipush 31847
      // 174: ldc2_w 3277277567428732211
      // 177: lload 6
      // 179: lxor
      // 17a: invokedynamic z (IJ)Ljava/lang/String; bsm=a/CF_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: invokeinterface a/p3.p (Ljava/lang/String;)Ljava/lang/String; 2
      // 184: fload 5
      // 186: f2d
      // 187: fload 2
      // 188: f2d
      // 189: invokestatic a/Gz.Z (DD)La/Gz;
      // 18c: invokestatic a/VM.R ()La/VM;
      // 18f: new a/AW
      // 192: dup
      // 193: aload 21
      // 195: getstatic a/Gu.T La/Gu;
      // 198: bipush 0
      // 199: invokespecial a/AW.<init> (Ljava/lang/String;La/Gu;Z)V
      // 19c: invokevirtual a/VM.e (La/d1;)La/VM;
      // 19f: invokestatic java/util/List.of ()Ljava/util/List;
      // 1a2: invokestatic java/util/List.of ()Ljava/util/List;
      // 1a5: invokevirtual a/VM.F (Ljava/util/List;Ljava/util/List;)La/oI;
      // 1a8: invokespecial a/Lr.<init> (Ljava/lang/String;La/Gz;La/oI;)V
      // 1ab: aload 22
      // 1ad: aload 23
      // 1af: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 1b2: bipush 0
      // 1b3: invokespecial a/cu.<init> (La/Lr;Ljava/util/List;Z)V
      // 1b6: aload 15
      // 1b8: ifnonnull 1f0
      // 1bb: ldc2_w -2299076024152322698
      // 1be: lload 6
      // 1c0: invokedynamic Æ (JJ)Z bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ifeq 1e5
      // 1c8: goto 1d6
      // 1cb: ldc2_w -2298819893630914591
      // 1ce: lload 6
      // 1d0: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: athrow
      // 1d6: bipush 0
      // 1d7: goto 1e6
      // 1da: ldc2_w -2298819893630914591
      // 1dd: lload 6
      // 1df: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: bipush 1
      // 1e6: ldc2_w -2298964063322068880
      // 1e9: lload 6
      // 1eb: invokedynamic Æ (ZJJ)V bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: areturn
      // try (183 -> 222): 223 a/Pl
      // try (218 -> 229): 229 a/Pl
   }

   private int[] C(Object[] param1) {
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
      // 004: checkcast [I
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 3
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 2
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 6
      // 028: pop
      // 029: iload 2
      // 02a: i2l
      // 02b: bipush 56
      // 02d: lshl
      // 02e: iload 3
      // 02f: i2l
      // 030: bipush 32
      // 032: lshl
      // 033: bipush 8
      // 035: lushr
      // 036: lor
      // 037: iload 6
      // 039: i2l
      // 03a: bipush 40
      // 03c: lshl
      // 03d: bipush 40
      // 03f: lushr
      // 040: lor
      // 041: getstatic a/CF_.a J
      // 044: lxor
      // 045: lstore 7
      // 047: aconst_null
      // 048: astore 10
      // 04a: ldc2_w -4816902994977687575
      // 04d: lload 7
      // 04f: invokedynamic Æ (JJ)[La/AY; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: bipush 0
      // 055: istore 11
      // 057: bipush 0
      // 058: istore 12
      // 05a: astore 9
      // 05c: bipush 0
      // 05d: istore 13
      // 05f: iload 13
      // 061: aload 4
      // 063: arraylength
      // 064: if_icmpge 1ad
      // 067: aload 4
      // 069: iload 13
      // 06b: aload 9
      // 06d: ifnull 1dd
      // 070: iaload
      // 071: istore 14
      // 073: iload 12
      // 075: iload 2
      // 076: iflt 091
      // 079: aload 9
      // 07b: ifnull 091
      // 07e: ifne 0d0
      // 081: goto 08f
      // 084: ldc2_w -4816993595288030497
      // 087: lload 7
      // 089: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: iload 14
      // 091: sipush 27360
      // 094: ldc2_w 4449139121711608319
      // 097: lload 7
      // 099: lxor
      // 09a: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: if_icmpeq 0d0
      // 0a2: aload 1
      // 0a3: bipush 2
      // 0a4: aaload
      // 0a5: checkcast a/wi
      // 0a8: invokevirtual a/wi.B ()La/FZ;
      // 0ab: iload 14
      // 0ad: invokevirtual a/FZ.H (I)La/OW;
      // 0b0: ifnull 0d0
      // 0b3: goto 0c1
      // 0b6: ldc2_w -4816993595288030497
      // 0b9: lload 7
      // 0bb: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: bipush 1
      // 0c2: goto 0d1
      // 0c5: ldc2_w -4816993595288030497
      // 0c8: lload 7
      // 0ca: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: bipush 0
      // 0d1: istore 15
      // 0d3: iload 12
      // 0d5: iload 6
      // 0d7: ifle 0f2
      // 0da: aload 9
      // 0dc: ifnull 0f2
      // 0df: ifne 128
      // 0e2: goto 0f0
      // 0e5: ldc2_w -4816993595288030497
      // 0e8: lload 7
      // 0ea: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: iload 14
      // 0f2: aload 9
      // 0f4: ifnull 125
      // 0f7: sipush 27360
      // 0fa: ldc2_w 4449139121711608319
      // 0fd: lload 7
      // 0ff: lxor
      // 100: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: if_icmpne 128
      // 108: goto 116
      // 10b: ldc2_w -4816993595288030497
      // 10e: lload 7
      // 110: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: bipush 1
      // 117: goto 125
      // 11a: ldc2_w -4816993595288030497
      // 11d: lload 7
      // 11f: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: goto 129
      // 128: bipush 0
      // 129: istore 12
      // 12b: iload 2
      // 12c: iflt 16d
      // 12f: iload 15
      // 131: ifeq 16d
      // 134: aload 10
      // 136: aload 9
      // 138: ifnull 15c
      // 13b: goto 149
      // 13e: ldc2_w -4816993595288030497
      // 141: lload 7
      // 143: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: ifnull 161
      // 14c: goto 15a
      // 14f: ldc2_w -4816993595288030497
      // 152: lload 7
      // 154: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: aload 10
      // 15c: iload 11
      // 15e: iload 14
      // 160: iastore
      // 161: iinc 11 1
      // 164: iload 3
      // 165: iflt 1a8
      // 168: aload 9
      // 16a: ifnonnull 1a5
      // 16d: aload 10
      // 16f: aload 9
      // 171: ifnull 19c
      // 174: goto 182
      // 177: ldc2_w -4816993595288030497
      // 17a: lload 7
      // 17c: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: ifnonnull 1a5
      // 185: goto 193
      // 188: ldc2_w -4816993595288030497
      // 18b: lload 7
      // 18d: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: athrow
      // 193: aload 4
      // 195: arraylength
      // 196: newarray 10
      // 198: astore 10
      // 19a: aload 4
      // 19c: bipush 0
      // 19d: aload 10
      // 19f: bipush 0
      // 1a0: iload 11
      // 1a2: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 1a5: iinc 13 1
      // 1a8: aload 9
      // 1aa: ifnonnull 05f
      // 1ad: aload 10
      // 1af: iload 2
      // 1b0: iflt 069
      // 1b3: aload 9
      // 1b5: ifnull 1db
      // 1b8: ifnonnull 1d9
      // 1bb: goto 1c9
      // 1be: ldc2_w -4816993595288030497
      // 1c1: lload 7
      // 1c3: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: athrow
      // 1c9: aload 4
      // 1cb: goto 1e0
      // 1ce: ldc2_w -4816993595288030497
      // 1d1: lload 7
      // 1d3: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: aload 10
      // 1db: iload 11
      // 1dd: invokestatic java/util/Arrays.copyOf ([II)[I
      // 1e0: areturn
      // try (68 -> 74): 75 a/Pl
      // try (80 -> 94): 95 a/Pl
      // try (86 -> 101): 101 a/Pl
      // try (107 -> 113): 114 a/Pl
      // try (119 -> 127): 128 a/Pl
      // try (121 -> 133): 134 a/Pl
      // try (143 -> 148): 149 a/Pl
      // try (145 -> 154): 155 a/Pl
      // try (163 -> 171): 172 a/Pl
      // try (168 -> 177): 178 a/Pl
      // try (195 -> 201): 202 a/Pl
      // try (200 -> 208): 208 a/Pl
   }

   private static boolean z(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/String
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/CF_.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 4494867935938835631
      // 1c: lload 3
      // 1d: invokedynamic Æ (JJ)[La/AY; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: bipush 0
      // 23: istore 6
      // 25: astore 5
      // 27: iload 6
      // 29: aload 2
      // 2a: invokevirtual java/lang/String.length ()I
      // 2d: if_icmpge 96
      // 30: aload 2
      // 31: iload 6
      // 33: invokevirtual java/lang/String.charAt (I)C
      // 36: aload 5
      // 38: ifnull 97
      // 3b: istore 7
      // 3d: iload 7
      // 3f: aload 5
      // 41: ifnull 8d
      // 44: sipush 27360
      // 47: ldc2_w 4449154940494049977
      // 4a: lload 3
      // 4b: lxor
      // 4c: invokedynamic q (IJ)I bsm=a/CF_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: if_icmpeq 7f
      // 54: goto 61
      // 57: ldc2_w 4494750162144326041
      // 5a: lload 3
      // 5b: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 0
      // 62: bipush 0
      // 63: aaload
      // 64: checkcast a/wi
      // 67: invokevirtual a/wi.B ()La/FZ;
      // 6a: iload 7
      // 6c: invokevirtual a/FZ.H (I)La/OW;
      // 6f: ifnonnull 8e
      // 72: goto 7f
      // 75: ldc2_w 4494750162144326041
      // 78: lload 3
      // 79: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: bipush 0
      // 80: goto 8d
      // 83: ldc2_w 4494750162144326041
      // 86: lload 3
      // 87: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: ireturn
      // 8e: iinc 6 1
      // 91: aload 5
      // 93: ifnonnull 27
      // 96: bipush 1
      // 97: ireturn
      // try (33 -> 42): 43 a/Pl
      // try (36 -> 55): 56 a/Pl
      // try (47 -> 61): 62 a/Pl
   }

   private CEP s(Object[] var1) {
      float var3 = (Float)var1[1];
      return new CEP((List<Cj>)var1[0], var3, 0.0, 0.0);
   }

   private CEP A(Object[] var1) {
      wi var4 = (wi)var1[0];
      CharSequence var5 = (CharSequence)var1[1];
      long var2 = (Long)var1[2];
      var2 = a ^ var2;
      long var6 = var2 ^ 56776375200944L;
      return this.s(new Object[]{List.of(this.N(new Object[]{var6, var4, var5})), var4.E()});
   }

   private CEP y(Object[] var1) {
      long var4 = (Long)var1[2];
      int[] var2 = (int[])var1[1];
      wi var3 = (wi)var1[0];
      var4 = a ^ var4;
      long var6 = var4 ^ 126971755054612L;
      return new CEP(List.of(this.N(new Object[]{var6, var3, O(new Object[]{var2})})), var3.E(), var3.w(var2), Math.max(var3.Q(), var3.D()));
   }

   private Cj N(Object[] var1) {
      wi var2 = (wi)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var6 = var3 ^ 16165690467323L;
      return new Cj((CharSequence)var1[2], this.b(new Object[]{var2, var6}), List.of());
   }

   private static CharSequence O(Object[] var0) {
      return N9.N((int[])var0[0]);
   }

   static MU r(Object[] var0) {
      sz var2 = (sz)var0[0];
      float var1 = (Float)var0[3];
      od var7 = var2.j();
      od var8 = var7.m(0.0);
      return new MU(
         var2.properties(), dK.o, List.of(new b5(0.0, var7), new b5((Double)var0[1], var7), new b5((Double)var0[2], var8), new b5(1.0, var8)), Gz.J(var1, 1.0)
      );
   }

   private void E(Object[] var1) {
      float var5 = (Float)var1[2];
      VM var2 = (VM)var1[3];
      float var4 = (Float)var1[1];
      CEP var3 = (CEP)var1[0];
      Object[] var10006 = new Object[]{null, null, var5, var2};
      var10006[1] = var4;
      var10006[0] = var3;
      this.Y(var10006).k(this.A);
   }

   private gi Y(Object[] var1) {
      return this.w.C((CEP)var1[0]).s((Float)var1[1], (Float)var1[2]).C((VM)var1[3]);
   }

   private CFp b(Object[] param1) {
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
      // 04: checkcast a/wi
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/CF_.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w -4253385094155366857
      // 1c: lload 3
      // 1d: invokedynamic Æ (JJ)[La/AY; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 2
      // 25: invokevirtual a/wi.B ()La/FZ;
      // 28: aload 5
      // 2a: ifnull 6a
      // 2d: getstatic a/Gp.m La/FZ;
      // 30: if_acmpne 4e
      // 33: goto 40
      // 36: ldc2_w -4253503419047933183
      // 39: lload 3
      // 3a: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: getstatic a/CF_.S La/CFp;
      // 43: areturn
      // 44: ldc2_w -4253503419047933183
      // 47: lload 3
      // 48: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 2
      // 4f: lload 3
      // 50: lconst_0
      // 51: lcmp
      // 52: iflt 7f
      // 55: aload 5
      // 57: ifnull 7f
      // 5a: invokevirtual a/wi.B ()La/FZ;
      // 5d: goto 6a
      // 60: ldc2_w -4253503419047933183
      // 63: lload 3
      // 64: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: getstatic a/Gp.R La/FZ;
      // 6d: if_acmpne 7e
      // 70: getstatic a/CF_.j La/CFp;
      // 73: areturn
      // 74: ldc2_w -4253503419047933183
      // 77: lload 3
      // 78: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 2
      // 7f: invokevirtual a/wi.B ()La/FZ;
      // 82: lload 3
      // 83: lconst_0
      // 84: lcmp
      // 85: iflt b2
      // 88: aload 5
      // 8a: ifnull b2
      // 8d: getstatic a/Gp.k La/FZ;
      // 90: if_acmpne ae
      // 93: goto a0
      // 96: ldc2_w -4253503419047933183
      // 99: lload 3
      // 9a: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: getstatic a/CF_.l La/CFp;
      // a3: areturn
      // a4: ldc2_w -4253503419047933183
      // a7: lload 3
      // a8: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: aload 2
      // af: invokevirtual a/wi.B ()La/FZ;
      // b2: getstatic a/Gp.E La/FZ;
      // b5: if_acmpne c6
      // b8: getstatic a/CF_.m La/CFp;
      // bb: areturn
      // bc: ldc2_w -4253503419047933183
      // bf: lload 3
      // c0: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: athrow
      // c6: getstatic a/CF_.U La/CFp;
      // c9: areturn
      // try (21 -> 27): 28 a/Pl
      // try (25 -> 34): 34 a/Pl
      // try (38 -> 46): 47 a/Pl
      // try (51 -> 55): 55 a/Pl
      // try (60 -> 69): 70 a/Pl
      // try (67 -> 76): 76 a/Pl
      // try (82 -> 86): 86 a/Pl
   }

   static {
      long var20 = a ^ 122094137244557L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[7];
      int var16 = 0;
      String var15 = "\u0088\u008e;¿¸Þ\u001aAl'\u008dC¯\u001c\u0084Ì¡\u0099\u001bUË\u0016\u0002N\u0010Ûÿ\b¼ì}y|GÖ#7SÕÝC\u0010ª8{\u009f\"üv\u0097ØfCê\u0095+\u0013¼\u0018@\u008fSâ\u0099\u001eaX\u0012º\nâþé«÷\u0093Nª^Ê\u0000åT\u0018\u0005æ\u0018.\u0017ã¦Ã[¥}=7,þ°¿\u007fÝÅ\u009a,d|";
      int var17 = "\u0088\u008e;¿¸Þ\u001aAl'\u008dC¯\u001c\u0084Ì¡\u0099\u001bUË\u0016\u0002N\u0010Ûÿ\b¼ì}y|GÖ#7SÕÝC\u0010ª8{\u009f\"üv\u0097ØfCê\u0095+\u0013¼\u0018@\u008fSâ\u0099\u001eaX\u0012º\nâþé«÷\u0093Nª^Ê\u0000åT\u0018\u0005æ\u0018.\u0017ã¦Ã[¥}=7,þ°¿\u007fÝÅ\u009a,d|"
         .length();
      char var14 = 24;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[17];
                     int var3 = 0;
                     String var4 = "É¡ðª2\u009f`oVÅKp¹¦\u00060¶iË\u000b\u001cøðvZÂÛy\u001dÊ¥X\u000bäÖ¥§6v\u0097\u009dÇh@2¦\u0082>\u0011\u0018o«¯.Ë\u0005\u001f_¹\u008féå!Ò£0Ý¬ÆJkÎ:N\u009c\u0097\u009düáê÷Êû\u009dÄÃYÌ\bÆ\f³]Ï|\u0081à\u0016\u00104\u0003\u0085Æ/<\u0099\"Í2È\u001az¹\u008c%,ð\u0017\u0000`";
                     int var5 = "É¡ðª2\u009f`oVÅKp¹¦\u00060¶iË\u000b\u001cøðvZÂÛy\u001dÊ¥X\u000bäÖ¥§6v\u0097\u009dÇh@2¦\u0082>\u0011\u0018o«¯.Ë\u0005\u001f_¹\u008féå!Ò£0Ý¬ÆJkÎ:N\u009c\u0097\u009düáê÷Êû\u009dÄÃYÌ\bÆ\f³]Ï|\u0081à\u0016\u00104\u0003\u0085Æ/<\u0099\"Í2È\u001az¹\u008c%,ð\u0017\u0000`"
                        .length();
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
                                    I = new CFp(a<"z">(18406, 5877219289058975215L ^ var20), b<"q">(8374, 2654794192483870159L ^ var20));
                                    S = new CFp(a<"z">(19873, 4329055821529520047L ^ var20), b<"q">(24091, 3768420850474785637L ^ var20));
                                    j = new CFp(a<"z">(15841, 2922855312704563179L ^ var20), b<"q">(24091, 3768420850474785637L ^ var20));
                                    l = new CFp(a<"z">(15841, 2922855312704563179L ^ var20), b<"q">(30720, 7463636509750836592L ^ var20));
                                    m = new CFp(a<"z">(15841, 2922855312704563179L ^ var20), b<"q">(16116, 2740269470139906955L ^ var20));
                                    U = new CFp(a<"z">(15841, 2922855312704563179L ^ var20), b<"q">(8374, 2654794192483870159L ^ var20));
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "u>\t\u00936\u0006\u000eCL\u0091\tÊõ\u0089sÙ";
                                 var5 = "u>\t\u00936\u0006\u000eCL\u0091\tÊõ\u0089sÙ".length();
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

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "y¤\u0087Ðú\u0083isQÍþfZÆÐ\u0098(êÒÂù]\\ø\u0081\u0086\u001eYE\u0084\u0095ô\u001cÃ©)hç\t\u000b\u0003p\u001e\u0087?Úø\u008ac.<\u0085Ø\u008a\u0089®©";
                  var17 = "y¤\u0087Ðú\u0083isQÍþfZÆÐ\u0098(êÒÂù]\\ø\u0081\u0086\u001eYE\u0084\u0095ô\u001cÃ©)hç\t\u000b\u0003p\u001e\u0087?Úø\u008ac.<\u0085Ø\u008a\u0089®©"
                     .length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14666;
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
         throw new RuntimeException("a/CF_", var11);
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
         throw new RuntimeException("a/CF_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9777;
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
         throw new RuntimeException("a/CF_", var15);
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
         throw new RuntimeException("a/CF_" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 48;
         case 1 -> 47;
         case 2 -> 29;
         case 3 -> 61;
         case 4 -> 36;
         case 5 -> 43;
         case 6 -> 15;
         case 7 -> 50;
         case 8 -> 59;
         case 9 -> 56;
         case 10 -> 46;
         case 11 -> 60;
         case 12 -> 42;
         case 13 -> 5;
         case 14 -> 10;
         case 15 -> 37;
         case 16 -> 53;
         case 17 -> 14;
         case 18 -> 44;
         case 19 -> 40;
         case 20 -> 18;
         case 21 -> 39;
         case 22 -> 23;
         case 23 -> 32;
         case 24 -> 19;
         case 25 -> 17;
         case 26 -> 30;
         case 27 -> 24;
         case 28 -> 51;
         case 29 -> 2;
         case 30 -> 12;
         case 31 -> 0;
         case 32 -> 55;
         case 33 -> 63;
         case 34 -> 9;
         case 35 -> 22;
         case 36 -> 6;
         case 37 -> 52;
         case 38 -> 58;
         case 39 -> 13;
         case 40 -> 7;
         case 41 -> 49;
         case 42 -> 1;
         case 43 -> 20;
         case 44 -> 16;
         case 45 -> 34;
         case 46 -> 4;
         case 47 -> 11;
         case 48 -> 21;
         case 49 -> 27;
         case 50 -> 38;
         case 51 -> 35;
         case 52 -> 62;
         case 53 -> 3;
         case 54 -> 45;
         case 55 -> 54;
         case 56 -> 41;
         case 57 -> 8;
         case 58 -> 31;
         case 59 -> 26;
         case 60 -> 57;
         case 61 -> 25;
         case 62 -> 28;
         default -> 33;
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
      h[0] = "\u0010p\u0018s";
      h[1] = "(rp#cZH";
      h[2] = "j\u0016\u0007A;";
      h[3] = "Ycd3";
      h[4] = "M:\"U";
      h[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      h[6] = void.class;
      i[6] = "java/lang/Void";
      h[7] = "8\u000e%Q2_3\u00014\u001eSQ8\n0D";
      h[8] = "\u000bQ/Y\u0003\u007fK@p\b=\u00060\u00007QF7\u000eA4\rFO";
      h[9] = "JiZ^4d\nx\u0005\u000f\n,q8BVq,OyA\nqTM2V\b;m\u001d`TF\n";
      h[10] = "zP7`p\u000b5P.\u0019G56\u000e>im[~\u0011h\u0019";
      h[11] = "y\u001fk8}\r%\u0001w!\f\u0001@^m&`\np\u0006v:jhz\u0004k,nX\"\u001fw&\f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, CF_.class.getClassLoader());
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
            var12 = b(562507816394452L, 0L);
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
            var23 = b(562507816394452L, 0L);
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
            var23 = b(562507816394452L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 212 && var8 != 230 && var8 != 253 && var8 != 220) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 198) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("a/CF_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
