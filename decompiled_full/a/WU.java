package a;

public class WU {
   private float O;
   private float E;
   private float W;
   private float B;
   private float U;
   private float s;
   private float L;
   private float P;
   private float f;

   public WU() {
      this.O = 1.0F;
      this.U = 1.0F;
      this.f = 1.0F;
   }

   public WU(zg var1, zg var2, zg var3) {
      this.O = var1.a();
      this.E = var1.Y();
      this.W = var1.B();
      this.B = var2.a();
      this.U = var2.Y();
      this.s = var2.B();
      this.L = var3.a();
      this.P = var3.Y();
      this.f = var3.B();
   }

   public float S() {
      return this.O;
   }

   public float a() {
      return this.E;
   }

   public float e() {
      return this.W;
   }

   public float U() {
      return this.B;
   }

   public float T() {
      return this.U;
   }

   public float W() {
      return this.s;
   }

   public float Q() {
      return this.L;
   }

   public float w() {
      return this.P;
   }

   public float c() {
      return this.f;
   }

   public WU w(g8 var1) {
      this.O = var1.X();
      this.E = var1.c();
      this.W = var1.V();
      this.B = var1.a();
      this.U = var1.k();
      this.s = var1.b();
      this.L = var1.C();
      this.P = var1.O();
      this.f = var1.A();
      return this;
   }

   public zg b(zg var1) {
      float var2 = var1.a();
      float var3 = var1.Y();
      float var4 = var1.B();
      return var1.Y(
         this.O * var2 + (this.B * var3 + this.L * var4), this.E * var2 + (this.U * var3 + this.P * var4), this.W * var2 + (this.s * var3 + this.f * var4)
      );
   }
}
