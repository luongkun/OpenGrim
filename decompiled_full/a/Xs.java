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

public class Xs extends PC<Ld> {
   public static final Xs G;
   private static final long a = odd.JL(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private Xs(char var1, int var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new ma(
            a<"z">(14898, 4443457384570224659L ^ var4),
            List.of(
               new CNr(a<"z">(31414, 4427712930685763742L ^ var4), new lR(f9.q, null, false), true),
               new CNr(a<"z">(12797, 7513411510764276702L ^ var4), new lR(f9.B, a<"z">(16621, 1382194170913979087L ^ var4), true), true),
               new CNr(a<"z">(8544, 6285190601255983948L ^ var4), new lR(f9.U, null, false), true),
               new CNr(a<"z">(4505, 1411095939644959667L ^ var4), new lR(f9.K, null, false), true),
               new CNr(a<"z">(824, 2030300175805528349L ^ var4), new lR(f9.B, a<"z">(8575, 744526117183626068L ^ var4), true), true),
               new CNr(a<"z">(13525, 898583167273832186L ^ var4), new lR(f9.U, null, false), true),
               new CNr(a<"z">(25871, 5162460096080961327L ^ var4), new lR(f9.U, null, false), true),
               new CNr(a<"z">(4969, 4813914254706354500L ^ var4), new lR(f9.B, a<"z">(16621, 1382194170913979087L ^ var4), true), true),
               new CNr(a<"z">(21805, 3455721947096313604L ^ var4), new lR(f9.U, null, false), true),
               new CNr(a<"z">(15876, 3920036208648750122L ^ var4), new lR(f9.B, a<"z">(16621, 1382194170913979087L ^ var4), true), true)
            ),
            List.of(),
            List.of()
         ),
         Ld.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(SD.p, Sg.U);
   }

   public HQ t(Ld var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.E;
            case 1:
               return var1.O;
            case 2:
               return var1.c;
            case 3:
               return var1.e;
            case 4:
               return var1.b;
            case 5:
               return var1.W;
            case 6:
               return var1.j;
            case 7:
               return var1.u;
            case 8:
               return var1.L;
            case 9:
               return var1.G;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void w(Ld var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object k(Ld var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 100250861818595L;
      long var10001 = var9 ^ 126856545533812L;
      int var11 = (int)((var9 ^ 126856545533812L) >>> 48);
      int var12 = (int)((var9 ^ 126856545533812L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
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
      String var4 = "î/G¥Bä\u0083XôÜ!\u008b\u001eª\u0082P\u0010ìN\u0081.\u0083Î\u0007Ü\u0014>Û\u0012+^UÐ \rrè\u0000ØD¢\u008bÓ1ð\u008e`r\u0092¿&Ë j×èÏ\u0014¯0¼\u0098\u0001ÓÂ/\u0010ç\u0012\u0017×\u0002þ«\u0000×2\u008f'ók'®\u00106¶tmI\u009bÇÅ\féÁ»\róª0\u0010¨0O\u000b\"¸¢\u0018\u0000ûm¿ÛÕÓ\u0014\u0010âI\u0018\u0083ï9¸\u0012d\u009eèAd\u0093+v\u00105Äò\u009a\u0003SR/\u0088\u0010m\nÜi\u0088Ä siÖÖy£Y6j£\u009cÁ\u007f\u0087pnÙWD]\u009d¢\u001f¾[5\u00034\u0092zÖ)\u0010&\bR×\u001c\u0083÷Þ-;U$>×¢[\u0010)\u0018¶üõy\u009c\u000e\u000b°¹ò\u001cô\u008dì";
      int var6 = "î/G¥Bä\u0083XôÜ!\u008b\u001eª\u0082P\u0010ìN\u0081.\u0083Î\u0007Ü\u0014>Û\u0012+^UÐ \rrè\u0000ØD¢\u008bÓ1ð\u008e`r\u0092¿&Ë j×èÏ\u0014¯0¼\u0098\u0001ÓÂ/\u0010ç\u0012\u0017×\u0002þ«\u0000×2\u008f'ók'®\u00106¶tmI\u009bÇÅ\féÁ»\róª0\u0010¨0O\u000b\"¸¢\u0018\u0000ûm¿ÛÕÓ\u0014\u0010âI\u0018\u0083ï9¸\u0012d\u009eèAd\u0093+v\u00105Äò\u009a\u0003SR/\u0088\u0010m\nÜi\u0088Ä siÖÖy£Y6j£\u009cÁ\u007f\u0087pnÙWD]\u009d¢\u001f¾[5\u00034\u0092zÖ)\u0010&\bR×\u001c\u0083÷Þ-;U$>×¢[\u0010)\u0018¶üõy\u009c\u000e\u000b°¹ò\u001cô\u008dì"
         .length();
      char var3 = 16;
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var18 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var23 = a(var8).intern();
            switch (var18) {
               case 0:
                  var7[var5++] = var23;
                  if ((var15 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     G = new Xs((char)var11, var12, var13);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var23;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "ò$Î.Uo5ïþp\u0019\u008fØú§I\u0010Wwzú®]¬ÅÛYP,×cUE";
                  var6 = "ò$Î.Uo5ïþp\u0019\u008fØú§I\u0010Wwzú®]¬ÅÛYP,×cUE".length();
                  var3 = 16;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
            var18 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6078;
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
         throw new RuntimeException("a/Xs", var11);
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
         throw new RuntimeException("a/Xs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
