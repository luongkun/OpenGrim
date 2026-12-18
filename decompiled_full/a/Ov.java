package a;

public record Ov(float XZ, float XD, float Xw) {
   public W5 F(mz var1) {
      float var2 = this.XZ / 2.0F;
      double var3 = var1.W + this.Xw;
      return new W5(var1.l - var2, var3, var1.T - var2, var1.l + var2, var3 + this.XD, var1.T + var2);
   }
}
