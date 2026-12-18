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
import native.Loader;

public abstract class UU<P extends cm> extends UI<P> {
   private final AQ k;
   private final AQ E;
   private static int[] r;
   private static long c;
   private static long[] i;
   private static ConcurrentMap j;
   private static Map p;
   private static Object[] w;
   private static String[] z;

   protected UU(int param1, De param2, String param3, ym<P> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UU.c J
      // 003: ldc2_w 103079973111374
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 118024936635094
      // 00f: lxor
      // 010: dup2
      // 011: bipush 16
      // 013: lushr
      // 014: lstore 7
      // 016: dup2
      // 017: bipush 48
      // 019: lshl
      // 01a: bipush 48
      // 01c: lushr
      // 01d: l2i
      // 01e: istore 9
      // 020: pop2
      // 021: pop2
      // 022: ldc2_w 8455756417301362728
      // 025: lload 5
      // 027: invokedynamic å (JJ)[Ljava/lang/String; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: aload 0
      // 02d: iload 1
      // 02e: aload 2
      // 02f: aload 3
      // 030: aload 4
      // 032: invokespecial a/UI.<init> (ILa/De;Ljava/lang/String;La/ym;)V
      // 035: aload 0
      // 036: new a/AQ
      // 039: dup
      // 03a: aload 0
      // 03b: sipush 7069
      // 03e: ldc2_w 2440039650733179473
      // 041: lload 5
      // 043: lxor
      // 044: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: newarray 10
      // 04b: dup
      // 04c: bipush 0
      // 04d: sipush 13815
      // 050: ldc2_w 1527293974012685349
      // 053: lload 5
      // 055: lxor
      // 056: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: iastore
      // 05c: dup
      // 05d: bipush 1
      // 05e: sipush 4323
      // 061: ldc2_w 5886671789271009591
      // 064: lload 5
      // 066: lxor
      // 067: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: iastore
      // 06d: dup
      // 06e: bipush 2
      // 06f: sipush 21251
      // 072: ldc2_w 7439661312412256988
      // 075: lload 5
      // 077: lxor
      // 078: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: iastore
      // 07e: dup
      // 07f: bipush 3
      // 080: sipush 23819
      // 083: ldc2_w 3829710496987448515
      // 086: lload 5
      // 088: lxor
      // 089: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: iastore
      // 08f: dup
      // 090: bipush 4
      // 091: sipush 3204
      // 094: ldc2_w 1617277055849190745
      // 097: lload 5
      // 099: lxor
      // 09a: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: iastore
      // 0a0: dup
      // 0a1: bipush 5
      // 0a2: sipush 26949
      // 0a5: ldc2_w 3454136697189970075
      // 0a8: lload 5
      // 0aa: lxor
      // 0ab: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: iastore
      // 0b1: dup
      // 0b2: sipush 28571
      // 0b5: ldc2_w 8192608875318261325
      // 0b8: lload 5
      // 0ba: lxor
      // 0bb: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: sipush 29326
      // 0c3: ldc2_w 5232384480533228382
      // 0c6: lload 5
      // 0c8: lxor
      // 0c9: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: iastore
      // 0cf: dup
      // 0d0: sipush 5088
      // 0d3: ldc2_w 2524144753878387243
      // 0d6: lload 5
      // 0d8: lxor
      // 0d9: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: sipush 24118
      // 0e1: ldc2_w 6838203331708225505
      // 0e4: lload 5
      // 0e6: lxor
      // 0e7: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: iastore
      // 0ed: dup
      // 0ee: sipush 11986
      // 0f1: ldc2_w 100074700001015580
      // 0f4: lload 5
      // 0f6: lxor
      // 0f7: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: sipush 27648
      // 0ff: ldc2_w 6372110292173567427
      // 102: lload 5
      // 104: lxor
      // 105: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: iastore
      // 10b: dup
      // 10c: sipush 32032
      // 10f: ldc2_w 3435361742527440115
      // 112: lload 5
      // 114: lxor
      // 115: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: sipush 3204
      // 11d: ldc2_w 1617277055849190745
      // 120: lload 5
      // 122: lxor
      // 123: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: iastore
      // 129: dup
      // 12a: sipush 3778
      // 12d: ldc2_w 1509708350187034383
      // 130: lload 5
      // 132: lxor
      // 133: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: sipush 13815
      // 13b: ldc2_w 1527293974012685349
      // 13e: lload 5
      // 140: lxor
      // 141: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: iastore
      // 147: dup
      // 148: sipush 17408
      // 14b: ldc2_w 8641387946654997952
      // 14e: lload 5
      // 150: lxor
      // 151: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: sipush 23819
      // 159: ldc2_w 3829710496987448515
      // 15c: lload 5
      // 15e: lxor
      // 15f: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: iastore
      // 165: dup
      // 166: sipush 31765
      // 169: ldc2_w 8311156709099185604
      // 16c: lload 5
      // 16e: lxor
      // 16f: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: sipush 4118
      // 177: ldc2_w 4806448978029922777
      // 17a: lload 5
      // 17c: lxor
      // 17d: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: iastore
      // 183: dup
      // 184: sipush 25268
      // 187: ldc2_w 1129946092930284398
      // 18a: lload 5
      // 18c: lxor
      // 18d: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: sipush 23327
      // 195: ldc2_w 1378329753969754826
      // 198: lload 5
      // 19a: lxor
      // 19b: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: iastore
      // 1a1: dup
      // 1a2: sipush 14395
      // 1a5: ldc2_w 5024615785499156960
      // 1a8: lload 5
      // 1aa: lxor
      // 1ab: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: sipush 8133
      // 1b3: ldc2_w 4131901293968311812
      // 1b6: lload 5
      // 1b8: lxor
      // 1b9: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: iastore
      // 1bf: ldc2_w 8455479314489808804
      // 1c2: lload 5
      // 1c4: invokedynamic å (Ljava/lang/Object;JJ)La/N9; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 1cc: bipush 1
      // 1cd: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1d0: ldc2_w 8455281986356582882
      // 1d3: lload 5
      // 1d5: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: checkcast a/AQ
      // 1dd: putfield a/UU.k La/AQ;
      // 1e0: aload 0
      // 1e1: new a/AQ
      // 1e4: dup
      // 1e5: aload 0
      // 1e6: sipush 31040
      // 1e9: ldc2_w 8036905262482104476
      // 1ec: lload 5
      // 1ee: lxor
      // 1ef: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: newarray 10
      // 1f6: dup
      // 1f7: bipush 0
      // 1f8: sipush 13815
      // 1fb: ldc2_w 1527293974012685349
      // 1fe: lload 5
      // 200: lxor
      // 201: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: iastore
      // 207: dup
      // 208: bipush 1
      // 209: sipush 4323
      // 20c: ldc2_w 5886671789271009591
      // 20f: lload 5
      // 211: lxor
      // 212: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: iastore
      // 218: dup
      // 219: bipush 2
      // 21a: sipush 21251
      // 21d: ldc2_w 7439661312412256988
      // 220: lload 5
      // 222: lxor
      // 223: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: iastore
      // 229: dup
      // 22a: bipush 3
      // 22b: sipush 23819
      // 22e: ldc2_w 3829710496987448515
      // 231: lload 5
      // 233: lxor
      // 234: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: iastore
      // 23a: dup
      // 23b: bipush 4
      // 23c: sipush 3204
      // 23f: ldc2_w 1617277055849190745
      // 242: lload 5
      // 244: lxor
      // 245: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: iastore
      // 24b: dup
      // 24c: bipush 5
      // 24d: sipush 26949
      // 250: ldc2_w 3454136697189970075
      // 253: lload 5
      // 255: lxor
      // 256: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: iastore
      // 25c: dup
      // 25d: sipush 28571
      // 260: ldc2_w 8192608875318261325
      // 263: lload 5
      // 265: lxor
      // 266: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: sipush 29326
      // 26e: ldc2_w 5232384480533228382
      // 271: lload 5
      // 273: lxor
      // 274: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: iastore
      // 27a: dup
      // 27b: sipush 5088
      // 27e: ldc2_w 2524144753878387243
      // 281: lload 5
      // 283: lxor
      // 284: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: sipush 24118
      // 28c: ldc2_w 6838203331708225505
      // 28f: lload 5
      // 291: lxor
      // 292: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: iastore
      // 298: dup
      // 299: sipush 11986
      // 29c: ldc2_w 100074700001015580
      // 29f: lload 5
      // 2a1: lxor
      // 2a2: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: sipush 27648
      // 2aa: ldc2_w 6372110292173567427
      // 2ad: lload 5
      // 2af: lxor
      // 2b0: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: iastore
      // 2b6: dup
      // 2b7: sipush 32032
      // 2ba: ldc2_w 3435361742527440115
      // 2bd: lload 5
      // 2bf: lxor
      // 2c0: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: sipush 3204
      // 2c8: ldc2_w 1617277055849190745
      // 2cb: lload 5
      // 2cd: lxor
      // 2ce: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: iastore
      // 2d4: dup
      // 2d5: sipush 3778
      // 2d8: ldc2_w 1509708350187034383
      // 2db: lload 5
      // 2dd: lxor
      // 2de: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: sipush 20580
      // 2e6: ldc2_w 269174077064939942
      // 2e9: lload 5
      // 2eb: lxor
      // 2ec: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: iastore
      // 2f2: dup
      // 2f3: sipush 17408
      // 2f6: ldc2_w 8641387946654997952
      // 2f9: lload 5
      // 2fb: lxor
      // 2fc: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: sipush 27050
      // 304: ldc2_w 8902426720253194355
      // 307: lload 5
      // 309: lxor
      // 30a: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: iastore
      // 310: dup
      // 311: sipush 31765
      // 314: ldc2_w 8311156709099185604
      // 317: lload 5
      // 319: lxor
      // 31a: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: sipush 613
      // 322: ldc2_w 6820176968654642109
      // 325: lload 5
      // 327: lxor
      // 328: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: iastore
      // 32e: dup
      // 32f: sipush 25268
      // 332: ldc2_w 1129946092930284398
      // 335: lload 5
      // 337: lxor
      // 338: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: sipush 29326
      // 340: ldc2_w 5232384480533228382
      // 343: lload 5
      // 345: lxor
      // 346: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: iastore
      // 34c: dup
      // 34d: sipush 14395
      // 350: ldc2_w 5024615785499156960
      // 353: lload 5
      // 355: lxor
      // 356: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: sipush 24118
      // 35e: ldc2_w 6838203331708225505
      // 361: lload 5
      // 363: lxor
      // 364: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: iastore
      // 36a: dup
      // 36b: sipush 7069
      // 36e: ldc2_w 2440039650733179473
      // 371: lload 5
      // 373: lxor
      // 374: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: sipush 29326
      // 37c: ldc2_w 5232384480533228382
      // 37f: lload 5
      // 381: lxor
      // 382: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 387: iastore
      // 388: dup
      // 389: sipush 23112
      // 38c: ldc2_w 4736959654604571521
      // 38f: lload 5
      // 391: lxor
      // 392: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: sipush 27050
      // 39a: ldc2_w 8902426720253194355
      // 39d: lload 5
      // 39f: lxor
      // 3a0: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: iastore
      // 3a6: dup
      // 3a7: sipush 5587
      // 3aa: ldc2_w 2113852616237992985
      // 3ad: lload 5
      // 3af: lxor
      // 3b0: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b5: sipush 21251
      // 3b8: ldc2_w 7439661312412256988
      // 3bb: lload 5
      // 3bd: lxor
      // 3be: invokedynamic a (IJ)I bsm=a/UU.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: iastore
      // 3c4: ldc2_w 8455479314489808804
      // 3c7: lload 5
      // 3c9: invokedynamic å (Ljava/lang/Object;JJ)La/N9; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 3d1: bipush 1
      // 3d2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3d5: ldc2_w 8455281986356582882
      // 3d8: lload 5
      // 3da: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: checkcast a/AQ
      // 3e2: putfield a/UU.E La/AQ;
      // 3e5: aload 0
      // 3e6: ldc2_w 8455553195583012016
      // 3e9: lload 5
      // 3eb: invokedynamic à (Ljava/lang/Object;JJ)La/bN; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f0: aload 0
      // 3f1: lload 7
      // 3f3: iload 9
      // 3f5: i2s
      // 3f6: invokedynamic get (La/UU;JS)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/UU.lambda$new$0 (JS)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 3fb: ldc2_w 8455037935287072841
      // 3fe: lload 5
      // 400: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 405: pop
      // 406: astore 10
      // 408: aload 10
      // 40a: ifnonnull 442
      // 40d: ldc2_w 8455319648280350040
      // 410: lload 5
      // 412: invokedynamic å (JJ)Z bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: ifeq 437
      // 41a: goto 428
      // 41d: ldc2_w 8454549551285031308
      // 420: lload 5
      // 422: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: athrow
      // 428: bipush 0
      // 429: goto 438
      // 42c: ldc2_w 8454549551285031308
      // 42f: lload 5
      // 431: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: athrow
      // 437: bipush 1
      // 438: ldc2_w 8454819559272921578
      // 43b: lload 5
      // 43d: invokedynamic å (ZJJ)V bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 442: return
      // try (434 -> 440): 441 a/Pl
      // try (436 -> 447): 447 a/Pl
   }

   public final void u() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UU.c J
      // 03: ldc2_w 40735694758325
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7880286261451563053
      // 0b: lload 1
      // 0c: invokedynamic å (JJ)[Ljava/lang/String; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getfield a/UU.k La/AQ;
      // 16: ldc2_w -7877510499582495473
      // 19: lload 1
      // 1a: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: checkcast java/lang/Boolean
      // 22: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 25: aload 3
      // 26: ifnull 55
      // 29: ifne 3a
      // 2c: goto 39
      // 2f: ldc2_w -7876830067241011593
      // 32: lload 1
      // 33: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: return
      // 3a: ldc2_w -7877332950968482791
      // 3d: lload 1
      // 3e: invokedynamic å (JJ)La/ia; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ldc2_w -7877215568965137596
      // 46: lload 1
      // 47: invokedynamic Þ (Ljava/lang/Object;JJ)La/nQ; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ldc2_w -7877647682514964028
      // 4f: lload 1
      // 50: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: i2d
      // 56: ldc2_w 50.0
      // 59: dmul
      // 5a: dstore 4
      // 5c: aload 0
      // 5d: aload 3
      // 5e: ifnull 9a
      // 61: ldc2_w -7880366857556386997
      // 64: lload 1
      // 65: invokedynamic à (Ljava/lang/Object;JJ)La/bN; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: ldc2_w -7877430337248518349
      // 6d: lload 1
      // 6e: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: checkcast java/lang/Double
      // 76: invokevirtual java/lang/Double.doubleValue ()D
      // 79: dload 4
      // 7b: dcmpl
      // 7c: ifeq af
      // 7f: goto 8c
      // 82: ldc2_w -7876830067241011593
      // 85: lload 1
      // 86: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 0
      // 8d: goto 9a
      // 90: ldc2_w -7876830067241011593
      // 93: lload 1
      // 94: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: ldc2_w -7880366857556386997
      // 9d: lload 1
      // 9e: invokedynamic à (Ljava/lang/Object;JJ)La/bN; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: dload 4
      // a5: ldc2_w -7877254053933540130
      // a8: lload 1
      // a9: invokedynamic Þ (Ljava/lang/Object;DJJ)La/bN; bsm=a/UU.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: pop
      // af: return
      // try (8 -> 18): 19 a/Pl
      // try (37 -> 51): 52 a/Pl
      // try (40 -> 57): 58 a/Pl
   }

   protected final boolean q() {
      long var1 = c ^ 85133115118862L;
      return (Boolean)f<"Þ">(this.E, -1867272496010378828L, var1);
   }

   protected final native boolean O();

   public static void U(int[] var0) {
      r = var0;
   }

   public static int[] V() {
      return r;
   }

   static {
      Loader.initClass(UU.class);
      _ce26c93115ab8c7353edd3cbcf7e3b99();
   }

   private static native Pl c(Pl var0);

   private static native int c(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native int i(long var0, long var2);

   private static native void f();

   private static native Class j(long var0, long var2);

   private static native Field e(Class var0, String var1, Class var2);

   private static native Field f(Class var0, String var1, Class var2);

   private static native Field k(long var0, long var2);

   private static native Method e(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method f(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method l(long var0, long var2);

   private static native MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite f(Lookup var0, String var1, MethodType var2);

   private static native void _ce26c93115ab8c7353edd3cbcf7e3b99();
}
