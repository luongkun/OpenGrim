package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.BooleanSupplier;

public class T0 implements Ct {
   private final Object E;
   private final BooleanSupplier t;
   private final BooleanSupplier l;
   private M2 q = M2.I;
   private static final long a = odd.mz(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   T0(Object var1, BooleanSupplier var2, BooleanSupplier var3) {
      this.E = var1;
      this.t = var2;
      this.l = var3;
   }

   @Override
   public boolean y(wn param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/T0.a J
      // 03: ldc2_w 110649761040419
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1515432203500981910
      // 0b: lload 2
      // 0c: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: invokevirtual a/wn.Px ()La/wX;
      // 17: invokestatic a/eF.y (La/wX;)Z
      // 1a: aload 4
      // 1c: ifnonnull 6d
      // 1f: ifne 65
      // 22: goto 2f
      // 25: ldc2_w -1515188309742391293
      // 28: lload 2
      // 29: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/T0.lambda$canIgnite$0 (La/Pg;)Z, (La/Pg;)Z ]
      // 34: aload 4
      // 36: ifnonnull 6a
      // 39: goto 46
      // 3c: ldc2_w -1515188309742391293
      // 3f: lload 2
      // 40: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: invokestatic a/Tk.N (Ljava/util/function/Predicate;)Z
      // 49: ifne 65
      // 4c: goto 59
      // 4f: ldc2_w -1515188309742391293
      // 52: lload 2
      // 53: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: bipush 0
      // 5a: ireturn
      // 5b: ldc2_w -1515188309742391293
      // 5e: lload 2
      // 5f: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/Tk.m (La/Pg;)Z, (La/Pg;)Z ]
      // 6a: invokestatic a/Tk.N (Ljava/util/function/Predicate;)Z
      // 6d: ireturn
      // try (8 -> 14): 15 java/lang/MatchException
      // try (13 -> 22): 23 java/lang/MatchException
      // try (19 -> 29): 30 java/lang/MatchException
      // try (27 -> 36): 36 java/lang/MatchException
   }

   @Override
   public mz l(wn param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/T0.a J
      // 003: ldc2_w 108093296007619
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 130667923048397
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -4965187126727303030
      // 014: lload 2
      // 015: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: aload 0
      // 01d: aload 6
      // 01f: ifnonnull 070
      // 022: getfield a/T0.q La/M2;
      // 025: getstatic a/M2.I La/M2;
      // 028: if_acmpne 06f
      // 02b: goto 038
      // 02e: ldc2_w -4964938560046390813
      // 031: lload 2
      // 032: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: athrow
      // 038: aload 0
      // 039: aload 6
      // 03b: ifnonnull 070
      // 03e: goto 04b
      // 041: ldc2_w -4964938560046390813
      // 044: lload 2
      // 045: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: getfield a/T0.t Ljava/util/function/BooleanSupplier;
      // 04e: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 053: ifne 06f
      // 056: goto 063
      // 059: ldc2_w -4964938560046390813
      // 05c: lload 2
      // 05d: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aconst_null
      // 064: areturn
      // 065: ldc2_w -4964938560046390813
      // 068: lload 2
      // 069: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: aload 0
      // 070: aload 6
      // 072: ifnonnull 0e9
      // 075: getfield a/T0.q La/M2;
      // 078: getstatic a/M2.I La/M2;
      // 07b: if_acmpne 0e8
      // 07e: goto 08b
      // 081: ldc2_w -4964938560046390813
      // 084: lload 2
      // 085: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 1
      // 08c: invokevirtual a/wn.Px ()La/wX;
      // 08f: invokestatic a/eF.y (La/wX;)Z
      // 092: ifne 0e8
      // 095: goto 0a2
      // 098: ldc2_w -4964938560046390813
      // 09b: lload 2
      // 09c: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 0
      // 0a3: aload 1
      // 0a4: lload 4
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
      // 0b8: invokevirtual a/T0.j ([Ljava/lang/Object;)La/mK;
      // 0bb: astore 7
      // 0bd: aload 7
      // 0bf: aload 6
      // 0c1: ifnonnull 0e4
      // 0c4: ifnonnull 0e2
      // 0c7: goto 0d4
      // 0ca: ldc2_w -4964938560046390813
      // 0cd: lload 2
      // 0ce: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aconst_null
      // 0d5: goto 0e7
      // 0d8: ldc2_w -4964938560046390813
      // 0db: lload 2
      // 0dc: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 7
      // 0e4: invokevirtual a/mK.i ()La/mz;
      // 0e7: areturn
      // 0e8: aload 0
      // 0e9: getfield a/T0.q La/M2;
      // 0ec: getstatic a/M2.E La/M2;
      // 0ef: if_acmpne 135
      // 0f2: aload 1
      // 0f3: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/T0.lambda$aimPoint$0 (La/PM;)Z, (La/PM;)Z ]
      // 0f8: invokestatic a/lW.U (La/wn;Ljava/util/function/Predicate;)La/PM;
      // 0fb: astore 7
      // 0fd: aload 7
      // 0ff: aload 6
      // 101: ifnonnull 124
      // 104: ifnonnull 122
      // 107: goto 114
      // 10a: ldc2_w -4964938560046390813
      // 10d: lload 2
      // 10e: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: aconst_null
      // 115: goto 134
      // 118: ldc2_w -4964938560046390813
      // 11b: lload 2
      // 11c: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: aload 7
      // 124: getstatic a/an.L La/mx;
      // 127: invokeinterface a/mx.B ()La/z1; 1
      // 12c: invokeinterface a/z1.M ()La/mz; 1
      // 131: invokevirtual a/PM.H (La/mz;)La/mz;
      // 134: areturn
      // 135: aload 1
      // 136: invokevirtual a/wn.O2 ()La/lz;
      // 139: invokevirtual a/lz.D ()La/mz;
      // 13c: areturn
      // try (14 -> 20): 21 java/lang/MatchException
      // try (17 -> 28): 29 java/lang/MatchException
      // try (25 -> 36): 37 java/lang/MatchException
      // try (33 -> 43): 43 java/lang/MatchException
      // try (48 -> 53): 54 java/lang/MatchException
      // try (50 -> 62): 63 java/lang/MatchException
      // try (86 -> 90): 91 java/lang/MatchException
      // try (89 -> 97): 97 java/lang/MatchException
      // try (112 -> 116): 117 java/lang/MatchException
      // try (115 -> 123): 123 java/lang/MatchException
   }

   @Override
   public boolean t(wn param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/T0.a J
      // 03: ldc2_w 2420393671035
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 52014281448682
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 67371306086723
      // 14: lxor
      // 15: lstore 6
      // 17: dup2
      // 18: ldc2_w 55448924339336
      // 1b: lxor
      // 1c: lstore 8
      // 1e: pop2
      // 1f: ldc2_w 1990728343391371314
      // 22: lload 2
      // 23: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: astore 10
      // 2a: aload 0
      // 2b: aload 10
      // 2d: ifnonnull a7
      // 30: getfield a/T0.q La/M2;
      // 33: invokevirtual a/M2.ordinal ()I
      // 36: tableswitch 36 0 2 56 84 112
      // 50: ldc2_w 1990765667476635995
      // 53: lload 2
      // 54: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: new java/lang/MatchException
      // 5d: dup
      // 5e: aconst_null
      // 5f: aconst_null
      // 60: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 63: athrow
      // 64: ldc2_w 1990765667476635995
      // 67: lload 2
      // 68: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: aload 1
      // 70: lload 6
      // 72: bipush 2
      // 73: anewarray 4
      // 76: dup_x2
      // 77: dup_x2
      // 78: pop
      // 79: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c: bipush 1
      // 7d: swap
      // 7e: aastore
      // 7f: dup_x1
      // 80: swap
      // 81: bipush 0
      // 82: swap
      // 83: aastore
      // 84: invokevirtual a/T0.E ([Ljava/lang/Object;)Z
      // 87: goto bf
      // 8a: aload 0
      // 8b: lload 4
      // 8d: aload 1
      // 8e: bipush 2
      // 8f: anewarray 4
      // 92: dup_x1
      // 93: swap
      // 94: bipush 1
      // 95: swap
      // 96: aastore
      // 97: dup_x2
      // 98: dup_x2
      // 99: pop
      // 9a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9d: bipush 0
      // 9e: swap
      // 9f: aastore
      // a0: invokevirtual a/T0.z ([Ljava/lang/Object;)Z
      // a3: goto bf
      // a6: aload 0
      // a7: aload 1
      // a8: lload 8
      // aa: bipush 2
      // ab: anewarray 4
      // ae: dup_x2
      // af: dup_x2
      // b0: pop
      // b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b4: bipush 1
      // b5: swap
      // b6: aastore
      // b7: dup_x1
      // b8: swap
      // b9: bipush 0
      // ba: swap
      // bb: aastore
      // bc: invokevirtual a/T0.H ([Ljava/lang/Object;)Z
      // bf: ireturn
      // try (22 -> 28): 28 java/lang/MatchException
      // try (25 -> 38): 38 java/lang/MatchException
   }

   @Override
   public boolean B() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/T0.a J
      // 03: ldc2_w 116617556197308
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7104687063050254603
      // 0b: lload 1
      // 0c: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3b
      // 17: getfield a/T0.q La/M2;
      // 1a: getstatic a/M2.E La/M2;
      // 1d: if_acmpeq 57
      // 20: goto 2d
      // 23: ldc2_w -7104438376127035492
      // 26: lload 1
      // 27: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: goto 3b
      // 31: ldc2_w -7104438376127035492
      // 34: lload 1
      // 35: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: getfield a/T0.t Ljava/util/function/BooleanSupplier;
      // 3e: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 43: aload 3
      // 44: ifnonnull 58
      // 47: ifne 5b
      // 4a: goto 57
      // 4d: ldc2_w -7104438376127035492
      // 50: lload 1
      // 51: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: bipush 1
      // 58: goto 5c
      // 5b: bipush 0
      // 5c: ireturn
      // try (8 -> 14): 15 java/lang/MatchException
      // try (11 -> 20): 21 java/lang/MatchException
      // try (25 -> 30): 31 java/lang/MatchException
   }

   @Override
   public void S() {
      this.q = M2.I;
   }

   private boolean E(Object[] param1) {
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
      // 004: checkcast a/wn
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/T0.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 23377804899564
      // 01f: lxor
      // 020: lstore 5
      // 022: pop2
      // 023: ldc2_w 592644502656717739
      // 026: lload 2
      // 027: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: astore 7
      // 02e: aload 0
      // 02f: getfield a/T0.t Ljava/util/function/BooleanSupplier;
      // 032: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 037: aload 7
      // 039: ifnonnull 060
      // 03c: ifne 058
      // 03f: goto 04c
      // 042: ldc2_w 592677703546114754
      // 045: lload 2
      // 046: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: bipush 1
      // 04d: ireturn
      // 04e: ldc2_w 592677703546114754
      // 051: lload 2
      // 052: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: aload 4
      // 05a: invokevirtual a/wn.Px ()La/wX;
      // 05d: invokestatic a/eF.y (La/wX;)Z
      // 060: aload 7
      // 062: ifnonnull 08a
      // 065: ifeq 08b
      // 068: goto 075
      // 06b: ldc2_w 592677703546114754
      // 06e: lload 2
      // 06f: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 0
      // 076: getstatic a/M2.E La/M2;
      // 079: putfield a/T0.q La/M2;
      // 07c: bipush 1
      // 07d: goto 08a
      // 080: ldc2_w 592677703546114754
      // 083: lload 2
      // 084: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: ireturn
      // 08b: aload 0
      // 08c: aload 4
      // 08e: lload 5
      // 090: bipush 2
      // 091: anewarray 4
      // 094: dup_x2
      // 095: dup_x2
      // 096: pop
      // 097: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09a: bipush 1
      // 09b: swap
      // 09c: aastore
      // 09d: dup_x1
      // 09e: swap
      // 09f: bipush 0
      // 0a0: swap
      // 0a1: aastore
      // 0a2: invokevirtual a/T0.j ([Ljava/lang/Object;)La/mK;
      // 0a5: astore 8
      // 0a7: aload 8
      // 0a9: ifnonnull 0b8
      // 0ac: bipush 0
      // 0ad: ireturn
      // 0ae: ldc2_w 592677703546114754
      // 0b1: lload 2
      // 0b2: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/T0.lambda$placeFire$0 (La/Pg;)Z, (La/Pg;)Z ]
      // 0bd: aload 0
      // 0be: getfield a/T0.E Ljava/lang/Object;
      // 0c1: invokestatic a/Tk.u (Ljava/lang/Object;)Ljava/util/function/Predicate;
      // 0c4: invokestatic a/Tk.a (Ljava/util/function/Predicate;Ljava/util/function/Predicate;)La/M3;
      // 0c7: astore 9
      // 0c9: aload 9
      // 0cb: aload 7
      // 0cd: ifnonnull 0ee
      // 0d0: ifnonnull 0ec
      // 0d3: goto 0e0
      // 0d6: ldc2_w 592677703546114754
      // 0d9: lload 2
      // 0da: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: bipush 0
      // 0e1: ireturn
      // 0e2: ldc2_w 592677703546114754
      // 0e5: lload 2
      // 0e6: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 9
      // 0ee: invokestatic a/Lf.s (La/M3;)La/RK;
      // 0f1: aload 8
      // 0f3: invokevirtual a/RK.w (La/mK;)La/RK;
      // 0f6: invokevirtual a/RK.f ()La/Lf;
      // 0f9: astore 10
      // 0fb: invokestatic a/_P.j ()La/L1;
      // 0fe: aload 10
      // 100: invokevirtual a/L1.W (La/Lf;)Z
      // 103: aload 7
      // 105: ifnonnull 12d
      // 108: ifeq 12c
      // 10b: goto 118
      // 10e: ldc2_w 592677703546114754
      // 111: lload 2
      // 112: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aload 0
      // 119: getstatic a/M2.M La/M2;
      // 11c: putfield a/T0.q La/M2;
      // 11f: goto 12c
      // 122: ldc2_w 592677703546114754
      // 125: lload 2
      // 126: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: bipush 1
      // 12d: ireturn
      // try (27 -> 33): 34 java/lang/MatchException
      // try (32 -> 40): 40 java/lang/MatchException
      // try (47 -> 50): 51 java/lang/MatchException
      // try (49 -> 59): 60 java/lang/MatchException
      // try (84 -> 88): 88 java/lang/MatchException
      // try (98 -> 102): 103 java/lang/MatchException
      // try (101 -> 109): 109 java/lang/MatchException
      // try (119 -> 125): 126 java/lang/MatchException
      // try (124 -> 133): 134 java/lang/MatchException
   }

   private mK j(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;

      try {
         if (this.l.getAsBoolean()) {
            return eF.q(((wn)var1[0]).Px());
         }
      } catch (MatchException var5) {
         throw a<"a">(var5, -2445535039380208396L, var3);
      }

      return null;
   }

   private boolean z(Object[] param1) {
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
      // 0c: getstatic a/T0.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -6516588807109624318
      // 15: lload 2
      // 16: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: aload 1
      // 1e: bipush 1
      // 1f: aaload
      // 20: checkcast a/wn
      // 23: invokevirtual a/wn.Px ()La/wX;
      // 26: invokestatic a/eF.y (La/wX;)Z
      // 29: aload 5
      // 2b: ifnonnull 53
      // 2e: ifeq 52
      // 31: goto 3e
      // 34: ldc2_w -6516551208710586517
      // 37: lload 2
      // 38: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: getstatic a/M2.E La/M2;
      // 42: putfield a/T0.q La/M2;
      // 45: goto 52
      // 48: ldc2_w -6516551208710586517
      // 4b: lload 2
      // 4c: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: bipush 1
      // 53: ireturn
      // try (16 -> 25): 26 java/lang/MatchException
      // try (24 -> 33): 34 java/lang/MatchException
   }

   private boolean H(Object[] param1) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/wn
      // 011: astore 4
      // 013: pop
      // 014: getstatic a/T0.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 133686936881554
      // 01f: lxor
      // 020: lstore 5
      // 022: pop2
      // 023: ldc2_w 5040214220776758880
      // 026: lload 2
      // 027: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: aload 4
      // 02e: invokevirtual a/wn.Pi ()La/wX;
      // 031: invokestatic a/eF.g (La/wX;)Ljava/util/List;
      // 034: astore 8
      // 036: astore 7
      // 038: aload 8
      // 03a: invokeinterface java/util/List.isEmpty ()Z 1
      // 03f: aload 7
      // 041: ifnonnull 07f
      // 044: ifne 07e
      // 047: goto 054
      // 04a: ldc2_w 5040251543779893001
      // 04d: lload 2
      // 04e: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 4
      // 056: invokevirtual a/wn.Px ()La/wX;
      // 059: invokestatic a/eF.y (La/wX;)Z
      // 05c: aload 7
      // 05e: ifnonnull 095
      // 061: goto 06e
      // 064: ldc2_w 5040251543779893001
      // 067: lload 2
      // 068: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: ifne 080
      // 071: goto 07e
      // 074: ldc2_w 5040251543779893001
      // 077: lload 2
      // 078: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: bipush 0
      // 07f: ireturn
      // 080: aload 8
      // 082: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 087: lload 5
      // 089: aload 4
      // 08b: invokedynamic test (JLa/wn;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/T0.lambda$shootCrossbow$0 (JLa/wn;La/SI;)Z, (La/SI;)Z ]
      // 090: invokeinterface java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z 2
      // 095: istore 9
      // 097: iload 9
      // 099: aload 7
      // 09b: ifnonnull 0af
      // 09e: ifne 0b0
      // 0a1: goto 0ae
      // 0a4: ldc2_w 5040251543779893001
      // 0a7: lload 2
      // 0a8: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: bipush 1
      // 0af: ireturn
      // 0b0: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/Tk.m (La/Pg;)Z, (La/Pg;)Z ]
      // 0b5: aload 0
      // 0b6: getfield a/T0.E Ljava/lang/Object;
      // 0b9: invokestatic a/Tk.u (Ljava/lang/Object;)Ljava/util/function/Predicate;
      // 0bc: invokestatic a/Tk.a (Ljava/util/function/Predicate;Ljava/util/function/Predicate;)La/M3;
      // 0bf: astore 10
      // 0c1: aload 10
      // 0c3: aload 7
      // 0c5: ifnonnull 0e6
      // 0c8: ifnonnull 0e4
      // 0cb: goto 0d8
      // 0ce: ldc2_w 5040251543779893001
      // 0d1: lload 2
      // 0d2: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: bipush 0
      // 0d9: ireturn
      // 0da: ldc2_w 5040251543779893001
      // 0dd: lload 2
      // 0de: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 10
      // 0e6: invokestatic a/Lf.s (La/M3;)La/RK;
      // 0e9: invokevirtual a/RK.f ()La/Lf;
      // 0ec: astore 11
      // 0ee: invokestatic a/_P.j ()La/L1;
      // 0f1: aload 11
      // 0f3: invokevirtual a/L1.W (La/Lf;)Z
      // 0f6: aload 7
      // 0f8: ifnonnull 10c
      // 0fb: ifne 10f
      // 0fe: goto 10b
      // 101: ldc2_w 5040251543779893001
      // 104: lload 2
      // 105: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/T0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: bipush 1
      // 10c: goto 110
      // 10f: bipush 0
      // 110: ireturn
      // try (31 -> 36): 37 java/lang/MatchException
      // try (35 -> 46): 47 java/lang/MatchException
      // try (41 -> 52): 53 java/lang/MatchException
      // try (66 -> 70): 71 java/lang/MatchException
      // try (83 -> 87): 88 java/lang/MatchException
      // try (86 -> 94): 94 java/lang/MatchException
      // try (102 -> 108): 109 java/lang/MatchException
   }

   static {
      a();
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 41;
         case 1 -> 2;
         case 2 -> 57;
         case 3 -> 47;
         case 4 -> 8;
         case 5 -> 33;
         case 6 -> 45;
         case 7 -> 11;
         case 8 -> 3;
         case 9 -> 61;
         case 10 -> 5;
         case 11 -> 15;
         case 12 -> 9;
         case 13 -> 16;
         case 14 -> 54;
         case 15 -> 62;
         case 16 -> 21;
         case 17 -> 49;
         case 18 -> 52;
         case 19 -> 51;
         case 20 -> 36;
         case 21 -> 4;
         case 22 -> 40;
         case 23 -> 55;
         case 24 -> 63;
         case 25 -> 24;
         case 26 -> 29;
         case 27 -> 0;
         case 28 -> 32;
         case 29 -> 50;
         case 30 -> 44;
         case 31 -> 46;
         case 32 -> 43;
         case 33 -> 10;
         case 34 -> 59;
         case 35 -> 26;
         case 36 -> 27;
         case 37 -> 56;
         case 38 -> 6;
         case 39 -> 34;
         case 40 -> 37;
         case 41 -> 35;
         case 42 -> 30;
         case 43 -> 1;
         case 44 -> 39;
         case 45 -> 48;
         case 46 -> 7;
         case 47 -> 18;
         case 48 -> 22;
         case 49 -> 31;
         case 50 -> 17;
         case 51 -> 20;
         case 52 -> 12;
         case 53 -> 28;
         case 54 -> 23;
         case 55 -> 58;
         case 56 -> 14;
         case 57 -> 53;
         case 58 -> 13;
         case 59 -> 25;
         case 60 -> 19;
         case 61 -> 42;
         case 62 -> 38;
         default -> 60;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "0/:_";
      b[1] = "0DV\u007f4F;KG0WK.FH[bI?UTwuD";
      b[2] = "pM\u0019f";
      b[3] = "\u001d!_\u0002GUh\u0001T\rV\u001a\u0015\u0019G\n_S}";
      b[4] = "7U\f\u0005\u001d\u0010<Z\u001dJ|\u001e7Q\u0019\u0010";
      b[5] = "KZ\u0015[O\u000f\bU\u0005\\*9r\u0006\u001b\u001eU\n\u0014S\u000e\u0001Kv";
      b[6] = "Ar\nS!9B \b7q]\u0015|X\tw#LrY^\u0018d\u001dp[Xf=\u0013q\f7";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, T0.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(302553608428932L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(302553608428932L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(302553608428932L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 255 && var8 != 204 && var8 != 'r' && var8 != 217) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'a') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/T0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
