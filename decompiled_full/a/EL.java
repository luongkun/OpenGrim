package a;

import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.syncher.SynchedEntityData.DataValue;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

record EL(ClientboundSetEntityDataPacket PW, PacketListener listener) implements NP, O0 {
   @Override
   public int b() {
      return this.PW.id();
   }

   @Override
   public float Y(float var1) {
      int var2 = LivingEntity.DATA_HEALTH_ID.id();

      for (DataValue var4 : this.PW.packedItems()) {
         if (var4.id() == var2 && var4.value() instanceof Float var5) {
            return var5;
         }
      }

      return var1;
   }

   @Override
   public boolean l(boolean var1) {
      int var2 = Entity.DATA_SHARED_FLAGS_ID.id();

      for (DataValue var4 : this.PW.packedItems()) {
         if (var4.id() == var2 && var4.value() instanceof Byte var5) {
            return (var5 & 8) != 0;
         }
      }

      return var1;
   }
}
