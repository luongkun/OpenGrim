package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class Xv extends PC<cG> {
   public static final Xv w;
   private static final long a = odd.NG(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;

   private Xv(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"l">(14481, 1940890949586441263L ^ var1);
      CNr[] var10004 = new CNr[b<"d">(25042, 3990027967655625301L ^ var1)];
      var10004[0] = new CNr(a<"l">(26502, 2511451410112088885L ^ var1), new lR(f9.g, null, false), true);
      var10004[1] = new CNr(a<"l">(3814, 916735997993312855L ^ var1), new lR(f9.q, null, false), true);
      var10004[2] = new CNr(a<"l">(3680, 8504887463603462869L ^ var1), new lR(f9.K, null, false), true);
      var10004[3] = new CNr(a<"l">(5801, 3462227153730796035L ^ var1), new lR(f9.q, null, false), true);
      var10004[4] = new CNr(a<"l">(12483, 3047179836273286264L ^ var1), new lR(f9.U, null, false), true);
      var10004[5] = new CNr(a<"l">(15354, 739234634836268877L ^ var1), new lR(f9.g, null, false), true);
      var10004[b<"d">(28982, 1256255262052766395L ^ var1)] = new CNr(a<"l">(25984, 4075736953906334004L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"d">(28440, 7053855298823441566L ^ var1)] = new CNr(a<"l">(28075, 7434497435636891931L ^ var1), new lR(f9.U, null, false), true);
      var10004[b<"d">(21293, 2499718479254384804L ^ var1)] = new CNr(a<"l">(20608, 4631688777549528107L ^ var1), new lR(f9.K, null, false), true);
      var10004[b<"d">(13085, 944875605272957081L ^ var1)] = new CNr(a<"l">(20313, 1520088831104197617L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"d">(8760, 3632096255166284214L ^ var1)] = new CNr(a<"l">(27192, 4988501310393222784L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"d">(25946, 7948096880874473170L ^ var1)] = new CNr(a<"l">(14267, 288242519590066950L ^ var1), new lR(f9.U, null, false), true);
      var10004[b<"d">(15862, 813753232784793207L ^ var1)] = new CNr(a<"l">(18492, 209373703886546051L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"d">(30407, 5983947639584707915L ^ var1)] = new CNr(a<"l">(29831, 9179173505032525885L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"d">(4787, 2051402325877731635L ^ var1)] = new CNr(a<"l">(7858, 3765805517121090062L ^ var1), new lR(f9.U, null, false), true);
      var10004[b<"d">(6593, 1257622272274676302L ^ var1)] = new CNr(a<"l">(4508, 2826478894221786421L ^ var1), new lR(f9.g, null, false), true);
      var10004[b<"d">(2076, 1051302188253653911L ^ var1)] = new CNr(a<"l">(26243, 1360071956175096369L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"d">(22470, 5141754378234590275L ^ var1)] = new CNr(a<"l">(14799, 3122638636216997241L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"d">(14719, 219679419033557749L ^ var1)] = new CNr(a<"l">(15697, 4569571009395085800L ^ var1), new lR(f9.K, null, false), true);
      super(new ma(var10003, List.of(var10004), List.of(), List.of()), cG.class);
   }

   @Override
   public List<_A<?>> s() {
      return List.of();
   }

   public HQ r(cG var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.D;
            case 2:
               return var1.z;
            case 3:
               return var1.G;
            case 4:
               return var1.m;
            case 5:
               return var1.Q;
            case 6:
               return var1.N;
            case 7:
               return var1.C;
            case 8:
               return var1.H;
            case 9:
               return var1.X;
            case 10:
               return var1.b;
            case 11:
               return var1.y;
            case 12:
               return var1.O;
            case 13:
               return var1.v;
            case 14:
               return var1.q;
            case 15:
               return var1.w;
            case 16:
               return var1.x;
            case 17:
               return var1.E;
            case 18:
               return var1.U;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void p(cG var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object D(cG var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var20 = a ^ 41357439359610L;
      long var22 = var20 ^ 134226531314634L;
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[20];
      int var16 = 0;
      String var15 = "3Iâã\u0087ÜØo¯ªí\u0094Ã\u0097\u001eÄ\u0010§z{;\u0006ÐÁZãgSbÒþHÔ\u0010X\u0000N\u0086\fº\u0090AÂ_\u0006ä\u009aâ\\\u001a\u0010Z©döÙ¿õ\u0085\u000b%¶ñZà\u0017N(3\u0082\u0091y\u0010ýRK3\u0098õ/¬¹¡\fKNi\u009fÃÙÆêXs6õ|S(:O©}¼½âdD\u0010ä7£æJÎt£ce\u0004ZÉ\u0010ü\u0091 ³¯Ú\u008d\u0080¦¤\u0006ê\u0087>±C\u008dÜA{U?I<ª\u0014Ç÷\u0007\u0016\u009aÅñ#ñ\u0010zL\u0018*ç\u0010\u000e\u0002Ø\u0017\u001cc\u00adnÎö\u0010hç \u00ad\u0091\u009a\u0085X¥AK2ö\u0005|È\u0010c\u0093°Ï\u001d\u009dKè\u001ah§\u0083IØÆ\u0090\u0018\u0014Ó88Ýî.\u0017{cþ\u008c\u0090²BHì\u00ad\u001ae\u0097FyÝ\u0010¯·\u0011Sl+ú¿\u0082\u0018Ï§pÂYÔ\u00109¥\u0097)#\nÕT¨\u00014Æ¼à\u001a\u0096\u0010bé]*Ð¥¼\u009e\u008e\u0098â\u001dóE£ý\u0010\u0002\u000e\u008f±\u0001+\u00101\r7}\u0002*²\u009bç\u0018ª\u0088sô{¾Þ`\u009b\u0005\u0015\b\u001dè0TiÈ-ßÐgIt\u0010ªWás\u0091¡\"\u001a\u001d\u008a¶s\"h\u0011É\u0010¼ïÐ\u00968z8Àý9yð*#·\u0095";
      int var17 = "3Iâã\u0087ÜØo¯ªí\u0094Ã\u0097\u001eÄ\u0010§z{;\u0006ÐÁZãgSbÒþHÔ\u0010X\u0000N\u0086\fº\u0090AÂ_\u0006ä\u009aâ\\\u001a\u0010Z©döÙ¿õ\u0085\u000b%¶ñZà\u0017N(3\u0082\u0091y\u0010ýRK3\u0098õ/¬¹¡\fKNi\u009fÃÙÆêXs6õ|S(:O©}¼½âdD\u0010ä7£æJÎt£ce\u0004ZÉ\u0010ü\u0091 ³¯Ú\u008d\u0080¦¤\u0006ê\u0087>±C\u008dÜA{U?I<ª\u0014Ç÷\u0007\u0016\u009aÅñ#ñ\u0010zL\u0018*ç\u0010\u000e\u0002Ø\u0017\u001cc\u00adnÎö\u0010hç \u00ad\u0091\u009a\u0085X¥AK2ö\u0005|È\u0010c\u0093°Ï\u001d\u009dKè\u001ah§\u0083IØÆ\u0090\u0018\u0014Ó88Ýî.\u0017{cþ\u008c\u0090²BHì\u00ad\u001ae\u0097FyÝ\u0010¯·\u0011Sl+ú¿\u0082\u0018Ï§pÂYÔ\u00109¥\u0097)#\nÕT¨\u00014Æ¼à\u001a\u0096\u0010bé]*Ð¥¼\u009e\u008e\u0098â\u001dóE£ý\u0010\u0002\u000e\u008f±\u0001+\u00101\r7}\u0002*²\u009bç\u0018ª\u0088sô{¾Þ`\u009b\u0005\u0015\b\u001dè0TiÈ-ßÐgIt\u0010ªWás\u0091¡\"\u001a\u001d\u008a¶s\"h\u0011É\u0010¼ïÐ\u00968z8Àý9yð*#·\u0095"
         .length();
      char var14 = 16;
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var26 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[14];
                     int var3 = 0;
                     String var4 = "ÎÎ\u0082\u000e;\u008b\u001899¼Þ\u009fÒhÍ\u0015¡\u0089\u0097ëæ\u0093üD\tÚ&\"#?QP«ÎV\u0099\"\u0018°\u009cQùí\u0018Ï]\u0080®¼Ô¡·ºLfx\u009b\u009a¨á¸Nu7a|k\u007f² \u0010ØûyKBm¿½\u0086P;¤_\u0000¾B}\u0017ëyg\"\u0013`g";
                     int var5 = "ÎÎ\u0082\u000e;\u008b\u001899¼Þ\u009fÒhÍ\u0015¡\u0089\u0097ëæ\u0093üD\tÚ&\"#?QP«ÎV\u0099\"\u0018°\u009cQùí\u0018Ï]\u0080®¼Ô¡·ºLfx\u009b\u009a¨á¸Nu7a|k\u007f² \u0010ØûyKBm¿½\u0086P;¤_\u0000¾B}\u0017ëyg\"\u0013`g"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    w = new Xv(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u001bæ\u00ad\u001e\u0098\u0088ÂÈå\u0011Å\u009aVG§\n";
                                 var5 = "\u001bæ\u00ad\u001e\u0098\u0088ÂÈå\u0011Å\u009aVG§\n".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label54;
                  }

                  var15 = "Æ\r\u0099¹|ö¢C\u009cE\u009e6kU{ÿ\u0010Ò©b\u0085Îsòò\u0095\u0094^ì\u0007d¯r";
                  var17 = "Æ\r\u0099¹|ö¢C\u009cE\u009e6kU{ÿ\u0010Ò©b\u0085Îsòò\u0095\u0094^ì\u0007d¯r".length();
                  var14 = 16;
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23818;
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
         throw new RuntimeException("a/Xv", var11);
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
         throw new RuntimeException("a/Xv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4668;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Xv", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Xv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
