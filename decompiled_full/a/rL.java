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

public class rL extends r3 {
   private static final long c = odd.MF(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap g;
   private static final Map i = new HashMap(13);

   public rL(bu var1) {
      long var2 = c ^ 113208164256325L;
      int[] var10002 = new int[a<"m">(24997, 1004811966779151385L ^ var2)];
      var10002[0] = a<"m">(2409, 4215519756020694222L ^ var2);
      var10002[1] = a<"m">(25652, 9080233486360760714L ^ var2);
      var10002[2] = a<"m">(11288, 2156675884543121847L ^ var2);
      var10002[3] = a<"m">(7976, 7390913175351274117L ^ var2);
      var10002[4] = a<"m">(6155, 8118209655436586415L ^ var2);
      var10002[5] = a<"m">(29870, 6751799712501022976L ^ var2);
      var10002[a<"m">(10864, 1572074435857260504L ^ var2)] = a<"m">(18907, 7370539044886609018L ^ var2);
      var10002[a<"m">(11009, 1863615080940412580L ^ var2)] = a<"m">(6155, 8118209655436586415L ^ var2);
      var10002[a<"m">(14508, 5740181953929940236L ^ var2)] = a<"m">(10912, 7783802977672044299L ^ var2);
      var10002[a<"m">(3477, 9141558198692263993L ^ var2)] = a<"m">(7976, 7390913175351274117L ^ var2);
      var10002[a<"m">(3699, 5692148125561109465L ^ var2)] = a<"m">(27591, 4047104846867652196L ^ var2);
      var10002[a<"m">(29650, 1592986326750021236L ^ var2)] = a<"m">(7976, 7390913175351274117L ^ var2);
      var10002[a<"m">(14886, 4285695895621242756L ^ var2)] = a<"m">(10912, 7783802977672044299L ^ var2);
      var10002[a<"m">(28188, 4874291181459889077L ^ var2)] = a<"m">(31507, 2328703470073335468L ^ var2);
      super(var1, N9.N(var10002));
   }

   @Override
   public CN5 n(cp var1) {
      return var1.I;
   }

   @Override
   public boolean z() {
      return _P.K().c();
   }

   @Override
   public boolean e() {
      return true;
   }

   static {
      long var0 = c ^ 2312443071173L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[19];
      int var5 = 0;
      String var6 = "ú\u0080\u0093Ãf\u0015\u0012ÎÎ\u008dvó^\u008dâ\u0014¡b\u0000¨\u0006\\Jµ\u009a¡ãë)ÿº\u0090ãtY·\u0004aIÁK¦4ÞÅjm½eK~C/áF/\u0093\u0005à\u008b+7í\u0083¹²ÎÊÃ\u001f@\u0014\u0094òeKñ8\u0084K¯'GÊ\u000bÝé´©\u009aÜò\u0014Â\n>{´;YÿÀ*MüÂ$Ñç\u009d\u0084ÂÛÙÏ¿§ÄÑ\u001c\u009do\u0092$6ÚìÞ\u00992ÿe|³@¸";
      int var7 = "ú\u0080\u0093Ãf\u0015\u0012ÎÎ\u008dvó^\u008dâ\u0014¡b\u0000¨\u0006\\Jµ\u009a¡ãë)ÿº\u0090ãtY·\u0004aIÁK¦4ÞÅjm½eK~C/áF/\u0093\u0005à\u008b+7í\u0083¹²ÎÊÃ\u001f@\u0014\u0094òeKñ8\u0084K¯'GÊ\u000bÝé´©\u009aÜò\u0014Â\n>{´;YÿÀ*MüÂ$Ñç\u009d\u0084ÂÛÙÏ¿§ÄÑ\u001c\u009do\u0092$6ÚìÞ\u00992ÿe|³@¸"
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

                  var6 = "\u0005[\u0003\n\u0094Hv{J<MoEêÑ¯";
                  var7 = "\u0005[\u0003\n\u0094Hv{J<MoEêÑ¯".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26024;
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
         throw new RuntimeException("a/rL", var15);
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
         throw new RuntimeException("a/rL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
