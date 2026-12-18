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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.ToIntFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public non-sealed class LM<T> extends HQ {
   public static final long g;
   private Object[] N;
   private long[] x;
   private long[] k;
   private int[] a;
   private int y;
   private long l;
   private int[] v;
   private final nV R;
   private final C0R L;
   private long A;
   private boolean f;
   private @Nullable IntConsumer q;
   private static final long c = odd.NY(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap h;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final ConcurrentMap m;
   private static final Map n;
   private static final Object[] o = new Object[98];
   private static final String[] p = new String[98];

   LM(long var1, yT var3, int var4) {
      var1 = c ^ var1;
      long var10001 = var1 ^ 93973237570893L;
      int var5 = (int)((var1 ^ 93973237570893L) >>> 48);
      int var6 = (int)((var1 ^ 93973237570893L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      super(var3);
      this.l = b<"o">(30008, 2565861848911242306L ^ var1);
      this.v = new int[0];
      this.A = b<"o">(30008, 2565861848911242306L ^ var1);
      short var10 = (short)var5;
      Object[] var10006 = new Object[]{null, null, null, Integer.valueOf((char)var7)};
      var10006[2] = var6;
      var10006[1] = var4;
      var10006[0] = Integer.valueOf(var10);
      int var8 = Math.max(4, d<"ù">(var10006, 4593993077005014818L, var1));
      this.N = new Object[var8];
      this.x = new long[var8];
      this.k = new long[var8];
      this.a = new int[var8];
      this.R = new nV(var8);
      this.L = new C0R(var8);
   }

   public int K() {
      long var1 = c ^ 105891104748568L;
      long var3 = var1 ^ 101946415325847L;
      d<"ï">(this, new Object[]{var3}, 135942345539568126L, var1);
      return this.y;
   }

   public boolean q() {
      long var1 = c ^ 29010512787441L;
      long var3 = var1 ^ 42417218576766L;
      boolean var10000 = d<"ù">(-4464762795446360191L, var1);
      d<"ï">(this, new Object[]{var3}, -4464319591795916265L, var1);
      boolean var5 = var10000;

      try {
         if (var5) {
            return (boolean)this.y;
         }

         if (this.y == 0) {
            return true;
         }
      } catch (IllegalArgumentException var6) {
         throw d<"ù">(var6, -4461488394353886638L, var1);
      }

      return false;
   }

   public T e(int var1) {
      long var2 = c ^ 128996149124189L;
      long var4 = var2 ^ 80972210277074L;
      d<"ï">(this, new Object[]{var4}, -6221753898099906117L, var2);
      Objects.checkIndex(var1, this.y);
      return (T)this.N[var1];
   }

   public long o(int var1) {
      long var2 = c ^ 44042133226938L;
      long var4 = var2 ^ 23058970907445L;
      d<"ï">(this, new Object[]{var4}, 3476988468713484380L, var2);
      Objects.checkIndex(var1, this.y);
      return this.x[var1];
   }

   public void a(T var1) {
      long var2 = c ^ 29119532839263L;
      d<"ï">(this, this.y, var1, -4269994584353787151L, var2);
   }

   public void l(int param1, T param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/LM.c J
      // 003: ldc2_w 71456676741950
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 16948911180118
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 135869634227157
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 139336799682716
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 131352205207537
      // 022: lxor
      // 023: lstore 11
      // 025: pop2
      // 026: ldc2_w 8558707892009603918
      // 029: lload 3
      // 02a: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: istore 13
      // 031: aload 0
      // 032: iload 13
      // 034: ifne 11b
      // 037: ldc2_w 8557353541258915012
      // 03a: lload 3
      // 03b: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: lload 5
      // 042: bipush 1
      // 043: anewarray 72
      // 046: dup_x2
      // 047: dup_x2
      // 048: pop
      // 049: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04c: bipush 0
      // 04d: swap
      // 04e: aastore
      // 04f: ldc2_w 8565368681214302789
      // 052: lload 3
      // 053: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: aload 2
      // 059: aconst_null
      // 05a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 05d: pop
      // 05e: iload 1
      // 05f: aload 0
      // 060: getfield a/LM.y I
      // 063: bipush 1
      // 064: iadd
      // 065: invokestatic java/util/Objects.checkIndex (II)I
      // 068: pop
      // 069: aload 0
      // 06a: getfield a/LM.y I
      // 06d: aload 0
      // 06e: getfield a/LM.N [Ljava/lang/Object;
      // 071: arraylength
      // 072: if_icmpne 0a8
      // 075: goto 082
      // 078: ldc2_w 8564370322702765725
      // 07b: lload 3
      // 07c: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 0
      // 083: lload 7
      // 085: bipush 1
      // 086: anewarray 72
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 0
      // 090: swap
      // 091: aastore
      // 092: ldc2_w 8564603818725214830
      // 095: lload 3
      // 096: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: goto 0a8
      // 09e: ldc2_w 8564370322702765725
      // 0a1: lload 3
      // 0a2: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: iload 1
      // 0aa: iload 1
      // 0ab: bipush 1
      // 0ac: iadd
      // 0ad: aload 0
      // 0ae: getfield a/LM.y I
      // 0b1: iload 1
      // 0b2: isub
      // 0b3: bipush 3
      // 0b4: anewarray 72
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bc: bipush 2
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c4: bipush 1
      // 0c5: swap
      // 0c6: aastore
      // 0c7: dup_x1
      // 0c8: swap
      // 0c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cc: bipush 0
      // 0cd: swap
      // 0ce: aastore
      // 0cf: ldc2_w 8564259764602125727
      // 0d2: lload 3
      // 0d3: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: aload 0
      // 0d9: getfield a/LM.N [Ljava/lang/Object;
      // 0dc: iload 1
      // 0dd: aload 2
      // 0de: aastore
      // 0df: aload 0
      // 0e0: getfield a/LM.x [J
      // 0e3: iload 1
      // 0e4: aload 0
      // 0e5: dup
      // 0e6: getfield a/LM.l J
      // 0e9: dup2_x1
      // 0ea: lconst_1
      // 0eb: ladd
      // 0ec: putfield a/LM.l J
      // 0ef: lastore
      // 0f0: aload 0
      // 0f1: getfield a/LM.k [J
      // 0f4: iload 1
      // 0f5: lconst_0
      // 0f6: lastore
      // 0f7: aload 0
      // 0f8: dup
      // 0f9: getfield a/LM.y I
      // 0fc: bipush 1
      // 0fd: iadd
      // 0fe: putfield a/LM.y I
      // 101: aload 0
      // 102: lload 11
      // 104: bipush 1
      // 105: anewarray 72
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10e: bipush 0
      // 10f: swap
      // 110: aastore
      // 111: ldc2_w 8558079757673340526
      // 114: lload 3
      // 115: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: aload 0
      // 11b: ldc2_w 8561995272104674453
      // 11e: lload 3
      // 11f: invokedynamic Å (JJ)La/eU; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: iload 1
      // 125: lload 9
      // 127: iload 1
      // 128: aload 0
      // 129: getfield a/LM.x [J
      // 12c: iload 1
      // 12d: laload
      // 12e: aload 2
      // 12f: bipush 6
      // 131: anewarray 72
      // 134: dup_x1
      // 135: swap
      // 136: bipush 5
      // 137: swap
      // 138: aastore
      // 139: dup_x2
      // 13a: dup_x2
      // 13b: pop
      // 13c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13f: bipush 4
      // 140: swap
      // 141: aastore
      // 142: dup_x1
      // 143: swap
      // 144: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 147: bipush 3
      // 148: swap
      // 149: aastore
      // 14a: dup_x2
      // 14b: dup_x2
      // 14c: pop
      // 14d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 150: bipush 2
      // 151: swap
      // 152: aastore
      // 153: dup_x1
      // 154: swap
      // 155: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 158: bipush 1
      // 159: swap
      // 15a: aastore
      // 15b: dup_x1
      // 15c: swap
      // 15d: bipush 0
      // 15e: swap
      // 15f: aastore
      // 160: ldc2_w 8564964331294731007
      // 163: lload 3
      // 164: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: iload 13
      // 16b: ifeq 19f
      // 16e: ldc2_w 8563870174519191396
      // 171: lload 3
      // 172: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ifeq 195
      // 17a: goto 187
      // 17d: ldc2_w 8564370322702765725
      // 180: lload 3
      // 181: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: bipush 0
      // 188: goto 196
      // 18b: ldc2_w 8564370322702765725
      // 18e: lload 3
      // 18f: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: bipush 1
      // 196: ldc2_w 8558841191315879638
      // 199: lload 3
      // 19a: invokedynamic ù (ZJJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: return
      // try (26 -> 62): 63 java/lang/IllegalArgumentException
      // try (29 -> 81): 82 java/lang/IllegalArgumentException
      // try (160 -> 218): 219 java/lang/IllegalArgumentException
      // try (214 -> 225): 225 java/lang/IllegalArgumentException
   }

   public T A(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/LM.c J
      // 003: ldc2_w 73923434170007
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 13936364211455
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 137984576734517
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 128300208185944
      // 01b: lxor
      // 01c: lstore 8
      // 01e: pop2
      // 01f: aload 0
      // 020: ldc2_w 3704439881925552493
      // 023: lload 2
      // 024: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: lload 4
      // 02b: bipush 1
      // 02c: anewarray 72
      // 02f: dup_x2
      // 030: dup_x2
      // 031: pop
      // 032: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 035: bipush 0
      // 036: swap
      // 037: aastore
      // 038: ldc2_w 3708519309271998444
      // 03b: lload 2
      // 03c: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: iload 1
      // 042: aload 0
      // 043: getfield a/LM.y I
      // 046: invokestatic java/util/Objects.checkIndex (II)I
      // 049: pop
      // 04a: aload 0
      // 04b: getfield a/LM.N [Ljava/lang/Object;
      // 04e: iload 1
      // 04f: aaload
      // 050: astore 11
      // 052: aload 0
      // 053: getfield a/LM.x [J
      // 056: iload 1
      // 057: laload
      // 058: lstore 12
      // 05a: ldc2_w 3706766839311128181
      // 05d: lload 2
      // 05e: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 0
      // 064: iload 1
      // 065: bipush 1
      // 066: iadd
      // 067: iload 1
      // 068: aload 0
      // 069: getfield a/LM.y I
      // 06c: iload 1
      // 06d: isub
      // 06e: bipush 1
      // 06f: isub
      // 070: bipush 3
      // 071: anewarray 72
      // 074: dup_x1
      // 075: swap
      // 076: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 079: bipush 2
      // 07a: swap
      // 07b: aastore
      // 07c: dup_x1
      // 07d: swap
      // 07e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 081: bipush 1
      // 082: swap
      // 083: aastore
      // 084: dup_x1
      // 085: swap
      // 086: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 089: bipush 0
      // 08a: swap
      // 08b: aastore
      // 08c: ldc2_w 3707411541522053174
      // 08f: lload 2
      // 090: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: istore 10
      // 097: aload 0
      // 098: getfield a/LM.N [Ljava/lang/Object;
      // 09b: aload 0
      // 09c: dup
      // 09d: getfield a/LM.y I
      // 0a0: bipush 1
      // 0a1: isub
      // 0a2: dup_x1
      // 0a3: putfield a/LM.y I
      // 0a6: aconst_null
      // 0a7: aastore
      // 0a8: aload 0
      // 0a9: lload 8
      // 0ab: bipush 1
      // 0ac: anewarray 72
      // 0af: dup_x2
      // 0b0: dup_x2
      // 0b1: pop
      // 0b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b5: bipush 0
      // 0b6: swap
      // 0b7: aastore
      // 0b8: ldc2_w 3705736766297856967
      // 0bb: lload 2
      // 0bc: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: aload 0
      // 0c2: ldc2_w 3706154619671733487
      // 0c5: lload 2
      // 0c6: invokedynamic Å (JJ)La/eU; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: iload 1
      // 0cc: lload 6
      // 0ce: iload 1
      // 0cf: lload 12
      // 0d1: aload 11
      // 0d3: bipush 6
      // 0d5: anewarray 72
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: bipush 5
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x2
      // 0de: dup_x2
      // 0df: pop
      // 0e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e3: bipush 4
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x1
      // 0e7: swap
      // 0e8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0eb: bipush 3
      // 0ec: swap
      // 0ed: aastore
      // 0ee: dup_x2
      // 0ef: dup_x2
      // 0f0: pop
      // 0f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f4: bipush 2
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x1
      // 0f8: swap
      // 0f9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fc: bipush 1
      // 0fd: swap
      // 0fe: aastore
      // 0ff: dup_x1
      // 100: swap
      // 101: bipush 0
      // 102: swap
      // 103: aastore
      // 104: ldc2_w 3708114409846730582
      // 107: lload 2
      // 108: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: aload 11
      // 10f: ldc2_w 3707018064778896077
      // 112: lload 2
      // 113: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ifeq 145
      // 11b: iload 10
      // 11d: ifeq 13b
      // 120: goto 12d
      // 123: ldc2_w 3707520946413095732
      // 126: lload 2
      // 127: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: bipush 0
      // 12e: goto 13c
      // 131: ldc2_w 3707520946413095732
      // 134: lload 2
      // 135: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: bipush 1
      // 13c: ldc2_w 3706910823098485487
      // 13f: lload 2
      // 140: invokedynamic ù (ZJJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: areturn
      // try (88 -> 170): 171 java/lang/IllegalArgumentException
      // try (168 -> 177): 177 java/lang/IllegalArgumentException
   }

   public void H(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/LM.c J
      // 003: ldc2_w 59135438867847
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 134552715708399
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 12696585326117
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 2487164496200
      // 01b: lxor
      // 01c: lstore 9
      // 01e: pop2
      // 01f: ldc2_w 4071208221087817207
      // 022: lload 3
      // 023: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: istore 11
      // 02a: aload 0
      // 02b: iload 11
      // 02d: ifne 086
      // 030: ldc2_w 4069185337303065213
      // 033: lload 3
      // 034: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: lload 5
      // 03b: bipush 1
      // 03c: anewarray 72
      // 03f: dup_x2
      // 040: dup_x2
      // 041: pop
      // 042: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 045: bipush 0
      // 046: swap
      // 047: aastore
      // 048: ldc2_w 4064279151833421052
      // 04b: lload 3
      // 04c: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: iload 1
      // 052: aload 0
      // 053: getfield a/LM.y I
      // 056: invokestatic java/util/Objects.checkIndex (II)I
      // 059: pop
      // 05a: iload 2
      // 05b: aload 0
      // 05c: getfield a/LM.y I
      // 05f: invokestatic java/util/Objects.checkIndex (II)I
      // 062: pop
      // 063: iload 1
      // 064: iload 2
      // 065: if_icmpne 080
      // 068: goto 075
      // 06b: ldc2_w 4063289593877676068
      // 06e: lload 3
      // 06f: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: return
      // 076: ldc2_w 4063289593877676068
      // 079: lload 3
      // 07a: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 0
      // 081: getfield a/LM.N [Ljava/lang/Object;
      // 084: iload 1
      // 085: aaload
      // 086: astore 12
      // 088: iload 11
      // 08a: aload 0
      // 08b: getfield a/LM.x [J
      // 08e: iload 1
      // 08f: laload
      // 090: lstore 13
      // 092: aload 0
      // 093: getfield a/LM.k [J
      // 096: iload 1
      // 097: laload
      // 098: lstore 15
      // 09a: aload 0
      // 09b: getfield a/LM.a [I
      // 09e: iload 1
      // 09f: iaload
      // 0a0: istore 17
      // 0a2: ifne 0f1
      // 0a5: iload 1
      // 0a6: iload 2
      // 0a7: if_icmpge 0f6
      // 0aa: goto 0b7
      // 0ad: ldc2_w 4063289593877676068
      // 0b0: lload 3
      // 0b1: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: iload 1
      // 0b9: bipush 1
      // 0ba: iadd
      // 0bb: iload 1
      // 0bc: iload 2
      // 0bd: iload 1
      // 0be: isub
      // 0bf: bipush 3
      // 0c0: anewarray 72
      // 0c3: dup_x1
      // 0c4: swap
      // 0c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c8: bipush 2
      // 0c9: swap
      // 0ca: aastore
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d0: bipush 1
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d8: bipush 0
      // 0d9: swap
      // 0da: aastore
      // 0db: ldc2_w 4063137282251682598
      // 0de: lload 3
      // 0df: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: goto 0f1
      // 0e7: ldc2_w 4063289593877676068
      // 0ea: lload 3
      // 0eb: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: iload 11
      // 0f3: ifeq 130
      // 0f6: aload 0
      // 0f7: iload 2
      // 0f8: iload 2
      // 0f9: bipush 1
      // 0fa: iadd
      // 0fb: iload 1
      // 0fc: iload 2
      // 0fd: isub
      // 0fe: bipush 3
      // 0ff: anewarray 72
      // 102: dup_x1
      // 103: swap
      // 104: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 107: bipush 2
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10f: bipush 1
      // 110: swap
      // 111: aastore
      // 112: dup_x1
      // 113: swap
      // 114: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 117: bipush 0
      // 118: swap
      // 119: aastore
      // 11a: ldc2_w 4063137282251682598
      // 11d: lload 3
      // 11e: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: goto 130
      // 126: ldc2_w 4063289593877676068
      // 129: lload 3
      // 12a: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: aload 0
      // 131: getfield a/LM.N [Ljava/lang/Object;
      // 134: iload 2
      // 135: aload 12
      // 137: aastore
      // 138: aload 0
      // 139: getfield a/LM.x [J
      // 13c: iload 2
      // 13d: lload 13
      // 13f: lastore
      // 140: aload 0
      // 141: getfield a/LM.k [J
      // 144: iload 2
      // 145: lload 15
      // 147: lastore
      // 148: aload 0
      // 149: getfield a/LM.a [I
      // 14c: iload 2
      // 14d: iload 17
      // 14f: iastore
      // 150: aload 0
      // 151: lload 9
      // 153: bipush 1
      // 154: anewarray 72
      // 157: dup_x2
      // 158: dup_x2
      // 159: pop
      // 15a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15d: bipush 0
      // 15e: swap
      // 15f: aastore
      // 160: ldc2_w 4070441557010075863
      // 163: lload 3
      // 164: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: aload 0
      // 16a: ldc2_w 4070711354173471973
      // 16d: lload 3
      // 16e: invokedynamic Å (JJ)La/eU; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: iload 1
      // 174: lload 7
      // 176: iload 2
      // 177: lload 13
      // 179: aload 12
      // 17b: bipush 6
      // 17d: anewarray 72
      // 180: dup_x1
      // 181: swap
      // 182: bipush 5
      // 183: swap
      // 184: aastore
      // 185: dup_x2
      // 186: dup_x2
      // 187: pop
      // 188: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18b: bipush 4
      // 18c: swap
      // 18d: aastore
      // 18e: dup_x1
      // 18f: swap
      // 190: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 193: bipush 3
      // 194: swap
      // 195: aastore
      // 196: dup_x2
      // 197: dup_x2
      // 198: pop
      // 199: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19c: bipush 2
      // 19d: swap
      // 19e: aastore
      // 19f: dup_x1
      // 1a0: swap
      // 1a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a4: bipush 1
      // 1a5: swap
      // 1a6: aastore
      // 1a7: dup_x1
      // 1a8: swap
      // 1a9: bipush 0
      // 1aa: swap
      // 1ab: aastore
      // 1ac: ldc2_w 4063839626332267590
      // 1af: lload 3
      // 1b0: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: return
      // try (22 -> 54): 55 java/lang/IllegalArgumentException
      // try (25 -> 60): 60 java/lang/IllegalArgumentException
      // try (85 -> 89): 90 java/lang/IllegalArgumentException
      // try (86 -> 125): 126 java/lang/IllegalArgumentException
      // try (130 -> 163): 164 java/lang/IllegalArgumentException
   }

   public void o(int param1, T param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/LM.c J
      // 03: ldc2_w 12266329392979
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 75525090823483
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 140712600253644
      // 14: lxor
      // 15: lstore 7
      // 17: dup2
      // 18: ldc2_w 66711150224284
      // 1b: lxor
      // 1c: lstore 9
      // 1e: pop2
      // 1f: ldc2_w 3653928726680983473
      // 22: lload 3
      // 23: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 0
      // 29: ldc2_w 3651460997376010409
      // 2c: lload 3
      // 2d: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: lload 5
      // 34: bipush 1
      // 35: anewarray 72
      // 38: dup_x2
      // 39: dup_x2
      // 3a: pop
      // 3b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e: bipush 0
      // 3f: swap
      // 40: aastore
      // 41: ldc2_w 3653271099768675880
      // 44: lload 3
      // 45: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: istore 11
      // 4c: aload 2
      // 4d: aconst_null
      // 4e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 51: pop
      // 52: iload 11
      // 54: ifeq da
      // 57: iload 1
      // 58: aload 0
      // 59: getfield a/LM.y I
      // 5c: invokestatic java/util/Objects.checkIndex (II)I
      // 5f: pop
      // 60: aload 0
      // 61: getfield a/LM.N [Ljava/lang/Object;
      // 64: iload 1
      // 65: aaload
      // 66: aload 2
      // 67: if_acmpne 82
      // 6a: goto 77
      // 6d: ldc2_w 3654542128576056048
      // 70: lload 3
      // 71: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: return
      // 78: ldc2_w 3654542128576056048
      // 7b: lload 3
      // 7c: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 0
      // 83: getfield a/LM.N [Ljava/lang/Object;
      // 86: iload 1
      // 87: aload 2
      // 88: aastore
      // 89: aload 0
      // 8a: lload 9
      // 8c: bipush 1
      // 8d: anewarray 72
      // 90: dup_x2
      // 91: dup_x2
      // 92: pop
      // 93: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 96: bipush 0
      // 97: swap
      // 98: aastore
      // 99: ldc2_w 3650488455998593539
      // 9c: lload 3
      // 9d: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: aload 0
      // a3: iload 1
      // a4: sipush 15935
      // a7: ldc2_w 5047269479790977591
      // aa: lload 3
      // ab: lxor
      // ac: invokedynamic o (IJ)J bsm=a/LM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: lload 7
      // b3: bipush 3
      // b4: anewarray 72
      // b7: dup_x2
      // b8: dup_x2
      // b9: pop
      // ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bd: bipush 2
      // be: swap
      // bf: aastore
      // c0: dup_x2
      // c1: dup_x2
      // c2: pop
      // c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c6: bipush 1
      // c7: swap
      // c8: aastore
      // c9: dup_x1
      // ca: swap
      // cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // ce: bipush 0
      // cf: swap
      // d0: aastore
      // d1: ldc2_w 3653164615621382569
      // d4: lload 3
      // d5: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: return
      // try (39 -> 56): 57 java/lang/IllegalArgumentException
      // try (45 -> 62): 62 java/lang/IllegalArgumentException
   }

   public void N(List<? extends T> var1, ToIntFunction<? super T> var2) {
      long var3 = c ^ 9368345955092L;
      long var5 = var3 ^ 57377825638452L;
      d<"ï">(this, new Object[]{var1, Objects.requireNonNull(var2, null), null, var5}, 4535971886043264370L, var3);
   }

   public void c(List<? extends T> var1, Function<? super T, ?> var2) {
      long var3 = c ^ 123143540627876L;
      long var5 = var3 ^ 91628748036740L;
      d<"ï">(this, new Object[]{var1, null, Objects.requireNonNull(var2, null), var5}, 3189504146954020802L, var3);
   }

   private void z(Object[] param1) {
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
      // 004: checkcast java/util/List
      // 007: astore 6
      // 009: dup
      // 00a: bipush 3
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 3
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/util/function/Function
      // 019: astore 2
      // 01a: dup
      // 01b: bipush 1
      // 01c: aaload
      // 01d: checkcast java/util/function/ToIntFunction
      // 020: astore 5
      // 022: pop
      // 023: getstatic a/LM.c J
      // 026: lload 3
      // 027: lxor
      // 028: lstore 3
      // 029: lload 3
      // 02a: dup2
      // 02b: ldc2_w 69409962818748
      // 02e: lxor
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w 6221493332339
      // 035: lxor
      // 036: lstore 9
      // 038: dup2
      // 039: ldc2_w 102119012900743
      // 03c: lxor
      // 03d: lstore 11
      // 03f: dup2
      // 040: ldc2_w 17489534817338
      // 043: lxor
      // 044: lstore 13
      // 046: pop2
      // 047: ldc2_w -8994652514244008284
      // 04a: lload 3
      // 04b: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 0
      // 051: ldc2_w -8994845150650640082
      // 054: lload 3
      // 055: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: lload 7
      // 05c: bipush 1
      // 05d: anewarray 72
      // 060: dup_x2
      // 061: dup_x2
      // 062: pop
      // 063: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 066: bipush 0
      // 067: swap
      // 068: aastore
      // 069: ldc2_w -8992424954528976977
      // 06c: lload 3
      // 06d: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: istore 15
      // 074: sipush 17479
      // 077: ldc2_w 8652708873193194758
      // 07a: lload 3
      // 07b: lxor
      // 07c: invokedynamic n (IJ)I bsm=a/LM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: istore 16
      // 083: iload 16
      // 085: bipush 2
      // 086: idiv
      // 087: aload 6
      // 089: invokeinterface java/util/List.size ()I 1
      // 08e: if_icmpge 0ab
      // 091: iload 16
      // 093: bipush 2
      // 094: invokestatic java/lang/Math.multiplyExact (II)I
      // 097: lload 3
      // 098: ldc2_w -363476304858375889
      // 09b: lcmp
      // 09c: iflt 0c8
      // 09f: iload 15
      // 0a1: ifne 0c8
      // 0a4: istore 16
      // 0a6: iload 15
      // 0a8: ifeq 083
      // 0ab: aload 0
      // 0ac: lconst_0
      // 0ad: lload 3
      // 0ae: lcmp
      // 0af: ifge 0f0
      // 0b2: iload 15
      // 0b4: ifne 0fd
      // 0b7: getfield a/LM.v [I
      // 0ba: arraylength
      // 0bb: goto 0c8
      // 0be: ldc2_w -8993423317790524553
      // 0c1: lload 3
      // 0c2: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: iload 16
      // 0ca: if_icmpge 0ef
      // 0cd: aload 0
      // 0ce: ldc2_w -3027271486448060113
      // 0d1: lload 3
      // 0d2: lcmp
      // 0d3: ifgt 105
      // 0d6: iload 16
      // 0d8: newarray 10
      // 0da: putfield a/LM.v [I
      // 0dd: iload 15
      // 0df: ifeq 104
      // 0e2: goto 0ef
      // 0e5: ldc2_w -8993423317790524553
      // 0e8: lload 3
      // 0e9: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 0
      // 0f0: goto 0fd
      // 0f3: ldc2_w -8993423317790524553
      // 0f6: lload 3
      // 0f7: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: getfield a/LM.v [I
      // 100: bipush 0
      // 101: invokestatic java/util/Arrays.fill ([II)V
      // 104: aload 0
      // 105: getfield a/LM.v [I
      // 108: arraylength
      // 109: bipush 1
      // 10a: isub
      // 10b: istore 17
      // 10d: bipush 0
      // 10e: istore 18
      // 110: iload 18
      // 112: aload 6
      // 114: invokeinterface java/util/List.size ()I 1
      // 119: if_icmpge 248
      // 11c: aload 6
      // 11e: iload 18
      // 120: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 125: astore 19
      // 127: lconst_1
      // 128: lload 3
      // 129: lcmp
      // 12a: ifgt 258
      // 12d: iload 15
      // 12f: ifne 258
      // 132: aload 19
      // 134: aload 5
      // 136: lload 11
      // 138: aload 2
      // 139: bipush 4
      // 13a: anewarray 72
      // 13d: dup_x1
      // 13e: swap
      // 13f: bipush 3
      // 140: swap
      // 141: aastore
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 2
      // 149: swap
      // 14a: aastore
      // 14b: dup_x1
      // 14c: swap
      // 14d: bipush 1
      // 14e: swap
      // 14f: aastore
      // 150: dup_x1
      // 151: swap
      // 152: bipush 0
      // 153: swap
      // 154: aastore
      // 155: ldc2_w -8992693164833411080
      // 158: lload 3
      // 159: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: iload 17
      // 160: iand
      // 161: istore 20
      // 163: aload 0
      // 164: getfield a/LM.v [I
      // 167: iload 20
      // 169: iaload
      // 16a: ifeq 22f
      // 16d: aload 6
      // 16f: aload 0
      // 170: getfield a/LM.v [I
      // 173: iload 20
      // 175: iaload
      // 176: bipush 1
      // 177: isub
      // 178: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 17d: aload 19
      // 17f: iload 15
      // 181: ifne 473
      // 184: aload 5
      // 186: lload 13
      // 188: aload 2
      // 189: bipush 5
      // 18a: anewarray 72
      // 18d: dup_x1
      // 18e: swap
      // 18f: bipush 4
      // 190: swap
      // 191: aastore
      // 192: dup_x2
      // 193: dup_x2
      // 194: pop
      // 195: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 198: bipush 3
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: bipush 2
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x1
      // 1a1: swap
      // 1a2: bipush 1
      // 1a3: swap
      // 1a4: aastore
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: bipush 0
      // 1a8: swap
      // 1a9: aastore
      // 1aa: ldc2_w -8991444750738117537
      // 1ad: lload 3
      // 1ae: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: lconst_1
      // 1b4: lload 3
      // 1b5: lcmp
      // 1b6: ifge 22c
      // 1b9: iload 15
      // 1bb: ifne 228
      // 1be: goto 1cb
      // 1c1: ldc2_w -8993423317790524553
      // 1c4: lload 3
      // 1c5: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: athrow
      // 1cb: ifeq 221
      // 1ce: goto 1db
      // 1d1: ldc2_w -8993423317790524553
      // 1d4: lload 3
      // 1d5: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: new java/lang/IllegalArgumentException
      // 1de: dup
      // 1df: aload 5
      // 1e1: ifnull 20a
      // 1e4: goto 1f1
      // 1e7: ldc2_w -8993423317790524553
      // 1ea: lload 3
      // 1eb: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: aload 5
      // 1f3: aload 19
      // 1f5: invokeinterface java/util/function/ToIntFunction.applyAsInt (Ljava/lang/Object;)I 2
      // 1fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fd: goto 218
      // 200: ldc2_w -8993423317790524553
      // 203: lload 3
      // 204: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: aload 2
      // 20b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 20e: checkcast java/util/function/Function
      // 211: aload 19
      // 213: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 218: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 21b: pop
      // 21c: aconst_null
      // 21d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 220: athrow
      // 221: iload 20
      // 223: bipush 1
      // 224: iadd
      // 225: iload 17
      // 227: iand
      // 228: istore 20
      // 22a: iload 15
      // 22c: ifeq 163
      // 22f: aload 0
      // 230: getfield a/LM.v [I
      // 233: lconst_1
      // 234: lload 3
      // 235: lcmp
      // 236: ifgt 17d
      // 239: iload 20
      // 23b: iload 18
      // 23d: bipush 1
      // 23e: iadd
      // 23f: iastore
      // 240: iload 15
      // 242: iinc 18 1
      // 245: ifeq 110
      // 248: aload 0
      // 249: lload 3
      // 24a: ldc2_w 3917614132382336213
      // 24d: lcmp
      // 24e: ifge 125
      // 251: getfield a/LM.y I
      // 254: bipush 1
      // 255: isub
      // 256: istore 18
      // 258: iload 18
      // 25a: lload 3
      // 25b: ldc2_w 985375931591660442
      // 25e: lcmp
      // 25f: ifgt 30e
      // 262: iflt 305
      // 265: iload 15
      // 267: lload 3
      // 268: lconst_1
      // 269: lcmp
      // 26a: iflt 312
      // 26d: ifne 310
      // 270: goto 27d
      // 273: ldc2_w -8993423317790524553
      // 276: lload 3
      // 277: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: athrow
      // 27d: aload 0
      // 27e: iload 15
      // 280: ifne 2fc
      // 283: goto 290
      // 286: ldc2_w -8993423317790524553
      // 289: lload 3
      // 28a: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: athrow
      // 290: aload 6
      // 292: aload 0
      // 293: iload 18
      // 295: ldc2_w -8994780664632720333
      // 298: lload 3
      // 299: invokedynamic ï (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: lload 9
      // 2a0: aload 5
      // 2a2: aload 2
      // 2a3: bipush 5
      // 2a4: anewarray 72
      // 2a7: dup_x1
      // 2a8: swap
      // 2a9: bipush 4
      // 2aa: swap
      // 2ab: aastore
      // 2ac: dup_x1
      // 2ad: swap
      // 2ae: bipush 3
      // 2af: swap
      // 2b0: aastore
      // 2b1: dup_x2
      // 2b2: dup_x2
      // 2b3: pop
      // 2b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b7: bipush 2
      // 2b8: swap
      // 2b9: aastore
      // 2ba: dup_x1
      // 2bb: swap
      // 2bc: bipush 1
      // 2bd: swap
      // 2be: aastore
      // 2bf: dup_x1
      // 2c0: swap
      // 2c1: bipush 0
      // 2c2: swap
      // 2c3: aastore
      // 2c4: ldc2_w -8992302446728264611
      // 2c7: lload 3
      // 2c8: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: lload 3
      // 2ce: lconst_1
      // 2cf: lcmp
      // 2d0: iflt 302
      // 2d3: ifge 2fd
      // 2d6: goto 2e3
      // 2d9: ldc2_w -8993423317790524553
      // 2dc: lload 3
      // 2dd: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: athrow
      // 2e3: aload 0
      // 2e4: iload 18
      // 2e6: ldc2_w -8991516217036684261
      // 2e9: lload 3
      // 2ea: invokedynamic ï (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: goto 2fc
      // 2f2: ldc2_w -8993423317790524553
      // 2f5: lload 3
      // 2f6: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: athrow
      // 2fc: pop
      // 2fd: iinc 18 -1
      // 300: iload 15
      // 302: ifeq 258
      // 305: lload 3
      // 306: ldc2_w 124402710875808370
      // 309: lcmp
      // 30a: ifge 258
      // 30d: bipush 0
      // 30e: istore 18
      // 310: iload 18
      // 312: aload 6
      // 314: invokeinterface java/util/List.size ()I 1
      // 319: if_icmpge 48f
      // 31c: aload 6
      // 31e: iload 18
      // 320: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 325: astore 19
      // 327: iload 18
      // 329: istore 20
      // 32b: iload 20
      // 32d: aload 0
      // 32e: getfield a/LM.y I
      // 331: if_icmpge 3bf
      // 334: aload 0
      // 335: lload 3
      // 336: lconst_0
      // 337: lcmp
      // 338: iflt 471
      // 33b: iload 20
      // 33d: iload 15
      // 33f: ifne 468
      // 342: ldc2_w -8994780664632720333
      // 345: lload 3
      // 346: invokedynamic ï (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: aload 19
      // 34d: aload 5
      // 34f: lload 13
      // 351: aload 2
      // 352: bipush 5
      // 353: anewarray 72
      // 356: dup_x1
      // 357: swap
      // 358: bipush 4
      // 359: swap
      // 35a: aastore
      // 35b: dup_x2
      // 35c: dup_x2
      // 35d: pop
      // 35e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 361: bipush 3
      // 362: swap
      // 363: aastore
      // 364: dup_x1
      // 365: swap
      // 366: bipush 2
      // 367: swap
      // 368: aastore
      // 369: dup_x1
      // 36a: swap
      // 36b: bipush 1
      // 36c: swap
      // 36d: aastore
      // 36e: dup_x1
      // 36f: swap
      // 370: bipush 0
      // 371: swap
      // 372: aastore
      // 373: ldc2_w -8991444750738117537
      // 376: lload 3
      // 377: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: lconst_1
      // 37d: lload 3
      // 37e: lcmp
      // 37f: ifgt 3c1
      // 382: iload 15
      // 384: ifne 3c1
      // 387: goto 394
      // 38a: ldc2_w -8993423317790524553
      // 38d: lload 3
      // 38e: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: athrow
      // 394: ifne 3bf
      // 397: goto 3a4
      // 39a: ldc2_w -8993423317790524553
      // 39d: lload 3
      // 39e: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: athrow
      // 3a4: iinc 20 1
      // 3a7: iload 15
      // 3a9: ifeq 32b
      // 3ac: lload 3
      // 3ad: lconst_0
      // 3ae: lcmp
      // 3af: iflt 48a
      // 3b2: goto 3bf
      // 3b5: ldc2_w -8993423317790524553
      // 3b8: lload 3
      // 3b9: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: athrow
      // 3bf: iload 20
      // 3c1: iload 15
      // 3c3: lconst_0
      // 3c4: lload 3
      // 3c5: lcmp
      // 3c6: ifgt 417
      // 3c9: ifne 415
      // 3cc: aload 0
      // 3cd: getfield a/LM.y I
      // 3d0: if_icmpne 406
      // 3d3: goto 3e0
      // 3d6: ldc2_w -8993423317790524553
      // 3d9: lload 3
      // 3da: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: athrow
      // 3e0: aload 0
      // 3e1: iload 18
      // 3e3: aload 19
      // 3e5: ldc2_w -8991854191869332102
      // 3e8: lload 3
      // 3e9: invokedynamic ï (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: lconst_1
      // 3ef: lload 3
      // 3f0: lcmp
      // 3f1: ifge 48a
      // 3f4: iload 15
      // 3f6: ifeq 487
      // 3f9: goto 406
      // 3fc: ldc2_w -8993423317790524553
      // 3ff: lload 3
      // 400: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 405: athrow
      // 406: iload 20
      // 408: goto 415
      // 40b: ldc2_w -8993423317790524553
      // 40e: lload 3
      // 40f: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 414: athrow
      // 415: iload 15
      // 417: lload 3
      // 418: lconst_1
      // 419: lcmp
      // 41a: iflt 422
      // 41d: ifne 476
      // 420: iload 18
      // 422: if_icmpeq 44d
      // 425: goto 432
      // 428: ldc2_w -8993423317790524553
      // 42b: lload 3
      // 42c: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: athrow
      // 432: aload 0
      // 433: iload 20
      // 435: iload 18
      // 437: ldc2_w -8992085780976960847
      // 43a: lload 3
      // 43b: invokedynamic ï (Ljava/lang/Object;IIJJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: goto 44d
      // 443: ldc2_w -8993423317790524553
      // 446: lload 3
      // 447: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44c: athrow
      // 44d: aload 0
      // 44e: iload 15
      // 450: lload 3
      // 451: lconst_0
      // 452: lcmp
      // 453: ifle 47c
      // 456: ifne 47a
      // 459: iload 18
      // 45b: goto 468
      // 45e: ldc2_w -8993423317790524553
      // 461: lload 3
      // 462: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 467: athrow
      // 468: ldc2_w -8994780664632720333
      // 46b: lload 3
      // 46c: invokedynamic ï (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 471: aload 19
      // 473: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 476: ifne 487
      // 479: aload 0
      // 47a: iload 18
      // 47c: aload 19
      // 47e: ldc2_w -8991373671412822080
      // 481: lload 3
      // 482: invokedynamic ï (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 487: iinc 18 1
      // 48a: iload 15
      // 48c: ifeq 310
      // 48f: lconst_0
      // 490: lload 3
      // 491: lcmp
      // 492: ifgt 31c
      // 495: return
      // try (90 -> 99): 100 java/lang/IllegalArgumentException
      // try (104 -> 116): 117 java/lang/IllegalArgumentException
      // try (106 -> 122): 123 java/lang/IllegalArgumentException
      // try (191 -> 243): 244 java/lang/IllegalArgumentException
      // try (202 -> 249): 250 java/lang/IllegalArgumentException
      // try (248 -> 258): 259 java/lang/IllegalArgumentException
      // try (254 -> 268): 268 java/lang/IllegalArgumentException
      // try (313 -> 325): 326 java/lang/IllegalArgumentException
      // try (319 -> 333): 334 java/lang/IllegalArgumentException
      // try (330 -> 384): 385 java/lang/IllegalArgumentException
      // try (338 -> 394): 395 java/lang/IllegalArgumentException
      // try (423 -> 476): 477 java/lang/IllegalArgumentException
      // try (431 -> 482): 483 java/lang/IllegalArgumentException
      // try (481 -> 490): 495 java/lang/IllegalArgumentException
      // try (500 -> 509): 510 java/lang/IllegalArgumentException
      // try (506 -> 526): 527 java/lang/IllegalArgumentException
      // try (514 -> 532): 533 java/lang/IllegalArgumentException
      // try (537 -> 545): 546 java/lang/IllegalArgumentException
      // try (543 -> 556): 557 java/lang/IllegalArgumentException
      // try (561 -> 569): 570 java/lang/IllegalArgumentException
   }

   private int q(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/util/function/ToIntFunction
      // 012: astore 7
      // 014: dup
      // 015: bipush 4
      // 016: aaload
      // 017: checkcast java/util/function/Function
      // 01a: astore 3
      // 01b: dup
      // 01c: bipush 1
      // 01d: aaload
      // 01e: astore 6
      // 020: pop
      // 021: getstatic a/LM.c J
      // 024: lload 4
      // 026: lxor
      // 027: lstore 4
      // 029: lload 4
      // 02b: dup2
      // 02c: ldc2_w 23455868355328
      // 02f: lxor
      // 030: lstore 8
      // 032: dup2
      // 033: ldc2_w 77366458845373
      // 036: lxor
      // 037: lstore 10
      // 039: pop2
      // 03a: aload 0
      // 03b: getfield a/LM.v [I
      // 03e: arraylength
      // 03f: bipush 1
      // 040: isub
      // 041: istore 13
      // 043: ldc2_w 2282157900885916195
      // 046: lload 4
      // 048: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: aload 6
      // 04f: aload 7
      // 051: lload 8
      // 053: aload 3
      // 054: bipush 4
      // 055: anewarray 72
      // 058: dup_x1
      // 059: swap
      // 05a: bipush 3
      // 05b: swap
      // 05c: aastore
      // 05d: dup_x2
      // 05e: dup_x2
      // 05f: pop
      // 060: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 063: bipush 2
      // 064: swap
      // 065: aastore
      // 066: dup_x1
      // 067: swap
      // 068: bipush 1
      // 069: swap
      // 06a: aastore
      // 06b: dup_x1
      // 06c: swap
      // 06d: bipush 0
      // 06e: swap
      // 06f: aastore
      // 070: ldc2_w 2284662580155511679
      // 073: lload 4
      // 075: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: iload 13
      // 07c: iand
      // 07d: istore 14
      // 07f: istore 12
      // 081: aload 0
      // 082: getfield a/LM.v [I
      // 085: iload 14
      // 087: iaload
      // 088: ifeq 11c
      // 08b: aload 0
      // 08c: getfield a/LM.v [I
      // 08f: iload 14
      // 091: iaload
      // 092: bipush 1
      // 093: isub
      // 094: iload 12
      // 096: ifne 11d
      // 099: istore 15
      // 09b: iload 12
      // 09d: ldc2_w -8132339144364513093
      // 0a0: lload 4
      // 0a2: lcmp
      // 0a3: ifgt 119
      // 0a6: ifne 117
      // 0a9: aload 1
      // 0aa: bipush 0
      // 0ab: aaload
      // 0ac: checkcast java/util/List
      // 0af: iload 15
      // 0b1: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0b6: aload 6
      // 0b8: aload 7
      // 0ba: lload 10
      // 0bc: aload 3
      // 0bd: bipush 5
      // 0be: anewarray 72
      // 0c1: dup_x1
      // 0c2: swap
      // 0c3: bipush 4
      // 0c4: swap
      // 0c5: aastore
      // 0c6: dup_x2
      // 0c7: dup_x2
      // 0c8: pop
      // 0c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cc: bipush 3
      // 0cd: swap
      // 0ce: aastore
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: bipush 2
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: bipush 1
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x1
      // 0da: swap
      // 0db: bipush 0
      // 0dc: swap
      // 0dd: aastore
      // 0de: ldc2_w 2283519719652372696
      // 0e1: lload 4
      // 0e3: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: lload 4
      // 0ea: lconst_0
      // 0eb: lcmp
      // 0ec: iflt 115
      // 0ef: ifeq 10e
      // 0f2: goto 100
      // 0f5: ldc2_w 2285498269187434480
      // 0f8: lload 4
      // 0fa: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: iload 15
      // 102: ireturn
      // 103: ldc2_w 2285498269187434480
      // 106: lload 4
      // 108: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: iload 14
      // 110: bipush 1
      // 111: iadd
      // 112: iload 13
      // 114: iand
      // 115: istore 14
      // 117: iload 12
      // 119: ifeq 081
      // 11c: bipush -1
      // 11d: ireturn
      // try (94 -> 147): 148 java/lang/IllegalArgumentException
      // try (100 -> 154): 154 java/lang/IllegalArgumentException
   }

   private static int V(Object[] param0) {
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
      // 04: checkcast java/util/function/ToIntFunction
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: astore 1
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 3
      // 16: pop
      // 17: getstatic a/LM.c J
      // 1a: lload 3
      // 1b: lxor
      // 1c: lstore 3
      // 1d: ldc2_w 7584404531101240389
      // 20: lload 3
      // 21: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: istore 6
      // 28: aload 2
      // 29: iload 6
      // 2b: ifeq 61
      // 2e: ifnull 52
      // 31: goto 3e
      // 34: ldc2_w 7585154523693617412
      // 37: lload 3
      // 38: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 2
      // 3f: aload 1
      // 40: invokeinterface java/util/function/ToIntFunction.applyAsInt (Ljava/lang/Object;)I 2
      // 45: goto 64
      // 48: ldc2_w 7585154523693617412
      // 4b: lload 3
      // 4c: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: bipush 3
      // 54: aaload
      // 55: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 58: checkcast java/util/function/Function
      // 5b: aload 1
      // 5c: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 61: invokestatic java/util/Objects.hashCode (Ljava/lang/Object;)I
      // 64: istore 7
      // 66: iload 7
      // 68: i2l
      // 69: sipush 15651
      // 6c: ldc2_w 5995557762617703133
      // 6f: lload 3
      // 70: lxor
      // 71: invokedynamic o (IJ)J bsm=a/LM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: lmul
      // 77: sipush 22964
      // 7a: ldc2_w 5244704977962234503
      // 7d: lload 3
      // 7e: lxor
      // 7f: invokedynamic n (IJ)I bsm=a/LM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: lushr
      // 85: l2i
      // 86: ireturn
      // try (25 -> 29): 30 java/lang/IllegalArgumentException
      // try (28 -> 38): 38 java/lang/IllegalArgumentException
   }

   private static boolean d(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/util/function/ToIntFunction
      // 11: astore 6
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: astore 1
      // 17: dup
      // 18: bipush 0
      // 19: aaload
      // 1a: astore 2
      // 1b: pop
      // 1c: getstatic a/LM.c J
      // 1f: lload 3
      // 20: lxor
      // 21: lstore 3
      // 22: ldc2_w -2090685399464114184
      // 25: lload 3
      // 26: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 7
      // 2d: aload 6
      // 2f: iload 7
      // 31: ifeq 90
      // 34: ifnull 89
      // 37: goto 44
      // 3a: ldc2_w -2090036564157850951
      // 3d: lload 3
      // 3e: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 6
      // 46: aload 2
      // 47: invokeinterface java/util/function/ToIntFunction.applyAsInt (Ljava/lang/Object;)I 2
      // 4c: iload 7
      // 4e: ifeq 84
      // 51: goto 5e
      // 54: ldc2_w -2090036564157850951
      // 57: lload 3
      // 58: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 6
      // 60: aload 1
      // 61: invokeinterface java/util/function/ToIntFunction.applyAsInt (Ljava/lang/Object;)I 2
      // 66: if_icmpne 87
      // 69: goto 76
      // 6c: ldc2_w -2090036564157850951
      // 6f: lload 3
      // 70: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: bipush 1
      // 77: goto 84
      // 7a: ldc2_w -2090036564157850951
      // 7d: lload 3
      // 7e: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: goto 88
      // 87: bipush 0
      // 88: ireturn
      // 89: aload 0
      // 8a: bipush 4
      // 8b: aaload
      // 8c: aconst_null
      // 8d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 90: checkcast java/util/function/Function
      // 93: astore 8
      // 95: aload 8
      // 97: aload 2
      // 98: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 9d: aload 8
      // 9f: aload 1
      // a0: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // a5: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // a8: ireturn
      // try (29 -> 33): 34 java/lang/IllegalArgumentException
      // try (32 -> 43): 44 java/lang/IllegalArgumentException
      // try (38 -> 52): 53 java/lang/IllegalArgumentException
      // try (48 -> 58): 59 java/lang/IllegalArgumentException
   }

   public void v() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/LM.c J
      // 03: ldc2_w 48475785576341
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 109409224865277
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 20143536880695
      // 13: lxor
      // 14: lstore 5
      // 16: dup2
      // 17: ldc2_w 30362091068250
      // 1a: lxor
      // 1b: lstore 7
      // 1d: pop2
      // 1e: ldc2_w 5364767783460810615
      // 21: lload 1
      // 22: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: istore 9
      // 29: iload 9
      // 2b: aload 0
      // 2c: ldc2_w 5362308721416605807
      // 2f: lload 1
      // 30: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: lload 3
      // 36: bipush 1
      // 37: anewarray 72
      // 3a: dup_x2
      // 3b: dup_x2
      // 3c: pop
      // 3d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40: bipush 0
      // 41: swap
      // 42: aastore
      // 43: ldc2_w 5365231385225717486
      // 46: lload 1
      // 47: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ifeq ef
      // 4f: aload 0
      // 50: getfield a/LM.y I
      // 53: ifne 6e
      // 56: goto 63
      // 59: ldc2_w 5364259419288220214
      // 5c: lload 1
      // 5d: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: return
      // 64: ldc2_w 5364259419288220214
      // 67: lload 1
      // 68: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: getfield a/LM.N [Ljava/lang/Object;
      // 72: bipush 0
      // 73: aload 0
      // 74: getfield a/LM.y I
      // 77: aconst_null
      // 78: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;IILjava/lang/Object;)V
      // 7b: aload 0
      // 7c: sipush 7500
      // 7f: ldc2_w 7838382419046634830
      // 82: lload 1
      // 83: lxor
      // 84: invokedynamic n (IJ)I bsm=a/LM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: putfield a/LM.y I
      // 8c: aload 0
      // 8d: lload 7
      // 8f: bipush 1
      // 90: anewarray 72
      // 93: dup_x2
      // 94: dup_x2
      // 95: pop
      // 96: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 99: bipush 0
      // 9a: swap
      // 9b: aastore
      // 9c: ldc2_w 5363511013486076613
      // 9f: lload 1
      // a0: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: aload 0
      // a6: ldc2_w 5365509228728936038
      // a9: lload 1
      // aa: invokedynamic Å (JJ)La/eU; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: bipush 0
      // b0: lload 5
      // b2: bipush 0
      // b3: lconst_0
      // b4: aconst_null
      // b5: bipush 6
      // b7: anewarray 72
      // ba: dup_x1
      // bb: swap
      // bc: bipush 5
      // bd: swap
      // be: aastore
      // bf: dup_x2
      // c0: dup_x2
      // c1: pop
      // c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c5: bipush 4
      // c6: swap
      // c7: aastore
      // c8: dup_x1
      // c9: swap
      // ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // cd: bipush 3
      // ce: swap
      // cf: aastore
      // d0: dup_x2
      // d1: dup_x2
      // d2: pop
      // d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d6: bipush 2
      // d7: swap
      // d8: aastore
      // d9: dup_x1
      // da: swap
      // db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // de: bipush 1
      // df: swap
      // e0: aastore
      // e1: dup_x1
      // e2: swap
      // e3: bipush 0
      // e4: swap
      // e5: aastore
      // e6: ldc2_w 5365952394311603796
      // e9: lload 1
      // ea: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef: return
      // try (22 -> 44): 45 java/lang/IllegalArgumentException
      // try (41 -> 50): 50 java/lang/IllegalArgumentException
   }

   public void E(int param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/LM.c J
      // 03: ldc2_w 4244725187077
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 83885968279661
      // 0f: lxor
      // 10: lstore 6
      // 12: dup2
      // 13: ldc2_w 130848392163738
      // 16: lxor
      // 17: lstore 8
      // 19: dup2
      // 1a: ldc2_w 57551774017226
      // 1d: lxor
      // 1e: lstore 10
      // 20: pop2
      // 21: ldc2_w -5196217001478401305
      // 24: lload 4
      // 26: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 12
      // 2d: iload 12
      // 2f: aload 0
      // 30: ldc2_w -5189676646727619073
      // 33: lload 4
      // 35: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: lload 6
      // 3c: bipush 1
      // 3d: anewarray 72
      // 40: dup_x2
      // 41: dup_x2
      // 42: pop
      // 43: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 46: bipush 0
      // 47: swap
      // 48: aastore
      // 49: ldc2_w -5195730866150892674
      // 4c: lload 4
      // 4e: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: ifeq ce
      // 56: iload 1
      // 57: aload 0
      // 58: getfield a/LM.y I
      // 5b: invokestatic java/util/Objects.checkIndex (II)I
      // 5e: pop
      // 5f: lload 2
      // 60: lconst_0
      // 61: lcmp
      // 62: ifne 87
      // 65: goto 73
      // 68: ldc2_w -5196729216089239642
      // 6b: lload 4
      // 6d: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: new java/lang/IllegalArgumentException
      // 76: dup
      // 77: aconst_null
      // 78: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 7b: athrow
      // 7c: ldc2_w -5196729216089239642
      // 7f: lload 4
      // 81: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 0
      // 88: lload 10
      // 8a: bipush 1
      // 8b: anewarray 72
      // 8e: dup_x2
      // 8f: dup_x2
      // 90: pop
      // 91: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 94: bipush 0
      // 95: swap
      // 96: aastore
      // 97: ldc2_w -5188380883306455211
      // 9a: lload 4
      // 9c: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: aload 0
      // a2: iload 1
      // a3: lload 2
      // a4: lload 8
      // a6: bipush 3
      // a7: anewarray 72
      // aa: dup_x2
      // ab: dup_x2
      // ac: pop
      // ad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b0: bipush 2
      // b1: swap
      // b2: aastore
      // b3: dup_x2
      // b4: dup_x2
      // b5: pop
      // b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b9: bipush 1
      // ba: swap
      // bb: aastore
      // bc: dup_x1
      // bd: swap
      // be: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c1: bipush 0
      // c2: swap
      // c3: aastore
      // c4: ldc2_w -5195837685398170369
      // c7: lload 4
      // c9: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: return
      // try (22 -> 50): 51 java/lang/IllegalArgumentException
      // try (41 -> 60): 60 java/lang/IllegalArgumentException
   }

   public void f(IntConsumer var1) {
      this.q = Objects.requireNonNull(var1, null);
   }

   public void f(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/LM.c J
      // 03: ldc2_w 41048239261761
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4775567318900189135
      // 0b: lload 2
      // 0c: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/LM.q Ljava/util/function/IntConsumer;
      // 15: astore 5
      // 17: istore 4
      // 19: aload 5
      // 1b: ifnull 5e
      // 1e: iload 1
      // 1f: iload 4
      // 21: ifne 42
      // 24: goto 31
      // 27: ldc2_w -4781234255886465566
      // 2a: lload 2
      // 2b: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: iflt 5e
      // 34: goto 41
      // 37: ldc2_w -4781234255886465566
      // 3a: lload 2
      // 3b: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: iload 1
      // 42: aload 0
      // 43: getfield a/LM.y I
      // 46: if_icmpge 5e
      // 49: aload 5
      // 4b: iload 1
      // 4c: invokeinterface java/util/function/IntConsumer.accept (I)V 2
      // 51: goto 5e
      // 54: ldc2_w -4781234255886465566
      // 57: lload 2
      // 58: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: return
      // try (11 -> 16): 17 java/lang/IllegalArgumentException
      // try (13 -> 22): 23 java/lang/IllegalArgumentException
      // try (28 -> 34): 35 java/lang/IllegalArgumentException
   }

   public boolean j() {
      long var1 = c ^ 77198592027374L;
      long var3 = var1 ^ 134968220482657L;
      d<"ï">(this, new Object[]{var3}, 6851330384464486152L, var1);
      return this.f;
   }

   public int w() {
      long var1 = c ^ 140707850023874L;
      long var3 = var1 ^ 73734238709069L;
      d<"ï">(this, new Object[]{var3}, 448364763178976804L, var1);
      return d<"ï">(this.R, new Object[0], 448669711205892324L, var1);
   }

   public eU Z(int var1) {
      long var2 = c ^ 81734687916541L;
      long var4 = var2 ^ 130433215616882L;
      long var6 = var2 ^ 77120051801971L;
      d<"ï">(this, new Object[]{var4}, -862478021306272741L, var2);
      nV var10000 = this.R;
      Object[] var10004 = new Object[]{null, var6};
      var10004[0] = var1;
      return d<"ï">(var10000, var10004, -862989468004510200L, var2);
   }

   public int l(int var1) {
      long var2 = c ^ 8962458217329L;
      long var4 = var2 ^ 58068802125310L;
      long var6 = var2 ^ 66569232116753L;
      d<"ï">(this, new Object[]{var4}, -7022344647517380969L, var2);
      nV var10000 = this.R;
      Object[] var10004 = new Object[]{null, var6};
      var10004[0] = var1;
      return d<"ï">(var10000, var10004, -7021050322154176784L, var2);
   }

   public int C(int var1) {
      long var2 = c ^ 92788754518090L;
      long var4 = var2 ^ 114978936932037L;
      long var6 = var2 ^ 60716049054193L;
      d<"ï">(this, new Object[]{var4}, 7327570987472364972L, var2);
      nV var10000 = this.R;
      Object[] var10004 = new Object[]{null, var1};
      var10004[0] = var6;
      return d<"ï">(var10000, var10004, 7328010913614938421L, var2);
   }

   public long V(int var1) {
      long var2 = c ^ 35511784470930L;
      long var4 = var2 ^ 31588230213405L;
      long var6 = var2 ^ 107047955994829L;
      d<"ï">(this, new Object[]{var4}, -8329206483716453260L, var2);
      nV var10000 = this.R;
      Object[] var10004 = new Object[]{null, var1};
      var10004[0] = var6;
      return d<"ï">(var10000, var10004, -8327143344853549396L, var2);
   }

   public @Nullable T k(int var1) {
      long var2 = c ^ 6061110021100L;
      long var4 = var2 ^ 63177765068131L;
      long var6 = var2 ^ 80076030447635L;
      d<"ï">(this, new Object[]{var4}, -4749447015926039030L, var2);
      nV var10000 = this.R;
      Object[] var10004 = new Object[]{null, var1};
      var10004[0] = var6;
      return (T)d<"ï">(var10000, var10004, -4752321955484628774L, var2);
   }

   public long Y(int var1) {
      long var2 = c ^ 134934959582709L;
      long var4 = var2 ^ 77302702848890L;
      long var6 = var2 ^ 14155309400286L;
      d<"ï">(this, new Object[]{var4}, -7489508026665510893L, var2);
      nV var10000 = this.R;
      Object[] var10004 = new Object[]{null, var1};
      var10004[0] = var6;
      return d<"ï">(var10000, var10004, -7489399096658336105L, var2);
   }

   public int W() {
      long var1 = c ^ 98921695356272L;
      long var3 = var1 ^ 111113202234367L;
      d<"ï">(this, new Object[]{var3}, -3419692949385244522L, var1);
      return d<"ï">(this.L, new Object[0], -3417644990597537388L, var1);
   }

   public long e(int var1) {
      long var2 = c ^ 140008903902611L;
      long var4 = var2 ^ 74358006108956L;
      long var6 = var2 ^ 83042214949839L;
      d<"ï">(this, new Object[]{var4}, 8100262480649171061L, var2);
      C0R var10000 = this.L;
      Object[] var10004 = new Object[]{null, var1};
      var10004[0] = var6;
      return d<"ï">(var10000, var10004, 8099806566277166181L, var2);
   }

   public long A(int var1) {
      long var2 = c ^ 11433469718702L;
      long var4 = var2 ^ 59994277373473L;
      long var6 = var2 ^ 48892426085366L;
      d<"ï">(this, new Object[]{var4}, 4995790507597202760L, var2);
      C0R var10000 = this.L;
      Object[] var10004 = new Object[]{null, var6};
      var10004[0] = var1;
      return d<"ï">(var10000, var10004, 4995743474380603445L, var2);
   }

   public T N(int var1) {
      long var2 = c ^ 61407353346253L;
      long var4 = var2 ^ 12296710147650L;
      long var6 = var2 ^ 2498266044930L;
      d<"ï">(this, new Object[]{var4}, 7869936174348152107L, var2);
      C0R var10000 = this.L;
      Object[] var10004 = new Object[]{null, var6};
      var10004[0] = var1;
      return (T)d<"ï">(var10000, var10004, 7865707783362236984L, var2);
   }

   @Override
   void I(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 75275798221247L;
      d<"ï">(this, new Object[]{var4}, 6262551085479537662L, var2);
      this.f = (boolean)a<"n">(7500, 7838494695489735126L ^ var2);
      this.A++;
   }

   private void Y(Object[] param1) {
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
      // 004: checkcast a/eU
      // 007: astore 9
      // 009: dup
      // 00a: bipush 3
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 2
      // 013: dup
      // 014: bipush 5
      // 015: aaload
      // 016: astore 4
      // 018: dup
      // 019: bipush 4
      // 01a: aaload
      // 01b: checkcast java/lang/Long
      // 01e: invokevirtual java/lang/Long.longValue ()J
      // 021: lstore 7
      // 023: dup
      // 024: bipush 2
      // 025: aaload
      // 026: checkcast java/lang/Long
      // 029: invokevirtual java/lang/Long.longValue ()J
      // 02c: lstore 5
      // 02e: dup
      // 02f: bipush 1
      // 030: aaload
      // 031: checkcast java/lang/Integer
      // 034: invokevirtual java/lang/Integer.intValue ()I
      // 037: istore 3
      // 038: pop
      // 039: getstatic a/LM.c J
      // 03c: lload 5
      // 03e: lxor
      // 03f: lstore 5
      // 041: lload 5
      // 043: dup2
      // 044: ldc2_w 49090704069780
      // 047: lxor
      // 048: lstore 10
      // 04a: dup2
      // 04b: ldc2_w 138707347111287
      // 04e: lxor
      // 04f: lstore 12
      // 051: dup2
      // 052: ldc2_w 41690481730122
      // 055: lxor
      // 056: lstore 14
      // 058: pop2
      // 059: ldc2_w -8958062220021111258
      // 05c: lload 5
      // 05e: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: istore 16
      // 065: aload 0
      // 066: iload 16
      // 068: ifne 08c
      // 06b: getfield a/LM.f Z
      // 06e: ifeq 08b
      // 071: goto 07f
      // 074: ldc2_w -8956828657733370891
      // 077: lload 5
      // 079: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: return
      // 080: ldc2_w -8956828657733370891
      // 083: lload 5
      // 085: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 0
      // 08c: iload 16
      // 08e: ifne 0e5
      // 091: getfield a/LM.R La/nV;
      // 094: lload 10
      // 096: bipush 1
      // 097: anewarray 72
      // 09a: dup_x2
      // 09b: dup_x2
      // 09c: pop
      // 09d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a0: bipush 0
      // 0a1: swap
      // 0a2: aastore
      // 0a3: ldc2_w -8956892017319413577
      // 0a6: lload 5
      // 0a8: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ifeq 0e4
      // 0b0: goto 0be
      // 0b3: ldc2_w -8956828657733370891
      // 0b6: lload 5
      // 0b8: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: aload 0
      // 0bf: lload 12
      // 0c1: bipush 1
      // 0c2: anewarray 72
      // 0c5: dup_x2
      // 0c6: dup_x2
      // 0c7: pop
      // 0c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cb: bipush 0
      // 0cc: swap
      // 0cd: aastore
      // 0ce: ldc2_w -8958629172335276746
      // 0d1: lload 5
      // 0d3: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: return
      // 0d9: ldc2_w -8956828657733370891
      // 0dc: lload 5
      // 0de: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 0
      // 0e5: getfield a/LM.R La/nV;
      // 0e8: aload 9
      // 0ea: iload 3
      // 0eb: iload 2
      // 0ec: lload 7
      // 0ee: aload 0
      // 0ef: ldc2_w -8955775969872146071
      // 0f2: lload 5
      // 0f4: invokedynamic f (Ljava/lang/Object;JJ)J bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: lload 14
      // 0fb: aload 4
      // 0fd: bipush 7
      // 0ff: anewarray 72
      // 102: dup_x1
      // 103: swap
      // 104: bipush 6
      // 106: swap
      // 107: aastore
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10e: bipush 5
      // 10f: swap
      // 110: aastore
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 117: bipush 4
      // 118: swap
      // 119: aastore
      // 11a: dup_x2
      // 11b: dup_x2
      // 11c: pop
      // 11d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 120: bipush 3
      // 121: swap
      // 122: aastore
      // 123: dup_x1
      // 124: swap
      // 125: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 128: bipush 2
      // 129: swap
      // 12a: aastore
      // 12b: dup_x1
      // 12c: swap
      // 12d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 130: bipush 1
      // 131: swap
      // 132: aastore
      // 133: dup_x1
      // 134: swap
      // 135: bipush 0
      // 136: swap
      // 137: aastore
      // 138: ldc2_w -8957790719120884561
      // 13b: lload 5
      // 13d: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: return
      // try (57 -> 62): 63 java/lang/IllegalArgumentException
      // try (60 -> 68): 68 java/lang/IllegalArgumentException
      // try (73 -> 90): 91 java/lang/IllegalArgumentException
      // try (75 -> 110): 110 java/lang/IllegalArgumentException
   }

   private void N(Object[] param1) {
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
      // 015: dup
      // 016: bipush 2
      // 017: aaload
      // 018: checkcast java/lang/Long
      // 01b: invokevirtual java/lang/Long.longValue ()J
      // 01e: lstore 5
      // 020: pop
      // 021: getstatic a/LM.c J
      // 024: lload 5
      // 026: lxor
      // 027: lstore 5
      // 029: lload 5
      // 02b: dup2
      // 02c: ldc2_w 130626283948602
      // 02f: lxor
      // 030: lstore 7
      // 032: dup2
      // 033: ldc2_w 24804286350495
      // 036: lxor
      // 037: lstore 9
      // 039: dup2
      // 03a: ldc2_w 14871864502531
      // 03d: lxor
      // 03e: lstore 11
      // 040: dup2
      // 041: ldc2_w 57991474253130
      // 044: lxor
      // 045: lstore 13
      // 047: pop2
      // 048: ldc2_w 8326433566561867401
      // 04b: lload 5
      // 04d: invokedynamic ù (JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: istore 15
      // 054: aload 0
      // 055: iload 15
      // 057: ifeq 07b
      // 05a: getfield a/LM.f Z
      // 05d: ifeq 07a
      // 060: goto 06e
      // 063: ldc2_w 8327078006037973960
      // 066: lload 5
      // 068: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: return
      // 06f: ldc2_w 8327078006037973960
      // 072: lload 5
      // 074: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 0
      // 07b: iload 15
      // 07d: lload 5
      // 07f: lconst_1
      // 080: lcmp
      // 081: iflt 0f3
      // 084: ifeq 0f1
      // 087: getfield a/LM.k [J
      // 08a: iload 2
      // 08b: laload
      // 08c: aload 0
      // 08d: getfield a/LM.A J
      // 090: lcmp
      // 091: ifne 0f0
      // 094: goto 0a2
      // 097: ldc2_w 8327078006037973960
      // 09a: lload 5
      // 09c: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 0
      // 0a3: getfield a/LM.L La/C0R;
      // 0a6: aload 0
      // 0a7: getfield a/LM.a [I
      // 0aa: iload 2
      // 0ab: iaload
      // 0ac: lload 9
      // 0ae: dup2_x1
      // 0af: pop2
      // 0b0: lload 3
      // 0b1: aload 0
      // 0b2: getfield a/LM.N [Ljava/lang/Object;
      // 0b5: iload 2
      // 0b6: aaload
      // 0b7: bipush 4
      // 0b8: anewarray 72
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: bipush 3
      // 0be: swap
      // 0bf: aastore
      // 0c0: dup_x2
      // 0c1: dup_x2
      // 0c2: pop
      // 0c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c6: bipush 2
      // 0c7: swap
      // 0c8: aastore
      // 0c9: dup_x1
      // 0ca: swap
      // 0cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ce: bipush 1
      // 0cf: swap
      // 0d0: aastore
      // 0d1: dup_x2
      // 0d2: dup_x2
      // 0d3: pop
      // 0d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d7: bipush 0
      // 0d8: swap
      // 0d9: aastore
      // 0da: ldc2_w 8326234835515108384
      // 0dd: lload 5
      // 0df: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: return
      // 0e5: ldc2_w 8327078006037973960
      // 0e8: lload 5
      // 0ea: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 0
      // 0f1: iload 15
      // 0f3: ifeq 191
      // 0f6: getfield a/LM.L La/C0R;
      // 0f9: lload 7
      // 0fb: bipush 1
      // 0fc: anewarray 72
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 0
      // 106: swap
      // 107: aastore
      // 108: ldc2_w 8325597584731749601
      // 10b: lload 5
      // 10d: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ifeq 149
      // 115: goto 123
      // 118: ldc2_w 8327078006037973960
      // 11b: lload 5
      // 11d: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: aload 0
      // 124: lload 13
      // 126: bipush 1
      // 127: anewarray 72
      // 12a: dup_x2
      // 12b: dup_x2
      // 12c: pop
      // 12d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 130: bipush 0
      // 131: swap
      // 132: aastore
      // 133: ldc2_w 8327653390068677899
      // 136: lload 5
      // 138: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: return
      // 13e: ldc2_w 8327078006037973960
      // 141: lload 5
      // 143: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: aload 0
      // 14a: getfield a/LM.a [I
      // 14d: iload 2
      // 14e: aload 0
      // 14f: getfield a/LM.L La/C0R;
      // 152: aload 0
      // 153: getfield a/LM.x [J
      // 156: iload 2
      // 157: laload
      // 158: lload 3
      // 159: aload 0
      // 15a: getfield a/LM.N [Ljava/lang/Object;
      // 15d: iload 2
      // 15e: aaload
      // 15f: lload 11
      // 161: bipush 4
      // 162: anewarray 72
      // 165: dup_x2
      // 166: dup_x2
      // 167: pop
      // 168: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16b: bipush 3
      // 16c: swap
      // 16d: aastore
      // 16e: dup_x1
      // 16f: swap
      // 170: bipush 2
      // 171: swap
      // 172: aastore
      // 173: dup_x2
      // 174: dup_x2
      // 175: pop
      // 176: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 179: bipush 1
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x2
      // 17d: dup_x2
      // 17e: pop
      // 17f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 182: bipush 0
      // 183: swap
      // 184: aastore
      // 185: ldc2_w 8326669377377037698
      // 188: lload 5
      // 18a: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/LM.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: iastore
      // 190: aload 0
      // 191: getfield a/LM.k [J
      // 194: iload 2
      // 195: aload 0
      // 196: getfield a/LM.A J
      // 199: lastore
      // 19a: return
      // try (46 -> 51): 52 java/lang/IllegalArgumentException
      // try (49 -> 57): 57 java/lang/IllegalArgumentException
      // try (62 -> 75): 76 java/lang/IllegalArgumentException
      // try (68 -> 125): 125 java/lang/IllegalArgumentException
      // try (130 -> 147): 148 java/lang/IllegalArgumentException
      // try (132 -> 167): 167 java/lang/IllegalArgumentException
   }

   private void o(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      long var4 = var2 ^ 72710437620839L;
      d<"ï">(this, new Object[]{var4}, -8416933723491633626L, var2);
      this.f = (boolean)a<"n">(16457, 2296095765284849930L ^ var2);
   }

   private void Q(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      long var4 = var2 ^ 83953912897415L;
      long var6 = var2 ^ 35971541288098L;
      d<"ï">(this.R, new Object[]{var6}, 3648014948865418183L, var2);
      d<"ï">(this.L, new Object[]{var4}, 3656280409780480071L, var2);
   }

   private void X(Object[] var1) {
      int var4 = (Integer)var1[2];
      int var2 = (Integer)var1[1];
      int var3 = (Integer)var1[0];
      System.arraycopy(this.N, var3, this.N, var2, var4);
      System.arraycopy(this.x, var3, this.x, var2, var4);
      System.arraycopy(this.k, var3, this.k, var2, var4);
      System.arraycopy(this.a, var3, this.a, var2, var4);
   }

   private void J(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      int var4 = 2 * this.N.length;
      this.N = Arrays.copyOf(this.N, var4);
      this.x = Arrays.copyOf(this.x, var4);
      this.k = Arrays.copyOf(this.k, var4);
      this.a = Arrays.copyOf(this.a, var4);
      d<"ï">(this.R, new Object[]{var4}, 2947583196311906862L, var2);
      d<"ï">(this.L, new Object[]{var4}, 2952169124809485362L, var2);
   }

   static {
      b();
      long var11 = c ^ 24716881233201L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[4];
      int var16 = 0;
      String var17 = "n)\u00885®+ø\u001b\"«üµä_\u000e\u0003";
      int var18 = "n)\u00885®+ø\u001b\"«üµä_\u000e\u0003".length();
      byte var15 = 0;

      label50:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var26 = var19;
         var10001 = var16++;
         long var34 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var39 = -1;

         while (true) {
            long var21 = var34;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var44 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var39) {
               case 0:
                  var26[var10001] = var44;
                  if (var15 >= var18) {
                     d = var19;
                     h = new ConcurrentHashMap();
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "Xz2Ì\tÛõ¡[=×\u001eMt\u0011j";
                     int var5 = "Xz2Ì\tÛõ¡[=×\u001eMt\u0011j".length();
                     byte var2 = 0;

                     label34:
                     while (true) {
                        int var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var31 = var3++;
                        long var37 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var42 = -1;

                        while (true) {
                           long var8 = var37;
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
                           var44 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var42) {
                              case 0:
                                 var28[var31] = var44;
                                 if (var2 >= var5) {
                                    j = var6;
                                    m = new ConcurrentHashMap();
                                    g = b<"o">(987, var11 ^ 8198179799644134832L);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var31] = var44;
                                 if (var2 < var5) {
                                    continue label34;
                                 }

                                 var4 = "\u0011«\u0088>ó\u001c|&®UZÎP>\u0092R";
                                 var5 = "\u0011«\u0088>ó\u001c|&®UZÎP>\u0092R".length();
                                 var2 = 0;
                           }

                           byte var33 = var2;
                           var2 += 8;
                           var7 = var4.substring(var33, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var31 = var3++;
                           var37 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var42 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var26[var10001] = var44;
                  if (var15 < var18) {
                     continue label50;
                  }

                  var17 = "@¨S\u0003\u0098=(ÿ\u0091õÞ µ¬\u0081\u009c";
                  var18 = "@¨S\u0003\u0098=(ÿ\u0091õÞ µ¬\u0081\u009c".length();
                  var15 = 0;
            }

            byte var30 = var15;
            var15 += 8;
            var20 = var17.substring(var30, var15).getBytes("ISO-8859-1");
            var26 = var19;
            var10001 = var16++;
            var34 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var39 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16995;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = h.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/LM", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = h.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/LM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11949;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = m.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = j[var3];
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
      Object[] var9 = (Object[])n.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            n.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/LM", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = m.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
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
         throw new RuntimeException("a/LM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      }

      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 24;
         case 1 -> 1;
         case 2 -> 48;
         case 3 -> 3;
         case 4 -> 55;
         case 5 -> 15;
         case 6 -> 19;
         case 7 -> 23;
         case 8 -> 25;
         case 9 -> 45;
         case 10 -> 60;
         case 11 -> 39;
         case 12 -> 58;
         case 13 -> 14;
         case 14 -> 29;
         case 15 -> 2;
         case 16 -> 18;
         case 17 -> 38;
         case 18 -> 36;
         case 19 -> 62;
         case 20 -> 61;
         case 21 -> 16;
         case 22 -> 53;
         case 23 -> 43;
         case 24 -> 59;
         case 25 -> 21;
         case 26 -> 47;
         case 27 -> 12;
         case 28 -> 50;
         case 29 -> 32;
         case 30 -> 17;
         case 31 -> 57;
         case 32 -> 42;
         case 33 -> 41;
         case 34 -> 22;
         case 35 -> 49;
         case 36 -> 9;
         case 37 -> 27;
         case 38 -> 63;
         case 39 -> 31;
         case 40 -> 44;
         case 41 -> 54;
         case 42 -> 35;
         case 43 -> 13;
         case 44 -> 11;
         case 45 -> 34;
         case 46 -> 56;
         case 47 -> 4;
         case 48 -> 0;
         case 49 -> 10;
         case 50 -> 30;
         case 51 -> 51;
         case 52 -> 26;
         case 53 -> 28;
         case 54 -> 40;
         case 55 -> 46;
         case 56 -> 52;
         case 57 -> 37;
         case 58 -> 20;
         case 59 -> 33;
         case 60 -> 6;
         case 61 -> 8;
         case 62 -> 5;
         default -> 7;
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

      p[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      o[0] = "4\rw|";
      o[1] = "Z2E\u001c\u000bo/\u0012N\u0013\u001a N\u001cE\u0018\u001ez:";
      o[2] = void.class;
      p[2] = "java/lang/Void";
      o[3] = "_805";
      o[4] = "\u0012GN<o{ggE3~4\u0006iN8znr";
      o[5] = "lI0b~!gF!-\u001f/lM%w";
      o[6] = long.class;
      p[6] = "java/lang/Long";
      o[7] = "Ev\u0012H";
      o[8] = boolean.class;
      p[8] = "java/lang/Boolean";
      o[9] = "q}\u0018}?\u0002\u0004]\u0013r.MeS\u0018y*\u0017\u0011";
      o[10] = "!\"\u0019?\n=*-\bpm='&\b?H\u00109$\u001a3A??\u0006\u0017=A!?*\u00000";
      o[11] = "\u0011>Gb\u0004\u0019d\u001eLm\u0015V\u0005\u0010Gf\u0011\fq";
      o[12] = "xf}rL\u000e\rFv}]AlH}vY\u001b\u0018";
      o[13] = "(o Qf\u0001]O+^wN<A Us\u0014H";
      o[14] = "\u0013yV\u0015";
      o[15] = "\u0010ST\u001c`4es_\u0013q{\u0004}T\u0018u!p";
      o[16] = "H\u007f+\u0016\u0000\u000b=_ \u0019\u0011D\\Q+\u0012\u0015\u001e(";
      o[17] = "\u0000Ch7";
      o[18] = "ik9b\u001a\u0005\u001cK2m\u000bJ}E9f\u000f\u0010\t";
      o[19] = "^\u0002O;p(+\"D4agJ,O?e=>";
      o[20] = int.class;
      p[20] = "java/lang/Integer";
      o[21] = "\u0015C\u0003\u0017(";
      o[22] = "]X\u0011@lZ(x\u001aO}\u0015Iv\u0011DyO=";
      o[23] = "Y\u0004IR\u001aM,$B]\u000b\u0002M*IV\u000fX9";
      o[24] = "Kz>diU>Z5kx\u001a_T>`|@+";
      o[25] = "'}>qM1R]5~\\~3S>uX$G";
      o[26] = "Kh4%0;>H?*!t_F4!%.+";
      o[27] = "eB\u0006VXI\u0010b\rYI\u0006ql\u0006RM\\\u0005";
      o[28] = "/\\\u0010\fr/Z|\u001b\u0003c`;r\u0010\bg:O";
      o[29] = "miHm\u000e+\u0018ICb\u001fdyGHi\u001b>\r";
      o[30] = "\u0007XtU\\&rx\u007fZMi\u0013vtQI3g";
      o[31] = "\u0011`K$i&d@@+xi\u0005NK |3q";
      o[32] = "\u0019xFJUjlXMED%\rVFN@\u007fy";
      o[33] = "6\u000f$\bZ\u001cC//\u0007KS\"!$\fO\tV";
      o[34] = "xq%\u0007`!\rQ.\bqnl_%\u0003u4\u0018";
      o[35] = "9\u0004+&F-L$ )Wb-*+\"S8Y";
      o[36] = "(\u0006\u0004AOP]&\u000fN^\u001f<(\u0004EZEH";
      o[37] = "\u0011?X\u001b";
      o[38] = "5RM\bIk@rF\u0007X$!|M\f\\~U";
      o[39] = "O+A]Kr:\u000bJRZ=[\u0005AY^g/";
      o[40] = "?\u0002\u000b\u0004\u000ftJ\"\u0000\u000b\u001e;+,\u000b\u0000\u001aa_";
      o[41] = "13.kd{D\u0013%du4%\u001d.oqnQ";
      o[42] = "j\u0019\u0013J\u0002C\u001f9\u0018E\u0013\f~7\u0013N\u0017V\n";
      o[43] = "X!e*\u0012z-\u0001n%\u00035L\u000fe.\u0007o8";
      o[44] = "Q\u0012dfGG$2oiV\bE<dbRR1";
      o[45] = "K75z\u000b:>\u0017>u\u001au_\u00195~\u001e/+";
      o[46] = "!\u00126G\u001a\nT2=H\u000bE5<6C\u000f\u001fA";
      o[47] = "R/8Ba\u000b\u000eh(#Nh\u0005h*]l\u0010\rw!G";
      o[48] = "F}_m\u0012\u0011\u001a:O\f\u0010rM\u007fBf\u0005\u0012\u0019}_k}N\u0019-C3\u0003\u001cX}_\f";
      o[49] = "z\u000f7x\u0016\u0005q\u000en|-\u0015@\u00144!]Sz\u0012hz\u0017o-Vg.U\u000fyTz#-";
      o[50] = "S\u001eJ\\\u0006G_^L\u001c6\u0019n\u001aJ\\O\u001c\u0002\u001cE\u0019N\u007f";
      o[51] = "XzO9XIS{\u0016=cybaL`\u0013\u001fXg\u0010;Y#[x\u0018\u007f\\Q\u0012%\u0015nc";
      o[52] = "\"\b830\teR}~A\u0015[\u000f\"<8\u000e7\t-y9mbT,8~\u001f+\t!)A";
      o[53] = "+\u001b6h5\u000e2GsyR\u001d@Lwj-\b!U+/<";
      o[54] = "\u001d\u001a\u0002Do\t\u0016\u001b[@T\u000e'\u0001\u0001\u001d$_\u001d\u0007]Fnc\u001e\u0018U\u0002k\u0011WEX\u0013T";
      o[55] = "d\u001e9Ht\u0011}B|Y\u0013.\u000fIxJl\u0017nP$\u000f}";
      o[56] = "\u001fG\u000fB\u0005Q\u0011AD@t,r^\u0001\u0018\u0004UHX]CNiN\\]\f\u0016T\u0014]\u000e\u001at";
      o[57] = "k-F{[d7jV\u001a\u007f\u0007r,Sj\b=tp\b 4>kxL%Fw6u]\u001a";
      o[58] = "jP\u0006zub6\u0017\u0016\u001b}\u0001sQ\u0013k&;u\rH!\u001a8j\u0005\f$hq7\b\u001d\u001b";
      o[59] = "F\u0015\u0012^?\u0001\u001aR\u0002?\u001ab_\u0014\u0007OlXYH\\\u0005P[F@\u0018\u0000\"\u0012\u001bM\t?";
      o[60] = "\b<||r\u001c\u0003=%xI\u001d2'\u007f%9J\b!#~svYd<?.\u0017@8y.I";
      o[61] = "\u001eEkE\u000eA\u0010C G\u007f s\\e\u001f\u000fEIZ9DEyO^9\u000b\u001dD\u0015_j\u001d\u007f";
      o[62] = "~s\u0019TjcpuRV\u001b\u0007\u0013j\u0017\u000ekg)lKU![*sC\u0011$)c.N\u0000\u001b";
      o[63] = "JOgWi}AN>SR^pTd\u000e\"+JR8Uh\u0017\u001d\u00167\u0001*wI\u0014*\fR";
      o[64] = "\r-nS\u001emQj~2(\u000e\u0014,{BM4\u0012p \bq7\rxd\r\u0003~Puu2";
      o[65] = "-UpG>sq\u0012`&\u0001\u00104TeVm*2\b>\u001cQ)-\u0000z\u0019#`p\rk&";
      o[66] = "V(6T~\u000e])oPE\u0006l35\r5XV5iV\u007fdQ(u\u0011&\bW'0\u0010E";
      o[67] = "\u0010\u0018h\rZOL_xl\\,ICc\u0002E\u0013K])\u001c5\u0013\u0012\\v\u001c\n\u0011\f\u0016hl";
      o[68] = "\u0011\u0012\u000e\u0015{S\u001f\u0014E\u0017\n\u0011|\u000b\u0000OzWF\r\\\u00140k\u0011IS@r\u000bEKNM\n";
      o[69] = "\u00134c\u0002_g\u00185:\u0006dQ)/`[\u00141\u0013)<\u0000^\r\u0015-<O\u00060O,oYd";
      o[70] = "\bA0\u0017]\u000eT\u0006 vpm\u0011@%\u0006\u000eW\u0017\u001c~L2T\b\u0014:I@\u001dU\u0019+v";
      o[71] = "0\bl]3}>\u000e'_B$]\u0011b\u00072yg\u0017>\\xEaW3\u000e};3\u0016c\u0012B";
      o[72] = "_\u0012,0\u000f3SR*p?fb\u0016,0Fh\u000e\u0010#uG\u000b";
      o[73] = "y\\iw^\"r]0se7CGj.\u0015tyA6u_Hz^>1Z:3\u00033 e";
      o[74] = "h\u001b$o\f}d[\"/<5U\u001f$oE&9\u0019+*DElD*k\u00037%\u0019'z<";
      o[75] = "4\rG\u0019bJsW\u0002T\u0013NM\n]\u0016jM!\fRSk.";
      o[76] = "@L2j\u007ffNJyh\u000e.-U<0~b\u0017S`k4^\u0014Lh/1,]\u0011e>\u000e";
      o[77] = "W\u001a\u0012\n\u0016\u0007\u000b]\u0002k\u000bdN\u001b\u0007\u001bE^HG\\Qy]WO\u0018T\u000b\u0014\nB\tk";
      o[78] = "\u007f\u0017F\fP]#PVma>f\u0016S\u001d\u0003\u0004`J\bW?S$E\\\u0015_\u0007&XQm";
      o[79] = "G\u001e$Vu<I\u0018oT\u0004d*\u0007*\ft8\u0010\u0001vW>\u0004\u0013\u001e~\u0013;vZCs\u0002\u0004";
      o[80] = "\u001bwy)mQ\u0010v -VI!lzp&\u0007\u001bj&+l;\u001d*+yiEOk{eV";
      o[81] = "&\u0019\u00072-\r.\u0006\f(O\u0012\u0017\u001e[)?I-\u0018\u0007ruu.\u0007\u000f6p\u0007gZ\u0002'O";
      o[82] = "Sf:\u0016\u0013q\u000f!*w2\u0012\t$(\u0006\u001e/S%{\u0010";
      o[83] = "\u0003!M\u0016\u0013\b_f]w\u0005k\u001a X\u0007@Q\u001c|\u0003M|\u0006XsW\u000f\u001cRZnZw";
      o[84] = "Jm\u0003\u001e\u007fVDkH\u001c\u000e('t\rD~R\u001drQ\u001f4n\u001aoMXm\u0002\u001c`\bY\u000e";
      o[85] = "zM\t:=!qLP>\u00067@V\ncvwzPV8<K-\u0014Yl~+y\u0016Da\u0006";
      o[86] = "\u001b\u001d?1%\u000bGZ/P\nh\u0010\u001f\":2\bD\u001d?7J\u0005@O%(*QBR(Ps\u000e\u0017Xp\":S\u001aIO";
      o[87] = "F\f%#u1\u001aK5B\\R_\r02&hYQkx\u001akFY/}h\"\u001bT>B";
      o[88] = "\u000e\u001b=Y3H\u0000\u001dv[B\rc\u00023\u00032LY\u0004oXxp\u000e@`\f:\u0010ZB}\u0001B";
      o[89] = "j4P`cWa5\tdXVP/S9(\u0001j)\u000fbb=l-\u000f-:\u00006,\\;X";
      o[90] = "\u000bD,&SIW\u0003<GX*\u0000F1-DJTD, <\u0016T\u00140xBD\u0015D,G\u0005L\u0007\u0001c5L\u0011\n\u0010\\";
      o[91] = "af\b|yp=!\u0018\u001dG\u0013xg\u001dm*)~;F'\u0016*a3\u0002\"dc<>\u0013\u001d";
      o[92] = "kk\u000frrS7,\u001f\u0013\\0rj\u001ac!\nt6A)\u001d]09\u0015k}\t2$\u0018\u0013";
      o[93] = "m>y*p'tb<;\u0017\u0004\u0006i8(h!gpdmy";
      o[94] = "%3\u001c8\u001fNyt\fY9-.1\u00013\bMz3\u001c>p\u0011zc\u0000f\u000eC;3\u001cY";
      o[95] = "\u0019?sQ3\u001eExc00}\u0000>f@`G\u0006b=\n\\@\u001b~zS0F\u0014;{0";
      o[96] = "U\u001e\u001cr\u007f4\tY\f\u0013wW^\u001c\u0001yh7\n\u001e\u001ct\u0010k\nN\u0000,n9K\u001e\u001c\u0013)1Y[Sa`lTJl";
      o[97] = "htG\u0017V]q(\u0002\u00061[\u0003#\u0006\u0015N[b:ZP_";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4], false, LM.class.getClassLoader());
            o[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            o[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  o[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(410343537440877L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            o[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(410343537440877L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  o[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(410343537440877L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 234 && var8 != 197 && var8 != 'q') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)o[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)o[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 197) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/LM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
