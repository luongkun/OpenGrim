package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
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

public class CJB {
   private static final Deque<Ra> d;
   private static final ThreadLocal<Deque<VX>> D;
   private static final int W;
   private static final @Nullable VX[] L;
   private static final int[] u;
   private static final @Nullable VX[] V;
   private static float r;
   private static float l;
   private static float R;
   private static float z;
   private static VX B;
   private static VX T;
   private static int g;
   private static int Z;
   private static double I;
   private static int M;
   private static int v;
   private static int F;
   private static double X;
   private static final long a = odd.Ct(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] h = new String[7];

   public static void g(_F var0, Ra var1) {
      long var2 = a ^ 71401439243771L;
      long var4 = var2 ^ 4891377487134L;
      Ra var6 = var0.S().R(var1.v(), var1.l(), var1.c(), var1.n());
      G(new Object[]{var6, var4});
   }

   public static void P(_F var0, float var1, float var2, float var3, float var4) {
      long var5 = a ^ 59491057636600L;
      long var7 = var5 ^ 126005665002525L;
      Ra var9 = var0.S().R(var1, var2, var3, var4);
      G(new Object[]{var9, var7});
   }

   public static void T() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJB.a J
      // 03: ldc2_w 104679747545709
      // 06: lxor
      // 07: lstore 0
      // 08: lload 0
      // 09: dup2
      // 0a: ldc2_w 129591884400840
      // 0d: lxor
      // 0e: lstore 2
      // 0f: pop2
      // 10: ldc2_w 6506811526959423943
      // 13: lload 0
      // 14: invokedynamic U (JJ)Ljava/lang/String; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 4
      // 1b: getstatic a/CJB.d Ljava/util/Deque;
      // 1e: aload 4
      // 20: ifnonnull 51
      // 23: invokeinterface java/util/Deque.isEmpty ()Z 1
      // 28: ifne 4e
      // 2b: goto 38
      // 2e: ldc2_w 6506577886222319131
      // 31: lload 0
      // 32: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getstatic a/CJB.d Ljava/util/Deque;
      // 3b: invokeinterface java/util/Deque.pop ()Ljava/lang/Object; 1
      // 40: pop
      // 41: goto 4e
      // 44: ldc2_w 6506577886222319131
      // 47: lload 0
      // 48: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: getstatic a/CJB.d Ljava/util/Deque;
      // 51: aload 4
      // 53: ifnonnull 80
      // 56: invokeinterface java/util/Deque.isEmpty ()Z 1
      // 5b: ifne 9e
      // 5e: goto 6b
      // 61: ldc2_w 6506577886222319131
      // 64: lload 0
      // 65: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: getstatic a/CJB.d Ljava/util/Deque;
      // 6e: invokeinterface java/util/Deque.peek ()Ljava/lang/Object; 1
      // 73: goto 80
      // 76: ldc2_w 6506577886222319131
      // 79: lload 0
      // 7a: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: checkcast a/Ra
      // 83: lload 2
      // 84: bipush 2
      // 85: anewarray 4
      // 88: dup_x2
      // 89: dup_x2
      // 8a: pop
      // 8b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8e: bipush 1
      // 8f: swap
      // 90: aastore
      // 91: dup_x1
      // 92: swap
      // 93: bipush 0
      // 94: swap
      // 95: aastore
      // 96: invokestatic a/CJB.S ([Ljava/lang/Object;)V
      // 99: aload 4
      // 9b: ifnull b2
      // 9e: bipush 0
      // 9f: anewarray 4
      // a2: invokestatic a/CJB.Y ([Ljava/lang/Object;)V
      // a5: goto b2
      // a8: ldc2_w 6506577886222319131
      // ab: lload 0
      // ac: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: return
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 27): 28 java/lang/IllegalArgumentException
      // try (33 -> 37): 38 java/lang/IllegalArgumentException
      // try (35 -> 44): 45 java/lang/IllegalArgumentException
      // try (49 -> 71): 72 java/lang/IllegalArgumentException
   }

   public static boolean p() {
      return T(new Object[0]).Qv();
   }

   public static VX o() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJB.a J
      // 03: ldc2_w 60686482586170
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 728385354855559568
      // 0b: lload 0
      // 0c: invokedynamic U (JJ)Ljava/lang/String; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/CJB.D Ljava/lang/ThreadLocal;
      // 14: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 17: checkcast java/util/Deque
      // 1a: invokeinterface java/util/Deque.peek ()Ljava/lang/Object; 1
      // 1f: checkcast a/VX
      // 22: astore 3
      // 23: astore 2
      // 24: aload 3
      // 25: aload 2
      // 26: ifnonnull 4d
      // 29: ifnull 45
      // 2c: goto 39
      // 2f: ldc2_w 728292416878489164
      // 32: lload 0
      // 33: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 3
      // 3a: areturn
      // 3b: ldc2_w 728292416878489164
      // 3e: lload 0
      // 3f: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: getstatic a/CJB.d Ljava/util/Deque;
      // 48: invokeinterface java/util/Deque.peek ()Ljava/lang/Object; 1
      // 4d: checkcast a/Ra
      // 50: astore 4
      // 52: aload 4
      // 54: aload 2
      // 55: ifnonnull 7a
      // 58: ifnonnull 78
      // 5b: goto 68
      // 5e: ldc2_w 728292416878489164
      // 61: lload 0
      // 62: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: invokestatic a/VX.b ()La/VX;
      // 6b: goto 7d
      // 6e: ldc2_w 728292416878489164
      // 71: lload 0
      // 72: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 4
      // 7a: invokestatic a/CJB.Y (La/Ra;)La/VX;
      // 7d: areturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 25): 25 java/lang/IllegalArgumentException
      // try (33 -> 37): 38 java/lang/IllegalArgumentException
      // try (36 -> 44): 44 java/lang/IllegalArgumentException
   }

   public static VX F(VX param0, VX param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJB.a J
      // 003: ldc2_w 47323402423450
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -235415725862762704
      // 00b: lload 2
      // 00c: invokedynamic U (JJ)Ljava/lang/String; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: invokevirtual a/VX.Qv ()Z
      // 017: dup
      // 018: istore 13
      // 01a: aload 4
      // 01c: ifnonnull 063
      // 01f: ifne 046
      // 022: goto 02f
      // 025: ldc2_w -235464659421046548
      // 028: lload 2
      // 029: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: iload 13
      // 031: sipush 10758
      // 034: ldc2_w 9009416912819805070
      // 037: lload 2
      // 038: lxor
      // 039: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ixor
      // 03f: istore 14
      // 041: aload 4
      // 043: ifnull 205
      // 046: iload 13
      // 048: sipush 17345
      // 04b: ldc2_w 7936221508579275331
      // 04e: lload 2
      // 04f: lxor
      // 050: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ixor
      // 056: goto 063
      // 059: ldc2_w -235464659421046548
      // 05c: lload 2
      // 05d: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: istore 14
      // 065: aload 4
      // 067: ifnull 205
      // 06a: aload 1
      // 06b: areturn
      // 06c: ldc2_w -235464659421046548
      // 06f: lload 2
      // 070: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 1
      // 077: invokevirtual a/VX.Qv ()Z
      // 07a: dup
      // 07b: aload 4
      // 07d: ifnonnull 0b8
      // 080: istore 13
      // 082: ifne 09c
      // 085: iload 13
      // 087: sipush 23713
      // 08a: ldc2_w 7109754860154924328
      // 08d: lload 2
      // 08e: lxor
      // 08f: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ixor
      // 095: istore 14
      // 097: aload 4
      // 099: ifnull 205
      // 09c: iload 13
      // 09e: sipush 14282
      // 0a1: ldc2_w 4448825444680255050
      // 0a4: lload 2
      // 0a5: lxor
      // 0a6: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: goto 0b8
      // 0ae: ldc2_w -235464659421046548
      // 0b1: lload 2
      // 0b2: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: ixor
      // 0b9: istore 14
      // 0bb: aload 4
      // 0bd: ifnull 205
      // 0c0: aload 0
      // 0c1: areturn
      // 0c2: aload 0
      // 0c3: aload 4
      // 0c5: ifnonnull 125
      // 0c8: invokevirtual a/VX.FZ ()La/lO;
      // 0cb: ifnull 124
      // 0ce: goto 0db
      // 0d1: ldc2_w -235464659421046548
      // 0d4: lload 2
      // 0d5: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 1
      // 0dc: aload 4
      // 0de: ifnonnull 125
      // 0e1: goto 0ee
      // 0e4: ldc2_w -235464659421046548
      // 0e7: lload 2
      // 0e8: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: invokevirtual a/VX.FZ ()La/lO;
      // 0f1: ifnull 124
      // 0f4: goto 101
      // 0f7: ldc2_w -235464659421046548
      // 0fa: lload 2
      // 0fb: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: new java/lang/IllegalArgumentException
      // 104: dup
      // 105: aload 0
      // 106: invokevirtual a/VX.FZ ()La/lO;
      // 109: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 10c: aload 1
      // 10d: invokevirtual a/VX.FZ ()La/lO;
      // 110: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 113: pop
      // 114: pop
      // 115: aconst_null
      // 116: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 119: athrow
      // 11a: ldc2_w -235464659421046548
      // 11d: lload 2
      // 11e: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: aload 0
      // 125: invokevirtual a/VX.lL ()I
      // 128: aload 1
      // 129: invokevirtual a/VX.lL ()I
      // 12c: invokestatic java/lang/Math.max (II)I
      // 12f: istore 5
      // 131: aload 0
      // 132: invokevirtual a/VX.lE ()I
      // 135: aload 1
      // 136: invokevirtual a/VX.lE ()I
      // 139: invokestatic java/lang/Math.max (II)I
      // 13c: istore 6
      // 13e: aload 0
      // 13f: invokevirtual a/VX.lL ()I
      // 142: aload 0
      // 143: invokevirtual a/VX.lp ()I
      // 146: iadd
      // 147: aload 1
      // 148: invokevirtual a/VX.lL ()I
      // 14b: aload 1
      // 14c: invokevirtual a/VX.lp ()I
      // 14f: iadd
      // 150: invokestatic java/lang/Math.min (II)I
      // 153: istore 7
      // 155: aload 0
      // 156: invokevirtual a/VX.lE ()I
      // 159: aload 0
      // 15a: invokevirtual a/VX.lR ()I
      // 15d: iadd
      // 15e: aload 1
      // 15f: invokevirtual a/VX.lE ()I
      // 162: aload 1
      // 163: invokevirtual a/VX.lR ()I
      // 166: iadd
      // 167: invokestatic java/lang/Math.min (II)I
      // 16a: istore 8
      // 16c: aload 0
      // 16d: invokevirtual a/VX.rU ()F
      // 170: aload 1
      // 171: invokevirtual a/VX.rU ()F
      // 174: invokestatic java/lang/Math.max (FF)F
      // 177: fstore 9
      // 179: aload 0
      // 17a: invokevirtual a/VX.rM ()F
      // 17d: aload 1
      // 17e: invokevirtual a/VX.rM ()F
      // 181: invokestatic java/lang/Math.max (FF)F
      // 184: fstore 10
      // 186: aload 0
      // 187: invokevirtual a/VX.rU ()F
      // 18a: aload 0
      // 18b: invokevirtual a/VX.rN ()F
      // 18e: fadd
      // 18f: aload 1
      // 190: invokevirtual a/VX.rU ()F
      // 193: aload 1
      // 194: invokevirtual a/VX.rN ()F
      // 197: fadd
      // 198: invokestatic java/lang/Math.min (FF)F
      // 19b: fstore 11
      // 19d: aload 0
      // 19e: invokevirtual a/VX.rM ()F
      // 1a1: aload 0
      // 1a2: invokevirtual a/VX.rT ()F
      // 1a5: fadd
      // 1a6: aload 1
      // 1a7: invokevirtual a/VX.rM ()F
      // 1aa: aload 1
      // 1ab: invokevirtual a/VX.rT ()F
      // 1ae: fadd
      // 1af: invokestatic java/lang/Math.min (FF)F
      // 1b2: fstore 12
      // 1b4: new a/VX
      // 1b7: dup
      // 1b8: bipush 1
      // 1b9: iload 5
      // 1bb: iload 6
      // 1bd: iload 7
      // 1bf: iload 5
      // 1c1: isub
      // 1c2: bipush 0
      // 1c3: invokestatic java/lang/Math.max (II)I
      // 1c6: iload 8
      // 1c8: iload 6
      // 1ca: isub
      // 1cb: bipush 0
      // 1cc: invokestatic java/lang/Math.max (II)I
      // 1cf: fload 9
      // 1d1: fload 10
      // 1d3: fload 11
      // 1d5: fload 9
      // 1d7: fsub
      // 1d8: fconst_0
      // 1d9: invokestatic java/lang/Math.max (FF)F
      // 1dc: fload 12
      // 1de: fload 10
      // 1e0: fsub
      // 1e1: fconst_0
      // 1e2: invokestatic java/lang/Math.max (FF)F
      // 1e5: aload 0
      // 1e6: invokevirtual a/VX.FZ ()La/lO;
      // 1e9: ifnull 1fd
      // 1ec: aload 0
      // 1ed: invokevirtual a/VX.FZ ()La/lO;
      // 1f0: goto 201
      // 1f3: ldc2_w -235464659421046548
      // 1f6: lload 2
      // 1f7: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: athrow
      // 1fd: aload 1
      // 1fe: invokevirtual a/VX.FZ ()La/lO;
      // 201: invokespecial a/VX.<init> (ZIIIIFFFFLa/lO;)V
      // 204: areturn
      // 205: iload 14
      // 207: iload 13
      // 209: ixor
      // 20a: sipush 23713
      // 20d: ldc2_w 7109754860154924328
      // 210: lload 2
      // 211: lxor
      // 212: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: ixor
      // 218: tableswitch 32 0 3 -344 -430 -418 -342
      // 238: aconst_null
      // 239: athrow
      // try (12 -> 15): 16 java/lang/IllegalArgumentException
      // try (28 -> 37): 38 java/lang/IllegalArgumentException
      // try (43 -> 47): 47 java/lang/IllegalArgumentException
      // try (66 -> 74): 75 java/lang/IllegalArgumentException
      // try (85 -> 90): 91 java/lang/IllegalArgumentException
      // try (88 -> 98): 99 java/lang/IllegalArgumentException
      // try (95 -> 105): 106 java/lang/IllegalArgumentException
      // try (103 -> 123): 123 java/lang/IllegalArgumentException
      // try (199 -> 232): 232 java/lang/IllegalArgumentException
   }

   public static VX w(VX param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJB.a J
      // 003: ldc2_w 60977621581513
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8149053681568402077
      // 00b: lload 2
      // 00c: invokedynamic U (JJ)Ljava/lang/String; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: invokevirtual a/VX.Qv ()Z
      // 017: dup
      // 018: istore 16
      // 01a: aload 4
      // 01c: ifnonnull 063
      // 01f: ifeq 046
      // 022: goto 02f
      // 025: ldc2_w -8149146578433430849
      // 028: lload 2
      // 029: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: iload 16
      // 031: sipush 17957
      // 034: ldc2_w 4361692078432470522
      // 037: lload 2
      // 038: lxor
      // 039: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ixor
      // 03f: istore 17
      // 041: aload 4
      // 043: ifnull 2ff
      // 046: iload 16
      // 048: sipush 8994
      // 04b: ldc2_w 8872300546475794672
      // 04e: lload 2
      // 04f: lxor
      // 050: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ixor
      // 056: goto 063
      // 059: ldc2_w -8149146578433430849
      // 05c: lload 2
      // 05d: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: istore 17
      // 065: aload 4
      // 067: ifnull 2ff
      // 06a: iload 1
      // 06b: aload 4
      // 06d: ifnonnull 0b7
      // 070: goto 07d
      // 073: ldc2_w -8149146578433430849
      // 076: lload 2
      // 077: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: dup
      // 07e: istore 16
      // 080: ifle 09a
      // 083: iload 16
      // 085: sipush 5926
      // 088: ldc2_w 6447859321171907832
      // 08b: lload 2
      // 08c: lxor
      // 08d: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ixor
      // 093: istore 17
      // 095: aload 4
      // 097: ifnull 2ff
      // 09a: iload 16
      // 09c: sipush 15837
      // 09f: ldc2_w 148252681348234752
      // 0a2: lload 2
      // 0a3: lxor
      // 0a4: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ixor
      // 0aa: goto 0b7
      // 0ad: ldc2_w -8149146578433430849
      // 0b0: lload 2
      // 0b1: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: istore 17
      // 0b9: aload 4
      // 0bb: ifnull 2ff
      // 0be: aload 0
      // 0bf: invokestatic a/CJB.R (La/VX;)Z
      // 0c2: dup
      // 0c3: aload 4
      // 0c5: ifnonnull 10d
      // 0c8: goto 0d5
      // 0cb: ldc2_w -8149146578433430849
      // 0ce: lload 2
      // 0cf: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: istore 16
      // 0d7: ifeq 0f1
      // 0da: iload 16
      // 0dc: sipush 13299
      // 0df: ldc2_w 4782227214964699179
      // 0e2: lload 2
      // 0e3: lxor
      // 0e4: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ixor
      // 0ea: istore 17
      // 0ec: aload 4
      // 0ee: ifnull 2ff
      // 0f1: iload 16
      // 0f3: sipush 22948
      // 0f6: ldc2_w 1880821389724572285
      // 0f9: lload 2
      // 0fa: lxor
      // 0fb: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: goto 10d
      // 103: ldc2_w -8149146578433430849
      // 106: lload 2
      // 107: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: ixor
      // 10e: istore 17
      // 110: aload 4
      // 112: ifnull 2ff
      // 115: aload 0
      // 116: areturn
      // 117: bipush 0
      // 118: anewarray 4
      // 11b: invokestatic a/CJB.o ([Ljava/lang/Object;)La/nQ;
      // 11e: astore 5
      // 120: aload 4
      // 122: aload 5
      // 124: invokeinterface a/nQ.s ()I 1
      // 129: istore 6
      // 12b: aload 5
      // 12d: invokeinterface a/nQ.T ()I 1
      // 132: istore 7
      // 134: invokestatic a/G6.B ()D
      // 137: dstore 8
      // 139: ifnonnull 1c5
      // 13c: iload 6
      // 13e: getstatic a/CJB.v I
      // 141: if_icmpne 1a0
      // 144: goto 151
      // 147: ldc2_w -8149146578433430849
      // 14a: lload 2
      // 14b: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: iload 7
      // 153: aload 4
      // 155: ifnonnull 1c2
      // 158: goto 165
      // 15b: ldc2_w -8149146578433430849
      // 15e: lload 2
      // 15f: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: getstatic a/CJB.F I
      // 168: if_icmpne 1a0
      // 16b: goto 178
      // 16e: ldc2_w -8149146578433430849
      // 171: lload 2
      // 172: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: dload 8
      // 17a: getstatic a/CJB.X D
      // 17d: dcmpl
      // 17e: aload 4
      // 180: ifnonnull 1cb
      // 183: goto 190
      // 186: ldc2_w -8149146578433430849
      // 189: lload 2
      // 18a: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: ifeq 1ca
      // 193: goto 1a0
      // 196: ldc2_w -8149146578433430849
      // 199: lload 2
      // 19a: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: getstatic a/CJB.L [La/VX;
      // 1a3: aconst_null
      // 1a4: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;Ljava/lang/Object;)V
      // 1a7: getstatic a/CJB.V [La/VX;
      // 1aa: aconst_null
      // 1ab: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;Ljava/lang/Object;)V
      // 1ae: iload 6
      // 1b0: putstatic a/CJB.v I
      // 1b3: iload 7
      // 1b5: goto 1c2
      // 1b8: ldc2_w -8149146578433430849
      // 1bb: lload 2
      // 1bc: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: putstatic a/CJB.F I
      // 1c5: dload 8
      // 1c7: putstatic a/CJB.X D
      // 1ca: bipush 0
      // 1cb: istore 10
      // 1cd: iload 10
      // 1cf: bipush 4
      // 1d0: if_icmpge 247
      // 1d3: getstatic a/CJB.V [La/VX;
      // 1d6: iload 10
      // 1d8: aaload
      // 1d9: astore 11
      // 1db: aload 4
      // 1dd: ifnonnull 256
      // 1e0: aload 4
      // 1e2: ifnonnull 242
      // 1e5: goto 1f2
      // 1e8: ldc2_w -8149146578433430849
      // 1eb: lload 2
      // 1ec: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: aload 11
      // 1f4: ifnull 23f
      // 1f7: goto 204
      // 1fa: ldc2_w -8149146578433430849
      // 1fd: lload 2
      // 1fe: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: athrow
      // 204: getstatic a/CJB.L [La/VX;
      // 207: iload 10
      // 209: aaload
      // 20a: aload 0
      // 20b: if_acmpne 23f
      // 20e: goto 21b
      // 211: ldc2_w -8149146578433430849
      // 214: lload 2
      // 215: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: athrow
      // 21b: getstatic a/CJB.u [I
      // 21e: iload 10
      // 220: iaload
      // 221: iload 1
      // 222: if_icmpne 23f
      // 225: goto 232
      // 228: ldc2_w -8149146578433430849
      // 22b: lload 2
      // 22c: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: aload 11
      // 234: areturn
      // 235: ldc2_w -8149146578433430849
      // 238: lload 2
      // 239: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: athrow
      // 23f: iinc 10 1
      // 242: aload 4
      // 244: ifnull 1cd
      // 247: aload 0
      // 248: invokevirtual a/VX.lL ()I
      // 24b: iload 1
      // 24c: isub
      // 24d: i2l
      // 24e: bipush 0
      // 24f: iload 6
      // 251: invokestatic java/lang/Math.clamp (JII)I
      // 254: istore 10
      // 256: aload 0
      // 257: invokevirtual a/VX.lE ()I
      // 25a: iload 1
      // 25b: isub
      // 25c: i2l
      // 25d: bipush 0
      // 25e: iload 7
      // 260: invokestatic java/lang/Math.clamp (JII)I
      // 263: istore 11
      // 265: aload 0
      // 266: invokevirtual a/VX.lL ()I
      // 269: aload 0
      // 26a: invokevirtual a/VX.lp ()I
      // 26d: iadd
      // 26e: iload 1
      // 26f: iadd
      // 270: i2l
      // 271: bipush 0
      // 272: iload 6
      // 274: invokestatic java/lang/Math.clamp (JII)I
      // 277: istore 12
      // 279: aload 0
      // 27a: invokevirtual a/VX.lE ()I
      // 27d: aload 0
      // 27e: invokevirtual a/VX.lR ()I
      // 281: iadd
      // 282: iload 1
      // 283: iadd
      // 284: i2l
      // 285: bipush 0
      // 286: iload 7
      // 288: invokestatic java/lang/Math.clamp (JII)I
      // 28b: istore 13
      // 28d: iload 1
      // 28e: i2f
      // 28f: dload 8
      // 291: d2f
      // 292: fdiv
      // 293: fstore 14
      // 295: new a/VX
      // 298: dup
      // 299: bipush 1
      // 29a: iload 10
      // 29c: iload 11
      // 29e: iload 12
      // 2a0: iload 10
      // 2a2: isub
      // 2a3: bipush 0
      // 2a4: invokestatic java/lang/Math.max (II)I
      // 2a7: iload 13
      // 2a9: iload 11
      // 2ab: isub
      // 2ac: bipush 0
      // 2ad: invokestatic java/lang/Math.max (II)I
      // 2b0: aload 0
      // 2b1: invokevirtual a/VX.rU ()F
      // 2b4: fload 14
      // 2b6: fsub
      // 2b7: aload 0
      // 2b8: invokevirtual a/VX.rM ()F
      // 2bb: fload 14
      // 2bd: fsub
      // 2be: aload 0
      // 2bf: invokevirtual a/VX.rN ()F
      // 2c2: fload 14
      // 2c4: fconst_2
      // 2c5: fmul
      // 2c6: fadd
      // 2c7: aload 0
      // 2c8: invokevirtual a/VX.rT ()F
      // 2cb: fload 14
      // 2cd: fconst_2
      // 2ce: fmul
      // 2cf: fadd
      // 2d0: aload 0
      // 2d1: invokevirtual a/VX.FZ ()La/lO;
      // 2d4: invokespecial a/VX.<init> (ZIIIIFFFFLa/lO;)V
      // 2d7: astore 15
      // 2d9: getstatic a/CJB.L [La/VX;
      // 2dc: getstatic a/CJB.M I
      // 2df: aload 0
      // 2e0: aastore
      // 2e1: getstatic a/CJB.u [I
      // 2e4: getstatic a/CJB.M I
      // 2e7: iload 1
      // 2e8: iastore
      // 2e9: getstatic a/CJB.V [La/VX;
      // 2ec: getstatic a/CJB.M I
      // 2ef: aload 15
      // 2f1: aastore
      // 2f2: getstatic a/CJB.M I
      // 2f5: bipush 1
      // 2f6: iadd
      // 2f7: bipush 4
      // 2f8: irem
      // 2f9: putstatic a/CJB.M I
      // 2fc: aload 15
      // 2fe: areturn
      // 2ff: iload 17
      // 301: iload 16
      // 303: ixor
      // 304: sipush 8994
      // 307: ldc2_w 8872300546475794672
      // 30a: lload 2
      // 30b: lxor
      // 30c: invokedynamic o (IJ)I bsm=a/CJB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: ixor
      // 312: tableswitch 38 0 5 -509 -507 -680 -509 -596 -509
      // 338: aconst_null
      // 339: athrow
      // try (12 -> 15): 16 java/lang/IllegalArgumentException
      // try (28 -> 37): 38 java/lang/IllegalArgumentException
      // try (43 -> 48): 49 java/lang/IllegalArgumentException
      // try (64 -> 73): 74 java/lang/IllegalArgumentException
      // try (79 -> 86): 87 java/lang/IllegalArgumentException
      // try (101 -> 109): 110 java/lang/IllegalArgumentException
      // try (133 -> 137): 138 java/lang/IllegalArgumentException
      // try (134 -> 145): 146 java/lang/IllegalArgumentException
      // try (142 -> 152): 153 java/lang/IllegalArgumentException
      // try (150 -> 162): 163 java/lang/IllegalArgumentException
      // try (157 -> 168): 169 java/lang/IllegalArgumentException
      // try (167 -> 182): 183 java/lang/IllegalArgumentException
      // try (199 -> 203): 204 java/lang/IllegalArgumentException
      // try (201 -> 210): 211 java/lang/IllegalArgumentException
      // try (208 -> 220): 221 java/lang/IllegalArgumentException
      // try (215 -> 230): 231 java/lang/IllegalArgumentException
      // try (225 -> 237): 237 java/lang/IllegalArgumentException
   }

   public static void M(VX var0, Runnable var1) {
      Deque var2 = D.get();
      var2.push(var0);

      try {
         var1.run();
      } finally {
         var2.pop();
      }
   }

   public static void B(VX var0, Runnable var1) {
      long var2 = a ^ 31494210206393L;
      long var4 = var2 ^ 56691229700897L;
      VX var6 = T;
      M(var0, () -> {
         var4 = a ^ var4;
         long var5 = var4 ^ 77976979489290L;
         P(new Object[]{var5, var0});

         try {
            var1.run();
         } finally {
            P(new Object[]{var5, var6});
         }
      });
   }

   public static void O() {
      d.clear();
      Y(new Object[0]);
   }

   public static void R(Runnable var0) {
      long var1 = a ^ 131969220508926L;
      long var3 = var1 ^ 152036300026L;
      VX var5 = T;
      M(VX.b(), () -> {
         var3 = a ^ var3;
         long var4 = var3 ^ 19678853850006L;

         try {
            I(new Object[0]);
            var0.run();
         } finally {
            P(new Object[]{var4, var5});
         }
      });
   }

   private static void G(Object[] var0) {
      long var1 = (Long)var0[1];
      Ra var3 = (Ra)var0[0];
      var1 = a ^ var1;
      long var4 = var1 ^ 117952135524960L;
      String var6 = b<"U">(6981925232672660335L, var1);

      Deque var10000;
      label21: {
         label20: {
            try {
               var10000 = d;
               if (var6 != null) {
                  break label21;
               }

               if (d.isEmpty()) {
                  break label20;
               }
            } catch (IllegalArgumentException var7) {
               throw b<"U">(var7, 6981736688790684851L, var1);
            }

            var3 = W(new Object[]{d.peek(), var3});
         }

         var10000 = d;
      }

      var10000.push(var3);
      S(new Object[]{var3, var4});
   }

   private static void S(Object[] var0) {
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      long var4 = var2 ^ 73841671072055L;
      P(new Object[]{var4, Y((Ra)var0[0])});
   }

   public static boolean E() {
      return R(T(new Object[0]));
   }

   public static boolean R(VX param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJB.a J
      // 03: ldc2_w 30370176594992
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4318509831600603238
      // 0b: lload 1
      // 0c: invokedynamic U (JJ)Ljava/lang/String; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: invokevirtual a/VX.Qv ()Z
      // 1a: ifeq 78
      // 1d: goto 2a
      // 20: ldc2_w -4318592817907769274
      // 23: lload 1
      // 24: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -4318592817907769274
      // 31: lload 1
      // 32: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: invokevirtual a/VX.lp ()I
      // 3b: aload 3
      // 3c: ifnonnull 75
      // 3f: ifle 74
      // 42: goto 4f
      // 45: ldc2_w -4318592817907769274
      // 48: lload 1
      // 49: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: invokevirtual a/VX.lR ()I
      // 53: aload 3
      // 54: ifnonnull 75
      // 57: goto 64
      // 5a: ldc2_w -4318592817907769274
      // 5d: lload 1
      // 5e: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: ifgt 78
      // 67: goto 74
      // 6a: ldc2_w -4318592817907769274
      // 6d: lload 1
      // 6e: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: bipush 1
      // 75: goto 79
      // 78: bipush 0
      // 79: ireturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (24 -> 28): 29 java/lang/IllegalArgumentException
      // try (27 -> 37): 38 java/lang/IllegalArgumentException
      // try (33 -> 43): 44 java/lang/IllegalArgumentException
   }

   private static void Y(Object[] var0) {
      d.clear();
      I(new Object[0]);
   }

   private static void I(Object[] var0) {
      ia.N().u().T();
      T = VX.b();
   }

   public static VX Y(Ra param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJB.a J
      // 003: ldc2_w 106292610620582
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -1402896557682731252
      // 00b: lload 1
      // 00c: invokedynamic U (JJ)Ljava/lang/String; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: bipush 0
      // 012: anewarray 4
      // 015: invokestatic a/CJB.o ([Ljava/lang/Object;)La/nQ;
      // 018: astore 4
      // 01a: aload 4
      // 01c: invokeinterface a/nQ.s ()I 1
      // 021: istore 5
      // 023: aload 4
      // 025: invokeinterface a/nQ.T ()I 1
      // 02a: istore 6
      // 02c: astore 3
      // 02d: invokestatic a/G6.B ()D
      // 030: dstore 7
      // 032: getstatic a/CJB.B La/VX;
      // 035: aload 3
      // 036: ifnonnull 191
      // 039: ifnull 165
      // 03c: goto 049
      // 03f: ldc2_w -1403085114478966576
      // 042: lload 1
      // 043: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: aload 0
      // 04a: aload 3
      // 04b: ifnonnull 166
      // 04e: goto 05b
      // 051: ldc2_w -1403085114478966576
      // 054: lload 1
      // 055: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: invokevirtual a/Ra.v ()F
      // 05e: getstatic a/CJB.r F
      // 061: invokestatic java/lang/Float.compare (FF)I
      // 064: ifne 165
      // 067: goto 074
      // 06a: ldc2_w -1403085114478966576
      // 06d: lload 1
      // 06e: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 0
      // 075: aload 3
      // 076: ifnonnull 166
      // 079: goto 086
      // 07c: ldc2_w -1403085114478966576
      // 07f: lload 1
      // 080: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: invokevirtual a/Ra.l ()F
      // 089: getstatic a/CJB.l F
      // 08c: invokestatic java/lang/Float.compare (FF)I
      // 08f: ifne 165
      // 092: goto 09f
      // 095: ldc2_w -1403085114478966576
      // 098: lload 1
      // 099: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aload 0
      // 0a0: aload 3
      // 0a1: ifnonnull 166
      // 0a4: goto 0b1
      // 0a7: ldc2_w -1403085114478966576
      // 0aa: lload 1
      // 0ab: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: invokevirtual a/Ra.c ()F
      // 0b4: getstatic a/CJB.R F
      // 0b7: invokestatic java/lang/Float.compare (FF)I
      // 0ba: ifne 165
      // 0bd: goto 0ca
      // 0c0: ldc2_w -1403085114478966576
      // 0c3: lload 1
      // 0c4: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: aload 0
      // 0cb: aload 3
      // 0cc: ifnonnull 166
      // 0cf: goto 0dc
      // 0d2: ldc2_w -1403085114478966576
      // 0d5: lload 1
      // 0d6: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: invokevirtual a/Ra.n ()F
      // 0df: getstatic a/CJB.z F
      // 0e2: invokestatic java/lang/Float.compare (FF)I
      // 0e5: ifne 165
      // 0e8: goto 0f5
      // 0eb: ldc2_w -1403085114478966576
      // 0ee: lload 1
      // 0ef: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: iload 5
      // 0f7: aload 3
      // 0f8: ifnonnull 12a
      // 0fb: goto 108
      // 0fe: ldc2_w -1403085114478966576
      // 101: lload 1
      // 102: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: getstatic a/CJB.g I
      // 10b: if_icmpne 165
      // 10e: goto 11b
      // 111: ldc2_w -1403085114478966576
      // 114: lload 1
      // 115: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: iload 6
      // 11d: goto 12a
      // 120: ldc2_w -1403085114478966576
      // 123: lload 1
      // 124: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: aload 3
      // 12b: ifnonnull 154
      // 12e: getstatic a/CJB.Z I
      // 131: if_icmpne 165
      // 134: goto 141
      // 137: ldc2_w -1403085114478966576
      // 13a: lload 1
      // 13b: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: dload 7
      // 143: getstatic a/CJB.I D
      // 146: dcmpl
      // 147: goto 154
      // 14a: ldc2_w -1403085114478966576
      // 14d: lload 1
      // 14e: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: ifne 165
      // 157: getstatic a/CJB.B La/VX;
      // 15a: areturn
      // 15b: ldc2_w -1403085114478966576
      // 15e: lload 1
      // 15f: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: aload 0
      // 166: iload 5
      // 168: iload 6
      // 16a: dload 7
      // 16c: bipush 4
      // 16d: anewarray 4
      // 170: dup_x2
      // 171: dup_x2
      // 172: pop
      // 173: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 176: bipush 3
      // 177: swap
      // 178: aastore
      // 179: dup_x1
      // 17a: swap
      // 17b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17e: bipush 2
      // 17f: swap
      // 180: aastore
      // 181: dup_x1
      // 182: swap
      // 183: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 186: bipush 1
      // 187: swap
      // 188: aastore
      // 189: dup_x1
      // 18a: swap
      // 18b: bipush 0
      // 18c: swap
      // 18d: aastore
      // 18e: invokestatic a/CJB.a ([Ljava/lang/Object;)La/VX;
      // 191: astore 9
      // 193: aload 0
      // 194: invokevirtual a/Ra.v ()F
      // 197: putstatic a/CJB.r F
      // 19a: aload 0
      // 19b: invokevirtual a/Ra.l ()F
      // 19e: putstatic a/CJB.l F
      // 1a1: aload 0
      // 1a2: invokevirtual a/Ra.c ()F
      // 1a5: putstatic a/CJB.R F
      // 1a8: aload 0
      // 1a9: invokevirtual a/Ra.n ()F
      // 1ac: putstatic a/CJB.z F
      // 1af: aload 9
      // 1b1: putstatic a/CJB.B La/VX;
      // 1b4: iload 5
      // 1b6: putstatic a/CJB.g I
      // 1b9: iload 6
      // 1bb: putstatic a/CJB.Z I
      // 1be: dload 7
      // 1c0: putstatic a/CJB.I D
      // 1c3: aload 9
      // 1c5: areturn
      // try (20 -> 24): 25 java/lang/IllegalArgumentException
      // try (23 -> 32): 33 java/lang/IllegalArgumentException
      // try (29 -> 41): 42 java/lang/IllegalArgumentException
      // try (37 -> 49): 50 java/lang/IllegalArgumentException
      // try (46 -> 58): 59 java/lang/IllegalArgumentException
      // try (54 -> 66): 67 java/lang/IllegalArgumentException
      // try (63 -> 75): 76 java/lang/IllegalArgumentException
      // try (71 -> 83): 84 java/lang/IllegalArgumentException
      // try (80 -> 92): 93 java/lang/IllegalArgumentException
      // try (88 -> 100): 101 java/lang/IllegalArgumentException
      // try (97 -> 107): 108 java/lang/IllegalArgumentException
      // try (105 -> 113): 114 java/lang/IllegalArgumentException
      // try (118 -> 122): 123 java/lang/IllegalArgumentException
      // try (120 -> 130): 131 java/lang/IllegalArgumentException
      // try (135 -> 138): 138 java/lang/IllegalArgumentException
   }

   private static VX a(Object[] var0) {
      Ra var5 = (Ra)var0[0];
      int var1 = (Integer)var0[1];
      double var3 = (Double)var0[3];
      int var2 = (Integer)var0[2];
      float var6 = var5.v() * (float)var3;
      float var7 = var5.l() * (float)var3;
      float var8 = (var5.v() + var5.c()) * (float)var3;
      float var9 = (var5.l() + var5.n()) * (float)var3;
      int var10 = (int)Math.floor(var6);
      int var11 = (int)Math.floor(var2 - Math.ceil(var9) + 0.5);
      int var12 = (int)Math.ceil(var8);
      int var13 = var2 - (int)Math.floor(var7);
      var10 = Math.clamp(var10, 0, var1);
      var11 = Math.clamp(var11, 0, var2);
      var12 = Math.clamp(var12, 0, var1);
      var13 = Math.clamp(var13, 0, var2);
      return new VX(true, var10, var11, Math.max(0, var12 - var10), Math.max(0, var13 - var11), var5.v(), var5.l(), var5.c(), var5.n(), null);
   }

   private static VX T(Object[] var0) {
      return o();
   }

   private static void P(Object[] param0) {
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
      // 0e: checkcast a/VX
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/CJB.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -309657179454193608
      // 1c: lload 1
      // 1d: invokedynamic U (JJ)Ljava/lang/String; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 3
      // 25: aload 4
      // 27: ifnonnull 6e
      // 2a: invokevirtual a/VX.Qv ()Z
      // 2d: lload 1
      // 2e: lconst_1
      // 2f: lcmp
      // 30: iflt 73
      // 33: ifeq 72
      // 36: goto 43
      // 39: ldc2_w -309845772564701212
      // 3c: lload 1
      // 3d: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: invokestatic a/ia.N ()La/ia;
      // 46: invokeinterface a/ia.u ()La/Hw; 1
      // 4b: aload 3
      // 4c: invokevirtual a/VX.lL ()I
      // 4f: aload 3
      // 50: invokevirtual a/VX.lE ()I
      // 53: aload 3
      // 54: invokevirtual a/VX.lp ()I
      // 57: aload 3
      // 58: invokevirtual a/VX.lR ()I
      // 5b: invokeinterface a/Hw.Z (IIII)V 5
      // 60: aload 3
      // 61: goto 6e
      // 64: ldc2_w -309845772564701212
      // 67: lload 1
      // 68: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: putstatic a/CJB.T La/VX;
      // 71: return
      // 72: bipush 0
      // 73: anewarray 4
      // 76: invokestatic a/CJB.I ([Ljava/lang/Object;)V
      // 79: return
      // try (21 -> 30): 31 java/lang/IllegalArgumentException
      // try (24 -> 47): 48 java/lang/IllegalArgumentException
   }

   private static Ra W(Object[] var0) {
      Ra var2 = (Ra)var0[0];
      Ra var1 = (Ra)var0[1];
      float var3 = Math.max(var2.v(), var1.v());
      float var4 = Math.max(var2.l(), var1.l());
      float var5 = Math.min(var2.x(), var1.x());
      float var6 = Math.min(var2.t(), var1.t());
      float var7 = Math.max(0.0F, var5 - var3);
      float var8 = Math.max(0.0F, var6 - var4);
      return new Ra(var3, var4, var7, var8);
   }

   public static boolean w(float param0, float param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJB.a J
      // 03: ldc2_w 113949751201869
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -2275181969215136793
      // 0c: lload 4
      // 0e: invokedynamic U (JJ)Ljava/lang/String; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: getstatic a/CJB.d Ljava/util/Deque;
      // 18: invokeinterface java/util/Deque.isEmpty ()Z 1
      // 1d: aload 6
      // 1f: ifnonnull 34
      // 22: ifeq 35
      // 25: goto 33
      // 28: ldc2_w -2275379341394525125
      // 2b: lload 4
      // 2d: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: bipush 1
      // 34: ireturn
      // 35: fload 0
      // 36: fload 2
      // 37: fadd
      // 38: fstore 7
      // 3a: fload 1
      // 3b: fload 3
      // 3c: fadd
      // 3d: fstore 8
      // 3f: getstatic a/CJB.d Ljava/util/Deque;
      // 42: invokeinterface java/util/Deque.peek ()Ljava/lang/Object; 1
      // 47: checkcast a/Ra
      // 4a: astore 9
      // 4c: fload 7
      // 4e: aload 6
      // 50: ifnonnull 79
      // 53: aload 9
      // 55: invokevirtual a/Ra.v ()F
      // 58: fcmpl
      // 59: ifle f0
      // 5c: goto 6a
      // 5f: ldc2_w -2275379341394525125
      // 62: lload 4
      // 64: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: fload 0
      // 6b: goto 79
      // 6e: ldc2_w -2275379341394525125
      // 71: lload 4
      // 73: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 9
      // 7b: aload 6
      // 7d: ifnonnull a7
      // 80: invokevirtual a/Ra.x ()F
      // 83: fcmpg
      // 84: ifge f0
      // 87: goto 95
      // 8a: ldc2_w -2275379341394525125
      // 8d: lload 4
      // 8f: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: fload 8
      // 97: aload 9
      // 99: goto a7
      // 9c: ldc2_w -2275379341394525125
      // 9f: lload 4
      // a1: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: athrow
      // a7: invokevirtual a/Ra.l ()F
      // aa: aload 6
      // ac: ifnonnull d5
      // af: fcmpl
      // b0: ifle f0
      // b3: goto c1
      // b6: ldc2_w -2275379341394525125
      // b9: lload 4
      // bb: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: athrow
      // c1: fload 1
      // c2: aload 9
      // c4: invokevirtual a/Ra.t ()F
      // c7: goto d5
      // ca: ldc2_w -2275379341394525125
      // cd: lload 4
      // cf: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4: athrow
      // d5: fcmpg
      // d6: aload 6
      // d8: ifnonnull ed
      // db: ifge f0
      // de: goto ec
      // e1: ldc2_w -2275379341394525125
      // e4: lload 4
      // e6: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: athrow
      // ec: bipush 1
      // ed: goto f1
      // f0: bipush 0
      // f1: ireturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (32 -> 39): 40 java/lang/IllegalArgumentException
      // try (35 -> 45): 46 java/lang/IllegalArgumentException
      // try (50 -> 56): 57 java/lang/IllegalArgumentException
      // try (53 -> 63): 64 java/lang/IllegalArgumentException
      // try (68 -> 73): 74 java/lang/IllegalArgumentException
      // try (71 -> 81): 82 java/lang/IllegalArgumentException
      // try (86 -> 90): 91 java/lang/IllegalArgumentException
   }

   public static boolean T(_F var0) {
      return G(var0.O(), var0.F());
   }

   public static boolean G(double param0, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJB.a J
      // 03: ldc2_w 89852141384087
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -9099848403641714115
      // 0c: lload 4
      // 0e: invokedynamic U (JJ)Ljava/lang/String; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: getstatic a/CJB.d Ljava/util/Deque;
      // 18: aload 6
      // 1a: ifnonnull 48
      // 1d: invokeinterface java/util/Deque.isEmpty ()Z 1
      // 22: ifeq 40
      // 25: goto 33
      // 28: ldc2_w -9100072176783743519
      // 2b: lload 4
      // 2d: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: bipush 1
      // 34: ireturn
      // 35: ldc2_w -9100072176783743519
      // 38: lload 4
      // 3a: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: getstatic a/CJB.d Ljava/util/Deque;
      // 43: invokeinterface java/util/Deque.peek ()Ljava/lang/Object; 1
      // 48: checkcast a/Ra
      // 4b: astore 7
      // 4d: aload 7
      // 4f: dload 0
      // 50: dload 2
      // 51: invokevirtual a/Ra.b (DD)Z
      // 54: ireturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 20): 20 java/lang/IllegalArgumentException
   }

   public static int G() {
      return d.size();
   }

   private static nQ o(Object[] var0) {
      return ia.N().J();
   }

   static {
      a();
      long var0 = a ^ 65005861404778L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[11];
      int var5 = 0;
      String var6 = "\u0013ñÂÅ¥ßJkrËðw\u0091fÈ§~\u008f\u0084÷¹\u0094ÂÄG\u0001Ù¼^k\u001dé\u0088t±b\fn@~ReÀü\r¶%\u0013½\u0016^vFJ~\u008eîÀv\u0087\u0018(RÓµ\u0007\u009cåÓ³6\u0001";
      int var7 = "\u0013ñÂÅ¥ßJkrËðw\u0091fÈ§~\u008f\u0084÷¹\u0094ÂÄG\u0001Ù¼^k\u001dé\u0088t±b\fn@~ReÀü\r¶%\u0013½\u0016^vFJ~\u008eîÀv\u0087\u0018(RÓµ\u0007\u009cåÓ³6\u0001"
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
                     b = var8;
                     c = new ConcurrentHashMap();
                     W = a<"o">(29150, var0 ^ 8267486706116283553L);
                     d = new ArrayDeque<>();
                     D = ThreadLocal.withInitial(ArrayDeque::new);
                     L = new VX[4];
                     u = new int[4];
                     V = new VX[4];
                     T = VX.b();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "»}ó\u00ad\u0015\u00ad³âÉºÊz\u0098q\u00adå";
                  var7 = "»}ó\u00ad\u0015\u00ad³âÉºÊz\u0098q\u00adå".length();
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

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3378;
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
         throw new RuntimeException("a/CJB", var15);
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
         throw new RuntimeException("a/CJB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 60;
         case 1 -> 40;
         case 2 -> 3;
         case 3 -> 47;
         case 4 -> 7;
         case 5 -> 16;
         case 6 -> 32;
         case 7 -> 52;
         case 8 -> 6;
         case 9 -> 9;
         case 10 -> 11;
         case 11 -> 4;
         case 12 -> 41;
         case 13 -> 58;
         case 14 -> 42;
         case 15 -> 53;
         case 16 -> 13;
         case 17 -> 0;
         case 18 -> 30;
         case 19 -> 26;
         case 20 -> 54;
         case 21 -> 43;
         case 22 -> 33;
         case 23 -> 8;
         case 24 -> 46;
         case 25 -> 15;
         case 26 -> 50;
         case 27 -> 10;
         case 28 -> 61;
         case 29 -> 51;
         case 30 -> 38;
         case 31 -> 23;
         case 32 -> 24;
         case 33 -> 37;
         case 34 -> 56;
         case 35 -> 34;
         case 36 -> 1;
         case 37 -> 18;
         case 38 -> 62;
         case 39 -> 5;
         case 40 -> 55;
         case 41 -> 17;
         case 42 -> 45;
         case 43 -> 63;
         case 44 -> 19;
         case 45 -> 14;
         case 46 -> 22;
         case 47 -> 48;
         case 48 -> 35;
         case 49 -> 20;
         case 50 -> 25;
         case 51 -> 39;
         case 52 -> 36;
         case 53 -> 21;
         case 54 -> 59;
         case 55 -> 28;
         case 56 -> 31;
         case 57 -> 57;
         case 58 -> 44;
         case 59 -> 27;
         case 60 -> 49;
         case 61 -> 29;
         case 62 -> 12;
         default -> 2;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "ub_?s";
      f[1] = "e}oC->nr~\fJ>cy~Co\u0013}{lOf<{YaAf\"{uvL";
      f[2] = "4\u001c{S";
      f[3] = "*c2S\u0002R!l#\u001c\u007fJ2k*U";
      f[4] = "$}(\u000b4=/r9DU3$y=\u001e";
      f[5] = "3\r#DDRk\u00030#F=n[gX\u0010]-[>_/\u0004>\n$\u001cOG>S##";
      f[6] = "_sV@9\f\u001f#\u0011\u000b]\u0000f'\u0013\n%\u0019\ro\nTa`";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, CJB.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(289945738846585L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(289945738846585L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(289945738846585L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 'N' && var8 != 228 && var8 != 186) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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
         throw new RuntimeException("a/CJB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
