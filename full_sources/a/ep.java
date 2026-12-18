package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundLightUpdatePacket;

record ep(ClientboundLightUpdatePacket Cl, PacketListener listener) implements MZ, O0 {
   @Override
   public int a() {
      return this.Cl.getX();
   }

   @Override
   public int A() {
      return this.Cl.getZ();
   }
}
