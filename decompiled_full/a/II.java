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

public class II extends OB {
   public static final int Cc;
   public static final float CP = 0.3F;
   private static final int Cj;
   private static final int CO;
   private final Et CM;
   private final CFA C3;
   private KM CR;
   private long Cz;
   private boolean CU;
   private long Cr;
   private long[] CH;
   private static final long ab = odd.tZ(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final long[] gb;
   private static final ConcurrentMap ib;
   private static final Map kb;
   private static final Object[] lb = new Object[81];
   private static final String[] mb = new String[81];

   public II() {
      long var1 = ab ^ 118985240355066L;
      super();
      this.CM = new Et();
      this.C3 = new CFA();
      this.CR = e<"¥">(6299030966526005110L, var1);
      this.Cr = d<"a">(8273, 3926438950846224400L ^ var1);
      this.CH = new long[b<"o">(27805, 6866215726101849674L ^ var1)];
      e<"£">(e<"£">(this, 6302289024001782294L, var1), false, 6302411632635189980L, var1);
   }

   public KM z() {
      return this.CR;
   }

   public void w(KM var1) {
      this.CR = Objects.requireNonNull(var1, null);
   }

   public boolean B() {
      return this.CU;
   }

   public void G(boolean var1) {
      long var2 = ab ^ 95225419555954L;

      try {
         if (var1 != this.CU) {
            this.CU = var1;
            e<"£">(this, 1432629817006476064L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw e<"$">(var4, 1437942146253388839L, var2);
      }
   }

   public void a(long var1) {
      long var3 = ab ^ 97263716336065L;

      try {
         if (var1 < 0L) {
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var5) {
         throw e<"$">(var5, 8522945943848589716L, var3);
      }

      this.Cr = var1;
      e<"£">(this, 8526079169841376915L, var3);
   }

   public void E(OB param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/II.ab J
      // 03: ldc2_w 84896498984514
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 44448138580663
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 5896262423701676487
      // 14: lload 3
      // 15: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 7
      // 1c: aload 1
      // 1d: ldc2_w 5895408056822720680
      // 20: lload 3
      // 21: invokedynamic £ (Ljava/lang/Object;JJ)La/OB; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 0
      // 27: if_acmpne 56
      // 2a: aload 0
      // 2b: lload 5
      // 2d: aload 1
      // 2e: bipush 2
      // 2f: anewarray 171
      // 32: dup_x1
      // 33: swap
      // 34: bipush 1
      // 35: swap
      // 36: aastore
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d: bipush 0
      // 3e: swap
      // 3f: aastore
      // 40: ldc2_w 5894298914032953950
      // 43: lload 3
      // 44: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ln; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w 5891978723495427607
      // 4f: lload 3
      // 50: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aconst_null
      // 57: astore 8
      // 59: iload 7
      // 5b: ifeq c1
      // 5e: aload 8
      // 60: ifnonnull 8d
      // 63: goto 70
      // 66: ldc2_w 5891978723495427607
      // 69: lload 3
      // 6a: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: new java/lang/IllegalArgumentException
      // 73: dup
      // 74: aload 1
      // 75: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 78: aload 0
      // 79: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 7c: pop
      // 7d: pop
      // 7e: aconst_null
      // 7f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 82: athrow
      // 83: ldc2_w 5891978723495427607
      // 86: lload 3
      // 87: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 8
      // 8f: iload 2
      // 90: i2l
      // 91: sipush 3785
      // 94: ldc2_w 4080302915859088036
      // 97: lload 3
      // 98: lxor
      // 99: invokedynamic o (IJ)I bsm=a/II.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: sipush 2656
      // a1: ldc2_w 5814403873439057419
      // a4: lload 3
      // a5: lxor
      // a6: invokedynamic o (IJ)I bsm=a/II.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: invokestatic java/lang/Math.clamp (JII)I
      // ae: ldc2_w 5896105013110948987
      // b1: lload 3
      // b2: invokedynamic M (Ljava/lang/Object;IJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: aload 0
      // b8: ldc2_w 5895672159005149456
      // bb: lload 3
      // bc: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: return
      // try (14 -> 41): 41 java/lang/IllegalArgumentException
      // try (47 -> 51): 52 java/lang/IllegalArgumentException
      // try (49 -> 67): 67 java/lang/IllegalArgumentException
   }

   public void a(OB param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/II.ab J
      // 03: ldc2_w 95033880584294
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 56301360600211
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -2885151860194538186
      // 14: lload 3
      // 15: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 7
      // 1c: aload 1
      // 1d: ldc2_w -2885495385168580980
      // 20: lload 3
      // 21: invokedynamic £ (Ljava/lang/Object;JJ)La/OB; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 0
      // 27: if_acmpne 56
      // 2a: aload 0
      // 2b: lload 5
      // 2d: aload 1
      // 2e: bipush 2
      // 2f: anewarray 171
      // 32: dup_x1
      // 33: swap
      // 34: bipush 1
      // 35: swap
      // 36: aastore
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d: bipush 0
      // 3e: swap
      // 3f: aastore
      // 40: ldc2_w -2888818392473785222
      // 43: lload 3
      // 44: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ln; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w -2891143599401912269
      // 4f: lload 3
      // 50: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aconst_null
      // 57: astore 8
      // 59: aload 8
      // 5b: ifnonnull 7b
      // 5e: new java/lang/IllegalArgumentException
      // 61: dup
      // 62: aload 1
      // 63: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 66: aload 0
      // 67: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 6a: pop
      // 6b: pop
      // 6c: aconst_null
      // 6d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 70: athrow
      // 71: ldc2_w -2891143599401912269
      // 74: lload 3
      // 75: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: fload 2
      // 7c: fconst_0
      // 7d: iload 7
      // 7f: ifne a3
      // 82: fcmpl
      // 83: ifle a7
      // 86: goto 93
      // 89: ldc2_w -2891143599401912269
      // 8c: lload 3
      // 8d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: fload 2
      // 94: ldc Infinity
      // 96: goto a3
      // 99: ldc2_w -2891143599401912269
      // 9c: lload 3
      // 9d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: fcmpg
      // a4: iflt bc
      // a7: new java/lang/IllegalArgumentException
      // aa: dup
      // ab: fload 2
      // ac: pop
      // ad: aconst_null
      // ae: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // b1: athrow
      // b2: ldc2_w -2891143599401912269
      // b5: lload 3
      // b6: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: athrow
      // bc: aload 8
      // be: fload 2
      // bf: ldc2_w -2887396494014169612
      // c2: lload 3
      // c3: invokedynamic M (Ljava/lang/Object;FJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: return
      // try (14 -> 41): 41 java/lang/IllegalArgumentException
      // try (47 -> 60): 60 java/lang/IllegalArgumentException
      // try (64 -> 70): 71 java/lang/IllegalArgumentException
      // try (68 -> 77): 78 java/lang/IllegalArgumentException
      // try (82 -> 91): 91 java/lang/IllegalArgumentException
   }

   public void D(OB param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/II.ab J
      // 003: ldc2_w 125316854737839
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 22694484811610
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: ldc2_w 2035213204359916586
      // 014: lload 3
      // 015: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: istore 7
      // 01c: aload 1
      // 01d: ldc2_w 2034939473406633285
      // 020: lload 3
      // 021: invokedynamic £ (Ljava/lang/Object;JJ)La/OB; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 0
      // 027: if_acmpne 056
      // 02a: aload 0
      // 02b: lload 5
      // 02d: aload 1
      // 02e: bipush 2
      // 02f: anewarray 171
      // 032: dup_x1
      // 033: swap
      // 034: bipush 1
      // 035: swap
      // 036: aastore
      // 037: dup_x2
      // 038: dup_x2
      // 039: pop
      // 03a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03d: bipush 0
      // 03e: swap
      // 03f: aastore
      // 040: ldc2_w 2027179952185665459
      // 043: lload 3
      // 044: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ln; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: goto 057
      // 04c: ldc2_w 2029363807686292474
      // 04f: lload 3
      // 050: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aconst_null
      // 057: astore 8
      // 059: aload 8
      // 05b: ifnonnull 07b
      // 05e: new java/lang/IllegalArgumentException
      // 061: dup
      // 062: aload 1
      // 063: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 066: aload 0
      // 067: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 06a: pop
      // 06b: pop
      // 06c: aconst_null
      // 06d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 070: athrow
      // 071: ldc2_w 2029363807686292474
      // 074: lload 3
      // 075: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: fload 2
      // 07c: fconst_0
      // 07d: iload 7
      // 07f: ifeq 0a2
      // 082: fcmpl
      // 083: iflt 0b8
      // 086: goto 093
      // 089: ldc2_w 2029363807686292474
      // 08c: lload 3
      // 08d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: fload 2
      // 094: fconst_1
      // 095: goto 0a2
      // 098: ldc2_w 2029363807686292474
      // 09b: lload 3
      // 09c: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: iload 7
      // 0a4: ifeq 0eb
      // 0a7: fcmpg
      // 0a8: ifle 0cd
      // 0ab: goto 0b8
      // 0ae: ldc2_w 2029363807686292474
      // 0b1: lload 3
      // 0b2: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: new java/lang/IllegalArgumentException
      // 0bb: dup
      // 0bc: fload 2
      // 0bd: pop
      // 0be: aconst_null
      // 0bf: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0c2: athrow
      // 0c3: ldc2_w 2029363807686292474
      // 0c6: lload 3
      // 0c7: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: aload 8
      // 0cf: iload 7
      // 0d1: ifeq 0fe
      // 0d4: ldc2_w 2035625588462431001
      // 0d7: lload 3
      // 0d8: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: fload 2
      // 0de: goto 0eb
      // 0e1: ldc2_w 2029363807686292474
      // 0e4: lload 3
      // 0e5: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: fcmpl
      // 0ec: ifeq 126
      // 0ef: aload 8
      // 0f1: goto 0fe
      // 0f4: ldc2_w 2029363807686292474
      // 0f7: lload 3
      // 0f8: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: fload 2
      // 0ff: ldc2_w 2035625588462431001
      // 102: lload 3
      // 103: invokedynamic M (Ljava/lang/Object;FJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: aload 1
      // 109: ldc2_w 2026875894842391955
      // 10c: lload 3
      // 10d: invokedynamic £ (Ljava/lang/Object;JJ)La/Pk; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: fload 2
      // 113: ldc2_w 2028554112138650998
      // 116: lload 3
      // 117: invokedynamic £ (Ljava/lang/Object;FJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: aload 0
      // 11d: ldc2_w 2034675234985985277
      // 120: lload 3
      // 121: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: return
      // try (14 -> 41): 41 java/lang/IllegalArgumentException
      // try (47 -> 60): 60 java/lang/IllegalArgumentException
      // try (64 -> 70): 71 java/lang/IllegalArgumentException
      // try (68 -> 77): 78 java/lang/IllegalArgumentException
      // try (82 -> 86): 87 java/lang/IllegalArgumentException
      // try (84 -> 98): 98 java/lang/IllegalArgumentException
      // try (102 -> 109): 110 java/lang/IllegalArgumentException
      // try (114 -> 117): 118 java/lang/IllegalArgumentException
   }

   public void T(OB param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/II.ab J
      // 03: ldc2_w 4230287949710
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 112710996429691
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 585456411826042891
      // 14: lload 3
      // 15: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 7
      // 1c: aload 1
      // 1d: ldc2_w 584619721446502756
      // 20: lload 3
      // 21: invokedynamic £ (Ljava/lang/Object;JJ)La/OB; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 0
      // 27: if_acmpne 56
      // 2a: aload 0
      // 2b: lload 5
      // 2d: aload 1
      // 2e: bipush 2
      // 2f: anewarray 171
      // 32: dup_x1
      // 33: swap
      // 34: bipush 1
      // 35: swap
      // 36: aastore
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d: bipush 0
      // 3e: swap
      // 3f: aastore
      // 40: ldc2_w 576618310955889554
      // 43: lload 3
      // 44: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ln; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w 578938505640536027
      // 4f: lload 3
      // 50: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aconst_null
      // 57: astore 8
      // 59: iload 7
      // 5b: ifeq 99
      // 5e: aload 8
      // 60: ifnonnull 8d
      // 63: goto 70
      // 66: ldc2_w 578938505640536027
      // 69: lload 3
      // 6a: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: new java/lang/IllegalArgumentException
      // 73: dup
      // 74: aload 1
      // 75: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 78: aload 0
      // 79: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 7c: pop
      // 7d: pop
      // 7e: aconst_null
      // 7f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 82: athrow
      // 83: ldc2_w 578938505640536027
      // 86: lload 3
      // 87: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 8
      // 8f: iload 2
      // 90: ldc2_w 578879576707844134
      // 93: lload 3
      // 94: invokedynamic M (Ljava/lang/Object;ZJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: return
      // try (14 -> 41): 41 java/lang/IllegalArgumentException
      // try (47 -> 51): 52 java/lang/IllegalArgumentException
      // try (49 -> 67): 67 java/lang/IllegalArgumentException
   }

   public void k(OB param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/II.ab J
      // 03: ldc2_w 92438499174864
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 54189094919461
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 6792523175920239744
      // 14: lload 3
      // 15: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 7
      // 1c: aload 1
      // 1d: ldc2_w 6792179481452144442
      // 20: lload 3
      // 21: invokedynamic £ (Ljava/lang/Object;JJ)La/OB; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 0
      // 27: if_acmpne 56
      // 2a: aload 0
      // 2b: lload 5
      // 2d: aload 1
      // 2e: bipush 2
      // 2f: anewarray 171
      // 32: dup_x1
      // 33: swap
      // 34: bipush 1
      // 35: swap
      // 36: aastore
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d: bipush 0
      // 3e: swap
      // 3f: aastore
      // 40: ldc2_w 6800110557558318540
      // 43: lload 3
      // 44: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ln; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w 6797790332669440389
      // 4f: lload 3
      // 50: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aconst_null
      // 57: astore 8
      // 59: iload 7
      // 5b: ifne 99
      // 5e: aload 8
      // 60: ifnonnull 8d
      // 63: goto 70
      // 66: ldc2_w 6797790332669440389
      // 69: lload 3
      // 6a: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: new java/lang/IllegalArgumentException
      // 73: dup
      // 74: aload 1
      // 75: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 78: aload 0
      // 79: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 7c: pop
      // 7d: pop
      // 7e: aconst_null
      // 7f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 82: athrow
      // 83: ldc2_w 6797790332669440389
      // 86: lload 3
      // 87: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 8
      // 8f: iload 2
      // 90: ldc2_w 6798418660786435283
      // 93: lload 3
      // 94: invokedynamic M (Ljava/lang/Object;ZJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: return
      // try (14 -> 41): 41 java/lang/IllegalArgumentException
      // try (47 -> 51): 52 java/lang/IllegalArgumentException
      // try (49 -> 67): 67 java/lang/IllegalArgumentException
   }

   public void Y() {
      this.Cz++;
   }

   public void L(OB var1, double var2, double var4, double var6) {
      long var8 = ab ^ 99228428579646L;
      long var10 = var8 ^ 102198246957102L;
      long var12 = var8 ^ 124907125864660L;
      Object[] var10007 = new Object[]{null, null, null, null, var10};
      var10007[3] = var6;
      var10007[2] = var4;
      var10007[1] = var2;
      var10007[0] = var1;
      ln var10000 = e<"£">(this, var10007, -4273022229981110041L, var8);
      long var10004 = this.Cz;
      var10007 = new Object[]{null, null, null, null, var12};
      var10007[3] = var10004;
      var10007[2] = var6;
      var10007[1] = var4;
      var10007[0] = var2;
      e<"£">(var10000, var10007, -4274946772922700737L, var8);
   }

   public void N(OB var1, double var2, double var4, double var6) {
      long var8 = ab ^ 104934457170968L;
      long var10 = var8 ^ 98554400149256L;
      long var12 = var8 ^ 47317375124261L;
      Object[] var10007 = new Object[]{null, null, null, null, var10};
      var10007[3] = var6;
      var10007[2] = var4;
      var10007[1] = var2;
      var10007[0] = var1;
      ln var10000 = e<"£">(this, var10007, 3140462199480717249L, var8);
      var10007 = new Object[]{null, null, null, null, this.Cz};
      var10007[3] = var6;
      var10007[2] = var12;
      var10007[1] = var4;
      var10007[0] = var2;
      e<"£">(var10000, var10007, 3139904144327593112L, var8);
   }

   public void X(OB param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/II.ab J
      // 03: ldc2_w 19823515311609
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 131245203679500
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -1555742577686979972
      // 14: lload 3
      // 15: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 7
      // 1c: aload 1
      // 1d: ldc2_w -1554888294903819501
      // 20: lload 3
      // 21: invokedynamic £ (Ljava/lang/Object;JJ)La/OB; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 0
      // 27: if_acmpne 56
      // 2a: aload 0
      // 2b: lload 5
      // 2d: aload 1
      // 2e: bipush 2
      // 2f: anewarray 171
      // 32: dup_x1
      // 33: swap
      // 34: bipush 1
      // 35: swap
      // 36: aastore
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d: bipush 0
      // 3e: swap
      // 3f: aastore
      // 40: ldc2_w -1551597192159227419
      // 43: lload 3
      // 44: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ln; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w -1549277443760192084
      // 4f: lload 3
      // 50: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aconst_null
      // 57: astore 8
      // 59: aload 8
      // 5b: iload 7
      // 5d: ifeq 8f
      // 60: ifnonnull 8d
      // 63: goto 70
      // 66: ldc2_w -1549277443760192084
      // 69: lload 3
      // 6a: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: new java/lang/IllegalArgumentException
      // 73: dup
      // 74: aload 1
      // 75: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 78: aload 0
      // 79: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 7c: pop
      // 7d: pop
      // 7e: aconst_null
      // 7f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 82: athrow
      // 83: ldc2_w -1549277443760192084
      // 86: lload 3
      // 87: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 8
      // 8f: iload 7
      // 91: ifeq bd
      // 94: ldc2_w -1553624720830530264
      // 97: lload 3
      // 98: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: iload 2
      // 9e: if_icmpeq d1
      // a1: goto ae
      // a4: ldc2_w -1549277443760192084
      // a7: lload 3
      // a8: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: aload 8
      // b0: goto bd
      // b3: ldc2_w -1549277443760192084
      // b6: lload 3
      // b7: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: iload 2
      // be: ldc2_w -1553624720830530264
      // c1: lload 3
      // c2: invokedynamic M (Ljava/lang/Object;ZJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: aload 0
      // c8: ldc2_w -1555151829588430165
      // cb: lload 3
      // cc: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: return
      // try (14 -> 41): 41 java/lang/IllegalArgumentException
      // try (47 -> 51): 52 java/lang/IllegalArgumentException
      // try (50 -> 67): 67 java/lang/IllegalArgumentException
      // try (72 -> 79): 80 java/lang/IllegalArgumentException
      // try (74 -> 85): 86 java/lang/IllegalArgumentException
   }

   public void f(TK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/II.ab J
      // 03: ldc2_w 104854191761413
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 63802392616176
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 140411027146364
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w 2276262404745053525
      // 1b: lload 2
      // 1c: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: bipush 0
      // 22: istore 9
      // 24: istore 8
      // 26: iload 9
      // 28: aload 0
      // 29: ldc2_w 2274227112054856144
      // 2c: lload 2
      // 2d: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: if_icmpge d5
      // 35: iload 8
      // 37: ifne df
      // 3a: aload 0
      // 3b: aload 0
      // 3c: iload 9
      // 3e: ldc2_w 2273498141120676532
      // 41: lload 2
      // 42: invokedynamic £ (Ljava/lang/Object;IJJ)La/OB; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: lload 4
      // 49: dup2_x1
      // 4a: pop2
      // 4b: bipush 2
      // 4c: anewarray 171
      // 4f: dup_x1
      // 50: swap
      // 51: bipush 1
      // 52: swap
      // 53: aastore
      // 54: dup_x2
      // 55: dup_x2
      // 56: pop
      // 57: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a: bipush 0
      // 5b: swap
      // 5c: aastore
      // 5d: ldc2_w 2273143300663272473
      // 60: lload 2
      // 61: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ln; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: astore 10
      // 68: iload 8
      // 6a: ifne d0
      // 6d: aload 10
      // 6f: ifnull cd
      // 72: goto 7f
      // 75: ldc2_w 2270818089185243216
      // 78: lload 2
      // 79: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 10
      // 81: aload 1
      // 82: aload 0
      // 83: getfield a/II.CM La/Et;
      // 86: lload 6
      // 88: dup2_x1
      // 89: pop2
      // 8a: aload 0
      // 8b: getfield a/II.Cz J
      // 8e: aload 0
      // 8f: getfield a/II.CR La/KM;
      // 92: bipush 5
      // 93: anewarray 171
      // 96: dup_x1
      // 97: swap
      // 98: bipush 4
      // 99: swap
      // 9a: aastore
      // 9b: dup_x2
      // 9c: dup_x2
      // 9d: pop
      // 9e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a1: bipush 3
      // a2: swap
      // a3: aastore
      // a4: dup_x1
      // a5: swap
      // a6: bipush 2
      // a7: swap
      // a8: aastore
      // a9: dup_x2
      // aa: dup_x2
      // ab: pop
      // ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // af: bipush 1
      // b0: swap
      // b1: aastore
      // b2: dup_x1
      // b3: swap
      // b4: bipush 0
      // b5: swap
      // b6: aastore
      // b7: ldc2_w 2272235608359234475
      // ba: lload 2
      // bb: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: goto cd
      // c3: ldc2_w 2270818089185243216
      // c6: lload 2
      // c7: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: athrow
      // cd: iinc 9 1
      // d0: iload 8
      // d2: ifeq 26
      // d5: aload 0
      // d6: ldc2_w 2276201259282843479
      // d9: lload 2
      // da: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: return
      // try (55 -> 59): 60 java/lang/IllegalArgumentException
      // try (57 -> 109): 110 java/lang/IllegalArgumentException
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/II.ab J
      // 003: ldc2_w 89846247978389
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 65496657999125
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 58190760313184
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 43137892114014
      // 01d: lxor
      // 01e: lstore 11
      // 020: dup2
      // 021: ldc2_w 127747204298609
      // 024: lxor
      // 025: lstore 13
      // 027: pop2
      // 028: ldc2_w -9077946303008001520
      // 02b: lload 5
      // 02d: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: istore 15
      // 034: fload 2
      // 035: iload 15
      // 037: ifeq 05d
      // 03a: invokestatic java/lang/Float.isFinite (F)Z
      // 03d: ifeq 060
      // 040: goto 04e
      // 043: ldc2_w -9073732975878640192
      // 046: lload 5
      // 048: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: fload 2
      // 04f: goto 05d
      // 052: ldc2_w -9073732975878640192
      // 055: lload 5
      // 057: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: goto 061
      // 060: fload 1
      // 061: fstore 16
      // 063: fload 4
      // 065: iload 15
      // 067: ifeq 08e
      // 06a: invokestatic java/lang/Float.isFinite (F)Z
      // 06d: ifeq 091
      // 070: goto 07e
      // 073: ldc2_w -9073732975878640192
      // 076: lload 5
      // 078: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: fload 4
      // 080: goto 08e
      // 083: ldc2_w -9073732975878640192
      // 086: lload 5
      // 088: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: goto 092
      // 091: fload 3
      // 092: fstore 17
      // 094: bipush 0
      // 095: istore 18
      // 097: bipush 0
      // 098: istore 19
      // 09a: iload 19
      // 09c: aload 0
      // 09d: ldc2_w -9070351449342606272
      // 0a0: lload 5
      // 0a2: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: if_icmpge 30c
      // 0aa: aload 0
      // 0ab: iload 19
      // 0ad: ldc2_w -9071067238518628572
      // 0b0: lload 5
      // 0b2: invokedynamic £ (Ljava/lang/Object;IJJ)La/OB; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: astore 20
      // 0b9: aload 20
      // 0bb: iload 15
      // 0bd: ifeq 38c
      // 0c0: fconst_0
      // 0c1: fload 16
      // 0c3: fconst_0
      // 0c4: fload 17
      // 0c6: ldc2_w -9071788886196451466
      // 0c9: lload 5
      // 0cb: invokedynamic £ (Ljava/lang/Object;FFFFJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: iload 15
      // 0d2: aload 0
      // 0d3: lload 9
      // 0d5: aload 20
      // 0d7: bipush 2
      // 0d8: anewarray 171
      // 0db: dup_x1
      // 0dc: swap
      // 0dd: bipush 1
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x2
      // 0e1: dup_x2
      // 0e2: pop
      // 0e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: ldc2_w -9071413884178630263
      // 0ec: lload 5
      // 0ee: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ln; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: astore 21
      // 0f5: ifeq 307
      // 0f8: aload 21
      // 0fa: ifnull 304
      // 0fd: goto 10b
      // 100: ldc2_w -9073732975878640192
      // 103: lload 5
      // 105: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 21
      // 10d: aload 21
      // 10f: iload 15
      // 111: ifeq 14d
      // 114: goto 122
      // 117: ldc2_w -9073732975878640192
      // 11a: lload 5
      // 11c: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: ldc2_w -9072418498280025704
      // 125: lload 5
      // 127: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ifeq 1d0
      // 12f: goto 13d
      // 132: ldc2_w -9073732975878640192
      // 135: lload 5
      // 137: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: aload 21
      // 13f: goto 14d
      // 142: ldc2_w -9073732975878640192
      // 145: lload 5
      // 147: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: iload 15
      // 14f: ifeq 17d
      // 152: ldc2_w -9071330206647184060
      // 155: lload 5
      // 157: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: ifne 1d0
      // 15f: goto 16d
      // 162: ldc2_w -9073732975878640192
      // 165: lload 5
      // 167: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: aload 21
      // 16f: goto 17d
      // 172: ldc2_w -9073732975878640192
      // 175: lload 5
      // 177: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: aload 20
      // 17f: lload 11
      // 181: fload 16
      // 183: fload 17
      // 185: bipush 5
      // 186: anewarray 171
      // 189: dup_x1
      // 18a: swap
      // 18b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18e: bipush 4
      // 18f: swap
      // 190: aastore
      // 191: dup_x1
      // 192: swap
      // 193: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 196: bipush 3
      // 197: swap
      // 198: aastore
      // 199: dup_x2
      // 19a: dup_x2
      // 19b: pop
      // 19c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19f: bipush 2
      // 1a0: swap
      // 1a1: aastore
      // 1a2: dup_x1
      // 1a3: swap
      // 1a4: bipush 1
      // 1a5: swap
      // 1a6: aastore
      // 1a7: dup_x1
      // 1a8: swap
      // 1a9: bipush 0
      // 1aa: swap
      // 1ab: aastore
      // 1ac: ldc2_w -9077451440887514958
      // 1af: lload 5
      // 1b1: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: iload 15
      // 1b8: ifeq 1cd
      // 1bb: ifeq 1d0
      // 1be: goto 1cc
      // 1c1: ldc2_w -9073732975878640192
      // 1c4: lload 5
      // 1c6: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: athrow
      // 1cc: bipush 1
      // 1cd: goto 1d1
      // 1d0: bipush 0
      // 1d1: ldc2_w -9071848164855677732
      // 1d4: lload 5
      // 1d6: invokedynamic M (Ljava/lang/Object;ZJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 21
      // 1dd: ldc2_w -9071848164855677732
      // 1e0: lload 5
      // 1e2: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: iload 15
      // 1e9: ifeq 2d9
      // 1ec: ifeq 2c7
      // 1ef: goto 1fd
      // 1f2: ldc2_w -9073732975878640192
      // 1f5: lload 5
      // 1f7: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: athrow
      // 1fd: aload 0
      // 1fe: iload 15
      // 200: ifeq 2d6
      // 203: goto 211
      // 206: ldc2_w -9073732975878640192
      // 209: lload 5
      // 20b: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: athrow
      // 211: getfield a/II.CU Z
      // 214: ifeq 2c7
      // 217: goto 225
      // 21a: ldc2_w -9073732975878640192
      // 21d: lload 5
      // 21f: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: athrow
      // 225: iload 19
      // 227: iload 15
      // 229: ifeq 2d9
      // 22c: goto 23a
      // 22f: ldc2_w -9073732975878640192
      // 232: lload 5
      // 234: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: athrow
      // 23a: sipush 2965
      // 23d: ldc2_w 7184330793657193509
      // 240: lload 5
      // 242: lxor
      // 243: invokedynamic o (IJ)I bsm=a/II.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: if_icmpge 2c7
      // 24b: goto 259
      // 24e: ldc2_w -9073732975878640192
      // 251: lload 5
      // 253: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: athrow
      // 259: iload 18
      // 25b: aload 0
      // 25c: getfield a/II.CH [J
      // 25f: arraylength
      // 260: if_icmpne 28e
      // 263: goto 271
      // 266: ldc2_w -9073732975878640192
      // 269: lload 5
      // 26b: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: athrow
      // 271: aload 0
      // 272: aload 0
      // 273: getfield a/II.CH [J
      // 276: bipush 2
      // 277: iload 18
      // 279: imul
      // 27a: invokestatic java/util/Arrays.copyOf ([JI)[J
      // 27d: putfield a/II.CH [J
      // 280: goto 28e
      // 283: ldc2_w -9073732975878640192
      // 286: lload 5
      // 288: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: athrow
      // 28e: aload 0
      // 28f: getfield a/II.CH [J
      // 292: iload 18
      // 294: iinc 18 1
      // 297: lload 13
      // 299: aload 21
      // 29b: iload 19
      // 29d: bipush 3
      // 29e: anewarray 171
      // 2a1: dup_x1
      // 2a2: swap
      // 2a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a6: bipush 2
      // 2a7: swap
      // 2a8: aastore
      // 2a9: dup_x1
      // 2aa: swap
      // 2ab: bipush 1
      // 2ac: swap
      // 2ad: aastore
      // 2ae: dup_x2
      // 2af: dup_x2
      // 2b0: pop
      // 2b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b4: bipush 0
      // 2b5: swap
      // 2b6: aastore
      // 2b7: ldc2_w -9070645759489469976
      // 2ba: lload 5
      // 2bc: invokedynamic $ (Ljava/lang/Object;JJ)J bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: lastore
      // 2c2: iload 15
      // 2c4: ifne 304
      // 2c7: aload 0
      // 2c8: goto 2d6
      // 2cb: ldc2_w -9073732975878640192
      // 2ce: lload 5
      // 2d0: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: athrow
      // 2d6: getfield a/II.CU Z
      // 2d9: ifne 304
      // 2dc: aload 21
      // 2de: fconst_0
      // 2df: ldc2_w -9071229811670080240
      // 2e2: lload 5
      // 2e4: invokedynamic M (Ljava/lang/Object;FJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: aload 21
      // 2eb: fconst_0
      // 2ec: ldc2_w -9071274680903334833
      // 2ef: lload 5
      // 2f1: invokedynamic M (Ljava/lang/Object;FJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: goto 304
      // 2f9: ldc2_w -9073732975878640192
      // 2fc: lload 5
      // 2fe: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: athrow
      // 304: iinc 19 1
      // 307: iload 15
      // 309: ifne 09a
      // 30c: aload 0
      // 30d: getfield a/II.CU Z
      // 310: iload 15
      // 312: ifeq 36d
      // 315: ifeq 36c
      // 318: goto 326
      // 31b: ldc2_w -9073732975878640192
      // 31e: lload 5
      // 320: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: athrow
      // 326: aload 0
      // 327: lload 7
      // 329: iload 18
      // 32b: fload 16
      // 32d: fload 17
      // 32f: bipush 4
      // 330: anewarray 171
      // 333: dup_x1
      // 334: swap
      // 335: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 338: bipush 3
      // 339: swap
      // 33a: aastore
      // 33b: dup_x1
      // 33c: swap
      // 33d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 340: bipush 2
      // 341: swap
      // 342: aastore
      // 343: dup_x1
      // 344: swap
      // 345: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 348: bipush 1
      // 349: swap
      // 34a: aastore
      // 34b: dup_x2
      // 34c: dup_x2
      // 34d: pop
      // 34e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 351: bipush 0
      // 352: swap
      // 353: aastore
      // 354: ldc2_w -9071526819796865426
      // 357: lload 5
      // 359: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: goto 36c
      // 361: ldc2_w -9073732975878640192
      // 364: lload 5
      // 366: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: athrow
      // 36c: bipush 0
      // 36d: istore 19
      // 36f: iload 19
      // 371: aload 0
      // 372: ldc2_w -9070351449342606272
      // 375: lload 5
      // 377: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: if_icmpge 4df
      // 37f: aload 0
      // 380: iload 19
      // 382: ldc2_w -9071067238518628572
      // 385: lload 5
      // 387: invokedynamic £ (Ljava/lang/Object;IJJ)La/OB; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: astore 20
      // 38e: iload 15
      // 390: aload 0
      // 391: lload 9
      // 393: aload 20
      // 395: bipush 2
      // 396: anewarray 171
      // 399: dup_x1
      // 39a: swap
      // 39b: bipush 1
      // 39c: swap
      // 39d: aastore
      // 39e: dup_x2
      // 39f: dup_x2
      // 3a0: pop
      // 3a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a4: bipush 0
      // 3a5: swap
      // 3a6: aastore
      // 3a7: ldc2_w -9071413884178630263
      // 3aa: lload 5
      // 3ac: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ln; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: astore 21
      // 3b3: ifeq 4ee
      // 3b6: aload 21
      // 3b8: iload 15
      // 3ba: ifeq 3de
      // 3bd: goto 3cb
      // 3c0: ldc2_w -9073732975878640192
      // 3c3: lload 5
      // 3c5: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: athrow
      // 3cb: ifnull 4af
      // 3ce: goto 3dc
      // 3d1: ldc2_w -9073732975878640192
      // 3d4: lload 5
      // 3d6: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: athrow
      // 3dc: aload 21
      // 3de: ldc2_w -9071848164855677732
      // 3e1: lload 5
      // 3e3: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: ifeq 4af
      // 3eb: aload 0
      // 3ec: aload 20
      // 3ee: aload 21
      // 3f0: ldc2_w -9077500693111095191
      // 3f3: lload 5
      // 3f5: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fa: aload 21
      // 3fc: ldc2_w -9071229811670080240
      // 3ff: lload 5
      // 401: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: fadd
      // 407: aload 20
      // 409: ldc2_w -9073856610098295834
      // 40c: lload 5
      // 40e: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: ldc_w 0.5
      // 416: fmul
      // 417: fsub
      // 418: aload 21
      // 41a: ldc2_w -9071634389504285669
      // 41d: lload 5
      // 41f: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: aload 21
      // 426: ldc2_w -9071274680903334833
      // 429: lload 5
      // 42b: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: fadd
      // 431: aload 20
      // 433: ldc2_w -9077809617730746168
      // 436: lload 5
      // 438: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: aload 21
      // 43f: ldc2_w -9077604417811630813
      // 442: lload 5
      // 444: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 449: fmul
      // 44a: fsub
      // 44b: ldc2_w -9070400000565881329
      // 44e: lload 5
      // 450: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 455: iload 15
      // 457: aload 20
      // 459: ldc2_w -9071717856767614039
      // 45c: lload 5
      // 45e: invokedynamic £ (Ljava/lang/Object;JJ)La/Pk; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 463: fconst_1
      // 464: fconst_0
      // 465: fconst_0
      // 466: aload 21
      // 468: ldc2_w -9077219852593878568
      // 46b: lload 5
      // 46d: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 472: ldc2_w -9078013195237275923
      // 475: lload 5
      // 477: invokedynamic £ (Ljava/lang/Object;FFFFJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47c: aload 20
      // 47e: ldc2_w -9071717856767614039
      // 481: lload 5
      // 483: invokedynamic £ (Ljava/lang/Object;JJ)La/Pk; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: aload 21
      // 48a: ldc2_w -9070955520009095972
      // 48d: lload 5
      // 48f: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 494: ldc2_w -9077011998469954108
      // 497: lload 5
      // 499: invokedynamic £ (Ljava/lang/Object;FJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49e: ifne 4d7
      // 4a1: goto 4af
      // 4a4: ldc2_w -9073732975878640192
      // 4a7: lload 5
      // 4a9: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ae: athrow
      // 4af: aload 20
      // 4b1: ldc2_w -9071717856767614039
      // 4b4: lload 5
      // 4b6: invokedynamic £ (Ljava/lang/Object;JJ)La/Pk; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bb: fconst_0
      // 4bc: fconst_0
      // 4bd: fconst_0
      // 4be: fconst_1
      // 4bf: ldc2_w -9078013195237275923
      // 4c2: lload 5
      // 4c4: invokedynamic £ (Ljava/lang/Object;FFFFJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c9: goto 4d7
      // 4cc: ldc2_w -9073732975878640192
      // 4cf: lload 5
      // 4d1: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d6: athrow
      // 4d7: iinc 19 1
      // 4da: iload 15
      // 4dc: ifne 36f
      // 4df: aload 0
      // 4e0: fload 16
      // 4e2: fload 17
      // 4e4: ldc2_w -9071501017586768718
      // 4e7: lload 5
      // 4e9: invokedynamic £ (Ljava/lang/Object;FFJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ee: return
      // try (26 -> 31): 32 java/lang/IllegalArgumentException
      // try (29 -> 37): 38 java/lang/IllegalArgumentException
      // try (45 -> 50): 51 java/lang/IllegalArgumentException
      // try (48 -> 56): 57 java/lang/IllegalArgumentException
      // try (112 -> 115): 116 java/lang/IllegalArgumentException
      // try (113 -> 124): 125 java/lang/IllegalArgumentException
      // try (120 -> 133): 134 java/lang/IllegalArgumentException
      // try (129 -> 139): 140 java/lang/IllegalArgumentException
      // try (144 -> 150): 151 java/lang/IllegalArgumentException
      // try (146 -> 156): 157 java/lang/IllegalArgumentException
      // try (161 -> 202): 203 java/lang/IllegalArgumentException
      // try (210 -> 220): 221 java/lang/IllegalArgumentException
      // try (219 -> 228): 229 java/lang/IllegalArgumentException
      // try (225 -> 235): 236 java/lang/IllegalArgumentException
      // try (233 -> 243): 244 java/lang/IllegalArgumentException
      // try (240 -> 254): 255 java/lang/IllegalArgumentException
      // try (248 -> 264): 265 java/lang/IllegalArgumentException
      // try (259 -> 277): 278 java/lang/IllegalArgumentException
      // try (282 -> 316): 317 java/lang/IllegalArgumentException
      // try (322 -> 333): 334 java/lang/IllegalArgumentException
      // try (341 -> 346): 347 java/lang/IllegalArgumentException
      // try (345 -> 386): 387 java/lang/IllegalArgumentException
      // try (427 -> 431): 432 java/lang/IllegalArgumentException
      // try (428 -> 437): 438 java/lang/IllegalArgumentException
      // try (443 -> 514): 515 java/lang/IllegalArgumentException
      // try (447 -> 530): 531 java/lang/IllegalArgumentException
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
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 3
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 2
      // 020: dup
      // 021: bipush 3
      // 022: aaload
      // 023: checkcast java/lang/Float
      // 026: invokevirtual java/lang/Float.floatValue ()F
      // 029: fstore 4
      // 02b: pop
      // 02c: getstatic a/II.ab J
      // 02f: lload 5
      // 031: lxor
      // 032: lstore 5
      // 034: lload 5
      // 036: dup2
      // 037: ldc2_w 28783019128882
      // 03a: lxor
      // 03b: dup2
      // 03c: bipush 8
      // 03e: lushr
      // 03f: lstore 7
      // 041: dup2
      // 042: bipush 56
      // 044: lshl
      // 045: bipush 56
      // 047: lushr
      // 048: l2i
      // 049: istore 9
      // 04b: pop2
      // 04c: dup2
      // 04d: ldc2_w 511366250270
      // 050: lxor
      // 051: lstore 10
      // 053: dup2
      // 054: ldc2_w 38382229053080
      // 057: lxor
      // 058: lstore 12
      // 05a: dup2
      // 05b: ldc2_w 9297543414772
      // 05e: lxor
      // 05f: lstore 14
      // 061: pop2
      // 062: aload 0
      // 063: getfield a/II.CH [J
      // 066: lload 7
      // 068: dup2_x1
      // 069: pop2
      // 06a: iload 9
      // 06c: i2b
      // 06d: iload 2
      // 06e: bipush 4
      // 06f: anewarray 171
      // 072: dup_x1
      // 073: swap
      // 074: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 077: bipush 3
      // 078: swap
      // 079: aastore
      // 07a: dup_x1
      // 07b: swap
      // 07c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07f: bipush 2
      // 080: swap
      // 081: aastore
      // 082: dup_x1
      // 083: swap
      // 084: bipush 1
      // 085: swap
      // 086: aastore
      // 087: dup_x2
      // 088: dup_x2
      // 089: pop
      // 08a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08d: bipush 0
      // 08e: swap
      // 08f: aastore
      // 090: ldc2_w 4651061378564481104
      // 093: lload 5
      // 095: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w 4653022068757011025
      // 09d: lload 5
      // 09f: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: aload 0
      // 0a5: getfield a/II.C3 La/CFA;
      // 0a8: fload 3
      // 0a9: lload 10
      // 0ab: fload 4
      // 0ad: bipush 3
      // 0ae: anewarray 171
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b6: bipush 2
      // 0b7: swap
      // 0b8: aastore
      // 0b9: dup_x2
      // 0ba: dup_x2
      // 0bb: pop
      // 0bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bf: bipush 1
      // 0c0: swap
      // 0c1: aastore
      // 0c2: dup_x1
      // 0c3: swap
      // 0c4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c7: bipush 0
      // 0c8: swap
      // 0c9: aastore
      // 0ca: ldc2_w 4650627934131707030
      // 0cd: lload 5
      // 0cf: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: bipush 0
      // 0d5: istore 17
      // 0d7: istore 16
      // 0d9: iload 17
      // 0db: iload 2
      // 0dc: if_icmpge 43d
      // 0df: aload 0
      // 0e0: getfield a/II.CH [J
      // 0e3: iload 17
      // 0e5: laload
      // 0e6: sipush 22566
      // 0e9: ldc2_w 8559738021856425885
      // 0ec: lload 5
      // 0ee: lxor
      // 0ef: invokedynamic a (IJ)J bsm=a/II.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: land
      // 0f5: l2i
      // 0f6: istore 18
      // 0f8: aload 0
      // 0f9: iload 18
      // 0fb: ldc2_w 4650288705279696304
      // 0fe: lload 5
      // 100: invokedynamic £ (Ljava/lang/Object;IJJ)La/OB; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: astore 19
      // 107: aload 0
      // 108: lload 14
      // 10a: aload 19
      // 10c: bipush 2
      // 10d: anewarray 171
      // 110: dup_x1
      // 111: swap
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
      // 11e: ldc2_w 4652185129775577885
      // 121: lload 5
      // 123: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ln; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 12b: checkcast a/ln
      // 12e: astore 20
      // 130: aload 19
      // 132: ldc2_w 4649707016080460146
      // 135: lload 5
      // 137: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: aload 20
      // 13e: ldc2_w 4653063095375653708
      // 141: lload 5
      // 143: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: fmul
      // 149: fstore 21
      // 14b: aload 19
      // 14d: ldc2_w 4652526999545580124
      // 150: lload 5
      // 152: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: aload 20
      // 159: ldc2_w 4653063095375653708
      // 15c: lload 5
      // 15e: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: fmul
      // 164: fstore 22
      // 166: aload 20
      // 168: ldc2_w 4652783214238925565
      // 16b: lload 5
      // 16d: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: fload 21
      // 174: ldc_w 0.5
      // 177: fmul
      // 178: fsub
      // 179: fstore 23
      // 17b: aload 20
      // 17d: ldc2_w 4651980982004344463
      // 180: lload 5
      // 182: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: fload 22
      // 189: aload 20
      // 18b: ldc2_w 4652748898422421431
      // 18e: lload 5
      // 190: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: fmul
      // 196: fsub
      // 197: fstore 24
      // 199: fload 22
      // 19b: fconst_2
      // 19c: fadd
      // 19d: fstore 25
      // 19f: aload 20
      // 1a1: ldc2_w 4650169012911892356
      // 1a4: lload 5
      // 1a6: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: fconst_0
      // 1ac: fcmpl
      // 1ad: iload 16
      // 1af: ifne 1e8
      // 1b2: ifne 1e7
      // 1b5: aload 20
      // 1b7: ldc2_w 4650080024402052827
      // 1ba: lload 5
      // 1bc: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: fconst_0
      // 1c2: fcmpl
      // 1c3: iload 16
      // 1c5: ifne 1e8
      // 1c8: goto 1d6
      // 1cb: ldc2_w 4649864870527610708
      // 1ce: lload 5
      // 1d0: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: athrow
      // 1d6: ifeq 1eb
      // 1d9: goto 1e7
      // 1dc: ldc2_w 4649864870527610708
      // 1df: lload 5
      // 1e1: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: athrow
      // 1e7: bipush 1
      // 1e8: goto 1ec
      // 1eb: bipush 0
      // 1ec: istore 26
      // 1ee: aload 20
      // 1f0: iload 26
      // 1f2: ldc2_w 1204695565983721603
      // 1f5: lload 5
      // 1f7: lcmp
      // 1f8: ifle 2ad
      // 1fb: iload 16
      // 1fd: ifne 2ad
      // 200: ifeq 2c7
      // 203: goto 211
      // 206: ldc2_w 4649864870527610708
      // 209: lload 5
      // 20b: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: athrow
      // 211: aload 0
      // 212: fload 23
      // 214: aload 20
      // 216: ldc2_w 4650169012911892356
      // 219: lload 5
      // 21b: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: fadd
      // 221: fload 24
      // 223: aload 20
      // 225: ldc2_w 4650080024402052827
      // 228: lload 5
      // 22a: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: fadd
      // 230: fload 21
      // 232: fload 22
      // 234: lload 12
      // 236: aload 20
      // 238: aload 20
      // 23a: ldc2_w 4650169012911892356
      // 23d: lload 5
      // 23f: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: aload 20
      // 246: ldc2_w 4650080024402052827
      // 249: lload 5
      // 24b: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: bipush 8
      // 252: anewarray 171
      // 255: dup_x1
      // 256: swap
      // 257: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 25a: bipush 7
      // 25c: swap
      // 25d: aastore
      // 25e: dup_x1
      // 25f: swap
      // 260: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 263: bipush 6
      // 265: swap
      // 266: aastore
      // 267: dup_x1
      // 268: swap
      // 269: bipush 5
      // 26a: swap
      // 26b: aastore
      // 26c: dup_x2
      // 26d: dup_x2
      // 26e: pop
      // 26f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 272: bipush 4
      // 273: swap
      // 274: aastore
      // 275: dup_x1
      // 276: swap
      // 277: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 27a: bipush 3
      // 27b: swap
      // 27c: aastore
      // 27d: dup_x1
      // 27e: swap
      // 27f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 282: bipush 2
      // 283: swap
      // 284: aastore
      // 285: dup_x1
      // 286: swap
      // 287: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 28a: bipush 1
      // 28b: swap
      // 28c: aastore
      // 28d: dup_x1
      // 28e: swap
      // 28f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 292: bipush 0
      // 293: swap
      // 294: aastore
      // 295: ldc2_w 4651349303107384896
      // 298: lload 5
      // 29a: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: goto 2ad
      // 2a2: ldc2_w 4649864870527610708
      // 2a5: lload 5
      // 2a7: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: athrow
      // 2ad: iload 16
      // 2af: ifne 2c4
      // 2b2: ifeq 2c7
      // 2b5: goto 2c3
      // 2b8: ldc2_w 4649864870527610708
      // 2bb: lload 5
      // 2bd: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: athrow
      // 2c3: bipush 1
      // 2c4: goto 2c8
      // 2c7: bipush 0
      // 2c8: ldc2_w 4651777171376029256
      // 2cb: lload 5
      // 2cd: invokedynamic M (Ljava/lang/Object;ZJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: iload 26
      // 2d4: iload 16
      // 2d6: ifne 2eb
      // 2d9: ifeq 2ee
      // 2dc: goto 2ea
      // 2df: ldc2_w 4649864870527610708
      // 2e2: lload 5
      // 2e4: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: athrow
      // 2ea: bipush 1
      // 2eb: goto 2ef
      // 2ee: bipush 0
      // 2ef: istore 27
      // 2f1: iload 27
      // 2f3: bipush 4
      // 2f4: if_icmpge 42e
      // 2f7: aload 20
      // 2f9: iload 16
      // 2fb: ifne 1a1
      // 2fe: ldc2_w 4651777171376029256
      // 301: lload 5
      // 303: lconst_0
      // 304: lcmp
      // 305: ifle 180
      // 308: lload 5
      // 30a: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: lconst_1
      // 310: lload 5
      // 312: lcmp
      // 313: ifge 32e
      // 316: iload 16
      // 318: ifne 32e
      // 31b: ifne 42e
      // 31e: goto 32c
      // 321: ldc2_w 4649864870527610708
      // 324: lload 5
      // 326: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: athrow
      // 32c: iload 27
      // 32e: iload 16
      // 330: ifne 39d
      // 333: tableswitch 104 0 2 36 51 77
      // 34c: ldc2_w 4649864870527610708
      // 34f: lload 5
      // 351: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: athrow
      // 357: fconst_0
      // 358: goto 3b6
      // 35b: ldc2_w 4649864870527610708
      // 35e: lload 5
      // 360: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: athrow
      // 366: iload 26
      // 368: ifeq 37a
      // 36b: fconst_0
      // 36c: goto 3b6
      // 36f: ldc2_w 4649864870527610708
      // 372: lload 5
      // 374: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: athrow
      // 37a: fload 25
      // 37c: fneg
      // 37d: goto 3b6
      // 380: iload 26
      // 382: ifeq 396
      // 385: fload 25
      // 387: fneg
      // 388: goto 3b6
      // 38b: ldc2_w 4649864870527610708
      // 38e: lload 5
      // 390: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 395: athrow
      // 396: fload 25
      // 398: goto 3b6
      // 39b: iload 26
      // 39d: ifeq 3b0
      // 3a0: fload 25
      // 3a2: goto 3b6
      // 3a5: ldc2_w 4649864870527610708
      // 3a8: lload 5
      // 3aa: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3af: athrow
      // 3b0: ldc_w -2.0
      // 3b3: fload 25
      // 3b5: fmul
      // 3b6: fstore 28
      // 3b8: iload 16
      // 3ba: aload 20
      // 3bc: aload 0
      // 3bd: fload 23
      // 3bf: fload 24
      // 3c1: fload 28
      // 3c3: fadd
      // 3c4: fload 21
      // 3c6: fload 22
      // 3c8: lload 12
      // 3ca: aload 20
      // 3cc: fconst_0
      // 3cd: fload 28
      // 3cf: bipush 8
      // 3d1: anewarray 171
      // 3d4: dup_x1
      // 3d5: swap
      // 3d6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3d9: bipush 7
      // 3db: swap
      // 3dc: aastore
      // 3dd: dup_x1
      // 3de: swap
      // 3df: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3e2: bipush 6
      // 3e4: swap
      // 3e5: aastore
      // 3e6: dup_x1
      // 3e7: swap
      // 3e8: bipush 5
      // 3e9: swap
      // 3ea: aastore
      // 3eb: dup_x2
      // 3ec: dup_x2
      // 3ed: pop
      // 3ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f1: bipush 4
      // 3f2: swap
      // 3f3: aastore
      // 3f4: dup_x1
      // 3f5: swap
      // 3f6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3f9: bipush 3
      // 3fa: swap
      // 3fb: aastore
      // 3fc: dup_x1
      // 3fd: swap
      // 3fe: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 401: bipush 2
      // 402: swap
      // 403: aastore
      // 404: dup_x1
      // 405: swap
      // 406: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 409: bipush 1
      // 40a: swap
      // 40b: aastore
      // 40c: dup_x1
      // 40d: swap
      // 40e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 411: bipush 0
      // 412: swap
      // 413: aastore
      // 414: ldc2_w 4651349303107384896
      // 417: lload 5
      // 419: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41e: ldc2_w 4651777171376029256
      // 421: lload 5
      // 423: invokedynamic M (Ljava/lang/Object;ZJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: iinc 27 1
      // 42b: ifeq 2f1
      // 42e: iinc 17 1
      // 431: lload 5
      // 433: lconst_0
      // 434: lcmp
      // 435: ifle 1ee
      // 438: iload 16
      // 43a: ifeq 0d9
      // 43d: return
      // try (228 -> 237): 238 java/lang/IllegalArgumentException
      // try (229 -> 243): 244 java/lang/IllegalArgumentException
      // try (252 -> 261): 262 java/lang/IllegalArgumentException
      // try (260 -> 344): 345 java/lang/IllegalArgumentException
      // try (349 -> 352): 353 java/lang/IllegalArgumentException
      // try (360 -> 367): 368 java/lang/IllegalArgumentException
      // try (382 -> 396): 397 java/lang/IllegalArgumentException
      // try (402 -> 405): 405 java/lang/IllegalArgumentException
      // try (404 -> 411): 411 java/lang/IllegalArgumentException
      // try (415 -> 419): 419 java/lang/IllegalArgumentException
      // try (426 -> 431): 431 java/lang/IllegalArgumentException
      // try (438 -> 441): 441 java/lang/IllegalArgumentException
   }

   private boolean v(Object[] var1) {
      float var3 = (Float)var1[3];
      float var4 = (Float)var1[0];
      float var9 = (Float)var1[2];
      float var8 = (Float)var1[1];
      ln var10 = (ln)var1[5];
      long var5 = (Long)var1[4];
      var5 = ab ^ var5;
      long var11 = var5 ^ 101580484972372L;
      long var13 = var5 ^ 14567675206385L;
      int var19 = e<"$">(-1617919221400587448L, var5);
      CFA var10000 = this.C3;
      float var10001 = var4;
      float var10002 = var8;
      float var10003 = var4 + var9;
      float var10004 = var8;
      float var10005 = var3;
      if (var19 == 0) {
         var10004 = var8 + var3;
         long var15 = this.Cr;
         float var17 = var10004;
         float var18 = var10003;
         if (var5 > -1802005455832593568L) {
            try {
               Object[] var10008 = new Object[]{null, null, null, null, null, var15};
               var10008[4] = var17;
               var10008[3] = var18;
               var10008[2] = var11;
               var10008[1] = var10002;
               var10008[0] = var10001;
               if (e<"£">(var10000, var10008, -1615445402064319896L, var5)) {
                  return false;
               }
            } catch (IllegalArgumentException var20) {
               throw e<"$">(var20, -1612703630028634547L, var5);
            }

            var10000 = this.C3;
            var10001 = var4;
            var10002 = var8;
         }

         var10003 = var4 + var9;
         var10004 = var8;
         var10005 = var3;
      }

      float var22 = var10004 + var10005;
      float var16 = var10003;
      float var23 = var10002;
      float var24 = var10001;
      Object[] var10007 = new Object[]{null, null, null, null, var22};
      var10007[3] = var16;
      var10007[2] = var23;
      var10007[1] = var24;
      var10007[0] = var13;
      e<"£">(var10000, var10007, -1616170939110643295L, var5);
      e<"M">(var10, (Float)var1[6], -1616337115232022883L, var5);
      e<"M">(var10, (Float)var1[7], -1616437379941568574L, var5);
      return true;
   }

   private static void q(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast [J
      // 011: astore 1
      // 012: dup
      // 013: bipush 3
      // 014: aaload
      // 015: checkcast java/lang/Integer
      // 018: invokevirtual java/lang/Integer.intValue ()I
      // 01b: istore 5
      // 01d: dup
      // 01e: bipush 2
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 2
      // 027: pop
      // 028: lload 3
      // 029: bipush 8
      // 02b: lshl
      // 02c: iload 2
      // 02d: i2l
      // 02e: bipush 56
      // 030: lshl
      // 031: bipush 56
      // 033: lushr
      // 034: lor
      // 035: getstatic a/II.ab J
      // 038: lxor
      // 039: lstore 6
      // 03b: lload 6
      // 03d: dup2
      // 03e: ldc2_w 119389330987942
      // 041: lxor
      // 042: lstore 8
      // 044: pop2
      // 045: ldc2_w 5702058296503277026
      // 048: lload 6
      // 04a: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: iload 5
      // 051: bipush 2
      // 052: idiv
      // 053: bipush 1
      // 054: isub
      // 055: istore 11
      // 057: istore 10
      // 059: iload 11
      // 05b: iflt 0b8
      // 05e: iload 10
      // 060: lload 3
      // 061: ldc2_w -233116919965105498
      // 064: lcmp
      // 065: iflt 0c0
      // 068: ifne 0be
      // 06b: aload 1
      // 06c: lload 8
      // 06e: iload 11
      // 070: iload 5
      // 072: bipush 4
      // 073: anewarray 171
      // 076: dup_x1
      // 077: swap
      // 078: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07b: bipush 3
      // 07c: swap
      // 07d: aastore
      // 07e: dup_x1
      // 07f: swap
      // 080: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 083: bipush 2
      // 084: swap
      // 085: aastore
      // 086: dup_x2
      // 087: dup_x2
      // 088: pop
      // 089: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08c: bipush 1
      // 08d: swap
      // 08e: aastore
      // 08f: dup_x1
      // 090: swap
      // 091: bipush 0
      // 092: swap
      // 093: aastore
      // 094: ldc2_w 5709737734495444504
      // 097: lload 6
      // 099: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: iload 10
      // 0a0: iinc 11 -1
      // 0a3: ifeq 059
      // 0a6: iload 2
      // 0a7: ifge 05e
      // 0aa: goto 0b8
      // 0ad: ldc2_w 5707395890716123367
      // 0b0: lload 6
      // 0b2: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: iload 5
      // 0ba: bipush 1
      // 0bb: isub
      // 0bc: istore 11
      // 0be: iload 11
      // 0c0: ifle 10f
      // 0c3: aload 1
      // 0c4: bipush 0
      // 0c5: laload
      // 0c6: lstore 12
      // 0c8: iload 10
      // 0ca: aload 1
      // 0cb: bipush 0
      // 0cc: aload 1
      // 0cd: iload 11
      // 0cf: laload
      // 0d0: lastore
      // 0d1: aload 1
      // 0d2: iload 11
      // 0d4: lload 12
      // 0d6: lastore
      // 0d7: aload 1
      // 0d8: lload 8
      // 0da: bipush 0
      // 0db: iload 11
      // 0dd: bipush 4
      // 0de: anewarray 171
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e6: bipush 3
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ee: bipush 2
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 1
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: bipush 0
      // 0fd: swap
      // 0fe: aastore
      // 0ff: ldc2_w 5709737734495444504
      // 102: lload 6
      // 104: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: iinc 11 -1
      // 10c: ifeq 0be
      // 10f: lconst_0
      // 110: lload 3
      // 111: lcmp
      // 112: ifgt 0c3
      // 115: return
      // try (56 -> 98): 101 java/lang/IllegalArgumentException
   }

   private static void n(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast [J
      // 011: astore 4
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 5
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast java/lang/Long
      // 024: invokevirtual java/lang/Long.longValue ()J
      // 027: lstore 1
      // 028: pop
      // 029: getstatic a/II.ab J
      // 02c: lload 1
      // 02d: lxor
      // 02e: lstore 1
      // 02f: ldc2_w -2087791901077390907
      // 032: lload 1
      // 033: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: iload 3
      // 039: istore 7
      // 03b: istore 6
      // 03d: aload 4
      // 03f: iload 7
      // 041: laload
      // 042: lstore 8
      // 044: bipush 2
      // 045: iload 7
      // 047: imul
      // 048: bipush 1
      // 049: iadd
      // 04a: iload 5
      // 04c: if_icmpge 124
      // 04f: bipush 2
      // 050: iload 7
      // 052: imul
      // 053: bipush 1
      // 054: iadd
      // 055: istore 10
      // 057: lload 1
      // 058: lconst_0
      // 059: lcmp
      // 05a: ifle 062
      // 05d: iload 6
      // 05f: ifne 131
      // 062: iload 10
      // 064: lconst_0
      // 065: lload 1
      // 066: lcmp
      // 067: ifgt 0ef
      // 06a: iload 6
      // 06c: ifne 0ef
      // 06f: goto 07c
      // 072: ldc2_w -2084087120286905152
      // 075: lload 1
      // 076: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: bipush 1
      // 07d: iadd
      // 07e: iload 5
      // 080: if_icmpge 0cf
      // 083: goto 090
      // 086: ldc2_w -2084087120286905152
      // 089: lload 1
      // 08a: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: aload 4
      // 092: iload 10
      // 094: bipush 1
      // 095: iadd
      // 096: iload 6
      // 098: ifne 0eb
      // 09b: goto 0a8
      // 09e: ldc2_w -2084087120286905152
      // 0a1: lload 1
      // 0a2: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: laload
      // 0a9: aload 4
      // 0ab: iload 10
      // 0ad: laload
      // 0ae: lcmp
      // 0af: ifle 0cf
      // 0b2: goto 0bf
      // 0b5: ldc2_w -2084087120286905152
      // 0b8: lload 1
      // 0b9: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: iinc 10 1
      // 0c2: goto 0cf
      // 0c5: ldc2_w -2084087120286905152
      // 0c8: lload 1
      // 0c9: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 4
      // 0d1: iload 6
      // 0d3: lload 1
      // 0d4: lconst_0
      // 0d5: lcmp
      // 0d6: iflt 115
      // 0d9: ifne 113
      // 0dc: iload 10
      // 0de: goto 0eb
      // 0e1: ldc2_w -2084087120286905152
      // 0e4: lload 1
      // 0e5: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: laload
      // 0ec: lload 8
      // 0ee: lcmp
      // 0ef: ifgt 104
      // 0f2: iload 6
      // 0f4: ifeq 124
      // 0f7: goto 104
      // 0fa: ldc2_w -2084087120286905152
      // 0fd: lload 1
      // 0fe: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 4
      // 106: goto 113
      // 109: ldc2_w -2084087120286905152
      // 10c: lload 1
      // 10d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: iload 7
      // 115: aload 4
      // 117: iload 10
      // 119: laload
      // 11a: lastore
      // 11b: iload 6
      // 11d: iload 10
      // 11f: istore 7
      // 121: ifeq 044
      // 124: lload 1
      // 125: lconst_0
      // 126: lcmp
      // 127: ifle 131
      // 12a: aload 4
      // 12c: iload 7
      // 12e: lload 8
      // 130: lastore
      // 131: return
      // try (56 -> 65): 66 java/lang/IllegalArgumentException
      // try (58 -> 74): 75 java/lang/IllegalArgumentException
      // try (70 -> 85): 86 java/lang/IllegalArgumentException
      // try (79 -> 96): 97 java/lang/IllegalArgumentException
      // try (90 -> 102): 103 java/lang/IllegalArgumentException
      // try (107 -> 115): 116 java/lang/IllegalArgumentException
      // try (123 -> 126): 127 java/lang/IllegalArgumentException
      // try (124 -> 132): 133 java/lang/IllegalArgumentException
   }

   private static long t(Object[] var0) {
      int var4 = (Integer)var0[2];
      ln var1 = (ln)var0[1];
      long var2 = (Long)var0[0];
      var2 = ab ^ var2;
      long var5 = b<"o">(2656, 5814294602274411820L ^ var2) - e<"z">(var1, 4824555746078545756L, var2);
      long var7 = Math.min(d<"a">(2445, 1266472067344688208L ^ var2), (long)(e<"z">(var1, 4823404140393327001L, var2) * 100.0));
      return var5 << b<"o">(27307, 2637173158312670693L ^ var2) | var7 << b<"o">(23158, 5099281716330743101L ^ var2) | var4;
   }

   private static boolean i(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/ln
      // 007: astore 3
      // 008: dup
      // 009: bipush 4
      // 00a: aaload
      // 00b: checkcast java/lang/Float
      // 00e: invokevirtual java/lang/Float.floatValue ()F
      // 011: fstore 5
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Float
      // 019: invokevirtual java/lang/Float.floatValue ()F
      // 01c: fstore 4
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast a/OB
      // 024: astore 6
      // 026: dup
      // 027: bipush 2
      // 028: aaload
      // 029: checkcast java/lang/Long
      // 02c: invokevirtual java/lang/Long.longValue ()J
      // 02f: lstore 1
      // 030: pop
      // 031: getstatic a/II.ab J
      // 034: lload 1
      // 035: lxor
      // 036: lstore 1
      // 037: ldc2_w -6063597439596334822
      // 03a: lload 1
      // 03b: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: aload 6
      // 042: ldc2_w -6067457765315780039
      // 045: lload 1
      // 046: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: aload 3
      // 04c: ldc2_w -6064065489042374649
      // 04f: lload 1
      // 050: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: fmul
      // 056: ldc_w 0.5
      // 059: fmul
      // 05a: fstore 8
      // 05c: aload 6
      // 05e: ldc2_w -6063529491863379689
      // 061: lload 1
      // 062: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: aload 3
      // 068: ldc2_w -6064065489042374649
      // 06b: lload 1
      // 06c: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: fmul
      // 072: fstore 9
      // 074: istore 7
      // 076: aload 3
      // 077: ldc2_w -6069668517776912956
      // 07a: lload 1
      // 07b: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: fload 9
      // 082: aload 3
      // 083: ldc2_w -6063253767380656900
      // 086: lload 1
      // 087: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: fmul
      // 08d: fsub
      // 08e: fstore 10
      // 090: aload 3
      // 091: ldc2_w -6063783515996526154
      // 094: lload 1
      // 095: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: fload 8
      // 09c: iload 7
      // 09e: ifne 0e8
      // 0a1: fadd
      // 0a2: fconst_0
      // 0a3: fcmpl
      // 0a4: iflt 140
      // 0a7: goto 0b4
      // 0aa: ldc2_w -6067263643024014305
      // 0ad: lload 1
      // 0ae: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 3
      // 0b5: ldc2_w -6063783515996526154
      // 0b8: lload 1
      // 0b9: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: lload 1
      // 0bf: lconst_1
      // 0c0: lcmp
      // 0c1: ifle 0fe
      // 0c4: iload 7
      // 0c6: ifne 0fe
      // 0c9: goto 0d6
      // 0cc: ldc2_w -6067263643024014305
      // 0cf: lload 1
      // 0d0: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: fload 8
      // 0d8: fsub
      // 0d9: fload 4
      // 0db: goto 0e8
      // 0de: ldc2_w -6067263643024014305
      // 0e1: lload 1
      // 0e2: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: fcmpg
      // 0e9: ifgt 140
      // 0ec: fload 10
      // 0ee: fload 9
      // 0f0: fadd
      // 0f1: goto 0fe
      // 0f4: ldc2_w -6067263643024014305
      // 0f7: lload 1
      // 0f8: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: iload 7
      // 100: ifne 124
      // 103: fconst_0
      // 104: fcmpl
      // 105: iflt 140
      // 108: goto 115
      // 10b: ldc2_w -6067263643024014305
      // 10e: lload 1
      // 10f: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: fload 10
      // 117: goto 124
      // 11a: ldc2_w -6067263643024014305
      // 11d: lload 1
      // 11e: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: fload 5
      // 126: fcmpg
      // 127: iload 7
      // 129: ifne 13d
      // 12c: ifgt 140
      // 12f: goto 13c
      // 132: ldc2_w -6067263643024014305
      // 135: lload 1
      // 136: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: bipush 1
      // 13d: goto 141
      // 140: bipush 0
      // 141: ireturn
      // try (72 -> 83): 84 java/lang/IllegalArgumentException
      // try (79 -> 98): 99 java/lang/IllegalArgumentException
      // try (88 -> 106): 107 java/lang/IllegalArgumentException
      // try (111 -> 116): 117 java/lang/IllegalArgumentException
      // try (121 -> 126): 127 java/lang/IllegalArgumentException
      // try (123 -> 132): 133 java/lang/IllegalArgumentException
      // try (137 -> 142): 143 java/lang/IllegalArgumentException
   }

   private ln q(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 6
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 4
      // 017: dup
      // 018: bipush 4
      // 019: aaload
      // 01a: checkcast java/lang/Long
      // 01d: invokevirtual java/lang/Long.longValue ()J
      // 020: lstore 8
      // 022: dup
      // 023: bipush 0
      // 024: aaload
      // 025: checkcast a/OB
      // 028: astore 10
      // 02a: dup
      // 02b: bipush 1
      // 02c: aaload
      // 02d: checkcast java/lang/Double
      // 030: invokevirtual java/lang/Double.doubleValue ()D
      // 033: dstore 2
      // 034: pop
      // 035: getstatic a/II.ab J
      // 038: lload 8
      // 03a: lxor
      // 03b: lstore 8
      // 03d: lload 8
      // 03f: dup2
      // 040: ldc2_w 110630261805156
      // 043: lxor
      // 044: lstore 11
      // 046: dup2
      // 047: ldc2_w 62335291400759
      // 04a: lxor
      // 04b: lstore 13
      // 04d: pop2
      // 04e: ldc2_w 5981052562014397204
      // 051: lload 8
      // 053: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: istore 15
      // 05a: aload 10
      // 05c: iload 15
      // 05e: ifeq 08d
      // 061: ldc2_w 5981904652526086779
      // 064: lload 8
      // 066: invokedynamic £ (Ljava/lang/Object;JJ)La/OB; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: aload 0
      // 06c: if_acmpne 0ad
      // 06f: goto 07d
      // 072: ldc2_w 5987482500294556868
      // 075: lload 8
      // 077: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 10
      // 07f: goto 08d
      // 082: ldc2_w 5987482500294556868
      // 085: lload 8
      // 087: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: ldc2_w 5981110693659539166
      // 090: lload 8
      // 092: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: iload 15
      // 099: ifeq 0ea
      // 09c: ifeq 0cc
      // 09f: goto 0ad
      // 0a2: ldc2_w 5987482500294556868
      // 0a5: lload 8
      // 0a7: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: new java/lang/IllegalArgumentException
      // 0b0: dup
      // 0b1: aload 10
      // 0b3: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0b6: aload 0
      // 0b7: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0ba: pop
      // 0bb: pop
      // 0bc: aconst_null
      // 0bd: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0c0: athrow
      // 0c1: ldc2_w 5987482500294556868
      // 0c4: lload 8
      // 0c6: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: dload 2
      // 0cd: lload 8
      // 0cf: lconst_0
      // 0d0: lcmp
      // 0d1: ifle 0ef
      // 0d4: iload 15
      // 0d6: ifeq 0ef
      // 0d9: invokestatic java/lang/Double.isFinite (D)Z
      // 0dc: goto 0ea
      // 0df: ldc2_w 5987482500294556868
      // 0e2: lload 8
      // 0e4: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: ifeq 11e
      // 0ed: dload 4
      // 0ef: iload 15
      // 0f1: ifeq 118
      // 0f4: invokestatic java/lang/Double.isFinite (D)Z
      // 0f7: ifeq 11e
      // 0fa: goto 108
      // 0fd: ldc2_w 5987482500294556868
      // 100: lload 8
      // 102: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: dload 6
      // 10a: goto 118
      // 10d: ldc2_w 5987482500294556868
      // 110: lload 8
      // 112: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: invokestatic java/lang/Double.isFinite (D)Z
      // 11b: ifne 13a
      // 11e: new java/lang/IllegalArgumentException
      // 121: dup
      // 122: dload 2
      // 123: dload 4
      // 125: dload 6
      // 127: pop2
      // 128: pop2
      // 129: pop2
      // 12a: aconst_null
      // 12b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 12e: athrow
      // 12f: ldc2_w 5987482500294556868
      // 132: lload 8
      // 134: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 0
      // 13b: lload 11
      // 13d: aload 10
      // 13f: bipush 2
      // 140: anewarray 171
      // 143: dup_x1
      // 144: swap
      // 145: bipush 1
      // 146: swap
      // 147: aastore
      // 148: dup_x2
      // 149: dup_x2
      // 14a: pop
      // 14b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14e: bipush 0
      // 14f: swap
      // 150: aastore
      // 151: ldc2_w 5989661408257747085
      // 154: lload 8
      // 156: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ln; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: astore 16
      // 15d: aload 16
      // 15f: iload 15
      // 161: ifeq 1c1
      // 164: ifnonnull 1bf
      // 167: goto 175
      // 16a: ldc2_w 5987482500294556868
      // 16d: lload 8
      // 16f: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: new a/ln
      // 178: dup
      // 179: lload 13
      // 17b: invokespecial a/ln.<init> (J)V
      // 17e: astore 16
      // 180: aload 0
      // 181: aload 10
      // 183: aload 16
      // 185: ldc2_w 5988048161458611594
      // 188: lload 8
      // 18a: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: aload 10
      // 191: ldc2_w 5989392637292032685
      // 194: lload 8
      // 196: invokedynamic £ (Ljava/lang/Object;JJ)La/Pk; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: ldc_w 0.5
      // 19e: ldc2_w 5980964678047553153
      // 1a1: lload 8
      // 1a3: invokedynamic £ (Ljava/lang/Object;FJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: aload 10
      // 1aa: ldc2_w 5989392637292032685
      // 1ad: lload 8
      // 1af: invokedynamic £ (Ljava/lang/Object;JJ)La/Pk; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: fconst_1
      // 1b5: ldc2_w 5987728164094143048
      // 1b8: lload 8
      // 1ba: invokedynamic £ (Ljava/lang/Object;FJJ)V bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: aload 16
      // 1c1: areturn
      // try (49 -> 57): 58 java/lang/IllegalArgumentException
      // try (52 -> 63): 64 java/lang/IllegalArgumentException
      // try (68 -> 74): 75 java/lang/IllegalArgumentException
      // try (73 -> 90): 90 java/lang/IllegalArgumentException
      // try (94 -> 102): 103 java/lang/IllegalArgumentException
      // try (109 -> 113): 114 java/lang/IllegalArgumentException
      // try (111 -> 119): 120 java/lang/IllegalArgumentException
      // try (124 -> 137): 137 java/lang/IllegalArgumentException
      // try (162 -> 166): 167 java/lang/IllegalArgumentException
   }

   private @Nullable ln Q(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/II.ab J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w -799435568566948316
      // 15: lload 3
      // 16: invokedynamic $ (JJ)I bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: aload 1
      // 1d: bipush 1
      // 1e: aaload
      // 1f: checkcast a/OB
      // 22: ldc2_w -794804746737485842
      // 25: lload 3
      // 26: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 7
      // 2d: istore 5
      // 2f: aload 7
      // 31: iload 5
      // 33: ifne 58
      // 36: instanceof a/ln
      // 39: ifeq 62
      // 3c: goto 49
      // 3f: ldc2_w -796385018635347167
      // 42: lload 3
      // 43: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 7
      // 4b: goto 58
      // 4e: ldc2_w -796385018635347167
      // 51: lload 3
      // 52: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/II.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: checkcast a/ln
      // 5b: astore 6
      // 5d: aload 6
      // 5f: goto 63
      // 62: aconst_null
      // 63: areturn
      // try (25 -> 30): 31 java/lang/IllegalArgumentException
      // try (28 -> 36): 37 java/lang/IllegalArgumentException
   }

   static {
      c();
      long var11 = ab ^ 82737051286950L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[9];
      int var16 = 0;
      String var17 = ">\u0096âE®\n\u0018å,hÎX\bæ^\u0099çó\u0097BóÒÀh¤±~\u0011(YÑ\u0019(¸Ù||xÁbM®6Á°\u009fÅ\b\u008a\u0017àØ¶\u009e\u0004t";
      int var18 = ">\u0096âE®\n\u0018å,hÎX\bæ^\u0099çó\u0097BóÒÀh¤±~\u0011(YÑ\u0019(¸Ù||xÁbM®6Á°\u009fÅ\b\u008a\u0017àØ¶\u009e\u0004t".length();
      byte var15 = 0;

      label41:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var25 = var19;
         var10001 = var16++;
         long var31 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var21 = var31;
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
            long var38 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var15 >= var18) {
                     bb = var19;
                     db = new ConcurrentHashMap();
                     CO = b<"o">(11879, var11 ^ 1491975813696272875L);
                     Cj = b<"o">(22467, var11 ^ 4349360697677201481L);
                     Cc = b<"o">(21043, var11 ^ 7426801004799215037L);
                     kb = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "sq{\\7\u0002táÅ«B\n\u0083\u008dD\r×·|±\u00014ñé";
                     int var5 = "sq{\\7\u0002táÅ«B\n\u0083\u008dD\r×·|±\u00014ñé".length();
                     byte var2 = 0;

                     do {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                        var29 = var3++;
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
                        var38 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var37 = -1;
                        var6[var29] = var38;
                     } while (var2 < var5);

                     gb = var6;
                     ib = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var15 < var18) {
                     continue label41;
                  }

                  var17 = "ÖÏ\u0011\nHý#ü2æ\u001c0;\u001f\u001fV";
                  var18 = "ÖÏ\u0011\nHý#ü2æ\u001c0;\u001f\u001fV".length();
                  var15 = 0;
            }

            byte var28 = var15;
            var15 += 8;
            var20 = var17.substring(var28, var15).getBytes("ISO-8859-1");
            var25 = var19;
            var10001 = var16++;
            var31 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var34 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23980;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = db.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])eb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/II", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = db.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/II" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12091;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = ib.get(var14);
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
      long var5 = gb[var3];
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
      Object[] var9 = (Object[])kb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            kb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/II", var15);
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
      var10000 = ib.putIfAbsent(var14, var17);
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

   private static long d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = d(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/II" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (mb[var4] != null) {
         return var4;
      }

      Object var5 = lb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 56;
         case 1 -> 25;
         case 2 -> 1;
         case 3 -> 63;
         case 4 -> 60;
         case 5 -> 51;
         case 6 -> 35;
         case 7 -> 28;
         case 8 -> 39;
         case 9 -> 7;
         case 10 -> 53;
         case 11 -> 48;
         case 12 -> 26;
         case 13 -> 21;
         case 14 -> 54;
         case 15 -> 61;
         case 16 -> 10;
         case 17 -> 6;
         case 18 -> 58;
         case 19 -> 17;
         case 20 -> 59;
         case 21 -> 12;
         case 22 -> 4;
         case 23 -> 32;
         case 24 -> 11;
         case 25 -> 5;
         case 26 -> 45;
         case 27 -> 3;
         case 28 -> 40;
         case 29 -> 13;
         case 30 -> 31;
         case 31 -> 16;
         case 32 -> 19;
         case 33 -> 36;
         case 34 -> 33;
         case 35 -> 8;
         case 36 -> 49;
         case 37 -> 42;
         case 38 -> 14;
         case 39 -> 46;
         case 40 -> 2;
         case 41 -> 43;
         case 42 -> 18;
         case 43 -> 38;
         case 44 -> 55;
         case 45 -> 62;
         case 46 -> 29;
         case 47 -> 41;
         case 48 -> 50;
         case 49 -> 30;
         case 50 -> 24;
         case 51 -> 9;
         case 52 -> 22;
         case 53 -> 15;
         case 54 -> 52;
         case 55 -> 20;
         case 56 -> 34;
         case 57 -> 47;
         case 58 -> 37;
         case 59 -> 27;
         case 60 -> 57;
         case 61 -> 0;
         case 62 -> 23;
         default -> 44;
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

      mb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      lb[0] = "f\"/.";
      lb[1] = float.class;
      mb[1] = "java/lang/Float";
      lb[2] = "\u0011H\u0006\n";
      lb[3] = "mzwcy\u0013fuf,\u001e\u0013k~fc;>u|to2\u0011s^ya2\u000fsrnl";
      lb[4] = "&\"@.";
      lb[5] = "eeYy";
      lb[6] = int.class;
      mb[6] = "java/lang/Integer";
      lb[7] = "PJY\u000e\t_%jR\u0001\u0018\u0010DdY\n\u001cJ0";
      lb[8] = void.class;
      mb[8] = "java/lang/Void";
      lb[9] = "h6X5D/\u001d\u0016S:U`|\u0018X1Q:\b";
      lb[10] = boolean.class;
      mb[10] = "java/lang/Boolean";
      lb[11] = "Up\u0017u\u0000\u0007 P\u001cz\u0011HA^\u0017q\u0015\u00125";
      lb[12] = "+\u0002c[";
      lb[13] = "\u0010U<924\u001bZ-vS:\u0010Q),";
      lb[14] = "\u0007LBx";
      lb[15] = "XD_\b\u0004R-dT\u0007\u0015\u001dLj_\f\u0011G8";
      lb[16] = "*\u0005sj;\u001c_%xe*S>+sn.\tJ";
      lb[17] = long.class;
      mb[17] = "java/lang/Long";
      lb[18] = "1`T,llD@_#}#%NT(yyQ";
      lb[19] = "\u000fkp\u0011<zzK{\u001e-5\u001bEp\u0015)oo";
      lb[20] = "-(G\u0006p\u0001X\bL\taN9\u0006G\u0002e\u0014M";
      lb[21] = "\u0006Oa\u0000E";
      lb[22] = "_Q\u001d\u0012\u0005$*q\u0016\u001d\u0014kK\u007f\u001d\u0016\u00101?";
      lb[23] = "\r\u0006}#[Gx&v,J\b\u0019(}'NRm";
      lb[24] = "u\u001d_[:\n\u0000=TT+Ea3__/\u001f\u0015";
      lb[25] = "Z{y',#/[r(=lNUy#96:";
      lb[26] = "\u000f\u001ba\u0005V\u0019z;j\nGV\u001b5a\u0001C\fo";
      lb[27] = "\u0004&=oBVq\u00066`S\u0019\u0010\b=kWCd";
      lb[28] = double.class;
      mb[28] = "java/lang/Double";
      lb[29] = " w<\u001aE2rugv$[kr*KFfnj?v";
      lb[30] = "\u0005Uy%%\u0014B\u0016i1G1>Pt.*\b\u0004\u0017k-}";
      lb[31] = "#b\u000f\u0014&\u000eei\u0013\u000bO]\u001a4D\u0011q\bfq\u0011\n74 5\u001dMsHe`\u0006\u000bO";
      lb[32] = "RVm:'p\u0015\u0015}.E~i\u0017i/x.T\u0012q:";
      lb[33] = "S |\u001ft,\u0014cl\u000b\u00164h%q\u0014{0Rbn\u0017,";
      lb[34] = "\u001e\u001a\u000b<\u0011!S\u000f\byh\t.\u001f\n|Ut\u0013\u001a\u0012ihp\u0010\u0005\u0013x\u0010<\u0016\u0003\u0001\u0000";
      lb[35] = "\u0003.y?R\u0002Dmi+0\t8o}*\r\\\u0005je?";
      lb[36] = "Q%PLR\u007f\u0016f@X0^jdTY\r!WaLL";
      lb[37] = "x\u0006COH->\r_P!TAV\f\u0012\u001dt=RLN\u0010\u0017p\u0014YD\u0018~\"\u0016\u0002(";
      lb[38] = "\u0004)BK[2CjR_9\r?,O@T.\u0005kPC\u0003";
      lb[39] = "=7\u000e\u0010?9{<\u0012\u000fVq\u0004j\u0000\u001d::m8\u0002FV24fEF.ik1\u0019wh=d9\u0006\u000f$;b+~";
      lb[40] = "5\u0013\u001cKgL=\u000f\u0019P\u0016%X\rOIq\u0013;\u0012\u0018]stfQDRn\f*WB@\u0016";
      lb[41] = "\u000f2#!+\u0018Hq35I\u00014k71.\u001bWt`%,|\n7<*1\u0004F1:8I";
      lb[42] = "?BA]]\u001ax\u0001QI?\u0006\u0004\u0003EH\u0002D9\u0006]]";
      lb[43] = "_\u0011\u0004#\u0014x\u0019\u001a\u0018<}>f\u001f\u001f=\u001a%\u0005\u0000H)\u0018B\rF\u0010y\u001e#]\u0005\u000f.}";
      lb[44] = ")'dC`Fo,x\\\t=\u0010zjNeEy(h\u0015\t\u0006k7)\u001e4\u0003s\"\u0014^r\u0000-q)[j\u0015\u0010u*Dk\u0004h9,By|";
      lb[45] = "^\nOk\u0018)V\u0016JpiK3\u0014\u001ci\u000evP\u000bK}\f\u0011\rH\u0017r\u0011iAN\u0011`i";
      lb[46] = "!\u0015r\u0016A\u001dg\u001en\t(^\u0018\u001bi\bO@{\u0004>\u001cM'&Gb\u0013P_jAd\u0001(";
      lb[47] = "\u000b\nh\tmfM\u0001t\u0016\u0004,2Z'T8?N^g\b5\\";
      lb[48] = ".\u007f\u0016Sa\u001ci<\u0006G\u0003\u0001\u0015z\u001bXn\u0000/=\u0004[9";
      lb[49] = "\"H~\u0017A\u0002dCb\b(A\u001bFe\tO_xY2\u001dM8 \u001fq\u0019J\\g\\a\r(";
      lb[50] = "SE/\u0000;\u001f\u0015N3\u001fR[jK4\u001e5B\tTc\n7%T[=\n*\u001f\u0013D>]R";
      lb[51] = "(5dp\\\u0011ovtd>%\u0013lp`Y\u0012ps't[u-0{{F\ra6}i>";
      lb[52] = "c\u0001>77Y%\n\"(^8Z\\0:2Z3\u000e2a^RjPua&\t5\u0007)P";
      lb[53] = "\\_Kin\u0000\u001aTWv\u0007Ye\u0003Dt;C\nNQw~:";
      lb[54] = "'\u0019]\u0004Z}/\u0005X\u001f+<J\u0007\u000e\u0006L\")\u0018Y\u0012NEt\u0017\u0007\u0012S\u007f3\b\u0004E+";
      lb[55] = "\u001e\u0003%M\u0018\u0012S\u0016&\ba\u0017.B-\u0013\f\u0005\u0014\u00052\u0010[}\u0010B?\u0013\u0019\u0005\\D9\u0001a";
      lb[56] = "JRl3\u000eC\r\u0011|'lzqWa8\u0001_K\u0010~;V";
      lb[57] = "P-v)|\u0014\u0016&j6\u0015Hi#m7rI\n<:#p.W\u007ff,mV\u001by`>\u0015";
      lb[58] = "-q)\u001d$n\u007fsrq~\u0007,p9Mdhae:\b\u001d";
      lb[59] = "x2&tG/*0}\u0018\u0004F370%D{6/%\u0018\u0004=5qv%\u0001% L6c\u0002{sq3{\u0017F370%D{6/%\u0018@x).4`\f~/<L";
      lb[60] = "BFDpPa\u0004MXo9\u0014{H_n^<\u0018W\bz\\[E\u0014TuA#\t\u0012Rg9";
      lb[61] = "\b4=i(iOw-}Jl3u9|w7\u000ep!i";
      lb[62] = "cR?)7N%Y#6^-Z\\$79\u00139Cs#;ta\u00050'<\u0010&F 3^";
      lb[63] = "\u0006jj x@@av?\u0011;?|a;,@\u0002yy.\u0011\u0000Dz'},\u0005\\o\u001ay/\u001a]~b5)\u001cO\u0006";
      lb[64] = "OJ\u0014\u0014=[\u0002_\u0017QDD\u007fO\u0015Ty\u000eBJ\rADN\u0004IS\u0012yK\u001c\\nR?HB\u000fSW']\u007fO\u0015Ty\u000eBJ\rAD\nAU\fP<FGS\u001e(";
      lb[65] = "y-D\u0014L_>nT\u0000.YB*\u0004G\u0012X>.D\u001b\u001f";
      lb[66] = "\u0012W\r,xh_B\u000ei\u0001V\"R\fl<=\u001fW\u0014y\u00019\u001cH\u0015hyu\u001aN\u0007\u0010";
      lb[67] = "B0\u0017QU-\u0016&\u0000\t/#y~ZS\u0013 \u0005z\u001a\u000f\u001eC";
      lb[68] = "\u0018*sE'xJ(()w\u0011\u0017&{Df+P9x\u0013\u001e";
      lb[69] = "\u0011\u00151i\\UC\u0017j\u0005\u001e<Z\u0010'8_\u0001_\b2\u0005";
      lb[70] = "Yk\u000f\\'z\u001e(\u001fHEcb*\u000bIx$_/\u0013\\";
      lb[71] = "du MKlm2qC/S\r\"\u007f\u001c\u001fhm+8M\u0011";
      lb[72] = "ksZ\u0010Y[-xF\u000f0\u0000R}A\u000eW\u00061b\u0016\u001aUalmH\u001aH[+rKM0";
      lb[73] = "wCk\u000b=<0\u0000{\u001f_\u0016L\u0002o\u001ebbq\u0007w\u000b";
      lb[74] = "Qu*@\f|\u0005c=\u0018v{j;gBJq\u0016?'\u001eG\u0012";
      lb[75] = "A\u000eUUm\u001c\u0007\u0005IJ\u0004Fx\\\u001bRf^\u0000\u0010\u001dTt&";
      lb[76] = "E/.4:\u0013\u0002l> X\u0014~v:$?\u0010\u001dim0=w@*1? \u000f\f,7-X";
      lb[77] = "%&\u00156@sbe\u0005\"\"U\u001eg\u0011#\u001f-#b\t6";
      lb[78] = "\u0004~\u0002\tXMIk\u0001L!S4{\u0003I\u001c\u0018\t~\u001b\\!\u001c\na\u001aMYP\fg\b5";
      lb[79] = "Mo\u00037j5\u001fmX[\n\\Mo\u00037j5\u001fmX[";
      lb[80] = "\u0011\u0003\u000e`?\u0010V@\u001et]\u0011*Z\nl$\u000eN_Jv&";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = lb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(mb[var4], false, II.class.getClassLoader());
            lb[var4] = var5;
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
      Object var5 = lb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = mb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            lb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  lb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(937007427163236L, 0L);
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
      Object var5 = lb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = mb[var4];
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
            lb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(937007427163236L, 0L);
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
                  lb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(937007427163236L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 'M' && var8 != 165 && var8 != 'C') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)lb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == '$') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)lb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/II" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
