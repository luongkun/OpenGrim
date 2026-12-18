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

public class ZY extends Z2<q7> {
   public static final ZY A;
   private static final long a = odd.dH(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private ZY(byte var1, long var2) {
      long var4 = ((long)var1 << 56 | var2 << 8 >>> 8) ^ a;
      super(
         new C7(
            a<"i">(3466, 4696552140684579069L ^ var4),
            List.of(new rr(a<"i">(2263, 2707061568610620833L ^ var4), new lR(f9.q, null, false), false)),
            List.of(
               new Bn(a<"i">(25025, 2768398725734153396L ^ var4), null),
               new Bn(a<"i">(14020, 4127655008808692664L ^ var4), null),
               new Bn(a<"i">(7856, 6822726471818724291L ^ var4), null),
               new Bn(a<"i">(20957, 8615672356436479151L ^ var4), null),
               new Bn(a<"i">(27902, 1445003027192951171L ^ var4), null),
               new Bn(a<"i">(21685, 6307733101869894081L ^ var4), null),
               new Bn(a<"i">(18192, 7926981225430620768L ^ var4), null),
               new Bn(a<"i">(31400, 6628732406044796889L ^ var4), null)
            )
         ),
         q7.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My N(q7 var1, int var2) {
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

   public f3 U(q7 var1, int var2) {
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

   public q7 u() {
      return new q7();
   }

   static {
      long var9 = a ^ 76550776139923L;
      int var11 = (int)((var9 ^ 43337428499118L) >>> 56);
      long var12 = (var9 ^ 43337428499118L) << 8 >>> 8;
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
      String var4 = "·#U°Jè\u00867ÉÌ\u0018P\u0002\u00adµo ¾¸\u0004V7ÇªXWÀ$ãµ=Ä\u001bñYH=\r\\\u001a\"áÒáVq`\u0083r t¥-\u009dôV-Z~Ç`ç\u0018N\u0098R=Þ\u0002uÆ§ÝX\u0017x3\u0095\u0097F¹} mñé\u009d-[½þ¤÷îÉ° ½(\u0080\u0094¿ ÊÚ>ÿ\u0091ú\u0091\u0080Ìd\u0088\u009f\u0010\u0017¾äÊÜÞL\u0015\\\u001c9È\u0090\u0083M\u0010\u0018:¼,9\u0096UÉ¦ÿ]dtÝU_vd\u0016|m¶ ¶Â\u0018ùU\u0094D\rÏ¥\u008c\u0084úm\u009eàTU04\u0010\u0084\u0007b\u0089\u001cï\u0018®ï§©û\u001c<\u0083\u008e\u000f¥|Ìn3r+Ä-Ï¡2Íº";
      int var6 = "·#U°Jè\u00867ÉÌ\u0018P\u0002\u00adµo ¾¸\u0004V7ÇªXWÀ$ãµ=Ä\u001bñYH=\r\\\u001a\"áÒáVq`\u0083r t¥-\u009dôV-Z~Ç`ç\u0018N\u0098R=Þ\u0002uÆ§ÝX\u0017x3\u0095\u0097F¹} mñé\u009d-[½þ¤÷îÉ° ½(\u0080\u0094¿ ÊÚ>ÿ\u0091ú\u0091\u0080Ìd\u0088\u009f\u0010\u0017¾äÊÜÞL\u0015\\\u001c9È\u0090\u0083M\u0010\u0018:¼,9\u0096UÉ¦ÿ]dtÝU_vd\u0016|m¶ ¶Â\u0018ùU\u0094D\rÏ¥\u008c\u0084úm\u009eàTU04\u0010\u0084\u0007b\u0089\u001cï\u0018®ï§©û\u001c<\u0083\u008e\u000f¥|Ìn3r+Ä-Ï¡2Íº"
         .length();
      char var3 = 16;
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var22 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var22;
                  if ((var15 += var3) >= var6) {
                     c = var7;
                     d = new ConcurrentHashMap();
                     A = new ZY((byte)var11, var12);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var22;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "\u009cj^\u0086cóOA\u0018r<4\u001by¯¿ÏtlÞ\bpÕ³ Ú\u0010` [?\u000fDÞÒIãsP\u009f¢ÓJ\u0092Y93Ã\b×\u0004:\u00adSd\u008es";
                  var6 = "\u009cj^\u0086cóOA\u0018r<4\u001by¯¿ÏtlÞ\bpÕ³ Ú\u0010` [?\u000fDÞÒIãsP\u009f¢ÓJ\u0092Y93Ã\b×\u0004:\u00adSd\u008es".length();
                  var3 = 24;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5960;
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
         throw new RuntimeException("a/ZY", var11);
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
         throw new RuntimeException("a/ZY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
