package a;

import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2fc;

record Ew(Matrix3x2fc CU, PlayerModel gF, Identifier k5, float XT, float XM, float XP, float XC, float Xv, float Xx, float Xh) implements C0J {
   @Override
   public vn a() {
      return vn.F;
   }

   @Override
   public void k() {
      CFk.k(this.CU, this.gF, this.k5, this.XT, this.XM, this.XP, this.XC, this.Xv, this.Xx, this.Xh);
   }
}
