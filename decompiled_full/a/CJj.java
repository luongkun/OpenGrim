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
import java.util.Objects;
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

public class CJj {
   final Object L;
   private final rG O;
   private long C;
   private volatile long m;
   private final List<BF<?>> o;
   private boolean Y;
   private static final long a = odd.ZS(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final long f;
   private static final Object[] h = new Object[30];
   private static final String[] i = new String[30];

   public CJj(Thread var1) {
      long var2 = a ^ 22115976104212L;
      super();
      this.L = new Object();
      this.o = new ArrayList<>();
      this.O = new rG(var1, b);
   }

   public <T> BP<T> D(int param1, Supplier<T> param2, zI<T> param3, j<T> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJj.a J
      // 03: ldc2_w 56214850586041
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 24725447987166
      // 0f: lxor
      // 10: lstore 7
      // 12: dup2
      // 13: ldc2_w 137280364301853
      // 16: lxor
      // 17: lstore 9
      // 19: pop2
      // 1a: ldc2_w -2411650611815115618
      // 1d: lload 5
      // 1f: invokedynamic ª (JJ)Ljava/lang/String; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 11
      // 26: aload 0
      // 27: aload 11
      // 29: ifnull 82
      // 2c: lload 7
      // 2e: bipush 1
      // 2f: anewarray 4
      // 32: dup_x2
      // 33: dup_x2
      // 34: pop
      // 35: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38: bipush 0
      // 39: swap
      // 3a: aastore
      // 3b: ldc2_w -2411084714300427040
      // 3e: lload 5
      // 40: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: iload 1
      // 46: bipush 1
      // 47: if_icmpge 6e
      // 4a: goto 58
      // 4d: ldc2_w -2410565182065138782
      // 50: lload 5
      // 52: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: new java/lang/IllegalArgumentException
      // 5b: dup
      // 5c: iload 1
      // 5d: pop
      // 5e: aconst_null
      // 5f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 62: athrow
      // 63: ldc2_w -2410565182065138782
      // 66: lload 5
      // 68: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 2
      // 6f: aconst_null
      // 70: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 73: pop
      // 74: aload 3
      // 75: aconst_null
      // 76: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 79: pop
      // 7a: aload 4
      // 7c: aconst_null
      // 7d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 80: pop
      // 81: aload 0
      // 82: new a/BP
      // 85: dup
      // 86: aload 0
      // 87: lload 9
      // 89: iload 1
      // 8a: aload 2
      // 8b: aload 3
      // 8c: aload 4
      // 8e: invokespecial a/BP.<init> (La/CJj;JILjava/util/function/Supplier;La/zI;La/j;)V
      // 91: bipush 1
      // 92: anewarray 4
      // 95: dup_x1
      // 96: swap
      // 97: bipush 0
      // 98: swap
      // 99: aastore
      // 9a: ldc2_w -2410884592286021320
      // 9d: lload 5
      // 9f: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)La/BF; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: checkcast a/BP
      // a7: areturn
      // try (18 -> 37): 38 java/lang/IllegalArgumentException
      // try (21 -> 49): 49 java/lang/IllegalArgumentException
   }

   public <T> Bu<T> N(int param1, Supplier<T> param2, zI<T> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJj.a J
      // 03: ldc2_w 13506980189094
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 45168216086977
      // 0f: lxor
      // 10: lstore 6
      // 12: dup2
      // 13: ldc2_w 82033114086067
      // 16: lxor
      // 17: lstore 8
      // 19: pop2
      // 1a: ldc2_w 619007332190962305
      // 1d: lload 4
      // 1f: invokedynamic ª (JJ)Ljava/lang/String; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 0
      // 25: lload 6
      // 27: bipush 1
      // 28: anewarray 4
      // 2b: dup_x2
      // 2c: dup_x2
      // 2d: pop
      // 2e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31: bipush 0
      // 32: swap
      // 33: aastore
      // 34: ldc2_w 618440459719369471
      // 37: lload 4
      // 39: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: astore 10
      // 40: iload 1
      // 41: aload 10
      // 43: ifnull 67
      // 46: bipush 1
      // 47: if_icmplt 78
      // 4a: goto 58
      // 4d: ldc2_w 618344265330193853
      // 50: lload 4
      // 52: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: iload 1
      // 59: goto 67
      // 5c: ldc2_w 618344265330193853
      // 5f: lload 4
      // 61: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: sipush 23486
      // 6a: ldc2_w 6786127466232369976
      // 6d: lload 4
      // 6f: lxor
      // 70: invokedynamic o (IJ)I bsm=a/CJj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: if_icmple 8e
      // 78: new java/lang/IllegalArgumentException
      // 7b: dup
      // 7c: iload 1
      // 7d: pop
      // 7e: aconst_null
      // 7f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 82: athrow
      // 83: ldc2_w 618344265330193853
      // 86: lload 4
      // 88: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: aload 2
      // 8f: aconst_null
      // 90: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 93: pop
      // 94: aload 3
      // 95: aconst_null
      // 96: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 99: pop
      // 9a: aload 0
      // 9b: new a/Bu
      // 9e: dup
      // 9f: aload 0
      // a0: iload 1
      // a1: lload 8
      // a3: aload 2
      // a4: aload 3
      // a5: invokespecial a/Bu.<init> (La/CJj;IJLjava/util/function/Supplier;La/zI;)V
      // a8: bipush 1
      // a9: anewarray 4
      // ac: dup_x1
      // ad: swap
      // ae: bipush 0
      // af: swap
      // b0: aastore
      // b1: ldc2_w 618662571710783271
      // b4: lload 4
      // b6: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)La/BF; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: checkcast a/Bu
      // be: areturn
      // try (32 -> 37): 38 java/lang/IllegalArgumentException
      // try (35 -> 43): 44 java/lang/IllegalArgumentException
      // try (48 -> 61): 61 java/lang/IllegalArgumentException
   }

   public int C() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJj.a J
      // 003: ldc2_w 45776253931904
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 848606083357
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 67038472087150
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 90855423586432
      // 01a: lxor
      // 01b: lstore 7
      // 01d: pop2
      // 01e: ldc2_w 5382085268956348583
      // 021: lload 1
      // 022: invokedynamic ª (JJ)Ljava/lang/String; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: astore 9
      // 029: aload 0
      // 02a: aload 9
      // 02c: ifnull 067
      // 02f: lload 3
      // 030: bipush 1
      // 031: anewarray 4
      // 034: dup_x2
      // 035: dup_x2
      // 036: pop
      // 037: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03a: bipush 0
      // 03b: swap
      // 03c: aastore
      // 03d: ldc2_w 5382058146797625492
      // 040: lload 1
      // 041: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: aload 0
      // 047: getfield a/CJj.Y Z
      // 04a: ifeq 066
      // 04d: goto 05a
      // 050: ldc2_w 5382620963609032603
      // 053: lload 1
      // 054: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: bipush 0
      // 05b: ireturn
      // 05c: ldc2_w 5382620963609032603
      // 05f: lload 1
      // 060: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 0
      // 067: getfield a/CJj.m J
      // 06a: lstore 10
      // 06c: bipush 0
      // 06d: istore 12
      // 06f: aconst_null
      // 070: astore 13
      // 072: getstatic a/CJj.f J
      // 075: lstore 14
      // 077: bipush 0
      // 078: istore 16
      // 07a: iload 16
      // 07c: aload 0
      // 07d: getfield a/CJj.o Ljava/util/List;
      // 080: invokeinterface java/util/List.size ()I 1
      // 085: if_icmpge 0f8
      // 088: aload 0
      // 089: getfield a/CJj.o Ljava/util/List;
      // 08c: iload 16
      // 08e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 093: checkcast a/BF
      // 096: lload 5
      // 098: bipush 1
      // 099: anewarray 4
      // 09c: dup_x2
      // 09d: dup_x2
      // 09e: pop
      // 09f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a2: bipush 0
      // 0a3: swap
      // 0a4: aastore
      // 0a5: ldc2_w 5381864096340042180
      // 0a8: lload 1
      // 0a9: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: lstore 17
      // 0b0: aload 9
      // 0b2: ifnull 124
      // 0b5: aload 9
      // 0b7: ifnull 0f3
      // 0ba: goto 0c7
      // 0bd: ldc2_w 5382620963609032603
      // 0c0: lload 1
      // 0c1: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: lload 17
      // 0c9: lload 14
      // 0cb: lcmp
      // 0cc: ifge 0f0
      // 0cf: goto 0dc
      // 0d2: ldc2_w 5382620963609032603
      // 0d5: lload 1
      // 0d6: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: lload 17
      // 0de: lstore 14
      // 0e0: aload 0
      // 0e1: getfield a/CJj.o Ljava/util/List;
      // 0e4: iload 16
      // 0e6: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0eb: checkcast a/BF
      // 0ee: astore 13
      // 0f0: iinc 16 1
      // 0f3: aload 9
      // 0f5: ifnonnull 07a
      // 0f8: aload 13
      // 0fa: ifnull 124
      // 0fd: lload 14
      // 0ff: lload 10
      // 101: lcmp
      // 102: aload 9
      // 104: ifnull 14e
      // 107: goto 114
      // 10a: ldc2_w 5382620963609032603
      // 10d: lload 1
      // 10e: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: iflt 127
      // 117: goto 124
      // 11a: ldc2_w 5382620963609032603
      // 11d: lload 1
      // 11e: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: iload 12
      // 126: ireturn
      // 127: ldc2_w 5382759414422942370
      // 12a: lload 1
      // 12b: invokedynamic Ú (JJ)[I bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aload 13
      // 132: lload 7
      // 134: bipush 1
      // 135: anewarray 4
      // 138: dup_x2
      // 139: dup_x2
      // 13a: pop
      // 13b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13e: bipush 0
      // 13f: swap
      // 140: aastore
      // 141: ldc2_w 5382804576486768815
      // 144: lload 1
      // 145: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)La/C0Z; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: invokevirtual a/C0Z.ordinal ()I
      // 14d: iaload
      // 14e: tableswitch 26 1 3 46 53 57
      // 168: new java/lang/MatchException
      // 16b: dup
      // 16c: aconst_null
      // 16d: aconst_null
      // 16e: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 171: athrow
      // 172: ldc2_w 5382620963609032603
      // 175: lload 1
      // 176: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: iinc 12 1
      // 17f: bipush 1
      // 180: goto 188
      // 183: bipush 1
      // 184: goto 188
      // 187: bipush 0
      // 188: istore 16
      // 18a: iload 16
      // 18c: aload 9
      // 18e: ifnull 1a3
      // 191: ifne 1a4
      // 194: goto 1a1
      // 197: ldc2_w 5382620963609032603
      // 19a: lload 1
      // 19b: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: iload 12
      // 1a3: ireturn
      // 1a4: goto 06f
      // try (22 -> 41): 42 java/lang/IllegalArgumentException
      // try (25 -> 48): 48 java/lang/IllegalArgumentException
      // try (87 -> 91): 92 java/lang/IllegalArgumentException
      // try (89 -> 100): 101 java/lang/IllegalArgumentException
      // try (116 -> 123): 124 java/lang/IllegalArgumentException
      // try (118 -> 129): 130 java/lang/IllegalArgumentException
      // try (155 -> 162): 162 java/lang/IllegalArgumentException
      // try (173 -> 177): 178 java/lang/IllegalArgumentException
   }

   public void j() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJj.a J
      // 03: ldc2_w 19428445769808
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 62448826333389
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 39275956209567
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w 5431686400678330743
      // 1a: lload 1
      // 1b: invokedynamic ª (JJ)Ljava/lang/String; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 7
      // 22: aload 0
      // 23: aload 7
      // 25: ifnull 5f
      // 28: lload 3
      // 29: bipush 1
      // 2a: anewarray 4
      // 2d: dup_x2
      // 2e: dup_x2
      // 2f: pop
      // 30: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33: bipush 0
      // 34: swap
      // 35: aastore
      // 36: ldc2_w 5431571322547183940
      // 39: lload 1
      // 3a: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: aload 0
      // 40: getfield a/CJj.Y Z
      // 43: ifeq 5e
      // 46: goto 53
      // 49: ldc2_w 5432134130768655947
      // 4c: lload 1
      // 4d: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: return
      // 54: ldc2_w 5432134130768655947
      // 57: lload 1
      // 58: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 0
      // 5f: sipush 17508
      // 62: ldc2_w 966158758237474581
      // 65: lload 1
      // 66: lxor
      // 67: invokedynamic o (IJ)I bsm=a/CJj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: putfield a/CJj.Y Z
      // 6f: aconst_null
      // 70: astore 8
      // 72: bipush 0
      // 73: istore 9
      // 75: iload 9
      // 77: aload 0
      // 78: getfield a/CJj.o Ljava/util/List;
      // 7b: invokeinterface java/util/List.size ()I 1
      // 80: if_icmpge cd
      // 83: aload 0
      // 84: getfield a/CJj.o Ljava/util/List;
      // 87: iload 9
      // 89: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 8e: checkcast a/BF
      // 91: lload 5
      // 93: bipush 1
      // 94: anewarray 4
      // 97: dup_x2
      // 98: dup_x2
      // 99: pop
      // 9a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9d: bipush 0
      // 9e: swap
      // 9f: aastore
      // a0: ldc2_w 5431413597125335086
      // a3: lload 1
      // a4: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: aload 7
      // ab: ifnull e7
      // ae: goto c5
      // b1: astore 10
      // b3: aload 8
      // b5: aload 10
      // b7: ldc2_w 5431737456610316132
      // ba: lload 1
      // bb: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: checkcast java/lang/RuntimeException
      // c3: astore 8
      // c5: iinc 9 1
      // c8: aload 7
      // ca: ifnonnull 75
      // cd: aload 8
      // cf: aload 7
      // d1: ifnull e6
      // d4: ifnull e7
      // d7: goto e4
      // da: ldc2_w 5432134130768655947
      // dd: lload 1
      // de: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: athrow
      // e4: aload 8
      // e6: athrow
      // e7: return
      // try (21 -> 43): 43 java/lang/RuntimeException
      // try (18 -> 37): 38 java/lang/RuntimeException
      // try (63 -> 83): 84 java/lang/RuntimeException
      // try (95 -> 99): 100 java/lang/RuntimeException
   }

   public boolean a() {
      return this.Y;
   }

   long m(Object[] param1) {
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
      // 0c: getstatic a/CJj.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 8219713751922620420
      // 15: lload 2
      // 16: invokedynamic ª (JJ)Ljava/lang/String; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: getstatic a/CJj.g Z
      // 20: aload 4
      // 22: ifnull 5b
      // 25: ifne 70
      // 28: goto 35
      // 2b: ldc2_w 8219528011146366776
      // 2e: lload 2
      // 2f: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: aload 4
      // 38: ifnull 71
      // 3b: goto 48
      // 3e: ldc2_w 8219528011146366776
      // 41: lload 2
      // 42: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getfield a/CJj.L Ljava/lang/Object;
      // 4b: invokestatic java/lang/Thread.holdsLock (Ljava/lang/Object;)Z
      // 4e: goto 5b
      // 51: ldc2_w 8219528011146366776
      // 54: lload 2
      // 55: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: ifne 70
      // 5e: new java/lang/AssertionError
      // 61: dup
      // 62: invokespecial java/lang/AssertionError.<init> ()V
      // 65: athrow
      // 66: ldc2_w 8219528011146366776
      // 69: lload 2
      // 6a: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: dup
      // 72: getfield a/CJj.C J
      // 75: dup2_x1
      // 76: lconst_1
      // 77: ladd
      // 78: putfield a/CJj.C J
      // 7b: lreturn
      // try (16 -> 20): 21 java/lang/IllegalArgumentException
      // try (19 -> 28): 29 java/lang/IllegalArgumentException
      // try (25 -> 35): 36 java/lang/IllegalArgumentException
      // try (40 -> 45): 45 java/lang/IllegalArgumentException
   }

   void n(Object[] param1) {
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
      // 0c: getstatic a/CJj.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -3285823234490361744
      // 15: lload 2
      // 16: invokedynamic ª (JJ)Ljava/lang/String; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: getstatic a/CJj.g Z
      // 20: aload 4
      // 22: ifnull 5b
      // 25: ifne 70
      // 28: goto 35
      // 2b: ldc2_w -3286077297433039028
      // 2e: lload 2
      // 2f: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: aload 4
      // 38: ifnull 71
      // 3b: goto 48
      // 3e: ldc2_w -3286077297433039028
      // 41: lload 2
      // 42: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getfield a/CJj.L Ljava/lang/Object;
      // 4b: invokestatic java/lang/Thread.holdsLock (Ljava/lang/Object;)Z
      // 4e: goto 5b
      // 51: ldc2_w -3286077297433039028
      // 54: lload 2
      // 55: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: ifne 70
      // 5e: new java/lang/AssertionError
      // 61: dup
      // 62: invokespecial java/lang/AssertionError.<init> ()V
      // 65: athrow
      // 66: ldc2_w -3286077297433039028
      // 69: lload 2
      // 6a: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CJj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: aload 0
      // 72: getfield a/CJj.C J
      // 75: putfield a/CJj.m J
      // 78: return
      // try (16 -> 20): 21 java/lang/IllegalArgumentException
      // try (19 -> 28): 29 java/lang/IllegalArgumentException
      // try (25 -> 35): 36 java/lang/IllegalArgumentException
      // try (40 -> 45): 45 java/lang/IllegalArgumentException
   }

   static Object t(Object[] var0) {
      return Objects.requireNonNull(var0[0], (String)null);
   }

   private BF E(Object[] var1) {
      BF var2 = (BF)var1[0];
      this.o.add(var2);
      return var2;
   }

   private void D(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 45505527183820L;

      try {
         b<"B">(this, new Object[]{var4}, 748091184509608005L, var2);
         if (this.Y) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalArgumentException var6) {
         throw b<"ª">(var6, 748653726443108170L, var2);
      }
   }

   private void z(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      b<"B">(this.O, -1685581223951817503L, var2);
   }

   static {
      b();
      long var16 = a ^ 74695146003282L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var20 = var18.doFinal("èÎÙ=\u0016#zì".getBytes("ISO-8859-1"));
      String var28 = a(var20).intern();
      int var10001 = -1;
      b = var28;
      e = new HashMap(13);
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[2];
      int var8 = 0;
      String var9 = "G¢\u009b\u0099#>Ï\u009d¸$âÅ?Æ]]";
      int var10 = "G¢\u009b\u0099#>Ï\u009d¸$âÅ?Æ]]".length();
      byte var7 = 0;

      do {
         var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         var10001 = var8++;
         long var13 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte[] var15 = var5.doFinal(
            new byte[]{
               (byte)(var13 >>> 56),
               (byte)(var13 >>> 48),
               (byte)(var13 >>> 40),
               (byte)(var13 >>> 32),
               (byte)(var13 >>> 24),
               (byte)(var13 >>> 16),
               (byte)(var13 >>> 8),
               (byte)var13
            }
         );
         long var10004 = (var15[0] & 255L) << 56
            | (var15[1] & 255L) << 48
            | (var15[2] & 255L) << 40
            | (var15[3] & 255L) << 32
            | (var15[4] & 255L) << 24
            | (var15[5] & 255L) << 16
            | (var15[6] & 255L) << 8
            | var15[7] & 255L;
         byte var33 = -1;
         var11[var10001] = var10004;
      } while (var7 < var10);

      c = var11;
      d = new ConcurrentHashMap();
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -5245219346753373813L;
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
      long var31 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var27 = -1;
      f = var31;

      label36: {
         try {
            if (!CJj.class.desiredAssertionStatus()) {
               var24 = true;
               break label36;
            }
         } catch (IllegalArgumentException var21) {
            throw a(var21);
         }

         var24 = false;
      }

      g = var24;
   }

   private static RuntimeException a(RuntimeException var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
         throw new RuntimeException("a/CJj", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/CJj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 10;
         case 1 -> 21;
         case 2 -> 35;
         case 3 -> 61;
         case 4 -> 0;
         case 5 -> 53;
         case 6 -> 59;
         case 7 -> 13;
         case 8 -> 56;
         case 9 -> 3;
         case 10 -> 30;
         case 11 -> 24;
         case 12 -> 15;
         case 13 -> 36;
         case 14 -> 47;
         case 15 -> 51;
         case 16 -> 17;
         case 17 -> 5;
         case 18 -> 38;
         case 19 -> 12;
         case 20 -> 19;
         case 21 -> 31;
         case 22 -> 34;
         case 23 -> 14;
         case 24 -> 45;
         case 25 -> 8;
         case 26 -> 26;
         case 27 -> 42;
         case 28 -> 44;
         case 29 -> 6;
         case 30 -> 58;
         case 31 -> 54;
         case 32 -> 55;
         case 33 -> 1;
         case 34 -> 63;
         case 35 -> 16;
         case 36 -> 33;
         case 37 -> 9;
         case 38 -> 28;
         case 39 -> 23;
         case 40 -> 49;
         case 41 -> 32;
         case 42 -> 40;
         case 43 -> 62;
         case 44 -> 29;
         case 45 -> 48;
         case 46 -> 25;
         case 47 -> 60;
         case 48 -> 18;
         case 49 -> 7;
         case 50 -> 52;
         case 51 -> 11;
         case 52 -> 2;
         case 53 -> 41;
         case 54 -> 43;
         case 55 -> 27;
         case 56 -> 4;
         case 57 -> 39;
         case 58 -> 20;
         case 59 -> 22;
         case 60 -> 37;
         case 61 -> 50;
         case 62 -> 57;
         default -> 46;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      h[0] = "uOo\u0005";
      h[1] = void.class;
      i[1] = "java/lang/Void";
      h[2] = "%6^TA";
      h[3] = "HR1\u001d} C] R\u00019LG.\u00116\tZP\"\f'%M]";
      h[4] = "\u000f>\u0014x";
      h[5] = ";~\bg\u0002d0q\u0019(\u007f|#v\u0010a";
      h[6] = "6hs'\u0005dCHx(\u0014+\"Fs#\u0010qV";
      h[7] = "d\r\u007fZ\u001c\u001e\u0011-tU\rQp#\u007f^\t\u000b\u0004";
      h[8] = "2bJ\u001d\u0001KGBA\u0012\u0010\u0004&LJ\u0019\u0014^R";
      h[9] = "mG\b\u001c";
      h[10] = "\u0016\u0000\u0003|AI\u001d\u000f\u00123;M\u000e\u000e\u0002|\rI\u0019";
      h[11] = "\u0006\u0007%19\\s'.>(\u0013\u0012)%5,If";
      h[12] = "\u0003Ae\t";
      h[13] = "\u0002Y";
      h[14] = "\u0017-k[\u0001\nb\r`T\u0010E\u0003\u0003k_\u0014\u001fw";
      h[15] = "Bnsnu";
      h[16] = "uh^\u000f;\u0004\u0000HU\u0000*KaF^\u000b.\u0011\u0015";
      h[17] = long.class;
      i[17] = "java/lang/Long";
      h[18] = "@\u000bF5\u0019)K\u0004Wzx'@\u000fS ";
      h[19] = "#\u001e2Ma>y[wK[g\u0019\u001ctG*?uVp\u00112\u000e#\u001d Yjbi\u0019vA[";
      h[20] = "YXc]%\n\u0003\u001d&[\u001fvc\nz\u0003dU\u000e\u0004/Dg:Z^`@eB\r\u001f\"\u0000\u001f";
      h[21] = "Xew+=\u0011\u000brk<^\u0010h;'!'\u0017\u00110w.!";
      h[22] = "2\u000e\u0004a\u001eksY\u0001&ur\tUXb\u000eed[\r%\r\n`P\f2\u0014p8NE8u";
      h[23] = "Sv\bV\u001a\b\t3MP ui$\u0011\b[W\u0004*DOX8R\u007fM\u000bKY\u0013(HL ";
      h[24] = "l)?:Q'-~:}:(Wrc9A):|6~BF=dgfW+-c83:";
      h[25] = "/;V\u0000C+nlSG(\u0012\u0014`\n\u0003S%yn_DPJ-4\u0010@R2zuR\u0000(";
      h[26] = "7QG:\ruj\u0004Y\u0005\u000fD4UX}\u001a<c\u0014\u001a=`";
      h[27] = "?.=E\u001fCekxC%\u0001\u0005|$\u001b^\u001chrq\\]s<(>X_\u000bki|\u0018%";
      h[28] = "\u0012BhF4=S\u0015m\u0001_\u0019)H2\u0014#`QB,\u0000/\\";
      h[29] = "4\u0010_\u0011\u0012\u00155\u0011AWr\u0006\n\u001f\u001dT\u001f\u00121\u0019G_K|5\u001f\u0019\u0002\u001cG3E\u0012VrC5\u001bO\u0001IEo\u0010\u001bo";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, CJj.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1313440377286637L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1313440377286637L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1313440377286637L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 227 && var8 != 218 && var8 != 210) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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
         throw new RuntimeException("a/CJj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
