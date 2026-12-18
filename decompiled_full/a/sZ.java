package a;

// $VF: synthetic class
class sZ {
   static final int[] F = new int[CP2.values().length];

   static {
      try {
         F[CP2.L.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         F[CP2.u.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         F[CP2.k.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
