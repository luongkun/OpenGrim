package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;

record OF(ClientboundSetEntityMotionPacket W8, PacketListener listener) implements CF2, O0 {
   @Override
   public int U() {
      return this.W8.id();
   }

   @Override
   public mz d() {
      return pi.x(this.W8.movement());
   }

   @Override
   public void E(mz var1) {
      this.W8.movement = pi.m(var1);
   }
}
