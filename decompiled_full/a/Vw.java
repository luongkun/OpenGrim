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

public abstract class Vw {
   final yT g;
   private final HQ[] m;
   private final long[] z;
   private long H;
   private boolean P;
   private static int[] G;
   private static final long b = odd.FY(MethodHandles.lookup().lookupClass());
   private static final long e;
   private static final Object[] k = new Object[24];
   private static final String[] l = new String[24];

   Vw(yT param1, long param2, HQ[] param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Vw.b J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: ldc2_w -4535779137505122097
      // 09: lload 2
      // 0a: invokedynamic R (JJ)Z bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: aload 0
      // 10: invokespecial java/lang/Object.<init> ()V
      // 13: istore 5
      // 15: aload 0
      // 16: aload 1
      // 17: putfield a/Vw.g La/yT;
      // 1a: aload 0
      // 1b: aload 4
      // 1d: invokevirtual [La/HQ;.clone ()Ljava/lang/Object;
      // 20: checkcast [La/HQ;
      // 23: putfield a/Vw.m [La/HQ;
      // 26: aload 0
      // 27: aload 0
      // 28: getfield a/Vw.m [La/HQ;
      // 2b: arraylength
      // 2c: newarray 11
      // 2e: putfield a/Vw.z [J
      // 31: aload 0
      // 32: getfield a/Vw.m [La/HQ;
      // 35: astore 6
      // 37: aload 6
      // 39: arraylength
      // 3a: istore 7
      // 3c: bipush 0
      // 3d: istore 8
      // 3f: iload 8
      // 41: iload 7
      // 43: if_icmpge 96
      // 46: aload 6
      // 48: iload 8
      // 4a: aaload
      // 4b: astore 9
      // 4d: iload 5
      // 4f: lload 2
      // 50: lconst_0
      // 51: lcmp
      // 52: iflt 93
      // 55: ifne 91
      // 58: aload 9
      // 5a: aconst_null
      // 5b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 5e: pop
      // 5f: aload 9
      // 61: ldc2_w -4536412428836336704
      // 64: lload 2
      // 65: invokedynamic ä (Ljava/lang/Object;JJ)La/yT; bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: aload 1
      // 6b: if_acmpeq 8e
      // 6e: goto 7b
      // 71: ldc2_w -4536517015523122119
      // 74: lload 2
      // 75: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: new java/lang/IllegalArgumentException
      // 7e: dup
      // 7f: aconst_null
      // 80: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 83: athrow
      // 84: ldc2_w -4536517015523122119
      // 87: lload 2
      // 88: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: iinc 8 1
      // 91: iload 5
      // 93: ifeq 3f
      // 96: return
      // try (39 -> 55): 56 java/lang/IllegalArgumentException
      // try (45 -> 65): 65 java/lang/IllegalArgumentException
   }

   abstract void g(Object[] var1);

   final void a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 82956430690063L;
      HQ[] var7 = this.m;
      int var8 = var7.length;
      boolean var10000 = b<"R">(-2793078113796542210L, var2);
      int var9 = 0;
      boolean var6 = var10000;

      while (var9 < var8) {
         HQ var10 = var7[var9];
         b<"ð">(var10, new Object[]{this, var4}, -2793628006202301189L, var2);
         var9++;
         if (var6) {
            break;
         }
      }
   }

   final boolean o(Object[] param1) {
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
      // 0c: getstatic a/Vw.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 61935247346776
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: bipush 0
      // 1c: istore 7
      // 1e: ldc2_w 3911595433827164042
      // 21: lload 2
      // 22: invokedynamic R (JJ)Z bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: bipush 0
      // 28: istore 8
      // 2a: istore 6
      // 2c: iload 8
      // 2e: aload 0
      // 2f: getfield a/Vw.m [La/HQ;
      // 32: arraylength
      // 33: if_icmpge a4
      // 36: aload 0
      // 37: getfield a/Vw.m [La/HQ;
      // 3a: iload 8
      // 3c: aaload
      // 3d: astore 9
      // 3f: iload 6
      // 41: lconst_0
      // 42: lload 2
      // 43: lcmp
      // 44: ifgt a1
      // 47: ifne 9f
      // 4a: aload 9
      // 4c: lload 4
      // 4e: bipush 1
      // 4f: anewarray 4
      // 52: dup_x2
      // 53: dup_x2
      // 54: pop
      // 55: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 58: bipush 0
      // 59: swap
      // 5a: aastore
      // 5b: ldc2_w 3913208606649485739
      // 5e: lload 2
      // 5f: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: aload 9
      // 66: ldc2_w 3913303799094148790
      // 69: lload 2
      // 6a: invokedynamic ä (Ljava/lang/Object;JJ)J bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: aload 0
      // 70: getfield a/Vw.z [J
      // 73: iload 8
      // 75: laload
      // 76: lcmp
      // 77: iload 6
      // 79: ifne a6
      // 7c: goto 89
      // 7f: ldc2_w 3913177801327727484
      // 82: lload 2
      // 83: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: ifeq 9c
      // 8c: goto 99
      // 8f: ldc2_w 3913177801327727484
      // 92: lload 2
      // 93: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: bipush 1
      // 9a: istore 7
      // 9c: iinc 8 1
      // 9f: iload 6
      // a1: ifeq 2c
      // a4: iload 7
      // a6: ireturn
      // try (36 -> 67): 68 java/lang/IllegalArgumentException
      // try (42 -> 73): 74 java/lang/IllegalArgumentException
   }

   final void e(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 122755176416471L;
      boolean var10000 = b<"R">(-4699628652817852667L, var2);
      int var7 = 0;
      boolean var6 = var10000;

      while (var7 < this.m.length) {
         HQ var8 = this.m[var7];
         b<"ð">(var8, new Object[]{var4}, -4701241721988742876L, var2);
         this.z[var7] = b<"ä">(var8, -4701319429886773703L, var2);
         var7++;
         if (var6) {
            break;
         }
      }
   }

   final boolean i(Object[] param1) {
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
      // 04: checkcast a/HQ
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/Vw.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 6693853271624741940
      // 1d: lload 2
      // 1e: invokedynamic R (JJ)Z bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 0
      // 24: getfield a/Vw.m [La/HQ;
      // 27: astore 6
      // 29: istore 5
      // 2b: aload 6
      // 2d: arraylength
      // 2e: istore 7
      // 30: bipush 0
      // 31: istore 8
      // 33: iload 8
      // 35: iload 7
      // 37: if_icmpge 74
      // 3a: aload 6
      // 3c: iload 8
      // 3e: aaload
      // 3f: astore 9
      // 41: iload 5
      // 43: lconst_1
      // 44: lload 2
      // 45: lcmp
      // 46: ifge 71
      // 49: ifeq 6f
      // 4c: aload 9
      // 4e: aload 4
      // 50: if_acmpne 6c
      // 53: goto 60
      // 56: ldc2_w 6693602674274548182
      // 59: lload 2
      // 5a: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: bipush 1
      // 61: ireturn
      // 62: ldc2_w 6693602674274548182
      // 65: lload 2
      // 66: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: iinc 8 1
      // 6f: iload 5
      // 71: ifne 33
      // 74: bipush 0
      // 75: ireturn
      // try (36 -> 45): 46 java/lang/IllegalArgumentException
      // try (42 -> 52): 52 java/lang/IllegalArgumentException
   }

   final boolean f(Object[] param1) {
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
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 3
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 6
      // 21: dup
      // 22: bipush 3
      // 23: aaload
      // 24: checkcast java/lang/Integer
      // 27: invokevirtual java/lang/Integer.intValue ()I
      // 2a: istore 2
      // 2b: pop
      // 2c: iload 6
      // 2e: i2l
      // 2f: bipush 32
      // 31: lshl
      // 32: iload 3
      // 33: i2l
      // 34: bipush 48
      // 36: lshl
      // 37: bipush 32
      // 39: lushr
      // 3a: lor
      // 3b: iload 2
      // 3c: i2l
      // 3d: bipush 48
      // 3f: lshl
      // 40: bipush 48
      // 42: lushr
      // 43: lor
      // 44: getstatic a/Vw.b J
      // 47: lxor
      // 48: lstore 7
      // 4a: ldc2_w 6622440561034900005
      // 4d: lload 7
      // 4f: invokedynamic R (JJ)Z bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: istore 9
      // 56: aload 0
      // 57: iload 9
      // 59: ifne 81
      // 5c: getfield a/Vw.H J
      // 5f: lload 4
      // 61: lcmp
      // 62: ifne 80
      // 65: goto 73
      // 68: ldc2_w 6620576993601928915
      // 6b: lload 7
      // 6d: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: bipush 0
      // 74: ireturn
      // 75: ldc2_w 6620576993601928915
      // 78: lload 7
      // 7a: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: lload 4
      // 83: putfield a/Vw.H J
      // 86: bipush 1
      // 87: ireturn
      // try (51 -> 58): 59 java/lang/IllegalArgumentException
      // try (54 -> 65): 65 java/lang/IllegalArgumentException
   }

   final boolean w(Object[] var1) {
      return this.P;
   }

   final void Y(Object[] param1) {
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
      // 0c: getstatic a/Vw.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -3725998746856970872
      // 15: lload 2
      // 16: invokedynamic R (JJ)Z bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifne 4a
      // 23: getfield a/Vw.P Z
      // 26: ifeq 41
      // 29: goto 36
      // 2c: ldc2_w -3725542554266916482
      // 2f: lload 2
      // 30: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: ldc2_w -3725542554266916482
      // 3a: lload 2
      // 3b: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: getstatic a/Vw.e J
      // 45: l2i
      // 46: putfield a/Vw.P Z
      // 49: aload 0
      // 4a: getfield a/Vw.m [La/HQ;
      // 4d: astore 5
      // 4f: aload 5
      // 51: arraylength
      // 52: istore 6
      // 54: bipush 0
      // 55: istore 7
      // 57: iload 7
      // 59: iload 6
      // 5b: if_icmpge 82
      // 5e: aload 5
      // 60: iload 7
      // 62: aaload
      // 63: astore 8
      // 65: iload 4
      // 67: aload 8
      // 69: aload 0
      // 6a: bipush 1
      // 6b: anewarray 4
      // 6e: dup_x1
      // 6f: swap
      // 70: bipush 0
      // 71: swap
      // 72: aastore
      // 73: ldc2_w -3725936934850873146
      // 76: lload 2
      // 77: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Vw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: iinc 7 1
      // 7f: ifeq 57
      // 82: return
      // try (16 -> 21): 22 java/lang/IllegalArgumentException
      // try (19 -> 27): 27 java/lang/IllegalArgumentException
   }

   public static void E(int[] var0) {
      G = var0;
   }

   public static int[] z() {
      return G;
   }

   static {
      long var5 = b ^ 75959208596237L;
      a();
      if (b<"R">(492797957617767909L, var5) != null) {
         b<"R">(new int[1], 492722436834519300L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -492829748299127688L;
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
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      e = var7;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 24;
         case 1 -> 25;
         case 2 -> 60;
         case 3 -> 0;
         case 4 -> 41;
         case 5 -> 44;
         case 6 -> 54;
         case 7 -> 53;
         case 8 -> 30;
         case 9 -> 19;
         case 10 -> 40;
         case 11 -> 20;
         case 12 -> 56;
         case 13 -> 38;
         case 14 -> 63;
         case 15 -> 28;
         case 16 -> 37;
         case 17 -> 32;
         case 18 -> 23;
         case 19 -> 10;
         case 20 -> 22;
         case 21 -> 48;
         case 22 -> 33;
         case 23 -> 58;
         case 24 -> 50;
         case 25 -> 21;
         case 26 -> 31;
         case 27 -> 16;
         case 28 -> 42;
         case 29 -> 5;
         case 30 -> 6;
         case 31 -> 35;
         case 32 -> 55;
         case 33 -> 46;
         case 34 -> 3;
         case 35 -> 27;
         case 36 -> 1;
         case 37 -> 47;
         case 38 -> 45;
         case 39 -> 61;
         case 40 -> 7;
         case 41 -> 2;
         case 42 -> 8;
         case 43 -> 17;
         case 44 -> 12;
         case 45 -> 14;
         case 46 -> 43;
         case 47 -> 36;
         case 48 -> 13;
         case 49 -> 52;
         case 50 -> 15;
         case 51 -> 11;
         case 52 -> 57;
         case 53 -> 39;
         case 54 -> 34;
         case 55 -> 9;
         case 56 -> 49;
         case 57 -> 62;
         case 58 -> 18;
         case 59 -> 51;
         case 60 -> 59;
         case 61 -> 29;
         case 62 -> 26;
         default -> 4;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "Q\\k\u0000";
      k[1] = boolean.class;
      l[1] = "java/lang/Boolean";
      k[2] = "\"\u0015&Y";
      k[3] = "<G\u001e?5]7H\u000fpR]:C\u000f?wp$A\u001d3~_\"c\u0010=~A\"O\u00070";
      k[4] = "\u000e\u001a[\\";
      k[5] = "qQ/B";
      k[6] = "7\u001e %q%B>+*`j#0 !d0W";
      k[7] = void.class;
      l[7] = "java/lang/Void";
      k[8] = "\u0000\u0001";
      k[9] = "G(";
      k[10] = ";GP\u00044eNg[\u000b%*/iP\u0000!p[";
      k[11] = long.class;
      l[11] = "java/lang/Long";
      k[12] = "s$t@-]\u0006\u0004\u007fO<\u0012g\ntD8H\u0013";
      k[13] = "w\n+2\"!|\u0005:}C/w\u000e>'";
      k[14] = "S0M2sF\u0001rE\u000e,8Jz\u001b>5\u0003Ty\u0006\u000e";
      k[15] = "\u0010X /!\fBK;j_\u001f+\u0006%46OIG9*#u\u0016]wha\u0019\u0012M\"+_";
      k[16] = " e\u0019F\u0002Ar'\u0011zV?9/OJD\u0004',Rz";
      k[17] = "\u0016C\u0010\u001c,RDP\u000bYRW-\u001d\u0015\u0007;\u0011O\\\t\u0019.+\u0010FG[lG\u0014V\u0012\u0018R";
      k[18] = "i\u0003\u0000~Q\u0014!\u0016Dta\u0000POBrQOiA\r*\u0019r";
      k[19] = ",\u0011\bs\u0005Zd\u0004Ly5q\u0015]J\u007f\u0005\u0001,S\u0005'M<(\b\u000b\"\u000bP,\u0018^a5";
      k[20] = "^+\u0019\u001brY\u0016>]\u0011BVgc\u0015@(\u0003\r4]\f#?]h\u0015\u001b~U\n Y\u0010B";
      k[21] = "\bW\u0018[sOZD\u0003\u001e\rv3\u0002\u0010Y1J\bHHJ|";
      k[22] = "E- )s\u0000\u0017>;l\r7~|3<j\u0015\u0015>3;u";
      k[23] = "n`\u001dN\u001b?<s\u0006\u000be#U>\u0018U\f|7\u007f\u0004K\u0019FheJ\t[*lu\u001fJe";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, Vw.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(943315744528110L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(943315744528110L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(943315744528110L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 246 && var8 != 254 && var8 != 'V') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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
         throw new RuntimeException("a/Vw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
