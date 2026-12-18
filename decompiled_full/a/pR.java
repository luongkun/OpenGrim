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

public class pR {
   private static final vQ K;
   private static final vQ h;
   private static final vQ D;
   private static final vQ b;
   private final ZE E;
   private final Le v;
   private final Le U;
   private final Le f;
   private final Le[] g;
   private final Le[][] W;
   private G2 G;
   private static final long a = odd.mm(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[34];
   private static final String[] d = new String[34];

   public pR() {
      long var1 = a ^ 34309899321620L;
      super();
      this.E = new ZE();
      AY[] var10000 = a<"A">(-485196280504382448L, var1);
      this.v = a<"U">(this.E, 0.0F, -483466827839732388L, var1);
      this.U = a<"U">(this.E, 0.0F, -483466827839732388L, var1);
      this.f = a<"U">(this.E, 0.0F, -483466827839732388L, var1);
      this.g = new Le[a<"A">(-484251537815684870L, var1).length];
      this.W = new Le[a<"A">(-484251537815684870L, var1).length][a<"A">(-484170497190339384L, var1).length];
      this.G = a<"S">(-484852039101569880L, var1);
      G2[] var4 = a<"A">(-484251537815684870L, var1);
      int var5 = var4.length;
      int var6 = 0;
      AY[] var3 = var10000;

      while (var6 < var5) {
         G2 var7 = var4[var6];
         pR var12 = this;

         label27:
         while (true) {
            var12.g[var7.ordinal()] = a<"U">(this.E, 1.0F, -483466827839732388L, var1);

            for (x var11 : a<"A">(-484170497190339384L, var1)) {
               var12 = this;
               if (var3 == null) {
                  continue label27;
               }

               this.W[var7.ordinal()][var11.ordinal()] = a<"U">(this.E, 0.0F, -483466827839732388L, var1);
               if (var3 == null) {
                  break;
               }
            }

            var6++;
            if (var3 == null) {
               return;
            }
            break;
         }
      }
   }

   public void k(boolean param1, @Nullable BL param2, @Nullable G2 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/pR.a J
      // 003: ldc2_w 51841923154218
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 8753322705740401710
      // 00c: lload 4
      // 00e: invokedynamic A (JJ)[La/AY; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 3
      // 016: ifnull 02c
      // 019: aload 0
      // 01a: aload 3
      // 01b: putfield a/pR.G La/G2;
      // 01e: goto 02c
      // 021: ldc2_w 8753589401913927703
      // 024: lload 4
      // 026: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: athrow
      // 02c: aload 0
      // 02d: getfield a/pR.v La/Le;
      // 030: iload 1
      // 031: ifeq 043
      // 034: fconst_1
      // 035: goto 044
      // 038: ldc2_w 8753589401913927703
      // 03b: lload 4
      // 03d: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: fconst_0
      // 044: getstatic a/pR.K La/vQ;
      // 047: ldc2_w 8753862123352882832
      // 04a: lload 4
      // 04c: invokedynamic U (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: aload 0
      // 052: getfield a/pR.U La/Le;
      // 055: aload 3
      // 056: ifnull 068
      // 059: fconst_1
      // 05a: goto 069
      // 05d: ldc2_w 8753589401913927703
      // 060: lload 4
      // 062: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: fconst_0
      // 069: getstatic a/pR.h La/vQ;
      // 06c: ldc2_w 8753862123352882832
      // 06f: lload 4
      // 071: invokedynamic U (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: aload 2
      // 077: aload 6
      // 079: ifnull 08e
      // 07c: ifnull 0e3
      // 07f: goto 08d
      // 082: ldc2_w 8753589401913927703
      // 085: lload 4
      // 087: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 2
      // 08e: aload 6
      // 090: ifnull 0c7
      // 093: ldc2_w 8753625363016410502
      // 096: lload 4
      // 098: invokedynamic U (Ljava/lang/Object;JJ)La/G2; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ldc2_w 8753666930164671638
      // 0a0: lload 4
      // 0a2: invokedynamic S (JJ)La/G2; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: if_acmpne 0e3
      // 0aa: goto 0b8
      // 0ad: ldc2_w 8753589401913927703
      // 0b0: lload 4
      // 0b2: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 2
      // 0b9: goto 0c7
      // 0bc: ldc2_w 8753589401913927703
      // 0bf: lload 4
      // 0c1: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: ldc2_w 8753393019781674705
      // 0ca: lload 4
      // 0cc: invokedynamic U (Ljava/lang/Object;JJ)La/x; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ifnonnull 0e3
      // 0d4: bipush 1
      // 0d5: goto 0e4
      // 0d8: ldc2_w 8753589401913927703
      // 0db: lload 4
      // 0dd: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: bipush 0
      // 0e4: istore 7
      // 0e6: aload 0
      // 0e7: getfield a/pR.f La/Le;
      // 0ea: iload 7
      // 0ec: ifeq 0fe
      // 0ef: fconst_1
      // 0f0: goto 0ff
      // 0f3: ldc2_w 8753589401913927703
      // 0f6: lload 4
      // 0f8: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: fconst_0
      // 0ff: getstatic a/pR.D La/vQ;
      // 102: ldc2_w 8753862123352882832
      // 105: lload 4
      // 107: invokedynamic U (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ldc2_w 8753211900226549956
      // 10f: lload 4
      // 111: invokedynamic A (JJ)[La/G2; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: astore 8
      // 118: aload 8
      // 11a: arraylength
      // 11b: istore 9
      // 11d: bipush 0
      // 11e: istore 10
      // 120: iload 10
      // 122: iload 9
      // 124: if_icmpge 245
      // 127: aload 8
      // 129: iload 10
      // 12b: aaload
      // 12c: astore 11
      // 12e: aload 0
      // 12f: getfield a/pR.g [La/Le;
      // 132: aload 11
      // 134: invokevirtual a/G2.ordinal ()I
      // 137: aaload
      // 138: aload 3
      // 139: aload 6
      // 13b: ifnull 150
      // 13e: ifnull 155
      // 141: goto 14f
      // 144: ldc2_w 8753589401913927703
      // 147: lload 4
      // 149: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: aload 3
      // 150: aload 11
      // 152: if_acmpne 164
      // 155: fconst_1
      // 156: goto 165
      // 159: ldc2_w 8753589401913927703
      // 15c: lload 4
      // 15e: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: fconst_0
      // 165: getstatic a/pR.b La/vQ;
      // 168: ldc2_w 8753862123352882832
      // 16b: lload 4
      // 16d: invokedynamic U (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ldc2_w 8753257619101605110
      // 175: lload 4
      // 177: invokedynamic A (JJ)[La/x; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: astore 12
      // 17e: aload 12
      // 180: arraylength
      // 181: istore 13
      // 183: bipush 0
      // 184: istore 14
      // 186: iload 14
      // 188: iload 13
      // 18a: if_icmpge 23d
      // 18d: aload 12
      // 18f: aload 6
      // 191: ifnull 180
      // 194: iload 14
      // 196: aaload
      // 197: astore 15
      // 199: aload 2
      // 19a: aload 6
      // 19c: ifnull 1b1
      // 19f: ifnull 200
      // 1a2: goto 1b0
      // 1a5: ldc2_w 8753589401913927703
      // 1a8: lload 4
      // 1aa: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: aload 2
      // 1b1: aload 6
      // 1b3: ifnull 1e2
      // 1b6: ldc2_w 8753625363016410502
      // 1b9: lload 4
      // 1bb: invokedynamic U (Ljava/lang/Object;JJ)La/G2; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: aload 11
      // 1c2: if_acmpne 200
      // 1c5: goto 1d3
      // 1c8: ldc2_w 8753589401913927703
      // 1cb: lload 4
      // 1cd: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: athrow
      // 1d3: aload 2
      // 1d4: goto 1e2
      // 1d7: ldc2_w 8753589401913927703
      // 1da: lload 4
      // 1dc: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: athrow
      // 1e2: ldc2_w 8753393019781674705
      // 1e5: lload 4
      // 1e7: invokedynamic U (Ljava/lang/Object;JJ)La/x; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: aload 15
      // 1ee: if_acmpne 200
      // 1f1: bipush 1
      // 1f2: goto 201
      // 1f5: ldc2_w 8753589401913927703
      // 1f8: lload 4
      // 1fa: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: athrow
      // 200: bipush 0
      // 201: istore 16
      // 203: aload 0
      // 204: getfield a/pR.W [[La/Le;
      // 207: aload 11
      // 209: invokevirtual a/G2.ordinal ()I
      // 20c: aaload
      // 20d: aload 15
      // 20f: invokevirtual a/x.ordinal ()I
      // 212: aaload
      // 213: iload 16
      // 215: ifeq 227
      // 218: fconst_1
      // 219: goto 228
      // 21c: ldc2_w 8753589401913927703
      // 21f: lload 4
      // 221: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: fconst_0
      // 228: getstatic a/pR.D La/vQ;
      // 22b: ldc2_w 8753862123352882832
      // 22e: lload 4
      // 230: invokedynamic U (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/pR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: aload 6
      // 237: iinc 14 1
      // 23a: ifnonnull 186
      // 23d: iinc 10 1
      // 240: aload 6
      // 242: ifnonnull 120
      // 245: return
      // try (8 -> 13): 14 a/Pl
      // try (18 -> 24): 24 a/Pl
      // try (29 -> 39): 39 a/Pl
      // try (44 -> 52): 53 a/Pl
      // try (58 -> 67): 68 a/Pl
      // try (60 -> 73): 74 a/Pl
      // try (78 -> 84): 84 a/Pl
      // try (90 -> 96): 96 a/Pl
      // try (121 -> 130): 131 a/Pl
      // try (136 -> 140): 140 a/Pl
      // try (167 -> 171): 172 a/Pl
      // try (177 -> 184): 185 a/Pl
      // try (179 -> 190): 191 a/Pl
      // try (195 -> 202): 202 a/Pl
      // try (208 -> 220): 220 a/Pl
   }

   public void d() {
      long var1 = a ^ 22754164835512L;
      a<"U">(this, false, null, null, -222439294291626865L, var1);
   }

   public float M() {
      long var1 = a ^ 121834647979382L;
      return a<"U">(this.v, 9018598791777081565L, var1);
   }

   public float j() {
      long var1 = a ^ 60699152116098L;
      return a<"U">(this.U, 1286945562904474665L, var1);
   }

   public G2 q() {
      return this.G;
   }

   public float n(G2 var1) {
      long var2 = a ^ 34497872556142L;
      return a<"U">(this.g[var1.ordinal()], 589987491759107525L, var2);
   }

   public float F(G2 var1, @Nullable x var2) {
      long var3 = a ^ 44369514099975L;

      try {
         if (var2 == null) {
            return a<"U">(this.f, 961862967298205868L, var3);
         }
      } catch (Pl var5) {
         throw a<"A">(var5, 961510077829635130L, var3);
      }

      return a<"U">(this.W[var1.ordinal()][var2.ordinal()], 961862967298205868L, var3);
   }

   public float K() {
      long var1 = a ^ 128142392315203L;
      AY[] var10000 = a<"A">(3824496383690850375L, var1);
      float var4 = a<"U">(this.f, 3827326945277743336L, var1);
      AY[] var3 = var10000;
      Le[][] var5 = this.W;
      int var6 = var5.length;
      int var7 = 0;

      while (var7 < var6) {
         Le[] var8 = var5[var7];
         Le[] var9 = var8;
         int var10 = var9.length;
         int var11 = 0;

         while (true) {
            if (var11 < var10) {
               Le var12 = var9[var11];
               var10000 = var3;
               var4 = Math.max(var4, a<"U">(var12, 3827326945277743336L, var1));

               try {
                  if (var10000 == null) {
                     break;
                  }

                  var11++;
                  if (var3 != null) {
                     continue;
                  }
               } catch (Pl var13) {
                  throw a<"A">(var13, 3824581393801307262L, var1);
               }
            }

            var7++;
            break;
         }

         if (var3 == null) {
            break;
         }
      }

      return var4;
   }

   static {
      long var11 = a ^ 85580600210537L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[3];
      int var4 = 0;
      String var5 = "yí'\u001eõ\u0099~Ú\u008eæ4¼¤é\u0094ÏÂå²\"Ë|\u000eø";
      int var6 = "yí'\u001eõ\u0099~Ú\u008eæ4¼¤é\u0094ÏÂå²\"Ë|\u000eø".length();
      byte var3 = 0;

      do {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         var10001 = var4++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      K = a<"A">(var0[2], a<"S">(881102285847142516L, var11), 880966138043153886L, var11);
      h = a<"A">(var0[0], a<"S">(881057629760945290L, var11), 880966138043153886L, var11);
      D = a<"A">(var0[1], a<"S">(881057629760945290L, var11), 880966138043153886L, var11);
      b = a<"A">(var0[0], a<"S">(881057629760945290L, var11), 880966138043153886L, var11);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 19;
         case 1 -> 3;
         case 2 -> 32;
         case 3 -> 23;
         case 4 -> 52;
         case 5 -> 60;
         case 6 -> 58;
         case 7 -> 42;
         case 8 -> 16;
         case 9 -> 63;
         case 10 -> 36;
         case 11 -> 8;
         case 12 -> 62;
         case 13 -> 47;
         case 14 -> 26;
         case 15 -> 18;
         case 16 -> 4;
         case 17 -> 51;
         case 18 -> 43;
         case 19 -> 44;
         case 20 -> 13;
         case 21 -> 6;
         case 22 -> 31;
         case 23 -> 38;
         case 24 -> 57;
         case 25 -> 33;
         case 26 -> 30;
         case 27 -> 27;
         case 28 -> 53;
         case 29 -> 20;
         case 30 -> 17;
         case 31 -> 61;
         case 32 -> 39;
         case 33 -> 22;
         case 34 -> 24;
         case 35 -> 7;
         case 36 -> 11;
         case 37 -> 28;
         case 38 -> 54;
         case 39 -> 50;
         case 40 -> 56;
         case 41 -> 40;
         case 42 -> 55;
         case 43 -> 5;
         case 44 -> 29;
         case 45 -> 46;
         case 46 -> 14;
         case 47 -> 15;
         case 48 -> 49;
         case 49 -> 34;
         case 50 -> 35;
         case 51 -> 45;
         case 52 -> 2;
         case 53 -> 41;
         case 54 -> 37;
         case 55 -> 0;
         case 56 -> 10;
         case 57 -> 59;
         case 58 -> 48;
         case 59 -> 1;
         case 60 -> 21;
         case 61 -> 9;
         case 62 -> 25;
         default -> 12;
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

   private static void a() {
      c[0] = "=d\u0017f";
      c[1] = float.class;
      d[1] = "java/lang/Float";
      c[2] = "QwaJ";
      c[3] = "R\u001c\f54\u00052";
      c[4] = "=\b\u00038";
      c[5] = "4\u001fhR";
      c[6] = "\b\u0014\u000fO";
      c[7] = "m$+v";
      c[8] = "@$!V";
      c[9] = long.class;
      d[9] = "java/lang/Long";
      c[10] = boolean.class;
      d[10] = "java/lang/Boolean";
      c[11] = "9_\u0012\u0002";
      c[12] = "[/\n\"";
      c[13] = void.class;
      d[13] = "java/lang/Void";
      c[14] = "\u0019\u001d8";
      c[15] = "l`\u0005n[+";
      c[16] = "2;Q\u00072LR";
      c[17] = "W\u001a ";
      c[18] = "\u0002\u0016S\\";
      c[19] = "6_\u0006u[&=P\u0017::(6[\u0013`";
      c[20] = "\u00137\u001e\b$YHl\bOGr/:Z\u0018'YTl\u0000\u000b'";
      c[21] = "+6{\u00159?pmmRZ\u0016\u0017;?\u0005:?lme\u0016:";
      c[22] = "WOMDd8X\u0013O\f\u001c%W\u0010V\u0010g[W\u0012\u0017\u001ev6RN\u0015D\u001c";
      c[23] = "\u0003\u001d\"\u001c2V\t\u0011=\u001b\u000bNZ\u000b:\u000ep0Y\u00049\u0018kIK\u0001.\u001c\u000b";
      c[24] = "\u0014a3\fD\u001dD!*Jx\u0011v\u001d#\u000e\u001eOS~,R\u001c\u0007+";
      c[25] = "\u000e\u0016nyn\u0006T\u001b#>^G7N0a<YP\u000f3n36";
      c[26] = "<\t\u001f+acl_D?\u00044\u0007^\u001d%vfh\u001eE\"e];^K=?2{\u0006L.\u0004";
      c[27] = "\n\b\tr!SKR\u0016uHo4\r\u0019ww\u000fJ\u000e\u0001%y6\t\f\f/:M_V\u001f/H\b\u000f]Z&-IUB]O";
      c[28] = "\\%aZ\u00186V)~]!\u001elgv@^i\nmz_Y";
      c[29] = ",E!\u0016,:|\u00058P\u0010\u0001T9h]u.*_bQj)\u0013";
      c[30] = "F6\u0001r0\rM+\u0002K{m\u0011m\u001d%9\u0004\u0018=Z:\u0000\u0006G/Y;z\u0010Q*\u001dK1RY \u0005u{\u0010A,d";
      c[31] = ")Aayicy\u0017:m\f>\u0012\u0014.o4lkO-o}]-V&$06}\u0016?b\fm`O $jglP'\u001d=bcX>#w {T_";
      c[32] = "*-EL9O0h\u0014S\\\tAjGL2K(c\u0017\u000b-r/7\u001d\fl\u0012$*\u001e5";
      c[33] = "2)\u0005~ \"94\u0006G\\Ber\u0019))+l\"^6\u0010";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, pR.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(1359195872907123L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1359195872907123L, 0L);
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
            var23 = b(1359195872907123L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'h' && var8 != 'D' && var8 != 'S' && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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
         throw new RuntimeException("a/pR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
