package a;

// $VF: synthetic class
class mI {
   static final int[] w = new int[CEO.values().length];

   static {
      try {
         w[CEO.I.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         w[CEO.J.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         w[CEO.H.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
