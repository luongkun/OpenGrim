package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket.Type;

record QT(ClientboundGameEventPacket Jc, PacketListener listener) implements jk, O0 {
   @Override
   public L7 C() {
      Type var1 = this.Jc.getEvent();
      if (var1 == ClientboundGameEventPacket.START_RAINING) {
         return L7.R;
      } else if (var1 == ClientboundGameEventPacket.STOP_RAINING) {
         return L7.W;
      } else if (var1 == ClientboundGameEventPacket.RAIN_LEVEL_CHANGE) {
         return L7.z;
      } else {
         return var1 == ClientboundGameEventPacket.THUNDER_LEVEL_CHANGE ? L7.k : L7.L;
      }
   }

   @Override
   public float c() {
      return this.Jc.getParam();
   }
}
