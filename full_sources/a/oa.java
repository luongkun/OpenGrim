package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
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

public class oa {
   private final ay[] T;
   private int z;
   private int h;
   private int e;
   private boolean I;
   private static final long a = odd.HS(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[17];
   private static final String[] g = new String[17];

   oa(int var1, long var2, int var4) {
      long var5 = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      super();
      this.I = (boolean)a<"g">(15063, 3865399206340450420L ^ var5);
      this.T = new ay[var4];
   }

   @Nullable ay X(Object[] param1) {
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
      // 0c: getstatic a/oa.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 4416771122698409850
      // 15: lload 2
      // 16: invokedynamic G (JJ)Ljava/lang/String; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnull 44
      // 23: getfield a/oa.I Z
      // 26: ifne 5c
      // 29: goto 36
      // 2c: ldc2_w 4416837391032109631
      // 2f: lload 2
      // 30: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: goto 44
      // 3a: ldc2_w 4416837391032109631
      // 3d: lload 2
      // 3e: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 4
      // 46: ifnull 6b
      // 49: getfield a/oa.h I
      // 4c: ifne 6a
      // 4f: goto 5c
      // 52: ldc2_w 4416837391032109631
      // 55: lload 2
      // 56: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aconst_null
      // 5d: goto 8b
      // 60: ldc2_w 4416837391032109631
      // 63: lload 2
      // 64: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 0
      // 6b: getfield a/oa.T [La/ay;
      // 6e: aload 0
      // 6f: aload 0
      // 70: getfield a/oa.h I
      // 73: bipush 1
      // 74: isub
      // 75: bipush 1
      // 76: anewarray 4
      // 79: dup_x1
      // 7a: swap
      // 7b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7e: bipush 0
      // 7f: swap
      // 80: aastore
      // 81: ldc2_w 4416735412825383462
      // 84: lload 2
      // 85: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: aaload
      // 8b: areturn
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 27): 28 a/Pl
      // try (32 -> 36): 37 a/Pl
      // try (34 -> 43): 43 a/Pl
   }

   ay I(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 7
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast a/yE
      // 01c: astore 6
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 5
      // 029: dup
      // 02a: bipush 4
      // 02b: aaload
      // 02c: checkcast java/lang/Integer
      // 02f: invokevirtual java/lang/Integer.intValue ()I
      // 032: istore 2
      // 033: pop
      // 034: getstatic a/oa.a J
      // 037: lload 3
      // 038: lxor
      // 039: lstore 3
      // 03a: ldc2_w -5751723669567120868
      // 03d: lload 3
      // 03e: invokedynamic G (JJ)Ljava/lang/String; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: aload 0
      // 044: sipush 29624
      // 047: ldc2_w 7955036795783018528
      // 04a: lload 3
      // 04b: lxor
      // 04c: invokedynamic g (IJ)I bsm=a/oa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: putfield a/oa.e I
      // 054: astore 8
      // 056: aload 0
      // 057: aload 8
      // 059: ifnull 0a7
      // 05c: getfield a/oa.h I
      // 05f: aload 0
      // 060: getfield a/oa.T [La/ay;
      // 063: arraylength
      // 064: if_icmpne 0a6
      // 067: goto 074
      // 06a: ldc2_w -5751798143570458791
      // 06d: lload 3
      // 06e: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 0
      // 075: aload 0
      // 076: bipush 1
      // 077: bipush 1
      // 078: anewarray 4
      // 07b: dup_x1
      // 07c: swap
      // 07d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 080: bipush 0
      // 081: swap
      // 082: aastore
      // 083: ldc2_w -5751900116042453184
      // 086: lload 3
      // 087: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: putfield a/oa.z I
      // 08f: aload 0
      // 090: dup
      // 091: getfield a/oa.h I
      // 094: bipush 1
      // 095: isub
      // 096: putfield a/oa.h I
      // 099: goto 0a6
      // 09c: ldc2_w -5751798143570458791
      // 09f: lload 3
      // 0a0: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: aload 0
      // 0a8: getfield a/oa.h I
      // 0ab: bipush 1
      // 0ac: anewarray 4
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b4: bipush 0
      // 0b5: swap
      // 0b6: aastore
      // 0b7: ldc2_w -5751900116042453184
      // 0ba: lload 3
      // 0bb: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: istore 9
      // 0c2: aload 8
      // 0c4: aload 0
      // 0c5: getfield a/oa.T [La/ay;
      // 0c8: iload 9
      // 0ca: aaload
      // 0cb: astore 10
      // 0cd: ifnull 14a
      // 0d0: aload 10
      // 0d2: ldc2_w 8181618990174212954
      // 0d5: lload 3
      // 0d6: lcmp
      // 0d7: iflt 0fe
      // 0da: ifnonnull 0fc
      // 0dd: goto 0ea
      // 0e0: ldc2_w -5751798143570458791
      // 0e3: lload 3
      // 0e4: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: new a/ay
      // 0ed: dup
      // 0ee: invokespecial a/ay.<init> ()V
      // 0f1: astore 10
      // 0f3: aload 0
      // 0f4: getfield a/oa.T [La/ay;
      // 0f7: iload 9
      // 0f9: aload 10
      // 0fb: aastore
      // 0fc: aload 10
      // 0fe: aload 6
      // 100: iload 5
      // 102: iload 7
      // 104: iload 2
      // 105: bipush 4
      // 106: anewarray 4
      // 109: dup_x1
      // 10a: swap
      // 10b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10e: bipush 3
      // 10f: swap
      // 110: aastore
      // 111: dup_x1
      // 112: swap
      // 113: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 116: bipush 2
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11e: bipush 1
      // 11f: swap
      // 120: aastore
      // 121: dup_x1
      // 122: swap
      // 123: bipush 0
      // 124: swap
      // 125: aastore
      // 126: ldc2_w -5752018031787173275
      // 129: lload 3
      // 12a: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: aload 0
      // 130: dup
      // 131: getfield a/oa.h I
      // 134: bipush 1
      // 135: iadd
      // 136: putfield a/oa.h I
      // 139: aload 0
      // 13a: sipush 29624
      // 13d: ldc2_w 7955036795783018528
      // 140: lload 3
      // 141: lxor
      // 142: invokedynamic g (IJ)I bsm=a/oa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: putfield a/oa.I Z
      // 14a: aload 10
      // 14c: aload 8
      // 14e: ifnonnull 182
      // 151: ldc2_w -5752676953564275082
      // 154: lload 3
      // 155: invokedynamic G (JJ)Z bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ifeq 178
      // 15d: goto 16a
      // 160: ldc2_w -5751798143570458791
      // 163: lload 3
      // 164: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: bipush 0
      // 16b: goto 179
      // 16e: ldc2_w -5751798143570458791
      // 171: lload 3
      // 172: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: bipush 1
      // 179: ldc2_w -5751866849679096422
      // 17c: lload 3
      // 17d: invokedynamic G (ZJJ)V bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: areturn
      // try (46 -> 54): 55 a/Pl
      // try (49 -> 80): 81 a/Pl
      // try (106 -> 113): 114 a/Pl
      // try (173 -> 180): 181 a/Pl
      // try (176 -> 187): 187 a/Pl
   }

   void u(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.I = (boolean)a<"g">(15063, 3865403388916731519L ^ var2);
   }

   @Nullable ay r(Object[] param1) {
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
      // 0c: getstatic a/oa.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -1761202157258109505
      // 15: lload 2
      // 16: invokedynamic G (JJ)Ljava/lang/String; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: bipush 1
      // 1f: aload 4
      // 21: ifnull 5e
      // 24: putfield a/oa.I Z
      // 27: lconst_1
      // 28: lload 2
      // 29: lcmp
      // 2a: ifgt 57
      // 2d: aload 0
      // 2e: getfield a/oa.h I
      // 31: ifne 4d
      // 34: goto 41
      // 37: ldc2_w -1761272337887457030
      // 3a: lload 2
      // 3b: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aconst_null
      // 42: areturn
      // 43: ldc2_w -1761272337887457030
      // 46: lload 2
      // 47: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: dup
      // 4f: getfield a/oa.h I
      // 52: bipush 1
      // 53: isub
      // 54: putfield a/oa.h I
      // 57: aload 0
      // 58: dup
      // 59: getfield a/oa.e I
      // 5c: bipush 1
      // 5d: iadd
      // 5e: putfield a/oa.e I
      // 61: aload 0
      // 62: getfield a/oa.T [La/ay;
      // 65: aload 0
      // 66: aload 0
      // 67: getfield a/oa.h I
      // 6a: bipush 1
      // 6b: anewarray 4
      // 6e: dup_x1
      // 6f: swap
      // 70: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 73: bipush 0
      // 74: swap
      // 75: aastore
      // 76: ldc2_w -1761449091486271261
      // 79: lload 2
      // 7a: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: aaload
      // 80: areturn
      // try (16 -> 28): 29 a/Pl
      // try (20 -> 35): 35 a/Pl
   }

   @Nullable ay c(Object[] param1) {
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
      // 0c: getstatic a/oa.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 3588489813737167869
      // 15: lload 2
      // 16: invokedynamic G (JJ)Ljava/lang/String; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnull 54
      // 23: sipush 15063
      // 26: ldc2_w 3865449001845403823
      // 29: lload 2
      // 2a: lxor
      // 2b: invokedynamic g (IJ)I bsm=a/oa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: putfield a/oa.I Z
      // 33: aload 0
      // 34: getfield a/oa.e I
      // 37: ifne 53
      // 3a: goto 47
      // 3d: ldc2_w 3588427321199871672
      // 40: lload 2
      // 41: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aconst_null
      // 48: areturn
      // 49: ldc2_w 3588427321199871672
      // 4c: lload 2
      // 4d: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 0
      // 54: getfield a/oa.T [La/ay;
      // 57: aload 0
      // 58: aload 0
      // 59: getfield a/oa.h I
      // 5c: bipush 1
      // 5d: anewarray 4
      // 60: dup_x1
      // 61: swap
      // 62: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 65: bipush 0
      // 66: swap
      // 67: aastore
      // 68: ldc2_w 3588243979291160225
      // 6b: lload 2
      // 6c: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/oa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: aaload
      // 72: astore 5
      // 74: aload 0
      // 75: dup
      // 76: getfield a/oa.h I
      // 79: bipush 1
      // 7a: iadd
      // 7b: putfield a/oa.h I
      // 7e: aload 0
      // 7f: dup
      // 80: getfield a/oa.e I
      // 83: bipush 1
      // 84: isub
      // 85: putfield a/oa.e I
      // 88: aload 5
      // 8a: areturn
      // try (16 -> 28): 29 a/Pl
      // try (19 -> 35): 35 a/Pl
   }

   void s(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.z = a<"g">(29624, 7955004227447466355L ^ var2);
      this.h = a<"g">(29624, 7955004227447466355L ^ var2);
      this.e = a<"g">(29624, 7955004227447466355L ^ var2);
      this.I = (boolean)a<"g">(15063, 3865457587323920413L ^ var2);
   }

   private int n(Object[] var1) {
      int var2 = (Integer)var1[0];
      return (this.z + var2) % this.T.length;
   }

   static {
      a();
      long var0 = a ^ 39223567705251L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "º\u009e\u0084È\u0097%&\u0099\u001dÊÌ\u0015wË\u009cÌ";
      int var7 = "º\u009e\u0084È\u0097%&\u0099\u001dÊÌ\u0015wË\u009cÌ".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var2.doFinal(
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
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15286;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/oa", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/oa" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 48;
         case 1 -> 49;
         case 2 -> 43;
         case 3 -> 46;
         case 4 -> 24;
         case 5 -> 27;
         case 6 -> 45;
         case 7 -> 15;
         case 8 -> 33;
         case 9 -> 42;
         case 10 -> 11;
         case 11 -> 20;
         case 12 -> 47;
         case 13 -> 59;
         case 14 -> 34;
         case 15 -> 26;
         case 16 -> 44;
         case 17 -> 28;
         case 18 -> 8;
         case 19 -> 57;
         case 20 -> 9;
         case 21 -> 0;
         case 22 -> 36;
         case 23 -> 29;
         case 24 -> 7;
         case 25 -> 35;
         case 26 -> 52;
         case 27 -> 23;
         case 28 -> 3;
         case 29 -> 41;
         case 30 -> 51;
         case 31 -> 6;
         case 32 -> 50;
         case 33 -> 37;
         case 34 -> 16;
         case 35 -> 12;
         case 36 -> 19;
         case 37 -> 10;
         case 38 -> 13;
         case 39 -> 62;
         case 40 -> 5;
         case 41 -> 55;
         case 42 -> 38;
         case 43 -> 18;
         case 44 -> 21;
         case 45 -> 40;
         case 46 -> 4;
         case 47 -> 22;
         case 48 -> 30;
         case 49 -> 1;
         case 50 -> 2;
         case 51 -> 53;
         case 52 -> 39;
         case 53 -> 60;
         case 54 -> 58;
         case 55 -> 14;
         case 56 -> 63;
         case 57 -> 25;
         case 58 -> 32;
         case 59 -> 61;
         case 60 -> 17;
         case 61 -> 31;
         case 62 -> 54;
         default -> 56;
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
      f[0] = "Ntx\u0002";
      f[1] = "6y\u00138\u0019\u001f=v\u0002wd\u0007.q\u000b>";
      f[2] = "\u00029\u0016\u000f";
      f[3] = "Dq.Ki\u001c1Q%DxSP_.O|\t$";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "N\t3*";
      f[6] = "jf*.$5\u001fF!!5z~H**1 \n";
      f[7] = void.class;
      g[7] = "java/lang/Void";
      f[8] = "L!\u0014\u0006";
      f[9] = boolean.class;
      g[9] = "java/lang/Boolean";
      f[10] = "%3\u001995\u007f.<\bvTq%7\f,";
      f[11] = "wE\n9/v|\u001fS@@\u0019\"\u0014R:nf%A\u000b+\u0012$uJ\\&w{c\u001e\t@";
      f[12] = "\nEE\u0010r Z\u000f\u0001MBc7\tB\u0015\u007fbTNW\u0004{\u001b\n\\V\u001b$~UJ\u0002NB";
      f[13] = "-T\u0016/SbpHS!*<\u0014\u0019\u001drP&k\u001eH+AZ.^U|J (_V+*";
      f[14] = "\u0015]S\u007f(\u001c\u001e\u0007\n\u0006QsEQ\ty+C\f\u0005U;\u0015";
      f[15] = " mN\"^\b}q\u000b,'Y\u0019'\u0012z\u001dP$a\u0005a_0\"z\u0012&G\rdm\td'";
      f[16] = ".:CF\u0014\u001b~p\u0007\u001b$@\u0013vDC\u0019Yp1QR\u001d ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, oa.class.getClassLoader());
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
            var12 = b(773156402600105L, 0L);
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
            var23 = b(773156402600105L, 0L);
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
            var23 = b(773156402600105L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 226 && var8 != 'F' && var8 != 230 && var8 != 208) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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
         throw new RuntimeException("a/oa" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
