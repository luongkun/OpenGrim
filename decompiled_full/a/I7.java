package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.sounds.SoundEvent;

record I7(ClientboundSoundPacket de, PacketListener listener) implements or, O0 {
   @Override
   public double I() {
      return this.de.getX();
   }

   @Override
   public double M() {
      return this.de.getY();
   }

   @Override
   public double V() {
      return this.de.getZ();
   }

   @Override
   public D7 w() {
      return sU.F(((SoundEvent)this.de.getSound().value()).location());
   }

   @Override
   public float k() {
      return this.de.getVolume();
   }
}
