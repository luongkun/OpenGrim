package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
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

public class cJ {
   private final OB k;
   private final List<OB> B;
   private float N;
   private float I;
   private @Nullable OB n;
   private @Nullable OB R;
   private long b;
   private long u;
   private long O;
   private @Nullable OB[] P;
   private int h;
   private @Nullable OB[] p;
   private int F;
   private long Z;
   private @Nullable f S;
   int f;
   boolean z;
   private int x;
   private static int d;
   private static final long a = odd.qU(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap e;
   private static final Map g = new HashMap(13);
   private static final long[] i;
   private static final ConcurrentMap j;
   private static final Map l;
   private static final long m;
   private static final Object[] o = new Object[80];
   private static final String[] q = new String[80];

   public cJ(OB param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cJ.a J
      // 03: ldc2_w 131233775053833
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5770535442502012629
      // 0b: lload 2
      // 0c: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: aload 0
      // 16: new java/util/ArrayList
      // 19: dup
      // 1a: bipush 0
      // 1b: invokespecial java/util/ArrayList.<init> (I)V
      // 1e: putfield a/cJ.B Ljava/util/List;
      // 21: astore 4
      // 23: aload 0
      // 24: ldc NaN
      // 26: putfield a/cJ.N F
      // 29: aload 4
      // 2b: aload 0
      // 2c: ldc NaN
      // 2e: putfield a/cJ.I F
      // 31: aload 0
      // 32: bipush 34
      // 34: ldc2_w 932502962507853543
      // 37: lload 2
      // 38: lxor
      // 39: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: anewarray 93
      // 41: putfield a/cJ.P [La/OB;
      // 44: ifnonnull aa
      // 47: aload 0
      // 48: bipush 34
      // 4a: ldc2_w 932502962507853543
      // 4d: lload 2
      // 4e: lxor
      // 4f: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: anewarray 93
      // 57: putfield a/cJ.p [La/OB;
      // 5a: aload 0
      // 5b: getstatic a/cJ.m J
      // 5e: putfield a/cJ.Z J
      // 61: aload 0
      // 62: aload 1
      // 63: aconst_null
      // 64: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 67: checkcast a/OB
      // 6a: putfield a/cJ.k La/OB;
      // 6d: aload 1
      // 6e: ldc2_w -5764740274846977354
      // 71: lload 2
      // 72: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: ifeq 9f
      // 7a: goto 87
      // 7d: ldc2_w -5767541924422195993
      // 80: lload 2
      // 81: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: new java/lang/IllegalArgumentException
      // 8a: dup
      // 8b: aload 1
      // 8c: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 8f: pop
      // 90: aconst_null
      // 91: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 94: athrow
      // 95: ldc2_w -5767541924422195993
      // 98: lload 2
      // 99: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: aload 1
      // a0: aload 0
      // a1: ldc2_w -5768866583870274841
      // a4: lload 2
      // a5: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: return
      // try (16 -> 54): 55 java/lang/IllegalArgumentException
      // try (32 -> 67): 67 java/lang/IllegalArgumentException
   }

   public OB s() {
      return this.k;
   }

   public void M(float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/cJ.a J
      // 003: ldc2_w 137676700228123
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 73356593422041
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 5
      // 015: dup2
      // 016: bipush 16
      // 018: lshl
      // 019: bipush 32
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 6
      // 01f: dup2
      // 020: bipush 48
      // 022: lshl
      // 023: bipush 48
      // 025: lushr
      // 026: l2i
      // 027: istore 7
      // 029: pop2
      // 02a: dup2
      // 02b: ldc2_w 104268731196114
      // 02e: lxor
      // 02f: lstore 8
      // 031: dup2
      // 032: ldc2_w 64883647249115
      // 035: lxor
      // 036: lstore 10
      // 038: dup2
      // 039: ldc2_w 72688374933772
      // 03c: lxor
      // 03d: lstore 12
      // 03f: pop2
      // 040: ldc2_w 6483207618832189241
      // 043: lload 3
      // 044: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: fload 1
      // 04a: sipush 17683
      // 04d: ldc2_w 2360686613900456772
      // 050: lload 3
      // 051: lxor
      // 052: invokedynamic j (IJ)Ljava/lang/String; bsm=a/cJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w 6476707728881158198
      // 05a: lload 3
      // 05b: invokedynamic Ã (FLjava/lang/Object;JJ)F bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: pop
      // 061: astore 14
      // 063: fload 2
      // 064: sipush 13419
      // 067: ldc2_w 6226930094423867965
      // 06a: lload 3
      // 06b: lxor
      // 06c: invokedynamic j (IJ)Ljava/lang/String; bsm=a/cJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: ldc2_w 6476707728881158198
      // 074: lload 3
      // 075: invokedynamic Ã (FLjava/lang/Object;JJ)F bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: pop
      // 07b: aload 0
      // 07c: sipush 29546
      // 07f: ldc2_w 3026364783367400380
      // 082: lload 3
      // 083: lxor
      // 084: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: putfield a/cJ.f I
      // 08c: fload 1
      // 08d: aload 0
      // 08e: getfield a/cJ.N F
      // 091: fcmpl
      // 092: dup
      // 093: istore 16
      // 095: aload 14
      // 097: ifnonnull 0de
      // 09a: ifne 0c1
      // 09d: goto 0aa
      // 0a0: ldc2_w 6478315093646938869
      // 0a3: lload 3
      // 0a4: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: iload 16
      // 0ac: sipush 21252
      // 0af: ldc2_w 376992581622893527
      // 0b2: lload 3
      // 0b3: lxor
      // 0b4: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ixor
      // 0ba: istore 17
      // 0bc: aload 14
      // 0be: ifnull 35d
      // 0c1: iload 16
      // 0c3: sipush 20588
      // 0c6: ldc2_w 7207457543188547773
      // 0c9: lload 3
      // 0ca: lxor
      // 0cb: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ixor
      // 0d1: goto 0de
      // 0d4: ldc2_w 6478315093646938869
      // 0d7: lload 3
      // 0d8: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: istore 17
      // 0e0: aload 14
      // 0e2: ifnull 35d
      // 0e5: fload 2
      // 0e6: aload 0
      // 0e7: getfield a/cJ.I F
      // 0ea: fcmpl
      // 0eb: dup
      // 0ec: aload 14
      // 0ee: ifnonnull 136
      // 0f1: goto 0fe
      // 0f4: ldc2_w 6478315093646938869
      // 0f7: lload 3
      // 0f8: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: istore 16
      // 100: ifeq 11a
      // 103: iload 16
      // 105: sipush 21863
      // 108: ldc2_w 1983313735463112114
      // 10b: lload 3
      // 10c: lxor
      // 10d: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ixor
      // 113: istore 17
      // 115: aload 14
      // 117: ifnull 35d
      // 11a: iload 16
      // 11c: sipush 3940
      // 11f: ldc2_w 8918740407349729204
      // 122: lload 3
      // 123: lxor
      // 124: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: goto 136
      // 12c: ldc2_w 6478315093646938869
      // 12f: lload 3
      // 130: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: ixor
      // 137: istore 17
      // 139: aload 14
      // 13b: ifnull 35d
      // 13e: aload 0
      // 13f: fload 1
      // 140: putfield a/cJ.N F
      // 143: aload 0
      // 144: fload 2
      // 145: putfield a/cJ.I F
      // 148: bipush 0
      // 149: istore 15
      // 14b: iload 15
      // 14d: aload 0
      // 14e: getfield a/cJ.B Ljava/util/List;
      // 151: invokeinterface java/util/List.size ()I 1
      // 156: if_icmpge 18a
      // 159: aload 0
      // 15a: getfield a/cJ.B Ljava/util/List;
      // 15d: iload 15
      // 15f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 164: checkcast a/OB
      // 167: ldc2_w 6476834594731606312
      // 16a: lload 3
      // 16b: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: aload 14
      // 172: ifnonnull 19b
      // 175: iinc 15 1
      // 178: aload 14
      // 17a: ifnull 14b
      // 17d: goto 18a
      // 180: ldc2_w 6478315093646938869
      // 183: lload 3
      // 184: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: aload 0
      // 18b: getfield a/cJ.k La/OB;
      // 18e: fload 1
      // 18f: fload 1
      // 190: fload 2
      // 191: fload 2
      // 192: ldc2_w 6477458333071899140
      // 195: lload 3
      // 196: invokedynamic ö (Ljava/lang/Object;FFFFJJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: aload 0
      // 19c: getfield a/cJ.n La/OB;
      // 19f: ifnull 32e
      // 1a2: aload 0
      // 1a3: aload 14
      // 1a5: ifnonnull 32f
      // 1a8: goto 1b5
      // 1ab: ldc2_w 6478315093646938869
      // 1ae: lload 3
      // 1af: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: getfield a/cJ.n La/OB;
      // 1b8: astore 15
      // 1ba: aload 15
      // 1bc: aload 14
      // 1be: ifnonnull 233
      // 1c1: ldc2_w 6478020167471213501
      // 1c4: lload 3
      // 1c5: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: ifeq 224
      // 1cd: goto 1da
      // 1d0: ldc2_w 6478315093646938869
      // 1d3: lload 3
      // 1d4: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: athrow
      // 1da: aload 15
      // 1dc: aload 14
      // 1de: ifnonnull 233
      // 1e1: goto 1ee
      // 1e4: ldc2_w 6478315093646938869
      // 1e7: lload 3
      // 1e8: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: ldc2_w 6477951143822377326
      // 1f1: lload 3
      // 1f2: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ifeq 224
      // 1fa: goto 207
      // 1fd: ldc2_w 6478315093646938869
      // 200: lload 3
      // 201: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: aload 15
      // 209: ldc2_w 6476950062967534590
      // 20c: lload 3
      // 20d: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: aload 14
      // 214: ifnull 309
      // 217: goto 224
      // 21a: ldc2_w 6478315093646938869
      // 21d: lload 3
      // 21e: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: aload 15
      // 226: goto 233
      // 229: ldc2_w 6478315093646938869
      // 22c: lload 3
      // 22d: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: aload 14
      // 235: ifnonnull 260
      // 238: ldc2_w 6478020167471213501
      // 23b: lload 3
      // 23c: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: ifeq 309
      // 244: goto 251
      // 247: ldc2_w 6478315093646938869
      // 24a: lload 3
      // 24b: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: athrow
      // 251: aload 15
      // 253: goto 260
      // 256: ldc2_w 6478315093646938869
      // 259: lload 3
      // 25a: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: athrow
      // 260: aload 14
      // 262: ifnonnull 2a1
      // 265: lload 10
      // 267: bipush 2
      // 268: anewarray 4
      // 26b: dup_x2
      // 26c: dup_x2
      // 26d: pop
      // 26e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 271: bipush 1
      // 272: swap
      // 273: aastore
      // 274: dup_x1
      // 275: swap
      // 276: bipush 0
      // 277: swap
      // 278: aastore
      // 279: ldc2_w 6476322729565214778
      // 27c: lload 3
      // 27d: invokedynamic Ã (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: ifne 309
      // 285: goto 292
      // 288: ldc2_w 6478315093646938869
      // 28b: lload 3
      // 28c: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: athrow
      // 292: aload 15
      // 294: goto 2a1
      // 297: ldc2_w 6478315093646938869
      // 29a: lload 3
      // 29b: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: athrow
      // 2a1: aload 14
      // 2a3: ifnonnull 300
      // 2a6: ldc2_w 6479990672582460580
      // 2a9: lload 3
      // 2aa: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: ifeq 2f1
      // 2b2: goto 2bf
      // 2b5: ldc2_w 6478315093646938869
      // 2b8: lload 3
      // 2b9: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: athrow
      // 2bf: aload 0
      // 2c0: aload 15
      // 2c2: lload 8
      // 2c4: bipush 2
      // 2c5: anewarray 4
      // 2c8: dup_x2
      // 2c9: dup_x2
      // 2ca: pop
      // 2cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ce: bipush 1
      // 2cf: swap
      // 2d0: aastore
      // 2d1: dup_x1
      // 2d2: swap
      // 2d3: bipush 0
      // 2d4: swap
      // 2d5: aastore
      // 2d6: ldc2_w 6483788402193815637
      // 2d9: lload 3
      // 2da: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: aload 14
      // 2e1: ifnull 309
      // 2e4: goto 2f1
      // 2e7: ldc2_w 6478315093646938869
      // 2ea: lload 3
      // 2eb: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: athrow
      // 2f1: aload 15
      // 2f3: goto 300
      // 2f6: ldc2_w 6478315093646938869
      // 2f9: lload 3
      // 2fa: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: athrow
      // 300: ldc2_w 6480074041878080680
      // 303: lload 3
      // 304: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: aload 0
      // 30a: lload 12
      // 30c: aload 15
      // 30e: bipush 2
      // 30f: anewarray 4
      // 312: dup_x1
      // 313: swap
      // 314: bipush 1
      // 315: swap
      // 316: aastore
      // 317: dup_x2
      // 318: dup_x2
      // 319: pop
      // 31a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31d: bipush 0
      // 31e: swap
      // 31f: aastore
      // 320: ldc2_w 6478383407955810877
      // 323: lload 3
      // 324: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 329: aload 14
      // 32b: ifnull 19b
      // 32e: aload 0
      // 32f: iload 5
      // 331: i2c
      // 332: iload 6
      // 334: iload 7
      // 336: i2s
      // 337: bipush 3
      // 338: anewarray 4
      // 33b: dup_x1
      // 33c: swap
      // 33d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 340: bipush 2
      // 341: swap
      // 342: aastore
      // 343: dup_x1
      // 344: swap
      // 345: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 348: bipush 1
      // 349: swap
      // 34a: aastore
      // 34b: dup_x1
      // 34c: swap
      // 34d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 350: bipush 0
      // 351: swap
      // 352: aastore
      // 353: ldc2_w 6483916204606076857
      // 356: lload 3
      // 357: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35c: return
      // 35d: iload 17
      // 35f: iload 16
      // 361: ixor
      // 362: sipush 21863
      // 365: ldc2_w 1983313735463112114
      // 368: lload 3
      // 369: lxor
      // 36a: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: ixor
      // 370: tableswitch 32 0 3 -562 -651 -562 -486
      // 390: aconst_null
      // 391: athrow
      // try (78 -> 81): 82 java/lang/IllegalArgumentException
      // try (94 -> 103): 104 java/lang/IllegalArgumentException
      // try (109 -> 118): 119 java/lang/IllegalArgumentException
      // try (133 -> 141): 142 java/lang/IllegalArgumentException
      // try (163 -> 176): 177 java/lang/IllegalArgumentException
      // try (190 -> 196): 197 java/lang/IllegalArgumentException
      // try (203 -> 210): 211 java/lang/IllegalArgumentException
      // try (206 -> 218): 219 java/lang/IllegalArgumentException
      // try (215 -> 227): 228 java/lang/IllegalArgumentException
      // try (223 -> 238): 239 java/lang/IllegalArgumentException
      // try (232 -> 244): 245 java/lang/IllegalArgumentException
      // try (249 -> 255): 256 java/lang/IllegalArgumentException
      // try (251 -> 261): 262 java/lang/IllegalArgumentException
      // try (266 -> 287): 288 java/lang/IllegalArgumentException
      // try (268 -> 293): 294 java/lang/IllegalArgumentException
      // try (298 -> 304): 305 java/lang/IllegalArgumentException
      // try (300 -> 331): 332 java/lang/IllegalArgumentException
      // try (309 -> 337): 338 java/lang/IllegalArgumentException
   }

   private void P(Object[] param1) {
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
      // 004: checkcast a/OB
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/cJ.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 34960100121878
      // 01f: lxor
      // 020: lstore 5
      // 022: dup2
      // 023: ldc2_w 57715152419552
      // 026: lxor
      // 027: lstore 7
      // 029: dup2
      // 02a: ldc2_w 51986292688873
      // 02d: lxor
      // 02e: lstore 9
      // 030: pop2
      // 031: ldc2_w -5126232440907717094
      // 034: lload 2
      // 035: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 11
      // 03c: aload 4
      // 03e: aload 11
      // 040: ifnonnull 065
      // 043: instanceof a/IA
      // 046: ifeq 09b
      // 049: goto 056
      // 04c: ldc2_w -5132813321427913770
      // 04f: lload 2
      // 050: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 4
      // 058: goto 065
      // 05b: ldc2_w -5132813321427913770
      // 05e: lload 2
      // 05f: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: checkcast a/IA
      // 068: astore 13
      // 06a: aload 13
      // 06c: ldc2_w -5132391679740474272
      // 06f: lload 2
      // 070: invokedynamic ö (Ljava/lang/Object;JJ)La/CPZ; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ldc2_w -5133911914210768273
      // 078: lload 2
      // 079: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ifeq 09b
      // 081: fconst_2
      // 082: aload 13
      // 084: ldc2_w -5126932581897460373
      // 087: lload 2
      // 088: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: fmul
      // 08e: goto 09c
      // 091: ldc2_w -5132813321427913770
      // 094: lload 2
      // 095: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: fconst_0
      // 09c: fstore 12
      // 09e: lload 2
      // 09f: fconst_0
      // 0a0: aload 0
      // 0a1: getfield a/cJ.N F
      // 0a4: fload 12
      // 0a6: fsub
      // 0a7: invokestatic java/lang/Math.max (FF)F
      // 0aa: fstore 13
      // 0ac: lconst_0
      // 0ad: fconst_0
      // 0ae: aload 0
      // 0af: getfield a/cJ.I F
      // 0b2: fload 12
      // 0b4: fsub
      // 0b5: invokestatic java/lang/Math.max (FF)F
      // 0b8: fstore 14
      // 0ba: lcmp
      // 0bb: aload 4
      // 0bd: ldc2_w -5133963262492353080
      // 0c0: lload 2
      // 0c1: invokedynamic ö (Ljava/lang/Object;JJ)La/CNC; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: lload 5
      // 0c8: fload 13
      // 0ca: bipush 3
      // 0cb: anewarray 4
      // 0ce: dup_x1
      // 0cf: swap
      // 0d0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d3: bipush 2
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x2
      // 0d7: dup_x2
      // 0d8: pop
      // 0d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dc: bipush 1
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: bipush 0
      // 0e2: swap
      // 0e3: aastore
      // 0e4: ldc2_w -5126656705781413355
      // 0e7: lload 2
      // 0e8: invokedynamic Ã (Ljava/lang/Object;JJ)F bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: fstore 15
      // 0ef: aload 4
      // 0f1: ldc2_w -5133485395841738977
      // 0f4: lload 2
      // 0f5: invokedynamic ö (Ljava/lang/Object;JJ)La/CNC; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: lload 5
      // 0fc: fload 14
      // 0fe: bipush 3
      // 0ff: anewarray 4
      // 102: dup_x1
      // 103: swap
      // 104: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 107: bipush 2
      // 108: swap
      // 109: aastore
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 1
      // 111: swap
      // 112: aastore
      // 113: dup_x1
      // 114: swap
      // 115: bipush 0
      // 116: swap
      // 117: aastore
      // 118: ldc2_w -5126656705781413355
      // 11b: lload 2
      // 11c: invokedynamic Ã (Ljava/lang/Object;JJ)F bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: fstore 16
      // 123: iflt 13e
      // 126: aload 4
      // 128: aload 11
      // 12a: ifnonnull 162
      // 12d: fload 15
      // 12f: fload 13
      // 131: fload 16
      // 133: fload 14
      // 135: ldc2_w -5131990092795012313
      // 138: lload 2
      // 139: invokedynamic ö (Ljava/lang/Object;FFFFJJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: aload 4
      // 140: instanceof a/IA
      // 143: ifeq 174
      // 146: goto 153
      // 149: ldc2_w -5132813321427913770
      // 14c: lload 2
      // 14d: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: aload 4
      // 155: goto 162
      // 158: ldc2_w -5132813321427913770
      // 15b: lload 2
      // 15c: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: checkcast a/IA
      // 165: astore 17
      // 167: ldc2_w 1300938824983903432
      // 16a: lload 2
      // 16b: lcmp
      // 16c: iflt 17f
      // 16f: aload 11
      // 171: ifnull 17f
      // 174: return
      // 175: ldc2_w -5132813321427913770
      // 178: lload 2
      // 179: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: aload 4
      // 181: aload 11
      // 183: ifnonnull 205
      // 186: lload 9
      // 188: bipush 2
      // 189: anewarray 4
      // 18c: dup_x2
      // 18d: dup_x2
      // 18e: pop
      // 18f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 192: bipush 1
      // 193: swap
      // 194: aastore
      // 195: lload 2
      // 196: lconst_1
      // 197: lcmp
      // 198: ifle 1f5
      // 19b: dup_x1
      // 19c: swap
      // 19d: bipush 0
      // 19e: swap
      // 19f: aastore
      // 1a0: ldc2_w -5126304118574456105
      // 1a3: lload 2
      // 1a4: invokedynamic Ã (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: ifne 1d3
      // 1ac: goto 1b9
      // 1af: ldc2_w -5132813321427913770
      // 1b2: lload 2
      // 1b3: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: athrow
      // 1b9: aload 17
      // 1bb: ldc NaN
      // 1bd: ldc NaN
      // 1bf: ldc2_w -5132314020298317889
      // 1c2: lload 2
      // 1c3: invokedynamic ö (Ljava/lang/Object;FFJJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: return
      // 1c9: ldc2_w -5132813321427913770
      // 1cc: lload 2
      // 1cd: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: athrow
      // 1d3: aload 0
      // 1d4: sipush 3090
      // 1d7: ldc2_w 7405706477208352227
      // 1da: lload 2
      // 1db: lxor
      // 1dc: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: putfield a/cJ.z Z
      // 1e4: aload 4
      // 1e6: lload 7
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
      // 1fa: ldc2_w -5126736176493431299
      // 1fd: lload 2
      // 1fe: invokedynamic Ã (Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: aload 4
      // 205: fload 15
      // 207: fload 13
      // 209: fload 16
      // 20b: fload 14
      // 20d: ldc2_w -5131990092795012313
      // 210: lload 2
      // 211: invokedynamic ö (Ljava/lang/Object;FFFFJJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: aload 17
      // 218: aload 4
      // 21a: ldc2_w -5133789018041909467
      // 21d: lload 2
      // 21e: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: aload 4
      // 225: ldc2_w -5127103582568196012
      // 228: lload 2
      // 229: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ldc2_w -5132314020298317889
      // 231: lload 2
      // 232: invokedynamic ö (Ljava/lang/Object;FFJJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: aload 0
      // 238: sipush 29546
      // 23b: ldc2_w 3026351363573959327
      // 23e: lload 2
      // 23f: lxor
      // 240: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: putfield a/cJ.z Z
      // 248: goto 261
      // 24b: astore 18
      // 24d: aload 0
      // 24e: sipush 29546
      // 251: ldc2_w 3026351363573959327
      // 254: lload 2
      // 255: lxor
      // 256: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: putfield a/cJ.z Z
      // 25e: aload 18
      // 260: athrow
      // 261: aload 4
      // 263: lload 7
      // 265: bipush 2
      // 266: anewarray 4
      // 269: dup_x2
      // 26a: dup_x2
      // 26b: pop
      // 26c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26f: bipush 1
      // 270: swap
      // 271: aastore
      // 272: dup_x1
      // 273: swap
      // 274: bipush 0
      // 275: swap
      // 276: aastore
      // 277: ldc2_w -5126736176493431299
      // 27a: lload 2
      // 27b: invokedynamic Ã (Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: aload 4
      // 282: fload 15
      // 284: fload 13
      // 286: fload 16
      // 288: fload 14
      // 28a: ldc2_w -5131990092795012313
      // 28d: lload 2
      // 28e: invokedynamic ö (Ljava/lang/Object;FFFFJJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: return
      // try (192 -> 227): 227 java/lang/IllegalArgumentException
      // try (189 -> 215): 216 java/lang/IllegalArgumentException
      // try (182 -> 185): 185 java/lang/IllegalArgumentException
      // try (155 -> 171): 172 java/lang/IllegalArgumentException
      // try (152 -> 165): 166 java/lang/IllegalArgumentException
      // try (53 -> 68): 68 java/lang/IllegalArgumentException
      // try (38 -> 46): 47 java/lang/IllegalArgumentException
      // try (35 -> 40): 41 java/lang/IllegalArgumentException
      // try (238 -> 277): 285 null
      // try (285 -> 286): 285 null
   }

   private static boolean s(Object[] param0) {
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
      // 004: checkcast a/OB
      // 007: astore 3
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 1
      // 012: pop
      // 013: getstatic a/cJ.a J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: lload 1
      // 01a: dup2
      // 01b: ldc2_w 83454716995998
      // 01e: lxor
      // 01f: lstore 4
      // 021: dup2
      // 022: ldc2_w 91188106019825
      // 025: lxor
      // 026: lstore 6
      // 028: pop2
      // 029: ldc2_w 4378496533502632450
      // 02c: lload 1
      // 02d: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: bipush 0
      // 033: istore 9
      // 035: astore 8
      // 037: iload 9
      // 039: aload 3
      // 03a: ldc2_w 4386420263278032752
      // 03d: lload 1
      // 03e: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: if_icmpge 0d9
      // 046: aload 3
      // 047: lconst_0
      // 048: lload 1
      // 049: lcmp
      // 04a: ifgt 0fd
      // 04d: iload 9
      // 04f: aload 8
      // 051: ifnonnull 0f4
      // 054: ldc2_w 4377939792775990098
      // 057: lload 1
      // 058: invokedynamic ö (Ljava/lang/Object;IJJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: astore 10
      // 05f: aload 10
      // 061: lload 4
      // 063: bipush 1
      // 064: anewarray 4
      // 067: dup_x2
      // 068: dup_x2
      // 069: pop
      // 06a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06d: bipush 0
      // 06e: swap
      // 06f: aastore
      // 070: ldc2_w 4378422932120024861
      // 073: lload 1
      // 074: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: aload 8
      // 07b: ifnonnull 0d0
      // 07e: ifne 0cf
      // 081: goto 08e
      // 084: ldc2_w 4385636177329125326
      // 087: lload 1
      // 088: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 10
      // 090: lload 6
      // 092: bipush 2
      // 093: anewarray 4
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09c: bipush 1
      // 09d: swap
      // 09e: aastore
      // 09f: dup_x1
      // 0a0: swap
      // 0a1: bipush 0
      // 0a2: swap
      // 0a3: aastore
      // 0a4: ldc2_w 4378563405101393615
      // 0a7: lload 1
      // 0a8: invokedynamic Ã (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: aload 8
      // 0af: ifnonnull 0d0
      // 0b2: goto 0bf
      // 0b5: ldc2_w 4385636177329125326
      // 0b8: lload 1
      // 0b9: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: ifeq 0d1
      // 0c2: goto 0cf
      // 0c5: ldc2_w 4385636177329125326
      // 0c8: lload 1
      // 0c9: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: bipush 1
      // 0d0: ireturn
      // 0d1: iinc 9 1
      // 0d4: aload 8
      // 0d6: ifnull 037
      // 0d9: lload 1
      // 0da: lconst_1
      // 0db: lcmp
      // 0dc: iflt 149
      // 0df: bipush 0
      // 0e0: istore 9
      // 0e2: iload 9
      // 0e4: aload 3
      // 0e5: ldc2_w 4377889997642204677
      // 0e8: lload 1
      // 0e9: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: if_icmpge 14e
      // 0f1: aload 3
      // 0f2: iload 9
      // 0f4: ldc2_w 4386117290567553836
      // 0f7: lload 1
      // 0f8: invokedynamic ö (Ljava/lang/Object;IJJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: lload 4
      // 0ff: bipush 1
      // 100: anewarray 4
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 109: bipush 0
      // 10a: swap
      // 10b: aastore
      // 10c: ldc2_w 4378422932120024861
      // 10f: lload 1
      // 110: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: aload 8
      // 117: ldc2_w 5970614109679403158
      // 11a: lload 1
      // 11b: lcmp
      // 11c: ifle 124
      // 11f: ifnonnull 157
      // 122: aload 8
      // 124: ifnonnull 145
      // 127: goto 134
      // 12a: ldc2_w 4385636177329125326
      // 12d: lload 1
      // 12e: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: ifeq 146
      // 137: goto 144
      // 13a: ldc2_w 4385636177329125326
      // 13d: lload 1
      // 13e: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: bipush 1
      // 145: ireturn
      // 146: iinc 9 1
      // 149: aload 8
      // 14b: ifnull 0e2
      // 14e: lload 1
      // 14f: ldc2_w -1166838187549230290
      // 152: lcmp
      // 153: iflt 149
      // 156: bipush 0
      // 157: ireturn
      // try (51 -> 68): 69 java/lang/IllegalArgumentException
      // try (67 -> 94): 95 java/lang/IllegalArgumentException
      // try (73 -> 100): 101 java/lang/IllegalArgumentException
      // try (124 -> 148): 149 java/lang/IllegalArgumentException
      // try (146 -> 154): 155 java/lang/IllegalArgumentException
   }

   private static void y(Object[] param0) {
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
      // 004: checkcast a/OB
      // 007: astore 3
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 1
      // 012: pop
      // 013: getstatic a/cJ.a J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: lload 1
      // 01a: dup2
      // 01b: ldc2_w 88867359741079
      // 01e: lxor
      // 01f: lstore 4
      // 021: dup2
      // 022: ldc2_w 91188106019825
      // 025: lxor
      // 026: lstore 6
      // 028: pop2
      // 029: ldc2_w 129074229686443787
      // 02c: lload 1
      // 02d: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: bipush 0
      // 033: istore 9
      // 035: astore 8
      // 037: iload 9
      // 039: aload 3
      // 03a: ldc2_w 132481018914998905
      // 03d: lload 1
      // 03e: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: if_icmpge 0d2
      // 046: aload 8
      // 048: ifnonnull 110
      // 04b: aload 3
      // 04c: iload 9
      // 04e: ldc2_w 128504588539000411
      // 051: lload 1
      // 052: invokedynamic ö (Ljava/lang/Object;IJJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: astore 10
      // 059: aload 8
      // 05b: lload 1
      // 05c: lconst_1
      // 05d: lcmp
      // 05e: iflt 0cf
      // 061: ifnonnull 0cd
      // 064: aload 10
      // 066: lload 4
      // 068: bipush 1
      // 069: anewarray 4
      // 06c: dup_x2
      // 06d: dup_x2
      // 06e: pop
      // 06f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 072: lload 1
      // 073: lconst_0
      // 074: lcmp
      // 075: ifle 0b9
      // 078: bipush 0
      // 079: swap
      // 07a: aastore
      // 07b: ldc2_w 129007076408691220
      // 07e: lload 1
      // 07f: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ifeq 0ab
      // 087: goto 094
      // 08a: ldc2_w 132279942446041799
      // 08d: lload 1
      // 08e: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: aload 3
      // 095: ldc2_w 130670457207068954
      // 098: lload 1
      // 099: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: goto 0ab
      // 0a1: ldc2_w 132279942446041799
      // 0a4: lload 1
      // 0a5: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 10
      // 0ad: lload 6
      // 0af: bipush 2
      // 0b0: anewarray 4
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
      // 0c1: ldc2_w 129278440841170156
      // 0c4: lload 1
      // 0c5: invokedynamic Ã (Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: iinc 9 1
      // 0cd: aload 8
      // 0cf: ifnull 037
      // 0d2: ldc2_w 5993802534098256359
      // 0d5: lload 1
      // 0d6: lcmp
      // 0d7: iflt 110
      // 0da: aload 3
      // 0db: aload 8
      // 0dd: ifnonnull 107
      // 0e0: ldc2_w 128485579361434380
      // 0e3: lload 1
      // 0e4: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ifle 110
      // 0ec: goto 0f9
      // 0ef: ldc2_w 132279942446041799
      // 0f2: lload 1
      // 0f3: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 3
      // 0fa: goto 107
      // 0fd: ldc2_w 132279942446041799
      // 100: lload 1
      // 101: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: ldc2_w 130670457207068954
      // 10a: lload 1
      // 10b: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: return
      // try (47 -> 72): 73 java/lang/IllegalArgumentException
      // try (53 -> 81): 82 java/lang/IllegalArgumentException
      // try (112 -> 119): 120 java/lang/IllegalArgumentException
      // try (115 -> 125): 126 java/lang/IllegalArgumentException
   }

   private static float b(Object[] var0) {
      float var1 = (Float)var0[2];
      CNC var2 = (CNC)var0[0];
      long var3 = (Long)var0[1];
      var3 = a ^ var3;

      try {
         if (c<"ö">(var2, 2748122527264824304L, var3)) {
            return Math.min(var1, Math.clamp(var1, c<"ö">(var2, 2748521470395917947L, var3), c<"ö">(var2, 2747257782140732443L, var3)));
         }
      } catch (IllegalArgumentException var5) {
         throw c<"Ã">(var5, 2748278096788909361L, var3);
      }

      return 0.0F;
   }

   public void q(Po param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/cJ.a J
      // 003: ldc2_w 1784852133677
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 86040245161634
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 98682259923722
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: aload 0
      // 019: sipush 29546
      // 01c: ldc2_w 3026333276721120906
      // 01f: lload 2
      // 020: lxor
      // 021: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: putfield a/cJ.x I
      // 029: ldc2_w -806559596001039857
      // 02c: lload 2
      // 02d: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aload 1
      // 033: ldc2_w -806767242716647213
      // 036: lload 2
      // 037: invokedynamic ö (Ljava/lang/Object;JJ)J bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: lstore 9
      // 03e: astore 8
      // 040: lload 9
      // 042: aload 0
      // 043: getfield a/cJ.Z J
      // 046: lcmp
      // 047: aload 8
      // 049: ifnonnull 092
      // 04c: ifeq 091
      // 04f: goto 05c
      // 052: ldc2_w -805610066205655101
      // 055: lload 2
      // 056: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 0
      // 05d: lload 9
      // 05f: putfield a/cJ.Z J
      // 062: aload 0
      // 063: aload 0
      // 064: getfield a/cJ.k La/OB;
      // 067: lload 4
      // 069: bipush 2
      // 06a: anewarray 4
      // 06d: dup_x2
      // 06e: dup_x2
      // 06f: pop
      // 070: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 073: bipush 1
      // 074: swap
      // 075: aastore
      // 076: dup_x1
      // 077: swap
      // 078: bipush 0
      // 079: swap
      // 07a: aastore
      // 07b: ldc2_w -806700585057571285
      // 07e: lload 2
      // 07f: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: goto 091
      // 087: ldc2_w -805610066205655101
      // 08a: lload 2
      // 08b: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: bipush 0
      // 092: istore 11
      // 094: iload 11
      // 096: aload 0
      // 097: getfield a/cJ.h I
      // 09a: if_icmpge 1b3
      // 09d: aload 0
      // 09e: getfield a/cJ.P [La/OB;
      // 0a1: iload 11
      // 0a3: aaload
      // 0a4: astore 12
      // 0a6: aload 0
      // 0a7: aload 8
      // 0a9: ifnonnull 1b4
      // 0ac: getfield a/cJ.P [La/OB;
      // 0af: iload 11
      // 0b1: aconst_null
      // 0b2: aastore
      // 0b3: aload 12
      // 0b5: aload 8
      // 0b7: ifnonnull 0f8
      // 0ba: goto 0c7
      // 0bd: ldc2_w -805610066205655101
      // 0c0: lload 2
      // 0c1: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: ifnonnull 0e9
      // 0ca: goto 0d7
      // 0cd: ldc2_w -805610066205655101
      // 0d0: lload 2
      // 0d1: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 8
      // 0d9: ifnull 1ab
      // 0dc: goto 0e9
      // 0df: ldc2_w -805610066205655101
      // 0e2: lload 2
      // 0e3: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: aload 12
      // 0eb: goto 0f8
      // 0ee: ldc2_w -805610066205655101
      // 0f1: lload 2
      // 0f2: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: ldc2_w -806055433743572850
      // 0fb: lload 2
      // 0fc: invokedynamic ö (Ljava/lang/Object;JJ)La/C0; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: astore 13
      // 103: aload 8
      // 105: ifnonnull 1ae
      // 108: aload 13
      // 10a: ldc2_w -804448428037818601
      // 10d: lload 2
      // 10e: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ifeq 1ab
      // 116: goto 123
      // 119: ldc2_w -805610066205655101
      // 11c: lload 2
      // 11d: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: aload 12
      // 125: ldc2_w -805966539340230663
      // 128: lload 2
      // 129: invokedynamic ö (Ljava/lang/Object;JJ)La/cJ; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 8
      // 130: ifnonnull 1a2
      // 133: goto 140
      // 136: ldc2_w -805610066205655101
      // 139: lload 2
      // 13a: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 0
      // 141: if_acmpne 1ab
      // 144: goto 151
      // 147: ldc2_w -805610066205655101
      // 14a: lload 2
      // 14b: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: aload 13
      // 153: sipush 29546
      // 156: ldc2_w 3026333276721120906
      // 159: lload 2
      // 15a: lxor
      // 15b: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: ldc2_w -804448428037818601
      // 163: lload 2
      // 164: invokedynamic ã (Ljava/lang/Object;ZJJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: aload 13
      // 16b: aload 1
      // 16c: lload 9
      // 16e: lload 6
      // 170: bipush 3
      // 171: anewarray 4
      // 174: dup_x2
      // 175: dup_x2
      // 176: pop
      // 177: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17a: bipush 2
      // 17b: swap
      // 17c: aastore
      // 17d: dup_x2
      // 17e: dup_x2
      // 17f: pop
      // 180: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 183: bipush 1
      // 184: swap
      // 185: aastore
      // 186: dup_x1
      // 187: swap
      // 188: bipush 0
      // 189: swap
      // 18a: aastore
      // 18b: ldc2_w -803931268806337075
      // 18e: lload 2
      // 18f: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: aload 0
      // 195: goto 1a2
      // 198: ldc2_w -805610066205655101
      // 19b: lload 2
      // 19c: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: dup
      // 1a3: getfield a/cJ.x I
      // 1a6: bipush 1
      // 1a7: iadd
      // 1a8: putfield a/cJ.x I
      // 1ab: iinc 11 1
      // 1ae: aload 8
      // 1b0: ifnull 094
      // 1b3: aload 0
      // 1b4: sipush 29546
      // 1b7: ldc2_w 3026333276721120906
      // 1ba: lload 2
      // 1bb: lxor
      // 1bc: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: putfield a/cJ.h I
      // 1c4: return
      // try (30 -> 37): 38 java/lang/IllegalArgumentException
      // try (36 -> 66): 67 java/lang/IllegalArgumentException
      // try (82 -> 92): 93 java/lang/IllegalArgumentException
      // try (85 -> 98): 99 java/lang/IllegalArgumentException
      // try (97 -> 105): 106 java/lang/IllegalArgumentException
      // try (103 -> 111): 112 java/lang/IllegalArgumentException
      // try (120 -> 127): 128 java/lang/IllegalArgumentException
      // try (122 -> 138): 139 java/lang/IllegalArgumentException
      // try (132 -> 145): 146 java/lang/IllegalArgumentException
      // try (143 -> 188): 189 java/lang/IllegalArgumentException
   }

   public int Q() {
      return this.f;
   }

   public int V() {
      return this.x;
   }

   void c(Object[] param1) {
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
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/OB
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/cJ.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w -8137737960527457839
      // 1d: lload 2
      // 1e: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: aload 0
      // 26: aload 5
      // 28: ifnonnull 65
      // 2b: getfield a/cJ.F I
      // 2e: aload 0
      // 2f: getfield a/cJ.p [La/OB;
      // 32: arraylength
      // 33: if_icmpne 64
      // 36: goto 43
      // 39: ldc2_w -8138125700068195299
      // 3c: lload 2
      // 3d: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 0
      // 44: aload 0
      // 45: getfield a/cJ.p [La/OB;
      // 48: bipush 2
      // 49: aload 0
      // 4a: getfield a/cJ.F I
      // 4d: imul
      // 4e: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 51: checkcast [La/OB;
      // 54: putfield a/cJ.p [La/OB;
      // 57: goto 64
      // 5a: ldc2_w -8138125700068195299
      // 5d: lload 2
      // 5e: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: getfield a/cJ.p [La/OB;
      // 68: aload 0
      // 69: dup
      // 6a: getfield a/cJ.F I
      // 6d: dup_x1
      // 6e: bipush 1
      // 6f: iadd
      // 70: putfield a/cJ.F I
      // 73: aload 4
      // 75: aastore
      // 76: return
      // try (21 -> 29): 30 java/lang/IllegalArgumentException
      // try (24 -> 44): 45 java/lang/IllegalArgumentException
   }

   private void r(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 3
      // 015: dup
      // 016: bipush 0
      // 017: aaload
      // 018: checkcast java/lang/Integer
      // 01b: invokevirtual java/lang/Integer.intValue ()I
      // 01e: istore 4
      // 020: pop
      // 021: iload 4
      // 023: i2l
      // 024: bipush 48
      // 026: lshl
      // 027: iload 3
      // 028: i2l
      // 029: bipush 32
      // 02b: lshl
      // 02c: bipush 16
      // 02e: lushr
      // 02f: lor
      // 030: iload 2
      // 031: i2l
      // 032: bipush 48
      // 034: lshl
      // 035: bipush 48
      // 037: lushr
      // 038: lor
      // 039: getstatic a/cJ.a J
      // 03c: lxor
      // 03d: lstore 5
      // 03f: lload 5
      // 041: dup2
      // 042: ldc2_w 35868941724286
      // 045: lxor
      // 046: lstore 7
      // 048: pop2
      // 049: ldc2_w -4264650865102366191
      // 04c: lload 5
      // 04e: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: bipush 0
      // 054: istore 10
      // 056: astore 9
      // 058: iload 10
      // 05a: aload 0
      // 05b: getfield a/cJ.F I
      // 05e: if_icmpge 108
      // 061: aload 9
      // 063: ifnonnull 11f
      // 066: aload 0
      // 067: getfield a/cJ.p [La/OB;
      // 06a: iload 10
      // 06c: aaload
      // 06d: astore 11
      // 06f: aload 9
      // 071: iload 3
      // 072: iflt 105
      // 075: ifnonnull 103
      // 078: aload 0
      // 079: getfield a/cJ.p [La/OB;
      // 07c: iload 10
      // 07e: aconst_null
      // 07f: aastore
      // 080: aload 11
      // 082: ifnull 100
      // 085: goto 093
      // 088: ldc2_w -4265039578391703587
      // 08b: lload 5
      // 08d: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aload 11
      // 095: aload 9
      // 097: ifnonnull 0d4
      // 09a: goto 0a8
      // 09d: ldc2_w -4265039578391703587
      // 0a0: lload 5
      // 0a2: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: ldc2_w -4265246105645056025
      // 0ab: lload 5
      // 0ad: invokedynamic ö (Ljava/lang/Object;JJ)La/cJ; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: aload 0
      // 0b3: if_acmpne 100
      // 0b6: goto 0c4
      // 0b9: ldc2_w -4265039578391703587
      // 0bc: lload 5
      // 0be: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: aload 11
      // 0c6: goto 0d4
      // 0c9: ldc2_w -4265039578391703587
      // 0cc: lload 5
      // 0ce: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: ldc2_w -4265405643657129840
      // 0d7: lload 5
      // 0d9: invokedynamic ö (Ljava/lang/Object;JJ)La/C0; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: aload 0
      // 0df: getfield a/cJ.S La/f;
      // 0e2: lload 7
      // 0e4: bipush 2
      // 0e5: anewarray 4
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 1
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: bipush 0
      // 0f4: swap
      // 0f5: aastore
      // 0f6: ldc2_w -4265088164606803602
      // 0f9: lload 5
      // 0fb: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: iinc 10 1
      // 103: aload 9
      // 105: ifnull 058
      // 108: aload 0
      // 109: iload 4
      // 10b: iflt 067
      // 10e: sipush 29546
      // 111: ldc2_w 3026382548575336084
      // 114: lload 5
      // 116: lxor
      // 117: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: putfield a/cJ.F I
      // 11f: return
      // try (64 -> 75): 76 java/lang/IllegalArgumentException
      // try (68 -> 83): 84 java/lang/IllegalArgumentException
      // try (80 -> 93): 94 java/lang/IllegalArgumentException
      // try (88 -> 99): 100 java/lang/IllegalArgumentException
   }

   public @Nullable f m() {
      return this.S;
   }

   public void M(@Nullable f var1) {
      this.S = var1;
   }

   public boolean y() {
      long var1 = a ^ 101263234399015L;
      String var3 = c<"Ã">(-5132735969026660859L, var1);

      try {
         if (var3 != null) {
            return (boolean)this.h;
         }

         if (this.h > 0) {
            return true;
         }
      } catch (IllegalArgumentException var4) {
         throw c<"Ã">(var4, -5126300961833061431L, var1);
      }

      return false;
   }

   public boolean u() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cJ.a J
      // 03: ldc2_w 62669552534749
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 522064832237410815
      // 0b: lload 1
      // 0c: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getfield a/cJ.k La/OB;
      // 16: ldc2_w 513631140571346299
      // 19: lload 1
      // 1a: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: aload 3
      // 20: ifnonnull 55
      // 23: ifne 47
      // 26: goto 33
      // 29: ldc2_w 513934314359344179
      // 2c: lload 1
      // 2d: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: getfield a/cJ.n La/OB;
      // 37: ifnull 58
      // 3a: goto 47
      // 3d: ldc2_w 513934314359344179
      // 40: lload 1
      // 41: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: bipush 1
      // 48: goto 55
      // 4b: ldc2_w 513934314359344179
      // 4e: lload 1
      // 4f: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: goto 59
      // 58: bipush 0
      // 59: ireturn
      // try (8 -> 16): 17 java/lang/IllegalArgumentException
      // try (15 -> 24): 25 java/lang/IllegalArgumentException
      // try (21 -> 30): 31 java/lang/IllegalArgumentException
   }

   public long z() {
      return this.b;
   }

   public long G() {
      return this.u;
   }

   public long s() {
      return this.O;
   }

   void F(Object[] var1) {
      this.u++;
      this.b++;
   }

   void J(Object[] var1) {
      this.b++;
   }

   void S(Object[] var1) {
      this.O++;
   }

   void i(Object[] var1) {
      this.B.add((OB)var1[0]);
   }

   void E(Object[] var1) {
      this.B.remove(var1[0]);
   }

   void j(Object[] var1) {
      int var2 = (Integer)var1[1];
      int var4 = (Integer)var1[0];
      int var5 = (Integer)var1[3];
      OB var3 = (OB)var1[2];
      long var6 = ((long)var4 << 32 | (long)var2 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      C0 var8 = c<"ö">(var3, 7929566771823671893L, var6);

      try {
         if (c<"k">(var8, 7930043203893702092L, var6)) {
            return;
         }
      } catch (IllegalArgumentException var9) {
         throw c<"Ã">(var9, 7929378535388456216L, var6);
      }

      try {
         c<"ã">(var8, (boolean)b<"k">(3090, 7405607133231375149L ^ var6), 7930043203893702092L, var6);
         if (var4 < 0) {
            return;
         }

         if (this.h == this.P.length) {
            this.P = Arrays.copyOf(this.P, 2 * this.h);
         }
      } catch (IllegalArgumentException var10) {
         throw c<"Ã">(var10, 7929378535388456216L, var6);
      }

      this.P[this.h++] = var3;
   }

   void t(Object[] param1) {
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
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/OB
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/cJ.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w -2004475086909146385
      // 1d: lload 2
      // 1e: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: aload 4
      // 27: aload 5
      // 29: ifnonnull 9f
      // 2c: ldc2_w -2002292361316300451
      // 2f: lload 2
      // 30: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: ifeq 50
      // 38: goto 45
      // 3b: ldc2_w -2003592500218876125
      // 3e: lload 2
      // 3f: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: return
      // 46: ldc2_w -2003592500218876125
      // 49: lload 2
      // 4a: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 4
      // 52: sipush 3090
      // 55: ldc2_w 7405607237963770134
      // 58: lload 2
      // 59: lxor
      // 5a: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ldc2_w -2002292361316300451
      // 62: lload 2
      // 63: invokedynamic ã (Ljava/lang/Object;ZJJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: aload 4
      // 6a: aload 0
      // 6b: getfield a/cJ.R La/OB;
      // 6e: lload 2
      // 6f: lconst_0
      // 70: lcmp
      // 71: ifle d3
      // 74: ldc2_w -2004995385196488162
      // 77: lload 2
      // 78: invokedynamic ã (Ljava/lang/Object;La/OB;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: aload 4
      // 7f: aconst_null
      // 80: ldc2_w -2002618920659165241
      // 83: lload 2
      // 84: invokedynamic ã (Ljava/lang/Object;La/OB;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: aload 0
      // 8a: aload 5
      // 8c: ifnonnull ce
      // 8f: getfield a/cJ.R La/OB;
      // 92: goto 9f
      // 95: ldc2_w -2003592500218876125
      // 98: lload 2
      // 99: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: ifnonnull c0
      // a2: aload 0
      // a3: aload 4
      // a5: lconst_0
      // a6: lload 2
      // a7: lcmp
      // a8: ifge df
      // ab: putfield a/cJ.n La/OB;
      // ae: aload 5
      // b0: ifnull dc
      // b3: goto c0
      // b6: ldc2_w -2003592500218876125
      // b9: lload 2
      // ba: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: aload 0
      // c1: goto ce
      // c4: ldc2_w -2003592500218876125
      // c7: lload 2
      // c8: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: athrow
      // ce: getfield a/cJ.R La/OB;
      // d1: aload 4
      // d3: ldc2_w -2002618920659165241
      // d6: lload 2
      // d7: invokedynamic ã (Ljava/lang/Object;La/OB;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: aload 0
      // dd: aload 4
      // df: putfield a/cJ.R La/OB;
      // e2: return
      // try (21 -> 28): 29 java/lang/IllegalArgumentException
      // try (24 -> 34): 34 java/lang/IllegalArgumentException
      // try (38 -> 66): 67 java/lang/IllegalArgumentException
      // try (71 -> 81): 82 java/lang/IllegalArgumentException
      // try (72 -> 87): 88 java/lang/IllegalArgumentException
   }

   void m(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/OB
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/cJ.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w -935084020482970172
      // 01d: lload 2
      // 01e: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: astore 5
      // 025: aload 4
      // 027: aload 5
      // 029: ifnonnull 073
      // 02c: ldc2_w -928538418800189834
      // 02f: lload 2
      // 030: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: ifne 050
      // 038: goto 045
      // 03b: ldc2_w -929278973394929656
      // 03e: lload 2
      // 03f: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: return
      // 046: ldc2_w -929278973394929656
      // 049: lload 2
      // 04a: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: aload 4
      // 052: lload 2
      // 053: lconst_0
      // 054: lcmp
      // 055: iflt 066
      // 058: aload 5
      // 05a: ifnonnull 0b7
      // 05d: ldc2_w -934613612623835851
      // 060: lload 2
      // 061: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: goto 073
      // 069: ldc2_w -929278973394929656
      // 06c: lload 2
      // 06d: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: ifnonnull 09f
      // 076: aload 0
      // 077: aload 4
      // 079: ldc2_w -928302011001255700
      // 07c: lload 2
      // 07d: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: putfield a/cJ.n La/OB;
      // 085: lload 2
      // 086: ldc2_w 2855523582405778467
      // 089: lcmp
      // 08a: ifge 0cb
      // 08d: aload 5
      // 08f: ifnull 0cb
      // 092: goto 09f
      // 095: ldc2_w -929278973394929656
      // 098: lload 2
      // 099: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aload 4
      // 0a1: ldc2_w -934613612623835851
      // 0a4: lload 2
      // 0a5: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: goto 0b7
      // 0ad: ldc2_w -929278973394929656
      // 0b0: lload 2
      // 0b1: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 4
      // 0b9: ldc2_w -928302011001255700
      // 0bc: lload 2
      // 0bd: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w -928302011001255700
      // 0c5: lload 2
      // 0c6: invokedynamic ã (Ljava/lang/Object;La/OB;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: aload 4
      // 0cd: ldc2_w -8041911836262162509
      // 0d0: lload 2
      // 0d1: lcmp
      // 0d2: ifgt 0e9
      // 0d5: aload 5
      // 0d7: ifnonnull 13a
      // 0da: ldc2_w -928302011001255700
      // 0dd: lload 2
      // 0de: lconst_0
      // 0df: lload 2
      // 0e0: lcmp
      // 0e1: ifgt 128
      // 0e4: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ifnonnull 122
      // 0ec: goto 0f9
      // 0ef: ldc2_w -929278973394929656
      // 0f2: lload 2
      // 0f3: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 0
      // 0fa: aload 4
      // 0fc: ldc2_w -934613612623835851
      // 0ff: lload 2
      // 100: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: putfield a/cJ.R La/OB;
      // 108: ldc2_w -3859840172938889447
      // 10b: lload 2
      // 10c: lcmp
      // 10d: ifgt 17e
      // 110: aload 5
      // 112: ifnull 14e
      // 115: goto 122
      // 118: ldc2_w -929278973394929656
      // 11b: lload 2
      // 11c: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: aload 4
      // 124: ldc2_w -928302011001255700
      // 127: lload 2
      // 128: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: goto 13a
      // 130: ldc2_w -929278973394929656
      // 133: lload 2
      // 134: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 4
      // 13c: ldc2_w -934613612623835851
      // 13f: lload 2
      // 140: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w -934613612623835851
      // 148: lload 2
      // 149: invokedynamic ã (Ljava/lang/Object;La/OB;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 4
      // 150: aconst_null
      // 151: ldc2_w -934613612623835851
      // 154: lload 2
      // 155: invokedynamic ã (Ljava/lang/Object;La/OB;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: aload 4
      // 15c: aconst_null
      // 15d: ldc2_w -928302011001255700
      // 160: lload 2
      // 161: invokedynamic ã (Ljava/lang/Object;La/OB;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: aload 4
      // 168: sipush 29546
      // 16b: ldc2_w 3026381905620828481
      // 16e: lload 2
      // 16f: lxor
      // 170: invokedynamic k (IJ)I bsm=a/cJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: ldc2_w -928538418800189834
      // 178: lload 2
      // 179: invokedynamic ã (Ljava/lang/Object;ZJJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: return
      // try (21 -> 28): 29 java/lang/IllegalArgumentException
      // try (24 -> 34): 34 java/lang/IllegalArgumentException
      // try (38 -> 48): 49 java/lang/IllegalArgumentException
      // try (53 -> 66): 67 java/lang/IllegalArgumentException
      // try (54 -> 75): 76 java/lang/IllegalArgumentException
      // try (87 -> 102): 103 java/lang/IllegalArgumentException
      // try (94 -> 119): 120 java/lang/IllegalArgumentException
      // try (107 -> 128): 129 java/lang/IllegalArgumentException
   }

   private void H(Object[] param1) {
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
      // 004: checkcast a/OB
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/cJ.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 110419935319161
      // 01f: lxor
      // 020: dup2
      // 021: bipush 32
      // 023: lushr
      // 024: l2i
      // 025: istore 5
      // 027: dup2
      // 028: bipush 32
      // 02a: lshl
      // 02b: bipush 48
      // 02d: lushr
      // 02e: l2i
      // 02f: istore 6
      // 031: dup2
      // 032: bipush 48
      // 034: lshl
      // 035: bipush 48
      // 037: lushr
      // 038: l2i
      // 039: istore 7
      // 03b: pop2
      // 03c: dup2
      // 03d: ldc2_w 25071784173031
      // 040: lxor
      // 041: lstore 8
      // 043: dup2
      // 044: ldc2_w 91188106019825
      // 047: lxor
      // 048: lstore 10
      // 04a: pop2
      // 04b: ldc2_w -460041172505991332
      // 04e: lload 2
      // 04f: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: astore 12
      // 056: aload 4
      // 058: ldc2_w -467445870268912163
      // 05b: lload 2
      // 05c: invokedynamic ö (Ljava/lang/Object;JJ)La/C0; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: lload 8
      // 063: bipush 1
      // 064: anewarray 4
      // 067: dup_x2
      // 068: dup_x2
      // 069: pop
      // 06a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06d: bipush 0
      // 06e: swap
      // 06f: aastore
      // 070: ldc2_w -468136956148575107
      // 073: lload 2
      // 074: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: aload 12
      // 07b: ifnonnull 0d1
      // 07e: ifeq 0d0
      // 081: goto 08e
      // 084: ldc2_w -467537330425548144
      // 087: lload 2
      // 088: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: iload 5
      // 091: iload 6
      // 093: i2s
      // 094: aload 4
      // 096: iload 7
      // 098: i2c
      // 099: bipush 4
      // 09a: anewarray 4
      // 09d: dup_x1
      // 09e: swap
      // 09f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a2: bipush 3
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: bipush 2
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0af: bipush 1
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b7: bipush 0
      // 0b8: swap
      // 0b9: aastore
      // 0ba: ldc2_w -467237607477872864
      // 0bd: lload 2
      // 0be: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: goto 0d0
      // 0c6: ldc2_w -467537330425548144
      // 0c9: lload 2
      // 0ca: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: bipush 0
      // 0d1: istore 13
      // 0d3: iload 13
      // 0d5: aload 4
      // 0d7: ldc2_w -467916523381525970
      // 0da: lload 2
      // 0db: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: if_icmpge 12e
      // 0e3: aload 0
      // 0e4: aload 4
      // 0e6: iload 13
      // 0e8: ldc2_w -459507279805805044
      // 0eb: lload 2
      // 0ec: invokedynamic ö (Ljava/lang/Object;IJJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 12
      // 0f3: ifnonnull 1c0
      // 0f6: lload 10
      // 0f8: bipush 2
      // 0f9: anewarray 4
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 102: bipush 1
      // 103: swap
      // 104: aastore
      // 105: dup_x1
      // 106: swap
      // 107: bipush 0
      // 108: swap
      // 109: aastore
      // 10a: ldc2_w -460182208689331336
      // 10d: lload 2
      // 10e: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: aload 12
      // 115: iinc 13 1
      // 118: ifnull 0d3
      // 11b: lload 2
      // 11c: lconst_1
      // 11d: lcmp
      // 11e: ifle 0e3
      // 121: goto 12e
      // 124: ldc2_w -467537330425548144
      // 127: lload 2
      // 128: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: bipush 0
      // 12f: istore 13
      // 131: iload 13
      // 133: aload 4
      // 135: ldc2_w -468005844457112315
      // 138: lload 2
      // 139: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: if_icmpge 192
      // 141: aload 12
      // 143: lconst_1
      // 144: lload 2
      // 145: lcmp
      // 146: ifgt 17c
      // 149: ifnonnull 195
      // 14c: aload 0
      // 14d: aload 4
      // 14f: iload 13
      // 151: ldc2_w -460262953832805874
      // 154: lload 2
      // 155: invokedynamic ö (Ljava/lang/Object;IJJ)La/IA; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: lload 10
      // 15c: bipush 2
      // 15d: anewarray 4
      // 160: dup_x2
      // 161: dup_x2
      // 162: pop
      // 163: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 166: bipush 1
      // 167: swap
      // 168: aastore
      // 169: dup_x1
      // 16a: swap
      // 16b: bipush 0
      // 16c: swap
      // 16d: aastore
      // 16e: ldc2_w -460182208689331336
      // 171: lload 2
      // 172: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: aload 12
      // 179: iinc 13 1
      // 17c: ifnull 131
      // 17f: lconst_0
      // 180: lload 2
      // 181: lcmp
      // 182: ifge 141
      // 185: goto 192
      // 188: ldc2_w -467537330425548144
      // 18b: lload 2
      // 18c: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: bipush 0
      // 193: istore 13
      // 195: iload 13
      // 197: aload 4
      // 199: ldc2_w -459522904279825573
      // 19c: lload 2
      // 19d: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: if_icmpge 1e5
      // 1a5: aload 0
      // 1a6: aload 4
      // 1a8: iload 13
      // 1aa: ldc2_w -468216081157745038
      // 1ad: lload 2
      // 1ae: invokedynamic ö (Ljava/lang/Object;IJJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: goto 1c0
      // 1b6: ldc2_w -467537330425548144
      // 1b9: lload 2
      // 1ba: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: athrow
      // 1c0: lload 10
      // 1c2: bipush 2
      // 1c3: anewarray 4
      // 1c6: dup_x2
      // 1c7: dup_x2
      // 1c8: pop
      // 1c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cc: bipush 1
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x1
      // 1d0: swap
      // 1d1: bipush 0
      // 1d2: swap
      // 1d3: aastore
      // 1d4: ldc2_w -460182208689331336
      // 1d7: lload 2
      // 1d8: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: aload 12
      // 1df: iinc 13 1
      // 1e2: ifnull 195
      // 1e5: lconst_0
      // 1e6: lload 2
      // 1e7: lcmp
      // 1e8: ifge 195
      // 1eb: return
      // try (54 -> 74): 75 java/lang/IllegalArgumentException
      // try (73 -> 114): 115 java/lang/IllegalArgumentException
      // try (127 -> 156): 161 java/lang/IllegalArgumentException
      // try (173 -> 206): 211 java/lang/IllegalArgumentException
      // try (217 -> 229): 230 java/lang/IllegalArgumentException
   }

   private static boolean o(Object[] param0) {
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
      // 04: checkcast a/OB
      // 07: astore 1
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/cJ.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w 6976800501112077843
      // 1c: lload 2
      // 1d: invokedynamic Ã (JJ)Ljava/lang/String; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 1
      // 23: astore 5
      // 25: astore 4
      // 27: aload 5
      // 29: ldc2_w 6973794072818056590
      // 2c: lload 2
      // 2d: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ifne ed
      // 35: aload 5
      // 37: ldc2_w -278296184975629803
      // 3a: lload 2
      // 3b: lcmp
      // 3c: ifge 4d
      // 3f: aload 4
      // 41: ifnonnull 75
      // 44: ldc2_w 6977124535050963999
      // 47: lload 2
      // 48: invokedynamic ö (Ljava/lang/Object;JJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: ifnull ed
      // 50: goto 5d
      // 53: ldc2_w 6975496021806984159
      // 56: lload 2
      // 57: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 5
      // 5f: ldc2_w 6977124535050963999
      // 62: lload 2
      // 63: invokedynamic ö (Ljava/lang/Object;JJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: goto 75
      // 6b: ldc2_w 6975496021806984159
      // 6e: lload 2
      // 6f: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: astore 6
      // 77: aload 6
      // 79: lload 2
      // 7a: lconst_1
      // 7b: lcmp
      // 7c: ifle ab
      // 7f: aload 4
      // 81: ifnonnull ab
      // 84: ldc2_w 6975201611025224343
      // 87: lload 2
      // 88: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ifne a9
      // 90: goto 9d
      // 93: ldc2_w 6975496021806984159
      // 96: lload 2
      // 97: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: bipush 0
      // 9e: ireturn
      // 9f: ldc2_w 6975496021806984159
      // a2: lload 2
      // a3: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: aload 6
      // ab: aload 4
      // ad: ifnonnull e6
      // b0: ldc2_w 6974477290619407777
      // b3: lconst_0
      // b4: lload 2
      // b5: lcmp
      // b6: ifge e0
      // b9: lload 2
      // ba: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: ifeq db
      // c2: goto cf
      // c5: ldc2_w 6975496021806984159
      // c8: lload 2
      // c9: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: athrow
      // cf: bipush 1
      // d0: ireturn
      // d1: ldc2_w 6975496021806984159
      // d4: lload 2
      // d5: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: athrow
      // db: aload 5
      // dd: ldc2_w 6977124535050963999
      // e0: lload 2
      // e1: invokedynamic ö (Ljava/lang/Object;JJ)La/OB; bsm=a/cJ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e6: astore 5
      // e8: aload 4
      // ea: ifnull 27
      // ed: lconst_0
      // ee: lload 2
      // ef: lcmp
      // f0: ifge 50
      // f3: bipush 0
      // f4: ireturn
      // try (28 -> 39): 40 java/lang/IllegalArgumentException
      // try (35 -> 48): 49 java/lang/IllegalArgumentException
      // try (54 -> 65): 66 java/lang/IllegalArgumentException
      // try (61 -> 72): 72 java/lang/IllegalArgumentException
      // try (77 -> 87): 88 java/lang/IllegalArgumentException
      // try (79 -> 94): 94 java/lang/IllegalArgumentException
   }

   public static void L(int var0) {
      d = var0;
   }

   public static int k() {
      return d;
   }

   public static int R() {
      int var0 = k();
      return var0 == 0 ? 51 : 0;
   }

   static {
      long var25 = a ^ 53880280866966L;
      a();
      c<"Ã">(0, -6670245348822798584L, var25);
      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var25 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var23 = new String[2];
      int var21 = 0;
      String var20 = "iV\\w¶C\u00854\býÇ\t\u001eº³=Õ\u001fÃ2Ì.7/$îÎ\u0001¦hê]\u008eÀ³¿qú¼>(ì\u000fç\u001aÒqà\u001b^\u008aÞ\u009ajsèãg\u0091\u00ad\u001e\u0010p%\u009e/)\u0000\bòbyÅxë®h\u008cMj©";
      int var22 = "iV\\w¶C\u00854\býÇ\t\u001eº³=Õ\u001fÃ2Ì.7/$îÎ\u0001¦hê]\u008eÀ³¿qú¼>(ì\u000fç\u001aÒqà\u001b^\u008aÞ\u009ajsèãg\u0091\u00ad\u001e\u0010p%\u009e/)\u0000\bòbyÅxë®h\u008cMj©"
         .length();
      char var19 = '(';
      int var18 = -1;

      while (true) {
         byte[] var24 = var16.doFinal(var20.substring(++var18, var18 + var19).getBytes("ISO-8859-1"));
         String var37 = a(var24).intern();
         int var10001 = -1;
         var23[var21++] = var37;
         if ((var18 += var19) >= var22) {
            c = var23;
            e = new ConcurrentHashMap();
            l = new HashMap(13);
            Cipher var5;
            var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var25 << var6 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var11 = new long[7];
            int var8 = 0;
            String var9 = "tÊ\u0086xhW/Ît\u0081$\u00adº+bÓ\u0017j\u0090»Ú\u008d;Å$àÅ^7\u008eÀâ%Ôt Òþ(¶";
            int var10 = "tÊ\u0086xhW/Ît\u0081$\u00adº+bÓ\u0017j\u0090»Ú\u008d;Å$àÅ^7\u008eÀâ%Ôt Òþ(¶".length();
            byte var7 = 0;

            label42:
            while (true) {
               var10001 = var7;
               var7 += 8;
               byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
               long[] var30 = var11;
               var10001 = var8++;
               long var40 = (var12[0] & 255L) << 56
                  | (var12[1] & 255L) << 48
                  | (var12[2] & 255L) << 40
                  | (var12[3] & 255L) << 32
                  | (var12[4] & 255L) << 24
                  | (var12[5] & 255L) << 16
                  | (var12[6] & 255L) << 8
                  | var12[7] & 255L;
               byte var45 = -1;

               while (true) {
                  long var13 = var40;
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
                  long var48 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  switch (var45) {
                     case 0:
                        var30[var10001] = var48;
                        if (var7 >= var10) {
                           i = var11;
                           j = new ConcurrentHashMap();
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long var2 = 2889673655471889872L;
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
                           long var43 = (var4[0] & 255L) << 56
                              | (var4[1] & 255L) << 48
                              | (var4[2] & 255L) << 40
                              | (var4[3] & 255L) << 32
                              | (var4[4] & 255L) << 24
                              | (var4[5] & 255L) << 16
                              | (var4[6] & 255L) << 8
                              | var4[7] & 255L;
                           byte var36 = -1;
                           m = var43;
                           return;
                        }
                        break;
                     default:
                        var30[var10001] = var48;
                        if (var7 < var10) {
                           continue label42;
                        }

                        var9 = "dõ\u00adÓ\r\\³xGÀYñ²\u009b5ø";
                        var10 = "dõ\u00adÓ\r\\³xGÀYñ²\u009b5ø".length();
                        var7 = 0;
                  }

                  byte var35 = var7;
                  var7 += 8;
                  var12 = var9.substring(var35, var7).getBytes("ISO-8859-1");
                  var30 = var11;
                  var10001 = var8++;
                  var40 = (var12[0] & 255L) << 56
                     | (var12[1] & 255L) << 48
                     | (var12[2] & 255L) << 40
                     | (var12[3] & 255L) << 32
                     | (var12[4] & 255L) << 24
                     | (var12[5] & 255L) << 16
                     | (var12[6] & 255L) << 8
                     | var12[7] & 255L;
                  var45 = 0;
               }
            }
         }

         var19 = var20.charAt(var18);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28604;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])g.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/cJ", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/cJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 313;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = j.get(var14);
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
      long var5 = i[var3];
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
      Object[] var9 = (Object[])l.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            l.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/cJ", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = j.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/cJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      }

      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 53;
         case 1 -> 56;
         case 2 -> 6;
         case 3 -> 57;
         case 4 -> 24;
         case 5 -> 20;
         case 6 -> 0;
         case 7 -> 38;
         case 8 -> 22;
         case 9 -> 9;
         case 10 -> 13;
         case 11 -> 63;
         case 12 -> 3;
         case 13 -> 35;
         case 14 -> 28;
         case 15 -> 51;
         case 16 -> 61;
         case 17 -> 1;
         case 18 -> 36;
         case 19 -> 27;
         case 20 -> 29;
         case 21 -> 45;
         case 22 -> 46;
         case 23 -> 11;
         case 24 -> 15;
         case 25 -> 26;
         case 26 -> 2;
         case 27 -> 52;
         case 28 -> 58;
         case 29 -> 8;
         case 30 -> 40;
         case 31 -> 39;
         case 32 -> 49;
         case 33 -> 21;
         case 34 -> 31;
         case 35 -> 47;
         case 36 -> 43;
         case 37 -> 54;
         case 38 -> 5;
         case 39 -> 23;
         case 40 -> 62;
         case 41 -> 10;
         case 42 -> 30;
         case 43 -> 41;
         case 44 -> 37;
         case 45 -> 7;
         case 46 -> 60;
         case 47 -> 16;
         case 48 -> 4;
         case 49 -> 44;
         case 50 -> 34;
         case 51 -> 42;
         case 52 -> 14;
         case 53 -> 25;
         case 54 -> 32;
         case 55 -> 50;
         case 56 -> 19;
         case 57 -> 55;
         case 58 -> 59;
         case 59 -> 12;
         case 60 -> 17;
         case 61 -> 18;
         case 62 -> 48;
         default -> 33;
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

      q[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      o[0] = "e\"QS";
      o[1] = boolean.class;
      q[1] = "java/lang/Boolean";
      o[2] = "pi//";
      o[3] = "\u0003wM6DK\bx\\y#K\u0005s\\6\u0006f\u001bqN:\u000fI\u001dSC4\u000fW\u001d\u007fT9";
      o[4] = " -\u0001T";
      o[5] = "t\u0019\u001598W\u007f\u0016\u0004vEOl\u0011\r?";
      o[6] = "4LX{";
      o[7] = void.class;
      q[7] = "java/lang/Void";
      o[8] = "g\u001f.X";
      o[9] = long.class;
      q[9] = "java/lang/Long";
      o[10] = "\u001f\u0011\f2h j1\u0007=yo\u000b?\f6}5\u007f";
      o[11] = "#\bkN\r\u000eV(`A\u001cA7&kJ\u0018\u001bC";
      o[12] = "5T\bS#";
      o[13] = float.class;
      q[13] = "java/lang/Float";
      o[14] = int.class;
      q[14] = "java/lang/Integer";
      o[15] = "\t \u001b?K1|\u0000\u00100Z~\u001d\u000e\u001b;^$i";
      o[16] = "X#\u0006xbp-\u0003\rws?L\r\u0006|we8";
      o[17] = "\u001a&\b\u0010";
      o[18] = "\u0014/%\f\u0016";
      o[19] = "\r7R.l!x\u0017Y!}n\u0019\u0019R*y4m";
      o[20] = "](H$\u001e\u0018(\bC+\u000fWI\u0006H \u000b\r=";
      o[21] = "\u0016^\u000bUd1c~\u0000Zu~\u0002p\u000bQq$v";
      o[22] = "g\u0014<@F6\u001247OWys:<DS#\u0007";
      o[23] = "\u0004\u0011)\u001d\u00019q1\"\u0012\u0010v\u0010?)\u0019\u0014,d";
      o[24] = "=\u000bV\u000f\u001e]H+]\u0000\u000f\u0012)%V\u000b\u000bH]";
      o[25] = ";>0$o8N\u001e;+~w/\u00100 z-[";
      o[26] = "9\u0001\u0002L!tL!\tC0;-/\u0002H4aY";
      o[27] = "N\u0006wK";
      o[28] = " m\u00175\\vUM\u001c:M94C\u00171Ic@";
      o[29] = "\u0017K0{\u0014>\u001cD!4u0\u0017O%n";
      o[30] = "KB+\u0019\u0006a\u0016\u0001i\"\b\u0018\u0011\n:C\u0013yI\u0000)\u001bt";
      o[31] = "\"a\u0019e\"A\u007f\"[^\u00028}fX1kF<q\u000e1P";
      o[32] = "`n\f?&H=-N\u0004\f12'HuoId.\u0013fT";
      o[33] = "o\"\"\u001fsk2a`$a\u00120%cK:lq25K\u0001";
      o[34] = "3fFsS\u0018n%\u0004Hbala\u0007'\u001a\u001f-vQ'!";
      o[35] = " e\u0019OP\u001e}&[t^gy$\u0001\u001aY\b:,\u0015\u001d\"[=#\bO\\\u001a*u\bt";
      o[36] = "\u0004\\Z\u0014>9Y\u001f\u0018/\u0002@\u0004\\Z\u0014>9Y\u001f\u0018";
      o[37] = "o\u0011YUE\u00072R\u001bnj~<\u000e^R^@=\fD\u000b7";
      o[38] = "dt\u001e)\u000f\u0018kkZ.>\"p\u000b[%Q\u001ehj\u0003/BF\u000f";
      o[39] = "V\u0011\u000fY\u0012_\u0015\u0019\u001b^itl@UQ\nB\u0003D\u0011E\u000b0PWVXRN\u0011@\u0000Xi";
      o[40] = "\u0005\rbz<<XN A\bE_Es )$\u0007O`x";
      o[41] = "B\u0007\u000b&6wN\u0013\u0018=RJ~FG53q\u001f\u001eM&k";
      o[42] = "\r\u000bW\u0002\u0016UN\u0003C\u0005m]7QLPV\u0003W_M\r\u0006:\u000e\u0002^\r\n[V\bMUm";
      o[43] = "v\u000eV6\u0001\u0003w\fLoh`\u000fh\u001e:RL}\u0010H3\t_F";
      o[44] = "H\u0002T\u0003=O\u0015A\u00168 6\u001b\u001dS\u0004&\b\u001a\u001fI]O";
      o[45] = "\r3s1oIN;g6\u0014D7ihc/\u001fWgi>\u007f&\u000bu*0/XJb|0\u0014";
      o[46] = "s]o\u0000O\u000b\u007fI|\u001b+\nOGo@\u0010S/In\u001d@js[-\u0013\u0010\u00142L{\u0013+";
      o[47] = "\f\u00190S\u0013K\u001e]vQq~n\u0014z\u0005\u0000\u0001\u0016Bs^\u0013:UD,M\u0013G^[(@q\u000b^\u001f;\u0004\t]WD(?";
      o[48] = "+\u0003nx\tlv@,C\t\u0015t\u0002m?\u001ftx\u0016~${";
      o[49] = "F&XnX\u0004\u001be\u001aUG}\u001cnI4M\u001cDdZl*";
      o[50] = "vcx$\\h+ :\u001fk\u0011,+i~Ipt!z&.";
      o[51] = ",Q\tz\u001feq\u0012KA*\u001cu\u0010\u0011/\u0016s6\u0018\u0005(m";
      o[52] = "C\u001aH\u0018\u0013cB\u0018RAz,sE\u0000K\u001b:\u0012\u001d\nXC]";
      o[53] = "jzX\u0012\u0010tfnK\ttUV`XRO,6nY\u000f\u001f\u0015j|\u001a\u0001Ok+kL\u0001t";
      o[54] = "~<{v|\u007f=4oq\u0007yD>yu`h zle}\u0010~`p\u007f\u007ft:u`b\u0007";
      o[55] = "UHRU$@\u0016@FR_Jo\u0012I\u0007d\u0016\u000f\u001cHZ4/S\u000e\u000bTdQ\u0012\u0019]T_";
      o[56] = "\u0002Q5\u0017.$_\u0012w,\u0007]\b\u0014-O.2\fP9N\\";
      o[57] = "\u001f\u0010w\u007fv>\u001e\u0012m&\u001f]sv?s%q\u0014\u000eiz~b/";
      o[58] = "\u0017>\u0002{sAJ}@@{8EwF1:@\u0013~\u001d\"\u0001\tD}\r{y_M&\u001e@0\bN6G8f\u0001\u0015%|q1\u0002\u0005|\u0004'8Y\u0016G@>>WO9\u0001)hWt";
      o[59] = "\u0000b\u0002\u0013qd]!@(s\u001d\n'\u001aKqr\u000ec\u000eJ\u0003";
      o[60] = "\\[p\u00065rE\tw\u001fNE7]f\u0003s?PRyGt\u000e";
      o[61] = "\u0005Dh9U:\u001c\u0016o ./n\u00181z_}\u0016N8!LF_\u0019;1\u0015>\t\u0010`\".z\u0010\u0016n{P;\u0007@n@";
      o[62] = "52|F:\u00049&o]^\u001f\t(|\u0006e\\i&}[5e0{n[9\u0004hq}\u0003^";
      o[63] = "j_#v!\b7\u001caM1q`\u001a;.!\u001ed^//S\u0012pXf?*O3\u001a]";
      o[64] = "\u0016Q\u001e\n8PK\u0012\\1\r)\u001c\u0014\u0006R8F\u0018P\u0012SJ";
      o[65] = "v\u0002\t%~\u0000oP\u000e<\u0005\u0013\u001d^PftGe\bY=g|";
      o[66] = "+W*A$uv\u0014hz\u000f\f+W*A$uv\u0014h";
      o[67] = "T6a~?(\tu#E\u000eQ^sy&?>Z7m'M2N1$74o\rs\u001f";
      o[68] = "&\u0013Xy\tQe\u001bL~rf\u001cIC+I\u0007|GBv\u0019> U\u0001xI@aBWxr";
      o[69] = "KiIPLQ\ba]W7Dq3R\u0002\f\u0007\u0011=S_\\>M/\u0010Q\f@\f8FQ7";
      o[70] = "\r@:ue`XE6e\u000bX3G3efr\bE&}:\u0002";
      o[71] = "z$\t_Z\r'gKdSt(mM\u0015\u0013\f~d\u0016\u0006(";
      o[72] = "Yvc\u007fyI\u00045!D{0Xr!\u007f2PVs|/\u000b\t\u000b`|#jQ\u0001s$D";
      o[73] = "Mz{${-\u000ero#\u0000\u0002w `v;{\u0017.a+kBK<\"%;<\n+t%\u0000";
      o[74] = "*L&/\r\u000fiD2(v\u001b\u0010\u0016=}MYp\u0018< \u001d`)E/ \u0011\u0001qO<xv";
      o[75] = "8p'?WN=pg5,U\u0003&?9^P~- =S2";
      o[76] = "\u0004\u000f%F\u0012\u001cG\u00071Ai\u0002>U>\u0014RJ^[?I\u0002s\u0002I|GR\rC^*Gi";
      o[77] = "\u0001ot\bKHBg`\u000f0M;5oZ\u000b\u001e[;n\u0007['\ng(\u0017\u000b_\\ns\u00040";
      o[78] = "P.IK*\u001b\rm\u000bp*bZkQ\u0013*\r^/E\u0012X\t^>N\u000b$\u0010\f9Wp";
      o[79] = "5\fq\u0017BOhO3,i65\fq\u0017BOhO3,";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4], false, cJ.class.getClassLoader());
            o[var4] = var5;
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            o[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  o[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(2042714102561679L, 0L);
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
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
            o[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2042714102561679L, 0L);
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
                  o[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(2042714102561679L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 227 && var8 != 217 && var8 != 204) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)o[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 195) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)o[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("a/cJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
