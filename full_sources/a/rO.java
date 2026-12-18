package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;

record rO(Packet<?> packet, PacketListener listener) implements iT, O0 {
}
