package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class e5 {
   private static final long a = odd.Rs(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);

   public static void O(rq var0, w6 var1) {
      long var2 = a ^ 61078301993971L;
      long var4 = var2 ^ 3446769154053L;
      float[] var6 = var1.g0().u();
      float[] var7 = var1.gc().u();
      pX var8 = ia.N().K();
      float var9 = (float)(var8.P() * var1.Ld());
      var8.h(n_.z, var8.Z(), var7x -> {
         var4 = a ^ var4;
         long var8x = var4 ^ 21897262086356L;
         var7x.W(a<"k">(17508, 2444063411951741878L ^ var4), var0.T(), CB.Y);
         var7x.H(var7xx -> {
            var8x = a ^ var8x;
            var7xx.O(a<"k">(10186, 7090062533032138644L ^ var8x), var9);
            var7xx.S(a<"k">(4887, 479782598370845506L ^ var8x), var6[0], var6[1], var6[2], 1.0F);
            var7xx.S(a<"k">(3928, 6271624592742055687L ^ var8x), var7[0], var7[1], var7[2], 1.0F);
            var7xx.N(a<"k">(24526, 5646758960008769431L ^ var8x), var1.WE());
            var7xx.N(a<"k">(30007, 1673737203550455148L ^ var8x), var1.WD());
            var7xx.O(a<"k">(13505, 5341332019399509136L ^ var8x), var1.Lg());
            var7xx.O(a<"k">(12719, 5713188235304354303L ^ var8x), var1.L_());
            var7xx.N(a<"k">(9509, 7039286734661309817L ^ var8x), 1);
            var7xx.O(a<"k">(24598, 5875666839087583307L ^ var8x), var1.La());
            var7xx.l(a<"k">(19258, 2314008435376175970L ^ var8x), 0.5F / var0.T(), 0.5F / var0.n());
            var7xx.O(a<"k">(13775, 6094536903115589021L ^ var8x), var1.LJ());
            var7xx.O(a<"k">(1182, 3758904329338483917L ^ var8x), var1.LR());
         });
      });
   }

   static {
      long var0 = a ^ 127907768275894L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[13];
      int var7 = 0;
      String var6 = "S35\u0005tÚøÜ$\u0003aÒæø«»g\u0002 X\u0097×á¼ëÇ\f\u0091y@\t)\u0018¯\tÙ\u00980Û®\u009c\u0092Éääáçó\u0010\u009fê\u0098\u0006\u0004Ô¤ô\u0018É±íØâ7\u008bÃ\u0090²tH¶¨V\u008b-RûÖ\u0094*q§ øËyÊü¾)g\u0093¤ê²v7,¾\u0016©\u0018\u009aêj\u009dW'\u0091»Ý2\u0006u\u0083\u00180ôï\u0082\u008c_Ä\u0000yôpEaé½Iä<ÆzÞ;JÉ \u0089=Û:;À ,Ií\u0002Ò\u001eP\u0085p\u001b\u0097+°Á |kXeÜ=Þ6)\u0091 VáNb^WSLñ\u0005®£\u0012Ùæâ\blüà{'\u000féUýSüD,p|\u0010\u00adÿ©Ý¥\bÃ¯\u0092Ð½çFê¶ÿ\u0018³¹ª0ê\u0090]\u0096\u000f-°¼\u0015(SI\u0085ö\u009a\u0082»Ç@{\u0018\u0015\u0016!\u009e4\u000f\u0098è®gK\u0088\u0087þ\u001bpÙ¼ÏÔ\u0083Óêþ\u0018e\u0096_ÕBÒyQ189ó\u0096\u00182I>+\u001b\u0016 ¾5\u0082";
      int var8 = "S35\u0005tÚøÜ$\u0003aÒæø«»g\u0002 X\u0097×á¼ëÇ\f\u0091y@\t)\u0018¯\tÙ\u00980Û®\u009c\u0092Éääáçó\u0010\u009fê\u0098\u0006\u0004Ô¤ô\u0018É±íØâ7\u008bÃ\u0090²tH¶¨V\u008b-RûÖ\u0094*q§ øËyÊü¾)g\u0093¤ê²v7,¾\u0016©\u0018\u009aêj\u009dW'\u0091»Ý2\u0006u\u0083\u00180ôï\u0082\u008c_Ä\u0000yôpEaé½Iä<ÆzÞ;JÉ \u0089=Û:;À ,Ií\u0002Ò\u001eP\u0085p\u001b\u0097+°Á |kXeÜ=Þ6)\u0091 VáNb^WSLñ\u0005®£\u0012Ùæâ\blüà{'\u000féUýSüD,p|\u0010\u00adÿ©Ý¥\bÃ¯\u0092Ð½çFê¶ÿ\u0018³¹ª0ê\u0090]\u0096\u000f-°¼\u0015(SI\u0085ö\u009a\u0082»Ç@{\u0018\u0015\u0016!\u009e4\u000f\u0098è®gK\u0088\u0087þ\u001bpÙ¼ÏÔ\u0083Óêþ\u0018e\u0096_ÕBÒyQ189ó\u0096\u00182I>+\u001b\u0016 ¾5\u0082"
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
                     c = new ConcurrentHashMap();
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

                  var6 = "?¼\u001c\\5K\u001eãÞWÏ*)^Èz\u0087è,\u0093\u008fTòj ÒL\u008c$\u0087\u008cð\u0081WPsBõ\u0014&\u007f\u00ad#Ô\u0002:çp%\u008aÛñVýK\u000eñ";
                  var8 = "?¼\u001c\\5K\u001eãÞWÏ*)^Èz\u0087è,\u0093\u008fTòj ÒL\u008c$\u0087\u008cð\u0081WPsBõ\u0014&\u007f\u00ad#Ô\u0002:çp%\u008aÛñVýK\u000eñ"
                     .length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31783;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/e5", var11);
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
         throw new RuntimeException("a/e5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
