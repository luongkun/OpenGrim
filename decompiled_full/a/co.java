package a;

// $VF: synthetic class
class co {
   static final int[] I = new int[ac.values().length];

   static {
      try {
         I[ac.V.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         I[ac.z.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         I[ac.x.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
