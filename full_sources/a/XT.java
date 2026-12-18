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

public class XT extends PC<Qc> {
   public static final XT h;
   private static final long a = odd.FK(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[27];
   private static final String[] g = new String[27];

   private XT(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"w">(32690, 1431239477199257265L ^ var1),
            List.of(
               new CNr(a<"w">(17306, 2573229634614755998L ^ var1), new lR(b<"j">(-7218685236346450063L, var1), null, false), true),
               new CNr(a<"w">(9781, 7682109790855325495L ^ var1), new lR(b<"j">(-7218685236346450063L, var1), null, false), true),
               new CNr(
                  a<"w">(7420, 5704113865095241209L ^ var1),
                  new lR(b<"j">(-7218326291686788807L, var1), a<"w">(14258, 9187293024469218994L ^ var1), false),
                  false
               ),
               new CNr(a<"w">(17600, 4092367263625938382L ^ var1), new lR(b<"j">(-7217690029292736008L, var1), null, false), true),
               new CNr(a<"w">(11697, 2304595234925866170L ^ var1), new lR(b<"j">(-7218685236346450063L, var1), null, false), true)
            ),
            List.of(
               new Fn(a<"w">(18692, 4473215054034929669L ^ var1), List.of()),
               new Fn(a<"w">(17976, 1493830196795213631L ^ var1), List.of()),
               new Fn(a<"w">(9592, 1406186522863297648L ^ var1), List.of()),
               new Fn(a<"w">(15845, 620834056120794348L ^ var1), List.of()),
               new Fn(a<"w">(6339, 4636532989004503503L ^ var1), List.of(new lR(b<"j">(-7217690029292736008L, var1), null, false))),
               new Fn(a<"w">(9241, 6609915085575841043L ^ var1), List.of()),
               new Fn(a<"w">(14633, 509083088301357103L ^ var1), List.of(new lR(b<"j">(-7217690029292736008L, var1), null, false))),
               new Fn(a<"w">(152, 4203472742244467095L ^ var1), List.of())
            ),
            List.of(new eg(a<"w">(14682, 261454975579977815L ^ var1), a<"w">(8909, 332402303206384595L ^ var1)))
         ),
         Qc.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 112357188502549L;
      return List.of(b<"j">(8394344518732616081L, var1));
   }

   public HQ I(Qc var1, int var2) {
      long var3 = a ^ 15684523326430L;

      try {
         switch (var2) {
            case 0:
               return var1.v;
            case 1:
               return var1.t;
            case 2:
               return var1.P;
            case 3:
               return var1.k;
            case 4:
               return var1.a;
            default:
               throw b<"Ï">(this, var2, -8381017840430833964L, var3);
         }
      } catch (Pl var5) {
         throw b<"ß">(var5, -8379181267325159550L, var3);
      }
   }

   public void n(Qc param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/XT.a J
      // 003: ldc2_w 46787833457035
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 136706075866435
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 34312339687707
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 71787597200487
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 107731891630927
      // 024: lxor
      // 025: lstore 12
      // 027: dup2
      // 028: ldc2_w 18938149131509
      // 02b: lxor
      // 02c: lstore 14
      // 02e: dup2
      // 02f: ldc2_w 134157702382104
      // 032: lxor
      // 033: lstore 16
      // 035: dup2
      // 036: ldc2_w 45801173360494
      // 039: lxor
      // 03a: lstore 18
      // 03c: dup2
      // 03d: ldc2_w 72306388055412
      // 040: lxor
      // 041: lstore 20
      // 043: pop2
      // 044: ldc2_w 1865258457812979947
      // 047: lload 4
      // 049: invokedynamic ß (JJ)[La/AY; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: astore 22
      // 050: iload 2
      // 051: tableswitch 387 0 7 47 85 123 161 199 256 294 349
      // 080: aload 1
      // 081: lload 14
      // 083: bipush 1
      // 084: anewarray 195
      // 087: dup_x2
      // 088: dup_x2
      // 089: pop
      // 08a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08d: bipush 0
      // 08e: swap
      // 08f: aastore
      // 090: invokevirtual a/Qc.z ([Ljava/lang/Object;)V
      // 093: aload 22
      // 095: ifnonnull 1ec
      // 098: goto 0a6
      // 09b: ldc2_w 1865070540075066839
      // 09e: lload 4
      // 0a0: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 1
      // 0a7: lload 12
      // 0a9: bipush 1
      // 0aa: anewarray 195
      // 0ad: dup_x2
      // 0ae: dup_x2
      // 0af: pop
      // 0b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b3: bipush 0
      // 0b4: swap
      // 0b5: aastore
      // 0b6: invokevirtual a/Qc.q ([Ljava/lang/Object;)V
      // 0b9: aload 22
      // 0bb: ifnonnull 1ec
      // 0be: goto 0cc
      // 0c1: ldc2_w 1865070540075066839
      // 0c4: lload 4
      // 0c6: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 1
      // 0cd: lload 16
      // 0cf: bipush 1
      // 0d0: anewarray 195
      // 0d3: dup_x2
      // 0d4: dup_x2
      // 0d5: pop
      // 0d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d9: bipush 0
      // 0da: swap
      // 0db: aastore
      // 0dc: invokevirtual a/Qc.s ([Ljava/lang/Object;)V
      // 0df: aload 22
      // 0e1: ifnonnull 1ec
      // 0e4: goto 0f2
      // 0e7: ldc2_w 1865070540075066839
      // 0ea: lload 4
      // 0ec: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: aload 1
      // 0f3: lload 18
      // 0f5: bipush 1
      // 0f6: anewarray 195
      // 0f9: dup_x2
      // 0fa: dup_x2
      // 0fb: pop
      // 0fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ff: bipush 0
      // 100: swap
      // 101: aastore
      // 102: invokevirtual a/Qc.w ([Ljava/lang/Object;)V
      // 105: aload 22
      // 107: ifnonnull 1ec
      // 10a: goto 118
      // 10d: ldc2_w 1865070540075066839
      // 110: lload 4
      // 112: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aload 1
      // 119: aload 3
      // 11a: bipush 0
      // 11b: ldc2_w 1864509870873105645
      // 11e: lload 4
      // 120: invokedynamic Ï (Ljava/lang/Object;IJJ)Ljava/lang/CharSequence; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: lload 6
      // 127: dup2_x1
      // 128: pop2
      // 129: bipush 2
      // 12a: anewarray 195
      // 12d: dup_x1
      // 12e: swap
      // 12f: bipush 1
      // 130: swap
      // 131: aastore
      // 132: dup_x2
      // 133: dup_x2
      // 134: pop
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: bipush 0
      // 139: swap
      // 13a: aastore
      // 13b: invokevirtual a/Qc.Y ([Ljava/lang/Object;)V
      // 13e: aload 22
      // 140: ifnonnull 1ec
      // 143: goto 151
      // 146: ldc2_w 1865070540075066839
      // 149: lload 4
      // 14b: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: aload 1
      // 152: lload 20
      // 154: bipush 1
      // 155: anewarray 195
      // 158: dup_x2
      // 159: dup_x2
      // 15a: pop
      // 15b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15e: bipush 0
      // 15f: swap
      // 160: aastore
      // 161: invokevirtual a/Qc.o ([Ljava/lang/Object;)V
      // 164: aload 22
      // 166: ifnonnull 1ec
      // 169: goto 177
      // 16c: ldc2_w 1865070540075066839
      // 16f: lload 4
      // 171: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: athrow
      // 177: aload 1
      // 178: aload 3
      // 179: bipush 0
      // 17a: ldc2_w 1864509870873105645
      // 17d: lload 4
      // 17f: invokedynamic Ï (Ljava/lang/Object;IJJ)Ljava/lang/CharSequence; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: lload 8
      // 186: bipush 2
      // 187: anewarray 195
      // 18a: dup_x2
      // 18b: dup_x2
      // 18c: pop
      // 18d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 190: bipush 1
      // 191: swap
      // 192: aastore
      // 193: dup_x1
      // 194: swap
      // 195: bipush 0
      // 196: swap
      // 197: aastore
      // 198: invokevirtual a/Qc.i ([Ljava/lang/Object;)V
      // 19b: aload 22
      // 19d: ifnonnull 1ec
      // 1a0: goto 1ae
      // 1a3: ldc2_w 1865070540075066839
      // 1a6: lload 4
      // 1a8: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: athrow
      // 1ae: aload 1
      // 1af: lload 10
      // 1b1: bipush 1
      // 1b2: anewarray 195
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bb: bipush 0
      // 1bc: swap
      // 1bd: aastore
      // 1be: invokevirtual a/Qc.k ([Ljava/lang/Object;)V
      // 1c1: aload 22
      // 1c3: ifnonnull 1ec
      // 1c6: goto 1d4
      // 1c9: ldc2_w 1865070540075066839
      // 1cc: lload 4
      // 1ce: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: athrow
      // 1d4: aload 0
      // 1d5: iload 2
      // 1d6: ldc2_w 1865536637074157165
      // 1d9: lload 4
      // 1db: invokedynamic Ï (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: ldc2_w 1865070540075066839
      // 1e4: lload 4
      // 1e6: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: athrow
      // 1ec: return
      // try (42 -> 58): 59 a/Pl
      // try (44 -> 77): 78 a/Pl
      // try (63 -> 96): 97 a/Pl
      // try (82 -> 115): 116 a/Pl
      // try (101 -> 146): 147 a/Pl
      // try (120 -> 165): 166 a/Pl
      // try (151 -> 194): 195 a/Pl
      // try (170 -> 213): 214 a/Pl
      // try (199 -> 224): 224 a/Pl
   }

   public Object F(Qc var1, int var2) {
      long var3 = a ^ 82485196524726L;

      try {
         switch (var2) {
            case 0:
               return var1.B;
         }
      } catch (Pl var5) {
         throw b<"ß">(var5, -225340170782670614L, var3);
      }

      throw b<"Ï">(this, var2, -225556707428674978L, var3);
   }

   static {
      long var9 = a ^ 110440397051752L;
      long var11 = var9 ^ 101684900269246L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[17];
      int var5 = 0;
      String var4 = "¡¤\u0012Áô\u000f\u0096Y\u0086x8¿ü¼¯\u0019 \u0098ÏwÚØNw\u0097\u0018Õå\u0019\u008b¸\u008aLàeï\u0084:\u008b2p¯vë\u0081ÿ¬\u0096\f\u0010#\ryW¡ð5Þ>x\u0005Îß\u0094Ì\u0087\u0010\u0004\u000b\u0083R\u001c#\u0091¿\u0082oE\u0016\f±\u008bÈ\u0018»>D\u008c\u0000}HÏè\u0002\u000e\u000fæo,±ì6Î¯G \u008aÿ\u0010ã¸ty\fÇ\u009482\")¶\u001c.\u0018\u008e \u0018¬\u0010Üç²¢\u00061=\u009bqN!Èßhý}ó\u0082\u0089w\u0089Z\u0018Í\u009düXâÓ\u0010Ü\u0094jÄ\u0094*¶&÷ËÔF\u0081µP\u0010 :\u001a9\u00ad\"fïðÕW\u0082ÝF\u0018A\u0098\u0015è\u008eVu<á½Æ\\¹<»Öc`\u0010ÿ\u001fµ\u001eoíZ\u001cÀ&U¼b1N\u0006\u0010\u008côëx±÷7ÅôÐøÂTÆ\u0095·\u0010¥`ZqxÜt\u0014\u0006È)4o¡\u0090<\u0010BMñf Ó¿zb\u0087¿ó\u0081.\u0003n \nçìW ¥\u0092¤\u0010dÖJäwD4Gò^ì\u0019ª0X\u009c\u0019Àà)\u008d¥V ¹¥·\u000bC(]néYd\u0003å\u0004F'ñªÌý×vnê'K%k¯Ä\u009b4";
      int var6 = "¡¤\u0012Áô\u000f\u0096Y\u0086x8¿ü¼¯\u0019 \u0098ÏwÚØNw\u0097\u0018Õå\u0019\u008b¸\u008aLàeï\u0084:\u008b2p¯vë\u0081ÿ¬\u0096\f\u0010#\ryW¡ð5Þ>x\u0005Îß\u0094Ì\u0087\u0010\u0004\u000b\u0083R\u001c#\u0091¿\u0082oE\u0016\f±\u008bÈ\u0018»>D\u008c\u0000}HÏè\u0002\u000e\u000fæo,±ì6Î¯G \u008aÿ\u0010ã¸ty\fÇ\u009482\")¶\u001c.\u0018\u008e \u0018¬\u0010Üç²¢\u00061=\u009bqN!Èßhý}ó\u0082\u0089w\u0089Z\u0018Í\u009düXâÓ\u0010Ü\u0094jÄ\u0094*¶&÷ËÔF\u0081µP\u0010 :\u001a9\u00ad\"fïðÕW\u0082ÝF\u0018A\u0098\u0015è\u008eVu<á½Æ\\¹<»Öc`\u0010ÿ\u001fµ\u001eoíZ\u001cÀ&U¼b1N\u0006\u0010\u008côëx±÷7ÅôÐøÂTÆ\u0095·\u0010¥`ZqxÜt\u0014\u0006È)4o¡\u0090<\u0010BMñf Ó¿zb\u0087¿ó\u0081.\u0003n \nçìW ¥\u0092¤\u0010dÖJäwD4Gò^ì\u0019ª0X\u009c\u0019Àà)\u008d¥V ¹¥·\u000bC(]néYd\u0003å\u0004F'ñªÌý×vnê'K%k¯Ä\u009b4"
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
                     h = new XT(var11);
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

                  var4 = "C\u0016ÃE\u0019\u00872÷\u0003hàs®\u000búl u´ç\u008bn/è«öûû¨ô\u009c\u0088Ä\u008d:\u0084Â/fóÂí|ök\u0081\u001ch¥";
                  var6 = "C\u0016ÃE\u0019\u00872÷\u0003hàs®\u000búl u´ç\u008bn/è«öûû¨ô\u009c\u0088Ä\u008d:\u0084Â/fóÂí|ök\u0081\u001ch¥".length();
                  var3 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23256;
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
         throw new RuntimeException("a/XT", var11);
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
         throw new RuntimeException("a/XT" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 36;
         case 1 -> 31;
         case 2 -> 45;
         case 3 -> 60;
         case 4 -> 29;
         case 5 -> 32;
         case 6 -> 37;
         case 7 -> 20;
         case 8 -> 6;
         case 9 -> 63;
         case 10 -> 62;
         case 11 -> 10;
         case 12 -> 48;
         case 13 -> 25;
         case 14 -> 13;
         case 15 -> 55;
         case 16 -> 19;
         case 17 -> 21;
         case 18 -> 35;
         case 19 -> 38;
         case 20 -> 17;
         case 21 -> 43;
         case 22 -> 34;
         case 23 -> 28;
         case 24 -> 12;
         case 25 -> 11;
         case 26 -> 24;
         case 27 -> 0;
         case 28 -> 47;
         case 29 -> 51;
         case 30 -> 27;
         case 31 -> 53;
         case 32 -> 59;
         case 33 -> 16;
         case 34 -> 50;
         case 35 -> 5;
         case 36 -> 2;
         case 37 -> 41;
         case 38 -> 15;
         case 39 -> 3;
         case 40 -> 4;
         case 41 -> 42;
         case 42 -> 23;
         case 43 -> 61;
         case 44 -> 46;
         case 45 -> 8;
         case 46 -> 33;
         case 47 -> 57;
         case 48 -> 40;
         case 49 -> 54;
         case 50 -> 26;
         case 51 -> 49;
         case 52 -> 52;
         case 53 -> 39;
         case 54 -> 30;
         case 55 -> 18;
         case 56 -> 56;
         case 57 -> 9;
         case 58 -> 22;
         case 59 -> 7;
         case 60 -> 1;
         case 61 -> 14;
         case 62 -> 44;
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
      f[0] = "=\u0014I)";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "/Ya]~t$Vp\u0012\u0019v!]os%l\n^US%v!KRD3}5L~S>";
      f[3] = "ig4=";
      f[4] = "u(:d";
      f[5] = "\\\u001a\u0019\u0004dd<";
      f[6] = "&\u0011sr";
      f[7] = "\u0017l;&,!\u001cc*iA%\u001c\u007f\u001e\"s8\u0018c.\"";
      f[8] = "l(^\t";
      f[9] = "\u000b}\u001b ";
      f[10] = void.class;
      g[10] = "java/lang/Void";
      f[11] = "[?`)";
      f[12] = "\u0015C4-";
      f[13] = "b\u0016,XJ^i\u0019=\u0017+Pb\u00129M";
      f[14] = "M\u000b ~[m\u001b\r|/\"QrJ2*\u001au\u0013\u001c4vK";
      f[15] = "Hn}%x}_s|\u001erE^{a#w;Drn\u001e!=Bahny \u0018=\u0011";
      f[16] = "@6h&nt\u001604w\u0017l\u007fwzr/l\u001e!|.~";
      f[17] = "{\u0003FS\u000b,l\u001eGh\u0002\u0014,\u000bL\f\u0007)dPHWk.r\tN\u0004Vf)\r\u0015h";
      f[18] = "?^?\u001fn_(C>$OgoT?Ab[mQ=T\u000e\u001c+BnKp\u0006\"MS\u001ar[hK/\u001da\u0018<2";
      f[19] = ".\u000bt\u0010atr\u0000<\u0007\u0019n\u0015_>\u001dz~r\u0019u\u0017e\u0004";
      f[20] = "\u001byB\u007fa\u0005\fdCDg=KsB!m\u0001Iv@4\u0001F\u000fe\u0013+\u007f\\\u0006j.xjF\u0014i@ >T\u000b\u0015\u0011\u007f8X\u001am\u00178j\u0002v";
      f[21] = "ugvS8\n#a*\u0002A\u0000J&d\u0007y\u0012+pb[(";
      f[22] = "sZjbJzdGkYrBeOvdE<\u007fFyY\u0013:yU\u007f)K'#\t\u0006";
      f[23] = "aI.I]avT/rsYw\\2OR'mU=r\u0004!kF;\u0002\\<1\u001aB";
      f[24] = "\u0010Ta\u0015~D\u0007I`.P|@^aKr@B[c^\u001e\u0007\u0004H0A`\u001d\rG\r\u001fw@\u0003\u0006cN{\u001eM8";
      f[25] = "z\b;;\f\u000f\"\\)$p%F\u00189)M\u000e8\u00020&p\\z\n!'\fZ Z&Y";
      f[26] = "'fS\u007f;\f+t\u0004'K\r\u00174])q\u0019r8O~)";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, XT.class.getClassLoader());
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
            var12 = f(942632034812756L, 0L);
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
            var23 = f(942632034812756L, 0L);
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
            var23 = f(942632034812756L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 201 && var8 != 244 && var8 != 'j' && var8 != 'u') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 207) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 223) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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
         throw new RuntimeException("a/XT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
