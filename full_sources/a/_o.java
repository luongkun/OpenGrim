package a;

import java.lang.invoke.MethodHandles;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class _o extends _A<CEA> {
   public static final _o t;
   private static final long a = odd.VE(MethodHandles.lookup().lookupClass());
   private static final String b;

   private _o(long var1) {
      var1 = a ^ var1;
      super(new QR(b, List.of(), List.of()), CEA.class);
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean R(CEA var1, int var2) {
      throw this.k(var2, f9.q);
   }

   public int L(CEA var1, int var2) {
      throw this.k(var2, f9.K);
   }

   public float R(CEA var1, int var2) {
      throw this.k(var2, f9.g);
   }

   public CharSequence Q(CEA var1, int var2) {
      throw this.k(var2, f9.U);
   }

   public Object I(CEA var1, int var2) {
      throw this.k(var2, f9.B);
   }

   static {
      long var3 = a ^ 62147229500651L;
      long var5 = var3 ^ 32439961596307L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("\u0081:ÅU\u000f\u0018Øì\u0015M\u0012\"\u0091\u0014$=.?\u0095!\nl§\u0086".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var10001 = -1;
      b = var7;
      t = new _o(var5);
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
