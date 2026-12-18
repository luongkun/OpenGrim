package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket;
import net.minecraft.network.protocol.game.VecDeltaCodec;
import org.jspecify.annotations.Nullable;

record RP(ClientboundMoveEntityPacket r4, PacketListener listener) implements dI, O0 {
   @Override
   public @Nullable SI l(il var1) {
      return su.f(this.r4.getEntity(GL.w(var1)));
   }

   @Override
   public short h() {
      return this.r4.getXa();
   }

   @Override
   public short t() {
      return this.r4.getYa();
   }

   @Override
   public short C() {
      return this.r4.getZa();
   }

   @Override
   public boolean q() {
      return this.r4.isOnGround();
   }

   @Override
   public mz t(mz var1) {
      VecDeltaCodec var2 = new VecDeltaCodec();
      var2.setBase(pi.m(var1));
      return pi.x(var2.decode(this.r4.getXa(), this.r4.getYa(), this.r4.getZa()));
   }
}
