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

public class WT {
   private static final double g = 0.75;
   private int d;
   private static final long a = odd.am(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[7];
   private static final String[] e = new String[7];

   public void R(il param1, M param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/WT.a J
      // 03: ldc2_w 21614551718236
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 120323864365007
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w 1699069107772249164
      // 16: lload 4
      // 18: invokedynamic K (JJ)Ljava/lang/String; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 8
      // 1f: aload 8
      // 21: aload 1
      // 22: aconst_null
      // 23: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 26: pop
      // 27: ifnonnull a1
      // 2a: aload 2
      // 2b: aconst_null
      // 2c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 2f: pop
      // 30: iload 3
      // 31: ifge 58
      // 34: goto 42
      // 37: ldc2_w 1699166820954737479
      // 3a: lload 4
      // 3c: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: new java/lang/IllegalArgumentException
      // 45: dup
      // 46: iload 3
      // 47: pop
      // 48: aconst_null
      // 49: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4c: athrow
      // 4d: ldc2_w 1699166820954737479
      // 50: lload 4
      // 52: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: aload 2
      // 5a: invokevirtual a/M.X7 ()I
      // 5d: aload 2
      // 5e: invokevirtual a/M.XA ()I
      // 61: lload 6
      // 63: dup2_x1
      // 64: pop2
      // 65: iload 3
      // 66: aload 1
      // 67: dup
      // 68: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 6b: pop
      // 6c: invokedynamic U (La/il;)La/cc; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (II)Z, a/il.q (II)Z, (II)Z ]
      // 71: bipush 5
      // 72: anewarray 4
      // 75: dup_x1
      // 76: swap
      // 77: bipush 4
      // 78: swap
      // 79: aastore
      // 7a: dup_x1
      // 7b: swap
      // 7c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7f: bipush 3
      // 80: swap
      // 81: aastore
      // 82: dup_x1
      // 83: swap
      // 84: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 87: bipush 2
      // 88: swap
      // 89: aastore
      // 8a: dup_x2
      // 8b: dup_x2
      // 8c: pop
      // 8d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 90: bipush 1
      // 91: swap
      // 92: aastore
      // 93: dup_x1
      // 94: swap
      // 95: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 98: bipush 0
      // 99: swap
      // 9a: aastore
      // 9b: invokestatic a/WT.x ([Ljava/lang/Object;)I
      // 9e: putfield a/WT.d I
      // a1: return
      // try (14 -> 26): 27 java/lang/IllegalArgumentException
      // try (20 -> 38): 38 java/lang/IllegalArgumentException
   }

   public int t() {
      return this.d;
   }

   public void S() {
      long var1 = a ^ 12246545452092L;
      this.d = (int)b;
   }

   static int x(Object[] param0) {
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
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 2
      // 16: dup
      // 17: bipush 3
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 1
      // 20: dup
      // 21: bipush 4
      // 22: aaload
      // 23: checkcast a/cc
      // 26: astore 6
      // 28: dup
      // 29: bipush 2
      // 2a: aaload
      // 2b: checkcast java/lang/Integer
      // 2e: invokevirtual java/lang/Integer.intValue ()I
      // 31: istore 3
      // 32: pop
      // 33: getstatic a/WT.a J
      // 36: lload 4
      // 38: lxor
      // 39: lstore 4
      // 3b: lload 4
      // 3d: dup2
      // 3e: ldc2_w 93057152865950
      // 41: lxor
      // 42: lstore 7
      // 44: pop2
      // 45: ldc2_w -2408857030284731062
      // 48: lload 4
      // 4a: invokedynamic K (JJ)Ljava/lang/String; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: bipush 0
      // 50: istore 10
      // 52: astore 9
      // 54: bipush 1
      // 55: istore 11
      // 57: iload 11
      // 59: iload 1
      // 5a: if_icmpgt f6
      // 5d: iload 2
      // 5e: aload 9
      // 60: lconst_1
      // 61: lload 4
      // 63: lcmp
      // 64: ifge 6c
      // 67: ifnonnull ff
      // 6a: aload 9
      // 6c: ifnonnull ec
      // 6f: goto 7d
      // 72: ldc2_w -2408603184288972223
      // 75: lload 4
      // 77: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: iload 3
      // 7e: iload 11
      // 80: lload 7
      // 82: aload 6
      // 84: bipush 5
      // 85: anewarray 4
      // 88: dup_x1
      // 89: swap
      // 8a: bipush 4
      // 8b: swap
      // 8c: aastore
      // 8d: dup_x2
      // 8e: dup_x2
      // 8f: pop
      // 90: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 93: bipush 3
      // 94: swap
      // 95: aastore
      // 96: dup_x1
      // 97: swap
      // 98: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9b: bipush 2
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x1
      // 9f: swap
      // a0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a3: bipush 1
      // a4: swap
      // a5: aastore
      // a6: dup_x1
      // a7: swap
      // a8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // ab: bipush 0
      // ac: swap
      // ad: aastore
      // ae: invokestatic a/WT.H ([Ljava/lang/Object;)Z
      // b1: lload 4
      // b3: lconst_1
      // b4: lcmp
      // b5: iflt de
      // b8: ifne dc
      // bb: goto c9
      // be: ldc2_w -2408603184288972223
      // c1: lload 4
      // c3: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: athrow
      // c9: aload 9
      // cb: ifnull f6
      // ce: goto dc
      // d1: ldc2_w -2408603184288972223
      // d4: lload 4
      // d6: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: athrow
      // dc: iload 11
      // de: goto ec
      // e1: ldc2_w -2408603184288972223
      // e4: lload 4
      // e6: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: athrow
      // ec: istore 10
      // ee: aload 9
      // f0: iinc 11 1
      // f3: ifnull 57
      // f6: lload 4
      // f8: lconst_0
      // f9: lcmp
      // fa: ifle 5d
      // fd: iload 10
      // ff: ireturn
      // try (52 -> 61): 62 java/lang/IllegalArgumentException
      // try (59 -> 108): 109 java/lang/IllegalArgumentException
      // try (66 -> 115): 116 java/lang/IllegalArgumentException
      // try (113 -> 121): 122 java/lang/IllegalArgumentException
   }

   private static boolean H(Object[] param0) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 6
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 3
      // 021: dup
      // 022: bipush 3
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 1
      // 02b: pop
      // 02c: getstatic a/WT.a J
      // 02f: lload 1
      // 030: lxor
      // 031: lstore 1
      // 032: ldc2_w -4123758404602624739
      // 035: lload 1
      // 036: invokedynamic K (JJ)Ljava/lang/String; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: bipush 0
      // 03c: istore 8
      // 03e: bipush 0
      // 03f: istore 9
      // 041: iload 3
      // 042: ineg
      // 043: istore 10
      // 045: astore 7
      // 047: iload 10
      // 049: iload 3
      // 04a: if_icmpgt 121
      // 04d: aload 7
      // 04f: ifnonnull 15e
      // 052: iload 3
      // 053: ineg
      // 054: istore 11
      // 056: iload 11
      // 058: iload 3
      // 059: if_icmpgt 111
      // 05c: iload 10
      // 05e: lload 1
      // 05f: ldc2_w -6933158270675627380
      // 062: lcmp
      // 063: iflt 06e
      // 066: aload 7
      // 068: ifnonnull 103
      // 06b: invokestatic java/lang/Math.abs (I)I
      // 06e: aload 7
      // 070: ifnonnull 049
      // 073: lconst_0
      // 074: lload 1
      // 075: lcmp
      // 076: ifgt 15f
      // 079: goto 086
      // 07c: ldc2_w -4123715108640073194
      // 07f: lload 1
      // 080: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: iload 3
      // 087: if_icmpeq 0c4
      // 08a: iload 11
      // 08c: aload 7
      // 08e: ifnonnull 103
      // 091: goto 09e
      // 094: ldc2_w -4123715108640073194
      // 097: lload 1
      // 098: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: invokestatic java/lang/Math.abs (I)I
      // 0a1: iload 3
      // 0a2: if_icmpeq 0c4
      // 0a5: goto 0b2
      // 0a8: ldc2_w -4123715108640073194
      // 0ab: lload 1
      // 0ac: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aload 7
      // 0b4: ifnull 109
      // 0b7: goto 0c4
      // 0ba: ldc2_w -4123715108640073194
      // 0bd: lload 1
      // 0be: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: iinc 9 1
      // 0c7: aload 7
      // 0c9: ldc2_w -6293587938045382060
      // 0cc: lload 1
      // 0cd: lcmp
      // 0ce: ifge 10e
      // 0d1: ifnonnull 10c
      // 0d4: goto 0e1
      // 0d7: ldc2_w -4123715108640073194
      // 0da: lload 1
      // 0db: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aload 0
      // 0e2: bipush 4
      // 0e3: aaload
      // 0e4: checkcast a/cc
      // 0e7: iload 6
      // 0e9: iload 10
      // 0eb: iadd
      // 0ec: iload 4
      // 0ee: iload 11
      // 0f0: iadd
      // 0f1: invokeinterface a/cc.U (II)Z 3
      // 0f6: goto 103
      // 0f9: ldc2_w -4123715108640073194
      // 0fc: lload 1
      // 0fd: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: ifeq 109
      // 106: iinc 8 1
      // 109: iinc 11 1
      // 10c: aload 7
      // 10e: ifnull 056
      // 111: ldc2_w 4981020505652530971
      // 114: lload 1
      // 115: lcmp
      // 116: iflt 05c
      // 119: iinc 10 1
      // 11c: aload 7
      // 11e: ifnull 047
      // 121: lload 1
      // 122: lconst_1
      // 123: lcmp
      // 124: iflt 04d
      // 127: iload 8
      // 129: lload 1
      // 12a: lconst_0
      // 12b: lcmp
      // 12c: ifle 13d
      // 12f: aload 7
      // 131: ifnonnull 15b
      // 134: i2d
      // 135: iload 9
      // 137: i2d
      // 138: ldc2_w 0.75
      // 13b: dmul
      // 13c: dcmpl
      // 13d: iflt 15e
      // 140: goto 14d
      // 143: ldc2_w -4123715108640073194
      // 146: lload 1
      // 147: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: bipush 1
      // 14e: goto 15b
      // 151: ldc2_w -4123715108640073194
      // 154: lload 1
      // 155: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/WT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: goto 15f
      // 15e: bipush 0
      // 15f: ireturn
      // try (52 -> 62): 67 java/lang/IllegalArgumentException
      // try (71 -> 76): 77 java/lang/IllegalArgumentException
      // try (73 -> 84): 85 java/lang/IllegalArgumentException
      // try (81 -> 91): 92 java/lang/IllegalArgumentException
      // try (89 -> 103): 104 java/lang/IllegalArgumentException
      // try (96 -> 119): 120 java/lang/IllegalArgumentException
      // try (140 -> 154): 155 java/lang/IllegalArgumentException
      // try (147 -> 160): 161 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var0 = a ^ 67745453437701L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -3172273027782018350L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 31;
         case 1 -> 38;
         case 2 -> 54;
         case 3 -> 25;
         case 4 -> 29;
         case 5 -> 8;
         case 6 -> 12;
         case 7 -> 26;
         case 8 -> 24;
         case 9 -> 30;
         case 10 -> 59;
         case 11 -> 2;
         case 12 -> 51;
         case 13 -> 35;
         case 14 -> 49;
         case 15 -> 63;
         case 16 -> 10;
         case 17 -> 17;
         case 18 -> 21;
         case 19 -> 39;
         case 20 -> 7;
         case 21 -> 6;
         case 22 -> 5;
         case 23 -> 14;
         case 24 -> 37;
         case 25 -> 33;
         case 26 -> 0;
         case 27 -> 23;
         case 28 -> 1;
         case 29 -> 52;
         case 30 -> 19;
         case 31 -> 48;
         case 32 -> 58;
         case 33 -> 43;
         case 34 -> 32;
         case 35 -> 34;
         case 36 -> 3;
         case 37 -> 20;
         case 38 -> 45;
         case 39 -> 36;
         case 40 -> 44;
         case 41 -> 50;
         case 42 -> 47;
         case 43 -> 42;
         case 44 -> 4;
         case 45 -> 60;
         case 46 -> 53;
         case 47 -> 56;
         case 48 -> 22;
         case 49 -> 11;
         case 50 -> 62;
         case 51 -> 27;
         case 52 -> 57;
         case 53 -> 61;
         case 54 -> 13;
         case 55 -> 16;
         case 56 -> 28;
         case 57 -> 40;
         case 58 -> 15;
         case 59 -> 46;
         case 60 -> 41;
         case 61 -> 18;
         case 62 -> 55;
         default -> 9;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "\u000e6\u000e7";
      c[1] = "rgCJ\r\u0011yhR\u0005p\tjo[L";
      c[2] = "\u0018b\u000f5";
      c[3] = "b4\n\"evi;\u001bm\u0002vd0\u001b\"'[z2\t..t|\u0010\u0004 .j|<\u0013-";
      c[4] = "\u001anFxV#\u0011aW77-\u001ajSm";
      c[5] = "h\\BG\u0013 1\f\t<7N+]\u000eV\u00024hT]<";
      c[6] = "k*pj[6 \"?n>.Rh ,Xx?.#u[Gh?ts\u0001*.<-p>";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, WT.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(312131237528155L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(312131237528155L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(312131237528155L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 203 && var8 != 'm' && var8 != 'e') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'm') {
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
         throw new RuntimeException("a/WT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
