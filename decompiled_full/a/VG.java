package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class VG extends Vb {
   final qD this$0;
   private static final long a = odd.RL(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final long c;
   private static final Object[] d = new Object[28];
   private static final String[] e = new String[28];

   private VG(qD var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/VG.a J
      // 003: ldc2_w 127078499195066
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 54547074926638
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 4969653470469640136
      // 013: lload 1
      // 014: invokedynamic N (JJ)[I bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 0
      // 01a: getfield a/VG.this$0 La/qD;
      // 01d: ldc2_w 4969627661490713324
      // 020: lload 1
      // 021: invokedynamic ø (Ljava/lang/Object;JJ)La/f; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 6
      // 028: astore 5
      // 02a: aload 0
      // 02b: getfield a/VG.this$0 La/qD;
      // 02e: lload 3
      // 02f: bipush 1
      // 030: anewarray 57
      // 033: dup_x2
      // 034: dup_x2
      // 035: pop
      // 036: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 039: bipush 0
      // 03a: swap
      // 03b: aastore
      // 03c: ldc2_w 4968715400737922072
      // 03f: lload 1
      // 040: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)La/dW; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 7
      // 047: aload 5
      // 049: ifnull 07c
      // 04c: aload 6
      // 04e: ifnonnull 07e
      // 051: goto 05e
      // 054: ldc2_w 4968987738260578360
      // 057: lload 1
      // 058: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 0
      // 05f: getfield a/VG.this$0 La/qD;
      // 062: getstatic a/VG.b J
      // 065: l2i
      // 066: ldc2_w 4968604830696797332
      // 069: lload 1
      // 06a: invokedynamic X (Ljava/lang/Object;ZJJ)V bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: goto 07c
      // 072: ldc2_w 4968987738260578360
      // 075: lload 1
      // 076: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: bipush 0
      // 07d: ireturn
      // 07e: aload 0
      // 07f: aload 5
      // 081: ifnull 0bf
      // 084: getfield a/VG.this$0 La/qD;
      // 087: ldc2_w 4968604830696797332
      // 08a: lload 1
      // 08b: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ifeq 0df
      // 093: goto 0a0
      // 096: ldc2_w 4968987738260578360
      // 099: lload 1
      // 09a: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: getfield a/VG.this$0 La/qD;
      // 0a4: getstatic a/VG.b J
      // 0a7: l2i
      // 0a8: ldc2_w 4968604830696797332
      // 0ab: lload 1
      // 0ac: invokedynamic X (Ljava/lang/Object;ZJJ)V bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: aload 0
      // 0b2: goto 0bf
      // 0b5: ldc2_w 4968987738260578360
      // 0b8: lload 1
      // 0b9: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: getfield a/VG.this$0 La/qD;
      // 0c2: aload 6
      // 0c4: ldc2_w 4969041640103962463
      // 0c7: lload 1
      // 0c8: invokedynamic ø (Ljava/lang/Object;JJ)La/A1; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w 4969455555249050574
      // 0d0: lload 1
      // 0d1: invokedynamic ø (Ljava/lang/Object;JJ)J bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w 4969552620088436550
      // 0d9: lload 1
      // 0da: invokedynamic X (Ljava/lang/Object;JJJ)V bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: aload 7
      // 0e1: aload 5
      // 0e3: ifnull 0f8
      // 0e6: ifnull 148
      // 0e9: goto 0f6
      // 0ec: ldc2_w 4968987738260578360
      // 0ef: lload 1
      // 0f0: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 7
      // 0f8: ldc2_w 4968222033420342310
      // 0fb: lload 1
      // 0fc: invokedynamic ø (Ljava/lang/Object;JJ)I bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: aload 5
      // 103: ifnull 149
      // 106: ifle 148
      // 109: goto 116
      // 10c: ldc2_w 4968987738260578360
      // 10f: lload 1
      // 110: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: aload 7
      // 118: ldc2_w 4969089754579254948
      // 11b: lload 1
      // 11c: invokedynamic ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: invokeinterface java/util/List.isEmpty ()Z 1
      // 126: aload 5
      // 128: ifnull 149
      // 12b: goto 138
      // 12e: ldc2_w 4968987738260578360
      // 131: lload 1
      // 132: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: ifeq 14a
      // 13b: goto 148
      // 13e: ldc2_w 4968987738260578360
      // 141: lload 1
      // 142: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: bipush 1
      // 149: ireturn
      // 14a: getstatic a/VG.c J
      // 14d: bipush 1
      // 14e: aload 7
      // 150: ldc2_w 4968222033420342310
      // 153: lload 1
      // 154: invokedynamic ø (Ljava/lang/Object;JJ)I bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: invokestatic java/lang/Math.max (II)I
      // 15c: i2l
      // 15d: ldiv
      // 15e: lstore 8
      // 160: lconst_0
      // 161: aload 0
      // 162: getfield a/VG.this$0 La/qD;
      // 165: ldc2_w 4969552620088436550
      // 168: lload 1
      // 169: invokedynamic p (Ljava/lang/Object;JJ)J bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: aload 6
      // 170: ldc2_w 4969041640103962463
      // 173: lload 1
      // 174: invokedynamic ø (Ljava/lang/Object;JJ)La/A1; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w 4968924660608134770
      // 17c: lload 1
      // 17d: invokedynamic ø (Ljava/lang/Object;JJ)J bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: ldc2_w 4968770543079600884
      // 185: lload 1
      // 186: invokedynamic N (JJJJ)J bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: invokestatic java/lang/Math.max (JJ)J
      // 18e: lstore 10
      // 190: aload 0
      // 191: getfield a/VG.this$0 La/qD;
      // 194: aload 7
      // 196: ldc2_w 4969089754579254948
      // 199: lload 1
      // 19a: invokedynamic ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: invokeinterface java/util/List.size ()I 1
      // 1a4: i2l
      // 1a5: lconst_1
      // 1a6: lsub
      // 1a7: lload 10
      // 1a9: lload 8
      // 1ab: ldiv
      // 1ac: invokestatic java/lang/Math.min (JJ)J
      // 1af: l2i
      // 1b0: ldc2_w 4968865307071159747
      // 1b3: lload 1
      // 1b4: invokedynamic X (Ljava/lang/Object;IJJ)V bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: aload 0
      // 1ba: getfield a/VG.this$0 La/qD;
      // 1bd: ldc2_w 4968865307071159747
      // 1c0: lload 1
      // 1c1: invokedynamic p (Ljava/lang/Object;JJ)I bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: aload 5
      // 1c8: ifnull 1fb
      // 1cb: aload 7
      // 1cd: ldc2_w 4969089754579254948
      // 1d0: lload 1
      // 1d1: invokedynamic ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: invokeinterface java/util/List.size ()I 1
      // 1db: bipush 1
      // 1dc: isub
      // 1dd: if_icmpge 1fe
      // 1e0: goto 1ed
      // 1e3: ldc2_w 4968987738260578360
      // 1e6: lload 1
      // 1e7: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: athrow
      // 1ed: bipush 1
      // 1ee: goto 1fb
      // 1f1: ldc2_w 4968987738260578360
      // 1f4: lload 1
      // 1f5: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/VG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: athrow
      // 1fb: goto 1ff
      // 1fe: bipush 0
      // 1ff: ireturn
      // try (36 -> 40): 41 a/Pl
      // try (38 -> 52): 53 a/Pl
      // try (59 -> 67): 68 a/Pl
      // try (62 -> 80): 81 a/Pl
      // try (96 -> 100): 101 a/Pl
      // try (106 -> 112): 113 a/Pl
      // try (111 -> 124): 125 a/Pl
      // try (117 -> 130): 131 a/Pl
      // try (165 -> 198): 199 a/Pl
      // try (190 -> 204): 205 a/Pl
   }

   static {
      b();
      long var5 = a ^ 58073956760634L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = -356569334616147631L;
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
      long var14 = (var11[0] & 255L) << 56
         | (var11[1] & 255L) << 48
         | (var11[2] & 255L) << 40
         | (var11[3] & 255L) << 32
         | (var11[4] & 255L) << 24
         | (var11[5] & 255L) << 16
         | (var11[6] & 255L) << 8
         | var11[7] & 255L;
      byte var10001 = -1;
      b = var14;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -8692726255002187606L;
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
      long var16 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var16;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 63;
         case 1 -> 33;
         case 2 -> 27;
         case 3 -> 17;
         case 4 -> 1;
         case 5 -> 4;
         case 6 -> 57;
         case 7 -> 37;
         case 8 -> 53;
         case 9 -> 25;
         case 10 -> 5;
         case 11 -> 10;
         case 12 -> 56;
         case 13 -> 8;
         case 14 -> 32;
         case 15 -> 6;
         case 16 -> 18;
         case 17 -> 20;
         case 18 -> 43;
         case 19 -> 9;
         case 20 -> 38;
         case 21 -> 21;
         case 22 -> 35;
         case 23 -> 24;
         case 24 -> 48;
         case 25 -> 40;
         case 26 -> 62;
         case 27 -> 3;
         case 28 -> 44;
         case 29 -> 0;
         case 30 -> 23;
         case 31 -> 29;
         case 32 -> 31;
         case 33 -> 51;
         case 34 -> 13;
         case 35 -> 11;
         case 36 -> 54;
         case 37 -> 36;
         case 38 -> 52;
         case 39 -> 59;
         case 40 -> 55;
         case 41 -> 45;
         case 42 -> 39;
         case 43 -> 61;
         case 44 -> 50;
         case 45 -> 16;
         case 46 -> 15;
         case 47 -> 34;
         case 48 -> 2;
         case 49 -> 58;
         case 50 -> 12;
         case 51 -> 41;
         case 52 -> 42;
         case 53 -> 7;
         case 54 -> 19;
         case 55 -> 28;
         case 56 -> 22;
         case 57 -> 26;
         case 58 -> 30;
         case 59 -> 49;
         case 60 -> 47;
         case 61 -> 14;
         case 62 -> 46;
         default -> 60;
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

   private static void b() {
      d[0] = "\u0003e\u0006%";
      d[1] = int.class;
      e[1] = "java/lang/Integer";
      d[2] = "2\tJ\u001f";
      d[3] = "+\"=m";
      d[4] = "6B\u0001D";
      d[5] = long.class;
      e[5] = "java/lang/Long";
      d[6] = "/zU50\r1rOzR\u00116o";
      d[7] = "YS1";
      d[8] = "H:JJ";
      d[9] = "\u0017no\u001e\u001c`bNd\u0011\r/\u0003@o\u001a\tuw";
      d[10] = boolean.class;
      e[10] = "java/lang/Boolean";
      d[11] = "J)D]";
      d[12] = "\u0003\u0013//";
      d[13] = "'d";
      d[14] = "\f%n6Ny\u0007*\u007fy/w\f!{#";
      d[15] = "x%\u000b[\u0018\u001a$(\u001fd?%&*\nU\u0007J\"x\f^\u007f";
      d[16] = "<7tJF\u0010\u007fn#@,E\u0005ks\u001aN\u001d`6xI\u0014,?=u\u0012\u001dIb6&H,";
      d[17] = "rRP_Fe4\u0012\u0005T'\u0018H\u0012\u0017\u0002\u001862\u0014\u001bV\u0018U";
      d[18] = "s\t\r{\nq/\u0004\u0019D2N(\u0014\u0015%\u001c'm\u0010L{m";
      d[19] = "V\u0015b@rJ\u0017ZyF\u001e\rj_zBy\u0014Z\u0019:\u0017ru";
      d[20] = "\u0001\u0013\u00048W\\G\u0017\u00109%\u000e<T\u0007q\u0018TW[Q Im[\f\u0014~BR\u0007\u0001\u0000A";
      d[21] = "\u00186mD9q^2yEK\u0000xO;Q-x\u001e%5\u0002+#";
      d[22] = ")vqK]\u001eoreJ/o]\u000f![W\u001el`%\tQ\u0015";
      d[23] = "[M_\u00184\u0006\u0006K^\u001cZ1kJGAe\u0000\u0011LK\u0015ecP\u000f\u0003D9\u0019V\u0003WDZX\u0015K\u0006\u0018 ^\u0019\u001f\u0006{";
      d[24] = "PGUKX+\u0016CAJ*Z&>\u0007L\u0010%\u000eD\u0001@D%";
      d[25] = "/#\u0002\u0006G\u0007icW\r&]\u0015cE[\u0019ToeI\u000f\u00197";
      d[26] = "Kp2]4PK$bI\u000fp{$h\u001c\u007f\u0019K-gGa\"";
      d[27] = "}AME8J;EYDJ\u0002@\u0004T_q\u0017\u007fE\u001bDw{";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, VG.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(1046414106425381L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1046414106425381L, 0L);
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
            var23 = f(1046414106425381L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'p' && var8 != 'X' && var8 != 'L' && var8 != 'b') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/VG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
