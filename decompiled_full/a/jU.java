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

public class jU<T> {
   private long[] h;
   private @Nullable Object[] Y;
   private int c;
   private static final long a = odd.fT(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[15];
   private static final String[] i = new String[15];

   public jU() {
      long var1 = a ^ 42872968818486L;
      super();
      this.h = new long[a<"a">(17171, 240566277261550324L ^ var1)];
      this.Y = new Object[a<"a">(17171, 240566277261550324L ^ var1)];
   }

   int o(Object[] var1) {
      return this.c;
   }

   @Nullable Object Y(Object[] param1) {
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
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/jU.a J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: lload 4
      // 21: dup2
      // 22: ldc2_w 5333714073423
      // 25: lxor
      // 26: lstore 6
      // 28: pop2
      // 29: ldc2_w -1439805909563650169
      // 2c: lload 4
      // 2e: invokedynamic ê (JJ)[Ljava/lang/String; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 0
      // 34: getfield a/jU.h [J
      // 37: arraylength
      // 38: bipush 1
      // 39: isub
      // 3a: istore 9
      // 3c: lload 2
      // 3d: iload 9
      // 3f: lload 6
      // 41: bipush 3
      // 42: anewarray 5
      // 45: dup_x2
      // 46: dup_x2
      // 47: pop
      // 48: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b: bipush 2
      // 4c: swap
      // 4d: aastore
      // 4e: dup_x1
      // 4f: swap
      // 50: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 53: bipush 1
      // 54: swap
      // 55: aastore
      // 56: dup_x2
      // 57: dup_x2
      // 58: pop
      // 59: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: ldc2_w -1439932945908628310
      // 62: lload 4
      // 64: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: istore 10
      // 6b: astore 8
      // 6d: aload 0
      // 6e: getfield a/jU.Y [Ljava/lang/Object;
      // 71: iload 10
      // 73: aaload
      // 74: ifnull b7
      // 77: aload 0
      // 78: getfield a/jU.h [J
      // 7b: iload 10
      // 7d: laload
      // 7e: lload 2
      // 7f: lcmp
      // 80: aload 8
      // 82: ifnonnull b0
      // 85: ifne a9
      // 88: goto 96
      // 8b: ldc2_w -1439520349731218425
      // 8e: lload 4
      // 90: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: aload 0
      // 97: getfield a/jU.Y [Ljava/lang/Object;
      // 9a: iload 10
      // 9c: aaload
      // 9d: areturn
      // 9e: ldc2_w -1439520349731218425
      // a1: lload 4
      // a3: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: iload 10
      // ab: bipush 1
      // ac: iadd
      // ad: iload 9
      // af: iand
      // b0: istore 10
      // b2: aload 8
      // b4: ifnull 6d
      // b7: lload 4
      // b9: lconst_1
      // ba: lcmp
      // bb: iflt 77
      // be: aconst_null
      // bf: areturn
      // try (68 -> 77): 78 a/Pl
      // try (76 -> 87): 87 a/Pl
   }

   void m(Object[] param1) {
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
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 3
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic a/jU.a J
      // 01e: lload 5
      // 020: lxor
      // 021: lstore 5
      // 023: lload 5
      // 025: dup2
      // 026: ldc2_w 70057814107832
      // 029: lxor
      // 02a: lstore 7
      // 02c: dup2
      // 02d: ldc2_w 129151665404006
      // 030: lxor
      // 031: lstore 9
      // 033: pop2
      // 034: ldc2_w 7146572181700460718
      // 037: lload 5
      // 039: invokedynamic ê (JJ)[Ljava/lang/String; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 11
      // 040: bipush 2
      // 041: aload 0
      // 042: getfield a/jU.c I
      // 045: bipush 1
      // 046: iadd
      // 047: aload 11
      // 049: ifnonnull 098
      // 04c: imul
      // 04d: lconst_1
      // 04e: lload 5
      // 050: lcmp
      // 051: ifge 097
      // 054: aload 0
      // 055: getfield a/jU.h [J
      // 058: arraylength
      // 059: if_icmple 092
      // 05c: goto 06a
      // 05f: ldc2_w 7146291706551440174
      // 062: lload 5
      // 064: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: aload 0
      // 06b: lload 7
      // 06d: bipush 1
      // 06e: anewarray 5
      // 071: dup_x2
      // 072: dup_x2
      // 073: pop
      // 074: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 077: bipush 0
      // 078: swap
      // 079: aastore
      // 07a: ldc2_w 7146306422980599839
      // 07d: lload 5
      // 07f: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: goto 092
      // 087: ldc2_w 7146291706551440174
      // 08a: lload 5
      // 08c: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 0
      // 093: getfield a/jU.h [J
      // 096: arraylength
      // 097: bipush 1
      // 098: isub
      // 099: istore 12
      // 09b: lload 3
      // 09c: iload 12
      // 09e: lload 9
      // 0a0: bipush 3
      // 0a1: anewarray 5
      // 0a4: dup_x2
      // 0a5: dup_x2
      // 0a6: pop
      // 0a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0aa: bipush 2
      // 0ab: swap
      // 0ac: aastore
      // 0ad: dup_x1
      // 0ae: swap
      // 0af: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b2: bipush 1
      // 0b3: swap
      // 0b4: aastore
      // 0b5: dup_x2
      // 0b6: dup_x2
      // 0b7: pop
      // 0b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bb: bipush 0
      // 0bc: swap
      // 0bd: aastore
      // 0be: ldc2_w 7146409083870808963
      // 0c1: lload 5
      // 0c3: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: istore 13
      // 0ca: aload 0
      // 0cb: getfield a/jU.Y [Ljava/lang/Object;
      // 0ce: iload 13
      // 0d0: aaload
      // 0d1: ifnull 11b
      // 0d4: aload 0
      // 0d5: aload 11
      // 0d7: lload 5
      // 0d9: lconst_1
      // 0da: lcmp
      // 0db: iflt 0e3
      // 0de: ifnonnull 143
      // 0e1: aload 11
      // 0e3: ifnonnull 143
      // 0e6: goto 0f4
      // 0e9: ldc2_w 7146291706551440174
      // 0ec: lload 5
      // 0ee: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: getfield a/jU.h [J
      // 0f7: iload 13
      // 0f9: laload
      // 0fa: lload 3
      // 0fb: lcmp
      // 0fc: ifeq 11b
      // 0ff: goto 10d
      // 102: ldc2_w 7146291706551440174
      // 105: lload 5
      // 107: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: iload 13
      // 10f: bipush 1
      // 110: iadd
      // 111: iload 12
      // 113: iand
      // 114: istore 13
      // 116: aload 11
      // 118: ifnull 0ca
      // 11b: lload 5
      // 11d: lconst_1
      // 11e: lcmp
      // 11f: ifle 166
      // 122: aload 0
      // 123: lconst_0
      // 124: lload 5
      // 126: lcmp
      // 127: ifgt 135
      // 12a: aload 11
      // 12c: ifnonnull 167
      // 12f: getfield a/jU.Y [Ljava/lang/Object;
      // 132: iload 13
      // 134: aaload
      // 135: goto 143
      // 138: ldc2_w 7146291706551440174
      // 13b: lload 5
      // 13d: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: ifnonnull 15e
      // 146: aload 0
      // 147: dup
      // 148: getfield a/jU.c I
      // 14b: bipush 1
      // 14c: iadd
      // 14d: putfield a/jU.c I
      // 150: goto 15e
      // 153: ldc2_w 7146291706551440174
      // 156: lload 5
      // 158: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: aload 0
      // 15f: getfield a/jU.h [J
      // 162: iload 13
      // 164: lload 3
      // 165: lastore
      // 166: aload 0
      // 167: getfield a/jU.Y [Ljava/lang/Object;
      // 16a: iload 13
      // 16c: aload 2
      // 16d: aastore
      // 16e: return
      // try (36 -> 52): 53 a/Pl
      // try (43 -> 71): 72 a/Pl
      // try (116 -> 125): 126 a/Pl
      // try (123 -> 136): 137 a/Pl
      // try (153 -> 163): 164 a/Pl
      // try (168 -> 175): 176 a/Pl
   }

   void K(Object[] param1) {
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
      // 017: getstatic a/jU.a J
      // 01a: lload 4
      // 01c: lxor
      // 01d: lstore 4
      // 01f: lload 4
      // 021: dup2
      // 022: ldc2_w 54316892570329
      // 025: lxor
      // 026: lstore 6
      // 028: pop2
      // 029: ldc2_w 6454500046053636625
      // 02c: lload 4
      // 02e: invokedynamic ê (JJ)[Ljava/lang/String; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: aload 0
      // 034: getfield a/jU.h [J
      // 037: arraylength
      // 038: bipush 1
      // 039: isub
      // 03a: istore 9
      // 03c: astore 8
      // 03e: lload 2
      // 03f: iload 9
      // 041: lload 6
      // 043: bipush 3
      // 044: anewarray 5
      // 047: dup_x2
      // 048: dup_x2
      // 049: pop
      // 04a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04d: bipush 2
      // 04e: swap
      // 04f: aastore
      // 050: dup_x1
      // 051: swap
      // 052: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 055: bipush 1
      // 056: swap
      // 057: aastore
      // 058: dup_x2
      // 059: dup_x2
      // 05a: pop
      // 05b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05e: bipush 0
      // 05f: swap
      // 060: aastore
      // 061: ldc2_w 6454328015094264124
      // 064: lload 4
      // 066: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: istore 10
      // 06d: aload 0
      // 06e: getfield a/jU.Y [Ljava/lang/Object;
      // 071: iload 10
      // 073: aaload
      // 074: ifnull 0b7
      // 077: aload 0
      // 078: aload 8
      // 07a: ifnonnull 0df
      // 07d: getfield a/jU.h [J
      // 080: aload 8
      // 082: ifnonnull 0df
      // 085: goto 093
      // 088: ldc2_w 6454782383825922449
      // 08b: lload 4
      // 08d: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: iload 10
      // 095: laload
      // 096: lload 2
      // 097: lcmp
      // 098: ifeq 0b7
      // 09b: goto 0a9
      // 09e: ldc2_w 6454782383825922449
      // 0a1: lload 4
      // 0a3: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: iload 10
      // 0ab: bipush 1
      // 0ac: iadd
      // 0ad: iload 9
      // 0af: iand
      // 0b0: istore 10
      // 0b2: aload 8
      // 0b4: ifnull 06d
      // 0b7: lconst_0
      // 0b8: lload 4
      // 0ba: lcmp
      // 0bb: ifge 0eb
      // 0be: aload 0
      // 0bf: lconst_1
      // 0c0: lload 4
      // 0c2: lcmp
      // 0c3: ifgt 0d1
      // 0c6: aload 8
      // 0c8: ifnonnull 0ec
      // 0cb: getfield a/jU.Y [Ljava/lang/Object;
      // 0ce: iload 10
      // 0d0: aaload
      // 0d1: goto 0df
      // 0d4: ldc2_w 6454782383825922449
      // 0d7: lload 4
      // 0d9: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: ifnonnull 0e3
      // 0e2: return
      // 0e3: aload 0
      // 0e4: getfield a/jU.Y [Ljava/lang/Object;
      // 0e7: iload 10
      // 0e9: aconst_null
      // 0ea: aastore
      // 0eb: aload 0
      // 0ec: dup
      // 0ed: getfield a/jU.c I
      // 0f0: bipush 1
      // 0f1: isub
      // 0f2: putfield a/jU.c I
      // 0f5: iload 10
      // 0f7: bipush 1
      // 0f8: iadd
      // 0f9: iload 9
      // 0fb: iand
      // 0fc: istore 11
      // 0fe: aload 0
      // 0ff: getfield a/jU.Y [Ljava/lang/Object;
      // 102: iload 11
      // 104: aaload
      // 105: ifnull 278
      // 108: aload 0
      // 109: getfield a/jU.h [J
      // 10c: iload 11
      // 10e: laload
      // 10f: iload 9
      // 111: lload 6
      // 113: bipush 3
      // 114: anewarray 5
      // 117: dup_x2
      // 118: dup_x2
      // 119: pop
      // 11a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11d: bipush 2
      // 11e: swap
      // 11f: aastore
      // 120: dup_x1
      // 121: swap
      // 122: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 125: bipush 1
      // 126: swap
      // 127: aastore
      // 128: dup_x2
      // 129: dup_x2
      // 12a: pop
      // 12b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12e: bipush 0
      // 12f: swap
      // 130: aastore
      // 131: ldc2_w 6454328015094264124
      // 134: lload 4
      // 136: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: istore 12
      // 13d: iload 10
      // 13f: lload 4
      // 141: ldc2_w 2243387860172186455
      // 144: lcmp
      // 145: ifge 1c5
      // 148: aload 8
      // 14a: ifnonnull 1c5
      // 14d: iload 11
      // 14f: if_icmpgt 1c3
      // 152: goto 160
      // 155: ldc2_w 6454782383825922449
      // 158: lload 4
      // 15a: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: iload 10
      // 162: aload 8
      // 164: ifnonnull 1c0
      // 167: goto 175
      // 16a: ldc2_w 6454782383825922449
      // 16d: lload 4
      // 16f: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: iload 12
      // 177: if_icmpge 1bf
      // 17a: goto 188
      // 17d: ldc2_w 6454782383825922449
      // 180: lload 4
      // 182: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: iload 12
      // 18a: aload 8
      // 18c: ifnonnull 1c0
      // 18f: goto 19d
      // 192: ldc2_w 6454782383825922449
      // 195: lload 4
      // 197: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: iload 11
      // 19f: if_icmpgt 1bf
      // 1a2: goto 1b0
      // 1a5: ldc2_w 6454782383825922449
      // 1a8: lload 4
      // 1aa: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: bipush 1
      // 1b1: goto 218
      // 1b4: ldc2_w 6454782383825922449
      // 1b7: lload 4
      // 1b9: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: bipush 0
      // 1c0: goto 218
      // 1c3: iload 10
      // 1c5: aload 8
      // 1c7: ifnonnull 214
      // 1ca: iload 12
      // 1cc: if_icmplt 205
      // 1cf: goto 1dd
      // 1d2: ldc2_w 6454782383825922449
      // 1d5: lload 4
      // 1d7: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: athrow
      // 1dd: iload 12
      // 1df: aload 8
      // 1e1: ifnonnull 214
      // 1e4: goto 1f2
      // 1e7: ldc2_w 6454782383825922449
      // 1ea: lload 4
      // 1ec: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: iload 11
      // 1f4: if_icmpgt 217
      // 1f7: goto 205
      // 1fa: ldc2_w 6454782383825922449
      // 1fd: lload 4
      // 1ff: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: athrow
      // 205: bipush 1
      // 206: goto 214
      // 209: ldc2_w 6454782383825922449
      // 20c: lload 4
      // 20e: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: athrow
      // 214: goto 218
      // 217: bipush 0
      // 218: istore 13
      // 21a: aload 8
      // 21c: ldc2_w -4192554536045680360
      // 21f: lload 4
      // 221: lcmp
      // 222: ifgt 275
      // 225: ifnonnull 273
      // 228: iload 13
      // 22a: lconst_1
      // 22b: lload 4
      // 22d: lcmp
      // 22e: ifge 271
      // 231: ifne 26a
      // 234: goto 242
      // 237: ldc2_w 6454782383825922449
      // 23a: lload 4
      // 23c: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: athrow
      // 242: aload 0
      // 243: getfield a/jU.h [J
      // 246: iload 10
      // 248: aload 0
      // 249: getfield a/jU.h [J
      // 24c: iload 11
      // 24e: laload
      // 24f: lastore
      // 250: aload 0
      // 251: getfield a/jU.Y [Ljava/lang/Object;
      // 254: iload 10
      // 256: aload 0
      // 257: getfield a/jU.Y [Ljava/lang/Object;
      // 25a: iload 11
      // 25c: aaload
      // 25d: aastore
      // 25e: aload 0
      // 25f: getfield a/jU.Y [Ljava/lang/Object;
      // 262: iload 11
      // 264: aconst_null
      // 265: aastore
      // 266: iload 11
      // 268: istore 10
      // 26a: iload 11
      // 26c: bipush 1
      // 26d: iadd
      // 26e: iload 9
      // 270: iand
      // 271: istore 11
      // 273: aload 8
      // 275: ifnull 0fe
      // 278: return
      // try (68 -> 74): 75 a/Pl
      // try (71 -> 84): 85 a/Pl
      // try (97 -> 111): 112 a/Pl
      // try (172 -> 181): 182 a/Pl
      // try (179 -> 189): 190 a/Pl
      // try (186 -> 196): 197 a/Pl
      // try (194 -> 204): 205 a/Pl
      // try (201 -> 211): 212 a/Pl
      // try (209 -> 218): 218 a/Pl
      // try (225 -> 229): 230 a/Pl
      // try (227 -> 237): 238 a/Pl
      // try (234 -> 244): 245 a/Pl
      // try (242 -> 250): 251 a/Pl
      // try (258 -> 270): 271 a/Pl
   }

   private void i(Object[] param1) {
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
      // 0c: getstatic a/jU.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 70057814107832
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -7061435995742257789
      // 1e: lload 2
      // 1f: invokedynamic ê (JJ)[Ljava/lang/String; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 0
      // 25: getfield a/jU.h [J
      // 28: astore 7
      // 2a: aload 0
      // 2b: getfield a/jU.Y [Ljava/lang/Object;
      // 2e: astore 8
      // 30: aload 0
      // 31: bipush 2
      // 32: aload 7
      // 34: arraylength
      // 35: imul
      // 36: newarray 11
      // 38: putfield a/jU.h [J
      // 3b: aload 0
      // 3c: bipush 2
      // 3d: aload 8
      // 3f: arraylength
      // 40: imul
      // 41: anewarray 5
      // 44: putfield a/jU.Y [Ljava/lang/Object;
      // 47: aload 0
      // 48: sipush 21209
      // 4b: ldc2_w 3577780613062564252
      // 4e: lload 2
      // 4f: lxor
      // 50: invokedynamic a (IJ)I bsm=a/jU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: putfield a/jU.c I
      // 58: bipush 0
      // 59: istore 9
      // 5b: astore 6
      // 5d: iload 9
      // 5f: aload 7
      // 61: arraylength
      // 62: if_icmpge e3
      // 65: aload 6
      // 67: lload 2
      // 68: ldc2_w 2458702980292753598
      // 6b: lcmp
      // 6c: ifgt 74
      // 6f: ifnonnull ef
      // 72: aload 8
      // 74: aload 6
      // 76: ifnonnull ab
      // 79: goto 86
      // 7c: ldc2_w -7061153117345124861
      // 7f: lload 2
      // 80: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: iload 9
      // 88: aaload
      // 89: ifnull db
      // 8c: goto 99
      // 8f: ldc2_w -7061153117345124861
      // 92: lload 2
      // 93: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: aload 8
      // 9b: iload 9
      // 9d: aaload
      // 9e: goto ab
      // a1: ldc2_w -7061153117345124861
      // a4: lload 2
      // a5: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: astore 10
      // ad: aload 0
      // ae: aload 7
      // b0: iload 9
      // b2: laload
      // b3: aload 10
      // b5: lload 4
      // b7: bipush 3
      // b8: anewarray 5
      // bb: dup_x2
      // bc: dup_x2
      // bd: pop
      // be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c1: bipush 2
      // c2: swap
      // c3: aastore
      // c4: dup_x1
      // c5: swap
      // c6: bipush 1
      // c7: swap
      // c8: aastore
      // c9: dup_x2
      // ca: dup_x2
      // cb: pop
      // cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cf: bipush 0
      // d0: swap
      // d1: aastore
      // d2: ldc2_w -7061562003984682586
      // d5: lload 2
      // d6: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/jU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: iinc 9 1
      // de: aload 6
      // e0: ifnull 5d
      // e3: aload 8
      // e5: lconst_0
      // e6: lload 2
      // e7: lcmp
      // e8: ifgt 74
      // eb: aconst_null
      // ec: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;Ljava/lang/Object;)V
      // ef: return
      // try (55 -> 64): 65 a/Pl
      // try (61 -> 72): 73 a/Pl
      // try (69 -> 80): 81 a/Pl
   }

   private static int l(Object[] var0) {
      long var4 = (Long)var0[0];
      long var1 = (Long)var0[2];
      int var3 = (Integer)var0[1];
      var1 = a ^ var1;
      long var6 = (var4 ^ var4 >>> a<"a">(16724, 9047020316436813004L ^ var1)) * f;
      return (int)(var6 >>> a<"a">(16724, 9047020316436813004L ^ var1)) & var3;
   }

   static {
      a();
      long var5 = a ^ 30122542875601L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[3];
      int var10 = 0;
      String var11 = "ùw\u00193æça!º\u0092aêr\u0003\r#[%\u0094f[\u008b\u0006¼";
      int var12 = "ùw\u00193æça!º\u0092aêr\u0003\r#[%\u0094f[\u008b\u0006¼".length();
      byte var9 = 0;

      do {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         var10001 = var10++;
         long var15 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte[] var17 = var7.doFinal(
            new byte[]{
               (byte)(var15 >>> 56),
               (byte)(var15 >>> 48),
               (byte)(var15 >>> 40),
               (byte)(var15 >>> 32),
               (byte)(var15 >>> 24),
               (byte)(var15 >>> 16),
               (byte)(var15 >>> 8),
               (byte)var15
            }
         );
         long var10004 = (var17[0] & 255L) << 56
            | (var17[1] & 255L) << 48
            | (var17[2] & 255L) << 40
            | (var17[3] & 255L) << 32
            | (var17[4] & 255L) << 24
            | (var17[5] & 255L) << 16
            | (var17[6] & 255L) << 8
            | var17[7] & 255L;
         byte var23 = -1;
         var13[var10001] = var10004;
      } while (var9 < var12);

      b = var13;
      d = new ConcurrentHashMap();
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -5789209943993476041L;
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
      long var22 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var20 = -1;
      f = var22;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21828;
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
         throw new RuntimeException("a/jU", var15);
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
         throw new RuntimeException("a/jU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 28;
         case 1 -> 2;
         case 2 -> 1;
         case 3 -> 39;
         case 4 -> 31;
         case 5 -> 13;
         case 6 -> 14;
         case 7 -> 41;
         case 8 -> 32;
         case 9 -> 7;
         case 10 -> 44;
         case 11 -> 4;
         case 12 -> 62;
         case 13 -> 38;
         case 14 -> 6;
         case 15 -> 46;
         case 16 -> 47;
         case 17 -> 33;
         case 18 -> 18;
         case 19 -> 11;
         case 20 -> 21;
         case 21 -> 40;
         case 22 -> 37;
         case 23 -> 12;
         case 24 -> 60;
         case 25 -> 42;
         case 26 -> 57;
         case 27 -> 61;
         case 28 -> 50;
         case 29 -> 55;
         case 30 -> 30;
         case 31 -> 20;
         case 32 -> 54;
         case 33 -> 16;
         case 34 -> 27;
         case 35 -> 63;
         case 36 -> 23;
         case 37 -> 34;
         case 38 -> 17;
         case 39 -> 58;
         case 40 -> 48;
         case 41 -> 53;
         case 42 -> 26;
         case 43 -> 52;
         case 44 -> 24;
         case 45 -> 15;
         case 46 -> 25;
         case 47 -> 5;
         case 48 -> 0;
         case 49 -> 49;
         case 50 -> 51;
         case 51 -> 10;
         case 52 -> 36;
         case 53 -> 22;
         case 54 -> 43;
         case 55 -> 8;
         case 56 -> 59;
         case 57 -> 56;
         case 58 -> 9;
         case 59 -> 19;
         case 60 -> 35;
         case 61 -> 29;
         case 62 -> 3;
         default -> 45;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "%-Vd";
      g[1] = "V/\u0013NW\u001e#\u000f\u0018AFQB\u0001\u0013JB\u000b6";
      g[2] = int.class;
      i[2] = "java/lang/Integer";
      g[3] = "z\u00048K";
      g[4] = " &m /&U\u0006f/>i(\u001eu(7 @";
      g[5] = "qC+L";
      g[6] = "\u001bWG;XHnwL4I\u0007\u000fyG?M]{";
      g[7] = void.class;
      i[7] = "java/lang/Void";
      g[8] = "uCvsRL\u0000c}|C\u0003amvwGY\u0015";
      g[9] = "=5TejY6:E*\u000bW=1Ap";
      g[10] = "\u000e_}+i\u0003\u0012\rp\u00140yT\u0016p(f\u0016\u0001\u001d7eYB\u001e\u001b0+6\u0017\u0015\\}\u0014";
      g[11] = "f^%`k\fz\f(_:v:\u0000d87\u0006yV32[Ju\u001775*I9\n$_";
      g[12] = "\u001b\u0012I\\\u001ds\u0007@DcI\tGL\b\u0004Ay\u0004\u001a_\u000e-0\u001bL\\\u001a@h\u0015G\u0005c";
      g[13] = "\"%U-\b\u0004>wX\u0012]~~{\u0014uT\u000e=-C\u007f8B1lGxIA}qT\u0012";
      g[14] = "H<W#\\\u001d\u000b)\u0001*0;rmXnY\u001bH'\u001f\u007f^y";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, jU.class.getClassLoader());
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

      String var6 = i[var4];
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
            var12 = b(690977478999532L, 0L);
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

      String var6 = i[var4];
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
            var23 = b(690977478999532L, 0L);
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
            var23 = b(690977478999532L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 216 && var8 != 'R' && var8 != 209 && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 234) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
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
         throw new RuntimeException("a/jU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
