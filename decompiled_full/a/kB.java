package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class kB implements CP7, Rn {
   private final DV S;
   private final n_ t;
   private final @Nullable Consumer<So> Q;
   private final r9 b;
   private final CJy o;
   private static final long a = odd.Wq(MethodHandles.lookup().lookupClass());
   private static final String d;
   private static final Object[] g = new Object[7];
   private static final String[] h = new String[7];

   public kB(DV param1, n_ param2, @Nullable Object param3, @Nullable Consumer<So> param4, r9 param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/kB.a J
      // 03: ldc2_w 131986839952780
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w 3239666074505661272
      // 0c: lload 6
      // 0e: invokedynamic ë (JJ)[La/AY; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: aload 8
      // 17: aload 0
      // 18: invokespecial java/lang/Object.<init> ()V
      // 1b: ifnull 8c
      // 1e: aload 2
      // 1f: invokevirtual a/n_.r ()La/KV;
      // 22: getstatic a/KV.n La/KV;
      // 25: if_acmpeq 61
      // 28: aload 2
      // 29: invokevirtual a/n_.r ()La/KV;
      // 2c: getstatic a/KV.p La/KV;
      // 2f: if_acmpeq 61
      // 32: goto 40
      // 35: ldc2_w 3239607152686166634
      // 38: lload 6
      // 3a: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: new java/lang/IllegalArgumentException
      // 43: dup
      // 44: aload 2
      // 45: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 48: aload 2
      // 49: invokevirtual a/n_.r ()La/KV;
      // 4c: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 4f: pop
      // 50: pop
      // 51: aconst_null
      // 52: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 55: athrow
      // 56: ldc2_w 3239607152686166634
      // 59: lload 6
      // 5b: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 0
      // 62: aload 1
      // 63: putfield a/kB.S La/DV;
      // 66: aload 0
      // 67: aload 2
      // 68: putfield a/kB.t La/n_;
      // 6b: aload 0
      // 6c: aload 4
      // 6e: putfield a/kB.Q Ljava/util/function/Consumer;
      // 71: aload 0
      // 72: aload 5
      // 74: putfield a/kB.b La/r9;
      // 77: aload 0
      // 78: getstatic a/kB.d Ljava/lang/String;
      // 7b: aconst_null
      // 7c: aload 1
      // 7d: new a/bV
      // 80: dup
      // 81: aload 2
      // 82: aload 3
      // 83: invokespecial a/bV.<init> (La/n_;Ljava/lang/Object;)V
      // 86: invokestatic a/CJy.r (Ljava/lang/String;La/CPx;La/DV;Ljava/lang/Object;)La/CJy;
      // 89: putfield a/kB.o La/CJy;
      // 8c: return
      // try (12 -> 20): 21 java/lang/IllegalArgumentException
      // try (16 -> 37): 37 java/lang/IllegalArgumentException
   }

   public CJy f() {
      return this.o;
   }

   @Override
   public CEE C() {
      return new EX(this);
   }

   static int E(Object[] param0) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Boolean
      // 011: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 014: istore 4
      // 016: pop
      // 017: getstatic a/kB.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: bipush 0
      // 01e: istore 6
      // 020: ldc2_w -9144559550585968966
      // 023: lload 2
      // 024: invokedynamic ë (JJ)[La/AY; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 0
      // 02a: bipush 0
      // 02b: aaload
      // 02c: checkcast java/util/List
      // 02f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 034: astore 7
      // 036: astore 5
      // 038: aload 7
      // 03a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 03f: ifeq 123
      // 042: aload 7
      // 044: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 049: checkcast a/r9
      // 04c: astore 8
      // 04e: aload 8
      // 050: invokeinterface a/r9.x ()I 1
      // 055: aload 5
      // 057: lconst_1
      // 058: lload 2
      // 059: lcmp
      // 05a: ifgt 062
      // 05d: ifnull 12b
      // 060: aload 5
      // 062: lload 2
      // 063: lconst_1
      // 064: lcmp
      // 065: ifle 09e
      // 068: ifnull 09c
      // 06b: goto 078
      // 06e: ldc2_w -9144839271913496696
      // 071: lload 2
      // 072: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: ifne 09a
      // 07b: goto 088
      // 07e: ldc2_w -9144839271913496696
      // 081: lload 2
      // 082: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 5
      // 08a: ifnonnull 038
      // 08d: goto 09a
      // 090: ldc2_w -9144839271913496696
      // 093: lload 2
      // 094: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: iload 4
      // 09c: aload 5
      // 09e: ifnull 11c
      // 0a1: ifeq 112
      // 0a4: goto 0b1
      // 0a7: ldc2_w -9144839271913496696
      // 0aa: lload 2
      // 0ab: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: iload 6
      // 0b3: aload 5
      // 0b5: ifnull 11c
      // 0b8: goto 0c5
      // 0bb: ldc2_w -9144839271913496696
      // 0be: lload 2
      // 0bf: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: ifle 112
      // 0c8: goto 0d5
      // 0cb: ldc2_w -9144839271913496696
      // 0ce: lload 2
      // 0cf: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: iload 6
      // 0d7: iload 6
      // 0d9: aload 5
      // 0db: ifnull 10b
      // 0de: goto 0eb
      // 0e1: ldc2_w -9144839271913496696
      // 0e4: lload 2
      // 0e5: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: bipush 1
      // 0ec: iand
      // 0ed: ifne 10e
      // 0f0: goto 0fd
      // 0f3: ldc2_w -9144839271913496696
      // 0f6: lload 2
      // 0f7: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: bipush 2
      // 0fe: goto 10b
      // 101: ldc2_w -9144839271913496696
      // 104: lload 2
      // 105: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: goto 10f
      // 10e: bipush 3
      // 10f: iadd
      // 110: istore 6
      // 112: iload 6
      // 114: aload 8
      // 116: invokeinterface a/r9.x ()I 1
      // 11b: iadd
      // 11c: istore 6
      // 11e: aload 5
      // 120: ifnonnull 038
      // 123: lconst_1
      // 124: lload 2
      // 125: lcmp
      // 126: ifgt 038
      // 129: iload 6
      // 12b: ireturn
      // try (37 -> 51): 52 java/lang/IllegalArgumentException
      // try (45 -> 57): 58 java/lang/IllegalArgumentException
      // try (56 -> 64): 65 java/lang/IllegalArgumentException
      // try (70 -> 73): 74 java/lang/IllegalArgumentException
      // try (72 -> 81): 82 java/lang/IllegalArgumentException
      // try (78 -> 87): 88 java/lang/IllegalArgumentException
      // try (86 -> 96): 97 java/lang/IllegalArgumentException
      // try (92 -> 104): 105 java/lang/IllegalArgumentException
      // try (101 -> 110): 111 java/lang/IllegalArgumentException
   }

   static void M(Object[] param0) {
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
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 1
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/util/function/ObjIntConsumer
      // 01c: astore 3
      // 01d: pop
      // 01e: getstatic a/kB.a J
      // 021: lload 1
      // 022: lxor
      // 023: lstore 1
      // 024: aconst_null
      // 025: astore 7
      // 027: ldc2_w -6119056160220459847
      // 02a: lload 1
      // 02b: invokedynamic ë (JJ)[La/AY; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: bipush 0
      // 031: istore 8
      // 033: astore 6
      // 035: aload 0
      // 036: bipush 1
      // 037: aaload
      // 038: checkcast java/util/List
      // 03b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 040: astore 9
      // 042: aload 9
      // 044: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 049: ifeq 165
      // 04c: aload 9
      // 04e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 053: checkcast a/r9
      // 056: astore 10
      // 058: aload 10
      // 05a: invokeinterface a/r9.x ()I 1
      // 05f: lload 1
      // 060: lconst_1
      // 061: lcmp
      // 062: ifle 08e
      // 065: aload 6
      // 067: ifnull 08e
      // 06a: ifne 08c
      // 06d: goto 07a
      // 070: ldc2_w -6119195090305682037
      // 073: lload 1
      // 074: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 6
      // 07c: ifnonnull 042
      // 07f: goto 08c
      // 082: ldc2_w -6119195090305682037
      // 085: lload 1
      // 086: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: iload 4
      // 08e: aload 6
      // 090: ifnull 112
      // 093: ifeq 111
      // 096: goto 0a3
      // 099: ldc2_w -6119195090305682037
      // 09c: lload 1
      // 09d: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 7
      // 0a5: ifnull 111
      // 0a8: goto 0b5
      // 0ab: ldc2_w -6119195090305682037
      // 0ae: lload 1
      // 0af: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aload 3
      // 0b6: aload 7
      // 0b8: aload 7
      // 0ba: invokeinterface a/r9.x ()I 1
      // 0bf: bipush 1
      // 0c0: isub
      // 0c1: aload 6
      // 0c3: ifnull 106
      // 0c6: goto 0d3
      // 0c9: ldc2_w -6119195090305682037
      // 0cc: lload 1
      // 0cd: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: invokeinterface java/util/function/ObjIntConsumer.accept (Ljava/lang/Object;I)V 3
      // 0d8: aload 3
      // 0d9: aload 10
      // 0db: bipush 0
      // 0dc: invokeinterface java/util/function/ObjIntConsumer.accept (Ljava/lang/Object;I)V 3
      // 0e1: iload 8
      // 0e3: bipush 1
      // 0e4: iand
      // 0e5: ifeq 10e
      // 0e8: goto 0f5
      // 0eb: ldc2_w -6119195090305682037
      // 0ee: lload 1
      // 0ef: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 3
      // 0f6: aload 10
      // 0f8: bipush 0
      // 0f9: goto 106
      // 0fc: ldc2_w -6119195090305682037
      // 0ff: lload 1
      // 100: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: invokeinterface java/util/function/ObjIntConsumer.accept (Ljava/lang/Object;I)V 3
      // 10b: iinc 8 1
      // 10e: iinc 8 2
      // 111: bipush 0
      // 112: istore 11
      // 114: iload 11
      // 116: aload 10
      // 118: invokeinterface a/r9.x ()I 1
      // 11d: if_icmpge 150
      // 120: aload 3
      // 121: aload 10
      // 123: iload 11
      // 125: invokeinterface java/util/function/ObjIntConsumer.accept (Ljava/lang/Object;I)V 3
      // 12a: aload 6
      // 12c: lload 1
      // 12d: lconst_0
      // 12e: lcmp
      // 12f: ifle 162
      // 132: ifnull 160
      // 135: iinc 11 1
      // 138: aload 6
      // 13a: ifnonnull 114
      // 13d: lload 1
      // 13e: lconst_0
      // 13f: lcmp
      // 140: ifle 12a
      // 143: goto 150
      // 146: ldc2_w -6119195090305682037
      // 149: lload 1
      // 14a: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: iload 8
      // 152: aload 10
      // 154: invokeinterface a/r9.x ()I 1
      // 159: iadd
      // 15a: istore 8
      // 15c: aload 10
      // 15e: astore 7
      // 160: aload 6
      // 162: ifnonnull 042
      // 165: lload 1
      // 166: lconst_1
      // 167: lcmp
      // 168: iflt 042
      // 16b: return
      // try (44 -> 53): 54 java/lang/IllegalArgumentException
      // try (52 -> 60): 61 java/lang/IllegalArgumentException
      // try (66 -> 69): 70 java/lang/IllegalArgumentException
      // try (68 -> 76): 77 java/lang/IllegalArgumentException
      // try (74 -> 89): 90 java/lang/IllegalArgumentException
      // try (81 -> 103): 104 java/lang/IllegalArgumentException
      // try (94 -> 111): 112 java/lang/IllegalArgumentException
      // try (125 -> 138): 143 java/lang/IllegalArgumentException
   }

   static {
      c();
      long var0 = a ^ 125383992483573L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u0092OVL\u0081Y<åÎ<\u009fë³v\u0004»".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      d = var5;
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 7;
         case 2 -> 46;
         case 3 -> 28;
         case 4 -> 27;
         case 5 -> 18;
         case 6 -> 23;
         case 7 -> 59;
         case 8 -> 4;
         case 9 -> 30;
         case 10 -> 56;
         case 11 -> 36;
         case 12 -> 38;
         case 13 -> 24;
         case 14 -> 13;
         case 15 -> 47;
         case 16 -> 2;
         case 17 -> 61;
         case 18 -> 49;
         case 19 -> 37;
         case 20 -> 6;
         case 21 -> 48;
         case 22 -> 15;
         case 23 -> 9;
         case 24 -> 50;
         case 25 -> 20;
         case 26 -> 25;
         case 27 -> 45;
         case 28 -> 63;
         case 29 -> 60;
         case 30 -> 62;
         case 31 -> 1;
         case 32 -> 40;
         case 33 -> 41;
         case 34 -> 8;
         case 35 -> 51;
         case 36 -> 57;
         case 37 -> 34;
         case 38 -> 29;
         case 39 -> 35;
         case 40 -> 22;
         case 41 -> 54;
         case 42 -> 14;
         case 43 -> 21;
         case 44 -> 52;
         case 45 -> 0;
         case 46 -> 42;
         case 47 -> 39;
         case 48 -> 19;
         case 49 -> 32;
         case 50 -> 12;
         case 51 -> 31;
         case 52 -> 3;
         case 53 -> 10;
         case 54 -> 16;
         case 55 -> 5;
         case 56 -> 55;
         case 57 -> 11;
         case 58 -> 17;
         case 59 -> 33;
         case 60 -> 43;
         case 61 -> 44;
         case 62 -> 53;
         default -> 26;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      g[0] = "\u0002$c\u0018";
      g[1] = "cf[2C\u001b\u0003";
      g[2] = "B/5\u0001";
      g[3] = "fhL\u0013\u001bZmg]\\|Z`l]\u0013Yw~nO\u001fPXxLB\u0011PFx`U\u001c";
      g[4] = "o@gQt\u0018dOv\u001e\u0015\u0016oDrD";
      g[5] = "\fP\u000bl\u00163ZMHh,d5\u0010W/\u001d6\u0005\u0015\u0000,A\r\u000fLJe\u0017=\n\u001bI9,";
      g[6] = "\u0007\u001c~5]n\u0004VkOo\u0002\u0017\u001ck%@=\u0015\u0015xO";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, kB.class.getClassLoader());
            g[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(286296128745723L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(286296128745723L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(286296128745723L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'I' && var8 != 254 && var8 != 214 && var8 != 202) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 235) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/kB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
