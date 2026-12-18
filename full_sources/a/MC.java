package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;

record MC(Packet<?> packet, PacketListener listener) implements _Z, O0 {
}
