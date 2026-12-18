package a;

import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;

// $VF: synthetic class
class BO {
   static final int[] q = new int[Operation.values().length];

   static {
      try {
         q[Operation.ADD_VALUE.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         q[Operation.ADD_MULTIPLIED_BASE.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         q[Operation.ADD_MULTIPLIED_TOTAL.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
