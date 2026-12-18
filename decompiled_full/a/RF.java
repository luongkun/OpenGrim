package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;

record RF(Packet<?> packet, PacketListener listener) implements HF, O0 {
}
