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

class V7 extends Vb {
   final Ic this$0;
   private static final long a = odd.EJ(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[27];
   private static final String[] d = new String[27];

   private V7(Ic var1) {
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
      // 000: getstatic a/V7.a J
      // 003: ldc2_w 55560036035665
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 120007514177744
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 4968138394869092207
      // 013: lload 1
      // 014: invokedynamic W (JJ)Z bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 0
      // 01a: getfield a/V7.this$0 La/Ic;
      // 01d: ldc2_w 4968687480316160311
      // 020: lload 1
      // 021: invokedynamic Î (Ljava/lang/Object;JJ)La/Le; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 6
      // 028: istore 5
      // 02a: aload 0
      // 02b: getfield a/V7.this$0 La/Ic;
      // 02e: ldc2_w 4968737381048574088
      // 031: lload 1
      // 032: invokedynamic Î (Ljava/lang/Object;JJ)La/Le; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: astore 7
      // 039: iload 5
      // 03b: ifne 0be
      // 03e: aload 0
      // 03f: getfield a/V7.this$0 La/Ic;
      // 042: ldc2_w 4968924022247652983
      // 045: lload 1
      // 046: invokedynamic u (Ljava/lang/Object;JJ)La/f; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ifnull 096
      // 04e: goto 05b
      // 051: ldc2_w 4968849518800554635
      // 054: lload 1
      // 055: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 6
      // 05d: iload 5
      // 05f: ifne 081
      // 062: goto 06f
      // 065: ldc2_w 4968849518800554635
      // 068: lload 1
      // 069: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: ifnull 096
      // 072: goto 07f
      // 075: ldc2_w 4968849518800554635
      // 078: lload 1
      // 079: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: aload 7
      // 081: iload 5
      // 083: ifne 0ff
      // 086: ifnonnull 0c0
      // 089: goto 096
      // 08c: ldc2_w 4968849518800554635
      // 08f: lload 1
      // 090: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: getfield a/V7.this$0 La/Ic;
      // 09a: lload 3
      // 09b: bipush 1
      // 09c: anewarray 69
      // 09f: dup_x2
      // 0a0: dup_x2
      // 0a1: pop
      // 0a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a5: bipush 0
      // 0a6: swap
      // 0a7: aastore
      // 0a8: ldc2_w 4969576225832935774
      // 0ab: lload 1
      // 0ac: invokedynamic u (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: goto 0be
      // 0b4: ldc2_w 4968849518800554635
      // 0b7: lload 1
      // 0b8: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: bipush 0
      // 0bf: ireturn
      // 0c0: aload 0
      // 0c1: getfield a/V7.this$0 La/Ic;
      // 0c4: aload 6
      // 0c6: ldc2_w 4969687552134747020
      // 0c9: lload 1
      // 0ca: invokedynamic u (Ljava/lang/Object;JJ)F bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w 4969055958522867594
      // 0d2: lload 1
      // 0d3: invokedynamic I (Ljava/lang/Object;FJJ)V bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: aload 0
      // 0d9: getfield a/V7.this$0 La/Ic;
      // 0dc: aload 7
      // 0de: ldc2_w 4969687552134747020
      // 0e1: lload 1
      // 0e2: invokedynamic u (Ljava/lang/Object;JJ)F bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w 4968101076789249928
      // 0ea: lload 1
      // 0eb: invokedynamic I (Ljava/lang/Object;FJJ)V bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 0
      // 0f1: getfield a/V7.this$0 La/Ic;
      // 0f4: ldc2_w 4969154640236848199
      // 0f7: lload 1
      // 0f8: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: aload 6
      // 0ff: ldc2_w 4968983611732964088
      // 102: lload 1
      // 103: invokedynamic u (Ljava/lang/Object;JJ)Z bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: iload 5
      // 10a: ifne 14b
      // 10d: ifne 14a
      // 110: goto 11d
      // 113: ldc2_w 4968849518800554635
      // 116: lload 1
      // 117: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: aload 7
      // 11f: ldc2_w 4968983611732964088
      // 122: lload 1
      // 123: invokedynamic u (Ljava/lang/Object;JJ)Z bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: iload 5
      // 12a: ifne 14b
      // 12d: goto 13a
      // 130: ldc2_w 4968849518800554635
      // 133: lload 1
      // 134: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: ifeq 14e
      // 13d: goto 14a
      // 140: ldc2_w 4968849518800554635
      // 143: lload 1
      // 144: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: bipush 1
      // 14b: goto 14f
      // 14e: bipush 0
      // 14f: istore 8
      // 151: aload 0
      // 152: getfield a/V7.this$0 La/Ic;
      // 155: ldc2_w 4969480854345427654
      // 158: lload 1
      // 159: invokedynamic Î (Ljava/lang/Object;JJ)Z bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: iload 5
      // 160: ifne 23a
      // 163: ifne 238
      // 166: goto 173
      // 169: ldc2_w 4968849518800554635
      // 16c: lload 1
      // 16d: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: aload 0
      // 174: getfield a/V7.this$0 La/Ic;
      // 177: ldc2_w 4968635664804645626
      // 17a: lload 1
      // 17b: invokedynamic Î (Ljava/lang/Object;JJ)Z bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: iload 5
      // 182: ifne 23a
      // 185: goto 192
      // 188: ldc2_w 4968849518800554635
      // 18b: lload 1
      // 18c: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: ifne 238
      // 195: goto 1a2
      // 198: ldc2_w 4968849518800554635
      // 19b: lload 1
      // 19c: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: aload 0
      // 1a3: getfield a/V7.this$0 La/Ic;
      // 1a6: ldc2_w 4969055958522867594
      // 1a9: lload 1
      // 1aa: invokedynamic Î (Ljava/lang/Object;JJ)F bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: fconst_0
      // 1b0: fcmpg
      // 1b1: iload 5
      // 1b3: ifne 23a
      // 1b6: goto 1c3
      // 1b9: ldc2_w 4968849518800554635
      // 1bc: lload 1
      // 1bd: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: athrow
      // 1c3: ifgt 238
      // 1c6: goto 1d3
      // 1c9: ldc2_w 4968849518800554635
      // 1cc: lload 1
      // 1cd: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: athrow
      // 1d3: aload 0
      // 1d4: getfield a/V7.this$0 La/Ic;
      // 1d7: ldc2_w 4968101076789249928
      // 1da: lload 1
      // 1db: invokedynamic Î (Ljava/lang/Object;JJ)F bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: fconst_0
      // 1e1: fcmpg
      // 1e2: iload 5
      // 1e4: ifne 23a
      // 1e7: goto 1f4
      // 1ea: ldc2_w 4968849518800554635
      // 1ed: lload 1
      // 1ee: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: ifgt 238
      // 1f7: goto 204
      // 1fa: ldc2_w 4968849518800554635
      // 1fd: lload 1
      // 1fe: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: athrow
      // 204: aload 0
      // 205: getfield a/V7.this$0 La/Ic;
      // 208: getstatic a/V7.b J
      // 20b: l2i
      // 20c: ldc2_w 4968635664804645626
      // 20f: lload 1
      // 210: invokedynamic I (Ljava/lang/Object;ZJJ)V bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: aload 0
      // 216: getfield a/V7.this$0 La/Ic;
      // 219: ldc2_w 4968297578324644715
      // 21c: lload 1
      // 21d: invokedynamic Î (Ljava/lang/Object;JJ)La/fL; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: ldc2_w 4968226808972176599
      // 225: lload 1
      // 226: invokedynamic u (Ljava/lang/Object;JJ)V bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: goto 238
      // 22e: ldc2_w 4968849518800554635
      // 231: lload 1
      // 232: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/V7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: athrow
      // 238: iload 8
      // 23a: ireturn
      // try (26 -> 34): 35 a/Pl
      // try (28 -> 42): 43 a/Pl
      // try (39 -> 48): 49 a/Pl
      // try (54 -> 57): 58 a/Pl
      // try (56 -> 77): 78 a/Pl
      // try (108 -> 114): 115 a/Pl
      // try (113 -> 125): 126 a/Pl
      // try (119 -> 131): 132 a/Pl
      // try (140 -> 148): 149 a/Pl
      // try (147 -> 160): 161 a/Pl
      // try (153 -> 166): 167 a/Pl
      // try (165 -> 180): 181 a/Pl
      // try (171 -> 186): 187 a/Pl
      // try (185 -> 200): 201 a/Pl
      // try (191 -> 206): 207 a/Pl
      // try (205 -> 226): 227 a/Pl
   }

   static {
      b();
      long var0 = a ^ 28862159741561L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 6989036061070178886L;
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
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 22;
         case 1 -> 61;
         case 2 -> 14;
         case 3 -> 48;
         case 4 -> 37;
         case 5 -> 55;
         case 6 -> 25;
         case 7 -> 18;
         case 8 -> 23;
         case 9 -> 51;
         case 10 -> 24;
         case 11 -> 31;
         case 12 -> 3;
         case 13 -> 46;
         case 14 -> 43;
         case 15 -> 0;
         case 16 -> 5;
         case 17 -> 33;
         case 18 -> 7;
         case 19 -> 28;
         case 20 -> 30;
         case 21 -> 57;
         case 22 -> 1;
         case 23 -> 8;
         case 24 -> 36;
         case 25 -> 12;
         case 26 -> 56;
         case 27 -> 21;
         case 28 -> 59;
         case 29 -> 45;
         case 30 -> 4;
         case 31 -> 26;
         case 32 -> 16;
         case 33 -> 20;
         case 34 -> 9;
         case 35 -> 15;
         case 36 -> 58;
         case 37 -> 41;
         case 38 -> 17;
         case 39 -> 19;
         case 40 -> 32;
         case 41 -> 10;
         case 42 -> 44;
         case 43 -> 11;
         case 44 -> 40;
         case 45 -> 42;
         case 46 -> 38;
         case 47 -> 39;
         case 48 -> 35;
         case 49 -> 60;
         case 50 -> 29;
         case 51 -> 13;
         case 52 -> 27;
         case 53 -> 50;
         case 54 -> 49;
         case 55 -> 54;
         case 56 -> 2;
         case 57 -> 62;
         case 58 -> 34;
         case 59 -> 53;
         case 60 -> 63;
         case 61 -> 52;
         case 62 -> 6;
         default -> 47;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      c[0] = "#>]3q";
      c[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      c[2] = "7\u001cvP";
      c[3] = float.class;
      d[3] = "java/lang/Float";
      c[4] = "-U\u0004\u0011";
      c[5] = void.class;
      d[5] = "java/lang/Void";
      c[6] = "~\u001fgU";
      c[7] = "R\fL";
      c[8] = "OJ\u0018\u0005";
      c[9] = "\u0017\u0011#B";
      c[10] = "6O%H<}Co.G-2\"a%L)hV";
      c[11] = "\u0007\u0003&<m\u0002\f\f7s\f\f\u0007\u00073)";
      c[12] = "&\n\u000f\u0007\u001d\u0012y@\u0010\u007f\u0015c!Z\\\u0007\u0001\u0007cZ\u000b\u0004l";
      c[13] = "Q\u0010s|Wh\u0001\u0012yvm*YvyqR;\u0006\u0010,oP9";
      c[14] = "\u001ea| \u0014!Ncv*.cp\u0007v1C \u0019m08L ";
      c[15] = "(8/\u001d(\u0016n1 \u001d\u0016\u001e\u0012q2T*\u0012,2#\u0014r|";
      c[16] = "\u0015=\u0012%`\u0004\u0011(P;[;)x\u0007r#\u0015M:\u0007% x";
      c[17] = "c\u0001KSeX3\u0003AY_\u0019ZZ\u001b\f9\u0000c\u0017\u0012\f5`";
      c[18] = "\tB<\u001e\u0003\u0016Y@6\u00149A0\u001djMZ\u0014\bMhGP.\u000bT|AW\u0010HE<\u00199";
      c[19] = "\u000eg_\u0007\u0017z^eU\r-8i\u0001U\n\u0012)Yg\u0000\u0014\u0010+";
      c[20] = "e|\u001f\u0001q\u001e5~\u0015\u000bK\\e\u001a\u0013\u001e4Agf\u0017\u000bv_";
      c[21] = "{;\u001dI):+9\u0017C\u0013x0]\u0014@#z/9V@ty";
      c[22] = "]F\b-a\u001e\u001e\u0006L5\u0001\u0006`\t\u0010$\u007f\f\u001cM\u0019#>o^U\u001b3b\u0013\u001a\\\u001cr\u0001";
      c[23] = "\u0003\u0015d?pCS\u0017n5J\u0001Tsh 5\u001c\u0001\u000fl5w\u0002";
      c[24] = "\u000e)\u001bR\u0007)^+\u0011X=O7pGZ\u0007\u007f\\wB\rZ\u0011\f?[\rS/O.\u001bU=";
      c[25] = "+ATVf\u001f{C^\\\\]o']_l_\u007fC\u001f_;\\";
      c[26] = "\u0018K5\u001f.\u0018\u001c^w\u0001\u0015($\r$G~\nBX:E|d";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, V7.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(813081506079472L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(813081506079472L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(813081506079472L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 'I' && var8 != 'd' && var8 != 248) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'u') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("a/V7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
