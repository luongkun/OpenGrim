package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum et {
   L,
   T,
   F;

   private final int V;
   private static final et[] O;

   et(int var3) {
      this.V = var3;
   }

   public int X() {
      return this.V;
   }

   private static et[] U(Object[] var0) {
      return new et[]{L, T, F};
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var16 = odd.Ur(MethodHandles.lookup().lookupClass()) ^ 29782316115034L;
      Cipher var8;
      Cipher var10000 = var8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var9 = 1; var9 < 8; var9++) {
         var10003[var9] = (byte)(var16 << var9 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[3];
      int var13 = 0;
      String var12 = "T>\u000e&\u0015£\nåóã=\u0002\u0010\\ÕÌ\u0010d\b\u009e\u008d\u00979PÁ>\u007f®|\u0006µâÒ\u0010Ê\u0082\u001b\u0016\u0013Ð\u001b\u0092ôA¢sn´go";
      int var14 = "T>\u000e&\u0015£\nåóã=\u0002\u0010\\ÕÌ\u0010d\b\u009e\u008d\u00979PÁ>\u007f®|\u0006µâÒ\u0010Ê\u0082\u001b\u0016\u0013Ð\u001b\u0092ôA¢sn´go"
         .length();
      char var11 = 16;
      int var10 = -1;

      while (true) {
         byte[] var15 = var8.doFinal(var12.substring(++var10, var10 + var11).getBytes("ISO-8859-1"));
         String var22 = a(var15).intern();
         byte var10001 = -1;
         var7[var13++] = var22;
         if ((var10 += var11) >= var14) {
            Cipher var2;
            var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var3 = 1; var3 < 8; var3++) {
               var10003[var3] = (byte)(var16 << var3 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var4 = -8416162484271275630L;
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
            long var25 = (var6[0] & 255L) << 56
               | (var6[1] & 255L) << 48
               | (var6[2] & 255L) << 40
               | (var6[3] & 255L) << 32
               | (var6[4] & 255L) << 24
               | (var6[5] & 255L) << 16
               | (var6[6] & 255L) << 8
               | var6[7] & 255L;
            var10001 = -1;
            long var0 = var25;
            L = new et((int)var0);
            T = new et(4);
            F = new et((int)var0);
            O = U(new Object[0]);
            return;
         }

         var11 = var12.charAt(var10);
      }
   }

   private static String a(byte[] var0) {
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
}
