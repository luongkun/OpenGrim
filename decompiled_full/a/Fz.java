package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import org.jspecify.annotations.Nullable;

record Fz(ClientboundAnimatePacket Mn, PacketListener listener) implements z0, O0 {
   @Override
   public int m() {
      return this.Mn.getId();
   }

   @Override
   public @Nullable M3 F() {
      return switch (this.Mn.getAction()) {
         case 0 -> M3.i;
         case 3 -> M3.x;
         default -> null;
      };
   }
}
