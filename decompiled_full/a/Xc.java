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

public class Xc extends PC<cf> {
   public static final Xc H;
   private static final long a = odd.HH(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private Xc(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"o">(17708, 4104917300929370219L ^ var1),
            List.of(
               new CNr(a<"o">(20608, 6859868383591796162L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"o">(11564, 8942726544993120364L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"o">(15829, 217646625836720282L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"o">(25086, 5207665760989363376L ^ var1), new lR(f9.K, null, false), true),
               new CNr(a<"o">(32211, 1291161709932945558L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"o">(21247, 4581817034863677372L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"o">(29876, 1602361019431660016L ^ var1), new lR(f9.c, a<"o">(24156, 9054766767521727249L ^ var1), false), false),
               new CNr(a<"o">(5933, 946976048923363947L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"o">(2004, 4875013703178640021L ^ var1), new lR(f9.q, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         cf.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_9.T);
   }

   public HQ E(cf var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.F;
            case 2:
               return var1.Q;
            case 3:
               return var1.H;
            case 4:
               return var1.c;
            case 5:
               return var1.O;
            case 6:
               return var1.R;
            case 7:
               return var1.w;
            case 8:
               return var1.x;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void u(cf var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object n(cf var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 25069449977645L;
      long var11 = var9 ^ 111591056907939L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[11];
      int var5 = 0;
      String var4 = "ãáÖë·\u000fÀL3\u009a\u009fL\"ÈUîâ\".õ'Ó\u001e\u0019\u0010WµúOc\u0088\u001e\u0004ü¤\u009cÀ\u0011\u000eö\u009f\u0010\u008am\u0005¿)©¹\u008e\u0000\u0007<*r\u001a<\u000e\u0010ÄÖÕº\u0081\u0010vUíE&¨\u0010ëfø\u0010`\u001d;ë[^l\u0019ØÀ\u0019bÁ®Â¿\u00108$\u0018ÃÀH±ð\u0085\u009a\u0005/E#ÊÚ\u0010S×ì\nÜ¦ÃJ\u009c\u0097?õ\u0002Ù¯® \u001d\u0012\u0099ò\u0095øOP/Áê}¼´Ñ8¾É\u0086Ô´«{\u00186rßÔAi\u008c\u0085\u0010ó,\u0006\\\u0082{\u0006\t\u001e³¦ò\u00adNóP";
      int var6 = "ãáÖë·\u000fÀL3\u009a\u009fL\"ÈUîâ\".õ'Ó\u001e\u0019\u0010WµúOc\u0088\u001e\u0004ü¤\u009cÀ\u0011\u000eö\u009f\u0010\u008am\u0005¿)©¹\u008e\u0000\u0007<*r\u001a<\u000e\u0010ÄÖÕº\u0081\u0010vUíE&¨\u0010ëfø\u0010`\u001d;ë[^l\u0019ØÀ\u0019bÁ®Â¿\u00108$\u0018ÃÀH±ð\u0085\u009a\u0005/E#ÊÚ\u0010S×ì\nÜ¦ÃJ\u009c\u0097?õ\u0002Ù¯® \u001d\u0012\u0099ò\u0095øOP/Áê}¼´Ñ8¾É\u0086Ô´«{\u00186rßÔAi\u008c\u0085\u0010ó,\u0006\\\u0082{\u0006\t\u001e³¦ò\u00adNóP"
         .length();
      char var3 = 24;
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
                     H = new Xc(var11);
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

                  var4 = "alî\u009bÇ\u0095Õ%\u0011\u008b UÌË\u0094\u000f\u0018[l\u0010a½Á}\u0010°³\u0001ìï\u0002\u0098\u0004C~Ú\u0004d8\u001aô";
                  var6 = "alî\u009bÇ\u0095Õ%\u0011\u008b UÌË\u0094\u000f\u0018[l\u0010a½Á}\u0010°³\u0001ìï\u0002\u0098\u0004C~Ú\u0004d8\u001aô".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23753;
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
         throw new RuntimeException("a/Xc", var11);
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
         throw new RuntimeException("a/Xc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
