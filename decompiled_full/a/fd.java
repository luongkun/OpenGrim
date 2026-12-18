package a;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.jspecify.annotations.Nullable;

record fd(bf NH) implements BlockGetter {
   @Override
   public @Nullable BlockEntity getBlockEntity(BlockPos var1) {
      return null;
   }

   @Override
   public BlockState getBlockState(BlockPos var1) {
      return FJ.K(this.NH.R(pi.B(var1)));
   }

   @Override
   public FluidState getFluidState(BlockPos var1) {
      return Ro.T(this.NH.O(pi.B(var1)));
   }

   public int getHeight() {
      return 384;
   }

   public int getMinY() {
      return -64;
   }
}
