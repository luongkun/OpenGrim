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

public abstract class jb {
   private static final int r;
   long[] U;
   private int x;
   private boolean V;
   private int T;
   private int J;
   private static int P;
   private static final long d = odd.Gc(MethodHandles.lookup().lookupClass());
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h = new HashMap(13);
   private static final Object[] k = new Object[12];
   private static final String[] m = new String[12];

   jb(long var1) {
      var1 = d ^ var1;
      long var10001 = var1 ^ 109081438398075L;
      int var3 = (int)((var1 ^ 109081438398075L) >>> 48);
      int var4 = (int)((var1 ^ 109081438398075L) << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      this(a<"m">(1777, 604817702113484473L ^ var1), (char)var3, (char)var4, var5);
   }

   jb(int param1, char param2, char param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: iload 2
      // 01: i2l
      // 02: bipush 48
      // 04: lshl
      // 05: iload 3
      // 06: i2l
      // 07: bipush 48
      // 09: lshl
      // 0a: bipush 16
      // 0c: lushr
      // 0d: lor
      // 0e: iload 4
      // 10: i2l
      // 11: bipush 32
      // 13: lshl
      // 14: bipush 32
      // 16: lushr
      // 17: lor
      // 18: getstatic a/jb.d J
      // 1b: lxor
      // 1c: lstore 5
      // 1e: lload 5
      // 20: dup2
      // 21: ldc2_w 5437382356187
      // 24: lxor
      // 25: lstore 7
      // 27: pop2
      // 28: ldc2_w -9205590344086615285
      // 2b: lload 5
      // 2d: invokedynamic E (JJ)I bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: aload 0
      // 33: invokespecial java/lang/Object.<init> ()V
      // 36: istore 9
      // 38: iload 1
      // 39: iload 9
      // 3b: ifne 93
      // 3e: ifge 65
      // 41: goto 4f
      // 44: ldc2_w -9205549531912778107
      // 47: lload 5
      // 49: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: new java/lang/IllegalArgumentException
      // 52: dup
      // 53: iload 1
      // 54: pop
      // 55: aconst_null
      // 56: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 59: athrow
      // 5a: ldc2_w -9205549531912778107
      // 5d: lload 5
      // 5f: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: iload 1
      // 66: sipush 1777
      // 69: ldc2_w 604884243089357139
      // 6c: lload 5
      // 6e: lxor
      // 6f: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: invokestatic java/lang/Math.max (II)I
      // 77: lload 7
      // 79: dup2_x1
      // 7a: pop2
      // 7b: bipush 2
      // 7c: anewarray 4
      // 7f: dup_x1
      // 80: swap
      // 81: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 84: bipush 1
      // 85: swap
      // 86: aastore
      // 87: dup_x2
      // 88: dup_x2
      // 89: pop
      // 8a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8d: bipush 0
      // 8e: swap
      // 8f: aastore
      // 90: invokestatic a/RZ.o ([Ljava/lang/Object;)I
      // 93: istore 10
      // 95: aload 0
      // 96: iload 10
      // 98: newarray 11
      // 9a: putfield a/jb.U [J
      // 9d: aload 0
      // 9e: iload 10
      // a0: bipush 1
      // a1: isub
      // a2: putfield a/jb.x I
      // a5: aload 0
      // a6: iload 10
      // a8: bipush 1
      // a9: anewarray 4
      // ac: dup_x1
      // ad: swap
      // ae: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b1: bipush 0
      // b2: swap
      // b3: aastore
      // b4: invokestatic a/RZ.z ([Ljava/lang/Object;)I
      // b7: putfield a/jb.J I
      // ba: return
      // try (33 -> 37): 38 java/lang/IllegalArgumentException
      // try (36 -> 49): 49 java/lang/IllegalArgumentException
   }

   abstract void x(Object[] var1);

   abstract void s(Object[] var1);

   abstract void C(Object[] var1);

   public final int N() {
      return this.T;
   }

   public final boolean x() {
      long var1 = d ^ 137197799220954L;
      int var3 = c<"E">(-1780794036983436163L, var1);

      try {
         if (var3 != 0) {
            return (boolean)this.T;
         }

         if (this.T == 0) {
            return true;
         }
      } catch (IllegalArgumentException var4) {
         throw c<"E">(var4, -1780852176141735437L, var1);
      }

      return false;
   }

   final int J(Object[] var1) {
      return this.U.length;
   }

   final long b(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[1];
      var2 = d ^ var2;

      try {
         if (var4 == this.U.length) {
            return 0L;
         }
      } catch (IllegalArgumentException var5) {
         throw c<"E">(var5, 7179374642760559896L, var2);
      }

      return this.U[var4];
   }

   final int W(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: getstatic a/jb.d J
      // 01a: lload 4
      // 01c: lxor
      // 01d: lstore 4
      // 01f: ldc2_w -7026392246152161975
      // 022: lload 4
      // 024: invokedynamic E (JJ)I bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: istore 6
      // 02b: lload 2
      // 02c: lconst_0
      // 02d: lcmp
      // 02e: dup
      // 02f: istore 10
      // 031: iload 6
      // 033: ifne 085
      // 036: ifne 066
      // 039: goto 047
      // 03c: ldc2_w -7026389090628382521
      // 03f: lload 4
      // 041: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: iload 10
      // 049: sipush 4232
      // 04c: ldc2_w 5805885924369658227
      // 04f: lload 4
      // 051: lxor
      // 052: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ixor
      // 058: istore 11
      // 05a: iload 6
      // 05c: lload 4
      // 05e: lconst_1
      // 05f: lcmp
      // 060: ifle 1b3
      // 063: ifeq 19f
      // 066: iload 10
      // 068: sipush 18578
      // 06b: ldc2_w 4071882287296948598
      // 06e: lload 4
      // 070: lxor
      // 071: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ixor
      // 077: goto 085
      // 07a: ldc2_w -7026389090628382521
      // 07d: lload 4
      // 07f: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: istore 11
      // 087: iload 6
      // 089: lconst_1
      // 08a: lload 4
      // 08c: lcmp
      // 08d: ifge 1b3
      // 090: ifeq 19f
      // 093: aload 0
      // 094: getfield a/jb.V Z
      // 097: iload 6
      // 099: ifne 0fc
      // 09c: lload 4
      // 09e: lconst_1
      // 09f: lcmp
      // 0a0: ifle 100
      // 0a3: goto 0b1
      // 0a6: ldc2_w -7026389090628382521
      // 0a9: lload 4
      // 0ab: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: dup
      // 0b2: lload 4
      // 0b4: lconst_1
      // 0b5: lcmp
      // 0b6: ifle 0ed
      // 0b9: istore 10
      // 0bb: ifeq 0dd
      // 0be: iload 10
      // 0c0: sipush 27543
      // 0c3: ldc2_w 4588946332776106620
      // 0c6: lconst_1
      // 0c7: lload 4
      // 0c9: lcmp
      // 0ca: ifgt 1ad
      // 0cd: lload 4
      // 0cf: lxor
      // 0d0: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ixor
      // 0d6: istore 11
      // 0d8: iload 6
      // 0da: ifeq 19f
      // 0dd: iload 10
      // 0df: sipush 28881
      // 0e2: ldc2_w 5233261968482701624
      // 0e5: lload 4
      // 0e7: lxor
      // 0e8: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ixor
      // 0ee: goto 0fc
      // 0f1: ldc2_w -7026389090628382521
      // 0f4: lload 4
      // 0f6: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: istore 11
      // 0fe: iload 6
      // 100: lload 4
      // 102: lconst_0
      // 103: lcmp
      // 104: iflt 1b3
      // 107: ifeq 19f
      // 10a: aload 0
      // 10b: getfield a/jb.U [J
      // 10e: arraylength
      // 10f: goto 124
      // 112: ldc2_w -7026389090628382521
      // 115: lload 4
      // 117: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: aload 0
      // 11e: getfield a/jb.U [J
      // 121: arraylength
      // 122: bipush -1
      // 123: ixor
      // 124: ireturn
      // 125: lload 2
      // 126: invokestatic a/RZ.f (J)I
      // 129: aload 0
      // 12a: getfield a/jb.x I
      // 12d: iand
      // 12e: istore 7
      // 130: aload 0
      // 131: getfield a/jb.U [J
      // 134: iload 7
      // 136: laload
      // 137: dup2
      // 138: lstore 8
      // 13a: lconst_0
      // 13b: lcmp
      // 13c: ifeq 191
      // 13f: lload 8
      // 141: lload 2
      // 142: lcmp
      // 143: iload 6
      // 145: lconst_1
      // 146: lload 4
      // 148: lcmp
      // 149: ifge 151
      // 14c: ifne 19e
      // 14f: iload 6
      // 151: ifne 18a
      // 154: goto 162
      // 157: ldc2_w -7026389090628382521
      // 15a: lload 4
      // 15c: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: ifne 181
      // 165: goto 173
      // 168: ldc2_w -7026389090628382521
      // 16b: lload 4
      // 16d: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: iload 7
      // 175: ireturn
      // 176: ldc2_w -7026389090628382521
      // 179: lload 4
      // 17b: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: iload 7
      // 183: bipush 1
      // 184: iadd
      // 185: aload 0
      // 186: getfield a/jb.x I
      // 189: iand
      // 18a: istore 7
      // 18c: iload 6
      // 18e: ifeq 130
      // 191: ldc2_w 5184471684273481393
      // 194: lload 4
      // 196: lcmp
      // 197: iflt 13f
      // 19a: iload 7
      // 19c: bipush -1
      // 19d: ixor
      // 19e: ireturn
      // 19f: iload 11
      // 1a1: iload 10
      // 1a3: ixor
      // 1a4: sipush 28881
      // 1a7: ldc2_w 5233261968482701624
      // 1aa: lload 4
      // 1ac: lxor
      // 1ad: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: ixor
      // 1b3: tableswitch 29 0 3 -150 -169 -288 -142
      // 1d0: aconst_null
      // 1d1: athrow
      // try (27 -> 30): 31 java/lang/IllegalArgumentException
      // try (43 -> 56): 57 java/lang/IllegalArgumentException
      // try (62 -> 72): 77 java/lang/IllegalArgumentException
      // try (100 -> 109): 110 java/lang/IllegalArgumentException
      // try (115 -> 125): 125 java/lang/IllegalArgumentException
      // try (150 -> 161): 162 java/lang/IllegalArgumentException
      // try (159 -> 167): 168 java/lang/IllegalArgumentException
      // try (166 -> 174): 174 java/lang/IllegalArgumentException
   }

   final void P(Object[] param1) {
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
      // 0a: lstore 5
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 4
      // 21: pop
      // 22: getstatic a/jb.d J
      // 25: lload 5
      // 27: lxor
      // 28: lstore 5
      // 2a: lload 5
      // 2c: dup2
      // 2d: ldc2_w 118713934528906
      // 30: lxor
      // 31: lstore 7
      // 33: pop2
      // 34: ldc2_w -6663713537530433946
      // 37: lload 5
      // 39: invokedynamic E (JJ)I bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: istore 9
      // 40: iload 4
      // 42: aload 0
      // 43: getfield a/jb.U [J
      // 46: arraylength
      // 47: if_icmpne 76
      // 4a: aload 0
      // 4b: lload 5
      // 4d: lconst_0
      // 4e: lcmp
      // 4f: iflt 8d
      // 52: sipush 21039
      // 55: ldc2_w 9123101688144727602
      // 58: lload 5
      // 5a: lxor
      // 5b: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: putfield a/jb.V Z
      // 63: iload 9
      // 65: ifne 8c
      // 68: goto 76
      // 6b: ldc2_w -6663591185352266436
      // 6e: lload 5
      // 70: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 0
      // 77: getfield a/jb.U [J
      // 7a: iload 4
      // 7c: lload 2
      // 7d: lastore
      // 7e: goto 8c
      // 81: ldc2_w -6663591185352266436
      // 84: lload 5
      // 86: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 0
      // 8d: lload 7
      // 8f: iload 4
      // 91: bipush 2
      // 92: anewarray 4
      // 95: dup_x1
      // 96: swap
      // 97: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9a: bipush 1
      // 9b: swap
      // 9c: aastore
      // 9d: dup_x2
      // 9e: dup_x2
      // 9f: pop
      // a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a3: bipush 0
      // a4: swap
      // a5: aastore
      // a6: invokevirtual a/jb.A ([Ljava/lang/Object;)V
      // a9: return
      // try (34 -> 52): 53 java/lang/IllegalArgumentException
      // try (39 -> 62): 63 java/lang/IllegalArgumentException
   }

   final void S(Object[] param1) {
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
      // 0c: getstatic a/jb.d J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 111919188627646
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 6590962512764180116
      // 1e: lload 2
      // 1f: invokedynamic E (JJ)I bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 6
      // 26: aload 0
      // 27: dup
      // 28: iload 6
      // 2a: ifeq 59
      // 2d: getfield a/jb.T I
      // 30: bipush 1
      // 31: iadd
      // 32: dup_x1
      // 33: putfield a/jb.T I
      // 36: aload 0
      // 37: getfield a/jb.J I
      // 3a: if_icmplt 7b
      // 3d: goto 4a
      // 40: ldc2_w 6589995184826062286
      // 43: lload 2
      // 44: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: aload 0
      // 4c: goto 59
      // 4f: ldc2_w 6589995184826062286
      // 52: lload 2
      // 53: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: getfield a/jb.U [J
      // 5c: arraylength
      // 5d: bipush 2
      // 5e: imul
      // 5f: lload 4
      // 61: dup2_x1
      // 62: pop2
      // 63: bipush 2
      // 64: anewarray 4
      // 67: dup_x1
      // 68: swap
      // 69: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6c: bipush 1
      // 6d: swap
      // 6e: aastore
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: bipush 0
      // 76: swap
      // 77: aastore
      // 78: invokevirtual a/jb.G ([Ljava/lang/Object;)V
      // 7b: return
      // try (22 -> 34): 35 java/lang/IllegalArgumentException
      // try (26 -> 41): 42 java/lang/IllegalArgumentException
   }

   final void w(Object[] param1) {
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
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: pop
      // 017: getstatic a/jb.d J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 39512649807236
      // 022: lxor
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w 75814261965160
      // 029: lxor
      // 02a: lstore 7
      // 02c: pop2
      // 02d: aload 0
      // 02e: dup
      // 02f: getfield a/jb.T I
      // 032: bipush 1
      // 033: isub
      // 034: putfield a/jb.T I
      // 037: ldc2_w -1717585350685350454
      // 03a: lload 2
      // 03b: invokedynamic E (JJ)I bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: aload 0
      // 041: iload 4
      // 043: lload 7
      // 045: bipush 2
      // 046: anewarray 4
      // 049: dup_x2
      // 04a: dup_x2
      // 04b: pop
      // 04c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04f: bipush 1
      // 050: swap
      // 051: aastore
      // 052: dup_x1
      // 053: swap
      // 054: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 057: bipush 0
      // 058: swap
      // 059: aastore
      // 05a: invokevirtual a/jb.b ([Ljava/lang/Object;)V
      // 05d: istore 9
      // 05f: iload 4
      // 061: iload 9
      // 063: ifeq 0ab
      // 066: aload 0
      // 067: getfield a/jb.U [J
      // 06a: arraylength
      // 06b: if_icmpne 0a9
      // 06e: goto 07b
      // 071: ldc2_w -1717426227887593840
      // 074: lload 2
      // 075: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: aload 0
      // 07c: sipush 13634
      // 07f: ldc2_w 6612914449116603119
      // 082: lload 2
      // 083: lxor
      // 084: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: putfield a/jb.V Z
      // 08c: aload 0
      // 08d: iload 4
      // 08f: bipush 1
      // 090: anewarray 4
      // 093: dup_x1
      // 094: swap
      // 095: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 098: bipush 0
      // 099: swap
      // 09a: aastore
      // 09b: invokevirtual a/jb.s ([Ljava/lang/Object;)V
      // 09e: return
      // 09f: ldc2_w -1717426227887593840
      // 0a2: lload 2
      // 0a3: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: iload 4
      // 0ab: istore 11
      // 0ad: iload 11
      // 0af: dup
      // 0b0: istore 10
      // 0b2: bipush 1
      // 0b3: iadd
      // 0b4: aload 0
      // 0b5: getfield a/jb.x I
      // 0b8: iand
      // 0b9: istore 11
      // 0bb: aload 0
      // 0bc: getfield a/jb.U [J
      // 0bf: iload 11
      // 0c1: laload
      // 0c2: dup2
      // 0c3: lstore 12
      // 0c5: lconst_0
      // 0c6: lcmp
      // 0c7: ifne 0f0
      // 0ca: aload 0
      // 0cb: getfield a/jb.U [J
      // 0ce: iload 10
      // 0d0: iload 9
      // 0d2: ifeq 0c1
      // 0d5: lconst_0
      // 0d6: lastore
      // 0d7: aload 0
      // 0d8: lload 2
      // 0d9: lconst_0
      // 0da: lcmp
      // 0db: ifle 0cb
      // 0de: iload 10
      // 0e0: bipush 1
      // 0e1: anewarray 4
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: invokevirtual a/jb.s ([Ljava/lang/Object;)V
      // 0ef: return
      // 0f0: lload 12
      // 0f2: invokestatic a/RZ.f (J)I
      // 0f5: aload 0
      // 0f6: getfield a/jb.x I
      // 0f9: iand
      // 0fa: istore 14
      // 0fc: iload 10
      // 0fe: ldc2_w 7474895816264128679
      // 101: lload 2
      // 102: lcmp
      // 103: ifle 18c
      // 106: iload 9
      // 108: ifeq 18c
      // 10b: iload 11
      // 10d: if_icmpgt 18a
      // 110: goto 11d
      // 113: ldc2_w -1717426227887593840
      // 116: lload 2
      // 117: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: iload 10
      // 11f: lload 2
      // 120: ldc2_w -3419276105352881779
      // 123: lcmp
      // 124: iflt 15a
      // 127: iload 9
      // 129: ifeq 15a
      // 12c: goto 139
      // 12f: ldc2_w -1717426227887593840
      // 132: lload 2
      // 133: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: iload 14
      // 13b: if_icmpge 210
      // 13e: goto 14b
      // 141: ldc2_w -1717426227887593840
      // 144: lload 2
      // 145: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: iload 14
      // 14d: goto 15a
      // 150: ldc2_w -1717426227887593840
      // 153: lload 2
      // 154: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: iload 9
      // 15c: lload 2
      // 15d: lconst_0
      // 15e: lcmp
      // 15f: ifle 167
      // 162: ifeq 209
      // 165: iload 11
      // 167: lconst_1
      // 168: lload 2
      // 169: lcmp
      // 16a: ifgt 1fb
      // 16d: if_icmple 1f3
      // 170: goto 17d
      // 173: ldc2_w -1717426227887593840
      // 176: lload 2
      // 177: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: goto 210
      // 180: ldc2_w -1717426227887593840
      // 183: lload 2
      // 184: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: iload 10
      // 18c: iload 9
      // 18e: lload 2
      // 18f: lconst_1
      // 190: lcmp
      // 191: iflt 199
      // 194: ifeq 209
      // 197: iload 14
      // 199: lload 2
      // 19a: lconst_1
      // 19b: lcmp
      // 19c: iflt 1fb
      // 19f: if_icmplt 1f3
      // 1a2: goto 1af
      // 1a5: ldc2_w -1717426227887593840
      // 1a8: lload 2
      // 1a9: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: iload 14
      // 1b1: lload 2
      // 1b2: lconst_0
      // 1b3: lcmp
      // 1b4: iflt 20d
      // 1b7: iload 9
      // 1b9: ifeq 209
      // 1bc: goto 1c9
      // 1bf: ldc2_w -1717426227887593840
      // 1c2: lload 2
      // 1c3: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: athrow
      // 1c9: iload 11
      // 1cb: lconst_0
      // 1cc: lload 2
      // 1cd: lcmp
      // 1ce: ifge 1fb
      // 1d1: if_icmple 1f3
      // 1d4: goto 1e1
      // 1d7: ldc2_w -1717426227887593840
      // 1da: lload 2
      // 1db: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: iload 9
      // 1e3: ifne 210
      // 1e6: goto 1f3
      // 1e9: ldc2_w -1717426227887593840
      // 1ec: lload 2
      // 1ed: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: athrow
      // 1f3: iload 11
      // 1f5: bipush 1
      // 1f6: iadd
      // 1f7: aload 0
      // 1f8: getfield a/jb.x I
      // 1fb: iand
      // 1fc: goto 209
      // 1ff: ldc2_w -1717426227887593840
      // 202: lload 2
      // 203: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: istore 11
      // 20b: iload 9
      // 20d: ifne 0bb
      // 210: aload 0
      // 211: getfield a/jb.U [J
      // 214: iload 10
      // 216: lload 2
      // 217: lconst_0
      // 218: lcmp
      // 219: ifle 0d0
      // 21c: lload 12
      // 21e: lastore
      // 21f: aload 0
      // 220: iload 11
      // 222: iload 10
      // 224: bipush 2
      // 225: anewarray 4
      // 228: dup_x1
      // 229: swap
      // 22a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22d: bipush 1
      // 22e: swap
      // 22f: aastore
      // 230: dup_x1
      // 231: swap
      // 232: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 235: bipush 0
      // 236: swap
      // 237: aastore
      // 238: invokevirtual a/jb.x ([Ljava/lang/Object;)V
      // 23b: aload 0
      // 23c: iload 11
      // 23e: iload 10
      // 240: lload 5
      // 242: bipush 3
      // 243: anewarray 4
      // 246: dup_x2
      // 247: dup_x2
      // 248: pop
      // 249: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24c: bipush 2
      // 24d: swap
      // 24e: aastore
      // 24f: dup_x1
      // 250: swap
      // 251: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 254: bipush 1
      // 255: swap
      // 256: aastore
      // 257: dup_x1
      // 258: swap
      // 259: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 25c: bipush 0
      // 25d: swap
      // 25e: aastore
      // 25f: invokevirtual a/jb.J ([Ljava/lang/Object;)V
      // 262: goto 0ad
      // try (57 -> 64): 65 java/lang/IllegalArgumentException
      // try (60 -> 88): 88 java/lang/IllegalArgumentException
      // try (141 -> 150): 151 java/lang/IllegalArgumentException
      // try (148 -> 162): 163 java/lang/IllegalArgumentException
      // try (155 -> 169): 170 java/lang/IllegalArgumentException
      // try (167 -> 175): 176 java/lang/IllegalArgumentException
      // try (180 -> 192): 193 java/lang/IllegalArgumentException
      // try (186 -> 198): 198 java/lang/IllegalArgumentException
      // try (203 -> 215): 216 java/lang/IllegalArgumentException
      // try (209 -> 227): 228 java/lang/IllegalArgumentException
      // try (220 -> 238): 239 java/lang/IllegalArgumentException
      // try (232 -> 245): 246 java/lang/IllegalArgumentException
      // try (243 -> 256): 257 java/lang/IllegalArgumentException
   }

   final int o(Object[] param1) {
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
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: pop
      // 017: getstatic a/jb.d J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: ldc2_w -8593107301209832565
      // 020: lload 2
      // 021: invokedynamic E (JJ)I bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: iload 4
      // 028: bipush 1
      // 029: iadd
      // 02a: istore 6
      // 02c: istore 5
      // 02e: iload 6
      // 030: aload 0
      // 031: getfield a/jb.U [J
      // 034: arraylength
      // 035: if_icmpge 091
      // 038: aload 0
      // 039: getfield a/jb.U [J
      // 03c: iload 6
      // 03e: laload
      // 03f: lconst_0
      // 040: lcmp
      // 041: iload 5
      // 043: lconst_0
      // 044: lload 2
      // 045: lcmp
      // 046: ifgt 04e
      // 049: ifne 093
      // 04c: iload 5
      // 04e: lconst_0
      // 04f: lload 2
      // 050: lcmp
      // 051: ifge 099
      // 054: ifne 093
      // 057: goto 064
      // 05a: ldc2_w -8593049149166696955
      // 05d: lload 2
      // 05e: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: ifne 091
      // 067: goto 074
      // 06a: ldc2_w -8593049149166696955
      // 06d: lload 2
      // 06e: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: iinc 6 1
      // 077: iload 5
      // 079: ifeq 02e
      // 07c: ldc2_w -1961933426165443321
      // 07f: lload 2
      // 080: lcmp
      // 081: ifgt 091
      // 084: goto 091
      // 087: ldc2_w -8593049149166696955
      // 08a: lload 2
      // 08b: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: iload 6
      // 093: aload 0
      // 094: getfield a/jb.U [J
      // 097: arraylength
      // 098: swap
      // 099: dup_x1
      // 09a: istore 7
      // 09c: iload 5
      // 09e: ifne 0ea
      // 0a1: if_icmpge 0ce
      // 0a4: goto 0b1
      // 0a7: ldc2_w -8593049149166696955
      // 0aa: lload 2
      // 0ab: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: iload 7
      // 0b3: sipush 3285
      // 0b6: ldc2_w 4213563576358796274
      // 0b9: lload 2
      // 0ba: lxor
      // 0bb: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ixor
      // 0c1: istore 8
      // 0c3: iload 5
      // 0c5: lload 2
      // 0c6: lconst_0
      // 0c7: lcmp
      // 0c8: iflt 1f2
      // 0cb: ifeq 1df
      // 0ce: iload 7
      // 0d0: sipush 22896
      // 0d3: ldc2_w 6054079353256390224
      // 0d6: lload 2
      // 0d7: lxor
      // 0d8: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: goto 0ea
      // 0e0: ldc2_w -8593049149166696955
      // 0e3: lload 2
      // 0e4: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: ixor
      // 0eb: istore 8
      // 0ed: iload 5
      // 0ef: lconst_1
      // 0f0: lload 2
      // 0f1: lcmp
      // 0f2: ifge 1f2
      // 0f5: ifeq 1df
      // 0f8: iload 6
      // 0fa: ireturn
      // 0fb: ldc2_w -8593049149166696955
      // 0fe: lload 2
      // 0ff: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: iload 6
      // 107: ldc2_w -744019364364095582
      // 10a: lload 2
      // 10b: lcmp
      // 10c: ifge 16c
      // 10f: aload 0
      // 110: getfield a/jb.U [J
      // 113: arraylength
      // 114: swap
      // 115: iload 5
      // 117: ifne 161
      // 11a: dup_x1
      // 11b: istore 7
      // 11d: lload 2
      // 11e: lconst_1
      // 11f: lcmp
      // 120: ifle 154
      // 123: if_icmpne 145
      // 126: iload 7
      // 128: sipush 32690
      // 12b: ldc2_w 1034033951954077843
      // 12e: lload 2
      // 12f: lxor
      // 130: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: lload 2
      // 136: ldc2_w 8225841957704178745
      // 139: lcmp
      // 13a: ifgt 1f1
      // 13d: ixor
      // 13e: istore 8
      // 140: iload 5
      // 142: ifeq 1df
      // 145: iload 7
      // 147: sipush 980
      // 14a: ldc2_w 6045247648596063483
      // 14d: lload 2
      // 14e: lxor
      // 14f: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: goto 161
      // 157: ldc2_w -8593049149166696955
      // 15a: lload 2
      // 15b: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: ixor
      // 162: lload 2
      // 163: lconst_1
      // 164: lcmp
      // 165: ifle 1f2
      // 168: istore 8
      // 16a: iload 5
      // 16c: ifeq 1df
      // 16f: aload 0
      // 170: getfield a/jb.V Z
      // 173: lload 2
      // 174: lconst_1
      // 175: lcmp
      // 176: iflt 1d5
      // 179: dup
      // 17a: iload 5
      // 17c: ifne 1d0
      // 17f: goto 18c
      // 182: ldc2_w -8593049149166696955
      // 185: lload 2
      // 186: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: istore 7
      // 18e: lload 2
      // 18f: lconst_1
      // 190: lcmp
      // 191: iflt 1b6
      // 194: ifeq 1b4
      // 197: iload 7
      // 199: sipush 32131
      // 19c: lload 2
      // 19d: lconst_0
      // 19e: lcmp
      // 19f: ifle 1f1
      // 1a2: ldc2_w 3576834822297520814
      // 1a5: lload 2
      // 1a6: lxor
      // 1a7: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ixor
      // 1ad: istore 8
      // 1af: iload 5
      // 1b1: ifeq 1df
      // 1b4: iload 7
      // 1b6: sipush 7477
      // 1b9: ldc2_w 4751825803001588246
      // 1bc: lload 2
      // 1bd: lxor
      // 1be: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: goto 1d0
      // 1c6: ldc2_w -8593049149166696955
      // 1c9: lload 2
      // 1ca: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: athrow
      // 1d0: ixor
      // 1d1: istore 8
      // 1d3: iload 5
      // 1d5: ifeq 1df
      // 1d8: iload 6
      // 1da: goto 1de
      // 1dd: bipush -1
      // 1de: ireturn
      // 1df: iload 8
      // 1e1: iload 7
      // 1e3: ixor
      // 1e4: sipush 32690
      // 1e7: ldc2_w 1034033951954077843
      // 1ea: lload 2
      // 1eb: lxor
      // 1ec: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ixor
      // 1f2: tableswitch 38 0 5 -131 -21 -26 -237 -250 -21
      // 218: aconst_null
      // 219: athrow
      // try (31 -> 49): 50 java/lang/IllegalArgumentException
      // try (43 -> 55): 56 java/lang/IllegalArgumentException
      // try (54 -> 63): 68 java/lang/IllegalArgumentException
      // try (79 -> 82): 83 java/lang/IllegalArgumentException
      // try (95 -> 107): 108 java/lang/IllegalArgumentException
      // try (114 -> 122): 122 java/lang/IllegalArgumentException
      // try (156 -> 164): 165 java/lang/IllegalArgumentException
      // try (175 -> 186): 187 java/lang/IllegalArgumentException
      // try (209 -> 217): 218 java/lang/IllegalArgumentException
   }

   final void c(Object[] param1) {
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
      // 004: checkcast java/util/function/IntPredicate
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/jb.d J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 6193138877739
      // 01f: lxor
      // 020: lstore 5
      // 022: pop2
      // 023: ldc2_w -1400576347905726556
      // 026: lload 2
      // 027: invokedynamic E (JJ)I bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: istore 7
      // 02e: aload 0
      // 02f: getfield a/jb.V Z
      // 032: dup
      // 033: istore 10
      // 035: iload 7
      // 037: ifne 084
      // 03a: ifeq 067
      // 03d: goto 04a
      // 040: ldc2_w -1400520421318385110
      // 043: lload 2
      // 044: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: iload 10
      // 04c: sipush 16880
      // 04f: ldc2_w 9064356711497323251
      // 052: lload 2
      // 053: lxor
      // 054: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ixor
      // 05a: istore 11
      // 05c: iload 7
      // 05e: lconst_1
      // 05f: lload 2
      // 060: lcmp
      // 061: ifge 243
      // 064: ifeq 230
      // 067: iload 10
      // 069: sipush 16873
      // 06c: ldc2_w 7275854503058428643
      // 06f: lload 2
      // 070: lxor
      // 071: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ixor
      // 077: goto 084
      // 07a: ldc2_w -1400520421318385110
      // 07d: lload 2
      // 07e: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: istore 11
      // 086: iload 7
      // 088: lload 2
      // 089: lconst_1
      // 08a: lcmp
      // 08b: ifle 243
      // 08e: ifeq 230
      // 091: aload 4
      // 093: aload 0
      // 094: getfield a/jb.U [J
      // 097: arraylength
      // 098: invokeinterface java/util/function/IntPredicate.test (I)Z 2
      // 09d: iload 7
      // 09f: ifne 0fb
      // 0a2: lload 2
      // 0a3: lconst_1
      // 0a4: lcmp
      // 0a5: ifle 0ff
      // 0a8: goto 0b5
      // 0ab: ldc2_w -1400520421318385110
      // 0ae: lload 2
      // 0af: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: dup
      // 0b6: lconst_1
      // 0b7: lload 2
      // 0b8: lcmp
      // 0b9: ifge 0ed
      // 0bc: istore 10
      // 0be: ifeq 0de
      // 0c1: iload 10
      // 0c3: sipush 26951
      // 0c6: ldc2_w 1184770801391794758
      // 0c9: lload 2
      // 0ca: lxor
      // 0cb: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ixor
      // 0d1: lload 2
      // 0d2: lconst_0
      // 0d3: lcmp
      // 0d4: ifle 243
      // 0d7: istore 11
      // 0d9: iload 7
      // 0db: ifeq 230
      // 0de: iload 10
      // 0e0: sipush 26603
      // 0e3: ldc2_w 3380538087675852012
      // 0e6: lload 2
      // 0e7: lxor
      // 0e8: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ixor
      // 0ee: goto 0fb
      // 0f1: ldc2_w -1400520421318385110
      // 0f4: lload 2
      // 0f5: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: istore 11
      // 0fd: iload 7
      // 0ff: ldc2_w -7176763311671780361
      // 102: lload 2
      // 103: lcmp
      // 104: ifge 243
      // 107: ifeq 230
      // 10a: aload 0
      // 10b: aload 0
      // 10c: getfield a/jb.U [J
      // 10f: arraylength
      // 110: lload 5
      // 112: dup2_x1
      // 113: pop2
      // 114: bipush 2
      // 115: anewarray 4
      // 118: dup_x1
      // 119: swap
      // 11a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11d: bipush 1
      // 11e: swap
      // 11f: aastore
      // 120: dup_x2
      // 121: dup_x2
      // 122: pop
      // 123: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 126: bipush 0
      // 127: swap
      // 128: aastore
      // 129: invokevirtual a/jb.w ([Ljava/lang/Object;)V
      // 12c: goto 139
      // 12f: ldc2_w -1400520421318385110
      // 132: lload 2
      // 133: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: bipush 0
      // 13a: istore 8
      // 13c: aload 0
      // 13d: getfield a/jb.U [J
      // 140: iload 8
      // 142: laload
      // 143: lconst_0
      // 144: lcmp
      // 145: ifeq 150
      // 148: iinc 8 1
      // 14b: iload 7
      // 14d: ifeq 13c
      // 150: lconst_0
      // 151: lload 2
      // 152: lcmp
      // 153: ifgt 14b
      // 156: iload 8
      // 158: bipush 1
      // 159: iadd
      // 15a: aload 0
      // 15b: getfield a/jb.x I
      // 15e: iand
      // 15f: istore 9
      // 161: iload 9
      // 163: iload 8
      // 165: if_icmpeq 1fc
      // 168: aload 0
      // 169: getfield a/jb.U [J
      // 16c: iload 9
      // 16e: laload
      // 16f: lconst_0
      // 170: lcmp
      // 171: iload 7
      // 173: ifne 1f5
      // 176: ifeq 1ec
      // 179: goto 186
      // 17c: ldc2_w -1400520421318385110
      // 17f: lload 2
      // 180: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: aload 4
      // 188: iload 9
      // 18a: invokeinterface java/util/function/IntPredicate.test (I)Z 2
      // 18f: lconst_1
      // 190: lload 2
      // 191: lcmp
      // 192: ifgt 1f9
      // 195: iload 7
      // 197: ifne 1f5
      // 19a: goto 1a7
      // 19d: ldc2_w -1400520421318385110
      // 1a0: lload 2
      // 1a1: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: ifeq 1ec
      // 1aa: goto 1b7
      // 1ad: ldc2_w -1400520421318385110
      // 1b0: lload 2
      // 1b1: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: athrow
      // 1b7: aload 0
      // 1b8: lload 5
      // 1ba: iload 9
      // 1bc: bipush 2
      // 1bd: anewarray 4
      // 1c0: dup_x1
      // 1c1: swap
      // 1c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c5: bipush 1
      // 1c6: swap
      // 1c7: aastore
      // 1c8: dup_x2
      // 1c9: dup_x2
      // 1ca: pop
      // 1cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ce: bipush 0
      // 1cf: swap
      // 1d0: aastore
      // 1d1: invokevirtual a/jb.w ([Ljava/lang/Object;)V
      // 1d4: iload 7
      // 1d6: lconst_0
      // 1d7: lload 2
      // 1d8: lcmp
      // 1d9: ifgt 163
      // 1dc: ifeq 161
      // 1df: goto 1ec
      // 1e2: ldc2_w -1400520421318385110
      // 1e5: lload 2
      // 1e6: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: athrow
      // 1ec: iload 9
      // 1ee: bipush 1
      // 1ef: iadd
      // 1f0: aload 0
      // 1f1: getfield a/jb.x I
      // 1f4: iand
      // 1f5: istore 9
      // 1f7: iload 7
      // 1f9: ifeq 161
      // 1fc: lload 2
      // 1fd: lconst_0
      // 1fe: lcmp
      // 1ff: iflt 168
      // 202: ldc2_w -1400394459322434380
      // 205: lload 2
      // 206: invokedynamic E (JJ)Z bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: lload 2
      // 20c: lconst_1
      // 20d: lcmp
      // 20e: iflt 219
      // 211: ifeq 22f
      // 214: iinc 7 1
      // 217: iload 7
      // 219: ldc2_w -1400435921426503515
      // 21c: lload 2
      // 21d: invokedynamic E (IJJ)V bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: goto 22f
      // 225: ldc2_w -1400520421318385110
      // 228: lload 2
      // 229: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: athrow
      // 22f: return
      // 230: iload 11
      // 232: iload 10
      // 234: ixor
      // 235: sipush 16873
      // 238: ldc2_w 7275854503058428643
      // 23b: lload 2
      // 23c: lxor
      // 23d: invokedynamic m (IJ)I bsm=a/jb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: ixor
      // 243: tableswitch 29 0 3 -266 -434 -313 -266
      // 260: aconst_null
      // 261: athrow
      // try (31 -> 34): 35 java/lang/IllegalArgumentException
      // try (47 -> 60): 61 java/lang/IllegalArgumentException
      // try (66 -> 79): 84 java/lang/IllegalArgumentException
      // try (107 -> 116): 117 java/lang/IllegalArgumentException
      // try (122 -> 151): 152 java/lang/IllegalArgumentException
      // try (182 -> 191): 192 java/lang/IllegalArgumentException
      // try (190 -> 205): 206 java/lang/IllegalArgumentException
      // try (196 -> 211): 212 java/lang/IllegalArgumentException
      // try (210 -> 241): 242 java/lang/IllegalArgumentException
      // try (255 -> 272): 273 java/lang/IllegalArgumentException
   }

   final void a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = d ^ var2;
      Arrays.fill(this.U, 0L);
      this.V = (boolean)a<"m">(13634, 6612880069180427349L ^ var2);
      this.T = a<"m">(13634, 6612880069180427349L ^ var2);
   }

   void A(Object[] var1) {
   }

   void b(Object[] var1) {
   }

   void J(Object[] var1) {
   }

   private void G(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: pop
      // 016: getstatic a/jb.d J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 45801822113365
      // 021: lxor
      // 022: lstore 5
      // 024: pop2
      // 025: aload 0
      // 026: getfield a/jb.U [J
      // 029: astore 8
      // 02b: aload 8
      // 02d: arraylength
      // 02e: bipush 1
      // 02f: iadd
      // 030: newarray 10
      // 032: astore 9
      // 034: aload 0
      // 035: iload 2
      // 036: newarray 11
      // 038: putfield a/jb.U [J
      // 03b: ldc2_w -3866183054936242245
      // 03e: lload 3
      // 03f: invokedynamic E (JJ)I bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: aload 0
      // 045: iload 2
      // 046: bipush 1
      // 047: isub
      // 048: putfield a/jb.x I
      // 04b: istore 7
      // 04d: aload 0
      // 04e: iload 2
      // 04f: bipush 1
      // 050: anewarray 4
      // 053: dup_x1
      // 054: swap
      // 055: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 058: bipush 0
      // 059: swap
      // 05a: aastore
      // 05b: invokestatic a/RZ.z ([Ljava/lang/Object;)I
      // 05e: putfield a/jb.J I
      // 061: bipush 0
      // 062: istore 10
      // 064: iload 10
      // 066: aload 8
      // 068: arraylength
      // 069: if_icmpge 10f
      // 06c: iload 7
      // 06e: ifeq 15c
      // 071: aload 8
      // 073: iload 10
      // 075: laload
      // 076: lstore 11
      // 078: lload 11
      // 07a: iload 7
      // 07c: ifeq 0be
      // 07f: lconst_0
      // 080: lcmp
      // 081: ifne 0af
      // 084: goto 091
      // 087: ldc2_w -3865462635746425631
      // 08a: lload 3
      // 08b: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: aload 9
      // 093: iload 10
      // 095: bipush -1
      // 096: iastore
      // 097: lconst_0
      // 098: lload 3
      // 099: lcmp
      // 09a: ifgt 10a
      // 09d: iload 7
      // 09f: ifne 107
      // 0a2: goto 0af
      // 0a5: ldc2_w -3865462635746425631
      // 0a8: lload 3
      // 0a9: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: lload 11
      // 0b1: goto 0be
      // 0b4: ldc2_w -3865462635746425631
      // 0b7: lload 3
      // 0b8: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: invokestatic a/RZ.f (J)I
      // 0c1: aload 0
      // 0c2: getfield a/jb.x I
      // 0c5: iand
      // 0c6: istore 13
      // 0c8: aload 0
      // 0c9: getfield a/jb.U [J
      // 0cc: iload 13
      // 0ce: laload
      // 0cf: lconst_0
      // 0d0: lcmp
      // 0d1: ifeq 0ef
      // 0d4: iload 13
      // 0d6: bipush 1
      // 0d7: iadd
      // 0d8: aload 0
      // 0d9: getfield a/jb.x I
      // 0dc: iload 7
      // 0de: ifeq 069
      // 0e1: iand
      // 0e2: lconst_0
      // 0e3: lload 3
      // 0e4: lcmp
      // 0e5: ifge 06e
      // 0e8: istore 13
      // 0ea: iload 7
      // 0ec: ifne 0c8
      // 0ef: aload 0
      // 0f0: getfield a/jb.U [J
      // 0f3: iload 13
      // 0f5: ldc2_w -4884061394223576771
      // 0f8: lload 3
      // 0f9: lcmp
      // 0fa: ifge 075
      // 0fd: lload 11
      // 0ff: lastore
      // 100: aload 9
      // 102: iload 10
      // 104: iload 13
      // 106: iastore
      // 107: iinc 10 1
      // 10a: iload 7
      // 10c: ifne 064
      // 10f: lload 3
      // 110: lconst_1
      // 111: lcmp
      // 112: ifle 06c
      // 115: aload 9
      // 117: aload 8
      // 119: arraylength
      // 11a: aload 0
      // 11b: getfield a/jb.V Z
      // 11e: iload 7
      // 120: ifeq 134
      // 123: ifeq 137
      // 126: goto 133
      // 129: ldc2_w -3865462635746425631
      // 12c: lload 3
      // 12d: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: iload 2
      // 134: goto 138
      // 137: bipush -1
      // 138: iastore
      // 139: aload 0
      // 13a: lload 5
      // 13c: iload 2
      // 13d: aload 9
      // 13f: bipush 3
      // 140: anewarray 4
      // 143: dup_x1
      // 144: swap
      // 145: bipush 2
      // 146: swap
      // 147: aastore
      // 148: dup_x1
      // 149: swap
      // 14a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14d: bipush 1
      // 14e: swap
      // 14f: aastore
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: invokevirtual a/jb.C ([Ljava/lang/Object;)V
      // 15c: return
      // try (70 -> 76): 77 java/lang/IllegalArgumentException
      // try (73 -> 91): 92 java/lang/IllegalArgumentException
      // try (81 -> 97): 98 java/lang/IllegalArgumentException
      // try (149 -> 157): 158 java/lang/IllegalArgumentException
   }

   public static void h(int var0) {
      P = var0;
   }

   public static int u() {
      return P;
   }

   public static int m() {
      int var0 = u();
      return var0 == 0 ? 110 : 0;
   }

   static {
      long var11 = d ^ 104493416957901L;
      b();
      c<"E">(0, 459080485062099563L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[18];
      int var3 = 0;
      String var4 = "\u000eÔ;å$Ný\u0098>\u0010\u009b·¬\u0092É\u0007bò\u0097'\u008c²ö\u000e¤\u009c\u0006\u00adë\u0000\u0080Ý\u009f´Î\u001ahÂð\u0084æêè5\u001f\u0087\nº\u0006ç\u0099F\u0012°\u0096eÿ\t¤Á»5\u0093\u0099WFY&ã\u00891\f\u0080\u001e¹\u00193DÿèöOëÞõ)\u001a\u009c§\u009eÂ/q1\u00adÔ@=þ\u0019Úø\u0093þßm\u0084LLJßÃ¼q`Ù\u0014we4I\u0005<!\u001b1A\u007f";
      int var5 = "\u000eÔ;å$Ný\u0098>\u0010\u009b·¬\u0092É\u0007bò\u0097'\u008c²ö\u000e¤\u009c\u0006\u00adë\u0000\u0080Ý\u009f´Î\u001ahÂð\u0084æêè5\u001f\u0087\nº\u0006ç\u0099F\u0012°\u0096eÿ\t¤Á»5\u0093\u0099WFY&ã\u00891\f\u0080\u001e¹\u00193DÿèöOëÞõ)\u001a\u009c§\u009eÂ/q1\u00adÔ@=þ\u0019Úø\u0093þßm\u0084LLJßÃ¼q`Ù\u0014we4I\u0005<!\u001b1A\u007f"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     f = var6;
                     g = new ConcurrentHashMap();
                     r = a<"m">(20978, var11 ^ 4840662790760867897L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "Ô®\u0003»Îß3\u009fz#ç¯ç\u0086L½";
                  var5 = "Ô®\u0003»Îß3\u009fz#ç¯ç\u0086L½".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32660;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/jb", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/jb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 12;
         case 1 -> 13;
         case 2 -> 2;
         case 3 -> 62;
         case 4 -> 39;
         case 5 -> 16;
         case 6 -> 11;
         case 7 -> 49;
         case 8 -> 60;
         case 9 -> 19;
         case 10 -> 56;
         case 11 -> 25;
         case 12 -> 20;
         case 13 -> 41;
         case 14 -> 3;
         case 15 -> 43;
         case 16 -> 10;
         case 17 -> 46;
         case 18 -> 37;
         case 19 -> 21;
         case 20 -> 61;
         case 21 -> 7;
         case 22 -> 27;
         case 23 -> 35;
         case 24 -> 31;
         case 25 -> 45;
         case 26 -> 32;
         case 27 -> 48;
         case 28 -> 40;
         case 29 -> 14;
         case 30 -> 54;
         case 31 -> 0;
         case 32 -> 33;
         case 33 -> 59;
         case 34 -> 26;
         case 35 -> 1;
         case 36 -> 42;
         case 37 -> 44;
         case 38 -> 52;
         case 39 -> 9;
         case 40 -> 5;
         case 41 -> 63;
         case 42 -> 53;
         case 43 -> 17;
         case 44 -> 38;
         case 45 -> 22;
         case 46 -> 30;
         case 47 -> 24;
         case 48 -> 47;
         case 49 -> 36;
         case 50 -> 28;
         case 51 -> 55;
         case 52 -> 58;
         case 53 -> 8;
         case 54 -> 57;
         case 55 -> 34;
         case 56 -> 50;
         case 57 -> 4;
         case 58 -> 51;
         case 59 -> 18;
         case 60 -> 23;
         case 61 -> 15;
         case 62 -> 29;
         default -> 6;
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

      m[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      k[0] = "Xu$Q";
      k[1] = "v\n\b?m\u0003}\u0005\u0019p\n\u0003p\u000e\u0019?/.n\f\u000b3&\u0001h.\u0006=&\u001fh\u0002\u00110";
      k[2] = int.class;
      m[2] = "java/lang/Integer";
      k[3] = void.class;
      m[3] = "java/lang/Void";
      k[4] = "?\u0018^\u000f";
      k[5] = boolean.class;
      m[5] = "java/lang/Boolean";
      k[6] = "/k_X\u0007[$dN\u0017fU/oJM";
      k[7] = "V'j!e;\u0003i:\u001ddX\u0003<im81E4ix\u0001";
      k[8] = "\t0.$fA\\~~\u0018\u007f\"\\+-h;K\u001a#-}\u0002";
      k[9] = "9\u001f\u0015+qSlQE\u0017|0lQ\u0000zuK+\t\u0006k\u0015\td\u0019\u0014wnN<\u001f\u0005\u0017";
      k[10] = "{C\u00042\u000b}.\rT\u000e\u000f\u001e.X\u0007~VwhP\u0007ko$sNY7R|s\u0002\u0017\u000e";
      k[11] = "kZ_4\u000b\u001e*_T1e\u001bP\u000fDb\u001f\u0000kHZnY{";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, jb.class.getClassLoader());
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

      String var6 = m[var4];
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
            var12 = b(461952138490998L, 0L);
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

      String var6 = m[var4];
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
            var23 = b(461952138490998L, 0L);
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
            var23 = b(461952138490998L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 'P' && var8 != 'p' && var8 != 'j') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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
         throw new RuntimeException("a/jb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
