package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEventPacket;

record S1(ClientboundBlockEventPacket PT, PacketListener listener) implements N6, O0 {
   @Override
   public wX h() {
      return pi.B(this.PT.getPos());
   }

   @Override
   public CNM Y() {
      return JN.s(this.PT.getBlock());
   }

   @Override
   public int B() {
      return this.PT.getB0();
   }

   @Override
   public int I() {
      return this.PT.getB1();
   }
}
