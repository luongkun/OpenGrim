package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundSetHeldSlotPacket;

record es(ClientboundSetHeldSlotPacket F4, PacketListener listener) implements HE, O0 {
   @Override
   public int R() {
      return this.F4.slot();
   }
}
