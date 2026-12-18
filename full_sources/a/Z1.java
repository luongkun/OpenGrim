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

public class Z1 extends Z2<Oj> {
   public static final Z1 B;
   private static final long a = odd.QF(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private Z1(long var1, int var3) {
      long var4 = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      super(
         new C7(
            a<"o">(3092, 1419114497624821041L ^ var4),
            List.of(
               new rr(a<"o">(12581, 4451935182927785994L ^ var4), new lR(f9.q, null, false), false),
               new rr(a<"o">(6657, 2710777767685217066L ^ var4), new lR(f9.B, a<"o">(3937, 1771925085705358920L ^ var4), true), false),
               new rr(a<"o">(2483, 2080605904220899477L ^ var4), new lR(f9.q, null, false), false),
               new rr(a<"o">(18033, 1615835274288727900L ^ var4), new lR(f9.B, a<"o">(10110, 7707224358202500700L ^ var4), true), false)
            ),
            List.of(
               new Bn(a<"o">(20802, 4187217694310600810L ^ var4), null),
               new Bn(a<"o">(3254, 2178946323422137745L ^ var4), null),
               new Bn(a<"o">(32596, 8099448349588143738L ^ var4), null),
               new Bn(a<"o">(14440, 7989722480746494284L ^ var4), null),
               new Bn(a<"o">(17691, 373238079161369656L ^ var4), null),
               new Bn(a<"o">(28376, 2759879652185419769L ^ var4), null),
               new Bn(a<"o">(17828, 8689386548756710536L ^ var4), null),
               new Bn(a<"o">(4437, 6090199770004213887L ^ var4), null),
               new Bn(a<"o">(4558, 5723637527354757358L ^ var4), null)
            )
         ),
         Oj.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(_q.K, _Y.X);
   }

   public My A(Oj var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.XF;
            case 1:
               return var1.Pp;
            case 2:
               return var1.O;
            case 3:
               return var1.XL;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 D(Oj var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.q;
            case 1:
               return var1.i;
            case 2:
               return var1.V;
            case 3:
               return var1.g;
            case 4:
               return var1.p;
            case 5:
               return var1.Y;
            case 6:
               return var1.PW;
            case 7:
               return var1.H;
            case 8:
               return var1.Hw;
            default:
               throw this.i(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public Oj h() {
      return new Oj();
   }

   static {
      long var9 = a ^ 7901530777492L;
      long var11 = (var9 ^ 16164061735866L) >>> 32;
      int var13 = (int)((var9 ^ 16164061735866L) << 32 >>> 32);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[16];
      int var5 = 0;
      String var4 = "¡\u0002ÉwFxôÍÏö\u008eØ\u0007¥\u0092}ßÁ\u00162\r\u0088÷síyý\fùC\u0001N \u0002\u0093]\u0011¦\u001bu»PF4Öå½rÓ|Tu\u0013&þ¶\f\u0007Hèý\u0083¹.\"\u0010)U\u008abCI\u000eøsüÏVð^²\u00ad ®¢\u00079\u009bHÒ®Å\u0018}Dñ\u009aü\u0004Óª§è\u0095nÇ?x7\fÔDý\u0086\u0080\u0018È\u0091T\u0094Ó:(a\u0094ÂçlÎ±u\u00948Y\u000b÷\bdß\t\u0018·ø\u001dÍjå¬U\u0092o*Á\u0092¯ü·i¼ó¼\f¹|Ó \u0088\u009eà¨ÃÏûõÕ\u009d\u0002\u0095Ô\u00903hú_.@.W\u009d&-\u008aÍ\u0019Þ\u0083\u0090ô jT\u0098k\u0099\u009b¨g¯\\?\u000b\u0012©h\u0087üÇYÖî.\u0003\u0093\u007f*¡ñø\u0018»\r \u0086ì?\\ºË\u0006¡^µ;K¼vIï5²i@kÛé0)W]\"ÕÔ\u000b]\u0010\u0004õ²p(ò\u0086s@@©n|\u0004º±\u0010\u0019ón]C\u0001a\u00841¶D\u009aiè:B 9»\u0091ÃFE\u008fº=JóðU\u001f\u0091Áðñÿ²[\\×ä\u009d\u0098\u0082Eà0òú \u000b§\u0012¹m¾øaA\u009b_æÜð'\u00858\u008b/\u0015Ä^¸ç\u000fÑ?ø\u0098\u0092Öl [;ú\u0013)\u009fî¬1\u0006\tf\u0091\u0007<¬´ïco:ïÏ@s£\u0084#Ôh:«";
      int var6 = "¡\u0002ÉwFxôÍÏö\u008eØ\u0007¥\u0092}ßÁ\u00162\r\u0088÷síyý\fùC\u0001N \u0002\u0093]\u0011¦\u001bu»PF4Öå½rÓ|Tu\u0013&þ¶\f\u0007Hèý\u0083¹.\"\u0010)U\u008abCI\u000eøsüÏVð^²\u00ad ®¢\u00079\u009bHÒ®Å\u0018}Dñ\u009aü\u0004Óª§è\u0095nÇ?x7\fÔDý\u0086\u0080\u0018È\u0091T\u0094Ó:(a\u0094ÂçlÎ±u\u00948Y\u000b÷\bdß\t\u0018·ø\u001dÍjå¬U\u0092o*Á\u0092¯ü·i¼ó¼\f¹|Ó \u0088\u009eà¨ÃÏûõÕ\u009d\u0002\u0095Ô\u00903hú_.@.W\u009d&-\u008aÍ\u0019Þ\u0083\u0090ô jT\u0098k\u0099\u009b¨g¯\\?\u000b\u0012©h\u0087üÇYÖî.\u0003\u0093\u007f*¡ñø\u0018»\r \u0086ì?\\ºË\u0006¡^µ;K¼vIï5²i@kÛé0)W]\"ÕÔ\u000b]\u0010\u0004õ²p(ò\u0086s@@©n|\u0004º±\u0010\u0019ón]C\u0001a\u00841¶D\u009aiè:B 9»\u0091ÃFE\u008fº=JóðU\u001f\u0091Áðñÿ²[\\×ä\u009d\u0098\u0082Eà0òú \u000b§\u0012¹m¾øaA\u009b_æÜð'\u00858\u008b/\u0015Ä^¸ç\u000fÑ?ø\u0098\u0092Öl [;ú\u0013)\u009fî¬1\u0006\tf\u0091\u0007<¬´ïco:ïÏ@s£\u0084#Ôh:«"
         .length();
      char var3 = ' ';
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var22 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var22;
                  if ((var15 += var3) >= var6) {
                     c = var7;
                     d = new ConcurrentHashMap();
                     B = new Z1(var11, var13);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var22;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "\u0083ö=¶e\u0011a\u0081tz\u0097Lðj\u00005\u00106U\u0011Î\u00ad3\u00033-\u0084$}ù\u0094óî";
                  var6 = "\u0083ö=¶e\u0011a\u0081tz\u0097Lðj\u00005\u00106U\u0011Î\u00ad3\u00033-\u0084$}ù\u0094óî".length();
                  var3 = 16;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19724;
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
         throw new RuntimeException("a/Z1", var11);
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
         throw new RuntimeException("a/Z1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
