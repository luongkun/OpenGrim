package a;

import net.minecraft.world.phys.Vec3;

record md(g8 nw, Vec3 AJ, float gO, float gH, float gq, int gh, int gK) implements r9 {
   @Override
   public int x() {
      return 122;
   }

   @Override
   public void A(B7 var1, int var2) {
      int var3 = var2 / 2;
      float var4 = (float)(this.AJ.x + Math.cos(var3 * (float) (Math.PI * 2) / 60.0F) * this.gH * this.gq);
      float var5 = (float)(this.AJ.z + Math.sin(var3 * (float) (Math.PI * 2) / 60.0F) * this.gH * this.gq);
      if ((var2 & 1) == 0) {
         var1.c(this.nw, var4, this.gO, var5).v(this.gh);
      } else {
         var1.c(this.nw, var4, (float)this.AJ.y, var5).v(this.gK);
      }
   }
}
