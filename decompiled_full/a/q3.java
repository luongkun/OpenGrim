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

public class q3 extends OB {
   private static final long Bt;
   private static final long BW;
   private static final IO B3;
   public final MY Bz;
   public final Mk Bl;
   public final MW<@Nullable CJl> Bw;
   private final lZ B_;
   private final gP Bs;
   private @Nullable a1 BG;
   private @Nullable Is BF;
   private @Nullable NT BQ;
   private @Nullable Po BO;
   private boolean B7;
   private float B5;
   private static final long bb = odd.gV(MethodHandles.lookup().lookupClass());
   private static final long[] db;
   private static final ConcurrentMap eb;
   private static final Map gb = new HashMap(13);
   private static final Object[] kb = new Object[83];
   private static final String[] lb = new String[83];

   public q3() {
      this(0);
   }

   public q3(int var1) {
      long var2 = bb ^ 112437675941184L;
      super();
      this.Bl = new Mk(this, 0.0F, d<"Z">(-1835835408550252407L, var2));
      this.Bw = new MW<>(this, null, d<"Z">(-1835835408550252407L, var2));
      this.B_ = new lZ(this);
      this.Bs = new gP();
      this.Bz = new MY(this, var1, d<"Z">(-1828648024288849519L, var2));
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/q3.bb J
      // 003: ldc2_w 96799765076516
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6780641089309278299
      // 00b: lload 2
      // 00c: invokedynamic z (JJ)[I bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/q3.B_ La/lZ;
      // 015: aload 0
      // 016: getfield a/q3.Bw La/MW;
      // 019: ldc2_w -6775227002888774726
      // 01c: lload 2
      // 01d: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: checkcast a/CJl
      // 025: aload 0
      // 026: getfield a/q3.BO La/Po;
      // 029: ldc2_w -6780434013196941397
      // 02c: lload 2
      // 02d: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 5
      // 034: astore 4
      // 036: aload 5
      // 038: aload 4
      // 03a: ifnull 04f
      // 03d: ifnull 052
      // 040: goto 04d
      // 043: ldc2_w -6774342823362976638
      // 046: lload 2
      // 047: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: aload 5
      // 04f: goto 056
      // 052: aload 0
      // 053: getfield a/q3.BF La/Is;
      // 056: astore 6
      // 058: aload 0
      // 059: getfield a/q3.BG La/a1;
      // 05c: ifnull 0a0
      // 05f: aload 6
      // 061: ifnull 0a0
      // 064: goto 071
      // 067: ldc2_w -6774342823362976638
      // 06a: lload 2
      // 06b: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 0
      // 072: aload 4
      // 074: ifnull 0ac
      // 077: goto 084
      // 07a: ldc2_w -6774342823362976638
      // 07d: lload 2
      // 07e: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: getfield a/q3.Bs La/gP;
      // 087: ldc2_w -6780812147640897273
      // 08a: lload 2
      // 08b: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ifne 0ab
      // 093: goto 0a0
      // 096: ldc2_w -6774342823362976638
      // 099: lload 2
      // 09a: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: return
      // 0a1: ldc2_w -6774342823362976638
      // 0a4: lload 2
      // 0a5: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: getfield a/q3.Bl La/Mk;
      // 0af: ldc2_w -6780467796931304730
      // 0b2: lload 2
      // 0b3: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: fstore 7
      // 0ba: fload 7
      // 0bc: aload 4
      // 0be: ifnull 10e
      // 0c1: fconst_0
      // 0c2: fcmpl
      // 0c3: ifle 0f0
      // 0c6: goto 0d3
      // 0c9: ldc2_w -6774342823362976638
      // 0cc: lload 2
      // 0cd: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: aload 0
      // 0d4: getfield a/q3.Bs La/gP;
      // 0d7: ldc2_w -6774816022847878891
      // 0da: lload 2
      // 0db: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: fload 7
      // 0e2: fmul
      // 0e3: goto 122
      // 0e6: ldc2_w -6774342823362976638
      // 0e9: lload 2
      // 0ea: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 0
      // 0f1: ldc2_w -6780879675056057459
      // 0f4: lload 2
      // 0f5: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: aload 0
      // 0fb: ldc2_w -6773435723844173074
      // 0fe: lload 2
      // 0ff: invokedynamic Õ (Ljava/lang/Object;JJ)La/CJE; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w -6773675400418037540
      // 107: lload 2
      // 108: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: fsub
      // 10e: aload 0
      // 10f: ldc2_w -6773435723844173074
      // 112: lload 2
      // 113: invokedynamic Õ (Ljava/lang/Object;JJ)La/CJE; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ldc2_w -6775144482120383999
      // 11b: lload 2
      // 11c: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: fsub
      // 122: fstore 8
      // 124: aload 4
      // 126: aload 0
      // 127: ldc2_w -6773435723844173074
      // 12a: lload 2
      // 12b: invokedynamic Õ (Ljava/lang/Object;JJ)La/CJE; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ldc2_w -6773675400418037540
      // 133: lload 2
      // 134: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: fstore 9
      // 13b: aload 0
      // 13c: ldc2_w -6773435723844173074
      // 13f: lload 2
      // 140: invokedynamic Õ (Ljava/lang/Object;JJ)La/CJE; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w -6775459771612386807
      // 148: lload 2
      // 149: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 0
      // 14f: getfield a/q3.B5 F
      // 152: fsub
      // 153: fstore 10
      // 155: aload 0
      // 156: getfield a/q3.Bs La/gP;
      // 159: ldc2_w -6774816022847878891
      // 15c: lload 2
      // 15d: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: fload 8
      // 164: fsub
      // 165: fstore 11
      // 167: aload 0
      // 168: getfield a/q3.BQ La/NT;
      // 16b: astore 12
      // 16d: ifnull 2d9
      // 170: aload 12
      // 172: ifnull 2c5
      // 175: goto 182
      // 178: ldc2_w -6774342823362976638
      // 17b: lload 2
      // 17c: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: fload 11
      // 184: fconst_0
      // 185: fcmpl
      // 186: dup
      // 187: istore 16
      // 189: aload 4
      // 18b: ifnull 1d2
      // 18e: ifle 1b5
      // 191: goto 19e
      // 194: ldc2_w -6774342823362976638
      // 197: lload 2
      // 198: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: iload 16
      // 1a0: sipush 17546
      // 1a3: ldc2_w 1421871358946720308
      // 1a6: lload 2
      // 1a7: lxor
      // 1a8: invokedynamic l (IJ)I bsm=a/q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ixor
      // 1ae: istore 17
      // 1b0: aload 4
      // 1b2: ifnonnull 2da
      // 1b5: iload 16
      // 1b7: sipush 30563
      // 1ba: ldc2_w 5158844491876239838
      // 1bd: lload 2
      // 1be: lxor
      // 1bf: invokedynamic l (IJ)I bsm=a/q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ixor
      // 1c5: goto 1d2
      // 1c8: ldc2_w -6774342823362976638
      // 1cb: lload 2
      // 1cc: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: istore 17
      // 1d4: aload 4
      // 1d6: ifnonnull 2da
      // 1d9: fload 8
      // 1db: fconst_0
      // 1dc: fcmpl
      // 1dd: aload 4
      // 1df: ifnull 229
      // 1e2: goto 1ef
      // 1e5: ldc2_w -6774342823362976638
      // 1e8: lload 2
      // 1e9: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: dup
      // 1f0: istore 16
      // 1f2: ifle 20c
      // 1f5: iload 16
      // 1f7: sipush 32174
      // 1fa: ldc2_w 3596619942958170898
      // 1fd: lload 2
      // 1fe: lxor
      // 1ff: invokedynamic l (IJ)I bsm=a/q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: ixor
      // 205: istore 17
      // 207: aload 4
      // 209: ifnonnull 2da
      // 20c: iload 16
      // 20e: sipush 4597
      // 211: ldc2_w 5302539633343360842
      // 214: lload 2
      // 215: lxor
      // 216: invokedynamic l (IJ)I bsm=a/q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ixor
      // 21c: goto 229
      // 21f: ldc2_w -6774342823362976638
      // 222: lload 2
      // 223: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: athrow
      // 229: istore 17
      // 22b: aload 4
      // 22d: ifnonnull 2da
      // 230: fconst_1
      // 231: fload 11
      // 233: aload 12
      // 235: ldc2_w -6781017013646193149
      // 238: lload 2
      // 239: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: aload 12
      // 240: ldc2_w -6781150086947437215
      // 243: lload 2
      // 244: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: fsub
      // 24a: fload 8
      // 24c: fmul
      // 24d: aload 0
      // 24e: getfield a/q3.Bs La/gP;
      // 251: ldc2_w -6774597888220075422
      // 254: lload 2
      // 255: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: invokestatic java/lang/Math.min (FF)F
      // 25d: fdiv
      // 25e: invokestatic java/lang/Math.min (FF)F
      // 261: fstore 13
      // 263: aload 4
      // 265: fload 8
      // 267: fload 13
      // 269: aload 12
      // 26b: ldc2_w -6781150086947437215
      // 26e: lload 2
      // 26f: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: fload 8
      // 276: fmul
      // 277: fload 8
      // 279: fsub
      // 27a: fmul
      // 27b: fadd
      // 27c: fstore 14
      // 27e: ifnull 2d9
      // 281: fload 8
      // 283: fload 13
      // 285: aload 12
      // 287: ldc2_w -6781017013646193149
      // 28a: lload 2
      // 28b: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: fload 8
      // 292: fmul
      // 293: fload 8
      // 295: fsub
      // 296: fmul
      // 297: fadd
      // 298: fstore 15
      // 29a: fload 14
      // 29c: fload 15
      // 29e: fcmpg
      // 29f: ifge 2c5
      // 2a2: aload 1
      // 2a3: aload 0
      // 2a4: getfield a/q3.Bs La/gP;
      // 2a7: fload 9
      // 2a9: fload 10
      // 2ab: aload 6
      // 2ad: fload 14
      // 2af: fload 15
      // 2b1: ldc2_w -6781228250393598281
      // 2b4: lload 2
      // 2b5: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;FFJJ)V bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: return
      // 2bb: ldc2_w -6774342823362976638
      // 2be: lload 2
      // 2bf: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: athrow
      // 2c5: aload 1
      // 2c6: aload 0
      // 2c7: getfield a/q3.Bs La/gP;
      // 2ca: fload 9
      // 2cc: fload 10
      // 2ce: aload 6
      // 2d0: ldc2_w -6774119652161021322
      // 2d3: lload 2
      // 2d4: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;JJ)V bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: return
      // 2da: iload 17
      // 2dc: iload 16
      // 2de: ixor
      // 2df: sipush 17546
      // 2e2: ldc2_w 1421871358946720308
      // 2e5: lload 2
      // 2e6: lxor
      // 2e7: invokedynamic l (IJ)I bsm=a/q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: ixor
      // 2ed: tableswitch 31 0 3 -276 -189 -40 -40
      // 30c: aconst_null
      // 30d: athrow
      // try (22 -> 26): 27 a/Pl
      // try (36 -> 41): 42 a/Pl
      // try (39 -> 49): 50 a/Pl
      // try (46 -> 59): 60 a/Pl
      // try (54 -> 65): 65 a/Pl
      // try (75 -> 81): 82 a/Pl
      // try (78 -> 94): 94 a/Pl
      // try (150 -> 153): 154 a/Pl
      // try (163 -> 166): 167 a/Pl
      // try (179 -> 188): 189 a/Pl
      // try (194 -> 201): 202 a/Pl
      // try (217 -> 226): 227 a/Pl
      // try (284 -> 300): 300 a/Pl
   }

   @Override
   protected void l(MQ param1, long param2, Po param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/q3.bb J
      // 003: ldc2_w 60358576835603
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 4022062146628741522
      // 00c: lload 5
      // 00e: invokedynamic z (JJ)[I bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: aload 4
      // 016: putfield a/q3.BO La/Po;
      // 019: astore 7
      // 01b: lload 2
      // 01c: getstatic a/q3.Bt J
      // 01f: land
      // 020: lconst_0
      // 021: aload 7
      // 023: ifnull 18f
      // 026: lcmp
      // 027: ifeq 165
      // 02a: goto 038
      // 02d: ldc2_w 4020551135532102325
      // 030: lload 5
      // 032: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: athrow
      // 038: aload 1
      // 039: ldc2_w 4020260013017855150
      // 03c: lload 5
      // 03e: invokedynamic Z (JJ)La/Ko; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ldc2_w 4020129256963098016
      // 046: lload 5
      // 048: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/tG; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ldc2_w 4020929740329773135
      // 050: lload 5
      // 052: invokedynamic Z (JJ)La/tG; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: invokestatic java/util/Objects.requireNonNullElse (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 05a: checkcast a/tG
      // 05d: astore 8
      // 05f: aload 7
      // 061: aload 4
      // 063: aload 8
      // 065: aload 1
      // 066: ldc2_w 4020485261787693372
      // 069: lload 5
      // 06b: invokedynamic Z (JJ)La/Ko; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: aload 4
      // 072: aload 8
      // 074: ldc2_w 4021001451704807287
      // 077: lload 5
      // 079: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w 4023542738367892404
      // 081: lload 5
      // 083: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: aload 1
      // 089: ldc2_w 4021762675977959444
      // 08c: lload 5
      // 08e: invokedynamic Z (JJ)La/Ko; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc2_w 4022208615030852602
      // 096: lload 5
      // 098: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/fQ; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ldc2_w 4018851797326879905
      // 0a0: lload 5
      // 0a2: invokedynamic Z (JJ)La/fQ; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: invokestatic java/util/Objects.requireNonNullElse (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 0aa: checkcast a/fQ
      // 0ad: aload 1
      // 0ae: ldc2_w 4021048321210650225
      // 0b1: lload 5
      // 0b3: invokedynamic Z (JJ)La/Ko; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w 4020168145959891684
      // 0bb: lload 5
      // 0bd: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: aload 1
      // 0c3: ldc2_w 4020845799136893333
      // 0c6: lload 5
      // 0c8: invokedynamic Z (JJ)La/Ko; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: bipush 0
      // 0ce: ldc2_w 4019697606277345847
      // 0d1: lload 5
      // 0d3: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;IJJ)I bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w 4022373642452432136
      // 0db: lload 5
      // 0dd: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;ZIJJ)La/a1; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: astore 9
      // 0e4: aload 1
      // 0e5: ldc2_w 4020422727727869739
      // 0e8: lload 5
      // 0ea: invokedynamic Z (JJ)La/Ko; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: bipush 1
      // 0f0: ldc2_w 4020364820386919296
      // 0f3: lload 5
      // 0f5: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Z bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: istore 10
      // 0fc: ifnull 15a
      // 0ff: aload 9
      // 101: aload 0
      // 102: getfield a/q3.BG La/a1;
      // 105: if_acmpne 140
      // 108: goto 116
      // 10b: ldc2_w 4020551135532102325
      // 10e: lload 5
      // 110: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: iload 10
      // 118: aload 7
      // 11a: ifnull 190
      // 11d: goto 12b
      // 120: ldc2_w 4020551135532102325
      // 123: lload 5
      // 125: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: aload 0
      // 12c: getfield a/q3.B7 Z
      // 12f: if_icmpeq 165
      // 132: goto 140
      // 135: ldc2_w 4020551135532102325
      // 138: lload 5
      // 13a: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 0
      // 141: aload 9
      // 143: putfield a/q3.BG La/a1;
      // 146: aload 0
      // 147: iload 10
      // 149: putfield a/q3.B7 Z
      // 14c: goto 15a
      // 14f: ldc2_w 4020551135532102325
      // 152: lload 5
      // 154: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: aload 0
      // 15b: ldc2_w 4021108213129074568
      // 15e: lload 5
      // 160: invokedynamic Õ (Ljava/lang/Object;JJ)V bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: lload 2
      // 166: ldc2_w 4019937778565174688
      // 169: lload 5
      // 16b: invokedynamic Z (JJ)La/Ko; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: aload 7
      // 172: ifnull 1c5
      // 175: ldc2_w 4019487936508424859
      // 178: lload 5
      // 17a: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: land
      // 180: lconst_0
      // 181: goto 18f
      // 184: ldc2_w 4020551135532102325
      // 187: lload 5
      // 189: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: lcmp
      // 190: ifeq 1ba
      // 193: aload 0
      // 194: aload 1
      // 195: ldc2_w 4019937778565174688
      // 198: lload 5
      // 19a: invokedynamic Z (JJ)La/Ko; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ldc2_w 4023451811615089384
      // 1a2: lload 5
      // 1a4: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/NT; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: putfield a/q3.BQ La/NT;
      // 1ac: goto 1ba
      // 1af: ldc2_w 4020551135532102325
      // 1b2: lload 5
      // 1b4: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: athrow
      // 1ba: lload 2
      // 1bb: ldc2_w 4022092504733194264
      // 1be: lload 5
      // 1c0: invokedynamic Z (JJ)La/Ko; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ldc2_w 4019487936508424859
      // 1c8: lload 5
      // 1ca: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: land
      // 1d0: lconst_0
      // 1d1: lcmp
      // 1d2: ifeq 21c
      // 1d5: aload 0
      // 1d6: aload 0
      // 1d7: ldc2_w 4022092504733194264
      // 1da: lload 5
      // 1dc: invokedynamic Z (JJ)La/Ko; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: aload 1
      // 1e2: ldc2_w 4022092504733194264
      // 1e5: lload 5
      // 1e7: invokedynamic Z (JJ)La/Ko; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: ldc2_w 4021949568092251439
      // 1ef: lload 5
      // 1f1: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: getstatic a/q3.B3 La/IO;
      // 1f9: invokestatic java/util/Objects.requireNonNullElse (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 1fc: checkcast a/IO
      // 1ff: aload 4
      // 201: ldc2_w 4021473074153942491
      // 204: lload 5
      // 206: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: putfield a/q3.BF La/Is;
      // 20e: goto 21c
      // 211: ldc2_w 4020551135532102325
      // 214: lload 5
      // 216: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: return
      // try (11 -> 19): 20 a/Pl
      // try (92 -> 97): 98 a/Pl
      // try (93 -> 105): 106 a/Pl
      // try (102 -> 113): 114 a/Pl
      // try (110 -> 124): 125 a/Pl
      // try (133 -> 144): 145 a/Pl
      // try (150 -> 160): 161 a/Pl
      // try (169 -> 196): 197 a/Pl
   }

   @Override
   protected boolean k() {
      return true;
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/q3.bb J
      // 003: ldc2_w 137372619422149
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -9077156628159046588
      // 00c: lload 5
      // 00e: invokedynamic z (JJ)[I bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 7
      // 015: aload 7
      // 017: aload 0
      // 018: getfield a/q3.BG La/a1;
      // 01b: astore 8
      // 01d: ifnull 06c
      // 020: aload 8
      // 022: ifnonnull 04c
      // 025: goto 033
      // 028: ldc2_w -9070927080102197405
      // 02b: lload 5
      // 02d: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: aload 0
      // 034: fconst_0
      // 035: fconst_0
      // 036: ldc2_w -9077742907423215578
      // 039: lload 5
      // 03b: invokedynamic Õ (Ljava/lang/Object;FFJJ)V bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: return
      // 041: ldc2_w -9070927080102197405
      // 044: lload 5
      // 046: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: aload 0
      // 04d: getfield a/q3.Bs La/gP;
      // 050: aload 0
      // 051: getfield a/q3.Bz La/MY;
      // 054: ldc2_w -9077304110587301618
      // 057: lload 5
      // 059: invokedynamic Õ (Ljava/lang/Object;JJ)La/kp; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: aload 8
      // 060: fload 2
      // 061: ldc2_w -9070491815271268714
      // 064: lload 5
      // 066: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FJJ)Z bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: pop
      // 06c: aload 0
      // 06d: aload 0
      // 06e: aload 7
      // 070: ifnull 096
      // 073: getfield a/q3.B7 Z
      // 076: ifeq 0c5
      // 079: goto 087
      // 07c: ldc2_w -9070927080102197405
      // 07f: lload 5
      // 081: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: aload 0
      // 088: goto 096
      // 08b: ldc2_w -9070927080102197405
      // 08e: lload 5
      // 090: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: getfield a/q3.Bs La/gP;
      // 099: ldc2_w -9072184571343356960
      // 09c: lload 5
      // 09e: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: aload 0
      // 0a4: getfield a/q3.Bs La/gP;
      // 0a7: ldc2_w -9072483294384469623
      // 0aa: lload 5
      // 0ac: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: i2f
      // 0b2: fdiv
      // 0b3: aload 0
      // 0b4: getfield a/q3.Bs La/gP;
      // 0b7: ldc2_w -9071975852845234781
      // 0ba: lload 5
      // 0bc: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: fsub
      // 0c2: goto 0c6
      // 0c5: fconst_0
      // 0c6: putfield a/q3.B5 F
      // 0c9: aload 0
      // 0ca: aload 0
      // 0cb: getfield a/q3.Bs La/gP;
      // 0ce: ldc2_w -9071903032648324364
      // 0d1: lload 5
      // 0d3: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: fconst_0
      // 0d9: aload 0
      // 0da: getfield a/q3.Bs La/gP;
      // 0dd: ldc2_w -9072184571343356960
      // 0e0: lload 5
      // 0e2: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: fconst_2
      // 0e8: aload 0
      // 0e9: getfield a/q3.B5 F
      // 0ec: fmul
      // 0ed: fsub
      // 0ee: invokestatic java/lang/Math.max (FF)F
      // 0f1: ldc2_w -9077742907423215578
      // 0f4: lload 5
      // 0f6: invokedynamic Õ (Ljava/lang/Object;FFJJ)V bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: aload 0
      // 0fc: aload 0
      // 0fd: getfield a/q3.Bs La/gP;
      // 100: ldc2_w -9071975852845234781
      // 103: lload 5
      // 105: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: aload 0
      // 10b: getfield a/q3.B5 F
      // 10e: fsub
      // 10f: ldc2_w -9077919219400127565
      // 112: lload 5
      // 114: invokedynamic Õ (Ljava/lang/Object;FJJ)V bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: aload 0
      // 11a: aload 0
      // 11b: getfield a/q3.Bs La/gP;
      // 11e: ldc2_w -9071903032648324364
      // 121: lload 5
      // 123: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: fload 2
      // 129: ldc2_w -9072414198235467267
      // 12c: lload 5
      // 12e: invokedynamic Õ (Ljava/lang/Object;FFJJ)V bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: aload 0
      // 134: aload 0
      // 135: getfield a/q3.Bs La/gP;
      // 138: ldc2_w -9072184571343356960
      // 13b: lload 5
      // 13d: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: fload 4
      // 144: ldc2_w -9072414198235467267
      // 147: lload 5
      // 149: invokedynamic Õ (Ljava/lang/Object;FFJJ)V bsm=a/q3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: return
      // try (12 -> 15): 16 a/Pl
      // try (13 -> 27): 27 a/Pl
      // try (44 -> 50): 51 a/Pl
      // try (48 -> 56): 57 a/Pl
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public long G() {
      return BW;
   }

   @Override
   public void i(cJ var1) {
      long var2 = bb ^ 118118700978104L;
      d<"Õ">(this.B_, var1, -5448676665824732103L, var2);
   }

   static {
      long var11 = bb ^ 89553431235478L;
      c();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "µ\u0002¢Ub99\u000fo/\"¹[§\u00941";
      int var5 = "µ\u0002¢Ub99\u000fo/\"¹[§\u00941".length();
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
                     db = var6;
                     eb = new ConcurrentHashMap();
                     Bt = d<"Õ">(d<"Z">(3481197548501201707L, var11), 3480562799748347166L, var11)
                        | d<"Õ">(d<"Z">(3480936839407306425L, var11), 3480562799748347166L, var11)
                        | d<"Õ">(d<"Z">(3482773792842465169L, var11), 3480562799748347166L, var11)
                        | d<"Õ">(d<"Z">(3479248086101658100L, var11), 3480562799748347166L, var11)
                        | d<"Õ">(d<"Z">(3479468751191023120L, var11), 3480562799748347166L, var11)
                        | d<"Õ">(d<"Z">(3480735766628100270L, var11), 3480562799748347166L, var11);
                     BW = d<"Õ">(d<"Z">(3481197548501201707L, var11), 3480562799748347166L, var11)
                        | d<"Õ">(d<"Z">(3480936839407306425L, var11), 3480562799748347166L, var11)
                        | d<"Õ">(d<"Z">(3482461485540515741L, var11), 3480562799748347166L, var11);
                     B3 = new IO(d<"Z">(3480299013302932750L, var11), 1.0F);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "HÊfAFø5\u0099^twÌÏ\\3v";
                  var5 = "HÊfAFø5\u0099^twÌÏ\\3v".length();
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24393;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = eb.get(var14);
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
      long var5 = db[var3];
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
      Object[] var9 = (Object[])gb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            gb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/q3", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = eb.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/q3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (lb[var4] != null) {
         return var4;
      }

      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 56;
         case 1 -> 4;
         case 2 -> 43;
         case 3 -> 30;
         case 4 -> 54;
         case 5 -> 24;
         case 6 -> 50;
         case 7 -> 52;
         case 8 -> 61;
         case 9 -> 20;
         case 10 -> 62;
         case 11 -> 55;
         case 12 -> 9;
         case 13 -> 21;
         case 14 -> 13;
         case 15 -> 26;
         case 16 -> 27;
         case 17 -> 12;
         case 18 -> 2;
         case 19 -> 36;
         case 20 -> 38;
         case 21 -> 59;
         case 22 -> 48;
         case 23 -> 41;
         case 24 -> 51;
         case 25 -> 31;
         case 26 -> 39;
         case 27 -> 28;
         case 28 -> 1;
         case 29 -> 3;
         case 30 -> 0;
         case 31 -> 10;
         case 32 -> 15;
         case 33 -> 35;
         case 34 -> 63;
         case 35 -> 57;
         case 36 -> 23;
         case 37 -> 6;
         case 38 -> 11;
         case 39 -> 49;
         case 40 -> 37;
         case 41 -> 32;
         case 42 -> 60;
         case 43 -> 7;
         case 44 -> 29;
         case 45 -> 44;
         case 46 -> 40;
         case 47 -> 14;
         case 48 -> 42;
         case 49 -> 5;
         case 50 -> 25;
         case 51 -> 58;
         case 52 -> 45;
         case 53 -> 19;
         case 54 -> 34;
         case 55 -> 22;
         case 56 -> 16;
         case 57 -> 17;
         case 58 -> 46;
         case 59 -> 18;
         case 60 -> 8;
         case 61 -> 47;
         case 62 -> 33;
         default -> 53;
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

      lb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      kb[0] = "-\b;+";
      kb[1] = "J\n9\u0007";
      kb[2] = void.class;
      lb[2] = "java/lang/Void";
      kb[3] = "`O/\u001f";
      kb[4] = "9$\u000eA";
      kb[5] = float.class;
      lb[5] = "java/lang/Float";
      kb[6] = "U\tE0";
      kb[7] = "A}5~";
      kb[8] = int.class;
      lb[8] = "java/lang/Integer";
      kb[9] = "W\u0000+K";
      kb[10] = "uR";
      kb[11] = "I~xQ";
      kb[12] = "\"\u0010n\u000fb";
      kb[13] = ",9\u000eN";
      kb[14] = "Z\u000e\u0019\u0001jZQ\u0001\bN\u000bTZ\n\f\u0014";
      kb[15] = "pC=3";
      kb[16] = "\u0017Fx{";
      kb[17] = "\u0003%\u0001aN";
      kb[18] = "IB,,";
      kb[19] = "M3\\f";
      kb[20] = "#hb\r";
      kb[21] = boolean.class;
      lb[21] = "java/lang/Boolean";
      kb[22] = "^\u0004xl";
      kb[23] = "$\u001dm\u007f";
      kb[24] = "eP\u000b1";
      kb[25] = "ef\n\u0019";
      kb[26] = "Q#)q";
      kb[27] = long.class;
      lb[27] = "java/lang/Long";
      kb[28] = "m({\u0012";
      kb[29] = "\b~LM";
      kb[30] = "\u00176V|";
      kb[31] = "\u0018U\u007f#J<N\u001e%>5&w\n%(T=\t\\nrI";
      kb[32] = "^71\u0004l\u0003\u00001%DQ1dep@>\u0004\u0007g2\u0012>m_#.Ei\u001c\u0016\"%\u0002QV\u0019?vD \u001f\u001841|m\u0011\u0019%+\u001c(\u000b\n?OFk\u0007\u0000%4M0R^^";
      kb[33] = "+\u0007q\u00060tu\u0003q\u0004A\u0005J\bo\f>q \u001bs\f8O*\u0019o\u0003p/0\u0017/\fA";
      kb[34] = "\u0019d@S FG`@QQ!xk^Y.C\u0012xBY(}\u0015~E\u0004/\u0004\t~T\u0019Q";
      kb[35] = "pHF\u0019[1cTF\u001fe<o9\u0019\u0017U$!S\n\u000bU\"";
      kb[36] = ".\n\u000ev37p\u000e\u000etBJO\u0005\u0010|=2%\u0016\f|;\f\"\u0010\u000b!<u>\u0010\u001a<Ba5\u0000\f2;}5\u0011\u0011L";
      kb[37] = "Jn`}\u0018\u0004Yr`{&\u0005%p!2YPOc=2_";
      kb[38] = "!r(Gi\u00122n(AW\u0001Nli\b(F$\u007fu\b.";
      kb[39] = "5K\u0010aR oD\u0016jh,\t]\u00050\u0005=0H\u0019lQE`DKc\u0010|uX\u00177h";
      kb[40] = "x\tCyiLk\u0015C\u007fWB\u0017\u0019\r>l\u0019'G\u000bbg&";
      kb[41] = "`\u0013{x\u000e\u0011>\u001du:g\u0000;s~{\u0006Gh\u00027z\r\u0000P";
      kb[42] = ".K\u001a\u0007'\u0007tD\u001c\f\u001d\u001e\u0012\u0004\u001fVc\u000b}Z\u0011X!b";
      kb[43] = "n!II\u000bo0%IKz4\u000f.WC\u0005je=KC\u0003T2\"KIK0k=Y\rzil,\u001cB\u001e0s>Xs";
      kb[44] = "~CLz`k?F5k\u001a#|\u0007Ek|z*\b\r\u0006  .\u001dN}+{{C5";
      kb[45] = "\u001fD\u0003]\u0017\u0014\u001d\u0006Q]~\u001d$\u0017UO\u0003\u001dJC\u000fH\u0006wH\tUO\u0011\u0005\u0015\u0000R\b~LY\u001a\u0006\n\u000f\u0005X\u0011A2\u0013\rN\u0016AK\u000f\r_\u000b?";
      kb[46] = "h\u001dGO\u000b9{\u0001GI54Yl\u0018A\u0005,9\u0006\u000b]\u0005*";
      kb[47] = "]rjy\u001aLL*<n!F>*?~H\u001bR;g(_";
      kb[48] = ">^{|\u0007ZdQ}w=\u007f\u0002\u001acr\u0004\u0007sSbyC?9\\\u007f*\u0005Np]tm=\u00058KzhF\u000ec\u001e$\u0013";
      kb[49] = "\b\u0003#|jz\nAq|\u0003X3\u0001|~9(WXcl}\u0019";
      kb[50] = "\u0003\u001d\nej_]\u0013\u0004'\u0003N\u0003}\u000ffb\t\u000b\fFgiN3";
      kb[51] = "X\\/\u0007K\u007f\u0000UqT7{i\u000biS\u0007qYCyV[\u0012";
      kb[52] = ":+w\u000f\u0015a`$q\u0004/x\u0006;cPP:l(\u007fPV\u0004d-.\n\u001fx\u007f&i\t/ox+-[J:i${`\u0013x{/v\u0000Vbh5\u0012";
      kb[53] = "}lnF\u0011\u001a\u007f.<Fx\u0018Fh/HAA7!.C\u0006y";
      kb[54] = "kW+D1\u0013i\u0015yDX:PSjJaH!\u001akA&p";
      kb[55] = ".agS\u001f\u0004poi\u0011v\u0015Z\u0001bP\u0017R&p+Q\u001c\u0015\u001e";
      kb[56] = "z\f3KZ(n\u001c(O46\u001e\u0003*GJ(p\u0017:\\N";
      kb[57] = "o__X/6m\u001d\rXF2T[\u001eV\u007fm%\u0012\u001f]8U";
      kb[58] = "0;z~\u000e\u00042y(~g\"\u000b?;p^_zv:{\u0019g";
      kb[59] = "\u001b\u0012\f~\u001bJ\b\u000e\fx%ct\fM1Z\u001e\u001e\u001fQ1\\";
      kb[60] = "v!tF8'l/4I\t\u0015\u0016?{\b6vv%uH9";
      kb[61] = "]>K\u00139c\b/DE\u0002d6 J]=7V:D\u001d2\u0006\r=U\u0015:wD<^R\u0002";
      kb[62] = "$*+MSG76+KmhK4j\u0002\u0012\u0013!'v\u0002\u0014";
      kb[63] = "5\u0002-5\t(o\r+>3-\tGr0W6rL)e\tM";
      kb[64] = "|vN\u001c\u000b &yH\u00171\u001d@2V\u0012\b}1{W\u0019OE";
      kb[65] = "\u0000\u001a\u0019 0%U\u000b\u0016v\u000b\u0011k\u0004\u0018n4q\u000b\u001e\u0016.;@P\u0019\u0007&31\u0019\u0018\fa\u000b/[\u000e\u0007`uy\u0010T\u001a\u001ff:\u0001\t\u0018fz:\u0010\u0014f\"h-QU\u0002{w?\u0015d\nma=\u0004\u0016Wdfzk";
      kb[66] = "\u000b,W ?LQ#Q+\u0005G7hO.<\u0011F!N%{)\riX+~R\u00062\ru\u0005";
      kb[67] = "('\u0012c}\u0006*e@c\u0014\u0017\u0013%Ma.Tw|Rsje";
      kb[68] = "\u0001MhT}p[Bn_GT=\tpZ~-L@qQ9\u0015\u0006Ol\u0002\u007fdONgEG/\u0007Xi@<$\\\r7;";
      kb[69] = "\u001cyK\u0002_xB\u007f_Bbz&+\nF\r\u007fE)H\u0014\r\u0016\u001dmTCZgTl_\u0004b-[q\fB\u0013dZzKz^j[kQ\u001a\u001bpHq5A\u001fw\u001f(D\b\u001e|X\u0010\u000e\u0007\u0003/\u001eaG\u0006\bh&*\u000f\u0010\u0006m]!TEX\u0016";
      kb[70] = "*\u0018Q\u0018\u001eDd\u000b\u0017D.~We\u0015\u0004O\f-\u0014\\\u0005DK\u0015";
      kb[71] = "\u001aRj!yuTA,}IO`/.=(=\u001d^g<#z%";
      kb[72] = ">l\u0019L<#-p\u0019J\u0002.\u000b\u001dFB26owU^20";
      kb[73] = "\u0016d6\u00120-WaO\nJ7F/!\tumI=+n!\"Sat\u000bt3\\7OR6!W:/\u0017,2M^";
      kb[74] = "Q5_\u001d2CZ'\u001c\u0017N\u0016? O\u00033\u0018Qt\u0015\u00046r";
      kb[75] = "\u007f\u0006\t\u0017ug!\u0002\t\u0015\u00045\u001e\t\u0017\u001d{bt\u001a\u000b\u001d}\\|\u001fZG4 g\u0014\u001dD\u0004";
      kb[76] = "`|\u0015F\n`4}\u0011Iw}^9RYM\":7\u0010ML\u001b";
      kb[77] = "\n}\u0007uk:\u0019a\u0007sU7\u0000\fX{e/[fKge)";
      kb[78] = "UIS:\u00033CNR4\u007fR?L\u0013:F4N\u0005\u00121\u0001\f";
      kb[79] = "K8\u0014,\u001b\u0011\u0015<\u0014.jO*7\n&\u0015\u0014@$\u0016&\u0013*Eh\u0011w\u0015T\u0013#Kjj";
      kb[80] = "d|=QX\u0012:x=S)W\u0005s#[V\u0017o`?[P):a-\n\u0019XtrkV)";
      kb[81] = "p*\u0010T<p..\u0010VM&\u0011%\u000e^2u{6\u0012^4K*7\u001eWu:c6\u0015\u0010Mpl+FV<9m \u0001n";
      kb[82] = "qf &{oev;\"\u0015A\u0015i9*ko{})1o";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = kb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(lb[var4], false, q3.class.getClassLoader());
            kb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = lb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            kb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  kb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1005195771112909L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = lb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            kb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1005195771112909L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  kb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1005195771112909L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 193 && var8 != 'Z' && var8 != 'U') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)kb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 213) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)kb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/q3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
