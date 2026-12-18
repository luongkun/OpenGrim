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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

class Bi implements Consumer<So> {
   private final Consumer<RE> B;
   private @Nullable rq n;
   private @Nullable rq N;
   private static final long a = odd.eN(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);

   private Bi(char var1, int var2, short var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long var6 = var4 ^ 92737399741190L;
      super();
      this.B = Bi::lambda$new$0;
   }

   void W(Object[] var1) {
      this.n = (rq)var1[0];
      this.N = (rq)var1[1];
   }

   public void v(So var1) {
      long var2 = a ^ 94970966981284L;
      var1.W(a<"s">(20641, 1889971244066790174L ^ var2), this.n.T(), CB.Y);
      var1.W(a<"s">(15897, 5140188840860497316L ^ var2), this.N.T(), CB.Y);
      var1.H(this.B);
   }

   private static void lambda$new$0(long var0, RE var2) {
      var0 = a ^ var0;
      var2.N(a<"s">(19659, 3779282068612499421L ^ var0), Gu.Z.ordinal());
      var2.N(a<"s">(10139, 2996324659229469836L ^ var0), 0);
      var2.N(a<"s">(3165, 8961998478379550536L ^ var0), 0);
      var2.O(a<"s">(10197, 5296515375109680321L ^ var0), 1.0F);
      var2.N(a<"s">(5307, 9023958675205332905L ^ var0), 0);
   }

   static {
      long var0 = a ^ 87409477732511L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "ê \u0093Dwe¨ÙëjýLÞÕ\u0085dN\u0007go\u0013*ãi\u0018Ñ\u001bv\u009eÓ\u0003\u0004@ÚXL\u0084\u000f\tWû®Ê\u0006µ6pøT\u0018år\u0000Exd\u008aêC\u0013\"4ª_e â\u008dct\u0082h\u0088Ó rûc\u009aÆ\u0013c\r\u0085\nN3YÓq\u0012Ô¦$\u0001\u001d\u0089Eø>\u0088MÕ\u009b\nê\\\u0018\u001b:%\u007f¹\u000e\u0098ÑÄ¿ªq~\u009c1¡\u0018Ç£H\u0006$w¡";
      int var8 = "ê \u0093Dwe¨ÙëjýLÞÕ\u0085dN\u0007go\u0013*ãi\u0018Ñ\u001bv\u009eÓ\u0003\u0004@ÚXL\u0084\u000f\tWû®Ê\u0006µ6pøT\u0018år\u0000Exd\u008aêC\u0013\"4ª_e â\u008dct\u0082h\u0088Ó rûc\u009aÆ\u0013c\r\u0085\nN3YÓq\u0012Ô¦$\u0001\u001d\u0089Eø>\u0088MÕ\u009b\nê\\\u0018\u001b:%\u007f¹\u000e\u0098ÑÄ¿ªq~\u009c1¡\u0018Ç£H\u0006$w¡"
         .length();
      char var5 = 24;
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

                  var6 = "Õ-ÉyÖ\u0015µ¥e]#Rg\u0013ÏI\t¾g@\n\u0018ñ>\u0014\u001bü\u0091i|J\u001f \n-ÉVVå\u009ca\u009fty\fÄ\u0013U(éôúË\u008f5pæ¦f¦×ö\"\u001c=";
                  var8 = "Õ-ÉyÖ\u0015µ¥e]#Rg\u0013ÏI\t¾g@\n\u0018ñ>\u0014\u001bü\u0091i|J\u001f \n-ÉVVå\u009ca\u009fty\fÄ\u0013U(éôúË\u008f5pæ¦f¦×ö\"\u001c="
                     .length();
                  var5 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23977;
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
         throw new RuntimeException("a/Bi", var11);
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
         throw new RuntimeException("a/Bi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
