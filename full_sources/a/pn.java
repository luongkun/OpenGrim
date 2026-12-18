package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.common.ClientboundPingPacket;

record pn(ClientboundPingPacket uq, PacketListener listener) implements i7, O0 {
   @Override
   public int s() {
      return this.uq.getId();
   }
}
