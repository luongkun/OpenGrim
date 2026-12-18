package a;

// $VF: synthetic class
class Id {
   static final int[] p = new int[CuM.values().length];

   static {
      try {
         p[CuM.O.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         p[CuM.b.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         p[CuM.I.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         p[CuM.F.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
