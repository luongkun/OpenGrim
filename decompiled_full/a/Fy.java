package a;

import native.Loader;

record Fy(CEs A_, int kV) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native CEs A_();

   public native int kV();

   static {
      Loader.initClass(Fy.class);
   }
}
