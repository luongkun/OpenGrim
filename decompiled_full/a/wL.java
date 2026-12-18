package a;

import java.util.Optional;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;

record wL(ClientboundDamageEventPacket a3, PacketListener listener) implements H_, O0 {
   @Override
   public int g() {
      return this.a3.entityId();
   }

   @Override
   public int l() {
      return this.a3.sourceDirectId();
   }

   @Override
   public Optional<mz> I() {
      return this.a3.sourcePosition().map(pi::x);
   }

   @Override
   public CEK K(il var1) {
      return Av.n(this.a3.getSource(GL.w(var1)));
   }
}
