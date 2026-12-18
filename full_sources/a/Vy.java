package a;

import net.minecraft.world.level.storage.loot.LootContext.EntityTarget;

// $VF: synthetic class
class Vy {
   static final int[] S = new int[EntityTarget.values().length];

   static {
      try {
         S[EntityTarget.THIS.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         S[EntityTarget.ATTACKER.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         S[EntityTarget.DIRECT_ATTACKER.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
