package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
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

public class C8 {
   private int[] U;
   private int f;
   private static int k;
   private static final long a = odd.uv(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] g = new Object[18];
   private static final String[] h = new String[18];

   public C8() {
      long var1 = a ^ 15639304443642L;
      super();
      this.U = new int[a<"n">(26430, 3285203349100030717L ^ var1)];
   }

   public C8 b(int[] var1) {
      long var2 = a ^ 3197589295316L;
      long var4 = var2 ^ 57292193823327L;
      int var10001 = var1.length;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var10001;
      b<"ÿ">(this, var10004, 3156841061599561324L, var2);
      System.arraycopy(var1, 0, this.U, this.f, var1.length);
      this.f += var1.length;
      return this;
   }

   public C8 D(@Nullable CharSequence var1) {
      long var2 = a ^ 52746308614885L;
      long var4 = var2 ^ 27538978771054L;
      String var6 = b<"Ü">(4753932683789978847L, var2);

      try {
         if (var1 == null) {
            return b<"ÿ">(
               this,
               new int[]{
                  a<"n">(15007, 6220191071091186505L ^ var2),
                  a<"n">(4923, 4063657141355803371L ^ var2),
                  a<"n">(22497, 2254505321873290811L ^ var2),
                  a<"n">(22497, 2254505321873290811L ^ var2)
               },
               4753895284734273436L,
               var2
            );
         }
      } catch (Pl var9) {
         throw b<"Ü">(var9, 4755272846241011489L, var2);
      }

      int var10001 = var1.length();
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var10001;
      b<"ÿ">(this, var10004, 4755369273500773469L, var2);
      int var7 = 0;

      C8 var10000;
      while (true) {
         if (var7 < var1.length()) {
            try {
               var10000 = this;
               if (var6 == null) {
                  break;
               }

               this.U[this.f++] = var1.charAt(var7);
               var7++;
               if (var6 != null) {
                  continue;
               }
            } catch (Pl var8) {
               throw b<"Ü">(var8, 4755272846241011489L, var2);
            }
         }

         var10000 = this;
         break;
      }

      return var10000;
   }

   public C8 A(@Nullable Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C8.a J
      // 03: ldc2_w 65658950962290
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8605896035768072776
      // 0b: lload 2
      // 0c: invokedynamic Ü (JJ)Ljava/lang/String; bsm=a/C8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 3a
      // 19: instanceof java/lang/CharSequence
      // 1c: ifeq 4e
      // 1f: goto 2c
      // 22: ldc2_w 8604420907153203638
      // 25: lload 2
      // 26: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/C8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 1
      // 2d: goto 3a
      // 30: ldc2_w 8604420907153203638
      // 33: lload 2
      // 34: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/C8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: checkcast java/lang/CharSequence
      // 3d: astore 5
      // 3f: aload 0
      // 40: aload 5
      // 42: ldc2_w 8605956827950530424
      // 45: lload 2
      // 46: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/C8; bsm=a/C8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: goto 5c
      // 4e: aload 0
      // 4f: aload 1
      // 50: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 53: ldc2_w 8605956827950530424
      // 56: lload 2
      // 57: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/C8; bsm=a/C8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
   }

   public C8 z(char var1) {
      long var2 = a ^ 32222816562314L;
      long var4 = var2 ^ 48092535064065L;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = 1;
      b<"ÿ">(this, var10004, 6309901098964892210L, var2);
      this.U[this.f++] = var1;
      return this;
   }

   public C8 n(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C8.a J
      // 03: ldc2_w 55419956732480
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1827407056341210234
      // 0b: lload 2
      // 0c: invokedynamic Ü (JJ)Ljava/lang/String; bsm=a/C8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: aload 4
      // 17: ifnull 7b
      // 1a: ifeq 7a
      // 1d: goto 2a
      // 20: ldc2_w 1827057278015557508
      // 23: lload 2
      // 24: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/C8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: bipush 4
      // 2b: newarray 10
      // 2d: dup
      // 2e: bipush 0
      // 2f: sipush 9526
      // 32: ldc2_w 8495069334421118027
      // 35: lload 2
      // 36: lxor
      // 37: invokedynamic n (IJ)I bsm=a/C8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: iastore
      // 3d: dup
      // 3e: bipush 1
      // 3f: sipush 9470
      // 42: ldc2_w 4237780008503057804
      // 45: lload 2
      // 46: lxor
      // 47: invokedynamic n (IJ)I bsm=a/C8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: iastore
      // 4d: dup
      // 4e: bipush 2
      // 4f: sipush 4923
      // 52: ldc2_w 4063688582627633742
      // 55: lload 2
      // 56: lxor
      // 57: invokedynamic n (IJ)I bsm=a/C8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: iastore
      // 5d: dup
      // 5e: bipush 3
      // 5f: sipush 27370
      // 62: ldc2_w 7614644267518251934
      // 65: lload 2
      // 66: lxor
      // 67: invokedynamic n (IJ)I bsm=a/C8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: iastore
      // 6d: goto cd
      // 70: ldc2_w 1827057278015557508
      // 73: lload 2
      // 74: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/C8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: bipush 5
      // 7b: newarray 10
      // 7d: dup
      // 7e: bipush 0
      // 7f: sipush 6400
      // 82: ldc2_w 3713527955003187318
      // 85: lload 2
      // 86: lxor
      // 87: invokedynamic n (IJ)I bsm=a/C8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: iastore
      // 8d: dup
      // 8e: bipush 1
      // 8f: sipush 7745
      // 92: ldc2_w 2505219704938735418
      // 95: lload 2
      // 96: lxor
      // 97: invokedynamic n (IJ)I bsm=a/C8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: iastore
      // 9d: dup
      // 9e: bipush 2
      // 9f: sipush 22497
      // a2: ldc2_w 2254475177609227934
      // a5: lload 2
      // a6: lxor
      // a7: invokedynamic n (IJ)I bsm=a/C8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: iastore
      // ad: dup
      // ae: bipush 3
      // af: sipush 2950
      // b2: ldc2_w 2091609906976633596
      // b5: lload 2
      // b6: lxor
      // b7: invokedynamic n (IJ)I bsm=a/C8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: iastore
      // bd: dup
      // be: bipush 4
      // bf: sipush 27370
      // c2: ldc2_w 7614644267518251934
      // c5: lload 2
      // c6: lxor
      // c7: invokedynamic n (IJ)I bsm=a/C8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: iastore
      // cd: ldc2_w 1827378483510443833
      // d0: lload 2
      // d1: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/C8; bsm=a/C8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: areturn
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 53): 53 a/Pl
   }

   public C8 B(int var1) {
      long var2 = a ^ 121037632144376L;
      return b<"ÿ">(this, var1, 4099886909329750335L, var2);
   }

   public C8 A(long var1) {
      long var3 = a ^ 117792263635749L;
      long var5 = var3 ^ 103159644613038L;

      try {
         int var10001 = a<"n">(23850, 2629184644527768887L ^ var3);
         Object[] var10004 = new Object[]{null, var5};
         var10004[0] = var10001;
         b<"ÿ">(this, var10004, -5170638209576151651L, var3);
         if (var1 < 0L) {
            this.U[this.f++] = a<"n">(19160, 3622215676134904513L ^ var3);
         }
      } catch (Pl var13) {
         throw b<"Ü">(var13, -5170594524246479135L, var3);
      }

      long var10000;
      label41: {
         try {
            if (var1 < 0L) {
               var10000 = var1;
               break label41;
            }
         } catch (Pl var14) {
            throw b<"Ü">(var14, -5170594524246479135L, var3);
         }

         var10000 = -var1;
      }

      long var7 = var10000;
      int var9 = this.f;

      do {
         this.U[this.f++] = a<"n">(371, 4066054334979414369L ^ var3) - (int)(var7 % e);
         var7 /= e;
      } while (var7 != 0L);

      int var10 = var9;

      for (int var11 = this.f - 1; var10 < var11; var11--) {
         int var12 = this.U[var10];
         this.U[var10] = this.U[var11];
         this.U[var11] = var12;
         var10++;
      }

      return this;
   }

   public C8 L(float var1) {
      long var2 = a ^ 116673825593616L;
      return b<"ÿ">(this, Float.toString(var1), 7065252305364953626L, var2);
   }

   public C8 G(double var1) {
      long var3 = a ^ 61445127476687L;
      return b<"ÿ">(this, Double.toString(var1), -5849177049790716219L, var3);
   }

   public int[] o() {
      long var1 = a ^ 40930344547828L;
      int[] var3 = Arrays.copyOf(this.U, this.f);
      Arrays.fill(this.U, 0, this.f, 0);
      this.f = a<"n">(3082, 3142353374390592192L ^ var1);
      return var3;
   }

   private void k(Object[] var1) {
      long var2 = (Long)var1[1];
      int var4 = (Integer)var1[0];
      var2 = a ^ var2;
      if (this.f + var4 > this.U.length) {
         int[] var5 = Arrays.copyOf(this.U, Math.max(this.f + var4, this.U.length * 2));
         Arrays.fill(this.U, 0, this.f, 0);
         this.U = var5;
      }
   }

   public static void f(int var0) {
      k = var0;
   }

   public static int s() {
      return k;
   }

   public static int u() {
      int var0 = s();
      return var0 == 0 ? 10 : 0;
   }

   static {
      long var16 = a ^ 82435769270614L;
      a();
      b<"Ü">(0, 4200376737604013522L, var16);
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[14];
      int var8 = 0;
      String var9 = "\u0013\u0015Å\u0093\u0018Ø\u0019e\u0092\u0003E\u0086¤Y\u0012æi\u0003××Í\u0015m\u000bd\\WÛ\u008a\u0006´f\u0015\u000eðbuhy\u009c±ÇÒÙ®\u00ad8\u0095c\u00046\u0090\u009c\u001bÔ:Wñ\u0013ä(\u0004v¶¢à\u0094SÏ\u0012~\u0084\"Éý·AÀ¨<vPt\u0084]ÛT§.\u0011ß7\u0019½Þ\u0080";
      int var10 = "\u0013\u0015Å\u0093\u0018Ø\u0019e\u0092\u0003E\u0086¤Y\u0012æi\u0003××Í\u0015m\u000bd\\WÛ\u008a\u0006´f\u0015\u000eðbuhy\u009c±ÇÒÙ®\u00ad8\u0095c\u00046\u0090\u009c\u001bÔ:Wñ\u0013ä(\u0004v¶¢à\u0094SÏ\u0012~\u0084\"Éý·AÀ¨<vPt\u0084]ÛT§.\u0011ß7\u0019½Þ\u0080"
         .length();
      byte var7 = 0;

      label33:
      while (true) {
         int var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var19 = var11;
         var10001 = var8++;
         long var24 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var13 = var24;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var31 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var7 >= var10) {
                     b = var11;
                     c = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -5929579748267354181L;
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
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var7 < var10) {
                     continue label33;
                  }

                  var9 = "\u000bÑqJ u\u0083eì>Õ-³?ä\u001b";
                  var10 = "\u000bÑqJ u\u0083eì>Õ-³?ä\u001b".length();
                  var7 = 0;
            }

            byte var22 = var7;
            var7 += 8;
            var12 = var9.substring(var22, var7).getBytes("ISO-8859-1");
            var19 = var11;
            var10001 = var8++;
            var24 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8225;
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
         throw new RuntimeException("a/C8", var15);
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
         throw new RuntimeException("a/C8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 36;
         case 2 -> 22;
         case 3 -> 18;
         case 4 -> 47;
         case 5 -> 19;
         case 6 -> 12;
         case 7 -> 10;
         case 8 -> 17;
         case 9 -> 35;
         case 10 -> 55;
         case 11 -> 31;
         case 12 -> 11;
         case 13 -> 46;
         case 14 -> 42;
         case 15 -> 59;
         case 16 -> 33;
         case 17 -> 41;
         case 18 -> 4;
         case 19 -> 40;
         case 20 -> 52;
         case 21 -> 24;
         case 22 -> 60;
         case 23 -> 16;
         case 24 -> 30;
         case 25 -> 39;
         case 26 -> 5;
         case 27 -> 34;
         case 28 -> 48;
         case 29 -> 56;
         case 30 -> 38;
         case 31 -> 14;
         case 32 -> 49;
         case 33 -> 62;
         case 34 -> 54;
         case 35 -> 9;
         case 36 -> 2;
         case 37 -> 13;
         case 38 -> 50;
         case 39 -> 27;
         case 40 -> 3;
         case 41 -> 51;
         case 42 -> 57;
         case 43 -> 28;
         case 44 -> 37;
         case 45 -> 61;
         case 46 -> 43;
         case 47 -> 29;
         case 48 -> 0;
         case 49 -> 8;
         case 50 -> 32;
         case 51 -> 7;
         case 52 -> 63;
         case 53 -> 45;
         case 54 -> 1;
         case 55 -> 6;
         case 56 -> 25;
         case 57 -> 44;
         case 58 -> 15;
         case 59 -> 23;
         case 60 -> 53;
         case 61 -> 20;
         case 62 -> 26;
         default -> 21;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "TU|\u0012";
      g[1] = "{\u000b`\u0018n3p\u0004qW\u00037p\u0018E\u001c1*t\u0004u\u001c";
      g[2] = "&\u001a\u0014W";
      g[3] = "\u0000;ZL";
      g[4] = "z\u00017}\u0007eq\u000e&2z}b\t/{";
      g[5] = "#w\u0002t\u0011?VW\t{\u0000p7Y\u0002p\u0004*C";
      g[6] = void.class;
      h[6] = "java/lang/Void";
      g[7] = "AA";
      g[8] = long.class;
      h[8] = "java/lang/Long";
      g[9] = int.class;
      h[9] = "java/lang/Integer";
      g[10] = "\u0002L\u000bo\f-\tC\u001a m#\u0002H\u001ez";
      g[11] = "8s,<f38tx\u0002BPbt(o`in3`p\u000b7%4/oh7\"`\u0011";
      g[12] = "4\u0002hKwG4\u0005<up$n\u0013>\f`@h\u00153\f\u001aC)Ek\u0018yC.\u0011U";
      g[13] = "\u001c(\u000f0KM\u001by\u0011~{\u0013&zM/J\rH3Lr\u000bv";
      g[14] = "AMW1\u0011\u0012AJ\u0003\u000f0q\u001f\\\u0012s\u0019\b]Q\u00072|\u0016\\\nTb\u001f\u0016[^j";
      g[15] = "=SK[3i=T\u001fe0\ndJ\u000e\u0014;hbLL\u000b^6dB\bZ716\u0012He";
      g[16] = "im\u0012\u0012oSijF,k07pV\u0017?Ppg\u0013V\u0002\tin\u0014\u0011bN~+U,";
      g[17] = "\u0015\u001cSWV\u0014\u0015\u001b\u0007iXwI\u0007\t\u0012TH\u0002\u0019S\u000b;KL\r\u0010VRL\u001e]Pi";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, C8.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(748829273091578L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(748829273091578L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(748829273091578L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 214 && var8 != 233 && var8 != 'o' && var8 != 196) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 220) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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
         throw new RuntimeException("a/C8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
