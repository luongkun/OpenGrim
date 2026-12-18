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

public class A3 extends AI {
   private final bZ A;
   private final ri n;
   private final ri Q;
   private final bJ e;
   private static final long a = odd.HD(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] d;
   private static final ConcurrentMap i;
   private static final Map j;

   public A3(xr var1) {
      long var2 = a ^ 81467199721519L;
      super(
         var1,
         N9.N(
            new int[]{
               b<"m">(2043, 2362856615099827355L ^ var2),
               b<"m">(3539, 6038512453193502398L ^ var2),
               b<"m">(9177, 4335817930882883765L ^ var2),
               b<"m">(27785, 6335141593165983743L ^ var2),
               b<"m">(14983, 6312700028779313654L ^ var2)
            }
         )
      );
      this.A = new bZ(
         N9.N(
            new int[]{
               b<"m">(19639, 8950948129513230301L ^ var2),
               b<"m">(17279, 5102495319641931784L ^ var2),
               b<"m">(3439, 8122466659687337473L ^ var2),
               b<"m">(14983, 6312700028779313654L ^ var2)
            }
         )
      );
      bZ var10003 = this.A;
      int[] var10004 = new int[b<"m">(21058, 873723951718945057L ^ var2)];
      var10004[0] = b<"m">(24880, 7743757794104894016L ^ var2);
      var10004[1] = b<"m">(11859, 8681863697503563058L ^ var2);
      var10004[2] = b<"m">(31684, 6027649942563322018L ^ var2);
      var10004[3] = b<"m">(3539, 6038512453193502398L ^ var2);
      var10004[4] = b<"m">(9177, 4335817930882883765L ^ var2);
      var10004[5] = b<"m">(3439, 8122466659687337473L ^ var2);
      this.n = new ri(var10003, N9.N(var10004)).a();
      var10003 = this.A;
      var10004 = new int[b<"m">(14359, 2392557788567092080L ^ var2)];
      var10004[0] = b<"m">(22561, 1179602474453261123L ^ var2);
      var10004[1] = b<"m">(4062, 8729673615294631098L ^ var2);
      var10004[2] = b<"m">(13966, 838726612999321082L ^ var2);
      var10004[3] = b<"m">(1526, 1298650857776809630L ^ var2);
      var10004[4] = b<"m">(23822, 1886957558518799996L ^ var2);
      var10004[5] = b<"m">(3539, 6038512453193502398L ^ var2);
      var10004[b<"m">(21058, 873723951718945057L ^ var2)] = b<"m">(19159, 7641212610643085758L ^ var2);
      var10004[b<"m">(9777, 46302228161602900L ^ var2)] = b<"m">(14983, 6312700028779313654L ^ var2);
      this.Q = new ri(var10003, N9.N(var10004));
      int[] var5 = new int[b<"m">(14359, 2392557788567092080L ^ var2)];
      var5[0] = b<"m">(8541, 3967803470695539246L ^ var2);
      var5[1] = b<"m">(4062, 8729673615294631098L ^ var2);
      var5[2] = b<"m">(15485, 3747455375337701138L ^ var2);
      var5[3] = b<"m">(19159, 7641212610643085758L ^ var2);
      var5[4] = b<"m">(3539, 6038512453193502398L ^ var2);
      var5[5] = b<"m">(9177, 4335817930882883765L ^ var2);
      var5[b<"m">(21058, 873723951718945057L ^ var2)] = b<"m">(6384, 2811857002990148507L ^ var2);
      var5[b<"m">(9777, 46302228161602900L ^ var2)] = b<"m">(14983, 6312700028779313654L ^ var2);
      this.e = new bJ(N9.N(var5)).O(0.01).E(1.5).S(6.0).h(3.0, 3.0).E(c);
      this.u(this.A, this.e);
   }

   @Generated
   public bZ U() {
      return this.A;
   }

   @Generated
   public ri U() {
      return this.n;
   }

   @Generated
   public ri T() {
      return this.Q;
   }

   @Generated
   public bJ n() {
      return this.e;
   }

   static {
      long var11 = a ^ 67391181085279L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("¶uÒ£\u0080YúÎ".getBytes("ISO-8859-1"));
      String var22 = b(var15).intern();
      int var10001 = -1;
      c = var22;
      j = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[23];
      int var3 = 0;
      String var4 = "í\u0004ð\u0005Âåz\u0003\u00ad\u0089nl®àXøIÂÖ-\u008dF¦ö\u009531^\u0015\u008bIGê\u0089°\u001bOñ¼\u008eÑA\u008cp5F*,\u008f\u0011÷\u008f7 pB~êAìQ§Ù:ÑaÈIEn\u0006»\u0011Çí\u0081V\u0090Ô\u000f£¨\u0094\u0094\u0006\u0082O\u0085\u001e*9\u0094sÄ º¼!X\u009e,?\u0080cú®éQ!ºýÜ\u001b>\b¶£T\u0099\u0086²Ëd\u00962\u001aÌ7¬©\u0086<åg7\u00ad\"&WÆØ\u001e\u0086¶\u008a\\ý{\u0098U±¦8_\u0090\"»\u0082\u0084®çah\u008b¥\u008e\u0098+";
      int var5 = "í\u0004ð\u0005Âåz\u0003\u00ad\u0089nl®àXøIÂÖ-\u008dF¦ö\u009531^\u0015\u008bIGê\u0089°\u001bOñ¼\u008eÑA\u008cp5F*,\u008f\u0011÷\u008f7 pB~êAìQ§Ù:ÑaÈIEn\u0006»\u0011Çí\u0081V\u0090Ô\u000f£¨\u0094\u0094\u0006\u0082O\u0085\u001e*9\u0094sÄ º¼!X\u009e,?\u0080cú®éQ!ºýÜ\u001b>\b¶£T\u0099\u0086²Ëd\u00962\u001aÌ7¬©\u0086<åg7\u00ad\"&WÆØ\u001e\u0086¶\u008a\\ý{\u0098U±¦8_\u0090\"»\u0082\u0084®çah\u008b¥\u008e\u0098+"
         .length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
            byte[] var10 = var0.doFinal(
               new byte[]{
                  (byte)(var8 >>> 56),
                  (byte)(var8 >>> 48),
                  (byte)(var8 >>> 40),
                  (byte)(var8 >>> 32),
                  (byte)(var8 >>> 24),
                  (byte)(var8 >>> 16),
                  (byte)(var8 >>> 8),
                  (byte)var8
               }
            );
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     d = var6;
                     i = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "ú\u0097\u0085Ãhè_0\u0082àD!\u0093å-\u0010";
                  var5 = "ú\u0097\u0085Ãhè_0\u0082àD!\u0093å-\u0010".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static String b(byte[] var0) {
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31076;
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/A3", var15);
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
         throw new RuntimeException("a/A3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
