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

public class XM extends PC<c7> {
   public static final XM q;
   private static final long a = odd.uG(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private XM(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"s">(18125, 8550574119272736662L ^ var1),
            List.of(
               new CNr(a<"s">(10747, 7147488088910792865L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"s">(20676, 6499364546857628058L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"s">(14537, 604790814697822612L ^ var1), new lR(f9.K, null, false), true),
               new CNr(a<"s">(1070, 8029462435187500406L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"s">(19108, 8467864551558474749L ^ var1), new lR(f9.c, a<"s">(3126, 4168680822739512681L ^ var1), false), false),
               new CNr(a<"s">(25453, 5585866615706665531L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"s">(20944, 2768555455800963212L ^ var1), new lR(f9.q, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         c7.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_U.z);
   }

   public HQ a(c7 var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.Q;
            case 2:
               return var1.H;
            case 3:
               return var1.O;
            case 4:
               return var1.c;
            case 5:
               return var1.w;
            case 6:
               return var1.x;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void t(c7 var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object M(c7 var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 30734298169503L;
      long var11 = var9 ^ 58814519471664L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[9];
      int var5 = 0;
      String var4 = "1³vª®d¦\u00adp\u0085Ü\n¹qð¯ \u000esbõÀ\u0015QîÇ}|{2®\u0082þCu×ÎA¿÷CÝË=\r\u001e9ù\u007f\u0010VT\u0017~zÖ¼Ý/r¢\u0091s±\u0081Ë\u0010\u0019\u001fqõGX´\u0084éu<Ø\u0090l»^\u0010áÀ4ì«ÑG¡,\u0017\t§'\u0013½5 LÀ1'Mÿ\u0005ÿ;\n\u0015u(\u00054¾He\u0001¹»Ñà±é'¶\u009b¨Ppð\u0010¶\u0096aù\rÑ¨\u0092\u0091k?\u0010Ô·éç";
      int var6 = "1³vª®d¦\u00adp\u0085Ü\n¹qð¯ \u000esbõÀ\u0015QîÇ}|{2®\u0082þCu×ÎA¿÷CÝË=\r\u001e9ù\u007f\u0010VT\u0017~zÖ¼Ý/r¢\u0091s±\u0081Ë\u0010\u0019\u001fqõGX´\u0084éu<Ø\u0090l»^\u0010áÀ4ì«ÑG¡,\u0017\t§'\u0013½5 LÀ1'Mÿ\u0005ÿ;\n\u0015u(\u00054¾He\u0001¹»Ñà±é'¶\u009b¨Ppð\u0010¶\u0096aù\rÑ¨\u0092\u0091k?\u0010Ô·éç"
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
                     q = new XM(var11);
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

                  var4 = "Ør8O\u000fAÆ\u0097HAu=]ù\u001e\u001b\u0010ÛÀÂ\u0097\u0015¤Ô\\ó\u001ei\u0012V{B\u0089";
                  var6 = "Ør8O\u000fAÆ\u0097HAu=]ù\u001e\u001b\u0010ÛÀÂ\u0097\u0015¤Ô\\ó\u001ei\u0012V{B\u0089".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4081;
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
         throw new RuntimeException("a/XM", var11);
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
         throw new RuntimeException("a/XM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
