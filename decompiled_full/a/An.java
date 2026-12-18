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
import lombok.Generated;

public class An extends AU {
   private final AG Q;
   private static final long a = odd.PD(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap i;
   private static final Map q = new HashMap(13);

   public An(xr var1) {
      long var2 = a ^ 5598554812893L;
      int[] var10002 = new int[c<"y">(31204, 1669358437983983115L ^ var2)];
      var10002[0] = c<"y">(10135, 583790437034117234L ^ var2);
      var10002[1] = c<"y">(14524, 565978945431689036L ^ var2);
      var10002[2] = c<"y">(31049, 386754608873903791L ^ var2);
      var10002[3] = c<"y">(7577, 8624560058347942515L ^ var2);
      var10002[4] = c<"y">(26307, 1402115546489981227L ^ var2);
      var10002[5] = c<"y">(25769, 5482111296777096009L ^ var2);
      var10002[c<"y">(21312, 7634326869028650157L ^ var2)] = c<"y">(20663, 7069296295704641366L ^ var2);
      var10002[c<"y">(12392, 6473578145867653019L ^ var2)] = c<"y">(4058, 7743936964567916605L ^ var2);
      var10002[c<"y">(8043, 2560195776332066946L ^ var2)] = c<"y">(15454, 704991100530021306L ^ var2);
      var10002[c<"y">(6707, 4096841270995482054L ^ var2)] = c<"y">(20611, 4234864692882063215L ^ var2);
      var10002[c<"y">(18468, 4879547339112490965L ^ var2)] = c<"y">(7577, 8624560058347942515L ^ var2);
      var10002[c<"y">(18178, 5530940084004235504L ^ var2)] = c<"y">(4058, 7743936964567916605L ^ var2);
      var10002[c<"y">(18038, 6630487922563557781L ^ var2)] = c<"y">(29092, 7834444679042506319L ^ var2);
      var10002[c<"y">(15543, 8059632517611311939L ^ var2)] = c<"y">(20663, 7069296295704641366L ^ var2);
      super(var1, N9.N(var10002));
      int[] var10003 = new int[c<"y">(18468, 4879547339112490965L ^ var2)];
      var10003[0] = c<"y">(10135, 583790437034117234L ^ var2);
      var10003[1] = c<"y">(14524, 565978945431689036L ^ var2);
      var10003[2] = c<"y">(31049, 386754608873903791L ^ var2);
      var10003[3] = c<"y">(7577, 8624560058347942515L ^ var2);
      var10003[4] = c<"y">(26307, 1402115546489981227L ^ var2);
      var10003[5] = c<"y">(4313, 7622908617299066683L ^ var2);
      var10003[c<"y">(21312, 7634326869028650157L ^ var2)] = c<"y">(29092, 7834444679042506319L ^ var2);
      var10003[c<"y">(12392, 6473578145867653019L ^ var2)] = c<"y">(25858, 8093514642821876460L ^ var2);
      var10003[c<"y">(8043, 2560195776332066946L ^ var2)] = c<"y">(29092, 7834444679042506319L ^ var2);
      var10003[c<"y">(6707, 4096841270995482054L ^ var2)] = c<"y">(31049, 386754608873903791L ^ var2);
      this.Q = new AG(N9.N(var10003)).w(Kf.G);
      this.u(this.Q);
   }

   @Generated
   public AG x() {
      return this.Q;
   }

   static {
      long var0 = a ^ 109099719806496L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[22];
      int var5 = 0;
      String var6 = "ºo2\u008f,@Mj\u000f!<F£4:\u001dy¡\u0002ý\n\u0086ï2§ÜZ\u000fî\u009b¯TÖìR\u0088Ä\u0089Ö-K\u0082à§\u0083ç\r;neOb¶\u000fáQ\u0085àJg\u0095¸_p«âNR\u0002\u0005\u00833\u0086©²\u001fïhoÅ+DþxkUPð¥Éæ\u001a½²·ñ\u009e\u0016êÌ©Ê@\u001e±bê\tDæÑ×74¥Ó\u0015)L)z+\u0005\u008e\b\u000fñß.-Ogµ\u0090ñËq®Ûhn]qt¤mb{ÝKe7òY9jÆÛa+";
      int var7 = "ºo2\u008f,@Mj\u000f!<F£4:\u001dy¡\u0002ý\n\u0086ï2§ÜZ\u000fî\u009b¯TÖìR\u0088Ä\u0089Ö-K\u0082à§\u0083ç\r;neOb¶\u000fáQ\u0085àJg\u0095¸_p«âNR\u0002\u0005\u00833\u0086©²\u001fïhoÅ+DþxkUPð¥Éæ\u001a½²·ñ\u009e\u0016êÌ©Ê@\u001e±bê\tDæÑ×74¥Ó\u0015)L)z+\u0005\u008e\b\u000fñß.-Ogµ\u0090ñËq®Ûhn]qt¤mb{ÝKe7òY9jÆÛa+"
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
                     i = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u00163GØ>\u009e¢\u001e\u001bßÔ\u0005¼ÀßQ";
                  var7 = "\u00163GØ>\u009e¢\u001e\u001bßÔ\u0005¼ÀßQ".length();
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

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15250;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      Object[] var9 = (Object[])q.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            q.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/An", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/An" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
