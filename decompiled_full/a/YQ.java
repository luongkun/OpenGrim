package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;

public class YQ extends Jn {
   private final SI s;
   private boolean t;
   private int D;
   private boolean X;
   private static final long a = odd.Xx(MethodHandles.lookup().lookupClass());
   private static final long b;

   public YQ(SI var1) {
      this.s = var1;
   }

   public void n() {
      long var1 = a ^ 94573171015905L;
      this.t = (boolean)((int)b);
   }

   public void J(int var1, boolean var2) {
      this.D = var1;
      this.X = var2;
   }

   @Generated
   public SI A() {
      return this.s;
   }

   @Generated
   public boolean B() {
      return this.t;
   }

   @Generated
   public int I() {
      return this.D;
   }

   @Generated
   public boolean c() {
      return this.X;
   }

   static {
      long var0 = a ^ 122031474445257L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -5877787698895622836L;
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
}
