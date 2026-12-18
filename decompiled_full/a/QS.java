package a;

import net.minecraft.network.protocol.Packet;

record QS(Packet<?> packet) implements io, NF {
}
