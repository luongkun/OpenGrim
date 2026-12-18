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
import org.jspecify.annotations.Nullable;

public class CC {
   private static final double f = 4.0;
   private static final double P = 1.0E-9;
   private static final double q = 1.0E-6;
   private static final long a = odd.RQ(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[126];
   private static final String[] g = new String[126];

   public List<Es> o(List<Es> param1, dL param2, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CC.a J
      // 003: ldc2_w 121853194068523
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 134129580527662
      // 00f: lxor
      // 010: dup2
      // 011: bipush 32
      // 013: lushr
      // 014: l2i
      // 015: istore 7
      // 017: dup2
      // 018: bipush 32
      // 01a: lshl
      // 01b: bipush 48
      // 01d: lushr
      // 01e: l2i
      // 01f: istore 8
      // 021: dup2
      // 022: bipush 48
      // 024: lshl
      // 025: bipush 48
      // 027: lushr
      // 028: l2i
      // 029: istore 9
      // 02b: pop2
      // 02c: dup2
      // 02d: ldc2_w 27753658822260
      // 030: lxor
      // 031: lstore 10
      // 033: dup2
      // 034: ldc2_w 109435942849166
      // 037: lxor
      // 038: lstore 12
      // 03a: dup2
      // 03b: ldc2_w 55257253395237
      // 03e: lxor
      // 03f: lstore 14
      // 041: dup2
      // 042: ldc2_w 58554450859695
      // 045: lxor
      // 046: lstore 16
      // 048: pop2
      // 049: ldc2_w -2526927232739500745
      // 04c: lload 5
      // 04e: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: new java/util/ArrayList
      // 056: dup
      // 057: invokespecial java/util/ArrayList.<init> ()V
      // 05a: astore 19
      // 05c: astore 18
      // 05e: aload 1
      // 05f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 064: astore 20
      // 066: aload 20
      // 068: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 06d: ifeq 222
      // 070: aload 20
      // 072: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 077: checkcast a/Es
      // 07a: astore 21
      // 07c: aload 0
      // 07d: aload 21
      // 07f: aload 2
      // 080: ldc2_w -2528065260320431586
      // 083: lload 5
      // 085: invokedynamic R (Ljava/lang/Object;JJ)La/ek; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: iload 7
      // 08c: iload 8
      // 08e: iload 9
      // 090: bipush 5
      // 091: anewarray 4
      // 094: dup_x1
      // 095: swap
      // 096: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 099: bipush 4
      // 09a: swap
      // 09b: aastore
      // 09c: dup_x1
      // 09d: swap
      // 09e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a1: bipush 3
      // 0a2: swap
      // 0a3: aastore
      // 0a4: dup_x1
      // 0a5: swap
      // 0a6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a9: bipush 2
      // 0aa: swap
      // 0ab: aastore
      // 0ac: dup_x1
      // 0ad: swap
      // 0ae: bipush 1
      // 0af: swap
      // 0b0: aastore
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: bipush 0
      // 0b4: swap
      // 0b5: aastore
      // 0b6: ldc2_w -2529910392888280284
      // 0b9: lload 5
      // 0bb: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0c5: astore 22
      // 0c7: aload 22
      // 0c9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0ce: ifeq 21d
      // 0d1: aload 22
      // 0d3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d8: checkcast a/Es
      // 0db: astore 23
      // 0dd: aload 18
      // 0df: aload 0
      // 0e0: aload 23
      // 0e2: aload 2
      // 0e3: lload 10
      // 0e5: dload 3
      // 0e6: bipush 4
      // 0e7: anewarray 4
      // 0ea: dup_x2
      // 0eb: dup_x2
      // 0ec: pop
      // 0ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f0: bipush 3
      // 0f1: swap
      // 0f2: aastore
      // 0f3: dup_x2
      // 0f4: dup_x2
      // 0f5: pop
      // 0f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f9: bipush 2
      // 0fa: swap
      // 0fb: aastore
      // 0fc: dup_x1
      // 0fd: swap
      // 0fe: bipush 1
      // 0ff: swap
      // 100: aastore
      // 101: dup_x1
      // 102: swap
      // 103: bipush 0
      // 104: swap
      // 105: aastore
      // 106: ldc2_w -2527993890982005632
      // 109: lload 5
      // 10b: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: astore 24
      // 112: ifnonnull 066
      // 115: aload 24
      // 117: aload 18
      // 119: ifnonnull 147
      // 11c: invokeinterface java/util/List.isEmpty ()Z 1
      // 121: ifeq 145
      // 124: goto 132
      // 127: ldc2_w -2530449479219479593
      // 12a: lload 5
      // 12c: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: aload 18
      // 134: ifnull 0c7
      // 137: goto 145
      // 13a: ldc2_w -2530449479219479593
      // 13d: lload 5
      // 13f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: aload 24
      // 147: lload 14
      // 149: bipush 2
      // 14a: anewarray 4
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 153: bipush 1
      // 154: swap
      // 155: aastore
      // 156: dup_x1
      // 157: swap
      // 158: bipush 0
      // 159: swap
      // 15a: aastore
      // 15b: ldc2_w -2525033491598589521
      // 15e: lload 5
      // 160: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: aload 18
      // 167: ifnonnull 217
      // 16a: ifeq 1bb
      // 16d: goto 17b
      // 170: ldc2_w -2530449479219479593
      // 173: lload 5
      // 175: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: aload 24
      // 17d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 182: astore 25
      // 184: aload 25
      // 186: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 18b: ifeq 1b6
      // 18e: aload 25
      // 190: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 195: checkcast java/util/List
      // 198: aload 18
      // 19a: ifnonnull 0c0
      // 19d: astore 26
      // 19f: aload 18
      // 1a1: aload 19
      // 1a3: new a/Es
      // 1a6: dup
      // 1a7: aload 26
      // 1a9: bipush 1
      // 1aa: invokespecial a/Es.<init> (Ljava/util/List;Z)V
      // 1ad: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1b2: pop
      // 1b3: ifnull 184
      // 1b6: aload 18
      // 1b8: ifnull 218
      // 1bb: aload 19
      // 1bd: aload 24
      // 1bf: lload 12
      // 1c1: bipush 1
      // 1c2: bipush 3
      // 1c3: anewarray 4
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1cb: bipush 2
      // 1cc: swap
      // 1cd: aastore
      // 1ce: dup_x2
      // 1cf: dup_x2
      // 1d0: pop
      // 1d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d4: bipush 1
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: bipush 0
      // 1da: swap
      // 1db: aastore
      // 1dc: ldc2_w -2527610868564665011
      // 1df: lload 5
      // 1e1: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/awt/geom/Area; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: lload 16
      // 1e8: bipush 2
      // 1e9: anewarray 4
      // 1ec: dup_x2
      // 1ed: dup_x2
      // 1ee: pop
      // 1ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f2: bipush 1
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: bipush 0
      // 1f8: swap
      // 1f9: aastore
      // 1fa: ldc2_w -2530218891734891694
      // 1fd: lload 5
      // 1ff: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 209: goto 217
      // 20c: ldc2_w -2530449479219479593
      // 20f: lload 5
      // 211: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: pop
      // 218: aload 18
      // 21a: ifnull 0c7
      // 21d: aload 18
      // 21f: ifnull 066
      // 222: aload 19
      // 224: areturn
      // try (151 -> 156): 157 a/Pl
      // try (154 -> 163): 164 a/Pl
      // try (169 -> 190): 191 a/Pl
      // try (217 -> 265): 266 a/Pl
   }

   List P(Object[] param1) {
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
      // 004: checkcast a/Es
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast a/dL
      // 00e: astore 3
      // 00f: dup
      // 010: bipush 2
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 4
      // 01a: dup
      // 01b: bipush 3
      // 01c: aaload
      // 01d: checkcast java/lang/Double
      // 020: invokevirtual java/lang/Double.doubleValue ()D
      // 023: dstore 6
      // 025: pop
      // 026: getstatic a/CC.a J
      // 029: lload 4
      // 02b: lxor
      // 02c: lstore 4
      // 02e: lload 4
      // 030: dup2
      // 031: ldc2_w 9789947876376
      // 034: lxor
      // 035: lstore 8
      // 037: dup2
      // 038: ldc2_w 114148046170721
      // 03b: lxor
      // 03c: lstore 10
      // 03e: dup2
      // 03f: ldc2_w 56324879853516
      // 042: lxor
      // 043: lstore 12
      // 045: dup2
      // 046: ldc2_w 15088405934309
      // 049: lxor
      // 04a: lstore 14
      // 04c: dup2
      // 04d: ldc2_w 104133748719605
      // 050: lxor
      // 051: lstore 16
      // 053: dup2
      // 054: ldc2_w 104765611896710
      // 057: lxor
      // 058: lstore 18
      // 05a: dup2
      // 05b: ldc2_w 78585775528699
      // 05e: lxor
      // 05f: lstore 20
      // 061: dup2
      // 062: ldc2_w 84133464486590
      // 065: lxor
      // 066: lstore 22
      // 068: dup2
      // 069: ldc2_w 58875379263443
      // 06c: lxor
      // 06d: lstore 24
      // 06f: dup2
      // 070: ldc2_w 91879032722141
      // 073: lxor
      // 074: lstore 26
      // 076: pop2
      // 077: ldc2_w 5497483540106087827
      // 07a: lload 4
      // 07c: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: aload 2
      // 082: ldc2_w 5494491899227887428
      // 085: lload 4
      // 087: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: lload 8
      // 08e: dup2_x1
      // 08f: pop2
      // 090: ldc2_w 5498986788989403144
      // 093: lload 4
      // 095: invokedynamic ¢ (JLjava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: astore 29
      // 09c: astore 28
      // 09e: aload 29
      // 0a0: invokeinterface java/util/List.size ()I 1
      // 0a5: bipush 2
      // 0a6: swap
      // 0a7: dup_x1
      // 0a8: istore 48
      // 0aa: aload 28
      // 0ac: ifnonnull 0fd
      // 0af: if_icmpge 0df
      // 0b2: goto 0c0
      // 0b5: ldc2_w 5496213083784571763
      // 0b8: lload 4
      // 0ba: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: iload 48
      // 0c2: sipush 32761
      // 0c5: ldc2_w 4698802807665604089
      // 0c8: lload 4
      // 0ca: lxor
      // 0cb: lload 4
      // 0cd: lconst_0
      // 0ce: lcmp
      // 0cf: ifle 0ea
      // 0d2: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ixor
      // 0d8: istore 49
      // 0da: aload 28
      // 0dc: ifnull 82a
      // 0df: iload 48
      // 0e1: sipush 26861
      // 0e4: ldc2_w 8934648123166368494
      // 0e7: lload 4
      // 0e9: lxor
      // 0ea: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: goto 0fd
      // 0f2: ldc2_w 5496213083784571763
      // 0f5: lload 4
      // 0f7: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: ixor
      // 0fe: istore 49
      // 100: lconst_0
      // 101: lload 4
      // 103: lcmp
      // 104: ifge 10c
      // 107: aload 28
      // 109: ifnull 82a
      // 10c: invokestatic java/util/List.of ()Ljava/util/List;
      // 10f: areturn
      // 110: ldc2_w 5496213083784571763
      // 113: lload 4
      // 115: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: aload 2
      // 11c: ldc2_w 5497238815468142244
      // 11f: lload 4
      // 121: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: lconst_0
      // 127: lload 4
      // 129: lcmp
      // 12a: ifgt 13c
      // 12d: aload 28
      // 12f: ifnonnull 17d
      // 132: dup
      // 133: lload 4
      // 135: lconst_0
      // 136: lcmp
      // 137: ifle 16e
      // 13a: istore 48
      // 13c: ifeq 15e
      // 13f: iload 48
      // 141: sipush 8743
      // 144: lload 4
      // 146: lconst_1
      // 147: lcmp
      // 148: iflt 83d
      // 14b: ldc2_w 1248221284749895712
      // 14e: lload 4
      // 150: lxor
      // 151: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: ixor
      // 157: istore 49
      // 159: aload 28
      // 15b: ifnull 82a
      // 15e: iload 48
      // 160: sipush 25536
      // 163: ldc2_w 8456265220371098053
      // 166: lload 4
      // 168: lxor
      // 169: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: ixor
      // 16f: goto 17d
      // 172: ldc2_w 5496213083784571763
      // 175: lload 4
      // 177: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: istore 49
      // 17f: aload 28
      // 181: ifnull 82a
      // 184: aload 29
      // 186: invokeinterface java/util/List.size ()I 1
      // 18b: lload 4
      // 18d: ldc2_w 878974427146440062
      // 190: lcmp
      // 191: ifgt 1f4
      // 194: bipush 3
      // 195: aload 28
      // 197: ifnonnull 1f3
      // 19a: goto 1a8
      // 19d: ldc2_w 5496213083784571763
      // 1a0: lload 4
      // 1a2: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: athrow
      // 1a8: swap
      // 1a9: lconst_1
      // 1aa: lload 4
      // 1ac: lcmp
      // 1ad: ifge 1e5
      // 1b0: dup_x1
      // 1b1: istore 48
      // 1b3: if_icmplt 1d5
      // 1b6: iload 48
      // 1b8: sipush 7801
      // 1bb: ldc2_w 235931833488069736
      // 1be: lload 4
      // 1c0: lxor
      // 1c1: lload 4
      // 1c3: lconst_1
      // 1c4: lcmp
      // 1c5: ifle 838
      // 1c8: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ixor
      // 1ce: istore 49
      // 1d0: aload 28
      // 1d2: ifnull 82a
      // 1d5: iload 48
      // 1d7: sipush 29452
      // 1da: ldc2_w 144080340914551042
      // 1dd: lload 4
      // 1df: lxor
      // 1e0: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: goto 1f3
      // 1e8: ldc2_w 5496213083784571763
      // 1eb: lload 4
      // 1ed: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: athrow
      // 1f3: ixor
      // 1f4: istore 49
      // 1f6: aload 28
      // 1f8: ifnull 82a
      // 1fb: bipush 1
      // 1fc: goto 200
      // 1ff: bipush 0
      // 200: istore 30
      // 202: iload 30
      // 204: aload 28
      // 206: ifnonnull 236
      // 209: ifeq 22f
      // 20c: goto 21a
      // 20f: ldc2_w 5496213083784571763
      // 212: lload 4
      // 214: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: aload 29
      // 21c: invokeinterface java/util/List.size ()I 1
      // 221: goto 238
      // 224: ldc2_w 5496213083784571763
      // 227: lload 4
      // 229: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: athrow
      // 22f: aload 29
      // 231: invokeinterface java/util/List.size ()I 1
      // 236: bipush 1
      // 237: isub
      // 238: istore 31
      // 23a: aload 0
      // 23b: aload 29
      // 23d: iload 30
      // 23f: lload 14
      // 241: bipush 3
      // 242: anewarray 4
      // 245: dup_x2
      // 246: dup_x2
      // 247: pop
      // 248: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24b: bipush 2
      // 24c: swap
      // 24d: aastore
      // 24e: dup_x1
      // 24f: swap
      // 250: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 253: bipush 1
      // 254: swap
      // 255: aastore
      // 256: dup_x1
      // 257: swap
      // 258: bipush 0
      // 259: swap
      // 25a: aastore
      // 25b: ldc2_w 5497818734375416086
      // 25e: lload 4
      // 260: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)[D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: astore 32
      // 267: aload 32
      // 269: aload 32
      // 26b: arraylength
      // 26c: bipush 1
      // 26d: isub
      // 26e: daload
      // 26f: dstore 33
      // 271: dload 33
      // 273: ldc2_w 1.0E-9
      // 276: dcmpg
      // 277: lload 4
      // 279: lconst_0
      // 27a: lcmp
      // 27b: ifle 2a5
      // 27e: aload 28
      // 280: ifnonnull 2a5
      // 283: ifgt 2a3
      // 286: goto 294
      // 289: ldc2_w 5496213083784571763
      // 28c: lload 4
      // 28e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: athrow
      // 294: invokestatic java/util/List.of ()Ljava/util/List;
      // 297: areturn
      // 298: ldc2_w 5496213083784571763
      // 29b: lload 4
      // 29d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: athrow
      // 2a3: iload 30
      // 2a5: ifeq 2d6
      // 2a8: lload 24
      // 2aa: aload 29
      // 2ac: bipush 2
      // 2ad: anewarray 4
      // 2b0: dup_x1
      // 2b1: swap
      // 2b2: bipush 1
      // 2b3: swap
      // 2b4: aastore
      // 2b5: dup_x2
      // 2b6: dup_x2
      // 2b7: pop
      // 2b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bb: bipush 0
      // 2bc: swap
      // 2bd: aastore
      // 2be: ldc2_w 5498052182787723152
      // 2c1: lload 4
      // 2c3: invokedynamic ¢ (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: goto 2d7
      // 2cb: ldc2_w 5496213083784571763
      // 2ce: lload 4
      // 2d0: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: athrow
      // 2d6: dconst_0
      // 2d7: dstore 35
      // 2d9: aload 0
      // 2da: aload 29
      // 2dc: lload 22
      // 2de: bipush 2
      // 2df: anewarray 4
      // 2e2: dup_x2
      // 2e3: dup_x2
      // 2e4: pop
      // 2e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e8: bipush 1
      // 2e9: swap
      // 2ea: aastore
      // 2eb: dup_x1
      // 2ec: swap
      // 2ed: bipush 0
      // 2ee: swap
      // 2ef: aastore
      // 2f0: ldc2_w 5497511708937821743
      // 2f3: lload 4
      // 2f5: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: astore 37
      // 2fc: iload 31
      // 2fe: anewarray 10
      // 301: astore 38
      // 303: bipush 0
      // 304: istore 39
      // 306: iload 39
      // 308: iload 31
      // 30a: if_icmpge 4af
      // 30d: aload 29
      // 30f: lconst_1
      // 310: lload 4
      // 312: lcmp
      // 313: ifge 322
      // 316: aload 28
      // 318: ifnonnull 4fe
      // 31b: iload 39
      // 31d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 322: checkcast a/pL
      // 325: astore 40
      // 327: aload 28
      // 329: aload 29
      // 32b: iload 39
      // 32d: bipush 1
      // 32e: iadd
      // 32f: aload 29
      // 331: invokeinterface java/util/List.size ()I 1
      // 336: irem
      // 337: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 33c: checkcast a/pL
      // 33f: astore 41
      // 341: aload 41
      // 343: aload 40
      // 345: ldc2_w 5495696547643758514
      // 348: lload 4
      // 34a: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34f: ldc2_w 5499394910983727166
      // 352: lload 4
      // 354: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: astore 42
      // 35b: new a/pL
      // 35e: dup
      // 35f: aload 42
      // 361: ldc2_w 5497355366791401148
      // 364: lload 4
      // 366: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: dneg
      // 36c: aload 42
      // 36e: ldc2_w 5495065397509453609
      // 371: lload 4
      // 373: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 378: invokespecial a/pL.<init> (DD)V
      // 37b: astore 43
      // 37d: aload 0
      // 37e: aload 3
      // 37f: aload 32
      // 381: iload 39
      // 383: daload
      // 384: dload 33
      // 386: ddiv
      // 387: aload 40
      // 389: lload 12
      // 38b: aload 41
      // 38d: aload 37
      // 38f: bipush 6
      // 391: anewarray 4
      // 394: dup_x1
      // 395: swap
      // 396: bipush 5
      // 397: swap
      // 398: aastore
      // 399: dup_x1
      // 39a: swap
      // 39b: bipush 4
      // 39c: swap
      // 39d: aastore
      // 39e: dup_x2
      // 39f: dup_x2
      // 3a0: pop
      // 3a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a4: bipush 3
      // 3a5: swap
      // 3a6: aastore
      // 3a7: dup_x1
      // 3a8: swap
      // 3a9: bipush 2
      // 3aa: swap
      // 3ab: aastore
      // 3ac: dup_x2
      // 3ad: dup_x2
      // 3ae: pop
      // 3af: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b2: bipush 1
      // 3b3: swap
      // 3b4: aastore
      // 3b5: dup_x1
      // 3b6: swap
      // 3b7: bipush 0
      // 3b8: swap
      // 3b9: aastore
      // 3ba: ldc2_w 5496068671557067841
      // 3bd: lload 4
      // 3bf: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: dstore 44
      // 3c6: aload 0
      // 3c7: aload 3
      // 3c8: aload 32
      // 3ca: iload 39
      // 3cc: bipush 1
      // 3cd: iadd
      // 3ce: daload
      // 3cf: dload 33
      // 3d1: ddiv
      // 3d2: aload 40
      // 3d4: lload 12
      // 3d6: aload 41
      // 3d8: aload 37
      // 3da: bipush 6
      // 3dc: anewarray 4
      // 3df: dup_x1
      // 3e0: swap
      // 3e1: bipush 5
      // 3e2: swap
      // 3e3: aastore
      // 3e4: dup_x1
      // 3e5: swap
      // 3e6: bipush 4
      // 3e7: swap
      // 3e8: aastore
      // 3e9: dup_x2
      // 3ea: dup_x2
      // 3eb: pop
      // 3ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ef: bipush 3
      // 3f0: swap
      // 3f1: aastore
      // 3f2: dup_x1
      // 3f3: swap
      // 3f4: bipush 2
      // 3f5: swap
      // 3f6: aastore
      // 3f7: dup_x2
      // 3f8: dup_x2
      // 3f9: pop
      // 3fa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3fd: bipush 1
      // 3fe: swap
      // 3ff: aastore
      // 400: dup_x1
      // 401: swap
      // 402: bipush 0
      // 403: swap
      // 404: aastore
      // 405: ldc2_w 5496068671557067841
      // 408: lload 4
      // 40a: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40f: dstore 46
      // 411: aload 38
      // 413: iload 39
      // 415: new a/y7
      // 418: dup
      // 419: aload 40
      // 41b: aload 41
      // 41d: aload 42
      // 41f: aload 43
      // 421: aload 0
      // 422: aload 3
      // 423: ldc2_w 5497875582838216266
      // 426: lload 4
      // 428: invokedynamic R (Ljava/lang/Object;JJ)La/CEO; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: dload 44
      // 42f: lload 18
      // 431: dload 35
      // 433: bipush 4
      // 434: anewarray 4
      // 437: dup_x2
      // 438: dup_x2
      // 439: pop
      // 43a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 43d: bipush 3
      // 43e: swap
      // 43f: aastore
      // 440: dup_x2
      // 441: dup_x2
      // 442: pop
      // 443: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 446: bipush 2
      // 447: swap
      // 448: aastore
      // 449: dup_x2
      // 44a: dup_x2
      // 44b: pop
      // 44c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 44f: bipush 1
      // 450: swap
      // 451: aastore
      // 452: dup_x1
      // 453: swap
      // 454: bipush 0
      // 455: swap
      // 456: aastore
      // 457: ldc2_w 5497333149850400486
      // 45a: lload 4
      // 45c: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/p2; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: aload 0
      // 462: aload 3
      // 463: ldc2_w 5497875582838216266
      // 466: lload 4
      // 468: invokedynamic R (Ljava/lang/Object;JJ)La/CEO; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46d: dload 46
      // 46f: lload 18
      // 471: dload 35
      // 473: bipush 4
      // 474: anewarray 4
      // 477: dup_x2
      // 478: dup_x2
      // 479: pop
      // 47a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 47d: bipush 3
      // 47e: swap
      // 47f: aastore
      // 480: dup_x2
      // 481: dup_x2
      // 482: pop
      // 483: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 486: bipush 2
      // 487: swap
      // 488: aastore
      // 489: dup_x2
      // 48a: dup_x2
      // 48b: pop
      // 48c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 48f: bipush 1
      // 490: swap
      // 491: aastore
      // 492: dup_x1
      // 493: swap
      // 494: bipush 0
      // 495: swap
      // 496: aastore
      // 497: ldc2_w 5497333149850400486
      // 49a: lload 4
      // 49c: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/p2; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: dload 44
      // 4a3: dload 46
      // 4a5: invokespecial a/y7.<init> (La/pL;La/pL;La/pL;La/pL;La/p2;La/p2;DD)V
      // 4a8: aastore
      // 4a9: iinc 39 1
      // 4ac: ifnull 306
      // 4af: aload 0
      // 4b0: lload 4
      // 4b2: ldc2_w 970789731497475247
      // 4b5: lcmp
      // 4b6: ifge 322
      // 4b9: aload 38
      // 4bb: iload 30
      // 4bd: aload 3
      // 4be: dload 6
      // 4c0: bipush 1
      // 4c1: lload 10
      // 4c3: bipush 6
      // 4c5: anewarray 4
      // 4c8: dup_x2
      // 4c9: dup_x2
      // 4ca: pop
      // 4cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4ce: bipush 5
      // 4cf: swap
      // 4d0: aastore
      // 4d1: dup_x1
      // 4d2: swap
      // 4d3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4d6: bipush 4
      // 4d7: swap
      // 4d8: aastore
      // 4d9: dup_x2
      // 4da: dup_x2
      // 4db: pop
      // 4dc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4df: bipush 3
      // 4e0: swap
      // 4e1: aastore
      // 4e2: dup_x1
      // 4e3: swap
      // 4e4: bipush 2
      // 4e5: swap
      // 4e6: aastore
      // 4e7: dup_x1
      // 4e8: swap
      // 4e9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4ec: bipush 1
      // 4ed: swap
      // 4ee: aastore
      // 4ef: dup_x1
      // 4f0: swap
      // 4f1: bipush 0
      // 4f2: swap
      // 4f3: aastore
      // 4f4: ldc2_w 5496573795748648100
      // 4f7: lload 4
      // 4f9: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fe: astore 39
      // 500: aload 0
      // 501: aload 38
      // 503: iload 30
      // 505: aload 3
      // 506: dload 6
      // 508: bipush 0
      // 509: lload 10
      // 50b: bipush 6
      // 50d: anewarray 4
      // 510: dup_x2
      // 511: dup_x2
      // 512: pop
      // 513: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 516: bipush 5
      // 517: swap
      // 518: aastore
      // 519: dup_x1
      // 51a: swap
      // 51b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 51e: bipush 4
      // 51f: swap
      // 520: aastore
      // 521: dup_x2
      // 522: dup_x2
      // 523: pop
      // 524: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 527: bipush 3
      // 528: swap
      // 529: aastore
      // 52a: dup_x1
      // 52b: swap
      // 52c: bipush 2
      // 52d: swap
      // 52e: aastore
      // 52f: dup_x1
      // 530: swap
      // 531: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 534: bipush 1
      // 535: swap
      // 536: aastore
      // 537: dup_x1
      // 538: swap
      // 539: bipush 0
      // 53a: swap
      // 53b: aastore
      // 53c: ldc2_w 5496573795748648100
      // 53f: lload 4
      // 541: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 546: astore 40
      // 548: iload 30
      // 54a: ifeq 5f2
      // 54d: new java/util/ArrayList
      // 550: dup
      // 551: bipush 2
      // 552: invokespecial java/util/ArrayList.<init> (I)V
      // 555: astore 41
      // 557: aload 28
      // 559: lload 8
      // 55b: aload 39
      // 55d: ldc2_w 5498986788989403144
      // 560: lload 4
      // 562: invokedynamic ¢ (JLjava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 567: astore 42
      // 569: ifnonnull 5a9
      // 56c: aload 42
      // 56e: lload 4
      // 570: lconst_1
      // 571: lcmp
      // 572: iflt 5a6
      // 575: invokeinterface java/util/List.size ()I 1
      // 57a: bipush 3
      // 57b: if_icmplt 5a4
      // 57e: goto 58c
      // 581: ldc2_w 5496213083784571763
      // 584: lload 4
      // 586: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: athrow
      // 58c: aload 41
      // 58e: aload 42
      // 590: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 595: pop
      // 596: goto 5a4
      // 599: ldc2_w 5496213083784571763
      // 59c: lload 4
      // 59e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a3: athrow
      // 5a4: aload 40
      // 5a6: invokestatic java/util/Collections.reverse (Ljava/util/List;)V
      // 5a9: lload 8
      // 5ab: aload 40
      // 5ad: ldc2_w 5498986788989403144
      // 5b0: lload 4
      // 5b2: invokedynamic ¢ (JLjava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b7: astore 43
      // 5b9: aload 43
      // 5bb: invokeinterface java/util/List.size ()I 1
      // 5c0: aload 28
      // 5c2: ifnonnull 5ee
      // 5c5: bipush 3
      // 5c6: if_icmplt 5ef
      // 5c9: goto 5d7
      // 5cc: ldc2_w 5496213083784571763
      // 5cf: lload 4
      // 5d1: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d6: athrow
      // 5d7: aload 41
      // 5d9: aload 43
      // 5db: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 5e0: goto 5ee
      // 5e3: ldc2_w 5496213083784571763
      // 5e6: lload 4
      // 5e8: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ed: athrow
      // 5ee: pop
      // 5ef: aload 41
      // 5f1: areturn
      // 5f2: aload 38
      // 5f4: bipush 0
      // 5f5: aaload
      // 5f6: astore 41
      // 5f8: aload 38
      // 5fa: iload 31
      // 5fc: bipush 1
      // 5fd: isub
      // 5fe: aaload
      // 5ff: astore 42
      // 601: new java/util/ArrayList
      // 604: dup
      // 605: aload 39
      // 607: invokeinterface java/util/List.size ()I 1
      // 60c: aload 40
      // 60e: invokeinterface java/util/List.size ()I 1
      // 613: iadd
      // 614: sipush 19118
      // 617: ldc2_w 3563768351736561828
      // 61a: lload 4
      // 61c: lxor
      // 61d: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 622: iadd
      // 623: invokespecial java/util/ArrayList.<init> (I)V
      // 626: astore 43
      // 628: aload 43
      // 62a: aload 39
      // 62c: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 631: pop
      // 632: aload 0
      // 633: aload 43
      // 635: new a/wj
      // 638: dup
      // 639: aload 42
      // 63b: ldc2_w 5499648561992225388
      // 63e: lload 4
      // 640: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 645: aload 42
      // 647: ldc2_w 5498731987524705576
      // 64a: lload 4
      // 64c: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 651: aload 42
      // 653: bipush 1
      // 654: lload 16
      // 656: bipush 3
      // 657: anewarray 4
      // 65a: dup_x2
      // 65b: dup_x2
      // 65c: pop
      // 65d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 660: bipush 2
      // 661: swap
      // 662: aastore
      // 663: dup_x1
      // 664: swap
      // 665: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 668: bipush 1
      // 669: swap
      // 66a: aastore
      // 66b: dup_x1
      // 66c: swap
      // 66d: bipush 0
      // 66e: swap
      // 66f: aastore
      // 670: ldc2_w 5494751769655972814
      // 673: lload 4
      // 675: invokedynamic ¢ (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67a: aload 42
      // 67c: bipush 0
      // 67d: lload 16
      // 67f: bipush 3
      // 680: anewarray 4
      // 683: dup_x2
      // 684: dup_x2
      // 685: pop
      // 686: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 689: bipush 2
      // 68a: swap
      // 68b: aastore
      // 68c: dup_x1
      // 68d: swap
      // 68e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 691: bipush 1
      // 692: swap
      // 693: aastore
      // 694: dup_x1
      // 695: swap
      // 696: bipush 0
      // 697: swap
      // 698: aastore
      // 699: ldc2_w 5494751769655972814
      // 69c: lload 4
      // 69e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a3: invokespecial a/wj.<init> (La/pL;La/pL;La/pL;La/pL;)V
      // 6a6: aload 42
      // 6a8: ldc2_w 5498133507873024663
      // 6ab: lload 4
      // 6ad: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b2: aload 3
      // 6b3: ldc2_w 5497988796411801138
      // 6b6: lload 4
      // 6b8: invokedynamic R (Ljava/lang/Object;JJ)La/sE; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bd: lload 26
      // 6bf: dup2_x1
      // 6c0: pop2
      // 6c1: dload 6
      // 6c3: bipush 6
      // 6c5: anewarray 4
      // 6c8: dup_x2
      // 6c9: dup_x2
      // 6ca: pop
      // 6cb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6ce: bipush 5
      // 6cf: swap
      // 6d0: aastore
      // 6d1: dup_x1
      // 6d2: swap
      // 6d3: bipush 4
      // 6d4: swap
      // 6d5: aastore
      // 6d6: dup_x2
      // 6d7: dup_x2
      // 6d8: pop
      // 6d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6dc: bipush 3
      // 6dd: swap
      // 6de: aastore
      // 6df: dup_x2
      // 6e0: dup_x2
      // 6e1: pop
      // 6e2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6e5: bipush 2
      // 6e6: swap
      // 6e7: aastore
      // 6e8: dup_x1
      // 6e9: swap
      // 6ea: bipush 1
      // 6eb: swap
      // 6ec: aastore
      // 6ed: dup_x1
      // 6ee: swap
      // 6ef: bipush 0
      // 6f0: swap
      // 6f1: aastore
      // 6f2: ldc2_w 5497644055267031895
      // 6f5: lload 4
      // 6f7: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fc: aload 40
      // 6fe: invokestatic java/util/Collections.reverse (Ljava/util/List;)V
      // 701: aload 43
      // 703: aload 40
      // 705: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 70a: pop
      // 70b: aload 0
      // 70c: aload 43
      // 70e: new a/wj
      // 711: dup
      // 712: aload 41
      // 714: ldc2_w 5495174707823749317
      // 717: lload 4
      // 719: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71e: aload 41
      // 720: ldc2_w 5498731987524705576
      // 723: lload 4
      // 725: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72a: ldc2_w -1.0
      // 72d: ldc2_w 5498914840053917421
      // 730: lload 4
      // 732: invokedynamic R (Ljava/lang/Object;DJJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 737: lload 20
      // 739: aload 41
      // 73b: bipush 0
      // 73c: bipush 3
      // 73d: anewarray 4
      // 740: dup_x1
      // 741: swap
      // 742: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 745: bipush 2
      // 746: swap
      // 747: aastore
      // 748: dup_x1
      // 749: swap
      // 74a: bipush 1
      // 74b: swap
      // 74c: aastore
      // 74d: dup_x2
      // 74e: dup_x2
      // 74f: pop
      // 750: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 753: bipush 0
      // 754: swap
      // 755: aastore
      // 756: ldc2_w 5499470059930817772
      // 759: lload 4
      // 75b: invokedynamic ¢ (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 760: lload 20
      // 762: aload 41
      // 764: bipush 1
      // 765: bipush 3
      // 766: anewarray 4
      // 769: dup_x1
      // 76a: swap
      // 76b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 76e: bipush 2
      // 76f: swap
      // 770: aastore
      // 771: dup_x1
      // 772: swap
      // 773: bipush 1
      // 774: swap
      // 775: aastore
      // 776: dup_x2
      // 777: dup_x2
      // 778: pop
      // 779: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 77c: bipush 0
      // 77d: swap
      // 77e: aastore
      // 77f: ldc2_w 5499470059930817772
      // 782: lload 4
      // 784: invokedynamic ¢ (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 789: invokespecial a/wj.<init> (La/pL;La/pL;La/pL;La/pL;)V
      // 78c: aload 41
      // 78e: ldc2_w 5496412399220845681
      // 791: lload 4
      // 793: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 798: aload 3
      // 799: ldc2_w 5497988796411801138
      // 79c: lload 4
      // 79e: invokedynamic R (Ljava/lang/Object;JJ)La/sE; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a3: lload 26
      // 7a5: dup2_x1
      // 7a6: pop2
      // 7a7: dload 6
      // 7a9: bipush 6
      // 7ab: anewarray 4
      // 7ae: dup_x2
      // 7af: dup_x2
      // 7b0: pop
      // 7b1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7b4: bipush 5
      // 7b5: swap
      // 7b6: aastore
      // 7b7: dup_x1
      // 7b8: swap
      // 7b9: bipush 4
      // 7ba: swap
      // 7bb: aastore
      // 7bc: dup_x2
      // 7bd: dup_x2
      // 7be: pop
      // 7bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c2: bipush 3
      // 7c3: swap
      // 7c4: aastore
      // 7c5: dup_x2
      // 7c6: dup_x2
      // 7c7: pop
      // 7c8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7cb: bipush 2
      // 7cc: swap
      // 7cd: aastore
      // 7ce: dup_x1
      // 7cf: swap
      // 7d0: bipush 1
      // 7d1: swap
      // 7d2: aastore
      // 7d3: dup_x1
      // 7d4: swap
      // 7d5: bipush 0
      // 7d6: swap
      // 7d7: aastore
      // 7d8: ldc2_w 5497644055267031895
      // 7db: lload 4
      // 7dd: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e2: lload 8
      // 7e4: aload 43
      // 7e6: ldc2_w 5498986788989403144
      // 7e9: lload 4
      // 7eb: invokedynamic ¢ (JLjava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f0: astore 44
      // 7f2: aload 44
      // 7f4: aload 28
      // 7f6: ifnonnull 823
      // 7f9: invokeinterface java/util/List.size ()I 1
      // 7fe: bipush 3
      // 7ff: if_icmplt 826
      // 802: goto 810
      // 805: ldc2_w 5496213083784571763
      // 808: lload 4
      // 80a: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80f: athrow
      // 810: aload 44
      // 812: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 815: goto 823
      // 818: ldc2_w 5496213083784571763
      // 81b: lload 4
      // 81d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 822: athrow
      // 823: goto 829
      // 826: invokestatic java/util/List.of ()Ljava/util/List;
      // 829: areturn
      // 82a: iload 49
      // 82c: iload 48
      // 82e: ixor
      // 82f: sipush 7801
      // 832: ldc2_w 235931833488069736
      // 835: lload 4
      // 837: lxor
      // 838: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83d: ixor
      // 83e: tableswitch 38 0 5 -1603 -1842 -1827 -1722 -1599 -1599
      // 864: aconst_null
      // 865: athrow
      // try (91 -> 94): 95 a/Pl
      // try (111 -> 119): 120 a/Pl
      // try (130 -> 134): 134 a/Pl
      // try (167 -> 176): 177 a/Pl
      // try (182 -> 193): 194 a/Pl
      // try (218 -> 226): 227 a/Pl
      // try (239 -> 243): 244 a/Pl
      // try (242 -> 251): 251 a/Pl
      // try (295 -> 305): 306 a/Pl
      // try (304 -> 312): 312 a/Pl
      // try (317 -> 338): 338 a/Pl
      // try (729 -> 738): 739 a/Pl
      // try (730 -> 747): 748 a/Pl
      // try (760 -> 766): 767 a/Pl
      // try (764 -> 774): 775 a/Pl
      // try (1063 -> 1069): 1070 a/Pl
      // try (1066 -> 1076): 1077 a/Pl
   }

   private List b(Object[] param1) {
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
      // 004: checkcast [La/y7;
      // 007: astore 4
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast a/dL
      // 00f: astore 8
      // 011: dup
      // 012: bipush 5
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 6
      // 01c: dup
      // 01d: bipush 1
      // 01e: aaload
      // 01f: checkcast java/lang/Boolean
      // 022: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 025: istore 9
      // 027: dup
      // 028: bipush 3
      // 029: aaload
      // 02a: checkcast java/lang/Double
      // 02d: invokevirtual java/lang/Double.doubleValue ()D
      // 030: dstore 2
      // 031: dup
      // 032: bipush 4
      // 033: aaload
      // 034: checkcast java/lang/Boolean
      // 037: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 03a: istore 5
      // 03c: pop
      // 03d: getstatic a/CC.a J
      // 040: lload 6
      // 042: lxor
      // 043: lstore 6
      // 045: lload 6
      // 047: dup2
      // 048: ldc2_w 83245810386440
      // 04b: lxor
      // 04c: lstore 10
      // 04e: dup2
      // 04f: ldc2_w 89540295895876
      // 052: lxor
      // 053: lstore 12
      // 055: dup2
      // 056: ldc2_w 79865246273098
      // 059: lxor
      // 05a: lstore 14
      // 05c: pop2
      // 05d: new java/util/ArrayList
      // 060: dup
      // 061: aload 4
      // 063: arraylength
      // 064: bipush 3
      // 065: imul
      // 066: invokespecial java/util/ArrayList.<init> (I)V
      // 069: astore 17
      // 06b: aload 17
      // 06d: aload 4
      // 06f: bipush 0
      // 070: aaload
      // 071: lload 14
      // 073: dup2_x1
      // 074: pop2
      // 075: iload 5
      // 077: bipush 3
      // 078: anewarray 4
      // 07b: dup_x1
      // 07c: swap
      // 07d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 080: bipush 2
      // 081: swap
      // 082: aastore
      // 083: dup_x1
      // 084: swap
      // 085: bipush 1
      // 086: swap
      // 087: aastore
      // 088: dup_x2
      // 089: dup_x2
      // 08a: pop
      // 08b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08e: bipush 0
      // 08f: swap
      // 090: aastore
      // 091: ldc2_w 1793282831637332061
      // 094: lload 6
      // 096: invokedynamic ¢ (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0a0: pop
      // 0a1: ldc2_w 1800300744554502434
      // 0a4: lload 6
      // 0a6: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 17
      // 0ad: aload 4
      // 0af: bipush 0
      // 0b0: aaload
      // 0b1: iload 5
      // 0b3: lload 12
      // 0b5: bipush 3
      // 0b6: anewarray 4
      // 0b9: dup_x2
      // 0ba: dup_x2
      // 0bb: pop
      // 0bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bf: bipush 2
      // 0c0: swap
      // 0c1: aastore
      // 0c2: dup_x1
      // 0c3: swap
      // 0c4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0c7: bipush 1
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x1
      // 0cb: swap
      // 0cc: bipush 0
      // 0cd: swap
      // 0ce: aastore
      // 0cf: ldc2_w 1797015712541525887
      // 0d2: lload 6
      // 0d4: invokedynamic ¢ (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0de: pop
      // 0df: aload 4
      // 0e1: bipush 0
      // 0e2: aaload
      // 0e3: astore 18
      // 0e5: astore 16
      // 0e7: bipush 1
      // 0e8: istore 19
      // 0ea: iload 19
      // 0ec: aload 4
      // 0ee: arraylength
      // 0ef: if_icmpge 1ef
      // 0f2: aload 4
      // 0f4: iload 19
      // 0f6: aaload
      // 0f7: astore 20
      // 0f9: lconst_1
      // 0fa: lload 6
      // 0fc: lcmp
      // 0fd: ifge 105
      // 100: aload 16
      // 102: ifnonnull 1e3
      // 105: aload 0
      // 106: aload 17
      // 108: new a/CFU
      // 10b: dup
      // 10c: aload 18
      // 10e: aload 20
      // 110: invokespecial a/CFU.<init> (La/y7;La/y7;)V
      // 113: iload 5
      // 115: aload 16
      // 117: ifnonnull 22e
      // 11a: goto 128
      // 11d: ldc2_w 1799037932536545218
      // 120: lload 6
      // 122: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 8
      // 12a: dload 2
      // 12b: bipush 0
      // 12c: lload 10
      // 12e: bipush 7
      // 130: anewarray 4
      // 133: dup_x2
      // 134: dup_x2
      // 135: pop
      // 136: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 139: bipush 6
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x1
      // 13e: swap
      // 13f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 142: bipush 5
      // 143: swap
      // 144: aastore
      // 145: dup_x2
      // 146: dup_x2
      // 147: pop
      // 148: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14b: bipush 4
      // 14c: swap
      // 14d: aastore
      // 14e: dup_x1
      // 14f: swap
      // 150: bipush 3
      // 151: swap
      // 152: aastore
      // 153: dup_x1
      // 154: swap
      // 155: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 158: bipush 2
      // 159: swap
      // 15a: aastore
      // 15b: dup_x1
      // 15c: swap
      // 15d: bipush 1
      // 15e: swap
      // 15f: aastore
      // 160: dup_x1
      // 161: swap
      // 162: bipush 0
      // 163: swap
      // 164: aastore
      // 165: ldc2_w 1797559638556665689
      // 168: lload 6
      // 16a: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: lload 6
      // 171: lconst_1
      // 172: lcmp
      // 173: ifle 1d4
      // 176: ifeq 1a3
      // 179: goto 187
      // 17c: ldc2_w 1799037932536545218
      // 17f: lload 6
      // 181: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: aload 16
      // 189: ldc2_w 2636986137541431149
      // 18c: lload 6
      // 18e: lcmp
      // 18f: ifle 1ec
      // 192: ifnull 1e7
      // 195: goto 1a3
      // 198: ldc2_w 1799037932536545218
      // 19b: lload 6
      // 19d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: aload 17
      // 1a5: aload 20
      // 1a7: iload 5
      // 1a9: lload 12
      // 1ab: bipush 3
      // 1ac: anewarray 4
      // 1af: dup_x2
      // 1b0: dup_x2
      // 1b1: pop
      // 1b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b5: bipush 2
      // 1b6: swap
      // 1b7: aastore
      // 1b8: dup_x1
      // 1b9: swap
      // 1ba: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1bd: bipush 1
      // 1be: swap
      // 1bf: aastore
      // 1c0: dup_x1
      // 1c1: swap
      // 1c2: bipush 0
      // 1c3: swap
      // 1c4: aastore
      // 1c5: ldc2_w 1797015712541525887
      // 1c8: lload 6
      // 1ca: invokedynamic ¢ (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1d4: pop
      // 1d5: goto 1e3
      // 1d8: ldc2_w 1799037932536545218
      // 1db: lload 6
      // 1dd: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: athrow
      // 1e3: aload 20
      // 1e5: astore 18
      // 1e7: iinc 19 1
      // 1ea: aload 16
      // 1ec: ifnull 0ea
      // 1ef: lload 6
      // 1f1: lconst_0
      // 1f2: lcmp
      // 1f3: ifle 276
      // 1f6: iload 9
      // 1f8: aload 16
      // 1fa: ifnonnull 275
      // 1fd: ifeq 276
      // 200: goto 20e
      // 203: ldc2_w 1799037932536545218
      // 206: lload 6
      // 208: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: athrow
      // 20e: aload 0
      // 20f: aload 17
      // 211: new a/CFU
      // 214: dup
      // 215: aload 18
      // 217: aload 4
      // 219: bipush 0
      // 21a: aaload
      // 21b: invokespecial a/CFU.<init> (La/y7;La/y7;)V
      // 21e: iload 5
      // 220: goto 22e
      // 223: ldc2_w 1799037932536545218
      // 226: lload 6
      // 228: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: athrow
      // 22e: aload 8
      // 230: dload 2
      // 231: bipush 1
      // 232: lload 10
      // 234: bipush 7
      // 236: anewarray 4
      // 239: dup_x2
      // 23a: dup_x2
      // 23b: pop
      // 23c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23f: bipush 6
      // 241: swap
      // 242: aastore
      // 243: dup_x1
      // 244: swap
      // 245: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 248: bipush 5
      // 249: swap
      // 24a: aastore
      // 24b: dup_x2
      // 24c: dup_x2
      // 24d: pop
      // 24e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 251: bipush 4
      // 252: swap
      // 253: aastore
      // 254: dup_x1
      // 255: swap
      // 256: bipush 3
      // 257: swap
      // 258: aastore
      // 259: dup_x1
      // 25a: swap
      // 25b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 25e: bipush 2
      // 25f: swap
      // 260: aastore
      // 261: dup_x1
      // 262: swap
      // 263: bipush 1
      // 264: swap
      // 265: aastore
      // 266: dup_x1
      // 267: swap
      // 268: bipush 0
      // 269: swap
      // 26a: aastore
      // 26b: ldc2_w 1797559638556665689
      // 26e: lload 6
      // 270: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: pop
      // 276: aload 17
      // 278: areturn
      // try (148 -> 160): 161 a/Pl
      // try (150 -> 220): 221 a/Pl
      // try (165 -> 231): 232 a/Pl
      // try (225 -> 265): 266 a/Pl
      // try (279 -> 283): 284 a/Pl
      // try (282 -> 298): 299 a/Pl
   }

   private boolean F(Object[] param1) {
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
      // 004: checkcast java/util/List
      // 007: astore 5
      // 009: dup
      // 00a: bipush 3
      // 00b: aaload
      // 00c: checkcast a/dL
      // 00f: astore 10
      // 011: dup
      // 012: bipush 1
      // 013: aaload
      // 014: checkcast a/CFU
      // 017: astore 6
      // 019: dup
      // 01a: bipush 6
      // 01c: aaload
      // 01d: checkcast java/lang/Long
      // 020: invokevirtual java/lang/Long.longValue ()J
      // 023: lstore 7
      // 025: dup
      // 026: bipush 5
      // 027: aaload
      // 028: checkcast java/lang/Boolean
      // 02b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 02e: istore 4
      // 030: dup
      // 031: bipush 4
      // 032: aaload
      // 033: checkcast java/lang/Double
      // 036: invokevirtual java/lang/Double.doubleValue ()D
      // 039: dstore 2
      // 03a: dup
      // 03b: bipush 2
      // 03c: aaload
      // 03d: checkcast java/lang/Boolean
      // 040: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 043: istore 9
      // 045: pop
      // 046: getstatic a/CC.a J
      // 049: lload 7
      // 04b: lxor
      // 04c: lstore 7
      // 04e: lload 7
      // 050: dup2
      // 051: ldc2_w 3687229301486
      // 054: lxor
      // 055: lstore 11
      // 057: dup2
      // 058: ldc2_w 126248455148444
      // 05b: lxor
      // 05c: lstore 13
      // 05e: dup2
      // 05f: ldc2_w 117777272108690
      // 062: lxor
      // 063: lstore 15
      // 065: dup2
      // 066: ldc2_w 138190809441091
      // 069: lxor
      // 06a: lstore 17
      // 06c: dup2
      // 06d: ldc2_w 103496154529165
      // 070: lxor
      // 071: lstore 19
      // 073: dup2
      // 074: ldc2_w 34788981549872
      // 077: lxor
      // 078: lstore 21
      // 07a: pop2
      // 07b: ldc2_w 2315923607162708474
      // 07e: lload 7
      // 080: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: aload 6
      // 087: ldc2_w 2314900155791643573
      // 08a: lload 7
      // 08c: invokedynamic R (Ljava/lang/Object;JJ)La/y7; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: astore 24
      // 093: astore 23
      // 095: aload 6
      // 097: ldc2_w 2317137641075860739
      // 09a: lload 7
      // 09c: invokedynamic R (Ljava/lang/Object;JJ)La/y7; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: astore 25
      // 0a3: aload 25
      // 0a5: ldc2_w 2318197324595119276
      // 0a8: lload 7
      // 0aa: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: astore 26
      // 0b1: aload 5
      // 0b3: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 0b8: checkcast a/pL
      // 0bb: astore 27
      // 0bd: iload 4
      // 0bf: ifeq 0da
      // 0c2: aload 5
      // 0c4: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 0c9: checkcast a/pL
      // 0cc: goto 104
      // 0cf: ldc2_w 2319165563732887322
      // 0d2: lload 7
      // 0d4: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: lload 15
      // 0dc: aload 25
      // 0de: iload 9
      // 0e0: bipush 3
      // 0e1: anewarray 4
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e9: bipush 2
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x1
      // 0ed: swap
      // 0ee: bipush 1
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: ldc2_w 2322492393201989765
      // 0fd: lload 7
      // 0ff: invokedynamic ¢ (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: astore 28
      // 106: aload 24
      // 108: ldc2_w 2316618209915547969
      // 10b: lload 7
      // 10d: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: aload 25
      // 114: ldc2_w 2316618209915547969
      // 117: lload 7
      // 119: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ldc2_w 2322098501491082714
      // 121: lload 7
      // 123: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: dstore 29
      // 12a: dload 29
      // 12c: invokestatic java/lang/Math.abs (D)D
      // 12f: ldc2_w 1.0E-10
      // 132: dcmpg
      // 133: dup
      // 134: istore 42
      // 136: aload 23
      // 138: ifnonnull 18a
      // 13b: ifgt 16b
      // 13e: goto 14c
      // 141: ldc2_w 2319165563732887322
      // 144: lload 7
      // 146: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: iload 42
      // 14e: sipush 15020
      // 151: ldc2_w 9163189999968263373
      // 154: lload 7
      // 156: lxor
      // 157: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: lload 7
      // 15e: lconst_1
      // 15f: lcmp
      // 160: iflt 17b
      // 163: ixor
      // 164: istore 43
      // 166: aload 23
      // 168: ifnull 7f3
      // 16b: iload 42
      // 16d: sipush 8866
      // 170: ldc2_w 3585030514200184009
      // 173: lload 7
      // 175: lxor
      // 176: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ixor
      // 17c: goto 18a
      // 17f: ldc2_w 2319165563732887322
      // 182: lload 7
      // 184: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: istore 43
      // 18c: lconst_0
      // 18d: lload 7
      // 18f: lcmp
      // 190: ifgt 198
      // 193: aload 23
      // 195: ifnull 7f3
      // 198: iload 4
      // 19a: aload 23
      // 19c: ifnonnull 222
      // 19f: goto 1ad
      // 1a2: ldc2_w 2319165563732887322
      // 1a5: lload 7
      // 1a7: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: ifne 221
      // 1b0: goto 1be
      // 1b3: ldc2_w 2319165563732887322
      // 1b6: lload 7
      // 1b8: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: aload 27
      // 1c0: aload 28
      // 1c2: lload 19
      // 1c4: bipush 3
      // 1c5: anewarray 4
      // 1c8: dup_x2
      // 1c9: dup_x2
      // 1ca: pop
      // 1cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ce: bipush 2
      // 1cf: swap
      // 1d0: aastore
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: bipush 1
      // 1d4: swap
      // 1d5: aastore
      // 1d6: dup_x1
      // 1d7: swap
      // 1d8: bipush 0
      // 1d9: swap
      // 1da: aastore
      // 1db: ldc2_w 2318106484119270240
      // 1de: lload 7
      // 1e0: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: aload 23
      // 1e7: ifnonnull 222
      // 1ea: goto 1f8
      // 1ed: ldc2_w 2319165563732887322
      // 1f0: lload 7
      // 1f2: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: ifne 221
      // 1fb: goto 209
      // 1fe: ldc2_w 2319165563732887322
      // 201: lload 7
      // 203: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: aload 5
      // 20b: aload 28
      // 20d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 212: pop
      // 213: goto 221
      // 216: ldc2_w 2319165563732887322
      // 219: lload 7
      // 21b: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: athrow
      // 221: bipush 0
      // 222: ireturn
      // 223: iload 9
      // 225: lload 7
      // 227: lconst_1
      // 228: lcmp
      // 229: ifle 27c
      // 22c: dup
      // 22d: aload 23
      // 22f: ifnonnull 27b
      // 232: istore 42
      // 234: lconst_1
      // 235: lload 7
      // 237: lcmp
      // 238: ifgt 25f
      // 23b: ifeq 25d
      // 23e: iload 42
      // 240: sipush 15699
      // 243: lload 7
      // 245: lconst_1
      // 246: lcmp
      // 247: ifle 806
      // 24a: ldc2_w 6071069083118574398
      // 24d: lload 7
      // 24f: lxor
      // 250: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: ixor
      // 256: istore 43
      // 258: aload 23
      // 25a: ifnull 7f3
      // 25d: iload 42
      // 25f: sipush 26337
      // 262: ldc2_w 1322061362391957656
      // 265: lload 7
      // 267: lxor
      // 268: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: goto 27b
      // 270: ldc2_w 2319165563732887322
      // 273: lload 7
      // 275: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: athrow
      // 27b: ixor
      // 27c: lload 7
      // 27e: lconst_1
      // 27f: lcmp
      // 280: iflt 807
      // 283: istore 43
      // 285: aload 23
      // 287: ifnull 7f3
      // 28a: dload 29
      // 28c: dconst_0
      // 28d: dcmpg
      // 28e: aload 23
      // 290: ifnonnull 2c2
      // 293: goto 2a1
      // 296: ldc2_w 2319165563732887322
      // 299: lload 7
      // 29b: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: athrow
      // 2a1: ifge 2c1
      // 2a4: goto 2b2
      // 2a7: ldc2_w 2319165563732887322
      // 2aa: lload 7
      // 2ac: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: athrow
      // 2b2: bipush 1
      // 2b3: goto 332
      // 2b6: ldc2_w 2319165563732887322
      // 2b9: lload 7
      // 2bb: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: athrow
      // 2c1: bipush 0
      // 2c2: goto 332
      // 2c5: dload 29
      // 2c7: dconst_0
      // 2c8: dcmpl
      // 2c9: ldc2_w -7471314245541511323
      // 2cc: lload 7
      // 2ce: lcmp
      // 2cf: ifgt 326
      // 2d2: dup
      // 2d3: aload 23
      // 2d5: ifnonnull 325
      // 2d8: istore 42
      // 2da: lload 7
      // 2dc: ldc2_w 2701762751323067051
      // 2df: lcmp
      // 2e0: ifgt 309
      // 2e3: ifle 307
      // 2e6: iload 42
      // 2e8: sipush 25520
      // 2eb: ldc2_w 6945907952232777174
      // 2ee: lload 7
      // 2f0: ldc2_w -2521556843125317756
      // 2f3: lload 7
      // 2f5: lcmp
      // 2f6: ifgt 800
      // 2f9: lxor
      // 2fa: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: ixor
      // 300: istore 43
      // 302: aload 23
      // 304: ifnull 7f3
      // 307: iload 42
      // 309: sipush 28534
      // 30c: ldc2_w 3517382152392395028
      // 30f: lload 7
      // 311: lxor
      // 312: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: goto 325
      // 31a: ldc2_w 2319165563732887322
      // 31d: lload 7
      // 31f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: athrow
      // 325: ixor
      // 326: istore 43
      // 328: aload 23
      // 32a: ifnull 7f3
      // 32d: bipush 1
      // 32e: goto 332
      // 331: bipush 0
      // 332: istore 31
      // 334: iload 31
      // 336: ifeq 537
      // 339: aload 24
      // 33b: ldc2_w 2316089549420939006
      // 33e: lload 7
      // 340: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: aload 25
      // 347: ldc2_w 2318792592098525208
      // 34a: lload 7
      // 34c: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: dadd
      // 352: ldc2_w 0.5
      // 355: dmul
      // 356: dstore 32
      // 358: ldc2_w 2315312681538049125
      // 35b: lload 7
      // 35d: invokedynamic t (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 362: aload 10
      // 364: ldc2_w 2322522906946818964
      // 367: lload 7
      // 369: invokedynamic R (Ljava/lang/Object;JJ)La/wY; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: invokevirtual a/wY.ordinal ()I
      // 371: iaload
      // 372: lload 7
      // 374: lconst_0
      // 375: lcmp
      // 376: iflt 507
      // 379: aload 23
      // 37b: ifnonnull 507
      // 37e: tableswitch 391 1 3 37 167 391
      // 398: ldc2_w 2319165563732887322
      // 39b: lload 7
      // 39d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: athrow
      // 3a3: aload 5
      // 3a5: aload 0
      // 3a6: aload 26
      // 3a8: aload 27
      // 3aa: aload 28
      // 3ac: aload 27
      // 3ae: aload 26
      // 3b0: ldc2_w 2318666078721342427
      // 3b3: lload 7
      // 3b5: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: aload 28
      // 3bc: aload 26
      // 3be: ldc2_w 2318666078721342427
      // 3c1: lload 7
      // 3c3: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: ldc2_w 2317906022554900903
      // 3cb: lload 7
      // 3cd: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: lload 17
      // 3d4: dup2_x1
      // 3d5: pop2
      // 3d6: dload 2
      // 3d7: bipush 6
      // 3d9: anewarray 4
      // 3dc: dup_x2
      // 3dd: dup_x2
      // 3de: pop
      // 3df: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e2: bipush 5
      // 3e3: swap
      // 3e4: aastore
      // 3e5: dup_x1
      // 3e6: swap
      // 3e7: bipush 4
      // 3e8: swap
      // 3e9: aastore
      // 3ea: dup_x2
      // 3eb: dup_x2
      // 3ec: pop
      // 3ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f0: bipush 3
      // 3f1: swap
      // 3f2: aastore
      // 3f3: dup_x1
      // 3f4: swap
      // 3f5: bipush 2
      // 3f6: swap
      // 3f7: aastore
      // 3f8: dup_x1
      // 3f9: swap
      // 3fa: bipush 1
      // 3fb: swap
      // 3fc: aastore
      // 3fd: dup_x1
      // 3fe: swap
      // 3ff: bipush 0
      // 400: swap
      // 401: aastore
      // 402: ldc2_w 2315061392320718806
      // 405: lload 7
      // 407: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40c: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 411: pop
      // 412: aload 23
      // 414: ifnull 505
      // 417: goto 425
      // 41a: ldc2_w 2319165563732887322
      // 41d: lload 7
      // 41f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: athrow
      // 425: aload 0
      // 426: aload 27
      // 428: aload 24
      // 42a: ldc2_w 2316618209915547969
      // 42d: lload 7
      // 42f: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 434: lload 11
      // 436: aload 28
      // 438: aload 25
      // 43a: ldc2_w 2316618209915547969
      // 43d: lload 7
      // 43f: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: bipush 5
      // 445: anewarray 4
      // 448: dup_x1
      // 449: swap
      // 44a: bipush 4
      // 44b: swap
      // 44c: aastore
      // 44d: dup_x1
      // 44e: swap
      // 44f: bipush 3
      // 450: swap
      // 451: aastore
      // 452: dup_x2
      // 453: dup_x2
      // 454: pop
      // 455: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 458: bipush 2
      // 459: swap
      // 45a: aastore
      // 45b: dup_x1
      // 45c: swap
      // 45d: bipush 1
      // 45e: swap
      // 45f: aastore
      // 460: dup_x1
      // 461: swap
      // 462: bipush 0
      // 463: swap
      // 464: aastore
      // 465: ldc2_w 2317256290283591335
      // 468: lload 7
      // 46a: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46f: astore 34
      // 471: aload 10
      // 473: ldc2_w 2317949757738448437
      // 476: lload 7
      // 478: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: dload 32
      // 47f: ldc2_w 0.5
      // 482: dmul
      // 483: ldc2_w 1.0E-9
      // 486: invokestatic java/lang/Math.max (DD)D
      // 489: dmul
      // 48a: dstore 35
      // 48c: aload 34
      // 48e: lload 7
      // 490: lconst_0
      // 491: lcmp
      // 492: ifle 4c7
      // 495: aload 23
      // 497: ifnonnull 4c7
      // 49a: ifnull 502
      // 49d: goto 4ab
      // 4a0: ldc2_w 2319165563732887322
      // 4a3: lload 7
      // 4a5: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4aa: athrow
      // 4ab: aload 34
      // 4ad: aload 26
      // 4af: ldc2_w 2318666078721342427
      // 4b2: lload 7
      // 4b4: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b9: goto 4c7
      // 4bc: ldc2_w 2319165563732887322
      // 4bf: lload 7
      // 4c1: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c6: athrow
      // 4c7: ldc2_w 2318245867364463913
      // 4ca: lload 7
      // 4cc: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: dload 35
      // 4d3: dcmpg
      // 4d4: aload 23
      // 4d6: ifnonnull 501
      // 4d9: ifgt 502
      // 4dc: goto 4ea
      // 4df: ldc2_w 2319165563732887322
      // 4e2: lload 7
      // 4e4: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e9: athrow
      // 4ea: aload 5
      // 4ec: aload 34
      // 4ee: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 4f3: goto 501
      // 4f6: ldc2_w 2319165563732887322
      // 4f9: lload 7
      // 4fb: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 500: athrow
      // 501: pop
      // 502: goto 505
      // 505: iload 4
      // 507: aload 23
      // 509: ifnonnull 536
      // 50c: ifne 535
      // 50f: goto 51d
      // 512: ldc2_w 2319165563732887322
      // 515: lload 7
      // 517: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51c: athrow
      // 51d: aload 5
      // 51f: aload 28
      // 521: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 526: pop
      // 527: goto 535
      // 52a: ldc2_w 2319165563732887322
      // 52d: lload 7
      // 52f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: athrow
      // 535: bipush 0
      // 536: ireturn
      // 537: lload 15
      // 539: aload 24
      // 53b: iload 9
      // 53d: bipush 3
      // 53e: anewarray 4
      // 541: dup_x1
      // 542: swap
      // 543: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 546: bipush 2
      // 547: swap
      // 548: aastore
      // 549: dup_x1
      // 54a: swap
      // 54b: bipush 1
      // 54c: swap
      // 54d: aastore
      // 54e: dup_x2
      // 54f: dup_x2
      // 550: pop
      // 551: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 554: bipush 0
      // 555: swap
      // 556: aastore
      // 557: ldc2_w 2322492393201989765
      // 55a: lload 7
      // 55c: invokedynamic ¢ (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 561: astore 32
      // 563: aload 25
      // 565: iload 9
      // 567: lload 13
      // 569: bipush 3
      // 56a: anewarray 4
      // 56d: dup_x2
      // 56e: dup_x2
      // 56f: pop
      // 570: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 573: bipush 2
      // 574: swap
      // 575: aastore
      // 576: dup_x1
      // 577: swap
      // 578: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 57b: bipush 1
      // 57c: swap
      // 57d: aastore
      // 57e: dup_x1
      // 57f: swap
      // 580: bipush 0
      // 581: swap
      // 582: aastore
      // 583: ldc2_w 2317220722151292839
      // 586: lload 7
      // 588: invokedynamic ¢ (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58d: astore 33
      // 58f: lload 21
      // 591: aload 32
      // 593: aload 27
      // 595: aload 28
      // 597: aload 33
      // 599: bipush 5
      // 59a: anewarray 4
      // 59d: dup_x1
      // 59e: swap
      // 59f: bipush 4
      // 5a0: swap
      // 5a1: aastore
      // 5a2: dup_x1
      // 5a3: swap
      // 5a4: bipush 3
      // 5a5: swap
      // 5a6: aastore
      // 5a7: dup_x1
      // 5a8: swap
      // 5a9: bipush 2
      // 5aa: swap
      // 5ab: aastore
      // 5ac: dup_x1
      // 5ad: swap
      // 5ae: bipush 1
      // 5af: swap
      // 5b0: aastore
      // 5b1: dup_x2
      // 5b2: dup_x2
      // 5b3: pop
      // 5b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5b7: bipush 0
      // 5b8: swap
      // 5b9: aastore
      // 5ba: ldc2_w 2316235547369157984
      // 5bd: lload 7
      // 5bf: invokedynamic ¢ (Ljava/lang/Object;JJ)[D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c4: astore 34
      // 5c6: aload 34
      // 5c8: aload 23
      // 5ca: ifnonnull 5e0
      // 5cd: ifnull 7c1
      // 5d0: goto 5de
      // 5d3: ldc2_w 2319165563732887322
      // 5d6: lload 7
      // 5d8: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5dd: athrow
      // 5de: aload 34
      // 5e0: bipush 0
      // 5e1: daload
      // 5e2: dstore 35
      // 5e4: aload 34
      // 5e6: bipush 1
      // 5e7: daload
      // 5e8: dstore 37
      // 5ea: dload 35
      // 5ec: ldc2_w 4330347489111717651
      // 5ef: lload 7
      // 5f1: lcmp
      // 5f2: iflt 61f
      // 5f5: aload 23
      // 5f7: ifnonnull 61f
      // 5fa: ldc2_w -1.0E-6
      // 5fd: dcmpl
      // 5fe: iflt 63d
      // 601: goto 60f
      // 604: ldc2_w 2319165563732887322
      // 607: lload 7
      // 609: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60e: athrow
      // 60f: dload 35
      // 611: goto 61f
      // 614: ldc2_w 2319165563732887322
      // 617: lload 7
      // 619: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61e: athrow
      // 61f: ldc2_w 1.000001
      // 622: dcmpg
      // 623: aload 23
      // 625: ifnonnull 63a
      // 628: ifgt 63d
      // 62b: goto 639
      // 62e: ldc2_w 2319165563732887322
      // 631: lload 7
      // 633: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 638: athrow
      // 639: bipush 1
      // 63a: goto 63e
      // 63d: bipush 0
      // 63e: istore 39
      // 640: dload 37
      // 642: lconst_1
      // 643: lload 7
      // 645: lcmp
      // 646: ifgt 673
      // 649: aload 23
      // 64b: ifnonnull 673
      // 64e: ldc2_w -1.0E-6
      // 651: dcmpl
      // 652: iflt 691
      // 655: goto 663
      // 658: ldc2_w 2319165563732887322
      // 65b: lload 7
      // 65d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 662: athrow
      // 663: dload 37
      // 665: goto 673
      // 668: ldc2_w 2319165563732887322
      // 66b: lload 7
      // 66d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 672: athrow
      // 673: ldc2_w 1.000001
      // 676: dcmpg
      // 677: aload 23
      // 679: ifnonnull 68e
      // 67c: ifgt 691
      // 67f: goto 68d
      // 682: ldc2_w 2319165563732887322
      // 685: lload 7
      // 687: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68c: athrow
      // 68d: bipush 1
      // 68e: goto 692
      // 691: bipush 0
      // 692: istore 40
      // 694: iload 39
      // 696: aload 23
      // 698: ifnonnull 749
      // 69b: ifeq 747
      // 69e: goto 6ac
      // 6a1: ldc2_w 2319165563732887322
      // 6a4: lload 7
      // 6a6: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ab: athrow
      // 6ac: iload 40
      // 6ae: lload 7
      // 6b0: lconst_1
      // 6b1: lcmp
      // 6b2: ifle 749
      // 6b5: aload 23
      // 6b7: ifnonnull 749
      // 6ba: goto 6c8
      // 6bd: ldc2_w 2319165563732887322
      // 6c0: lload 7
      // 6c2: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c7: athrow
      // 6c8: ifeq 747
      // 6cb: goto 6d9
      // 6ce: ldc2_w 2319165563732887322
      // 6d1: lload 7
      // 6d3: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d8: athrow
      // 6d9: aload 32
      // 6db: aload 27
      // 6dd: aload 32
      // 6df: ldc2_w 2318666078721342427
      // 6e2: lload 7
      // 6e4: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e9: dload 35
      // 6eb: ldc2_w 2321954765644417668
      // 6ee: lload 7
      // 6f0: invokedynamic R (Ljava/lang/Object;DJJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f5: ldc2_w 2317906022554900903
      // 6f8: lload 7
      // 6fa: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ff: astore 41
      // 701: aload 5
      // 703: aload 5
      // 705: invokeinterface java/util/List.size ()I 1
      // 70a: bipush 1
      // 70b: isub
      // 70c: aload 41
      // 70e: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 713: pop
      // 714: iload 4
      // 716: aload 23
      // 718: ifnonnull 746
      // 71b: ifeq 745
      // 71e: goto 72c
      // 721: ldc2_w 2319165563732887322
      // 724: lload 7
      // 726: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72b: athrow
      // 72c: aload 5
      // 72e: bipush 0
      // 72f: aload 41
      // 731: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 736: pop
      // 737: goto 745
      // 73a: ldc2_w 2319165563732887322
      // 73d: lload 7
      // 73f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 744: athrow
      // 745: bipush 0
      // 746: ireturn
      // 747: iload 4
      // 749: aload 23
      // 74b: ifnonnull 7c3
      // 74e: ifne 7c1
      // 751: goto 75f
      // 754: ldc2_w 2319165563732887322
      // 757: lload 7
      // 759: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75e: athrow
      // 75f: dload 37
      // 761: dconst_1
      // 762: dcmpl
      // 763: aload 23
      // 765: ifnonnull 7c3
      // 768: goto 776
      // 76b: ldc2_w 2319165563732887322
      // 76e: lload 7
      // 770: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 775: athrow
      // 776: ifle 7c1
      // 779: goto 787
      // 77c: ldc2_w 2319165563732887322
      // 77f: lload 7
      // 781: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 786: athrow
      // 787: iload 39
      // 789: lconst_0
      // 78a: lload 7
      // 78c: lcmp
      // 78d: ifgt 7c3
      // 790: aload 23
      // 792: ifnonnull 7c3
      // 795: goto 7a3
      // 798: ldc2_w 2319165563732887322
      // 79b: lload 7
      // 79d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a2: athrow
      // 7a3: ifeq 7c1
      // 7a6: goto 7b4
      // 7a9: ldc2_w 2319165563732887322
      // 7ac: lload 7
      // 7ae: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b3: athrow
      // 7b4: bipush 1
      // 7b5: ireturn
      // 7b6: ldc2_w 2319165563732887322
      // 7b9: lload 7
      // 7bb: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c0: athrow
      // 7c1: iload 4
      // 7c3: aload 23
      // 7c5: ifnonnull 7f2
      // 7c8: ifne 7f1
      // 7cb: goto 7d9
      // 7ce: ldc2_w 2319165563732887322
      // 7d1: lload 7
      // 7d3: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d8: athrow
      // 7d9: aload 5
      // 7db: aload 28
      // 7dd: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 7e2: pop
      // 7e3: goto 7f1
      // 7e6: ldc2_w 2319165563732887322
      // 7e9: lload 7
      // 7eb: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f0: athrow
      // 7f1: bipush 0
      // 7f2: ireturn
      // 7f3: iload 43
      // 7f5: iload 42
      // 7f7: ixor
      // 7f8: sipush 15020
      // 7fb: ldc2_w 9163189999968263373
      // 7fe: lload 7
      // 800: lxor
      // 801: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 806: ixor
      // 807: tableswitch 37 0 5 -1647 -1238 -1405 -1242 -1346 -1508
      // 82c: aconst_null
      // 82d: athrow
      // try (94 -> 100): 100 a/Pl
      // try (149 -> 152): 153 a/Pl
      // try (169 -> 178): 179 a/Pl
      // try (188 -> 193): 194 a/Pl
      // try (190 -> 199): 200 a/Pl
      // try (198 -> 231): 232 a/Pl
      // try (204 -> 237): 238 a/Pl
      // try (236 -> 246): 247 a/Pl
      // try (279 -> 287): 288 a/Pl
      // try (298 -> 305): 306 a/Pl
      // try (300 -> 311): 312 a/Pl
      // try (310 -> 318): 318 a/Pl
      // try (352 -> 360): 361 a/Pl
      // try (387 -> 403): 403 a/Pl
      // try (402 -> 472): 473 a/Pl
      // try (533 -> 541): 542 a/Pl
      // try (540 -> 551): 552 a/Pl
      // try (556 -> 564): 565 a/Pl
      // try (563 -> 572): 573 a/Pl
      // try (580 -> 583): 584 a/Pl
      // try (582 -> 592): 593 a/Pl
      // try (691 -> 695): 696 a/Pl
      // try (708 -> 718): 719 a/Pl
      // try (715 -> 724): 725 a/Pl
      // try (729 -> 734): 735 a/Pl
      // try (743 -> 753): 754 a/Pl
      // try (750 -> 759): 760 a/Pl
      // try (764 -> 769): 770 a/Pl
      // try (778 -> 782): 783 a/Pl
      // try (781 -> 794): 795 a/Pl
      // try (787 -> 800): 801 a/Pl
      // try (819 -> 831): 832 a/Pl
      // try (830 -> 841): 842 a/Pl
      // try (849 -> 852): 853 a/Pl
      // try (851 -> 862): 863 a/Pl
      // try (857 -> 868): 869 a/Pl
      // try (867 -> 880): 881 a/Pl
      // try (873 -> 886): 887 a/Pl
      // try (885 -> 893): 893 a/Pl
      // try (898 -> 901): 902 a/Pl
      // try (900 -> 910): 911 a/Pl
   }

   private void M(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast a/sE
      // 007: astore 10
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/util/List
      // 00f: astore 2
      // 010: dup
      // 011: bipush 5
      // 012: aaload
      // 013: checkcast java/lang/Double
      // 016: invokevirtual java/lang/Double.doubleValue ()D
      // 019: dstore 8
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast java/lang/Long
      // 021: invokevirtual java/lang/Long.longValue ()J
      // 024: lstore 5
      // 026: dup
      // 027: bipush 2
      // 028: aaload
      // 029: checkcast java/lang/Double
      // 02c: invokevirtual java/lang/Double.doubleValue ()D
      // 02f: dstore 3
      // 030: dup
      // 031: bipush 1
      // 032: aaload
      // 033: checkcast a/wj
      // 036: astore 7
      // 038: pop
      // 039: getstatic a/CC.a J
      // 03c: lload 5
      // 03e: lxor
      // 03f: lstore 5
      // 041: lload 5
      // 043: dup2
      // 044: ldc2_w 116906282148647
      // 047: lxor
      // 048: lstore 11
      // 04a: pop2
      // 04b: ldc2_w -2285638674380021346
      // 04e: lload 5
      // 050: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 13
      // 057: aload 10
      // 059: ldc2_w -2286918807234462769
      // 05c: lload 5
      // 05e: invokedynamic t (JJ)La/sE; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: if_acmpeq 0bf
      // 066: dload 3
      // 067: dconst_0
      // 068: lconst_1
      // 069: lload 5
      // 06b: lcmp
      // 06c: ifgt 0bb
      // 06f: aload 13
      // 071: ifnonnull 0bb
      // 074: goto 082
      // 077: ldc2_w -2284658484019542146
      // 07a: lload 5
      // 07c: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: dcmpg
      // 083: ifle 0bf
      // 086: goto 094
      // 089: ldc2_w -2284658484019542146
      // 08c: lload 5
      // 08e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: aload 7
      // 096: ldc2_w -2285289892190200845
      // 099: lload 5
      // 09b: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w -2285568387902442163
      // 0a3: lload 5
      // 0a5: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w 1.0E-9
      // 0ad: goto 0bb
      // 0b0: ldc2_w -2284658484019542146
      // 0b3: lload 5
      // 0b5: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: dcmpg
      // 0bc: ifgt 0cb
      // 0bf: return
      // 0c0: ldc2_w -2284658484019542146
      // 0c3: lload 5
      // 0c5: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aload 10
      // 0cd: ldc2_w -2284662145576886446
      // 0d0: lload 5
      // 0d2: invokedynamic t (JJ)La/sE; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: if_acmpne 136
      // 0da: aload 7
      // 0dc: ldc2_w -2285289892190200845
      // 0df: lload 5
      // 0e1: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: dload 3
      // 0e7: ldc2_w 0.5
      // 0ea: dmul
      // 0eb: ldc2_w -2279619163813967136
      // 0ee: lload 5
      // 0f0: invokedynamic R (Ljava/lang/Object;DJJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: astore 14
      // 0f7: aload 2
      // 0f8: aload 7
      // 0fa: ldc2_w -2285061634242268963
      // 0fd: lload 5
      // 0ff: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: aload 14
      // 106: ldc2_w -2283662821085455933
      // 109: lload 5
      // 10b: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 115: pop
      // 116: aload 2
      // 117: aload 7
      // 119: ldc2_w -2283686696714502104
      // 11c: lload 5
      // 11e: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: aload 14
      // 125: ldc2_w -2283662821085455933
      // 128: lload 5
      // 12a: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 134: pop
      // 135: return
      // 136: aload 2
      // 137: aload 0
      // 138: aload 7
      // 13a: ldc2_w -2285394643993357673
      // 13d: lload 5
      // 13f: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: aload 7
      // 146: ldc2_w -2285061634242268963
      // 149: lload 5
      // 14b: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: aload 7
      // 152: ldc2_w -2283686696714502104
      // 155: lload 5
      // 157: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aload 7
      // 15e: ldc2_w -2285289892190200845
      // 161: lload 5
      // 163: invokedynamic R (Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: lload 11
      // 16a: dup2_x1
      // 16b: pop2
      // 16c: dload 8
      // 16e: bipush 6
      // 170: anewarray 4
      // 173: dup_x2
      // 174: dup_x2
      // 175: pop
      // 176: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 179: bipush 5
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x1
      // 17d: swap
      // 17e: bipush 4
      // 17f: swap
      // 180: aastore
      // 181: dup_x2
      // 182: dup_x2
      // 183: pop
      // 184: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 187: bipush 3
      // 188: swap
      // 189: aastore
      // 18a: dup_x1
      // 18b: swap
      // 18c: bipush 2
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 1
      // 192: swap
      // 193: aastore
      // 194: dup_x1
      // 195: swap
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: ldc2_w -2286465292503636046
      // 19c: lload 5
      // 19e: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 1a8: pop
      // 1a9: return
      // try (49 -> 62): 63 a/Pl
      // try (54 -> 69): 70 a/Pl
      // try (67 -> 82): 83 a/Pl
      // try (87 -> 90): 90 a/Pl
   }

   private List v(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/pL
      // 007: astore 6
      // 009: dup
      // 00a: bipush 5
      // 00b: aaload
      // 00c: checkcast java/lang/Double
      // 00f: invokevirtual java/lang/Double.doubleValue ()D
      // 012: dstore 2
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast a/pL
      // 019: astore 8
      // 01b: dup
      // 01c: bipush 1
      // 01d: aaload
      // 01e: checkcast a/pL
      // 021: astore 7
      // 023: dup
      // 024: bipush 0
      // 025: aaload
      // 026: checkcast a/pL
      // 029: astore 9
      // 02b: dup
      // 02c: bipush 3
      // 02d: aaload
      // 02e: checkcast java/lang/Long
      // 031: invokevirtual java/lang/Long.longValue ()J
      // 034: lstore 4
      // 036: pop
      // 037: getstatic a/CC.a J
      // 03a: lload 4
      // 03c: lxor
      // 03d: lstore 4
      // 03f: ldc2_w -4778101621548352407
      // 042: lload 4
      // 044: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 7
      // 04b: aload 9
      // 04d: ldc2_w -4774207960478554552
      // 050: lload 4
      // 052: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w -4774090545540814662
      // 05a: lload 4
      // 05c: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: dstore 11
      // 063: astore 10
      // 065: dload 11
      // 067: aload 10
      // 069: ifnonnull 0cc
      // 06c: ldc2_w 1.0E-9
      // 06f: lload 4
      // 071: lconst_0
      // 072: lcmp
      // 073: iflt 0c9
      // 076: dcmpg
      // 077: ifgt 097
      // 07a: goto 088
      // 07d: ldc2_w -4774869560314193271
      // 080: lload 4
      // 082: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: invokestatic java/util/List.of ()Ljava/util/List;
      // 08b: areturn
      // 08c: ldc2_w -4774869560314193271
      // 08f: lload 4
      // 091: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 7
      // 099: ldc2_w -4778109921927315642
      // 09c: lload 4
      // 09e: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: aload 9
      // 0a5: ldc2_w -4778109921927315642
      // 0a8: lload 4
      // 0aa: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: dsub
      // 0b0: aload 7
      // 0b2: ldc2_w -4775965019510176045
      // 0b5: lload 4
      // 0b7: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: aload 9
      // 0be: ldc2_w -4775965019510176045
      // 0c1: lload 4
      // 0c3: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: dsub
      // 0c9: invokestatic java/lang/Math.atan2 (DD)D
      // 0cc: dstore 13
      // 0ce: aload 6
      // 0d0: ldc2_w -4778109921927315642
      // 0d3: lload 4
      // 0d5: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: aload 9
      // 0dc: ldc2_w -4778109921927315642
      // 0df: lload 4
      // 0e1: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: dsub
      // 0e7: aload 6
      // 0e9: ldc2_w -4775965019510176045
      // 0ec: lload 4
      // 0ee: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: aload 9
      // 0f5: ldc2_w -4775965019510176045
      // 0f8: lload 4
      // 0fa: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: dsub
      // 100: invokestatic java/lang/Math.atan2 (DD)D
      // 103: dstore 15
      // 105: dload 15
      // 107: dload 13
      // 109: dsub
      // 10a: dstore 17
      // 10c: dload 17
      // 10e: ldc2_w -3.141592653589793
      // 111: dcmpg
      // 112: ifgt 130
      // 115: dload 17
      // 117: ldc2_w 6.283185307179586
      // 11a: lload 4
      // 11c: ldc2_w 6762664636952470176
      // 11f: lcmp
      // 120: ifgt 13c
      // 123: dadd
      // 124: aload 10
      // 126: ifnonnull 139
      // 129: dstore 17
      // 12b: aload 10
      // 12d: ifnull 10c
      // 130: lconst_0
      // 131: lload 4
      // 133: lcmp
      // 134: ifge 167
      // 137: dload 17
      // 139: ldc2_w 3.141592653589793
      // 13c: lload 4
      // 13e: lconst_0
      // 13f: lcmp
      // 140: ifle 176
      // 143: dcmpl
      // 144: ifle 167
      // 147: dload 17
      // 149: aload 10
      // 14b: ifnonnull 177
      // 14e: goto 15c
      // 151: ldc2_w -4774869560314193271
      // 154: lload 4
      // 156: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: ldc2_w 6.283185307179586
      // 15f: dsub
      // 160: dstore 17
      // 162: aload 10
      // 164: ifnull 130
      // 167: lload 4
      // 169: lconst_1
      // 16a: lcmp
      // 16b: iflt 147
      // 16e: dload 13
      // 170: dload 17
      // 172: ldc2_w 0.5
      // 175: dmul
      // 176: dadd
      // 177: dstore 19
      // 179: dload 19
      // 17b: invokestatic java/lang/Math.cos (D)D
      // 17e: aload 8
      // 180: ldc2_w -4775965019510176045
      // 183: lload 4
      // 185: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: dmul
      // 18b: dload 19
      // 18d: ldc2_w -4007943107955994307
      // 190: lload 4
      // 192: lcmp
      // 193: ifge 1ad
      // 196: invokestatic java/lang/Math.sin (D)D
      // 199: aload 8
      // 19b: ldc2_w -4778109921927315642
      // 19e: lload 4
      // 1a0: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: dmul
      // 1a6: dadd
      // 1a7: aload 10
      // 1a9: ifnonnull 21b
      // 1ac: dconst_0
      // 1ad: lconst_0
      // 1ae: lload 4
      // 1b0: lcmp
      // 1b1: ifge 217
      // 1b4: dcmpg
      // 1b5: ifge 20a
      // 1b8: goto 1c6
      // 1bb: ldc2_w -4774869560314193271
      // 1be: lload 4
      // 1c0: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: athrow
      // 1c6: dload 17
      // 1c8: dload 17
      // 1ca: aload 10
      // 1cc: ifnonnull 201
      // 1cf: goto 1dd
      // 1d2: ldc2_w -4774869560314193271
      // 1d5: lload 4
      // 1d7: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: athrow
      // 1dd: dconst_0
      // 1de: dcmpl
      // 1df: ifle 204
      // 1e2: goto 1f0
      // 1e5: ldc2_w -4774869560314193271
      // 1e8: lload 4
      // 1ea: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: athrow
      // 1f0: ldc2_w -6.283185307179586
      // 1f3: goto 201
      // 1f6: ldc2_w -4774869560314193271
      // 1f9: lload 4
      // 1fb: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: athrow
      // 201: goto 207
      // 204: ldc2_w 6.283185307179586
      // 207: dadd
      // 208: dstore 17
      // 20a: dload 17
      // 20c: invokestatic java/lang/Math.abs (D)D
      // 20f: dload 11
      // 211: dmul
      // 212: dload 2
      // 213: dmul
      // 214: ldc2_w 4.0
      // 217: ddiv
      // 218: invokestatic java/lang/Math.ceil (D)D
      // 21b: d2l
      // 21c: bipush 1
      // 21d: sipush 9668
      // 220: ldc2_w 2101124509142851127
      // 223: lload 4
      // 225: lxor
      // 226: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: invokestatic java/lang/Math.clamp (JII)I
      // 22e: istore 21
      // 230: new java/util/ArrayList
      // 233: dup
      // 234: iload 21
      // 236: invokespecial java/util/ArrayList.<init> (I)V
      // 239: astore 22
      // 23b: bipush 1
      // 23c: istore 23
      // 23e: iload 23
      // 240: iload 21
      // 242: if_icmpge 2b0
      // 245: dload 13
      // 247: dload 17
      // 249: iload 23
      // 24b: i2d
      // 24c: dmul
      // 24d: iload 21
      // 24f: i2d
      // 250: ddiv
      // 251: dadd
      // 252: dstore 24
      // 254: lconst_1
      // 255: lload 4
      // 257: lcmp
      // 258: ifgt 291
      // 25b: aload 22
      // 25d: aload 10
      // 25f: ifnonnull 2b2
      // 262: aload 9
      // 264: new a/pL
      // 267: dup
      // 268: dload 24
      // 26a: invokestatic java/lang/Math.cos (D)D
      // 26d: dload 24
      // 26f: invokestatic java/lang/Math.sin (D)D
      // 272: invokespecial a/pL.<init> (DD)V
      // 275: dload 11
      // 277: ldc2_w -4779963891365357801
      // 27a: lload 4
      // 27c: invokedynamic R (Ljava/lang/Object;DJJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: ldc2_w -4775558763926780876
      // 284: lload 4
      // 286: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 290: pop
      // 291: aload 10
      // 293: iinc 23 1
      // 296: ifnull 23e
      // 299: lload 4
      // 29b: ldc2_w 8719405250761221696
      // 29e: lcmp
      // 29f: ifge 25b
      // 2a2: goto 2b0
      // 2a5: ldc2_w -4774869560314193271
      // 2a8: lload 4
      // 2aa: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: athrow
      // 2b0: aload 22
      // 2b2: areturn
      // try (51 -> 61): 62 a/Pl
      // try (54 -> 68): 68 a/Pl
      // try (137 -> 147): 148 a/Pl
      // try (167 -> 195): 196 a/Pl
      // try (188 -> 204): 205 a/Pl
      // try (200 -> 212): 213 a/Pl
      // try (209 -> 218): 219 a/Pl
      // try (269 -> 292): 297 a/Pl
   }

   private static pL N(Object[] var0) {
      long var3 = (Long)var0[0];
      boolean var2 = (Boolean)var0[2];
      y7 var1 = (y7)var0[1];
      var3 = a ^ var3;

      try {
         if (var2) {
            return b<"R">(
               b<"R">(var1, 7523798889004502254L, var3),
               b<"R">(
                  b<"R">(var1, 7522848801535639655L, var3),
                  b<"R">(b<"R">(var1, 7525343160964648974L, var3), 7528480428281827613L, var3),
                  7528680040231699142L,
                  var3
               ),
               7523500852796510693L,
               var3
            );
         }
      } catch (Pl var5) {
         throw b<"¢">(var5, 7524767171164589912L, var3);
      }

      return b<"R">(
         b<"R">(var1, 7523798889004502254L, var3),
         b<"R">(
            b<"R">(var1, 7522848801535639655L, var3), b<"R">(b<"R">(var1, 7525343160964648974L, var3), 7522519705544979216L, var3), 7528680040231699142L, var3
         ),
         7525389180859954073L,
         var3
      );
   }

   private static pL C(Object[] var0) {
      y7 var1 = (y7)var0[0];
      long var2 = (Long)var0[2];
      boolean var4 = (Boolean)var0[1];
      var2 = a ^ var2;

      try {
         if (var4) {
            return b<"R">(
               b<"R">(var1, -8252956800371846327L, var2),
               b<"R">(
                  b<"R">(var1, -8257175179384019607L, var2),
                  b<"R">(b<"R">(var1, -8255396646532000904L, var2), -8253813047989242861L, var2),
                  -8253647487274817592L,
                  var2
               ),
               -8257699669989313301L,
               var2
            );
         }
      } catch (Pl var5) {
         throw b<"¢">(var5, -8258671446462780842L, var2);
      }

      return b<"R">(
         b<"R">(var1, -8252956800371846327L, var2),
         b<"R">(
            b<"R">(var1, -8257175179384019607L, var2),
            b<"R">(b<"R">(var1, -8255396646532000904L, var2), -8256432802304125410L, var2),
            -8253647487274817592L,
            var2
         ),
         -8259157127023798633L,
         var2
      );
   }

   private static double @Nullable [] E(Object[] var0) {
      long var5 = (Long)var0[0];
      pL var4 = (pL)var0[1];
      pL var1 = (pL)var0[3];
      var5 = a ^ var5;
      pL var7 = b<"R">((pL)var0[2], var4, 3877028818945175099L, var5);
      pL var8 = b<"R">((pL)var0[4], var1, 3877028818945175099L, var5);
      double var9 = b<"R">(var7, var8, 3880334728218595386L, var5);

      try {
         if (Math.abs(var9) <= 1.0E-12) {
            return null;
         }
      } catch (Pl var12) {
         throw b<"¢">(var12, 3877356708378252026L, var5);
      }

      pL var11 = b<"R">(var1, var4, 3877028818945175099L, var5);
      return new double[]{b<"R">(var11, var8, 3880334728218595386L, var5) / var9, b<"R">(var11, var7, 3880334728218595386L, var5) / var9};
   }

   private List S(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast a/Es
      // 012: astore 3
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast a/ek
      // 019: astore 5
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast java/lang/Integer
      // 021: invokevirtual java/lang/Integer.intValue ()I
      // 024: istore 2
      // 025: dup
      // 026: bipush 2
      // 027: aaload
      // 028: checkcast java/lang/Integer
      // 02b: invokevirtual java/lang/Integer.intValue ()I
      // 02e: istore 6
      // 030: pop
      // 031: iload 6
      // 033: i2l
      // 034: bipush 32
      // 036: lshl
      // 037: iload 2
      // 038: i2l
      // 039: bipush 48
      // 03b: lshl
      // 03c: bipush 32
      // 03e: lushr
      // 03f: lor
      // 040: iload 4
      // 042: i2l
      // 043: bipush 48
      // 045: lshl
      // 046: bipush 48
      // 048: lushr
      // 049: lor
      // 04a: getstatic a/CC.a J
      // 04d: lxor
      // 04e: lstore 7
      // 050: ldc2_w -5615816217191418935
      // 053: lload 7
      // 055: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: astore 9
      // 05c: aload 5
      // 05e: ldc2_w -5615121515160972581
      // 061: lload 7
      // 063: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ifeq 07b
      // 06b: aload 3
      // 06c: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 06f: areturn
      // 070: ldc2_w -5612584177432226519
      // 073: lload 7
      // 075: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: new java/util/ArrayList
      // 07e: dup
      // 07f: aload 5
      // 081: ldc2_w -5615652247805929437
      // 084: lload 7
      // 086: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 08e: astore 10
      // 090: aload 10
      // 092: aload 9
      // 094: ifnonnull 0bf
      // 097: invokeinterface java/util/List.size ()I 1
      // 09c: bipush 2
      // 09d: irem
      // 09e: ifeq 0d1
      // 0a1: goto 0af
      // 0a4: ldc2_w -5612584177432226519
      // 0a7: lload 7
      // 0a9: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 10
      // 0b1: goto 0bf
      // 0b4: ldc2_w -5612584177432226519
      // 0b7: lload 7
      // 0b9: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 5
      // 0c1: ldc2_w -5615652247805929437
      // 0c4: lload 7
      // 0c6: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 0d0: pop
      // 0d1: dconst_0
      // 0d2: dstore 11
      // 0d4: aload 10
      // 0d6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0db: astore 13
      // 0dd: aload 13
      // 0df: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0e4: ifeq 10c
      // 0e7: aload 13
      // 0e9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ee: checkcast java/lang/Double
      // 0f1: invokevirtual java/lang/Double.doubleValue ()D
      // 0f4: iload 4
      // 0f6: ifle 120
      // 0f9: dstore 14
      // 0fb: dload 11
      // 0fd: dload 14
      // 0ff: aload 9
      // 101: ifnonnull 11f
      // 104: dadd
      // 105: dstore 11
      // 107: aload 9
      // 109: ifnull 0dd
      // 10c: aload 5
      // 10e: iload 6
      // 110: ifle 0ee
      // 113: ldc2_w -5614055544255465075
      // 116: lload 7
      // 118: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: dload 11
      // 11f: drem
      // 120: dstore 13
      // 122: dload 13
      // 124: dconst_0
      // 125: dcmpg
      // 126: aload 9
      // 128: ifnonnull 144
      // 12b: ifge 143
      // 12e: goto 13c
      // 131: ldc2_w -5612584177432226519
      // 134: lload 7
      // 136: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: dload 13
      // 13e: dload 11
      // 140: dadd
      // 141: dstore 13
      // 143: bipush 0
      // 144: istore 15
      // 146: dload 13
      // 148: aload 10
      // 14a: iload 15
      // 14c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 151: checkcast java/lang/Double
      // 154: invokevirtual java/lang/Double.doubleValue ()D
      // 157: dcmpl
      // 158: iflt 18c
      // 15b: dload 13
      // 15d: iload 4
      // 15f: ifle 177
      // 162: aload 9
      // 164: ifnonnull 1a2
      // 167: aload 10
      // 169: iload 15
      // 16b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 170: checkcast java/lang/Double
      // 173: invokevirtual java/lang/Double.doubleValue ()D
      // 176: dsub
      // 177: dstore 13
      // 179: aload 9
      // 17b: iload 15
      // 17d: bipush 1
      // 17e: iadd
      // 17f: aload 10
      // 181: invokeinterface java/util/List.size ()I 1
      // 186: irem
      // 187: istore 15
      // 189: ifnull 146
      // 18c: iload 2
      // 18d: ifle 179
      // 190: aload 10
      // 192: iload 15
      // 194: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 199: checkcast java/lang/Double
      // 19c: invokevirtual java/lang/Double.doubleValue ()D
      // 19f: dload 13
      // 1a1: dsub
      // 1a2: dstore 16
      // 1a4: iload 15
      // 1a6: iload 2
      // 1a7: iflt 1b1
      // 1aa: aload 9
      // 1ac: ifnonnull 1d1
      // 1af: bipush 2
      // 1b0: irem
      // 1b1: ifne 1d4
      // 1b4: goto 1c2
      // 1b7: ldc2_w -5612584177432226519
      // 1ba: lload 7
      // 1bc: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: bipush 1
      // 1c3: goto 1d1
      // 1c6: ldc2_w -5612584177432226519
      // 1c9: lload 7
      // 1cb: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: goto 1d5
      // 1d4: bipush 0
      // 1d5: istore 18
      // 1d7: new java/util/ArrayList
      // 1da: dup
      // 1db: invokespecial java/util/ArrayList.<init> ()V
      // 1de: astore 19
      // 1e0: iload 18
      // 1e2: ifeq 1fa
      // 1e5: new java/util/ArrayList
      // 1e8: dup
      // 1e9: invokespecial java/util/ArrayList.<init> ()V
      // 1ec: goto 1fb
      // 1ef: ldc2_w -5612584177432226519
      // 1f2: lload 7
      // 1f4: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: athrow
      // 1fa: aconst_null
      // 1fb: astore 20
      // 1fd: aload 3
      // 1fe: ldc2_w -5613108539149735650
      // 201: lload 7
      // 203: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: astore 21
      // 20a: aload 3
      // 20b: ldc2_w -5615850939265171202
      // 20e: lload 7
      // 210: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: aload 9
      // 217: ifnonnull 247
      // 21a: ifeq 240
      // 21d: goto 22b
      // 220: ldc2_w -5612584177432226519
      // 223: lload 7
      // 225: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: athrow
      // 22b: aload 21
      // 22d: invokeinterface java/util/List.size ()I 1
      // 232: goto 249
      // 235: ldc2_w -5612584177432226519
      // 238: lload 7
      // 23a: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: athrow
      // 240: aload 21
      // 242: invokeinterface java/util/List.size ()I 1
      // 247: bipush 1
      // 248: isub
      // 249: istore 22
      // 24b: bipush 0
      // 24c: istore 23
      // 24e: iload 23
      // 250: iload 22
      // 252: if_icmpge 48e
      // 255: aload 21
      // 257: iload 23
      // 259: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 25e: checkcast a/pL
      // 261: astore 24
      // 263: aload 21
      // 265: iload 23
      // 267: bipush 1
      // 268: iadd
      // 269: aload 21
      // 26b: invokeinterface java/util/List.size ()I 1
      // 270: irem
      // 271: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 276: checkcast a/pL
      // 279: astore 25
      // 27b: aload 25
      // 27d: aload 24
      // 27f: ldc2_w -5611834625256298008
      // 282: lload 7
      // 284: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: astore 26
      // 28b: aload 26
      // 28d: ldc2_w -5611664412269861094
      // 290: lload 7
      // 292: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: dstore 27
      // 299: dconst_0
      // 29a: dstore 29
      // 29c: dload 29
      // 29e: dload 27
      // 2a0: ldc2_w 1.0E-9
      // 2a3: dsub
      // 2a4: dcmpg
      // 2a5: ifge 481
      // 2a8: dload 16
      // 2aa: dload 27
      // 2ac: dload 29
      // 2ae: dsub
      // 2af: invokestatic java/lang/Math.min (DD)D
      // 2b2: dstore 31
      // 2b4: aload 24
      // 2b6: aload 26
      // 2b8: dload 29
      // 2ba: dload 27
      // 2bc: ddiv
      // 2bd: ldc2_w -5617553164158871369
      // 2c0: lload 7
      // 2c2: invokedynamic R (Ljava/lang/Object;DJJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: ldc2_w -5613288778485658732
      // 2ca: lload 7
      // 2cc: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: astore 33
      // 2d3: aload 24
      // 2d5: aload 26
      // 2d7: aload 9
      // 2d9: ifnonnull 27f
      // 2dc: dload 29
      // 2de: dload 31
      // 2e0: dadd
      // 2e1: dload 27
      // 2e3: ddiv
      // 2e4: iload 2
      // 2e5: ifle 2bd
      // 2e8: ldc2_w -5617553164158871369
      // 2eb: lload 7
      // 2ed: invokedynamic R (Ljava/lang/Object;DJJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: ldc2_w -5613288778485658732
      // 2f5: lload 7
      // 2f7: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fc: astore 34
      // 2fe: iload 2
      // 2ff: ifle 39b
      // 302: aload 9
      // 304: ifnonnull 39b
      // 307: iload 18
      // 309: ifeq 38d
      // 30c: goto 31a
      // 30f: ldc2_w -5612584177432226519
      // 312: lload 7
      // 314: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: athrow
      // 31a: aload 20
      // 31c: iload 4
      // 31e: iflt 350
      // 321: aload 9
      // 323: ifnonnull 350
      // 326: goto 334
      // 329: ldc2_w -5612584177432226519
      // 32c: lload 7
      // 32e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: athrow
      // 334: ifnonnull 34e
      // 337: goto 345
      // 33a: ldc2_w -5612584177432226519
      // 33d: lload 7
      // 33f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: athrow
      // 345: new java/util/ArrayList
      // 348: dup
      // 349: invokespecial java/util/ArrayList.<init> ()V
      // 34c: astore 20
      // 34e: aload 20
      // 350: aload 9
      // 352: ifnonnull 385
      // 355: invokeinterface java/util/List.isEmpty ()Z 1
      // 35a: ifeq 383
      // 35d: goto 36b
      // 360: ldc2_w -5612584177432226519
      // 363: lload 7
      // 365: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: athrow
      // 36b: aload 20
      // 36d: aload 33
      // 36f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 374: pop
      // 375: goto 383
      // 378: ldc2_w -5612584177432226519
      // 37b: lload 7
      // 37d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: athrow
      // 383: aload 20
      // 385: aload 34
      // 387: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 38c: pop
      // 38d: dload 29
      // 38f: dload 31
      // 391: dadd
      // 392: dstore 29
      // 394: dload 16
      // 396: dload 31
      // 398: dsub
      // 399: dstore 16
      // 39b: dload 16
      // 39d: ldc2_w 1.0E-9
      // 3a0: dcmpg
      // 3a1: iload 4
      // 3a3: ifle 3be
      // 3a6: aload 9
      // 3a8: ifnonnull 3be
      // 3ab: ifgt 47c
      // 3ae: goto 3bc
      // 3b1: ldc2_w -5612584177432226519
      // 3b4: lload 7
      // 3b6: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: athrow
      // 3bc: iload 18
      // 3be: aload 9
      // 3c0: ifnonnull 461
      // 3c3: ifeq 437
      // 3c6: goto 3d4
      // 3c9: ldc2_w -5612584177432226519
      // 3cc: lload 7
      // 3ce: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: athrow
      // 3d4: aload 20
      // 3d6: iload 4
      // 3d8: ifle 401
      // 3db: aload 9
      // 3dd: ifnonnull 401
      // 3e0: goto 3ee
      // 3e3: ldc2_w -5612584177432226519
      // 3e6: lload 7
      // 3e8: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ed: athrow
      // 3ee: ifnull 437
      // 3f1: goto 3ff
      // 3f4: ldc2_w -5612584177432226519
      // 3f7: lload 7
      // 3f9: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: athrow
      // 3ff: aload 20
      // 401: invokeinterface java/util/List.size ()I 1
      // 406: aload 9
      // 408: ifnonnull 461
      // 40b: bipush 2
      // 40c: iload 6
      // 40e: iflt 442
      // 411: if_icmplt 437
      // 414: goto 422
      // 417: ldc2_w -5612584177432226519
      // 41a: lload 7
      // 41c: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: athrow
      // 422: aload 19
      // 424: new a/Es
      // 427: dup
      // 428: aload 20
      // 42a: bipush 0
      // 42b: invokespecial a/Es.<init> (Ljava/util/List;Z)V
      // 42e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 433: pop
      // 434: aconst_null
      // 435: astore 20
      // 437: iload 15
      // 439: bipush 1
      // 43a: iadd
      // 43b: aload 10
      // 43d: invokeinterface java/util/List.size ()I 1
      // 442: iload 4
      // 444: iflt 452
      // 447: irem
      // 448: istore 15
      // 44a: iload 15
      // 44c: aload 9
      // 44e: ifnonnull 465
      // 451: bipush 2
      // 452: irem
      // 453: goto 461
      // 456: ldc2_w -5612584177432226519
      // 459: lload 7
      // 45b: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 460: athrow
      // 461: ifne 468
      // 464: bipush 1
      // 465: goto 469
      // 468: bipush 0
      // 469: istore 18
      // 46b: aload 10
      // 46d: iload 15
      // 46f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 474: checkcast java/lang/Double
      // 477: invokevirtual java/lang/Double.doubleValue ()D
      // 47a: dstore 16
      // 47c: aload 9
      // 47e: ifnull 29c
      // 481: iload 6
      // 483: ifle 299
      // 486: iinc 23 1
      // 489: aload 9
      // 48b: ifnull 24e
      // 48e: iload 18
      // 490: dup
      // 491: istore 35
      // 493: aload 9
      // 495: ifnonnull 4e4
      // 498: ifeq 4c5
      // 49b: goto 4a9
      // 49e: ldc2_w -5612584177432226519
      // 4a1: lload 7
      // 4a3: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a8: athrow
      // 4a9: iload 35
      // 4ab: sipush 3913
      // 4ae: ldc2_w 8934954131490683669
      // 4b1: lload 7
      // 4b3: lxor
      // 4b4: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b9: iload 2
      // 4ba: iflt 4d5
      // 4bd: ixor
      // 4be: istore 36
      // 4c0: aload 9
      // 4c2: ifnull 5ac
      // 4c5: iload 35
      // 4c7: sipush 9146
      // 4ca: ldc2_w 8732880972081371116
      // 4cd: lload 7
      // 4cf: lxor
      // 4d0: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d5: ixor
      // 4d6: goto 4e4
      // 4d9: ldc2_w -5612584177432226519
      // 4dc: lload 7
      // 4de: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e3: athrow
      // 4e4: istore 36
      // 4e6: iload 2
      // 4e7: ifle 4ef
      // 4ea: aload 9
      // 4ec: ifnull 5ac
      // 4ef: aload 20
      // 4f1: aload 9
      // 4f3: ifnonnull 5ab
      // 4f6: goto 504
      // 4f9: ldc2_w -5612584177432226519
      // 4fc: lload 7
      // 4fe: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 503: athrow
      // 504: ifnull 5a9
      // 507: goto 515
      // 50a: ldc2_w -5612584177432226519
      // 50d: lload 7
      // 50f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 514: athrow
      // 515: aload 20
      // 517: invokeinterface java/util/List.size ()I 1
      // 51c: iload 4
      // 51e: ifle 57d
      // 521: bipush 2
      // 522: aload 9
      // 524: ifnonnull 57c
      // 527: goto 535
      // 52a: ldc2_w -5612584177432226519
      // 52d: lload 7
      // 52f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: athrow
      // 535: swap
      // 536: iload 6
      // 538: iflt 56e
      // 53b: dup_x1
      // 53c: istore 35
      // 53e: if_icmplt 55e
      // 541: iload 35
      // 543: sipush 14768
      // 546: ldc2_w 6578068511992352235
      // 549: lload 7
      // 54b: lxor
      // 54c: iload 4
      // 54e: ifle 5ba
      // 551: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 556: ixor
      // 557: istore 36
      // 559: aload 9
      // 55b: ifnull 5ac
      // 55e: iload 35
      // 560: sipush 8320
      // 563: ldc2_w 8719316556647797975
      // 566: lload 7
      // 568: lxor
      // 569: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56e: goto 57c
      // 571: ldc2_w -5612584177432226519
      // 574: lload 7
      // 576: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57b: athrow
      // 57c: ixor
      // 57d: iload 4
      // 57f: ifle 5c0
      // 582: istore 36
      // 584: aload 9
      // 586: ifnull 5ac
      // 589: aload 19
      // 58b: new a/Es
      // 58e: dup
      // 58f: aload 20
      // 591: bipush 0
      // 592: invokespecial a/Es.<init> (Ljava/util/List;Z)V
      // 595: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 59a: pop
      // 59b: goto 5a9
      // 59e: ldc2_w -5612584177432226519
      // 5a1: lload 7
      // 5a3: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a8: athrow
      // 5a9: aload 19
      // 5ab: areturn
      // 5ac: iload 36
      // 5ae: iload 35
      // 5b0: ixor
      // 5b1: sipush 3913
      // 5b4: ldc2_w 8934954131490683669
      // 5b7: lload 7
      // 5b9: lxor
      // 5ba: invokedynamic q (IJ)I bsm=a/CC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bf: ixor
      // 5c0: tableswitch 32 0 3 -209 -23 -23 -55
      // 5e0: aconst_null
      // 5e1: athrow
      // try (55 -> 63): 63 a/Pl
      // try (75 -> 82): 83 a/Pl
      // try (78 -> 88): 89 a/Pl
      // try (131 -> 137): 138 a/Pl
      // try (187 -> 195): 196 a/Pl
      // try (192 -> 201): 202 a/Pl
      // try (213 -> 219): 219 a/Pl
      // try (230 -> 237): 238 a/Pl
      // try (236 -> 245): 245 a/Pl
      // try (331 -> 335): 336 a/Pl
      // try (333 -> 345): 346 a/Pl
      // try (340 -> 351): 352 a/Pl
      // try (361 -> 365): 366 a/Pl
      // try (363 -> 374): 375 a/Pl
      // try (391 -> 399): 400 a/Pl
      // try (405 -> 408): 409 a/Pl
      // try (407 -> 418): 419 a/Pl
      // try (413 -> 424): 425 a/Pl
      // try (430 -> 437): 438 a/Pl
      // try (461 -> 466): 467 a/Pl
      // try (492 -> 495): 496 a/Pl
      // try (510 -> 519): 520 a/Pl
      // try (527 -> 532): 533 a/Pl
      // try (529 -> 538): 539 a/Pl
      // try (537 -> 550): 551 a/Pl
      // try (571 -> 579): 580 a/Pl
      // try (588 -> 598): 599 a/Pl
   }

   private double g(Object[] param1) {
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
      // 004: checkcast a/dL
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Double
      // 018: invokevirtual java/lang/Double.doubleValue ()D
      // 01b: dstore 5
      // 01d: pop
      // 01e: getstatic a/CC.a J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: ldc2_w 3856353622513022045
      // 027: lload 3
      // 028: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 7
      // 02f: aload 2
      // 030: aload 7
      // 032: ifnonnull 072
      // 035: ldc2_w 3863116303826902754
      // 038: lload 3
      // 039: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: invokeinterface java/util/List.isEmpty ()Z 1
      // 043: ifeq 071
      // 046: goto 053
      // 049: ldc2_w 3857334983453315773
      // 04c: lload 3
      // 04d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: aload 2
      // 054: ldc2_w 3856955846276652741
      // 057: lload 3
      // 058: invokedynamic R (Ljava/lang/Object;JJ)La/CJF; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w 3855489019318424775
      // 060: lload 3
      // 061: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: dreturn
      // 067: ldc2_w 3857334983453315773
      // 06a: lload 3
      // 06b: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 2
      // 072: ldc2_w 3863116303826902754
      // 075: lload 3
      // 076: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: astore 8
      // 07d: dload 5
      // 07f: aload 8
      // 081: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 086: checkcast a/nr
      // 089: ldc2_w 3857670578323701785
      // 08c: lload 3
      // 08d: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: dcmpg
      // 093: aload 7
      // 095: ifnonnull 0c7
      // 098: ifgt 0c6
      // 09b: goto 0a8
      // 09e: ldc2_w 3857334983453315773
      // 0a1: lload 3
      // 0a2: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 8
      // 0aa: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 0af: checkcast a/nr
      // 0b2: ldc2_w 3856842186762059681
      // 0b5: lload 3
      // 0b6: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: dreturn
      // 0bc: ldc2_w 3857334983453315773
      // 0bf: lload 3
      // 0c0: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: bipush 0
      // 0c7: istore 9
      // 0c9: iload 9
      // 0cb: aload 8
      // 0cd: invokeinterface java/util/List.size ()I 1
      // 0d2: bipush 1
      // 0d3: isub
      // 0d4: if_icmpge 1c6
      // 0d7: aload 8
      // 0d9: iload 9
      // 0db: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0e0: checkcast a/nr
      // 0e3: astore 10
      // 0e5: aload 8
      // 0e7: iload 9
      // 0e9: bipush 1
      // 0ea: iadd
      // 0eb: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0f0: checkcast a/nr
      // 0f3: aload 7
      // 0f5: ifnonnull 1d6
      // 0f8: astore 11
      // 0fa: aload 7
      // 0fc: lload 3
      // 0fd: ldc2_w 537494950469572704
      // 100: lcmp
      // 101: ifge 1c3
      // 104: ifnonnull 1c1
      // 107: dload 5
      // 109: aload 11
      // 10b: ldc2_w 3857670578323701785
      // 10e: lload 3
      // 10f: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: dcmpg
      // 115: ifgt 1be
      // 118: goto 125
      // 11b: ldc2_w 3857334983453315773
      // 11e: lload 3
      // 11f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: aload 11
      // 127: ldc2_w 3857670578323701785
      // 12a: lload 3
      // 12b: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aload 7
      // 132: ifnonnull 191
      // 135: goto 142
      // 138: ldc2_w 3857334983453315773
      // 13b: lload 3
      // 13c: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: aload 10
      // 144: ldc2_w 3857670578323701785
      // 147: lload 3
      // 148: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: dcmpl
      // 14e: ifle 194
      // 151: goto 15e
      // 154: ldc2_w 3857334983453315773
      // 157: lload 3
      // 158: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: dload 5
      // 160: aload 10
      // 162: ldc2_w 3857670578323701785
      // 165: lload 3
      // 166: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: dsub
      // 16c: aload 11
      // 16e: ldc2_w 3857670578323701785
      // 171: lload 3
      // 172: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: aload 10
      // 179: ldc2_w 3857670578323701785
      // 17c: lload 3
      // 17d: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: dsub
      // 183: ddiv
      // 184: goto 191
      // 187: ldc2_w 3857334983453315773
      // 18a: lload 3
      // 18b: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: athrow
      // 191: goto 195
      // 194: dconst_0
      // 195: dstore 12
      // 197: aload 10
      // 199: ldc2_w 3856842186762059681
      // 19c: lload 3
      // 19d: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: aload 11
      // 1a4: ldc2_w 3856842186762059681
      // 1a7: lload 3
      // 1a8: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: aload 10
      // 1af: ldc2_w 3856842186762059681
      // 1b2: lload 3
      // 1b3: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: dsub
      // 1b9: dload 12
      // 1bb: dmul
      // 1bc: dadd
      // 1bd: dreturn
      // 1be: iinc 9 1
      // 1c1: aload 7
      // 1c3: ifnull 0c9
      // 1c6: aload 8
      // 1c8: lconst_0
      // 1c9: lload 3
      // 1ca: lcmp
      // 1cb: ifge 0e0
      // 1ce: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 1d3: checkcast a/nr
      // 1d6: ldc2_w 3856842186762059681
      // 1d9: lload 3
      // 1da: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: dreturn
      // try (27 -> 35): 36 a/Pl
      // try (30 -> 48): 48 a/Pl
      // try (57 -> 68): 69 a/Pl
      // try (67 -> 80): 80 a/Pl
      // try (106 -> 119): 120 a/Pl
      // try (112 -> 130): 131 a/Pl
      // try (124 -> 141): 142 a/Pl
      // try (135 -> 162): 163 a/Pl
   }

   private double v(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast a/dL
      // 012: astore 3
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast java/lang/Double
      // 019: invokevirtual java/lang/Double.doubleValue ()D
      // 01c: dstore 8
      // 01e: dup
      // 01f: bipush 4
      // 020: aaload
      // 021: checkcast a/pL
      // 024: astore 2
      // 025: dup
      // 026: bipush 2
      // 027: aaload
      // 028: checkcast a/pL
      // 02b: astore 6
      // 02d: dup
      // 02e: bipush 5
      // 02f: aaload
      // 030: checkcast a/pL
      // 033: astore 7
      // 035: pop
      // 036: getstatic a/CC.a J
      // 039: lload 4
      // 03b: lxor
      // 03c: lstore 4
      // 03e: lload 4
      // 040: dup2
      // 041: ldc2_w 81557684346370
      // 044: lxor
      // 045: lstore 10
      // 047: pop2
      // 048: ldc2_w -3074085982136429425
      // 04b: lload 4
      // 04d: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 12
      // 054: aload 3
      // 055: aload 12
      // 057: ifnonnull 089
      // 05a: ldc2_w -3076334674294686160
      // 05d: lload 4
      // 05f: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: invokeinterface java/util/List.isEmpty ()Z 1
      // 069: ifeq 0a0
      // 06c: goto 07a
      // 06f: ldc2_w -3073104639390780817
      // 072: lload 4
      // 074: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 3
      // 07b: goto 089
      // 07e: ldc2_w -3073104639390780817
      // 081: lload 4
      // 083: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: ldc2_w -3074680028013625833
      // 08c: lload 4
      // 08e: invokedynamic R (Ljava/lang/Object;JJ)La/CJF; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc2_w -3072485497324311842
      // 096: lload 4
      // 098: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ifeq 0d7
      // 0a0: aload 0
      // 0a1: aload 3
      // 0a2: lload 10
      // 0a4: dload 8
      // 0a6: bipush 3
      // 0a7: anewarray 4
      // 0aa: dup_x2
      // 0ab: dup_x2
      // 0ac: pop
      // 0ad: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b0: bipush 2
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x2
      // 0b4: dup_x2
      // 0b5: pop
      // 0b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b9: bipush 1
      // 0ba: swap
      // 0bb: aastore
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: ldc2_w -3073414853463429791
      // 0c4: lload 4
      // 0c6: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: dreturn
      // 0cc: ldc2_w -3073104639390780817
      // 0cf: lload 4
      // 0d1: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 2
      // 0d8: aload 6
      // 0da: ldc2_w -3073432049287098706
      // 0dd: lload 4
      // 0df: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: astore 13
      // 0e6: aload 6
      // 0e8: aload 2
      // 0e9: ldc2_w -3071546853553050414
      // 0ec: lload 4
      // 0ee: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w 0.5
      // 0f6: ldc2_w -3077002151061536783
      // 0f9: lload 4
      // 0fb: invokedynamic R (Ljava/lang/Object;DJJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: astore 14
      // 102: aload 13
      // 104: lconst_1
      // 105: lload 4
      // 107: lcmp
      // 108: ifge 1b9
      // 10b: aload 12
      // 10d: ifnonnull 1b9
      // 110: ldc2_w -3071947611578307019
      // 113: lload 4
      // 115: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: invokestatic java/lang/Math.abs (D)D
      // 11d: aload 13
      // 11f: ldc2_w -3074027093082450016
      // 122: lload 4
      // 124: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: invokestatic java/lang/Math.abs (D)D
      // 12c: dcmpl
      // 12d: iflt 1b7
      // 130: goto 13e
      // 133: ldc2_w -3073104639390780817
      // 136: lload 4
      // 138: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: aload 14
      // 140: ldc2_w -3074027093082450016
      // 143: lload 4
      // 145: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: aload 12
      // 14c: ifnonnull 19e
      // 14f: goto 15d
      // 152: ldc2_w -3073104639390780817
      // 155: lload 4
      // 157: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: aload 7
      // 15f: ldc2_w -3074027093082450016
      // 162: lload 4
      // 164: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: dcmpg
      // 16a: ifgt 1a1
      // 16d: goto 17b
      // 170: ldc2_w -3073104639390780817
      // 173: lload 4
      // 175: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: aload 3
      // 17c: ldc2_w -3074680028013625833
      // 17f: lload 4
      // 181: invokedynamic R (Ljava/lang/Object;JJ)La/CJF; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: ldc2_w -3072147658928814056
      // 189: lload 4
      // 18b: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: goto 19e
      // 193: ldc2_w -3073104639390780817
      // 196: lload 4
      // 198: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: goto 1b6
      // 1a1: aload 3
      // 1a2: ldc2_w -3074680028013625833
      // 1a5: lload 4
      // 1a7: invokedynamic R (Ljava/lang/Object;JJ)La/CJF; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ldc2_w -3074901541060243245
      // 1af: lload 4
      // 1b1: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: dreturn
      // 1b7: aload 14
      // 1b9: ldc2_w -3071947611578307019
      // 1bc: lload 4
      // 1be: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: aload 12
      // 1c5: ifnonnull 209
      // 1c8: aload 7
      // 1ca: ldc2_w -3071947611578307019
      // 1cd: lload 4
      // 1cf: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: dcmpg
      // 1d5: ifgt 20c
      // 1d8: goto 1e6
      // 1db: ldc2_w -3073104639390780817
      // 1de: lload 4
      // 1e0: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: aload 3
      // 1e7: ldc2_w -3074680028013625833
      // 1ea: lload 4
      // 1ec: invokedynamic R (Ljava/lang/Object;JJ)La/CJF; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w -3076815954627559908
      // 1f4: lload 4
      // 1f6: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: goto 209
      // 1fe: ldc2_w -3073104639390780817
      // 201: lload 4
      // 203: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: goto 221
      // 20c: aload 3
      // 20d: ldc2_w -3074680028013625833
      // 210: lload 4
      // 212: invokedynamic R (Ljava/lang/Object;JJ)La/CJF; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: ldc2_w -3072965316482664414
      // 21a: lload 4
      // 21c: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: dreturn
      // try (48 -> 56): 57 a/Pl
      // try (51 -> 62): 63 a/Pl
      // try (67 -> 103): 103 a/Pl
      // try (123 -> 141): 142 a/Pl
      // try (130 -> 152): 153 a/Pl
      // try (146 -> 163): 164 a/Pl
      // try (157 -> 175): 176 a/Pl
      // try (190 -> 201): 202 a/Pl
      // try (195 -> 213): 214 a/Pl
   }

   private pL U(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/util/List
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/CC.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 68505157624723
      // 1f: lxor
      // 20: lstore 5
      // 22: pop2
      // 23: ldc2_w -4601314699693850115
      // 26: lload 2
      // 27: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: astore 7
      // 2e: aload 4
      // 30: aload 7
      // 32: ifnonnull 60
      // 35: invokeinterface java/util/List.isEmpty ()Z 1
      // 3a: ifeq 5e
      // 3d: goto 4a
      // 40: ldc2_w -4600325717275252963
      // 43: lload 2
      // 44: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: ldc2_w -4593839887226160994
      // 4d: lload 2
      // 4e: invokedynamic t (JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: areturn
      // 54: ldc2_w -4600325717275252963
      // 57: lload 2
      // 58: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 4
      // 60: lload 5
      // 62: dup2_x1
      // 63: pop2
      // 64: bipush 2
      // 65: anewarray 4
      // 68: dup_x1
      // 69: swap
      // 6a: bipush 1
      // 6b: swap
      // 6c: aastore
      // 6d: dup_x2
      // 6e: dup_x2
      // 6f: pop
      // 70: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 73: bipush 0
      // 74: swap
      // 75: aastore
      // 76: ldc2_w -4600565603741138483
      // 79: lload 2
      // 7a: invokedynamic ¢ (Ljava/lang/Object;JJ)[D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: astore 8
      // 81: new a/pL
      // 84: dup
      // 85: aload 8
      // 87: bipush 0
      // 88: daload
      // 89: aload 8
      // 8b: bipush 2
      // 8c: daload
      // 8d: dadd
      // 8e: ldc2_w 0.5
      // 91: dmul
      // 92: aload 8
      // 94: bipush 1
      // 95: daload
      // 96: aload 8
      // 98: bipush 3
      // 99: daload
      // 9a: dadd
      // 9b: ldc2_w 0.5
      // 9e: dmul
      // 9f: invokespecial a/pL.<init> (DD)V
      // a2: areturn
      // try (27 -> 32): 33 a/Pl
      // try (30 -> 41): 41 a/Pl
   }

   private p2 T(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 7
      // 017: dup
      // 018: bipush 0
      // 019: aaload
      // 01a: checkcast a/CEO
      // 01d: astore 2
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast java/lang/Double
      // 024: invokevirtual java/lang/Double.doubleValue ()D
      // 027: dstore 3
      // 028: pop
      // 029: getstatic a/CC.a J
      // 02c: lload 5
      // 02e: lxor
      // 02f: lstore 5
      // 031: ldc2_w -7125596877153608507
      // 034: lload 5
      // 036: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: astore 9
      // 03d: aload 2
      // 03e: ldc2_w -7127686482427159011
      // 041: lload 5
      // 043: invokedynamic t (JJ)La/CEO; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: if_acmpeq 07a
      // 04b: dload 7
      // 04d: dconst_0
      // 04e: lload 5
      // 050: lconst_0
      // 051: lcmp
      // 052: ifle 09a
      // 055: aload 9
      // 057: ifnonnull 09a
      // 05a: goto 068
      // 05d: ldc2_w -7129110325317486043
      // 060: lload 5
      // 062: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: dcmpl
      // 069: ifne 097
      // 06c: goto 07a
      // 06f: ldc2_w -7129110325317486043
      // 072: lload 5
      // 074: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: new a/p2
      // 07d: dup
      // 07e: dload 3
      // 07f: ldc2_w 0.5
      // 082: dmul
      // 083: dload 3
      // 084: ldc2_w 0.5
      // 087: dmul
      // 088: invokespecial a/p2.<init> (DD)V
      // 08b: areturn
      // 08c: ldc2_w -7129110325317486043
      // 08f: lload 5
      // 091: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: dload 7
      // 099: dconst_0
      // 09a: dcmpl
      // 09b: aload 9
      // 09d: ifnonnull 0b2
      // 0a0: ifle 0b5
      // 0a3: goto 0b1
      // 0a6: ldc2_w -7129110325317486043
      // 0a9: lload 5
      // 0ab: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: bipush 1
      // 0b2: goto 0b6
      // 0b5: bipush 0
      // 0b6: istore 10
      // 0b8: lconst_0
      // 0b9: lload 5
      // 0bb: lcmp
      // 0bc: ifgt 0dd
      // 0bf: aload 2
      // 0c0: ldc2_w -7126451122228834829
      // 0c3: lload 5
      // 0c5: invokedynamic t (JJ)La/CEO; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: if_acmpne 0dd
      // 0cd: iload 10
      // 0cf: goto 0fa
      // 0d2: ldc2_w -7129110325317486043
      // 0d5: lload 5
      // 0d7: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: iload 10
      // 0df: aload 9
      // 0e1: ifnonnull 0f6
      // 0e4: ifne 0f9
      // 0e7: goto 0f5
      // 0ea: ldc2_w -7129110325317486043
      // 0ed: lload 5
      // 0ef: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: bipush 1
      // 0f6: goto 0fa
      // 0f9: bipush 0
      // 0fa: istore 11
      // 0fc: iload 11
      // 0fe: ifeq 118
      // 101: new a/p2
      // 104: dup
      // 105: dload 3
      // 106: dconst_0
      // 107: invokespecial a/p2.<init> (DD)V
      // 10a: goto 121
      // 10d: ldc2_w -7129110325317486043
      // 110: lload 5
      // 112: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: new a/p2
      // 11b: dup
      // 11c: dconst_0
      // 11d: dload 3
      // 11e: invokespecial a/p2.<init> (DD)V
      // 121: areturn
      // try (33 -> 46): 47 a/Pl
      // try (38 -> 53): 54 a/Pl
      // try (51 -> 68): 68 a/Pl
      // try (74 -> 78): 79 a/Pl
      // try (91 -> 98): 98 a/Pl
      // try (102 -> 106): 107 a/Pl
      // try (115 -> 123): 123 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private double[] Q(Object[] var1) {
      List var4 = (List)var1[0];
      long var2 = (Long)var1[2];
      byte var5 = (Boolean)var1[1];
      var2 = a ^ var2;
      int[] var6 = b<"¢">(180031375391835046L, var2);

      int var10000;
      byte var10001;
      label59: {
         label58: {
            try {
               var10000 = var4.size();
               var10001 = var5;
               if (var6 != null) {
                  break label59;
               }

               if (var5 != 0) {
                  break label58;
               }
            } catch (Pl var15) {
               throw b<"¢">(var15, 176516833286169926L, var2);
            }

            var10001 = 0;
            break label59;
         }

         var10001 = 1;
      }

      int var7 = var10000 + var10001;
      double[] var8 = new double[var7];
      int var9 = 1;

      label49:
      while (var9 < var7) {
         pL var10 = (pL)var4.get((var9 - 1) % var4.size());
         pL var11 = (pL)var4.get(var9 % var4.size());
         if (var2 <= 0L) {
            try {
               var9++;
               if (var6 == null) {
                  continue;
               }
            } catch (Pl var14) {
               throw b<"¢">(var14, 176516833286169926L, var2);
            }

            if (var2 >= 0L) {
               break;
            }
         }

         do {
            try {
               if (var6 != null) {
                  return var8;
               }

               var8[var9] = var8[var9 - 1] + b<"R">(b<"R">(var11, var10, 176141035302738311L, var2), 175738793557399413L, var2);
            } catch (Pl var13) {
               throw b<"¢">(var13, 176516833286169926L, var2);
            }

            try {
               var9++;
               if (var6 == null) {
                  continue label49;
               }
            } catch (Pl var12) {
               throw b<"¢">(var12, 176516833286169926L, var2);
            }
         } while (var2 < 0L);
         break;
      }

      return var8;
   }

   private @Nullable pL x(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 4
      // 0e: aaload
      // 0f: checkcast a/pL
      // 12: astore 3
      // 13: dup
      // 14: bipush 0
      // 15: aaload
      // 16: checkcast a/pL
      // 19: astore 6
      // 1b: dup
      // 1c: bipush 1
      // 1d: aaload
      // 1e: checkcast a/pL
      // 21: astore 7
      // 23: pop
      // 24: getstatic a/CC.a J
      // 27: lload 4
      // 29: lxor
      // 2a: lstore 4
      // 2c: ldc2_w 4331824100218633668
      // 2f: lload 4
      // 31: invokedynamic ¢ (JJ)[I bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 7
      // 38: aload 3
      // 39: ldc2_w 4325614094499043812
      // 3c: lload 4
      // 3e: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: dstore 9
      // 45: astore 8
      // 47: dload 9
      // 49: aload 8
      // 4b: ifnonnull 9c
      // 4e: invokestatic java/lang/Math.abs (D)D
      // 51: ldc2_w 1598394935337495406
      // 54: lload 4
      // 56: lcmp
      // 57: ifle 99
      // 5a: ldc2_w 1.0E-10
      // 5d: dcmpg
      // 5e: ifgt 7c
      // 61: goto 6f
      // 64: ldc2_w 4328310654403353380
      // 67: lload 4
      // 69: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aconst_null
      // 70: areturn
      // 71: ldc2_w 4328310654403353380
      // 74: lload 4
      // 76: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 1
      // 7d: bipush 3
      // 7e: aaload
      // 7f: checkcast a/pL
      // 82: aload 6
      // 84: ldc2_w 4329056360935253989
      // 87: lload 4
      // 89: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: aload 3
      // 8f: ldc2_w 4325614094499043812
      // 92: lload 4
      // 94: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: dload 9
      // 9b: ddiv
      // 9c: dstore 11
      // 9e: aload 6
      // a0: aload 7
      // a2: dload 11
      // a4: ldc2_w 4325521487019431610
      // a7: lload 4
      // a9: invokedynamic R (Ljava/lang/Object;DJJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: ldc2_w 4329279129405982105
      // b1: lload 4
      // b3: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: areturn
      // try (37 -> 48): 49 a/Pl
      // try (40 -> 55): 55 a/Pl
   }

   static {
      a();
      long var0 = a ^ 14819672617985L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[18];
      int var5 = 0;
      String var6 = "·ÊrÛ\u0016\u00adr#\u0091Ái\u007f)Ü\u0086yøX\u0003\u0005 »^¥B3¢8åñG÷Ý\u0087\u001av·:c\u009a×¦\u0086?²\u0001m¸¹\u008a\u0015\u0003fÐ>+9V\"\u001d°Üþ/òhû¼\u007fÞ¤\u008d`8Nq¥ê\u0007î¤IC2\u0010\u000e\f\u0093{\u0099ÄQÍ6[\u0001^\u00960\"É\u0089\u0097ýë¦\u0093á#·\u000bØ\u0019ÿrSz¼O¥Ö¦\u0001\tü®*F";
      int var7 = "·ÊrÛ\u0016\u00adr#\u0091Ái\u007f)Ü\u0086yøX\u0003\u0005 »^¥B3¢8åñG÷Ý\u0087\u001av·:c\u009a×¦\u0086?²\u0001m¸¹\u008a\u0015\u0003fÐ>+9V\"\u001d°Üþ/òhû¼\u007fÞ¤\u008d`8Nq¥ê\u0007î¤IC2\u0010\u000e\f\u0093{\u0099ÄQÍ6[\u0001^\u00960\"É\u0089\u0097ýë¦\u0093á#·\u000bØ\u0019ÿrSz¼O¥Ö¦\u0001\tü®*F"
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
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u0097\u0098ô\u008dWh%üzBÏ\u0091\u0085`ø\u0087";
                  var7 = "\u0097\u0098ô\u008dWh%üzBÏ\u0091\u0085`ø\u0087".length();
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

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1631;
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
         throw new RuntimeException("a/CC", var15);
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
         throw new RuntimeException("a/CC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 4;
         case 2 -> 31;
         case 3 -> 38;
         case 4 -> 29;
         case 5 -> 39;
         case 6 -> 5;
         case 7 -> 26;
         case 8 -> 35;
         case 9 -> 13;
         case 10 -> 25;
         case 11 -> 16;
         case 12 -> 44;
         case 13 -> 51;
         case 14 -> 30;
         case 15 -> 43;
         case 16 -> 33;
         case 17 -> 2;
         case 18 -> 19;
         case 19 -> 28;
         case 20 -> 7;
         case 21 -> 53;
         case 22 -> 12;
         case 23 -> 63;
         case 24 -> 49;
         case 25 -> 54;
         case 26 -> 18;
         case 27 -> 48;
         case 28 -> 11;
         case 29 -> 21;
         case 30 -> 9;
         case 31 -> 14;
         case 32 -> 60;
         case 33 -> 20;
         case 34 -> 32;
         case 35 -> 34;
         case 36 -> 61;
         case 37 -> 41;
         case 38 -> 47;
         case 39 -> 52;
         case 40 -> 45;
         case 41 -> 50;
         case 42 -> 6;
         case 43 -> 62;
         case 44 -> 17;
         case 45 -> 56;
         case 46 -> 8;
         case 47 -> 23;
         case 48 -> 0;
         case 49 -> 15;
         case 50 -> 40;
         case 51 -> 3;
         case 52 -> 59;
         case 53 -> 27;
         case 54 -> 36;
         case 55 -> 57;
         case 56 -> 1;
         case 57 -> 37;
         case 58 -> 42;
         case 59 -> 46;
         case 60 -> 22;
         case 61 -> 10;
         case 62 -> 24;
         default -> 55;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "EBw6";
      e[1] = double.class;
      g[1] = "java/lang/Double";
      e[2] = "}xST";
      e[3] = "]<F&";
      e[4] = "\u0015\f~t";
      e[5] = "cu";
      e[6] = "`~\"j";
      e[7] = "e\u000bg`";
      e[8] = "%W@u";
      e[9] = "$<\r:)\u0019:4\u0017uK\u0005=)";
      e[10] = "L?\u0001T\u0012";
      e[11] = "?f;\u0004S)JF0\u000bBf+H;\u0000F<_";
      e[12] = boolean.class;
      g[12] = "java/lang/Boolean";
      e[13] = "q|\u0005\u0014H\u0016\u0004\\\u000e\u001bYYeR\u0005\u0010]\u0003\u0011";
      e[14] = "6'\u0006!F\u001fC\u0007\r.WP\"\t\u0006%S\nV";
      e[15] = "*`]BBP_@VMS\u001f>N]FWEJ";
      e[16] = "\u0011\u0014.\u001e";
      e[17] = long.class;
      g[17] = "java/lang/Long";
      e[18] = "jtf'\u001d\u0000\u001fTm(\fO~Zf#\b\u0015\n";
      e[19] = "Q@YUDS$`RZU\u001cEnYQQF1";
      e[20] = "t\u001a\u0002Fq^\u0001:\tI`\u0011`4\u0002BdK\u0014";
      e[21] = "H\u0002O&\r";
      e[22] = "U\u001ascS\u001f :xlBPA4sgF\n5";
      e[23] = "R\r";
      e[24] = "e [%";
      e[25] = "\b\u001e*\u0014o\u001e}>!\u001b~Q\u001c0*\u0010z\u000bh";
      e[26] = ">g@)idKGK&x+*I@-|q^";
      e[27] = void.class;
      g[27] = "java/lang/Void";
      e[28] = "fUfb\u00116\u0013umm\u0000yr{ff\u0004#\u0006";
      e[29] = "xN;R";
      e[30] = "\fC*{";
      e[31] = "e\u0015GnWx\u00105LaF7q;GjBm\u0005";
      e[32] = "/#";
      e[33] = "\u001fCQoM#jcZ`\\l\u000bmQkX6\u007f";
      e[34] = "\u007fI\u001a?";
      e[35] = "\u0016\u0014";
      e[36] = "I\u0015x00;<5s?!t];x4%.)";
      e[37] = "\u0002\u0012)0\u007f";
      e[38] = "_{\u0004r7k*[\u000f}&$KU\u0004v\"~?";
      e[39] = "]!\u0007t";
      e[40] = "\u001f\u00007y0\u0010j <v!_\u000b.7}%\u0005\u007f";
      e[41] = "ht";
      e[42] = "\u0012k\u0015i";
      e[43] = "\u000f\u0016\u0018\t";
      e[44] = "Q\u001b\u0001\u0007";
      e[45] = "!\u0002\u001c/\u000e_T\"\u0017 \u001f\u00105,\u001c+\u001bJA";
      e[46] = "l&z1kjq3\"7 dkiM\" j";
      e[47] = "$\u0014]ti@Q4V{x\u000f0:]p|UD";
      e[48] = "\u001d#\n6\u0017\u001dh\u0003\u00019\u0006R\t\r\n2\u0002\b}";
      e[49] = "Ho\u001b\u0017\f[=O\u0010\u0018\u001d\u0014\\A\u001b\u0013\u0019N(";
      e[50] = "G\u001d#7Tc2=(8E,S3#3Av'";
      e[51] = "n?[ntCe0J!\u0015Mn;N{";
      e[52] = "\u0002QyJT*D\f1\rjj\u007fl,^S/C\u0016.\\\u0007~<";
      e[53] = "\"\rJ-\u0012NdUG0+k\u001b\u001b\u0005sJD{\b\u0013y\u0015-$SO7UMqPNI";
      e[54] = "$eAythb8\t>J)yXNc):q6\u001fj-=\u001a";
      e[55] = "\u0002K\u000bc`?_U[g\u0010{\u007f(^3(y@H\u000b0)\u0007";
      e[56] = "HqM:H\u0014\u001drLDntHqM:H\u0014\u001drL";
      e[57] = "w:\u0012D~Kt{Y@\u0011`\u001duZ\u0007pR}fL\r/;-bYG\u007fXmyA\u0000\u0011";
      e[58] = ",arxA8ybs\u0006eX,arxA8ybs\u0006";
      e[59] = "B@\fiDBF\u0005])?V@\u007f\bmRF\u0018\u0012A>\u000e\u001d\u007f";
      e[60] = "kQ\b\u007fl2h\u0010C{\u0003\b\u0001\u0004\u000eay+~PQo2B?\rQkh,n\u0004Ul\u0003|c\f_mm-j\bX\u0006";
      e[61] = "=\u000eC\u001bi\u0014h\rBekt;\b\u0016\u0005p\u0019r[J^\u0017K;\u000f\u0005\u001bw\u001e8\u000e{";
      e[62] = "~Yj>jU+Zk@S5~Yj>jU+Zk@-\n,\u00005-dYp[R";
      e[63] = "Nt\b5PT\u0014,\u0017!:o=ESaWS\u0016(\u001a2\u000b\bq";
      e[64] = "@S\u0016=pm\u001dMF9\u0000):0Cm8+\u0002P\u0016n9U";
      e[65] = "@\fk\u0006V'\u001aTt\u0012<\u001c\u007f\u00046\u0000\\'\u0012Me\\\u0007@";
      e[66] = "z\u000b(\u000eU\t.M \u0000mw\u0017\u001d)\u0017\u000e\u000e(Io\u001f\u0000";
      e[67] = "4X\u0019P?\rn\u0000\u0006DU6BiB\u00048\nl\u0004\u000bWdQ\u000b";
      e[68] = "\u001a1]q\u000fF\u001et\f1tRJ\u000eYu\u0019B@c\u0010&E\u0019'";
      e[69] = "#\u0012\u001d0\u0017>(\u0013A(*RCN\u0018kH=}E\u00197P";
      e[70] = "09:\u001e_fvdrYa!2\u0004wZ^4354X\u000e5\u000e";
      e[71] = "GNr]p\u0007\u0001\u0016\u007f@I<~X=\u0003(\r\u001eK+\twd@K,T\"\n\u0011B(SI";
      e[72] = "]BiyZ-\u0000\\9}*i\u001f!:/Gu\u0006Ls|\u001b.a";
      e[73] = " 9F\u0017\u0015B#x\r\u0013zTJv\u000eT\u001b[*e\u0018^D2s8\u0011\u000e\u001d_:kMUz";
      e[74] = "OW3#(.\t\u000f>>\u0011\u0000vA|}p$\u0016Rjw/M\r@78~+\u0011Aw9\u0011";
      e[75] = "\nf\u001aVojWxJR\u001f.D\u0005O\u0006',He\u001a\u0005&R";
      e[76] = "rjY<;Y47\u0011{\u0005*\u0011W\u0005?\u007f\u0005thQyw\u000bL";
      e[77] = "`V;A_V&\u000e6\\flY@t\u001f\u0007\\9Sb\u0015X5\"A?Z\tS>@\u007f[f";
      e[78] = "ABrI\u0005k\u0007\u001f:\u000e;\u00112\u007f#\r\u00026BA(\f^.\u007f";
      e[79] = "\u000e(wsZYM*'rg#\u0017\u0014q!\n\b\u0015y8rVSr";
      e[80] = "ck\u000b\u0017r  i[\u0016O_zW\n\u0018,|t9[\u0011({\u001f";
      e[81] = "%jo\u0010BTc2b\r{j\u001c| N\u001a^|o6DE7#4j\n\u0005Wv7kt";
      e[82] = " -u;SA}3%?#\u0010SN\"m\u001eBg*&(O\u0002\u001c";
      e[83] = "\u0010T\u0005;g\u001bV\f\b&^=)BJe?\u0011IQ\\o`xHAZ-gG\u0011\u000bV?^";
      e[84] = "#}\u001aZ@^e%\u0017Gya\u001akU\u0004\u0018TzxC\u000eG='%\u001a\u0005\u0002Y#`KEy";
      e[85] = "V(E:0\u001dE/Y=[\u001dMM\u0014'*\u001b[.T<2\\5";
      e[86] = "j\u001c\u0017Y\u0016A*\u000e\u0016EkTQ\u0012\u0014SP\u00198\u0007TQ\u0011$";
      e[87] = "N$RX\u0019%\u001b'S&\u0019\tq$UK\u0007\"\u001cm\u0006\u0017\\E";
      e[88] = "L-\u001ex2\u001d\u000f/Ny\u000fR0!GduBSa\\|2,";
      e[89] = "7EW\u00003\u001e _T\u0011Z\u0005\u007f;S\f0\u000f?\u0003\u000e\u0012`\u000bO";
      e[90] = "ua(JQZ39%WhGLwg\u0014\tP,dq\u001eV9rdvC\u0003W#mrDh";
      e[91] = "u?v%/9v~=!@\b\u001fp>f! \u007fc(l~Idqu#//xp5\"@";
      e[92] = "X\u001f\u001f%\u0012DB\u0010\u0019)vW%\u001c\u0002s\u0017PE\u000f\u0014yH9Z]\u0011$\fI\u0014\u0012\u001dqv";
      e[93] = "'\u0010qm\t,k\u000fj0pu\u001c}(>\u001d|=\u0010amA'Z";
      e[94] = "&X\u0002\\\u0012\u0015`\u0005J\u001b,l{e\f\u0015NAr\u0002VMQU\u0018";
      e[95] = "E}J*\u0007d_qSd9l#dE6\u0002)Jq\u00054C";
      e[96] = "#\u0010xh1eo\u000fc5H<n}!;%59\u0010hhyn^";
      e[97] = "\u0003p7\tL\u0012^ng\r<VU\u0013d_QJX~-\f\r\u0011?";
      e[98] = "\u0003'rgH(E\u007f\u007fzq!:1=9\u0010\"Z\"+3OK\u0004\",n\u001a%U+(iq";
      e[99] = ",\u000b\nIt>jS\u0007TM\u0006\u0015\u001dE\u0017,4u\u000eS\u001ds]+\u000eT@&3z\u0007PGM";
      e[100] = "sb\u0018F\u0019m5:\u0015[ gJ?\u0015\u0013R10:\\F\u0010\u000ep5\u0014P\u001ftu|A\u0012 ";
      e[101] = "\u000fY\u0010\u0010FC\u0004XL\b{%o\u0005\u0015K\u0019@Q\u000e\u0014\u0017\u0001";
      e[102] = "\u0018\u001e$\u0007ZPBF;\u00130k\u001a/\u007fS]W@B6\u0000\u0001\f'";
      e[103] = "\r\u000f\u0016cj\u0005\u0017\u0000\u0010o\u000e)p\f\u000b5o\u0011\u0010\u001f\u001d?0xN\u001f\u001abe\u0016\u001f\u0016\u001ee\u000e";
      e[104] = "\u001646RR~Pl;Okr/\"y\f\ntO1o\u0006U\u001d\u0016lfV\fp_?:\rk";
      e[105] = "_\t\niad\n\n\u000b\u0017a\u0004Y\u000f_wxi\u0010\\\u0003,\u001f";
      e[106] = "*\"V\u0012%\tlz[\u000f\u001c\u0014\u00134\u0019L}\u0003s'\u000fF\"j*z\u0006\u0016{\u0007c)ZM\u001c";
      e[107] = "chS\u0016Tb'i\u0017\u001c3P`\u0007TH\u000bmgg\u0001K\n\u0013";
      e[108] = "r8tp*l/&$tZ=q[#&go5?'c6/N";
      e[109] = "\u000f<Zp\u000bwK=\u001ezlE<S].Tx\u000b3\b-U\u0006";
      e[110] = "\u0002\u000fm\u0001\u001d\u0019F\u000e)\u000bz+)`j_B\u0016\u0006\u0000?\\Ch";
      e[111] = "18}\u000ej:d;|pWZ18}\u000ej:d;|p+c6\u007f;\u0010~`7\u0001";
      e[112] = "K6tj\\M\u001fp|dd0& us\u0007J\u0019t3{\t";
      e[113] = "\rv-\u000bRpK. \u0016k]4`bU\nzTst_U\u0013\u0004wa\u0015\u0005pDlyRk";
      e[114] = "m\u0003klA=8\u0000j\u0012[]m\u0003klA=8\u0000j\u0012\u0000djD-rUgk:";
      e[115] = "%\u001e\u001c,G\u001ba\u001fX& )3q\u001br\u0018\u0014!\u0011Nq\u0019j";
      e[116] = "~,HM/1+/I3/lA,O^16,e\u001c\u0002jQ";
      e[117] = "3E\u0013+\u0016@u\u0018[l(\u00151x\u001blE\u001fj\u0015R?\u0019D\r";
      e[118] = "i3HuJ34-\u0018q:w*P\u001d%\u0002u+0H&\u0003\u000b";
      e[119] = "y^\u001e$\u0019Vz\u001fU vd\u0013\u0011Vg\u0017Os\u0002@mH&#\u0006U'\u0018Ec\u001dM`v";
      e[120] = "S\u001cV\u0011\"\u000e\u0015D[\f\u001b&j\n\u0019Oz\u0004\n\u0019\u000fE%mUBS\u000be\r\u0000ARu";
      e[121] = "\u0003g&{`\\\u0014}%j\tG8\u0019\"wcM\u000b!\u007fi3I{";
      e[122] = "E\"WFjF\u001fzHR\u0000}1\u0013\f\u0012mA\u001d~EA1\u001az";
      e[123] = "Q\u0005\u0010sc\u001d\u0017]\u001dnZ\u000eh\u0013_-;\u0017\b\u0000I'd~W[\u0015i$\u001e\u0002X\u0014\u0017";
      e[124] = "nF9\u0013E\u007f}A%\u0014.rQ#f\nMnfM7\u0003Ii\r";
      e[125] = "tO9d\u0014{.\u0017&p~bKN=~\u0004r(\u000e&fC\u001c";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, CC.class.getClassLoader());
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

      String var6 = g[var4];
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
            var12 = b(3634369297007193L, 0L);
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

      String var6 = g[var4];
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
            var23 = b(3634369297007193L, 0L);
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
            var23 = b(3634369297007193L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 'S' && var8 != 't' && var8 != 'v') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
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
         throw new RuntimeException("a/CC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
