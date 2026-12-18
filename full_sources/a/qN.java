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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class qN extends OO {
   private static final vQ Iz;
   private static final G4 Ia;
   private static final IO IR;
   public final M8 Ij;
   private final float[] IJ;
   private @Nullable Po II;
   private @Nullable nP IM;
   private @Nullable f IE;
   private @Nullable pD IS;
   private @Nullable Object IG;
   private static final long bb = odd.VG(MethodHandles.lookup().lookupClass());
   private static final long db;
   private static final Object[] eb = new Object[7];
   private static final String[] gb = new String[7];

   public qN() {
      long var1 = bb ^ 30111568637595L;
      super();
      this.Ij = new M8(this, false, Kw.H);
      this.IJ = new float[(int)db];
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      this.II = var4;
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = bb ^ 130081831361785L;
      int var7 = (int)db;
      float var8 = 2.0F * var7 + 1.3333334F * (var7 - 1);
      this.I(Math.clamp(var8, var1, var2), Math.clamp(12.0F, var3, var4));
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qN.bb J
      // 003: ldc2_w 90943599132440
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 46123481385083
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -6776775350872774067
      // 014: lload 2
      // 015: invokedynamic G (JJ)[I bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: getfield a/qN.FL La/MW;
      // 01e: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 021: checkcast a/Kb
      // 024: astore 7
      // 026: aload 0
      // 027: getfield a/qN.II La/Po;
      // 02a: astore 8
      // 02c: astore 6
      // 02e: aload 0
      // 02f: invokevirtual a/qN.q ()La/f;
      // 032: astore 9
      // 034: aload 7
      // 036: ifnull 08c
      // 039: aload 8
      // 03b: ifnull 08c
      // 03e: goto 04b
      // 041: ldc2_w -6776547670401423736
      // 044: lload 2
      // 045: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 9
      // 04d: aload 6
      // 04f: ifnonnull 071
      // 052: goto 05f
      // 055: ldc2_w -6776547670401423736
      // 058: lload 2
      // 059: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: ifnull 08c
      // 062: goto 06f
      // 065: ldc2_w -6776547670401423736
      // 068: lload 2
      // 069: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: aload 9
      // 071: invokevirtual a/f.E ()Z
      // 074: ifne 08c
      // 077: aload 7
      // 079: invokevirtual a/Kb.B ()La/sh;
      // 07c: ifnonnull 097
      // 07f: goto 08c
      // 082: ldc2_w -6776547670401423736
      // 085: lload 2
      // 086: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: return
      // 08d: ldc2_w -6776547670401423736
      // 090: lload 2
      // 091: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 0
      // 098: aload 6
      // 09a: ifnonnull 0f7
      // 09d: getfield a/qN.IM La/nP;
      // 0a0: ifnull 0d8
      // 0a3: goto 0b0
      // 0a6: ldc2_w -6776547670401423736
      // 0a9: lload 2
      // 0aa: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 0
      // 0b1: aload 6
      // 0b3: ifnonnull 133
      // 0b6: goto 0c3
      // 0b9: ldc2_w -6776547670401423736
      // 0bc: lload 2
      // 0bd: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: getfield a/qN.IE La/f;
      // 0c6: aload 9
      // 0c8: if_acmpeq 0fc
      // 0cb: goto 0d8
      // 0ce: ldc2_w -6776547670401423736
      // 0d1: lload 2
      // 0d2: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: aload 8
      // 0db: getstatic a/od.L La/od;
      // 0de: aload 9
      // 0e0: invokevirtual a/f.L ()La/vZ;
      // 0e3: invokevirtual a/Po.x (La/pD;La/vZ;)La/nP;
      // 0e6: putfield a/qN.IM La/nP;
      // 0e9: aload 0
      // 0ea: goto 0f7
      // 0ed: ldc2_w -6776547670401423736
      // 0f0: lload 2
      // 0f1: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 9
      // 0f9: putfield a/qN.IE La/f;
      // 0fc: aload 0
      // 0fd: getfield a/qN.IM La/nP;
      // 100: aload 0
      // 101: aload 7
      // 103: lload 4
      // 105: aload 8
      // 107: bipush 3
      // 108: anewarray 154
      // 10b: dup_x1
      // 10c: swap
      // 10d: bipush 2
      // 10e: swap
      // 10f: aastore
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 1
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: invokevirtual a/qN.U ([Ljava/lang/Object;)La/pD;
      // 121: getstatic a/qN.Iz La/vQ;
      // 124: invokeinterface a/nP.Q (La/pD;La/t;)V 3
      // 129: aload 7
      // 12b: aload 0
      // 12c: getfield a/qN.IJ [F
      // 12f: invokevirtual a/Kb.o ([F)V
      // 132: aload 0
      // 133: invokevirtual a/qN.s ()F
      // 136: fconst_2
      // 137: fdiv
      // 138: fstore 10
      // 13a: aload 1
      // 13b: fconst_1
      // 13c: invokeinterface a/KN.Z (F)V 2
      // 141: bipush 0
      // 142: istore 11
      // 144: iload 11
      // 146: aload 0
      // 147: getfield a/qN.IJ [F
      // 14a: arraylength
      // 14b: if_icmpge 183
      // 14e: ldc 12.0
      // 150: aload 0
      // 151: getfield a/qN.IJ [F
      // 154: iload 11
      // 156: faload
      // 157: fmul
      // 158: fstore 12
      // 15a: aload 6
      // 15c: iload 11
      // 15e: i2f
      // 15f: ldc 3.3333335
      // 161: fmul
      // 162: fstore 13
      // 164: aload 1
      // 165: fload 13
      // 167: fload 10
      // 169: fload 12
      // 16b: fconst_2
      // 16c: fdiv
      // 16d: fsub
      // 16e: fconst_2
      // 16f: fload 12
      // 171: getstatic a/qN.Ia La/G4;
      // 174: aload 0
      // 175: getfield a/qN.IM La/nP;
      // 178: invokeinterface a/KN.R (FFFFLa/G4;La/Is;)V 7
      // 17d: iinc 11 1
      // 180: ifnull 144
      // 183: return
      // try (25 -> 29): 30 a/Pl
      // try (27 -> 37): 38 a/Pl
      // try (34 -> 43): 44 a/Pl
      // try (49 -> 54): 55 a/Pl
      // try (51 -> 60): 60 a/Pl
      // try (64 -> 69): 70 a/Pl
      // try (67 -> 77): 78 a/Pl
      // try (74 -> 85): 86 a/Pl
      // try (82 -> 98): 99 a/Pl
   }

   private pD U(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/qN.bb J
      // 00f: lload 3
      // 010: lxor
      // 011: lstore 3
      // 012: ldc2_w -620925295265858341
      // 015: lload 3
      // 016: invokedynamic G (JJ)[I bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: astore 6
      // 01d: aload 0
      // 01e: getfield a/qN.Ij La/M8;
      // 021: invokevirtual a/M8.U ()Z
      // 024: ifeq 03d
      // 027: aload 1
      // 028: bipush 0
      // 029: aaload
      // 02a: checkcast a/Kb
      // 02d: invokevirtual a/Kb.H ()La/ss;
      // 030: goto 049
      // 033: ldc2_w -620699813750656994
      // 036: lload 3
      // 037: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 1
      // 03e: bipush 2
      // 03f: aaload
      // 040: checkcast a/Po
      // 043: getstatic a/qN.IR La/IO;
      // 046: invokevirtual a/Po.A (La/IO;)La/pD;
      // 049: astore 7
      // 04b: ldc2_w 6337419869905079039
      // 04e: lload 3
      // 04f: lcmp
      // 050: ifle 058
      // 053: aload 6
      // 055: ifnonnull 09b
      // 058: aload 0
      // 059: lconst_1
      // 05a: lload 3
      // 05b: lcmp
      // 05c: ifgt 089
      // 05f: getfield a/qN.IS La/pD;
      // 062: ifnull 088
      // 065: goto 072
      // 068: ldc2_w -620699813750656994
      // 06b: lload 3
      // 06c: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 7
      // 074: aload 0
      // 075: getfield a/qN.IG Ljava/lang/Object;
      // 078: if_acmpeq 103
      // 07b: goto 088
      // 07e: ldc2_w -620699813750656994
      // 081: lload 3
      // 082: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 0
      // 089: aload 7
      // 08b: putfield a/qN.IG Ljava/lang/Object;
      // 08e: goto 09b
      // 091: ldc2_w -620699813750656994
      // 094: lload 3
      // 095: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 0
      // 09c: aload 7
      // 09e: dup
      // 09f: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0a2: pop
      // 0a3: astore 8
      // 0a5: bipush 0
      // 0a6: istore 9
      // 0a8: aload 8
      // 0aa: aload 6
      // 0ac: ifnonnull 0fd
      // 0af: iload 9
      // 0b1: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/ss, a/sz ]
      // 0b6: lookupswitch 69 2 0 36 1 51
      // 0d0: ldc2_w -620699813750656994
      // 0d3: lload 3
      // 0d4: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/qN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 8
      // 0dc: checkcast a/ss
      // 0df: astore 10
      // 0e1: aload 10
      // 0e3: invokestatic a/zb.O (La/ss;)La/pD;
      // 0e6: goto 100
      // 0e9: aload 8
      // 0eb: checkcast a/sz
      // 0ee: astore 11
      // 0f0: aload 11
      // 0f2: invokestatic a/C0b.k (La/pD;)La/od;
      // 0f5: invokestatic a/zb.e (La/od;)La/pD;
      // 0f8: goto 100
      // 0fb: aload 7
      // 0fd: checkcast a/pD
      // 100: putfield a/qN.IS La/pD;
      // 103: aload 0
      // 104: getfield a/qN.IS La/pD;
      // 107: areturn
      // try (16 -> 26): 26 a/Pl
      // try (41 -> 50): 51 a/Pl
      // try (43 -> 59): 60 a/Pl
      // try (55 -> 67): 68 a/Pl
      // try (80 -> 86): 86 a/Pl
   }

   static {
      long var12 = bb ^ 133466860141247L;
      f();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var12 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var12 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = -2015604313229751307L;
      byte[] var11 = var7.doFinal(
         new byte[]{
            (byte)(var9 >>> 56),
            (byte)(var9 >>> 48),
            (byte)(var9 >>> 40),
            (byte)(var9 >>> 32),
            (byte)(var9 >>> 24),
            (byte)(var9 >>> 16),
            (byte)(var9 >>> 8),
            (byte)var9
         }
      );
      long var16 = (var11[0] & 255L) << 56
         | (var11[1] & 255L) << 48
         | (var11[2] & 255L) << 40
         | (var11[3] & 255L) << 32
         | (var11[4] & 255L) << 24
         | (var11[5] & 255L) << 16
         | (var11[6] & 255L) << 8
         | var11[7] & 255L;
      byte var10001 = -1;
      db = var16;
      Cipher var2;
      var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var12 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var12 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -8278549474560354207L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var18 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      var10001 = -1;
      long var0 = var18;
      Iz = vQ.Q(var0, Lx.h);
      Ia = G4.k(1.0);
      IR = new IO(c1.n, 1.0F);
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (gb[var4] != null) {
         return var4;
      }

      Object var5 = eb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 3;
         case 2 -> 17;
         case 3 -> 54;
         case 4 -> 45;
         case 5 -> 61;
         case 6 -> 33;
         case 7 -> 2;
         case 8 -> 52;
         case 9 -> 11;
         case 10 -> 37;
         case 11 -> 30;
         case 12 -> 60;
         case 13 -> 29;
         case 14 -> 0;
         case 15 -> 18;
         case 16 -> 32;
         case 17 -> 55;
         case 18 -> 44;
         case 19 -> 15;
         case 20 -> 16;
         case 21 -> 39;
         case 22 -> 5;
         case 23 -> 7;
         case 24 -> 22;
         case 25 -> 23;
         case 26 -> 50;
         case 27 -> 25;
         case 28 -> 51;
         case 29 -> 21;
         case 30 -> 14;
         case 31 -> 27;
         case 32 -> 59;
         case 33 -> 40;
         case 34 -> 20;
         case 35 -> 46;
         case 36 -> 34;
         case 37 -> 9;
         case 38 -> 28;
         case 39 -> 19;
         case 40 -> 47;
         case 41 -> 1;
         case 42 -> 35;
         case 43 -> 49;
         case 44 -> 48;
         case 45 -> 12;
         case 46 -> 4;
         case 47 -> 41;
         case 48 -> 36;
         case 49 -> 6;
         case 50 -> 62;
         case 51 -> 42;
         case 52 -> 63;
         case 53 -> 26;
         case 54 -> 13;
         case 55 -> 53;
         case 56 -> 56;
         case 57 -> 24;
         case 58 -> 57;
         case 59 -> 31;
         case 60 -> 43;
         case 61 -> 38;
         case 62 -> 8;
         default -> 10;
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

      gb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      eb[0] = "t:YH";
      eb[1] = "u ";
      eb[2] = "qh\u0014\t";
      eb[3] = "1w:\u000e";
      eb[4] = "kU\u001fl{\u0010`Z\u000e#\u001a\u001ekQ\ny";
      eb[5] = "o,t`\u000fnc(o\u0012\b\u0015q>r*\u0006ya+)\u0012";
      eb[6] = "q\u0018h\u007f7<8\u001ct~U.HFb}6~+Ay88Dr\u0004cgo'u\u001f&iU";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = eb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(gb[var4], false, qN.class.getClassLoader());
            eb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = eb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = gb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            eb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  eb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(283531803740086L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = eb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = gb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            eb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(283531803740086L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  eb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(283531803740086L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 231 && var8 != 221 && var8 != 'N') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)eb[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)eb[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
