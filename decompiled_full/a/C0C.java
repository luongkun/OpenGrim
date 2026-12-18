package a;

public non-sealed class C0C implements yj {
   private static final double R = Math.log(2.0);

   @Override
   public double m(double var1) {
      return Math.pow(2.0, 10.0 * var1 - 10.0);
   }

   @Override
   public double r(double var1) {
      return 10.0 * R * Math.pow(2.0, 10.0 * var1 - 10.0);
   }
}
