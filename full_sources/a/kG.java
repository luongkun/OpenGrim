package a;

public record kG(double mv, double m2, double mD) {
   public static final kG S = new kG(-Double.MAX_VALUE, Double.MAX_VALUE, 0.0);

   public kG(double mv, double m2, double mD) {
      mD = Math.max(0.0, mD);
      this.mv = mv;
      this.m2 = m2;
      this.mD = mD;
   }

   public kG X(double var1) {
      return new kG(var1, this.m2, this.mD);
   }

   public kG y(double var1) {
      return new kG(this.mv, var1, this.mD);
   }

   public kG h(double var1) {
      return new kG(this.mv, this.m2, var1);
   }

   public double t(double var1) {
      return Math.clamp(var1, Math.min(this.mv, this.m2), Math.max(this.mv, this.m2));
   }

   public double U(double var1) {
      double var3 = this.t(var1);
      return this.mD > 0.0 ? this.t(Math.round(var3 / this.mD) * this.mD) : var3;
   }
}
