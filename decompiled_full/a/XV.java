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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class XV extends PC<P5> {
   public static final XV H;
   private static final long a = odd.HK(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[27];
   private static final String[] g = new String[27];

   private XV(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"i">(8433, 7875522626720704255L ^ var1),
            List.of(
               new CNr(a<"i">(26373, 131205963432059148L ^ var1), new lR(b<"d">(-5773425788784565285L, var1), null, false), true),
               new CNr(a<"i">(28339, 2137033861594343614L ^ var1), new lR(b<"d">(-5773365550281336355L, var1), null, false), true),
               new CNr(a<"i">(26233, 4243034148819361910L ^ var1), new lR(b<"d">(-5773425788784565285L, var1), null, false), true),
               new CNr(
                  a<"i">(699, 4039587962588759227L ^ var1),
                  new lR(b<"d">(-5771792392999340010L, var1), a<"i">(9157, 8216944706783651279L ^ var1), false),
                  false
               )
            ),
            List.of(
               new Fn(a<"i">(27027, 2354794930104627099L ^ var1), List.of()),
               new Fn(a<"i">(1099, 5794446602770154048L ^ var1), List.of(new lR(b<"d">(-5773425788784565285L, var1), null, false))),
               new Fn(a<"i">(18727, 7233380539514179371L ^ var1), List.of()),
               new Fn(a<"i">(26683, 2049183870768115258L ^ var1), List.of(new lR(b<"d">(-5773425788784565285L, var1), null, false)))
            ),
            List.of()
         ),
         P5.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 58572189188986L;
      return List.of(b<"d">(8394064449912624118L, var1));
   }

   public HQ o(P5 var1, int var2) {
      long var3 = a ^ 23240305795686L;

      try {
         switch (var2) {
            case 0:
               return var1.t;
            case 1:
               return var1.T;
            case 2:
               return var1.H;
            case 3:
               return var1.G;
            default:
               throw b<"Ü">(this, var2, 6152018226284344964L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ú">(var5, 6151923973091113586L, var3);
      }
   }

   public void d(P5 param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/XV.a J
      // 003: ldc2_w 128650364538240
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 30092290197640
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 70399267568880
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 135554917008281
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w -394255643968372525
      // 024: lload 4
      // 026: invokedynamic Ú (JJ)[La/AY; bsm=a/XV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 12
      // 02d: iload 2
      // 02e: tableswitch 198 0 3 30 68 125 163
      // 04c: aload 1
      // 04d: lload 6
      // 04f: bipush 1
      // 050: anewarray 159
      // 053: dup_x2
      // 054: dup_x2
      // 055: pop
      // 056: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 059: bipush 0
      // 05a: swap
      // 05b: aastore
      // 05c: invokevirtual a/P5.v ([Ljava/lang/Object;)V
      // 05f: aload 12
      // 061: ifnonnull 10c
      // 064: goto 072
      // 067: ldc2_w -394515350883756652
      // 06a: lload 4
      // 06c: invokedynamic Ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/XV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 1
      // 073: aload 3
      // 074: bipush 0
      // 075: ldc2_w -394204559716930288
      // 078: lload 4
      // 07a: invokedynamic Ü (Ljava/lang/Object;IJJ)Ljava/lang/CharSequence; bsm=a/XV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: lload 8
      // 081: dup2_x1
      // 082: pop2
      // 083: bipush 2
      // 084: anewarray 159
      // 087: dup_x1
      // 088: swap
      // 089: bipush 1
      // 08a: swap
      // 08b: aastore
      // 08c: dup_x2
      // 08d: dup_x2
      // 08e: pop
      // 08f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 092: bipush 0
      // 093: swap
      // 094: aastore
      // 095: invokevirtual a/P5.s ([Ljava/lang/Object;)V
      // 098: aload 12
      // 09a: ifnonnull 10c
      // 09d: goto 0ab
      // 0a0: ldc2_w -394515350883756652
      // 0a3: lload 4
      // 0a5: invokedynamic Ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/XV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 1
      // 0ac: lload 10
      // 0ae: bipush 1
      // 0af: anewarray 159
      // 0b2: dup_x2
      // 0b3: dup_x2
      // 0b4: pop
      // 0b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b8: bipush 0
      // 0b9: swap
      // 0ba: aastore
      // 0bb: invokevirtual a/P5.e ([Ljava/lang/Object;)V
      // 0be: aload 12
      // 0c0: ifnonnull 10c
      // 0c3: goto 0d1
      // 0c6: ldc2_w -394515350883756652
      // 0c9: lload 4
      // 0cb: invokedynamic Ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/XV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: aload 1
      // 0d2: aload 3
      // 0d3: bipush 0
      // 0d4: ldc2_w -394204559716930288
      // 0d7: lload 4
      // 0d9: invokedynamic Ü (Ljava/lang/Object;IJJ)Ljava/lang/CharSequence; bsm=a/XV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: invokevirtual a/P5.i (Ljava/lang/CharSequence;)V
      // 0e1: aload 12
      // 0e3: ifnonnull 10c
      // 0e6: goto 0f4
      // 0e9: ldc2_w -394515350883756652
      // 0ec: lload 4
      // 0ee: invokedynamic Ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/XV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: iload 2
      // 0f6: ldc2_w -394452145599890114
      // 0f9: lload 4
      // 0fb: invokedynamic Ü (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/XV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: ldc2_w -394515350883756652
      // 104: lload 4
      // 106: invokedynamic Ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/XV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: return
      // try (22 -> 38): 39 a/Pl
      // try (24 -> 69): 70 a/Pl
      // try (43 -> 88): 89 a/Pl
      // try (74 -> 102): 103 a/Pl
      // try (93 -> 113): 113 a/Pl
   }

   public Object N(P5 var1, int var2) {
      long var3 = a ^ 131668569140939L;
      throw b<"Ü">(this, var2, 1859705426360805399L, var3);
   }

   static {
      long var9 = a ^ 16778786454610L;
      long var11 = var9 ^ 44019821351857L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[10];
      int var5 = 0;
      String var4 = "\u0006\u0016å\u009a±,ÊD\u0016F÷¢\u008d+T4 à%Õzà\u009dL1ý\u001d,eäö\u0089AªÌd»*¦\u0004\u0012\f§/\u0001hµ\u0087h(@4Ä\u0007å²B\n]À\u000bòÚ\u0018\u008e\u0090×þ\u009b\u0095;HRÕtº\u0099¤8\tÁÌÛL,-\u0019RLF\u0010×4û`|4 û\u009b\u009fÛg_ïDå\u0010±¢\u007f[¥I\u000bú¯ý\u0013Z\u0013kHÎ\u0018\u0099x\u0001ß\u0016ö\u0002ª<9\u008e»2öÔ+øM¡\u0095\u001f\u000bO=(ÉMgÙoE¬ù\u000e:PI\u0097Að»$Ù£\u0085þ·7èµÑ¥\u0089\u0019\u0092\u0080\u0085Ý\u0016y\u0004\u000e!\u0099#\u0018ñÅ\rSÝ¢#s\u00915ôñ¾\u0005-:L\u0081È9JÙë£";
      int var6 = "\u0006\u0016å\u009a±,ÊD\u0016F÷¢\u008d+T4 à%Õzà\u009dL1ý\u001d,eäö\u0089AªÌd»*¦\u0004\u0012\f§/\u0001hµ\u0087h(@4Ä\u0007å²B\n]À\u000bòÚ\u0018\u008e\u0090×þ\u009b\u0095;HRÕtº\u0099¤8\tÁÌÛL,-\u0019RLF\u0010×4û`|4 û\u009b\u009fÛg_ïDå\u0010±¢\u007f[¥I\u000bú¯ý\u0013Z\u0013kHÎ\u0018\u0099x\u0001ß\u0016ö\u0002ª<9\u008e»2öÔ+øM¡\u0095\u001f\u000bO=(ÉMgÙoE¬ù\u000e:PI\u0097Að»$Ù£\u0085þ·7èµÑ¥\u0089\u0019\u0092\u0080\u0085Ý\u0016y\u0004\u000e!\u0099#\u0018ñÅ\rSÝ¢#s\u00915ôñ¾\u0005-:L\u0081È9JÙë£"
         .length();
      char var3 = 16;
      int var14 = -1;

      label27:
      while (true) {
         String var15 = var4.substring(++var14, var14 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var15.getBytes("ISO-8859-1"));
            String var21 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var21;
                  if ((var14 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     H = new XV(var11);
                     return;
                  }

                  var3 = var4.charAt(var14);
                  break;
               default:
                  var7[var5++] = var21;
                  if ((var14 += var3) < var6) {
                     var3 = var4.charAt(var14);
                     continue label27;
                  }

                  var4 = "\u0081©LHc\u0098\u008axXXmz\u009cXbô,«Bâ¤ô-©ò{¨\u001c\u0083¾y\u0005\u0010N«Î\u008d\u001bÊ\u000e¡ÄÅF_Û\u0092kµ";
                  var6 = "\u0081©LHc\u0098\u008axXXmz\u009cXbô,«Bâ¤ô-©ò{¨\u001c\u0083¾y\u0005\u0010N«Î\u008d\u001bÊ\u000e¡ÄÅF_Û\u0092kµ".length();
                  var3 = ' ';
                  var14 = -1;
            }

            var15 = var4.substring(++var14, var14 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10731;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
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
         throw new RuntimeException("a/XV", var11);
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
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/XV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 53;
         case 1 -> 22;
         case 2 -> 38;
         case 3 -> 13;
         case 4 -> 61;
         case 5 -> 56;
         case 6 -> 15;
         case 7 -> 23;
         case 8 -> 26;
         case 9 -> 18;
         case 10 -> 45;
         case 11 -> 36;
         case 12 -> 50;
         case 13 -> 47;
         case 14 -> 11;
         case 15 -> 33;
         case 16 -> 40;
         case 17 -> 3;
         case 18 -> 0;
         case 19 -> 9;
         case 20 -> 7;
         case 21 -> 19;
         case 22 -> 21;
         case 23 -> 32;
         case 24 -> 54;
         case 25 -> 51;
         case 26 -> 58;
         case 27 -> 37;
         case 28 -> 62;
         case 29 -> 34;
         case 30 -> 59;
         case 31 -> 10;
         case 32 -> 30;
         case 33 -> 2;
         case 34 -> 17;
         case 35 -> 39;
         case 36 -> 42;
         case 37 -> 27;
         case 38 -> 60;
         case 39 -> 48;
         case 40 -> 8;
         case 41 -> 41;
         case 42 -> 43;
         case 43 -> 6;
         case 44 -> 1;
         case 45 -> 52;
         case 46 -> 24;
         case 47 -> 14;
         case 48 -> 5;
         case 49 -> 4;
         case 50 -> 28;
         case 51 -> 29;
         case 52 -> 25;
         case 53 -> 35;
         case 54 -> 20;
         case 55 -> 57;
         case 56 -> 31;
         case 57 -> 49;
         case 58 -> 12;
         case 59 -> 55;
         case 60 -> 46;
         case 61 -> 44;
         case 62 -> 16;
         default -> 63;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      f[0] = "qcx\u0014";
      f[1] = ")4fA";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "d.\u0016Qu?o!\u0007\u001e\u0012=j*\u0018\u007f.'A)\"_.=j<%H86~;\t_5";
      f[4] = "\u001a\u0011cA";
      f[5] = "\u0006B\u001d^";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = "B3?\u0015";
      f[8] = ";I$\u0006";
      f[9] = "\u0014\u0012@\u0017Uz\u001f\u001dQX4t\u0014\u0016U\u0002";
      f[10] = "TNKH";
      f[11] = "\u0010XV)\u001c\u0014p";
      f[12] = "2*\u000f\t4\u00159%\u001eFY\u001199*\rk\f=%\u001a\r";
      f[13] = "6\t>\u0013";
      f[14] = "UV23\u001ak\u0002V`myDd\u0005`e\u001fz\u0016R`7A";
      f[15] = "\u000f;\u001eG\u0003@X;L\u0019`K>hL\u0011\u0006QL?LCX";
      f[16] = "KY%||\nM^.C%tO\\+/'J\u001f\u0005s1LMJ\u0003$(r\u001d\u0013[:C";
      f[17] = "\u00106tD\u0005 \u00161\u007f{_^\u0014h|\u0006N&Rer\u00075dHf%\u001f\u000baV0${";
      f[18] = "-\u00071.GI+\u0000:\u0011\u00107*A?)\n\u000e+_$*w\u000ew[!j\u000fHzU \u0011I\f`Sg!\u0011\f(\u0003\\";
      f[19] = ".y/nC^(~$Q= *'',\bXl*)-s\u001av)~5M\u001fh\u007f\u007fQ";
      f[20] = "y=o\u000bF(&{8\u001e4{F9!\u0004Ll;6/TO\u0011";
      f[21] = "\u001cPuCd/KP'\u001d\u00076-\u0003'\u0015a>_T'G?";
      f[22] = "Bhp\u0006|uDl:MFa\u007f<c\u0007=?\u000f:gMv";
      f[23] = "BP^\t\\c\u0010KI\t#By\u0013A\u0010^}\u0001UL\u001e_\u0006IHL\u001cG~C\u001bHH#";
      f[24] = "O\u0018O?1II\u001fD\u0000G7H^A8|\u000eI@Z;\u0001\u000e\u0015D_{yH\u0018J^\u0000?^HYL<8JLQ\"";
      f[25] = "=\u0012\u001d\u001aX-;\u0015\u0016%0S9L\u0015X\u0013+\u007fA\u001bYhieBLAVl{\u0014M%";
      f[26] = "Qt`k\u0002xWskT^\u0006V2nlO?W,uo2?\u000b(p/Jy\u0006&qT\t|\u00141r1[g\u00031\rh\\\u007f\u00005w9\u0003i\u0015M";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, XV.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(637782900768537L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(637782900768537L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(637782900768537L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 'u' && var8 != 'd' && var8 != 243) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 218) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/XV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
