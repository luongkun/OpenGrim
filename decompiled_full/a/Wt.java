package a;

// $VF: synthetic class
class Wt {
   static final int[] D = new int[CPc.values().length];

   static {
      try {
         D[CPc.W.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         D[CPc.h.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
