package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;

interface O0 extends Di {
   Packet<?> packet();

   PacketListener listener();
}
