package a;

// $VF: synthetic class
class IQ {
   static final int[] d;
   static final int[] H = new int[KO.values().length];

   static {
      try {
         H[KO.Z.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         H[KO.T.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         H[KO.v.ordinal()] = 3;
      } catch (NoSuchFieldError var3) {
      }

      d = new int[JW.values().length];

      try {
         d[JW.s.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         d[JW.L.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
