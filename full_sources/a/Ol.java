package a;

import net.minecraft.network.protocol.Packet;

record Ol(Packet<?> packet) implements s4, NF {
}
