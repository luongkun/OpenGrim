package a;

import java.util.UUID;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket;

record ik(ClientboundResourcePackPushPacket A9, PacketListener listener) implements yA, O0 {
   @Override
   public UUID E() {
      return this.A9.id();
   }
}
