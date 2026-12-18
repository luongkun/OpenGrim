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

public abstract class xn extends x5 implements C1 {
   private final AG b;
   private final lS D;
   private static final long a = odd.ce(MethodHandles.lookup().lookupClass());
   private static final long[] i;
   private static final ConcurrentMap o;
   private static final Map p = new HashMap(13);
   private static final Object[] z = new Object[53];
   private static final String[] B = new String[53];

   protected xn(String var1, String var2) {
      long var3 = a ^ 5516278508931L;
      super(var1, var2, 2.0);
      this.b = new AG(
         this,
         i<"l">(
            new int[]{
               c<"c">(10945, 9099230774869724178L ^ var3),
               c<"c">(32321, 7641341852671039633L ^ var3),
               c<"c">(13233, 6508803213252302176L ^ var3),
               c<"c">(32321, 7641341852671039633L ^ var3),
               c<"c">(460, 3856276009104516894L ^ var3)
            },
            -7406582723449820566L,
            var3
         )
      );
      this.D = i<"ù">(new lS(this), true, -7405816688061658257L, var3);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public final eX c(_F var1, Ra var2, SI var3, boolean var4) {
      long var5 = a ^ 51674195251833L;
      boolean var10000 = i<"l">(-1815173462447207244L, var5);
      List var8 = i<"ù">(this, var3, var4, -1815742208449405061L, var5);
      boolean var7 = var10000;

      label48: {
         label43: {
            try {
               var19 = var8;
               if (var7) {
                  break label43;
               }

               if (var8 == null) {
                  break label48;
               }
            } catch (Pl var17) {
               throw i<"l">(var17, -1815142593862965482L, var5);
            }

            var19 = var8;
         }

         try {
            if (var19.isEmpty()) {
               break label48;
            }
         } catch (Pl var16) {
            throw i<"l">(var16, -1815142593862965482L, var5);
         }

         float var9 = i<"ù">(this, var2, var4, -1815434529363911476L, var5);
         wi var10 = i<"ù">(this, var9, -1818412219995995653L, var5);
         float var11 = 0.0F;
         float var12 = i<"ù">(this, var10, var9, -1815607456091710913L, var5);
         Iterator var13 = var8.iterator();

         float var10001;
         while (true) {
            if (var13.hasNext()) {
               mC var14 = (mC)var13.next();
               var20 = var11;
               var10001 = i<"ù">(this, var10, i<"ù">(var14, -1817030680343112650L, var5), var9, -1818663320732908869L, var5);
               if (var7) {
                  break;
               }

               var11 = Math.max(var11, var10001);
               if (!var7) {
                  continue;
               }
            }

            var20 = var8.size() * var12;
            var10001 = Math.max(0, var8.size() - 1) * i<"ù">(this, var9, -1815248004766661183L, var5);
            break;
         }

         float var18 = var20 + var10001;
         return new eX(var11, var18);
      }

      try {
         return i<"ù">(this, -1815488932004143380L, var5);
      } catch (Pl var15) {
         throw i<"l">(var15, -1815142593862965482L, var5);
      }
   }

   @Override
   public final void A(_F param1, Ra param2, Ra param3, SI param4, boolean param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/xn.a J
      // 003: ldc2_w 72559155577121
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w 3859642026857565294
      // 00c: lload 6
      // 00e: invokedynamic l (JJ)Z bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: aload 4
      // 016: iload 5
      // 018: ldc2_w 3861096804926639139
      // 01b: lload 6
      // 01d: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Ljava/util/List; bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: astore 9
      // 024: istore 8
      // 026: aload 9
      // 028: iload 8
      // 02a: ifeq 040
      // 02d: ifnull 048
      // 030: goto 03e
      // 033: ldc2_w 3861623852570326094
      // 036: lload 6
      // 038: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: aload 9
      // 040: invokeinterface java/util/List.isEmpty ()Z 1
      // 045: ifeq 054
      // 048: return
      // 049: ldc2_w 3861623852570326094
      // 04c: lload 6
      // 04e: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 0
      // 055: iload 5
      // 057: ldc2_w 3862492203568018951
      // 05a: lload 6
      // 05c: invokedynamic ù (Ljava/lang/Object;ZJJ)F bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: fstore 10
      // 063: fload 10
      // 065: iload 8
      // 067: ifeq 097
      // 06a: fconst_0
      // 06b: fcmpl
      // 06c: ifne 089
      // 06f: goto 07d
      // 072: ldc2_w 3861623852570326094
      // 075: lload 6
      // 077: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: return
      // 07e: ldc2_w 3861623852570326094
      // 081: lload 6
      // 083: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 0
      // 08a: aload 3
      // 08b: iload 5
      // 08d: ldc2_w 3861318710316093332
      // 090: lload 6
      // 092: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;ZJJ)F bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: fstore 11
      // 099: aload 0
      // 09a: fload 11
      // 09c: ldc2_w 3862923800233644707
      // 09f: lload 6
      // 0a1: invokedynamic ù (Ljava/lang/Object;FJJ)La/wi; bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: astore 12
      // 0a8: aload 0
      // 0a9: aload 12
      // 0ab: fload 11
      // 0ad: ldc2_w 3861209554186832231
      // 0b0: lload 6
      // 0b2: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: fstore 13
      // 0b9: aload 0
      // 0ba: fload 11
      // 0bc: ldc2_w 3861448054651049625
      // 0bf: lload 6
      // 0c1: invokedynamic ù (Ljava/lang/Object;FJJ)F bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: fstore 14
      // 0c8: aload 2
      // 0c9: ldc2_w 3862438034041921506
      // 0cc: lload 6
      // 0ce: invokedynamic ù (Ljava/lang/Object;JJ)F bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: fstore 15
      // 0d5: aload 9
      // 0d7: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0dc: astore 16
      // 0de: aload 16
      // 0e0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0e5: ifeq 141
      // 0e8: aload 16
      // 0ea: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ef: checkcast a/mC
      // 0f2: astore 17
      // 0f4: iload 8
      // 0f6: aload 0
      // 0f7: aload 1
      // 0f8: aload 17
      // 0fa: aload 2
      // 0fb: ldc2_w 3862834074517942238
      // 0fe: lload 6
      // 100: invokedynamic ù (Ljava/lang/Object;JJ)F bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: fload 15
      // 107: aload 0
      // 108: aload 12
      // 10a: aload 17
      // 10c: ldc2_w 3859852317542401902
      // 10f: lload 6
      // 111: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: fload 11
      // 118: ldc2_w 3862575942472962531
      // 11b: lload 6
      // 11d: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: fload 13
      // 124: aload 12
      // 126: fload 11
      // 128: fload 10
      // 12a: ldc2_w 3862654373320720317
      // 12d: lload 6
      // 12f: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;FFJJ)V bsm=a/xn.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: fload 15
      // 136: fload 13
      // 138: fload 14
      // 13a: fadd
      // 13b: fadd
      // 13c: fstore 15
      // 13e: ifne 0de
      // 141: return
      // try (15 -> 19): 20 a/Pl
      // try (25 -> 28): 28 a/Pl
      // try (38 -> 44): 45 a/Pl
      // try (41 -> 50): 50 a/Pl
   }

   protected abstract List<mC> z(SI var1, boolean var2);

   protected wi o(float var1) {
      long var2 = a ^ 108777260825482L;
      return i<"ù">(i<"Ô">(1097590247582244388L, var2), i<"ù">(this, 10.0F, var1, 1097904490859466329L, var2), 1098278058145562594L, var2);
   }

   protected float J(float var1) {
      long var2 = a ^ 112158305230631L;
      return i<"ù">(this, 2.0F, var1, -6083924674755908876L, var2);
   }

   protected float f(wi var1, String var2, float var3) {
      long var4 = a ^ 84996570900588L;
      return i<"ù">(this, 8.0F, var3, -2532529381013987905L, var4)
         + 32.0F * i<"ù">(this, 0.65F, var3, -2532529381013987905L, var4)
         + i<"ù">(this, 4.0F, var3, -2532529381013987905L, var4)
         + i<"ù">(var1, var2, -2532830644970164403L, var4);
   }

   protected float v(wi var1, float var2) {
      long var3 = a ^ 10971234425590L;
      return Math.max(32.0F * i<"ù">(this, 0.65F, var2, 7944597431759826725L, var3), i<"ù">(var1, 7945230396328929950L, var3))
         + i<"ù">(this, 6.0F, var2, 7944597431759826725L, var3);
   }

   protected void D(_F var1, mC var2, float var3, float var4, float var5, float var6, wi var7, float var8, float var9) {
      long var10 = a ^ 17225743892576L;
      i<"ù">(this.D, var1, new Ra(var3, var4, var5, var6), var8, var9, 3808375442053559376L, var10);
      float var12 = i<"ù">(this, 0.65F, var8, 3807484613532136883L, var10);
      float var13 = 32.0F * var12;
      float var14 = i<"ù">(this, 4.0F, var8, 3807484613532136883L, var10);
      float var15 = i<"ù">(this, 4.0F, var8, 3807484613532136883L, var10);
      float var16 = var3 + var14;
      float var17 = var4 + i<"l">(var13, var6, 3806745798443824472L, var10);
      float var18 = var16 + var13 + var15;
      float var19 = var4 + i<"l">(i<"ù">(var7, 3806991545711538184L, var10), var6, 3806745798443824472L, var10);
      i<"ù">(this, var1, i<"ù">(var2, 3807441045488048133L, var10), var16, var17, var12, var9, 3806907896736727566L, var10);
      i<"ù">(
         this,
         var1,
         var7,
         i<"ù">(var2, 3806031435156702767L, var10),
         var18,
         var19,
         i<"ù">(i<"ù">(this.b, 3806080172347838372L, var10), var9, 3807075502316564438L, var10),
         3805566082568610434L,
         var10
      );
   }

   static {
      f();
      long var0 = a ^ 126510608887301L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "4¥¢MÞ\u000e¦ë6{1e,\u0005Y\u000f";
      int var7 = "4¥¢MÞ\u000e¦ë6{1e,\u0005Y\u000f".length();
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
                     o = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u0090¢wó\u009b\u0094J¸-5¶ý\u0097\u008dß3";
                  var7 = "\u0090¢wó\u009b\u0094J¸-5¶ý\u0097\u008dß3".length();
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

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16366;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = o.get(var14);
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
      Object[] var9 = (Object[])p.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            p.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/xn", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = o.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/xn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (B[var4] != null) {
         return var4;
      }

      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 35;
         case 2 -> 58;
         case 3 -> 50;
         case 4 -> 6;
         case 5 -> 61;
         case 6 -> 4;
         case 7 -> 27;
         case 8 -> 11;
         case 9 -> 56;
         case 10 -> 30;
         case 11 -> 57;
         case 12 -> 7;
         case 13 -> 46;
         case 14 -> 31;
         case 15 -> 17;
         case 16 -> 2;
         case 17 -> 21;
         case 18 -> 33;
         case 19 -> 62;
         case 20 -> 15;
         case 21 -> 51;
         case 22 -> 19;
         case 23 -> 36;
         case 24 -> 53;
         case 25 -> 9;
         case 26 -> 13;
         case 27 -> 22;
         case 28 -> 42;
         case 29 -> 40;
         case 30 -> 8;
         case 31 -> 37;
         case 32 -> 55;
         case 33 -> 34;
         case 34 -> 44;
         case 35 -> 48;
         case 36 -> 25;
         case 37 -> 24;
         case 38 -> 14;
         case 39 -> 0;
         case 40 -> 26;
         case 41 -> 49;
         case 42 -> 16;
         case 43 -> 43;
         case 44 -> 12;
         case 45 -> 45;
         case 46 -> 52;
         case 47 -> 63;
         case 48 -> 18;
         case 49 -> 32;
         case 50 -> 47;
         case 51 -> 59;
         case 52 -> 23;
         case 53 -> 10;
         case 54 -> 41;
         case 55 -> 39;
         case 56 -> 60;
         case 57 -> 29;
         case 58 -> 1;
         case 59 -> 38;
         case 60 -> 5;
         case 61 -> 28;
         case 62 -> 20;
         default -> 3;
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

      B[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      z[0] = "\u000f1X=";
      z[1] = float.class;
      B[1] = "java/lang/Float";
      z[2] = "Z\u0013pY";
      z[3] = "b+g\u0011ZYi$v^'Az#\u007f\u0017";
      z[4] = boolean.class;
      B[4] = "java/lang/Boolean";
      z[5] = "}\u0014jp";
      z[6] = "P\u0018AS";
      z[7] = "bx3`";
      z[8] = void.class;
      B[8] = "java/lang/Void";
      z[9] = "\u001d\u000e\u0018|";
      z[10] = "Gd!V";
      z[11] = "\r8\u0011/";
      z[12] = "`c\u0004\u001c-/~k\u001eSO3yv";
      z[13] = "\u0003O[\u001d";
      z[14] = "<\u007f";
      z[15] = "T*i ";
      z[16] = "wT\u0012-";
      z[17] = "hW|R";
      z[18] = "RGZ<";
      z[19] = "z\u0001SR";
      z[20] = double.class;
      B[20] = "java/lang/Double";
      z[21] = ",c5T";
      z[22] = "]6\u0007\u0006";
      z[23] = "&\u0000@r#\u000f-\u000fQ=B\u0001&\u0004Ug";
      z[24] = "\u0015\u0002=T$\u000e\u000b\u0002A\rGP\u0011F\u007f\u0003%\u0017\u0000S#d~VKZ&\u00078\u0015\u001fXA";
      z[25] = "Qi_Fq\\Si\u001fVM\u0003j/\u001e\u001d/\u0000\ti]I-g";
      z[26] = "&@)7\u0017d8@UKt=4\u0014ka\u001ek.C<\u0007I0p\u0011m9Dsx\u0017U>I0+\u001d6x\nd)zl:Ec.\u0019*y\u0011aICh6\u0016f*\u0005+b\u0014\u0001pGde\u0013b6\u00040gt8&\u001ek=\u0017}5K>\u0007M<x\u00182d\u000b\u007f,\u001aU>I0+\u001d6x\nd)zhyNh5K8|\u000b\u007fI";
      z[27] = "ws\u007fqZ\u0005is\u0003/9Yw-={Z\u001cdxhA\u0003Pr.m!\u0000\u001ct\"\u0003x\u0004Qz.`>G\u0005xI:|\b\u0002\u007f*|?\\\u0000\u0018";
      z[28] = "!3pr. /-,u@\u0011\u001ej4b~:t<.5)\\%)5f|g')uv@e#g+k##`3)\fya/4.o?\"{6I1>fw*xa;#`V";
      z[29] = "2aK\u001b\u001a]<\u007f\u0017\u001ct^\r?\u0019\u001bJFox\b\u000e\u0016!2aK\u001b\u001a]<\u007f\u0017\u001ct";
      z[30] = "w\u001cquHyi\u001c\r\"+%%\u0017o\"HcfCmE\u0012s|\u00187&W`)M\r";
      z[31] = "\b\u0000E\f\u0014\u001d\n\u0000\u0005\u001c(X3F\u0004WJAP\u0000G\u0003H&";
      z[32] = "\u001f\\M\u00027:ZO\u0018W\r\u0015&\n\u0014\ro>ELWYmY";
      z[33] = "\u001fOiT\u001ey\u0001N2\np.sYm\f\u0001=\u0019M>V\u0014E\u001fOiT\u001ey\u0001N2\np";
      z[34] = "ES,&It\u001fK~x/[t\u0004:{NvO\u0005#zF\u001dES,&It\u001fK~x/";
      z[35] = "/QtFs\u001djB!\u0013I1\u0016\u0004 \u0012.\u0010v\u0007l\u0014\"~/\u0003!\u001a.\u001di@u\u0018I";
      z[36] = "rj=XQkljA\u001a2>#)0\u000fKm\" /h\tecn&\nNtv2AXU7bl>\u0006Qp,P";
      z[37] = "\u001c~\u0000gK\f\u0017tL2s+r.\u0003l\u0011\u0012\u0011h@8\u0013uK*\u000f?\u0014\u0016\ri[=sLO&\\:\u0010\n\fr^]";
      z[38] = "\f\u000ev='#\u0012\u000e\nsD\u007f\fP47':\u001f\u0005a\r}{RVmn;8\u0006T\n4yw\u0001Sir:#\u00034";
      z[39] = "}S\u0010l;[cSl&X\u0002o\u0007R:2TuP\u0005\\3C\u007fY\f>e\u0004`\u0005lee\u000fp\u000e\u000f#&[riUai\\u\n\u0013\"=^\u0012PQm:Yq\u0016\u001298>+T]>?]m\u0017\t<X\u0003lS\u0005 iSi\u0016\u0012\\";
      z[40] = " ]0L]\u0003>]L&>\f4Y6F\u0007\u0003$\u0019q|";
      z[41] = "y^\u000eT\n\u0018g^r\u0003iFi\u0018\u0018XRDiX\bdR\u0016hZ\u0015\u0006\u0015\u0007}\u0006r]TLt\u0003\u0011\u001b\u0017\u0018vd";
      z[42] = "=%rFE\u00176zw\f9hTrw\r[J744YY-m$.\u0002\u0003N(7{W9";
      z[43] = "0=0\u001fK2.=Lm(nb6.HK(!b,/\u0011jne+LW):gL";
      z[44] = "~6XrP&p(\u0004u>$Ah\nr\u0000=#/\u001bg\\Z";
      z[45] = "D{eV.yZ{\u0019\fM\"Q&%\u0018uxU9$fsfL}g^)bS|\u0019";
      z[46] = "d$K\u001c\u0012\u0017igC\u001a*i\u0016\u0015\u0019\nG\u00199wOMXEY";
      z[47] = "<\u0019j\u00072(\"\u0019\u0016kQtn\u0012tP22-Fv7hpbAqT.36C\u0016\u000el|1DuH/(3#";
      z[48] = "/Y<3%n4\u0000o1\u0019iE\r9qcv\u007f\u0006ft)";
      z[49] = "f\fAR\u0017\u0004h\u0012\u001dUy\tYR\u0013RG\u001f;\u0015\u0002G\u001bx";
      z[50] = "!/\u0006%\u001e\r,l\u000e#&Hz\u001e\u0005~LTr~\u00062JX\u001c";
      z[51] = "1\u0014\r\u000f\u0018\n2O\u0018Ad,\\\u001f\u001fT\\\t`\u0001\u001e\u000f\u0002g";
      z[52] = "e[yAe,{[\u0005:\u0006uw\u000f;\u0017l#mXlq?&n_?\u0012z5;\n\u0005K6#m\u000feHz%aa<L7+m\u0002z\u000fc)\nX8@d.i\u001e{\u0014fIf\u001anIhux\u001b5\u0017\u0006tt[l\r7$q\u001e{q";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = z[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(B[var4], false, xn.class.getClassLoader());
            z[var4] = var5;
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
      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = B[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            z[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  z[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(1626590463972995L, 0L);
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
      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = B[var4];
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
            z[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(1626590463972995L, 0L);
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
                  z[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(1626590463972995L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 219 && var8 != 221 && var8 != 212 && var8 != 'j') {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)z[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)z[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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

   private static CallSite i(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/xn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
