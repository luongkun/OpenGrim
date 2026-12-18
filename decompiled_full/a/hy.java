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

public class hy extends xC {
   private final bu u;
   private final rR a;
   private final rR d;
   private final rR k;
   private final bZ r;
   private final ri E;
   private final ri R;
   private final bN j;
   private final AV h;
   private final ON z;
   private Qk g;
   private Sk l;
   private int I;
   private int O;
   private int S;
   private boolean b;
   private static String n;
   private static long c;
   private static long[] f;
   private static ConcurrentMap o;
   private static Map p;
   private static Object[] q;
   private static String[] s;

   public hy() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hy.c J
      // 003: ldc2_w 29553226127965
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: sipush 8190
      // 00c: ldc2_w 2893057367436519677
      // 00f: lload 1
      // 010: lxor
      // 011: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: bipush 0
      // 017: getstatic a/zO.c La/zO;
      // 01a: invokestatic a/eu.B (IZLa/zO;)La/eu;
      // 01d: invokespecial a/xC.<init> (La/eu;)V
      // 020: aload 0
      // 021: new a/bu
      // 024: dup
      // 025: aload 0
      // 026: sipush 6199
      // 029: ldc2_w 732416442090221374
      // 02c: lload 1
      // 02d: lxor
      // 02e: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: newarray 10
      // 035: dup
      // 036: bipush 0
      // 037: sipush 20330
      // 03a: ldc2_w 1064746190653569143
      // 03d: lload 1
      // 03e: lxor
      // 03f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: iastore
      // 045: dup
      // 046: bipush 1
      // 047: sipush 4540
      // 04a: ldc2_w 6651687870462781098
      // 04d: lload 1
      // 04e: lxor
      // 04f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: iastore
      // 055: dup
      // 056: bipush 2
      // 057: sipush 17995
      // 05a: ldc2_w 3121823737681326418
      // 05d: lload 1
      // 05e: lxor
      // 05f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: iastore
      // 065: dup
      // 066: bipush 3
      // 067: sipush 27948
      // 06a: ldc2_w 2226527212034005537
      // 06d: lload 1
      // 06e: lxor
      // 06f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: iastore
      // 075: dup
      // 076: bipush 4
      // 077: sipush 3563
      // 07a: ldc2_w 4217059739289385722
      // 07d: lload 1
      // 07e: lxor
      // 07f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: iastore
      // 085: dup
      // 086: bipush 5
      // 087: sipush 18313
      // 08a: ldc2_w 5140979887610343566
      // 08d: lload 1
      // 08e: lxor
      // 08f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: iastore
      // 095: dup
      // 096: sipush 24281
      // 099: ldc2_w 680273454702242265
      // 09c: lload 1
      // 09d: lxor
      // 09e: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: sipush 23027
      // 0a6: ldc2_w 2586802785208708863
      // 0a9: lload 1
      // 0aa: lxor
      // 0ab: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: iastore
      // 0b1: ldc2_w 8842763218011559148
      // 0b4: lload 1
      // 0b5: invokedynamic u (Ljava/lang/Object;JJ)La/N9; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: invokespecial a/bu.<init> (La/xr;La/N9;)V
      // 0bd: putfield a/hy.u La/bu;
      // 0c0: ldc2_w 8844764383835576466
      // 0c3: lload 1
      // 0c4: invokedynamic u (JJ)Ljava/lang/String; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: aload 0
      // 0ca: new a/rR
      // 0cd: dup
      // 0ce: aload 0
      // 0cf: getfield a/hy.u La/bu;
      // 0d2: sipush 22784
      // 0d5: ldc2_w 1539523800860044802
      // 0d8: lload 1
      // 0d9: lxor
      // 0da: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: newarray 10
      // 0e1: dup
      // 0e2: bipush 0
      // 0e3: sipush 8515
      // 0e6: ldc2_w 3936842222549325400
      // 0e9: lload 1
      // 0ea: lxor
      // 0eb: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: iastore
      // 0f1: dup
      // 0f2: bipush 1
      // 0f3: sipush 19805
      // 0f6: ldc2_w 6994266321177328200
      // 0f9: lload 1
      // 0fa: lxor
      // 0fb: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: iastore
      // 101: dup
      // 102: bipush 2
      // 103: sipush 18519
      // 106: ldc2_w 2745020433189322585
      // 109: lload 1
      // 10a: lxor
      // 10b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: iastore
      // 111: dup
      // 112: bipush 3
      // 113: sipush 4540
      // 116: ldc2_w 6651687870462781098
      // 119: lload 1
      // 11a: lxor
      // 11b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: iastore
      // 121: dup
      // 122: bipush 4
      // 123: sipush 416
      // 126: ldc2_w 6090012608727545527
      // 129: lload 1
      // 12a: lxor
      // 12b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: iastore
      // 131: dup
      // 132: bipush 5
      // 133: sipush 17653
      // 136: ldc2_w 5379097505776645098
      // 139: lload 1
      // 13a: lxor
      // 13b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: iastore
      // 141: dup
      // 142: sipush 24281
      // 145: ldc2_w 680273454702242265
      // 148: lload 1
      // 149: lxor
      // 14a: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: sipush 5892
      // 152: ldc2_w 1581684440346320919
      // 155: lload 1
      // 156: lxor
      // 157: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: iastore
      // 15d: dup
      // 15e: sipush 6199
      // 161: ldc2_w 732416442090221374
      // 164: lload 1
      // 165: lxor
      // 166: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: sipush 18519
      // 16e: ldc2_w 2745020433189322585
      // 171: lload 1
      // 172: lxor
      // 173: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: iastore
      // 179: dup
      // 17a: sipush 25098
      // 17d: ldc2_w 1368884933325788428
      // 180: lload 1
      // 181: lxor
      // 182: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: sipush 27948
      // 18a: ldc2_w 2226527212034005537
      // 18d: lload 1
      // 18e: lxor
      // 18f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: iastore
      // 195: dup
      // 196: sipush 294
      // 199: ldc2_w 5141756860111222316
      // 19c: lload 1
      // 19d: lxor
      // 19e: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: sipush 19805
      // 1a6: ldc2_w 6994266321177328200
      // 1a9: lload 1
      // 1aa: lxor
      // 1ab: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: iastore
      // 1b1: ldc2_w 8842763218011559148
      // 1b4: lload 1
      // 1b5: invokedynamic u (Ljava/lang/Object;JJ)La/N9; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 1bd: ldc2_w 8829753397963123565
      // 1c0: lload 1
      // 1c1: invokedynamic w (Ljava/lang/Object;JJ)La/rR; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: putfield a/hy.a La/rR;
      // 1c9: aload 0
      // 1ca: new a/rR
      // 1cd: dup
      // 1ce: aload 0
      // 1cf: getfield a/hy.u La/bu;
      // 1d2: sipush 8402
      // 1d5: ldc2_w 513178983174068183
      // 1d8: lload 1
      // 1d9: lxor
      // 1da: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: newarray 10
      // 1e1: dup
      // 1e2: bipush 0
      // 1e3: sipush 8515
      // 1e6: ldc2_w 3936842222549325400
      // 1e9: lload 1
      // 1ea: lxor
      // 1eb: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: iastore
      // 1f1: dup
      // 1f2: bipush 1
      // 1f3: sipush 19805
      // 1f6: ldc2_w 6994266321177328200
      // 1f9: lload 1
      // 1fa: lxor
      // 1fb: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: iastore
      // 201: dup
      // 202: bipush 2
      // 203: sipush 18519
      // 206: ldc2_w 2745020433189322585
      // 209: lload 1
      // 20a: lxor
      // 20b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: iastore
      // 211: dup
      // 212: bipush 3
      // 213: sipush 4540
      // 216: ldc2_w 6651687870462781098
      // 219: lload 1
      // 21a: lxor
      // 21b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: iastore
      // 221: dup
      // 222: bipush 4
      // 223: sipush 416
      // 226: ldc2_w 6090012608727545527
      // 229: lload 1
      // 22a: lxor
      // 22b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: iastore
      // 231: dup
      // 232: bipush 5
      // 233: sipush 17653
      // 236: ldc2_w 5379097505776645098
      // 239: lload 1
      // 23a: lxor
      // 23b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: iastore
      // 241: dup
      // 242: sipush 24281
      // 245: ldc2_w 680273454702242265
      // 248: lload 1
      // 249: lxor
      // 24a: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: sipush 30652
      // 252: ldc2_w 6020713199066874016
      // 255: lload 1
      // 256: lxor
      // 257: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: iastore
      // 25d: dup
      // 25e: sipush 6199
      // 261: ldc2_w 732416442090221374
      // 264: lload 1
      // 265: lxor
      // 266: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: sipush 27948
      // 26e: ldc2_w 2226527212034005537
      // 271: lload 1
      // 272: lxor
      // 273: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: iastore
      // 279: dup
      // 27a: sipush 25098
      // 27d: ldc2_w 1368884933325788428
      // 280: lload 1
      // 281: lxor
      // 282: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: sipush 18313
      // 28a: ldc2_w 5140979887610343566
      // 28d: lload 1
      // 28e: lxor
      // 28f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: iastore
      // 295: dup
      // 296: sipush 294
      // 299: ldc2_w 5141756860111222316
      // 29c: lload 1
      // 29d: lxor
      // 29e: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: sipush 416
      // 2a6: ldc2_w 6090012608727545527
      // 2a9: lload 1
      // 2aa: lxor
      // 2ab: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: iastore
      // 2b1: dup
      // 2b2: sipush 22784
      // 2b5: ldc2_w 1539523800860044802
      // 2b8: lload 1
      // 2b9: lxor
      // 2ba: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: sipush 4540
      // 2c2: ldc2_w 6651687870462781098
      // 2c5: lload 1
      // 2c6: lxor
      // 2c7: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: iastore
      // 2cd: dup
      // 2ce: sipush 22340
      // 2d1: ldc2_w 3897334083859587162
      // 2d4: lload 1
      // 2d5: lxor
      // 2d6: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: sipush 18519
      // 2de: ldc2_w 2745020433189322585
      // 2e1: lload 1
      // 2e2: lxor
      // 2e3: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: iastore
      // 2e9: dup
      // 2ea: sipush 7754
      // 2ed: ldc2_w 7803377327214192976
      // 2f0: lload 1
      // 2f1: lxor
      // 2f2: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: sipush 24854
      // 2fa: ldc2_w 3279122157357700633
      // 2fd: lload 1
      // 2fe: lxor
      // 2ff: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: iastore
      // 305: dup
      // 306: sipush 19561
      // 309: ldc2_w 8767884614070647617
      // 30c: lload 1
      // 30d: lxor
      // 30e: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: sipush 17995
      // 316: ldc2_w 3121823737681326418
      // 319: lload 1
      // 31a: lxor
      // 31b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: iastore
      // 321: ldc2_w 8842763218011559148
      // 324: lload 1
      // 325: invokedynamic u (Ljava/lang/Object;JJ)La/N9; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 32d: ldc2_w 8829753397963123565
      // 330: lload 1
      // 331: invokedynamic w (Ljava/lang/Object;JJ)La/rR; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: putfield a/hy.d La/rR;
      // 339: astore 3
      // 33a: aload 0
      // 33b: new a/rR
      // 33e: dup
      // 33f: aload 0
      // 340: getfield a/hy.u La/bu;
      // 343: sipush 19561
      // 346: ldc2_w 8767884614070647617
      // 349: lload 1
      // 34a: lxor
      // 34b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 350: newarray 10
      // 352: dup
      // 353: bipush 0
      // 354: sipush 8515
      // 357: ldc2_w 3936842222549325400
      // 35a: lload 1
      // 35b: lxor
      // 35c: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: iastore
      // 362: dup
      // 363: bipush 1
      // 364: sipush 19805
      // 367: ldc2_w 6994266321177328200
      // 36a: lload 1
      // 36b: lxor
      // 36c: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 371: iastore
      // 372: dup
      // 373: bipush 2
      // 374: sipush 18519
      // 377: ldc2_w 2745020433189322585
      // 37a: lload 1
      // 37b: lxor
      // 37c: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: iastore
      // 382: dup
      // 383: bipush 3
      // 384: sipush 4540
      // 387: ldc2_w 6651687870462781098
      // 38a: lload 1
      // 38b: lxor
      // 38c: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: iastore
      // 392: dup
      // 393: bipush 4
      // 394: sipush 416
      // 397: ldc2_w 6090012608727545527
      // 39a: lload 1
      // 39b: lxor
      // 39c: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: iastore
      // 3a2: dup
      // 3a3: bipush 5
      // 3a4: sipush 17653
      // 3a7: ldc2_w 5379097505776645098
      // 3aa: lload 1
      // 3ab: lxor
      // 3ac: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: iastore
      // 3b2: dup
      // 3b3: sipush 24281
      // 3b6: ldc2_w 680273454702242265
      // 3b9: lload 1
      // 3ba: lxor
      // 3bb: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: sipush 8515
      // 3c3: ldc2_w 3936842222549325400
      // 3c6: lload 1
      // 3c7: lxor
      // 3c8: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: iastore
      // 3ce: dup
      // 3cf: sipush 6199
      // 3d2: ldc2_w 732416442090221374
      // 3d5: lload 1
      // 3d6: lxor
      // 3d7: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: sipush 24854
      // 3df: ldc2_w 3279122157357700633
      // 3e2: lload 1
      // 3e3: lxor
      // 3e4: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e9: iastore
      // 3ea: dup
      // 3eb: sipush 25098
      // 3ee: ldc2_w 1368884933325788428
      // 3f1: lload 1
      // 3f2: lxor
      // 3f3: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: sipush 3563
      // 3fb: ldc2_w 4217059739289385722
      // 3fe: lload 1
      // 3ff: lxor
      // 400: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 405: iastore
      // 406: dup
      // 407: sipush 294
      // 40a: ldc2_w 5141756860111222316
      // 40d: lload 1
      // 40e: lxor
      // 40f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 414: sipush 17995
      // 417: ldc2_w 3121823737681326418
      // 41a: lload 1
      // 41b: lxor
      // 41c: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: iastore
      // 422: dup
      // 423: sipush 22784
      // 426: ldc2_w 1539523800860044802
      // 429: lload 1
      // 42a: lxor
      // 42b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: sipush 416
      // 433: ldc2_w 6090012608727545527
      // 436: lload 1
      // 437: lxor
      // 438: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: iastore
      // 43e: dup
      // 43f: sipush 22340
      // 442: ldc2_w 3897334083859587162
      // 445: lload 1
      // 446: lxor
      // 447: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44c: sipush 4540
      // 44f: ldc2_w 6651687870462781098
      // 452: lload 1
      // 453: lxor
      // 454: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: iastore
      // 45a: dup
      // 45b: sipush 7754
      // 45e: ldc2_w 7803377327214192976
      // 461: lload 1
      // 462: lxor
      // 463: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: sipush 17995
      // 46b: ldc2_w 3121823737681326418
      // 46e: lload 1
      // 46f: lxor
      // 470: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: iastore
      // 476: ldc2_w 8842763218011559148
      // 479: lload 1
      // 47a: invokedynamic u (Ljava/lang/Object;JJ)La/N9; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: invokespecial a/rR.<init> (La/bu;La/N9;)V
      // 482: putfield a/hy.k La/rR;
      // 485: aload 0
      // 486: new a/bZ
      // 489: dup
      // 48a: aload 0
      // 48b: sipush 294
      // 48e: ldc2_w 5141756860111222316
      // 491: lload 1
      // 492: lxor
      // 493: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 498: newarray 10
      // 49a: dup
      // 49b: bipush 0
      // 49c: sipush 5892
      // 49f: ldc2_w 1581684440346320919
      // 4a2: lload 1
      // 4a3: lxor
      // 4a4: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a9: iastore
      // 4aa: dup
      // 4ab: bipush 1
      // 4ac: sipush 416
      // 4af: ldc2_w 6090012608727545527
      // 4b2: lload 1
      // 4b3: lxor
      // 4b4: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b9: iastore
      // 4ba: dup
      // 4bb: bipush 2
      // 4bc: sipush 17995
      // 4bf: ldc2_w 3121823737681326418
      // 4c2: lload 1
      // 4c3: lxor
      // 4c4: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c9: iastore
      // 4ca: dup
      // 4cb: bipush 3
      // 4cc: sipush 9410
      // 4cf: ldc2_w 5022003313214739402
      // 4d2: lload 1
      // 4d3: lxor
      // 4d4: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d9: iastore
      // 4da: dup
      // 4db: bipush 4
      // 4dc: sipush 24854
      // 4df: ldc2_w 3279122157357700633
      // 4e2: lload 1
      // 4e3: lxor
      // 4e4: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e9: iastore
      // 4ea: dup
      // 4eb: bipush 5
      // 4ec: sipush 18313
      // 4ef: ldc2_w 5140979887610343566
      // 4f2: lload 1
      // 4f3: lxor
      // 4f4: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: iastore
      // 4fa: dup
      // 4fb: sipush 24281
      // 4fe: ldc2_w 680273454702242265
      // 501: lload 1
      // 502: lxor
      // 503: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 508: sipush 17653
      // 50b: ldc2_w 5379097505776645098
      // 50e: lload 1
      // 50f: lxor
      // 510: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 515: iastore
      // 516: dup
      // 517: sipush 6199
      // 51a: ldc2_w 732416442090221374
      // 51d: lload 1
      // 51e: lxor
      // 51f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 524: sipush 15442
      // 527: ldc2_w 9202497818801261378
      // 52a: lload 1
      // 52b: lxor
      // 52c: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 531: iastore
      // 532: dup
      // 533: sipush 25098
      // 536: ldc2_w 1368884933325788428
      // 539: lload 1
      // 53a: lxor
      // 53b: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 540: sipush 3563
      // 543: ldc2_w 4217059739289385722
      // 546: lload 1
      // 547: lxor
      // 548: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54d: iastore
      // 54e: ldc2_w 8842763218011559148
      // 551: lload 1
      // 552: invokedynamic u (Ljava/lang/Object;JJ)La/N9; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 557: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 55a: putfield a/hy.r La/bZ;
      // 55d: aload 0
      // 55e: new a/ri
      // 561: dup
      // 562: aload 0
      // 563: getfield a/hy.r La/bZ;
      // 566: bipush 3
      // 567: newarray 10
      // 569: dup
      // 56a: bipush 0
      // 56b: sipush 23673
      // 56e: ldc2_w 4838913970544192353
      // 571: lload 1
      // 572: lxor
      // 573: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 578: iastore
      // 579: dup
      // 57a: bipush 1
      // 57b: sipush 3563
      // 57e: ldc2_w 4217059739289385722
      // 581: lload 1
      // 582: lxor
      // 583: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 588: iastore
      // 589: dup
      // 58a: bipush 2
      // 58b: sipush 10309
      // 58e: ldc2_w 1945908508196724567
      // 591: lload 1
      // 592: lxor
      // 593: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 598: iastore
      // 599: ldc2_w 8842763218011559148
      // 59c: lload 1
      // 59d: invokedynamic u (Ljava/lang/Object;JJ)La/N9; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 5a5: ldc2_w 8828150420734042280
      // 5a8: lload 1
      // 5a9: invokedynamic w (Ljava/lang/Object;JJ)La/ri; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ae: putfield a/hy.E La/ri;
      // 5b1: aload 0
      // 5b2: new a/ri
      // 5b5: dup
      // 5b6: aload 0
      // 5b7: getfield a/hy.r La/bZ;
      // 5ba: bipush 4
      // 5bb: newarray 10
      // 5bd: dup
      // 5be: bipush 0
      // 5bf: sipush 3026
      // 5c2: ldc2_w 3595979939762928838
      // 5c5: lload 1
      // 5c6: lxor
      // 5c7: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cc: iastore
      // 5cd: dup
      // 5ce: bipush 1
      // 5cf: sipush 19805
      // 5d2: ldc2_w 6994266321177328200
      // 5d5: lload 1
      // 5d6: lxor
      // 5d7: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5dc: iastore
      // 5dd: dup
      // 5de: bipush 2
      // 5df: sipush 3563
      // 5e2: ldc2_w 4217059739289385722
      // 5e5: lload 1
      // 5e6: lxor
      // 5e7: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ec: iastore
      // 5ed: dup
      // 5ee: bipush 3
      // 5ef: sipush 17995
      // 5f2: ldc2_w 3121823737681326418
      // 5f5: lload 1
      // 5f6: lxor
      // 5f7: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fc: iastore
      // 5fd: ldc2_w 8842763218011559148
      // 600: lload 1
      // 601: invokedynamic u (Ljava/lang/Object;JJ)La/N9; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 606: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 609: putfield a/hy.R La/ri;
      // 60c: aload 0
      // 60d: new a/bN
      // 610: dup
      // 611: aload 0
      // 612: bipush 4
      // 613: newarray 10
      // 615: dup
      // 616: bipush 0
      // 617: sipush 3026
      // 61a: ldc2_w 3595979939762928838
      // 61d: lload 1
      // 61e: lxor
      // 61f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 624: iastore
      // 625: dup
      // 626: bipush 1
      // 627: sipush 19805
      // 62a: ldc2_w 6994266321177328200
      // 62d: lload 1
      // 62e: lxor
      // 62f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 634: iastore
      // 635: dup
      // 636: bipush 2
      // 637: sipush 3563
      // 63a: ldc2_w 4217059739289385722
      // 63d: lload 1
      // 63e: lxor
      // 63f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 644: iastore
      // 645: dup
      // 646: bipush 3
      // 647: sipush 17995
      // 64a: ldc2_w 3121823737681326418
      // 64d: lload 1
      // 64e: lxor
      // 64f: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 654: iastore
      // 655: ldc2_w 8842763218011559148
      // 658: lload 1
      // 659: invokedynamic u (Ljava/lang/Object;JJ)La/N9; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65e: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 661: dconst_1
      // 662: ldc2_w 8843812488256221954
      // 665: lload 1
      // 666: invokedynamic w (Ljava/lang/Object;DJJ)La/bN; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66b: dconst_1
      // 66c: ldc2_w 8844245761780088034
      // 66f: lload 1
      // 670: invokedynamic w (Ljava/lang/Object;DJJ)La/bN; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 675: ldc2_w 9.0
      // 678: ldc2_w 8842900987341958117
      // 67b: lload 1
      // 67c: invokedynamic w (Ljava/lang/Object;DJJ)La/bN; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 681: dconst_1
      // 682: ldc2_w 8828551600871342900
      // 685: lload 1
      // 686: invokedynamic w (Ljava/lang/Object;DJJ)La/bN; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68b: putfield a/hy.j La/bN;
      // 68e: aload 0
      // 68f: new a/AV
      // 692: dup
      // 693: aload 0
      // 694: invokespecial a/AV.<init> (La/xr;)V
      // 697: putfield a/hy.h La/AV;
      // 69a: aload 0
      // 69b: new a/ON
      // 69e: dup
      // 69f: invokespecial a/ON.<init> ()V
      // 6a2: putfield a/hy.z La/ON;
      // 6a5: aload 0
      // 6a6: getstatic a/Sk.f La/Sk;
      // 6a9: putfield a/hy.l La/Sk;
      // 6ac: aload 0
      // 6ad: sipush 29364
      // 6b0: ldc2_w 7597885356984403381
      // 6b3: lload 1
      // 6b4: lxor
      // 6b5: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ba: putfield a/hy.O I
      // 6bd: aload 0
      // 6be: sipush 29364
      // 6c1: ldc2_w 7597885356984403381
      // 6c4: lload 1
      // 6c5: lxor
      // 6c6: invokedynamic o (IJ)I bsm=a/hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6cb: putfield a/hy.S I
      // 6ce: aload 0
      // 6cf: getfield a/hy.j La/bN;
      // 6d2: aload 0
      // 6d3: getfield a/hy.R La/ri;
      // 6d6: dup
      // 6d7: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 6da: pop
      // 6db: invokedynamic get (La/ri;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // 6e0: ldc2_w 8841695676230481455
      // 6e3: lload 1
      // 6e4: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e9: pop
      // 6ea: aload 3
      // 6eb: ifnonnull 71f
      // 6ee: ldc2_w 8827379383957940795
      // 6f1: lload 1
      // 6f2: invokedynamic u (JJ)Z bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f7: ifeq 715
      // 6fa: goto 707
      // 6fd: ldc2_w 8841357068589183613
      // 700: lload 1
      // 701: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 706: athrow
      // 707: bipush 0
      // 708: goto 716
      // 70b: ldc2_w 8841357068589183613
      // 70e: lload 1
      // 70f: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 714: athrow
      // 715: bipush 1
      // 716: ldc2_w 8842004964931460306
      // 719: lload 1
      // 71a: invokedynamic u (ZJJ)V bsm=a/hy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71f: return
      // try (371 -> 806): 807 a/Pl
      // try (802 -> 813): 813 a/Pl
   }

   @Override
   public native void W();

   @EventHandler
   public native void z(Yr var1);

   @EventHandler
   public native void g(Y4 var1);

   @EventHandler
   public native void q(Y5 var1);

   @EventHandler
   public native void R(Y9 var1);

   private native void X(Object[] var1);

   private native void x(Object[] var1);

   private native void d(Object[] var1);

   private native void H(Object[] var1);

   private native void K(Object[] var1);

   private native Qk e(Object[] var1);

   private native void k(Object[] var1);

   private native boolean E(Object[] var1);

   private native Sk v(Object[] var1);

   private native void J(Object[] var1);

   private native boolean a(Object[] var1);

   private native void a(Object[] var1);

   private native boolean N(Object[] var1);

   private native M3 A(Object[] var1);

   private native mz L(Object[] var1);

   private native int i(Object[] var1);

   private native int j(Object[] var1);

   private native void O(Object[] var1);

   private native boolean Q(Object[] var1);

   private native void r(Object[] var1);

   private native void g(Object[] var1);

   public static void l(String var0) {
      n = var0;
   }

   public static String C() {
      return n;
   }

   static {
      Loader.initClass(hy.class);
      _a5c3a45037693d251648426e1c2ed599();
   }

   private static native Pl a(Pl var0);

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

   private static native void _a5c3a45037693d251648426e1c2ed599();
}
