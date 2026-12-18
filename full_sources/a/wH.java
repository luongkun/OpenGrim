package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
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

public class wH {
   private static final int z;
   private static final int C;
   private static final Set<CNM> u;
   private static final Set<CNM> k;
   private static final Set<CNM> F;
   private static final Set<CNM> m;
   private static final double W = 0.5;
   private static final double V = 1.0;
   private static final double q = 0.5;
   private static final double x = 1.0E-6;
   public static final double U = 0.15;
   private static final Set<CNM> J;
   private final int[] H = new int[ia.N().w().x()];
   private final float[] T = new float[ia.N().w().x()];
   private final float[] P = new float[ia.N().w().x()];
   private final byte[] Z = new byte[ia.N().w().x()];
   private static final long a = odd.Sl(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   public float i(i9 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wH.a J
      // 03: ldc2_w 27143214884086
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 11487038979310
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -6390024449271209928
      // 14: lload 2
      // 15: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 1
      // 1b: aconst_null
      // 1c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1f: pop
      // 20: astore 6
      // 22: aload 1
      // 23: invokeinterface a/i9.x ()I 1
      // 28: istore 7
      // 2a: iload 7
      // 2c: aload 6
      // 2e: ifnonnull 43
      // 31: iflt 4b
      // 34: goto 41
      // 37: ldc2_w -6389936216350549712
      // 3a: lload 2
      // 3b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: iload 7
      // 43: aload 0
      // 44: getfield a/wH.P [F
      // 47: arraylength
      // 48: if_icmplt 84
      // 4b: aload 1
      // 4c: invokestatic a/ia.N ()La/ia;
      // 4f: invokeinterface a/ia.w ()La/CE3; 1
      // 54: invokeinterface a/CE3.p ()La/bf; 1
      // 59: getstatic a/wX.e La/wX;
      // 5c: invokeinterface a/i9.c (La/bf;La/wX;)La/Kr; 3
      // 61: lload 4
      // 63: bipush 2
      // 64: anewarray 4
      // 67: dup_x2
      // 68: dup_x2
      // 69: pop
      // 6a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6d: bipush 1
      // 6e: swap
      // 6f: aastore
      // 70: dup_x1
      // 71: swap
      // 72: bipush 0
      // 73: swap
      // 74: aastore
      // 75: invokestatic a/wH.G ([Ljava/lang/Object;)D
      // 78: d2f
      // 79: freturn
      // 7a: ldc2_w -6389936216350549712
      // 7d: lload 2
      // 7e: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 0
      // 85: getfield a/wH.P [F
      // 88: iload 7
      // 8a: faload
      // 8b: fstore 8
      // 8d: fload 8
      // 8f: aload 6
      // 91: ifnonnull e1
      // 94: fconst_0
      // 95: fcmpl
      // 96: ifeq b3
      // 99: goto a6
      // 9c: ldc2_w -6389936216350549712
      // 9f: lload 2
      // a0: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: fload 8
      // a8: freturn
      // a9: ldc2_w -6389936216350549712
      // ac: lload 2
      // ad: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: aload 1
      // b4: invokestatic a/ia.N ()La/ia;
      // b7: invokeinterface a/ia.w ()La/CE3; 1
      // bc: invokeinterface a/CE3.p ()La/bf; 1
      // c1: getstatic a/wX.e La/wX;
      // c4: invokeinterface a/i9.c (La/bf;La/wX;)La/Kr; 3
      // c9: lload 4
      // cb: bipush 2
      // cc: anewarray 4
      // cf: dup_x2
      // d0: dup_x2
      // d1: pop
      // d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d5: bipush 1
      // d6: swap
      // d7: aastore
      // d8: dup_x1
      // d9: swap
      // da: bipush 0
      // db: swap
      // dc: aastore
      // dd: invokestatic a/wH.G ([Ljava/lang/Object;)D
      // e0: d2f
      // e1: fstore 9
      // e3: aload 0
      // e4: getfield a/wH.P [F
      // e7: iload 7
      // e9: fload 9
      // eb: fastore
      // ec: fload 9
      // ee: freturn
      // try (21 -> 25): 26 java/lang/MatchException
      // try (31 -> 59): 59 java/lang/MatchException
      // try (68 -> 74): 75 java/lang/MatchException
      // try (71 -> 81): 81 java/lang/MatchException
   }

   public float D(i9 param1, i9 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/wH.a J
      // 003: ldc2_w 50694331083382
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 7625196883896839864
      // 00b: lload 3
      // 00c: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 1
      // 012: aconst_null
      // 013: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 016: pop
      // 017: astore 5
      // 019: aload 2
      // 01a: aconst_null
      // 01b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 01e: pop
      // 01f: aload 1
      // 020: invokeinterface a/i9.x ()I 1
      // 025: istore 6
      // 027: invokestatic a/ia.N ()La/ia;
      // 02a: invokeinterface a/ia.w ()La/CE3; 1
      // 02f: aload 2
      // 030: invokeinterface a/i9.O ()La/CNM; 1
      // 035: invokeinterface a/CE3.c (La/CNM;)F 2
      // 03a: fstore 7
      // 03c: fload 7
      // 03e: aload 5
      // 040: ifnonnull 0ab
      // 043: fconst_1
      // 044: fcmpl
      // 045: ifne 083
      // 048: goto 055
      // 04b: ldc2_w 7625249929630537648
      // 04e: lload 3
      // 04f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: iload 6
      // 057: aload 5
      // 059: ifnonnull 07b
      // 05c: goto 069
      // 05f: ldc2_w 7625249929630537648
      // 062: lload 3
      // 063: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: iflt 083
      // 06c: goto 079
      // 06f: ldc2_w 7625249929630537648
      // 072: lload 3
      // 073: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: iload 6
      // 07b: aload 0
      // 07c: getfield a/wH.T [F
      // 07f: arraylength
      // 080: if_icmplt 0ac
      // 083: invokestatic a/ia.N ()La/ia;
      // 086: invokeinterface a/ia.w ()La/CE3; 1
      // 08b: aload 1
      // 08c: invokeinterface a/i9.O ()La/CNM; 1
      // 091: invokeinterface a/CE3.h (La/CNM;)F 2
      // 096: f2d
      // 097: fload 7
      // 099: f2d
      // 09a: invokestatic a/kC.X (DD)D
      // 09d: d2f
      // 09e: goto 0ab
      // 0a1: ldc2_w 7625249929630537648
      // 0a4: lload 3
      // 0a5: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: freturn
      // 0ac: aload 0
      // 0ad: getfield a/wH.T [F
      // 0b0: iload 6
      // 0b2: faload
      // 0b3: fstore 8
      // 0b5: fload 8
      // 0b7: aload 5
      // 0b9: ifnonnull 107
      // 0bc: fconst_0
      // 0bd: fcmpl
      // 0be: ifeq 0db
      // 0c1: goto 0ce
      // 0c4: ldc2_w 7625249929630537648
      // 0c7: lload 3
      // 0c8: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: fload 8
      // 0d0: freturn
      // 0d1: ldc2_w 7625249929630537648
      // 0d4: lload 3
      // 0d5: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: invokestatic a/ia.N ()La/ia;
      // 0de: invokeinterface a/ia.w ()La/CE3; 1
      // 0e3: aload 1
      // 0e4: invokeinterface a/i9.O ()La/CNM; 1
      // 0e9: invokeinterface a/CE3.h (La/CNM;)F 2
      // 0ee: f2d
      // 0ef: invokestatic a/ia.N ()La/ia;
      // 0f2: invokeinterface a/ia.w ()La/CE3; 1
      // 0f7: aload 1
      // 0f8: invokeinterface a/i9.O ()La/CNM; 1
      // 0fd: invokeinterface a/CE3.c (La/CNM;)F 2
      // 102: f2d
      // 103: invokestatic a/kC.X (DD)D
      // 106: d2f
      // 107: fstore 9
      // 109: aload 0
      // 10a: getfield a/wH.T [F
      // 10d: iload 6
      // 10f: fload 9
      // 111: fastore
      // 112: fload 9
      // 114: freturn
      // try (25 -> 31): 32 java/lang/MatchException
      // try (28 -> 39): 40 java/lang/MatchException
      // try (36 -> 45): 46 java/lang/MatchException
      // try (51 -> 65): 66 java/lang/MatchException
      // try (76 -> 82): 83 java/lang/MatchException
      // try (79 -> 89): 89 java/lang/MatchException
   }

   public boolean e(i9 param1, dT param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wH.a J
      // 03: ldc2_w 62752674227936
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -1926358511024496082
      // 0b: lload 3
      // 0c: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 2
      // 12: aconst_null
      // 13: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 16: pop
      // 17: astore 5
      // 19: aload 0
      // 1a: aload 1
      // 1b: invokevirtual a/wH.f (La/i9;)I
      // 1e: aload 5
      // 20: ifnonnull 46
      // 23: aload 2
      // 24: invokevirtual a/dT.K ()I
      // 27: iand
      // 28: ifeq 49
      // 2b: goto 38
      // 2e: ldc2_w -1926340658118730970
      // 31: lload 3
      // 32: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: bipush 1
      // 39: goto 46
      // 3c: ldc2_w -1926340658118730970
      // 3f: lload 3
      // 40: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: goto 4a
      // 49: bipush 0
      // 4a: ireturn
      // try (12 -> 21): 22 java/lang/MatchException
      // try (17 -> 27): 28 java/lang/MatchException
   }

   public static boolean K(i9 var0) {
      Objects.requireNonNull(var0, null);
      return J.contains(var0.O());
   }

   public static boolean w(i9 var0) {
      long var1 = a ^ 97775014831998L;
      long var3 = var1 ^ 82182440019474L;
      Objects.requireNonNull(var0, null);
      return Q(new Object[]{var0, var3, var0.O()});
   }

   public static @Nullable W5 L(i9 param0, iq param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/wH.a J
      // 003: ldc2_w 17527736111750
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 56915431320474
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: aload 0
      // 012: aconst_null
      // 013: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 016: pop
      // 017: ldc2_w -3377130440984717752
      // 01a: lload 2
      // 01b: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: aload 1
      // 021: aconst_null
      // 022: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 025: pop
      // 026: astore 6
      // 028: aconst_null
      // 029: astore 7
      // 02b: dconst_0
      // 02c: dstore 8
      // 02e: aload 0
      // 02f: invokestatic a/ia.N ()La/ia;
      // 032: invokeinterface a/ia.w ()La/CE3; 1
      // 037: invokeinterface a/CE3.p ()La/bf; 1
      // 03c: getstatic a/wX.e La/wX;
      // 03f: invokeinterface a/i9.e (La/bf;La/wX;)La/Kr; 3
      // 044: aload 1
      // 045: invokeinterface a/Kr.U (La/iq;)La/Kr; 2
      // 04a: invokeinterface a/Kr.c ()Ljava/util/List; 1
      // 04f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 054: astore 10
      // 056: aload 10
      // 058: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 05d: ifeq 106
      // 060: aload 10
      // 062: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 067: checkcast a/W5
      // 06a: astore 11
      // 06c: aload 6
      // 06e: ifnonnull 13f
      // 071: getstatic a/I.G [I
      // 074: aload 1
      // 075: invokevirtual a/iq.Q ()La/CU;
      // 078: invokevirtual a/CU.ordinal ()I
      // 07b: iaload
      // 07c: tableswitch 38 1 3 58 72 86
      // 098: ldc2_w -3377007565394677952
      // 09b: lload 2
      // 09c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: new java/lang/MatchException
      // 0a5: dup
      // 0a6: aconst_null
      // 0a7: aconst_null
      // 0a8: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0ab: athrow
      // 0ac: ldc2_w -3377007565394677952
      // 0af: lload 2
      // 0b0: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 11
      // 0b8: invokevirtual a/W5.X ()D
      // 0bb: aload 11
      // 0bd: invokevirtual a/W5.w ()D
      // 0c0: dmul
      // 0c1: goto 0dd
      // 0c4: aload 11
      // 0c6: invokevirtual a/W5.r ()D
      // 0c9: aload 11
      // 0cb: invokevirtual a/W5.w ()D
      // 0ce: dmul
      // 0cf: goto 0dd
      // 0d2: aload 11
      // 0d4: invokevirtual a/W5.r ()D
      // 0d7: aload 11
      // 0d9: invokevirtual a/W5.X ()D
      // 0dc: dmul
      // 0dd: dstore 12
      // 0df: aload 6
      // 0e1: ifnonnull 0fd
      // 0e4: dload 12
      // 0e6: dload 8
      // 0e8: dcmpl
      // 0e9: ifle 101
      // 0ec: goto 0f9
      // 0ef: ldc2_w -3377007565394677952
      // 0f2: lload 2
      // 0f3: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: dload 12
      // 0fb: dstore 8
      // 0fd: aload 11
      // 0ff: astore 7
      // 101: aload 6
      // 103: ifnull 056
      // 106: aload 7
      // 108: aload 6
      // 10a: ifnonnull 11f
      // 10d: ifnull 13f
      // 110: goto 11d
      // 113: ldc2_w -3377007565394677952
      // 116: lload 2
      // 117: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: aload 7
      // 11f: lload 4
      // 121: aload 1
      // 122: bipush 3
      // 123: anewarray 4
      // 126: dup_x1
      // 127: swap
      // 128: bipush 2
      // 129: swap
      // 12a: aastore
      // 12b: dup_x2
      // 12c: dup_x2
      // 12d: pop
      // 12e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 131: bipush 1
      // 132: swap
      // 133: aastore
      // 134: dup_x1
      // 135: swap
      // 136: bipush 0
      // 137: swap
      // 138: aastore
      // 139: invokestatic a/wH.P ([Ljava/lang/Object;)Z
      // 13c: ifeq 143
      // 13f: aconst_null
      // 140: goto 145
      // 143: aload 7
      // 145: ldc2_w -3376900082997482046
      // 148: lload 2
      // 149: invokedynamic V (JJ)Z bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ifeq 16a
      // 151: ldc_w "eYKq8b"
      // 154: ldc2_w -3376947417704387351
      // 157: lload 2
      // 158: invokedynamic V (Ljava/lang/Object;JJ)V bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: goto 16a
      // 160: ldc2_w -3377007565394677952
      // 163: lload 2
      // 164: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: areturn
      // try (44 -> 52): 52 java/lang/MatchException
      // try (46 -> 62): 62 java/lang/MatchException
      // try (84 -> 90): 91 java/lang/MatchException
      // try (101 -> 105): 106 java/lang/MatchException
      // try (137 -> 145): 146 java/lang/MatchException
   }

   private static boolean P(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/W5
      // 011: astore 4
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast a/iq
      // 019: astore 1
      // 01a: pop
      // 01b: getstatic a/wH.a J
      // 01e: lload 2
      // 01f: lxor
      // 020: lstore 2
      // 021: ldc2_w -495898878222156172
      // 024: lload 2
      // 025: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: astore 5
      // 02c: aload 1
      // 02d: invokevirtual a/iq.Q ()La/CU;
      // 030: aload 5
      // 032: ifnonnull 09e
      // 035: getstatic a/CU.h La/CU;
      // 038: if_acmpeq 073
      // 03b: goto 048
      // 03e: ldc2_w -495880999680817284
      // 041: lload 2
      // 042: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: aload 4
      // 04a: invokevirtual a/W5.r ()D
      // 04d: ldc2_w 0.3
      // 050: dcmpg
      // 051: aload 5
      // 053: ifnonnull 105
      // 056: goto 063
      // 059: ldc2_w -495880999680817284
      // 05c: lload 2
      // 05d: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: iflt 104
      // 066: goto 073
      // 069: ldc2_w -495880999680817284
      // 06c: lload 2
      // 06d: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 1
      // 074: ldc2_w 8350110239544406297
      // 077: lload 2
      // 078: lcmp
      // 079: iflt 0d0
      // 07c: aload 5
      // 07e: ifnonnull 0d0
      // 081: goto 08e
      // 084: ldc2_w -495880999680817284
      // 087: lload 2
      // 088: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: invokevirtual a/iq.Q ()La/CU;
      // 091: goto 09e
      // 094: ldc2_w -495880999680817284
      // 097: lload 2
      // 098: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: getstatic a/CU.G La/CU;
      // 0a1: if_acmpeq 0cf
      // 0a4: aload 4
      // 0a6: invokevirtual a/W5.X ()D
      // 0a9: ldc2_w 0.3
      // 0ac: dcmpg
      // 0ad: aload 5
      // 0af: ifnonnull 105
      // 0b2: goto 0bf
      // 0b5: ldc2_w -495880999680817284
      // 0b8: lload 2
      // 0b9: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: iflt 104
      // 0c2: goto 0cf
      // 0c5: ldc2_w -495880999680817284
      // 0c8: lload 2
      // 0c9: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 1
      // 0d0: invokevirtual a/iq.Q ()La/CU;
      // 0d3: getstatic a/CU.V La/CU;
      // 0d6: if_acmpeq 108
      // 0d9: aload 4
      // 0db: invokevirtual a/W5.w ()D
      // 0de: ldc2_w 0.3
      // 0e1: dcmpg
      // 0e2: aload 5
      // 0e4: ifnonnull 105
      // 0e7: goto 0f4
      // 0ea: ldc2_w -495880999680817284
      // 0ed: lload 2
      // 0ee: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: ifge 108
      // 0f7: goto 104
      // 0fa: ldc2_w -495880999680817284
      // 0fd: lload 2
      // 0fe: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: bipush 1
      // 105: goto 109
      // 108: bipush 0
      // 109: ireturn
      // try (26 -> 32): 33 java/lang/MatchException
      // try (30 -> 43): 44 java/lang/MatchException
      // try (37 -> 49): 50 java/lang/MatchException
      // try (48 -> 61): 62 java/lang/MatchException
      // try (54 -> 67): 68 java/lang/MatchException
      // try (72 -> 80): 81 java/lang/MatchException
      // try (74 -> 86): 87 java/lang/MatchException
      // try (92 -> 101): 102 java/lang/MatchException
      // try (95 -> 107): 108 java/lang/MatchException
   }

   public static boolean W(i9 var0, iq var1) {
      Objects.requireNonNull(var0, null);
      Objects.requireNonNull(var1, null);
      return var0.c(ia.N().w().p(), wX.e).p(var1);
   }

   public boolean w(i9 param1, iq param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/wH.a J
      // 003: ldc2_w 81142705232937
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 60901244294063
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: ldc2_w -2338137874331756313
      // 014: lload 3
      // 015: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 7
      // 01c: aload 1
      // 01d: aload 7
      // 01f: ifnonnull 05d
      // 022: aconst_null
      // 023: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 026: pop
      // 027: aload 2
      // 028: aconst_null
      // 029: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 02c: pop
      // 02d: aload 2
      // 02e: invokevirtual a/iq.Q ()La/CU;
      // 031: getstatic a/CU.G La/CU;
      // 034: if_acmpne 05c
      // 037: goto 044
      // 03a: ldc2_w -2338155737970843153
      // 03d: lload 3
      // 03e: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: new java/lang/IllegalArgumentException
      // 047: dup
      // 048: aload 2
      // 049: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 04c: pop
      // 04d: aconst_null
      // 04e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 051: athrow
      // 052: ldc2_w -2338155737970843153
      // 055: lload 3
      // 056: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 1
      // 05d: invokeinterface a/i9.x ()I 1
      // 062: istore 8
      // 064: iload 8
      // 066: aload 7
      // 068: ifnonnull 0c9
      // 06b: iflt 0a4
      // 06e: goto 07b
      // 071: ldc2_w -2338155737970843153
      // 074: lload 3
      // 075: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: iload 8
      // 07d: aload 7
      // 07f: ifnonnull 0e4
      // 082: goto 08f
      // 085: ldc2_w -2338155737970843153
      // 088: lload 3
      // 089: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 0
      // 090: getfield a/wH.Z [B
      // 093: arraylength
      // 094: if_icmplt 0d0
      // 097: goto 0a4
      // 09a: ldc2_w -2338155737970843153
      // 09d: lload 3
      // 09e: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 1
      // 0a5: lload 5
      // 0a7: bipush 2
      // 0a8: anewarray 4
      // 0ab: dup_x2
      // 0ac: dup_x2
      // 0ad: pop
      // 0ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b1: bipush 1
      // 0b2: swap
      // 0b3: aastore
      // 0b4: dup_x1
      // 0b5: swap
      // 0b6: bipush 0
      // 0b7: swap
      // 0b8: aastore
      // 0b9: invokestatic a/wH.x ([Ljava/lang/Object;)I
      // 0bc: goto 0c9
      // 0bf: ldc2_w -2338155737970843153
      // 0c2: lload 3
      // 0c3: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: istore 9
      // 0cb: aload 7
      // 0cd: ifnull 121
      // 0d0: aload 0
      // 0d1: getfield a/wH.Z [B
      // 0d4: iload 8
      // 0d6: baload
      // 0d7: goto 0e4
      // 0da: ldc2_w -2338155737970843153
      // 0dd: lload 3
      // 0de: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: istore 9
      // 0e6: iload 9
      // 0e8: aload 7
      // 0ea: ifnonnull 13c
      // 0ed: ifne 121
      // 0f0: goto 0fd
      // 0f3: ldc2_w -2338155737970843153
      // 0f6: lload 3
      // 0f7: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: aload 1
      // 0fe: lload 5
      // 100: bipush 2
      // 101: anewarray 4
      // 104: dup_x2
      // 105: dup_x2
      // 106: pop
      // 107: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10a: bipush 1
      // 10b: swap
      // 10c: aastore
      // 10d: dup_x1
      // 10e: swap
      // 10f: bipush 0
      // 110: swap
      // 111: aastore
      // 112: invokestatic a/wH.x ([Ljava/lang/Object;)I
      // 115: istore 9
      // 117: aload 0
      // 118: getfield a/wH.Z [B
      // 11b: iload 8
      // 11d: iload 9
      // 11f: i2b
      // 120: bastore
      // 121: iload 9
      // 123: aload 7
      // 125: ifnonnull 140
      // 128: bipush 1
      // 129: aload 2
      // 12a: invokevirtual a/iq.f ()I
      // 12d: ishl
      // 12e: iand
      // 12f: goto 13c
      // 132: ldc2_w -2338155737970843153
      // 135: lload 3
      // 136: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: ifeq 143
      // 13f: bipush 1
      // 140: goto 144
      // 143: bipush 0
      // 144: ireturn
      // try (14 -> 28): 29 java/lang/MatchException
      // try (17 -> 41): 41 java/lang/MatchException
      // try (48 -> 52): 53 java/lang/MatchException
      // try (51 -> 60): 61 java/lang/MatchException
      // try (57 -> 69): 70 java/lang/MatchException
      // try (65 -> 91): 92 java/lang/MatchException
      // try (97 -> 103): 104 java/lang/MatchException
      // try (109 -> 113): 114 java/lang/MatchException
      // try (142 -> 150): 151 java/lang/MatchException
   }

   private static int x(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic a/wH.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: aload 0
      // 013: bipush 0
      // 014: aaload
      // 015: checkcast a/i9
      // 018: invokestatic a/ia.N ()La/ia;
      // 01b: invokeinterface a/ia.w ()La/CE3; 1
      // 020: invokeinterface a/CE3.p ()La/bf; 1
      // 025: getstatic a/wX.e La/wX;
      // 028: invokeinterface a/i9.c (La/bf;La/wX;)La/Kr; 3
      // 02d: astore 5
      // 02f: sipush 7447
      // 032: ldc2_w 4128616292898000236
      // 035: lload 1
      // 036: lxor
      // 037: invokedynamic e (IJ)I bsm=a/wH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: istore 6
      // 03e: ldc2_w 5729832188706687214
      // 041: lload 1
      // 042: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: getstatic a/Ca.w La/Ca;
      // 04a: invokevirtual a/Ca.iterator ()Ljava/util/Iterator;
      // 04d: astore 7
      // 04f: astore 4
      // 051: aload 7
      // 053: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 058: ifeq 141
      // 05b: aload 7
      // 05d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 062: checkcast a/iq
      // 065: astore 8
      // 067: dconst_0
      // 068: dstore 9
      // 06a: aload 5
      // 06c: aload 8
      // 06e: invokeinterface a/Kr.U (La/iq;)La/Kr; 2
      // 073: invokeinterface a/Kr.c ()Ljava/util/List; 1
      // 078: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 07d: astore 11
      // 07f: aload 11
      // 081: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 086: ifeq 104
      // 089: aload 11
      // 08b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 090: checkcast a/W5
      // 093: astore 12
      // 095: aload 12
      // 097: getfield a/W5.I D
      // 09a: ldc2_w -700534514391159711
      // 09d: lload 1
      // 09e: lcmp
      // 09f: ifge 10c
      // 0a2: aload 4
      // 0a4: ifnonnull 10c
      // 0a7: aload 4
      // 0a9: ifnonnull 0da
      // 0ac: goto 0b9
      // 0af: ldc2_w 5729709332439986662
      // 0b2: lload 1
      // 0b3: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: dconst_1
      // 0ba: dcmpl
      // 0bb: iflt 0ff
      // 0be: goto 0cb
      // 0c1: ldc2_w 5729709332439986662
      // 0c4: lload 1
      // 0c5: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: dload 9
      // 0cd: goto 0da
      // 0d0: ldc2_w 5729709332439986662
      // 0d3: lload 1
      // 0d4: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 8
      // 0dc: invokevirtual a/iq.Q ()La/CU;
      // 0df: getstatic a/CU.h La/CU;
      // 0e2: if_acmpne 0f7
      // 0e5: aload 12
      // 0e7: invokevirtual a/W5.w ()D
      // 0ea: goto 0fc
      // 0ed: ldc2_w 5729709332439986662
      // 0f0: lload 1
      // 0f1: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 12
      // 0f9: invokevirtual a/W5.r ()D
      // 0fc: dadd
      // 0fd: dstore 9
      // 0ff: aload 4
      // 101: ifnull 07f
      // 104: lconst_1
      // 105: lload 1
      // 106: lcmp
      // 107: ifgt 13c
      // 10a: dload 9
      // 10c: dconst_1
      // 10d: dcmpl
      // 10e: aload 4
      // 110: ifnonnull 13a
      // 113: iflt 13c
      // 116: goto 123
      // 119: ldc2_w 5729709332439986662
      // 11c: lload 1
      // 11d: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: iload 6
      // 125: bipush 1
      // 126: aload 8
      // 128: invokevirtual a/iq.f ()I
      // 12b: ishl
      // 12c: ior
      // 12d: goto 13a
      // 130: ldc2_w 5729709332439986662
      // 133: lload 1
      // 134: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: istore 6
      // 13c: aload 4
      // 13e: ifnull 051
      // 141: iload 6
      // 143: ireturn
      // try (57 -> 67): 68 java/lang/MatchException
      // try (65 -> 75): 76 java/lang/MatchException
      // try (72 -> 81): 82 java/lang/MatchException
      // try (86 -> 93): 93 java/lang/MatchException
      // try (108 -> 113): 114 java/lang/MatchException
      // try (112 -> 124): 125 java/lang/MatchException
   }

   public int f(i9 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wH.a J
      // 03: ldc2_w 131074602356749
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 130422960930448
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 1416801028574172355
      // 14: lload 2
      // 15: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 1
      // 1b: aconst_null
      // 1c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1f: pop
      // 20: astore 6
      // 22: aload 1
      // 23: invokeinterface a/i9.x ()I 1
      // 28: istore 7
      // 2a: iload 7
      // 2c: aload 6
      // 2e: ifnonnull 8f
      // 31: iflt 6a
      // 34: goto 41
      // 37: ldc2_w 1416678144529083851
      // 3a: lload 2
      // 3b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: iload 7
      // 43: aload 6
      // 45: ifnonnull 97
      // 48: goto 55
      // 4b: ldc2_w 1416678144529083851
      // 4e: lload 2
      // 4f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: getfield a/wH.H [I
      // 59: arraylength
      // 5a: if_icmplt 90
      // 5d: goto 6a
      // 60: ldc2_w 1416678144529083851
      // 63: lload 2
      // 64: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: lload 4
      // 6c: aload 1
      // 6d: bipush 2
      // 6e: anewarray 4
      // 71: dup_x1
      // 72: swap
      // 73: bipush 1
      // 74: swap
      // 75: aastore
      // 76: dup_x2
      // 77: dup_x2
      // 78: pop
      // 79: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c: bipush 0
      // 7d: swap
      // 7e: aastore
      // 7f: invokestatic a/wH.a ([Ljava/lang/Object;)I
      // 82: goto 8f
      // 85: ldc2_w 1416678144529083851
      // 88: lload 2
      // 89: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: ireturn
      // 90: aload 0
      // 91: getfield a/wH.H [I
      // 94: iload 7
      // 96: iaload
      // 97: istore 8
      // 99: iload 8
      // 9b: aload 6
      // 9d: ifnonnull d5
      // a0: ifeq bd
      // a3: goto b0
      // a6: ldc2_w 1416678144529083851
      // a9: lload 2
      // aa: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: iload 8
      // b2: ireturn
      // b3: ldc2_w 1416678144529083851
      // b6: lload 2
      // b7: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: lload 4
      // bf: aload 1
      // c0: bipush 2
      // c1: anewarray 4
      // c4: dup_x1
      // c5: swap
      // c6: bipush 1
      // c7: swap
      // c8: aastore
      // c9: dup_x2
      // ca: dup_x2
      // cb: pop
      // cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cf: bipush 0
      // d0: swap
      // d1: aastore
      // d2: invokestatic a/wH.a ([Ljava/lang/Object;)I
      // d5: istore 9
      // d7: aload 0
      // d8: getfield a/wH.H [I
      // db: iload 7
      // dd: iload 9
      // df: iastore
      // e0: iload 9
      // e2: ireturn
      // try (21 -> 25): 26 java/lang/MatchException
      // try (24 -> 33): 34 java/lang/MatchException
      // try (30 -> 42): 43 java/lang/MatchException
      // try (38 -> 64): 65 java/lang/MatchException
      // try (75 -> 79): 80 java/lang/MatchException
      // try (78 -> 86): 86 java/lang/MatchException
   }

   public void W() {
      Arrays.fill(this.H, 0);
      Arrays.fill(this.T, 0.0F);
      Arrays.fill(this.P, 0.0F);
      Arrays.fill(this.Z, (byte)0);
   }

   private static int a(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/i9
      // 007: astore 1
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: pop
      // 013: getstatic a/wH.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: lload 2
      // 01a: dup2
      // 01b: ldc2_w 21921445737763
      // 01e: lxor
      // 01f: lstore 4
      // 021: dup2
      // 022: ldc2_w 71078088166581
      // 025: lxor
      // 026: lstore 6
      // 028: dup2
      // 029: ldc2_w 76226242421628
      // 02c: lxor
      // 02d: lstore 8
      // 02f: dup2
      // 030: ldc2_w 21307946216535
      // 033: lxor
      // 034: lstore 10
      // 036: dup2
      // 037: ldc2_w 72264669738939
      // 03a: lxor
      // 03b: lstore 12
      // 03d: pop2
      // 03e: ldc2_w 7971101977012349429
      // 041: lload 2
      // 042: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: sipush 17627
      // 04a: ldc2_w 1299301686269130160
      // 04d: lload 2
      // 04e: lxor
      // 04f: invokedynamic e (IJ)I bsm=a/wH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: istore 15
      // 056: aload 1
      // 057: invokeinterface a/i9.O ()La/CNM; 1
      // 05c: astore 16
      // 05e: aload 1
      // 05f: invokeinterface a/i9.p ()La/n4; 1
      // 064: astore 17
      // 066: aload 1
      // 067: invokestatic a/ia.N ()La/ia;
      // 06a: invokeinterface a/ia.w ()La/CE3; 1
      // 06f: invokeinterface a/CE3.p ()La/bf; 1
      // 074: getstatic a/wX.e La/wX;
      // 077: invokeinterface a/i9.c (La/bf;La/wX;)La/Kr; 3
      // 07c: astore 18
      // 07e: aload 18
      // 080: lload 6
      // 082: bipush 2
      // 083: anewarray 4
      // 086: dup_x2
      // 087: dup_x2
      // 088: pop
      // 089: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08c: bipush 1
      // 08d: swap
      // 08e: aastore
      // 08f: dup_x1
      // 090: swap
      // 091: bipush 0
      // 092: swap
      // 093: aastore
      // 094: invokestatic a/wH.r ([Ljava/lang/Object;)D
      // 097: dstore 19
      // 099: aload 18
      // 09b: lload 4
      // 09d: bipush 2
      // 09e: anewarray 4
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a7: bipush 1
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: bipush 0
      // 0ad: swap
      // 0ae: aastore
      // 0af: invokestatic a/wH.G ([Ljava/lang/Object;)D
      // 0b2: dstore 21
      // 0b4: astore 14
      // 0b6: aload 18
      // 0b8: invokeinterface a/Kr.y ()Z 1
      // 0bd: aload 14
      // 0bf: ifnonnull 0fd
      // 0c2: ifne 11f
      // 0c5: goto 0d2
      // 0c8: ldc2_w 7971225383030313213
      // 0cb: lload 2
      // 0cc: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: dload 21
      // 0d4: lload 2
      // 0d5: ldc2_w 3947333972358379329
      // 0d8: lcmp
      // 0d9: ifge 102
      // 0dc: aload 14
      // 0de: ifnonnull 102
      // 0e1: goto 0ee
      // 0e4: ldc2_w 7971225383030313213
      // 0e7: lload 2
      // 0e8: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: dconst_0
      // 0ef: dcmpl
      // 0f0: goto 0fd
      // 0f3: ldc2_w 7971225383030313213
      // 0f6: lload 2
      // 0f7: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: ifle 11f
      // 100: dload 21
      // 102: ldc2_w 0.5
      // 105: dcmpg
      // 106: aload 14
      // 108: ifnonnull 11c
      // 10b: ifge 11f
      // 10e: goto 11b
      // 111: ldc2_w 7971225383030313213
      // 114: lload 2
      // 115: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: bipush 1
      // 11c: goto 120
      // 11f: bipush 0
      // 120: istore 23
      // 122: aload 18
      // 124: invokeinterface a/Kr.y ()Z 1
      // 129: aload 14
      // 12b: ifnonnull 1b9
      // 12e: ifne 1b8
      // 131: goto 13e
      // 134: ldc2_w 7971225383030313213
      // 137: lload 2
      // 138: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: iload 23
      // 140: aload 14
      // 142: ifnonnull 1b9
      // 145: goto 152
      // 148: ldc2_w 7971225383030313213
      // 14b: lload 2
      // 14c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: ifne 1b8
      // 155: goto 162
      // 158: ldc2_w 7971225383030313213
      // 15b: lload 2
      // 15c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: aload 1
      // 163: invokeinterface a/i9.K ()Z 1
      // 168: lload 2
      // 169: lconst_1
      // 16a: lcmp
      // 16b: iflt 1a3
      // 16e: aload 14
      // 170: ifnonnull 1a3
      // 173: goto 180
      // 176: ldc2_w 7971225383030313213
      // 179: lload 2
      // 17a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: ifne 1bc
      // 183: goto 190
      // 186: ldc2_w 7971225383030313213
      // 189: lload 2
      // 18a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: dload 19
      // 192: ldc2_w 0.5
      // 195: dcmpg
      // 196: goto 1a3
      // 199: ldc2_w 7971225383030313213
      // 19c: lload 2
      // 19d: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: aload 14
      // 1a5: ifnonnull 1b9
      // 1a8: ifge 1bc
      // 1ab: goto 1b8
      // 1ae: ldc2_w 7971225383030313213
      // 1b1: lload 2
      // 1b2: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: bipush 1
      // 1b9: goto 1bd
      // 1bc: bipush 0
      // 1bd: istore 24
      // 1bf: iload 24
      // 1c1: aload 14
      // 1c3: ifnonnull 219
      // 1c6: ifne 202
      // 1c9: goto 1d6
      // 1cc: ldc2_w 7971225383030313213
      // 1cf: lload 2
      // 1d0: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: athrow
      // 1d6: aload 1
      // 1d7: invokestatic a/wH.K (La/i9;)Z
      // 1da: lconst_1
      // 1db: lload 2
      // 1dc: lcmp
      // 1dd: ifge 219
      // 1e0: aload 14
      // 1e2: ifnonnull 219
      // 1e5: goto 1f2
      // 1e8: ldc2_w 7971225383030313213
      // 1eb: lload 2
      // 1ec: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: ifeq 232
      // 1f5: goto 202
      // 1f8: ldc2_w 7971225383030313213
      // 1fb: lload 2
      // 1fc: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: getstatic a/wH.k Ljava/util/Set;
      // 205: aload 16
      // 207: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 20c: goto 219
      // 20f: ldc2_w 7971225383030313213
      // 212: lload 2
      // 213: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: athrow
      // 219: aload 14
      // 21b: ifnonnull 22f
      // 21e: ifne 232
      // 221: goto 22e
      // 224: ldc2_w 7971225383030313213
      // 227: lload 2
      // 228: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: athrow
      // 22e: bipush 1
      // 22f: goto 233
      // 232: bipush 0
      // 233: istore 25
      // 235: iload 25
      // 237: lconst_1
      // 238: lload 2
      // 239: lcmp
      // 23a: ifge 273
      // 23d: aload 14
      // 23f: ifnonnull 273
      // 242: ifeq 25d
      // 245: goto 252
      // 248: ldc2_w 7971225383030313213
      // 24b: lload 2
      // 24c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: athrow
      // 252: iload 15
      // 254: getstatic a/dT.l La/dT;
      // 257: invokevirtual a/dT.K ()I
      // 25a: ior
      // 25b: istore 15
      // 25d: dload 21
      // 25f: aload 14
      // 261: ifnonnull 2ca
      // 264: dconst_1
      // 265: dcmpl
      // 266: goto 273
      // 269: ldc2_w 7971225383030313213
      // 26c: lload 2
      // 26d: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: athrow
      // 273: ifle 2c8
      // 276: aload 1
      // 277: lload 10
      // 279: aload 16
      // 27b: bipush 3
      // 27c: anewarray 4
      // 27f: dup_x1
      // 280: swap
      // 281: bipush 2
      // 282: swap
      // 283: aastore
      // 284: dup_x2
      // 285: dup_x2
      // 286: pop
      // 287: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28a: bipush 1
      // 28b: swap
      // 28c: aastore
      // 28d: dup_x1
      // 28e: swap
      // 28f: bipush 0
      // 290: swap
      // 291: aastore
      // 292: invokestatic a/wH.Q ([Ljava/lang/Object;)Z
      // 295: lload 2
      // 296: lconst_0
      // 297: lcmp
      // 298: iflt 2ce
      // 29b: aload 14
      // 29d: ifnonnull 2ce
      // 2a0: goto 2ad
      // 2a3: ldc2_w 7971225383030313213
      // 2a6: lload 2
      // 2a7: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: athrow
      // 2ad: ifne 2c8
      // 2b0: goto 2bd
      // 2b3: ldc2_w 7971225383030313213
      // 2b6: lload 2
      // 2b7: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: athrow
      // 2bd: iload 15
      // 2bf: getstatic a/dT.y La/dT;
      // 2c2: invokevirtual a/dT.K ()I
      // 2c5: ior
      // 2c6: istore 15
      // 2c8: dload 21
      // 2ca: ldc2_w 0.5
      // 2cd: dcmpl
      // 2ce: aload 14
      // 2d0: ifnonnull 416
      // 2d3: iflt 414
      // 2d6: goto 2e3
      // 2d9: ldc2_w 7971225383030313213
      // 2dc: lload 2
      // 2dd: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: athrow
      // 2e3: dload 21
      // 2e5: dconst_1
      // 2e6: dcmpg
      // 2e7: aload 14
      // 2e9: ifnonnull 416
      // 2ec: goto 2f9
      // 2ef: ldc2_w 7971225383030313213
      // 2f2: lload 2
      // 2f3: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: athrow
      // 2f9: ifgt 414
      // 2fc: goto 309
      // 2ff: ldc2_w 7971225383030313213
      // 302: lload 2
      // 303: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: athrow
      // 309: aload 1
      // 30a: invokestatic a/wH.K (La/i9;)Z
      // 30d: aload 14
      // 30f: ifnonnull 416
      // 312: goto 31f
      // 315: ldc2_w 7971225383030313213
      // 318: lload 2
      // 319: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: athrow
      // 31f: ifne 414
      // 322: goto 32f
      // 325: ldc2_w 7971225383030313213
      // 328: lload 2
      // 329: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: athrow
      // 32f: aload 1
      // 330: lload 10
      // 332: aload 16
      // 334: bipush 3
      // 335: anewarray 4
      // 338: dup_x1
      // 339: swap
      // 33a: bipush 2
      // 33b: swap
      // 33c: aastore
      // 33d: dup_x2
      // 33e: dup_x2
      // 33f: pop
      // 340: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 343: bipush 1
      // 344: swap
      // 345: aastore
      // 346: dup_x1
      // 347: swap
      // 348: bipush 0
      // 349: swap
      // 34a: aastore
      // 34b: invokestatic a/wH.Q ([Ljava/lang/Object;)Z
      // 34e: aload 14
      // 350: ifnonnull 416
      // 353: goto 360
      // 356: ldc2_w 7971225383030313213
      // 359: lload 2
      // 35a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: athrow
      // 360: ifne 414
      // 363: goto 370
      // 366: ldc2_w 7971225383030313213
      // 369: lload 2
      // 36a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: athrow
      // 370: getstatic a/wH.k Ljava/util/Set;
      // 373: aload 16
      // 375: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 37a: aload 14
      // 37c: ifnonnull 416
      // 37f: goto 38c
      // 382: ldc2_w 7971225383030313213
      // 385: lload 2
      // 386: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: athrow
      // 38c: ifne 414
      // 38f: goto 39c
      // 392: ldc2_w 7971225383030313213
      // 395: lload 2
      // 396: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: athrow
      // 39c: iload 15
      // 39e: getstatic a/wH.F Ljava/util/Set;
      // 3a1: aload 16
      // 3a3: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 3a8: ifeq 3c8
      // 3ab: goto 3b8
      // 3ae: ldc2_w 7971225383030313213
      // 3b1: lload 2
      // 3b2: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: athrow
      // 3b8: getstatic a/dT.U La/dT;
      // 3bb: goto 3cb
      // 3be: ldc2_w 7971225383030313213
      // 3c1: lload 2
      // 3c2: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c7: athrow
      // 3c8: getstatic a/dT.P La/dT;
      // 3cb: invokevirtual a/dT.K ()I
      // 3ce: ior
      // 3cf: lload 2
      // 3d0: lconst_0
      // 3d1: lcmp
      // 3d2: ifle 416
      // 3d5: aload 14
      // 3d7: ifnonnull 416
      // 3da: istore 15
      // 3dc: lload 12
      // 3de: aload 18
      // 3e0: dload 21
      // 3e2: bipush 3
      // 3e3: anewarray 4
      // 3e6: dup_x2
      // 3e7: dup_x2
      // 3e8: pop
      // 3e9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ec: bipush 2
      // 3ed: swap
      // 3ee: aastore
      // 3ef: dup_x1
      // 3f0: swap
      // 3f1: bipush 1
      // 3f2: swap
      // 3f3: aastore
      // 3f4: dup_x2
      // 3f5: dup_x2
      // 3f6: pop
      // 3f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3fa: bipush 0
      // 3fb: swap
      // 3fc: aastore
      // 3fd: invokestatic a/wH.a ([Ljava/lang/Object;)Z
      // 400: lconst_1
      // 401: lload 2
      // 402: lcmp
      // 403: ifgt 412
      // 406: ifeq 414
      // 409: iload 15
      // 40b: getstatic a/dT.x La/dT;
      // 40e: invokevirtual a/dT.K ()I
      // 411: ior
      // 412: istore 15
      // 414: iload 23
      // 416: aload 14
      // 418: ifnonnull 50d
      // 41b: ifeq 4f7
      // 41e: goto 42b
      // 421: ldc2_w 7971225383030313213
      // 424: lload 2
      // 425: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42a: athrow
      // 42b: iload 25
      // 42d: aload 14
      // 42f: ifnonnull 50d
      // 432: goto 43f
      // 435: ldc2_w 7971225383030313213
      // 438: lload 2
      // 439: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: athrow
      // 43f: ifeq 4f7
      // 442: goto 44f
      // 445: ldc2_w 7971225383030313213
      // 448: lload 2
      // 449: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: athrow
      // 44f: getstatic a/wH.F Ljava/util/Set;
      // 452: aload 16
      // 454: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 459: ldc2_w -4714961740342423279
      // 45c: lload 2
      // 45d: lcmp
      // 45e: ifge 50d
      // 461: aload 14
      // 463: ifnonnull 50d
      // 466: goto 473
      // 469: ldc2_w 7971225383030313213
      // 46c: lload 2
      // 46d: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 472: athrow
      // 473: ifne 4f7
      // 476: goto 483
      // 479: ldc2_w 7971225383030313213
      // 47c: lload 2
      // 47d: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: athrow
      // 483: getstatic a/wH.u Ljava/util/Set;
      // 486: aload 16
      // 488: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 48d: dup
      // 48e: istore 26
      // 490: aload 14
      // 492: ifnonnull 4df
      // 495: ifne 4c2
      // 498: goto 4a5
      // 49b: ldc2_w 7971225383030313213
      // 49e: lload 2
      // 49f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a4: athrow
      // 4a5: iload 26
      // 4a7: sipush 2683
      // 4aa: lconst_1
      // 4ab: lload 2
      // 4ac: lcmp
      // 4ad: ifge 4d1
      // 4b0: ldc2_w 2914001869482031900
      // 4b3: lload 2
      // 4b4: lxor
      // 4b5: invokedynamic e (IJ)I bsm=a/wH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: ixor
      // 4bb: istore 27
      // 4bd: aload 14
      // 4bf: ifnull 804
      // 4c2: iload 26
      // 4c4: sipush 21538
      // 4c7: ldc2_w 5424022941273761094
      // 4ca: lload 2
      // 4cb: lxor
      // 4cc: invokedynamic e (IJ)I bsm=a/wH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: ixor
      // 4d2: goto 4df
      // 4d5: ldc2_w 7971225383030313213
      // 4d8: lload 2
      // 4d9: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4de: athrow
      // 4df: istore 27
      // 4e1: lload 2
      // 4e2: lconst_0
      // 4e3: lcmp
      // 4e4: ifle 4ec
      // 4e7: aload 14
      // 4e9: ifnull 804
      // 4ec: iload 15
      // 4ee: getstatic a/dT.c La/dT;
      // 4f1: invokevirtual a/dT.K ()I
      // 4f4: ior
      // 4f5: istore 15
      // 4f7: aload 1
      // 4f8: invokestatic a/ia.N ()La/ia;
      // 4fb: invokeinterface a/ia.w ()La/CE3; 1
      // 500: invokeinterface a/CE3.p ()La/bf; 1
      // 505: getstatic a/wX.e La/wX;
      // 508: invokeinterface a/i9.R (La/bf;La/wX;)Z 3
      // 50d: aload 14
      // 50f: lconst_0
      // 510: lload 2
      // 511: lcmp
      // 512: ifgt 53c
      // 515: ifnonnull 53a
      // 518: ifeq 533
      // 51b: goto 528
      // 51e: ldc2_w 7971225383030313213
      // 521: lload 2
      // 522: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 527: athrow
      // 528: iload 15
      // 52a: getstatic a/dT.J La/dT;
      // 52d: invokevirtual a/dT.K ()I
      // 530: ior
      // 531: istore 15
      // 533: aload 17
      // 535: invokeinterface a/n4.T ()Z 1
      // 53a: aload 14
      // 53c: ifnonnull 690
      // 53f: ifne 68c
      // 542: goto 54f
      // 545: ldc2_w 7971225383030313213
      // 548: lload 2
      // 549: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: athrow
      // 54f: iload 15
      // 551: getstatic a/dT.M La/dT;
      // 554: invokevirtual a/dT.K ()I
      // 557: ior
      // 558: aload 14
      // 55a: ifnonnull 666
      // 55d: goto 56a
      // 560: ldc2_w 7971225383030313213
      // 563: lload 2
      // 564: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 569: athrow
      // 56a: istore 15
      // 56c: aload 17
      // 56e: getstatic a/gn.r La/CNX;
      // 571: getstatic a/gn.y La/CNX;
      // 574: lload 8
      // 576: bipush 4
      // 577: anewarray 4
      // 57a: dup_x2
      // 57b: dup_x2
      // 57c: pop
      // 57d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 580: bipush 3
      // 581: swap
      // 582: aastore
      // 583: dup_x1
      // 584: swap
      // 585: bipush 2
      // 586: swap
      // 587: aastore
      // 588: dup_x1
      // 589: lload 2
      // 58a: lconst_1
      // 58b: lcmp
      // 58c: ifle 65a
      // 58f: swap
      // 590: bipush 1
      // 591: swap
      // 592: aastore
      // 593: dup_x1
      // 594: swap
      // 595: bipush 0
      // 596: swap
      // 597: aastore
      // 598: invokestatic a/wH.X ([Ljava/lang/Object;)Z
      // 59b: ifeq 63d
      // 59e: iload 15
      // 5a0: getstatic a/dT.r La/dT;
      // 5a3: invokevirtual a/dT.K ()I
      // 5a6: ior
      // 5a7: lconst_0
      // 5a8: lload 2
      // 5a9: lcmp
      // 5aa: ifgt 666
      // 5ad: aload 14
      // 5af: ifnonnull 666
      // 5b2: goto 5bf
      // 5b5: ldc2_w 7971225383030313213
      // 5b8: lload 2
      // 5b9: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5be: athrow
      // 5bf: istore 15
      // 5c1: iload 25
      // 5c3: lload 2
      // 5c4: lconst_1
      // 5c5: lcmp
      // 5c6: ifle 5d3
      // 5c9: ifeq 63d
      // 5cc: aload 17
      // 5ce: invokeinterface a/n4.i ()Z 1
      // 5d3: dup
      // 5d4: istore 26
      // 5d6: aload 14
      // 5d8: ifnonnull 625
      // 5db: ifeq 608
      // 5de: goto 5eb
      // 5e1: ldc2_w 7971225383030313213
      // 5e4: lload 2
      // 5e5: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ea: athrow
      // 5eb: iload 26
      // 5ed: sipush 22143
      // 5f0: ldc2_w 8643733177284896537
      // 5f3: lload 2
      // 5f4: lxor
      // 5f5: lconst_1
      // 5f6: lload 2
      // 5f7: lcmp
      // 5f8: ifgt 612
      // 5fb: invokedynamic e (IJ)I bsm=a/wH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 600: ixor
      // 601: istore 27
      // 603: aload 14
      // 605: ifnull 804
      // 608: iload 26
      // 60a: sipush 22194
      // 60d: ldc2_w 3451182400293185488
      // 610: lload 2
      // 611: lxor
      // 612: invokedynamic e (IJ)I bsm=a/wH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 617: ixor
      // 618: goto 625
      // 61b: ldc2_w 7971225383030313213
      // 61e: lload 2
      // 61f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 624: athrow
      // 625: istore 27
      // 627: lconst_0
      // 628: lload 2
      // 629: lcmp
      // 62a: ifgt 632
      // 62d: aload 14
      // 62f: ifnull 804
      // 632: iload 15
      // 634: getstatic a/dT.D La/dT;
      // 637: invokevirtual a/dT.K ()I
      // 63a: ior
      // 63b: istore 15
      // 63d: aload 17
      // 63f: getstatic a/gn.w La/CNX;
      // 642: getstatic a/gn.D La/CNX;
      // 645: lload 8
      // 647: bipush 4
      // 648: anewarray 4
      // 64b: dup_x2
      // 64c: dup_x2
      // 64d: pop
      // 64e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 651: bipush 3
      // 652: swap
      // 653: aastore
      // 654: dup_x1
      // 655: swap
      // 656: bipush 2
      // 657: swap
      // 658: aastore
      // 659: dup_x1
      // 65a: swap
      // 65b: bipush 1
      // 65c: swap
      // 65d: aastore
      // 65e: dup_x1
      // 65f: swap
      // 660: bipush 0
      // 661: swap
      // 662: aastore
      // 663: invokestatic a/wH.X ([Ljava/lang/Object;)Z
      // 666: aload 14
      // 668: lconst_1
      // 669: lload 2
      // 66a: lcmp
      // 66b: ifge 692
      // 66e: ifnonnull 690
      // 671: ifeq 68c
      // 674: goto 681
      // 677: ldc2_w 7971225383030313213
      // 67a: lload 2
      // 67b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 680: athrow
      // 681: iload 15
      // 683: getstatic a/dT.p La/dT;
      // 686: invokevirtual a/dT.K ()I
      // 689: ior
      // 68a: istore 15
      // 68c: aload 1
      // 68d: invokestatic a/wH.K (La/i9;)Z
      // 690: aload 14
      // 692: lload 2
      // 693: lconst_1
      // 694: lcmp
      // 695: iflt 6c2
      // 698: ifnonnull 6c0
      // 69b: ifeq 6b6
      // 69e: goto 6ab
      // 6a1: ldc2_w 7971225383030313213
      // 6a4: lload 2
      // 6a5: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6aa: athrow
      // 6ab: iload 15
      // 6ad: getstatic a/dT.u La/dT;
      // 6b0: invokevirtual a/dT.K ()I
      // 6b3: ior
      // 6b4: istore 15
      // 6b6: getstatic a/wH.m Ljava/util/Set;
      // 6b9: aload 16
      // 6bb: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 6c0: aload 14
      // 6c2: lload 2
      // 6c3: ldc2_w -7657926017867096696
      // 6c6: lcmp
      // 6c7: iflt 6f0
      // 6ca: ifnonnull 6ee
      // 6cd: ifeq 6e8
      // 6d0: goto 6dd
      // 6d3: ldc2_w 7971225383030313213
      // 6d6: lload 2
      // 6d7: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6dc: athrow
      // 6dd: iload 15
      // 6df: getstatic a/dT.A La/dT;
      // 6e2: invokevirtual a/dT.K ()I
      // 6e5: ior
      // 6e6: istore 15
      // 6e8: aload 1
      // 6e9: invokeinterface a/i9.h ()Z 1
      // 6ee: aload 14
      // 6f0: lconst_1
      // 6f1: lload 2
      // 6f2: lcmp
      // 6f3: ifge 728
      // 6f6: ifnonnull 726
      // 6f9: ifeq 714
      // 6fc: goto 709
      // 6ff: ldc2_w 7971225383030313213
      // 702: lload 2
      // 703: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 708: athrow
      // 709: iload 15
      // 70b: getstatic a/dT.v La/dT;
      // 70e: invokevirtual a/dT.K ()I
      // 711: ior
      // 712: istore 15
      // 714: invokestatic a/ia.N ()La/ia;
      // 717: invokeinterface a/ia.w ()La/CE3; 1
      // 71c: aload 16
      // 71e: getstatic a/CPl.O La/CPl;
      // 721: invokeinterface a/CE3.X (La/CNM;La/CPl;)Z 3
      // 726: aload 14
      // 728: lconst_0
      // 729: lload 2
      // 72a: lcmp
      // 72b: ifgt 758
      // 72e: ifnonnull 756
      // 731: ifeq 74c
      // 734: goto 741
      // 737: ldc2_w 7971225383030313213
      // 73a: lload 2
      // 73b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 740: athrow
      // 741: iload 15
      // 743: getstatic a/dT.k La/dT;
      // 746: invokevirtual a/dT.K ()I
      // 749: ior
      // 74a: istore 15
      // 74c: getstatic a/wH.u Ljava/util/Set;
      // 74f: aload 16
      // 751: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 756: aload 14
      // 758: ifnonnull 795
      // 75b: ifeq 776
      // 75e: goto 76b
      // 761: ldc2_w 7971225383030313213
      // 764: lload 2
      // 765: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76a: athrow
      // 76b: iload 15
      // 76d: getstatic a/dT.s La/dT;
      // 770: invokevirtual a/dT.K ()I
      // 773: ior
      // 774: istore 15
      // 776: aload 1
      // 777: lload 10
      // 779: aload 16
      // 77b: bipush 3
      // 77c: anewarray 4
      // 77f: dup_x1
      // 780: swap
      // 781: bipush 2
      // 782: swap
      // 783: aastore
      // 784: dup_x2
      // 785: dup_x2
      // 786: pop
      // 787: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 78a: bipush 1
      // 78b: swap
      // 78c: aastore
      // 78d: dup_x1
      // 78e: swap
      // 78f: bipush 0
      // 790: swap
      // 791: aastore
      // 792: invokestatic a/wH.Q ([Ljava/lang/Object;)Z
      // 795: dup
      // 796: istore 26
      // 798: aload 14
      // 79a: ifnonnull 7e7
      // 79d: ifeq 7ca
      // 7a0: goto 7ad
      // 7a3: ldc2_w 7971225383030313213
      // 7a6: lload 2
      // 7a7: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ac: athrow
      // 7ad: iload 26
      // 7af: sipush 26864
      // 7b2: ldc2_w 5380153287462525331
      // 7b5: lload 2
      // 7b6: lconst_1
      // 7b7: lload 2
      // 7b8: lcmp
      // 7b9: ifgt 7d3
      // 7bc: lxor
      // 7bd: invokedynamic e (IJ)I bsm=a/wH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c2: ixor
      // 7c3: istore 27
      // 7c5: aload 14
      // 7c7: ifnull 804
      // 7ca: iload 26
      // 7cc: sipush 10853
      // 7cf: ldc2_w 3719771069136952068
      // 7d2: lload 2
      // 7d3: lxor
      // 7d4: invokedynamic e (IJ)I bsm=a/wH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d9: ixor
      // 7da: goto 7e7
      // 7dd: ldc2_w 7971225383030313213
      // 7e0: lload 2
      // 7e1: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e6: athrow
      // 7e7: istore 27
      // 7e9: ldc2_w 7593366493542075636
      // 7ec: lload 2
      // 7ed: lcmp
      // 7ee: iflt 7f6
      // 7f1: aload 14
      // 7f3: ifnull 804
      // 7f6: iload 15
      // 7f8: getstatic a/dT.F La/dT;
      // 7fb: invokevirtual a/dT.K ()I
      // 7fe: ior
      // 7ff: istore 15
      // 801: iload 15
      // 803: ireturn
      // 804: iload 27
      // 806: iload 26
      // 808: ixor
      // 809: sipush 10853
      // 80c: ldc2_w 3719771069136952068
      // 80f: lload 2
      // 810: lxor
      // 811: invokedynamic e (IJ)I bsm=a/wH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 816: ixor
      // 817: tableswitch 37 0 5 -22 -811 -474 -33 -800 -485
      // 83c: aconst_null
      // 83d: athrow
      // try (98 -> 103): 104 java/lang/MatchException
      // try (102 -> 115): 116 java/lang/MatchException
      // try (108 -> 122): 123 java/lang/MatchException
      // try (129 -> 134): 135 java/lang/MatchException
      // try (143 -> 148): 149 java/lang/MatchException
      // try (147 -> 156): 157 java/lang/MatchException
      // try (153 -> 162): 163 java/lang/MatchException
      // try (161 -> 175): 176 java/lang/MatchException
      // try (167 -> 181): 182 java/lang/MatchException
      // try (180 -> 189): 190 java/lang/MatchException
      // try (194 -> 197): 198 java/lang/MatchException
      // try (206 -> 210): 211 java/lang/MatchException
      // try (209 -> 223): 224 java/lang/MatchException
      // try (215 -> 229): 230 java/lang/MatchException
      // try (228 -> 237): 238 java/lang/MatchException
      // try (242 -> 245): 246 java/lang/MatchException
      // try (254 -> 262): 263 java/lang/MatchException
      // try (272 -> 277): 278 java/lang/MatchException
      // try (282 -> 312): 313 java/lang/MatchException
      // try (283 -> 318): 319 java/lang/MatchException
      // try (331 -> 334): 335 java/lang/MatchException
      // try (333 -> 344): 345 java/lang/MatchException
      // try (339 -> 350): 351 java/lang/MatchException
      // try (349 -> 359): 360 java/lang/MatchException
      // try (355 -> 365): 366 java/lang/MatchException
      // try (364 -> 395): 396 java/lang/MatchException
      // try (370 -> 401): 402 java/lang/MatchException
      // try (400 -> 411): 412 java/lang/MatchException
      // try (406 -> 417): 418 java/lang/MatchException
      // try (416 -> 427): 428 java/lang/MatchException
      // try (422 -> 434): 434 java/lang/MatchException
      // try (484 -> 487): 488 java/lang/MatchException
      // try (486 -> 495): 496 java/lang/MatchException
      // try (492 -> 501): 502 java/lang/MatchException
      // try (500 -> 515): 516 java/lang/MatchException
      // try (506 -> 521): 522 java/lang/MatchException
      // try (531 -> 534): 535 java/lang/MatchException
      // try (551 -> 560): 561 java/lang/MatchException
      // try (583 -> 590): 591 java/lang/MatchException
      // try (602 -> 605): 606 java/lang/MatchException
      // try (604 -> 616): 617 java/lang/MatchException
      // try (622 -> 666): 667 java/lang/MatchException
      // try (682 -> 685): 686 java/lang/MatchException
      // try (702 -> 711): 712 java/lang/MatchException
      // try (757 -> 764): 765 java/lang/MatchException
      // try (776 -> 783): 784 java/lang/MatchException
      // try (796 -> 803): 804 java/lang/MatchException
      // try (815 -> 822): 823 java/lang/MatchException
      // try (837 -> 844): 845 java/lang/MatchException
      // try (857 -> 860): 861 java/lang/MatchException
      // try (895 -> 898): 899 java/lang/MatchException
      // try (915 -> 924): 925 java/lang/MatchException
   }

   private static double G(Object[] var0) {
      long var1 = (Long)var0[1];
      Kr var3 = (Kr)var0[0];
      var1 = a ^ var1;

      try {
         if (var3.y()) {
            return 0.0;
         }
      } catch (MatchException var4) {
         throw b<"V">(var4, -2874870832326580616L, var1);
      }

      return Math.max(0.0, var3.V(CU.G));
   }

   private static boolean a(Object[] param0) {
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
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Double
      // 11: invokevirtual java/lang/Double.doubleValue ()D
      // 14: dstore 3
      // 15: pop
      // 16: getstatic a/wH.a J
      // 19: lload 1
      // 1a: lxor
      // 1b: lstore 1
      // 1c: ldc2_w -7313201341681377816
      // 1f: lload 1
      // 20: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 0
      // 26: bipush 1
      // 27: aaload
      // 28: checkcast a/Kr
      // 2b: invokeinterface a/Kr.c ()Ljava/util/List; 1
      // 30: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 35: astore 7
      // 37: astore 6
      // 39: aload 7
      // 3b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 40: ifeq f6
      // 43: aload 7
      // 45: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4a: checkcast a/W5
      // 4d: astore 8
      // 4f: aload 8
      // 51: getfield a/W5.I D
      // 54: dload 3
      // 55: lload 1
      // 56: lconst_0
      // 57: lcmp
      // 58: ifle ba
      // 5b: ldc2_w 1.0E-6
      // 5e: dsub
      // 5f: aload 6
      // 61: ifnonnull ba
      // 64: dcmpl
      // 65: aload 6
      // 67: ifnonnull f7
      // 6a: goto 77
      // 6d: ldc2_w -7313218647381596960
      // 70: lload 1
      // 71: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: iflt f1
      // 7a: goto 87
      // 7d: ldc2_w -7313218647381596960
      // 80: lload 1
      // 81: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 8
      // 89: getfield a/W5.U D
      // 8c: aload 8
      // 8e: getfield a/W5.Z D
      // 91: lconst_1
      // 92: lload 1
      // 93: lcmp
      // 94: ifge d9
      // 97: aload 6
      // 99: ifnonnull d9
      // 9c: goto a9
      // 9f: ldc2_w -7313218647381596960
      // a2: lload 1
      // a3: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: dsub
      // aa: ldc2_w 0.5
      // ad: goto ba
      // b0: ldc2_w -7313218647381596960
      // b3: lload 1
      // b4: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: dcmpl
      // bb: iflt f1
      // be: aload 8
      // c0: getfield a/W5.D D
      // c3: aload 8
      // c5: getfield a/W5.c D
      // c8: dsub
      // c9: ldc2_w 0.5
      // cc: goto d9
      // cf: ldc2_w -7313218647381596960
      // d2: lload 1
      // d3: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: athrow
      // d9: dcmpl
      // da: aload 6
      // dc: ifnonnull f0
      // df: iflt f1
      // e2: goto ef
      // e5: ldc2_w -7313218647381596960
      // e8: lload 1
      // e9: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee: athrow
      // ef: bipush 0
      // f0: ireturn
      // f1: aload 6
      // f3: ifnull 39
      // f6: bipush 1
      // f7: ireturn
      // try (36 -> 50): 51 java/lang/MatchException
      // try (47 -> 56): 57 java/lang/MatchException
      // try (55 -> 71): 72 java/lang/MatchException
      // try (61 -> 78): 79 java/lang/MatchException
      // try (83 -> 91): 92 java/lang/MatchException
      // try (96 -> 100): 101 java/lang/MatchException
   }

   private static double r(Object[] var0) {
      Kr var1 = (Kr)var0[0];
      long var2 = (Long)var0[1];
      var2 = a ^ var2;

      try {
         if (var1.y()) {
            return 0.0;
         }
      } catch (MatchException var4) {
         throw b<"V">(var4, -2194313500115542034L, var2);
      }

      return Math.max(0.0, var1.J(CU.G, 0.5, 0.5));
   }

   private static boolean Q(Object[] param0) {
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
      // 04: checkcast a/CNM
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast a/i9
      // 0f: astore 1
      // 10: dup
      // 11: bipush 1
      // 12: aaload
      // 13: checkcast java/lang/Long
      // 16: invokevirtual java/lang/Long.longValue ()J
      // 19: lstore 2
      // 1a: pop
      // 1b: getstatic a/wH.a J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: ldc2_w 103047295901320708
      // 24: lload 2
      // 25: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 5
      // 2c: aload 1
      // 2d: aload 5
      // 2f: ifnonnull 5c
      // 32: getstatic a/CPl.o La/CPl;
      // 35: invokeinterface a/i9.B (La/CPl;)Z 2
      // 3a: ifeq 5b
      // 3d: goto 4a
      // 40: ldc2_w 103134995713244940
      // 43: lload 2
      // 44: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 1
      // 4b: invokeinterface a/i9.P ()Z 1
      // 50: ireturn
      // 51: ldc2_w 103134995713244940
      // 54: lload 2
      // 55: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 1
      // 5c: getstatic a/CPl.l9 La/CPl;
      // 5f: aload 5
      // 61: ifnonnull a2
      // 64: invokeinterface a/i9.B (La/CPl;)Z 2
      // 69: ifeq 9e
      // 6c: goto 79
      // 6f: ldc2_w 103134995713244940
      // 72: lload 2
      // 73: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 4
      // 7b: getstatic a/iY.Lr La/CNM;
      // 7e: if_acmpeq 9c
      // 81: goto 8e
      // 84: ldc2_w 103134995713244940
      // 87: lload 2
      // 88: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: bipush 1
      // 8f: goto 9d
      // 92: ldc2_w 103134995713244940
      // 95: lload 2
      // 96: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: bipush 0
      // 9d: ireturn
      // 9e: aload 1
      // 9f: getstatic a/CPl.lN La/CPl;
      // a2: invokeinterface a/i9.B (La/CPl;)Z 2
      // a7: ireturn
      // try (26 -> 32): 33 java/lang/MatchException
      // try (29 -> 40): 40 java/lang/MatchException
      // try (45 -> 50): 51 java/lang/MatchException
      // try (48 -> 58): 59 java/lang/MatchException
      // try (55 -> 65): 65 java/lang/MatchException
   }

   private static boolean X(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast a/CNX
      // 12: astore 1
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast a/CNX
      // 19: astore 3
      // 1a: pop
      // 1b: getstatic a/wH.a J
      // 1e: lload 4
      // 20: lxor
      // 21: lstore 4
      // 23: ldc2_w -8195057313920726737
      // 26: lload 4
      // 28: invokedynamic V (JJ)Ljava/lang/String; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: aload 0
      // 2e: bipush 0
      // 2f: aaload
      // 30: checkcast a/n4
      // 33: invokeinterface a/n4.U ()La/CNX; 1
      // 38: astore 7
      // 3a: astore 6
      // 3c: aload 7
      // 3e: aload 6
      // 40: ifnonnull 65
      // 43: aload 1
      // 44: if_acmpeq 69
      // 47: goto 55
      // 4a: ldc2_w -8195075186552426457
      // 4d: lload 4
      // 4f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 7
      // 57: goto 65
      // 5a: ldc2_w -8195075186552426457
      // 5d: lload 4
      // 5f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 3
      // 66: if_acmpne 78
      // 69: bipush 1
      // 6a: goto 79
      // 6d: ldc2_w -8195075186552426457
      // 70: lload 4
      // 72: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/wH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: bipush 0
      // 79: ireturn
      // try (32 -> 37): 38 java/lang/MatchException
      // try (35 -> 43): 44 java/lang/MatchException
      // try (48 -> 52): 52 java/lang/MatchException
   }

   static {
      a();
      long var0 = a ^ 123493153615461L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[10];
      int var5 = 0;
      String var6 = "ØÃ\u008eÏ,i\u008cû]é«Õ6xF\u000b\u0019\u0088\u0099\u0005×¼sôzÎ\u0001\u0087M\u00865ö\"HÀ\u00ad±\u008d\u0014_\u0012Õ£\u008e'þP\u009bÈº\u0098i (\u0096(\u0088ý\"<ñÝÅ}";
      int var7 = "ØÃ\u008eÏ,i\u008cû]é«Õ6xF\u000b\u0019\u0088\u0099\u0005×¼sôzÎ\u0001\u0087M\u00865ö\"HÀ\u00ad±\u008d\u0014_\u0012Õ£\u008e'þP\u009bÈº\u0098i (\u0096(\u0088ý\"<ñÝÅ}"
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
                     C = a<"e">(8462, var0 ^ 3750040073085539130L);
                     z = a<"e">(11104, var0 ^ 378831380708940123L);
                     u = Set.of(iY.LN, iY.OC, iY.a, iY.w, iY.S, iY.LE, iY.E, iY.rQ, iY.x, iY.rn);
                     k = Set.of(iY.O0, iY.S, iY.e, iY.a, iY.rQ, iY.x);
                     F = Set.of(iY.OI, iY.re);
                     m = Set.of(iY.Or);
                     J = Set.of(iY.rh, iY.rk, iY.OH, iY.rX, iY.LC, iY.Ob, iY.rq, iY.QP, iY.La);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "²1÷\u000bie\u0018\u001fÀÉt\"i-\\_";
                  var7 = "²1÷\u000bie\u0018\u001fÀÉt\"i-\\_".length();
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

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8191;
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/wH", var15);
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
         throw new RuntimeException("a/wH" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 6;
         case 1 -> 11;
         case 2 -> 61;
         case 3 -> 18;
         case 4 -> 34;
         case 5 -> 30;
         case 6 -> 46;
         case 7 -> 25;
         case 8 -> 31;
         case 9 -> 20;
         case 10 -> 59;
         case 11 -> 17;
         case 12 -> 28;
         case 13 -> 44;
         case 14 -> 23;
         case 15 -> 4;
         case 16 -> 12;
         case 17 -> 2;
         case 18 -> 63;
         case 19 -> 9;
         case 20 -> 15;
         case 21 -> 38;
         case 22 -> 1;
         case 23 -> 19;
         case 24 -> 42;
         case 25 -> 37;
         case 26 -> 33;
         case 27 -> 54;
         case 28 -> 7;
         case 29 -> 22;
         case 30 -> 5;
         case 31 -> 39;
         case 32 -> 14;
         case 33 -> 45;
         case 34 -> 40;
         case 35 -> 13;
         case 36 -> 26;
         case 37 -> 36;
         case 38 -> 57;
         case 39 -> 29;
         case 40 -> 35;
         case 41 -> 50;
         case 42 -> 62;
         case 43 -> 60;
         case 44 -> 56;
         case 45 -> 55;
         case 46 -> 27;
         case 47 -> 53;
         case 48 -> 8;
         case 49 -> 58;
         case 50 -> 52;
         case 51 -> 47;
         case 52 -> 24;
         case 53 -> 32;
         case 54 -> 10;
         case 55 -> 16;
         case 56 -> 41;
         case 57 -> 51;
         case 58 -> 0;
         case 59 -> 21;
         case 60 -> 49;
         case 61 -> 3;
         case 62 -> 48;
         default -> 43;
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
      e[0] = "1\u0005G0";
      e[1] = ".\u007fe\fLh%ptC/e0}{(\u001ag!ng\u0004\rj";
      e[2] = "r[\u000f,";
      e[3] = "uZrXv\u0003~Uc\u0017\u000b\u001bmRj^";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = "o7B\b";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = "m?[)G\u001ef0Jf&\u0010m;N<";
      e[8] = ")\u0014w+?A!\u0005bqYh\u0010O; 6F|Jk))#";
      e[9] = ">3S<\u001b/kyS\u0003\u0016Si>\\h\u001c0jp\u0000:\u007fjl3\u0006`\u001ci\"oT\u0003";
      e[10] = "yYl16LqHykPk@\u0002 :?K,\u0007p3 .zEb'n\u00121X~'P";
      e[11] = "H!\u0007\fY)\u001de\u0016Hg0sb\u0005\r\u001c*\u001d&\u0013HYP";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, wH.class.getClassLoader());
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
            var12 = b(547286138375459L, 0L);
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
            var23 = b(547286138375459L, 0L);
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
            var23 = b(547286138375459L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'L' && var8 != 211 && var8 != 165 && var8 != 'T') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("a/wH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
