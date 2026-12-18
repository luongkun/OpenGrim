package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.atomic.AtomicReferenceArray;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class yD {
   private final boolean J;
   private final AtomicReferenceArray<GD> u;
   private int f;
   private static final long a = odd.fR(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long c;
   private static final Object[] d = new Object[75];
   private static final String[] e = new String[75];

   public yD() {
      long var1 = a ^ 39594640276322L;
      long var10001 = var1 ^ 114393456444214L;
      int var3 = (int)((var1 ^ 114393456444214L) >>> 32);
      int var4 = (int)((var1 ^ 114393456444214L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      this(false, var3, (short)var4, (short)var5);
   }

   private yD(boolean var1, int var2, short var3, short var4) {
      long var5 = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      super();
      this.u = new AtomicReferenceArray<>((int)c);
      this.J = var1;
   }

   public static yD p() {
      long var0 = a ^ 108470750659083L;
      long var10001 = var0 ^ 51332470684255L;
      int var2 = (int)((var0 ^ 51332470684255L) >>> 32);
      int var3 = (int)((var0 ^ 51332470684255L) << 32 >>> 48);
      int var4 = (int)(var10001 << 48 >>> 48);
      return new yD(true, var2, (short)var3, (short)var4);
   }

   public TB N(CPD var1, CEq var2) {
      long var3 = a ^ 15598277173953L;
      long var5 = var3 ^ 87939327016307L;
      long var7 = var3 ^ 78005437877668L;
      long var9 = var3 ^ 81173401998476L;
      long var11 = var3 ^ 95146433284276L;
      String[] var10000 = a<"Ý">(-1204595351060450023L, var3);
      TB var14 = a<"º">(this, new Object[]{var1, var9, var2}, -1200349029438000048L, var3);
      String[] var13 = var10000;

      label30: {
         try {
            if (var13 == null) {
               return var14;
            }

            if (var14 == null) {
               break label30;
            }
         } catch (UnsupportedOperationException var18) {
            throw a<"Ý">(var18, -1200880889992989290L, var3);
         }

         return var14;
      }

      FB var15 = a<"Ý">(new Object[]{var7, var1}, -1201657116160491473L, var3);
      a<"Ý">(new Object[]{var1, var15, var5, var2}, -1200407365136396416L, var3);
      TB var16 = a<"º">(this, new Object[]{var1, var11, var15}, -1201823847273284754L, var3);
      int var17 = this.f;
      this.f = (var17 + 1) % this.u.length();
      this.u.set(var17, new GD(var1, var2, var16));
      return var16;
   }

   private @Nullable TB i(Object[] param1) {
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
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/CEq
      // 011: astore 4
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/CPD
      // 019: astore 5
      // 01b: pop
      // 01c: getstatic a/yD.a J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: ldc2_w -5305948205286347764
      // 025: lload 2
      // 026: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: bipush 0
      // 02c: istore 7
      // 02e: astore 6
      // 030: iload 7
      // 032: aload 0
      // 033: getfield a/yD.u Ljava/util/concurrent/atomic/AtomicReferenceArray;
      // 036: invokevirtual java/util/concurrent/atomic/AtomicReferenceArray.length ()I
      // 039: if_icmpge 104
      // 03c: aload 0
      // 03d: getfield a/yD.u Ljava/util/concurrent/atomic/AtomicReferenceArray;
      // 040: iload 7
      // 042: invokevirtual java/util/concurrent/atomic/AtomicReferenceArray.get (I)Ljava/lang/Object;
      // 045: checkcast a/GD
      // 048: astore 8
      // 04a: aload 6
      // 04c: lload 2
      // 04d: lconst_0
      // 04e: lcmp
      // 04f: ifle 057
      // 052: ifnull 10d
      // 055: aload 6
      // 057: lconst_1
      // 058: lload 2
      // 059: lcmp
      // 05a: ifge 101
      // 05d: ifnull 0ff
      // 060: goto 06d
      // 063: ldc2_w -5314093764685009789
      // 066: lload 2
      // 067: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 8
      // 06f: ifnull 0fc
      // 072: goto 07f
      // 075: ldc2_w -5314093764685009789
      // 078: lload 2
      // 079: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: aload 8
      // 081: lload 2
      // 082: lconst_1
      // 083: lcmp
      // 084: iflt 0c3
      // 087: aload 6
      // 089: ifnull 0c3
      // 08c: goto 099
      // 08f: ldc2_w -5314093764685009789
      // 092: lload 2
      // 093: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: ldc2_w -5313242086328991887
      // 09c: lload 2
      // 09d: invokedynamic º (Ljava/lang/Object;JJ)La/CPD; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: aload 5
      // 0a4: if_acmpne 0fc
      // 0a7: goto 0b4
      // 0aa: ldc2_w -5314093764685009789
      // 0ad: lload 2
      // 0ae: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 8
      // 0b6: goto 0c3
      // 0b9: ldc2_w -5314093764685009789
      // 0bc: lload 2
      // 0bd: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 6
      // 0c5: ifnull 0f2
      // 0c8: ldc2_w -5313317605054503964
      // 0cb: lload 2
      // 0cc: invokedynamic º (Ljava/lang/Object;JJ)La/CEq; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: aload 4
      // 0d3: if_acmpne 0fc
      // 0d6: goto 0e3
      // 0d9: ldc2_w -5314093764685009789
      // 0dc: lload 2
      // 0dd: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 8
      // 0e5: goto 0f2
      // 0e8: ldc2_w -5314093764685009789
      // 0eb: lload 2
      // 0ec: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: ldc2_w -5313627510202733670
      // 0f5: lload 2
      // 0f6: invokedynamic º (Ljava/lang/Object;JJ)La/TB; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: areturn
      // 0fc: iinc 7 1
      // 0ff: aload 6
      // 101: ifnonnull 030
      // 104: lload 2
      // 105: lconst_0
      // 106: lcmp
      // 107: ifle 10d
      // 10a: bipush 0
      // 10b: istore 7
      // 10d: iload 7
      // 10f: aload 0
      // 110: getfield a/yD.u Ljava/util/concurrent/atomic/AtomicReferenceArray;
      // 113: invokevirtual java/util/concurrent/atomic/AtomicReferenceArray.length ()I
      // 116: if_icmpge 1d2
      // 119: aload 0
      // 11a: getfield a/yD.u Ljava/util/concurrent/atomic/AtomicReferenceArray;
      // 11d: iload 7
      // 11f: invokevirtual java/util/concurrent/atomic/AtomicReferenceArray.get (I)Ljava/lang/Object;
      // 122: checkcast a/GD
      // 125: astore 8
      // 127: aload 6
      // 129: lload 2
      // 12a: lconst_1
      // 12b: lcmp
      // 12c: ifle 1cf
      // 12f: ifnull 1cd
      // 132: aload 8
      // 134: ifnull 1ca
      // 137: goto 144
      // 13a: ldc2_w -5314093764685009789
      // 13d: lload 2
      // 13e: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: aload 8
      // 146: lload 2
      // 147: lconst_0
      // 148: lcmp
      // 149: iflt 188
      // 14c: aload 6
      // 14e: ifnull 188
      // 151: goto 15e
      // 154: ldc2_w -5314093764685009789
      // 157: lload 2
      // 158: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: ldc2_w -5313317605054503964
      // 161: lload 2
      // 162: invokedynamic º (Ljava/lang/Object;JJ)La/CEq; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: aload 4
      // 169: if_acmpne 1ca
      // 16c: goto 179
      // 16f: ldc2_w -5314093764685009789
      // 172: lload 2
      // 173: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: aload 8
      // 17b: goto 188
      // 17e: ldc2_w -5314093764685009789
      // 181: lload 2
      // 182: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: aload 6
      // 18a: ifnull 1c0
      // 18d: ldc2_w -5313242086328991887
      // 190: lload 2
      // 191: invokedynamic º (Ljava/lang/Object;JJ)La/CPD; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: aload 5
      // 198: ldc2_w -5312884343541349825
      // 19b: lload 2
      // 19c: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ifeq 1ca
      // 1a4: goto 1b1
      // 1a7: ldc2_w -5314093764685009789
      // 1aa: lload 2
      // 1ab: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: athrow
      // 1b1: aload 8
      // 1b3: goto 1c0
      // 1b6: ldc2_w -5314093764685009789
      // 1b9: lload 2
      // 1ba: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: athrow
      // 1c0: ldc2_w -5313627510202733670
      // 1c3: lload 2
      // 1c4: invokedynamic º (Ljava/lang/Object;JJ)La/TB; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: areturn
      // 1ca: iinc 7 1
      // 1cd: aload 6
      // 1cf: ifnonnull 10d
      // 1d2: lload 2
      // 1d3: lconst_1
      // 1d4: lcmp
      // 1d5: iflt 119
      // 1d8: aconst_null
      // 1d9: areturn
      // try (39 -> 51): 52 java/lang/UnsupportedOperationException
      // try (45 -> 58): 59 java/lang/UnsupportedOperationException
      // try (56 -> 70): 71 java/lang/UnsupportedOperationException
      // try (63 -> 80): 81 java/lang/UnsupportedOperationException
      // try (75 -> 86): 87 java/lang/UnsupportedOperationException
      // try (91 -> 98): 99 java/lang/UnsupportedOperationException
      // try (93 -> 104): 105 java/lang/UnsupportedOperationException
      // try (133 -> 141): 142 java/lang/UnsupportedOperationException
      // try (139 -> 153): 154 java/lang/UnsupportedOperationException
      // try (146 -> 163): 164 java/lang/UnsupportedOperationException
      // try (158 -> 169): 170 java/lang/UnsupportedOperationException
      // try (174 -> 184): 185 java/lang/UnsupportedOperationException
      // try (176 -> 190): 191 java/lang/UnsupportedOperationException
   }

   private static void Q(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast a/CEq
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast a/CPD
      // 00e: astore 5
      // 010: dup
      // 011: bipush 2
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 3
      // 01a: dup
      // 01b: bipush 1
      // 01c: aaload
      // 01d: checkcast a/FB
      // 020: astore 1
      // 021: pop
      // 022: getstatic a/yD.a J
      // 025: lload 3
      // 026: lxor
      // 027: lstore 3
      // 028: ldc2_w 2279518576796403187
      // 02b: lload 3
      // 02c: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 1
      // 032: bipush 0
      // 033: anewarray 4
      // 036: ldc2_w 2286605320723144014
      // 039: lload 3
      // 03a: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: astore 7
      // 041: astore 6
      // 043: aload 7
      // 045: aload 2
      // 046: dup
      // 047: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04a: pop
      // 04b: invokedynamic accept (La/CEq;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/CEq.t (La/Ie;)V, (La/Ie;)V ]
      // 050: invokeinterface java/util/Set.forEach (Ljava/util/function/Consumer;)V 2
      // 055: aload 5
      // 057: ldc2_w 2278878920316418309
      // 05a: lload 3
      // 05b: invokedynamic º (Ljava/lang/Object;JJ)La/ls; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: aload 6
      // 062: ifnull 0a2
      // 065: ldc2_w 2286037905820377171
      // 068: lload 3
      // 069: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: aload 2
      // 06f: ldc2_w 2279672827871804237
      // 072: lload 3
      // 073: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: i2d
      // 079: dcmpl
      // 07a: ifgt 0d4
      // 07d: goto 08a
      // 080: ldc2_w 2287703030344664444
      // 083: lload 3
      // 084: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 5
      // 08c: ldc2_w 2278878920316418309
      // 08f: lload 3
      // 090: invokedynamic º (Ljava/lang/Object;JJ)La/ls; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: goto 0a2
      // 098: ldc2_w 2287703030344664444
      // 09b: lload 3
      // 09c: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: ldc2_w 2285893310054374248
      // 0a5: lload 3
      // 0a6: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 2
      // 0ac: ldc2_w 2279672827871804237
      // 0af: lload 3
      // 0b0: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: i2d
      // 0b6: dcmpl
      // 0b7: ldc2_w 7854845647255427793
      // 0ba: lload 3
      // 0bb: lcmp
      // 0bc: iflt 13e
      // 0bf: aload 6
      // 0c1: ifnull 13e
      // 0c4: ifle 11c
      // 0c7: goto 0d4
      // 0ca: ldc2_w 2287703030344664444
      // 0cd: lload 3
      // 0ce: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: new java/lang/UnsupportedOperationException
      // 0d7: dup
      // 0d8: aload 5
      // 0da: ldc2_w 2278878920316418309
      // 0dd: lload 3
      // 0de: invokedynamic º (Ljava/lang/Object;JJ)La/ls; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w 2286037905820377171
      // 0e6: lload 3
      // 0e7: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 5
      // 0ee: ldc2_w 2278878920316418309
      // 0f1: lload 3
      // 0f2: invokedynamic º (Ljava/lang/Object;JJ)La/ls; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w 2285893310054374248
      // 0fa: lload 3
      // 0fb: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: aload 2
      // 101: ldc2_w 2279672827871804237
      // 104: lload 3
      // 105: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: pop
      // 10b: pop2
      // 10c: pop2
      // 10d: aconst_null
      // 10e: invokespecial java/lang/UnsupportedOperationException.<init> (Ljava/lang/String;)V
      // 111: athrow
      // 112: ldc2_w 2287703030344664444
      // 115: lload 3
      // 116: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 7
      // 11e: ldc2_w 2287227949202613530
      // 121: lload 3
      // 122: invokedynamic p (JJ)La/Ie; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: aload 6
      // 129: ifnull 1b9
      // 12c: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 131: goto 13e
      // 134: ldc2_w 2287703030344664444
      // 137: lload 3
      // 138: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: ifeq 1ae
      // 141: aload 1
      // 142: bipush 0
      // 143: anewarray 4
      // 146: ldc2_w 2287463827171156045
      // 149: lload 3
      // 14a: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: lload 3
      // 150: lconst_1
      // 151: lcmp
      // 152: ifle 1be
      // 155: aload 6
      // 157: ifnull 1be
      // 15a: goto 167
      // 15d: ldc2_w 2287703030344664444
      // 160: lload 3
      // 161: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: aload 2
      // 168: ldc2_w 2279639885779647097
      // 16b: lload 3
      // 16c: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: if_icmple 1ae
      // 174: goto 181
      // 177: ldc2_w 2287703030344664444
      // 17a: lload 3
      // 17b: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: new java/lang/UnsupportedOperationException
      // 184: dup
      // 185: aload 1
      // 186: bipush 0
      // 187: anewarray 4
      // 18a: ldc2_w 2287463827171156045
      // 18d: lload 3
      // 18e: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: aload 2
      // 194: ldc2_w 2279639885779647097
      // 197: lload 3
      // 198: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: pop
      // 19e: pop
      // 19f: aconst_null
      // 1a0: invokespecial java/lang/UnsupportedOperationException.<init> (Ljava/lang/String;)V
      // 1a3: athrow
      // 1a4: ldc2_w 2287703030344664444
      // 1a7: lload 3
      // 1a8: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: athrow
      // 1ae: aload 7
      // 1b0: ldc2_w 2287546588982266440
      // 1b3: lload 3
      // 1b4: invokedynamic p (JJ)La/Ie; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 1be: aload 6
      // 1c0: ifnull 1ea
      // 1c3: ifeq 20f
      // 1c6: goto 1d3
      // 1c9: ldc2_w 2287703030344664444
      // 1cc: lload 3
      // 1cd: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: athrow
      // 1d3: aload 2
      // 1d4: ldc2_w 2287640795649867973
      // 1d7: lload 3
      // 1d8: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: goto 1ea
      // 1e0: ldc2_w 2287703030344664444
      // 1e3: lload 3
      // 1e4: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: athrow
      // 1ea: getstatic a/yD.c J
      // 1ed: l2i
      // 1ee: if_icmpge 20f
      // 1f1: new java/lang/UnsupportedOperationException
      // 1f4: dup
      // 1f5: aload 2
      // 1f6: ldc2_w 2287640795649867973
      // 1f9: lload 3
      // 1fa: invokedynamic º (Ljava/lang/Object;JJ)I bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: pop
      // 200: aconst_null
      // 201: invokespecial java/lang/UnsupportedOperationException.<init> (Ljava/lang/String;)V
      // 204: athrow
      // 205: ldc2_w 2287703030344664444
      // 208: lload 3
      // 209: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: athrow
      // 20f: return
      // try (38 -> 61): 62 java/lang/UnsupportedOperationException
      // try (51 -> 70): 71 java/lang/UnsupportedOperationException
      // try (75 -> 91): 92 java/lang/UnsupportedOperationException
      // try (90 -> 122): 122 java/lang/UnsupportedOperationException
      // try (126 -> 133): 134 java/lang/UnsupportedOperationException
      // try (138 -> 151): 152 java/lang/UnsupportedOperationException
      // try (139 -> 161): 162 java/lang/UnsupportedOperationException
      // try (156 -> 183): 183 java/lang/UnsupportedOperationException
      // try (192 -> 195): 196 java/lang/UnsupportedOperationException
      // try (194 -> 204): 205 java/lang/UnsupportedOperationException
      // try (209 -> 222): 222 java/lang/UnsupportedOperationException
   }

   private TB c(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:28 from source 23_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.MergeHelper.isVarUsedBefore(MergeHelper.java:846)
      //   at org.jetbrains.java.decompiler.modules.decompiler.MergeHelper.matchForEach(MergeHelper.java:688)
      //   at org.jetbrains.java.decompiler.modules.decompiler.MergeHelper.enhanceLoop(MergeHelper.java:67)
      //   at org.jetbrains.java.decompiler.modules.decompiler.MergeHelper.enhanceLoopsRec(MergeHelper.java:42)
      //   at org.jetbrains.java.decompiler.modules.decompiler.MergeHelper.enhanceLoopsRec(MergeHelper.java:37)
      //   at org.jetbrains.java.decompiler.modules.decompiler.MergeHelper.enhanceLoopsRec(MergeHelper.java:37)
      //   at org.jetbrains.java.decompiler.modules.decompiler.MergeHelper.enhanceLoops(MergeHelper.java:22)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:287)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/FB
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast a/CPD
      // 00e: astore 3
      // 00f: dup
      // 010: bipush 1
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 4
      // 01a: pop
      // 01b: getstatic a/yD.a J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w 45272551337002
      // 029: lxor
      // 02a: lstore 6
      // 02c: dup2
      // 02d: ldc2_w 36043056159047
      // 030: lxor
      // 031: lstore 8
      // 033: dup2
      // 034: ldc2_w 55403307368000
      // 037: lxor
      // 038: lstore 10
      // 03a: dup2
      // 03b: ldc2_w 105444762280747
      // 03e: lxor
      // 03f: lstore 12
      // 041: pop2
      // 042: ldc2_w -6168414839676325836
      // 045: lload 4
      // 047: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: new a/gs
      // 04f: dup
      // 050: invokespecial a/gs.<init> ()V
      // 053: astore 15
      // 055: new a/s6
      // 058: dup
      // 059: aload 2
      // 05a: bipush 0
      // 05b: anewarray 4
      // 05e: ldc2_w -6168459278518331847
      // 061: lload 4
      // 063: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CFt; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: lload 6
      // 06a: dup2_x1
      // 06b: pop2
      // 06c: aload 15
      // 06e: aload 0
      // 06f: getfield a/yD.J Z
      // 072: invokespecial a/s6.<init> (JLa/CFt;La/gs;Z)V
      // 075: astore 16
      // 077: astore 14
      // 079: aconst_null
      // 07a: astore 17
      // 07c: aload 3
      // 07d: ldc2_w -6168688555727751775
      // 080: lload 4
      // 082: invokedynamic º (Ljava/lang/Object;JJ)La/od; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ldc2_w -6168325622081783225
      // 08a: lload 4
      // 08c: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: dconst_0
      // 092: dcmpl
      // 093: ifle 10d
      // 096: aload 15
      // 098: getstatic a/yD.b Ljava/lang/String;
      // 09b: ldc2_w -6162905421583195359
      // 09e: lload 4
      // 0a0: invokedynamic p (JJ)La/QY; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w -6161151395511068607
      // 0a8: lload 4
      // 0aa: invokedynamic p (JJ)La/CEM; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: getstatic a/yD.b Ljava/lang/String;
      // 0b2: invokestatic java/util/List.of ()Ljava/util/List;
      // 0b5: new a/Mm
      // 0b8: dup
      // 0b9: aload 3
      // 0ba: ldc2_w -6168688555727751775
      // 0bd: lload 4
      // 0bf: invokedynamic º (Ljava/lang/Object;JJ)La/od; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: aload 3
      // 0c5: ldc2_w -6167911419634823998
      // 0c8: lload 4
      // 0ca: invokedynamic º (Ljava/lang/Object;JJ)La/ls; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: invokespecial a/Mm.<init> (La/od;La/ls;)V
      // 0d2: lload 8
      // 0d4: bipush 7
      // 0d6: anewarray 4
      // 0d9: dup_x2
      // 0da: dup_x2
      // 0db: pop
      // 0dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0df: bipush 6
      // 0e1: swap
      // 0e2: aastore
      // 0e3: dup_x1
      // 0e4: swap
      // 0e5: bipush 5
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x1
      // 0e9: swap
      // 0ea: bipush 4
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: bipush 3
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: bipush 2
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x1
      // 0f8: swap
      // 0f9: bipush 1
      // 0fa: swap
      // 0fb: aastore
      // 0fc: dup_x1
      // 0fd: swap
      // 0fe: bipush 0
      // 0ff: swap
      // 100: aastore
      // 101: ldc2_w -6168532861409634890
      // 104: lload 4
      // 106: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: astore 17
      // 10d: aload 3
      // 10e: ldc2_w -6162329205158372289
      // 111: lload 4
      // 113: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 11d: astore 18
      // 11f: aload 18
      // 121: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 126: ifeq 184
      // 129: aload 18
      // 12b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 130: checkcast a/TD
      // 133: astore 19
      // 135: aload 2
      // 136: bipush 0
      // 137: anewarray 4
      // 13a: ldc2_w -6168459278518331847
      // 13d: lload 4
      // 13f: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CFt; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: aload 19
      // 146: ldc2_w -6167831122906660479
      // 149: lload 4
      // 14b: invokedynamic º (Ljava/lang/Object;JJ)La/Lr; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w -6162758610311635494
      // 153: lload 4
      // 155: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ldc2_w -6163149986250007072
      // 15d: lload 4
      // 15f: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ifne 17f
      // 167: aload 16
      // 169: lload 10
      // 16b: aload 19
      // 16d: getstatic a/yD.b Ljava/lang/String;
      // 170: aconst_null
      // 171: aload 17
      // 173: ldc2_w -6168631745688353339
      // 176: lload 4
      // 178: invokedynamic º (Ljava/lang/Object;JLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: astore 17
      // 17f: aload 14
      // 181: ifnonnull 11f
      // 184: aload 15
      // 186: lload 4
      // 188: lconst_0
      // 189: lcmp
      // 18a: iflt 130
      // 18d: getstatic a/yD.b Ljava/lang/String;
      // 190: ldc2_w -6161051128862820348
      // 193: lload 4
      // 195: invokedynamic p (JJ)La/QY; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ldc2_w -6161261819515415721
      // 19d: lload 4
      // 19f: invokedynamic p (JJ)La/CEM; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: getstatic a/yD.b Ljava/lang/String;
      // 1a7: bipush 1
      // 1a8: anewarray 359
      // 1ab: dup
      // 1ac: bipush 0
      // 1ad: aload 17
      // 1af: aastore
      // 1b0: lload 12
      // 1b2: dup2_x1
      // 1b3: pop2
      // 1b4: bipush 2
      // 1b5: anewarray 4
      // 1b8: dup_x1
      // 1b9: swap
      // 1ba: bipush 1
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x2
      // 1be: dup_x2
      // 1bf: pop
      // 1c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: ldc2_w -6167699884842679394
      // 1c9: lload 4
      // 1cb: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc2_w -6162066442295052062
      // 1d3: lload 4
      // 1d5: invokedynamic p (JJ)La/wa; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: lload 8
      // 1dc: bipush 7
      // 1de: anewarray 4
      // 1e1: dup_x2
      // 1e2: dup_x2
      // 1e3: pop
      // 1e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e7: bipush 6
      // 1e9: swap
      // 1ea: aastore
      // 1eb: dup_x1
      // 1ec: swap
      // 1ed: bipush 5
      // 1ee: swap
      // 1ef: aastore
      // 1f0: dup_x1
      // 1f1: swap
      // 1f2: bipush 4
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: bipush 3
      // 1f8: swap
      // 1f9: aastore
      // 1fa: dup_x1
      // 1fb: swap
      // 1fc: bipush 2
      // 1fd: swap
      // 1fe: aastore
      // 1ff: dup_x1
      // 200: swap
      // 201: bipush 1
      // 202: swap
      // 203: aastore
      // 204: dup_x1
      // 205: swap
      // 206: bipush 0
      // 207: swap
      // 208: aastore
      // 209: ldc2_w -6168532861409634890
      // 20c: lload 4
      // 20e: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: astore 18
      // 215: aload 15
      // 217: getstatic a/yD.b Ljava/lang/String;
      // 21a: ldc2_w -6161051128862820348
      // 21d: lload 4
      // 21f: invokedynamic p (JJ)La/QY; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: ldc2_w -6162827908584671671
      // 227: lload 4
      // 229: invokedynamic p (JJ)La/CEM; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: getstatic a/yD.b Ljava/lang/String;
      // 231: aload 18
      // 233: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 236: ldc2_w -6162066442295052062
      // 239: lload 4
      // 23b: invokedynamic p (JJ)La/wa; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: lload 8
      // 242: bipush 7
      // 244: anewarray 4
      // 247: dup_x2
      // 248: dup_x2
      // 249: pop
      // 24a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24d: bipush 6
      // 24f: swap
      // 250: aastore
      // 251: dup_x1
      // 252: swap
      // 253: bipush 5
      // 254: swap
      // 255: aastore
      // 256: dup_x1
      // 257: swap
      // 258: bipush 4
      // 259: swap
      // 25a: aastore
      // 25b: dup_x1
      // 25c: swap
      // 25d: bipush 3
      // 25e: swap
      // 25f: aastore
      // 260: dup_x1
      // 261: swap
      // 262: bipush 2
      // 263: swap
      // 264: aastore
      // 265: dup_x1
      // 266: swap
      // 267: bipush 1
      // 268: swap
      // 269: aastore
      // 26a: dup_x1
      // 26b: swap
      // 26c: bipush 0
      // 26d: swap
      // 26e: aastore
      // 26f: ldc2_w -6168532861409634890
      // 272: lload 4
      // 274: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: pop
      // 27a: aload 15
      // 27c: aload 2
      // 27d: bipush 0
      // 27e: anewarray 4
      // 281: ldc2_w -6161841148148438903
      // 284: lload 4
      // 286: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: aload 2
      // 28c: bipush 0
      // 28d: anewarray 4
      // 290: ldc2_w -6168459278518331847
      // 293: lload 4
      // 295: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CFt; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: bipush 2
      // 29b: anewarray 4
      // 29e: dup_x1
      // 29f: swap
      // 2a0: bipush 1
      // 2a1: swap
      // 2a2: aastore
      // 2a3: dup_x1
      // 2a4: swap
      // 2a5: bipush 0
      // 2a6: swap
      // 2a7: aastore
      // 2a8: ldc2_w -6161364307020280408
      // 2ab: lload 4
      // 2ad: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)La/TB; bsm=a/yD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: areturn
   }

   static {
      a();
      long var5 = a ^ 106306900871299L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("]µ\n,!\u0005â\u000f".getBytes("ISO-8859-1"));
      String var12 = a(var9).intern();
      byte var10001 = -1;
      b = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -1261815039890906609L;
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
      long var14 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var14;
   }

   private static UnsupportedOperationException a(UnsupportedOperationException var0) {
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 4;
         case 1 -> 53;
         case 2 -> 26;
         case 3 -> 32;
         case 4 -> 27;
         case 5 -> 11;
         case 6 -> 33;
         case 7 -> 6;
         case 8 -> 23;
         case 9 -> 40;
         case 10 -> 56;
         case 11 -> 41;
         case 12 -> 50;
         case 13 -> 13;
         case 14 -> 19;
         case 15 -> 42;
         case 16 -> 44;
         case 17 -> 16;
         case 18 -> 59;
         case 19 -> 31;
         case 20 -> 3;
         case 21 -> 10;
         case 22 -> 7;
         case 23 -> 20;
         case 24 -> 14;
         case 25 -> 49;
         case 26 -> 63;
         case 27 -> 34;
         case 28 -> 35;
         case 29 -> 43;
         case 30 -> 8;
         case 31 -> 57;
         case 32 -> 30;
         case 33 -> 39;
         case 34 -> 62;
         case 35 -> 28;
         case 36 -> 61;
         case 37 -> 12;
         case 38 -> 48;
         case 39 -> 0;
         case 40 -> 45;
         case 41 -> 1;
         case 42 -> 24;
         case 43 -> 47;
         case 44 -> 55;
         case 45 -> 15;
         case 46 -> 22;
         case 47 -> 51;
         case 48 -> 18;
         case 49 -> 58;
         case 50 -> 25;
         case 51 -> 5;
         case 52 -> 52;
         case 53 -> 37;
         case 54 -> 46;
         case 55 -> 17;
         case 56 -> 9;
         case 57 -> 60;
         case 58 -> 36;
         case 59 -> 29;
         case 60 -> 2;
         case 61 -> 38;
         case 62 -> 21;
         default -> 54;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "\u0010zv\\";
      d[1] = "\u000bgPg\u000b6~G[h\u001ay\u001fIPc\u001e#k";
      d[2] = "\u0012]\u001fM\u0018L\fU\u0005\u0002e\\\f";
      d[3] = "!\u0017X=Q";
      d[4] = "p\u000e>p,*\u0005.5\u007f=ex6&x4,\u0010";
      d[5] = "\u0011^\u0013&D";
      d[6] = "c\t\tEV\u0013\u0016)\u0002JG\\w'\tAC\u0006\u0003";
      d[7] = "7\u0004:%";
      d[8] = "?'>;";
      d[9] = ")8x:\u0004\u0016\\\u0018s5\u0015Y=\u0016x>\u0011\u0003I";
      d[10] = "47\u0007E";
      d[11] = "1n7.";
      d[12] = double.class;
      e[12] = "java/lang/Double";
      d[13] = "\u0011*\u0004\u007fK";
      d[14] = "8\n3Z";
      d[15] = ";%\u0001G\u001cP0*\u0010\baH#-\u0019A";
      d[16] = "\u0019[(nDCl{#aU\f\ru(jQVy";
      d[17] = "dmo\u000e";
      d[18] = long.class;
      e[18] = "java/lang/Long";
      d[19] = "S/m)";
      d[20] = boolean.class;
      e[20] = "java/lang/Boolean";
      d[21] = "dl.[LFzd4\u0014.Z}y";
      d[22] = "_Q+5";
      d[23] = "nM; ";
      d[24] = "\u0007rb\u0001/\u0007rRi\u000e>H\u0013\\b\u0005:\u0012g";
      d[25] = "+3\u001aIwc <\u000b\u0006\u0016m+7\u000f\\";
      d[26] = "\u0017I\u001f'";
      d[27] = "rW!V!syX0\u0019ZqkC'G`mlS3x\u007fzjW#^`q]N4R\u007fkqY9";
      d[28] = ".+\"X";
      d[29] = "tms\u0003O";
      d[30] = "^w^\u0013";
      d[31] = int.class;
      e[31] = "java/lang/Integer";
      d[32] = " v~RJPUVu][\u001f4X~V_E@";
      d[33] = "7V\u0015B+EBv\u001eM:\n#x\u0015F>PW";
      d[34] = "?B\beg&Jb\u0003jvi+l\bar3_";
      d[35] = "\u0013\u0001ykR?f!rdCp\u0007/yoG*s";
      d[36] = "]\u0018 }x7(8+rixI6 ym\"=";
      d[37] = void.class;
      e[37] = "java/lang/Void";
      d[38] = "q\rT\u007f_E$\u001d\u0000$#P9\u001a\u0007xX= \u0017Pz[\u0002{\u000b\u000fm#P}\u0018Us@\r\"\u000e\b\u001c";
      d[39] = "s6o9%&+2>^9Hkgh3yy.g.5Aqo11`|%-(5^";
      d[40] = "UMD0>xENQ>\u0005x4\t\u001cgh+\u0005L\u001c!n\u0013\u000b\u001cKdnpU\u0003G!\u0005";
      d[41] = "O7\u000esR\u0013Lp\u000en-/s7\n/I\u0002\u001d4M/T";
      d[42] = "lp\u0006VL_4tW1Q1t!\u0001\\\u0010\u00001!GZ(Ql._UF\th\u007f8";
      d[43] = "n0?\u000eL<,f?\u001bw;S=?[\u0012\u007f+\u007fi[\u0007";
      d[44] = "U\u0013(\"zfU\u0011k4J\u001dh\b``'`YM`&!XW\u001d7c!;\t\u0002;&J";
      d[45] = "J\r4=\u0013 IW/;}\u0013%\\+x\u0000~]Qkb\u001cN";
      d[46] = "\u001c!\u001cg\u0011p\u001ff\u001cznU !\u0018;\naN\"_;\u0017";
      d[47] = "/\u0013\n_\u0010>,I\u0011Y~\u0001@B\u0015\u001a\u0003`8OU\u0000\u001fP";
      d[48] = "*\u0000c&(~y[c!Pz?>e!n\u007f)Xu`0{C";
      d[49] = "d\u001cbnpmg[bs\u000f\u007fX\u001cf2k|6\u001f!2v";
      d[50] = "|S\u0017~NpqUUnp>\u001fNR7\u0002q CTu\u0012";
      d[51] = "\u007fRxg5?'V)\u0000\u001aQg\u0003\u007fmi`\"\u00039kQ5}P,kj<&_|\u0000";
      d[52] = "\u007f\u0007\u0010\u0012T\u000e}J\rU;\rR:\u0018\u000bY\u000ew\u0001\u0011PV^\u001c";
      d[53] = "vauF2C(yoGX\fLpsF7\u0014*`2\u00183~!$rC7\u001d|{d\u001eX";
      d[54] = "\u0017\u001b\u001e\u0011PUUM\u001e\u0004k@*\u0016\u001eD\u000e\u0016RTHD\u001b";
      d[55] = "\u0017\np\u000e\u0003*\u0007\te\u00008(vT!\u001fQ<\u0015_`\r_A\u0014\u000ef\tE\"\u001fOt\u00078";
      d[56] = "F&rma6Y/!{\u0019LcE~;u|K/|vh;$";
      d[57] = "u{3\f\u00113 kgWm%\u001d\u0011gR\u00126~a0S\u0006!D";
      d[58] = "}9\u00030{\u0017wm\u0005$\u0005,\u00132\u0004?h\ts8P9|";
      d[59] = "aD\u0007)\u001d.~MT?eHA'Y(_|\u007f_\f8\u000b'\u0003";
      d[60] = "TH_/\u0013TDKJ!(f5\f\u0007xE\u0007\u0004I\u0007>C?M\u0004\\'\u0016@KOYp(";
      d[61] = "=j6{`\u0015\"cem\u0018_b\tf}~\u001e4j8br[_";
      d[62] = "g\u001c;NC\u001fj\u001ay^}]\u0004\u0001~\u0007\u000f\u001e;\fxE\u001f";
      d[63] = "mp6b17}s#l\n=\f4n5gd=qnsa\\3!96a?m>5s\n";
      d[64] = "WA'1C\u001b\tY=0)Km\u00022c\u0012\u001a\u0011FnrL&";
      d[65] = "Tk/H\u0006X\fo~/26L:(BZ\u0007\t:nDb\fLs/E_RTi./";
      d[66] = "u@=\u007fTQw\r 8;R}}5fYQ}F<=V\u0001\u0016";
      d[67] = "Prj\ns&\u0013lf\u000e\u000b|0\t=\u001aq`_q0Zk|o";
      d[68] = "\u0011)j\u0012yRD9>I\u0005WKCo\nb@Xx,\u0014nD ";
      d[69] = "\nk31^\r\b&.v1\u000e\u0000V;(S\r\u0002m2s\\]i";
      d[70] = "]EX\u0017j ]G\u001b\u0001Zg`^\u0010U7&Q\u001b\u0010\u00131\u001e\tX\u001f\u00030x\u0019\u0019A\u0007Z";
      d[71] = "~D c@\u000ek\u0006-%-\u0011\u0015\u0016?vW\u0015(@<tG~y\u0019+k_\fw\f${-\u0017kC-sK\u0007*\u001d)\u0019D\u0000+\u0012(\u007fTAu\u0016BpS@z\u0017$`\u0012\u001e~}+g\u0013\u0011\u007f\u001b;&M\u0015\u0015";
      d[72] = "Wb\u0016ZT1Yw\u0019J&;Aa\u0007E\\?Zk\u0004(O}T\u007f\u0007F\u001c&Tx\u007f";
      d[73] = "1\u0001\u0017\u0017V|d\u0011CL*uNkB\u0015O;n\u0005AOT=\u0000";
      d[74] = "$\u000fs\b|j$\r0\u001eL6\u0019\u0014;J!l(Q;\f'TwQu\u000ev$ Pa\u0019L";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, yD.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1820137664856634L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1820137664856634L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1820137664856634L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 242 && var8 != 'p' && var8 != 'q') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/yD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
