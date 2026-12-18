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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class DW {
   private static final int r;
   private static String C;
   private static final long a = odd.Vl(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   public static void J(oH var0, Predicate<i9> var1, C0G var2) {
      long var3 = a ^ 72019718184643L;
      long var5 = var3 ^ 115429194119493L;
      Objects.requireNonNull(var0, null);
      List var10000 = var0.W();
      M var10001 = var0.h();
      int var10002 = var0.z();
      Object[] var10007 = new Object[]{null, null, null, var1, var2, var5};
      var10007[2] = var10002;
      var10007[1] = var10001;
      var10007[0] = var10000;
      N(var10007);
   }

   public static void q(yV var0, Predicate<i9> var1, C0G var2) {
      long var3 = a ^ 75221841824220L;
      long var5 = var3 ^ 119927877791322L;
      Objects.requireNonNull(var0, null);
      List var10000 = var0.s(new Object[0]);
      M var10001 = var0.W();
      int var10002 = var0.f();
      Object[] var10007 = new Object[]{null, null, null, var1, var2, var5};
      var10007[2] = var10002;
      var10007[1] = var10001;
      var10007[0] = var10000;
      N(var10007);
   }

   public static void e(oH var0, Consumer<i9> var1) {
      long var2 = a ^ 91012395722517L;
      long var4 = var2 ^ 116471166465365L;
      Objects.requireNonNull(var0, null);
      O(new Object[]{var0.W(), var4, var1});
   }

   public static void s(yV var0, Consumer<i9> var1) {
      long var2 = a ^ 57543044980946L;
      long var4 = var2 ^ 17032762749586L;
      Objects.requireNonNull(var0, null);
      O(new Object[]{var0.s(new Object[0]), var4, var1});
   }

   public static int l(yV param0, Jk param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/DW.a J
      // 003: ldc2_w 50750580012211
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 106810048814448
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: aload 0
      // 012: aconst_null
      // 013: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 016: pop
      // 017: aload 1
      // 018: aconst_null
      // 019: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 01c: pop
      // 01d: ldc2_w -5067373192490411167
      // 020: lload 2
      // 021: invokedynamic O (JJ)Ljava/lang/String; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 0
      // 027: bipush 0
      // 028: anewarray 4
      // 02b: invokevirtual a/yV.s ([Ljava/lang/Object;)Ljava/util/List;
      // 02e: astore 7
      // 030: new java/util/IdentityHashMap
      // 033: dup
      // 034: invokespecial java/util/IdentityHashMap.<init> ()V
      // 037: invokestatic java/util/Collections.newSetFromMap (Ljava/util/Map;)Ljava/util/Set;
      // 03a: astore 8
      // 03c: new java/util/IdentityHashMap
      // 03f: dup
      // 040: invokespecial java/util/IdentityHashMap.<init> ()V
      // 043: invokestatic java/util/Collections.newSetFromMap (Ljava/util/Map;)Ljava/util/Set;
      // 046: astore 9
      // 048: bipush 0
      // 049: istore 10
      // 04b: bipush 0
      // 04c: istore 11
      // 04e: astore 6
      // 050: iload 11
      // 052: aload 7
      // 054: invokeinterface java/util/List.size ()I 1
      // 059: if_icmpge 11f
      // 05c: aload 7
      // 05e: iload 11
      // 060: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 065: checkcast a/rN
      // 068: astore 12
      // 06a: aload 6
      // 06c: ifnonnull 11a
      // 06f: aload 12
      // 071: ifnull 117
      // 074: goto 081
      // 077: ldc2_w -5067178565186860655
      // 07a: lload 2
      // 07b: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 12
      // 083: aload 6
      // 085: ifnonnull 0e9
      // 088: goto 095
      // 08b: ldc2_w -5067178565186860655
      // 08e: lload 2
      // 08f: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: invokeinterface a/rN.q ()I 1
      // 09a: sipush 24315
      // 09d: ldc2_w 2587221325753478567
      // 0a0: lload 2
      // 0a1: lxor
      // 0a2: invokedynamic y (IJ)I bsm=a/DW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: if_icmple 0c9
      // 0aa: goto 0b7
      // 0ad: ldc2_w -5067178565186860655
      // 0b0: lload 2
      // 0b1: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 6
      // 0b9: ifnull 117
      // 0bc: goto 0c9
      // 0bf: ldc2_w -5067178565186860655
      // 0c2: lload 2
      // 0c3: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: iinc 10 1
      // 0cc: aload 8
      // 0ce: invokeinterface java/util/Set.clear ()V 1
      // 0d3: aload 9
      // 0d5: invokeinterface java/util/Set.clear ()V 1
      // 0da: aload 12
      // 0dc: goto 0e9
      // 0df: ldc2_w -5067178565186860655
      // 0e2: lload 2
      // 0e3: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: aload 8
      // 0eb: aload 9
      // 0ed: invokedynamic accept (Ljava/util/Set;Ljava/util/Set;)Ljava/util/function/ObjIntConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;I)V, a/DW.lambda$forEachLeftover$0 (Ljava/util/Set;Ljava/util/Set;La/i9;I)V, (La/i9;I)V ]
      // 0f2: invokeinterface a/rN.T (Ljava/util/function/ObjIntConsumer;)V 2
      // 0f7: aload 0
      // 0f8: invokevirtual a/yV.f ()I
      // 0fb: iload 11
      // 0fd: bipush 4
      // 0fe: ishl
      // 0ff: iadd
      // 100: istore 13
      // 102: aload 12
      // 104: lload 4
      // 106: aload 8
      // 108: aload 1
      // 109: iload 13
      // 10b: aload 9
      // 10d: invokedynamic accept (JLjava/util/Set;La/Jk;ILjava/util/Set;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/DW.lambda$forEachLeftover$1 (JLjava/util/Set;La/Jk;ILjava/util/Set;La/i9;)V, (La/i9;)V ]
      // 112: invokeinterface a/rN.V (Ljava/util/function/Consumer;)V 2
      // 117: iinc 11 1
      // 11a: aload 6
      // 11c: ifnull 050
      // 11f: iload 10
      // 121: ireturn
      // try (50 -> 54): 55 a/Pl
      // try (52 -> 62): 63 a/Pl
      // try (59 -> 74): 75 a/Pl
      // try (67 -> 81): 82 a/Pl
      // try (79 -> 92): 93 a/Pl
   }

   private static void O(Object[] param0) {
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
      // 04: checkcast java/util/function/Consumer
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/DW.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w -7907928722180624243
      // 1d: lload 2
      // 1e: invokedynamic O (JJ)Ljava/lang/String; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 4
      // 25: aconst_null
      // 26: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 29: pop
      // 2a: aload 0
      // 2b: bipush 0
      // 2c: aaload
      // 2d: checkcast java/util/List
      // 30: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 35: astore 6
      // 37: astore 5
      // 39: aload 6
      // 3b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 40: ifeq a3
      // 43: aload 6
      // 45: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4a: checkcast a/rN
      // 4d: astore 7
      // 4f: aload 7
      // 51: lconst_1
      // 52: lload 2
      // 53: lcmp
      // 54: ifge 6e
      // 57: aload 5
      // 59: ifnonnull 6e
      // 5c: ifnull 9e
      // 5f: goto 6c
      // 62: ldc2_w -7907839748389641603
      // 65: lload 2
      // 66: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 7
      // 6e: aload 5
      // 70: ifnonnull 97
      // 73: invokeinterface a/rN.B ()Z 1
      // 78: ifne 9e
      // 7b: goto 88
      // 7e: ldc2_w -7907839748389641603
      // 81: lload 2
      // 82: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: aload 7
      // 8a: goto 97
      // 8d: ldc2_w -7907839748389641603
      // 90: lload 2
      // 91: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: aload 4
      // 99: invokeinterface a/rN.V (Ljava/util/function/Consumer;)V 2
      // 9e: aload 5
      // a0: ifnull 39
      // a3: return
      // try (38 -> 46): 47 a/Pl
      // try (52 -> 56): 57 a/Pl
      // try (54 -> 62): 63 a/Pl
   }

   private static void N(Object[] param0) {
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
      // 004: checkcast java/util/List
      // 007: astore 1
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast a/M
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 3
      // 011: aaload
      // 012: checkcast java/util/function/Predicate
      // 015: astore 7
      // 017: dup
      // 018: bipush 4
      // 019: aaload
      // 01a: checkcast a/C0G
      // 01d: astore 3
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 4
      // 029: dup
      // 02a: bipush 5
      // 02b: aaload
      // 02c: checkcast java/lang/Long
      // 02f: invokevirtual java/lang/Long.longValue ()J
      // 032: lstore 5
      // 034: pop
      // 035: getstatic a/DW.a J
      // 038: lload 5
      // 03a: lxor
      // 03b: lstore 5
      // 03d: lload 5
      // 03f: dup2
      // 040: ldc2_w 47203542337793
      // 043: lxor
      // 044: lstore 8
      // 046: pop2
      // 047: aload 7
      // 049: aconst_null
      // 04a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 04d: pop
      // 04e: ldc2_w -6374995996837903029
      // 051: lload 5
      // 053: invokedynamic O (JJ)Ljava/lang/String; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: aload 3
      // 059: aconst_null
      // 05a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 05d: pop
      // 05e: aload 2
      // 05f: invokevirtual a/M.X9 ()I
      // 062: istore 11
      // 064: astore 10
      // 066: aload 2
      // 067: invokevirtual a/M.Xx ()I
      // 06a: istore 12
      // 06c: bipush 0
      // 06d: istore 13
      // 06f: iload 13
      // 071: aload 1
      // 072: invokeinterface java/util/List.size ()I 1
      // 077: if_icmpge 17b
      // 07a: aload 1
      // 07b: iload 13
      // 07d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 082: checkcast a/rN
      // 085: astore 14
      // 087: aload 10
      // 089: lconst_0
      // 08a: lload 5
      // 08c: lcmp
      // 08d: ifgt 178
      // 090: ifnonnull 176
      // 093: aload 14
      // 095: ifnull 173
      // 098: goto 0a6
      // 09b: ldc2_w -6374942072010090565
      // 09e: lload 5
      // 0a0: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 14
      // 0a8: lload 5
      // 0aa: lconst_1
      // 0ab: lcmp
      // 0ac: iflt 0e8
      // 0af: aload 10
      // 0b1: ifnonnull 0e8
      // 0b4: goto 0c2
      // 0b7: ldc2_w -6374942072010090565
      // 0ba: lload 5
      // 0bc: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: invokeinterface a/rN.B ()Z 1
      // 0c7: ifne 173
      // 0ca: goto 0d8
      // 0cd: ldc2_w -6374942072010090565
      // 0d0: lload 5
      // 0d2: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 14
      // 0da: goto 0e8
      // 0dd: ldc2_w -6374942072010090565
      // 0e0: lload 5
      // 0e2: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 10
      // 0ea: ifnonnull 128
      // 0ed: aload 7
      // 0ef: invokeinterface a/rN.E (Ljava/util/function/Predicate;)Z 2
      // 0f4: ifne 118
      // 0f7: goto 105
      // 0fa: ldc2_w -6374942072010090565
      // 0fd: lload 5
      // 0ff: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 10
      // 107: ifnull 173
      // 10a: goto 118
      // 10d: ldc2_w -6374942072010090565
      // 110: lload 5
      // 112: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aload 14
      // 11a: goto 128
      // 11d: ldc2_w -6374942072010090565
      // 120: lload 5
      // 122: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: iload 11
      // 12a: iload 4
      // 12c: iload 13
      // 12e: bipush 4
      // 12f: ishl
      // 130: iadd
      // 131: lload 8
      // 133: dup2_x1
      // 134: pop2
      // 135: iload 12
      // 137: aload 7
      // 139: aload 3
      // 13a: bipush 7
      // 13c: anewarray 4
      // 13f: dup_x1
      // 140: swap
      // 141: bipush 6
      // 143: swap
      // 144: aastore
      // 145: dup_x1
      // 146: swap
      // 147: bipush 5
      // 148: swap
      // 149: aastore
      // 14a: dup_x1
      // 14b: swap
      // 14c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14f: bipush 4
      // 150: swap
      // 151: aastore
      // 152: dup_x1
      // 153: swap
      // 154: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 157: bipush 3
      // 158: swap
      // 159: aastore
      // 15a: dup_x2
      // 15b: dup_x2
      // 15c: pop
      // 15d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 160: bipush 2
      // 161: swap
      // 162: aastore
      // 163: dup_x1
      // 164: swap
      // 165: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 168: bipush 1
      // 169: swap
      // 16a: aastore
      // 16b: dup_x1
      // 16c: swap
      // 16d: bipush 0
      // 16e: swap
      // 16f: aastore
      // 170: invokestatic a/DW.w ([Ljava/lang/Object;)V
      // 173: iinc 13 1
      // 176: aload 10
      // 178: ifnull 06f
      // 17b: return
      // try (73 -> 81): 82 a/Pl
      // try (79 -> 93): 94 a/Pl
      // try (86 -> 100): 101 a/Pl
      // try (98 -> 106): 107 a/Pl
      // try (111 -> 116): 117 a/Pl
      // try (113 -> 123): 124 a/Pl
      // try (121 -> 129): 130 a/Pl
   }

   private static void w(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 3
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 6
      // 021: dup
      // 022: bipush 3
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 5
      // 02c: pop
      // 02d: getstatic a/DW.a J
      // 030: lload 6
      // 032: lxor
      // 033: lstore 6
      // 035: ldc2_w -6658220958023319211
      // 038: lload 6
      // 03a: invokedynamic O (JJ)Ljava/lang/String; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: bipush 0
      // 040: istore 10
      // 042: astore 9
      // 044: iload 10
      // 046: sipush 14408
      // 049: ldc2_w 8280325559756263715
      // 04c: lload 6
      // 04e: lxor
      // 04f: invokedynamic y (IJ)I bsm=a/DW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: if_icmpge 128
      // 057: bipush 0
      // 058: istore 11
      // 05a: iload 11
      // 05c: sipush 14408
      // 05f: ldc2_w 8280325559756263715
      // 062: lload 6
      // 064: lxor
      // 065: invokedynamic y (IJ)I bsm=a/DW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: if_icmpge 119
      // 06d: aload 9
      // 06f: lconst_1
      // 070: lload 6
      // 072: lcmp
      // 073: ifgt 125
      // 076: ifnonnull 123
      // 079: bipush 0
      // 07a: istore 12
      // 07c: iload 12
      // 07e: sipush 14408
      // 081: ldc2_w 8280325559756263715
      // 084: lload 6
      // 086: lxor
      // 087: invokedynamic y (IJ)I bsm=a/DW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: if_icmpge 10a
      // 08f: aload 9
      // 091: lconst_0
      // 092: lload 6
      // 094: lcmp
      // 095: ifgt 116
      // 098: ifnonnull 114
      // 09b: aload 0
      // 09c: bipush 0
      // 09d: aaload
      // 09e: checkcast a/rN
      // 0a1: iload 12
      // 0a3: iload 10
      // 0a5: iload 11
      // 0a7: invokeinterface a/rN.l (III)La/i9; 4
      // 0ac: astore 13
      // 0ae: aload 9
      // 0b0: lconst_1
      // 0b1: lload 6
      // 0b3: lcmp
      // 0b4: ifgt 107
      // 0b7: ifnonnull 105
      // 0ba: aload 0
      // 0bb: bipush 5
      // 0bc: aaload
      // 0bd: checkcast java/util/function/Predicate
      // 0c0: aload 13
      // 0c2: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 0c7: ifeq 102
      // 0ca: goto 0d8
      // 0cd: ldc2_w -6658028563416984667
      // 0d0: lload 6
      // 0d2: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: bipush 6
      // 0db: aaload
      // 0dc: checkcast a/C0G
      // 0df: iload 3
      // 0e0: iload 12
      // 0e2: iadd
      // 0e3: iload 5
      // 0e5: iload 10
      // 0e7: iadd
      // 0e8: iload 4
      // 0ea: iload 11
      // 0ec: iadd
      // 0ed: aload 13
      // 0ef: invokeinterface a/C0G.T (IIILa/i9;)V 5
      // 0f4: goto 102
      // 0f7: ldc2_w -6658028563416984667
      // 0fa: lload 6
      // 0fc: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/DW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: iinc 12 1
      // 105: aload 9
      // 107: ifnull 07c
      // 10a: lconst_0
      // 10b: lload 6
      // 10d: lcmp
      // 10e: ifgt 114
      // 111: iinc 11 1
      // 114: aload 9
      // 116: ifnull 05a
      // 119: lload 6
      // 11b: lconst_0
      // 11c: lcmp
      // 11d: iflt 123
      // 120: iinc 10 1
      // 123: aload 9
      // 125: ifnull 044
      // 128: return
      // try (82 -> 95): 96 a/Pl
      // try (88 -> 115): 116 a/Pl
   }

   public static void M(String var0) {
      C = var0;
   }

   public static String C() {
      return C;
   }

   static {
      long var11 = a ^ 88892455251140L;
      a();
      b<"O">(null, 7051214293988444363L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "Ì\u0097p\u00911º\u0098ü\u0015½x+½ÂK\u001b¦ÂàÐÐø\u0019K";
      int var5 = "Ì\u0097p\u00911º\u0098ü\u0015½x+½ÂK\u001b¦ÂàÐÐø\u0019K".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      b = var6;
      c = new ConcurrentHashMap();
      r = a<"y">(336, var11 ^ 3209440031580449402L);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2801;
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
         throw new RuntimeException("a/DW", var15);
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
         throw new RuntimeException("a/DW" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 5;
         case 1 -> 11;
         case 2 -> 15;
         case 3 -> 28;
         case 4 -> 9;
         case 5 -> 46;
         case 6 -> 37;
         case 7 -> 42;
         case 8 -> 7;
         case 9 -> 1;
         case 10 -> 47;
         case 11 -> 17;
         case 12 -> 43;
         case 13 -> 30;
         case 14 -> 16;
         case 15 -> 24;
         case 16 -> 61;
         case 17 -> 33;
         case 18 -> 8;
         case 19 -> 54;
         case 20 -> 12;
         case 21 -> 31;
         case 22 -> 27;
         case 23 -> 55;
         case 24 -> 14;
         case 25 -> 52;
         case 26 -> 38;
         case 27 -> 41;
         case 28 -> 50;
         case 29 -> 56;
         case 30 -> 3;
         case 31 -> 13;
         case 32 -> 48;
         case 33 -> 44;
         case 34 -> 34;
         case 35 -> 18;
         case 36 -> 22;
         case 37 -> 23;
         case 38 -> 21;
         case 39 -> 6;
         case 40 -> 39;
         case 41 -> 49;
         case 42 -> 36;
         case 43 -> 35;
         case 44 -> 62;
         case 45 -> 10;
         case 46 -> 57;
         case 47 -> 20;
         case 48 -> 53;
         case 49 -> 45;
         case 50 -> 51;
         case 51 -> 60;
         case 52 -> 4;
         case 53 -> 58;
         case 54 -> 40;
         case 55 -> 59;
         case 56 -> 0;
         case 57 -> 32;
         case 58 -> 26;
         case 59 -> 19;
         case 60 -> 25;
         case 61 -> 63;
         case 62 -> 2;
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
      e[0] = "#bv0";
      e[1] = "\u001aX{/";
      e[2] = "dg~\n&\"ohoE[:|of\f";
      e[3] = void.class;
      f[3] = "java/lang/Void";
      e[4] = "x~)} \u0010sq82A\u001exz<h";
      e[5] = "X^6\u007fopS\u00162\u0011M\u001e\n\b4-m#J\b0c\u0006";
      e[6] = "\\\u0006\u0007\u0013/MWN\u0003}/#\u000e]\b\u00168OE\rZGF\u001a\\\\\t\u0003*Q\f\u000eX}";
      e[7] = "\u0018\u00141\\|=\u0013\\52PSJB3\u000e~n\nB7@\u0015i\u001aNlL.+\u001a\u0019%2";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, DW.class.getClassLoader());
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
            var12 = b(309771304458657L, 0L);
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
            var23 = b(309771304458657L, 0L);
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
            var23 = b(309771304458657L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 't' && var8 != 249 && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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
         throw new RuntimeException("a/DW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
