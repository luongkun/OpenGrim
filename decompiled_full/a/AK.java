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
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;
import org.jspecify.annotations.Nullable;

public class AK extends AU {
   private final @Nullable AG E;
   private final bN a;
   private final Supplier<pD> N;
   private static final long d = odd.bE(MethodHandles.lookup().lookupClass());
   private static final long[] i;
   private static final ConcurrentMap q;
   private static final Map s = new HashMap(13);
   private static final Object[] t = new Object[7];
   private static final String[] v = new String[7];

   public AK(xr var1, Supplier<pD> var2) {
      long var3 = d ^ 48113409493881L;
      long var10001 = var3 ^ 98736632641595L;
      int var5 = (int)((var3 ^ 98736632641595L) >>> 48);
      int var6 = (int)((var3 ^ 98736632641595L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      this(var1, (short)var5, var6, null, (short)var7, var2);
   }

   public AK(xr var1, od var2) {
      long var3 = d ^ 102758904268289L;
      long var5 = var3 ^ 72504430865582L;
      long var7 = var3 ^ 85687298458949L;
      this(var1, E(new Object[]{var2, var5}), var7);
   }

   public AK(od var1) {
      long var2 = d ^ 98911006430127L;
      long var4 = var2 ^ 76354456598784L;
      long var6 = var2 ^ 80738009944299L;
      this(null, E(new Object[]{var1, var4}), var6);
   }

   private AK(@Nullable xr var1, AG var2, long var3) {
      var3 = d ^ var3;
      long var10001 = var3 ^ 35779114684148L;
      int var5 = (int)((var3 ^ 35779114684148L) >>> 48);
      int var6 = (int)((var3 ^ 35779114684148L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      this(var1, (short)var5, var6, var2, (short)var7, var2::C);
   }

   private AK(@Nullable xr param1, @Nullable short param2, int param3, AG param4, short param5, Supplier param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: iload 2
      // 001: i2l
      // 002: bipush 48
      // 004: lshl
      // 005: iload 3
      // 006: i2l
      // 007: bipush 32
      // 009: lshl
      // 00a: bipush 16
      // 00c: lushr
      // 00d: lor
      // 00e: iload 5
      // 010: i2l
      // 011: bipush 48
      // 013: lshl
      // 014: bipush 48
      // 016: lushr
      // 017: lor
      // 018: getstatic a/AK.d J
      // 01b: lxor
      // 01c: lstore 7
      // 01e: ldc2_w -5529512290112812760
      // 021: lload 7
      // 023: invokedynamic U (JJ)[La/AY; bsm=a/AK.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 0
      // 029: aload 1
      // 02a: sipush 6553
      // 02d: ldc2_w 7788835021525861856
      // 030: lload 7
      // 032: lxor
      // 033: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: newarray 10
      // 03a: dup
      // 03b: bipush 0
      // 03c: sipush 4084
      // 03f: ldc2_w 4282030366231417728
      // 042: lload 7
      // 044: lxor
      // 045: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: iastore
      // 04b: dup
      // 04c: bipush 1
      // 04d: sipush 3050
      // 050: ldc2_w 7602152144605763476
      // 053: lload 7
      // 055: lxor
      // 056: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: iastore
      // 05c: dup
      // 05d: bipush 2
      // 05e: sipush 5084
      // 061: ldc2_w 7432020720186118063
      // 064: lload 7
      // 066: lxor
      // 067: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: iastore
      // 06d: dup
      // 06e: bipush 3
      // 06f: sipush 5613
      // 072: ldc2_w 3372976675151006103
      // 075: lload 7
      // 077: lxor
      // 078: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: iastore
      // 07e: dup
      // 07f: bipush 4
      // 080: sipush 26321
      // 083: ldc2_w 5533558853971294894
      // 086: lload 7
      // 088: lxor
      // 089: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: iastore
      // 08f: dup
      // 090: bipush 5
      // 091: sipush 3050
      // 094: ldc2_w 7602152144605763476
      // 097: lload 7
      // 099: lxor
      // 09a: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: iastore
      // 0a0: dup
      // 0a1: sipush 26035
      // 0a4: ldc2_w 3637336615036500430
      // 0a7: lload 7
      // 0a9: lxor
      // 0aa: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: sipush 19180
      // 0b2: ldc2_w 7923916430831130266
      // 0b5: lload 7
      // 0b7: lxor
      // 0b8: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: iastore
      // 0be: invokestatic a/N9.N ([I)La/N9;
      // 0c1: invokespecial a/AU.<init> (La/xr;La/N9;)V
      // 0c4: astore 9
      // 0c6: aload 0
      // 0c7: aload 9
      // 0c9: ifnonnull 194
      // 0cc: aload 4
      // 0ce: putfield a/AK.E La/AG;
      // 0d1: aload 0
      // 0d2: iload 5
      // 0d4: ifgt 186
      // 0d7: aload 6
      // 0d9: putfield a/AK.N Ljava/util/function/Supplier;
      // 0dc: aload 0
      // 0dd: new a/bN
      // 0e0: dup
      // 0e1: bipush 5
      // 0e2: newarray 10
      // 0e4: dup
      // 0e5: bipush 0
      // 0e6: sipush 18553
      // 0e9: ldc2_w 4270773902119113736
      // 0ec: lload 7
      // 0ee: lxor
      // 0ef: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: iastore
      // 0f5: dup
      // 0f6: bipush 1
      // 0f7: sipush 2099
      // 0fa: ldc2_w 3436595442018636867
      // 0fd: lload 7
      // 0ff: lxor
      // 100: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: iastore
      // 106: dup
      // 107: bipush 2
      // 108: sipush 15337
      // 10b: ldc2_w 164327934903609243
      // 10e: lload 7
      // 110: lxor
      // 111: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: iastore
      // 117: dup
      // 118: bipush 3
      // 119: sipush 6821
      // 11c: ldc2_w 6433356201716205264
      // 11f: lload 7
      // 121: lxor
      // 122: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: iastore
      // 128: dup
      // 129: bipush 4
      // 12a: sipush 21573
      // 12d: ldc2_w 2994348116599932978
      // 130: lload 7
      // 132: lxor
      // 133: invokedynamic r (IJ)I bsm=a/AK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: iastore
      // 139: invokestatic a/N9.N ([I)La/N9;
      // 13c: invokespecial a/bN.<init> (La/N9;)V
      // 13f: ldc2_w 0.1
      // 142: invokevirtual a/bN.N (D)La/bN;
      // 145: dconst_1
      // 146: invokevirtual a/bN.j (D)La/bN;
      // 149: ldc2_w 3.0
      // 14c: invokevirtual a/bN.B (D)La/bN;
      // 14f: dconst_1
      // 150: invokevirtual a/bN.F (D)La/bN;
      // 153: putfield a/AK.a La/bN;
      // 156: aload 4
      // 158: ifnull 185
      // 15b: goto 169
      // 15e: ldc2_w -5529315339818994701
      // 161: lload 7
      // 163: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/AK.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: aload 0
      // 16a: bipush 1
      // 16b: anewarray 186
      // 16e: dup
      // 16f: bipush 0
      // 170: aload 4
      // 172: aastore
      // 173: invokevirtual a/AK.u ([La/AY;)La/AI;
      // 176: pop
      // 177: goto 185
      // 17a: ldc2_w -5529315339818994701
      // 17d: lload 7
      // 17f: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/AK.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 0
      // 186: bipush 1
      // 187: anewarray 186
      // 18a: dup
      // 18b: bipush 0
      // 18c: aload 0
      // 18d: getfield a/AK.a La/bN;
      // 190: aastore
      // 191: invokevirtual a/AK.u ([La/AY;)La/AI;
      // 194: pop
      // 195: return
      // try (95 -> 163): 164 a/Pl
      // try (98 -> 177): 178 a/Pl
   }

   private static AG E(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = d ^ var1;
      return new AG(
            N9.N(
               new int[]{
                  c<"r">(21326, 2468890702301271768L ^ var1),
                  c<"r">(16296, 73850137758005821L ^ var1),
                  c<"r">(7060, 5622853444441660933L ^ var1),
                  c<"r">(16296, 73850137758005821L ^ var1),
                  c<"r">(3050, 7602124079211204217L ^ var1)
               }
            )
         )
         .w((od)var0[0]);
   }

   public pD w() {
      return this.N.get();
   }

   public void h(C0D var1, float var2, List<mz> var3) {
      BW.R(var1, BW.b(var2), var3, this.w(), this.a.f());
   }

   @Generated
   public @Nullable AG X() {
      return this.E;
   }

   @Generated
   public bN b() {
      return this.a;
   }

   static {
      a();
      long var0 = d ^ 23737112753140L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[16];
      int var5 = 0;
      String var6 = "\u0014ÀdKäá\u0015ëHV\u0089\u0011\u009a«T\u0001B\u0082\"\u0088ñn4§¥\u007fªN\u0096×tr¤}\ng`<ßykYç£~ð\u0017\u000eñÃ\u009eôªØ¹Ò\u007fEÚáÉ\u001b\u0000o\u008eÝ^oºBÚ\u0014S×M`À|»ÚgæTÕ÷Uü[õ!)I¤@\u0090F\u0088Ì/.\u008d\u0091\u000b:\u0014\u0018÷¾\u0092¦J\u0085";
      int var7 = "\u0014ÀdKäá\u0015ëHV\u0089\u0011\u009a«T\u0001B\u0082\"\u0088ñn4§¥\u007fªN\u0096×tr¤}\ng`<ßykYç£~ð\u0017\u000eñÃ\u009eôªØ¹Ò\u007fEÚáÉ\u001b\u0000o\u008eÝ^oºBÚ\u0014S×M`À|»ÚgæTÕ÷Uü[õ!)I¤@\u0090F\u0088Ì/.\u008d\u0091\u000b:\u0014\u0018÷¾\u0092¦J\u0085"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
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
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     i = var8;
                     q = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "{®¿Á\u008c&õ,\u0083m¤¿äôÓ£";
                  var7 = "{®¿Á\u008c&õ,\u0083m¤¿äôÓ£".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28471;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = q.get(var14);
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
      long var5 = i[var3];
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
      Object[] var9 = (Object[])s.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            s.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/AK", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = q.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      }

      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 35;
         case 1 -> 3;
         case 2 -> 62;
         case 3 -> 54;
         case 4 -> 19;
         case 5 -> 14;
         case 6 -> 18;
         case 7 -> 40;
         case 8 -> 30;
         case 9 -> 4;
         case 10 -> 52;
         case 11 -> 50;
         case 12 -> 2;
         case 13 -> 34;
         case 14 -> 33;
         case 15 -> 29;
         case 16 -> 55;
         case 17 -> 25;
         case 18 -> 44;
         case 19 -> 11;
         case 20 -> 59;
         case 21 -> 27;
         case 22 -> 15;
         case 23 -> 61;
         case 24 -> 58;
         case 25 -> 37;
         case 26 -> 20;
         case 27 -> 13;
         case 28 -> 38;
         case 29 -> 5;
         case 30 -> 51;
         case 31 -> 16;
         case 32 -> 39;
         case 33 -> 46;
         case 34 -> 60;
         case 35 -> 23;
         case 36 -> 12;
         case 37 -> 9;
         case 38 -> 45;
         case 39 -> 22;
         case 40 -> 17;
         case 41 -> 47;
         case 42 -> 36;
         case 43 -> 48;
         case 44 -> 26;
         case 45 -> 21;
         case 46 -> 0;
         case 47 -> 8;
         case 48 -> 32;
         case 49 -> 41;
         case 50 -> 28;
         case 51 -> 53;
         case 52 -> 31;
         case 53 -> 6;
         case 54 -> 49;
         case 55 -> 10;
         case 56 -> 42;
         case 57 -> 57;
         case 58 -> 7;
         case 59 -> 24;
         case 60 -> 1;
         case 61 -> 63;
         case 62 -> 43;
         default -> 56;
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

      v[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      t[0] = "\u0004FKc";
      t[1] = "E7+\u0017\u001e\u0018%";
      t[2] = "c\u0016\u0007r";
      t[3] = "&3Zi";
      t[4] = "\fl:b\u0017>\u0007c+-v0\fh/w";
      t[5] = "}\nR ~\b$\u0002K\u001b\u000b6\u007fSPx N%\u000bNv@";
      t[6] = "y\u001cV)Xq$@Y.cz@EYk\fuxN]j_\u0013z\u0019\u0001:\u0005+q\u001d\u0000ic";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = t[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4], false, AK.class.getClassLoader());
            t[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = v[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            t[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  t[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(326366244238982L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = v[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            t[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(326366244238982L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  t[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(326366244238982L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 'J' && var8 != 232 && var8 != 230) {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)t[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)t[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
