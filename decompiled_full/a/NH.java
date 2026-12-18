package a;

// $VF: synthetic class
class NH {
   static final int[] V = new int[CNW.values().length];

   static {
      try {
         V[CNW.o.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         V[CNW.C.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         V[CNW.w.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
