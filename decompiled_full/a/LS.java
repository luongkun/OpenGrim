package a;

public record LS(double Xz, double XQ, double Xu, double Xl) {
   public LS(double Xz, double XQ, double Xu, double Xl) {
      if (Double.isFinite(Xz) && Double.isFinite(XQ) && Double.isFinite(Xu) && Double.isFinite(Xl)) {
         this.Xz = Xz;
         this.XQ = XQ;
         this.Xu = Xu;
         this.Xl = Xl;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }

   LS B() {
      return new LS(-this.Xl, -this.Xu, -this.XQ, -this.Xz);
   }
}
