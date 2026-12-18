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
import java.util.function.Function;
import native.Loader;

public class x2 {
   private static double K;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public static float Z(mz param0, W5 param1, nC param2, Function<y_, lz> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/x2.a J
      // 003: ldc2_w 110069748947031
      // 006: lxor
      // 007: lstore 4
      // 009: dconst_1
      // 00a: aload 1
      // 00b: ldc2_w -3072502571952605976
      // 00e: lload 4
      // 010: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: aload 1
      // 016: ldc2_w -3075299680876704671
      // 019: lload 4
      // 01b: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: dsub
      // 021: ldc2_w 2.0
      // 024: dmul
      // 025: dconst_1
      // 026: dadd
      // 027: ddiv
      // 028: dstore 7
      // 02a: dconst_1
      // 02b: aload 1
      // 02c: ldc2_w -3071955434463211985
      // 02f: lload 4
      // 031: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: aload 1
      // 037: ldc2_w -3074891219950069252
      // 03a: lload 4
      // 03c: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: dsub
      // 042: ldc2_w 2.0
      // 045: dmul
      // 046: dconst_1
      // 047: dadd
      // 048: ddiv
      // 049: dstore 9
      // 04b: ldc2_w -3073603718394819664
      // 04e: lload 4
      // 050: invokedynamic b (JJ)[La/AY; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: dconst_1
      // 056: aload 1
      // 057: ldc2_w -3073263403977411787
      // 05a: lload 4
      // 05c: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: aload 1
      // 062: ldc2_w -3071823405947997110
      // 065: lload 4
      // 067: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: dsub
      // 06d: ldc2_w 2.0
      // 070: dmul
      // 071: dconst_1
      // 072: dadd
      // 073: ddiv
      // 074: dstore 11
      // 076: astore 6
      // 078: dconst_1
      // 079: dconst_1
      // 07a: dload 7
      // 07c: ddiv
      // 07d: invokestatic java/lang/Math.floor (D)D
      // 080: dload 7
      // 082: dmul
      // 083: dsub
      // 084: ldc2_w 2.0
      // 087: ddiv
      // 088: dstore 13
      // 08a: dconst_1
      // 08b: dconst_1
      // 08c: dload 11
      // 08e: ddiv
      // 08f: invokestatic java/lang/Math.floor (D)D
      // 092: dload 11
      // 094: dmul
      // 095: dsub
      // 096: ldc2_w 2.0
      // 099: ddiv
      // 09a: dstore 15
      // 09c: dload 7
      // 09e: dconst_0
      // 09f: dcmpg
      // 0a0: dup
      // 0a1: istore 28
      // 0a3: aload 6
      // 0a5: ifnonnull 117
      // 0a8: iflt 106
      // 0ab: goto 0b9
      // 0ae: ldc2_w -3072755755188269923
      // 0b1: lload 4
      // 0b3: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: iload 28
      // 0bb: sipush 5831
      // 0be: ldc2_w 3132388569462014422
      // 0c1: lload 4
      // 0c3: lxor
      // 0c4: invokedynamic x (IJ)I bsm=a/x2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ixor
      // 0ca: istore 29
      // 0cc: aload 6
      // 0ce: ifnull 318
      // 0d1: ldc2_w -3072359332020028685
      // 0d4: lload 4
      // 0d6: invokedynamic b (JJ)Z bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: ifeq 0fb
      // 0de: goto 0ec
      // 0e1: ldc2_w -3072755755188269923
      // 0e4: lload 4
      // 0e6: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: bipush 0
      // 0ed: goto 0fc
      // 0f0: ldc2_w -3072755755188269923
      // 0f3: lload 4
      // 0f5: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: bipush 1
      // 0fc: ldc2_w -3072169830940630581
      // 0ff: lload 4
      // 101: invokedynamic b (ZJJ)V bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: iload 28
      // 108: sipush 10711
      // 10b: ldc2_w 537292159905218240
      // 10e: lload 4
      // 110: lxor
      // 111: invokedynamic x (IJ)I bsm=a/x2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ixor
      // 117: istore 29
      // 119: aload 6
      // 11b: ifnull 318
      // 11e: dload 9
      // 120: dconst_0
      // 121: dcmpg
      // 122: dup
      // 123: aload 6
      // 125: ifnonnull 171
      // 128: goto 136
      // 12b: ldc2_w -3072755755188269923
      // 12e: lload 4
      // 130: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: istore 28
      // 138: iflt 153
      // 13b: iload 28
      // 13d: sipush 20811
      // 140: ldc2_w 7372020256976422494
      // 143: lload 4
      // 145: lxor
      // 146: invokedynamic x (IJ)I bsm=a/x2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ixor
      // 14c: istore 29
      // 14e: aload 6
      // 150: ifnull 318
      // 153: iload 28
      // 155: sipush 14760
      // 158: ldc2_w 8227924409636007612
      // 15b: lload 4
      // 15d: lxor
      // 15e: invokedynamic x (IJ)I bsm=a/x2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: goto 171
      // 166: ldc2_w -3072755755188269923
      // 169: lload 4
      // 16b: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: ixor
      // 172: istore 29
      // 174: aload 6
      // 176: ifnull 318
      // 179: dload 11
      // 17b: dconst_0
      // 17c: dcmpg
      // 17d: aload 6
      // 17f: ifnonnull 1cd
      // 182: goto 190
      // 185: ldc2_w -3072755755188269923
      // 188: lload 4
      // 18a: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: dup
      // 191: istore 28
      // 193: ifge 1ae
      // 196: iload 28
      // 198: sipush 23343
      // 19b: ldc2_w 2250500522058665017
      // 19e: lload 4
      // 1a0: lxor
      // 1a1: invokedynamic x (IJ)I bsm=a/x2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ixor
      // 1a7: istore 29
      // 1a9: aload 6
      // 1ab: ifnull 318
      // 1ae: iload 28
      // 1b0: sipush 10491
      // 1b3: ldc2_w 5176672467086819307
      // 1b6: lload 4
      // 1b8: lxor
      // 1b9: invokedynamic x (IJ)I bsm=a/x2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ixor
      // 1bf: goto 1cd
      // 1c2: ldc2_w -3072755755188269923
      // 1c5: lload 4
      // 1c7: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: athrow
      // 1cd: istore 29
      // 1cf: aload 6
      // 1d1: ifnull 318
      // 1d4: fconst_0
      // 1d5: freturn
      // 1d6: bipush 0
      // 1d7: istore 17
      // 1d9: bipush 0
      // 1da: istore 18
      // 1dc: dconst_0
      // 1dd: dstore 19
      // 1df: dload 19
      // 1e1: dconst_1
      // 1e2: dcmpg
      // 1e3: ifgt 310
      // 1e6: dconst_0
      // 1e7: dstore 21
      // 1e9: dload 21
      // 1eb: dconst_1
      // 1ec: dcmpg
      // 1ed: ifgt 304
      // 1f0: aload 6
      // 1f2: ifnonnull 30b
      // 1f5: dconst_0
      // 1f6: dstore 23
      // 1f8: dload 23
      // 1fa: dconst_1
      // 1fb: dcmpg
      // 1fc: ifgt 2f8
      // 1ff: aload 6
      // 201: ifnonnull 2ff
      // 204: new a/mz
      // 207: dup
      // 208: dload 19
      // 20a: aload 1
      // 20b: ldc2_w -3075299680876704671
      // 20e: lload 4
      // 210: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: aload 1
      // 216: ldc2_w -3072502571952605976
      // 219: lload 4
      // 21b: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w -3072138594656777543
      // 223: lload 4
      // 225: invokedynamic b (DDDJJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: dload 13
      // 22c: dadd
      // 22d: dload 21
      // 22f: aload 1
      // 230: ldc2_w -3074891219950069252
      // 233: lload 4
      // 235: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: aload 1
      // 23b: ldc2_w -3071955434463211985
      // 23e: lload 4
      // 240: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: ldc2_w -3072138594656777543
      // 248: lload 4
      // 24a: invokedynamic b (DDDJJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: dload 23
      // 251: aload 1
      // 252: ldc2_w -3071823405947997110
      // 255: lload 4
      // 257: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: aload 1
      // 25d: ldc2_w -3073263403977411787
      // 260: lload 4
      // 262: invokedynamic i (Ljava/lang/Object;JJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: ldc2_w -3072138594656777543
      // 26a: lload 4
      // 26c: invokedynamic b (DDDJJ)D bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: dload 15
      // 273: dadd
      // 274: invokespecial a/mz.<init> (DDD)V
      // 277: astore 25
      // 279: new a/y_
      // 27c: dup
      // 27d: aload 25
      // 27f: aload 0
      // 280: ldc2_w -3073371368769922002
      // 283: lload 4
      // 285: invokedynamic á (JJ)La/E3; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: ldc2_w -3072847839445977388
      // 28d: lload 4
      // 28f: invokedynamic á (JJ)La/gA; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: aload 2
      // 295: invokespecial a/y_.<init> (La/mz;La/mz;La/E3;La/gA;La/nC;)V
      // 298: astore 26
      // 29a: aload 3
      // 29b: aload 26
      // 29d: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 2a2: checkcast a/lz
      // 2a5: astore 27
      // 2a7: aload 27
      // 2a9: aload 6
      // 2ab: ifnonnull 2c1
      // 2ae: ifnull 2d8
      // 2b1: goto 2bf
      // 2b4: ldc2_w -3072755755188269923
      // 2b7: lload 4
      // 2b9: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: athrow
      // 2bf: aload 27
      // 2c1: ldc2_w -3073182258060847088
      // 2c4: lload 4
      // 2c6: invokedynamic ø (Ljava/lang/Object;JJ)La/IC; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: ldc2_w -3073142531767918597
      // 2ce: lload 4
      // 2d0: invokedynamic á (JJ)La/IC; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: if_acmpne 2e9
      // 2d8: iinc 17 1
      // 2db: goto 2e9
      // 2de: ldc2_w -3072755755188269923
      // 2e1: lload 4
      // 2e3: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/x2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: athrow
      // 2e9: iinc 18 1
      // 2ec: aload 6
      // 2ee: dload 23
      // 2f0: dload 11
      // 2f2: dadd
      // 2f3: dstore 23
      // 2f5: ifnull 1f8
      // 2f8: dload 21
      // 2fa: dload 9
      // 2fc: dadd
      // 2fd: dstore 21
      // 2ff: aload 6
      // 301: ifnull 1e9
      // 304: dload 19
      // 306: dload 7
      // 308: dadd
      // 309: dstore 19
      // 30b: aload 6
      // 30d: ifnull 1df
      // 310: iload 17
      // 312: i2f
      // 313: iload 18
      // 315: i2f
      // 316: fdiv
      // 317: freturn
      // 318: iload 29
      // 31a: iload 28
      // 31c: ixor
      // 31d: sipush 14760
      // 320: ldc2_w 8227924409636007612
      // 323: lload 4
      // 325: lxor
      // 326: invokedynamic x (IJ)I bsm=a/x2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: ixor
      // 32c: tableswitch 40 0 5 -344 -526 -344 -344 -342 -435
      // 354: aconst_null
      // 355: athrow
      // try (83 -> 86): 87 a/Pl
      // try (99 -> 105): 106 a/Pl
      // try (101 -> 112): 112 a/Pl
      // try (128 -> 136): 137 a/Pl
      // try (151 -> 159): 160 a/Pl
      // try (166 -> 173): 174 a/Pl
      // try (189 -> 198): 199 a/Pl
      // try (296 -> 300): 301 a/Pl
      // try (306 -> 314): 315 a/Pl
   }

   public static native Function<y_, lz> q(il var0);

   public static native Function<y_, lz> L(il var0, wX var1, i9 var2);

   static {
      Loader.initClass(x2.class);
      _5d817c8888f2bc16fb6d4df7ec5dbe23();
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

   private static native void _5d817c8888f2bc16fb6d4df7ec5dbe23();
}
