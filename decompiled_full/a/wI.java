package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.LongSupplier;
import org.jspecify.annotations.Nullable;

public class wI {
   private volatile kT t = kT.s();
   private final LongSupplier V;
   private static final long a = odd.Wc(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public wI() {
      this(System::currentTimeMillis);
   }

   public wI(LongSupplier var1) {
      this.V = var1;
   }

   public void O(W8 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wI.a J
      // 03: ldc2_w 135983796074517
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 96329928796742
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 8972570380639
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: new java/util/HashMap
      // 1b: dup
      // 1c: invokespecial java/util/HashMap.<init> ()V
      // 1f: astore 9
      // 21: new java/util/HashMap
      // 24: dup
      // 25: invokespecial java/util/HashMap.<init> ()V
      // 28: astore 10
      // 2a: ldc2_w -4524156568768542515
      // 2d: lload 2
      // 2e: invokedynamic x (JJ)Z bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 1
      // 34: invokevirtual a/W8.j0 ()Ljava/util/List;
      // 37: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 3c: astore 11
      // 3e: istore 8
      // 40: aload 11
      // 42: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 47: ifeq de
      // 4a: aload 11
      // 4c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 51: checkcast a/ad
      // 54: astore 12
      // 56: iload 8
      // 58: ifeq f6
      // 5b: aload 9
      // 5d: aload 12
      // 5f: invokevirtual a/ad.GG ()Ljava/util/UUID;
      // 62: aload 12
      // 64: invokevirtual a/ad.PJ ()La/v;
      // 67: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 6c: pop
      // 6d: aload 12
      // 6f: invokevirtual a/ad.PJ ()La/v;
      // 72: invokevirtual a/v.x ()[I
      // 75: lload 6
      // 77: dup2_x1
      // 78: pop2
      // 79: bipush 2
      // 7a: anewarray 4
      // 7d: dup_x1
      // 7e: swap
      // 7f: bipush 1
      // 80: swap
      // 81: aastore
      // 82: dup_x2
      // 83: dup_x2
      // 84: pop
      // 85: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 88: bipush 0
      // 89: swap
      // 8a: aastore
      // 8b: invokestatic a/wI.u ([Ljava/lang/Object;)Ljava/lang/String;
      // 8e: astore 13
      // 90: aload 13
      // 92: iload 8
      // 94: ifeq d8
      // 97: invokevirtual java/lang/String.isBlank ()Z
      // 9a: ifne d9
      // 9d: goto aa
      // a0: ldc2_w -4524348289161820345
      // a3: lload 2
      // a4: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: aload 10
      // ac: aload 13
      // ae: new a/ow
      // b1: dup
      // b2: aload 12
      // b4: invokevirtual a/ad.GG ()Ljava/util/UUID;
      // b7: aload 12
      // b9: invokevirtual a/ad.tM ()J
      // bc: invokespecial a/ow.<init> (Ljava/util/UUID;J)V
      // bf: lload 4
      // c1: invokedynamic apply (J)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, a/wI.lambda$publish$0 (JLa/ow;La/ow;)La/ow;, (La/ow;La/ow;)La/ow; ]
      // c6: invokeinterface java/util/Map.merge (Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object; 4
      // cb: goto d8
      // ce: ldc2_w -4524348289161820345
      // d1: lload 2
      // d2: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: pop
      // d9: iload 8
      // db: ifne 40
      // de: aload 0
      // df: new a/kT
      // e2: dup
      // e3: aload 9
      // e5: invokestatic java/util/Map.copyOf (Ljava/util/Map;)Ljava/util/Map;
      // e8: aload 10
      // ea: invokestatic java/util/Map.copyOf (Ljava/util/Map;)Ljava/util/Map;
      // ed: invokestatic java/util/concurrent/ConcurrentHashMap.newKeySet ()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
      // f0: invokespecial a/kT.<init> (Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;)V
      // f3: putfield a/wI.t La/kT;
      // f6: return
      // try (68 -> 73): 74 a/Pl
      // try (71 -> 90): 91 a/Pl
   }

   public @Nullable v O(UUID param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/wI.a J
      // 003: ldc2_w 124309259722538
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 3218802533136
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 56
      // 011: lushr
      // 012: l2i
      // 013: istore 5
      // 015: dup2
      // 016: bipush 8
      // 018: lshl
      // 019: bipush 32
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 6
      // 01f: dup2
      // 020: bipush 40
      // 022: lshl
      // 023: bipush 40
      // 025: lushr
      // 026: l2i
      // 027: istore 7
      // 029: pop2
      // 02a: pop2
      // 02b: ldc2_w 7352587566991891870
      // 02e: lload 3
      // 02f: invokedynamic x (JJ)Z bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: aload 0
      // 035: getfield a/wI.t La/kT;
      // 038: astore 9
      // 03a: istore 8
      // 03c: aload 1
      // 03d: iload 8
      // 03f: ifne 06a
      // 042: ifnull 0a3
      // 045: goto 052
      // 048: ldc2_w 7352482159003017336
      // 04b: lload 3
      // 04c: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 9
      // 054: invokevirtual a/kT.i8 ()Ljava/util/Map;
      // 057: aload 1
      // 058: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 05d: goto 06a
      // 060: ldc2_w 7352482159003017336
      // 063: lload 3
      // 064: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: checkcast a/v
      // 06d: astore 10
      // 06f: aload 10
      // 071: iload 8
      // 073: ifne 088
      // 076: ifnull 089
      // 079: goto 086
      // 07c: ldc2_w 7352482159003017336
      // 07f: lload 3
      // 080: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 10
      // 088: areturn
      // 089: aload 9
      // 08b: invokevirtual a/kT.wd ()Ljava/util/Set;
      // 08e: aload 1
      // 08f: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 094: ifeq 0a3
      // 097: aconst_null
      // 098: areturn
      // 099: ldc2_w 7352482159003017336
      // 09c: lload 3
      // 09d: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: iload 5
      // 0a5: i2b
      // 0a6: iload 6
      // 0a8: iload 7
      // 0aa: aload 2
      // 0ab: bipush 4
      // 0ac: anewarray 4
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: bipush 3
      // 0b2: swap
      // 0b3: aastore
      // 0b4: dup_x1
      // 0b5: swap
      // 0b6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b9: bipush 2
      // 0ba: swap
      // 0bb: aastore
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c9: bipush 0
      // 0ca: swap
      // 0cb: aastore
      // 0cc: invokestatic a/wI.D ([Ljava/lang/Object;)Ljava/lang/String;
      // 0cf: astore 10
      // 0d1: aload 10
      // 0d3: iload 8
      // 0d5: ifne 105
      // 0d8: invokevirtual java/lang/String.isBlank ()Z
      // 0db: ifeq 0f9
      // 0de: goto 0eb
      // 0e1: ldc2_w 7352482159003017336
      // 0e4: lload 3
      // 0e5: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aconst_null
      // 0ec: goto 108
      // 0ef: ldc2_w 7352482159003017336
      // 0f2: lload 3
      // 0f3: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 9
      // 0fb: invokevirtual a/kT.iz ()Ljava/util/Map;
      // 0fe: aload 10
      // 100: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 105: checkcast a/ow
      // 108: astore 11
      // 10a: aload 11
      // 10c: iload 8
      // 10e: ifne 14f
      // 111: ifnonnull 14d
      // 114: goto 121
      // 117: ldc2_w 7352482159003017336
      // 11a: lload 3
      // 11b: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: aload 1
      // 122: ifnull 14b
      // 125: goto 132
      // 128: ldc2_w 7352482159003017336
      // 12b: lload 3
      // 12c: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: aload 9
      // 134: invokevirtual a/kT.wd ()Ljava/util/Set;
      // 137: aload 1
      // 138: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 13d: pop
      // 13e: goto 14b
      // 141: ldc2_w 7352482159003017336
      // 144: lload 3
      // 145: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: aconst_null
      // 14c: areturn
      // 14d: aload 11
      // 14f: iload 8
      // 151: ifne 18c
      // 154: invokevirtual a/ow.Ha ()J
      // 157: aload 0
      // 158: getfield a/wI.V Ljava/util/function/LongSupplier;
      // 15b: invokeinterface java/util/function/LongSupplier.getAsLong ()J 1
      // 160: lcmp
      // 161: ifgt 17d
      // 164: goto 171
      // 167: ldc2_w 7352482159003017336
      // 16a: lload 3
      // 16b: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aconst_null
      // 172: areturn
      // 173: ldc2_w 7352482159003017336
      // 176: lload 3
      // 177: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: aload 9
      // 17f: invokevirtual a/kT.i8 ()Ljava/util/Map;
      // 182: aload 11
      // 184: invokevirtual a/ow.wJ ()Ljava/util/UUID;
      // 187: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 18c: checkcast a/v
      // 18f: areturn
      // try (36 -> 40): 41 a/Pl
      // try (39 -> 49): 50 a/Pl
      // try (56 -> 60): 61 a/Pl
      // try (67 -> 74): 74 a/Pl
      // try (110 -> 115): 116 a/Pl
      // try (113 -> 122): 122 a/Pl
      // try (132 -> 136): 137 a/Pl
      // try (135 -> 143): 144 a/Pl
      // try (141 -> 153): 154 a/Pl
      // try (161 -> 169): 170 a/Pl
      // try (163 -> 176): 176 a/Pl
   }

   public void F() {
      this.t = kT.s();
   }

   private static String u(Object[] param0) {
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
      // 04: checkcast [I
      // 07: astore 3
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic a/wI.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -1059479787254658340
      // 1c: lload 1
      // 1d: invokedynamic x (JJ)Z bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 4
      // 24: aload 3
      // 25: iload 4
      // 27: ifne 3b
      // 2a: ifnull 51
      // 2d: goto 3a
      // 30: ldc2_w -1059726619733772486
      // 33: lload 1
      // 34: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 3
      // 3b: iload 4
      // 3d: ifne 61
      // 40: arraylength
      // 41: ifne 60
      // 44: goto 51
      // 47: ldc2_w -1059726619733772486
      // 4a: lload 1
      // 4b: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: ldc ""
      // 53: goto 6d
      // 56: ldc2_w -1059726619733772486
      // 59: lload 1
      // 5a: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 3
      // 61: invokestatic a/cb.p ([I)Ljava/lang/String;
      // 64: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 67: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 6a: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 6d: areturn
      // try (21 -> 25): 26 a/Pl
      // try (31 -> 35): 36 a/Pl
      // try (33 -> 42): 42 a/Pl
   }

   private static String D(Object[] param0) {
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
      // 04: checkcast java/lang/String
      // 07: astore 1
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Integer
      // 0e: invokevirtual java/lang/Integer.intValue ()I
      // 11: istore 4
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast java/lang/Integer
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: istore 2
      // 1d: dup
      // 1e: bipush 1
      // 1f: aaload
      // 20: checkcast java/lang/Integer
      // 23: invokevirtual java/lang/Integer.intValue ()I
      // 26: istore 3
      // 27: pop
      // 28: iload 4
      // 2a: i2l
      // 2b: bipush 56
      // 2d: lshl
      // 2e: iload 3
      // 2f: i2l
      // 30: bipush 32
      // 32: lshl
      // 33: bipush 8
      // 35: lushr
      // 36: lor
      // 37: iload 2
      // 38: i2l
      // 39: bipush 40
      // 3b: lshl
      // 3c: bipush 40
      // 3e: lushr
      // 3f: lor
      // 40: getstatic a/wI.a J
      // 43: lxor
      // 44: lstore 5
      // 46: ldc2_w 8951931782752417216
      // 49: lload 5
      // 4b: invokedynamic x (JJ)Z bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: istore 7
      // 52: aload 1
      // 53: iload 7
      // 55: ifeq 7d
      // 58: ifnonnull 79
      // 5b: goto 69
      // 5e: ldc2_w 8951775241427532362
      // 61: lload 5
      // 63: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: ldc ""
      // 6b: goto 83
      // 6e: ldc2_w 8951775241427532362
      // 71: lload 5
      // 73: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/wI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 1
      // 7a: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 7d: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 80: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 83: areturn
      // try (50 -> 54): 55 a/Pl
      // try (53 -> 61): 61 a/Pl
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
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
         case 0 -> 63;
         case 1 -> 18;
         case 2 -> 31;
         case 3 -> 52;
         case 4 -> 17;
         case 5 -> 13;
         case 6 -> 28;
         case 7 -> 57;
         case 8 -> 25;
         case 9 -> 37;
         case 10 -> 55;
         case 11 -> 0;
         case 12 -> 7;
         case 13 -> 8;
         case 14 -> 51;
         case 15 -> 44;
         case 16 -> 53;
         case 17 -> 59;
         case 18 -> 35;
         case 19 -> 32;
         case 20 -> 39;
         case 21 -> 54;
         case 22 -> 36;
         case 23 -> 62;
         case 24 -> 38;
         case 25 -> 22;
         case 26 -> 3;
         case 27 -> 41;
         case 28 -> 11;
         case 29 -> 6;
         case 30 -> 29;
         case 31 -> 27;
         case 32 -> 58;
         case 33 -> 4;
         case 34 -> 30;
         case 35 -> 26;
         case 36 -> 49;
         case 37 -> 40;
         case 38 -> 60;
         case 39 -> 47;
         case 40 -> 46;
         case 41 -> 10;
         case 42 -> 45;
         case 43 -> 16;
         case 44 -> 19;
         case 45 -> 34;
         case 46 -> 21;
         case 47 -> 43;
         case 48 -> 14;
         case 49 -> 48;
         case 50 -> 61;
         case 51 -> 24;
         case 52 -> 33;
         case 53 -> 20;
         case 54 -> 15;
         case 55 -> 56;
         case 56 -> 2;
         case 57 -> 9;
         case 58 -> 50;
         case 59 -> 12;
         case 60 -> 23;
         case 61 -> 1;
         case 62 -> 42;
         default -> 5;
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
      b[0] = "w^~4";
      b[1] = "X[QT";
      b[2] = "Z@\u001c|";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = "9BoRCT2M~\u001d\"Z9FzG";
      b[5] = "\u0010=3\u00050ZG<oxheD}i\u0000j\f\u0012;:\u0017\u0001\\G$r\u0013h\n\u0001wex";
      b[6] = "xawpa\u0010\"fcpQ\u0019A!p4+K+t-$op";
      b[7] = ")Fo-G\u000esA{-w\u001c\u0010\u0006hi\rUzS5yIn";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, wI.class.getClassLoader());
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
            var12 = b(282119945098871L, 0L);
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
            var23 = b(282119945098871L, 0L);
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
            var23 = b(282119945098871L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 'C' && var8 != 163 && var8 != 207) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("a/wI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
