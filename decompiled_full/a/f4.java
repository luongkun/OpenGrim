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
import org.jspecify.annotations.Nullable;

public class f4 {
   public static final int E;
   private static final int e;
   private static final int i;
   private static final int N;
   private final oa T;
   private final StringBuilder Y;
   private final g_ x;
   private final sD J;
   private int[] S;
   private int Q;
   private long l;
   private int[] V;
   private int w;
   private int y;
   private int X;
   private @Nullable Wj k;
   private static final long a = odd.LS(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] j = new Object[97];
   private static final String[] m = new String[97];

   public f4() {
      long var1 = a ^ 77022265821737L;
      int var3 = (int)((var1 ^ 96350237053463L) >>> 32);
      long var4 = (var1 ^ 96350237053463L) << 32 >>> 32;
      c<"n">(1349950293625194453L, var1);
      super();
      this.T = new oa(var3, var4, b<"f">(23813, 8193154298956597949L ^ var1));
      this.Y = new StringBuilder(2);

      try {
         this.x = new g_(this);
         this.J = new sD(this);
         this.S = new int[b<"f">(20795, 2525275018029844097L ^ var1)];
         this.V = new int[b<"f">(31391, 18662196802972960L ^ var1)];
         if (c<"n">(1342212298295860300L, var1)) {
            c<"n">("oAMgt", 1350089084207527175L, var1);
         }
      } catch (IllegalArgumentException var7) {
         throw c<"n">(var7, 1350615030732481568L, var1);
      }
   }

   public CharSequence y() {
      return this.x;
   }

   public long o() {
      return this.l;
   }

   public int N() {
      return this.y;
   }

   public int G() {
      return this.X;
   }

   public int a() {
      return Math.min(this.y, this.X);
   }

   public int c() {
      return Math.max(this.y, this.X);
   }

   public boolean n() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/f4.a J
      // 03: ldc2_w 112468425554210
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2184002943174298402
      // 0b: lload 1
      // 0c: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getfield a/f4.y I
      // 16: aload 3
      // 17: ifnull 3c
      // 1a: aload 0
      // 1b: getfield a/f4.X I
      // 1e: if_icmpeq 3f
      // 21: goto 2e
      // 24: ldc2_w -2182704914606975189
      // 27: lload 1
      // 28: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: bipush 1
      // 2f: goto 3c
      // 32: ldc2_w -2182704914606975189
      // 35: lload 1
      // 36: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: goto 40
      // 3f: bipush 0
      // 40: ireturn
      // try (8 -> 15): 16 java/lang/IllegalArgumentException
      // try (12 -> 21): 22 java/lang/IllegalArgumentException
   }

   public String f() {
      long var1 = a ^ 36888046543633L;
      int var3 = c<"ß">(this, 8906873099923925587L, var1);
      return new String(this.S, var3, c<"ß">(this, 8900676696611322947L, var1) - var3);
   }

   public @Nullable Wj A() {
      return this.k;
   }

   public CharSequence w() {
      return this.J;
   }

   public int P() {
      long var1 = a ^ 136364826680578L;
      Wj var3 = this.k;

      try {
         if (var3 == null) {
            return this.X;
         }
      } catch (IllegalArgumentException var4) {
         throw c<"n">(var4, -8821035176611384565L, var1);
      }

      return this.X + c<"ß">(var3, -8820535364920314176L, var1);
   }

   public void F(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/f4.a J
      // 03: ldc2_w 99472233952446
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 94765681091540
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 3183166249728670018
      // 14: lload 2
      // 15: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: iload 1
      // 1d: aload 6
      // 1f: ifnull 68
      // 22: invokestatic java/lang/Character.isValidCodePoint (I)Z
      // 25: ifne 4a
      // 28: goto 35
      // 2b: ldc2_w 3182150769620867767
      // 2e: lload 2
      // 2f: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: new java/lang/IllegalArgumentException
      // 38: dup
      // 39: iload 1
      // 3a: pop
      // 3b: aconst_null
      // 3c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 3f: athrow
      // 40: ldc2_w 3182150769620867767
      // 43: lload 2
      // 44: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: aload 6
      // 4d: ifnull 95
      // 50: getfield a/f4.Y Ljava/lang/StringBuilder;
      // 53: bipush 0
      // 54: invokevirtual java/lang/StringBuilder.setLength (I)V
      // 57: iload 1
      // 58: invokestatic java/lang/Character.isBmpCodePoint (I)Z
      // 5b: goto 68
      // 5e: ldc2_w 3182150769620867767
      // 61: lload 2
      // 62: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: ifeq 87
      // 6b: aload 0
      // 6c: getfield a/f4.Y Ljava/lang/StringBuilder;
      // 6f: iload 1
      // 70: i2c
      // 71: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 74: pop
      // 75: aload 6
      // 77: ifnonnull a7
      // 7a: goto 87
      // 7d: ldc2_w 3182150769620867767
      // 80: lload 2
      // 81: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 0
      // 88: goto 95
      // 8b: ldc2_w 3182150769620867767
      // 8e: lload 2
      // 8f: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: getfield a/f4.Y Ljava/lang/StringBuilder;
      // 98: iload 1
      // 99: invokestatic java/lang/Character.highSurrogate (I)C
      // 9c: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 9f: iload 1
      // a0: invokestatic java/lang/Character.lowSurrogate (I)C
      // a3: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // a6: pop
      // a7: aload 0
      // a8: lload 4
      // aa: ldc2_w 3182508451819150367
      // ad: lload 2
      // ae: invokedynamic å (JJ)La/yE; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: aload 0
      // b4: ldc2_w 3185428192134495740
      // b7: lload 2
      // b8: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: aload 0
      // be: ldc2_w 3182626260532538348
      // c1: lload 2
      // c2: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: aload 0
      // c8: getfield a/f4.Y Ljava/lang/StringBuilder;
      // cb: bipush 5
      // cc: anewarray 4
      // cf: dup_x1
      // d0: swap
      // d1: bipush 4
      // d2: swap
      // d3: aastore
      // d4: dup_x1
      // d5: swap
      // d6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // d9: bipush 3
      // da: swap
      // db: aastore
      // dc: dup_x1
      // dd: swap
      // de: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // e1: bipush 2
      // e2: swap
      // e3: aastore
      // e4: dup_x1
      // e5: swap
      // e6: bipush 1
      // e7: swap
      // e8: aastore
      // e9: dup_x2
      // ea: dup_x2
      // eb: pop
      // ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ef: bipush 0
      // f0: swap
      // f1: aastore
      // f2: ldc2_w 3185512930364310903
      // f5: lload 2
      // f6: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fb: return
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 31): 31 java/lang/IllegalArgumentException
      // try (35 -> 43): 44 java/lang/IllegalArgumentException
      // try (48 -> 57): 58 java/lang/IllegalArgumentException
      // try (49 -> 63): 64 java/lang/IllegalArgumentException
   }

   public void k(CharSequence var1) {
      long var2 = a ^ 22014375351770L;
      long var4 = var2 ^ 26722932916912L;
      yE var10002 = c<"å">(-8265089435702206684L, var2);
      int var10003 = c<"ß">(this, -8263924523978564456L, var2);
      int var10004 = c<"ß">(this, -8264461811127842168L, var2);
      Object[] var10007 = new Object[]{null, null, null, null, Objects.requireNonNull(var1, null)};
      var10007[3] = var10004;
      var10007[2] = var10003;
      var10007[1] = var10002;
      var10007[0] = var4;
      c<"ß">(this, var10007, -8263690404098350061L, var2);
   }

   public boolean l(M_ param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/f4.a J
      // 003: ldc2_w 43816064327074
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 47905211304648
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 110919776785808
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w 4985657923533181022
      // 01b: lload 3
      // 01c: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 9
      // 023: aload 0
      // 024: aload 9
      // 026: ifnull 0a2
      // 029: ldc2_w 4987252527845159724
      // 02c: lload 3
      // 02d: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ifeq 0a1
      // 035: goto 042
      // 038: ldc2_w 4986954707628241835
      // 03b: lload 3
      // 03c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 0
      // 043: lload 5
      // 045: ldc2_w 4986807701646612316
      // 048: lload 3
      // 049: invokedynamic å (JJ)La/yE; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: aload 0
      // 04f: ldc2_w 4983399777881855200
      // 052: lload 3
      // 053: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: aload 0
      // 059: ldc2_w 4987323278986527472
      // 05c: lload 3
      // 05d: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: ldc_w ""
      // 065: bipush 5
      // 066: anewarray 4
      // 069: dup_x1
      // 06a: swap
      // 06b: bipush 4
      // 06c: swap
      // 06d: aastore
      // 06e: dup_x1
      // 06f: swap
      // 070: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 073: bipush 3
      // 074: swap
      // 075: aastore
      // 076: dup_x1
      // 077: swap
      // 078: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07b: bipush 2
      // 07c: swap
      // 07d: aastore
      // 07e: dup_x1
      // 07f: swap
      // 080: bipush 1
      // 081: swap
      // 082: aastore
      // 083: dup_x2
      // 084: dup_x2
      // 085: pop
      // 086: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 089: bipush 0
      // 08a: swap
      // 08b: aastore
      // 08c: ldc2_w 4983596377991752811
      // 08f: lload 3
      // 090: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: bipush 1
      // 096: ireturn
      // 097: ldc2_w 4986954707628241835
      // 09a: lload 3
      // 09b: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: aload 0
      // 0a2: aload 1
      // 0a3: lload 7
      // 0a5: iload 2
      // 0a6: bipush 3
      // 0a7: anewarray 4
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0af: bipush 2
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x2
      // 0b3: dup_x2
      // 0b4: pop
      // 0b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b8: bipush 1
      // 0b9: swap
      // 0ba: aastore
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: bipush 0
      // 0be: swap
      // 0bf: aastore
      // 0c0: ldc2_w 4984203436957553064
      // 0c3: lload 3
      // 0c4: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: istore 10
      // 0cb: iload 10
      // 0cd: aload 9
      // 0cf: ifnull 0f4
      // 0d2: aload 0
      // 0d3: getfield a/f4.X I
      // 0d6: if_icmpne 0f5
      // 0d9: goto 0e6
      // 0dc: ldc2_w 4986954707628241835
      // 0df: lload 3
      // 0e0: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: bipush 0
      // 0e7: goto 0f4
      // 0ea: ldc2_w 4986954707628241835
      // 0ed: lload 3
      // 0ee: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: ireturn
      // 0f5: aload 1
      // 0f6: ldc2_w 4984261686703488338
      // 0f9: lload 3
      // 0fa: invokedynamic å (JJ)La/M_; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: if_acmpeq 118
      // 102: ldc2_w 4986807701646612316
      // 105: lload 3
      // 106: invokedynamic å (JJ)La/yE; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: goto 13b
      // 10e: ldc2_w 4986954707628241835
      // 111: lload 3
      // 112: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: iload 2
      // 119: ifeq 132
      // 11c: ldc2_w 4986253967417998416
      // 11f: lload 3
      // 120: invokedynamic å (JJ)La/yE; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: goto 13b
      // 128: ldc2_w 4986954707628241835
      // 12b: lload 3
      // 12c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: ldc2_w 4986308469833721184
      // 135: lload 3
      // 136: invokedynamic å (JJ)La/yE; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: astore 11
      // 13d: aload 0
      // 13e: lload 5
      // 140: aload 11
      // 142: aload 0
      // 143: getfield a/f4.X I
      // 146: iload 10
      // 148: invokestatic java/lang/Math.min (II)I
      // 14b: aload 0
      // 14c: getfield a/f4.X I
      // 14f: iload 10
      // 151: invokestatic java/lang/Math.max (II)I
      // 154: ldc_w ""
      // 157: bipush 5
      // 158: anewarray 4
      // 15b: dup_x1
      // 15c: swap
      // 15d: bipush 4
      // 15e: swap
      // 15f: aastore
      // 160: dup_x1
      // 161: swap
      // 162: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 165: bipush 3
      // 166: swap
      // 167: aastore
      // 168: dup_x1
      // 169: swap
      // 16a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16d: bipush 2
      // 16e: swap
      // 16f: aastore
      // 170: dup_x1
      // 171: swap
      // 172: bipush 1
      // 173: swap
      // 174: aastore
      // 175: dup_x2
      // 176: dup_x2
      // 177: pop
      // 178: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17b: bipush 0
      // 17c: swap
      // 17d: aastore
      // 17e: ldc2_w 4983596377991752811
      // 181: lload 3
      // 182: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: bipush 1
      // 188: ireturn
      // try (18 -> 25): 26 java/lang/IllegalArgumentException
      // try (21 -> 80): 80 java/lang/IllegalArgumentException
      // try (112 -> 118): 119 java/lang/IllegalArgumentException
      // try (115 -> 124): 125 java/lang/IllegalArgumentException
      // try (130 -> 139): 139 java/lang/IllegalArgumentException
      // try (143 -> 149): 149 java/lang/IllegalArgumentException
   }

   public void Y(M_ param1, boolean param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/f4.a J
      // 003: ldc2_w 67375264268242
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 51768832274919
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 139084926728160
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w 2828410004569911854
      // 01d: lload 4
      // 01f: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 10
      // 026: iload 3
      // 027: aload 10
      // 029: ifnull 069
      // 02c: ifne 0d4
      // 02f: goto 03d
      // 032: ldc2_w 2829705860289581531
      // 035: lload 4
      // 037: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 0
      // 03e: aload 10
      // 040: ifnull 0d5
      // 043: goto 051
      // 046: ldc2_w 2829705860289581531
      // 049: lload 4
      // 04b: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: ldc2_w 2830052076860690780
      // 054: lload 4
      // 056: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: goto 069
      // 05e: ldc2_w 2829705860289581531
      // 061: lload 4
      // 063: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: ifeq 0d4
      // 06c: aload 1
      // 06d: ldc2_w 2836068224260284194
      // 070: lload 4
      // 072: invokedynamic å (JJ)La/M_; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: if_acmpne 0d4
      // 07a: goto 088
      // 07d: ldc2_w 2829705860289581531
      // 080: lload 4
      // 082: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: iload 2
      // 089: aload 10
      // 08b: ifnull 0d1
      // 08e: goto 09c
      // 091: ldc2_w 2829705860289581531
      // 094: lload 4
      // 096: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: ifeq 0c6
      // 09f: goto 0ad
      // 0a2: ldc2_w 2829705860289581531
      // 0a5: lload 4
      // 0a7: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aload 0
      // 0ae: ldc2_w 2830110526888288384
      // 0b1: lload 4
      // 0b3: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: goto 0fd
      // 0bb: ldc2_w 2829705860289581531
      // 0be: lload 4
      // 0c0: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: ldc2_w 2835171200046134928
      // 0ca: lload 4
      // 0cc: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: goto 0fd
      // 0d4: aload 0
      // 0d5: aload 1
      // 0d6: lload 8
      // 0d8: iload 2
      // 0d9: bipush 3
      // 0da: anewarray 4
      // 0dd: dup_x1
      // 0de: swap
      // 0df: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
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
      // 0f3: ldc2_w 2835974743501353944
      // 0f6: lload 4
      // 0f8: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: istore 11
      // 0ff: aload 10
      // 101: ifnull 14d
      // 104: aload 0
      // 105: iload 11
      // 107: putfield a/f4.X I
      // 10a: iload 3
      // 10b: ifne 130
      // 10e: goto 11c
      // 111: ldc2_w 2829705860289581531
      // 114: lload 4
      // 116: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 0
      // 11d: iload 11
      // 11f: putfield a/f4.y I
      // 122: goto 130
      // 125: ldc2_w 2829705860289581531
      // 128: lload 4
      // 12a: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: aload 0
      // 131: getfield a/f4.T La/oa;
      // 134: lload 6
      // 136: bipush 1
      // 137: anewarray 4
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 140: bipush 0
      // 141: swap
      // 142: aastore
      // 143: ldc2_w 2830446246987861476
      // 146: lload 4
      // 148: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: return
      // try (18 -> 22): 23 java/lang/IllegalArgumentException
      // try (21 -> 30): 31 java/lang/IllegalArgumentException
      // try (27 -> 38): 39 java/lang/IllegalArgumentException
      // try (43 -> 49): 50 java/lang/IllegalArgumentException
      // try (44 -> 57): 58 java/lang/IllegalArgumentException
      // try (54 -> 63): 64 java/lang/IllegalArgumentException
      // try (62 -> 73): 73 java/lang/IllegalArgumentException
      // try (110 -> 117): 118 java/lang/IllegalArgumentException
      // try (112 -> 125): 126 java/lang/IllegalArgumentException
   }

   public void Y(int var1, int var2) {
      long var3 = a ^ 65772769128387L;
      long var5 = var3 ^ 75152677467736L;
      long var7 = var3 ^ 45645618536950L;
      Object[] var10005 = new Object[]{null, var1};
      var10005[0] = var5;
      this.y = c<"ß">(this, var10005, 8598739562973030662L, var3);
      var10005 = new Object[]{null, var2};
      var10005[0] = var5;
      this.X = c<"ß">(this, var10005, 8598739562973030662L, var3);
      c<"ß">(this.T, new Object[]{var7}, 8599277466298080757L, var3);
   }

   public void u(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/f4.a J
      // 003: ldc2_w 107370808501067
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 33187292560080
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 30007932522277
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 7726738615201
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 17116687057727
      // 022: lxor
      // 023: lstore 10
      // 025: pop2
      // 026: ldc2_w 4312718953406000823
      // 029: lload 2
      // 02a: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 0
      // 030: lload 4
      // 032: iload 1
      // 033: bipush 2
      // 034: anewarray 4
      // 037: dup_x1
      // 038: swap
      // 039: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 03c: bipush 1
      // 03d: swap
      // 03e: aastore
      // 03f: dup_x2
      // 040: dup_x2
      // 041: pop
      // 042: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 045: bipush 0
      // 046: swap
      // 047: aastore
      // 048: ldc2_w 4313470315011679630
      // 04b: lload 2
      // 04c: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: istore 13
      // 053: astore 12
      // 055: iload 13
      // 057: aload 0
      // 058: getfield a/f4.Q I
      // 05b: swap
      // 05c: dup_x1
      // 05d: istore 17
      // 05f: aload 12
      // 061: ifnull 0a7
      // 064: if_icmpne 08b
      // 067: goto 074
      // 06a: ldc2_w 4313461755841989954
      // 06d: lload 2
      // 06e: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: iload 17
      // 076: sipush 15034
      // 079: ldc2_w 1979804020751369320
      // 07c: lload 2
      // 07d: lxor
      // 07e: invokedynamic f (IJ)I bsm=a/f4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ixor
      // 084: istore 18
      // 086: aload 12
      // 088: ifnonnull 2e8
      // 08b: iload 17
      // 08d: sipush 8713
      // 090: ldc2_w 3630641390872796374
      // 093: lload 2
      // 094: lxor
      // 095: invokedynamic f (IJ)I bsm=a/f4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: goto 0a7
      // 09d: ldc2_w 4313461755841989954
      // 0a0: lload 2
      // 0a1: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: ixor
      // 0a8: istore 18
      // 0aa: aload 12
      // 0ac: ifnonnull 2e8
      // 0af: iload 13
      // 0b1: dup
      // 0b2: aload 12
      // 0b4: ifnull 0fc
      // 0b7: goto 0c4
      // 0ba: ldc2_w 4313461755841989954
      // 0bd: lload 2
      // 0be: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: istore 17
      // 0c6: ifle 0e0
      // 0c9: iload 17
      // 0cb: sipush 1090
      // 0ce: ldc2_w 3246994313140124318
      // 0d1: lload 2
      // 0d2: lxor
      // 0d3: invokedynamic f (IJ)I bsm=a/f4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ixor
      // 0d9: istore 18
      // 0db: aload 12
      // 0dd: ifnonnull 2e8
      // 0e0: iload 17
      // 0e2: sipush 28683
      // 0e5: ldc2_w 8385719816969866970
      // 0e8: lload 2
      // 0e9: lxor
      // 0ea: invokedynamic f (IJ)I bsm=a/f4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: goto 0fc
      // 0f2: ldc2_w 4313461755841989954
      // 0f5: lload 2
      // 0f6: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: ixor
      // 0fd: istore 18
      // 0ff: aload 12
      // 101: ifnonnull 2e8
      // 104: aload 0
      // 105: lload 8
      // 107: iload 13
      // 109: bipush 2
      // 10a: anewarray 4
      // 10d: dup_x1
      // 10e: swap
      // 10f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 112: bipush 1
      // 113: swap
      // 114: aastore
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: ldc2_w 4305922805869147190
      // 121: lload 2
      // 122: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: istore 13
      // 129: iload 13
      // 12b: aload 12
      // 12d: ifnull 16f
      // 130: aload 0
      // 131: getfield a/f4.Q I
      // 134: swap
      // 135: dup_x1
      // 136: istore 17
      // 138: if_icmpne 152
      // 13b: iload 17
      // 13d: sipush 4472
      // 140: ldc2_w 608120873560321967
      // 143: lload 2
      // 144: lxor
      // 145: invokedynamic f (IJ)I bsm=a/f4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ixor
      // 14b: istore 18
      // 14d: aload 12
      // 14f: ifnonnull 2e8
      // 152: iload 17
      // 154: sipush 23070
      // 157: ldc2_w 4975964318152352960
      // 15a: lload 2
      // 15b: lxor
      // 15c: invokedynamic f (IJ)I bsm=a/f4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ixor
      // 162: goto 16f
      // 165: ldc2_w 4313461755841989954
      // 168: lload 2
      // 169: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: istore 18
      // 171: aload 12
      // 173: ifnonnull 2e8
      // 176: aload 0
      // 177: iload 13
      // 179: iload 13
      // 17b: ldc2_w 4312312093516792788
      // 17e: lload 2
      // 17f: invokedynamic ß (Ljava/lang/Object;IIJJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: return
      // 185: ldc2_w 4313461755841989954
      // 188: lload 2
      // 189: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: aload 0
      // 190: lload 6
      // 192: iload 13
      // 194: bipush 2
      // 195: anewarray 4
      // 198: dup_x1
      // 199: swap
      // 19a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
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
      // 1a9: ldc2_w 4305578059370231166
      // 1ac: lload 2
      // 1ad: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: istore 14
      // 1b4: iload 13
      // 1b6: istore 15
      // 1b8: iload 15
      // 1ba: ifle 256
      // 1bd: aload 0
      // 1be: aload 0
      // 1bf: lload 8
      // 1c1: iload 15
      // 1c3: bipush 2
      // 1c4: anewarray 4
      // 1c7: dup_x1
      // 1c8: swap
      // 1c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1cc: bipush 1
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d5: bipush 0
      // 1d6: swap
      // 1d7: aastore
      // 1d8: ldc2_w 4305922805869147190
      // 1db: lload 2
      // 1dc: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: lload 6
      // 1e3: dup2_x1
      // 1e4: pop2
      // 1e5: bipush 2
      // 1e6: anewarray 4
      // 1e9: dup_x1
      // 1ea: swap
      // 1eb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ee: bipush 1
      // 1ef: swap
      // 1f0: aastore
      // 1f1: dup_x2
      // 1f2: dup_x2
      // 1f3: pop
      // 1f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f7: bipush 0
      // 1f8: swap
      // 1f9: aastore
      // 1fa: ldc2_w 4305578059370231166
      // 1fd: lload 2
      // 1fe: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: aload 12
      // 205: ifnull 258
      // 208: aload 12
      // 20a: ifnull 258
      // 20d: goto 21a
      // 210: ldc2_w 4313461755841989954
      // 213: lload 2
      // 214: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: iload 14
      // 21c: if_icmpne 256
      // 21f: goto 22c
      // 222: ldc2_w 4313461755841989954
      // 225: lload 2
      // 226: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: athrow
      // 22c: aload 0
      // 22d: lload 8
      // 22f: iload 15
      // 231: bipush 2
      // 232: anewarray 4
      // 235: dup_x1
      // 236: swap
      // 237: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 23a: bipush 1
      // 23b: swap
      // 23c: aastore
      // 23d: dup_x2
      // 23e: dup_x2
      // 23f: pop
      // 240: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 243: bipush 0
      // 244: swap
      // 245: aastore
      // 246: ldc2_w 4305922805869147190
      // 249: lload 2
      // 24a: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: istore 15
      // 251: aload 12
      // 253: ifnonnull 1b8
      // 256: iload 13
      // 258: istore 16
      // 25a: iload 16
      // 25c: aload 0
      // 25d: getfield a/f4.Q I
      // 260: if_icmpge 2d9
      // 263: aload 0
      // 264: aload 12
      // 266: ifnull 2da
      // 269: aload 12
      // 26b: ifnull 2da
      // 26e: goto 27b
      // 271: ldc2_w 4313461755841989954
      // 274: lload 2
      // 275: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: athrow
      // 27b: lload 6
      // 27d: iload 16
      // 27f: bipush 2
      // 280: anewarray 4
      // 283: dup_x1
      // 284: swap
      // 285: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 288: bipush 1
      // 289: swap
      // 28a: aastore
      // 28b: dup_x2
      // 28c: dup_x2
      // 28d: pop
      // 28e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 291: bipush 0
      // 292: swap
      // 293: aastore
      // 294: ldc2_w 4305578059370231166
      // 297: lload 2
      // 298: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: iload 14
      // 29f: if_icmpne 2d9
      // 2a2: goto 2af
      // 2a5: ldc2_w 4313461755841989954
      // 2a8: lload 2
      // 2a9: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: athrow
      // 2af: aload 0
      // 2b0: iload 16
      // 2b2: lload 10
      // 2b4: bipush 2
      // 2b5: anewarray 4
      // 2b8: dup_x2
      // 2b9: dup_x2
      // 2ba: pop
      // 2bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2be: bipush 1
      // 2bf: swap
      // 2c0: aastore
      // 2c1: dup_x1
      // 2c2: swap
      // 2c3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2c6: bipush 0
      // 2c7: swap
      // 2c8: aastore
      // 2c9: ldc2_w 4312414312159495063
      // 2cc: lload 2
      // 2cd: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: istore 16
      // 2d4: aload 12
      // 2d6: ifnonnull 25a
      // 2d9: aload 0
      // 2da: iload 15
      // 2dc: iload 16
      // 2de: ldc2_w 4312312093516792788
      // 2e1: lload 2
      // 2e2: invokedynamic ß (Ljava/lang/Object;IIJJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: return
      // 2e8: iload 18
      // 2ea: iload 17
      // 2ec: ixor
      // 2ed: sipush 23070
      // 2f0: ldc2_w 4975964318152352960
      // 2f3: lload 2
      // 2f4: lxor
      // 2f5: invokedynamic f (IJ)I bsm=a/f4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: ixor
      // 2fb: tableswitch 37 0 5 -364 -503 -588 -389 -466 -466
      // 320: aconst_null
      // 321: athrow
      // try (54 -> 57): 58 java/lang/IllegalArgumentException
      // try (70 -> 78): 79 java/lang/IllegalArgumentException
      // try (85 -> 91): 92 java/lang/IllegalArgumentException
      // try (106 -> 114): 115 java/lang/IllegalArgumentException
      // try (162 -> 171): 172 java/lang/IllegalArgumentException
      // try (177 -> 186): 186 java/lang/IllegalArgumentException
      // try (216 -> 263): 264 java/lang/IllegalArgumentException
      // try (261 -> 270): 271 java/lang/IllegalArgumentException
      // try (305 -> 310): 311 java/lang/IllegalArgumentException
      // try (308 -> 337): 338 java/lang/IllegalArgumentException
   }

   public void r() {
      long var1 = a ^ 18907992040074L;
      c<"ß">(this, 0, this.Q, 8798091475665601045L, var1);
   }

   public void F(@Nullable Wj param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/f4.a J
      // 003: ldc2_w 112930218925906
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 117638759712824
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 128538808127847
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w 558688364374053550
      // 01b: lload 2
      // 01c: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 8
      // 023: aload 1
      // 024: aload 8
      // 026: ifnull 05c
      // 029: ifnull 0eb
      // 02c: goto 039
      // 02f: ldc2_w 559987380917039451
      // 032: lload 2
      // 033: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: aload 0
      // 03a: aload 8
      // 03c: ifnull 0f1
      // 03f: goto 04c
      // 042: ldc2_w 559987380917039451
      // 045: lload 2
      // 046: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: getfield a/f4.k La/Wj;
      // 04f: goto 05c
      // 052: ldc2_w 559987380917039451
      // 055: lload 2
      // 056: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: ifnonnull 0eb
      // 05f: aload 0
      // 060: aload 8
      // 062: ifnull 0f1
      // 065: goto 072
      // 068: ldc2_w 559987380917039451
      // 06b: lload 2
      // 06c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: ldc2_w 560142540431913436
      // 075: lload 2
      // 076: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: ifeq 0eb
      // 07e: goto 08b
      // 081: ldc2_w 559987380917039451
      // 084: lload 2
      // 085: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 0
      // 08c: lload 4
      // 08e: ldc2_w 559838622584559020
      // 091: lload 2
      // 092: invokedynamic å (JJ)La/yE; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: aload 0
      // 098: ldc2_w 565438002123167248
      // 09b: lload 2
      // 09c: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: aload 0
      // 0a2: ldc2_w 560356708227022848
      // 0a5: lload 2
      // 0a6: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc_w ""
      // 0ae: bipush 5
      // 0af: anewarray 4
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: bipush 4
      // 0b5: swap
      // 0b6: aastore
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bc: bipush 3
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c4: bipush 2
      // 0c5: swap
      // 0c6: aastore
      // 0c7: dup_x1
      // 0c8: swap
      // 0c9: bipush 1
      // 0ca: swap
      // 0cb: aastore
      // 0cc: dup_x2
      // 0cd: dup_x2
      // 0ce: pop
      // 0cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d2: bipush 0
      // 0d3: swap
      // 0d4: aastore
      // 0d5: ldc2_w 565496337583926939
      // 0d8: lload 2
      // 0d9: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: goto 0eb
      // 0e1: ldc2_w 559987380917039451
      // 0e4: lload 2
      // 0e5: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: aload 1
      // 0ed: putfield a/f4.k La/Wj;
      // 0f0: aload 0
      // 0f1: getfield a/f4.T La/oa;
      // 0f4: lload 6
      // 0f6: bipush 1
      // 0f7: anewarray 4
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: ldc2_w 560584006675508580
      // 106: lload 2
      // 107: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: return
      // try (18 -> 22): 23 java/lang/IllegalArgumentException
      // try (21 -> 30): 31 java/lang/IllegalArgumentException
      // try (27 -> 36): 37 java/lang/IllegalArgumentException
      // try (41 -> 45): 46 java/lang/IllegalArgumentException
      // try (42 -> 54): 55 java/lang/IllegalArgumentException
      // try (50 -> 107): 108 java/lang/IllegalArgumentException
   }

   public boolean e() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/f4.a J
      // 03: ldc2_w 22462670803202
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 91133197750532
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 117899861800869
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w -3922443122482733826
      // 1a: lload 1
      // 1b: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 7
      // 22: aload 7
      // 24: aload 0
      // 25: getfield a/f4.T La/oa;
      // 28: lload 5
      // 2a: bipush 1
      // 2b: anewarray 4
      // 2e: dup_x2
      // 2f: dup_x2
      // 30: pop
      // 31: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34: bipush 0
      // 35: swap
      // 36: aastore
      // 37: ldc2_w -3922394096234024242
      // 3a: lload 1
      // 3b: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ay; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: astore 8
      // 42: ifnull fa
      // 45: aload 8
      // 47: ifnonnull 63
      // 4a: goto 57
      // 4d: ldc2_w -3921215435683119349
      // 50: lload 1
      // 51: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: bipush 0
      // 58: ireturn
      // 59: ldc2_w -3921215435683119349
      // 5c: lload 1
      // 5d: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 0
      // 64: aload 8
      // 66: bipush 0
      // 67: anewarray 4
      // 6a: ldc2_w -3924060965265948789
      // 6d: lload 1
      // 6e: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 8
      // 75: bipush 0
      // 76: anewarray 4
      // 79: ldc2_w -3924060965265948789
      // 7c: lload 1
      // 7d: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 8
      // 84: bipush 0
      // 85: anewarray 4
      // 88: ldc2_w -3922033872471831077
      // 8b: lload 1
      // 8c: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: invokeinterface java/lang/CharSequence.length ()I 1
      // 96: iadd
      // 97: aload 8
      // 99: bipush 0
      // 9a: anewarray 4
      // 9d: ldc2_w -3923800317729818516
      // a0: lload 1
      // a1: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: lload 3
      // a7: dup2_x1
      // a8: pop2
      // a9: bipush 4
      // aa: anewarray 4
      // ad: dup_x1
      // ae: swap
      // af: bipush 3
      // b0: swap
      // b1: aastore
      // b2: dup_x2
      // b3: dup_x2
      // b4: pop
      // b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b8: bipush 2
      // b9: swap
      // ba: aastore
      // bb: dup_x1
      // bc: swap
      // bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c0: bipush 1
      // c1: swap
      // c2: aastore
      // c3: dup_x1
      // c4: swap
      // c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c8: bipush 0
      // c9: swap
      // ca: aastore
      // cb: ldc2_w -3921448877136950400
      // ce: lload 1
      // cf: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4: aload 0
      // d5: aload 8
      // d7: bipush 0
      // d8: anewarray 4
      // db: ldc2_w -3920910127919044677
      // de: lload 1
      // df: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: putfield a/f4.y I
      // e7: aload 0
      // e8: aload 8
      // ea: bipush 0
      // eb: anewarray 4
      // ee: ldc2_w -3924283025310452635
      // f1: lload 1
      // f2: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f7: putfield a/f4.X I
      // fa: bipush 1
      // fb: ireturn
      // try (35 -> 38): 39 java/lang/IllegalArgumentException
      // try (36 -> 45): 45 java/lang/IllegalArgumentException
   }

   public boolean N() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/f4.a J
      // 03: ldc2_w 13455806923675
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 82134990914461
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 106561047786366
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w -2663396966235763097
      // 1a: lload 1
      // 1b: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 7
      // 22: aload 7
      // 24: aload 0
      // 25: getfield a/f4.T La/oa;
      // 28: lload 5
      // 2a: bipush 1
      // 2b: anewarray 4
      // 2e: dup_x2
      // 2f: dup_x2
      // 30: pop
      // 31: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34: bipush 0
      // 35: swap
      // 36: aastore
      // 37: ldc2_w -2663244782458472294
      // 3a: lload 1
      // 3b: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ay; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: astore 8
      // 42: ifnull fa
      // 45: aload 8
      // 47: ifnonnull 63
      // 4a: goto 57
      // 4d: ldc2_w -2662732358238589550
      // 50: lload 1
      // 51: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: bipush 0
      // 58: ireturn
      // 59: ldc2_w -2662732358238589550
      // 5c: lload 1
      // 5d: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 0
      // 64: aload 8
      // 66: bipush 0
      // 67: anewarray 4
      // 6a: ldc2_w -2660511346830037742
      // 6d: lload 1
      // 6e: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 8
      // 75: bipush 0
      // 76: anewarray 4
      // 79: ldc2_w -2660511346830037742
      // 7c: lload 1
      // 7d: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 8
      // 84: bipush 0
      // 85: anewarray 4
      // 88: ldc2_w -2660848687588955403
      // 8b: lload 1
      // 8c: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: invokeinterface java/lang/CharSequence.length ()I 1
      // 96: iadd
      // 97: aload 8
      // 99: bipush 0
      // 9a: anewarray 4
      // 9d: ldc2_w -2662970261005902014
      // a0: lload 1
      // a1: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: lload 3
      // a7: dup2_x1
      // a8: pop2
      // a9: bipush 4
      // aa: anewarray 4
      // ad: dup_x1
      // ae: swap
      // af: bipush 3
      // b0: swap
      // b1: aastore
      // b2: dup_x2
      // b3: dup_x2
      // b4: pop
      // b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b8: bipush 2
      // b9: swap
      // ba: aastore
      // bb: dup_x1
      // bc: swap
      // bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c0: bipush 1
      // c1: swap
      // c2: aastore
      // c3: dup_x1
      // c4: swap
      // c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c8: bipush 0
      // c9: swap
      // ca: aastore
      // cb: ldc2_w -2662419762814789351
      // ce: lload 1
      // cf: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4: aload 0
      // d5: aload 8
      // d7: bipush 0
      // d8: anewarray 4
      // db: ldc2_w -2662001454881501339
      // de: lload 1
      // df: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: putfield a/f4.y I
      // e7: aload 0
      // e8: aload 8
      // ea: bipush 0
      // eb: anewarray 4
      // ee: ldc2_w -2662258192845913627
      // f1: lload 1
      // f2: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f7: putfield a/f4.X I
      // fa: bipush 1
      // fb: ireturn
      // try (35 -> 38): 39 java/lang/IllegalArgumentException
      // try (36 -> 45): 45 java/lang/IllegalArgumentException
   }

   public void T(CharSequence param1, gK param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/f4.a J
      // 003: ldc2_w 57315849365583
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 83188432613844
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 88681100822552
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 126098171357257
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 110348057748881
      // 022: lxor
      // 023: lstore 11
      // 025: pop2
      // 026: ldc2_w 3521127224309376435
      // 029: lload 3
      // 02a: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: astore 13
      // 031: aload 13
      // 033: aload 2
      // 034: aconst_null
      // 035: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 038: pop
      // 039: ifnull 0eb
      // 03c: aload 0
      // 03d: getfield a/f4.x La/g_;
      // 040: aload 1
      // 041: aconst_null
      // 042: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 045: lload 11
      // 047: dup2_x1
      // 048: pop2
      // 049: checkcast java/lang/CharSequence
      // 04c: bipush 2
      // 04d: anewarray 4
      // 050: dup_x1
      // 051: swap
      // 052: bipush 1
      // 053: swap
      // 054: aastore
      // 055: dup_x2
      // 056: dup_x2
      // 057: pop
      // 058: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05b: bipush 0
      // 05c: swap
      // 05d: aastore
      // 05e: ldc2_w 3521412991031919942
      // 061: lload 3
      // 062: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ifne 0b8
      // 06a: goto 077
      // 06d: ldc2_w 3519610504442070598
      // 070: lload 3
      // 071: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 0
      // 078: bipush 0
      // 079: aload 0
      // 07a: getfield a/f4.Q I
      // 07d: lload 9
      // 07f: aload 1
      // 080: bipush 4
      // 081: anewarray 4
      // 084: dup_x1
      // 085: swap
      // 086: bipush 3
      // 087: swap
      // 088: aastore
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 2
      // 090: swap
      // 091: aastore
      // 092: dup_x1
      // 093: swap
      // 094: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 097: bipush 1
      // 098: swap
      // 099: aastore
      // 09a: dup_x1
      // 09b: swap
      // 09c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09f: bipush 0
      // 0a0: swap
      // 0a1: aastore
      // 0a2: ldc2_w 3519870186002920141
      // 0a5: lload 3
      // 0a6: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: goto 0b8
      // 0ae: ldc2_w 3519610504442070598
      // 0b1: lload 3
      // 0b2: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 0
      // 0b9: aconst_null
      // 0ba: putfield a/f4.k La/Wj;
      // 0bd: aload 13
      // 0bf: ifnull 131
      // 0c2: aload 0
      // 0c3: getfield a/f4.T La/oa;
      // 0c6: lload 7
      // 0c8: bipush 1
      // 0c9: anewarray 4
      // 0cc: dup_x2
      // 0cd: dup_x2
      // 0ce: pop
      // 0cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d2: bipush 0
      // 0d3: swap
      // 0d4: aastore
      // 0d5: ldc2_w 3519710344852431523
      // 0d8: lload 3
      // 0d9: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: goto 0eb
      // 0e1: ldc2_w 3519610504442070598
      // 0e4: lload 3
      // 0e5: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: ldc2_w 3514951867108771332
      // 0ee: lload 3
      // 0ef: invokedynamic å (JJ)[I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: aload 2
      // 0f5: invokevirtual a/gK.ordinal ()I
      // 0f8: iaload
      // 0f9: lookupswitch 160 2 1 27 2 61
      // 114: aload 0
      // 115: aload 0
      // 116: getfield a/f4.Q I
      // 119: putfield a/f4.y I
      // 11c: aload 0
      // 11d: aload 0
      // 11e: getfield a/f4.Q I
      // 121: putfield a/f4.X I
      // 124: goto 131
      // 127: ldc2_w 3519610504442070598
      // 12a: lload 3
      // 12b: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: aload 13
      // 133: ifnonnull 199
      // 136: aload 0
      // 137: aload 0
      // 138: aload 0
      // 139: getfield a/f4.y I
      // 13c: lload 5
      // 13e: dup2_x1
      // 13f: pop2
      // 140: bipush 2
      // 141: anewarray 4
      // 144: dup_x1
      // 145: swap
      // 146: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 149: bipush 1
      // 14a: swap
      // 14b: aastore
      // 14c: dup_x2
      // 14d: dup_x2
      // 14e: pop
      // 14f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 152: bipush 0
      // 153: swap
      // 154: aastore
      // 155: ldc2_w 3519796076528250506
      // 158: lload 3
      // 159: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: putfield a/f4.y I
      // 161: aload 0
      // 162: aload 0
      // 163: aload 0
      // 164: getfield a/f4.X I
      // 167: lload 5
      // 169: dup2_x1
      // 16a: pop2
      // 16b: bipush 2
      // 16c: anewarray 4
      // 16f: dup_x1
      // 170: swap
      // 171: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 174: bipush 1
      // 175: swap
      // 176: aastore
      // 177: dup_x2
      // 178: dup_x2
      // 179: pop
      // 17a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17d: bipush 0
      // 17e: swap
      // 17f: aastore
      // 180: ldc2_w 3519796076528250506
      // 183: lload 3
      // 184: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: putfield a/f4.X I
      // 18c: goto 199
      // 18f: ldc2_w 3519610504442070598
      // 192: lload 3
      // 193: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: return
      // try (26 -> 59): 60 java/lang/IllegalArgumentException
      // try (32 -> 99): 100 java/lang/IllegalArgumentException
      // try (104 -> 124): 125 java/lang/IllegalArgumentException
      // try (129 -> 144): 145 java/lang/IllegalArgumentException
      // try (149 -> 203): 204 java/lang/IllegalArgumentException
   }

   private void u(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/CharSequence
      // 007: astore 5
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 6
      // 014: dup
      // 015: bipush 0
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 3
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 2
      // 028: dup
      // 029: bipush 1
      // 02a: aaload
      // 02b: checkcast a/yE
      // 02e: astore 7
      // 030: pop
      // 031: getstatic a/f4.a J
      // 034: lload 3
      // 035: lxor
      // 036: lstore 3
      // 037: lload 3
      // 038: dup2
      // 039: ldc2_w 116099155160796
      // 03c: lxor
      // 03d: lstore 8
      // 03f: dup2
      // 040: ldc2_w 25372582711274
      // 043: lxor
      // 044: lstore 10
      // 046: dup2
      // 047: ldc2_w 133809921999343
      // 04a: lxor
      // 04b: lstore 12
      // 04d: dup2
      // 04e: ldc2_w 97705826841486
      // 051: lxor
      // 052: lstore 14
      // 054: dup2
      // 055: ldc2_w 27454815305448
      // 058: lxor
      // 059: lstore 16
      // 05b: dup2
      // 05c: ldc2_w 78010318310247
      // 05f: lxor
      // 060: lstore 18
      // 062: pop2
      // 063: ldc2_w 6304735128389714448
      // 066: lload 3
      // 067: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: aload 0
      // 06d: getfield a/f4.T La/oa;
      // 070: lload 14
      // 072: bipush 1
      // 073: anewarray 4
      // 076: dup_x2
      // 077: dup_x2
      // 078: pop
      // 079: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07c: bipush 0
      // 07d: swap
      // 07e: aastore
      // 07f: ldc2_w 6298219529715788790
      // 082: lload 3
      // 083: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ay; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: astore 21
      // 08a: astore 20
      // 08c: aload 21
      // 08e: aload 20
      // 090: ifnull 0a5
      // 093: ifnull 0dd
      // 096: goto 0a3
      // 099: ldc2_w 6303718583380910565
      // 09c: lload 3
      // 09d: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 21
      // 0a5: lload 8
      // 0a7: aload 7
      // 0a9: bipush 2
      // 0aa: anewarray 4
      // 0ad: dup_x1
      // 0ae: swap
      // 0af: bipush 1
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x2
      // 0b3: dup_x2
      // 0b4: pop
      // 0b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b8: bipush 0
      // 0b9: swap
      // 0ba: aastore
      // 0bb: ldc2_w 6304766278013127359
      // 0be: lload 3
      // 0bf: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: aload 20
      // 0c6: ifnull 0da
      // 0c9: ifeq 0dd
      // 0cc: goto 0d9
      // 0cf: ldc2_w 6303718583380910565
      // 0d2: lload 3
      // 0d3: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: bipush 1
      // 0da: goto 0de
      // 0dd: bipush 0
      // 0de: istore 22
      // 0e0: getstatic a/f4.C Z
      // 0e3: aload 20
      // 0e5: ifnull 1dc
      // 0e8: ifne 1da
      // 0eb: goto 0f8
      // 0ee: ldc2_w 6303718583380910565
      // 0f1: lload 3
      // 0f2: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: iload 22
      // 0fa: aload 20
      // 0fc: ifnull 1dc
      // 0ff: goto 10c
      // 102: ldc2_w 6303718583380910565
      // 105: lload 3
      // 106: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: ifeq 1da
      // 10f: goto 11c
      // 112: ldc2_w 6303718583380910565
      // 115: lload 3
      // 116: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 21
      // 11e: iload 6
      // 120: iload 2
      // 121: iload 6
      // 123: isub
      // 124: lload 12
      // 126: dup2_x1
      // 127: pop2
      // 128: aload 5
      // 12a: invokeinterface java/lang/CharSequence.length ()I 1
      // 12f: bipush 4
      // 130: anewarray 4
      // 133: dup_x1
      // 134: swap
      // 135: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 138: bipush 3
      // 139: swap
      // 13a: aastore
      // 13b: dup_x1
      // 13c: swap
      // 13d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 140: bipush 2
      // 141: swap
      // 142: aastore
      // 143: dup_x2
      // 144: dup_x2
      // 145: pop
      // 146: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 149: bipush 1
      // 14a: swap
      // 14b: aastore
      // 14c: dup_x1
      // 14d: swap
      // 14e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 151: bipush 0
      // 152: swap
      // 153: aastore
      // 154: ldc2_w 6304920747554766290
      // 157: lload 3
      // 158: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: lconst_1
      // 15e: lload 3
      // 15f: lcmp
      // 160: ifgt 1dc
      // 163: aload 20
      // 165: ifnull 1dc
      // 168: goto 175
      // 16b: ldc2_w 6303718583380910565
      // 16e: lload 3
      // 16f: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: ifne 1da
      // 178: goto 185
      // 17b: ldc2_w 6303718583380910565
      // 17e: lload 3
      // 17f: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: new java/lang/AssertionError
      // 188: dup
      // 189: aload 7
      // 18b: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 18e: iload 6
      // 190: iload 2
      // 191: istore 24
      // 193: istore 25
      // 195: astore 26
      // 197: sipush 3290
      // 19a: ldc2_w 3482567655629233624
      // 19d: lload 3
      // 19e: lxor
      // 19f: invokedynamic j (IJ)Ljava/lang/String; bsm=a/f4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: aload 26
      // 1a6: sipush 14802
      // 1a9: ldc2_w 7374437273015363793
      // 1ac: lload 3
      // 1ad: lxor
      // 1ae: invokedynamic j (IJ)Ljava/lang/String; bsm=a/f4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: iload 25
      // 1b5: sipush 22823
      // 1b8: ldc2_w 1188450228002408486
      // 1bb: lload 3
      // 1bc: lxor
      // 1bd: invokedynamic j (IJ)Ljava/lang/String; bsm=a/f4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: iload 24
      // 1c4: sipush 24278
      // 1c7: ldc2_w 356307770189696982
      // 1ca: lload 3
      // 1cb: lxor
      // 1cc: invokedynamic j (IJ)Ljava/lang/String; bsm=a/f4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // 1d6: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 1d9: athrow
      // 1da: iload 22
      // 1dc: ifeq 1ee
      // 1df: aload 21
      // 1e1: goto 235
      // 1e4: ldc2_w 6303718583380910565
      // 1e7: lload 3
      // 1e8: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: aload 0
      // 1ef: getfield a/f4.T La/oa;
      // 1f2: aload 7
      // 1f4: iload 6
      // 1f6: aload 0
      // 1f7: getfield a/f4.y I
      // 1fa: lload 16
      // 1fc: dup2_x1
      // 1fd: pop2
      // 1fe: aload 0
      // 1ff: getfield a/f4.X I
      // 202: bipush 5
      // 203: anewarray 4
      // 206: dup_x1
      // 207: swap
      // 208: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 20b: bipush 4
      // 20c: swap
      // 20d: aastore
      // 20e: dup_x1
      // 20f: swap
      // 210: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 213: bipush 3
      // 214: swap
      // 215: aastore
      // 216: dup_x2
      // 217: dup_x2
      // 218: pop
      // 219: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21c: bipush 2
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x1
      // 220: swap
      // 221: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 224: bipush 1
      // 225: swap
      // 226: aastore
      // 227: dup_x1
      // 228: swap
      // 229: bipush 0
      // 22a: swap
      // 22b: aastore
      // 22c: ldc2_w 6303351055945373085
      // 22f: lload 3
      // 230: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ay; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: astore 23
      // 237: aload 23
      // 239: aload 0
      // 23a: getfield a/f4.S [I
      // 23d: lload 18
      // 23f: iload 6
      // 241: iload 2
      // 242: iload 6
      // 244: isub
      // 245: bipush 4
      // 246: anewarray 4
      // 249: dup_x1
      // 24a: swap
      // 24b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24e: bipush 3
      // 24f: swap
      // 250: aastore
      // 251: dup_x1
      // 252: swap
      // 253: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 256: bipush 2
      // 257: swap
      // 258: aastore
      // 259: dup_x2
      // 25a: dup_x2
      // 25b: pop
      // 25c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25f: bipush 1
      // 260: swap
      // 261: aastore
      // 262: dup_x1
      // 263: swap
      // 264: bipush 0
      // 265: swap
      // 266: aastore
      // 267: ldc2_w 6297190717233549387
      // 26a: lload 3
      // 26b: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: aload 23
      // 272: aload 5
      // 274: bipush 1
      // 275: anewarray 4
      // 278: dup_x1
      // 279: swap
      // 27a: bipush 0
      // 27b: swap
      // 27c: aastore
      // 27d: ldc2_w 6304333431437535816
      // 280: lload 3
      // 281: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: aload 0
      // 287: iload 6
      // 289: iload 2
      // 28a: lload 10
      // 28c: aload 5
      // 28e: bipush 4
      // 28f: anewarray 4
      // 292: dup_x1
      // 293: swap
      // 294: bipush 3
      // 295: swap
      // 296: aastore
      // 297: dup_x2
      // 298: dup_x2
      // 299: pop
      // 29a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29d: bipush 2
      // 29e: swap
      // 29f: aastore
      // 2a0: dup_x1
      // 2a1: swap
      // 2a2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a5: bipush 1
      // 2a6: swap
      // 2a7: aastore
      // 2a8: dup_x1
      // 2a9: swap
      // 2aa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ad: bipush 0
      // 2ae: swap
      // 2af: aastore
      // 2b0: ldc2_w 6303477024971511150
      // 2b3: lload 3
      // 2b4: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: aload 0
      // 2ba: iload 6
      // 2bc: aload 5
      // 2be: invokeinterface java/lang/CharSequence.length ()I 1
      // 2c3: iadd
      // 2c4: putfield a/f4.X I
      // 2c7: aload 0
      // 2c8: aload 0
      // 2c9: getfield a/f4.X I
      // 2cc: putfield a/f4.y I
      // 2cf: aload 23
      // 2d1: aload 0
      // 2d2: getfield a/f4.y I
      // 2d5: aload 0
      // 2d6: getfield a/f4.X I
      // 2d9: bipush 2
      // 2da: anewarray 4
      // 2dd: dup_x1
      // 2de: swap
      // 2df: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2e2: bipush 1
      // 2e3: swap
      // 2e4: aastore
      // 2e5: dup_x1
      // 2e6: swap
      // 2e7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ea: bipush 0
      // 2eb: swap
      // 2ec: aastore
      // 2ed: ldc2_w 6304346002538640095
      // 2f0: lload 3
      // 2f1: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: return
      // try (80 -> 84): 85 java/lang/IllegalArgumentException
      // try (90 -> 112): 113 java/lang/IllegalArgumentException
      // try (121 -> 125): 126 java/lang/IllegalArgumentException
      // try (124 -> 133): 134 java/lang/IllegalArgumentException
      // try (130 -> 139): 140 java/lang/IllegalArgumentException
      // try (138 -> 190): 191 java/lang/IllegalArgumentException
      // try (144 -> 196): 197 java/lang/IllegalArgumentException
      // try (237 -> 240): 240 java/lang/IllegalArgumentException
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void r(Object[] var1) {
      int var5 = (Integer)var1[1];
      CharSequence var2 = (CharSequence)var1[3];
      int var6 = (Integer)var1[0];
      long var3 = (Long)var1[2];
      var3 = a ^ var3;
      long var7 = var3 ^ 99559512322878L;
      String var10000 = c<"n">(-9218127413348444804L, var3);
      int var10 = var2.length();
      String var9 = var10000;
      int var11 = this.Q - (var5 - var6) + var10;

      label64: {
         label63: {
            try {
               if (var9 == null) {
                  break label64;
               }

               if (var11 <= this.S.length) {
                  break label63;
               }
            } catch (IllegalArgumentException var16) {
               throw c<"n">(var16, -9216893300987300215L, var3);
            }

            int[] var12 = Arrays.copyOf(this.S, Math.max(var11, this.S.length << 1));
            Arrays.fill(this.S, 0);
            this.S = var12;
         }

         System.arraycopy(this.S, var5, this.S, var6 + var10, this.Q - var5);
      }

      int var18 = 0;

      label54:
      while (var18 < var10) {
         try {
            this.S[var6 + var18] = var2.charAt(var18);
         } catch (IllegalArgumentException var13) {
            throw c<"n">(var13, -9216893300987300215L, var3);
         }

         do {
            try {
               if (var3 >= 0L) {
                  if (var9 == null) {
                     return;
                  }

                  var18++;
               }

               if (var9 != null) {
                  continue label54;
               }
            } catch (IllegalArgumentException var15) {
               throw c<"n">(var15, -9216893300987300215L, var3);
            }
         } while (var3 <= 0L);
         break;
      }

      try {
         if (var11 < this.Q) {
            Arrays.fill(this.S, var11, this.Q, 0);
         }
      } catch (IllegalArgumentException var14) {
         throw c<"n">(var14, -9216893300987300215L, var3);
      }

      this.Q = var11;
      this.l++;
      c<"ß">(this, new Object[]{var7}, -9218733156220010275L, var3);
   }

   private void U(Object[] param1) {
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
      // 0c: getstatic a/f4.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 7758196570058833604
      // 15: lload 2
      // 16: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: bipush 0
      // 1c: istore 5
      // 1e: bipush 0
      // 1f: istore 6
      // 21: astore 4
      // 23: iload 6
      // 25: aload 0
      // 26: getfield a/f4.Q I
      // 29: if_icmpge a1
      // 2c: aload 4
      // 2e: ifnull b8
      // 31: iload 5
      // 33: aload 4
      // 35: ifnull 9a
      // 38: goto 45
      // 3b: ldc2_w 7759424222789147953
      // 3e: lload 2
      // 3f: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: bipush 1
      // 46: iadd
      // 47: aload 0
      // 48: getfield a/f4.V [I
      // 4b: arraylength
      // 4c: if_icmpne 7b
      // 4f: goto 5c
      // 52: ldc2_w 7759424222789147953
      // 55: lload 2
      // 56: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: aload 0
      // 5e: getfield a/f4.V [I
      // 61: aload 0
      // 62: getfield a/f4.V [I
      // 65: arraylength
      // 66: bipush 1
      // 67: ishl
      // 68: invokestatic java/util/Arrays.copyOf ([II)[I
      // 6b: putfield a/f4.V [I
      // 6e: goto 7b
      // 71: ldc2_w 7759424222789147953
      // 74: lload 2
      // 75: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 0
      // 7c: getfield a/f4.V [I
      // 7f: iload 5
      // 81: iinc 5 1
      // 84: iload 6
      // 86: iastore
      // 87: aload 0
      // 88: getfield a/f4.S [I
      // 8b: iload 6
      // 8d: aload 0
      // 8e: getfield a/f4.Q I
      // 91: ldc2_w 7758114210506941024
      // 94: lload 2
      // 95: invokedynamic n (Ljava/lang/Object;IIJJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: istore 6
      // 9c: aload 4
      // 9e: ifnonnull 23
      // a1: aload 0
      // a2: getfield a/f4.V [I
      // a5: iload 5
      // a7: aload 0
      // a8: getfield a/f4.Q I
      // ab: lconst_1
      // ac: lload 2
      // ad: lcmp
      // ae: ifge 91
      // b1: iastore
      // b2: aload 0
      // b3: iload 5
      // b5: putfield a/f4.w I
      // b8: return
      // try (24 -> 29): 30 java/lang/IllegalArgumentException
      // try (26 -> 40): 41 java/lang/IllegalArgumentException
      // try (34 -> 55): 56 java/lang/IllegalArgumentException
   }

   private int L(Object[] param1) {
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
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Boolean
      // 012: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 015: istore 3
      // 016: pop
      // 017: getstatic a/f4.a J
      // 01a: lload 4
      // 01c: lxor
      // 01d: lstore 4
      // 01f: lload 4
      // 021: dup2
      // 022: ldc2_w 98747051424692
      // 025: lxor
      // 026: lstore 6
      // 028: dup2
      // 029: ldc2_w 56403074990966
      // 02c: lxor
      // 02d: lstore 8
      // 02f: dup2
      // 030: ldc2_w 132270467799134
      // 033: lxor
      // 034: lstore 10
      // 036: dup2
      // 037: ldc2_w 124085123199168
      // 03a: lxor
      // 03b: lstore 12
      // 03d: pop2
      // 03e: ldc2_w -4024348612385956536
      // 041: lload 4
      // 043: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: astore 14
      // 04a: ldc2_w -4017266577276321653
      // 04d: lload 4
      // 04f: invokedynamic å (JJ)[I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: aload 1
      // 055: bipush 0
      // 056: aaload
      // 057: checkcast a/M_
      // 05a: invokevirtual a/M_.ordinal ()I
      // 05d: iaload
      // 05e: aload 14
      // 060: ifnull 187
      // 063: tableswitch 36 1 3 57 175 291
      // 07c: ldc2_w -4025371617289027907
      // 07f: lload 4
      // 081: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: new java/lang/MatchException
      // 08a: dup
      // 08b: aconst_null
      // 08c: aconst_null
      // 08d: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 090: athrow
      // 091: ldc2_w -4025371617289027907
      // 094: lload 4
      // 096: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: iload 3
      // 09d: aload 14
      // 09f: ifnull 10f
      // 0a2: ifeq 0e7
      // 0a5: goto 0b3
      // 0a8: ldc2_w -4025371617289027907
      // 0ab: lload 4
      // 0ad: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: aload 0
      // 0b5: getfield a/f4.X I
      // 0b8: lload 12
      // 0ba: bipush 2
      // 0bb: anewarray 4
      // 0be: dup_x2
      // 0bf: dup_x2
      // 0c0: pop
      // 0c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c4: bipush 1
      // 0c5: swap
      // 0c6: aastore
      // 0c7: dup_x1
      // 0c8: swap
      // 0c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cc: bipush 0
      // 0cd: swap
      // 0ce: aastore
      // 0cf: ldc2_w -4024042461466840984
      // 0d2: lload 4
      // 0d4: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: goto 1b3
      // 0dc: ldc2_w -4025371617289027907
      // 0df: lload 4
      // 0e1: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: aload 0
      // 0e8: aload 0
      // 0e9: getfield a/f4.X I
      // 0ec: lload 10
      // 0ee: dup2_x1
      // 0ef: pop2
      // 0f0: bipush 2
      // 0f1: anewarray 4
      // 0f4: dup_x1
      // 0f5: swap
      // 0f6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f9: bipush 1
      // 0fa: swap
      // 0fb: aastore
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 102: bipush 0
      // 103: swap
      // 104: aastore
      // 105: ldc2_w -4017550951955527735
      // 108: lload 4
      // 10a: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: goto 1b3
      // 112: iload 3
      // 113: aload 14
      // 115: ifnull 183
      // 118: ifeq 15d
      // 11b: goto 129
      // 11e: ldc2_w -4025371617289027907
      // 121: lload 4
      // 123: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 0
      // 12a: aload 0
      // 12b: getfield a/f4.X I
      // 12e: lload 6
      // 130: bipush 2
      // 131: anewarray 4
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13a: bipush 1
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x1
      // 13e: swap
      // 13f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: ldc2_w -4025237631719033137
      // 148: lload 4
      // 14a: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: goto 1b3
      // 152: ldc2_w -4025371617289027907
      // 155: lload 4
      // 157: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: aload 0
      // 15e: aload 0
      // 15f: getfield a/f4.X I
      // 162: lload 8
      // 164: bipush 2
      // 165: anewarray 4
      // 168: dup_x2
      // 169: dup_x2
      // 16a: pop
      // 16b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16e: bipush 1
      // 16f: swap
      // 170: aastore
      // 171: dup_x1
      // 172: swap
      // 173: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 176: bipush 0
      // 177: swap
      // 178: aastore
      // 179: ldc2_w -4024465535889688416
      // 17c: lload 4
      // 17e: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: goto 1b3
      // 186: iload 3
      // 187: aload 14
      // 189: ifnull 1af
      // 18c: ifeq 1b2
      // 18f: goto 19d
      // 192: ldc2_w -4025371617289027907
      // 195: lload 4
      // 197: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: aload 0
      // 19e: getfield a/f4.Q I
      // 1a1: goto 1af
      // 1a4: ldc2_w -4025371617289027907
      // 1a7: lload 4
      // 1a9: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: goto 1b3
      // 1b2: bipush 0
      // 1b3: ireturn
      // try (40 -> 52): 52 java/lang/IllegalArgumentException
      // try (51 -> 62): 62 java/lang/IllegalArgumentException
      // try (66 -> 70): 71 java/lang/IllegalArgumentException
      // try (69 -> 98): 98 java/lang/IllegalArgumentException
      // try (127 -> 131): 132 java/lang/IllegalArgumentException
      // try (130 -> 159): 159 java/lang/IllegalArgumentException
      // try (187 -> 190): 191 java/lang/IllegalArgumentException
      // try (189 -> 197): 198 java/lang/IllegalArgumentException
   }

   private int Z(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: getstatic a/f4.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 105667355811816
      // 022: lxor
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w 128372664488946
      // 029: lxor
      // 02a: lstore 7
      // 02c: pop2
      // 02d: ldc2_w -6119089687215309190
      // 030: lload 2
      // 031: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: iload 4
      // 038: istore 10
      // 03a: astore 9
      // 03c: iload 10
      // 03e: aload 9
      // 040: ifnull 109
      // 043: aload 0
      // 044: getfield a/f4.Q I
      // 047: if_icmpge 101
      // 04a: goto 057
      // 04d: ldc2_w -6120104042201064049
      // 050: lload 2
      // 051: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 0
      // 058: lload 5
      // 05a: iload 10
      // 05c: bipush 2
      // 05d: anewarray 4
      // 060: dup_x1
      // 061: swap
      // 062: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 065: bipush 1
      // 066: swap
      // 067: aastore
      // 068: dup_x2
      // 069: dup_x2
      // 06a: pop
      // 06b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06e: bipush 0
      // 06f: swap
      // 070: aastore
      // 071: ldc2_w -6121228353502976589
      // 074: lload 2
      // 075: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: istore 11
      // 07c: iload 10
      // 07e: aload 0
      // 07f: getfield a/f4.Q I
      // 082: if_icmpge 101
      // 085: aload 0
      // 086: lload 5
      // 088: iload 10
      // 08a: bipush 2
      // 08b: anewarray 4
      // 08e: dup_x1
      // 08f: swap
      // 090: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 093: bipush 1
      // 094: swap
      // 095: aastore
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09c: bipush 0
      // 09d: swap
      // 09e: aastore
      // 09f: ldc2_w -6121228353502976589
      // 0a2: lload 2
      // 0a3: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: aload 9
      // 0aa: lload 2
      // 0ab: lconst_1
      // 0ac: lcmp
      // 0ad: ifle 0b5
      // 0b0: ifnull 109
      // 0b3: aload 9
      // 0b5: ifnull 109
      // 0b8: goto 0c5
      // 0bb: ldc2_w -6120104042201064049
      // 0be: lload 2
      // 0bf: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: iload 11
      // 0c7: if_icmpne 101
      // 0ca: goto 0d7
      // 0cd: ldc2_w -6120104042201064049
      // 0d0: lload 2
      // 0d1: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 0
      // 0d8: iload 10
      // 0da: lload 7
      // 0dc: bipush 2
      // 0dd: anewarray 4
      // 0e0: dup_x2
      // 0e1: dup_x2
      // 0e2: pop
      // 0e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e6: bipush 1
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ee: bipush 0
      // 0ef: swap
      // 0f0: aastore
      // 0f1: ldc2_w -6118774888379559078
      // 0f4: lload 2
      // 0f5: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: istore 10
      // 0fc: aload 9
      // 0fe: ifnonnull 07c
      // 101: lconst_1
      // 102: lload 2
      // 103: lcmp
      // 104: ifge 191
      // 107: iload 10
      // 109: aload 0
      // 10a: getfield a/f4.Q I
      // 10d: if_icmpge 191
      // 110: aload 0
      // 111: lload 5
      // 113: iload 10
      // 115: bipush 2
      // 116: anewarray 4
      // 119: dup_x1
      // 11a: swap
      // 11b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11e: bipush 1
      // 11f: swap
      // 120: aastore
      // 121: dup_x2
      // 122: dup_x2
      // 123: pop
      // 124: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 127: bipush 0
      // 128: swap
      // 129: aastore
      // 12a: ldc2_w -6121228353502976589
      // 12d: lload 2
      // 12e: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: aload 9
      // 135: ifnull 199
      // 138: goto 145
      // 13b: ldc2_w -6120104042201064049
      // 13e: lload 2
      // 13f: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: aload 9
      // 147: ifnull 199
      // 14a: goto 157
      // 14d: ldc2_w -6120104042201064049
      // 150: lload 2
      // 151: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: ifne 191
      // 15a: goto 167
      // 15d: ldc2_w -6120104042201064049
      // 160: lload 2
      // 161: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: aload 0
      // 168: iload 10
      // 16a: lload 7
      // 16c: bipush 2
      // 16d: anewarray 4
      // 170: dup_x2
      // 171: dup_x2
      // 172: pop
      // 173: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 176: bipush 1
      // 177: swap
      // 178: aastore
      // 179: dup_x1
      // 17a: swap
      // 17b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17e: bipush 0
      // 17f: swap
      // 180: aastore
      // 181: ldc2_w -6118774888379559078
      // 184: lload 2
      // 185: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: istore 10
      // 18c: aload 9
      // 18e: ifnonnull 101
      // 191: lload 2
      // 192: lconst_1
      // 193: lcmp
      // 194: ifle 110
      // 197: iload 10
      // 199: ireturn
      // try (34 -> 40): 41 java/lang/IllegalArgumentException
      // try (71 -> 100): 101 java/lang/IllegalArgumentException
      // try (98 -> 107): 108 java/lang/IllegalArgumentException
      // try (141 -> 167): 168 java/lang/IllegalArgumentException
      // try (144 -> 174): 175 java/lang/IllegalArgumentException
      // try (172 -> 180): 181 java/lang/IllegalArgumentException
   }

   private int M(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: pop
      // 016: getstatic a/f4.a J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 11654710880042
      // 021: lxor
      // 022: lstore 5
      // 024: dup2
      // 025: ldc2_w 25101186417582
      // 028: lxor
      // 029: lstore 7
      // 02b: pop2
      // 02c: ldc2_w 6041238990082115256
      // 02f: lload 3
      // 030: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: iload 2
      // 036: istore 10
      // 038: astore 9
      // 03a: iload 10
      // 03c: ifle 0dc
      // 03f: aload 0
      // 040: aload 9
      // 042: ifnull 0fa
      // 045: aload 0
      // 046: lload 7
      // 048: iload 10
      // 04a: bipush 2
      // 04b: anewarray 4
      // 04e: dup_x1
      // 04f: swap
      // 050: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 053: bipush 1
      // 054: swap
      // 055: aastore
      // 056: dup_x2
      // 057: dup_x2
      // 058: pop
      // 059: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05c: bipush 0
      // 05d: swap
      // 05e: aastore
      // 05f: ldc2_w 6038944647372020793
      // 062: lload 3
      // 063: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: lload 5
      // 06a: dup2_x1
      // 06b: pop2
      // 06c: bipush 2
      // 06d: anewarray 4
      // 070: dup_x1
      // 071: swap
      // 072: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 075: bipush 1
      // 076: swap
      // 077: aastore
      // 078: dup_x2
      // 079: dup_x2
      // 07a: pop
      // 07b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07e: bipush 0
      // 07f: swap
      // 080: aastore
      // 081: ldc2_w 6039166286187208049
      // 084: lload 3
      // 085: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: lconst_0
      // 08b: lload 3
      // 08c: lcmp
      // 08d: ifge 0e4
      // 090: aload 9
      // 092: ifnull 0e4
      // 095: goto 0a2
      // 098: ldc2_w 6040293913212724557
      // 09b: lload 3
      // 09c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: ifne 0dc
      // 0a5: goto 0b2
      // 0a8: ldc2_w 6040293913212724557
      // 0ab: lload 3
      // 0ac: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aload 0
      // 0b3: lload 7
      // 0b5: iload 10
      // 0b7: bipush 2
      // 0b8: anewarray 4
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c0: bipush 1
      // 0c1: swap
      // 0c2: aastore
      // 0c3: dup_x2
      // 0c4: dup_x2
      // 0c5: pop
      // 0c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c9: bipush 0
      // 0ca: swap
      // 0cb: aastore
      // 0cc: ldc2_w 6038944647372020793
      // 0cf: lload 3
      // 0d0: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: istore 10
      // 0d7: aload 9
      // 0d9: ifnonnull 03a
      // 0dc: lload 3
      // 0dd: lconst_1
      // 0de: lcmp
      // 0df: iflt 1e5
      // 0e2: iload 10
      // 0e4: aload 9
      // 0e6: ifnull 1e7
      // 0e9: ifle 1e5
      // 0ec: goto 0f9
      // 0ef: ldc2_w 6040293913212724557
      // 0f2: lload 3
      // 0f3: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 0
      // 0fa: aload 0
      // 0fb: lload 7
      // 0fd: iload 10
      // 0ff: bipush 2
      // 100: anewarray 4
      // 103: dup_x1
      // 104: swap
      // 105: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 108: bipush 1
      // 109: swap
      // 10a: aastore
      // 10b: dup_x2
      // 10c: dup_x2
      // 10d: pop
      // 10e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 111: bipush 0
      // 112: swap
      // 113: aastore
      // 114: ldc2_w 6038944647372020793
      // 117: lload 3
      // 118: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: lload 5
      // 11f: dup2_x1
      // 120: pop2
      // 121: bipush 2
      // 122: anewarray 4
      // 125: dup_x1
      // 126: swap
      // 127: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12a: bipush 1
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x2
      // 12e: dup_x2
      // 12f: pop
      // 130: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 133: bipush 0
      // 134: swap
      // 135: aastore
      // 136: ldc2_w 6039166286187208049
      // 139: lload 3
      // 13a: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: istore 11
      // 141: iload 10
      // 143: ifle 1e5
      // 146: aload 0
      // 147: aload 0
      // 148: lload 7
      // 14a: iload 10
      // 14c: bipush 2
      // 14d: anewarray 4
      // 150: dup_x1
      // 151: swap
      // 152: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 155: bipush 1
      // 156: swap
      // 157: aastore
      // 158: dup_x2
      // 159: dup_x2
      // 15a: pop
      // 15b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15e: bipush 0
      // 15f: swap
      // 160: aastore
      // 161: ldc2_w 6038944647372020793
      // 164: lload 3
      // 165: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: lload 5
      // 16c: dup2_x1
      // 16d: pop2
      // 16e: bipush 2
      // 16f: anewarray 4
      // 172: dup_x1
      // 173: swap
      // 174: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 177: bipush 1
      // 178: swap
      // 179: aastore
      // 17a: dup_x2
      // 17b: dup_x2
      // 17c: pop
      // 17d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 180: bipush 0
      // 181: swap
      // 182: aastore
      // 183: ldc2_w 6039166286187208049
      // 186: lload 3
      // 187: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: aload 9
      // 18e: lconst_0
      // 18f: lload 3
      // 190: lcmp
      // 191: ifge 199
      // 194: ifnull 1e7
      // 197: aload 9
      // 199: ifnull 1e7
      // 19c: goto 1a9
      // 19f: ldc2_w 6040293913212724557
      // 1a2: lload 3
      // 1a3: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: iload 11
      // 1ab: if_icmpne 1e5
      // 1ae: goto 1bb
      // 1b1: ldc2_w 6040293913212724557
      // 1b4: lload 3
      // 1b5: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: aload 0
      // 1bc: lload 7
      // 1be: iload 10
      // 1c0: bipush 2
      // 1c1: anewarray 4
      // 1c4: dup_x1
      // 1c5: swap
      // 1c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c9: bipush 1
      // 1ca: swap
      // 1cb: aastore
      // 1cc: dup_x2
      // 1cd: dup_x2
      // 1ce: pop
      // 1cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d2: bipush 0
      // 1d3: swap
      // 1d4: aastore
      // 1d5: ldc2_w 6038944647372020793
      // 1d8: lload 3
      // 1d9: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: istore 10
      // 1e0: aload 9
      // 1e2: ifnonnull 141
      // 1e5: iload 10
      // 1e7: ireturn
      // try (36 -> 87): 88 java/lang/IllegalArgumentException
      // try (39 -> 93): 94 java/lang/IllegalArgumentException
      // try (127 -> 130): 131 java/lang/IllegalArgumentException
      // try (181 -> 232): 233 java/lang/IllegalArgumentException
      // try (230 -> 239): 240 java/lang/IllegalArgumentException
   }

   private int v(Object[] param1) {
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
      // 0c: getstatic a/f4.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -1406638659490334444
      // 15: lload 2
      // 16: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/f4.S [I
      // 1f: aload 1
      // 20: bipush 1
      // 21: aaload
      // 22: checkcast java/lang/Integer
      // 25: invokevirtual java/lang/Integer.intValue ()I
      // 28: aload 0
      // 29: getfield a/f4.Q I
      // 2c: ldc2_w -1407862684767758931
      // 2f: lload 2
      // 30: invokedynamic n (Ljava/lang/Object;IIJJ)I bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: istore 6
      // 37: astore 5
      // 39: iload 6
      // 3b: aload 5
      // 3d: ifnull 96
      // 40: invokestatic java/lang/Character.isWhitespace (I)Z
      // 43: lload 2
      // 44: lconst_1
      // 45: lcmp
      // 46: iflt 89
      // 49: ifne 88
      // 4c: goto 59
      // 4f: ldc2_w -1405342974634288415
      // 52: lload 2
      // 53: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: iload 6
      // 5b: aload 5
      // 5d: ifnull b6
      // 60: goto 6d
      // 63: ldc2_w -1405342974634288415
      // 66: lload 2
      // 67: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: invokestatic java/lang/Character.isSpaceChar (I)Z
      // 70: ldc2_w -5665943789035246394
      // 73: lload 2
      // 74: lcmp
      // 75: ifgt 99
      // 78: ifeq 97
      // 7b: goto 88
      // 7e: ldc2_w -1405342974634288415
      // 81: lload 2
      // 82: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: bipush 0
      // 89: goto 96
      // 8c: ldc2_w -1405342974634288415
      // 8f: lload 2
      // 90: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: ireturn
      // 97: iload 6
      // 99: lload 2
      // 9a: ldc2_w -6588954520942698170
      // 9d: lcmp
      // 9e: iflt a9
      // a1: aload 5
      // a3: ifnull ba
      // a6: invokestatic java/lang/Character.isLetterOrDigit (I)Z
      // a9: goto b6
      // ac: ldc2_w -1405342974634288415
      // af: lload 2
      // b0: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: ifeq bd
      // b9: bipush 1
      // ba: goto be
      // bd: bipush 2
      // be: ireturn
      // try (29 -> 38): 39 java/lang/IllegalArgumentException
      // try (32 -> 46): 47 java/lang/IllegalArgumentException
      // try (43 -> 57): 58 java/lang/IllegalArgumentException
      // try (51 -> 63): 64 java/lang/IllegalArgumentException
      // try (69 -> 77): 78 java/lang/IllegalArgumentException
   }

   private int x(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/f4.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w 2333015566683141390
      // 20: lload 2
      // 21: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 0
      // 27: getfield a/f4.V [I
      // 2a: bipush 0
      // 2b: aload 0
      // 2c: getfield a/f4.w I
      // 2f: bipush 1
      // 30: iadd
      // 31: iload 4
      // 33: invokestatic java/util/Arrays.binarySearch ([IIII)I
      // 36: istore 6
      // 38: astore 5
      // 3a: getstatic a/f4.C Z
      // 3d: aload 5
      // 3f: ifnull ac
      // 42: ifne 9c
      // 45: goto 52
      // 48: ldc2_w 2334321293042702075
      // 4b: lload 2
      // 4c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: iload 6
      // 54: aload 5
      // 56: ifnull ac
      // 59: goto 66
      // 5c: ldc2_w 2334321293042702075
      // 5f: lload 2
      // 60: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: ifge 9c
      // 69: goto 76
      // 6c: ldc2_w 2334321293042702075
      // 6f: lload 2
      // 70: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: new java/lang/AssertionError
      // 79: dup
      // 7a: iload 4
      // 7c: sipush 28388
      // 7f: ldc2_w 5619703579322550525
      // 82: lload 2
      // 83: lxor
      // 84: invokedynamic j (IJ)Ljava/lang/String; bsm=a/f4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: invokedynamic makeConcatWithConstants (ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 8e: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 91: athrow
      // 92: ldc2_w 2334321293042702075
      // 95: lload 2
      // 96: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: aload 0
      // 9d: getfield a/f4.V [I
      // a0: iload 6
      // a2: bipush 1
      // a3: iadd
      // a4: aload 0
      // a5: getfield a/f4.w I
      // a8: invokestatic java/lang/Math.min (II)I
      // ab: iaload
      // ac: ireturn
      // try (32 -> 36): 37 java/lang/IllegalArgumentException
      // try (35 -> 44): 45 java/lang/IllegalArgumentException
      // try (41 -> 50): 51 java/lang/IllegalArgumentException
      // try (49 -> 66): 66 java/lang/IllegalArgumentException
   }

   private int K(Object[] param1) {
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
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: getstatic a/f4.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w -3963587847594369648
      // 1f: lload 3
      // 20: invokedynamic n (JJ)Ljava/lang/String; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 0
      // 26: getfield a/f4.V [I
      // 29: bipush 0
      // 2a: aload 0
      // 2b: getfield a/f4.w I
      // 2e: bipush 1
      // 2f: iadd
      // 30: iload 2
      // 31: invokestatic java/util/Arrays.binarySearch ([IIII)I
      // 34: istore 6
      // 36: astore 5
      // 38: getstatic a/f4.C Z
      // 3b: aload 5
      // 3d: ifnull a6
      // 40: ifne 99
      // 43: goto 50
      // 46: ldc2_w -3964535123487015323
      // 49: lload 3
      // 4a: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: iload 6
      // 52: aload 5
      // 54: ifnull a6
      // 57: goto 64
      // 5a: ldc2_w -3964535123487015323
      // 5d: lload 3
      // 5e: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: ifge 99
      // 67: goto 74
      // 6a: ldc2_w -3964535123487015323
      // 6d: lload 3
      // 6e: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: new java/lang/AssertionError
      // 77: dup
      // 78: iload 2
      // 79: sipush 28388
      // 7c: ldc2_w 5619711921332478051
      // 7f: lload 3
      // 80: lxor
      // 81: invokedynamic j (IJ)Ljava/lang/String; bsm=a/f4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: invokedynamic makeConcatWithConstants (ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 8b: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 8e: athrow
      // 8f: ldc2_w -3964535123487015323
      // 92: lload 3
      // 93: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: aload 0
      // 9a: getfield a/f4.V [I
      // 9d: iload 6
      // 9f: bipush 1
      // a0: isub
      // a1: bipush 0
      // a2: invokestatic java/lang/Math.max (II)I
      // a5: iaload
      // a6: ireturn
      // try (32 -> 36): 37 java/lang/IllegalArgumentException
      // try (35 -> 44): 45 java/lang/IllegalArgumentException
      // try (41 -> 50): 51 java/lang/IllegalArgumentException
      // try (49 -> 66): 66 java/lang/IllegalArgumentException
   }

   private int g(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      var3 = a ^ var3;
      String var10000 = c<"n">(-2769827079496200991L, var3);
      int var6 = Math.clamp(var2, 0, this.Q);
      String var5 = var10000;
      int var7 = Arrays.binarySearch(this.V, 0, this.w + 1, var6);

      try {
         if (var5 == null) {
            return var7;
         }

         if (var7 >= 0) {
            return var6;
         }
      } catch (IllegalArgumentException var8) {
         throw c<"n">(var8, -2771335106328711404L, var3);
      }

      return this.V[-var7 - 2];
   }

   static {
      b();
      long var11 = a ^ 61935077291012L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "Á$ô)7\"\u008bV±¥ämÆ\u0004Ò0º:\u0017ý³õE\u001a\u009b?C!h¦\u0003t\u0010Ã\u0095\u0094Ì¼³6 +!?\u009di°P×\u0010#Þµ2DB.n¤û\u001a.§\u0019\u0018ý";
      int var19 = "Á$ô)7\"\u008bV±¥ämÆ\u0004Ò0º:\u0017ý³õE\u001a\u009b?C!h¦\u0003t\u0010Ã\u0095\u0094Ì¼³6 +!?\u009di°P×\u0010#Þµ2DB.n¤û\u001a.§\u0019\u0018ý"
         .length();
      char var16 = ' ';
      int var25 = -1;

      label69:
      while (true) {
         String var26 = var17.substring(++var25, var25 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var26.getBytes("ISO-8859-1"));
            String var38 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var38;
                  if ((var25 += var16) >= var19) {
                     b = var20;
                     c = new ConcurrentHashMap();
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[13];
                     int var3 = 0;
                     String var4 = "ºCû\u0010ìZ\u0019ÿòÔ\u0011@\\ç¬Ð¶5z¥g\u008b(ÙuËD\u0006)\u0080*Ó%5ü\u00ad\u009eG\u00969\u00ad¯<´»\u0099QÄÞ×nÓ\n¯eq- vÎ\u009a¸GØvì6òýWÙÉ1t5\u009dý\u007f£Un^J\u009e+»\u0017\u0001";
                     int var5 = "ºCû\u0010ìZ\u0019ÿòÔ\u0011@\\ç¬Ð¶5z¥g\u008b(ÙuËD\u0006)\u0080*Ó%5ü\u00ad\u009eG\u00969\u00ad¯<´»\u0099QÄÞ×nÓ\n¯eq- vÎ\u009a¸GØvì6òýWÙÉ1t5\u009dý\u007f£Un^J\u009e+»\u0017\u0001"
                        .length();
                     byte var2 = 0;

                     label51:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var29 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var29[var10001] = var47;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    e = b<"f">(17837, var11 ^ 2267727081250352185L);
                                    E = b<"f">(21356, var11 ^ 1992870281746414320L);
                                    i = b<"f">(20489, var11 ^ 8738162349856487830L);
                                    N = b<"f">(23206, var11 ^ 6187340384536359728L);

                                    label40: {
                                       try {
                                          if (!f4.class.desiredAssertionStatus()) {
                                             var30 = true;
                                             break label40;
                                          }
                                       } catch (IllegalArgumentException var22) {
                                          throw a(var22);
                                       }

                                       var30 = false;
                                    }

                                    C = var30;
                                    return;
                                 }
                                 break;
                              default:
                                 var29[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label51;
                                 }

                                 var4 = "ü\u0096x0¡\u008c=\u0012\u0090\u0019R\u0082\u0095Ý@L";
                                 var5 = "ü\u0096x0¡\u008c=\u0012\u0090\u0019R\u0082\u0095Ý@L".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var29 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var25);
                  break;
               default:
                  var20[var18++] = var38;
                  if ((var25 += var16) < var19) {
                     var16 = var17.charAt(var25);
                     continue label69;
                  }

                  var17 = "¤\u0007UÿÈ\u0081\u0018ò\u0002\b\u0004\u009c=;\u0092À\u008a2û\u0012ÁùWó\u0001].P\u0091o-F\u009f\u0091:snþ\u0016\u009fËìFÐQ\u001aq3½iÉ\u000e¤§Ã\u009a\u007f2ÀÜè9ömöK¦\u0096¦§A\n@\u008b\u0013U%\u00ad\u0005$K\u008b\u009dÜ\u008f\u0096·þÙÆÃnÖ\u0089¼1^èêÖW\b\n^\u001b7uYÿUAd<ºûàW\u008d÷\u0012Ê¸×e\\è\u0095¥)Ã\"ÆÏKÂéÌ";
                  var19 = "¤\u0007UÿÈ\u0081\u0018ò\u0002\b\u0004\u009c=;\u0092À\u008a2û\u0012ÁùWó\u0001].P\u0091o-F\u009f\u0091:snþ\u0016\u009fËìFÐQ\u001aq3½iÉ\u000e¤§Ã\u009a\u007f2ÀÜè9ömöK¦\u0096¦§A\n@\u008b\u0013U%\u00ad\u0005$K\u008b\u009dÜ\u008f\u0096·þÙÆÃnÖ\u0089¼1^èêÖW\b\n^\u001b7uYÿUAd<ºûàW\u008d÷\u0012Ê¸×e\\è\u0095¥)Ã\"ÆÏKÂéÌ"
                     .length();
                  var16 = 'H';
                  var25 = -1;
            }

            var26 = var17.substring(++var25, var25 + var16);
            var10001 = 0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18025;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/f4", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/f4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1302;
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
         throw new RuntimeException("a/f4", var15);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/f4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 44;
         case 2 -> 60;
         case 3 -> 48;
         case 4 -> 9;
         case 5 -> 14;
         case 6 -> 50;
         case 7 -> 30;
         case 8 -> 31;
         case 9 -> 26;
         case 10 -> 38;
         case 11 -> 59;
         case 12 -> 5;
         case 13 -> 17;
         case 14 -> 11;
         case 15 -> 63;
         case 16 -> 12;
         case 17 -> 15;
         case 18 -> 57;
         case 19 -> 45;
         case 20 -> 56;
         case 21 -> 21;
         case 22 -> 3;
         case 23 -> 16;
         case 24 -> 58;
         case 25 -> 32;
         case 26 -> 24;
         case 27 -> 43;
         case 28 -> 37;
         case 29 -> 7;
         case 30 -> 0;
         case 31 -> 10;
         case 32 -> 4;
         case 33 -> 2;
         case 34 -> 62;
         case 35 -> 47;
         case 36 -> 27;
         case 37 -> 55;
         case 38 -> 52;
         case 39 -> 19;
         case 40 -> 39;
         case 41 -> 13;
         case 42 -> 42;
         case 43 -> 18;
         case 44 -> 36;
         case 45 -> 40;
         case 46 -> 51;
         case 47 -> 54;
         case 48 -> 25;
         case 49 -> 22;
         case 50 -> 8;
         case 51 -> 35;
         case 52 -> 28;
         case 53 -> 33;
         case 54 -> 41;
         case 55 -> 29;
         case 56 -> 61;
         case 57 -> 6;
         case 58 -> 1;
         case 59 -> 46;
         case 60 -> 20;
         case 61 -> 49;
         case 62 -> 34;
         default -> 53;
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
      j[0] = "\u0018\u001a\u0015h";
      j[1] = "E\u0013r9,\r03y6=BQ=r=9\u0018%";
      j[2] = int.class;
      m[2] = "java/lang/Integer";
      j[3] = "\u0016\u001c\u001c\u001eRCc<\u0017\u0011C\f\u00022\u001c\u001aGVv";
      j[4] = "\u0015'n[";
      j[5] = "tODd\u0010\u001b\u007f@U+m\u0003lG\\b";
      j[6] = "\u0005`X`\u000b~\u000eoI/l~\u0003dI`IS\u001df[l@|\u001bDVb@b\u001bhAo";
      j[7] = "lTY2\u000e\u0007\u0019tR=\u001fHxzY6\u001b\u0012\f";
      j[8] = "\f'}=";
      j[9] = " ,\ff>~U\f\u0007i/14\u0002\fb+k@";
      j[10] = void.class;
      m[10] = "java/lang/Void";
      j[11] = "kYP\bSm\u001ey[\u0007B\"\u007fwP\fFx\u000b";
      j[12] = "6>1d";
      j[13] = boolean.class;
      m[13] = "java/lang/Boolean";
      j[14] = "Az!j\u0007u4Z*e\u0016:UT!n\u0012`!";
      j[15] = "GXm>5W2xf1$\u0018Svm: B'";
      j[16] = "_UW&";
      j[17] = "g!TOV[\u0012\u0001_@G\u0014s\u000fTKCN\u0007";
      j[18] = "%-~\u0013?";
      j[19] = "C\u001d";
      j[20] = "Lp7J%e9P<E4*X^7N0p,";
      j[21] = "R\u0013\u0012HL5'3\u0019G]zF=\u0012LY 2";
      j[22] = "\u0002\u0004op\u0004Jw$d\u007f\u0015\u0005\u0016*ot\u0011_b";
      j[23] = "\"^\u0005`\u0018KW~\u000eo\t\u00046p\u0005d\r^B";
      j[24] = "\u0015jfX$S`JmW5\u001c\u0001Df\\1Fu";
      j[25] = "Q0R6)f$\u0010Y98)E\u001eR2<s1";
      j[26] = "}Ol \u000e\u0011\bog/\u001f^ial$\u001b\u0004\u001d";
      j[27] = "s\u0018Au<d\u00068Jz-+g6Aq)q\u0013";
      j[28] = "e\\`,t\\\u0010|k#e\u0013qr`(aI\u0005";
      j[29] = "^ \u0015M\u0003i+\u0000\u001eB\u0012&J\u000e\u0015I\u0016|>";
      j[30] = "AN\u001a\u00027D4n\u0011\r&\u000bU`\u001a\u0006\"Q!";
      j[31] = "OEI\u000bX^:eB\u0004I\u0011[kI\u000fMK/";
      j[32] = "\u0002Q}\u001d\u0012s\t^lR\u007fw\tBX\u0019Mj\r^h\u0019";
      j[33] = "\u0015iIp]:`IB\u007fLu\u0001GItH/u";
      j[34] = "K5\u0011\u001dW\u0000>\u0015\u001a\u0012FO_\u001b\u0011\u0019B\u0015+";
      j[35] = "!K";
      j[36] = "\u0013z[x";
      j[37] = "fE";
      j[38] = "&\\R\u0018\u0006tS|Y\u0017\u0017;2rR\u001c\u0013aF";
      j[39] = "/\u0010z\u007f\b4Z0qp\u0019{;>z{\u001d!O";
      j[40] = "\nFJx";
      j[41] = "6x\b\u001f";
      j[42] = "\u0018q";
      j[43] = "\u0001fu}OKtF~r^\u0004\u0015HuyZ^a";
      j[44] = "p\u000393";
      j[45] = "{||1Ak\u000e\\w>P$oR|5T~\u001b";
      j[46] = "i\u001a7T*x\u001c:<[;7}47P?m\t";
      j[47] = "+>cwp\u0000^\u001ehxaO?\u0010cse\u0015K";
      j[48] = "\u001f:o.X^j\u001ad!I\u0011\u000b\u0014o*MK\u007f";
      j[49] = "#6a&\u0013*(9pir$#2t3";
      j[50] = "J(_F\fM\u0002=I7*5\u000b=A\u000f\u0019X\u00041B\fi\f\u001emO\t\u000bS\u0018=\u001e7";
      j[51] = "0WpH\u0018fxBf9\u0014\u001e8L;YC|gJk\b}";
      j[52] = "59\b\u0005 :},\u001et8Bt,\u0016L5/{ \u0015OE}?}\u0018Kt'={Dt";
      j[53] = "N=*L|W\u0006(<=g/\u000f(4\u0005iB\u0000$7\u0006\u0019\u0016\u001ax:\u0003{I\u001c(k=";
      j[54] = "n@!k\u00019x\u0012g\u007fjl\u0016Wq|PlySem\u0011";
      j[55] = "-U\u001aMG&h\u0017\u000eTyL\u0010X\u0015GAl}W\u0019DB\u001c+CES\u001cd{\u0019\u001a@y";
      j[56] = "\u0001\u00139\u0003hhQIf\u0010\r`:\bi\u00175`W\u0007e\u00146\u0010\u0005C8\u00192!_A>E\r";
      j[57] = "C;\u0012\t=F\u0013aM\u001aXqx B\u001d`N\u0015/N\u001ec>A5\u0012\u0013f\\\u001e3BBX";
      j[58] = "c\u0003\u001c\"2r3YC1WtX\u0018L6oz5\u0017@5l\na\r\u001c8ih>\u000bLiW";
      j[59] = "<OR\u0018_/*\u001d\u0014\f4wDX\u0002\u000f\u000ez+\\\u0016\u001eO";
      j[60] = "o\rPC\u0000 '\u0018F2!X.\u0018N\n\u00155!\u0014M\tea;H@\f\u0007>=\u0018\u00112";
      j[61] = "w\u0007\\\u001f\u001b{2\u0016YDu+\fW\\BLrtZ\u0018\u0013JK";
      j[62] = "7Y\u001b\u0002AAg\u0003D\u0011$y\fBK\u0016\u001cIaMG\u0015\u001f9i\\^\u001a\\WtK^\u001c$";
      j[63] = "-P/Z1nd\t2\u0000[\u001e\u001d\u00037B8;\"Jn_b";
      j[64] = "`zR-cu%8F4]\u000e]w]'e?0xQ$fOfl\r38766R ]";
      j[65] = "tH\u0013g\u0017\n<]\u0005\u0016\br5]\r.\u0002\u001f:Q\u000e-rM~\f\u0003)C\u0017|\n_\u0016";
      j[66] = "i5PWw-9o\u000fD\u0012\u0017R.\u0000C*%?!\f@)Uk;PM,74=\u0000\u001c\u0012";
      j[67] = "~\u0000*\u001coC,\u0004?\u001c\u00143\u0014Wf\\%\u0003/\u0005bI%";
      j[68] = "?][U\u001f\u0002wHM$(z~HE\u001c\n\u0017qDF\u001fzCk\u0018K\u001a\u0018\u001cmH\u001a$";
      j[69] = "h\u001f(\u001a\fs \n>k\u0000\u000be\u001d9PTq4]<\bi7%\u0000cV\u0013fe\u0005;k";
      j[70] = "6B\u0003Fd`~W\u00157n\u0018wW\u001d\u000fqux[\u001e\f\u0001!b\u0007\u0013\tc~dWB7";
      j[71] = "`]\u0003\u001b@\u000e%\u001f\u0017\u0002~O]P\f\u0011FD0_\u0000\u0012E4b\u001b]\u001fA\u00058\u0019[C~";
      j[72] = "Cb\u0007C@9\u000bw\u00112CAC$\u0016\u000b\u001c9N`G\r%";
      j[73] = "Ln\fx)W\u001c4SkLSwu\\lt_\u001azPow/N`\fbrM\u0011f\\3L";
      j[74] = "\u001ae[}BKHaN}9,p2\u0017=\b\u000bK`\u0013(\b";
      j[75] = "\u0017Z\t5\u00160_O\u001fD\u0018H\u001fAB$M*@G\u0012us";
      j[76] = "7`\u0004gLy-f\r6\"@4ZV2\u0019`r8\t4I1L";
      j[77] = "U!Wix\u001e\u0005{\bz\u001d/nq\u0017,&\u0003\u0004 \u0012|{fQqVs\"W\u000bsP/\u001d";
      j[78] = "wOhs\u0018;2\r|j&|JBgy\u001eq'Mkz\u001d\u0001u\t6w\u00190/\u000b0+&";
      j[79] = "\u0010;&ck&@ayp\u000e\f+ vw6.F/zt5^\u00125&y0<M3v(\u000e";
      j[80] = "s\u001cL6X\u001e \u0001L1i^\u0018\u0007M SJw\u0003Y1\u0012$!\u001e\u001b/WF~\u0018K~i\u001d}@@q\u000bB{\u0010\u0011OPA#\u001b\u001e-\u000fGsJ ";
      j[81] = "c[C^\fb+NU/,\u001a\"N]\u0017\u0019w-B^\u0014i#7\u001eS\u0011\u000b|1N\u0002/";
      j[82] = "t\u0018rrm\u001d1ZfkS]I\u0015}xkW$\u001aq{h'r\u000e-l6_\"Tr\u007fS";
      j[83] = "ZB\u00063I\u0004\n\u0018Y ,8a\u0012Fv\u0017\u0019\u000bCC&J|";
      j[84] = "\u000eQ\u001eE\u0012i^\u000bAVwV5JNQOaXEBRL\u0011\u0004\u0002D\u0006Ni\tF\u0015\u0000w";
      j[85] = " \\S,6thIE]\u0002\f(G\u0018=mnwAHlS5t\u0019Cc1jrI\u0012]l7+B\u001cl65-\u001e#";
      j[86] = "feWlLt6?\b\u007f)|]~\u0007x\u0011|0q\u000b{\u0012\fl6\r/\u0010tar\\))";
      j[87] = "6nw<#H~{aM60w{iu6]xwjvF\tb+gs$Vd{6M";
      j[88] = "HF\t\"/l\u0000S\u001fS\u0017\u0014\tS\u0017k:y\u0006_\u0014hJ+B\u0002\u0019l{q@\u0004ES";
      j[89] = "c\r'd\u001d73Wxwx\"X\u0016wp@?5\u0019{sCO=\bb|\u0000! \u001fbzx";
      j[90] = "L\u000b\u0012Jz>\u001e\u000f\u0007J\u0001}&\\^\n0~\u001d\u000eZ\u001f0";
      j[91] = "x\n\u001b,*h*\u000e\u000e,Q\u0014\u0012]Wl`()\u000fSy`";
      j[92] = ",X>\u0001\bLi\u001a*\u00186\u001d\u0011U1\u000b\u000e\u0006|Z=\b\rv*Na\u001fS\u000ez\u0014>\f6";
      j[93] = ">kD\"8\rn1\u001b1]2\u0005p\u00146e\u0005h\u007f\u00185fu:;E8bD`9Cd]";
      j[94] = "-\u007f)1$C}%v\"Aj\u0016dy%yK{ku&z;)/(+~\ns-.wA";
      j[95] = ";\u0018)'>Uy\u0016/{A\u0017F\tz)y\u0015+\u0006v*zewAp~x\u001dz\u0005!xA";
      j[96] = "t}^\u0004\r6'`^\u0003<G\u001ff_\u0012\u0006bpbK\u0003G\f&\u007f\t\u001d\u0002nyyYL<5z!RC^j|q\u0003}\u0005i$z\f\u001fZot+2";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, f4.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(3491290716696294L, 0L);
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
      Object var5 = j[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(3491290716696294L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(3491290716696294L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 'C' && var8 != 229 && var8 != 218) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("a/f4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
