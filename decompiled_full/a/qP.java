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

public class qP extends OB {
   public static final float Fh = 240.0F;
   public static final float FL = 74.0F;
   private static final int FI;
   private static final float FJ = 5.6F;
   private static final float FX = 100.0F;
   private static final float FS = 40.0F;
   private static final IO F2;
   private static final IO[] Fz;
   public final Mk FQ = new Mk(this, 0.0F, Kw.H);
   public final fh Fi = new fh();
   private @Nullable Po Fg;
   private static final long ab = odd.qH(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[7];
   private static final String[] ib = new String[7];

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      this.Fg = var4;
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
      // 00: getstatic a/qP.ab J
      // 03: ldc2_w 108559765467056
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -9073108038782492213
      // 0c: lload 5
      // 0e: invokedynamic W (JJ)[La/AY; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: fload 2
      // 16: aload 7
      // 18: ifnonnull 40
      // 1b: invokestatic java/lang/Float.isFinite (F)Z
      // 1e: ifeq 3e
      // 21: goto 2f
      // 24: ldc2_w -9073297060163427756
      // 27: lload 5
      // 29: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: fload 2
      // 30: goto 44
      // 33: ldc2_w -9073297060163427756
      // 36: lload 5
      // 38: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: ldc 240.0
      // 40: fload 1
      // 41: invokestatic java/lang/Math.max (FF)F
      // 44: fstore 8
      // 46: fload 4
      // 48: aload 7
      // 4a: ifnonnull 73
      // 4d: invokestatic java/lang/Float.isFinite (F)Z
      // 50: ifeq 71
      // 53: goto 61
      // 56: ldc2_w -9073297060163427756
      // 59: lload 5
      // 5b: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: fload 4
      // 63: goto 77
      // 66: ldc2_w -9073297060163427756
      // 69: lload 5
      // 6b: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: ldc 240.0
      // 73: fload 3
      // 74: invokestatic java/lang/Math.max (FF)F
      // 77: fstore 9
      // 79: aload 0
      // 7a: fload 8
      // 7c: fload 9
      // 7e: invokevirtual a/qP.I (FF)V
      // 81: bipush 0
      // 82: istore 10
      // 84: iload 10
      // 86: aload 0
      // 87: invokevirtual a/qP.x ()I
      // 8a: if_icmpge b2
      // 8d: aload 0
      // 8e: iload 10
      // 90: invokevirtual a/qP.K (I)La/OB;
      // 93: astore 11
      // 95: aload 7
      // 97: aload 11
      // 99: fload 8
      // 9b: fload 8
      // 9d: fload 9
      // 9f: fload 9
      // a1: invokevirtual a/OB.r (FFFF)V
      // a4: aload 0
      // a5: aload 11
      // a7: fconst_0
      // a8: fconst_0
      // a9: invokevirtual a/qP.I (La/OB;FF)V
      // ac: iinc 10 1
      // af: ifnull 84
      // b2: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (28 -> 33): 34 a/Pl
      // try (31 -> 40): 40 a/Pl
   }

   @Override
   protected void f(CFR param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qP.ab J
      // 03: ldc2_w 65411523886894
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5947990182564475221
      // 0b: lload 2
      // 0c: invokedynamic W (JJ)[La/AY; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 3b
      // 19: invokevirtual a/CFR.s ()La/OB;
      // 1c: aload 0
      // 1d: if_acmpne a4
      // 20: goto 2d
      // 23: ldc2_w 5947977083056042698
      // 26: lload 2
      // 27: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 1
      // 2e: goto 3b
      // 31: ldc2_w 5947977083056042698
      // 34: lload 2
      // 35: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 4
      // 3d: ifnonnull 64
      // 40: invokevirtual a/CFR.N ()La/tI;
      // 43: getstatic a/tI.E La/tI;
      // 46: if_acmpeq a4
      // 49: goto 56
      // 4c: ldc2_w 5947977083056042698
      // 4f: lload 2
      // 50: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 1
      // 57: goto 64
      // 5a: ldc2_w 5947977083056042698
      // 5d: lload 2
      // 5e: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: invokevirtual a/CFR.r ()F
      // 67: fconst_0
      // 68: fcmpl
      // 69: ifeq a4
      // 6c: aload 0
      // 6d: getfield a/qP.Fi La/fh;
      // 70: aload 1
      // 71: invokevirtual a/CFR.r ()F
      // 74: fconst_0
      // 75: fcmpl
      // 76: aload 4
      // 78: ifnonnull 99
      // 7b: goto 88
      // 7e: ldc2_w 5947977083056042698
      // 81: lload 2
      // 82: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: ifle 9c
      // 8b: goto 98
      // 8e: ldc2_w 5947977083056042698
      // 91: lload 2
      // 92: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: bipush 1
      // 99: goto 9d
      // 9c: bipush -1
      // 9d: invokevirtual a/fh.F (I)V
      // a0: aload 1
      // a1: invokevirtual a/CFR.c ()V
      // a4: return
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (27 -> 36): 37 a/Pl
      // try (41 -> 53): 54 a/Pl
      // try (45 -> 59): 60 a/Pl
   }

   @Override
   public void A(KN var1) {
      long var2 = ab ^ 77264179154001L;
      AY[] var10000 = d<"W">(-6776513680166960598L, var2);
      Po var5 = this.Fg;
      AY[] var4 = var10000;

      try {
         if (var5 == null) {
            return;
         }
      } catch (Pl var14) {
         throw d<"W">(var14, -6776782072793087563L, var2);
      }

      float var6 = this.P() / 2.0F;
      float var7 = this.s() / 2.0F;
      float var8 = this.FQ.V();
      var1.R();
      var1.Z(1.0F);
      float var9 = 12.413794F;
      int var10 = 0;

      while (true) {
         if (var10 < b<"z">(9444, 4653986056839709795L ^ var2)) {
            float var11 = var10 * var9 - 90.0F;

            try {
               if (var4 != null) {
                  break;
               }

               var1.L(var6, var7, 74.5F, 1.0F, var11, var11 + 5.6F, var5.h(F2));
               var10++;
               if (var4 == null) {
                  continue;
               }
            } catch (Pl var13) {
               throw d<"W">(var13, -6776782072793087563L, var2);
            }
         }

         var1.p();
         break;
      }

      float var15 = 40.0F / Fz.length;
      var1.R();
      var1.j(var6, var7);
      var1.Y((float)Math.toRadians(var8));
      var1.l(1.0F, 8.0F);
      int var16 = 0;

      while (true) {
         if (var16 < Fz.length) {
            try {
               if (var4 != null) {
                  break;
               }

               var1.L(0.0F, 0.0F, var15 * (var16 + 1), var15, -140.0F, -40.0F, var5.h(Fz[var16]));
               var16++;
               if (var4 == null) {
                  continue;
               }
            } catch (Pl var12) {
               throw d<"W">(var12, -6776782072793087563L, var2);
            }
         }

         var1.p();
         var1.p();
         break;
      }
   }

   private static IO[] u(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 1
      // 15: pop
      // 16: getstatic a/qP.ab J
      // 19: lload 2
      // 1a: lxor
      // 1b: lstore 2
      // 1c: bipush 4
      // 1d: newarray 6
      // 1f: dup
      // 20: bipush 0
      // 21: fconst_0
      // 22: fastore
      // 23: dup
      // 24: bipush 1
      // 25: ldc 0.45
      // 27: fastore
      // 28: dup
      // 29: bipush 2
      // 2a: ldc 0.75
      // 2c: fastore
      // 2d: dup
      // 2e: bipush 3
      // 2f: fconst_1
      // 30: fastore
      // 31: astore 4
      // 33: bipush 4
      // 34: newarray 6
      // 36: dup
      // 37: bipush 0
      // 38: ldc 0.21
      // 3a: fastore
      // 3b: dup
      // 3c: bipush 1
      // 3d: ldc 0.15
      // 3f: fastore
      // 40: dup
      // 41: bipush 2
      // 42: ldc 0.045
      // 44: fastore
      // 45: dup
      // 46: bipush 3
      // 47: fconst_0
      // 48: fastore
      // 49: astore 5
      // 4b: iload 1
      // 4c: anewarray 243
      // 4f: astore 6
      // 51: bipush 0
      // 52: istore 7
      // 54: iload 7
      // 56: iload 1
      // 57: if_icmpge f2
      // 5a: iload 7
      // 5c: i2f
      // 5d: ldc 0.5
      // 5f: fadd
      // 60: iload 1
      // 61: i2f
      // 62: fdiv
      // 63: fstore 8
      // 65: bipush 1
      // 66: istore 9
      // 68: iload 9
      // 6a: aload 4
      // 6c: arraylength
      // 6d: bipush 1
      // 6e: isub
      // 6f: if_icmpge a8
      // 72: fload 8
      // 74: aload 4
      // 76: lload 2
      // 77: lconst_1
      // 78: lcmp
      // 79: iflt b4
      // 7c: iload 9
      // 7e: faload
      // 7f: ldc2_w -2168593433885408205
      // 82: lload 2
      // 83: lcmp
      // 84: ifge bf
      // 87: fcmpl
      // 88: ifle a8
      // 8b: goto 98
      // 8e: ldc2_w -4159328134995794426
      // 91: lload 2
      // 92: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: iinc 9 1
      // 9b: goto 68
      // 9e: ldc2_w -4159328134995794426
      // a1: lload 2
      // a2: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/qP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: fload 8
      // aa: aload 4
      // ac: iload 9
      // ae: bipush 1
      // af: isub
      // b0: faload
      // b1: fsub
      // b2: aload 4
      // b4: iload 9
      // b6: faload
      // b7: aload 4
      // b9: iload 9
      // bb: bipush 1
      // bc: isub
      // bd: faload
      // be: fsub
      // bf: fdiv
      // c0: fstore 10
      // c2: lload 2
      // c3: aload 6
      // c5: iload 7
      // c7: new a/IO
      // ca: dup
      // cb: getstatic a/c1.p La/c1;
      // ce: aload 5
      // d0: iload 9
      // d2: bipush 1
      // d3: isub
      // d4: faload
      // d5: aload 5
      // d7: iload 9
      // d9: faload
      // da: aload 5
      // dc: iload 9
      // de: bipush 1
      // df: isub
      // e0: faload
      // e1: fsub
      // e2: fload 10
      // e4: fmul
      // e5: fadd
      // e6: invokespecial a/IO.<init> (La/c1;F)V
      // e9: aastore
      // ea: lconst_1
      // eb: iinc 7 1
      // ee: lcmp
      // ef: ifge 54
      // f2: aload 6
      // f4: areturn
      // try (74 -> 94): 95 a/Pl
      // try (80 -> 101): 101 a/Pl
   }

   static {
      long var11 = ab ^ 14438812162317L;
      long var13 = var11 ^ 121919319170891L;
      c();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "3û3\u0003s\u008b²:¿\n\u0082\u001f§¯tÓ";
      int var5 = "3û3\u0003s\u008b²:¿\n\u0082\u001f§¯tÓ".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var16 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      bb = var6;
      db = new ConcurrentHashMap();
      FI = b<"z">(2293, var11 ^ 3869414212558765359L);
      F2 = new IO(c1.n, 0.1F);
      Object[] var17 = new Object[]{null, 5};
      var17[0] = var13;
      Fz = u(var17);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16755;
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
         throw new RuntimeException("a/qP", var15);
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
         throw new RuntimeException("a/qP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ib[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 14;
         case 1 -> 54;
         case 2 -> 17;
         case 3 -> 22;
         case 4 -> 52;
         case 5 -> 20;
         case 6 -> 5;
         case 7 -> 37;
         case 8 -> 24;
         case 9 -> 36;
         case 10 -> 26;
         case 11 -> 7;
         case 12 -> 44;
         case 13 -> 63;
         case 14 -> 1;
         case 15 -> 62;
         case 16 -> 0;
         case 17 -> 3;
         case 18 -> 39;
         case 19 -> 30;
         case 20 -> 51;
         case 21 -> 40;
         case 22 -> 29;
         case 23 -> 48;
         case 24 -> 60;
         case 25 -> 28;
         case 26 -> 59;
         case 27 -> 61;
         case 28 -> 50;
         case 29 -> 53;
         case 30 -> 4;
         case 31 -> 16;
         case 32 -> 12;
         case 33 -> 38;
         case 34 -> 23;
         case 35 -> 19;
         case 36 -> 34;
         case 37 -> 18;
         case 38 -> 43;
         case 39 -> 10;
         case 40 -> 56;
         case 41 -> 9;
         case 42 -> 35;
         case 43 -> 6;
         case 44 -> 21;
         case 45 -> 55;
         case 46 -> 15;
         case 47 -> 49;
         case 48 -> 57;
         case 49 -> 41;
         case 50 -> 27;
         case 51 -> 31;
         case 52 -> 2;
         case 53 -> 25;
         case 54 -> 42;
         case 55 -> 33;
         case 56 -> 32;
         case 57 -> 58;
         case 58 -> 13;
         case 59 -> 11;
         case 60 -> 46;
         case 61 -> 45;
         case 62 -> 47;
         default -> 8;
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

      ib[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      gb[0] = "\u00071C&";
      gb[1] = ")gN4";
      gb[2] = "\u0012\u001ce?";
      gb[3] = "L\u0001I\\~\r,";
      gb[4] = "!os9A,*`bv \"!kf,";
      gb[5] = "9V8\u0002Y\u000fg\u0014;i]4%Dy\u000f\bL#ZpiNZoLu\u0011HDf*";
      gb[6] = "z\u0015\u001d`B|-B\fc<\u001eCA\u0001zE63\u0010\u0006i\\D";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, qP.class.getClassLoader());
            gb[var4] = var5;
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(306738565415380L, 0L);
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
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
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(306738565415380L, 0L);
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
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(306738565415380L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'e' && var8 != 236 && var8 != 223 && var8 != 'u') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'e') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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
         throw new RuntimeException("a/qP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
