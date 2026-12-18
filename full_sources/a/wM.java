package a;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.world.level.block.entity.BlockEntityType;

record wM(ClientboundLevelChunkWithLightPacket wT, PacketListener listener) implements Rq, O0 {
   @Override
   public int P() {
      return this.wT.getX();
   }

   @Override
   public int t() {
      return this.wT.getZ();
   }

   @Override
   public void d(FT var1) {
      this.wT.getChunkData().getBlockEntitiesTagsConsumer(this.wT.getX(), this.wT.getZ()).accept(wM::lambda$blockEntities$0);
   }

   private static void lambda$blockEntities$0(FT var0, BlockPos var1, BlockEntityType var2, CompoundTag var3) {
      var0.N(pi.B(var1), C03.S(var2), var3 == null ? null : yi.f(var3));
   }
}
