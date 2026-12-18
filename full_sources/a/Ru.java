package a;

import net.minecraft.client.CameraType;

// $VF: synthetic class
class Ru {
   static final int[] M;
   static final int[] p = new int[BG.values().length];

   static {
      try {
         p[BG.n.ordinal()] = 1;
      } catch (NoSuchFieldError var6) {
      }

      try {
         p[BG.r.ordinal()] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         p[BG.z.ordinal()] = 3;
      } catch (NoSuchFieldError var4) {
      }

      M = new int[CameraType.values().length];

      try {
         M[CameraType.FIRST_PERSON.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         M[CameraType.THIRD_PERSON_BACK.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         M[CameraType.THIRD_PERSON_FRONT.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
