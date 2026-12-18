package a;

public class Pt {
   private double o;
   private double O;
   private double H;
   private double v;
   private double Z;
   private double F;
   private double K;
   private od n;
   private od g;
   private od T;
   private od y;
   private double q;
   private double V;
   private double x;
   private double M;
   private double X;
   private double t;

   private Pt() {
   }

   public Pt K(double var1) {
      this.o = var1;
      return this;
   }

   public Pt h(double var1, double var3, double var5, double var7) {
      this.O = var1;
      this.H = var3;
      this.v = var5;
      this.Z = var7;
      return this;
   }

   public Pt J(double var1, double var3) {
      this.F = var1;
      this.K = var3;
      return this;
   }

   public Pt g(od var1, od var2, od var3, od var4) {
      this.n = var1;
      this.g = var2;
      this.T = var3;
      this.y = var4;
      return this;
   }

   public Pt k(double var1) {
      this.q = var1;
      return this;
   }

   public Pt j(double var1) {
      this.V = var1;
      return this;
   }

   public Pt l(double var1, double var3) {
      this.x = var1;
      this.M = var3;
      return this;
   }

   public Pt m(double var1) {
      this.X = var1;
      return this;
   }

   public Pt D(double var1) {
      this.t = var1;
      return this;
   }

   public Qf b() {
      return new Qf(this);
   }
}
