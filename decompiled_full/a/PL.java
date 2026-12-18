package a;

record PL(float Ww, float W3, float WR, float WZ, float WA, float Wz, float WC, float WI, float WH, float WM, float W9) {
   static PL C(wi var0) {
      float var1 = var0.D();
      float var2 = var1 * 2.25F;
      return new PL(var1, var2, (var2 - var1) / 2.0F, var1 * 0.6F, var1 * 0.9F, var1 * 0.5F, var1 * 0.75F, var1 * 1.4F, var1 * 1.6F, var1 * 0.25F, var1 * 0.2F);
   }

   float w(float var1, float var2) {
      float var3 = var2 > 0.0F ? this.Wz + var2 : 0.0F;
      return this.WA + var1 + var3 + this.WZ;
   }
}
