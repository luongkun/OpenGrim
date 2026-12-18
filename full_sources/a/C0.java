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

public class C0 implements pW {
   private static final long L;
   private static final long h;
   private static final long Z;
   private static final long i;
   private static final long q;
   private static final long a;
   private static final long N;
   private static final long X;
   private final OB C;
   private @Nullable i2 S;
   private int W;
   private @Nullable String[] K;
   private int G;
   private @Nullable String[] Y;
   private int p;
   private @Nullable MQ c;
   private @Nullable i2 U;
   private @Nullable Po J;
   private long m;
   private final @Nullable IO[] P;
   private @Nullable lM Q;
   private @Nullable lP B;
   private boolean s;
   private @Nullable lu M;
   private @Nullable f o;
   private @Nullable t j;
   private @Nullable t f;
   private @Nullable t t;
   private long d;
   private boolean k;
   boolean T;
   private static final long b = odd.oU(MethodHandles.lookup().lookupClass());
   private static final long[] e;
   private static final ConcurrentMap g;
   private static final Map l = new HashMap(13);
   private static final long n;
   private static final Object[] r = new Object[254];
   private static final String[] u = new String[254];

   C0(OB var1, long var2) {
      var2 = b ^ var2;
      super();
      this.W = b<"P">(b<"O">(-4061635673599753765L, var2), -4053557800701853255L, var2);
      this.P = new IO[5];
      this.C = var1;
   }

   @Nullable i2 f(Object[] var1) {
      return this.S;
   }

   void B(Object @Nullable [] var1) {
      long var3 = (Long)var1[1];
      i2 var2 = (i2)var1[0];
      var3 = b ^ var3;
      long var5 = var3 ^ 32643107494848L;

      try {
         if (var2 != this.S) {
            this.S = var2;
            b<"P">(this, new Object[]{var5}, -2853260010542971712L, var3);
         }
      } catch (IllegalArgumentException var7) {
         throw b<"x">(var7, -2863417821053024498L, var3);
      }
   }

   int y(Object[] var1) {
      return this.W;
   }

   @Override
   public boolean Z(String var1) {
      long var2 = b ^ 18134791304145L;
      long var4 = var2 ^ 18265915181077L;
      String var6 = b<"x">(-2537995429850957921L, var2);

      try {
         String[] var10000 = this.K;
         int var10001 = this.G;
         Object[] var10005 = new Object[]{null, null, var1, var4};
         var10005[1] = var10001;
         var10005[0] = var10000;
         int var8 = b<"x">(var10005, -2524705339629709751L, var2);
         if (var6 != null) {
            return (boolean)var8;
         }

         if (var8 >= 0) {
            return true;
         }
      } catch (IllegalArgumentException var7) {
         throw b<"x">(var7, -2534382806298098791L, var2);
      }

      return false;
   }

   @Override
   public boolean k(String var1) {
      long var2 = b ^ 33000832949976L;
      long var4 = var2 ^ 33952022996252L;
      String var6 = b<"x">(3588864122840472214L, var2);

      try {
         String[] var10000 = this.Y;
         int var10001 = this.p;
         Object[] var10005 = new Object[]{null, null, var1, var4};
         var10005[1] = var10001;
         var10005[0] = var10000;
         int var8 = b<"x">(var10005, 3602738566921272128L, var2);
         if (var6 != null) {
            return (boolean)var8;
         }

         if (var8 >= 0) {
            return true;
         }
      } catch (IllegalArgumentException var7) {
         throw b<"x">(var7, 3593061330398572176L, var2);
      }

      return false;
   }

   public void e(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0.b J
      // 003: ldc2_w 78512519112185
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 78660554333757
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 45967886282025
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 11128148120287
      // 01b: lxor
      // 01c: lstore 9
      // 01e: pop2
      // 01f: ldc2_w 787968908701196727
      // 022: lload 3
      // 023: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 0
      // 029: getfield a/C0.K [Ljava/lang/String;
      // 02c: aload 0
      // 02d: getfield a/C0.G I
      // 030: aload 1
      // 031: lload 5
      // 033: bipush 4
      // 034: anewarray 4
      // 037: dup_x2
      // 038: dup_x2
      // 039: pop
      // 03a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03d: bipush 3
      // 03e: swap
      // 03f: aastore
      // 040: dup_x1
      // 041: swap
      // 042: bipush 2
      // 043: swap
      // 044: aastore
      // 045: dup_x1
      // 046: swap
      // 047: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04a: bipush 1
      // 04b: swap
      // 04c: aastore
      // 04d: dup_x1
      // 04e: swap
      // 04f: bipush 0
      // 050: swap
      // 051: aastore
      // 052: ldc2_w 783106029802094689
      // 055: lload 3
      // 056: invokedynamic x (Ljava/lang/Object;JJ)I bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: istore 12
      // 05d: astore 11
      // 05f: iload 2
      // 060: iload 12
      // 062: aload 11
      // 064: ifnonnull 078
      // 067: iflt 07b
      // 06a: goto 077
      // 06d: ldc2_w 791586068040930737
      // 070: lload 3
      // 071: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: bipush 1
      // 078: goto 07c
      // 07b: bipush 0
      // 07c: if_icmpne 080
      // 07f: return
      // 080: iload 2
      // 081: ifeq 0d9
      // 084: aload 0
      // 085: aload 0
      // 086: getfield a/C0.K [Ljava/lang/String;
      // 089: aload 0
      // 08a: getfield a/C0.G I
      // 08d: lload 7
      // 08f: dup2_x1
      // 090: pop2
      // 091: aload 1
      // 092: bipush 4
      // 093: anewarray 4
      // 096: dup_x1
      // 097: swap
      // 098: bipush 3
      // 099: swap
      // 09a: aastore
      // 09b: dup_x1
      // 09c: swap
      // 09d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a0: bipush 2
      // 0a1: swap
      // 0a2: aastore
      // 0a3: dup_x2
      // 0a4: dup_x2
      // 0a5: pop
      // 0a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a9: bipush 1
      // 0aa: swap
      // 0ab: aastore
      // 0ac: dup_x1
      // 0ad: swap
      // 0ae: bipush 0
      // 0af: swap
      // 0b0: aastore
      // 0b1: ldc2_w 789904932453744141
      // 0b4: lload 3
      // 0b5: invokedynamic x (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: putfield a/C0.K [Ljava/lang/String;
      // 0bd: aload 11
      // 0bf: aload 0
      // 0c0: dup
      // 0c1: getfield a/C0.G I
      // 0c4: bipush 1
      // 0c5: iadd
      // 0c6: putfield a/C0.G I
      // 0c9: ifnull 107
      // 0cc: goto 0d9
      // 0cf: ldc2_w 791586068040930737
      // 0d2: lload 3
      // 0d3: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 0
      // 0da: getfield a/C0.K [Ljava/lang/String;
      // 0dd: iload 12
      // 0df: aload 0
      // 0e0: getfield a/C0.K [Ljava/lang/String;
      // 0e3: aload 0
      // 0e4: dup
      // 0e5: getfield a/C0.G I
      // 0e8: bipush 1
      // 0e9: isub
      // 0ea: dup_x1
      // 0eb: putfield a/C0.G I
      // 0ee: aaload
      // 0ef: aastore
      // 0f0: aload 0
      // 0f1: getfield a/C0.K [Ljava/lang/String;
      // 0f4: aload 0
      // 0f5: getfield a/C0.G I
      // 0f8: aconst_null
      // 0f9: aastore
      // 0fa: goto 107
      // 0fd: ldc2_w 791586068040930737
      // 100: lload 3
      // 101: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 0
      // 108: lload 9
      // 10a: bipush 1
      // 10b: anewarray 4
      // 10e: dup_x2
      // 10f: dup_x2
      // 110: pop
      // 111: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 114: bipush 0
      // 115: swap
      // 116: aastore
      // 117: ldc2_w 788269479689544552
      // 11a: lload 3
      // 11b: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: return
      // try (57 -> 62): 63 java/lang/IllegalArgumentException
      // try (72 -> 120): 121 java/lang/IllegalArgumentException
      // try (74 -> 145): 146 java/lang/IllegalArgumentException
   }

   public void V(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0.b J
      // 003: ldc2_w 39859851528316
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 40278486643640
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 82352727195820
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 115682793865050
      // 01b: lxor
      // 01c: lstore 9
      // 01e: pop2
      // 01f: ldc2_w 7451784634056739890
      // 022: lload 3
      // 023: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 0
      // 029: getfield a/C0.Y [Ljava/lang/String;
      // 02c: aload 0
      // 02d: getfield a/C0.p I
      // 030: aload 1
      // 031: lload 5
      // 033: bipush 4
      // 034: anewarray 4
      // 037: dup_x2
      // 038: dup_x2
      // 039: pop
      // 03a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03d: bipush 3
      // 03e: swap
      // 03f: aastore
      // 040: dup_x1
      // 041: swap
      // 042: bipush 2
      // 043: swap
      // 044: aastore
      // 045: dup_x1
      // 046: swap
      // 047: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04a: bipush 1
      // 04b: swap
      // 04c: aastore
      // 04d: dup_x1
      // 04e: swap
      // 04f: bipush 0
      // 050: swap
      // 051: aastore
      // 052: ldc2_w 7447623239063793124
      // 055: lload 3
      // 056: invokedynamic x (Ljava/lang/Object;JJ)I bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: istore 12
      // 05d: astore 11
      // 05f: iload 2
      // 060: iload 12
      // 062: aload 11
      // 064: ifnonnull 078
      // 067: iflt 07b
      // 06a: goto 077
      // 06d: ldc2_w 7456030778388854836
      // 070: lload 3
      // 071: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: bipush 1
      // 078: goto 07c
      // 07b: bipush 0
      // 07c: if_icmpne 080
      // 07f: return
      // 080: iload 2
      // 081: ifeq 0d9
      // 084: aload 0
      // 085: aload 0
      // 086: getfield a/C0.Y [Ljava/lang/String;
      // 089: aload 0
      // 08a: getfield a/C0.p I
      // 08d: lload 7
      // 08f: dup2_x1
      // 090: pop2
      // 091: aload 1
      // 092: bipush 4
      // 093: anewarray 4
      // 096: dup_x1
      // 097: swap
      // 098: bipush 3
      // 099: swap
      // 09a: aastore
      // 09b: dup_x1
      // 09c: swap
      // 09d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a0: bipush 2
      // 0a1: swap
      // 0a2: aastore
      // 0a3: dup_x2
      // 0a4: dup_x2
      // 0a5: pop
      // 0a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a9: bipush 1
      // 0aa: swap
      // 0ab: aastore
      // 0ac: dup_x1
      // 0ad: swap
      // 0ae: bipush 0
      // 0af: swap
      // 0b0: aastore
      // 0b1: ldc2_w 7454351773189182344
      // 0b4: lload 3
      // 0b5: invokedynamic x (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: putfield a/C0.Y [Ljava/lang/String;
      // 0bd: aload 11
      // 0bf: aload 0
      // 0c0: dup
      // 0c1: getfield a/C0.p I
      // 0c4: bipush 1
      // 0c5: iadd
      // 0c6: putfield a/C0.p I
      // 0c9: ifnull 107
      // 0cc: goto 0d9
      // 0cf: ldc2_w 7456030778388854836
      // 0d2: lload 3
      // 0d3: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 0
      // 0da: getfield a/C0.Y [Ljava/lang/String;
      // 0dd: iload 12
      // 0df: aload 0
      // 0e0: getfield a/C0.Y [Ljava/lang/String;
      // 0e3: aload 0
      // 0e4: dup
      // 0e5: getfield a/C0.p I
      // 0e8: bipush 1
      // 0e9: isub
      // 0ea: dup_x1
      // 0eb: putfield a/C0.p I
      // 0ee: aaload
      // 0ef: aastore
      // 0f0: aload 0
      // 0f1: getfield a/C0.Y [Ljava/lang/String;
      // 0f4: aload 0
      // 0f5: getfield a/C0.p I
      // 0f8: aconst_null
      // 0f9: aastore
      // 0fa: goto 107
      // 0fd: ldc2_w 7456030778388854836
      // 100: lload 3
      // 101: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 0
      // 108: lload 9
      // 10a: bipush 1
      // 10b: anewarray 4
      // 10e: dup_x2
      // 10f: dup_x2
      // 110: pop
      // 111: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 114: bipush 0
      // 115: swap
      // 116: aastore
      // 117: ldc2_w 7454897480776814317
      // 11a: lload 3
      // 11b: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: return
      // try (57 -> 62): 63 java/lang/IllegalArgumentException
      // try (72 -> 120): 121 java/lang/IllegalArgumentException
      // try (74 -> 145): 146 java/lang/IllegalArgumentException
   }

   private void L(Object[] param1) {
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
      // 0c: getstatic a/C0.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 62397303583903
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 3967415087496944727
      // 1e: lload 2
      // 1f: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: aload 6
      // 29: ifnonnull 4d
      // 2c: getfield a/C0.S La/i2;
      // 2f: ifnull 94
      // 32: goto 3f
      // 35: ldc2_w 3971116977901168721
      // 38: lload 2
      // 39: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: goto 4d
      // 43: ldc2_w 3971116977901168721
      // 46: lload 2
      // 47: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 6
      // 4f: ifnonnull 7c
      // 52: getfield a/C0.S La/i2;
      // 55: ldc2_w 3967849458138407395
      // 58: lload 2
      // 59: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ifeq 94
      // 61: goto 6e
      // 64: ldc2_w 3971116977901168721
      // 67: lload 2
      // 68: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: goto 7c
      // 72: ldc2_w 3971116977901168721
      // 75: lload 2
      // 76: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: lload 4
      // 7e: bipush 1
      // 7f: anewarray 4
      // 82: dup_x2
      // 83: dup_x2
      // 84: pop
      // 85: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 88: bipush 0
      // 89: swap
      // 8a: aastore
      // 8b: ldc2_w 3978941624159611807
      // 8e: lload 2
      // 8f: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: return
      // try (22 -> 27): 28 java/lang/IllegalArgumentException
      // try (25 -> 33): 34 java/lang/IllegalArgumentException
      // try (38 -> 45): 46 java/lang/IllegalArgumentException
      // try (40 -> 51): 52 java/lang/IllegalArgumentException
   }

   private static int x(@Nullable Object[] param0) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 3
      // 0b: dup
      // 0c: bipush 3
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 1
      // 15: dup
      // 16: bipush 0
      // 17: aaload
      // 18: checkcast [Ljava/lang/String;
      // 1b: astore 5
      // 1d: pop
      // 1e: getstatic a/C0.b J
      // 21: lload 1
      // 22: lxor
      // 23: lstore 1
      // 24: ldc2_w -293478808572325707
      // 27: lload 1
      // 28: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: bipush 0
      // 2e: istore 7
      // 30: astore 6
      // 32: iload 7
      // 34: iload 3
      // 35: if_icmpge 7e
      // 38: aload 0
      // 39: bipush 2
      // 3a: aaload
      // 3b: checkcast java/lang/String
      // 3e: aload 5
      // 40: iload 7
      // 42: aaload
      // 43: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 46: aload 6
      // 48: lconst_0
      // 49: lload 1
      // 4a: lcmp
      // 4b: ifgt 53
      // 4e: ifnonnull 85
      // 51: aload 6
      // 53: ifnonnull 75
      // 56: goto 63
      // 59: ldc2_w -288669847634271053
      // 5c: lload 1
      // 5d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: ifeq 76
      // 66: goto 73
      // 69: ldc2_w -288669847634271053
      // 6c: lload 1
      // 6d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: iload 7
      // 75: ireturn
      // 76: iinc 7 1
      // 79: aload 6
      // 7b: ifnull 32
      // 7e: lload 1
      // 7f: lconst_1
      // 80: lcmp
      // 81: ifle 38
      // 84: bipush -1
      // 85: ireturn
      // try (32 -> 48): 49 java/lang/IllegalArgumentException
      // try (46 -> 54): 55 java/lang/IllegalArgumentException
   }

   private static @Nullable String[] T(@Nullable Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast [Ljava/lang/String;
      // 11: astore 2
      // 12: dup
      // 13: bipush 1
      // 14: aaload
      // 15: checkcast java/lang/Long
      // 18: invokevirtual java/lang/Long.longValue ()J
      // 1b: lstore 4
      // 1d: dup
      // 1e: bipush 3
      // 1f: aaload
      // 20: checkcast java/lang/String
      // 23: astore 3
      // 24: pop
      // 25: getstatic a/C0.b J
      // 28: lload 4
      // 2a: lxor
      // 2b: lstore 4
      // 2d: ldc2_w -8576765946518084703
      // 30: lload 4
      // 32: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: astore 6
      // 39: aload 2
      // 3a: aload 6
      // 3c: ifnonnull 63
      // 3f: ifnonnull 62
      // 42: goto 50
      // 45: ldc2_w -8581013112783972441
      // 48: lload 4
      // 4a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: bipush 2
      // 51: anewarray 159
      // 54: goto 97
      // 57: ldc2_w -8581013112783972441
      // 5a: lload 4
      // 5c: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 2
      // 63: aload 6
      // 65: ifnonnull 93
      // 68: arraylength
      // 69: iload 1
      // 6a: if_icmpne 96
      // 6d: goto 7b
      // 70: ldc2_w -8581013112783972441
      // 73: lload 4
      // 75: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 2
      // 7c: bipush 2
      // 7d: iload 1
      // 7e: imul
      // 7f: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 82: checkcast [Ljava/lang/String;
      // 85: goto 93
      // 88: ldc2_w -8581013112783972441
      // 8b: lload 4
      // 8d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: goto 97
      // 96: aload 2
      // 97: astore 7
      // 99: aload 7
      // 9b: iload 1
      // 9c: aload 3
      // 9d: aastore
      // 9e: aload 7
      // a0: areturn
      // try (32 -> 36): 37 java/lang/IllegalArgumentException
      // try (35 -> 44): 44 java/lang/IllegalArgumentException
      // try (49 -> 54): 55 java/lang/IllegalArgumentException
      // try (51 -> 65): 66 java/lang/IllegalArgumentException
   }

   public void x(CD param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0.b J
      // 003: ldc2_w 93330204459367
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 89912885226977
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 13733420514068
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w -1265091455839435479
      // 01b: lload 3
      // 01c: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 9
      // 023: iload 2
      // 024: aload 9
      // 026: ifnonnull 059
      // 029: ifeq 055
      // 02c: goto 039
      // 02f: ldc2_w -1269358825964916433
      // 032: lload 3
      // 033: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: aload 0
      // 03a: getfield a/C0.W I
      // 03d: aload 1
      // 03e: ldc2_w -1264145768266585997
      // 041: lload 3
      // 042: invokedynamic P (Ljava/lang/Object;JJ)I bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ior
      // 048: goto 066
      // 04b: ldc2_w -1269358825964916433
      // 04e: lload 3
      // 04f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 0
      // 056: getfield a/C0.W I
      // 059: aload 1
      // 05a: ldc2_w -1264145768266585997
      // 05d: lload 3
      // 05e: invokedynamic P (Ljava/lang/Object;JJ)I bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: bipush -1
      // 064: ixor
      // 065: iand
      // 066: istore 10
      // 068: aload 9
      // 06a: ifnonnull 0a8
      // 06d: iload 10
      // 06f: aload 0
      // 070: getfield a/C0.W I
      // 073: if_icmpeq 144
      // 076: goto 083
      // 079: ldc2_w -1269358825964916433
      // 07c: lload 3
      // 07d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 0
      // 084: aload 9
      // 086: ifnonnull 0bd
      // 089: goto 096
      // 08c: ldc2_w -1269358825964916433
      // 08f: lload 3
      // 090: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: iload 10
      // 098: putfield a/C0.W I
      // 09b: goto 0a8
      // 09e: ldc2_w -1269358825964916433
      // 0a1: lload 3
      // 0a2: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: getfield a/C0.S La/i2;
      // 0ac: ifnull 105
      // 0af: aload 0
      // 0b0: goto 0bd
      // 0b3: ldc2_w -1269358825964916433
      // 0b6: lload 3
      // 0b7: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: aload 9
      // 0bf: ifnonnull 0ed
      // 0c2: getfield a/C0.S La/i2;
      // 0c5: aload 1
      // 0c6: ldc2_w -1269551064790266122
      // 0c9: lload 3
      // 0ca: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ifeq 105
      // 0d2: goto 0df
      // 0d5: ldc2_w -1269358825964916433
      // 0d8: lload 3
      // 0d9: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: aload 0
      // 0e0: goto 0ed
      // 0e3: ldc2_w -1269358825964916433
      // 0e6: lload 3
      // 0e7: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: lload 5
      // 0ef: bipush 1
      // 0f0: anewarray 4
      // 0f3: dup_x2
      // 0f4: dup_x2
      // 0f5: pop
      // 0f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f9: bipush 0
      // 0fa: swap
      // 0fb: aastore
      // 0fc: ldc2_w -1277224227278916895
      // 0ff: lload 3
      // 100: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: aload 1
      // 106: ldc2_w -1261571270947575579
      // 109: lload 3
      // 10a: invokedynamic O (JJ)La/CD; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: if_acmpne 144
      // 112: aload 0
      // 113: getfield a/C0.C La/OB;
      // 116: iload 2
      // 117: lload 7
      // 119: bipush 2
      // 11a: anewarray 4
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 1
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 12b: bipush 0
      // 12c: swap
      // 12d: aastore
      // 12e: ldc2_w -1262960624328847425
      // 131: lload 3
      // 132: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: goto 144
      // 13a: ldc2_w -1269358825964916433
      // 13d: lload 3
      // 13e: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: return
      // try (18 -> 22): 23 java/lang/IllegalArgumentException
      // try (21 -> 35): 35 java/lang/IllegalArgumentException
      // try (49 -> 55): 56 java/lang/IllegalArgumentException
      // try (51 -> 63): 64 java/lang/IllegalArgumentException
      // try (60 -> 70): 71 java/lang/IllegalArgumentException
      // try (75 -> 79): 80 java/lang/IllegalArgumentException
      // try (84 -> 92): 93 java/lang/IllegalArgumentException
      // try (86 -> 98): 99 java/lang/IllegalArgumentException
      // try (116 -> 143): 144 java/lang/IllegalArgumentException
   }

   boolean r(Object[] param1) {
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
      // 0c: getstatic a/C0.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: aload 0
      // 13: getfield a/C0.S La/i2;
      // 16: ifnonnull 4c
      // 19: aload 0
      // 1a: getfield a/C0.c La/MQ;
      // 1d: ifnonnull 4c
      // 20: goto 2d
      // 23: ldc2_w 823412367457670176
      // 26: lload 2
      // 27: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: getfield a/C0.C La/OB;
      // 31: ldc2_w 825648087413299121
      // 34: lload 2
      // 35: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: lconst_0
      // 3b: lcmp
      // 3c: ifeq 5a
      // 3f: goto 4c
      // 42: ldc2_w 823412367457670176
      // 45: lload 2
      // 46: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: bipush 1
      // 4d: goto 5b
      // 50: ldc2_w 823412367457670176
      // 53: lload 2
      // 54: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: bipush 0
      // 5b: ireturn
      // try (12 -> 18): 19 java/lang/IllegalArgumentException
      // try (15 -> 31): 32 java/lang/IllegalArgumentException
      // try (23 -> 38): 38 java/lang/IllegalArgumentException
   }

   void R(Object[] param1) {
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
      // 0c: getstatic a/C0.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 51222358393200
      // 17: lxor
      // 18: dup2
      // 19: bipush 32
      // 1b: lushr
      // 1c: l2i
      // 1d: istore 4
      // 1f: dup2
      // 20: bipush 32
      // 22: lshl
      // 23: bipush 48
      // 25: lushr
      // 26: l2i
      // 27: istore 5
      // 29: dup2
      // 2a: bipush 48
      // 2c: lshl
      // 2d: bipush 48
      // 2f: lushr
      // 30: l2i
      // 31: istore 6
      // 33: pop2
      // 34: dup2
      // 35: ldc2_w 101389107022062
      // 38: lxor
      // 39: lstore 7
      // 3b: pop2
      // 3c: aload 0
      // 3d: getfield a/C0.C La/OB;
      // 40: ldc2_w -6005706554149571768
      // 43: lload 2
      // 44: invokedynamic P (Ljava/lang/Object;JJ)La/cJ; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: astore 9
      // 4b: aload 9
      // 4d: ifnull c0
      // 50: aload 0
      // 51: lload 7
      // 53: bipush 1
      // 54: anewarray 4
      // 57: dup_x2
      // 58: dup_x2
      // 59: pop
      // 5a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d: bipush 0
      // 5e: swap
      // 5f: aastore
      // 60: ldc2_w -6006971130540906244
      // 63: lload 2
      // 64: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ifeq c0
      // 6c: goto 79
      // 6f: ldc2_w -5999791362579893263
      // 72: lload 2
      // 73: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 9
      // 7b: aload 0
      // 7c: getfield a/C0.C La/OB;
      // 7f: iload 4
      // 81: swap
      // 82: iload 5
      // 84: i2s
      // 85: swap
      // 86: iload 6
      // 88: i2c
      // 89: bipush 4
      // 8a: anewarray 4
      // 8d: dup_x1
      // 8e: swap
      // 8f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 92: bipush 3
      // 93: swap
      // 94: aastore
      // 95: dup_x1
      // 96: swap
      // 97: bipush 2
      // 98: swap
      // 99: aastore
      // 9a: dup_x1
      // 9b: swap
      // 9c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9f: bipush 1
      // a0: swap
      // a1: aastore
      // a2: dup_x1
      // a3: swap
      // a4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a7: bipush 0
      // a8: swap
      // a9: aastore
      // aa: ldc2_w -6002101881696218454
      // ad: lload 2
      // ae: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: goto c0
      // b6: ldc2_w -5999791362579893263
      // b9: lload 2
      // ba: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: return
      // try (47 -> 64): 65 java/lang/IllegalArgumentException
      // try (49 -> 107): 108 java/lang/IllegalArgumentException
   }

   void h(Object[] param1) {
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
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 5
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast a/Po
      // 01c: astore 2
      // 01d: pop
      // 01e: getstatic a/C0.b J
      // 021: lload 5
      // 023: lxor
      // 024: lstore 5
      // 026: lload 5
      // 028: dup2
      // 029: ldc2_w 124825598609107
      // 02c: lxor
      // 02d: lstore 7
      // 02f: dup2
      // 030: ldc2_w 38689768709249
      // 033: lxor
      // 034: lstore 9
      // 036: dup2
      // 037: ldc2_w 23089144196226
      // 03a: lxor
      // 03b: lstore 11
      // 03d: dup2
      // 03e: ldc2_w 59749035970080
      // 041: lxor
      // 042: lstore 13
      // 044: dup2
      // 045: ldc2_w 71649950852087
      // 048: lxor
      // 049: lstore 15
      // 04b: dup2
      // 04c: ldc2_w 71766321051166
      // 04f: lxor
      // 050: lstore 17
      // 052: dup2
      // 053: ldc2_w 80482467733313
      // 056: lxor
      // 057: lstore 19
      // 059: dup2
      // 05a: ldc2_w 108128590859303
      // 05d: lxor
      // 05e: lstore 21
      // 060: dup2
      // 061: ldc2_w 105699803526431
      // 064: lxor
      // 065: dup2
      // 066: bipush 16
      // 068: lushr
      // 069: lstore 23
      // 06b: dup2
      // 06c: bipush 48
      // 06e: lshl
      // 06f: bipush 48
      // 071: lushr
      // 072: l2i
      // 073: istore 25
      // 075: pop2
      // 076: pop2
      // 077: ldc2_w 8700990027867132824
      // 07a: lload 5
      // 07c: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: astore 26
      // 083: aload 0
      // 084: aload 26
      // 086: ifnonnull 0c0
      // 089: lload 9
      // 08b: bipush 1
      // 08c: anewarray 4
      // 08f: dup_x2
      // 090: dup_x2
      // 091: pop
      // 092: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 095: bipush 0
      // 096: swap
      // 097: aastore
      // 098: ldc2_w 8704768218038533267
      // 09b: lload 5
      // 09d: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ifne 0bf
      // 0a5: goto 0b3
      // 0a8: ldc2_w 8706314105724151710
      // 0ab: lload 5
      // 0ad: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: return
      // 0b4: ldc2_w 8706314105724151710
      // 0b7: lload 5
      // 0b9: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 0
      // 0c0: getfield a/C0.c La/MQ;
      // 0c3: astore 27
      // 0c5: aload 27
      // 0c7: ifnonnull 0d9
      // 0ca: bipush 1
      // 0cb: goto 0da
      // 0ce: ldc2_w 8706314105724151710
      // 0d1: lload 5
      // 0d3: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: bipush 0
      // 0da: istore 28
      // 0dc: aload 27
      // 0de: aload 26
      // 0e0: ifnonnull 105
      // 0e3: ifnonnull 103
      // 0e6: goto 0f4
      // 0e9: ldc2_w 8706314105724151710
      // 0ec: lload 5
      // 0ee: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: new a/MQ
      // 0f7: dup
      // 0f8: invokespecial a/MQ.<init> ()V
      // 0fb: astore 27
      // 0fd: aload 0
      // 0fe: aload 27
      // 100: putfield a/C0.c La/MQ;
      // 103: aload 27
      // 105: aload 0
      // 106: getfield a/C0.S La/i2;
      // 109: aload 0
      // 10a: getfield a/C0.W I
      // 10d: aload 2
      // 10e: ldc2_w 8703070101540945086
      // 111: lload 5
      // 113: invokedynamic P (Ljava/lang/Object;JJ)I bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ior
      // 119: aload 0
      // 11a: ldc2_w 8708271288846127353
      // 11d: lload 5
      // 11f: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: lstore 29
      // 126: aload 2
      // 127: aload 0
      // 128: getfield a/C0.J La/Po;
      // 12b: if_acmpne 158
      // 12e: lload 3
      // 12f: aload 0
      // 130: getfield a/C0.m J
      // 133: lcmp
      // 134: aload 26
      // 136: ifnonnull 159
      // 139: goto 147
      // 13c: ldc2_w 8706314105724151710
      // 13f: lload 5
      // 141: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: ifeq 15c
      // 14a: goto 158
      // 14d: ldc2_w 8706314105724151710
      // 150: lload 5
      // 152: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: bipush 1
      // 159: goto 15d
      // 15c: bipush 0
      // 15d: istore 31
      // 15f: ldc2_w 8642208955672127614
      // 162: lload 5
      // 164: lcmp
      // 165: iflt 16d
      // 168: aload 26
      // 16a: ifnonnull 1d8
      // 16d: aload 0
      // 16e: lconst_0
      // 16f: lload 5
      // 171: lcmp
      // 172: ifgt 1a1
      // 175: getfield a/C0.S La/i2;
      // 178: aload 0
      // 179: getfield a/C0.U La/i2;
      // 17c: if_acmpne 1a0
      // 17f: goto 18d
      // 182: ldc2_w 8706314105724151710
      // 185: lload 5
      // 187: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: iload 31
      // 18f: ifeq 1fc
      // 192: goto 1a0
      // 195: ldc2_w 8706314105724151710
      // 198: lload 5
      // 19a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: aload 0
      // 1a1: lload 19
      // 1a3: aload 2
      // 1a4: lload 3
      // 1a5: bipush 3
      // 1a6: anewarray 4
      // 1a9: dup_x2
      // 1aa: dup_x2
      // 1ab: pop
      // 1ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1af: bipush 2
      // 1b0: swap
      // 1b1: aastore
      // 1b2: dup_x1
      // 1b3: swap
      // 1b4: bipush 1
      // 1b5: swap
      // 1b6: aastore
      // 1b7: dup_x2
      // 1b8: dup_x2
      // 1b9: pop
      // 1ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bd: bipush 0
      // 1be: swap
      // 1bf: aastore
      // 1c0: ldc2_w 8716574288112264494
      // 1c3: lload 5
      // 1c5: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: goto 1d8
      // 1cd: ldc2_w 8706314105724151710
      // 1d0: lload 5
      // 1d2: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: athrow
      // 1d8: lload 29
      // 1da: getstatic a/C0.N J
      // 1dd: aload 27
      // 1df: ldc2_w 8701251412570115054
      // 1e2: lload 5
      // 1e4: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: land
      // 1ea: aload 0
      // 1eb: getfield a/C0.C La/OB;
      // 1ee: ldc2_w 8704078386031715343
      // 1f1: lload 5
      // 1f3: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: lor
      // 1f9: lor
      // 1fa: lstore 29
      // 1fc: aload 0
      // 1fd: aload 27
      // 1ff: iload 28
      // 201: aload 26
      // 203: ifnonnull 23e
      // 206: ifne 23d
      // 209: goto 217
      // 20c: ldc2_w 8706314105724151710
      // 20f: lload 5
      // 211: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: iload 31
      // 219: aload 26
      // 21b: ifnonnull 23e
      // 21e: goto 22c
      // 221: ldc2_w 8706314105724151710
      // 224: lload 5
      // 226: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: athrow
      // 22c: ifeq 241
      // 22f: goto 23d
      // 232: ldc2_w 8706314105724151710
      // 235: lload 5
      // 237: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: athrow
      // 23d: bipush 1
      // 23e: goto 242
      // 241: bipush 0
      // 242: lload 15
      // 244: dup2_x2
      // 245: pop2
      // 246: bipush 3
      // 247: anewarray 4
      // 24a: dup_x1
      // 24b: swap
      // 24c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 24f: bipush 2
      // 250: swap
      // 251: aastore
      // 252: dup_x1
      // 253: swap
      // 254: bipush 1
      // 255: swap
      // 256: aastore
      // 257: dup_x2
      // 258: dup_x2
      // 259: pop
      // 25a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25d: bipush 0
      // 25e: swap
      // 25f: aastore
      // 260: ldc2_w 8707768971923118205
      // 263: lload 5
      // 265: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: lload 5
      // 26c: lconst_1
      // 26d: lcmp
      // 26e: iflt 276
      // 271: aload 26
      // 273: ifnonnull 3c3
      // 276: aload 0
      // 277: lload 5
      // 279: lconst_1
      // 27a: lcmp
      // 27b: iflt 37f
      // 27e: getfield a/C0.o La/f;
      // 281: ifnull 2d9
      // 284: goto 292
      // 287: ldc2_w 8706314105724151710
      // 28a: lload 5
      // 28c: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: athrow
      // 292: aload 0
      // 293: aload 26
      // 295: ifnonnull 3b1
      // 298: goto 2a6
      // 29b: ldc2_w 8706314105724151710
      // 29e: lload 5
      // 2a0: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: athrow
      // 2a6: getfield a/C0.k Z
      // 2a9: ifeq 2d9
      // 2ac: goto 2ba
      // 2af: ldc2_w 8706314105724151710
      // 2b2: lload 5
      // 2b4: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: athrow
      // 2ba: lload 29
      // 2bc: aload 0
      // 2bd: lload 21
      // 2bf: bipush 1
      // 2c0: anewarray 4
      // 2c3: dup_x2
      // 2c4: dup_x2
      // 2c5: pop
      // 2c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c9: bipush 0
      // 2ca: swap
      // 2cb: aastore
      // 2cc: ldc2_w 8715462104651181449
      // 2cf: lload 5
      // 2d1: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: lor
      // 2d7: lstore 29
      // 2d9: aload 0
      // 2da: lload 23
      // 2dc: iload 25
      // 2de: i2s
      // 2df: aload 27
      // 2e1: bipush 3
      // 2e2: anewarray 4
      // 2e5: dup_x1
      // 2e6: swap
      // 2e7: bipush 2
      // 2e8: swap
      // 2e9: aastore
      // 2ea: dup_x1
      // 2eb: swap
      // 2ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ef: bipush 1
      // 2f0: swap
      // 2f1: aastore
      // 2f2: dup_x2
      // 2f3: dup_x2
      // 2f4: pop
      // 2f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f8: bipush 0
      // 2f9: swap
      // 2fa: aastore
      // 2fb: ldc2_w 8708790082751390675
      // 2fe: lload 5
      // 300: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: aload 0
      // 306: lload 17
      // 308: aload 27
      // 30a: bipush 2
      // 30b: anewarray 4
      // 30e: dup_x1
      // 30f: swap
      // 310: bipush 1
      // 311: swap
      // 312: aastore
      // 313: dup_x2
      // 314: dup_x2
      // 315: pop
      // 316: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 319: bipush 0
      // 31a: swap
      // 31b: aastore
      // 31c: ldc2_w 8701507337317078948
      // 31f: lload 5
      // 321: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: aload 0
      // 327: lload 11
      // 329: aload 27
      // 32b: lload 29
      // 32d: bipush 3
      // 32e: anewarray 4
      // 331: dup_x2
      // 332: dup_x2
      // 333: pop
      // 334: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 337: bipush 2
      // 338: swap
      // 339: aastore
      // 33a: dup_x1
      // 33b: swap
      // 33c: bipush 1
      // 33d: swap
      // 33e: aastore
      // 33f: dup_x2
      // 340: dup_x2
      // 341: pop
      // 342: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 345: bipush 0
      // 346: swap
      // 347: aastore
      // 348: ldc2_w 8716411011266835416
      // 34b: lload 5
      // 34d: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: aload 0
      // 353: lload 13
      // 355: aload 27
      // 357: lload 29
      // 359: bipush 3
      // 35a: anewarray 4
      // 35d: dup_x2
      // 35e: dup_x2
      // 35f: pop
      // 360: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 363: bipush 2
      // 364: swap
      // 365: aastore
      // 366: dup_x1
      // 367: swap
      // 368: bipush 1
      // 369: swap
      // 36a: aastore
      // 36b: dup_x2
      // 36c: dup_x2
      // 36d: pop
      // 36e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 371: bipush 0
      // 372: swap
      // 373: aastore
      // 374: ldc2_w 8703854212726985316
      // 377: lload 5
      // 379: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: aload 0
      // 37f: aload 27
      // 381: lload 29
      // 383: lload 7
      // 385: aload 2
      // 386: bipush 4
      // 387: anewarray 4
      // 38a: dup_x1
      // 38b: swap
      // 38c: bipush 3
      // 38d: swap
      // 38e: aastore
      // 38f: dup_x2
      // 390: dup_x2
      // 391: pop
      // 392: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 395: bipush 2
      // 396: swap
      // 397: aastore
      // 398: dup_x2
      // 399: dup_x2
      // 39a: pop
      // 39b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39e: bipush 1
      // 39f: swap
      // 3a0: aastore
      // 3a1: dup_x1
      // 3a2: swap
      // 3a3: bipush 0
      // 3a4: swap
      // 3a5: aastore
      // 3a6: ldc2_w 8715915010674784029
      // 3a9: lload 5
      // 3ab: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: aload 0
      // 3b1: getfield a/C0.C La/OB;
      // 3b4: aload 27
      // 3b6: lload 29
      // 3b8: aload 2
      // 3b9: ldc2_w 8703160337778841126
      // 3bc: lload 5
      // 3be: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JLjava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: return
      // try (76 -> 93): 94 java/lang/IllegalArgumentException
      // try (79 -> 99): 99 java/lang/IllegalArgumentException
      // try (106 -> 110): 110 java/lang/IllegalArgumentException
      // try (116 -> 120): 121 java/lang/IllegalArgumentException
      // try (147 -> 157): 158 java/lang/IllegalArgumentException
      // try (151 -> 163): 164 java/lang/IllegalArgumentException
      // try (176 -> 187): 188 java/lang/IllegalArgumentException
      // try (178 -> 194): 195 java/lang/IllegalArgumentException
      // try (192 -> 227): 228 java/lang/IllegalArgumentException
      // try (247 -> 253): 254 java/lang/IllegalArgumentException
      // try (252 -> 261): 262 java/lang/IllegalArgumentException
      // try (258 -> 267): 268 java/lang/IllegalArgumentException
      // try (275 -> 314): 315 java/lang/IllegalArgumentException
      // try (307 -> 322): 323 java/lang/IllegalArgumentException
      // try (319 -> 329): 330 java/lang/IllegalArgumentException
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/Po
      // 007: astore 6
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 4
      // 014: pop
      // 015: getstatic a/C0.b J
      // 018: lload 4
      // 01a: lxor
      // 01b: lstore 4
      // 01d: lload 4
      // 01f: dup2
      // 020: ldc2_w 49505977626718
      // 023: lxor
      // 024: lstore 7
      // 026: dup2
      // 027: ldc2_w 68190258346093
      // 02a: lxor
      // 02b: lstore 9
      // 02d: pop2
      // 02e: ldc2_w -3981716480837147674
      // 031: lload 4
      // 033: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: astore 11
      // 03a: aload 0
      // 03b: aload 11
      // 03d: ifnonnull 1d9
      // 040: getfield a/C0.S La/i2;
      // 043: ifnull 0d9
      // 046: goto 054
      // 049: ldc2_w -3986473825159637024
      // 04c: lload 4
      // 04e: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 0
      // 055: getfield a/C0.S La/i2;
      // 058: ldc2_w -3985901685959639996
      // 05b: lload 4
      // 05d: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: astore 12
      // 064: bipush 0
      // 065: istore 13
      // 067: iload 13
      // 069: aload 12
      // 06b: invokeinterface java/util/List.size ()I 1
      // 070: if_icmpge 0d9
      // 073: aload 12
      // 075: lload 4
      // 077: ldc2_w -3374525157029962256
      // 07a: lcmp
      // 07b: ifle 215
      // 07e: iload 13
      // 080: aload 11
      // 082: ifnonnull 210
      // 085: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 08a: checkcast a/Fr
      // 08d: ldc2_w -3998677790632902787
      // 090: lload 4
      // 092: invokedynamic P (Ljava/lang/Object;JJ)La/Qj; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: astore 15
      // 099: aload 11
      // 09b: lload 4
      // 09d: lconst_0
      // 09e: lcmp
      // 09f: iflt 0d6
      // 0a2: ifnonnull 0d4
      // 0a5: aload 15
      // 0a7: instanceof a/IO
      // 0aa: ifeq 0d1
      // 0ad: goto 0bb
      // 0b0: ldc2_w -3986473825159637024
      // 0b3: lload 4
      // 0b5: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 15
      // 0bd: checkcast a/IO
      // 0c0: astore 14
      // 0c2: aload 6
      // 0c4: aload 14
      // 0c6: ldc2_w -3987191249984165898
      // 0c9: lload 4
      // 0cb: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: pop
      // 0d1: iinc 13 1
      // 0d4: aload 11
      // 0d6: ifnull 067
      // 0d9: lload 4
      // 0db: lconst_0
      // 0dc: lcmp
      // 0dd: ifle 28c
      // 0e0: aload 0
      // 0e1: lload 4
      // 0e3: lconst_1
      // 0e4: lcmp
      // 0e5: ifle 1cb
      // 0e8: aload 11
      // 0ea: ifnonnull 1ee
      // 0ed: aload 0
      // 0ee: getfield a/C0.S La/i2;
      // 0f1: putfield a/C0.U La/i2;
      // 0f4: aload 0
      // 0f5: aload 6
      // 0f7: putfield a/C0.J La/Po;
      // 0fa: aload 0
      // 0fb: aload 1
      // 0fc: bipush 2
      // 0fd: aaload
      // 0fe: checkcast java/lang/Long
      // 101: invokevirtual java/lang/Long.longValue ()J
      // 104: putfield a/C0.m J
      // 107: aload 0
      // 108: getfield a/C0.P [La/IO;
      // 10b: bipush 0
      // 10c: aload 0
      // 10d: lload 9
      // 10f: ldc2_w -3985809538600900082
      // 112: lload 4
      // 114: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: bipush 2
      // 11a: anewarray 4
      // 11d: dup_x1
      // 11e: swap
      // 11f: bipush 1
      // 120: swap
      // 121: aastore
      // 122: dup_x2
      // 123: dup_x2
      // 124: pop
      // 125: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 128: bipush 0
      // 129: swap
      // 12a: aastore
      // 12b: ldc2_w -3987145675542029406
      // 12e: lload 4
      // 130: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: aastore
      // 136: aload 0
      // 137: getfield a/C0.P [La/IO;
      // 13a: bipush 1
      // 13b: aload 0
      // 13c: lload 9
      // 13e: ldc2_w -3989594826767784498
      // 141: lload 4
      // 143: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: bipush 2
      // 149: anewarray 4
      // 14c: dup_x1
      // 14d: swap
      // 14e: bipush 1
      // 14f: swap
      // 150: aastore
      // 151: dup_x2
      // 152: dup_x2
      // 153: pop
      // 154: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 157: bipush 0
      // 158: swap
      // 159: aastore
      // 15a: ldc2_w -3987145675542029406
      // 15d: lload 4
      // 15f: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: aastore
      // 165: aload 0
      // 166: getfield a/C0.P [La/IO;
      // 169: bipush 2
      // 16a: aload 0
      // 16b: lload 9
      // 16d: ldc2_w -3981612762539610422
      // 170: lload 4
      // 172: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: bipush 2
      // 178: anewarray 4
      // 17b: dup_x1
      // 17c: swap
      // 17d: bipush 1
      // 17e: swap
      // 17f: aastore
      // 180: dup_x2
      // 181: dup_x2
      // 182: pop
      // 183: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 186: bipush 0
      // 187: swap
      // 188: aastore
      // 189: ldc2_w -3987145675542029406
      // 18c: lload 4
      // 18e: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: aastore
      // 194: aload 0
      // 195: getfield a/C0.P [La/IO;
      // 198: bipush 4
      // 199: aload 0
      // 19a: lload 9
      // 19c: ldc2_w -3983767338874971515
      // 19f: lload 4
      // 1a1: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: bipush 2
      // 1a7: anewarray 4
      // 1aa: dup_x1
      // 1ab: swap
      // 1ac: bipush 1
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x2
      // 1b0: dup_x2
      // 1b1: pop
      // 1b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b5: bipush 0
      // 1b6: swap
      // 1b7: aastore
      // 1b8: ldc2_w -3987145675542029406
      // 1bb: lload 4
      // 1bd: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: aastore
      // 1c3: aload 0
      // 1c4: getstatic a/C0.n J
      // 1c7: putfield a/C0.d J
      // 1ca: aload 0
      // 1cb: goto 1d9
      // 1ce: ldc2_w -3986473825159637024
      // 1d1: lload 4
      // 1d3: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: getfield a/C0.S La/i2;
      // 1dc: ifnull 28c
      // 1df: aload 0
      // 1e0: goto 1ee
      // 1e3: ldc2_w -3986473825159637024
      // 1e6: lload 4
      // 1e8: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: getfield a/C0.S La/i2;
      // 1f1: ldc2_w -3985901685959639996
      // 1f4: lload 4
      // 1f6: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: astore 12
      // 1fd: bipush 0
      // 1fe: istore 13
      // 200: iload 13
      // 202: aload 12
      // 204: invokeinterface java/util/List.size ()I 1
      // 209: if_icmpge 28c
      // 20c: aload 12
      // 20e: iload 13
      // 210: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 215: checkcast a/Fr
      // 218: ldc2_w -3988619520616404553
      // 21b: lload 4
      // 21d: invokedynamic P (Ljava/lang/Object;JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: astore 14
      // 224: aload 11
      // 226: lload 4
      // 228: lconst_1
      // 229: lcmp
      // 22a: ifle 289
      // 22d: ifnonnull 287
      // 230: aload 14
      // 232: lload 7
      // 234: bipush 2
      // 235: anewarray 4
      // 238: dup_x2
      // 239: dup_x2
      // 23a: pop
      // 23b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23e: bipush 1
      // 23f: swap
      // 240: aastore
      // 241: dup_x1
      // 242: swap
      // 243: bipush 0
      // 244: swap
      // 245: aastore
      // 246: ldc2_w -3982680046172761105
      // 249: lload 4
      // 24b: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: ifeq 284
      // 253: goto 261
      // 256: ldc2_w -3986473825159637024
      // 259: lload 4
      // 25b: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: athrow
      // 261: aload 0
      // 262: dup
      // 263: getfield a/C0.d J
      // 266: aload 14
      // 268: ldc2_w -3983244451619313545
      // 26b: lload 4
      // 26d: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: lor
      // 273: putfield a/C0.d J
      // 276: goto 284
      // 279: ldc2_w -3986473825159637024
      // 27c: lload 4
      // 27e: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: athrow
      // 284: iinc 13 1
      // 287: aload 11
      // 289: ifnull 200
      // 28c: return
      // try (31 -> 36): 37 java/lang/IllegalArgumentException
      // try (67 -> 76): 77 java/lang/IllegalArgumentException
      // try (97 -> 225): 226 java/lang/IllegalArgumentException
      // try (230 -> 233): 234 java/lang/IllegalArgumentException
      // try (257 -> 283): 284 java/lang/IllegalArgumentException
      // try (263 -> 297): 298 java/lang/IllegalArgumentException
   }

   private @Nullable IO K(Object[] param1) {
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
      // 04: checkcast a/Ko
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/C0.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 2300309590748361908
      // 1c: lload 3
      // 1d: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 0
      // 25: aload 5
      // 27: ifnonnull 4a
      // 2a: getfield a/C0.S La/i2;
      // 2d: ifnonnull 49
      // 30: goto 3d
      // 33: ldc2_w 2305699776725729458
      // 36: lload 3
      // 37: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aconst_null
      // 3e: areturn
      // 3f: ldc2_w 2305699776725729458
      // 42: lload 3
      // 43: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: getfield a/C0.S La/i2;
      // 4d: ldc2_w 2305127358612794134
      // 50: lload 3
      // 51: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: astore 6
      // 58: bipush 0
      // 59: istore 7
      // 5b: iload 7
      // 5d: aload 6
      // 5f: invokeinterface java/util/List.size ()I 1
      // 64: if_icmpge d7
      // 67: aload 6
      // 69: iload 7
      // 6b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 70: checkcast a/Fr
      // 73: astore 8
      // 75: aload 5
      // 77: ifnonnull d2
      // 7a: aload 8
      // 7c: ldc2_w 2303552983383719653
      // 7f: lload 3
      // 80: invokedynamic P (Ljava/lang/Object;JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: aload 2
      // 86: if_acmpne cf
      // 89: goto 96
      // 8c: ldc2_w 2305699776725729458
      // 8f: lload 3
      // 90: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: aload 8
      // 98: ldc2_w 2293345042146535471
      // 9b: lload 3
      // 9c: invokedynamic P (Ljava/lang/Object;JJ)La/Qj; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: astore 10
      // a3: aload 5
      // a5: ldc2_w -8074835907453882991
      // a8: lload 3
      // a9: lcmp
      // aa: ifge d4
      // ad: ifnonnull d2
      // b0: aload 10
      // b2: instanceof a/IO
      // b5: ifeq cf
      // b8: goto c5
      // bb: ldc2_w 2305699776725729458
      // be: lload 3
      // bf: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: athrow
      // c5: aload 10
      // c7: checkcast a/IO
      // ca: astore 9
      // cc: aload 9
      // ce: areturn
      // cf: iinc 7 1
      // d2: aload 5
      // d4: ifnull 5b
      // d7: aconst_null
      // d8: areturn
      // try (21 -> 26): 27 java/lang/IllegalArgumentException
      // try (24 -> 33): 33 java/lang/IllegalArgumentException
      // try (54 -> 62): 63 java/lang/IllegalArgumentException
      // try (72 -> 81): 82 java/lang/IllegalArgumentException
   }

   private long G(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      String var10000 = b<"x">(2006409234588889216L, var2);
      long var5 = 0L;
      String var4 = var10000;

      label55: {
         label54: {
            try {
               var11 = this;
               if (var4 != null) {
                  break label55;
               }

               if (this.P[0] == null) {
                  break label54;
               }
            } catch (IllegalArgumentException var9) {
               throw b<"x">(var9, 2002721157050942598L, var2);
            }

            var5 |= b<"P">(b<"O">(2002312047413279080L, var2), 2008191068540418833L, var2);
         }

         var11 = this;
      }

      label59: {
         byte var10001;
         label45: {
            label44: {
               try {
                  var12 = var11.P;
                  var10001 = 1;
                  if (var4 != null) {
                     break label45;
                  }

                  if (var11.P[1] == null) {
                     break label44;
                  }
               } catch (IllegalArgumentException var8) {
                  throw b<"x">(var8, 2002721157050942598L, var2);
               }

               var5 |= b<"P">(b<"O">(2000785440790869672L, var2), 2008191068540418833L, var2);
            }

            try {
               var13 = this;
               if (var4 != null) {
                  break label59;
               }

               var12 = this.P;
               var10001 = 2;
            } catch (IllegalArgumentException var7) {
               throw b<"x">(var7, 2002721157050942598L, var2);
            }
         }

         if (var12[var10001] != null) {
            var5 |= b<"P">(b<"O">(2006445086085479852L, var2), 2008191068540418833L, var2);
         }

         var13 = this;
      }

      if (var13.P[4] != null) {
         var5 |= b<"P">(b<"O">(2004378718848682467L, var2), 2008191068540418833L, var2);
      }

      return var5 | this.d;
   }

   private void g(Object[] param1) {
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
      // 00f: checkcast java/lang/Boolean
      // 012: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 015: istore 3
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast a/MQ
      // 01c: astore 2
      // 01d: pop
      // 01e: getstatic a/C0.b J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: ldc2_w -862419621480095920
      // 029: lload 4
      // 02b: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: aload 0
      // 031: getfield a/C0.C La/OB;
      // 034: ldc2_w -864621808730133521
      // 037: lload 4
      // 039: invokedynamic P (Ljava/lang/Object;JJ)La/cJ; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 7
      // 040: astore 6
      // 042: aload 7
      // 044: aload 6
      // 046: ifnonnull 06b
      // 049: ifnonnull 069
      // 04c: goto 05a
      // 04f: ldc2_w -857026201409049770
      // 052: lload 4
      // 054: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aconst_null
      // 05b: goto 075
      // 05e: ldc2_w -857026201409049770
      // 061: lload 4
      // 063: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 7
      // 06b: ldc2_w -857319499126539809
      // 06e: lload 4
      // 070: invokedynamic P (Ljava/lang/Object;JJ)La/f; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: astore 8
      // 077: aload 8
      // 079: ldc2_w 1052323550813367077
      // 07c: lload 4
      // 07e: lcmp
      // 07f: ifle 09a
      // 082: aload 6
      // 084: ifnonnull 09a
      // 087: ifnull 0f1
      // 08a: goto 098
      // 08d: ldc2_w -857026201409049770
      // 090: lload 4
      // 092: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 8
      // 09a: ldc2_w -862192611150430741
      // 09d: lload 4
      // 09f: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ifne 0ee
      // 0a7: aload 0
      // 0a8: aload 6
      // 0aa: ifnonnull 0de
      // 0ad: goto 0bb
      // 0b0: ldc2_w -857026201409049770
      // 0b3: lload 4
      // 0b5: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: getfield a/C0.S La/i2;
      // 0be: ifnull 0ee
      // 0c1: goto 0cf
      // 0c4: ldc2_w -857026201409049770
      // 0c7: lload 4
      // 0c9: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 0
      // 0d0: goto 0de
      // 0d3: ldc2_w -857026201409049770
      // 0d6: lload 4
      // 0d8: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: getfield a/C0.S La/i2;
      // 0e1: ldc2_w -858668517497407941
      // 0e4: lload 4
      // 0e6: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ifne 0f1
      // 0ee: aconst_null
      // 0ef: astore 8
      // 0f1: aload 2
      // 0f2: ldc2_w -855876306842256191
      // 0f5: lload 4
      // 0f7: invokedynamic P (Ljava/lang/Object;JJ)La/t; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: astore 9
      // 0fe: aload 0
      // 0ff: aload 8
      // 101: putfield a/C0.o La/f;
      // 104: aload 0
      // 105: aload 8
      // 107: ifnonnull 119
      // 10a: aconst_null
      // 10b: goto 11b
      // 10e: ldc2_w -857026201409049770
      // 111: lload 4
      // 113: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 9
      // 11b: putfield a/C0.j La/t;
      // 11e: aload 0
      // 11f: aload 8
      // 121: ifnonnull 133
      // 124: aconst_null
      // 125: goto 148
      // 128: ldc2_w -857026201409049770
      // 12b: lload 4
      // 12d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: aload 2
      // 134: ldc2_w -847750623841053580
      // 137: lload 4
      // 139: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w -847261439607958150
      // 141: lload 4
      // 143: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/t; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: putfield a/C0.f La/t;
      // 14b: aload 0
      // 14c: aload 8
      // 14e: ifnonnull 160
      // 151: aconst_null
      // 152: goto 175
      // 155: ldc2_w -857026201409049770
      // 158: lload 4
      // 15a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: aload 2
      // 161: ldc2_w -860349457238394926
      // 164: lload 4
      // 166: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w -847261439607958150
      // 16e: lload 4
      // 170: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/t; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: putfield a/C0.t La/t;
      // 178: aload 0
      // 179: iload 3
      // 17a: aload 6
      // 17c: ifnonnull 1f3
      // 17f: ifne 1e4
      // 182: goto 190
      // 185: ldc2_w -857026201409049770
      // 188: lload 4
      // 18a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: aload 0
      // 191: lconst_0
      // 192: lload 4
      // 194: lcmp
      // 195: ifgt 1ce
      // 198: aload 6
      // 19a: ifnonnull 1ce
      // 19d: goto 1ab
      // 1a0: ldc2_w -857026201409049770
      // 1a3: lload 4
      // 1a5: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: getfield a/C0.Q La/lM;
      // 1ae: ifnull 1f6
      // 1b1: goto 1bf
      // 1b4: ldc2_w -857026201409049770
      // 1b7: lload 4
      // 1b9: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: aload 0
      // 1c0: goto 1ce
      // 1c3: ldc2_w -857026201409049770
      // 1c6: lload 4
      // 1c8: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: athrow
      // 1ce: getfield a/C0.Q La/lM;
      // 1d1: bipush 0
      // 1d2: anewarray 4
      // 1d5: ldc2_w -856395388712203400
      // 1d8: lload 4
      // 1da: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/f; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: aload 8
      // 1e1: if_acmpeq 1f6
      // 1e4: bipush 1
      // 1e5: goto 1f3
      // 1e8: ldc2_w -857026201409049770
      // 1eb: lload 4
      // 1ed: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: athrow
      // 1f3: goto 1f7
      // 1f6: bipush 0
      // 1f7: putfield a/C0.k Z
      // 1fa: return
      // try (33 -> 37): 38 java/lang/IllegalArgumentException
      // try (36 -> 44): 44 java/lang/IllegalArgumentException
      // try (53 -> 61): 62 java/lang/IllegalArgumentException
      // try (67 -> 74): 75 java/lang/IllegalArgumentException
      // try (71 -> 81): 82 java/lang/IllegalArgumentException
      // try (79 -> 87): 88 java/lang/IllegalArgumentException
      // try (104 -> 112): 112 java/lang/IllegalArgumentException
      // try (117 -> 123): 123 java/lang/IllegalArgumentException
      // try (134 -> 140): 140 java/lang/IllegalArgumentException
      // try (151 -> 157): 158 java/lang/IllegalArgumentException
      // try (156 -> 169): 170 java/lang/IllegalArgumentException
      // try (162 -> 176): 177 java/lang/IllegalArgumentException
      // try (174 -> 182): 183 java/lang/IllegalArgumentException
      // try (187 -> 196): 197 java/lang/IllegalArgumentException
   }

   @Nullable Is h(Object[] param1) {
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
      // 004: checkcast a/Ko
      // 007: astore 6
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast a/Po
      // 019: astore 4
      // 01b: dup
      // 01c: bipush 2
      // 01d: aaload
      // 01e: checkcast a/IO
      // 021: astore 5
      // 023: pop
      // 024: getstatic a/C0.b J
      // 027: lload 2
      // 028: lxor
      // 029: lstore 2
      // 02a: lload 2
      // 02b: dup2
      // 02c: ldc2_w 103472787745623
      // 02f: lxor
      // 030: lstore 7
      // 032: dup2
      // 033: ldc2_w 33353850358753
      // 036: lxor
      // 037: lstore 9
      // 039: dup2
      // 03a: ldc2_w 64848368623253
      // 03d: lxor
      // 03e: lstore 11
      // 040: pop2
      // 041: ldc2_w 2396226751011342873
      // 044: lload 2
      // 045: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: astore 17
      // 04c: ldc2_w 2411528453800689676
      // 04f: lload 2
      // 050: invokedynamic O (JJ)[I bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: aload 6
      // 057: invokevirtual a/Ko.ordinal ()I
      // 05a: iaload
      // 05b: aload 17
      // 05d: ifnonnull 08b
      // 060: tableswitch 58 1 4 42 46 50 54
      // 080: ldc2_w 2401035776591953439
      // 083: lload 2
      // 084: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: bipush 0
      // 08b: goto 0a9
      // 08e: bipush 1
      // 08f: goto 0a9
      // 092: bipush 2
      // 093: goto 0a9
      // 096: bipush 4
      // 097: goto 0a9
      // 09a: new java/lang/IllegalArgumentException
      // 09d: dup
      // 09e: aload 6
      // 0a0: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0a3: pop
      // 0a4: aconst_null
      // 0a5: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0a8: athrow
      // 0a9: istore 18
      // 0ab: aload 5
      // 0ad: aload 17
      // 0af: ifnonnull 0c4
      // 0b2: ifnull 0c7
      // 0b5: goto 0c2
      // 0b8: ldc2_w 2401035776591953439
      // 0bb: lload 2
      // 0bc: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: aload 5
      // 0c4: goto 0ce
      // 0c7: aload 0
      // 0c8: getfield a/C0.P [La/IO;
      // 0cb: iload 18
      // 0cd: aaload
      // 0ce: astore 19
      // 0d0: lload 2
      // 0d1: aload 0
      // 0d2: getfield a/C0.o La/f;
      // 0d5: astore 20
      // 0d7: lconst_0
      // 0d8: lcmp
      // 0d9: iflt 0f3
      // 0dc: aload 20
      // 0de: ifnull 0f3
      // 0e1: aload 19
      // 0e3: ifnonnull 16d
      // 0e6: goto 0f3
      // 0e9: ldc2_w 2401035776591953439
      // 0ec: lload 2
      // 0ed: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: aload 17
      // 0f6: ifnonnull 127
      // 0f9: goto 106
      // 0fc: ldc2_w 2401035776591953439
      // 0ff: lload 2
      // 100: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: getfield a/C0.Q La/lM;
      // 109: ifnull 14c
      // 10c: goto 119
      // 10f: ldc2_w 2401035776591953439
      // 112: lload 2
      // 113: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 0
      // 11a: goto 127
      // 11d: ldc2_w 2401035776591953439
      // 120: lload 2
      // 121: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: getfield a/C0.Q La/lM;
      // 12a: lload 11
      // 12c: iload 18
      // 12e: bipush 2
      // 12f: anewarray 4
      // 132: dup_x1
      // 133: swap
      // 134: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 137: bipush 1
      // 138: swap
      // 139: aastore
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 140: bipush 0
      // 141: swap
      // 142: aastore
      // 143: ldc2_w 2403974802764320145
      // 146: lload 2
      // 147: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: aload 5
      // 14e: ifnonnull 15f
      // 151: aconst_null
      // 152: goto 16c
      // 155: ldc2_w 2401035776591953439
      // 158: lload 2
      // 159: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: aload 4
      // 161: aload 5
      // 163: ldc2_w 2402007201495780873
      // 166: lload 2
      // 167: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: areturn
      // 16d: aload 0
      // 16e: aload 17
      // 170: ifnonnull 194
      // 173: getfield a/C0.Q La/lM;
      // 176: ifnonnull 1a2
      // 179: goto 186
      // 17c: ldc2_w 2401035776591953439
      // 17f: lload 2
      // 180: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: aload 0
      // 187: goto 194
      // 18a: ldc2_w 2401035776591953439
      // 18d: lload 2
      // 18e: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: new a/lM
      // 197: dup
      // 198: aload 0
      // 199: getfield a/C0.C La/OB;
      // 19c: invokespecial a/lM.<init> (La/OB;)V
      // 19f: putfield a/C0.Q La/lM;
      // 1a2: aload 5
      // 1a4: ifnull 1c1
      // 1a7: aload 4
      // 1a9: aload 5
      // 1ab: ldc2_w 2409689752161783283
      // 1ae: lload 2
      // 1af: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pD; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: goto 1ce
      // 1b7: ldc2_w 2401035776591953439
      // 1ba: lload 2
      // 1bb: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: aload 4
      // 1c3: aload 19
      // 1c5: ldc2_w 2403697299792844039
      // 1c8: lload 2
      // 1c9: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pD; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: astore 21
      // 1d0: aload 0
      // 1d1: aload 17
      // 1d3: ifnonnull 1f8
      // 1d6: getfield a/C0.k Z
      // 1d9: ifeq 1f7
      // 1dc: goto 1e9
      // 1df: ldc2_w 2401035776591953439
      // 1e2: lload 2
      // 1e3: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: athrow
      // 1e9: aconst_null
      // 1ea: goto 1fb
      // 1ed: ldc2_w 2401035776591953439
      // 1f0: lload 2
      // 1f1: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: aload 0
      // 1f8: getfield a/C0.f La/t;
      // 1fb: astore 22
      // 1fd: aload 5
      // 1ff: ifnull 280
      // 202: aload 0
      // 203: getfield a/C0.Q La/lM;
      // 206: iload 18
      // 208: aload 21
      // 20a: aload 17
      // 20c: ifnonnull 288
      // 20f: goto 21c
      // 212: ldc2_w 2401035776591953439
      // 215: lload 2
      // 216: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: aload 22
      // 21e: aload 20
      // 220: astore 13
      // 222: astore 14
      // 224: astore 15
      // 226: lload 2
      // 227: lconst_1
      // 228: lcmp
      // 229: ifle 286
      // 22c: istore 16
      // 22e: lload 7
      // 230: iload 16
      // 232: aload 15
      // 234: aload 14
      // 236: aload 13
      // 238: bipush 5
      // 239: anewarray 4
      // 23c: dup_x1
      // 23d: swap
      // 23e: bipush 4
      // 23f: swap
      // 240: aastore
      // 241: dup_x1
      // 242: swap
      // 243: bipush 3
      // 244: swap
      // 245: aastore
      // 246: dup_x1
      // 247: swap
      // 248: bipush 2
      // 249: swap
      // 24a: aastore
      // 24b: dup_x1
      // 24c: swap
      // 24d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 250: bipush 1
      // 251: swap
      // 252: aastore
      // 253: dup_x2
      // 254: dup_x2
      // 255: pop
      // 256: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 259: bipush 0
      // 25a: swap
      // 25b: aastore
      // 25c: ldc2_w 2397042899442369308
      // 25f: lload 2
      // 260: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: ifeq 280
      // 268: aload 4
      // 26a: aload 5
      // 26c: ldc2_w 2402007201495780873
      // 26f: lload 2
      // 270: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: areturn
      // 276: ldc2_w 2401035776591953439
      // 279: lload 2
      // 27a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: athrow
      // 280: aload 0
      // 281: getfield a/C0.Q La/lM;
      // 284: iload 18
      // 286: aload 21
      // 288: lload 9
      // 28a: aload 22
      // 28c: aload 20
      // 28e: aload 4
      // 290: aload 0
      // 291: getfield a/C0.s Z
      // 294: bipush 7
      // 296: anewarray 4
      // 299: dup_x1
      // 29a: swap
      // 29b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 29e: bipush 6
      // 2a0: swap
      // 2a1: aastore
      // 2a2: dup_x1
      // 2a3: swap
      // 2a4: bipush 5
      // 2a5: swap
      // 2a6: aastore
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
      // 2c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2c4: bipush 0
      // 2c5: swap
      // 2c6: aastore
      // 2c7: ldc2_w 2403354710715490963
      // 2ca: lload 2
      // 2cb: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/nP; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: areturn
      // try (45 -> 54): 54 java/lang/IllegalArgumentException
      // try (75 -> 79): 80 java/lang/IllegalArgumentException
      // try (98 -> 102): 103 java/lang/IllegalArgumentException
      // try (100 -> 110): 111 java/lang/IllegalArgumentException
      // try (107 -> 117): 118 java/lang/IllegalArgumentException
      // try (115 -> 123): 124 java/lang/IllegalArgumentException
      // try (149 -> 153): 153 java/lang/IllegalArgumentException
      // try (163 -> 168): 169 java/lang/IllegalArgumentException
      // try (166 -> 174): 175 java/lang/IllegalArgumentException
      // try (185 -> 193): 193 java/lang/IllegalArgumentException
      // try (203 -> 208): 209 java/lang/IllegalArgumentException
      // try (206 -> 215): 215 java/lang/IllegalArgumentException
      // try (222 -> 230): 231 java/lang/IllegalArgumentException
      // try (245 -> 290): 290 java/lang/IllegalArgumentException
   }

   @Nullable Is f(Object[] param1) {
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
      // 00e: checkcast a/pD
      // 011: astore 5
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast a/Po
      // 019: astore 4
      // 01b: pop
      // 01c: getstatic a/C0.b J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: lload 2
      // 023: dup2
      // 024: ldc2_w 104320324306842
      // 027: lxor
      // 028: lstore 6
      // 02a: dup2
      // 02b: ldc2_w 120783434855672
      // 02e: lxor
      // 02f: lstore 8
      // 031: pop2
      // 032: ldc2_w 5416788738356453492
      // 035: lload 2
      // 036: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: aload 0
      // 03c: getfield a/C0.o La/f;
      // 03f: astore 11
      // 041: astore 10
      // 043: aload 11
      // 045: aload 10
      // 047: ifnonnull 05c
      // 04a: ifnull 068
      // 04d: goto 05a
      // 050: ldc2_w 5422165116030751858
      // 053: lload 2
      // 054: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 11
      // 05c: ldc2_w 5416912429019939535
      // 05f: lload 2
      // 060: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ifeq 0c2
      // 068: aload 0
      // 069: aload 10
      // 06b: ifnonnull 09c
      // 06e: goto 07b
      // 071: ldc2_w 5422165116030751858
      // 074: lload 2
      // 075: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: getfield a/C0.Q La/lM;
      // 07e: ifnull 0c0
      // 081: goto 08e
      // 084: ldc2_w 5422165116030751858
      // 087: lload 2
      // 088: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: goto 09c
      // 092: ldc2_w 5422165116030751858
      // 095: lload 2
      // 096: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: getfield a/C0.Q La/lM;
      // 09f: lload 8
      // 0a1: bipush 3
      // 0a2: bipush 2
      // 0a3: anewarray 4
      // 0a6: dup_x1
      // 0a7: swap
      // 0a8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ab: bipush 1
      // 0ac: swap
      // 0ad: aastore
      // 0ae: dup_x2
      // 0af: dup_x2
      // 0b0: pop
      // 0b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b4: bipush 0
      // 0b5: swap
      // 0b6: aastore
      // 0b7: ldc2_w 5418381722943399932
      // 0ba: lload 2
      // 0bb: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: aconst_null
      // 0c1: areturn
      // 0c2: aload 0
      // 0c3: aload 10
      // 0c5: ifnonnull 0f8
      // 0c8: getfield a/C0.Q La/lM;
      // 0cb: ifnonnull 0f7
      // 0ce: goto 0db
      // 0d1: ldc2_w 5422165116030751858
      // 0d4: lload 2
      // 0d5: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 0
      // 0dc: new a/lM
      // 0df: dup
      // 0e0: aload 0
      // 0e1: getfield a/C0.C La/OB;
      // 0e4: invokespecial a/lM.<init> (La/OB;)V
      // 0e7: putfield a/C0.Q La/lM;
      // 0ea: goto 0f7
      // 0ed: ldc2_w 5422165116030751858
      // 0f0: lload 2
      // 0f1: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 0
      // 0f8: getfield a/C0.Q La/lM;
      // 0fb: lload 6
      // 0fd: bipush 3
      // 0fe: aload 5
      // 100: aload 0
      // 101: getfield a/C0.f La/t;
      // 104: aload 11
      // 106: aload 4
      // 108: bipush 6
      // 10a: anewarray 4
      // 10d: dup_x1
      // 10e: swap
      // 10f: bipush 5
      // 110: swap
      // 111: aastore
      // 112: dup_x1
      // 113: swap
      // 114: bipush 4
      // 115: swap
      // 116: aastore
      // 117: dup_x1
      // 118: swap
      // 119: bipush 3
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x1
      // 11d: swap
      // 11e: bipush 2
      // 11f: swap
      // 120: aastore
      // 121: dup_x1
      // 122: swap
      // 123: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 126: bipush 1
      // 127: swap
      // 128: aastore
      // 129: dup_x2
      // 12a: dup_x2
      // 12b: pop
      // 12c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12f: bipush 0
      // 130: swap
      // 131: aastore
      // 132: ldc2_w 5416168688463596732
      // 135: lload 2
      // 136: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/nP; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: areturn
      // try (39 -> 43): 44 java/lang/IllegalArgumentException
      // try (49 -> 56): 57 java/lang/IllegalArgumentException
      // try (53 -> 63): 64 java/lang/IllegalArgumentException
      // try (61 -> 69): 70 java/lang/IllegalArgumentException
      // try (97 -> 102): 103 java/lang/IllegalArgumentException
      // try (100 -> 114): 115 java/lang/IllegalArgumentException
   }

   private float k(Object[] param1) {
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
      // 004: checkcast a/Ko
      // 007: astore 3
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Float
      // 00e: invokevirtual java/lang/Float.floatValue ()F
      // 011: fstore 2
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Long
      // 018: invokevirtual java/lang/Long.longValue ()J
      // 01b: lstore 4
      // 01d: pop
      // 01e: getstatic a/C0.b J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: lload 4
      // 028: dup2
      // 029: ldc2_w 45429998132457
      // 02c: lxor
      // 02d: dup2
      // 02e: bipush 48
      // 030: lushr
      // 031: l2i
      // 032: istore 6
      // 034: dup2
      // 035: bipush 16
      // 037: lshl
      // 038: bipush 32
      // 03a: lushr
      // 03b: l2i
      // 03c: istore 7
      // 03e: dup2
      // 03f: bipush 48
      // 041: lshl
      // 042: bipush 48
      // 044: lushr
      // 045: l2i
      // 046: istore 8
      // 048: pop2
      // 049: dup2
      // 04a: ldc2_w 83219680732740
      // 04d: lxor
      // 04e: lstore 9
      // 050: pop2
      // 051: ldc2_w 1878368757578658121
      // 054: lload 4
      // 056: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: aload 0
      // 05c: getfield a/C0.o La/f;
      // 05f: astore 12
      // 061: astore 11
      // 063: aload 12
      // 065: ifnonnull 0c3
      // 068: aload 0
      // 069: aload 11
      // 06b: ifnonnull 09f
      // 06e: goto 07c
      // 071: ldc2_w 1874171133477995855
      // 074: lload 4
      // 076: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: getfield a/C0.Q La/lM;
      // 07f: ifnull 0c1
      // 082: goto 090
      // 085: ldc2_w 1874171133477995855
      // 088: lload 4
      // 08a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: aload 0
      // 091: goto 09f
      // 094: ldc2_w 1874171133477995855
      // 097: lload 4
      // 099: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: getfield a/C0.Q La/lM;
      // 0a2: aload 3
      // 0a3: lload 9
      // 0a5: bipush 2
      // 0a6: anewarray 4
      // 0a9: dup_x2
      // 0aa: dup_x2
      // 0ab: pop
      // 0ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0af: bipush 1
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: bipush 0
      // 0b5: swap
      // 0b6: aastore
      // 0b7: ldc2_w 1874615865739278654
      // 0ba: lload 4
      // 0bc: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: fload 2
      // 0c2: freturn
      // 0c3: aload 0
      // 0c4: aload 11
      // 0c6: ifnonnull 0ec
      // 0c9: getfield a/C0.Q La/lM;
      // 0cc: ifnonnull 0fa
      // 0cf: goto 0dd
      // 0d2: ldc2_w 1874171133477995855
      // 0d5: lload 4
      // 0d7: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: goto 0ec
      // 0e1: ldc2_w 1874171133477995855
      // 0e4: lload 4
      // 0e6: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: new a/lM
      // 0ef: dup
      // 0f0: aload 0
      // 0f1: getfield a/C0.C La/OB;
      // 0f4: invokespecial a/lM.<init> (La/OB;)V
      // 0f7: putfield a/C0.Q La/lM;
      // 0fa: ldc2_w 1884525254713457500
      // 0fd: lload 4
      // 0ff: invokedynamic O (JJ)[I bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: aload 3
      // 105: invokevirtual a/Ko.ordinal ()I
      // 108: iaload
      // 109: tableswitch 53 5 9 35 35 35 35 35
      // 12c: aload 0
      // 12d: getfield a/C0.t La/t;
      // 130: goto 142
      // 133: ldc2_w 1874171133477995855
      // 136: lload 4
      // 138: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: aload 0
      // 13f: getfield a/C0.j La/t;
      // 142: astore 13
      // 144: aload 0
      // 145: getfield a/C0.Q La/lM;
      // 148: aload 3
      // 149: fload 2
      // 14a: aload 0
      // 14b: getfield a/C0.k Z
      // 14e: ifeq 160
      // 151: aconst_null
      // 152: goto 162
      // 155: ldc2_w 1874171133477995855
      // 158: lload 4
      // 15a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: aload 13
      // 162: iload 6
      // 164: i2s
      // 165: iload 7
      // 167: aload 12
      // 169: iload 8
      // 16b: i2s
      // 16c: bipush 7
      // 16e: anewarray 4
      // 171: dup_x1
      // 172: swap
      // 173: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 176: bipush 6
      // 178: swap
      // 179: aastore
      // 17a: dup_x1
      // 17b: swap
      // 17c: bipush 5
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x1
      // 180: swap
      // 181: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 184: bipush 4
      // 185: swap
      // 186: aastore
      // 187: dup_x1
      // 188: swap
      // 189: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18c: bipush 3
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 2
      // 192: swap
      // 193: aastore
      // 194: dup_x1
      // 195: swap
      // 196: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 199: bipush 1
      // 19a: swap
      // 19b: aastore
      // 19c: dup_x1
      // 19d: swap
      // 19e: bipush 0
      // 19f: swap
      // 1a0: aastore
      // 1a1: ldc2_w 1878942805223649219
      // 1a4: lload 4
      // 1a6: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: freturn
      // try (59 -> 64): 65 java/lang/IllegalArgumentException
      // try (61 -> 71): 72 java/lang/IllegalArgumentException
      // try (69 -> 77): 78 java/lang/IllegalArgumentException
      // try (104 -> 109): 110 java/lang/IllegalArgumentException
      // try (107 -> 115): 116 java/lang/IllegalArgumentException
      // try (126 -> 136): 136 java/lang/IllegalArgumentException
      // try (143 -> 152): 152 java/lang/IllegalArgumentException
   }

   void v(Object[] param1) {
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
      // 004: checkcast a/cJ
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/C0.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 36073322631153
      // 01e: lxor
      // 01f: lstore 5
      // 021: dup2
      // 022: ldc2_w 52595391809718
      // 025: lxor
      // 026: lstore 7
      // 028: dup2
      // 029: ldc2_w 25034069737825
      // 02c: lxor
      // 02d: lstore 9
      // 02f: pop2
      // 030: ldc2_w 3663145598450129294
      // 033: lload 3
      // 034: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 11
      // 03b: aload 0
      // 03c: aload 11
      // 03e: ifnonnull 084
      // 041: getfield a/C0.Q La/lM;
      // 044: ifnull 083
      // 047: goto 054
      // 04a: ldc2_w 3658384539080879496
      // 04d: lload 3
      // 04e: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 0
      // 055: getfield a/C0.Q La/lM;
      // 058: aload 2
      // 059: lload 9
      // 05b: bipush 2
      // 05c: anewarray 4
      // 05f: dup_x2
      // 060: dup_x2
      // 061: pop
      // 062: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 065: bipush 1
      // 066: swap
      // 067: aastore
      // 068: dup_x1
      // 069: swap
      // 06a: bipush 0
      // 06b: swap
      // 06c: aastore
      // 06d: ldc2_w 3666462721783642701
      // 070: lload 3
      // 071: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: goto 083
      // 079: ldc2_w 3658384539080879496
      // 07c: lload 3
      // 07d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 0
      // 084: aload 11
      // 086: lload 3
      // 087: lconst_0
      // 088: lcmp
      // 089: ifle 0d4
      // 08c: ifnonnull 0d2
      // 08f: getfield a/C0.B La/lP;
      // 092: ifnull 0d1
      // 095: goto 0a2
      // 098: ldc2_w 3658384539080879496
      // 09b: lload 3
      // 09c: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 0
      // 0a3: getfield a/C0.B La/lP;
      // 0a6: aload 2
      // 0a7: lload 5
      // 0a9: bipush 2
      // 0aa: anewarray 4
      // 0ad: dup_x2
      // 0ae: dup_x2
      // 0af: pop
      // 0b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b3: bipush 1
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x1
      // 0b7: swap
      // 0b8: bipush 0
      // 0b9: swap
      // 0ba: aastore
      // 0bb: ldc2_w 3657570464046346733
      // 0be: lload 3
      // 0bf: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: goto 0d1
      // 0c7: ldc2_w 3658384539080879496
      // 0ca: lload 3
      // 0cb: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: aload 0
      // 0d2: aload 11
      // 0d4: ifnonnull 0f8
      // 0d7: getfield a/C0.M La/lu;
      // 0da: ifnull 119
      // 0dd: goto 0ea
      // 0e0: ldc2_w 3658384539080879496
      // 0e3: lload 3
      // 0e4: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: aload 0
      // 0eb: goto 0f8
      // 0ee: ldc2_w 3658384539080879496
      // 0f1: lload 3
      // 0f2: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: getfield a/C0.M La/lu;
      // 0fb: lload 7
      // 0fd: aload 2
      // 0fe: bipush 2
      // 0ff: anewarray 4
      // 102: dup_x1
      // 103: swap
      // 104: bipush 1
      // 105: swap
      // 106: aastore
      // 107: dup_x2
      // 108: dup_x2
      // 109: pop
      // 10a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10d: bipush 0
      // 10e: swap
      // 10f: aastore
      // 110: ldc2_w 3665660714884820864
      // 113: lload 3
      // 114: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: return
      // try (35 -> 40): 41 java/lang/IllegalArgumentException
      // try (38 -> 66): 67 java/lang/IllegalArgumentException
      // try (72 -> 80): 81 java/lang/IllegalArgumentException
      // try (78 -> 106): 107 java/lang/IllegalArgumentException
      // try (112 -> 116): 117 java/lang/IllegalArgumentException
      // try (114 -> 122): 123 java/lang/IllegalArgumentException
   }

   @Nullable lu G(Object[] var1) {
      return this.M;
   }

   private void W(Object[] param1) {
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
      // 004: checkcast a/MQ
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/C0.b J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 61140631448270
      // 01f: lxor
      // 020: lstore 5
      // 022: dup2
      // 023: ldc2_w 101370049765827
      // 026: lxor
      // 027: lstore 7
      // 029: dup2
      // 02a: ldc2_w 95456587710447
      // 02d: lxor
      // 02e: lstore 9
      // 030: pop2
      // 031: ldc2_w 2441251728517417657
      // 034: lload 2
      // 035: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: aload 4
      // 03c: ldc2_w 2446744747368719810
      // 03f: lload 2
      // 040: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ldc2_w 2446898862313528147
      // 048: lload 2
      // 049: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ET; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: astore 12
      // 050: astore 11
      // 052: aload 12
      // 054: aload 11
      // 056: ifnonnull 06b
      // 059: ifnull 08d
      // 05c: goto 069
      // 05f: ldc2_w 2446082808805031615
      // 062: lload 2
      // 063: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 12
      // 06b: ldc2_w 2444104701625087262
      // 06e: lload 2
      // 06f: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: aload 11
      // 076: ifnonnull 08a
      // 079: ifeq 08d
      // 07c: goto 089
      // 07f: ldc2_w 2446082808805031615
      // 082: lload 2
      // 083: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: bipush 1
      // 08a: goto 08e
      // 08d: bipush 0
      // 08e: istore 13
      // 090: aload 0
      // 091: getfield a/C0.M La/lu;
      // 094: astore 14
      // 096: iload 13
      // 098: lconst_1
      // 099: lload 2
      // 09a: lcmp
      // 09b: ifge 118
      // 09e: aload 11
      // 0a0: ifnonnull 118
      // 0a3: ifeq 109
      // 0a6: goto 0b3
      // 0a9: ldc2_w 2446082808805031615
      // 0ac: lload 2
      // 0ad: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 14
      // 0b5: aload 11
      // 0b7: ifnonnull 0ef
      // 0ba: goto 0c7
      // 0bd: ldc2_w 2446082808805031615
      // 0c0: lload 2
      // 0c1: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: ifnonnull 109
      // 0ca: goto 0d7
      // 0cd: ldc2_w 2446082808805031615
      // 0d0: lload 2
      // 0d1: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: new a/lu
      // 0da: dup
      // 0db: aload 0
      // 0dc: getfield a/C0.C La/OB;
      // 0df: invokespecial a/lu.<init> (La/OB;)V
      // 0e2: goto 0ef
      // 0e5: ldc2_w 2446082808805031615
      // 0e8: lload 2
      // 0e9: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: astore 14
      // 0f1: aload 11
      // 0f3: aload 0
      // 0f4: aload 14
      // 0f6: putfield a/C0.M La/lu;
      // 0f9: aload 0
      // 0fa: getfield a/C0.C La/OB;
      // 0fd: ldc2_w 2442175136607011211
      // 100: lload 2
      // 101: invokedynamic P (Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ifnull 17c
      // 109: iload 13
      // 10b: goto 118
      // 10e: ldc2_w 2446082808805031615
      // 111: lload 2
      // 112: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: ifne 17c
      // 11b: aload 14
      // 11d: lconst_1
      // 11e: lload 2
      // 11f: lcmp
      // 120: ifge 17e
      // 123: aload 11
      // 125: ifnonnull 17e
      // 128: goto 135
      // 12b: ldc2_w 2446082808805031615
      // 12e: lload 2
      // 12f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: ifnull 17c
      // 138: goto 145
      // 13b: ldc2_w 2446082808805031615
      // 13e: lload 2
      // 13f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: aload 14
      // 147: lload 5
      // 149: bipush 1
      // 14a: anewarray 4
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 153: bipush 0
      // 154: swap
      // 155: aastore
      // 156: ldc2_w 2437535562511615555
      // 159: lload 2
      // 15a: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: aload 0
      // 160: aconst_null
      // 161: putfield a/C0.M La/lu;
      // 164: aload 0
      // 165: getfield a/C0.C La/OB;
      // 168: ldc2_w 2442175136607011211
      // 16b: lload 2
      // 16c: invokedynamic P (Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: return
      // 172: ldc2_w 2446082808805031615
      // 175: lload 2
      // 176: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: aload 14
      // 17e: aload 11
      // 180: ifnonnull 1e3
      // 183: ifnull 2ad
      // 186: goto 193
      // 189: ldc2_w 2446082808805031615
      // 18c: lload 2
      // 18d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: athrow
      // 193: aload 14
      // 195: aload 4
      // 197: ldc2_w 2445222539260339980
      // 19a: lload 2
      // 19b: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: ldc2_w 2437833171879116947
      // 1a3: lload 2
      // 1a4: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/t; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: aload 4
      // 1ab: ldc2_w 2447329954022369411
      // 1ae: lload 2
      // 1af: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ldc2_w 2437833171879116947
      // 1b7: lload 2
      // 1b8: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/t; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: bipush 2
      // 1be: anewarray 4
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: bipush 1
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: bipush 0
      // 1c9: swap
      // 1ca: aastore
      // 1cb: ldc2_w 2445331348759887213
      // 1ce: lload 2
      // 1cf: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: aload 14
      // 1d6: goto 1e3
      // 1d9: ldc2_w 2446082808805031615
      // 1dc: lload 2
      // 1dd: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: athrow
      // 1e3: aload 12
      // 1e5: lconst_1
      // 1e6: lload 2
      // 1e7: lcmp
      // 1e8: ifge 202
      // 1eb: aload 11
      // 1ed: ifnonnull 202
      // 1f0: ifnull 224
      // 1f3: goto 200
      // 1f6: ldc2_w 2446082808805031615
      // 1f9: lload 2
      // 1fa: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: athrow
      // 200: aload 12
      // 202: ldc2_w 2436472810482513104
      // 205: lload 2
      // 206: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: aload 11
      // 20d: ifnonnull 221
      // 210: ifeq 224
      // 213: goto 220
      // 216: ldc2_w 2446082808805031615
      // 219: lload 2
      // 21a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: athrow
      // 220: bipush 1
      // 221: goto 225
      // 224: bipush 0
      // 225: lload 7
      // 227: dup2_x1
      // 228: pop2
      // 229: bipush 2
      // 22a: anewarray 4
      // 22d: dup_x1
      // 22e: swap
      // 22f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 232: bipush 1
      // 233: swap
      // 234: aastore
      // 235: dup_x2
      // 236: dup_x2
      // 237: pop
      // 238: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23b: bipush 0
      // 23c: swap
      // 23d: aastore
      // 23e: ldc2_w 2448080560336948751
      // 241: lload 2
      // 242: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: aload 14
      // 249: aload 12
      // 24b: lload 2
      // 24c: lconst_0
      // 24d: lcmp
      // 24e: ifle 268
      // 251: aload 11
      // 253: ifnonnull 268
      // 256: ifnull 28a
      // 259: goto 266
      // 25c: ldc2_w 2446082808805031615
      // 25f: lload 2
      // 260: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: aload 12
      // 268: ldc2_w 2444661565831598997
      // 26b: lload 2
      // 26c: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: aload 11
      // 273: ifnonnull 287
      // 276: ifeq 28a
      // 279: goto 286
      // 27c: ldc2_w 2446082808805031615
      // 27f: lload 2
      // 280: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: athrow
      // 286: bipush 1
      // 287: goto 28b
      // 28a: bipush 0
      // 28b: lload 9
      // 28d: dup2_x1
      // 28e: pop2
      // 28f: bipush 2
      // 290: anewarray 4
      // 293: dup_x1
      // 294: swap
      // 295: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 298: bipush 1
      // 299: swap
      // 29a: aastore
      // 29b: dup_x2
      // 29c: dup_x2
      // 29d: pop
      // 29e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a1: bipush 0
      // 2a2: swap
      // 2a3: aastore
      // 2a4: ldc2_w 2440933012461692651
      // 2a7: lload 2
      // 2a8: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: return
      // try (43 -> 47): 48 java/lang/IllegalArgumentException
      // try (53 -> 59): 60 java/lang/IllegalArgumentException
      // try (71 -> 79): 80 java/lang/IllegalArgumentException
      // try (78 -> 87): 88 java/lang/IllegalArgumentException
      // try (84 -> 93): 94 java/lang/IllegalArgumentException
      // try (92 -> 103): 104 java/lang/IllegalArgumentException
      // try (109 -> 120): 121 java/lang/IllegalArgumentException
      // try (125 -> 133): 134 java/lang/IllegalArgumentException
      // try (126 -> 139): 140 java/lang/IllegalArgumentException
      // try (138 -> 167): 167 java/lang/IllegalArgumentException
      // try (172 -> 175): 176 java/lang/IllegalArgumentException
      // try (174 -> 211): 212 java/lang/IllegalArgumentException
      // try (216 -> 224): 225 java/lang/IllegalArgumentException
      // try (230 -> 236): 237 java/lang/IllegalArgumentException
      // try (244 -> 274): 275 java/lang/IllegalArgumentException
      // try (280 -> 286): 287 java/lang/IllegalArgumentException
   }

   private void a(Object[] param1) {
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
      // 00f: checkcast a/MQ
      // 012: astore 2
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 3
      // 01d: pop
      // 01e: lload 4
      // 020: bipush 16
      // 022: lshl
      // 023: iload 3
      // 024: i2l
      // 025: bipush 48
      // 027: lshl
      // 028: bipush 48
      // 02a: lushr
      // 02b: lor
      // 02c: getstatic a/C0.b J
      // 02f: lxor
      // 030: lstore 6
      // 032: lload 6
      // 034: dup2
      // 035: ldc2_w 125917596359499
      // 038: lxor
      // 039: lstore 8
      // 03b: dup2
      // 03c: ldc2_w 13265961806850
      // 03f: lxor
      // 040: lstore 10
      // 042: pop2
      // 043: ldc2_w 7124748366390069688
      // 046: lload 6
      // 048: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: aload 2
      // 04e: ldc2_w 7129081528803160778
      // 051: lload 6
      // 053: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: bipush 0
      // 059: ldc2_w 7120249268443140403
      // 05c: lload 6
      // 05e: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: istore 13
      // 065: astore 12
      // 067: aload 0
      // 068: getfield a/C0.B La/lP;
      // 06b: astore 14
      // 06d: iload 13
      // 06f: aload 12
      // 071: ifnonnull 104
      // 074: ifeq 0f4
      // 077: goto 085
      // 07a: ldc2_w 7130071486754995646
      // 07d: lload 6
      // 07f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 14
      // 087: aload 12
      // 089: ifnonnull 0c4
      // 08c: goto 09a
      // 08f: ldc2_w 7130071486754995646
      // 092: lload 6
      // 094: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: ifnonnull 0f4
      // 09d: goto 0ab
      // 0a0: ldc2_w 7130071486754995646
      // 0a3: lload 6
      // 0a5: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: new a/lP
      // 0ae: dup
      // 0af: aload 0
      // 0b0: getfield a/C0.C La/OB;
      // 0b3: invokespecial a/lP.<init> (La/OB;)V
      // 0b6: goto 0c4
      // 0b9: ldc2_w 7130071486754995646
      // 0bc: lload 6
      // 0be: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: astore 14
      // 0c6: aload 12
      // 0c8: aload 0
      // 0c9: aload 14
      // 0cb: putfield a/C0.B La/lP;
      // 0ce: aload 0
      // 0cf: bipush 0
      // 0d0: lload 8
      // 0d2: bipush 2
      // 0d3: anewarray 4
      // 0d6: dup_x2
      // 0d7: dup_x2
      // 0d8: pop
      // 0d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dc: bipush 1
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e4: bipush 0
      // 0e5: swap
      // 0e6: aastore
      // 0e7: ldc2_w 7124186952850123959
      // 0ea: lload 6
      // 0ec: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifnull 15d
      // 0f4: iload 13
      // 0f6: goto 104
      // 0f9: ldc2_w 7130071486754995646
      // 0fc: lload 6
      // 0fe: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: ifne 15d
      // 107: aload 14
      // 109: iload 3
      // 10a: ifge 15f
      // 10d: aload 12
      // 10f: ifnonnull 15f
      // 112: goto 120
      // 115: ldc2_w 7130071486754995646
      // 118: lload 6
      // 11a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: ifnull 15d
      // 123: goto 131
      // 126: ldc2_w 7130071486754995646
      // 129: lload 6
      // 12b: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: aload 14
      // 133: lload 10
      // 135: bipush 1
      // 136: anewarray 4
      // 139: dup_x2
      // 13a: dup_x2
      // 13b: pop
      // 13c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13f: bipush 0
      // 140: swap
      // 141: aastore
      // 142: ldc2_w 7124450902033582294
      // 145: lload 6
      // 147: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: aload 0
      // 14d: aconst_null
      // 14e: putfield a/C0.B La/lP;
      // 151: return
      // 152: ldc2_w 7130071486754995646
      // 155: lload 6
      // 157: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: aload 14
      // 15f: aload 12
      // 161: ifnonnull 177
      // 164: ifnull 195
      // 167: goto 175
      // 16a: ldc2_w 7130071486754995646
      // 16d: lload 6
      // 16f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: aload 14
      // 177: aload 2
      // 178: ldc2_w 7131291684496599593
      // 17b: lload 6
      // 17d: invokedynamic P (Ljava/lang/Object;JJ)La/t; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: bipush 1
      // 183: anewarray 4
      // 186: dup_x1
      // 187: swap
      // 188: bipush 0
      // 189: swap
      // 18a: aastore
      // 18b: ldc2_w 7121427747307099562
      // 18e: lload 6
      // 190: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: return
      // try (58 -> 62): 63 java/lang/IllegalArgumentException
      // try (61 -> 70): 71 java/lang/IllegalArgumentException
      // try (67 -> 76): 77 java/lang/IllegalArgumentException
      // try (75 -> 86): 87 java/lang/IllegalArgumentException
      // try (92 -> 119): 120 java/lang/IllegalArgumentException
      // try (124 -> 130): 131 java/lang/IllegalArgumentException
      // try (125 -> 136): 137 java/lang/IllegalArgumentException
      // try (135 -> 159): 159 java/lang/IllegalArgumentException
      // try (164 -> 167): 168 java/lang/IllegalArgumentException
   }

   void O(Object[] param1) {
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
      // 00e: checkcast java/lang/Boolean
      // 011: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 014: istore 2
      // 015: pop
      // 016: getstatic a/C0.b J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 32126860384846
      // 021: lxor
      // 022: lstore 5
      // 024: dup2
      // 025: ldc2_w 67226744005680
      // 028: lxor
      // 029: lstore 7
      // 02b: pop2
      // 02c: ldc2_w -7596390648926994996
      // 02f: lload 3
      // 030: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: aload 0
      // 036: getfield a/C0.B La/lP;
      // 039: astore 10
      // 03b: aload 0
      // 03c: getfield a/C0.C La/OB;
      // 03f: ldc2_w -7594163997611079309
      // 042: lload 3
      // 043: invokedynamic P (Ljava/lang/Object;JJ)La/cJ; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: astore 11
      // 04a: astore 9
      // 04c: aload 10
      // 04e: ifnull 063
      // 051: aload 11
      // 053: ifnonnull 06e
      // 056: goto 063
      // 059: ldc2_w -7600079276287800886
      // 05c: lload 3
      // 05d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: return
      // 064: ldc2_w -7600079276287800886
      // 067: lload 3
      // 068: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: iload 2
      // 06f: aload 9
      // 071: ifnonnull 0c8
      // 074: ifeq 0ab
      // 077: goto 084
      // 07a: ldc2_w -7600079276287800886
      // 07d: lload 3
      // 07e: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: aload 10
      // 086: lload 7
      // 088: bipush 1
      // 089: anewarray 4
      // 08c: dup_x2
      // 08d: dup_x2
      // 08e: pop
      // 08f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 092: bipush 0
      // 093: swap
      // 094: aastore
      // 095: ldc2_w -7592482583189556232
      // 098: lload 3
      // 099: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: goto 0ab
      // 0a1: ldc2_w -7600079276287800886
      // 0a4: lload 3
      // 0a5: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 10
      // 0ad: aload 9
      // 0af: ifnonnull 0cd
      // 0b2: ldc2_w -7591752460549198821
      // 0b5: lload 3
      // 0b6: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: goto 0c8
      // 0be: ldc2_w -7600079276287800886
      // 0c1: lload 3
      // 0c2: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: ifne 108
      // 0cb: aload 10
      // 0cd: sipush 6825
      // 0d0: ldc2_w 3555622295364068769
      // 0d3: lload 3
      // 0d4: lxor
      // 0d5: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w -7591752460549198821
      // 0dd: lload 3
      // 0de: invokedynamic R (Ljava/lang/Object;ZJJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: aload 11
      // 0e5: aload 0
      // 0e6: getfield a/C0.C La/OB;
      // 0e9: lload 5
      // 0eb: dup2_x1
      // 0ec: pop2
      // 0ed: bipush 2
      // 0ee: anewarray 4
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: bipush 1
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x2
      // 0f7: dup_x2
      // 0f8: pop
      // 0f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fc: bipush 0
      // 0fd: swap
      // 0fe: aastore
      // 0ff: ldc2_w -7598727376634883637
      // 102: lload 3
      // 103: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: return
      // try (41 -> 45): 46 java/lang/IllegalArgumentException
      // try (43 -> 51): 51 java/lang/IllegalArgumentException
      // try (55 -> 59): 60 java/lang/IllegalArgumentException
      // try (58 -> 78): 79 java/lang/IllegalArgumentException
      // try (83 -> 89): 90 java/lang/IllegalArgumentException
   }

   public void v(boolean var1) {
      this.s = var1;
   }

   public boolean L(float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0.b J
      // 03: ldc2_w 139953688303867
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 123540552414066
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -5193400590851351371
      // 14: lload 3
      // 15: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: getfield a/C0.B La/lP;
      // 1e: astore 8
      // 20: aload 0
      // 21: getfield a/C0.C La/OB;
      // 24: ldc2_w -5192755081648617255
      // 27: lload 3
      // 28: invokedynamic P (Ljava/lang/Object;JJ)La/f; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: astore 9
      // 2f: astore 7
      // 31: aload 8
      // 33: ifnull 7a
      // 36: aload 9
      // 38: aload 7
      // 3a: ifnonnull 5c
      // 3d: goto 4a
      // 40: ldc2_w -5188569583860717389
      // 43: lload 3
      // 44: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: ifnull 7a
      // 4d: goto 5a
      // 50: ldc2_w -5188569583860717389
      // 53: lload 3
      // 54: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 9
      // 5c: ldc2_w -5193314326597648882
      // 5f: lload 3
      // 60: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: aload 7
      // 67: ifnonnull ba
      // 6a: ifeq 86
      // 6d: goto 7a
      // 70: ldc2_w -5188569583860717389
      // 73: lload 3
      // 74: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: bipush 0
      // 7b: ireturn
      // 7c: ldc2_w -5188569583860717389
      // 7f: lload 3
      // 80: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 8
      // 88: fload 1
      // 89: fload 2
      // 8a: aload 9
      // 8c: lload 5
      // 8e: bipush 4
      // 8f: anewarray 4
      // 92: dup_x2
      // 93: dup_x2
      // 94: pop
      // 95: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 98: bipush 3
      // 99: swap
      // 9a: aastore
      // 9b: dup_x1
      // 9c: swap
      // 9d: bipush 2
      // 9e: swap
      // 9f: aastore
      // a0: dup_x1
      // a1: swap
      // a2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // a5: bipush 1
      // a6: swap
      // a7: aastore
      // a8: dup_x1
      // a9: swap
      // aa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // ad: bipush 0
      // ae: swap
      // af: aastore
      // b0: ldc2_w -5196988539793756675
      // b3: lload 3
      // b4: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: bipush 1
      // ba: ireturn
      // try (23 -> 28): 29 java/lang/IllegalArgumentException
      // try (25 -> 34): 35 java/lang/IllegalArgumentException
      // try (40 -> 46): 47 java/lang/IllegalArgumentException
      // try (45 -> 53): 53 java/lang/IllegalArgumentException
   }

   void H(Object @Nullable [] var1) {
      f var2 = (f)var1[0];
      long var3 = (Long)var1[1];
      var3 = b ^ var3;
      long var5 = var3 ^ 98333848119249L;
      String var10000 = b<"x">(-9103404341416858894L, var3);
      lP var8 = this.B;
      String var7 = var10000;

      label20: {
         try {
            var11 = var8;
            if (var7 != null) {
               break label20;
            }

            if (var8 == null) {
               return;
            }
         } catch (IllegalArgumentException var9) {
            throw b<"x">(var9, -9099207340354380044L, var3);
         }

         var11 = var8;
      }

      b<"P">(var11, new Object[]{var2, var5}, -9098778514907580022L, var3);
   }

   private void n(Object[] param1) {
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
      // 004: checkcast a/MQ
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 5
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 3
      // 01d: pop
      // 01e: getstatic a/C0.b J
      // 021: lload 5
      // 023: lxor
      // 024: lstore 5
      // 026: lload 5
      // 028: dup2
      // 029: ldc2_w 125312625766908
      // 02c: lxor
      // 02d: lstore 7
      // 02f: pop2
      // 030: ldc2_w 8898343454648078373
      // 033: lload 5
      // 035: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 9
      // 03c: lload 3
      // 03d: getstatic a/C0.L J
      // 040: land
      // 041: aload 9
      // 043: ifnonnull 0cd
      // 046: lconst_0
      // 047: lload 5
      // 049: lconst_1
      // 04a: lcmp
      // 04b: iflt 0cc
      // 04e: lcmp
      // 04f: ifeq 0c8
      // 052: goto 060
      // 055: ldc2_w 8894168224404153379
      // 058: lload 5
      // 05a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: aload 0
      // 061: getfield a/C0.C La/OB;
      // 064: lload 7
      // 066: aload 2
      // 067: ldc2_w 8897192757144947795
      // 06a: lload 5
      // 06c: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: ldc2_w 8885572604484960121
      // 074: lload 5
      // 076: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: ldc2_w 8898523716272859465
      // 07e: lload 5
      // 080: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: bipush 5
      // 086: anewarray 4
      // 089: dup_x1
      // 08a: swap
      // 08b: bipush 4
      // 08c: swap
      // 08d: aastore
      // 08e: dup_x1
      // 08f: swap
      // 090: bipush 3
      // 091: swap
      // 092: aastore
      // 093: dup_x1
      // 094: swap
      // 095: bipush 2
      // 096: swap
      // 097: aastore
      // 098: dup_x1
      // 099: swap
      // 09a: bipush 1
      // 09b: swap
      // 09c: aastore
      // 09d: dup_x2
      // 09e: dup_x2
      // 09f: pop
      // 0a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a3: bipush 0
      // 0a4: swap
      // 0a5: aastore
      // 0a6: ldc2_w 8882160507486808541
      // 0a9: lload 5
      // 0ab: invokedynamic x (Ljava/lang/Object;JJ)La/CNC; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w 8898550433179618958
      // 0b3: lload 5
      // 0b5: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: goto 0c8
      // 0bd: ldc2_w 8894168224404153379
      // 0c0: lload 5
      // 0c2: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: lload 3
      // 0c9: getstatic a/C0.h J
      // 0cc: land
      // 0cd: aload 9
      // 0cf: ifnonnull 159
      // 0d2: lconst_0
      // 0d3: lload 5
      // 0d5: lconst_0
      // 0d6: lcmp
      // 0d7: iflt 158
      // 0da: lcmp
      // 0db: ifeq 154
      // 0de: goto 0ec
      // 0e1: ldc2_w 8894168224404153379
      // 0e4: lload 5
      // 0e6: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: getfield a/C0.C La/OB;
      // 0f0: lload 7
      // 0f2: aload 2
      // 0f3: ldc2_w 8896774175726511979
      // 0f6: lload 5
      // 0f8: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w 8897051244760975549
      // 100: lload 5
      // 102: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ldc2_w 8895320061411839708
      // 10a: lload 5
      // 10c: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: bipush 5
      // 112: anewarray 4
      // 115: dup_x1
      // 116: swap
      // 117: bipush 4
      // 118: swap
      // 119: aastore
      // 11a: dup_x1
      // 11b: swap
      // 11c: bipush 3
      // 11d: swap
      // 11e: aastore
      // 11f: dup_x1
      // 120: swap
      // 121: bipush 2
      // 122: swap
      // 123: aastore
      // 124: dup_x1
      // 125: swap
      // 126: bipush 1
      // 127: swap
      // 128: aastore
      // 129: dup_x2
      // 12a: dup_x2
      // 12b: pop
      // 12c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12f: bipush 0
      // 130: swap
      // 131: aastore
      // 132: ldc2_w 8882160507486808541
      // 135: lload 5
      // 137: invokedynamic x (Ljava/lang/Object;JJ)La/CNC; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w 8893121308796465454
      // 13f: lload 5
      // 141: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: goto 154
      // 149: ldc2_w 8894168224404153379
      // 14c: lload 5
      // 14e: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: lload 3
      // 155: getstatic a/C0.Z J
      // 158: land
      // 159: lconst_0
      // 15a: lcmp
      // 15b: ifeq 1d9
      // 15e: aload 0
      // 15f: getfield a/C0.C La/OB;
      // 162: new a/CJE
      // 165: dup
      // 166: aload 2
      // 167: ldc2_w 8884793154969787901
      // 16a: lload 5
      // 16c: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: fconst_0
      // 172: ldc2_w 8898784225161919888
      // 175: lload 5
      // 177: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: aload 2
      // 17d: ldc2_w 8898731773318996956
      // 180: lload 5
      // 182: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: fconst_0
      // 188: ldc2_w 8898784225161919888
      // 18b: lload 5
      // 18d: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: aload 2
      // 193: ldc2_w 8894071523687543684
      // 196: lload 5
      // 198: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: fconst_0
      // 19e: ldc2_w 8898784225161919888
      // 1a1: lload 5
      // 1a3: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: aload 2
      // 1a9: ldc2_w 8892225173721656077
      // 1ac: lload 5
      // 1ae: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: fconst_0
      // 1b4: ldc2_w 8898784225161919888
      // 1b7: lload 5
      // 1b9: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: invokespecial a/CJE.<init> (FFFF)V
      // 1c1: ldc2_w 8885098815099585038
      // 1c4: lload 5
      // 1c6: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: goto 1d9
      // 1ce: ldc2_w 8894168224404153379
      // 1d1: lload 5
      // 1d3: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: return
      // try (33 -> 45): 46 java/lang/IllegalArgumentException
      // try (38 -> 98): 99 java/lang/IllegalArgumentException
      // try (106 -> 115): 116 java/lang/IllegalArgumentException
      // try (108 -> 168): 169 java/lang/IllegalArgumentException
      // try (176 -> 219): 220 java/lang/IllegalArgumentException
   }

   private void J(Object[] param1) {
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
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/MQ
      // 012: astore 4
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: pop
      // 01f: getstatic a/C0.b J
      // 022: lload 5
      // 024: lxor
      // 025: lstore 5
      // 027: lload 5
      // 029: dup2
      // 02a: ldc2_w 19113508498709
      // 02d: lxor
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w 72511152867864
      // 034: lxor
      // 035: lstore 9
      // 037: dup2
      // 038: ldc2_w 61317283759110
      // 03b: lxor
      // 03c: lstore 11
      // 03e: dup2
      // 03f: ldc2_w 97225938496753
      // 042: lxor
      // 043: lstore 13
      // 045: dup2
      // 046: ldc2_w 128228661414938
      // 049: lxor
      // 04a: lstore 15
      // 04c: dup2
      // 04d: ldc2_w 90783359495845
      // 050: lxor
      // 051: lstore 17
      // 053: pop2
      // 054: ldc2_w 1864321544979018375
      // 057: lload 5
      // 059: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: aload 0
      // 05f: getfield a/C0.C La/OB;
      // 062: ldc2_w 1855502074448493895
      // 065: lload 5
      // 067: invokedynamic P (Ljava/lang/Object;JJ)La/Pk; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: astore 20
      // 06e: astore 19
      // 070: lload 2
      // 071: ldc2_w 1861261414367181791
      // 074: lload 5
      // 076: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: ldc2_w 1862752071918926102
      // 07e: lload 5
      // 080: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: land
      // 086: lconst_0
      // 087: lcmp
      // 088: dup
      // 089: istore 23
      // 08b: aload 19
      // 08d: ifnonnull 0df
      // 090: ifeq 0c0
      // 093: goto 0a1
      // 096: ldc2_w 1858944621539837569
      // 099: lload 5
      // 09b: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: iload 23
      // 0a3: sipush 21881
      // 0a6: ldc2_w 8343690031586518322
      // 0a9: lload 5
      // 0ab: lxor
      // 0ac: lload 5
      // 0ae: lconst_1
      // 0af: lcmp
      // 0b0: iflt 0cb
      // 0b3: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ixor
      // 0b9: istore 24
      // 0bb: aload 19
      // 0bd: ifnull 7a9
      // 0c0: iload 23
      // 0c2: sipush 22692
      // 0c5: ldc2_w 1432999280676350176
      // 0c8: lload 5
      // 0ca: lxor
      // 0cb: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ixor
      // 0d1: goto 0df
      // 0d4: ldc2_w 1858944621539837569
      // 0d7: lload 5
      // 0d9: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: istore 24
      // 0e1: lload 5
      // 0e3: lconst_0
      // 0e4: lcmp
      // 0e5: ifle 0ed
      // 0e8: aload 19
      // 0ea: ifnull 7a9
      // 0ed: aload 4
      // 0ef: ldc2_w 1861261414367181791
      // 0f2: lload 5
      // 0f4: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: fconst_0
      // 0fa: ldc2_w 1863636691136044850
      // 0fd: lload 5
      // 0ff: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: fstore 21
      // 106: aload 20
      // 108: aload 0
      // 109: ldc2_w 1861261414367181791
      // 10c: lload 5
      // 10e: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: fload 21
      // 115: lload 13
      // 117: bipush 3
      // 118: anewarray 4
      // 11b: dup_x2
      // 11c: dup_x2
      // 11d: pop
      // 11e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 121: bipush 2
      // 122: swap
      // 123: aastore
      // 124: dup_x1
      // 125: swap
      // 126: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 129: bipush 1
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x1
      // 12d: swap
      // 12e: bipush 0
      // 12f: swap
      // 130: aastore
      // 131: ldc2_w 1856999297057933713
      // 134: lload 5
      // 136: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: lload 9
      // 13d: dup2_x1
      // 13e: pop2
      // 13f: fload 21
      // 141: bipush 3
      // 142: anewarray 4
      // 145: dup_x1
      // 146: swap
      // 147: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 14a: bipush 2
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x1
      // 14e: swap
      // 14f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 152: bipush 1
      // 153: swap
      // 154: aastore
      // 155: dup_x2
      // 156: dup_x2
      // 157: pop
      // 158: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15b: bipush 0
      // 15c: swap
      // 15d: aastore
      // 15e: ldc2_w 1868882850560766936
      // 161: lload 5
      // 163: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: lload 2
      // 169: ldc2_w 1867332331814490853
      // 16c: lload 5
      // 16e: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: ldc2_w 1862752071918926102
      // 176: lload 5
      // 178: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: land
      // 17e: lconst_0
      // 17f: aload 19
      // 181: ifnonnull 249
      // 184: lcmp
      // 185: lconst_1
      // 186: lload 5
      // 188: lcmp
      // 189: ifgt 24a
      // 18c: ifeq 218
      // 18f: goto 19d
      // 192: ldc2_w 1858944621539837569
      // 195: lload 5
      // 197: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: aload 4
      // 19f: ldc2_w 1867332331814490853
      // 1a2: lload 5
      // 1a4: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: fconst_0
      // 1aa: ldc2_w 1863636691136044850
      // 1ad: lload 5
      // 1af: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: fstore 21
      // 1b6: aload 20
      // 1b8: aload 0
      // 1b9: ldc2_w 1867332331814490853
      // 1bc: lload 5
      // 1be: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: fload 21
      // 1c5: lload 13
      // 1c7: bipush 3
      // 1c8: anewarray 4
      // 1cb: dup_x2
      // 1cc: dup_x2
      // 1cd: pop
      // 1ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d1: bipush 2
      // 1d2: swap
      // 1d3: aastore
      // 1d4: dup_x1
      // 1d5: swap
      // 1d6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1d9: bipush 1
      // 1da: swap
      // 1db: aastore
      // 1dc: dup_x1
      // 1dd: swap
      // 1de: bipush 0
      // 1df: swap
      // 1e0: aastore
      // 1e1: ldc2_w 1856999297057933713
      // 1e4: lload 5
      // 1e6: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: lload 11
      // 1ed: dup2_x1
      // 1ee: pop2
      // 1ef: fload 21
      // 1f1: bipush 3
      // 1f2: anewarray 4
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1fa: bipush 2
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 202: bipush 1
      // 203: swap
      // 204: aastore
      // 205: dup_x2
      // 206: dup_x2
      // 207: pop
      // 208: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20b: bipush 0
      // 20c: swap
      // 20d: aastore
      // 20e: ldc2_w 1867969658391440112
      // 211: lload 5
      // 213: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: lload 2
      // 219: ldc2_w 1862348708249332886
      // 21c: lconst_1
      // 21d: lload 5
      // 21f: lcmp
      // 220: ifgt 2dd
      // 223: lload 5
      // 225: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: aload 19
      // 22c: ifnonnull 2d3
      // 22f: ldc2_w 1862752071918926102
      // 232: lload 5
      // 234: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: land
      // 23a: lconst_0
      // 23b: goto 249
      // 23e: ldc2_w 1858944621539837569
      // 241: lload 5
      // 243: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: athrow
      // 249: lcmp
      // 24a: ifeq 2c8
      // 24d: aload 4
      // 24f: ldc2_w 1862348708249332886
      // 252: lload 5
      // 254: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: fconst_1
      // 25a: ldc2_w 1863636691136044850
      // 25d: lload 5
      // 25f: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: fstore 21
      // 266: aload 20
      // 268: aload 0
      // 269: ldc2_w 1862348708249332886
      // 26c: lload 5
      // 26e: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: fload 21
      // 275: lload 13
      // 277: bipush 3
      // 278: anewarray 4
      // 27b: dup_x2
      // 27c: dup_x2
      // 27d: pop
      // 27e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 281: bipush 2
      // 282: swap
      // 283: aastore
      // 284: dup_x1
      // 285: swap
      // 286: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 289: bipush 1
      // 28a: swap
      // 28b: aastore
      // 28c: dup_x1
      // 28d: swap
      // 28e: bipush 0
      // 28f: swap
      // 290: aastore
      // 291: ldc2_w 1856999297057933713
      // 294: lload 5
      // 296: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: lload 17
      // 29d: dup2_x1
      // 29e: pop2
      // 29f: fload 21
      // 2a1: bipush 3
      // 2a2: anewarray 4
      // 2a5: dup_x1
      // 2a6: swap
      // 2a7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2aa: bipush 2
      // 2ab: swap
      // 2ac: aastore
      // 2ad: dup_x1
      // 2ae: swap
      // 2af: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2b2: bipush 1
      // 2b3: swap
      // 2b4: aastore
      // 2b5: dup_x2
      // 2b6: dup_x2
      // 2b7: pop
      // 2b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bb: bipush 0
      // 2bc: swap
      // 2bd: aastore
      // 2be: ldc2_w 1857608219718189101
      // 2c1: lload 5
      // 2c3: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: lload 2
      // 2c9: ldc2_w 1861923666106321086
      // 2cc: lload 5
      // 2ce: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: ldc2_w 1862752071918926102
      // 2d6: lload 5
      // 2d8: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: lconst_0
      // 2de: lload 5
      // 2e0: lcmp
      // 2e1: ifge 394
      // 2e4: land
      // 2e5: aload 19
      // 2e7: ifnonnull 393
      // 2ea: lconst_0
      // 2eb: lconst_0
      // 2ec: lload 5
      // 2ee: lcmp
      // 2ef: ifgt 392
      // 2f2: lcmp
      // 2f3: ifeq 37d
      // 2f6: goto 304
      // 2f9: ldc2_w 1858944621539837569
      // 2fc: lload 5
      // 2fe: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: athrow
      // 304: aload 4
      // 306: ldc2_w 1861923666106321086
      // 309: lload 5
      // 30b: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: fconst_1
      // 311: ldc2_w 1863636691136044850
      // 314: lload 5
      // 316: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: fstore 21
      // 31d: aload 20
      // 31f: aload 0
      // 320: ldc2_w 1861923666106321086
      // 323: lload 5
      // 325: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: fload 21
      // 32c: lload 13
      // 32e: bipush 3
      // 32f: anewarray 4
      // 332: dup_x2
      // 333: dup_x2
      // 334: pop
      // 335: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 338: bipush 2
      // 339: swap
      // 33a: aastore
      // 33b: dup_x1
      // 33c: swap
      // 33d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 340: bipush 1
      // 341: swap
      // 342: aastore
      // 343: dup_x1
      // 344: swap
      // 345: bipush 0
      // 346: swap
      // 347: aastore
      // 348: ldc2_w 1856999297057933713
      // 34b: lload 5
      // 34d: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: fload 21
      // 354: lload 7
      // 356: bipush 3
      // 357: anewarray 4
      // 35a: dup_x2
      // 35b: dup_x2
      // 35c: pop
      // 35d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 360: bipush 2
      // 361: swap
      // 362: aastore
      // 363: dup_x1
      // 364: swap
      // 365: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 368: bipush 1
      // 369: swap
      // 36a: aastore
      // 36b: dup_x1
      // 36c: swap
      // 36d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 370: bipush 0
      // 371: swap
      // 372: aastore
      // 373: ldc2_w 1860125640952318772
      // 376: lload 5
      // 378: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37d: lload 2
      // 37e: ldc2_w 1861165213346137140
      // 381: lload 5
      // 383: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: ldc2_w 1862752071918926102
      // 38b: lload 5
      // 38d: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: land
      // 393: lconst_0
      // 394: lcmp
      // 395: lconst_0
      // 396: lload 5
      // 398: lcmp
      // 399: ifge 3ec
      // 39c: dup
      // 39d: aload 19
      // 39f: ifnonnull 3eb
      // 3a2: istore 23
      // 3a4: lconst_1
      // 3a5: lload 5
      // 3a7: lcmp
      // 3a8: ifge 3cf
      // 3ab: ifeq 3cd
      // 3ae: iload 23
      // 3b0: sipush 20422
      // 3b3: ldc2_w 3655358356465598337
      // 3b6: lload 5
      // 3b8: lxor
      // 3b9: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: lconst_1
      // 3bf: lload 5
      // 3c1: lcmp
      // 3c2: ifge 7bc
      // 3c5: ixor
      // 3c6: istore 24
      // 3c8: aload 19
      // 3ca: ifnull 7a9
      // 3cd: iload 23
      // 3cf: sipush 2055
      // 3d2: ldc2_w 6433155975330297921
      // 3d5: lload 5
      // 3d7: lxor
      // 3d8: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: goto 3eb
      // 3e0: ldc2_w 1858944621539837569
      // 3e3: lload 5
      // 3e5: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: athrow
      // 3eb: ixor
      // 3ec: lload 5
      // 3ee: ldc2_w -9099326882585198222
      // 3f1: lcmp
      // 3f2: ifle 7bd
      // 3f5: istore 24
      // 3f7: aload 19
      // 3f9: ifnull 7a9
      // 3fc: aload 4
      // 3fe: ldc2_w 1861165213346137140
      // 401: lload 5
      // 403: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 408: fconst_0
      // 409: ldc2_w 1863636691136044850
      // 40c: lload 5
      // 40e: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: fstore 21
      // 415: aload 20
      // 417: aload 0
      // 418: ldc2_w 1861165213346137140
      // 41b: lload 5
      // 41d: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: fload 21
      // 424: lload 13
      // 426: bipush 3
      // 427: anewarray 4
      // 42a: dup_x2
      // 42b: dup_x2
      // 42c: pop
      // 42d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 430: bipush 2
      // 431: swap
      // 432: aastore
      // 433: dup_x1
      // 434: swap
      // 435: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 438: bipush 1
      // 439: swap
      // 43a: aastore
      // 43b: dup_x1
      // 43c: swap
      // 43d: bipush 0
      // 43e: swap
      // 43f: aastore
      // 440: ldc2_w 1856999297057933713
      // 443: lload 5
      // 445: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44a: lload 15
      // 44c: dup2_x1
      // 44d: pop2
      // 44e: fload 21
      // 450: bipush 3
      // 451: anewarray 4
      // 454: dup_x1
      // 455: swap
      // 456: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 459: bipush 2
      // 45a: swap
      // 45b: aastore
      // 45c: dup_x1
      // 45d: swap
      // 45e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 461: bipush 1
      // 462: swap
      // 463: aastore
      // 464: dup_x2
      // 465: dup_x2
      // 466: pop
      // 467: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 46a: bipush 0
      // 46b: swap
      // 46c: aastore
      // 46d: ldc2_w 1860639064811025432
      // 470: lload 5
      // 472: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 477: lload 2
      // 478: ldc2_w 1863982488407920686
      // 47b: lload 5
      // 47d: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: ldc2_w 1862752071918926102
      // 485: lload 5
      // 487: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48c: land
      // 48d: lconst_0
      // 48e: aload 19
      // 490: ifnonnull 510
      // 493: lload 5
      // 495: lconst_1
      // 496: lcmp
      // 497: ifle 510
      // 49a: lcmp
      // 49b: ifeq 4df
      // 49e: goto 4ac
      // 4a1: ldc2_w 1858944621539837569
      // 4a4: lload 5
      // 4a6: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ab: athrow
      // 4ac: aload 20
      // 4ae: aload 4
      // 4b0: ldc2_w 1863982488407920686
      // 4b3: lload 5
      // 4b5: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: ldc_w 0.5
      // 4bd: ldc2_w 1863636691136044850
      // 4c0: lload 5
      // 4c2: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c7: ldc2_w 1859028819074906036
      // 4ca: lload 5
      // 4cc: invokedynamic P (Ljava/lang/Object;FJJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: goto 4df
      // 4d4: ldc2_w 1858944621539837569
      // 4d7: lload 5
      // 4d9: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4de: athrow
      // 4df: lload 2
      // 4e0: ldc2_w 1857865912962128468
      // 4e3: lconst_1
      // 4e4: lload 5
      // 4e6: lcmp
      // 4e7: ifge 55c
      // 4ea: lload 5
      // 4ec: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: aload 19
      // 4f3: ifnonnull 552
      // 4f6: ldc2_w 1862752071918926102
      // 4f9: lload 5
      // 4fb: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 500: land
      // 501: lconst_0
      // 502: goto 510
      // 505: ldc2_w 1858944621539837569
      // 508: lload 5
      // 50a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50f: athrow
      // 510: lcmp
      // 511: ifeq 547
      // 514: aload 20
      // 516: aload 4
      // 518: ldc2_w 1857865912962128468
      // 51b: lload 5
      // 51d: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 522: ldc_w 0.5
      // 525: ldc2_w 1863636691136044850
      // 528: lload 5
      // 52a: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52f: ldc2_w 1863220724706241933
      // 532: lload 5
      // 534: invokedynamic P (Ljava/lang/Object;FJJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 539: goto 547
      // 53c: ldc2_w 1858944621539837569
      // 53f: lload 5
      // 541: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 546: athrow
      // 547: lload 2
      // 548: ldc2_w 1855952215136657192
      // 54b: lload 5
      // 54d: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 552: ldc2_w 1862752071918926102
      // 555: lload 5
      // 557: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55c: lconst_1
      // 55d: lload 5
      // 55f: lcmp
      // 560: ifgt 571
      // 563: aload 19
      // 565: ifnonnull 5cb
      // 568: land
      // 569: lload 5
      // 56b: lconst_1
      // 56c: lcmp
      // 56d: ifle 5ca
      // 570: lconst_0
      // 571: lcmp
      // 572: ifeq 5b4
      // 575: goto 583
      // 578: ldc2_w 1858944621539837569
      // 57b: lload 5
      // 57d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 582: athrow
      // 583: aload 20
      // 585: aload 4
      // 587: ldc2_w 1855952215136657192
      // 58a: lload 5
      // 58c: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 591: bipush 0
      // 592: ldc2_w 1868288614692186582
      // 595: lload 5
      // 597: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;IJJ)I bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59c: ldc2_w 1857727497939418486
      // 59f: lload 5
      // 5a1: invokedynamic P (Ljava/lang/Object;IJJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a6: goto 5b4
      // 5a9: ldc2_w 1858944621539837569
      // 5ac: lload 5
      // 5ae: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b3: athrow
      // 5b4: lload 2
      // 5b5: ldc2_w 1862613025224511455
      // 5b8: lload 5
      // 5ba: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bf: ldc2_w 1862752071918926102
      // 5c2: lload 5
      // 5c4: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c9: land
      // 5ca: lconst_0
      // 5cb: lcmp
      // 5cc: ldc2_w 3636505711468729185
      // 5cf: lload 5
      // 5d1: lcmp
      // 5d2: ifle 627
      // 5d5: dup
      // 5d6: aload 19
      // 5d8: ifnonnull 626
      // 5db: istore 23
      // 5dd: lload 5
      // 5df: lconst_0
      // 5e0: lcmp
      // 5e1: ifle 60a
      // 5e4: ifeq 608
      // 5e7: iload 23
      // 5e9: sipush 30198
      // 5ec: ldc2_w -8445239614902312744
      // 5ef: lload 5
      // 5f1: lcmp
      // 5f2: ifge 7bc
      // 5f5: ldc2_w 4657445493197211071
      // 5f8: lload 5
      // 5fa: lxor
      // 5fb: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 600: ixor
      // 601: istore 24
      // 603: aload 19
      // 605: ifnull 7a9
      // 608: iload 23
      // 60a: sipush 12294
      // 60d: ldc2_w 5564953280690634825
      // 610: lload 5
      // 612: lxor
      // 613: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 618: goto 626
      // 61b: ldc2_w 1858944621539837569
      // 61e: lload 5
      // 620: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 625: athrow
      // 626: ixor
      // 627: lconst_1
      // 628: lload 5
      // 62a: lcmp
      // 62b: ifge 7bd
      // 62e: istore 24
      // 630: aload 19
      // 632: ifnull 7a9
      // 635: aload 20
      // 637: aload 0
      // 638: ldc2_w 1862613025224511455
      // 63b: lload 5
      // 63d: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 642: aload 4
      // 644: ldc2_w 1862613025224511455
      // 647: lload 5
      // 649: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64e: fconst_1
      // 64f: ldc2_w 1863636691136044850
      // 652: lload 5
      // 654: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 659: lload 13
      // 65b: bipush 3
      // 65c: anewarray 4
      // 65f: dup_x2
      // 660: dup_x2
      // 661: pop
      // 662: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 665: bipush 2
      // 666: swap
      // 667: aastore
      // 668: dup_x1
      // 669: swap
      // 66a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 66d: bipush 1
      // 66e: swap
      // 66f: aastore
      // 670: dup_x1
      // 671: swap
      // 672: bipush 0
      // 673: swap
      // 674: aastore
      // 675: ldc2_w 1856999297057933713
      // 678: lload 5
      // 67a: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67f: ldc2_w 1856490392504415247
      // 682: lload 5
      // 684: invokedynamic P (Ljava/lang/Object;FJJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 689: goto 697
      // 68c: ldc2_w 1858944621539837569
      // 68f: lload 5
      // 691: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 696: athrow
      // 697: lload 2
      // 698: ldc2_w 1861860105649904770
      // 69b: lload 5
      // 69d: ldc2_w -4414469515183379200
      // 6a0: lcmp
      // 6a1: iflt 71d
      // 6a4: lload 5
      // 6a6: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ab: ldc2_w 1862752071918926102
      // 6ae: lload 5
      // 6b0: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b5: land
      // 6b6: aload 19
      // 6b8: ifnonnull 71c
      // 6bb: lconst_0
      // 6bc: lconst_1
      // 6bd: lload 5
      // 6bf: lcmp
      // 6c0: ifge 71b
      // 6c3: lcmp
      // 6c4: ifeq 706
      // 6c7: goto 6d5
      // 6ca: ldc2_w 1858944621539837569
      // 6cd: lload 5
      // 6cf: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d4: athrow
      // 6d5: aload 20
      // 6d7: aload 4
      // 6d9: ldc2_w 1861860105649904770
      // 6dc: lload 5
      // 6de: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e3: bipush 1
      // 6e4: ldc2_w 1856127099246359529
      // 6e7: lload 5
      // 6e9: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ee: ldc2_w 1856580744499268251
      // 6f1: lload 5
      // 6f3: invokedynamic P (Ljava/lang/Object;ZJJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f8: goto 706
      // 6fb: ldc2_w 1858944621539837569
      // 6fe: lload 5
      // 700: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 705: athrow
      // 706: lload 2
      // 707: ldc2_w 1860598702419043425
      // 70a: lload 5
      // 70c: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 711: ldc2_w 1862752071918926102
      // 714: lload 5
      // 716: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71b: land
      // 71c: lconst_0
      // 71d: lcmp
      // 71e: ifeq 7a8
      // 721: aload 20
      // 723: aload 4
      // 725: ldc2_w 1860598702419043425
      // 728: lload 5
      // 72a: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72f: bipush 0
      // 730: ldc2_w 1856389014786066000
      // 733: lload 5
      // 735: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73a: ldc2_w 1860430866639089187
      // 73d: lload 5
      // 73f: invokedynamic P (Ljava/lang/Object;ZJJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 744: aload 20
      // 746: aload 4
      // 748: ldc2_w 1860598702419043425
      // 74b: lload 5
      // 74d: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 752: ldc2_w 1867571219347566773
      // 755: lload 5
      // 757: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Qj; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75c: astore 22
      // 75e: aload 22
      // 760: aload 19
      // 762: ifnonnull 789
      // 765: instanceof a/yy
      // 768: ifeq 79d
      // 76b: goto 779
      // 76e: ldc2_w 1858944621539837569
      // 771: lload 5
      // 773: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 778: athrow
      // 779: aload 22
      // 77b: goto 789
      // 77e: ldc2_w 1858944621539837569
      // 781: lload 5
      // 783: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 788: athrow
      // 789: checkcast a/yy
      // 78c: astore 21
      // 78e: aload 21
      // 790: ldc2_w 1858470364718643787
      // 793: lload 5
      // 795: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79a: goto 79e
      // 79d: aconst_null
      // 79e: ldc2_w 1867274118788519652
      // 7a1: lload 5
      // 7a3: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a8: return
      // 7a9: iload 24
      // 7ab: iload 23
      // 7ad: ixor
      // 7ae: sipush 2055
      // 7b1: ldc2_w 6433155975330297921
      // 7b4: lload 5
      // 7b6: lxor
      // 7b7: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7bc: ixor
      // 7bd: tableswitch 39 0 5 -838 -1621 -1744 -294 -961 -392
      // 7e4: aconst_null
      // 7e5: athrow
      // try (71 -> 74): 75 java/lang/IllegalArgumentException
      // try (91 -> 100): 101 java/lang/IllegalArgumentException
      // try (179 -> 196): 197 java/lang/IllegalArgumentException
      // try (268 -> 283): 284 java/lang/IllegalArgumentException
      // try (361 -> 378): 379 java/lang/IllegalArgumentException
      // try (483 -> 491): 492 java/lang/IllegalArgumentException
      // try (571 -> 588): 589 java/lang/IllegalArgumentException
      // try (582 -> 605): 606 java/lang/IllegalArgumentException
      // try (610 -> 625): 626 java/lang/IllegalArgumentException
      // try (630 -> 644): 645 java/lang/IllegalArgumentException
      // try (653 -> 670): 671 java/lang/IllegalArgumentException
      // try (662 -> 687): 688 java/lang/IllegalArgumentException
      // try (727 -> 735): 736 java/lang/IllegalArgumentException
      // try (746 -> 788): 789 java/lang/IllegalArgumentException
      // try (793 -> 814): 815 java/lang/IllegalArgumentException
      // try (807 -> 831): 832 java/lang/IllegalArgumentException
      // try (868 -> 873): 874 java/lang/IllegalArgumentException
      // try (871 -> 879): 880 java/lang/IllegalArgumentException
   }

   private void f(Object[] param1) {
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
      // 004: checkcast a/MQ
      // 007: astore 3
      // 008: dup
      // 009: bipush 3
      // 00a: aaload
      // 00b: checkcast a/Po
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 1
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 4
      // 01a: dup
      // 01b: bipush 2
      // 01c: aaload
      // 01d: checkcast java/lang/Long
      // 020: invokevirtual java/lang/Long.longValue ()J
      // 023: lstore 6
      // 025: pop
      // 026: getstatic a/C0.b J
      // 029: lload 6
      // 02b: lxor
      // 02c: lstore 6
      // 02e: lload 6
      // 030: dup2
      // 031: ldc2_w 34898704376834
      // 034: lxor
      // 035: lstore 8
      // 037: dup2
      // 038: ldc2_w 81756365234002
      // 03b: lxor
      // 03c: lstore 10
      // 03e: pop2
      // 03f: ldc2_w 5849086579556137588
      // 042: lload 6
      // 044: invokedynamic x (JJ)Ljava/lang/String; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 0
      // 04a: getfield a/C0.C La/OB;
      // 04d: ldc2_w 5843694663727192498
      // 050: lload 6
      // 052: invokedynamic P (Ljava/lang/Object;JJ)La/EJ; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: astore 13
      // 059: astore 12
      // 05b: lload 4
      // 05d: getstatic a/C0.i J
      // 060: land
      // 061: lconst_0
      // 062: aload 12
      // 064: ifnonnull 1ee
      // 067: lcmp
      // 068: ifeq 1ba
      // 06b: goto 079
      // 06e: ldc2_w 5854410790507318898
      // 071: lload 6
      // 073: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 13
      // 07b: new a/G4
      // 07e: dup
      // 07f: aload 0
      // 080: ldc2_w 5845662967304190215
      // 083: lload 6
      // 085: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 3
      // 08b: ldc2_w 5845662967304190215
      // 08e: lload 6
      // 090: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: fconst_0
      // 096: ldc2_w 5850088376013297601
      // 099: lload 6
      // 09b: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: lload 8
      // 0a2: bipush 3
      // 0a3: anewarray 4
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 2
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b4: bipush 1
      // 0b5: swap
      // 0b6: aastore
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: bipush 0
      // 0ba: swap
      // 0bb: aastore
      // 0bc: ldc2_w 5851905266419728738
      // 0bf: lload 6
      // 0c1: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: f2d
      // 0c7: aload 0
      // 0c8: ldc2_w 5844427378187791098
      // 0cb: lload 6
      // 0cd: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: aload 3
      // 0d3: ldc2_w 5844427378187791098
      // 0d6: lload 6
      // 0d8: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: fconst_0
      // 0de: ldc2_w 5850088376013297601
      // 0e1: lload 6
      // 0e3: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: lload 8
      // 0ea: bipush 3
      // 0eb: anewarray 4
      // 0ee: dup_x2
      // 0ef: dup_x2
      // 0f0: pop
      // 0f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f4: bipush 2
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x1
      // 0f8: swap
      // 0f9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0fc: bipush 1
      // 0fd: swap
      // 0fe: aastore
      // 0ff: dup_x1
      // 100: swap
      // 101: bipush 0
      // 102: swap
      // 103: aastore
      // 104: ldc2_w 5851905266419728738
      // 107: lload 6
      // 109: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: f2d
      // 10f: aload 0
      // 110: ldc2_w 5848192562552631339
      // 113: lload 6
      // 115: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: aload 3
      // 11b: ldc2_w 5848192562552631339
      // 11e: lload 6
      // 120: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: fconst_0
      // 126: ldc2_w 5850088376013297601
      // 129: lload 6
      // 12b: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: lload 8
      // 132: bipush 3
      // 133: anewarray 4
      // 136: dup_x2
      // 137: dup_x2
      // 138: pop
      // 139: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13c: bipush 2
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x1
      // 140: swap
      // 141: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 144: bipush 1
      // 145: swap
      // 146: aastore
      // 147: dup_x1
      // 148: swap
      // 149: bipush 0
      // 14a: swap
      // 14b: aastore
      // 14c: ldc2_w 5851905266419728738
      // 14f: lload 6
      // 151: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: f2d
      // 157: aload 0
      // 158: ldc2_w 5851975756147367068
      // 15b: lload 6
      // 15d: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: aload 3
      // 163: ldc2_w 5851975756147367068
      // 166: lload 6
      // 168: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: fconst_0
      // 16e: ldc2_w 5850088376013297601
      // 171: lload 6
      // 173: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: lload 8
      // 17a: bipush 3
      // 17b: anewarray 4
      // 17e: dup_x2
      // 17f: dup_x2
      // 180: pop
      // 181: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 184: bipush 2
      // 185: swap
      // 186: aastore
      // 187: dup_x1
      // 188: swap
      // 189: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18c: bipush 1
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 0
      // 192: swap
      // 193: aastore
      // 194: ldc2_w 5851905266419728738
      // 197: lload 6
      // 199: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: f2d
      // 19f: invokespecial a/G4.<init> (DDDD)V
      // 1a2: ldc2_w 5851724122532298073
      // 1a5: lload 6
      // 1a7: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: goto 1ba
      // 1af: ldc2_w 5854410790507318898
      // 1b2: lload 6
      // 1b4: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: athrow
      // 1ba: lload 4
      // 1bc: ldc2_w 5853643184106574417
      // 1bf: lload 6
      // 1c1: ldc2_w 6352185782574332454
      // 1c4: lcmp
      // 1c5: ifgt 23c
      // 1c8: lload 6
      // 1ca: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: ldc2_w 5848650839878529509
      // 1d2: lload 6
      // 1d4: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: aload 12
      // 1db: ifnonnull 23c
      // 1de: land
      // 1df: lconst_0
      // 1e0: goto 1ee
      // 1e3: ldc2_w 5854410790507318898
      // 1e6: lload 6
      // 1e8: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: lcmp
      // 1ef: ifeq 224
      // 1f2: aload 13
      // 1f4: aload 3
      // 1f5: ldc2_w 5853643184106574417
      // 1f8: lload 6
      // 1fa: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: ldc_w NaN
      // 202: ldc2_w 5850088376013297601
      // 205: lload 6
      // 207: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ldc2_w 5854254020729915874
      // 20f: lload 6
      // 211: invokedynamic P (Ljava/lang/Object;FJJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: goto 224
      // 219: ldc2_w 5854410790507318898
      // 21c: lload 6
      // 21e: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: lload 4
      // 226: ldc2_w 5847199690714970229
      // 229: lload 6
      // 22b: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ldc2_w 5848650839878529509
      // 233: lload 6
      // 235: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: land
      // 23b: lconst_0
      // 23c: lcmp
      // 23d: ifeq 270
      // 240: aload 13
      // 242: aload 3
      // 243: ldc2_w 5847199690714970229
      // 246: lload 6
      // 248: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: fconst_0
      // 24e: ldc2_w 5850088376013297601
      // 251: lload 6
      // 253: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ldc2_w 5850812345317613155
      // 25b: lload 6
      // 25d: invokedynamic P (Ljava/lang/Object;FJJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: goto 270
      // 265: ldc2_w 5854410790507318898
      // 268: lload 6
      // 26a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: athrow
      // 270: aload 3
      // 271: ldc2_w 5850689487195278318
      // 274: lload 6
      // 276: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: ldc2_w 5845222817184436223
      // 27e: lload 6
      // 280: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/d; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: astore 14
      // 287: lload 4
      // 289: ldc2_w 5850689487195278318
      // 28c: lload 6
      // 28e: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: ldc2_w 5848650839878529509
      // 296: lload 6
      // 298: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: land
      // 29e: lconst_0
      // 29f: lcmp
      // 2a0: aload 12
      // 2a2: ifnonnull 399
      // 2a5: ifne 37d
      // 2a8: goto 2b6
      // 2ab: ldc2_w 5854410790507318898
      // 2ae: lload 6
      // 2b0: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: athrow
      // 2b6: lload 4
      // 2b8: getstatic a/C0.i J
      // 2bb: land
      // 2bc: lconst_0
      // 2bd: lcmp
      // 2be: dup
      // 2bf: istore 17
      // 2c1: aload 12
      // 2c3: ifnonnull 315
      // 2c6: ifeq 2f6
      // 2c9: goto 2d7
      // 2cc: ldc2_w 5854410790507318898
      // 2cf: lload 6
      // 2d1: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: athrow
      // 2d7: iload 17
      // 2d9: sipush 8031
      // 2dc: ldc2_w 3340818587977754593
      // 2df: lload 6
      // 2e1: lxor
      // 2e2: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: lconst_0
      // 2e8: lload 6
      // 2ea: lcmp
      // 2eb: ifgt 306
      // 2ee: ixor
      // 2ef: istore 18
      // 2f1: aload 12
      // 2f3: ifnull 7d6
      // 2f6: iload 17
      // 2f8: sipush 12372
      // 2fb: ldc2_w 1739887381146667245
      // 2fe: lload 6
      // 300: lxor
      // 301: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: ixor
      // 307: goto 315
      // 30a: ldc2_w 5854410790507318898
      // 30d: lload 6
      // 30f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: athrow
      // 315: istore 18
      // 317: ldc2_w 6667492870422349491
      // 31a: lload 6
      // 31c: lcmp
      // 31d: iflt 325
      // 320: aload 12
      // 322: ifnull 7d6
      // 325: aload 14
      // 327: aload 12
      // 329: ifnonnull 354
      // 32c: lconst_0
      // 32d: lload 6
      // 32f: lcmp
      // 330: ifge 354
      // 333: goto 341
      // 336: ldc2_w 5854410790507318898
      // 339: lload 6
      // 33b: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 340: athrow
      // 341: ifnull 4ba
      // 344: goto 352
      // 347: ldc2_w 5854410790507318898
      // 34a: lload 6
      // 34c: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: athrow
      // 352: aload 14
      // 354: ldc2_w 5847566623049392352
      // 357: lload 6
      // 359: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: ldc2_w 4815186864278742557
      // 361: lload 6
      // 363: lcmp
      // 364: iflt 4ed
      // 367: aload 12
      // 369: ifnonnull 4ed
      // 36c: ifeq 4ba
      // 36f: goto 37d
      // 372: ldc2_w 5854410790507318898
      // 375: lload 6
      // 377: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: athrow
      // 37d: aload 0
      // 37e: getfield a/C0.C La/OB;
      // 381: ldc2_w 5846976875890909803
      // 384: lload 6
      // 386: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: goto 399
      // 38e: ldc2_w 5854410790507318898
      // 391: lload 6
      // 393: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 398: athrow
      // 399: dup
      // 39a: istore 17
      // 39c: aload 12
      // 39e: ifnonnull 3f0
      // 3a1: ifeq 3d1
      // 3a4: goto 3b2
      // 3a7: ldc2_w 5854410790507318898
      // 3aa: lload 6
      // 3ac: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: athrow
      // 3b2: iload 17
      // 3b4: sipush 12700
      // 3b7: lconst_1
      // 3b8: lload 6
      // 3ba: lcmp
      // 3bb: ifgt 3e1
      // 3be: ldc2_w 8784353071528904993
      // 3c1: lload 6
      // 3c3: lxor
      // 3c4: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: ixor
      // 3ca: istore 18
      // 3cc: aload 12
      // 3ce: ifnull 7d6
      // 3d1: iload 17
      // 3d3: sipush 5661
      // 3d6: ldc2_w 7356169215391346338
      // 3d9: lload 6
      // 3db: lxor
      // 3dc: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: ixor
      // 3e2: goto 3f0
      // 3e5: ldc2_w 5854410790507318898
      // 3e8: lload 6
      // 3ea: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: athrow
      // 3f0: istore 18
      // 3f2: aload 12
      // 3f4: ifnull 7d6
      // 3f7: ldc2_w 5842155771210244660
      // 3fa: lload 6
      // 3fc: invokedynamic O (JJ)La/dm; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: goto 419
      // 404: ldc2_w 5854410790507318898
      // 407: lload 6
      // 409: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40e: athrow
      // 40f: ldc2_w 5843570677967551950
      // 412: lload 6
      // 414: invokedynamic O (JJ)La/dm; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 419: astore 15
      // 41b: aload 0
      // 41c: getfield a/C0.C La/OB;
      // 41f: ldc2_w 5851115577940571572
      // 422: lload 6
      // 424: invokedynamic P (Ljava/lang/Object;JJ)La/Pk; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 429: aload 14
      // 42b: aload 12
      // 42d: ifnonnull 443
      // 430: ifnull 463
      // 433: goto 441
      // 436: ldc2_w 5854410790507318898
      // 439: lload 6
      // 43b: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: athrow
      // 441: aload 14
      // 443: aload 12
      // 445: ifnonnull 475
      // 448: ldc2_w 5844971358313159280
      // 44b: lload 6
      // 44d: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: ifne 473
      // 455: goto 463
      // 458: ldc2_w 5854410790507318898
      // 45b: lload 6
      // 45d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: athrow
      // 463: aload 15
      // 465: goto 4b0
      // 468: ldc2_w 5854410790507318898
      // 46b: lload 6
      // 46d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 472: athrow
      // 473: aload 14
      // 475: ldc2_w 5847566623049392352
      // 478: lload 6
      // 47a: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: ifeq 4a6
      // 482: aload 13
      // 484: ldc2_w 5849799518568192256
      // 487: lload 6
      // 489: invokedynamic P (Ljava/lang/Object;JJ)La/G4; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48e: ldc2_w 5853916719582008150
      // 491: lload 6
      // 493: invokedynamic x (Ljava/lang/Object;JJ)La/dm; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 498: goto 4b0
      // 49b: ldc2_w 5854410790507318898
      // 49e: lload 6
      // 4a0: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a5: athrow
      // 4a6: ldc2_w 5842155771210244660
      // 4a9: lload 6
      // 4ab: invokedynamic O (JJ)La/dm; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b0: ldc2_w 5849752312537437877
      // 4b3: lload 6
      // 4b5: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: lload 4
      // 4bc: ldc2_w 5853009544990905022
      // 4bf: lload 6
      // 4c1: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c6: ldc2_w 5848650839878529509
      // 4c9: lload 6
      // 4cb: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d0: land
      // 4d1: lconst_0
      // 4d2: aload 12
      // 4d4: ifnonnull 542
      // 4d7: lcmp
      // 4d8: lconst_0
      // 4d9: lload 6
      // 4db: lcmp
      // 4dc: ifgt 543
      // 4df: goto 4ed
      // 4e2: ldc2_w 5854410790507318898
      // 4e5: lload 6
      // 4e7: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ec: athrow
      // 4ed: ifeq 51f
      // 4f0: aload 13
      // 4f2: aload 3
      // 4f3: ldc2_w 5853009544990905022
      // 4f6: lload 6
      // 4f8: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fd: ldc2_w 5850769381169645901
      // 500: lload 6
      // 502: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CJr; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 507: ldc2_w 5854572763643977167
      // 50a: lload 6
      // 50c: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 511: goto 51f
      // 514: ldc2_w 5854410790507318898
      // 517: lload 6
      // 519: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: athrow
      // 51f: lload 4
      // 521: getstatic a/C0.X J
      // 524: ldc2_w 9141372213455547406
      // 527: lload 6
      // 529: lcmp
      // 52a: iflt 614
      // 52d: aload 12
      // 52f: ifnonnull 614
      // 532: land
      // 533: lconst_0
      // 534: goto 542
      // 537: ldc2_w 5854410790507318898
      // 53a: lload 6
      // 53c: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 541: athrow
      // 542: lcmp
      // 543: ifeq 60d
      // 546: aload 3
      // 547: ldc2_w 5854037273364198300
      // 54a: lload 6
      // 54c: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 551: ldc2_w 5852751641617428587
      // 554: lload 6
      // 556: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55b: astore 15
      // 55d: aload 3
      // 55e: ldc2_w 5854348978024919196
      // 561: lload 6
      // 563: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 568: ldc2_w 5852751641617428587
      // 56b: lload 6
      // 56d: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 572: astore 16
      // 574: aload 13
      // 576: aload 15
      // 578: lload 6
      // 57a: lconst_1
      // 57b: lcmp
      // 57c: iflt 597
      // 57f: aload 12
      // 581: ifnonnull 597
      // 584: ifnull 5cd
      // 587: goto 595
      // 58a: ldc2_w 5854410790507318898
      // 58d: lload 6
      // 58f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 594: athrow
      // 595: aload 16
      // 597: ifnull 5cd
      // 59a: aload 2
      // 59b: aload 15
      // 59d: aload 16
      // 59f: aload 3
      // 5a0: ldc2_w 5841810313331179909
      // 5a3: lload 6
      // 5a5: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5aa: fconst_0
      // 5ab: ldc2_w 5850088376013297601
      // 5ae: lload 6
      // 5b0: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b5: ldc2_w 5850890311961681434
      // 5b8: lload 6
      // 5ba: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FJJ)La/Is; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bf: goto 603
      // 5c2: ldc2_w 5854410790507318898
      // 5c5: lload 6
      // 5c7: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cc: athrow
      // 5cd: aload 0
      // 5ce: ldc2_w 5854037273364198300
      // 5d1: lload 6
      // 5d3: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d8: lload 10
      // 5da: aload 15
      // 5dc: aload 2
      // 5dd: bipush 4
      // 5de: anewarray 4
      // 5e1: dup_x1
      // 5e2: swap
      // 5e3: bipush 3
      // 5e4: swap
      // 5e5: aastore
      // 5e6: dup_x1
      // 5e7: swap
      // 5e8: bipush 2
      // 5e9: swap
      // 5ea: aastore
      // 5eb: dup_x2
      // 5ec: dup_x2
      // 5ed: pop
      // 5ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f1: bipush 1
      // 5f2: swap
      // 5f3: aastore
      // 5f4: dup_x1
      // 5f5: swap
      // 5f6: bipush 0
      // 5f7: swap
      // 5f8: aastore
      // 5f9: ldc2_w 5847786467127142619
      // 5fc: lload 6
      // 5fe: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 603: ldc2_w 5845895577955279333
      // 606: lload 6
      // 608: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60d: lload 4
      // 60f: getstatic a/C0.q J
      // 612: land
      // 613: lconst_0
      // 614: aload 12
      // 616: ifnonnull 6de
      // 619: lcmp
      // 61a: ifeq 6d7
      // 61d: goto 62b
      // 620: ldc2_w 5854410790507318898
      // 623: lload 6
      // 625: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62a: athrow
      // 62b: aload 13
      // 62d: aload 0
      // 62e: ldc2_w 5850215573020327004
      // 631: lload 6
      // 633: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 638: aload 3
      // 639: ldc2_w 5850215573020327004
      // 63c: lload 6
      // 63e: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 643: ldc2_w 5852751641617428587
      // 646: lload 6
      // 648: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64d: lload 10
      // 64f: dup2_x1
      // 650: pop2
      // 651: aload 2
      // 652: bipush 4
      // 653: anewarray 4
      // 656: dup_x1
      // 657: swap
      // 658: bipush 3
      // 659: swap
      // 65a: aastore
      // 65b: dup_x1
      // 65c: swap
      // 65d: bipush 2
      // 65e: swap
      // 65f: aastore
      // 660: dup_x2
      // 661: dup_x2
      // 662: pop
      // 663: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 666: bipush 1
      // 667: swap
      // 668: aastore
      // 669: dup_x1
      // 66a: swap
      // 66b: bipush 0
      // 66c: swap
      // 66d: aastore
      // 66e: ldc2_w 5847786467127142619
      // 671: lload 6
      // 673: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 678: aload 0
      // 679: ldc2_w 5846634766740706507
      // 67c: lload 6
      // 67e: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 683: aload 3
      // 684: ldc2_w 5846634766740706507
      // 687: lload 6
      // 689: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68e: fconst_0
      // 68f: ldc2_w 5850088376013297601
      // 692: lload 6
      // 694: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 699: lload 8
      // 69b: bipush 3
      // 69c: anewarray 4
      // 69f: dup_x2
      // 6a0: dup_x2
      // 6a1: pop
      // 6a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6a5: bipush 2
      // 6a6: swap
      // 6a7: aastore
      // 6a8: dup_x1
      // 6a9: swap
      // 6aa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6ad: bipush 1
      // 6ae: swap
      // 6af: aastore
      // 6b0: dup_x1
      // 6b1: swap
      // 6b2: bipush 0
      // 6b3: swap
      // 6b4: aastore
      // 6b5: ldc2_w 5851905266419728738
      // 6b8: lload 6
      // 6ba: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bf: ldc2_w 5849948940071561797
      // 6c2: lload 6
      // 6c4: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c9: goto 6d7
      // 6cc: ldc2_w 5854410790507318898
      // 6cf: lload 6
      // 6d1: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d6: athrow
      // 6d7: lload 4
      // 6d9: getstatic a/C0.a J
      // 6dc: land
      // 6dd: lconst_0
      // 6de: lcmp
      // 6df: lload 6
      // 6e1: lconst_0
      // 6e2: lcmp
      // 6e3: ifle 736
      // 6e6: dup
      // 6e7: aload 12
      // 6e9: ifnonnull 735
      // 6ec: istore 17
      // 6ee: lconst_1
      // 6ef: lload 6
      // 6f1: lcmp
      // 6f2: ifge 719
      // 6f5: ifeq 717
      // 6f8: iload 17
      // 6fa: sipush 20142
      // 6fd: ldc2_w 869754997677946392
      // 700: lload 6
      // 702: lconst_1
      // 703: lload 6
      // 705: lcmp
      // 706: ifgt 7e3
      // 709: lxor
      // 70a: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70f: ixor
      // 710: istore 18
      // 712: aload 12
      // 714: ifnull 7d6
      // 717: iload 17
      // 719: sipush 25015
      // 71c: ldc2_w 7989681167873497356
      // 71f: lload 6
      // 721: lxor
      // 722: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 727: goto 735
      // 72a: ldc2_w 5854410790507318898
      // 72d: lload 6
      // 72f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 734: athrow
      // 735: ixor
      // 736: lload 6
      // 738: lconst_0
      // 739: lcmp
      // 73a: iflt 7ea
      // 73d: istore 18
      // 73f: aload 12
      // 741: ifnull 7d6
      // 744: aload 13
      // 746: aload 0
      // 747: ldc2_w 5847053318552896279
      // 74a: lload 6
      // 74c: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 751: aload 3
      // 752: ldc2_w 5847053318552896279
      // 755: lload 6
      // 757: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75c: ldc2_w 5852751641617428587
      // 75f: lload 6
      // 761: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 766: lload 10
      // 768: dup2_x1
      // 769: pop2
      // 76a: aload 2
      // 76b: bipush 4
      // 76c: anewarray 4
      // 76f: dup_x1
      // 770: swap
      // 771: bipush 3
      // 772: swap
      // 773: aastore
      // 774: dup_x1
      // 775: swap
      // 776: bipush 2
      // 777: swap
      // 778: aastore
      // 779: dup_x2
      // 77a: dup_x2
      // 77b: pop
      // 77c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 77f: bipush 1
      // 780: swap
      // 781: aastore
      // 782: dup_x1
      // 783: swap
      // 784: bipush 0
      // 785: swap
      // 786: aastore
      // 787: ldc2_w 5847786467127142619
      // 78a: lload 6
      // 78c: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 791: aload 3
      // 792: ldc2_w 5849505045784565766
      // 795: lload 6
      // 797: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79c: fconst_0
      // 79d: ldc2_w 5850088376013297601
      // 7a0: lload 6
      // 7a2: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a7: aload 3
      // 7a8: ldc2_w 5846324014176573106
      // 7ab: lload 6
      // 7ad: invokedynamic O (JJ)La/Ko; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b2: fconst_0
      // 7b3: ldc2_w 5850088376013297601
      // 7b6: lload 6
      // 7b8: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7bd: ldc2_w 5848743666095901943
      // 7c0: lload 6
      // 7c2: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c7: goto 7d5
      // 7ca: ldc2_w 5854410790507318898
      // 7cd: lload 6
      // 7cf: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d4: athrow
      // 7d5: return
      // 7d6: iload 18
      // 7d8: iload 17
      // 7da: ixor
      // 7db: sipush 5661
      // 7de: ldc2_w 7356169215391346338
      // 7e1: lload 6
      // 7e3: lxor
      // 7e4: invokedynamic d (IJ)I bsm=a/C0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e9: ixor
      // 7ea: tableswitch 38 0 5 -987 -166 -1011 -816 -1221 -21
      // 810: aconst_null
      // 811: athrow
      // try (48 -> 56): 57 java/lang/IllegalArgumentException
      // try (54 -> 216): 217 java/lang/IllegalArgumentException
      // try (221 -> 236): 237 java/lang/IllegalArgumentException
      // try (241 -> 255): 256 java/lang/IllegalArgumentException
      // try (269 -> 283): 284 java/lang/IllegalArgumentException
      // try (296 -> 309): 310 java/lang/IllegalArgumentException
      // try (321 -> 324): 325 java/lang/IllegalArgumentException
      // try (341 -> 350): 351 java/lang/IllegalArgumentException
      // try (360 -> 365): 370 java/lang/IllegalArgumentException
      // try (362 -> 375): 376 java/lang/IllegalArgumentException
      // try (381 -> 391): 392 java/lang/IllegalArgumentException
      // try (390 -> 401): 402 java/lang/IllegalArgumentException
      // try (408 -> 411): 412 java/lang/IllegalArgumentException
      // try (428 -> 437): 438 java/lang/IllegalArgumentException
      // try (443 -> 449): 449 java/lang/IllegalArgumentException
      // try (457 -> 466): 467 java/lang/IllegalArgumentException
      // try (472 -> 478): 479 java/lang/IllegalArgumentException
      // try (474 -> 485): 485 java/lang/IllegalArgumentException
      // try (490 -> 502): 502 java/lang/IllegalArgumentException
      // try (512 -> 528): 529 java/lang/IllegalArgumentException
      // try (533 -> 545): 546 java/lang/IllegalArgumentException
      // try (550 -> 560): 561 java/lang/IllegalArgumentException
      // try (583 -> 592): 593 java/lang/IllegalArgumentException
      // try (598 -> 614): 614 java/lang/IllegalArgumentException
      // try (659 -> 663): 664 java/lang/IllegalArgumentException
      // try (661 -> 750): 751 java/lang/IllegalArgumentException
      // try (785 -> 793): 794 java/lang/IllegalArgumentException
      // try (804 -> 868): 869 java/lang/IllegalArgumentException
   }

   private static CNC j(Object[] var0) {
      long var1 = (Long)var0[0];
      MQ var3 = (MQ)var0[1];
      var1 = b ^ var1;
      String var10000 = b<"x">(-1891998566913995034L, var1);
      CNC var8 = b<"P">(var3, (Ko)var0[2], -1896105058230384413L, var1);
      String var7 = var10000;

      label50: {
         label49: {
            try {
               var17 = var8;
               if (var7 != null) {
                  break label50;
               }

               if (var8 == null) {
                  break label49;
               }
            } catch (IllegalArgumentException var15) {
               throw b<"x">(var15, -1896737228145640736L, var1);
            }

            var17 = var8;
            break label50;
         }

         var17 = b<"O">(-1898212123003381407L, var1);
      }

      CNC var9 = var17;
      float var10 = b<"P">(var3, (Ko)var0[4], Float.POSITIVE_INFINITY, -1892122687676636333L, var1);
      float var11 = b<"P">(var3, (Ko)var0[3], 0.0F, -1892122687676636333L, var1);

      label40: {
         try {
            if (var10 == Float.POSITIVE_INFINITY) {
               var18 = var9;
               break label40;
            }
         } catch (IllegalArgumentException var14) {
            throw b<"x">(var14, -1896737228145640736L, var1);
         }

         var18 = b<"P">(var9, var10, -1895415141343277472L, var1);
      }

      CNC var12 = var18;

      try {
         if (var11 == 0.0F) {
            return var12;
         }
      } catch (IllegalArgumentException var13) {
         throw b<"x">(var13, -1896737228145640736L, var1);
      }

      return b<"P">(var12, var11, -1896471968787874739L, var1);
   }

   static {
      long var16 = b ^ 133951987942360L;
      a();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[13];
      int var8 = 0;
      String var9 = "âµe\u009eJÓ§Ë,d+¨^Ø\u001díC´ \u009fc\u0010\u0002\u0015ws\u0080\u001cN-í\u0084O\u00984ì\u009fôü\u0011\u0081×ø\u0010SÞ\u0083ôß\u0096m\u00ad\u007f-sW\u0010L\u001fY¸´ÐTq©ªÝäRYæ2\n\u0088\u001c\u0098üÓ\u009aá¾\u000f)FcÒZ";
      int var10 = "âµe\u009eJÓ§Ë,d+¨^Ø\u001díC´ \u009fc\u0010\u0002\u0015ws\u0080\u001cN-í\u0084O\u00984ì\u009fôü\u0011\u0081×ø\u0010SÞ\u0083ôß\u0096m\u00ad\u007f-sW\u0010L\u001fY¸´ÐTq©ªÝäRYæ2\n\u0088\u001c\u0098üÓ\u009aá¾\u000f)FcÒZ"
         .length();
      byte var7 = 0;

      label33:
      while (true) {
         int var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var19 = var11;
         var10001 = var8++;
         long var24 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var13 = var24;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var31 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var7 >= var10) {
                     e = var11;
                     g = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -5725755425525219849L;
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
                     long var27 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var23 = -1;
                     n = var27;
                     L = b<"P">(b<"O">(7839142584608725984L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7853418195321137354L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7840484538313948922L, var16), 7838768600067722247L, var16);
                     h = b<"P">(b<"O">(7837573901704769752L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7839566275974848270L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7836704799489513839L, var16), 7838768600067722247L, var16);
                     Z = b<"P">(b<"O">(7853775569408477774L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7840118718496060527L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7844428206334551095L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7842051899276082366L, var16), 7838768600067722247L, var16);
                     i = b<"P">(b<"O">(7853579621846500581L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7852555697320974104L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7839225812174622153L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7841917594044375422L, var16), 7838768600067722247L, var16);
                     q = b<"P">(b<"O">(7841424873484157374L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7836572481471998249L, var16), 7838768600067722247L, var16);
                     a = b<"P">(b<"O">(7838122018966306549L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7840748988765709796L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7836301586219314000L, var16), 7838768600067722247L, var16);
                     N = b<"P">(b<"O">(7845206312152387198L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7841424873484157374L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7840259583871322810L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7844321748309937534L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7838122018966306549L, var16), 7838768600067722247L, var16);
                     X = b<"P">(b<"O">(7845206312152387198L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7844321748309937534L, var16), 7838768600067722247L, var16)
                        | b<"P">(b<"O">(7849833482509073511L, var16), 7838768600067722247L, var16);
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var7 < var10) {
                     continue label33;
                  }

                  var9 = "4E-½jLèå$&Õ3\u008bP!¡";
                  var10 = "4E-½jLèå$&Õ3\u008bP!¡".length();
                  var7 = 0;
            }

            byte var22 = var7;
            var7 += 8;
            var12 = var9.substring(var22, var7).getBytes("ISO-8859-1");
            var19 = var11;
            var10001 = var8++;
            var24 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27065;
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
      Object[] var9 = (Object[])l.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            l.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/C0", var15);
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
         throw new RuntimeException("a/C0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      }

      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 60;
         case 1 -> 50;
         case 2 -> 48;
         case 3 -> 46;
         case 4 -> 13;
         case 5 -> 12;
         case 6 -> 31;
         case 7 -> 34;
         case 8 -> 49;
         case 9 -> 52;
         case 10 -> 3;
         case 11 -> 43;
         case 12 -> 59;
         case 13 -> 61;
         case 14 -> 58;
         case 15 -> 32;
         case 16 -> 27;
         case 17 -> 10;
         case 18 -> 22;
         case 19 -> 42;
         case 20 -> 41;
         case 21 -> 57;
         case 22 -> 19;
         case 23 -> 62;
         case 24 -> 18;
         case 25 -> 39;
         case 26 -> 21;
         case 27 -> 53;
         case 28 -> 17;
         case 29 -> 40;
         case 30 -> 7;
         case 31 -> 15;
         case 32 -> 51;
         case 33 -> 2;
         case 34 -> 28;
         case 35 -> 33;
         case 36 -> 56;
         case 37 -> 24;
         case 38 -> 11;
         case 39 -> 5;
         case 40 -> 55;
         case 41 -> 25;
         case 42 -> 6;
         case 43 -> 36;
         case 44 -> 54;
         case 45 -> 44;
         case 46 -> 0;
         case 47 -> 16;
         case 48 -> 63;
         case 49 -> 9;
         case 50 -> 8;
         case 51 -> 38;
         case 52 -> 20;
         case 53 -> 47;
         case 54 -> 45;
         case 55 -> 26;
         case 56 -> 37;
         case 57 -> 30;
         case 58 -> 23;
         case 59 -> 35;
         case 60 -> 4;
         case 61 -> 14;
         case 62 -> 1;
         default -> 29;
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

      u[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      r[0] = " !AA";
      r[1] = "|$3z3+w+\"5T+z \"zq\u0006d\"0vx)b\u0000=xx7b,*u";
      r[2] = "\u000bU]n";
      r[3] = "\nD\u0013\u0019\u001at\u007fd\u0018\u0016\u000b;\u001ej\u0013\u001d\u000faj";
      r[4] = void.class;
      u[4] = "java/lang/Void";
      r[5] = "\r#\u0015\u007f";
      r[6] = "YtWc\u000bN,T\\l\u001a\u0001MZWg\u001e[9";
      r[7] = "\u0016x\u001b\u0004";
      r[8] = "(\u0019\u0007\u0006\u001ef#\u0016\u0016Ic~0\u0011\u001f\u0000";
      r[9] = "O19\t";
      r[10] = "x8C\u0004C\u0017\r\u0018H\u000bRXl\u0016C\u0000V\u0002\u0018";
      r[11] = "\u000b;{rj\u0000~\u001bp}{O\u001f\u0015{v\u007f\u0015k";
      r[12] = ",s\u0011\u000b";
      r[13] = "\u0002MV";
      r[14] = boolean.class;
      u[14] = "java/lang/Boolean";
      r[15] = "<\u001d\u0007h\u0000\u0005I=\fg\u0011J(3\u0007l\u0015\u0010\\";
      r[16] = "%rB\u0016";
      r[17] = "<Y\u001fh";
      r[18] = "Y\u0016 ";
      r[19] = "`_8\u0002";
      r[20] = "#$OnM[V\u0004Da\\\u00147\nOjXNC";
      r[21] = "EQQ\u0018";
      r[22] = "{A\u001e:";
      r[23] = "J=\u007f\u0011\u0019\u000e?\u001dt\u001e\bA^\u0013\u007f\u0015\f\u001b*";
      r[24] = int.class;
      u[24] = "java/lang/Integer";
      r[25] = long.class;
      u[25] = "java/lang/Long";
      r[26] = "z`~Z";
      r[27] = float.class;
      u[27] = "java/lang/Float";
      r[28] = "\u0000K\u0000=~&uk\u000b2oi\u0014e\u00009k3`";
      r[29] = "=XpKU\u001eHx{DDQ)vpO@\u000b]";
      r[30] = ">\u001bN8A\u0010K;E7P_*5N<T\u0005^";
      r[31] = "3hDe\u0005#FHOj\u0014l'FDa\u00106S";
      r[32] = "\u001dvIF<\nhVBI-E\tXIB)\u001f}";
      r[33] = "\n)R\n";
      r[34] = "QJ\u001c/";
      r[35] = "a\u0017k&\u0019\u000f\u00147`)\b@u9k\"\f\u001a\u0001";
      r[36] = "\u0003{/\u0007.Ev[$\b?\n\u0017U/\u0003;Pc";
      r[37] = ";3\u001a\bq\u0007N\u0013\u0011\u0007`H/\u001d\u001a\fd\u0012[";
      r[38] = "&\u000f\u0002|\u000f\u0012S/\ts\u001e]2!\u0002x\u001a\u0007F";
      r[39] = "3\\\u001ans&F|\u0011abi'r\u001ajf3S";
      r[40] = "\u000e=@f";
      r[41] = "\u00046r_4\u000bq\u0016yP%D\u0010\u0018r[!\u001ed";
      r[42] = "\u0004\u000eWtEYq.\\{T\u0016\u0010 WpPLd";
      r[43] = "j]m1l^\u001f}f>}\u0011~sm5yK\n";
      r[44] = "\u0006\u000e6\u0001l\u0002s.=\u000e}M\u0012 6\u0005y\u0017f";
      r[45] = "dP.\u0002";
      r[46] = "\b\u0004,m";
      r[47] = "WE n";
      r[48] = "\u001f\u0017\tJDpj7\u0002EU?\u000b9\tNQe\u007f";
      r[49] = "j\"v\u0003";
      r[50] = "\u0013pX";
      r[51] = "Yfgv2";
      r[52] = "Y\foh";
      r[53] = "\u0012U38";
      r[54] = ":}MW>\u001aO]FX/U.SMS+\u000fZ";
      r[55] = "\n;\u0010Ccg\u007f\u001b\u001bLr(\u001e\u0015\u0010Gvrj";
      r[56] = "@\u001674\bA56<;\u0019\u000eH./<\u0010G ";
      r[57] = "\u007f\u0014mdr\u000f\n4fkc@k:m`g\u001a\u001f";
      r[58] = "R\u001f<L\u007fM'?7Cn\u0002F1<HjX2";
      r[59] = "j\u0015yB0}\u001f5rM!2~;yF%h\n";
      r[60] = ".l\\\u0012\u001e*[LW\u001d\u000fe:B\\\u0016\u000b?N";
      r[61] = ":`8@E!O@3OTn.N8DP4Z";
      r[62] = "7Q(\u0004\u000bDBq#\u000b\u001a\u000b#\u007f(\u0000\u001eQW";
      r[63] = "Gjt\u0004%F2J\u007f\u000b4\tSDt\u00000S'";
      r[64] = "\n\tGF$\u0016\u007f)LI5Y\u001e'GB1\u0003j";
      r[65] = "xH9#Y\u000f\rh2,H@lf9'L\u001a\u0018";
      r[66] = "{KG[";
      r[67] = "P#eq";
      r[68] = "\tWo\u0015\u0014s|wd\u001a\u0005<\u001dyo\u0011\u0001fi";
      r[69] = "|yY\u0007hm\tYR\by\"hWY\u0003}x\u001c";
      r[70] = ")pIV\u0012V7xS\u0019pJ0e";
      r[71] = "]\u0004\u0000Lz\u0015($\u000bCkZI*\u0000Ho\u0000=";
      r[72] = "$:=\u0013";
      r[73] = "\u0002f>\u001cO$wF5\u0013^k\u0016H>\u0018Z1b";
      r[74] = "h]\u0013k}s\u001d}\u0018dl<|s\u0013ohf\b";
      r[75] = "3\u0003l?DyF#g0U6'-l;QlS";
      r[76] = "_eC=S5*EH2BzKKC9F ?";
      r[77] = ":,\u0019|\u0014";
      r[78] = "\u00053j\u001c(";
      r[79] = "W\nyh\"\u0007\"*rg3HC$yl7\u00127";
      r[80] = "v\tky#L\u0003)`v2\u0003b'k}6Y\u0016";
      r[81] = "bHON";
      r[82] = "0z\u0016\u0016";
      r[83] = "g\b";
      r[84] = ")Y>9Yd\\y56H+=w>=LqI";
      r[85] = "\u001eU:\u0016\bBku1\u0019\u0019\r\n{:\u0012\u001dW~";
      r[86] = "\u0010&\u001aZeRe\u0006\u0011Ut\u001d\u0004\b\u001a^pGp";
      r[87] = "C\u0011nrXA61e}I\u000eW?nvMT#";
      r[88] = "J511~PA: ~\u001f^J1$$";
      r[89] = "0NnmS~tHzk6G\u000b\u0015qj\u000bb;\u0015)kI=\u000b\u0017}{HnuA{xL\u0001";
      r[90] = "^-pK#%\u0000)}F'Z$>\u0001N1<[;bJ'([D";
      r[91] = "&\u001cs(PE?Z|jmdX\u0019f>\u0015\u0005%\u0000 1W";
      r[92] = "\u0014\u001a\u0013}6\u0017N\u001aW)\t,~\u000f\u0010;3W\u0001U\u0010\u007fg";
      r[93] = "?)?9x\u0001gixTFc9p8ibS9(9+=c;|)*n\u001dmz*.\u0001";
      r[94] = "G;/\fAyEh \u0017}Ny3$\u0001@aI3|\u0000\u0002>y1(\u0010\u0003m\u0007g.\u0013\u0007\u0002";
      r[95] = "p*'=\t6(j`P\u0012Tvs m\u0013dv+!/LTvt<=\u0010j#u!7\u000eT";
      r[96] = "..Cbypvn\u0004\u000fp\u0012(wD2c\"(/Ep<\u0012~`Hl\u007fr!rU~\u0000";
      r[97] = ",h;MY8>0zId-4P,\u0016Z4. '\u001f\u001e8W";
      r[98] = "6\u001fG\u0000\u0011\u001d>\u001aIF\u0011mF'OA\u0011\u000fhB\u001c@\u0017\u0001i'O\u001bJ\u001f0X\u0011CO\u00150'";
      r[99] = "Q:P\u0018,\u0016]<^\u0018\u001d.oFIJ#\u001aY6BCg\u0016 ";
      r[100] = "Bq%<\u001a~\u0018qah%A(d&z\u001f>W>&>K";
      r[101] = "mKz\u000eQHjB*\u0010!r\u0007O4\u0010\u001b\u000bx\u00154TO4n\u0015u\nXDe\u001c1\u0006!]7\u001b-\u0015QV>_!l";
      r[102] = "\r!UQA%\u0006,HF3Wl%CD\u000e~\\%\u001bEL!l'OUMr\u0012qIVI\u001d";
      r[103] = "\u0001dke\u0001jEb\u007fcdM:o# \u0002lJd*d\u000e";
      r[104] = "\u001bX 6\u001d2IX'rg\u0018u\u0002{5\u001ea\u001bF&fY5u\u0000qd\u00190\u000bVwg\u001d_";
      r[105] = "\u0013d@C.D\u0018i]T\\\u0016r`VVa\u001fB`\u000eW#@rbZG\"\u0013\f4\\D&|";
      r[106] = "\n\u001c^\r\u0018\u0016P\u001c\u001aY'4`\t]K\u001dV\u001fS]\u000fI";
      r[107] = "$#\u0014:W6|cSWaT\"z\u0013jMd\"\"\u0012(\u0012T{{\u0006;B7v#\u000e'.";
      r[108] = "\u0003\u0015\u001c\u0000c,\u0004\u001cL\u001e\u0013\u0012i\u0011R\u001e)o\u0016KRZ}P\u0018\u0007]\u0000\":\u0014\u0001S\u0000\u0013";
      r[109] = "V=\u0001t=qQ4QjMm<9Ojw2CcO.#\rS#@u2m\f1]gMbL#Si-=^>A\u0016";
      r[110] = "\u0005S}e\u0003\u0000\u0007\u0000r~?\u0006;[vh\u0002\u0018\u000b[.i@G;YzyA\u0014E\u000f|zE{";
      r[111] = "\fK` 0[VK$t\u000fC>4ves\u001eYK,e7J";
      r[112] = "1u-HU(kui\u001cj\b[`.\u000ePh$:.J\u0004";
      r[113] = "awl\u0005\u0010\\97+h\u0007>g.kU\n\u000egvj\u0017U>e\"z\u0016\u0006@3$y\u0012i";
      r[114] = ">:8xQ693hf!\bT>vf\u001bu+dv\"OJ?$b!^57)2!!";
      r[115] = "P \nQTiW)ZO$U:$DO\u001e*E~D\u000bJ\u0015\\ ]\u000f[vX6I\u000f$";
      r[116] = ".wsF-Bjqg@H}\u0015,lAu^%,4@7\u0001\u0015.`P6RkxfS2=";
      r[117] = "\u0011Hk\u0018.YKH/L\u0011A\u00177}]m\u001cDH'])H";
      r[118] = "\u007f\u0019Fi,a-\u0019A-VW\u0011\u0005\u00117lfo\u0014\u0006./\f";
      r[119] = "\u0006$>F`2\u001fb1\u0004]\u0003x!+P%r\u00058m_g";
      r[120] = "y;kJx\u007f!{,'N\u001d\u007fbl\u001ab-\u007f:mX=\u001d}n}Ync+h~]\u0001";
      r[121] = "mx\u0011!^E58VL}'k!\u0016qD\u0017ky\u00173\u001b'i-\u00072HY?+\u00046'";
      r[122] = "+7\u0013\u0016\u0012j`e\u0014\u0010pL\u0012a\u000e\u0017Mr\"aV\u0016\u000f-\u0012c\u0002\u0006\u000e~l5\u0004\u0005\n\u0011";
      r[123] = "\u0018R3\u007fW\u001fBRw+h-rG09R_\r\u001d0}\u0006";
      r[124] = "Kf\u007f+`\\\nrypo\"\r\u0002{$qR\u0013f0%\u007fR\u0011";
      r[125] = "\u0018]<\u007fVA\\[(y3o#\u0006#x\u000e]\u0013\u0006{yL\u0002#\u0004/iMQ]R)jI>";
      r[126] = "\u000f\u007f\u000eO/\u0013W?I\"0q\t&\t\u001f5A\t~\b]jq\u000b*\u0018\\9\u000f],\u001bXV";
      r[127] = ".\r e~H%\u0000=r\f\u001eO\r4ms\u0019=S<cwpt[<rc\u000e\"]?v\f";
      r[128] = "TCcTq\u0013\u000eC'\u0000N\">V`\u0012tSA\f`V ";
      r[129] = "}7k^\u0010\u001a\u007fddE,\u0003C?`S\u0011\u0002s?8RS]C=lBR\u000e=kjAVa";
      r[130] = "7q\ffH\u001emqH2w\u0006=\u000e\u001a#\u000b[bq@#O\u000f";
      r[131] = "r}QH?Y(}\u0015\u001c\u0000V\u0018hR\u000e:\u0019g2RJn";
      r[132] = "7!e`tOe!b$\u000eFY{8#3Ai{`\"q\u001eYy42pM'/21t\"";
      r[133] = "\f\u0000~\u0002eC^\u0000yF\u001fib\u000f>Fq^\u0013\f \u0001p.";
      r[134] = "L}y\u0016[-\u0016}=Bd\u0013&hzP^mY2z\u0014\n";
      r[135] = "\u001ai\u001b1K$Hi\u001cu1\u0015tc\u00110W0\u0004h\u0018t[I";
      r[136] = "1p?3\u0019Bkp{g&e[e<u\u001c\u0002$?<1H";
      r[137] = ")5'}U1{5 9/\u0013G6{+C0$;##_\\";
      r[138] = "\u0012[I~s^H[\r*LYxNJ8v\u001e\u0007\u0014J|\"";
      r[139] = "\t>\u0016\u0001\u00037Q~Ql\u001aU\u000fg\u0011Q\u0019e\u000f?\u0010\u0013FUG`\u0004\u0002\u001f5]z\u0012\u001cz";
      r[140] = "\u0007z =i:_:gPRX\u0001#'msh\u0001{&/,X\u0003/6.\u007f&U)5*\u0010";
      r[141] = "\u0014\u0011~,/%\u0006I?(\u00120\u0014)iw,)\u0016Yb~h%o";
      r[142] = "P1_?#l\n1\u001bk\u001cU:$\\y&,E~\\=r";
      r[143] = "\u0007\u0007P(\u001dD\u000b\u0001^(,|\u001d{Iz\u0012H\u000f\u000bBsVDv";
      r[144] = "\u001e*\u0016\nY}D*R^feNU\u0000O\u001a8K*ZO^l";
      r[145] = "kb^\u0014\\\t`oC\u0003.R\nfH\u0001\u0013R:f\u0010\u0000Q\r\ndD\u0010P^t2B\u0013T1";
      r[146] = "\u0019?IhDY]9]n!G\"dVo\u001cE\u0012d\u000en^\u001a\"fZ~_I\\0\\}[&";
      r[147] = "\u007f5 U\u000b\u0006'ug8\bdyl'\u0005\u0011Ty4&GNd);e^\u000b\u0014\"2!Rr";
      r[148] = "\nVL\u0013_a_WQ\u0019A_O6NFF%\u0003\b\u0012\u0019N&3\u000fL\u001eR?\rZM\u0003X!3";
      r[149] = "ql`5\bTc4!15A5Twn\u000bXs$|gOT\n";
      r[150] = "&\u0001^UI\\7\u0016G\u0016#SY\u001d_\u0006MG9\u0007E\u0010S\"b\u0007R\u0011L\\4\u0001Q\u0015#";
      r[151] = "a|=7\u000fe:{:2\n\u0018)\u0011<:Px?lg=W}:";
      r[152] = "\u001d\rL\u0015I6G\r\bAv.KrZP\nsH\r\u0000PN'";
      r[153] = "_\u000b^\u0010p\u0017T\u0006C\u0007\u0002r>\u000fH\u0005?L\u000e\u000f\u0010\u0004}\u0013>\rD\u0014|@@[B\u0017x/";
      r[154] = "\u001e\u0002JQW\nD\u0002\u000e\u0005h\u001bt\u0017I\u0017RJ\u000bMIS\u0006";
      r[155] = "3kne4\u0011ik*1\u000b\t\u001f\u0014x wTfk\" 3\u0000";
      r[156] = "\u000f\u007f|J;CU\u007f8\u001e\u0004Bej\u007f\f>\u0003\u001a0\u007fHj";
      r[157] = "[hr3Qj\u0001h6gnn1}quT*N'q1\u0000";
      r[158] = "\u007f\f\u0010\u0010\u0013\u007ft\u0001\r\u0007a?\u001eXQG\u0007>nSX\u0003\u000bG%Z\f\u0007\u000e9s\\\u000f\u0003a";
      r[159] = "O#|\u001c\u0004oMps\u00078xq+w\u0011\u0005wA+/\u0010G(q){\u0000F{\u000f\u007f}\u0003B\u0014";
      r[160] = "NP\u0004\u0019R]\u0014P@Mm|$E\u0007_W\u001d[\u001f\u0007\u001b\u0003";
      r[161] = "?A.=F+8H~#6\u0005UOy6Z;6B!>FW";
      r[162] = "JVj&LF\u0012\u0016-Kj$L\u000fmvV\u0014LWl4\t$N\u0003|5ZZ\u0018\u0005\u007f15";
      r[163] = "] a\u0019C\u0012\u0007 %M|/75b_FRHob\u001b\u0012";
      r[164] = "]uF;%T\u0007u\u0002o\u001aLR\nP~f\u0011\bu\n~\"E";
      r[165] = "\u000e>\u0000623C.\u0000gK13c\u001a94?A=\u001270V";
      r[166] = "@x:\u001b93\u000b}!B\u0005\u0001qrm\u001ec5\u0001ydZoL";
      r[167] = "\\U\u007fu!x\u0006U;!\u001e`q*i0b=\tU30&i";
      r[168] = "B<k\u0013;]\u0010<lWAR,f1L,P\u001230Q&N,d:A?_R2<B;0";
      r[169] = "I7g<\u0002\\X ~\u007fhn6+fo\u0006GV1|y\u0018\"Tb\u007f|X\u001c\b=w\u007fh\u0019]7xi\u0016O[4|\u0006";
      r[170] = "\u0007fb\u0017\u0006\u007f]f&C9LmsaQ\u0003?\u0012)a\u0015W";
      r[171] = "\u00006K\u0013}H\u0007?\u001b\r\rYj2\u0005\r7\u000b\u0015h\u0005Ic4\b`\u0003\u000b=\nT?\u000b\b\rVR!\u0000A3\n\r)\u0003q";
      r[172] = "\u0016=0W'N\u001d0-@U\u0004w~:P-K\ng|_ovLk,@:\b\u001am/DU";
      r[173] = "X\"\u0002Q+\"\u0013p\u0005WI\u0005at\u001fPt:QtGQ6ea/@U3i_s\u001f]0Y";
      r[174] = "Y$iR(\u001c\u000b$n\u0016R\b7v0\niMH=5\u00110q";
      r[175] = "HS$?\u001e\u0007YD=|t\u00017Nu|\u000b\u0018X\u0003.>\u001fy";
      r[176] = "..a\u001aAS|.f^;^@v0HEQ> 6KA>";
      r[177] = "[;\bfC*\u0010i\u000f`!\bbm\u0015g\u001c2RmMf^mb=B%G(\u00126KaKQ";
      r[178] = "C$JN\u0006D\u0019$\u000e\u001a9j)1I\b\u0003\u0004VkILW";
      r[179] = "\u0001><\n\u0000{Z9;\u000f\u0005\u0006iSk\u001a\u0017eG34\b\nw8";
      r[180] = "#\u000f\u001aN\u0004;y\u000f^\u001a;9I\u001a\u0019\b\u0001{6@\u0019LU";
      r[181] = "|l\u0010A7Pwa\rVE/\u001d3YQ?X#o\u0006Y<h&:\fV*\u0016p<\u000fRE";
      r[182] = "#\u0018`'\u0016zy\u0018$s)b8gvbU?v\u0018,b\u0011k";
      r[183] = "\u0011iNey&Z;Ic\u001b\u001a(?Sd&>\u0018?\u000beda(o\u0004&}$Xd\rbq]";
      r[184] = "R-\f\u001edH\b-HJ[V88\u000fXa\bGb\u000f\u001c5";
      r[185] = "`\u0010O~`::\u0010\u000b*_*\n\u0005L8ezu_L|1";
      r[186] = "8[\u0011\fKNj[\u0016H1GVRE\u0002SS*ULRM#6^B_]@;\u0006JC1\u001an\tS\tA\u0012k\u0007\u0015\t1\u0018=UU\\ON;VQ3";
      r[187] = "\u0012khRYB\u001anf\u0014Y2RS6Z\u0013QT3iH\u000eC+";
      r[188] = "/\"\u00193\u000bxdp\u001e5i}\u0016t\u00042T`&t\\3\u0016?\u0016}\u00191\u0000m..\b T\u0003";
      r[189] = "\u0016g\u0019  cLg]t\u001fx|r\u001af%#\u0003(\u001a\"q";
      r[190] = "e C\naLt7ZI\u000bv\u001a<BYeWz&XO{2xu[J;\f$*SI\u000bP\"4X\u00005\f}<[00Yw3MNf_t7\"";
      r[191] = "7j}\u0001)Jmj9U\u0016Q]ugRzY>x?Zf5";
      r[192] = "\u00022\fz3lY5\u000b\u007f6\u0011~_\rwlq\\\"VpktY";
      r[193] = "\u001a\u00060I\u0013.BFw$6L\u001c_7\u0019\t|\u001c\u00076[VL\u001c\u0003q[\u001b)AAu\u001aUL";
      r[194] = "wT\u000fE6zp]_[F`\u001dWO]'b\"J\u000f\u0016)\u0006rJND9f-XSVF?t\u0006NU%8o[Z\u001dFf{SRK%k#[N'";
      r[195] = "\u0014@Mf5-\u0005WT%_\u001fk]\u001c% 2\u0004\u0010Gg4SPFA\"0-\u0006@B&_";
      r[196] = "cK\u0007\u001e\tVa\u0018\b\u00055u]C\f\u0013\bNmCT\u0012J\u0011]A\u0000\u0002KB#\u0017\u0006\u0001O-";
      r[197] = "~(W?f\u0000&h\u0010RpbxqPo|Rx)Q-#bz}A,p\u001c,{B(\u001f";
      r[198] = "9A8\u0013\u0007\u00152L%\u0004udXE.\u0006HNhEv\u0007\n\u0011XG\"\u0017\u000bB&\u0011$\u0014\u000f-";
      r[199] = "DV\u0017E:GO[\nRH\r%\u0004\u0016\\+\u0000E[\u0004A9\u007f\u001e\u0000\u000bR'\u0001H\u0006\bVH";
      r[200] = "y\\\"36#2\u000e%5T8@\n?2i;p\ng3+d@\u0003\"1=6xP3 iX";
      r[201] = "r\u0000fZ\n[q\u001e![zH\u001eCzHGI.C\"I\u0005\u0016\u001eAvY\u0004E`\u0017pZ\u0000*";
      r[202] = "Q4zMc|\tt= s\u001eWm}\u001dy.W5|_&\u001eUal^u`\u0003goZ\u001a";
      r[203] = "@\t\u007f\u001dZ{\u001e\rr\u0010^\u00043\u0012\u000e\u0014YxC_qNY<\u0017`";
      r[204] = "42Q\u000bN\u0000n2\u0015_q%^'RMK@!}R\t\u001f";
      r[205] = "\tP-<\u0013CQ\u0010jQ\t!\u000f\t*l\t\u0011\u000fQ+.V!TV/+Z\u001f\b\t'(j";
      r[206] = "SeM`\"9\te\t4\u001d+9pN&'yF*Nbs";
      r[207] = "R$F-x)Z!HkxY7\u001cNlx;\fy\u001dm~5\r\u001cN6#+Tc\u0010n&!T\u001c";
      r[208] = "r\u00071\n5XoGz\u0004Q\u0017\u001f\u001f{U7\u001eo\u0014r\u0011;g";
      r[209] = "\u001e@S\nT\u0003\u0019I\u0003\u0014$\u0013tD\u001d\u0014\u001e@\u000b\u001e\u001dPJ\u007f\u001d\u001e\\\u000e]\u000f\u0016\u0017\u0018\u0002$\u0016D\u0010\u0004\u0011T\u001dMT\bh";
      r[210] = "\u001ctT-\u0018\u0012Ft\u0010y'\u0007vaWk\u001dR\t;W/I";
      r[211] = "~-\u001b\u000b^'5\u007f\u001c\r<$G{\u0006\n\u0001?w{^\u000bC`Gy\n\u001bB39/\f\u0018F\\";
      r[212] = "QYEaw\u0002VP\u0015\u007f\u0007\u0002;]\u000b\u007f=AD\u0007\u000b;i~R\u0007Je~\u000eY\u000e\u000ei\u0007\u0017\u000b\t\u0012zw\u001c\u0002M\u001e\u0003";
      r[213] = "DGms+l\u001eG)'\u0014\u007f.Rn5.,Q\bnqz";
      r[214] = "z\u0012\u0018E/Cq\u001f\u0005R]\u0019\u001bMQU'K%\u0011\u000e]${ D\u0004R2\u0005vB\u0007V]";
      r[215] = "C\f\u007fX\u0003pH\u0001bOq\"\"X>\u000f\u00171RS7K\u001bH\u0019ZcO\u001e6O\\`Kq";
      r[216] = "l\u0005m0lc>\u0005jt\u0016m\u0002\u0007j~\u007f|:\fgch\u000e";
      r[217] = ";O\u007f6Lrc\u000f8[q\u0010=\u0016xfV =Ny$\t\u0010?\u001ai%Zni\u001cj!5";
      r[218] = "a\u001b\u0011\u0018\u0015,b\u0005V\u0019e6\rX\r\nX>=XU\u000b\u001aa\rZ\u0001\u001b\u001b2s\f\u0007\u0018\u001f]";
      r[219] = ")\u000ewuf\u00154N<{\u0002rD\u0016=*dS4\u001d4nh*";
      r[220] = "ug{\\\u0006Zdpb\u001fl^\nh\"\u001f\u0016\u001444}\u0017\u0015$1aw\u0018\u0003Zggt\u001cl";
      r[221] = "n\u0002\fPfBi\u000b\\N\u0016A\u0004\u0006BN,\u0001{\\B\nx>v\u0012^Q{P;\u0014\u0002\u0003\u0016";
      r[222] = "Po mB1\nod9}4:z#+GqE #o\u0013";
      r[223] = "|\u0018\"U(ct\u001d,\u0013(\u0013% *\u0014(q\"Ey\u0015.\u007f# *\u0014(q\"Ey\u0015.\u007f# q\u0015kiu\u001e-JcjEQsD|v%KiRb\u0013";
      r[224] = "\u0010\u001bM\u000b|m\t]BIAHn\u0010\u0013\n>q\u0001]HH*\u0010\u0010\u001bM\u000b|m\t]BIA";
      r[225] = "\u001f[\u000fc\u000e{\u0002\u001bDmj\rr\u0013\u001ed\u001b/\f\u0010\u0004\u007f\u0014tr";
      r[226] = "\u0017eO\u0006\\J\u0010l\u001f\u0018,K}a\u0001\u0018\u0016\t\u0002;\u0001\\B6Dk\u001e\tL\b\u0011j\u0003\u0003R6";
      r[227] = "\u0016@!&(\u0004L@er\u0017\"|U\"`-D\u0003\u000f\"$y";
      r[228] = "'n\u0012 4&}nVt\u000b>?\u0011\u0004ewcrn^e37";
      r[229] = "_\u0002\"?L}\n\u0003?5RC?b jU9V\\|5]:f[\"2A#X\u000e#/K=f";
      r[230] = "y%.1bLdee?\u00067\u0014m9hf\u0014i6>oc\u0011\u0014=dn`\nd6m*ls";
      r[231] = "~n]\u0015\u0005v:hI\u0013`ME5B\u0012]ju5\u001a\u0013\u001f5E7N\u0003\u001ef;aH\u0000\u001a\t";
      r[232] = "\u0006\b1#VW\\\buwiTl\u001d2eS\u0017\u0013G2!\u0007";
      r[233] = "3V6A\\\fk\u0016q,Ln5Y?\u0010^\u0012v\u000f4\u0013%W=\u001aqWY\u0014k\u0011r,";
      r[234] = "\u0007)'\t9\u0019\f$:\u001eKpfvn\u00191\u0011X*1\u00112!]\u007f;\u001e$_\u000by8\u001aK";
      r[235] = "j=SM\u0019Z{*J\u000es[\u0015\"L\u0014\u0010I{oJHB$.;_\t\u001cZx=\\\rs";
      r[236] = "cw~\\\u001dCr`g\u001fwV\u001cx'\u001f\r\r\"$x\u0017\u000e='qr\u0018\u0018Cqwq\u001cw";
      r[237] = "\u0012\u0007.{l\u000e\u0011\u0019iz\u001c\u001a~L6r'C\u0001\u00073i~\u007f";
      r[238] = "f\u001a}w\nd<\u001a9#5|\f\u000f~1\u000f$sU~u[";
      r[239] = "3m}\u0017I\u0010x?z\u0011+;\n;`\u0016\u0016\b:;8\u0017TW\n9l\u0007U\u0004toj\u0004Qk";
      r[240] = "\u0002i\u0013 )mI;\u0014&KY;?\u000e!vu\u000b?V 4*;7\n:p*D|\u000f!)\u0016";
      r[241] = "\u0015aOF|D\u0012h\u001fX\fQ\u007fe\u0001X6\u0007\u0000?\u0001\u001cb8F6DFk]\u00157BHj8";
      r[242] = "$%uU%`!`t\u0004\u0018_\u000f\u001fy\u0000yq*m'\bwuC";
      r[243] = "Z\u0016cxY\u0007\u0000\u0016',f\u001e0\u0003`>\\GOY`z\b";
      r[244] = "A7zx5\u0013\u00051n~P<zle\u007fm\u000fJl=~/Pznin.\u0003\u00048om*l";
      r[245] = "X\u0011,B\u0018r_\u0018|\\hR2\u0015b\\R1MOb\u0018\u0006\u000eIGcKUd[\u001f\"Oh";
      r[246] = "\u000by6b\u001f\u0017S9q\u000f%u\r 12\u0005E\rx0pZu\r~wm\u0001\u0010^\u007fqc\u0000u";
      r[247] = "6\u001bc.r;>\u001emhrKo#kor)hF8nt'i##6!%jC9,7;\u000f";
      r[248] = "Qa\t9\n5VhY'z\u000e;dH0A6DlE`AI";
      r[249] = "\u0006U;0F{\\U\u007fdyc)*-u\u0005>SUwuAj";
      r[250] = "\u007fa\u00158|\u0011-a\u0012|\u0006'\u0011;Ogk\u001c/nNza\u0002\u00119Djx\u0013ooBi||";
      r[251] = "GARUZQ\u001dA\u0016\u0001e\\-TQ\u0013_\u0011R\u000eQW\u000b";
      r[252] = "DJ\u0003]&}\u0011K\u001eW8C\u0011*ZP&.\u001d\u0014\u000fQ;$\u0003";
      r[253] = "LZS-EQ\u0016Z\u0017yzK&OPk@\u0011Y\u0015P/\u0014";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = r[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4], false, C0.class.getClassLoader());
            r[var4] = var5;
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = u[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            r[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  r[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(6230418592383213L, 0L);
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = u[var4];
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
            r[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(6230418592383213L, 0L);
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
                  r[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(6230418592383213L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 233 && var8 != 'R' && var8 != 'O' && var8 != 195) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)r[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'P') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)r[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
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
         throw new RuntimeException("a/C0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
