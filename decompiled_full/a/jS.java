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
import java.util.NoSuchElementException;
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

public class jS<V> extends j4<V> {
   private static final int N;
   private int[] B;
   private int[] X;
   private int l;
   private int w;
   private static final long a = odd.wc(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] e;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final Object[] p = new Object[13];
   private static final String[] s = new String[13];

   public jS() {
      long var1 = a ^ 108312494212737L;
      super();
      this.l = b<"m">(2496, 9208676257742856045L ^ var1);
      this.w = b<"m">(2496, 9208676257742856045L ^ var1);
      this.B = h(new Object[]{this.J(new Object[0])});
      this.X = h(new Object[]{this.J(new Object[0])});
   }

   public @Nullable V V(long var1, V var3) {
      long var4 = a ^ 87040522190188L;
      long var6 = var4 ^ 45728569678074L;
      long var8 = var4 ^ 99153012120766L;
      long var10 = var4 ^ 128450883826460L;
      Object[] var10004 = new Object[]{null, var8};
      var10004[0] = var1;
      int var12 = this.W(var10004);

      try {
         if (var12 < 0) {
            return this.F(var1, (V)var3);
         }
      } catch (NoSuchElementException var14) {
         throw e<"S">(var14, -8984046572834034650L, var4);
      }

      Object var13 = this.w(new Object[]{var12});
      this.q[var12] = var3;
      var10004 = new Object[]{null, var12};
      var10004[0] = var10;
      this.M(var10004);
      var10004 = new Object[]{null, var12};
      var10004[0] = var6;
      this.m(var10004);
      return (V)var13;
   }

   public V p() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jS.a J
      // 03: ldc2_w 37318393355201
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 14689515539524
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 2738155465512614521
      // 13: lload 1
      // 14: invokedynamic S (JJ)I bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: iload 5
      // 1e: ifne 5e
      // 21: getfield a/jS.l I
      // 24: bipush -1
      // 25: if_icmpne 4a
      // 28: goto 35
      // 2b: ldc2_w 2737959757890112139
      // 2e: lload 1
      // 2f: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: new java/util/NoSuchElementException
      // 38: dup
      // 39: getstatic a/jS.c Ljava/lang/String;
      // 3c: invokespecial java/util/NoSuchElementException.<init> (Ljava/lang/String;)V
      // 3f: athrow
      // 40: ldc2_w 2737959757890112139
      // 43: lload 1
      // 44: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: aload 0
      // 4c: getfield a/jS.l I
      // 4f: bipush 1
      // 50: anewarray 51
      // 53: dup_x1
      // 54: swap
      // 55: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 58: bipush 0
      // 59: swap
      // 5a: aastore
      // 5b: invokevirtual a/jS.w ([Ljava/lang/Object;)Ljava/lang/Object;
      // 5e: astore 6
      // 60: aload 0
      // 61: aload 0
      // 62: getfield a/jS.l I
      // 65: lload 3
      // 66: dup2_x1
      // 67: pop2
      // 68: bipush 2
      // 69: anewarray 51
      // 6c: dup_x1
      // 6d: swap
      // 6e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 71: bipush 1
      // 72: swap
      // 73: aastore
      // 74: dup_x2
      // 75: dup_x2
      // 76: pop
      // 77: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7a: bipush 0
      // 7b: swap
      // 7c: aastore
      // 7d: invokevirtual a/jS.w ([Ljava/lang/Object;)V
      // 80: aload 6
      // 82: areturn
      // try (14 -> 20): 21 java/util/NoSuchElementException
      // try (17 -> 30): 30 java/util/NoSuchElementException
   }

   @Override
   public void E() {
      long var1 = a ^ 84592472407356L;
      super.E();
      Arrays.fill(this.B, -1);
      Arrays.fill(this.X, -1);
      this.l = b<"m">(2496, 9208704730076587216L ^ var1);
      this.w = b<"m">(2496, 9208704730076587216L ^ var1);
   }

   @Override
   int T(Object[] var1) {
      return this.l;
   }

   @Override
   int x(Object[] var1) {
      int var2 = (Integer)var1[1];
      return this.X[var2];
   }

   @Override
   void A(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      long var5 = var3 ^ 93785287047588L;
      Object[] var10004 = new Object[]{null, var2};
      var10004[0] = var5;
      this.m(var10004);
   }

   @Override
   void b(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      long var5 = var2 ^ 129661529233676L;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var5;
      this.M(var10004);
   }

   @Override
   void J(Object[] param1) {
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
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 3
      // 020: pop
      // 021: aload 0
      // 022: getfield a/jS.B [I
      // 025: iload 2
      // 026: iaload
      // 027: istore 7
      // 029: ldc2_w 6750491935279046659
      // 02c: lload 3
      // 02d: invokedynamic S (JJ)I bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aload 0
      // 033: getfield a/jS.X [I
      // 036: iload 2
      // 037: iaload
      // 038: istore 8
      // 03a: aload 0
      // 03b: getfield a/jS.B [I
      // 03e: iload 5
      // 040: iload 7
      // 042: iastore
      // 043: istore 6
      // 045: aload 0
      // 046: getfield a/jS.X [I
      // 049: iload 5
      // 04b: iload 6
      // 04d: lconst_0
      // 04e: lload 3
      // 04f: lcmp
      // 050: ifgt 0c5
      // 053: ifeq 0c3
      // 056: iload 8
      // 058: iastore
      // 059: iload 7
      // 05b: bipush -1
      // 05c: if_icmpne 0bd
      // 05f: goto 06c
      // 062: ldc2_w 6750375908119655130
      // 065: lload 3
      // 066: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 0
      // 06d: iload 5
      // 06f: putfield a/jS.l I
      // 072: ldc2_w 2969413584926210014
      // 075: lload 3
      // 076: lcmp
      // 077: ifle 0c6
      // 07a: iload 6
      // 07c: ifne 0c6
      // 07f: goto 08c
      // 082: ldc2_w 6750375908119655130
      // 085: lload 3
      // 086: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: ldc2_w 6750659697075615959
      // 08f: lload 3
      // 090: invokedynamic S (JJ)Z bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ifeq 0b3
      // 098: goto 0a5
      // 09b: ldc2_w 6750375908119655130
      // 09e: lload 3
      // 09f: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: bipush 0
      // 0a6: goto 0b4
      // 0a9: ldc2_w 6750375908119655130
      // 0ac: lload 3
      // 0ad: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: bipush 1
      // 0b4: ldc2_w 6750415784652528763
      // 0b7: lload 3
      // 0b8: invokedynamic S (ZJJ)V bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: aload 0
      // 0be: getfield a/jS.X [I
      // 0c1: iload 7
      // 0c3: iload 5
      // 0c5: iastore
      // 0c6: iload 8
      // 0c8: lload 3
      // 0c9: ldc2_w 6344215234874101160
      // 0cc: lcmp
      // 0cd: ifgt 0e4
      // 0d0: bipush -1
      // 0d1: if_icmpne 0f4
      // 0d4: aload 0
      // 0d5: ldc2_w 1390929710573357866
      // 0d8: lload 3
      // 0d9: lcmp
      // 0da: ifle 112
      // 0dd: iload 5
      // 0df: putfield a/jS.w I
      // 0e2: iload 6
      // 0e4: ifne 10a
      // 0e7: goto 0f4
      // 0ea: ldc2_w 6750375908119655130
      // 0ed: lload 3
      // 0ee: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: getfield a/jS.B [I
      // 0f8: iload 8
      // 0fa: iload 5
      // 0fc: iastore
      // 0fd: goto 10a
      // 100: ldc2_w 6750375908119655130
      // 103: lload 3
      // 104: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: aload 0
      // 10b: getfield a/jS.B [I
      // 10e: iload 2
      // 10f: bipush -1
      // 110: iastore
      // 111: aload 0
      // 112: getfield a/jS.X [I
      // 115: iload 2
      // 116: bipush -1
      // 117: iastore
      // 118: return
      // try (39 -> 53): 54 java/util/NoSuchElementException
      // try (48 -> 67): 68 java/util/NoSuchElementException
      // try (58 -> 76): 77 java/util/NoSuchElementException
      // try (72 -> 83): 83 java/util/NoSuchElementException
      // try (96 -> 112): 113 java/util/NoSuchElementException
      // try (103 -> 122): 123 java/util/NoSuchElementException
   }

   @Override
   void C(Object[] param1) {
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
      // 014: istore 5
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast [I
      // 01c: astore 2
      // 01d: pop
      // 01e: lload 3
      // 01f: dup2
      // 020: ldc2_w 0
      // 023: lxor
      // 024: lstore 6
      // 026: pop2
      // 027: aload 0
      // 028: lload 6
      // 02a: iload 5
      // 02c: aload 2
      // 02d: bipush 3
      // 02e: anewarray 51
      // 031: dup_x1
      // 032: swap
      // 033: bipush 2
      // 034: swap
      // 035: aastore
      // 036: dup_x1
      // 037: swap
      // 038: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 03b: bipush 1
      // 03c: swap
      // 03d: aastore
      // 03e: dup_x2
      // 03f: dup_x2
      // 040: pop
      // 041: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 044: bipush 0
      // 045: swap
      // 046: aastore
      // 047: invokespecial a/j4.C ([Ljava/lang/Object;)V
      // 04a: aload 0
      // 04b: getfield a/jS.X [I
      // 04e: astore 9
      // 050: ldc2_w -8931055222237701240
      // 053: lload 3
      // 054: invokedynamic S (JJ)I bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: aload 0
      // 05a: iload 5
      // 05c: bipush 1
      // 05d: anewarray 51
      // 060: dup_x1
      // 061: swap
      // 062: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 065: bipush 0
      // 066: swap
      // 067: aastore
      // 068: invokestatic a/jS.h ([Ljava/lang/Object;)[I
      // 06b: putfield a/jS.B [I
      // 06e: aload 0
      // 06f: iload 5
      // 071: bipush 1
      // 072: anewarray 51
      // 075: dup_x1
      // 076: swap
      // 077: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07a: bipush 0
      // 07b: swap
      // 07c: aastore
      // 07d: invokestatic a/jS.h ([Ljava/lang/Object;)[I
      // 080: putfield a/jS.X [I
      // 083: bipush -1
      // 084: istore 10
      // 086: istore 8
      // 088: aload 0
      // 089: getfield a/jS.l I
      // 08c: istore 11
      // 08e: iload 11
      // 090: bipush -1
      // 091: if_icmpeq 110
      // 094: iload 8
      // 096: lload 3
      // 097: lconst_1
      // 098: lcmp
      // 099: ifle 0a3
      // 09c: ifne 11c
      // 09f: aload 2
      // 0a0: iload 11
      // 0a2: iaload
      // 0a3: istore 12
      // 0a5: lconst_1
      // 0a6: lload 3
      // 0a7: lcmp
      // 0a8: ifge 0b9
      // 0ab: aload 0
      // 0ac: iload 8
      // 0ae: ifne 0f8
      // 0b1: getfield a/jS.B [I
      // 0b4: iload 12
      // 0b6: iload 10
      // 0b8: iastore
      // 0b9: iload 10
      // 0bb: bipush -1
      // 0bc: if_icmpne 0ea
      // 0bf: goto 0cc
      // 0c2: ldc2_w -8931118960663237766
      // 0c5: lload 3
      // 0c6: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 0
      // 0cd: iload 12
      // 0cf: putfield a/jS.l I
      // 0d2: lload 3
      // 0d3: lconst_1
      // 0d4: lcmp
      // 0d5: iflt 104
      // 0d8: iload 8
      // 0da: ifeq 100
      // 0dd: goto 0ea
      // 0e0: ldc2_w -8931118960663237766
      // 0e3: lload 3
      // 0e4: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: aload 0
      // 0eb: goto 0f8
      // 0ee: ldc2_w -8931118960663237766
      // 0f1: lload 3
      // 0f2: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: getfield a/jS.X [I
      // 0fb: iload 10
      // 0fd: iload 12
      // 0ff: iastore
      // 100: iload 12
      // 102: istore 10
      // 104: iload 8
      // 106: aload 9
      // 108: iload 11
      // 10a: iaload
      // 10b: istore 11
      // 10d: ifeq 08e
      // 110: lconst_0
      // 111: lload 3
      // 112: lcmp
      // 113: ifge 11c
      // 116: aload 0
      // 117: iload 10
      // 119: putfield a/jS.w I
      // 11c: return
      // try (103 -> 113): 114 java/util/NoSuchElementException
      // try (106 -> 127): 128 java/util/NoSuchElementException
      // try (118 -> 133): 134 java/util/NoSuchElementException
   }

   private void m(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/jS.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w 2708021171251714105
      // 20: lload 2
      // 21: invokedynamic S (JJ)I bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: istore 5
      // 28: aload 0
      // 29: iload 5
      // 2b: ifeq 87
      // 2e: getfield a/jS.B [I
      // 31: iload 4
      // 33: aload 0
      // 34: getfield a/jS.w I
      // 37: iastore
      // 38: aload 0
      // 39: lconst_0
      // 3a: lload 2
      // 3b: lcmp
      // 3c: ifge 7a
      // 3f: getfield a/jS.X [I
      // 42: iload 4
      // 44: bipush -1
      // 45: iastore
      // 46: aload 0
      // 47: getfield a/jS.w I
      // 4a: bipush -1
      // 4b: if_icmpne 79
      // 4e: goto 5b
      // 51: ldc2_w 2707900676772711136
      // 54: lload 2
      // 55: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: iload 4
      // 5e: lconst_1
      // 5f: lload 2
      // 60: lcmp
      // 61: ifge 94
      // 64: putfield a/jS.l I
      // 67: iload 5
      // 69: ifne 91
      // 6c: goto 79
      // 6f: ldc2_w 2707900676772711136
      // 72: lload 2
      // 73: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 0
      // 7a: goto 87
      // 7d: ldc2_w 2707900676772711136
      // 80: lload 2
      // 81: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: getfield a/jS.X [I
      // 8a: aload 0
      // 8b: getfield a/jS.w I
      // 8e: iload 4
      // 90: iastore
      // 91: aload 0
      // 92: iload 4
      // 94: putfield a/jS.w I
      // 97: return
      // try (22 -> 43): 44 java/util/NoSuchElementException
      // try (25 -> 57): 58 java/util/NoSuchElementException
      // try (48 -> 63): 64 java/util/NoSuchElementException
   }

   private void M(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/jS.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w -3570520997254753804
      // 20: lload 2
      // 21: invokedynamic S (JJ)I bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 0
      // 27: getfield a/jS.B [I
      // 2a: iload 4
      // 2c: iaload
      // 2d: istore 6
      // 2f: istore 5
      // 31: aload 0
      // 32: getfield a/jS.X [I
      // 35: iload 4
      // 37: iaload
      // 38: istore 7
      // 3a: iload 5
      // 3c: ifne 65
      // 3f: iload 6
      // 41: bipush -1
      // 42: if_icmpne 70
      // 45: goto 52
      // 48: ldc2_w -3570729888342597370
      // 4b: lload 2
      // 4c: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: iload 7
      // 55: putfield a/jS.l I
      // 58: goto 65
      // 5b: ldc2_w -3570729888342597370
      // 5e: lload 2
      // 5f: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: iload 5
      // 67: lconst_1
      // 68: lload 2
      // 69: lcmp
      // 6a: ifge 88
      // 6d: ifeq 86
      // 70: aload 0
      // 71: getfield a/jS.X [I
      // 74: iload 6
      // 76: iload 7
      // 78: iastore
      // 79: goto 86
      // 7c: ldc2_w -3570729888342597370
      // 7f: lload 2
      // 80: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: iload 7
      // 88: lload 2
      // 89: lconst_1
      // 8a: lcmp
      // 8b: ifle a2
      // 8e: bipush -1
      // 8f: if_icmpne b2
      // 92: aload 0
      // 93: ldc2_w -5213916962738237696
      // 96: lload 2
      // 97: lcmp
      // 98: ifge d1
      // 9b: iload 6
      // 9d: putfield a/jS.w I
      // a0: iload 5
      // a2: ifeq c8
      // a5: goto b2
      // a8: ldc2_w -3570729888342597370
      // ab: lload 2
      // ac: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: aload 0
      // b3: getfield a/jS.B [I
      // b6: iload 7
      // b8: iload 6
      // ba: iastore
      // bb: goto c8
      // be: ldc2_w -3570729888342597370
      // c1: lload 2
      // c2: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/jS.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: aload 0
      // c9: getfield a/jS.B [I
      // cc: iload 4
      // ce: bipush -1
      // cf: iastore
      // d0: aload 0
      // d1: getfield a/jS.X [I
      // d4: iload 4
      // d6: bipush -1
      // d7: iastore
      // d8: return
      // try (32 -> 37): 38 java/util/NoSuchElementException
      // try (34 -> 45): 46 java/util/NoSuchElementException
      // try (50 -> 61): 62 java/util/NoSuchElementException
      // try (66 -> 82): 83 java/util/NoSuchElementException
      // try (73 -> 92): 93 java/util/NoSuchElementException
   }

   private static int[] h(Object[] var0) {
      int var1 = (Integer)var0[0];
      int[] var2 = new int[var1 + 1];
      Arrays.fill(var2, -1);
      return var2;
   }

   static {
      d();
      long var11 = a ^ 140002648465392L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("ÂüË¼±ÿv\u001cÇ\rx-sªm\u0014MÖ\u008e©@dê÷".getBytes("ISO-8859-1"));
      String var19 = a(var15).intern();
      int var10001 = -1;
      c = var19;
      j = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "\u0018w\u001cèÂvâ\u0089\u0080\u0004.ÊIÅÕi";
      int var5 = "\u0018w\u001cèÂvâ\u0089\u0080\u0004.ÊIÅÕi".length();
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
         byte var22 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      e = var6;
      i = new ConcurrentHashMap();
      N = b<"m">(28783, var11 ^ 8558394027292131250L);
   }

   private static NoSuchElementException a(NoSuchElementException var0) {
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28177;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/jS", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/jS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (s[var4] != null) {
         return var4;
      }

      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 5;
         case 2 -> 25;
         case 3 -> 2;
         case 4 -> 30;
         case 5 -> 18;
         case 6 -> 36;
         case 7 -> 47;
         case 8 -> 14;
         case 9 -> 43;
         case 10 -> 0;
         case 11 -> 27;
         case 12 -> 44;
         case 13 -> 37;
         case 14 -> 35;
         case 15 -> 55;
         case 16 -> 61;
         case 17 -> 28;
         case 18 -> 34;
         case 19 -> 1;
         case 20 -> 10;
         case 21 -> 46;
         case 22 -> 52;
         case 23 -> 8;
         case 24 -> 39;
         case 25 -> 29;
         case 26 -> 38;
         case 27 -> 57;
         case 28 -> 62;
         case 29 -> 32;
         case 30 -> 11;
         case 31 -> 33;
         case 32 -> 60;
         case 33 -> 9;
         case 34 -> 17;
         case 35 -> 31;
         case 36 -> 26;
         case 37 -> 3;
         case 38 -> 56;
         case 39 -> 40;
         case 40 -> 41;
         case 41 -> 12;
         case 42 -> 45;
         case 43 -> 13;
         case 44 -> 16;
         case 45 -> 15;
         case 46 -> 22;
         case 47 -> 51;
         case 48 -> 59;
         case 49 -> 21;
         case 50 -> 7;
         case 51 -> 48;
         case 52 -> 50;
         case 53 -> 24;
         case 54 -> 6;
         case 55 -> 49;
         case 56 -> 63;
         case 57 -> 58;
         case 58 -> 20;
         case 59 -> 19;
         case 60 -> 4;
         case 61 -> 53;
         case 62 -> 42;
         default -> 23;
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

      s[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      p[0] = "\\\u0013<\f";
      p[1] = "6G>d\u001f0(O$+\u007f*\u000fS+mt)9K-kE\u0000$E-uE,3H";
      p[2] = "Q\u0005\n\u0014";
      p[3] = int.class;
      s[3] = "java/lang/Integer";
      p[4] = "lDrM";
      p[5] = boolean.class;
      s[5] = "java/lang/Boolean";
      p[6] = void.class;
      s[6] = "java/lang/Void";
      p[7] = "\rV\u001aj1/\u0006Y\u000b%P!\rR\u000f\u007f";
      p[8] = "!_NvI# Z\u0006\u001dIH0[\u001fd\u001c*?N\u001a\u001d_&$LH\u007fP3!5";
      p[9] = "\nwP/s+\u0001*\t.Bn1!\u0012&'vJt\u0004;;\u0016\r~\t,>wQ|_*B";
      p[10] = "J/nRTS\u000fkzZdMsmpV\u0014Y\u0001fiL\n(";
      p[11] = "</k\u000e7'yk\u007f\u0006\u0007!\u0005mu\nw-wfl\u0010i\\";
      p[12] = "\u0004Hy\u0004qL\u000f\u0015 \u0005@\u0011?\u001e;\r%\u0011DK-\u00109q";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(s[var4], false, jS.class.getClassLoader());
            p[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            p[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  p[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(533327913250045L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            p[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(533327913250045L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  p[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(533327913250045L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 'g' && var8 != 202 && var8 != 237) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)p[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)p[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/jS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
