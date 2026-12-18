package a;

public record D0(double qv, double q2) {
   private static final String P = "left";
   private static final String X = "right";
   public static final D0 S = new D0(0.0, 0.0);

   public D0 A(double var1) {
      return new D0(var1, this.q2);
   }

   public D0 F(double var1) {
      return new D0(this.qv, var1);
   }

   public boolean q(double var1) {
      return var1 >= this.qv && var1 <= this.q2;
   }

   public double qo() {
      return (this.qv + this.q2) / 2.0;
   }

   public double n(int var1) {
      return var1 == 0 ? this.qv : this.q2;
   }

   public C0E d() {
      C0E var1 = new C0E();
      var1.n("left", this.qv);
      var1.n("right", this.q2);
      return var1;
   }

   public D0 A(CJQ var1) {
      double var2 = this.qv;
      double var4 = this.q2;
      if (var1.G()) {
         CJG var6 = var1.n();
         if (!var6.t()) {
            var2 = var6.F(0).b();
         }

         if (var6.G() > 1) {
            var4 = var6.F(1).b();
         }
      } else {
         C0E var7 = var1.e();
         if (var7.M("left")) {
            var2 = var7.k("left").b();
         }

         if (var7.M("right")) {
            var4 = var7.k("right").b();
         }
      }

      return new D0(var2, var4);
   }
}
