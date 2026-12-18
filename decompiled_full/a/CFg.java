package a;

import net.minecraft.network.protocol.game.ServerboundAttackPacket;

record CFg(ServerboundAttackPacket rK) implements Rk, NF {
   @Override
   public int S() {
      return this.rK.entityId();
   }
}
