package a;

import java.util.List;

record EU(g8 kN, mz uY, List<Eo> rX, float Gh, float G4, int bO) implements r9 {
   @Override
   public int x() {
      return this.rX.size() * 2;
   }

   @Override
   public void A(B7 var1, int var2) {
      Eo var3 = this.rX.get(var2 / 2);
      mz var4 = var3.gA();
      float var5 = (float)(var4.l - this.uY.l);
      float var6 = (float)(var4.W - this.uY.W);
      float var7 = (float)(var4.T - this.uY.T);
      if ((var2 & 1) == 0) {
         var1.c(this.kN, var5, var6 + this.Gh + this.G4, var7).P(var3.sc(), 1.2F).v(this.bO);
      } else {
         var1.c(this.kN, var5, var6 - this.G4, var7).P(var3.sc(), -0.2F).v(this.bO);
      }
   }
}
