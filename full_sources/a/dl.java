package a;

import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;

record dl(ServerboundSetCarriedItemPacket da) implements Fk, NF {
   @Override
   public int z() {
      return this.da.getSlot();
   }
}
