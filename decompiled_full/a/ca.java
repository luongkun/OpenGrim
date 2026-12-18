package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundPlayerRotationPacket;

record ca(ClientboundPlayerRotationPacket WN, PacketListener listener) implements CK, O0 {
   @Override
   public float b() {
      return this.WN.yRot();
   }

   @Override
   public float w() {
      return this.WN.xRot();
   }

   @Override
   public boolean h() {
      return this.WN.relativeY();
   }

   @Override
   public boolean f() {
      return this.WN.relativeX();
   }
}
