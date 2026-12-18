package a;

import native.Loader;

record tP(int mM, String pd) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int mM();

   public native String pd();

   static {
      Loader.initClass(tP.class);
   }
}
