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

public class OW {
   static final int m;
   private static final int N;
   private static final int I;
   private static final int c;
   private static final int W;
   private static final int X;
   private static final int t;
   private static final int A;
   private static final int S;
   private static final int p;
   private final float Y;
   private final float U;
   private final float v;
   private final float h;
   private final float P;
   private final float f;
   private final float J;
   private final float s;
   private final float F;
   private static final long a = odd.Hs(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   public OW(float[] var1) {
      long var2 = a ^ 72446827541110L;
      super();
      this.P = var1[0];
      this.f = var1[1];
      this.J = var1[2];
      this.s = var1[3];
      this.F = var1[4];
      this.Y = var1[5];
      this.v = var1[a<"q">(30227, 2663224145585048451L ^ var2)];
      this.U = var1[a<"q">(17239, 1369604344644583108L ^ var2)];
      this.h = var1[a<"q">(21459, 6925157291369016900L ^ var2)];
   }

   public float S(float var1) {
      return this.P * var1;
   }

   @Generated
   public float J() {
      return this.Y;
   }

   @Generated
   public float G() {
      return this.U;
   }

   @Generated
   public float c() {
      return this.v;
   }

   @Generated
   public float D() {
      return this.h;
   }

   @Generated
   public float X() {
      return this.P;
   }

   @Generated
   public float Q() {
      return this.f;
   }

   @Generated
   public float w() {
      return this.J;
   }

   @Generated
   public float y() {
      return this.s;
   }

   @Generated
   public float r() {
      return this.F;
   }

   static {
      long var0 = a ^ 16858866461777L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[13];
      int var5 = 0;
      String var6 = "\u0090\u009b[\u0000«b6¬\u009a\u0010!ô\u000eR.«ø]h\u009c¢{\u008fÇ\u001c\u0080øë\u0007èÌäT³c\\\u0087\u0001\\¨;¬\\[\nÅ×¤#ê\u0082'°\u0002\u00ad\u009e¤\f\\Õ\u0015rh&K6T6H6;(9qyêk\u0089l\u0018\u0087\u000f*Ó¿?\u0018\u0010";
      int var7 = "\u0090\u009b[\u0000«b6¬\u009a\u0010!ô\u000eR.«ø]h\u009c¢{\u008fÇ\u001c\u0080øë\u0007èÌäT³c\\\u0087\u0001\\¨;¬\\[\nÅ×¤#ê\u0082'°\u0002\u00ad\u009e¤\f\\Õ\u0015rh&K6T6H6;(9qyêk\u0089l\u0018\u0087\u000f*Ó¿?\u0018\u0010"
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
                     d = new ConcurrentHashMap();
                     p = a<"q">(18697, var0 ^ 6567610278412626614L);
                     N = a<"q">(6967, var0 ^ 2119791443878410383L);
                     c = a<"q">(26317, var0 ^ 4862447045460034932L);
                     t = a<"q">(27734, var0 ^ 3980063241846951917L);
                     A = a<"q">(32469, var0 ^ 5538250499071221091L);
                     I = a<"q">(31186, var0 ^ 4894674734570707564L);
                     S = a<"q">(5982, var0 ^ 2838054556038919403L);
                     m = a<"q">(14840, var0 ^ 2767716868695677506L);
                     W = a<"q">(5587, var0 ^ 7971767799034869359L);
                     X = a<"q">(1276, var0 ^ 8200933775958107969L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "Y\u001b\u009eYÞ=êwVX\u0004«\u0083wS×";
                  var7 = "Y\u001b\u009eYÞ=êwVX\u0004«\u0083wS×".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9804;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/OW", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/OW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
