package a;

import native.Loader;

public record _N(int[] dH, int[] dX, yR x1) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int[] dH();

   public native int[] dX();

   public native yR x1();

   static {
      Loader.initClass(_N.class);
   }
}
