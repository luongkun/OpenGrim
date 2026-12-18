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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.LongConsumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class BV {
   private static final List<Q> s;
   private static final int a;
   private final Po B;
   private @Nullable f J;
   private @Nullable Pe M;
   private final @Nullable cJ[] K;
   private final @Nullable cJ[] k;
   private final long[] l;
   private final long[] A;
   private final B8 N;
   private final Fg T;
   private final oB C;
   private final @Nullable cJ[] L;
   private final long[] w;
   private final OV y;
   private boolean I;
   private @Nullable _2 m;
   private static final long b = odd.QX(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[87];
   private static final String[] g = new String[87];

   public BV(Po var1) {
      this.K = new cJ[a];
      this.k = new cJ[a];
      this.l = new long[a];
      this.A = new long[a];
      this.N = new B8();
      this.T = new Fg(this.N, this::U);
      this.C = new oB(this.N, this.T, this.N);
      this.L = new cJ[a];
      this.w = new long[a];
      this.y = new OV();
      this.B = Objects.requireNonNull(var1, null);
   }

   public BV(Po var1, Pe var2) {
      long var3 = b ^ 17989820690334L;
      this(var1);
      b<"Q">(this, var2, 970043352865263121L, var3);
   }

   public void Y(@Nullable Pe param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BV.b J
      // 03: ldc2_w 23746832190534
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7977497217311831233
      // 0b: lload 2
      // 0c: invokedynamic º (JJ)I bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: aload 1
      // 13: putfield a/BV.M La/Pe;
      // 16: istore 4
      // 18: aload 0
      // 19: aload 1
      // 1a: ifnonnull 2b
      // 1d: aconst_null
      // 1e: goto 46
      // 21: ldc2_w 7977475620665306061
      // 24: lload 2
      // 25: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: new a/f
      // 2e: dup
      // 2f: aload 1
      // 30: ldc2_w 7977367937317698207
      // 33: lload 2
      // 34: invokedynamic Q (Ljava/lang/Object;JJ)La/A1; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: aload 1
      // 3a: ldc2_w 7977692985597108229
      // 3d: lload 2
      // 3e: invokedynamic Q (Ljava/lang/Object;JJ)La/vZ; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: invokespecial a/f.<init> (La/A1;La/vZ;)V
      // 46: putfield a/BV.J La/f;
      // 49: bipush 0
      // 4a: istore 5
      // 4c: iload 5
      // 4e: getstatic a/BV.a I
      // 51: if_icmpge 98
      // 54: aload 0
      // 55: getfield a/BV.K [La/cJ;
      // 58: iload 5
      // 5a: aaload
      // 5b: astore 6
      // 5d: iload 4
      // 5f: ifeq 93
      // 62: aload 6
      // 64: ifnull 90
      // 67: goto 74
      // 6a: ldc2_w 7977475620665306061
      // 6d: lload 2
      // 6e: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 6
      // 76: aload 0
      // 77: getfield a/BV.J La/f;
      // 7a: ldc2_w 7974360798908559633
      // 7d: lload 2
      // 7e: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: goto 90
      // 86: ldc2_w 7977475620665306061
      // 89: lload 2
      // 8a: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: iinc 5 1
      // 93: iload 4
      // 95: ifne 4c
      // 98: return
      // try (11 -> 16): 16 a/Pl
      // try (42 -> 46): 47 a/Pl
      // try (44 -> 57): 58 a/Pl
   }

   public @Nullable f G() {
      return this.J;
   }

   public @Nullable cJ z(Q var1) {
      return this.K[var1.ordinal()];
   }

   public void o(Q var1, @Nullable cJ var2) {
      long var3 = b ^ 109236187810524L;
      int var10000 = b<"º">(-1717151173590968313L, var3);
      this.K[Objects.requireNonNull(var1, null).ordinal()] = var2;
      int var5 = var10000;

      label20: {
         try {
            var7 = var2;
            if (var5 != 0) {
               break label20;
            }

            if (var2 == null) {
               return;
            }
         } catch (Pl var6) {
            throw b<"º">(var6, -1715914278662525609L, var3);
         }

         var7 = var2;
      }

      b<"Q">(var7, this.J, -1715616212468484213L, var3);
   }

   public void J(float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/BV.b J
      // 003: ldc2_w 99346614354690
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 11480052569185
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: ldc2_w -6776425297090424359
      // 014: lload 3
      // 015: invokedynamic º (JJ)I bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: getfield a/BV.m La/_2;
      // 01e: astore 8
      // 020: istore 7
      // 022: aload 8
      // 024: iload 7
      // 026: ifne 03b
      // 029: ifnull 080
      // 02c: goto 039
      // 02f: ldc2_w -6777389615951125367
      // 032: lload 3
      // 033: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: aload 8
      // 03b: aload 0
      // 03c: getfield a/BV.J La/f;
      // 03f: ifnonnull 058
      // 042: new a/xv
      // 045: dup
      // 046: fload 1
      // 047: fload 2
      // 048: invokespecial a/xv.<init> (FF)V
      // 04b: goto 077
      // 04e: ldc2_w -6777389615951125367
      // 051: lload 3
      // 052: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: new a/xv
      // 05b: dup
      // 05c: fload 1
      // 05d: fload 2
      // 05e: aload 0
      // 05f: getfield a/BV.J La/f;
      // 062: ldc2_w -6777235717599159279
      // 065: lload 3
      // 066: invokedynamic Q (Ljava/lang/Object;JJ)La/A1; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w -6779225037740088484
      // 06e: lload 3
      // 06f: invokedynamic Q (Ljava/lang/Object;JJ)J bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: invokespecial a/xv.<init> (FFJ)V
      // 077: ldc2_w -6778414517246456764
      // 07a: lload 3
      // 07b: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: aload 0
      // 081: iload 7
      // 083: ifne 0b4
      // 086: getfield a/BV.J La/f;
      // 089: ifnull 0b3
      // 08c: goto 099
      // 08f: ldc2_w -6777389615951125367
      // 092: lload 3
      // 093: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 0
      // 09a: getfield a/BV.J La/f;
      // 09d: ldc2_w -6776288017593582574
      // 0a0: lload 3
      // 0a1: invokedynamic Q (Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: goto 0b3
      // 0a9: ldc2_w -6777389615951125367
      // 0ac: lload 3
      // 0ad: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: getfield a/BV.M La/Pe;
      // 0b7: astore 9
      // 0b9: iload 7
      // 0bb: ifne 120
      // 0be: aload 9
      // 0c0: ifnull 0e8
      // 0c3: goto 0d0
      // 0c6: ldc2_w -6777389615951125367
      // 0c9: lload 3
      // 0ca: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: aload 9
      // 0d2: ldc2_w -6776615529555498610
      // 0d5: lload 3
      // 0d6: invokedynamic Q (Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: goto 0e8
      // 0de: ldc2_w -6777389615951125367
      // 0e1: lload 3
      // 0e2: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 0
      // 0e9: lload 5
      // 0eb: fload 1
      // 0ec: fload 2
      // 0ed: bipush 3
      // 0ee: anewarray 4
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f6: bipush 2
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0fe: bipush 1
      // 0ff: swap
      // 100: aastore
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 0
      // 108: swap
      // 109: aastore
      // 10a: ldc2_w -6776672320642612492
      // 10d: lload 3
      // 10e: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: aload 0
      // 114: getfield a/BV.C La/oB;
      // 117: ldc2_w -6778182227838397708
      // 11a: lload 3
      // 11b: invokedynamic Q (Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: bipush 0
      // 121: istore 10
      // 123: iload 10
      // 125: getstatic a/BV.a I
      // 128: if_icmpge 1ca
      // 12b: aload 0
      // 12c: iload 7
      // 12e: ifne 1cb
      // 131: getfield a/BV.K [La/cJ;
      // 134: iload 10
      // 136: aaload
      // 137: astore 11
      // 139: iload 7
      // 13b: ifne 1c5
      // 13e: aload 11
      // 140: ifnull 1b5
      // 143: goto 150
      // 146: ldc2_w -6777389615951125367
      // 149: lload 3
      // 14a: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: aload 11
      // 152: ldc2_w -6778504476122349725
      // 155: lload 3
      // 156: invokedynamic Q (Ljava/lang/Object;JJ)Z bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ifeq 1b5
      // 15e: goto 16b
      // 161: ldc2_w -6777389615951125367
      // 164: lload 3
      // 165: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: aload 0
      // 16c: lload 5
      // 16e: fload 1
      // 16f: fload 2
      // 170: bipush 3
      // 171: anewarray 4
      // 174: dup_x1
      // 175: swap
      // 176: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 179: bipush 2
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x1
      // 17d: swap
      // 17e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 181: bipush 1
      // 182: swap
      // 183: aastore
      // 184: dup_x2
      // 185: dup_x2
      // 186: pop
      // 187: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18a: bipush 0
      // 18b: swap
      // 18c: aastore
      // 18d: ldc2_w -6776672320642612492
      // 190: lload 3
      // 191: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: iload 7
      // 198: aload 0
      // 199: getfield a/BV.C La/oB;
      // 19c: ldc2_w -6778182227838397708
      // 19f: lload 3
      // 1a0: invokedynamic Q (Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: ifeq 1ca
      // 1a8: goto 1b5
      // 1ab: ldc2_w -6777389615951125367
      // 1ae: lload 3
      // 1af: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: iinc 10 1
      // 1b8: goto 1c5
      // 1bb: ldc2_w -6777389615951125367
      // 1be: lload 3
      // 1bf: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: iload 7
      // 1c7: ifeq 123
      // 1ca: aload 0
      // 1cb: getfield a/BV.N La/B8;
      // 1ce: bipush 0
      // 1cf: anewarray 4
      // 1d2: ldc2_w -6779118409252358354
      // 1d5: lload 3
      // 1d6: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)La/OB; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: astore 10
      // 1dd: aload 10
      // 1df: ifnull 207
      // 1e2: aload 0
      // 1e3: getfield a/BV.C La/oB;
      // 1e6: aload 10
      // 1e8: ldc2_w -6779270627842438199
      // 1eb: lload 3
      // 1ec: invokedynamic Q (Ljava/lang/Object;JJ)La/CJ2; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w -6779334002011340169
      // 1f4: lload 3
      // 1f5: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: goto 207
      // 1fd: ldc2_w -6777389615951125367
      // 200: lload 3
      // 201: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: return
      // try (17 -> 21): 22 a/Pl
      // try (27 -> 36): 36 a/Pl
      // try (56 -> 61): 62 a/Pl
      // try (59 -> 71): 72 a/Pl
      // try (79 -> 83): 84 a/Pl
      // try (81 -> 92): 93 a/Pl
      // try (142 -> 146): 147 a/Pl
      // try (144 -> 156): 157 a/Pl
      // try (151 -> 196): 197 a/Pl
      // try (161 -> 202): 203 a/Pl
      // try (217 -> 228): 229 a/Pl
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
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 3
      // 020: pop
      // 021: getstatic a/BV.b J
      // 024: lload 4
      // 026: lxor
      // 027: lstore 4
      // 029: lload 4
      // 02b: dup2
      // 02c: ldc2_w 121941383262951
      // 02f: lxor
      // 030: lstore 6
      // 032: dup2
      // 033: ldc2_w 406099155216
      // 036: lxor
      // 037: lstore 8
      // 039: dup2
      // 03a: ldc2_w 42804452201919
      // 03d: lxor
      // 03e: lstore 10
      // 040: dup2
      // 041: ldc2_w 131325378081876
      // 044: lxor
      // 045: lstore 12
      // 047: dup2
      // 048: ldc2_w 130430822507361
      // 04b: lxor
      // 04c: lstore 14
      // 04e: dup2
      // 04f: ldc2_w 133570329398894
      // 052: lxor
      // 053: lstore 16
      // 055: dup2
      // 056: ldc2_w 365780917211
      // 059: lxor
      // 05a: lstore 18
      // 05c: dup2
      // 05d: ldc2_w 55131832118804
      // 060: lxor
      // 061: lstore 20
      // 063: dup2
      // 064: ldc2_w 106167571905011
      // 067: lxor
      // 068: lstore 22
      // 06a: pop2
      // 06b: ldc2_w 1689582041746935046
      // 06e: lload 4
      // 070: invokedynamic º (JJ)I bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: bipush 0
      // 076: istore 25
      // 078: istore 24
      // 07a: bipush 0
      // 07b: istore 26
      // 07d: bipush 0
      // 07e: istore 27
      // 080: iload 27
      // 082: getstatic a/BV.a I
      // 085: if_icmpge 1d3
      // 088: aload 0
      // 089: getfield a/BV.K [La/cJ;
      // 08c: iload 27
      // 08e: aaload
      // 08f: astore 28
      // 091: aload 28
      // 093: lload 4
      // 095: lconst_0
      // 096: lcmp
      // 097: iflt 0de
      // 09a: iload 24
      // 09c: ifeq 0de
      // 09f: ifnull 0dc
      // 0a2: goto 0b0
      // 0a5: ldc2_w 1689682563920384522
      // 0a8: lload 4
      // 0aa: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 28
      // 0b2: aload 0
      // 0b3: getfield a/BV.B La/Po;
      // 0b6: ldc2_w 1689959853956855863
      // 0b9: lload 4
      // 0bb: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: aload 28
      // 0c2: fload 3
      // 0c3: fload 2
      // 0c4: ldc2_w 1688472974490334479
      // 0c7: lload 4
      // 0c9: invokedynamic Q (Ljava/lang/Object;FFJJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: goto 0dc
      // 0d1: ldc2_w 1689682563920384522
      // 0d4: lload 4
      // 0d6: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 28
      // 0de: iload 24
      // 0e0: lconst_1
      // 0e1: lload 4
      // 0e3: lcmp
      // 0e4: ifgt 114
      // 0e7: ifeq 112
      // 0ea: aload 0
      // 0eb: getfield a/BV.k [La/cJ;
      // 0ee: iload 27
      // 0f0: aaload
      // 0f1: if_acmpne 167
      // 0f4: goto 102
      // 0f7: ldc2_w 1689682563920384522
      // 0fa: lload 4
      // 0fc: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 28
      // 104: goto 112
      // 107: ldc2_w 1689682563920384522
      // 10a: lload 4
      // 10c: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: iload 24
      // 114: ifeq 188
      // 117: ifnull 178
      // 11a: goto 128
      // 11d: ldc2_w 1689682563920384522
      // 120: lload 4
      // 122: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 28
      // 12a: lconst_0
      // 12b: lload 4
      // 12d: lcmp
      // 12e: ifgt 188
      // 131: iload 24
      // 133: ifeq 188
      // 136: goto 144
      // 139: ldc2_w 1689682563920384522
      // 13c: lload 4
      // 13e: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: ldc2_w 1686980443309081054
      // 147: lload 4
      // 149: invokedynamic Q (Ljava/lang/Object;JJ)J bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 0
      // 14f: getfield a/BV.A [J
      // 152: iload 27
      // 154: laload
      // 155: lcmp
      // 156: ifeq 178
      // 159: goto 167
      // 15c: ldc2_w 1689682563920384522
      // 15f: lload 4
      // 161: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: bipush 1
      // 168: ldc2_w 4761981821937044270
      // 16b: lload 4
      // 16d: lcmp
      // 16e: ifle 1d0
      // 171: istore 25
      // 173: iload 24
      // 175: ifne 1cb
      // 178: aload 28
      // 17a: goto 188
      // 17d: ldc2_w 1689682563920384522
      // 180: lload 4
      // 182: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: iload 24
      // 18a: ifeq 1a0
      // 18d: ifnull 1cb
      // 190: goto 19e
      // 193: ldc2_w 1689682563920384522
      // 196: lload 4
      // 198: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: aload 28
      // 1a0: ldc2_w 1689049375483879337
      // 1a3: lload 4
      // 1a5: invokedynamic Q (Ljava/lang/Object;JJ)J bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: aload 0
      // 1ab: getfield a/BV.l [J
      // 1ae: iload 27
      // 1b0: laload
      // 1b1: lcmp
      // 1b2: iload 24
      // 1b4: ifeq 1c9
      // 1b7: ifeq 1cb
      // 1ba: goto 1c8
      // 1bd: ldc2_w 1689682563920384522
      // 1c0: lload 4
      // 1c2: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: athrow
      // 1c8: bipush 1
      // 1c9: istore 26
      // 1cb: iinc 27 1
      // 1ce: iload 24
      // 1d0: ifne 080
      // 1d3: iload 25
      // 1d5: dup
      // 1d6: istore 29
      // 1d8: iload 24
      // 1da: ifeq 22a
      // 1dd: ifne 20d
      // 1e0: goto 1ee
      // 1e3: ldc2_w 1689682563920384522
      // 1e6: lload 4
      // 1e8: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: iload 29
      // 1f0: sipush 14426
      // 1f3: ldc2_w 2212762090118945952
      // 1f6: lload 4
      // 1f8: lxor
      // 1f9: invokedynamic a (IJ)I bsm=a/BV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: ixor
      // 1ff: istore 30
      // 201: iload 24
      // 203: lconst_1
      // 204: lload 4
      // 206: lcmp
      // 207: ifgt 5ce
      // 20a: ifne 5ba
      // 20d: iload 29
      // 20f: bipush 1
      // 210: ldc2_w 5467823561980355834
      // 213: lload 4
      // 215: lxor
      // 216: invokedynamic a (IJ)I bsm=a/BV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ixor
      // 21c: goto 22a
      // 21f: ldc2_w 1689682563920384522
      // 222: lload 4
      // 224: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: athrow
      // 22a: istore 30
      // 22c: iload 24
      // 22e: lload 4
      // 230: lconst_0
      // 231: lcmp
      // 232: iflt 5ce
      // 235: ifne 5ba
      // 238: iload 26
      // 23a: iload 24
      // 23c: ifeq 381
      // 23f: lconst_1
      // 240: lload 4
      // 242: lcmp
      // 243: ifge 3b4
      // 246: goto 254
      // 249: ldc2_w 1689682563920384522
      // 24c: lload 4
      // 24e: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: athrow
      // 254: ifeq 367
      // 257: goto 265
      // 25a: ldc2_w 1689682563920384522
      // 25d: lload 4
      // 25f: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: athrow
      // 265: aload 0
      // 266: getfield a/BV.N La/B8;
      // 269: lload 8
      // 26b: bipush 1
      // 26c: anewarray 4
      // 26f: dup_x2
      // 270: dup_x2
      // 271: pop
      // 272: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 275: bipush 0
      // 276: swap
      // 277: aastore
      // 278: ldc2_w 1688107381058800408
      // 27b: lload 4
      // 27d: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: iload 24
      // 284: ifeq 2a7
      // 287: goto 295
      // 28a: ldc2_w 1689682563920384522
      // 28d: lload 4
      // 28f: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: athrow
      // 295: ifne 2aa
      // 298: goto 2a6
      // 29b: ldc2_w 1689682563920384522
      // 29e: lload 4
      // 2a0: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: athrow
      // 2a6: bipush 1
      // 2a7: goto 2ab
      // 2aa: bipush 0
      // 2ab: istore 25
      // 2ad: iload 24
      // 2af: lload 4
      // 2b1: lconst_0
      // 2b2: lcmp
      // 2b3: iflt 2fc
      // 2b6: ifeq 2fa
      // 2b9: iload 25
      // 2bb: lload 4
      // 2bd: lconst_1
      // 2be: lcmp
      // 2bf: iflt 2f8
      // 2c2: dup
      // 2c3: istore 29
      // 2c5: ifne 2e7
      // 2c8: iload 29
      // 2ca: sipush 6984
      // 2cd: ldc2_w 3591442376563638198
      // 2d0: lload 4
      // 2d2: lconst_1
      // 2d3: lload 4
      // 2d5: lcmp
      // 2d6: ifgt 5c7
      // 2d9: lxor
      // 2da: invokedynamic a (IJ)I bsm=a/BV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: ixor
      // 2e0: istore 30
      // 2e2: iload 24
      // 2e4: ifne 5ba
      // 2e7: iload 29
      // 2e9: sipush 12272
      // 2ec: ldc2_w 2517183197797124873
      // 2ef: lload 4
      // 2f1: lxor
      // 2f2: invokedynamic a (IJ)I bsm=a/BV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: ixor
      // 2f8: istore 30
      // 2fa: iload 24
      // 2fc: lconst_0
      // 2fd: lload 4
      // 2ff: lcmp
      // 300: ifgt 5ce
      // 303: ifne 5ba
      // 306: bipush 0
      // 307: istore 27
      // 309: iload 27
      // 30b: getstatic a/BV.a I
      // 30e: if_icmpge 367
      // 311: aload 0
      // 312: getfield a/BV.K [La/cJ;
      // 315: iload 27
      // 317: aaload
      // 318: iload 24
      // 31a: ifeq 479
      // 31d: astore 28
      // 31f: iload 24
      // 321: lload 4
      // 323: lconst_0
      // 324: lcmp
      // 325: ifle 364
      // 328: ifeq 362
      // 32b: aload 28
      // 32d: ifnull 35f
      // 330: goto 33e
      // 333: ldc2_w 1689682563920384522
      // 336: lload 4
      // 338: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: athrow
      // 33e: aload 0
      // 33f: getfield a/BV.l [J
      // 342: iload 27
      // 344: aload 28
      // 346: ldc2_w 1689049375483879337
      // 349: lload 4
      // 34b: invokedynamic Q (Ljava/lang/Object;JJ)J bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 350: lastore
      // 351: goto 35f
      // 354: ldc2_w 1689682563920384522
      // 357: lload 4
      // 359: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: athrow
      // 35f: iinc 27 1
      // 362: iload 24
      // 364: ifne 309
      // 367: ldc2_w -8376586963957365685
      // 36a: lload 4
      // 36c: lcmp
      // 36d: ifge 46a
      // 370: iload 25
      // 372: iload 24
      // 374: ifeq 3c2
      // 377: dup
      // 378: lconst_0
      // 379: lload 4
      // 37b: lcmp
      // 37c: ifgt 5cd
      // 37f: istore 29
      // 381: ifeq 3a3
      // 384: iload 29
      // 386: sipush 1484
      // 389: ldc2_w 8298596056907358516
      // 38c: lload 4
      // 38e: lxor
      // 38f: invokedynamic a (IJ)I bsm=a/BV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: ixor
      // 395: lconst_0
      // 396: lload 4
      // 398: lcmp
      // 399: ifgt 5ce
      // 39c: istore 30
      // 39e: iload 24
      // 3a0: ifne 5ba
      // 3a3: iload 29
      // 3a5: sipush 16319
      // 3a8: ldc2_w 294456444059949891
      // 3ab: lload 4
      // 3ad: lxor
      // 3ae: invokedynamic a (IJ)I bsm=a/BV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: ixor
      // 3b4: goto 3c2
      // 3b7: ldc2_w 1689682563920384522
      // 3ba: lload 4
      // 3bc: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: athrow
      // 3c2: istore 30
      // 3c4: iload 24
      // 3c6: ldc2_w 5077209047981088741
      // 3c9: lload 4
      // 3cb: lcmp
      // 3cc: ifle 5ce
      // 3cf: ifne 5ba
      // 3d2: aload 0
      // 3d3: getfield a/BV.N La/B8;
      // 3d6: lload 6
      // 3d8: bipush 1
      // 3d9: anewarray 4
      // 3dc: dup_x2
      // 3dd: dup_x2
      // 3de: pop
      // 3df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e2: bipush 0
      // 3e3: swap
      // 3e4: aastore
      // 3e5: ldc2_w 1686855276579797107
      // 3e8: lload 4
      // 3ea: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: aload 0
      // 3f0: getfield a/BV.N La/B8;
      // 3f3: lload 16
      // 3f5: fload 3
      // 3f6: fload 2
      // 3f7: bipush 3
      // 3f8: anewarray 4
      // 3fb: dup_x1
      // 3fc: swap
      // 3fd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 400: bipush 2
      // 401: swap
      // 402: aastore
      // 403: dup_x1
      // 404: swap
      // 405: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 408: bipush 1
      // 409: swap
      // 40a: aastore
      // 40b: dup_x2
      // 40c: dup_x2
      // 40d: pop
      // 40e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 411: bipush 0
      // 412: swap
      // 413: aastore
      // 414: ldc2_w 1687805505590358014
      // 417: lload 4
      // 419: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41e: aload 0
      // 41f: getfield a/BV.N La/B8;
      // 422: aload 0
      // 423: getfield a/BV.C La/oB;
      // 426: ldc2_w 1688748475576985748
      // 429: lload 4
      // 42b: invokedynamic Q (Ljava/lang/Object;JJ)F bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: aload 0
      // 431: getfield a/BV.C La/oB;
      // 434: ldc2_w 1689346599184286446
      // 437: lload 4
      // 439: invokedynamic Q (Ljava/lang/Object;JJ)F bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: lload 10
      // 440: bipush 3
      // 441: anewarray 4
      // 444: dup_x2
      // 445: dup_x2
      // 446: pop
      // 447: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 44a: bipush 2
      // 44b: swap
      // 44c: aastore
      // 44d: dup_x1
      // 44e: swap
      // 44f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 452: bipush 1
      // 453: swap
      // 454: aastore
      // 455: dup_x1
      // 456: swap
      // 457: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 45a: bipush 0
      // 45b: swap
      // 45c: aastore
      // 45d: ldc2_w 1688703956725636123
      // 460: lload 4
      // 462: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 467: bipush 0
      // 468: istore 27
      // 46a: iload 27
      // 46c: getstatic a/BV.a I
      // 46f: if_icmpge 58a
      // 472: aload 0
      // 473: getfield a/BV.K [La/cJ;
      // 476: iload 27
      // 478: aaload
      // 479: astore 28
      // 47b: iload 24
      // 47d: ldc2_w -5925182790018349775
      // 480: lload 4
      // 482: lcmp
      // 483: ifgt 587
      // 486: aload 0
      // 487: getfield a/BV.k [La/cJ;
      // 48a: iload 27
      // 48c: aload 28
      // 48e: aastore
      // 48f: ifeq 585
      // 492: aload 0
      // 493: getfield a/BV.N La/B8;
      // 496: iload 24
      // 498: ifeq 595
      // 49b: goto 4a9
      // 49e: ldc2_w 1689682563920384522
      // 4a1: lload 4
      // 4a3: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a8: athrow
      // 4a9: getstatic a/BV.s Ljava/util/List;
      // 4ac: iload 27
      // 4ae: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 4b3: lload 20
      // 4b5: dup2_x1
      // 4b6: pop2
      // 4b7: checkcast a/Q
      // 4ba: bipush 2
      // 4bb: anewarray 4
      // 4be: dup_x1
      // 4bf: swap
      // 4c0: bipush 1
      // 4c1: swap
      // 4c2: aastore
      // 4c3: dup_x2
      // 4c4: dup_x2
      // 4c5: pop
      // 4c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c9: bipush 0
      // 4ca: swap
      // 4cb: aastore
      // 4cc: ldc2_w 1688637178422060459
      // 4cf: lload 4
      // 4d1: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d6: aload 0
      // 4d7: getfield a/BV.N La/B8;
      // 4da: lload 22
      // 4dc: bipush 1
      // 4dd: anewarray 4
      // 4e0: dup_x2
      // 4e1: dup_x2
      // 4e2: pop
      // 4e3: lconst_1
      // 4e4: lload 4
      // 4e6: lcmp
      // 4e7: ifgt 572
      // 4ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4ed: bipush 0
      // 4ee: swap
      // 4ef: aastore
      // 4f0: ldc2_w 1688005238709330273
      // 4f3: lload 4
      // 4f5: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fa: aload 28
      // 4fc: ifnull 565
      // 4ff: goto 50d
      // 502: ldc2_w 1689682563920384522
      // 505: lload 4
      // 507: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50c: athrow
      // 50d: aload 0
      // 50e: getfield a/BV.N La/B8;
      // 511: lload 18
      // 513: aload 28
      // 515: bipush 2
      // 516: anewarray 4
      // 519: dup_x1
      // 51a: swap
      // 51b: bipush 1
      // 51c: swap
      // 51d: aastore
      // 51e: dup_x2
      // 51f: dup_x2
      // 520: pop
      // 521: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 524: bipush 0
      // 525: swap
      // 526: aastore
      // 527: ldc2_w 1688840288894550806
      // 52a: lload 4
      // 52c: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 531: aload 0
      // 532: getfield a/BV.l [J
      // 535: iload 27
      // 537: aload 28
      // 539: ldc2_w 1689049375483879337
      // 53c: lload 4
      // 53e: invokedynamic Q (Ljava/lang/Object;JJ)J bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 543: lastore
      // 544: aload 0
      // 545: getfield a/BV.A [J
      // 548: iload 27
      // 54a: aload 28
      // 54c: ldc2_w 1686980443309081054
      // 54f: lload 4
      // 551: invokedynamic Q (Ljava/lang/Object;JJ)J bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 556: lastore
      // 557: goto 565
      // 55a: ldc2_w 1689682563920384522
      // 55d: lload 4
      // 55f: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 564: athrow
      // 565: aload 0
      // 566: getfield a/BV.N La/B8;
      // 569: lload 14
      // 56b: bipush 1
      // 56c: anewarray 4
      // 56f: dup_x2
      // 570: dup_x2
      // 571: pop
      // 572: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 575: bipush 0
      // 576: swap
      // 577: aastore
      // 578: ldc2_w 1688360360082573545
      // 57b: lload 4
      // 57d: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 582: iinc 27 1
      // 585: iload 24
      // 587: ifne 46a
      // 58a: lload 4
      // 58c: lconst_1
      // 58d: lcmp
      // 58e: iflt 5b9
      // 591: aload 0
      // 592: getfield a/BV.N La/B8;
      // 595: aload 0
      // 596: getfield a/BV.B La/Po;
      // 599: lload 12
      // 59b: dup2_x1
      // 59c: pop2
      // 59d: bipush 2
      // 59e: anewarray 4
      // 5a1: dup_x1
      // 5a2: swap
      // 5a3: bipush 1
      // 5a4: swap
      // 5a5: aastore
      // 5a6: dup_x2
      // 5a7: dup_x2
      // 5a8: pop
      // 5a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ac: bipush 0
      // 5ad: swap
      // 5ae: aastore
      // 5af: ldc2_w 1691090151874946729
      // 5b2: lload 4
      // 5b4: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b9: return
      // 5ba: iload 30
      // 5bc: iload 29
      // 5be: ixor
      // 5bf: sipush 14426
      // 5c2: ldc2_w 2212762090118945952
      // 5c5: lload 4
      // 5c7: lxor
      // 5c8: invokedynamic a (IJ)I bsm=a/BV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cd: ixor
      // 5ce: tableswitch 38 0 5 -918 -21 -508 -712 -615 -615
      // 5f4: aconst_null
      // 5f5: athrow
      // try (80 -> 88): 89 a/Pl
      // try (87 -> 105): 106 a/Pl
      // try (111 -> 122): 123 a/Pl
      // try (117 -> 128): 129 a/Pl
      // try (133 -> 136): 137 a/Pl
      // try (135 -> 148): 149 a/Pl
      // try (141 -> 162): 163 a/Pl
      // try (173 -> 176): 177 a/Pl
      // try (181 -> 184): 185 a/Pl
      // try (190 -> 201): 202 a/Pl
      // try (214 -> 217): 218 a/Pl
      // try (230 -> 243): 244 a/Pl
      // try (249 -> 258): 263 a/Pl
      // try (255 -> 268): 269 a/Pl
      // try (267 -> 290): 291 a/Pl
      // try (273 -> 296): 297 a/Pl
      // try (359 -> 367): 368 a/Pl
      // try (365 -> 380): 381 a/Pl
      // try (414 -> 423): 424 a/Pl
      // try (526 -> 541): 542 a/Pl
      // try (537 -> 591): 592 a/Pl
      // try (546 -> 633): 634 a/Pl
   }

   public B8 Q() {
      return this.N;
   }

   public oB B() {
      return this.C;
   }

   public Fg m() {
      return this.T;
   }

   public OV U() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/BV.b J
      // 003: ldc2_w 75268719785592
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 140729630217100
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 116222701450242
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w 1480438118325194495
      // 01a: lload 1
      // 01b: invokedynamic º (JJ)I bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: istore 7
      // 022: aload 0
      // 023: getfield a/BV.I Z
      // 026: iload 7
      // 028: ifeq 03c
      // 02b: ifne 03f
      // 02e: goto 03b
      // 031: ldc2_w 1480556330378416627
      // 034: lload 1
      // 035: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: bipush 1
      // 03c: goto 040
      // 03f: bipush 0
      // 040: istore 8
      // 042: bipush 0
      // 043: istore 9
      // 045: iload 9
      // 047: getstatic a/BV.a I
      // 04a: if_icmpge 0f8
      // 04d: iload 8
      // 04f: iload 7
      // 051: ifeq 0fa
      // 054: iload 7
      // 056: ifeq 0fa
      // 059: goto 066
      // 05c: ldc2_w 1480556330378416627
      // 05f: lload 1
      // 060: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: ifne 0f8
      // 069: goto 076
      // 06c: ldc2_w 1480556330378416627
      // 06f: lload 1
      // 070: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 0
      // 077: getfield a/BV.K [La/cJ;
      // 07a: iload 9
      // 07c: aaload
      // 07d: astore 10
      // 07f: aload 10
      // 081: iload 7
      // 083: ifeq 0ac
      // 086: aload 0
      // 087: getfield a/BV.L [La/cJ;
      // 08a: iload 9
      // 08c: aaload
      // 08d: if_acmpne 0e9
      // 090: goto 09d
      // 093: ldc2_w 1480556330378416627
      // 096: lload 1
      // 097: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 10
      // 09f: goto 0ac
      // 0a2: ldc2_w 1480556330378416627
      // 0a5: lload 1
      // 0a6: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: iload 7
      // 0ae: ifeq 0c3
      // 0b1: ifnull 0ed
      // 0b4: goto 0c1
      // 0b7: ldc2_w 1480556330378416627
      // 0ba: lload 1
      // 0bb: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 10
      // 0c3: ldc2_w 1480353168090918856
      // 0c6: lload 1
      // 0c7: invokedynamic Q (Ljava/lang/Object;JJ)J bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 0
      // 0cd: getfield a/BV.w [J
      // 0d0: iload 9
      // 0d2: laload
      // 0d3: lcmp
      // 0d4: iload 7
      // 0d6: ifeq 0ea
      // 0d9: ifeq 0ed
      // 0dc: goto 0e9
      // 0df: ldc2_w 1480556330378416627
      // 0e2: lload 1
      // 0e3: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: bipush 1
      // 0ea: goto 0ee
      // 0ed: bipush 0
      // 0ee: istore 8
      // 0f0: iload 7
      // 0f2: iinc 9 1
      // 0f5: ifne 045
      // 0f8: iload 8
      // 0fa: iload 7
      // 0fc: ifeq 139
      // 0ff: ifeq 1cb
      // 102: goto 10f
      // 105: ldc2_w 1480556330378416627
      // 108: lload 1
      // 109: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: aload 0
      // 110: getfield a/BV.y La/OV;
      // 113: lload 5
      // 115: bipush 1
      // 116: anewarray 4
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11f: bipush 0
      // 120: swap
      // 121: aastore
      // 122: ldc2_w 1482962228001085822
      // 125: lload 1
      // 126: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: bipush 0
      // 12c: goto 139
      // 12f: ldc2_w 1480556330378416627
      // 132: lload 1
      // 133: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: istore 9
      // 13b: iload 9
      // 13d: getstatic a/BV.a I
      // 140: if_icmpge 1ba
      // 143: aload 0
      // 144: iload 7
      // 146: ifeq 1bb
      // 149: getfield a/BV.K [La/cJ;
      // 14c: iload 9
      // 14e: aaload
      // 14f: astore 10
      // 151: iload 7
      // 153: ifeq 1b5
      // 156: aload 0
      // 157: getfield a/BV.L [La/cJ;
      // 15a: iload 9
      // 15c: aload 10
      // 15e: aastore
      // 15f: aload 10
      // 161: ifnull 1b2
      // 164: goto 171
      // 167: ldc2_w 1480556330378416627
      // 16a: lload 1
      // 16b: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aload 0
      // 172: getfield a/BV.y La/OV;
      // 175: aload 10
      // 177: lload 3
      // 178: bipush 2
      // 179: anewarray 4
      // 17c: dup_x2
      // 17d: dup_x2
      // 17e: pop
      // 17f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 182: bipush 1
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: bipush 0
      // 188: swap
      // 189: aastore
      // 18a: ldc2_w 1479795112677619545
      // 18d: lload 1
      // 18e: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: aload 0
      // 194: getfield a/BV.w [J
      // 197: iload 9
      // 199: aload 10
      // 19b: ldc2_w 1480353168090918856
      // 19e: lload 1
      // 19f: invokedynamic Q (Ljava/lang/Object;JJ)J bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: lastore
      // 1a5: goto 1b2
      // 1a8: ldc2_w 1480556330378416627
      // 1ab: lload 1
      // 1ac: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: iinc 9 1
      // 1b5: iload 7
      // 1b7: ifne 13b
      // 1ba: aload 0
      // 1bb: sipush 28846
      // 1be: ldc2_w 1208413732393408424
      // 1c1: lload 1
      // 1c2: lxor
      // 1c3: invokedynamic a (IJ)I bsm=a/BV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: putfield a/BV.I Z
      // 1cb: aload 0
      // 1cc: getfield a/BV.y La/OV;
      // 1cf: areturn
      // try (18 -> 23): 24 a/Pl
      // try (37 -> 42): 43 a/Pl
      // try (40 -> 48): 49 a/Pl
      // try (58 -> 66): 67 a/Pl
      // try (61 -> 72): 73 a/Pl
      // try (77 -> 80): 81 a/Pl
      // try (86 -> 97): 98 a/Pl
      // try (110 -> 113): 114 a/Pl
      // try (112 -> 134): 135 a/Pl
      // try (150 -> 159): 160 a/Pl
      // try (152 -> 193): 194 a/Pl
   }

   public void N(@Nullable _2 var1) {
      long var2 = b ^ 57770344332377L;
      this.m = var1;
      b<"Q">(this.C, var1, 2209122876599940760L, var2);
   }

   public void Y(_2 var1) {
      long var2 = b ^ 90802561398965L;
      b<"Q">(this, var1, (LongConsumer)var0 -> {}, -7324922838350198215L, var2);
   }

   public void C(_2 param1, LongConsumer param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BV.b J
      // 03: ldc2_w 113171866874292
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 5999764126777254767
      // 0b: lload 3
      // 0c: invokedynamic º (JJ)I bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: ldc2_w 5999422351165717194
      // 15: lload 3
      // 16: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 20: astore 6
      // 22: istore 5
      // 24: aload 6
      // 26: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2b: ifeq df
      // 2e: aload 6
      // 30: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 35: checkcast a/H2
      // 38: astore 7
      // 3a: aload 7
      // 3c: iload 5
      // 3e: ifne cd
      // 41: instanceof a/xv
      // 44: ifeq be
      // 47: goto 54
      // 4a: ldc2_w 6001007721586562623
      // 4d: lload 3
      // 4e: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 7
      // 56: checkcast a/xv
      // 59: astore 8
      // 5b: iload 5
      // 5d: ifne b9
      // 60: aload 8
      // 62: ldc2_w 6000070371283178568
      // 65: lload 3
      // 66: invokedynamic Q (Ljava/lang/Object;JJ)Z bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: ifeq 99
      // 6e: goto 7b
      // 71: ldc2_w 6001007721586562623
      // 74: lload 3
      // 75: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 2
      // 7c: aload 8
      // 7e: ldc2_w 6006886829519685435
      // 81: lload 3
      // 82: invokedynamic Q (Ljava/lang/Object;JJ)J bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: invokeinterface java/util/function/LongConsumer.accept (J)V 3
      // 8c: goto 99
      // 8f: ldc2_w 6001007721586562623
      // 92: lload 3
      // 93: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: aload 0
      // 9a: aload 8
      // 9c: ldc2_w 6000662473758630253
      // 9f: lload 3
      // a0: invokedynamic Q (Ljava/lang/Object;JJ)F bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: aload 8
      // a7: ldc2_w 6000565722703247465
      // aa: lload 3
      // ab: invokedynamic Q (Ljava/lang/Object;JJ)F bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: ldc2_w 6000429250310375207
      // b3: lload 3
      // b4: invokedynamic Q (Ljava/lang/Object;FFJJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: iload 5
      // bb: ifeq da
      // be: aload 7
      // c0: goto cd
      // c3: ldc2_w 6001007721586562623
      // c6: lload 3
      // c7: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: athrow
      // cd: aload 0
      // ce: getfield a/BV.C La/oB;
      // d1: ldc2_w 6006418719454580579
      // d4: lload 3
      // d5: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: iload 5
      // dc: ifeq 24
      // df: return
      // try (21 -> 26): 27 a/Pl
      // try (34 -> 41): 42 a/Pl
      // try (36 -> 52): 53 a/Pl
      // try (69 -> 72): 73 a/Pl
   }

   public void x(KN var1) {
      long var2 = b ^ 113518429137816L;
      long var4 = var2 ^ 88323985175803L;
      b<"Q">(this.N, new Object[]{var1, var4}, -3933330468095107134L, var2);
   }

   static {
      long var11 = b ^ 52650632210938L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = "\u008fanQ\u0014¸3â¶³&ÝåE`Ö\u0092ÀíZ\u0082Ö\u001au\u000bq\u0015!QºáXï¹0¤d¿¼Ú";
      int var5 = "\u008fanQ\u0014¸3â¶³&ÝåE`Ö\u0092ÀíZ\u0082Ö\u001au\u000bq\u0015!QºáXï¹0¤d¿¼Ú".length();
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
                     c = var6;
                     d = new ConcurrentHashMap();
                     s = List.of(b<"º">(-3815291899123776860L, var11));
                     a = s.size();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "®É\u0082o\u008f7í»\u0097@E\u008a7å)Û";
                  var5 = "®É\u0082o\u008f7í»\u0097@E\u008a7å)Û".length();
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

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13209;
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
         throw new RuntimeException("a/BV", var15);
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
         throw new RuntimeException("a/BV" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 5;
         case 1 -> 15;
         case 2 -> 32;
         case 3 -> 40;
         case 4 -> 61;
         case 5 -> 19;
         case 6 -> 49;
         case 7 -> 45;
         case 8 -> 46;
         case 9 -> 17;
         case 10 -> 54;
         case 11 -> 39;
         case 12 -> 50;
         case 13 -> 27;
         case 14 -> 48;
         case 15 -> 29;
         case 16 -> 24;
         case 17 -> 1;
         case 18 -> 4;
         case 19 -> 47;
         case 20 -> 20;
         case 21 -> 37;
         case 22 -> 3;
         case 23 -> 57;
         case 24 -> 28;
         case 25 -> 13;
         case 26 -> 14;
         case 27 -> 33;
         case 28 -> 42;
         case 29 -> 53;
         case 30 -> 55;
         case 31 -> 60;
         case 32 -> 18;
         case 33 -> 36;
         case 34 -> 41;
         case 35 -> 30;
         case 36 -> 16;
         case 37 -> 38;
         case 38 -> 25;
         case 39 -> 59;
         case 40 -> 6;
         case 41 -> 63;
         case 42 -> 8;
         case 43 -> 58;
         case 44 -> 56;
         case 45 -> 31;
         case 46 -> 44;
         case 47 -> 62;
         case 48 -> 11;
         case 49 -> 7;
         case 50 -> 21;
         case 51 -> 12;
         case 52 -> 43;
         case 53 -> 26;
         case 54 -> 2;
         case 55 -> 0;
         case 56 -> 51;
         case 57 -> 10;
         case 58 -> 35;
         case 59 -> 34;
         case 60 -> 9;
         case 61 -> 22;
         case 62 -> 23;
         default -> 52;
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
      f[0] = "Wal\u001c";
      f[1] = "pZ\u0006\u0012=";
      f[2] = void.class;
      g[2] = "java/lang/Void";
      f[3] = "\u0016Z(}";
      f[4] = "\u001au\f9";
      f[5] = "9Rg\b";
      f[6] = long.class;
      g[6] = "java/lang/Long";
      f[7] = "}\u007fB+";
      f[8] = ":q\\V";
      f[9] = "\u000fp5t<\u001bzP>{-T\u001b^5p)\u000eo";
      f[10] = "\u001bj~";
      f[11] = "J0pC";
      f[12] = boolean.class;
      g[12] = "java/lang/Boolean";
      f[13] = "V3LJCX#\u0013GER\u0017B\u001dLNVM6";
      f[14] = "\u0010Lk\u0003";
      f[15] = "ny\u000fT";
      f[16] = "E60)";
      f[17] = "\u000e:\u000eC";
      f[18] = int.class;
      g[18] = "java/lang/Integer";
      f[19] = "InBVks<NIYz<]@BR~f)";
      f[20] = "O5=";
      f[21] = "!\b\u0004SYF";
      f[22] = "bEO<";
      f[23] = "[\u001d\u0007]";
      f[24] = "\u0018\\p4\u007fMm|{;n\u0002\frp0jXx";
      f[25] = float.class;
      g[25] = "java/lang/Float";
      f[26] = "\\z\u0013=D\u001f)Z\u00182UPHT\u00139Q\n<";
      f[27] = "\"T ImQWt+F|\u001e6z MxDB";
      f[28] = "\r>\u0012{\b\u0015x\u001e\u0019t\u0019Z\u0019\u0010\u0012\u007f\u001d\u0000m";
      f[29] = "\u0018GVWn~mg]X\u007f1\fiVS{kx";
      f[30] = "sl7sF\r\u0006L<|WBgB7wS\u0018\u0013";
      f[31] = "f\u0004e3#6\u0013$n<2yr*e76#\u0006";
      f[32] = "^Q^ZA5+qUUPzJ\u007f^^T >";
      f[33] = "3\u0019\u007f\u0016=\u0000F9t\u0019,O'7\u007f\u0012(\u0015S";
      f[34] = "Ej&w";
      f[35] = ")b\u0011m\u0002~7j\u000b\"`b0w";
      f[36] = "f^\\C+SxVF\fcSb\\^KjH\"sELbecQYWhC~";
      f[37] = "3`H\u000f\u0001\"F@C\u0000\u0010m'NH\u000b\u00147S";
      f[38] = "\r\"p\fe\u0015x\u0002{\u0003tZ\u0019\fp\bp\u0000m";
      f[39] = ")\f6.NH\"\u0003'a/F)\b#;";
      f[40] = "jQ=\u0001\u007fv+L8A\u0005ZU\u0013k\u001c\u007f{7VkG9\u0015";
      f[41] = "t4_|d\u0006/=Ee\r5N9\u0013xbXr*Mm5dtk\u001edv\b7.\u001e9\r";
      f[42] = "N%6|<(L$+\u0016|W\u0013,,x~<W+gy\u0007m\u0012)2mk.W)o\u0016";
      f[43] = "'N\u001aZR\u001f0M[L)\n$v\u0019OM\u0014.\u0014\\O\u0016R@";
      f[44] = "\u007f2Z\u0007>|{xGEPJD~V\u001e*i&;VEl\u0007";
      f[45] = "gS!yoAg\u000fb:\u0017\u0015ZWg<y\u00051\u0013`wx|";
      f[46] = ":\bWJ\\\u0013t_AR:\u0002\u0004AWSY\u0015=V\u0005E\u0002l>\u0000\u0007HA\u0000}E\u0007\u0015:";
      f[47] = "\u0013au\u000e\u0017m]6c\u0016qk-(u\u0017\u0012k\u0014?'\u0001I\u0012\u0010lfW\t/\u00100%\u0014q";
      f[48] = "\u0000\u0004j~\u000e5NS|fh%>Mjg\u000b3\u0007Z8qPJ\u0004\f:|\u0013&GI:!h";
      f[49] = "\u0000)\u000e\n*PN~\u0018\u0012LC>`\u000e\u0013/V\u0007w\\\u0005t/\u0004!^\b7CGd^UL";
      f[50] = "\u001b`wi\u0007AU7aqaF%)wp\u0002G\u001c>%fY>\u001fh'k\u001aR\\-'6a";
      f[51] = "\u001fF\u0002gE\u0019\u001dG\u001f\r\u001af\u001b\u001d\u0005n\u0017\u001e\u001e\n\u0001j~";
      f[52] = ")\u0000@\u0013l:gWV\u000b\n,\u0017I@\ni<.^\u0012\u001c2E-\b\u0010\u0011q)nM\u0010L\n";
      f[53] = "6MB`oe`\nV8\u001fP_S\u001dau' Q\u001c|\u001f&g\nHzse\"\n\u0015\u0001";
      f[54] = "\u0005]M>q\"D@H~\u000b0:\u0013\u001f=:&G\u001eOvsA";
      f[55] = "<V-i_>}K()%\u0018\u0003H\u007fwF4{MhsB]cBrsL%fUvw%g;\u0015qkI$~\u0015,\u0010";
      f[56] = "\\A\u0006\u0000~$\u0012\u0016\u0010\u0018\u0018\u0005b\b\u0006\u0019{\"[\u001fT\u000f [R\u001b\u0011W\u007f&_KZ\u001e\u0018";
      f[57] = "vmf[x\\yj'G\u0017\u0005\u001f:bJv\u0010fl%^.`%k%@l\ff.%\u001d\u0017";
      f[58] = "SMx(kd\u0012P}h\u0011Bl\fz<a{\u000fW.;v\u0007V\u000b}5jk\u0015N}h\u0011";
      f[59] = "\u0014\u0007AP\u001c\b\u001aAAUxP\u007fAH\u0014\u001bHFV\u001a\u0002@1E\u0000\u0018\u000f\u0003]\u0006E\u0018Rx";
      f[60] = "9j_J.\u001bw=IRH\u000e\u0007#_S+\u001d>4\rEpd=b\u000fH3\b~'\u000f\u0015H";
      f[61] = "+|\u0017rQg)}\n\u0018\u0004\u0018uuJ|\u0011t60J!j";
      f[62] = "sq'F\\?=&1^:=M8'_Y9t/uI\u0002@wywDA,4<w\u0019:";
      f[63] = "G\u0010\ru\u001c!\u001c\u0019\u0017lu\b}\u001eOw\n,A\u0011H6\u0016C\u0005F\u00157\u0017!\u0018\u0012\u0018cuyEJ\u0015r\u0019:\u0000JH\t";
      f[64] = "R.\"zWtE-cl,{Z\u0016}kKf\\nx|Ob5";
      f[65] = "UJ.=\u0018v\u001b\u001d8%~@k\u0003.$\u001dpR\u0014|2F\tQB~?\u0005e\u0012\u0007~b~";
      f[66] = "\u0019Tj,*%XIolP?&E14,;\u001f\u0012??9F\u001c\u0012o1+*_WolP";
      f[67] = "\u0002w\u0015=\u0011@\u0015tT+jO.OJ,\rR\f7O;\tVe";
      f[68] = "$qV?;NelS\u007fAV\u001b3\u0000\";Cyv\u0000y}-";
      f[69] = "\u000ex_x\u0013\u000e\u001d&J//_dsWuR\\\u001fw\u001dh\u00102";
      f[70] = "B``R*@\u0019izKCKx<#_%[F\u007fcK{\"C8mH:\u001c\u0000xy\u0016C";
      f[71] = "@X\u000e>saN\u001e\u000e;\u0017;+\f\u000e\u007fh\"R\\SotX";
      f[72] = "O>M>1P\u0014jJ)MKp?P,0]\u000b;\u001a1r3";
      f[73] = "HN\">UQ[\u00107ii \"\u0010$l\u0013\u0012C\u0012*8\u0006m";
      f[74] = "\u0000)11(\n\u0002(,[mu\u0004r68z\r\u0001e2<\u0013";
      f[75] = "ZG~\u001bvlMD?\r\rq=O+\u001a<z@B{Qu\u001d";
      f[76] = "w\u0001M8f7yGM=\u0002a\u001cGD|aw%P\u0016j:\u000e&\u0006\u0014gybeC\u0014:\u0002";
      f[77] = "-|-@\u007fh/}0*\u000f\u0017 s3U++/trID-qp)Q(n4pt*";
      f[78] = "~nxjh8%gbs\u0001\u0018Dinqb3<lyufZ$ccuh\"!tgq\u0001`|4`mm#94=\u0016";
      f[79] = "\u0016\u001c\u00164u+W\u0001\u0013t\u000f:)^@)u&K\u001b@r3H";
      f[80] = "_a\bPq4\u0004h\u0012I\u0018\u0013e\u007f\u0019S{/\\hKE V_>IHc:\u001c{I\u0015\u0018";
      f[81] = "+O73\\0$Hv/3hB\u0016*6\u0003m{\u00112>M\f";
      f[82] = "CQQrJ|\r\u0006Gj,I}\u0018QkOzD\u000f\u0003}\u0014\u0003GY\u0001pWo\u0004\u001c\u0001-,";
      f[83] = "@md`2PS3q7\u000e\u0012*g$2j\u0017F$a27l";
      f[84] = "\u000eI\u0006X,(\u0000\u000f\u0006]H|e\u001d\u0006\u00197k\u001cM[\t+\u0011";
      f[85] = "\u0018?\u001dc\u0015+Hg\u001c3zm\u001ce\u001f`\u0001\u0013\u0018d\u001cj\u001ehLy[dz";
      f[86] = "E<\u000eXi?\u001eh\tO\u00153z<[\u0015q'\u0016\u007f\u001e\u0015,\\";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, BV.class.getClassLoader());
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
            var12 = b(2751352978912171L, 0L);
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
            var23 = b(2751352978912171L, 0L);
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
            var23 = b(2751352978912171L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 242 && var8 != 170 && var8 != 'y') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 186) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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
         throw new RuntimeException("a/BV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
