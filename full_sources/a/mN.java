package a;

import native.Loader;

public record mN(long Py, long P8) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native long Py();

   public native long P8();

   static {
      Loader.initClass(mN.class);
   }
}
