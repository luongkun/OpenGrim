package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;

record GI(ClientboundLevelEventPacket wD, PacketListener listener) implements Gx, O0 {
   @Override
   public int O() {
      return this.wD.getType();
   }

   @Override
   public boolean v() {
      return this.wD.isGlobalEvent();
   }

   @Override
   public wX P() {
      return pi.B(this.wD.getPos());
   }
}
