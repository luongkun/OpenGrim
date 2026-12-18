package a;

import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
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

public class s9 {
   private static final int s;
   private static final int l;
   private static final int N;
   private static final int g;
   private static final Map<Integer, ArrayDeque<ByteBufferBuilder>> A;
   private static int Z;
   private static boolean T;
   private static final long a = odd.xr(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[14];
   private static final String[] f = new String[14];

   public static synchronized ir B(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/s9.a J
      // 003: ldc2_w 95217373912457
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 783869248778
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 8520903608393473845
      // 013: lload 1
      // 014: invokedynamic Z (JJ)Ljava/lang/String; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: astore 5
      // 01b: getstatic a/s9.T Z
      // 01e: aload 5
      // 020: ifnonnull 060
      // 023: ifeq 046
      // 026: goto 033
      // 029: ldc2_w 8521169056558765223
      // 02c: lload 1
      // 02d: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: new java/lang/IllegalStateException
      // 036: dup
      // 037: aconst_null
      // 038: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 03b: athrow
      // 03c: ldc2_w 8521169056558765223
      // 03f: lload 1
      // 040: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: lload 3
      // 047: iload 0
      // 048: bipush 2
      // 049: anewarray 4
      // 04c: dup_x1
      // 04d: swap
      // 04e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 051: bipush 1
      // 052: swap
      // 053: aastore
      // 054: dup_x2
      // 055: dup_x2
      // 056: pop
      // 057: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05a: bipush 0
      // 05b: swap
      // 05c: aastore
      // 05d: invokestatic a/s9.a ([Ljava/lang/Object;)I
      // 060: istore 6
      // 062: getstatic a/s9.A Ljava/util/Map;
      // 065: iload 6
      // 067: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06a: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 06f: checkcast java/util/ArrayDeque
      // 072: astore 7
      // 074: aload 7
      // 076: aload 5
      // 078: ifnonnull 09e
      // 07b: ifnonnull 099
      // 07e: goto 08b
      // 081: ldc2_w 8521169056558765223
      // 084: lload 1
      // 085: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aconst_null
      // 08c: goto 0a1
      // 08f: ldc2_w 8521169056558765223
      // 092: lload 1
      // 093: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 7
      // 09b: invokevirtual java/util/ArrayDeque.pollFirst ()Ljava/lang/Object;
      // 09e: checkcast com/mojang/blaze3d/vertex/ByteBufferBuilder
      // 0a1: astore 8
      // 0a3: aload 5
      // 0a5: ifnonnull 0cf
      // 0a8: aload 8
      // 0aa: ifnull 104
      // 0ad: goto 0ba
      // 0b0: ldc2_w 8521169056558765223
      // 0b3: lload 1
      // 0b4: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: getstatic a/s9.Z I
      // 0bd: bipush 1
      // 0be: isub
      // 0bf: putstatic a/s9.Z I
      // 0c2: goto 0cf
      // 0c5: ldc2_w 8521169056558765223
      // 0c8: lload 1
      // 0c9: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 7
      // 0d1: aload 5
      // 0d3: ifnonnull 103
      // 0d6: invokevirtual java/util/ArrayDeque.isEmpty ()Z
      // 0d9: ifeq 104
      // 0dc: goto 0e9
      // 0df: ldc2_w 8521169056558765223
      // 0e2: lload 1
      // 0e3: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: getstatic a/s9.A Ljava/util/Map;
      // 0ec: iload 6
      // 0ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f1: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0f6: goto 103
      // 0f9: ldc2_w 8521169056558765223
      // 0fc: lload 1
      // 0fd: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: pop
      // 104: new a/ir
      // 107: dup
      // 108: aload 8
      // 10a: ifnull 11c
      // 10d: aload 8
      // 10f: goto 125
      // 112: ldc2_w 8521169056558765223
      // 115: lload 1
      // 116: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: new com/mojang/blaze3d/vertex/ByteBufferBuilder
      // 11f: dup
      // 120: iload 6
      // 122: invokespecial com/mojang/blaze3d/vertex/ByteBufferBuilder.<init> (I)V
      // 125: iload 6
      // 127: invokespecial a/ir.<init> (Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;I)V
      // 12a: aload 5
      // 12c: ifnull 153
      // 12f: ldc2_w 8521100523670632834
      // 132: lload 1
      // 133: invokedynamic Z (JJ)Z bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ifeq 149
      // 13b: bipush 0
      // 13c: goto 14a
      // 13f: ldc2_w 8521169056558765223
      // 142: lload 1
      // 143: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: bipush 1
      // 14a: ldc2_w 8521063028193553254
      // 14d: lload 1
      // 14e: invokedynamic Z (ZJJ)V bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: areturn
      // try (14 -> 18): 19 java/lang/IllegalStateException
      // try (17 -> 28): 28 java/lang/IllegalStateException
      // try (57 -> 61): 62 java/lang/IllegalStateException
      // try (60 -> 68): 68 java/lang/IllegalStateException
      // try (76 -> 80): 81 java/lang/IllegalStateException
      // try (78 -> 89): 90 java/lang/IllegalStateException
      // try (94 -> 99): 100 java/lang/IllegalStateException
      // try (97 -> 108): 109 java/lang/IllegalStateException
      // try (114 -> 120): 120 java/lang/IllegalStateException
      // try (132 -> 138): 138 java/lang/IllegalStateException
   }

   public static synchronized void R() {
      long var0 = a ^ 93539682874464L;
      T = (boolean)a<"e">(2364, 5449109666396371892L ^ var0);
      A.values().forEach(var0x -> var0x.forEach(ByteBufferBuilder::close));
      A.clear();
      Z = a<"e">(8602, 8219159002664817439L ^ var0);
   }

   static synchronized void w(Object[] param0) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 1
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast com/mojang/blaze3d/vertex/ByteBufferBuilder
      // 011: astore 2
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast java/lang/Long
      // 018: invokevirtual java/lang/Long.longValue ()J
      // 01b: lstore 3
      // 01c: pop
      // 01d: getstatic a/s9.a J
      // 020: lload 3
      // 021: lxor
      // 022: lstore 3
      // 023: ldc2_w -8619521499517296364
      // 026: lload 3
      // 027: invokedynamic Z (JJ)Ljava/lang/String; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: astore 5
      // 02e: aload 5
      // 030: getstatic a/s9.A Ljava/util/Map;
      // 033: iload 1
      // 034: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 037: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 03c: checkcast java/util/ArrayDeque
      // 03f: astore 6
      // 041: ifnonnull 112
      // 044: getstatic a/s9.T Z
      // 047: ifne 101
      // 04a: goto 057
      // 04d: ldc2_w -8619788054976877946
      // 050: lload 3
      // 051: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: iload 1
      // 058: ldc2_w 3817629668093493106
      // 05b: lload 3
      // 05c: lcmp
      // 05d: iflt 09f
      // 060: aload 5
      // 062: ifnonnull 09f
      // 065: goto 072
      // 068: ldc2_w -8619788054976877946
      // 06b: lload 3
      // 06c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: sipush 16161
      // 075: ldc2_w 8626306140292307555
      // 078: lload 3
      // 079: lxor
      // 07a: invokedynamic e (IJ)I bsm=a/s9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: if_icmpgt 101
      // 082: goto 08f
      // 085: ldc2_w -8619788054976877946
      // 088: lload 3
      // 089: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: getstatic a/s9.Z I
      // 092: goto 09f
      // 095: ldc2_w -8619788054976877946
      // 098: lload 3
      // 099: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: sipush 13584
      // 0a2: ldc2_w 1629113493575192668
      // 0a5: lload 3
      // 0a6: lxor
      // 0a7: invokedynamic e (IJ)I bsm=a/s9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: if_icmpge 101
      // 0af: aload 6
      // 0b1: aload 5
      // 0b3: ifnonnull 115
      // 0b6: goto 0c3
      // 0b9: ldc2_w -8619788054976877946
      // 0bc: lload 3
      // 0bd: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: ifnull 113
      // 0c6: goto 0d3
      // 0c9: ldc2_w -8619788054976877946
      // 0cc: lload 3
      // 0cd: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: aload 6
      // 0d5: lconst_0
      // 0d6: lload 3
      // 0d7: lcmp
      // 0d8: ifgt 115
      // 0db: aload 5
      // 0dd: ifnonnull 115
      // 0e0: goto 0ed
      // 0e3: ldc2_w -8619788054976877946
      // 0e6: lload 3
      // 0e7: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: invokevirtual java/util/ArrayDeque.size ()I
      // 0f0: bipush 4
      // 0f1: if_icmplt 113
      // 0f4: goto 101
      // 0f7: ldc2_w -8619788054976877946
      // 0fa: lload 3
      // 0fb: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 2
      // 102: invokevirtual com/mojang/blaze3d/vertex/ByteBufferBuilder.close ()V
      // 105: goto 112
      // 108: ldc2_w -8619788054976877946
      // 10b: lload 3
      // 10c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: return
      // 113: aload 6
      // 115: aload 5
      // 117: ifnonnull 144
      // 11a: ifnonnull 142
      // 11d: goto 12a
      // 120: ldc2_w -8619788054976877946
      // 123: lload 3
      // 124: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: new java/util/ArrayDeque
      // 12d: dup
      // 12e: invokespecial java/util/ArrayDeque.<init> ()V
      // 131: astore 6
      // 133: getstatic a/s9.A Ljava/util/Map;
      // 136: iload 1
      // 137: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13a: aload 6
      // 13c: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 141: pop
      // 142: aload 6
      // 144: aload 2
      // 145: invokevirtual java/util/ArrayDeque.addFirst (Ljava/lang/Object;)V
      // 148: lload 3
      // 149: lconst_0
      // 14a: lcmp
      // 14b: ifle 16d
      // 14e: getstatic a/s9.Z I
      // 151: bipush 1
      // 152: iadd
      // 153: putstatic a/s9.Z I
      // 156: ldc2_w -8619540562686522115
      // 159: lload 3
      // 15a: invokedynamic Z (JJ)Z bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: ifne 17a
      // 162: ldc "qRXgpb"
      // 164: ldc2_w -8619433684545410018
      // 167: lload 3
      // 168: invokedynamic Z (Ljava/lang/Object;JJ)V bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: goto 17a
      // 170: ldc2_w -8619788054976877946
      // 173: lload 3
      // 174: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: return
      // try (34 -> 37): 38 java/lang/IllegalStateException
      // try (35 -> 49): 50 java/lang/IllegalStateException
      // try (42 -> 60): 61 java/lang/IllegalStateException
      // try (54 -> 66): 67 java/lang/IllegalStateException
      // try (71 -> 80): 81 java/lang/IllegalStateException
      // try (77 -> 86): 87 java/lang/IllegalStateException
      // try (85 -> 98): 99 java/lang/IllegalStateException
      // try (91 -> 106): 107 java/lang/IllegalStateException
      // try (103 -> 113): 114 java/lang/IllegalStateException
      // try (120 -> 123): 124 java/lang/IllegalStateException
      // try (139 -> 157): 158 java/lang/IllegalStateException
   }

   private static int a(Object[] param0) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 1
      // 15: pop
      // 16: getstatic a/s9.a J
      // 19: lload 1
      // 1a: lxor
      // 1b: lstore 1
      // 1c: ldc2_w 1765801894907113972
      // 1f: lload 1
      // 20: invokedynamic Z (JJ)Ljava/lang/String; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 4
      // 27: iload 3
      // 28: aload 4
      // 2a: ifnonnull 61
      // 2d: ifge 50
      // 30: goto 3d
      // 33: ldc2_w 1765536142590556774
      // 36: lload 1
      // 37: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: new java/lang/IllegalArgumentException
      // 40: dup
      // 41: aconst_null
      // 42: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 45: athrow
      // 46: ldc2_w 1765536142590556774
      // 49: lload 1
      // 4a: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: sipush 7852
      // 53: ldc2_w 2570106614512380682
      // 56: lload 1
      // 57: lxor
      // 58: invokedynamic e (IJ)I bsm=a/s9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: iload 3
      // 5e: invokestatic java/lang/Math.max (II)I
      // 61: istore 5
      // 63: iload 5
      // 65: aload 4
      // 67: ifnonnull a3
      // 6a: sipush 357
      // 6d: lload 1
      // 6e: lconst_1
      // 6f: lcmp
      // 70: ifle a2
      // 73: ldc2_w 6895073430292755649
      // 76: lload 1
      // 77: lxor
      // 78: invokedynamic e (IJ)I bsm=a/s9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: if_icmple 9a
      // 80: goto 8d
      // 83: ldc2_w 1765536142590556774
      // 86: lload 1
      // 87: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: iload 5
      // 8f: ireturn
      // 90: ldc2_w 1765536142590556774
      // 93: lload 1
      // 94: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/s9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: iload 5
      // 9c: bipush 1
      // 9d: isub
      // 9e: invokestatic java/lang/Integer.highestOneBit (I)I
      // a1: bipush 1
      // a2: ishl
      // a3: ireturn
      // try (22 -> 26): 27 java/lang/IllegalStateException
      // try (25 -> 36): 36 java/lang/IllegalStateException
      // try (48 -> 61): 62 java/lang/IllegalStateException
      // try (51 -> 68): 68 java/lang/IllegalStateException
   }

   static {
      a();
      long var0 = a ^ 102882953534865L;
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
      String var6 = "\u001eWO\u0094H\u0012ðÁa9í=\u0012{p\u008c\u009e\u008bª\u0080tLìß\u0080»~Y\u0010Ä¼c\u008aëî<\u0005\u0000+8\u0014ÌaÈL\u009d\u0097dÛ\"äôg'5\u008f^.Û\u008d~+Y*";
      int var7 = "\u001eWO\u0094H\u0012ðÁa9í=\u0012{p\u008c\u009e\u008bª\u0080tLìß\u0080»~Y\u0010Ä¼c\u008aëî<\u0005\u0000+8\u0014ÌaÈL\u009d\u0097dÛ\"äôg'5\u008f^.Û\u008d~+Y*"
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
                     s = a<"e">(32175, var0 ^ 7395030430848345813L);
                     N = a<"e">(1521, var0 ^ 8123764467595943561L);
                     g = a<"e">(20242, var0 ^ 3764702018070467692L);
                     l = a<"e">(11511, var0 ^ 682715755684771723L);
                     A = new HashMap<>();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "]^©¨¤Á\u0086Ã(¹Æ\u0086\t\u0003éO";
                  var7 = "]^©¨¤Á\u0086Ã(¹Æ\u0086\t\u0003éO".length();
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

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27943;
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
         throw new RuntimeException("a/s9", var15);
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
         throw new RuntimeException("a/s9" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 12;
         case 1 -> 28;
         case 2 -> 18;
         case 3 -> 59;
         case 4 -> 2;
         case 5 -> 16;
         case 6 -> 38;
         case 7 -> 44;
         case 8 -> 50;
         case 9 -> 56;
         case 10 -> 51;
         case 11 -> 15;
         case 12 -> 36;
         case 13 -> 60;
         case 14 -> 46;
         case 15 -> 24;
         case 16 -> 55;
         case 17 -> 3;
         case 18 -> 14;
         case 19 -> 53;
         case 20 -> 41;
         case 21 -> 22;
         case 22 -> 5;
         case 23 -> 35;
         case 24 -> 11;
         case 25 -> 63;
         case 26 -> 21;
         case 27 -> 20;
         case 28 -> 26;
         case 29 -> 6;
         case 30 -> 31;
         case 31 -> 7;
         case 32 -> 57;
         case 33 -> 4;
         case 34 -> 10;
         case 35 -> 8;
         case 36 -> 61;
         case 37 -> 23;
         case 38 -> 54;
         case 39 -> 34;
         case 40 -> 32;
         case 41 -> 62;
         case 42 -> 47;
         case 43 -> 25;
         case 44 -> 49;
         case 45 -> 48;
         case 46 -> 40;
         case 47 -> 42;
         case 48 -> 33;
         case 49 -> 0;
         case 50 -> 19;
         case 51 -> 52;
         case 52 -> 30;
         case 53 -> 27;
         case 54 -> 39;
         case 55 -> 1;
         case 56 -> 43;
         case 57 -> 45;
         case 58 -> 17;
         case 59 -> 29;
         case 60 -> 9;
         case 61 -> 37;
         case 62 -> 58;
         default -> 13;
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
      e[0] = "\u001f\\<[";
      e[1] = "\u0010AW'#D\u001bNFh^\\\bIO!";
      e[2] = "\u0016y<u";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = "\\8\u007fZ";
      e[6] = ",RZ\u007fS\u001d']K04\u001d*VK\u007f\u0011\"2RX{8\t%V\\j\u0014\u001e(";
      e[7] = "&VF\u0010A\u000f-YW_ \u0001&RS\u0005";
      e[8] = "[$\u001djaQ\n8}\b\u001e\n[ \f3d\t\t3\u0001U";
      e[9] = "\fV;,4n\\D%{\u000eZ5\u0003'vwwU@!zo\u0013";
      e[10] = "6z00\u0004Ufh.g>P\u000f/,jGLol*f_(5j>6QO?{?\">";
      e[11] = "NKBMl:\u001fW\"\u0011\u0013aNOS\u0014ib\u001c\\^r)'\r[M\u0015#6\fO\"";
      e[12] = "v\fI\u001c:Y#NOT\u0005LMKX@e\u001f'\u000b\u000bC5%q\u001aQD?O1IR\u0014\u0005";
      e[13] = "672\u0017Rtf%,@hi\u000fb.M\u0011mo!(A\t\t";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, s9.class.getClassLoader());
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
            var12 = b(522946274003722L, 0L);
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
            var23 = b(522946274003722L, 0L);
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
            var23 = b(522946274003722L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'a' && var8 != 218 && var8 != '$' && var8 != 'd') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("a/s9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
