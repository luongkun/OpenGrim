package a;

// $VF: synthetic class
class I {
   static final int[] G = new int[CU.values().length];

   static {
      try {
         G[CU.h.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         G[CU.G.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         G[CU.V.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
