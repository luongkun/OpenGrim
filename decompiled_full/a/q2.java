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
import org.jspecify.annotations.Nullable;

public class q2 extends OB {
   private static final vQ ek;
   private static final vQ ez;
   private static final float eg = -90.0F;
   private static final float eH = 12.0F;
   private static final IO eW;
   private static final IO eD;
   private static final IO e0;
   private final Hp ev;
   public final MW<CFf> em;
   public final fh ey;
   public final fh eb;
   private final T7 es;
   private final List<fu> e6;
   private final List<Tp> e2;
   private final List<sQ> ee;
   private final sQ eq;
   private @Nullable CFf ed;
   private @Nullable Po ef;
   private @Nullable a1 eX;
   private @Nullable a1 eZ;
   private @Nullable ZE ea;
   private @Nullable f e9;
   private @Nullable Le eo;
   private @Nullable Le eL;
   private int el;
   private float e3;
   private float eM;
   private static final long ab = odd.JJ(MethodHandles.lookup().lookupClass());
   private static final String bb;
   private static final long[] db;
   private static final ConcurrentMap gb;
   private static final Map ib;
   private static final Object[] kb = new Object[107];
   private static final String[] lb = new String[107];

   public q2() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/q2.ab J
      // 03: ldc2_w 118039406238684
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: invokespecial a/OB.<init> ()V
      // 0c: aload 0
      // 0d: new a/Hp
      // 10: dup
      // 11: invokespecial a/Hp.<init> ()V
      // 14: putfield a/q2.ev La/Hp;
      // 17: aload 0
      // 18: new a/MW
      // 1b: dup
      // 1c: aload 0
      // 1d: getstatic a/CFf.N La/CFf;
      // 20: ldc2_w 214784563696656731
      // 23: lload 1
      // 24: invokedynamic J (JJ)La/Kw; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: invokespecial a/MW.<init> (La/OB;Ljava/lang/Object;La/Kw;)V
      // 2c: putfield a/q2.em La/MW;
      // 2f: ldc2_w 213143656415280448
      // 32: lload 1
      // 33: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: aload 0
      // 39: new a/fh
      // 3c: dup
      // 3d: invokespecial a/fh.<init> ()V
      // 40: putfield a/q2.ey La/fh;
      // 43: aload 0
      // 44: new a/fh
      // 47: dup
      // 48: invokespecial a/fh.<init> ()V
      // 4b: putfield a/q2.eb La/fh;
      // 4e: aload 0
      // 4f: new a/T7
      // 52: dup
      // 53: invokespecial a/T7.<init> ()V
      // 56: putfield a/q2.es La/T7;
      // 59: aload 0
      // 5a: new java/util/ArrayList
      // 5d: dup
      // 5e: invokespecial java/util/ArrayList.<init> ()V
      // 61: putfield a/q2.e6 Ljava/util/List;
      // 64: aload 0
      // 65: new java/util/ArrayList
      // 68: dup
      // 69: invokespecial java/util/ArrayList.<init> ()V
      // 6c: putfield a/q2.e2 Ljava/util/List;
      // 6f: aload 0
      // 70: new java/util/ArrayList
      // 73: dup
      // 74: invokespecial java/util/ArrayList.<init> ()V
      // 77: putfield a/q2.ee Ljava/util/List;
      // 7a: aload 0
      // 7b: new a/sQ
      // 7e: dup
      // 7f: invokespecial a/sQ.<init> ()V
      // 82: putfield a/q2.eq La/sQ;
      // 85: aload 0
      // 86: sipush 17739
      // 89: ldc2_w 3203305455068148639
      // 8c: lload 1
      // 8d: lxor
      // 8e: invokedynamic n (IJ)I bsm=a/q2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: putfield a/q2.el I
      // 96: astore 3
      // 97: aload 0
      // 98: ldc NaN
      // 9a: putfield a/q2.e3 F
      // 9d: aload 0
      // 9e: ldc NaN
      // a0: putfield a/q2.eM F
      // a3: aload 3
      // a4: ifnull d8
      // a7: ldc2_w 212314601022022489
      // aa: lload 1
      // ab: invokedynamic l (JJ)Z bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: ifeq ce
      // b3: goto c0
      // b6: ldc2_w 214009909455537514
      // b9: lload 1
      // ba: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: bipush 0
      // c1: goto cf
      // c4: ldc2_w 214009909455537514
      // c7: lload 1
      // c8: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: athrow
      // ce: bipush 1
      // cf: ldc2_w 210660020047041871
      // d2: lload 1
      // d3: invokedynamic l (ZJJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: return
      // try (67 -> 79): 80 a/Pl
      // try (75 -> 86): 86 a/Pl
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      long var5 = ab ^ 116195648990975L;
      this.ef = var4;
      this.eX = d<"ç">(
         var4,
         d<"J">(4021748824343874219L, var5),
         12.0F,
         d<"J">(4022479565350860136L, var5),
         false,
         b<"n">(11629, 6603079816924671645L ^ var5),
         4021892446448283986L,
         var5
      );
      this.eZ = d<"ç">(
         var4,
         d<"J">(4021748824343874219L, var5),
         20.0F,
         d<"J">(4022479565350860136L, var5),
         false,
         b<"n">(3282, 7580170349482053416L ^ var5),
         4021892446448283986L,
         var5
      );
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 39274083212073L;
      d<"ç">(this, var2, var4, -9078804368365639491L, var5);
   }

   @Override
   protected int W() {
      return 0;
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
      // 000: getstatic a/q2.ab J
      // 003: ldc2_w 7976969926856
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 57824262426254
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 120949910844450
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 93196473144687
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 57010455985834
      // 022: lxor
      // 023: lstore 10
      // 025: dup2
      // 026: ldc2_w 27204230772200
      // 029: lxor
      // 02a: lstore 12
      // 02c: pop2
      // 02d: ldc2_w -6782050379680506284
      // 030: lload 2
      // 031: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: aload 0
      // 037: getfield a/q2.ef La/Po;
      // 03a: astore 22
      // 03c: astore 21
      // 03e: aload 22
      // 040: ifnull 07e
      // 043: aload 0
      // 044: aload 21
      // 046: ifnonnull 096
      // 049: goto 056
      // 04c: ldc2_w -6778976292259273090
      // 04f: lload 2
      // 050: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: lload 4
      // 058: bipush 1
      // 059: anewarray 230
      // 05c: dup_x2
      // 05d: dup_x2
      // 05e: pop
      // 05f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 062: bipush 0
      // 063: swap
      // 064: aastore
      // 065: ldc2_w -6775211802629373530
      // 068: lload 2
      // 069: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ifne 089
      // 071: goto 07e
      // 074: ldc2_w -6778976292259273090
      // 077: lload 2
      // 078: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: return
      // 07f: ldc2_w -6778976292259273090
      // 082: lload 2
      // 083: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 0
      // 08a: getfield a/q2.em La/MW;
      // 08d: ldc2_w -6780821583669090644
      // 090: lload 2
      // 091: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: checkcast a/CFf
      // 099: astore 23
      // 09b: aload 21
      // 09d: ifnonnull 0f4
      // 0a0: aload 23
      // 0a2: aload 0
      // 0a3: getfield a/q2.ed La/CFf;
      // 0a6: if_acmpeq 0e3
      // 0a9: goto 0b6
      // 0ac: ldc2_w -6778976292259273090
      // 0af: lload 2
      // 0b0: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 0
      // 0b7: lload 10
      // 0b9: aload 23
      // 0bb: bipush 2
      // 0bc: anewarray 230
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x2
      // 0c5: dup_x2
      // 0c6: pop
      // 0c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ca: bipush 0
      // 0cb: swap
      // 0cc: aastore
      // 0cd: ldc2_w -6778895008145306696
      // 0d0: lload 2
      // 0d1: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: goto 0e3
      // 0d9: ldc2_w -6778976292259273090
      // 0dc: lload 2
      // 0dd: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 0
      // 0e4: getfield a/q2.eo La/Le;
      // 0e7: fconst_1
      // 0e8: getstatic a/q2.ek La/vQ;
      // 0eb: ldc2_w -6782122008499754919
      // 0ee: lload 2
      // 0ef: invokedynamic ç (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: aload 0
      // 0f5: getfield a/q2.eo La/Le;
      // 0f8: ldc2_w -6777970855614154704
      // 0fb: lload 2
      // 0fc: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: fstore 24
      // 103: ldc_w 0.5
      // 106: ldc_w 0.5
      // 109: fload 24
      // 10b: fmul
      // 10c: fadd
      // 10d: fstore 25
      // 10f: aload 0
      // 110: ldc2_w -6781388813681927744
      // 113: lload 2
      // 114: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: fconst_2
      // 11a: fdiv
      // 11b: fstore 26
      // 11d: aload 0
      // 11e: ldc2_w -6774815647494637423
      // 121: lload 2
      // 122: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: fconst_2
      // 128: fdiv
      // 129: fstore 27
      // 12b: aload 0
      // 12c: ldc2_w -6781388813681927744
      // 12f: lload 2
      // 130: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: aload 0
      // 136: ldc2_w -6774815647494637423
      // 139: lload 2
      // 13a: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: invokestatic java/lang/Math.min (FF)F
      // 142: ldc_w 0.29
      // 145: fmul
      // 146: ldc_w 172.0
      // 149: ldc_w 236.0
      // 14c: invokestatic java/lang/Math.clamp (FFF)F
      // 14f: fstore 28
      // 151: fload 28
      // 153: ldc_w 0.43
      // 156: fmul
      // 157: fstore 29
      // 159: aload 0
      // 15a: aload 21
      // 15c: ifnonnull 186
      // 15f: getfield a/q2.e6 Ljava/util/List;
      // 162: invokeinterface java/util/List.isEmpty ()Z 1
      // 167: ifeq 185
      // 16a: goto 177
      // 16d: ldc2_w -6778976292259273090
      // 170: lload 2
      // 171: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: athrow
      // 177: bipush -1
      // 178: goto 1e8
      // 17b: ldc2_w -6778976292259273090
      // 17e: lload 2
      // 17f: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 0
      // 186: aload 0
      // 187: getfield a/q2.e3 F
      // 18a: aload 0
      // 18b: getfield a/q2.eM F
      // 18e: fload 26
      // 190: fload 27
      // 192: fload 29
      // 194: fload 25
      // 196: fmul
      // 197: fload 28
      // 199: fload 25
      // 19b: fmul
      // 19c: lload 6
      // 19e: dup2_x1
      // 19f: pop2
      // 1a0: bipush 7
      // 1a2: anewarray 230
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1aa: bipush 6
      // 1ac: swap
      // 1ad: aastore
      // 1ae: dup_x2
      // 1af: dup_x2
      // 1b0: pop
      // 1b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b4: bipush 5
      // 1b5: swap
      // 1b6: aastore
      // 1b7: dup_x1
      // 1b8: swap
      // 1b9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1bc: bipush 4
      // 1bd: swap
      // 1be: aastore
      // 1bf: dup_x1
      // 1c0: swap
      // 1c1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c4: bipush 3
      // 1c5: swap
      // 1c6: aastore
      // 1c7: dup_x1
      // 1c8: swap
      // 1c9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1cc: bipush 2
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x1
      // 1d0: swap
      // 1d1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1d4: bipush 1
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1dc: bipush 0
      // 1dd: swap
      // 1de: aastore
      // 1df: ldc2_w -6774721577599347997
      // 1e2: lload 2
      // 1e3: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: istore 30
      // 1ea: iload 30
      // 1ec: aload 0
      // 1ed: getfield a/q2.el I
      // 1f0: swap
      // 1f1: dup_x1
      // 1f2: istore 35
      // 1f4: aload 21
      // 1f6: ifnonnull 23c
      // 1f9: if_icmpeq 220
      // 1fc: goto 209
      // 1ff: ldc2_w -6778976292259273090
      // 202: lload 2
      // 203: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: iload 35
      // 20b: sipush 10634
      // 20e: ldc2_w 5796009091471359052
      // 211: lload 2
      // 212: lxor
      // 213: invokedynamic n (IJ)I bsm=a/q2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: ixor
      // 219: istore 36
      // 21b: aload 21
      // 21d: ifnull 59f
      // 220: iload 35
      // 222: sipush 23241
      // 225: ldc2_w 5876327402569289484
      // 228: lload 2
      // 229: lxor
      // 22a: invokedynamic n (IJ)I bsm=a/q2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: goto 23c
      // 232: ldc2_w -6778976292259273090
      // 235: lload 2
      // 236: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: athrow
      // 23c: ixor
      // 23d: istore 36
      // 23f: aload 21
      // 241: ifnull 59f
      // 244: aload 0
      // 245: aload 21
      // 247: ifnonnull 304
      // 24a: goto 257
      // 24d: ldc2_w -6778976292259273090
      // 250: lload 2
      // 251: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: athrow
      // 257: getfield a/q2.el I
      // 25a: iflt 2ef
      // 25d: goto 26a
      // 260: ldc2_w -6778976292259273090
      // 263: lload 2
      // 264: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: athrow
      // 26a: aload 0
      // 26b: getfield a/q2.el I
      // 26e: aload 0
      // 26f: getfield a/q2.e6 Ljava/util/List;
      // 272: invokeinterface java/util/List.size ()I 1
      // 277: swap
      // 278: aload 21
      // 27a: ifnonnull 2c3
      // 27d: goto 28a
      // 280: ldc2_w -6778976292259273090
      // 283: lload 2
      // 284: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: athrow
      // 28a: dup_x1
      // 28b: istore 35
      // 28d: if_icmpge 2a7
      // 290: iload 35
      // 292: sipush 17582
      // 295: ldc2_w 7777960188428472685
      // 298: lload 2
      // 299: lxor
      // 29a: invokedynamic n (IJ)I bsm=a/q2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: ixor
      // 2a0: istore 36
      // 2a2: aload 21
      // 2a4: ifnull 59f
      // 2a7: iload 35
      // 2a9: sipush 22445
      // 2ac: ldc2_w 8416103439469560425
      // 2af: lload 2
      // 2b0: lxor
      // 2b1: invokedynamic n (IJ)I bsm=a/q2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: goto 2c3
      // 2b9: ldc2_w -6778976292259273090
      // 2bc: lload 2
      // 2bd: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: athrow
      // 2c3: ixor
      // 2c4: istore 36
      // 2c6: aload 21
      // 2c8: ifnull 59f
      // 2cb: aload 0
      // 2cc: getfield a/q2.e6 Ljava/util/List;
      // 2cf: aload 0
      // 2d0: getfield a/q2.el I
      // 2d3: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 2d8: checkcast a/fu
      // 2db: bipush 0
      // 2dc: anewarray 230
      // 2df: invokevirtual a/fu.K ([Ljava/lang/Object;)V
      // 2e2: goto 2ef
      // 2e5: ldc2_w -6778976292259273090
      // 2e8: lload 2
      // 2e9: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ee: athrow
      // 2ef: aload 0
      // 2f0: getfield a/q2.eL La/Le;
      // 2f3: fconst_0
      // 2f4: ldc2_w -6778701225331138598
      // 2f7: lload 2
      // 2f8: invokedynamic ç (Ljava/lang/Object;FJJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: aload 0
      // 2fe: iload 30
      // 300: putfield a/q2.el I
      // 303: aload 0
      // 304: getfield a/q2.ey La/fh;
      // 307: iload 30
      // 309: ldc2_w -6781452548685702939
      // 30c: lload 2
      // 30d: invokedynamic ç (Ljava/lang/Object;IJJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: aload 0
      // 313: getfield a/q2.e6 Ljava/util/List;
      // 316: invokeinterface java/util/List.isEmpty ()Z 1
      // 31b: dup
      // 31c: aload 21
      // 31e: ifnonnull 359
      // 321: istore 35
      // 323: ifeq 33d
      // 326: iload 35
      // 328: sipush 16661
      // 32b: ldc2_w 8562014139990660311
      // 32e: lload 2
      // 32f: lxor
      // 330: invokedynamic n (IJ)I bsm=a/q2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 335: ixor
      // 336: istore 36
      // 338: aload 21
      // 33a: ifnull 59f
      // 33d: iload 35
      // 33f: sipush 8606
      // 342: ldc2_w 8487050087881028703
      // 345: lload 2
      // 346: lxor
      // 347: invokedynamic n (IJ)I bsm=a/q2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: goto 359
      // 34f: ldc2_w -6778976292259273090
      // 352: lload 2
      // 353: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: athrow
      // 359: ixor
      // 35a: istore 36
      // 35c: aload 21
      // 35e: ifnull 59f
      // 361: return
      // 362: ldc2_w -6778976292259273090
      // 365: lload 2
      // 366: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: athrow
      // 36c: aload 1
      // 36d: fload 24
      // 36f: fconst_0
      // 370: fconst_1
      // 371: invokestatic java/lang/Math.clamp (FFF)F
      // 374: ldc2_w -6775442348239324273
      // 377: lload 2
      // 378: invokedynamic ç (Ljava/lang/Object;FJJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37d: aload 1
      // 37e: fload 26
      // 380: fload 27
      // 382: ldc2_w -6780270105848479356
      // 385: lload 2
      // 386: invokedynamic ç (Ljava/lang/Object;FFJJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: aload 1
      // 38c: fload 25
      // 38e: fload 25
      // 390: ldc2_w -6780518154977165814
      // 393: lload 2
      // 394: invokedynamic ç (Ljava/lang/Object;FFJJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: aload 1
      // 39a: fload 26
      // 39c: fneg
      // 39d: fload 27
      // 39f: fneg
      // 3a0: ldc2_w -6780270105848479356
      // 3a3: lload 2
      // 3a4: invokedynamic ç (Ljava/lang/Object;FFJJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: ldc_w 360.0
      // 3ac: aload 0
      // 3ad: getfield a/q2.e6 Ljava/util/List;
      // 3b0: invokeinterface java/util/List.size ()I 1
      // 3b5: i2f
      // 3b6: fdiv
      // 3b7: fstore 31
      // 3b9: ldc -90.0
      // 3bb: fload 31
      // 3bd: ldc_w 0.5
      // 3c0: fmul
      // 3c1: fsub
      // 3c2: fstore 32
      // 3c4: fconst_0
      // 3c5: fstore 33
      // 3c7: aload 0
      // 3c8: aload 21
      // 3ca: ifnonnull 401
      // 3cd: getfield a/q2.el I
      // 3d0: iflt 400
      // 3d3: goto 3e0
      // 3d6: ldc2_w -6778976292259273090
      // 3d9: lload 2
      // 3da: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: athrow
      // 3e0: aload 0
      // 3e1: getfield a/q2.eL La/Le;
      // 3e4: fconst_1
      // 3e5: getstatic a/q2.ez La/vQ;
      // 3e8: ldc2_w -6782122008499754919
      // 3eb: lload 2
      // 3ec: invokedynamic ç (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: aload 0
      // 3f2: getfield a/q2.eL La/Le;
      // 3f5: ldc2_w -6777970855614154704
      // 3f8: lload 2
      // 3f9: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: fstore 33
      // 400: aload 0
      // 401: getfield a/q2.es La/T7;
      // 404: fload 29
      // 406: fload 28
      // 408: fload 32
      // 40a: aload 0
      // 40b: getfield a/q2.el I
      // 40e: i2f
      // 40f: fload 31
      // 411: fmul
      // 412: fadd
      // 413: fload 32
      // 415: aload 0
      // 416: getfield a/q2.el I
      // 419: bipush 1
      // 41a: iadd
      // 41b: i2f
      // 41c: fload 31
      // 41e: fmul
      // 41f: fadd
      // 420: fload 33
      // 422: bipush 5
      // 423: anewarray 230
      // 426: dup_x1
      // 427: swap
      // 428: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 42b: bipush 4
      // 42c: swap
      // 42d: aastore
      // 42e: dup_x1
      // 42f: swap
      // 430: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 433: bipush 3
      // 434: swap
      // 435: aastore
      // 436: dup_x1
      // 437: swap
      // 438: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 43b: bipush 2
      // 43c: swap
      // 43d: aastore
      // 43e: dup_x1
      // 43f: swap
      // 440: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 443: bipush 1
      // 444: swap
      // 445: aastore
      // 446: dup_x1
      // 447: swap
      // 448: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 44b: bipush 0
      // 44c: swap
      // 44d: aastore
      // 44e: invokevirtual a/T7.e ([Ljava/lang/Object;)V
      // 451: aload 1
      // 452: aload 0
      // 453: getfield a/q2.es La/T7;
      // 456: fload 26
      // 458: fload 28
      // 45a: fsub
      // 45b: fload 27
      // 45d: fload 28
      // 45f: fsub
      // 460: fload 28
      // 462: fconst_2
      // 463: fmul
      // 464: fload 28
      // 466: fconst_2
      // 467: fmul
      // 468: ldc2_w -6781169851970464942
      // 46b: lload 2
      // 46c: invokedynamic J (JJ)La/G4; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 471: ldc2_w -6780555472904214325
      // 474: lload 2
      // 475: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47a: bipush 0
      // 47b: istore 34
      // 47d: iload 34
      // 47f: aload 0
      // 480: getfield a/q2.e6 Ljava/util/List;
      // 483: invokeinterface java/util/List.size ()I 1
      // 488: if_icmpge 51d
      // 48b: aload 0
      // 48c: aload 1
      // 48d: aload 21
      // 48f: ifnonnull 51f
      // 492: aload 22
      // 494: iload 34
      // 496: fload 26
      // 498: fload 27
      // 49a: lload 12
      // 49c: fload 29
      // 49e: fload 28
      // 4a0: fload 32
      // 4a2: iload 34
      // 4a4: i2f
      // 4a5: fload 31
      // 4a7: fmul
      // 4a8: fadd
      // 4a9: fload 31
      // 4ab: bipush 10
      // 4ad: anewarray 230
      // 4b0: dup_x1
      // 4b1: swap
      // 4b2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b5: bipush 9
      // 4b7: swap
      // 4b8: aastore
      // 4b9: dup_x1
      // 4ba: swap
      // 4bb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4be: bipush 8
      // 4c0: swap
      // 4c1: aastore
      // 4c2: dup_x1
      // 4c3: swap
      // 4c4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4c7: bipush 7
      // 4c9: swap
      // 4ca: aastore
      // 4cb: dup_x1
      // 4cc: swap
      // 4cd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4d0: bipush 6
      // 4d2: swap
      // 4d3: aastore
      // 4d4: dup_x2
      // 4d5: dup_x2
      // 4d6: pop
      // 4d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4da: bipush 5
      // 4db: swap
      // 4dc: aastore
      // 4dd: dup_x1
      // 4de: swap
      // 4df: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4e2: bipush 4
      // 4e3: swap
      // 4e4: aastore
      // 4e5: dup_x1
      // 4e6: swap
      // 4e7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4ea: bipush 3
      // 4eb: swap
      // 4ec: aastore
      // 4ed: dup_x1
      // 4ee: swap
      // 4ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4f2: bipush 2
      // 4f3: swap
      // 4f4: aastore
      // 4f5: dup_x1
      // 4f6: swap
      // 4f7: bipush 1
      // 4f8: swap
      // 4f9: aastore
      // 4fa: dup_x1
      // 4fb: swap
      // 4fc: bipush 0
      // 4fd: swap
      // 4fe: aastore
      // 4ff: ldc2_w -6781565844968291364
      // 502: lload 2
      // 503: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 508: aload 21
      // 50a: iinc 34 1
      // 50d: ifnull 47d
      // 510: goto 51d
      // 513: ldc2_w -6778976292259273090
      // 516: lload 2
      // 517: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51c: athrow
      // 51d: aload 0
      // 51e: aload 1
      // 51f: aload 22
      // 521: fload 26
      // 523: fload 27
      // 525: fload 29
      // 527: fload 31
      // 529: fload 32
      // 52b: fstore 14
      // 52d: fstore 15
      // 52f: fstore 16
      // 531: fstore 17
      // 533: fstore 18
      // 535: astore 19
      // 537: astore 20
      // 539: lload 8
      // 53b: aload 20
      // 53d: aload 19
      // 53f: fload 18
      // 541: fload 17
      // 543: fload 16
      // 545: fload 15
      // 547: fload 14
      // 549: bipush 8
      // 54b: anewarray 230
      // 54e: dup_x1
      // 54f: swap
      // 550: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 553: bipush 7
      // 555: swap
      // 556: aastore
      // 557: dup_x1
      // 558: swap
      // 559: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 55c: bipush 6
      // 55e: swap
      // 55f: aastore
      // 560: dup_x1
      // 561: swap
      // 562: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 565: bipush 5
      // 566: swap
      // 567: aastore
      // 568: dup_x1
      // 569: swap
      // 56a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 56d: bipush 4
      // 56e: swap
      // 56f: aastore
      // 570: dup_x1
      // 571: swap
      // 572: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 575: bipush 3
      // 576: swap
      // 577: aastore
      // 578: dup_x1
      // 579: swap
      // 57a: bipush 2
      // 57b: swap
      // 57c: aastore
      // 57d: dup_x1
      // 57e: swap
      // 57f: bipush 1
      // 580: swap
      // 581: aastore
      // 582: dup_x2
      // 583: dup_x2
      // 584: pop
      // 585: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 588: bipush 0
      // 589: swap
      // 58a: aastore
      // 58b: ldc2_w -6778813589871785392
      // 58e: lload 2
      // 58f: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 594: aload 1
      // 595: ldc2_w -6774633496143396718
      // 598: lload 2
      // 599: invokedynamic ç (Ljava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59e: return
      // 59f: iload 36
      // 5a1: iload 35
      // 5a3: ixor
      // 5a4: sipush 16661
      // 5a7: ldc2_w 8562014139990660311
      // 5aa: lload 2
      // 5ab: lxor
      // 5ac: invokedynamic n (IJ)I bsm=a/q2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b1: ixor
      // 5b2: tableswitch 38 0 5 -593 -582 -672 -707 -743 -878
      // 5d8: aconst_null
      // 5d9: athrow
      // try (33 -> 38): 39 a/Pl
      // try (35 -> 57): 58 a/Pl
      // try (43 -> 63): 63 a/Pl
      // try (74 -> 80): 81 a/Pl
      // try (76 -> 105): 106 a/Pl
      // try (162 -> 168): 169 a/Pl
      // try (165 -> 175): 175 a/Pl
      // try (250 -> 253): 254 a/Pl
      // try (266 -> 274): 275 a/Pl
      // try (281 -> 286): 287 a/Pl
      // try (283 -> 293): 294 a/Pl
      // try (291 -> 306): 307 a/Pl
      // try (322 -> 330): 331 a/Pl
      // try (337 -> 348): 349 a/Pl
      // try (384 -> 392): 393 a/Pl
      // try (399 -> 402): 402 a/Pl
      // try (449 -> 454): 455 a/Pl
      // try (554 -> 639): 640 a/Pl
   }

   private void m(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 12
      // 00c: dup
      // 00d: bipush 5
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 4
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 11
      // 022: dup
      // 023: bipush 1
      // 024: aaload
      // 025: checkcast a/Po
      // 028: astore 9
      // 02a: dup
      // 02b: bipush 9
      // 02d: aaload
      // 02e: checkcast java/lang/Float
      // 031: invokevirtual java/lang/Float.floatValue ()F
      // 034: fstore 10
      // 036: dup
      // 037: bipush 4
      // 038: aaload
      // 039: checkcast java/lang/Float
      // 03c: invokevirtual java/lang/Float.floatValue ()F
      // 03f: fstore 2
      // 040: dup
      // 041: bipush 0
      // 042: aaload
      // 043: checkcast a/KN
      // 046: astore 7
      // 048: dup
      // 049: bipush 7
      // 04b: aaload
      // 04c: checkcast java/lang/Float
      // 04f: invokevirtual java/lang/Float.floatValue ()F
      // 052: fstore 3
      // 053: dup
      // 054: bipush 8
      // 056: aaload
      // 057: checkcast java/lang/Float
      // 05a: invokevirtual java/lang/Float.floatValue ()F
      // 05d: fstore 6
      // 05f: dup
      // 060: bipush 6
      // 062: aaload
      // 063: checkcast java/lang/Float
      // 066: invokevirtual java/lang/Float.floatValue ()F
      // 069: fstore 8
      // 06b: pop
      // 06c: getstatic a/q2.ab J
      // 06f: lload 4
      // 071: lxor
      // 072: lstore 4
      // 074: lload 4
      // 076: dup2
      // 077: ldc2_w 131065330303293
      // 07a: lxor
      // 07b: lstore 13
      // 07d: dup2
      // 07e: ldc2_w 133743724060989
      // 081: lxor
      // 082: lstore 15
      // 084: dup2
      // 085: ldc2_w 66400789048334
      // 088: lxor
      // 089: lstore 17
      // 08b: pop2
      // 08c: ldc2_w -8271919931860766079
      // 08f: lload 4
      // 091: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: aload 0
      // 097: getfield a/q2.e6 Ljava/util/List;
      // 09a: iload 11
      // 09c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0a1: checkcast a/fu
      // 0a4: astore 20
      // 0a6: astore 19
      // 0a8: iload 11
      // 0aa: aload 19
      // 0ac: ifnonnull 0d3
      // 0af: aload 0
      // 0b0: getfield a/q2.el I
      // 0b3: if_icmpne 0d6
      // 0b6: goto 0c4
      // 0b9: ldc2_w -8270489904233362773
      // 0bc: lload 4
      // 0be: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: bipush 1
      // 0c5: goto 0d3
      // 0c8: ldc2_w -8270489904233362773
      // 0cb: lload 4
      // 0cd: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: goto 0d7
      // 0d6: bipush 0
      // 0d7: istore 21
      // 0d9: aload 20
      // 0db: lload 15
      // 0dd: iload 21
      // 0df: bipush 2
      // 0e0: anewarray 230
      // 0e3: dup_x1
      // 0e4: swap
      // 0e5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e8: bipush 1
      // 0e9: swap
      // 0ea: aastore
      // 0eb: dup_x2
      // 0ec: dup_x2
      // 0ed: pop
      // 0ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: invokevirtual a/fu.Y ([Ljava/lang/Object;)F
      // 0f7: fstore 22
      // 0f9: fload 6
      // 0fb: fload 10
      // 0fd: ldc_w 0.5
      // 100: fmul
      // 101: fadd
      // 102: f2d
      // 103: invokestatic java/lang/Math.toRadians (D)D
      // 106: d2f
      // 107: fstore 23
      // 109: fload 8
      // 10b: lload 17
      // 10d: fload 3
      // 10e: fload 10
      // 110: bipush 4
      // 111: anewarray 230
      // 114: dup_x1
      // 115: swap
      // 116: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 119: bipush 3
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x1
      // 11d: swap
      // 11e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 121: bipush 2
      // 122: swap
      // 123: aastore
      // 124: dup_x2
      // 125: dup_x2
      // 126: pop
      // 127: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12a: bipush 1
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 132: bipush 0
      // 133: swap
      // 134: aastore
      // 135: ldc2_w -8271832489964749447
      // 138: lload 4
      // 13a: invokedynamic l (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: ldc_w 6.0
      // 142: fload 22
      // 144: fmul
      // 145: fadd
      // 146: fstore 24
      // 148: fload 12
      // 14a: fload 23
      // 14c: f2d
      // 14d: invokestatic java/lang/Math.cos (D)D
      // 150: d2f
      // 151: fload 24
      // 153: fmul
      // 154: fadd
      // 155: fstore 25
      // 157: fload 2
      // 158: fload 23
      // 15a: f2d
      // 15b: invokestatic java/lang/Math.sin (D)D
      // 15e: d2f
      // 15f: fload 24
      // 161: fmul
      // 162: fadd
      // 163: fstore 26
      // 165: aload 20
      // 167: bipush 0
      // 168: anewarray 230
      // 16b: invokevirtual a/fu.I ([Ljava/lang/Object;)La/WN;
      // 16e: ifnonnull 180
      // 171: bipush 1
      // 172: goto 181
      // 175: ldc2_w -8270489904233362773
      // 178: lload 4
      // 17a: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: bipush 0
      // 181: istore 27
      // 183: iload 27
      // 185: ifeq 199
      // 188: ldc_w 0.3
      // 18b: goto 19c
      // 18e: ldc2_w -8270489904233362773
      // 191: lload 4
      // 193: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: ldc_w 0.5
      // 19c: fstore 28
      // 19e: iload 27
      // 1a0: ifeq 1b3
      // 1a3: fload 28
      // 1a5: goto 1c2
      // 1a8: ldc2_w -8270489904233362773
      // 1ab: lload 4
      // 1ad: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: athrow
      // 1b3: fload 28
      // 1b5: fconst_1
      // 1b6: fload 28
      // 1b8: fsub
      // 1b9: fload 22
      // 1bb: fmul
      // 1bc: fadd
      // 1bd: fconst_0
      // 1be: fconst_1
      // 1bf: invokestatic java/lang/Math.clamp (FFF)F
      // 1c2: fstore 29
      // 1c4: ldc2_w 11.0
      // 1c7: ldc2_w 12.0
      // 1ca: fload 22
      // 1cc: f2d
      // 1cd: ldc2_w -8272459571707681053
      // 1d0: lload 4
      // 1d2: invokedynamic l (DDDJJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: ldc 12.0
      // 1d9: fdiv
      // 1da: fstore 30
      // 1dc: aload 0
      // 1dd: getfield a/q2.ee Ljava/util/List;
      // 1e0: iload 11
      // 1e2: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1e7: checkcast a/sQ
      // 1ea: aload 20
      // 1ec: bipush 0
      // 1ed: anewarray 230
      // 1f0: invokevirtual a/fu.l ([Ljava/lang/Object;)Ljava/lang/String;
      // 1f3: aload 0
      // 1f4: getfield a/q2.eX La/a1;
      // 1f7: ldc2_w -8272217553299508740
      // 1fa: lload 4
      // 1fc: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/gP; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: astore 31
      // 203: aload 31
      // 205: ldc2_w -8271045717778314898
      // 208: lload 4
      // 20a: invokedynamic l (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: fload 30
      // 211: fmul
      // 212: fstore 32
      // 214: ldc2_w 60.0
      // 217: ldc2_w 68.0
      // 21a: fload 22
      // 21c: f2d
      // 21d: ldc2_w -8272459571707681053
      // 220: lload 4
      // 222: invokedynamic l (DDDJJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: fstore 33
      // 229: fload 26
      // 22b: fload 33
      // 22d: fload 32
      // 22f: fadd
      // 230: ldc_w 0.5
      // 233: fmul
      // 234: fsub
      // 235: fstore 34
      // 237: iload 27
      // 239: ifeq 253
      // 23c: fload 26
      // 23e: fload 32
      // 240: ldc_w 0.5
      // 243: fmul
      // 244: fsub
      // 245: goto 258
      // 248: ldc2_w -8270489904233362773
      // 24b: lload 4
      // 24d: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: athrow
      // 253: fload 34
      // 255: fload 33
      // 257: fadd
      // 258: fstore 35
      // 25a: iload 27
      // 25c: ifne 2fd
      // 25f: aload 0
      // 260: getfield a/q2.e2 Ljava/util/List;
      // 263: iload 11
      // 265: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 26a: checkcast a/Tp
      // 26d: astore 36
      // 26f: aload 36
      // 271: aload 20
      // 273: lload 13
      // 275: iload 21
      // 277: bipush 2
      // 278: anewarray 230
      // 27b: dup_x1
      // 27c: swap
      // 27d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 280: bipush 1
      // 281: swap
      // 282: aastore
      // 283: dup_x2
      // 284: dup_x2
      // 285: pop
      // 286: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 289: bipush 0
      // 28a: swap
      // 28b: aastore
      // 28c: invokevirtual a/fu.f ([Ljava/lang/Object;)La/a_;
      // 28f: ldc2_w 29.0
      // 292: ldc2_w 33.0
      // 295: fload 22
      // 297: f2d
      // 298: ldc2_w -8272459571707681053
      // 29b: lload 4
      // 29d: invokedynamic l (DDDJJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: iload 21
      // 2a4: bipush 3
      // 2a5: anewarray 230
      // 2a8: dup_x1
      // 2a9: swap
      // 2aa: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2ad: bipush 2
      // 2ae: swap
      // 2af: aastore
      // 2b0: dup_x1
      // 2b1: swap
      // 2b2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2b5: bipush 1
      // 2b6: swap
      // 2b7: aastore
      // 2b8: dup_x1
      // 2b9: swap
      // 2ba: bipush 0
      // 2bb: swap
      // 2bc: aastore
      // 2bd: invokevirtual a/Tp.S ([Ljava/lang/Object;)V
      // 2c0: fload 34
      // 2c2: fload 33
      // 2c4: ldc_w 0.5
      // 2c7: fmul
      // 2c8: fadd
      // 2c9: ldc_w 6.0
      // 2cc: fadd
      // 2cd: fstore 37
      // 2cf: aload 7
      // 2d1: aload 36
      // 2d3: fload 25
      // 2d5: fload 33
      // 2d7: ldc_w 0.5
      // 2da: fmul
      // 2db: fsub
      // 2dc: fload 37
      // 2de: fload 33
      // 2e0: ldc_w 0.5
      // 2e3: fmul
      // 2e4: fsub
      // 2e5: fload 33
      // 2e7: fload 33
      // 2e9: ldc2_w -8272799943075922041
      // 2ec: lload 4
      // 2ee: invokedynamic J (JJ)La/G4; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: ldc2_w -8272042681453607906
      // 2f6: lload 4
      // 2f8: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: fload 25
      // 2ff: aload 31
      // 301: ldc2_w -8272640424532060348
      // 304: lload 4
      // 306: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: fload 30
      // 30d: fmul
      // 30e: ldc_w 0.5
      // 311: fmul
      // 312: fsub
      // 313: fstore 36
      // 315: aload 7
      // 317: ldc2_w -8271224670419850549
      // 31a: lload 4
      // 31c: invokedynamic ç (Ljava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: aload 7
      // 323: fload 36
      // 325: fload 35
      // 327: ldc2_w -8272327490633749167
      // 32a: lload 4
      // 32c: invokedynamic ç (Ljava/lang/Object;FFJJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: aload 7
      // 333: fload 30
      // 335: fload 30
      // 337: ldc2_w -8272075592667524385
      // 33a: lload 4
      // 33c: invokedynamic ç (Ljava/lang/Object;FFJJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: aload 7
      // 343: aload 31
      // 345: fconst_0
      // 346: fconst_0
      // 347: aload 9
      // 349: new a/IO
      // 34c: dup
      // 34d: ldc2_w -8273077897357699720
      // 350: lload 4
      // 352: invokedynamic J (JJ)La/c1; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: fload 29
      // 359: invokespecial a/IO.<init> (La/c1;F)V
      // 35c: ldc2_w -8270884388927121123
      // 35f: lload 4
      // 361: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: ldc2_w -8272588152767278641
      // 369: lload 4
      // 36b: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: aload 7
      // 372: ldc2_w -8273456661037241273
      // 375: lload 4
      // 377: invokedynamic ç (Ljava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: return
      // try (88 -> 94): 95 a/Pl
      // try (91 -> 100): 101 a/Pl
      // try (194 -> 201): 201 a/Pl
      // try (207 -> 211): 211 a/Pl
      // try (217 -> 221): 221 a/Pl
      // try (284 -> 292): 292 a/Pl
   }

   private void X(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 9
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 10
      // 017: dup
      // 018: bipush 7
      // 01a: aaload
      // 01b: checkcast java/lang/Float
      // 01e: invokevirtual java/lang/Float.floatValue ()F
      // 021: fstore 6
      // 023: dup
      // 024: bipush 5
      // 025: aaload
      // 026: checkcast java/lang/Float
      // 029: invokevirtual java/lang/Float.floatValue ()F
      // 02c: fstore 8
      // 02e: dup
      // 02f: bipush 1
      // 030: aaload
      // 031: checkcast a/KN
      // 034: astore 3
      // 035: dup
      // 036: bipush 6
      // 038: aaload
      // 039: checkcast java/lang/Float
      // 03c: invokevirtual java/lang/Float.floatValue ()F
      // 03f: fstore 7
      // 041: dup
      // 042: bipush 0
      // 043: aaload
      // 044: checkcast java/lang/Long
      // 047: invokevirtual java/lang/Long.longValue ()J
      // 04a: lstore 4
      // 04c: dup
      // 04d: bipush 2
      // 04e: aaload
      // 04f: checkcast a/Po
      // 052: astore 2
      // 053: pop
      // 054: getstatic a/q2.ab J
      // 057: lload 4
      // 059: lxor
      // 05a: lstore 4
      // 05c: fload 8
      // 05e: ldc_w 1.65
      // 061: fmul
      // 062: fstore 12
      // 064: fload 10
      // 066: fload 12
      // 068: ldc_w 0.5
      // 06b: fmul
      // 06c: fsub
      // 06d: fstore 13
      // 06f: fload 9
      // 071: fload 12
      // 073: ldc_w 0.5
      // 076: fmul
      // 077: fsub
      // 078: fstore 14
      // 07a: aload 0
      // 07b: getfield a/q2.ev La/Hp;
      // 07e: fload 12
      // 080: ldc_w 0.5
      // 083: fmul
      // 084: f2d
      // 085: ldc2_w 7908263780917547989
      // 088: lload 4
      // 08a: invokedynamic ç (Ljava/lang/Object;DJJ)La/G4; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: astore 15
      // 091: ldc2_w 7904785848390439430
      // 094: lload 4
      // 096: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: aload 3
      // 09c: ldc2_w 7902335916403446853
      // 09f: lload 4
      // 0a1: invokedynamic J (JJ)La/CJr; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: fload 13
      // 0a8: fload 14
      // 0aa: fload 12
      // 0ac: fload 12
      // 0ae: aload 15
      // 0b0: ldc2_w 7907492975959974979
      // 0b3: lload 4
      // 0b5: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: aload 3
      // 0bb: fload 13
      // 0bd: fload 14
      // 0bf: fload 12
      // 0c1: fload 12
      // 0c3: aload 15
      // 0c5: aload 2
      // 0c6: getstatic a/q2.e0 La/IO;
      // 0c9: ldc2_w 7903999895693113754
      // 0cc: lload 4
      // 0ce: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w 7901732555185381367
      // 0d6: lload 4
      // 0d8: invokedynamic ç (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: fload 12
      // 0df: ldc_w 0.5
      // 0e2: fmul
      // 0e3: ldc_w 4.0
      // 0e6: fsub
      // 0e7: fstore 16
      // 0e9: fload 12
      // 0eb: ldc_w 0.05
      // 0ee: fmul
      // 0ef: fstore 17
      // 0f1: ldc_w 8.0
      // 0f4: fload 7
      // 0f6: ldc_w 0.34
      // 0f9: fmul
      // 0fa: invokestatic java/lang/Math.min (FF)F
      // 0fd: fstore 18
      // 0ff: astore 11
      // 101: bipush 0
      // 102: istore 19
      // 104: iload 19
      // 106: aload 0
      // 107: getfield a/q2.e6 Ljava/util/List;
      // 10a: invokeinterface java/util/List.size ()I 1
      // 10f: if_icmpge 184
      // 112: fload 6
      // 114: iload 19
      // 116: i2f
      // 117: fload 7
      // 119: fmul
      // 11a: fadd
      // 11b: fload 18
      // 11d: ldc_w 0.5
      // 120: fmul
      // 121: fadd
      // 122: fstore 20
      // 124: aload 11
      // 126: ifnonnull 1cd
      // 129: fload 6
      // 12b: iload 19
      // 12d: bipush 1
      // 12e: iadd
      // 12f: i2f
      // 130: fload 7
      // 132: fmul
      // 133: fadd
      // 134: fload 18
      // 136: ldc_w 0.5
      // 139: fmul
      // 13a: fsub
      // 13b: fstore 21
      // 13d: aload 3
      // 13e: fload 10
      // 140: fload 9
      // 142: fload 16
      // 144: fload 17
      // 146: fload 20
      // 148: fload 21
      // 14a: aload 2
      // 14b: iload 19
      // 14d: aload 0
      // 14e: getfield a/q2.el I
      // 151: if_icmpne 165
      // 154: getstatic a/q2.eW La/IO;
      // 157: goto 168
      // 15a: ldc2_w 7907790153330502188
      // 15d: lload 4
      // 15f: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: getstatic a/q2.eD La/IO;
      // 168: ldc2_w 7903999895693113754
      // 16b: lload 4
      // 16d: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ldc2_w 7904856089481189153
      // 175: lload 4
      // 177: invokedynamic ç (Ljava/lang/Object;FFFFFFLjava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: aload 11
      // 17e: iinc 19 1
      // 181: ifnull 104
      // 184: lload 4
      // 186: lconst_0
      // 187: lcmp
      // 188: ifle 1cd
      // 18b: aload 0
      // 18c: aload 11
      // 18e: ifnonnull 1c0
      // 191: getfield a/q2.el I
      // 194: iflt 1cd
      // 197: goto 1a5
      // 19a: ldc2_w 7907790153330502188
      // 19d: lload 4
      // 19f: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: aload 0
      // 1a6: getfield a/q2.e6 Ljava/util/List;
      // 1a9: aload 0
      // 1aa: getfield a/q2.el I
      // 1ad: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1b2: goto 1c0
      // 1b5: ldc2_w 7907790153330502188
      // 1b8: lload 4
      // 1ba: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: athrow
      // 1c0: checkcast a/fu
      // 1c3: bipush 0
      // 1c4: anewarray 230
      // 1c7: invokevirtual a/fu.l ([Ljava/lang/Object;)Ljava/lang/String;
      // 1ca: goto 1d0
      // 1cd: getstatic a/q2.bb Ljava/lang/String;
      // 1d0: astore 19
      // 1d2: aload 0
      // 1d3: getfield a/q2.eq La/sQ;
      // 1d6: aload 19
      // 1d8: aload 0
      // 1d9: getfield a/q2.eZ La/a1;
      // 1dc: ldc2_w 7905050489580622203
      // 1df: lload 4
      // 1e1: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/gP; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: astore 20
      // 1e8: aload 3
      // 1e9: aload 20
      // 1eb: fload 10
      // 1ed: aload 20
      // 1ef: ldc2_w 7905753732998313923
      // 1f2: lload 4
      // 1f4: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: ldc_w 0.5
      // 1fc: fmul
      // 1fd: fsub
      // 1fe: fload 9
      // 200: aload 20
      // 202: ldc2_w 7903847869610797545
      // 205: lload 4
      // 207: invokedynamic l (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ldc_w 0.5
      // 20f: fmul
      // 210: fsub
      // 211: aload 2
      // 212: getstatic a/q2.eW La/IO;
      // 215: ldc2_w 7903999895693113754
      // 218: lload 4
      // 21a: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: ldc2_w 7905665181376344392
      // 222: lload 4
      // 224: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: return
      // try (157 -> 171): 171 a/Pl
      // try (189 -> 194): 195 a/Pl
      // try (192 -> 204): 205 a/Pl
   }

   @Override
   protected void M(CFK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/q2.ab J
      // 03: ldc2_w 135184154790228
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5799841023201177544
      // 0b: lload 2
      // 0c: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 5b
      // 19: ldc2_w 5793763731475256970
      // 1c: lload 2
      // 1d: invokedynamic ç (Ljava/lang/Object;JJ)La/OB; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 0
      // 23: if_acmpeq 3e
      // 26: goto 33
      // 29: ldc2_w 5796204501222594530
      // 2c: lload 2
      // 2d: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: return
      // 34: ldc2_w 5796204501222594530
      // 37: lload 2
      // 38: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: aload 1
      // 40: ldc2_w 5798480950268198708
      // 43: lload 2
      // 44: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: putfield a/q2.e3 F
      // 4c: aload 0
      // 4d: aload 1
      // 4e: ldc2_w 5796155456339831755
      // 51: lload 2
      // 52: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: putfield a/q2.eM F
      // 5a: aload 1
      // 5b: aload 4
      // 5d: ifnonnull 90
      // 60: ldc2_w 5792775817451723806
      // 63: lload 2
      // 64: invokedynamic ç (Ljava/lang/Object;JJ)La/n8; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w 5799644835715968154
      // 6c: lload 2
      // 6d: invokedynamic J (JJ)La/n8; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: if_acmpne f3
      // 75: goto 82
      // 78: ldc2_w 5796204501222594530
      // 7b: lload 2
      // 7c: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 1
      // 83: goto 90
      // 86: ldc2_w 5796204501222594530
      // 89: lload 2
      // 8a: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: ldc2_w 5793513967015040213
      // 93: lload 2
      // 94: invokedynamic ç (Ljava/lang/Object;JJ)La/fS; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: ldc2_w 5798752252792078406
      // 9c: lload 2
      // 9d: invokedynamic J (JJ)La/fS; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: if_acmpne f3
      // a5: aload 0
      // a6: aload 4
      // a8: ifnonnull e3
      // ab: goto b8
      // ae: ldc2_w 5796204501222594530
      // b1: lload 2
      // b2: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: athrow
      // b8: getfield a/q2.el I
      // bb: iflt f3
      // be: goto cb
      // c1: ldc2_w 5796204501222594530
      // c4: lload 2
      // c5: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: athrow
      // cb: aload 1
      // cc: ldc2_w 5800079154704827647
      // cf: lload 2
      // d0: invokedynamic ç (Ljava/lang/Object;JJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: aload 0
      // d6: goto e3
      // d9: ldc2_w 5796204501222594530
      // dc: lload 2
      // dd: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: athrow
      // e3: getfield a/q2.eb La/fh;
      // e6: aload 0
      // e7: getfield a/q2.el I
      // ea: ldc2_w 5800369569928849785
      // ed: lload 2
      // ee: invokedynamic ç (Ljava/lang/Object;IJJ)V bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f3: return
      // try (8 -> 16): 17 a/Pl
      // try (11 -> 22): 22 a/Pl
      // try (39 -> 48): 49 a/Pl
      // try (41 -> 54): 55 a/Pl
      // try (59 -> 69): 70 a/Pl
      // try (66 -> 76): 77 a/Pl
      // try (74 -> 86): 87 a/Pl
   }

   private boolean s(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/q2.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 8525895241183185383
      // 15: lload 2
      // 16: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: ldc2_w 8529262714260448449
      // 1f: lload 2
      // 20: invokedynamic ç (Ljava/lang/Object;JJ)La/f; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 5
      // 27: astore 4
      // 29: aload 5
      // 2b: aload 4
      // 2d: ifnonnull 42
      // 30: ifnull 60
      // 33: goto 40
      // 36: ldc2_w 8529674117705281997
      // 39: lload 2
      // 3a: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 5
      // 42: ldc2_w 8529466607447328853
      // 45: lload 2
      // 46: invokedynamic ç (Ljava/lang/Object;JJ)Z bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 4
      // 4d: ifnonnull 61
      // 50: ifeq 62
      // 53: goto 60
      // 56: ldc2_w 8529674117705281997
      // 59: lload 2
      // 5a: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: bipush 0
      // 61: ireturn
      // 62: aload 0
      // 63: aload 4
      // 65: ifnonnull f1
      // 68: getfield a/q2.ea La/ZE;
      // 6b: ifnull a3
      // 6e: goto 7b
      // 71: ldc2_w 8529674117705281997
      // 74: lload 2
      // 75: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 0
      // 7c: aload 4
      // 7e: ifnonnull f1
      // 81: goto 8e
      // 84: ldc2_w 8529674117705281997
      // 87: lload 2
      // 88: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: getfield a/q2.e9 La/f;
      // 91: aload 5
      // 93: if_acmpeq f5
      // 96: goto a3
      // 99: ldc2_w 8529674117705281997
      // 9c: lload 2
      // 9d: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: aload 0
      // a4: new a/ZE
      // a7: dup
      // a8: aload 5
      // aa: ldc2_w 8523402262187109758
      // ad: lload 2
      // ae: invokedynamic ç (Ljava/lang/Object;JJ)La/A1; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: invokespecial a/ZE.<init> (La/A1;)V
      // b6: putfield a/q2.ea La/ZE;
      // b9: aload 0
      // ba: aload 5
      // bc: putfield a/q2.e9 La/f;
      // bf: aload 0
      // c0: aload 0
      // c1: getfield a/q2.ea La/ZE;
      // c4: fconst_0
      // c5: ldc2_w 8526221432090201729
      // c8: lload 2
      // c9: invokedynamic ç (Ljava/lang/Object;FJJ)La/Le; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: putfield a/q2.eo La/Le;
      // d1: aload 0
      // d2: aload 0
      // d3: getfield a/q2.ea La/ZE;
      // d6: fconst_0
      // d7: ldc2_w 8526221432090201729
      // da: lload 2
      // db: invokedynamic ç (Ljava/lang/Object;FJJ)La/Le; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: putfield a/q2.eL La/Le;
      // e3: aload 0
      // e4: goto f1
      // e7: ldc2_w 8529674117705281997
      // ea: lload 2
      // eb: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0: athrow
      // f1: aconst_null
      // f2: putfield a/q2.ed La/CFf;
      // f5: bipush 1
      // f6: ireturn
      // try (21 -> 25): 26 a/Pl
      // try (31 -> 37): 38 a/Pl
      // try (44 -> 49): 50 a/Pl
      // try (47 -> 57): 58 a/Pl
      // try (54 -> 65): 66 a/Pl
      // try (62 -> 99): 100 a/Pl
   }

   private void I(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/CFf
      // 011: astore 4
      // 013: pop
      // 014: getstatic a/q2.ab J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 69689008906402
      // 01f: lxor
      // 020: lstore 5
      // 022: pop2
      // 023: aload 0
      // 024: aload 4
      // 026: putfield a/q2.ed La/CFf;
      // 029: aload 0
      // 02a: getfield a/q2.e6 Ljava/util/List;
      // 02d: invokeinterface java/util/List.clear ()V 1
      // 032: aload 4
      // 034: invokevirtual a/CFf.aS ()Ljava/util/List;
      // 037: astore 8
      // 039: ldc2_w 5077271752964307395
      // 03c: lload 2
      // 03d: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: bipush 0
      // 043: istore 9
      // 045: astore 7
      // 047: iload 9
      // 049: aload 8
      // 04b: invokeinterface java/util/List.size ()I 1
      // 050: if_icmpge 0e7
      // 053: aload 0
      // 054: getfield a/q2.e6 Ljava/util/List;
      // 057: new a/fu
      // 05a: dup
      // 05b: aload 8
      // 05d: iload 9
      // 05f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 064: lload 5
      // 066: dup2_x1
      // 067: pop2
      // 068: checkcast a/WN
      // 06b: aload 0
      // 06c: getfield a/q2.ea La/ZE;
      // 06f: invokespecial a/fu.<init> (JLa/WN;La/ZE;)V
      // 072: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 077: pop
      // 078: aload 7
      // 07a: lload 2
      // 07b: lconst_1
      // 07c: lcmp
      // 07d: ifle 0e4
      // 080: ifnonnull 0e2
      // 083: aload 7
      // 085: ifnonnull 100
      // 088: goto 095
      // 08b: ldc2_w 5078787301955305961
      // 08e: lload 2
      // 08f: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 0
      // 096: getfield a/q2.e2 Ljava/util/List;
      // 099: invokeinterface java/util/List.size ()I 1
      // 09e: iload 9
      // 0a0: if_icmpgt 0df
      // 0a3: goto 0b0
      // 0a6: ldc2_w 5078787301955305961
      // 0a9: lload 2
      // 0aa: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 0
      // 0b1: getfield a/q2.e2 Ljava/util/List;
      // 0b4: new a/Tp
      // 0b7: dup
      // 0b8: invokespecial a/Tp.<init> ()V
      // 0bb: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0c0: pop
      // 0c1: aload 0
      // 0c2: getfield a/q2.ee Ljava/util/List;
      // 0c5: new a/sQ
      // 0c8: dup
      // 0c9: invokespecial a/sQ.<init> ()V
      // 0cc: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0d1: pop
      // 0d2: goto 0df
      // 0d5: ldc2_w 5078787301955305961
      // 0d8: lload 2
      // 0d9: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: iinc 9 1
      // 0e2: aload 7
      // 0e4: ifnull 047
      // 0e7: aload 0
      // 0e8: ldc2_w -7806464942166327166
      // 0eb: lload 2
      // 0ec: lcmp
      // 0ed: ifgt 054
      // 0f0: sipush 17739
      // 0f3: ldc2_w 3203263929055000348
      // 0f6: lload 2
      // 0f7: lxor
      // 0f8: invokedynamic n (IJ)I bsm=a/q2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: putfield a/q2.el I
      // 100: return
      // try (42 -> 66): 67 a/Pl
      // try (64 -> 76): 77 a/Pl
      // try (71 -> 95): 96 a/Pl
   }

   private int K(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 6
      // 00c: dup
      // 00d: bipush 5
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 3
      // 016: dup
      // 017: bipush 6
      // 019: aaload
      // 01a: checkcast java/lang/Float
      // 01d: invokevirtual java/lang/Float.floatValue ()F
      // 020: fstore 9
      // 022: dup
      // 023: bipush 1
      // 024: aaload
      // 025: checkcast java/lang/Float
      // 028: invokevirtual java/lang/Float.floatValue ()F
      // 02b: fstore 7
      // 02d: dup
      // 02e: bipush 0
      // 02f: aaload
      // 030: checkcast java/lang/Float
      // 033: invokevirtual java/lang/Float.floatValue ()F
      // 036: fstore 2
      // 037: dup
      // 038: bipush 4
      // 039: aaload
      // 03a: checkcast java/lang/Float
      // 03d: invokevirtual java/lang/Float.floatValue ()F
      // 040: fstore 5
      // 042: dup
      // 043: bipush 3
      // 044: aaload
      // 045: checkcast java/lang/Float
      // 048: invokevirtual java/lang/Float.floatValue ()F
      // 04b: fstore 8
      // 04d: pop
      // 04e: getstatic a/q2.ab J
      // 051: lload 3
      // 052: lxor
      // 053: lstore 3
      // 054: ldc2_w -3675418765525421237
      // 057: lload 3
      // 058: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: astore 10
      // 05f: fload 2
      // 060: aload 10
      // 062: ifnonnull 088
      // 065: invokestatic java/lang/Float.isNaN (F)Z
      // 068: ifeq 084
      // 06b: goto 078
      // 06e: ldc2_w -3678552501418914975
      // 071: lload 3
      // 072: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: bipush -1
      // 079: ireturn
      // 07a: ldc2_w -3678552501418914975
      // 07d: lload 3
      // 07e: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: fload 2
      // 085: fload 6
      // 087: fsub
      // 088: f2d
      // 089: dstore 11
      // 08b: fload 7
      // 08d: fload 8
      // 08f: fsub
      // 090: f2d
      // 091: dstore 13
      // 093: dload 11
      // 095: dload 11
      // 097: dmul
      // 098: dload 13
      // 09a: dload 13
      // 09c: dmul
      // 09d: dadd
      // 09e: invokestatic java/lang/Math.sqrt (D)D
      // 0a1: dstore 15
      // 0a3: dload 15
      // 0a5: fload 5
      // 0a7: f2d
      // 0a8: dcmpg
      // 0a9: aload 10
      // 0ab: ifnonnull 0e7
      // 0ae: iflt 0e6
      // 0b1: goto 0be
      // 0b4: ldc2_w -3678552501418914975
      // 0b7: lload 3
      // 0b8: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: dload 15
      // 0c0: fload 9
      // 0c2: f2d
      // 0c3: dcmpl
      // 0c4: aload 10
      // 0c6: ifnonnull 0e7
      // 0c9: goto 0d6
      // 0cc: ldc2_w -3678552501418914975
      // 0cf: lload 3
      // 0d0: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: ifle 0e8
      // 0d9: goto 0e6
      // 0dc: ldc2_w -3678552501418914975
      // 0df: lload 3
      // 0e0: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: bipush -1
      // 0e7: ireturn
      // 0e8: ldc_w 360.0
      // 0eb: aload 0
      // 0ec: getfield a/q2.e6 Ljava/util/List;
      // 0ef: invokeinterface java/util/List.size ()I 1
      // 0f4: i2f
      // 0f5: fdiv
      // 0f6: fstore 17
      // 0f8: dload 13
      // 0fa: dload 11
      // 0fc: invokestatic java/lang/Math.atan2 (DD)D
      // 0ff: invokestatic java/lang/Math.toDegrees (D)D
      // 102: ldc2_w -3674972855085869459
      // 105: lload 3
      // 106: invokedynamic l (DJJ)D bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: dstore 18
      // 10d: dload 18
      // 10f: ldc -90.0
      // 111: fload 17
      // 113: ldc_w 0.5
      // 116: fmul
      // 117: fsub
      // 118: f2d
      // 119: dsub
      // 11a: ldc2_w -3674972855085869459
      // 11d: lload 3
      // 11e: invokedynamic l (DJJ)D bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: dstore 20
      // 125: dload 20
      // 127: fload 17
      // 129: f2d
      // 12a: ddiv
      // 12b: d2i
      // 12c: i2l
      // 12d: bipush 0
      // 12e: aload 0
      // 12f: getfield a/q2.e6 Ljava/util/List;
      // 132: invokeinterface java/util/List.size ()I 1
      // 137: bipush 1
      // 138: isub
      // 139: invokestatic java/lang/Math.clamp (JII)I
      // 13c: ireturn
      // try (52 -> 57): 58 a/Pl
      // try (55 -> 64): 64 a/Pl
      // try (87 -> 94): 95 a/Pl
      // try (93 -> 105): 106 a/Pl
      // try (99 -> 111): 112 a/Pl
   }

   private static float p(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 3
      // 15: dup
      // 16: bipush 1
      // 17: aaload
      // 18: checkcast java/lang/Long
      // 1b: invokevirtual java/lang/Long.longValue ()J
      // 1e: lstore 4
      // 20: dup
      // 21: bipush 3
      // 22: aaload
      // 23: checkcast java/lang/Float
      // 26: invokevirtual java/lang/Float.floatValue ()F
      // 29: fstore 1
      // 2a: pop
      // 2b: getstatic a/q2.ab J
      // 2e: lload 4
      // 30: lxor
      // 31: lstore 4
      // 33: ldc2_w -574360938100799566
      // 36: lload 4
      // 38: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: fload 1
      // 3e: f2d
      // 3f: invokestatic java/lang/Math.toRadians (D)D
      // 42: d2f
      // 43: invokestatic java/lang/Math.abs (F)F
      // 46: fstore 7
      // 48: astore 6
      // 4a: fload 7
      // 4c: aload 6
      // 4e: ifnonnull 88
      // 51: ldc_w 6.282185
      // 54: ldc2_w 3042937996359300317
      // 57: lload 4
      // 59: lcmp
      // 5a: iflt 87
      // 5d: fcmpl
      // 5e: iflt 82
      // 61: goto 6f
      // 64: ldc2_w -573619462475595880
      // 67: lload 4
      // 69: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: fload 3
      // 70: fload 2
      // 71: fadd
      // 72: ldc_w 0.5
      // 75: fmul
      // 76: freturn
      // 77: ldc2_w -573619462475595880
      // 7a: lload 4
      // 7c: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: fload 7
      // 84: ldc_w 0.5
      // 87: fmul
      // 88: fstore 8
      // 8a: ldc_w 0.6666667
      // 8d: fload 2
      // 8e: fload 2
      // 8f: fmul
      // 90: fload 2
      // 91: fmul
      // 92: fload 3
      // 93: fload 3
      // 94: fmul
      // 95: fload 3
      // 96: fmul
      // 97: fsub
      // 98: fmul
      // 99: fload 2
      // 9a: fload 2
      // 9b: fmul
      // 9c: fload 3
      // 9d: fload 3
      // 9e: fmul
      // 9f: fsub
      // a0: fdiv
      // a1: fstore 9
      // a3: fload 8
      // a5: aload 6
      // a7: ifnonnull d3
      // aa: fconst_0
      // ab: fcmpl
      // ac: ifne cc
      // af: goto bd
      // b2: ldc2_w -573619462475595880
      // b5: lload 4
      // b7: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: fconst_1
      // be: goto d6
      // c1: ldc2_w -573619462475595880
      // c4: lload 4
      // c6: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/q2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: fload 8
      // ce: f2d
      // cf: invokestatic java/lang/Math.sin (D)D
      // d2: d2f
      // d3: fload 8
      // d5: fdiv
      // d6: fstore 10
      // d8: fload 9
      // da: fload 10
      // dc: fmul
      // dd: freturn
      // try (40 -> 50): 51 a/Pl
      // try (43 -> 61): 61 a/Pl
      // try (91 -> 97): 98 a/Pl
      // try (94 -> 104): 104 a/Pl
   }

   static {
      long var25 = ab ^ 97082209171395L;
      c();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var25 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var24 = var22.doFinal("ãáUÞ\u0081\u0017{\u0086".getBytes("ISO-8859-1"));
      String var36 = b(var24).intern();
      int var10001 = -1;
      bb = var36;
      ib = new HashMap(13);
      Cipher var11;
      var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var25 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[9];
      int var14 = 0;
      String var15 = "\b\u001d^¥¤\u000fyPà\u0093Ó\u00914|^¯\u009a½À×\u0018Q=\u00985\u0094M\u0093ÕQð\"\u0011¶ÇÚ\fÔâ\u0080ß¦O:aß¼M$Ì¸=@òÊä";
      int var16 = "\b\u001d^¥¤\u000fyPà\u0093Ó\u00914|^¯\u009a½À×\u0018Q=\u00985\u0094M\u0093ÕQð\"\u0011¶ÇÚ\fÔâ\u0080ß¦O:aß¼M$Ì¸=@òÊä".length();
      byte var13 = 0;

      label49:
      while (true) {
         var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var29 = var17;
         var10001 = var14++;
         long var38 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var42 = -1;

         while (true) {
            long var19 = var38;
            byte[] var21 = var11.doFinal(
               new byte[]{
                  (byte)(var19 >>> 56),
                  (byte)(var19 >>> 48),
                  (byte)(var19 >>> 40),
                  (byte)(var19 >>> 32),
                  (byte)(var19 >>> 24),
                  (byte)(var19 >>> 16),
                  (byte)(var19 >>> 8),
                  (byte)var19
               }
            );
            long var46 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var42) {
               case 0:
                  var29[var10001] = var46;
                  if (var13 >= var16) {
                     db = var17;
                     gb = new ConcurrentHashMap();
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var25 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = " ºu\u000fS\u0092\u0086I\u0019ä:BÃõl;";
                     int var6 = " ºu\u000fS\u0092\u0086I\u0019ä:BÃõl;".length();
                     byte var3 = 0;

                     do {
                        int var34 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var34, var3).getBytes("ISO-8859-1");
                        var34 = var4++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var1.doFinal(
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
                        var46 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var45 = -1;
                        var0[var34] = var46;
                     } while (var3 < var6);

                     ek = d<"l">(var0[0], d<"J">(-5840432622034966756L, var25), -5842944205728781498L, var25);
                     ez = d<"l">(var0[1], d<"J">(-5840493300889163363L, var25), -5842944205728781498L, var25);
                     eW = new IO(d<"J">(-5841681312010078554L, var25), 1.0F);
                     eD = new IO(d<"J">(-5841681312010078554L, var25), 0.5F);
                     e0 = new IO(d<"J">(-5840813457022548046L, var25), 0.9F);
                     return;
                  }
                  break;
               default:
                  var29[var10001] = var46;
                  if (var13 < var16) {
                     continue label49;
                  }

                  var15 = "ìç½À\u0007õ\u0002ÿi\u009cÔ\u0085¶\u0018Ä\u000e";
                  var16 = "ìç½À\u0007õ\u0002ÿi\u009cÔ\u0085¶\u0018Ä\u000e".length();
                  var13 = 0;
            }

            byte var33 = var13;
            var13 += 8;
            var18 = var15.substring(var33, var13).getBytes("ISO-8859-1");
            var29 = var17;
            var10001 = var14++;
            var38 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var42 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13360;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = gb.get(var14);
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
      Object[] var9 = (Object[])ib.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            ib.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/q2", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = gb.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/q2" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 14;
         case 1 -> 29;
         case 2 -> 20;
         case 3 -> 31;
         case 4 -> 41;
         case 5 -> 35;
         case 6 -> 50;
         case 7 -> 51;
         case 8 -> 4;
         case 9 -> 13;
         case 10 -> 21;
         case 11 -> 18;
         case 12 -> 11;
         case 13 -> 30;
         case 14 -> 36;
         case 15 -> 48;
         case 16 -> 26;
         case 17 -> 27;
         case 18 -> 45;
         case 19 -> 28;
         case 20 -> 44;
         case 21 -> 37;
         case 22 -> 1;
         case 23 -> 52;
         case 24 -> 2;
         case 25 -> 58;
         case 26 -> 33;
         case 27 -> 59;
         case 28 -> 5;
         case 29 -> 43;
         case 30 -> 23;
         case 31 -> 9;
         case 32 -> 16;
         case 33 -> 56;
         case 34 -> 49;
         case 35 -> 24;
         case 36 -> 19;
         case 37 -> 12;
         case 38 -> 62;
         case 39 -> 54;
         case 40 -> 0;
         case 41 -> 55;
         case 42 -> 7;
         case 43 -> 57;
         case 44 -> 15;
         case 45 -> 10;
         case 46 -> 25;
         case 47 -> 34;
         case 48 -> 46;
         case 49 -> 22;
         case 50 -> 53;
         case 51 -> 47;
         case 52 -> 6;
         case 53 -> 42;
         case 54 -> 60;
         case 55 -> 39;
         case 56 -> 3;
         case 57 -> 17;
         case 58 -> 63;
         case 59 -> 8;
         case 60 -> 40;
         case 61 -> 32;
         case 62 -> 38;
         default -> 61;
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
      kb[0] = "cGI=5";
      kb[1] = "\u001d}3\u0012";
      kb[2] = "lu\u0019\u0017";
      kb[3] = "-y\r~";
      kb[4] = "Am\u000e\u001a";
      kb[5] = int.class;
      lb[5] = "java/lang/Integer";
      kb[6] = void.class;
      lb[6] = "java/lang/Void";
      kb[7] = "!\u0006\u000f|";
      kb[8] = "DlG\u0018\u000571LL\u0017\u0014xLT_\u0010\u001d1$";
      kb[9] = float.class;
      lb[9] = "java/lang/Float";
      kb[10] = "E=h-";
      kb[11] = "&YqW";
      kb[12] = "2g\u0005\u0017";
      kb[13] = "\u0013\u001d\u0000K";
      kb[14] = "o?\\9";
      kb[15] = "$GRp";
      kb[16] = "3\u001e\u0012\u0014";
      kb[17] = double.class;
      lb[17] = "java/lang/Double";
      kb[18] = "di\u001a\u0014\u001bcof\u000b[f{|a\u0002\u0012";
      kb[19] = "\u001fP<&";
      kb[20] = "%\u000760";
      kb[21] = "2j+\u0011";
      kb[22] = "G\n~m";
      kb[23] = "n=@U";
      kb[24] = ".2\u0018^";
      kb[25] = "_\tU7MR*)^8\\\u001dK'U3XG?";
      kb[26] = "5pJOM\u0015@PA@\\Z!^JKX\u0000U";
      kb[27] = boolean.class;
      lb[27] = "java/lang/Boolean";
      kb[28] = "\u000eYu\u007f{_{y~pj\u0010\u001awu{nJn";
      kb[29] = "\u001f<q$<.j\u001cz+-a\u000b\u0012q );\u007f";
      kb[30] = "c\u0002XJ";
      kb[31] = "\u001e%jQ";
      kb[32] = "V\u0000de?\u0014]\u000fu*^\u001aV\u0004qp";
      kb[33] = "\u0003Xf";
      kb[34] = "Beyu\u001a#7Erz\u000blVKyq\u000f6\"";
      kb[35] = "Gb=-\u001f@2B6\"\u000e\u000fSL=)\nU'";
      kb[36] = ";\u0000\u0005\r";
      kb[37] = "]S%;";
      kb[38] = "HGC\u001b";
      kb[39] = "Dy\u000e\u000e";
      kb[40] = "\bVvG<";
      kb[41] = "4\u0018\u0012\u0004";
      kb[42] = "U\u0005h";
      kb[43] = ")<1C";
      kb[44] = "\u001fy_2";
      kb[45] = "\u0005\t..";
      kb[46] = "\u001d7k\u0003";
      kb[47] = "|ZC|";
      kb[48] = long.class;
      lb[48] = "java/lang/Long";
      kb[49] = "E\naY\u0018BTY6\rig;Eg\u0014\u0010\u0006G\n'[\u0004";
      kb[50] = "\u0001w.p}'\u0010$y$\f\u0000\u007f8(=uc\u0003whra";
      kb[51] = "\u007f/xtVz-%h,08@!n/\r=9\"~i@C!?n|\u000b(8\u007f\u007fg0";
      kb[52] = "\u001eUP\u0000V#\u001d\u0019J\u007f0LAJ\u001cG\u0013s@ED\u0011m";
      kb[53] = "\u0012>CYle\u0006mT\u0016\fsk<P\u0019f0\u0000%\u0010\b}\u000bW7\u0015]34\u0015lT\u0002\f";
      kb[54] = "(u')a\u0007}+->\u0013\t\u0019(2/qPej#$,i%|u\u007f,Vg'4 \u0013";
      kb[55] = "/>ER_7;j\u001a\rc\u0000T,\u0017\r\u0007n18CRX";
      kb[56] = "1\u001b6P?0c\u0011&\bYJ\u000e\u0015 \u000bdww\u00160M)\t5\u00032\t?d|N2\nY";
      kb[57] = "\b[f\u0000i\bZQvX\u000fJ7\fv\u000bm\bKNg\u000001";
      kb[58] = "{K\"G|Bx\u000788<-$\u00068\u0006;\u0011~D\"^G";
      kb[59] = "ZyOY|M\u000f'EN\u000e[k&K\n7\u001cTd\u0010Kh#";
      kb[60] = "KC\u001d\u0017w.TE_\u001a\u0011k7E\u0018\u000b)/^\u0003X\rs\u0013";
      kb[61] = "j&J\u001afr`;\u0016M\u001f|\u0007'\u001cGx`l-\u0001\u001b/";
      kb[62] = "z@\u0017@T}y\f\r?4\u0012&\u000f\u001bYV(\u007fT\u001a^o";
      kb[63] = "O\n%C4\\\u001aT/TFh~W0E$\u000b\u0002\u0015!Ny2@\u0012\"N\u007fN\u0002\u0003)\u0013F\f\u0005\u0000)\u0015:N\u0014\u000bt,xI\u0017\u000brP:X\u001cVKB%I\u0000\u00075\\/OFi\"U*OCT5\u0010|U~U!\u0010\u007f\rA\u0017zQ 2";
      kb[64] = "g\u001fqLS)m\u0002-\u001b*$\n\u001e'\u0011M;a\u0014:M\u001a";
      kb[65] = "$n+M7'}5*J\u000eXY\u000e\u0001fYYS\u001d\u0006+4 o5c\u0011m{n2";
      kb[66] = "\u0017z\u0003w\u001bJ\u000b{\u0003gvjorK2\u000bF\u000enJ2\u001b";
      kb[67] = "\u001a/\u001ci\u001e\u0002\u001e.XxoS\u007fs\u0002h\b\nDm\u0006:\t:";
      kb[68] = "\u000eT\u0012\u000f1o\u0010^\u0014I_Q`Y\n\n!\u007f\u001eG\u0000\fg";
      kb[69] = "i\u00075\u000en;jK/q?T1\u000e!\u0013l(s\u001f*NU";
      kb[70] = "$1VQF!1o]A-:M?\u001cGOd1}\rL\u0012]";
      kb[71] = "\rju\u00069s\u0003f)W\u0003&=;{\u0004l;Sn%\u000e{IT:)\u0015h5Ad\"\u0005\u0003wFczS\u007f5Wh'j=2Th!\u0016\u007f#_5\u0018\u0003z%@7%\u0014?sZ\n$\u0000?p\u00025f[~/=";
      kb[72] = "\u0014(.C_k\u0015}\"Dd\u0001l=3\b_hT<f\u0004X";
      kb[73] = "Ju\u0018\u001ePMJ$\u000b\u00153N  \f\u0015O\u001e\u0018&\u0019\u000bQ/J1\u0005\u001b\u0002\u0017L$\u001b\u00053E[8\u000bV\u000bCN&\u0015g\rTI(N\u001bOEBuw";
      kb[74] = "k]s\u001d^]~V6\u0019c7\u0004K\"\u0013X]<Jw\u001f_f:H&\u0001Z\u001axY-\\c\u001et\u000b2\u000e\u0002\u0002u\u000b\"c\u0002\u001fyYt\b\u001b_hBOX\u0012\t?U\"\u0011_\t<3#\u001a\u0000\f9\\-\u0001\u000e\n\u0004";
      kb[75] = "/Gc\u0001l!z\u0019i\u0016\u001e-\u001e\u001av\u0007|vbXg\f!O _d\f'3bNoQ\u001est\u00184Q!1/Ykn";
      kb[76] = "\u000e\u007f3f\\c\u0000so7f\u0014>t%s\nh^c$i[YRf=`[6\\}3ff0\u000e.!a\u001a%P%1\n";
      kb[77] = "wE?7vuc\u0016(x\u0016{\u000eG,w| e^lfg\u001b";
      kb[78] = "7\u0005|vJ\u0016b[va8&\u0006XipZAz\u001ax{\u0007x8\u001d{{\u0001\u0004z\fp&8DlZ+&\u0007\u00067\u001bt\u0019";
      kb[79] = "`\b_\u0019v^5VU\u000e\u0004BQ\u0006MLv[=U\u000b\u0019~0o\u0010X\u0014=L-\u0001SI\u0004\u000e*\u0002SOxL;\t\u000ev:K8\t\b\nxZ3T1H\u007fY3RM\nnRnk_\u0015\u007fN?\u0015A\u001fy\bQW[J=\u000fn\u0015\u0000\u000bb0";
      kb[80] = "RB\u0010K\u001fl\u0006_\n\u0012sho\u0011N\f\u000f(\u001d@HN\u0003\u0015";
      kb[81] = "Ao<{8Y\u0018?j%\u0002P%>z+`\u0012Y|k =+C1`&nPC=x}\u0002\u0017O<8}=U\u0014}gB";
      kb[82] = "PgW\u007f#w\u0002mG'E6oiA$x0\u0016jQb5NQuU\u007f|2\u0013d^\"E";
      kb[83] = "]g%i\be\b9/~zOl:0o\u00182\u0010x!dE\u000bR\u007f\"dCw\u0010n)9z5\u0017m)?\u0006w\u0006ft\u0006Dp\u0005frz\u0006a\u000e;K8\u0001b\u000e=7z\u0010iS\u0004u}\u0013iUx7l\u00184lm2j\u00076Qzw<\u001d\u000bPnw?E4\u001256`z";
      kb[84] = ">;`i8\u0003;y1rU@@=p`7\u0002<\u007fakj;$l60oI}<`nU";
      kb[85] = ":r=Q8\u007f;}e\u0007F+\u0003&aX~><'n\u0000(";
      kb[86] = "1?\u0006Q@\u00171n\u0015Z#\u0011[j\u0012Z_Dcl\u0007DAu1{\u001bT\u0012M7n\u0005J#";
      kb[87] = "O4]\u0019HK\u001d>MA.3pcM\u0012LK\f!\\\u0019\u0011rN&_\u0019\u0017\u000e\f7TD.N\u001aa\u000fD\u0011\fA P{";
      kb[88] = "wA\u0017STrq\u001aD\u0013lDLD\n\u0004Wl!\rG\u0004T\np\u0015GRS52N\u0006\rl";
      kb[89] = "mZ+zC#?P;\"%\u007fRT=!\u0018d+W-gU\u001anY|!\u001a%,\u0002=~%";
      kb[90] = "`i9\u00032\u0002573\u0014@6Q6=PySntf\u0011&l";
      kb[91] = "b`xAZH0jh\u0019<)]7hJ^H!uyA\u0003q";
      kb[92] = ", \u0006[&e/l\u001c$v\nv8G\u001d\"54c\u0006B\u001d";
      kb[93] = "c\u0001\u0011\\i\u0013m\rM\rSOS\bL\u0001,B/\u001d\u0012\n<)m\u001a\u0015RjU/\u000b\u001e\u000fS";
      kb[94] = ".M>dm60\u0004+w]SQE5m2thI/6'\n.\u000b?revaKpf]u)D ;ak`Q3\u000b";
      kb[95] = "wO^;=.bD\u001b?\u0000u\u0018AS;g%~L\u0004u|\u0015qX\u000e8=(f\u001dX\"\u0000";
      kb[96] = "H\u001d-HiX\u001a\u0017=\u0010\u000f\u0018w\b=\u0010k\u0007J\u0017;Rfa";
      kb[97] = "}\u0014Q\u000fSn$D\u0007Qi]\u0019E\u0017_\u000b%e\u0007\u0006TV\u001c%\u0011P\u000fV#gJ\u0011Pi";
      kb[98] = "I\u0010LP4US\u000f_RNX2\u000bF[2\u0005\n\rSE,4\\\u0002FW JB\b@\u0011N";
      kb[99] = "0H><:^/N|1\\.LR}%6X'K=4-c";
      kb[100] = "W\u0012^[v\u0017T^D$\u0007x\u000f\u001bJFt\u0004M\nA\u001bM";
      kb[101] = "\fR\r\r\u001d^^X\u001dU{\u000e3\u000b_\u000f\u0016\u0007B]\n\u0005\u0004g\u0003\u0002\u0006\u0002\u001b\u0016UW\f\u0010{";
      kb[102] = "aLY\\9\u00143FI\u0004_}^BO\u0007bS'A_A/-bO\u000e\u0007`\u0012 \u0014OX_";
      kb[103] = "C\u0019\u001f\u0006Z\u001c\u0011\u0013\u000f^<d|\u0017\t]\u0001[\u0005\u0014\u0019\u001bL%@\u001aH]\u0003\u001a\u0002A\t\u0002<";
      kb[104] = "5]\r^Ew1\fR\u0007 SO\u0016_\u0001\u001cv+\u0012\u000e^E";
      kb[105] = "Cp3\u0004%V\u0016.9\u0013W\\rh4P3\u0004\u0017|`\u000fl8Lh4\tnD\u000ey?TW\u0006\tz?R+D\u0018qbkiC\u001bqd\u0017+R\u0010,]U,Q\u0010*!\u0017=ZM\u00133\b,F\u001cm-\u0002*\u0000r/7Wn\u0007Mml\u001618";
      kb[106] = "oR\fb#Y6\u0002Z<\u0019g\u000b\u0003J2{\u0012wA[9&+";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = kb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(lb[var4], false, q2.class.getClassLoader());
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
            var12 = f(2286405584544299L, 0L);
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
            var23 = f(2286405584544299L, 0L);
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
            var23 = f(2286405584544299L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 't' && var8 != 'J' && var8 != 'u') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)kb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)kb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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
         throw new RuntimeException("a/q2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
