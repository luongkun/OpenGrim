package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;

record p5(ClientboundExplodePacket lx, PacketListener listener) implements zK, O0 {
   @Override
   public mz T() {
      return pi.x(this.lx.center());
   }
}
