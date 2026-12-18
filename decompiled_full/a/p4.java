package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import org.jspecify.annotations.Nullable;

record p4(ClientboundEntityEventPacket JE, PacketListener listener) implements vx, O0 {
   @Override
   public Do u() {
      return switch (this.JE.getEventId()) {
         case 3 -> Do.q;
         case 30 -> Do.A;
         case 35 -> Do.U;
         default -> Do.H;
      };
   }

   @Override
   public @Nullable SI a(il var1) {
      return su.f(this.JE.getEntity(GL.w(var1)));
   }
}
