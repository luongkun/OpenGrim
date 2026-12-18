package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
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

public class HI extends HW {
   private final bN M;
   private final List<CEs> r;
   private final CNw X;
   private static String[] K;
   private static final long a = odd.TC(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   public HI(UW var1) {
      long var2 = a ^ 76632093732355L;
      int[] var10002 = new int[a<"j">(31379, 5636874983818499010L ^ var2)];
      var10002[0] = a<"j">(16519, 1853370076411439575L ^ var2);
      var10002[1] = a<"j">(5008, 3617654190353021645L ^ var2);
      var10002[2] = a<"j">(11314, 8302610519523542382L ^ var2);
      var10002[3] = a<"j">(11314, 8302610519523542382L ^ var2);
      var10002[4] = a<"j">(12550, 1389983262402533457L ^ var2);
      var10002[5] = a<"j">(26538, 1626942699532914424L ^ var2);
      super(var1, N9.N(var10002));
      this.M = new bN(
            this.w,
            N9.N(
               new int[]{
                  a<"j">(30619, 7718855147191213775L ^ var2),
                  a<"j">(12372, 4668734402416400641L ^ var2),
                  a<"j">(28439, 1969170787661776449L ^ var2),
                  a<"j">(25928, 8586305734535810075L ^ var2)
               }
            )
         )
         .N(0.05)
         .j(0.0)
         .B(4.0)
         .F(1.0);
      this.r = new ArrayList<>();
      b<"è">(5281307701214205584L, var2);
      this.X = new CNw(od.L);

      try {
         this.M.P(this::i);
         if (b<"è">(5281203237935905704L, var2)) {
            b<"è">(new String[1], 5281165439220864821L, var2);
         }
      } catch (Pl var5) {
         throw b<"è">(var5, 5281070748331141297L, var2);
      }
   }

   @Override
   public boolean e() {
      return true;
   }

   @Override
   public void B(Ou param1, CEs param2, List<HZ> param3, mz param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HI.a J
      // 03: ldc2_w 32175974412366
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -7563899277607991075
      // 0c: lload 5
      // 0e: invokedynamic è (JJ)[Ljava/lang/String; bsm=a/HI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 3
      // 16: invokeinterface java/util/List.size ()I 1
      // 1b: aload 7
      // 1d: ifnull 5b
      // 20: bipush 2
      // 21: if_icmplt 69
      // 24: goto 32
      // 27: ldc2_w -7563943818139781380
      // 2a: lload 5
      // 2c: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/HI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 0
      // 33: aload 7
      // 35: ifnull 5f
      // 38: goto 46
      // 3b: ldc2_w -7563943818139781380
      // 3e: lload 5
      // 40: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/HI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: getfield a/HI.w La/UW;
      // 49: aload 2
      // 4a: invokevirtual a/UW.b (La/CEs;)Z
      // 4d: goto 5b
      // 50: ldc2_w -7563943818139781380
      // 53: lload 5
      // 55: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/HI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: ifeq 69
      // 5e: aload 0
      // 5f: getfield a/HI.r Ljava/util/List;
      // 62: aload 2
      // 63: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 68: pop
      // 69: return
      // try (8 -> 14): 15 a/Pl
      // try (12 -> 22): 23 a/Pl
      // try (19 -> 30): 31 a/Pl
   }

   @Override
   public void N(Ou param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HI.a J
      // 03: ldc2_w 40048987244964
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 104891245986504
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 91347606920873
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w 7993212595710030135
      // 1b: lload 2
      // 1c: invokedynamic è (JJ)[Ljava/lang/String; bsm=a/HI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: aload 0
      // 24: aload 8
      // 26: ifnull 4d
      // 29: getfield a/HI.r Ljava/util/List;
      // 2c: invokeinterface java/util/List.isEmpty ()Z 1
      // 31: ifeq 4c
      // 34: goto 41
      // 37: ldc2_w 7993115297142460182
      // 3a: lload 2
      // 3b: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/HI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: return
      // 42: ldc2_w 7993115297142460182
      // 45: lload 2
      // 46: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/HI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 0
      // 4d: getfield a/HI.r Ljava/util/List;
      // 50: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 53: astore 9
      // 55: aload 8
      // 57: ifnull b5
      // 5a: aload 1
      // 5b: invokevirtual a/Ou.n ()Z
      // 5e: ifeq ba
      // 61: goto 6e
      // 64: ldc2_w 7993115297142460182
      // 67: lload 2
      // 68: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/HI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: aload 1
      // 70: lload 4
      // 72: aload 9
      // 74: getstatic a/f_.P La/f_;
      // 77: bipush 4
      // 78: anewarray 228
      // 7b: dup_x1
      // 7c: swap
      // 7d: bipush 3
      // 7e: swap
      // 7f: aastore
      // 80: dup_x1
      // 81: swap
      // 82: bipush 2
      // 83: swap
      // 84: aastore
      // 85: dup_x2
      // 86: dup_x2
      // 87: pop
      // 88: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8b: bipush 1
      // 8c: swap
      // 8d: aastore
      // 8e: dup_x1
      // 8f: swap
      // 90: bipush 0
      // 91: swap
      // 92: aastore
      // 93: invokevirtual a/HI.W ([Ljava/lang/Object;)V
      // 96: aload 1
      // 97: getstatic a/xJ.m La/xJ;
      // 9a: aload 0
      // 9b: lload 6
      // 9d: aload 1
      // 9e: aload 9
      // a0: invokedynamic run (La/HI;JLa/Ou;Ljava/util/List;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/HI.lambda$render$0 (JLa/Ou;Ljava/util/List;)V, ()V ]
      // a5: invokevirtual a/Ou.l (La/xJ;Ljava/lang/Runnable;)V
      // a8: goto b5
      // ab: ldc2_w 7993115297142460182
      // ae: lload 2
      // af: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/HI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: aload 8
      // b7: ifnonnull ef
      // ba: aload 0
      // bb: aload 1
      // bc: lload 4
      // be: aload 9
      // c0: getstatic a/f_.o La/f_;
      // c3: bipush 4
      // c4: anewarray 228
      // c7: dup_x1
      // c8: swap
      // c9: bipush 3
      // ca: swap
      // cb: aastore
      // cc: dup_x1
      // cd: swap
      // ce: bipush 2
      // cf: swap
      // d0: aastore
      // d1: dup_x2
      // d2: dup_x2
      // d3: pop
      // d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d7: bipush 1
      // d8: swap
      // d9: aastore
      // da: dup_x1
      // db: swap
      // dc: bipush 0
      // dd: swap
      // de: aastore
      // df: invokevirtual a/HI.W ([Ljava/lang/Object;)V
      // e2: goto ef
      // e5: ldc2_w 7993115297142460182
      // e8: lload 2
      // e9: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/HI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee: athrow
      // ef: aload 0
      // f0: getfield a/HI.r Ljava/util/List;
      // f3: invokeinterface java/util/List.clear ()V 1
      // f8: return
      // try (18 -> 24): 25 a/Pl
      // try (21 -> 30): 30 a/Pl
      // try (38 -> 43): 44 a/Pl
      // try (40 -> 86): 87 a/Pl
      // try (91 -> 123): 124 a/Pl
   }

   @Override
   public void D() {
      this.r.clear();
   }

   private void W(Object[] var1) {
      Ou var6 = (Ou)var1[0];
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      this.X.D(var6.o());
      float var8 = this.M.O();
      String[] var10000 = b<"è">(-8399555076666256204L, var3);
      float var9 = (float)this.w.F();
      long var10 = var6.c();
      Iterator var12 = ((List)var1[2]).iterator();
      String[] var7 = var10000;

      while (var12.hasNext()) {
         CEs var13 = (CEs)var12.next();
         List var14 = this.w
            .p()
            .get(var13)
            .stream()
            .map(var3x -> new Eo(var3x.DG(), 1.0F - Math.clamp((float)(var10 - var3x.U1()) / var9, 0.0F, 1.0F)))
            .toList();
         OI.k(var14, var13.T(), this.X, (f_)var1[3], var8, var6.f());
         if (var7 == null) {
            break;
         }
      }
   }

   public static void P(String[] var0) {
      K = var0;
   }

   public static String[] S() {
      return K;
   }

   static {
      long var11 = a ^ 69740130143373L;
      a();
      String[] var10000 = new String[5];
      b<"è">(var10000, -1458025932772936261L, var11);
      Cipher var0;
      Cipher var14 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var14.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[10];
      int var3 = 0;
      String var4 = "$\u0003à=\u008dj\u0095ê\u008d*\u0093 !øiOÃ\"\\\u001b\"b\u0017·êÕ{O~õ\u0089Ó\u009eÍ\u0018\u0094\u000e\b¬\u0091\u0017¹ñA\u009e\u0013Ô^Å\"C\u00adXÕM]ãtö\u009f\tNð\u0019";
      int var5 = "$\u0003à=\u008dj\u0095ê\u008d*\u0093 !øiOÃ\"\\\u001b\"b\u0017·êÕ{O~õ\u0089Ó\u009eÍ\u0018\u0094\u000e\b¬\u0091\u0017¹ñA\u009e\u0013Ô^Å\"C\u00adXÕM]ãtö\u009f\tNð\u0019"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var15 = var6;
         var10001 = var3++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var15[var10001] = var22;
                  if (var2 >= var5) {
                     b = var6;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var15[var10001] = var22;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "\u0017$4\u0019\u0005\u0091µÀí}Uá1¢Ä\u0019";
                  var5 = "\u0017$4\u0019\u0005\u0091µÀí}Uá1¢Ä\u0019".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var15 = var6;
            var10001 = var3++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8220;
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
         throw new RuntimeException("a/HI", var15);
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
         throw new RuntimeException("a/HI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 4;
         case 1 -> 36;
         case 2 -> 56;
         case 3 -> 49;
         case 4 -> 7;
         case 5 -> 39;
         case 6 -> 26;
         case 7 -> 18;
         case 8 -> 57;
         case 9 -> 0;
         case 10 -> 46;
         case 11 -> 20;
         case 12 -> 31;
         case 13 -> 10;
         case 14 -> 5;
         case 15 -> 1;
         case 16 -> 48;
         case 17 -> 55;
         case 18 -> 2;
         case 19 -> 47;
         case 20 -> 3;
         case 21 -> 33;
         case 22 -> 52;
         case 23 -> 61;
         case 24 -> 12;
         case 25 -> 19;
         case 26 -> 51;
         case 27 -> 13;
         case 28 -> 40;
         case 29 -> 24;
         case 30 -> 15;
         case 31 -> 30;
         case 32 -> 38;
         case 33 -> 63;
         case 34 -> 43;
         case 35 -> 34;
         case 36 -> 16;
         case 37 -> 54;
         case 38 -> 42;
         case 39 -> 14;
         case 40 -> 28;
         case 41 -> 35;
         case 42 -> 62;
         case 43 -> 11;
         case 44 -> 59;
         case 45 -> 58;
         case 46 -> 32;
         case 47 -> 27;
         case 48 -> 8;
         case 49 -> 50;
         case 50 -> 22;
         case 51 -> 23;
         case 52 -> 29;
         case 53 -> 44;
         case 54 -> 37;
         case 55 -> 53;
         case 56 -> 6;
         case 57 -> 45;
         case 58 -> 21;
         case 59 -> 41;
         case 60 -> 25;
         case 61 -> 9;
         case 62 -> 60;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "pkv\\";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = "A#sj";
      e[3] = "'&?\u0004w6R\u00064\u000bfy/\u001e'\fo0G";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = " }_^";
      e[6] = "\u0018\u00159\u000eZ\u000em52\u0001KA\u0010-!\u0006B\bx";
      e[7] = "rW#'\u0010\u0000yX2hq\u000erS62";
      e[8] = "=\u0002\u0001\u0018J\u0011zP\u0015^3,\u0007\u0007\u0015\u0019JHx\u0003\t\u0005^t<Q\u001e\u0003N\u00166P\u0001\r3";
      e[9] = "\u0013Ihla+T\u001b|*\u0018')Kdl%qI\u0012u{wN\u0012\u000ea*'.K\u001fvx\u0018";
      e[10] = ";{$\u0012up|)0T\fN\u0001~0\u0013u)~z,\u000fa\u0015";
      e[11] = "lh7\u000bz06r\u007fm K6g5\u001d$umk2W@";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, HI.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(512016982273417L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(512016982273417L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(512016982273417L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 'B' && var8 != 'c' && var8 != 'P') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 232) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("a/HI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
