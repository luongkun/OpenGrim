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
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum Ma {
   private static final List<String> R;
   private static final Map<String, gv> T;
   private static final long a = odd.Ep(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[7];
   private static final String[] i = new String[7];

   public static BE b(Ey var0) {
      return o(var0.fR());
   }

   public static BE o(CPN param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ma.a J
      // 03: ldc2_w 131795285280226
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5687011406447757342
      // 0b: lload 1
      // 0c: invokedynamic I (JJ)[La/AY; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 38
      // 17: instanceof a/JW
      // 1a: ifeq 41
      // 1d: goto 2a
      // 20: ldc2_w -5687123390145496312
      // 23: lload 1
      // 24: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -5687123390145496312
      // 31: lload 1
      // 32: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: checkcast a/JW
      // 3b: astore 4
      // 3d: aload 3
      // 3e: ifnonnull 59
      // 41: new java/lang/IllegalArgumentException
      // 44: dup
      // 45: aload 0
      // 46: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 49: pop
      // 4a: aconst_null
      // 4b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4e: athrow
      // 4f: ldc2_w -5687123390145496312
      // 52: lload 1
      // 53: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: getstatic a/IQ.d [I
      // 5c: aload 4
      // 5e: invokevirtual a/JW.ordinal ()I
      // 61: iaload
      // 62: lookupswitch 26 2 1 46 2 52
      // 7c: new java/lang/MatchException
      // 7f: dup
      // 80: aconst_null
      // 81: aconst_null
      // 82: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 85: athrow
      // 86: ldc2_w -5687123390145496312
      // 89: lload 1
      // 8a: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: getstatic a/BE.x La/BE;
      // 93: goto 99
      // 96: getstatic a/BE.a La/BE;
      // 99: areturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (26 -> 36): 36 java/lang/IllegalArgumentException
      // try (40 -> 51): 51 java/lang/IllegalArgumentException
   }

   public static gv b(Ey param0, i3 param1, CPh param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Ma.a J
      // 003: ldc2_w 132150597170795
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 56683300276090
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 81783194158791
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w -9035730840409537429
      // 01b: lload 3
      // 01c: invokedynamic I (JJ)[La/AY; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 0
      // 022: invokestatic a/Ma.b (La/Ey;)La/BE;
      // 025: astore 10
      // 027: astore 9
      // 029: aload 0
      // 02a: aload 1
      // 02b: lload 7
      // 02d: bipush 3
      // 02e: anewarray 134
      // 031: dup_x2
      // 032: dup_x2
      // 033: pop
      // 034: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 037: bipush 2
      // 038: swap
      // 039: aastore
      // 03a: dup_x1
      // 03b: swap
      // 03c: bipush 1
      // 03d: swap
      // 03e: aastore
      // 03f: dup_x1
      // 040: swap
      // 041: bipush 0
      // 042: swap
      // 043: aastore
      // 044: invokestatic a/Ma.k ([Ljava/lang/Object;)La/CPx;
      // 047: astore 11
      // 049: aload 10
      // 04b: invokevirtual a/BE.name ()Ljava/lang/String;
      // 04e: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 051: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 054: aload 2
      // 055: invokevirtual a/CPh.name ()Ljava/lang/String;
      // 058: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 05b: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 05e: aload 11
      // 060: aload 9
      // 062: ifnull 094
      // 065: invokevirtual a/CPx.d ()La/Kk;
      // 068: ifnonnull 092
      // 06b: goto 078
      // 06e: ldc2_w -9035829962963105663
      // 071: lload 3
      // 072: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: sipush 3417
      // 07b: ldc2_w 7346135376568469758
      // 07e: lload 3
      // 07f: lxor
      // 080: invokedynamic d (IJ)Ljava/lang/String; bsm=a/Ma.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: goto 0a0
      // 088: ldc2_w -9035829962963105663
      // 08b: lload 3
      // 08c: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 11
      // 094: invokevirtual a/CPx.d ()La/Kk;
      // 097: invokevirtual a/Kk.name ()Ljava/lang/String;
      // 09a: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 09d: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 0a0: aload 11
      // 0a2: invokevirtual a/CPx.n ()La/Fw;
      // 0a5: invokevirtual a/Fw.name ()Ljava/lang/String;
      // 0a8: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 0ab: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 0ae: aload 11
      // 0b0: invokevirtual a/CPx.a ()Z
      // 0b3: aload 9
      // 0b5: ifnull 0d5
      // 0b8: ifeq 0d8
      // 0bb: goto 0c8
      // 0be: ldc2_w -9035829962963105663
      // 0c1: lload 3
      // 0c2: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: sipush 26077
      // 0cb: ldc2_w 3659423312750707372
      // 0ce: lload 3
      // 0cf: lxor
      // 0d0: invokedynamic q (IJ)I bsm=a/Ma.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: goto 0e5
      // 0d8: sipush 27060
      // 0db: ldc2_w 786462295930867396
      // 0de: lload 3
      // 0df: lxor
      // 0e0: invokedynamic q (IJ)I bsm=a/Ma.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: aload 11
      // 0e7: invokevirtual a/CPx.k ()Z
      // 0ea: aload 9
      // 0ec: ifnull 10c
      // 0ef: ifeq 10f
      // 0f2: goto 0ff
      // 0f5: ldc2_w -9035829962963105663
      // 0f8: lload 3
      // 0f9: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: sipush 26077
      // 102: ldc2_w 3659423312750707372
      // 105: lload 3
      // 106: lxor
      // 107: invokedynamic q (IJ)I bsm=a/Ma.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: goto 11c
      // 10f: sipush 27060
      // 112: ldc2_w 786462295930867396
      // 115: lload 3
      // 116: lxor
      // 117: invokedynamic q (IJ)I bsm=a/Ma.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: istore 13
      // 11e: istore 14
      // 120: astore 15
      // 122: astore 16
      // 124: astore 17
      // 126: ldc "_"
      // 128: aload 17
      // 12a: ldc "_"
      // 12c: aload 16
      // 12e: sipush 4726
      // 131: ldc2_w 4584116232737445844
      // 134: lload 3
      // 135: lxor
      // 136: invokedynamic d (IJ)Ljava/lang/String; bsm=a/Ma.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 15
      // 13d: sipush 14768
      // 140: ldc2_w 3114380450800663573
      // 143: lload 3
      // 144: lxor
      // 145: invokedynamic d (IJ)Ljava/lang/String; bsm=a/Ma.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: iload 14
      // 14c: sipush 28603
      // 14f: ldc2_w 4349911908843923999
      // 152: lload 3
      // 153: lxor
      // 154: invokedynamic d (IJ)Ljava/lang/String; bsm=a/Ma.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: iload 13
      // 15b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;C)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // 160: astore 12
      // 162: getstatic a/Ma.T Ljava/util/Map;
      // 165: aload 12
      // 167: aload 2
      // 168: aload 10
      // 16a: aload 11
      // 16c: lload 5
      // 16e: invokedynamic apply (La/CPh;La/BE;La/CPx;J)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Ma.lambda$pipeline$0 (La/CPh;La/BE;La/CPx;JLjava/lang/String;)La/gv;, (Ljava/lang/String;)La/gv; ]
      // 173: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 178: checkcast a/gv
      // 17b: areturn
      // try (45 -> 58): 59 java/lang/IllegalArgumentException
      // try (56 -> 69): 69 java/lang/IllegalArgumentException
      // try (78 -> 88): 89 java/lang/IllegalArgumentException
      // try (104 -> 109): 110 java/lang/IllegalArgumentException
   }

   private static CPx k(Object[] param0) {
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
      // 004: checkcast a/i3
      // 007: astore 4
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 1
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/Ey
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic a/Ma.a J
      // 01e: lload 1
      // 01f: lxor
      // 020: lstore 1
      // 021: lload 1
      // 022: dup2
      // 023: ldc2_w 57052231866890
      // 026: lxor
      // 027: lstore 5
      // 029: pop2
      // 02a: ldc2_w 3507646528599668316
      // 02d: lload 1
      // 02e: invokedynamic I (JJ)[La/AY; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: astore 7
      // 035: aload 4
      // 037: getstatic a/i3.q La/i3;
      // 03a: if_acmpne 063
      // 03d: aload 3
      // 03e: invokevirtual a/Ey.Sw ()Z
      // 041: aload 7
      // 043: ifnull 064
      // 046: goto 053
      // 049: ldc2_w 3507534209911192246
      // 04c: lload 1
      // 04d: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: ifeq 067
      // 056: goto 063
      // 059: ldc2_w 3507534209911192246
      // 05c: lload 1
      // 05d: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: bipush 1
      // 064: goto 068
      // 067: bipush 0
      // 068: istore 8
      // 06a: invokestatic a/CPx.e ()La/jM;
      // 06d: aload 3
      // 06e: invokevirtual a/Ey.UM ()La/pD;
      // 071: invokeinterface a/pD.properties ()La/m; 1
      // 076: invokevirtual a/m.Ci ()La/KO;
      // 079: lload 5
      // 07b: dup2_x1
      // 07c: pop2
      // 07d: iload 8
      // 07f: bipush 3
      // 080: anewarray 134
      // 083: dup_x1
      // 084: swap
      // 085: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 088: bipush 2
      // 089: swap
      // 08a: aastore
      // 08b: dup_x1
      // 08c: swap
      // 08d: bipush 1
      // 08e: swap
      // 08f: aastore
      // 090: dup_x2
      // 091: dup_x2
      // 092: pop
      // 093: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 096: bipush 0
      // 097: swap
      // 098: aastore
      // 099: invokestatic a/Ma.a ([Ljava/lang/Object;)La/Kk;
      // 09c: invokevirtual a/jM.N (La/Kk;)La/jM;
      // 09f: aload 3
      // 0a0: invokevirtual a/Ey.Sh ()Z
      // 0a3: aload 7
      // 0a5: ifnull 0b9
      // 0a8: ifne 0bc
      // 0ab: goto 0b8
      // 0ae: ldc2_w 3507534209911192246
      // 0b1: lload 1
      // 0b2: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: bipush 1
      // 0b9: goto 0bd
      // 0bc: bipush 0
      // 0bd: invokevirtual a/jM.X (Z)La/jM;
      // 0c0: aload 3
      // 0c1: invokevirtual a/Ey.S3 ()Z
      // 0c4: ifeq 0ea
      // 0c7: aload 4
      // 0c9: getstatic a/i3.Z La/i3;
      // 0cc: if_acmpeq 0ea
      // 0cf: goto 0dc
      // 0d2: ldc2_w 3507534209911192246
      // 0d5: lload 1
      // 0d6: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: bipush 1
      // 0dd: goto 0eb
      // 0e0: ldc2_w 3507534209911192246
      // 0e3: lload 1
      // 0e4: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: bipush 0
      // 0eb: invokevirtual a/jM.m (Z)La/jM;
      // 0ee: aload 3
      // 0ef: invokevirtual a/Ey.SV ()Z
      // 0f2: ifeq 118
      // 0f5: aload 4
      // 0f7: getstatic a/i3.o La/i3;
      // 0fa: if_acmpeq 118
      // 0fd: goto 10a
      // 100: ldc2_w 3507534209911192246
      // 103: lload 1
      // 104: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: bipush 1
      // 10b: goto 119
      // 10e: ldc2_w 3507534209911192246
      // 111: lload 1
      // 112: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: bipush 0
      // 119: invokevirtual a/jM.g (Z)La/jM;
      // 11c: invokevirtual a/jM.L ()La/CPx;
      // 11f: areturn
      // try (32 -> 39): 40 java/lang/IllegalArgumentException
      // try (35 -> 45): 46 java/lang/IllegalArgumentException
      // try (54 -> 90): 91 java/lang/IllegalArgumentException
      // try (98 -> 105): 106 java/lang/IllegalArgumentException
      // try (102 -> 112): 112 java/lang/IllegalArgumentException
      // try (117 -> 124): 125 java/lang/IllegalArgumentException
      // try (121 -> 131): 131 java/lang/IllegalArgumentException
   }

   private static Kk a(Object[] param0) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Boolean
      // 11: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 14: istore 2
      // 15: pop
      // 16: getstatic a/Ma.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w -7036914899252537178
      // 1f: lload 3
      // 20: invokedynamic I (JJ)[La/AY; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 5
      // 27: getstatic a/IQ.H [I
      // 2a: aload 0
      // 2b: bipush 1
      // 2c: aaload
      // 2d: checkcast a/KO
      // 30: invokevirtual a/KO.ordinal ()I
      // 33: iaload
      // 34: aload 5
      // 36: ifnull 7b
      // 39: tableswitch 65 1 3 37 53 59
      // 54: ldc2_w -7037101982733052852
      // 57: lload 3
      // 58: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: getstatic a/Kk.h La/Kk;
      // 61: goto 91
      // 64: ldc2_w -7037101982733052852
      // 67: lload 3
      // 68: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: getstatic a/Kk.g La/Kk;
      // 71: goto 91
      // 74: getstatic a/Kk.s La/Kk;
      // 77: goto 91
      // 7a: iload 2
      // 7b: ifeq 8e
      // 7e: getstatic a/Kk.V La/Kk;
      // 81: goto 91
      // 84: ldc2_w -7037101982733052852
      // 87: lload 3
      // 88: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ma.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: getstatic a/Kk.z La/Kk;
      // 91: areturn
      // try (22 -> 32): 32 java/lang/IllegalArgumentException
      // try (31 -> 38): 38 java/lang/IllegalArgumentException
      // try (47 -> 50): 50 java/lang/IllegalArgumentException
   }

   static {
      long var20 = a ^ 104026810449915L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[6];
      int var16 = 0;
      String var15 = "¸\u008cþËçz(PÛÀ¹mG]\u0091Ú ©#cñ÷ó·\u0015çöuÄ\u008aW¼\u0095\r#Èë¬Xù7.Ìj\rùQ¿¶\u0010Ôm«´\u001fTvýÃ½\u0080\u001dÿ\u0000\u00adP\u0010ä\u0090À\u009bA$\u009f\u0016»Uöè$zi\\";
      int var17 = "¸\u008cþËçz(PÛÀ¹mG]\u0091Ú ©#cñ÷ó·\u0015çöuÄ\u008aW¼\u0095\r#Èë¬Xù7.Ìj\rùQ¿¶\u0010Ôm«´\u001fTvýÃ½\u0080\u001dÿ\u0000\u00adP\u0010ä\u0090À\u009bA$\u009f\u0016»Uöè$zi\\"
         .length();
      char var14 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var33;
                  if ((var23 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "£9FFÃ\u000b\u0082>\u001eÐ!&e ¾%";
                     int var5 = "£9FFÃ\u000b\u0082>\u001eÐ!&e ¾%".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new ConcurrentHashMap();
                     R = List.of(a<"d">(17811, 76028415986518437L ^ var20));
                     T = new ConcurrentHashMap<>();
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var33;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "\u0019± Hý5\u008f:\u00948¤¹ÿf\u0091\u0090\u0010-°ò£öæ\u009eÀ\u0016id\u000ea¼Ì\u009c";
                  var17 = "\u0019± Hý5\u008f:\u00948¤¹ÿf\u0091\u0090\u0010-°ò£öæ\u009eÀ\u0016id\u000ea¼Ì\u009c".length();
                  var14 = 16;
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18236;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Ma", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/Ma" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26090;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Ma", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Ma" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 41;
         case 1 -> 4;
         case 2 -> 3;
         case 3 -> 62;
         case 4 -> 9;
         case 5 -> 35;
         case 6 -> 61;
         case 7 -> 29;
         case 8 -> 24;
         case 9 -> 12;
         case 10 -> 60;
         case 11 -> 16;
         case 12 -> 49;
         case 13 -> 39;
         case 14 -> 6;
         case 15 -> 34;
         case 16 -> 7;
         case 17 -> 51;
         case 18 -> 8;
         case 19 -> 25;
         case 20 -> 19;
         case 21 -> 32;
         case 22 -> 54;
         case 23 -> 40;
         case 24 -> 22;
         case 25 -> 52;
         case 26 -> 0;
         case 27 -> 21;
         case 28 -> 10;
         case 29 -> 43;
         case 30 -> 15;
         case 31 -> 50;
         case 32 -> 36;
         case 33 -> 47;
         case 34 -> 56;
         case 35 -> 23;
         case 36 -> 1;
         case 37 -> 38;
         case 38 -> 55;
         case 39 -> 46;
         case 40 -> 58;
         case 41 -> 42;
         case 42 -> 44;
         case 43 -> 18;
         case 44 -> 45;
         case 45 -> 37;
         case 46 -> 13;
         case 47 -> 17;
         case 48 -> 57;
         case 49 -> 28;
         case 50 -> 20;
         case 51 -> 33;
         case 52 -> 5;
         case 53 -> 63;
         case 54 -> 26;
         case 55 -> 53;
         case 56 -> 2;
         case 57 -> 48;
         case 58 -> 31;
         case 59 -> 11;
         case 60 -> 14;
         case 61 -> 27;
         case 62 -> 30;
         default -> 59;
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

   private static void a() {
      h[0] = "\\(\u0007\u0010";
      h[1] = "/X\u0015A\u0012\f$W\u0004\u000eu\f)\\\u0004AP!7^\u0016MY\u000e1|\u001bCY\u00101P\fN";
      h[2] = "xfwc";
      h[3] = "j\u0011PW-\u0016\n";
      h[4] = "\\\u000fU\u0013w\u0014W\u0000D\\\u0016\u001a\\\u000b@\u0006";
      h[5] = "G\n8p`x]\r`Kk\u0018\\Pa paG\u000fnK~ \u001f\u0003,2e\u007f\u0010h";
      h[6] = "q//\u00031\b9%b\u0012^jHu`\u0010aI./6\u001ba1";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, Ma.class.getClassLoader());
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
            var12 = b(311826370513717L, 0L);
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
            var23 = b(311826370513717L, 0L);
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
            var23 = b(311826370513717L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 198 && var8 != 'h' && var8 != 'c' && var8 != 'm') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("a/Ma" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
