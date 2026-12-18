package a;

// $VF: synthetic class
class Rt {
   static final int[] e = new int[FQ.values().length];

   static {
      try {
         e[FQ.b.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         e[FQ.a.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         e[FQ.v.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         e[FQ.F.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
