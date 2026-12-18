package a;

import native.Loader;

record vY(AQ Za, AQ Z3, AQ Zd, bN JQ) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native AQ Za();

   public native AQ Z3();

   public native AQ Zd();

   public native bN JQ();

   static {
      Loader.initClass(vY.class);
   }
}
