package a;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

record iU(DamageSource ht) implements CEK {
   @Override
   public boolean W(CNt var1) {
      return this.ht.is(TagKey.create(Registries.DAMAGE_TYPE, sU.X(var1.O())));
   }

   @Override
   public boolean L() {
      return this.ht.scalesWithDifficulty();
   }

   @Override
   public @Nullable SI O() {
      return su.f(this.ht.getEntity());
   }

   @Override
   public @Nullable Pg P() {
      ItemStack var1 = this.ht.getWeaponItem();
      return var1 == null ? null : new zd(var1);
   }

   @Override
   public String toString() {
      return this.ht.toString();
   }
}
