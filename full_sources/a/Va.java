package a;

import java.lang.invoke.MethodHandles;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

class Va {
   private final String u;
   private CJM P = CJM.m;
   private @Nullable a5 c;
   private @Nullable KV S;
   private @Nullable dz W;
   private @Nullable String a;
   private CPx F = CPx.e().L();
   private List<String> g = List.of();
   private boolean D;
   private @Nullable RX w;
   private static final long b = odd.Xr(MethodHandles.lookup().lookupClass());
   private static final long d;

   private Va(String var1) {
      this.u = var1;
   }

   private Va H(Object[] var1) {
      this.P = (CJM)var1[0];
      return this;
   }

   private Va I(Object[] var1) {
      this.c = (a5)var1[0];
      this.S = (KV)var1[1];
      return this;
   }

   private Va f(Object[] var1) {
      this.W = (dz)var1[0];
      return this;
   }

   private Va p(Object[] var1) {
      this.a = (String)var1[0];
      return this;
   }

   private Va q(Object[] var1) {
      this.F = (CPx)var1[0];
      return this;
   }

   private Va v(Object... var1) {
      this.g = List.of((String[])var1[0]);
      return this;
   }

   private Va R(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      this.D = (boolean)((int)d);
      return this;
   }

   private Va m(Object[] var1) {
      this.w = (RX)var1[0];
      return this;
   }

   static {
      long var0 = b ^ 137718163721153L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -2613656279061350934L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      d = var7;
   }
}
