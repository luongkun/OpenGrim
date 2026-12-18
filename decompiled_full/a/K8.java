package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.Collections;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Predicate;
import java.util.function.Supplier;

public interface K8 {
   long k = odd.Gm(MethodHandles.lookup().lookupClass());
   Object[] ab = new Object[7];
   String[] bb = new String[7];

   void f(C0E var1);

   default C0E Z() {
      return new C0E();
   }

   default Instant a(C0E param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/K8.k J
      // 03: ldc2_w 1741494141452
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -6489942393090259212
      // 0b: lload 3
      // 0c: invokedynamic l (JJ)Ljava/lang/String; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: aload 2
      // 13: aconst_null
      // 14: invokestatic a/kd.q (La/C0E;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 17: astore 6
      // 19: astore 5
      // 1b: aload 6
      // 1d: aload 5
      // 1f: ifnonnull 34
      // 22: ifnull 4c
      // 25: goto 32
      // 28: ldc2_w -6489714306317156824
      // 2b: lload 3
      // 2c: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 6
      // 34: aload 5
      // 36: ifnonnull 5a
      // 39: invokevirtual java/lang/String.isBlank ()Z
      // 3c: ifeq 58
      // 3f: goto 4c
      // 42: ldc2_w -6489714306317156824
      // 45: lload 3
      // 46: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aconst_null
      // 4d: areturn
      // 4e: ldc2_w -6489714306317156824
      // 51: lload 3
      // 52: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 6
      // 5a: invokestatic java/time/Instant.parse (Ljava/lang/CharSequence;)Ljava/time/Instant;
      // 5d: areturn
      // 5e: astore 7
      // 60: aconst_null
      // 61: areturn
      // try (25 -> 34): 34 java/time/format/DateTimeParseException
      // try (23 -> 27): 28 java/time/format/DateTimeParseException
      // try (13 -> 17): 18 java/time/format/DateTimeParseException
      // try (38 -> 40): 41 java/time/format/DateTimeParseException
   }

   default List<String> A(C0E param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/K8.k J
      // 03: ldc2_w 123971327877624
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -8783313868910926592
      // 0b: lload 3
      // 0c: invokedynamic l (JJ)Ljava/lang/String; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: aload 2
      // 13: invokestatic a/kd.v (La/C0E;Ljava/lang/String;)La/CJQ;
      // 16: astore 6
      // 18: astore 5
      // 1a: aload 6
      // 1c: aload 5
      // 1e: ifnonnull 33
      // 21: ifnull 4b
      // 24: goto 31
      // 27: ldc2_w -8783261250040111652
      // 2a: lload 3
      // 2b: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 6
      // 33: aload 5
      // 35: ifnonnull 59
      // 38: invokevirtual a/CJQ.G ()Z
      // 3b: ifne 57
      // 3e: goto 4b
      // 41: ldc2_w -8783261250040111652
      // 44: lload 3
      // 45: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aconst_null
      // 4c: areturn
      // 4d: ldc2_w -8783261250040111652
      // 50: lload 3
      // 51: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 6
      // 59: invokevirtual a/CJQ.n ()La/CJG;
      // 5c: astore 7
      // 5e: new java/util/ArrayList
      // 61: dup
      // 62: aload 7
      // 64: invokevirtual a/CJG.G ()I
      // 67: invokespecial java/util/ArrayList.<init> (I)V
      // 6a: astore 8
      // 6c: aload 7
      // 6e: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 71: astore 9
      // 73: aload 9
      // 75: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 7a: ifeq de
      // 7d: aload 9
      // 7f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 84: checkcast a/CJQ
      // 87: astore 10
      // 89: aload 10
      // 8b: aload 5
      // 8d: ifnonnull a2
      // 90: ifnull 73
      // 93: goto a0
      // 96: ldc2_w -8783261250040111652
      // 99: lload 3
      // 9a: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: aload 10
      // a2: invokevirtual a/CJQ.k ()Z
      // a5: aload 5
      // a7: ifnonnull d8
      // aa: ifeq cc
      // ad: goto ba
      // b0: ldc2_w -8783261250040111652
      // b3: lload 3
      // b4: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: aload 5
      // bc: ifnull 73
      // bf: goto cc
      // c2: ldc2_w -8783261250040111652
      // c5: lload 3
      // c6: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: aload 8
      // ce: aload 10
      // d0: invokevirtual a/CJQ.s ()Ljava/lang/String;
      // d3: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // d8: pop
      // d9: aload 5
      // db: ifnull 73
      // de: aload 8
      // e0: areturn
      // try (12 -> 16): 17 java/time/format/DateTimeParseException
      // try (22 -> 26): 27 java/time/format/DateTimeParseException
      // try (24 -> 33): 33 java/time/format/DateTimeParseException
      // try (56 -> 60): 61 java/time/format/DateTimeParseException
      // try (66 -> 70): 71 java/time/format/DateTimeParseException
      // try (69 -> 77): 78 java/time/format/DateTimeParseException
   }

   default List<int[]> l(C0E param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/K8.k J
      // 003: ldc2_w 116217914450734
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -8877298685164558378
      // 00b: lload 3
      // 00c: invokedynamic l (JJ)Ljava/lang/String; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 1
      // 012: aload 2
      // 013: invokestatic a/kd.v (La/C0E;Ljava/lang/String;)La/CJQ;
      // 016: astore 6
      // 018: astore 5
      // 01a: aload 6
      // 01c: aload 5
      // 01e: ifnonnull 033
      // 021: ifnull 04b
      // 024: goto 031
      // 027: ldc2_w -8877281929308414198
      // 02a: lload 3
      // 02b: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: athrow
      // 031: aload 6
      // 033: aload 5
      // 035: ifnonnull 059
      // 038: invokevirtual a/CJQ.G ()Z
      // 03b: ifne 057
      // 03e: goto 04b
      // 041: ldc2_w -8877281929308414198
      // 044: lload 3
      // 045: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aconst_null
      // 04c: areturn
      // 04d: ldc2_w -8877281929308414198
      // 050: lload 3
      // 051: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 6
      // 059: invokevirtual a/CJQ.n ()La/CJG;
      // 05c: astore 7
      // 05e: new java/util/ArrayList
      // 061: dup
      // 062: aload 7
      // 064: invokevirtual a/CJG.G ()I
      // 067: invokespecial java/util/ArrayList.<init> (I)V
      // 06a: astore 8
      // 06c: aload 7
      // 06e: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 071: astore 9
      // 073: aload 9
      // 075: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 07a: ifeq 164
      // 07d: aload 9
      // 07f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 084: checkcast a/CJQ
      // 087: astore 10
      // 089: aload 10
      // 08b: aload 5
      // 08d: ifnonnull 095
      // 090: ifnull 073
      // 093: aload 10
      // 095: aload 5
      // 097: ifnonnull 0af
      // 09a: invokevirtual a/CJQ.k ()Z
      // 09d: ifne 073
      // 0a0: goto 0ad
      // 0a3: ldc2_w -8877281929308414198
      // 0a6: lload 3
      // 0a7: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aload 10
      // 0af: aload 5
      // 0b1: ifnonnull 0db
      // 0b4: invokevirtual a/CJQ.G ()Z
      // 0b7: ifne 0d9
      // 0ba: goto 0c7
      // 0bd: ldc2_w -8877281929308414198
      // 0c0: lload 3
      // 0c1: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 5
      // 0c9: ifnull 073
      // 0cc: goto 0d9
      // 0cf: ldc2_w -8877281929308414198
      // 0d2: lload 3
      // 0d3: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 10
      // 0db: invokevirtual a/CJQ.n ()La/CJG;
      // 0de: astore 11
      // 0e0: aload 11
      // 0e2: invokevirtual a/CJG.G ()I
      // 0e5: newarray 10
      // 0e7: astore 12
      // 0e9: bipush 0
      // 0ea: istore 13
      // 0ec: iload 13
      // 0ee: aload 11
      // 0f0: invokevirtual a/CJG.G ()I
      // 0f3: if_icmpge 155
      // 0f6: aload 11
      // 0f8: iload 13
      // 0fa: invokevirtual a/CJG.F (I)La/CJQ;
      // 0fd: aload 5
      // 0ff: ifnonnull 08b
      // 102: astore 14
      // 104: aload 12
      // 106: iload 13
      // 108: aload 14
      // 10a: aload 5
      // 10c: ifnonnull 121
      // 10f: ifnull 139
      // 112: goto 11f
      // 115: ldc2_w -8877281929308414198
      // 118: lload 3
      // 119: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 14
      // 121: aload 5
      // 123: ifnonnull 149
      // 126: invokevirtual a/CJQ.k ()Z
      // 129: ifeq 147
      // 12c: goto 139
      // 12f: ldc2_w -8877281929308414198
      // 132: lload 3
      // 133: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: bipush 0
      // 13a: goto 14c
      // 13d: ldc2_w -8877281929308414198
      // 140: lload 3
      // 141: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: aload 14
      // 149: invokevirtual a/CJQ.Q ()I
      // 14c: iastore
      // 14d: aload 5
      // 14f: iinc 13 1
      // 152: ifnull 0ec
      // 155: aload 8
      // 157: aload 12
      // 159: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 15e: pop
      // 15f: aload 5
      // 161: ifnull 073
      // 164: aload 8
      // 166: areturn
      // try (12 -> 16): 17 java/time/format/DateTimeParseException
      // try (22 -> 26): 27 java/time/format/DateTimeParseException
      // try (24 -> 33): 33 java/time/format/DateTimeParseException
      // try (61 -> 65): 66 java/time/format/DateTimeParseException
      // try (71 -> 75): 76 java/time/format/DateTimeParseException
      // try (73 -> 82): 83 java/time/format/DateTimeParseException
      // try (106 -> 112): 113 java/time/format/DateTimeParseException
      // try (118 -> 122): 123 java/time/format/DateTimeParseException
      // try (120 -> 129): 129 java/time/format/DateTimeParseException
   }

   default <T extends K8> T k(C0E param1, String param2, Supplier<T> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/K8.k J
      // 03: ldc2_w 27822527937726
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -7251623195925776314
      // 0c: lload 4
      // 0e: invokedynamic l (JJ)Ljava/lang/String; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 1
      // 14: aload 2
      // 15: invokestatic a/kd.v (La/C0E;Ljava/lang/String;)La/CJQ;
      // 18: astore 7
      // 1a: astore 6
      // 1c: aload 7
      // 1e: aload 6
      // 20: ifnonnull 36
      // 23: ifnull 4f
      // 26: goto 34
      // 29: ldc2_w -7251358485429436262
      // 2c: lload 4
      // 2e: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 7
      // 36: aload 6
      // 38: ifnonnull 62
      // 3b: invokevirtual a/CJQ.p ()Z
      // 3e: ifne 5c
      // 41: goto 4f
      // 44: ldc2_w -7251358485429436262
      // 47: lload 4
      // 49: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aconst_null
      // 50: areturn
      // 51: ldc2_w -7251358485429436262
      // 54: lload 4
      // 56: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 3
      // 5d: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 62: checkcast a/K8
      // 65: astore 8
      // 67: aload 8
      // 69: aload 7
      // 6b: invokevirtual a/CJQ.e ()La/C0E;
      // 6e: invokeinterface a/K8.f (La/C0E;)V 2
      // 73: aload 8
      // 75: areturn
      // try (12 -> 16): 17 java/time/format/DateTimeParseException
      // try (22 -> 26): 27 java/time/format/DateTimeParseException
      // try (24 -> 33): 33 java/time/format/DateTimeParseException
   }

   default <T extends K8> List<T> l(C0E param1, String param2, Supplier<T> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/K8.k J
      // 003: ldc2_w 106331693635543
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -5749840087975505105
      // 00c: lload 4
      // 00e: invokedynamic l (JJ)Ljava/lang/String; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 1
      // 014: aload 2
      // 015: invokestatic a/kd.v (La/C0E;Ljava/lang/String;)La/CJQ;
      // 018: astore 7
      // 01a: astore 6
      // 01c: aload 7
      // 01e: aload 6
      // 020: ifnonnull 036
      // 023: ifnull 04f
      // 026: goto 034
      // 029: ldc2_w -5749823383088796685
      // 02c: lload 4
      // 02e: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: athrow
      // 034: aload 7
      // 036: aload 6
      // 038: ifnonnull 05e
      // 03b: invokevirtual a/CJQ.G ()Z
      // 03e: ifne 05c
      // 041: goto 04f
      // 044: ldc2_w -5749823383088796685
      // 047: lload 4
      // 049: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aconst_null
      // 050: areturn
      // 051: ldc2_w -5749823383088796685
      // 054: lload 4
      // 056: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 7
      // 05e: invokevirtual a/CJQ.n ()La/CJG;
      // 061: astore 8
      // 063: new java/util/ArrayList
      // 066: dup
      // 067: aload 8
      // 069: invokevirtual a/CJG.G ()I
      // 06c: invokespecial java/util/ArrayList.<init> (I)V
      // 06f: astore 9
      // 071: aload 8
      // 073: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 076: astore 10
      // 078: aload 10
      // 07a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 07f: ifeq 115
      // 082: aload 10
      // 084: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 089: checkcast a/CJQ
      // 08c: astore 11
      // 08e: aload 11
      // 090: aload 6
      // 092: ifnonnull 0a8
      // 095: ifnull 078
      // 098: goto 0a6
      // 09b: ldc2_w -5749823383088796685
      // 09e: lload 4
      // 0a0: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 11
      // 0a8: aload 6
      // 0aa: ifnonnull 0c3
      // 0ad: invokevirtual a/CJQ.k ()Z
      // 0b0: ifne 078
      // 0b3: goto 0c1
      // 0b6: ldc2_w -5749823383088796685
      // 0b9: lload 4
      // 0bb: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 11
      // 0c3: aload 6
      // 0c5: ifnonnull 0f5
      // 0c8: invokevirtual a/CJQ.p ()Z
      // 0cb: ifne 0ef
      // 0ce: goto 0dc
      // 0d1: ldc2_w -5749823383088796685
      // 0d4: lload 4
      // 0d6: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 6
      // 0de: ifnull 078
      // 0e1: goto 0ef
      // 0e4: ldc2_w -5749823383088796685
      // 0e7: lload 4
      // 0e9: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 3
      // 0f0: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 0f5: checkcast a/K8
      // 0f8: astore 12
      // 0fa: aload 6
      // 0fc: aload 12
      // 0fe: aload 11
      // 100: invokevirtual a/CJQ.e ()La/C0E;
      // 103: invokeinterface a/K8.f (La/C0E;)V 2
      // 108: aload 9
      // 10a: aload 12
      // 10c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 111: pop
      // 112: ifnull 078
      // 115: aload 9
      // 117: areturn
      // try (12 -> 16): 17 java/time/format/DateTimeParseException
      // try (22 -> 26): 27 java/time/format/DateTimeParseException
      // try (24 -> 33): 33 java/time/format/DateTimeParseException
      // try (56 -> 60): 61 java/time/format/DateTimeParseException
      // try (66 -> 70): 71 java/time/format/DateTimeParseException
      // try (76 -> 80): 81 java/time/format/DateTimeParseException
      // try (78 -> 87): 88 java/time/format/DateTimeParseException
   }

   default CJG I(List<? extends K8> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/K8.k J
      // 03: ldc2_w 96520513861114
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5915831718443069698
      // 0b: lload 2
      // 0c: invokedynamic l (JJ)Ljava/lang/String; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: new a/CJG
      // 14: dup
      // 15: invokespecial a/CJG.<init> ()V
      // 18: astore 5
      // 1a: astore 4
      // 1c: aload 1
      // 1d: aload 4
      // 1f: ifnonnull 40
      // 22: ifnonnull 3f
      // 25: goto 32
      // 28: ldc2_w 5915954634922592734
      // 2b: lload 2
      // 2c: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 5
      // 34: areturn
      // 35: ldc2_w 5915954634922592734
      // 38: lload 2
      // 39: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 1
      // 40: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 45: astore 6
      // 47: aload 6
      // 49: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4e: ifeq 80
      // 51: aload 6
      // 53: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 58: checkcast a/K8
      // 5b: astore 7
      // 5d: aload 7
      // 5f: ifnull 7b
      // 62: aload 5
      // 64: aload 7
      // 66: invokeinterface a/K8.Z ()La/C0E; 1
      // 6b: invokevirtual a/CJG.e (La/CJQ;)V
      // 6e: goto 7b
      // 71: ldc2_w 5915954634922592734
      // 74: lload 2
      // 75: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 4
      // 7d: ifnull 47
      // 80: aload 5
      // 82: areturn
      // try (12 -> 16): 17 java/time/format/DateTimeParseException
      // try (15 -> 23): 23 java/time/format/DateTimeParseException
      // try (37 -> 43): 44 java/time/format/DateTimeParseException
   }

   default CJG p(int[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/K8.k J
      // 03: ldc2_w 27939025521356
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7867523820679695924
      // 0b: lload 2
      // 0c: invokedynamic l (JJ)Ljava/lang/String; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: new a/CJG
      // 14: dup
      // 15: invokespecial a/CJG.<init> ()V
      // 18: astore 5
      // 1a: astore 4
      // 1c: aload 1
      // 1d: aload 4
      // 1f: ifnonnull 40
      // 22: ifnonnull 3f
      // 25: goto 32
      // 28: ldc2_w 7867788293879052008
      // 2b: lload 2
      // 2c: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 5
      // 34: areturn
      // 35: ldc2_w 7867788293879052008
      // 38: lload 2
      // 39: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 1
      // 40: astore 6
      // 42: aload 6
      // 44: arraylength
      // 45: istore 7
      // 47: bipush 0
      // 48: istore 8
      // 4a: iload 8
      // 4c: iload 7
      // 4e: if_icmpge 83
      // 51: aload 6
      // 53: iload 8
      // 55: iaload
      // 56: istore 9
      // 58: aload 5
      // 5a: aload 4
      // 5c: ifnonnull 85
      // 5f: new a/C0N
      // 62: dup
      // 63: iload 9
      // 65: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 68: invokespecial a/C0N.<init> (Ljava/lang/Number;)V
      // 6b: invokevirtual a/CJG.e (La/CJQ;)V
      // 6e: aload 4
      // 70: iinc 8 1
      // 73: ifnull 4a
      // 76: goto 83
      // 79: ldc2_w 7867788293879052008
      // 7c: lload 2
      // 7d: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 5
      // 85: areturn
      // try (12 -> 16): 17 java/time/format/DateTimeParseException
      // try (15 -> 23): 23 java/time/format/DateTimeParseException
      // try (41 -> 53): 54 java/time/format/DateTimeParseException
   }

   default CJG D(List<String> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/K8.k J
      // 03: ldc2_w 84428115327851
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2555693165190692973
      // 0b: lload 2
      // 0c: invokedynamic l (JJ)Ljava/lang/String; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: new a/CJG
      // 14: dup
      // 15: invokespecial a/CJG.<init> ()V
      // 18: astore 5
      // 1a: astore 4
      // 1c: aload 1
      // 1d: aload 4
      // 1f: ifnonnull 40
      // 22: ifnonnull 3f
      // 25: goto 32
      // 28: ldc2_w -2555605438221482161
      // 2b: lload 2
      // 2c: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 5
      // 34: areturn
      // 35: ldc2_w -2555605438221482161
      // 38: lload 2
      // 39: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 1
      // 40: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 45: astore 6
      // 47: aload 6
      // 49: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4e: ifeq 82
      // 51: aload 6
      // 53: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 58: checkcast java/lang/String
      // 5b: astore 7
      // 5d: aload 7
      // 5f: ifnull 7d
      // 62: aload 5
      // 64: new a/C0N
      // 67: dup
      // 68: aload 7
      // 6a: invokespecial a/C0N.<init> (Ljava/lang/String;)V
      // 6d: invokevirtual a/CJG.e (La/CJQ;)V
      // 70: goto 7d
      // 73: ldc2_w -2555605438221482161
      // 76: lload 2
      // 77: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aload 4
      // 7f: ifnull 47
      // 82: aload 5
      // 84: areturn
      // try (12 -> 16): 17 java/time/format/DateTimeParseException
      // try (15 -> 23): 23 java/time/format/DateTimeParseException
      // try (37 -> 45): 46 java/time/format/DateTimeParseException
   }

   default CJG l(List<int[]> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/K8.k J
      // 03: ldc2_w 34540058951296
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2782369992190379400
      // 0b: lload 2
      // 0c: invokedynamic l (JJ)Ljava/lang/String; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: new a/CJG
      // 14: dup
      // 15: invokespecial a/CJG.<init> ()V
      // 18: astore 5
      // 1a: astore 4
      // 1c: aload 1
      // 1d: aload 4
      // 1f: ifnonnull 40
      // 22: ifnonnull 3f
      // 25: goto 32
      // 28: ldc2_w -2782105522749078876
      // 2b: lload 2
      // 2c: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 5
      // 34: areturn
      // 35: ldc2_w -2782105522749078876
      // 38: lload 2
      // 39: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 1
      // 40: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 45: astore 6
      // 47: aload 6
      // 49: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4e: ifeq 81
      // 51: aload 6
      // 53: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 58: checkcast [I
      // 5b: astore 7
      // 5d: aload 7
      // 5f: ifnull 7c
      // 62: aload 5
      // 64: aload 0
      // 65: aload 7
      // 67: invokeinterface a/K8.p ([I)La/CJG; 2
      // 6c: invokevirtual a/CJG.e (La/CJQ;)V
      // 6f: goto 7c
      // 72: ldc2_w -2782105522749078876
      // 75: lload 2
      // 76: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 4
      // 7e: ifnull 47
      // 81: aload 5
      // 83: areturn
      // try (12 -> 16): 17 java/time/format/DateTimeParseException
      // try (15 -> 23): 23 java/time/format/DateTimeParseException
      // try (37 -> 44): 45 java/time/format/DateTimeParseException
   }

   default List<String> N(List<String> var1) {
      long var2 = k ^ 89663746542375L;
      String var4 = c<"l">(7837468271849476063L, var2);

      try {
         if (var4 != null) {
            return var1;
         }

         if (var1 == null) {
            return Collections.emptyList();
         }
      } catch (DateTimeParseException var5) {
         throw c<"l">(var5, 7837590607665116931L, var2);
      }

      return var1;
   }

   default <T> List<T> X(List<T> param1, Predicate<T> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/K8.k J
      // 03: ldc2_w 107920568203947
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -2501621546723230125
      // 0b: lload 3
      // 0c: invokedynamic l (JJ)Ljava/lang/String; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 1
      // 14: aload 5
      // 16: ifnonnull 2c
      // 19: ifnonnull 2d
      // 1c: goto 29
      // 1f: ldc2_w -2501603862076225905
      // 22: lload 3
      // 23: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: invokestatic java/util/Collections.emptyList ()Ljava/util/List;
      // 2c: areturn
      // 2d: new java/util/ArrayList
      // 30: dup
      // 31: aload 1
      // 32: invokeinterface java/util/List.size ()I 1
      // 37: invokespecial java/util/ArrayList.<init> (I)V
      // 3a: astore 6
      // 3c: aload 1
      // 3d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 42: astore 7
      // 44: aload 7
      // 46: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4b: ifeq a2
      // 4e: aload 7
      // 50: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 55: astore 8
      // 57: aload 8
      // 59: ifnull 9d
      // 5c: aload 2
      // 5d: aload 8
      // 5f: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 64: aload 5
      // 66: ifnonnull 9c
      // 69: goto 76
      // 6c: ldc2_w -2501603862076225905
      // 6f: lload 3
      // 70: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: ifeq 9d
      // 79: goto 86
      // 7c: ldc2_w -2501603862076225905
      // 7f: lload 3
      // 80: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 6
      // 88: aload 8
      // 8a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 8f: goto 9c
      // 92: ldc2_w -2501603862076225905
      // 95: lload 3
      // 96: invokedynamic l (Ljava/lang/Object;JJ)Ljava/time/format/DateTimeParseException; bsm=a/K8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: pop
      // 9d: aload 5
      // 9f: ifnull 44
      // a2: aload 6
      // a4: areturn
      // try (8 -> 12): 13 java/time/format/DateTimeParseException
      // try (34 -> 41): 42 java/time/format/DateTimeParseException
      // try (36 -> 47): 48 java/time/format/DateTimeParseException
      // try (46 -> 55): 56 java/time/format/DateTimeParseException
   }

   static {
      f();
   }

   private static DateTimeParseException a(DateTimeParseException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (bb[var4] != null) {
         return var4;
      }

      Object var5 = ab[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 55;
         case 2 -> 43;
         case 3 -> 7;
         case 4 -> 23;
         case 5 -> 16;
         case 6 -> 32;
         case 7 -> 8;
         case 8 -> 12;
         case 9 -> 29;
         case 10 -> 22;
         case 11 -> 50;
         case 12 -> 51;
         case 13 -> 1;
         case 14 -> 47;
         case 15 -> 30;
         case 16 -> 57;
         case 17 -> 28;
         case 18 -> 35;
         case 19 -> 21;
         case 20 -> 4;
         case 21 -> 59;
         case 22 -> 3;
         case 23 -> 11;
         case 24 -> 9;
         case 25 -> 2;
         case 26 -> 25;
         case 27 -> 33;
         case 28 -> 46;
         case 29 -> 52;
         case 30 -> 45;
         case 31 -> 42;
         case 32 -> 38;
         case 33 -> 13;
         case 34 -> 20;
         case 35 -> 54;
         case 36 -> 26;
         case 37 -> 27;
         case 38 -> 39;
         case 39 -> 18;
         case 40 -> 19;
         case 41 -> 5;
         case 42 -> 24;
         case 43 -> 34;
         case 44 -> 0;
         case 45 -> 41;
         case 46 -> 48;
         case 47 -> 44;
         case 48 -> 40;
         case 49 -> 53;
         case 50 -> 62;
         case 51 -> 14;
         case 52 -> 63;
         case 53 -> 36;
         case 54 -> 31;
         case 55 -> 61;
         case 56 -> 17;
         case 57 -> 15;
         case 58 -> 60;
         case 59 -> 10;
         case 60 -> 49;
         case 61 -> 6;
         case 62 -> 37;
         default -> 56;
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

      bb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      ab[0] = "\\\u001efF";
      ab[1] = "L=q\u0006gSO1bI/HT1f\u0013gcG(b3 JC\ff\u0015:Bc$d\u00029SO3i";
      ab[2] = "|%\u0019\u001cL";
      ab[3] = "\u0011B^Sg_\u001aMO\u001c\u001aG\tJFU";
      ab[4] = "rvQD_ayy@\u000b>orrDQ";
      ab[5] = "R3$\u0006Xs\b$.\f9fkd2\tR=Wa&\u0017R\r";
      ab[6] = "WT\r\u0019s)I\u001d@uj\u0012\nU\u000e\nx/Y\u0014BE\u0003+\n\u001e\u0003\u000e>xKRLu";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = ab[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(bb[var4], false, K8.class.getClassLoader());
            ab[var4] = var5;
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
      Object var5 = ab[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = bb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            ab[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  ab[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(304850183995549L, 0L);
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
      Object var5 = ab[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = bb[var4];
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
            ab[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(304850183995549L, 0L);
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
                  ab[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(304850183995549L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 253 && var8 != 220 && var8 != 217 && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ab[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ab[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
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
         throw new RuntimeException("a/K8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
