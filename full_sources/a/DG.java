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
import java.util.Collections;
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

public class DG {
   private static final double a = 1.0E-10;
   private static final long b = odd.PQ(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[69];
   private static final String[] g = new String[69];

   public List<pL> D(List<Es> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/DG.b J
      // 03: ldc2_w 73745889947147
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 39963349113344
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 3888405465938135805
      // 14: lload 2
      // 15: invokedynamic û (JJ)[I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: lload 4
      // 1d: aload 1
      // 1e: bipush 2
      // 1f: anewarray 4
      // 22: dup_x1
      // 23: swap
      // 24: bipush 1
      // 25: swap
      // 26: aastore
      // 27: dup_x2
      // 28: dup_x2
      // 29: pop
      // 2a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d: bipush 0
      // 2e: swap
      // 2f: aastore
      // 30: ldc2_w 3886463684163229751
      // 33: lload 2
      // 34: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: astore 7
      // 3b: astore 6
      // 3d: getstatic a/DG.j Z
      // 40: aload 6
      // 42: ifnonnull 7d
      // 45: ifne b9
      // 48: goto 55
      // 4b: ldc2_w 3886380788556135489
      // 4e: lload 2
      // 4f: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 7
      // 57: aload 6
      // 59: ifnonnull bb
      // 5c: goto 69
      // 5f: ldc2_w 3886380788556135489
      // 62: lload 2
      // 63: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: invokeinterface java/util/List.size ()I 1
      // 6e: bipush 3
      // 6f: irem
      // 70: goto 7d
      // 73: ldc2_w 3886380788556135489
      // 76: lload 2
      // 77: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: ifeq b9
      // 80: new java/lang/AssertionError
      // 83: dup
      // 84: aload 7
      // 86: invokeinterface java/util/List.size ()I 1
      // 8b: sipush 2311
      // 8e: ldc2_w 6258484542191530469
      // 91: lload 2
      // 92: lxor
      // 93: invokedynamic l (IJ)Ljava/lang/String; bsm=a/DG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: swap
      // 99: sipush 11899
      // 9c: ldc2_w 1094626215853512344
      // 9f: lload 2
      // a0: lxor
      // a1: invokedynamic l (IJ)Ljava/lang/String; bsm=a/DG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // ab: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // ae: athrow
      // af: ldc2_w 3886380788556135489
      // b2: lload 2
      // b3: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: athrow
      // b9: aload 7
      // bb: areturn
      // try (35 -> 39): 40 a/Pl
      // try (38 -> 47): 48 a/Pl
      // try (44 -> 55): 56 a/Pl
      // try (60 -> 79): 79 a/Pl
   }

   private List o(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/DG.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 26677456694348
      // 017: lxor
      // 018: lstore 5
      // 01a: dup2
      // 01b: ldc2_w 61443139157571
      // 01e: lxor
      // 01f: lstore 7
      // 021: dup2
      // 022: ldc2_w 22246619352250
      // 025: lxor
      // 026: lstore 9
      // 028: dup2
      // 029: ldc2_w 110320574459911
      // 02c: lxor
      // 02d: lstore 11
      // 02f: dup2
      // 030: ldc2_w 78389008967087
      // 033: lxor
      // 034: lstore 13
      // 036: dup2
      // 037: ldc2_w 114614581369740
      // 03a: lxor
      // 03b: lstore 15
      // 03d: dup2
      // 03e: ldc2_w 11432766707625
      // 041: lxor
      // 042: lstore 17
      // 044: dup2
      // 045: ldc2_w 23990242170921
      // 048: lxor
      // 049: lstore 19
      // 04b: dup2
      // 04c: ldc2_w 40887217872775
      // 04f: lxor
      // 050: lstore 21
      // 052: dup2
      // 053: ldc2_w 8543499772678
      // 056: lxor
      // 057: dup2
      // 058: bipush 32
      // 05a: lushr
      // 05b: l2i
      // 05c: istore 23
      // 05e: dup2
      // 05f: bipush 32
      // 061: lshl
      // 062: bipush 48
      // 064: lushr
      // 065: l2i
      // 066: istore 24
      // 068: dup2
      // 069: bipush 48
      // 06b: lshl
      // 06c: bipush 48
      // 06e: lushr
      // 06f: l2i
      // 070: istore 25
      // 072: pop2
      // 073: dup2
      // 074: ldc2_w 111287851792204
      // 077: lxor
      // 078: lstore 26
      // 07a: dup2
      // 07b: ldc2_w 82200697306048
      // 07e: lxor
      // 07f: lstore 28
      // 081: pop2
      // 082: ldc2_w -5468645458251248880
      // 085: lload 2
      // 086: invokedynamic û (JJ)[I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 1
      // 08c: bipush 1
      // 08d: aaload
      // 08e: checkcast java/util/List
      // 091: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 096: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/Es.tp ()Z, (La/Es;)Z ]
      // 09b: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 0a0: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Es.yT ()Ljava/util/List;, (La/Es;)Ljava/util/List; ]
      // 0a5: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 0aa: lload 5
      // 0ac: invokedynamic apply (J)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/sM.B (JLjava/util/List;)Ljava/util/List;, (Ljava/util/List;)Ljava/util/List; ]
      // 0b1: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 0b6: lload 26
      // 0b8: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/DG.lambda$triangulateContours$0 (JLjava/util/List;)Z, (Ljava/util/List;)Z ]
      // 0bd: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 0c2: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 0c7: astore 31
      // 0c9: aload 31
      // 0cb: invokeinterface java/util/List.size ()I 1
      // 0d0: anewarray 216
      // 0d3: astore 32
      // 0d5: astore 30
      // 0d7: bipush 0
      // 0d8: istore 33
      // 0da: iload 33
      // 0dc: aload 31
      // 0de: invokeinterface java/util/List.size ()I 1
      // 0e3: if_icmpge 11e
      // 0e6: aload 32
      // 0e8: iload 33
      // 0ea: aload 31
      // 0ec: iload 33
      // 0ee: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0f3: lload 17
      // 0f5: dup2_x1
      // 0f6: pop2
      // 0f7: checkcast java/util/List
      // 0fa: bipush 2
      // 0fb: anewarray 4
      // 0fe: dup_x1
      // 0ff: swap
      // 100: bipush 1
      // 101: swap
      // 102: aastore
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 109: bipush 0
      // 10a: swap
      // 10b: aastore
      // 10c: ldc2_w -5475587763446260430
      // 10f: lload 2
      // 110: invokedynamic û (Ljava/lang/Object;JJ)[D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: aastore
      // 116: aload 30
      // 118: iinc 33 1
      // 11b: ifnull 0da
      // 11e: lconst_0
      // 11f: lload 2
      // 120: lcmp
      // 121: ifgt 116
      // 124: new java/util/ArrayList
      // 127: dup
      // 128: invokespecial java/util/ArrayList.<init> ()V
      // 12b: astore 33
      // 12d: bipush 0
      // 12e: istore 34
      // 130: iload 34
      // 132: aload 31
      // 134: invokeinterface java/util/List.size ()I 1
      // 139: if_icmpge 2f3
      // 13c: aload 31
      // 13e: iload 34
      // 140: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 145: checkcast java/util/List
      // 148: astore 35
      // 14a: aload 35
      // 14c: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 151: checkcast a/pL
      // 154: astore 36
      // 156: bipush 0
      // 157: istore 37
      // 159: bipush -1
      // 15a: istore 38
      // 15c: ldc2_w Infinity
      // 15f: dstore 39
      // 161: bipush 0
      // 162: istore 41
      // 164: iload 41
      // 166: aload 31
      // 168: invokeinterface java/util/List.size ()I 1
      // 16d: if_icmpge 2d0
      // 170: iload 41
      // 172: aload 30
      // 174: lload 2
      // 175: ldc2_w 4526698842404029275
      // 178: lcmp
      // 179: ifge 181
      // 17c: ifnonnull 2ea
      // 17f: aload 30
      // 181: ifnonnull 1f1
      // 184: goto 191
      // 187: ldc2_w -5475777392913547860
      // 18a: lload 2
      // 18b: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: athrow
      // 191: iload 34
      // 193: if_icmpeq 2c8
      // 196: goto 1a3
      // 199: ldc2_w -5475777392913547860
      // 19c: lload 2
      // 19d: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: aload 32
      // 1a5: lload 2
      // 1a6: lconst_1
      // 1a7: lcmp
      // 1a8: ifle 20a
      // 1ab: aload 30
      // 1ad: ifnonnull 20a
      // 1b0: goto 1bd
      // 1b3: ldc2_w -5475777392913547860
      // 1b6: lload 2
      // 1b7: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: iload 41
      // 1bf: aaload
      // 1c0: lload 28
      // 1c2: aload 36
      // 1c4: bipush 3
      // 1c5: anewarray 4
      // 1c8: dup_x1
      // 1c9: swap
      // 1ca: bipush 2
      // 1cb: swap
      // 1cc: aastore
      // 1cd: dup_x2
      // 1ce: dup_x2
      // 1cf: pop
      // 1d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d3: bipush 1
      // 1d4: swap
      // 1d5: aastore
      // 1d6: dup_x1
      // 1d7: swap
      // 1d8: bipush 0
      // 1d9: swap
      // 1da: aastore
      // 1db: ldc2_w -5474296830644445808
      // 1de: lload 2
      // 1df: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: goto 1f1
      // 1e7: ldc2_w -5475777392913547860
      // 1ea: lload 2
      // 1eb: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: ifeq 2c8
      // 1f4: aload 31
      // 1f6: iload 41
      // 1f8: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1fd: goto 20a
      // 200: ldc2_w -5475777392913547860
      // 203: lload 2
      // 204: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: aload 30
      // 20c: ifnonnull 28b
      // 20f: checkcast java/util/List
      // 212: aload 36
      // 214: lload 11
      // 216: dup2_x2
      // 217: pop2
      // 218: bipush 3
      // 219: anewarray 4
      // 21c: dup_x1
      // 21d: swap
      // 21e: bipush 2
      // 21f: swap
      // 220: aastore
      // 221: dup_x1
      // 222: swap
      // 223: bipush 1
      // 224: swap
      // 225: aastore
      // 226: dup_x2
      // 227: dup_x2
      // 228: pop
      // 229: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22c: bipush 0
      // 22d: swap
      // 22e: aastore
      // 22f: ldc2_w -5468976144472955386
      // 232: lload 2
      // 233: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: ifne 25a
      // 23b: goto 248
      // 23e: ldc2_w -5475777392913547860
      // 241: lload 2
      // 242: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: athrow
      // 248: aload 30
      // 24a: ifnull 2c8
      // 24d: goto 25a
      // 250: ldc2_w -5475777392913547860
      // 253: lload 2
      // 254: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: athrow
      // 25a: iinc 37 1
      // 25d: aload 30
      // 25f: lconst_1
      // 260: lload 2
      // 261: lcmp
      // 262: ifgt 2cd
      // 265: ifnonnull 2cb
      // 268: goto 275
      // 26b: ldc2_w -5475777392913547860
      // 26e: lload 2
      // 26f: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: athrow
      // 275: aload 31
      // 277: iload 41
      // 279: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 27e: goto 28b
      // 281: ldc2_w -5475777392913547860
      // 284: lload 2
      // 285: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: athrow
      // 28b: checkcast java/util/List
      // 28e: lload 21
      // 290: dup2_x1
      // 291: pop2
      // 292: bipush 2
      // 293: anewarray 4
      // 296: dup_x1
      // 297: swap
      // 298: bipush 1
      // 299: swap
      // 29a: aastore
      // 29b: dup_x2
      // 29c: dup_x2
      // 29d: pop
      // 29e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a1: bipush 0
      // 2a2: swap
      // 2a3: aastore
      // 2a4: ldc2_w -5474528816494246008
      // 2a7: lload 2
      // 2a8: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: invokestatic java/lang/Math.abs (D)D
      // 2b0: dstore 42
      // 2b2: lload 2
      // 2b3: lconst_1
      // 2b4: lcmp
      // 2b5: iflt 2c4
      // 2b8: dload 42
      // 2ba: dload 39
      // 2bc: dcmpg
      // 2bd: ifge 2c8
      // 2c0: dload 42
      // 2c2: dstore 39
      // 2c4: iload 41
      // 2c6: istore 38
      // 2c8: iinc 41 1
      // 2cb: aload 30
      // 2cd: ifnull 164
      // 2d0: lconst_1
      // 2d1: lload 2
      // 2d2: lcmp
      // 2d3: ifgt 170
      // 2d6: aload 33
      // 2d8: new a/eP
      // 2db: dup
      // 2dc: iload 34
      // 2de: iload 37
      // 2e0: iload 38
      // 2e2: invokespecial a/eP.<init> (III)V
      // 2e5: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2ea: pop
      // 2eb: aload 30
      // 2ed: iinc 34 1
      // 2f0: ifnull 130
      // 2f3: new java/util/ArrayList
      // 2f6: dup
      // 2f7: invokespecial java/util/ArrayList.<init> ()V
      // 2fa: lload 2
      // 2fb: lconst_0
      // 2fc: lcmp
      // 2fd: ifle 148
      // 300: astore 34
      // 302: aload 33
      // 304: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 309: astore 35
      // 30b: aload 35
      // 30d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 312: ifeq 48d
      // 315: aload 35
      // 317: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 31c: checkcast a/eP
      // 31f: astore 36
      // 321: aload 36
      // 323: ldc2_w -5474684974918953469
      // 326: lload 2
      // 327: invokedynamic z (Ljava/lang/Object;JJ)I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: bipush 2
      // 32d: irem
      // 32e: ifeq 343
      // 331: aload 30
      // 333: ifnull 30b
      // 336: goto 343
      // 339: ldc2_w -5475777392913547860
      // 33c: lload 2
      // 33d: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: athrow
      // 343: aload 0
      // 344: aload 31
      // 346: aload 36
      // 348: ldc2_w -5476189268571708170
      // 34b: lload 2
      // 34c: invokedynamic z (Ljava/lang/Object;JJ)I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 356: checkcast java/util/List
      // 359: bipush 1
      // 35a: lload 19
      // 35c: bipush 3
      // 35d: anewarray 4
      // 360: dup_x2
      // 361: dup_x2
      // 362: pop
      // 363: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 366: bipush 2
      // 367: swap
      // 368: aastore
      // 369: dup_x1
      // 36a: swap
      // 36b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 36e: bipush 1
      // 36f: swap
      // 370: aastore
      // 371: dup_x1
      // 372: swap
      // 373: bipush 0
      // 374: swap
      // 375: aastore
      // 376: ldc2_w -5474846955522132435
      // 379: lload 2
      // 37a: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: astore 37
      // 381: aload 33
      // 383: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 388: lload 7
      // 38a: aload 36
      // 38c: invokedynamic test (JLa/eP;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/DG.lambda$triangulateContours$1 (JLa/eP;La/eP;)Z, (La/eP;)Z ]
      // 391: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 396: aload 0
      // 397: aload 33
      // 399: iload 23
      // 39b: iload 24
      // 39d: i2s
      // 39e: aload 36
      // 3a0: iload 25
      // 3a2: i2s
      // 3a3: invokedynamic test (La/DG;Ljava/util/List;ISLa/eP;S)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/DG.lambda$triangulateContours$2 (Ljava/util/List;ISLa/eP;SLa/eP;)Z, (La/eP;)Z ]
      // 3a8: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 3ad: aload 0
      // 3ae: aload 31
      // 3b0: lload 13
      // 3b2: invokedynamic applyAsDouble (La/DG;Ljava/util/List;J)Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, a/DG.lambda$triangulateContours$3 (Ljava/util/List;JLa/eP;)D, (La/eP;)D ]
      // 3b7: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 3ba: invokeinterface java/util/stream/Stream.sorted (Ljava/util/Comparator;)Ljava/util/stream/Stream; 2
      // 3bf: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 3c4: astore 38
      // 3c6: aload 38
      // 3c8: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 3cd: astore 39
      // 3cf: aload 39
      // 3d1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3d6: ifeq 45a
      // 3d9: aload 39
      // 3db: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3e0: checkcast a/eP
      // 3e3: astore 40
      // 3e5: aload 30
      // 3e7: lload 2
      // 3e8: lconst_0
      // 3e9: lcmp
      // 3ea: ifle 48a
      // 3ed: ifnonnull 488
      // 3f0: aload 0
      // 3f1: aload 37
      // 3f3: aload 0
      // 3f4: aload 31
      // 3f6: aload 40
      // 3f8: ldc2_w -5476189268571708170
      // 3fb: lload 2
      // 3fc: invokedynamic z (Ljava/lang/Object;JJ)I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 406: checkcast java/util/List
      // 409: bipush 0
      // 40a: lload 19
      // 40c: bipush 3
      // 40d: anewarray 4
      // 410: dup_x2
      // 411: dup_x2
      // 412: pop
      // 413: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 416: bipush 2
      // 417: swap
      // 418: aastore
      // 419: dup_x1
      // 41a: swap
      // 41b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 41e: bipush 1
      // 41f: swap
      // 420: aastore
      // 421: dup_x1
      // 422: swap
      // 423: bipush 0
      // 424: swap
      // 425: aastore
      // 426: ldc2_w -5474846955522132435
      // 429: lload 2
      // 42a: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: lload 9
      // 431: dup2_x1
      // 432: pop2
      // 433: bipush 3
      // 434: anewarray 4
      // 437: dup_x1
      // 438: swap
      // 439: bipush 2
      // 43a: swap
      // 43b: aastore
      // 43c: dup_x2
      // 43d: dup_x2
      // 43e: pop
      // 43f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 442: bipush 1
      // 443: swap
      // 444: aastore
      // 445: dup_x1
      // 446: swap
      // 447: bipush 0
      // 448: swap
      // 449: aastore
      // 44a: ldc2_w -5474616432599905703
      // 44d: lload 2
      // 44e: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 453: astore 37
      // 455: aload 30
      // 457: ifnull 3cf
      // 45a: lconst_1
      // 45b: lload 2
      // 45c: lcmp
      // 45d: ifge 488
      // 460: aload 34
      // 462: aload 0
      // 463: aload 37
      // 465: lload 15
      // 467: bipush 2
      // 468: anewarray 4
      // 46b: dup_x2
      // 46c: dup_x2
      // 46d: pop
      // 46e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 471: bipush 1
      // 472: swap
      // 473: aastore
      // 474: dup_x1
      // 475: swap
      // 476: bipush 0
      // 477: swap
      // 478: aastore
      // 479: ldc2_w -5474795601514855549
      // 47c: lload 2
      // 47d: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 487: pop
      // 488: aload 30
      // 48a: ifnull 30b
      // 48d: lconst_1
      // 48e: lload 2
      // 48f: lcmp
      // 490: ifge 30b
      // 493: aload 34
      // 495: areturn
      // try (177 -> 186): 187 a/Pl
      // try (184 -> 193): 194 a/Pl
      // try (191 -> 205): 206 a/Pl
      // try (198 -> 236): 237 a/Pl
      // try (241 -> 245): 246 a/Pl
      // try (250 -> 280): 281 a/Pl
      // try (252 -> 287): 288 a/Pl
      // try (285 -> 299): 300 a/Pl
      // try (292 -> 307): 308 a/Pl
      // try (384 -> 393): 394 a/Pl
   }

   private int m(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/DG.b J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w 4262393653913453612
      // 15: lload 3
      // 16: invokedynamic û (JJ)[I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 1
      // 1c: bipush 0
      // 1d: aaload
      // 1e: checkcast a/eP
      // 21: ldc2_w 4268440936151654243
      // 24: lload 3
      // 25: invokedynamic z (Ljava/lang/Object;JJ)I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: istore 7
      // 2c: astore 6
      // 2e: iload 7
      // 30: iflt 9e
      // 33: aload 1
      // 34: bipush 1
      // 35: aaload
      // 36: checkcast java/util/List
      // 39: iload 7
      // 3b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 40: checkcast a/eP
      // 43: astore 8
      // 45: aload 8
      // 47: ldc2_w 4267834211702675775
      // 4a: lload 3
      // 4b: invokedynamic z (Ljava/lang/Object;JJ)I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: aload 6
      // 52: lload 3
      // 53: lconst_0
      // 54: lcmp
      // 55: iflt 5d
      // 58: ifnonnull 9f
      // 5b: aload 6
      // 5d: ifnonnull 97
      // 60: goto 6d
      // 63: ldc2_w 4268927454246105744
      // 66: lload 3
      // 67: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: bipush 2
      // 6e: irem
      // 6f: ifne 8c
      // 72: goto 7f
      // 75: ldc2_w 4268927454246105744
      // 78: lload 3
      // 79: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: iload 7
      // 81: ireturn
      // 82: ldc2_w 4268927454246105744
      // 85: lload 3
      // 86: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 8
      // 8e: ldc2_w 4268440936151654243
      // 91: lload 3
      // 92: invokedynamic z (Ljava/lang/Object;JJ)I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: istore 7
      // 99: aload 6
      // 9b: ifnull 2e
      // 9e: bipush -1
      // 9f: ireturn
      // try (34 -> 46): 47 a/Pl
      // try (44 -> 54): 55 a/Pl
      // try (51 -> 61): 61 a/Pl
   }

   private List B(Object[] var1) {
      List var3 = (List)var1[2];
      List var2 = (List)var1[0];
      long var4 = (Long)var1[1];
      var4 = b ^ var4;
      long var6 = var4 ^ 119669763829187L;
      long var10001 = var4 ^ 83299973732017L;
      int var8 = (int)((var4 ^ 83299973732017L) >>> 48);
      int var9 = (int)((var4 ^ 83299973732017L) << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      int[] var10000 = b<"û">(7155186577995226183L, var4);
      short var10003 = (short)var8;
      Object[] var10007 = new Object[]{null, null, null, Integer.valueOf((short)var10)};
      var10007[2] = var9;
      var10007[1] = Integer.valueOf(var10003);
      var10007[0] = var3;
      int var12 = b<"z">(this, var10007, 7157086513638916549L, var4);
      int[] var11 = var10000;
      pL var13 = (pL)var3.get(var12);
      int var14 = b<"z">(this, new Object[]{var6, var2, var3, var13}, 7155242540795024824L, var4);
      ArrayList var15 = new ArrayList(var2.size() + var3.size() + 2);
      var15.addAll(var2.subList(0, var14 + 1));
      var15.add(var13);
      int var16 = 1;

      int var10002;
      label31:
      while (true) {
         if (var16 < var3.size()) {
            do {
               try {
                  var19 = var15;
                  if (var4 <= 1L) {
                     return var15;
                  }

                  var20 = var3;
                  var10002 = var12 + var16;
                  if (var11 != null) {
                     break label31;
                  }

                  var15.add((pL)var3.get(var10002 % var3.size()));
                  var16++;
                  if (var11 == null) {
                     continue label31;
                  }
               } catch (Pl var17) {
                  throw b<"û">(var17, 7157630341642463995L, var4);
               }
            } while (1L >= var4);
         }

         var15.add(var13);
         var15.add((pL)var2.get(var14));
         var19 = var15;
         var20 = var2;
         var10002 = var14 + 1;
         break;
      }

      var19.addAll(var20.subList(var10002, var2.size()));
      return var15;
   }

   private int f(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast a/pL
      // 012: astore 2
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast java/util/List
      // 019: astore 3
      // 01a: dup
      // 01b: bipush 2
      // 01c: aaload
      // 01d: checkcast java/util/List
      // 020: astore 6
      // 022: pop
      // 023: getstatic a/DG.b J
      // 026: lload 4
      // 028: lxor
      // 029: lstore 4
      // 02b: lload 4
      // 02d: dup2
      // 02e: ldc2_w 138780836961902
      // 031: lxor
      // 032: lstore 7
      // 034: dup2
      // 035: ldc2_w 31591543705982
      // 038: lxor
      // 039: lstore 9
      // 03b: dup2
      // 03c: ldc2_w 18184089280671
      // 03f: lxor
      // 040: dup2
      // 041: bipush 48
      // 043: lushr
      // 044: l2i
      // 045: istore 11
      // 047: dup2
      // 048: bipush 16
      // 04a: lshl
      // 04b: bipush 32
      // 04d: lushr
      // 04e: l2i
      // 04f: istore 12
      // 051: dup2
      // 052: bipush 48
      // 054: lshl
      // 055: bipush 48
      // 057: lushr
      // 058: l2i
      // 059: istore 13
      // 05b: pop2
      // 05c: pop2
      // 05d: ldc2_w -3070875488433280407
      // 060: lload 4
      // 062: invokedynamic û (JJ)[I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: bipush -1
      // 068: istore 15
      // 06a: ldc2_w Infinity
      // 06d: dstore 16
      // 06f: astore 14
      // 071: bipush 0
      // 072: istore 18
      // 074: iload 18
      // 076: aload 3
      // 077: invokeinterface java/util/List.size ()I 1
      // 07c: if_icmpge 211
      // 07f: aload 14
      // 081: lconst_0
      // 082: lload 4
      // 084: lcmp
      // 085: ifge 093
      // 088: ifnonnull 237
      // 08b: aload 3
      // 08c: iload 18
      // 08e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 093: checkcast a/pL
      // 096: astore 19
      // 098: aload 14
      // 09a: aload 19
      // 09c: aload 2
      // 09d: ldc2_w -3064458709319364379
      // 0a0: lload 4
      // 0a2: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: dstore 20
      // 0a9: lload 4
      // 0ab: lconst_0
      // 0ac: lcmp
      // 0ad: iflt 20e
      // 0b0: ifnonnull 20c
      // 0b3: dload 20
      // 0b5: dload 16
      // 0b7: dcmpl
      // 0b8: ifge 209
      // 0bb: goto 0c9
      // 0be: ldc2_w -3063756627655090987
      // 0c1: lload 4
      // 0c3: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: lload 4
      // 0cc: ldc2_w -6221304230730623469
      // 0cf: lcmp
      // 0d0: ifle 13c
      // 0d3: aload 14
      // 0d5: ifnonnull 13c
      // 0d8: goto 0e6
      // 0db: ldc2_w -3063756627655090987
      // 0de: lload 4
      // 0e0: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aload 2
      // 0e7: aload 19
      // 0e9: lload 7
      // 0eb: aload 3
      // 0ec: iload 18
      // 0ee: bipush 5
      // 0ef: anewarray 4
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f7: bipush 4
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: bipush 3
      // 0fd: swap
      // 0fe: aastore
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 2
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: bipush 1
      // 10b: swap
      // 10c: aastore
      // 10d: dup_x1
      // 10e: swap
      // 10f: bipush 0
      // 110: swap
      // 111: aastore
      // 112: ldc2_w -3063462511880327323
      // 115: lload 4
      // 117: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ifne 209
      // 11f: goto 12d
      // 122: ldc2_w -3063756627655090987
      // 125: lload 4
      // 127: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: aload 0
      // 12e: goto 13c
      // 131: ldc2_w -3063756627655090987
      // 134: lload 4
      // 136: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: aload 2
      // 13d: aload 19
      // 13f: lload 7
      // 141: aload 6
      // 143: bipush -1
      // 144: bipush 5
      // 145: anewarray 4
      // 148: dup_x1
      // 149: swap
      // 14a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14d: bipush 4
      // 14e: swap
      // 14f: aastore
      // 150: dup_x1
      // 151: swap
      // 152: bipush 3
      // 153: swap
      // 154: aastore
      // 155: dup_x2
      // 156: dup_x2
      // 157: pop
      // 158: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15b: bipush 2
      // 15c: swap
      // 15d: aastore
      // 15e: dup_x1
      // 15f: swap
      // 160: bipush 1
      // 161: swap
      // 162: aastore
      // 163: dup_x1
      // 164: swap
      // 165: bipush 0
      // 166: swap
      // 167: aastore
      // 168: ldc2_w -3063462511880327323
      // 16b: lload 4
      // 16d: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ifeq 188
      // 175: aload 14
      // 177: ifnull 209
      // 17a: goto 188
      // 17d: ldc2_w -3063756627655090987
      // 180: lload 4
      // 182: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: aload 2
      // 189: aload 19
      // 18b: ldc2_w -3063235835893973179
      // 18e: lload 4
      // 190: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc2_w 0.5
      // 198: ldc2_w -3062916207502888412
      // 19b: lload 4
      // 19d: invokedynamic z (Ljava/lang/Object;DJJ)La/pL; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: astore 22
      // 1a4: lconst_0
      // 1a5: lload 4
      // 1a7: lcmp
      // 1a8: ifgt 1b0
      // 1ab: aload 14
      // 1ad: ifnonnull 205
      // 1b0: lload 9
      // 1b2: aload 3
      // 1b3: aload 22
      // 1b5: bipush 3
      // 1b6: anewarray 4
      // 1b9: dup_x1
      // 1ba: swap
      // 1bb: bipush 2
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x1
      // 1bf: swap
      // 1c0: bipush 1
      // 1c1: swap
      // 1c2: aastore
      // 1c3: dup_x2
      // 1c4: dup_x2
      // 1c5: pop
      // 1c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c9: bipush 0
      // 1ca: swap
      // 1cb: aastore
      // 1cc: ldc2_w -3070553615312500865
      // 1cf: lload 4
      // 1d1: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: lload 4
      // 1d8: lconst_1
      // 1d9: lcmp
      // 1da: iflt 203
      // 1dd: ifne 201
      // 1e0: goto 1ee
      // 1e3: ldc2_w -3063756627655090987
      // 1e6: lload 4
      // 1e8: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: aload 14
      // 1f0: ifnull 209
      // 1f3: goto 201
      // 1f6: ldc2_w -3063756627655090987
      // 1f9: lload 4
      // 1fb: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: athrow
      // 201: iload 18
      // 203: istore 15
      // 205: dload 20
      // 207: dstore 16
      // 209: iinc 18 1
      // 20c: aload 14
      // 20e: ifnull 074
      // 211: lload 4
      // 213: ldc2_w 1888275555735524716
      // 216: lcmp
      // 217: ifgt 237
      // 21a: iload 15
      // 21c: aload 14
      // 21e: ifnonnull 234
      // 221: iflt 237
      // 224: goto 232
      // 227: ldc2_w -3063756627655090987
      // 22a: lload 4
      // 22c: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: iload 15
      // 234: goto 26c
      // 237: aload 0
      // 238: aload 3
      // 239: iload 11
      // 23b: i2s
      // 23c: iload 12
      // 23e: iload 13
      // 240: i2s
      // 241: bipush 4
      // 242: anewarray 4
      // 245: dup_x1
      // 246: swap
      // 247: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24a: bipush 3
      // 24b: swap
      // 24c: aastore
      // 24d: dup_x1
      // 24e: swap
      // 24f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 252: bipush 2
      // 253: swap
      // 254: aastore
      // 255: dup_x1
      // 256: swap
      // 257: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 25a: bipush 1
      // 25b: swap
      // 25c: aastore
      // 25d: dup_x1
      // 25e: swap
      // 25f: bipush 0
      // 260: swap
      // 261: aastore
      // 262: ldc2_w -3063205272788305941
      // 265: lload 4
      // 267: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: ireturn
      // try (96 -> 101): 102 a/Pl
      // try (97 -> 113): 114 a/Pl
      // try (106 -> 157): 158 a/Pl
      // try (118 -> 163): 164 a/Pl
      // try (168 -> 209): 210 a/Pl
      // try (228 -> 260): 261 a/Pl
      // try (230 -> 267): 268 a/Pl
      // try (283 -> 287): 288 a/Pl
   }

   private boolean a(Object[] param1) {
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
      // 00a: istore 7
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/pL
      // 012: astore 6
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast java/util/List
      // 024: astore 5
      // 026: dup
      // 027: bipush 0
      // 028: aaload
      // 029: checkcast a/pL
      // 02c: astore 4
      // 02e: pop
      // 02f: getstatic a/DG.b J
      // 032: lload 2
      // 033: lxor
      // 034: lstore 2
      // 035: lload 2
      // 036: dup2
      // 037: ldc2_w 125638298514804
      // 03a: lxor
      // 03b: lstore 8
      // 03d: pop2
      // 03e: ldc2_w 1216331056579489770
      // 041: lload 2
      // 042: invokedynamic û (JJ)[I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: bipush 0
      // 048: istore 11
      // 04a: astore 10
      // 04c: iload 11
      // 04e: aload 5
      // 050: invokeinterface java/util/List.size ()I 1
      // 055: if_icmpge 141
      // 058: iload 11
      // 05a: bipush 1
      // 05b: iadd
      // 05c: aload 5
      // 05e: invokeinterface java/util/List.size ()I 1
      // 063: irem
      // 064: aload 10
      // 066: ifnonnull 142
      // 069: istore 12
      // 06b: aload 10
      // 06d: lload 2
      // 06e: lconst_0
      // 06f: lcmp
      // 070: iflt 13e
      // 073: ifnonnull 13c
      // 076: iload 11
      // 078: iload 7
      // 07a: if_icmpeq 139
      // 07d: goto 08a
      // 080: ldc2_w 1222745105171372374
      // 083: lload 2
      // 084: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: iload 12
      // 08c: lload 2
      // 08d: ldc2_w 5116755355185650852
      // 090: lcmp
      // 091: ifgt 122
      // 094: aload 10
      // 096: ifnonnull 122
      // 099: goto 0a6
      // 09c: ldc2_w 1222745105171372374
      // 09f: lload 2
      // 0a0: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: iload 7
      // 0a8: if_icmpne 0ca
      // 0ab: goto 0b8
      // 0ae: ldc2_w 1222745105171372374
      // 0b1: lload 2
      // 0b2: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 10
      // 0ba: ifnull 139
      // 0bd: goto 0ca
      // 0c0: ldc2_w 1222745105171372374
      // 0c3: lload 2
      // 0c4: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: aload 0
      // 0cb: aload 4
      // 0cd: aload 6
      // 0cf: aload 5
      // 0d1: iload 11
      // 0d3: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0d8: checkcast a/pL
      // 0db: aload 5
      // 0dd: iload 12
      // 0df: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0e4: lload 8
      // 0e6: dup2_x1
      // 0e7: pop2
      // 0e8: checkcast a/pL
      // 0eb: bipush 5
      // 0ec: anewarray 4
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: bipush 4
      // 0f2: swap
      // 0f3: aastore
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 3
      // 0fb: swap
      // 0fc: aastore
      // 0fd: dup_x1
      // 0fe: swap
      // 0ff: bipush 2
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: bipush 1
      // 105: swap
      // 106: aastore
      // 107: dup_x1
      // 108: swap
      // 109: bipush 0
      // 10a: swap
      // 10b: aastore
      // 10c: ldc2_w 1216275837640958369
      // 10f: lload 2
      // 110: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: goto 122
      // 118: ldc2_w 1222745105171372374
      // 11b: lload 2
      // 11c: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: aload 10
      // 124: ifnonnull 138
      // 127: ifeq 139
      // 12a: goto 137
      // 12d: ldc2_w 1222745105171372374
      // 130: lload 2
      // 131: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: bipush 1
      // 138: ireturn
      // 139: iinc 11 1
      // 13c: aload 10
      // 13e: ifnull 04c
      // 141: bipush 0
      // 142: ireturn
      // try (58 -> 67): 68 a/Pl
      // try (64 -> 79): 80 a/Pl
      // try (72 -> 86): 87 a/Pl
      // try (84 -> 93): 94 a/Pl
      // try (91 -> 144): 145 a/Pl
      // try (149 -> 152): 153 a/Pl
   }

   private List V(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/DG.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 79041583983661
      // 017: lxor
      // 018: lstore 5
      // 01a: dup2
      // 01b: ldc2_w 14850430810130
      // 01e: lxor
      // 01f: lstore 7
      // 021: dup2
      // 022: ldc2_w 5096815769719
      // 025: lxor
      // 026: lstore 9
      // 028: dup2
      // 029: ldc2_w 60821408501894
      // 02c: lxor
      // 02d: lstore 11
      // 02f: dup2
      // 030: ldc2_w 50068223669232
      // 033: lxor
      // 034: lstore 13
      // 036: dup2
      // 037: ldc2_w 134758185410534
      // 03a: lxor
      // 03b: lstore 15
      // 03d: pop2
      // 03e: ldc2_w -830306865492735119
      // 041: lload 2
      // 042: invokedynamic û (JJ)[I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: lload 5
      // 049: aload 1
      // 04a: bipush 0
      // 04b: aaload
      // 04c: checkcast java/util/List
      // 04f: ldc2_w -837261288878881971
      // 052: lload 2
      // 053: invokedynamic û (JLjava/lang/Object;JJ)Ljava/util/List; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 18
      // 05a: astore 17
      // 05c: aload 18
      // 05e: aload 17
      // 060: ifnonnull 0a6
      // 063: lload 15
      // 065: dup2_x1
      // 066: pop2
      // 067: bipush 2
      // 068: anewarray 4
      // 06b: dup_x1
      // 06c: swap
      // 06d: bipush 1
      // 06e: swap
      // 06f: aastore
      // 070: dup_x2
      // 071: dup_x2
      // 072: pop
      // 073: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 076: bipush 0
      // 077: swap
      // 078: aastore
      // 079: ldc2_w -835471968027949079
      // 07c: lload 2
      // 07d: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: dconst_0
      // 083: dcmpg
      // 084: ifge 0a4
      // 087: goto 094
      // 08a: ldc2_w -836685635227435571
      // 08d: lload 2
      // 08e: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: new java/util/ArrayList
      // 097: dup
      // 098: aload 18
      // 09a: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 09d: astore 18
      // 09f: aload 18
      // 0a1: invokestatic java/util/Collections.reverse (Ljava/util/List;)V
      // 0a4: aload 18
      // 0a6: invokeinterface java/util/List.size ()I 1
      // 0ab: newarray 10
      // 0ad: astore 19
      // 0af: bipush 0
      // 0b0: istore 20
      // 0b2: iload 20
      // 0b4: aload 19
      // 0b6: arraylength
      // 0b7: if_icmpge 0e7
      // 0ba: aload 19
      // 0bc: lload 2
      // 0bd: lconst_1
      // 0be: lcmp
      // 0bf: iflt 0d1
      // 0c2: iload 20
      // 0c4: iload 20
      // 0c6: iastore
      // 0c7: aload 17
      // 0c9: ifnonnull 0ec
      // 0cc: iinc 20 1
      // 0cf: aload 17
      // 0d1: ifnull 0b2
      // 0d4: lload 2
      // 0d5: lconst_0
      // 0d6: lcmp
      // 0d7: ifle 0c7
      // 0da: goto 0e7
      // 0dd: ldc2_w -836685635227435571
      // 0e0: lload 2
      // 0e1: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: aload 19
      // 0e9: arraylength
      // 0ea: istore 20
      // 0ec: new a/Bw
      // 0ef: dup
      // 0f0: aload 18
      // 0f2: lload 11
      // 0f4: invokespecial a/Bw.<init> (Ljava/util/List;J)V
      // 0f7: astore 21
      // 0f9: new java/util/ArrayList
      // 0fc: dup
      // 0fd: invokespecial java/util/ArrayList.<init> ()V
      // 100: astore 22
      // 102: bipush 0
      // 103: istore 23
      // 105: bipush 0
      // 106: istore 24
      // 108: iload 20
      // 10a: bipush 3
      // 10b: if_icmple 362
      // 10e: aload 17
      // 110: ifnonnull 410
      // 113: iload 24
      // 115: aload 17
      // 117: ifnonnull 1cc
      // 11a: goto 127
      // 11d: ldc2_w -836685635227435571
      // 120: lload 2
      // 121: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: iload 20
      // 129: if_icmple 1bf
      // 12c: goto 139
      // 12f: ldc2_w -836685635227435571
      // 132: lload 2
      // 133: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: aload 0
      // 13a: lload 13
      // 13c: aload 18
      // 13e: aload 19
      // 140: iload 20
      // 142: aload 21
      // 144: bipush 5
      // 145: anewarray 4
      // 148: dup_x1
      // 149: swap
      // 14a: bipush 4
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x1
      // 14e: swap
      // 14f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 152: bipush 3
      // 153: swap
      // 154: aastore
      // 155: dup_x1
      // 156: swap
      // 157: bipush 2
      // 158: swap
      // 159: aastore
      // 15a: dup_x1
      // 15b: swap
      // 15c: bipush 1
      // 15d: swap
      // 15e: aastore
      // 15f: dup_x2
      // 160: dup_x2
      // 161: pop
      // 162: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 165: bipush 0
      // 166: swap
      // 167: aastore
      // 168: ldc2_w -836545905460304545
      // 16b: lload 2
      // 16c: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: istore 25
      // 173: aload 17
      // 175: lload 2
      // 176: lconst_1
      // 177: lcmp
      // 178: ifle 1b6
      // 17b: ifnonnull 1b4
      // 17e: iload 25
      // 180: lconst_1
      // 181: lload 2
      // 182: lcmp
      // 183: ifgt 1b2
      // 186: iload 20
      // 188: if_icmpne 1aa
      // 18b: goto 198
      // 18e: ldc2_w -836685635227435571
      // 191: lload 2
      // 192: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: aload 17
      // 19a: ifnull 362
      // 19d: goto 1aa
      // 1a0: ldc2_w -836685635227435571
      // 1a3: lload 2
      // 1a4: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: iload 25
      // 1ac: istore 20
      // 1ae: bipush 0
      // 1af: istore 24
      // 1b1: bipush 0
      // 1b2: istore 23
      // 1b4: aload 17
      // 1b6: lload 2
      // 1b7: lconst_0
      // 1b8: lcmp
      // 1b9: iflt 1c1
      // 1bc: ifnull 108
      // 1bf: aload 19
      // 1c1: iload 23
      // 1c3: bipush 1
      // 1c4: isub
      // 1c5: iload 20
      // 1c7: iadd
      // 1c8: iload 20
      // 1ca: irem
      // 1cb: iaload
      // 1cc: istore 25
      // 1ce: aload 17
      // 1d0: aload 19
      // 1d2: iload 23
      // 1d4: iaload
      // 1d5: istore 26
      // 1d7: aload 19
      // 1d9: iload 23
      // 1db: bipush 1
      // 1dc: iadd
      // 1dd: iload 20
      // 1df: irem
      // 1e0: iaload
      // 1e1: istore 27
      // 1e3: aload 18
      // 1e5: iload 25
      // 1e7: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1ec: checkcast a/pL
      // 1ef: astore 28
      // 1f1: aload 18
      // 1f3: iload 26
      // 1f5: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1fa: checkcast a/pL
      // 1fd: astore 29
      // 1ff: aload 18
      // 201: iload 27
      // 203: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 208: checkcast a/pL
      // 20b: astore 30
      // 20d: lload 2
      // 20e: lconst_0
      // 20f: lcmp
      // 210: ifle 35f
      // 213: ifnonnull 35d
      // 216: aload 0
      // 217: aload 28
      // 219: aload 29
      // 21b: lload 7
      // 21d: aload 30
      // 21f: bipush 4
      // 220: anewarray 4
      // 223: dup_x1
      // 224: swap
      // 225: bipush 3
      // 226: swap
      // 227: aastore
      // 228: dup_x2
      // 229: dup_x2
      // 22a: pop
      // 22b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22e: bipush 2
      // 22f: swap
      // 230: aastore
      // 231: dup_x1
      // 232: swap
      // 233: bipush 1
      // 234: swap
      // 235: aastore
      // 236: dup_x1
      // 237: swap
      // 238: bipush 0
      // 239: swap
      // 23a: aastore
      // 23b: ldc2_w -837331803589027370
      // 23e: lload 2
      // 23f: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ldc2_w 1.0E-10
      // 247: dcmpl
      // 248: lload 2
      // 249: lconst_1
      // 24a: lcmp
      // 24b: ifle 358
      // 24e: ifle 351
      // 251: goto 25e
      // 254: ldc2_w -836685635227435571
      // 257: lload 2
      // 258: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: athrow
      // 25e: aload 21
      // 260: aload 28
      // 262: aload 29
      // 264: aload 30
      // 266: iload 25
      // 268: iload 26
      // 26a: iload 27
      // 26c: lload 9
      // 26e: bipush 7
      // 270: anewarray 4
      // 273: dup_x2
      // 274: dup_x2
      // 275: pop
      // 276: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 279: bipush 6
      // 27b: swap
      // 27c: aastore
      // 27d: dup_x1
      // 27e: swap
      // 27f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 282: bipush 5
      // 283: swap
      // 284: aastore
      // 285: dup_x1
      // 286: swap
      // 287: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 28a: bipush 4
      // 28b: swap
      // 28c: aastore
      // 28d: dup_x1
      // 28e: swap
      // 28f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 292: bipush 3
      // 293: swap
      // 294: aastore
      // 295: dup_x1
      // 296: swap
      // 297: bipush 2
      // 298: swap
      // 299: aastore
      // 29a: dup_x1
      // 29b: swap
      // 29c: bipush 1
      // 29d: swap
      // 29e: aastore
      // 29f: dup_x1
      // 2a0: swap
      // 2a1: bipush 0
      // 2a2: swap
      // 2a3: aastore
      // 2a4: ldc2_w -837591198494977199
      // 2a7: lload 2
      // 2a8: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: aload 17
      // 2af: ifnonnull 35b
      // 2b2: goto 2bf
      // 2b5: ldc2_w -836685635227435571
      // 2b8: lload 2
      // 2b9: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: athrow
      // 2bf: ifne 351
      // 2c2: goto 2cf
      // 2c5: ldc2_w -836685635227435571
      // 2c8: lload 2
      // 2c9: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: athrow
      // 2cf: aload 22
      // 2d1: aload 28
      // 2d3: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2d8: pop
      // 2d9: aload 17
      // 2db: aload 22
      // 2dd: aload 29
      // 2df: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2e4: pop
      // 2e5: aload 22
      // 2e7: aload 30
      // 2e9: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2ee: pop
      // 2ef: lload 2
      // 2f0: lconst_0
      // 2f1: lcmp
      // 2f2: iflt 34e
      // 2f5: aload 19
      // 2f7: iload 20
      // 2f9: iload 23
      // 2fb: bipush 3
      // 2fc: anewarray 4
      // 2ff: dup_x1
      // 300: swap
      // 301: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 304: bipush 2
      // 305: swap
      // 306: aastore
      // 307: dup_x1
      // 308: swap
      // 309: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 30c: bipush 1
      // 30d: swap
      // 30e: aastore
      // 30f: dup_x1
      // 310: swap
      // 311: bipush 0
      // 312: swap
      // 313: aastore
      // 314: ldc2_w -837661941671246573
      // 317: lload 2
      // 318: invokedynamic û (Ljava/lang/Object;JJ)I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: istore 20
      // 31f: ifnonnull 34c
      // 322: aload 21
      // 324: iload 26
      // 326: bipush 1
      // 327: anewarray 4
      // 32a: dup_x1
      // 32b: swap
      // 32c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 32f: bipush 0
      // 330: swap
      // 331: aastore
      // 332: ldc2_w -835719671531682349
      // 335: lload 2
      // 336: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: bipush 0
      // 33c: lload 2
      // 33d: lconst_0
      // 33e: lcmp
      // 33f: ifle 10a
      // 342: istore 24
      // 344: iload 23
      // 346: ifle 108
      // 349: iinc 23 -1
      // 34c: aload 17
      // 34e: ifnull 108
      // 351: iinc 24 1
      // 354: iload 23
      // 356: bipush 1
      // 357: iadd
      // 358: iload 20
      // 35a: irem
      // 35b: istore 23
      // 35d: aload 17
      // 35f: ifnull 108
      // 362: iload 20
      // 364: lconst_1
      // 365: lload 2
      // 366: lcmp
      // 367: ifge 115
      // 36a: bipush 3
      // 36b: if_icmpne 410
      // 36e: aload 18
      // 370: aload 19
      // 372: bipush 0
      // 373: iaload
      // 374: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 379: checkcast a/pL
      // 37c: astore 25
      // 37e: aload 17
      // 380: aload 18
      // 382: aload 19
      // 384: bipush 1
      // 385: iaload
      // 386: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 38b: checkcast a/pL
      // 38e: astore 26
      // 390: aload 18
      // 392: aload 19
      // 394: bipush 2
      // 395: iaload
      // 396: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 39b: checkcast a/pL
      // 39e: astore 27
      // 3a0: ifnonnull 406
      // 3a3: aload 0
      // 3a4: aload 25
      // 3a6: aload 26
      // 3a8: lload 7
      // 3aa: aload 27
      // 3ac: bipush 4
      // 3ad: anewarray 4
      // 3b0: dup_x1
      // 3b1: swap
      // 3b2: bipush 3
      // 3b3: swap
      // 3b4: aastore
      // 3b5: dup_x2
      // 3b6: dup_x2
      // 3b7: pop
      // 3b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3bb: bipush 2
      // 3bc: swap
      // 3bd: aastore
      // 3be: dup_x1
      // 3bf: swap
      // 3c0: bipush 1
      // 3c1: swap
      // 3c2: aastore
      // 3c3: dup_x1
      // 3c4: swap
      // 3c5: bipush 0
      // 3c6: swap
      // 3c7: aastore
      // 3c8: ldc2_w -837331803589027370
      // 3cb: lload 2
      // 3cc: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d1: ldc2_w 1.0E-10
      // 3d4: dcmpl
      // 3d5: ifle 410
      // 3d8: goto 3e5
      // 3db: ldc2_w -836685635227435571
      // 3de: lload 2
      // 3df: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: athrow
      // 3e5: aload 22
      // 3e7: aload 25
      // 3e9: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 3ee: pop
      // 3ef: aload 22
      // 3f1: aload 26
      // 3f3: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 3f8: pop
      // 3f9: goto 406
      // 3fc: ldc2_w -836685635227435571
      // 3ff: lload 2
      // 400: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 405: athrow
      // 406: aload 22
      // 408: aload 27
      // 40a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 40f: pop
      // 410: aload 22
      // 412: areturn
      // try (51 -> 77): 78 a/Pl
      // try (99 -> 112): 117 a/Pl
      // try (141 -> 146): 147 a/Pl
      // try (143 -> 153): 154 a/Pl
      // try (198 -> 211): 212 a/Pl
      // try (204 -> 218): 219 a/Pl
      // try (277 -> 317): 318 a/Pl
      // try (278 -> 377): 378 a/Pl
      // try (322 -> 383): 384 a/Pl
      // try (494 -> 530): 531 a/Pl
      // try (495 -> 543): 544 a/Pl
   }

   private int W(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/util/List
      // 012: astore 2
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 4
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast [I
      // 024: astore 3
      // 025: dup
      // 026: bipush 4
      // 027: aaload
      // 028: checkcast a/Bw
      // 02b: astore 7
      // 02d: pop
      // 02e: getstatic a/DG.b J
      // 031: lload 5
      // 033: lxor
      // 034: lstore 5
      // 036: lload 5
      // 038: dup2
      // 039: ldc2_w 25929132625935
      // 03c: lxor
      // 03d: lstore 8
      // 03f: dup2
      // 040: ldc2_w 43252585791948
      // 043: lxor
      // 044: lstore 10
      // 046: pop2
      // 047: ldc2_w -7176712116216880276
      // 04a: lload 5
      // 04c: invokedynamic û (JJ)[I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: bipush 0
      // 052: istore 13
      // 054: astore 12
      // 056: iload 13
      // 058: iload 4
      // 05a: if_icmpge 1f0
      // 05d: aload 2
      // 05e: aload 3
      // 05f: iload 13
      // 061: bipush 1
      // 062: isub
      // 063: iload 4
      // 065: iadd
      // 066: iload 4
      // 068: irem
      // 069: iaload
      // 06a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 06f: checkcast a/pL
      // 072: astore 14
      // 074: aload 12
      // 076: aload 2
      // 077: aload 3
      // 078: iload 13
      // 07a: iaload
      // 07b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 080: checkcast a/pL
      // 083: astore 15
      // 085: aload 2
      // 086: aload 3
      // 087: iload 13
      // 089: bipush 1
      // 08a: iadd
      // 08b: iload 4
      // 08d: irem
      // 08e: iaload
      // 08f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 094: checkcast a/pL
      // 097: astore 16
      // 099: ldc2_w -9136414976120271776
      // 09c: lload 5
      // 09e: lcmp
      // 09f: ifge 1c0
      // 0a2: ifnonnull 1bf
      // 0a5: aload 14
      // 0a7: aload 15
      // 0a9: lload 10
      // 0ab: bipush 3
      // 0ac: anewarray 4
      // 0af: dup_x2
      // 0b0: dup_x2
      // 0b1: pop
      // 0b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b5: bipush 2
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: bipush 1
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: bipush 0
      // 0c0: swap
      // 0c1: aastore
      // 0c2: ldc2_w -7171735568126091196
      // 0c5: lload 5
      // 0c7: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 12
      // 0ce: ifnonnull 1f2
      // 0d1: goto 0df
      // 0d4: ldc2_w -7170182721983818288
      // 0d7: lload 5
      // 0d9: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: ifne 195
      // 0e2: goto 0f0
      // 0e5: ldc2_w -7170182721983818288
      // 0e8: lload 5
      // 0ea: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 15
      // 0f2: aload 16
      // 0f4: lload 10
      // 0f6: bipush 3
      // 0f7: anewarray 4
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 2
      // 101: swap
      // 102: aastore
      // 103: dup_x1
      // 104: swap
      // 105: bipush 1
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: bipush 0
      // 10b: swap
      // 10c: aastore
      // 10d: ldc2_w -7171735568126091196
      // 110: lload 5
      // 112: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: aload 12
      // 119: ifnonnull 1e7
      // 11c: goto 12a
      // 11f: ldc2_w -7170182721983818288
      // 122: lload 5
      // 124: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: ifne 195
      // 12d: goto 13b
      // 130: ldc2_w -7170182721983818288
      // 133: lload 5
      // 135: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 0
      // 13c: aload 14
      // 13e: aload 15
      // 140: lload 8
      // 142: aload 16
      // 144: bipush 4
      // 145: anewarray 4
      // 148: dup_x1
      // 149: swap
      // 14a: bipush 3
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 153: bipush 2
      // 154: swap
      // 155: aastore
      // 156: dup_x1
      // 157: swap
      // 158: bipush 1
      // 159: swap
      // 15a: aastore
      // 15b: dup_x1
      // 15c: swap
      // 15d: bipush 0
      // 15e: swap
      // 15f: aastore
      // 160: ldc2_w -7170811162329992757
      // 163: lload 5
      // 165: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: invokestatic java/lang/Math.abs (D)D
      // 16d: ldc2_w 1.0E-10
      // 170: dcmpg
      // 171: aload 12
      // 173: ifnonnull 1e7
      // 176: goto 184
      // 179: ldc2_w -7170182721983818288
      // 17c: lload 5
      // 17e: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: ifgt 1e8
      // 187: goto 195
      // 18a: ldc2_w -7170182721983818288
      // 18d: lload 5
      // 18f: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: aload 7
      // 197: aload 3
      // 198: iload 13
      // 19a: iaload
      // 19b: bipush 1
      // 19c: anewarray 4
      // 19f: dup_x1
      // 1a0: swap
      // 1a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a4: bipush 0
      // 1a5: swap
      // 1a6: aastore
      // 1a7: ldc2_w -7170865894194270770
      // 1aa: lload 5
      // 1ac: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: goto 1bf
      // 1b4: ldc2_w -7170182721983818288
      // 1b7: lload 5
      // 1b9: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: aload 3
      // 1c0: iload 4
      // 1c2: iload 13
      // 1c4: bipush 3
      // 1c5: anewarray 4
      // 1c8: dup_x1
      // 1c9: swap
      // 1ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1cd: bipush 2
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d5: bipush 1
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: bipush 0
      // 1db: swap
      // 1dc: aastore
      // 1dd: ldc2_w -7170543204674556658
      // 1e0: lload 5
      // 1e2: invokedynamic û (Ljava/lang/Object;JJ)I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: ireturn
      // 1e8: iinc 13 1
      // 1eb: aload 12
      // 1ed: ifnull 056
      // 1f0: iload 4
      // 1f2: ireturn
      // try (88 -> 116): 117 a/Pl
      // try (89 -> 122): 123 a/Pl
      // try (121 -> 154): 155 a/Pl
      // try (127 -> 160): 161 a/Pl
      // try (159 -> 202): 203 a/Pl
      // try (165 -> 208): 209 a/Pl
      // try (207 -> 228): 229 a/Pl
   }

   private static int M(Object[] var0) {
      int[] var2 = (int[])var0[0];
      int var3 = (Integer)var0[1];
      int var1 = (Integer)var0[2];
      System.arraycopy(var2, var1 + 1, var2, var1, var3 - var1 - 1);
      return var3 - 1;
   }

   private List m(Object[] var1) {
      byte var4 = (Boolean)var1[1];
      long var2 = (Long)var1[2];
      var2 = b ^ var2;
      long var6 = var2 ^ 8124827294787L;
      int[] var10000 = b<"û">(-5197341288759260972L, var2);
      ArrayList var9 = new ArrayList((List)var1[0]);
      int[] var8 = var10000;

      label30: {
         label29: {
            try {
               double var14;
               var13 = (var14 = b<"û">(new Object[]{var6, var9}, -5205401099391892404L, var2) - 0.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
               if (var8 != null) {
                  break label30;
               }

               if (var13 > 0) {
                  break label29;
               }
            } catch (Pl var11) {
               throw b<"û">(var11, -5204468791547986328L, var2);
            }

            var13 = 0;
            break label30;
         }

         var13 = 1;
      }

      try {
         if (var13 != var4) {
            Collections.reverse(var9);
         }

         return var9;
      } catch (Pl var10) {
         throw b<"û">(var10, -5204468791547986328L, var2);
      }
   }

   private boolean M(Object[] param1) {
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
      // 004: checkcast a/pL
      // 007: astore 2
      // 008: dup
      // 009: bipush 3
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 6
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast a/pL
      // 019: astore 3
      // 01a: dup
      // 01b: bipush 0
      // 01c: aaload
      // 01d: checkcast a/pL
      // 020: astore 4
      // 022: dup
      // 023: bipush 4
      // 024: aaload
      // 025: checkcast a/pL
      // 028: astore 5
      // 02a: pop
      // 02b: getstatic a/DG.b J
      // 02e: lload 6
      // 030: lxor
      // 031: lstore 6
      // 033: lload 6
      // 035: dup2
      // 036: ldc2_w 42541101298192
      // 039: lxor
      // 03a: lstore 8
      // 03c: dup2
      // 03d: ldc2_w 24684259533779
      // 040: lxor
      // 041: lstore 10
      // 043: pop2
      // 044: ldc2_w -110334345027206797
      // 047: lload 6
      // 049: invokedynamic û (JJ)[I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: astore 12
      // 050: aload 4
      // 052: aload 3
      // 053: lload 10
      // 055: bipush 3
      // 056: anewarray 4
      // 059: dup_x2
      // 05a: dup_x2
      // 05b: pop
      // 05c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05f: bipush 2
      // 060: swap
      // 061: aastore
      // 062: dup_x1
      // 063: swap
      // 064: bipush 1
      // 065: swap
      // 066: aastore
      // 067: dup_x1
      // 068: swap
      // 069: bipush 0
      // 06a: swap
      // 06b: aastore
      // 06c: ldc2_w -114893079767874981
      // 06f: lload 6
      // 071: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: aload 12
      // 078: ifnonnull 16b
      // 07b: ifne 16a
      // 07e: goto 08c
      // 081: ldc2_w -116717658299910193
      // 084: lload 6
      // 086: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 4
      // 08e: aload 5
      // 090: lload 10
      // 092: bipush 3
      // 093: anewarray 4
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09c: bipush 2
      // 09d: swap
      // 09e: aastore
      // 09f: dup_x1
      // 0a0: swap
      // 0a1: bipush 1
      // 0a2: swap
      // 0a3: aastore
      // 0a4: dup_x1
      // 0a5: swap
      // 0a6: bipush 0
      // 0a7: swap
      // 0a8: aastore
      // 0a9: ldc2_w -114893079767874981
      // 0ac: lload 6
      // 0ae: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: aload 12
      // 0b5: ifnonnull 16b
      // 0b8: goto 0c6
      // 0bb: ldc2_w -116717658299910193
      // 0be: lload 6
      // 0c0: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: ifne 16a
      // 0c9: goto 0d7
      // 0cc: ldc2_w -116717658299910193
      // 0cf: lload 6
      // 0d1: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 2
      // 0d8: aload 3
      // 0d9: lload 10
      // 0db: bipush 3
      // 0dc: anewarray 4
      // 0df: dup_x2
      // 0e0: dup_x2
      // 0e1: pop
      // 0e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e5: bipush 2
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x1
      // 0e9: swap
      // 0ea: bipush 1
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: bipush 0
      // 0f0: swap
      // 0f1: aastore
      // 0f2: ldc2_w -114893079767874981
      // 0f5: lload 6
      // 0f7: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: aload 12
      // 0fe: ifnonnull 16b
      // 101: goto 10f
      // 104: ldc2_w -116717658299910193
      // 107: lload 6
      // 109: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: ifne 16a
      // 112: goto 120
      // 115: ldc2_w -116717658299910193
      // 118: lload 6
      // 11a: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: aload 2
      // 121: aload 5
      // 123: lload 10
      // 125: bipush 3
      // 126: anewarray 4
      // 129: dup_x2
      // 12a: dup_x2
      // 12b: pop
      // 12c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12f: bipush 2
      // 130: swap
      // 131: aastore
      // 132: dup_x1
      // 133: swap
      // 134: bipush 1
      // 135: swap
      // 136: aastore
      // 137: dup_x1
      // 138: swap
      // 139: bipush 0
      // 13a: swap
      // 13b: aastore
      // 13c: ldc2_w -114893079767874981
      // 13f: lload 6
      // 141: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 12
      // 148: ifnonnull 16b
      // 14b: goto 159
      // 14e: ldc2_w -116717658299910193
      // 151: lload 6
      // 153: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: ifeq 16c
      // 15c: goto 16a
      // 15f: ldc2_w -116717658299910193
      // 162: lload 6
      // 164: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: bipush 0
      // 16b: ireturn
      // 16c: aload 0
      // 16d: aload 4
      // 16f: aload 2
      // 170: lload 8
      // 172: aload 3
      // 173: bipush 4
      // 174: anewarray 4
      // 177: dup_x1
      // 178: swap
      // 179: bipush 3
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x2
      // 17d: dup_x2
      // 17e: pop
      // 17f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 182: bipush 2
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: bipush 1
      // 188: swap
      // 189: aastore
      // 18a: dup_x1
      // 18b: swap
      // 18c: bipush 0
      // 18d: swap
      // 18e: aastore
      // 18f: ldc2_w -116222672774605868
      // 192: lload 6
      // 194: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: dstore 13
      // 19b: aload 0
      // 19c: aload 4
      // 19e: aload 2
      // 19f: lload 8
      // 1a1: aload 5
      // 1a3: bipush 4
      // 1a4: anewarray 4
      // 1a7: dup_x1
      // 1a8: swap
      // 1a9: bipush 3
      // 1aa: swap
      // 1ab: aastore
      // 1ac: dup_x2
      // 1ad: dup_x2
      // 1ae: pop
      // 1af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b2: bipush 2
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x1
      // 1b6: swap
      // 1b7: bipush 1
      // 1b8: swap
      // 1b9: aastore
      // 1ba: dup_x1
      // 1bb: swap
      // 1bc: bipush 0
      // 1bd: swap
      // 1be: aastore
      // 1bf: ldc2_w -116222672774605868
      // 1c2: lload 6
      // 1c4: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: dstore 15
      // 1cb: aload 0
      // 1cc: aload 3
      // 1cd: aload 5
      // 1cf: lload 8
      // 1d1: aload 4
      // 1d3: bipush 4
      // 1d4: anewarray 4
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: bipush 3
      // 1da: swap
      // 1db: aastore
      // 1dc: dup_x2
      // 1dd: dup_x2
      // 1de: pop
      // 1df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e2: bipush 2
      // 1e3: swap
      // 1e4: aastore
      // 1e5: dup_x1
      // 1e6: swap
      // 1e7: bipush 1
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x1
      // 1eb: swap
      // 1ec: bipush 0
      // 1ed: swap
      // 1ee: aastore
      // 1ef: ldc2_w -116222672774605868
      // 1f2: lload 6
      // 1f4: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: dstore 17
      // 1fb: aload 0
      // 1fc: aload 3
      // 1fd: aload 5
      // 1ff: lload 8
      // 201: aload 2
      // 202: bipush 4
      // 203: anewarray 4
      // 206: dup_x1
      // 207: swap
      // 208: bipush 3
      // 209: swap
      // 20a: aastore
      // 20b: dup_x2
      // 20c: dup_x2
      // 20d: pop
      // 20e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 211: bipush 2
      // 212: swap
      // 213: aastore
      // 214: dup_x1
      // 215: swap
      // 216: bipush 1
      // 217: swap
      // 218: aastore
      // 219: dup_x1
      // 21a: swap
      // 21b: bipush 0
      // 21c: swap
      // 21d: aastore
      // 21e: ldc2_w -116222672774605868
      // 221: lload 6
      // 223: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: dstore 19
      // 22a: dload 13
      // 22c: lload 6
      // 22e: lconst_1
      // 22f: lcmp
      // 230: ifle 263
      // 233: aload 12
      // 235: ifnonnull 263
      // 238: dload 15
      // 23a: dmul
      // 23b: ldc2_w -1.0E-10
      // 23e: dcmpg
      // 23f: ifge 281
      // 242: goto 250
      // 245: ldc2_w -116717658299910193
      // 248: lload 6
      // 24a: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: athrow
      // 250: dload 17
      // 252: dload 19
      // 254: dmul
      // 255: goto 263
      // 258: ldc2_w -116717658299910193
      // 25b: lload 6
      // 25d: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: athrow
      // 263: ldc2_w -1.0E-10
      // 266: dcmpg
      // 267: aload 12
      // 269: ifnonnull 27e
      // 26c: ifge 281
      // 26f: goto 27d
      // 272: ldc2_w -116717658299910193
      // 275: lload 6
      // 277: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: athrow
      // 27d: bipush 1
      // 27e: goto 282
      // 281: bipush 0
      // 282: ireturn
      // try (46 -> 74): 75 a/Pl
      // try (73 -> 106): 107 a/Pl
      // try (79 -> 112): 113 a/Pl
      // try (111 -> 144): 145 a/Pl
      // try (117 -> 150): 151 a/Pl
      // try (149 -> 182): 183 a/Pl
      // try (155 -> 188): 189 a/Pl
      // try (327 -> 339): 340 a/Pl
      // try (334 -> 347): 348 a/Pl
      // try (352 -> 357): 358 a/Pl
   }

   private double u(Object[] var1) {
      List var2 = (List)var1[1];
      long var3 = (Long)var1[0];
      var3 = b ^ var3;
      long var10001 = var3 ^ 27453397339842L;
      int var5 = (int)((var3 ^ 27453397339842L) >>> 48);
      int var6 = (int)((var3 ^ 27453397339842L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      short var10003 = (short)var5;
      Object[] var10007 = new Object[]{null, null, null, Integer.valueOf((short)var7)};
      var10007[2] = var6;
      var10007[1] = Integer.valueOf(var10003);
      var10007[0] = var2;
      return b<"z">((pL)var2.get(b<"z">(this, var10007, 8872169840677804470L, var3)), 8872232167224709518L, var3);
   }

   private int X(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/util/List
      // 011: astore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Integer
      // 018: invokevirtual java/lang/Integer.intValue ()I
      // 01b: istore 4
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 5
      // 028: pop
      // 029: iload 2
      // 02a: i2l
      // 02b: bipush 48
      // 02d: lshl
      // 02e: iload 4
      // 030: i2l
      // 031: bipush 32
      // 033: lshl
      // 034: bipush 16
      // 036: lushr
      // 037: lor
      // 038: iload 5
      // 03a: i2l
      // 03b: bipush 48
      // 03d: lshl
      // 03e: bipush 48
      // 040: lushr
      // 041: lor
      // 042: getstatic a/DG.b J
      // 045: lxor
      // 046: lstore 6
      // 048: ldc2_w -5904175030305976037
      // 04b: lload 6
      // 04d: invokedynamic û (JJ)[I bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: bipush 0
      // 053: istore 9
      // 055: astore 8
      // 057: bipush 1
      // 058: istore 10
      // 05a: iload 10
      // 05c: aload 3
      // 05d: invokeinterface java/util/List.size ()I 1
      // 062: if_icmpge 150
      // 065: aload 3
      // 066: iload 10
      // 068: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 06d: checkcast a/pL
      // 070: astore 11
      // 072: aload 3
      // 073: iload 9
      // 075: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 07a: checkcast a/pL
      // 07d: astore 12
      // 07f: aload 11
      // 081: ldc2_w -5904307845348473695
      // 084: lload 6
      // 086: invokedynamic z (Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 12
      // 08d: ldc2_w -5904307845348473695
      // 090: lload 6
      // 092: invokedynamic z (Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: dcmpl
      // 098: aload 8
      // 09a: iload 2
      // 09b: iflt 0a3
      // 09e: ifnonnull 152
      // 0a1: aload 8
      // 0a3: ifnonnull 146
      // 0a6: goto 0b4
      // 0a9: ldc2_w -5906050346441644121
      // 0ac: lload 6
      // 0ae: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: ifgt 144
      // 0b7: goto 0c5
      // 0ba: ldc2_w -5906050346441644121
      // 0bd: lload 6
      // 0bf: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 11
      // 0c7: ldc2_w -5904307845348473695
      // 0ca: lload 6
      // 0cc: invokedynamic z (Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: aload 12
      // 0d3: ldc2_w -5904307845348473695
      // 0d6: lload 6
      // 0d8: invokedynamic z (Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: iload 5
      // 0df: iflt 12d
      // 0e2: aload 8
      // 0e4: ifnonnull 12d
      // 0e7: goto 0f5
      // 0ea: ldc2_w -5906050346441644121
      // 0ed: lload 6
      // 0ef: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: dcmpl
      // 0f6: ifne 148
      // 0f9: goto 107
      // 0fc: ldc2_w -5906050346441644121
      // 0ff: lload 6
      // 101: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 11
      // 109: ldc2_w -5904036886243604189
      // 10c: lload 6
      // 10e: invokedynamic z (Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: aload 12
      // 115: ldc2_w -5904036886243604189
      // 118: lload 6
      // 11a: invokedynamic z (Ljava/lang/Object;JJ)D bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: goto 12d
      // 122: ldc2_w -5906050346441644121
      // 125: lload 6
      // 127: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: dcmpg
      // 12e: aload 8
      // 130: ifnonnull 146
      // 133: ifge 148
      // 136: goto 144
      // 139: ldc2_w -5906050346441644121
      // 13c: lload 6
      // 13e: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/DG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: iload 10
      // 146: istore 9
      // 148: iinc 10 1
      // 14b: aload 8
      // 14d: ifnull 05a
      // 150: iload 9
      // 152: ireturn
      // try (68 -> 83): 84 a/Pl
      // try (81 -> 89): 90 a/Pl
      // try (88 -> 106): 107 a/Pl
      // try (94 -> 113): 114 a/Pl
      // try (111 -> 126): 127 a/Pl
      // try (131 -> 135): 136 a/Pl
   }

   private double W(Object[] var1) {
      long var3 = (Long)var1[2];
      pL var6 = (pL)var1[0];
      var3 = b ^ var3;
      return b<"z">(b<"z">((pL)var1[1], var6, 1701139271360145105L, var3), b<"z">((pL)var1[3], var6, 1701139271360145105L, var3), 1700596330488684502L, var3);
   }

   static {
      a();
      long var0 = b ^ 38629120364004L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "ØóH`ãôÞ¡\\±+¤N´d\fj¨\u0090µ\u0094þ\u001c$0Téä I\u008d+l\u001c\u0002\u0093Z\\WÃ\u008fÎ£L2\u0015\u0007-K®\u0006{\u000e,.\u0010L©\u001b\u0092µwÈ¡¶[ZÜ#ãHÊ\u009b";
      int var8 = "ØóH`ãôÞ¡\\±+¤N´d\fj¨\u0090µ\u0094þ\u001c$0Téä I\u008d+l\u001c\u0002\u0093Z\\WÃ\u008fÎ£L2\u0015\u0007-K®\u0006{\u000e,.\u0010L©\u001b\u0092µwÈ¡¶[ZÜ#ãHÊ\u009b"
         .length();
      char var5 = 24;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var15 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var15;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new ConcurrentHashMap();

            label25: {
               try {
                  if (!DG.class.desiredAssertionStatus()) {
                     var13 = true;
                     break label25;
                  }
               } catch (Pl var11) {
                  throw a(var11);
               }

               var13 = false;
            }

            j = var13;
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19716;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/DG", var11);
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
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/DG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 63;
         case 1 -> 15;
         case 2 -> 5;
         case 3 -> 11;
         case 4 -> 55;
         case 5 -> 46;
         case 6 -> 17;
         case 7 -> 60;
         case 8 -> 25;
         case 9 -> 8;
         case 10 -> 30;
         case 11 -> 47;
         case 12 -> 29;
         case 13 -> 39;
         case 14 -> 57;
         case 15 -> 43;
         case 16 -> 53;
         case 17 -> 42;
         case 18 -> 27;
         case 19 -> 14;
         case 20 -> 26;
         case 21 -> 28;
         case 22 -> 3;
         case 23 -> 24;
         case 24 -> 4;
         case 25 -> 10;
         case 26 -> 16;
         case 27 -> 18;
         case 28 -> 38;
         case 29 -> 56;
         case 30 -> 48;
         case 31 -> 20;
         case 32 -> 37;
         case 33 -> 51;
         case 34 -> 21;
         case 35 -> 1;
         case 36 -> 35;
         case 37 -> 12;
         case 38 -> 13;
         case 39 -> 62;
         case 40 -> 33;
         case 41 -> 58;
         case 42 -> 23;
         case 43 -> 9;
         case 44 -> 34;
         case 45 -> 45;
         case 46 -> 49;
         case 47 -> 36;
         case 48 -> 0;
         case 49 -> 19;
         case 50 -> 50;
         case 51 -> 2;
         case 52 -> 40;
         case 53 -> 22;
         case 54 -> 44;
         case 55 -> 54;
         case 56 -> 7;
         case 57 -> 6;
         case 58 -> 41;
         case 59 -> 59;
         case 60 -> 61;
         case 61 -> 52;
         case 62 -> 31;
         default -> 32;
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
      f[0] = "c`q\u0014";
      f[1] = "_\"\u0007g";
      f[2] = "6\u001a\f.";
      f[3] = "l\u0019J~W1\u00199AqF~x7JzB$\f";
      f[4] = double.class;
      g[4] = "java/lang/Double";
      f[5] = "td!B}G\u0001D*Ml\b`J!FhR\u0014";
      f[6] = "\t\u0015:\u0004Vz\u0017\u001d K4f\u0010\u0000";
      f[7] = "\u0019\u0006cFa\u0017l&hIpX\r(cBt\u0002y";
      f[8] = "\u007f ";
      f[9] = "n\u0010\u0012p\u0001y\u001b0\u0019\u007f\u00106z>\u0012t\u0014l\u000e";
      f[10] = "\u001e|nz";
      f[11] = int.class;
      g[11] = "java/lang/Integer";
      f[12] = "(\n\u001c\u007f\u0004|]*\u0017p\u00153<$\u001c{\u0011iH";
      f[13] = boolean.class;
      g[13] = "java/lang/Boolean";
      f[14] = "yEz)";
      f[15] = "\u0017T";
      f[16] = "\u000fpOW\u0018!zPDX\tn\u001b^OS\r4o";
      f[17] = "m\u0013%v\u007f~\u00183.yn1y=%rjk\r";
      f[18] = "\u0014}6RW4a]=]F{\u0000S6VB!t";
      f[19] = " _\u0013\u0018";
      f[20] = "U\u0005`&\u0018M %k)\t\u0002A+`\"\rX5";
      f[21] = " [P\u00111XU{[\u001e \u00174uP\u0015$M@";
      f[22] = "q(^Zy\u000b\u0004\bUUhDe\u0006^^l\u001e\u0011";
      f[23] = "d\u0015Y6\u001c3\u00115R9\r|p;Y2\t&\u0004";
      f[24] = "\u0000|y@_\u0000u\\rONO\u0014RyDJ\u0015`";
      f[25] = "\tt.@\u0000;|T%O\u0011t\u001dZ.D\u0015.i";
      f[26] = "h\u007fk\b";
      f[27] = "\u001f1z0D8j\u0011q?Uw\u000b\u001fz4Q-\u007f";
      f[28] = void.class;
      g[28] = "java/lang/Void";
      f[29] = ";\u0001C?owN!H0~8//C;zb[";
      f[30] = "|m~\u001ch>\tMu\u0013yqhC~\u0018}+\u001c";
      f[31] = "\u001eiSxR[kIXwC\u0014\nGS|GN~";
      f[32] = long.class;
      g[32] = "java/lang/Long";
      f[33] = "\u001dU\t\u0000m'hu\u0002\u000f|h\t{\t\u0004x2}";
      f[34] = "\u007ff\u007f@7^\nFtO&\u0011kH\u007fD\"K\u001f";
      f[35] = "\u00040\u0014u\fM\u000f?\u0005:mC\u00044\u0001`";
      f[36] = ">\u001bva2;a\u001a4\u001c9D>\u0010ka,#`Sfb^x1[|m<66\u00194\u001c";
      f[37] = "rlw~\r\n-m5\u0003\bu-uca\u0005\u0018%r4iaL}zgg\fDz-o\u0003";
      f[38] = "q~zmQRqh!<3kH`;oNX/>xbM*uz#=Y\u0011tl8m3";
      f[39] = "cMQ]kU<L\u0013 X*cFL]uM=\u0005A^\u0007\u0015{\f\u001b\u0018}U;\f\u0018 ";
      f[40] = "xn\u0018\u0006S9'oZ{zFxe\u0005\u0006M!&&\b\u0005?y`/RCE9 /Q{";
      f[41] = "\u000f\u0000F\u001d@S\u001eBNJ2@nVY\u001eO]\t\b\u001a\u0013L/_\nP\u001aI]\u0010J\u001e\u00102";
      f[42] = "md*:?\u00182ehG6gmo7:!\u00003,:9SXu%`\u007f)\u00185%cG";
      f[43] = "f.Lc\u000e2l;Lepb\n-F<Jr4'S<L\f1,L=\n72*\u0012)p";
      f[44] = "\u001d@ud2@BA7\u0019\u0001?\u001dKhd,XC\beg^\u0004\u0016Ucce\u0007\u0010\u000bw\u0019";
      f[45] = "hr]\u001e9|hd\u0006O[NQo\f\u00130><c\u0006\rk\u0004mcW\u000b*f#d\u0015C[88:\u001f\u00029v?xWs";
      f[46] = "!\u001b\u0011~60|\u0012\u0016=O#yp\u0013}~c&\nS=~`\u001e";
      f[47] = "\u00073M=n\u0018Z:J~\u0017\u000bfXO>&K\u0000\"\u000f~&H8";
      f[48] = "\u0018\u000be\u0016~,\u0018\u001d>G\u001c\r!\u0015$\u0014a&FKg\u0019bT\u0010I-\u0010g&_\tc\u001a\u001c";
      f[49] = "J\u000bO\u0003E\r@\u001eO\u0005;O&_G\\_I\u001d\\A\u0002K3J\u000bO\u0003E\r@\u001eO\u0005;";
      f[50] = "`~/\u000e)$jk/\bW]\f}%Qmd2w0Qk\u001a7|/P-!4zqDW";
      f[51] = "rSe47Wc\u0011mcED\u0013\u0005z78Yt[9:;+q\u00070&;\u0014o\u001fl>E";
      f[52] = "T\u001c}8\u0010=\u000b\u001d?E6BT\u0017`8\u000e%\nTm;|~[\\w4\u001e0\\\u001e?E";
      f[53] = "H\rL\u000fK\u001d\u0015\u0004KL2\u000e-fN\f\u0003NO\u001c\u000eL\u0003Mw";
      f[54] = "\u0005LJ6BkZM\bKS\u0014\u0005GW6\\s[\u0004Z5./\u000eY\\1\u0015,\b\u0007HK";
      f[55] = "%,\"iY?%:y8;!\u001c2ckF5{l fEG'9}`A|$?#t;";
      f[56] = "tk\u001b7\u001bV+jYJ\u0012)t`\u00067\u0005N*#\u000b4w\u0015{+\u0011;\u0015[|iYJ";
      f[57] = "Hhj\\ \u0010\u0017i(!%oHcw\\>\b\u0016 z_L^\u0014jsZ>\u0011T$y!";
      f[58] = "\u0007`XH=\u001b\ruXNCfkcR\u0017y[UiG\u0017\u007f%\u0007`XH=\u001b\ruXNC";
      f[59] = "kuv.4\u001e4t4S\u0006ak~k.*\u00065=f-X]d5|\":\u0013cw4S";
      f[60] = "\u0000d%\u0007S>\nq%\u0001-dlg/X\u0017~Rm:X\u0011\u0000\u0000d%\u0007S>\nq%\u0001-";
      f[61] = "\u0015!oeO\bJ -\u0018sw\u0015*reQ\u0010Ki\u007ff#H\r`% Y\bM`&\u0018";
      f[62] = "\u0017\u000b3S?#\u001d\u001e3UAcFdm\u0004$y\u0001_n\u0002zm{";
      f[63] = "am?f\u0012Ca{d7pyXs~d\rI?-=i\u000e;i/w`\u000bI&o9jp";
      f[64] = "d`\u0018\b.\u000f'*\u001a\bO\u001cUy\t[$Soa\u0010\u0006~l";
      f[65] = "vti'Il)u+Z`\u0013v\u007ft'Wt(<y$%\"*vp!Wmj8zZ";
      f[66] = "\u0007${DfS\r1{B\u0018\u0013'K%\u0013}\t\u0011p&\u0015#\u001dk";
      f[67] = "\u0016U:\u0007\t\u0013ITxz\u000bl\u0016^'\u0007\u0017\u000bH\u001d*\u0004eS\u000e\u0014pB\u001f\u0013N\u0014sz";
      f[68] = "lN\u0018|\u001f.lXC-}\u0010UPY~\u0000$2\u000e\u001as\u0003Vd\fPz\u0006$+L\u001ep}";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, DG.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(2502134350664872L, 0L);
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
      Object var5 = f[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2502134350664872L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(2502134350664872L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'w' && var8 != 217 && var8 != 'T' && var8 != 'd') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 251) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'w') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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
         throw new RuntimeException("a/DG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
