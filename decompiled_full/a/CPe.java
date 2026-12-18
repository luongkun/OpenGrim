package a;

import net.minecraft.world.effect.MobEffectCategory;

// $VF: synthetic class
class CPe {
   static final int[] h = new int[MobEffectCategory.values().length];

   static {
      try {
         h[MobEffectCategory.BENEFICIAL.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         h[MobEffectCategory.HARMFUL.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         h[MobEffectCategory.NEUTRAL.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
