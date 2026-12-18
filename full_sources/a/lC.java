package a;

import net.minecraft.network.protocol.game.ServerboundInteractPacket;

record lC(ServerboundInteractPacket lW) implements CEw, NF {
   @Override
   public int S() {
      return this.lW.entityId();
   }
}
