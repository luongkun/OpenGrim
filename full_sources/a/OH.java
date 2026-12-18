package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;

record OH(Packet<?> packet, PacketListener listener) implements gr, O0 {
}
