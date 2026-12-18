package a;

// $VF: synthetic class
class r2 {
   static final int[] K = new int[cC.values().length];

   static {
      try {
         K[cC.A.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         K[cC.W.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
