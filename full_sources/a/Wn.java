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
import org.jspecify.annotations.Nullable;

public abstract class Wn<K> {
   private static final int T;
   private @Nullable Object[] e;
   private int Y;
   private int E;
   private int q;
   private static AY[] I;
   private static final long b = odd.Mc(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[11];
   private static final String[] h = new String[11];

   Wn(byte var1, int var2, int var3) {
      long var4 = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ b;
      long var6 = var4 ^ 40091688822137L;
      super();
      Object[] var10003 = new Object[]{null, a<"x">(28598, 3149858424115531931L ^ var4)};
      var10003[0] = var6;
      int var8 = RZ.o(var10003);
      this.e = new Object[var8];
      this.Y = var8 - 1;
      this.q = RZ.z(new Object[]{var8});
   }

   abstract void N(Object[] var1);

   abstract void O(Object[] var1);

   abstract void i(Object[] var1);

   public final int Q() {
      return this.E;
   }

   public final boolean U() {
      long var1 = b ^ 24251843413924L;
      int var3 = b<"Í">(2160754420365678961L, var1);

      try {
         if (var3 != 0) {
            return (boolean)this.E;
         }

         if (this.E == 0) {
            return true;
         }
      } catch (Pl var4) {
         throw b<"Í">(var4, 2161723913212727226L, var1);
      }

      return false;
   }

   final int c(Object[] var1) {
      return this.e.length;
   }

   final Object Q(Object[] var1) {
      int var2 = (Integer)var1[0];
      return this.e[var2];
   }

   final int r(Object[] param1) {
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
      // 0e: astore 4
      // 10: pop
      // 11: getstatic a/Wn.b J
      // 14: lload 2
      // 15: lxor
      // 16: lstore 2
      // 17: lload 2
      // 18: dup2
      // 19: ldc2_w 36532611597721
      // 1c: lxor
      // 1d: lstore 5
      // 1f: pop2
      // 20: aload 4
      // 22: aconst_null
      // 23: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 26: pop
      // 27: ldc2_w 4366257768766698185
      // 2a: lload 2
      // 2b: invokedynamic Í (JJ)I bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: aload 4
      // 32: invokevirtual java/lang/Object.hashCode ()I
      // 35: lload 5
      // 37: bipush 2
      // 38: anewarray 5
      // 3b: dup_x2
      // 3c: dup_x2
      // 3d: pop
      // 3e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41: bipush 1
      // 42: swap
      // 43: aastore
      // 44: dup_x1
      // 45: swap
      // 46: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 49: bipush 0
      // 4a: swap
      // 4b: aastore
      // 4c: invokestatic a/RZ.g ([Ljava/lang/Object;)I
      // 4f: aload 0
      // 50: getfield a/Wn.Y I
      // 53: iand
      // 54: istore 8
      // 56: istore 7
      // 58: aload 0
      // 59: getfield a/Wn.e [Ljava/lang/Object;
      // 5c: iload 8
      // 5e: aaload
      // 5f: dup
      // 60: astore 9
      // 62: ifnull b6
      // 65: aload 9
      // 67: aload 4
      // 69: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 6c: iload 7
      // 6e: lconst_1
      // 6f: lload 2
      // 70: lcmp
      // 71: ifge 79
      // 74: ifeq c2
      // 77: iload 7
      // 79: ifeq af
      // 7c: goto 89
      // 7f: ldc2_w 4367255062762041054
      // 82: lload 2
      // 83: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: ifeq a6
      // 8c: goto 99
      // 8f: ldc2_w 4367255062762041054
      // 92: lload 2
      // 93: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: iload 8
      // 9b: ireturn
      // 9c: ldc2_w 4367255062762041054
      // 9f: lload 2
      // a0: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: iload 8
      // a8: bipush 1
      // a9: iadd
      // aa: aload 0
      // ab: getfield a/Wn.Y I
      // ae: iand
      // af: istore 8
      // b1: iload 7
      // b3: ifne 58
      // b6: ldc2_w -3126542059435909419
      // b9: lload 2
      // ba: lcmp
      // bb: ifgt 65
      // be: iload 8
      // c0: bipush -1
      // c1: ixor
      // c2: ireturn
      // try (60 -> 71): 72 a/Pl
      // try (69 -> 77): 78 a/Pl
      // try (76 -> 84): 84 a/Pl
   }

   final void s(Object[] var1) {
      Object var2 = var1[1];
      int var3 = (Integer)var1[0];
      this.e[var3] = var2;
   }

   final void D(Object[] param1) {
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
      // 0c: getstatic a/Wn.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 99200390202817
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 1407848470830012164
      // 1e: lload 2
      // 1f: invokedynamic Í (JJ)I bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 6
      // 26: aload 0
      // 27: iload 6
      // 29: ifne 58
      // 2c: dup
      // 2d: getfield a/Wn.E I
      // 30: bipush 1
      // 31: iadd
      // 32: dup_x1
      // 33: putfield a/Wn.E I
      // 36: aload 0
      // 37: getfield a/Wn.q I
      // 3a: if_icmplt 7b
      // 3d: goto 4a
      // 40: ldc2_w 1408175851000103375
      // 43: lload 2
      // 44: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: goto 58
      // 4e: ldc2_w 1408175851000103375
      // 51: lload 2
      // 52: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: getfield a/Wn.e [Ljava/lang/Object;
      // 5c: arraylength
      // 5d: bipush 2
      // 5e: imul
      // 5f: lload 4
      // 61: dup2_x1
      // 62: pop2
      // 63: bipush 2
      // 64: anewarray 5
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
      // 78: invokevirtual a/Wn.M ([Ljava/lang/Object;)V
      // 7b: return
      // try (22 -> 34): 35 a/Pl
      // try (25 -> 40): 41 a/Pl
   }

   final void l(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: pop
      // 016: getstatic a/Wn.b J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 74118290599601
      // 021: lxor
      // 022: lstore 5
      // 024: pop2
      // 025: ldc2_w -7516349689780645059
      // 028: lload 3
      // 029: invokedynamic Í (JJ)I bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: aload 0
      // 02f: dup
      // 030: getfield a/Wn.E I
      // 033: bipush 1
      // 034: isub
      // 035: putfield a/Wn.E I
      // 038: iload 2
      // 039: istore 9
      // 03b: istore 7
      // 03d: iload 9
      // 03f: dup
      // 040: istore 8
      // 042: bipush 1
      // 043: iadd
      // 044: aload 0
      // 045: getfield a/Wn.Y I
      // 048: iand
      // 049: istore 9
      // 04b: aload 0
      // 04c: getfield a/Wn.e [Ljava/lang/Object;
      // 04f: iload 9
      // 051: aaload
      // 052: dup
      // 053: astore 10
      // 055: ifnonnull 07e
      // 058: iload 7
      // 05a: ifne 03d
      // 05d: aload 0
      // 05e: lconst_1
      // 05f: lload 3
      // 060: lcmp
      // 061: ifgt 055
      // 064: getfield a/Wn.e [Ljava/lang/Object;
      // 067: iload 8
      // 069: aconst_null
      // 06a: aastore
      // 06b: aload 0
      // 06c: iload 8
      // 06e: bipush 1
      // 06f: anewarray 5
      // 072: dup_x1
      // 073: swap
      // 074: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 077: bipush 0
      // 078: swap
      // 079: aastore
      // 07a: invokevirtual a/Wn.O ([Ljava/lang/Object;)V
      // 07d: return
      // 07e: aload 10
      // 080: invokevirtual java/lang/Object.hashCode ()I
      // 083: lload 5
      // 085: bipush 2
      // 086: anewarray 5
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 1
      // 090: swap
      // 091: aastore
      // 092: dup_x1
      // 093: swap
      // 094: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 097: bipush 0
      // 098: swap
      // 099: aastore
      // 09a: invokestatic a/RZ.g ([Ljava/lang/Object;)I
      // 09d: aload 0
      // 09e: getfield a/Wn.Y I
      // 0a1: iand
      // 0a2: istore 11
      // 0a4: iload 8
      // 0a6: lconst_0
      // 0a7: lload 3
      // 0a8: lcmp
      // 0a9: ifge 134
      // 0ac: iload 7
      // 0ae: ifne 134
      // 0b1: iload 9
      // 0b3: if_icmpgt 132
      // 0b6: goto 0c3
      // 0b9: ldc2_w -7515389541868206602
      // 0bc: lload 3
      // 0bd: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: iload 8
      // 0c5: lload 3
      // 0c6: ldc2_w -3632668417365105271
      // 0c9: lcmp
      // 0ca: iflt 100
      // 0cd: iload 7
      // 0cf: ifne 100
      // 0d2: goto 0df
      // 0d5: ldc2_w -7515389541868206602
      // 0d8: lload 3
      // 0d9: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: iload 11
      // 0e1: if_icmpge 1b8
      // 0e4: goto 0f1
      // 0e7: ldc2_w -7515389541868206602
      // 0ea: lload 3
      // 0eb: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: iload 11
      // 0f3: goto 100
      // 0f6: ldc2_w -7515389541868206602
      // 0f9: lload 3
      // 0fa: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: iload 7
      // 102: lconst_1
      // 103: lload 3
      // 104: lcmp
      // 105: ifge 10d
      // 108: ifne 1b1
      // 10b: iload 9
      // 10d: ldc2_w -7611320639129876079
      // 110: lload 3
      // 111: lcmp
      // 112: ifgt 1a3
      // 115: if_icmple 19b
      // 118: goto 125
      // 11b: ldc2_w -7515389541868206602
      // 11e: lload 3
      // 11f: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: goto 1b8
      // 128: ldc2_w -7515389541868206602
      // 12b: lload 3
      // 12c: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: iload 8
      // 134: iload 7
      // 136: lconst_0
      // 137: lload 3
      // 138: lcmp
      // 139: ifge 141
      // 13c: ifne 1b1
      // 13f: iload 11
      // 141: lload 3
      // 142: lconst_0
      // 143: lcmp
      // 144: ifle 1a3
      // 147: if_icmplt 19b
      // 14a: goto 157
      // 14d: ldc2_w -7515389541868206602
      // 150: lload 3
      // 151: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: iload 11
      // 159: lconst_0
      // 15a: lload 3
      // 15b: lcmp
      // 15c: ifgt 1b5
      // 15f: iload 7
      // 161: ifne 1b1
      // 164: goto 171
      // 167: ldc2_w -7515389541868206602
      // 16a: lload 3
      // 16b: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: iload 9
      // 173: lload 3
      // 174: lconst_0
      // 175: lcmp
      // 176: ifle 1a3
      // 179: if_icmple 19b
      // 17c: goto 189
      // 17f: ldc2_w -7515389541868206602
      // 182: lload 3
      // 183: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: iload 7
      // 18b: ifeq 1b8
      // 18e: goto 19b
      // 191: ldc2_w -7515389541868206602
      // 194: lload 3
      // 195: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: iload 9
      // 19d: bipush 1
      // 19e: iadd
      // 19f: aload 0
      // 1a0: getfield a/Wn.Y I
      // 1a3: iand
      // 1a4: goto 1b1
      // 1a7: ldc2_w -7515389541868206602
      // 1aa: lload 3
      // 1ab: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: athrow
      // 1b1: istore 9
      // 1b3: iload 7
      // 1b5: ifeq 04b
      // 1b8: ldc2_w -7294820569001033489
      // 1bb: lload 3
      // 1bc: lcmp
      // 1bd: ifge 03d
      // 1c0: aload 0
      // 1c1: getfield a/Wn.e [Ljava/lang/Object;
      // 1c4: iload 8
      // 1c6: aload 10
      // 1c8: aastore
      // 1c9: aload 0
      // 1ca: iload 9
      // 1cc: iload 8
      // 1ce: bipush 2
      // 1cf: anewarray 5
      // 1d2: dup_x1
      // 1d3: swap
      // 1d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d7: bipush 1
      // 1d8: swap
      // 1d9: aastore
      // 1da: dup_x1
      // 1db: swap
      // 1dc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1df: bipush 0
      // 1e0: swap
      // 1e1: aastore
      // 1e2: invokevirtual a/Wn.N ([Ljava/lang/Object;)V
      // 1e5: goto 03d
      // try (98 -> 107): 108 a/Pl
      // try (105 -> 119): 120 a/Pl
      // try (112 -> 126): 127 a/Pl
      // try (124 -> 132): 133 a/Pl
      // try (137 -> 149): 150 a/Pl
      // try (143 -> 155): 155 a/Pl
      // try (160 -> 172): 173 a/Pl
      // try (166 -> 184): 185 a/Pl
      // try (177 -> 195): 196 a/Pl
      // try (189 -> 202): 203 a/Pl
      // try (200 -> 213): 214 a/Pl
   }

   final int U(Object[] param1) {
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
      // 17: getstatic a/Wn.b J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w -6541137858020938904
      // 20: lload 2
      // 21: invokedynamic Í (JJ)I bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: iload 4
      // 28: bipush 1
      // 29: iadd
      // 2a: istore 6
      // 2c: istore 5
      // 2e: iload 6
      // 30: aload 0
      // 31: getfield a/Wn.e [Ljava/lang/Object;
      // 34: arraylength
      // 35: if_icmpge 5f
      // 38: aload 0
      // 39: getfield a/Wn.e [Ljava/lang/Object;
      // 3c: iload 6
      // 3e: aaload
      // 3f: ifnonnull 5f
      // 42: iinc 6 1
      // 45: iload 5
      // 47: ifne 2e
      // 4a: ldc2_w -4638139716833935350
      // 4d: lload 2
      // 4e: lcmp
      // 4f: ifgt 5f
      // 52: goto 5f
      // 55: ldc2_w -6540705641070545025
      // 58: lload 2
      // 59: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: iload 6
      // 61: iload 5
      // 63: lload 2
      // 64: lconst_0
      // 65: lcmp
      // 66: iflt 71
      // 69: ifeq 90
      // 6c: aload 0
      // 6d: getfield a/Wn.e [Ljava/lang/Object;
      // 70: arraylength
      // 71: if_icmpge 93
      // 74: goto 81
      // 77: ldc2_w -6540705641070545025
      // 7a: lload 2
      // 7b: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: iload 6
      // 83: goto 90
      // 86: ldc2_w -6540705641070545025
      // 89: lload 2
      // 8a: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: goto 94
      // 93: bipush -1
      // 94: ireturn
      // try (31 -> 39): 44 a/Pl
      // try (48 -> 59): 60 a/Pl
      // try (55 -> 65): 66 a/Pl
   }

   final void X(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/Wn.b J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: lload 3
      // 13: dup2
      // 14: ldc2_w 54942211172102
      // 17: lxor
      // 18: lstore 5
      // 1a: pop2
      // 1b: ldc2_w 7704678526470139489
      // 1e: lload 3
      // 1f: invokedynamic Í (JJ)I bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: bipush 0
      // 25: istore 8
      // 27: istore 7
      // 29: aload 0
      // 2a: getfield a/Wn.e [Ljava/lang/Object;
      // 2d: iload 8
      // 2f: aaload
      // 30: ifnull 3b
      // 33: iinc 8 1
      // 36: iload 7
      // 38: ifeq 29
      // 3b: iload 8
      // 3d: lload 3
      // 3e: ldc2_w 4474602737860483133
      // 41: lcmp
      // 42: ifgt 38
      // 45: bipush 1
      // 46: iadd
      // 47: aload 0
      // 48: getfield a/Wn.Y I
      // 4b: iand
      // 4c: istore 9
      // 4e: iload 9
      // 50: iload 8
      // 52: if_icmpeq df
      // 55: aload 0
      // 56: getfield a/Wn.e [Ljava/lang/Object;
      // 59: iload 9
      // 5b: lload 3
      // 5c: lconst_0
      // 5d: lcmp
      // 5e: ifle 67
      // 61: aaload
      // 62: ifnull cf
      // 65: aload 1
      // 66: bipush 0
      // 67: aaload
      // 68: checkcast java/util/function/IntPredicate
      // 6b: iload 9
      // 6d: invokeinterface java/util/function/IntPredicate.test (I)Z 2
      // 72: lconst_1
      // 73: lload 3
      // 74: lcmp
      // 75: ifge dc
      // 78: iload 7
      // 7a: ifne d8
      // 7d: goto 8a
      // 80: ldc2_w 7705644170892179626
      // 83: lload 3
      // 84: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: ifeq cf
      // 8d: goto 9a
      // 90: ldc2_w 7705644170892179626
      // 93: lload 3
      // 94: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: aload 0
      // 9b: iload 9
      // 9d: lload 5
      // 9f: bipush 2
      // a0: anewarray 5
      // a3: dup_x2
      // a4: dup_x2
      // a5: pop
      // a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a9: bipush 1
      // aa: swap
      // ab: aastore
      // ac: dup_x1
      // ad: swap
      // ae: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b1: bipush 0
      // b2: swap
      // b3: aastore
      // b4: invokevirtual a/Wn.l ([Ljava/lang/Object;)V
      // b7: iload 7
      // b9: lload 3
      // ba: lconst_0
      // bb: lcmp
      // bc: ifle 50
      // bf: ifeq 4e
      // c2: goto cf
      // c5: ldc2_w 7705644170892179626
      // c8: lload 3
      // c9: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: athrow
      // cf: iload 9
      // d1: bipush 1
      // d2: iadd
      // d3: aload 0
      // d4: getfield a/Wn.Y I
      // d7: iand
      // d8: istore 9
      // da: iload 7
      // dc: ifeq 4e
      // df: lload 3
      // e0: lconst_0
      // e1: lcmp
      // e2: iflt 55
      // e5: return
      // try (46 -> 67): 68 a/Pl
      // try (55 -> 73): 74 a/Pl
      // try (72 -> 103): 104 a/Pl
   }

   final void m(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      Arrays.fill(this.e, null);
      this.E = a<"x">(24010, 2846072671659876000L ^ var2);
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: pop
      // 016: getstatic a/Wn.b J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 2594347775251
      // 021: lxor
      // 022: lstore 5
      // 024: dup2
      // 025: ldc2_w 133137309906435
      // 028: lxor
      // 029: lstore 7
      // 02b: pop2
      // 02c: aload 0
      // 02d: getfield a/Wn.e [Ljava/lang/Object;
      // 030: astore 10
      // 032: aload 10
      // 034: arraylength
      // 035: newarray 10
      // 037: astore 11
      // 039: aload 0
      // 03a: iload 2
      // 03b: anewarray 5
      // 03e: putfield a/Wn.e [Ljava/lang/Object;
      // 041: aload 0
      // 042: iload 2
      // 043: bipush 1
      // 044: isub
      // 045: putfield a/Wn.Y I
      // 048: ldc2_w 869985220106733727
      // 04b: lload 3
      // 04c: invokedynamic Í (JJ)I bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: aload 0
      // 052: iload 2
      // 053: bipush 1
      // 054: anewarray 5
      // 057: dup_x1
      // 058: swap
      // 059: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05c: bipush 0
      // 05d: swap
      // 05e: aastore
      // 05f: invokestatic a/RZ.z ([Ljava/lang/Object;)I
      // 062: putfield a/Wn.q I
      // 065: bipush 0
      // 066: istore 12
      // 068: istore 9
      // 06a: iload 12
      // 06c: aload 10
      // 06e: arraylength
      // 06f: if_icmpge 129
      // 072: iload 9
      // 074: ifne 152
      // 077: aload 10
      // 079: iload 12
      // 07b: aaload
      // 07c: astore 13
      // 07e: aload 13
      // 080: iload 9
      // 082: ifne 0c2
      // 085: ifnonnull 0b3
      // 088: goto 095
      // 08b: ldc2_w 869678730649149012
      // 08e: lload 3
      // 08f: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 11
      // 097: iload 12
      // 099: bipush -1
      // 09a: iastore
      // 09b: lload 3
      // 09c: lconst_0
      // 09d: lcmp
      // 09e: iflt 124
      // 0a1: iload 9
      // 0a3: ifeq 121
      // 0a6: goto 0b3
      // 0a9: ldc2_w 869678730649149012
      // 0ac: lload 3
      // 0ad: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 13
      // 0b5: goto 0c2
      // 0b8: ldc2_w 869678730649149012
      // 0bb: lload 3
      // 0bc: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: invokevirtual java/lang/Object.hashCode ()I
      // 0c5: lload 5
      // 0c7: bipush 2
      // 0c8: anewarray 5
      // 0cb: dup_x2
      // 0cc: dup_x2
      // 0cd: pop
      // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d1: bipush 1
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d9: bipush 0
      // 0da: swap
      // 0db: aastore
      // 0dc: invokestatic a/RZ.g ([Ljava/lang/Object;)I
      // 0df: aload 0
      // 0e0: getfield a/Wn.Y I
      // 0e3: iand
      // 0e4: istore 14
      // 0e6: aload 0
      // 0e7: getfield a/Wn.e [Ljava/lang/Object;
      // 0ea: iload 14
      // 0ec: aaload
      // 0ed: ifnull 10b
      // 0f0: iload 14
      // 0f2: bipush 1
      // 0f3: iadd
      // 0f4: aload 0
      // 0f5: iload 9
      // 0f7: ifne 0e0
      // 0fa: getfield a/Wn.Y I
      // 0fd: iand
      // 0fe: lconst_0
      // 0ff: lload 3
      // 100: lcmp
      // 101: ifge 126
      // 104: istore 14
      // 106: iload 9
      // 108: ifeq 0e6
      // 10b: aload 0
      // 10c: getfield a/Wn.e [Ljava/lang/Object;
      // 10f: lload 3
      // 110: lconst_0
      // 111: lcmp
      // 112: iflt 0ed
      // 115: iload 14
      // 117: aload 13
      // 119: aastore
      // 11a: aload 11
      // 11c: iload 12
      // 11e: iload 14
      // 120: iastore
      // 121: iinc 12 1
      // 124: iload 9
      // 126: ifeq 06a
      // 129: lconst_0
      // 12a: lload 3
      // 12b: lcmp
      // 12c: ifgt 152
      // 12f: aload 0
      // 130: iload 2
      // 131: aload 11
      // 133: lload 7
      // 135: bipush 3
      // 136: anewarray 5
      // 139: dup_x2
      // 13a: dup_x2
      // 13b: pop
      // 13c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13f: bipush 2
      // 140: swap
      // 141: aastore
      // 142: dup_x1
      // 143: swap
      // 144: bipush 1
      // 145: swap
      // 146: aastore
      // 147: dup_x1
      // 148: swap
      // 149: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14c: bipush 0
      // 14d: swap
      // 14e: aastore
      // 14f: invokevirtual a/Wn.i ([Ljava/lang/Object;)V
      // 152: return
      // try (72 -> 76): 77 a/Pl
      // try (75 -> 91): 92 a/Pl
      // try (81 -> 97): 98 a/Pl
   }

   public static void I(AY[] var0) {
      I = var0;
   }

   public static AY[] S() {
      return I;
   }

   static {
      long var11 = b ^ 65972435969394L;
      a();
      b<"Í">(null, 9163138561173662090L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "e;=*ìÈC\u008a\u0017Ê#SÈJx~¶§\u0091\u0092¥\u001cã²";
      int var5 = "e;=*ìÈC\u008a\u0017Ê#SÈJx~¶§\u0091\u0092¥\u001cã²".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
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
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new ConcurrentHashMap();
      T = a<"x">(14304, var11 ^ 6211192383869140603L);
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30386;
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Wn", var15);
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
         throw new RuntimeException("a/Wn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 17;
         case 1 -> 32;
         case 2 -> 10;
         case 3 -> 6;
         case 4 -> 39;
         case 5 -> 41;
         case 6 -> 8;
         case 7 -> 4;
         case 8 -> 63;
         case 9 -> 31;
         case 10 -> 54;
         case 11 -> 44;
         case 12 -> 23;
         case 13 -> 36;
         case 14 -> 3;
         case 15 -> 28;
         case 16 -> 30;
         case 17 -> 16;
         case 18 -> 50;
         case 19 -> 38;
         case 20 -> 46;
         case 21 -> 11;
         case 22 -> 61;
         case 23 -> 1;
         case 24 -> 9;
         case 25 -> 14;
         case 26 -> 35;
         case 27 -> 60;
         case 28 -> 2;
         case 29 -> 22;
         case 30 -> 26;
         case 31 -> 27;
         case 32 -> 12;
         case 33 -> 51;
         case 34 -> 42;
         case 35 -> 45;
         case 36 -> 43;
         case 37 -> 40;
         case 38 -> 20;
         case 39 -> 49;
         case 40 -> 58;
         case 41 -> 5;
         case 42 -> 29;
         case 43 -> 34;
         case 44 -> 52;
         case 45 -> 55;
         case 46 -> 57;
         case 47 -> 21;
         case 48 -> 18;
         case 49 -> 0;
         case 50 -> 62;
         case 51 -> 48;
         case 52 -> 24;
         case 53 -> 7;
         case 54 -> 47;
         case 55 -> 25;
         case 56 -> 33;
         case 57 -> 53;
         case 58 -> 37;
         case 59 -> 56;
         case 60 -> 19;
         case 61 -> 59;
         case 62 -> 15;
         default -> 13;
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
      g[0] = "\u0015\"i\u001c";
      g[1] = "4Ix\u0002";
      g[2] = "5j&k";
      g[3] = int.class;
      h[3] = "java/lang/Integer";
      g[4] = "bKm~`X\u0002";
      g[5] = void.class;
      h[5] = "java/lang/Void";
      g[6] = "ES^74$N\\OxU*EWK\"";
      g[7] = "X,hN:U\u001aa<(n$\u001fl;G9E\u000e>o(z\u0018\u000b?lIkJ_P";
      g[8] = "`{W\u0005;{\"6\u0003cD\nbj\u0004\u00125afj\t_\u00051:v\b\u001f|:<{\bc";
      g[9] = "\u0014H\u0007A;$GA\u001cAW{-\u0003\u0007\n.oL\u0006\u0002Wm\u001e";
      g[10] = "e\b7C`86\u0001,C\f\u007f\\C7\bus=F2U6\u0002";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, Wn.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(478418210826108L, 0L);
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
      Object var5 = g[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(478418210826108L, 0L);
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
            var23 = b(478418210826108L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 225 && var8 != 'm' && var8 != 'y' && var8 != 243) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 205) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'y') {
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
         throw new RuntimeException("a/Wn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
