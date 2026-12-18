package a;

import native.Loader;

public record lU(int Ix, String iO) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int Ix();

   public native String iO();

   static {
      Loader.initClass(lU.class);
   }
}
