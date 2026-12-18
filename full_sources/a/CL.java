package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;

record CL(Packet<?> packet, PacketListener listener) implements F1, O0 {
}
