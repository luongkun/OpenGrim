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
import java.util.Iterator;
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

public class UT extends UI<dN> {
   private static final int B;
   private final bN p;
   private final bu J;
   private final rR G;
   private final rR i;
   private final rR I;
   private final aZ H;
   private final ze j;
   private final sb W;
   private static final long b = odd.nH(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap k;
   private static final Map q;
   private static final long r;
   private static final Object[] s = new Object[12];
   private static final String[] t = new String[12];

   public UT() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UT.b J
      // 003: ldc2_w 72805983071027
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -3520985471981827648
      // 00b: lload 1
      // 00c: invokedynamic ê (JJ)[La/AY; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: sipush 12896
      // 015: ldc2_w 1521563765024232716
      // 018: lload 1
      // 019: lxor
      // 01a: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: getstatic a/De.Na La/De;
      // 022: sipush 30261
      // 025: ldc2_w 43410364512997385
      // 028: lload 1
      // 029: lxor
      // 02a: invokedynamic e (IJ)Ljava/lang/String; bsm=a/UT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: invokedynamic t ()La/ym; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/Uj;I)Ljava/lang/Object;, a/dN.<init> (La/Uj;I)V, (La/Uj;I)La/dN; ]
      // 034: invokespecial a/UI.<init> (ILa/De;Ljava/lang/String;La/ym;)V
      // 037: astore 3
      // 038: aload 0
      // 039: new a/bN
      // 03c: dup
      // 03d: aload 0
      // 03e: bipush 5
      // 03f: newarray 10
      // 041: dup
      // 042: bipush 0
      // 043: sipush 19754
      // 046: ldc2_w 1979615333983808083
      // 049: lload 1
      // 04a: lxor
      // 04b: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: iastore
      // 051: dup
      // 052: bipush 1
      // 053: sipush 24957
      // 056: ldc2_w 9032508577202161176
      // 059: lload 1
      // 05a: lxor
      // 05b: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: iastore
      // 061: dup
      // 062: bipush 2
      // 063: sipush 15955
      // 066: ldc2_w 2003411916665919782
      // 069: lload 1
      // 06a: lxor
      // 06b: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: iastore
      // 071: dup
      // 072: bipush 3
      // 073: sipush 2376
      // 076: ldc2_w 2972250706432405024
      // 079: lload 1
      // 07a: lxor
      // 07b: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: iastore
      // 081: dup
      // 082: bipush 4
      // 083: sipush 12514
      // 086: ldc2_w 7806516398730712963
      // 089: lload 1
      // 08a: lxor
      // 08b: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: iastore
      // 091: invokestatic a/N9.N ([I)La/N9;
      // 094: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 097: dconst_1
      // 098: invokevirtual a/bN.N (D)La/bN;
      // 09b: ldc2_w 16.0
      // 09e: invokevirtual a/bN.j (D)La/bN;
      // 0a1: ldc2_w 256.0
      // 0a4: invokevirtual a/bN.B (D)La/bN;
      // 0a7: ldc2_w 64.0
      // 0aa: invokevirtual a/bN.F (D)La/bN;
      // 0ad: sipush 13322
      // 0b0: ldc2_w 6129209065588970036
      // 0b3: lload 1
      // 0b4: lxor
      // 0b5: invokedynamic e (IJ)Ljava/lang/String; bsm=a/UT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: invokevirtual a/bN.P (Ljava/lang/String;)La/bN;
      // 0bd: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/UT.lambda$new$0 ()Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 0c2: invokevirtual a/bN.P (Ljava/util/function/Supplier;)La/AY;
      // 0c5: checkcast a/bN
      // 0c8: putfield a/UT.p La/bN;
      // 0cb: aload 0
      // 0cc: new a/bu
      // 0cf: dup
      // 0d0: aload 0
      // 0d1: bipush 4
      // 0d2: newarray 10
      // 0d4: dup
      // 0d5: bipush 0
      // 0d6: sipush 21323
      // 0d9: ldc2_w 2102896320077263935
      // 0dc: lload 1
      // 0dd: lxor
      // 0de: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: iastore
      // 0e4: dup
      // 0e5: bipush 1
      // 0e6: sipush 14728
      // 0e9: ldc2_w 8218644342249692903
      // 0ec: lload 1
      // 0ed: lxor
      // 0ee: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: iastore
      // 0f4: dup
      // 0f5: bipush 2
      // 0f6: sipush 25528
      // 0f9: ldc2_w 3874929642803250378
      // 0fc: lload 1
      // 0fd: lxor
      // 0fe: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: iastore
      // 104: dup
      // 105: bipush 3
      // 106: sipush 1696
      // 109: ldc2_w 4602660035664945602
      // 10c: lload 1
      // 10d: lxor
      // 10e: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: iastore
      // 114: invokestatic a/N9.N ([I)La/N9;
      // 117: invokespecial a/bu.<init> (La/xr;La/N9;)V
      // 11a: putfield a/UT.J La/bu;
      // 11d: aload 0
      // 11e: new a/rR
      // 121: dup
      // 122: aload 0
      // 123: getfield a/UT.J La/bu;
      // 126: sipush 7098
      // 129: ldc2_w 2264626293335571678
      // 12c: lload 1
      // 12d: lxor
      // 12e: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: newarray 10
      // 135: dup
      // 136: bipush 0
      // 137: sipush 8237
      // 13a: ldc2_w 913898607193556807
      // 13d: lload 1
      // 13e: lxor
      // 13f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: iastore
      // 145: dup
      // 146: bipush 1
      // 147: sipush 24957
      // 14a: ldc2_w 9032508577202161176
      // 14d: lload 1
      // 14e: lxor
      // 14f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: iastore
      // 155: dup
      // 156: bipush 2
      // 157: sipush 26310
      // 15a: ldc2_w 5484895144987607469
      // 15d: lload 1
      // 15e: lxor
      // 15f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: iastore
      // 165: dup
      // 166: bipush 3
      // 167: sipush 12514
      // 16a: ldc2_w 7806516398730712963
      // 16d: lload 1
      // 16e: lxor
      // 16f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: iastore
      // 175: dup
      // 176: bipush 4
      // 177: sipush 27681
      // 17a: ldc2_w 7441857794099759953
      // 17d: lload 1
      // 17e: lxor
      // 17f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: iastore
      // 185: dup
      // 186: bipush 5
      // 187: sipush 6508
      // 18a: ldc2_w 2371519666189483535
      // 18d: lload 1
      // 18e: lxor
      // 18f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: iastore
      // 195: dup
      // 196: sipush 27254
      // 199: ldc2_w 3990169415690472705
      // 19c: lload 1
      // 19d: lxor
      // 19e: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: sipush 28463
      // 1a6: ldc2_w 5472167142413191248
      // 1a9: lload 1
      // 1aa: lxor
      // 1ab: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: iastore
      // 1b1: dup
      // 1b2: sipush 4978
      // 1b5: ldc2_w 4545283347393721365
      // 1b8: lload 1
      // 1b9: lxor
      // 1ba: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: sipush 15955
      // 1c2: ldc2_w 2003411916665919782
      // 1c5: lload 1
      // 1c6: lxor
      // 1c7: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: iastore
      // 1cd: dup
      // 1ce: sipush 1502
      // 1d1: ldc2_w 8738756309708317367
      // 1d4: lload 1
      // 1d5: lxor
      // 1d6: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: sipush 8860
      // 1de: ldc2_w 3742688724061619693
      // 1e1: lload 1
      // 1e2: lxor
      // 1e3: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: iastore
      // 1e9: dup
      // 1ea: sipush 22889
      // 1ed: ldc2_w 8403939415828430351
      // 1f0: lload 1
      // 1f1: lxor
      // 1f2: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: sipush 12514
      // 1fa: ldc2_w 7806516398730712963
      // 1fd: lload 1
      // 1fe: lxor
      // 1ff: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: iastore
      // 205: dup
      // 206: sipush 13125
      // 209: ldc2_w 1648979799660074035
      // 20c: lload 1
      // 20d: lxor
      // 20e: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: sipush 23671
      // 216: ldc2_w 709504495790193420
      // 219: lload 1
      // 21a: lxor
      // 21b: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: iastore
      // 221: invokestatic a/N9.N ([I)La/N9;
      // 224: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 227: invokevirtual a/rR.O ()La/rR;
      // 22a: putfield a/UT.G La/rR;
      // 22d: aload 0
      // 22e: new a/rR
      // 231: dup
      // 232: aload 0
      // 233: getfield a/UT.J La/bu;
      // 236: sipush 22889
      // 239: ldc2_w 8403939415828430351
      // 23c: lload 1
      // 23d: lxor
      // 23e: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: newarray 10
      // 245: dup
      // 246: bipush 0
      // 247: sipush 14977
      // 24a: ldc2_w 3771220059973656059
      // 24d: lload 1
      // 24e: lxor
      // 24f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: iastore
      // 255: dup
      // 256: bipush 1
      // 257: sipush 24957
      // 25a: ldc2_w 9032508577202161176
      // 25d: lload 1
      // 25e: lxor
      // 25f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: iastore
      // 265: dup
      // 266: bipush 2
      // 267: sipush 10275
      // 26a: ldc2_w 6206787495392644941
      // 26d: lload 1
      // 26e: lxor
      // 26f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: iastore
      // 275: dup
      // 276: bipush 3
      // 277: sipush 6553
      // 27a: ldc2_w 5230504916455440103
      // 27d: lload 1
      // 27e: lxor
      // 27f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: iastore
      // 285: dup
      // 286: bipush 4
      // 287: sipush 25528
      // 28a: ldc2_w 3874929642803250378
      // 28d: lload 1
      // 28e: lxor
      // 28f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: iastore
      // 295: dup
      // 296: bipush 5
      // 297: sipush 28463
      // 29a: ldc2_w 5472167142413191248
      // 29d: lload 1
      // 29e: lxor
      // 29f: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: iastore
      // 2a5: dup
      // 2a6: sipush 27254
      // 2a9: ldc2_w 3990169415690472705
      // 2ac: lload 1
      // 2ad: lxor
      // 2ae: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: sipush 15955
      // 2b6: ldc2_w 2003411916665919782
      // 2b9: lload 1
      // 2ba: lxor
      // 2bb: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: iastore
      // 2c1: dup
      // 2c2: sipush 4978
      // 2c5: ldc2_w 4545283347393721365
      // 2c8: lload 1
      // 2c9: lxor
      // 2ca: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: sipush 10301
      // 2d2: ldc2_w 2704564554560704349
      // 2d5: lload 1
      // 2d6: lxor
      // 2d7: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: iastore
      // 2dd: dup
      // 2de: sipush 1502
      // 2e1: ldc2_w 8738756309708317367
      // 2e4: lload 1
      // 2e5: lxor
      // 2e6: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: sipush 26310
      // 2ee: ldc2_w 5484895144987607469
      // 2f1: lload 1
      // 2f2: lxor
      // 2f3: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: iastore
      // 2f9: invokestatic a/N9.N ([I)La/N9;
      // 2fc: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 2ff: invokevirtual a/rR.O ()La/rR;
      // 302: putfield a/UT.i La/rR;
      // 305: aload 0
      // 306: new a/rR
      // 309: dup
      // 30a: aload 0
      // 30b: getfield a/UT.J La/bu;
      // 30e: sipush 4978
      // 311: ldc2_w 4545283347393721365
      // 314: lload 1
      // 315: lxor
      // 316: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: newarray 10
      // 31d: dup
      // 31e: bipush 0
      // 31f: sipush 20551
      // 322: ldc2_w 4632707333490800447
      // 325: lload 1
      // 326: lxor
      // 327: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: iastore
      // 32d: dup
      // 32e: bipush 1
      // 32f: sipush 20072
      // 332: ldc2_w 8958119311599167764
      // 335: lload 1
      // 336: lxor
      // 337: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: iastore
      // 33d: dup
      // 33e: bipush 2
      // 33f: sipush 24957
      // 342: ldc2_w 9032508577202161176
      // 345: lload 1
      // 346: lxor
      // 347: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: iastore
      // 34d: dup
      // 34e: bipush 3
      // 34f: sipush 10275
      // 352: ldc2_w 6206787495392644941
      // 355: lload 1
      // 356: lxor
      // 357: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35c: iastore
      // 35d: dup
      // 35e: bipush 4
      // 35f: sipush 12514
      // 362: ldc2_w 7806516398730712963
      // 365: lload 1
      // 366: lxor
      // 367: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: iastore
      // 36d: dup
      // 36e: bipush 5
      // 36f: sipush 23671
      // 372: ldc2_w 709504495790193420
      // 375: lload 1
      // 376: lxor
      // 377: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: iastore
      // 37d: dup
      // 37e: sipush 27254
      // 381: ldc2_w 3990169415690472705
      // 384: lload 1
      // 385: lxor
      // 386: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: sipush 26310
      // 38e: ldc2_w 5484895144987607469
      // 391: lload 1
      // 392: lxor
      // 393: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 398: iastore
      // 399: invokestatic a/N9.N ([I)La/N9;
      // 39c: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 39f: invokevirtual a/rR.O ()La/rR;
      // 3a2: putfield a/UT.I La/rR;
      // 3a5: aload 0
      // 3a6: invokestatic a/aZ.T ()La/aZ;
      // 3a9: putfield a/UT.H La/aZ;
      // 3ac: aload 0
      // 3ad: new a/ze
      // 3b0: dup
      // 3b1: invokespecial a/ze.<init> ()V
      // 3b4: putfield a/UT.j La/ze;
      // 3b7: aload 0
      // 3b8: new a/sb
      // 3bb: dup
      // 3bc: invokespecial a/sb.<init> ()V
      // 3bf: putfield a/UT.W La/sb;
      // 3c2: aload 3
      // 3c3: ifnull 3f7
      // 3c6: ldc2_w -3521238917090265317
      // 3c9: lload 1
      // 3ca: invokedynamic ê (JJ)Z bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: ifeq 3ed
      // 3d2: goto 3df
      // 3d5: ldc2_w -3521137879494737111
      // 3d8: lload 1
      // 3d9: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: athrow
      // 3df: bipush 0
      // 3e0: goto 3ee
      // 3e3: ldc2_w -3521137879494737111
      // 3e6: lload 1
      // 3e7: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ec: athrow
      // 3ed: bipush 1
      // 3ee: ldc2_w -3521052787103445755
      // 3f1: lload 1
      // 3f2: invokedynamic ê (ZJJ)V bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: return
      // try (22 -> 445): 446 a/Pl
      // try (441 -> 452): 452 a/Pl
   }

   protected void e(dN param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UT.b J
      // 003: ldc2_w 131230291237298
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 38192892481818
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 66824713825216
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 53688047696868
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w 9053298699329928001
      // 024: lload 4
      // 026: invokedynamic ê (JJ)[La/AY; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 12
      // 02d: aload 12
      // 02f: getstatic a/an.L La/mx;
      // 032: invokeinterface a/mx.j ()La/CE2; 1
      // 037: astore 13
      // 039: ifnonnull 086
      // 03c: aload 2
      // 03d: ifnull 061
      // 040: goto 04e
      // 043: ldc2_w 9053170574761521576
      // 046: lload 4
      // 048: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 13
      // 050: ifnonnull 087
      // 053: goto 061
      // 056: ldc2_w 9053170574761521576
      // 059: lload 4
      // 05b: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 1
      // 062: bipush 0
      // 063: invokevirtual a/dN.J (Z)V
      // 066: aload 0
      // 067: getfield a/UT.j La/ze;
      // 06a: bipush 0
      // 06b: anewarray 296
      // 06e: invokevirtual a/ze.d ([Ljava/lang/Object;)V
      // 071: aload 1
      // 072: invokestatic java/util/List.of ()Ljava/util/List;
      // 075: invokevirtual a/dN.l (Ljava/util/List;)V
      // 078: goto 086
      // 07b: ldc2_w 9053170574761521576
      // 07e: lload 4
      // 080: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: return
      // 087: aload 1
      // 088: bipush 1
      // 089: invokevirtual a/dN.J (Z)V
      // 08c: aload 1
      // 08d: invokevirtual a/dN.x ()I
      // 090: istore 14
      // 092: iload 14
      // 094: ifeq 0ba
      // 097: aload 0
      // 098: getfield a/UT.p La/bN;
      // 09b: aload 0
      // 09c: getfield a/UT.p La/bN;
      // 09f: invokevirtual a/bN.O ()F
      // 0a2: f2d
      // 0a3: iload 14
      // 0a5: invokestatic a/sb.A (DI)D
      // 0a8: invokevirtual a/bN.F (D)La/bN;
      // 0ab: pop
      // 0ac: goto 0ba
      // 0af: ldc2_w 9053170574761521576
      // 0b2: lload 4
      // 0b4: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: getfield a/UT.W La/sb;
      // 0be: aload 0
      // 0bf: getfield a/UT.p La/bN;
      // 0c2: invokevirtual a/bN.O ()F
      // 0c5: f2d
      // 0c6: invokestatic a/aZ.P ()J
      // 0c9: invokevirtual a/sb.s (DJ)D
      // 0cc: dstore 15
      // 0ce: aload 1
      // 0cf: getfield a/dN.X La/L0;
      // 0d2: aload 2
      // 0d3: invokeinterface a/z1.a ()F 1
      // 0d8: bipush 1
      // 0d9: anewarray 296
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e1: bipush 0
      // 0e2: swap
      // 0e3: aastore
      // 0e4: invokestatic a/UT.Z ([Ljava/lang/Object;)F
      // 0e7: invokevirtual a/L0.T (F)V
      // 0ea: aload 0
      // 0eb: aload 12
      // 0ed: ifnonnull 119
      // 0f0: getfield a/UT.H La/aZ;
      // 0f3: getstatic a/UT.r J
      // 0f6: invokevirtual a/aZ.r (J)Z
      // 0f9: ifne 12e
      // 0fc: goto 10a
      // 0ff: ldc2_w 9053170574761521576
      // 102: lload 4
      // 104: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: aload 0
      // 10b: goto 119
      // 10e: ldc2_w 9053170574761521576
      // 111: lload 4
      // 113: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: getfield a/UT.W La/sb;
      // 11c: invokevirtual a/sb.l ()Z
      // 11f: ifne 12e
      // 122: return
      // 123: ldc2_w 9053170574761521576
      // 126: lload 4
      // 128: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: ldc2_w 74.0
      // 131: dload 15
      // 133: ddiv
      // 134: dstore 17
      // 136: aload 0
      // 137: getfield a/UT.j La/ze;
      // 13a: bipush 0
      // 13b: anewarray 296
      // 13e: invokevirtual a/ze.m ([Ljava/lang/Object;)V
      // 141: aload 0
      // 142: aload 12
      // 144: ifnonnull 191
      // 147: getfield a/UT.G La/rR;
      // 14a: invokevirtual a/rR.P ()Z
      // 14d: ifeq 190
      // 150: goto 15e
      // 153: ldc2_w 9053170574761521576
      // 156: lload 4
      // 158: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: aload 0
      // 15f: aload 2
      // 160: lload 8
      // 162: dload 17
      // 164: bipush 3
      // 165: anewarray 296
      // 168: dup_x2
      // 169: dup_x2
      // 16a: pop
      // 16b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16e: bipush 2
      // 16f: swap
      // 170: aastore
      // 171: dup_x2
      // 172: dup_x2
      // 173: pop
      // 174: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 177: bipush 1
      // 178: swap
      // 179: aastore
      // 17a: dup_x1
      // 17b: swap
      // 17c: bipush 0
      // 17d: swap
      // 17e: aastore
      // 17f: invokevirtual a/UT.B ([Ljava/lang/Object;)V
      // 182: goto 190
      // 185: ldc2_w 9053170574761521576
      // 188: lload 4
      // 18a: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: aload 0
      // 191: aload 12
      // 193: ifnonnull 1e0
      // 196: getfield a/UT.i La/rR;
      // 199: invokevirtual a/rR.P ()Z
      // 19c: ifeq 1df
      // 19f: goto 1ad
      // 1a2: ldc2_w 9053170574761521576
      // 1a5: lload 4
      // 1a7: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: aload 0
      // 1ae: aload 2
      // 1af: dload 17
      // 1b1: lload 10
      // 1b3: bipush 3
      // 1b4: anewarray 296
      // 1b7: dup_x2
      // 1b8: dup_x2
      // 1b9: pop
      // 1ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bd: bipush 2
      // 1be: swap
      // 1bf: aastore
      // 1c0: dup_x2
      // 1c1: dup_x2
      // 1c2: pop
      // 1c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c6: bipush 1
      // 1c7: swap
      // 1c8: aastore
      // 1c9: dup_x1
      // 1ca: swap
      // 1cb: bipush 0
      // 1cc: swap
      // 1cd: aastore
      // 1ce: invokevirtual a/UT.z ([Ljava/lang/Object;)V
      // 1d1: goto 1df
      // 1d4: ldc2_w 9053170574761521576
      // 1d7: lload 4
      // 1d9: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: athrow
      // 1df: aload 0
      // 1e0: aload 12
      // 1e2: ifnonnull 20b
      // 1e5: getfield a/UT.I La/rR;
      // 1e8: invokevirtual a/rR.P ()Z
      // 1eb: ifeq 235
      // 1ee: goto 1fc
      // 1f1: ldc2_w 9053170574761521576
      // 1f4: lload 4
      // 1f6: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: athrow
      // 1fc: aload 0
      // 1fd: goto 20b
      // 200: ldc2_w 9053170574761521576
      // 203: lload 4
      // 205: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: athrow
      // 20b: aload 13
      // 20d: aload 2
      // 20e: dload 17
      // 210: lload 6
      // 212: bipush 4
      // 213: anewarray 296
      // 216: dup_x2
      // 217: dup_x2
      // 218: pop
      // 219: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21c: bipush 3
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x2
      // 220: dup_x2
      // 221: pop
      // 222: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 225: bipush 2
      // 226: swap
      // 227: aastore
      // 228: dup_x1
      // 229: swap
      // 22a: bipush 1
      // 22b: swap
      // 22c: aastore
      // 22d: dup_x1
      // 22e: swap
      // 22f: bipush 0
      // 230: swap
      // 231: aastore
      // 232: invokevirtual a/UT.d ([Ljava/lang/Object;)V
      // 235: aload 1
      // 236: aload 0
      // 237: getfield a/UT.j La/ze;
      // 23a: bipush 0
      // 23b: anewarray 296
      // 23e: invokevirtual a/ze.r ([Ljava/lang/Object;)Ljava/util/List;
      // 241: invokevirtual a/dN.l (Ljava/util/List;)V
      // 244: return
      // try (26 -> 29): 30 a/Pl
      // try (27 -> 36): 37 a/Pl
      // try (34 -> 52): 53 a/Pl
      // try (64 -> 76): 77 a/Pl
      // try (90 -> 111): 112 a/Pl
      // try (107 -> 117): 118 a/Pl
      // try (122 -> 126): 126 a/Pl
      // try (134 -> 145): 146 a/Pl
      // try (142 -> 176): 177 a/Pl
      // try (182 -> 187): 188 a/Pl
      // try (184 -> 218): 219 a/Pl
      // try (224 -> 229): 230 a/Pl
      // try (226 -> 235): 236 a/Pl
   }

   static float Z(Object[] var0) {
      float var1 = (Float)var0[0];
      return wK.Y(var1 + 180.0F);
   }

   private void B(Object[] param1) {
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
      // 04: checkcast a/z1
      // 07: astore 6
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/UT.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 82782642338128
      // 1f: lxor
      // 20: lstore 7
      // 22: pop2
      // 23: ldc2_w -977123013836966766
      // 26: lload 2
      // 27: invokedynamic ê (JJ)[La/AY; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: invokestatic a/_P.w ()La/gt;
      // 2f: ldc_w a/U2
      // 32: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 35: checkcast a/U2
      // 38: astore 10
      // 3a: astore 9
      // 3c: aload 10
      // 3e: aload 9
      // 40: ifnonnull 63
      // 43: invokevirtual a/U2.L ()Z
      // 46: ifne 61
      // 49: goto 56
      // 4c: ldc2_w -977252168394441093
      // 4f: lload 2
      // 50: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: return
      // 57: ldc2_w -977252168394441093
      // 5a: lload 2
      // 5b: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 10
      // 63: invokevirtual a/U2.p ()Ljava/util/List;
      // 66: astore 11
      // 68: bipush 0
      // 69: istore 12
      // 6b: iload 12
      // 6d: aload 11
      // 6f: invokeinterface java/util/List.size ()I 1
      // 74: if_icmpge f4
      // 77: iload 12
      // 79: sipush 9184
      // 7c: ldc2_w 3987062544553818561
      // 7f: lload 2
      // 80: lxor
      // 81: invokedynamic b (IJ)I bsm=a/UT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: if_icmpge f4
      // 89: aload 11
      // 8b: iload 12
      // 8d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 92: checkcast a/CFj
      // 95: astore 13
      // 97: aload 9
      // 99: aload 0
      // 9a: getfield a/UT.j La/ze;
      // 9d: aload 13
      // 9f: invokevirtual a/CFj.F ()J
      // a2: lload 7
      // a4: bipush 2
      // a5: anewarray 296
      // a8: dup_x2
      // a9: dup_x2
      // aa: pop
      // ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ae: bipush 1
      // af: swap
      // b0: aastore
      // b1: dup_x2
      // b2: dup_x2
      // b3: pop
      // b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b7: bipush 0
      // b8: swap
      // b9: aastore
      // ba: invokevirtual a/ze.G ([Ljava/lang/Object;)La/im;
      // bd: bipush 2
      // be: aload 13
      // c0: invokevirtual a/CFj.l ()Ljava/lang/String;
      // c3: aload 13
      // c5: invokevirtual a/CFj.v ()Ljava/lang/String;
      // c8: aload 13
      // ca: invokevirtual a/CFj.I ()D
      // cd: aload 6
      // cf: invokeinterface a/z1.v ()D 1
      // d4: dsub
      // d5: aload 13
      // d7: invokevirtual a/CFj.g ()D
      // da: aload 6
      // dc: invokeinterface a/z1.I ()D 1
      // e1: dsub
      // e2: aload 1
      // e3: bipush 2
      // e4: aaload
      // e5: checkcast java/lang/Double
      // e8: invokevirtual java/lang/Double.doubleValue ()D
      // eb: invokevirtual a/im.C (ILjava/lang/String;Ljava/lang/String;DDD)V
      // ee: iinc 12 1
      // f1: ifnull 6b
      // f4: lconst_0
      // f5: lload 2
      // f6: lcmp
      // f7: ifge 89
      // fa: return
      // try (32 -> 37): 38 a/Pl
      // try (35 -> 43): 43 a/Pl
   }

   private void z(Object[] var1) {
      long var4 = (Long)var1[2];
      z1 var6 = (z1)var1[0];
      var4 = b ^ var4;
      long var7 = var4 ^ 33483458281141L;
      AY[] var10000 = d<"ê">(7085433082533504182L, var4);
      RD var10 = _P.M();
      AY[] var9 = var10000;

      label70: {
         try {
            var18 = var10;
            if (var9 != null) {
               break label70;
            }

            if (var10 == null) {
               return;
            }
         } catch (Pl var16) {
            throw d<"ê">(var16, 7085312605552176735L, var4);
         }

         var18 = var10;
      }

      Iterator var11 = var18.u().iterator();

      label60:
      while (true) {
         Iterator var19 = var11;

         while (var19.hasNext()) {
            var19 = var11;
            if (var9 == null) {
               E0 var12 = (E0)var11.next();
               mz var13 = var12.O();
               if (var13 == null) {
                  continue label60;
               }

               label51: {
                  try {
                     var20 = var12;
                     if (0L >= var4 || var9 != null) {
                        break label51;
                     }

                     if (!var12.H()) {
                        continue label60;
                     }
                  } catch (Pl var15) {
                     throw d<"ê">(var15, 7085312605552176735L, var4);
                  }

                  var20 = var12;
               }

               try {
                  if (!var20.W() && var9 == null) {
                     continue label60;
                  }
               } catch (Pl var14) {
                  throw d<"ê">(var14, 7085312605552176735L, var4);
               }

               this.j
                  .b(new Object[]{var7, var12})
                  .C(2, a<"e">(4226, 7254435993155951561L ^ var4), var12.J(), var13.l - var6.v(), var13.T - var6.I(), (Double)var1[1]);
               if (var9 != null) {
                  break;
               }
               continue label60;
            }
         }

         if (var4 <= 133144121121285619L) {
            return;
         }
      }
   }

   private void d(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/z1
      // 012: astore 6
      // 014: pop
      // 015: getstatic a/UT.b J
      // 018: lload 4
      // 01a: lxor
      // 01b: lstore 4
      // 01d: lload 4
      // 01f: dup2
      // 020: ldc2_w 137058194759252
      // 023: lxor
      // 024: lstore 8
      // 026: pop2
      // 027: ldc2_w -8598900347286778296
      // 02a: lload 4
      // 02c: invokedynamic ê (JJ)[La/AY; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 1
      // 032: bipush 0
      // 033: aaload
      // 034: checkcast a/CE2
      // 037: invokeinterface a/CE2.d ()Ljava/util/List; 1
      // 03c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 041: astore 11
      // 043: astore 10
      // 045: aload 11
      // 047: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 04c: ifeq 13c
      // 04f: aload 11
      // 051: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 056: checkcast a/CEs
      // 059: astore 12
      // 05b: aload 12
      // 05d: invokeinterface a/CEs.P ()I 1
      // 062: lconst_1
      // 063: lload 4
      // 065: lcmp
      // 066: ifge 0a1
      // 069: aload 10
      // 06b: ifnonnull 0a1
      // 06e: aload 6
      // 070: invokeinterface a/z1.P ()I 1
      // 075: if_icmpne 099
      // 078: goto 086
      // 07b: ldc2_w -8599055942086032223
      // 07e: lload 4
      // 080: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 10
      // 088: ifnull 045
      // 08b: goto 099
      // 08e: ldc2_w -8599055942086032223
      // 091: lload 4
      // 093: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: invokestatic a/_P.l ()La/Gr;
      // 09c: aload 12
      // 09e: invokevirtual a/Gr.V (La/CEs;)Z
      // 0a1: aload 10
      // 0a3: ifnonnull 0b8
      // 0a6: ifeq 0bb
      // 0a9: goto 0b7
      // 0ac: ldc2_w -8599055942086032223
      // 0af: lload 4
      // 0b1: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/UT.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: bipush 1
      // 0b8: goto 0bc
      // 0bb: bipush 0
      // 0bc: istore 13
      // 0be: aload 10
      // 0c0: aload 0
      // 0c1: getfield a/UT.j La/ze;
      // 0c4: aload 12
      // 0c6: invokeinterface a/CEs.P ()I 1
      // 0cb: lload 8
      // 0cd: bipush 2
      // 0ce: anewarray 296
      // 0d1: dup_x2
      // 0d2: dup_x2
      // 0d3: pop
      // 0d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d7: bipush 1
      // 0d8: swap
      // 0d9: aastore
      // 0da: dup_x1
      // 0db: swap
      // 0dc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: invokevirtual a/ze.w ([Ljava/lang/Object;)La/im;
      // 0e5: astore 14
      // 0e7: aload 14
      // 0e9: aload 12
      // 0eb: invokeinterface a/CEs.K ()La/RR; 1
      // 0f0: invokevirtual a/RR.u ()Ljava/lang/String;
      // 0f3: invokevirtual a/im.G (Ljava/lang/String;)V
      // 0f6: aload 14
      // 0f8: iload 13
      // 0fa: sipush 4226
      // 0fd: ldc2_w 7254451765336518967
      // 100: lload 4
      // 102: lxor
      // 103: invokedynamic e (IJ)Ljava/lang/String; bsm=a/UT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: aload 12
      // 10a: invokeinterface a/CEs.H ()Ljava/lang/String; 1
      // 10f: aload 12
      // 111: invokeinterface a/CEs.v ()D 1
      // 116: aload 6
      // 118: invokeinterface a/z1.v ()D 1
      // 11d: dsub
      // 11e: aload 12
      // 120: invokeinterface a/CEs.I ()D 1
      // 125: aload 6
      // 127: invokeinterface a/z1.I ()D 1
      // 12c: dsub
      // 12d: aload 1
      // 12e: bipush 2
      // 12f: aaload
      // 130: checkcast java/lang/Double
      // 133: invokevirtual java/lang/Double.doubleValue ()D
      // 136: invokevirtual a/im.C (ILjava/lang/String;Ljava/lang/String;DDD)V
      // 139: ifnull 045
      // 13c: ldc2_w 7572107541613043228
      // 13f: lload 4
      // 141: lcmp
      // 142: ifle 045
      // 145: return
      // try (41 -> 52): 53 a/Pl
      // try (49 -> 59): 60 a/Pl
      // try (67 -> 70): 71 a/Pl
   }

   static {
      d();
      long var16 = b ^ 125502439631914L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[3];
      int var23 = 0;
      String var22 = "»\u0018f\u009d\u00945w\u0002>4¢9+Ää¿Ä=Í\u001b?'V^¼þsöÅ\u008f{å\u0018\u0088D\u0087b\u001a÷ìF\u0097®äì!RD\u0003cÍ\u009eP/&¿\u001d\u0010a\u008bÙ£äFB¡æ&C4\u000e¥Oµ";
      int var24 = "»\u0018f\u009d\u00945w\u0002>4¢9+Ää¿Ä=Í\u001b?'V^¼þsöÅ\u008f{å\u0018\u0088D\u0087b\u001a÷ìF\u0097®äì!RD\u0003cÍ\u009eP/&¿\u001d\u0010a\u008bÙ£äFB¡æ&C4\u000e¥Oµ"
         .length();
      char var21 = ' ';
      int var20 = -1;

      while (true) {
         byte[] var26 = var18.doFinal(var22.substring(++var20, var20 + var21).getBytes("ISO-8859-1"));
         String var37 = a(var26).intern();
         int var10001 = -1;
         var25[var23++] = var37;
         if ((var20 += var21) >= var24) {
            c = var25;
            d = new ConcurrentHashMap();
            q = new HashMap(13);
            Cipher var5;
            var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var11 = new long[31];
            int var8 = 0;
            String var9 = "\n_ÌuÈÍ2\u007f\u0084ñòºèÇµD:¦º$\u008a)ZEq\u0089©Á@!\"]HÞå\u0013àT&\u001e~äÿÿÕ\u0089\u000fEÅ\u0095\u009bwö%\u0010@ÛE¸\u008b£\u0084b~\u000b\u009eÄ{«PÃe*¶£´\u0090ç\u0010g¯KXn\u000f\u001asêÂ\u0010sÓFõi=\u009dhñN°\\SïeÑäh&[e|®·Z\u0011\re©\u0092O¬¥ÌD7iÏ\u0089\u0004\u0011ZD\u0087|vËR*\u0084ú\u0092À\u001e}ÙASü\u0089è4Ý\u0018ÐÀÍ\u0089ð\u0094<4@£«Êt-\u0013Éjü\\#¤W!\u000f\u0018`%Lpkª\u0017rùtÅl\u0080SHÝ\u0082\u0087®\u0082.\f[ÆÈA\u001a'Ù@Tîê\u0012k5\u008dKürZÉqÓ\u009d\u0081Í§ÒGaÞ¿";
            int var10 = "\n_ÌuÈÍ2\u007f\u0084ñòºèÇµD:¦º$\u008a)ZEq\u0089©Á@!\"]HÞå\u0013àT&\u001e~äÿÿÕ\u0089\u000fEÅ\u0095\u009bwö%\u0010@ÛE¸\u008b£\u0084b~\u000b\u009eÄ{«PÃe*¶£´\u0090ç\u0010g¯KXn\u000f\u001asêÂ\u0010sÓFõi=\u009dhñN°\\SïeÑäh&[e|®·Z\u0011\re©\u0092O¬¥ÌD7iÏ\u0089\u0004\u0011ZD\u0087|vËR*\u0084ú\u0092À\u001e}ÙASü\u0089è4Ý\u0018ÐÀÍ\u0089ð\u0094<4@£«Êt-\u0013Éjü\\#¤W!\u000f\u0018`%Lpkª\u0017rùtÅl\u0080SHÝ\u0082\u0087®\u0082.\f[ÆÈA\u001a'Ù@Tîê\u0012k5\u008dKürZÉqÓ\u009d\u0081Í§ÒGaÞ¿"
               .length();
            byte var7 = 0;

            label42:
            while (true) {
               var10001 = var7;
               var7 += 8;
               byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
               long[] var30 = var11;
               var10001 = var8++;
               long var40 = (var12[0] & 255L) << 56
                  | (var12[1] & 255L) << 48
                  | (var12[2] & 255L) << 40
                  | (var12[3] & 255L) << 32
                  | (var12[4] & 255L) << 24
                  | (var12[5] & 255L) << 16
                  | (var12[6] & 255L) << 8
                  | var12[7] & 255L;
               byte var45 = -1;

               while (true) {
                  long var13 = var40;
                  byte[] var15 = var5.doFinal(
                     new byte[]{
                        (byte)(var13 >>> 56),
                        (byte)(var13 >>> 48),
                        (byte)(var13 >>> 40),
                        (byte)(var13 >>> 32),
                        (byte)(var13 >>> 24),
                        (byte)(var13 >>> 16),
                        (byte)(var13 >>> 8),
                        (byte)var13
                     }
                  );
                  long var48 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  switch (var45) {
                     case 0:
                        var30[var10001] = var48;
                        if (var7 >= var10) {
                           f = var11;
                           k = new ConcurrentHashMap();
                           B = c<"b">(22186, var16 ^ 7612215647632815838L);
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long var2 = -2165327713312692007L;
                           byte[] var4 = var0.doFinal(
                              new byte[]{
                                 (byte)(var2 >>> 56),
                                 (byte)(var2 >>> 48),
                                 (byte)(var2 >>> 40),
                                 (byte)(var2 >>> 32),
                                 (byte)(var2 >>> 24),
                                 (byte)(var2 >>> 16),
                                 (byte)(var2 >>> 8),
                                 (byte)var2
                              }
                           );
                           long var43 = (var4[0] & 255L) << 56
                              | (var4[1] & 255L) << 48
                              | (var4[2] & 255L) << 40
                              | (var4[3] & 255L) << 32
                              | (var4[4] & 255L) << 24
                              | (var4[5] & 255L) << 16
                              | (var4[6] & 255L) << 8
                              | var4[7] & 255L;
                           byte var36 = -1;
                           r = var43;
                           return;
                        }
                        break;
                     default:
                        var30[var10001] = var48;
                        if (var7 < var10) {
                           continue label42;
                        }

                        var9 = "çï®£û×ºÃó\u0096\u0086ë\u008eAQq";
                        var10 = "çï®£û×ºÃó\u0096\u0086ë\u008eAQq".length();
                        var7 = 0;
                  }

                  byte var35 = var7;
                  var7 += 8;
                  var12 = var9.substring(var35, var7).getBytes("ISO-8859-1");
                  var30 = var11;
                  var10001 = var8++;
                  var40 = (var12[0] & 255L) << 56
                     | (var12[1] & 255L) << 48
                     | (var12[2] & 255L) << 40
                     | (var12[3] & 255L) << 32
                     | (var12[4] & 255L) << 24
                     | (var12[5] & 255L) << 16
                     | (var12[6] & 255L) << 8
                     | var12[7] & 255L;
                  var45 = 0;
               }
            }
         }

         var21 = var22.charAt(var20);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10524;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/UT", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/UT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26690;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])q.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            q.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UT", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = k.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/UT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      }

      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 12;
         case 2 -> 1;
         case 3 -> 22;
         case 4 -> 60;
         case 5 -> 8;
         case 6 -> 35;
         case 7 -> 9;
         case 8 -> 51;
         case 9 -> 28;
         case 10 -> 43;
         case 11 -> 59;
         case 12 -> 34;
         case 13 -> 11;
         case 14 -> 25;
         case 15 -> 61;
         case 16 -> 41;
         case 17 -> 16;
         case 18 -> 39;
         case 19 -> 36;
         case 20 -> 54;
         case 21 -> 17;
         case 22 -> 53;
         case 23 -> 27;
         case 24 -> 45;
         case 25 -> 7;
         case 26 -> 44;
         case 27 -> 38;
         case 28 -> 29;
         case 29 -> 62;
         case 30 -> 47;
         case 31 -> 14;
         case 32 -> 10;
         case 33 -> 46;
         case 34 -> 57;
         case 35 -> 19;
         case 36 -> 63;
         case 37 -> 37;
         case 38 -> 18;
         case 39 -> 55;
         case 40 -> 31;
         case 41 -> 42;
         case 42 -> 50;
         case 43 -> 13;
         case 44 -> 0;
         case 45 -> 24;
         case 46 -> 48;
         case 47 -> 4;
         case 48 -> 3;
         case 49 -> 23;
         case 50 -> 15;
         case 51 -> 32;
         case 52 -> 2;
         case 53 -> 20;
         case 54 -> 5;
         case 55 -> 30;
         case 56 -> 49;
         case 57 -> 40;
         case 58 -> 58;
         case 59 -> 26;
         case 60 -> 52;
         case 61 -> 56;
         case 62 -> 6;
         default -> 21;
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

      t[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      s[0] = "P\u0002B\t";
      s[1] = boolean.class;
      t[1] = "java/lang/Boolean";
      s[2] = void.class;
      t[2] = "java/lang/Void";
      s[3] = "\fT{+";
      s[4] = "O\u0018\u0006\u0014XD/";
      s[5] = "(EE$";
      s[6] = "uyf ";
      s[7] = "\u0006\u001fu\u000f-S\r\u0010d@L]\u0006\u001b`\u001a";
      s[8] = "\u0010f+\u000b\\\u0007\u0016m4lrvL '\t\u0003\u0007\u0014dv\u0012;";
      s[9] = "0>i}[7f\u007fraj2\u000bxtlQ<2:\u007fcW[7=m7\rbu6b1j";
      s[10] = "6GFu\u0015b0LY\u0012\n\u0013j\u0001JwJb2E\u001blr*=\u0004\u0014}\u0000l.\u0006N\u0012";
      s[11] = "A\u000buR\u0018+\u0019\u0019r\u000e~\u001b{St\u0006\u0005\u007f\n\u00166T\u001bA";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = s[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4], false, UT.class.getClassLoader());
            s[var4] = var5;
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = t[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            s[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  s[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(514576321907667L, 0L);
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = t[var4];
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
            s[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(514576321907667L, 0L);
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
                  s[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(514576321907667L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 233 && var8 != 248 && var8 != 196 && var8 != 'Y') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)s[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 234) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)s[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/UT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
