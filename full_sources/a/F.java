package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundEntityPositionSyncPacket;

record F(ClientboundEntityPositionSyncPacket Z_, PacketListener listener) implements zo, O0 {
   @Override
   public int e() {
      return this.Z_.id();
   }

   @Override
   public mz Z() {
      return pi.x(this.Z_.values().position());
   }
}
