package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Mb {
   private static int[] h;
   private static int[] E;
   private static int[] O;
   private static int[] q;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static int m(o_ param0, int param1, int param2, int param3, rk param4, gg param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Mb.a J
      // 003: ldc2_w 100088667117844
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 28385619252961
      // 00f: lxor
      // 010: lstore 8
      // 012: pop2
      // 013: ldc2_w -786981036198947356
      // 016: lload 6
      // 018: invokedynamic M (JJ)[I bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 0
      // 01e: aconst_null
      // 01f: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 022: pop
      // 023: aload 4
      // 025: aconst_null
      // 026: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 029: pop
      // 02a: astore 10
      // 02c: aload 5
      // 02e: aconst_null
      // 02f: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 032: pop
      // 033: bipush 0
      // 034: istore 11
      // 036: bipush 0
      // 037: istore 12
      // 039: iload 12
      // 03b: getstatic a/Mb.h [I
      // 03e: arraylength
      // 03f: if_icmpge 227
      // 042: getstatic a/Mb.h [I
      // 045: iload 12
      // 047: iaload
      // 048: istore 13
      // 04a: getstatic a/Mb.E [I
      // 04d: iload 12
      // 04f: iaload
      // 050: istore 14
      // 052: aload 0
      // 053: aload 10
      // 055: ifnull 142
      // 058: iload 1
      // 059: iload 13
      // 05b: iadd
      // 05c: iload 3
      // 05d: aload 10
      // 05f: ifnull 30f
      // 062: goto 070
      // 065: ldc2_w -786312771598434555
      // 068: lload 6
      // 06a: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: iload 14
      // 072: iadd
      // 073: ldc2_w -786674235207359257
      // 076: lload 6
      // 078: invokedynamic å (Ljava/lang/Object;IIJJ)Z bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: ifne 0d9
      // 080: goto 08e
      // 083: ldc2_w -786312771598434555
      // 086: lload 6
      // 088: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: iinc 11 1
      // 091: aload 10
      // 093: ifnonnull 21f
      // 096: goto 0a4
      // 099: ldc2_w -786312771598434555
      // 09c: lload 6
      // 09e: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: ldc2_w -786457805609609408
      // 0a7: lload 6
      // 0a9: invokedynamic M (JJ)Z bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ifeq 0ce
      // 0b1: goto 0bf
      // 0b4: ldc2_w -786312771598434555
      // 0b7: lload 6
      // 0b9: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: bipush 0
      // 0c0: goto 0cf
      // 0c3: ldc2_w -786312771598434555
      // 0c6: lload 6
      // 0c8: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: bipush 1
      // 0cf: ldc2_w -787192990978211642
      // 0d2: lload 6
      // 0d4: invokedynamic M (ZJJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: aload 0
      // 0da: iload 1
      // 0db: iload 2
      // 0dc: iload 3
      // 0dd: iload 13
      // 0df: iload 14
      // 0e1: aload 4
      // 0e3: ldc2_w -786628523346897608
      // 0e6: lload 6
      // 0e8: invokedynamic M (Ljava/lang/Object;IIIIILjava/lang/Object;JJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 4
      // 0ef: aload 5
      // 0f1: lload 8
      // 0f3: bipush 3
      // 0f4: anewarray 4
      // 0f7: dup_x2
      // 0f8: dup_x2
      // 0f9: pop
      // 0fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fd: bipush 2
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x1
      // 101: swap
      // 102: bipush 1
      // 103: swap
      // 104: aastore
      // 105: dup_x1
      // 106: swap
      // 107: bipush 0
      // 108: swap
      // 109: aastore
      // 10a: invokestatic a/Mb.p ([Ljava/lang/Object;)V
      // 10d: aload 0
      // 10e: iload 1
      // 10f: iload 2
      // 110: iload 3
      // 111: iload 13
      // 113: iload 14
      // 115: aload 4
      // 117: ldc2_w -787262204156201368
      // 11a: lload 6
      // 11c: invokedynamic M (Ljava/lang/Object;IIIIILjava/lang/Object;JJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: aload 4
      // 123: aload 5
      // 125: lload 8
      // 127: bipush 3
      // 128: anewarray 4
      // 12b: dup_x2
      // 12c: dup_x2
      // 12d: pop
      // 12e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 131: bipush 2
      // 132: swap
      // 133: aastore
      // 134: dup_x1
      // 135: swap
      // 136: bipush 1
      // 137: swap
      // 138: aastore
      // 139: dup_x1
      // 13a: swap
      // 13b: bipush 0
      // 13c: swap
      // 13d: aastore
      // 13e: invokestatic a/Mb.p ([Ljava/lang/Object;)V
      // 141: aload 0
      // 142: iload 1
      // 143: iload 2
      // 144: iload 3
      // 145: iload 13
      // 147: iload 14
      // 149: aload 4
      // 14b: ldc2_w -787109968662727363
      // 14e: lload 6
      // 150: invokedynamic M (Ljava/lang/Object;IIIIILjava/lang/Object;JJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: aload 4
      // 157: aload 5
      // 159: lload 8
      // 15b: bipush 3
      // 15c: anewarray 4
      // 15f: dup_x2
      // 160: dup_x2
      // 161: pop
      // 162: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 165: bipush 2
      // 166: swap
      // 167: aastore
      // 168: dup_x1
      // 169: swap
      // 16a: bipush 1
      // 16b: swap
      // 16c: aastore
      // 16d: dup_x1
      // 16e: swap
      // 16f: bipush 0
      // 170: swap
      // 171: aastore
      // 172: invokestatic a/Mb.p ([Ljava/lang/Object;)V
      // 175: bipush 2
      // 176: istore 15
      // 178: iload 15
      // 17a: bipush 4
      // 17b: if_icmpgt 21f
      // 17e: aload 0
      // 17f: iload 1
      // 180: iload 13
      // 182: iload 15
      // 184: imul
      // 185: iadd
      // 186: iload 3
      // 187: aload 10
      // 189: ifnull 30f
      // 18c: aload 10
      // 18e: ifnull 1e4
      // 191: goto 19f
      // 194: ldc2_w -786312771598434555
      // 197: lload 6
      // 199: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: iload 14
      // 1a1: iload 15
      // 1a3: imul
      // 1a4: iadd
      // 1a5: ldc2_w -786674235207359257
      // 1a8: lload 6
      // 1aa: invokedynamic å (Ljava/lang/Object;IIJJ)Z bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ifne 1d3
      // 1b2: goto 1c0
      // 1b5: ldc2_w -786312771598434555
      // 1b8: lload 6
      // 1ba: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: athrow
      // 1c0: aload 10
      // 1c2: ifnonnull 21f
      // 1c5: goto 1d3
      // 1c8: ldc2_w -786312771598434555
      // 1cb: lload 6
      // 1cd: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: athrow
      // 1d3: aload 0
      // 1d4: iload 1
      // 1d5: iload 2
      // 1d6: goto 1e4
      // 1d9: ldc2_w -786312771598434555
      // 1dc: lload 6
      // 1de: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: athrow
      // 1e4: iload 3
      // 1e5: iload 13
      // 1e7: iload 14
      // 1e9: iload 15
      // 1eb: aload 4
      // 1ed: ldc2_w -786864736058972429
      // 1f0: lload 6
      // 1f2: invokedynamic M (Ljava/lang/Object;IIIIIILjava/lang/Object;JJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: aload 10
      // 1f9: aload 4
      // 1fb: aload 5
      // 1fd: lload 8
      // 1ff: bipush 3
      // 200: anewarray 4
      // 203: dup_x2
      // 204: dup_x2
      // 205: pop
      // 206: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 209: bipush 2
      // 20a: swap
      // 20b: aastore
      // 20c: dup_x1
      // 20d: swap
      // 20e: bipush 1
      // 20f: swap
      // 210: aastore
      // 211: dup_x1
      // 212: swap
      // 213: bipush 0
      // 214: swap
      // 215: aastore
      // 216: invokestatic a/Mb.p ([Ljava/lang/Object;)V
      // 219: iinc 15 1
      // 21c: ifnonnull 178
      // 21f: iinc 12 1
      // 222: aload 10
      // 224: ifnonnull 039
      // 227: bipush 0
      // 228: istore 12
      // 22a: iload 12
      // 22c: getstatic a/Mb.O [I
      // 22f: arraylength
      // 230: if_icmpge 2dc
      // 233: aload 0
      // 234: aload 10
      // 236: ifnull 299
      // 239: iload 1
      // 23a: getstatic a/Mb.O [I
      // 23d: iload 12
      // 23f: iaload
      // 240: iadd
      // 241: iload 3
      // 242: getstatic a/Mb.q [I
      // 245: iload 12
      // 247: iaload
      // 248: iadd
      // 249: aload 10
      // 24b: ifnull 30f
      // 24e: goto 25c
      // 251: ldc2_w -786312771598434555
      // 254: lload 6
      // 256: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: athrow
      // 25c: ldc2_w -786674235207359257
      // 25f: lload 6
      // 261: invokedynamic å (Ljava/lang/Object;IIJJ)Z bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: ifne 28a
      // 269: goto 277
      // 26c: ldc2_w -786312771598434555
      // 26f: lload 6
      // 271: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: athrow
      // 277: aload 10
      // 279: ifnonnull 2d4
      // 27c: goto 28a
      // 27f: ldc2_w -786312771598434555
      // 282: lload 6
      // 284: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: athrow
      // 28a: aload 0
      // 28b: goto 299
      // 28e: ldc2_w -786312771598434555
      // 291: lload 6
      // 293: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: athrow
      // 299: iload 1
      // 29a: iload 2
      // 29b: iload 3
      // 29c: getstatic a/Mb.O [I
      // 29f: iload 12
      // 2a1: iaload
      // 2a2: getstatic a/Mb.q [I
      // 2a5: iload 12
      // 2a7: iaload
      // 2a8: aload 4
      // 2aa: ldc2_w -786544263806491988
      // 2ad: lload 6
      // 2af: invokedynamic M (Ljava/lang/Object;IIIIILjava/lang/Object;JJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: aload 4
      // 2b6: aload 5
      // 2b8: lload 8
      // 2ba: bipush 3
      // 2bb: anewarray 4
      // 2be: dup_x2
      // 2bf: dup_x2
      // 2c0: pop
      // 2c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c4: bipush 2
      // 2c5: swap
      // 2c6: aastore
      // 2c7: dup_x1
      // 2c8: swap
      // 2c9: bipush 1
      // 2ca: swap
      // 2cb: aastore
      // 2cc: dup_x1
      // 2cd: swap
      // 2ce: bipush 0
      // 2cf: swap
      // 2d0: aastore
      // 2d1: invokestatic a/Mb.p ([Ljava/lang/Object;)V
      // 2d4: iinc 12 1
      // 2d7: aload 10
      // 2d9: ifnonnull 22a
      // 2dc: aload 0
      // 2dd: iload 1
      // 2de: iload 2
      // 2df: iload 3
      // 2e0: aload 4
      // 2e2: ldc2_w -786743169312720063
      // 2e5: lload 6
      // 2e7: invokedynamic M (Ljava/lang/Object;IIILjava/lang/Object;JJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: aload 4
      // 2ee: aload 5
      // 2f0: lload 8
      // 2f2: bipush 3
      // 2f3: anewarray 4
      // 2f6: dup_x2
      // 2f7: dup_x2
      // 2f8: pop
      // 2f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2fc: bipush 2
      // 2fd: swap
      // 2fe: aastore
      // 2ff: dup_x1
      // 300: swap
      // 301: bipush 1
      // 302: swap
      // 303: aastore
      // 304: dup_x1
      // 305: swap
      // 306: bipush 0
      // 307: swap
      // 308: aastore
      // 309: invokestatic a/Mb.p ([Ljava/lang/Object;)V
      // 30c: aload 0
      // 30d: iload 1
      // 30e: iload 2
      // 30f: iload 3
      // 310: aload 4
      // 312: ldc2_w -787027297092017796
      // 315: lload 6
      // 317: invokedynamic M (Ljava/lang/Object;IIILjava/lang/Object;JJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: aload 4
      // 31e: aload 5
      // 320: lload 8
      // 322: bipush 3
      // 323: anewarray 4
      // 326: dup_x2
      // 327: dup_x2
      // 328: pop
      // 329: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32c: bipush 2
      // 32d: swap
      // 32e: aastore
      // 32f: dup_x1
      // 330: swap
      // 331: bipush 1
      // 332: swap
      // 333: aastore
      // 334: dup_x1
      // 335: swap
      // 336: bipush 0
      // 337: swap
      // 338: aastore
      // 339: invokestatic a/Mb.p ([Ljava/lang/Object;)V
      // 33c: bipush -1
      // 33d: istore 12
      // 33f: iload 12
      // 341: bipush 1
      // 342: if_icmpgt 43d
      // 345: aload 0
      // 346: iload 1
      // 347: iload 2
      // 348: iload 3
      // 349: bipush 0
      // 34a: iload 12
      // 34c: bipush 0
      // 34d: aload 4
      // 34f: ldc2_w -787405922981169284
      // 352: lload 6
      // 354: invokedynamic M (Ljava/lang/Object;IIIIIILjava/lang/Object;JJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: aload 10
      // 35b: aload 4
      // 35d: aload 5
      // 35f: lload 8
      // 361: bipush 3
      // 362: anewarray 4
      // 365: dup_x2
      // 366: dup_x2
      // 367: pop
      // 368: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 36b: bipush 2
      // 36c: swap
      // 36d: aastore
      // 36e: dup_x1
      // 36f: swap
      // 370: bipush 1
      // 371: swap
      // 372: aastore
      // 373: dup_x1
      // 374: swap
      // 375: bipush 0
      // 376: swap
      // 377: aastore
      // 378: invokestatic a/Mb.p ([Ljava/lang/Object;)V
      // 37b: ifnull 49f
      // 37e: bipush 0
      // 37f: istore 13
      // 381: iload 13
      // 383: getstatic a/Mb.h [I
      // 386: arraylength
      // 387: if_icmpge 435
      // 38a: aload 0
      // 38b: aload 10
      // 38d: ifnull 46f
      // 390: iload 1
      // 391: getstatic a/Mb.h [I
      // 394: iload 13
      // 396: iaload
      // 397: iadd
      // 398: aload 10
      // 39a: ifnull 3f1
      // 39d: goto 3ab
      // 3a0: ldc2_w -786312771598434555
      // 3a3: lload 6
      // 3a5: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: athrow
      // 3ab: iload 3
      // 3ac: getstatic a/Mb.E [I
      // 3af: iload 13
      // 3b1: iaload
      // 3b2: iadd
      // 3b3: ldc2_w -786674235207359257
      // 3b6: lload 6
      // 3b8: invokedynamic å (Ljava/lang/Object;IIJJ)Z bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: ifne 3e1
      // 3c0: goto 3ce
      // 3c3: ldc2_w -786312771598434555
      // 3c6: lload 6
      // 3c8: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: athrow
      // 3ce: aload 10
      // 3d0: ifnonnull 42d
      // 3d3: goto 3e1
      // 3d6: ldc2_w -786312771598434555
      // 3d9: lload 6
      // 3db: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: athrow
      // 3e1: aload 0
      // 3e2: iload 1
      // 3e3: goto 3f1
      // 3e6: ldc2_w -786312771598434555
      // 3e9: lload 6
      // 3eb: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f0: athrow
      // 3f1: iload 2
      // 3f2: iload 3
      // 3f3: getstatic a/Mb.h [I
      // 3f6: iload 13
      // 3f8: iaload
      // 3f9: iload 12
      // 3fb: getstatic a/Mb.E [I
      // 3fe: iload 13
      // 400: iaload
      // 401: aload 4
      // 403: ldc2_w -787405922981169284
      // 406: lload 6
      // 408: invokedynamic M (Ljava/lang/Object;IIIIIILjava/lang/Object;JJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: aload 4
      // 40f: aload 5
      // 411: lload 8
      // 413: bipush 3
      // 414: anewarray 4
      // 417: dup_x2
      // 418: dup_x2
      // 419: pop
      // 41a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41d: bipush 2
      // 41e: swap
      // 41f: aastore
      // 420: dup_x1
      // 421: swap
      // 422: bipush 1
      // 423: swap
      // 424: aastore
      // 425: dup_x1
      // 426: swap
      // 427: bipush 0
      // 428: swap
      // 429: aastore
      // 42a: invokestatic a/Mb.p ([Ljava/lang/Object;)V
      // 42d: iinc 13 1
      // 430: aload 10
      // 432: ifnonnull 381
      // 435: iinc 12 2
      // 438: aload 10
      // 43a: ifnonnull 33f
      // 43d: aload 0
      // 43e: iload 1
      // 43f: iload 2
      // 440: iload 3
      // 441: bipush 1
      // 442: aload 4
      // 444: ldc2_w -786845396729353240
      // 447: lload 6
      // 449: invokedynamic M (Ljava/lang/Object;IIIILjava/lang/Object;JJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: aload 4
      // 450: aload 5
      // 452: lload 8
      // 454: bipush 3
      // 455: anewarray 4
      // 458: dup_x2
      // 459: dup_x2
      // 45a: pop
      // 45b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45e: bipush 2
      // 45f: swap
      // 460: aastore
      // 461: dup_x1
      // 462: swap
      // 463: bipush 1
      // 464: swap
      // 465: aastore
      // 466: dup_x1
      // 467: swap
      // 468: bipush 0
      // 469: swap
      // 46a: aastore
      // 46b: invokestatic a/Mb.p ([Ljava/lang/Object;)V
      // 46e: aload 0
      // 46f: iload 1
      // 470: iload 2
      // 471: iload 3
      // 472: bipush -1
      // 473: aload 4
      // 475: ldc2_w -786845396729353240
      // 478: lload 6
      // 47a: invokedynamic M (Ljava/lang/Object;IIIILjava/lang/Object;JJ)V bsm=a/Mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: aload 4
      // 481: aload 5
      // 483: lload 8
      // 485: bipush 3
      // 486: anewarray 4
      // 489: dup_x2
      // 48a: dup_x2
      // 48b: pop
      // 48c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48f: bipush 2
      // 490: swap
      // 491: aastore
      // 492: dup_x1
      // 493: swap
      // 494: bipush 1
      // 495: swap
      // 496: aastore
      // 497: dup_x1
      // 498: swap
      // 499: bipush 0
      // 49a: swap
      // 49b: aastore
      // 49c: invokestatic a/Mb.p ([Ljava/lang/Object;)V
      // 49f: iload 11
      // 4a1: ireturn
      // try (42 -> 51): 52 a/Pl
      // try (45 -> 62): 63 a/Pl
      // try (56 -> 70): 71 a/Pl
      // try (67 -> 79): 80 a/Pl
      // try (75 -> 86): 86 a/Pl
      // try (198 -> 209): 210 a/Pl
      // try (207 -> 222): 223 a/Pl
      // try (214 -> 229): 230 a/Pl
      // try (227 -> 237): 238 a/Pl
      // try (285 -> 300): 301 a/Pl
      // try (288 -> 309): 310 a/Pl
      // try (305 -> 316): 317 a/Pl
      // try (314 -> 322): 323 a/Pl
      // try (475 -> 485): 486 a/Pl
      // try (478 -> 499): 500 a/Pl
      // try (490 -> 506): 507 a/Pl
      // try (504 -> 513): 514 a/Pl
   }

   private static native void p(Object[] var0);

   static {
      Loader.initClass(Mb.class);
      _ca499df3d4e8982cad2fc34b051465d5();
   }

   private static native Pl a(Pl var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _ca499df3d4e8982cad2fc34b051465d5();
}
