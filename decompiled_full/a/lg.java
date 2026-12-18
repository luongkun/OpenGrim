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

class lg extends Vb {
   final q4 this$0;
   private static final long a = odd.MV(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[32];
   private static final String[] d = new String[32];

   private lg(q4 var1) {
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
      // 000: getstatic a/lg.a J
      // 003: ldc2_w 85108073762949
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 117808819469124
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 130072578723349
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w 4968952636986489419
      // 01a: lload 1
      // 01b: invokedynamic i (JJ)I bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: istore 7
      // 022: aload 0
      // 023: iload 7
      // 025: ifne 06d
      // 028: getfield a/lg.this$0 La/q4;
      // 02b: ldc2_w 4969106661459936833
      // 02e: lload 1
      // 02f: invokedynamic Ã (Ljava/lang/Object;JJ)La/cJ; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ifnonnull 06c
      // 037: goto 044
      // 03a: ldc2_w 4969687694652140437
      // 03d: lload 1
      // 03e: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: aload 0
      // 045: getfield a/lg.this$0 La/q4;
      // 048: lload 5
      // 04a: bipush 1
      // 04b: anewarray 63
      // 04e: dup_x2
      // 04f: dup_x2
      // 050: pop
      // 051: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 054: bipush 0
      // 055: swap
      // 056: aastore
      // 057: ldc2_w 4969240009681202452
      // 05a: lload 1
      // 05b: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: bipush 0
      // 061: ireturn
      // 062: ldc2_w 4969687694652140437
      // 065: lload 1
      // 066: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 0
      // 06d: getfield a/lg.this$0 La/q4;
      // 070: ldc2_w 4968828095400058131
      // 073: lload 1
      // 074: invokedynamic õ (Ljava/lang/Object;JJ)La/f; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: astore 8
      // 07b: aload 0
      // 07c: iload 7
      // 07e: ifne 106
      // 081: getfield a/lg.this$0 La/q4;
      // 084: ldc2_w 4968716841306087044
      // 087: lload 1
      // 088: invokedynamic õ (Ljava/lang/Object;JJ)Z bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ifeq 105
      // 090: goto 09d
      // 093: ldc2_w 4969687694652140437
      // 096: lload 1
      // 097: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 8
      // 09f: ifnull 105
      // 0a2: goto 0af
      // 0a5: ldc2_w 4969687694652140437
      // 0a8: lload 1
      // 0a9: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: getfield a/lg.this$0 La/q4;
      // 0b3: getstatic a/lg.b J
      // 0b6: l2i
      // 0b7: ldc2_w 4968716841306087044
      // 0ba: lload 1
      // 0bb: invokedynamic d (Ljava/lang/Object;ZJJ)V bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: aload 0
      // 0c1: getfield a/lg.this$0 La/q4;
      // 0c4: aload 8
      // 0c6: ldc2_w 4969027106703272097
      // 0c9: lload 1
      // 0ca: invokedynamic Ã (Ljava/lang/Object;JJ)La/A1; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w 4968889068144141611
      // 0d2: lload 1
      // 0d3: invokedynamic Ã (Ljava/lang/Object;JJ)J bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: lload 3
      // 0d9: bipush 2
      // 0da: anewarray 63
      // 0dd: dup_x2
      // 0de: dup_x2
      // 0df: pop
      // 0e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e3: bipush 1
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x2
      // 0e7: dup_x2
      // 0e8: pop
      // 0e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ec: bipush 0
      // 0ed: swap
      // 0ee: aastore
      // 0ef: ldc2_w 4969416628573674466
      // 0f2: lload 1
      // 0f3: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: goto 105
      // 0fb: ldc2_w 4969687694652140437
      // 0fe: lload 1
      // 0ff: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 0
      // 106: getfield a/lg.this$0 La/q4;
      // 109: ldc2_w 4969625609452549446
      // 10c: lload 1
      // 10d: invokedynamic õ (Ljava/lang/Object;JJ)La/Le; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: astore 9
      // 114: bipush 0
      // 115: istore 10
      // 117: aload 9
      // 119: iload 7
      // 11b: ifne 160
      // 11e: ifnull 153
      // 121: goto 12e
      // 124: ldc2_w 4969687694652140437
      // 127: lload 1
      // 128: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: aload 0
      // 12f: getfield a/lg.this$0 La/q4;
      // 132: aload 9
      // 134: ldc2_w 4969316921273037247
      // 137: lload 1
      // 138: invokedynamic Ã (Ljava/lang/Object;JJ)F bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ldc2_w 4969476895656997325
      // 140: lload 1
      // 141: invokedynamic d (Ljava/lang/Object;FJJ)V bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 9
      // 148: ldc2_w 4968648008594098010
      // 14b: lload 1
      // 14c: invokedynamic Ã (Ljava/lang/Object;JJ)Z bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: istore 10
      // 153: aload 0
      // 154: getfield a/lg.this$0 La/q4;
      // 157: ldc2_w 4969519473469520420
      // 15a: lload 1
      // 15b: invokedynamic õ (Ljava/lang/Object;JJ)La/Le; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: astore 11
      // 162: iload 7
      // 164: ifne 19e
      // 167: aload 11
      // 169: ifnull 1ae
      // 16c: goto 179
      // 16f: ldc2_w 4969687694652140437
      // 172: lload 1
      // 173: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: aload 0
      // 17a: getfield a/lg.this$0 La/q4;
      // 17d: aload 11
      // 17f: ldc2_w 4969316921273037247
      // 182: lload 1
      // 183: invokedynamic Ã (Ljava/lang/Object;JJ)F bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ldc2_w 4968781679609377110
      // 18b: lload 1
      // 18c: invokedynamic d (Ljava/lang/Object;FJJ)V bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: goto 19e
      // 194: ldc2_w 4969687694652140437
      // 197: lload 1
      // 198: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: iload 10
      // 1a0: aload 11
      // 1a2: ldc2_w 4968648008594098010
      // 1a5: lload 1
      // 1a6: invokedynamic Ã (Ljava/lang/Object;JJ)Z bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: ior
      // 1ac: istore 10
      // 1ae: iload 10
      // 1b0: iload 7
      // 1b2: ifne 1f5
      // 1b5: ifne 1f4
      // 1b8: goto 1c5
      // 1bb: ldc2_w 4969687694652140437
      // 1be: lload 1
      // 1bf: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: aload 0
      // 1c6: getfield a/lg.this$0 La/q4;
      // 1c9: ldc2_w 4969200128466921400
      // 1cc: lload 1
      // 1cd: invokedynamic õ (Ljava/lang/Object;JJ)Z bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: iload 7
      // 1d4: ifne 1f5
      // 1d7: goto 1e4
      // 1da: ldc2_w 4969687694652140437
      // 1dd: lload 1
      // 1de: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: athrow
      // 1e4: ifeq 1f8
      // 1e7: goto 1f4
      // 1ea: ldc2_w 4969687694652140437
      // 1ed: lload 1
      // 1ee: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/lg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: bipush 1
      // 1f5: goto 1f9
      // 1f8: bipush 0
      // 1f9: ireturn
      // try (18 -> 26): 27 a/Pl
      // try (21 -> 48): 48 a/Pl
      // try (58 -> 66): 67 a/Pl
      // try (61 -> 73): 74 a/Pl
      // try (71 -> 114): 115 a/Pl
      // try (127 -> 131): 132 a/Pl
      // try (156 -> 160): 161 a/Pl
      // try (158 -> 174): 175 a/Pl
      // try (186 -> 190): 191 a/Pl
      // try (189 -> 202): 203 a/Pl
      // try (195 -> 208): 209 a/Pl
   }

   static {
      b();
      long var0 = a ^ 93827205974897L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 4398005697789645511L;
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
         case 0 -> 53;
         case 1 -> 0;
         case 2 -> 6;
         case 3 -> 62;
         case 4 -> 30;
         case 5 -> 13;
         case 6 -> 9;
         case 7 -> 21;
         case 8 -> 12;
         case 9 -> 39;
         case 10 -> 44;
         case 11 -> 59;
         case 12 -> 34;
         case 13 -> 16;
         case 14 -> 3;
         case 15 -> 35;
         case 16 -> 25;
         case 17 -> 50;
         case 18 -> 43;
         case 19 -> 40;
         case 20 -> 20;
         case 21 -> 36;
         case 22 -> 52;
         case 23 -> 42;
         case 24 -> 41;
         case 25 -> 17;
         case 26 -> 10;
         case 27 -> 31;
         case 28 -> 37;
         case 29 -> 19;
         case 30 -> 33;
         case 31 -> 18;
         case 32 -> 63;
         case 33 -> 28;
         case 34 -> 23;
         case 35 -> 54;
         case 36 -> 2;
         case 37 -> 47;
         case 38 -> 15;
         case 39 -> 11;
         case 40 -> 29;
         case 41 -> 8;
         case 42 -> 56;
         case 43 -> 45;
         case 44 -> 58;
         case 45 -> 51;
         case 46 -> 55;
         case 47 -> 14;
         case 48 -> 24;
         case 49 -> 60;
         case 50 -> 49;
         case 51 -> 7;
         case 52 -> 26;
         case 53 -> 5;
         case 54 -> 27;
         case 55 -> 22;
         case 56 -> 61;
         case 57 -> 1;
         case 58 -> 4;
         case 59 -> 48;
         case 60 -> 57;
         case 61 -> 38;
         case 62 -> 46;
         default -> 32;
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
      c[0] = ":L\t\u001c";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "w\u0018e\u0003";
      c[3] = long.class;
      d[3] = "java/lang/Long";
      c[4] = "\u00117\u0017I";
      c[5] = "p>d*";
      c[6] = "=\u000f,";
      c[7] = boolean.class;
      d[7] = "java/lang/Boolean";
      c[8] = "I0\u007f]";
      c[9] = float.class;
      d[9] = "java/lang/Float";
      c[10] = "H\u0018ZU";
      c[11] = "\nkWr";
      c[12] = "n~\u0015,^?\u001b^\u001e#OpzP\u0015(K*\u000e";
      c[13] = void.class;
      d[13] = "java/lang/Void";
      c[14] = "Wq^@U>\"QUODqC_^D@+7";
      c[15] = "\rSE\u0004\u001dp\u0006\\TK|~\rWP\u0011";
      c[16] = "c{06>\"7`'[\u0018\u001fy3)9i.;gb[";
      c[17] = "dC{\tnT2P7\u0016\u0016p]\u00005\u0011,\u0007>Ft\u0016.=";
      c[18] = "L$\u007f|;\u001a\u000bd6vE7w&\"\u007f=H\u001a!$r\"p";
      c[19] = "\u001c\u0015\u001d(U\u0004\u0018\u0007Ap0@ @]<S@I\u0016NpL8";
      c[20] = "Jn&\u0013Q\n\r.o\u0019/>LW \u0012O^\u001dky\u0005\u0015\u000b";
      c[21] = "\u001a|S_P`^b\u000fSkL''\fUUc\u001b~\u001b\u000f\u0000\u000f";
      c[22] = "\u0003k7+\rHD+~!s|sR0)JD]n4;\u0016\u001c";
      c[23] = "4y{*'os92 Y[u@~%hdr;%=%{";
      c[24] = "\u0010>$\u0017,PW~m\u001dRdb\u0007\"\u001fbP\u0010hf\u0001>\\";
      c[25] = "HFP\u0016@j\u000f\u0006\u0019\u001c>^M\u007fU\u0019\u000fa\u000e\u0004\u000e\u0001B~";
      c[26] = "!n8_-6&$%KG4\u001f,~Mv,/m+Q6]/';\u00026mnr'BG";
      c[27] = ".\u0012GX?\u007fiR\u000eRAKv+APq\u007f.D\u0005N-s";
      c[28] = "IeJ&G!\u000e%\u0003,9'rm\btF.C?\u0018sXKC6\u001d'^&\u001d\"\u0001t9";
      c[29] = "Y2OOj}\u001er\u0006E\u0014I0\u000bINt)\u000e7\u0010Y.|";
      c[30] = "\\\u0018wcJs\u001bX>i4]g\u001051K|VB%6U\u0019VK bSt\b_<14";
      c[31] = "\fxJ-wOHf\u0016!Ll1 \u001bv-]J{\u0003;2 ";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, lg.class.getClassLoader());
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
            var12 = f(1103202732366752L, 0L);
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
            var23 = f(1103202732366752L, 0L);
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
            var23 = f(1103202732366752L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 'd' && var8 != 250 && var8 != 'c') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'i') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("a/lg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
