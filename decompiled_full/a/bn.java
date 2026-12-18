package a;

import net.minecraft.world.item.context.BlockPlaceContext;

record bn(BlockPlaceContext eM) implements BI {
   @Override
   public wX m() {
      return pi.B(this.eM.getClickedPos());
   }

   @Override
   public boolean t() {
      return this.eM.canPlace();
   }

   @Override
   public Pg b() {
      return new zd(this.eM.getItemInHand());
   }
}
