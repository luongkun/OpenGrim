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

public class Am extends AI {
   private final AG w;
   private final bN z;
   private final bN R;
   private final bN Z;
   private final bN a;
   private final bN T;
   private final bN Y;
   private static final long c = odd.iE(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map i = new HashMap(13);

   public Am(xr var1) {
      long var2 = c ^ 22239506655550L;
      super(
         var1,
         N9.N(
            new int[]{
               b<"h">(11918, 2210163459207475998L ^ var2),
               b<"h">(28829, 7750114120186391832L ^ var2),
               b<"h">(4961, 2215712925623422707L ^ var2),
               b<"h">(27491, 5998791572999501556L ^ var2),
               b<"h">(16030, 158574288801637127L ^ var2)
            }
         )
      );
      this.w = new AG(
            N9.N(
               new int[]{
                  b<"h">(25346, 4537663864188862105L ^ var2),
                  b<"h">(31702, 9071322668439725644L ^ var2),
                  b<"h">(28829, 7750114120186391832L ^ var2),
                  b<"h">(31702, 9071322668439725644L ^ var2),
                  b<"h">(7578, 389137066258300940L ^ var2)
               }
            )
         )
         .w(C0b.S(_P.y().e().z()));
      int[] var10003 = new int[b<"h">(26931, 4615425908953838780L ^ var2)];
      var10003[0] = b<"h">(31854, 5849670045071335935L ^ var2);
      var10003[1] = b<"h">(28829, 7750114120186391832L ^ var2);
      var10003[2] = b<"h">(31702, 9071322668439725644L ^ var2);
      var10003[3] = b<"h">(31702, 9071322668439725644L ^ var2);
      var10003[4] = b<"h">(27491, 5998791572999501556L ^ var2);
      var10003[5] = b<"h">(25891, 4928675527413561513L ^ var2);
      var10003[b<"h">(10594, 8171741300257273086L ^ var2)] = b<"h">(24250, 125398582778413861L ^ var2);
      var10003[b<"h">(6206, 3372075650617017751L ^ var2)] = b<"h">(24386, 4728657957576000218L ^ var2);
      var10003[b<"h">(9476, 5183392186175928460L ^ var2)] = b<"h">(29230, 5883162821629505454L ^ var2);
      var10003[b<"h">(3325, 8773428888236003708L ^ var2)] = b<"h">(16030, 158574288801637127L ^ var2);
      this.z = new bN(N9.N(var10003)).N(0.05).j(0.05).B(1.0).F(1.0);
      var10003 = new int[b<"h">(31590, 3417905654099404523L ^ var2)];
      var10003[0] = b<"h">(31854, 5849670045071335935L ^ var2);
      var10003[1] = b<"h">(28829, 7750114120186391832L ^ var2);
      var10003[2] = b<"h">(31702, 9071322668439725644L ^ var2);
      var10003[3] = b<"h">(31702, 9071322668439725644L ^ var2);
      var10003[4] = b<"h">(27491, 5998791572999501556L ^ var2);
      var10003[5] = b<"h">(25891, 4928675527413561513L ^ var2);
      var10003[b<"h">(10594, 8171741300257273086L ^ var2)] = b<"h">(24296, 1603825719400055669L ^ var2);
      var10003[b<"h">(6206, 3372075650617017751L ^ var2)] = b<"h">(9471, 65748006110509428L ^ var2);
      var10003[b<"h">(9476, 5183392186175928460L ^ var2)] = b<"h">(14403, 252283679682405831L ^ var2);
      var10003[b<"h">(3325, 8773428888236003708L ^ var2)] = b<"h">(16030, 158574288801637127L ^ var2);
      var10003[b<"h">(26931, 4615425908953838780L ^ var2)] = b<"h">(9471, 65748006110509428L ^ var2);
      var10003[b<"h">(31433, 1176289795452856128L ^ var2)] = b<"h">(14511, 1387254302031717676L ^ var2);
      var10003[b<"h">(14824, 6517761485558162532L ^ var2)] = b<"h">(24386, 4728657957576000218L ^ var2);
      var10003[b<"h">(1820, 8957424837976889992L ^ var2)] = b<"h">(14403, 252283679682405831L ^ var2);
      var10003[b<"h">(22912, 2461531152967975955L ^ var2)] = b<"h">(19250, 6911025518634817200L ^ var2);
      this.R = new bN(N9.N(var10003)).N(0.1).j(0.5).B(4.0).F(0.5);
      var10003 = new int[b<"h">(26931, 4615425908953838780L ^ var2)];
      var10003[0] = b<"h">(12070, 7314228550603125390L ^ var2);
      var10003[1] = b<"h">(24386, 4728657957576000218L ^ var2);
      var10003[2] = b<"h">(14511, 1387254302031717676L ^ var2);
      var10003[3] = b<"h">(16030, 158574288801637127L ^ var2);
      var10003[4] = b<"h">(25891, 4928675527413561513L ^ var2);
      var10003[5] = b<"h">(24250, 125398582778413861L ^ var2);
      var10003[b<"h">(10594, 8171741300257273086L ^ var2)] = b<"h">(30205, 1233154238790592611L ^ var2);
      var10003[b<"h">(6206, 3372075650617017751L ^ var2)] = b<"h">(16030, 158574288801637127L ^ var2);
      var10003[b<"h">(9476, 5183392186175928460L ^ var2)] = b<"h">(16030, 158574288801637127L ^ var2);
      var10003[b<"h">(3325, 8773428888236003708L ^ var2)] = b<"h">(11693, 9125108459293454378L ^ var2);
      this.Z = new bN(N9.N(var10003)).N(0.1).j(0.5).B(1.0).F(0.9);
      var10003 = new int[b<"h">(10594, 8171741300257273086L ^ var2)];
      var10003[0] = b<"h">(6456, 2805430710503113901L ^ var2);
      var10003[1] = b<"h">(31702, 9071322668439725644L ^ var2);
      var10003[2] = b<"h">(5169, 7554918047197104567L ^ var2);
      var10003[3] = b<"h">(5169, 7554918047197104567L ^ var2);
      var10003[4] = b<"h">(28829, 7750114120186391832L ^ var2);
      var10003[5] = b<"h">(16030, 158574288801637127L ^ var2);
      this.a = new bN(N9.N(var10003)).N(0.1).j(0.0).B(5.0).F(5.0);
      var10003 = new int[b<"h">(3325, 8773428888236003708L ^ var2)];
      var10003[0] = b<"h">(11918, 2210163459207475998L ^ var2);
      var10003[1] = b<"h">(4961, 2215712925623422707L ^ var2);
      var10003[2] = b<"h">(11693, 9125108459293454378L ^ var2);
      var10003[3] = b<"h">(16030, 158574288801637127L ^ var2);
      var10003[4] = b<"h">(25891, 4928675527413561513L ^ var2);
      var10003[5] = b<"h">(12070, 7314228550603125390L ^ var2);
      var10003[b<"h">(10594, 8171741300257273086L ^ var2)] = b<"h">(4961, 2215712925623422707L ^ var2);
      var10003[b<"h">(6206, 3372075650617017751L ^ var2)] = b<"h">(14403, 252283679682405831L ^ var2);
      var10003[b<"h">(9476, 5183392186175928460L ^ var2)] = b<"h">(16030, 158574288801637127L ^ var2);
      this.T = new bN(N9.N(var10003)).N(1.0).j(0.0).B(80.0).F(80.0);
      var10003 = new int[b<"h">(3325, 8773428888236003708L ^ var2)];
      var10003[0] = b<"h">(14074, 3283216145041206132L ^ var2);
      var10003[1] = b<"h">(16030, 158574288801637127L ^ var2);
      var10003[2] = b<"h">(4961, 2215712925623422707L ^ var2);
      var10003[3] = b<"h">(14403, 252283679682405831L ^ var2);
      var10003[4] = b<"h">(25891, 4928675527413561513L ^ var2);
      var10003[5] = b<"h">(14074, 3283216145041206132L ^ var2);
      var10003[b<"h">(10594, 8171741300257273086L ^ var2)] = b<"h">(4961, 2215712925623422707L ^ var2);
      var10003[b<"h">(6206, 3372075650617017751L ^ var2)] = b<"h">(29230, 5883162821629505454L ^ var2);
      var10003[b<"h">(9476, 5183392186175928460L ^ var2)] = b<"h">(16030, 158574288801637127L ^ var2);
      this.Y = new bN(N9.N(var10003)).N(1.0).j(0.0).B(100.0).F(100.0);
      AY[] var10001 = new AY[b<"h">(6206, 3372075650617017751L ^ var2)];
      var10001[0] = this.w;
      var10001[1] = this.z;
      var10001[2] = this.R;
      var10001[3] = this.Z;
      var10001[4] = this.a;
      var10001[5] = this.T;
      var10001[b<"h">(10594, 8171741300257273086L ^ var2)] = this.Y;
      this.u(var10001);
   }

   public void q(a9 var1, int var2) {
      ia.N().z().M(var1, new EO(this.w.C(), this.z.O(), this.Z.O(), this.a.O(), this.T.O(), this.Y.O(), this.R.O(), var2));
   }

   @Generated
   public AG I() {
      return this.w;
   }

   @Generated
   public bN x() {
      return this.z;
   }

   @Generated
   public bN P() {
      return this.R;
   }

   @Generated
   public bN d() {
      return this.Z;
   }

   @Generated
   public bN B() {
      return this.a;
   }

   @Generated
   public bN z() {
      return this.T;
   }

   @Generated
   public bN o() {
      return this.Y;
   }

   static {
      long var0 = c ^ 72859429881659L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[34];
      int var5 = 0;
      String var6 = ";¥a¢ÝM) P\b\u0085p\f®:u\u00ad\u0099)>\u001d:\\\u0087{ªÐA#\tu\u0000\u0004u\u0014Ðä&\u007f\u0018¨\u0001\u00190¥\u0093±\u001c8\u0000ëqp\u0004tÇÍ=\u000beáB\u001eÅ'´ÉêMo']ê\u0093\u0087f\u0017\u001c\u000fÝÑp®o\u008a;stk\u007fË'Úè&\u0096Ï©\u0085â\u0099^u\u008eÀõ®ó\u000bËF© qÛ\u0013\r\u0083\u0080Z«+'«Þö\nÅ\u0018©Äi\u007fì\u0014KÔRÞ\u001bG\u0001ã\u0002 \u0015(\u0093\u0011$éïÚgN+ËDÊ3Ê\u008cpÞ!3JÏ¤SÚ£>Ë\u0092\u009cÿs\u001a\u0099~;sã>}\u001c±Y\u0088\u0001ç&ô§} \u0015^l`Éäþ«v7E¦+\u001bvo\\\u0010ï\u0002\u000elº/Io3²øC\u008c\u000fßnM8¼Ýznéû\u001aá|ÁEZB\u001aª%x¼\u00aduO\u0094\u008a";
      int var7 = ";¥a¢ÝM) P\b\u0085p\f®:u\u00ad\u0099)>\u001d:\\\u0087{ªÐA#\tu\u0000\u0004u\u0014Ðä&\u007f\u0018¨\u0001\u00190¥\u0093±\u001c8\u0000ëqp\u0004tÇÍ=\u000beáB\u001eÅ'´ÉêMo']ê\u0093\u0087f\u0017\u001c\u000fÝÑp®o\u008a;stk\u007fË'Úè&\u0096Ï©\u0085â\u0099^u\u008eÀõ®ó\u000bËF© qÛ\u0013\r\u0083\u0080Z«+'«Þö\nÅ\u0018©Äi\u007fì\u0014KÔRÞ\u001bG\u0001ã\u0002 \u0015(\u0093\u0011$éïÚgN+ËDÊ3Ê\u008cpÞ!3JÏ¤SÚ£>Ë\u0092\u009cÿs\u001a\u0099~;sã>}\u001c±Y\u0088\u0001ç&ô§} \u0015^l`Éäþ«v7E¦+\u001bvo\\\u0010ï\u0002\u000elº/Io3²øC\u008c\u000fßnM8¼Ýznéû\u001aá|ÁEZB\u001aª%x¼\u00aduO\u0094\u008a"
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
                     e = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ï»¿\u0080\u0090\u0006*\u0092|îa`@\\\u0086¡";
                  var7 = "ï»¿\u0080\u0090\u0006*\u0092|îa`@\\\u0086¡".length();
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14442;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
         throw new RuntimeException("a/Am", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Am" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
