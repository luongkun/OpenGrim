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

public class X2 extends PC<cs> {
   public static final X2 w;
   private static final long a = odd.JG(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private X2(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"u">(22978, 4365802110735030823L ^ var1),
            List.of(
               new CNr(a<"u">(14432, 8051507036459465601L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"u">(28598, 8914816126652722268L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"u">(31595, 1357372024242616459L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"u">(15527, 2033988446697226060L ^ var1), new lR(f9.K, null, false), true),
               new CNr(a<"u">(6220, 4106150682962910127L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"u">(17073, 6824388211387367768L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"u">(15725, 2794428436339588746L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"u">(2729, 4762737778088167757L ^ var1), new lR(f9.c, a<"u">(27266, 4185323841230285156L ^ var1), false), false),
               new CNr(a<"u">(1634, 5317789586366842250L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"u">(27306, 5986367190344673608L ^ var1), new lR(f9.q, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         cs.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_w.v);
   }

   public HQ P(cs var1, int var2) {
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
               return var1.M;
            case 6:
               return var1.O;
            case 7:
               return var1.f;
            case 8:
               return var1.w;
            case 9:
               return var1.x;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void B(cs var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object R(cs var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 100109411194081L;
      long var11 = var9 ^ 64307114254286L;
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
      String var4 = "\u0084\u008a(Txâ\u001ba\u009e²ÏÆ\u009f±\u009aª\u0010\u0091Aÿ¡Ñ³\u0098nb\u0000¯9à\u0011\u0092±\u0010RFÈ\u0091ëìü\u0090nô)&è2\u0012F\u0010Å¹ê\u0087ó\u0006½\u0003Qæ\u0082\u009c(\u0084\u000e4\u0010\u008fÜx5mÂgÄ\u0006àÝGiRô¾\u0018¨`W\u0006\u0010³+\u0003\u0007³ì\u001c¼RøK|·\u0005ÇKõ¢X È\u0011 «\u009aYÆàô\u0099qô\u0088²þ\u0084Xm\u0006\u0002\u001dm6»\u00947\u001dbÎç\r\u008d\u0010;Ôç\u0006Wá #Æ6è°ß~\u009fº\u0010÷·É.D¬\u001d÷\"5£óeµ®° ÷±'Jx|¾\u0099C(\u0004 \f\u0092\u001fHüÏãÂâ/)Â__\u001bG4\u0082®e";
      int var6 = "\u0084\u008a(Txâ\u001ba\u009e²ÏÆ\u009f±\u009aª\u0010\u0091Aÿ¡Ñ³\u0098nb\u0000¯9à\u0011\u0092±\u0010RFÈ\u0091ëìü\u0090nô)&è2\u0012F\u0010Å¹ê\u0087ó\u0006½\u0003Qæ\u0082\u009c(\u0084\u000e4\u0010\u008fÜx5mÂgÄ\u0006àÝGiRô¾\u0018¨`W\u0006\u0010³+\u0003\u0007³ì\u001c¼RøK|·\u0005ÇKõ¢X È\u0011 «\u009aYÆàô\u0099qô\u0088²þ\u0084Xm\u0006\u0002\u001dm6»\u00947\u001dbÎç\r\u008d\u0010;Ôç\u0006Wá #Æ6è°ß~\u009fº\u0010÷·É.D¬\u001d÷\"5£óeµ®° ÷±'Jx|¾\u0099C(\u0004 \f\u0092\u001fHüÏãÂâ/)Â__\u001bG4\u0082®e"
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
                     w = new X2(var11);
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

                  var4 = "Ù\u001b,gf\u001b\u0011\u0091üz\u0095\u009eª®\u0084\u0007\u0010#3\u009c\u0005ÆÀr\u000bÖPix\u008bÇñk";
                  var6 = "Ù\u001b,gf\u001b\u0011\u0091üz\u0095\u009eª®\u0084\u0007\u0010#3\u009c\u0005ÆÀr\u000bÖPix\u008bÇñk".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18636;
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
         throw new RuntimeException("a/X2", var11);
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
         throw new RuntimeException("a/X2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
