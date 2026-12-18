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

public class Xg extends PC<d0> {
   public static final Xg a;
   private static final long b = odd.AH(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);

   private Xg(long var1) {
      var1 = b ^ var1;
      super(
         new ma(
            a<"z">(8192, 1024814815201756807L ^ var1),
            List.of(
               new CNr(a<"z">(8587, 3191579038316824334L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"z">(26321, 3978469246030364757L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"z">(14799, 8600936191098003269L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"z">(28682, 6530320045684971138L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"z">(4371, 5089053683616462746L ^ var1), new lR(f9.K, null, false), true),
               new CNr(a<"z">(18232, 1837565948395053494L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"z">(3782, 1480762884018513994L ^ var1), new lR(f9.c, a<"z">(649, 2239330665325798402L ^ var1), false), false),
               new CNr(a<"z">(18211, 4151289518074257836L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"z">(25902, 1655155664503456675L ^ var1), new lR(f9.q, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         d0.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_e.T);
   }

   public HQ S(d0 var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.Q;
            case 2:
               return var1.b;
            case 3:
               return var1.F;
            case 4:
               return var1.H;
            case 5:
               return var1.O;
            case 6:
               return var1.p;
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

   public void X(d0 var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object q(d0 var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = b ^ 81398334767529L;
      long var11 = var9 ^ 23634356258624L;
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
      String var4 = "ú)\u0012QõEÊdï\n\tå¾\u0097\u0091×\u0010\u009e0\u0091\tRR§\b§àÀjÉÙ\u0094£\u0010*÷»\u007f\u0099/OF§gÓª¼\u0018Çg\u0010÷yIÁµ\u0093ÖR\u0097smô©\"\u001bñ\u0010ù*\u007f\fÂBÚh_Ô\u008a¬\u0097\u0010t\u0098\u0010ñv,\u009dQ¾é\u008b\u0002yÑ©Ü^©\r ;2 }>I\u0089g®Þ[\u009b&¨07I\u0091!×µQ9t\u00028ù?Òõ_;\u0010\u001aTZ,è3d\u0013S\u0092©ë¥\u001eèõ\u0010/ä§Ó6üÙÓ\u0095ryTG´Ðó";
      int var6 = "ú)\u0012QõEÊdï\n\tå¾\u0097\u0091×\u0010\u009e0\u0091\tRR§\b§àÀjÉÙ\u0094£\u0010*÷»\u007f\u0099/OF§gÓª¼\u0018Çg\u0010÷yIÁµ\u0093ÖR\u0097smô©\"\u001bñ\u0010ù*\u007f\fÂBÚh_Ô\u008a¬\u0097\u0010t\u0098\u0010ñv,\u009dQ¾é\u008b\u0002yÑ©Ü^©\r ;2 }>I\u0089g®Þ[\u009b&¨07I\u0091!×µQ9t\u00028ù?Òõ_;\u0010\u001aTZ,è3d\u0013S\u0092©ë¥\u001eèõ\u0010/ä§Ó6üÙÓ\u0095ryTG´Ðó"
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
                     e = new ConcurrentHashMap();
                     a = new Xg(var11);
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

                  var4 = "\u0017DÕKÖiã\u0015\u008bü¯\u0084ð\b¼| ÛÌ¥\u0093Ù=2\u009d\u0097\u0093\u0005,\u008f\u0091Í¶ÈlêÞ¤q!\b\u0005:ø\nbIr¹";
                  var6 = "\u0017DÕKÖiã\u0015\u008bü¯\u0084ð\b¼| ÛÌ¥\u0093Ù=2\u009d\u0097\u0093\u0005,\u008f\u0091Í¶ÈlêÞ¤q!\b\u0005:ø\nbIr¹".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8292;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Xg", var11);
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
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/Xg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
