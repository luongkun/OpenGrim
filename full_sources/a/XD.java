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

public class XD extends PC<dE> {
   public static final XD Q;
   private static final long a = odd.hH(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private XD(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"w">(26553, 2274533422137000125L ^ var1),
            List.of(
               new CNr(a<"w">(6571, 6131260604433415842L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"w">(2659, 6477239797909597540L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"w">(2283, 1836785754804301795L ^ var1), new lR(f9.K, null, false), true),
               new CNr(a<"w">(16118, 4404069745071921657L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"w">(10494, 6150110108923301876L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"w">(1826, 3663329488483557420L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"w">(950, 8794991091822273715L ^ var1), new lR(f9.c, a<"w">(21563, 2688894060644135728L ^ var1), false), false),
               new CNr(a<"w">(28953, 5073887132399490580L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"w">(18176, 9222181010685059084L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"w">(9571, 8286172662602695269L ^ var1), new lR(f9.q, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         dE.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_5.m);
   }

   public HQ z(dE var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.Q;
            case 2:
               return var1.H;
            case 3:
               return var1.X;
            case 4:
               return var1.O;
            case 5:
               return var1.K;
            case 6:
               return var1.A;
            case 7:
               return var1.w;
            case 8:
               return var1.x;
            case 9:
               return var1.u;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void k(dE var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object s(dE var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 89040635605823L;
      long var11 = var9 ^ 98455035556901L;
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
      String var4 = "ß\u009c\u0003lvn*ö1ÔÂUôÍ$«\u0010S@ðY¹U5Úñ \u000e\u009fQíÆ\n\u0010\u009aõË.w+þb\u0096t\u008c\u0007\u0098ï\u0013j\u0010øÞTä\u0086TYQ±Se¼\u000bN¼×\u0010rR´CòÊ\u0000÷³ïa\u0090\u009b®OZ\u00106KVXºUCÈÖ\u008dª\u0010_\u0007;\u0097\u0018~$+;o??\u008bò×ý|'9Â\u0011\u0088Yù\u0013Ìeßq\u0010¾T\u0080\u008f\u0095ïo´á´Ãè\u009d÷?\f\u0010(Î\u001f¬\u0098(ô~\u0084\u0000óß¶\u00ad5\u0012 d:¿o\u0087@¼y|±Ü\u0085Õ©Öu\u0092\u009cì\u0097\u008f¼pwô\u0095ò¡áWN\u0088";
      int var6 = "ß\u009c\u0003lvn*ö1ÔÂUôÍ$«\u0010S@ðY¹U5Úñ \u000e\u009fQíÆ\n\u0010\u009aõË.w+þb\u0096t\u008c\u0007\u0098ï\u0013j\u0010øÞTä\u0086TYQ±Se¼\u000bN¼×\u0010rR´CòÊ\u0000÷³ïa\u0090\u009b®OZ\u00106KVXºUCÈÖ\u008dª\u0010_\u0007;\u0097\u0018~$+;o??\u008bò×ý|'9Â\u0011\u0088Yù\u0013Ìeßq\u0010¾T\u0080\u008f\u0095ïo´á´Ãè\u009d÷?\f\u0010(Î\u001f¬\u0098(ô~\u0084\u0000óß¶\u00ad5\u0012 d:¿o\u0087@¼y|±Ü\u0085Õ©Öu\u0092\u009cì\u0097\u008f¼pwô\u0095ò¡áWN\u0088"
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
                     Q = new XD(var11);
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

                  var4 = "÷ÒH®\u0003\u001dÓ5ÖM\u0094¶\u000f\n§\u0004\u00103V¤(Ýf\u0096.\u0085Ó\u0007\u009b¹ïöw";
                  var6 = "÷ÒH®\u0003\u001dÓ5ÖM\u0094¶\u000f\n§\u0004\u00103V¤(Ýf\u0096.\u0085Ó\u0007\u009b¹ïöw".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8215;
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
         throw new RuntimeException("a/XD", var11);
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
         throw new RuntimeException("a/XD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
