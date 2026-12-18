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
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Fg {
   private static final int j;
   private final CFn W;
   private final tO Z;
   private final Supplier<? extends PD> d;
   private final CPg K;
   private final I9 J;
   private CJ2[] A;
   private CJ2[] h;
   private int z;
   private long r;
   private long m;
   private final QW i;
   private @Nullable CJ2 k;
   private boolean g;
   private boolean w;
   private boolean I;
   private @Nullable CJ2 V;
   private boolean G;
   private long D;
   private static final long a = odd.EW(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] l = new Object[99];
   private static final String[] n = new String[99];

   public Fg(tO param1, Supplier<? extends PD> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Fg.a J
      // 03: ldc2_w 70648009296367
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: aload 0
      // 0d: new a/CFn
      // 10: dup
      // 11: invokespecial a/CFn.<init> ()V
      // 14: putfield a/Fg.W La/CFn;
      // 17: aload 0
      // 18: new a/I9
      // 1b: dup
      // 1c: invokespecial a/I9.<init> ()V
      // 1f: putfield a/Fg.J La/I9;
      // 22: aload 0
      // 23: sipush 8033
      // 26: ldc2_w 3782695232201459341
      // 29: lload 3
      // 2a: lxor
      // 2b: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: anewarray 78
      // 33: putfield a/Fg.A [La/CJ2;
      // 36: aload 0
      // 37: sipush 8033
      // 3a: ldc2_w 3782695232201459341
      // 3d: lload 3
      // 3e: lxor
      // 3f: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: anewarray 78
      // 47: putfield a/Fg.h [La/CJ2;
      // 4a: aload 0
      // 4b: getstatic a/Fg.f J
      // 4e: putfield a/Fg.r J
      // 51: aload 0
      // 52: getstatic a/Fg.f J
      // 55: putfield a/Fg.m J
      // 58: aload 0
      // 59: new a/QW
      // 5c: dup
      // 5d: invokespecial a/QW.<init> ()V
      // 60: putfield a/Fg.i La/QW;
      // 63: aload 0
      // 64: aload 1
      // 65: aconst_null
      // 66: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 69: checkcast a/tO
      // 6c: putfield a/Fg.Z La/tO;
      // 6f: ldc2_w 6558859180113582173
      // 72: lload 3
      // 73: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: aload 0
      // 79: aload 2
      // 7a: aconst_null
      // 7b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 7e: checkcast java/util/function/Supplier
      // 81: putfield a/Fg.d Ljava/util/function/Supplier;
      // 84: istore 5
      // 86: aload 0
      // 87: new a/CPg
      // 8a: dup
      // 8b: aload 1
      // 8c: invokespecial a/CPg.<init> (La/tO;)V
      // 8f: putfield a/Fg.K La/CPg;
      // 92: iload 5
      // 94: ifeq c8
      // 97: ldc2_w 6558469010355150542
      // 9a: lload 3
      // 9b: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: ifeq be
      // a3: goto b0
      // a6: ldc2_w 6565011520755103792
      // a9: lload 3
      // aa: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: bipush 0
      // b1: goto bf
      // b4: ldc2_w 6565011520755103792
      // b7: lload 3
      // b8: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: bipush 1
      // bf: ldc2_w 6565166006907207614
      // c2: lload 3
      // c3: invokedynamic F (ZJJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: return
      // try (59 -> 71): 72 a/Pl
      // try (67 -> 78): 78 a/Pl
   }

   public @Nullable CJ2 g() {
      return this.k;
   }

   public boolean D() {
      return this.g;
   }

   public boolean b(CJ2 param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Fg.a J
      // 03: ldc2_w 48280718404740
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 2981058233466
      // 0f: lxor
      // 10: lstore 6
      // 12: dup2
      // 13: ldc2_w 56495615533358
      // 16: lxor
      // 17: lstore 8
      // 19: dup2
      // 1a: ldc2_w 136741240577221
      // 1d: lxor
      // 1e: lstore 10
      // 20: pop2
      // 21: ldc2_w 4498766194455919926
      // 24: lload 4
      // 26: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: aload 0
      // 2c: getfield a/Fg.d Ljava/util/function/Supplier;
      // 2f: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 34: checkcast a/PD
      // 37: astore 13
      // 39: istore 12
      // 3b: aload 0
      // 3c: iload 12
      // 3e: ifne b6
      // 41: aload 1
      // 42: aconst_null
      // 43: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 46: checkcast a/CJ2
      // 49: lload 6
      // 4b: aload 13
      // 4d: aload 0
      // 4e: lload 8
      // 50: aload 13
      // 52: bipush 2
      // 53: anewarray 4
      // 56: dup_x1
      // 57: swap
      // 58: bipush 1
      // 59: swap
      // 5a: aastore
      // 5b: dup_x2
      // 5c: dup_x2
      // 5d: pop
      // 5e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 61: bipush 0
      // 62: swap
      // 63: aastore
      // 64: ldc2_w 4498628220558228394
      // 67: lload 4
      // 69: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: bipush 4
      // 6f: anewarray 4
      // 72: dup_x1
      // 73: swap
      // 74: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 77: bipush 3
      // 78: swap
      // 79: aastore
      // 7a: dup_x1
      // 7b: swap
      // 7c: bipush 2
      // 7d: swap
      // 7e: aastore
      // 7f: dup_x2
      // 80: dup_x2
      // 81: pop
      // 82: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 85: bipush 1
      // 86: swap
      // 87: aastore
      // 88: dup_x1
      // 89: swap
      // 8a: bipush 0
      // 8b: swap
      // 8c: aastore
      // 8d: ldc2_w 4500970348092514705
      // 90: lload 4
      // 92: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: ifne b5
      // 9a: goto a8
      // 9d: ldc2_w 4499360570995776859
      // a0: lload 4
      // a2: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: bipush 0
      // a9: ireturn
      // aa: ldc2_w 4499360570995776859
      // ad: lload 4
      // af: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: aload 0
      // b6: aload 1
      // b7: bipush 0
      // b8: lload 2
      // b9: lload 10
      // bb: bipush 4
      // bc: anewarray 4
      // bf: dup_x2
      // c0: dup_x2
      // c1: pop
      // c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c5: bipush 3
      // c6: swap
      // c7: aastore
      // c8: dup_x2
      // c9: dup_x2
      // ca: pop
      // cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ce: bipush 2
      // cf: swap
      // d0: aastore
      // d1: dup_x1
      // d2: swap
      // d3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // d6: bipush 1
      // d7: swap
      // d8: aastore
      // d9: dup_x1
      // da: swap
      // db: bipush 0
      // dc: swap
      // dd: aastore
      // de: ldc2_w 4500753082965790260
      // e1: lload 4
      // e3: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e8: bipush 1
      // e9: ireturn
      // try (27 -> 85): 86 a/Pl
      // try (30 -> 92): 92 a/Pl
   }

   public void x(long var1) {
      long var3 = a ^ 90501432985072L;
      long var5 = var3 ^ 6576530273713L;
      Object[] var10006 = new Object[]{null, null, null, var5};
      var10006[2] = var1;
      var10006[1] = false;
      var10006[0] = null;
      b<"C">(this, var10006, 1657776233606915904L, var3);
   }

   public boolean I(boolean param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Fg.a J
      // 003: ldc2_w 138443228222788
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 111467310946542
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 49325143149012
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 46580622386437
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w 5165208777883239670
      // 024: lload 4
      // 026: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: getfield a/Fg.d Ljava/util/function/Supplier;
      // 02f: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 034: checkcast a/PD
      // 037: astore 13
      // 039: istore 12
      // 03b: aload 0
      // 03c: aload 13
      // 03e: aload 0
      // 03f: lload 6
      // 041: aload 13
      // 043: bipush 2
      // 044: anewarray 4
      // 047: dup_x1
      // 048: swap
      // 049: bipush 1
      // 04a: swap
      // 04b: aastore
      // 04c: dup_x2
      // 04d: dup_x2
      // 04e: pop
      // 04f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 052: bipush 0
      // 053: swap
      // 054: aastore
      // 055: ldc2_w 5165066410221290090
      // 058: lload 4
      // 05a: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: lload 8
      // 061: dup2_x1
      // 062: pop2
      // 063: bipush 3
      // 064: anewarray 4
      // 067: dup_x1
      // 068: swap
      // 069: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06c: bipush 2
      // 06d: swap
      // 06e: aastore
      // 06f: dup_x2
      // 070: dup_x2
      // 071: pop
      // 072: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 075: bipush 1
      // 076: swap
      // 077: aastore
      // 078: dup_x1
      // 079: swap
      // 07a: bipush 0
      // 07b: swap
      // 07c: aastore
      // 07d: ldc2_w 5165676603333534379
      // 080: lload 4
      // 082: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: istore 14
      // 089: iload 14
      // 08b: iload 12
      // 08d: ifne 0af
      // 090: ifne 0ae
      // 093: goto 0a1
      // 096: ldc2_w 5165811949442393243
      // 099: lload 4
      // 09b: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: bipush 0
      // 0a2: ireturn
      // 0a3: ldc2_w 5165811949442393243
      // 0a6: lload 4
      // 0a8: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: bipush -1
      // 0af: istore 15
      // 0b1: bipush 0
      // 0b2: istore 16
      // 0b4: iload 16
      // 0b6: iload 14
      // 0b8: if_icmpge 10e
      // 0bb: iload 15
      // 0bd: iload 12
      // 0bf: ifne 110
      // 0c2: iload 12
      // 0c4: ifne 110
      // 0c7: goto 0d5
      // 0ca: ldc2_w 5165811949442393243
      // 0cd: lload 4
      // 0cf: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: ifge 10e
      // 0d8: goto 0e6
      // 0db: ldc2_w 5165811949442393243
      // 0de: lload 4
      // 0e0: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aload 0
      // 0e7: getfield a/Fg.A [La/CJ2;
      // 0ea: iload 16
      // 0ec: aaload
      // 0ed: aload 0
      // 0ee: getfield a/Fg.k La/CJ2;
      // 0f1: if_acmpne 106
      // 0f4: goto 102
      // 0f7: ldc2_w 5165811949442393243
      // 0fa: lload 4
      // 0fc: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: iload 16
      // 104: istore 15
      // 106: iinc 16 1
      // 109: iload 12
      // 10b: ifeq 0b4
      // 10e: iload 15
      // 110: ifge 158
      // 113: aload 0
      // 114: getfield a/Fg.A [La/CJ2;
      // 117: iload 1
      // 118: iload 12
      // 11a: ifne 14e
      // 11d: goto 12b
      // 120: ldc2_w 5165811949442393243
      // 123: lload 4
      // 125: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: ifeq 151
      // 12e: goto 13c
      // 131: ldc2_w 5165811949442393243
      // 134: lload 4
      // 136: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: iload 14
      // 13e: bipush 1
      // 13f: isub
      // 140: goto 14e
      // 143: ldc2_w 5165811949442393243
      // 146: lload 4
      // 148: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: goto 152
      // 151: bipush 0
      // 152: aaload
      // 153: astore 16
      // 155: goto 183
      // 158: aload 0
      // 159: getfield a/Fg.A [La/CJ2;
      // 15c: iload 15
      // 15e: iload 1
      // 15f: iload 12
      // 161: ifne 176
      // 164: ifeq 179
      // 167: goto 175
      // 16a: ldc2_w 5165811949442393243
      // 16d: lload 4
      // 16f: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: bipush -1
      // 176: goto 17a
      // 179: bipush 1
      // 17a: iadd
      // 17b: iload 14
      // 17d: invokestatic java/lang/Math.floorMod (II)I
      // 180: aaload
      // 181: astore 16
      // 183: aload 0
      // 184: getfield a/Fg.A [La/CJ2;
      // 187: bipush 0
      // 188: iload 14
      // 18a: aconst_null
      // 18b: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;IILjava/lang/Object;)V
      // 18e: aload 0
      // 18f: aload 16
      // 191: bipush 0
      // 192: lload 2
      // 193: lload 10
      // 195: bipush 4
      // 196: anewarray 4
      // 199: dup_x2
      // 19a: dup_x2
      // 19b: pop
      // 19c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19f: bipush 3
      // 1a0: swap
      // 1a1: aastore
      // 1a2: dup_x2
      // 1a3: dup_x2
      // 1a4: pop
      // 1a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a8: bipush 2
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x1
      // 1ac: swap
      // 1ad: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1b0: bipush 1
      // 1b1: swap
      // 1b2: aastore
      // 1b3: dup_x1
      // 1b4: swap
      // 1b5: bipush 0
      // 1b6: swap
      // 1b7: aastore
      // 1b8: ldc2_w 5167235252825552884
      // 1bb: lload 4
      // 1bd: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: bipush 1
      // 1c3: ireturn
      // try (76 -> 80): 81 a/Pl
      // try (79 -> 87): 87 a/Pl
      // try (98 -> 103): 104 a/Pl
      // try (101 -> 109): 110 a/Pl
      // try (108 -> 121): 122 a/Pl
      // try (132 -> 138): 139 a/Pl
      // try (133 -> 144): 145 a/Pl
      // try (143 -> 152): 153 a/Pl
      // try (162 -> 169): 170 a/Pl
   }

   public void y(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Fg.a J
      // 003: ldc2_w 87374462462019
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 139177709823163
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 64792184752806
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 86616347829386
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 96755442361833
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 46460384350415
      // 029: lxor
      // 02a: lstore 13
      // 02c: dup2
      // 02d: ldc2_w 137675151939207
      // 030: lxor
      // 031: lstore 15
      // 033: dup2
      // 034: ldc2_w 32338930031502
      // 037: lxor
      // 038: lstore 17
      // 03a: dup2
      // 03b: ldc2_w 133845020313037
      // 03e: lxor
      // 03f: lstore 19
      // 041: dup2
      // 042: ldc2_w 112323531833533
      // 045: lxor
      // 046: lstore 21
      // 048: dup2
      // 049: ldc2_w 76724424072878
      // 04c: lxor
      // 04d: dup2
      // 04e: bipush 48
      // 050: lushr
      // 051: l2i
      // 052: istore 23
      // 054: dup2
      // 055: bipush 16
      // 057: lshl
      // 058: bipush 48
      // 05a: lushr
      // 05b: l2i
      // 05c: istore 24
      // 05e: dup2
      // 05f: bipush 32
      // 061: lshl
      // 062: bipush 32
      // 064: lushr
      // 065: l2i
      // 066: istore 25
      // 068: pop2
      // 069: dup2
      // 06a: ldc2_w 33272157336787
      // 06d: lxor
      // 06e: lstore 26
      // 070: dup2
      // 071: ldc2_w 27229116422146
      // 074: lxor
      // 075: lstore 28
      // 077: dup2
      // 078: ldc2_w 41334781671333
      // 07b: lxor
      // 07c: lstore 30
      // 07e: pop2
      // 07f: ldc2_w -384582113450952207
      // 082: lload 3
      // 083: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: istore 37
      // 08a: aload 0
      // 08b: iload 37
      // 08d: ifne 119
      // 090: getfield a/Fg.k La/CJ2;
      // 093: ifnonnull 110
      // 096: goto 0a3
      // 099: ldc2_w -380672883316762212
      // 09c: lload 3
      // 09d: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: iload 37
      // 0a6: ifne 119
      // 0a9: goto 0b6
      // 0ac: ldc2_w -380672883316762212
      // 0af: lload 3
      // 0b0: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: getfield a/Fg.J La/I9;
      // 0b9: bipush 0
      // 0ba: anewarray 4
      // 0bd: ldc2_w -383831468170282119
      // 0c0: lload 3
      // 0c1: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ifne 110
      // 0c9: goto 0d6
      // 0cc: ldc2_w -380672883316762212
      // 0cf: lload 3
      // 0d0: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: aload 0
      // 0d7: iload 37
      // 0d9: ifne 119
      // 0dc: goto 0e9
      // 0df: ldc2_w -380672883316762212
      // 0e2: lload 3
      // 0e3: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: getfield a/Fg.Z La/tO;
      // 0ec: ldc2_w -384701796481249166
      // 0ef: lload 3
      // 0f0: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ifne 110
      // 0f8: goto 105
      // 0fb: ldc2_w -380672883316762212
      // 0fe: lload 3
      // 0ff: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: return
      // 106: ldc2_w -380672883316762212
      // 109: lload 3
      // 10a: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 0
      // 111: getfield a/Fg.d Ljava/util/function/Supplier;
      // 114: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 119: checkcast a/PD
      // 11c: astore 38
      // 11e: aload 38
      // 120: ldc2_w -385040307608169214
      // 123: lload 3
      // 124: invokedynamic C (Ljava/lang/Object;JJ)J bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: aload 0
      // 12a: getfield a/Fg.r J
      // 12d: lcmp
      // 12e: iload 37
      // 130: ifne 1a2
      // 133: ifne 182
      // 136: goto 143
      // 139: ldc2_w -380672883316762212
      // 13c: lload 3
      // 13d: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: aload 0
      // 144: iload 37
      // 146: ifne 183
      // 149: goto 156
      // 14c: ldc2_w -380672883316762212
      // 14f: lload 3
      // 150: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: getfield a/Fg.Z La/tO;
      // 159: ldc2_w -382454328742039923
      // 15c: lload 3
      // 15d: invokedynamic C (Ljava/lang/Object;JJ)J bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: aload 0
      // 163: getfield a/Fg.m J
      // 166: lcmp
      // 167: ifne 182
      // 16a: goto 177
      // 16d: ldc2_w -380672883316762212
      // 170: lload 3
      // 171: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: athrow
      // 177: return
      // 178: ldc2_w -380672883316762212
      // 17b: lload 3
      // 17c: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: aload 0
      // 183: lload 11
      // 185: aload 38
      // 187: bipush 2
      // 188: anewarray 4
      // 18b: dup_x1
      // 18c: swap
      // 18d: bipush 1
      // 18e: swap
      // 18f: aastore
      // 190: dup_x2
      // 191: dup_x2
      // 192: pop
      // 193: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: ldc2_w -384721221243732115
      // 19c: lload 3
      // 19d: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: istore 39
      // 1a4: iload 39
      // 1a6: ifge 1b7
      // 1a9: aconst_null
      // 1aa: goto 1c4
      // 1ad: ldc2_w -380672883316762212
      // 1b0: lload 3
      // 1b1: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: athrow
      // 1b7: aload 38
      // 1b9: iload 39
      // 1bb: ldc2_w -384406986028997965
      // 1be: lload 3
      // 1bf: invokedynamic C (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: astore 40
      // 1c6: aload 0
      // 1c7: getfield a/Fg.k La/CJ2;
      // 1ca: astore 41
      // 1cc: bipush 0
      // 1cd: istore 42
      // 1cf: aconst_null
      // 1d0: astore 43
      // 1d2: aload 0
      // 1d3: getfield a/Fg.J La/I9;
      // 1d6: bipush 0
      // 1d7: anewarray 4
      // 1da: ldc2_w -383831468170282119
      // 1dd: lload 3
      // 1de: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: ifle 3e6
      // 1e6: aload 0
      // 1e7: iload 37
      // 1e9: ifne 3ec
      // 1ec: getfield a/Fg.J La/I9;
      // 1ef: lload 5
      // 1f1: bipush 1
      // 1f2: anewarray 4
      // 1f5: dup_x2
      // 1f6: dup_x2
      // 1f7: pop
      // 1f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fb: bipush 0
      // 1fc: swap
      // 1fd: aastore
      // 1fe: ldc2_w -383642537151493022
      // 201: lload 3
      // 202: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: iload 37
      // 209: ifne 3e8
      // 20c: goto 219
      // 20f: ldc2_w -380672883316762212
      // 212: lload 3
      // 213: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: athrow
      // 219: aload 40
      // 21b: if_acmpeq 3e6
      // 21e: goto 22b
      // 221: ldc2_w -380672883316762212
      // 224: lload 3
      // 225: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: athrow
      // 22b: aload 0
      // 22c: iload 37
      // 22e: ifne 29c
      // 231: goto 23e
      // 234: ldc2_w -380672883316762212
      // 237: lload 3
      // 238: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: athrow
      // 23e: aload 0
      // 23f: getfield a/Fg.J La/I9;
      // 242: lload 5
      // 244: bipush 1
      // 245: anewarray 4
      // 248: dup_x2
      // 249: dup_x2
      // 24a: pop
      // 24b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24e: bipush 0
      // 24f: swap
      // 250: aastore
      // 251: ldc2_w -383642537151493022
      // 254: lload 3
      // 255: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: aload 38
      // 25c: lload 19
      // 25e: bipush 3
      // 25f: anewarray 4
      // 262: dup_x2
      // 263: dup_x2
      // 264: pop
      // 265: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 268: bipush 2
      // 269: swap
      // 26a: aastore
      // 26b: dup_x1
      // 26c: swap
      // 26d: bipush 1
      // 26e: swap
      // 26f: aastore
      // 270: dup_x1
      // 271: swap
      // 272: bipush 0
      // 273: swap
      // 274: aastore
      // 275: ldc2_w -382868474568039799
      // 278: lload 3
      // 279: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: ifne 3e6
      // 281: goto 28e
      // 284: ldc2_w -380672883316762212
      // 287: lload 3
      // 288: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: athrow
      // 28e: aload 0
      // 28f: goto 29c
      // 292: ldc2_w -380672883316762212
      // 295: lload 3
      // 296: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: athrow
      // 29c: getfield a/Fg.J La/I9;
      // 29f: lload 13
      // 2a1: bipush 1
      // 2a2: anewarray 4
      // 2a5: dup_x2
      // 2a6: dup_x2
      // 2a7: pop
      // 2a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ab: bipush 0
      // 2ac: swap
      // 2ad: aastore
      // 2ae: ldc2_w -383327144505210658
      // 2b1: lload 3
      // 2b2: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: astore 44
      // 2b9: aload 44
      // 2bb: iload 37
      // 2bd: ifne 332
      // 2c0: ifnull 323
      // 2c3: goto 2d0
      // 2c6: ldc2_w -380672883316762212
      // 2c9: lload 3
      // 2ca: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: athrow
      // 2d0: aload 0
      // 2d1: aload 44
      // 2d3: iload 37
      // 2d5: ifne 338
      // 2d8: goto 2e5
      // 2db: ldc2_w -380672883316762212
      // 2de: lload 3
      // 2df: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: athrow
      // 2e5: lload 21
      // 2e7: aload 38
      // 2e9: iload 39
      // 2eb: bipush 4
      // 2ec: anewarray 4
      // 2ef: dup_x1
      // 2f0: swap
      // 2f1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2f4: bipush 3
      // 2f5: swap
      // 2f6: aastore
      // 2f7: dup_x1
      // 2f8: swap
      // 2f9: bipush 2
      // 2fa: swap
      // 2fb: aastore
      // 2fc: dup_x2
      // 2fd: dup_x2
      // 2fe: pop
      // 2ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 302: bipush 1
      // 303: swap
      // 304: aastore
      // 305: dup_x1
      // 306: swap
      // 307: bipush 0
      // 308: swap
      // 309: aastore
      // 30a: ldc2_w -382299980405988010
      // 30d: lload 3
      // 30e: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: ifeq 335
      // 316: goto 323
      // 319: ldc2_w -380672883316762212
      // 31c: lload 3
      // 31d: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: athrow
      // 323: aload 44
      // 325: goto 332
      // 328: ldc2_w -380672883316762212
      // 32b: lload 3
      // 32c: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: athrow
      // 332: goto 3c0
      // 335: aload 0
      // 336: aload 44
      // 338: aload 38
      // 33a: iload 39
      // 33c: aload 0
      // 33d: getfield a/Fg.J La/I9;
      // 340: lload 9
      // 342: bipush 1
      // 343: anewarray 4
      // 346: dup_x2
      // 347: dup_x2
      // 348: pop
      // 349: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34c: bipush 0
      // 34d: swap
      // 34e: aastore
      // 34f: ldc2_w -383489725455899450
      // 352: lload 3
      // 353: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)[La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: aload 0
      // 359: getfield a/Fg.J La/I9;
      // 35c: lload 30
      // 35e: bipush 1
      // 35f: anewarray 4
      // 362: dup_x2
      // 363: dup_x2
      // 364: pop
      // 365: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 368: bipush 0
      // 369: swap
      // 36a: aastore
      // 36b: ldc2_w -384190907145012611
      // 36e: lload 3
      // 36f: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: istore 32
      // 376: astore 33
      // 378: istore 34
      // 37a: astore 35
      // 37c: astore 36
      // 37e: lload 17
      // 380: aload 36
      // 382: aload 35
      // 384: iload 34
      // 386: aload 33
      // 388: iload 32
      // 38a: bipush 6
      // 38c: anewarray 4
      // 38f: dup_x1
      // 390: swap
      // 391: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 394: bipush 5
      // 395: swap
      // 396: aastore
      // 397: dup_x1
      // 398: swap
      // 399: bipush 4
      // 39a: swap
      // 39b: aastore
      // 39c: dup_x1
      // 39d: swap
      // 39e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3a1: bipush 3
      // 3a2: swap
      // 3a3: aastore
      // 3a4: dup_x1
      // 3a5: swap
      // 3a6: bipush 2
      // 3a7: swap
      // 3a8: aastore
      // 3a9: dup_x1
      // 3aa: swap
      // 3ab: bipush 1
      // 3ac: swap
      // 3ad: aastore
      // 3ae: dup_x2
      // 3af: dup_x2
      // 3b0: pop
      // 3b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b4: bipush 0
      // 3b5: swap
      // 3b6: aastore
      // 3b7: ldc2_w -382407897548836055
      // 3ba: lload 3
      // 3bb: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: astore 43
      // 3c2: iload 37
      // 3c4: aload 0
      // 3c5: getfield a/Fg.J La/I9;
      // 3c8: lload 7
      // 3ca: bipush 1
      // 3cb: anewarray 4
      // 3ce: dup_x2
      // 3cf: dup_x2
      // 3d0: pop
      // 3d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d4: bipush 0
      // 3d5: swap
      // 3d6: aastore
      // 3d7: ldc2_w -382938619488109228
      // 3da: lload 3
      // 3db: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: bipush 1
      // 3e1: istore 42
      // 3e3: ifeq 1d2
      // 3e6: aload 40
      // 3e8: ifnull 584
      // 3eb: aload 0
      // 3ec: getfield a/Fg.J La/I9;
      // 3ef: bipush 0
      // 3f0: anewarray 4
      // 3f3: ldc2_w -383831468170282119
      // 3f6: lload 3
      // 3f7: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: dup
      // 3fd: istore 45
      // 3ff: iload 37
      // 401: ifne 448
      // 404: ifeq 42b
      // 407: goto 414
      // 40a: ldc2_w -380672883316762212
      // 40d: lload 3
      // 40e: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: athrow
      // 414: iload 45
      // 416: sipush 23731
      // 419: ldc2_w 975372832021669105
      // 41c: lload 3
      // 41d: lxor
      // 41e: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 423: ixor
      // 424: istore 46
      // 426: iload 37
      // 428: ifeq 757
      // 42b: iload 45
      // 42d: sipush 27929
      // 430: ldc2_w 3480171212439967068
      // 433: lload 3
      // 434: lxor
      // 435: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: ixor
      // 43b: goto 448
      // 43e: ldc2_w -380672883316762212
      // 441: lload 3
      // 442: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: athrow
      // 448: istore 46
      // 44a: iload 37
      // 44c: ifeq 757
      // 44f: aload 0
      // 450: iload 37
      // 452: ifne 49d
      // 455: goto 462
      // 458: ldc2_w -380672883316762212
      // 45b: lload 3
      // 45c: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: athrow
      // 462: getfield a/Fg.J La/I9;
      // 465: lload 5
      // 467: bipush 1
      // 468: anewarray 4
      // 46b: dup_x2
      // 46c: dup_x2
      // 46d: pop
      // 46e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 471: bipush 0
      // 472: swap
      // 473: aastore
      // 474: ldc2_w -383642537151493022
      // 477: lload 3
      // 478: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: aload 40
      // 47f: if_acmpeq 584
      // 482: goto 48f
      // 485: ldc2_w -380672883316762212
      // 488: lload 3
      // 489: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48e: athrow
      // 48f: aload 0
      // 490: goto 49d
      // 493: ldc2_w -380672883316762212
      // 496: lload 3
      // 497: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49c: athrow
      // 49d: getfield a/Fg.J La/I9;
      // 4a0: aload 40
      // 4a2: iload 42
      // 4a4: ifeq 4b6
      // 4a7: aload 43
      // 4a9: goto 4ba
      // 4ac: ldc2_w -380672883316762212
      // 4af: lload 3
      // 4b0: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b5: athrow
      // 4b6: aload 0
      // 4b7: getfield a/Fg.k La/CJ2;
      // 4ba: aload 0
      // 4bb: getfield a/Fg.h [La/CJ2;
      // 4be: aload 0
      // 4bf: getfield a/Fg.z I
      // 4c2: istore 32
      // 4c4: astore 33
      // 4c6: astore 34
      // 4c8: iload 23
      // 4ca: i2s
      // 4cb: aload 34
      // 4cd: aload 33
      // 4cf: iload 32
      // 4d1: iload 24
      // 4d3: i2s
      // 4d4: iload 25
      // 4d6: bipush 7
      // 4d8: anewarray 4
      // 4db: dup_x1
      // 4dc: swap
      // 4dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4e0: bipush 6
      // 4e2: swap
      // 4e3: aastore
      // 4e4: dup_x1
      // 4e5: swap
      // 4e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4e9: bipush 5
      // 4ea: swap
      // 4eb: aastore
      // 4ec: dup_x1
      // 4ed: swap
      // 4ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4f1: bipush 4
      // 4f2: swap
      // 4f3: aastore
      // 4f4: dup_x1
      // 4f5: swap
      // 4f6: bipush 3
      // 4f7: swap
      // 4f8: aastore
      // 4f9: dup_x1
      // 4fa: swap
      // 4fb: bipush 2
      // 4fc: swap
      // 4fd: aastore
      // 4fe: dup_x1
      // 4ff: swap
      // 500: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 503: bipush 1
      // 504: swap
      // 505: aastore
      // 506: dup_x1
      // 507: swap
      // 508: bipush 0
      // 509: swap
      // 50a: aastore
      // 50b: ldc2_w -381862071062899887
      // 50e: lload 3
      // 50f: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 514: aload 0
      // 515: iload 37
      // 517: ifne 6dc
      // 51a: getfield a/Fg.k La/CJ2;
      // 51d: ifnull 6db
      // 520: goto 52d
      // 523: ldc2_w -380672883316762212
      // 526: lload 3
      // 527: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52c: athrow
      // 52d: aload 0
      // 52e: aload 38
      // 530: lload 26
      // 532: iload 39
      // 534: bipush 3
      // 535: anewarray 4
      // 538: dup_x1
      // 539: swap
      // 53a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 53d: bipush 2
      // 53e: swap
      // 53f: aastore
      // 540: dup_x2
      // 541: dup_x2
      // 542: pop
      // 543: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 546: bipush 1
      // 547: swap
      // 548: aastore
      // 549: dup_x1
      // 54a: swap
      // 54b: bipush 0
      // 54c: swap
      // 54d: aastore
      // 54e: ldc2_w -380808023251001428
      // 551: lload 3
      // 552: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 557: istore 44
      // 559: iload 44
      // 55b: ifne 56c
      // 55e: aconst_null
      // 55f: goto 572
      // 562: ldc2_w -380672883316762212
      // 565: lload 3
      // 566: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56b: athrow
      // 56c: aload 0
      // 56d: getfield a/Fg.A [La/CJ2;
      // 570: bipush 0
      // 571: aaload
      // 572: astore 41
      // 574: iload 37
      // 576: aload 0
      // 577: getfield a/Fg.A [La/CJ2;
      // 57a: bipush 0
      // 57b: iload 44
      // 57d: aconst_null
      // 57e: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;IILjava/lang/Object;)V
      // 581: ifeq 6db
      // 584: iload 42
      // 586: dup
      // 587: istore 45
      // 589: iload 37
      // 58b: ifne 5d2
      // 58e: ifeq 5b5
      // 591: goto 59e
      // 594: ldc2_w -380672883316762212
      // 597: lload 3
      // 598: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59d: athrow
      // 59e: iload 45
      // 5a0: sipush 4649
      // 5a3: ldc2_w 9046583458127424110
      // 5a6: lload 3
      // 5a7: lxor
      // 5a8: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ad: ixor
      // 5ae: istore 46
      // 5b0: iload 37
      // 5b2: ifeq 757
      // 5b5: iload 45
      // 5b7: sipush 6640
      // 5ba: ldc2_w 2420480023052362173
      // 5bd: lload 3
      // 5be: lxor
      // 5bf: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c4: ixor
      // 5c5: goto 5d2
      // 5c8: ldc2_w -380672883316762212
      // 5cb: lload 3
      // 5cc: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d1: athrow
      // 5d2: istore 46
      // 5d4: iload 37
      // 5d6: ifeq 757
      // 5d9: aload 43
      // 5db: astore 41
      // 5dd: iload 37
      // 5df: ifeq 6db
      // 5e2: aload 0
      // 5e3: iload 37
      // 5e5: ifne 6dc
      // 5e8: goto 5f5
      // 5eb: ldc2_w -380672883316762212
      // 5ee: lload 3
      // 5ef: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f4: athrow
      // 5f5: getfield a/Fg.k La/CJ2;
      // 5f8: ifnull 6db
      // 5fb: goto 608
      // 5fe: ldc2_w -380672883316762212
      // 601: lload 3
      // 602: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 607: athrow
      // 608: aload 0
      // 609: aload 0
      // 60a: getfield a/Fg.k La/CJ2;
      // 60d: lload 21
      // 60f: aload 38
      // 611: iload 39
      // 613: bipush 4
      // 614: anewarray 4
      // 617: dup_x1
      // 618: swap
      // 619: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 61c: bipush 3
      // 61d: swap
      // 61e: aastore
      // 61f: dup_x1
      // 620: swap
      // 621: bipush 2
      // 622: swap
      // 623: aastore
      // 624: dup_x2
      // 625: dup_x2
      // 626: pop
      // 627: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 62a: bipush 1
      // 62b: swap
      // 62c: aastore
      // 62d: dup_x1
      // 62e: swap
      // 62f: bipush 0
      // 630: swap
      // 631: aastore
      // 632: ldc2_w -382299980405988010
      // 635: lload 3
      // 636: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63b: dup
      // 63c: iload 37
      // 63e: ifne 686
      // 641: goto 64e
      // 644: ldc2_w -380672883316762212
      // 647: lload 3
      // 648: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64d: athrow
      // 64e: istore 45
      // 650: ifne 66a
      // 653: iload 45
      // 655: sipush 17555
      // 658: ldc2_w 1509664902270516432
      // 65b: lload 3
      // 65c: lxor
      // 65d: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 662: ixor
      // 663: istore 46
      // 665: iload 37
      // 667: ifeq 757
      // 66a: iload 45
      // 66c: sipush 12046
      // 66f: ldc2_w 1524625102041880399
      // 672: lload 3
      // 673: lxor
      // 674: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 679: goto 686
      // 67c: ldc2_w -380672883316762212
      // 67f: lload 3
      // 680: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 685: athrow
      // 686: ixor
      // 687: istore 46
      // 689: iload 37
      // 68b: ifeq 757
      // 68e: aload 0
      // 68f: aload 0
      // 690: getfield a/Fg.k La/CJ2;
      // 693: lload 17
      // 695: dup2_x1
      // 696: pop2
      // 697: aload 38
      // 699: iload 39
      // 69b: aload 0
      // 69c: getfield a/Fg.h [La/CJ2;
      // 69f: aload 0
      // 6a0: getfield a/Fg.z I
      // 6a3: bipush 6
      // 6a5: anewarray 4
      // 6a8: dup_x1
      // 6a9: swap
      // 6aa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6ad: bipush 5
      // 6ae: swap
      // 6af: aastore
      // 6b0: dup_x1
      // 6b1: swap
      // 6b2: bipush 4
      // 6b3: swap
      // 6b4: aastore
      // 6b5: dup_x1
      // 6b6: swap
      // 6b7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6ba: bipush 3
      // 6bb: swap
      // 6bc: aastore
      // 6bd: dup_x1
      // 6be: swap
      // 6bf: bipush 2
      // 6c0: swap
      // 6c1: aastore
      // 6c2: dup_x1
      // 6c3: swap
      // 6c4: bipush 1
      // 6c5: swap
      // 6c6: aastore
      // 6c7: dup_x2
      // 6c8: dup_x2
      // 6c9: pop
      // 6ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6cd: bipush 0
      // 6ce: swap
      // 6cf: aastore
      // 6d0: ldc2_w -382407897548836055
      // 6d3: lload 3
      // 6d4: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d9: astore 41
      // 6db: aload 0
      // 6dc: iload 37
      // 6de: ifne 724
      // 6e1: lload 15
      // 6e3: aload 38
      // 6e5: bipush 2
      // 6e6: anewarray 4
      // 6e9: dup_x1
      // 6ea: swap
      // 6eb: bipush 1
      // 6ec: swap
      // 6ed: aastore
      // 6ee: dup_x2
      // 6ef: dup_x2
      // 6f0: pop
      // 6f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6f4: bipush 0
      // 6f5: swap
      // 6f6: aastore
      // 6f7: ldc2_w -381791328312066938
      // 6fa: lload 3
      // 6fb: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 700: aload 41
      // 702: aload 0
      // 703: getfield a/Fg.k La/CJ2;
      // 706: if_acmpeq 756
      // 709: goto 716
      // 70c: ldc2_w -380672883316762212
      // 70f: lload 3
      // 710: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 715: athrow
      // 716: aload 0
      // 717: goto 724
      // 71a: ldc2_w -380672883316762212
      // 71d: lload 3
      // 71e: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 723: athrow
      // 724: aload 41
      // 726: bipush 0
      // 727: lload 1
      // 728: lload 28
      // 72a: bipush 4
      // 72b: anewarray 4
      // 72e: dup_x2
      // 72f: dup_x2
      // 730: pop
      // 731: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 734: bipush 3
      // 735: swap
      // 736: aastore
      // 737: dup_x2
      // 738: dup_x2
      // 739: pop
      // 73a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 73d: bipush 2
      // 73e: swap
      // 73f: aastore
      // 740: dup_x1
      // 741: swap
      // 742: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 745: bipush 1
      // 746: swap
      // 747: aastore
      // 748: dup_x1
      // 749: swap
      // 74a: bipush 0
      // 74b: swap
      // 74c: aastore
      // 74d: ldc2_w -382093985369928973
      // 750: lload 3
      // 751: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 756: return
      // 757: iload 46
      // 759: iload 45
      // 75b: ixor
      // 75c: sipush 6640
      // 75f: ldc2_w 2420480023052362173
      // 762: lload 3
      // 763: lxor
      // 764: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 769: ixor
      // 76a: tableswitch 38 0 5 -392 -731 -220 -143 -401 -795
      // 790: aconst_null
      // 791: athrow
      // try (81 -> 86): 87 a/Pl
      // try (84 -> 94): 95 a/Pl
      // try (91 -> 106): 107 a/Pl
      // try (99 -> 114): 115 a/Pl
      // try (111 -> 124): 125 a/Pl
      // try (119 -> 130): 130 a/Pl
      // try (139 -> 149): 150 a/Pl
      // try (148 -> 157): 158 a/Pl
      // try (154 -> 170): 171 a/Pl
      // try (162 -> 176): 176 a/Pl
      // try (201 -> 205): 205 a/Pl
      // try (230 -> 249): 250 a/Pl
      // try (233 -> 256): 257 a/Pl
      // try (254 -> 264): 265 a/Pl
      // try (261 -> 309): 310 a/Pl
      // try (269 -> 315): 316 a/Pl
      // try (335 -> 339): 340 a/Pl
      // try (338 -> 348): 349 a/Pl
      // try (344 -> 385): 386 a/Pl
      // try (353 -> 391): 392 a/Pl
      // try (512 -> 515): 516 a/Pl
      // try (528 -> 537): 538 a/Pl
      // try (543 -> 548): 549 a/Pl
      // try (545 -> 569): 570 a/Pl
      // try (553 -> 575): 576 a/Pl
      // try (580 -> 586): 586 a/Pl
      // try (599 -> 656): 657 a/Pl
      // try (689 -> 693): 693 a/Pl
      // try (713 -> 716): 717 a/Pl
      // try (729 -> 738): 739 a/Pl
      // try (748 -> 753): 754 a/Pl
      // try (750 -> 760): 761 a/Pl
      // try (758 -> 802): 803 a/Pl
      // try (817 -> 825): 826 a/Pl
      // try (887 -> 912): 913 a/Pl
      // try (889 -> 918): 919 a/Pl
   }

   public PD h() {
      return this.d.get();
   }

   public @Nullable CJ2 v() {
      long var1 = a ^ 107648483105931L;
      long var3 = var1 ^ 133517909496097L;
      PD var5 = this.d.get();
      int var6 = b<"C">(this, new Object[]{var3, var5}, 5647826772778208165L, var1);

      try {
         if (var6 < 0) {
            return null;
         }
      } catch (Pl var7) {
         throw b<"F">(var7, 5656444815241604436L, var1);
      }

      return b<"C">(var5, var6, 5648184027795199611L, var1);
   }

   public void x(@Nullable CPg param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Fg.a J
      // 003: ldc2_w 135409202860574
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 90676533705440
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 109606414458804
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 49013620236895
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w 4680511919728804780
      // 024: lload 4
      // 026: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: getfield a/Fg.d Ljava/util/function/Supplier;
      // 02f: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 034: checkcast a/PD
      // 037: astore 13
      // 039: istore 12
      // 03b: aload 0
      // 03c: lload 8
      // 03e: aload 13
      // 040: bipush 2
      // 041: anewarray 4
      // 044: dup_x1
      // 045: swap
      // 046: bipush 1
      // 047: swap
      // 048: aastore
      // 049: dup_x2
      // 04a: dup_x2
      // 04b: pop
      // 04c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04f: bipush 0
      // 050: swap
      // 051: aastore
      // 052: ldc2_w 4680372812418237744
      // 055: lload 4
      // 057: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: istore 14
      // 05e: bipush 0
      // 05f: istore 15
      // 061: aload 1
      // 062: ifnull 144
      // 065: iload 15
      // 067: iload 12
      // 069: ifne 146
      // 06c: iload 12
      // 06e: ifne 146
      // 071: goto 07f
      // 074: ldc2_w 4677727460998276033
      // 077: lload 4
      // 079: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: aload 1
      // 080: ldc2_w 4678574288847204869
      // 083: lload 4
      // 085: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: if_icmpge 144
      // 08d: goto 09b
      // 090: ldc2_w 4677727460998276033
      // 093: lload 4
      // 095: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 1
      // 09c: iload 15
      // 09e: ldc2_w 4679374085085196999
      // 0a1: lload 4
      // 0a3: invokedynamic C (Ljava/lang/Object;IJJ)La/OB; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w 4680226690884022326
      // 0ab: lload 4
      // 0ad: invokedynamic C (Ljava/lang/Object;JJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: astore 16
      // 0b4: iload 12
      // 0b6: ifne 13f
      // 0b9: aload 0
      // 0ba: aload 16
      // 0bc: lload 6
      // 0be: aload 13
      // 0c0: iload 14
      // 0c2: bipush 4
      // 0c3: anewarray 4
      // 0c6: dup_x1
      // 0c7: swap
      // 0c8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cb: bipush 3
      // 0cc: swap
      // 0cd: aastore
      // 0ce: dup_x1
      // 0cf: swap
      // 0d0: bipush 2
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x2
      // 0d4: dup_x2
      // 0d5: pop
      // 0d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d9: bipush 1
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: bipush 0
      // 0df: swap
      // 0e0: aastore
      // 0e1: ldc2_w 4678387210119061259
      // 0e4: lload 4
      // 0e6: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ifeq 13c
      // 0ee: goto 0fc
      // 0f1: ldc2_w 4677727460998276033
      // 0f4: lload 4
      // 0f6: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 0
      // 0fd: aload 16
      // 0ff: bipush 1
      // 100: lload 2
      // 101: lload 10
      // 103: bipush 4
      // 104: anewarray 4
      // 107: dup_x2
      // 108: dup_x2
      // 109: pop
      // 10a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10d: bipush 3
      // 10e: swap
      // 10f: aastore
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 2
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 11e: bipush 1
      // 11f: swap
      // 120: aastore
      // 121: dup_x1
      // 122: swap
      // 123: bipush 0
      // 124: swap
      // 125: aastore
      // 126: ldc2_w 4679156292811878574
      // 129: lload 4
      // 12b: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: return
      // 131: ldc2_w 4677727460998276033
      // 134: lload 4
      // 136: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: iinc 15 1
      // 13f: iload 12
      // 141: ifeq 061
      // 144: iload 14
      // 146: ifge 18a
      // 149: aload 0
      // 14a: aconst_null
      // 14b: bipush 1
      // 14c: lload 2
      // 14d: lload 10
      // 14f: bipush 4
      // 150: anewarray 4
      // 153: dup_x2
      // 154: dup_x2
      // 155: pop
      // 156: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 159: bipush 3
      // 15a: swap
      // 15b: aastore
      // 15c: dup_x2
      // 15d: dup_x2
      // 15e: pop
      // 15f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 162: bipush 2
      // 163: swap
      // 164: aastore
      // 165: dup_x1
      // 166: swap
      // 167: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 16a: bipush 1
      // 16b: swap
      // 16c: aastore
      // 16d: dup_x1
      // 16e: swap
      // 16f: bipush 0
      // 170: swap
      // 171: aastore
      // 172: ldc2_w 4679156292811878574
      // 175: lload 4
      // 177: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: goto 18a
      // 17f: ldc2_w 4677727460998276033
      // 182: lload 4
      // 184: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: return
      // try (52 -> 57): 58 a/Pl
      // try (55 -> 67): 68 a/Pl
      // try (81 -> 117): 118 a/Pl
      // try (83 -> 158): 158 a/Pl
      // try (166 -> 202): 203 a/Pl
   }

   private int J(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/PD
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/Fg.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 46342089745518
      // 1e: lxor
      // 1f: lstore 5
      // 21: pop2
      // 22: ldc2_w -8236495342269163057
      // 25: lload 3
      // 26: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: aload 2
      // 2c: ldc2_w -8233470307949576062
      // 2f: lload 3
      // 30: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: bipush 1
      // 36: isub
      // 37: istore 8
      // 39: istore 7
      // 3b: iload 8
      // 3d: iflt ca
      // 40: aload 2
      // 41: iload 8
      // 43: ldc2_w -8233663973839579739
      // 46: lload 3
      // 47: invokedynamic C (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: astore 9
      // 4e: iload 7
      // 50: lconst_1
      // 51: lload 3
      // 52: lcmp
      // 53: ifge c7
      // 56: ifeq c5
      // 59: aload 9
      // 5b: ldc2_w -8234831096839147506
      // 5e: lload 3
      // 5f: invokedynamic C (Ljava/lang/Object;JJ)La/CG; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ldc2_w -8233153438673185046
      // 67: lload 3
      // 68: invokedynamic ë (JJ)La/CG; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: if_acmpne c2
      // 70: goto 7d
      // 73: ldc2_w -8241026735239614838
      // 76: lload 3
      // 77: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aload 0
      // 7e: lload 5
      // 80: aload 9
      // 82: bipush 2
      // 83: anewarray 4
      // 86: dup_x1
      // 87: swap
      // 88: bipush 1
      // 89: swap
      // 8a: aastore
      // 8b: dup_x2
      // 8c: dup_x2
      // 8d: pop
      // 8e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91: bipush 0
      // 92: swap
      // 93: aastore
      // 94: ldc2_w -8240033371417684097
      // 97: lload 3
      // 98: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: iload 7
      // 9f: ifeq c1
      // a2: goto af
      // a5: ldc2_w -8241026735239614838
      // a8: lload 3
      // a9: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: ifeq c2
      // b2: goto bf
      // b5: ldc2_w -8241026735239614838
      // b8: lload 3
      // b9: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: iload 8
      // c1: ireturn
      // c2: iinc 8 -1
      // c5: iload 7
      // c7: ifne 3b
      // ca: bipush -1
      // cb: ireturn
      // try (42 -> 56): 57 a/Pl
      // try (48 -> 83): 84 a/Pl
      // try (61 -> 89): 90 a/Pl
   }

   private int u(Object[] param1) {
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
      // 004: checkcast a/PD
      // 007: astore 3
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Integer
      // 00e: invokevirtual java/lang/Integer.intValue ()I
      // 011: istore 2
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast java/lang/Long
      // 018: invokevirtual java/lang/Long.longValue ()J
      // 01b: lstore 4
      // 01d: pop
      // 01e: getstatic a/Fg.a J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: lload 4
      // 028: dup2
      // 029: ldc2_w 111057324709654
      // 02c: lxor
      // 02d: lstore 6
      // 02f: dup2
      // 030: ldc2_w 129865152837970
      // 033: lxor
      // 034: lstore 8
      // 036: pop2
      // 037: ldc2_w 6667683278456670453
      // 03a: lload 4
      // 03c: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: istore 10
      // 043: aload 0
      // 044: getfield a/Fg.A [La/CJ2;
      // 047: arraylength
      // 048: iload 10
      // 04a: ifeq 094
      // 04d: aload 3
      // 04e: ldc2_w 6667192073515127224
      // 051: lload 4
      // 053: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: if_icmpge 093
      // 05b: goto 069
      // 05e: ldc2_w 6673125621906833328
      // 061: lload 4
      // 063: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 0
      // 06a: aload 3
      // 06b: ldc2_w 6667192073515127224
      // 06e: lload 4
      // 070: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: bipush 2
      // 076: aload 0
      // 077: getfield a/Fg.A [La/CJ2;
      // 07a: arraylength
      // 07b: imul
      // 07c: invokestatic java/lang/Math.max (II)I
      // 07f: anewarray 78
      // 082: putfield a/Fg.A [La/CJ2;
      // 085: goto 093
      // 088: ldc2_w 6673125621906833328
      // 08b: lload 4
      // 08d: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: bipush 0
      // 094: istore 11
      // 096: bipush 0
      // 097: istore 12
      // 099: iload 12
      // 09b: aload 3
      // 09c: ldc2_w 6667192073515127224
      // 09f: lload 4
      // 0a1: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: if_icmpge 23d
      // 0a9: aload 3
      // 0aa: iload 12
      // 0ac: ldc2_w 6667138894746059935
      // 0af: lload 4
      // 0b1: invokedynamic C (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: astore 13
      // 0b8: iload 10
      // 0ba: lconst_0
      // 0bb: lload 4
      // 0bd: lcmp
      // 0be: ifge 23a
      // 0c1: ifeq 238
      // 0c4: iload 10
      // 0c6: lconst_0
      // 0c7: lload 4
      // 0c9: lcmp
      // 0ca: ifge 249
      // 0cd: ifeq 247
      // 0d0: goto 0de
      // 0d3: ldc2_w 6673125621906833328
      // 0d6: lload 4
      // 0d8: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 13
      // 0e0: ldc2_w 6673192382637200152
      // 0e3: lload 4
      // 0e5: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ifle 235
      // 0ed: goto 0fb
      // 0f0: ldc2_w 6673125621906833328
      // 0f3: lload 4
      // 0f5: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: lload 8
      // 0fe: aload 13
      // 100: bipush 2
      // 101: anewarray 4
      // 104: dup_x1
      // 105: swap
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x2
      // 10a: dup_x2
      // 10b: pop
      // 10c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10f: bipush 0
      // 110: swap
      // 111: aastore
      // 112: ldc2_w 6673838498868227361
      // 115: lload 4
      // 117: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: lload 4
      // 11e: lconst_0
      // 11f: lcmp
      // 120: iflt 187
      // 123: iload 10
      // 125: ifeq 187
      // 128: goto 136
      // 12b: ldc2_w 6673125621906833328
      // 12e: lload 4
      // 130: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: ifeq 235
      // 139: goto 147
      // 13c: ldc2_w 6673125621906833328
      // 13f: lload 4
      // 141: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: aload 3
      // 148: lload 6
      // 14a: iload 12
      // 14c: iload 2
      // 14d: bipush 4
      // 14e: anewarray 4
      // 151: dup_x1
      // 152: swap
      // 153: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 156: bipush 3
      // 157: swap
      // 158: aastore
      // 159: dup_x1
      // 15a: swap
      // 15b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15e: bipush 2
      // 15f: swap
      // 160: aastore
      // 161: dup_x2
      // 162: dup_x2
      // 163: pop
      // 164: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 167: bipush 1
      // 168: swap
      // 169: aastore
      // 16a: dup_x1
      // 16b: swap
      // 16c: bipush 0
      // 16d: swap
      // 16e: aastore
      // 16f: ldc2_w 6665473079979093833
      // 172: lload 4
      // 174: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: goto 187
      // 17c: ldc2_w 6673125621906833328
      // 17f: lload 4
      // 181: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: iload 10
      // 189: ifeq 1b0
      // 18c: ifeq 235
      // 18f: goto 19d
      // 192: ldc2_w 6673125621906833328
      // 195: lload 4
      // 197: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: iload 11
      // 19f: iinc 11 1
      // 1a2: goto 1b0
      // 1a5: ldc2_w 6673125621906833328
      // 1a8: lload 4
      // 1aa: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: istore 14
      // 1b2: iload 14
      // 1b4: ifle 22c
      // 1b7: aload 0
      // 1b8: getfield a/Fg.A [La/CJ2;
      // 1bb: iload 14
      // 1bd: lconst_0
      // 1be: lload 4
      // 1c0: lcmp
      // 1c1: ifgt 1cb
      // 1c4: iload 10
      // 1c6: ifeq 232
      // 1c9: bipush 1
      // 1ca: isub
      // 1cb: aaload
      // 1cc: ldc2_w 6673192382637200152
      // 1cf: lload 4
      // 1d1: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: iload 10
      // 1d8: ifeq 09b
      // 1db: lconst_0
      // 1dc: lload 4
      // 1de: lcmp
      // 1df: ifge 0ba
      // 1e2: goto 1f0
      // 1e5: ldc2_w 6673125621906833328
      // 1e8: lload 4
      // 1ea: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: athrow
      // 1f0: aload 13
      // 1f2: ldc2_w 6673192382637200152
      // 1f5: lload 4
      // 1f7: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: if_icmple 22c
      // 1ff: aload 0
      // 200: getfield a/Fg.A [La/CJ2;
      // 203: iload 14
      // 205: aload 0
      // 206: getfield a/Fg.A [La/CJ2;
      // 209: iload 14
      // 20b: bipush 1
      // 20c: isub
      // 20d: aaload
      // 20e: aastore
      // 20f: iload 10
      // 211: iinc 14 -1
      // 214: ifne 1b2
      // 217: lload 4
      // 219: lconst_1
      // 21a: lcmp
      // 21b: ifle 235
      // 21e: goto 22c
      // 221: ldc2_w 6673125621906833328
      // 224: lload 4
      // 226: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: athrow
      // 22c: aload 0
      // 22d: getfield a/Fg.A [La/CJ2;
      // 230: iload 14
      // 232: aload 13
      // 234: aastore
      // 235: iinc 12 1
      // 238: iload 10
      // 23a: ifne 099
      // 23d: lload 4
      // 23f: lconst_1
      // 240: lcmp
      // 241: ifle 0a9
      // 244: bipush 0
      // 245: istore 12
      // 247: iload 12
      // 249: aload 3
      // 24a: ldc2_w 6667192073515127224
      // 24d: lload 4
      // 24f: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: if_icmpge 353
      // 257: aload 3
      // 258: iload 12
      // 25a: ldc2_w 6667138894746059935
      // 25d: lload 4
      // 25f: invokedynamic C (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: astore 13
      // 266: iload 10
      // 268: lload 4
      // 26a: lconst_1
      // 26b: lcmp
      // 26c: ifle 350
      // 26f: ifeq 34e
      // 272: aload 13
      // 274: ldc2_w 6673192382637200152
      // 277: lload 4
      // 279: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: iload 10
      // 280: ifeq 35c
      // 283: goto 291
      // 286: ldc2_w 6673125621906833328
      // 289: lload 4
      // 28b: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: athrow
      // 291: ifne 34b
      // 294: goto 2a2
      // 297: ldc2_w 6673125621906833328
      // 29a: lload 4
      // 29c: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: athrow
      // 2a2: aload 0
      // 2a3: lload 8
      // 2a5: aload 13
      // 2a7: bipush 2
      // 2a8: anewarray 4
      // 2ab: dup_x1
      // 2ac: swap
      // 2ad: bipush 1
      // 2ae: swap
      // 2af: aastore
      // 2b0: dup_x2
      // 2b1: dup_x2
      // 2b2: pop
      // 2b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b6: bipush 0
      // 2b7: swap
      // 2b8: aastore
      // 2b9: ldc2_w 6673838498868227361
      // 2bc: lload 4
      // 2be: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: lconst_0
      // 2c4: lload 4
      // 2c6: lcmp
      // 2c7: ifgt 32e
      // 2ca: iload 10
      // 2cc: ifeq 32e
      // 2cf: goto 2dd
      // 2d2: ldc2_w 6673125621906833328
      // 2d5: lload 4
      // 2d7: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: athrow
      // 2dd: ifeq 34b
      // 2e0: goto 2ee
      // 2e3: ldc2_w 6673125621906833328
      // 2e6: lload 4
      // 2e8: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: athrow
      // 2ee: aload 3
      // 2ef: lload 6
      // 2f1: iload 12
      // 2f3: iload 2
      // 2f4: bipush 4
      // 2f5: anewarray 4
      // 2f8: dup_x1
      // 2f9: swap
      // 2fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2fd: bipush 3
      // 2fe: swap
      // 2ff: aastore
      // 300: dup_x1
      // 301: swap
      // 302: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 305: bipush 2
      // 306: swap
      // 307: aastore
      // 308: dup_x2
      // 309: dup_x2
      // 30a: pop
      // 30b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30e: bipush 1
      // 30f: swap
      // 310: aastore
      // 311: dup_x1
      // 312: swap
      // 313: bipush 0
      // 314: swap
      // 315: aastore
      // 316: ldc2_w 6665473079979093833
      // 319: lload 4
      // 31b: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: goto 32e
      // 323: ldc2_w 6673125621906833328
      // 326: lload 4
      // 328: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: athrow
      // 32e: ifeq 34b
      // 331: aload 0
      // 332: getfield a/Fg.A [La/CJ2;
      // 335: iload 11
      // 337: iinc 11 1
      // 33a: aload 13
      // 33c: aastore
      // 33d: goto 34b
      // 340: ldc2_w 6673125621906833328
      // 343: lload 4
      // 345: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: athrow
      // 34b: iinc 12 1
      // 34e: iload 10
      // 350: ifne 247
      // 353: lload 4
      // 355: lconst_0
      // 356: lcmp
      // 357: ifle 257
      // 35a: iload 11
      // 35c: ireturn
      // try (37 -> 47): 48 a/Pl
      // try (42 -> 65): 66 a/Pl
      // try (86 -> 98): 99 a/Pl
      // try (92 -> 108): 109 a/Pl
      // try (103 -> 139): 140 a/Pl
      // try (113 -> 145): 146 a/Pl
      // try (144 -> 183): 184 a/Pl
      // try (188 -> 191): 192 a/Pl
      // try (190 -> 198): 199 a/Pl
      // try (206 -> 223): 228 a/Pl
      // try (232 -> 250): 255 a/Pl
      // try (285 -> 297): 298 a/Pl
      // try (291 -> 303): 304 a/Pl
      // try (302 -> 334): 335 a/Pl
      // try (308 -> 340): 341 a/Pl
      // try (339 -> 378): 379 a/Pl
      // try (383 -> 390): 391 a/Pl
   }

   private @Nullable CJ2 V(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/PD
      // 011: astore 7
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast [La/CJ2;
      // 019: astore 6
      // 01b: dup
      // 01c: bipush 0
      // 01d: aaload
      // 01e: checkcast java/lang/Long
      // 021: invokevirtual java/lang/Long.longValue ()J
      // 024: lstore 4
      // 026: dup
      // 027: bipush 1
      // 028: aaload
      // 029: checkcast a/CJ2
      // 02c: astore 2
      // 02d: dup
      // 02e: bipush 3
      // 02f: aaload
      // 030: checkcast java/lang/Integer
      // 033: invokevirtual java/lang/Integer.intValue ()I
      // 036: istore 8
      // 038: pop
      // 039: getstatic a/Fg.a J
      // 03c: lload 4
      // 03e: lxor
      // 03f: lstore 4
      // 041: lload 4
      // 043: dup2
      // 044: ldc2_w 76286409116108
      // 047: lxor
      // 048: lstore 9
      // 04a: pop2
      // 04b: bipush -1
      // 04c: istore 12
      // 04e: ldc2_w -876691512458909784
      // 051: lload 4
      // 053: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: bipush 0
      // 059: istore 13
      // 05b: istore 11
      // 05d: iload 13
      // 05f: iload 3
      // 060: if_icmpge 0c1
      // 063: iload 12
      // 065: iload 11
      // 067: lconst_1
      // 068: lload 4
      // 06a: lcmp
      // 06b: ifge 073
      // 06e: ifeq 0ca
      // 071: iload 11
      // 073: ldc2_w -2477804117908315043
      // 076: lload 4
      // 078: lcmp
      // 079: ifge 0cc
      // 07c: ifeq 0ca
      // 07f: goto 08d
      // 082: ldc2_w -880815131433250579
      // 085: lload 4
      // 087: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: ifge 0c1
      // 090: goto 09e
      // 093: ldc2_w -880815131433250579
      // 096: lload 4
      // 098: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 6
      // 0a0: iload 13
      // 0a2: aaload
      // 0a3: aload 2
      // 0a4: if_acmpne 0b9
      // 0a7: goto 0b5
      // 0aa: ldc2_w -880815131433250579
      // 0ad: lload 4
      // 0af: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: iload 13
      // 0b7: istore 12
      // 0b9: iinc 13 1
      // 0bc: iload 11
      // 0be: ifne 05d
      // 0c1: lload 4
      // 0c3: lconst_0
      // 0c4: lcmp
      // 0c5: ifle 0f3
      // 0c8: iload 12
      // 0ca: iload 11
      // 0cc: ifeq 0f1
      // 0cf: ifge 0ed
      // 0d2: goto 0e0
      // 0d5: ldc2_w -880815131433250579
      // 0d8: lload 4
      // 0da: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aconst_null
      // 0e1: areturn
      // 0e2: ldc2_w -880815131433250579
      // 0e5: lload 4
      // 0e7: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: iload 12
      // 0ef: bipush 1
      // 0f0: iadd
      // 0f1: istore 13
      // 0f3: iload 13
      // 0f5: iload 3
      // 0f6: if_icmpge 16b
      // 0f9: aload 0
      // 0fa: aload 6
      // 0fc: lconst_1
      // 0fd: lload 4
      // 0ff: lcmp
      // 100: ifgt 1aa
      // 103: iload 13
      // 105: iload 11
      // 107: ifeq 184
      // 10a: aaload
      // 10b: lload 9
      // 10d: aload 7
      // 10f: iload 8
      // 111: bipush 4
      // 112: anewarray 4
      // 115: dup_x1
      // 116: swap
      // 117: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11a: bipush 3
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x1
      // 11e: swap
      // 11f: bipush 2
      // 120: swap
      // 121: aastore
      // 122: dup_x2
      // 123: dup_x2
      // 124: pop
      // 125: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 128: bipush 1
      // 129: swap
      // 12a: aastore
      // 12b: dup_x1
      // 12c: swap
      // 12d: bipush 0
      // 12e: swap
      // 12f: aastore
      // 130: ldc2_w -882442224226980825
      // 133: lload 4
      // 135: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: lconst_0
      // 13b: lload 4
      // 13d: lcmp
      // 13e: ifge 168
      // 141: ifeq 163
      // 144: goto 152
      // 147: ldc2_w -880815131433250579
      // 14a: lload 4
      // 14c: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: aload 6
      // 154: iload 13
      // 156: aaload
      // 157: areturn
      // 158: ldc2_w -880815131433250579
      // 15b: lload 4
      // 15d: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: iinc 13 1
      // 166: iload 11
      // 168: ifne 0f3
      // 16b: ldc2_w 8838166800008645144
      // 16e: lload 4
      // 170: lcmp
      // 171: ifle 0f9
      // 174: iload 12
      // 176: bipush 1
      // 177: isub
      // 178: istore 13
      // 17a: iload 13
      // 17c: iflt 1d9
      // 17f: aload 0
      // 180: aload 6
      // 182: iload 13
      // 184: aaload
      // 185: lload 9
      // 187: aload 7
      // 189: iload 8
      // 18b: bipush 4
      // 18c: anewarray 4
      // 18f: dup_x1
      // 190: swap
      // 191: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 194: bipush 3
      // 195: swap
      // 196: aastore
      // 197: dup_x1
      // 198: swap
      // 199: bipush 2
      // 19a: swap
      // 19b: aastore
      // 19c: dup_x2
      // 19d: dup_x2
      // 19e: pop
      // 19f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a2: bipush 1
      // 1a3: swap
      // 1a4: aastore
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: bipush 0
      // 1a8: swap
      // 1a9: aastore
      // 1aa: ldc2_w -882442224226980825
      // 1ad: lload 4
      // 1af: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ldc2_w 7138488696598381157
      // 1b7: lload 4
      // 1b9: lcmp
      // 1ba: iflt 1d6
      // 1bd: ifeq 1d1
      // 1c0: aload 6
      // 1c2: iload 13
      // 1c4: aaload
      // 1c5: areturn
      // 1c6: ldc2_w -880815131433250579
      // 1c9: lload 4
      // 1cb: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: iinc 13 -1
      // 1d4: iload 11
      // 1d6: ifne 17a
      // 1d9: lload 4
      // 1db: lconst_1
      // 1dc: lcmp
      // 1dd: iflt 1d4
      // 1e0: aconst_null
      // 1e1: areturn
      // try (56 -> 69): 70 a/Pl
      // try (63 -> 75): 76 a/Pl
      // try (74 -> 85): 86 a/Pl
      // try (100 -> 103): 104 a/Pl
      // try (102 -> 110): 110 a/Pl
      // try (121 -> 167): 168 a/Pl
      // try (130 -> 176): 176 a/Pl
      // try (196 -> 237): 237 a/Pl
   }

   private void l(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/PD
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/Fg.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: ldc2_w -4696705149718610551
      // 01c: lload 3
      // 01d: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: istore 5
      // 024: aload 0
      // 025: iload 5
      // 027: ifne 084
      // 02a: getfield a/Fg.h [La/CJ2;
      // 02d: lload 3
      // 02e: lconst_1
      // 02f: lcmp
      // 030: ifle 07a
      // 033: arraylength
      // 034: aload 2
      // 035: ldc2_w -4696413654609579028
      // 038: lload 3
      // 039: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: if_icmpge 076
      // 041: goto 04e
      // 044: ldc2_w -4697299416115536412
      // 047: lload 3
      // 048: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 0
      // 04f: aload 2
      // 050: ldc2_w -4696413654609579028
      // 053: lload 3
      // 054: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: bipush 2
      // 05a: aload 0
      // 05b: getfield a/Fg.h [La/CJ2;
      // 05e: arraylength
      // 05f: imul
      // 060: invokestatic java/lang/Math.max (II)I
      // 063: anewarray 78
      // 066: putfield a/Fg.h [La/CJ2;
      // 069: goto 076
      // 06c: ldc2_w -4697299416115536412
      // 06f: lload 3
      // 070: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 0
      // 077: getfield a/Fg.h [La/CJ2;
      // 07a: bipush 0
      // 07b: aload 0
      // 07c: getfield a/Fg.z I
      // 07f: aconst_null
      // 080: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;IILjava/lang/Object;)V
      // 083: aload 0
      // 084: sipush 8524
      // 087: ldc2_w 1366647634870820210
      // 08a: lload 3
      // 08b: lxor
      // 08c: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: putfield a/Fg.z I
      // 094: bipush 0
      // 095: istore 6
      // 097: iload 6
      // 099: aload 2
      // 09a: ldc2_w -4696413654609579028
      // 09d: lload 3
      // 09e: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: if_icmpge 0e8
      // 0a6: aload 0
      // 0a7: getfield a/Fg.h [La/CJ2;
      // 0aa: aload 0
      // 0ab: dup
      // 0ac: getfield a/Fg.z I
      // 0af: dup_x1
      // 0b0: bipush 1
      // 0b1: iadd
      // 0b2: putfield a/Fg.z I
      // 0b5: aload 2
      // 0b6: iload 6
      // 0b8: ldc2_w -4696677219146176821
      // 0bb: lload 3
      // 0bc: invokedynamic C (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: aastore
      // 0c2: lload 3
      // 0c3: lconst_1
      // 0c4: lcmp
      // 0c5: iflt 0d0
      // 0c8: iload 5
      // 0ca: ifne 107
      // 0cd: iinc 6 1
      // 0d0: iload 5
      // 0d2: ifeq 097
      // 0d5: lload 3
      // 0d6: lconst_1
      // 0d7: lcmp
      // 0d8: iflt 0c2
      // 0db: goto 0e8
      // 0de: ldc2_w -4697299416115536412
      // 0e1: lload 3
      // 0e2: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 0
      // 0e9: aload 2
      // 0ea: ldc2_w -4697169786193211014
      // 0ed: lload 3
      // 0ee: invokedynamic C (Ljava/lang/Object;JJ)J bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: putfield a/Fg.r J
      // 0f6: aload 0
      // 0f7: aload 0
      // 0f8: getfield a/Fg.Z La/tO;
      // 0fb: ldc2_w -4699087544392193291
      // 0fe: lload 3
      // 0ff: invokedynamic C (Ljava/lang/Object;JJ)J bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: putfield a/Fg.m J
      // 107: return
      // try (21 -> 35): 36 a/Pl
      // try (24 -> 53): 54 a/Pl
      // try (80 -> 104): 109 a/Pl
   }

   private boolean U(Object[] param1) {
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
      // 004: checkcast a/PD
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 5
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast java/lang/Integer
      // 01a: invokevirtual java/lang/Integer.intValue ()I
      // 01d: istore 2
      // 01e: dup
      // 01f: bipush 0
      // 020: aaload
      // 021: checkcast a/CJ2
      // 024: astore 3
      // 025: pop
      // 026: getstatic a/Fg.a J
      // 029: lload 5
      // 02b: lxor
      // 02c: lstore 5
      // 02e: lload 5
      // 030: dup2
      // 031: ldc2_w 32345789490040
      // 034: lxor
      // 035: lstore 7
      // 037: dup2
      // 038: ldc2_w 15900193639740
      // 03b: lxor
      // 03c: lstore 9
      // 03e: pop2
      // 03f: ldc2_w 2948706096198953907
      // 042: lload 5
      // 044: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: istore 11
      // 04b: aload 0
      // 04c: lload 9
      // 04e: aload 3
      // 04f: bipush 2
      // 050: anewarray 4
      // 053: dup_x1
      // 054: swap
      // 055: bipush 1
      // 056: swap
      // 057: aastore
      // 058: dup_x2
      // 059: dup_x2
      // 05a: pop
      // 05b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05e: bipush 0
      // 05f: swap
      // 060: aastore
      // 061: ldc2_w 2949933260621519183
      // 064: lload 5
      // 066: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: iload 11
      // 06d: ifne 08f
      // 070: ifne 08e
      // 073: goto 081
      // 076: ldc2_w 2951489496152607710
      // 079: lload 5
      // 07b: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: bipush 0
      // 082: ireturn
      // 083: ldc2_w 2951489496152607710
      // 086: lload 5
      // 088: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: bipush 0
      // 08f: istore 12
      // 091: iload 12
      // 093: aload 4
      // 095: ldc2_w 2947860730554230230
      // 098: lload 5
      // 09a: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: if_icmpge 11a
      // 0a2: aload 4
      // 0a4: iload 11
      // 0a6: lload 5
      // 0a8: ldc2_w 5315553306849424482
      // 0ab: lcmp
      // 0ac: ifgt 0b4
      // 0af: ifne 0e0
      // 0b2: iload 12
      // 0b4: ldc2_w 2947632252767367409
      // 0b7: lload 5
      // 0b9: invokedynamic C (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: aload 3
      // 0bf: if_acmpne 112
      // 0c2: goto 0d0
      // 0c5: ldc2_w 2951489496152607710
      // 0c8: lload 5
      // 0ca: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: aload 4
      // 0d2: goto 0e0
      // 0d5: ldc2_w 2951489496152607710
      // 0d8: lload 5
      // 0da: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: lload 7
      // 0e2: iload 12
      // 0e4: iload 2
      // 0e5: bipush 4
      // 0e6: anewarray 4
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ee: bipush 3
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f6: bipush 2
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x2
      // 0fa: dup_x2
      // 0fb: pop
      // 0fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ff: bipush 1
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: bipush 0
      // 105: swap
      // 106: aastore
      // 107: ldc2_w 2949571994091019047
      // 10a: lload 5
      // 10c: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ireturn
      // 112: iinc 12 1
      // 115: iload 11
      // 117: ifeq 091
      // 11a: ldc2_w -4359294671969430837
      // 11d: lload 5
      // 11f: lcmp
      // 120: ifge 0a2
      // 123: bipush 0
      // 124: ireturn
      // try (42 -> 65): 66 a/Pl
      // try (64 -> 72): 72 a/Pl
      // try (84 -> 97): 98 a/Pl
      // try (91 -> 103): 104 a/Pl
   }

   private boolean w(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/CJ2
      // 11: astore 5
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast a/PD
      // 19: astore 2
      // 1a: pop
      // 1b: getstatic a/Fg.a J
      // 1e: lload 3
      // 1f: lxor
      // 20: lstore 3
      // 21: lload 3
      // 22: dup2
      // 23: ldc2_w 4815781200970
      // 26: lxor
      // 27: lstore 6
      // 29: pop2
      // 2a: ldc2_w 3286491937672310467
      // 2d: lload 3
      // 2e: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: istore 8
      // 35: aload 0
      // 36: lload 6
      // 38: aload 5
      // 3a: bipush 2
      // 3b: anewarray 4
      // 3e: dup_x1
      // 3f: swap
      // 40: bipush 1
      // 41: swap
      // 42: aastore
      // 43: dup_x2
      // 44: dup_x2
      // 45: pop
      // 46: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 49: bipush 0
      // 4a: swap
      // 4b: aastore
      // 4c: ldc2_w 3279090067408779099
      // 4f: lload 3
      // 50: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: iload 8
      // 57: ifne 77
      // 5a: ifne 76
      // 5d: goto 6a
      // 60: ldc2_w 3280260571729628846
      // 63: lload 3
      // 64: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: bipush 0
      // 6b: ireturn
      // 6c: ldc2_w 3280260571729628846
      // 6f: lload 3
      // 70: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: bipush 0
      // 77: istore 9
      // 79: iload 9
      // 7b: aload 2
      // 7c: ldc2_w 3285648762354081958
      // 7f: lload 3
      // 80: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: if_icmpge ad
      // 88: aload 2
      // 89: iload 9
      // 8b: ldc2_w 3285385247415203201
      // 8e: lload 3
      // 8f: invokedynamic C (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: aload 5
      // 96: if_acmpne a5
      // 99: bipush 1
      // 9a: ireturn
      // 9b: ldc2_w 3280260571729628846
      // 9e: lload 3
      // 9f: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: iinc 9 1
      // a8: iload 8
      // aa: ifeq 79
      // ad: lconst_0
      // ae: lload 3
      // af: lcmp
      // b0: ifge 88
      // b3: bipush 0
      // b4: ireturn
      // try (32 -> 55): 56 a/Pl
      // try (54 -> 62): 62 a/Pl
      // try (74 -> 83): 83 a/Pl
   }

   private boolean j(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/CJ2
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/Fg.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 47987020766969
      // 1f: lxor
      // 20: lstore 5
      // 22: pop2
      // 23: ldc2_w 3973607127028376408
      // 26: lload 2
      // 27: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: istore 7
      // 2e: aload 4
      // 30: iload 7
      // 32: ifeq 5d
      // 35: ldc2_w 3976585602512470618
      // 38: lload 2
      // 39: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ifeq c7
      // 41: goto 4e
      // 44: ldc2_w 3978644783753335837
      // 47: lload 2
      // 48: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 4
      // 50: goto 5d
      // 53: ldc2_w 3978644783753335837
      // 56: lload 2
      // 57: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: ldc2_w 3976233826955292641
      // 60: lload 2
      // 61: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: lload 2
      // 67: lconst_1
      // 68: lcmp
      // 69: ifle ae
      // 6c: iload 7
      // 6e: ifeq ae
      // 71: ifeq c7
      // 74: goto 81
      // 77: ldc2_w 3978644783753335837
      // 7a: lload 2
      // 7b: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 0
      // 82: lload 5
      // 84: aload 4
      // 86: bipush 2
      // 87: anewarray 4
      // 8a: dup_x1
      // 8b: swap
      // 8c: bipush 1
      // 8d: swap
      // 8e: aastore
      // 8f: dup_x2
      // 90: dup_x2
      // 91: pop
      // 92: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 95: bipush 0
      // 96: swap
      // 97: aastore
      // 98: ldc2_w 3977387447223283176
      // 9b: lload 2
      // 9c: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: goto ae
      // a4: ldc2_w 3978644783753335837
      // a7: lload 2
      // a8: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: iload 7
      // b0: ifeq c4
      // b3: ifeq c7
      // b6: goto c3
      // b9: ldc2_w 3978644783753335837
      // bc: lload 2
      // bd: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: athrow
      // c3: bipush 1
      // c4: goto c8
      // c7: bipush 0
      // c8: ireturn
      // try (27 -> 34): 35 a/Pl
      // try (30 -> 40): 41 a/Pl
      // try (45 -> 55): 56 a/Pl
      // try (54 -> 80): 81 a/Pl
      // try (85 -> 88): 89 a/Pl
   }

   private boolean E(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/Fg.a J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w 8872939148972322654
      // 15: lload 3
      // 16: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/Fg.Z La/tO;
      // 1f: aload 1
      // 20: bipush 1
      // 21: aaload
      // 22: checkcast a/CJ2
      // 25: ldc2_w 8875894836522549195
      // 28: lload 3
      // 29: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ldc2_w 8878737635580199514
      // 31: lload 3
      // 32: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: istore 6
      // 39: istore 5
      // 3b: iload 6
      // 3d: iload 5
      // 3f: ifeq bb
      // 42: iflt ba
      // 45: goto 52
      // 48: ldc2_w 8876852005043066907
      // 4b: lload 3
      // 4c: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: getfield a/Fg.Z La/tO;
      // 56: iload 6
      // 58: lconst_1
      // 59: lload 3
      // 5a: lcmp
      // 5b: ifge 9c
      // 5e: iload 5
      // 60: ifeq 9c
      // 63: goto 70
      // 66: ldc2_w 8876852005043066907
      // 69: lload 3
      // 6a: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: ldc2_w 8875527133762489253
      // 73: lload 3
      // 74: invokedynamic C (Ljava/lang/Object;IJJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ifeq be
      // 7c: goto 89
      // 7f: ldc2_w 8876852005043066907
      // 82: lload 3
      // 83: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: aload 0
      // 8a: getfield a/Fg.Z La/tO;
      // 8d: iload 6
      // 8f: goto 9c
      // 92: ldc2_w 8876852005043066907
      // 95: lload 3
      // 96: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: ldc2_w 8876192950558847669
      // 9f: lload 3
      // a0: invokedynamic C (Ljava/lang/Object;IJJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: iload 5
      // a7: ifeq bb
      // aa: ifne be
      // ad: goto ba
      // b0: ldc2_w 8876852005043066907
      // b3: lload 3
      // b4: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: bipush 1
      // bb: goto bf
      // be: bipush 0
      // bf: ireturn
      // try (29 -> 33): 34 a/Pl
      // try (32 -> 47): 48 a/Pl
      // try (38 -> 56): 57 a/Pl
      // try (52 -> 64): 65 a/Pl
      // try (69 -> 75): 76 a/Pl
   }

   private static boolean O(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 1
      // 16: dup
      // 17: bipush 3
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 3
      // 20: pop
      // 21: getstatic a/Fg.a J
      // 24: lload 4
      // 26: lxor
      // 27: lstore 4
      // 29: ldc2_w 1828749229125963036
      // 2c: lload 4
      // 2e: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: istore 6
      // 35: iload 3
      // 36: iload 6
      // 38: ifeq 5a
      // 3b: ifge 59
      // 3e: goto 4c
      // 41: ldc2_w 1833791076938955353
      // 44: lload 4
      // 46: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: bipush 1
      // 4d: ireturn
      // 4e: ldc2_w 1833791076938955353
      // 51: lload 4
      // 53: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: iload 1
      // 5a: istore 7
      // 5c: iload 7
      // 5e: iflt ba
      // 61: iload 7
      // 63: iload 6
      // 65: lload 4
      // 67: lconst_0
      // 68: lcmp
      // 69: iflt 71
      // 6c: ifeq c2
      // 6f: iload 6
      // 71: ifeq b3
      // 74: goto 82
      // 77: ldc2_w 1833791076938955353
      // 7a: lload 4
      // 7c: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: iload 3
      // 83: if_icmpne a1
      // 86: goto 94
      // 89: ldc2_w 1833791076938955353
      // 8c: lload 4
      // 8e: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: bipush 1
      // 95: ireturn
      // 96: ldc2_w 1833791076938955353
      // 99: lload 4
      // 9b: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: aload 0
      // a2: bipush 0
      // a3: aaload
      // a4: checkcast a/PD
      // a7: iload 7
      // a9: ldc2_w 1832303865111419378
      // ac: lload 4
      // ae: invokedynamic C (Ljava/lang/Object;IJJ)I bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: istore 7
      // b5: iload 6
      // b7: ifne 5c
      // ba: lload 4
      // bc: lconst_0
      // bd: lcmp
      // be: ifle 61
      // c1: bipush 0
      // c2: ireturn
      // try (28 -> 32): 33 a/Pl
      // try (31 -> 39): 39 a/Pl
      // try (47 -> 56): 57 a/Pl
      // try (54 -> 63): 64 a/Pl
      // try (61 -> 70): 70 a/Pl
   }

   private void Q(Object @Nullable [] param1) {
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
      // 004: checkcast a/CJ2
      // 007: astore 6
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 4
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast java/lang/Boolean
      // 024: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 027: istore 7
      // 029: pop
      // 02a: getstatic a/Fg.a J
      // 02d: lload 4
      // 02f: lxor
      // 030: lstore 4
      // 032: lload 4
      // 034: dup2
      // 035: ldc2_w 87001302023876
      // 038: lxor
      // 039: dup2
      // 03a: bipush 48
      // 03c: lushr
      // 03d: l2i
      // 03e: istore 8
      // 040: dup2
      // 041: bipush 16
      // 043: lshl
      // 044: bipush 48
      // 046: lushr
      // 047: l2i
      // 048: istore 9
      // 04a: dup2
      // 04b: bipush 32
      // 04d: lshl
      // 04e: bipush 32
      // 050: lushr
      // 051: l2i
      // 052: istore 10
      // 054: pop2
      // 055: pop2
      // 056: ldc2_w -1127773352687475676
      // 059: lload 4
      // 05b: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: istore 11
      // 062: aload 0
      // 063: iload 11
      // 065: ifeq 0a9
      // 068: getfield a/Fg.w Z
      // 06b: ifeq 0ae
      // 06e: goto 07c
      // 071: ldc2_w -1131895660895677599
      // 074: lload 4
      // 076: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: aload 0
      // 07d: sipush 25549
      // 080: ldc2_w 8649448920320561524
      // 083: lload 4
      // 085: lxor
      // 086: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: putfield a/Fg.I Z
      // 08e: aload 0
      // 08f: aload 6
      // 091: putfield a/Fg.V La/CJ2;
      // 094: aload 0
      // 095: iload 7
      // 097: putfield a/Fg.G Z
      // 09a: aload 0
      // 09b: goto 0a9
      // 09e: ldc2_w -1131895660895677599
      // 0a1: lload 4
      // 0a3: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: lload 2
      // 0aa: putfield a/Fg.D J
      // 0ad: return
      // 0ae: aload 6
      // 0b0: astore 12
      // 0b2: iload 7
      // 0b4: istore 13
      // 0b6: lload 2
      // 0b7: lstore 14
      // 0b9: aload 0
      // 0ba: iload 8
      // 0bc: i2c
      // 0bd: aload 12
      // 0bf: iload 13
      // 0c1: iload 9
      // 0c3: i2s
      // 0c4: iload 10
      // 0c6: lload 14
      // 0c8: bipush 6
      // 0ca: anewarray 4
      // 0cd: dup_x2
      // 0ce: dup_x2
      // 0cf: pop
      // 0d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d3: bipush 5
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0db: bipush 4
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x1
      // 0df: swap
      // 0e0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e3: bipush 3
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x1
      // 0e7: swap
      // 0e8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0eb: bipush 2
      // 0ec: swap
      // 0ed: aastore
      // 0ee: dup_x1
      // 0ef: swap
      // 0f0: bipush 1
      // 0f1: swap
      // 0f2: aastore
      // 0f3: dup_x1
      // 0f4: swap
      // 0f5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f8: bipush 0
      // 0f9: swap
      // 0fa: aastore
      // 0fb: ldc2_w -1128482291255732343
      // 0fe: lload 4
      // 100: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: aload 0
      // 106: getfield a/Fg.I Z
      // 109: ifne 132
      // 10c: lconst_1
      // 10d: lload 4
      // 10f: lcmp
      // 110: ifgt 156
      // 113: iload 11
      // 115: ifeq 15b
      // 118: goto 126
      // 11b: ldc2_w -1131895660895677599
      // 11e: lload 4
      // 120: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: return
      // 127: ldc2_w -1131895660895677599
      // 12a: lload 4
      // 12c: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: aload 0
      // 133: sipush 8524
      // 136: ldc2_w 1366608554044363767
      // 139: lload 4
      // 13b: lxor
      // 13c: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: putfield a/Fg.I Z
      // 144: aload 0
      // 145: getfield a/Fg.V La/CJ2;
      // 148: astore 12
      // 14a: aload 0
      // 14b: getfield a/Fg.G Z
      // 14e: istore 13
      // 150: aload 0
      // 151: getfield a/Fg.D J
      // 154: lstore 14
      // 156: aload 0
      // 157: aconst_null
      // 158: putfield a/Fg.V La/CJ2;
      // 15b: goto 0b9
      // try (58 -> 63): 64 a/Pl
      // try (61 -> 82): 83 a/Pl
      // try (96 -> 155): 156 a/Pl
      // try (153 -> 161): 161 a/Pl
   }

   private void E(Object @Nullable [] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 8
      // 00c: dup
      // 00d: bipush 5
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 4
      // 021: dup
      // 022: bipush 2
      // 023: aaload
      // 024: checkcast java/lang/Boolean
      // 027: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 02a: istore 5
      // 02c: dup
      // 02d: bipush 4
      // 02e: aaload
      // 02f: checkcast java/lang/Integer
      // 032: invokevirtual java/lang/Integer.intValue ()I
      // 035: istore 6
      // 037: dup
      // 038: bipush 1
      // 039: aaload
      // 03a: checkcast a/CJ2
      // 03d: astore 7
      // 03f: pop
      // 040: iload 8
      // 042: i2l
      // 043: bipush 48
      // 045: lshl
      // 046: iload 4
      // 048: i2l
      // 049: bipush 48
      // 04b: lshl
      // 04c: bipush 16
      // 04e: lushr
      // 04f: lor
      // 050: iload 6
      // 052: i2l
      // 053: bipush 32
      // 055: lshl
      // 056: bipush 32
      // 058: lushr
      // 059: lor
      // 05a: getstatic a/Fg.a J
      // 05d: lxor
      // 05e: lstore 9
      // 060: lload 9
      // 062: dup2
      // 063: ldc2_w 47097184972865
      // 066: lxor
      // 067: lstore 11
      // 069: dup2
      // 06a: ldc2_w 22988693829298
      // 06d: lxor
      // 06e: lstore 13
      // 070: dup2
      // 071: ldc2_w 597137514403
      // 074: lxor
      // 075: lstore 15
      // 077: dup2
      // 078: ldc2_w 31302111293064
      // 07b: lxor
      // 07c: lstore 17
      // 07e: pop2
      // 07f: ldc2_w -7174261171670409417
      // 082: lload 9
      // 084: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: aload 0
      // 08a: getfield a/Fg.k La/CJ2;
      // 08d: astore 20
      // 08f: istore 19
      // 091: aload 0
      // 092: iload 5
      // 094: ifeq 0b9
      // 097: aload 7
      // 099: ifnull 0b9
      // 09c: goto 0aa
      // 09f: ldc2_w -7173737343743180966
      // 0a2: lload 9
      // 0a4: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: bipush 1
      // 0ab: goto 0ba
      // 0ae: ldc2_w -7173737343743180966
      // 0b1: lload 9
      // 0b3: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: bipush 0
      // 0ba: putfield a/Fg.g Z
      // 0bd: iload 6
      // 0bf: ifle 0ee
      // 0c2: iload 19
      // 0c4: ifne 0ee
      // 0c7: aload 7
      // 0c9: aload 20
      // 0cb: if_acmpne 0e8
      // 0ce: goto 0dc
      // 0d1: ldc2_w -7173737343743180966
      // 0d4: lload 9
      // 0d6: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: return
      // 0dd: ldc2_w -7173737343743180966
      // 0e0: lload 9
      // 0e2: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 0
      // 0e9: aload 7
      // 0eb: putfield a/Fg.k La/CJ2;
      // 0ee: aload 7
      // 0f0: iload 4
      // 0f2: ifle 1ad
      // 0f5: iload 19
      // 0f7: ifne 1ad
      // 0fa: ifnull 1ab
      // 0fd: goto 10b
      // 100: ldc2_w -7173737343743180966
      // 103: lload 9
      // 105: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 0
      // 10c: getfield a/Fg.d Ljava/util/function/Supplier;
      // 10f: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 114: checkcast a/PD
      // 117: astore 21
      // 119: aload 21
      // 11b: ldc2_w -7174700390528404540
      // 11e: lload 9
      // 120: invokedynamic C (Ljava/lang/Object;JJ)J bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: iload 6
      // 127: iflt 174
      // 12a: iload 19
      // 12c: ifne 174
      // 12f: aload 0
      // 130: getfield a/Fg.r J
      // 133: lcmp
      // 134: ifne 17c
      // 137: goto 145
      // 13a: ldc2_w -7173737343743180966
      // 13d: lload 9
      // 13f: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: aload 0
      // 146: iload 19
      // 148: ifne 18b
      // 14b: goto 159
      // 14e: ldc2_w -7173737343743180966
      // 151: lload 9
      // 153: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: getfield a/Fg.Z La/tO;
      // 15c: ldc2_w -7172149312557070261
      // 15f: lload 9
      // 161: invokedynamic C (Ljava/lang/Object;JJ)J bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: goto 174
      // 169: ldc2_w -7173737343743180966
      // 16c: lload 9
      // 16e: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: aload 0
      // 175: getfield a/Fg.m J
      // 178: lcmp
      // 179: ifeq 1ab
      // 17c: aload 0
      // 17d: goto 18b
      // 180: ldc2_w -7173737343743180966
      // 183: lload 9
      // 185: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: lload 11
      // 18d: aload 21
      // 18f: bipush 2
      // 190: anewarray 4
      // 193: dup_x1
      // 194: swap
      // 195: bipush 1
      // 196: swap
      // 197: aastore
      // 198: dup_x2
      // 199: dup_x2
      // 19a: pop
      // 19b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19e: bipush 0
      // 19f: swap
      // 1a0: aastore
      // 1a1: ldc2_w -7172601242154296768
      // 1a4: lload 9
      // 1a6: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: aload 20
      // 1ad: iload 19
      // 1af: ifne 1c5
      // 1b2: ifnull 1ee
      // 1b5: goto 1c3
      // 1b8: ldc2_w -7173737343743180966
      // 1bb: lload 9
      // 1bd: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: athrow
      // 1c3: aload 20
      // 1c5: ldc2_w -7175173829737342838
      // 1c8: lload 9
      // 1ca: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: ldc2_w -7175480798149305919
      // 1d2: lload 9
      // 1d4: invokedynamic C (Ljava/lang/Object;JJ)La/C0; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ldc2_w -7173079747134126893
      // 1dc: lload 9
      // 1de: invokedynamic ë (JJ)La/CD; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: bipush 0
      // 1e4: ldc2_w -7174537701250324654
      // 1e7: lload 9
      // 1e9: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: aload 0
      // 1ef: getfield a/Fg.i La/QW;
      // 1f2: aload 7
      // 1f4: iload 19
      // 1f6: ifne 21b
      // 1f9: ifnonnull 219
      // 1fc: goto 20a
      // 1ff: ldc2_w -7173737343743180966
      // 202: lload 9
      // 204: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: aconst_null
      // 20b: goto 225
      // 20e: ldc2_w -7173737343743180966
      // 211: lload 9
      // 213: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: athrow
      // 219: aload 7
      // 21b: ldc2_w -7175173829737342838
      // 21e: lload 9
      // 220: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: lload 15
      // 227: dup2_x1
      // 228: pop2
      // 229: bipush 2
      // 22a: anewarray 4
      // 22d: dup_x1
      // 22e: swap
      // 22f: bipush 1
      // 230: swap
      // 231: aastore
      // 232: dup_x2
      // 233: dup_x2
      // 234: pop
      // 235: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 238: bipush 0
      // 239: swap
      // 23a: aastore
      // 23b: ldc2_w -7175776877686490164
      // 23e: lload 9
      // 240: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: iload 4
      // 247: iflt 24f
      // 24a: iload 19
      // 24c: ifne 309
      // 24f: aload 7
      // 251: ifnull 2f7
      // 254: goto 262
      // 257: ldc2_w -7173737343743180966
      // 25a: lload 9
      // 25c: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: athrow
      // 262: aload 7
      // 264: iload 4
      // 266: ifle 30b
      // 269: iload 19
      // 26b: ifne 30b
      // 26e: goto 27c
      // 271: ldc2_w -7173737343743180966
      // 274: lload 9
      // 276: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: athrow
      // 27c: ldc2_w -7175173829737342838
      // 27f: lload 9
      // 281: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ldc2_w -7175480798149305919
      // 289: lload 9
      // 28b: invokedynamic C (Ljava/lang/Object;JJ)La/C0; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: ldc2_w -7173079747134126893
      // 293: lload 9
      // 295: invokedynamic ë (JJ)La/CD; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: bipush 1
      // 29b: ldc2_w -7174537701250324654
      // 29e: lload 9
      // 2a0: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: iload 8
      // 2a7: iflt 309
      // 2aa: iload 5
      // 2ac: ifne 2f7
      // 2af: goto 2bd
      // 2b2: ldc2_w -7173737343743180966
      // 2b5: lload 9
      // 2b7: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: athrow
      // 2bd: aload 7
      // 2bf: ldc2_w -7175173829737342838
      // 2c2: lload 9
      // 2c4: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: lload 17
      // 2cb: dup2_x1
      // 2cc: pop2
      // 2cd: bipush 2
      // 2ce: anewarray 4
      // 2d1: dup_x1
      // 2d2: swap
      // 2d3: bipush 1
      // 2d4: swap
      // 2d5: aastore
      // 2d6: dup_x2
      // 2d7: dup_x2
      // 2d8: pop
      // 2d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2dc: bipush 0
      // 2dd: swap
      // 2de: aastore
      // 2df: ldc2_w -7172504367143607283
      // 2e2: lload 9
      // 2e4: invokedynamic F (Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: goto 2f7
      // 2ec: ldc2_w -7173737343743180966
      // 2ef: lload 9
      // 2f1: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: athrow
      // 2f7: aload 0
      // 2f8: sipush 25549
      // 2fb: ldc2_w 8649570965550644559
      // 2fe: lload 9
      // 300: lxor
      // 301: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: putfield a/Fg.w Z
      // 309: aload 20
      // 30b: iload 19
      // 30d: ifne 372
      // 310: ifnull 370
      // 313: goto 321
      // 316: ldc2_w -7173737343743180966
      // 319: lload 9
      // 31b: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: athrow
      // 321: aload 0
      // 322: lload 13
      // 324: ldc2_w -7171986452338969433
      // 327: lload 9
      // 329: invokedynamic ë (JJ)La/s3; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: aload 20
      // 330: aload 7
      // 332: lload 2
      // 333: bipush 5
      // 334: anewarray 4
      // 337: dup_x2
      // 338: dup_x2
      // 339: pop
      // 33a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33d: bipush 4
      // 33e: swap
      // 33f: aastore
      // 340: dup_x1
      // 341: swap
      // 342: bipush 3
      // 343: swap
      // 344: aastore
      // 345: dup_x1
      // 346: swap
      // 347: bipush 2
      // 348: swap
      // 349: aastore
      // 34a: dup_x1
      // 34b: swap
      // 34c: bipush 1
      // 34d: swap
      // 34e: aastore
      // 34f: dup_x2
      // 350: dup_x2
      // 351: pop
      // 352: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 355: bipush 0
      // 356: swap
      // 357: aastore
      // 358: ldc2_w -7175805041522471161
      // 35b: lload 9
      // 35d: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 362: goto 370
      // 365: ldc2_w -7173737343743180966
      // 368: lload 9
      // 36a: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: athrow
      // 370: aload 7
      // 372: ifnull 3c4
      // 375: aload 0
      // 376: lload 13
      // 378: ldc2_w -7172739336375103905
      // 37b: lload 9
      // 37d: invokedynamic ë (JJ)La/s3; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: aload 7
      // 384: aload 20
      // 386: lload 2
      // 387: bipush 5
      // 388: anewarray 4
      // 38b: dup_x2
      // 38c: dup_x2
      // 38d: pop
      // 38e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 391: bipush 4
      // 392: swap
      // 393: aastore
      // 394: dup_x1
      // 395: swap
      // 396: bipush 3
      // 397: swap
      // 398: aastore
      // 399: dup_x1
      // 39a: swap
      // 39b: bipush 2
      // 39c: swap
      // 39d: aastore
      // 39e: dup_x1
      // 39f: swap
      // 3a0: bipush 1
      // 3a1: swap
      // 3a2: aastore
      // 3a3: dup_x2
      // 3a4: dup_x2
      // 3a5: pop
      // 3a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a9: bipush 0
      // 3aa: swap
      // 3ab: aastore
      // 3ac: ldc2_w -7175805041522471161
      // 3af: lload 9
      // 3b1: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: goto 3c4
      // 3b9: ldc2_w -7173737343743180966
      // 3bc: lload 9
      // 3be: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: athrow
      // 3c4: aload 0
      // 3c5: sipush 8524
      // 3c8: ldc2_w 1366660230530301900
      // 3cb: lload 9
      // 3cd: lxor
      // 3ce: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: putfield a/Fg.w Z
      // 3d6: goto 3f0
      // 3d9: astore 22
      // 3db: aload 0
      // 3dc: sipush 8524
      // 3df: ldc2_w 1366660230530301900
      // 3e2: lload 9
      // 3e4: lxor
      // 3e5: invokedynamic b (IJ)I bsm=a/Fg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: putfield a/Fg.w Z
      // 3ed: aload 22
      // 3ef: athrow
      // 3f0: return
      // try (400 -> 443): 444 a/Pl
      // try (346 -> 394): 395 a/Pl
      // try (344 -> 347): 348 a/Pl
      // try (285 -> 331): 332 a/Pl
      // try (275 -> 302): 303 a/Pl
      // try (268 -> 280): 281 a/Pl
      // try (244 -> 270): 271 a/Pl
      // try (228 -> 236): 236 a/Pl
      // try (223 -> 229): 230 a/Pl
      // try (201 -> 204): 205 a/Pl
      // try (171 -> 176): 177 a/Pl
      // try (154 -> 166): 167 a/Pl
      // try (145 -> 157): 158 a/Pl
      // try (137 -> 149): 150 a/Pl
      // try (121 -> 127): 128 a/Pl
      // try (105 -> 114): 114 a/Pl
      // try (100 -> 108): 109 a/Pl
      // try (86 -> 95): 95 a/Pl
      // try (83 -> 88): 89 a/Pl
      // try (343 -> 448): 456 null
      // try (456 -> 457): 456 null
   }

   private static void A(Object[] param0) {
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
      // 0e: checkcast a/OB
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/Fg.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w 2312815155479946048
      // 1c: lload 1
      // 1d: invokedynamic F (JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 3
      // 23: astore 5
      // 25: istore 4
      // 27: aload 3
      // 28: ldc2_w 2311946019359003488
      // 2b: lload 1
      // 2c: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: astore 6
      // 33: aload 6
      // 35: ifnull ae
      // 38: aload 5
      // 3a: lload 1
      // 3b: lconst_1
      // 3c: lcmp
      // 3d: ifle 6d
      // 40: iload 4
      // 42: ifne 6d
      // 45: ldc2_w 2307552470915124776
      // 48: lload 1
      // 49: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ifne ae
      // 51: goto 5e
      // 54: ldc2_w 2307780057701745453
      // 57: lload 1
      // 58: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 6
      // 60: goto 6d
      // 63: ldc2_w 2307780057701745453
      // 66: lload 1
      // 67: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: iload 4
      // 6f: ifne a7
      // 72: instanceof a/Il
      // 75: ifeq 98
      // 78: goto 85
      // 7b: ldc2_w 2307780057701745453
      // 7e: lload 1
      // 7f: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: aload 6
      // 87: checkcast a/Il
      // 8a: astore 7
      // 8c: aload 7
      // 8e: aload 3
      // 8f: ldc2_w 2311873101648952117
      // 92: lload 1
      // 93: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: aload 6
      // 9a: astore 5
      // 9c: aload 6
      // 9e: ldc2_w 2311946019359003488
      // a1: lload 1
      // a2: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/Fg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: astore 6
      // a9: iload 4
      // ab: ifeq 33
      // ae: lconst_0
      // af: lload 1
      // b0: lcmp
      // b1: ifge a9
      // b4: return
      // try (30 -> 41): 42 a/Pl
      // try (37 -> 47): 48 a/Pl
      // try (52 -> 56): 57 a/Pl
   }

   private void s(Object[] var1) {
      long var3 = (Long)var1[0];
      CJ2 var8 = (CJ2)var1[2];
      var3 = a ^ var3;
      b<"C">(this.W, (s3)var1[1], var8, (CJ2)var1[3], (Long)var1[4], -5177960416961785145L, var3);
      b<"C">(this.K, b<"C">(var8, -5178713362842272569L, var3), -5178748378273278615L, var3);
      b<"C">(this.K, this.W, 0, -5171898900789302341L, var3);
   }

   static {
      a();
      long var5 = a ^ 98946823115488L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[10];
      int var10 = 0;
      String var11 = "+ÚIq!¥<ÔM½Áè{´1ëàü\u0098nÎ\u0085C^\u001a\bFS\u009aRüËr{\bNîíð\u0014z\u0086ÏÃo\u0010R\u008c\u009fá\u009aúhöªí\u0004g9\u00180Ér\u0001";
      int var12 = "+ÚIq!¥<ÔM½Áè{´1ëàü\u0098nÎ\u0085C^\u001a\bFS\u009aRüËr{\bNîíð\u0014z\u0086ÏÃo\u0010R\u008c\u009fá\u009aúhöªí\u0004g9\u00180Ér\u0001"
         .length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var19 = var13;
         var10001 = var10++;
         long var24 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var15 = var24;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var31 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var9 >= var12) {
                     b = var13;
                     c = new ConcurrentHashMap();
                     j = a<"b">(12800, var5 ^ 5186116843976093935L);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -6538872870116418761L;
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
                     long var27 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var23 = -1;
                     f = var27;
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "Å ½¤}ec\u008a÷\u0001»\u0094.\u009f\u009fÎ";
                  var12 = "Å ½¤}ec\u008a÷\u0001»\u0094.\u009f\u009fÎ".length();
                  var9 = 0;
            }

            byte var22 = var9;
            var9 += 8;
            var14 = var11.substring(var22, var9).getBytes("ISO-8859-1");
            var19 = var13;
            var10001 = var10++;
            var24 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17145;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Fg", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Fg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      }

      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 12;
         case 1 -> 20;
         case 2 -> 7;
         case 3 -> 37;
         case 4 -> 9;
         case 5 -> 46;
         case 6 -> 10;
         case 7 -> 28;
         case 8 -> 18;
         case 9 -> 0;
         case 10 -> 16;
         case 11 -> 22;
         case 12 -> 50;
         case 13 -> 1;
         case 14 -> 55;
         case 15 -> 35;
         case 16 -> 43;
         case 17 -> 49;
         case 18 -> 56;
         case 19 -> 36;
         case 20 -> 11;
         case 21 -> 26;
         case 22 -> 15;
         case 23 -> 34;
         case 24 -> 51;
         case 25 -> 57;
         case 26 -> 44;
         case 27 -> 40;
         case 28 -> 33;
         case 29 -> 41;
         case 30 -> 29;
         case 31 -> 14;
         case 32 -> 61;
         case 33 -> 45;
         case 34 -> 59;
         case 35 -> 60;
         case 36 -> 39;
         case 37 -> 13;
         case 38 -> 5;
         case 39 -> 54;
         case 40 -> 58;
         case 41 -> 48;
         case 42 -> 17;
         case 43 -> 27;
         case 44 -> 53;
         case 45 -> 38;
         case 46 -> 3;
         case 47 -> 47;
         case 48 -> 31;
         case 49 -> 30;
         case 50 -> 21;
         case 51 -> 32;
         case 52 -> 19;
         case 53 -> 4;
         case 54 -> 63;
         case 55 -> 42;
         case 56 -> 25;
         case 57 -> 62;
         case 58 -> 23;
         case 59 -> 24;
         case 60 -> 2;
         case 61 -> 52;
         case 62 -> 8;
         default -> 6;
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

      n[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      l[0] = "&]\u000b\u0003";
      l[1] = "\u007f[YZ";
      l[2] = "p\u0010<g";
      l[3] = "\u00040en";
      l[4] = int.class;
      n[4] = "java/lang/Integer";
      l[5] = "GNS;x";
      l[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      l[7] = "\u000b0\u0017\u0014b\n~\u0010\u001c\u001bsE\u001f\u001e\u0017\u0010w\u001fk";
      l[8] = "3Xb\u001b";
      l[9] = long.class;
      n[9] = "java/lang/Long";
      l[10] = "^_,pw@+\u007f'\u007ff\u000fJq,tbU>";
      l[11] = ":7:\u0011%qO\u00171\u001e4>.\u0019:\u00150dZ";
      l[12] = void.class;
      n[12] = "java/lang/Void";
      l[13] = "$)\u0006\t";
      l[14] = "Ou;x<u:U0w-:[[;|)`/";
      l[15] = "\u00034~b>Bv\u0014um/\r\u0017\u001a~f+Wc";
      l[16] = "+\u00146E\u007fc^4=Jn,?:6AjvK";
      l[17] = " C\u0019\u0001s\u0015Uc\u0012\u000ebZ4m\u0019\u0005f\u0000@";
      l[18] = "l\\s\u0011ml\u0019|x\u001e|#xrs\u0015xy\f";
      l[19] = "bk]FYs\u0017KVIH<vE]BLf\u0002";
      l[20] = "\u0019\u0012+:\u0015\"l2 5\u0004m\r<+>\u00007y";
      l[21] = "D:\u000bKms1\u001a\u0000D|<P\u0014\u000bOxf$";
      l[22] = "k5LM{\u0010\u001e\u0015GBj_\u007f\u001bLIn\u0005\u000b";
      l[23] = "3\u0018l\u007f\u000b4F8gp\u001a{'6l{\u001e!S";
      l[24] = "&\"x\u000bx\u0014OU";
      l[25] = "\u000fp\"\u0002\t\u0016zP)\r\u0018Y\u001b^\"\u0006\u001c\u0003o";
      l[26] = "\u0002(?\u0019\u000b\u000bw\b4\u0016\u001aD\u0016\u0006?\u001d\u001e\u001eb";
      l[27] = "U]Xm";
      l[28] = "\u0001K5H";
      l[29] = "\u0005\u001f\u000e0";
      l[30] = "\u000e?<[L";
      l[31] = "f/,+\u00039\u0013\u000f'$\u0012vr\u0001,/\u0016,\u0006";
      l[32] = "E(S-\u0000W0\bX\"\u0011\u0018Q\u0006S)\u0015B%";
      l[33] = "PFhgnx%fch\u007f7Dhhc{m0";
      l[34] = "f)i\nm";
      l[35] = "EB\u0011\u0007\b";
      l[36] = "pXt\u0002";
      l[37] = "]Qf\u0005Ic(qm\nX,I\u007ff\u0001\\v=";
      l[38] = "@)dI\rM5\toF\u001c\u0002T\u0007dM\u0018X ";
      l[39] = "\u00035oP";
      l[40] = "%XWB\n\u0018Px\\M\u001bW1vWF\u001f\rE";
      l[41] = "pS\u001a<";
      l[42] = "\u0012x\u0014b";
      l[43] = "\u00194#L|m\u0012;2\u0003\u001dc\u001906Y";
      l[44] = ".h\b!IAdt\bb&\u0003\u00140\u0015lJ\u0018ub\bvF\u007f";
      l[45] = "o\u0006?\u0015s\u0000m\b6nkl.\\g\u0005/\u0007.\u0002m\u0016\u0016WkPd\u001e}\u001c?\u001c?n";
      l[46] = "\u007fsvN\n;=\u007ft\\m\u0018Ct1\u0001\u000f6(?eMTF";
      l[47] = "^-\u000f9e\u0006\\#\u0006Bij\u0019$Z|?\u0005\u0000$\rB}\u0004\bt\t-d\u0004_J";
      l[48] = "@G#_\t\u000fBI*$%c\u0001\u001d{OU\b\u0001Cq\\lS\u0006OcU\u0016\n\u0019[#$";
      l[49] = "@'6;L-Dyj;2o#+w-^pByj7R\u0017\u0013kd(CmJtph2";
      l[50] = "Ud3b9]\u0005&phCYl\"(hr]Rh4h12W&}k3Y\u001cr10C";
      l[51] = "^x_%]M\n|\u0001</^:x[oM^Q3\u000f#\u0016.";
      l[52] = "SP;ndoQ^2\u0015_\u0003\u0012\nc~8h\u0012Tim\u0001?UN|r|}YLn\u0015";
      l[53] = "\u001d/Q<vjMm\u00126\fZ$mEjhhC8\u001e5<\u0005";
      l[54] = "O/|\u001f}_M!udE3\u000eu$\u000f!X\u000e+.\u001c\u0018\u000f\t4)\u0003y]\u0014.%d";
      l[55] = "mMhr$u|\u001843\u001aT\u0015^<=j(vOia+";
      l[56] = "2\u0002]4>i>\u0000\u000f!\u0006cNC\u0003&w6)O\u0001tb";
      l[57] = "$IUeVm&G\\\u001eQ\u0001e\u0013\ru\njeM\u0007f3=bR\u0000yRo\u007fH\f\u001e";
      l[58] = "\u0012\f\u0007\u0002{\rF\bY\u001b\t\u001evQL\u0002g\u0003\u0018Y\u0003\u0015lnM\t\f\u001by\u0005\u0006]@@\t^\nXD\bs\u0007\u0015L\u0004y";
      l[59] = "\u0015tRiA\u007f\u0017z[\u0012}\u0013T.\ny\u001dxTp\u0000j$#S|\u0012c^zLhR\u0012";
      l[60] = "l\u0007`\r&,,\u0011n\u0016K\u001e]\u0018#\t l6\u0018}\u00033Um\u001fq\u0011:/4\u0000eQK";
      l[61] = "\b*)2N\u0012\u0019\u007fusp\u001cp9}}\u0000O\u0013((!A";
      l[62] = "0ZE<\u0012{2TLG:\u0017q\u0000\u001d,N|q^\u0017?w+vA\u0010 \u0016yk[\u001cG";
      l[63] = "n\u001a\u001dt\u0018Gl\u0014\u0014\u000f\u0019+/@EdD@/\u001eOw}\u001b(\u0012]~\u0007B7\u0006\u001d\u000f";
      l[64] = "\t\u0007XU\u0016DI\u0011VN{s8\u0018\u001bQ\u0010\u0004S\u0018E[\u0003=\u0003]\u0017R\u000bVH\t[\t{";
      l[65] = "*\u0019$\u0013o=(\u0017-hqQkC|\u00033:k\u001dv\u0010\nal\u0011d\u0019p8s\u0005$h";
      l[66] = "|@{iv\fe\u0011tn\u001d0\u0006UvbvMmU(het6R$zl\u000eoM0:\u001d";
      l[67] = "\u0016\u0007Sj\u000e1\u0014\tZ\u0011,]W]\u000bzR6W\u0003\u0001ikaP\u001c\u0006v\n3M\u0006\n\u0011";
      l[68] = "\u0017k\t`;hCoWyIWsk\r*+{\u0018 Yfp\u000bI4R*&5\u0003(RiI";
      l[69] = "\u001cmu?!D\\{{$LM-r6;'\u0004Frh14=\u00115r$+@S9p6L";
      l[70] = "Y4s\u0017\u0002#\u0013(sTmoc+k\u0016P \t,oJ\n\u001d";
      l[71] = "l\t\bPF\u0010,\u001f\u0006K+\u000f]\u0016KT@P6\u0016\u0015^Si2\u0016\u0007H\u0011\bc\u000f\u0014_+";
      l[72] = "HZSy\u001eo\nVQkybt\u0007Zv\u0002v\u0016\\P|\u0014\u0012";
      l[73] = "Bmj\u0016/9\u0002{d\rB*sr)\u0012)y\u0018rw\u0018:@O5m\r%=\r9o\u001fB";
      l[74] = "/b=\u0012ZGmn?\u0000=v\u0013b8\u0010Q]r0%\n]:";
      l[75] = "\\5Cx$\u000f\u0016)C;KXfm\u001e05V\u001b/\u00122'1";
      l[76] = "0m\u0007E\n*)a\u001bD: W~\u0011JJ{4oD\u0016\u000bEk:\u0003\u000b]8)6\u0001\u0019:yk\u007f\u0004\u0012G;g}\u0016u\u0004.jb\u0017\u0012Qu56zEF*.w\u0000\u001cY>n\u0006";
      l[77] = "\u0005Y&0\u007fNGU$\"\u0018U9Y#2tTX\u000b>(x3";
      l[78] = "\u001a\u0003l\u000egk\u0018\reu}\u0007[Y4\u001e;l[\u0007>\r\u0002;\\\u00189\u0012ciA\u00025u";
      l[79] = "4s11>Ete?*S|\u0005lr58\u0005nl,?+<5k -\"Flt4mS";
      l[80] = "/D\u0019$\u000f~+\u001aE$q\rLHX2\u001d#-\u001aE(\u0011D";
      l[81] = "~g^.e[ gVlYB@iY+=U'<\u0002ti8";
      l[82] = "J\u0015\u0012\u001fR\u001b\u0014\u0015\u001a]n\tt\u001e@\u0016\f\b\u001fU\u0014ZWxO\u001bOE\u001e\u0013\u0004O\u0003\u001en";
      l[83] = "zM\u007f=cj}I#g^p\u0001Hrc/8fDp1:\u0000=H3l9aoU)`^0}[6q$ibOv\u0000";
      l[84] = "\u0011CM5Q{A\u0001\u000e?+T(\u0003N\"GsIQS8K\u0014";
      l[85] = "\u000f\u001ceP\rB\r\u0012l+*.NF=@QEN\u00187Sh\u0015\u000bJ>[\u0003^_\u0006e+";
      l[86] = "\u00188\u001cg/?Hz_mU\u0001!\u007f]=7 J4\tqlP\u001d8\u001f`21O%\u0005lU";
      l[87] = ".\f8e\b[l\u0000:wol\u0012\f=g\u0003As^ }\u000f&";
      l[88] = "\u0005\rc\u00049\u0007[\rkF\u0005.;\u00061\rg\u0014PMeA<d\u0007\u0001vBb\u0019E\rtP\u0005";
      l[89] = "\"\u0002\u000fMH]v\u0006QT:GF\u0003QW\u000bQxIMWH>vEZOKD/ZN\u000f:";
      l[90] = "\u000b\u0013>\u001a\"AI\u001f<\bEe7\u0015#\u0005tS\t_?\u00057<";
      l[91] = "\u000b^\u001btNcU^\u00136r|5UI}\u0010p^\u001e\u001d1K\u0000";
      l[92] = "g\u0007b\u001dX\u00007E!\u0017\"\u0000^@#G@\u001f5\u000bw\u000b\u001bob\u0007a\u001aE\u000e0\u001a{\u0016\"";
      l[93] = "T'\\\u001d-y\u00141R\u0006@{e8\u001f\u0019+9\u000e8A\u00138\u0000^}\u0013\u001a0k\u0015)_A@";
      l[94] = "]\u0005g)O\u007f_\u000bnRg\u0013\u001c_?9\u0013x\u001c\u00015**#\u001b\r'#Pz\u0004\u0019gR";
      l[95] = "B\u0004\u0015XrB\u0019\u000e\u001fN\u0016\u007f#\u0015\u0014RmDAN\u001eX{";
      l[96] = "d\\\u000bsl5&P\ta\u000b\"X\\\u000eqg/9\u000e\u0013kkH";
      l[97] = "\u0001\u000fQJ`|^\u0017TS\u0002ccIPR3k]\u0003LRp\u0004S\u000f[Js~\n\u0010O\n\u0002";
      l[98] = "\nB@\u00182j@^@[]\r0\u001cEHl;\u000eVYH/T";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4], false, Fg.class.getClassLoader());
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = n[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            l[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  l[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(3034955648119702L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = n[var4];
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
            l[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(3034955648119702L, 0L);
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
                  l[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(3034955648119702L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'h' && var8 != 250 && var8 != 235 && var8 != 209) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'F') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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
         throw new RuntimeException("a/Fg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
