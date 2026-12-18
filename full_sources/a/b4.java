package a;

import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;

class b4 extends bC implements Kx {
   b4(ShulkerBoxBlockEntity var1) {
      super(var1);
   }

   @Override
   public float j(float var1) {
      return ((ShulkerBoxBlockEntity)this.H).getProgress(var1);
   }
}
