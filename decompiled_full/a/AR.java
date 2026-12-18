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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;

public class AR extends AU {
   private final BooleanSupplier a;
   private final bZ N;
   private final ri t;
   private final ri R;
   private final BT v;
   private final BT Y;
   private final AG s;
   private boolean G;
   private static int[] T;
   private static final long d = odd.eE(MethodHandles.lookup().lookupClass());
   private static final long[] i;
   private static final ConcurrentMap q;
   private static final Map w = new HashMap(13);
   private static final Object[] x = new Object[13];
   private static final String[] z = new String[13];

   public AR(xr var1) {
      this(var1, () -> true);
   }

   public AR(xr param1, BooleanSupplier param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/AR.d J
      // 003: ldc2_w 46494577318847
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: aload 1
      // 00a: bipush 5
      // 00b: newarray 10
      // 00d: dup
      // 00e: bipush 0
      // 00f: sipush 15272
      // 012: ldc2_w 2395508239355665410
      // 015: lload 3
      // 016: lxor
      // 017: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c: iastore
      // 01d: dup
      // 01e: bipush 1
      // 01f: sipush 716
      // 022: ldc2_w 2421559282475263338
      // 025: lload 3
      // 026: lxor
      // 027: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: iastore
      // 02d: dup
      // 02e: bipush 2
      // 02f: sipush 14749
      // 032: ldc2_w 2728423681426644540
      // 035: lload 3
      // 036: lxor
      // 037: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: iastore
      // 03d: dup
      // 03e: bipush 3
      // 03f: sipush 14749
      // 042: ldc2_w 2728423681426644540
      // 045: lload 3
      // 046: lxor
      // 047: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: iastore
      // 04d: dup
      // 04e: bipush 4
      // 04f: sipush 25385
      // 052: ldc2_w 3185006178742043786
      // 055: lload 3
      // 056: lxor
      // 057: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: iastore
      // 05d: invokestatic a/N9.N ([I)La/N9;
      // 060: invokespecial a/AU.<init> (La/xr;La/N9;)V
      // 063: ldc2_w -4188454218951646932
      // 066: lload 3
      // 067: invokedynamic ð (JJ)[I bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: aload 0
      // 06d: sipush 908
      // 070: ldc2_w 1935681994462487607
      // 073: lload 3
      // 074: lxor
      // 075: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: putfield a/AR.G Z
      // 07d: aload 0
      // 07e: aload 2
      // 07f: putfield a/AR.a Ljava/util/function/BooleanSupplier;
      // 082: aload 0
      // 083: bipush 1
      // 084: invokevirtual a/AR.P (Z)La/AU;
      // 087: pop
      // 088: aload 0
      // 089: new a/bZ
      // 08c: dup
      // 08d: sipush 4774
      // 090: ldc2_w 3107519625935418650
      // 093: lload 3
      // 094: lxor
      // 095: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: newarray 10
      // 09c: dup
      // 09d: bipush 0
      // 09e: sipush 15272
      // 0a1: ldc2_w 2395508239355665410
      // 0a4: lload 3
      // 0a5: lxor
      // 0a6: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: iastore
      // 0ac: dup
      // 0ad: bipush 1
      // 0ae: sipush 716
      // 0b1: ldc2_w 2421559282475263338
      // 0b4: lload 3
      // 0b5: lxor
      // 0b6: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: iastore
      // 0bc: dup
      // 0bd: bipush 2
      // 0be: sipush 14749
      // 0c1: ldc2_w 2728423681426644540
      // 0c4: lload 3
      // 0c5: lxor
      // 0c6: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: iastore
      // 0cc: dup
      // 0cd: bipush 3
      // 0ce: sipush 14749
      // 0d1: ldc2_w 2728423681426644540
      // 0d4: lload 3
      // 0d5: lxor
      // 0d6: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: iastore
      // 0dc: dup
      // 0dd: bipush 4
      // 0de: sipush 25385
      // 0e1: ldc2_w 3185006178742043786
      // 0e4: lload 3
      // 0e5: lxor
      // 0e6: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: iastore
      // 0ec: dup
      // 0ed: bipush 5
      // 0ee: sipush 30133
      // 0f1: ldc2_w 1320682602928443931
      // 0f4: lload 3
      // 0f5: lxor
      // 0f6: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: iastore
      // 0fc: dup
      // 0fd: sipush 20145
      // 100: ldc2_w 7708365954545133843
      // 103: lload 3
      // 104: lxor
      // 105: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: sipush 24769
      // 10d: ldc2_w 3944332965231363963
      // 110: lload 3
      // 111: lxor
      // 112: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: iastore
      // 118: dup
      // 119: sipush 24368
      // 11c: ldc2_w 1616000098824501390
      // 11f: lload 3
      // 120: lxor
      // 121: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: sipush 14749
      // 129: ldc2_w 2728423681426644540
      // 12c: lload 3
      // 12d: lxor
      // 12e: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: iastore
      // 134: dup
      // 135: sipush 13817
      // 138: ldc2_w 5734928944408023616
      // 13b: lload 3
      // 13c: lxor
      // 13d: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: sipush 14380
      // 145: ldc2_w 2014443377066532736
      // 148: lload 3
      // 149: lxor
      // 14a: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: iastore
      // 150: dup
      // 151: sipush 31090
      // 154: ldc2_w 8204085465982770906
      // 157: lload 3
      // 158: lxor
      // 159: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: sipush 2967
      // 161: ldc2_w 6581815778377657386
      // 164: lload 3
      // 165: lxor
      // 166: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: iastore
      // 16c: invokestatic a/N9.N ([I)La/N9;
      // 16f: invokespecial a/bZ.<init> (La/N9;)V
      // 172: putfield a/AR.N La/bZ;
      // 175: astore 5
      // 177: aload 0
      // 178: new a/ri
      // 17b: dup
      // 17c: aload 0
      // 17d: getfield a/AR.N La/bZ;
      // 180: sipush 24368
      // 183: ldc2_w 1616000098824501390
      // 186: lload 3
      // 187: lxor
      // 188: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: newarray 10
      // 18f: dup
      // 190: bipush 0
      // 191: sipush 25719
      // 194: ldc2_w 5077070040379556819
      // 197: lload 3
      // 198: lxor
      // 199: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: iastore
      // 19f: dup
      // 1a0: bipush 1
      // 1a1: sipush 2967
      // 1a4: ldc2_w 6581815778377657386
      // 1a7: lload 3
      // 1a8: lxor
      // 1a9: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: iastore
      // 1af: dup
      // 1b0: bipush 2
      // 1b1: sipush 3186
      // 1b4: ldc2_w 8007076754411383771
      // 1b7: lload 3
      // 1b8: lxor
      // 1b9: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: iastore
      // 1bf: dup
      // 1c0: bipush 3
      // 1c1: sipush 26349
      // 1c4: ldc2_w 3918377585932796230
      // 1c7: lload 3
      // 1c8: lxor
      // 1c9: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: iastore
      // 1cf: dup
      // 1d0: bipush 4
      // 1d1: sipush 31753
      // 1d4: ldc2_w 6851590752550394806
      // 1d7: lload 3
      // 1d8: lxor
      // 1d9: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: iastore
      // 1df: dup
      // 1e0: bipush 5
      // 1e1: sipush 4154
      // 1e4: ldc2_w 914366432873805722
      // 1e7: lload 3
      // 1e8: lxor
      // 1e9: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: iastore
      // 1ef: dup
      // 1f0: sipush 20145
      // 1f3: ldc2_w 7708365954545133843
      // 1f6: lload 3
      // 1f7: lxor
      // 1f8: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: sipush 2967
      // 200: ldc2_w 6581815778377657386
      // 203: lload 3
      // 204: lxor
      // 205: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: iastore
      // 20b: invokestatic a/N9.N ([I)La/N9;
      // 20e: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 211: putfield a/AR.t La/ri;
      // 214: aload 0
      // 215: new a/ri
      // 218: dup
      // 219: aload 0
      // 21a: getfield a/AR.N La/bZ;
      // 21d: sipush 20145
      // 220: ldc2_w 7708365954545133843
      // 223: lload 3
      // 224: lxor
      // 225: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: newarray 10
      // 22c: dup
      // 22d: bipush 0
      // 22e: sipush 21719
      // 231: ldc2_w 5751926632028156783
      // 234: lload 3
      // 235: lxor
      // 236: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: iastore
      // 23c: dup
      // 23d: bipush 1
      // 23e: sipush 11781
      // 241: ldc2_w 5430082713756191144
      // 244: lload 3
      // 245: lxor
      // 246: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: iastore
      // 24c: dup
      // 24d: bipush 2
      // 24e: sipush 22400
      // 251: ldc2_w 1350860796303814693
      // 254: lload 3
      // 255: lxor
      // 256: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: iastore
      // 25c: dup
      // 25d: bipush 3
      // 25e: sipush 14380
      // 261: ldc2_w 2014443377066532736
      // 264: lload 3
      // 265: lxor
      // 266: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: iastore
      // 26c: dup
      // 26d: bipush 4
      // 26e: sipush 2967
      // 271: ldc2_w 6581815778377657386
      // 274: lload 3
      // 275: lxor
      // 276: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: iastore
      // 27c: dup
      // 27d: bipush 5
      // 27e: sipush 4154
      // 281: ldc2_w 914366432873805722
      // 284: lload 3
      // 285: lxor
      // 286: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: iastore
      // 28c: invokestatic a/N9.N ([I)La/N9;
      // 28f: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 292: putfield a/AR.R La/ri;
      // 295: aload 0
      // 296: new a/BT
      // 299: dup
      // 29a: bipush 1
      // 29b: invokespecial a/BT.<init> (Z)V
      // 29e: putfield a/AR.v La/BT;
      // 2a1: aload 0
      // 2a2: new a/BT
      // 2a5: dup
      // 2a6: bipush 0
      // 2a7: invokespecial a/BT.<init> (Z)V
      // 2aa: putfield a/AR.Y La/BT;
      // 2ad: aload 0
      // 2ae: new a/AG
      // 2b1: dup
      // 2b2: sipush 21999
      // 2b5: ldc2_w 3573787626374312512
      // 2b8: lload 3
      // 2b9: lxor
      // 2ba: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: newarray 10
      // 2c1: dup
      // 2c2: bipush 0
      // 2c3: sipush 15272
      // 2c6: ldc2_w 2395508239355665410
      // 2c9: lload 3
      // 2ca: lxor
      // 2cb: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: iastore
      // 2d1: dup
      // 2d2: bipush 1
      // 2d3: sipush 716
      // 2d6: ldc2_w 2421559282475263338
      // 2d9: lload 3
      // 2da: lxor
      // 2db: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: iastore
      // 2e1: dup
      // 2e2: bipush 2
      // 2e3: sipush 14749
      // 2e6: ldc2_w 2728423681426644540
      // 2e9: lload 3
      // 2ea: lxor
      // 2eb: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: iastore
      // 2f1: dup
      // 2f2: bipush 3
      // 2f3: sipush 14749
      // 2f6: ldc2_w 2728423681426644540
      // 2f9: lload 3
      // 2fa: lxor
      // 2fb: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: iastore
      // 301: dup
      // 302: bipush 4
      // 303: sipush 25385
      // 306: ldc2_w 3185006178742043786
      // 309: lload 3
      // 30a: lxor
      // 30b: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: iastore
      // 311: dup
      // 312: bipush 5
      // 313: sipush 30133
      // 316: ldc2_w 1320682602928443931
      // 319: lload 3
      // 31a: lxor
      // 31b: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: iastore
      // 321: dup
      // 322: sipush 20145
      // 325: ldc2_w 7708365954545133843
      // 328: lload 3
      // 329: lxor
      // 32a: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: sipush 2635
      // 332: ldc2_w 3976534705933020667
      // 335: lload 3
      // 336: lxor
      // 337: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: iastore
      // 33d: dup
      // 33e: sipush 24368
      // 341: ldc2_w 1616000098824501390
      // 344: lload 3
      // 345: lxor
      // 346: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: sipush 14749
      // 34e: ldc2_w 2728423681426644540
      // 351: lload 3
      // 352: lxor
      // 353: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: iastore
      // 359: dup
      // 35a: sipush 13817
      // 35d: ldc2_w 5734928944408023616
      // 360: lload 3
      // 361: lxor
      // 362: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: sipush 716
      // 36a: ldc2_w 2421559282475263338
      // 36d: lload 3
      // 36e: lxor
      // 36f: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: iastore
      // 375: dup
      // 376: sipush 31090
      // 379: ldc2_w 8204085465982770906
      // 37c: lload 3
      // 37d: lxor
      // 37e: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: sipush 14749
      // 386: ldc2_w 2728423681426644540
      // 389: lload 3
      // 38a: lxor
      // 38b: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: iastore
      // 391: dup
      // 392: sipush 4774
      // 395: ldc2_w 3107519625935418650
      // 398: lload 3
      // 399: lxor
      // 39a: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: sipush 4154
      // 3a2: ldc2_w 914366432873805722
      // 3a5: lload 3
      // 3a6: lxor
      // 3a7: invokedynamic a (IJ)I bsm=a/AR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: iastore
      // 3ad: invokestatic a/N9.N ([I)La/N9;
      // 3b0: invokespecial a/AG.<init> (La/N9;)V
      // 3b3: invokestatic a/_P.y ()La/Wf;
      // 3b6: invokevirtual a/Wf.e ()La/pd;
      // 3b9: invokevirtual a/pd.z ()La/pD;
      // 3bc: invokevirtual a/AG.Y (La/pD;)La/AG;
      // 3bf: putfield a/AR.s La/AG;
      // 3c2: aload 0
      // 3c3: bipush 1
      // 3c4: anewarray 198
      // 3c7: dup
      // 3c8: bipush 0
      // 3c9: aload 0
      // 3ca: getfield a/AR.s La/AG;
      // 3cd: aastore
      // 3ce: invokevirtual a/AR.u ([La/AY;)La/AI;
      // 3d1: pop
      // 3d2: aload 0
      // 3d3: bipush 1
      // 3d4: anewarray 198
      // 3d7: dup
      // 3d8: bipush 0
      // 3d9: aload 0
      // 3da: getfield a/AR.N La/bZ;
      // 3dd: aastore
      // 3de: invokevirtual a/AR.u ([La/AY;)La/AI;
      // 3e1: pop
      // 3e2: aload 0
      // 3e3: aload 0
      // 3e4: getfield a/AR.v La/BT;
      // 3e7: invokevirtual a/BT.U ()[La/AY;
      // 3ea: invokevirtual a/AR.u ([La/AY;)La/AI;
      // 3ed: pop
      // 3ee: aload 0
      // 3ef: aload 0
      // 3f0: getfield a/AR.Y La/BT;
      // 3f3: invokevirtual a/BT.U ()[La/AY;
      // 3f6: invokevirtual a/AR.u ([La/AY;)La/AI;
      // 3f9: pop
      // 3fa: aload 0
      // 3fb: getfield a/AR.s La/AG;
      // 3fe: aload 0
      // 3ff: invokedynamic get (La/AR;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/AU.F ()Z, ()Ljava/lang/Boolean; ]
      // 404: invokevirtual a/AG.P (Ljava/util/function/Supplier;)La/AY;
      // 407: pop
      // 408: aload 0
      // 409: getfield a/AR.N La/bZ;
      // 40c: aload 0
      // 40d: invokedynamic get (La/AR;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/AR.i ()Z, ()Ljava/lang/Boolean; ]
      // 412: invokevirtual a/bZ.P (Ljava/util/function/Supplier;)La/AY;
      // 415: pop
      // 416: aload 0
      // 417: getfield a/AR.v La/BT;
      // 41a: aload 0
      // 41b: invokedynamic get (La/AR;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/AR.H ()Z, ()Ljava/lang/Boolean; ]
      // 420: invokevirtual a/BT.x (Ljava/util/function/Supplier;)V
      // 423: aload 0
      // 424: getfield a/AR.Y La/BT;
      // 427: aload 0
      // 428: invokedynamic get (La/AR;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/AR.D ()Z, ()Ljava/lang/Boolean; ]
      // 42d: invokevirtual a/BT.x (Ljava/util/function/Supplier;)V
      // 430: aload 5
      // 432: ifnull 466
      // 435: ldc2_w -4188579806251870337
      // 438: lload 3
      // 439: invokedynamic ð (JJ)Z bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: ifeq 45c
      // 441: goto 44e
      // 444: ldc2_w -4188859307986056019
      // 447: lload 3
      // 448: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: athrow
      // 44e: bipush 0
      // 44f: goto 45d
      // 452: ldc2_w -4188859307986056019
      // 455: lload 3
      // 456: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: athrow
      // 45c: bipush 1
      // 45d: ldc2_w -4188539222802820421
      // 460: lload 3
      // 461: invokedynamic ð (ZJJ)V bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: return
      // try (176 -> 508): 509 a/Pl
      // try (504 -> 515): 515 a/Pl
   }

   public AR W() {
      this.V(this.s);
      return this;
   }

   public AR L() {
      long var1 = d ^ 68935110683425L;
      this.G = (boolean)c<"a">(4643, 2636451754525541658L ^ var1);
      return this;
   }

   public pD j(pD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AR.d J
      // 03: ldc2_w 118351760383209
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4428763571760421254
      // 0b: lload 2
      // 0c: invokedynamic ð (JJ)[I bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 42
      // 19: invokevirtual a/AR.H ()Ljava/util/List;
      // 1c: aload 0
      // 1d: getfield a/AR.s La/AG;
      // 20: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 25: ifne 41
      // 28: goto 35
      // 2b: ldc2_w -4429167854549070853
      // 2e: lload 2
      // 2f: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 1
      // 36: areturn
      // 37: ldc2_w -4429167854549070853
      // 3a: lload 2
      // 3b: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: getfield a/AR.s La/AG;
      // 45: invokevirtual a/AG.C ()La/pD;
      // 48: areturn
      // try (8 -> 16): 17 a/Pl
      // try (11 -> 23): 23 a/Pl
   }

   public boolean i() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AR.d J
      // 03: ldc2_w 4713320594564
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6709042843498199529
      // 0b: lload 1
      // 0c: invokedynamic ð (JJ)[I bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: invokevirtual a/AR.F ()Z
      // 1a: ifeq 7d
      // 1d: goto 2a
      // 20: ldc2_w -6708955352128787562
      // 23: lload 1
      // 24: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -6708955352128787562
      // 31: lload 1
      // 32: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 3
      // 39: ifnonnull 5d
      // 3c: getfield a/AR.G Z
      // 3f: ifeq 7d
      // 42: goto 4f
      // 45: ldc2_w -6708955352128787562
      // 48: lload 1
      // 49: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: goto 5d
      // 53: ldc2_w -6708955352128787562
      // 56: lload 1
      // 57: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: getfield a/AR.a Ljava/util/function/BooleanSupplier;
      // 60: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 65: aload 3
      // 66: ifnonnull 7a
      // 69: ifeq 7d
      // 6c: goto 79
      // 6f: ldc2_w -6708955352128787562
      // 72: lload 1
      // 73: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: bipush 1
      // 7a: goto 7e
      // 7d: bipush 0
      // 7e: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 28): 29 a/Pl
      // try (26 -> 34): 35 a/Pl
      // try (39 -> 44): 45 a/Pl
   }

   public boolean H() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AR.d J
      // 03: ldc2_w 39502505681888
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4791664318960313997
      // 0b: lload 1
      // 0c: invokedynamic ð (JJ)[I bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: invokevirtual a/AR.F ()Z
      // 1a: ifeq a5
      // 1d: goto 2a
      // 20: ldc2_w -4791505634212875022
      // 23: lload 1
      // 24: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -4791505634212875022
      // 31: lload 1
      // 32: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 3
      // 39: ifnonnull 5d
      // 3c: getfield a/AR.G Z
      // 3f: ifeq a5
      // 42: goto 4f
      // 45: ldc2_w -4791505634212875022
      // 48: lload 1
      // 49: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: goto 5d
      // 53: ldc2_w -4791505634212875022
      // 56: lload 1
      // 57: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: getfield a/AR.a Ljava/util/function/BooleanSupplier;
      // 60: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 65: aload 3
      // 66: ifnonnull a2
      // 69: ifeq a1
      // 6c: goto 79
      // 6f: ldc2_w -4791505634212875022
      // 72: lload 1
      // 73: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 0
      // 7a: getfield a/AR.R La/ri;
      // 7d: invokevirtual a/ri.P ()Z
      // 80: aload 3
      // 81: ifnonnull a2
      // 84: goto 91
      // 87: ldc2_w -4791505634212875022
      // 8a: lload 1
      // 8b: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: ifeq a5
      // 94: goto a1
      // 97: ldc2_w -4791505634212875022
      // 9a: lload 1
      // 9b: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: bipush 1
      // a2: goto a6
      // a5: bipush 0
      // a6: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 28): 29 a/Pl
      // try (26 -> 34): 35 a/Pl
      // try (39 -> 44): 45 a/Pl
      // try (43 -> 54): 55 a/Pl
      // try (49 -> 60): 61 a/Pl
   }

   public boolean D() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AR.d J
      // 03: ldc2_w 97441942061633
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2584523291809892142
      // 0b: lload 1
      // 0c: invokedynamic ð (JJ)[I bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: invokevirtual a/AR.F ()Z
      // 1a: ifeq 53
      // 1d: goto 2a
      // 20: ldc2_w -2584964545676896941
      // 23: lload 1
      // 24: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -2584964545676896941
      // 31: lload 1
      // 32: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: invokevirtual a/AR.H ()Z
      // 3b: aload 3
      // 3c: ifnonnull 50
      // 3f: ifne 53
      // 42: goto 4f
      // 45: ldc2_w -2584964545676896941
      // 48: lload 1
      // 49: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/AR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: bipush 1
      // 50: goto 54
      // 53: bipush 0
      // 54: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 28): 29 a/Pl
   }

   public float l(float var1) {
      return var1 * this.Y.j().O();
   }

   public float Q() {
      return this.Y.R().O();
   }

   public float w() {
      return this.Q() / 100.0F;
   }

   @Generated
   public BooleanSupplier t() {
      return this.a;
   }

   @Generated
   public bZ N() {
      return this.N;
   }

   @Generated
   public ri D() {
      return this.t;
   }

   @Generated
   public ri w() {
      return this.R;
   }

   @Generated
   public BT G() {
      return this.v;
   }

   @Generated
   public BT O() {
      return this.Y;
   }

   @Generated
   public AG C() {
      return this.s;
   }

   @Generated
   public boolean v() {
      return this.G;
   }

   public static void E(int[] var0) {
      T = var0;
   }

   public static int[] a() {
      return T;
   }

   static {
      long var11 = d ^ 67362459902673L;
      e();
      d<"ð">(null, 8985239103888236996L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[25];
      int var3 = 0;
      String var4 = "Rd{aË\u0018\u0014\u009c\u0017sÄÞÊuÁ`\u0015\u007f§âÒé5$â0È¸ö\u001eèô\u0098âG\u007f\u001cÚ\u0091k)Íã\u0080Î\u00ad®\"Ï\u0098/ë\u0018\u0003A\u0015\u008aÉ\nÀ\u0082÷Õ¾\"à\u0019µÀZ¸½h°Á\fË\n\u001e¦vmïÆ¦\u0096\u001f\u008dò\u001dës\r\u0080ñY\u0086öñjýC¸Úi\u007f±6O\u009d\u0099uP³5+)\u0014\u0013ìñpÞGË2z\u0096q\u001a\u0086,\u0003q·¶\u00056\u009f\u0018(æE\u000b\u0015×\u000fÃs3\u0089kÔ\u0010\u0007\u009a\u0096ý%\\\u0000¤\u0012\u009c\u0006s\u0098qÚ¶¬\u008dfäÌ\u009eéúÞ;2]\u0019Ð";
      int var5 = "Rd{aË\u0018\u0014\u009c\u0017sÄÞÊuÁ`\u0015\u007f§âÒé5$â0È¸ö\u001eèô\u0098âG\u007f\u001cÚ\u0091k)Íã\u0080Î\u00ad®\"Ï\u0098/ë\u0018\u0003A\u0015\u008aÉ\nÀ\u0082÷Õ¾\"à\u0019µÀZ¸½h°Á\fË\n\u001e¦vmïÆ¦\u0096\u001f\u008dò\u001dës\r\u0080ñY\u0086öñjýC¸Úi\u007f±6O\u009d\u0099uP³5+)\u0014\u0013ìñpÞGË2z\u0096q\u001a\u0086,\u0003q·¶\u00056\u009f\u0018(æE\u000b\u0015×\u000fÃs3\u0089kÔ\u0010\u0007\u009a\u0096ý%\\\u0000¤\u0012\u009c\u0006s\u0098qÚ¶¬\u008dfäÌ\u009eéúÞ;2]\u0019Ð"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     i = var6;
                     q = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "Pk'¸\u0010dÔoó[xcwwE[";
                  var5 = "Pk'¸\u0010dÔoó[xcwwE[".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8821;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = q.get(var14);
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
      long var5 = i[var3];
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
      Object[] var9 = (Object[])w.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            w.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/AR", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = q.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (z[var4] != null) {
         return var4;
      }

      Object var5 = x[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 59;
         case 1 -> 53;
         case 2 -> 31;
         case 3 -> 51;
         case 4 -> 5;
         case 5 -> 39;
         case 6 -> 44;
         case 7 -> 28;
         case 8 -> 26;
         case 9 -> 48;
         case 10 -> 2;
         case 11 -> 4;
         case 12 -> 17;
         case 13 -> 30;
         case 14 -> 16;
         case 15 -> 0;
         case 16 -> 45;
         case 17 -> 54;
         case 18 -> 24;
         case 19 -> 7;
         case 20 -> 50;
         case 21 -> 10;
         case 22 -> 20;
         case 23 -> 62;
         case 24 -> 46;
         case 25 -> 57;
         case 26 -> 12;
         case 27 -> 35;
         case 28 -> 36;
         case 29 -> 34;
         case 30 -> 47;
         case 31 -> 8;
         case 32 -> 11;
         case 33 -> 23;
         case 34 -> 18;
         case 35 -> 15;
         case 36 -> 32;
         case 37 -> 58;
         case 38 -> 22;
         case 39 -> 1;
         case 40 -> 3;
         case 41 -> 6;
         case 42 -> 33;
         case 43 -> 60;
         case 44 -> 27;
         case 45 -> 43;
         case 46 -> 14;
         case 47 -> 9;
         case 48 -> 52;
         case 49 -> 40;
         case 50 -> 42;
         case 51 -> 29;
         case 52 -> 13;
         case 53 -> 41;
         case 54 -> 37;
         case 55 -> 19;
         case 56 -> 38;
         case 57 -> 21;
         case 58 -> 49;
         case 59 -> 63;
         case 60 -> 25;
         case 61 -> 61;
         case 62 -> 55;
         default -> 56;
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

      z[var4] = new String(var13);
      return var4;
   }

   private static void e() {
      x[0] = "5lCf";
      x[1] = "|5";
      x[2] = "\r|2\u0003";
      x[3] = "S\u007fbk";
      x[4] = boolean.class;
      z[4] = "java/lang/Boolean";
      x[5] = void.class;
      z[5] = "java/lang/Void";
      x[6] = "\u0001 ";
      x[7] = "\u00156`k?\\\u001e9q$^R\u00152u~";
      x[8] = "{\u0002D%Gt<\u0017Ju)_AU[r\u0015vp\n\u0019 \u0011\u0016";
      x[9] = "\u000e\u000fM\r\u001a^I\u001aC]tD4XRZH\\\u0005\u0007\u0010\bL<\u000f\u001aX\u001aOE\u000b_LYt";
      x[10] = "]\":_ G\u0001x*8)x\u0007c5_>\u0004At8V@";
      x[11] = "sJ\u0005%\u0013\u000f/\u0010\u0015B>0)\u000b\n%\rLo\u001c\u0007,s\u000bm\u0002\u0003y\n\u000f(\u0016@B";
      x[12] = "\u0010/Y\\f[LuI;odOu\u001eX}\u0003\u0017,I\u0006\u0006]\u0015,G@a\u0005L{\u0019;";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = x[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(z[var4], false, AR.class.getClassLoader());
            x[var4] = var5;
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
      Object var5 = x[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = z[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            x[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  x[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(510612629475133L, 0L);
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
      Object var5 = x[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = z[var4];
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
            x[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(510612629475133L, 0L);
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
                  x[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(510612629475133L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 226 && var8 != 'W' && var8 != 230 && var8 != 193) {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)x[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 240) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)x[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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
         throw new RuntimeException("a/AR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
