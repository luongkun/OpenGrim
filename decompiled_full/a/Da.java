package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class Da {
   private static i9 s;
   private static int p;
   private static int A;
   private static int u;
   private static int X;
   private static double G;
   private static int m;
   private final au D = new au();
   private final jB i = new jB();
   private final wg S = new wg();
   private final wH Y = new wH();
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   boolean b(Object[] param1) {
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
      // 004: checkcast a/wX
      // 007: astore 8
      // 009: dup
      // 00a: bipush 5
      // 00b: aaload
      // 00c: checkcast a/i9
      // 00f: astore 5
      // 011: dup
      // 012: bipush 2
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 6
      // 01c: dup
      // 01d: bipush 3
      // 01e: aaload
      // 01f: checkcast a/ST
      // 022: astore 4
      // 024: dup
      // 025: bipush 1
      // 026: aaload
      // 027: checkcast a/W5
      // 02a: astore 2
      // 02b: dup
      // 02c: bipush 0
      // 02d: aaload
      // 02e: checkcast a/bf
      // 031: astore 3
      // 032: pop
      // 033: getstatic a/Da.a J
      // 036: lload 6
      // 038: lxor
      // 039: lstore 6
      // 03b: lload 6
      // 03d: dup2
      // 03e: ldc2_w 38280096936395
      // 041: lxor
      // 042: lstore 9
      // 044: dup2
      // 045: ldc2_w 63754513052092
      // 048: lxor
      // 049: dup2
      // 04a: bipush 56
      // 04c: lushr
      // 04d: l2i
      // 04e: istore 11
      // 050: dup2
      // 051: bipush 8
      // 053: lshl
      // 054: bipush 32
      // 056: lushr
      // 057: l2i
      // 058: istore 12
      // 05a: dup2
      // 05b: bipush 40
      // 05d: lshl
      // 05e: bipush 40
      // 060: lushr
      // 061: l2i
      // 062: istore 13
      // 064: pop2
      // 065: dup2
      // 066: ldc2_w 119810201051010
      // 069: lxor
      // 06a: lstore 14
      // 06c: pop2
      // 06d: ldc2_w 6881060050971787861
      // 070: lload 6
      // 072: invokedynamic é (JJ)[Ljava/lang/String; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: new a/OY
      // 07a: dup
      // 07b: aload 8
      // 07d: aload 5
      // 07f: invokespecial a/OY.<init> (La/wX;La/i9;)V
      // 082: astore 20
      // 084: astore 19
      // 086: aload 4
      // 088: aload 19
      // 08a: ifnonnull 0e9
      // 08d: ldc2_w 6879884454014186254
      // 090: lload 6
      // 092: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ifeq 0e7
      // 09a: goto 0a8
      // 09d: ldc2_w 6880516891205954720
      // 0a0: lload 6
      // 0a2: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: aload 3
      // 0aa: aload 4
      // 0ac: ldc2_w 6879349657409637063
      // 0af: lload 6
      // 0b1: invokedynamic ¢ (Ljava/lang/Object;JJ)La/wX; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: lload 9
      // 0b8: aload 20
      // 0ba: bipush 4
      // 0bb: anewarray 4
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: bipush 3
      // 0c1: swap
      // 0c2: aastore
      // 0c3: dup_x2
      // 0c4: dup_x2
      // 0c5: pop
      // 0c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c9: bipush 2
      // 0ca: swap
      // 0cb: aastore
      // 0cc: dup_x1
      // 0cd: swap
      // 0ce: bipush 1
      // 0cf: swap
      // 0d0: aastore
      // 0d1: dup_x1
      // 0d2: swap
      // 0d3: bipush 0
      // 0d4: swap
      // 0d5: aastore
      // 0d6: invokevirtual a/Da.P ([Ljava/lang/Object;)La/wX;
      // 0d9: goto 0f3
      // 0dc: ldc2_w 6880516891205954720
      // 0df: lload 6
      // 0e1: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: aload 4
      // 0e9: ldc2_w 6879349657409637063
      // 0ec: lload 6
      // 0ee: invokedynamic ¢ (Ljava/lang/Object;JJ)La/wX; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: astore 21
      // 0f5: iload 11
      // 0f7: i2b
      // 0f8: iload 12
      // 0fa: aload 3
      // 0fb: aload 21
      // 0fd: aload 8
      // 0ff: aload 5
      // 101: iload 13
      // 103: bipush 7
      // 105: anewarray 4
      // 108: dup_x1
      // 109: swap
      // 10a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10d: bipush 6
      // 10f: swap
      // 110: aastore
      // 111: dup_x1
      // 112: swap
      // 113: bipush 5
      // 114: swap
      // 115: aastore
      // 116: dup_x1
      // 117: swap
      // 118: bipush 4
      // 119: swap
      // 11a: aastore
      // 11b: dup_x1
      // 11c: swap
      // 11d: bipush 3
      // 11e: swap
      // 11f: aastore
      // 120: dup_x1
      // 121: swap
      // 122: bipush 2
      // 123: swap
      // 124: aastore
      // 125: dup_x1
      // 126: swap
      // 127: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12a: bipush 1
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: bipush 0
      // 133: swap
      // 134: aastore
      // 135: invokestatic a/Da.v ([Ljava/lang/Object;)Z
      // 138: lload 6
      // 13a: lconst_1
      // 13b: lcmp
      // 13c: ifle 16e
      // 13f: aload 19
      // 141: ifnonnull 16e
      // 144: ifeq 162
      // 147: goto 155
      // 14a: ldc2_w 6880516891205954720
      // 14d: lload 6
      // 14f: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: bipush 0
      // 156: ireturn
      // 157: ldc2_w 6880516891205954720
      // 15a: lload 6
      // 15c: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: aload 5
      // 164: ldc2_w 6874167643650369867
      // 167: lload 6
      // 169: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: aload 19
      // 170: ifnonnull 1f7
      // 173: ifeq 191
      // 176: goto 184
      // 179: ldc2_w 6880516891205954720
      // 17c: lload 6
      // 17e: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: bipush 1
      // 185: ireturn
      // 186: ldc2_w 6880516891205954720
      // 189: lload 6
      // 18b: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: athrow
      // 191: aload 0
      // 192: aload 3
      // 193: aload 2
      // 194: bipush 4
      // 195: aload 21
      // 197: aload 19
      // 199: ifnonnull 227
      // 19c: aload 20
      // 19e: sipush 29662
      // 1a1: ldc2_w 8000475841471906685
      // 1a4: lload 6
      // 1a6: lxor
      // 1a7: invokedynamic r (IJ)I bsm=a/Da.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: istore 16
      // 1ae: astore 17
      // 1b0: astore 18
      // 1b2: lload 14
      // 1b4: aload 18
      // 1b6: aload 17
      // 1b8: iload 16
      // 1ba: bipush 7
      // 1bc: anewarray 4
      // 1bf: dup_x1
      // 1c0: swap
      // 1c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c4: bipush 6
      // 1c6: swap
      // 1c7: aastore
      // 1c8: dup_x1
      // 1c9: swap
      // 1ca: bipush 5
      // 1cb: swap
      // 1cc: aastore
      // 1cd: dup_x1
      // 1ce: swap
      // 1cf: bipush 4
      // 1d0: swap
      // 1d1: aastore
      // 1d2: dup_x2
      // 1d3: dup_x2
      // 1d4: pop
      // 1d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d8: bipush 3
      // 1d9: swap
      // 1da: aastore
      // 1db: dup_x1
      // 1dc: swap
      // 1dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e0: bipush 2
      // 1e1: swap
      // 1e2: aastore
      // 1e3: dup_x1
      // 1e4: swap
      // 1e5: bipush 1
      // 1e6: swap
      // 1e7: aastore
      // 1e8: dup_x1
      // 1e9: swap
      // 1ea: bipush 0
      // 1eb: swap
      // 1ec: aastore
      // 1ed: ldc2_w 6879856611223903388
      // 1f0: lload 6
      // 1f2: invokedynamic ¢ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ifeq 207
      // 1fa: bipush 1
      // 1fb: ireturn
      // 1fc: ldc2_w 6880516891205954720
      // 1ff: lload 6
      // 201: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: aload 0
      // 208: lconst_0
      // 209: lload 6
      // 20b: lcmp
      // 20c: ifge 29b
      // 20f: aload 19
      // 211: ifnonnull 29b
      // 214: aload 3
      // 215: aload 2
      // 216: bipush 4
      // 217: aload 21
      // 219: goto 227
      // 21c: ldc2_w 6880516891205954720
      // 21f: lload 6
      // 221: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: aconst_null
      // 228: sipush 29662
      // 22b: ldc2_w 8000475841471906685
      // 22e: lload 6
      // 230: lxor
      // 231: invokedynamic r (IJ)I bsm=a/Da.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: istore 16
      // 238: astore 17
      // 23a: astore 18
      // 23c: lload 14
      // 23e: aload 18
      // 240: aload 17
      // 242: iload 16
      // 244: bipush 7
      // 246: anewarray 4
      // 249: dup_x1
      // 24a: swap
      // 24b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24e: bipush 6
      // 250: swap
      // 251: aastore
      // 252: dup_x1
      // 253: swap
      // 254: bipush 5
      // 255: swap
      // 256: aastore
      // 257: dup_x1
      // 258: swap
      // 259: bipush 4
      // 25a: swap
      // 25b: aastore
      // 25c: dup_x2
      // 25d: dup_x2
      // 25e: pop
      // 25f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 262: bipush 3
      // 263: swap
      // 264: aastore
      // 265: dup_x1
      // 266: swap
      // 267: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26a: bipush 2
      // 26b: swap
      // 26c: aastore
      // 26d: dup_x1
      // 26e: swap
      // 26f: bipush 1
      // 270: swap
      // 271: aastore
      // 272: dup_x1
      // 273: swap
      // 274: bipush 0
      // 275: swap
      // 276: aastore
      // 277: ldc2_w 6879856611223903388
      // 27a: lload 6
      // 27c: invokedynamic ¢ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: lload 6
      // 283: ldc2_w -8628050280984131802
      // 286: lcmp
      // 287: iflt 28e
      // 28a: ifeq 29a
      // 28d: bipush 0
      // 28e: ireturn
      // 28f: ldc2_w 6880516891205954720
      // 292: lload 6
      // 294: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: athrow
      // 29a: aload 0
      // 29b: aload 3
      // 29c: aload 2
      // 29d: bipush 0
      // 29e: lload 14
      // 2a0: aload 21
      // 2a2: aload 20
      // 2a4: sipush 29662
      // 2a7: ldc2_w 8000475841471906685
      // 2aa: lload 6
      // 2ac: lxor
      // 2ad: invokedynamic r (IJ)I bsm=a/Da.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: bipush 7
      // 2b4: anewarray 4
      // 2b7: dup_x1
      // 2b8: swap
      // 2b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2bc: bipush 6
      // 2be: swap
      // 2bf: aastore
      // 2c0: dup_x1
      // 2c1: swap
      // 2c2: bipush 5
      // 2c3: swap
      // 2c4: aastore
      // 2c5: dup_x1
      // 2c6: swap
      // 2c7: bipush 4
      // 2c8: swap
      // 2c9: aastore
      // 2ca: dup_x2
      // 2cb: dup_x2
      // 2cc: pop
      // 2cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d0: bipush 3
      // 2d1: swap
      // 2d2: aastore
      // 2d3: dup_x1
      // 2d4: swap
      // 2d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d8: bipush 2
      // 2d9: swap
      // 2da: aastore
      // 2db: dup_x1
      // 2dc: swap
      // 2dd: bipush 1
      // 2de: swap
      // 2df: aastore
      // 2e0: dup_x1
      // 2e1: swap
      // 2e2: bipush 0
      // 2e3: swap
      // 2e4: aastore
      // 2e5: ldc2_w 6879856611223903388
      // 2e8: lload 6
      // 2ea: invokedynamic ¢ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: aload 19
      // 2f1: ifnonnull 37e
      // 2f4: ifne 37d
      // 2f7: goto 305
      // 2fa: ldc2_w 6880516891205954720
      // 2fd: lload 6
      // 2ff: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: athrow
      // 305: aload 0
      // 306: aload 3
      // 307: aload 2
      // 308: bipush 0
      // 309: lload 14
      // 30b: aload 21
      // 30d: aconst_null
      // 30e: sipush 29662
      // 311: ldc2_w 8000475841471906685
      // 314: lload 6
      // 316: lxor
      // 317: invokedynamic r (IJ)I bsm=a/Da.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: bipush 7
      // 31e: anewarray 4
      // 321: dup_x1
      // 322: swap
      // 323: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 326: bipush 6
      // 328: swap
      // 329: aastore
      // 32a: dup_x1
      // 32b: swap
      // 32c: bipush 5
      // 32d: swap
      // 32e: aastore
      // 32f: dup_x1
      // 330: swap
      // 331: bipush 4
      // 332: swap
      // 333: aastore
      // 334: dup_x2
      // 335: dup_x2
      // 336: pop
      // 337: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33a: bipush 3
      // 33b: swap
      // 33c: aastore
      // 33d: dup_x1
      // 33e: swap
      // 33f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 342: bipush 2
      // 343: swap
      // 344: aastore
      // 345: dup_x1
      // 346: swap
      // 347: bipush 1
      // 348: swap
      // 349: aastore
      // 34a: dup_x1
      // 34b: swap
      // 34c: bipush 0
      // 34d: swap
      // 34e: aastore
      // 34f: ldc2_w 6879856611223903388
      // 352: lload 6
      // 354: invokedynamic ¢ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: aload 19
      // 35b: ifnonnull 37e
      // 35e: goto 36c
      // 361: ldc2_w 6880516891205954720
      // 364: lload 6
      // 366: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: athrow
      // 36c: ifne 381
      // 36f: goto 37d
      // 372: ldc2_w 6880516891205954720
      // 375: lload 6
      // 377: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: athrow
      // 37d: bipush 1
      // 37e: goto 382
      // 381: bipush 0
      // 382: ireturn
      // try (80 -> 87): 88 a/Pl
      // try (83 -> 126): 126 a/Pl
      // try (135 -> 191): 192 a/Pl
      // try (190 -> 198): 198 a/Pl
      // try (206 -> 209): 210 a/Pl
      // try (208 -> 216): 216 a/Pl
      // try (284 -> 287): 287 a/Pl
      // try (291 -> 302): 303 a/Pl
      // try (316 -> 371): 371 a/Pl
      // try (376 -> 434): 435 a/Pl
      // try (433 -> 497): 498 a/Pl
      // try (439 -> 503): 504 a/Pl
   }

   native boolean D(Object[] var1);

   native boolean h(Object[] var1);

   private native wX P(Object[] var1);

   private boolean d(Object[] param1) {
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
      // 004: checkcast a/wX
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast a/bf
      // 00f: astore 3
      // 010: dup
      // 011: bipush 5
      // 012: aaload
      // 013: checkcast a/OY
      // 016: astore 5
      // 018: dup
      // 019: bipush 1
      // 01a: aaload
      // 01b: checkcast a/W5
      // 01e: astore 8
      // 020: dup
      // 021: bipush 6
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 2
      // 02b: dup
      // 02c: bipush 2
      // 02d: aaload
      // 02e: checkcast java/lang/Integer
      // 031: invokevirtual java/lang/Integer.intValue ()I
      // 034: istore 9
      // 036: dup
      // 037: bipush 3
      // 038: aaload
      // 039: checkcast java/lang/Long
      // 03c: invokevirtual java/lang/Long.longValue ()J
      // 03f: lstore 6
      // 041: pop
      // 042: getstatic a/Da.a J
      // 045: lload 6
      // 047: lxor
      // 048: lstore 6
      // 04a: lload 6
      // 04c: dup2
      // 04d: ldc2_w 81779744167189
      // 050: lxor
      // 051: lstore 10
      // 053: dup2
      // 054: ldc2_w 133340906604956
      // 057: lxor
      // 058: lstore 12
      // 05a: dup2
      // 05b: ldc2_w 45214898148872
      // 05e: lxor
      // 05f: lstore 14
      // 061: dup2
      // 062: ldc2_w 139587680578005
      // 065: lxor
      // 066: lstore 16
      // 068: dup2
      // 069: ldc2_w 20710919634624
      // 06c: lxor
      // 06d: lstore 18
      // 06f: dup2
      // 070: ldc2_w 9347876751779
      // 073: lxor
      // 074: lstore 20
      // 076: dup2
      // 077: ldc2_w 73768712054361
      // 07a: lxor
      // 07b: lstore 22
      // 07d: dup2
      // 07e: ldc2_w 33352831524693
      // 081: lxor
      // 082: lstore 24
      // 084: pop2
      // 085: aload 0
      // 086: getfield a/Da.D La/au;
      // 089: ldc2_w -6520896349675807211
      // 08c: lload 6
      // 08e: invokedynamic ¢ (Ljava/lang/Object;JJ)V bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc2_w -6520295420459353944
      // 096: lload 6
      // 098: invokedynamic é (JJ)[Ljava/lang/String; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: aload 0
      // 09e: getfield a/Da.i La/jB;
      // 0a1: ldc2_w -6520191177718342747
      // 0a4: lload 6
      // 0a6: invokedynamic ¢ (Ljava/lang/Object;JJ)V bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: astore 31
      // 0ad: aload 0
      // 0ae: aload 4
      // 0b0: ldc2_w -6521128733056946494
      // 0b3: lload 6
      // 0b5: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: aload 4
      // 0bc: ldc2_w -6514260918624250794
      // 0bf: lload 6
      // 0c1: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: aload 4
      // 0c8: ldc2_w -6519626351257154757
      // 0cb: lload 6
      // 0cd: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: lload 20
      // 0d4: bipush 4
      // 0d5: anewarray 4
      // 0d8: dup_x2
      // 0d9: dup_x2
      // 0da: pop
      // 0db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0de: bipush 3
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e6: bipush 2
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ee: bipush 1
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f6: bipush 0
      // 0f7: swap
      // 0f8: aastore
      // 0f9: invokevirtual a/Da.h ([Ljava/lang/Object;)V
      // 0fc: aload 0
      // 0fd: getfield a/Da.D La/au;
      // 100: ldc2_w -6519896785820901976
      // 103: lload 6
      // 105: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ifne 506
      // 10d: aload 0
      // 10e: aload 31
      // 110: ifnonnull 153
      // 113: getfield a/Da.i La/jB;
      // 116: ldc2_w -6520417528510181813
      // 119: lload 6
      // 11b: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: aload 31
      // 122: ifnonnull 50e
      // 125: goto 133
      // 128: ldc2_w -6520737423012391331
      // 12b: lload 6
      // 12d: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: iload 2
      // 134: if_icmple 152
      // 137: goto 145
      // 13a: ldc2_w -6520737423012391331
      // 13d: lload 6
      // 13f: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: bipush 1
      // 146: ireturn
      // 147: ldc2_w -6520737423012391331
      // 14a: lload 6
      // 14c: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: aload 0
      // 153: getfield a/Da.D La/au;
      // 156: ldc2_w -6519345699410203192
      // 159: lload 6
      // 15b: invokedynamic ¢ (Ljava/lang/Object;JJ)J bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: lstore 32
      // 162: lload 32
      // 164: ldc2_w -6520455157103673037
      // 167: lload 6
      // 169: invokedynamic é (JJJ)I bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: istore 34
      // 170: lload 32
      // 172: ldc2_w -6513425538088905645
      // 175: lload 6
      // 177: invokedynamic é (JJJ)I bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: istore 35
      // 17e: lload 32
      // 180: ldc2_w -6513824923766904567
      // 183: lload 6
      // 185: invokedynamic é (JJJ)I bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: istore 36
      // 18c: aload 8
      // 18e: aload 31
      // 190: ifnonnull 1a6
      // 193: ifnull 224
      // 196: goto 1a4
      // 199: ldc2_w -6520737423012391331
      // 19c: lload 6
      // 19e: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: aload 8
      // 1a6: iload 9
      // 1a8: iload 34
      // 1aa: iload 35
      // 1ac: iload 36
      // 1ae: istore 26
      // 1b0: istore 27
      // 1b2: istore 28
      // 1b4: istore 29
      // 1b6: astore 30
      // 1b8: lload 12
      // 1ba: aload 30
      // 1bc: iload 29
      // 1be: iload 28
      // 1c0: iload 27
      // 1c2: iload 26
      // 1c4: bipush 6
      // 1c6: anewarray 4
      // 1c9: dup_x1
      // 1ca: swap
      // 1cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ce: bipush 5
      // 1cf: swap
      // 1d0: aastore
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d6: bipush 4
      // 1d7: swap
      // 1d8: aastore
      // 1d9: dup_x1
      // 1da: swap
      // 1db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1de: bipush 3
      // 1df: swap
      // 1e0: aastore
      // 1e1: dup_x1
      // 1e2: swap
      // 1e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e6: bipush 2
      // 1e7: swap
      // 1e8: aastore
      // 1e9: dup_x1
      // 1ea: swap
      // 1eb: bipush 1
      // 1ec: swap
      // 1ed: aastore
      // 1ee: dup_x2
      // 1ef: dup_x2
      // 1f0: pop
      // 1f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f4: bipush 0
      // 1f5: swap
      // 1f6: aastore
      // 1f7: invokestatic a/Da.k ([Ljava/lang/Object;)Z
      // 1fa: lload 6
      // 1fc: lconst_0
      // 1fd: lcmp
      // 1fe: ifle 283
      // 201: aload 31
      // 203: ifnonnull 283
      // 206: ifeq 224
      // 209: goto 217
      // 20c: ldc2_w -6520737423012391331
      // 20f: lload 6
      // 211: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: bipush 1
      // 218: ireturn
      // 219: ldc2_w -6520737423012391331
      // 21c: lload 6
      // 21e: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: aload 0
      // 225: aload 3
      // 226: aload 5
      // 228: iload 34
      // 22a: iload 35
      // 22c: ldc2_w -2087919424829610149
      // 22f: lload 6
      // 231: lcmp
      // 232: ifge 2af
      // 235: bipush 2
      // 236: iadd
      // 237: aload 31
      // 239: ifnonnull 2af
      // 23c: iload 36
      // 23e: istore 26
      // 240: istore 27
      // 242: istore 28
      // 244: astore 29
      // 246: lload 14
      // 248: aload 29
      // 24a: iload 28
      // 24c: iload 27
      // 24e: iload 26
      // 250: bipush 6
      // 252: anewarray 4
      // 255: dup_x1
      // 256: swap
      // 257: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 25a: bipush 5
      // 25b: swap
      // 25c: aastore
      // 25d: dup_x1
      // 25e: swap
      // 25f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 262: bipush 4
      // 263: swap
      // 264: aastore
      // 265: dup_x1
      // 266: swap
      // 267: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26a: bipush 3
      // 26b: swap
      // 26c: aastore
      // 26d: dup_x1
      // 26e: swap
      // 26f: bipush 2
      // 270: swap
      // 271: aastore
      // 272: dup_x2
      // 273: dup_x2
      // 274: pop
      // 275: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 278: bipush 1
      // 279: swap
      // 27a: aastore
      // 27b: dup_x1
      // 27c: swap
      // 27d: bipush 0
      // 27e: swap
      // 27f: aastore
      // 280: invokevirtual a/Da.x ([Ljava/lang/Object;)Z
      // 283: ifeq 464
      // 286: aload 0
      // 287: aload 31
      // 289: ifnonnull 432
      // 28c: goto 29a
      // 28f: ldc2_w -6520737423012391331
      // 292: lload 6
      // 294: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: athrow
      // 29a: aload 3
      // 29b: aload 5
      // 29d: iload 34
      // 29f: iload 35
      // 2a1: goto 2af
      // 2a4: ldc2_w -6520737423012391331
      // 2a7: lload 6
      // 2a9: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: athrow
      // 2af: iload 36
      // 2b1: lload 10
      // 2b3: dup2_x2
      // 2b4: pop2
      // 2b5: bipush 6
      // 2b7: anewarray 4
      // 2ba: dup_x1
      // 2bb: swap
      // 2bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2bf: bipush 5
      // 2c0: swap
      // 2c1: aastore
      // 2c2: dup_x1
      // 2c3: swap
      // 2c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2c7: bipush 4
      // 2c8: swap
      // 2c9: aastore
      // 2ca: dup_x2
      // 2cb: dup_x2
      // 2cc: pop
      // 2cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d0: bipush 3
      // 2d1: swap
      // 2d2: aastore
      // 2d3: dup_x1
      // 2d4: swap
      // 2d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d8: bipush 2
      // 2d9: swap
      // 2da: aastore
      // 2db: dup_x1
      // 2dc: swap
      // 2dd: bipush 1
      // 2de: swap
      // 2df: aastore
      // 2e0: dup_x1
      // 2e1: swap
      // 2e2: bipush 0
      // 2e3: swap
      // 2e4: aastore
      // 2e5: invokevirtual a/Da.p ([Ljava/lang/Object;)Z
      // 2e8: ifne 423
      // 2eb: aload 0
      // 2ec: aload 3
      // 2ed: lload 6
      // 2ef: lconst_1
      // 2f0: lcmp
      // 2f1: iflt 379
      // 2f4: aload 31
      // 2f6: ifnonnull 379
      // 2f9: goto 307
      // 2fc: ldc2_w -6520737423012391331
      // 2ff: lload 6
      // 301: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: athrow
      // 307: iload 34
      // 309: iload 35
      // 30b: bipush 1
      // 30c: isub
      // 30d: iload 36
      // 30f: lload 16
      // 311: bipush 5
      // 312: anewarray 4
      // 315: dup_x2
      // 316: dup_x2
      // 317: pop
      // 318: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31b: bipush 4
      // 31c: swap
      // 31d: aastore
      // 31e: dup_x1
      // 31f: swap
      // 320: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 323: bipush 3
      // 324: swap
      // 325: aastore
      // 326: dup_x1
      // 327: swap
      // 328: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 32b: bipush 2
      // 32c: swap
      // 32d: aastore
      // 32e: dup_x1
      // 32f: swap
      // 330: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 333: bipush 1
      // 334: swap
      // 335: aastore
      // 336: dup_x1
      // 337: swap
      // 338: bipush 0
      // 339: swap
      // 33a: aastore
      // 33b: invokevirtual a/Da.A ([Ljava/lang/Object;)Z
      // 33e: ifeq 464
      // 341: goto 34f
      // 344: ldc2_w -6520737423012391331
      // 347: lload 6
      // 349: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: athrow
      // 34f: aload 0
      // 350: lconst_0
      // 351: lload 6
      // 353: lcmp
      // 354: ifgt 3c8
      // 357: aload 31
      // 359: ifnonnull 3c8
      // 35c: goto 36a
      // 35f: ldc2_w -6520737423012391331
      // 362: lload 6
      // 364: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: athrow
      // 36a: aload 3
      // 36b: goto 379
      // 36e: ldc2_w -6520737423012391331
      // 371: lload 6
      // 373: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 378: athrow
      // 379: lload 18
      // 37b: aload 5
      // 37d: iload 34
      // 37f: iload 35
      // 381: iload 36
      // 383: bipush 6
      // 385: anewarray 4
      // 388: dup_x1
      // 389: swap
      // 38a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 38d: bipush 5
      // 38e: swap
      // 38f: aastore
      // 390: dup_x1
      // 391: swap
      // 392: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 395: bipush 4
      // 396: swap
      // 397: aastore
      // 398: dup_x1
      // 399: swap
      // 39a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 39d: bipush 3
      // 39e: swap
      // 39f: aastore
      // 3a0: dup_x1
      // 3a1: swap
      // 3a2: bipush 2
      // 3a3: swap
      // 3a4: aastore
      // 3a5: dup_x2
      // 3a6: dup_x2
      // 3a7: pop
      // 3a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ab: bipush 1
      // 3ac: swap
      // 3ad: aastore
      // 3ae: dup_x1
      // 3af: swap
      // 3b0: bipush 0
      // 3b1: swap
      // 3b2: aastore
      // 3b3: invokevirtual a/Da.e ([Ljava/lang/Object;)Z
      // 3b6: ifeq 464
      // 3b9: aload 0
      // 3ba: goto 3c8
      // 3bd: ldc2_w -6520737423012391331
      // 3c0: lload 6
      // 3c2: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c7: athrow
      // 3c8: aload 31
      // 3ca: lconst_0
      // 3cb: lload 6
      // 3cd: lcmp
      // 3ce: ifge 461
      // 3d1: ifnonnull 432
      // 3d4: lload 24
      // 3d6: aload 3
      // 3d7: aload 5
      // 3d9: iload 34
      // 3db: iload 35
      // 3dd: iload 36
      // 3df: bipush 6
      // 3e1: anewarray 4
      // 3e4: dup_x1
      // 3e5: swap
      // 3e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e9: bipush 5
      // 3ea: swap
      // 3eb: aastore
      // 3ec: dup_x1
      // 3ed: swap
      // 3ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f1: bipush 4
      // 3f2: swap
      // 3f3: aastore
      // 3f4: dup_x1
      // 3f5: swap
      // 3f6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f9: bipush 3
      // 3fa: swap
      // 3fb: aastore
      // 3fc: dup_x1
      // 3fd: swap
      // 3fe: bipush 2
      // 3ff: swap
      // 400: aastore
      // 401: dup_x1
      // 402: swap
      // 403: bipush 1
      // 404: swap
      // 405: aastore
      // 406: dup_x2
      // 407: dup_x2
      // 408: pop
      // 409: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40c: bipush 0
      // 40d: swap
      // 40e: aastore
      // 40f: invokevirtual a/Da.X ([Ljava/lang/Object;)Z
      // 412: ifeq 464
      // 415: goto 423
      // 418: ldc2_w -6520737423012391331
      // 41b: lload 6
      // 41d: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: athrow
      // 423: aload 0
      // 424: goto 432
      // 427: ldc2_w -6520737423012391331
      // 42a: lload 6
      // 42c: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: athrow
      // 432: iload 34
      // 434: iload 35
      // 436: bipush 1
      // 437: iadd
      // 438: iload 36
      // 43a: lload 20
      // 43c: bipush 4
      // 43d: anewarray 4
      // 440: dup_x2
      // 441: dup_x2
      // 442: pop
      // 443: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 446: bipush 3
      // 447: swap
      // 448: aastore
      // 449: dup_x1
      // 44a: swap
      // 44b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 44e: bipush 2
      // 44f: swap
      // 450: aastore
      // 451: dup_x1
      // 452: swap
      // 453: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 456: bipush 1
      // 457: swap
      // 458: aastore
      // 459: dup_x1
      // 45a: swap
      // 45b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 45e: bipush 0
      // 45f: swap
      // 460: aastore
      // 461: invokevirtual a/Da.h ([Ljava/lang/Object;)V
      // 464: ldc2_w -6519827805625392540
      // 467: lload 6
      // 469: invokedynamic º (JJ)La/Ca; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: ldc2_w -6520845382614615510
      // 471: lload 6
      // 473: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: astore 37
      // 47a: aload 37
      // 47c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 481: ifeq 4fa
      // 484: aload 37
      // 486: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 48b: checkcast a/iq
      // 48e: astore 38
      // 490: aload 31
      // 492: aload 0
      // 493: aload 3
      // 494: lload 22
      // 496: aload 5
      // 498: iload 34
      // 49a: aload 38
      // 49c: ldc2_w -6519059462557423257
      // 49f: lload 6
      // 4a1: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: iadd
      // 4a7: iload 35
      // 4a9: iload 36
      // 4ab: aload 38
      // 4ad: ldc2_w -6514427047785331522
      // 4b0: lload 6
      // 4b2: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=a/Da.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b7: iadd
      // 4b8: bipush 6
      // 4ba: anewarray 4
      // 4bd: dup_x1
      // 4be: swap
      // 4bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4c2: bipush 5
      // 4c3: swap
      // 4c4: aastore
      // 4c5: dup_x1
      // 4c6: swap
      // 4c7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4ca: bipush 4
      // 4cb: swap
      // 4cc: aastore
      // 4cd: dup_x1
      // 4ce: swap
      // 4cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4d2: bipush 3
      // 4d3: swap
      // 4d4: aastore
      // 4d5: dup_x1
      // 4d6: swap
      // 4d7: bipush 2
      // 4d8: swap
      // 4d9: aastore
      // 4da: dup_x2
      // 4db: dup_x2
      // 4dc: pop
      // 4dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e0: bipush 1
      // 4e1: swap
      // 4e2: aastore
      // 4e3: dup_x1
      // 4e4: swap
      // 4e5: bipush 0
      // 4e6: swap
      // 4e7: aastore
      // 4e8: invokevirtual a/Da.J ([Ljava/lang/Object;)V
      // 4eb: ifnonnull 0fc
      // 4ee: lload 6
      // 4f0: lconst_1
      // 4f1: lcmp
      // 4f2: iflt 10d
      // 4f5: aload 31
      // 4f7: ifnull 47a
      // 4fa: lload 6
      // 4fc: lconst_0
      // 4fd: lcmp
      // 4fe: iflt 0fc
      // 501: aload 31
      // 503: ifnull 0fc
      // 506: lload 6
      // 508: lconst_0
      // 509: lcmp
      // 50a: iflt 10d
      // 50d: bipush 0
      // 50e: ireturn
      // try (140 -> 149): 150 a/Pl
      // try (143 -> 156): 157 a/Pl
      // try (154 -> 163): 163 a/Pl
      // try (188 -> 192): 193 a/Pl
      // try (207 -> 259): 260 a/Pl
      // try (258 -> 266): 266 a/Pl
      // try (331 -> 335): 336 a/Pl
      // try (332 -> 344): 345 a/Pl
      // try (349 -> 400): 401 a/Pl
      // try (392 -> 445): 446 a/Pl
      // try (405 -> 457): 458 a/Pl
      // try (450 -> 463): 464 a/Pl
      // try (468 -> 513): 514 a/Pl
      // try (518 -> 569): 570 a/Pl
      // try (524 -> 575): 576 a/Pl
   }

   private native void J(Object[] var1);

   static native boolean v(Object[] var0);

   private static native boolean t(Object[] var0);

   private native boolean A(Object[] var1);

   private native boolean p(Object[] var1);

   private native boolean e(Object[] var1);

   private native boolean X(Object[] var1);

   private native i9 J(Object[] var1);

   private native void h(Object[] var1);

   private static native boolean k(Object[] var0);

   private native boolean I(Object[] var1);

   private native boolean B(Object[] var1);

   private native boolean w(Object[] var1);

   private native boolean x(Object[] var1);

   static {
      Loader.initClass(Da.class);
      _a1b7bec2e432792a2f6c414a96447fc6();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Da.class.getClassLoader());
            e[var4] = var5;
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

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            var23 = b(1628967979805120L, 0L);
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
            var23 = b(1628967979805120L, 0L);
         }
      }
   }

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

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
         throw new RuntimeException("a/Da" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static native void _a1b7bec2e432792a2f6c414a96447fc6();
}
