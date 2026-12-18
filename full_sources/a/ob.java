package a;

import net.minecraft.world.InteractionResult.SwingSource;

// $VF: synthetic class
class ob {
   static final int[] s = new int[SwingSource.values().length];

   static {
      try {
         s[SwingSource.CLIENT.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         s[SwingSource.SERVER.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         s[SwingSource.NONE.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
