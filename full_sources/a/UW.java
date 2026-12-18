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
import lombok.Generated;
import org.jspecify.annotations.Nullable;

public class UW extends xC implements F5 {
   private final List<HW> f;
   private final bZ h;
   private final bu a;
   private final rR s;
   private final rR d;
   private final rR k;
   private final rR r;
   private final AG q;
   private final bN b;
   private final HI w;
   private final HY N;
   private final AR g;
   private final AQ n;
   private final Map<CEs, List<HZ>> v;
   private final Ou U;
   private static AY[] L;
   private static final long c = odd.RC(MethodHandles.lookup().lookupClass());
   private static final long[] j;
   private static final ConcurrentMap l;
   private static final Map o = new HashMap(13);
   private static final Object[] p = new Object[13];
   private static final String[] u = new String[13];

   public UW() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UW.c J
      // 003: ldc2_w 89934282001720
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: sipush 8876
      // 00c: ldc2_w 6310535906806014256
      // 00f: lload 1
      // 010: lxor
      // 011: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: bipush 0
      // 017: getstatic a/zO.Z La/zO;
      // 01a: invokestatic a/eu.B (IZLa/zO;)La/eu;
      // 01d: invokespecial a/xC.<init> (La/eu;)V
      // 020: aload 0
      // 021: new java/util/ArrayList
      // 024: dup
      // 025: invokespecial java/util/ArrayList.<init> ()V
      // 028: putfield a/UW.f Ljava/util/List;
      // 02b: aload 0
      // 02c: new a/bZ
      // 02f: dup
      // 030: aload 0
      // 031: bipush 4
      // 032: newarray 10
      // 034: dup
      // 035: bipush 0
      // 036: sipush 28882
      // 039: ldc2_w 7075740545264939881
      // 03c: lload 1
      // 03d: lxor
      // 03e: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: iastore
      // 044: dup
      // 045: bipush 1
      // 046: sipush 26503
      // 049: ldc2_w 6250815996990809088
      // 04c: lload 1
      // 04d: lxor
      // 04e: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: iastore
      // 054: dup
      // 055: bipush 2
      // 056: sipush 2552
      // 059: ldc2_w 8014684215009217132
      // 05c: lload 1
      // 05d: lxor
      // 05e: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: iastore
      // 064: dup
      // 065: bipush 3
      // 066: sipush 15567
      // 069: ldc2_w 2499868656539058012
      // 06c: lload 1
      // 06d: lxor
      // 06e: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: iastore
      // 074: invokestatic a/N9.N ([I)La/N9;
      // 077: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 07a: putfield a/UW.h La/bZ;
      // 07d: aload 0
      // 07e: new a/bu
      // 081: dup
      // 082: aload 0
      // 083: sipush 4372
      // 086: ldc2_w 5651845533181186717
      // 089: lload 1
      // 08a: lxor
      // 08b: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: newarray 10
      // 092: dup
      // 093: bipush 0
      // 094: sipush 30459
      // 097: ldc2_w 6271192230291993966
      // 09a: lload 1
      // 09b: lxor
      // 09c: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: iastore
      // 0a2: dup
      // 0a3: bipush 1
      // 0a4: sipush 17623
      // 0a7: ldc2_w 2332678055852361545
      // 0aa: lload 1
      // 0ab: lxor
      // 0ac: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: iastore
      // 0b2: dup
      // 0b3: bipush 2
      // 0b4: sipush 26503
      // 0b7: ldc2_w 6250815996990809088
      // 0ba: lload 1
      // 0bb: lxor
      // 0bc: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: iastore
      // 0c2: dup
      // 0c3: bipush 3
      // 0c4: sipush 31364
      // 0c7: ldc2_w 7915070352190306562
      // 0ca: lload 1
      // 0cb: lxor
      // 0cc: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: iastore
      // 0d2: dup
      // 0d3: bipush 4
      // 0d4: sipush 27658
      // 0d7: ldc2_w 7549503022877339535
      // 0da: lload 1
      // 0db: lxor
      // 0dc: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: iastore
      // 0e2: dup
      // 0e3: bipush 5
      // 0e4: sipush 31795
      // 0e7: ldc2_w 6544599570520997801
      // 0ea: lload 1
      // 0eb: lxor
      // 0ec: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: iastore
      // 0f2: dup
      // 0f3: sipush 6569
      // 0f6: ldc2_w 7805295873260034598
      // 0f9: lload 1
      // 0fa: lxor
      // 0fb: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: sipush 26503
      // 103: ldc2_w 6250815996990809088
      // 106: lload 1
      // 107: lxor
      // 108: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: iastore
      // 10e: dup
      // 10f: sipush 16616
      // 112: ldc2_w 6323029122471314288
      // 115: lload 1
      // 116: lxor
      // 117: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: sipush 4524
      // 11f: ldc2_w 4889888943738065442
      // 122: lload 1
      // 123: lxor
      // 124: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: iastore
      // 12a: invokestatic a/N9.N ([I)La/N9;
      // 12d: invokespecial a/bu.<init> (La/xr;La/N9;)V
      // 130: putfield a/UW.a La/bu;
      // 133: aload 0
      // 134: new a/rR
      // 137: dup
      // 138: aload 0
      // 139: getfield a/UW.a La/bu;
      // 13c: sipush 16616
      // 13f: ldc2_w 6323029122471314288
      // 142: lload 1
      // 143: lxor
      // 144: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: newarray 10
      // 14b: dup
      // 14c: bipush 0
      // 14d: sipush 16564
      // 150: ldc2_w 3065309994419045182
      // 153: lload 1
      // 154: lxor
      // 155: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: iastore
      // 15b: dup
      // 15c: bipush 1
      // 15d: sipush 16653
      // 160: ldc2_w 5131603923566707340
      // 163: lload 1
      // 164: lxor
      // 165: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: iastore
      // 16b: dup
      // 16c: bipush 2
      // 16d: sipush 2758
      // 170: ldc2_w 5381691681342949707
      // 173: lload 1
      // 174: lxor
      // 175: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: iastore
      // 17b: dup
      // 17c: bipush 3
      // 17d: sipush 20829
      // 180: ldc2_w 94909529213194981
      // 183: lload 1
      // 184: lxor
      // 185: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: iastore
      // 18b: dup
      // 18c: bipush 4
      // 18d: sipush 15567
      // 190: ldc2_w 2499868656539058012
      // 193: lload 1
      // 194: lxor
      // 195: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: iastore
      // 19b: dup
      // 19c: bipush 5
      // 19d: sipush 4524
      // 1a0: ldc2_w 4889888943738065442
      // 1a3: lload 1
      // 1a4: lxor
      // 1a5: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: iastore
      // 1ab: dup
      // 1ac: sipush 6569
      // 1af: ldc2_w 7805295873260034598
      // 1b2: lload 1
      // 1b3: lxor
      // 1b4: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: sipush 14765
      // 1bc: ldc2_w 7130823423700843054
      // 1bf: lload 1
      // 1c0: lxor
      // 1c1: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: iastore
      // 1c7: invokestatic a/N9.N ([I)La/N9;
      // 1ca: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 1cd: putfield a/UW.s La/rR;
      // 1d0: aload 0
      // 1d1: new a/rR
      // 1d4: dup
      // 1d5: aload 0
      // 1d6: getfield a/UW.a La/bu;
      // 1d9: sipush 16616
      // 1dc: ldc2_w 6323029122471314288
      // 1df: lload 1
      // 1e0: lxor
      // 1e1: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: newarray 10
      // 1e8: dup
      // 1e9: bipush 0
      // 1ea: sipush 31795
      // 1ed: ldc2_w 6544599570520997801
      // 1f0: lload 1
      // 1f1: lxor
      // 1f2: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: iastore
      // 1f8: dup
      // 1f9: bipush 1
      // 1fa: sipush 4524
      // 1fd: ldc2_w 4889888943738065442
      // 200: lload 1
      // 201: lxor
      // 202: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: iastore
      // 208: dup
      // 209: bipush 2
      // 20a: sipush 11017
      // 20d: ldc2_w 3836689943012124827
      // 210: lload 1
      // 211: lxor
      // 212: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: iastore
      // 218: dup
      // 219: bipush 3
      // 21a: sipush 15567
      // 21d: ldc2_w 2499868656539058012
      // 220: lload 1
      // 221: lxor
      // 222: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: iastore
      // 228: dup
      // 229: bipush 4
      // 22a: sipush 29977
      // 22d: ldc2_w 7436615930484192914
      // 230: lload 1
      // 231: lxor
      // 232: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: iastore
      // 238: dup
      // 239: bipush 5
      // 23a: sipush 2552
      // 23d: ldc2_w 8014684215009217132
      // 240: lload 1
      // 241: lxor
      // 242: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: iastore
      // 248: dup
      // 249: sipush 6569
      // 24c: ldc2_w 7805295873260034598
      // 24f: lload 1
      // 250: lxor
      // 251: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: sipush 14765
      // 259: ldc2_w 7130823423700843054
      // 25c: lload 1
      // 25d: lxor
      // 25e: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: iastore
      // 264: invokestatic a/N9.N ([I)La/N9;
      // 267: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 26a: putfield a/UW.d La/rR;
      // 26d: aload 0
      // 26e: new a/rR
      // 271: dup
      // 272: aload 0
      // 273: getfield a/UW.a La/bu;
      // 276: sipush 14806
      // 279: ldc2_w 5657493805542095450
      // 27c: lload 1
      // 27d: lxor
      // 27e: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: newarray 10
      // 285: dup
      // 286: bipush 0
      // 287: sipush 1138
      // 28a: ldc2_w 7442234319064172517
      // 28d: lload 1
      // 28e: lxor
      // 28f: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: iastore
      // 295: dup
      // 296: bipush 1
      // 297: sipush 29977
      // 29a: ldc2_w 7436615930484192914
      // 29d: lload 1
      // 29e: lxor
      // 29f: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: iastore
      // 2a5: dup
      // 2a6: bipush 2
      // 2a7: sipush 31499
      // 2aa: ldc2_w 1025622543418816662
      // 2ad: lload 1
      // 2ae: lxor
      // 2af: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: iastore
      // 2b5: dup
      // 2b6: bipush 3
      // 2b7: sipush 11017
      // 2ba: ldc2_w 3836689943012124827
      // 2bd: lload 1
      // 2be: lxor
      // 2bf: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: iastore
      // 2c5: dup
      // 2c6: bipush 4
      // 2c7: sipush 14765
      // 2ca: ldc2_w 7130823423700843054
      // 2cd: lload 1
      // 2ce: lxor
      // 2cf: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: iastore
      // 2d5: dup
      // 2d6: bipush 5
      // 2d7: sipush 11017
      // 2da: ldc2_w 3836689943012124827
      // 2dd: lload 1
      // 2de: lxor
      // 2df: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: iastore
      // 2e5: dup
      // 2e6: sipush 6569
      // 2e9: ldc2_w 7805295873260034598
      // 2ec: lload 1
      // 2ed: lxor
      // 2ee: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: sipush 4075
      // 2f6: ldc2_w 2621035999568137323
      // 2f9: lload 1
      // 2fa: lxor
      // 2fb: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: iastore
      // 301: dup
      // 302: sipush 16616
      // 305: ldc2_w 6323029122471314288
      // 308: lload 1
      // 309: lxor
      // 30a: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: sipush 16653
      // 312: ldc2_w 5131603923566707340
      // 315: lload 1
      // 316: lxor
      // 317: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: iastore
      // 31d: dup
      // 31e: sipush 4372
      // 321: ldc2_w 5651845533181186717
      // 324: lload 1
      // 325: lxor
      // 326: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: sipush 15567
      // 32e: ldc2_w 2499868656539058012
      // 331: lload 1
      // 332: lxor
      // 333: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: iastore
      // 339: dup
      // 33a: sipush 29085
      // 33d: ldc2_w 7667306289449693735
      // 340: lload 1
      // 341: lxor
      // 342: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: sipush 14765
      // 34a: ldc2_w 7130823423700843054
      // 34d: lload 1
      // 34e: lxor
      // 34f: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: iastore
      // 355: invokestatic a/N9.N ([I)La/N9;
      // 358: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 35b: putfield a/UW.k La/rR;
      // 35e: ldc2_w 2865393325005512555
      // 361: lload 1
      // 362: invokedynamic r (JJ)[La/AY; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: aload 0
      // 368: new a/rR
      // 36b: dup
      // 36c: aload 0
      // 36d: getfield a/UW.a La/bu;
      // 370: bipush 4
      // 371: newarray 10
      // 373: dup
      // 374: bipush 0
      // 375: sipush 30459
      // 378: ldc2_w 6271192230291993966
      // 37b: lload 1
      // 37c: lxor
      // 37d: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: iastore
      // 383: dup
      // 384: bipush 1
      // 385: sipush 15567
      // 388: ldc2_w 2499868656539058012
      // 38b: lload 1
      // 38c: lxor
      // 38d: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: iastore
      // 393: dup
      // 394: bipush 2
      // 395: sipush 16653
      // 398: ldc2_w 5131603923566707340
      // 39b: lload 1
      // 39c: lxor
      // 39d: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: iastore
      // 3a3: dup
      // 3a4: bipush 3
      // 3a5: sipush 30795
      // 3a8: ldc2_w 5805108374641343442
      // 3ab: lload 1
      // 3ac: lxor
      // 3ad: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: iastore
      // 3b3: invokestatic a/N9.N ([I)La/N9;
      // 3b6: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 3b9: invokevirtual a/rR.O ()La/rR;
      // 3bc: putfield a/UW.r La/rR;
      // 3bf: aload 0
      // 3c0: new a/AG
      // 3c3: dup
      // 3c4: aload 0
      // 3c5: bipush 5
      // 3c6: newarray 10
      // 3c8: dup
      // 3c9: bipush 0
      // 3ca: sipush 17353
      // 3cd: ldc2_w 1214233859193356363
      // 3d0: lload 1
      // 3d1: lxor
      // 3d2: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: iastore
      // 3d8: dup
      // 3d9: bipush 1
      // 3da: sipush 26503
      // 3dd: ldc2_w 6250815996990809088
      // 3e0: lload 1
      // 3e1: lxor
      // 3e2: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: iastore
      // 3e8: dup
      // 3e9: bipush 2
      // 3ea: sipush 16653
      // 3ed: ldc2_w 5131603923566707340
      // 3f0: lload 1
      // 3f1: lxor
      // 3f2: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: iastore
      // 3f8: dup
      // 3f9: bipush 3
      // 3fa: sipush 26503
      // 3fd: ldc2_w 6250815996990809088
      // 400: lload 1
      // 401: lxor
      // 402: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 407: iastore
      // 408: dup
      // 409: bipush 4
      // 40a: sipush 4524
      // 40d: ldc2_w 4889888943738065442
      // 410: lload 1
      // 411: lxor
      // 412: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: iastore
      // 418: invokestatic a/N9.N ([I)La/N9;
      // 41b: invokespecial a/AG.<init> (La/xr;La/N9;)V
      // 41e: invokestatic a/_P.y ()La/Wf;
      // 421: invokevirtual a/Wf.e ()La/pd;
      // 424: invokevirtual a/pd.z ()La/pD;
      // 427: invokestatic a/C0b.S (La/pD;)La/od;
      // 42a: invokevirtual a/AG.w (La/od;)La/AG;
      // 42d: putfield a/UW.q La/AG;
      // 430: astore 3
      // 431: aload 0
      // 432: new a/bN
      // 435: dup
      // 436: aload 0
      // 437: sipush 6569
      // 43a: ldc2_w 7805295873260034598
      // 43d: lload 1
      // 43e: lxor
      // 43f: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: newarray 10
      // 446: dup
      // 447: bipush 0
      // 448: sipush 6716
      // 44b: ldc2_w 7091151163500108195
      // 44e: lload 1
      // 44f: lxor
      // 450: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 455: iastore
      // 456: dup
      // 457: bipush 1
      // 458: sipush 15567
      // 45b: ldc2_w 2499868656539058012
      // 45e: lload 1
      // 45f: lxor
      // 460: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 465: iastore
      // 466: dup
      // 467: bipush 2
      // 468: sipush 29977
      // 46b: ldc2_w 7436615930484192914
      // 46e: lload 1
      // 46f: lxor
      // 470: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: iastore
      // 476: dup
      // 477: bipush 3
      // 478: sipush 917
      // 47b: ldc2_w 8329708007521845251
      // 47e: lload 1
      // 47f: lxor
      // 480: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 485: iastore
      // 486: dup
      // 487: bipush 4
      // 488: sipush 26765
      // 48b: ldc2_w 6516543631626038044
      // 48e: lload 1
      // 48f: lxor
      // 490: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 495: iastore
      // 496: dup
      // 497: bipush 5
      // 498: sipush 17623
      // 49b: ldc2_w 2332678055852361545
      // 49e: lload 1
      // 49f: lxor
      // 4a0: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a5: iastore
      // 4a6: invokestatic a/N9.N ([I)La/N9;
      // 4a9: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 4ac: ldc2_w 0.01
      // 4af: invokevirtual a/bN.N (D)La/bN;
      // 4b2: ldc2_w 2.0
      // 4b5: invokevirtual a/bN.j (D)La/bN;
      // 4b8: ldc2_w 5.0
      // 4bb: invokevirtual a/bN.B (D)La/bN;
      // 4be: ldc2_w 3.0
      // 4c1: invokevirtual a/bN.F (D)La/bN;
      // 4c4: putfield a/UW.b La/bN;
      // 4c7: aload 0
      // 4c8: new a/HI
      // 4cb: dup
      // 4cc: aload 0
      // 4cd: invokespecial a/HI.<init> (La/UW;)V
      // 4d0: putfield a/UW.w La/HI;
      // 4d3: aload 0
      // 4d4: new a/HY
      // 4d7: dup
      // 4d8: aload 0
      // 4d9: invokespecial a/HY.<init> (La/UW;)V
      // 4dc: putfield a/UW.N La/HY;
      // 4df: aload 0
      // 4e0: new a/AR
      // 4e3: dup
      // 4e4: aload 0
      // 4e5: invokedynamic getAsBoolean ()Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/UW.lambda$new$0 ()Z, ()Z ]
      // 4ea: invokespecial a/AR.<init> (La/xr;Ljava/util/function/BooleanSupplier;)V
      // 4ed: putfield a/UW.g La/AR;
      // 4f0: aload 0
      // 4f1: new a/AQ
      // 4f4: dup
      // 4f5: aload 0
      // 4f6: sipush 1097
      // 4f9: ldc2_w 4904883501889488850
      // 4fc: lload 1
      // 4fd: lxor
      // 4fe: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 503: newarray 10
      // 505: dup
      // 506: bipush 0
      // 507: sipush 1138
      // 50a: ldc2_w 7442234319064172517
      // 50d: lload 1
      // 50e: lxor
      // 50f: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 514: iastore
      // 515: dup
      // 516: bipush 1
      // 517: sipush 917
      // 51a: ldc2_w 8329708007521845251
      // 51d: lload 1
      // 51e: lxor
      // 51f: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 524: iastore
      // 525: dup
      // 526: bipush 2
      // 527: sipush 29977
      // 52a: ldc2_w 7436615930484192914
      // 52d: lload 1
      // 52e: lxor
      // 52f: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: iastore
      // 535: dup
      // 536: bipush 3
      // 537: sipush 26503
      // 53a: ldc2_w 6250815996990809088
      // 53d: lload 1
      // 53e: lxor
      // 53f: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 544: iastore
      // 545: dup
      // 546: bipush 4
      // 547: sipush 4524
      // 54a: ldc2_w 4889888943738065442
      // 54d: lload 1
      // 54e: lxor
      // 54f: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 554: iastore
      // 555: dup
      // 556: bipush 5
      // 557: sipush 15567
      // 55a: ldc2_w 2499868656539058012
      // 55d: lload 1
      // 55e: lxor
      // 55f: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 564: iastore
      // 565: dup
      // 566: sipush 6569
      // 569: ldc2_w 7805295873260034598
      // 56c: lload 1
      // 56d: lxor
      // 56e: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 573: sipush 27658
      // 576: ldc2_w 7549503022877339535
      // 579: lload 1
      // 57a: lxor
      // 57b: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 580: iastore
      // 581: dup
      // 582: sipush 16616
      // 585: ldc2_w 6323029122471314288
      // 588: lload 1
      // 589: lxor
      // 58a: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58f: sipush 5500
      // 592: ldc2_w 1863210333487142636
      // 595: lload 1
      // 596: lxor
      // 597: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59c: iastore
      // 59d: dup
      // 59e: sipush 4372
      // 5a1: ldc2_w 5651845533181186717
      // 5a4: lload 1
      // 5a5: lxor
      // 5a6: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ab: sipush 2758
      // 5ae: ldc2_w 5381691681342949707
      // 5b1: lload 1
      // 5b2: lxor
      // 5b3: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b8: iastore
      // 5b9: dup
      // 5ba: sipush 29085
      // 5bd: ldc2_w 7667306289449693735
      // 5c0: lload 1
      // 5c1: lxor
      // 5c2: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c7: sipush 16653
      // 5ca: ldc2_w 5131603923566707340
      // 5cd: lload 1
      // 5ce: lxor
      // 5cf: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d4: iastore
      // 5d5: dup
      // 5d6: sipush 14806
      // 5d9: ldc2_w 5657493805542095450
      // 5dc: lload 1
      // 5dd: lxor
      // 5de: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e3: sipush 16653
      // 5e6: ldc2_w 5131603923566707340
      // 5e9: lload 1
      // 5ea: lxor
      // 5eb: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f0: iastore
      // 5f1: dup
      // 5f2: sipush 28517
      // 5f5: ldc2_w 9103956419149982945
      // 5f8: lload 1
      // 5f9: lxor
      // 5fa: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ff: sipush 14765
      // 602: ldc2_w 7130823423700843054
      // 605: lload 1
      // 606: lxor
      // 607: invokedynamic l (IJ)I bsm=a/UW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60c: iastore
      // 60d: invokestatic a/N9.N ([I)La/N9;
      // 610: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 613: putfield a/UW.n La/AQ;
      // 616: aload 0
      // 617: new java/util/HashMap
      // 61a: dup
      // 61b: invokespecial java/util/HashMap.<init> ()V
      // 61e: putfield a/UW.v Ljava/util/Map;
      // 621: aload 0
      // 622: new a/Ou
      // 625: dup
      // 626: aload 0
      // 627: invokespecial a/Ou.<init> (La/UW;)V
      // 62a: putfield a/UW.U La/Ou;
      // 62d: aload 0
      // 62e: getfield a/UW.w La/HI;
      // 631: invokevirtual a/HI.m ()La/HW;
      // 634: pop
      // 635: aload 0
      // 636: getfield a/UW.b La/bN;
      // 639: aload 0
      // 63a: invokedynamic get (La/UW;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/UW.lambda$new$1 ()Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 63f: invokevirtual a/bN.P (Ljava/util/function/Supplier;)La/AY;
      // 642: pop
      // 643: aload 0
      // 644: getfield a/UW.h La/bZ;
      // 647: aload 0
      // 648: invokedynamic run (La/UW;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/UW.z ()V, ()V ]
      // 64d: invokevirtual a/bZ.Z (Ljava/lang/Runnable;)La/AY;
      // 650: pop
      // 651: aload 3
      // 652: ifnull 686
      // 655: ldc2_w 2864895269705238697
      // 658: lload 1
      // 659: invokedynamic r (JJ)Z bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65e: ifeq 67c
      // 661: goto 66e
      // 664: ldc2_w 2865226203151596211
      // 667: lload 1
      // 668: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66d: athrow
      // 66e: bipush 0
      // 66f: goto 67d
      // 672: ldc2_w 2865226203151596211
      // 675: lload 1
      // 676: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67b: athrow
      // 67c: bipush 1
      // 67d: ldc2_w 2865186166263833213
      // 680: lload 1
      // 681: invokedynamic r (ZJJ)V bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 686: return
      // try (504 -> 758): 759 a/Pl
      // try (754 -> 765): 765 a/Pl
   }

   @Override
   public void W() {
      super.W();
      this.o();
   }

   @EventHandler
   public void y(Yw param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UW.c J
      // 03: ldc2_w 13180294095036
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3870924987549650193
      // 0b: lload 2
      // 0c: invokedynamic r (JJ)[La/AY; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 38
      // 19: invokevirtual a/UW.k ()Z
      // 1c: ifne 37
      // 1f: goto 2c
      // 22: ldc2_w -3871109709651241161
      // 25: lload 2
      // 26: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: return
      // 2d: ldc2_w -3871109709651241161
      // 30: lload 2
      // 31: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: bipush 0
      // 39: anewarray 369
      // 3c: invokevirtual a/UW.m ([Ljava/lang/Object;)La/HW;
      // 3f: aload 0
      // 40: getfield a/UW.U La/Ou;
      // 43: invokevirtual a/HW.g (La/Ou;)V
      // 46: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.Q;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return null;
   }

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UW.c J
      // 03: ldc2_w 115493592109853
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 84710818771135
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w -5051115954430541490
      // 16: lload 4
      // 18: invokedynamic r (JJ)[La/AY; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 8
      // 1f: aload 0
      // 20: aload 8
      // 22: ifnonnull 4a
      // 25: invokevirtual a/UW.k ()Z
      // 28: ifne 49
      // 2b: goto 39
      // 2e: ldc2_w -5051230308324907882
      // 31: lload 4
      // 33: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: invokevirtual a/UW.o ()V
      // 3d: return
      // 3e: ldc2_w -5051230308324907882
      // 41: lload 4
      // 43: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: bipush 0
      // 4b: anewarray 369
      // 4e: invokevirtual a/UW.m ([Ljava/lang/Object;)La/HW;
      // 51: astore 9
      // 53: aload 8
      // 55: ifnonnull b0
      // 58: aload 0
      // 59: getfield a/UW.U La/Ou;
      // 5c: aload 2
      // 5d: invokevirtual a/J.q ()F
      // 60: invokevirtual a/Ou.c (F)V
      // 63: aload 9
      // 65: invokevirtual a/HW.G ()Z
      // 68: ifeq a7
      // 6b: goto 79
      // 6e: ldc2_w -5051230308324907882
      // 71: lload 4
      // 73: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 0
      // 7a: aload 2
      // 7b: aload 9
      // 7d: lload 6
      // 7f: bipush 3
      // 80: anewarray 369
      // 83: dup_x2
      // 84: dup_x2
      // 85: pop
      // 86: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 89: bipush 2
      // 8a: swap
      // 8b: aastore
      // 8c: dup_x1
      // 8d: swap
      // 8e: bipush 1
      // 8f: swap
      // 90: aastore
      // 91: dup_x1
      // 92: swap
      // 93: bipush 0
      // 94: swap
      // 95: aastore
      // 96: invokevirtual a/UW.j ([Ljava/lang/Object;)V
      // 99: goto a7
      // 9c: ldc2_w -5051230308324907882
      // 9f: lload 4
      // a1: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: athrow
      // a7: aload 9
      // a9: aload 0
      // aa: getfield a/UW.U La/Ou;
      // ad: invokevirtual a/HW.N (La/Ou;)V
      // b0: return
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 27): 27 a/Pl
      // try (36 -> 46): 47 a/Pl
      // try (38 -> 75): 76 a/Pl
   }

   public void o() {
      this.v.clear();
      this.z();
   }

   public long F() {
      return (long)(125.0F * this.b.O());
   }

   public boolean W(CEs param1, Gr param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UW.c J
      // 003: ldc2_w 109052094012143
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -1147046908720101188
      // 00b: lload 3
      // 00c: invokedynamic r (JJ)[La/AY; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 1
      // 014: getstatic a/an.L La/mx;
      // 017: invokeinterface a/mx.B ()La/z1; 1
      // 01c: if_acmpne 055
      // 01f: aload 0
      // 020: getfield a/UW.r La/rR;
      // 023: aload 5
      // 025: ifnonnull 081
      // 028: goto 035
      // 02b: ldc2_w -1147178855094538908
      // 02e: lload 3
      // 02f: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: invokevirtual a/rR.P ()Z
      // 038: ifne 07d
      // 03b: goto 048
      // 03e: ldc2_w -1147178855094538908
      // 041: lload 3
      // 042: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: goto 071
      // 04b: ldc2_w -1147178855094538908
      // 04e: lload 3
      // 04f: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 0
      // 056: aload 5
      // 058: ifnonnull 07e
      // 05b: getfield a/UW.s La/rR;
      // 05e: invokevirtual a/rR.P ()Z
      // 061: ifne 07d
      // 064: goto 071
      // 067: ldc2_w -1147178855094538908
      // 06a: lload 3
      // 06b: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: bipush 0
      // 072: ireturn
      // 073: ldc2_w -1147178855094538908
      // 076: lload 3
      // 077: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 0
      // 07e: getfield a/UW.d La/rR;
      // 081: aload 5
      // 083: ifnonnull 0d0
      // 086: invokevirtual a/rR.P ()Z
      // 089: ifne 0cc
      // 08c: goto 099
      // 08f: ldc2_w -1147178855094538908
      // 092: lload 3
      // 093: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 2
      // 09a: aload 1
      // 09b: invokevirtual a/Gr.V (La/CEs;)Z
      // 09e: aload 5
      // 0a0: ifnonnull 0d3
      // 0a3: goto 0b0
      // 0a6: ldc2_w -1147178855094538908
      // 0a9: lload 3
      // 0aa: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: ifeq 0cc
      // 0b3: goto 0c0
      // 0b6: ldc2_w -1147178855094538908
      // 0b9: lload 3
      // 0ba: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: bipush 0
      // 0c1: ireturn
      // 0c2: ldc2_w -1147178855094538908
      // 0c5: lload 3
      // 0c6: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 0
      // 0cd: getfield a/UW.k La/rR;
      // 0d0: invokevirtual a/rR.P ()Z
      // 0d3: aload 5
      // 0d5: ifnonnull 111
      // 0d8: ifne 110
      // 0db: goto 0e8
      // 0de: ldc2_w -1147178855094538908
      // 0e1: lload 3
      // 0e2: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 1
      // 0e9: invokeinterface a/CEs.p ()Z 1
      // 0ee: aload 5
      // 0f0: ifnonnull 111
      // 0f3: goto 100
      // 0f6: ldc2_w -1147178855094538908
      // 0f9: lload 3
      // 0fa: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: ifne 114
      // 103: goto 110
      // 106: ldc2_w -1147178855094538908
      // 109: lload 3
      // 10a: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: bipush 1
      // 111: goto 115
      // 114: bipush 0
      // 115: ireturn
      // try (8 -> 16): 17 a/Pl
      // try (12 -> 23): 24 a/Pl
      // try (21 -> 29): 29 a/Pl
      // try (33 -> 39): 40 a/Pl
      // try (36 -> 46): 46 a/Pl
      // try (52 -> 56): 57 a/Pl
      // try (54 -> 66): 67 a/Pl
      // try (61 -> 72): 73 a/Pl
      // try (71 -> 79): 79 a/Pl
      // try (86 -> 89): 90 a/Pl
      // try (88 -> 98): 99 a/Pl
      // try (94 -> 104): 105 a/Pl
   }

   public boolean b(CEs param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UW.c J
      // 03: ldc2_w 111339117990627
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8653904747365384368
      // 0b: lload 2
      // 0c: invokedynamic r (JJ)[La/AY; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: getstatic a/an.L La/mx;
      // 17: invokeinterface a/mx.B ()La/z1; 1
      // 1c: if_acmpne 51
      // 1f: invokestatic a/ia.N ()La/ia;
      // 22: invokeinterface a/ia.L ()La/QK; 1
      // 27: invokeinterface a/QK.e ()La/BG; 1
      // 2c: invokevirtual a/BG.e ()Z
      // 2f: aload 4
      // 31: ifnonnull 52
      // 34: goto 41
      // 37: ldc2_w 8653772809606047080
      // 3a: lload 2
      // 3b: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: ifne 55
      // 44: goto 51
      // 47: ldc2_w 8653772809606047080
      // 4a: lload 2
      // 4b: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: bipush 1
      // 52: goto 56
      // 55: bipush 0
      // 56: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (12 -> 24): 25 a/Pl
   }

   private void j(Object[] param1) {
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
      // 004: checkcast a/J
      // 007: astore 3
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: pop
      // 014: getstatic a/UW.c J
      // 017: lload 4
      // 019: lxor
      // 01a: lstore 4
      // 01c: lload 4
      // 01e: dup2
      // 01f: ldc2_w 111743382711632
      // 022: lxor
      // 023: lstore 6
      // 025: dup2
      // 026: ldc2_w 47841543683164
      // 029: lxor
      // 02a: lstore 8
      // 02c: dup2
      // 02d: ldc2_w 132395568211903
      // 030: lxor
      // 031: dup2
      // 032: bipush 32
      // 034: lushr
      // 035: l2i
      // 036: istore 10
      // 038: dup2
      // 039: bipush 32
      // 03b: lshl
      // 03c: bipush 40
      // 03e: lushr
      // 03f: l2i
      // 040: istore 11
      // 042: dup2
      // 043: bipush 56
      // 045: lshl
      // 046: bipush 56
      // 048: lushr
      // 049: l2i
      // 04a: istore 12
      // 04c: pop2
      // 04d: pop2
      // 04e: getstatic a/an.L La/mx;
      // 051: invokeinterface a/mx.j ()La/CE2; 1
      // 056: invokeinterface a/CE2.d ()Ljava/util/List; 1
      // 05b: astore 14
      // 05d: ldc2_w -2044388868930184440
      // 060: lload 4
      // 062: invokedynamic r (JJ)[La/AY; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: aload 0
      // 068: getfield a/UW.v Ljava/util/Map;
      // 06b: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
      // 070: lload 8
      // 072: aload 3
      // 073: invokedynamic test (JLa/J;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/UW.lambda$trackPositions$0 (JLa/J;La/CEs;)Z, (La/CEs;)Z ]
      // 078: invokeinterface java/util/Set.removeIf (Ljava/util/function/Predicate;)Z 2
      // 07d: pop
      // 07e: aload 0
      // 07f: getfield a/UW.U La/Ou;
      // 082: invokevirtual a/Ou.c ()J
      // 085: lstore 15
      // 087: aload 0
      // 088: invokevirtual a/UW.F ()J
      // 08b: lstore 17
      // 08d: invokestatic a/_P.l ()La/Gr;
      // 090: astore 19
      // 092: astore 13
      // 094: aload 14
      // 096: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 09b: astore 20
      // 09d: aload 20
      // 09f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a4: ifeq 23e
      // 0a7: aload 20
      // 0a9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ae: checkcast a/CEs
      // 0b1: astore 21
      // 0b3: aload 0
      // 0b4: aload 13
      // 0b6: ifnonnull 0fb
      // 0b9: aload 21
      // 0bb: aload 19
      // 0bd: invokevirtual a/UW.W (La/CEs;La/Gr;)Z
      // 0c0: ifne 0e4
      // 0c3: goto 0d1
      // 0c6: ldc2_w -2044520813660455216
      // 0c9: lload 4
      // 0cb: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: aload 13
      // 0d3: ifnull 09d
      // 0d6: goto 0e4
      // 0d9: ldc2_w -2044520813660455216
      // 0dc: lload 4
      // 0de: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 0
      // 0e5: getfield a/UW.v Ljava/util/Map;
      // 0e8: aload 21
      // 0ea: iload 10
      // 0ec: iload 11
      // 0ee: iload 12
      // 0f0: i2b
      // 0f1: invokedynamic apply (IIB)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/UW.lambda$trackPositions$1 (IIBLa/CEs;)Ljava/util/List;, (La/CEs;)Ljava/util/List; ]
      // 0f6: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 0fb: checkcast java/util/List
      // 0fe: astore 22
      // 100: aload 21
      // 102: aload 0
      // 103: getfield a/UW.U La/Ou;
      // 106: invokevirtual a/Ou.l ()F
      // 109: invokeinterface a/CEs.h (F)La/mz; 2
      // 10e: astore 23
      // 110: aconst_null
      // 111: astore 24
      // 113: aload 22
      // 115: aload 13
      // 117: ifnonnull 17d
      // 11a: invokeinterface java/util/List.isEmpty ()Z 1
      // 11f: ifne 16d
      // 122: goto 130
      // 125: ldc2_w -2044520813660455216
      // 128: lload 4
      // 12a: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: aload 22
      // 132: lload 4
      // 134: lconst_1
      // 135: lcmp
      // 136: iflt 17d
      // 139: aload 13
      // 13b: ifnonnull 17d
      // 13e: goto 14c
      // 141: ldc2_w -2044520813660455216
      // 144: lload 4
      // 146: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 151: checkcast a/HZ
      // 154: invokevirtual a/HZ.DG ()La/mz;
      // 157: aload 23
      // 159: invokevirtual a/mz.equals (Ljava/lang/Object;)Z
      // 15c: ifne 213
      // 15f: goto 16d
      // 162: ldc2_w -2044520813660455216
      // 165: lload 4
      // 167: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: aload 22
      // 16f: goto 17d
      // 172: ldc2_w -2044520813660455216
      // 175: lload 4
      // 177: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: aload 13
      // 17f: ifnonnull 1ae
      // 182: invokeinterface java/util/List.isEmpty ()Z 1
      // 187: ifeq 1a7
      // 18a: goto 198
      // 18d: ldc2_w -2044520813660455216
      // 190: lload 4
      // 192: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: aconst_null
      // 199: goto 1b4
      // 19c: ldc2_w -2044520813660455216
      // 19f: lload 4
      // 1a1: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: aload 22
      // 1a9: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 1ae: checkcast a/HZ
      // 1b1: invokevirtual a/HZ.DG ()La/mz;
      // 1b4: astore 24
      // 1b6: aload 24
      // 1b8: lconst_1
      // 1b9: lload 4
      // 1bb: lcmp
      // 1bc: ifgt 1d7
      // 1bf: aload 13
      // 1c1: ifnonnull 1d7
      // 1c4: ifnull 200
      // 1c7: goto 1d5
      // 1ca: ldc2_w -2044520813660455216
      // 1cd: lload 4
      // 1cf: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: aload 24
      // 1d7: aload 23
      // 1d9: invokevirtual a/mz.Q (La/mz;)D
      // 1dc: ldc2_w 256.0
      // 1df: dcmpl
      // 1e0: aload 13
      // 1e2: ifnonnull 212
      // 1e5: ifle 200
      // 1e8: goto 1f6
      // 1eb: ldc2_w -2044520813660455216
      // 1ee: lload 4
      // 1f0: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/UW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: athrow
      // 1f6: aload 22
      // 1f8: invokeinterface java/util/List.clear ()V 1
      // 1fd: aconst_null
      // 1fe: astore 24
      // 200: aload 22
      // 202: new a/HZ
      // 205: dup
      // 206: aload 23
      // 208: lload 15
      // 20a: invokespecial a/HZ.<init> (La/mz;J)V
      // 20d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 212: pop
      // 213: aload 22
      // 215: lload 6
      // 217: lload 15
      // 219: lload 17
      // 21b: invokedynamic test (JJJ)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/UW.lambda$trackPositions$2 (JJJLa/HZ;)Z, (La/HZ;)Z ]
      // 220: invokeinterface java/util/List.removeIf (Ljava/util/function/Predicate;)Z 2
      // 225: pop
      // 226: aload 13
      // 228: aload 1
      // 229: bipush 1
      // 22a: aaload
      // 22b: checkcast a/HW
      // 22e: aload 0
      // 22f: getfield a/UW.U La/Ou;
      // 232: aload 21
      // 234: aload 22
      // 236: aload 24
      // 238: invokevirtual a/HW.B (La/Ou;La/CEs;Ljava/util/List;La/mz;)V
      // 23b: ifnull 09d
      // 23e: lconst_1
      // 23f: lload 4
      // 241: lcmp
      // 242: ifgt 09d
      // 245: return
      // try (85 -> 92): 93 a/Pl
      // try (88 -> 99): 100 a/Pl
      // try (123 -> 128): 129 a/Pl
      // try (126 -> 140): 141 a/Pl
      // try (133 -> 151): 152 a/Pl
      // try (145 -> 157): 158 a/Pl
      // try (162 -> 166): 167 a/Pl
      // try (164 -> 173): 173 a/Pl
      // try (182 -> 190): 191 a/Pl
      // try (196 -> 203): 204 a/Pl
   }

   private void z() {
      this.f.forEach(HW::D);
   }

   private HW m(Object[] var1) {
      return this.f.get(this.h.X());
   }

   @Generated
   public List<HW> z() {
      return this.f;
   }

   @Generated
   public bZ S() {
      return this.h;
   }

   @Generated
   public bu o() {
      return this.a;
   }

   @Generated
   public rR o() {
      return this.s;
   }

   @Generated
   public rR V() {
      return this.d;
   }

   @Generated
   public rR t() {
      return this.k;
   }

   @Generated
   public rR i() {
      return this.r;
   }

   @Generated
   public AG Y() {
      return this.q;
   }

   @Generated
   public bN U() {
      return this.b;
   }

   @Generated
   public HI k() {
      return this.w;
   }

   @Generated
   public HY Y() {
      return this.N;
   }

   @Generated
   public AR O() {
      return this.g;
   }

   @Generated
   public AQ q() {
      return this.n;
   }

   @Generated
   public Map<CEs, List<HZ>> p() {
      return this.v;
   }

   @Generated
   public Ou o() {
      return this.U;
   }

   public static void v(AY[] var0) {
      L = var0;
   }

   public static AY[] n() {
      return L;
   }

   static {
      long var11 = c ^ 56864906795440L;
      a();
      b<"r">(null, 8307999903095224048L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[35];
      int var3 = 0;
      String var4 = "÷}ª_\u0002\u007f\u0007\t{\u0088ñ é·ÙR.v\u0090SX÷\u0099¼×\u008a\u0080f'²$+©q£!\u009bÄ\u008b\u0088¾ª\u0096ÕÃÌ\"yì;_E(ÉÆÞ¤æ\\Ë0óQÏ\\,cé\u0086g$vÕåôØ\u000fµÈ¶\\}+kDÆ@ÛÈ)\u0087°¡?\t\u0092À0+·2Ö¥±t\u0007GÞ´ÑN@\u0001\u000bF\u0088Î\u0088H\u007f¡Æ?\u0082_khM¬Î\u009eÿJÍv\u008e\u000b$Õe\u0000é1W{\u0088\u0097\u007fí[\u000eÌ&¢c/¦ëÿÓl?7±Øu¡\u008cÞ±¿\u0094&;\u0080\u0012: \u0082\u0016\u008c\u0012b4Íyá´çó\u0096\roCÑÞÙ\r\u0091o¸`yu¶Ù)\u0001eçQ\\ê±]Ä\u0019\u009bÝYSR¨~\u001ecþ(8\u0014Ë$f¬5:4\u0085Úæ\\;º§H*ÿ\t(ý\u0099x¨V\u0094\u008dty\u0015m¦Ä\u0081\u008e";
      int var5 = "÷}ª_\u0002\u007f\u0007\t{\u0088ñ é·ÙR.v\u0090SX÷\u0099¼×\u008a\u0080f'²$+©q£!\u009bÄ\u008b\u0088¾ª\u0096ÕÃÌ\"yì;_E(ÉÆÞ¤æ\\Ë0óQÏ\\,cé\u0086g$vÕåôØ\u000fµÈ¶\\}+kDÆ@ÛÈ)\u0087°¡?\t\u0092À0+·2Ö¥±t\u0007GÞ´ÑN@\u0001\u000bF\u0088Î\u0088H\u007f¡Æ?\u0082_khM¬Î\u009eÿJÍv\u008e\u000b$Õe\u0000é1W{\u0088\u0097\u007fí[\u000eÌ&¢c/¦ëÿÓl?7±Øu¡\u008cÞ±¿\u0094&;\u0080\u0012: \u0082\u0016\u008c\u0012b4Íyá´çó\u0096\roCÑÞÙ\r\u0091o¸`yu¶Ù)\u0001eçQ\\ê±]Ä\u0019\u009bÝYSR¨~\u001ecþ(8\u0014Ë$f¬5:4\u0085Úæ\\;º§H*ÿ\t(ý\u0099x¨V\u0094\u008dty\u0015m¦Ä\u0081\u008e"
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
                     j = var6;
                     l = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "~×\u0095½Ö\u0095ªS\u009cò¼VJ\nBé";
                  var5 = "~×\u0095½Ö\u0095ªS\u009cò¼VJ\nBé".length();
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9307;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = l.get(var14);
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
      long var5 = j[var3];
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
      Object[] var9 = (Object[])o.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            o.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UW", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = l.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/UW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      }

      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 16;
         case 1 -> 47;
         case 2 -> 27;
         case 3 -> 58;
         case 4 -> 10;
         case 5 -> 7;
         case 6 -> 4;
         case 7 -> 29;
         case 8 -> 59;
         case 9 -> 25;
         case 10 -> 36;
         case 11 -> 38;
         case 12 -> 12;
         case 13 -> 19;
         case 14 -> 21;
         case 15 -> 9;
         case 16 -> 42;
         case 17 -> 49;
         case 18 -> 52;
         case 19 -> 62;
         case 20 -> 63;
         case 21 -> 28;
         case 22 -> 51;
         case 23 -> 35;
         case 24 -> 18;
         case 25 -> 60;
         case 26 -> 41;
         case 27 -> 30;
         case 28 -> 23;
         case 29 -> 40;
         case 30 -> 8;
         case 31 -> 15;
         case 32 -> 0;
         case 33 -> 61;
         case 34 -> 2;
         case 35 -> 1;
         case 36 -> 50;
         case 37 -> 17;
         case 38 -> 57;
         case 39 -> 37;
         case 40 -> 5;
         case 41 -> 13;
         case 42 -> 56;
         case 43 -> 14;
         case 44 -> 45;
         case 45 -> 32;
         case 46 -> 24;
         case 47 -> 39;
         case 48 -> 54;
         case 49 -> 6;
         case 50 -> 44;
         case 51 -> 53;
         case 52 -> 55;
         case 53 -> 3;
         case 54 -> 20;
         case 55 -> 46;
         case 56 -> 26;
         case 57 -> 48;
         case 58 -> 34;
         case 59 -> 43;
         case 60 -> 22;
         case 61 -> 33;
         case 62 -> 31;
         default -> 11;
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

      u[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      p[0] = "\u000f\"iz";
      p[1] = "E\u0001blS\f%";
      p[2] = void.class;
      u[2] = "java/lang/Void";
      p[3] = "FJ<x\u0018\u001d&";
      p[4] = "V0'~";
      p[5] = "*{Jm";
      p[6] = boolean.class;
      u[6] = "java/lang/Boolean";
      p[7] = "ay\u001e.Jvjv\u000fa+xa}\u000b;";
      p[8] = "Oh\\\u0002\u001c^Mn\u0002\\~Wt0FBEE\u0006<OL\u0017/MnZR\u0007_\u0018w\u0002W~";
      p[9] = "\u000fd*g`:I=x\tq@\t7u2e\u007f\u000b%&8\u0018{_8,t'yMk&\t";
      p[10] = "l[He>\u000e*\u0002\u001a\u000b8tkY\te-I1^DnFM3\u0002\u0015r6\u0018*Z\u0010\u000b";
      p[11] = "pfQq\"y6?\u0003\u001f<\u0003wd\u0010q1>-c]zZ";
      p[12] = "HG8\u00118%JAfOZ4s\u001f\"Qa>\u0001\u0013+_3T";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4], false, UW.class.getClassLoader());
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = u[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            p[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  p[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(512462409534929L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = u[var4];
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
            p[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(512462409534929L, 0L);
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
                  p[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(512462409534929L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 165 && var8 != 255 && var8 != 238 && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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
         throw new RuntimeException("a/UW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
