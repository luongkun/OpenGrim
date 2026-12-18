package a;

import net.minecraft.network.protocol.Packet;

record Ip(Packet<?> packet) implements Oh, NF {
}
