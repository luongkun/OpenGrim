package a;

public record KM(double xm, double x6, float BO, float B1) {
   public static final KM W = new KM(8.0, 96.0, 1.0F, 0.65F);
   public static final KM h = new KM(0.0, 1.0, 1.0F, 1.0F);

   public KM(double xm, double x6, float BO, float B1) {
      if (!(xm >= 0.0) || !(xm < Double.POSITIVE_INFINITY)) {
         throw new IllegalArgumentException((String)null);
      }

      if (!(x6 > xm) || !(x6 < Double.POSITIVE_INFINITY)) {
         throw new IllegalArgumentException((String)null);
      }

      if (BO > 0.0F && BO < Float.POSITIVE_INFINITY && B1 > 0.0F && B1 < Float.POSITIVE_INFINITY) {
         this.xm = xm;
         this.x6 = x6;
         this.BO = BO;
         this.B1 = B1;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }

   public float o(double var1) {
      if (!(var1 > this.xm)) {
         return this.BO;
      }

      float var3 = (float)Math.min(1.0, (var1 - this.xm) / (this.x6 - this.xm));
      float var4 = var3 * var3 * (3.0F - 2.0F * var3);
      return this.BO + (this.B1 - this.BO) * var4;
   }
}
