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

public class ZW extends Z2<qJ> {
   public static final ZW c;
   private static final long a = odd.aH(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);

   private ZW(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"w">(18515, 1119965343387536946L ^ var1),
            List.of(
               new rr(a<"w">(28369, 294375292253792442L ^ var1), new lR(f9.g, null, false), false),
               new rr(a<"w">(2401, 2048404305681288968L ^ var1), new lR(f9.B, a<"w">(8693, 5681692588274395039L ^ var1), true), false),
               new rr(a<"w">(10454, 6660114636351549110L ^ var1), new lR(f9.q, null, false), false)
            ),
            List.of(
               new Bn(a<"w">(13153, 6991667680511309065L ^ var1), null),
               new Bn(a<"w">(21197, 3193014341780133039L ^ var1), null),
               new Bn(a<"w">(14068, 8810315483180085402L ^ var1), null),
               new Bn(a<"w">(28175, 1770661266689615971L ^ var1), null),
               new Bn(a<"w">(8943, 713954700556543104L ^ var1), null),
               new Bn(a<"w">(20401, 5327622319036516820L ^ var1), null),
               new Bn(a<"w">(26664, 7983602323117895237L ^ var1), null),
               new Bn(a<"w">(12416, 7866932810457003747L ^ var1), null)
            )
         ),
         qJ.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(_q.K);
   }

   public My x(qJ var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.CC;
            case 1:
               return var1.FL;
            case 2:
               return var1.O;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 C(qJ var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.q;
            case 1:
               return var1.i;
            case 2:
               return var1.V;
            case 3:
               return var1.g;
            case 4:
               return var1.p;
            case 5:
               return var1.Y;
            case 6:
               return var1.H;
            case 7:
               return var1.Hw;
            default:
               throw this.i(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public qJ o() {
      return new qJ();
   }

   static {
      long var9 = a ^ 99207958764194L;
      long var11 = var9 ^ 89240544450057L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[13];
      int var5 = 0;
      String var4 = "\u0006w¡áJ\u007f Ý\u0007j=áÇo@\r\u0010X!`/*ýhÏ\u0085¤åéJÜÿc\u0010\\üNþJºÊüzÏ\u009d«¿\u001dÔc\u0018[\u0096èYÿ0\u0096XQ)\u001aªMÑ\tRèÛ\u0014\u0014\u0019\u008cE{ äU\u0018^IòT\u001c:f2u\u0006¢Ó¢¢êèìQ«w\u008eÐ&²Âps-\u0003 Î)ò'\u000e\u0093X8IÒ\u0016=\u009aÕ)#18\u000bf\u0082\nIâ_\\uÓ\u001d3ga\u0018\u008dg¥\u0010\u009du\\3X\u009aS'\u009c\u0085ÅÑ÷©yaþñ`\u008c Ï\u0012\u001bß~oW»W4Fd\u0098¯ Ür*;GY\"îK\u0090ó¿&,I\u0010Û Æu8\u001b:î\fµb\u0080\u0092\tã\u0019:£\u0014B\u009beî©´ú¤fG\"þ,Ír \u00adáio<\u009cþ'»÷\\[Ô¦ôv\u0007Ë\u008bB9&©\u0097\u0083Y]Ûñjt-\u0010X§UÆ\u008dê\u0003D\u0018²K¹ß\u000b(¼";
      int var6 = "\u0006w¡áJ\u007f Ý\u0007j=áÇo@\r\u0010X!`/*ýhÏ\u0085¤åéJÜÿc\u0010\\üNþJºÊüzÏ\u009d«¿\u001dÔc\u0018[\u0096èYÿ0\u0096XQ)\u001aªMÑ\tRèÛ\u0014\u0014\u0019\u008cE{ äU\u0018^IòT\u001c:f2u\u0006¢Ó¢¢êèìQ«w\u008eÐ&²Âps-\u0003 Î)ò'\u000e\u0093X8IÒ\u0016=\u009aÕ)#18\u000bf\u0082\nIâ_\\uÓ\u001d3ga\u0018\u008dg¥\u0010\u009du\\3X\u009aS'\u009c\u0085ÅÑ÷©yaþñ`\u008c Ï\u0012\u001bß~oW»W4Fd\u0098¯ Ür*;GY\"îK\u0090ó¿&,I\u0010Û Æu8\u001b:î\fµb\u0080\u0092\tã\u0019:£\u0014B\u009beî©´ú¤fG\"þ,Ír \u00adáio<\u009cþ'»÷\\[Ô¦ôv\u0007Ë\u008bB9&©\u0097\u0083Y]Ûñjt-\u0010X§UÆ\u008dê\u0003D\u0018²K¹ß\u000b(¼"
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
                     d = var7;
                     e = new ConcurrentHashMap();
                     c = new ZW(var11);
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

                  var4 = "t«/e\u0004\tiwS/È}.3ÀÖ#3_ã£ì\u0083\rcÔ\u009eo\u001b'9\u0014 º²\u0082ÕDÍµ\u0000/^#S\u001d\u001dí:³\u0013\u0014KÅö~ø¿woL\u0088ZhË";
                  var6 = "t«/e\u0004\tiwS/È}.3ÀÖ#3_ã£ì\u0083\rcÔ\u009eo\u001b'9\u0014 º²\u0082ÕDÍµ\u0000/^#S\u001d\u001dí:³\u0013\u0014KÅö~ø¿woL\u0088ZhË"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2754;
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
         throw new RuntimeException("a/ZW", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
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
         throw new RuntimeException("a/ZW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
