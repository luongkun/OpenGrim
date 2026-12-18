package a;

import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;

record ax(ServerboundContainerClickPacket vx) implements CNL, NF {
   @Override
   public int E() {
      return this.vx.containerId();
   }
}
