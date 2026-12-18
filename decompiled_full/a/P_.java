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

public class P_ extends PC<FN> {
   public static final P_ L;
   private static final long a = odd.AC(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private P_(short var1, int var2, char var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new ma(
            a<"q">(8642, 1698271883051846472L ^ var4),
            List.of(
               new CNr(a<"q">(12292, 1014770445402692239L ^ var4), new lR(f9.U, null, false), true),
               new CNr(a<"q">(1942, 6932329963564133662L ^ var4), new lR(f9.U, null, false), true),
               new CNr(a<"q">(31719, 2006696344901521774L ^ var4), new lR(f9.U, null, false), true),
               new CNr(a<"q">(19773, 1148702739127347120L ^ var4), new lR(f9.g, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         FN.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of();
   }

   public HQ R(FN var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.X;
            case 1:
               return var1.y;
            case 2:
               return var1.f;
            case 3:
               return var1.a;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void u(FN var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object m(FN var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 140098783680129L;
      long var10001 = var9 ^ 48170286569781L;
      int var11 = (int)((var9 ^ 48170286569781L) >>> 48);
      int var12 = (int)((var9 ^ 48170286569781L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[5];
      int var5 = 0;
      String var4 = "½A_Y\u0088fÔ¿¶\rÁ×f9Þ½ÿ\u0014\u0097Iº\u009b\fÉ\u0010ýs\u0012¥mÓ»Ô*ZK\u0095ý\u001bài ì?,\u0010Ó\u00166\u0085L«\u0001£ÐÀJ.©aè\t\u0089Û%Z¸\")´h;Ù\n";
      int var6 = "½A_Y\u0088fÔ¿¶\rÁ×f9Þ½ÿ\u0014\u0097Iº\u009b\fÉ\u0010ýs\u0012¥mÓ»Ô*ZK\u0095ý\u001bài ì?,\u0010Ó\u00166\u0085L«\u0001£ÐÀJ.©aè\t\u0089Û%Z¸\")´h;Ù\n"
         .length();
      char var3 = 24;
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
                     L = new P_((short)var11, var12, (char)var13);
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

                  var4 = "×\u0089úéVYã\u0089\u009c[ Ù¼¡\u0082àâ©¯\u001e\u000f£ÁËR\u0096¦\u001f¤¼\bC\u0010Tð\u0091\u009c\u009a\t[\"ï\u0015\u007fi\u0094ÖÁ·";
                  var6 = "×\u0089úéVYã\u0089\u009c[ Ù¼¡\u0082àâ©¯\u001e\u000f£ÁËR\u0096¦\u001f¤¼\bC\u0010Tð\u0091\u009c\u009a\t[\"ï\u0015\u007fi\u0094ÖÁ·"
                     .length();
                  var3 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9533;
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
         throw new RuntimeException("a/P_", var11);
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
         throw new RuntimeException("a/P_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
