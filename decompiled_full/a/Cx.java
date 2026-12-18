package a;

public record Cx(double dJ, double dh, double dk, double dd, double d8, double dD, double dN, double dV, double d9) {
   public static Cx e(double var0, double var2, double var4) {
      return new Cx(var0, 0.0, 0.0, 0.0, var2, 0.0, 0.0, 0.0, var4);
   }

   public Cx m(Cx var1) {
      return new Cx(
         this.dJ * var1.dJ + this.dh * var1.dd + this.dk * var1.dN,
         this.dJ * var1.dh + this.dh * var1.d8 + this.dk * var1.dV,
         this.dJ * var1.dk + this.dh * var1.dD + this.dk * var1.d9,
         this.dd * var1.dJ + this.d8 * var1.dd + this.dD * var1.dN,
         this.dd * var1.dh + this.d8 * var1.d8 + this.dD * var1.dV,
         this.dd * var1.dk + this.d8 * var1.dD + this.dD * var1.d9,
         this.dN * var1.dJ + this.dV * var1.dd + this.d9 * var1.dN,
         this.dN * var1.dh + this.dV * var1.d8 + this.d9 * var1.dV,
         this.dN * var1.dk + this.dV * var1.dD + this.d9 * var1.d9
      );
   }

   public Cx O() {
      return new Cx(this.dJ, this.dd, this.dN, this.dh, this.d8, this.dV, this.dk, this.dD, this.d9);
   }

   public Cx z() {
      return new Cx(
         this.d8 * this.d9 - this.dD * this.dV,
         this.dk * this.dV - this.dh * this.d9,
         this.dh * this.dD - this.dk * this.d8,
         this.dD * this.dN - this.dd * this.d9,
         this.dJ * this.d9 - this.dk * this.dN,
         this.dk * this.dd - this.dJ * this.dD,
         this.dd * this.dV - this.d8 * this.dN,
         this.dh * this.dN - this.dJ * this.dV,
         this.dJ * this.d8 - this.dh * this.dd
      );
   }

   public double d5() {
      return this.dJ * (this.d8 * this.d9 - this.dD * this.dV)
         - this.dh * (this.dd * this.d9 - this.dD * this.dN)
         + this.dk * (this.dd * this.dV - this.d8 * this.dN);
   }
}
