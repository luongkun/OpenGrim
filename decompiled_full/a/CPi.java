package a;

public non-sealed class CPi implements yj {
   private final double B;

   CPi(double var1) {
      this.B = var1;
   }

   @Override
   public double m(double var1) {
      return var1 * var1 * ((this.B + 1.0) * var1 - this.B);
   }

   @Override
   public double r(double var1) {
      return 3.0 * (this.B + 1.0) * var1 * var1 - 2.0 * this.B * var1;
   }
}
