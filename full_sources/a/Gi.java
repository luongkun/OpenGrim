package a;

import org.jspecify.annotations.Nullable;

public class Gi {
   private iC A;
   private tQ a;
   private double D;
   private double o;
   private double p;
   private double S;
   private float k;
   private float g;
   private @Nullable CNw Q;
   private double v;
   private double Y;
   private long s;

   public Gi F(iC var1, CNw var2, tQ var3) {
      this.U(new Object[]{var1, var3});
      this.D = var2.T(0);
      this.o = var2.K(0);
      this.p = var2.m(0);
      this.S = var2.R(0);
      this.Q = null;
      return this;
   }

   public Gi X(iC var1, CNw var2, double var3, double var5, tQ var7) {
      this.U(new Object[]{var1, var7});
      this.Q = var2;
      this.v = var3;
      this.Y = var5;
      return this;
   }

   public Gi Z(float var1, float var2) {
      this.k = var1;
      this.g = var2;
      return this;
   }

   private void U(Object[] var1) {
      this.s++;
      this.A = (iC)var1[0];
      this.a = (tQ)var1[1];
      this.k = Float.NaN;
      this.g = Float.NaN;
   }

   long g(Object[] var1) {
      return this.s;
   }

   iC d(Object[] var1) {
      return this.A;
   }

   tQ N(Object[] var1) {
      return this.a;
   }

   double D(Object[] var1) {
      return this.D;
   }

   double U(Object[] var1) {
      return this.o;
   }

   double C(Object[] var1) {
      return this.p;
   }

   double L(Object[] var1) {
      return this.S;
   }

   float O(Object[] var1) {
      return this.k;
   }

   float i(Object[] var1) {
      return this.g;
   }

   @Nullable CNw H(Object[] var1) {
      return this.Q;
   }

   double u(Object[] var1) {
      return this.v;
   }

   double V(Object[] var1) {
      return this.Y;
   }
}
