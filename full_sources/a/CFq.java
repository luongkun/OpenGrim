package a;

// $VF: synthetic class
class CFq {
   static final int[] x;
   static final int[] M = new int[Pu.values().length];

   static {
      try {
         M[Pu.a.ordinal()] = 1;
      } catch (NoSuchFieldError var6) {
      }

      try {
         M[Pu.I.ordinal()] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         M[Pu.o.ordinal()] = 3;
      } catch (NoSuchFieldError var4) {
      }

      x = new int[ac.values().length];

      try {
         x[ac.x.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         x[ac.V.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         x[ac.z.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
