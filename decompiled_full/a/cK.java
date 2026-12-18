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
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class cK implements Consumer<So> {
   private final Consumer<RE> c;
   private final float[] o;
   private float I;
   private float j;
   private float W;
   private float v;
   private float T;
   private float f;
   private float z;
   private float m;
   private int t;
   private boolean p;
   private static final long a = odd.qq(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] g = new Object[13];
   private static final String[] h = new String[13];

   private cK(long var1) {
      var1 = a ^ var1;
      long var3 = var1 ^ 93244483782191L;
      super();
      this.c = this::B;
      this.o = new float[4];
   }

   cK K(Object[] var1) {
      long var5 = (Long)var1[2];
      double var9 = (Double)var1[4];
      l3 var3 = (l3)var1[0];
      double var7 = (Double)var1[3];
      od var2 = (od)var1[1];
      double var11 = (Double)var1[5];
      Vz var4 = (Vz)var1[6];
      var5 = a ^ var5;
      double var14 = var3.k(new Object[0]) * 0.5;
      double var16 = var3.X(new Object[0]) * 0.5;
      double var18 = Math.clamp(var3.P(new Object[0]), 0.0, Math.min(var14, var16));
      double var20 = var14 + var11;
      b<"Û">(8568440925807713313L, var5);
      double var22 = var16 + var11;
      double var24 = Math.clamp(var18 + var11, 0.0, Math.min(var20, var22));
      this.I = (float)(var20 / var9);
      this.j = (float)(var22 / var9);
      this.W = (float)(var24 / var9);
      this.v = (float)(var14 / var9);
      this.T = (float)(var16 / var9);
      this.f = (float)(var18 / var9);
      this.z = (float)(var4.KU().v5() / var9);
      this.m = (float)(var4.KU().vD() / var9);
      this.o[0] = (float)var2.iR();
      this.o[1] = (float)var2.iT();
      this.o[2] = (float)var2.ii();
      this.o[3] = (float)var7;
      this.t = var3.c(new Object[0]).f();

      try {
         this.p = var4.RJ();
         if (b<"Û">(8568221920078540514L, var5)) {
            b<"Û">(new String[1], 8568529212808815999L, var5);
         }

         return this;
      } catch (Pl var26) {
         throw b<"Û">(var26, 8568631590745762176L, var5);
      }
   }

   public void n(So var1) {
      var1.H(this.c);
   }

   private void B(long param1, RE param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/cK.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: aload 3
      // 007: sipush 10086
      // 00a: ldc2_w 3756739501416861345
      // 00d: lload 1
      // 00e: lxor
      // 00f: invokedynamic r (IJ)Ljava/lang/String; bsm=a/cK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: aload 0
      // 015: getfield a/cK.I F
      // 018: aload 0
      // 019: getfield a/cK.j F
      // 01c: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 01f: pop
      // 020: ldc2_w 2535078639728282086
      // 023: lload 1
      // 024: invokedynamic Û (JJ)[Ljava/lang/String; bsm=a/cK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 3
      // 02a: sipush 22588
      // 02d: ldc2_w 8030235883268420088
      // 030: lload 1
      // 031: lxor
      // 032: invokedynamic r (IJ)Ljava/lang/String; bsm=a/cK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: aload 0
      // 038: getfield a/cK.W F
      // 03b: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 03e: pop
      // 03f: aload 3
      // 040: sipush 31928
      // 043: ldc2_w 8042219238556308859
      // 046: lload 1
      // 047: lxor
      // 048: invokedynamic r (IJ)Ljava/lang/String; bsm=a/cK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: aload 0
      // 04e: getfield a/cK.v F
      // 051: aload 0
      // 052: getfield a/cK.T F
      // 055: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 058: pop
      // 059: aload 3
      // 05a: sipush 14672
      // 05d: ldc2_w 1055859807279108240
      // 060: lload 1
      // 061: lxor
      // 062: invokedynamic r (IJ)Ljava/lang/String; bsm=a/cK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: aload 0
      // 068: getfield a/cK.f F
      // 06b: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 06e: pop
      // 06f: aload 3
      // 070: sipush 7903
      // 073: ldc2_w 1766476542623741717
      // 076: lload 1
      // 077: lxor
      // 078: invokedynamic r (IJ)Ljava/lang/String; bsm=a/cK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: aload 0
      // 07e: getfield a/cK.z F
      // 081: aload 0
      // 082: getfield a/cK.m F
      // 085: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 088: pop
      // 089: astore 4
      // 08b: aload 3
      // 08c: sipush 2612
      // 08f: ldc2_w 2141103664862028786
      // 092: lload 1
      // 093: lxor
      // 094: invokedynamic r (IJ)Ljava/lang/String; bsm=a/cK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: aload 0
      // 09a: getfield a/cK.o [F
      // 09d: invokevirtual a/RE.q (Ljava/lang/String;[F)La/RE;
      // 0a0: pop
      // 0a1: aload 3
      // 0a2: sipush 6501
      // 0a5: ldc2_w 3136835242412077216
      // 0a8: lload 1
      // 0a9: lxor
      // 0aa: invokedynamic r (IJ)Ljava/lang/String; bsm=a/cK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: invokestatic a/fo.d ()[F
      // 0b2: invokevirtual a/RE.q (Ljava/lang/String;[F)La/RE;
      // 0b5: pop
      // 0b6: aload 3
      // 0b7: sipush 18320
      // 0ba: ldc2_w 2234092018297056850
      // 0bd: lload 1
      // 0be: lxor
      // 0bf: invokedynamic r (IJ)Ljava/lang/String; bsm=a/cK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: aload 0
      // 0c5: getfield a/cK.t I
      // 0c8: aload 4
      // 0ca: ifnonnull 101
      // 0cd: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 0d0: pop
      // 0d1: aload 3
      // 0d2: sipush 4971
      // 0d5: ldc2_w 471388291151887018
      // 0d8: lload 1
      // 0d9: lxor
      // 0da: invokedynamic r (IJ)Ljava/lang/String; bsm=a/cK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: aload 0
      // 0e0: getfield a/cK.p Z
      // 0e3: ifeq 104
      // 0e6: goto 0f3
      // 0e9: ldc2_w 2535168150400941127
      // 0ec: lload 1
      // 0ed: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/cK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: bipush 1
      // 0f4: goto 101
      // 0f7: ldc2_w 2535168150400941127
      // 0fa: lload 1
      // 0fb: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/cK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: goto 105
      // 104: bipush 0
      // 105: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 108: pop
      // 109: return
      // try (64 -> 104): 105 a/Pl
      // try (93 -> 110): 111 a/Pl
   }

   static {
      a();
      long var0 = a ^ 113075035399229L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[9];
      int var7 = 0;
      String var6 = ">ã\u0015\u0094EîNHIÍF7ÃKÙTïrÓ×ø\u007fù\u009aIU\u0093~xA\u009c/8gs\u0087/÷\u0082¥½?;ªëÜåo%»\u0003y\u009eþâ\u000f\u0088\bÃ}Þ¬Ì»\u009fbgÛÂø¬.ã\u008b\u0017\u0011<~\böé\u0003Î\u009b53h®\u00890Û¶d\u0094iòº\u008fÍ\u0003øÍÒ\u0017Mé\u0092 ¬ÚPó5 1\u0093:X+U\u008f\u0002$\u001c\u007f\u0004È\u0081L±\u0000È%o\u0011\b.Î(êu# ú:üD\u0018\u001bÆr\u0099\u001b\u0089M`>«ïx¡\u000eY\u0012ð\u0099óiBG\u001dYýçN\u0019Ý\u008bÃ làð]]\u001emÀ?\u0084²f¡Å´\u0010\u0091è\u001f\u001dù¥ã|Àö33ZÏÜª(³\f\u0003¡f\u0090\b@\\¦\u000bÍÙz\u0095\u0088\u0006Né\u008aEK°\u009a\u00ad\u0001ÿ!ÛÊín¬nê5RÌÅ\\(\u0015<Dú{Rèy±·Ü$IpKè©ýß«92KW)&Z\u0005\u008e\u009c\u0012`/ócÁ%rÜD";
      int var8 = ">ã\u0015\u0094EîNHIÍF7ÃKÙTïrÓ×ø\u007fù\u009aIU\u0093~xA\u009c/8gs\u0087/÷\u0082¥½?;ªëÜåo%»\u0003y\u009eþâ\u000f\u0088\bÃ}Þ¬Ì»\u009fbgÛÂø¬.ã\u008b\u0017\u0011<~\böé\u0003Î\u009b53h®\u00890Û¶d\u0094iòº\u008fÍ\u0003øÍÒ\u0017Mé\u0092 ¬ÚPó5 1\u0093:X+U\u008f\u0002$\u001c\u007f\u0004È\u0081L±\u0000È%o\u0011\b.Î(êu# ú:üD\u0018\u001bÆr\u0099\u001b\u0089M`>«ïx¡\u000eY\u0012ð\u0099óiBG\u001dYýçN\u0019Ý\u008bÃ làð]]\u001emÀ?\u0084²f¡Å´\u0010\u0091è\u001f\u001dù¥ã|Àö33ZÏÜª(³\f\u0003¡f\u0090\b@\\¦\u000bÍÙz\u0095\u0088\u0006Né\u008aEK°\u009a\u00ad\u0001ÿ!ÛÊín¬nê5RÌÅ\\(\u0015<Dú{Rèy±·Ü$IpKè©ýß«92KW)&Z\u0005\u008e\u009c\u0012`/ócÁ%rÜD"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     d = new ConcurrentHashMap();
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "5ã\u001aÚÚDIc\u009a¦\u0004\u000b\u0094¡\u008a56úÅ-â\u00adjHL+\u0091\u008b~øÕ¸0\u008cÆmq>\u001cUØ:\u0007/4^\u0080`\u001eÝ\u0003Ùå\u008dt)bû,`¥[F\f\rï\u008eï\u0002K.\u001aúg°)\n+{f\u0093";
                  var8 = "5ã\u001aÚÚDIc\u009a¦\u0004\u000b\u0094¡\u008a56úÅ-â\u00adjHL+\u0091\u008b~øÕ¸0\u008cÆmq>\u001cUØ:\u0007/4^\u0080`\u001eÝ\u0003Ùå\u008dt)bû,`¥[F\f\rï\u008eï\u0002K.\u001aúg°)\n+{f\u0093"
                     .length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19182;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/cK", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/cK" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 25;
         case 1 -> 53;
         case 2 -> 14;
         case 3 -> 55;
         case 4 -> 24;
         case 5 -> 30;
         case 6 -> 59;
         case 7 -> 56;
         case 8 -> 20;
         case 9 -> 34;
         case 10 -> 33;
         case 11 -> 51;
         case 12 -> 15;
         case 13 -> 52;
         case 14 -> 0;
         case 15 -> 17;
         case 16 -> 40;
         case 17 -> 23;
         case 18 -> 46;
         case 19 -> 37;
         case 20 -> 3;
         case 21 -> 58;
         case 22 -> 36;
         case 23 -> 4;
         case 24 -> 26;
         case 25 -> 29;
         case 26 -> 32;
         case 27 -> 28;
         case 28 -> 27;
         case 29 -> 1;
         case 30 -> 47;
         case 31 -> 31;
         case 32 -> 21;
         case 33 -> 57;
         case 34 -> 54;
         case 35 -> 50;
         case 36 -> 49;
         case 37 -> 11;
         case 38 -> 35;
         case 39 -> 12;
         case 40 -> 62;
         case 41 -> 38;
         case 42 -> 9;
         case 43 -> 6;
         case 44 -> 18;
         case 45 -> 60;
         case 46 -> 13;
         case 47 -> 39;
         case 48 -> 16;
         case 49 -> 48;
         case 50 -> 2;
         case 51 -> 7;
         case 52 -> 10;
         case 53 -> 5;
         case 54 -> 43;
         case 55 -> 41;
         case 56 -> 61;
         case 57 -> 63;
         case 58 -> 8;
         case 59 -> 45;
         case 60 -> 44;
         case 61 -> 19;
         case 62 -> 22;
         default -> 42;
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
      g[0] = "\u0003[6\u0014";
      g[1] = "ZBC\f\u0013^/bH\u0003\u0002\u0011Rz[\u0004\u000bX:";
      g[2] = "\t?*T";
      g[3] = "O\u0015\u0000)";
      g[4] = "\u000b71SD=~\u0017:\\Ur\u0003\u000f)[\\;k";
      g[5] = void.class;
      h[5] = "java/lang/Void";
      g[6] = "\u0018h%\u001f";
      g[7] = boolean.class;
      h[7] = "java/lang/Boolean";
      g[8] = "O\u0019$3\u0010\bD\u00165|q\u0006O\u001d1&";
      g[9] = "Wrr*Q\u001f\bs:AS&U-?{OCUt1(1";
      g[10] = "\u001b-y: +\\sjg\u001f%!.y</wQf-\"~L\u001b{si$<S/m8\u001f";
      g[11] = "R&\"v\u0016Z\r'j\u001d&cPyo'\b\u0006P atvX\u0013-3,\u001c\u0007\u0004:`\u001d";
      g[12] = "jNy\fb\u001eoE,O\u0007\u0000V\u0014-\t7\\hE,V;`";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, cK.class.getClassLoader());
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
            var12 = b(570452470790553L, 0L);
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
            var23 = b(570452470790553L, 0L);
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
            var23 = b(570452470790553L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 213 && var8 != 205 && var8 != 251) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 207) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 219) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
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
         throw new RuntimeException("a/cK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
