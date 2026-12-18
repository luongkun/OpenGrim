package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class ra extends r3 {
   private static final long c = odd.lF(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap g;
   private static final Map i = new HashMap(13);

   ra(long var1, bu var3) {
      var1 = c ^ var1;
      int[] var10002 = new int[a<"o">(16080, 7059710488408191009L ^ var1)];
      var10002[0] = a<"o">(13306, 6615746380100173056L ^ var1);
      var10002[1] = a<"o">(16887, 2873279499533782787L ^ var1);
      var10002[2] = a<"o">(17023, 4864575237554801823L ^ var1);
      var10002[3] = a<"o">(24920, 9222713130154209209L ^ var1);
      var10002[4] = a<"o">(21063, 1491720665004711098L ^ var1);
      var10002[5] = a<"o">(14193, 1275122649492453781L ^ var1);
      var10002[a<"o">(2494, 3127866218133604161L ^ var1)] = a<"o">(19319, 5718126882750596487L ^ var1);
      var10002[a<"o">(32666, 6996545924473893225L ^ var1)] = a<"o">(32764, 8401040752351523072L ^ var1);
      var10002[a<"o">(23703, 1635984037440590450L ^ var1)] = a<"o">(1603, 7381439062244018340L ^ var1);
      var10002[a<"o">(22641, 7293390598273504911L ^ var1)] = a<"o">(21573, 2390076915997186738L ^ var1);
      var10002[a<"o">(1955, 5403886369726941531L ^ var1)] = a<"o">(19319, 5718126882750596487L ^ var1);
      var10002[a<"o">(16498, 4416556944916614801L ^ var1)] = a<"o">(4410, 2942713508988903388L ^ var1);
      var10002[a<"o">(16898, 925886531921546480L ^ var1)] = a<"o">(10118, 3935199646603503987L ^ var1);
      var10002[a<"o">(16516, 8006877686937226866L ^ var1)] = a<"o">(4410, 2942713508988903388L ^ var1);
      var10002[a<"o">(12514, 4397830231335763456L ^ var1)] = a<"o">(19319, 5718126882750596487L ^ var1);
      var10002[a<"o">(32062, 456189555896300485L ^ var1)] = a<"o">(5480, 2432993381887728529L ^ var1);
      super(var3, N9.N(var10002));
      this.u();
   }

   @Override
   public CN5 n(cp var1) {
      return var1.v;
   }

   @Override
   public boolean z() {
      return true;
   }

   @Override
   public boolean A() {
      return false;
   }

   static {
      long var0 = c ^ 58166453155254L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[24];
      int var5 = 0;
      String var6 = "\u0019OÕ\u008f>Nã·eô\u001c\bË©0ºZ9ÂYqÇ\u008f\u0080\u0091\u00ad\u0085Àù ¹Vje<it3IÈ\u0011ÀU}Bf\u009eÞ\u0005fÄë\u000fûx\r\u0002\u0086¨c)²Ø/9@&Q\u0004\u008e\u0003Òáã\u0012¥\b%û\u0018tòa(íñ\u001eÙ\u000ev\u009c¶gÆyc7/5\u000fé³\u0097®¯HòU\u0089þä\u000b?|ð\u009f}ýYk+\u00ady\u009aQ¢\u001d\u0082ø\u0017\u0014ã»¿\u0080-¨\u0096d\u009d\u009f=@ì¿\u001aí\u0017N\u0005j4aüÛÑæ\u0002I\u009cVÿ\u0098\u0089+à´Òâú,4gF\\ã";
      int var7 = "\u0019OÕ\u008f>Nã·eô\u001c\bË©0ºZ9ÂYqÇ\u008f\u0080\u0091\u00ad\u0085Àù ¹Vje<it3IÈ\u0011ÀU}Bf\u009eÞ\u0005fÄë\u000fûx\r\u0002\u0086¨c)²Ø/9@&Q\u0004\u008e\u0003Òáã\u0012¥\b%û\u0018tòa(íñ\u001eÙ\u000ev\u009c¶gÆyc7/5\u000fé³\u0097®¯HòU\u0089þä\u000b?|ð\u009f}ýYk+\u00ady\u009aQ¢\u001d\u0082ø\u0017\u0014ã»¿\u0080-¨\u0096d\u009d\u009f=@ì¿\u001aí\u0017N\u0005j4aüÛÑæ\u0002I\u009cVÿ\u0098\u0089+à´Òâú,4gF\\ã"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     d = var8;
                     g = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "Z¢I¶\u0007ó<¾\u009d!Dð(¯ê~";
                  var7 = "Z¢I¶\u0007ó<¾\u009d!Dð(¯ê~".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28102;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = d[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/ra", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/ra" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
