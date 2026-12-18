package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;

record Dc(ClientboundDisconnectPacket vj, PacketListener listener) implements Vu, O0 {
   @Override
   public Bd y() {
      return new CPv(this.vj.reason());
   }
}
