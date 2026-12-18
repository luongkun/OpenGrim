package a;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;

record B0(ClientboundBundlePacket tr, PacketListener listener) implements Sy, O0 {
   @Override
   public List<Di> i() {
      ArrayList var1 = new ArrayList();

      for (Packet var3 : this.tr.subPackets()) {
         var1.add(FI.z(var3, this.listener));
      }

      return var1;
   }
}
