package a;

import net.minecraft.network.protocol.game.ServerboundUseItemPacket;

record wB(ServerboundUseItemPacket Ln) implements rX, NF {
   @Override
   public float s() {
      return this.Ln.getYRot();
   }

   @Override
   public float K() {
      return this.Ln.getXRot();
   }
}
