package a;

// $VF: synthetic class
class Us {
   static final int[] g = new int[ED.values().length];

   static {
      try {
         g[ED.t.ordinal()] = 1;
      } catch (NoSuchFieldError var1) {
      }
   }
}
