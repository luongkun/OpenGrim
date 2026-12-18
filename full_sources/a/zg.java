package a;

public class zg {
   private float r;
   private float H;
   private float L;

   public zg() {
   }

   public zg(float var1, float var2, float var3) {
      this.Y(var1, var2, var3);
   }

   public float a() {
      return this.r;
   }

   public float Y() {
      return this.H;
   }

   public float B() {
      return this.L;
   }

   public zg Y(float var1, float var2, float var3) {
      this.r = var1;
      this.H = var2;
      this.L = var3;
      return this;
   }

   public zg J(zg var1) {
      return this.Y(var1.r, var1.H, var1.L);
   }

   public zg R() {
      float var1 = 1.0F / (float)Math.sqrt(this.r * this.r + (this.H * this.H + this.L * this.L));
      return this.Y(this.r * var1, this.H * var1, this.L * var1);
   }
}
