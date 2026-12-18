package a;

import native.Loader;

record zA(wX no, wX nx, lz sN, boolean We) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native wX no();

   public native wX nx();

   public native lz sN();

   public native boolean We();

   static {
      Loader.initClass(zA.class);
   }
}
