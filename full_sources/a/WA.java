package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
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

public class WA {
   private final OB e;
   private final @Nullable WA u;
   private final int M;
   private final List<Object> j = new ArrayList<>();
   private boolean L;
   private boolean t;
   private int Y;
   private static final long a = odd.dT(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[88];
   private static final String[] k = new String[88];

   private WA(OB var1, @Nullable WA var2, int var3) {
      this.e = var1;
      this.u = var2;
      this.M = var3;
   }

   static WA N(Object[] var0) {
      long var1 = (Long)var0[0];
      OB var3 = (OB)var0[1];
      var1 = a ^ var1;
      return new WA(var3, null, c<"È">(var3, 4466562042679775315L, var1));
   }

   OB n(Object[] var1) {
      return this.e;
   }

   boolean N(Object[] var1) {
      return this.L;
   }

   boolean l(Object[] param1) {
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
      // 0c: getstatic a/WA.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -7188131744276875074
      // 15: lload 2
      // 16: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: getfield a/WA.L Z
      // 21: aload 4
      // 23: ifnonnull 5d
      // 26: ifne 5c
      // 29: goto 36
      // 2c: ldc2_w -7195478533325824772
      // 2f: lload 2
      // 30: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/WA.t Z
      // 3a: aload 4
      // 3c: ifnonnull 5d
      // 3f: goto 4c
      // 42: ldc2_w -7195478533325824772
      // 45: lload 2
      // 46: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: ifeq 60
      // 4f: goto 5c
      // 52: ldc2_w -7195478533325824772
      // 55: lload 2
      // 56: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: bipush 1
      // 5d: goto 61
      // 60: bipush 0
      // 61: ireturn
      // try (16 -> 21): 22 java/lang/IllegalArgumentException
      // try (20 -> 30): 31 java/lang/IllegalArgumentException
      // try (26 -> 36): 37 java/lang/IllegalArgumentException
   }

   boolean t(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 3
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: dup
      // 16: bipush 1
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 4
      // 20: pop
      // 21: iload 3
      // 22: i2l
      // 23: bipush 48
      // 25: lshl
      // 26: iload 4
      // 28: i2l
      // 29: bipush 48
      // 2b: lshl
      // 2c: bipush 16
      // 2e: lushr
      // 2f: lor
      // 30: iload 2
      // 31: i2l
      // 32: bipush 32
      // 34: lshl
      // 35: bipush 32
      // 37: lushr
      // 38: lor
      // 39: getstatic a/WA.a J
      // 3c: lxor
      // 3d: lstore 5
      // 3f: ldc2_w -443935246526472874
      // 42: lload 5
      // 44: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: aload 0
      // 4a: astore 8
      // 4c: astore 7
      // 4e: aload 8
      // 50: ifnull cb
      // 53: aload 8
      // 55: getfield a/WA.L Z
      // 58: aload 7
      // 5a: iload 4
      // 5c: ifle 64
      // 5f: ifnonnull d0
      // 62: aload 7
      // 64: ifnonnull be
      // 67: goto 75
      // 6a: ldc2_w -446712778782983916
      // 6d: lload 5
      // 6f: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: ifne af
      // 78: goto 86
      // 7b: ldc2_w -446712778782983916
      // 7e: lload 5
      // 80: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 8
      // 88: aload 7
      // 8a: ifnonnull c4
      // 8d: goto 9b
      // 90: ldc2_w -446712778782983916
      // 93: lload 5
      // 95: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: getfield a/WA.t Z
      // 9e: ifeq bf
      // a1: goto af
      // a4: ldc2_w -446712778782983916
      // a7: lload 5
      // a9: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: bipush 0
      // b0: goto be
      // b3: ldc2_w -446712778782983916
      // b6: lload 5
      // b8: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: ireturn
      // bf: aload 8
      // c1: getfield a/WA.u La/WA;
      // c4: astore 8
      // c6: aload 7
      // c8: ifnull 4e
      // cb: iload 3
      // cc: iflt 53
      // cf: bipush 1
      // d0: ireturn
      // try (49 -> 57): 58 java/lang/IllegalArgumentException
      // try (55 -> 63): 64 java/lang/IllegalArgumentException
      // try (62 -> 71): 72 java/lang/IllegalArgumentException
      // try (68 -> 78): 79 java/lang/IllegalArgumentException
      // try (76 -> 84): 85 java/lang/IllegalArgumentException
   }

   void I(Object[] param1) {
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
      // 004: checkcast a/OB
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/WA.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 85703217591152
      // 01e: lxor
      // 01f: lstore 5
      // 021: dup2
      // 022: ldc2_w 24113281235522
      // 025: lxor
      // 026: lstore 7
      // 028: dup2
      // 029: ldc2_w 85344409532425
      // 02c: lxor
      // 02d: dup2
      // 02e: bipush 48
      // 030: lushr
      // 031: l2i
      // 032: istore 9
      // 034: dup2
      // 035: bipush 16
      // 037: lshl
      // 038: bipush 48
      // 03a: lushr
      // 03b: l2i
      // 03c: istore 10
      // 03e: dup2
      // 03f: bipush 32
      // 041: lshl
      // 042: bipush 32
      // 044: lushr
      // 045: l2i
      // 046: istore 11
      // 048: pop2
      // 049: dup2
      // 04a: ldc2_w 12273055931848
      // 04d: lxor
      // 04e: lstore 12
      // 050: dup2
      // 051: ldc2_w 30385215934825
      // 054: lxor
      // 055: lstore 14
      // 057: pop2
      // 058: ldc2_w 6879436584845196280
      // 05b: lload 3
      // 05c: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: astore 16
      // 063: aload 0
      // 064: iload 9
      // 066: i2c
      // 067: iload 10
      // 069: i2s
      // 06a: iload 11
      // 06c: bipush 3
      // 06d: anewarray 4
      // 070: dup_x1
      // 071: swap
      // 072: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 075: bipush 2
      // 076: swap
      // 077: aastore
      // 078: dup_x1
      // 079: swap
      // 07a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07d: bipush 1
      // 07e: swap
      // 07f: aastore
      // 080: dup_x1
      // 081: swap
      // 082: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 085: bipush 0
      // 086: swap
      // 087: aastore
      // 088: ldc2_w 6872776293508175518
      // 08b: lload 3
      // 08c: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: aload 16
      // 093: ifnonnull 111
      // 096: ifne 0fb
      // 099: goto 0a6
      // 09c: ldc2_w 6873211042408079290
      // 09f: lload 3
      // 0a0: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: getfield a/WA.j Ljava/util/List;
      // 0aa: aload 2
      // 0ab: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0b0: pop
      // 0b1: aload 0
      // 0b2: lload 7
      // 0b4: aload 2
      // 0b5: bipush 2
      // 0b6: anewarray 4
      // 0b9: dup_x1
      // 0ba: swap
      // 0bb: bipush 1
      // 0bc: swap
      // 0bd: aastore
      // 0be: dup_x2
      // 0bf: dup_x2
      // 0c0: pop
      // 0c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c4: bipush 0
      // 0c5: swap
      // 0c6: aastore
      // 0c7: ldc2_w 6874334701859866339
      // 0ca: lload 3
      // 0cb: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: lload 12
      // 0d2: bipush 2
      // 0d3: anewarray 4
      // 0d6: dup_x2
      // 0d7: dup_x2
      // 0d8: pop
      // 0d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dc: bipush 1
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e4: bipush 0
      // 0e5: swap
      // 0e6: aastore
      // 0e7: ldc2_w 6879509192576892247
      // 0ea: lload 3
      // 0eb: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: return
      // 0f1: ldc2_w 6873211042408079290
      // 0f4: lload 3
      // 0f5: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 2
      // 0fc: aload 16
      // 0fe: ifnonnull 145
      // 101: instanceof a/IA
      // 104: goto 111
      // 107: ldc2_w 6873211042408079290
      // 10a: lload 3
      // 10b: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: ifeq 134
      // 114: aload 2
      // 115: checkcast a/IA
      // 118: astore 17
      // 11a: lconst_1
      // 11b: lload 3
      // 11c: lcmp
      // 11d: ifge 1cc
      // 120: aload 16
      // 122: aload 0
      // 123: getfield a/WA.e La/OB;
      // 126: aload 17
      // 128: ldc2_w 6874437098854192734
      // 12b: lload 3
      // 12c: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ifnull 182
      // 134: aload 0
      // 135: getfield a/WA.e La/OB;
      // 138: goto 145
      // 13b: ldc2_w 6873211042408079290
      // 13e: lload 3
      // 13f: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: aload 0
      // 146: lload 5
      // 148: bipush 1
      // 149: anewarray 4
      // 14c: dup_x2
      // 14d: dup_x2
      // 14e: pop
      // 14f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 152: bipush 0
      // 153: swap
      // 154: aastore
      // 155: ldc2_w 6874468620983099666
      // 158: lload 3
      // 159: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: aload 0
      // 15f: lload 14
      // 161: bipush 1
      // 162: anewarray 4
      // 165: dup_x2
      // 166: dup_x2
      // 167: pop
      // 168: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16b: bipush 0
      // 16c: swap
      // 16d: aastore
      // 16e: ldc2_w 6880398145402809372
      // 171: lload 3
      // 172: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: iadd
      // 178: aload 2
      // 179: ldc2_w 6872501892028214625
      // 17c: lload 3
      // 17d: invokedynamic È (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: aload 0
      // 183: getfield a/WA.j Ljava/util/List;
      // 186: aload 2
      // 187: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 18c: pop
      // 18d: aload 0
      // 18e: lload 7
      // 190: aload 2
      // 191: bipush 2
      // 192: anewarray 4
      // 195: dup_x1
      // 196: swap
      // 197: bipush 1
      // 198: swap
      // 199: aastore
      // 19a: dup_x2
      // 19b: dup_x2
      // 19c: pop
      // 19d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a0: bipush 0
      // 1a1: swap
      // 1a2: aastore
      // 1a3: ldc2_w 6874334701859866339
      // 1a6: lload 3
      // 1a7: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: lload 12
      // 1ae: bipush 2
      // 1af: anewarray 4
      // 1b2: dup_x2
      // 1b3: dup_x2
      // 1b4: pop
      // 1b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b8: bipush 1
      // 1b9: swap
      // 1ba: aastore
      // 1bb: dup_x1
      // 1bc: swap
      // 1bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c0: bipush 0
      // 1c1: swap
      // 1c2: aastore
      // 1c3: ldc2_w 6879509192576892247
      // 1c6: lload 3
      // 1c7: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: return
      // try (62 -> 94): 95 java/lang/IllegalArgumentException
      // try (93 -> 144): 144 java/lang/IllegalArgumentException
      // try (148 -> 152): 153 java/lang/IllegalArgumentException
      // try (165 -> 175): 176 java/lang/IllegalArgumentException
   }

   void m(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast a/OB
      // 01c: astore 3
      // 01d: pop
      // 01e: getstatic a/WA.a J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: lload 4
      // 028: dup2
      // 029: ldc2_w 34441431267221
      // 02c: lxor
      // 02d: lstore 6
      // 02f: dup2
      // 030: ldc2_w 78405150080679
      // 033: lxor
      // 034: lstore 8
      // 036: dup2
      // 037: ldc2_w 34358054829292
      // 03a: lxor
      // 03b: dup2
      // 03c: bipush 48
      // 03e: lushr
      // 03f: l2i
      // 040: istore 10
      // 042: dup2
      // 043: bipush 16
      // 045: lshl
      // 046: bipush 48
      // 048: lushr
      // 049: l2i
      // 04a: istore 11
      // 04c: dup2
      // 04d: bipush 32
      // 04f: lshl
      // 050: bipush 32
      // 052: lushr
      // 053: l2i
      // 054: istore 12
      // 056: pop2
      // 057: dup2
      // 058: ldc2_w 119304490832008
      // 05b: lxor
      // 05c: lstore 13
      // 05e: dup2
      // 05f: ldc2_w 98444336306477
      // 062: lxor
      // 063: lstore 15
      // 065: dup2
      // 066: ldc2_w 113392817969730
      // 069: lxor
      // 06a: lstore 17
      // 06c: pop2
      // 06d: ldc2_w -2621665074169266403
      // 070: lload 4
      // 072: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: astore 19
      // 079: iload 2
      // 07a: aload 19
      // 07c: ifnonnull 110
      // 07f: aload 0
      // 080: getfield a/WA.j Ljava/util/List;
      // 083: invokeinterface java/util/List.size ()I 1
      // 088: if_icmpne 0c5
      // 08b: goto 099
      // 08e: ldc2_w -2627885946349610145
      // 091: lload 4
      // 093: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 0
      // 09a: lload 17
      // 09c: aload 3
      // 09d: bipush 2
      // 09e: anewarray 4
      // 0a1: dup_x1
      // 0a2: swap
      // 0a3: bipush 1
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 0
      // 0ad: swap
      // 0ae: aastore
      // 0af: ldc2_w -2622589512188240225
      // 0b2: lload 4
      // 0b4: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: return
      // 0ba: ldc2_w -2627885946349610145
      // 0bd: lload 4
      // 0bf: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 0
      // 0c6: aload 19
      // 0c8: lload 4
      // 0ca: ldc2_w -6882009828986964134
      // 0cd: lcmp
      // 0ce: ifle 1fa
      // 0d1: ifnonnull 1c4
      // 0d4: iload 10
      // 0d6: i2c
      // 0d7: iload 11
      // 0d9: i2s
      // 0da: iload 12
      // 0dc: bipush 3
      // 0dd: anewarray 4
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e5: bipush 2
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x1
      // 0e9: swap
      // 0ea: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ed: bipush 1
      // 0ee: swap
      // 0ef: aastore
      // 0f0: dup_x1
      // 0f1: swap
      // 0f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f5: bipush 0
      // 0f6: swap
      // 0f7: aastore
      // 0f8: ldc2_w -2628885017445117317
      // 0fb: lload 4
      // 0fd: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: goto 110
      // 105: ldc2_w -2627885946349610145
      // 108: lload 4
      // 10a: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: ifeq 1b8
      // 113: aload 3
      // 114: aload 19
      // 116: ifnonnull 16f
      // 119: goto 127
      // 11c: ldc2_w -2627885946349610145
      // 11f: lload 4
      // 121: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: instanceof a/IA
      // 12a: ifeq 15d
      // 12d: goto 13b
      // 130: ldc2_w -2627885946349610145
      // 133: lload 4
      // 135: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 3
      // 13c: checkcast a/IA
      // 13f: astore 20
      // 141: lload 4
      // 143: lconst_1
      // 144: lcmp
      // 145: ifle 1c3
      // 148: aload 19
      // 14a: aload 0
      // 14b: getfield a/WA.e La/OB;
      // 14e: aload 20
      // 150: ldc2_w -2629052427224411461
      // 153: lload 4
      // 155: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ifnull 1b8
      // 15d: aload 0
      // 15e: getfield a/WA.e La/OB;
      // 161: goto 16f
      // 164: ldc2_w -2627885946349610145
      // 167: lload 4
      // 169: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: aload 0
      // 170: lload 6
      // 172: bipush 1
      // 173: anewarray 4
      // 176: dup_x2
      // 177: dup_x2
      // 178: pop
      // 179: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17c: bipush 0
      // 17d: swap
      // 17e: aastore
      // 17f: ldc2_w -2629444225106319881
      // 182: lload 4
      // 184: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: aload 0
      // 18a: lload 13
      // 18c: iload 2
      // 18d: bipush 2
      // 18e: anewarray 4
      // 191: dup_x1
      // 192: swap
      // 193: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 196: bipush 1
      // 197: swap
      // 198: aastore
      // 199: dup_x2
      // 19a: dup_x2
      // 19b: pop
      // 19c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19f: bipush 0
      // 1a0: swap
      // 1a1: aastore
      // 1a2: ldc2_w -2629343506604223673
      // 1a5: lload 4
      // 1a7: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: iadd
      // 1ad: aload 3
      // 1ae: ldc2_w -2628595102651831932
      // 1b1: lload 4
      // 1b3: invokedynamic È (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: aload 0
      // 1b9: getfield a/WA.j Ljava/util/List;
      // 1bc: iload 2
      // 1bd: aload 3
      // 1be: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // 1c3: aload 0
      // 1c4: lload 8
      // 1c6: aload 3
      // 1c7: bipush 2
      // 1c8: anewarray 4
      // 1cb: dup_x1
      // 1cc: swap
      // 1cd: bipush 1
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x2
      // 1d1: dup_x2
      // 1d2: pop
      // 1d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d6: bipush 0
      // 1d7: swap
      // 1d8: aastore
      // 1d9: ldc2_w -2629019867739717114
      // 1dc: lload 4
      // 1de: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: lload 15
      // 1e5: bipush 2
      // 1e6: anewarray 4
      // 1e9: dup_x2
      // 1ea: dup_x2
      // 1eb: pop
      // 1ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ef: bipush 1
      // 1f0: swap
      // 1f1: aastore
      // 1f2: dup_x1
      // 1f3: swap
      // 1f4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f7: bipush 0
      // 1f8: swap
      // 1f9: aastore
      // 1fa: ldc2_w -2621728817155802702
      // 1fd: lload 4
      // 1ff: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: return
      // try (72 -> 79): 80 java/lang/IllegalArgumentException
      // try (75 -> 105): 105 java/lang/IllegalArgumentException
      // try (109 -> 144): 145 java/lang/IllegalArgumentException
      // try (149 -> 153): 154 java/lang/IllegalArgumentException
      // try (150 -> 160): 161 java/lang/IllegalArgumentException
      // try (172 -> 182): 183 java/lang/IllegalArgumentException
   }

   void b(Object[] param1) {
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
      // 004: astore 2
      // 005: dup
      // 006: bipush 0
      // 007: aaload
      // 008: checkcast java/lang/Long
      // 00b: invokevirtual java/lang/Long.longValue ()J
      // 00e: lstore 4
      // 010: dup
      // 011: bipush 2
      // 012: aaload
      // 013: checkcast java/lang/Integer
      // 016: invokevirtual java/lang/Integer.intValue ()I
      // 019: istore 3
      // 01a: pop
      // 01b: getstatic a/WA.a J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w 32513590154591
      // 029: lxor
      // 02a: lstore 6
      // 02c: dup2
      // 02d: ldc2_w 103842442297829
      // 030: lxor
      // 031: lstore 8
      // 033: dup2
      // 034: ldc2_w 7068068743383
      // 037: lxor
      // 038: lstore 10
      // 03a: dup2
      // 03b: ldc2_w 103479402252956
      // 03e: lxor
      // 03f: dup2
      // 040: bipush 48
      // 042: lushr
      // 043: l2i
      // 044: istore 12
      // 046: dup2
      // 047: bipush 16
      // 049: lshl
      // 04a: bipush 48
      // 04c: lushr
      // 04d: l2i
      // 04e: istore 13
      // 050: dup2
      // 051: bipush 32
      // 053: lshl
      // 054: bipush 32
      // 056: lushr
      // 057: l2i
      // 058: istore 14
      // 05a: pop2
      // 05b: dup2
      // 05c: ldc2_w 50178294785784
      // 05f: lxor
      // 060: lstore 15
      // 062: pop2
      // 063: ldc2_w -5913867721678534291
      // 066: lload 4
      // 068: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: aload 0
      // 06e: aload 2
      // 06f: lload 6
      // 071: bipush 2
      // 072: anewarray 4
      // 075: dup_x2
      // 076: dup_x2
      // 077: pop
      // 078: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07b: bipush 1
      // 07c: swap
      // 07d: aastore
      // 07e: dup_x1
      // 07f: swap
      // 080: bipush 0
      // 081: swap
      // 082: aastore
      // 083: ldc2_w -5915113234257553097
      // 086: lload 4
      // 088: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: istore 18
      // 08f: astore 17
      // 091: iload 18
      // 093: iload 3
      // 094: swap
      // 095: dup_x1
      // 096: istore 23
      // 098: aload 17
      // 09a: ifnonnull 0eb
      // 09d: if_icmpne 0cd
      // 0a0: goto 0ae
      // 0a3: ldc2_w -5911081691309183697
      // 0a6: lload 4
      // 0a8: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: iload 23
      // 0b0: sipush 9838
      // 0b3: ldc2_w 5508777643946680722
      // 0b6: lload 4
      // 0b8: lconst_0
      // 0b9: lload 4
      // 0bb: lcmp
      // 0bc: ifge 0d7
      // 0bf: lxor
      // 0c0: invokedynamic l (IJ)I bsm=a/WA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ixor
      // 0c6: istore 24
      // 0c8: aload 17
      // 0ca: ifnull 344
      // 0cd: iload 23
      // 0cf: sipush 16534
      // 0d2: ldc2_w 4746528688442623853
      // 0d5: lload 4
      // 0d7: lxor
      // 0d8: invokedynamic l (IJ)I bsm=a/WA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: goto 0eb
      // 0e0: ldc2_w -5911081691309183697
      // 0e3: lload 4
      // 0e5: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: ixor
      // 0ec: istore 24
      // 0ee: ldc2_w -2778813607970098460
      // 0f1: lload 4
      // 0f3: lcmp
      // 0f4: ifge 0fc
      // 0f7: aload 17
      // 0f9: ifnull 344
      // 0fc: return
      // 0fd: ldc2_w -5911081691309183697
      // 100: lload 4
      // 102: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 0
      // 109: iload 12
      // 10b: i2c
      // 10c: iload 13
      // 10e: i2s
      // 10f: iload 14
      // 111: bipush 3
      // 112: anewarray 4
      // 115: dup_x1
      // 116: swap
      // 117: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11a: bipush 2
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x1
      // 11e: swap
      // 11f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 122: bipush 1
      // 123: swap
      // 124: aastore
      // 125: dup_x1
      // 126: swap
      // 127: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12a: bipush 0
      // 12b: swap
      // 12c: aastore
      // 12d: ldc2_w -5912080465045347317
      // 130: lload 4
      // 132: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: lconst_0
      // 138: lload 4
      // 13a: lcmp
      // 13b: ifge 18e
      // 13e: dup
      // 13f: aload 17
      // 141: ifnonnull 18d
      // 144: istore 23
      // 146: lload 4
      // 148: lconst_1
      // 149: lcmp
      // 14a: ifle 171
      // 14d: ifeq 16f
      // 150: iload 23
      // 152: sipush 14125
      // 155: ldc2_w 5546644576989130967
      // 158: lload 4
      // 15a: lxor
      // 15b: lload 4
      // 15d: lconst_0
      // 15e: lcmp
      // 15f: iflt 352
      // 162: invokedynamic l (IJ)I bsm=a/WA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ixor
      // 168: istore 24
      // 16a: aload 17
      // 16c: ifnull 344
      // 16f: iload 23
      // 171: sipush 8599
      // 174: ldc2_w 3475937448653465194
      // 177: lload 4
      // 179: lxor
      // 17a: invokedynamic l (IJ)I bsm=a/WA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: goto 18d
      // 182: ldc2_w -5911081691309183697
      // 185: lload 4
      // 187: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: ixor
      // 18e: istore 24
      // 190: aload 17
      // 192: ifnull 344
      // 195: lload 10
      // 197: aload 2
      // 198: bipush 2
      // 199: anewarray 4
      // 19c: dup_x1
      // 19d: swap
      // 19e: bipush 1
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x2
      // 1a2: dup_x2
      // 1a3: pop
      // 1a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a7: bipush 0
      // 1a8: swap
      // 1a9: aastore
      // 1aa: ldc2_w -5912213116320844682
      // 1ad: lload 4
      // 1af: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: istore 19
      // 1b6: aload 0
      // 1b7: lload 8
      // 1b9: bipush 1
      // 1ba: anewarray 4
      // 1bd: dup_x2
      // 1be: dup_x2
      // 1bf: pop
      // 1c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: ldc2_w -5912637753460157561
      // 1c9: lload 4
      // 1cb: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: aload 0
      // 1d1: lload 15
      // 1d3: iload 18
      // 1d5: bipush 2
      // 1d6: anewarray 4
      // 1d9: dup_x1
      // 1da: swap
      // 1db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1de: bipush 1
      // 1df: swap
      // 1e0: aastore
      // 1e1: dup_x2
      // 1e2: dup_x2
      // 1e3: pop
      // 1e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e7: bipush 0
      // 1e8: swap
      // 1e9: aastore
      // 1ea: ldc2_w -5912396040698043081
      // 1ed: lload 4
      // 1ef: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: iadd
      // 1f5: istore 20
      // 1f7: aload 0
      // 1f8: lload 8
      // 1fa: bipush 1
      // 1fb: anewarray 4
      // 1fe: dup_x2
      // 1ff: dup_x2
      // 200: pop
      // 201: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 204: bipush 0
      // 205: swap
      // 206: aastore
      // 207: ldc2_w -5912637753460157561
      // 20a: lload 4
      // 20c: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: aload 0
      // 212: iload 18
      // 214: aload 17
      // 216: ifnonnull 23c
      // 219: iload 3
      // 21a: if_icmpge 23f
      // 21d: goto 22b
      // 220: ldc2_w -5911081691309183697
      // 223: lload 4
      // 225: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: athrow
      // 22b: iload 3
      // 22c: bipush 1
      // 22d: iadd
      // 22e: goto 23c
      // 231: ldc2_w -5911081691309183697
      // 234: lload 4
      // 236: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: athrow
      // 23c: goto 240
      // 23f: iload 3
      // 240: lload 15
      // 242: dup2_x1
      // 243: pop2
      // 244: bipush 2
      // 245: anewarray 4
      // 248: dup_x1
      // 249: swap
      // 24a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24d: bipush 1
      // 24e: swap
      // 24f: aastore
      // 250: dup_x2
      // 251: dup_x2
      // 252: pop
      // 253: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 256: bipush 0
      // 257: swap
      // 258: aastore
      // 259: ldc2_w -5912396040698043081
      // 25c: lload 4
      // 25e: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: iadd
      // 264: istore 21
      // 266: iload 18
      // 268: aload 17
      // 26a: ifnonnull 2e4
      // 26d: iload 3
      // 26e: if_icmpge 2d5
      // 271: goto 27f
      // 274: ldc2_w -5911081691309183697
      // 277: lload 4
      // 279: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: athrow
      // 27f: iload 21
      // 281: iload 19
      // 283: isub
      // 284: istore 21
      // 286: bipush 0
      // 287: istore 22
      // 289: iload 22
      // 28b: iload 19
      // 28d: if_icmpge 2d0
      // 290: aload 0
      // 291: getfield a/WA.e La/OB;
      // 294: iload 20
      // 296: iload 21
      // 298: iload 19
      // 29a: iadd
      // 29b: bipush 1
      // 29c: isub
      // 29d: ldc2_w -5914969640297238149
      // 2a0: lload 4
      // 2a2: invokedynamic È (Ljava/lang/Object;IIJJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: lload 4
      // 2a9: lconst_0
      // 2aa: lcmp
      // 2ab: ifle 2b6
      // 2ae: aload 17
      // 2b0: ifnonnull 343
      // 2b3: iinc 22 1
      // 2b6: aload 17
      // 2b8: ifnull 289
      // 2bb: lload 4
      // 2bd: lconst_1
      // 2be: lcmp
      // 2bf: iflt 2a7
      // 2c2: goto 2d0
      // 2c5: ldc2_w -5911081691309183697
      // 2c8: lload 4
      // 2ca: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: athrow
      // 2d0: aload 17
      // 2d2: ifnull 32e
      // 2d5: bipush 0
      // 2d6: goto 2e4
      // 2d9: ldc2_w -5911081691309183697
      // 2dc: lload 4
      // 2de: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: athrow
      // 2e4: istore 22
      // 2e6: iload 22
      // 2e8: iload 19
      // 2ea: if_icmpge 32e
      // 2ed: aload 17
      // 2ef: lconst_1
      // 2f0: lload 4
      // 2f2: lcmp
      // 2f3: ifge 316
      // 2f6: ifnonnull 343
      // 2f9: aload 0
      // 2fa: getfield a/WA.e La/OB;
      // 2fd: iload 20
      // 2ff: iload 22
      // 301: iadd
      // 302: iload 21
      // 304: iload 22
      // 306: iadd
      // 307: ldc2_w -5914969640297238149
      // 30a: lload 4
      // 30c: invokedynamic È (Ljava/lang/Object;IIJJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: aload 17
      // 313: iinc 22 1
      // 316: ifnull 2e6
      // 319: lconst_0
      // 31a: lload 4
      // 31c: lcmp
      // 31d: ifgt 2ed
      // 320: goto 32e
      // 323: ldc2_w -5911081691309183697
      // 326: lload 4
      // 328: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: athrow
      // 32e: aload 0
      // 32f: getfield a/WA.j Ljava/util/List;
      // 332: iload 3
      // 333: aload 0
      // 334: getfield a/WA.j Ljava/util/List;
      // 337: iload 18
      // 339: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 33e: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // 343: return
      // 344: iload 24
      // 346: iload 23
      // 348: ixor
      // 349: sipush 16534
      // 34c: ldc2_w 4746528688442623853
      // 34f: lload 4
      // 351: lxor
      // 352: invokedynamic l (IJ)I bsm=a/WA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: ixor
      // 358: tableswitch 32 0 3 -592 -604 -42 -451
      // 378: aconst_null
      // 379: athrow
      // try (93 -> 96): 97 java/lang/IllegalArgumentException
      // try (113 -> 121): 122 java/lang/IllegalArgumentException
      // try (132 -> 135): 135 java/lang/IllegalArgumentException
      // try (193 -> 201): 202 java/lang/IllegalArgumentException
      // try (267 -> 287): 288 java/lang/IllegalArgumentException
      // try (285 -> 295): 296 java/lang/IllegalArgumentException
      // try (325 -> 330): 331 java/lang/IllegalArgumentException
      // try (344 -> 364): 369 java/lang/IllegalArgumentException
      // try (373 -> 376): 377 java/lang/IllegalArgumentException
      // try (385 -> 405): 410 java/lang/IllegalArgumentException
   }

   int f(Object[] var1) {
      return this.j.size();
   }

   Object v(Object[] var1) {
      return this.j.getFirst();
   }

   OB o(Object[] param1) {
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
      // 0c: getstatic a/WA.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6672320619176146968
      // 15: lload 2
      // 16: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: getstatic a/WA.q Z
      // 20: aload 4
      // 22: ifnonnull 63
      // 25: ifne d0
      // 28: goto 35
      // 2b: ldc2_w 6666170114951519322
      // 2e: lload 2
      // 2f: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: lload 2
      // 37: lconst_0
      // 38: lcmp
      // 39: ifle 8f
      // 3c: getfield a/WA.j Ljava/util/List;
      // 3f: aload 4
      // 41: ifnonnull 8f
      // 44: goto 51
      // 47: ldc2_w 6666170114951519322
      // 4a: lload 2
      // 4b: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: invokeinterface java/util/List.size ()I 1
      // 56: goto 63
      // 59: ldc2_w 6666170114951519322
      // 5c: lload 2
      // 5d: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: bipush 1
      // 64: if_icmpne 95
      // 67: aload 0
      // 68: getfield a/WA.j Ljava/util/List;
      // 6b: aload 4
      // 6d: ifnonnull d9
      // 70: goto 7d
      // 73: ldc2_w 6666170114951519322
      // 76: lload 2
      // 77: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 82: goto 8f
      // 85: ldc2_w 6666170114951519322
      // 88: lload 2
      // 89: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: instanceof a/OB
      // 92: ifne d0
      // 95: new java/lang/AssertionError
      // 98: dup
      // 99: aload 0
      // 9a: getfield a/WA.j Ljava/util/List;
      // 9d: invokeinterface java/util/List.size ()I 1
      // a2: sipush 2976
      // a5: ldc2_w 3997454552458108012
      // a8: lload 2
      // a9: lxor
      // aa: invokedynamic e (IJ)Ljava/lang/String; bsm=a/WA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: swap
      // b0: sipush 32230
      // b3: ldc2_w 5033871466248956460
      // b6: lload 2
      // b7: lxor
      // b8: invokedynamic e (IJ)Ljava/lang/String; bsm=a/WA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // c2: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // c5: athrow
      // c6: ldc2_w 6666170114951519322
      // c9: lload 2
      // ca: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: athrow
      // d0: aload 0
      // d1: getfield a/WA.j Ljava/util/List;
      // d4: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // d9: checkcast a/OB
      // dc: areturn
      // try (16 -> 20): 21 java/lang/IllegalArgumentException
      // try (19 -> 33): 34 java/lang/IllegalArgumentException
      // try (25 -> 39): 40 java/lang/IllegalArgumentException
      // try (44 -> 50): 51 java/lang/IllegalArgumentException
      // try (46 -> 56): 57 java/lang/IllegalArgumentException
      // try (61 -> 82): 82 java/lang/IllegalArgumentException
   }

   WA j(Object[] var1) {
      WA var2 = new WA(this.e, this, 0);
      this.j.add(var2);
      return var2;
   }

   WA f(Object[] var1) {
      WA var3 = new WA(this.e, this, 0);
      this.j.add((Integer)var1[0], var3);
      return var3;
   }

   void t(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/WA
      // 011: astore 5
      // 013: pop
      // 014: getstatic a/WA.a J
      // 017: lload 3
      // 018: lxor
      // 019: lstore 3
      // 01a: lload 3
      // 01b: dup2
      // 01c: ldc2_w 105979480447361
      // 01f: lxor
      // 020: lstore 6
      // 022: dup2
      // 023: ldc2_w 105621226033912
      // 026: lxor
      // 027: dup2
      // 028: bipush 48
      // 02a: lushr
      // 02b: l2i
      // 02c: istore 8
      // 02e: dup2
      // 02f: bipush 16
      // 031: lshl
      // 032: bipush 48
      // 034: lushr
      // 035: l2i
      // 036: istore 9
      // 038: dup2
      // 039: bipush 32
      // 03b: lshl
      // 03c: bipush 32
      // 03e: lushr
      // 03f: l2i
      // 040: istore 10
      // 042: pop2
      // 043: dup2
      // 044: ldc2_w 42574328739641
      // 047: lxor
      // 048: lstore 11
      // 04a: dup2
      // 04b: ldc2_w 71673461922497
      // 04e: lxor
      // 04f: lstore 13
      // 051: pop2
      // 052: aload 0
      // 053: getfield a/WA.j Ljava/util/List;
      // 056: aload 1
      // 057: bipush 0
      // 058: aaload
      // 059: checkcast java/lang/Integer
      // 05c: invokevirtual java/lang/Integer.intValue ()I
      // 05f: aload 5
      // 061: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // 066: ldc2_w 8469448669384937737
      // 069: lload 3
      // 06a: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: aload 5
      // 071: sipush 7864
      // 074: ldc2_w 4306590595378626851
      // 077: lload 3
      // 078: lxor
      // 079: invokedynamic l (IJ)I bsm=a/WA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: putfield a/WA.L Z
      // 081: astore 15
      // 083: aload 5
      // 085: sipush 7864
      // 088: ldc2_w 4306590595378626851
      // 08b: lload 3
      // 08c: lxor
      // 08d: invokedynamic l (IJ)I bsm=a/WA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: putfield a/WA.t Z
      // 095: aload 0
      // 096: aload 15
      // 098: ifnonnull 10d
      // 09b: aload 5
      // 09d: getfield a/WA.Y I
      // 0a0: lload 11
      // 0a2: bipush 2
      // 0a3: anewarray 4
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 1
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b4: bipush 0
      // 0b5: swap
      // 0b6: aastore
      // 0b7: ldc2_w 8469512471894972326
      // 0ba: lload 3
      // 0bb: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: aload 0
      // 0c1: iload 8
      // 0c3: i2c
      // 0c4: iload 9
      // 0c6: i2s
      // 0c7: iload 10
      // 0c9: bipush 3
      // 0ca: anewarray 4
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d2: bipush 2
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0da: bipush 1
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x1
      // 0de: swap
      // 0df: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e2: bipush 0
      // 0e3: swap
      // 0e4: aastore
      // 0e5: ldc2_w 8471319488247757935
      // 0e8: lload 3
      // 0e9: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ifeq 14a
      // 0f1: goto 0fe
      // 0f4: ldc2_w 8472291898333640011
      // 0f7: lload 3
      // 0f8: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: aload 5
      // 100: goto 10d
      // 103: ldc2_w 8472291898333640011
      // 106: lload 3
      // 107: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 5
      // 10f: lload 6
      // 111: bipush 1
      // 112: anewarray 4
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: ldc2_w 8473005210600098787
      // 121: lload 3
      // 122: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: lload 13
      // 129: dup2_x1
      // 12a: pop2
      // 12b: bipush 2
      // 12c: anewarray 4
      // 12f: dup_x1
      // 130: swap
      // 131: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 134: bipush 1
      // 135: swap
      // 136: aastore
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13d: bipush 0
      // 13e: swap
      // 13f: aastore
      // 140: ldc2_w 8469083706315039047
      // 143: lload 3
      // 144: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: pop
      // 14a: return
      // try (74 -> 135): 136 java/lang/IllegalArgumentException
      // try (84 -> 141): 142 java/lang/IllegalArgumentException
   }

   WA M(Object[] param1) {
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
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: getstatic a/WA.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 104030523868856
      // 022: lxor
      // 023: dup2
      // 024: bipush 48
      // 026: lushr
      // 027: l2i
      // 028: istore 5
      // 02a: dup2
      // 02b: bipush 16
      // 02d: lshl
      // 02e: bipush 48
      // 030: lushr
      // 031: l2i
      // 032: istore 6
      // 034: dup2
      // 035: bipush 32
      // 037: lshl
      // 038: bipush 32
      // 03a: lushr
      // 03b: l2i
      // 03c: istore 7
      // 03e: pop2
      // 03f: dup2
      // 040: ldc2_w 26569716196217
      // 043: lxor
      // 044: lstore 8
      // 046: dup2
      // 047: ldc2_w 125698756228085
      // 04a: lxor
      // 04b: lstore 10
      // 04d: dup2
      // 04e: ldc2_w 35369606034382
      // 051: lxor
      // 052: lstore 12
      // 054: pop2
      // 055: ldc2_w 2434679537051321673
      // 058: lload 2
      // 059: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: aload 0
      // 05f: getfield a/WA.j Ljava/util/List;
      // 062: iload 4
      // 064: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 069: checkcast a/WA
      // 06c: astore 15
      // 06e: astore 14
      // 070: aload 0
      // 071: aload 14
      // 073: ifnonnull 0f4
      // 076: iload 5
      // 078: i2c
      // 079: iload 6
      // 07b: i2s
      // 07c: iload 7
      // 07e: bipush 3
      // 07f: anewarray 4
      // 082: dup_x1
      // 083: swap
      // 084: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 087: bipush 2
      // 088: swap
      // 089: aastore
      // 08a: dup_x1
      // 08b: swap
      // 08c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08f: bipush 1
      // 090: swap
      // 091: aastore
      // 092: dup_x1
      // 093: swap
      // 094: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 097: bipush 0
      // 098: swap
      // 099: aastore
      // 09a: ldc2_w 2436467892617390127
      // 09d: lload 2
      // 09e: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ifeq 0e5
      // 0a6: goto 0b3
      // 0a9: ldc2_w 2437465568930685195
      // 0ac: lload 2
      // 0ad: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 15
      // 0b5: lload 12
      // 0b7: bipush 1
      // 0b8: anewarray 4
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 0
      // 0c2: swap
      // 0c3: aastore
      // 0c4: lload 2
      // 0c5: lconst_0
      // 0c6: lcmp
      // 0c7: iflt 148
      // 0ca: ldc2_w 2436323228649195571
      // 0cd: lload 2
      // 0ce: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: aload 14
      // 0d5: ifnull 10c
      // 0d8: goto 0e5
      // 0db: ldc2_w 2437465568930685195
      // 0de: lload 2
      // 0df: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 15
      // 0e7: goto 0f4
      // 0ea: ldc2_w 2437465568930685195
      // 0ed: lload 2
      // 0ee: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: lload 10
      // 0f6: bipush 1
      // 0f7: anewarray 4
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: ldc2_w 2435382950289530767
      // 106: lload 2
      // 107: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: aload 0
      // 10d: getfield a/WA.j Ljava/util/List;
      // 110: iload 4
      // 112: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 117: pop
      // 118: aload 15
      // 11a: sipush 30305
      // 11d: ldc2_w 2937459306497277371
      // 120: lload 2
      // 121: lxor
      // 122: invokedynamic l (IJ)I bsm=a/WA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: putfield a/WA.t Z
      // 12a: aload 0
      // 12b: aload 15
      // 12d: getfield a/WA.Y I
      // 130: ineg
      // 131: lload 8
      // 133: bipush 2
      // 134: anewarray 4
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13d: bipush 1
      // 13e: swap
      // 13f: aastore
      // 140: dup_x1
      // 141: swap
      // 142: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 145: bipush 0
      // 146: swap
      // 147: aastore
      // 148: ldc2_w 2434756533700592614
      // 14b: lload 2
      // 14c: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 15
      // 153: areturn
      // try (65 -> 97): 98 java/lang/IllegalArgumentException
      // try (68 -> 122): 123 java/lang/IllegalArgumentException
      // try (102 -> 128): 129 java/lang/IllegalArgumentException
   }

   WA A(Object[] param1) {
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
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: pop
      // 016: getstatic a/WA.a J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 67198200743176
      // 021: lxor
      // 022: lstore 5
      // 024: dup2
      // 025: ldc2_w 67556916530801
      // 028: lxor
      // 029: dup2
      // 02a: bipush 48
      // 02c: lushr
      // 02d: l2i
      // 02e: istore 7
      // 030: dup2
      // 031: bipush 16
      // 033: lshl
      // 034: bipush 48
      // 036: lushr
      // 037: l2i
      // 038: istore 8
      // 03a: dup2
      // 03b: bipush 32
      // 03d: lshl
      // 03e: bipush 32
      // 040: lushr
      // 041: l2i
      // 042: istore 9
      // 044: pop2
      // 045: dup2
      // 046: ldc2_w 136090637183920
      // 049: lxor
      // 04a: lstore 10
      // 04c: dup2
      // 04d: ldc2_w 129750797325041
      // 050: lxor
      // 051: lstore 12
      // 053: pop2
      // 054: ldc2_w -1657082978088284800
      // 057: lload 3
      // 058: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: astore 14
      // 05f: getstatic a/WA.q Z
      // 062: aload 14
      // 064: ifnonnull 0c4
      // 067: ifne 0e6
      // 06a: goto 077
      // 06d: ldc2_w -1649727134694692414
      // 070: lload 3
      // 071: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 0
      // 078: aload 14
      // 07a: ifnonnull 0f3
      // 07d: goto 08a
      // 080: ldc2_w -1649727134694692414
      // 083: lload 3
      // 084: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: iload 7
      // 08c: i2c
      // 08d: iload 8
      // 08f: i2s
      // 090: iload 9
      // 092: bipush 3
      // 093: anewarray 4
      // 096: dup_x1
      // 097: swap
      // 098: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09b: bipush 2
      // 09c: swap
      // 09d: aastore
      // 09e: dup_x1
      // 09f: swap
      // 0a0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a3: bipush 1
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x1
      // 0a7: swap
      // 0a8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ab: bipush 0
      // 0ac: swap
      // 0ad: aastore
      // 0ae: ldc2_w -1650163202149687066
      // 0b1: lload 3
      // 0b2: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: goto 0c4
      // 0ba: ldc2_w -1649727134694692414
      // 0bd: lload 3
      // 0be: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: ifne 0e6
      // 0c7: new java/lang/AssertionError
      // 0ca: dup
      // 0cb: sipush 5925
      // 0ce: ldc2_w 3754349280060323188
      // 0d1: lload 3
      // 0d2: lxor
      // 0d3: invokedynamic e (IJ)Ljava/lang/String; bsm=a/WA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 0db: athrow
      // 0dc: ldc2_w -1649727134694692414
      // 0df: lload 3
      // 0e0: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aload 0
      // 0e7: getfield a/WA.j Ljava/util/List;
      // 0ea: iload 2
      // 0eb: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0f0: checkcast a/WA
      // 0f3: astore 15
      // 0f5: aload 15
      // 0f7: aload 15
      // 0f9: lload 5
      // 0fb: bipush 1
      // 0fc: anewarray 4
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 0
      // 106: swap
      // 107: aastore
      // 108: ldc2_w -1648471230619986070
      // 10b: lload 3
      // 10c: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: lload 12
      // 113: bipush 2
      // 114: anewarray 4
      // 117: dup_x2
      // 118: dup_x2
      // 119: pop
      // 11a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11d: bipush 1
      // 11e: swap
      // 11f: aastore
      // 120: dup_x1
      // 121: swap
      // 122: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 125: bipush 0
      // 126: swap
      // 127: aastore
      // 128: ldc2_w -1649532728487957294
      // 12b: lload 3
      // 12c: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 0
      // 132: getfield a/WA.j Ljava/util/List;
      // 135: iload 2
      // 136: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 13b: pop
      // 13c: aload 15
      // 13e: sipush 30305
      // 141: ldc2_w 2937349991452620146
      // 144: lload 3
      // 145: lxor
      // 146: invokedynamic l (IJ)I bsm=a/WA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: putfield a/WA.L Z
      // 14e: aload 0
      // 14f: aload 15
      // 151: getfield a/WA.Y I
      // 154: ineg
      // 155: lload 10
      // 157: bipush 2
      // 158: anewarray 4
      // 15b: dup_x2
      // 15c: dup_x2
      // 15d: pop
      // 15e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 161: bipush 1
      // 162: swap
      // 163: aastore
      // 164: dup_x1
      // 165: swap
      // 166: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 169: bipush 0
      // 16a: swap
      // 16b: aastore
      // 16c: ldc2_w -1657151185693324497
      // 16f: lload 3
      // 170: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: aload 15
      // 177: areturn
      // try (59 -> 63): 64 java/lang/IllegalArgumentException
      // try (62 -> 71): 72 java/lang/IllegalArgumentException
      // try (68 -> 104): 105 java/lang/IllegalArgumentException
      // try (109 -> 119): 119 java/lang/IllegalArgumentException
   }

   void p(Object[] param1) {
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
      // 004: astore 2
      // 005: dup
      // 006: bipush 1
      // 007: aaload
      // 008: checkcast java/lang/Long
      // 00b: invokevirtual java/lang/Long.longValue ()J
      // 00e: lstore 3
      // 00f: pop
      // 010: getstatic a/WA.a J
      // 013: lload 3
      // 014: lxor
      // 015: lstore 3
      // 016: lload 3
      // 017: dup2
      // 018: ldc2_w 68073609777239
      // 01b: lxor
      // 01c: lstore 5
      // 01e: dup2
      // 01f: ldc2_w 138581486814445
      // 022: lxor
      // 023: lstore 7
      // 025: dup2
      // 026: ldc2_w 138979146649492
      // 029: lxor
      // 02a: dup2
      // 02b: bipush 48
      // 02d: lushr
      // 02e: l2i
      // 02f: istore 9
      // 031: dup2
      // 032: bipush 16
      // 034: lshl
      // 035: bipush 48
      // 037: lushr
      // 038: l2i
      // 039: istore 10
      // 03b: dup2
      // 03c: bipush 32
      // 03e: lshl
      // 03f: bipush 32
      // 041: lushr
      // 042: l2i
      // 043: istore 11
      // 045: pop2
      // 046: dup2
      // 047: ldc2_w 15224531198960
      // 04a: lxor
      // 04b: lstore 12
      // 04d: dup2
      // 04e: ldc2_w 62473969330773
      // 051: lxor
      // 052: lstore 14
      // 054: dup2
      // 055: ldc2_w 23621899786123
      // 058: lxor
      // 059: lstore 16
      // 05b: pop2
      // 05c: aload 0
      // 05d: aload 2
      // 05e: lload 5
      // 060: bipush 2
      // 061: anewarray 4
      // 064: dup_x2
      // 065: dup_x2
      // 066: pop
      // 067: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06a: bipush 1
      // 06b: swap
      // 06c: aastore
      // 06d: dup_x1
      // 06e: swap
      // 06f: bipush 0
      // 070: swap
      // 071: aastore
      // 072: ldc2_w 2945753974108871743
      // 075: lload 3
      // 076: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: istore 19
      // 07d: ldc2_w 2946929586125556837
      // 080: lload 3
      // 081: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: aload 2
      // 087: dup
      // 088: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 08b: pop
      // 08c: astore 20
      // 08e: astore 18
      // 090: bipush 0
      // 091: istore 21
      // 093: aload 20
      // 095: aload 18
      // 097: ifnonnull 170
      // 09a: iload 21
      // 09c: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/WA, a/IA ]
      // 0a1: lookupswitch 193 2 0 37 1 91
      // 0bc: ldc2_w 2954289881538029607
      // 0bf: lload 3
      // 0c0: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: iload 19
      // 0c9: lload 16
      // 0cb: bipush 2
      // 0cc: anewarray 4
      // 0cf: dup_x2
      // 0d0: dup_x2
      // 0d1: pop
      // 0d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d5: bipush 1
      // 0d6: swap
      // 0d7: aastore
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dd: bipush 0
      // 0de: swap
      // 0df: aastore
      // 0e0: ldc2_w 2946666562014513662
      // 0e3: lload 3
      // 0e4: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)La/WA; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: pop
      // 0ea: aload 18
      // 0ec: ifnull 2c3
      // 0ef: goto 0fc
      // 0f2: ldc2_w 2954289881538029607
      // 0f5: lload 3
      // 0f6: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 20
      // 0fe: checkcast a/IA
      // 101: astore 22
      // 103: lload 3
      // 104: lconst_1
      // 105: lcmp
      // 106: iflt 155
      // 109: aload 22
      // 10b: aload 18
      // 10d: ifnonnull 154
      // 110: ldc2_w 2945813436650776764
      // 113: lload 3
      // 114: invokedynamic È (Ljava/lang/Object;JJ)La/OB; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: aload 0
      // 11a: getfield a/WA.e La/OB;
      // 11d: if_acmpne 149
      // 120: goto 12d
      // 123: ldc2_w 2954289881538029607
      // 126: lload 3
      // 127: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: aload 0
      // 12e: getfield a/WA.e La/OB;
      // 131: aload 22
      // 133: ldc2_w 2946585539119614908
      // 136: lload 3
      // 137: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: goto 149
      // 13f: ldc2_w 2954289881538029607
      // 142: lload 3
      // 143: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: aload 0
      // 14a: getfield a/WA.j Ljava/util/List;
      // 14d: iload 19
      // 14f: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 154: pop
      // 155: aload 18
      // 157: ldc2_w -7214861856097529541
      // 15a: lload 3
      // 15b: lcmp
      // 15c: ifgt 163
      // 15f: ifnull 2c3
      // 162: aload 2
      // 163: goto 170
      // 166: ldc2_w 2954289881538029607
      // 169: lload 3
      // 16a: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: athrow
      // 170: checkcast a/OB
      // 173: astore 23
      // 175: lload 3
      // 176: lconst_1
      // 177: lcmp
      // 178: ifle 216
      // 17b: aload 18
      // 17d: ifnonnull 216
      // 180: aload 0
      // 181: iload 9
      // 183: i2c
      // 184: iload 10
      // 186: i2s
      // 187: iload 11
      // 189: bipush 3
      // 18a: anewarray 4
      // 18d: dup_x1
      // 18e: swap
      // 18f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 192: bipush 2
      // 193: swap
      // 194: aastore
      // 195: dup_x1
      // 196: swap
      // 197: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 19a: bipush 1
      // 19b: swap
      // 19c: aastore
      // 19d: dup_x1
      // 19e: swap
      // 19f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a2: bipush 0
      // 1a3: swap
      // 1a4: aastore
      // 1a5: ldc2_w 2953290810442621187
      // 1a8: lload 3
      // 1a9: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: ifeq 21b
      // 1b1: goto 1be
      // 1b4: ldc2_w 2954289881538029607
      // 1b7: lload 3
      // 1b8: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: aload 0
      // 1bf: getfield a/WA.e La/OB;
      // 1c2: aload 0
      // 1c3: lload 7
      // 1c5: bipush 1
      // 1c6: anewarray 4
      // 1c9: dup_x2
      // 1ca: dup_x2
      // 1cb: pop
      // 1cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cf: bipush 0
      // 1d0: swap
      // 1d1: aastore
      // 1d2: ldc2_w 2952733191919113871
      // 1d5: lload 3
      // 1d6: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 0
      // 1dc: lload 12
      // 1de: iload 19
      // 1e0: bipush 2
      // 1e1: anewarray 4
      // 1e4: dup_x1
      // 1e5: swap
      // 1e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e9: bipush 1
      // 1ea: swap
      // 1eb: aastore
      // 1ec: dup_x2
      // 1ed: dup_x2
      // 1ee: pop
      // 1ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f2: bipush 0
      // 1f3: swap
      // 1f4: aastore
      // 1f5: ldc2_w 2952904897674993727
      // 1f8: lload 3
      // 1f9: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: iadd
      // 1ff: ldc2_w 2947114472801102894
      // 202: lload 3
      // 203: invokedynamic È (Ljava/lang/Object;IJJ)La/OB; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: pop
      // 209: goto 216
      // 20c: ldc2_w 2954289881538029607
      // 20f: lload 3
      // 210: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: athrow
      // 216: aload 18
      // 218: ifnull 295
      // 21b: aload 23
      // 21d: aload 18
      // 21f: ifnonnull 2a0
      // 222: goto 22f
      // 225: ldc2_w 2954289881538029607
      // 228: lload 3
      // 229: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: athrow
      // 22f: ldc2_w 2952864226276714205
      // 232: lload 3
      // 233: invokedynamic È (Ljava/lang/Object;JJ)La/OB; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: aload 0
      // 239: getfield a/WA.e La/OB;
      // 23c: if_acmpne 295
      // 23f: goto 24c
      // 242: ldc2_w 2954289881538029607
      // 245: lload 3
      // 246: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: athrow
      // 24c: aload 23
      // 24e: aload 18
      // 250: ifnonnull 2a0
      // 253: goto 260
      // 256: ldc2_w 2954289881538029607
      // 259: lload 3
      // 25a: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: athrow
      // 260: ldc2_w 2953496136529918370
      // 263: lload 3
      // 264: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: ifeq 295
      // 26c: goto 279
      // 26f: ldc2_w 2954289881538029607
      // 272: lload 3
      // 273: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: aload 0
      // 27a: getfield a/WA.e La/OB;
      // 27d: aload 23
      // 27f: ldc2_w 2953347899143924409
      // 282: lload 3
      // 283: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: goto 295
      // 28b: ldc2_w 2954289881538029607
      // 28e: lload 3
      // 28f: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: athrow
      // 295: aload 0
      // 296: getfield a/WA.j Ljava/util/List;
      // 299: iload 19
      // 29b: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 2a0: pop
      // 2a1: aload 0
      // 2a2: bipush -1
      // 2a3: lload 14
      // 2a5: bipush 2
      // 2a6: anewarray 4
      // 2a9: dup_x2
      // 2aa: dup_x2
      // 2ab: pop
      // 2ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2af: bipush 1
      // 2b0: swap
      // 2b1: aastore
      // 2b2: dup_x1
      // 2b3: swap
      // 2b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b7: bipush 0
      // 2b8: swap
      // 2b9: aastore
      // 2ba: ldc2_w 2947006520497801930
      // 2bd: lload 3
      // 2be: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: return
      // try (93 -> 99): 99 java/lang/IllegalArgumentException
      // try (96 -> 127): 128 java/lang/IllegalArgumentException
      // try (139 -> 148): 149 java/lang/IllegalArgumentException
      // try (142 -> 159): 160 java/lang/IllegalArgumentException
      // try (168 -> 176): 177 java/lang/IllegalArgumentException
      // try (187 -> 219): 220 java/lang/IllegalArgumentException
      // try (189 -> 266): 267 java/lang/IllegalArgumentException
      // try (271 -> 276): 277 java/lang/IllegalArgumentException
      // try (273 -> 287): 288 java/lang/IllegalArgumentException
      // try (281 -> 295): 296 java/lang/IllegalArgumentException
      // try (292 -> 304): 305 java/lang/IllegalArgumentException
      // try (300 -> 315): 316 java/lang/IllegalArgumentException
   }

   void x(Object[] param1) {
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
      // 00e: checkcast java/util/List
      // 011: astore 4
      // 013: pop
      // 014: getstatic a/WA.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 134837203569377
      // 01f: lxor
      // 020: lstore 5
      // 022: dup2
      // 023: ldc2_w 62954028408411
      // 026: lxor
      // 027: lstore 7
      // 029: dup2
      // 02a: ldc2_w 38200005870547
      // 02d: lxor
      // 02e: lstore 9
      // 030: dup2
      // 031: ldc2_w 135027958383000
      // 034: lxor
      // 035: dup2
      // 036: bipush 48
      // 038: lushr
      // 039: l2i
      // 03a: istore 11
      // 03c: dup2
      // 03d: bipush 16
      // 03f: lshl
      // 040: bipush 48
      // 042: lushr
      // 043: l2i
      // 044: istore 12
      // 046: dup2
      // 047: bipush 32
      // 049: lshl
      // 04a: bipush 32
      // 04c: lushr
      // 04d: l2i
      // 04e: istore 13
      // 050: pop2
      // 051: dup2
      // 052: ldc2_w 10378840010236
      // 055: lxor
      // 056: lstore 14
      // 058: pop2
      // 059: ldc2_w 7415630268050834025
      // 05c: lload 2
      // 05d: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: astore 16
      // 064: aload 4
      // 066: invokeinterface java/util/List.size ()I 1
      // 06b: aload 16
      // 06d: ifnonnull 0dc
      // 070: aload 0
      // 071: getfield a/WA.j Ljava/util/List;
      // 074: invokeinterface java/util/List.size ()I 1
      // 079: if_icmpeq 0ae
      // 07c: goto 089
      // 07f: ldc2_w 7418477892277806635
      // 082: lload 2
      // 083: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: new java/lang/IllegalArgumentException
      // 08c: dup
      // 08d: aload 4
      // 08f: invokeinterface java/util/List.size ()I 1
      // 094: aload 0
      // 095: getfield a/WA.j Ljava/util/List;
      // 098: invokeinterface java/util/List.size ()I 1
      // 09d: pop
      // 09e: pop
      // 09f: aconst_null
      // 0a0: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0a3: athrow
      // 0a4: ldc2_w 7418477892277806635
      // 0a7: lload 2
      // 0a8: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 0
      // 0af: iload 11
      // 0b1: i2c
      // 0b2: iload 12
      // 0b4: i2s
      // 0b5: iload 13
      // 0b7: bipush 3
      // 0b8: anewarray 4
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c0: bipush 2
      // 0c1: swap
      // 0c2: aastore
      // 0c3: dup_x1
      // 0c4: swap
      // 0c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c8: bipush 1
      // 0c9: swap
      // 0ca: aastore
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d0: bipush 0
      // 0d1: swap
      // 0d2: aastore
      // 0d3: ldc2_w 7417488992663236367
      // 0d6: lload 2
      // 0d7: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: istore 17
      // 0de: iload 17
      // 0e0: aload 16
      // 0e2: ifnonnull 11b
      // 0e5: ifeq 11e
      // 0e8: goto 0f5
      // 0eb: ldc2_w 7418477892277806635
      // 0ee: lload 2
      // 0ef: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: lload 5
      // 0f8: bipush 1
      // 0f9: anewarray 4
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 102: bipush 0
      // 103: swap
      // 104: aastore
      // 105: ldc2_w 7419174171097979011
      // 108: lload 2
      // 109: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: goto 11b
      // 111: ldc2_w 7418477892277806635
      // 114: lload 2
      // 115: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: goto 11f
      // 11e: bipush 0
      // 11f: istore 18
      // 121: bipush 0
      // 122: istore 19
      // 124: iload 19
      // 126: aload 4
      // 128: invokeinterface java/util/List.size ()I 1
      // 12d: if_icmpge 2ce
      // 130: aload 4
      // 132: iload 19
      // 134: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 139: astore 20
      // 13b: aload 0
      // 13c: aload 20
      // 13e: lload 7
      // 140: bipush 2
      // 141: anewarray 4
      // 144: dup_x2
      // 145: dup_x2
      // 146: pop
      // 147: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14a: bipush 1
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x1
      // 14e: swap
      // 14f: bipush 0
      // 150: swap
      // 151: aastore
      // 152: ldc2_w 7416706249714045491
      // 155: lload 2
      // 156: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: istore 21
      // 15d: iload 21
      // 15f: lload 2
      // 160: lconst_0
      // 161: lcmp
      // 162: ifle 191
      // 165: aload 16
      // 167: ifnonnull 191
      // 16a: iload 19
      // 16c: if_icmpge 18f
      // 16f: goto 17c
      // 172: ldc2_w 7418477892277806635
      // 175: lload 2
      // 176: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: new java/lang/IllegalArgumentException
      // 17f: dup
      // 180: aconst_null
      // 181: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 184: athrow
      // 185: ldc2_w 7418477892277806635
      // 188: lload 2
      // 189: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: iload 21
      // 191: aload 16
      // 193: ifnonnull 2c4
      // 196: iload 19
      // 198: ldc2_w 8385200829251270654
      // 19b: lload 2
      // 19c: lcmp
      // 19d: iflt 2c3
      // 1a0: if_icmpeq 2a2
      // 1a3: goto 1b0
      // 1a6: ldc2_w 7418477892277806635
      // 1a9: lload 2
      // 1aa: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: iload 17
      // 1b2: aload 16
      // 1b4: ifnonnull 21e
      // 1b7: goto 1c4
      // 1ba: ldc2_w 7418477892277806635
      // 1bd: lload 2
      // 1be: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: ifeq 28c
      // 1c7: goto 1d4
      // 1ca: ldc2_w 7418477892277806635
      // 1cd: lload 2
      // 1ce: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: athrow
      // 1d4: aload 0
      // 1d5: lload 5
      // 1d7: bipush 1
      // 1d8: anewarray 4
      // 1db: dup_x2
      // 1dc: dup_x2
      // 1dd: pop
      // 1de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e1: bipush 0
      // 1e2: swap
      // 1e3: aastore
      // 1e4: ldc2_w 7419174171097979011
      // 1e7: lload 2
      // 1e8: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: aload 0
      // 1ee: lload 14
      // 1f0: iload 21
      // 1f2: bipush 2
      // 1f3: anewarray 4
      // 1f6: dup_x1
      // 1f7: swap
      // 1f8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fb: bipush 1
      // 1fc: swap
      // 1fd: aastore
      // 1fe: dup_x2
      // 1ff: dup_x2
      // 200: pop
      // 201: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 204: bipush 0
      // 205: swap
      // 206: aastore
      // 207: ldc2_w 7419354878150553139
      // 20a: lload 2
      // 20b: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: iadd
      // 211: goto 21e
      // 214: ldc2_w 7418477892277806635
      // 217: lload 2
      // 218: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: athrow
      // 21e: istore 22
      // 220: lload 9
      // 222: aload 20
      // 224: bipush 2
      // 225: anewarray 4
      // 228: dup_x1
      // 229: swap
      // 22a: bipush 1
      // 22b: swap
      // 22c: aastore
      // 22d: dup_x2
      // 22e: dup_x2
      // 22f: pop
      // 230: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 233: bipush 0
      // 234: swap
      // 235: aastore
      // 236: ldc2_w 7419607462870237042
      // 239: lload 2
      // 23a: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: istore 23
      // 241: bipush 0
      // 242: istore 24
      // 244: iload 24
      // 246: iload 23
      // 248: if_icmpge 28c
      // 24b: aload 0
      // 24c: getfield a/WA.e La/OB;
      // 24f: iload 22
      // 251: iload 24
      // 253: iadd
      // 254: iload 18
      // 256: iload 24
      // 258: iadd
      // 259: ldc2_w 7416842138503166591
      // 25c: lload 2
      // 25d: invokedynamic È (Ljava/lang/Object;IIJJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: aload 16
      // 264: lload 2
      // 265: ldc2_w 6994694410123259818
      // 268: lcmp
      // 269: ifgt 2cb
      // 26c: ifnonnull 2c9
      // 26f: iinc 24 1
      // 272: aload 16
      // 274: ifnull 244
      // 277: ldc2_w 5341513259838141753
      // 27a: lload 2
      // 27b: lcmp
      // 27c: iflt 262
      // 27f: goto 28c
      // 282: ldc2_w 7418477892277806635
      // 285: lload 2
      // 286: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: athrow
      // 28c: aload 0
      // 28d: getfield a/WA.j Ljava/util/List;
      // 290: iload 19
      // 292: aload 0
      // 293: getfield a/WA.j Ljava/util/List;
      // 296: iload 21
      // 298: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 29d: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // 2a2: iload 18
      // 2a4: lload 9
      // 2a6: aload 20
      // 2a8: bipush 2
      // 2a9: anewarray 4
      // 2ac: dup_x1
      // 2ad: swap
      // 2ae: bipush 1
      // 2af: swap
      // 2b0: aastore
      // 2b1: dup_x2
      // 2b2: dup_x2
      // 2b3: pop
      // 2b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b7: bipush 0
      // 2b8: swap
      // 2b9: aastore
      // 2ba: ldc2_w 7419607462870237042
      // 2bd: lload 2
      // 2be: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: iadd
      // 2c4: istore 18
      // 2c6: iinc 19 1
      // 2c9: aload 16
      // 2cb: ifnull 124
      // 2ce: return
      // try (62 -> 70): 71 java/lang/IllegalArgumentException
      // try (66 -> 87): 87 java/lang/IllegalArgumentException
      // try (121 -> 125): 126 java/lang/IllegalArgumentException
      // try (124 -> 144): 145 java/lang/IllegalArgumentException
      // try (183 -> 192): 193 java/lang/IllegalArgumentException
      // try (190 -> 202): 202 java/lang/IllegalArgumentException
      // try (207 -> 215): 216 java/lang/IllegalArgumentException
      // try (209 -> 223): 224 java/lang/IllegalArgumentException
      // try (220 -> 229): 230 java/lang/IllegalArgumentException
      // try (228 -> 270): 271 java/lang/IllegalArgumentException
      // try (301 -> 321): 326 java/lang/IllegalArgumentException
   }

   void l(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 3
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 2
      // 020: pop
      // 021: getstatic a/WA.a J
      // 024: lload 3
      // 025: lxor
      // 026: lstore 3
      // 027: lload 3
      // 028: dup2
      // 029: ldc2_w 124543603133053
      // 02c: lxor
      // 02d: lstore 6
      // 02f: dup2
      // 030: ldc2_w 40451220620834
      // 033: lxor
      // 034: dup2
      // 035: bipush 48
      // 037: lushr
      // 038: l2i
      // 039: istore 8
      // 03b: dup2
      // 03c: bipush 16
      // 03e: lshl
      // 03f: bipush 48
      // 041: lushr
      // 042: l2i
      // 043: istore 9
      // 045: dup2
      // 046: bipush 32
      // 048: lshl
      // 049: bipush 32
      // 04b: lushr
      // 04c: l2i
      // 04d: istore 10
      // 04f: pop2
      // 050: dup2
      // 051: ldc2_w 87785725369917
      // 054: lxor
      // 055: lstore 11
      // 057: pop2
      // 058: ldc2_w 2401476832023168467
      // 05b: lload 3
      // 05c: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: astore 13
      // 063: aload 0
      // 064: aload 13
      // 066: ifnonnull 110
      // 069: iload 8
      // 06b: i2c
      // 06c: iload 9
      // 06e: i2s
      // 06f: iload 10
      // 071: bipush 3
      // 072: anewarray 4
      // 075: dup_x1
      // 076: swap
      // 077: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07a: bipush 2
      // 07b: swap
      // 07c: aastore
      // 07d: dup_x1
      // 07e: swap
      // 07f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 082: bipush 1
      // 083: swap
      // 084: aastore
      // 085: dup_x1
      // 086: swap
      // 087: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08a: bipush 0
      // 08b: swap
      // 08c: aastore
      // 08d: ldc2_w 2398845151273527477
      // 090: lload 3
      // 091: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ifeq 102
      // 099: goto 0a6
      // 09c: ldc2_w 2398699319446397329
      // 09f: lload 3
      // 0a0: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: iload 5
      // 0a9: aload 0
      // 0aa: iload 2
      // 0ab: lload 11
      // 0ad: bipush 2
      // 0ae: anewarray 4
      // 0b1: dup_x2
      // 0b2: dup_x2
      // 0b3: pop
      // 0b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b7: bipush 1
      // 0b8: swap
      // 0b9: aastore
      // 0ba: dup_x1
      // 0bb: swap
      // 0bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bf: bipush 0
      // 0c0: swap
      // 0c1: aastore
      // 0c2: ldc2_w 2401248786730811464
      // 0c5: lload 3
      // 0c6: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)La/WA; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: lload 6
      // 0cd: bipush 3
      // 0ce: anewarray 4
      // 0d1: dup_x2
      // 0d2: dup_x2
      // 0d3: pop
      // 0d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d7: bipush 2
      // 0d8: swap
      // 0d9: aastore
      // 0da: dup_x1
      // 0db: swap
      // 0dc: bipush 1
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e4: bipush 0
      // 0e5: swap
      // 0e6: aastore
      // 0e7: ldc2_w 2399237581985838631
      // 0ea: lload 3
      // 0eb: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 13
      // 0f2: ifnull 124
      // 0f5: goto 102
      // 0f8: ldc2_w 2398699319446397329
      // 0fb: lload 3
      // 0fc: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 0
      // 103: goto 110
      // 106: ldc2_w 2398699319446397329
      // 109: lload 3
      // 10a: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: getfield a/WA.j Ljava/util/List;
      // 113: iload 5
      // 115: aload 0
      // 116: getfield a/WA.j Ljava/util/List;
      // 119: iload 2
      // 11a: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 11f: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // 124: return
      // try (61 -> 93): 94 java/lang/IllegalArgumentException
      // try (64 -> 147): 148 java/lang/IllegalArgumentException
      // try (98 -> 153): 154 java/lang/IllegalArgumentException
   }

   void g(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/WA.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 81575467565263
      // 017: lxor
      // 018: dup2
      // 019: bipush 48
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 4
      // 01f: dup2
      // 020: bipush 16
      // 022: lshl
      // 023: bipush 48
      // 025: lushr
      // 026: l2i
      // 027: istore 5
      // 029: dup2
      // 02a: bipush 32
      // 02c: lshl
      // 02d: bipush 32
      // 02f: lushr
      // 030: l2i
      // 031: istore 6
      // 033: pop2
      // 034: dup2
      // 035: ldc2_w 13769745982734
      // 038: lxor
      // 039: lstore 7
      // 03b: dup2
      // 03c: ldc2_w 113244313826690
      // 03f: lxor
      // 040: lstore 9
      // 042: dup2
      // 043: ldc2_w 57754867873209
      // 046: lxor
      // 047: lstore 11
      // 049: pop2
      // 04a: ldc2_w -6359455891314130114
      // 04d: lload 2
      // 04e: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: astore 13
      // 055: aload 0
      // 056: aload 13
      // 058: ifnonnull 0d1
      // 05b: iload 4
      // 05d: i2c
      // 05e: iload 5
      // 060: i2s
      // 061: iload 6
      // 063: bipush 3
      // 064: anewarray 4
      // 067: dup_x1
      // 068: swap
      // 069: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06c: bipush 2
      // 06d: swap
      // 06e: aastore
      // 06f: dup_x1
      // 070: swap
      // 071: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 074: bipush 1
      // 075: swap
      // 076: aastore
      // 077: dup_x1
      // 078: swap
      // 079: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07c: bipush 0
      // 07d: swap
      // 07e: aastore
      // 07f: ldc2_w -6366112884275728808
      // 082: lload 2
      // 083: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ifeq 0c3
      // 08b: goto 098
      // 08e: ldc2_w -6366811512745203844
      // 091: lload 2
      // 092: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 0
      // 099: lload 11
      // 09b: bipush 1
      // 09c: anewarray 4
      // 09f: dup_x2
      // 0a0: dup_x2
      // 0a1: pop
      // 0a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a5: bipush 0
      // 0a6: swap
      // 0a7: aastore
      // 0a8: ldc2_w -6361163236485329340
      // 0ab: lload 2
      // 0ac: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: aload 13
      // 0b3: ifnull 0e9
      // 0b6: goto 0c3
      // 0b9: ldc2_w -6366811512745203844
      // 0bc: lload 2
      // 0bd: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 0
      // 0c4: goto 0d1
      // 0c7: ldc2_w -6366811512745203844
      // 0ca: lload 2
      // 0cb: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: lload 9
      // 0d3: bipush 1
      // 0d4: anewarray 4
      // 0d7: dup_x2
      // 0d8: dup_x2
      // 0d9: pop
      // 0da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dd: bipush 0
      // 0de: swap
      // 0df: aastore
      // 0e0: ldc2_w -6360451222651840008
      // 0e3: lload 2
      // 0e4: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: bipush 0
      // 0ea: istore 14
      // 0ec: iload 14
      // 0ee: aload 0
      // 0ef: getfield a/WA.j Ljava/util/List;
      // 0f2: invokeinterface java/util/List.size ()I 1
      // 0f7: if_icmpge 153
      // 0fa: aload 0
      // 0fb: lload 2
      // 0fc: lconst_0
      // 0fd: lcmp
      // 0fe: ifle 165
      // 101: getfield a/WA.j Ljava/util/List;
      // 104: aload 13
      // 106: ifnonnull 15f
      // 109: iload 14
      // 10b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 110: astore 16
      // 112: aload 13
      // 114: lconst_1
      // 115: lload 2
      // 116: lcmp
      // 117: ifge 150
      // 11a: ifnonnull 14e
      // 11d: aload 16
      // 11f: instanceof a/WA
      // 122: ifeq 14b
      // 125: goto 132
      // 128: ldc2_w -6366811512745203844
      // 12b: lload 2
      // 12c: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: aload 16
      // 134: checkcast a/WA
      // 137: astore 15
      // 139: aload 15
      // 13b: sipush 30305
      // 13e: ldc2_w 2937445374316575692
      // 141: lload 2
      // 142: lxor
      // 143: invokedynamic l (IJ)I bsm=a/WA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: putfield a/WA.t Z
      // 14b: iinc 14 1
      // 14e: aload 13
      // 150: ifnull 0ec
      // 153: lload 2
      // 154: ldc2_w 2167368651603135006
      // 157: lcmp
      // 158: ifgt 18a
      // 15b: aload 0
      // 15c: getfield a/WA.j Ljava/util/List;
      // 15f: invokeinterface java/util/List.clear ()V 1
      // 164: aload 0
      // 165: aload 0
      // 166: getfield a/WA.Y I
      // 169: ineg
      // 16a: lload 7
      // 16c: bipush 2
      // 16d: anewarray 4
      // 170: dup_x2
      // 171: dup_x2
      // 172: pop
      // 173: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 176: bipush 1
      // 177: swap
      // 178: aastore
      // 179: dup_x1
      // 17a: swap
      // 17b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17e: bipush 0
      // 17f: swap
      // 180: aastore
      // 181: ldc2_w -6359387758873115247
      // 184: lload 2
      // 185: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: return
      // try (53 -> 85): 86 java/lang/IllegalArgumentException
      // try (56 -> 106): 107 java/lang/IllegalArgumentException
      // try (90 -> 112): 113 java/lang/IllegalArgumentException
      // try (148 -> 157): 158 java/lang/IllegalArgumentException
   }

   void r(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/WA.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 58823908990631
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w -8314770875578652645
      // 01e: lload 2
      // 01f: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: bipush 0
      // 025: istore 7
      // 027: astore 6
      // 029: iload 7
      // 02b: aload 0
      // 02c: getfield a/WA.j Ljava/util/List;
      // 02f: invokeinterface java/util/List.size ()I 1
      // 034: if_icmpge 164
      // 037: aload 0
      // 038: getfield a/WA.j Ljava/util/List;
      // 03b: iload 7
      // 03d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 042: astore 8
      // 044: aload 8
      // 046: dup
      // 047: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04a: pop
      // 04b: astore 9
      // 04d: bipush 0
      // 04e: istore 10
      // 050: aload 9
      // 052: aload 6
      // 054: ifnonnull 10f
      // 057: iload 10
      // 059: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/WA, a/IA ]
      // 05e: lookupswitch 162 2 0 36 1 80
      // 078: ldc2_w -8322131115542426535
      // 07b: lload 2
      // 07c: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 9
      // 084: checkcast a/WA
      // 087: lload 2
      // 088: lconst_0
      // 089: lcmp
      // 08a: iflt 0b0
      // 08d: astore 11
      // 08f: aload 6
      // 091: aload 11
      // 093: lload 4
      // 095: bipush 1
      // 096: anewarray 4
      // 099: dup_x2
      // 09a: dup_x2
      // 09b: pop
      // 09c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09f: bipush 0
      // 0a0: swap
      // 0a1: aastore
      // 0a2: ldc2_w -8314084504787914019
      // 0a5: lload 2
      // 0a6: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ifnull 15c
      // 0ae: aload 9
      // 0b0: checkcast a/IA
      // 0b3: astore 12
      // 0b5: lload 2
      // 0b6: lconst_0
      // 0b7: lcmp
      // 0b8: iflt 0c0
      // 0bb: aload 6
      // 0bd: ifnonnull 15f
      // 0c0: aload 12
      // 0c2: ldc2_w -8313707996985111358
      // 0c5: lload 2
      // 0c6: invokedynamic È (Ljava/lang/Object;JJ)La/OB; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: aload 0
      // 0cc: getfield a/WA.e La/OB;
      // 0cf: if_acmpne 15c
      // 0d2: goto 0df
      // 0d5: ldc2_w -8322131115542426535
      // 0d8: lload 2
      // 0d9: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: aload 0
      // 0e0: getfield a/WA.e La/OB;
      // 0e3: aload 12
      // 0e5: ldc2_w -8315271335630360638
      // 0e8: lload 2
      // 0e9: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: aload 6
      // 0f0: ifnull 15c
      // 0f3: goto 100
      // 0f6: ldc2_w -8322131115542426535
      // 0f9: lload 2
      // 0fa: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 8
      // 102: goto 10f
      // 105: ldc2_w -8322131115542426535
      // 108: lload 2
      // 109: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: checkcast a/OB
      // 112: astore 13
      // 114: aload 6
      // 116: lload 2
      // 117: ldc2_w 8132927184355162295
      // 11a: lcmp
      // 11b: ifgt 161
      // 11e: ifnonnull 15f
      // 121: aload 13
      // 123: ldc2_w -8321304698293714269
      // 126: lload 2
      // 127: invokedynamic È (Ljava/lang/Object;JJ)La/OB; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: aload 0
      // 12d: getfield a/WA.e La/OB;
      // 130: if_acmpne 15c
      // 133: goto 140
      // 136: ldc2_w -8322131115542426535
      // 139: lload 2
      // 13a: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 0
      // 141: getfield a/WA.e La/OB;
      // 144: aload 13
      // 146: ldc2_w -8322087593062035769
      // 149: lload 2
      // 14a: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: goto 15c
      // 152: ldc2_w -8322131115542426535
      // 155: lload 2
      // 156: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: iinc 7 1
      // 15f: aload 6
      // 161: ifnull 029
      // 164: return
      // try (41 -> 47): 47 java/lang/IllegalArgumentException
      // try (81 -> 90): 91 java/lang/IllegalArgumentException
      // try (83 -> 103): 104 java/lang/IllegalArgumentException
      // try (95 -> 109): 110 java/lang/IllegalArgumentException
      // try (116 -> 129): 130 java/lang/IllegalArgumentException
      // try (122 -> 140): 141 java/lang/IllegalArgumentException
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   void v(Object[] var1) {
      long var3 = (Long)var1[3];
      float var5 = (Float)var1[4];
      float var6 = (Float)var1[1];
      float var2 = (Float)var1[0];
      float var7 = (Float)var1[2];
      var3 = a ^ var3;
      long var8 = var3 ^ 58823908990631L;
      String[] var10000 = c<"£">(-6103507677021220917L, var3);
      int var11 = 0;
      String[] var10 = var10000;

      while (var11 < this.j.size()) {
         Object var12 = this.j.get(var11);
         Object var13 = var12;

         label46: {
            label45: {
               label44: {
                  label54: {
                     try {
                        var20 = var13;
                        if (var10 != null) {
                           break label44;
                        }

                        switch (var13) {
                           case WA var21:
                              break;
                           default:
                              break label54;
                        }
                     } catch (IllegalArgumentException var18) {
                        throw c<"£">(var18, -6101856060341523575L, var3);
                     }

                     WA var15 = (WA)var13;
                     if (0L >= var3) {
                        break label46;
                     }

                     try {
                        Object[] var10008 = new Object[]{null, null, null, null, var5};
                        var10008[3] = var8;
                        var10008[2] = var7;
                        var10008[1] = var6;
                        var10008[0] = var2;
                        c<"È">(var15, var10008, -6102082790351884456L, var3);
                        if (var10 == null) {
                           break label45;
                        }
                     } catch (IllegalArgumentException var17) {
                        throw c<"£">(var17, -6101856060341523575L, var3);
                     }
                  }

                  try {
                     var20 = var12;
                  } catch (IllegalArgumentException var16) {
                     throw c<"£">(var16, -6101856060341523575L, var3);
                  }
               }

               c<"È">(c<"È">((OB)var20, -6102018168800898111L, var3), var2, var6, var7, var5, -6101579475639446077L, var3);
            }

            var11++;
         }

         if (var10 != null) {
            break;
         }
      }
   }

   void q(Object[] var1) {
      float var3 = (Float)var1[1];
      long var4 = (Long)var1[0];
      float var2 = (Float)var1[2];
      var4 = a ^ var4;
      long var6 = var4 ^ 58823908990631L;
      String[] var10000 = c<"£">(367035493906014615L, var4);
      int var9 = 0;
      String[] var8 = var10000;

      while (var9 < this.j.size()) {
         Object var10 = this.j.get(var9);
         var10000 = var8;
         if (var4 > 0L) {
            label47: {
               label46: {
                  label45: {
                     label57: {
                        label43: {
                           try {
                              if (var10000 != null) {
                                 break label47;
                              }

                              var17 = var10;
                              if (0L >= var4) {
                                 break label43;
                              }

                              switch (var10) {
                                 case WA var18:
                                    break;
                                 case OB var19:
                                    break label57;
                                 default:
                                    break label46;
                              }
                           } catch (IllegalArgumentException var14) {
                              throw c<"£">(var14, 364192270309311957L, var4);
                           }

                           var17 = var10;
                        }

                        if (var4 < 1L) {
                           break label45;
                        }

                        WA var12 = (WA)var17;
                        Object[] var10006 = new Object[]{null, null, var2};
                        var10006[1] = var3;
                        var10006[0] = var6;
                        c<"È">(var12, var10006, 362898903297240252L, var4);
                        if (var8 == null) {
                           break label46;
                        }
                     }

                     var17 = var10;
                  }

                  OB var13 = (OB)var17;
                  c<"È">(c<"È">(var13, 364019727197617565L, var4), var3, var2, 365189072051977950L, var4);
               }

               var9++;
            }

            var10000 = var8;
         }

         if (var10000 != null) {
            break;
         }
      }
   }

   void T(Object[] var1) {
      long var4 = (Long)var1[1];
      float var2 = (Float)var1[0];
      boolean var3 = (Boolean)var1[2];
      var4 = a ^ var4;
      long var6 = var4 ^ 58823908990631L;
      String[] var10000 = c<"£">(3410337482676653011L, var4);
      int var9 = 0;
      String[] var8 = var10000;

      while (var9 < this.j.size()) {
         Object var10 = this.j.get(var9);
         var10000 = var8;
         if (0L <= var4) {
            label47: {
               label46: {
                  label45: {
                     label57: {
                        label43: {
                           try {
                              if (var10000 != null) {
                                 break label47;
                              }

                              var17 = var10;
                              if (var4 < 0L) {
                                 break label43;
                              }

                              switch (var10) {
                                 case WA var19:
                                    break;
                                 case OB var20:
                                    break label57;
                                 default:
                                    break label46;
                              }
                           } catch (IllegalArgumentException var14) {
                              throw c<"£">(var14, 3407489862073642897L, var4);
                           }

                           var17 = var10;
                        }

                        var18 = (WA)var17;
                        if (var4 < 0L) {
                           break label45;
                        }

                        Object var12 = var18;
                        Object[] var10006 = new Object[]{null, null, var3};
                        var10006[1] = var6;
                        var10006[0] = var2;
                        c<"È">(var12, var10006, 3410950174183437883L, var4);
                        if (var8 == null) {
                           break label46;
                        }
                     }

                     var18 = var10;
                  }

                  OB var13 = (OB)var18;
                  c<"È">(c<"È">(var13, 3410469716233050846L, var4), var2, 3407401815929253820L, var4);
                  c<"È">(c<"È">(var13, 3410469716233050846L, var4), var3, 3411125631221199565L, var4);
               }

               var9++;
            }

            var10000 = var8;
         }

         if (var10000 != null) {
            break;
         }
      }
   }

   void E(Object[] var1) {
      float var2 = (Float)var1[0];
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      long var5 = var3 ^ 58823908990631L;
      String[] var10000 = c<"£">(-1108000766733413345L, var3);
      int var8 = 0;
      String[] var7 = var10000;

      while (var8 < this.j.size()) {
         Object var9 = this.j.get(var8);
         var10000 = var7;
         if (1L <= var3) {
            label47: {
               label46: {
                  label45: {
                     label57: {
                        label43: {
                           try {
                              if (var10000 != null) {
                                 break label47;
                              }

                              var16 = var9;
                              if (var3 <= 1L) {
                                 break label43;
                              }

                              switch (var9) {
                                 case WA var18:
                                    break;
                                 case OB var19:
                                    break label57;
                                 default:
                                    break label46;
                              }
                           } catch (IllegalArgumentException var13) {
                              throw c<"£">(var13, -1115290673235480483L, var3);
                           }

                           var16 = var9;
                        }

                        var17 = (WA)var16;
                        if (var3 >= 3539970529065001178L) {
                           break label45;
                        }

                        Object var11 = var17;
                        Object[] var10005 = new Object[]{null, var5};
                        var10005[0] = var2;
                        c<"È">(var11, var10005, -1108032830874011757L, var3);
                        if (var7 == null) {
                           break label46;
                        }
                     }

                     var17 = var9;
                  }

                  OB var12 = (OB)var17;
                  c<"È">(var12, var2, -1108120409192839393L, var3);
               }

               var8++;
            }

            var10000 = var7;
         }

         if (var10000 != null) {
            break;
         }
      }
   }

   void W(Object[] var1) {
      long var3 = (Long)var1[1];
      boolean var2 = (Boolean)var1[0];
      var3 = a ^ var3;
      long var5 = var3 ^ 58823908990631L;
      String[] var10000 = c<"£">(-612532703374699521L, var3);
      int var8 = 0;
      String[] var7 = var10000;

      while (var8 < this.j.size()) {
         Object var9 = this.j.get(var8);
         var10000 = var7;
         if (1L < var3) {
            label47: {
               label46: {
                  label45: {
                     label57: {
                        label43: {
                           try {
                              if (var10000 != null) {
                                 break label47;
                              }

                              var16 = var9;
                              if (6024616247218545745L <= var3) {
                                 break label43;
                              }

                              switch (var9) {
                                 case WA var17:
                                    break;
                                 case OB var18:
                                    break label57;
                                 default:
                                    break label46;
                              }
                           } catch (IllegalArgumentException var13) {
                              throw c<"£">(var13, -619809107388778563L, var3);
                           }

                           var16 = var9;
                        }

                        if (var3 < 0L) {
                           break label45;
                        }

                        WA var11 = (WA)var16;
                        Object[] var10005 = new Object[]{null, var5};
                        var10005[0] = var2;
                        c<"È">(var11, var10005, -612890638001104624L, var3);
                        if (var7 == null) {
                           break label46;
                        }
                     }

                     var16 = var9;
                  }

                  OB var12 = (OB)var16;
                  c<"È">(var12, var2, -614274530185269779L, var3);
               }

               var8++;
            }

            var10000 = var7;
         }

         if (var10000 != null) {
            break;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   void H(Object[] var1) {
      float var2 = (Float)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var5 = var3 ^ 58823908990631L;
      String[] var10000 = c<"£">(-3766534035430658246L, var3);
      int var8 = 0;
      String[] var7 = var10000;

      while (var8 < this.j.size()) {
         Object var9 = this.j.get(var8);
         var10000 = var7;
         if (var3 >= -97787062446549444L) {
            label62: {
               label61: {
                  label60: {
                     label59: {
                        label72: {
                           label57: {
                              try {
                                 if (var10000 != null) {
                                    break label62;
                                 }

                                 var19 = var9;
                                 if (var3 < 1L) {
                                    break label57;
                                 }

                                 switch (var9) {
                                    case WA var21:
                                       break;
                                    case IA var22:
                                       break label72;
                                    case OB var23:
                                       break label60;
                                    default:
                                       break label61;
                                 }
                              } catch (IllegalArgumentException var16) {
                                 throw c<"£">(var16, -3773819233574843528L, var3);
                              }

                              var19 = var9;
                           }

                           WA var11 = (WA)var19;

                           try {
                              var10000 = var7;
                              if (0L >= var3) {
                                 break label59;
                              }

                              Object[] var10005 = new Object[]{null, var2};
                              var10005[0] = var5;
                              c<"È">(var11, var10005, -3773593414616889392L, var3);
                              if (var7 == null) {
                                 break label61;
                              }
                           } catch (IllegalArgumentException var15) {
                              throw c<"£">(var15, -3773819233574843528L, var3);
                           }
                        }

                        try {
                           var10000 = var7;
                        } catch (IllegalArgumentException var13) {
                           throw c<"£">(var13, -3773819233574843528L, var3);
                        }
                     }

                     try {
                        if (var10000 == null) {
                           break label61;
                        }
                     } catch (IllegalArgumentException var14) {
                        throw c<"£">(var14, -3773819233574843528L, var3);
                     }
                  }

                  OB var12 = (OB)var9;
                  c<"È">(var12, var2, -3773666537856133291L, var3);
               }

               var8++;
            }

            var10000 = var7;
         }

         if (var10000 != null) {
            break;
         }
      }
   }

   float C(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/WA.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 58823908990631
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w -6175296972010828084
      // 01e: lload 2
      // 01f: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: getfield a/WA.j Ljava/util/List;
      // 028: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 02d: astore 7
      // 02f: astore 6
      // 031: aload 7
      // 033: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 038: ifeq 112
      // 03b: aload 7
      // 03d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 042: astore 8
      // 044: aload 8
      // 046: dup
      // 047: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04a: pop
      // 04b: astore 9
      // 04d: bipush 0
      // 04e: istore 10
      // 050: aload 9
      // 052: aload 6
      // 054: ifnonnull 100
      // 057: iload 10
      // 059: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/WA, a/IA ]
      // 05e: lookupswitch 147 2 0 36 1 123
      // 078: ldc2_w -6172510695754601842
      // 07b: lload 2
      // 07c: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 9
      // 084: checkcast a/WA
      // 087: astore 11
      // 089: aload 11
      // 08b: lload 4
      // 08d: bipush 1
      // 08e: anewarray 4
      // 091: dup_x2
      // 092: dup_x2
      // 093: pop
      // 094: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 097: bipush 0
      // 098: swap
      // 099: aastore
      // 09a: ldc2_w -6176244317313167522
      // 09d: lload 2
      // 09e: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: fstore 12
      // 0a5: fload 12
      // 0a7: aload 6
      // 0a9: ifnonnull 0cd
      // 0ac: fconst_0
      // 0ad: fcmpl
      // 0ae: ifle 0ce
      // 0b1: goto 0be
      // 0b4: ldc2_w -6172510695754601842
      // 0b7: lload 2
      // 0b8: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: fload 12
      // 0c0: goto 0cd
      // 0c3: ldc2_w -6172510695754601842
      // 0c6: lload 2
      // 0c7: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: freturn
      // 0ce: aload 6
      // 0d0: lconst_1
      // 0d1: lload 2
      // 0d2: lcmp
      // 0d3: ifgt 10f
      // 0d6: ifnull 10d
      // 0d9: aload 6
      // 0db: lconst_0
      // 0dc: lload 2
      // 0dd: lcmp
      // 0de: ifgt 10f
      // 0e1: ifnull 10d
      // 0e4: goto 0f1
      // 0e7: ldc2_w -6172510695754601842
      // 0ea: lload 2
      // 0eb: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 8
      // 0f3: goto 100
      // 0f6: ldc2_w -6172510695754601842
      // 0f9: lload 2
      // 0fa: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: checkcast a/OB
      // 103: ldc2_w -6173861416843026891
      // 106: lload 2
      // 107: invokedynamic È (Ljava/lang/Object;JJ)F bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: freturn
      // 10d: aload 6
      // 10f: ifnull 031
      // 112: fconst_0
      // 113: freturn
      // try (39 -> 45): 45 java/lang/IllegalArgumentException
      // try (67 -> 73): 74 java/lang/IllegalArgumentException
      // try (70 -> 79): 80 java/lang/IllegalArgumentException
      // try (85 -> 97): 98 java/lang/IllegalArgumentException
      // try (91 -> 103): 104 java/lang/IllegalArgumentException
   }

   float Q(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/WA.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 58823908990631
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w -3960084099850850934
      // 01e: lload 2
      // 01f: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: getfield a/WA.j Ljava/util/List;
      // 028: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 02d: astore 7
      // 02f: astore 6
      // 031: aload 7
      // 033: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 038: ifeq 112
      // 03b: aload 7
      // 03d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 042: astore 8
      // 044: aload 8
      // 046: dup
      // 047: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04a: pop
      // 04b: astore 9
      // 04d: bipush 0
      // 04e: istore 10
      // 050: aload 9
      // 052: aload 6
      // 054: ifnonnull 100
      // 057: iload 10
      // 059: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/WA, a/IA ]
      // 05e: lookupswitch 147 2 0 36 1 123
      // 078: ldc2_w -3958432793230898744
      // 07b: lload 2
      // 07c: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 9
      // 084: checkcast a/WA
      // 087: astore 11
      // 089: aload 11
      // 08b: lload 4
      // 08d: bipush 1
      // 08e: anewarray 4
      // 091: dup_x2
      // 092: dup_x2
      // 093: pop
      // 094: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 097: bipush 0
      // 098: swap
      // 099: aastore
      // 09a: ldc2_w -3960390861163499338
      // 09d: lload 2
      // 09e: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: fstore 12
      // 0a5: fload 12
      // 0a7: aload 6
      // 0a9: ifnonnull 0cd
      // 0ac: fconst_0
      // 0ad: fcmpl
      // 0ae: ifle 0ce
      // 0b1: goto 0be
      // 0b4: ldc2_w -3958432793230898744
      // 0b7: lload 2
      // 0b8: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: fload 12
      // 0c0: goto 0cd
      // 0c3: ldc2_w -3958432793230898744
      // 0c6: lload 2
      // 0c7: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: freturn
      // 0ce: aload 6
      // 0d0: lconst_1
      // 0d1: lload 2
      // 0d2: lcmp
      // 0d3: ifgt 10f
      // 0d6: ifnull 10d
      // 0d9: aload 6
      // 0db: lload 2
      // 0dc: lconst_1
      // 0dd: lcmp
      // 0de: ifle 10f
      // 0e1: ifnull 10d
      // 0e4: goto 0f1
      // 0e7: ldc2_w -3958432793230898744
      // 0ea: lload 2
      // 0eb: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 8
      // 0f3: goto 100
      // 0f6: ldc2_w -3958432793230898744
      // 0f9: lload 2
      // 0fa: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: checkcast a/OB
      // 103: ldc2_w -3960492844918743898
      // 106: lload 2
      // 107: invokedynamic È (Ljava/lang/Object;JJ)F bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: freturn
      // 10d: aload 6
      // 10f: ifnull 031
      // 112: fconst_0
      // 113: freturn
      // try (39 -> 45): 45 java/lang/IllegalArgumentException
      // try (67 -> 73): 74 java/lang/IllegalArgumentException
      // try (70 -> 79): 80 java/lang/IllegalArgumentException
      // try (85 -> 97): 98 java/lang/IllegalArgumentException
      // try (91 -> 103): 104 java/lang/IllegalArgumentException
   }

   private int w(Object[] param1) {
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
      // 0c: getstatic a/WA.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 58823908990631
      // 17: lxor
      // 18: lstore 4
      // 1a: dup2
      // 1b: ldc2_w 105925099049876
      // 1e: lxor
      // 1f: lstore 6
      // 21: pop2
      // 22: ldc2_w 8264056191754311215
      // 25: lload 2
      // 26: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 8
      // 2d: aload 0
      // 2e: aload 8
      // 30: ifnonnull 63
      // 33: getfield a/WA.u La/WA;
      // 36: ldc2_w -8156450984414170000
      // 39: lload 2
      // 3a: lcmp
      // 3b: ifgt 60
      // 3e: ifnonnull 5f
      // 41: goto 4e
      // 44: ldc2_w 8265782572607517293
      // 47: lload 2
      // 48: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: getfield a/WA.M I
      // 52: goto 9e
      // 55: ldc2_w 8265782572607517293
      // 58: lload 2
      // 59: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: getfield a/WA.u La/WA;
      // 63: lload 4
      // 65: bipush 1
      // 66: anewarray 4
      // 69: dup_x2
      // 6a: dup_x2
      // 6b: pop
      // 6c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6f: bipush 0
      // 70: swap
      // 71: aastore
      // 72: ldc2_w 8264242461419785413
      // 75: lload 2
      // 76: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: aload 0
      // 7c: getfield a/WA.u La/WA;
      // 7f: aload 0
      // 80: lload 6
      // 82: bipush 2
      // 83: anewarray 4
      // 86: dup_x2
      // 87: dup_x2
      // 88: pop
      // 89: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8c: bipush 1
      // 8d: swap
      // 8e: aastore
      // 8f: dup_x1
      // 90: swap
      // 91: bipush 0
      // 92: swap
      // 93: aastore
      // 94: ldc2_w 8266126661300996537
      // 97: lload 2
      // 98: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: iadd
      // 9e: ireturn
      // try (26 -> 35): 36 java/lang/IllegalArgumentException
      // try (29 -> 43): 43 java/lang/IllegalArgumentException
   }

   private int h(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/WA.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 17602712296355
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w -3407389821860727754
      // 01e: lload 2
      // 01f: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 6
      // 026: getstatic a/WA.q Z
      // 029: aload 6
      // 02b: ifnonnull 105
      // 02e: ifne 101
      // 031: goto 03e
      // 034: ldc2_w -3410171441080627084
      // 037: lload 2
      // 038: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: aload 0
      // 03f: aload 6
      // 041: ifnonnull 102
      // 044: goto 051
      // 047: ldc2_w -3410171441080627084
      // 04a: lload 2
      // 04b: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: getfield a/WA.Y I
      // 054: aload 0
      // 055: aload 0
      // 056: getfield a/WA.j Ljava/util/List;
      // 059: invokeinterface java/util/List.size ()I 1
      // 05e: lload 4
      // 060: dup2_x1
      // 061: pop2
      // 062: bipush 2
      // 063: anewarray 4
      // 066: dup_x1
      // 067: swap
      // 068: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06b: bipush 1
      // 06c: swap
      // 06d: aastore
      // 06e: dup_x2
      // 06f: dup_x2
      // 070: pop
      // 071: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 074: bipush 0
      // 075: swap
      // 076: aastore
      // 077: ldc2_w -3410968188391647124
      // 07a: lload 2
      // 07b: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: if_icmpeq 101
      // 083: goto 090
      // 086: ldc2_w -3410171441080627084
      // 089: lload 2
      // 08a: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: new java/lang/AssertionError
      // 093: dup
      // 094: aload 0
      // 095: getfield a/WA.Y I
      // 098: aload 0
      // 099: aload 0
      // 09a: getfield a/WA.j Ljava/util/List;
      // 09d: invokeinterface java/util/List.size ()I 1
      // 0a2: lload 4
      // 0a4: dup2_x1
      // 0a5: pop2
      // 0a6: bipush 2
      // 0a7: anewarray 4
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0af: bipush 1
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x2
      // 0b3: dup_x2
      // 0b4: pop
      // 0b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b8: bipush 0
      // 0b9: swap
      // 0ba: aastore
      // 0bb: ldc2_w -3410968188391647124
      // 0be: lload 2
      // 0bf: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: sipush 19312
      // 0c7: ldc2_w 4240581865254604950
      // 0ca: lload 2
      // 0cb: lxor
      // 0cc: invokedynamic e (IJ)Ljava/lang/String; bsm=a/WA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: dup_x2
      // 0d2: pop
      // 0d3: sipush 4729
      // 0d6: ldc2_w 6134096985754798490
      // 0d9: lload 2
      // 0da: lxor
      // 0db: invokedynamic e (IJ)Ljava/lang/String; bsm=a/WA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: swap
      // 0e1: sipush 4504
      // 0e4: ldc2_w 4417931285638777469
      // 0e7: lload 2
      // 0e8: lxor
      // 0e9: invokedynamic e (IJ)Ljava/lang/String; bsm=a/WA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // 0f3: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 0f6: athrow
      // 0f7: ldc2_w -3410171441080627084
      // 0fa: lload 2
      // 0fb: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 0
      // 102: getfield a/WA.Y I
      // 105: ireturn
      // try (22 -> 26): 27 java/lang/IllegalArgumentException
      // try (25 -> 34): 35 java/lang/IllegalArgumentException
      // try (31 -> 66): 67 java/lang/IllegalArgumentException
      // try (39 -> 121): 121 java/lang/IllegalArgumentException
   }

   private void j(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: pop
      // 17: getstatic a/WA.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w -2587435042848982889
      // 20: lload 2
      // 21: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 0
      // 27: astore 6
      // 29: astore 5
      // 2b: iload 4
      // 2d: ifeq c4
      // 30: aload 6
      // 32: lconst_0
      // 33: lload 2
      // 34: lcmp
      // 35: ifge 68
      // 38: aload 5
      // 3a: ifnonnull 68
      // 3d: ifnull c4
      // 40: goto 4d
      // 43: ldc2_w -2590216644587021099
      // 46: lload 2
      // 47: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 6
      // 4f: dup
      // 50: getfield a/WA.Y I
      // 53: iload 4
      // 55: iadd
      // 56: putfield a/WA.Y I
      // 59: aload 6
      // 5b: goto 68
      // 5e: ldc2_w -2590216644587021099
      // 61: lload 2
      // 62: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 5
      // 6a: lload 2
      // 6b: lconst_1
      // 6c: lcmp
      // 6d: ifle 97
      // 70: ifnonnull 95
      // 73: getfield a/WA.L Z
      // 76: ifne ad
      // 79: goto 86
      // 7c: ldc2_w -2590216644587021099
      // 7f: lload 2
      // 80: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 6
      // 88: goto 95
      // 8b: ldc2_w -2590216644587021099
      // 8e: lload 2
      // 8f: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: aload 5
      // 97: ifnonnull bd
      // 9a: getfield a/WA.t Z
      // 9d: ifeq b8
      // a0: goto ad
      // a3: ldc2_w -2590216644587021099
      // a6: lload 2
      // a7: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: return
      // ae: ldc2_w -2590216644587021099
      // b1: lload 2
      // b2: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: athrow
      // b8: aload 6
      // ba: getfield a/WA.u La/WA;
      // bd: astore 6
      // bf: aload 5
      // c1: ifnull 2b
      // c4: lload 2
      // c5: lconst_0
      // c6: lcmp
      // c7: ifle bf
      // ca: return
      // try (26 -> 34): 35 java/lang/IllegalArgumentException
      // try (33 -> 46): 47 java/lang/IllegalArgumentException
      // try (51 -> 59): 60 java/lang/IllegalArgumentException
      // try (57 -> 65): 66 java/lang/IllegalArgumentException
      // try (70 -> 74): 75 java/lang/IllegalArgumentException
      // try (72 -> 80): 80 java/lang/IllegalArgumentException
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   int s(Object[] var1) {
      long var3 = (Long)var1[1];
      Object var2 = var1[0];
      var3 = a ^ var3;
      String[] var10000 = c<"£">(7355944659660374677L, var3);
      int var6 = 0;
      String[] var5 = var10000;

      label27:
      while (var6 < this.j.size() || var3 < 0L) {
         do {
            try {
               if (this.j.get(var6) == var2) {
                  return var6;
               }
            } catch (IllegalArgumentException var7) {
               throw c<"£">(var7, 7354297477081442007L, var3);
            }

            var6++;
            if (var5 == null) {
               continue label27;
            }
         } while (var3 < 0L);

         String.valueOf(var2);
         throw new IllegalArgumentException((String)null);
      }

      String.valueOf(var2);
      throw new IllegalArgumentException((String)null);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int N(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 33323055755400L;
      String[] var10000 = c<"£">(1563488496192024882L, var2);
      int var8 = 0;
      String[] var7 = var10000;
      int var9 = 0;

      label28:
      while (true) {
         if (var9 < var4) {
            var11 = var8;
            if (0L <= var2) {
               if (var7 != null) {
                  break;
               }

               var11 = var8 + c<"£">(new Object[]{var5, this.j.get(var9)}, 1561765410378271785L, var2);
            }

            var8 = var11;
            var9++;
            if (var7 == null) {
               continue;
            }
         }

         while (var2 <= 0L) {
            var9++;
            if (var7 == null) {
               continue label28;
            }
         }

         var11 = var8;
         break;
      }

      return var11;
   }

   private int A(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/WA
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/WA.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 61892655454886
      // 01e: lxor
      // 01f: lstore 5
      // 021: pop2
      // 022: ldc2_w -4639685611237156068
      // 025: lload 3
      // 026: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 7
      // 02d: aload 0
      // 02e: getfield a/WA.j Ljava/util/List;
      // 031: invokeinterface java/util/List.isEmpty ()Z 1
      // 036: aload 7
      // 038: ifnonnull 08f
      // 03b: ifne 08e
      // 03e: goto 04b
      // 041: ldc2_w -4645849347014557858
      // 044: lload 3
      // 045: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 0
      // 04c: aload 7
      // 04e: ifnonnull 085
      // 051: goto 05e
      // 054: ldc2_w -4645849347014557858
      // 057: lload 3
      // 058: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: getfield a/WA.j Ljava/util/List;
      // 061: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 066: aload 2
      // 067: if_acmpne 08e
      // 06a: goto 077
      // 06d: ldc2_w -4645849347014557858
      // 070: lload 3
      // 071: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 0
      // 078: goto 085
      // 07b: ldc2_w -4645849347014557858
      // 07e: lload 3
      // 07f: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: getfield a/WA.Y I
      // 088: aload 2
      // 089: getfield a/WA.Y I
      // 08c: isub
      // 08d: ireturn
      // 08e: bipush 0
      // 08f: istore 8
      // 091: bipush 0
      // 092: istore 9
      // 094: iload 9
      // 096: aload 0
      // 097: getfield a/WA.j Ljava/util/List;
      // 09a: invokeinterface java/util/List.size ()I 1
      // 09f: if_icmpge 106
      // 0a2: aload 0
      // 0a3: getfield a/WA.j Ljava/util/List;
      // 0a6: iload 9
      // 0a8: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0ad: astore 10
      // 0af: aload 7
      // 0b1: lload 3
      // 0b2: lconst_0
      // 0b3: lcmp
      // 0b4: iflt 103
      // 0b7: ifnonnull 101
      // 0ba: aload 10
      // 0bc: aload 2
      // 0bd: if_acmpne 0da
      // 0c0: goto 0cd
      // 0c3: ldc2_w -4645849347014557858
      // 0c6: lload 3
      // 0c7: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: iload 8
      // 0cf: ireturn
      // 0d0: ldc2_w -4645849347014557858
      // 0d3: lload 3
      // 0d4: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: iload 8
      // 0dc: lload 5
      // 0de: aload 10
      // 0e0: bipush 2
      // 0e1: anewarray 4
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: bipush 1
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x2
      // 0ea: dup_x2
      // 0eb: pop
      // 0ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ef: bipush 0
      // 0f0: swap
      // 0f1: aastore
      // 0f2: ldc2_w -4646967862159841785
      // 0f5: lload 3
      // 0f6: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: iadd
      // 0fc: istore 8
      // 0fe: iinc 9 1
      // 101: aload 7
      // 103: ifnull 094
      // 106: new java/lang/IllegalStateException
      // 109: dup
      // 10a: aconst_null
      // 10b: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 10e: ldc2_w -4770749028702640180
      // 111: lload 3
      // 112: lcmp
      // 113: ifgt 0ad
      // 116: athrow
      // try (27 -> 33): 34 java/lang/IllegalArgumentException
      // try (32 -> 41): 42 java/lang/IllegalArgumentException
      // try (38 -> 50): 51 java/lang/IllegalArgumentException
      // try (46 -> 56): 57 java/lang/IllegalArgumentException
      // try (80 -> 89): 90 java/lang/IllegalArgumentException
      // try (86 -> 96): 96 java/lang/IllegalArgumentException
   }

   private void e(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 82853181579432L;
      long var6 = var2 ^ 10801614129935L;
      Object[] var10004 = new Object[]{null, c<"È">(this, new Object[]{var4}, -8304916570687687990L, var2)};
      var10004[0] = var6;
      c<"È">(this, var10004, -8311853131579778042L, var2);
   }

   private void k(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: getstatic a/WA.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 58823908990631
      // 022: lxor
      // 023: lstore 5
      // 025: pop2
      // 026: ldc2_w 1803852017882987912
      // 029: lload 2
      // 02a: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: bipush 0
      // 030: istore 8
      // 032: astore 7
      // 034: iload 8
      // 036: aload 0
      // 037: getfield a/WA.j Ljava/util/List;
      // 03a: invokeinterface java/util/List.size ()I 1
      // 03f: if_icmpge 113
      // 042: aload 0
      // 043: getfield a/WA.j Ljava/util/List;
      // 046: iload 8
      // 048: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 04d: dup
      // 04e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 051: pop
      // 052: astore 9
      // 054: bipush 0
      // 055: istore 10
      // 057: aload 9
      // 059: aload 7
      // 05b: ifnonnull 099
      // 05e: iload 10
      // 060: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/WA, a/IA ]
      // 065: lookupswitch 137 2 0 37 1 104
      // 080: ldc2_w 1806708696152660426
      // 083: lload 2
      // 084: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 9
      // 08c: goto 099
      // 08f: ldc2_w 1806708696152660426
      // 092: lload 2
      // 093: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: checkcast a/WA
      // 09c: astore 11
      // 09e: aload 7
      // 0a0: lconst_1
      // 0a1: lload 2
      // 0a2: lcmp
      // 0a3: ifgt 110
      // 0a6: aload 11
      // 0a8: lload 5
      // 0aa: iload 4
      // 0ac: bipush 2
      // 0ad: anewarray 4
      // 0b0: dup_x1
      // 0b1: swap
      // 0b2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b5: bipush 1
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x2
      // 0b9: dup_x2
      // 0ba: pop
      // 0bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: ldc2_w 1805488044901697966
      // 0c4: lload 2
      // 0c5: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ifnull 10b
      // 0cd: aload 9
      // 0cf: checkcast a/IA
      // 0d2: astore 12
      // 0d4: lload 2
      // 0d5: lconst_1
      // 0d6: lcmp
      // 0d7: iflt 10e
      // 0da: aload 7
      // 0dc: aload 0
      // 0dd: getfield a/WA.e La/OB;
      // 0e0: aload 12
      // 0e2: ldc2_w 1804068704092437073
      // 0e5: lload 2
      // 0e6: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ifnull 10b
      // 0ee: aload 0
      // 0ef: getfield a/WA.e La/OB;
      // 0f2: iload 4
      // 0f4: ldc2_w 1804617429518376387
      // 0f7: lload 2
      // 0f8: invokedynamic È (Ljava/lang/Object;IJJ)La/OB; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: pop
      // 0fe: goto 10b
      // 101: ldc2_w 1806708696152660426
      // 104: lload 2
      // 105: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: iinc 8 1
      // 10e: aload 7
      // 110: ifnull 034
      // 113: return
      // try (45 -> 51): 51 java/lang/IllegalArgumentException
      // try (48 -> 56): 57 java/lang/IllegalArgumentException
      // try (97 -> 112): 113 java/lang/IllegalArgumentException
   }

   private void D(Object[] param1) {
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
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: pop
      // 016: getstatic a/WA.a J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 58823908990631
      // 021: lxor
      // 022: lstore 5
      // 024: pop2
      // 025: ldc2_w -1921180728445402666
      // 028: lload 3
      // 029: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: bipush 0
      // 02f: istore 8
      // 031: astore 7
      // 033: iload 8
      // 035: aload 0
      // 036: getfield a/WA.j Ljava/util/List;
      // 039: invokeinterface java/util/List.size ()I 1
      // 03e: if_icmpge 113
      // 041: aload 0
      // 042: getfield a/WA.j Ljava/util/List;
      // 045: iload 8
      // 047: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 04c: dup
      // 04d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 050: pop
      // 051: astore 9
      // 053: bipush 0
      // 054: istore 10
      // 056: aload 9
      // 058: aload 7
      // 05a: ifnonnull 099
      // 05d: iload 10
      // 05f: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/WA, a/IA ]
      // 064: lookupswitch 139 2 0 38 1 104
      // 080: ldc2_w -1923953584422050412
      // 083: lload 3
      // 084: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 9
      // 08c: goto 099
      // 08f: ldc2_w -1923953584422050412
      // 092: lload 3
      // 093: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: checkcast a/WA
      // 09c: astore 11
      // 09e: lload 3
      // 09f: lconst_0
      // 0a0: lcmp
      // 0a1: iflt 10e
      // 0a4: aload 7
      // 0a6: aload 11
      // 0a8: iload 2
      // 0a9: lload 5
      // 0ab: bipush 2
      // 0ac: anewarray 4
      // 0af: dup_x2
      // 0b0: dup_x2
      // 0b1: pop
      // 0b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b5: bipush 1
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bd: bipush 0
      // 0be: swap
      // 0bf: aastore
      // 0c0: ldc2_w -1923620637066911612
      // 0c3: lload 3
      // 0c4: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ifnull 10b
      // 0cc: aload 9
      // 0ce: checkcast a/IA
      // 0d1: astore 12
      // 0d3: aload 7
      // 0d5: lload 3
      // 0d6: ldc2_w -3633989292953237377
      // 0d9: lcmp
      // 0da: iflt 110
      // 0dd: aload 0
      // 0de: getfield a/WA.e La/OB;
      // 0e1: aload 12
      // 0e3: ldc2_w -1923358593716118608
      // 0e6: lload 3
      // 0e7: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ifnull 10b
      // 0ef: aload 0
      // 0f0: getfield a/WA.e La/OB;
      // 0f3: iload 2
      // 0f4: ldc2_w -1922595095984787486
      // 0f7: lload 3
      // 0f8: invokedynamic È (Ljava/lang/Object;IJJ)La/OB; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: pop
      // 0fe: goto 10b
      // 101: ldc2_w -1923953584422050412
      // 104: lload 3
      // 105: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: iinc 8 1
      // 10e: aload 7
      // 110: ifnull 033
      // 113: return
      // try (45 -> 51): 51 java/lang/IllegalArgumentException
      // try (48 -> 56): 57 java/lang/IllegalArgumentException
      // try (93 -> 112): 113 java/lang/IllegalArgumentException
   }

   private int R(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: pop
      // 016: getstatic a/WA.a J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 58823908990631
      // 021: lxor
      // 022: lstore 5
      // 024: pop2
      // 025: iload 2
      // 026: istore 8
      // 028: ldc2_w -5625011195357964945
      // 02b: lload 3
      // 02c: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: bipush 0
      // 032: istore 9
      // 034: astore 7
      // 036: iload 9
      // 038: aload 0
      // 039: getfield a/WA.j Ljava/util/List;
      // 03c: invokeinterface java/util/List.size ()I 1
      // 041: if_icmpge 1ee
      // 044: aload 0
      // 045: getfield a/WA.j Ljava/util/List;
      // 048: iload 9
      // 04a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 04f: astore 10
      // 051: aload 10
      // 053: dup
      // 054: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 057: pop
      // 058: astore 11
      // 05a: bipush 0
      // 05b: aload 7
      // 05d: ifnonnull 1f0
      // 060: istore 12
      // 062: aload 11
      // 064: aload 7
      // 066: ifnonnull 164
      // 069: iload 12
      // 06b: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/WA, a/IA ]
      // 070: lookupswitch 229 2 0 38 1 96
      // 08c: ldc2_w -5623355221970816723
      // 08f: lload 3
      // 090: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 11
      // 098: checkcast a/WA
      // 09b: astore 13
      // 09d: aload 7
      // 09f: lload 3
      // 0a0: ldc2_w 2447108883895644973
      // 0a3: lcmp
      // 0a4: ifgt 1eb
      // 0a7: aload 13
      // 0a9: lload 5
      // 0ab: iload 8
      // 0ad: bipush 2
      // 0ae: anewarray 4
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b6: bipush 1
      // 0b7: swap
      // 0b8: aastore
      // 0b9: dup_x2
      // 0ba: dup_x2
      // 0bb: pop
      // 0bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bf: bipush 0
      // 0c0: swap
      // 0c1: aastore
      // 0c2: ldc2_w -5625472651343747807
      // 0c5: lload 3
      // 0c6: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: istore 8
      // 0cd: ifnull 1e6
      // 0d0: aload 11
      // 0d2: checkcast a/IA
      // 0d5: astore 14
      // 0d7: lconst_0
      // 0d8: lload 3
      // 0d9: lcmp
      // 0da: ifgt 14a
      // 0dd: aload 7
      // 0df: ifnonnull 14a
      // 0e2: aload 14
      // 0e4: lload 3
      // 0e5: lconst_1
      // 0e6: lcmp
      // 0e7: iflt 132
      // 0ea: ldc2_w -5626179627334897226
      // 0ed: lload 3
      // 0ee: invokedynamic È (Ljava/lang/Object;JJ)La/OB; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: aload 0
      // 0f4: getfield a/WA.e La/OB;
      // 0f7: if_acmpne 12e
      // 0fa: goto 107
      // 0fd: ldc2_w -5623355221970816723
      // 100: lload 3
      // 101: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 0
      // 108: getfield a/WA.e La/OB;
      // 10b: aload 14
      // 10d: ldc2_w -5624959415352530477
      // 110: lload 3
      // 111: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: lload 3
      // 117: lconst_1
      // 118: lcmp
      // 119: iflt 1e9
      // 11c: aload 7
      // 11e: ifnull 1e6
      // 121: goto 12e
      // 124: ldc2_w -5623355221970816723
      // 127: lload 3
      // 128: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: aload 0
      // 12f: getfield a/WA.e La/OB;
      // 132: aload 14
      // 134: ldc2_w -5624519705685821239
      // 137: lload 3
      // 138: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: goto 14a
      // 140: ldc2_w -5623355221970816723
      // 143: lload 3
      // 144: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: aload 7
      // 14c: lload 3
      // 14d: lconst_0
      // 14e: lcmp
      // 14f: ifle 1eb
      // 152: ifnull 1e6
      // 155: aload 10
      // 157: goto 164
      // 15a: ldc2_w -5623355221970816723
      // 15d: lload 3
      // 15e: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: checkcast a/OB
      // 167: astore 15
      // 169: aload 15
      // 16b: lconst_0
      // 16c: lload 3
      // 16d: lcmp
      // 16e: ifge 17f
      // 171: aload 7
      // 173: ifnonnull 1d6
      // 176: ldc2_w -5624779773560274985
      // 179: lload 3
      // 17a: invokedynamic È (Ljava/lang/Object;JJ)La/OB; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: lconst_1
      // 180: lload 3
      // 181: lcmp
      // 182: ifge 1c9
      // 185: aload 0
      // 186: getfield a/WA.e La/OB;
      // 189: if_acmpne 1c5
      // 18c: goto 199
      // 18f: ldc2_w -5623355221970816723
      // 192: lload 3
      // 193: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: aload 0
      // 19a: getfield a/WA.e La/OB;
      // 19d: aload 15
      // 19f: iload 8
      // 1a1: iinc 8 1
      // 1a4: ldc2_w -5627182463519296776
      // 1a7: lload 3
      // 1a8: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: lload 3
      // 1ae: lconst_0
      // 1af: lcmp
      // 1b0: ifle 1e9
      // 1b3: aload 7
      // 1b5: ifnull 1e6
      // 1b8: goto 1c5
      // 1bb: ldc2_w -5623355221970816723
      // 1be: lload 3
      // 1bf: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: aload 0
      // 1c6: getfield a/WA.e La/OB;
      // 1c9: goto 1d6
      // 1cc: ldc2_w -5623355221970816723
      // 1cf: lload 3
      // 1d0: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: athrow
      // 1d6: iload 8
      // 1d8: iinc 8 1
      // 1db: aload 15
      // 1dd: ldc2_w -5622936335143975946
      // 1e0: lload 3
      // 1e1: invokedynamic È (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: iinc 9 1
      // 1e9: aload 7
      // 1eb: ifnull 036
      // 1ee: iload 8
      // 1f0: ireturn
      // try (51 -> 57): 57 java/lang/IllegalArgumentException
      // try (99 -> 112): 113 java/lang/IllegalArgumentException
      // try (101 -> 129): 130 java/lang/IllegalArgumentException
      // try (117 -> 140): 141 java/lang/IllegalArgumentException
      // try (145 -> 152): 153 java/lang/IllegalArgumentException
      // try (159 -> 176): 177 java/lang/IllegalArgumentException
      // try (166 -> 195): 196 java/lang/IllegalArgumentException
      // try (181 -> 202): 203 java/lang/IllegalArgumentException
   }

   private static int b(Object[] param0) {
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
      // 0e: astore 3
      // 0f: pop
      // 10: getstatic a/WA.a J
      // 13: lload 1
      // 14: lxor
      // 15: lstore 1
      // 16: ldc2_w -4927629248887595235
      // 19: lload 1
      // 1a: invokedynamic £ (JJ)[Ljava/lang/String; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: aload 3
      // 20: dup
      // 21: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 24: pop
      // 25: astore 5
      // 27: astore 4
      // 29: bipush 0
      // 2a: istore 6
      // 2c: aload 5
      // 2e: aload 4
      // 30: ifnonnull 6d
      // 33: iload 6
      // 35: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/WA, a/IA ]
      // 3a: lookupswitch 68 2 0 36 1 64
      // 54: ldc2_w -4933784201540764833
      // 57: lload 1
      // 58: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 5
      // 60: goto 6d
      // 63: ldc2_w -4933784201540764833
      // 66: lload 1
      // 67: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: checkcast a/WA
      // 70: astore 7
      // 72: aload 7
      // 74: getfield a/WA.Y I
      // 77: goto 7f
      // 7a: bipush 0
      // 7b: goto 7f
      // 7e: bipush 1
      // 7f: ireturn
      // try (27 -> 33): 33 java/lang/IllegalArgumentException
      // try (30 -> 38): 39 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var11 = a ^ 51251320864616L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[6];
      int var18 = 0;
      String var17 = "o\u0013Èç¹ò-Ë×îþå\u0099|&Äo\u00806É;p¡[\u0005\u0017 ¯ç=9ë9\u0082e\u0000\u0018¼á\u00809\u0018uØÒ\u0099-9\u009a\u009b`\u0013\u000e\u0081ïZl¾ßiyf½\u00ad\u000fâ¶\u0094Ù\u000f¬|\\ÌÓÎÿø\u0096d1'\rÎÅ[Ó\u0087(2\u00ad=Z\u009fo%Ð®[i\u00996\u0017\u0092\u0002\u008aÇ\u0007)\u0001!\u0080Âr´~)a\u008dæÒá}\bû}u×?\u0010ÿ$cçÐ9àô³\u0091õÕÎQ\u0087¯\u0010ºã\bmïÎ\u0083XÏ\u0089\u0080EÂ\u0018pP";
      int var19 = "o\u0013Èç¹ò-Ë×îþå\u0099|&Äo\u00806É;p¡[\u0005\u0017 ¯ç=9ë9\u0082e\u0000\u0018¼á\u00809\u0018uØÒ\u0099-9\u009a\u009b`\u0013\u000e\u0081ïZl¾ßiyf½\u00ad\u000fâ¶\u0094Ù\u000f¬|\\ÌÓÎÿø\u0096d1'\rÎÅ[Ó\u0087(2\u00ad=Z\u009fo%Ð®[i\u00996\u0017\u0092\u0002\u008aÇ\u0007)\u0001!\u0080Âr´~)a\u008dæÒá}\bû}u×?\u0010ÿ$cçÐ9àô³\u0091õÕÎQ\u0087¯\u0010ºã\bmïÎ\u0083XÏ\u0089\u0080EÂ\u0018pP"
         .length();
      char var16 = 'X';
      int var25 = -1;

      label69:
      while (true) {
         String var26 = var17.substring(++var25, var25 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var26.getBytes("ISO-8859-1"));
            String var38 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var38;
                  if ((var25 += var16) >= var19) {
                     b = var20;
                     c = new ConcurrentHashMap();
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "9kHE>3Ëy\u00ad¨;±\u0092g÷u\u008cÉ\u0082\u0005\u009d\u001f\u0012Ü\u008f¥ÓzQr^Z";
                     int var5 = "9kHE>3Ëy\u00ad¨;±\u0092g÷u\u008cÉ\u0082\u0005\u009d\u001f\u0012Ü\u008f¥ÓzQr^Z".length();
                     byte var2 = 0;

                     label51:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var29 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var29[var10001] = var47;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new ConcurrentHashMap();

                                    label40: {
                                       try {
                                          if (!WA.class.desiredAssertionStatus()) {
                                             var30 = true;
                                             break label40;
                                          }
                                       } catch (IllegalArgumentException var22) {
                                          throw a(var22);
                                       }

                                       var30 = false;
                                    }

                                    q = var30;
                                    return;
                                 }
                                 break;
                              default:
                                 var29[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label51;
                                 }

                                 var4 = "ÂqDÓ9[\b\u0014i³A\u0098x¨ÎÐ";
                                 var5 = "ÂqDÓ9[\b\u0014i³A\u0098x¨ÎÐ".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var29 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var25);
                  break;
               default:
                  var20[var18++] = var38;
                  if ((var25 += var16) < var19) {
                     var16 = var17.charAt(var25);
                     continue label69;
                  }

                  var17 = "ÉÖ¸\u0002]F\u0095,Í\u0005=z½ÓÐòfÖíë9O.¢ 3qç¾H¢\u007få\u0000\f\u0088\u0084eþ J.n7B¨]l¯ÕËQ$\"\u0091Âr";
                  var19 = "ÉÖ¸\u0002]F\u0095,Í\u0005=z½ÓÐòfÖíë9O.¢ 3qç¾H¢\u007få\u0000\f\u0088\u0084eþ J.n7B¨]l¯ÕËQ$\"\u0091Âr".length();
                  var16 = 24;
                  var25 = -1;
            }

            var26 = var17.substring(++var25, var25 + var16);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19291;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/WA", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/WA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10777;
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/WA", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/WA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 29;
         case 2 -> 17;
         case 3 -> 47;
         case 4 -> 35;
         case 5 -> 30;
         case 6 -> 5;
         case 7 -> 52;
         case 8 -> 49;
         case 9 -> 39;
         case 10 -> 7;
         case 11 -> 60;
         case 12 -> 36;
         case 13 -> 58;
         case 14 -> 23;
         case 15 -> 63;
         case 16 -> 61;
         case 17 -> 42;
         case 18 -> 0;
         case 19 -> 62;
         case 20 -> 16;
         case 21 -> 37;
         case 22 -> 38;
         case 23 -> 20;
         case 24 -> 31;
         case 25 -> 24;
         case 26 -> 48;
         case 27 -> 8;
         case 28 -> 9;
         case 29 -> 11;
         case 30 -> 54;
         case 31 -> 56;
         case 32 -> 6;
         case 33 -> 1;
         case 34 -> 51;
         case 35 -> 27;
         case 36 -> 3;
         case 37 -> 28;
         case 38 -> 40;
         case 39 -> 50;
         case 40 -> 43;
         case 41 -> 34;
         case 42 -> 12;
         case 43 -> 18;
         case 44 -> 53;
         case 45 -> 25;
         case 46 -> 22;
         case 47 -> 21;
         case 48 -> 57;
         case 49 -> 14;
         case 50 -> 32;
         case 51 -> 19;
         case 52 -> 59;
         case 53 -> 2;
         case 54 -> 15;
         case 55 -> 41;
         case 56 -> 13;
         case 57 -> 44;
         case 58 -> 10;
         case 59 -> 46;
         case 60 -> 26;
         case 61 -> 4;
         case 62 -> 45;
         default -> 55;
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

   private static void a() {
      i[0] = "\u000b\u0002f\u0016";
      i[1] = "\u001b\u001aN\u00031ln:E\f #\u0013\"V\u000b)j{";
      i[2] = "\\p$R";
      i[3] = "\u001aKVf]g\u0011DG):g\u001cOGf\u001fJ\u0002MUj\u0016e\u0004oXd\u0016{\u0004COi";
      i[4] = "\u0013s\u0001>\u0012\tfS\n1\u0003F\u0007]\u0001:\u0007\u001cs";
      i[5] = void.class;
      k[5] = "java/lang/Void";
      i[6] = ";qB\u0007\u0011qNQI\b\u0000>/_B\u0003\u0004d[";
      i[7] = int.class;
      k[7] = "java/lang/Integer";
      i[8] = "\t\u0005d%jf|%o*{)\u001d+d!\u007fsi";
      i[9] = "f\u0013A\"";
      i[10] = "D&i\u0017";
      i[11] = ".y\"pc:[Y)\u007fru:W\"tv/N";
      i[12] = "/TWy\u00162Zt\\v\u0007};zW}\u0003'O";
      i[13] = boolean.class;
      k[13] = "java/lang/Boolean";
      i[14] = "\u0002^.\u0012hjw~%\u001dy%\u0016p.\u0016}\u007fb";
      i[15] = float.class;
      k[15] = "java/lang/Float";
      i[16] = "-Pay\u001a+Xpjv\u000bd9~a}\u000f>M";
      i[17] = "p\fU\u0003\u0006s\u0005,^\f\u0017<d\"U\u0007\u0013f\u0010";
      i[18] = "ckb(EG\u0016Ki'T\bwEb,PR\u0003";
      i[19] = "CYkI^66y`FOyWwkMK##";
      i[20] = "\u0007aPiDIrA[fU\u0006\u0013OPmQ\\g";
      i[21] = "`Bzc";
      i[22] = "T1/\u0000\u0001K!\u0011$\u000f\u0010\u0004@\u001f/\u0004\u0014^4";
      i[23] = "Qtj$";
      i[24] = "^O/9f<+o$6wsJa/=s)>";
      i[25] = "bsMAj9\u0017SFN{vv]ME\u007f,\u0002";
      i[26] = "{Q8\u0014\u0006@\u000eq3\u001b\u0017\u000fo\u007f8\u0010\u0013U\u001b";
      i[27] = "W\f6\u000f6\u0010\",=\u0000'_C\"6\u000b#\u00057";
      i[28] = "WML\u0003.x\"mG\f?7CcL\u0007;m7";
      i[29] = "`PVf\u0014C\u0015p]i\u0005\ft~Vb\u0001V\u0000";
      i[30] = "q\u0007SO7\u0017\u0004'X@&Xe)SK\"\u0002\u0011";
      i[31] = "\r2#\u0012\u0006{x\u0012(\u001d\u00174\u0019\u001c#\u0016\u0013nm";
      i[32] = "\u0007`\u0016']Ur@\u001d(L\u001a\u0013N\u0016#H@g";
      i[33] = "\u0015Se\u001auM`sn\u0015d\u0002\u0001}e\u001e`Xu";
      i[34] = "\u007fi'Ek\u0015\nI,JzZkG'A~\u0000\u001f";
      i[35] = "S\u0005y\u000e\u0017x&%r\u0001\u00067G+y\n\u0002m3";
      i[36] = ".h\u001b`Rd%g\n/3j.l\u000eu";
      i[37] = "iMqnLR'\u0007k#v`WAzeF@2L\" N>iMqnLR'\u0007k#v";
      i[38] = "|`U6\u0006]5o\u0015>zdEh\u001ak\u0015S51\t*\u0015=,vZ8\u0019_z>\u0010;z";
      i[39] = "Q\u001321.s\u001fY(|\u0014GoK!sy|\r\u001di9z\u001f";
      i[40] = "+od\u0005~\u0003e%~HD\t\u00157wG)\fwa?\r*o.'iG{\u000bn22\u0012D";
      i[41] = "?I>{%!vF~sY\f\u0006Aq&6/v\u0018bg6A=_f(f%}J=}Y";
      i[42] = "j\u0014.q\\L1\u0007-\u000b}pm\u0012~k\u0000H$\u001fyi?";
      i[43] = "\u0014kv9Ns]d612q-c9d]}]:*%]\u0013\u0016}.j\rwVhu?2";
      i[44] = "\fuFhrIEz\u0006`\u000es5}\t5aGE$\u001ata)\b{\u0000;pL\u0005#E3\u000e";
      i[45] = "nuMJ$G ?W\u0007\u001eVP{NFo\u0016()]\u0006&+k=@\b!O+(\u001b]\u001e";
      i[46] = ">79Sd7w8y[\u0018\u0012\u0007?v\u000ew9wfeOwW>79Sd7w8y[\u0018";
      i[47] = "UR^\u0018DQ\u001c]\u001e\u00108nlZ\u0011EW_\u001c\u0003\u0002\u0004W1WD\u0006K\u0007U\u0017Q]\u001e8";
      i[48] = "b$:\u0003\ng6%fR0`\r,&\t]ooznC^\fd<oTSn2t%W07t\"o\u0006Tway:9";
      i[49] = "i/F%yp  \u0006-\u0005sP'\txj~ ~\u001a9j\u0010k9\u001ev:t+,E#\u0005";
      i[50] = "Q`WG_ \u0018o\u0017O#-hh\u0018\u001aL.\u00181\u000b[L@Sv\u000f\u0014\u001c$\u0013cTA#";
      i[51] = "\rI?^>\u000bC\u0003%\u0013\u0004\u00173I8P=\u0006X\u00177Jag\b\u00012\u001c;\u0003H\u0014iI\u0004";
      i[52] = "['\u0006ku\u0007\u0015m\u001c&O0e{\u0014(-P[/Q\u007fsk";
      i[53] = "\u0018\u001fEg\\aVU_*fh&\u0010\u001e\u007f\u00147J^TeY\r\u001bOV%\u0018h\u0016\u0017\u0013-f6_I\u001f*\u0002vJ\u0012J\u0015";
      i[54] = "\u0001'=\u001fAxOm'R{p?+6\u0014KjZ&nQC\u0014\u0001'=\u001fAxOm'R{";
      i[55] = ",\u0018\u001a\u001f*4e\u0017Z\u0017V\u0015\u0015\u0010UB9:eIF\u00039T.\u000eBLi0n\u001b\u0019\u0019V";
      i[56] = "-\u000bJ37#d\u0004\n;K#\u0014\u0003\u0005n$-dZ\u0016/$C)\u0005\f`5&$]IhK";
      i[57] = "\\`\u000br!T\u0015oKz]OehD/2Z\u00151Wn24XnM!#QU6\b)]";
      i[58] = "\u00103`(QGB  alf/d/3\u001e\u0005C*e)S?";
      i[59] = "\u0013B\u000b`\u0018i]\b\u0011-\"a-N\u0000k\u0012{HCX.\u001a\u0005\u0010\u0012\u0018\"\\`\u001dJ]*\">T\u0014Q-F~AO\u0004\u0012";
      i[60] = "T3Cq?s\u001d<\u0003yCim;\f,,}\u001db\u001fm,\u0013V%\u001b\"|w\u00160@wC";
      i[61] = "OfK=\u000eB\u0006i\u000b5r~vn\u0004`\u001dL\u00067\u0017!\u001d\"Mp\u0013nMF\reH;r";
      i[62] = "43\u0000\u001d:T`vWC\u0001\u0018Yz\\\u00038\u000b2$S\u0019djb2VO>\u000e\"'\r\u001a\u0001";
      i[63] = "\u001bF\u00104CmRIP<?F\"N_iPcR\u0017L(P\rKP\u001f:\\o\u001d\u0018U9?";
      i[64] = " \n\u001c\u0000a\u0006n@\u0006M[\t\u001eT\u0017\u0017aPu\u0000\u0016K0j";
      i[65] = "iD2A\u0000m KrI|sPL}\u001c\u0013c \u0015n]\u0013\rkRj\u0012Ci+G1G|";
      i[66] = "F^C\u000f:}\u000fQ\u0003\u0007Ft\u007f\u000bC\u000e:&\u0013NG\u000f;\u001dE\u000e\u001e\u0010}q\u0000\n\u001f\u0011F";
      i[67] = "\u007foc6A`+*4hz\u0000\u0012~+d\u0017=p(c.\u0014^)n5dE:i{n1z";
      i[68] = "GmU:.,\t'Ow\u0014\u0000y5Fxy#\u001bc\u000e2z@B%Xx+$\u00020\u0003-\u0014";
      i[69] = "R\u001dPIyJ\u001cWJ\u0004CVl\u0011[BsX\t\u001c\u0003\u0007{&";
      i[70] = "x\u0016\u001f!v\"1\u0019_)\n\u0002A\u001eP|e,1GC=eBz\u0000Gr5&:\u0015\u001c'\n";
      i[71] = "\u0000;hG\b!I4(Ot\r93'\u001a\u001b/Ij4[\u001bA\u0002-0\u0014K%B8kAt";
      i[72] = "j}\u001e\u0002\u0007\u0000$7\u0004O=\u0012Tq\u0015\t\r\u00121|ML\u0005lj}\u001e\u0002\u0007\u0000$7\u0004O=W-+DOY\u00178p\u0011p";
      i[73] = "\t \u000e\u000b\u0012d@/N\u0003nM0(AV\u0001j@qR\u0017\u0001\u0004\r.HX\u0010a\u0000v\rPn";
      i[74] = "Afo9w;\bi/1\u000b'xn dd5\b73%d[Cp7j4?\u0003el?\u000b";
      i[75] = "^8\u0018c}Z\u0010r\u0002.GV`6\u001bo6\u000b\u0018d\b/\u007f6[p\u0015!xR\u001beNtG";
      i[76] = "\u0010\u0002/\u001e\u0002'Y\ro\u0016~;)\n`C\u0011)YSs\u0002\u0011G\u0018\u0000lD\u001f,F\u000fv\u0018~";
      i[77] = "\u001b\u000bE\fF\"UA_A|0%\u0004\u001e\u0014\u000etIJT\u000eCN\u001eCHNC*^V\u0013\u001b|";
      i[78] = "4m&pNb`lz!ty[e:z\u0019j93r0\u001a\t2us'\u0017kd=9$t`\"<.)\u00166jv-J\u001dpka (K8!bCq\rnk3'1\u00185>\f";
      i[79] = "~kh}!Z0!r0\u001b_@kos\"W+5`i~6";
      i[80] = "L6q^D\u0016\u000591V8\u000fu>>\u0003W\u0018\u0005g-BWvN )\r\u0007\u0012\u000e5rX8";
      i[81] = "\u0006rwnq*H8m#K=8*d,&%Z|,f%F";
      i[82] = "\u000b\\n3l\u001eBS.;\u0010\u00142T!n\u007f\u0010B\r2/\u007f~\u000fR(`n\u001b\u0002\nmh\u0010";
      i[83] = "m\u000f`;V\u001a#Ezvl8S\u0001c7\u001dK+SpwTvhGmyS\u0012(R6,l";
      i[84] = "C\u0019S\u0010/W\n\u0016\u0013\u0018SHz\u0011\u001cM<Y\nH\u000f\f<7G\u0017\u0015C-RJOPKS";
      i[85] = "es\u00069J\u001a+9\u001ctp\u000f[}\u00055\u0001K#/\u0016uHv`;\u000b{O\u0012 .P.p";
      i[86] = " \u0001\u0000dFnnK\u001a)|[\u001e\u000e[|\u000e8r@\u0011fC\u0002";
      i[87] = "CjKt\u0011L\ne\u000b|mjzb\u0004)\u0002B\n;\u0017h\u0002,Gd\r'\u0013IJ<H/m";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, WA.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(2579836774252943L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2579836774252943L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(2579836774252943L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'j' && var8 != 'F' && var8 != 213 && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 163) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/WA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
