package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class nO {
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   static List y(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/ST
      // 007: astore 4
      // 009: dup
      // 00a: bipush 5
      // 00b: aaload
      // 00c: checkcast a/bd
      // 00f: astore 5
      // 011: dup
      // 012: bipush 1
      // 013: aaload
      // 014: checkcast a/bf
      // 017: astore 3
      // 018: dup
      // 019: bipush 4
      // 01a: aaload
      // 01b: checkcast java/util/function/Function
      // 01e: astore 1
      // 01f: dup
      // 020: bipush 3
      // 021: aaload
      // 022: checkcast java/lang/Long
      // 025: invokevirtual java/lang/Long.longValue ()J
      // 028: lstore 7
      // 02a: dup
      // 02b: bipush 0
      // 02c: aaload
      // 02d: checkcast a/tt
      // 030: astore 6
      // 032: dup
      // 033: bipush 6
      // 035: aaload
      // 036: checkcast java/lang/Integer
      // 039: invokevirtual java/lang/Integer.intValue ()I
      // 03c: istore 2
      // 03d: pop
      // 03e: getstatic a/nO.a J
      // 041: lload 7
      // 043: lxor
      // 044: lstore 7
      // 046: lload 7
      // 048: dup2
      // 049: ldc2_w 120532750934328
      // 04c: lxor
      // 04d: dup2
      // 04e: bipush 32
      // 050: lushr
      // 051: l2i
      // 052: istore 9
      // 054: dup2
      // 055: bipush 32
      // 057: lshl
      // 058: bipush 48
      // 05a: lushr
      // 05b: l2i
      // 05c: istore 10
      // 05e: dup2
      // 05f: bipush 48
      // 061: lshl
      // 062: bipush 48
      // 064: lushr
      // 065: l2i
      // 066: istore 11
      // 068: pop2
      // 069: dup2
      // 06a: ldc2_w 65726108710428
      // 06d: lxor
      // 06e: lstore 12
      // 070: dup2
      // 071: ldc2_w 6861399601070
      // 074: lxor
      // 075: lstore 14
      // 077: dup2
      // 078: ldc2_w 18627637997702
      // 07b: lxor
      // 07c: lstore 16
      // 07e: pop2
      // 07f: ldc2_w 8374134917304631269
      // 082: lload 7
      // 084: invokedynamic e (JJ)[Ljava/lang/String; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: aload 6
      // 08b: aload 4
      // 08d: lload 16
      // 08f: aload 1
      // 090: iload 2
      // 091: aload 6
      // 093: aload 3
      // 094: aload 4
      // 096: aload 5
      // 098: lload 12
      // 09a: invokedynamic apply (La/tt;La/bf;La/ST;La/bd;J)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, a/nO.lambda$choose$0 (La/tt;La/bf;La/ST;La/bd;JLa/wX;La/i9;)La/D_;, (La/wX;La/i9;)La/D_; ]
      // 09f: bipush 6
      // 0a1: anewarray 4
      // 0a4: dup_x1
      // 0a5: swap
      // 0a6: bipush 5
      // 0a7: swap
      // 0a8: aastore
      // 0a9: dup_x1
      // 0aa: swap
      // 0ab: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ae: bipush 4
      // 0af: swap
      // 0b0: aastore
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: bipush 3
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bc: bipush 2
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: ldc2_w 8373745542413424321
      // 0cc: lload 7
      // 0ce: invokedynamic e (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: astore 19
      // 0d5: astore 18
      // 0d7: aload 19
      // 0d9: aload 18
      // 0db: ifnonnull 150
      // 0de: invokeinterface java/util/List.isEmpty ()Z 1
      // 0e3: ifeq 140
      // 0e6: goto 0f4
      // 0e9: ldc2_w 8373428730605105255
      // 0ec: lload 7
      // 0ee: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 6
      // 0f6: aload 18
      // 0f8: lload 7
      // 0fa: lconst_0
      // 0fb: lcmp
      // 0fc: iflt 18f
      // 0ff: ifnonnull 155
      // 102: goto 110
      // 105: ldc2_w 8373428730605105255
      // 108: lload 7
      // 10a: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 3
      // 111: lload 14
      // 113: dup2_x2
      // 114: pop2
      // 115: bipush 3
      // 116: anewarray 4
      // 119: dup_x1
      // 11a: swap
      // 11b: bipush 2
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x1
      // 11f: swap
      // 120: bipush 1
      // 121: swap
      // 122: aastore
      // 123: dup_x2
      // 124: dup_x2
      // 125: pop
      // 126: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 129: bipush 0
      // 12a: swap
      // 12b: aastore
      // 12c: invokestatic a/nO.S ([Ljava/lang/Object;)Z
      // 12f: ifeq 153
      // 132: goto 140
      // 135: ldc2_w 8373428730605105255
      // 138: lload 7
      // 13a: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 19
      // 142: goto 150
      // 145: ldc2_w 8373428730605105255
      // 148: lload 7
      // 14a: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: goto 19e
      // 153: aload 6
      // 155: aload 4
      // 157: lload 16
      // 159: aload 1
      // 15a: iload 2
      // 15b: iload 9
      // 15d: aload 3
      // 15e: iload 10
      // 160: iload 11
      // 162: i2s
      // 163: aload 4
      // 165: invokedynamic apply (ILa/bf;ISLa/ST;)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, a/nO.lambda$choose$1 (ILa/bf;ISLa/ST;La/wX;La/i9;)La/D_;, (La/wX;La/i9;)La/D_; ]
      // 16a: bipush 6
      // 16c: anewarray 4
      // 16f: dup_x1
      // 170: swap
      // 171: bipush 5
      // 172: swap
      // 173: aastore
      // 174: dup_x1
      // 175: swap
      // 176: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 179: bipush 4
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x1
      // 17d: swap
      // 17e: bipush 3
      // 17f: swap
      // 180: aastore
      // 181: dup_x2
      // 182: dup_x2
      // 183: pop
      // 184: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 187: bipush 2
      // 188: swap
      // 189: aastore
      // 18a: dup_x1
      // 18b: swap
      // 18c: bipush 1
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 0
      // 192: swap
      // 193: aastore
      // 194: ldc2_w 8373745542413424321
      // 197: lload 7
      // 199: invokedynamic e (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: areturn
      // try (134 -> 139): 140 a/Pl
      // try (137 -> 151): 152 a/Pl
      // try (144 -> 181): 182 a/Pl
      // try (156 -> 187): 188 a/Pl
   }

   static native List d(Object[] var0);

   private static native @Nullable D_ N(Object[] var0);

   private static native boolean S(Object[] var0);

   private static List A(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/util/function/BiFunction
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast a/tt
      // 00f: astore 1
      // 010: dup
      // 011: bipush 2
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 6
      // 01b: dup
      // 01c: bipush 1
      // 01d: aaload
      // 01e: checkcast a/ST
      // 021: astore 3
      // 022: dup
      // 023: bipush 3
      // 024: aaload
      // 025: checkcast java/util/function/Function
      // 028: astore 5
      // 02a: dup
      // 02b: bipush 4
      // 02c: aaload
      // 02d: checkcast java/lang/Integer
      // 030: invokevirtual java/lang/Integer.intValue ()I
      // 033: istore 2
      // 034: pop
      // 035: getstatic a/nO.a J
      // 038: lload 6
      // 03a: lxor
      // 03b: lstore 6
      // 03d: lload 6
      // 03f: dup2
      // 040: ldc2_w 98177256590742
      // 043: lxor
      // 044: lstore 8
      // 046: dup2
      // 047: ldc2_w 65947857551429
      // 04a: lxor
      // 04b: lstore 10
      // 04d: pop2
      // 04e: new java/util/ArrayList
      // 051: dup
      // 052: iload 2
      // 053: invokespecial java/util/ArrayList.<init> (I)V
      // 056: astore 13
      // 058: ldc2_w -2825779922503625957
      // 05b: lload 6
      // 05d: invokedynamic e (JJ)[Ljava/lang/String; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: new java/util/ArrayList
      // 065: dup
      // 066: iload 2
      // 067: invokespecial java/util/ArrayList.<init> (I)V
      // 06a: astore 14
      // 06c: aload 1
      // 06d: invokevirtual a/tt.w ()La/wX;
      // 070: ldc2_w -2825926492555098072
      // 073: lload 6
      // 075: invokedynamic r (Ljava/lang/Object;JJ)I bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: istore 15
      // 07c: astore 12
      // 07e: aload 3
      // 07f: ldc2_w -2825241577549408836
      // 082: lload 6
      // 084: invokedynamic r (Ljava/lang/Object;JJ)La/mz; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: astore 16
      // 08b: aload 1
      // 08c: aload 5
      // 08e: aload 3
      // 08f: aload 16
      // 091: iload 15
      // 093: aload 13
      // 095: lload 8
      // 097: iload 2
      // 098: aload 14
      // 09a: aload 4
      // 09c: invokedynamic N (Ljava/util/function/Function;La/ST;La/mz;ILjava/util/List;JILjava/util/List;Ljava/util/function/BiFunction;)La/EI; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/wX;La/i9;)V, a/nO.lambda$choose$2 (Ljava/util/function/Function;La/ST;La/mz;ILjava/util/List;JILjava/util/List;Ljava/util/function/BiFunction;La/wX;La/i9;)V, (La/wX;La/i9;)V ]
      // 0a1: invokevirtual a/tt.Z (La/EI;)V
      // 0a4: bipush 1
      // 0a5: aload 14
      // 0a7: invokeinterface java/util/List.size ()I 1
      // 0ac: invokestatic java/lang/Math.min (II)I
      // 0af: istore 17
      // 0b1: iload 17
      // 0b3: aload 14
      // 0b5: invokeinterface java/util/List.size ()I 1
      // 0ba: if_icmpge 153
      // 0bd: aload 14
      // 0bf: aload 12
      // 0c1: lconst_0
      // 0c2: lload 6
      // 0c4: lcmp
      // 0c5: ifgt 0cd
      // 0c8: ifnonnull 16a
      // 0cb: aload 12
      // 0cd: ifnonnull 16a
      // 0d0: goto 0de
      // 0d3: ldc2_w -2825355209971409767
      // 0d6: lload 6
      // 0d8: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 0e3: checkcast java/lang/Double
      // 0e6: invokevirtual java/lang/Double.doubleValue ()D
      // 0e9: lload 10
      // 0eb: dup2_x2
      // 0ec: pop2
      // 0ed: aload 14
      // 0ef: iload 17
      // 0f1: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0f6: checkcast java/lang/Double
      // 0f9: invokevirtual java/lang/Double.doubleValue ()D
      // 0fc: bipush 3
      // 0fd: anewarray 4
      // 100: dup_x2
      // 101: dup_x2
      // 102: pop
      // 103: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 106: bipush 2
      // 107: swap
      // 108: aastore
      // 109: dup_x2
      // 10a: dup_x2
      // 10b: pop
      // 10c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10f: bipush 1
      // 110: swap
      // 111: aastore
      // 112: dup_x2
      // 113: dup_x2
      // 114: pop
      // 115: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 118: bipush 0
      // 119: swap
      // 11a: aastore
      // 11b: ldc2_w -2822194393474630492
      // 11e: lload 6
      // 120: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ifeq 153
      // 128: goto 136
      // 12b: ldc2_w -2825355209971409767
      // 12e: lload 6
      // 130: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: iinc 17 1
      // 139: aload 12
      // 13b: ifnull 0b1
      // 13e: lload 6
      // 140: lconst_1
      // 141: lcmp
      // 142: ifle 168
      // 145: goto 153
      // 148: ldc2_w -2825355209971409767
      // 14b: lload 6
      // 14d: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: aload 13
      // 155: iload 17
      // 157: aload 13
      // 159: invokeinterface java/util/List.size ()I 1
      // 15e: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
      // 163: invokeinterface java/util/List.clear ()V 1
      // 168: aload 13
      // 16a: areturn
      // try (94 -> 103): 104 a/Pl
      // try (101 -> 146): 147 a/Pl
      // try (108 -> 154): 159 a/Pl
   }

   private static native @Nullable D_ b(Object[] var0);

   static native boolean p(Object[] var0);

   static native @Nullable D_ Q(Object[] var0);

   private static native @Nullable D_ L(Object[] var0);

   static @Nullable D_ M(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/bf
      // 007: astore 1
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast a/wX
      // 00e: astore 4
      // 010: dup
      // 011: bipush 1
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 2
      // 01a: pop
      // 01b: getstatic a/nO.a J
      // 01e: lload 2
      // 01f: lxor
      // 020: lstore 2
      // 021: lload 2
      // 022: dup2
      // 023: ldc2_w 44674152090828
      // 026: lxor
      // 027: lstore 5
      // 029: dup2
      // 02a: ldc2_w 73005480457271
      // 02d: lxor
      // 02e: lstore 7
      // 030: pop2
      // 031: ldc2_w 2921618227544351576
      // 034: lload 2
      // 035: invokedynamic e (JJ)[Ljava/lang/String; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: new java/util/ArrayList
      // 03d: dup
      // 03e: ldc2_w 2924654235654633440
      // 041: lload 2
      // 042: invokedynamic e (JJ)[La/iq; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: arraylength
      // 048: invokespecial java/util/ArrayList.<init> (I)V
      // 04b: astore 10
      // 04d: astore 9
      // 04f: ldc2_w 2924654235654633440
      // 052: lload 2
      // 053: invokedynamic e (JJ)[La/iq; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 11
      // 05a: aload 11
      // 05c: arraylength
      // 05d: istore 12
      // 05f: bipush 0
      // 060: istore 13
      // 062: iload 13
      // 064: iload 12
      // 066: if_icmpge 118
      // 069: aload 11
      // 06b: iload 13
      // 06d: aaload
      // 06e: astore 14
      // 070: aload 9
      // 072: lload 2
      // 073: ldc2_w 8605162523019918560
      // 076: lcmp
      // 077: ifge 115
      // 07a: ifnonnull 113
      // 07d: aload 9
      // 07f: ifnonnull 136
      // 082: goto 08f
      // 085: ldc2_w 2920916455269674202
      // 088: lload 2
      // 089: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 1
      // 090: aload 4
      // 092: aload 14
      // 094: ldc2_w 2924548566124302942
      // 097: lload 2
      // 098: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: lload 5
      // 09f: dup2_x1
      // 0a0: pop2
      // 0a1: bipush 3
      // 0a2: anewarray 4
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: bipush 2
      // 0a8: swap
      // 0a9: aastore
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
      // 0b8: invokestatic a/nO.y ([Ljava/lang/Object;)Z
      // 0bb: ifeq 110
      // 0be: goto 0cb
      // 0c1: ldc2_w 2920916455269674202
      // 0c4: lload 2
      // 0c5: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aload 10
      // 0cd: aload 4
      // 0cf: lload 7
      // 0d1: aload 14
      // 0d3: aload 14
      // 0d5: bipush 0
      // 0d6: bipush 5
      // 0d7: anewarray 4
      // 0da: dup_x1
      // 0db: swap
      // 0dc: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0df: bipush 4
      // 0e0: swap
      // 0e1: aastore
      // 0e2: dup_x1
      // 0e3: swap
      // 0e4: bipush 3
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: bipush 2
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x2
      // 0ed: dup_x2
      // 0ee: pop
      // 0ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f2: bipush 1
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: invokestatic a/nO.r ([Ljava/lang/Object;)La/CNj;
      // 0fd: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 102: pop
      // 103: goto 110
      // 106: ldc2_w 2920916455269674202
      // 109: lload 2
      // 10a: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: iinc 13 1
      // 113: aload 9
      // 115: ifnull 062
      // 118: lload 2
      // 119: lconst_1
      // 11a: lcmp
      // 11b: iflt 136
      // 11e: aload 10
      // 120: invokeinterface java/util/List.isEmpty ()Z 1
      // 125: ifeq 136
      // 128: aconst_null
      // 129: goto 160
      // 12c: ldc2_w 2920916455269674202
      // 12f: lload 2
      // 130: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: new a/D_
      // 139: dup
      // 13a: aload 4
      // 13c: ldc2_w 2922770310400674463
      // 13f: lload 2
      // 140: invokedynamic r (Ljava/lang/Object;JJ)I bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: aload 4
      // 147: ldc2_w 2921488974801844331
      // 14a: lload 2
      // 14b: invokedynamic r (Ljava/lang/Object;JJ)I bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: aload 4
      // 152: ldc2_w 2924044059628063434
      // 155: lload 2
      // 156: invokedynamic r (Ljava/lang/Object;JJ)I bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: aload 10
      // 15d: invokespecial a/D_.<init> (IIILjava/util/List;)V
      // 160: areturn
      // try (60 -> 68): 69 a/Pl
      // try (66 -> 103): 104 a/Pl
      // try (73 -> 147): 148 a/Pl
      // try (159 -> 164): 164 a/Pl
   }

   static boolean x(Object[] param0) {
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
      // 0e: checkcast a/bf
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/nO.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: lload 1
      // 1a: dup2
      // 1b: ldc2_w 32778052117175
      // 1e: lxor
      // 1f: lstore 5
      // 21: pop2
      // 22: ldc2_w 5111753949728607523
      // 25: lload 1
      // 26: invokedynamic e (JJ)[Ljava/lang/String; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ldc2_w 5110812509155711387
      // 2e: lload 1
      // 2f: invokedynamic e (JJ)[La/iq; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: astore 8
      // 36: aload 8
      // 38: arraylength
      // 39: istore 9
      // 3b: astore 7
      // 3d: bipush 0
      // 3e: istore 10
      // 40: iload 10
      // 42: iload 9
      // 44: if_icmpge bf
      // 47: aload 8
      // 49: iload 10
      // 4b: aaload
      // 4c: astore 11
      // 4e: aload 7
      // 50: lload 1
      // 51: lconst_0
      // 52: lcmp
      // 53: ifle bc
      // 56: ifnonnull ba
      // 59: aload 3
      // 5a: aload 0
      // 5b: bipush 2
      // 5c: aaload
      // 5d: checkcast a/wX
      // 60: aload 11
      // 62: ldc2_w 5110776350246435877
      // 65: lload 1
      // 66: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: lload 5
      // 6d: dup2_x1
      // 6e: pop2
      // 6f: bipush 3
      // 70: anewarray 4
      // 73: dup_x1
      // 74: swap
      // 75: bipush 2
      // 76: swap
      // 77: aastore
      // 78: dup_x2
      // 79: dup_x2
      // 7a: pop
      // 7b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e: bipush 1
      // 7f: swap
      // 80: aastore
      // 81: dup_x1
      // 82: swap
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: invokestatic a/nO.y ([Ljava/lang/Object;)Z
      // 89: aload 7
      // 8b: ifnonnull c0
      // 8e: goto 9b
      // 91: ldc2_w 5112178645076624033
      // 94: lload 1
      // 95: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: ifeq b7
      // 9e: goto ab
      // a1: ldc2_w 5112178645076624033
      // a4: lload 1
      // a5: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: bipush 0
      // ac: ireturn
      // ad: ldc2_w 5112178645076624033
      // b0: lload 1
      // b1: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/nO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: iinc 10 1
      // ba: aload 7
      // bc: ifnull 40
      // bf: bipush 1
      // c0: ireturn
      // try (43 -> 83): 84 a/Pl
      // try (49 -> 89): 90 a/Pl
      // try (88 -> 96): 96 a/Pl
   }

   private static boolean y(Object[] var0) {
      wX var1 = (wX)var0[2];
      bf var4 = (bf)var0[0];
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      String[] var5 = b<"e">(4053137873904432108L, var2);

      try {
         boolean var10000 = b<"r">(b<"r">(var4, var1, 4051125294399325834L, var2), var4, var1, 4050998191664719965L, var2);
         if (var5 != null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (Pl var6) {
         throw b<"e">(var6, 4052431720201731182L, var2);
      }

      return false;
   }

   private static native CNj r(Object[] var0);

   static {
      Loader.initClass(nO.class);
      _c972607eb125c5dece7ffd82de36c839();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _c972607eb125c5dece7ffd82de36c839();
}
