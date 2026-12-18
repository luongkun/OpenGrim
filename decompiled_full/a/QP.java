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

public class QP {
   private static final int g;
   private static final int K;
   private static final int b;
   private static final int u;
   private static final int E;
   private static final float A = 0.06F;
   private static final float t = 0.28F;
   private static final float P = 80.0F;
   private static final float Z = 0.12F;
   private jI h;
   private jI i;
   private jI U;
   private jI q;
   private rq F;
   private final DS G = DS.D();
   private final jO Q = new jO();
   private final long f = System.nanoTime();
   private static final long a = odd.Ns(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] j = new Object[7];
   private static final String[] k = new String[7];

   public void s(a9 var1, EO var2) {
      long var3 = a ^ 138024584316684L;
      long var5 = var3 ^ 39028858508591L;
      long var7 = var3 ^ 77008238593187L;
      long var9 = var3 ^ 125952578412522L;
      float var11 = var2.Hb();
      float var12 = var2.Hv();
      this.U(new Object[]{var5});
      rq var13 = ia.N().K().Z();

      try {
         if (var13.T() == null) {
            return;
         }
      } catch (Pl var20) {
         throw b<"Ã">(var20, -1167312170742044588L, var3);
      }

      jI var14 = var1.O();
      float var15 = j(new Object[]{var2.HK()});
      float[] var16 = C0b.x(var2.D7()).u();
      float var17 = (float)((System.nanoTime() - this.f) / 1.0E9);
      int var18 = Math.max(var13.T() / 4, 1);
      int var19 = Math.max(var13.n() / 4, 1);
      this.U.l(var18, var19);
      this.U.r();
      jI var10001 = this.U;
      FR var10003 = var14.T();
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, var17};
      var10013[9] = 0.0F;
      var10013[8] = var9;
      var10013[7] = var15;
      var10013[6] = var12;
      var10013[5] = var11;
      var10013[4] = var16;
      var10013[3] = 2;
      var10013[2] = var10003;
      var10013[1] = var14;
      var10013[0] = var10001;
      this.E(var10013);
      this.q.l(var18, var19);
      this.q.r();
      var10001 = this.q;
      var10003 = var14.T();
      var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, var17};
      var10013[9] = 0.0F;
      var10013[8] = var9;
      var10013[7] = var15;
      var10013[6] = var12;
      var10013[5] = var11;
      var10013[4] = var16;
      var10013[3] = 4;
      var10013[2] = var10003;
      var10013[1] = var14;
      var10013[0] = var10001;
      this.E(var10013);
      float var10008 = var2.Hz();
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, var17};
      var10011[7] = var10008;
      var10011[6] = var15;
      var10011[5] = var12;
      var10011[4] = var11;
      var10011[3] = var7;
      var10011[2] = var16;
      var10011[1] = var14;
      var10011[0] = var13;
      this.V(var10011);
      this.h.f(var13);
      this.h.r();
      var10001 = this.h;
      var10003 = var14.T();
      var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, var17};
      var10013[9] = 0.0F;
      var10013[8] = var9;
      var10013[7] = var15;
      var10013[6] = var12;
      var10013[5] = var11;
      var10013[4] = var16;
      var10013[3] = 0;
      var10013[2] = var10003;
      var10013[1] = var14;
      var10013[0] = var10001;
      this.E(var10013);
      pD var10002 = var2.D7();
      float var25 = var2.HD();
      Object[] var10007 = new Object[]{null, null, null, null, var2.xL()};
      var10007[3] = var2.Hg();
      var10007[2] = var25;
      var10007[1] = var10002;
      var10007[0] = var13;
      this.Q(var10007);
   }

   static float j(Object[] var0) {
      float var1 = (Float)var0[0];
      return 0.06F + 0.22F * (1.0F - Math.clamp(var1 / 80.0F, 0.0F, 1.0F));
   }

   private void V(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 6
      // 004: aaload
      // 005: checkcast java/lang/Float
      // 008: invokevirtual java/lang/Float.floatValue ()F
      // 00b: fstore 7
      // 00d: dup
      // 00e: bipush 2
      // 00f: aaload
      // 010: checkcast [F
      // 013: astore 11
      // 015: dup
      // 016: bipush 5
      // 017: aaload
      // 018: checkcast java/lang/Float
      // 01b: invokevirtual java/lang/Float.floatValue ()F
      // 01e: fstore 6
      // 020: dup
      // 021: bipush 1
      // 022: aaload
      // 023: checkcast a/jI
      // 026: astore 4
      // 028: dup
      // 029: bipush 4
      // 02a: aaload
      // 02b: checkcast java/lang/Float
      // 02e: invokevirtual java/lang/Float.floatValue ()F
      // 031: fstore 9
      // 033: dup
      // 034: bipush 7
      // 036: aaload
      // 037: checkcast java/lang/Float
      // 03a: invokevirtual java/lang/Float.floatValue ()F
      // 03d: fstore 10
      // 03f: dup
      // 040: bipush 3
      // 041: aaload
      // 042: checkcast java/lang/Long
      // 045: invokevirtual java/lang/Long.longValue ()J
      // 048: lstore 2
      // 049: dup
      // 04a: bipush 0
      // 04b: aaload
      // 04c: checkcast a/rq
      // 04f: astore 8
      // 051: dup
      // 052: bipush 8
      // 054: aaload
      // 055: checkcast java/lang/Float
      // 058: invokevirtual java/lang/Float.floatValue ()F
      // 05b: fstore 5
      // 05d: pop
      // 05e: getstatic a/QP.a J
      // 061: lload 2
      // 062: lxor
      // 063: lstore 2
      // 064: lload 2
      // 065: dup2
      // 066: ldc2_w 33425827626751
      // 069: lxor
      // 06a: lstore 12
      // 06c: dup2
      // 06d: ldc2_w 10272464139144
      // 070: lxor
      // 071: lstore 14
      // 073: pop2
      // 074: ldc2_w 4876956743802918561
      // 077: lload 2
      // 078: invokedynamic Ã (JJ)Z bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: fconst_0
      // 07e: fstore 17
      // 080: aload 4
      // 082: invokeinterface a/jI.T ()La/FR; 1
      // 087: astore 18
      // 089: istore 16
      // 08b: fload 10
      // 08d: fconst_0
      // 08e: fcmpl
      // 08f: ifle 0b9
      // 092: aload 0
      // 093: aload 8
      // 095: lload 12
      // 097: bipush 2
      // 098: anewarray 4
      // 09b: dup_x2
      // 09c: dup_x2
      // 09d: pop
      // 09e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a1: bipush 1
      // 0a2: swap
      // 0a3: aastore
      // 0a4: dup_x1
      // 0a5: swap
      // 0a6: bipush 0
      // 0a7: swap
      // 0a8: aastore
      // 0a9: invokevirtual a/QP.W ([Ljava/lang/Object;)La/rq;
      // 0ac: goto 0ba
      // 0af: ldc2_w 4877015877273027638
      // 0b2: lload 2
      // 0b3: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aconst_null
      // 0ba: astore 19
      // 0bc: lload 2
      // 0bd: lconst_0
      // 0be: lcmp
      // 0bf: ifle 0c7
      // 0c2: iload 16
      // 0c4: ifeq 197
      // 0c7: aload 19
      // 0c9: ifnull 127
      // 0cc: goto 0d9
      // 0cf: ldc2_w 4877015877273027638
      // 0d2: lload 2
      // 0d3: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 19
      // 0db: iload 16
      // 0dd: ifeq 111
      // 0e0: goto 0ed
      // 0e3: ldc2_w 4877015877273027638
      // 0e6: lload 2
      // 0e7: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: invokeinterface a/rq.T ()La/FR; 1
      // 0f2: ifnull 127
      // 0f5: goto 102
      // 0f8: ldc2_w 4877015877273027638
      // 0fb: lload 2
      // 0fc: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 19
      // 104: goto 111
      // 107: ldc2_w 4877015877273027638
      // 10a: lload 2
      // 10b: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: invokeinterface a/rq.T ()La/FR; 1
      // 116: astore 18
      // 118: fload 10
      // 11a: ldc 100.0
      // 11c: fdiv
      // 11d: fconst_0
      // 11e: fconst_1
      // 11f: invokestatic java/lang/Math.clamp (FFF)F
      // 122: ldc 0.12
      // 124: fmul
      // 125: fstore 17
      // 127: aload 0
      // 128: aload 8
      // 12a: aload 4
      // 12c: aload 18
      // 12e: bipush 1
      // 12f: aload 11
      // 131: fload 9
      // 133: fload 6
      // 135: fload 7
      // 137: lload 14
      // 139: fload 17
      // 13b: fload 5
      // 13d: bipush 11
      // 13f: anewarray 4
      // 142: dup_x1
      // 143: swap
      // 144: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 147: bipush 10
      // 149: swap
      // 14a: aastore
      // 14b: dup_x1
      // 14c: swap
      // 14d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 150: bipush 9
      // 152: swap
      // 153: aastore
      // 154: dup_x2
      // 155: dup_x2
      // 156: pop
      // 157: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15a: bipush 8
      // 15c: swap
      // 15d: aastore
      // 15e: dup_x1
      // 15f: swap
      // 160: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 163: bipush 7
      // 165: swap
      // 166: aastore
      // 167: dup_x1
      // 168: swap
      // 169: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 16c: bipush 6
      // 16e: swap
      // 16f: aastore
      // 170: dup_x1
      // 171: swap
      // 172: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 175: bipush 5
      // 176: swap
      // 177: aastore
      // 178: dup_x1
      // 179: swap
      // 17a: bipush 4
      // 17b: swap
      // 17c: aastore
      // 17d: dup_x1
      // 17e: swap
      // 17f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 182: bipush 3
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: bipush 2
      // 188: swap
      // 189: aastore
      // 18a: dup_x1
      // 18b: swap
      // 18c: bipush 1
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 0
      // 192: swap
      // 193: aastore
      // 194: invokevirtual a/QP.E ([Ljava/lang/Object;)V
      // 197: return
      // try (76 -> 99): 99 a/Pl
      // try (109 -> 113): 114 a/Pl
      // try (111 -> 121): 122 a/Pl
      // try (118 -> 128): 129 a/Pl
      // try (126 -> 134): 135 a/Pl
   }

   private @Nullable rq W(Object[] param1) {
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
      // 004: checkcast a/rq
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/QP.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w -3057858501220826977
      // 01d: lload 2
      // 01e: invokedynamic Ã (JJ)Z bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: invokestatic a/ia.N ()La/ia;
      // 026: invokeinterface a/ia.K ()La/pX; 1
      // 02b: astore 6
      // 02d: istore 5
      // 02f: invokestatic a/ia.N ()La/ia;
      // 032: invokeinterface a/ia.J ()La/DN; 1
      // 037: invokeinterface a/DN.S ()La/rq; 1
      // 03c: astore 7
      // 03e: aload 7
      // 040: iload 5
      // 042: ifeq 057
      // 045: ifnull 077
      // 048: goto 055
      // 04b: ldc2_w -3057794971516136952
      // 04e: lload 2
      // 04f: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 7
      // 057: iload 5
      // 059: lload 2
      // 05a: lconst_0
      // 05b: lcmp
      // 05c: ifle 087
      // 05f: ifeq 085
      // 062: invokeinterface a/rq.T ()La/FR; 1
      // 067: ifnonnull 083
      // 06a: goto 077
      // 06d: ldc2_w -3057794971516136952
      // 070: lload 2
      // 071: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aconst_null
      // 078: areturn
      // 079: ldc2_w -3057794971516136952
      // 07c: lload 2
      // 07d: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 7
      // 085: iload 5
      // 087: ifeq 0ba
      // 08a: aload 4
      // 08c: if_acmpeq 0bb
      // 08f: goto 09c
      // 092: ldc2_w -3057794971516136952
      // 095: lload 2
      // 096: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 0
      // 09d: aload 6
      // 09f: aload 4
      // 0a1: invokedynamic run (La/QP;La/pX;La/rq;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/QP.lambda$seenFrame$0 (La/pX;La/rq;)V, ()V ]
      // 0a6: invokestatic a/CJB.R (Ljava/lang/Runnable;)V
      // 0a9: aload 0
      // 0aa: getfield a/QP.F La/rq;
      // 0ad: goto 0ba
      // 0b0: ldc2_w -3057794971516136952
      // 0b3: lload 2
      // 0b4: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: areturn
      // 0bb: aload 0
      // 0bc: getfield a/QP.i La/jI;
      // 0bf: lload 2
      // 0c0: lconst_0
      // 0c1: lcmp
      // 0c2: ifle 107
      // 0c5: aload 7
      // 0c7: invokeinterface a/jI.f (La/rq;)V 2
      // 0cc: aload 0
      // 0cd: iload 5
      // 0cf: ifeq 104
      // 0d2: getfield a/QP.i La/jI;
      // 0d5: invokeinterface a/jI.T ()La/FR; 1
      // 0da: ifnonnull 0f6
      // 0dd: goto 0ea
      // 0e0: ldc2_w -3057794971516136952
      // 0e3: lload 2
      // 0e4: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: aconst_null
      // 0eb: areturn
      // 0ec: ldc2_w -3057794971516136952
      // 0ef: lload 2
      // 0f0: invokedynamic Ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/QP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 6
      // 0f8: aload 7
      // 0fa: aload 0
      // 0fb: getfield a/QP.i La/jI;
      // 0fe: invokeinterface a/pX.f (La/rq;La/rq;)V 3
      // 103: aload 0
      // 104: getfield a/QP.i La/jI;
      // 107: areturn
      // try (28 -> 32): 33 a/Pl
      // try (38 -> 46): 47 a/Pl
      // try (44 -> 53): 53 a/Pl
      // try (58 -> 62): 63 a/Pl
      // try (60 -> 74): 75 a/Pl
      // try (80 -> 94): 95 a/Pl
      // try (91 -> 101): 101 a/Pl
   }

   private void E(Object[] var1) {
      float[] var12 = (float[])var1[4];
      float var7 = (Float)var1[10];
      float var11 = (Float)var1[7];
      jI var5 = (jI)var1[1];
      FR var13 = (FR)var1[2];
      int var6 = (Integer)var1[3];
      rq var10 = (rq)var1[0];
      float var8 = (Float)var1[9];
      float var2 = (Float)var1[6];
      long var3 = (Long)var1[8];
      float var9 = (Float)var1[5];
      var3 = a ^ var3;
      long var14 = var3 ^ 128971531744923L;
      ia.N().K().h(n_.gJ, var10, var12x -> {
         var14 = a ^ var14;
         long var13x = var14 ^ 34478950747909L;

         jI var10000;
         label17: {
            try {
               var12x.W(a<"j">(7946, 1224949088131953320L ^ var14), var5.T(), CB.Y);
               var12x.W(a<"j">(14921, 7980491240476055533L ^ var14), var13, CB.Y);
               if (var6 == 4) {
                  var10000 = this.U;
                  break label17;
               }
            } catch (Pl var16x) {
               throw b<"Ã">(var16x, -4125904176607002331L, var14);
            }

            var10000 = this.q;
         }

         jI var15 = var10000;
         var12x.W(a<"j">(1537, 1161018875777461159L ^ var14), var15.T(), CB.Y);
         var12x.H(var9xx -> {
            var13x = a ^ var13x;
            var9xx.O(a<"j">(7973, 1729331038096086337L ^ var13x), var7);
            var9xx.O(a<"j">(26737, 1837329696750477844L ^ var13x), var9);
            var9xx.O(a<"j">(9964, 5771688356846693517L ^ var13x), var2);
            var9xx.O(a<"j">(8490, 8396300923011263299L ^ var13x), var11);
            var9xx.O(a<"j">(3100, 5623823198593828468L ^ var13x), var8);
            var9xx.S(a<"j">(1094, 3903582489072389665L ^ var13x), var12[0], var12[1], var12[2], var12[3]);
            var9xx.N(a<"j">(10615, 3620118520208843540L ^ var13x), var6);
         });
      });
   }

   private void Q(Object[] var1) {
      this.Q.r((Float)var1[2]).I((pD)var1[1]).i(xJ.P).y(true).x((Float)var1[3]).w((Integer)var1[4]);
      PU.l(this.G, (rq)var1[0], this.Q, this.h);
   }

   private void U(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (this.h != null) {
            return;
         }
      } catch (Pl var5) {
         throw b<"Ã">(var5, -3304866493291358790L, var2);
      }

      pX var4 = ia.N().K();
      this.h = var4.A(ef.I, false);
      this.i = var4.A(ef.I, false);
      this.U = var4.A(ef.I, false);
      this.q = var4.A(ef.I, false);
   }

   static {
      a();
      long var11 = a ^ 99508527560838L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[10];
      int var18 = 0;
      String var17 = "ÉHæ\u0006ô\u0093È3®\u009fw\u0097l\u0087\u008cJØI\bð\u001e\u008fÓý\u0081å\u0088y\u0082ë\u008dt °ÔÖ\u001ckÿu\u008a\u0013úÁ¼\u0007\u0095«çÇ\u009f&a9îï\u0085\u009eQÜ\u0011Í¯s% ¾\u009aê\u001cQQ'Ø\u001cü»6·vûñ5|Ã& µoÔnrµ'XÞ\u009a* «cÍ£íÌï~ú¥<>8î\u0015ÜK d8®_·~¶\u0005\u0015ØùûTk qæâò$\u00adüj¬¦\u0081\u009dgXÑ(\u0088<\nUÁS²L®Õ¡\baÊü\u0005\u0010ó\u001föØ®WüÑ\u0011½\ng8²£\u0000 zí-\u001c°Ûö\u001eø\u0087$Ó\u0002âøªz\u007fR½â\u0097r:½°9HH'\u008a\u008c\u0018\u00adI\u0018\u0004¹k¢éQ\u0086pPN:;H\u001b½ýÇË©q\u0016";
      int var19 = "ÉHæ\u0006ô\u0093È3®\u009fw\u0097l\u0087\u008cJØI\bð\u001e\u008fÓý\u0081å\u0088y\u0082ë\u008dt °ÔÖ\u001ckÿu\u008a\u0013úÁ¼\u0007\u0095«çÇ\u009f&a9îï\u0085\u009eQÜ\u0011Í¯s% ¾\u009aê\u001cQQ'Ø\u001cü»6·vûñ5|Ã& µoÔnrµ'XÞ\u009a* «cÍ£íÌï~ú¥<>8î\u0015ÜK d8®_·~¶\u0005\u0015ØùûTk qæâò$\u00adüj¬¦\u0081\u009dgXÑ(\u0088<\nUÁS²L®Õ¡\baÊü\u0005\u0010ó\u001föØ®WüÑ\u0011½\ng8²£\u0000 zí-\u001c°Ûö\u001eø\u0087$Ó\u0002âøªz\u007fR½â\u0097r:½°9HH'\u008a\u008c\u0018\u00adI\u0018\u0004¹k¢éQ\u0086pPN:;H\u001b½ýÇË©q\u0016"
         .length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     c = var20;
                     d = new ConcurrentHashMap();
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[4];
                     int var4 = 0;
                     String var5 = "æâ\u000b\u008f+u©\u001f×Ú\u007fØ¿Ïv×";
                     int var6 = "æâ\u000b\u008f+u©\u001f×Ú\u007fØ¿Ïv×".length();
                     byte var3 = 0;

                     label36:
                     while (true) {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        long[] var28 = var0;
                        var10001 = var4++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
                           byte[] var10 = var1.doFinal(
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var3 >= var6) {
                                    g = (int)var0[2];
                                    u = (int)var0[0];
                                    K = (int)var0[1];
                                    b = (int)var0[3];
                                    E = (int)var0[0];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "eÍ\u0006G\b\u009a\u0018\u0086ýkº\u0017]\u0096B©";
                                 var6 = "eÍ\u0006G\b\u009a\u0018\u0086ýkº\u0017]\u0096B©".length();
                                 var3 = 0;
                           }

                           byte var34 = var3;
                           var3 += 8;
                           var7 = var5.substring(var34, var3).getBytes("ISO-8859-1");
                           var28 = var0;
                           var10001 = var4++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "7ú\u0090â½\u0001\u009c\u009cÀ¶¥c\u008eÙ\u0097¼ì\u0019\u0010\u000e.OæÃ\u0088\u001c\u008aË°Ôý\u0001 _'báã\u001fEQw\u0086¦Ç9Ò[4éåeÝk¬\"Æ\u001d\u0083Vê\u0015^]r";
                  var19 = "7ú\u0090â½\u0001\u009c\u009cÀ¶¥c\u008eÙ\u0097¼ì\u0019\u0010\u000e.OæÃ\u0088\u001c\u008aË°Ôý\u0001 _'báã\u001fEQw\u0086¦Ç9Ò[4éåeÝk¬\"Æ\u001d\u0083Vê\u0015^]r"
                     .length();
                  var16 = ' ';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27417;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/QP", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/QP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 53;
         case 2 -> 16;
         case 3 -> 5;
         case 4 -> 41;
         case 5 -> 39;
         case 6 -> 49;
         case 7 -> 45;
         case 8 -> 33;
         case 9 -> 30;
         case 10 -> 10;
         case 11 -> 15;
         case 12 -> 40;
         case 13 -> 11;
         case 14 -> 19;
         case 15 -> 4;
         case 16 -> 61;
         case 17 -> 32;
         case 18 -> 51;
         case 19 -> 55;
         case 20 -> 60;
         case 21 -> 27;
         case 22 -> 28;
         case 23 -> 13;
         case 24 -> 22;
         case 25 -> 25;
         case 26 -> 36;
         case 27 -> 12;
         case 28 -> 43;
         case 29 -> 44;
         case 30 -> 42;
         case 31 -> 47;
         case 32 -> 34;
         case 33 -> 31;
         case 34 -> 50;
         case 35 -> 23;
         case 36 -> 26;
         case 37 -> 52;
         case 38 -> 1;
         case 39 -> 21;
         case 40 -> 7;
         case 41 -> 6;
         case 42 -> 56;
         case 43 -> 63;
         case 44 -> 14;
         case 45 -> 0;
         case 46 -> 9;
         case 47 -> 18;
         case 48 -> 17;
         case 49 -> 38;
         case 50 -> 54;
         case 51 -> 35;
         case 52 -> 29;
         case 53 -> 8;
         case 54 -> 59;
         case 55 -> 24;
         case 56 -> 48;
         case 57 -> 46;
         case 58 -> 20;
         case 59 -> 58;
         case 60 -> 62;
         case 61 -> 57;
         case 62 -> 2;
         default -> 3;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "^A\nb";
      j[1] = "88up";
      j[2] = "c64h";
      j[3] = boolean.class;
      k[3] = "java/lang/Boolean";
      j[4] = "\u000b\u0015>M~[\u0000\u001a/\u0002\u001fU\u000b\u0011+X";
      j[5] = ".\u0015A\tdE}\u0000AQ\u0007\u0016\u0017WE\f<A~\u001d\u000bAb{";
      j[6] = "i\u0018\npJi;\u001b_\u001a\u001b\f-FMp\t`*BO\u001a\t3/\u0013Ov\u000e7-y";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, QP.class.getClassLoader());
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

      String var6 = k[var4];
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
            var12 = b(329165929557313L, 0L);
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

      String var6 = k[var4];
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
            var23 = b(329165929557313L, 0L);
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
            var23 = b(329165929557313L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'j' && var8 != 'E' && var8 != 'r' && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 195) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'E') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("a/QP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
