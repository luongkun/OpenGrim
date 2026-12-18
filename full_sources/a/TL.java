package a;

// $VF: synthetic class
class TL {
   static final int[] g = new int[aW.values().length];

   static {
      try {
         g[aW.k.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         g[aW.c.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         g[aW.y.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
