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

public class ZH extends Z2<Of> {
   public static final ZH E;
   private static final long a = odd.HF(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private ZH(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"u">(32583, 4364683879541077989L ^ var1),
            List.of(
               new rr(a<"u">(1408, 7903261759873453351L ^ var1), new lR(f9.B, a<"u">(14692, 5747766783504527810L ^ var1), true), false),
               new rr(a<"u">(22990, 3382509472654446975L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"u">(28102, 3033120713841763692L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"u">(18682, 7945054597126733907L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"u">(46, 1024030503067682954L ^ var1), new lR(f9.B, a<"u">(27327, 4059933886096138771L ^ var1), true), false)
            ),
            List.of(
               new Bn(a<"u">(3665, 629026831873214206L ^ var1), null),
               new Bn(a<"u">(9569, 6842864744676961743L ^ var1), null),
               new Bn(a<"u">(28332, 6086483931725391369L ^ var1), null),
               new Bn(a<"u">(714, 4643457282070448762L ^ var1), null),
               new Bn(a<"u">(9196, 778329443969805133L ^ var1), null),
               new Bn(a<"u">(4666, 5503716913409366674L ^ var1), null),
               new Bn(a<"u">(13197, 7937689809432099622L ^ var1), null),
               new Bn(a<"u">(21408, 4265950763787934464L ^ var1), null),
               new Bn(a<"u">(31838, 207491812170265843L ^ var1), null),
               new Bn(a<"u">(5143, 8481353475607665844L ^ var1), null)
            )
         ),
         Of.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(_D.v, _Y.X);
   }

   public My n(Of var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.oB;
            case 1:
               return var1.XF;
            case 2:
               return var1.o5;
            case 3:
               return var1.O;
            case 4:
               return var1.XL;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 d(Of var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.on;
            case 1:
               return var1.q;
            case 2:
               return var1.i;
            case 3:
               return var1.V;
            case 4:
               return var1.oA;
            case 5:
               return var1.g;
            case 6:
               return var1.p;
            case 7:
               return var1.Y;
            case 8:
               return var1.H;
            case 9:
               return var1.Hw;
            default:
               throw this.i(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public Of c() {
      return new Of();
   }

   static {
      long var9 = a ^ 17740586140822L;
      long var11 = var9 ^ 102644631062862L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[18];
      int var5 = 0;
      String var4 = "à-\u007fRÁ\u009b\u000e-\u0087¯íßÙ5¯y ¸:\u0002=\u000b\u0097ºÈ\u009dcñé\u008f\u0088GÈ\u0082\u008d!3-²æÓ;\u0014Í\u0085\\1\u007f3\u0010Æ\u0098óí?_N\u000bÆö3\u0005\u0012¼\u0083\u0086 ð g6á;cåi¿Ås\u0087\u0090,i\u0001Qiõù¶\\\u001b\u0016\u009a=&ô\u0001À\u009f \u0018íáà»e\u001få³%Ap\u0091ØhÇèwn'rÌ°\u0017Õ\u0000ªEK\u0089x\u00ad\u0010¡d£ÆMÚ\u001f£5¤\u008eãTHQ\u009b\u0010ÐÜ\u0003\u0094\u0004åü)'\u001fJ`{ÿ#E\u0018<\u009d\u0095f\u0015\u007f¦}H\u001cÒ\u00034\u0004£\u0093GUq\u0018\t´Z> \u0013»9cíÓ\u0082Æ\u0015iµc]\u0086¾ ú£´tù¸ûÞ)ðlB#vN}  }ø]T¸\u008a±Ú§ì(sÖÁç§\u0017>W\u0087ê\u0083Ú5\u0012\n©IÝæ: \u008bSu\u000eã\u0004\u0004öþ\u008a;\u0095y|\u001fcÃ\u009c\u0012q\u0018\u0088Ú²½Ê4íôÐ!² &UëM\u001cK<E\u000b¯=ôÅµ\u000eo\u0092§Â;j°Cñ2ÉlÉ^â£¾\u0018ºÑi:þò!òJþ4+?\u0002ý\u0082¦\u008a9\u0011N\u0090È÷ \\\u001e\u009e\u0080·\u008eN\u0091]q?9Z.\u0018\u0011Èê×\\\u007fèòó\u0084¡Ëð4\u001d\u0095 \u0010\u0084a±\u0093û½\u009bCýO#p\u0006ãú\u0014\u0010\u001b\u0081§\\ð\u0013ò!¶Ì\u009bÌåÙ%\u008f";
      int var6 = "à-\u007fRÁ\u009b\u000e-\u0087¯íßÙ5¯y ¸:\u0002=\u000b\u0097ºÈ\u009dcñé\u008f\u0088GÈ\u0082\u008d!3-²æÓ;\u0014Í\u0085\\1\u007f3\u0010Æ\u0098óí?_N\u000bÆö3\u0005\u0012¼\u0083\u0086 ð g6á;cåi¿Ås\u0087\u0090,i\u0001Qiõù¶\\\u001b\u0016\u009a=&ô\u0001À\u009f \u0018íáà»e\u001få³%Ap\u0091ØhÇèwn'rÌ°\u0017Õ\u0000ªEK\u0089x\u00ad\u0010¡d£ÆMÚ\u001f£5¤\u008eãTHQ\u009b\u0010ÐÜ\u0003\u0094\u0004åü)'\u001fJ`{ÿ#E\u0018<\u009d\u0095f\u0015\u007f¦}H\u001cÒ\u00034\u0004£\u0093GUq\u0018\t´Z> \u0013»9cíÓ\u0082Æ\u0015iµc]\u0086¾ ú£´tù¸ûÞ)ðlB#vN}  }ø]T¸\u008a±Ú§ì(sÖÁç§\u0017>W\u0087ê\u0083Ú5\u0012\n©IÝæ: \u008bSu\u000eã\u0004\u0004öþ\u008a;\u0095y|\u001fcÃ\u009c\u0012q\u0018\u0088Ú²½Ê4íôÐ!² &UëM\u001cK<E\u000b¯=ôÅµ\u000eo\u0092§Â;j°Cñ2ÉlÉ^â£¾\u0018ºÑi:þò!òJþ4+?\u0002ý\u0082¦\u008a9\u0011N\u0090È÷ \\\u001e\u009e\u0080·\u008eN\u0091]q?9Z.\u0018\u0011Èê×\\\u007fèòó\u0084¡Ëð4\u001d\u0095 \u0010\u0084a±\u0093û½\u009bCýO#p\u0006ãú\u0014\u0010\u001b\u0081§\\ð\u0013ò!¶Ì\u009bÌåÙ%\u008f"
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
                     c = var7;
                     d = new ConcurrentHashMap();
                     E = new ZH(var11);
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

                  var4 = "±ú\u0005Úù¥\u0093LÕ[rá5÷¯\u0001¾1Ï\u0094¤Ac°\u0018 \u0096ä \u008eø¿\fß\u0091}â\u0013¥Çþà\u0016\"\u0018ÕHo\t";
                  var6 = "±ú\u0005Úù¥\u0093LÕ[rá5÷¯\u0001¾1Ï\u0094¤Ac°\u0018 \u0096ä \u008eø¿\fß\u0091}â\u0013¥Çþà\u0016\"\u0018ÕHo\t".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1401;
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
         throw new RuntimeException("a/ZH", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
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
         throw new RuntimeException("a/ZH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
