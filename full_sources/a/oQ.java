package a;

// $VF: synthetic class
class oQ {
   static final int[] J = new int[DV.values().length];

   static {
      try {
         J[DV.g.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         J[DV.q.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         J[DV.r.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
