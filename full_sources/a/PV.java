package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;

record PV(ClientboundBlockEntityDataPacket jp, PacketListener listener) implements CE, O0 {
   @Override
   public wX Y() {
      return pi.B(this.jp.getPos());
   }

   @Override
   public CNZ I() {
      return C03.S(this.jp.getType());
   }

   @Override
   public sG I() {
      return yi.f(this.jp.getTag());
   }
}
