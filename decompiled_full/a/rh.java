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

public class rh extends r3 {
   private static final long c = odd.FF(MethodHandles.lookup().lookupClass());
   private static final String d;
   private static final long[] g;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final Object[] k = new Object[12];
   private static final String[] l = new String[12];

   public rh(bu param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/rh.c J
      // 003: ldc2_w 64308763518898
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5197307246894744693
      // 00b: lload 2
      // 00c: invokedynamic G (JJ)[I bsm=a/rh.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: aload 1
      // 013: sipush 24728
      // 016: ldc2_w 1608325452962693448
      // 019: lload 2
      // 01a: lxor
      // 01b: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: newarray 10
      // 022: dup
      // 023: bipush 0
      // 024: sipush 15233
      // 027: ldc2_w 707158159014058617
      // 02a: lload 2
      // 02b: lxor
      // 02c: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: iastore
      // 032: dup
      // 033: bipush 1
      // 034: sipush 13302
      // 037: ldc2_w 6452837097506624004
      // 03a: lload 2
      // 03b: lxor
      // 03c: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: iastore
      // 042: dup
      // 043: bipush 2
      // 044: sipush 25274
      // 047: ldc2_w 5131985170117428059
      // 04a: lload 2
      // 04b: lxor
      // 04c: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: iastore
      // 052: dup
      // 053: bipush 3
      // 054: sipush 9501
      // 057: ldc2_w 8113395472657401033
      // 05a: lload 2
      // 05b: lxor
      // 05c: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: iastore
      // 062: dup
      // 063: bipush 4
      // 064: sipush 23305
      // 067: ldc2_w 8951320805006195428
      // 06a: lload 2
      // 06b: lxor
      // 06c: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: iastore
      // 072: dup
      // 073: bipush 5
      // 074: sipush 31617
      // 077: ldc2_w 1539395140694350445
      // 07a: lload 2
      // 07b: lxor
      // 07c: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: iastore
      // 082: dup
      // 083: sipush 3352
      // 086: ldc2_w 5160379217180191995
      // 089: lload 2
      // 08a: lxor
      // 08b: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: sipush 13110
      // 093: ldc2_w 472407598355370725
      // 096: lload 2
      // 097: lxor
      // 098: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: iastore
      // 09e: dup
      // 09f: sipush 29409
      // 0a2: ldc2_w 475240563825513222
      // 0a5: lload 2
      // 0a6: lxor
      // 0a7: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: sipush 9501
      // 0af: ldc2_w 8113395472657401033
      // 0b2: lload 2
      // 0b3: lxor
      // 0b4: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: iastore
      // 0ba: dup
      // 0bb: sipush 6521
      // 0be: ldc2_w 57727267550197897
      // 0c1: lload 2
      // 0c2: lxor
      // 0c3: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: sipush 23305
      // 0cb: ldc2_w 8951320805006195428
      // 0ce: lload 2
      // 0cf: lxor
      // 0d0: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: iastore
      // 0d6: dup
      // 0d7: sipush 32225
      // 0da: ldc2_w 4163482884854455318
      // 0dd: lload 2
      // 0de: lxor
      // 0df: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: sipush 1596
      // 0e7: ldc2_w 72489897478383553
      // 0ea: lload 2
      // 0eb: lxor
      // 0ec: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: iastore
      // 0f2: dup
      // 0f3: sipush 1518
      // 0f6: ldc2_w 6509772734919992340
      // 0f9: lload 2
      // 0fa: lxor
      // 0fb: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: sipush 31020
      // 103: ldc2_w 2691305750003128519
      // 106: lload 2
      // 107: lxor
      // 108: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: iastore
      // 10e: dup
      // 10f: sipush 11837
      // 112: ldc2_w 6336331690658090945
      // 115: lload 2
      // 116: lxor
      // 117: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: sipush 25919
      // 11f: ldc2_w 5454951889396368592
      // 122: lload 2
      // 123: lxor
      // 124: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: iastore
      // 12a: dup
      // 12b: sipush 21603
      // 12e: ldc2_w 6805893479173043607
      // 131: lload 2
      // 132: lxor
      // 133: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: sipush 17531
      // 13b: ldc2_w 3305425960352130434
      // 13e: lload 2
      // 13f: lxor
      // 140: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: iastore
      // 146: dup
      // 147: sipush 32682
      // 14a: ldc2_w 2665653701145665109
      // 14d: lload 2
      // 14e: lxor
      // 14f: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: sipush 22211
      // 157: ldc2_w 8179820308888008469
      // 15a: lload 2
      // 15b: lxor
      // 15c: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: iastore
      // 162: dup
      // 163: sipush 30518
      // 166: ldc2_w 5030654578341877445
      // 169: lload 2
      // 16a: lxor
      // 16b: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: sipush 20289
      // 173: ldc2_w 8128827181959163578
      // 176: lload 2
      // 177: lxor
      // 178: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: iastore
      // 17e: dup
      // 17f: sipush 8317
      // 182: ldc2_w 463329559031726493
      // 185: lload 2
      // 186: lxor
      // 187: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: sipush 13110
      // 18f: ldc2_w 472407598355370725
      // 192: lload 2
      // 193: lxor
      // 194: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: iastore
      // 19a: dup
      // 19b: sipush 22827
      // 19e: ldc2_w 7883820291643554032
      // 1a1: lload 2
      // 1a2: lxor
      // 1a3: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: sipush 9501
      // 1ab: ldc2_w 8113395472657401033
      // 1ae: lload 2
      // 1af: lxor
      // 1b0: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: iastore
      // 1b6: dup
      // 1b7: sipush 13908
      // 1ba: ldc2_w 5325821889834375082
      // 1bd: lload 2
      // 1be: lxor
      // 1bf: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: sipush 24922
      // 1c7: ldc2_w 4870964512379109554
      // 1ca: lload 2
      // 1cb: lxor
      // 1cc: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: iastore
      // 1d2: dup
      // 1d3: sipush 296
      // 1d6: ldc2_w 3525557164472525005
      // 1d9: lload 2
      // 1da: lxor
      // 1db: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: sipush 9118
      // 1e3: ldc2_w 4596627887700984396
      // 1e6: lload 2
      // 1e7: lxor
      // 1e8: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: iastore
      // 1ee: dup
      // 1ef: sipush 3751
      // 1f2: ldc2_w 199407680749301571
      // 1f5: lload 2
      // 1f6: lxor
      // 1f7: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: sipush 24922
      // 1ff: ldc2_w 4870964512379109554
      // 202: lload 2
      // 203: lxor
      // 204: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: iastore
      // 20a: dup
      // 20b: sipush 30892
      // 20e: ldc2_w 8034671170580945218
      // 211: lload 2
      // 212: lxor
      // 213: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: sipush 13302
      // 21b: ldc2_w 6452837097506624004
      // 21e: lload 2
      // 21f: lxor
      // 220: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: iastore
      // 226: dup
      // 227: sipush 25287
      // 22a: ldc2_w 4984010651566080805
      // 22d: lload 2
      // 22e: lxor
      // 22f: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: sipush 7917
      // 237: ldc2_w 3746823074338635527
      // 23a: lload 2
      // 23b: lxor
      // 23c: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: iastore
      // 242: dup
      // 243: sipush 30298
      // 246: ldc2_w 7470363411058956207
      // 249: lload 2
      // 24a: lxor
      // 24b: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: sipush 1596
      // 253: ldc2_w 72489897478383553
      // 256: lload 2
      // 257: lxor
      // 258: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: iastore
      // 25e: dup
      // 25f: sipush 21219
      // 262: ldc2_w 5042631380190671670
      // 265: lload 2
      // 266: lxor
      // 267: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: sipush 31413
      // 26f: ldc2_w 7635746866927639363
      // 272: lload 2
      // 273: lxor
      // 274: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: iastore
      // 27a: dup
      // 27b: sipush 29522
      // 27e: ldc2_w 955686571478258307
      // 281: lload 2
      // 282: lxor
      // 283: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: sipush 13302
      // 28b: ldc2_w 6452837097506624004
      // 28e: lload 2
      // 28f: lxor
      // 290: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: iastore
      // 296: dup
      // 297: sipush 134
      // 29a: ldc2_w 7882238907329110383
      // 29d: lload 2
      // 29e: lxor
      // 29f: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: sipush 23293
      // 2a7: ldc2_w 1375702213120932635
      // 2aa: lload 2
      // 2ab: lxor
      // 2ac: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: iastore
      // 2b2: dup
      // 2b3: sipush 13679
      // 2b6: ldc2_w 2658500620588930206
      // 2b9: lload 2
      // 2ba: lxor
      // 2bb: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: sipush 20289
      // 2c3: ldc2_w 8128827181959163578
      // 2c6: lload 2
      // 2c7: lxor
      // 2c8: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: iastore
      // 2ce: dup
      // 2cf: sipush 18648
      // 2d2: ldc2_w 4273638277570177295
      // 2d5: lload 2
      // 2d6: lxor
      // 2d7: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: sipush 24922
      // 2df: ldc2_w 4870964512379109554
      // 2e2: lload 2
      // 2e3: lxor
      // 2e4: invokedynamic k (IJ)I bsm=a/rh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: iastore
      // 2ea: invokestatic a/N9.N ([I)La/N9;
      // 2ed: invokespecial a/r3.<init> (La/bu;La/N9;)V
      // 2f0: astore 4
      // 2f2: aload 4
      // 2f4: ifnull 328
      // 2f7: ldc2_w -5197289368787620104
      // 2fa: lload 2
      // 2fb: invokedynamic G (JJ)Z bsm=a/rh.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: ifeq 31e
      // 303: goto 310
      // 306: ldc2_w -5197189705768507307
      // 309: lload 2
      // 30a: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/rh.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: athrow
      // 310: bipush 0
      // 311: goto 31f
      // 314: ldc2_w -5197189705768507307
      // 317: lload 2
      // 318: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/rh.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: athrow
      // 31e: bipush 1
      // 31f: ldc2_w -5197370575785489945
      // 322: lload 2
      // 323: invokedynamic G (ZJJ)V bsm=a/rh.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: return
      // try (330 -> 336): 337 a/Pl
      // try (332 -> 343): 343 a/Pl
   }

   @Override
   public CN5 n(cp var1) {
      return var1.n;
   }

   @Override
   public boolean z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/rh.c J
      // 03: ldc2_w 101411517318183
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7761370259768977378
      // 0b: lload 1
      // 0c: invokedynamic G (JJ)[I bsm=a/rh.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: invokestatic a/_P.w ()La/gt;
      // 14: ldc a/hM
      // 16: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 19: checkcast a/hM
      // 1c: astore 4
      // 1e: astore 3
      // 1f: aload 4
      // 21: aload 3
      // 22: ifnonnull 47
      // 25: invokevirtual a/hM.L ()Z
      // 28: ifeq 65
      // 2b: goto 38
      // 2e: ldc2_w -7761187352731464768
      // 31: lload 1
      // 32: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/rh.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 4
      // 3a: goto 47
      // 3d: ldc2_w -7761187352731464768
      // 40: lload 1
      // 41: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/rh.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: invokevirtual a/hM.z ()La/ri;
      // 4a: invokevirtual a/ri.P ()Z
      // 4d: aload 3
      // 4e: ifnonnull 62
      // 51: ifeq 65
      // 54: goto 61
      // 57: ldc2_w -7761187352731464768
      // 5a: lload 1
      // 5b: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/rh.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: bipush 1
      // 62: goto 66
      // 65: bipush 0
      // 66: ireturn
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 24): 25 a/Pl
      // try (29 -> 34): 35 a/Pl
   }

   @Override
   public void F(cp var1) {
      long var2 = c ^ 52241645053202L;
      hM var4 = _P.w().m(hM.class);
      var1.n.D(var4.Z(), d, U);
   }

   static {
      d();
      long var11 = c ^ 6710859106500L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("m/\u0016\u0016à\u0010\u0081t[\u008bÎ\\h·Uåz»©i\u0010üª\u0095".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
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
      long[] var6 = new long[41];
      int var3 = 0;
      String var4 = "á§'ÊaÉ±Êu\r\u0013t\u0004\u0097vÝ\u009c·\u0014\u001eûZ\\\u0004?\u008f¢\u009dYÍ¨]nU·\u008a¬{ùã\u001f\u0003ÏÛË×Ó\u00143Ä@!ëã»d\u0084Ù]\\\nUIb`_\u009e\u0002ÇgºåÎ$°ãj}ô\u0010Ç\r¯\u0015Aº\u0003rÁ¾Q\u0003¥õë¹e±zS¡Í\u0085\u001a¶î-[\u0000\u001b\n+\u000b\u008aðm\u001f\u0098EÒ\u0015ïõ\u001e7c*÷ÖO§\"/\u0099ÿh,\u008bì\u00adkquØBÿbÖí@k¿\u0014â6Z\u0017\u0000\u008c3r,ç\u0084Ê~ä\u00adå\u0013\u001dDQ\u0010«\u008fJTËd\u0015=J\u0012Jö\u0016\u009bpO\u0082\u0083\u0007¨\u009a\u00876Ò\u0084v\u008b\u0095ô<²\u008eØ\u008cë7ÖÂÚØ\u0081\u008f9âÝ\u009c®w\u001fO.\u001ew\r×F\u0016\u001eëNÂ®\u0001\u001f'Ê½öäzo\\fT?ìú\u009e\u008fwy\u008bÏpY#òQ$\u0082Ûâ)<A{\u001fO\u008bþ\u000f¶'p\u0084ÝhÏ\u008d6)\u0081)Äçò\u0015f°\u0016¾¢>\u007f\u001b\u0091v»ýÏÄ ^#F\u007f¸Z";
      int var5 = "á§'ÊaÉ±Êu\r\u0013t\u0004\u0097vÝ\u009c·\u0014\u001eûZ\\\u0004?\u008f¢\u009dYÍ¨]nU·\u008a¬{ùã\u001f\u0003ÏÛË×Ó\u00143Ä@!ëã»d\u0084Ù]\\\nUIb`_\u009e\u0002ÇgºåÎ$°ãj}ô\u0010Ç\r¯\u0015Aº\u0003rÁ¾Q\u0003¥õë¹e±zS¡Í\u0085\u001a¶î-[\u0000\u001b\n+\u000b\u008aðm\u001f\u0098EÒ\u0015ïõ\u001e7c*÷ÖO§\"/\u0099ÿh,\u008bì\u00adkquØBÿbÖí@k¿\u0014â6Z\u0017\u0000\u008c3r,ç\u0084Ê~ä\u00adå\u0013\u001dDQ\u0010«\u008fJTËd\u0015=J\u0012Jö\u0016\u009bpO\u0082\u0083\u0007¨\u009a\u00876Ò\u0084v\u008b\u0095ô<²\u008eØ\u008cë7ÖÂÚØ\u0081\u008f9âÝ\u009c®w\u001fO.\u001ew\r×F\u0016\u001eëNÂ®\u0001\u001f'Ê½öäzo\\fT?ìú\u009e\u008fwy\u008bÏpY#òQ$\u0082Ûâ)<A{\u001fO\u008bþ\u000f¶'p\u0084ÝhÏ\u008d6)\u0081)Äçò\u0015f°\u0016¾¢>\u007f\u001b\u0091v»ýÏÄ ^#F\u007f¸Z"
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
                     g = var6;
                     i = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "9n±ÄzÂ Ì\u008d\"Õ»L\u001fgÂ";
                  var5 = "9n±ÄzÂ Ì\u008d\"Õ»L\u001fgÂ".length();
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22062;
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
      long var5 = g[var3];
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
         throw new RuntimeException("a/rh", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/rh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 40;
         case 1 -> 54;
         case 2 -> 19;
         case 3 -> 12;
         case 4 -> 63;
         case 5 -> 35;
         case 6 -> 36;
         case 7 -> 25;
         case 8 -> 24;
         case 9 -> 56;
         case 10 -> 51;
         case 11 -> 59;
         case 12 -> 52;
         case 13 -> 42;
         case 14 -> 5;
         case 15 -> 26;
         case 16 -> 28;
         case 17 -> 62;
         case 18 -> 6;
         case 19 -> 31;
         case 20 -> 16;
         case 21 -> 32;
         case 22 -> 0;
         case 23 -> 45;
         case 24 -> 14;
         case 25 -> 23;
         case 26 -> 1;
         case 27 -> 13;
         case 28 -> 18;
         case 29 -> 22;
         case 30 -> 43;
         case 31 -> 38;
         case 32 -> 44;
         case 33 -> 4;
         case 34 -> 58;
         case 35 -> 60;
         case 36 -> 49;
         case 37 -> 17;
         case 38 -> 21;
         case 39 -> 53;
         case 40 -> 27;
         case 41 -> 34;
         case 42 -> 9;
         case 43 -> 11;
         case 44 -> 55;
         case 45 -> 41;
         case 46 -> 15;
         case 47 -> 10;
         case 48 -> 33;
         case 49 -> 57;
         case 50 -> 47;
         case 51 -> 3;
         case 52 -> 7;
         case 53 -> 48;
         case 54 -> 46;
         case 55 -> 37;
         case 56 -> 50;
         case 57 -> 8;
         case 58 -> 30;
         case 59 -> 20;
         case 60 -> 39;
         case 61 -> 61;
         case 62 -> 2;
         default -> 29;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      k[0] = ";\u00128\u0013R";
      k[1] = ".G";
      k[2] = "Y\u0004s%";
      k[3] = "%&\u0000\u0002";
      k[4] = "`\"\u001fv";
      k[5] = boolean.class;
      l[5] = "java/lang/Boolean";
      k[6] = void.class;
      l[6] = "java/lang/Void";
      k[7] = "Vm:C\u0011K]b+\fpEVi/V";
      k[8] = "MG\u0004WB^\u0019\b\fg\u001a&\u000e\u0007\u0015\u000b\u0016M\u001c\b\u0001g";
      k[9] = "~ODl+(,LI5UkEJY!-('\fB\"7\u0013y\u000b\u001c?/+u\u000eIhU";
      k[10] = "bb:\u000b\u0007\r&hoY>\u001e[\"=Q]\u0006=~+YUwaso\u000bO\u0011=eg\u0003>";
      k[11] = "2\u001f\u001e}}M`\u001c\u0013$\u0003\u0016\t\u001a\u00030{Mk\\\u00183av";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, rh.class.getClassLoader());
            k[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(522627447011029L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(522627447011029L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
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
            var23 = j(522627447011029L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 225 && var8 != 206 && var8 != 249 && var8 != 'L') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 162) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/rh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
