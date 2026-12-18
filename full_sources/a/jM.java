package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class jM {
   private Kk N;
   private Fw r;
   private boolean y;
   private boolean F;
   private static final long a = odd.ds(MethodHandles.lookup().lookupClass());
   private static final long b;

   public jM() {
      long var1 = a ^ 109236176341610L;
      super();
      this.N = Kk.V;
      this.r = Fw.a;
      this.y = (boolean)((int)b);
      this.F = (boolean)((int)b);
   }

   public jM N(Kk var1) {
      this.N = var1;
      return this;
   }

   public jM m(boolean var1) {
      jM var10000;
      Fw var10001;
      label16: {
         try {
            var10000 = this;
            if (var1) {
               var10001 = Fw.a;
               break label16;
            }
         } catch (Pl var2) {
            throw a(var2);
         }

         var10001 = Fw.s;
      }

      var10000.r = var10001;
      return this;
   }

   public jM T(Fw var1) {
      this.r = var1;
      return this;
   }

   public jM g(boolean var1) {
      this.y = var1;
      return this;
   }

   public jM X(boolean var1) {
      this.F = var1;
      return this;
   }

   public CPx L() {
      return new CPx(this);
   }

   static {
      long var0 = a ^ 122295537338960L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 8137396750822353939L;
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
      b = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
   }
}
