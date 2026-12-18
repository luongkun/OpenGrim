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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class i1 {
   static final int s;
   static final int z;
   static final int V;
   private final Qj[] m;
   private final @Nullable Qj[] K;
   private final t[] k;
   private final boolean Q;
   private static final long a = odd.kZ(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[37];
   private static final String[] c = new String[37];

   private i1(Qj[] var1, @Nullable Qj[] var2, t[] var3, boolean var4) {
      this.m = var1;
      this.K = var2;
      this.k = var3;
      this.Q = var4;
   }

   static i1 f(Object[] param0) {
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
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/i1.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 88615825745692
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: new java/util/ArrayList
      // 01e: dup
      // 01f: invokespecial java/util/ArrayList.<init> ()V
      // 022: astore 6
      // 024: new java/util/ArrayList
      // 027: dup
      // 028: invokespecial java/util/ArrayList.<init> ()V
      // 02b: astore 7
      // 02d: aload 7
      // 02f: aconst_null
      // 030: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 035: pop
      // 036: bipush 0
      // 037: istore 8
      // 039: aload 0
      // 03a: bipush 1
      // 03b: aaload
      // 03c: checkcast java/util/List
      // 03f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 044: astore 9
      // 046: aload 9
      // 048: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 04d: ifeq 12d
      // 050: aload 9
      // 052: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 057: checkcast a/Fr
      // 05a: astore 10
      // 05c: iload 8
      // 05e: ldc2_w 2531861758618798952
      // 061: lload 2
      // 062: lcmp
      // 063: iflt 13c
      // 066: aload 10
      // 068: lload 2
      // 069: lconst_0
      // 06a: lcmp
      // 06b: ifle 085
      // 06e: ldc2_w -6225216580406137664
      // 071: lload 2
      // 072: invokedynamic h (Ljava/lang/Object;JJ)La/Ko; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w -6226994504835933559
      // 07a: lload 2
      // 07b: invokedynamic x (JJ)La/Ko; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: if_acmpeq 0a1
      // 083: aload 10
      // 085: ldc2_w -6226225248232802842
      // 088: lload 2
      // 089: invokedynamic h (Ljava/lang/Object;JJ)La/Qj; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: instanceof a/Kp
      // 091: ifeq 0af
      // 094: goto 0a1
      // 097: ldc2_w -6226913378205195919
      // 09a: lload 2
      // 09b: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: bipush 1
      // 0a2: goto 0b0
      // 0a5: ldc2_w -6226913378205195919
      // 0a8: lload 2
      // 0a9: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: bipush 0
      // 0b0: ior
      // 0b1: istore 8
      // 0b3: lconst_1
      // 0b4: lload 2
      // 0b5: lcmp
      // 0b6: ifgt 0f0
      // 0b9: aload 10
      // 0bb: ldc2_w -6225216580406137664
      // 0be: lload 2
      // 0bf: invokedynamic h (Ljava/lang/Object;JJ)La/Ko; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w -6227070241903139184
      // 0c7: lload 2
      // 0c8: invokedynamic x (JJ)La/Ko; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: if_acmpne 0f0
      // 0d0: aload 6
      // 0d2: aload 10
      // 0d4: ldc2_w -6226225248232802842
      // 0d7: lload 2
      // 0d8: invokedynamic h (Ljava/lang/Object;JJ)La/Qj; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0e2: pop
      // 0e3: goto 127
      // 0e6: ldc2_w -6226913378205195919
      // 0e9: lload 2
      // 0ea: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 10
      // 0f2: ldc2_w -6225216580406137664
      // 0f5: lload 2
      // 0f6: invokedynamic h (Ljava/lang/Object;JJ)La/Ko; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w -6226047881082934491
      // 0fe: lload 2
      // 0ff: invokedynamic x (JJ)La/Ko; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: if_acmpne 127
      // 107: aload 7
      // 109: aload 10
      // 10b: ldc2_w -6226225248232802842
      // 10e: lload 2
      // 10f: invokedynamic h (Ljava/lang/Object;JJ)La/Qj; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 119: pop
      // 11a: goto 127
      // 11d: ldc2_w -6226913378205195919
      // 120: lload 2
      // 121: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: lload 2
      // 128: lconst_1
      // 129: lcmp
      // 12a: ifgt 046
      // 12d: aload 6
      // 12f: invokeinterface java/util/List.size ()I 1
      // 134: aload 7
      // 136: invokeinterface java/util/List.size ()I 1
      // 13b: imul
      // 13c: anewarray 120
      // 13f: astore 9
      // 141: bipush 0
      // 142: istore 10
      // 144: iload 10
      // 146: aload 6
      // 148: invokeinterface java/util/List.size ()I 1
      // 14d: if_icmpge 1cc
      // 150: bipush 0
      // 151: istore 11
      // 153: iload 11
      // 155: aload 7
      // 157: invokeinterface java/util/List.size ()I 1
      // 15c: if_icmpge 1c3
      // 15f: lload 2
      // 160: ldc2_w 4239599639693765253
      // 163: lcmp
      // 164: ifge 1c6
      // 167: aload 9
      // 169: iload 10
      // 16b: aload 7
      // 16d: invokeinterface java/util/List.size ()I 1
      // 172: imul
      // 173: iload 11
      // 175: iadd
      // 176: aload 6
      // 178: iload 10
      // 17a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 17f: lload 4
      // 181: dup2_x1
      // 182: pop2
      // 183: checkcast a/Qj
      // 186: aload 7
      // 188: iload 11
      // 18a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 18f: checkcast a/Qj
      // 192: bipush 3
      // 193: anewarray 4
      // 196: dup_x1
      // 197: swap
      // 198: bipush 2
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: bipush 1
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x2
      // 1a1: dup_x2
      // 1a2: pop
      // 1a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a6: bipush 0
      // 1a7: swap
      // 1a8: aastore
      // 1a9: ldc2_w -6225409720328552946
      // 1ac: lload 2
      // 1ad: invokedynamic Î (Ljava/lang/Object;JJ)La/t; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: aastore
      // 1b3: iinc 11 1
      // 1b6: goto 153
      // 1b9: ldc2_w -6226913378205195919
      // 1bc: lload 2
      // 1bd: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: athrow
      // 1c3: iinc 10 1
      // 1c6: lconst_0
      // 1c7: lload 2
      // 1c8: lcmp
      // 1c9: ifle 144
      // 1cc: new a/i1
      // 1cf: dup
      // 1d0: aload 6
      // 1d2: invokedynamic apply ()Ljava/util/function/IntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (I)Ljava/lang/Object;, a/i1.lambda$of$0 (I)[La/Qj;, (I)[La/Qj; ]
      // 1d7: invokeinterface java/util/List.toArray (Ljava/util/function/IntFunction;)[Ljava/lang/Object; 2
      // 1dc: checkcast [La/Qj;
      // 1df: aload 7
      // 1e1: invokedynamic apply ()Ljava/util/function/IntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (I)Ljava/lang/Object;, a/i1.lambda$of$1 (I)[La/Qj;, (I)[La/Qj; ]
      // 1e6: invokeinterface java/util/List.toArray (Ljava/util/function/IntFunction;)[Ljava/lang/Object; 2
      // 1eb: checkcast [La/Qj;
      // 1ee: aload 9
      // 1f0: iload 8
      // 1f2: invokespecial a/i1.<init> ([La/Qj;[La/Qj;[La/t;Z)V
      // 1f5: areturn
      // try (45 -> 68): 69 a/Pl
      // try (62 -> 75): 75 a/Pl
      // try (86 -> 102): 102 a/Pl
      // try (106 -> 121): 122 a/Pl
      // try (145 -> 196): 196 a/Pl
   }

   boolean d(Object[] param1) {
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
      // 0b: pop
      // 0c: getstatic a/i1.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -7544816671126886059
      // 15: lload 2
      // 16: invokedynamic Î (JJ)Z bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: getfield a/i1.Q Z
      // 21: iload 4
      // 23: ifne 5e
      // 26: ifne 5d
      // 29: goto 36
      // 2c: ldc2_w -7545026254833606738
      // 2f: lload 2
      // 30: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/i1.m [La/Qj;
      // 3a: arraylength
      // 3b: iload 4
      // 3d: ifne 5e
      // 40: goto 4d
      // 43: ldc2_w -7545026254833606738
      // 46: lload 2
      // 47: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: ifle 61
      // 50: goto 5d
      // 53: ldc2_w -7545026254833606738
      // 56: lload 2
      // 57: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: bipush 1
      // 5e: goto 62
      // 61: bipush 0
      // 62: ireturn
      // try (16 -> 21): 22 a/Pl
      // try (20 -> 31): 32 a/Pl
      // try (26 -> 37): 38 a/Pl
   }

   @Nullable t y(Object[] param1) {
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
      // 004: checkcast a/Qj
      // 007: astore 7
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 5
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast a/Qj
      // 01a: astore 3
      // 01b: dup
      // 01c: bipush 4
      // 01d: aaload
      // 01e: checkcast a/Qj
      // 021: astore 4
      // 023: dup
      // 024: bipush 0
      // 025: aaload
      // 026: checkcast java/lang/Integer
      // 029: invokevirtual java/lang/Integer.intValue ()I
      // 02c: istore 2
      // 02d: pop
      // 02e: getstatic a/i1.a J
      // 031: lload 5
      // 033: lxor
      // 034: lstore 5
      // 036: lload 5
      // 038: dup2
      // 039: ldc2_w 76226258204657
      // 03c: lxor
      // 03d: lstore 8
      // 03f: dup2
      // 040: ldc2_w 110065839728304
      // 043: lxor
      // 044: lstore 10
      // 046: pop2
      // 047: ldc2_w -470246678746298521
      // 04a: lload 5
      // 04c: invokedynamic Î (JJ)Z bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: istore 12
      // 053: iload 2
      // 054: iload 12
      // 056: ifne 0b2
      // 059: bipush 2
      // 05a: if_icmpne 0b1
      // 05d: goto 06b
      // 060: ldc2_w -470456228109487716
      // 063: lload 5
      // 065: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: aload 4
      // 06d: instanceof a/iy
      // 070: ldc2_w -4156688369826216848
      // 073: lload 5
      // 075: lcmp
      // 076: ifge 0b2
      // 079: iload 12
      // 07b: ifne 0b2
      // 07e: goto 08c
      // 081: ldc2_w -470456228109487716
      // 084: lload 5
      // 086: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: ifeq 0b1
      // 08f: goto 09d
      // 092: ldc2_w -470456228109487716
      // 095: lload 5
      // 097: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 4
      // 09f: checkcast a/iy
      // 0a2: astore 13
      // 0a4: aload 13
      // 0a6: ldc2_w -470790527740509218
      // 0a9: lload 5
      // 0ab: invokedynamic h (Ljava/lang/Object;JJ)La/CFO; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: areturn
      // 0b1: iload 2
      // 0b2: bipush 1
      // 0b3: if_icmpne 0c8
      // 0b6: aload 3
      // 0b7: ifnonnull 0d5
      // 0ba: goto 0c8
      // 0bd: ldc2_w -470456228109487716
      // 0c0: lload 5
      // 0c2: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aconst_null
      // 0c9: areturn
      // 0ca: ldc2_w -470456228109487716
      // 0cd: lload 5
      // 0cf: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 0
      // 0d6: getfield a/i1.m [La/Qj;
      // 0d9: lload 10
      // 0db: aload 3
      // 0dc: bipush 3
      // 0dd: anewarray 4
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: bipush 2
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x2
      // 0e6: dup_x2
      // 0e7: pop
      // 0e8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0eb: bipush 1
      // 0ec: swap
      // 0ed: aastore
      // 0ee: dup_x1
      // 0ef: swap
      // 0f0: bipush 0
      // 0f1: swap
      // 0f2: aastore
      // 0f3: ldc2_w -470886845347659569
      // 0f6: lload 5
      // 0f8: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: istore 13
      // 0ff: aload 0
      // 100: getfield a/i1.K [La/Qj;
      // 103: lload 10
      // 105: aload 7
      // 107: bipush 3
      // 108: anewarray 4
      // 10b: dup_x1
      // 10c: swap
      // 10d: bipush 2
      // 10e: swap
      // 10f: aastore
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 1
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: ldc2_w -470886845347659569
      // 121: lload 5
      // 123: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: istore 14
      // 12a: iload 13
      // 12c: lload 5
      // 12e: lconst_1
      // 12f: lcmp
      // 130: iflt 14b
      // 133: iload 12
      // 135: ifne 14b
      // 138: iflt 14e
      // 13b: goto 149
      // 13e: ldc2_w -470456228109487716
      // 141: lload 5
      // 143: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: iload 14
      // 14b: ifge 182
      // 14e: lload 8
      // 150: aload 3
      // 151: aload 7
      // 153: bipush 3
      // 154: anewarray 4
      // 157: dup_x1
      // 158: swap
      // 159: bipush 2
      // 15a: swap
      // 15b: aastore
      // 15c: dup_x1
      // 15d: swap
      // 15e: bipush 1
      // 15f: swap
      // 160: aastore
      // 161: dup_x2
      // 162: dup_x2
      // 163: pop
      // 164: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 167: bipush 0
      // 168: swap
      // 169: aastore
      // 16a: ldc2_w -470640332382982429
      // 16d: lload 5
      // 16f: invokedynamic Î (Ljava/lang/Object;JJ)La/t; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: goto 192
      // 177: ldc2_w -470456228109487716
      // 17a: lload 5
      // 17c: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/i1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: aload 0
      // 183: getfield a/i1.k [La/t;
      // 186: iload 13
      // 188: aload 0
      // 189: getfield a/i1.K [La/Qj;
      // 18c: arraylength
      // 18d: imul
      // 18e: iload 14
      // 190: iadd
      // 191: aaload
      // 192: areturn
      // try (47 -> 52): 53 a/Pl
      // try (50 -> 65): 66 a/Pl
      // try (57 -> 71): 72 a/Pl
      // try (85 -> 89): 90 a/Pl
      // try (87 -> 96): 96 a/Pl
      // try (154 -> 162): 163 a/Pl
      // try (168 -> 195): 195 a/Pl
   }

   private static t k(Object[] var0) {
      long var1 = (Long)var0[0];
      Qj var3 = (Qj)var0[2];
      var1 = a ^ var1;
      int var5 = a<"h">((GF)var0[1], 1373649578960706976L, var1);

      try {
         if (var5 == 0) {
            return a<"x">(1377690550602659780L, var1);
         }
      } catch (Pl var8) {
         throw a<"Î">(var8, 1377788275956915194L, var1);
      }

      IL var10;
      label23: {
         Qj var10000 = var3;
         if (var1 < 4690634336257610161L) {
            if (!(var3 instanceof Bx)) {
               var10 = a<"x">(1374650019379622067L, var1);
               break label23;
            }

            var10000 = var3;
         }

         Bx var7 = (Bx)var10000;
         var10 = a<"h">(var7, 1373762204421134285L, var1);
      }

      IL var6 = var10;
      return a<"Î">(var5, var6, 1374123501657534653L, var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static int z(@Nullable Object[] var0) {
      Qj[] var2 = (Qj[])var0[0];
      long var3 = (Long)var0[1];
      Qj var1 = (Qj)var0[2];
      var3 = a ^ var3;
      boolean var10000 = a<"Î">(-9056368051651221540L, var3);
      int var6 = 0;
      boolean var5 = var10000;

      label27:
      while (var6 < var2.length || 0L > var3) {
         do {
            try {
               if (var2[var6] == var1) {
                  return var6;
               }
            } catch (Pl var7) {
               throw a<"Î">(var7, -9052302963853129029L, var3);
            }

            var6++;
            if (var5) {
               continue label27;
            }
         } while (0L > var3);

         return -1;
      }

      return -1;
   }

   static {
      a();
      long var1 = a ^ 97758355923615L;
      Cipher var3;
      Cipher var10000 = var3 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var4 = 1; var4 < 8; var4++) {
         var10003[var4] = (byte)(var1 << var4 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[3];
      int var6 = 0;
      String var7 = "ô}À!\u0002=J$³»Isæ\u0000\u00826Æú;|\u009cÂyM";
      int var8 = "ô}À!\u0002=J$³»Isæ\u0000\u00826Æú;|\u009cÂyM".length();
      byte var5 = 0;

      do {
         int var10001 = var5;
         var5 += 8;
         byte[] var9 = var7.substring(var10001, var5).getBytes("ISO-8859-1");
         var10001 = var6++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var3.doFinal(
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var0[var10001] = var10004;
      } while (var5 < var8);

      s = (int)var0[1];
      V = (int)var0[2];
      z = (int)var0[0];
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
         case 0 -> 3;
         case 1 -> 61;
         case 2 -> 19;
         case 3 -> 2;
         case 4 -> 60;
         case 5 -> 56;
         case 6 -> 32;
         case 7 -> 8;
         case 8 -> 4;
         case 9 -> 16;
         case 10 -> 21;
         case 11 -> 39;
         case 12 -> 48;
         case 13 -> 59;
         case 14 -> 35;
         case 15 -> 63;
         case 16 -> 24;
         case 17 -> 29;
         case 18 -> 9;
         case 19 -> 47;
         case 20 -> 49;
         case 21 -> 53;
         case 22 -> 20;
         case 23 -> 17;
         case 24 -> 26;
         case 25 -> 12;
         case 26 -> 46;
         case 27 -> 7;
         case 28 -> 34;
         case 29 -> 36;
         case 30 -> 54;
         case 31 -> 43;
         case 32 -> 6;
         case 33 -> 27;
         case 34 -> 58;
         case 35 -> 0;
         case 36 -> 42;
         case 37 -> 38;
         case 38 -> 15;
         case 39 -> 45;
         case 40 -> 31;
         case 41 -> 37;
         case 42 -> 14;
         case 43 -> 55;
         case 44 -> 11;
         case 45 -> 57;
         case 46 -> 13;
         case 47 -> 33;
         case 48 -> 51;
         case 49 -> 28;
         case 50 -> 52;
         case 51 -> 22;
         case 52 -> 23;
         case 53 -> 5;
         case 54 -> 1;
         case 55 -> 44;
         case 56 -> 62;
         case 57 -> 25;
         case 58 -> 30;
         case 59 -> 41;
         case 60 -> 18;
         case 61 -> 10;
         case 62 -> 50;
         default -> 40;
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
      b[0] = "B\u0018%u";
      b[1] = "7F\b0";
      b[2] = "@\u0003,'";
      b[3] = "?\bpZ";
      b[4] = "A*'{<!4\n,t-nU\u0004'\u007f)4!";
      b[5] = "R\u0011Z";
      b[6] = "l\u001aUi";
      b[7] = "G&\\\u001f";
      b[8] = "u\u0010T\u0001";
      b[9] = "[\\%j";
      b[10] = int.class;
      c[10] = "java/lang/Integer";
      b[11] = "y\u0010[0";
      b[12] = "fNbz";
      b[13] = long.class;
      c[13] = "java/lang/Long";
      b[14] = "\u007fB\u0000O";
      b[15] = "\u0013\"\u0005p";
      b[16] = boolean.class;
      c[16] = "java/lang/Boolean";
      b[17] = "PVrx";
      b[18] = "22\u001084";
      b[19] = "3\u0011B\u000e\u001e\u000fF1I\u0001\u000f@'?B\n\u000b\u001aS";
      b[20] = "d8\b\u000e\u001fbo7\u0019A~ld<\u001d\u001b";
      b[21] = "NZ-\f5\"J[<gI7s\u001f?Xf,\n\u00018\u0003\n";
      b[22] = "@\u001fL\b\b/@GA\u001d1s}B_\u0004\u0000q\u0000EK\u0007\u000b";
      b[23] = "j,\u0016z7Y2n\u0010p\f_SjUv<\u000452\u0017p6";
      b[24] = "mo:\u001cCyi;iIrQ-\u00059ONz1~<[\u0002tS";
      b[25] = "eE(t\f\u0018lP5*7&\f]ciRNgH3*Ww";
      b[26] = "\u001dS18m6^\u0013s`\u000b=a/3pmlLR4dng\"";
      b[27] = ",\u001cTvVS(\u001dE\u001d#N\u0011\u0019P!Y\u0007wA\u0012'S<";
      b[28] = "]hjCMGOp-]0\u001c{\u0002{]\u0001\u0018\f?!\u0013\u000b\u00006";
      b[29] = "yRW_?ezZU\u0000@nC[H\u0003|&-KL@~\u001c|^\u0014Y\"gyJXW@";
      b[30] = ")\u0014x\u001du\u0017*\u001czB\n\r\u0013\u001dgA6T}\rc\u00024n/L6\u00135\f*\u001d{\u0019\n";
      b[31] = "\u0013ztK+\u0006Im,Q\u001b&#1'Db\u0019\u001bj9Y\u007f\u007f\u001er#\u0019u\u0002\u0019f \u0012\u001bOY1&\u0018b\u0015Ni<(";
      b[32] = "O:d\u0016\u0014;\u0017xb\u001c/\rv|'\u001a\u001ff\u0010$e\u001c\u0015";
      b[33] = "z@5p[9\"\u00023z`=C\u0006v|Pd%^4zZ";
      b[34] = "\u0010\u0012/\u007f,@F_%a\u0014B!_>qw\u0015L\ts{i";
      b[35] = "BCR5p\u0013AKPj\u000f\u0003x\u001aK4cV\u0011ARosjD@K>3\u0003\u001fY\u0010.\u000f";
      b[36] = "5o?qr;<z\"/I9\\wtl,m7b$/)T";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, i1.class.getClassLoader());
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
            var12 = b(1417333874663969L, 0L);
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
            var23 = b(1417333874663969L, 0L);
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
            var23 = b(1417333874663969L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 196 && var8 != 'x' && var8 != 164) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 206) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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
         throw new RuntimeException("a/i1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
