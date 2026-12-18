package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.entity.Relative;

record C0M(ClientboundPlayerPositionPacket od, PacketListener listener) implements bz, O0 {
   @Override
   public float H() {
      return this.od.change().yRot();
   }

   @Override
   public float f() {
      return this.od.change().xRot();
   }

   @Override
   public boolean N() {
      return this.od.relatives().contains(Relative.Y_ROT);
   }

   @Override
   public boolean s() {
      return this.od.relatives().contains(Relative.X_ROT);
   }
}
