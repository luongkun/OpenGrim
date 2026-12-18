package a;

import java.util.function.Consumer;

class CA implements Consumer<B7> {
   private iC x = new iC();
   private double F;
   private double m;
   private double r;
   private double M;
   private float W;
   private float e;
   private float K;
   private float N;
   private int u;

   private CA() {
   }

   CA h(Object[] var1) {
      this.x = (iC)var1[0];
      this.F = (Double)var1[1];
      this.m = (Double)var1[2];
      this.r = (Double)var1[3];
      this.M = (Double)var1[4];
      this.u = (Integer)var1[5];
      Object[] var10006 = new Object[]{null, null, null, 1.0F};
      var10006[2] = 1.0F;
      var10006[1] = 0.0F;
      var10006[0] = 0.0F;
      return this.A(var10006);
   }

   CA A(Object[] var1) {
      this.W = (Float)var1[0];
      this.e = (Float)var1[1];
      this.K = (Float)var1[2];
      this.N = (Float)var1[3];
      return this;
   }

   public void r(B7 var1) {
      Rw.a(var1, this.x, this.F, this.m, this.r, this.M, this.W, this.e, this.K, this.N, this.u);
   }
}
