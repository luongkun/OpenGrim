package a;

public record om(ls WP, Gz If) {
   public static om I(float[] var0) {
      if (var0 != null && var0.length >= 2) {
         double var1 = var0[0];
         double var3 = var0[1];
         double var5 = var1;
         double var7 = var3;

         for (byte var9 = 2; var9 < var0.length; var9 += 2) {
            var1 = Math.min(var1, var0[var9]);
            var3 = Math.min(var3, var0[var9 + 1]);
            var5 = Math.max(var5, var0[var9]);
            var7 = Math.max(var7, var0[var9 + 1]);
         }

         double var18 = var5 - var1;
         double var11 = var7 - var3;
         double var13 = var18 > 1.0E-12 ? 1.0 / var18 : 0.0;
         double var15 = var11 > 1.0E-12 ? 1.0 / var11 : 0.0;
         Gz var17 = new Gz(var13, 0.0, var18 > 1.0E-12 ? -var1 * var13 : 0.5, 0.0, var15, var11 > 1.0E-12 ? -var3 * var15 : 0.5);
         return new om(ls.G(var18 > 1.0E-12 ? var18 : 1.0, var11 > 1.0E-12 ? var11 : 1.0), var17);
      } else {
         return new om(ls.G(1.0, 1.0), Gz.G);
      }
   }
}
