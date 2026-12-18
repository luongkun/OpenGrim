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

public class XJ extends PC<CNR> {
   public static final XJ K;
   private static final long a = odd.aG(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private XJ(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"x">(4054, 5415540776041677773L ^ var1),
            List.of(
               new CNr(a<"x">(2709, 4629739334729631373L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"x">(26374, 2440251796525607704L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"x">(15863, 3457639443402011118L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"x">(15021, 7858452125757519538L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"x">(4098, 7937329108803722270L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"x">(7630, 148782727361532371L ^ var1), new lR(f9.B, a<"x">(1223, 9203160143425407197L ^ var1), false), true)
            ),
            List.of(),
            List.of()
         ),
         CNR.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(SX.v);
   }

   public HQ Y(CNR var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.R;
            case 1:
               return var1.L;
            case 2:
               return var1.k;
            case 3:
               return var1.G;
            case 4:
               return var1.b;
            case 5:
               return var1.S;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void N(CNR var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object c(CNR var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 117286537158996L;
      long var11 = var9 ^ 45292855548201L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[8];
      int var5 = 0;
      String var4 = "\u0095\u0088\u000fD½à\u001eÔ÷¨_\u0086&º¾£\u0010ú£Éil\u008aêÝ\u0013þwÛ\u00980\u0085d\u0010Ïm\u00ad·3±âÁ\u001f m\u009eÚ2È¼\u0018ñÐ\u0083\u0018\u009d5\u0093²ËÐïe\u008a\u0004_\u00adàüOy;û:\u0081\u0010\u009a¾U\u009cÀÁ6w\u0091D$Â.x\u0084\u0094\u0010j\u001b\u008fÕl;k\u0098H\u008c\u0096ú&\u001d\u001e\u0017";
      int var6 = "\u0095\u0088\u000fD½à\u001eÔ÷¨_\u0086&º¾£\u0010ú£Éil\u008aêÝ\u0013þwÛ\u00980\u0085d\u0010Ïm\u00ad·3±âÁ\u001f m\u009eÚ2È¼\u0018ñÐ\u0083\u0018\u009d5\u0093²ËÐïe\u008a\u0004_\u00adàüOy;û:\u0081\u0010\u009a¾U\u009cÀÁ6w\u0091D$Â.x\u0084\u0094\u0010j\u001b\u008fÕl;k\u0098H\u008c\u0096ú&\u001d\u001e\u0017"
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
                     K = new XJ(var11);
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

                  var4 = "ÿq\rÖ²[>\n\t5\u0089êFé¶\u007f\u0007°¶oo&gø\"-P\u0011é¤©=\u0010^Â¸ÿ-_¿+ï¸þ£xT4È";
                  var6 = "ÿq\rÖ²[>\n\t5\u0089êFé¶\u007f\u0007°¶oo&gø\"-P\u0011é¤©=\u0010^Â¸ÿ-_¿+ï¸þ£xT4È".length();
                  var3 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13413;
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
         throw new RuntimeException("a/XJ", var11);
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
         throw new RuntimeException("a/XJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
