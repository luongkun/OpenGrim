package a;

public record eT(double W5, double Wy, double WT, double Wo, boolean qw, Ls G_, double W6, double W2, Ov Dy) {
   public static final double a = 0.99F;
   public static final double e = 0.8F;
   public static final double O = 0.1F;

   public eT i(double var1) {
      return new eT(var1, this.Wy, this.WT, this.Wo, this.qw, this.G_, this.W6, this.W2, this.Dy);
   }

   public eT V(float var1) {
      return this.i(var1 * (float)this.W5);
   }
}
