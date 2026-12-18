package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;

record iv(Packet<?> packet, PacketListener listener) implements MX, O0 {
}
