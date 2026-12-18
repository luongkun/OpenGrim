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

public class qJ extends OO {
   private static final float C2 = 52.0F;
   private static final float Cl = 6.0F;
   private static final int C8;
   private static final float CJ = 0.3F;
   private static final float CX = 0.7F;
   private static final IO C_;
   private static final IO Ch;
   public final Mk CC;
   private final ge C7;
   private final sQ[] CR;
   private final sQ[] Co;
   private final sQ Cr;
   private @Nullable RN Ck;
   private @Nullable wz CB;
   private @Nullable Po CT;
   private @Nullable a1 C5;
   private @Nullable a1 Cg;
   private static final long bb = odd.ZG(MethodHandles.lookup().lookupClass());
   private static final String db;
   private static final long[] eb;
   private static final ConcurrentMap gb;
   private static final Map ib;
   private static final Object[] kb = new Object[13];
   private static final String[] lb = new String[13];

   public qJ() {
      long var1 = bb ^ 75489681000472L;
      super();
      this.CC = new Mk(this, 0.0F, Kw.H);
      d<"B">(-244748817060747402L, var1);
      this.C7 = new ge();
      this.CR = new sQ[]{new sQ(), new sQ()};

      try {
         this.Co = new sQ[]{new sQ(), new sQ()};
         this.Cr = new sQ();
         if (d<"B">(-244566642750688694L, var1)) {
            d<"B">(new int[5], -244632733106130683L, var1);
         }
      } catch (Pl var4) {
         throw d<"B">(var4, -244702148230911063L, var1);
      }
   }

   @Override
   protected void j(ZE var1) {
      this.Ck = new RN(var1);
      this.CB = new wz(var1);
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      long var5 = bb ^ 131115285283650L;
      this.CT = var4;
      this.C5 = var4.Y(tG.Z, 16.0F, fQ.I, false, b<"k">(20386, 8616777809011232341L ^ var5));
      this.Cg = var4.Y(tG.Z, 14.0F, fQ.I, false, b<"k">(20386, 8616777809011232341L ^ var5));
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      this.I(Math.clamp(52.0F, var1, var2), Math.clamp(52.0F, var3, var4));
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
      // 000: getstatic a/qJ.bb J
      // 003: ldc2_w 28394164426101
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: getfield a/qJ.FL La/MW;
      // 00c: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 00f: checkcast a/Kb
      // 012: astore 5
      // 014: ldc2_w -6775903940733109733
      // 017: lload 2
      // 018: invokedynamic B (JJ)[I bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 0
      // 01e: getfield a/qJ.CT La/Po;
      // 021: astore 6
      // 023: astore 4
      // 025: aload 0
      // 026: getfield a/qJ.C5 La/a1;
      // 029: astore 7
      // 02b: aload 0
      // 02c: getfield a/qJ.Cg La/a1;
      // 02f: astore 8
      // 031: aload 5
      // 033: ifnull 0d1
      // 036: aload 0
      // 037: invokevirtual a/qJ.v ()La/ZE;
      // 03a: ifnull 0d1
      // 03d: goto 04a
      // 040: ldc2_w -6775672468018252092
      // 043: lload 2
      // 044: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aload 6
      // 04c: ifnull 0d1
      // 04f: goto 05c
      // 052: ldc2_w -6775672468018252092
      // 055: lload 2
      // 056: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 7
      // 05e: aload 4
      // 060: ifnonnull 082
      // 063: goto 070
      // 066: ldc2_w -6775672468018252092
      // 069: lload 2
      // 06a: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: ifnull 0d1
      // 073: goto 080
      // 076: ldc2_w -6775672468018252092
      // 079: lload 2
      // 07a: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 8
      // 082: ifnull 0d1
      // 085: aload 0
      // 086: aload 4
      // 088: ifnonnull 0b9
      // 08b: goto 098
      // 08e: ldc2_w -6775672468018252092
      // 091: lload 2
      // 092: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: getfield a/qJ.Ck La/RN;
      // 09b: ifnull 0d1
      // 09e: goto 0ab
      // 0a1: ldc2_w -6775672468018252092
      // 0a4: lload 2
      // 0a5: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: goto 0b9
      // 0af: ldc2_w -6775672468018252092
      // 0b2: lload 2
      // 0b3: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 4
      // 0bb: ifnonnull 0dd
      // 0be: getfield a/qJ.CB La/wz;
      // 0c1: ifnonnull 0dc
      // 0c4: goto 0d1
      // 0c7: ldc2_w -6775672468018252092
      // 0ca: lload 2
      // 0cb: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: return
      // 0d2: ldc2_w -6775672468018252092
      // 0d5: lload 2
      // 0d6: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: getfield a/qJ.Ck La/RN;
      // 0e0: aload 5
      // 0e2: invokevirtual a/RN.z (La/Kb;)V
      // 0e5: aload 4
      // 0e7: aload 5
      // 0e9: invokevirtual a/Kb.B ()La/sh;
      // 0ec: astore 9
      // 0ee: aload 0
      // 0ef: getfield a/qJ.CB La/wz;
      // 0f2: aload 9
      // 0f4: aload 0
      // 0f5: getfield a/qJ.Ck La/RN;
      // 0f8: invokevirtual a/wz.D (La/sh;La/RN;)V
      // 0fb: aload 0
      // 0fc: getfield a/qJ.C7 La/ge;
      // 0ff: aload 1
      // 100: aload 6
      // 102: aload 0
      // 103: getfield a/qJ.Ck La/RN;
      // 106: fconst_0
      // 107: fconst_0
      // 108: ldc 52.0
      // 10a: ldc 7.0
      // 10c: invokevirtual a/ge.v (La/KN;La/Po;La/RN;FFFF)V
      // 10f: ldc 66.0
      // 111: fstore 10
      // 113: fconst_0
      // 114: aload 0
      // 115: invokevirtual a/qJ.P ()F
      // 118: fload 10
      // 11a: fsub
      // 11b: invokestatic java/lang/Math.max (FF)F
      // 11e: fstore 11
      // 120: ifnonnull 164
      // 123: aload 9
      // 125: ifnonnull 165
      // 128: goto 135
      // 12b: ldc2_w -6775672468018252092
      // 12e: lload 2
      // 12f: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: aload 1
      // 136: aload 0
      // 137: getfield a/qJ.Cr La/sQ;
      // 13a: getstatic a/qJ.db Ljava/lang/String;
      // 13d: aload 7
      // 13f: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 142: fload 10
      // 144: ldc 6.0
      // 146: aload 6
      // 148: getstatic a/qJ.C_ La/IO;
      // 14b: invokevirtual a/Po.h (La/IO;)La/Is;
      // 14e: fload 11
      // 150: ldc 0.3
      // 152: ldc 0.7
      // 154: invokestatic a/sQ.j (La/KN;La/gP;FFLa/Is;FFF)V
      // 157: goto 164
      // 15a: ldc2_w -6775672468018252092
      // 15d: lload 2
      // 15e: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: return
      // 165: fconst_0
      // 166: fload 11
      // 168: aload 0
      // 169: getfield a/qJ.CC La/Mk;
      // 16c: invokevirtual a/Mk.V ()F
      // 16f: fsub
      // 170: invokestatic java/lang/Math.max (FF)F
      // 173: fstore 12
      // 175: bipush 0
      // 176: istore 13
      // 178: iload 13
      // 17a: aload 0
      // 17b: getfield a/qJ.CB La/wz;
      // 17e: invokevirtual a/wz.I ()I
      // 181: if_icmpge 232
      // 184: aload 0
      // 185: getfield a/qJ.CB La/wz;
      // 188: iload 13
      // 18a: invokevirtual a/wz.U (I)F
      // 18d: fstore 14
      // 18f: fload 14
      // 191: fconst_0
      // 192: fcmpg
      // 193: ifgt 1a8
      // 196: aload 4
      // 198: ifnull 22a
      // 19b: goto 1a8
      // 19e: ldc2_w -6775672468018252092
      // 1a1: lload 2
      // 1a2: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/qJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: athrow
      // 1a8: aload 0
      // 1a9: getfield a/qJ.CB La/wz;
      // 1ac: iload 13
      // 1ae: invokevirtual a/wz.Z (I)La/sh;
      // 1b1: astore 15
      // 1b3: aload 0
      // 1b4: getfield a/qJ.CR [La/sQ;
      // 1b7: iload 13
      // 1b9: aaload
      // 1ba: aload 15
      // 1bc: invokevirtual a/sh.tK ()Ljava/lang/String;
      // 1bf: aload 7
      // 1c1: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 1c4: astore 16
      // 1c6: ldc 6.0
      // 1c8: aload 16
      // 1ca: invokestatic a/sQ.n (La/gP;)F
      // 1cd: fadd
      // 1ce: ldc_w 8.0
      // 1d1: fadd
      // 1d2: fstore 17
      // 1d4: aload 1
      // 1d5: fload 14
      // 1d7: aload 0
      // 1d8: getfield a/qJ.CB La/wz;
      // 1db: iload 13
      // 1dd: invokevirtual a/wz.T (I)F
      // 1e0: invokeinterface a/KN.l (FF)V 3
      // 1e5: aload 1
      // 1e6: aload 16
      // 1e8: fload 10
      // 1ea: ldc 6.0
      // 1ec: aload 6
      // 1ee: getstatic a/qJ.C_ La/IO;
      // 1f1: invokevirtual a/Po.h (La/IO;)La/Is;
      // 1f4: fload 12
      // 1f6: ldc 0.3
      // 1f8: ldc 0.7
      // 1fa: invokestatic a/sQ.j (La/KN;La/gP;FFLa/Is;FFF)V
      // 1fd: aload 1
      // 1fe: aload 0
      // 1ff: getfield a/qJ.Co [La/sQ;
      // 202: iload 13
      // 204: aaload
      // 205: aload 15
      // 207: invokevirtual a/sh.t0 ()Ljava/lang/String;
      // 20a: aload 8
      // 20c: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 20f: fload 10
      // 211: fload 17
      // 213: aload 6
      // 215: getstatic a/qJ.Ch La/IO;
      // 218: invokevirtual a/Po.h (La/IO;)La/Is;
      // 21b: fload 11
      // 21d: ldc 0.3
      // 21f: ldc 0.7
      // 221: invokestatic a/sQ.j (La/KN;La/gP;FFLa/Is;FFF)V
      // 224: aload 1
      // 225: invokeinterface a/KN.p ()V 1
      // 22a: iinc 13 1
      // 22d: aload 4
      // 22f: ifnull 178
      // 232: return
      // try (22 -> 27): 28 a/Pl
      // try (24 -> 34): 35 a/Pl
      // try (32 -> 42): 43 a/Pl
      // try (39 -> 48): 49 a/Pl
      // try (54 -> 58): 59 a/Pl
      // try (55 -> 65): 66 a/Pl
      // try (63 -> 71): 72 a/Pl
      // try (76 -> 80): 81 a/Pl
      // try (78 -> 86): 86 a/Pl
      // try (124 -> 127): 128 a/Pl
      // try (125 -> 147): 148 a/Pl
      // try (173 -> 179): 180 a/Pl
   }

   static {
      f();
      long var11 = bb ^ 88319493178163L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("\u0080ã°*BYÌ¬í²£³É÷Ðá".getBytes("ISO-8859-1"));
      String var19 = b(var15).intern();
      int var10001 = -1;
      db = var19;
      ib = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "\u0096ÆêÙg+\u0080Íð\u00adö+CE\u0002¢";
      int var5 = "\u0096ÆêÙg+\u0080Íð\u00adö+CE\u0002¢".length();
      byte var2 = 0;

      do {
         var10001 = var2;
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
         byte var22 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      eb = var6;
      gb = new ConcurrentHashMap();
      C8 = b<"k">(21741, var11 ^ 3407019247648658794L);
      C_ = new IO(c1.n, 1.0F);
      Ch = new IO(c1.n, 0.5F);
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13876;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = gb.get(var14);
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
      long var5 = eb[var3];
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
      Object[] var9 = (Object[])ib.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            ib.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qJ", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = gb.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/qJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (lb[var4] != null) {
         return var4;
      }

      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 61;
         case 1 -> 58;
         case 2 -> 62;
         case 3 -> 60;
         case 4 -> 20;
         case 5 -> 10;
         case 6 -> 22;
         case 7 -> 3;
         case 8 -> 6;
         case 9 -> 30;
         case 10 -> 9;
         case 11 -> 2;
         case 12 -> 63;
         case 13 -> 49;
         case 14 -> 46;
         case 15 -> 31;
         case 16 -> 36;
         case 17 -> 14;
         case 18 -> 29;
         case 19 -> 56;
         case 20 -> 39;
         case 21 -> 8;
         case 22 -> 53;
         case 23 -> 40;
         case 24 -> 59;
         case 25 -> 25;
         case 26 -> 35;
         case 27 -> 17;
         case 28 -> 41;
         case 29 -> 44;
         case 30 -> 45;
         case 31 -> 28;
         case 32 -> 32;
         case 33 -> 18;
         case 34 -> 51;
         case 35 -> 12;
         case 36 -> 13;
         case 37 -> 37;
         case 38 -> 50;
         case 39 -> 11;
         case 40 -> 54;
         case 41 -> 26;
         case 42 -> 5;
         case 43 -> 47;
         case 44 -> 7;
         case 45 -> 57;
         case 46 -> 1;
         case 47 -> 21;
         case 48 -> 16;
         case 49 -> 0;
         case 50 -> 43;
         case 51 -> 33;
         case 52 -> 55;
         case 53 -> 19;
         case 54 -> 38;
         case 55 -> 34;
         case 56 -> 27;
         case 57 -> 4;
         case 58 -> 15;
         case 59 -> 23;
         case 60 -> 42;
         case 61 -> 52;
         case 62 -> 48;
         default -> 24;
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

      lb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      kb[0] = "_\u001b\u007fu";
      kb[1] = ":6";
      kb[2] = void.class;
      lb[2] = "java/lang/Void";
      kb[3] = "0FG\f";
      kb[4] = boolean.class;
      lb[4] = "java/lang/Boolean";
      kb[5] = ",n";
      kb[6] = "W\u0004xm";
      kb[7] = "^tUH";
      kb[8] = "_b/\u0005\\+Tm>J=%_f:\u0010";
      kb[9] = " r,:FRq);U[n+g=0V\u0012r(=*'";
      kb[10] = "\nq\u0013K\u0013\u0007G`B[s\u001c6&\u0014HHKGq\\G\u0010v\u000b!G\u001aN\u0007\\iHBs";
      kb[11] = "D)\u0012/\u0013H\u0015r\u0005@3tO<\u0003%\u0003\b\u0016s\u0003?rNLw\u0018?\u0013H\u000b$\u0000@";
      kb[12] = "i\u0006Wy3&o\u0006B9V{SPIy&a)[W{f\u001b";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = kb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(lb[var4], false, qJ.class.getClassLoader());
            kb[var4] = var5;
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
      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = lb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            kb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  kb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(571178345797121L, 0L);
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
      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = lb[var4];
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
            kb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(571178345797121L, 0L);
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
                  kb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(571178345797121L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 219 && var8 != 'a' && var8 != 'T' && var8 != 'C') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)kb[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)kb[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
