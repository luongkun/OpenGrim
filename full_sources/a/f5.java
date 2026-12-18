package a;

import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;

record f5(ServerboundMovePlayerPacket Br) implements DM, NF {
   @Override
   public boolean x() {
      return this.Br.hasRotation();
   }

   @Override
   public float M(float var1) {
      return this.Br.getYRot(var1);
   }

   @Override
   public float D(float var1) {
      return this.Br.getXRot(var1);
   }

   @Override
   public double t(double var1) {
      return this.Br.getY(var1);
   }

   @Override
   public void y(double var1) {
      this.Br.y = var1;
   }

   @Override
   public boolean r() {
      return this.Br.isOnGround();
   }

   @Override
   public void w(boolean var1) {
      this.Br.onGround = var1;
   }
}
