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

public class Pm extends PC<AX> {
   public static final Pm v;
   private static final long a = odd.PB(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private Pm(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"u">(18556, 3305167239955327496L ^ var1),
            List.of(
               new CNr(a<"u">(17403, 7117014425194013067L ^ var1), new lR(f9.c, a<"u">(21269, 4084419026089128300L ^ var1), false), false),
               new CNr(a<"u">(22809, 2945800911409527662L ^ var1), new lR(f9.c, a<"u">(21269, 4084419026089128300L ^ var1), false), false),
               new CNr(a<"u">(4706, 1940945399970033688L ^ var1), new lR(f9.B, a<"u">(2750, 6818416025951791304L ^ var1), true), true),
               new CNr(a<"u">(8978, 2563339449624838497L ^ var1), new lR(f9.c, a<"u">(15667, 2823186915824852806L ^ var1), false), false),
               new CNr(a<"u">(25917, 5344568643006203724L ^ var1), new lR(f9.c, a<"u">(15722, 7037180424490016536L ^ var1), false), false),
               new CNr(a<"u">(14709, 5630123657012435726L ^ var1), new lR(f9.B, a<"u">(2750, 6818416025951791304L ^ var1), true), true),
               new CNr(a<"u">(51, 3476887959537738315L ^ var1), new lR(f9.c, a<"u">(21269, 4084419026089128300L ^ var1), false), false)
            ),
            List.of(),
            List.of()
         ),
         AX.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_1.t, Sg.U, _c.u, _g.w);
   }

   public HQ Y(AX var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.M;
            case 1:
               return var1.e;
            case 2:
               return var1.s;
            case 3:
               return var1.a;
            case 4:
               return var1.R;
            case 5:
               return var1.f;
            case 6:
               return var1.F;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void t(AX var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object l(AX var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 45920154387977L;
      long var11 = var9 ^ 68724890705362L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[12];
      int var5 = 0;
      String var4 = "ãwGÂ\u008esfÐÂï4Eçú\u0095Â\u0010ØuÒÿ7P¥Ûú¦\u008aÆÄá8\u008b \u0097îc|oïè\u000eO\u0096\r@E\u0006²Ñ\u000b\u0003\r\u0012%ÎÄ7Á¦aêé¼7o\u0010ã\rê\u001a¾6Ü¿»Ócg?'¾\u001f\u0010æäí]Nu\u008eLmQ\u0088[\u0012ÉÍ\u0018\u0018é«÷[Q\u001f\u009fUw\u0096\u0097²?fPÄ¨ë\u001e.GâÌn\u0010º\u009a,y.È©\u008b\u0007<%í)Ñ^Æ\u0010M øæN1\u000bêÂ\u000fg\u008a\u001c\u0000,l\u0010&ÿÂ\u0086uöÛ{ÓS¾º\u001b³¿\r èy\u001a'H\u0084rÅ\"\u007fäV\u0015\u0007:m\u0006÷ÊxÖ>§s ÛC\u009fC\u001c½\u008c";
      int var6 = "ãwGÂ\u008esfÐÂï4Eçú\u0095Â\u0010ØuÒÿ7P¥Ûú¦\u008aÆÄá8\u008b \u0097îc|oïè\u000eO\u0096\r@E\u0006²Ñ\u000b\u0003\r\u0012%ÎÄ7Á¦aêé¼7o\u0010ã\rê\u001a¾6Ü¿»Ócg?'¾\u001f\u0010æäí]Nu\u008eLmQ\u0088[\u0012ÉÍ\u0018\u0018é«÷[Q\u001f\u009fUw\u0096\u0097²?fPÄ¨ë\u001e.GâÌn\u0010º\u009a,y.È©\u008b\u0007<%í)Ñ^Æ\u0010M øæN1\u000bêÂ\u000fg\u008a\u001c\u0000,l\u0010&ÿÂ\u0086uöÛ{ÓS¾º\u001b³¿\r èy\u001a'H\u0084rÅ\"\u007fäV\u0015\u0007:m\u0006÷ÊxÖ>§s ÛC\u009fC\u001c½\u008c"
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
                     v = new Pm(var11);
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

                  var4 = "¢Q\u0094`\u0003(\u0000¸?;\u0017\b®küL\u0010\u008d\u0098]¡þ(¦\u0007\u0093íî)n1Ít";
                  var6 = "¢Q\u0094`\u0003(\u0000¸?;\u0017\b®küL\u0010\u008d\u0098]¡þ(¦\u0007\u0093íî)n1Ít".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31147;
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
         throw new RuntimeException("a/Pm", var11);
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
         throw new RuntimeException("a/Pm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
