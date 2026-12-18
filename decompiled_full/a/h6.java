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
import lombok.Generated;
import native.Loader;

public class h6 extends xC {
   private final bE L;
   private final bZ s;
   private final ri r;
   private final ri v;
   private final bN a;
   private final R4 c;
   private final AQ g;
   private final AC A;
   private final aZ E;
   private boolean S;
   private zD D;
   private double N;
   private static long b;
   private static String d;
   private static long[] f;
   private static ConcurrentMap h;
   private static Map j;
   private static Object[] k;
   private static String[] l;

   public h6() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/h6.b J
      // 003: ldc2_w 94263347839194
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: sipush 19281
      // 00c: ldc2_w 6662097323218907236
      // 00f: lload 1
      // 010: lxor
      // 011: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: bipush 0
      // 017: getstatic a/zO.c La/zO;
      // 01a: invokestatic a/eu.B (IZLa/zO;)La/eu;
      // 01d: invokespecial a/xC.<init> (La/eu;)V
      // 020: ldc2_w 7240454674511338552
      // 023: lload 1
      // 024: invokedynamic Ù (JJ)I bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 0
      // 02a: new a/bE
      // 02d: dup
      // 02e: aload 0
      // 02f: sipush 23661
      // 032: ldc2_w 1726365079504594794
      // 035: lload 1
      // 036: lxor
      // 037: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: newarray 10
      // 03e: dup
      // 03f: bipush 0
      // 040: sipush 28261
      // 043: ldc2_w 3106973713144681831
      // 046: lload 1
      // 047: lxor
      // 048: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: iastore
      // 04e: dup
      // 04f: bipush 1
      // 050: sipush 30651
      // 053: ldc2_w 8741961905221012629
      // 056: lload 1
      // 057: lxor
      // 058: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: iastore
      // 05e: dup
      // 05f: bipush 2
      // 060: sipush 1539
      // 063: ldc2_w 987234451875659011
      // 066: lload 1
      // 067: lxor
      // 068: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: iastore
      // 06e: dup
      // 06f: bipush 3
      // 070: sipush 30339
      // 073: ldc2_w 3712977113329470886
      // 076: lload 1
      // 077: lxor
      // 078: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: iastore
      // 07e: dup
      // 07f: bipush 4
      // 080: sipush 12547
      // 083: ldc2_w 3482718069722860072
      // 086: lload 1
      // 087: lxor
      // 088: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: iastore
      // 08e: dup
      // 08f: bipush 5
      // 090: sipush 9530
      // 093: ldc2_w 4962383848166022708
      // 096: lload 1
      // 097: lxor
      // 098: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: iastore
      // 09e: dup
      // 09f: sipush 27632
      // 0a2: ldc2_w 7779990072623567044
      // 0a5: lload 1
      // 0a6: lxor
      // 0a7: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: sipush 1539
      // 0af: ldc2_w 987234451875659011
      // 0b2: lload 1
      // 0b3: lxor
      // 0b4: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: iastore
      // 0ba: dup
      // 0bb: sipush 30667
      // 0be: ldc2_w 3794783173152738509
      // 0c1: lload 1
      // 0c2: lxor
      // 0c3: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: sipush 30339
      // 0cb: ldc2_w 3712977113329470886
      // 0ce: lload 1
      // 0cf: lxor
      // 0d0: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: iastore
      // 0d6: dup
      // 0d7: sipush 24630
      // 0da: ldc2_w 6824180348876266247
      // 0dd: lload 1
      // 0de: lxor
      // 0df: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: sipush 29735
      // 0e7: ldc2_w 5232350346105622297
      // 0ea: lload 1
      // 0eb: lxor
      // 0ec: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: iastore
      // 0f2: dup
      // 0f3: sipush 4844
      // 0f6: ldc2_w 3111711455172159951
      // 0f9: lload 1
      // 0fa: lxor
      // 0fb: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: sipush 16306
      // 103: ldc2_w 4482668244815725701
      // 106: lload 1
      // 107: lxor
      // 108: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: iastore
      // 10e: dup
      // 10f: sipush 15157
      // 112: ldc2_w 6897037600177504273
      // 115: lload 1
      // 116: lxor
      // 117: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: sipush 8111
      // 11f: ldc2_w 4057670556213961902
      // 122: lload 1
      // 123: lxor
      // 124: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: iastore
      // 12a: dup
      // 12b: sipush 31587
      // 12e: ldc2_w 5975279827719290990
      // 131: lload 1
      // 132: lxor
      // 133: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: sipush 30479
      // 13b: ldc2_w 1520106021333142568
      // 13e: lload 1
      // 13f: lxor
      // 140: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: iastore
      // 146: dup
      // 147: sipush 12220
      // 14a: ldc2_w 2247396405320340620
      // 14d: lload 1
      // 14e: lxor
      // 14f: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: sipush 14161
      // 157: ldc2_w 3372280624511667307
      // 15a: lload 1
      // 15b: lxor
      // 15c: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: iastore
      // 162: dup
      // 163: sipush 6803
      // 166: ldc2_w 1917444671157985714
      // 169: lload 1
      // 16a: lxor
      // 16b: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: sipush 29146
      // 173: ldc2_w 4560105015930620664
      // 176: lload 1
      // 177: lxor
      // 178: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: iastore
      // 17e: ldc2_w 7234650883276087516
      // 181: lload 1
      // 182: invokedynamic Ù (Ljava/lang/Object;JJ)La/N9; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: invokespecial a/bE.<init> (La/xr;La/N9;)V
      // 18a: ldc2_w 7234514163313018061
      // 18d: lload 1
      // 18e: invokedynamic K (JJ)La/fS; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ldc2_w 7241251261900451018
      // 196: lload 1
      // 197: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bE; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: putfield a/h6.L La/bE;
      // 19f: aload 0
      // 1a0: new a/bZ
      // 1a3: dup
      // 1a4: aload 0
      // 1a5: sipush 23661
      // 1a8: ldc2_w 1726365079504594794
      // 1ab: lload 1
      // 1ac: lxor
      // 1ad: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: newarray 10
      // 1b4: dup
      // 1b5: bipush 0
      // 1b6: sipush 30006
      // 1b9: ldc2_w 4233810095223737883
      // 1bc: lload 1
      // 1bd: lxor
      // 1be: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: iastore
      // 1c4: dup
      // 1c5: bipush 1
      // 1c6: sipush 9530
      // 1c9: ldc2_w 4962383848166022708
      // 1cc: lload 1
      // 1cd: lxor
      // 1ce: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: iastore
      // 1d4: dup
      // 1d5: bipush 2
      // 1d6: sipush 27952
      // 1d9: ldc2_w 4988703724295919117
      // 1dc: lload 1
      // 1dd: lxor
      // 1de: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: iastore
      // 1e4: dup
      // 1e5: bipush 3
      // 1e6: sipush 24606
      // 1e9: ldc2_w 2164503918378949416
      // 1ec: lload 1
      // 1ed: lxor
      // 1ee: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: iastore
      // 1f4: dup
      // 1f5: bipush 4
      // 1f6: sipush 8111
      // 1f9: ldc2_w 4057670556213961902
      // 1fc: lload 1
      // 1fd: lxor
      // 1fe: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: iastore
      // 204: dup
      // 205: bipush 5
      // 206: sipush 30006
      // 209: ldc2_w 4233810095223737883
      // 20c: lload 1
      // 20d: lxor
      // 20e: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: iastore
      // 214: dup
      // 215: sipush 27632
      // 218: ldc2_w 7779990072623567044
      // 21b: lload 1
      // 21c: lxor
      // 21d: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: sipush 30339
      // 225: ldc2_w 3712977113329470886
      // 228: lload 1
      // 229: lxor
      // 22a: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: iastore
      // 230: dup
      // 231: sipush 30667
      // 234: ldc2_w 3794783173152738509
      // 237: lload 1
      // 238: lxor
      // 239: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: sipush 2759
      // 241: ldc2_w 4645067755679969773
      // 244: lload 1
      // 245: lxor
      // 246: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: iastore
      // 24c: dup
      // 24d: sipush 24630
      // 250: ldc2_w 6824180348876266247
      // 253: lload 1
      // 254: lxor
      // 255: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: sipush 14161
      // 25d: ldc2_w 3372280624511667307
      // 260: lload 1
      // 261: lxor
      // 262: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: iastore
      // 268: dup
      // 269: sipush 4844
      // 26c: ldc2_w 3111711455172159951
      // 26f: lload 1
      // 270: lxor
      // 271: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: sipush 30651
      // 279: ldc2_w 8741961905221012629
      // 27c: lload 1
      // 27d: lxor
      // 27e: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: iastore
      // 284: dup
      // 285: sipush 15157
      // 288: ldc2_w 6897037600177504273
      // 28b: lload 1
      // 28c: lxor
      // 28d: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: sipush 1539
      // 295: ldc2_w 987234451875659011
      // 298: lload 1
      // 299: lxor
      // 29a: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: iastore
      // 2a0: dup
      // 2a1: sipush 31587
      // 2a4: ldc2_w 5975279827719290990
      // 2a7: lload 1
      // 2a8: lxor
      // 2a9: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: sipush 30339
      // 2b1: ldc2_w 3712977113329470886
      // 2b4: lload 1
      // 2b5: lxor
      // 2b6: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: iastore
      // 2bc: dup
      // 2bd: sipush 12220
      // 2c0: ldc2_w 2247396405320340620
      // 2c3: lload 1
      // 2c4: lxor
      // 2c5: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: sipush 29735
      // 2cd: ldc2_w 5232350346105622297
      // 2d0: lload 1
      // 2d1: lxor
      // 2d2: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: iastore
      // 2d8: dup
      // 2d9: sipush 6803
      // 2dc: ldc2_w 1917444671157985714
      // 2df: lload 1
      // 2e0: lxor
      // 2e1: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: sipush 16306
      // 2e9: ldc2_w 4482668244815725701
      // 2ec: lload 1
      // 2ed: lxor
      // 2ee: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: iastore
      // 2f4: ldc2_w 7234650883276087516
      // 2f7: lload 1
      // 2f8: invokedynamic Ù (Ljava/lang/Object;JJ)La/N9; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 300: bipush 0
      // 301: ldc2_w 7240369248575639726
      // 304: lload 1
      // 305: invokedynamic g (Ljava/lang/Object;IJJ)La/bZ; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: putfield a/h6.s La/bZ;
      // 30d: aload 0
      // 30e: new a/ri
      // 311: dup
      // 312: aload 0
      // 313: getfield a/h6.s La/bZ;
      // 316: sipush 24630
      // 319: ldc2_w 6824180348876266247
      // 31c: lload 1
      // 31d: lxor
      // 31e: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: newarray 10
      // 325: dup
      // 326: bipush 0
      // 327: sipush 17142
      // 32a: ldc2_w 3542534652910352857
      // 32d: lload 1
      // 32e: lxor
      // 32f: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: iastore
      // 335: dup
      // 336: bipush 1
      // 337: sipush 29735
      // 33a: ldc2_w 5232350346105622297
      // 33d: lload 1
      // 33e: lxor
      // 33f: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: iastore
      // 345: dup
      // 346: bipush 2
      // 347: sipush 12547
      // 34a: ldc2_w 3482718069722860072
      // 34d: lload 1
      // 34e: lxor
      // 34f: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: iastore
      // 355: dup
      // 356: bipush 3
      // 357: sipush 14161
      // 35a: ldc2_w 3372280624511667307
      // 35d: lload 1
      // 35e: lxor
      // 35f: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 364: iastore
      // 365: dup
      // 366: bipush 4
      // 367: sipush 18373
      // 36a: ldc2_w 8965855739762457849
      // 36d: lload 1
      // 36e: lxor
      // 36f: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: iastore
      // 375: dup
      // 376: bipush 5
      // 377: sipush 14161
      // 37a: ldc2_w 3372280624511667307
      // 37d: lload 1
      // 37e: lxor
      // 37f: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: iastore
      // 385: dup
      // 386: sipush 27632
      // 389: ldc2_w 7779990072623567044
      // 38c: lload 1
      // 38d: lxor
      // 38e: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: sipush 16306
      // 396: ldc2_w 4482668244815725701
      // 399: lload 1
      // 39a: lxor
      // 39b: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: iastore
      // 3a1: dup
      // 3a2: sipush 30667
      // 3a5: ldc2_w 3794783173152738509
      // 3a8: lload 1
      // 3a9: lxor
      // 3aa: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3af: sipush 1539
      // 3b2: ldc2_w 987234451875659011
      // 3b5: lload 1
      // 3b6: lxor
      // 3b7: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bc: iastore
      // 3bd: ldc2_w 7234650883276087516
      // 3c0: lload 1
      // 3c1: invokedynamic Ù (Ljava/lang/Object;JJ)La/N9; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 3c9: putfield a/h6.r La/ri;
      // 3cc: aload 0
      // 3cd: new a/ri
      // 3d0: dup
      // 3d1: aload 0
      // 3d2: getfield a/h6.s La/bZ;
      // 3d5: sipush 4844
      // 3d8: ldc2_w 3111711455172159951
      // 3db: lload 1
      // 3dc: lxor
      // 3dd: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e2: newarray 10
      // 3e4: dup
      // 3e5: bipush 0
      // 3e6: sipush 30006
      // 3e9: ldc2_w 4233810095223737883
      // 3ec: lload 1
      // 3ed: lxor
      // 3ee: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: iastore
      // 3f4: dup
      // 3f5: bipush 1
      // 3f6: sipush 30339
      // 3f9: ldc2_w 3712977113329470886
      // 3fc: lload 1
      // 3fd: lxor
      // 3fe: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: iastore
      // 404: dup
      // 405: bipush 2
      // 406: sipush 2759
      // 409: ldc2_w 4645067755679969773
      // 40c: lload 1
      // 40d: lxor
      // 40e: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: iastore
      // 414: dup
      // 415: bipush 3
      // 416: sipush 14161
      // 419: ldc2_w 3372280624511667307
      // 41c: lload 1
      // 41d: lxor
      // 41e: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 423: iastore
      // 424: dup
      // 425: bipush 4
      // 426: sipush 30651
      // 429: ldc2_w 8741961905221012629
      // 42c: lload 1
      // 42d: lxor
      // 42e: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: iastore
      // 434: dup
      // 435: bipush 5
      // 436: sipush 1539
      // 439: ldc2_w 987234451875659011
      // 43c: lload 1
      // 43d: lxor
      // 43e: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: iastore
      // 444: dup
      // 445: sipush 27632
      // 448: ldc2_w 7779990072623567044
      // 44b: lload 1
      // 44c: lxor
      // 44d: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: sipush 30339
      // 455: ldc2_w 3712977113329470886
      // 458: lload 1
      // 459: lxor
      // 45a: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45f: iastore
      // 460: dup
      // 461: sipush 30667
      // 464: ldc2_w 3794783173152738509
      // 467: lload 1
      // 468: lxor
      // 469: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: sipush 29735
      // 471: ldc2_w 5232350346105622297
      // 474: lload 1
      // 475: lxor
      // 476: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47b: iastore
      // 47c: dup
      // 47d: sipush 24630
      // 480: ldc2_w 6824180348876266247
      // 483: lload 1
      // 484: lxor
      // 485: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: sipush 16306
      // 48d: ldc2_w 4482668244815725701
      // 490: lload 1
      // 491: lxor
      // 492: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 497: iastore
      // 498: ldc2_w 7234650883276087516
      // 49b: lload 1
      // 49c: invokedynamic Ù (Ljava/lang/Object;JJ)La/N9; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 4a4: putfield a/h6.v La/ri;
      // 4a7: aload 0
      // 4a8: new a/bN
      // 4ab: dup
      // 4ac: aload 0
      // 4ad: sipush 9197
      // 4b0: ldc2_w 6049864443977160916
      // 4b3: lload 1
      // 4b4: lxor
      // 4b5: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: newarray 10
      // 4bc: dup
      // 4bd: bipush 0
      // 4be: sipush 304
      // 4c1: ldc2_w 2200576687453305359
      // 4c4: lload 1
      // 4c5: lxor
      // 4c6: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: iastore
      // 4cc: dup
      // 4cd: bipush 1
      // 4ce: sipush 30339
      // 4d1: ldc2_w 3712977113329470886
      // 4d4: lload 1
      // 4d5: lxor
      // 4d6: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: iastore
      // 4dc: dup
      // 4dd: bipush 2
      // 4de: sipush 12547
      // 4e1: ldc2_w 3482718069722860072
      // 4e4: lload 1
      // 4e5: lxor
      // 4e6: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4eb: iastore
      // 4ec: dup
      // 4ed: bipush 3
      // 4ee: sipush 14161
      // 4f1: ldc2_w 3372280624511667307
      // 4f4: lload 1
      // 4f5: lxor
      // 4f6: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fb: iastore
      // 4fc: dup
      // 4fd: bipush 4
      // 4fe: sipush 16306
      // 501: ldc2_w 4482668244815725701
      // 504: lload 1
      // 505: lxor
      // 506: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50b: iastore
      // 50c: dup
      // 50d: bipush 5
      // 50e: sipush 8111
      // 511: ldc2_w 4057670556213961902
      // 514: lload 1
      // 515: lxor
      // 516: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51b: iastore
      // 51c: dup
      // 51d: sipush 27632
      // 520: ldc2_w 7779990072623567044
      // 523: lload 1
      // 524: lxor
      // 525: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52a: sipush 30006
      // 52d: ldc2_w 4233810095223737883
      // 530: lload 1
      // 531: lxor
      // 532: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 537: iastore
      // 538: dup
      // 539: sipush 30667
      // 53c: ldc2_w 3794783173152738509
      // 53f: lload 1
      // 540: lxor
      // 541: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 546: sipush 30339
      // 549: ldc2_w 3712977113329470886
      // 54c: lload 1
      // 54d: lxor
      // 54e: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 553: iastore
      // 554: dup
      // 555: sipush 24630
      // 558: ldc2_w 6824180348876266247
      // 55b: lload 1
      // 55c: lxor
      // 55d: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 562: sipush 2759
      // 565: ldc2_w 4645067755679969773
      // 568: lload 1
      // 569: lxor
      // 56a: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56f: iastore
      // 570: dup
      // 571: sipush 4844
      // 574: ldc2_w 3111711455172159951
      // 577: lload 1
      // 578: lxor
      // 579: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57e: sipush 14161
      // 581: ldc2_w 3372280624511667307
      // 584: lload 1
      // 585: lxor
      // 586: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: iastore
      // 58c: dup
      // 58d: sipush 15157
      // 590: ldc2_w 6897037600177504273
      // 593: lload 1
      // 594: lxor
      // 595: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59a: sipush 30651
      // 59d: ldc2_w 8741961905221012629
      // 5a0: lload 1
      // 5a1: lxor
      // 5a2: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a7: iastore
      // 5a8: dup
      // 5a9: sipush 31587
      // 5ac: ldc2_w 5975279827719290990
      // 5af: lload 1
      // 5b0: lxor
      // 5b1: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b6: sipush 1539
      // 5b9: ldc2_w 987234451875659011
      // 5bc: lload 1
      // 5bd: lxor
      // 5be: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c3: iastore
      // 5c4: dup
      // 5c5: sipush 12220
      // 5c8: ldc2_w 2247396405320340620
      // 5cb: lload 1
      // 5cc: lxor
      // 5cd: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d2: sipush 30339
      // 5d5: ldc2_w 3712977113329470886
      // 5d8: lload 1
      // 5d9: lxor
      // 5da: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5df: iastore
      // 5e0: dup
      // 5e1: sipush 6803
      // 5e4: ldc2_w 1917444671157985714
      // 5e7: lload 1
      // 5e8: lxor
      // 5e9: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ee: sipush 29735
      // 5f1: ldc2_w 5232350346105622297
      // 5f4: lload 1
      // 5f5: lxor
      // 5f6: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fb: iastore
      // 5fc: dup
      // 5fd: sipush 23661
      // 600: ldc2_w 1726365079504594794
      // 603: lload 1
      // 604: lxor
      // 605: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60a: sipush 16306
      // 60d: ldc2_w 4482668244815725701
      // 610: lload 1
      // 611: lxor
      // 612: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 617: iastore
      // 618: ldc2_w 7234650883276087516
      // 61b: lload 1
      // 61c: invokedynamic Ù (Ljava/lang/Object;JJ)La/N9; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 621: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 624: dconst_1
      // 625: ldc2_w 7234367476862830111
      // 628: lload 1
      // 629: invokedynamic g (Ljava/lang/Object;DJJ)La/bN; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62e: ldc2_w -180.0
      // 631: ldc2_w 7240292573419287516
      // 634: lload 1
      // 635: invokedynamic g (Ljava/lang/Object;DJJ)La/bN; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63a: ldc2_w 180.0
      // 63d: ldc2_w 7234245366522660380
      // 640: lload 1
      // 641: invokedynamic g (Ljava/lang/Object;DJJ)La/bN; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 646: dconst_0
      // 647: ldc2_w 7241559916823505228
      // 64a: lload 1
      // 64b: invokedynamic g (Ljava/lang/Object;DJJ)La/bN; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 650: getstatic a/h6.d Ljava/lang/String;
      // 653: ldc2_w 7241352879819019743
      // 656: lload 1
      // 657: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65c: putfield a/h6.a La/bN;
      // 65f: aload 0
      // 660: new a/R4
      // 663: dup
      // 664: aload 0
      // 665: invokespecial a/R4.<init> (La/xC;)V
      // 668: putfield a/h6.c La/R4;
      // 66b: aload 0
      // 66c: new a/AQ
      // 66f: dup
      // 670: aload 0
      // 671: sipush 23661
      // 674: ldc2_w 1726365079504594794
      // 677: lload 1
      // 678: lxor
      // 679: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67e: newarray 10
      // 680: dup
      // 681: bipush 0
      // 682: sipush 28501
      // 685: ldc2_w 1426524346221401205
      // 688: lload 1
      // 689: lxor
      // 68a: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68f: iastore
      // 690: dup
      // 691: bipush 1
      // 692: sipush 24606
      // 695: ldc2_w 2164503918378949416
      // 698: lload 1
      // 699: lxor
      // 69a: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69f: iastore
      // 6a0: dup
      // 6a1: bipush 2
      // 6a2: sipush 14161
      // 6a5: ldc2_w 3372280624511667307
      // 6a8: lload 1
      // 6a9: lxor
      // 6aa: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6af: iastore
      // 6b0: dup
      // 6b1: bipush 3
      // 6b2: sipush 30651
      // 6b5: ldc2_w 8741961905221012629
      // 6b8: lload 1
      // 6b9: lxor
      // 6ba: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bf: iastore
      // 6c0: dup
      // 6c1: bipush 4
      // 6c2: sipush 28297
      // 6c5: ldc2_w 6975636459031139725
      // 6c8: lload 1
      // 6c9: lxor
      // 6ca: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6cf: iastore
      // 6d0: dup
      // 6d1: bipush 5
      // 6d2: sipush 8111
      // 6d5: ldc2_w 4057670556213961902
      // 6d8: lload 1
      // 6d9: lxor
      // 6da: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6df: iastore
      // 6e0: dup
      // 6e1: sipush 27632
      // 6e4: ldc2_w 7779990072623567044
      // 6e7: lload 1
      // 6e8: lxor
      // 6e9: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ee: sipush 28501
      // 6f1: ldc2_w 1426524346221401205
      // 6f4: lload 1
      // 6f5: lxor
      // 6f6: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fb: iastore
      // 6fc: dup
      // 6fd: sipush 30667
      // 700: ldc2_w 3794783173152738509
      // 703: lload 1
      // 704: lxor
      // 705: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70a: sipush 29735
      // 70d: ldc2_w 5232350346105622297
      // 710: lload 1
      // 711: lxor
      // 712: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 717: iastore
      // 718: dup
      // 719: sipush 24630
      // 71c: ldc2_w 6824180348876266247
      // 71f: lload 1
      // 720: lxor
      // 721: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 726: sipush 29735
      // 729: ldc2_w 5232350346105622297
      // 72c: lload 1
      // 72d: lxor
      // 72e: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 733: iastore
      // 734: dup
      // 735: sipush 4844
      // 738: ldc2_w 3111711455172159951
      // 73b: lload 1
      // 73c: lxor
      // 73d: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 742: sipush 8287
      // 745: ldc2_w 2419013264474725228
      // 748: lload 1
      // 749: lxor
      // 74a: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74f: iastore
      // 750: dup
      // 751: sipush 15157
      // 754: ldc2_w 6897037600177504273
      // 757: lload 1
      // 758: lxor
      // 759: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75e: sipush 26435
      // 761: ldc2_w 408561562260872293
      // 764: lload 1
      // 765: lxor
      // 766: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76b: iastore
      // 76c: dup
      // 76d: sipush 31587
      // 770: ldc2_w 5975279827719290990
      // 773: lload 1
      // 774: lxor
      // 775: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77a: sipush 29735
      // 77d: ldc2_w 5232350346105622297
      // 780: lload 1
      // 781: lxor
      // 782: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 787: iastore
      // 788: dup
      // 789: sipush 12220
      // 78c: ldc2_w 2247396405320340620
      // 78f: lload 1
      // 790: lxor
      // 791: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 796: sipush 8837
      // 799: ldc2_w 7467350242041846144
      // 79c: lload 1
      // 79d: lxor
      // 79e: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a3: iastore
      // 7a4: dup
      // 7a5: sipush 6803
      // 7a8: ldc2_w 1917444671157985714
      // 7ab: lload 1
      // 7ac: lxor
      // 7ad: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b2: sipush 16306
      // 7b5: ldc2_w 4482668244815725701
      // 7b8: lload 1
      // 7b9: lxor
      // 7ba: invokedynamic t (IJ)I bsm=a/h6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7bf: iastore
      // 7c0: ldc2_w 7234650883276087516
      // 7c3: lload 1
      // 7c4: invokedynamic Ù (Ljava/lang/Object;JJ)La/N9; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c9: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 7cc: putfield a/h6.g La/AQ;
      // 7cf: istore 3
      // 7d0: aload 0
      // 7d1: new a/AC
      // 7d4: dup
      // 7d5: aload 0
      // 7d6: bipush 0
      // 7d7: bipush 1
      // 7d8: invokespecial a/AC.<init> (La/xr;ZZ)V
      // 7db: putfield a/h6.A La/AC;
      // 7de: aload 0
      // 7df: ldc2_w 7239746957098215591
      // 7e2: lload 1
      // 7e3: invokedynamic Ù (JJ)La/aZ; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: putfield a/h6.E La/aZ;
      // 7eb: aload 0
      // 7ec: getfield a/h6.a La/bN;
      // 7ef: aload 0
      // 7f0: getfield a/h6.v La/ri;
      // 7f3: dup
      // 7f4: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 7f7: pop
      // 7f8: invokedynamic get (La/ri;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // 7fd: ldc2_w 7233206212030229982
      // 800: lload 1
      // 801: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 806: pop
      // 807: iload 3
      // 808: ifne 83c
      // 80b: ldc2_w 7239835949316034682
      // 80e: lload 1
      // 80f: invokedynamic Ù (JJ)Z bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 814: ifeq 832
      // 817: goto 824
      // 81a: ldc2_w 7241500519725368501
      // 81d: lload 1
      // 81e: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 823: athrow
      // 824: bipush 0
      // 825: goto 833
      // 828: ldc2_w 7241500519725368501
      // 82b: lload 1
      // 82c: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 831: athrow
      // 832: bipush 1
      // 833: ldc2_w 7233189380419928176
      // 836: lload 1
      // 837: invokedynamic Ù (ZJJ)V bsm=a/h6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83c: return
      // try (890 -> 921): 922 a/Pl
      // try (917 -> 928): 928 a/Pl
   }

   @Override
   public native void W();

   @EventHandler
   public native void E(Yr var1);

   @EventHandler
   public native void V(Yh var1);

   @EventHandler
   public native void s(Y4 var1);

   @EventHandler
   public native void r(Y5 var1);

   private native float b(Object[] var1);

   private native boolean N(Object[] var1);

   private native boolean W(Object[] var1);

   private native void M(Object[] var1);

   private native void Q(Object[] var1);

   private native void X(Object[] var1);

   private native void t(Object[] var1);

   @Generated
   public native bE x();

   @Generated
   public native bZ K();

   @Generated
   public native ri V();

   @Generated
   public native ri E();

   @Generated
   public native bN R();

   @Generated
   public native R4 g();

   @Generated
   public native AQ o();

   @Generated
   public native AC C();

   @Generated
   public native aZ F();

   @Generated
   public native boolean J();

   @Generated
   public native zD K();

   static {
      Loader.initClass(h6.class);
      _6059c1d30fa5c1fbd3eed8bbce049aaf();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _6059c1d30fa5c1fbd3eed8bbce049aaf();
}
