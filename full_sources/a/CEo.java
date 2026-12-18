package a;

import com.mojang.blaze3d.platform.InputConstants.Type;

// $VF: synthetic class
class CEo {
   static final int[] v = new int[Type.values().length];

   static {
      try {
         v[Type.KEYSYM.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         v[Type.SCANCODE.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         v[Type.MOUSE.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
