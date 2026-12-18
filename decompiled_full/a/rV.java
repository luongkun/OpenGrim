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
import org.jspecify.annotations.Nullable;

public class rV extends r3 {
   private @Nullable CNM V;
   private static final long c = odd.bG(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap g;
   private static final Map i = new HashMap(13);
   private static final Object[] j = new Object[12];
   private static final String[] k = new String[12];

   public rV(bu param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/rV.c J
      // 003: ldc2_w 119900347412311
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7293024477295898954
      // 00b: lload 2
      // 00c: invokedynamic Þ (JJ)[Ljava/lang/String; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: aload 1
      // 013: sipush 22127
      // 016: ldc2_w 4959164999684905467
      // 019: lload 2
      // 01a: lxor
      // 01b: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: newarray 10
      // 022: dup
      // 023: bipush 0
      // 024: sipush 11037
      // 027: ldc2_w 3095205946526999695
      // 02a: lload 2
      // 02b: lxor
      // 02c: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: iastore
      // 032: dup
      // 033: bipush 1
      // 034: sipush 21019
      // 037: ldc2_w 8483153644448243077
      // 03a: lload 2
      // 03b: lxor
      // 03c: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: iastore
      // 042: dup
      // 043: bipush 2
      // 044: sipush 28644
      // 047: ldc2_w 1325745835665907833
      // 04a: lload 2
      // 04b: lxor
      // 04c: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: iastore
      // 052: dup
      // 053: bipush 3
      // 054: sipush 25160
      // 057: ldc2_w 544185544356556248
      // 05a: lload 2
      // 05b: lxor
      // 05c: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: iastore
      // 062: dup
      // 063: bipush 4
      // 064: sipush 24264
      // 067: ldc2_w 8746445216287248731
      // 06a: lload 2
      // 06b: lxor
      // 06c: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: iastore
      // 072: dup
      // 073: bipush 5
      // 074: sipush 342
      // 077: ldc2_w 19787403135880908
      // 07a: lload 2
      // 07b: lxor
      // 07c: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: iastore
      // 082: dup
      // 083: sipush 12090
      // 086: ldc2_w 3225911128696037562
      // 089: lload 2
      // 08a: lxor
      // 08b: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: sipush 31193
      // 093: ldc2_w 2969282632423208524
      // 096: lload 2
      // 097: lxor
      // 098: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: iastore
      // 09e: dup
      // 09f: sipush 20921
      // 0a2: ldc2_w 5125829308583927328
      // 0a5: lload 2
      // 0a6: lxor
      // 0a7: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: sipush 2742
      // 0af: ldc2_w 5467912331817420074
      // 0b2: lload 2
      // 0b3: lxor
      // 0b4: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: iastore
      // 0ba: dup
      // 0bb: sipush 9337
      // 0be: ldc2_w 3982999027217705978
      // 0c1: lload 2
      // 0c2: lxor
      // 0c3: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: sipush 1031
      // 0cb: ldc2_w 3091135202843397020
      // 0ce: lload 2
      // 0cf: lxor
      // 0d0: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: iastore
      // 0d6: dup
      // 0d7: sipush 31395
      // 0da: ldc2_w 951092523385156924
      // 0dd: lload 2
      // 0de: lxor
      // 0df: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: sipush 23374
      // 0e7: ldc2_w 9164445174236927193
      // 0ea: lload 2
      // 0eb: lxor
      // 0ec: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: iastore
      // 0f2: dup
      // 0f3: sipush 26166
      // 0f6: ldc2_w 9096130070318213554
      // 0f9: lload 2
      // 0fa: lxor
      // 0fb: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: sipush 18609
      // 103: ldc2_w 4307924680561084201
      // 106: lload 2
      // 107: lxor
      // 108: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: iastore
      // 10e: dup
      // 10f: sipush 8549
      // 112: ldc2_w 8788817092039192308
      // 115: lload 2
      // 116: lxor
      // 117: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: sipush 23374
      // 11f: ldc2_w 9164445174236927193
      // 122: lload 2
      // 123: lxor
      // 124: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: iastore
      // 12a: dup
      // 12b: sipush 14057
      // 12e: ldc2_w 660348341954394472
      // 131: lload 2
      // 132: lxor
      // 133: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: sipush 1031
      // 13b: ldc2_w 3091135202843397020
      // 13e: lload 2
      // 13f: lxor
      // 140: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: iastore
      // 146: dup
      // 147: sipush 21746
      // 14a: ldc2_w 1915678563826785136
      // 14d: lload 2
      // 14e: lxor
      // 14f: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: sipush 13617
      // 157: ldc2_w 9015284810662132391
      // 15a: lload 2
      // 15b: lxor
      // 15c: invokedynamic h (IJ)I bsm=a/rV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: iastore
      // 162: invokestatic a/N9.N ([I)La/N9;
      // 165: invokespecial a/r3.<init> (La/bu;La/N9;)V
      // 168: astore 4
      // 16a: aload 4
      // 16c: ifnull 1a0
      // 16f: ldc2_w -7293090909395861357
      // 172: lload 2
      // 173: invokedynamic Þ (JJ)Z bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ifeq 196
      // 17b: goto 188
      // 17e: ldc2_w -7293174345153368507
      // 181: lload 2
      // 182: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: bipush 0
      // 189: goto 197
      // 18c: ldc2_w -7293174345153368507
      // 18f: lload 2
      // 190: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: bipush 1
      // 197: ldc2_w -7293237631558527115
      // 19a: lload 2
      // 19b: invokedynamic Þ (ZJJ)V bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: return
      // try (162 -> 168): 169 a/Pl
      // try (164 -> 175): 175 a/Pl
   }

   @Override
   public CN5 n(cp var1) {
      return var1.s;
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
      // 00: getstatic a/rV.c J
      // 03: ldc2_w 6866221572564
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 44227873610529
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -7761228477270622155
      // 13: lload 1
      // 14: invokedynamic Þ (JJ)[Ljava/lang/String; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: invokestatic a/_P.w ()La/gt;
      // 1c: ldc a/u4
      // 1e: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 21: checkcast a/u4
      // 24: astore 6
      // 26: astore 5
      // 28: getstatic a/an.L La/mx;
      // 2b: invokeinterface a/mx.j ()La/CE2; 1
      // 30: ifnull d7
      // 33: aload 6
      // 35: aload 5
      // 37: ifnonnull 69
      // 3a: goto 47
      // 3d: ldc2_w -7761360633222979386
      // 40: lload 1
      // 41: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: invokevirtual a/u4.L ()Z
      // 4a: ifeq d7
      // 4d: goto 5a
      // 50: ldc2_w -7761360633222979386
      // 53: lload 1
      // 54: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 6
      // 5c: goto 69
      // 5f: ldc2_w -7761360633222979386
      // 62: lload 1
      // 63: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 5
      // 6b: ifnonnull 99
      // 6e: invokevirtual a/u4.a ()La/bZ;
      // 71: bipush 2
      // 72: invokevirtual a/bZ.L (I)Z
      // 75: ifne d7
      // 78: goto 85
      // 7b: ldc2_w -7761360633222979386
      // 7e: lload 1
      // 7f: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: aload 6
      // 87: aload 5
      // 89: ifnonnull ae
      // 8c: goto 99
      // 8f: ldc2_w -7761360633222979386
      // 92: lload 1
      // 93: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: invokevirtual a/u4.Z ()La/Rp;
      // 9c: ifnull d7
      // 9f: aload 6
      // a1: goto ae
      // a4: ldc2_w -7761360633222979386
      // a7: lload 1
      // a8: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: lload 3
      // af: dup2_x1
      // b0: pop2
      // b1: bipush 2
      // b2: anewarray 173
      // b5: dup_x1
      // b6: swap
      // b7: bipush 1
      // b8: swap
      // b9: aastore
      // ba: dup_x2
      // bb: dup_x2
      // bc: pop
      // bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c0: bipush 0
      // c1: swap
      // c2: aastore
      // c3: invokestatic a/rV.o ([Ljava/lang/Object;)La/CNM;
      // c6: ifnull d7
      // c9: bipush 1
      // ca: goto d8
      // cd: ldc2_w -7761360633222979386
      // d0: lload 1
      // d1: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: bipush 0
      // d8: ireturn
      // try (19 -> 25): 26 a/Pl
      // try (22 -> 32): 33 a/Pl
      // try (30 -> 38): 39 a/Pl
      // try (43 -> 49): 50 a/Pl
      // try (45 -> 57): 58 a/Pl
      // try (62 -> 65): 66 a/Pl
      // try (70 -> 91): 91 a/Pl
   }

   @Override
   public void F(cp param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/rV.c J
      // 003: ldc2_w 129220189077729
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 100611143465492
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -756639462906732288
      // 014: lload 2
      // 015: invokedynamic Þ (JJ)[Ljava/lang/String; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: invokestatic a/_P.w ()La/gt;
      // 01d: ldc a/u4
      // 01f: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 022: lload 4
      // 024: dup2_x1
      // 025: pop2
      // 026: checkcast a/u4
      // 029: bipush 2
      // 02a: anewarray 173
      // 02d: dup_x1
      // 02e: swap
      // 02f: bipush 1
      // 030: swap
      // 031: aastore
      // 032: dup_x2
      // 033: dup_x2
      // 034: pop
      // 035: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 038: bipush 0
      // 039: swap
      // 03a: aastore
      // 03b: invokestatic a/rV.o ([Ljava/lang/Object;)La/CNM;
      // 03e: astore 7
      // 040: astore 6
      // 042: aload 7
      // 044: aload 6
      // 046: ifnonnull 05c
      // 049: ifnonnull 05a
      // 04c: goto 059
      // 04f: ldc2_w -756771756281282061
      // 052: lload 2
      // 053: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: return
      // 05a: aload 7
      // 05c: aload 0
      // 05d: getfield a/rV.V La/CNM;
      // 060: if_acmpeq 0c1
      // 063: aload 0
      // 064: aload 7
      // 066: putfield a/rV.V La/CNM;
      // 069: aload 1
      // 06a: getfield a/cp.s La/CN3;
      // 06d: getfield a/CN3.O La/L2;
      // 070: new a/mt
      // 073: dup
      // 074: invokestatic a/ia.N ()La/ia;
      // 077: invokeinterface a/ia.J ()La/vW; 1
      // 07c: invokestatic a/ia.N ()La/ia;
      // 07f: invokeinterface a/ia.w ()La/CE3; 1
      // 084: aload 7
      // 086: invokeinterface a/CE3.z (La/CNM;)La/CNH; 2
      // 08b: invokeinterface a/vW.F (La/CNH;)La/Pg; 2
      // 090: invokespecial a/mt.<init> (La/Pg;)V
      // 093: invokevirtual a/L2.y (Ljava/lang/Object;)V
      // 096: aload 1
      // 097: getfield a/cp.s La/CN3;
      // 09a: getfield a/CN3.Q La/LA;
      // 09d: invokestatic a/ia.N ()La/ia;
      // 0a0: invokeinterface a/ia.w ()La/CE3; 1
      // 0a5: aload 7
      // 0a7: invokeinterface a/CE3.F (La/CNM;)La/Bd; 2
      // 0ac: invokeinterface a/Bd.U ()Ljava/lang/String; 1
      // 0b1: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 0b4: goto 0c1
      // 0b7: ldc2_w -756771756281282061
      // 0ba: lload 2
      // 0bb: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: getstatic a/an.L La/mx;
      // 0c4: aload 6
      // 0c6: ifnonnull 0ef
      // 0c9: invokeinterface a/mx.K ()La/sP; 1
      // 0ce: ifnonnull 0ec
      // 0d1: goto 0de
      // 0d4: ldc2_w -756771756281282061
      // 0d7: lload 2
      // 0d8: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: fconst_0
      // 0df: goto 0f9
      // 0e2: ldc2_w -756771756281282061
      // 0e5: lload 2
      // 0e6: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: getstatic a/an.L La/mx;
      // 0ef: invokeinterface a/mx.K ()La/sP; 1
      // 0f4: invokeinterface a/sP.T ()F 1
      // 0f9: fstore 8
      // 0fb: aload 1
      // 0fc: getfield a/cp.s La/CN3;
      // 0ff: getfield a/CN3.s La/Lu;
      // 102: fload 8
      // 104: fconst_0
      // 105: fconst_1
      // 106: invokestatic java/lang/Math.clamp (FFF)F
      // 109: ldc_w 100.0
      // 10c: fmul
      // 10d: invokestatic java/lang/Math.round (F)I
      // 110: invokevirtual a/Lu.r (I)V
      // 113: return
      // try (37 -> 41): 42 a/Pl
      // try (48 -> 77): 78 a/Pl
      // try (82 -> 87): 88 a/Pl
      // try (85 -> 94): 94 a/Pl
   }

   private static @Nullable CNM o(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/u4
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/rV.c J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -4974315889891037560
      // 1c: lload 1
      // 1d: invokedynamic Þ (JJ)[Ljava/lang/String; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: getstatic a/an.L La/mx;
      // 27: invokeinterface a/mx.j ()La/CE2; 1
      // 2c: ifnonnull 3b
      // 2f: aconst_null
      // 30: areturn
      // 31: ldc2_w -4974464933638041989
      // 34: lload 1
      // 35: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 3
      // 3c: invokevirtual a/u4.Z ()La/Rp;
      // 3f: astore 5
      // 41: aload 5
      // 43: ifnonnull 52
      // 46: aconst_null
      // 47: areturn
      // 48: ldc2_w -4974464933638041989
      // 4b: lload 1
      // 4c: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: getstatic a/an.L La/mx;
      // 55: invokeinterface a/mx.j ()La/CE2; 1
      // 5a: aload 5
      // 5c: invokevirtual a/Rp.H ()La/wX;
      // 5f: invokeinterface a/CE2.R (La/wX;)La/i9; 2
      // 64: astore 6
      // 66: aload 6
      // 68: aload 4
      // 6a: ifnonnull 95
      // 6d: invokeinterface a/i9.m ()Z 1
      // 72: ifeq 93
      // 75: goto 82
      // 78: ldc2_w -4974464933638041989
      // 7b: lload 1
      // 7c: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 3
      // 83: invokevirtual a/u4.F ()La/CNM;
      // 86: goto 9a
      // 89: ldc2_w -4974464933638041989
      // 8c: lload 1
      // 8d: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/rV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: aload 6
      // 95: invokeinterface a/i9.O ()La/CNM; 1
      // 9a: areturn
      // try (21 -> 26): 26 a/Pl
      // try (33 -> 37): 37 a/Pl
      // try (47 -> 52): 53 a/Pl
      // try (50 -> 60): 60 a/Pl
   }

   static {
      d();
      long var0 = c ^ 57453072042706L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[21];
      int var5 = 0;
      String var6 = "TñÁ\u0087C\u0019fvÂ³Ä\u000b1Y\u007f\nP°[\u0091\u0082ÖAÄ%àIÕl\u001c¥ú\u0089<\u0016ç8d£\u008bø\u0001\u0087\u0084±Ê\\©Ö³³Ó\u0088úÚõ®\u0015\riqøøGóµv\u0097öSj\\PR\u0088½\u0011¨0\u0017¾GÛä\u0081û\u0005X!C}w\u009amÏ@¸Ä\u0016a\"\u0093H\u0094nc6uÌ¾C\u0005ìéB\u009e\u0005!À\u0005¡¥À|k'1z\u001dÑ1ë³>G\u008bµ\u00ad<y2\u0098\u0092ë±¯âq(/>\u001d";
      int var7 = "TñÁ\u0087C\u0019fvÂ³Ä\u000b1Y\u007f\nP°[\u0091\u0082ÖAÄ%àIÕl\u001c¥ú\u0089<\u0016ç8d£\u008bø\u0001\u0087\u0084±Ê\\©Ö³³Ó\u0088úÚõ®\u0015\riqøøGóµv\u0097öSj\\PR\u0088½\u0011¨0\u0017¾GÛä\u0081û\u0005X!C}w\u009amÏ@¸Ä\u0016a\"\u0093H\u0094nc6uÌ¾C\u0005ìéB\u009e\u0005!À\u0005¡¥À|k'1z\u001dÑ1ë³>G\u008bµ\u00ad<y2\u0098\u0092ë±¯âq(/>\u001d"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     d = var8;
                     g = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "HU\u0088/\u0002UGDB¶ZÁË\u0089ðÓ";
                  var7 = "HU\u0088/\u0002UGDB¶ZÁË\u0089ðÓ".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5467;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/rV", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/rV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 56;
         case 1 -> 0;
         case 2 -> 61;
         case 3 -> 35;
         case 4 -> 23;
         case 5 -> 15;
         case 6 -> 11;
         case 7 -> 1;
         case 8 -> 20;
         case 9 -> 48;
         case 10 -> 37;
         case 11 -> 26;
         case 12 -> 49;
         case 13 -> 25;
         case 14 -> 63;
         case 15 -> 5;
         case 16 -> 21;
         case 17 -> 16;
         case 18 -> 59;
         case 19 -> 28;
         case 20 -> 60;
         case 21 -> 36;
         case 22 -> 42;
         case 23 -> 52;
         case 24 -> 32;
         case 25 -> 54;
         case 26 -> 39;
         case 27 -> 6;
         case 28 -> 34;
         case 29 -> 7;
         case 30 -> 30;
         case 31 -> 53;
         case 32 -> 45;
         case 33 -> 13;
         case 34 -> 22;
         case 35 -> 55;
         case 36 -> 18;
         case 37 -> 62;
         case 38 -> 4;
         case 39 -> 19;
         case 40 -> 17;
         case 41 -> 51;
         case 42 -> 50;
         case 43 -> 33;
         case 44 -> 38;
         case 45 -> 3;
         case 46 -> 31;
         case 47 -> 29;
         case 48 -> 24;
         case 49 -> 44;
         case 50 -> 47;
         case 51 -> 41;
         case 52 -> 9;
         case 53 -> 10;
         case 54 -> 58;
         case 55 -> 12;
         case 56 -> 46;
         case 57 -> 57;
         case 58 -> 43;
         case 59 -> 8;
         case 60 -> 27;
         case 61 -> 40;
         case 62 -> 2;
         default -> 14;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      j[0] = "&\u001a\n\u001c";
      j[1] = "\u0011l\"G";
      j[2] = "k\u0002O\u0017F";
      j[3] = "\ttg%;J|Tl**\u0005\u0001L\u007f-#Li";
      j[4] = "^\u0005\u0016B";
      j[5] = boolean.class;
      k[5] = "java/lang/Boolean";
      j[6] = void.class;
      k[6] = "java/lang/Void";
      j[7] = "i\u0012\"\u0007\u0004\u001bb\u001d3He\u0015i\u00167\u0012";
      j[8] = ">;k\f\u001cd=+t5MYc-v\r\u001f85}r[$`3#)\u000eE6c'\u007f5";
      j[9] = "R\u001a-$\t\u0011T\nv&wRiOmuKNU\u000ez*H*U\u0010,z\u0017P\u0016J*'w";
      j[10] = "e\u0016!S\u001a;%\u001c/Gs(\\O IC*c\u001epJ\u0013X";
      j[11] = "T!\u00008~\u001fR1[:\u0000Dot@i<@S5W6?$";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, rV.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(510619195005312L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(510619195005312L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(510619195005312L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'o' && var8 != 193 && var8 != 'Y' && var8 != 212) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 222) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Y') {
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
         throw new RuntimeException("a/rV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
