package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundSetHealthPacket;

record XO(ClientboundSetHealthPacket xv, PacketListener listener) implements DF, O0 {
   @Override
   public float Z() {
      return this.xv.getHealth();
   }
}
