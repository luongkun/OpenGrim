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

public class Pj extends PC<gp> {
   public static final Pj k;
   private static final long a = odd.DE(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private Pj(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"e">(27935, 7258840203199615076L ^ var1),
            List.of(
               new CNr(
                  a<"e">(16131, 5746111395106013810L ^ var1),
                  new lR(b<"q">(1109705526106865629L, var1), a<"e">(31824, 7507283647568904485L ^ var1), false),
                  false
               ),
               new CNr(
                  a<"e">(16383, 4331904605559636620L ^ var1),
                  new lR(b<"q">(1109705526106865629L, var1), a<"e">(10687, 5732356315047580879L ^ var1), false),
                  false
               ),
               new CNr(
                  a<"e">(4176, 7744352535551700265L ^ var1),
                  new lR(b<"q">(1109705526106865629L, var1), a<"e">(10687, 5732356315047580879L ^ var1), false),
                  false
               ),
               new CNr(a<"e">(16362, 1804466570053272221L ^ var1), new lR(b<"q">(1108141713607368507L, var1), null, false), true)
            ),
            List.of(
               new Fn(a<"e">(2641, 2728097141051946796L ^ var1), List.of(new lR(b<"q">(1109842822005495735L, var1), null, false))),
               new Fn(a<"e">(26360, 6991026875998509962L ^ var1), List.of()),
               new Fn(a<"e">(3329, 8274947119372398715L ^ var1), List.of()),
               new Fn(a<"e">(2253, 7732377364151072185L ^ var1), List.of())
            ),
            List.of(new eg(a<"e">(26042, 3501852738314377420L ^ var1), a<"e">(5100, 5389942741446422164L ^ var1)))
         ),
         gp.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 4539652233015L;
      return List.of(b<"q">(8393690408346692448L, var1), b<"q">(8393821587538290122L, var1));
   }

   public HQ Y(gp var1, int var2) {
      long var3 = a ^ 96675676934278L;
      long var5 = var3 ^ 19793567348567L;
      long var7 = var3 ^ 103280056500352L;

      try {
         switch (var2) {
            case 0:
               return var1.T;
            case 1:
               return var1.e(new Object[]{var5});
            case 2:
               return var1.U(new Object[]{var7});
            case 3:
               return var1.J;
            default:
               throw b<"m">(this, var2, 8344443449593771139L, var3);
         }
      } catch (Pl var9) {
         throw b<"þ">(var9, 8344282797911773752L, var3);
      }
   }

   public void f(gp param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Pj.a J
      // 003: ldc2_w 124450594569939
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 3375586639870
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 25801154961977
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 110289795830215
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 126008717558745
      // 024: lxor
      // 025: lstore 12
      // 027: pop2
      // 028: ldc2_w -7090189188316326235
      // 02b: lload 4
      // 02d: invokedynamic þ (JJ)[Ljava/lang/String; bsm=a/Pj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 14
      // 034: iload 2
      // 035: tableswitch 203 0 3 31 89 127 165
      // 054: aload 1
      // 055: aload 3
      // 056: bipush 0
      // 057: ldc2_w -7090668666345597921
      // 05a: lload 4
      // 05c: invokedynamic m (Ljava/lang/Object;IJJ)I bsm=a/Pj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: lload 6
      // 063: bipush 2
      // 064: anewarray 149
      // 067: dup_x2
      // 068: dup_x2
      // 069: pop
      // 06a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06d: bipush 1
      // 06e: swap
      // 06f: aastore
      // 070: dup_x1
      // 071: swap
      // 072: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 075: bipush 0
      // 076: swap
      // 077: aastore
      // 078: invokevirtual a/gp.l ([Ljava/lang/Object;)V
      // 07b: aload 14
      // 07d: ifnonnull 118
      // 080: goto 08e
      // 083: ldc2_w -7090356603375453075
      // 086: lload 4
      // 088: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 1
      // 08f: lload 12
      // 091: bipush 1
      // 092: anewarray 149
      // 095: dup_x2
      // 096: dup_x2
      // 097: pop
      // 098: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09b: bipush 0
      // 09c: swap
      // 09d: aastore
      // 09e: invokevirtual a/gp.h ([Ljava/lang/Object;)V
      // 0a1: aload 14
      // 0a3: ifnonnull 118
      // 0a6: goto 0b4
      // 0a9: ldc2_w -7090356603375453075
      // 0ac: lload 4
      // 0ae: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 1
      // 0b5: lload 10
      // 0b7: bipush 1
      // 0b8: anewarray 149
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 0
      // 0c2: swap
      // 0c3: aastore
      // 0c4: invokevirtual a/gp.c ([Ljava/lang/Object;)V
      // 0c7: aload 14
      // 0c9: ifnonnull 118
      // 0cc: goto 0da
      // 0cf: ldc2_w -7090356603375453075
      // 0d2: lload 4
      // 0d4: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 1
      // 0db: lload 8
      // 0dd: bipush 1
      // 0de: anewarray 149
      // 0e1: dup_x2
      // 0e2: dup_x2
      // 0e3: pop
      // 0e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e7: bipush 0
      // 0e8: swap
      // 0e9: aastore
      // 0ea: invokevirtual a/gp.q ([Ljava/lang/Object;)V
      // 0ed: aload 14
      // 0ef: ifnonnull 118
      // 0f2: goto 100
      // 0f5: ldc2_w -7090356603375453075
      // 0f8: lload 4
      // 0fa: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 0
      // 101: iload 2
      // 102: ldc2_w -7090126232571015496
      // 105: lload 4
      // 107: invokedynamic m (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/Pj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: ldc2_w -7090356603375453075
      // 110: lload 4
      // 112: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: return
      // try (26 -> 53): 54 a/Pl
      // try (28 -> 72): 73 a/Pl
      // try (58 -> 91): 92 a/Pl
      // try (77 -> 110): 111 a/Pl
      // try (96 -> 121): 121 a/Pl
   }

   public Object U(gp var1, int var2) {
      long var3 = a ^ 33306061590055L;

      try {
         switch (var2) {
            case 0:
               return var1.U;
         }
      } catch (Pl var5) {
         throw b<"þ">(var5, -1338253702578402151L, var3);
      }

      throw b<"m">(this, var2, -1338406876659414367L, var3);
   }

   static {
      long var9 = a ^ 66210148615794L;
      long var11 = var9 ^ 12192276056337L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[13];
      int var5 = 0;
      String var4 = "\u009d¯d8X$=\u0004A«\u001e^\u0005ûw!P-QVêºeÌ¢\u0083ýÓ¹\n¬Ä\u0010Y¼ð¥!D«>Ë Ôé\u0013Tæt\u0010&¸ÝÀ?ò\u0002\"õ2¶gy¾\u009dÝ mW¨-[ ôç£\t;¶afÝ!Fªè\\ù\u0012¾\u001a\u001fJ)ö&\u0096Ñý 2Å\u008c0ïÿ9ôt\u0094ÅäÒóòñ2\u00919ÛJÿ?\u0011\b¢qaÈ!ø¼\u0010\u009ecÌ\u009c-÷\u0006\u0005]þ.KêÄô\t\u0010YLë\u000b\u0091°\u0011[^6eÇUÃ\u008e!\u0010¶!\u001aÁ0¡\u0018\u0003\u0003?Ir\u0083Ì+O\u0010|æ\u0016Qé\u008eÂ¢^Y¹C[?\u0011%\u0018¨8Ø\u0014\u0001Xh!¢\u0080;\u0019_ì¹¹\f\"ØßH\r\u0082È \u001b·a\u0010Q]Ü\u009bÆ\u0007dWg_\u0007p\u000e+²Õh6v\u0016\u0093Ð\u000e¿\u009d¡\u0005Ì";
      int var6 = "\u009d¯d8X$=\u0004A«\u001e^\u0005ûw!P-QVêºeÌ¢\u0083ýÓ¹\n¬Ä\u0010Y¼ð¥!D«>Ë Ôé\u0013Tæt\u0010&¸ÝÀ?ò\u0002\"õ2¶gy¾\u009dÝ mW¨-[ ôç£\t;¶afÝ!Fªè\\ù\u0012¾\u001a\u001fJ)ö&\u0096Ñý 2Å\u008c0ïÿ9ôt\u0094ÅäÒóòñ2\u00919ÛJÿ?\u0011\b¢qaÈ!ø¼\u0010\u009ecÌ\u009c-÷\u0006\u0005]þ.KêÄô\t\u0010YLë\u000b\u0091°\u0011[^6eÇUÃ\u008e!\u0010¶!\u001aÁ0¡\u0018\u0003\u0003?Ir\u0083Ì+O\u0010|æ\u0016Qé\u008eÂ¢^Y¹C[?\u0011%\u0018¨8Ø\u0014\u0001Xh!¢\u0080;\u0019_ì¹¹\f\"ØßH\r\u0082È \u001b·a\u0010Q]Ü\u009bÆ\u0007dWg_\u0007p\u000e+²Õh6v\u0016\u0093Ð\u000e¿\u009d¡\u0005Ì"
         .length();
      char var3 = ' ';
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
                     k = new Pj(var11);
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

                  var4 = "\u000evÎhÑ\u0096ê\rÚæ\u0005\"F\u0013Gî\u0093DÜS¬ÞÍã\u0010\u008fâ7¿8\u008aÄ×>\u0089Õ~\u0092j#U";
                  var6 = "\u000evÎhÑ\u0096ê\rÚæ\u0005\"F\u0013Gî\u0093DÜS¬ÞÍã\u0010\u008fâ7¿8\u008aÄ×>\u0089Õ~\u0092j#U".length();
                  var3 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29202;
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
         throw new RuntimeException("a/Pj", var11);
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
         throw new RuntimeException("a/Pj" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 56;
         case 1 -> 26;
         case 2 -> 23;
         case 3 -> 52;
         case 4 -> 62;
         case 5 -> 11;
         case 6 -> 34;
         case 7 -> 47;
         case 8 -> 48;
         case 9 -> 0;
         case 10 -> 16;
         case 11 -> 27;
         case 12 -> 21;
         case 13 -> 24;
         case 14 -> 10;
         case 15 -> 45;
         case 16 -> 6;
         case 17 -> 32;
         case 18 -> 1;
         case 19 -> 61;
         case 20 -> 46;
         case 21 -> 3;
         case 22 -> 44;
         case 23 -> 28;
         case 24 -> 57;
         case 25 -> 17;
         case 26 -> 35;
         case 27 -> 38;
         case 28 -> 37;
         case 29 -> 63;
         case 30 -> 20;
         case 31 -> 49;
         case 32 -> 51;
         case 33 -> 33;
         case 34 -> 2;
         case 35 -> 30;
         case 36 -> 13;
         case 37 -> 36;
         case 38 -> 53;
         case 39 -> 43;
         case 40 -> 12;
         case 41 -> 7;
         case 42 -> 59;
         case 43 -> 25;
         case 44 -> 50;
         case 45 -> 60;
         case 46 -> 39;
         case 47 -> 31;
         case 48 -> 5;
         case 49 -> 8;
         case 50 -> 18;
         case 51 -> 19;
         case 52 -> 41;
         case 53 -> 29;
         case 54 -> 15;
         case 55 -> 9;
         case 56 -> 14;
         case 57 -> 4;
         case 58 -> 40;
         case 59 -> 42;
         case 60 -> 22;
         case 61 -> 55;
         case 62 -> 54;
         default -> 58;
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
      f[0] = "W3}2";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "YPj0";
      f[3] = "J]ME";
      f[4] = "\u0000znpBj\u000bu\u007f?%h\u000e~`^\u0019r%}Z~\u0019h\u000eh]i\u000fc\u001aoq~\u0002";
      f[5] = "\u0003\r\\T";
      f[6] = "\u0013\"FIU%f\u0002MFDj\u001b\u001a^AM#s";
      f[7] = "Kd41";
      f[8] = "I\u001fA\u0010";
      f[9] = void.class;
      g[9] = "java/lang/Void";
      f[10] = "r1\u0002j";
      f[11] = "M,t]";
      f[12] = "N\rQ%";
      f[13] = "-?\u0003F^h&0\u0012\t?f-;\u0016S";
      f[14] = "bIo\u001e\r&>O|\u001ac\n[\u0013|C\u0004d9Bb\u0017\u0007[b\u0011t\u0003S kM5\u0012cd?@tA\u001a`7Vrx";
      f[15] = "\u000f>=<%!\r~c4\u001f\u001a3s#4x}Uqcjp";
      f[16] = "(\u0012\u0012\"\u0007ht\u0014\u0001&i\u007f\u0011LN<\u0012%jE\u0012}\u0003\u0015+\u000eN~\u0015(a\u001f\u0017%i";
      f[17] = "\u0006\fOGDiVB\u001d\u0014%\u007f9A^\u0019\u0018n_\u0011\u0010KK";
      f[18] = "\u0012iK\rn\u0017S|Frg~\u0012=R\t>\u0005\u001ba\u0013\u0018\u000eG\u0014zQBuNH;@r";
      f[19] = "s\u0012\u0014n.Hs\u0016\u0006j\u0012yC]\u0004ev\u001d*]\u0000wr";
      f[20] = "\u001f?\u001f9KRC9\f=%w&aC'^\u001f]h\u001ffO/\u001c#CeY\u0012V2\u001a>%";
      f[21] = "3ZGuiV1\u001a\u0019}S[\u000f\u0017Y}4\ni\u0015\u0019#<";
      f[22] = "-9\u0016uC&q?\u0005q-2\u0014d\u001el\u0016jn9O+\u001d[.5\n(\u001c!sdM#-";
      f[23] = "h@LB\u001e!j\u0000\u0012J$\u0004T\rRJC}2\u000f\u0012\u0014K";
      f[24] = "V\r\fe\u0014\u0004\n\u000b\u001faz$oW\u001f8\u001dF\r\u0006\u0001l\u001eyVU\u0017xJ\u0002_\tVizHS\u0018\u00123\u0017\u001a\u0002\u001b\u0017\u0003";
      f[25] = "u\u001b\u00036\u0003\u0005)\u001d\u00102m\u0016LA\u0010k\nG.\u0010\u000e?\txuC\u0018+]\u0003|\u001fY:mA'\u001d\u001f0\u0004\u00002\u0010`n\u0013\u0015=\u001dXj\f\u0000r|";
      f[26] = "Wd\u0007Uap\u000bb\u0014Q\u000fCn:[Kt=\u00153\u0007\ne\rTx[\ts0\u001ei\u0002R\u000f";
      f[27] = "\u001d*\tC`A\u0017~\u000eL\u001aT&rTO{Y\u001c4R\u001dh=";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Pj.class.getClassLoader());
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
            var12 = f(928132607055553L, 0L);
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
            var23 = f(928132607055553L, 0L);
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
            var23 = f(928132607055553L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 'y' && var8 != 'q' && var8 != 'E') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 254) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("a/Pj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
