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
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class ab {
   private final String[] H;
   private int R;
   final e8 this$0;
   private static final long a = odd.gY(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   ab(e8 var1, String[] var2) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.H = var2;
   }

   String Q(Object[] param1) {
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
      // 0e: checkcast java/lang/String
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/ab.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 38601164085237
      // 1f: lxor
      // 20: lstore 5
      // 22: pop2
      // 23: ldc2_w 7484437724768336206
      // 26: lload 2
      // 27: invokedynamic ß (JJ)Z bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: istore 7
      // 2e: aload 0
      // 2f: iload 7
      // 31: ifeq 93
      // 34: lload 5
      // 36: bipush 1
      // 37: anewarray 4
      // 3a: dup_x2
      // 3b: dup_x2
      // 3c: pop
      // 3d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40: bipush 0
      // 41: swap
      // 42: aastore
      // 43: ldc2_w 7483934076142074868
      // 46: lload 2
      // 47: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ifeq 92
      // 4f: goto 5c
      // 52: ldc2_w 7484516149210166598
      // 55: lload 2
      // 56: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: getfield a/ab.this$0 La/e8;
      // 60: aload 4
      // 62: sipush 13568
      // 65: ldc2_w 2073395793893136388
      // 68: lload 2
      // 69: lxor
      // 6a: invokedynamic z (IJ)Ljava/lang/String; bsm=a/ab.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: swap
      // 70: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 75: bipush 1
      // 76: anewarray 4
      // 79: dup_x1
      // 7a: swap
      // 7b: bipush 0
      // 7c: swap
      // 7d: aastore
      // 7e: ldc2_w 7484595661036656411
      // 81: lload 2
      // 82: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: ldc2_w 7484516149210166598
      // 8b: lload 2
      // 8c: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: aload 0
      // 93: getfield a/ab.H [Ljava/lang/String;
      // 96: aload 0
      // 97: dup
      // 98: getfield a/ab.R I
      // 9b: dup_x1
      // 9c: bipush 1
      // 9d: iadd
      // 9e: putfield a/ab.R I
      // a1: aaload
      // a2: areturn
      // try (27 -> 44): 45 java/lang/IllegalArgumentException
      // try (30 -> 70): 70 java/lang/IllegalArgumentException
   }

   lR h(Object[] param1) {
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
      // 00c: getstatic a/ab.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 6701031737523
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 67641761253617
      // 01e: lxor
      // 01f: lstore 6
      // 021: pop2
      // 022: ldc2_w -3303798493116344388
      // 025: lload 2
      // 026: invokedynamic ß (JJ)Z bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: sipush 29271
      // 02f: ldc2_w 1769325498113649326
      // 032: lload 2
      // 033: lxor
      // 034: invokedynamic z (IJ)Ljava/lang/String; bsm=a/ab.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: lload 6
      // 03b: bipush 2
      // 03c: anewarray 4
      // 03f: dup_x2
      // 040: dup_x2
      // 041: pop
      // 042: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 045: bipush 1
      // 046: swap
      // 047: aastore
      // 048: dup_x1
      // 049: swap
      // 04a: bipush 0
      // 04b: swap
      // 04c: aastore
      // 04d: ldc2_w -3305388508604297027
      // 050: lload 2
      // 051: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: astore 9
      // 058: istore 8
      // 05a: aload 9
      // 05c: ldc2_w -3305576017001994237
      // 05f: lload 2
      // 060: invokedynamic ß (Ljava/lang/Object;JJ)La/f9; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: astore 10
      // 067: goto 088
      // 06a: astore 11
      // 06c: aload 0
      // 06d: getfield a/ab.this$0 La/e8;
      // 070: aload 11
      // 072: invokevirtual java/lang/IllegalArgumentException.getMessage ()Ljava/lang/String;
      // 075: bipush 1
      // 076: anewarray 4
      // 079: dup_x1
      // 07a: swap
      // 07b: bipush 0
      // 07c: swap
      // 07d: aastore
      // 07e: ldc2_w -3305206611034987804
      // 081: lload 2
      // 082: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 10
      // 08a: ldc2_w -3305441398123271964
      // 08d: lload 2
      // 08e: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ifeq 0ce
      // 096: aload 0
      // 097: sipush 1302
      // 09a: ldc2_w 8579555789053074926
      // 09d: lload 2
      // 09e: lxor
      // 09f: invokedynamic z (IJ)Ljava/lang/String; bsm=a/ab.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: lload 6
      // 0a6: bipush 2
      // 0a7: anewarray 4
      // 0aa: dup_x2
      // 0ab: dup_x2
      // 0ac: pop
      // 0ad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b0: bipush 1
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: bipush 0
      // 0b6: swap
      // 0b7: aastore
      // 0b8: ldc2_w -3305388508604297027
      // 0bb: lload 2
      // 0bc: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: goto 0cf
      // 0c4: ldc2_w -3305224552100855623
      // 0c7: lload 2
      // 0c8: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: aconst_null
      // 0cf: astore 11
      // 0d1: aload 11
      // 0d3: lconst_0
      // 0d4: lload 2
      // 0d5: lcmp
      // 0d6: ifgt 0f0
      // 0d9: iload 8
      // 0db: ifne 0f0
      // 0de: ifnull 10e
      // 0e1: goto 0ee
      // 0e4: ldc2_w -3305224552100855623
      // 0e7: lload 2
      // 0e8: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 11
      // 0f0: ldc "?"
      // 0f2: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 0f5: iload 8
      // 0f7: ifne 10b
      // 0fa: ifeq 10e
      // 0fd: goto 10a
      // 100: ldc2_w -3305224552100855623
      // 103: lload 2
      // 104: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: bipush 1
      // 10b: goto 10f
      // 10e: bipush 0
      // 10f: istore 12
      // 111: iload 12
      // 113: ifeq 134
      // 116: aload 11
      // 118: bipush 0
      // 119: aload 11
      // 11b: invokevirtual java/lang/String.length ()I
      // 11e: ldc "?"
      // 120: invokevirtual java/lang/String.length ()I
      // 123: isub
      // 124: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 127: goto 136
      // 12a: ldc2_w -3305224552100855623
      // 12d: lload 2
      // 12e: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: aload 11
      // 136: astore 13
      // 138: aload 0
      // 139: getfield a/ab.this$0 La/e8;
      // 13c: aload 10
      // 13e: aload 13
      // 140: iload 12
      // 142: invokedynamic get (La/f9;Ljava/lang/String;Z)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ab.lambda$value$0 (La/f9;Ljava/lang/String;Z)La/lR;, ()La/lR; ]
      // 147: lload 4
      // 149: dup2_x1
      // 14a: pop2
      // 14b: bipush 2
      // 14c: anewarray 4
      // 14f: dup_x1
      // 150: swap
      // 151: bipush 1
      // 152: swap
      // 153: aastore
      // 154: dup_x2
      // 155: dup_x2
      // 156: pop
      // 157: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15a: bipush 0
      // 15b: swap
      // 15c: aastore
      // 15d: ldc2_w -3305539789991856553
      // 160: lload 2
      // 161: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: checkcast a/lR
      // 169: ldc2_w -3303716450131397004
      // 16c: lload 2
      // 16d: invokedynamic ß (JJ)Z bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: lload 2
      // 173: lconst_0
      // 174: lcmp
      // 175: ifle 17d
      // 178: ifne 1a5
      // 17b: iload 8
      // 17d: ifeq 19b
      // 180: goto 18d
      // 183: ldc2_w -3305224552100855623
      // 186: lload 2
      // 187: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: bipush 0
      // 18e: goto 19c
      // 191: ldc2_w -3305224552100855623
      // 194: lload 2
      // 195: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: bipush 1
      // 19c: ldc2_w -3305126829990974961
      // 19f: lload 2
      // 1a0: invokedynamic ß (ZJJ)V bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: areturn
      // try (51 -> 56): 57 java/lang/IllegalArgumentException
      // try (73 -> 103): 103 java/lang/IllegalArgumentException
      // try (109 -> 117): 118 java/lang/IllegalArgumentException
      // try (123 -> 128): 129 java/lang/IllegalArgumentException
      // try (137 -> 148): 148 java/lang/IllegalArgumentException
      // try (154 -> 191): 192 java/lang/IllegalArgumentException
      // try (189 -> 198): 198 java/lang/IllegalArgumentException
   }

   boolean d(Object[] param1) {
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
      // 0c: getstatic a/ab.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 75211370573041
      // 17: lxor
      // 18: lstore 5
      // 1a: pop2
      // 1b: ldc2_w -7144266979070475702
      // 1e: lload 2
      // 1f: invokedynamic ß (JJ)Z bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 7
      // 26: aload 0
      // 27: lload 5
      // 29: bipush 1
      // 2a: anewarray 4
      // 2d: dup_x2
      // 2e: dup_x2
      // 2f: pop
      // 30: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33: bipush 0
      // 34: swap
      // 35: aastore
      // 36: ldc2_w -7144924421704564496
      // 39: lload 2
      // 3a: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: iload 7
      // 41: ifeq 9c
      // 44: ifne 9b
      // 47: goto 54
      // 4a: ldc2_w -7144344307087815102
      // 4d: lload 2
      // 4e: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: getfield a/ab.H [Ljava/lang/String;
      // 58: aload 0
      // 59: getfield a/ab.R I
      // 5c: aaload
      // 5d: aload 1
      // 5e: bipush 1
      // 5f: aaload
      // 60: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 63: iload 7
      // 65: ifeq 9c
      // 68: goto 75
      // 6b: ldc2_w -7144344307087815102
      // 6e: lload 2
      // 6f: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: ifeq 9b
      // 78: goto 85
      // 7b: ldc2_w -7144344307087815102
      // 7e: lload 2
      // 7f: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: aload 0
      // 86: dup
      // 87: getfield a/ab.R I
      // 8a: bipush 1
      // 8b: iadd
      // 8c: putfield a/ab.R I
      // 8f: bipush 1
      // 90: ireturn
      // 91: ldc2_w -7144344307087815102
      // 94: lload 2
      // 95: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: bipush 0
      // 9c: ireturn
      // try (22 -> 39): 40 java/lang/IllegalArgumentException
      // try (38 -> 55): 56 java/lang/IllegalArgumentException
      // try (44 -> 61): 62 java/lang/IllegalArgumentException
      // try (60 -> 74): 74 java/lang/IllegalArgumentException
   }

   boolean a(Object[] param1) {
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
      // 0c: getstatic a/ab.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 5558165800069548216
      // 15: lload 2
      // 16: invokedynamic ß (JJ)Z bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: getfield a/ab.R I
      // 21: iload 4
      // 23: ifne 49
      // 26: aload 0
      // 27: getfield a/ab.H [Ljava/lang/String;
      // 2a: arraylength
      // 2b: if_icmpne 4c
      // 2e: goto 3b
      // 31: ldc2_w 5558960737359732669
      // 34: lload 2
      // 35: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: bipush 1
      // 3c: goto 49
      // 3f: ldc2_w 5558960737359732669
      // 42: lload 2
      // 43: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: goto 4d
      // 4c: bipush 0
      // 4d: ireturn
      // try (16 -> 24): 25 java/lang/IllegalArgumentException
      // try (20 -> 30): 31 java/lang/IllegalArgumentException
   }

   void z(Object[] param1) {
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
      // 0c: getstatic a/ab.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 133802095974058
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -6447190472574688484
      // 1e: lload 2
      // 1f: invokedynamic ß (JJ)Z bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 6
      // 26: aload 0
      // 27: iload 6
      // 29: ifne 62
      // 2c: lload 4
      // 2e: bipush 1
      // 2f: anewarray 4
      // 32: dup_x2
      // 33: dup_x2
      // 34: pop
      // 35: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38: bipush 0
      // 39: swap
      // 3a: aastore
      // 3b: ldc2_w -6448278567420069205
      // 3e: lload 2
      // 3f: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: ifne a3
      // 47: goto 54
      // 4a: ldc2_w -6448858473511619559
      // 4d: lload 2
      // 4e: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: goto 62
      // 58: ldc2_w -6448858473511619559
      // 5b: lload 2
      // 5c: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: getfield a/ab.this$0 La/e8;
      // 65: ldc " "
      // 67: aload 0
      // 68: getfield a/ab.H [Ljava/lang/String;
      // 6b: aload 0
      // 6c: getfield a/ab.R I
      // 6f: aload 0
      // 70: getfield a/ab.H [Ljava/lang/String;
      // 73: arraylength
      // 74: invokestatic java/util/Arrays.copyOfRange ([Ljava/lang/Object;II)[Ljava/lang/Object;
      // 77: checkcast [Ljava/lang/CharSequence;
      // 7a: invokestatic java/lang/String.join (Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)Ljava/lang/String;
      // 7d: sipush 2833
      // 80: ldc2_w 1110398736051332939
      // 83: lload 2
      // 84: lxor
      // 85: invokedynamic z (IJ)Ljava/lang/String; bsm=a/ab.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: swap
      // 8b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 90: bipush 1
      // 91: anewarray 4
      // 94: dup_x1
      // 95: swap
      // 96: bipush 0
      // 97: swap
      // 98: aastore
      // 99: ldc2_w -6448597542340929980
      // 9c: lload 2
      // 9d: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ab.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: return
      // try (22 -> 39): 40 java/lang/IllegalArgumentException
      // try (25 -> 45): 46 java/lang/IllegalArgumentException
   }

   private static lR lambda$value$0(f9 var0, String var1, boolean var2) {
      return new lR(var0, var1, var2);
   }

   static {
      a();
      long var0 = a ^ 70746224334650L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u0093PÏ\u001a86\u001209Ö\u0080½ÏÞ/?Â(/ù\r\u001dz³\u00107ï\u008aP\u008a¶å~ MØ\u0087\u0011»(q";
      int var8 = "\u0093PÏ\u001a86\u001209Ö\u0080½ÏÞ/?Â(/ù\r\u001dz³\u00107ï\u008aP\u008a¶å~ MØ\u0087\u0011»(q".length();
      char var5 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new ConcurrentHashMap();
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "ÿÁ\tÉ\u008a\u001c\u0098Ìw\u001d6¤\u001f6N'Ê\u009dsÖU/\u001d\u0099íqÍ,ï\u0007>-h;\u0007£Û³\u001bÏÊï>\u0002+öø\u0002ZL\u0088ÝÉdF\u001b\\.ñc²éB¯(há\u001d¡\u0000\u0012D\b°\u0090è[\u0004{â5Ç\u001a\u009c/\u008bm&{\t,k\u0016Ð/ÝAh\u0017\u009c²8¦°6";
                  var8 = "ÿÁ\tÉ\u008a\u001c\u0098Ìw\u001d6¤\u001f6N'Ê\u009dsÖU/\u001d\u0099íqÍ,ï\u0007>-h;\u0007£Û³\u001bÏÊï>\u0002+öø\u0002ZL\u0088ÝÉdF\u001b\\.ñc²éB¯(há\u001d¡\u0000\u0012D\b°\u0090è[\u0004{â5Ç\u001a\u009c/\u008bm&{\t,k\u0016Ð/ÝAh\u0017\u009c²8¦°6"
                     .length();
                  var5 = '@';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19165;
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
         throw new RuntimeException("a/ab", var11);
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
         throw new RuntimeException("a/ab" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 3;
         case 1 -> 46;
         case 2 -> 31;
         case 3 -> 51;
         case 4 -> 43;
         case 5 -> 30;
         case 6 -> 38;
         case 7 -> 52;
         case 8 -> 13;
         case 9 -> 1;
         case 10 -> 58;
         case 11 -> 14;
         case 12 -> 9;
         case 13 -> 61;
         case 14 -> 23;
         case 15 -> 7;
         case 16 -> 36;
         case 17 -> 47;
         case 18 -> 40;
         case 19 -> 59;
         case 20 -> 10;
         case 21 -> 49;
         case 22 -> 62;
         case 23 -> 4;
         case 24 -> 45;
         case 25 -> 11;
         case 26 -> 8;
         case 27 -> 12;
         case 28 -> 33;
         case 29 -> 41;
         case 30 -> 26;
         case 31 -> 60;
         case 32 -> 18;
         case 33 -> 56;
         case 34 -> 5;
         case 35 -> 24;
         case 36 -> 44;
         case 37 -> 17;
         case 38 -> 63;
         case 39 -> 48;
         case 40 -> 42;
         case 41 -> 19;
         case 42 -> 55;
         case 43 -> 15;
         case 44 -> 54;
         case 45 -> 35;
         case 46 -> 57;
         case 47 -> 16;
         case 48 -> 25;
         case 49 -> 39;
         case 50 -> 21;
         case 51 -> 37;
         case 52 -> 32;
         case 53 -> 27;
         case 54 -> 53;
         case 55 -> 28;
         case 56 -> 34;
         case 57 -> 0;
         case 58 -> 2;
         case 59 -> 6;
         case 60 -> 50;
         case 61 -> 22;
         case 62 -> 20;
         default -> 29;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "?\u0002W7";
      e[1] = "<BE5KjIbN:Z%(lE1^\u007f\\";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "nf\u0017B?Pei\u0006\rXPhb\u0006B}}v`\u0014NtRpB\u0019@tLpn\u000eM";
      e[4] = "\u0001xyN";
      e[5] = "0'C\t";
      e[6] = "s\u001e!ZC\u0019\u0006>*URVg0!^V\f\u0013";
      e[7] = void.class;
      f[7] = "java/lang/Void";
      e[8] = "=\u007f\b5\u0016 H_\u0003:\u0007o)Q\b1\u00035]";
      e[9] = "c\u000b\u000e$ Oh\u0004\u001fkAAc\u000f\u001b1";
      e[10] = "\u001c'\u0019K";
      e[11] = "\u0014\u0016 \u0016xr\u001f\u00191Y\u0005j\f\u001e8\u0010";
      e[12] = "u8t{3\u0006\u0000\u0018\u007ft\"Ia\u0016t\u007f&\u0013\u0015";
      e[13] = "DU\u0013\u0013";
      e[14] = "\u0018\u001eIx\r6MGB31\u0003)\u001b^oZ#RBN?ZJ";
      e[15] = "\u001dbJ_\u001b5[r\u001e]}h&4Y\r\u0016b]mI]\u0016\u000b";
      e[16] = "\u0014\u001f\u0017EGoQ\u000f\u001c C\u0011\u0010\u001a\u0014X\u0015l\u0015\u0006\r]*+D\u000e\u0016\u001fW.X\u0017\u0013 ";
      e[17] = "\u0010a4J`SVq`H\u00062+7'\u0018m\u0004Pn7Hmm";
      e[18] = "\t\u0003\u0011\u0010\u000f-O\u0013E\u0012ib2U\u0002B\u0002zI\f\u0012\u0012\u0002\u0013\u000f]\u001aQ\u000f-@\nC_i";
      e[19] = "z:C-9\u001f9l\u0011rChAmZq%\u001e0=_//#{3[7|^~/B2C";
      e[20] = "N!y25E\rw+mO:uv`n)D\u0004&e0#yK;b,)\u0019\r+gaO";
      e[21] = "\u001f6;3(\u000eD-!\"M%!{%#$\u0001\u001b4;(+\u007f\u001f6;3(\u000eD-!\"M";
      e[22] = "oM\u001e|0\u001e*]\u0015\u0019\u0004`a]Y\u007f`\u00111X\u0007u]_)_\u000egg\u00107T\u0001\u0019";
      e[23] = "^\u001a|R=e\u0005\u0001fCXQ`QgV3}\u001b\bw\u00063\u0014";
      e[24] = "SnXqhu\u0016~S\u0014l\u000b]~\u001fr8z\r{Ax\u00052\u0010hJ}~k\u00008J\u0014";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, ab.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(696095052649533L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(696095052649533L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(696095052649533L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'x' && var8 != 212 && var8 != 'a' && var8 != 206) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 223) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 212) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("a/ab" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
