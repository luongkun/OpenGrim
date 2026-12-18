package a;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

class bC implements g7 {
   final BlockEntity H;

   bC(BlockEntity var1) {
      this.H = var1;
   }

   @Override
   public CNZ n() {
      return C03.S(this.H.getType());
   }

   @Override
   public wX T() {
      return pi.B(this.H.getBlockPos());
   }

   @Override
   public sG h() {
      Level var1 = this.H.getLevel();

      try {
         if (var1 == null) {
            String.valueOf(this.H.getBlockPos());
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalStateException var2) {
         throw a(var2);
      }

      return yi.f(this.H.saveWithoutMetadata(var1.registryAccess()));
   }

   @Override
   public String toString() {
      return this.H.toString();
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }
}
