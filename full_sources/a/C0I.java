package a;

import net.minecraft.world.level.BlockGetter;

record C0I(BlockGetter UJ) implements bf {
   @Override
   public i9 R(wX var1) {
      return FJ.I(this.UJ.getBlockState(pi.u(var1)));
   }

   @Override
   public n4 O(wX var1) {
      return Ro.G(this.UJ.getFluidState(pi.u(var1)));
   }
}
