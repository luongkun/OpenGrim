package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class OT {
   private static int G;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public static List<mz> A(mz param0, W5 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/OT.a J
      // 003: ldc2_w 46733150574173
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 57173428147221
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: new java/util/ArrayList
      // 014: dup
      // 015: invokespecial java/util/ArrayList.<init> ()V
      // 018: astore 14
      // 01a: aload 0
      // 01b: aload 1
      // 01c: ldc2_w 4935513616032522102
      // 01f: lload 3
      // 020: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: ldc2_w 4931562844024467932
      // 028: lload 3
      // 029: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: istore 15
      // 030: ldc2_w 4935843877148571847
      // 033: lload 3
      // 034: invokedynamic î (JJ)I bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 0
      // 03a: aload 1
      // 03b: ldc2_w 4935081567546632975
      // 03e: lload 3
      // 03f: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: ldc2_w 4931562844024467932
      // 047: lload 3
      // 048: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: istore 16
      // 04f: aload 0
      // 050: aload 1
      // 051: ldc2_w 4935935410140180586
      // 054: lload 3
      // 055: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ldc2_w 4931562844024467932
      // 05d: lload 3
      // 05e: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: istore 17
      // 065: aload 0
      // 066: aload 1
      // 067: ldc2_w 4935340714536773304
      // 06a: lload 3
      // 06b: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc2_w 4931562844024467932
      // 073: lload 3
      // 074: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: istore 18
      // 07b: aload 0
      // 07c: aload 1
      // 07d: ldc2_w 4935653335060461604
      // 080: lload 3
      // 081: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ldc2_w 4931562844024467932
      // 089: lload 3
      // 08a: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: istore 19
      // 091: istore 13
      // 093: aload 0
      // 094: aload 1
      // 095: ldc2_w 4934901383140596300
      // 098: lload 3
      // 099: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w 4931562844024467932
      // 0a1: lload 3
      // 0a2: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: istore 20
      // 0a9: bipush 0
      // 0aa: istore 21
      // 0ac: iload 15
      // 0ae: dup
      // 0af: istore 38
      // 0b1: iload 13
      // 0b3: ifeq 11e
      // 0b6: ifeq 10e
      // 0b9: goto 0c6
      // 0bc: ldc2_w 4934829107606106074
      // 0bf: lload 3
      // 0c0: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: iload 38
      // 0c8: sipush 23495
      // 0cb: ldc2_w 5160305069139953869
      // 0ce: lload 3
      // 0cf: lxor
      // 0d0: invokedynamic y (IJ)I bsm=a/OT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ixor
      // 0d6: istore 39
      // 0d8: iload 13
      // 0da: ifne 679
      // 0dd: ldc2_w 4935555691610266732
      // 0e0: lload 3
      // 0e1: invokedynamic î (JJ)Z bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ifeq 104
      // 0e9: goto 0f6
      // 0ec: ldc2_w 4934829107606106074
      // 0ef: lload 3
      // 0f0: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: bipush 0
      // 0f7: goto 105
      // 0fa: ldc2_w 4934829107606106074
      // 0fd: lload 3
      // 0fe: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: bipush 1
      // 105: ldc2_w 4934999437227073454
      // 108: lload 3
      // 109: invokedynamic î (ZJJ)V bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: iload 38
      // 110: sipush 28270
      // 113: ldc2_w 6922840740294049120
      // 116: lload 3
      // 117: lxor
      // 118: invokedynamic y (IJ)I bsm=a/OT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ixor
      // 11e: istore 39
      // 120: iload 13
      // 122: ifne 679
      // 125: iinc 21 1
      // 128: goto 135
      // 12b: ldc2_w 4934829107606106074
      // 12e: lload 3
      // 12f: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: iload 16
      // 137: dup
      // 138: iload 13
      // 13a: ifeq 175
      // 13d: istore 38
      // 13f: ifeq 159
      // 142: iload 38
      // 144: sipush 22046
      // 147: ldc2_w 2709493573909841171
      // 14a: lload 3
      // 14b: lxor
      // 14c: invokedynamic y (IJ)I bsm=a/OT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ixor
      // 152: istore 39
      // 154: iload 13
      // 156: ifne 679
      // 159: iload 38
      // 15b: sipush 27048
      // 15e: ldc2_w 1288851767779801760
      // 161: lload 3
      // 162: lxor
      // 163: invokedynamic y (IJ)I bsm=a/OT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: goto 175
      // 16b: ldc2_w 4934829107606106074
      // 16e: lload 3
      // 16f: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: ixor
      // 176: istore 39
      // 178: iload 13
      // 17a: ifne 679
      // 17d: iinc 21 1
      // 180: goto 18d
      // 183: ldc2_w 4934829107606106074
      // 186: lload 3
      // 187: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: iload 17
      // 18f: iload 13
      // 191: ifeq 1a9
      // 194: ifeq 1a7
      // 197: goto 1a4
      // 19a: ldc2_w 4934829107606106074
      // 19d: lload 3
      // 19e: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: iinc 21 1
      // 1a7: iload 18
      // 1a9: iload 13
      // 1ab: ifeq 1c3
      // 1ae: ifeq 1c1
      // 1b1: goto 1be
      // 1b4: ldc2_w 4934829107606106074
      // 1b7: lload 3
      // 1b8: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: iinc 21 1
      // 1c1: iload 19
      // 1c3: iload 13
      // 1c5: ifeq 1e5
      // 1c8: ifeq 1db
      // 1cb: goto 1d8
      // 1ce: ldc2_w 4934829107606106074
      // 1d1: lload 3
      // 1d2: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: athrow
      // 1d8: iinc 21 1
      // 1db: iload 20
      // 1dd: iload 13
      // 1df: ifeq 21c
      // 1e2: dup
      // 1e3: istore 38
      // 1e5: ifeq 1ff
      // 1e8: iload 38
      // 1ea: sipush 4623
      // 1ed: ldc2_w 8877291128973410566
      // 1f0: lload 3
      // 1f1: lxor
      // 1f2: invokedynamic y (IJ)I bsm=a/OT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ixor
      // 1f8: istore 39
      // 1fa: iload 13
      // 1fc: ifne 679
      // 1ff: iload 38
      // 201: sipush 12361
      // 204: ldc2_w 2247880693895357253
      // 207: lload 3
      // 208: lxor
      // 209: invokedynamic y (IJ)I bsm=a/OT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: ixor
      // 20f: goto 21c
      // 212: ldc2_w 4934829107606106074
      // 215: lload 3
      // 216: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: istore 39
      // 21e: iload 13
      // 220: ifne 679
      // 223: iinc 21 1
      // 226: goto 233
      // 229: ldc2_w 4934829107606106074
      // 22c: lload 3
      // 22d: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: iload 21
      // 235: iload 13
      // 237: ifeq 273
      // 23a: ifne 26b
      // 23d: goto 24a
      // 240: ldc2_w 4934829107606106074
      // 243: lload 3
      // 244: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: athrow
      // 24a: sipush 29979
      // 24d: ldc2_w 5216947122671658512
      // 250: lload 3
      // 251: lxor
      // 252: invokedynamic y (IJ)I bsm=a/OT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: istore 21
      // 259: bipush 1
      // 25a: dup
      // 25b: istore 20
      // 25d: dup
      // 25e: istore 19
      // 260: dup
      // 261: istore 18
      // 263: dup
      // 264: istore 17
      // 266: dup
      // 267: istore 16
      // 269: istore 15
      // 26b: bipush 4
      // 26c: iload 2
      // 26d: iload 21
      // 26f: idiv
      // 270: invokestatic java/lang/Math.max (II)I
      // 273: istore 22
      // 275: iload 22
      // 277: i2d
      // 278: invokestatic java/lang/Math.sqrt (D)D
      // 27b: invokestatic java/lang/Math.ceil (D)D
      // 27e: d2i
      // 27f: istore 23
      // 281: ldc2_w 0.01
      // 284: dstore 24
      // 286: aload 1
      // 287: ldc2_w 4934681902422212528
      // 28a: lload 3
      // 28b: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: dload 24
      // 292: dadd
      // 293: dstore 26
      // 295: aload 1
      // 296: ldc2_w 4935269940675759178
      // 299: lload 3
      // 29a: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: dload 24
      // 2a1: dsub
      // 2a2: dstore 28
      // 2a4: aload 1
      // 2a5: ldc2_w 4934584712832300337
      // 2a8: lload 3
      // 2a9: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: dload 24
      // 2b0: dadd
      // 2b1: dstore 30
      // 2b3: aload 1
      // 2b4: ldc2_w 4935742983447659180
      // 2b7: lload 3
      // 2b8: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: dload 24
      // 2bf: dsub
      // 2c0: dstore 32
      // 2c2: aload 1
      // 2c3: ldc2_w 4931690412894854603
      // 2c6: lload 3
      // 2c7: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: dload 24
      // 2ce: dadd
      // 2cf: dstore 34
      // 2d1: aload 1
      // 2d2: ldc2_w 4934655278400172820
      // 2d5: lload 3
      // 2d6: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: dload 24
      // 2dd: dsub
      // 2de: dstore 36
      // 2e0: iload 15
      // 2e2: iload 13
      // 2e4: ifeq 37e
      // 2e7: ifeq 37c
      // 2ea: goto 2f7
      // 2ed: ldc2_w 4934829107606106074
      // 2f0: lload 3
      // 2f1: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: athrow
      // 2f7: aload 14
      // 2f9: iload 23
      // 2fb: new a/W5
      // 2fe: dup
      // 2ff: aload 1
      // 300: ldc2_w 4934681902422212528
      // 303: lload 3
      // 304: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: dload 30
      // 30b: dload 34
      // 30d: aload 1
      // 30e: ldc2_w 4934681902422212528
      // 311: lload 3
      // 312: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: dload 32
      // 319: dload 36
      // 31b: invokespecial a/W5.<init> (DDDDDD)V
      // 31e: ldc2_w 4935513616032522102
      // 321: lload 3
      // 322: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: dconst_0
      // 328: dconst_1
      // 329: dstore 7
      // 32b: dstore 9
      // 32d: astore 11
      // 32f: astore 12
      // 331: lload 5
      // 333: aload 12
      // 335: aload 11
      // 337: dload 9
      // 339: dload 7
      // 33b: bipush 7
      // 33d: anewarray 4
      // 340: dup_x2
      // 341: dup_x2
      // 342: pop
      // 343: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 346: bipush 6
      // 348: swap
      // 349: aastore
      // 34a: dup_x2
      // 34b: dup_x2
      // 34c: pop
      // 34d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 350: bipush 5
      // 351: swap
      // 352: aastore
      // 353: dup_x1
      // 354: swap
      // 355: bipush 4
      // 356: swap
      // 357: aastore
      // 358: dup_x1
      // 359: swap
      // 35a: bipush 3
      // 35b: swap
      // 35c: aastore
      // 35d: dup_x2
      // 35e: dup_x2
      // 35f: pop
      // 360: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 363: bipush 2
      // 364: swap
      // 365: aastore
      // 366: dup_x1
      // 367: swap
      // 368: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 36b: bipush 1
      // 36c: swap
      // 36d: aastore
      // 36e: dup_x1
      // 36f: swap
      // 370: bipush 0
      // 371: swap
      // 372: aastore
      // 373: ldc2_w 4935438869650454672
      // 376: lload 3
      // 377: invokedynamic î (Ljava/lang/Object;JJ)V bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: iload 16
      // 37e: iload 13
      // 380: ifeq 41a
      // 383: ifeq 418
      // 386: goto 393
      // 389: ldc2_w 4934829107606106074
      // 38c: lload 3
      // 38d: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: athrow
      // 393: aload 14
      // 395: iload 23
      // 397: new a/W5
      // 39a: dup
      // 39b: aload 1
      // 39c: ldc2_w 4935269940675759178
      // 39f: lload 3
      // 3a0: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: dload 30
      // 3a7: dload 34
      // 3a9: aload 1
      // 3aa: ldc2_w 4935269940675759178
      // 3ad: lload 3
      // 3ae: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: dload 32
      // 3b5: dload 36
      // 3b7: invokespecial a/W5.<init> (DDDDDD)V
      // 3ba: ldc2_w 4935081567546632975
      // 3bd: lload 3
      // 3be: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: dconst_0
      // 3c4: dconst_1
      // 3c5: dstore 7
      // 3c7: dstore 9
      // 3c9: astore 11
      // 3cb: astore 12
      // 3cd: lload 5
      // 3cf: aload 12
      // 3d1: aload 11
      // 3d3: dload 9
      // 3d5: dload 7
      // 3d7: bipush 7
      // 3d9: anewarray 4
      // 3dc: dup_x2
      // 3dd: dup_x2
      // 3de: pop
      // 3df: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e2: bipush 6
      // 3e4: swap
      // 3e5: aastore
      // 3e6: dup_x2
      // 3e7: dup_x2
      // 3e8: pop
      // 3e9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ec: bipush 5
      // 3ed: swap
      // 3ee: aastore
      // 3ef: dup_x1
      // 3f0: swap
      // 3f1: bipush 4
      // 3f2: swap
      // 3f3: aastore
      // 3f4: dup_x1
      // 3f5: swap
      // 3f6: bipush 3
      // 3f7: swap
      // 3f8: aastore
      // 3f9: dup_x2
      // 3fa: dup_x2
      // 3fb: pop
      // 3fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ff: bipush 2
      // 400: swap
      // 401: aastore
      // 402: dup_x1
      // 403: swap
      // 404: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 407: bipush 1
      // 408: swap
      // 409: aastore
      // 40a: dup_x1
      // 40b: swap
      // 40c: bipush 0
      // 40d: swap
      // 40e: aastore
      // 40f: ldc2_w 4935438869650454672
      // 412: lload 3
      // 413: invokedynamic î (Ljava/lang/Object;JJ)V bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 418: iload 17
      // 41a: iload 13
      // 41c: ifeq 4b6
      // 41f: ifeq 4b4
      // 422: goto 42f
      // 425: ldc2_w 4934829107606106074
      // 428: lload 3
      // 429: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42e: athrow
      // 42f: aload 14
      // 431: iload 23
      // 433: new a/W5
      // 436: dup
      // 437: dload 26
      // 439: aload 1
      // 43a: ldc2_w 4934584712832300337
      // 43d: lload 3
      // 43e: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: dload 34
      // 445: dload 28
      // 447: aload 1
      // 448: ldc2_w 4934584712832300337
      // 44b: lload 3
      // 44c: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 451: dload 36
      // 453: invokespecial a/W5.<init> (DDDDDD)V
      // 456: ldc2_w 4935935410140180586
      // 459: lload 3
      // 45a: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45f: dconst_0
      // 460: dconst_1
      // 461: dstore 7
      // 463: dstore 9
      // 465: astore 11
      // 467: astore 12
      // 469: lload 5
      // 46b: aload 12
      // 46d: aload 11
      // 46f: dload 9
      // 471: dload 7
      // 473: bipush 7
      // 475: anewarray 4
      // 478: dup_x2
      // 479: dup_x2
      // 47a: pop
      // 47b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 47e: bipush 6
      // 480: swap
      // 481: aastore
      // 482: dup_x2
      // 483: dup_x2
      // 484: pop
      // 485: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 488: bipush 5
      // 489: swap
      // 48a: aastore
      // 48b: dup_x1
      // 48c: swap
      // 48d: bipush 4
      // 48e: swap
      // 48f: aastore
      // 490: dup_x1
      // 491: swap
      // 492: bipush 3
      // 493: swap
      // 494: aastore
      // 495: dup_x2
      // 496: dup_x2
      // 497: pop
      // 498: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 49b: bipush 2
      // 49c: swap
      // 49d: aastore
      // 49e: dup_x1
      // 49f: swap
      // 4a0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4a3: bipush 1
      // 4a4: swap
      // 4a5: aastore
      // 4a6: dup_x1
      // 4a7: swap
      // 4a8: bipush 0
      // 4a9: swap
      // 4aa: aastore
      // 4ab: ldc2_w 4935438869650454672
      // 4ae: lload 3
      // 4af: invokedynamic î (Ljava/lang/Object;JJ)V bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b4: iload 18
      // 4b6: iload 13
      // 4b8: ifeq 552
      // 4bb: ifeq 550
      // 4be: goto 4cb
      // 4c1: ldc2_w 4934829107606106074
      // 4c4: lload 3
      // 4c5: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ca: athrow
      // 4cb: aload 14
      // 4cd: iload 23
      // 4cf: new a/W5
      // 4d2: dup
      // 4d3: dload 26
      // 4d5: aload 1
      // 4d6: ldc2_w 4935742983447659180
      // 4d9: lload 3
      // 4da: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4df: dload 34
      // 4e1: dload 28
      // 4e3: aload 1
      // 4e4: ldc2_w 4935742983447659180
      // 4e7: lload 3
      // 4e8: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: dload 36
      // 4ef: invokespecial a/W5.<init> (DDDDDD)V
      // 4f2: ldc2_w 4935340714536773304
      // 4f5: lload 3
      // 4f6: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fb: dconst_0
      // 4fc: dconst_1
      // 4fd: dstore 7
      // 4ff: dstore 9
      // 501: astore 11
      // 503: astore 12
      // 505: lload 5
      // 507: aload 12
      // 509: aload 11
      // 50b: dload 9
      // 50d: dload 7
      // 50f: bipush 7
      // 511: anewarray 4
      // 514: dup_x2
      // 515: dup_x2
      // 516: pop
      // 517: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 51a: bipush 6
      // 51c: swap
      // 51d: aastore
      // 51e: dup_x2
      // 51f: dup_x2
      // 520: pop
      // 521: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 524: bipush 5
      // 525: swap
      // 526: aastore
      // 527: dup_x1
      // 528: swap
      // 529: bipush 4
      // 52a: swap
      // 52b: aastore
      // 52c: dup_x1
      // 52d: swap
      // 52e: bipush 3
      // 52f: swap
      // 530: aastore
      // 531: dup_x2
      // 532: dup_x2
      // 533: pop
      // 534: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 537: bipush 2
      // 538: swap
      // 539: aastore
      // 53a: dup_x1
      // 53b: swap
      // 53c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 53f: bipush 1
      // 540: swap
      // 541: aastore
      // 542: dup_x1
      // 543: swap
      // 544: bipush 0
      // 545: swap
      // 546: aastore
      // 547: ldc2_w 4935438869650454672
      // 54a: lload 3
      // 54b: invokedynamic î (Ljava/lang/Object;JJ)V bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 550: iload 19
      // 552: iload 13
      // 554: ifeq 5ee
      // 557: ifeq 5ec
      // 55a: goto 567
      // 55d: ldc2_w 4934829107606106074
      // 560: lload 3
      // 561: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 566: athrow
      // 567: aload 14
      // 569: iload 23
      // 56b: new a/W5
      // 56e: dup
      // 56f: dload 26
      // 571: dload 30
      // 573: aload 1
      // 574: ldc2_w 4931690412894854603
      // 577: lload 3
      // 578: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57d: dload 28
      // 57f: dload 32
      // 581: aload 1
      // 582: ldc2_w 4931690412894854603
      // 585: lload 3
      // 586: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: invokespecial a/W5.<init> (DDDDDD)V
      // 58e: ldc2_w 4935653335060461604
      // 591: lload 3
      // 592: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 597: dconst_0
      // 598: dconst_1
      // 599: dstore 7
      // 59b: dstore 9
      // 59d: astore 11
      // 59f: astore 12
      // 5a1: lload 5
      // 5a3: aload 12
      // 5a5: aload 11
      // 5a7: dload 9
      // 5a9: dload 7
      // 5ab: bipush 7
      // 5ad: anewarray 4
      // 5b0: dup_x2
      // 5b1: dup_x2
      // 5b2: pop
      // 5b3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5b6: bipush 6
      // 5b8: swap
      // 5b9: aastore
      // 5ba: dup_x2
      // 5bb: dup_x2
      // 5bc: pop
      // 5bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5c0: bipush 5
      // 5c1: swap
      // 5c2: aastore
      // 5c3: dup_x1
      // 5c4: swap
      // 5c5: bipush 4
      // 5c6: swap
      // 5c7: aastore
      // 5c8: dup_x1
      // 5c9: swap
      // 5ca: bipush 3
      // 5cb: swap
      // 5cc: aastore
      // 5cd: dup_x2
      // 5ce: dup_x2
      // 5cf: pop
      // 5d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d3: bipush 2
      // 5d4: swap
      // 5d5: aastore
      // 5d6: dup_x1
      // 5d7: swap
      // 5d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5db: bipush 1
      // 5dc: swap
      // 5dd: aastore
      // 5de: dup_x1
      // 5df: swap
      // 5e0: bipush 0
      // 5e1: swap
      // 5e2: aastore
      // 5e3: ldc2_w 4935438869650454672
      // 5e6: lload 3
      // 5e7: invokedynamic î (Ljava/lang/Object;JJ)V bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ec: iload 20
      // 5ee: ifeq 676
      // 5f1: aload 14
      // 5f3: iload 23
      // 5f5: new a/W5
      // 5f8: dup
      // 5f9: dload 26
      // 5fb: dload 30
      // 5fd: aload 1
      // 5fe: ldc2_w 4934655278400172820
      // 601: lload 3
      // 602: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 607: dload 28
      // 609: dload 32
      // 60b: aload 1
      // 60c: ldc2_w 4934655278400172820
      // 60f: lload 3
      // 610: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 615: invokespecial a/W5.<init> (DDDDDD)V
      // 618: ldc2_w 4934901383140596300
      // 61b: lload 3
      // 61c: invokedynamic å (JJ)La/iq; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 621: dconst_0
      // 622: dconst_1
      // 623: dstore 7
      // 625: dstore 9
      // 627: astore 11
      // 629: astore 12
      // 62b: lload 5
      // 62d: aload 12
      // 62f: aload 11
      // 631: dload 9
      // 633: dload 7
      // 635: bipush 7
      // 637: anewarray 4
      // 63a: dup_x2
      // 63b: dup_x2
      // 63c: pop
      // 63d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 640: bipush 6
      // 642: swap
      // 643: aastore
      // 644: dup_x2
      // 645: dup_x2
      // 646: pop
      // 647: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 64a: bipush 5
      // 64b: swap
      // 64c: aastore
      // 64d: dup_x1
      // 64e: swap
      // 64f: bipush 4
      // 650: swap
      // 651: aastore
      // 652: dup_x1
      // 653: swap
      // 654: bipush 3
      // 655: swap
      // 656: aastore
      // 657: dup_x2
      // 658: dup_x2
      // 659: pop
      // 65a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 65d: bipush 2
      // 65e: swap
      // 65f: aastore
      // 660: dup_x1
      // 661: swap
      // 662: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 665: bipush 1
      // 666: swap
      // 667: aastore
      // 668: dup_x1
      // 669: swap
      // 66a: bipush 0
      // 66b: swap
      // 66c: aastore
      // 66d: ldc2_w 4935438869650454672
      // 670: lload 3
      // 671: invokedynamic î (Ljava/lang/Object;JJ)V bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 676: aload 14
      // 678: areturn
      // 679: iload 39
      // 67b: iload 38
      // 67d: ixor
      // 67e: sipush 23495
      // 681: ldc2_w 5160305069139953869
      // 684: lload 3
      // 685: lxor
      // 686: invokedynamic y (IJ)I bsm=a/OT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68b: ixor
      // 68c: tableswitch 40 0 5 -1383 -1295 -1113 -1367 -1129 -1279
      // 6b4: aconst_null
      // 6b5: athrow
      // try (77 -> 80): 81 java/lang/MatchException
      // try (93 -> 99): 100 java/lang/MatchException
      // try (95 -> 106): 106 java/lang/MatchException
      // try (122 -> 125): 126 java/lang/MatchException
      // try (144 -> 152): 153 java/lang/MatchException
      // try (159 -> 162): 163 java/lang/MatchException
      // try (167 -> 171): 172 java/lang/MatchException
      // try (178 -> 181): 182 java/lang/MatchException
      // try (188 -> 191): 192 java/lang/MatchException
      // try (211 -> 220): 221 java/lang/MatchException
      // try (226 -> 229): 230 java/lang/MatchException
      // try (234 -> 238): 239 java/lang/MatchException
      // try (317 -> 321): 322 java/lang/MatchException
      // try (405 -> 408): 409 java/lang/MatchException
      // try (492 -> 495): 496 java/lang/MatchException
      // try (579 -> 582): 583 java/lang/MatchException
      // try (666 -> 669): 670 java/lang/MatchException
   }

   public static boolean l(mz param0, W5 param1, iq param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/OT.a J
      // 003: ldc2_w 128940971275583
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -6407931398950167810
      // 00b: lload 3
      // 00c: invokedynamic î (JJ)I bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 5
      // 013: getstatic a/Ob.b [I
      // 016: aload 2
      // 017: invokevirtual a/iq.ordinal ()I
      // 01a: iaload
      // 01b: iload 5
      // 01d: ifne 1a7
      // 020: tableswitch 50 1 6 70 130 190 250 310 370
      // 048: ldc2_w -6404585786703721288
      // 04b: lload 3
      // 04c: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: new java/lang/MatchException
      // 055: dup
      // 056: aconst_null
      // 057: aconst_null
      // 058: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 05b: athrow
      // 05c: ldc2_w -6404585786703721288
      // 05f: lload 3
      // 060: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 0
      // 067: ldc2_w -6404850402794823042
      // 06a: lload 3
      // 06b: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: aload 1
      // 071: ldc2_w -6405959925378460077
      // 074: lload 3
      // 075: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: dcmpg
      // 07b: iload 5
      // 07d: ifne 09f
      // 080: ifge 09e
      // 083: goto 090
      // 086: ldc2_w -6404585786703721288
      // 089: lload 3
      // 08a: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: bipush 1
      // 091: goto 1c1
      // 094: ldc2_w -6404585786703721288
      // 097: lload 3
      // 098: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: bipush 0
      // 09f: goto 1c1
      // 0a2: aload 0
      // 0a3: ldc2_w -6404850402794823042
      // 0a6: lload 3
      // 0a7: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: aload 1
      // 0ad: ldc2_w -6404936903281696306
      // 0b0: lload 3
      // 0b1: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: dcmpl
      // 0b7: iload 5
      // 0b9: ifne 0db
      // 0bc: ifle 0da
      // 0bf: goto 0cc
      // 0c2: ldc2_w -6404585786703721288
      // 0c5: lload 3
      // 0c6: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: bipush 1
      // 0cd: goto 1c1
      // 0d0: ldc2_w -6404585786703721288
      // 0d3: lload 3
      // 0d4: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: bipush 0
      // 0db: goto 1c1
      // 0de: aload 0
      // 0df: ldc2_w -6404371652886922472
      // 0e2: lload 3
      // 0e3: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: aload 1
      // 0e9: ldc2_w -6407850925249986903
      // 0ec: lload 3
      // 0ed: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: dcmpg
      // 0f3: iload 5
      // 0f5: ifne 117
      // 0f8: ifge 116
      // 0fb: goto 108
      // 0fe: ldc2_w -6404585786703721288
      // 101: lload 3
      // 102: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: bipush 1
      // 109: goto 1c1
      // 10c: ldc2_w -6404585786703721288
      // 10f: lload 3
      // 110: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: bipush 0
      // 117: goto 1c1
      // 11a: aload 0
      // 11b: ldc2_w -6404371652886922472
      // 11e: lload 3
      // 11f: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 1
      // 125: ldc2_w -6406030647054266250
      // 128: lload 3
      // 129: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: dcmpl
      // 12f: iload 5
      // 131: ifne 153
      // 134: ifle 152
      // 137: goto 144
      // 13a: ldc2_w -6404585786703721288
      // 13d: lload 3
      // 13e: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: bipush 1
      // 145: goto 1c1
      // 148: ldc2_w -6404585786703721288
      // 14b: lload 3
      // 14c: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: bipush 0
      // 153: goto 1c1
      // 156: aload 0
      // 157: ldc2_w -6407819165487933363
      // 15a: lload 3
      // 15b: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: aload 1
      // 161: ldc2_w -6405846217343869742
      // 164: lload 3
      // 165: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: dcmpg
      // 16b: iload 5
      // 16d: ifne 18f
      // 170: ifge 18e
      // 173: goto 180
      // 176: ldc2_w -6404585786703721288
      // 179: lload 3
      // 17a: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: bipush 1
      // 181: goto 1c1
      // 184: ldc2_w -6404585786703721288
      // 187: lload 3
      // 188: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: bipush 0
      // 18f: goto 1c1
      // 192: aload 0
      // 193: ldc2_w -6407819165487933363
      // 196: lload 3
      // 197: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: aload 1
      // 19d: ldc2_w -6404182332731248856
      // 1a0: lload 3
      // 1a1: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: dcmpl
      // 1a7: iload 5
      // 1a9: ifne 1bd
      // 1ac: ifle 1c0
      // 1af: goto 1bc
      // 1b2: ldc2_w -6404585786703721288
      // 1b5: lload 3
      // 1b6: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/OT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: athrow
      // 1bc: bipush 1
      // 1bd: goto 1c1
      // 1c0: bipush 0
      // 1c1: ireturn
      // try (8 -> 15): 15 java/lang/MatchException
      // try (14 -> 25): 25 java/lang/MatchException
      // try (29 -> 41): 42 java/lang/MatchException
      // try (40 -> 48): 48 java/lang/MatchException
      // try (54 -> 66): 67 java/lang/MatchException
      // try (65 -> 73): 73 java/lang/MatchException
      // try (79 -> 91): 92 java/lang/MatchException
      // try (90 -> 98): 98 java/lang/MatchException
      // try (104 -> 116): 117 java/lang/MatchException
      // try (115 -> 123): 123 java/lang/MatchException
      // try (129 -> 141): 142 java/lang/MatchException
      // try (140 -> 148): 148 java/lang/MatchException
      // try (163 -> 166): 167 java/lang/MatchException
   }

   public static List<mz> g(W5 var0, iq var1, int var2, double var3, double var5) {
      long var7 = a ^ 120683208498149L;
      long var9 = var7 ^ 128359106550189L;
      ArrayList var11 = new ArrayList(var2 * var2 + 1);
      var11.add(b<"î">(var0, var1, 0.5, 0.5, 5315732190717701893L, var7));
      Object[] var10008 = new Object[]{null, null, null, null, null, null, var5};
      var10008[5] = var3;
      var10008[4] = var1;
      var10008[3] = var0;
      var10008[2] = var9;
      var10008[1] = var2;
      var10008[0] = var11;
      b<"î">(var10008, 5316064790676288808L, var7);
      return var11;
   }

   public static mz r(W5 var0, iq var1, double var2, double var4) {
      long var6 = a ^ 71359476040524L;

      try {
         switch (Ob.b[var1.ordinal()]) {
            case 1:
               return new mz(
                  b<"£">(var0, 1255072104118938273L, var6) + (b<"£">(var0, 1255646379008203099L, var6) - b<"£">(var0, 1255072104118938273L, var6)) * var2,
                  b<"£">(var0, 1254886642215247904L, var6),
                  b<"£">(var0, 1252431891364202714L, var6) + (b<"£">(var0, 1254816214620972549L, var6) - b<"£">(var0, 1252431891364202714L, var6)) * var4
               );
            case 2:
               return new mz(
                  b<"£">(var0, 1255072104118938273L, var6) + (b<"£">(var0, 1255646379008203099L, var6) - b<"£">(var0, 1255072104118938273L, var6)) * var2,
                  b<"£">(var0, 1255979219035887549L, var6),
                  b<"£">(var0, 1252431891364202714L, var6) + (b<"£">(var0, 1254816214620972549L, var6) - b<"£">(var0, 1252431891364202714L, var6)) * var4
               );
            case 3:
               return new mz(
                  b<"£">(var0, 1255072104118938273L, var6) + (b<"£">(var0, 1255646379008203099L, var6) - b<"£">(var0, 1255072104118938273L, var6)) * var2,
                  b<"£">(var0, 1254886642215247904L, var6) + (b<"£">(var0, 1255979219035887549L, var6) - b<"£">(var0, 1254886642215247904L, var6)) * var4,
                  b<"£">(var0, 1252431891364202714L, var6)
               );
            case 4:
               return new mz(
                  b<"£">(var0, 1255072104118938273L, var6) + (b<"£">(var0, 1255646379008203099L, var6) - b<"£">(var0, 1255072104118938273L, var6)) * var2,
                  b<"£">(var0, 1254886642215247904L, var6) + (b<"£">(var0, 1255979219035887549L, var6) - b<"£">(var0, 1254886642215247904L, var6)) * var4,
                  b<"£">(var0, 1254816214620972549L, var6)
               );
            case 5:
               return new mz(
                  b<"£">(var0, 1255072104118938273L, var6),
                  b<"£">(var0, 1254886642215247904L, var6) + (b<"£">(var0, 1255979219035887549L, var6) - b<"£">(var0, 1254886642215247904L, var6)) * var2,
                  b<"£">(var0, 1252431891364202714L, var6) + (b<"£">(var0, 1254816214620972549L, var6) - b<"£">(var0, 1252431891364202714L, var6)) * var4
               );
            case 6:
               return new mz(
                  b<"£">(var0, 1255646379008203099L, var6),
                  b<"£">(var0, 1254886642215247904L, var6) + (b<"£">(var0, 1255979219035887549L, var6) - b<"£">(var0, 1254886642215247904L, var6)) * var2,
                  b<"£">(var0, 1252431891364202714L, var6) + (b<"£">(var0, 1254816214620972549L, var6) - b<"£">(var0, 1252431891364202714L, var6)) * var4
               );
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var8) {
         throw b<"î">(var8, 1255768221167975115L, var6);
      }
   }

   private static void r(Object[] var0) {
      double var5 = (Double)var0[6];
      long var7 = (Long)var0[2];
      int var2 = (Integer)var0[1];
      double var3 = (Double)var0[5];
      var7 = a ^ var7;
      int var10000 = b<"î">(-4445124401536450825L, var7);
      int var12 = 0;
      int var11 = var10000;

      while (var12 < var2) {
         int var13 = 0;

         label32: {
            while (true) {
               if (var13 < var2) {
                  var10000 = var11;
                  if (var7 < 0L) {
                     break label32;
                  }

                  if (var11 == 0) {
                     break;
                  }

                  double var14 = (var12 + 0.5) / var2;
                  double var16 = (var13 + 0.5) / var2;
                  ((List)var0[0])
                     .add(b<"î">((W5)var0[3], (iq)var0[4], var3 + (var5 - var3) * var14, var3 + (var5 - var3) * var16, -4445866248823053171L, var7));
                  var13++;
                  if (var11 != 0) {
                     continue;
                  }
               }

               if (0L < var7) {
                  var12++;
               }
               break;
            }

            var10000 = var11;
         }

         if (var10000 == 0) {
            break;
         }
      }
   }

   public static void I(int var0) {
      G = var0;
   }

   public static int M() {
      return G;
   }

   public static int n() {
      int var0 = M();
      return var0 == 0 ? 36 : 0;
   }

   static {
      Loader.initClass(OT.class);
      _2c9b04bb046535b7aa50bc889c29745b();
   }

   private static native MatchException a(MatchException var0);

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

   private static native void _2c9b04bb046535b7aa50bc889c29745b();
}
