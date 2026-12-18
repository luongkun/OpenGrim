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

public class nD {
   private static final int T;
   private static final long a = odd.JH(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[7];
   private static final String[] i = new String[7];

   static List O(Object[] param0) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic a/nD.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: lload 1
      // 013: dup2
      // 014: ldc2_w 731837689800
      // 017: lxor
      // 018: lstore 3
      // 019: dup2
      // 01a: ldc2_w 26389996580012
      // 01d: lxor
      // 01e: dup2
      // 01f: bipush 32
      // 021: lushr
      // 022: l2i
      // 023: istore 5
      // 025: dup2
      // 026: bipush 32
      // 028: lshl
      // 029: bipush 40
      // 02b: lushr
      // 02c: l2i
      // 02d: istore 6
      // 02f: dup2
      // 030: bipush 56
      // 032: lshl
      // 033: bipush 56
      // 035: lushr
      // 036: l2i
      // 037: istore 7
      // 039: pop2
      // 03a: pop2
      // 03b: new java/util/ArrayList
      // 03e: dup
      // 03f: invokespecial java/util/ArrayList.<init> ()V
      // 042: astore 9
      // 044: ldc2_w 4545583615742267261
      // 047: lload 1
      // 048: invokedynamic Æ (JJ)Ljava/lang/String; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: invokestatic a/ia.N ()La/ia;
      // 050: invokeinterface a/ia.q ()La/aa; 1
      // 055: astore 10
      // 057: astore 8
      // 059: getstatic a/an.L La/mx;
      // 05c: aload 8
      // 05e: ifnull 086
      // 061: invokeinterface a/mx.j ()La/CE2; 1
      // 066: ifnull 0cf
      // 069: goto 076
      // 06c: ldc2_w 4545806417272555647
      // 06f: lload 1
      // 070: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: getstatic a/an.L La/mx;
      // 079: goto 086
      // 07c: ldc2_w 4545806417272555647
      // 07f: lload 1
      // 080: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: invokeinterface a/mx.t ()Z 1
      // 08b: lconst_0
      // 08c: lload 1
      // 08d: lcmp
      // 08e: ifge 0cc
      // 091: aload 8
      // 093: ifnull 0cc
      // 096: ifne 0cf
      // 099: goto 0a6
      // 09c: ldc2_w 4545806417272555647
      // 09f: lload 1
      // 0a0: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 10
      // 0a8: aload 8
      // 0aa: ifnull 112
      // 0ad: goto 0ba
      // 0b0: ldc2_w 4545806417272555647
      // 0b3: lload 1
      // 0b4: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: invokeinterface a/aa.P ()Z 1
      // 0bf: goto 0cc
      // 0c2: ldc2_w 4545806417272555647
      // 0c5: lload 1
      // 0c6: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: ifne 0dc
      // 0cf: aload 9
      // 0d1: areturn
      // 0d2: ldc2_w 4545806417272555647
      // 0d5: lload 1
      // 0d6: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 10
      // 0de: iload 5
      // 0e0: iload 6
      // 0e2: iload 7
      // 0e4: i2b
      // 0e5: aload 9
      // 0e7: bipush 5
      // 0e8: anewarray 4
      // 0eb: dup_x1
      // 0ec: swap
      // 0ed: bipush 4
      // 0ee: swap
      // 0ef: aastore
      // 0f0: dup_x1
      // 0f1: swap
      // 0f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f5: bipush 3
      // 0f6: swap
      // 0f7: aastore
      // 0f8: dup_x1
      // 0f9: swap
      // 0fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fd: bipush 2
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x1
      // 101: swap
      // 102: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 105: bipush 1
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: bipush 0
      // 10b: swap
      // 10c: aastore
      // 10d: invokestatic a/nD.w ([Ljava/lang/Object;)V
      // 110: aload 10
      // 112: aload 9
      // 114: lload 3
      // 115: bipush 3
      // 116: anewarray 4
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11f: bipush 2
      // 120: swap
      // 121: aastore
      // 122: dup_x1
      // 123: swap
      // 124: bipush 1
      // 125: swap
      // 126: aastore
      // 127: dup_x1
      // 128: swap
      // 129: bipush 0
      // 12a: swap
      // 12b: aastore
      // 12c: invokestatic a/nD.F ([Ljava/lang/Object;)V
      // 12f: aload 9
      // 131: areturn
      // try (52 -> 57): 58 a/Pl
      // try (55 -> 63): 64 a/Pl
      // try (68 -> 76): 77 a/Pl
      // try (75 -> 84): 85 a/Pl
      // try (81 -> 90): 91 a/Pl
      // try (95 -> 98): 98 a/Pl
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
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/util/List
      // 012: astore 5
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast java/lang/Integer
      // 01a: invokevirtual java/lang/Integer.intValue ()I
      // 01d: istore 2
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 3
      // 028: pop
      // 029: iload 3
      // 02a: i2l
      // 02b: bipush 32
      // 02d: lshl
      // 02e: iload 2
      // 02f: i2l
      // 030: bipush 40
      // 032: lshl
      // 033: bipush 32
      // 035: lushr
      // 036: lor
      // 037: iload 4
      // 039: i2l
      // 03a: bipush 56
      // 03c: lshl
      // 03d: bipush 56
      // 03f: lushr
      // 040: lor
      // 041: getstatic a/nD.a J
      // 044: lxor
      // 045: lstore 6
      // 047: lload 6
      // 049: dup2
      // 04a: ldc2_w 113537778508278
      // 04d: lxor
      // 04e: lstore 8
      // 050: dup2
      // 051: ldc2_w 79575047071824
      // 054: lxor
      // 055: lstore 10
      // 057: pop2
      // 058: ldc2_w 938828738444492143
      // 05b: lload 6
      // 05d: invokedynamic Æ (JJ)Ljava/lang/String; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: invokestatic a/_P.e ()La/Ly;
      // 065: astore 13
      // 067: astore 12
      // 069: aload 0
      // 06a: bipush 0
      // 06b: aaload
      // 06c: checkcast a/aa
      // 06f: invokeinterface a/aa.P ()Ljava/util/Collection; 1
      // 074: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 079: astore 14
      // 07b: aload 14
      // 07d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 082: ifeq 231
      // 085: aload 14
      // 087: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 08c: checkcast a/dH
      // 08f: astore 15
      // 091: aload 15
      // 093: invokeinterface a/dH.r ()La/ez; 1
      // 098: astore 16
      // 09a: aload 16
      // 09c: aload 12
      // 09e: ifnull 0c5
      // 0a1: ifnonnull 0c3
      // 0a4: goto 0b2
      // 0a7: ldc2_w 938922656528792173
      // 0aa: lload 6
      // 0ac: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: getstatic a/sa.D La/sa;
      // 0b5: goto 0cf
      // 0b8: ldc2_w 938922656528792173
      // 0bb: lload 6
      // 0bd: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 16
      // 0c5: invokeinterface a/ez.M ()La/Bd; 1
      // 0ca: invokeinterface a/Bd.P ()La/sa; 1
      // 0cf: astore 17
      // 0d1: aload 17
      // 0d3: invokevirtual a/sa.k ()Ljava/lang/String;
      // 0d6: invokestatic a/Nl.w (Ljava/lang/String;)Ljava/lang/String;
      // 0d9: astore 18
      // 0db: aload 15
      // 0dd: invokeinterface a/dH.L ()La/RR; 1
      // 0e2: invokevirtual a/RR.u ()Ljava/lang/String;
      // 0e5: astore 19
      // 0e7: aload 13
      // 0e9: aload 18
      // 0eb: invokevirtual a/Ly.m (Ljava/lang/String;)Z
      // 0ee: istore 20
      // 0f0: iload 20
      // 0f2: aload 12
      // 0f4: ifnull 14c
      // 0f7: ifne 14a
      // 0fa: goto 108
      // 0fd: ldc2_w 938922656528792173
      // 100: lload 6
      // 102: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 13
      // 10a: aload 19
      // 10c: invokevirtual a/Ly.V (Ljava/lang/String;)Z
      // 10f: iload 2
      // 110: ifle 14c
      // 113: aload 12
      // 115: ifnull 14c
      // 118: goto 126
      // 11b: ldc2_w 938922656528792173
      // 11e: lload 6
      // 120: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: ifne 14a
      // 129: goto 137
      // 12c: ldc2_w 938922656528792173
      // 12f: lload 6
      // 131: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 12
      // 139: ifnonnull 07b
      // 13c: goto 14a
      // 13f: ldc2_w 938922656528792173
      // 142: lload 6
      // 144: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: iload 20
      // 14c: ifeq 1c1
      // 14f: aload 16
      // 151: iload 3
      // 152: ifle 17b
      // 155: aload 12
      // 157: ifnull 17b
      // 15a: goto 168
      // 15d: ldc2_w 938922656528792173
      // 160: lload 6
      // 162: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: ifnull 1c1
      // 16b: goto 179
      // 16e: ldc2_w 938922656528792173
      // 171: lload 6
      // 173: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: aload 16
      // 17b: invokeinterface a/ez.n ()Ljava/util/Collection; 1
      // 180: invokeinterface java/util/Collection.size ()I 1
      // 185: iload 4
      // 187: ifge 19e
      // 18a: sipush 31571
      // 18d: ldc2_w 1422339023266275902
      // 190: lload 6
      // 192: lxor
      // 193: invokedynamic a (IJ)I bsm=a/nD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: if_icmpgt 1c1
      // 19b: sipush 29153
      // 19e: ldc2_w 4483252337872384368
      // 1a1: lload 6
      // 1a3: lxor
      // 1a4: invokedynamic g (IJ)Ljava/lang/String; bsm=a/nD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: aload 16
      // 1ab: invokeinterface a/ez.n ()Ljava/util/Collection; 1
      // 1b0: invokestatic java/lang/String.join (Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;
      // 1b3: goto 1c3
      // 1b6: ldc2_w 938922656528792173
      // 1b9: lload 6
      // 1bb: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: aload 19
      // 1c3: astore 21
      // 1c5: aload 5
      // 1c7: new a/jK
      // 1ca: dup
      // 1cb: aload 21
      // 1cd: lload 10
      // 1cf: aload 18
      // 1d1: bipush 2
      // 1d2: anewarray 4
      // 1d5: dup_x1
      // 1d6: swap
      // 1d7: bipush 1
      // 1d8: swap
      // 1d9: aastore
      // 1da: dup_x2
      // 1db: dup_x2
      // 1dc: pop
      // 1dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e0: bipush 0
      // 1e1: swap
      // 1e2: aastore
      // 1e3: invokestatic a/nD.L ([Ljava/lang/Object;)Ljava/lang/String;
      // 1e6: aload 17
      // 1e8: lload 8
      // 1ea: aload 16
      // 1ec: bipush 3
      // 1ed: anewarray 4
      // 1f0: dup_x1
      // 1f1: swap
      // 1f2: bipush 2
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x2
      // 1f6: dup_x2
      // 1f7: pop
      // 1f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fb: bipush 1
      // 1fc: swap
      // 1fd: aastore
      // 1fe: dup_x1
      // 1ff: swap
      // 200: bipush 0
      // 201: swap
      // 202: aastore
      // 203: invokestatic a/nD.U ([Ljava/lang/Object;)La/od;
      // 206: aload 15
      // 208: invokeinterface a/dH.P ()La/jg; 1
      // 20d: getstatic a/jg.d La/jg;
      // 210: if_acmpeq 222
      // 213: bipush 1
      // 214: goto 223
      // 217: ldc2_w 938922656528792173
      // 21a: lload 6
      // 21c: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: bipush 0
      // 223: invokespecial a/jK.<init> (Ljava/lang/String;Ljava/lang/String;La/od;Z)V
      // 226: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 22b: pop
      // 22c: aload 12
      // 22e: ifnonnull 07b
      // 231: iload 4
      // 233: ifgt 07b
      // 236: return
      // try (79 -> 83): 84 a/Pl
      // try (82 -> 90): 90 a/Pl
      // try (110 -> 114): 115 a/Pl
      // try (113 -> 126): 127 a/Pl
      // try (119 -> 132): 133 a/Pl
      // try (131 -> 139): 140 a/Pl
      // try (145 -> 151): 152 a/Pl
      // try (146 -> 157): 158 a/Pl
      // try (163 -> 182): 182 a/Pl
      // try (188 -> 238): 238 a/Pl
   }

   private static void F(Object[] param0) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/util/List
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/nD.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 140638977204882
      // 01e: lxor
      // 01f: lstore 5
      // 021: dup2
      // 022: ldc2_w 68553868638081
      // 025: lxor
      // 026: lstore 7
      // 028: dup2
      // 029: ldc2_w 89015358991156
      // 02c: lxor
      // 02d: lstore 9
      // 02f: pop2
      // 030: ldc2_w -3574877986398487029
      // 033: lload 3
      // 034: invokedynamic Æ (JJ)Ljava/lang/String; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 0
      // 03a: bipush 0
      // 03b: aaload
      // 03c: checkcast a/aa
      // 03f: invokeinterface a/aa.P ()Ljava/util/Collection; 1
      // 044: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 049: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/nD.lambda$vanished$0 (La/dH;)Ljava/lang/String;, (La/dH;)Ljava/lang/String; ]
      // 04e: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 053: invokestatic java/util/stream/Collectors.toSet ()Ljava/util/stream/Collector;
      // 056: invokeinterface java/util/stream/Stream.collect (Ljava/util/stream/Collector;)Ljava/lang/Object; 2
      // 05b: checkcast java/util/Set
      // 05e: astore 12
      // 060: astore 11
      // 062: invokestatic a/_P.e ()La/Ly;
      // 065: astore 13
      // 067: invokestatic a/ia.N ()La/ia;
      // 06a: invokeinterface a/ia.t ()La/vq; 1
      // 06f: invokeinterface a/vq.E ()Ljava/util/Collection; 1
      // 074: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 079: astore 14
      // 07b: aload 14
      // 07d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 082: ifeq 1fc
      // 085: aload 14
      // 087: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 08c: checkcast a/ez
      // 08f: astore 15
      // 091: aload 15
      // 093: invokeinterface a/ez.n ()Ljava/util/Collection; 1
      // 098: astore 16
      // 09a: aload 16
      // 09c: lconst_0
      // 09d: lload 3
      // 09e: lcmp
      // 09f: ifge 0c4
      // 0a2: aload 11
      // 0a4: ifnull 0c4
      // 0a7: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 0ac: lload 3
      // 0ad: lconst_0
      // 0ae: lcmp
      // 0af: ifle 082
      // 0b2: ifne 07b
      // 0b5: goto 0c2
      // 0b8: ldc2_w -3574836088893261559
      // 0bb: lload 3
      // 0bc: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: aload 16
      // 0c4: aload 11
      // 0c6: ifnull 0f5
      // 0c9: invokeinterface java/util/Collection.size ()I 1
      // 0ce: ldc2_w 5026545888978740121
      // 0d1: lload 3
      // 0d2: lcmp
      // 0d3: ifle 082
      // 0d6: sipush 31571
      // 0d9: ldc2_w 1422347364047626586
      // 0dc: lload 3
      // 0dd: lxor
      // 0de: invokedynamic a (IJ)I bsm=a/nD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: if_icmpgt 07b
      // 0e6: goto 0f3
      // 0e9: ldc2_w -3574836088893261559
      // 0ec: lload 3
      // 0ed: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 16
      // 0f5: lload 7
      // 0f7: aload 12
      // 0f9: bipush 3
      // 0fa: anewarray 4
      // 0fd: dup_x1
      // 0fe: swap
      // 0ff: bipush 2
      // 100: swap
      // 101: aastore
      // 102: dup_x2
      // 103: dup_x2
      // 104: pop
      // 105: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 108: bipush 1
      // 109: swap
      // 10a: aastore
      // 10b: dup_x1
      // 10c: swap
      // 10d: bipush 0
      // 10e: swap
      // 10f: aastore
      // 110: invokestatic a/nD.t ([Ljava/lang/Object;)Z
      // 113: ifeq 128
      // 116: aload 11
      // 118: ifnonnull 07b
      // 11b: goto 128
      // 11e: ldc2_w -3574836088893261559
      // 121: lload 3
      // 122: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 15
      // 12a: invokeinterface a/ez.M ()La/Bd; 1
      // 12f: invokeinterface a/Bd.P ()La/sa; 1
      // 134: astore 17
      // 136: aload 11
      // 138: aload 17
      // 13a: invokevirtual a/sa.k ()Ljava/lang/String;
      // 13d: invokestatic a/Nl.w (Ljava/lang/String;)Ljava/lang/String;
      // 140: astore 18
      // 142: lload 3
      // 143: lconst_0
      // 144: lcmp
      // 145: ifle 1f9
      // 148: ifnull 1f7
      // 14b: aload 13
      // 14d: aload 18
      // 14f: invokevirtual a/Ly.m (Ljava/lang/String;)Z
      // 152: ifne 19d
      // 155: goto 162
      // 158: ldc2_w -3574836088893261559
      // 15b: lload 3
      // 15c: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: aload 13
      // 164: aload 16
      // 166: invokevirtual a/Ly.i (Ljava/util/Collection;)Z
      // 169: aload 11
      // 16b: ifnull 1f6
      // 16e: goto 17b
      // 171: ldc2_w -3574836088893261559
      // 174: lload 3
      // 175: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: ifne 19d
      // 17e: goto 18b
      // 181: ldc2_w -3574836088893261559
      // 184: lload 3
      // 185: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: aload 11
      // 18d: ifnonnull 07b
      // 190: goto 19d
      // 193: ldc2_w -3574836088893261559
      // 196: lload 3
      // 197: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: aload 2
      // 19e: new a/jK
      // 1a1: dup
      // 1a2: sipush 29153
      // 1a5: ldc2_w 4483243911189459476
      // 1a8: lload 3
      // 1a9: lxor
      // 1aa: invokedynamic g (IJ)Ljava/lang/String; bsm=a/nD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: aload 16
      // 1b1: invokestatic java/lang/String.join (Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;
      // 1b4: lload 9
      // 1b6: aload 18
      // 1b8: bipush 2
      // 1b9: anewarray 4
      // 1bc: dup_x1
      // 1bd: swap
      // 1be: bipush 1
      // 1bf: swap
      // 1c0: aastore
      // 1c1: dup_x2
      // 1c2: dup_x2
      // 1c3: pop
      // 1c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c7: bipush 0
      // 1c8: swap
      // 1c9: aastore
      // 1ca: invokestatic a/nD.L ([Ljava/lang/Object;)Ljava/lang/String;
      // 1cd: aload 17
      // 1cf: lload 5
      // 1d1: aload 15
      // 1d3: bipush 3
      // 1d4: anewarray 4
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: bipush 2
      // 1da: swap
      // 1db: aastore
      // 1dc: dup_x2
      // 1dd: dup_x2
      // 1de: pop
      // 1df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e2: bipush 1
      // 1e3: swap
      // 1e4: aastore
      // 1e5: dup_x1
      // 1e6: swap
      // 1e7: bipush 0
      // 1e8: swap
      // 1e9: aastore
      // 1ea: invokestatic a/nD.U ([Ljava/lang/Object;)La/od;
      // 1ed: bipush 0
      // 1ee: invokespecial a/jK.<init> (Ljava/lang/String;Ljava/lang/String;La/od;Z)V
      // 1f1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1f6: pop
      // 1f7: aload 11
      // 1f9: ifnonnull 07b
      // 1fc: lconst_1
      // 1fd: lload 3
      // 1fe: lcmp
      // 1ff: ifge 07b
      // 202: return
      // try (64 -> 77): 78 a/Pl
      // try (83 -> 96): 97 a/Pl
      // try (102 -> 127): 128 a/Pl
      // try (145 -> 150): 151 a/Pl
      // try (146 -> 160): 161 a/Pl
      // try (155 -> 166): 167 a/Pl
      // try (165 -> 173): 174 a/Pl
   }

   private static boolean t(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/nD.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 2836166896896137012
      // 15: lload 2
      // 16: invokedynamic Æ (JJ)Ljava/lang/String; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: bipush 0
      // 1d: aaload
      // 1e: checkcast java/util/Collection
      // 21: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 26: astore 6
      // 28: astore 5
      // 2a: aload 6
      // 2c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 31: ifeq 81
      // 34: aload 6
      // 36: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3b: checkcast java/lang/String
      // 3e: astore 7
      // 40: aload 0
      // 41: bipush 2
      // 42: aaload
      // 43: checkcast java/util/Set
      // 46: aload 7
      // 48: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 4d: aload 5
      // 4f: lload 2
      // 50: lconst_1
      // 51: lcmp
      // 52: ifle 5a
      // 55: ifnull 82
      // 58: aload 5
      // 5a: ifnull 7b
      // 5d: goto 6a
      // 60: ldc2_w 2836366342257954870
      // 63: lload 2
      // 64: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: ifeq 7c
      // 6d: goto 7a
      // 70: ldc2_w 2836366342257954870
      // 73: lload 2
      // 74: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: bipush 1
      // 7b: ireturn
      // 7c: aload 5
      // 7e: ifnonnull 2a
      // 81: bipush 0
      // 82: ireturn
      // try (29 -> 43): 44 a/Pl
      // try (41 -> 49): 50 a/Pl
   }

   private static String L(Object[] param0) {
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
      // 04: checkcast java/lang/String
      // 07: astore 3
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic a/nD.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -294571908566774911
      // 1c: lload 1
      // 1d: invokedynamic Æ (JJ)Ljava/lang/String; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 3
      // 25: aload 4
      // 27: ifnull 57
      // 2a: invokevirtual java/lang/String.isBlank ()Z
      // 2d: ifeq 5a
      // 30: goto 3d
      // 33: ldc2_w -294525604558140285
      // 36: lload 1
      // 37: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: sipush 29767
      // 40: ldc2_w 1425427966492099129
      // 43: lload 1
      // 44: lxor
      // 45: invokedynamic g (IJ)Ljava/lang/String; bsm=a/nD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: goto 57
      // 4d: ldc2_w -294525604558140285
      // 50: lload 1
      // 51: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: goto 5b
      // 5a: aload 3
      // 5b: areturn
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 36): 37 a/Pl
   }

   private static od U(Object[] param0) {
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
      // 004: checkcast a/ez
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/nD.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: ldc2_w -986473635536666073
      // 01c: lload 3
      // 01d: invokedynamic Æ (JJ)Ljava/lang/String; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: aload 0
      // 023: bipush 0
      // 024: aaload
      // 025: checkcast a/sa
      // 028: invokevirtual a/sa.fa ()Ljava/util/List;
      // 02b: astore 6
      // 02d: astore 5
      // 02f: aload 6
      // 031: invokeinterface java/util/List.isEmpty ()Z 1
      // 036: dup
      // 037: istore 10
      // 039: aload 5
      // 03b: ifnull 088
      // 03e: ifne 06b
      // 041: goto 04e
      // 044: ldc2_w -986414103028103899
      // 047: lload 3
      // 048: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: iload 10
      // 050: sipush 546
      // 053: ldc2_w 5562635432502518789
      // 056: lload 3
      // 057: lxor
      // 058: invokedynamic a (IJ)I bsm=a/nD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: lload 3
      // 05e: lconst_0
      // 05f: lcmp
      // 060: iflt 07a
      // 063: ixor
      // 064: istore 11
      // 066: aload 5
      // 068: ifnonnull 250
      // 06b: iload 10
      // 06d: sipush 18938
      // 070: ldc2_w 8266091271183380443
      // 073: lload 3
      // 074: lxor
      // 075: invokedynamic a (IJ)I bsm=a/nD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ixor
      // 07b: goto 088
      // 07e: ldc2_w -986414103028103899
      // 081: lload 3
      // 082: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: istore 11
      // 08a: aload 5
      // 08c: ldc2_w -2963446942355683092
      // 08f: lload 3
      // 090: lcmp
      // 091: ifgt 0a4
      // 094: ifnonnull 250
      // 097: aload 6
      // 099: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 09e: checkcast a/Bh
      // 0a1: invokevirtual a/Bh.ad ()Ljava/lang/Object;
      // 0a4: checkcast a/OX
      // 0a7: invokevirtual a/OX.P ()Z
      // 0aa: dup
      // 0ab: aload 5
      // 0ad: ifnull 109
      // 0b0: lload 3
      // 0b1: ldc2_w 3956330299162232736
      // 0b4: lcmp
      // 0b5: ifgt 262
      // 0b8: goto 0c5
      // 0bb: ldc2_w -986414103028103899
      // 0be: lload 3
      // 0bf: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: istore 10
      // 0c7: lload 3
      // 0c8: lconst_0
      // 0c9: lcmp
      // 0ca: iflt 0ef
      // 0cd: ifeq 0ed
      // 0d0: iload 10
      // 0d2: sipush 19136
      // 0d5: ldc2_w 1028245510436367588
      // 0d8: lload 3
      // 0d9: lconst_1
      // 0da: lload 3
      // 0db: lcmp
      // 0dc: ifgt 25c
      // 0df: lxor
      // 0e0: invokedynamic a (IJ)I bsm=a/nD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ixor
      // 0e6: istore 11
      // 0e8: aload 5
      // 0ea: ifnonnull 250
      // 0ed: iload 10
      // 0ef: sipush 28796
      // 0f2: ldc2_w 153517411123828314
      // 0f5: lload 3
      // 0f6: lxor
      // 0f7: invokedynamic a (IJ)I bsm=a/nD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: goto 109
      // 0ff: ldc2_w -986414103028103899
      // 102: lload 3
      // 103: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: ixor
      // 10a: lload 3
      // 10b: ldc2_w 2330768619799201900
      // 10e: lcmp
      // 10f: ifgt 263
      // 112: istore 11
      // 114: aload 5
      // 116: ifnonnull 250
      // 119: aload 6
      // 11b: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 120: checkcast a/Bh
      // 123: invokevirtual a/Bh.ad ()Ljava/lang/Object;
      // 126: checkcast a/OX
      // 129: invokevirtual a/OX.tG ()I
      // 12c: invokestatic a/od.A (I)La/od;
      // 12f: ldc2_w 255.0
      // 132: invokevirtual a/od.m (D)La/od;
      // 135: areturn
      // 136: ldc2_w -986414103028103899
      // 139: lload 3
      // 13a: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: bipush -1
      // 141: istore 7
      // 143: aload 6
      // 145: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 14a: astore 8
      // 14c: aload 8
      // 14e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 153: ifeq 1b9
      // 156: aload 8
      // 158: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 15d: checkcast a/Bh
      // 160: astore 9
      // 162: lload 3
      // 163: lconst_0
      // 164: lcmp
      // 165: ifle 1f2
      // 168: aload 5
      // 16a: ifnull 1f2
      // 16d: aload 9
      // 16f: invokevirtual a/Bh.ad ()Ljava/lang/Object;
      // 172: checkcast a/OX
      // 175: aload 5
      // 177: ifnull 1af
      // 17a: goto 187
      // 17d: ldc2_w -986414103028103899
      // 180: lload 3
      // 181: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: invokevirtual a/OX.P ()Z
      // 18a: ifeq 1b4
      // 18d: goto 19a
      // 190: ldc2_w -986414103028103899
      // 193: lload 3
      // 194: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: athrow
      // 19a: aload 9
      // 19c: invokevirtual a/Bh.ad ()Ljava/lang/Object;
      // 19f: checkcast a/OX
      // 1a2: goto 1af
      // 1a5: ldc2_w -986414103028103899
      // 1a8: lload 3
      // 1a9: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: invokevirtual a/OX.tG ()I
      // 1b2: istore 7
      // 1b4: aload 5
      // 1b6: ifnonnull 14c
      // 1b9: lload 3
      // 1ba: ldc2_w 6642607424730869752
      // 1bd: lcmp
      // 1be: ifge 1f2
      // 1c1: iload 7
      // 1c3: aload 5
      // 1c5: ifnull 1e8
      // 1c8: bipush -1
      // 1c9: if_icmpeq 1f2
      // 1cc: goto 1d9
      // 1cf: ldc2_w -986414103028103899
      // 1d2: lload 3
      // 1d3: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: iload 7
      // 1db: goto 1e8
      // 1de: ldc2_w -986414103028103899
      // 1e1: lload 3
      // 1e2: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: athrow
      // 1e8: invokestatic a/od.A (I)La/od;
      // 1eb: ldc2_w 255.0
      // 1ee: invokevirtual a/od.m (D)La/od;
      // 1f1: areturn
      // 1f2: aload 2
      // 1f3: lconst_0
      // 1f4: lload 3
      // 1f5: lcmp
      // 1f6: ifgt 20f
      // 1f9: aload 5
      // 1fb: ifnull 20f
      // 1fe: ifnull 24c
      // 201: goto 20e
      // 204: ldc2_w -986414103028103899
      // 207: lload 3
      // 208: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: athrow
      // 20e: aload 2
      // 20f: invokeinterface a/ez.B ()Ljava/util/OptionalInt; 1
      // 214: aload 5
      // 216: ifnull 23f
      // 219: invokevirtual java/util/OptionalInt.isPresent ()Z
      // 21c: ifeq 24c
      // 21f: goto 22c
      // 222: ldc2_w -986414103028103899
      // 225: lload 3
      // 226: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: athrow
      // 22c: aload 2
      // 22d: invokeinterface a/ez.B ()Ljava/util/OptionalInt; 1
      // 232: goto 23f
      // 235: ldc2_w -986414103028103899
      // 238: lload 3
      // 239: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: athrow
      // 23f: invokevirtual java/util/OptionalInt.getAsInt ()I
      // 242: invokestatic a/od.A (I)La/od;
      // 245: ldc2_w 255.0
      // 248: invokevirtual a/od.m (D)La/od;
      // 24b: areturn
      // 24c: getstatic a/od.T La/od;
      // 24f: areturn
      // 250: iload 11
      // 252: iload 10
      // 254: ixor
      // 255: sipush 19136
      // 258: ldc2_w 1028245510436367588
      // 25b: lload 3
      // 25c: lxor
      // 25d: invokedynamic a (IJ)I bsm=a/nD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: ixor
      // 263: tableswitch 29 0 3 -330 -291 -291 -460
      // 280: aconst_null
      // 281: athrow
      // try (31 -> 34): 35 a/Pl
      // try (51 -> 60): 61 a/Pl
      // try (66 -> 81): 86 a/Pl
      // try (108 -> 116): 117 a/Pl
      // try (127 -> 139): 139 a/Pl
      // try (159 -> 166): 167 a/Pl
      // try (161 -> 173): 174 a/Pl
      // try (171 -> 181): 182 a/Pl
      // try (190 -> 199): 200 a/Pl
      // try (197 -> 205): 206 a/Pl
      // try (214 -> 222): 223 a/Pl
      // try (228 -> 233): 234 a/Pl
      // try (231 -> 240): 241 a/Pl
   }

   static {
      a();
      long var11 = a ^ 58942126251990L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "\u009a¾Ú\u000bvÃH\u0017\u0083\u000e CH\u0099\u0086\u0015\u0010\fC\u000f%Jî\u0001G\u000bô¦tÅaê\t";
      int var19 = "\u009a¾Ú\u000bvÃH\u0017\u0083\u000e CH\u0099\u0086\u0015\u0010\fC\u000f%Jî\u0001G\u000bô¦tÅaê\t".length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new ConcurrentHashMap();
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[6];
            int var3 = 0;
            String var4 = "1ç\u009b´TÖ\u0013>ä¦\u001fßè\u009däÇmø\u001eÛdÏmËÒïÈeÖÐS\u0010";
            int var5 = "1ç\u009b´TÖ\u0013>ä¦\u001fßè\u009däÇmø\u001eÛdÏmËÒïÈeÖÐS\u0010".length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           e = var6;
                           f = new ConcurrentHashMap();
                           T = b<"a">(18719, var11 ^ 4507664142345772057L);
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "5\u009b»\u0010tDâÕeÇêîØÞ(\u008a";
                        var5 = "5\u009b»\u0010tDâÕeÇêîØÞ(\u008a".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19863;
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
         throw new RuntimeException("a/nD", var11);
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
         throw new RuntimeException("a/nD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5227;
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
         throw new RuntimeException("a/nD", var15);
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
         throw new RuntimeException("a/nD" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 18;
         case 1 -> 46;
         case 2 -> 51;
         case 3 -> 0;
         case 4 -> 57;
         case 5 -> 11;
         case 6 -> 19;
         case 7 -> 40;
         case 8 -> 26;
         case 9 -> 29;
         case 10 -> 25;
         case 11 -> 37;
         case 12 -> 21;
         case 13 -> 50;
         case 14 -> 58;
         case 15 -> 44;
         case 16 -> 53;
         case 17 -> 10;
         case 18 -> 42;
         case 19 -> 8;
         case 20 -> 6;
         case 21 -> 2;
         case 22 -> 48;
         case 23 -> 16;
         case 24 -> 12;
         case 25 -> 14;
         case 26 -> 55;
         case 27 -> 23;
         case 28 -> 54;
         case 29 -> 61;
         case 30 -> 30;
         case 31 -> 34;
         case 32 -> 62;
         case 33 -> 56;
         case 34 -> 33;
         case 35 -> 5;
         case 36 -> 45;
         case 37 -> 35;
         case 38 -> 47;
         case 39 -> 7;
         case 40 -> 32;
         case 41 -> 60;
         case 42 -> 22;
         case 43 -> 38;
         case 44 -> 17;
         case 45 -> 52;
         case 46 -> 13;
         case 47 -> 59;
         case 48 -> 41;
         case 49 -> 49;
         case 50 -> 24;
         case 51 -> 43;
         case 52 -> 15;
         case 53 -> 28;
         case 54 -> 31;
         case 55 -> 39;
         case 56 -> 1;
         case 57 -> 9;
         case 58 -> 20;
         case 59 -> 27;
         case 60 -> 63;
         case 61 -> 4;
         case 62 -> 3;
         default -> 36;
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
      h[0] = "Y\u001c[\u000e";
      h[1] = "\u0002?;):r\t0*fGj\u001a7#/";
      h[2] = "\u000fM@\f";
      h[3] = "S\u0001\rt";
      h[4] = "$o\u000e>U-/`\u001fq4#$k\u001b+";
      h[5] = "{+\\4z*u\"\u0015S\u0001C%t\u0019m.3s2\u0019\"J";
      h[6] = "~e\"\u00008%(#i_F*G&h^<x\"{wWyC}f#\u0015}& y*PF";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, nD.class.getClassLoader());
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
            var12 = b(320243538741979L, 0L);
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
            var23 = b(320243538741979L, 0L);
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
            var23 = b(320243538741979L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 217 && var8 != 'c' && var8 != 218 && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 198) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("a/nD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
