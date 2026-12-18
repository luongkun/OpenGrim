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

public class CJX {
   private final double[] G;
   private X L;
   private int m;
   private int E;
   private boolean A;
   private int M;
   private int p;
   private static final long a = odd.Tu(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);

   public CJX() {
      long var1 = a ^ 121218882823418L;
      super();
      this.G = new double[a<"v">(6576, 6062948274763427997L ^ var1)];
      this.E = a<"v">(31167, 3417819200509513886L ^ var1);
   }

   public void m(X var1, double var2, double var4, double var6, double var8) {
      this.L = var1;
      this.G[2] = var2;
      this.G[3] = var4;
      this.G[4] = var6;
      this.G[5] = var8;
   }

   public void P(int var1) {
      this.m = var1;
   }

   public void S(float var1, double var2) {
      this.G[0] = var1;
      this.G[1] = var2;
   }

   public void X(double var1, double var3, double var5) {
      long var7 = a ^ 123386646672936L;
      this.G[a<"v">(11068, 8612345278894969024L ^ var7)] = var1;
      this.G[a<"v">(7439, 2167951785845532411L ^ var7)] = var3;
      this.G[a<"v">(30254, 611123315028184537L ^ var7)] = var5;
   }

   public void J() {
      long var1 = a ^ 98560820153004L;
      this.E = a<"v">(31167, 3417880174035664584L ^ var1);
   }

   public void I(int var1, double var2, double var4, double var6, double var8) {
      long var10 = a ^ 70075949482487L;
      this.E = var1;
      this.G[a<"v">(4038, 3986753698942583779L ^ var10)] = var2;
      this.G[a<"v">(22402, 4062235336659753901L ^ var10)] = var4;
      this.G[a<"v">(19567, 6117265877979021382L ^ var10)] = var6;
      this.G[a<"v">(118, 3539268175709506647L ^ var10)] = var8;
   }

   public void J(double var1, double var3, double var5, double var7, double var9, double var11) {
      long var13 = a ^ 106832039553878L;
      this.G[a<"v">(26954, 5384960248056664001L ^ var13)] = var1;
      this.G[a<"v">(2751, 4007868346568387642L ^ var13)] = var3;
      this.G[a<"v">(27241, 8544932140636130542L ^ var13)] = var5;
      this.G[a<"v">(20319, 1289097548864907728L ^ var13)] = var7;
      this.G[a<"v">(28042, 5454829427104959241L ^ var13)] = var9;
      this.G[a<"v">(8473, 7343961763928016789L ^ var13)] = var11;
   }

   public void X(boolean var1, double var2) {
      long var4 = a ^ 135582092290789L;
      this.A = var1;
      this.G[a<"v">(20648, 4023034291223541661L ^ var4)] = var2;
   }

   public void P(int var1, int var2) {
      this.M = var1;
      this.p = var2;
   }

   static {
      long var0 = a ^ 127025617656548L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[16];
      int var5 = 0;
      String var6 = "´D\u00877Ø\u0011§ë\u0098õ æÂTë§÷\u000f¬w\f¾alýð|f{\u0002hªË¥\u000f\u0005\bJ=Û\u0012\u0087S|²4K>Kö \u001d\u0015e\u008dÞ·\u0010\u0093Ñ°Â\u009fsõÚJÅ\u0097íùåÄQõ8û»@\u001aS°\u0012²Úßk£×Ò²-åÊnQ+)\u008c²74\u009d;·èp23ä\u008d\u008c";
      int var7 = "´D\u00877Ø\u0011§ë\u0098õ æÂTë§÷\u000f¬w\f¾alýð|f{\u0002hªË¥\u000f\u0005\bJ=Û\u0012\u0087S|²4K>Kö \u001d\u0015e\u008dÞ·\u0010\u0093Ñ°Â\u009fsõÚJÅ\u0097íùåÄQõ8û»@\u001aS°\u0012²Úßk£×Ò²-åÊnQ+)\u008c²74\u009d;·èp23ä\u008d\u008c"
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
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u0007\u0096t8ÄeÆ\u009267Ýù¬ò¤P";
                  var7 = "\u0007\u0096t8ÄeÆ\u009267Ýù¬ò¤P".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20420;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CJX", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/CJX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
