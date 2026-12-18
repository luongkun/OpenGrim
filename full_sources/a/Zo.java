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

public class Zo extends Z2<qN> {
   public static final Zo J;
   private static final long a = odd.WG(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private Zo(char var1, int var2, char var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"b">(3933, 5012253415286697203L ^ var4),
            List.of(
               new rr(a<"b">(1394, 2899711972285114079L ^ var4), new lR(f9.B, a<"b">(5155, 1549059278363621259L ^ var4), true), false),
               new rr(a<"b">(4927, 3554939227344924822L ^ var4), new lR(f9.q, null, false), false),
               new rr(a<"b">(31393, 410350707256367361L ^ var4), new lR(f9.q, null, false), false)
            ),
            List.of(
               new Bn(a<"b">(2669, 4034348145325238734L ^ var4), null),
               new Bn(a<"b">(14087, 3656782004231296172L ^ var4), null),
               new Bn(a<"b">(27811, 3099547109635493641L ^ var4), null),
               new Bn(a<"b">(31599, 6392224810838956224L ^ var4), null),
               new Bn(a<"b">(19947, 765188958200770121L ^ var4), null),
               new Bn(a<"b">(25997, 3002661408186762796L ^ var4), null),
               new Bn(a<"b">(24226, 6777181178575338766L ^ var4), null),
               new Bn(a<"b">(9727, 6285275473895638618L ^ var4), null)
            )
         ),
         qN.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(_q.K);
   }

   public My O(qN var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.FL;
            case 1:
               return var1.O;
            case 2:
               return var1.Ij;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 U(qN var1, int var2) {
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

   public qN N() {
      return new qN();
   }

   static {
      long var9 = a ^ 24867154534035L;
      long var10001 = var9 ^ 85437291964962L;
      int var11 = (int)((var9 ^ 85437291964962L) >>> 48);
      int var12 = (int)((var9 ^ 85437291964962L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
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
      String var4 = "\u009e\u0007t\\\u0093\u0098Ð\u0094\u0004{¬GEGkp\u001d¸b8l\u0007îw y#à\u0001ø_öAÂ\u001b'²ðVÏ\f¶\u000eN\u0011\u000eÃ|£ã\tÙkhAnS ÖPÊ4X\u0001úúÐ\u0095\u0099\u0017ÀÙd\u001b¡¯#û\u0015}Ê°\u0016Ò\u009e\u008cô\u0098\u0081© Î/{^Èz÷Y\u0018×°°©\u007f«Ýõ¬Ñû¦ÁkÎÎùT´Óæt\u00ad\u0010\u009eFÚ\u0098ÿ7\r\\Oêö:¢d\u0094(\u0018@\t¨Ö\u001c15RF\u0092âð¤D%o\u0010b\u0080âÑy\u0004õ\u0018\u00831\u007fs\u001dÊ<UÂâÒ\u0086LÙ\u0080uEï\u0099\u0086j~\u0006¦ g\u001b\u008cý\u0010óº\u008a¹ZÔ×\u0019'þ\u00072Ò¤-×º7´sÇ/£YêÎ\u001c\u0018\u009eF\u001d\u000fn\u0005\u0013Á·\u0018é÷ºñÖ\u0018PÚXk\u0005§\u001cÃ\u0010\u0012\u001aë@%\u0083?á\u008a\u009a\u007f\u0012\u0012{üé\u0010ËXÜþ`×¹\u0013²ûãÇ¸Ä\u007f\u0010";
      int var6 = "\u009e\u0007t\\\u0093\u0098Ð\u0094\u0004{¬GEGkp\u001d¸b8l\u0007îw y#à\u0001ø_öAÂ\u001b'²ðVÏ\f¶\u000eN\u0011\u000eÃ|£ã\tÙkhAnS ÖPÊ4X\u0001úúÐ\u0095\u0099\u0017ÀÙd\u001b¡¯#û\u0015}Ê°\u0016Ò\u009e\u008cô\u0098\u0081© Î/{^Èz÷Y\u0018×°°©\u007f«Ýõ¬Ñû¦ÁkÎÎùT´Óæt\u00ad\u0010\u009eFÚ\u0098ÿ7\r\\Oêö:¢d\u0094(\u0018@\t¨Ö\u001c15RF\u0092âð¤D%o\u0010b\u0080âÑy\u0004õ\u0018\u00831\u007fs\u001dÊ<UÂâÒ\u0086LÙ\u0080uEï\u0099\u0086j~\u0006¦ g\u001b\u008cý\u0010óº\u008a¹ZÔ×\u0019'þ\u00072Ò¤-×º7´sÇ/£YêÎ\u001c\u0018\u009eF\u001d\u000fn\u0005\u0013Á·\u0018é÷ºñÖ\u0018PÚXk\u0005§\u001cÃ\u0010\u0012\u001aë@%\u0083?á\u008a\u009a\u007f\u0012\u0012{üé\u0010ËXÜþ`×¹\u0013²ûãÇ¸Ä\u007f\u0010"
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
                     c = var7;
                     d = new ConcurrentHashMap();
                     J = new Zo((char)var11, var12, (char)var13);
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

                  var4 = "\u0093ãK)±\b)K\u0000ööW=^\u0003õ¥\u0081B\u000fãÓ÷Wyucç<E|\u0013\u0010á\u0099ýò·\u008ev*05Çwk\u0006\u0007ò";
                  var6 = "\u0093ãK)±\b)K\u0000ööW=^\u0003õ¥\u0081B\u000fãÓ÷Wyucç<E|\u0013\u0010á\u0099ýò·\u008ev*05Çwk\u0006\u0007ò".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22296;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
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
         throw new RuntimeException("a/Zo", var11);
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
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/Zo" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
