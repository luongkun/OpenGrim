package a;

// $VF: synthetic class
class WB {
   static final int[] H = new int[KO.values().length];

   static {
      try {
         H[KO.O.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         H[KO.l.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         H[KO.Z.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
