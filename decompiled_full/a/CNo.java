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

public class CNo implements L4 {
   private static final int u;
   private static final int N;
   private static final k_ Z;
   private final FZ K;
   private final yZ L;
   private final j4<k_> Q;
   private final jT k;
   private long l;
   private static final long a = odd.Oq(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   public CNo(FZ var1, yZ var2) {
      long var3 = a ^ 26513261268534L;
      super();
      this.Q = new j4<>();
      this.k = new jT(a<"w">(16654, 7528388628293396417L ^ var3), Float.NaN);
      this.l = Gp.a();
      this.K = Objects.requireNonNull(var1, null);
      this.L = Objects.requireNonNull(var2, null);
   }

   public FZ t() {
      return this.K;
   }

   public yZ A() {
      return this.L;
   }

   @Override
   public double P() {
      return this.K.G(1.0F);
   }

   @Override
   public double W() {
      return this.K.F(1.0F);
   }

   @Override
   public @Nullable k_ I(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CNo.a J
      // 03: ldc2_w 26287556502136
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 131379718311917
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 81846817573807
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w 6714559094312622324
      // 1b: lload 2
      // 1c: invokedynamic Ý (JJ)Z bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 0
      // 22: lload 4
      // 24: bipush 1
      // 25: anewarray 4
      // 28: dup_x2
      // 29: dup_x2
      // 2a: pop
      // 2b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e: bipush 0
      // 2f: swap
      // 30: aastore
      // 31: invokevirtual a/CNo.y ([Ljava/lang/Object;)V
      // 34: istore 8
      // 36: aload 0
      // 37: getfield a/CNo.Q La/j4;
      // 3a: iload 1
      // 3b: i2l
      // 3c: invokevirtual a/j4.o (J)Ljava/lang/Object;
      // 3f: checkcast a/k_
      // 42: astore 9
      // 44: aload 9
      // 46: iload 8
      // 48: ifeq c4
      // 4b: ifnonnull c2
      // 4e: goto 5b
      // 51: ldc2_w 6714322399915584959
      // 54: lload 2
      // 55: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: iload 1
      // 5d: lload 6
      // 5f: bipush 2
      // 60: anewarray 4
      // 63: dup_x2
      // 64: dup_x2
      // 65: pop
      // 66: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 69: bipush 1
      // 6a: swap
      // 6b: aastore
      // 6c: dup_x1
      // 6d: swap
      // 6e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 71: bipush 0
      // 72: swap
      // 73: aastore
      // 74: invokevirtual a/CNo.u ([Ljava/lang/Object;)La/k_;
      // 77: astore 9
      // 79: aload 0
      // 7a: iload 8
      // 7c: ifeq c1
      // 7f: getfield a/CNo.Q La/j4;
      // 82: invokevirtual a/j4.N ()I
      // 85: sipush 15386
      // 88: ldc2_w 2510813049728464536
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic w (IJ)I bsm=a/CNo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: if_icmpne b6
      // 95: goto a2
      // 98: ldc2_w 6714322399915584959
      // 9b: lload 2
      // 9c: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: aload 0
      // a3: getfield a/CNo.Q La/j4;
      // a6: invokevirtual a/j4.E ()V
      // a9: goto b6
      // ac: ldc2_w 6714322399915584959
      // af: lload 2
      // b0: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: aload 0
      // b7: getfield a/CNo.Q La/j4;
      // ba: iload 1
      // bb: i2l
      // bc: aload 9
      // be: invokevirtual a/j4.F (JLjava/lang/Object;)Ljava/lang/Object;
      // c1: pop
      // c2: aload 9
      // c4: getstatic a/CNo.Z La/k_;
      // c7: if_acmpne d8
      // ca: aconst_null
      // cb: goto da
      // ce: ldc2_w 6714322399915584959
      // d1: lload 2
      // d2: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: aload 9
      // da: areturn
      // try (37 -> 41): 42 a/Pl
      // try (66 -> 77): 78 a/Pl
      // try (69 -> 85): 86 a/Pl
      // try (98 -> 102): 102 a/Pl
   }

   @Override
   public double O(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CNo.a J
      // 03: ldc2_w 82072809901803
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 46388426138494
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -1027459916316085145
      // 14: lload 3
      // 15: invokedynamic Ý (JJ)Z bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: lload 5
      // 1d: bipush 1
      // 1e: anewarray 4
      // 21: dup_x2
      // 22: dup_x2
      // 23: pop
      // 24: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27: bipush 0
      // 28: swap
      // 29: aastore
      // 2a: invokevirtual a/CNo.y ([Ljava/lang/Object;)V
      // 2d: istore 7
      // 2f: iload 1
      // 30: i2l
      // 31: sipush 18632
      // 34: ldc2_w 7532577832752525019
      // 37: lload 3
      // 38: lxor
      // 39: invokedynamic w (IJ)I bsm=a/CNo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: lshl
      // 3f: iload 2
      // 40: i2l
      // 41: getstatic a/CNo.e J
      // 44: land
      // 45: lor
      // 46: lstore 8
      // 48: aload 0
      // 49: getfield a/CNo.k La/jT;
      // 4c: lload 8
      // 4e: invokevirtual a/jT.j (J)F
      // 51: fstore 10
      // 53: fload 10
      // 55: iload 7
      // 57: ifeq c3
      // 5a: invokestatic java/lang/Float.isNaN (F)Z
      // 5d: ifeq c1
      // 60: goto 6d
      // 63: ldc2_w -1027579465863855828
      // 66: lload 3
      // 67: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: aload 0
      // 6e: iload 7
      // 70: ifeq b6
      // 73: goto 80
      // 76: ldc2_w -1027579465863855828
      // 79: lload 3
      // 7a: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: getfield a/CNo.K La/FZ;
      // 83: iload 1
      // 84: iload 2
      // 85: invokevirtual a/FZ.f (II)F
      // 88: fstore 10
      // 8a: aload 0
      // 8b: getfield a/CNo.k La/jT;
      // 8e: invokevirtual a/jT.N ()I
      // 91: sipush 14675
      // 94: ldc2_w 4249212268809346883
      // 97: lload 3
      // 98: lxor
      // 99: invokedynamic w (IJ)I bsm=a/CNo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: if_icmpne b5
      // a1: aload 0
      // a2: getfield a/CNo.k La/jT;
      // a5: invokevirtual a/jT.Z ()V
      // a8: goto b5
      // ab: ldc2_w -1027579465863855828
      // ae: lload 3
      // af: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: aload 0
      // b6: getfield a/CNo.k La/jT;
      // b9: lload 8
      // bb: fload 10
      // bd: invokevirtual a/jT.k (JF)F
      // c0: pop
      // c1: fload 10
      // c3: f2d
      // c4: dreturn
      // try (45 -> 50): 51 a/Pl
      // try (48 -> 58): 59 a/Pl
      // try (68 -> 80): 81 a/Pl
   }

   @Override
   public long J() {
      return Gp.a();
   }

   private k_ u(Object[] var1) {
      int var2 = (Integer)var1[0];
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      OW var5 = this.K.H(var2);

      try {
         if (var5 == null) {
            return Z;
         }
      } catch (Pl var6) {
         throw b<"Ý">(var6, 7626304016332659015L, var3);
      }

      return new k_(var2, var5.S(1.0F), var5.y(), var5.r(), var5.Q(), var5.w(), var5.J(), var5.c(), var5.G(), var5.D());
   }

   private void y(Object[] param1) {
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
      // 0c: getstatic a/CNo.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 7896175019944667214
      // 15: lload 2
      // 16: invokedynamic Ý (JJ)Z bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: iload 4
      // 1f: invokestatic a/Gp.a ()J
      // 22: lstore 5
      // 24: ifeq 59
      // 27: lload 5
      // 29: aload 0
      // 2a: getfield a/CNo.l J
      // 2d: lcmp
      // 2e: ifeq 5f
      // 31: goto 3e
      // 34: ldc2_w 7895986716994477317
      // 37: lload 2
      // 38: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: getfield a/CNo.Q La/j4;
      // 42: invokevirtual a/j4.E ()V
      // 45: aload 0
      // 46: getfield a/CNo.k La/jT;
      // 49: invokevirtual a/jT.Z ()V
      // 4c: goto 59
      // 4f: ldc2_w 7895986716994477317
      // 52: lload 2
      // 53: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 0
      // 5a: lload 5
      // 5c: putfield a/CNo.l J
      // 5f: return
      // try (19 -> 25): 26 a/Pl
      // try (20 -> 36): 37 a/Pl
   }

   static {
      a();
      long var5 = a ^ 87975366515706L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[6];
      int var10 = 0;
      String var11 = "½û\u000bhB*¬VS^þöåÆ\u0000ØªÒOÏ\u0010~Ø3abìÃ4ü\u008a½";
      int var12 = "½û\u000bhB*¬VS^þöåÆ\u0000ØªÒOÏ\u0010~Ø3abìÃ4ü\u008a½".length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var19 = var13;
         var10001 = var10++;
         long var24 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var15 = var24;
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
            long var31 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var9 >= var12) {
                     b = var13;
                     c = new ConcurrentHashMap();
                     u = a<"w">(24238, var5 ^ 5534775741179063720L);
                     N = a<"w">(16334, var5 ^ 1077376788794051785L);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7292633894053195857L;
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
                     e = var27;
                     Z = new k_(-1, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0F, 0.0F, 0.0F, 0.0F);
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "\u0091_\u0016\u0092_\n\u0018§°ú¿Ë\f\u0085<:";
                  var12 = "\u0091_\u0016\u0092_\n\u0018§°ú¿Ë\f\u0085<:".length();
                  var9 = 0;
            }

            byte var22 = var9;
            var9 += 8;
            var14 = var11.substring(var22, var9).getBytes("ISO-8859-1");
            var19 = var13;
            var10001 = var10++;
            var24 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6062;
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
         throw new RuntimeException("a/CNo", var15);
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
         throw new RuntimeException("a/CNo" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 13;
         case 1 -> 52;
         case 2 -> 14;
         case 3 -> 32;
         case 4 -> 0;
         case 5 -> 39;
         case 6 -> 31;
         case 7 -> 28;
         case 8 -> 23;
         case 9 -> 40;
         case 10 -> 6;
         case 11 -> 18;
         case 12 -> 12;
         case 13 -> 4;
         case 14 -> 15;
         case 15 -> 56;
         case 16 -> 37;
         case 17 -> 51;
         case 18 -> 21;
         case 19 -> 25;
         case 20 -> 61;
         case 21 -> 59;
         case 22 -> 30;
         case 23 -> 34;
         case 24 -> 60;
         case 25 -> 41;
         case 26 -> 47;
         case 27 -> 53;
         case 28 -> 16;
         case 29 -> 48;
         case 30 -> 20;
         case 31 -> 49;
         case 32 -> 8;
         case 33 -> 5;
         case 34 -> 11;
         case 35 -> 57;
         case 36 -> 29;
         case 37 -> 2;
         case 38 -> 54;
         case 39 -> 58;
         case 40 -> 7;
         case 41 -> 22;
         case 42 -> 63;
         case 43 -> 42;
         case 44 -> 3;
         case 45 -> 35;
         case 46 -> 26;
         case 47 -> 46;
         case 48 -> 62;
         case 49 -> 9;
         case 50 -> 10;
         case 51 -> 55;
         case 52 -> 45;
         case 53 -> 33;
         case 54 -> 24;
         case 55 -> 19;
         case 56 -> 43;
         case 57 -> 27;
         case 58 -> 50;
         case 59 -> 36;
         case 60 -> 38;
         case 61 -> 1;
         case 62 -> 44;
         default -> 17;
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
      f[0] = ",A>\n_";
      f[1] = "!p\u0001\u0000";
      f[2] = "\"8\\5";
      f[3] = boolean.class;
      g[3] = "java/lang/Boolean";
      f[4] = "\\\u0012|@9gW\u001dm\u000fXi\\\u0016iU";
      f[5] = "]\u001a4\u001e~D\u0006X6.)\u007fNQ W.\u0004Y\u0018*.1O[\u0018*U&\u0006Qa";
      f[6] = "-u[\"\t'l?\\+y9\u0017wC<\u001d,v-\u0016y\u0013I";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, CNo.class.getClassLoader());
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
            var12 = b(297629243169707L, 0L);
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
            var23 = b(297629243169707L, 0L);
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
            var23 = b(297629243169707L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 'G' && var8 != 193 && var8 != 203) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'G') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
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
         throw new RuntimeException("a/CNo" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
