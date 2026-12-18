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

class VO extends Vb {
   final qk this$0;
   private static final long a = odd.RS(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[28];
   private static final String[] d = new String[28];

   private VO(qk var1) {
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
      // 000: getstatic a/VO.a J
      // 003: ldc2_w 126678720917427
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4968746943280483471
      // 00b: lload 1
      // 00c: invokedynamic £ (JJ)[La/AY; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/VO.this$0 La/qk;
      // 015: ldc2_w 4968237711990421130
      // 018: lload 1
      // 019: invokedynamic ú (Ljava/lang/Object;JJ)La/Le; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: astore 4
      // 020: astore 3
      // 021: aload 4
      // 023: aload 3
      // 024: ifnull 074
      // 027: ifnull 065
      // 02a: goto 037
      // 02d: ldc2_w 4968267351437644595
      // 030: lload 1
      // 031: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: athrow
      // 037: aload 0
      // 038: aload 3
      // 039: ifnull 0b2
      // 03c: goto 049
      // 03f: ldc2_w 4968267351437644595
      // 042: lload 1
      // 043: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: getfield a/VO.this$0 La/qk;
      // 04c: ldc2_w 4969021527865798838
      // 04f: lload 1
      // 050: invokedynamic Å (Ljava/lang/Object;JJ)La/f; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ifnonnull 0b1
      // 058: goto 065
      // 05b: ldc2_w 4968267351437644595
      // 05e: lload 1
      // 05f: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 4
      // 067: goto 074
      // 06a: ldc2_w 4968267351437644595
      // 06d: lload 1
      // 06e: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 3
      // 075: ifnull 08a
      // 078: ifnull 093
      // 07b: goto 088
      // 07e: ldc2_w 4968267351437644595
      // 081: lload 1
      // 082: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 4
      // 08a: ldc2_w 4969566101805099441
      // 08d: lload 1
      // 08e: invokedynamic Å (Ljava/lang/Object;JJ)V bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: aload 0
      // 094: getfield a/VO.this$0 La/qk;
      // 097: aconst_null
      // 098: ldc2_w 4968237711990421130
      // 09b: lload 1
      // 09c: invokedynamic $ (Ljava/lang/Object;La/Le;JJ)V bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: aload 0
      // 0a2: getfield a/VO.this$0 La/qk;
      // 0a5: aconst_null
      // 0a6: ldc2_w 4968732678393227556
      // 0a9: lload 1
      // 0aa: invokedynamic $ (Ljava/lang/Object;La/f;JJ)V bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: bipush 0
      // 0b0: ireturn
      // 0b1: aload 0
      // 0b2: getfield a/VO.this$0 La/qk;
      // 0b5: aload 3
      // 0b6: ifnull 127
      // 0b9: ldc2_w 4968988476464607776
      // 0bc: lload 1
      // 0bd: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ifeq 123
      // 0c5: goto 0d2
      // 0c8: ldc2_w 4968267351437644595
      // 0cb: lload 1
      // 0cc: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: getfield a/VO.this$0 La/qk;
      // 0d6: getstatic a/VO.b J
      // 0d9: l2i
      // 0da: ldc2_w 4968988476464607776
      // 0dd: lload 1
      // 0de: invokedynamic $ (Ljava/lang/Object;ZJJ)V bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: aload 4
      // 0e5: aload 0
      // 0e6: getfield a/VO.this$0 La/qk;
      // 0e9: ldc2_w 4968598913142101509
      // 0ec: lload 1
      // 0ed: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ifle 110
      // 0f5: goto 102
      // 0f8: ldc2_w 4968267351437644595
      // 0fb: lload 1
      // 0fc: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: fconst_1
      // 103: goto 111
      // 106: ldc2_w 4968267351437644595
      // 109: lload 1
      // 10a: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: fconst_0
      // 111: ldc2_w 4969686594360812270
      // 114: lload 1
      // 115: invokedynamic W (JJ)La/vQ; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w 4968861692526312802
      // 11d: lload 1
      // 11e: invokedynamic Å (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: aload 0
      // 124: getfield a/VO.this$0 La/qk;
      // 127: aload 4
      // 129: ldc2_w 4969626462467798890
      // 12c: lload 1
      // 12d: invokedynamic Å (Ljava/lang/Object;JJ)F bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ldc2_w 4969137354258369394
      // 135: lload 1
      // 136: invokedynamic $ (Ljava/lang/Object;FJJ)V bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 4
      // 13d: ldc2_w 4968908998062955457
      // 140: lload 1
      // 141: invokedynamic Å (Ljava/lang/Object;JJ)Z bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: istore 5
      // 148: iload 5
      // 14a: aload 3
      // 14b: ifnull 1ae
      // 14e: ifne 1ac
      // 151: goto 15e
      // 154: ldc2_w 4968267351437644595
      // 157: lload 1
      // 158: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: aload 0
      // 15f: getfield a/VO.this$0 La/qk;
      // 162: ldc2_w 4969137354258369394
      // 165: lload 1
      // 166: invokedynamic ú (Ljava/lang/Object;JJ)F bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: fconst_0
      // 16c: fcmpl
      // 16d: aload 3
      // 16e: ifnull 1ae
      // 171: goto 17e
      // 174: ldc2_w 4968267351437644595
      // 177: lload 1
      // 178: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: ifne 1ac
      // 181: goto 18e
      // 184: ldc2_w 4968267351437644595
      // 187: lload 1
      // 188: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: aload 0
      // 18f: getfield a/VO.this$0 La/qk;
      // 192: getstatic a/VO.b J
      // 195: l2i
      // 196: ldc2_w 4969447413649862539
      // 199: lload 1
      // 19a: invokedynamic $ (Ljava/lang/Object;IJJ)V bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: goto 1ac
      // 1a2: ldc2_w 4968267351437644595
      // 1a5: lload 1
      // 1a6: invokedynamic £ (Ljava/lang/Object;JJ)La/Pl; bsm=a/VO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: athrow
      // 1ac: iload 5
      // 1ae: ireturn
      // try (14 -> 18): 19 a/Pl
      // try (17 -> 26): 27 a/Pl
      // try (23 -> 36): 37 a/Pl
      // try (31 -> 42): 43 a/Pl
      // try (47 -> 50): 51 a/Pl
      // try (74 -> 81): 82 a/Pl
      // try (77 -> 100): 101 a/Pl
      // try (86 -> 107): 107 a/Pl
      // try (132 -> 136): 137 a/Pl
      // try (135 -> 150): 151 a/Pl
      // try (141 -> 156): 157 a/Pl
      // try (155 -> 168): 169 a/Pl
   }

   static {
      b();
      long var0 = a ^ 129483021853854L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -2484733176901366329L;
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
         case 0 -> 61;
         case 1 -> 47;
         case 2 -> 9;
         case 3 -> 31;
         case 4 -> 37;
         case 5 -> 57;
         case 6 -> 43;
         case 7 -> 52;
         case 8 -> 48;
         case 9 -> 13;
         case 10 -> 21;
         case 11 -> 44;
         case 12 -> 11;
         case 13 -> 28;
         case 14 -> 32;
         case 15 -> 10;
         case 16 -> 58;
         case 17 -> 36;
         case 18 -> 41;
         case 19 -> 29;
         case 20 -> 62;
         case 21 -> 55;
         case 22 -> 23;
         case 23 -> 30;
         case 24 -> 16;
         case 25 -> 0;
         case 26 -> 18;
         case 27 -> 50;
         case 28 -> 24;
         case 29 -> 19;
         case 30 -> 22;
         case 31 -> 15;
         case 32 -> 63;
         case 33 -> 7;
         case 34 -> 14;
         case 35 -> 56;
         case 36 -> 51;
         case 37 -> 1;
         case 38 -> 27;
         case 39 -> 53;
         case 40 -> 8;
         case 41 -> 6;
         case 42 -> 2;
         case 43 -> 5;
         case 44 -> 39;
         case 45 -> 25;
         case 46 -> 35;
         case 47 -> 54;
         case 48 -> 46;
         case 49 -> 20;
         case 50 -> 40;
         case 51 -> 38;
         case 52 -> 34;
         case 53 -> 12;
         case 54 -> 45;
         case 55 -> 59;
         case 56 -> 26;
         case 57 -> 42;
         case 58 -> 60;
         case 59 -> 3;
         case 60 -> 49;
         case 61 -> 33;
         case 62 -> 4;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      c[0] = "\u0018\u00030\u0018";
      c[1] = "lz:\u0006";
      c[2] = "\f2gH";
      c[3] = "*$G+";
      c[4] = boolean.class;
      d[4] = "java/lang/Boolean";
      c[5] = float.class;
      d[5] = "java/lang/Float";
      c[6] = "\u0013<O";
      c[7] = int.class;
      d[7] = "java/lang/Integer";
      c[8] = "Wg]";
      c[9] = void.class;
      d[9] = "java/lang/Void";
      c[10] = ">*o\u0006";
      c[11] = "/+MN2\u0005O";
      c[12] = "<\u0013A\u0010";
      c[13] = "I$*N5HB+;\u0001TFI ?[";
      c[14] = "A\u0010E]\u001cGQBU6K5[\u001c[HOE\u001aO\r6RVE\u0001XF\u0013\u0005\u0013\u007f";
      c[15] = "Q\u0007cmC!\u0003\u0014j{>\u0018Yvig_*\u0005\u0015ioG#";
      c[16] = "Aq?4Lq\u0013b6\"1H\u0013\u00004eZ)\u001fy\u007f9Z\u007f";
      c[17] = "\rE!u[[\rM9|6{7\u001fzq\n_NT&q\\8";
      c[18] = "\u0001Y\u0002\u0016knSJ\u000b\u0000\u0016WD(\t\u001a}cCDP\u0006\u007fq";
      c[19] = "Wg\u0017\u0000\u0011/\u0005t\u001e\u0016l2n*N\u0016\u0012t\u0001zW\b\\K";
      c[20] = "5\u001a+`YJg\t\"v$sQk'bYP3\u0004w{G\u001e";
      c[21] = "Y{Y z2\u000bhP6\u0007\u000b0\nTq7;\u0002n\u0014\"j5";
      c[22] = "\"\u0012A\u0016\u0000n\"\u001aY\u001fmv\u0018HG\u0012\u0004vt\u0011[\u0010\u0016\r%\u000b\u0011\u0003\u000f0w\u000eA\u0007m3x\u0015\u001d\u0000VnvJIy";
      c[23] = "V\u000eD[-5\b\u0006\\XW\ti\u0001_Z+x\u000fTD\u001d2E";
      c[24] = "XhAh4\\X`YaYeb7@adFYjN>0?";
      c[25] = "P>362\u0007\u0002-: O>%O>g\u007f\u000e\u000b+~4\"\u0000";
      c[26] = "qcsB3u#pzTNL.\u0012sK#{*br\u0011*i";
      c[27] = "?\\g` \u0012?T\u007fiM=\u0005\u0006ad$\ni_}f6q";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, VO.class.getClassLoader());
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
            var12 = f(930213398780993L, 0L);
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
            var23 = f(930213398780993L, 0L);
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
            var23 = f(930213398780993L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 250 && var8 != '$' && var8 != 'W' && var8 != 'G') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 197) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 163) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("a/VO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
