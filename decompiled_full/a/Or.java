package a;

import net.minecraft.network.protocol.Packet;

record Or(Packet<?> packet) implements CJD, NF {
}
