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
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;

public class MR implements dw {
   private static final i9 H = ia.N().w().V(iY.Os);
   private final yV[] T;
   private final String V;
   private final int F;
   private final int U;
   private final int m;
   private final int K;
   private final int k;
   private static final long a = odd.dm(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   private MR(yV[] var1, String var2, int var3, int var4, int var5, int var6, int var7) {
      this.T = var1;
      this.V = var2;
      this.F = var3;
      this.U = var4;
      this.m = var5;
      this.K = var6;
      this.k = var7;
   }

   public static MR l(il param0, wX param1, int param2, pc param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/MR.a J
      // 003: ldc2_w 100428428851244
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 4840538161889387998
      // 00c: lload 4
      // 00e: invokedynamic Í (JJ)Ljava/lang/String; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: aconst_null
      // 015: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 018: pop
      // 019: astore 6
      // 01b: aload 1
      // 01c: aload 6
      // 01e: ifnonnull 055
      // 021: aconst_null
      // 022: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 025: pop
      // 026: aload 3
      // 027: aconst_null
      // 028: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 02b: pop
      // 02c: iload 2
      // 02d: ifge 054
      // 030: goto 03e
      // 033: ldc2_w 4840666113780718009
      // 036: lload 4
      // 038: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: new java/lang/IllegalArgumentException
      // 041: dup
      // 042: iload 2
      // 043: pop
      // 044: aconst_null
      // 045: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 048: athrow
      // 049: ldc2_w 4840666113780718009
      // 04c: lload 4
      // 04e: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 1
      // 055: invokevirtual a/wX.W ()I
      // 058: bipush 4
      // 059: ishr
      // 05a: istore 7
      // 05c: aload 1
      // 05d: invokevirtual a/wX.S ()I
      // 060: bipush 4
      // 061: ishr
      // 062: istore 8
      // 064: iload 7
      // 066: iload 2
      // 067: isub
      // 068: istore 9
      // 06a: iload 8
      // 06c: iload 2
      // 06d: isub
      // 06e: istore 10
      // 070: iload 2
      // 071: bipush 2
      // 072: imul
      // 073: bipush 1
      // 074: iadd
      // 075: istore 11
      // 077: iload 11
      // 079: iload 11
      // 07b: imul
      // 07c: anewarray 91
      // 07f: astore 12
      // 081: bipush 0
      // 082: istore 13
      // 084: iload 13
      // 086: iload 11
      // 088: if_icmpge 0fe
      // 08b: aload 6
      // 08d: ifnonnull 107
      // 090: bipush 0
      // 091: istore 14
      // 093: iload 14
      // 095: iload 11
      // 097: if_icmpge 0f6
      // 09a: aload 6
      // 09c: ifnonnull 0f9
      // 09f: aload 12
      // 0a1: iload 13
      // 0a3: iload 11
      // 0a5: imul
      // 0a6: iload 14
      // 0a8: iadd
      // 0a9: aload 3
      // 0aa: aload 0
      // 0ab: iload 9
      // 0ad: iload 13
      // 0af: iadd
      // 0b0: iload 10
      // 0b2: iload 14
      // 0b4: iadd
      // 0b5: invokevirtual a/pc.x (La/il;II)La/yV;
      // 0b8: aastore
      // 0b9: aload 6
      // 0bb: iinc 14 1
      // 0be: ifnull 093
      // 0c1: goto 0cf
      // 0c4: ldc2_w 4840666113780718009
      // 0c7: lload 4
      // 0c9: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: ldc2_w 4840642417750158096
      // 0d2: lload 4
      // 0d4: invokedynamic Í (JJ)Z bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ifeq 0eb
      // 0dc: bipush 0
      // 0dd: goto 0ec
      // 0e0: ldc2_w 4840666113780718009
      // 0e3: lload 4
      // 0e5: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: bipush 1
      // 0ec: ldc2_w 4840761891754451767
      // 0ef: lload 4
      // 0f1: invokedynamic Í (ZJJ)V bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: iinc 13 1
      // 0f9: aload 6
      // 0fb: ifnull 084
      // 0fe: aload 3
      // 0ff: iload 7
      // 101: iload 8
      // 103: iload 2
      // 104: invokevirtual a/pc.I (III)V
      // 107: new a/MR
      // 10a: dup
      // 10b: aload 12
      // 10d: aload 0
      // 10e: invokestatic a/TV.R (La/il;)Ljava/lang/String;
      // 111: iload 9
      // 113: iload 10
      // 115: iload 11
      // 117: aload 0
      // 118: invokeinterface a/il.c ()I 1
      // 11d: aload 0
      // 11e: invokeinterface a/il.R ()I 1
      // 123: invokespecial a/MR.<init> ([La/yV;Ljava/lang/String;IIIII)V
      // 126: areturn
      // try (12 -> 24): 25 java/lang/IllegalArgumentException
      // try (15 -> 36): 36 java/lang/IllegalArgumentException
      // try (81 -> 102): 103 java/lang/IllegalArgumentException
      // try (107 -> 113): 113 java/lang/IllegalArgumentException
   }

   @Override
   public i9 G(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MR.a J
      // 03: ldc2_w 91908724483456
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 106028940266592
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w 2198041452455393394
      // 16: lload 4
      // 18: invokedynamic Í (JJ)Ljava/lang/String; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 8
      // 1f: iload 2
      // 20: aload 8
      // 22: ifnonnull 49
      // 25: aload 0
      // 26: getfield a/MR.K I
      // 29: if_icmplt 50
      // 2c: goto 3a
      // 2f: ldc2_w 2198188653315343381
      // 32: lload 4
      // 34: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: iload 2
      // 3b: goto 49
      // 3e: ldc2_w 2198188653315343381
      // 41: lload 4
      // 43: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: getfield a/MR.k I
      // 4d: if_icmple 5f
      // 50: getstatic a/MR.H La/i9;
      // 53: areturn
      // 54: ldc2_w 2198188653315343381
      // 57: lload 4
      // 59: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: iload 1
      // 61: bipush 4
      // 62: ishr
      // 63: lload 6
      // 65: dup2_x1
      // 66: pop2
      // 67: iload 3
      // 68: bipush 4
      // 69: ishr
      // 6a: bipush 3
      // 6b: anewarray 4
      // 6e: dup_x1
      // 6f: swap
      // 70: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 73: bipush 2
      // 74: swap
      // 75: aastore
      // 76: dup_x1
      // 77: swap
      // 78: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7b: bipush 1
      // 7c: swap
      // 7d: aastore
      // 7e: dup_x2
      // 7f: dup_x2
      // 80: pop
      // 81: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 84: bipush 0
      // 85: swap
      // 86: aastore
      // 87: invokevirtual a/MR.l ([Ljava/lang/Object;)La/yV;
      // 8a: astore 9
      // 8c: aload 9
      // 8e: aload 8
      // 90: ifnonnull b7
      // 93: ifnonnull b5
      // 96: goto a4
      // 99: ldc2_w 2198188653315343381
      // 9c: lload 4
      // 9e: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: getstatic a/MR.H La/i9;
      // a7: goto bd
      // aa: ldc2_w 2198188653315343381
      // ad: lload 4
      // af: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: aload 9
      // b7: iload 1
      // b8: iload 2
      // b9: iload 3
      // ba: invokevirtual a/yV.o (III)La/i9;
      // bd: areturn
      // try (14 -> 20): 21 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (31 -> 36): 36 java/lang/IllegalArgumentException
      // try (73 -> 77): 78 java/lang/IllegalArgumentException
      // try (76 -> 84): 84 java/lang/IllegalArgumentException
   }

   @Override
   public boolean c(int var1, int var2) {
      long var3 = a ^ 28473683403659L;
      long var5 = var3 ^ 46301496805995L;

      try {
         int var10002 = var1 >> 4;
         Object[] var10005 = new Object[]{null, null, var2 >> 4};
         var10005[1] = var10002;
         var10005[0] = var5;
         if (this.l(var10005) != null) {
            return true;
         }
      } catch (IllegalArgumentException var7) {
         throw a<"Í">(var7, 1768439786066985502L, var3);
      }

      return false;
   }

   public String w() {
      return this.V;
   }

   @Override
   public int x() {
      return this.K;
   }

   @Override
   public int Z() {
      return this.k;
   }

   public int L() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MR.a J
      // 03: ldc2_w 133655543597183
      // 06: lxor
      // 07: lstore 1
      // 08: bipush 0
      // 09: istore 4
      // 0b: ldc2_w 3710448317847754125
      // 0e: lload 1
      // 0f: invokedynamic Í (JJ)Ljava/lang/String; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: aload 0
      // 15: getfield a/MR.T [La/yV;
      // 18: astore 5
      // 1a: aload 5
      // 1c: arraylength
      // 1d: istore 6
      // 1f: astore 3
      // 20: bipush 0
      // 21: istore 7
      // 23: iload 7
      // 25: iload 6
      // 27: if_icmpge 5e
      // 2a: aload 5
      // 2c: iload 7
      // 2e: aaload
      // 2f: astore 8
      // 31: aload 3
      // 32: ifnonnull 5a
      // 35: aload 8
      // 37: ifnull 57
      // 3a: goto 47
      // 3d: ldc2_w 3710582325676534250
      // 40: lload 1
      // 41: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iinc 4 1
      // 4a: goto 57
      // 4d: ldc2_w 3710582325676534250
      // 50: lload 1
      // 51: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: iinc 7 1
      // 5a: aload 3
      // 5b: ifnull 23
      // 5e: iload 4
      // 60: ireturn
      // try (25 -> 29): 30 java/lang/IllegalArgumentException
      // try (27 -> 35): 36 java/lang/IllegalArgumentException
   }

   public void h(Consumer<yV> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MR.a J
      // 03: ldc2_w 122318862580362
      // 06: lxor
      // 07: lstore 2
      // 08: aload 1
      // 09: aconst_null
      // 0a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0d: pop
      // 0e: ldc2_w -9112119436278864008
      // 11: lload 2
      // 12: invokedynamic Í (JJ)Ljava/lang/String; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: aload 0
      // 18: getfield a/MR.T [La/yV;
      // 1b: astore 5
      // 1d: astore 4
      // 1f: aload 5
      // 21: arraylength
      // 22: istore 6
      // 24: bipush 0
      // 25: istore 7
      // 27: iload 7
      // 29: iload 6
      // 2b: if_icmpge 69
      // 2e: aload 5
      // 30: iload 7
      // 32: aaload
      // 33: astore 8
      // 35: aload 4
      // 37: ifnonnull 64
      // 3a: aload 8
      // 3c: ifnull 61
      // 3f: goto 4c
      // 42: ldc2_w -9111991200920741089
      // 45: lload 2
      // 46: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 1
      // 4d: aload 8
      // 4f: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 54: goto 61
      // 57: ldc2_w -9111991200920741089
      // 5a: lload 2
      // 5b: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: iinc 7 1
      // 64: aload 4
      // 66: ifnull 27
      // 69: return
      // try (27 -> 31): 32 java/lang/IllegalArgumentException
      // try (29 -> 39): 40 java/lang/IllegalArgumentException
   }

   private @Nullable yV l(Object[] param1) {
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
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 5
      // 21: pop
      // 22: getstatic a/MR.a J
      // 25: lload 2
      // 26: lxor
      // 27: lstore 2
      // 28: iload 5
      // 2a: aload 0
      // 2b: getfield a/MR.F I
      // 2e: isub
      // 2f: istore 7
      // 31: ldc2_w -1593583527008923887
      // 34: lload 2
      // 35: invokedynamic Í (JJ)Ljava/lang/String; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: iload 4
      // 3c: aload 0
      // 3d: getfield a/MR.U I
      // 40: isub
      // 41: istore 8
      // 43: astore 6
      // 45: iload 7
      // 47: aload 6
      // 49: ifnonnull 5e
      // 4c: iflt aa
      // 4f: goto 5c
      // 52: ldc2_w -1593430012513471626
      // 55: lload 2
      // 56: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: iload 8
      // 5e: aload 6
      // 60: ifnonnull 75
      // 63: iflt aa
      // 66: goto 73
      // 69: ldc2_w -1593430012513471626
      // 6c: lload 2
      // 6d: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: iload 7
      // 75: aload 0
      // 76: lconst_0
      // 77: lload 2
      // 78: lcmp
      // 79: ifge a4
      // 7c: aload 6
      // 7e: ifnonnull a4
      // 81: getfield a/MR.m I
      // 84: if_icmpge aa
      // 87: goto 94
      // 8a: ldc2_w -1593430012513471626
      // 8d: lload 2
      // 8e: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: iload 8
      // 96: aload 0
      // 97: goto a4
      // 9a: ldc2_w -1593430012513471626
      // 9d: lload 2
      // 9e: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: getfield a/MR.m I
      // a7: if_icmplt b6
      // aa: aconst_null
      // ab: areturn
      // ac: ldc2_w -1593430012513471626
      // af: lload 2
      // b0: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/MR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: aload 0
      // b7: getfield a/MR.T [La/yV;
      // ba: iload 7
      // bc: aload 0
      // bd: getfield a/MR.m I
      // c0: imul
      // c1: iload 8
      // c3: iadd
      // c4: aaload
      // c5: areturn
      // try (38 -> 42): 43 java/lang/IllegalArgumentException
      // try (48 -> 51): 52 java/lang/IllegalArgumentException
      // try (57 -> 66): 67 java/lang/IllegalArgumentException
      // try (64 -> 73): 74 java/lang/IllegalArgumentException
      // try (78 -> 82): 82 java/lang/IllegalArgumentException
   }

   static {
      a();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
         case 0 -> 59;
         case 1 -> 30;
         case 2 -> 60;
         case 3 -> 8;
         case 4 -> 21;
         case 5 -> 35;
         case 6 -> 1;
         case 7 -> 27;
         case 8 -> 53;
         case 9 -> 56;
         case 10 -> 26;
         case 11 -> 24;
         case 12 -> 51;
         case 13 -> 5;
         case 14 -> 19;
         case 15 -> 18;
         case 16 -> 13;
         case 17 -> 52;
         case 18 -> 11;
         case 19 -> 43;
         case 20 -> 23;
         case 21 -> 29;
         case 22 -> 61;
         case 23 -> 16;
         case 24 -> 44;
         case 25 -> 22;
         case 26 -> 25;
         case 27 -> 20;
         case 28 -> 50;
         case 29 -> 12;
         case 30 -> 34;
         case 31 -> 37;
         case 32 -> 46;
         case 33 -> 0;
         case 34 -> 31;
         case 35 -> 57;
         case 36 -> 38;
         case 37 -> 33;
         case 38 -> 10;
         case 39 -> 63;
         case 40 -> 47;
         case 41 -> 39;
         case 42 -> 62;
         case 43 -> 49;
         case 44 -> 4;
         case 45 -> 17;
         case 46 -> 15;
         case 47 -> 48;
         case 48 -> 41;
         case 49 -> 28;
         case 50 -> 55;
         case 51 -> 2;
         case 52 -> 40;
         case 53 -> 32;
         case 54 -> 58;
         case 55 -> 3;
         case 56 -> 7;
         case 57 -> 14;
         case 58 -> 54;
         case 59 -> 45;
         case 60 -> 36;
         case 61 -> 9;
         case 62 -> 42;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "Pp>F";
      b[1] = "S\u0013W'(OX\u001cFhUWK\u001bO!";
      b[2] = "\u0018\u0016%\u0003";
      b[3] = ">L+Xb\u001a5C:\u0017\u0005\u001a8H:X 7&J(T)\u0018 h%Z)\u0006 D2W";
      b[4] = "\u0015??q";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "b`[.D\u0015ioJa%\u001bbdN;";
      b[8] = "/WX]pas\u001dCM\u0010F\u0015\u0019\u0019\u0019{ay\\\u001bM,\u000f";
      b[9] = "}(\u001fL M&3\u0016+Z57&\u0002N`W!f\f+";
      b[10] = "lD]7^h0\u000eF'>~V\n\u001csUh:O\u001e'\u0002\u0006j\bQs\u0007d)\u0006\u00105>";
      b[11] = "3l;\u0013C\u007ffgx\u001b;u\n'}\u0017Vp{r6\u0011\\\u001c0gm\u0010Wme,k\u001a;";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, MR.class.getClassLoader());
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
            var12 = b(538706949787695L, 0L);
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
            var23 = b(538706949787695L, 0L);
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
            var23 = b(538706949787695L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'a' && var8 != 218 && var8 != 211 && var8 != 'Y') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 205) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("a/MR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
