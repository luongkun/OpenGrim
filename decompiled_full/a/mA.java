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
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class mA {
   private static final int Z;
   private final int j;
   private long[] s;
   private double[] P;
   private IL[] g;
   private int M;
   private static final long a = odd.jO(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final Object[] f = new Object[16];
   private static final String[] h = new String[16];

   private mA(short param1, double[] param2, char param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: iload 1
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
      // 18: getstatic a/mA.a J
      // 1b: lxor
      // 1c: lstore 5
      // 1e: lload 5
      // 20: dup2
      // 21: ldc2_w 54633667991494
      // 24: lxor
      // 25: lstore 7
      // 27: pop2
      // 28: ldc2_w -5710695448112741724
      // 2b: lload 5
      // 2d: invokedynamic y (JJ)[I bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: aload 0
      // 33: invokespecial java/lang/Object.<init> ()V
      // 36: astore 9
      // 38: aload 0
      // 39: bipush 4
      // 3a: aload 9
      // 3c: ifnull 86
      // 3f: newarray 11
      // 41: putfield a/mA.s [J
      // 44: aload 0
      // 45: bipush 3
      // 46: anewarray 59
      // 49: putfield a/mA.g [La/IL;
      // 4c: aload 0
      // 4d: iload 3
      // 4e: iflt 80
      // 51: aload 2
      // 52: arraylength
      // 53: putfield a/mA.j I
      // 56: aload 0
      // 57: getfield a/mA.j I
      // 5a: ifne 7f
      // 5d: goto 6b
      // 60: ldc2_w -5711011754951157603
      // 63: lload 5
      // 65: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: new java/lang/IllegalArgumentException
      // 6e: dup
      // 6f: aconst_null
      // 70: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 73: athrow
      // 74: ldc2_w -5711011754951157603
      // 77: lload 5
      // 79: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 0
      // 80: bipush 4
      // 81: aload 0
      // 82: getfield a/mA.j I
      // 85: imul
      // 86: newarray 7
      // 88: putfield a/mA.P [D
      // 8b: aload 0
      // 8c: lconst_0
      // 8d: lload 7
      // 8f: aconst_null
      // 90: aload 2
      // 91: bipush 4
      // 92: anewarray 4
      // 95: dup_x1
      // 96: swap
      // 97: bipush 3
      // 98: swap
      // 99: aastore
      // 9a: dup_x1
      // 9b: swap
      // 9c: bipush 2
      // 9d: swap
      // 9e: aastore
      // 9f: dup_x2
      // a0: dup_x2
      // a1: pop
      // a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a5: bipush 1
      // a6: swap
      // a7: aastore
      // a8: dup_x2
      // a9: dup_x2
      // aa: pop
      // ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ae: bipush 0
      // af: swap
      // b0: aastore
      // b1: ldc2_w -5710915742317485146
      // b4: lload 5
      // b6: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: return
      // try (33 -> 52): 53 java/lang/IllegalArgumentException
      // try (37 -> 62): 62 java/lang/IllegalArgumentException
   }

   public mA u(long var1, IL var3, double... var4) {
      long var5 = a ^ 19726701231485L;
      long var7 = var5 ^ 101192712487587L;
      long var10001 = b<"y">(var1, b, -6495501372533251413L, var5);
      Object[] var10006 = new Object[]{null, var7, Objects.requireNonNull(var3, null), var4};
      var10006[0] = var10001;
      b<"ý">(this, var10006, -6495406879377983805L, var5);
      return this;
   }

   public mA v(long var1, double... var3) {
      long var4 = a ^ 61676749485184L;
      long var6 = var4 ^ 129605001546590L;
      long var10001 = b<"y">(var1, b, 3181368735242742614L, var4);
      Object[] var10006 = new Object[]{null, var6, null, var3};
      var10006[0] = var10001;
      b<"ý">(this, var10006, 3181375544527781694L, var4);
      return this;
   }

   public N0 k() {
      long var1 = a ^ 33498902695397L;

      try {
         if (this.M < 2) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalArgumentException var3) {
         throw b<"y">(var3, 6143766612631207264L, var1);
      }

      return new N0(
         this.j,
         Arrays.copyOf(this.s, this.M),
         Arrays.copyOf(this.P, this.M * this.j),
         Arrays.copyOf(this.g, this.M - 1),
         0L,
         b<"Ò">(6144034626567527411L, var1)
      );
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast a/IL
      // 012: astore 3
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast [D
      // 019: astore 2
      // 01a: dup
      // 01b: bipush 1
      // 01c: aaload
      // 01d: checkcast java/lang/Long
      // 020: invokevirtual java/lang/Long.longValue ()J
      // 023: lstore 6
      // 025: pop
      // 026: getstatic a/mA.a J
      // 029: lload 6
      // 02b: lxor
      // 02c: lstore 6
      // 02e: ldc2_w 9213448715522477511
      // 031: lload 6
      // 033: invokedynamic y (JJ)[I bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: astore 8
      // 03a: aload 2
      // 03b: arraylength
      // 03c: aload 8
      // 03e: ifnull 076
      // 041: aload 0
      // 042: getfield a/mA.j I
      // 045: if_icmpeq 075
      // 048: goto 056
      // 04b: ldc2_w 9213625297922791422
      // 04e: lload 6
      // 050: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: new java/lang/IllegalArgumentException
      // 059: dup
      // 05a: lload 4
      // 05c: aload 2
      // 05d: arraylength
      // 05e: aload 0
      // 05f: getfield a/mA.j I
      // 062: pop
      // 063: pop
      // 064: pop2
      // 065: aconst_null
      // 066: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 069: athrow
      // 06a: ldc2_w 9213625297922791422
      // 06d: lload 6
      // 06f: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: bipush 0
      // 076: istore 9
      // 078: iload 9
      // 07a: aload 0
      // 07b: getfield a/mA.j I
      // 07e: if_icmpge 0c5
      // 081: aload 2
      // 082: iload 9
      // 084: daload
      // 085: invokestatic java/lang/Double.isFinite (D)Z
      // 088: aload 8
      // 08a: ifnull 0d0
      // 08d: ifne 0bd
      // 090: goto 09e
      // 093: ldc2_w 9213625297922791422
      // 096: lload 6
      // 098: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: new java/lang/IllegalArgumentException
      // 0a1: dup
      // 0a2: lload 4
      // 0a4: iload 9
      // 0a6: aload 2
      // 0a7: iload 9
      // 0a9: daload
      // 0aa: pop2
      // 0ab: pop
      // 0ac: pop2
      // 0ad: aconst_null
      // 0ae: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0b1: athrow
      // 0b2: ldc2_w 9213625297922791422
      // 0b5: lload 6
      // 0b7: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: iinc 9 1
      // 0c0: aload 8
      // 0c2: ifnonnull 078
      // 0c5: lconst_1
      // 0c6: lload 6
      // 0c8: lcmp
      // 0c9: ifge 081
      // 0cc: aload 0
      // 0cd: getfield a/mA.M I
      // 0d0: dup
      // 0d1: istore 10
      // 0d3: aload 8
      // 0d5: ifnull 129
      // 0d8: ifle 10a
      // 0db: goto 0e9
      // 0de: ldc2_w 9213625297922791422
      // 0e1: lload 6
      // 0e3: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: iload 10
      // 0eb: sipush 328
      // 0ee: ldc2_w 7445340250003122980
      // 0f1: lload 6
      // 0f3: lxor
      // 0f4: lload 6
      // 0f6: ldc2_w 1770590406532818102
      // 0f9: lcmp
      // 0fa: ifgt 115
      // 0fd: invokedynamic y (IJ)I bsm=a/mA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ixor
      // 103: istore 11
      // 105: aload 8
      // 107: ifnonnull 2de
      // 10a: iload 10
      // 10c: sipush 19645
      // 10f: ldc2_w 510585474730223317
      // 112: lload 6
      // 114: lxor
      // 115: invokedynamic y (IJ)I bsm=a/mA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ixor
      // 11b: goto 129
      // 11e: ldc2_w 9213625297922791422
      // 121: lload 6
      // 123: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: istore 11
      // 12b: aload 8
      // 12d: ifnonnull 2de
      // 130: lload 4
      // 132: aload 0
      // 133: getfield a/mA.s [J
      // 136: aload 0
      // 137: getfield a/mA.M I
      // 13a: bipush 1
      // 13b: isub
      // 13c: laload
      // 13d: lcmp
      // 13e: aload 8
      // 140: ifnull 1a5
      // 143: ldc2_w -6827583135643395738
      // 146: lload 6
      // 148: lcmp
      // 149: ifge 2f2
      // 14c: goto 15a
      // 14f: ldc2_w 9213625297922791422
      // 152: lload 6
      // 154: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: dup
      // 15b: lconst_0
      // 15c: lload 6
      // 15e: lcmp
      // 15f: ifge 196
      // 162: istore 10
      // 164: ifgt 186
      // 167: iload 10
      // 169: sipush 16200
      // 16c: ldc2_w 4838156972207248678
      // 16f: lload 6
      // 171: lconst_1
      // 172: lcmp
      // 173: iflt 2ec
      // 176: lload 6
      // 178: lxor
      // 179: invokedynamic y (IJ)I bsm=a/mA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: ixor
      // 17f: istore 11
      // 181: aload 8
      // 183: ifnonnull 2de
      // 186: iload 10
      // 188: sipush 25241
      // 18b: ldc2_w 1537853899992058099
      // 18e: lload 6
      // 190: lxor
      // 191: invokedynamic y (IJ)I bsm=a/mA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ixor
      // 197: goto 1a5
      // 19a: ldc2_w 9213625297922791422
      // 19d: lload 6
      // 19f: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: istore 11
      // 1a7: lconst_0
      // 1a8: lload 6
      // 1aa: lcmp
      // 1ab: ifgt 1b3
      // 1ae: aload 8
      // 1b0: ifnonnull 2de
      // 1b3: new java/lang/IllegalArgumentException
      // 1b6: dup
      // 1b7: lload 4
      // 1b9: aload 0
      // 1ba: getfield a/mA.s [J
      // 1bd: aload 0
      // 1be: getfield a/mA.M I
      // 1c1: bipush 1
      // 1c2: isub
      // 1c3: laload
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: aconst_null
      // 1c7: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 1ca: athrow
      // 1cb: ldc2_w 9213625297922791422
      // 1ce: lload 6
      // 1d0: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: athrow
      // 1d6: aload 0
      // 1d7: getfield a/mA.M I
      // 1da: aload 8
      // 1dc: ifnull 27d
      // 1df: aload 0
      // 1e0: getfield a/mA.s [J
      // 1e3: arraylength
      // 1e4: lload 6
      // 1e6: ldc2_w -7325911597952160429
      // 1e9: lcmp
      // 1ea: ifle 276
      // 1ed: if_icmpne 247
      // 1f0: goto 1fe
      // 1f3: ldc2_w 9213625297922791422
      // 1f6: lload 6
      // 1f8: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: athrow
      // 1fe: aload 0
      // 1ff: aload 0
      // 200: getfield a/mA.s [J
      // 203: bipush 2
      // 204: aload 0
      // 205: getfield a/mA.M I
      // 208: imul
      // 209: invokestatic java/util/Arrays.copyOf ([JI)[J
      // 20c: putfield a/mA.s [J
      // 20f: aload 0
      // 210: aload 0
      // 211: getfield a/mA.P [D
      // 214: bipush 2
      // 215: aload 0
      // 216: getfield a/mA.M I
      // 219: imul
      // 21a: aload 0
      // 21b: getfield a/mA.j I
      // 21e: imul
      // 21f: invokestatic java/util/Arrays.copyOf ([DI)[D
      // 222: putfield a/mA.P [D
      // 225: aload 0
      // 226: aload 0
      // 227: getfield a/mA.g [La/IL;
      // 22a: bipush 2
      // 22b: aload 0
      // 22c: getfield a/mA.M I
      // 22f: imul
      // 230: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 233: checkcast [La/IL;
      // 236: putfield a/mA.g [La/IL;
      // 239: goto 247
      // 23c: ldc2_w 9213625297922791422
      // 23f: lload 6
      // 241: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: athrow
      // 247: aload 0
      // 248: getfield a/mA.s [J
      // 24b: aload 0
      // 24c: getfield a/mA.M I
      // 24f: lload 4
      // 251: lastore
      // 252: ldc2_w 4276489292384212199
      // 255: lload 6
      // 257: lcmp
      // 258: ifle 2c2
      // 25b: aload 2
      // 25c: bipush 0
      // 25d: aload 0
      // 25e: getfield a/mA.P [D
      // 261: aload 0
      // 262: getfield a/mA.M I
      // 265: aload 0
      // 266: getfield a/mA.j I
      // 269: imul
      // 26a: aload 0
      // 26b: getfield a/mA.j I
      // 26e: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 271: aload 0
      // 272: getfield a/mA.M I
      // 275: dup
      // 276: aload 8
      // 278: ifnull 2bf
      // 27b: istore 10
      // 27d: ifle 2a1
      // 280: iload 10
      // 282: sipush 20544
      // 285: ldc2_w 993744275700480557
      // 288: lload 6
      // 28a: ldc2_w 6352597464486711641
      // 28d: lload 6
      // 28f: lcmp
      // 290: iflt 2eb
      // 293: lxor
      // 294: invokedynamic y (IJ)I bsm=a/mA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: ixor
      // 29a: istore 11
      // 29c: aload 8
      // 29e: ifnonnull 2de
      // 2a1: iload 10
      // 2a3: sipush 32767
      // 2a6: ldc2_w 5612401227470951828
      // 2a9: lload 6
      // 2ab: lxor
      // 2ac: invokedynamic y (IJ)I bsm=a/mA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: goto 2bf
      // 2b4: ldc2_w 9213625297922791422
      // 2b7: lload 6
      // 2b9: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/mA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: athrow
      // 2bf: ixor
      // 2c0: istore 11
      // 2c2: aload 8
      // 2c4: ifnonnull 2de
      // 2c7: aload 0
      // 2c8: getfield a/mA.g [La/IL;
      // 2cb: aload 0
      // 2cc: getfield a/mA.M I
      // 2cf: bipush 1
      // 2d0: isub
      // 2d1: aload 3
      // 2d2: aastore
      // 2d3: aload 0
      // 2d4: dup
      // 2d5: getfield a/mA.M I
      // 2d8: bipush 1
      // 2d9: iadd
      // 2da: putfield a/mA.M I
      // 2dd: return
      // 2de: iload 11
      // 2e0: iload 10
      // 2e2: ixor
      // 2e3: sipush 20544
      // 2e6: ldc2_w 993744275700480557
      // 2e9: lload 6
      // 2eb: lxor
      // 2ec: invokedynamic y (IJ)I bsm=a/mA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: ixor
      // 2f2: tableswitch 38 0 5 -43 -31 -450 -319 -284 -284
      // 318: aconst_null
      // 319: athrow
      // try (32 -> 39): 40 java/lang/IllegalArgumentException
      // try (36 -> 57): 57 java/lang/IllegalArgumentException
      // try (67 -> 74): 75 java/lang/IllegalArgumentException
      // try (73 -> 92): 92 java/lang/IllegalArgumentException
      // try (107 -> 110): 111 java/lang/IllegalArgumentException
      // try (127 -> 136): 137 java/lang/IllegalArgumentException
      // try (142 -> 155): 160 java/lang/IllegalArgumentException
      // try (183 -> 192): 193 java/lang/IllegalArgumentException
      // try (202 -> 219): 219 java/lang/IllegalArgumentException
      // try (223 -> 235): 236 java/lang/IllegalArgumentException
      // try (227 -> 271): 272 java/lang/IllegalArgumentException
      // try (317 -> 325): 326 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var11 = a ^ 44131992521744L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("®¼Å÷p\u0098nÈèoÓS×©¡>".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      b = var22;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = "\u00adÜ\u001c\u0089\u0010a¬°Ù\"Û Ã\u0003p\u009be¿\u0092}Ë\u0000d\u0006\u009bc¾cFMä(æ>* Gt\b\u0096";
      int var5 = "\u00adÜ\u001c\u0089\u0010a¬°Ù\"Û Ã\u0003p\u009be¿\u0092}Ë\u0000d\u0006\u009bc¾cFMä(æ>* Gt\b\u0096".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     c = var6;
                     d = new ConcurrentHashMap();
                     Z = a<"y">(30661, var11 ^ 4646949868120028871L);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "PÔzK\u0098JÏ)\u009dß9æ\u0013\u0080\rý";
                  var5 = "PÔzK\u0098JÏ)\u009dß9æ\u0013\u0080\rý".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21942;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/mA", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/mA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 14;
         case 1 -> 47;
         case 2 -> 52;
         case 3 -> 11;
         case 4 -> 62;
         case 5 -> 57;
         case 6 -> 48;
         case 7 -> 22;
         case 8 -> 8;
         case 9 -> 46;
         case 10 -> 51;
         case 11 -> 20;
         case 12 -> 40;
         case 13 -> 59;
         case 14 -> 33;
         case 15 -> 39;
         case 16 -> 28;
         case 17 -> 21;
         case 18 -> 42;
         case 19 -> 50;
         case 20 -> 44;
         case 21 -> 41;
         case 22 -> 54;
         case 23 -> 34;
         case 24 -> 2;
         case 25 -> 12;
         case 26 -> 27;
         case 27 -> 31;
         case 28 -> 30;
         case 29 -> 56;
         case 30 -> 29;
         case 31 -> 36;
         case 32 -> 26;
         case 33 -> 9;
         case 34 -> 32;
         case 35 -> 6;
         case 36 -> 35;
         case 37 -> 55;
         case 38 -> 15;
         case 39 -> 18;
         case 40 -> 5;
         case 41 -> 49;
         case 42 -> 19;
         case 43 -> 63;
         case 44 -> 4;
         case 45 -> 23;
         case 46 -> 3;
         case 47 -> 10;
         case 48 -> 17;
         case 49 -> 7;
         case 50 -> 58;
         case 51 -> 61;
         case 52 -> 53;
         case 53 -> 1;
         case 54 -> 60;
         case 55 -> 38;
         case 56 -> 43;
         case 57 -> 16;
         case 58 -> 13;
         case 59 -> 25;
         case 60 -> 0;
         case 61 -> 24;
         case 62 -> 45;
         default -> 37;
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

   private static void a() {
      f[0] = "\u001e(+&";
      f[1] = long.class;
      h[1] = "java/lang/Long";
      f[2] = "lNGG}tgAV\b\u0000ltF_A";
      f[3] = "Y>uJ";
      f[4] = "|R\u0003\u001a K\tr\b\u00151\u0004h|\u0003\u001e5^\u001c";
      f[5] = void.class;
      h[5] = "java/lang/Void";
      f[6] = "Brj\u001bF\nI}{T!\nDv{\u001b\u0004'Zti\u0017\r\b\\Vd\u0019\r\u0016\\zs\u0014";
      f[7] = "!9\u0005R";
      f[8] = "-\u0001zS";
      f[9] = "C\u001b";
      f[10] = "=\u0011\u001a\u0005\u000e\u00006\u001e\u000bJo\u000e=\u0015\u000f\u0010";
      f[11] = "P\u0010\u00016Ui\n@\u001b1lUn\u001e\u0007g\u000f~\u0010\u001fT<V\u0011";
      f[12] = "'b4P+\tf}i\u0010\u001a\u0003\u001d9gVuZezrQ}j!lqF*\u0012byvN\u001a";
      f[13] = "+-{\u0002\u0015?x0=i:_.im\u0013\u0015a|3\u007f\u000fzfv.}V\u0004`{-ziC`},hW\u0011:o0\u0007";
      f[14] = "H\u000eb{\u001as\t\u0011?;+_rRhmVk\t\u0019%`K\u0010I\u0015b}Y)KT `+";
      f[15] = "m&t\u0016i\u0014mux\f\u0005zP+(\nuGo+{\u0006o";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, mA.class.getClassLoader());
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

      String var6 = h[var4];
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
            var12 = b(742064555447025L, 0L);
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

      String var6 = h[var4];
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
            var23 = b(742064555447025L, 0L);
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
            var23 = b(742064555447025L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'E' && var8 != 196 && var8 != 210 && var8 != 'X') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("a/mA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
