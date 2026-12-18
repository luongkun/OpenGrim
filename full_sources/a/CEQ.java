package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;

record CEQ(ClientboundTeleportEntityPacket GR, PacketListener listener) implements bW, O0 {
   @Override
   public int Q() {
      return this.GR.id();
   }

   @Override
   public mz K() {
      return pi.x(this.GR.change().position());
   }
}
