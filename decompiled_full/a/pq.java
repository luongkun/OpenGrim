package a;

import native.Loader;

public class pq {
   private final int U;

   pq(int var1) {
      this.U = var1;
   }

   native int r(Object[] var1);

   static {
      Loader.initClass(pq.class);
   }
}
