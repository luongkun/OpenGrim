package a;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.FluidState;

record WY(FluidState am, CNX U) implements n4 {
   @Override
   public boolean N(CNX var1) {
      return this.U == var1;
   }

   @Override
   public boolean u(CNq var1) {
      return this.am.is(TagKey.create(Registries.FLUID, sU.X(var1.O())));
   }

   @Override
   public boolean T() {
      return this.am.isEmpty();
   }

   @Override
   public boolean i() {
      return this.am.isSource();
   }

   @Override
   public Kr L(bf var1, wX var2) {
      return new RI(this.am.getShape(z8.F(var1), pi.u(var2)));
   }

   @Override
   public String toString() {
      return this.am.toString();
   }
}
