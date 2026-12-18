package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;

record R1(Packet<?> packet, PacketListener listener) implements W4, O0 {
}
