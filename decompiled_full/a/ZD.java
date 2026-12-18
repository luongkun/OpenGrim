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

public class ZD extends Z2<Oi> {
   public static final ZD B;
   private static final long a = odd.gF(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private ZD(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"m">(16700, 4186652599596206840L ^ var1),
            List.of(new rr(a<"m">(30323, 4161536575322947006L ^ var1), new lR(f9.q, null, false), false)),
            List.of(
               new Bn(a<"m">(1686, 364014064594226519L ^ var1), null),
               new Bn(a<"m">(17821, 2803244263408717403L ^ var1), null),
               new Bn(a<"m">(6895, 8578125461787283757L ^ var1), null),
               new Bn(a<"m">(17632, 3419380224244207392L ^ var1), null),
               new Bn(a<"m">(5757, 8825804111025216945L ^ var1), null),
               new Bn(a<"m">(1028, 7623338837809631169L ^ var1), null),
               new Bn(a<"m">(1873, 7044769418053684370L ^ var1), null),
               new Bn(a<"m">(12365, 3895540664520063882L ^ var1), null)
            )
         ),
         Oi.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My D(Oi var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.O;
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      throw this.W(var2);
   }

   public f3 A(Oi var1, int var2) {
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

   public Oi p() {
      return new Oi();
   }

   static {
      long var9 = a ^ 128753289895820L;
      long var11 = var9 ^ 72483295173346L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[10];
      int var5 = 0;
      String var4 = "ÏzÚÓ\u0089åÖ\u0004¨7\u009fMC\u0007\u0085\u00132\u001ea»Û4Ó´\u0018\u001b:ô©Ù\u0095\u008c¥T¼ä'\u008c7\u0084£\u0093\u0085Ê\u0091`Ë3i\u0018d.÷\u009bÚ\u0086Æ{\u0017\u0014A¥\u009aCxÀÔÈRIÎ|\u0087Ò\u0010$ýuÅý\u001fÚºõÔZ«\u0088\u009a}\u0019 \t½è\u001a\u0007¥ú\u0007\u007fïSE¬d\u0013n\u008f¿ÓJ\u009f-\u001f³4?\"T_sAÁ\u0010\u0018.\f,s\u0082èö\u0016#`Që\u0091¸j\u0018:7©jn\u0088hÿÕ@¯\b\u009d\u0016\u0085\u0092\u001a\u0096\u0014ø\u0090µU×\u0018Bz\"õarlæl!\u007fû¸Á\u0019\u0092Cë\\\u009f´yXs";
      int var6 = "ÏzÚÓ\u0089åÖ\u0004¨7\u009fMC\u0007\u0085\u00132\u001ea»Û4Ó´\u0018\u001b:ô©Ù\u0095\u008c¥T¼ä'\u008c7\u0084£\u0093\u0085Ê\u0091`Ë3i\u0018d.÷\u009bÚ\u0086Æ{\u0017\u0014A¥\u009aCxÀÔÈRIÎ|\u0087Ò\u0010$ýuÅý\u001fÚºõÔZ«\u0088\u009a}\u0019 \t½è\u001a\u0007¥ú\u0007\u007fïSE¬d\u0013n\u008f¿ÓJ\u009f-\u001f³4?\"T_sAÁ\u0010\u0018.\f,s\u0082èö\u0016#`Që\u0091¸j\u0018:7©jn\u0088hÿÕ@¯\b\u009d\u0016\u0085\u0092\u001a\u0096\u0014ø\u0090µU×\u0018Bz\"õarlæl!\u007fû¸Á\u0019\u0092Cë\\\u009f´yXs"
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
                     c = var7;
                     d = new ConcurrentHashMap();
                     B = new ZD(var11);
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

                  var4 = "fÏ\u001bÑÿçÀ{\n\u0090Ê|PPý\u0013\u0087öê\u0095y[¼Ó]\u0014ä±Ø\u001e$Ý ¡\"ød1µAÜÿm3é\u009c\u0097°Õ¥´ÓlKÒ)uHT|{à\"9Ð";
                  var6 = "fÏ\u001bÑÿçÀ{\n\u0090Ê|PPý\u0013\u0087öê\u0095y[¼Ó]\u0014ä±Ø\u001e$Ý ¡\"ød1µAÜÿm3é\u009c\u0097°Õ¥´ÓlKÒ)uHT|{à\"9Ð".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3754;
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
         throw new RuntimeException("a/ZD", var11);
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
         throw new RuntimeException("a/ZD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
