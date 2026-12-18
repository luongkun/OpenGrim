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

public class UB extends UV {
   private static final float w = 20.0F;
   private final AQ B;
   private final rm E;
   private final rm s;
   private final rm N;
   private static final long b = odd.EH(MethodHandles.lookup().lookupClass());
   private static final String d;
   private static final long[] e;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final Object[] k = new Object[12];
   private static final String[] p = new String[12];

   public UB() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UB.b J
      // 003: ldc2_w 128766900858370
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: sipush 14831
      // 00c: ldc2_w 6279791446814705314
      // 00f: lload 1
      // 010: lxor
      // 011: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: getstatic a/De.Nn La/De;
      // 019: bipush 1
      // 01a: invokespecial a/UV.<init> (ILa/De;Z)V
      // 01d: aload 0
      // 01e: new a/AQ
      // 021: dup
      // 022: aload 0
      // 023: sipush 2848
      // 026: ldc2_w 7888756951732188258
      // 029: lload 1
      // 02a: lxor
      // 02b: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: newarray 10
      // 032: dup
      // 033: bipush 0
      // 034: sipush 31930
      // 037: ldc2_w 8140959452894987261
      // 03a: lload 1
      // 03b: lxor
      // 03c: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: iastore
      // 042: dup
      // 043: bipush 1
      // 044: sipush 14193
      // 047: ldc2_w 2948109800620607540
      // 04a: lload 1
      // 04b: lxor
      // 04c: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: iastore
      // 052: dup
      // 053: bipush 2
      // 054: sipush 7721
      // 057: ldc2_w 4155257334579847544
      // 05a: lload 1
      // 05b: lxor
      // 05c: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: iastore
      // 062: dup
      // 063: bipush 3
      // 064: sipush 31784
      // 067: ldc2_w 7724057829864375147
      // 06a: lload 1
      // 06b: lxor
      // 06c: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: iastore
      // 072: dup
      // 073: bipush 4
      // 074: sipush 14258
      // 077: ldc2_w 8568655279478982895
      // 07a: lload 1
      // 07b: lxor
      // 07c: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: iastore
      // 082: dup
      // 083: bipush 5
      // 084: sipush 32047
      // 087: ldc2_w 8360741931957420646
      // 08a: lload 1
      // 08b: lxor
      // 08c: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: iastore
      // 092: dup
      // 093: sipush 6971
      // 096: ldc2_w 8015639765491508320
      // 099: lload 1
      // 09a: lxor
      // 09b: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: sipush 31784
      // 0a3: ldc2_w 7724057829864375147
      // 0a6: lload 1
      // 0a7: lxor
      // 0a8: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: iastore
      // 0ae: dup
      // 0af: sipush 4455
      // 0b2: ldc2_w 7732461416556588587
      // 0b5: lload 1
      // 0b6: lxor
      // 0b7: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: sipush 26162
      // 0bf: ldc2_w 7628126676731009400
      // 0c2: lload 1
      // 0c3: lxor
      // 0c4: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: iastore
      // 0ca: dup
      // 0cb: sipush 17168
      // 0ce: ldc2_w 7228685323243863128
      // 0d1: lload 1
      // 0d2: lxor
      // 0d3: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: sipush 29950
      // 0db: ldc2_w 5859679887965260704
      // 0de: lload 1
      // 0df: lxor
      // 0e0: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: iastore
      // 0e6: dup
      // 0e7: sipush 17487
      // 0ea: ldc2_w 794218537490332416
      // 0ed: lload 1
      // 0ee: lxor
      // 0ef: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: sipush 1749
      // 0f7: ldc2_w 6058475070752455055
      // 0fa: lload 1
      // 0fb: lxor
      // 0fc: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: iastore
      // 102: dup
      // 103: sipush 13626
      // 106: ldc2_w 4810252049770793571
      // 109: lload 1
      // 10a: lxor
      // 10b: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: sipush 26153
      // 113: ldc2_w 914285969959065967
      // 116: lload 1
      // 117: lxor
      // 118: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: iastore
      // 11e: dup
      // 11f: sipush 26317
      // 122: ldc2_w 2165615095003453833
      // 125: lload 1
      // 126: lxor
      // 127: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: sipush 14258
      // 12f: ldc2_w 8568655279478982895
      // 132: lload 1
      // 133: lxor
      // 134: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: iastore
      // 13a: invokestatic a/N9.N ([I)La/N9;
      // 13d: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 140: bipush 1
      // 141: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 144: invokevirtual a/AQ.A (Ljava/lang/Object;)La/A7;
      // 147: checkcast a/AQ
      // 14a: putfield a/UB.B La/AQ;
      // 14d: aload 0
      // 14e: aload 0
      // 14f: sipush 26317
      // 152: ldc2_w 2165615095003453833
      // 155: lload 1
      // 156: lxor
      // 157: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: newarray 10
      // 15e: dup
      // 15f: bipush 0
      // 160: sipush 17577
      // 163: ldc2_w 4584602603758631911
      // 166: lload 1
      // 167: lxor
      // 168: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: iastore
      // 16e: dup
      // 16f: bipush 1
      // 170: sipush 19833
      // 173: ldc2_w 3039877292841808427
      // 176: lload 1
      // 177: lxor
      // 178: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: iastore
      // 17e: dup
      // 17f: bipush 2
      // 180: sipush 24290
      // 183: ldc2_w 4947166193015726498
      // 186: lload 1
      // 187: lxor
      // 188: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: iastore
      // 18e: dup
      // 18f: bipush 3
      // 190: sipush 14258
      // 193: ldc2_w 8568655279478982895
      // 196: lload 1
      // 197: lxor
      // 198: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: iastore
      // 19e: dup
      // 19f: bipush 4
      // 1a0: sipush 11705
      // 1a3: ldc2_w 3743420492444455653
      // 1a6: lload 1
      // 1a7: lxor
      // 1a8: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: iastore
      // 1ae: dup
      // 1af: bipush 5
      // 1b0: sipush 31784
      // 1b3: ldc2_w 7724057829864375147
      // 1b6: lload 1
      // 1b7: lxor
      // 1b8: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: iastore
      // 1be: dup
      // 1bf: sipush 6971
      // 1c2: ldc2_w 8015639765491508320
      // 1c5: lload 1
      // 1c6: lxor
      // 1c7: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: sipush 26162
      // 1cf: ldc2_w 7628126676731009400
      // 1d2: lload 1
      // 1d3: lxor
      // 1d4: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: iastore
      // 1da: dup
      // 1db: sipush 4455
      // 1de: ldc2_w 7732461416556588587
      // 1e1: lload 1
      // 1e2: lxor
      // 1e3: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: sipush 29950
      // 1eb: ldc2_w 5859679887965260704
      // 1ee: lload 1
      // 1ef: lxor
      // 1f0: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: iastore
      // 1f6: dup
      // 1f7: sipush 17168
      // 1fa: ldc2_w 7228685323243863128
      // 1fd: lload 1
      // 1fe: lxor
      // 1ff: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: sipush 1749
      // 207: ldc2_w 6058475070752455055
      // 20a: lload 1
      // 20b: lxor
      // 20c: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: iastore
      // 212: dup
      // 213: sipush 17487
      // 216: ldc2_w 794218537490332416
      // 219: lload 1
      // 21a: lxor
      // 21b: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: sipush 26153
      // 223: ldc2_w 914285969959065967
      // 226: lload 1
      // 227: lxor
      // 228: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: iastore
      // 22e: dup
      // 22f: sipush 13626
      // 232: ldc2_w 4810252049770793571
      // 235: lload 1
      // 236: lxor
      // 237: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: sipush 14258
      // 23f: ldc2_w 8568655279478982895
      // 242: lload 1
      // 243: lxor
      // 244: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: iastore
      // 24a: invokestatic a/N9.N ([I)La/N9;
      // 24d: invokevirtual a/UB.G (La/N9;)La/rm;
      // 250: putfield a/UB.E La/rm;
      // 253: aload 0
      // 254: aload 0
      // 255: bipush 3
      // 256: newarray 10
      // 258: dup
      // 259: bipush 0
      // 25a: sipush 16861
      // 25d: ldc2_w 2209070839840128642
      // 260: lload 1
      // 261: lxor
      // 262: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: iastore
      // 268: dup
      // 269: bipush 1
      // 26a: sipush 21469
      // 26d: ldc2_w 4164659289916157061
      // 270: lload 1
      // 271: lxor
      // 272: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: iastore
      // 278: dup
      // 279: bipush 2
      // 27a: sipush 24580
      // 27d: ldc2_w 6593010509688348495
      // 280: lload 1
      // 281: lxor
      // 282: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: iastore
      // 288: invokestatic a/N9.N ([I)La/N9;
      // 28b: getstatic a/UB.d Ljava/lang/String;
      // 28e: invokevirtual a/UB.r (La/N9;Ljava/lang/String;)La/rm;
      // 291: putfield a/UB.s La/rm;
      // 294: aload 0
      // 295: aload 0
      // 296: sipush 6971
      // 299: ldc2_w 8015639765491508320
      // 29c: lload 1
      // 29d: lxor
      // 29e: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: newarray 10
      // 2a5: dup
      // 2a6: bipush 0
      // 2a7: sipush 31930
      // 2aa: ldc2_w 8140959452894987261
      // 2ad: lload 1
      // 2ae: lxor
      // 2af: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: iastore
      // 2b5: dup
      // 2b6: bipush 1
      // 2b7: sipush 19833
      // 2ba: ldc2_w 3039877292841808427
      // 2bd: lload 1
      // 2be: lxor
      // 2bf: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: iastore
      // 2c5: dup
      // 2c6: bipush 2
      // 2c7: sipush 1749
      // 2ca: ldc2_w 6058475070752455055
      // 2cd: lload 1
      // 2ce: lxor
      // 2cf: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: iastore
      // 2d5: dup
      // 2d6: bipush 3
      // 2d7: sipush 12961
      // 2da: ldc2_w 9001069501417737696
      // 2dd: lload 1
      // 2de: lxor
      // 2df: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: iastore
      // 2e5: dup
      // 2e6: bipush 4
      // 2e7: sipush 14258
      // 2ea: ldc2_w 8568655279478982895
      // 2ed: lload 1
      // 2ee: lxor
      // 2ef: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: iastore
      // 2f5: dup
      // 2f6: bipush 5
      // 2f7: sipush 14193
      // 2fa: ldc2_w 2948109800620607540
      // 2fd: lload 1
      // 2fe: lxor
      // 2ff: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: iastore
      // 305: invokestatic a/N9.N ([I)La/N9;
      // 308: invokevirtual a/UB.G (La/N9;)La/rm;
      // 30b: putfield a/UB.N La/rm;
      // 30e: ldc2_w 78265713567275501
      // 311: lload 1
      // 312: invokedynamic À (JJ)[La/AY; bsm=a/UB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: aload 0
      // 318: bipush 1
      // 319: invokevirtual a/UB.N (Z)V
      // 31c: aload 0
      // 31d: getfield a/UB.s La/rm;
      // 320: invokevirtual a/rm.u ()La/rR;
      // 323: pop
      // 324: aload 0
      // 325: getfield a/UB.E La/rm;
      // 328: sipush 26317
      // 32b: ldc2_w 2165615095003453833
      // 32e: lload 1
      // 32f: lxor
      // 330: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 335: newarray 10
      // 337: dup
      // 338: bipush 0
      // 339: sipush 876
      // 33c: ldc2_w 3839348431257336892
      // 33f: lload 1
      // 340: lxor
      // 341: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 346: iastore
      // 347: dup
      // 348: bipush 1
      // 349: sipush 14193
      // 34c: ldc2_w 2948109800620607540
      // 34f: lload 1
      // 350: lxor
      // 351: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: iastore
      // 357: dup
      // 358: bipush 2
      // 359: sipush 24290
      // 35c: ldc2_w 4947166193015726498
      // 35f: lload 1
      // 360: lxor
      // 361: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: iastore
      // 367: dup
      // 368: bipush 3
      // 369: sipush 26153
      // 36c: ldc2_w 914285969959065967
      // 36f: lload 1
      // 370: lxor
      // 371: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 376: iastore
      // 377: dup
      // 378: bipush 4
      // 379: sipush 26162
      // 37c: ldc2_w 7628126676731009400
      // 37f: lload 1
      // 380: lxor
      // 381: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: iastore
      // 387: dup
      // 388: bipush 5
      // 389: sipush 17577
      // 38c: ldc2_w 4584602603758631911
      // 38f: lload 1
      // 390: lxor
      // 391: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: iastore
      // 397: dup
      // 398: sipush 6971
      // 39b: ldc2_w 8015639765491508320
      // 39e: lload 1
      // 39f: lxor
      // 3a0: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: sipush 19833
      // 3a8: ldc2_w 3039877292841808427
      // 3ab: lload 1
      // 3ac: lxor
      // 3ad: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: iastore
      // 3b3: dup
      // 3b4: sipush 4455
      // 3b7: ldc2_w 7732461416556588587
      // 3ba: lload 1
      // 3bb: lxor
      // 3bc: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: sipush 24290
      // 3c4: ldc2_w 4947166193015726498
      // 3c7: lload 1
      // 3c8: lxor
      // 3c9: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: iastore
      // 3cf: dup
      // 3d0: sipush 17168
      // 3d3: ldc2_w 7228685323243863128
      // 3d6: lload 1
      // 3d7: lxor
      // 3d8: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: sipush 14258
      // 3e0: ldc2_w 8568655279478982895
      // 3e3: lload 1
      // 3e4: lxor
      // 3e5: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: iastore
      // 3eb: dup
      // 3ec: sipush 17487
      // 3ef: ldc2_w 794218537490332416
      // 3f2: lload 1
      // 3f3: lxor
      // 3f4: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f9: sipush 11705
      // 3fc: ldc2_w 3743420492444455653
      // 3ff: lload 1
      // 400: lxor
      // 401: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: iastore
      // 407: dup
      // 408: sipush 13626
      // 40b: ldc2_w 4810252049770793571
      // 40e: lload 1
      // 40f: lxor
      // 410: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: sipush 31784
      // 418: ldc2_w 7724057829864375147
      // 41b: lload 1
      // 41c: lxor
      // 41d: invokedynamic q (IJ)I bsm=a/UB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: iastore
      // 423: invokevirtual a/rm.O ([I)V
      // 426: aload 0
      // 427: getfield a/UB.s La/rm;
      // 42a: invokestatic a/Bm.C ()La/z;
      // 42d: invokevirtual a/z.mW ()I
      // 430: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 433: invokevirtual a/rm.W (Ljava/lang/String;)V
      // 436: astore 3
      // 437: aload 3
      // 438: ifnonnull 46c
      // 43b: ldc2_w 78371182802972184
      // 43e: lload 1
      // 43f: invokedynamic À (JJ)Z bsm=a/UB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: ifeq 462
      // 447: goto 454
      // 44a: ldc2_w 78488975647950453
      // 44d: lload 1
      // 44e: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/UB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 453: athrow
      // 454: bipush 0
      // 455: goto 463
      // 458: ldc2_w 78488975647950453
      // 45b: lload 1
      // 45c: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/UB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: athrow
      // 462: bipush 1
      // 463: ldc2_w 78440809522534213
      // 466: lload 1
      // 467: invokedynamic À (ZJJ)V bsm=a/UB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: return
      // try (494 -> 500): 501 a/Pl
      // try (496 -> 507): 507 a/Pl
   }

   @Override
   protected void J(oN var1) {
      var1.J().Z(this.J(), 20.0F, 20.0F);
   }

   @Override
   protected void T(z1 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UB.b J
      // 03: ldc2_w 19883919737462
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7881978060170229145
      // 0b: lload 2
      // 0c: invokedynamic À (JJ)[La/AY; bsm=a/UB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: invokestatic a/_P.w ()La/gt;
      // 14: ldc a/xx
      // 16: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 19: checkcast a/xx
      // 1c: astore 5
      // 1e: astore 4
      // 20: aload 0
      // 21: getfield a/UB.N La/rm;
      // 24: aload 0
      // 25: getfield a/UB.B La/AQ;
      // 28: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 2b: checkcast java/lang/Boolean
      // 2e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 31: aload 4
      // 33: ifnull 6a
      // 36: ifeq 88
      // 39: goto 46
      // 3c: ldc2_w 7882071513440758273
      // 3f: lload 2
      // 40: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/UB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 5
      // 48: aload 4
      // 4a: ifnull 82
      // 4d: goto 5a
      // 50: ldc2_w 7882071513440758273
      // 53: lload 2
      // 54: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/UB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: invokevirtual a/xx.L ()Z
      // 5d: goto 6a
      // 60: ldc2_w 7882071513440758273
      // 63: lload 2
      // 64: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/UB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: ifeq 88
      // 6d: aload 5
      // 6f: invokevirtual a/xx.Q ()La/bF;
      // 72: invokevirtual a/bF.f ()Ljava/lang/Object;
      // 75: goto 82
      // 78: ldc2_w 7882071513440758273
      // 7b: lload 2
      // 7c: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/UB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: checkcast java/lang/String
      // 85: goto 91
      // 88: aload 1
      // 89: invokeinterface a/z1.K ()La/RR; 1
      // 8e: invokevirtual a/RR.u ()Ljava/lang/String;
      // 91: invokevirtual a/rm.W (Ljava/lang/String;)V
      // 94: return
      // try (13 -> 23): 24 a/Pl
      // try (22 -> 31): 32 a/Pl
      // try (28 -> 37): 38 a/Pl
      // try (42 -> 46): 47 a/Pl
   }

   static {
      f();
      long var11 = b ^ 57979820757904L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("¹V\b\u0010#@¯F".getBytes("ISO-8859-1"));
      String var22 = b(var15).intern();
      int var10001 = -1;
      d = var22;
      j = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[27];
      int var3 = 0;
      String var4 = "T$p\u009c*Ã«1×·\u0091Gaá¹ù#$°t½\u000f)Å@I\u0084v(`\u008f%²\u0007¤|aP\u0099j7Î\u009cû\u001aA\r»tìMT\u009e_\u009cµb<Ø\u0007{\fµ\rY\u0012\u000b-À\f¨\u0087\"×$.ßr\u009br\u0014'¯\u0089WwF\u009f[K0X0¬\u009bâ¼WÌ0}Ýá»¦}ÃÏ*C*;¤Ã&Ú\"-\u00ad%ßæñ\u009b^MVÉê6¢Áxî0Õ9äB-Õ«_$\u0094\u0011£ÕXµ \u0017álïçÿ:Q³Ä¡»S \u0019\u0095Ý\fW3\u009f\u009aÌ\u0014gTª\u0081]\u0016E`>\u000bb\u0006É©¬[i¥\u0086ã¾ÅjÞ´";
      int var5 = "T$p\u009c*Ã«1×·\u0091Gaá¹ù#$°t½\u000f)Å@I\u0084v(`\u008f%²\u0007¤|aP\u0099j7Î\u009cû\u001aA\r»tìMT\u009e_\u009cµb<Ø\u0007{\fµ\rY\u0012\u000b-À\f¨\u0087\"×$.ßr\u009br\u0014'¯\u0089WwF\u009f[K0X0¬\u009bâ¼WÌ0}Ýá»¦}ÃÏ*C*;¤Ã&Ú\"-\u00ad%ßæñ\u009b^MVÉê6¢Áxî0Õ9äB-Õ«_$\u0094\u0011£ÕXµ \u0017álïçÿ:Q³Ä¡»S \u0019\u0095Ý\fW3\u009f\u009aÌ\u0014gTª\u0081]\u0016E`>\u000bb\u0006É©¬[i¥\u0086ã¾ÅjÞ´"
         .length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     e = var6;
                     i = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "\u0094ùîÆIH\u001c\u000báÃ\u008bU.\u009e\u000fÕ";
                  var5 = "\u0094ùîÆIH\u001c\u000báÃ\u008bU.\u009e\u000fÕ".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32348;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UB", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int c(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("c", 0, var4, var5, var7));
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
         throw new RuntimeException("a/UB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 21;
         case 1 -> 49;
         case 2 -> 5;
         case 3 -> 2;
         case 4 -> 7;
         case 5 -> 15;
         case 6 -> 63;
         case 7 -> 45;
         case 8 -> 48;
         case 9 -> 19;
         case 10 -> 31;
         case 11 -> 20;
         case 12 -> 23;
         case 13 -> 37;
         case 14 -> 1;
         case 15 -> 3;
         case 16 -> 17;
         case 17 -> 0;
         case 18 -> 36;
         case 19 -> 52;
         case 20 -> 24;
         case 21 -> 29;
         case 22 -> 60;
         case 23 -> 16;
         case 24 -> 12;
         case 25 -> 40;
         case 26 -> 50;
         case 27 -> 14;
         case 28 -> 51;
         case 29 -> 59;
         case 30 -> 13;
         case 31 -> 9;
         case 32 -> 22;
         case 33 -> 30;
         case 34 -> 34;
         case 35 -> 47;
         case 36 -> 46;
         case 37 -> 11;
         case 38 -> 4;
         case 39 -> 38;
         case 40 -> 27;
         case 41 -> 41;
         case 42 -> 39;
         case 43 -> 58;
         case 44 -> 32;
         case 45 -> 35;
         case 46 -> 33;
         case 47 -> 42;
         case 48 -> 6;
         case 49 -> 26;
         case 50 -> 10;
         case 51 -> 61;
         case 52 -> 44;
         case 53 -> 25;
         case 54 -> 56;
         case 55 -> 28;
         case 56 -> 62;
         case 57 -> 55;
         case 58 -> 8;
         case 59 -> 57;
         case 60 -> 43;
         case 61 -> 54;
         case 62 -> 18;
         default -> 53;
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

      p[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      k[0] = "E\u001f(\u0010";
      k[1] = "r\u001ft/\u0004+\u0012";
      k[2] = "vG\u0003!";
      k[3] = "E\u0004]\u0004";
      k[4] = "X\u000b4\u001c";
      k[5] = boolean.class;
      p[5] = "java/lang/Boolean";
      k[6] = void.class;
      p[6] = "java/lang/Void";
      k[7] = "P\u001d2\b?n[\u0012#G^`P\u0019'\u001d";
      k[8] = ")enNO\u0005e7juAz ` O\u0018\nx:k\u0007\"";
      k[9] = "Qr\u0014/\u001c,\u0014t\u001fu#\u0018j#\u001b8]0\t\u007f\u001b*OQ";
      k[10] = "s\r\u0006.;D6\u000b\rt\u0004AH\\\t9zX+\u0000\t+h9t\u0001Y7fH,]Vq\u0004";
      k[11] = "n)\u0019F\u000e 7?\u0015D|&W~\f\u0017G=(~\u0017\u000f\u0006Om>\u001cF\u000e0m%\u0004\u0007|";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4], false, UB.class.getClassLoader());
            k[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(499871576544668L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(499871576544668L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(499871576544668L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 221 && var8 != 226 && var8 != 'J') {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 170) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 192) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/UB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
