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

public class ai implements ws<CNw> {
   private static final int z;
   private static final int n;
   private static final int e;
   private final int r;
   private final int g;
   private final int E;
   private final double[] S;
   private final int[] W;
   private double G;
   private static final long a = odd.lc(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[42];
   private static final String[] c = new String[42];

   ai(long var1, CNw var3) {
      var1 = a ^ var1;
      super();
      this.r = a<"Ê">(var3, 6461643785892388648L, var1);
      this.g = a<"Ê">(var3, 6459013181780375214L, var1);
      this.E = 2 + this.r * 4;
      this.S = new double[this.g];
      this.W = new int[this.g];
   }

   void o(Object[] var1) {
      this.G = (Double)var1[0];
   }

   double l(Object[] var1) {
      return this.G;
   }

   @Override
   public int q() {
      return this.E + this.g;
   }

   public void i(CNw param1, double[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ai.a J
      // 03: ldc2_w 88903612485670
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -8494579774029862135
      // 0b: lload 3
      // 0c: invokedynamic õ (JJ)Z bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 2
      // 12: bipush 0
      // 13: aload 0
      // 14: getfield a/ai.G D
      // 17: dastore
      // 18: aload 2
      // 19: bipush 1
      // 1a: aload 1
      // 1b: ldc2_w -8497757362959283283
      // 1e: lload 3
      // 1f: invokedynamic Ê (Ljava/lang/Object;JJ)D bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: dastore
      // 25: bipush 0
      // 26: istore 6
      // 28: istore 5
      // 2a: iload 6
      // 2c: aload 0
      // 2d: getfield a/ai.r I
      // 30: if_icmpge 8d
      // 33: aload 1
      // 34: iload 6
      // 36: ldc2_w -8494638780920149708
      // 39: lload 3
      // 3a: invokedynamic Ê (Ljava/lang/Object;IJJ)D bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: aload 1
      // 40: iload 6
      // 42: ldc2_w -8494131161749512009
      // 45: lload 3
      // 46: invokedynamic Ê (Ljava/lang/Object;IJJ)D bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 1
      // 4c: iload 6
      // 4e: ldc2_w -8497942180913349963
      // 51: lload 3
      // 52: invokedynamic Ê (Ljava/lang/Object;IJJ)D bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 1
      // 58: iload 6
      // 5a: ldc2_w -8494486732097168792
      // 5d: lload 3
      // 5e: invokedynamic Ê (Ljava/lang/Object;IJJ)D bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: aload 2
      // 64: bipush 2
      // 65: iload 6
      // 67: bipush 4
      // 68: imul
      // 69: iadd
      // 6a: ldc2_w -8494547987276435231
      // 6d: lload 3
      // 6e: invokedynamic õ (DDDDLjava/lang/Object;IJJ)V bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: iload 5
      // 75: ifne 90
      // 78: iinc 6 1
      // 7b: iload 5
      // 7d: ifeq 2a
      // 80: goto 8d
      // 83: ldc2_w -8497936269755544839
      // 86: lload 3
      // 87: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: bipush 0
      // 8e: istore 6
      // 90: iload 6
      // 92: aload 0
      // 93: getfield a/ai.g I
      // 96: if_icmpge c3
      // 99: aload 2
      // 9a: aload 0
      // 9b: getfield a/ai.E I
      // 9e: iload 6
      // a0: iadd
      // a1: aload 1
      // a2: iload 6
      // a4: ldc2_w -8494294108681995315
      // a7: lload 3
      // a8: invokedynamic Ê (Ljava/lang/Object;IJJ)D bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: dastore
      // ae: iload 5
      // b0: iinc 6 1
      // b3: ifeq 90
      // b6: goto c3
      // b9: ldc2_w -8497936269755544839
      // bc: lload 3
      // bd: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: athrow
      // c3: ldc2_w -8494366791243507229
      // c6: lload 3
      // c7: invokedynamic õ (JJ)Z bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: ifeq f9
      // cf: iload 5
      // d1: ifeq ef
      // d4: goto e1
      // d7: ldc2_w -8497936269755544839
      // da: lload 3
      // db: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: athrow
      // e1: bipush 0
      // e2: goto f0
      // e5: ldc2_w -8497936269755544839
      // e8: lload 3
      // e9: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee: athrow
      // ef: bipush 1
      // f0: ldc2_w -8497832326837128997
      // f3: lload 3
      // f4: invokedynamic õ (ZJJ)V bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f9: return
      // try (26 -> 60): 61 a/Pl
      // try (67 -> 85): 86 a/Pl
      // try (90 -> 96): 97 a/Pl
      // try (94 -> 103): 103 a/Pl
   }

   public void U(double[] var1, CNw var2) {
      long var3 = a ^ 130311283575834L;
      long var5 = var3 ^ 129935831665198L;
      boolean var10000 = a<"õ">(-3017105069586630859L, var3);
      a<"Ê">(var2, Math.clamp(var1[1], 0.0, 1.0), -3016352325219036627L, var3);
      boolean var7 = var10000;
      int var8 = 0;

      while (true) {
         if (var8 < this.r) {
            int var9 = a<"õ">(var1, 2 + var8 * 4, -3013859010884937645L, var3);

            try {
               a<"Ê">(
                  var2,
                  var8,
                  a<"õ">(var9, -3016389696968958137L, var3),
                  a<"õ">(var9, -3017317907848842598L, var3),
                  a<"õ">(var9, -3013412171823763655L, var3),
                  a<"õ">(var9, -3016501569615652378L, var3),
                  -3013810981257840304L,
                  var3
               );
               if (var7) {
                  break;
               }

               var8++;
               if (!var7) {
                  continue;
               }
            } catch (Pl var10) {
               throw a<"õ">(var10, -3013640822258575675L, var3);
            }
         }

         a<"Ê">(this, new Object[]{var1, var5, var2}, -3013906249311006236L, var3);
         break;
      }
   }

   @Override
   public MH k(int var1) {
      long var2 = a ^ 103677221166129L;
      return a<"q">(435648762033835515L, var2);
   }

   private void T(Object[] param1) {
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
      // 004: checkcast [D
      // 007: astore 5
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 3
      // 013: pop
      // 014: getstatic a/ai.a J
      // 017: lload 3
      // 018: lxor
      // 019: lstore 3
      // 01a: ldc2_w -8777219302877206747
      // 01d: lload 3
      // 01e: invokedynamic õ (JJ)Z bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: bipush 0
      // 024: istore 7
      // 026: bipush 0
      // 027: istore 8
      // 029: istore 6
      // 02b: iload 8
      // 02d: aload 0
      // 02e: getfield a/ai.g I
      // 031: if_icmpge 111
      // 034: aload 0
      // 035: getfield a/ai.S [D
      // 038: iload 7
      // 03a: aload 5
      // 03c: aload 0
      // 03d: getfield a/ai.E I
      // 040: iload 8
      // 042: iadd
      // 043: daload
      // 044: dastore
      // 045: iload 6
      // 047: ifne 11a
      // 04a: aload 0
      // 04b: getfield a/ai.W [I
      // 04e: iload 7
      // 050: bipush 1
      // 051: iastore
      // 052: iinc 7 1
      // 055: iload 7
      // 057: bipush 1
      // 058: if_icmple 103
      // 05b: aload 0
      // 05c: iload 6
      // 05e: ifne 0a2
      // 061: getfield a/ai.S [D
      // 064: iload 6
      // 066: ifne 038
      // 069: lconst_1
      // 06a: lload 3
      // 06b: lcmp
      // 06c: ifgt 038
      // 06f: goto 07c
      // 072: ldc2_w -8773717122902260011
      // 075: lload 3
      // 076: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: iload 7
      // 07e: bipush 2
      // 07f: isub
      // 080: daload
      // 081: aload 0
      // 082: getfield a/ai.S [D
      // 085: iload 7
      // 087: bipush 1
      // 088: isub
      // 089: daload
      // 08a: dcmpl
      // 08b: lconst_0
      // 08c: lload 3
      // 08d: lcmp
      // 08e: ifgt 10e
      // 091: ifle 103
      // 094: aload 0
      // 095: goto 0a2
      // 098: ldc2_w -8773717122902260011
      // 09b: lload 3
      // 09c: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: getfield a/ai.W [I
      // 0a5: iload 7
      // 0a7: bipush 2
      // 0a8: isub
      // 0a9: iaload
      // 0aa: aload 0
      // 0ab: getfield a/ai.W [I
      // 0ae: iload 7
      // 0b0: bipush 1
      // 0b1: isub
      // 0b2: iaload
      // 0b3: iadd
      // 0b4: istore 9
      // 0b6: iload 6
      // 0b8: aload 0
      // 0b9: getfield a/ai.S [D
      // 0bc: iload 7
      // 0be: bipush 2
      // 0bf: isub
      // 0c0: daload
      // 0c1: aload 0
      // 0c2: getfield a/ai.W [I
      // 0c5: iload 7
      // 0c7: bipush 2
      // 0c8: isub
      // 0c9: iaload
      // 0ca: i2d
      // 0cb: dmul
      // 0cc: aload 0
      // 0cd: getfield a/ai.S [D
      // 0d0: iload 7
      // 0d2: bipush 1
      // 0d3: isub
      // 0d4: daload
      // 0d5: aload 0
      // 0d6: getfield a/ai.W [I
      // 0d9: iload 7
      // 0db: bipush 1
      // 0dc: isub
      // 0dd: iaload
      // 0de: i2d
      // 0df: dmul
      // 0e0: dadd
      // 0e1: dstore 10
      // 0e3: aload 0
      // 0e4: getfield a/ai.S [D
      // 0e7: iload 7
      // 0e9: bipush 2
      // 0ea: isub
      // 0eb: dload 10
      // 0ed: iload 9
      // 0ef: i2d
      // 0f0: ddiv
      // 0f1: dastore
      // 0f2: aload 0
      // 0f3: getfield a/ai.W [I
      // 0f6: iload 7
      // 0f8: bipush 2
      // 0f9: isub
      // 0fa: iload 9
      // 0fc: iastore
      // 0fd: iinc 7 -1
      // 100: ifeq 055
      // 103: iinc 8 1
      // 106: lload 3
      // 107: lconst_1
      // 108: lcmp
      // 109: iflt 045
      // 10c: iload 6
      // 10e: ifeq 02b
      // 111: bipush 0
      // 112: lconst_1
      // 113: lload 3
      // 114: lcmp
      // 115: ifgt 047
      // 118: istore 8
      // 11a: bipush 0
      // 11b: istore 9
      // 11d: iload 9
      // 11f: iload 7
      // 121: if_icmpge 189
      // 124: aload 0
      // 125: getfield a/ai.S [D
      // 128: iload 9
      // 12a: daload
      // 12b: dconst_0
      // 12c: dconst_1
      // 12d: invokestatic java/lang/Math.clamp (DDD)D
      // 130: dstore 10
      // 132: bipush 0
      // 133: istore 12
      // 135: iload 12
      // 137: aload 0
      // 138: getfield a/ai.W [I
      // 13b: iload 9
      // 13d: iaload
      // 13e: if_icmpge 181
      // 141: aload 1
      // 142: bipush 2
      // 143: aaload
      // 144: checkcast a/CNw
      // 147: iload 8
      // 149: iinc 8 1
      // 14c: dload 10
      // 14e: ldc2_w -8773474393631189405
      // 151: lload 3
      // 152: invokedynamic Ê (Ljava/lang/Object;IDJJ)V bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: iload 6
      // 159: ldc2_w 7680476075627716572
      // 15c: lload 3
      // 15d: lcmp
      // 15e: ifle 186
      // 161: ifne 184
      // 164: iinc 12 1
      // 167: iload 6
      // 169: ifeq 135
      // 16c: ldc2_w 657121025980890308
      // 16f: lload 3
      // 170: lcmp
      // 171: ifle 157
      // 174: goto 181
      // 177: ldc2_w -8773717122902260011
      // 17a: lload 3
      // 17b: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ai.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: iinc 9 1
      // 184: iload 6
      // 186: ifeq 11d
      // 189: return
      // try (50 -> 56): 61 a/Pl
      // try (65 -> 82): 83 a/Pl
      // try (184 -> 203): 208 a/Pl
   }

   static {
      a();
      long var1 = a ^ 25468001808594L;
      Cipher var3;
      Cipher var10000 = var3 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var4 = 1; var4 < 8; var4++) {
         var10003[var4] = (byte)(var1 << var4 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[3];
      int var6 = 0;
      String var7 = "\fÃðgM\u0099É\tógÐH>ÜkÃùtÂ\u0096¦,ûu";
      int var8 = "\fÃðgM\u0099É\tógÐH>ÜkÃùtÂ\u0096¦,ûu".length();
      byte var5 = 0;

      do {
         int var10001 = var5;
         var5 += 8;
         byte[] var9 = var7.substring(var10001, var5).getBytes("ISO-8859-1");
         var10001 = var6++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var3.doFinal(
            new byte[]{
               (byte)(var10 >>> 56),
               (byte)(var10 >>> 48),
               (byte)(var10 >>> 40),
               (byte)(var10 >>> 32),
               (byte)(var10 >>> 24),
               (byte)(var10 >>> 16),
               (byte)(var10 >>> 8),
               (byte)var10
            }
         );
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var0[var10001] = var10004;
      } while (var5 < var8);

      z = (int)var0[1];
      n = (int)var0[0];
      e = (int)var0[2];
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 1;
         case 1 -> 22;
         case 2 -> 63;
         case 3 -> 25;
         case 4 -> 48;
         case 5 -> 12;
         case 6 -> 21;
         case 7 -> 15;
         case 8 -> 5;
         case 9 -> 11;
         case 10 -> 47;
         case 11 -> 57;
         case 12 -> 35;
         case 13 -> 14;
         case 14 -> 3;
         case 15 -> 38;
         case 16 -> 27;
         case 17 -> 6;
         case 18 -> 31;
         case 19 -> 23;
         case 20 -> 19;
         case 21 -> 46;
         case 22 -> 16;
         case 23 -> 0;
         case 24 -> 36;
         case 25 -> 30;
         case 26 -> 58;
         case 27 -> 42;
         case 28 -> 44;
         case 29 -> 24;
         case 30 -> 50;
         case 31 -> 53;
         case 32 -> 43;
         case 33 -> 7;
         case 34 -> 17;
         case 35 -> 56;
         case 36 -> 34;
         case 37 -> 51;
         case 38 -> 28;
         case 39 -> 8;
         case 40 -> 2;
         case 41 -> 49;
         case 42 -> 41;
         case 43 -> 59;
         case 44 -> 45;
         case 45 -> 60;
         case 46 -> 55;
         case 47 -> 9;
         case 48 -> 62;
         case 49 -> 40;
         case 50 -> 32;
         case 51 -> 4;
         case 52 -> 39;
         case 53 -> 26;
         case 54 -> 29;
         case 55 -> 18;
         case 56 -> 20;
         case 57 -> 61;
         case 58 -> 37;
         case 59 -> 54;
         case 60 -> 13;
         case 61 -> 52;
         case 62 -> 33;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "2W8!v";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = double.class;
      c[2] = "java/lang/Double";
      b[3] = "\b0q=O";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = "\u0005\u00001U%";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "\u000f\u0019y-";
      b[8] = "J\u0011xuSz?1szB5^?xqFo*";
      b[9] = "\"\u0013";
      b[10] = "*\\QQ";
      b[11] = "\u001cS$\\";
      b[12] = "a&";
      b[13] = "(\"";
      b[14] = "yT";
      b[15] = "f\u0015\t\u0006";
      b[16] = "aO D\"\u0013j@1\u000bC\u001daK5Q";
      b[17] = "T\u00078\u0010W^\n\u0018dzW/\nH:\u0018S\u0015\t\u001f`K:\u0016C\u0005iE\u0005\u0014KH8z";
      b[18] = "\u0017M\u000eu(IF\u0019\nuWx'@\f)4KZ\u0011X-4";
      b[19] = "\u00198a*6eZan:VP#g?q4e\u0019dh+g\f\u001a.r\"i3\u0018&?sV";
      b[20] = "?\to\bS\fr\u0003j\u0014!\u0000\u0003\u000f\"U\u0019\u0016j_}\u0015Bp";
      b[21] = ":\rj\u000b,4d\u00126a\fEd\u0003.\b~zf\u000bcYA|-\u000f;^~~%Bjax5!\u001am^z=lKRX194LmZ9tes;\\9:9\u0015nX9>]Jc[#,gI4\u0001pEfL \u001a?!9\u0011)ZA";
      b[22] = "Sc}y\u0001X\u0010:ria\u007fi<#\"\u0003XS?txP1Punq^\u000eR}# a";
      b[23] = "\u001a\u0005=\u0013FF\u001fVlX+\u001fsW4\u001c\u0013\u0019\u001a\u0007k\\H\u007f";
      b[24] = "Quc\u007fLw\u0012,lo,Fk*=$NwQ)j~\u001d\u001eRcpw\u0013!Pk=&,";
      b[25] = "&J\u001a4tBg\u0017G=\u001eQ\u001bLG=\u007fPr\u000f\u001e2o0rKY-zV'OY)\u001e\u000b$\u0004Z,zTy\r\u001aR";
      b[26] = "\u001f3=bFV^n`k,y\"f;|S@D3?|W$\u0018iieLM[0fu,\u001f\u001d}}zH@@t=\u0004";
      b[27] = "B9\u0018+I\u001a\u0001`\u0017;)0xfFpK\u001aBe\u0011*\u0018sA/\u000b#\u0016LC'Fr)";
      b[28] = "\u0014JV\u0006\u007fDJU\nlJ5J\u0005T\u000e{\u000fIR\u000e]\u0012\f\u0003H\u0007S-\u000e\u000b\u0005Vl";
      b[29] = "\u000bqa\u000e\u001a\tH(n\u001ez\u00111.?U\u0018\t\u000b-h\u000fK`";
      b[30] = "~bWI>U }\u000b#($ -UA:\u001e#z\u000f\u0012S\u001di`\u0006\u001cl\u001fa-W#";
      b[31] = "YyS \u0003\r\u001a \\0c\u0005c&L=\n[\\$Dp[dX N:\u001d\u0000\u0007}Gzc";
      b[32] = "\u0002?hw!\u0011AfggA>8`6,#\u0011\u0002cavpx";
      b[33] = "a\u0000H8\u0007l ]\u00151mB\\\u0001\t&\u0002|?NBd\u0003\u001eg\u0003\u0001%\u0013z8^\bem";
      b[34] = "wF\u001fGp\t)YC-Axy\u0005_Ry\u001e,\u0001_V\u001dA!\u0002ED'BvX\u0016-$I*ZN\u0017'\u001ep\t'";
      b[35] = "L\u000fM\u0012_,\u000fVB\u0002?4vP\u0013I],LSD\u0013\u000eEO\u0019^\u001a\u0000zM\u0011\u0013K?|\u0006\u0015KL\u0000~\u000eX\u001as\u00065\n\u0000\u001dL\u0004=GQ\"JO9\u001fV\u001dHGtNi\u0019LM>\b\rF\u0011D~v";
      b[36] = "RG1\u0019\bM\u0011\u001e>\thAh\u0018oB\nMR\u001b8\u0018Y$QQ\"\u0011W\u001bSYo@h";
      b[37] = "-F5O.Vl\u001bhFDM\u0010Ee[.\u0018|F|Ju$/\u0011|CxH,\bm\u0018D";
      b[38] = "n\u001e-^\u0017O#\u0014(BehR\u0018`\u0003]U;H?C\u00063i\u001b#G\u001bW6F*\u0007e";
      b[39] = "uT\u0019\b\u000ey6\r\u0016\u0018nQO\u000b\u0006\u0015\u0007/p\t\u000eXV\u0010";
      b[40] = "~\u0016\u0011\u0004\\\u001d \tMnXl Y\u0013\fXV#\u000eI_1Ui\u0014@Q\u000eWaY\u0011n";
      b[41] = "gTLUx&$\rCE\u0018?]\u000b\u0012\u000ez&g\bET)OdB_]'pfJ\u0012\f\u0018tb@XJ|+?I\u00184";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ai.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1193577041549605L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1193577041549605L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1193577041549605L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 241 && var8 != 240 && var8 != 'q' && var8 != 'X') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 202) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("a/ai" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
