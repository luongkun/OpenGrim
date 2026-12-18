package a;

// $VF: synthetic class
class Na {
   static final int[] S = new int[Gu.values().length];

   static {
      try {
         S[Gu.T.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         S[Gu.Z.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         S[Gu.J.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
